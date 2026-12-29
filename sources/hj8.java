// default package

import android.R;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Looper;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import androidx.profileinstaller.ProfileInstallReceiver;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class hj8 implements di8, exf, wff, an0, u49, s99, bp9, vk2, doa, t18, hgf, aca, d79, ora, k83, s78, nu6, v8a, y65, id2 {
    public final /* synthetic */ byte a;
    public final Object b;

    public hj8(nif nifVar, lif lifVar, a43 a43Var) {
        this.a = (byte) 29;
        nifVar.getClass();
        lifVar.getClass();
        a43Var.getClass();
        this.b = new cc7(nifVar, lifVar, a43Var);
    }

    @Override // bp9
    public final void A0(CharSequence charSequence) {
        as9 as9Var = ((qp9) this.b).W;
        if (as9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        as9Var.a.D4(charSequence.toString());
    }

    @Override // id2
    public final boolean A1(pd2 pd2Var, bxb bxbVar) {
        return false;
    }

    @Override // y65
    public final long B() {
        return ((bp7) this.b).i0;
    }

    @Override // k83
    public final long C(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // id2
    public final boolean C0(long j) {
        return false;
    }

    public final void C1() {
        yv1 yv1Var;
        bxb bxbVar;
        kj8 kj8Var = (kj8) ((n82) this.b).e;
        if (!kj8Var.M || (yv1Var = kj8Var.Y) == null || (bxbVar = yv1Var.e) == null || qe2.N(bxbVar) || !bxbVar.slowmode_enabled || kj8Var.a0 == 2) {
            return;
        }
        qk.r0(kj8Var, fj6.M0(2131744804, null), fj6.M0(2131744797, null), null);
        if (kj8Var.a0 == 1) {
            kj8Var.a0 = (byte) 2;
        }
    }

    @Override // k83
    public final vc9 D(long j) {
        return (vc9) this.b;
    }

    @Override // an0
    public final int D0() {
        an0 q1 = q1();
        if (q1 != null) {
            return q1.D0();
        }
        return 0;
    }

    @Override // bp9
    public final xje E0() {
        return (qp9) this.b;
    }

    @Override // id2
    public final boolean E1() {
        return false;
    }

    @Override // vk2
    public final boolean F0(float f, float f2) {
        vt9 vt9Var = (vt9) this.b;
        ut9 j0 = vt9Var.j0(f, f2);
        if (j0 == null || j0.b) {
            j0 = null;
        }
        vt9Var.g0 = j0;
        return j0 != null;
    }

    @Override // doa
    public final void G() {
        byte b = this.a;
    }

    @Override // vk2
    public final void I(float f, float f2) {
        xu9 xu9Var;
        id2 id2Var;
        vt9 vt9Var = (vt9) this.b;
        ut9 ut9Var = vt9Var.g0;
        if (ut9Var == null || (id2Var = (xu9Var = vt9Var.a).F) == null) {
            return;
        }
        id2Var.P0(xu9Var.E, ut9Var.c);
    }

    @Override // s78
    public final void I0(float f) {
        ((fdb) this.b).setOutlineWidth(f);
    }

    @Override // vk2
    public final boolean I1() {
        return true;
    }

    @Override // id2
    public final boolean J() {
        return false;
    }

    @Override // vk2
    public final boolean J0(View view, float f, float f2) {
        vt9 vt9Var = (vt9) this.b;
        if (vt9Var.g0 == null) {
            return false;
        }
        ut9 j0 = vt9Var.j0(f, f2);
        ut9 ut9Var = vt9Var.g0;
        if (j0 != ut9Var) {
            return false;
        }
        xu9 xu9Var = vt9Var.a;
        id2 id2Var = xu9Var.F;
        if (id2Var == null) {
            return true;
        }
        id2Var.j0(xu9Var.E, ut9Var.c);
        return true;
    }

    @Override // k83
    public final boolean K0() {
        return true;
    }

    @Override // id2
    public final boolean K1(nn nnVar) {
        return false;
    }

    @Override // id2
    public final boolean L() {
        return false;
    }

    @Override // bp9
    public final nm0 L0() {
        return ((qp9) this.b).a;
    }

    public final hif L1(Class cls) {
        String str;
        String a;
        fk2 a2 = pi9.a(cls);
        cc7 cc7Var = (cc7) this.b;
        Map map = fk2.b;
        Class cls2 = a2.a;
        cls2.getClass();
        if (cls2.isAnonymousClass() || cls2.isLocalClass()) {
            str = null;
        } else if (cls2.isArray()) {
            Class<?> componentType = cls2.getComponentType();
            str = (!componentType.isPrimitive() || (a = b0h.a(componentType.getName())) == null) ? null : a.concat("Array");
            if (str == null) {
                str = "kotlin.Array";
            }
        } else {
            String a3 = b0h.a(cls2.getName());
            str = a3 == null ? cls2.getCanonicalName() : a3;
        }
        if (str != null) {
            return cc7Var.D(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
        }
        ej6.j("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override // s99
    public final void M(String str) {
        ba9 ba9Var = (ba9) this.b;
        if (ba9Var.getParentActivity() != null) {
            f21.u(ba9Var.getParentActivity(), str);
        }
    }

    @Override // k83
    public final long M0() {
        return 0L;
    }

    @Override // id2
    public final boolean M1(pd2 pd2Var, k2d k2dVar) {
        return false;
    }

    @Override // id2
    public final int N() {
        return 0;
    }

    @Override // k83
    public final long N0(long j) {
        return 1L;
    }

    @Override // an0
    public final int N1() {
        an0 q1 = q1();
        if (q1 != null) {
            return q1.N1();
        }
        return 0;
    }

    @Override // an0
    public final int O0() {
        gva gvaVar;
        gva gvaVar2;
        an0 q1 = q1();
        if (q1 == null) {
            return 0;
        }
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        gvaVar = ((e) profileActivity).simpleActionBar;
        if (gvaVar == null) {
            return 0;
        }
        gvaVar2 = ((e) profileActivity).simpleActionBar;
        if (gvaVar2.D0) {
            return q1.O0();
        }
        return 0;
    }

    @Override // id2
    public final int P(pd2 pd2Var) {
        return 0;
    }

    @Override // an0
    public final float Q0() {
        an0 q1 = q1();
        if (q1 != null) {
            return q1.Q0();
        }
        return -1.0f;
    }

    @Override // id2
    public final hw1 R() {
        return null;
    }

    @Override // an0
    public final float R0() {
        an0 q1 = q1();
        if (q1 != null) {
            return q1.R0();
        }
        return -1.0f;
    }

    @Override // id2
    public final go8 R1() {
        return null;
    }

    @Override // u49
    public final void T() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // id2
    public final boolean T1(long j) {
        return false;
    }

    @Override // vk2
    public final boolean U() {
        return true;
    }

    @Override // id2
    public final boolean U0(pd2 pd2Var, gvc gvcVar) {
        return false;
    }

    @Override // bp9
    public final void U1() {
        as9 as9Var = ((qp9) this.b).W;
        if (as9Var != null) {
            as9Var.a.f4();
        }
    }

    @Override // y65
    public final void V(int i, int i2, float f, float f2, Matrix matrix) {
        ((bp7) this.b).e(i, i2, 0.0f, f, f2, matrix);
    }

    @Override // id2
    public final String W0(pd2 pd2Var) {
        return null;
    }

    @Override // id2
    public final boolean X() {
        return false;
    }

    @Override // ora
    public final a8 X0(int i, Runnable runnable, String str, boolean z, boolean z2) {
        h16 h16Var = (h16) this.b;
        int A = h16Var.A();
        h16Var.b(i, str, new kz6((Object) runnable, z2, (Object) h16Var, (byte) 24), z);
        View z3 = h16Var.z(A);
        if (z3 instanceof a8) {
            return (a8) z3;
        }
        return null;
    }

    @Override // id2
    public final boolean X1(dc7 dc7Var) {
        return true;
    }

    @Override // id2
    public final CharacterStyle Y(pd2 pd2Var) {
        return null;
    }

    @Override // exf
    public final void Z(Canvas canvas, rwf rwfVar) {
        Paint paint = (Paint) this.b;
        paint.setAlpha(rwfVar.a);
        canvas.save();
        canvas.concat(rwfVar.c);
        canvas.drawBitmap(rwfVar.h, 0.0f, 0.0f, paint);
        canvas.restore();
    }

    @Override // bp9
    public final boolean Z0() {
        as9 as9Var = ((qp9) this.b).W;
        return as9Var != null && as9Var.a.e5();
    }

    @Override // id2
    public final boolean Z1(pd2 pd2Var) {
        return false;
    }

    @Override // bp9, vp9
    public final void a(wp9 wp9Var) {
        as9 as9Var = ((qp9) this.b).W;
        if (as9Var != null) {
            fs9 fs9Var = as9Var.a;
            fs9Var.r4(wp9Var);
            fs9Var.s3.L(wp9Var, true);
        }
    }

    @Override // id2
    public final boolean a0() {
        return false;
    }

    @Override // id2
    public final boolean a1(pd2 pd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    public void a2() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override // k83
    public final long b(long j) {
        return 0L;
    }

    @Override // id2
    public final boolean c() {
        return false;
    }

    public final void c2(fb4 fb4Var, cb4 cb4Var) {
        h1f h1fVar = (h1f) this.b;
        h1fVar.c();
        h1fVar.f.e(-1, new hv9(this, fb4Var, cb4Var));
        if (h1fVar.a()) {
            i50 i50Var = new i50();
            if (Looper.myLooper() != h1fVar.k) {
                rfe.b("Transformer is accessed on the wrong thread.");
                return;
            }
            sd3 sd3Var = h1fVar.o;
            int i = (sd3Var == null ? 0 : sd3Var.b(i50Var)) == 2 ? i50Var.a : -1;
            if (h1fVar.s == null) {
                h1fVar.d();
            }
            oy3 oy3Var = h1fVar.s;
            oy3Var.getClass();
            oy3Var.f(i, cb4Var, fb4Var);
        }
        h1fVar.o = null;
    }

    @Override // nu6
    public final void d(int i, e63 e63Var, long j, int i2) {
        ((MediaCodec) this.b).queueSecureInputBuffer(i, 0, e63Var.i, j, i2);
    }

    @Override // nu6
    public final void e(int i, int i2, int i3, long j) {
        ((MediaCodec) this.b).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // u49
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

    @Override // v8a
    public final int f0() {
        tme tmeVar = (tme) this.b;
        return tmeVar.d - tmeVar.c;
    }

    @Override // hgf
    public final void g(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        cm8 cm8Var = secretMediaViewer.H;
        if (cm8Var != null) {
            long U = cm8Var.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.H.p0((long) (f * U), false);
            }
            secretMediaViewer.H.g0();
        }
    }

    @Override // id2
    public final boolean g2(int i) {
        return false;
    }

    @Override // e79
    public final Object get() {
        return new ala((fta) ((d79) this.b).get());
    }

    @Override // v8a
    public final CharSequence getContentDescription() {
        tme tmeVar = (tme) this.b;
        return String.valueOf(Math.round((tmeVar.b.getProgress() * (tmeVar.d - r0)) + tmeVar.c));
    }

    @Override // vk2
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // di8
    public final void h(ei8 ei8Var) {
        boolean z;
        int intValue = ((Integer) ei8Var.getTag()).intValue();
        kj8 kj8Var = (kj8) ((n82) this.b).e;
        rv6 rv6Var = kj8Var.N;
        int i = -1;
        if (rv6Var != null) {
            bw6 bw6Var = (bw6) rv6Var.e.get(intValue);
            boolean containsKey = kj8Var.b.containsKey(Integer.valueOf(bw6Var.C));
            z = !containsKey;
            if (!containsKey && kj8Var.L > 0 && kj8Var.b.size() >= kj8Var.L) {
                C1();
                return;
            }
            if (kj8Var.e && !containsKey) {
                i = kj8Var.c.size();
            }
            ei8Var.e(i, z, true);
            kj8Var.j0(intValue, bw6Var);
        } else {
            nm.x1(kj8Var.getParentActivity().getCurrentFocus());
            fw6 fw6Var = (fw6) kj8Var.f.get(intValue);
            boolean containsKey2 = kj8Var.b.containsKey(fw6Var.B);
            z = !containsKey2;
            if (!containsKey2 && kj8Var.L > 0 && kj8Var.b.size() >= kj8Var.L) {
                C1();
                return;
            }
            if (kj8Var.e && !containsKey2) {
                i = kj8Var.c.size();
            }
            ei8Var.e(i, z, true);
            kj8Var.j0(intValue, fw6Var);
        }
        kj8Var.v0(z ? 1 : 2);
        kj8Var.w0.g();
    }

    @Override // id2
    public final boolean h0(pd2 pd2Var, boolean z) {
        return false;
    }

    @Override // bp9
    public final void h1(int i, int i2) {
        uq9 uq9Var;
        as9 as9Var = ((qp9) this.b).W;
        if (as9Var == null || (uq9Var = as9Var.a.U3) == null) {
            return;
        }
        uq9Var.f(i, i2);
    }

    @Override // id2
    public final boolean h2(pd2 pd2Var, dc7 dc7Var) {
        return false;
    }

    @Override // hgf
    public final void i(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        cm8 cm8Var = secretMediaViewer.H;
        if (cm8Var != null) {
            cm8Var.f0();
            long U = secretMediaViewer.H.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.H.p0((long) (f * U), false);
            }
        }
    }

    @Override // vk2
    public final void i0() {
        vt9 vt9Var = (vt9) this.b;
        vt9Var.m0(vt9Var.g0);
    }

    @Override // k83
    public final long i1(long j, long j2) {
        return 1L;
    }

    @Override // id2
    public final boolean j() {
        return true;
    }

    @Override // an0
    public final int k0() {
        gva gvaVar;
        gva gvaVar2;
        an0 q1 = q1();
        if (q1 == null) {
            return 0;
        }
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        gvaVar = ((e) profileActivity).simpleActionBar;
        if (gvaVar == null) {
            return 0;
        }
        gvaVar2 = ((e) profileActivity).simpleActionBar;
        if (gvaVar2.D0) {
            return q1.k0();
        }
        return 0;
    }

    @Override // id2
    public final zje k2() {
        return null;
    }

    @Override // an0
    public final int l() {
        an0 q1 = q1();
        if (q1 != null) {
            return q1.l();
        }
        return yle.u0(yle.A8, ((ProfileActivity) this.b).D0);
    }

    @Override // bp9
    public final void l1() {
        as9 as9Var = ((qp9) this.b).W;
        if (as9Var != null) {
            fs9 fs9Var = as9Var.a;
            uq9 uq9Var = fs9Var.U3;
            if (uq9Var != null) {
                uq9Var.g();
            }
            fs9Var.s3.onContentChanged();
        }
    }

    @Override // vk2
    public final void m(float f, float f2) {
        vt9 vt9Var = (vt9) this.b;
        ut9 j0 = vt9Var.j0(f, f2);
        ut9 ut9Var = vt9Var.g0;
        if (j0 != ut9Var) {
            ut9Var = null;
        }
        vt9Var.m0(ut9Var);
    }

    @Override // doa
    public final boolean m0() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                if (nm.H3()) {
                    ((d1a) obj).M.k(0L, 33, null, null, null, null);
                    break;
                }
                break;
            default:
                o41 k = ((v4b) obj).i().k(false);
                k.u = true;
                k.j();
                break;
        }
        return true;
    }

    @Override // id2
    public final boolean m1(pd2 pd2Var, gvc gvcVar, boolean z) {
        pre preVar = (pre) this.b;
        if (preVar.O.getDelegate() != null) {
            return preVar.O.getDelegate().m1(preVar.O, gvcVar, z);
        }
        return false;
    }

    @Override // vk2
    public final void n0() {
        vt9 vt9Var = (vt9) this.b;
        vt9Var.m0(null);
        vt9Var.g0 = null;
    }

    @Override // id2
    public final boolean n1() {
        return false;
    }

    @Override // v8a
    public final void o(boolean z, float f) {
        tme tmeVar = (tme) this.b;
        tmeVar.L.M0(Math.round(((tmeVar.d - r0) * f) + tmeVar.c));
    }

    @Override // ora
    public final void o0() {
        ((h16) this.b).k();
    }

    @Override // id2
    public final /* synthetic */ boolean o1(dc7 dc7Var) {
        return oq1.a(dc7Var);
    }

    @Override // wff
    public final void onError(yff yffVar, Exception exc) {
        byte b = this.a;
    }

    @Override // wff
    public final void onRenderedFirstFrame() {
        byte b = this.a;
    }

    @Override // wff
    public final void onSeekFinished(al alVar) {
        byte b = this.a;
    }

    @Override // wff
    public final void onSeekStarted(al alVar) {
        byte b = this.a;
    }

    @Override // wff
    public final void onStateChanged(boolean z, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                tw8 tw8Var = (tw8) obj;
                sw8 sw8Var = tw8Var.P;
                nm.r(sw8Var);
                yff yffVar = tw8Var.H;
                if (yffVar != null && yffVar.c0()) {
                    nm.h3(sw8Var);
                    break;
                }
                break;
            default:
                xf9 xf9Var = (xf9) obj;
                if (z && xf9Var.n.S() >= 0) {
                    xf9Var.x = true;
                }
                pp8 pp8Var = xf9Var.f;
                gz8 gz8Var = xf9Var.y;
                pp8Var.a(z, true);
                nm.r(gz8Var);
                if (z) {
                    nm.i3(gz8Var, 16L);
                    break;
                }
                break;
        }
    }

    @Override // wff
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        byte b = this.a;
        return false;
    }

    @Override // wff
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.a) {
            case 2:
                ((tw8) this.b).h();
                break;
        }
    }

    @Override // wff
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        byte b = this.a;
    }

    @Override // k83
    public final long p0(long j, long j2) {
        return 0L;
    }

    @Override // id2
    public final boolean p1(pd2 pd2Var, int i) {
        return false;
    }

    @Override // ora
    public final a8 q0(String str) {
        a8 g = ((h16) this.b).g();
        g.setText(str);
        return g;
    }

    public final an0 q1() {
        gva gvaVar;
        gva gvaVar2;
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        gvaVar = ((e) profileActivity).simpleActionBar;
        if (gvaVar == null) {
            return null;
        }
        gvaVar2 = ((e) profileActivity).simpleActionBar;
        return gvaVar2.getMenuGlassColorProvider();
    }

    @Override // bp9
    public final void s() {
        qp9 qp9Var = (qp9) this.b;
        as9 as9Var = qp9Var.W;
        if (as9Var != null) {
            as9Var.a.c4(qp9Var.a);
        }
    }

    @Override // nu6
    public final void setParameters(Bundle bundle) {
        ((MediaCodec) this.b).setParameters(bundle);
    }

    @Override // s99
    public final void t0(t99 t99Var) {
        ba9 ba9Var = (ba9) this.b;
        FrameLayout frameLayout = ba9Var.f;
        if (frameLayout != null) {
            frameLayout.removeView(t99Var);
        }
        if (ba9Var.J == t99Var) {
            ba9Var.J = null;
        }
        pa9 pa9Var = ba9Var.d;
        if (pa9Var != null) {
            pa9Var.setScanHidden(false);
        }
    }

    @Override // an0
    public final float u1() {
        an0 q1 = q1();
        if (q1 != null) {
            return q1.u1();
        }
        return 0.0f;
    }

    @Override // id2
    public final boolean v0(pd2 pd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // an0
    public final int v1() {
        an0 q1 = q1();
        if (q1 != null) {
            return q1.v1();
        }
        return 0;
    }

    @Override // id2
    public final String w(long j) {
        return null;
    }

    @Override // t18
    public final b4g w1(View view, b4g b4gVar) {
        ex5 J0 = nm.J0(b4gVar, false);
        l4a l4aVar = (l4a) this.b;
        l4aVar.w.setPadding(J0.a, J0.b, J0.c, J0.d);
        l4aVar.s.requestLayout();
        return b4g.b;
    }

    @Override // k83
    public final long x(long j, long j2) {
        return 0L;
    }

    @Override // id2
    public final boolean x0(pd2 pd2Var) {
        return false;
    }

    @Override // id2
    public final int y0() {
        return 0;
    }

    public void y2() {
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
            view.post(new de(view, (byte) 6));
        }
    }

    @Override // bp9
    public final yje z0() {
        as9 as9Var = ((qp9) this.b).W;
        if (as9Var == null) {
            return null;
        }
        return as9Var.a.getTextSelectionHelper();
    }

    @Override // id2
    public final void z1(pd2 pd2Var, d5d d5dVar, String str, boolean z) {
        f21.u(pd2Var.getContext(), str);
    }

    @Override // wff
    public final void onRenderedFirstFrame(al alVar) {
        byte b = this.a;
    }

    @Override // s78
    public final float get() {
        return ((fdb) this.b).J;
    }

    private final void F1() {
    }

    private final void H1() {
    }

    private final void n2() {
    }

    private final void p2() {
    }

    @Override // nu6
    public final void B0() {
    }

    @Override // id2
    public final void J1() {
    }

    @Override // id2
    public final void b1() {
    }

    @Override // id2
    public final void d2() {
    }

    @Override // nu6
    public final void flush() {
    }

    @Override // id2
    public final void i2() {
    }

    @Override // id2
    public final void n() {
    }

    @Override // id2
    public final void s0() {
    }

    @Override // nu6
    public final void shutdown() {
    }

    @Override // nu6
    public final void start() {
    }

    @Override // id2
    public final void t() {
    }

    @Override // v8a
    public final void y() {
    }

    public hj8() {
        this.a = (byte) 1;
        this.b = new Paint(2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public hj8(nif nifVar, lif lifVar) {
        this(nifVar, lifVar, y33.b);
        this.a = (byte) 29;
        nifVar.getClass();
    }

    private final void o2(al alVar) {
    }

    private final void q2(al alVar) {
    }

    private final void r2(al alVar) {
    }

    private final void s2(al alVar) {
    }

    private final void t2(al alVar) {
    }

    private final void u2(al alVar) {
    }

    private final void v2(SurfaceTexture surfaceTexture) {
    }

    @Override // id2
    public final void A(pd2 pd2Var) {
    }

    @Override // id2
    public final void D1(pd2 pd2Var) {
    }

    @Override // id2
    public final void F(pd2 pd2Var) {
    }

    @Override // id2
    public final void H0(pd2 pd2Var) {
    }

    @Override // id2
    public final void O(pd2 pd2Var) {
    }

    @Override // id2
    public final void P1(pd2 pd2Var) {
    }

    @Override // id2
    public final void Q(pd2 pd2Var) {
    }

    @Override // id2
    public final void Q1(pd2 pd2Var) {
    }

    @Override // id2
    public final void S(dc7 dc7Var) {
    }

    @Override // id2
    public final void S0(pd2 pd2Var) {
    }

    @Override // id2
    public final void V1(pd2 pd2Var) {
    }

    @Override // id2
    public final void W(int i) {
    }

    @Override // id2
    public final void Y0(pd2 pd2Var) {
    }

    @Override // id2
    public final void c0(dc7 dc7Var) {
    }

    @Override // id2
    public final void c1(pd2 pd2Var) {
    }

    @Override // id2
    public final void d0(String str) {
    }

    @Override // id2
    public final void e1(pd2 pd2Var) {
    }

    @Override // id2
    public final void e2(pd2 pd2Var) {
    }

    @Override // id2
    public final void f1(pd2 pd2Var) {
    }

    @Override // id2
    public final void g0(pd2 pd2Var) {
    }

    @Override // id2
    public final void k1(pd2 pd2Var) {
    }

    @Override // id2
    public final void l2(pd2 pd2Var) {
    }

    @Override // id2
    public final void p(pd2 pd2Var) {
    }

    @Override // id2
    public final void t1(zb7 zb7Var) {
    }

    public /* synthetic */ hj8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public hj8(du4 du4Var) {
        this(du4Var.f(), du4Var.c(), du4Var.d());
        this.a = (byte) 29;
        du4Var.getClass();
    }

    private final void j2(yff yffVar, Exception exc) {
    }

    private final void m2(yff yffVar, Exception exc) {
    }

    @Override // id2
    public final void G0(pd2 pd2Var, boolean z) {
    }

    @Override // id2
    public final void G1(pd2 pd2Var, es0 es0Var) {
    }

    @Override // id2
    public final void P0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // id2
    public final void S1(String str, String str2) {
    }

    @Override // id2
    public final void Y1(pd2 pd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // id2
    public final void e0(pd2 pd2Var, int i) {
    }

    @Override // id2
    public final void j0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // k83
    public final long q(long j, long j2) {
        return j2;
    }

    @Override // id2
    public final void s1(pd2 pd2Var, boolean z) {
    }

    @Override // id2
    public final void u(pd2 pd2Var, whc whcVar) {
    }

    @Override // id2
    public final void u0(pd2 pd2Var, f18 f18Var) {
    }

    @Override // id2
    public final void w0(pd2 pd2Var, long j) {
    }

    @Override // id2
    public final void x1(pd2 pd2Var, int i) {
    }

    @Override // id2
    public final void E(pd2 pd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // id2
    public final void K(pd2 pd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // id2
    public final void O1(pd2 pd2Var, TLObject tLObject, boolean z) {
    }

    @Override // id2
    public final void T0(pd2 pd2Var, float f, float f2) {
    }

    @Override // id2
    public final void b2(pd2 pd2Var, float f, float f2) {
    }

    @Override // id2
    public final void f2(pd2 pd2Var, boolean z, boolean z2) {
    }

    @Override // id2
    public final void j1(pd2 pd2Var, float f, float f2) {
    }

    @Override // vk2
    public final void k(View view, float f, float f2) {
    }

    @Override // id2
    public final void l0(pd2 pd2Var, int i, int i2) {
    }

    @Override // vk2
    public final void r1(View view, float f, float f2) {
    }

    @Override // vk2
    public final void v(View view, float f, float f2) {
    }

    @Override // id2
    public final void y1(pd2 pd2Var, boolean z, boolean z2) {
    }

    @Override // id2
    public final void z(pd2 pd2Var, float f, float f2) {
    }

    private final void w2(int i, int i2, float f, int i3) {
    }

    private final void x2(int i, int i2, float f, int i3) {
    }

    @Override // id2
    public final void V0(pd2 pd2Var, k2d k2dVar, TLRPC.Document document, String str) {
    }

    @Override // id2
    public final void W1(pd2 pd2Var, k2d k2dVar, float f, float f2) {
    }

    @Override // id2
    public final void r(pd2 pd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // id2
    public final void r0(pd2 pd2Var, float f, float f2, boolean z) {
    }

    @Override // id2
    public final void H(pd2 pd2Var, int i, float f, float f2, boolean z) {
    }

    @Override // id2
    public final void d1(pd2 pd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // id2
    public final void g1(pd2 pd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // id2
    public final void b0(pd2 pd2Var, bxb bxbVar, int i, float f, float f2, boolean z) {
    }

    @Override // id2
    public final void B1(dc7 dc7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
