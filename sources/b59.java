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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class b59 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b59(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x017f  */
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
                try {
                    c59 c59Var = ((a59) obj).b;
                    if (c59Var.getParent() instanceof ViewGroup) {
                        ((ViewGroup) c59Var.getParent()).removeView(c59Var);
                    }
                    c59Var.R.run();
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            case 1:
                j59 j59Var = (j59) obj;
                j59Var.a = true;
                int i = djc.t0;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    ArrayList arrayList = uma.u1;
                    if (i2 >= arrayList.size()) {
                        if (z2) {
                            return;
                        }
                        j59Var.a = false;
                        j59Var.a();
                        return;
                    }
                    tma tmaVar = (tma) arrayList.get(i2);
                    if (!tmaVar.c && SystemClock.elapsedRealtime() - tmaVar.e >= 120000) {
                        tmaVar.c = true;
                        ConnectionsManager.getInstance(i).checkProxy(tmaVar.a, new g59(tmaVar, b2));
                        z2 = true;
                    }
                    i2++;
                }
                break;
            case 2:
                b bVar = (b) obj;
                try {
                    uma.h = SystemClock.elapsedRealtime();
                    sl4.f(a.b);
                    synchronized (FirebaseMessaging.class) {
                        firebaseMessaging = FirebaseMessaging.getInstance(sl4.c());
                    }
                    if (firebaseMessaging.d.r()) {
                        task = Tasks.forException(new IllegalStateException("API disabled. Please use {@link #register()} instead or enable this API by removing {@code <meta-data android:name=\"firebase_messaging_installation_id_enabled\" android:value=\"true\" />} from your app's manifest."));
                    } else {
                        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                        firebaseMessaging.g.execute(new ci4(firebaseMessaging, taskCompletionSource, (byte) 7));
                        task = taskCompletionSource.getTask();
                    }
                    task.addOnCompleteListener(new dc8(bVar, (byte) 14));
                    return;
                } catch (Throwable th) {
                    lf4.g(th, true);
                    return;
                }
            case 3:
                ((tv0) obj).a(Boolean.FALSE);
                return;
            case 4:
                ru7.f(((z89) obj).a).k(ru7.H1, new Object[0]);
                return;
            case 5:
                ((RLottieNative) obj).d();
                return;
            case 6:
                ec9 ec9Var = (ec9) obj;
                ec9Var.y0 = null;
                ec9Var.g();
                dc9 dc9Var = ec9Var.h0;
                if (dc9Var != null) {
                    dc9Var.t();
                    return;
                }
                return;
            case 7:
                ((bc9) obj).I.a.setVisibility(4);
                return;
            case 8:
                ((nd9) obj).c.h3.O(true);
                return;
            case 9:
                ((md9) obj).a();
                return;
            case 10:
                qd9 qd9Var = (qd9) ((lz0) obj).q;
                qd9Var.R = System.currentTimeMillis();
                qd9Var.S = 0L;
                qd9Var.s0 = true;
                ((bjb) qd9Var.a).a.K0.a(0L, true);
                qd9Var.invalidate();
                return;
            case 11:
                ((py1) obj).a();
                return;
            case 12:
                sd9 sd9Var = (sd9) obj;
                tnc tncVar = sd9Var.n;
                if (tncVar != null) {
                    boolean c0 = tncVar.c0();
                    float S = sd9Var.n.S() / sd9Var.n.U();
                    float f = sd9Var.s;
                    if (S < f) {
                        sd9Var.n.p0((long) (f * r1.U()), false);
                    } else if (S > sd9Var.w || (sd9Var.d0 && !c0 && sd9Var.x && sd9Var.n.S() >= sd9Var.n.U() - 50)) {
                        sd9Var.setPlaying(false);
                        if (z) {
                            am.g3(sd9Var.y, 16L);
                        }
                        if (sd9Var.d0) {
                            sd9Var.i(true);
                        }
                    }
                    z = c0;
                    if (z) {
                    }
                    if (sd9Var.d0) {
                    }
                }
                sd9Var.invalidate();
                return;
            case 13:
                ye9 ye9Var = (ye9) obj;
                ye9Var.U1 = null;
                ye9Var.T1 = null;
                pg0 pg0Var = ye9Var.C1;
                if (pg0Var != null) {
                    Drawable current = pg0Var.getCurrent();
                    if (current instanceof TransitionDrawable) {
                        ((TransitionDrawable) current).resetTransition();
                    }
                }
                pg0 pg0Var2 = ye9Var.C1;
                if (pg0Var2 == null || !pg0Var2.isStateful()) {
                    return;
                }
                ye9Var.C1.setState(StateSet.NOTHING);
                return;
            case 14:
                ((hi9) ((ic7) obj).b).E.a.t();
                return;
            case 15:
                ((i25) obj).a(new t7b());
                return;
            case 16:
                ((sk9) obj).d.a(Boolean.TRUE);
                return;
            case 17:
                am.H3(((jm9) obj).V1.d);
                return;
            case 18:
                ((pm9) obj).invalidate();
                return;
            case 19:
                x5c x5cVar = (x5c) obj;
                x5cVar.c = null;
                x5cVar.d = null;
                x5cVar.e = null;
                x5cVar.f = null;
                x5cVar.c(null);
                return;
            case 20:
                ((ho9) obj).invalidateSelf();
                return;
            case 21:
                ((oo9) obj).c();
                return;
            case 22:
                mr9 mr9Var = (mr9) obj;
                us9 us9Var = mr9Var.e;
                if (us9Var == null || !us9Var.G()) {
                    mr9Var.w.k0();
                    return;
                }
                return;
            case 23:
                View view = ((sr9) obj).Y;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 24:
                View view2 = ((tr9) obj).h;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 25:
                nd2 nd2Var = ((us9) obj).F;
                if (nd2Var != null) {
                    nd2Var.g();
                    return;
                }
                return;
            case 26:
                ts9 ts9Var = (ts9) obj;
                ts9Var.K = null;
                if (ts9Var.R == null) {
                    if (ts9Var.N != null) {
                        ts9Var.L = true;
                        View view3 = ts9Var.T;
                        if (view3 != null) {
                            try {
                                view3.performHapticFeedback(0);
                            } catch (Exception unused) {
                            }
                        }
                        ts9Var.g(ts9Var.N, true);
                        ec6 ec6Var = ts9Var.J;
                        if (ec6Var != null) {
                            ec6Var.e(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                ts9Var.L = true;
                View view4 = ts9Var.T;
                if (view4 != null) {
                    try {
                        view4.performHapticFeedback(0);
                    } catch (Exception unused2) {
                    }
                }
                tr9 tr9Var = ts9Var.R;
                us9 us9Var2 = ts9Var.a;
                td2 td2Var = us9Var2.E;
                nd2 nd2Var2 = us9Var2.F;
                tr9Var.getClass();
                if (td2Var == null || nd2Var2 == null) {
                    return;
                }
                nd2Var2.k0(td2Var, tr9Var.b);
                return;
            case 27:
                au9 au9Var = (au9) obj;
                if (!au9Var.h0 || au9Var.l0() == au9Var.l0) {
                    return;
                }
                au9Var.r0("on screen, settled after start", true);
                return;
            case 28:
                ((sk3) obj).invalidate();
                return;
            default:
                hd1 hd1Var = (hd1) obj;
                if (hd1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) hd1Var.getParent()).removeView(hd1Var);
                    return;
                }
                return;
        }
    }
}
