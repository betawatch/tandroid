// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.RectF;
import android.graphics.Shader;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Trace;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.Surface;
import android.view.View;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.Deflater;
import org.telegram.messenger.a;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rz implements nz6, wn0, dq9 {
    public final /* synthetic */ byte a;
    public boolean b;
    public Object c;
    public Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public rz(ByteBuffer byteBuffer, int i, RectF rectF) {
        this.a = (byte) 9;
        this.c = rectF;
        this.b = i;
        try {
            this.d = File.createTempFile("paint", ".bin", a.b.getCacheDir());
        } catch (Exception e) {
            lk4.g(e, true);
        }
        if (((File) this.d) != null) {
            try {
                byte[] array = byteBuffer.array();
                FileOutputStream fileOutputStream = new FileOutputStream((File) this.d);
                Deflater deflater = new Deflater(1, true);
                deflater.setInput(array, byteBuffer.arrayOffset(), byteBuffer.remaining());
                deflater.finish();
                byte[] bArr = new byte[1024];
                while (!deflater.finished()) {
                    fileOutputStream.write(bArr, 0, deflater.deflate(bArr));
                }
                deflater.end();
                fileOutputStream.close();
            } catch (Exception e2) {
                lk4.g(e2, true);
            }
        }
    }

    @Override // wn0
    public final int D1() {
        return ((dt1) this.c).D1();
    }

    @Override // wn0
    public final int F0() {
        int F0 = ((dt1) this.c).F0();
        return Color.alpha(F0) != 0 ? F0 : this.b ? 318767103 : 788529151;
    }

    @Override // wn0
    public final float I0() {
        return -1.0f;
    }

    @Override // wn0
    public final float J0() {
        return -1.0f;
    }

    public final void a(int i) {
        boolean z = this.b;
        if (i == z) {
            return;
        }
        StringBuilder sb = new StringBuilder("Wrong data accessor type detected. ");
        sb.append(z ? !z ? "Unknown" : "ArrayBuffer" : "String");
        sb.append(" expected, but got ");
        sb.append(i != 0 ? i != 1 ? "Unknown" : "ArrayBuffer" : "String");
        throw new IllegalStateException(sb.toString());
    }

    @Override // dq9
    public final void accept(Object obj, Object obj2) {
        wk6 wk6Var;
        boolean z;
        zxf zxfVar = (zxf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        synchronized (this) {
            wk6Var = ((yk6) this.c).b;
            z = this.b;
            ((yk6) this.c).b = null;
        }
        if (wk6Var == null) {
            taskCompletionSource.setResult(Boolean.FALSE);
        } else {
            yn2.v(zxfVar, wk6Var, z, taskCompletionSource);
        }
    }

    @Override // nz6
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final sz b(dr drVar) {
        MediaCodec mediaCodec;
        qz6 uzVar;
        int i;
        sz szVar;
        String str = ((sz6) drVar.a).a;
        sz szVar2 = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodec = MediaCodec.createByCodecName(str);
            try {
                if (!this.b || Build.VERSION.SDK_INT < 36) {
                    uzVar = new uz(mediaCodec, (HandlerThread) ((qz) this.d).get());
                    i = 0;
                } else {
                    uzVar = new d79(mediaCodec, (byte) 21);
                    i = 4;
                }
                szVar = new sz(mediaCodec, (HandlerThread) ((qz) this.c).get(), uzVar, (jv6) drVar.f);
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            e = e2;
            mediaCodec = null;
        }
        try {
            Trace.endSection();
            Surface surface = (Surface) drVar.d;
            if (surface == null && ((sz6) drVar.a).h && Build.VERSION.SDK_INT >= 35) {
                i |= 8;
            }
            szVar.b((MediaFormat) drVar.b, surface, (MediaCrypto) drVar.e, i);
            return szVar;
        } catch (Exception e3) {
            e = e3;
            szVar2 = szVar;
            if (szVar2 != null) {
                szVar2.release();
            } else if (mediaCodec != null) {
                mediaCodec.release();
            }
            throw e;
        }
    }

    public final void d(Canvas canvas, float f, float f2, float f3, float f4, int i, Shader shader, int i2) {
        hs4 hs4Var = (hs4) this.c;
        float f5 = ((go) this.d).c;
        if (f5 <= 0.0f || f2 <= f) {
            return;
        }
        TextPaint textPaint = hs4Var.a;
        TextPaint textPaint2 = hs4Var.a;
        if (Math.abs(textPaint.getTextSize() - f4) > 0.1f) {
            hs4Var.w(f4);
        }
        hs4Var.u(i);
        float c = hs4Var.c();
        if (c > 0.0f) {
            float min = Math.min(1.0f, (f2 - f) / c);
            int ceil = (int) Math.ceil(f4);
            if (oo6.a0) {
                f = f2 - (c * min);
            }
            canvas.save();
            canvas.translate(f, f3);
            canvas.scale(min, min);
            hs4Var.setBounds(0, -ceil, an.M(4000.0f), ceil);
            hs4Var.C = (int) (i2 * f5);
            Shader shader2 = textPaint2.getShader();
            if (shader != null) {
                textPaint2.setShader(shader);
            }
            hs4Var.draw(canvas);
            if (shader != null) {
                textPaint2.setShader(shader2);
            }
            canvas.restore();
        }
    }

    public final void e() {
        switch (this.a) {
            case 6:
                this.b = false;
                break;
            default:
                this.b = false;
                break;
        }
    }

    public final void f() {
        raa raaVar = (raa) this.c;
        fg6 m = raaVar.m();
        if (m.b != uf6.b) {
            ujd.b("Restarter must be created only during owner's initialization stage");
            return;
        }
        m.a(new mm9(raaVar, (byte) 0));
        final nq nqVar = (nq) this.d;
        if (nqVar.c) {
            ujd.b("SavedStateRegistry was already attached.");
            return;
        }
        m.a(new ag6() { // from class: oaa
            @Override // ag6
            public final void b(dg6 dg6Var, tf6 tf6Var) {
                tf6 tf6Var2 = tf6.ON_START;
                nq nqVar2 = nq.this;
                if (tf6Var == tf6Var2) {
                    nqVar2.e = true;
                } else if (tf6Var == tf6.ON_STOP) {
                    nqVar2.e = false;
                }
            }
        });
        nqVar.c = true;
        this.b = true;
    }

    public final void g(Bundle bundle) {
        if (!this.b) {
            f();
        }
        fg6 m = ((raa) this.c).m();
        if (m.b.compareTo(uf6.d) >= 0) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + m.b).toString());
        }
        nq nqVar = (nq) this.d;
        if (!nqVar.c) {
            ujd.b("You must call performAttach() before calling performRestore(Bundle).");
        } else if (nqVar.d) {
            ujd.b("SavedStateRegistry was already restored.");
        } else {
            nqVar.a = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
            nqVar.d = true;
        }
    }

    public final void h(Bundle bundle) {
        nq nqVar = (nq) this.d;
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = (Bundle) nqVar.a;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        h9a h9aVar = (h9a) nqVar.f;
        f9a f9aVar = new f9a(h9aVar);
        h9aVar.c.put(f9aVar, Boolean.FALSE);
        while (f9aVar.hasNext()) {
            Map.Entry entry = (Map.Entry) f9aVar.next();
            bundle2.putBundle((String) entry.getKey(), ((qaa) entry.getValue()).c());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    public final void i(CharSequence charSequence, boolean z) {
        hs4 hs4Var = (hs4) this.c;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z2 = !isEmpty;
        if (!isEmpty) {
            hs4Var.t(charSequence, z && this.b && !oo6.a0, true);
        }
        if (this.b != z2) {
            this.b = z2;
            if (!z) {
                ((go) this.d).g(z2, true);
            }
        }
        hs4Var.invalidateSelf();
    }

    public final synchronized yk6 j() {
        return (yk6) this.c;
    }

    public final byte[] k() {
        bjf bjfVar;
        f68 f68Var;
        dvf dvfVar;
        f68 f68Var2;
        zsf zsfVar;
        f68 f68Var3;
        switch (this.a) {
            case 13:
                tfh tfhVar = tfh.h;
                jqa jqaVar = (jqa) this.c;
                ((u2h) this.d).h = false;
                u2h u2hVar = (u2h) this.d;
                u2hVar.f = Boolean.FALSE;
                jqaVar.b = new g3h(u2hVar);
                try {
                    m9h.A4();
                    msg msgVar = new msg(jqaVar);
                    gd9 gd9Var = new gd9((byte) 1);
                    tfhVar.I(gd9Var);
                    HashMap hashMap = new HashMap(gd9Var.b);
                    HashMap hashMap2 = new HashMap(gd9Var.c);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        bjfVar = new bjf(byteArrayOutputStream, hashMap, hashMap2);
                        f68Var = (f68) hashMap.get(msg.class);
                    } catch (IOException unused) {
                    }
                    if (f68Var == null) {
                        throw new la4("No encoder for ".concat(String.valueOf(msg.class)));
                    }
                    f68Var.a(msgVar, bjfVar);
                    return byteArrayOutputStream.toByteArray();
                } catch (UnsupportedEncodingException e) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
                }
            case 14:
                jgg jggVar = jgg.n;
                dr drVar = (dr) this.c;
                ((u2h) this.d).h = false;
                u2h u2hVar2 = (u2h) this.d;
                u2hVar2.f = Boolean.FALSE;
                drVar.a = new ibh(u2hVar2);
                try {
                    tfh.V3();
                    u3h u3hVar = new u3h(drVar);
                    gd9 gd9Var2 = new gd9((byte) 3);
                    jggVar.c(gd9Var2);
                    HashMap hashMap3 = new HashMap(gd9Var2.b);
                    HashMap hashMap4 = new HashMap(gd9Var2.c);
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        dvfVar = new dvf(byteArrayOutputStream2, hashMap3, hashMap4);
                        f68Var2 = (f68) hashMap3.get(u3h.class);
                    } catch (IOException unused2) {
                    }
                    if (f68Var2 == null) {
                        throw new la4("No encoder for ".concat(String.valueOf(u3h.class)));
                    }
                    f68Var2.a(u3hVar, dvfVar);
                    return byteArrayOutputStream2.toByteArray();
                } catch (UnsupportedEncodingException e2) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e2);
                }
            default:
                qr5 qr5Var = qr5.x;
                f0e f0eVar = (f0e) this.c;
                ((u2h) this.d).h = false;
                u2h u2hVar3 = (u2h) this.d;
                u2hVar3.f = Boolean.FALSE;
                f0eVar.b = new enh(u2hVar3);
                try {
                    gph.e();
                    wfh wfhVar = new wfh(f0eVar);
                    gd9 gd9Var3 = new gd9((byte) 2);
                    qr5Var.c(gd9Var3);
                    HashMap hashMap5 = new HashMap(gd9Var3.b);
                    HashMap hashMap6 = new HashMap(gd9Var3.c);
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    try {
                        zsfVar = new zsf(byteArrayOutputStream3, hashMap5, hashMap6);
                        f68Var3 = (f68) hashMap5.get(wfh.class);
                    } catch (IOException unused3) {
                    }
                    if (f68Var3 == null) {
                        throw new la4("No encoder for ".concat(String.valueOf(wfh.class)));
                    }
                    f68Var3.a(wfhVar, zsfVar);
                    return byteArrayOutputStream3.toByteArray();
                } catch (UnsupportedEncodingException e3) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e3);
                }
        }
    }

    @Override // wn0
    public final int l() {
        int l = ((dt1) this.c).l();
        boolean z = this.b;
        float f = ChatActivityEnterView.s9;
        return fr2.f(((s) this.d).O2.getAlpha(), fr2.p(l, Math.max(Color.alpha(l), z ? q28.D3 : q28.I3)), z ? -394624370 : -253104912);
    }

    @Override // wn0
    public final int l0() {
        int l0 = ((dt1) this.c).l0();
        return Color.alpha(l0) != 0 ? l0 : this.b ? 536870911 : 1308622847;
    }

    @Override // wn0
    public final float n1() {
        return Math.max(1.0f, an.O(0.5f));
    }

    @Override // wn0
    public final int o1() {
        return 0;
    }

    @Override // wn0
    public final int y0() {
        return this.b ? 620756991 : 385875968;
    }

    public rz(zi4 zi4Var, yk6 yk6Var) {
        this.a = (byte) 12;
        this.d = zi4Var;
        this.b = true;
        this.c = yk6Var;
    }

    public /* synthetic */ rz(d5b d5bVar, Object obj, byte b) {
        this.a = b;
        this.d = d5bVar;
        this.c = obj;
    }

    public /* synthetic */ rz(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public rz(dr drVar, int i) {
        this.a = (byte) 14;
        this.d = new u2h();
        this.c = drVar;
        tfh.V3();
        this.b = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public rz(jqa jqaVar, int i) {
        this.a = (byte) 13;
        this.d = new u2h();
        this.c = jqaVar;
        m9h.A4();
        this.b = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public rz(f0e f0eVar, int i) {
        this.a = (byte) 16;
        this.d = new u2h();
        this.c = f0eVar;
        gph.e();
        this.b = i;
    }

    public /* synthetic */ rz() {
        this.a = (byte) 4;
    }

    public rz(raa raaVar) {
        this.a = (byte) 8;
        this.c = raaVar;
        this.d = new nq();
    }

    public rz(View view, float f) {
        this.a = (byte) 2;
        hs4 hs4Var = new hs4(view, (byte) 0);
        this.c = hs4Var;
        hs4Var.w(f);
        c93 c93Var = c93.h;
        hs4Var.m(0.3f, 420L, 6.0f, c93Var);
        hs4Var.B = 0.2f;
        hs4Var.K = true;
        hs4Var.N = an.M(4000.0f);
        hs4Var.L = true;
        go goVar = new go(view, 0L, 220L, c93Var);
        this.d = goVar;
        goVar.f(true, 0.0f);
    }

    public rz(xu2 xu2Var, qu2 qu2Var) {
        this.a = (byte) 3;
        this.c = new Object();
        this.d = new ArrayList();
    }

    public rz(String str) {
        this.a = (byte) 11;
        this.c = str;
        this.d = null;
        this.b = false;
    }

    public rz(qz qzVar, qz qzVar2) {
        this.a = (byte) 0;
        this.c = qzVar;
        this.d = qzVar2;
        this.b = true;
    }

    public rz(byte[] bArr) {
        this.a = (byte) 11;
        Objects.requireNonNull(bArr);
        this.d = bArr;
        this.c = null;
        this.b = true;
    }

    public rz(tx1 tx1Var, bp0 bp0Var) {
        this.a = (byte) 1;
        this.c = tx1Var;
        this.d = bp0Var;
    }

    public rz(mse mseVar) {
        this.a = (byte) 10;
        this.d = mseVar;
        this.c = new int[2];
    }
}
