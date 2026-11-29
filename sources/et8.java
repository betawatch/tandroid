// default package

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Parcel;
import android.util.Log;
import android.util.SparseArray;
import android.view.TextureView;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import androidx.profileinstaller.ProfileInstallReceiver;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.io.FileOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class et8 implements lg8, cx8, x19, kic, hk, jp5, jz8, tic, iz8, yka, bm0, tga, oz7, jo6, m1a, d0a, ea8, kc9, y9d, OnFailureListener {
    public final /* synthetic */ byte a;
    public final Object b;

    public et8(ukc ukcVar, tkc tkcVar, k33 k33Var) {
        this.a = (byte) 22;
        ukcVar.getClass();
        tkcVar.getClass();
        k33Var.getClass();
        this.b = new gq9(ukcVar, tkcVar, k33Var);
    }

    @Override // oz7
    public final void A(float f) {
        ((h6b) this.b).setOutlineWidth(f);
    }

    @Override // tga
    public final boolean B() {
        v31 k = ((sxa) this.b).j().k(false);
        k.u = true;
        k.j();
        return true;
    }

    @Override // bm0
    public final float B0() {
        ooa ooaVar = (ooa) this.b;
        bm0 e = e();
        bm0 h = h();
        float B0 = e != null ? e.B0() : -1.0f;
        float B02 = h != null ? h.B0() : B0;
        return (B02 < 0.0f || B0 < 0.0f) ? ooaVar.a < 0.5f ? B02 : B0 : hm.R1(B02, B0, ooaVar.a);
    }

    @Override // yka
    public final void C() {
        ((zla) this.b).J.a(-1);
    }

    @Override // cx8
    public final void D() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // bm0
    public final float D0() {
        ooa ooaVar = (ooa) this.b;
        bm0 e = e();
        bm0 h = h();
        float D0 = e != null ? e.D0() : -1.0f;
        float D02 = h != null ? h.D0() : D0;
        return (D02 < 0.0f || D0 < 0.0f) ? ooaVar.a < 0.5f ? D02 : D0 : hm.R1(D02, D0, ooaVar.a);
    }

    @Override // yka
    public final a8 H(String str) {
        moa moaVar = ((zla) this.b).J;
        return moaVar.d(0, 0, null, str, true, true, moaVar.n0);
    }

    @Override // bm0
    public final int Q1() {
        m47 m47Var;
        ooa ooaVar = (ooa) this.b;
        bm0 e = e();
        int Q1 = e != null ? e.Q1() : 0;
        return (ooaVar.a >= 1.0f || (m47Var = ooaVar.d) == null) ? Q1 : co2.f(ooaVar.a, m47Var.getButtonsGlassBackgroundColor(), Q1);
    }

    @Override // lg8
    public final TextureView R() {
        return null;
    }

    @Override // d0a
    public final void V(xg3 xg3Var) {
        u2c u2cVar = ((q2c) this.b).w0;
        HashSet hashSet = u2c.s1;
        u2cVar.Q0(xg3Var);
    }

    @Override // bm0
    public final int X() {
        ooa ooaVar = (ooa) this.b;
        bm0 e = e();
        int X = (e == null || !ooaVar.d.g()) ? 0 : e.X();
        bm0 h = h();
        if (h != null) {
            return co2.f(ooaVar.a, h.X(), X);
        }
        return X;
    }

    @Override // yka
    public final a8 Y(int i, Runnable runnable, String str, boolean z, boolean z2) {
        zla zlaVar = (zla) this.b;
        a8 e = zlaVar.J.e(0, i, str);
        if (z) {
            int i2 = brb.p7;
            e.d(zlaVar.c0(i2), zlaVar.c0(i2));
        }
        e.setOnClickListener(new nx2(this, z2, runnable));
        return e;
    }

    @Override // jo6
    public final void a(int i, n53 n53Var, long j, int i2) {
        ((MediaCodec) this.b).queueSecureInputBuffer(i, 0, n53Var.i, j, i2);
    }

    @Override // kc9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 26:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                yad yadVar = (yad) ((o9d) obj).k();
                Parcel c = yadVar.c();
                ead.b(c, (n9d) obj3);
                try {
                    yadVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            default:
                w6e w6eVar = new w6e((TaskCompletionSource) obj2, (byte) 0);
                pkf pkfVar = (pkf) ((pff) obj).k();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(pkfVar.b);
                int i = nod.a;
                obtain.writeStrongBinder(w6eVar);
                obtain.writeInt(1);
                ((k09) obj3).writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    pkfVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
        }
    }

    @Override // jo6
    public final void b(int i, int i2, int i3, long j) {
        ((MediaCodec) this.b).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // lg8
    public final void b0(s67 s67Var) {
        lv8 lv8Var = ((ProfileActivity) this.b).n0;
        if (lv8Var == null || !lv8Var.a) {
            return;
        }
        lv8Var.L.e(true, 0.0f);
        lv8Var.invalidate();
    }

    @Override // x19
    public final void d(String str) {
        i29 i29Var = (i29) this.b;
        if (i29Var.getParentActivity() != null) {
            m11.u(i29Var.getParentActivity(), str);
        }
    }

    public final bm0 e() {
        m47 m47Var = ((ooa) this.b).d;
        if (m47Var != null) {
            return m47Var.getMenuGlassColorProvider();
        }
        return null;
    }

    @Override // cx8
    public final void f(int i, Serializable serializable) {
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

    @Override // d0a
    public final void finish() {
        Point point = hm.q;
        if (point.x > point.y) {
            ((q2c) this.b).w0.finishPreviewFragment();
        }
    }

    @Override // tic
    public final void g(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        ke8 ke8Var = secretMediaViewer.E;
        if (ke8Var != null) {
            long U = ke8Var.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0((long) (f * U), false);
            }
            secretMediaViewer.E.g0();
        }
    }

    @Override // y9d
    public final void g1(Bundle bundle) {
        kbd kbdVar = (kbd) this.b;
        ReentrantLock reentrantLock = kbdVar.o;
        reentrantLock.lock();
        try {
            kbdVar.m = cu2.f;
            kbdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // jz8
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                return new ax9(ax9.d, (Context) ((js5) obj).a, "com.google.android.datatransport.events");
            default:
                return new sda((tma) ((iz8) obj).get());
        }
    }

    @Override // m1a
    public final CharSequence getContentDescription() {
        trb trbVar = (trb) this.b;
        return String.valueOf(Math.round((trbVar.b.getProgress() * (trbVar.e - r0)) + trbVar.d));
    }

    public final bm0 h() {
        m47 m47Var;
        ooa ooaVar = (ooa) this.b;
        if (ooaVar.a >= 1.0f || (m47Var = ooaVar.d) == null) {
            return null;
        }
        return m47Var.getButtonsGlassColorProvider();
    }

    @Override // tic
    public final void i(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        ke8 ke8Var = secretMediaViewer.E;
        if (ke8Var != null) {
            ke8Var.f0();
            long U = secretMediaViewer.E.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0((long) (f * U), false);
            }
        }
    }

    @Override // m1a
    public final int i0() {
        trb trbVar = (trb) this.b;
        return trbVar.e - trbVar.d;
    }

    public final qkc j(Class cls) {
        String str;
        String a;
        rj2 a2 = kb9.a(cls);
        gq9 gq9Var = (gq9) this.b;
        Map map = rj2.b;
        Class cls2 = a2.a;
        cls2.getClass();
        if (cls2.isAnonymousClass() || cls2.isLocalClass()) {
            str = null;
        } else if (cls2.isArray()) {
            Class<?> componentType = cls2.getComponentType();
            str = (!componentType.isPrimitive() || (a = ezd.a(componentType.getName())) == null) ? null : a.concat("Array");
            if (str == null) {
                str = "kotlin.Array";
            }
        } else {
            String a3 = ezd.a(cls2.getName());
            str = a3 == null ? cls2.getCanonicalName() : a3;
        }
        if (str != null) {
            return gq9Var.t(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
        }
        no5.i("Local and anonymous classes can not be ViewModels");
        return null;
    }

    public void k() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public final boolean l() {
        z9d z9dVar = ((m9d) this.b).d;
        return z9dVar != null && z9dVar.g();
    }

    @Override // ea8
    public final void m(ArrayList arrayList) {
        hn2 hn2Var = (hn2) this.b;
        try {
            if (arrayList.isEmpty()) {
                return;
            }
            iaa iaaVar = (iaa) arrayList.get(0);
            if (iaaVar.c != null) {
                hn2Var.f = new File(ad4.z(4), Utilities.b.nextInt() + ".jpg");
                Point b1 = hm.b1();
                Bitmap G = dp5.G(iaaVar.c, null, (float) b1.x, (float) b1.y, true);
                G.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) hn2Var.f));
                ((vyc) hn2Var.e).b((File) hn2Var.f, G, true);
            }
        } catch (Throwable th) {
            fd4.g(th, true);
        }
    }

    @Override // bm0
    public final float m1() {
        bm0 e = e();
        bm0 h = h();
        float m1 = e != null ? e.m1() : 0.0f;
        return h != null ? hm.R1(h.m1(), m1, ((ooa) this.b).a) : m1;
    }

    @Override // lg8
    public final void n(s67 s67Var) {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        profileActivity.a.K0(true);
        vt8 vt8Var = profileActivity.O;
        if (vt8Var != null && vt8Var.getCurrentListView() != null) {
            profileActivity.O.getCurrentListView().K0(true);
        }
        profileActivity.d1.setBackgroundColor(co2.f(0.1f, profileActivity.Z1(profileActivity.e5.f), brb.v0(brb.a7, profileActivity.A0)));
    }

    @Override // m1a
    public final void o(boolean z, float f) {
        trb trbVar = (trb) this.b;
        trbVar.r.D0(Math.round(((trbVar.e - r0) * f) + trbVar.d));
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        yld yldVar = (yld) this.b;
        yldVar.getClass();
        hg6 hg6Var = yld.i;
        Log.w(hg6Var.a, hg6Var.d("Fail to store SessionState", new Object[0]), exc);
        yldVar.b(100);
    }

    @Override // kic
    public final void onStateChanged(boolean z, int i) {
        m89 m89Var = (m89) this.b;
        if (z && m89Var.n.S() >= 0) {
            m89Var.x = true;
        }
        xh8 xh8Var = m89Var.f;
        j89 j89Var = m89Var.y;
        xh8Var.a(z, true);
        hm.r(j89Var);
        if (z) {
            hm.d3(j89Var, 16L);
        }
    }

    @Override // kic
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    public void p() {
        View view;
        View view2 = (View) this.b;
        if (view2 != null) {
            if (view2.isInEditMode() || view2.onCheckIsTextEditor()) {
                view2.requestFocus();
                view = view2;
            } else {
                view = view2.getRootView().findFocus();
            }
            if (view == null) {
                view = view2.getRootView().findViewById(R.id.content);
            }
            if (view == null || !view.hasWindowFocus()) {
                return;
            }
            view.post(new vd(view, (byte) 7));
        }
    }

    @Override // bm0
    public final int p0() {
        bm0 e = e();
        bm0 h = h();
        int p0 = e != null ? e.p0() : 0;
        if (h != null) {
            return co2.f(((ooa) this.b).a, h.p0(), p0);
        }
        return p0;
    }

    @Override // bm0
    public final int p1() {
        bm0 e = e();
        bm0 h = h();
        int p1 = e != null ? e.p1() : 0;
        if (h != null) {
            return co2.f(((ooa) this.b).a, h.p1(), p1);
        }
        return p1;
    }

    @Override // d0a
    public final void r(float f) {
        Point point = hm.q;
        if (point.x > point.y) {
            ((q2c) this.b).w0.movePreviewFragment(f);
        }
    }

    @Override // jo6
    public final void setParameters(Bundle bundle) {
        ((MediaCodec) this.b).setParameters(bundle);
    }

    @Override // jp5
    public final void t(ImageReceiver imageReceiver) {
        ((hn9) this.b).s0(true);
    }

    @Override // ea8
    public final void u0() {
        try {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            ((Activity) ((hn2) this.b).c).startActivityForResult(intent, 11);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // y9d
    public final void v(cu2 cu2Var) {
        kbd kbdVar = (kbd) this.b;
        ReentrantLock reentrantLock = kbdVar.o;
        reentrantLock.lock();
        try {
            kbdVar.m = cu2Var;
            kbdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // bm0
    public final int x0() {
        ooa ooaVar = (ooa) this.b;
        bm0 e = e();
        int x0 = (e == null || !ooaVar.d.g()) ? 0 : e.x0();
        bm0 h = h();
        if (h != null) {
            return co2.f(ooaVar.a, h.x0(), x0);
        }
        return x0;
    }

    @Override // bm0
    public final int x1() {
        bm0 e = e();
        bm0 h = h();
        int x1 = e != null ? e.x1() : 0;
        if (h != null) {
            return co2.f(((ooa) this.b).a, h.x1(), x1);
        }
        return x1;
    }

    @Override // hk
    public final void y(int i, int i2, boolean z) {
        ((qj9) this.b).w0(i, i2, z);
    }

    @Override // x19
    public final void z(y19 y19Var) {
        i29 i29Var = (i29) this.b;
        FrameLayout frameLayout = i29Var.f;
        if (frameLayout != null) {
            frameLayout.removeView(y19Var);
        }
        if (i29Var.G == y19Var) {
            i29Var.G = null;
        }
        w29 w29Var = i29Var.d;
        if (w29Var != null) {
            w29Var.setScanHidden(false);
        }
    }

    @Override // y9d
    public final void z0(int i) {
        kbd kbdVar = (kbd) this.b;
        ReentrantLock reentrantLock = kbdVar.o;
        reentrantLock.lock();
        try {
            if (kbdVar.n) {
                kbdVar.n = false;
                kbdVar.b.z0(i);
                kbdVar.m = null;
                kbdVar.l = null;
            } else {
                kbdVar.n = true;
                kbdVar.d.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kic
    public final void onRenderedFirstFrame() {
    }

    @Override // jo6
    public final void c() {
    }

    @Override // jo6
    public final void flush() {
    }

    @Override // jo6
    public final void shutdown() {
    }

    @Override // jo6
    public final void start() {
    }

    @Override // tga
    public final void u() {
    }

    @Override // m1a
    public final void x() {
    }

    public /* synthetic */ et8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public et8() {
        this.a = (byte) 20;
        this.b = new SparseArray();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public et8(ukc ukcVar, tkc tkcVar) {
        this(ukcVar, tkcVar, i33.b);
        this.a = (byte) 22;
        ukcVar.getClass();
    }

    @Override // kic
    public final void onRenderedFirstFrame(uk ukVar) {
    }

    @Override // kic
    public final void onSeekFinished(uk ukVar) {
    }

    @Override // kic
    public final void onSeekStarted(uk ukVar) {
    }

    @Override // kic
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public /* synthetic */ et8(tb4 tb4Var, k09 k09Var) {
        this.a = (byte) 28;
        this.b = k09Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public et8(mq4 mq4Var) {
        this(mq4Var.f(), mq4Var.c(), mq4Var.d());
        this.a = (byte) 22;
        mq4Var.getClass();
    }

    @Override // jp5
    public final void G(int i, Drawable drawable) {
    }

    @Override // oz7
    public final float get() {
        return ((h6b) this.b).G;
    }

    @Override // kic
    public final void onError(mic micVar, Exception exc) {
    }

    @Override // kic
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override // jp5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
