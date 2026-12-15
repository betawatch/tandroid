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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j49(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x011d  */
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
                k49 k49Var = (k49) obj;
                if (k49Var.getParent() instanceof gg9) {
                    ((gg9) k49Var.getParent()).getOnItemClickListener().c(RecyclerView.T(k49Var), k49Var);
                    return;
                } else {
                    k49Var.callOnClick();
                    return;
                }
            case 1:
                ((tfb) obj).f();
                return;
            case 2:
                int i = ProfileStoriesView.t0;
                bm.Z3((ProfileStoriesView) obj);
                return;
            case 3:
                try {
                    j69 j69Var = ((i69) obj).b;
                    if (j69Var.getParent() instanceof ViewGroup) {
                        ((ViewGroup) j69Var.getParent()).removeView(j69Var);
                    }
                    j69Var.R.run();
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 4:
                q69 q69Var = (q69) obj;
                q69Var.a = true;
                int i2 = ilc.t0;
                int i3 = 0;
                boolean z2 = false;
                while (true) {
                    ArrayList arrayList = joa.v1;
                    if (i3 >= arrayList.size()) {
                        if (z2) {
                            return;
                        }
                        q69Var.a = false;
                        q69Var.a();
                        return;
                    }
                    ioa ioaVar = (ioa) arrayList.get(i3);
                    if (!ioaVar.c && SystemClock.elapsedRealtime() - ioaVar.e >= 120000) {
                        ioaVar.c = true;
                        ConnectionsManager.getInstance(i2).checkProxy(ioaVar.a, new n69(ioaVar, b2));
                        z2 = true;
                    }
                    i3++;
                }
                break;
            case 5:
                b bVar = (b) obj;
                try {
                    joa.h = SystemClock.elapsedRealtime();
                    jm4.f(a.b);
                    synchronized (FirebaseMessaging.class) {
                        firebaseMessaging = FirebaseMessaging.getInstance(jm4.c());
                    }
                    if (firebaseMessaging.d.r()) {
                        task = Tasks.forException(new IllegalStateException("API disabled. Please use {@link #register()} instead or enable this API by removing {@code <meta-data android:name=\"firebase_messaging_installation_id_enabled\" android:value=\"true\" />} from your app's manifest."));
                    } else {
                        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                        firebaseMessaging.g.execute(new si4(firebaseMessaging, taskCompletionSource, (byte) 5));
                        task = taskCompletionSource.getTask();
                    }
                    task.addOnCompleteListener(new ld8(bVar, (byte) 15));
                    return;
                } catch (Throwable th) {
                    cg4.g(th, true);
                    return;
                }
            case 6:
                ((tv0) obj).a(Boolean.FALSE);
                return;
            case 7:
                uv7.f(((ga9) obj).a).k(uv7.H1, new Object[0]);
                return;
            case 8:
                ((RLottieNative) obj).d();
                return;
            case 9:
                md9 md9Var = (md9) obj;
                md9Var.y0 = null;
                md9Var.g();
                ld9 ld9Var = md9Var.h0;
                if (ld9Var != null) {
                    ld9Var.u();
                    return;
                }
                return;
            case 10:
                ((jd9) obj).I.a.setVisibility(4);
                return;
            case 11:
                ((ve9) obj).c.h3.O(true);
                return;
            case 12:
                ((ue9) obj).a();
                return;
            case 13:
                ye9 ye9Var = (ye9) ((lz0) obj).q;
                ye9Var.R = System.currentTimeMillis();
                ye9Var.S = 0L;
                ye9Var.s0 = true;
                ((zkb) ye9Var.a).a.K0.a(0L, true);
                ye9Var.invalidate();
                return;
            case 14:
                ((py1) obj).a();
                return;
            case 15:
                af9 af9Var = (af9) obj;
                xpc xpcVar = af9Var.n;
                if (xpcVar != null) {
                    boolean c0 = xpcVar.c0();
                    float S = af9Var.n.S() / af9Var.n.U();
                    float f = af9Var.s;
                    if (S < f) {
                        af9Var.n.p0((long) (f * r1.U()), false);
                    } else if (S > af9Var.w || (af9Var.d0 && !c0 && af9Var.x && af9Var.n.S() >= af9Var.n.U() - 50)) {
                        af9Var.setPlaying(false);
                        if (z) {
                            bm.g3(af9Var.y, 16L);
                        }
                        if (af9Var.d0) {
                            af9Var.i(true);
                        }
                    }
                    z = c0;
                    if (z) {
                    }
                    if (af9Var.d0) {
                    }
                }
                af9Var.invalidate();
                return;
            case 16:
                gg9 gg9Var = (gg9) obj;
                gg9Var.U1 = null;
                gg9Var.T1 = null;
                zv9 zv9Var = gg9Var.C1;
                if (zv9Var != null) {
                    Drawable current = zv9Var.getCurrent();
                    if (current instanceof TransitionDrawable) {
                        ((TransitionDrawable) current).resetTransition();
                    }
                }
                zv9 zv9Var2 = gg9Var.C1;
                if (zv9Var2 == null || !zv9Var2.isStateful()) {
                    return;
                }
                gg9Var.C1.setState(StateSet.NOTHING);
                return;
            case 17:
                ((pj9) ((jd7) obj).b).E.a.s();
                return;
            case 18:
                ((a35) obj).a(new m9b());
                return;
            case 19:
                ((am9) obj).d.a(Boolean.TRUE);
                return;
            case 20:
                cnc cncVar = ((cnc[]) obj)[0];
                if (cncVar != null) {
                    cncVar.a(Boolean.FALSE);
                    return;
                }
                return;
            case 21:
                bm.H3(((tn9) obj).V1.d);
                return;
            case 22:
                ((ao9) obj).invalidate();
                return;
            case 23:
                b8c b8cVar = (b8c) obj;
                b8cVar.c = null;
                b8cVar.d = null;
                b8cVar.e = null;
                b8cVar.f = null;
                b8cVar.c(null);
                return;
            case 24:
                ((tp9) obj).invalidateSelf();
                return;
            case 25:
                ((aq9) obj).c();
                return;
            case 26:
                xs9 xs9Var = (xs9) obj;
                gu9 gu9Var = xs9Var.e;
                if (gu9Var == null || !gu9Var.G()) {
                    xs9Var.w.k0();
                    return;
                }
                return;
            case 27:
                View view = ((dt9) obj).Y;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 28:
                View view2 = ((et9) obj).h;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            default:
                sd2 sd2Var = ((gu9) obj).F;
                if (sd2Var != null) {
                    sd2Var.q();
                    return;
                }
                return;
        }
    }
}
