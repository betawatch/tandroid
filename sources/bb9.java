// default package

import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.os.SystemClock;
import android.util.StateSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bb9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bb9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0119  */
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
                cb9 cb9Var = (cb9) obj;
                if (cb9Var.getParent() instanceof bn9) {
                    ((bn9) cb9Var.getParent()).getOnItemClickListener().d(RecyclerView.U(cb9Var), cb9Var);
                    return;
                } else {
                    cb9Var.callOnClick();
                    return;
                }
            case 1:
                ((knb) obj).f();
                return;
            case 2:
                int i = ProfileStoriesView.w0;
                cm.Z3((ProfileStoriesView) obj);
                return;
            case 3:
                try {
                    bd9 bd9Var = ((ad9) obj).b;
                    if (bd9Var.getParent() instanceof ViewGroup) {
                        ((ViewGroup) bd9Var.getParent()).removeView(bd9Var);
                    }
                    bd9Var.U.run();
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 4:
                id9 id9Var = (id9) obj;
                id9Var.a = true;
                int i2 = ztc.w0;
                int i3 = 0;
                boolean z2 = false;
                while (true) {
                    ArrayList arrayList = hwa.v1;
                    if (i3 >= arrayList.size()) {
                        if (z2) {
                            return;
                        }
                        id9Var.a = false;
                        id9Var.a();
                        return;
                    }
                    gwa gwaVar = (gwa) arrayList.get(i3);
                    if (!gwaVar.c && SystemClock.elapsedRealtime() - gwaVar.e >= 120000) {
                        gwaVar.c = true;
                        ConnectionsManager.getInstance(i2).checkProxy(gwaVar.a, new fd9(gwaVar, b2));
                        z2 = true;
                    }
                    i3++;
                }
                break;
            case 5:
                b bVar = (b) obj;
                try {
                    hwa.h = SystemClock.elapsedRealtime();
                    aq4.f(a.b);
                    synchronized (FirebaseMessaging.class) {
                        firebaseMessaging = FirebaseMessaging.getInstance(aq4.c());
                    }
                    if (firebaseMessaging.d.r()) {
                        task = Tasks.forException(new IllegalStateException("API disabled. Please use {@link #register()} instead or enable this API by removing {@code <meta-data android:name=\"firebase_messaging_installation_id_enabled\" android:value=\"true\" />} from your app's manifest."));
                    } else {
                        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                        firebaseMessaging.g.execute(new hm4(firebaseMessaging, taskCompletionSource, (byte) 12));
                        task = taskCompletionSource.getTask();
                    }
                    task.addOnCompleteListener(new ce8(bVar, (byte) 20));
                    return;
                } catch (Throwable th) {
                    pj4.g(th, true);
                    return;
                }
            case 6:
                ((hw0) obj).a(Boolean.FALSE);
                return;
            case 7:
                v18.f(((bh9) obj).a).k(v18.H1, new Object[0]);
                return;
            case 8:
                ((RLottieNative) obj).d();
                return;
            case 9:
                hk9 hk9Var = (hk9) obj;
                hk9Var.B0 = null;
                hk9Var.g();
                gk9 gk9Var = hk9Var.k0;
                if (gk9Var != null) {
                    gk9Var.O();
                    return;
                }
                return;
            case 10:
                ((ek9) obj).L.a.setVisibility(4);
                return;
            case 11:
                ((ql9) obj).c.k3.O(true);
                return;
            case 12:
                ((pl9) obj).a();
                return;
            case 13:
                tl9 tl9Var = (tl9) ((zz0) obj).q;
                tl9Var.U = System.currentTimeMillis();
                tl9Var.V = 0L;
                tl9Var.v0 = true;
                ((rsb) tl9Var.a).a.N0.a(0L, true);
                tl9Var.invalidate();
                return;
            case 14:
                ((nz1) obj).a();
                return;
            case 15:
                vl9 vl9Var = (vl9) obj;
                b0d b0dVar = vl9Var.n;
                if (b0dVar != null) {
                    boolean c0 = b0dVar.c0();
                    float S = vl9Var.n.S() / vl9Var.n.U();
                    float f = vl9Var.s;
                    if (S < f) {
                        vl9Var.n.p0((long) (f * r1.U()), false);
                    } else if (S > vl9Var.w || (vl9Var.g0 && !c0 && vl9Var.x && vl9Var.n.S() >= vl9Var.n.U() - 50)) {
                        vl9Var.setPlaying(false);
                        if (z) {
                            cm.g3(vl9Var.y, 16L);
                        }
                        if (vl9Var.g0) {
                            vl9Var.i(true);
                        }
                    }
                    z = c0;
                    if (z) {
                    }
                    if (vl9Var.g0) {
                    }
                }
                vl9Var.invalidate();
                return;
            case 16:
                bn9 bn9Var = (bn9) obj;
                bn9Var.X1 = null;
                bn9Var.W1 = null;
                w2a w2aVar = bn9Var.F1;
                if (w2aVar != null) {
                    Drawable current = w2aVar.getCurrent();
                    if (current instanceof TransitionDrawable) {
                        ((TransitionDrawable) current).resetTransition();
                    }
                }
                w2a w2aVar2 = bn9Var.F1;
                if (w2aVar2 == null || !w2aVar2.isStateful()) {
                    return;
                }
                bn9Var.F1.setState(StateSet.NOTHING);
                return;
            case 17:
                ((lq9) ((zi7) obj).b).H.a.D();
                return;
            case 18:
                ((it9) obj).C0();
                return;
            case 19:
                ((c75) obj).a(new fhb());
                return;
            case 20:
                ((ys9) obj).d.a(Boolean.TRUE);
                return;
            case 21:
                yvc yvcVar = ((yvc[]) obj)[0];
                if (yvcVar != null) {
                    yvcVar.a(Boolean.FALSE);
                    return;
                }
                return;
            case 22:
                cm.H3(((ru9) obj).Y1.d);
                return;
            case 23:
                ((xu9) obj).invalidate();
                return;
            case 24:
                igc igcVar = (igc) obj;
                igcVar.c = null;
                igcVar.d = null;
                igcVar.e = null;
                igcVar.f = null;
                igcVar.c(null);
                return;
            case 25:
                ((qw9) obj).invalidateSelf();
                return;
            case 26:
                ((xw9) obj).c();
                return;
            case 27:
                uz9 uz9Var = (uz9) obj;
                d1a d1aVar = uz9Var.e;
                if (d1aVar == null || !d1aVar.G()) {
                    uz9Var.w.k0();
                    return;
                }
                return;
            case 28:
                View view = ((a0a) obj).b0;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            default:
                View view2 = ((b0a) obj).h;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
        }
    }
}
