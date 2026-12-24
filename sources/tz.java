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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class tz implements j07, ao0, ir9 {
    public final /* synthetic */ byte a;
    public boolean b;
    public Object c;
    public Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public tz(ByteBuffer byteBuffer, int i, RectF rectF) {
        this.a = (byte) 9;
        this.c = rectF;
        this.b = i;
        try {
            this.d = File.createTempFile("paint", ".bin", a.b.getCacheDir());
        } catch (Exception e) {
            tk4.g(e, true);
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
                tk4.g(e2, true);
            }
        }
    }

    @Override // ao0
    public final int B1() {
        return ((kt1) this.c).B1();
    }

    @Override // ao0
    public final int F0() {
        int F0 = ((kt1) this.c).F0();
        return Color.alpha(F0) != 0 ? F0 : this.b ? 318767103 : 788529151;
    }

    @Override // ao0
    public final float J0() {
        return -1.0f;
    }

    @Override // ao0
    public final float K0() {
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

    @Override // ir9
    public final void accept(Object obj, Object obj2) {
        el6 el6Var;
        boolean z;
        ige igeVar = (ige) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        synchronized (this) {
            el6Var = ((gl6) this.c).b;
            z = this.b;
            ((gl6) this.c).b = null;
        }
        if (el6Var == null) {
            taskCompletionSource.setResult(Boolean.FALSE);
        } else {
            ho2.x(igeVar, el6Var, z, taskCompletionSource);
        }
    }

    @Override // j07
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final uz b(fr frVar) {
        MediaCodec mediaCodec;
        m07 wzVar;
        int i;
        uz uzVar;
        String str = ((o07) frVar.a).a;
        uz uzVar2 = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodec = MediaCodec.createByCodecName(str);
            try {
                if (!this.b || Build.VERSION.SDK_INT < 36) {
                    wzVar = new wz(mediaCodec, (HandlerThread) ((sz) this.d).get());
                    i = 0;
                } else {
                    wzVar = new dw8(mediaCodec, (byte) 24);
                    i = 4;
                }
                uzVar = new uz(mediaCodec, (HandlerThread) ((sz) this.c).get(), wzVar, (sv6) frVar.f);
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            e = e2;
            mediaCodec = null;
        }
        try {
            Trace.endSection();
            Surface surface = (Surface) frVar.d;
            if (surface == null && ((o07) frVar.a).h && Build.VERSION.SDK_INT >= 35) {
                i |= 8;
            }
            uzVar.b((MediaFormat) frVar.b, surface, (MediaCrypto) frVar.e, i);
            return uzVar;
        } catch (Exception e3) {
            e = e3;
            uzVar2 = uzVar;
            if (uzVar2 != null) {
                uzVar2.release();
            } else if (mediaCodec != null) {
                mediaCodec.release();
            }
            throw e;
        }
    }

    public final void d(Canvas canvas, float f, float f2, float f3, float f4, int i, Shader shader, int i2) {
        qs4 qs4Var = (qs4) this.c;
        float f5 = ((io) this.d).c;
        if (f5 <= 0.0f || f2 <= f) {
            return;
        }
        TextPaint textPaint = qs4Var.a;
        TextPaint textPaint2 = qs4Var.a;
        if (Math.abs(textPaint.getTextSize() - f4) > 0.1f) {
            qs4Var.w(f4);
        }
        qs4Var.u(i);
        float c = qs4Var.c();
        if (c > 0.0f) {
            float min = Math.min(1.0f, (f2 - f) / c);
            int ceil = (int) Math.ceil(f4);
            if (xo6.a0) {
                f = f2 - (c * min);
            }
            canvas.save();
            canvas.translate(f, f3);
            canvas.scale(min, min);
            qs4Var.setBounds(0, -ceil, cn.M(4000.0f), ceil);
            qs4Var.C = (int) (i2 * f5);
            Shader shader2 = textPaint2.getShader();
            if (shader != null) {
                textPaint2.setShader(shader);
            }
            qs4Var.draw(canvas);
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
        yba ybaVar = (yba) this.c;
        pg6 m = ybaVar.m();
        if (m.b != eg6.b) {
            w5c.h("Restarter must be created only during owner's initialization stage");
            return;
        }
        m.a(new rn9(ybaVar, (byte) 0));
        final pq pqVar = (pq) this.d;
        if (pqVar.c) {
            w5c.h("SavedStateRegistry was already attached.");
            return;
        }
        m.a(new kg6() { // from class: vba
            @Override // kg6
            public final void b(ng6 ng6Var, dg6 dg6Var) {
                dg6 dg6Var2 = dg6.ON_START;
                pq pqVar2 = pq.this;
                if (dg6Var == dg6Var2) {
                    pqVar2.e = true;
                } else if (dg6Var == dg6.ON_STOP) {
                    pqVar2.e = false;
                }
            }
        });
        pqVar.c = true;
        this.b = true;
    }

    public final void g(Bundle bundle) {
        if (!this.b) {
            f();
        }
        pg6 m = ((yba) this.c).m();
        if (m.b.compareTo(eg6.d) >= 0) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + m.b).toString());
        }
        pq pqVar = (pq) this.d;
        if (!pqVar.c) {
            w5c.h("You must call performAttach() before calling performRestore(Bundle).");
        } else if (pqVar.d) {
            w5c.h("SavedStateRegistry was already restored.");
        } else {
            pqVar.a = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
            pqVar.d = true;
        }
    }

    public final void h(Bundle bundle) {
        pq pqVar = (pq) this.d;
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = (Bundle) pqVar.a;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        oaa oaaVar = (oaa) pqVar.f;
        maa maaVar = new maa(oaaVar);
        oaaVar.c.put(maaVar, Boolean.FALSE);
        while (maaVar.hasNext()) {
            Map.Entry entry = (Map.Entry) maaVar.next();
            bundle2.putBundle((String) entry.getKey(), ((xba) entry.getValue()).c());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    @Override // ao0
    public final int i() {
        int i = ((kt1) this.c).i();
        boolean z = this.b;
        float f = ChatActivityEnterView.s9;
        return or2.f(((s) this.d).I2.getAlpha(), or2.p(i, Math.max(Color.alpha(i), z ? j38.D3 : j38.I3)), z ? -394624370 : -253104912);
    }

    public final void j(CharSequence charSequence, boolean z) {
        qs4 qs4Var = (qs4) this.c;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z2 = !isEmpty;
        if (!isEmpty) {
            qs4Var.t(charSequence, z && this.b && !xo6.a0, true);
        }
        if (this.b != z2) {
            this.b = z2;
            if (!z) {
                ((io) this.d).g(z2, true);
            }
        }
        qs4Var.invalidateSelf();
    }

    public final synchronized gl6 k() {
        return (gl6) this.c;
    }

    @Override // ao0
    public final int k0() {
        int k0 = ((kt1) this.c).k0();
        return Color.alpha(k0) != 0 ? k0 : this.b ? 536870911 : 1308622847;
    }

    public final byte[] l() {
        j1e j1eVar;
        y68 y68Var;
        lde ldeVar;
        y68 y68Var2;
        gbe gbeVar;
        y68 y68Var3;
        switch (this.a) {
            case 13:
                cyf cyfVar = cyf.h;
                omd omdVar = (omd) this.c;
                ((dlf) this.d).h = false;
                dlf dlfVar = (dlf) this.d;
                dlfVar.f = Boolean.FALSE;
                omdVar.b = new plf(dlfVar);
                try {
                    vrf.A4();
                    vaf vafVar = new vaf(omdVar);
                    je9 je9Var = new je9((byte) 1);
                    cyfVar.L(je9Var);
                    HashMap hashMap = new HashMap(je9Var.b);
                    HashMap hashMap2 = new HashMap(je9Var.c);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        j1eVar = new j1e(byteArrayOutputStream, hashMap, hashMap2);
                        y68Var = (y68) hashMap.get(vaf.class);
                    } catch (IOException unused) {
                    }
                    if (y68Var == null) {
                        throw new sa4("No encoder for ".concat(String.valueOf(vaf.class)));
                    }
                    y68Var.a(vafVar, j1eVar);
                    return byteArrayOutputStream.toByteArray();
                } catch (UnsupportedEncodingException e) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
                }
            case 14:
                sye syeVar = sye.n;
                fr frVar = (fr) this.c;
                ((dlf) this.d).h = false;
                dlf dlfVar2 = (dlf) this.d;
                dlfVar2.f = Boolean.FALSE;
                frVar.a = new rtf(dlfVar2);
                try {
                    cyf.V3();
                    dmf dmfVar = new dmf(frVar);
                    je9 je9Var2 = new je9((byte) 3);
                    syeVar.c(je9Var2);
                    HashMap hashMap3 = new HashMap(je9Var2.b);
                    HashMap hashMap4 = new HashMap(je9Var2.c);
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        ldeVar = new lde(byteArrayOutputStream2, hashMap3, hashMap4);
                        y68Var2 = (y68) hashMap3.get(dmf.class);
                    } catch (IOException unused2) {
                    }
                    if (y68Var2 == null) {
                        throw new sa4("No encoder for ".concat(String.valueOf(dmf.class)));
                    }
                    y68Var2.a(dmfVar, ldeVar);
                    return byteArrayOutputStream2.toByteArray();
                } catch (UnsupportedEncodingException e2) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e2);
                }
            default:
                bs5 bs5Var = bs5.x;
                oic oicVar = (oic) this.c;
                ((dlf) this.d).h = false;
                dlf dlfVar3 = (dlf) this.d;
                dlfVar3.f = Boolean.FALSE;
                oicVar.b = new n5g(dlfVar3);
                try {
                    o7g.a();
                    fyf fyfVar = new fyf(oicVar);
                    je9 je9Var3 = new je9((byte) 2);
                    bs5Var.c(je9Var3);
                    HashMap hashMap5 = new HashMap(je9Var3.b);
                    HashMap hashMap6 = new HashMap(je9Var3.c);
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    try {
                        gbeVar = new gbe(byteArrayOutputStream3, hashMap5, hashMap6);
                        y68Var3 = (y68) hashMap5.get(fyf.class);
                    } catch (IOException unused3) {
                    }
                    if (y68Var3 == null) {
                        throw new sa4("No encoder for ".concat(String.valueOf(fyf.class)));
                    }
                    y68Var3.a(fyfVar, gbeVar);
                    return byteArrayOutputStream3.toByteArray();
                } catch (UnsupportedEncodingException e3) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e3);
                }
        }
    }

    @Override // ao0
    public final float l1() {
        return Math.max(1.0f, cn.O(0.5f));
    }

    @Override // ao0
    public final int m1() {
        return 0;
    }

    @Override // ao0
    public final int y0() {
        return this.b ? 620756991 : 385875968;
    }

    public tz(hj4 hj4Var, gl6 gl6Var) {
        this.a = (byte) 12;
        this.d = hj4Var;
        this.b = true;
        this.c = gl6Var;
    }

    public /* synthetic */ tz(j6b j6bVar, Object obj, byte b) {
        this.a = b;
        this.d = j6bVar;
        this.c = obj;
    }

    public /* synthetic */ tz(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public tz(fr frVar, int i) {
        this.a = (byte) 14;
        this.d = new dlf();
        this.c = frVar;
        cyf.V3();
        this.b = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public tz(oic oicVar, int i) {
        this.a = (byte) 16;
        this.d = new dlf();
        this.c = oicVar;
        o7g.a();
        this.b = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public tz(omd omdVar, int i) {
        this.a = (byte) 13;
        this.d = new dlf();
        this.c = omdVar;
        vrf.A4();
        this.b = i;
    }

    public /* synthetic */ tz() {
        this.a = (byte) 4;
    }

    public tz(yba ybaVar) {
        this.a = (byte) 8;
        this.c = ybaVar;
        this.d = new pq();
    }

    public tz(View view, float f) {
        this.a = (byte) 2;
        qs4 qs4Var = new qs4(view, (byte) 0);
        this.c = qs4Var;
        qs4Var.w(f);
        m93 m93Var = m93.h;
        qs4Var.m(0.3f, 420L, 6.0f, m93Var);
        qs4Var.B = 0.2f;
        qs4Var.K = true;
        qs4Var.N = cn.M(4000.0f);
        qs4Var.L = true;
        io ioVar = new io(view, 0L, 220L, m93Var);
        this.d = ioVar;
        ioVar.f(true, 0.0f);
    }

    public tz(gv2 gv2Var, zu2 zu2Var) {
        this.a = (byte) 3;
        this.c = new Object();
        this.d = new ArrayList();
    }

    public tz(String str) {
        this.a = (byte) 11;
        this.c = str;
        this.d = null;
        this.b = false;
    }

    public tz(sz szVar, sz szVar2) {
        this.a = (byte) 0;
        this.c = szVar;
        this.d = szVar2;
        this.b = true;
    }

    public tz(byte[] bArr) {
        this.a = (byte) 11;
        Objects.requireNonNull(bArr);
        this.d = bArr;
        this.c = null;
        this.b = true;
    }

    public tz(by1 by1Var, fp0 fp0Var) {
        this.a = (byte) 1;
        this.c = by1Var;
        this.d = fp0Var;
    }

    public tz(vad vadVar) {
        this.a = (byte) 10;
        this.d = vadVar;
        this.c = new int[2];
    }
}
