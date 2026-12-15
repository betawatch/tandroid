// default package

import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.os.SystemClock;
import android.util.StateSet;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.b;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i49(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x015d  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        FirebaseMessaging firebaseMessaging;
        Task task;
        byte b = this.a;
        boolean z = false;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((qfb) obj).f();
                return;
            case 1:
                int i = ProfileStoriesView.t0;
                bm.Z3((ProfileStoriesView) obj);
                return;
            case 2:
                try {
                    g69 g69Var = ((f69) obj).b;
                    if (g69Var.getParent() instanceof ViewGroup) {
                        ((ViewGroup) g69Var.getParent()).removeView(g69Var);
                    }
                    g69Var.R.run();
                    return;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            case 3:
                n69 n69Var = (n69) obj;
                n69Var.a = true;
                int i2 = dlc.t0;
                int i3 = 0;
                boolean z2 = false;
                while (true) {
                    ArrayList arrayList = goa.v1;
                    if (i3 >= arrayList.size()) {
                        if (z2) {
                            return;
                        }
                        n69Var.a = false;
                        n69Var.a();
                        return;
                    }
                    foa foaVar = (foa) arrayList.get(i3);
                    if (!foaVar.c && SystemClock.elapsedRealtime() - foaVar.e >= 120000) {
                        foaVar.c = true;
                        ConnectionsManager.getInstance(i2).checkProxy(foaVar.a, new k69(foaVar, b2));
                        z2 = true;
                    }
                    i3++;
                }
                break;
            case 4:
                b bVar = (b) obj;
                try {
                    goa.h = SystemClock.elapsedRealtime();
                    im4.f(a.b);
                    synchronized (FirebaseMessaging.class) {
                        firebaseMessaging = FirebaseMessaging.getInstance(im4.c());
                    }
                    if (firebaseMessaging.d.r()) {
                        task = Tasks.forException(new IllegalStateException("API disabled. Please use {@link #register()} instead or enable this API by removing {@code <meta-data android:name=\"firebase_messaging_installation_id_enabled\" android:value=\"true\" />} from your app's manifest."));
                    } else {
                        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                        firebaseMessaging.g.execute(new ri4(firebaseMessaging, taskCompletionSource, (byte) 5));
                        task = taskCompletionSource.getTask();
                    }
                    task.addOnCompleteListener(new id8(bVar, (byte) 15));
                    return;
                } catch (Throwable th) {
                    bg4.g(th, true);
                    return;
                }
            case 5:
                ((tv0) obj).a(Boolean.FALSE);
                return;
            case 6:
                rv7.f(((da9) obj).a).k(rv7.H1, new Object[0]);
                return;
            case 7:
                ((RLottieNative) obj).d();
                return;
            case 8:
                jd9 jd9Var = (jd9) obj;
                jd9Var.y0 = null;
                jd9Var.g();
                id9 id9Var = jd9Var.h0;
                if (id9Var != null) {
                    id9Var.u();
                    return;
                }
                return;
            case 9:
                ((gd9) obj).I.a.setVisibility(4);
                return;
            case 10:
                ((se9) obj).c.h3.O(true);
                return;
            case 11:
                ((re9) obj).a();
                return;
            case 12:
                ve9 ve9Var = (ve9) ((lz0) obj).q;
                ve9Var.R = System.currentTimeMillis();
                ve9Var.S = 0L;
                ve9Var.s0 = true;
                ((ukb) ve9Var.a).a.K0.a(0L, true);
                ve9Var.invalidate();
                return;
            case 13:
                ((py1) obj).a();
                return;
            case 14:
                xe9 xe9Var = (xe9) obj;
                tpc tpcVar = xe9Var.n;
                if (tpcVar != null) {
                    boolean c0 = tpcVar.c0();
                    float S = xe9Var.n.S() / xe9Var.n.U();
                    float f = xe9Var.s;
                    if (S < f) {
                        xe9Var.n.p0((long) (f * r1.U()), false);
                    } else if (S > xe9Var.w || (xe9Var.d0 && !c0 && xe9Var.x && xe9Var.n.S() >= xe9Var.n.U() - 50)) {
                        xe9Var.setPlaying(false);
                        if (z) {
                            bm.g3(xe9Var.y, 16L);
                        }
                        if (xe9Var.d0) {
                            xe9Var.i(true);
                        }
                    }
                    z = c0;
                    if (z) {
                    }
                    if (xe9Var.d0) {
                    }
                }
                xe9Var.invalidate();
                return;
            case 15:
                dg9 dg9Var = (dg9) obj;
                dg9Var.U1 = null;
                dg9Var.T1 = null;
                wv9 wv9Var = dg9Var.C1;
                if (wv9Var != null) {
                    Drawable current = wv9Var.getCurrent();
                    if (current instanceof TransitionDrawable) {
                        ((TransitionDrawable) current).resetTransition();
                    }
                }
                wv9 wv9Var2 = dg9Var.C1;
                if (wv9Var2 == null || !wv9Var2.isStateful()) {
                    return;
                }
                dg9Var.C1.setState(StateSet.NOTHING);
                return;
            case 16:
                ((mj9) ((gd7) obj).b).E.a.s();
                return;
            case 17:
                ((x25) obj).a(new j9b());
                return;
            case 18:
                ((xl9) obj).d.a(Boolean.TRUE);
                return;
            case 19:
                xmc xmcVar = ((xmc[]) obj)[0];
                if (xmcVar != null) {
                    xmcVar.a(Boolean.FALSE);
                    return;
                }
                return;
            case 20:
                bm.H3(((qn9) obj).V1.d);
                return;
            case 21:
                ((xn9) obj).invalidate();
                return;
            case 22:
                x7c x7cVar = (x7c) obj;
                x7cVar.c = null;
                x7cVar.d = null;
                x7cVar.e = null;
                x7cVar.f = null;
                x7cVar.c(null);
                return;
            case 23:
                ((qp9) obj).invalidateSelf();
                return;
            case 24:
                ((xp9) obj).c();
                return;
            case 25:
                us9 us9Var = (us9) obj;
                cu9 cu9Var = us9Var.e;
                if (cu9Var == null || !cu9Var.G()) {
                    us9Var.w.k0();
                    return;
                }
                return;
            case 26:
                View view = ((at9) obj).Y;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 27:
                View view2 = ((bt9) obj).h;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 28:
                sd2 sd2Var = ((cu9) obj).F;
                if (sd2Var != null) {
                    sd2Var.q();
                    return;
                }
                return;
            default:
                bu9 bu9Var = (bu9) obj;
                bu9Var.K = null;
                if (bu9Var.R == null) {
                    if (bu9Var.N != null) {
                        bu9Var.L = true;
                        View view3 = bu9Var.T;
                        if (view3 != null) {
                            try {
                                view3.performHapticFeedback(0);
                            } catch (Exception unused) {
                            }
                        }
                        bu9Var.g(bu9Var.N, true);
                        cd6 cd6Var = bu9Var.J;
                        if (cd6Var != null) {
                            cd6Var.e(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                bu9Var.L = true;
                View view4 = bu9Var.T;
                if (view4 != null) {
                    try {
                        view4.performHapticFeedback(0);
                    } catch (Exception unused2) {
                    }
                }
                bt9 bt9Var = bu9Var.R;
                cu9 cu9Var2 = bu9Var.a;
                yd2 yd2Var = cu9Var2.E;
                sd2 sd2Var2 = cu9Var2.F;
                bt9Var.getClass();
                if (yd2Var == null || sd2Var2 == null) {
                    return;
                }
                sd2Var2.x0(yd2Var, bt9Var.b);
                return;
        }
    }
}
