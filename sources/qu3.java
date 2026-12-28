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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qu3 implements Runnable {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ qu3(Object obj, byte b) {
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
                ko koVar = (ko) this.b;
                koVar.a(true);
                koVar.invalidateSelf();
                return;
            case 1:
                kv3 kv3Var = (kv3) this.b;
                kv3Var.x = null;
                kv3Var.drawableStateChanged();
                return;
            case 2:
                zx3 zx3Var = (zx3) this.b;
                qu3 qu3Var = zx3Var.S;
                tx3 tx3Var = zx3Var.a;
                if (zx3Var.H || tx3Var == null || !zx3Var.Q || zx3Var.w || nm.D || nm.E || !nm.S1()) {
                    return;
                }
                tx3Var.requestFocus();
                yx3 yx3Var = zx3Var.T;
                if (yx3Var != null) {
                    ((v22) ((pp6) yx3Var).b).v(tx3Var);
                } else {
                    nm.J3(tx3Var);
                }
                nm.r(qu3Var);
                nm.i3(qu3Var, 100L);
                return;
            case 3:
                sm4 sm4Var = (sm4) ((i8) this.b).d;
                if (!sm4Var.b || ((ArrayList) sm4Var.d).isEmpty() || ((AnimatorSet) sm4Var.e).isRunning()) {
                    return;
                }
                try {
                    ((AnimatorSet) sm4Var.e).start();
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 4:
                t54 t54Var = (t54) this.b;
                if (t54Var.F0.s == null) {
                    t54Var.b2 = false;
                    t54Var.Y();
                    return;
                }
                return;
            case 5:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
                if (externalActionActivity.x == this) {
                    if (nm.r2(true)) {
                        if (y21.a) {
                            tg4.b("lock app");
                        }
                        externalActionActivity.i();
                    } else if (y21.a) {
                        tg4.b("didn't pass lock check");
                    }
                    externalActionActivity.x = null;
                    return;
                }
                return;
            case 6:
                bl4 bl4Var = (bl4) this.b;
                if (bl4Var.T) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f2 = (elapsedRealtime / 320.0f) + bl4Var.u0;
                    bl4Var.u0 = f2;
                    bl4Var.setAnimationIdicatorProgress(bl4Var.n0.getInterpolation(f2));
                    float f3 = bl4Var.u0;
                    if (f3 > 1.0f) {
                        bl4Var.u0 = 1.0f;
                        f3 = 1.0f;
                    }
                    if (f3 < 1.0f) {
                        nm.h3(bl4Var.A0);
                        return;
                    }
                    bl4Var.T = false;
                    bl4Var.setEnabled(true);
                    vk4 vk4Var = bl4Var.N;
                    if (vk4Var != null) {
                        vk4Var.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                ul4 ul4Var = (ul4) this.b;
                if (ul4Var.Q) {
                    ul4Var.f.clear();
                    ul4Var.n.clear();
                    ul4Var.r.clear();
                    jf9 jf9Var = ul4Var.d;
                    if (jf9Var != null) {
                        jf9Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 8:
                vm4 vm4Var = (vm4) this.b;
                Context n = vm4Var.n();
                if (n == null) {
                    Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
                    return;
                }
                vm4Var.G0.d(1);
                kl0 kl0Var = vm4Var.G0;
                String string = n.getString(R.string.fingerprint_dialog_touch_sensor);
                hq7 hq7Var = kl0Var.y;
                if (hq7Var == null) {
                    hq7Var = new hq7();
                    kl0Var.y = hq7Var;
                }
                kl0.f(hq7Var, string);
                return;
            case 9:
                br4 br4Var = (br4) this.b;
                br4Var.k();
                br4Var.j();
                br4Var.f.setAlpha(1.0f);
                return;
            case 10:
                zt4 zt4Var = (zt4) this.b;
                if (zt4Var.c0 != null) {
                    zt4Var.j();
                    return;
                }
                return;
            case 11:
                ((bv4) this.b).A(true);
                return;
            case 12:
                nw4 nw4Var = (nw4) this.b;
                if (nw4Var.J.get()) {
                    nw4Var.invalidate();
                    nw4Var.L.postDelayed(this, 300L);
                    return;
                }
                return;
            case 13:
                nb5 nb5Var = (nb5) this.b;
                if (nb5Var.d && nb5Var.e && nb5Var.k != null) {
                    if (SystemClock.elapsedRealtime() - nb5Var.l >= 30000) {
                        nb5Var.f("heartbeat timed out");
                        return;
                    }
                    nb5Var.d("sending ping; last pong " + (SystemClock.elapsedRealtime() - nb5Var.l) + " ms ago");
                    nb5Var.g("{\"operation\":\"ping\",\"id\":\"heartbeat\"}");
                    nm.i3(this, 15000L);
                    return;
                }
                return;
            case 14:
                mg5 mg5Var = ((te5) this.b).b;
                mg5Var.v1.setAnimation(mg5Var.C2);
                mg5Var.E2 = false;
                return;
            case 15:
                mg5 mg5Var2 = (mg5) this.b;
                hua huaVar = mg5Var2.M1;
                wf5 wf5Var = mg5Var2.N1;
                if (wf5Var == null || mg5Var2.L) {
                    return;
                }
                ne2 ne2Var = mg5Var2.S2;
                int i3 = ne2Var != null ? ne2Var.b.schedule_date : mg5Var2.b4;
                if (i3 != 0) {
                    int currentTime = i3 - ConnectionsManager.getInstance(mg5Var2.m1.a).getCurrentTime();
                    if (currentTime >= 86400) {
                        wf5Var.l(ki6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]), false);
                    } else {
                        wf5Var.l(nm.k0(Math.abs(currentTime)), false);
                        if (currentTime < 0 && huaVar.getTag() == null) {
                            huaVar.setTag(1);
                            huaVar.l(ki6.M0(2131742886, null), false);
                        }
                    }
                    mg5Var2.O1.l(ki6.W(3, i3, true), false);
                    nm.i3(mg5Var2.n4, 1000L);
                    return;
                }
                return;
            case 16:
                ph5 ph5Var = (ph5) this.b;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance == null || !sharedInstance.isMicMute()) {
                    return;
                }
                d1c d1cVar = (d1c) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
                if (d1cVar == null || d1cVar.can_self_unmute || !d1cVar.muted || pe2.w(14, sharedInstance.getChat())) {
                    nm.i3(ph5Var.f, 90L);
                    try {
                        ph5Var.performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                    ph5Var.c = true;
                    return;
                }
                return;
            case 17:
                xh5 xh5Var = (xh5) this.b;
                if (xh5Var.w) {
                    xh5Var.i(false);
                    nm.i3(this, 250L);
                    return;
                }
                return;
            case 18:
                we5 we5Var = (we5) this.b;
                if (!we5Var.b || we5Var.U0.s2 != null) {
                    nm.i3(we5Var.l0, 3000L);
                    return;
                } else {
                    we5Var.k0 = false;
                    we5Var.setUiVisible(false);
                    return;
                }
            case 19:
                az5 az5Var = (az5) this.b;
                try {
                    int v0 = aje.v0(null, aje.X5, false);
                    zy5 zy5Var = az5Var.M;
                    if (zy5Var == null || az5Var.fragmentView == null || az5Var.S == v0) {
                        return;
                    }
                    az5Var.S = v0;
                    zy5Var.postRunnable(new k23((Object) zy5Var, v0, (byte) 17));
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 20:
                if (((zy5) this.b).h) {
                    long currentTimeMillis = System.currentTimeMillis();
                    zy5 zy5Var2 = (zy5) this.b;
                    if (zy5Var2.e.equals(zy5Var2.b.eglGetCurrentContext())) {
                        zy5 zy5Var3 = (zy5) this.b;
                        break;
                    }
                    zy5 zy5Var4 = (zy5) this.b;
                    EGL10 egl10 = zy5Var4.b;
                    EGLDisplay eGLDisplay = zy5Var4.c;
                    EGLSurface eGLSurface = zy5Var4.f;
                    if (!egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, zy5Var4.e)) {
                        if (y21.a) {
                            h50.x(((zy5) this.b).b, new StringBuilder("eglMakeCurrent failed "));
                            return;
                        }
                        return;
                    }
                    int min = (int) Math.min(currentTimeMillis - ((zy5) this.b).s, 16L);
                    Intro.setPage(((zy5) this.b).y.L);
                    Intro.setDate((currentTimeMillis - r5.N) / 1000.0f);
                    Intro.onDrawFrame(min);
                    zy5 zy5Var5 = (zy5) this.b;
                    zy5Var5.b.eglSwapBuffers(zy5Var5.c, zy5Var5.f);
                    zy5 zy5Var6 = (zy5) this.b;
                    zy5Var6.s = currentTimeMillis;
                    if (zy5Var6.r == 0.0f) {
                        float[] supportedRefreshRates = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getSupportedRefreshRates();
                        int length = supportedRefreshRates.length;
                        while (i2 < length) {
                            float f4 = supportedRefreshRates[i2];
                            if (f4 > f) {
                                f = f4;
                            }
                            i2++;
                        }
                        ((zy5) this.b).r = f;
                    }
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    zy5 zy5Var7 = (zy5) this.b;
                    zy5Var7.postRunnable(zy5Var7.x, Math.max(((long) (1000.0f / zy5Var7.r)) - currentTimeMillis2, 0L));
                    return;
                }
                return;
            case 21:
                a06 a06Var = (a06) this.b;
                b06 b06Var = a06Var.H;
                qz5 qz5Var = b06Var.O1;
                if (qz5Var != null && qz5Var.getAdapter() != null) {
                    b06Var.O1.getClass();
                    int U = RecyclerView.U(a06Var);
                    if (U >= 0) {
                        b06Var.M1.t(b06Var.O1.W(a06Var), U);
                    }
                }
                nm.h3(this);
                return;
            case 22:
                m16 m16Var = (m16) this.b;
                j16 j16Var = m16Var.y;
                if (m16Var.c != null) {
                    long currentTimeMillis3 = System.currentTimeMillis();
                    long j = m16Var.V;
                    long j2 = j != Long.MIN_VALUE ? currentTimeMillis3 - j : 0L;
                    vf9 layoutManager = m16Var.L.getLayoutManager();
                    Rect rect = m16Var.U;
                    if (rect == null) {
                        rect = new Rect();
                        m16Var.U = rect;
                    }
                    layoutManager.c(m16Var.c.a, rect);
                    if (layoutManager.d()) {
                        int i4 = (int) (m16Var.s + m16Var.n);
                        i = (i4 - m16Var.U.left) - m16Var.L.getPaddingLeft();
                        float f5 = m16Var.n;
                        if (f5 < 0.0f) {
                        }
                        if (f5 > 0.0f) {
                            i = ((m16Var.c.a.getWidth() + i4) + m16Var.U.right) - (m16Var.L.getWidth() - m16Var.L.getPaddingRight());
                            break;
                        }
                    }
                    i = 0;
                    if (layoutManager.e()) {
                        int i5 = (int) (m16Var.w + m16Var.r);
                        int paddingTop = (i5 - m16Var.U.top) - m16Var.L.getPaddingTop();
                        float f6 = m16Var.r;
                        if (f6 < 0.0f && paddingTop < 0) {
                            i2 = paddingTop;
                        } else if (f6 > 0.0f && (height = ((m16Var.c.a.getHeight() + i5) + m16Var.U.bottom) - (m16Var.L.getHeight() - m16Var.L.getPaddingBottom())) > 0) {
                            i2 = height;
                        }
                    }
                    if (i != 0) {
                        int width = m16Var.c.a.getWidth();
                        m16Var.L.getWidth();
                        i = j16Var.j(width, i, j2);
                    }
                    if (i2 != 0) {
                        int height2 = m16Var.c.a.getHeight();
                        m16Var.L.getHeight();
                        i2 = j16Var.j(height2, i2, j2);
                    }
                    if (i == 0 && i2 == 0) {
                        m16Var.V = Long.MIN_VALUE;
                        return;
                    }
                    if (m16Var.V == Long.MIN_VALUE) {
                        m16Var.V = currentTimeMillis3;
                    }
                    m16Var.L.scrollBy(i, i2);
                    kg9 kg9Var = m16Var.c;
                    if (kg9Var != null) {
                        m16Var.p(kg9Var);
                    }
                    m16Var.L.removeCallbacks(m16Var.M);
                    RecyclerView recyclerView = m16Var.L;
                    WeakHashMap weakHashMap = fef.a;
                    recyclerView.postOnAnimation(this);
                    return;
                }
                return;
            case 23:
                n74 n74Var = ((rk8) this.b).w0;
                if (n74Var instanceof tge) {
                    ((tge) n74Var).getEditText();
                    return;
                }
                return;
            case 24:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                if (launchActivity.c1 == this) {
                    if (nm.r2(true)) {
                        if (y21.a) {
                            tg4.b("lock app");
                        }
                        launchActivity.L0(true, false, -1, -1, null);
                        try {
                            xx7.n(b6f.w0).Y();
                        } catch (Exception e2) {
                            tg4.g(e2, true);
                        }
                    } else if (y21.a) {
                        tg4.b("didn't pass lock check");
                    }
                    launchActivity.c1 = null;
                    return;
                }
                return;
            case 25:
                l96 l96Var = (l96) this.b;
                l96Var.f.animate().setDuration(120L).alpha(0.0f);
                RadialProgressView radialProgressView = l96Var.h;
                radialProgressView.animate().setListener(null).start();
                if (radialProgressView.getVisibility() != 0) {
                    radialProgressView.setVisibility(0);
                    radialProgressView.setAlpha(0.0f);
                }
                radialProgressView.animate().setDuration(120L).alpha(1.0f).start();
                return;
            case 26:
                synchronized (((hq7) this.b).a) {
                    obj = ((hq7) this.b).f;
                    ((hq7) this.b).f = hq7.k;
                }
                ((hq7) this.b).i(obj);
                return;
            case 27:
                ((kh6) this.b).c();
                return;
            case 28:
                cn6 cn6Var = (cn6) this.b;
                if (cn6Var.h == this) {
                    cn6Var.n();
                    nm.i3(cn6Var.h, 1000L);
                    return;
                }
                return;
            default:
                xq6 xq6Var = (xq6) this.b;
                if (xq6Var.b != null) {
                    while (i2 < xq6Var.b.getChildCount()) {
                        View childAt = xq6Var.b.getChildAt(i2);
                        if (childAt instanceof wq6) {
                            wq6 wq6Var = (wq6) childAt;
                            if (wq6Var.M) {
                                wq6Var.b(wq6Var.n, wq6Var.r);
                            }
                        }
                        i2++;
                    }
                    nm.i3(this, 500L);
                    return;
                }
                return;
        }
    }
}
