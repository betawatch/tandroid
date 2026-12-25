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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class tz implements uz6, zn0, iq9 {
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
            rk4.g(e, true);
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
                rk4.g(e2, true);
            }
        }
    }

    @Override // zn0
    public final int A1() {
        return ((it1) this.c).A1();
    }

    @Override // zn0
    public final int E0() {
        int E0 = ((it1) this.c).E0();
        return Color.alpha(E0) != 0 ? E0 : this.b ? 318767103 : 788529151;
    }

    @Override // zn0
    public final float I0() {
        return -1.0f;
    }

    @Override // zn0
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

    @Override // iq9
    public final void accept(Object obj, Object obj2) {
        cl6 cl6Var;
        boolean z;
        zee zeeVar = (zee) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        synchronized (this) {
            cl6Var = ((el6) this.c).b;
            z = this.b;
            ((el6) this.c).b = null;
        }
        if (cl6Var == null) {
            taskCompletionSource.setResult(Boolean.FALSE);
        } else {
            fo2.x(zeeVar, cl6Var, z, taskCompletionSource);
        }
    }

    @Override // uz6
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final uz b(fr frVar) {
        MediaCodec mediaCodec;
        xz6 wzVar;
        int i;
        uz uzVar;
        String str = ((zz6) frVar.a).a;
        uz uzVar2 = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodec = MediaCodec.createByCodecName(str);
            try {
                if (!this.b || Build.VERSION.SDK_INT < 36) {
                    wzVar = new wz(mediaCodec, (HandlerThread) ((sz) this.d).get());
                    i = 0;
                } else {
                    wzVar = new dv8(mediaCodec, (byte) 24);
                    i = 4;
                }
                uzVar = new uz(mediaCodec, (HandlerThread) ((sz) this.c).get(), wzVar, (pv6) frVar.f);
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
            if (surface == null && ((zz6) frVar.a).h && Build.VERSION.SDK_INT >= 35) {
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
        os4 os4Var = (os4) this.c;
        float f5 = ((io) this.d).c;
        if (f5 <= 0.0f || f2 <= f) {
            return;
        }
        TextPaint textPaint = os4Var.a;
        TextPaint textPaint2 = os4Var.a;
        if (Math.abs(textPaint.getTextSize() - f4) > 0.1f) {
            os4Var.w(f4);
        }
        os4Var.u(i);
        float c = os4Var.c();
        if (c > 0.0f) {
            float min = Math.min(1.0f, (f2 - f) / c);
            int ceil = (int) Math.ceil(f4);
            if (uo6.a0) {
                f = f2 - (c * min);
            }
            canvas.save();
            canvas.translate(f, f3);
            canvas.scale(min, min);
            os4Var.setBounds(0, -ceil, cn.M(4000.0f), ceil);
            os4Var.C = (int) (i2 * f5);
            Shader shader2 = textPaint2.getShader();
            if (shader != null) {
                textPaint2.setShader(shader);
            }
            os4Var.draw(canvas);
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
        yaa yaaVar = (yaa) this.c;
        mg6 m = yaaVar.m();
        if (m.b != bg6.b) {
            qac.g("Restarter must be created only during owner's initialization stage");
            return;
        }
        m.a(new rm9(yaaVar, (byte) 0));
        final pq pqVar = (pq) this.d;
        if (pqVar.c) {
            qac.g("SavedStateRegistry was already attached.");
            return;
        }
        m.a(new hg6() { // from class: vaa
            @Override // hg6
            public final void b(kg6 kg6Var, ag6 ag6Var) {
                ag6 ag6Var2 = ag6.ON_START;
                pq pqVar2 = pq.this;
                if (ag6Var == ag6Var2) {
                    pqVar2.e = true;
                } else if (ag6Var == ag6.ON_STOP) {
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
        mg6 m = ((yaa) this.c).m();
        if (m.b.compareTo(bg6.d) >= 0) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + m.b).toString());
        }
        pq pqVar = (pq) this.d;
        if (!pqVar.c) {
            qac.g("You must call performAttach() before calling performRestore(Bundle).");
        } else if (pqVar.d) {
            qac.g("SavedStateRegistry was already restored.");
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
        o9a o9aVar = (o9a) pqVar.f;
        m9a m9aVar = new m9a(o9aVar);
        o9aVar.c.put(m9aVar, Boolean.FALSE);
        while (m9aVar.hasNext()) {
            Map.Entry entry = (Map.Entry) m9aVar.next();
            bundle2.putBundle((String) entry.getKey(), ((xaa) entry.getValue()).c());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    @Override // zn0
    public final int i() {
        int i = ((it1) this.c).i();
        boolean z = this.b;
        float f = ChatActivityEnterView.s9;
        return mr2.f(((s) this.d).O2.getAlpha(), mr2.p(i, Math.max(Color.alpha(i), z ? v28.D3 : v28.I3)), z ? -394624370 : -253104912);
    }

    public final void j(CharSequence charSequence, boolean z) {
        os4 os4Var = (os4) this.c;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z2 = !isEmpty;
        if (!isEmpty) {
            os4Var.t(charSequence, z && this.b && !uo6.a0, true);
        }
        if (this.b != z2) {
            this.b = z2;
            if (!z) {
                ((io) this.d).g(z2, true);
            }
        }
        os4Var.invalidateSelf();
    }

    @Override // zn0
    public final int j0() {
        int j0 = ((it1) this.c).j0();
        return Color.alpha(j0) != 0 ? j0 : this.b ? 536870911 : 1308622847;
    }

    public final synchronized el6 k() {
        return (el6) this.c;
    }

    @Override // zn0
    public final float k1() {
        return Math.max(1.0f, cn.O(0.5f));
    }

    public final byte[] l() {
        a0e a0eVar;
        k68 k68Var;
        cce cceVar;
        k68 k68Var2;
        y9e y9eVar;
        k68 k68Var3;
        switch (this.a) {
            case 13:
                twf twfVar = twf.h;
                fld fldVar = (fld) this.c;
                ((ujf) this.d).h = false;
                ujf ujfVar = (ujf) this.d;
                ujfVar.f = Boolean.FALSE;
                fldVar.b = new gkf(ujfVar);
                try {
                    mqf.A4();
                    m9f m9fVar = new m9f(fldVar);
                    kd9 kd9Var = new kd9((byte) 1);
                    twfVar.L(kd9Var);
                    HashMap hashMap = new HashMap(kd9Var.b);
                    HashMap hashMap2 = new HashMap(kd9Var.c);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        a0eVar = new a0e(byteArrayOutputStream, hashMap, hashMap2);
                        k68Var = (k68) hashMap.get(m9f.class);
                    } catch (IOException unused) {
                    }
                    if (k68Var == null) {
                        throw new qa4("No encoder for ".concat(String.valueOf(m9f.class)));
                    }
                    k68Var.a(m9fVar, a0eVar);
                    return byteArrayOutputStream.toByteArray();
                } catch (UnsupportedEncodingException e) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
                }
            case 14:
                jxe jxeVar = jxe.n;
                fr frVar = (fr) this.c;
                ((ujf) this.d).h = false;
                ujf ujfVar2 = (ujf) this.d;
                ujfVar2.f = Boolean.FALSE;
                frVar.a = new isf(ujfVar2);
                try {
                    twf.V3();
                    ukf ukfVar = new ukf(frVar);
                    kd9 kd9Var2 = new kd9((byte) 3);
                    jxeVar.c(kd9Var2);
                    HashMap hashMap3 = new HashMap(kd9Var2.b);
                    HashMap hashMap4 = new HashMap(kd9Var2.c);
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        cceVar = new cce(byteArrayOutputStream2, hashMap3, hashMap4);
                        k68Var2 = (k68) hashMap3.get(ukf.class);
                    } catch (IOException unused2) {
                    }
                    if (k68Var2 == null) {
                        throw new qa4("No encoder for ".concat(String.valueOf(ukf.class)));
                    }
                    k68Var2.a(ukfVar, cceVar);
                    return byteArrayOutputStream2.toByteArray();
                } catch (UnsupportedEncodingException e2) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e2);
                }
            default:
                xr5 xr5Var = xr5.x;
                ehc ehcVar = (ehc) this.c;
                ((ujf) this.d).h = false;
                ujf ujfVar3 = (ujf) this.d;
                ujfVar3.f = Boolean.FALSE;
                ehcVar.b = new e4g(ujfVar3);
                try {
                    f6g.a();
                    wwf wwfVar = new wwf(ehcVar);
                    kd9 kd9Var3 = new kd9((byte) 2);
                    xr5Var.c(kd9Var3);
                    HashMap hashMap5 = new HashMap(kd9Var3.b);
                    HashMap hashMap6 = new HashMap(kd9Var3.c);
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    try {
                        y9eVar = new y9e(byteArrayOutputStream3, hashMap5, hashMap6);
                        k68Var3 = (k68) hashMap5.get(wwf.class);
                    } catch (IOException unused3) {
                    }
                    if (k68Var3 == null) {
                        throw new qa4("No encoder for ".concat(String.valueOf(wwf.class)));
                    }
                    k68Var3.a(wwfVar, y9eVar);
                    return byteArrayOutputStream3.toByteArray();
                } catch (UnsupportedEncodingException e3) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e3);
                }
        }
    }

    @Override // zn0
    public final int l1() {
        return 0;
    }

    @Override // zn0
    public final int x0() {
        return this.b ? 620756991 : 385875968;
    }

    public tz(fj4 fj4Var, el6 el6Var) {
        this.a = (byte) 12;
        this.d = fj4Var;
        this.b = true;
        this.c = el6Var;
    }

    public /* synthetic */ tz(k5b k5bVar, Object obj, byte b) {
        this.a = b;
        this.d = k5bVar;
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
        this.d = new ujf();
        this.c = frVar;
        twf.V3();
        this.b = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public tz(ehc ehcVar, int i) {
        this.a = (byte) 16;
        this.d = new ujf();
        this.c = ehcVar;
        f6g.a();
        this.b = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public tz(fld fldVar, int i) {
        this.a = (byte) 13;
        this.d = new ujf();
        this.c = fldVar;
        mqf.A4();
        this.b = i;
    }

    public /* synthetic */ tz() {
        this.a = (byte) 4;
    }

    public tz(yaa yaaVar) {
        this.a = (byte) 8;
        this.c = yaaVar;
        this.d = new pq();
    }

    public tz(View view, float f) {
        this.a = (byte) 2;
        os4 os4Var = new os4(view, (byte) 0);
        this.c = os4Var;
        os4Var.w(f);
        k93 k93Var = k93.h;
        os4Var.m(0.3f, 420L, 6.0f, k93Var);
        os4Var.B = 0.2f;
        os4Var.K = true;
        os4Var.N = cn.M(4000.0f);
        os4Var.L = true;
        io ioVar = new io(view, 0L, 220L, k93Var);
        this.d = ioVar;
        ioVar.f(true, 0.0f);
    }

    public tz(ev2 ev2Var, xu2 xu2Var) {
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

    public tz(zx1 zx1Var, ep0 ep0Var) {
        this.a = (byte) 1;
        this.c = zx1Var;
        this.d = ep0Var;
    }

    public tz(j9d j9dVar) {
        this.a = (byte) 10;
        this.d = j9dVar;
        this.c = new int[2];
    }
}
