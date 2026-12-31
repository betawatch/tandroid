// default package

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Rect;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.telegram.messenger.Intro;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class bt3 implements Runnable {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ bt3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x0175, code lost:
    
        if (r9 > 0) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0268, code lost:
    
        if (r4.f.equals(r4.b.eglGetCurrentSurface(12377)) == false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0153, code lost:
    
        if (r9 < 0) goto L76;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int height;
        Object obj;
        float f = 0.0f;
        int i2 = 0;
        switch (this.a) {
            case 0:
                mo moVar = (mo) this.b;
                moVar.a(true);
                moVar.invalidateSelf();
                return;
            case 1:
                vt3 vt3Var = (vt3) this.b;
                vt3Var.x = null;
                vt3Var.drawableStateChanged();
                return;
            case 2:
                jw3 jw3Var = (jw3) this.b;
                bt3 bt3Var = jw3Var.S;
                dw3 dw3Var = jw3Var.a;
                if (jw3Var.H || dw3Var == null || !jw3Var.Q || jw3Var.w || pm.D || pm.E || !pm.S1()) {
                    return;
                }
                dw3Var.requestFocus();
                iw3 iw3Var = jw3Var.T;
                if (iw3Var != null) {
                    ((s12) ((jt2) iw3Var).b).v(dw3Var);
                } else {
                    pm.J3(dw3Var);
                }
                pm.r(bt3Var);
                pm.i3(bt3Var, 100L);
                return;
            case 3:
                gk4 gk4Var = (gk4) ((k8) this.b).d;
                if (!gk4Var.b || ((ArrayList) gk4Var.d).isEmpty() || ((AnimatorSet) gk4Var.e).isRunning()) {
                    return;
                }
                try {
                    ((AnimatorSet) gk4Var.e).start();
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 4:
                w34 w34Var = (w34) this.b;
                if (w34Var.F0.s == null) {
                    w34Var.b2 = false;
                    w34Var.Y();
                    return;
                }
                return;
            case 5:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
                if (externalActionActivity.x == this) {
                    if (pm.r2(true)) {
                        if (n21.a) {
                            qe4.b("lock app");
                        }
                        externalActionActivity.i();
                    } else if (n21.a) {
                        qe4.b("didn't pass lock check");
                    }
                    externalActionActivity.x = null;
                    return;
                }
                return;
            case 6:
                qi4 qi4Var = (qi4) this.b;
                if (qi4Var.T) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f2 = (elapsedRealtime / 320.0f) + qi4Var.u0;
                    qi4Var.u0 = f2;
                    qi4Var.setAnimationIdicatorProgress(qi4Var.n0.getInterpolation(f2));
                    float f3 = qi4Var.u0;
                    if (f3 > 1.0f) {
                        qi4Var.u0 = 1.0f;
                        f3 = 1.0f;
                    }
                    if (f3 < 1.0f) {
                        pm.h3(qi4Var.A0);
                        return;
                    }
                    qi4Var.T = false;
                    qi4Var.setEnabled(true);
                    li4 li4Var = qi4Var.N;
                    if (li4Var != null) {
                        li4Var.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                hj4 hj4Var = (hj4) this.b;
                if (hj4Var.Q) {
                    hj4Var.f.clear();
                    hj4Var.n.clear();
                    hj4Var.r.clear();
                    qb9 qb9Var = hj4Var.d;
                    if (qb9Var != null) {
                        qb9Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 8:
                jk4 jk4Var = (jk4) this.b;
                Context n = jk4Var.n();
                if (n == null) {
                    Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
                    return;
                }
                jk4Var.G0.d(1);
                el0 el0Var = jk4Var.G0;
                String string = n.getString(R.string.fingerprint_dialog_touch_sensor);
                hn7 hn7Var = el0Var.y;
                if (hn7Var == null) {
                    hn7Var = new hn7();
                    el0Var.y = hn7Var;
                }
                el0.f(hn7Var, string);
                return;
            case 9:
                qo4 qo4Var = (qo4) this.b;
                qo4Var.k();
                qo4Var.j();
                qo4Var.f.setAlpha(1.0f);
                return;
            case 10:
                mr4 mr4Var = (mr4) this.b;
                if (mr4Var.c0 != null) {
                    mr4Var.j();
                    return;
                }
                return;
            case 11:
                ((os4) this.b).A(true);
                return;
            case 12:
                yt4 yt4Var = (yt4) this.b;
                if (yt4Var.J.get()) {
                    yt4Var.invalidate();
                    yt4Var.L.postDelayed(this, 300L);
                    return;
                }
                return;
            case 13:
                v85 v85Var = (v85) this.b;
                if (v85Var.d && v85Var.e && v85Var.k != null) {
                    if (SystemClock.elapsedRealtime() - v85Var.l >= 30000) {
                        v85Var.f("heartbeat timed out");
                        return;
                    }
                    v85Var.d("sending ping; last pong " + (SystemClock.elapsedRealtime() - v85Var.l) + " ms ago");
                    v85Var.g("{\"operation\":\"ping\",\"id\":\"heartbeat\"}");
                    pm.i3(this, 15000L);
                    return;
                }
                return;
            case 14:
                rd5 rd5Var = (rd5) ((ce3) this.b).c;
                rd5Var.v1.setAnimation(rd5Var.C2);
                rd5Var.E2 = false;
                return;
            case 15:
                rd5 rd5Var2 = (rd5) this.b;
                kpa kpaVar = rd5Var2.M1;
                bd5 bd5Var = rd5Var2.N1;
                if (bd5Var == null || rd5Var2.L) {
                    return;
                }
                ed2 ed2Var = rd5Var2.S2;
                int i3 = ed2Var != null ? ed2Var.b.schedule_date : rd5Var2.b4;
                if (i3 != 0) {
                    int currentTime = i3 - ConnectionsManager.getInstance(rd5Var2.m1.a).getCurrentTime();
                    if (currentTime >= 86400) {
                        bd5Var.l(rf6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]), false);
                    } else {
                        bd5Var.l(pm.k0(Math.abs(currentTime)), false);
                        if (currentTime < 0 && kpaVar.getTag() == null) {
                            kpaVar.setTag(1);
                            kpaVar.l(rf6.M0(2131742849, null), false);
                        }
                    }
                    rd5Var2.O1.l(rf6.W(3, i3, true), false);
                    pm.i3(rd5Var2.n4, 1000L);
                    return;
                }
                return;
            case 16:
                ue5 ue5Var = (ue5) this.b;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance == null || !sharedInstance.isMicMute()) {
                    return;
                }
                xyb xybVar = (xyb) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
                if (xybVar == null || xybVar.can_self_unmute || !xybVar.muted || gd2.w(14, sharedInstance.getChat())) {
                    pm.i3(ue5Var.f, 90L);
                    try {
                        ue5Var.performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                    ue5Var.c = true;
                    return;
                }
                return;
            case 17:
                cf5 cf5Var = (cf5) this.b;
                if (cf5Var.w) {
                    cf5Var.i(false);
                    pm.i3(this, 250L);
                    return;
                }
                return;
            case 18:
                dc5 dc5Var = (dc5) this.b;
                if (!dc5Var.b || dc5Var.U0.s2 != null) {
                    pm.i3(dc5Var.l0, 3000L);
                    return;
                } else {
                    dc5Var.k0 = false;
                    dc5Var.setUiVisible(false);
                    return;
                }
            case 19:
                pv5 pv5Var = (pv5) this.b;
                try {
                    int v0 = ave.v0(null, ave.X5, false);
                    ov5 ov5Var = pv5Var.M;
                    if (ov5Var == null || pv5Var.fragmentView == null || pv5Var.S == v0) {
                        return;
                    }
                    pv5Var.S = v0;
                    ov5Var.postRunnable(new w03((Object) ov5Var, v0, (byte) 17));
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 20:
                if (((ov5) this.b).h) {
                    long currentTimeMillis = System.currentTimeMillis();
                    ov5 ov5Var2 = (ov5) this.b;
                    if (ov5Var2.e.equals(ov5Var2.b.eglGetCurrentContext())) {
                        ov5 ov5Var3 = (ov5) this.b;
                        break;
                    }
                    ov5 ov5Var4 = (ov5) this.b;
                    EGL10 egl10 = ov5Var4.b;
                    EGLDisplay eGLDisplay = ov5Var4.c;
                    EGLSurface eGLSurface = ov5Var4.f;
                    if (!egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, ov5Var4.e)) {
                        if (n21.a) {
                            c50.x(((ov5) this.b).b, new StringBuilder("eglMakeCurrent failed "));
                            return;
                        }
                        return;
                    }
                    int min = (int) Math.min(currentTimeMillis - ((ov5) this.b).s, 16L);
                    Intro.setPage(((ov5) this.b).y.L);
                    Intro.setDate((currentTimeMillis - r5.N) / 1000.0f);
                    Intro.onDrawFrame(min);
                    ov5 ov5Var5 = (ov5) this.b;
                    ov5Var5.b.eglSwapBuffers(ov5Var5.c, ov5Var5.f);
                    ov5 ov5Var6 = (ov5) this.b;
                    ov5Var6.s = currentTimeMillis;
                    if (ov5Var6.r == 0.0f) {
                        float[] supportedRefreshRates = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getSupportedRefreshRates();
                        int length = supportedRefreshRates.length;
                        while (i2 < length) {
                            float f4 = supportedRefreshRates[i2];
                            if (f4 > f) {
                                f = f4;
                            }
                            i2++;
                        }
                        ((ov5) this.b).r = f;
                    }
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    ov5 ov5Var7 = (ov5) this.b;
                    ov5Var7.postRunnable(ov5Var7.x, Math.max(((long) (1000.0f / ov5Var7.r)) - currentTimeMillis2, 0L));
                    return;
                }
                return;
            case 21:
                pw5 pw5Var = (pw5) this.b;
                qw5 qw5Var = pw5Var.H;
                gw5 gw5Var = qw5Var.O1;
                if (gw5Var != null && gw5Var.getAdapter() != null) {
                    qw5Var.O1.getClass();
                    int U = RecyclerView.U(pw5Var);
                    if (U >= 0) {
                        qw5Var.M1.t(qw5Var.O1.W(pw5Var), U);
                    }
                }
                pm.h3(this);
                return;
            case 22:
                cy5 cy5Var = (cy5) this.b;
                zx5 zx5Var = cy5Var.y;
                if (cy5Var.c != null) {
                    long currentTimeMillis3 = System.currentTimeMillis();
                    long j = cy5Var.V;
                    long j2 = j != Long.MIN_VALUE ? currentTimeMillis3 - j : 0L;
                    cc9 layoutManager = cy5Var.L.getLayoutManager();
                    Rect rect = cy5Var.U;
                    if (rect == null) {
                        rect = new Rect();
                        cy5Var.U = rect;
                    }
                    layoutManager.c(cy5Var.c.a, rect);
                    if (layoutManager.d()) {
                        int i4 = (int) (cy5Var.s + cy5Var.n);
                        i = (i4 - cy5Var.U.left) - cy5Var.L.getPaddingLeft();
                        float f5 = cy5Var.n;
                        if (f5 < 0.0f) {
                        }
                        if (f5 > 0.0f) {
                            i = ((cy5Var.c.a.getWidth() + i4) + cy5Var.U.right) - (cy5Var.L.getWidth() - cy5Var.L.getPaddingRight());
                            break;
                        }
                    }
                    i = 0;
                    if (layoutManager.e()) {
                        int i5 = (int) (cy5Var.w + cy5Var.r);
                        int paddingTop = (i5 - cy5Var.U.top) - cy5Var.L.getPaddingTop();
                        float f6 = cy5Var.r;
                        if (f6 < 0.0f && paddingTop < 0) {
                            i2 = paddingTop;
                        } else if (f6 > 0.0f && (height = ((cy5Var.c.a.getHeight() + i5) + cy5Var.U.bottom) - (cy5Var.L.getHeight() - cy5Var.L.getPaddingBottom())) > 0) {
                            i2 = height;
                        }
                    }
                    if (i != 0) {
                        int width = cy5Var.c.a.getWidth();
                        cy5Var.L.getWidth();
                        i = zx5Var.j(width, i, j2);
                    }
                    if (i2 != 0) {
                        int height2 = cy5Var.c.a.getHeight();
                        cy5Var.L.getHeight();
                        i2 = zx5Var.j(height2, i2, j2);
                    }
                    if (i == 0 && i2 == 0) {
                        cy5Var.V = Long.MIN_VALUE;
                        return;
                    }
                    if (cy5Var.V == Long.MIN_VALUE) {
                        cy5Var.V = currentTimeMillis3;
                    }
                    cy5Var.L.scrollBy(i, i2);
                    rc9 rc9Var = cy5Var.c;
                    if (rc9Var != null) {
                        cy5Var.p(rc9Var);
                    }
                    cy5Var.L.removeCallbacks(cy5Var.M);
                    RecyclerView recyclerView = cy5Var.L;
                    WeakHashMap weakHashMap = fqf.a;
                    recyclerView.postOnAnimation(this);
                    return;
                }
                return;
            case 23:
                p54 p54Var = ((oh8) this.b).w0;
                if (p54Var instanceof rse) {
                    ((rse) p54Var).getEditText();
                    return;
                }
                return;
            case 24:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                if (launchActivity.c1 == this) {
                    if (pm.r2(true)) {
                        if (n21.a) {
                            qe4.b("lock app");
                        }
                        launchActivity.L0(true, false, -1, -1, null);
                        try {
                            vu7.o(zhf.w0).b0();
                        } catch (Exception e2) {
                            qe4.g(e2, true);
                        }
                    } else if (n21.a) {
                        qe4.b("didn't pass lock check");
                    }
                    launchActivity.c1 = null;
                    return;
                }
                return;
            case 25:
                e66 e66Var = (e66) this.b;
                e66Var.f.animate().setDuration(120L).alpha(0.0f);
                RadialProgressView radialProgressView = e66Var.h;
                radialProgressView.animate().setListener(null).start();
                if (radialProgressView.getVisibility() != 0) {
                    radialProgressView.setVisibility(0);
                    radialProgressView.setAlpha(0.0f);
                }
                radialProgressView.animate().setDuration(120L).alpha(1.0f).start();
                return;
            case 26:
                synchronized (((hn7) this.b).a) {
                    obj = ((hn7) this.b).f;
                    ((hn7) this.b).f = hn7.k;
                }
                ((hn7) this.b).i(obj);
                return;
            case 27:
                ((ae6) this.b).e();
                return;
            case 28:
                hk6 hk6Var = (hk6) this.b;
                if (hk6Var.h == this) {
                    hk6Var.n();
                    pm.i3(hk6Var.h, 1000L);
                    return;
                }
                return;
            default:
                zn6 zn6Var = (zn6) this.b;
                if (zn6Var.b != null) {
                    while (i2 < zn6Var.b.getChildCount()) {
                        View childAt = zn6Var.b.getChildAt(i2);
                        if (childAt instanceof yn6) {
                            yn6 yn6Var = (yn6) childAt;
                            if (yn6Var.M) {
                                yn6Var.b(yn6Var.n, yn6Var.r);
                            }
                        }
                        i2++;
                    }
                    pm.i3(this, 500L);
                    return;
                }
                return;
        }
    }
}
