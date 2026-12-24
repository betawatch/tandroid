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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j69 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j69(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0158  */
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
                int i = ProfileStoriesView.t0;
                bm.b4((ProfileStoriesView) obj);
                return;
            case 1:
                try {
                    d89 d89Var = ((c89) obj).b;
                    if (d89Var.getParent() instanceof ViewGroup) {
                        ((ViewGroup) d89Var.getParent()).removeView(d89Var);
                    }
                    d89Var.R.run();
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 2:
                k89 k89Var = (k89) obj;
                k89Var.a = true;
                int i2 = znc.t0;
                int i3 = 0;
                boolean z2 = false;
                while (true) {
                    ArrayList arrayList = hqa.w1;
                    if (i3 >= arrayList.size()) {
                        if (z2) {
                            return;
                        }
                        k89Var.a = false;
                        k89Var.a();
                        return;
                    }
                    gqa gqaVar = (gqa) arrayList.get(i3);
                    if (!gqaVar.c && SystemClock.elapsedRealtime() - gqaVar.e >= 120000) {
                        gqaVar.c = true;
                        ConnectionsManager.getInstance(i2).checkProxy(gqaVar.a, new h89(gqaVar, b2));
                        z2 = true;
                    }
                    i3++;
                }
                break;
            case 3:
                b bVar = (b) obj;
                try {
                    hqa.h = SystemClock.elapsedRealtime();
                    dm4.f(a.b);
                    synchronized (FirebaseMessaging.class) {
                        firebaseMessaging = FirebaseMessaging.getInstance(dm4.c());
                    }
                    if (firebaseMessaging.d.r()) {
                        task = Tasks.forException(new IllegalStateException("API disabled. Please use {@link #register()} instead or enable this API by removing {@code <meta-data android:name=\"firebase_messaging_installation_id_enabled\" android:value=\"true\" />} from your app's manifest."));
                    } else {
                        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                        firebaseMessaging.g.execute(new pi4(firebaseMessaging, taskCompletionSource, (byte) 5));
                        task = taskCompletionSource.getTask();
                    }
                    task.addOnCompleteListener(new ze8(bVar, (byte) 15));
                    return;
                } catch (Throwable th) {
                    zf4.g(th, true);
                    return;
                }
            case 4:
                ((pv0) obj).a(Boolean.FALSE);
                return;
            case 5:
                xw7.f(((bc9) obj).a).k(xw7.H1, new Object[0]);
                return;
            case 6:
                ((RLottieNative) obj).d();
                return;
            case 7:
                hf9 hf9Var = (hf9) obj;
                hf9Var.y0 = null;
                hf9Var.g();
                gf9 gf9Var = hf9Var.h0;
                if (gf9Var != null) {
                    gf9Var.y();
                    return;
                }
                return;
            case 8:
                ((ef9) obj).I.a.setVisibility(4);
                return;
            case 9:
                ((qg9) obj).c.g3.O(true);
                return;
            case 10:
                ((pg9) obj).a();
                return;
            case 11:
                tg9 tg9Var = (tg9) ((hz0) obj).q;
                tg9Var.R = System.currentTimeMillis();
                tg9Var.S = 0L;
                tg9Var.s0 = true;
                ((xmb) tg9Var.a).a.K0.a(0L, true);
                tg9Var.invalidate();
                return;
            case 12:
                ((iy1) obj).a();
                return;
            case 13:
                vg9 vg9Var = (vg9) obj;
                ctc ctcVar = vg9Var.n;
                if (ctcVar != null) {
                    boolean c0 = ctcVar.c0();
                    float S = vg9Var.n.S() / vg9Var.n.U();
                    float f = vg9Var.s;
                    if (S < f) {
                        vg9Var.n.p0((long) (f * r1.U()), false);
                    } else if (S > vg9Var.w || (vg9Var.d0 && !c0 && vg9Var.x && vg9Var.n.S() >= vg9Var.n.U() - 50)) {
                        vg9Var.setPlaying(false);
                        if (z) {
                            bm.h3(vg9Var.y, 16L);
                        }
                        if (vg9Var.d0) {
                            vg9Var.i(true);
                        }
                    }
                    z = c0;
                    if (z) {
                    }
                    if (vg9Var.d0) {
                    }
                }
                vg9Var.invalidate();
                return;
            case 14:
                bi9 bi9Var = (bi9) obj;
                bi9Var.U1 = null;
                bi9Var.T1 = null;
                tx9 tx9Var = bi9Var.C1;
                if (tx9Var != null) {
                    Drawable current = tx9Var.getCurrent();
                    if (current instanceof TransitionDrawable) {
                        ((TransitionDrawable) current).resetTransition();
                    }
                }
                tx9 tx9Var2 = bi9Var.C1;
                if (tx9Var2 == null || !tx9Var2.isStateful()) {
                    return;
                }
                bi9Var.C1.setState(StateSet.NOTHING);
                return;
            case 15:
                ((kl9) ((ke7) obj).b).E.a.x();
                return;
            case 16:
                ((ho9) obj).v0();
                return;
            case 17:
                ((i35) obj).a(new fbb());
                return;
            case 18:
                ((wn9) obj).d.a(Boolean.TRUE);
                return;
            case 19:
                cqc cqcVar = ((cqc[]) obj)[0];
                if (cqcVar != null) {
                    cqcVar.a(Boolean.FALSE);
                    return;
                }
                return;
            case 20:
                bm.I3(((pp9) obj).V1.d);
                return;
            case 21:
                ((vp9) obj).invalidate();
                return;
            case 22:
                qac qacVar = (qac) obj;
                qacVar.d = null;
                qacVar.e = null;
                qacVar.f = null;
                qacVar.g = null;
                qacVar.g(null);
                return;
            case 23:
                ((pr9) obj).invalidateSelf();
                return;
            case 24:
                ((wr9) obj).c();
                return;
            case 25:
                su9 su9Var = (su9) obj;
                aw9 aw9Var = su9Var.e;
                if (aw9Var == null || !aw9Var.G()) {
                    su9Var.w.k0();
                    return;
                }
                return;
            case 26:
                View view = ((yu9) obj).Y;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 27:
                View view2 = ((zu9) obj).h;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 28:
                rd2 rd2Var = ((aw9) obj).F;
                if (rd2Var != null) {
                    rd2Var.k();
                    return;
                }
                return;
            default:
                zv9 zv9Var = (zv9) obj;
                zv9Var.K = null;
                if (zv9Var.R == null) {
                    if (zv9Var.N != null) {
                        zv9Var.L = true;
                        View view3 = zv9Var.T;
                        if (view3 != null) {
                            try {
                                view3.performHapticFeedback(0);
                            } catch (Exception unused) {
                            }
                        }
                        zv9Var.g(zv9Var.N, true);
                        rd6 rd6Var = zv9Var.J;
                        if (rd6Var != null) {
                            rd6Var.e(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                zv9Var.L = true;
                View view4 = zv9Var.T;
                if (view4 != null) {
                    try {
                        view4.performHapticFeedback(0);
                    } catch (Exception unused2) {
                    }
                }
                zu9 zu9Var = zv9Var.R;
                aw9 aw9Var2 = zv9Var.a;
                yd2 yd2Var = aw9Var2.E;
                rd2 rd2Var2 = aw9Var2.F;
                zu9Var.getClass();
                if (yd2Var == null || rd2Var2 == null) {
                    return;
                }
                rd2Var2.q0(yd2Var, zu9Var.b);
                return;
        }
    }
}
