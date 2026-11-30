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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class us8 implements cg8, sw8, p19, zhc, gj, no5, az8, iic, zy8, rka, bl0, nga, cz7, qn6, e1a, vz9, t98, ac9, m9d {
    public final /* synthetic */ byte a;
    public final Object b;

    public us8(byte b) {
        this.a = b;
        switch (b) {
            case 22:
                this.b = new SparseArray();
                break;
            default:
                this.b = new ArrayList();
                break;
        }
    }

    @Override // p19
    public final void A(q19 q19Var) {
        z19 z19Var = (z19) this.b;
        FrameLayout frameLayout = z19Var.f;
        if (frameLayout != null) {
            frameLayout.removeView(q19Var);
        }
        if (z19Var.G == q19Var) {
            z19Var.G = null;
        }
        n29 n29Var = z19Var.d;
        if (n29Var != null) {
            n29Var.setScanHidden(false);
        }
    }

    @Override // vz9
    public final void B(xf3 xf3Var) {
        k2c k2cVar = ((f2c) this.b).w0;
        HashSet hashSet = k2c.s1;
        k2cVar.P0(xf3Var);
    }

    @Override // bl0
    public final float B0() {
        foa foaVar = (foa) this.b;
        bl0 e = e();
        bl0 i = i();
        float B0 = e != null ? e.B0() : -1.0f;
        float B02 = i != null ? i.B0() : B0;
        return (B02 < 0.0f || B0 < 0.0f) ? foaVar.a < 0.5f ? B02 : B0 : gl.S1(B02, B0, foaVar.a);
    }

    @Override // cg8
    public final TextureView D() {
        return null;
    }

    @Override // bl0
    public final float D0() {
        foa foaVar = (foa) this.b;
        bl0 e = e();
        bl0 i = i();
        float D0 = e != null ? e.D0() : -1.0f;
        float D02 = i != null ? i.D0() : D0;
        return (D02 < 0.0f || D0 < 0.0f) ? foaVar.a < 0.5f ? D02 : D0 : gl.S1(D02, D0, foaVar.a);
    }

    @Override // nga
    public final boolean E() {
        w21 k = ((kxa) this.b).j().k(false);
        k.u = true;
        k.j();
        return true;
    }

    @Override // cz7
    public final void G(float f) {
        ((a6b) this.b).setOutlineWidth(f);
    }

    @Override // rka
    public final void H() {
        ((sla) this.b).J.a(-1);
    }

    @Override // sw8
    public final void I() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // cg8
    public final void J(y57 y57Var) {
        cv8 cv8Var = ((ProfileActivity) this.b).n0;
        if (cv8Var == null || !cv8Var.a) {
            return;
        }
        cv8Var.L.e(true, 0.0f);
        cv8Var.invalidate();
    }

    @Override // rka
    public final a8 K(String str) {
        doa doaVar = ((sla) this.b).J;
        return doaVar.d(0, 0, null, str, true, true, doaVar.n0);
    }

    @Override // bl0
    public final int Q1() {
        s37 s37Var;
        foa foaVar = (foa) this.b;
        bl0 e = e();
        int Q1 = e != null ? e.Q1() : 0;
        return (foaVar.a >= 1.0f || (s37Var = foaVar.d) == null) ? Q1 : en2.f(foaVar.a, s37Var.getButtonsGlassBackgroundColor(), Q1);
    }

    @Override // bl0
    public final int X() {
        foa foaVar = (foa) this.b;
        bl0 e = e();
        int X = (e == null || !foaVar.d.f()) ? 0 : e.X();
        bl0 i = i();
        if (i != null) {
            return en2.f(foaVar.a, i.X(), X);
        }
        return X;
    }

    @Override // rka
    public final a8 Z(int i, Runnable runnable, String str, boolean z, boolean z2) {
        sla slaVar = (sla) this.b;
        a8 e = slaVar.J.e(0, i, str);
        if (z) {
            int i2 = pqb.p7;
            e.d(slaVar.c0(i2), slaVar.c0(i2));
        }
        e.setOnClickListener(new qw2(this, z2, runnable));
        return e;
    }

    @Override // qn6
    public final void a(int i, p43 p43Var, long j, int i2) {
        ((MediaCodec) this.b).queueSecureInputBuffer(i, 0, p43Var.i, j, i2);
    }

    @Override // ac9
    public final void accept(Object obj, Object obj2) {
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        mad madVar = (mad) ((c9d) obj).k();
        b9d b9dVar = (b9d) this.b;
        Parcel c = madVar.c();
        s9d.b(c, b9dVar);
        try {
            madVar.b.transact(1, c, null, 1);
            c.recycle();
            taskCompletionSource.setResult(null);
        } catch (Throwable th) {
            c.recycle();
            throw th;
        }
    }

    @Override // qn6
    public final void b(int i, int i2, int i3, long j) {
        ((MediaCodec) this.b).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // p19
    public final void d(String str) {
        z19 z19Var = (z19) this.b;
        if (z19Var.getParentActivity() != null) {
            n01.u(z19Var.getParentActivity(), str);
        }
    }

    public final bl0 e() {
        s37 s37Var = ((foa) this.b).d;
        if (s37Var != null) {
            return s37Var.getMenuGlassColorProvider();
        }
        return null;
    }

    @Override // sw8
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

    @Override // vz9
    public final void finish() {
        Point point = gl.q;
        if (point.x > point.y) {
            ((f2c) this.b).w0.finishPreviewFragment();
        }
    }

    @Override // iic
    public final void g(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        ae8 ae8Var = secretMediaViewer.E;
        if (ae8Var != null) {
            long U = ae8Var.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0((long) (f * U), false);
            }
            secretMediaViewer.E.g0();
        }
    }

    @Override // m9d
    public final void g1(Bundle bundle) {
        yad yadVar = (yad) this.b;
        ReentrantLock reentrantLock = yadVar.o;
        reentrantLock.lock();
        try {
            yadVar.m = ft2.f;
            yadVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // az8
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                return new qw9(qw9.d, (Context) ((or5) obj).a, "com.google.android.datatransport.events");
            default:
                return new mda((kma) ((zy8) obj).get());
        }
    }

    @Override // e1a
    public final CharSequence getContentDescription() {
        grb grbVar = (grb) this.b;
        return String.valueOf(Math.round((grbVar.b.getProgress() * (grbVar.e - r0)) + grbVar.d));
    }

    @Override // iic
    public final void h(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        ae8 ae8Var = secretMediaViewer.E;
        if (ae8Var != null) {
            ae8Var.f0();
            long U = secretMediaViewer.E.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0((long) (f * U), false);
            }
        }
    }

    public final bl0 i() {
        s37 s37Var;
        foa foaVar = (foa) this.b;
        if (foaVar.a >= 1.0f || (s37Var = foaVar.d) == null) {
            return null;
        }
        return s37Var.getButtonsGlassColorProvider();
    }

    @Override // e1a
    public final int i0() {
        grb grbVar = (grb) this.b;
        return grbVar.e - grbVar.d;
    }

    public final void j(StringBuilder sb) {
        sb.append(((Boolean) me4.l(1, (ArrayList) this.b)).booleanValue() ? "</ol>" : "</ul>");
    }

    @Override // cg8
    public final void k(y57 y57Var) {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        profileActivity.a.L0(true);
        mt8 mt8Var = profileActivity.O;
        if (mt8Var != null && mt8Var.getCurrentListView() != null) {
            profileActivity.O.getCurrentListView().L0(true);
        }
        profileActivity.d1.setBackgroundColor(en2.f(0.1f, profileActivity.X1(profileActivity.Z4.f), pqb.v0(pqb.a7, profileActivity.A0)));
    }

    public final void l(StringBuilder sb) {
        while (!((ArrayList) this.b).isEmpty()) {
            j(sb);
        }
    }

    @Override // t98
    public final void m(ArrayList arrayList) {
        jm2 jm2Var = (jm2) this.b;
        try {
            if (arrayList.isEmpty()) {
                return;
            }
            daa daaVar = (daa) arrayList.get(0);
            if (daaVar.c != null) {
                jm2Var.f = new File(tc4.A(4), Utilities.b.nextInt() + ".jpg");
                Point c1 = gl.c1();
                Bitmap G = ho5.G(daaVar.c, null, (float) c1.x, (float) c1.y, true);
                G.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) jm2Var.f));
                ((lyc) jm2Var.e).b((File) jm2Var.f, G, true);
            }
        } catch (Throwable th) {
            yc4.g(th, true);
        }
    }

    @Override // bl0
    public final int m0() {
        bl0 e = e();
        bl0 i = i();
        int m0 = e != null ? e.m0() : 0;
        if (i != null) {
            return en2.f(((foa) this.b).a, i.m0(), m0);
        }
        return m0;
    }

    @Override // bl0
    public final float m1() {
        bl0 e = e();
        bl0 i = i();
        float m1 = e != null ? e.m1() : 0.0f;
        return i != null ? gl.S1(i.m1(), m1, ((foa) this.b).a) : m1;
    }

    public final ekc n(Class cls) {
        String str;
        String a;
        si2 a2 = ab9.a(cls);
        uq9 uq9Var = (uq9) this.b;
        Map map = si2.b;
        Class cls2 = a2.a;
        cls2.getClass();
        if (cls2.isAnonymousClass() || cls2.isLocalClass()) {
            str = null;
        } else if (cls2.isArray()) {
            Class<?> componentType = cls2.getComponentType();
            str = (!componentType.isPrimitive() || (a = qyd.a(componentType.getName())) == null) ? null : a.concat("Array");
            if (str == null) {
                str = "kotlin.Array";
            }
        } else {
            String a3 = qyd.a(cls2.getName());
            str = a3 == null ? cls2.getCanonicalName() : a3;
        }
        if (str != null) {
            return uq9Var.t(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
        }
        kr5.i("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override // e1a
    public final void o(boolean z, float f) {
        grb grbVar = (grb) this.b;
        grbVar.r.C0(Math.round(((grbVar.e - r0) * f) + grbVar.d));
    }

    @Override // bl0
    public final int o1() {
        bl0 e = e();
        bl0 i = i();
        int o1 = e != null ? e.o1() : 0;
        if (i != null) {
            return en2.f(((foa) this.b).a, i.o1(), o1);
        }
        return o1;
    }

    @Override // zhc
    public final void onStateChanged(boolean z, int i) {
        f89 f89Var = (f89) this.b;
        if (z && f89Var.n.S() >= 0) {
            f89Var.x = true;
        }
        oh8 oh8Var = f89Var.f;
        d89 d89Var = f89Var.y;
        oh8Var.a(z, true);
        gl.r(d89Var);
        if (z) {
            gl.e3(d89Var, 16L);
        }
    }

    @Override // zhc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // vz9
    public final void p(float f) {
        Point point = gl.q;
        if (point.x > point.y) {
            ((f2c) this.b).w0.movePreviewFragment(f);
        }
    }

    public void q() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override // no5
    public final void r(ImageReceiver imageReceiver) {
        ((xm9) this.b).s0(true);
    }

    public final boolean s() {
        n9d n9dVar = ((a9d) this.b).d;
        return n9dVar != null && n9dVar.g();
    }

    @Override // qn6
    public final void setParameters(Bundle bundle) {
        ((MediaCodec) this.b).setParameters(bundle);
    }

    public void t() {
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
            view.post(new uc(view, (byte) 7));
        }
    }

    @Override // m9d
    public final void w(ft2 ft2Var) {
        yad yadVar = (yad) this.b;
        ReentrantLock reentrantLock = yadVar.o;
        reentrantLock.lock();
        try {
            yadVar.m = ft2Var;
            yadVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // bl0
    public final int x0() {
        foa foaVar = (foa) this.b;
        bl0 e = e();
        int x0 = (e == null || !foaVar.d.f()) ? 0 : e.x0();
        bl0 i = i();
        if (i != null) {
            return en2.f(foaVar.a, i.x0(), x0);
        }
        return x0;
    }

    @Override // bl0
    public final int x1() {
        bl0 e = e();
        bl0 i = i();
        int x1 = e != null ? e.x1() : 0;
        if (i != null) {
            return en2.f(((foa) this.b).a, i.x1(), x1);
        }
        return x1;
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        ((gj9) this.b).u0(i, i2, z);
    }

    @Override // t98
    public final void y0() {
        try {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            ((Activity) ((jm2) this.b).c).startActivityForResult(intent, 11);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // m9d
    public final void z0(int i) {
        yad yadVar = (yad) this.b;
        ReentrantLock reentrantLock = yadVar.o;
        reentrantLock.lock();
        try {
            if (yadVar.n) {
                yadVar.n = false;
                yadVar.b.z0(i);
                yadVar.m = null;
                yadVar.l = null;
            } else {
                yadVar.n = true;
                yadVar.d.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // zhc
    public final void onRenderedFirstFrame() {
    }

    @Override // qn6
    public final void c() {
    }

    @Override // qn6
    public final void flush() {
    }

    @Override // qn6
    public final void shutdown() {
    }

    @Override // qn6
    public final void start() {
    }

    @Override // nga
    public final void u() {
    }

    @Override // e1a
    public final void x() {
    }

    @Override // zhc
    public final void onRenderedFirstFrame(tj tjVar) {
    }

    @Override // zhc
    public final void onSeekFinished(tj tjVar) {
    }

    @Override // zhc
    public final void onSeekStarted(tj tjVar) {
    }

    @Override // zhc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public /* synthetic */ us8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public us8(ikc ikcVar, hkc hkcVar) {
        this(ikcVar, hkcVar, l23.b);
        this.a = (byte) 24;
        ikcVar.getClass();
    }

    public us8(ikc ikcVar, hkc hkcVar, n23 n23Var) {
        this.a = (byte) 24;
        ikcVar.getClass();
        hkcVar.getClass();
        n23Var.getClass();
        this.b = new uq9(ikcVar, hkcVar, n23Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public us8(hq4 hq4Var) {
        this(hq4Var.f(), hq4Var.c(), hq4Var.d());
        this.a = (byte) 24;
        hq4Var.getClass();
    }

    @Override // cz7
    public final float get() {
        return ((a6b) this.b).G;
    }

    @Override // zhc
    public final void onError(bic bicVar, Exception exc) {
    }

    @Override // no5
    public final void z(int i, Drawable drawable) {
    }

    @Override // zhc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override // no5
    public final void v(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
