// default package

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.widget.FrameLayout;
import androidx.profileinstaller.ProfileInstallReceiver;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qr8 implements j1f, wn0, ya9, xf9, ake, bl, rz5, id9, sza, kn6, uud, vfa, ya5, of2, mn8, dq9, jcf {
    public final /* synthetic */ byte a;
    public final Object b;

    public qr8(nme nmeVar, lme lmeVar, w63 w63Var) {
        this.a = (byte) 24;
        nmeVar.getClass();
        lmeVar.getClass();
        w63Var.getClass();
        this.b = new sg8(nmeVar, lmeVar, w63Var);
    }

    @Override // of2
    public final boolean A1(ao aoVar) {
        return false;
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        ((fx9) this.b).E0(i, i2, z);
    }

    @Override // sza
    public final c8 D0(String str) {
        v3b v3bVar = ((t0b) this.b).h;
        return v3bVar.d(0, 0, null, str, true, true, v3bVar.q0);
    }

    @Override // wn0
    public final int D1() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                jo0 jo0Var = profileActivity.X5;
                return fqd.q1(profileActivity.t2(), jo0Var.a(jo0Var.b));
            default:
                wn0 f = f();
                wn0 k = k();
                int D1 = f != null ? f.D1() : 0;
                if (k != null) {
                    return fr2.f(((x3b) obj).a, k.D1(), D1);
                }
                return D1;
        }
    }

    @Override // xf9
    public final void E0(yf9 yf9Var) {
        ig9 ig9Var = (ig9) this.b;
        FrameLayout frameLayout = ig9Var.f;
        if (frameLayout != null) {
            frameLayout.removeView(yf9Var);
        }
        if (ig9Var.J == yf9Var) {
            ig9Var.J = null;
        }
        wg9 wg9Var = ig9Var.d;
        if (wg9Var != null) {
            wg9Var.setScanHidden(false);
        }
    }

    @Override // wn0
    public final int F0() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                jo0 jo0Var = profileActivity.X5;
                return fr2.f(profileActivity.t2(), 352321535, jo0Var.a(jo0Var.d));
            default:
                x3b x3bVar = (x3b) obj;
                wn0 f = f();
                int F0 = (f == null || !x3bVar.d.h()) ? 0 : f.F0();
                wn0 k = k();
                if (k != null) {
                    return fr2.f(x3bVar.a, k.F0(), F0);
                }
                return F0;
        }
    }

    @Override // kn6
    public final void G(nn6 nn6Var, long j, long j2) {
        boolean z;
        switch (this.a) {
            case 16:
                bb3 bb3Var = (bb3) this.b;
                synchronized (vnf.b) {
                    z = vnf.c;
                }
                if (z) {
                    bb3Var.a();
                    return;
                } else {
                    bb3Var.a.y(new IOException(new ConcurrentModificationException()));
                    return;
                }
            default:
                yd8 yd8Var = (yd8) nn6Var;
                if (((q26) this.b).a) {
                    skb skbVar = (skb) yd8Var.f;
                    skbVar.getClass();
                    q26 q26Var = (q26) this.b;
                    q26Var.h = skbVar;
                    ((tzb) q26Var.d).f(new uab((Object) this, (Object) skbVar, (byte) 15));
                    q26 q26Var2 = (q26) this.b;
                    Uri uri = (Uri) q26Var2.e;
                    uri.getClass();
                    Uri uri2 = skbVar.c;
                    byte b = 0;
                    if (uri2 != null) {
                        String uri3 = uri2.toString();
                        uri = (uri3 == null || b9h.a(uri3)[0] == -1) ? b9h.d(uri.toString(), uri2.toString()) : uri2;
                    }
                    q26Var2.e = uri;
                    long j3 = skbVar.b;
                    if (j3 == -9223372036854775807L) {
                        j3 = 300000;
                    }
                    tzb tzbVar = (tzb) ((q26) this.b).i;
                    tzbVar.getClass();
                    tzbVar.g(new tkb((q26) this.b, b), j3);
                    in6 a = q26.a(yd8Var, j, j2);
                    jr jrVar = (jr) ((q26) this.b).g;
                    jrVar.getClass();
                    jrVar.q(a, 8);
                    return;
                }
                return;
        }
    }

    @Override // ya5
    public final void I(int i, int i2, float f, float f2, Matrix matrix) {
        ((lu7) this.b).e(i, i2, 0.0f, f, f2, matrix);
    }

    @Override // wn0
    public final float I0() {
        switch (this.a) {
            case 3:
                return -1.0f;
            default:
                x3b x3bVar = (x3b) this.b;
                wn0 f = f();
                wn0 k = k();
                float I0 = f != null ? f.I0() : -1.0f;
                float I02 = k != null ? k.I0() : I0;
                return (I02 < 0.0f || I0 < 0.0f) ? x3bVar.a < 0.5f ? I02 : I0 : an.V1(I02, I0, x3bVar.a);
        }
    }

    @Override // of2
    public final boolean J() {
        return false;
    }

    @Override // wn0
    public final float J0() {
        switch (this.a) {
            case 3:
                return -1.0f;
            default:
                x3b x3bVar = (x3b) this.b;
                wn0 f = f();
                wn0 k = k();
                float J0 = f != null ? f.J0() : -1.0f;
                float J02 = k != null ? k.J0() : J0;
                return (J02 < 0.0f || J0 < 0.0f) ? x3bVar.a < 0.5f ? J02 : J0 : an.V1(J02, J0, x3bVar.a);
        }
    }

    @Override // of2
    public final yt8 J1() {
        return null;
    }

    @Override // of2
    public final boolean L() {
        return false;
    }

    @Override // of2
    public final boolean L1(long j) {
        return false;
    }

    @Override // jcf
    public final void M(Bundle bundle) {
        xdf xdfVar = (xdf) this.b;
        ReentrantLock reentrantLock = xdfVar.o;
        reentrantLock.lock();
        try {
            xdfVar.m = mx2.f;
            xdfVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kn6
    public final ln6 M0(nn6 nn6Var, long j, long j2, IOException iOException, int i) {
        long j3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 16:
                ((bb3) obj).a.y(iOException);
                return fa7.y;
            default:
                yd8 yd8Var = (yd8) nn6Var;
                ln6 ln6Var = fa7.y;
                q26 q26Var = (q26) obj;
                if (q26Var.a) {
                    int i2 = iOException instanceof nu5 ? ((nu5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
                    boolean z = false;
                    if (i2 == 410) {
                        fa7 fa7Var = (fa7) q26Var.j;
                        fa7Var.getClass();
                        fa7Var.i0(null);
                        tzb tzbVar = (tzb) q26Var.i;
                        tzbVar.getClass();
                        tzbVar.h();
                        j3 = -9223372036854775807L;
                    } else {
                        j3 = 300000;
                        if (i2 == 429) {
                            List list = (List) yd8Var.d.d.get("Retry-After");
                            if (list != null) {
                                try {
                                    j3 = 1000 * Long.parseLong((String) list.get(0));
                                } catch (NumberFormatException unused) {
                                    flf.g("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
                                }
                            }
                        } else {
                            skb skbVar = (skb) q26Var.h;
                            if (skbVar != null) {
                                long j4 = skbVar.b;
                                if (j4 != -9223372036854775807L) {
                                    j3 = j4;
                                }
                            }
                        }
                    }
                    byte b2 = 1;
                    if (j3 != -9223372036854775807L) {
                        tzb tzbVar2 = (tzb) q26Var.i;
                        tzbVar2.getClass();
                        tzbVar2.g(new tkb(q26Var, b2), j3);
                    } else {
                        z = true;
                    }
                    ((tzb) q26Var.d).f(new hj8(this, iOException, z));
                    in6 a = q26.a(yd8Var, j, j2);
                    jr jrVar = (jr) q26Var.g;
                    jrVar.getClass();
                    jrVar.t(a, 8, iOException, z);
                }
                return ln6Var;
        }
    }

    @Override // of2
    public final boolean N0(vf2 vf2Var, i8c i8cVar) {
        return false;
    }

    @Override // of2
    public final int O() {
        return 0;
    }

    @Override // of2
    public final String O0(vf2 vf2Var) {
        return null;
    }

    @Override // of2
    public final int Q(vf2 vf2Var) {
        return 0;
    }

    @Override // of2
    public final boolean Q0(vf2 vf2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // of2
    public final boolean S1(hh7 hh7Var) {
        return true;
    }

    @Override // of2
    public final ay1 T() {
        return null;
    }

    public final ime U0(Class cls) {
        String str;
        String a;
        rm2 a2 = dp9.a(cls);
        sg8 sg8Var = (sg8) this.b;
        Map map = rm2.b;
        Class cls2 = a2.a;
        cls2.getClass();
        if (cls2.isAnonymousClass() || cls2.isLocalClass()) {
            str = null;
        } else if (cls2.isArray()) {
            Class<?> componentType = cls2.getComponentType();
            str = (!componentType.isPrimitive() || (a = h3g.a(componentType.getName())) == null) ? null : a.concat("Array");
            if (str == null) {
                str = "kotlin.Array";
            }
        } else {
            String a3 = h3g.a(cls2.getName());
            str = a3 == null ? cls2.getCanonicalName() : a3;
        }
        if (str != null) {
            return sg8Var.P(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
        }
        no6.j("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override // of2
    public final boolean W1(vf2 vf2Var, TLRPC.User user) {
        return false;
    }

    @Override // uud
    public final void X(boolean z, float f) {
        ((thb) this.b).a(Boolean.FALSE, Float.valueOf(f));
    }

    public final boolean X0() {
        kcf kcfVar = ((xbf) this.b).d;
        return kcfVar != null && kcfVar.g();
    }

    @Override // of2
    public final boolean Y1(vf2 vf2Var) {
        return false;
    }

    @Override // of2
    public final boolean Z() {
        return false;
    }

    public final void Z0(se4 se4Var, pe4 pe4Var) {
        q5e q5eVar = (q5e) this.b;
        q5eVar.c();
        q5eVar.f.e(-1, new m5a(this, se4Var, pe4Var));
        if (q5eVar.a()) {
            x50 x50Var = new x50();
            if (Looper.myLooper() != q5eVar.k) {
                ujd.b("Transformer is accessed on the wrong thread.");
                return;
            }
            ng3 ng3Var = q5eVar.o;
            int i = (ng3Var == null ? 0 : ng3Var.b(x50Var)) == 2 ? x50Var.a : -1;
            if (q5eVar.s == null) {
                q5eVar.d();
            }
            o14 o14Var = q5eVar.s;
            o14Var.getClass();
            o14Var.f(i, pe4Var, se4Var);
        }
        q5eVar.o = null;
    }

    @Override // ya9
    public final void a(int i, Serializable serializable) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.b).setResultCode(i);
    }

    @Override // of2
    public final CharacterStyle a0(vf2 vf2Var) {
        return null;
    }

    @Override // sza
    public final c8 a2(int i, Runnable runnable, String str, boolean z, boolean z2) {
        t0b t0bVar = (t0b) this.b;
        c8 e = t0bVar.h.e(0, i, str);
        if (z) {
            int i2 = fqd.j7;
            e.d(t0bVar.d0(i2), t0bVar.d0(i2));
        }
        e.setOnClickListener(new w03(this, z2, runnable));
        return e;
    }

    @Override // dq9
    public final void accept(Object obj, Object obj2) {
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        jdf jdfVar = (jdf) ((zbf) obj).k();
        ybf ybfVar = (ybf) this.b;
        Parcel c = jdfVar.c();
        pcf.b(c, ybfVar);
        try {
            jdfVar.b.transact(1, c, null, 1);
            c.recycle();
            taskCompletionSource.setResult(null);
        } catch (Throwable th) {
            c.recycle();
            throw th;
        }
    }

    @Override // of2
    public final boolean b() {
        return false;
    }

    @Override // xf9
    public final void c(String str) {
        ig9 ig9Var = (ig9) this.b;
        if (ig9Var.getParentActivity() != null) {
            f31.u(ig9Var.getParentActivity(), str);
        }
    }

    @Override // of2
    public final boolean c0() {
        return false;
    }

    @Override // ya9
    public final void d() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // jcf
    public final void e(mx2 mx2Var) {
        xdf xdfVar = (xdf) this.b;
        ReentrantLock reentrantLock = xdfVar.o;
        reentrantLock.lock();
        try {
            xdfVar.m = mx2Var;
            xdfVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final wn0 f() {
        cf7 cf7Var = ((x3b) this.b).d;
        if (cf7Var != null) {
            return cf7Var.getMenuGlassColorProvider();
        }
        return null;
    }

    @Override // ya5
    public final long g() {
        return ((lu7) this.b).i0;
    }

    @Override // vfa
    public final int g0() {
        return ((qqd) this.b).b;
    }

    @Override // of2
    public final boolean g1(vf2 vf2Var, i8c i8cVar, boolean z) {
        bwd bwdVar = (bwd) this.b;
        if (bwdVar.O.getDelegate() != null) {
            return bwdVar.O.getDelegate().g1(bwdVar.O, i8cVar, z);
        }
        return false;
    }

    @Override // jd9
    public final Object get() {
        return new psa((l1b) ((id9) this.b).get());
    }

    @Override // vfa
    public final CharSequence getContentDescription() {
        return String.valueOf(Math.round((((qqd) this.b).a.getProgress() * r1.b) + 0.0f));
    }

    @Override // mn8
    public final void h(ArrayList arrayList) {
        iq2 iq2Var = (iq2) this.b;
        try {
            if (arrayList.isEmpty()) {
                return;
            }
            woa woaVar = (woa) arrayList.get(0);
            if (woaVar.c != null) {
                iq2Var.f = new File(gk4.B(4), Utilities.b.nextInt() + ".jpg");
                Point f1 = an.f1();
                Bitmap H = lz5.H(woaVar.c, null, (float) f1.x, (float) f1.y, true);
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) iq2Var.f));
                ((k1f) iq2Var.e).b((File) iq2Var.f, H, true);
            }
        } catch (Throwable th) {
            lk4.g(th, true);
        }
    }

    @Override // of2
    public final boolean h1() {
        return false;
    }

    @Override // of2
    public final boolean i() {
        return true;
    }

    @Override // j1f
    public final void i0(Canvas canvas, x0f x0fVar) {
        Paint paint = (Paint) this.b;
        paint.setColor(x0fVar.j);
        paint.setAlpha(x0fVar.a);
        canvas.drawRect(x0fVar.b, paint);
    }

    @Override // of2
    public final /* synthetic */ boolean i1(hh7 hh7Var) {
        return wr1.a(hh7Var);
    }

    @Override // of2
    public final boolean i2(int i) {
        return false;
    }

    @Override // of2
    public final boolean j0(vf2 vf2Var, boolean z) {
        return false;
    }

    @Override // of2
    public final boolean j1(vf2 vf2Var, int i) {
        return false;
    }

    @Override // of2
    public final boolean j2(vf2 vf2Var, hh7 hh7Var) {
        return false;
    }

    public final wn0 k() {
        cf7 cf7Var;
        x3b x3bVar = (x3b) this.b;
        if (x3bVar.a >= 1.0f || (cf7Var = x3bVar.d) == null) {
            return null;
        }
        return cf7Var.getButtonsGlassColorProvider();
    }

    @Override // wn0
    public final int l() {
        cf7 cf7Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                jo0 jo0Var = profileActivity.X5;
                return fqd.q1(profileActivity.t2(), jo0Var.a(jo0Var.e));
            default:
                x3b x3bVar = (x3b) obj;
                wn0 f = f();
                int l = f != null ? f.l() : 0;
                return (x3bVar.a >= 1.0f || (cf7Var = x3bVar.d) == null) ? l : fr2.f(x3bVar.a, cf7Var.getButtonsGlassBackgroundColor(), l);
        }
    }

    @Override // wn0
    public final int l0() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                jo0 jo0Var = profileActivity.X5;
                return fr2.f(profileActivity.t2(), 553648127, jo0Var.a(jo0Var.c));
            default:
                x3b x3bVar = (x3b) obj;
                wn0 f = f();
                int l0 = (f == null || !x3bVar.d.h()) ? 0 : f.l0();
                wn0 k = k();
                if (k != null) {
                    return fr2.f(x3bVar.a, k.l0(), l0);
                }
                return l0;
        }
    }

    @Override // of2
    public final iod l2() {
        return null;
    }

    public final void m1(float f) {
        hs8 hs8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                if (photoViewer.J2 != null || ((hs8Var = photoViewer.j0) != null && hs8Var.y)) {
                    if (!photoViewer.L8 && photoViewer.b8.getVisibility() == 0) {
                        f = ((photoViewer.c8.getRightProgress() - photoViewer.c8.getLeftProgress()) * f) + photoViewer.c8.getLeftProgress();
                    }
                    if (photoViewer.A0() == -9223372036854775807L) {
                        photoViewer.d3 = f;
                    } else {
                        photoViewer.D1((int) (f * r4));
                    }
                    photoViewer.m2(false);
                    photoViewer.x3 = false;
                    break;
                }
                break;
            default:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                ur8 ur8Var = secretMediaViewer.H;
                if (ur8Var != null) {
                    long U = ur8Var.U();
                    if (U != -9223372036854775807L) {
                        secretMediaViewer.H.p0((long) (f * U), false);
                    }
                    secretMediaViewer.H.g0();
                    break;
                }
                break;
        }
    }

    @Override // of2
    public final boolean n0(vf2 vf2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // wn0
    public final float n1() {
        switch (this.a) {
            case 3:
                return 0.0f;
            default:
                wn0 f = f();
                wn0 k = k();
                float n1 = f != null ? f.n1() : 0.0f;
                return k != null ? an.V1(k.n1(), n1, ((x3b) this.b).a) : n1;
        }
    }

    @Override // vfa
    public final void o(boolean z, float f) {
        ((qqd) this.b).e.L0(Math.round((r0.b * f) + 0.0f), false);
    }

    @Override // wn0
    public final int o1() {
        switch (this.a) {
            case 3:
                return 0;
            default:
                wn0 f = f();
                wn0 k = k();
                int o1 = f != null ? f.o1() : 0;
                if (k != null) {
                    return fr2.f(((x3b) this.b).a, k.o1(), o1);
                }
                return o1;
        }
    }

    @Override // ake
    public final void onStateChanged(boolean z, int i) {
        km9 km9Var = (km9) this.b;
        if (z && km9Var.n.S() >= 0) {
            km9Var.x = true;
        }
        hv8 hv8Var = km9Var.f;
        e89 e89Var = km9Var.y;
        hv8Var.a(z, true);
        an.r(e89Var);
        if (z) {
            an.i3(e89Var, 16L);
        }
    }

    @Override // ake
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // kn6
    public final void p(nn6 nn6Var, long j, long j2, boolean z) {
        switch (this.a) {
            case 16:
                break;
            default:
                yd8 yd8Var = (yd8) nn6Var;
                q26 q26Var = (q26) this.b;
                if (q26Var.a) {
                    in6 a = q26.a(yd8Var, j, j2);
                    jr jrVar = (jr) q26Var.g;
                    jrVar.getClass();
                    jrVar.p(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
                    break;
                }
                break;
        }
    }

    @Override // of2
    public final boolean q0(vf2 vf2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // jcf
    public final void s(int i) {
        xdf xdfVar = (xdf) this.b;
        ReentrantLock reentrantLock = xdfVar.o;
        reentrantLock.lock();
        try {
            if (xdfVar.n) {
                xdfVar.n = false;
                xdfVar.b.s(i);
                xdfVar.m = null;
                xdfVar.l = null;
            } else {
                xdfVar.n = true;
                xdfVar.d.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // of2
    public final boolean t0(vf2 vf2Var) {
        return false;
    }

    @Override // of2
    public final String u(long j) {
        return null;
    }

    @Override // of2
    public final int u0() {
        return 0;
    }

    @Override // of2
    public final void u1(vf2 vf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        f31.u(vf2Var.getContext(), str);
    }

    @Override // rz5
    public final void v(ImageReceiver imageReceiver) {
        ((v0a) this.b).u0(true);
    }

    @Override // kn6
    public final void v0(nn6 nn6Var, long j, long j2, int i) {
        switch (this.a) {
            case 16:
                break;
            default:
                yd8 yd8Var = (yd8) nn6Var;
                q26 q26Var = (q26) this.b;
                if (q26Var.a) {
                    in6 a = q26.a(yd8Var, j, j2);
                    jr jrVar = (jr) q26Var.g;
                    jrVar.getClass();
                    jrVar.v(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
                    break;
                }
                break;
        }
    }

    @Override // mn8
    public final void w0() {
        try {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            ((Activity) ((iq2) this.b).c).startActivityForResult(intent, 11);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // of2
    public final boolean w1() {
        return false;
    }

    @Override // of2
    public final boolean x0(long j) {
        return false;
    }

    @Override // wn0
    public final int y0() {
        switch (this.a) {
            case 3:
                return 0;
            default:
                wn0 f = f();
                wn0 k = k();
                int y0 = f != null ? f.y0() : 0;
                if (k != null) {
                    return fr2.f(((x3b) this.b).a, k.y0(), y0);
                }
                return y0;
        }
    }

    @Override // sza
    public final void z0() {
        ((t0b) this.b).h.a(-1);
    }

    @Override // ake
    public final void onRenderedFirstFrame() {
    }

    @Override // of2
    public final void R0() {
    }

    @Override // uud
    public final void S() {
    }

    @Override // uud
    public final void T1() {
    }

    @Override // of2
    public final void d2() {
    }

    @Override // of2
    public final void j() {
    }

    @Override // of2
    public final void k2() {
    }

    @Override // of2
    public final void p0() {
    }

    @Override // of2
    public final void r() {
    }

    @Override // vfa
    public final void x() {
    }

    @Override // of2
    public final void z1() {
    }

    public qr8() {
        this.a = (byte) 1;
        this.b = new Paint();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public qr8(nme nmeVar, lme lmeVar) {
        this(nmeVar, lmeVar, u63.b);
        this.a = (byte) 24;
        nmeVar.getClass();
    }

    @Override // of2
    public final void B(vf2 vf2Var) {
    }

    @Override // of2
    public final void C0(vf2 vf2Var) {
    }

    @Override // uud
    public final void C1(float f) {
    }

    @Override // of2
    public final void F(vf2 vf2Var) {
    }

    @Override // uud
    public final void G0(float f) {
    }

    @Override // of2
    public final void G1(vf2 vf2Var) {
    }

    @Override // of2
    public final void I1(vf2 vf2Var) {
    }

    @Override // of2
    public final void K0(vf2 vf2Var) {
    }

    @Override // of2
    public final void P(vf2 vf2Var) {
    }

    @Override // of2
    public final void P0(vf2 vf2Var) {
    }

    @Override // of2
    public final void P1(vf2 vf2Var) {
    }

    @Override // of2
    public final void R(vf2 vf2Var) {
    }

    @Override // uud
    public final void R1(float f) {
    }

    @Override // of2
    public final void S0(vf2 vf2Var) {
    }

    @Override // of2
    public final void U(hh7 hh7Var) {
    }

    @Override // of2
    public final void V0(vf2 vf2Var) {
    }

    @Override // uud
    public final void W0(long j) {
    }

    @Override // of2
    public final void Y(int i) {
    }

    @Override // of2
    public final void Y0(vf2 vf2Var) {
    }

    @Override // uud
    public final void Z1(float f) {
    }

    @Override // uud
    public final void b0(float f) {
    }

    @Override // of2
    public final void d0(hh7 hh7Var) {
    }

    @Override // uud
    public final void d1(boolean z) {
    }

    @Override // of2
    public final void e0(String str) {
    }

    @Override // of2
    public final void e2(vf2 vf2Var) {
    }

    @Override // of2
    public final void f1(vf2 vf2Var) {
    }

    @Override // uud
    public final void g2(long j) {
    }

    @Override // of2
    public final void h0(vf2 vf2Var) {
    }

    @Override // of2
    public final void l1(eh7 eh7Var) {
    }

    @Override // uud
    public final void m(int i) {
    }

    @Override // of2
    public final void m2(vf2 vf2Var) {
    }

    @Override // of2
    public final void n(vf2 vf2Var) {
    }

    @Override // ake
    public final void onRenderedFirstFrame(nl nlVar) {
    }

    @Override // ake
    public final void onSeekFinished(nl nlVar) {
    }

    @Override // ake
    public final void onSeekStarted(nl nlVar) {
    }

    @Override // ake
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // uud
    public final void r0(boolean z) {
    }

    @Override // uud
    public final void s1(float f) {
    }

    @Override // uud
    public final void t(float f) {
    }

    @Override // of2
    public final void v1(vf2 vf2Var) {
    }

    @Override // uud
    public final void z(float f) {
    }

    public /* synthetic */ qr8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public qr8(ay4 ay4Var) {
        this(ay4Var.f(), ay4Var.c(), ay4Var.d());
        this.a = (byte) 24;
        ay4Var.getClass();
    }

    @Override // of2
    public final void A0(vf2 vf2Var, boolean z) {
    }

    @Override // uud
    public final void B0(float f, int i) {
    }

    @Override // uud
    public final void C(long j, boolean z) {
    }

    @Override // uud
    public final void F1(float f, int i) {
    }

    @Override // of2
    public final void H0(vf2 vf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // of2
    public final void K1(String str, String str2) {
    }

    @Override // rz5
    public final void N(int i, Drawable drawable) {
    }

    @Override // of2
    public final void N1(vf2 vf2Var, hj8 hj8Var) {
    }

    @Override // of2
    public final void V(vf2 vf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // of2
    public final void V1(vf2 vf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // uud
    public final void b2(int i, long j) {
    }

    @Override // of2
    public final void f0(vf2 vf2Var, int i) {
    }

    @Override // of2
    public final void k0(vf2 vf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // of2
    public final void k1(vf2 vf2Var, boolean z) {
    }

    @Override // ake
    public final void onError(cke ckeVar, Exception exc) {
    }

    @Override // uud
    public final void p1(float f, int i) {
    }

    @Override // of2
    public final void q1(vf2 vf2Var, int i) {
    }

    @Override // of2
    public final void s0(vf2 vf2Var, long j) {
    }

    @Override // of2
    public final void x1(vf2 vf2Var, ct0 ct0Var) {
    }

    @Override // of2
    public final void E(vf2 vf2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // of2
    public final void E1(vf2 vf2Var, TLObject tLObject, boolean z) {
    }

    @Override // of2
    public final void K(vf2 vf2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // of2
    public final void L0(vf2 vf2Var, float f, float f2) {
    }

    @Override // of2
    public final void c2(vf2 vf2Var, float f, float f2) {
    }

    @Override // of2
    public final void e1(vf2 vf2Var, float f, float f2) {
    }

    @Override // of2
    public final void h2(vf2 vf2Var, boolean z, boolean z2) {
    }

    @Override // of2
    public final void m0(vf2 vf2Var, int i, int i2) {
    }

    @Override // of2
    public final void r1(vf2 vf2Var, boolean z, boolean z2) {
    }

    @Override // of2
    public final void w(vf2 vf2Var, float f, float f2) {
    }

    private final void b1(nn6 nn6Var, long j, long j2, boolean z) {
    }

    private final void c1(nn6 nn6Var, long j, long j2, int i) {
    }

    @Override // of2
    public final void A(vf2 vf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // of2
    public final void W(vf2 vf2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // of2
    public final void o0(vf2 vf2Var, float f, float f2, boolean z) {
    }

    @Override // ake
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override // of2
    public final void q(vf2 vf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // rz5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }

    @Override // of2
    public final void H(vf2 vf2Var, int i, float f, float f2, boolean z) {
    }

    @Override // of2
    public final void T0(vf2 vf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // of2
    public final void a1(vf2 vf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // of2
    public final void U1(vf2 vf2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override // of2
    public final void t1(hh7 hh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
