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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f49(Object obj, byte b) {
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
                ((nfb) obj).f();
                return;
            case 1:
                int i = ProfileStoriesView.t0;
                bm.Z3((ProfileStoriesView) obj);
                return;
            case 2:
                try {
                    d69 d69Var = ((c69) obj).b;
                    if (d69Var.getParent() instanceof ViewGroup) {
                        ((ViewGroup) d69Var.getParent()).removeView(d69Var);
                    }
                    d69Var.R.run();
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 3:
                k69 k69Var = (k69) obj;
                k69Var.a = true;
                int i2 = wkc.t0;
                int i3 = 0;
                boolean z2 = false;
                while (true) {
                    ArrayList arrayList = doa.v1;
                    if (i3 >= arrayList.size()) {
                        if (z2) {
                            return;
                        }
                        k69Var.a = false;
                        k69Var.a();
                        return;
                    }
                    coa coaVar = (coa) arrayList.get(i3);
                    if (!coaVar.c && SystemClock.elapsedRealtime() - coaVar.e >= 120000) {
                        coaVar.c = true;
                        ConnectionsManager.getInstance(i2).checkProxy(coaVar.a, new h69(coaVar, b2));
                        z2 = true;
                    }
                    i3++;
                }
                break;
            case 4:
                b bVar = (b) obj;
                try {
                    doa.h = SystemClock.elapsedRealtime();
                    gm4.f(a.b);
                    synchronized (FirebaseMessaging.class) {
                        firebaseMessaging = FirebaseMessaging.getInstance(gm4.c());
                    }
                    if (firebaseMessaging.d.r()) {
                        task = Tasks.forException(new IllegalStateException("API disabled. Please use {@link #register()} instead or enable this API by removing {@code <meta-data android:name=\"firebase_messaging_installation_id_enabled\" android:value=\"true\" />} from your app's manifest."));
                    } else {
                        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                        firebaseMessaging.g.execute(new pi4(firebaseMessaging, taskCompletionSource, (byte) 5));
                        task = taskCompletionSource.getTask();
                    }
                    task.addOnCompleteListener(new fd8(bVar, (byte) 15));
                    return;
                } catch (Throwable th) {
                    zf4.g(th, true);
                    return;
                }
            case 5:
                ((tv0) obj).a(Boolean.FALSE);
                return;
            case 6:
                ov7.f(((aa9) obj).a).k(ov7.H1, new Object[0]);
                return;
            case 7:
                ((RLottieNative) obj).d();
                return;
            case 8:
                gd9 gd9Var = (gd9) obj;
                gd9Var.y0 = null;
                gd9Var.g();
                fd9 fd9Var = gd9Var.h0;
                if (fd9Var != null) {
                    fd9Var.v();
                    return;
                }
                return;
            case 9:
                ((dd9) obj).I.a.setVisibility(4);
                return;
            case 10:
                ((pe9) obj).c.h3.O(true);
                return;
            case 11:
                ((oe9) obj).a();
                return;
            case 12:
                se9 se9Var = (se9) ((lz0) obj).q;
                se9Var.R = System.currentTimeMillis();
                se9Var.S = 0L;
                se9Var.s0 = true;
                ((nkb) se9Var.a).a.K0.a(0L, true);
                se9Var.invalidate();
                return;
            case 13:
                ((py1) obj).a();
                return;
            case 14:
                ue9 ue9Var = (ue9) obj;
                mpc mpcVar = ue9Var.n;
                if (mpcVar != null) {
                    boolean c0 = mpcVar.c0();
                    float S = ue9Var.n.S() / ue9Var.n.U();
                    float f = ue9Var.s;
                    if (S < f) {
                        ue9Var.n.p0((long) (f * r1.U()), false);
                    } else if (S > ue9Var.w || (ue9Var.d0 && !c0 && ue9Var.x && ue9Var.n.S() >= ue9Var.n.U() - 50)) {
                        ue9Var.setPlaying(false);
                        if (z) {
                            bm.g3(ue9Var.y, 16L);
                        }
                        if (ue9Var.d0) {
                            ue9Var.i(true);
                        }
                    }
                    z = c0;
                    if (z) {
                    }
                    if (ue9Var.d0) {
                    }
                }
                ue9Var.invalidate();
                return;
            case 15:
                ag9 ag9Var = (ag9) obj;
                ag9Var.U1 = null;
                ag9Var.T1 = null;
                tv9 tv9Var = ag9Var.C1;
                if (tv9Var != null) {
                    Drawable current = tv9Var.getCurrent();
                    if (current instanceof TransitionDrawable) {
                        ((TransitionDrawable) current).resetTransition();
                    }
                }
                tv9 tv9Var2 = ag9Var.C1;
                if (tv9Var2 == null || !tv9Var2.isStateful()) {
                    return;
                }
                ag9Var.C1.setState(StateSet.NOTHING);
                return;
            case 16:
                ((jj9) ((dd7) obj).b).E.a.s();
                return;
            case 17:
                ((v25) obj).a(new g9b());
                return;
            case 18:
                ((ul9) obj).d.a(Boolean.TRUE);
                return;
            case 19:
                qmc qmcVar = ((qmc[]) obj)[0];
                if (qmcVar != null) {
                    qmcVar.a(Boolean.FALSE);
                    return;
                }
                return;
            case 20:
                bm.H3(((nn9) obj).V1.d);
                return;
            case 21:
                ((un9) obj).invalidate();
                return;
            case 22:
                q7c q7cVar = (q7c) obj;
                q7cVar.c = null;
                q7cVar.d = null;
                q7cVar.e = null;
                q7cVar.f = null;
                q7cVar.c(null);
                return;
            case 23:
                ((mp9) obj).invalidateSelf();
                return;
            case 24:
                ((tp9) obj).c();
                return;
            case 25:
                rs9 rs9Var = (rs9) obj;
                zt9 zt9Var = rs9Var.e;
                if (zt9Var == null || !zt9Var.G()) {
                    rs9Var.w.k0();
                    return;
                }
                return;
            case 26:
                View view = ((xs9) obj).Y;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 27:
                View view2 = ((ys9) obj).h;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 28:
                sd2 sd2Var = ((zt9) obj).F;
                if (sd2Var != null) {
                    sd2Var.q();
                    return;
                }
                return;
            default:
                yt9 yt9Var = (yt9) obj;
                yt9Var.K = null;
                if (yt9Var.R == null) {
                    if (yt9Var.N != null) {
                        yt9Var.L = true;
                        View view3 = yt9Var.T;
                        if (view3 != null) {
                            try {
                                view3.performHapticFeedback(0);
                            } catch (Exception unused) {
                            }
                        }
                        yt9Var.g(yt9Var.N, true);
                        ad6 ad6Var = yt9Var.J;
                        if (ad6Var != null) {
                            ad6Var.e(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                yt9Var.L = true;
                View view4 = yt9Var.T;
                if (view4 != null) {
                    try {
                        view4.performHapticFeedback(0);
                    } catch (Exception unused2) {
                    }
                }
                ys9 ys9Var = yt9Var.R;
                zt9 zt9Var2 = yt9Var.a;
                yd2 yd2Var = zt9Var2.E;
                sd2 sd2Var2 = zt9Var2.F;
                ys9Var.getClass();
                if (yd2Var == null || sd2Var2 == null) {
                    return;
                }
                sd2Var2.x0(yd2Var, ys9Var.b);
                return;
        }
    }
}
