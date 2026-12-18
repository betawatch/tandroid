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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ty implements yy6, zm0, qp9 {
    public final /* synthetic */ byte a;
    public boolean b;
    public Object c;
    public Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public ty(ByteBuffer byteBuffer, int i, RectF rectF) {
        this.a = (byte) 9;
        this.c = rectF;
        this.b = i;
        try {
            this.d = File.createTempFile("paint", ".bin", a.b.getCacheDir());
        } catch (Exception e) {
            pj4.g(e, true);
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
                pj4.g(e2, true);
            }
        }
    }

    @Override // zm0
    public final int C1() {
        return ((ms1) this.c).C1();
    }

    @Override // zm0
    public final int G0() {
        int G0 = ((ms1) this.c).G0();
        return Color.alpha(G0) != 0 ? G0 : this.b ? 318767103 : 788529151;
    }

    @Override // zm0
    public final float J0() {
        return -1.0f;
    }

    @Override // zm0
    public final float K0() {
        return -1.0f;
    }

    @Override // zm0
    public final int O() {
        int O = ((ms1) this.c).O();
        return Color.alpha(O) != 0 ? O : this.b ? 536870911 : 1308622847;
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

    @Override // qp9
    public final void accept(Object obj, Object obj2) {
        vj6 vj6Var;
        boolean z;
        rde rdeVar = (rde) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        synchronized (this) {
            vj6Var = ((xj6) this.c).b;
            z = this.b;
            ((xj6) this.c).b = null;
        }
        if (vj6Var == null) {
            taskCompletionSource.setResult(Boolean.FALSE);
        } else {
            en2.w(rdeVar, vj6Var, z, taskCompletionSource);
        }
    }

    @Override // yy6
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final uy b(fq fqVar) {
        MediaCodec mediaCodec;
        bz6 wyVar;
        int i;
        uy uyVar;
        String str = ((dz6) fqVar.a).a;
        uy uyVar2 = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodec = MediaCodec.createByCodecName(str);
            try {
                if (!this.b || Build.VERSION.SDK_INT < 36) {
                    wyVar = new wy(mediaCodec, (HandlerThread) ((sy) this.d).get());
                    i = 0;
                } else {
                    wyVar = new it8(mediaCodec, (byte) 23);
                    i = 4;
                }
                uyVar = new uy(mediaCodec, (HandlerThread) ((sy) this.c).get(), wyVar, (iu6) fqVar.f);
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            e = e2;
            mediaCodec = null;
        }
        try {
            Trace.endSection();
            Surface surface = (Surface) fqVar.d;
            if (surface == null && ((dz6) fqVar.a).h && Build.VERSION.SDK_INT >= 35) {
                i |= 8;
            }
            uyVar.b((MediaFormat) fqVar.b, surface, (MediaCrypto) fqVar.e, i);
            return uyVar;
        } catch (Exception e3) {
            e = e3;
            uyVar2 = uyVar;
            if (uyVar2 != null) {
                uyVar2.release();
            } else if (mediaCodec != null) {
                mediaCodec.release();
            }
            throw e;
        }
    }

    public final void d(Canvas canvas, float f, float f2, float f3, float f4, int i, Shader shader, int i2) {
        kr4 kr4Var = (kr4) this.c;
        float f5 = ((hn) this.d).c;
        if (f5 <= 0.0f || f2 <= f) {
            return;
        }
        TextPaint textPaint = kr4Var.a;
        TextPaint textPaint2 = kr4Var.a;
        if (Math.abs(textPaint.getTextSize() - f4) > 0.1f) {
            kr4Var.w(f4);
        }
        kr4Var.u(i);
        float c = kr4Var.c();
        if (c > 0.0f) {
            float min = Math.min(1.0f, (f2 - f) / c);
            int ceil = (int) Math.ceil(f4);
            if (on6.a0) {
                f = f2 - (c * min);
            }
            canvas.save();
            canvas.translate(f, f3);
            canvas.scale(min, min);
            kr4Var.setBounds(0, -ceil, cm.M(4000.0f), ceil);
            kr4Var.C = (int) (i2 * f5);
            Shader shader2 = textPaint2.getShader();
            if (shader != null) {
                textPaint2.setShader(shader);
            }
            kr4Var.draw(canvas);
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
        kaa kaaVar = (kaa) this.c;
        gf6 m = kaaVar.m();
        if (m.b != ve6.b) {
            wzb.b("Restarter must be created only during owner's initialization stage");
            return;
        }
        m.a(new xl9(kaaVar, (byte) 0));
        final pp ppVar = (pp) this.d;
        if (ppVar.c) {
            wzb.b("SavedStateRegistry was already attached.");
            return;
        }
        m.a(new bf6() { // from class: haa
            @Override // bf6
            public final void b(ef6 ef6Var, ue6 ue6Var) {
                ue6 ue6Var2 = ue6.ON_START;
                pp ppVar2 = pp.this;
                if (ue6Var == ue6Var2) {
                    ppVar2.e = true;
                } else if (ue6Var == ue6.ON_STOP) {
                    ppVar2.e = false;
                }
            }
        });
        ppVar.c = true;
        this.b = true;
    }

    public final void g(Bundle bundle) {
        if (!this.b) {
            f();
        }
        gf6 m = ((kaa) this.c).m();
        if (m.b.compareTo(ve6.d) >= 0) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + m.b).toString());
        }
        pp ppVar = (pp) this.d;
        if (!ppVar.c) {
            wzb.b("You must call performAttach() before calling performRestore(Bundle).");
        } else if (ppVar.d) {
            wzb.b("SavedStateRegistry was already restored.");
        } else {
            ppVar.a = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
            ppVar.d = true;
        }
    }

    public final void h(Bundle bundle) {
        pp ppVar = (pp) this.d;
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = (Bundle) ppVar.a;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        a9a a9aVar = (a9a) ppVar.f;
        y8a y8aVar = new y8a(a9aVar);
        a9aVar.c.put(y8aVar, Boolean.FALSE);
        while (y8aVar.hasNext()) {
            Map.Entry entry = (Map.Entry) y8aVar.next();
            bundle2.putBundle((String) entry.getKey(), ((jaa) entry.getValue()).c());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    public final void i(CharSequence charSequence, boolean z) {
        kr4 kr4Var = (kr4) this.c;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z2 = !isEmpty;
        if (!isEmpty) {
            kr4Var.t(charSequence, z && this.b && !on6.a0, true);
        }
        if (this.b != z2) {
            this.b = z2;
            if (!z) {
                ((hn) this.d).f(z2, true);
            }
        }
        kr4Var.invalidateSelf();
    }

    @Override // zm0
    public final int j() {
        int j = ((ms1) this.c).j();
        boolean z = this.b;
        float f = ChatActivityEnterView.j9;
        return lq2.f(((s) this.d).I2.getAlpha(), lq2.o(j, Math.max(Color.alpha(j), z ? v18.D3 : v18.H3)), z ? -394624370 : -253104912);
    }

    public final synchronized xj6 k() {
        return (xj6) this.c;
    }

    public final byte[] l() {
        vyd vydVar;
        j58 j58Var;
        vae vaeVar;
        j58 j58Var2;
        r8e r8eVar;
        j58 j58Var3;
        switch (this.a) {
            case 13:
                pvf pvfVar = pvf.h;
                zjd zjdVar = (zjd) this.c;
                ((qif) this.d).h = false;
                qif qifVar = (qif) this.d;
                qifVar.f = Boolean.FALSE;
                zjdVar.b = new cjf(qifVar);
                try {
                    ipf.A4();
                    i8f i8fVar = new i8f(zjdVar);
                    rc9 rc9Var = new rc9((byte) 1);
                    pvfVar.M(rc9Var);
                    HashMap hashMap = new HashMap(rc9Var.b);
                    HashMap hashMap2 = new HashMap(rc9Var.c);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        vydVar = new vyd(byteArrayOutputStream, hashMap, hashMap2);
                        j58Var = (j58) hashMap.get(i8f.class);
                    } catch (IOException unused) {
                    }
                    if (j58Var == null) {
                        throw new l94("No encoder for ".concat(String.valueOf(i8f.class)));
                    }
                    j58Var.a(i8fVar, vydVar);
                    return byteArrayOutputStream.toByteArray();
                } catch (UnsupportedEncodingException e) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
                }
            case 14:
                ewe eweVar = ewe.n;
                fq fqVar = (fq) this.c;
                ((qif) this.d).h = false;
                qif qifVar2 = (qif) this.d;
                qifVar2.f = Boolean.FALSE;
                fqVar.a = new erf(qifVar2);
                try {
                    pvf.a4();
                    qjf qjfVar = new qjf(fqVar);
                    rc9 rc9Var2 = new rc9((byte) 3);
                    eweVar.c(rc9Var2);
                    HashMap hashMap3 = new HashMap(rc9Var2.b);
                    HashMap hashMap4 = new HashMap(rc9Var2.c);
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        vaeVar = new vae(byteArrayOutputStream2, hashMap3, hashMap4);
                        j58Var2 = (j58) hashMap3.get(qjf.class);
                    } catch (IOException unused2) {
                    }
                    if (j58Var2 == null) {
                        throw new l94("No encoder for ".concat(String.valueOf(qjf.class)));
                    }
                    j58Var2.a(qjfVar, vaeVar);
                    return byteArrayOutputStream2.toByteArray();
                } catch (UnsupportedEncodingException e2) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e2);
                }
            default:
                uq5 uq5Var = uq5.x;
                wk4 wk4Var = (wk4) this.c;
                ((qif) this.d).h = false;
                qif qifVar3 = (qif) this.d;
                qifVar3.f = Boolean.FALSE;
                wk4Var.a = new b3g(qifVar3);
                try {
                    c5g.a();
                    svf svfVar = new svf(wk4Var);
                    rc9 rc9Var3 = new rc9((byte) 2);
                    uq5Var.c(rc9Var3);
                    HashMap hashMap5 = new HashMap(rc9Var3.b);
                    HashMap hashMap6 = new HashMap(rc9Var3.c);
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    try {
                        r8eVar = new r8e(byteArrayOutputStream3, hashMap5, hashMap6);
                        j58Var3 = (j58) hashMap5.get(svf.class);
                    } catch (IOException unused3) {
                    }
                    if (j58Var3 == null) {
                        throw new l94("No encoder for ".concat(String.valueOf(svf.class)));
                    }
                    j58Var3.a(svfVar, r8eVar);
                    return byteArrayOutputStream3.toByteArray();
                } catch (UnsupportedEncodingException e3) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e3);
                }
        }
    }

    @Override // zm0
    public final float n1() {
        return Math.max(1.0f, cm.O(0.5f));
    }

    @Override // zm0
    public final int o1() {
        return 0;
    }

    @Override // zm0
    public final int z0() {
        return this.b ? 620756991 : 385875968;
    }

    public ty(di4 di4Var, xj6 xj6Var) {
        this.a = (byte) 12;
        this.d = di4Var;
        this.b = true;
        this.c = xj6Var;
    }

    public /* synthetic */ ty(m4b m4bVar, Object obj, byte b) {
        this.a = b;
        this.d = m4bVar;
        this.c = obj;
    }

    public /* synthetic */ ty(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ty(fq fqVar, int i) {
        this.a = (byte) 14;
        this.d = new qif();
        this.c = fqVar;
        pvf.a4();
        this.b = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ty(wk4 wk4Var, int i) {
        this.a = (byte) 16;
        this.d = new qif();
        this.c = wk4Var;
        c5g.a();
        this.b = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ty(zjd zjdVar, int i) {
        this.a = (byte) 13;
        this.d = new qif();
        this.c = zjdVar;
        ipf.A4();
        this.b = i;
    }

    public /* synthetic */ ty() {
        this.a = (byte) 4;
    }

    public ty(kaa kaaVar) {
        this.a = (byte) 8;
        this.c = kaaVar;
        this.d = new pp();
    }

    public ty(View view, float f) {
        this.a = (byte) 2;
        kr4 kr4Var = new kr4(view, (byte) 0);
        this.c = kr4Var;
        kr4Var.w(f);
        i83 i83Var = i83.h;
        kr4Var.m(0.3f, 420L, 6.0f, i83Var);
        kr4Var.B = 0.2f;
        kr4Var.K = true;
        kr4Var.N = cm.M(4000.0f);
        kr4Var.L = true;
        hn hnVar = new hn(view, 0L, 220L, i83Var);
        this.d = hnVar;
        hnVar.e(true, 0.0f);
    }

    public ty(du2 du2Var, wt2 wt2Var) {
        this.a = (byte) 3;
        this.c = new Object();
        this.d = new ArrayList();
    }

    public ty(String str) {
        this.a = (byte) 11;
        this.c = str;
        this.d = null;
        this.b = false;
    }

    public ty(sy syVar, sy syVar2) {
        this.a = (byte) 0;
        this.c = syVar;
        this.d = syVar2;
        this.b = true;
    }

    public ty(byte[] bArr) {
        this.a = (byte) 11;
        Objects.requireNonNull(bArr);
        this.d = bArr;
        this.c = null;
        this.b = true;
    }

    public ty(cx1 cx1Var, fo0 fo0Var) {
        this.a = (byte) 1;
        this.c = cx1Var;
        this.d = fo0Var;
    }

    public ty(j8d j8dVar) {
        this.a = (byte) 10;
        this.d = j8dVar;
        this.c = new int[2];
    }
}
