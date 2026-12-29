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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ru3 implements Runnable {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ ru3(Object obj, byte b) {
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
                lv3 lv3Var = (lv3) this.b;
                lv3Var.x = null;
                lv3Var.drawableStateChanged();
                return;
            case 2:
                ay3 ay3Var = (ay3) this.b;
                ru3 ru3Var = ay3Var.S;
                ux3 ux3Var = ay3Var.a;
                if (ay3Var.H || ux3Var == null || !ay3Var.Q || ay3Var.w || nm.D || nm.E || !nm.S1()) {
                    return;
                }
                ux3Var.requestFocus();
                zx3 zx3Var = ay3Var.T;
                if (zx3Var != null) {
                    ((w22) ((kq6) zx3Var).b).v(ux3Var);
                } else {
                    nm.J3(ux3Var);
                }
                nm.r(ru3Var);
                nm.i3(ru3Var, 100L);
                return;
            case 3:
                tm4 tm4Var = (tm4) ((i8) this.b).d;
                if (!tm4Var.b || ((ArrayList) tm4Var.d).isEmpty() || ((AnimatorSet) tm4Var.e).isRunning()) {
                    return;
                }
                try {
                    ((AnimatorSet) tm4Var.e).start();
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 4:
                u54 u54Var = (u54) this.b;
                if (u54Var.F0.s == null) {
                    u54Var.b2 = false;
                    u54Var.Z();
                    return;
                }
                return;
            case 5:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
                if (externalActionActivity.x == this) {
                    if (nm.r2(true)) {
                        if (z21.a) {
                            ug4.b("lock app");
                        }
                        externalActionActivity.i();
                    } else if (z21.a) {
                        ug4.b("didn't pass lock check");
                    }
                    externalActionActivity.x = null;
                    return;
                }
                return;
            case 6:
                cl4 cl4Var = (cl4) this.b;
                if (cl4Var.T) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f2 = (elapsedRealtime / 320.0f) + cl4Var.u0;
                    cl4Var.u0 = f2;
                    cl4Var.setAnimationIdicatorProgress(cl4Var.n0.getInterpolation(f2));
                    float f3 = cl4Var.u0;
                    if (f3 > 1.0f) {
                        cl4Var.u0 = 1.0f;
                        f3 = 1.0f;
                    }
                    if (f3 < 1.0f) {
                        nm.h3(cl4Var.A0);
                        return;
                    }
                    cl4Var.T = false;
                    cl4Var.setEnabled(true);
                    wk4 wk4Var = cl4Var.N;
                    if (wk4Var != null) {
                        wk4Var.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                vl4 vl4Var = (vl4) this.b;
                if (vl4Var.Q) {
                    vl4Var.f.clear();
                    vl4Var.n.clear();
                    vl4Var.r.clear();
                    bh9 bh9Var = vl4Var.d;
                    if (bh9Var != null) {
                        bh9Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 8:
                wm4 wm4Var = (wm4) this.b;
                Context n = wm4Var.n();
                if (n == null) {
                    Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
                    return;
                }
                wm4Var.G0.d(1);
                kl0 kl0Var = wm4Var.G0;
                String string = n.getString(R.string.fingerprint_dialog_touch_sensor);
                mr7 mr7Var = kl0Var.y;
                if (mr7Var == null) {
                    mr7Var = new mr7();
                    kl0Var.y = mr7Var;
                }
                kl0.f(mr7Var, string);
                return;
            case 9:
                cr4 cr4Var = (cr4) this.b;
                cr4Var.k();
                cr4Var.j();
                cr4Var.f.setAlpha(1.0f);
                return;
            case 10:
                au4 au4Var = (au4) this.b;
                if (au4Var.c0 != null) {
                    au4Var.j();
                    return;
                }
                return;
            case 11:
                ((cv4) this.b).A(true);
                return;
            case 12:
                ow4 ow4Var = (ow4) this.b;
                if (ow4Var.J.get()) {
                    ow4Var.invalidate();
                    ow4Var.L.postDelayed(this, 300L);
                    return;
                }
                return;
            case 13:
                pb5 pb5Var = (pb5) this.b;
                if (pb5Var.d && pb5Var.e && pb5Var.k != null) {
                    if (SystemClock.elapsedRealtime() - pb5Var.l >= 30000) {
                        pb5Var.f("heartbeat timed out");
                        return;
                    }
                    pb5Var.d("sending ping; last pong " + (SystemClock.elapsedRealtime() - pb5Var.l) + " ms ago");
                    pb5Var.g("{\"operation\":\"ping\",\"id\":\"heartbeat\"}");
                    nm.i3(this, 15000L);
                    return;
                }
                return;
            case 14:
                og5 og5Var = ((ve5) this.b).b;
                og5Var.v1.setAnimation(og5Var.C2);
                og5Var.E2 = false;
                return;
            case 15:
                og5 og5Var2 = (og5) this.b;
                bwa bwaVar = og5Var2.M1;
                yf5 yf5Var = og5Var2.N1;
                if (yf5Var == null || og5Var2.L) {
                    return;
                }
                oe2 oe2Var = og5Var2.S2;
                int i3 = oe2Var != null ? oe2Var.b.schedule_date : og5Var2.b4;
                if (i3 != 0) {
                    int currentTime = i3 - ConnectionsManager.getInstance(og5Var2.m1.a).getCurrentTime();
                    if (currentTime >= 86400) {
                        yf5Var.l(fj6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]), false);
                    } else {
                        yf5Var.l(nm.k0(Math.abs(currentTime)), false);
                        if (currentTime < 0 && bwaVar.getTag() == null) {
                            bwaVar.setTag(1);
                            bwaVar.l(fj6.M0(2131742851, null), false);
                        }
                    }
                    og5Var2.O1.l(fj6.W(3, i3, true), false);
                    nm.i3(og5Var2.n4, 1000L);
                    return;
                }
                return;
            case 16:
                rh5 rh5Var = (rh5) this.b;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance == null || !sharedInstance.isMicMute()) {
                    return;
                }
                u3c u3cVar = (u3c) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
                if (u3cVar == null || u3cVar.can_self_unmute || !u3cVar.muted || qe2.w(14, sharedInstance.getChat())) {
                    nm.i3(rh5Var.f, 90L);
                    try {
                        rh5Var.performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                    rh5Var.c = true;
                    return;
                }
                return;
            case 17:
                zh5 zh5Var = (zh5) this.b;
                if (zh5Var.w) {
                    zh5Var.i(false);
                    nm.i3(this, 250L);
                    return;
                }
                return;
            case 18:
                ye5 ye5Var = (ye5) this.b;
                if (!ye5Var.b || ye5Var.U0.s2 != null) {
                    nm.i3(ye5Var.l0, 3000L);
                    return;
                } else {
                    ye5Var.k0 = false;
                    ye5Var.setUiVisible(false);
                    return;
                }
            case 19:
                bz5 bz5Var = (bz5) this.b;
                try {
                    int v0 = yle.v0(null, yle.X5, false);
                    az5 az5Var = bz5Var.M;
                    if (az5Var == null || bz5Var.fragmentView == null || bz5Var.S == v0) {
                        return;
                    }
                    bz5Var.S = v0;
                    az5Var.postRunnable(new l23((Object) az5Var, v0, (byte) 17));
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 20:
                if (((az5) this.b).h) {
                    long currentTimeMillis = System.currentTimeMillis();
                    az5 az5Var2 = (az5) this.b;
                    if (az5Var2.e.equals(az5Var2.b.eglGetCurrentContext())) {
                        az5 az5Var3 = (az5) this.b;
                        break;
                    }
                    az5 az5Var4 = (az5) this.b;
                    EGL10 egl10 = az5Var4.b;
                    EGLDisplay eGLDisplay = az5Var4.c;
                    EGLSurface eGLSurface = az5Var4.f;
                    if (!egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, az5Var4.e)) {
                        if (z21.a) {
                            h50.x(((az5) this.b).b, new StringBuilder("eglMakeCurrent failed "));
                            return;
                        }
                        return;
                    }
                    int min = (int) Math.min(currentTimeMillis - ((az5) this.b).s, 16L);
                    Intro.setPage(((az5) this.b).y.L);
                    Intro.setDate((currentTimeMillis - r5.N) / 1000.0f);
                    Intro.onDrawFrame(min);
                    az5 az5Var5 = (az5) this.b;
                    az5Var5.b.eglSwapBuffers(az5Var5.c, az5Var5.f);
                    az5 az5Var6 = (az5) this.b;
                    az5Var6.s = currentTimeMillis;
                    if (az5Var6.r == 0.0f) {
                        float[] supportedRefreshRates = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getSupportedRefreshRates();
                        int length = supportedRefreshRates.length;
                        while (i2 < length) {
                            float f4 = supportedRefreshRates[i2];
                            if (f4 > f) {
                                f = f4;
                            }
                            i2++;
                        }
                        ((az5) this.b).r = f;
                    }
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    az5 az5Var7 = (az5) this.b;
                    az5Var7.postRunnable(az5Var7.x, Math.max(((long) (1000.0f / az5Var7.r)) - currentTimeMillis2, 0L));
                    return;
                }
                return;
            case 21:
                b06 b06Var = (b06) this.b;
                c06 c06Var = b06Var.H;
                rz5 rz5Var = c06Var.O1;
                if (rz5Var != null && rz5Var.getAdapter() != null) {
                    c06Var.O1.getClass();
                    int U = RecyclerView.U(b06Var);
                    if (U >= 0) {
                        c06Var.M1.t(c06Var.O1.W(b06Var), U);
                    }
                }
                nm.h3(this);
                return;
            case 22:
                n16 n16Var = (n16) this.b;
                k16 k16Var = n16Var.y;
                if (n16Var.c != null) {
                    long currentTimeMillis3 = System.currentTimeMillis();
                    long j = n16Var.V;
                    long j2 = j != Long.MIN_VALUE ? currentTimeMillis3 - j : 0L;
                    nh9 layoutManager = n16Var.L.getLayoutManager();
                    Rect rect = n16Var.U;
                    if (rect == null) {
                        rect = new Rect();
                        n16Var.U = rect;
                    }
                    layoutManager.c(n16Var.c.a, rect);
                    if (layoutManager.d()) {
                        int i4 = (int) (n16Var.s + n16Var.n);
                        i = (i4 - n16Var.U.left) - n16Var.L.getPaddingLeft();
                        float f5 = n16Var.n;
                        if (f5 < 0.0f) {
                        }
                        if (f5 > 0.0f) {
                            i = ((n16Var.c.a.getWidth() + i4) + n16Var.U.right) - (n16Var.L.getWidth() - n16Var.L.getPaddingRight());
                            break;
                        }
                    }
                    i = 0;
                    if (layoutManager.e()) {
                        int i5 = (int) (n16Var.w + n16Var.r);
                        int paddingTop = (i5 - n16Var.U.top) - n16Var.L.getPaddingTop();
                        float f6 = n16Var.r;
                        if (f6 < 0.0f && paddingTop < 0) {
                            i2 = paddingTop;
                        } else if (f6 > 0.0f && (height = ((n16Var.c.a.getHeight() + i5) + n16Var.U.bottom) - (n16Var.L.getHeight() - n16Var.L.getPaddingBottom())) > 0) {
                            i2 = height;
                        }
                    }
                    if (i != 0) {
                        int width = n16Var.c.a.getWidth();
                        n16Var.L.getWidth();
                        i = k16Var.j(width, i, j2);
                    }
                    if (i2 != 0) {
                        int height2 = n16Var.c.a.getHeight();
                        n16Var.L.getHeight();
                        i2 = k16Var.j(height2, i2, j2);
                    }
                    if (i == 0 && i2 == 0) {
                        n16Var.V = Long.MIN_VALUE;
                        return;
                    }
                    if (n16Var.V == Long.MIN_VALUE) {
                        n16Var.V = currentTimeMillis3;
                    }
                    n16Var.L.scrollBy(i, i2);
                    ci9 ci9Var = n16Var.c;
                    if (ci9Var != null) {
                        n16Var.p(ci9Var);
                    }
                    n16Var.L.removeCallbacks(n16Var.M);
                    RecyclerView recyclerView = n16Var.L;
                    WeakHashMap weakHashMap = cif.a;
                    recyclerView.postOnAnimation(this);
                    return;
                }
                return;
            case 23:
                o74 o74Var = ((jm8) this.b).w0;
                if (o74Var instanceof pje) {
                    ((pje) o74Var).getEditText();
                    return;
                }
                return;
            case 24:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                if (launchActivity.c1 == this) {
                    if (nm.r2(true)) {
                        if (z21.a) {
                            ug4.b("lock app");
                        }
                        launchActivity.L0(true, false, -1, -1, null);
                        try {
                            dz7.n(t9f.w0).Y();
                        } catch (Exception e2) {
                            ug4.g(e2, true);
                        }
                    } else if (z21.a) {
                        ug4.b("didn't pass lock check");
                    }
                    launchActivity.c1 = null;
                    return;
                }
                return;
            case 25:
                p96 p96Var = (p96) this.b;
                p96Var.f.animate().setDuration(120L).alpha(0.0f);
                RadialProgressView radialProgressView = p96Var.h;
                radialProgressView.animate().setListener(null).start();
                if (radialProgressView.getVisibility() != 0) {
                    radialProgressView.setVisibility(0);
                    radialProgressView.setAlpha(0.0f);
                }
                radialProgressView.animate().setDuration(120L).alpha(1.0f).start();
                return;
            case 26:
                synchronized (((mr7) this.b).a) {
                    obj = ((mr7) this.b).f;
                    ((mr7) this.b).f = mr7.k;
                }
                ((mr7) this.b).i(obj);
                return;
            case 27:
                ((oh6) this.b).c();
                return;
            case 28:
                yn6 yn6Var = (yn6) this.b;
                if (yn6Var.h == this) {
                    yn6Var.n();
                    nm.i3(yn6Var.h, 1000L);
                    return;
                }
                return;
            default:
                sr6 sr6Var = (sr6) this.b;
                if (sr6Var.b != null) {
                    while (i2 < sr6Var.b.getChildCount()) {
                        View childAt = sr6Var.b.getChildAt(i2);
                        if (childAt instanceof rr6) {
                            rr6 rr6Var = (rr6) childAt;
                            if (rr6Var.M) {
                                rr6Var.b(rr6Var.n, rr6Var.r);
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
