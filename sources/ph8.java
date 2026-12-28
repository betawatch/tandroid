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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class ph8 implements kg8, jtf, acf, an0, c39, x79, in9, uk2, hma, c08, kcf, faa, l59, vpa, j83, a68, gt6, z6a, x65, hd2 {
    public final /* synthetic */ byte a;
    public final Object b;

    public ph8(qef qefVar, oef oefVar, z33 z33Var) {
        this.a = (byte) 29;
        qefVar.getClass();
        oefVar.getClass();
        z33Var.getClass();
        this.b = new wa7(qefVar, oefVar, z33Var);
    }

    @Override // in9
    public final bhe A0() {
        return (xn9) this.b;
    }

    @Override // hd2
    public final boolean A1(od2 od2Var, tub tubVar) {
        return false;
    }

    @Override // x65
    public final long B() {
        return ((wn7) this.b).i0;
    }

    @Override // j83
    public final long C(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // hd2
    public final boolean C0(long j) {
        return false;
    }

    @Override // j83
    public final cb9 D(long j) {
        return (cb9) this.b;
    }

    @Override // an0
    public final int D0() {
        an0 l1 = l1();
        if (l1 != null) {
            return l1.D0();
        }
        return 0;
    }

    @Override // uk2
    public final boolean E0(float f, float f2) {
        ds9 ds9Var = (ds9) this.b;
        cs9 j0 = ds9Var.j0(f, f2);
        if (j0 == null || j0.b) {
            j0 = null;
        }
        ds9Var.g0 = j0;
        return j0 != null;
    }

    @Override // hd2
    public final boolean E1() {
        return false;
    }

    @Override // j83
    public final boolean F0() {
        return true;
    }

    @Override // hma
    public final void G() {
        byte b = this.a;
    }

    @Override // uk2
    public final boolean H1() {
        return true;
    }

    @Override // uk2
    public final void I(float f, float f2) {
        ft9 ft9Var;
        hd2 hd2Var;
        ds9 ds9Var = (ds9) this.b;
        cs9 cs9Var = ds9Var.g0;
        if (cs9Var == null || (hd2Var = (ft9Var = ds9Var.a).F) == null) {
            return;
        }
        hd2Var.P0(ft9Var.E, cs9Var.c);
    }

    @Override // uk2
    public final boolean I0(View view, float f, float f2) {
        ds9 ds9Var = (ds9) this.b;
        if (ds9Var.g0 == null) {
            return false;
        }
        cs9 j0 = ds9Var.j0(f, f2);
        cs9 cs9Var = ds9Var.g0;
        if (j0 != cs9Var) {
            return false;
        }
        ft9 ft9Var = ds9Var.a;
        hd2 hd2Var = ft9Var.F;
        if (hd2Var == null) {
            return true;
        }
        hd2Var.k0(ft9Var.E, cs9Var.c);
        return true;
    }

    @Override // hd2
    public final boolean J() {
        return false;
    }

    @Override // in9
    public final nm0 J0() {
        return ((xn9) this.b).a;
    }

    @Override // hd2
    public final boolean J1(nn nnVar) {
        return false;
    }

    @Override // a68
    public final void K0(float f) {
        ((mbb) this.b).setOutlineWidth(f);
    }

    public final kef K1(Class cls) {
        String str;
        String a;
        ek2 a2 = xg9.a(cls);
        wa7 wa7Var = (wa7) this.b;
        Map map = ek2.b;
        Class cls2 = a2.a;
        cls2.getClass();
        if (cls2.isAnonymousClass() || cls2.isLocalClass()) {
            str = null;
        } else if (cls2.isArray()) {
            Class<?> componentType = cls2.getComponentType();
            str = (!componentType.isPrimitive() || (a = owg.a(componentType.getName())) == null) ? null : a.concat("Array");
            if (str == null) {
                str = "kotlin.Array";
            }
        } else {
            String a3 = owg.a(cls2.getName());
            str = a3 == null ? cls2.getCanonicalName() : a3;
        }
        if (str != null) {
            return wa7Var.D(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
        }
        ji6.l("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override // hd2
    public final boolean L() {
        return false;
    }

    @Override // j83
    public final long L0() {
        return 0L;
    }

    @Override // hd2
    public final boolean L1(od2 od2Var, qzc qzcVar) {
        return false;
    }

    @Override // x79
    public final void M(String str) {
        i89 i89Var = (i89) this.b;
        if (i89Var.getParentActivity() != null) {
            e21.u(i89Var.getParentActivity(), str);
        }
    }

    @Override // j83
    public final long M0(long j) {
        return 1L;
    }

    @Override // an0
    public final int M1() {
        an0 l1 = l1();
        if (l1 != null) {
            return l1.M1();
        }
        return 0;
    }

    @Override // hd2
    public final int N() {
        return 0;
    }

    @Override // vpa
    public final a8 N0(int i, Runnable runnable, String str, boolean z, boolean z2) {
        g16 g16Var = (g16) this.b;
        int A = g16Var.A();
        g16Var.b(i, str, new dy6((Object) runnable, z2, (Object) g16Var, (byte) 24), z);
        View z3 = g16Var.z(A);
        if (z3 instanceof a8) {
            return (a8) z3;
        }
        return null;
    }

    @Override // an0
    public final int O0() {
        mta mtaVar;
        mta mtaVar2;
        an0 l1 = l1();
        if (l1 == null) {
            return 0;
        }
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        mtaVar = ((e) profileActivity).simpleActionBar;
        if (mtaVar == null) {
            return 0;
        }
        mtaVar2 = ((e) profileActivity).simpleActionBar;
        if (mtaVar2.D0) {
            return l1.O0();
        }
        return 0;
    }

    @Override // hd2
    public final int P(od2 od2Var) {
        return 0;
    }

    @Override // an0
    public final float Q0() {
        an0 l1 = l1();
        if (l1 != null) {
            return l1.Q0();
        }
        return -1.0f;
    }

    @Override // hd2
    public final om8 Q1() {
        return null;
    }

    @Override // hd2
    public final hw1 R() {
        return null;
    }

    @Override // an0
    public final float R0() {
        an0 l1 = l1();
        if (l1 != null) {
            return l1.R0();
        }
        return -1.0f;
    }

    @Override // c39
    public final void S() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // hd2
    public final boolean S1(long j) {
        return false;
    }

    @Override // in9
    public final void T1() {
        hq9 hq9Var = ((xn9) this.b).W;
        if (hq9Var != null) {
            hq9Var.a.f4();
        }
    }

    @Override // vpa
    public final void U() {
        ((g16) this.b).k();
    }

    @Override // hd2
    public final boolean U0(od2 od2Var, nsc nscVar) {
        return false;
    }

    @Override // uk2
    public final boolean V() {
        return true;
    }

    @Override // x65
    public final void W(int i, int i2, float f, float f2, Matrix matrix) {
        ((wn7) this.b).e(i, i2, 0.0f, f, f2, matrix);
    }

    @Override // hd2
    public final String W0(od2 od2Var) {
        return null;
    }

    @Override // in9
    public final boolean X0() {
        hq9 hq9Var = ((xn9) this.b).W;
        return hq9Var != null && hq9Var.a.e5();
    }

    @Override // hd2
    public final boolean X1(xa7 xa7Var) {
        return true;
    }

    @Override // hd2
    public final boolean Y() {
        return false;
    }

    @Override // hd2
    public final CharacterStyle Z(od2 od2Var) {
        return null;
    }

    @Override // in9
    public final void Z0(int i, int i2) {
        bp9 bp9Var;
        hq9 hq9Var = ((xn9) this.b).W;
        if (hq9Var == null || (bp9Var = hq9Var.a.U3) == null) {
            return;
        }
        bp9Var.f(i, i2);
    }

    @Override // hd2
    public final boolean Z1(od2 od2Var) {
        return false;
    }

    @Override // in9, co9
    public final void a(do9 do9Var) {
        hq9 hq9Var = ((xn9) this.b).W;
        if (hq9Var != null) {
            mq9 mq9Var = hq9Var.a;
            mq9Var.r4(do9Var);
            mq9Var.s3.L(do9Var, true);
        }
    }

    @Override // jtf
    public final void a0(Canvas canvas, xsf xsfVar) {
        Paint paint = (Paint) this.b;
        paint.setAlpha(xsfVar.a);
        canvas.save();
        canvas.concat(xsfVar.c);
        canvas.drawBitmap(xsfVar.h, 0.0f, 0.0f, paint);
        canvas.restore();
    }

    @Override // hd2
    public final boolean a1(od2 od2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    public void a2() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override // j83
    public final long b(long j) {
        return 0L;
    }

    @Override // hd2
    public final boolean b0() {
        return false;
    }

    @Override // hd2
    public final boolean c() {
        return false;
    }

    public final void c2(eb4 eb4Var, bb4 bb4Var) {
        eye eyeVar = (eye) this.b;
        eyeVar.c();
        eyeVar.f.e(-1, new dx9(this, eb4Var, bb4Var));
        if (eyeVar.a()) {
            i50 i50Var = new i50();
            if (Looper.myLooper() != eyeVar.k) {
                vce.b("Transformer is accessed on the wrong thread.");
                return;
            }
            rd3 rd3Var = eyeVar.o;
            int i = (rd3Var == null ? 0 : rd3Var.b(i50Var)) == 2 ? i50Var.a : -1;
            if (eyeVar.s == null) {
                eyeVar.d();
            }
            ny3 ny3Var = eyeVar.s;
            ny3Var.getClass();
            ny3Var.f(i, bb4Var, eb4Var);
        }
        eyeVar.o = null;
    }

    @Override // gt6
    public final void d(int i, d63 d63Var, long j, int i2) {
        ((MediaCodec) this.b).queueSecureInputBuffer(i, 0, d63Var.i, j, i2);
    }

    @Override // gt6
    public final void e(int i, int i2, int i3, long j) {
        ((MediaCodec) this.b).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // c39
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

    @Override // kcf
    public final void g(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        kk8 kk8Var = secretMediaViewer.H;
        if (kk8Var != null) {
            long U = kk8Var.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.H.p0((long) (f * U), false);
            }
            secretMediaViewer.H.g0();
        }
    }

    @Override // z6a
    public final int g0() {
        vje vjeVar = (vje) this.b;
        return vjeVar.d - vjeVar.c;
    }

    @Override // hd2
    public final boolean g2(int i) {
        return false;
    }

    @Override // m59
    public final Object get() {
        return new fja((mra) ((l59) this.b).get());
    }

    @Override // z6a
    public final CharSequence getContentDescription() {
        vje vjeVar = (vje) this.b;
        return String.valueOf(Math.round((vjeVar.b.getProgress() * (vjeVar.d - r0)) + vjeVar.c));
    }

    @Override // uk2
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // kg8
    public final void h(lg8 lg8Var) {
        boolean z;
        int intValue = ((Integer) lg8Var.getTag()).intValue();
        sh8 sh8Var = (sh8) ((m82) this.b).e;
        lu6 lu6Var = sh8Var.N;
        int i = -1;
        if (lu6Var != null) {
            uu6 uu6Var = (uu6) lu6Var.e.get(intValue);
            boolean containsKey = sh8Var.b.containsKey(Integer.valueOf(uu6Var.C));
            z = !containsKey;
            if (!containsKey && sh8Var.L > 0 && sh8Var.b.size() >= sh8Var.L) {
                w1();
                return;
            }
            if (sh8Var.e && !containsKey) {
                i = sh8Var.c.size();
            }
            lg8Var.e(i, z, true);
            sh8Var.j0(intValue, uu6Var);
        } else {
            nm.x1(sh8Var.getParentActivity().getCurrentFocus());
            yu6 yu6Var = (yu6) sh8Var.f.get(intValue);
            boolean containsKey2 = sh8Var.b.containsKey(yu6Var.B);
            z = !containsKey2;
            if (!containsKey2 && sh8Var.L > 0 && sh8Var.b.size() >= sh8Var.L) {
                w1();
                return;
            }
            if (sh8Var.e && !containsKey2) {
                i = sh8Var.c.size();
            }
            lg8Var.e(i, z, true);
            sh8Var.j0(intValue, yu6Var);
        }
        sh8Var.v0(z ? 1 : 2);
        sh8Var.w0.g();
    }

    @Override // j83
    public final long h1(long j, long j2) {
        return 1L;
    }

    @Override // hd2
    public final boolean h2(od2 od2Var, xa7 xa7Var) {
        return false;
    }

    @Override // kcf
    public final void i(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        kk8 kk8Var = secretMediaViewer.H;
        if (kk8Var != null) {
            kk8Var.f0();
            long U = secretMediaViewer.H.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.H.p0((long) (f * U), false);
            }
        }
    }

    @Override // hd2
    public final boolean i0(od2 od2Var, boolean z) {
        return false;
    }

    @Override // in9
    public final void i1() {
        hq9 hq9Var = ((xn9) this.b).W;
        if (hq9Var != null) {
            mq9 mq9Var = hq9Var.a;
            bp9 bp9Var = mq9Var.U3;
            if (bp9Var != null) {
                bp9Var.g();
            }
            mq9Var.s3.onContentChanged();
        }
    }

    @Override // hd2
    public final boolean j() {
        return true;
    }

    @Override // uk2
    public final void j0() {
        ds9 ds9Var = (ds9) this.b;
        ds9Var.m0(ds9Var.g0);
    }

    @Override // hd2
    public final dhe k2() {
        return null;
    }

    @Override // an0
    public final int l() {
        an0 l1 = l1();
        if (l1 != null) {
            return l1.l();
        }
        return aje.u0(aje.A8, ((ProfileActivity) this.b).D0);
    }

    @Override // an0
    public final int l0() {
        mta mtaVar;
        mta mtaVar2;
        an0 l1 = l1();
        if (l1 == null) {
            return 0;
        }
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        mtaVar = ((e) profileActivity).simpleActionBar;
        if (mtaVar == null) {
            return 0;
        }
        mtaVar2 = ((e) profileActivity).simpleActionBar;
        if (mtaVar2.D0) {
            return l1.l0();
        }
        return 0;
    }

    public final an0 l1() {
        mta mtaVar;
        mta mtaVar2;
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        mtaVar = ((e) profileActivity).simpleActionBar;
        if (mtaVar == null) {
            return null;
        }
        mtaVar2 = ((e) profileActivity).simpleActionBar;
        return mtaVar2.getMenuGlassColorProvider();
    }

    @Override // uk2
    public final void m(float f, float f2) {
        ds9 ds9Var = (ds9) this.b;
        cs9 j0 = ds9Var.j0(f, f2);
        cs9 cs9Var = ds9Var.g0;
        if (j0 != cs9Var) {
            cs9Var = null;
        }
        ds9Var.m0(cs9Var);
    }

    @Override // hd2
    public final boolean m1(od2 od2Var, nsc nscVar, boolean z) {
        ooe ooeVar = (ooe) this.b;
        if (ooeVar.O.getDelegate() != null) {
            return ooeVar.O.getDelegate().m1(ooeVar.O, nscVar, z);
        }
        return false;
    }

    @Override // hma
    public final boolean n0() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                if (nm.H3()) {
                    ((kz9) obj).M.k(0L, 33, null, null, null, null);
                    break;
                }
                break;
            default:
                n41 k = ((c3b) obj).i().k(false);
                k.u = true;
                k.j();
                break;
        }
        return true;
    }

    @Override // hd2
    public final boolean n1() {
        return false;
    }

    @Override // z6a
    public final void o(boolean z, float f) {
        vje vjeVar = (vje) this.b;
        vjeVar.L.M0(Math.round(((vjeVar.d - r0) * f) + vjeVar.c));
    }

    @Override // uk2
    public final void o0() {
        ds9 ds9Var = (ds9) this.b;
        ds9Var.m0(null);
        ds9Var.g0 = null;
    }

    @Override // hd2
    public final /* synthetic */ boolean o1(xa7 xa7Var) {
        return mq1.a(xa7Var);
    }

    @Override // acf
    public final void onError(ccf ccfVar, Exception exc) {
        byte b = this.a;
    }

    @Override // acf
    public final void onRenderedFirstFrame() {
        byte b = this.a;
    }

    @Override // acf
    public final void onSeekFinished(al alVar) {
        byte b = this.a;
    }

    @Override // acf
    public final void onSeekStarted(al alVar) {
        byte b = this.a;
    }

    @Override // acf
    public final void onStateChanged(boolean z, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                av8 av8Var = (av8) obj;
                zu8 zu8Var = av8Var.P;
                nm.r(zu8Var);
                ccf ccfVar = av8Var.H;
                if (ccfVar != null && ccfVar.c0()) {
                    nm.h3(zu8Var);
                    break;
                }
                break;
            default:
                fe9 fe9Var = (fe9) obj;
                if (z && fe9Var.n.S() >= 0) {
                    fe9Var.x = true;
                }
                xn8 xn8Var = fe9Var.f;
                qy8 qy8Var = fe9Var.y;
                xn8Var.a(z, true);
                nm.r(qy8Var);
                if (z) {
                    nm.i3(qy8Var, 16L);
                    break;
                }
                break;
        }
    }

    @Override // acf
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        byte b = this.a;
        return false;
    }

    @Override // acf
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.a) {
            case 2:
                ((av8) this.b).h();
                break;
        }
    }

    @Override // acf
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        byte b = this.a;
    }

    @Override // j83
    public final long p0(long j, long j2) {
        return 0L;
    }

    @Override // hd2
    public final boolean p1(od2 od2Var, int i) {
        return false;
    }

    @Override // vpa
    public final a8 q0(String str) {
        a8 g = ((g16) this.b).g();
        g.setText(str);
        return g;
    }

    @Override // c08
    public final g0g q1(View view, g0g g0gVar) {
        dx5 J0 = nm.J0(g0gVar, false);
        q2a q2aVar = (q2a) this.b;
        q2aVar.w.setPadding(J0.a, J0.b, J0.c, J0.d);
        q2aVar.s.requestLayout();
        return g0g.b;
    }

    @Override // x79
    public final void r0(y79 y79Var) {
        i89 i89Var = (i89) this.b;
        FrameLayout frameLayout = i89Var.f;
        if (frameLayout != null) {
            frameLayout.removeView(y79Var);
        }
        if (i89Var.J == y79Var) {
            i89Var.J = null;
        }
        w89 w89Var = i89Var.d;
        if (w89Var != null) {
            w89Var.setScanHidden(false);
        }
    }

    @Override // in9
    public final void s() {
        xn9 xn9Var = (xn9) this.b;
        hq9 hq9Var = xn9Var.W;
        if (hq9Var != null) {
            hq9Var.a.c4(xn9Var.a);
        }
    }

    @Override // gt6
    public final void setParameters(Bundle bundle) {
        ((MediaCodec) this.b).setParameters(bundle);
    }

    @Override // in9
    public final che u0() {
        hq9 hq9Var = ((xn9) this.b).W;
        if (hq9Var == null) {
            return null;
        }
        return hq9Var.a.getTextSelectionHelper();
    }

    @Override // an0
    public final float u1() {
        an0 l1 = l1();
        if (l1 != null) {
            return l1.u1();
        }
        return 0.0f;
    }

    @Override // hd2
    public final boolean v0(od2 od2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // an0
    public final int v1() {
        an0 l1 = l1();
        if (l1 != null) {
            return l1.v1();
        }
        return 0;
    }

    @Override // hd2
    public final String w(long j) {
        return null;
    }

    public final void w1() {
        yv1 yv1Var;
        tub tubVar;
        sh8 sh8Var = (sh8) ((m82) this.b).e;
        if (!sh8Var.M || (yv1Var = sh8Var.Y) == null || (tubVar = yv1Var.e) == null || pe2.N(tubVar) || !tubVar.slowmode_enabled || sh8Var.a0 == 2) {
            return;
        }
        qk.r0(sh8Var, ki6.M0(2131744837, null), ki6.M0(2131744830, null), null);
        if (sh8Var.a0 == 1) {
            sh8Var.a0 = (byte) 2;
        }
    }

    @Override // j83
    public final long x(long j, long j2) {
        return 0L;
    }

    @Override // hd2
    public final boolean x0(od2 od2Var) {
        return false;
    }

    @Override // hd2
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

    @Override // in9
    public final void z0(CharSequence charSequence) {
        hq9 hq9Var = ((xn9) this.b).W;
        if (hq9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        hq9Var.a.D4(charSequence.toString());
    }

    @Override // hd2
    public final void z1(od2 od2Var, j2d j2dVar, String str, boolean z) {
        e21.u(od2Var.getContext(), str);
    }

    @Override // acf
    public final void onRenderedFirstFrame(al alVar) {
        byte b = this.a;
    }

    @Override // a68
    public final float get() {
        return ((mbb) this.b).J;
    }

    private final void C1() {
    }

    private final void F1() {
    }

    private final void n2() {
    }

    private final void p2() {
    }

    @Override // gt6
    public final void B0() {
    }

    @Override // hd2
    public final void I1() {
    }

    @Override // hd2
    public final void b1() {
    }

    @Override // hd2
    public final void d2() {
    }

    @Override // gt6
    public final void flush() {
    }

    @Override // hd2
    public final void i2() {
    }

    @Override // hd2
    public final void n() {
    }

    @Override // gt6
    public final void shutdown() {
    }

    @Override // gt6
    public final void start() {
    }

    @Override // hd2
    public final void t() {
    }

    @Override // hd2
    public final void t0() {
    }

    @Override // z6a
    public final void y() {
    }

    public ph8() {
        this.a = (byte) 1;
        this.b = new Paint(2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ph8(qef qefVar, oef oefVar) {
        this(qefVar, oefVar, x33.b);
        this.a = (byte) 29;
        qefVar.getClass();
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

    @Override // hd2
    public final void A(od2 od2Var) {
    }

    @Override // hd2
    public final void D1(od2 od2Var) {
    }

    @Override // hd2
    public final void F(od2 od2Var) {
    }

    @Override // hd2
    public final void H0(od2 od2Var) {
    }

    @Override // hd2
    public final void O(od2 od2Var) {
    }

    @Override // hd2
    public final void O1(od2 od2Var) {
    }

    @Override // hd2
    public final void P1(od2 od2Var) {
    }

    @Override // hd2
    public final void Q(od2 od2Var) {
    }

    @Override // hd2
    public final void S0(od2 od2Var) {
    }

    @Override // hd2
    public final void T(xa7 xa7Var) {
    }

    @Override // hd2
    public final void V1(od2 od2Var) {
    }

    @Override // hd2
    public final void X(int i) {
    }

    @Override // hd2
    public final void Y0(od2 od2Var) {
    }

    @Override // hd2
    public final void c1(od2 od2Var) {
    }

    @Override // hd2
    public final void d0(xa7 xa7Var) {
    }

    @Override // hd2
    public final void e0(String str) {
    }

    @Override // hd2
    public final void e1(od2 od2Var) {
    }

    @Override // hd2
    public final void e2(od2 od2Var) {
    }

    @Override // hd2
    public final void f1(od2 od2Var) {
    }

    @Override // hd2
    public final void h0(od2 od2Var) {
    }

    @Override // hd2
    public final void k1(od2 od2Var) {
    }

    @Override // hd2
    public final void l2(od2 od2Var) {
    }

    @Override // hd2
    public final void p(od2 od2Var) {
    }

    @Override // hd2
    public final void t1(ta7 ta7Var) {
    }

    public /* synthetic */ ph8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ph8(cu4 cu4Var) {
        this(cu4Var.f(), cu4Var.c(), cu4Var.d());
        this.a = (byte) 29;
        cu4Var.getClass();
    }

    private final void j2(ccf ccfVar, Exception exc) {
    }

    private final void m2(ccf ccfVar, Exception exc) {
    }

    @Override // hd2
    public final void G0(od2 od2Var, boolean z) {
    }

    @Override // hd2
    public final void G1(od2 od2Var, es0 es0Var) {
    }

    @Override // hd2
    public final void P0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // hd2
    public final void R1(String str, String str2) {
    }

    @Override // hd2
    public final void U1(od2 od2Var, dc8 dc8Var) {
    }

    @Override // hd2
    public final void Y1(od2 od2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // hd2
    public final void f0(od2 od2Var, int i) {
    }

    @Override // hd2
    public final void k0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // j83
    public final long q(long j, long j2) {
        return j2;
    }

    @Override // hd2
    public final void s1(od2 od2Var, boolean z) {
    }

    @Override // hd2
    public final void u(od2 od2Var, efc efcVar) {
    }

    @Override // hd2
    public final void w0(od2 od2Var, long j) {
    }

    @Override // hd2
    public final void x1(od2 od2Var, int i) {
    }

    @Override // hd2
    public final void E(od2 od2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // hd2
    public final void K(od2 od2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // hd2
    public final void N1(od2 od2Var, TLObject tLObject, boolean z) {
    }

    @Override // hd2
    public final void T0(od2 od2Var, float f, float f2) {
    }

    @Override // hd2
    public final void b2(od2 od2Var, float f, float f2) {
    }

    @Override // hd2
    public final void f2(od2 od2Var, boolean z, boolean z2) {
    }

    @Override // hd2
    public final void j1(od2 od2Var, float f, float f2) {
    }

    @Override // uk2
    public final void k(View view, float f, float f2) {
    }

    @Override // hd2
    public final void m0(od2 od2Var, int i, int i2) {
    }

    @Override // uk2
    public final void r1(View view, float f, float f2) {
    }

    @Override // uk2
    public final void v(View view, float f, float f2) {
    }

    @Override // hd2
    public final void y1(od2 od2Var, boolean z, boolean z2) {
    }

    @Override // hd2
    public final void z(od2 od2Var, float f, float f2) {
    }

    private final void w2(int i, int i2, float f, int i3) {
    }

    private final void x2(int i, int i2, float f, int i3) {
    }

    @Override // hd2
    public final void V0(od2 od2Var, qzc qzcVar, TLRPC.Document document, String str) {
    }

    @Override // hd2
    public final void W1(od2 od2Var, qzc qzcVar, float f, float f2) {
    }

    @Override // hd2
    public final void r(od2 od2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // hd2
    public final void s0(od2 od2Var, float f, float f2, boolean z) {
    }

    @Override // hd2
    public final void H(od2 od2Var, int i, float f, float f2, boolean z) {
    }

    @Override // hd2
    public final void d1(od2 od2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // hd2
    public final void g1(od2 od2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // hd2
    public final void c0(od2 od2Var, tub tubVar, int i, float f, float f2, boolean z) {
    }

    @Override // hd2
    public final void B1(xa7 xa7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
