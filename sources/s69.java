// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.os.SystemClock;
import android.util.StateSet;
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
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class s69 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s69(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d3  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        FirebaseMessaging firebaseMessaging;
        Task task;
        byte b = this.a;
        int i = 0;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = (ProfileActivity) ((xfa) obj).c;
                if (profileActivity.C5 != 1.0f) {
                    u69 u69Var = profileActivity.r0;
                    while (u69Var.H0.k(i) != u69Var.getRealCount() - 1) {
                        i++;
                    }
                    u69Var.x(i, true);
                    return;
                }
                return;
            case 1:
                ProfileActivity profileActivity2 = ((n79) obj).b;
                RectF rectF = ProfileActivity.o7;
                profileActivity2.getMessagesController().x5(profileActivity2.h1, 0, true, new gt2(profileActivity2, true, b2));
                return;
            case 2:
                ((j89) obj).c();
                return;
            case 3:
                ((z89) obj).a();
                return;
            case 4:
                w89 w89Var = (w89) obj;
                w89Var.f.add(w89Var.c);
                w89Var.a();
                return;
            case 5:
                Runnable[] runnableArr = (Runnable[]) obj;
                runnableArr[0].run();
                runnableArr[0] = null;
                return;
            case 6:
                ((tb9) obj).invalidate();
                return;
            case 7:
                ub9 ub9Var = (ub9) obj;
                if (ub9Var.getParent() instanceof un9) {
                    ((un9) ub9Var.getParent()).getOnItemClickListener().d(RecyclerView.U(ub9Var), ub9Var);
                    return;
                } else {
                    ub9Var.callOnClick();
                    return;
                }
            case 8:
                ((job) obj).f();
                return;
            case 9:
                int i2 = ProfileStoriesView.w0;
                cn.b4((ProfileStoriesView) obj);
                return;
            case 10:
                try {
                    ud9 ud9Var = ((td9) obj).b;
                    if (ud9Var.getParent() instanceof ViewGroup) {
                        ((ViewGroup) ud9Var.getParent()).removeView(ud9Var);
                    }
                    ud9Var.U.run();
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 11:
                be9 be9Var = (be9) obj;
                be9Var.a = true;
                int i3 = yuc.w0;
                int i4 = 0;
                boolean z = false;
                while (true) {
                    ArrayList arrayList = xwa.v1;
                    if (i4 >= arrayList.size()) {
                        if (z) {
                            return;
                        }
                        be9Var.a = false;
                        be9Var.a();
                        return;
                    }
                    wwa wwaVar = (wwa) arrayList.get(i4);
                    if (!wwaVar.c && SystemClock.elapsedRealtime() - wwaVar.e >= 120000) {
                        wwaVar.c = true;
                        ConnectionsManager.getInstance(i3).checkProxy(wwaVar.a, new yd9(wwaVar, b2));
                        z = true;
                    }
                    i4++;
                    z = z;
                }
                break;
            case 12:
                b bVar = (b) obj;
                try {
                    xwa.h = SystemClock.elapsedRealtime();
                    fr4.f(a.b);
                    synchronized (FirebaseMessaging.class) {
                        firebaseMessaging = FirebaseMessaging.getInstance(fr4.c());
                    }
                    if (firebaseMessaging.d.r()) {
                        task = Tasks.forException(new IllegalStateException("API disabled. Please use {@link #register()} instead or enable this API by removing {@code <meta-data android:name=\"firebase_messaging_installation_id_enabled\" android:value=\"true\" />} from your app's manifest."));
                    } else {
                        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                        firebaseMessaging.g.execute(new jn4(firebaseMessaging, taskCompletionSource, (byte) 13));
                        task = taskCompletionSource.getTask();
                    }
                    task.addOnCompleteListener(new qe8(bVar, (byte) 20));
                    return;
                } catch (Throwable th) {
                    rk4.g(th, true);
                    return;
                }
            case 13:
                ((fx0) obj).a(Boolean.FALSE);
                return;
            case 14:
                v28.f(((vh9) obj).a).k(v28.H1, new Object[0]);
                return;
            case 15:
                ((RLottieNative) obj).d();
                return;
            case 16:
                bl9 bl9Var = (bl9) obj;
                bl9Var.B0 = null;
                bl9Var.g();
                al9 al9Var = bl9Var.k0;
                if (al9Var != null) {
                    al9Var.M();
                    return;
                }
                return;
            case 17:
                ((yk9) obj).L.a.setVisibility(4);
                return;
            case 18:
                ((km9) obj).c.j3.O(true);
                return;
            case 19:
                ((jm9) obj).a();
                return;
            case 20:
                nm9 nm9Var = (nm9) ((y01) obj).q;
                nm9Var.U = System.currentTimeMillis();
                nm9Var.V = 0L;
                nm9Var.v0 = true;
                ((utb) nm9Var.a).a.N0.a(0L, true);
                nm9Var.invalidate();
                return;
            case 21:
                ((j02) obj).a();
                return;
            case 22:
                pm9 pm9Var = (pm9) obj;
                a1d a1dVar = pm9Var.n;
                if (a1dVar != null) {
                    boolean c0 = a1dVar.c0();
                    float S = pm9Var.n.S() / pm9Var.n.U();
                    float f = pm9Var.s;
                    if (S < f) {
                        pm9Var.n.p0((long) (f * r1.U()), false);
                    } else if (S > pm9Var.w || (pm9Var.g0 && !c0 && pm9Var.x && pm9Var.n.S() >= pm9Var.n.U() - 50)) {
                        pm9Var.setPlaying(false);
                        if (i != 0) {
                            cn.h3(pm9Var.y, 16L);
                        }
                        if (pm9Var.g0) {
                            pm9Var.i(true);
                        }
                    }
                    i = c0 ? 1 : 0;
                    if (i != 0) {
                    }
                    if (pm9Var.g0) {
                    }
                }
                pm9Var.invalidate();
                return;
            case 23:
                un9 un9Var = (un9) obj;
                un9Var.X1 = null;
                un9Var.W1 = null;
                k3a k3aVar = un9Var.F1;
                if (k3aVar != null) {
                    Drawable current = k3aVar.getCurrent();
                    if (current instanceof TransitionDrawable) {
                        ((TransitionDrawable) current).resetTransition();
                    }
                }
                k3a k3aVar2 = un9Var.F1;
                if (k3aVar2 == null || !k3aVar2.isStateful()) {
                    return;
                }
                un9Var.F1.setState(StateSet.NOTHING);
                return;
            case 24:
                ((dr9) ((vj7) obj).b).H.a.B();
                return;
            case 25:
                ((zt9) obj).A0();
                return;
            case 26:
                ((i85) obj).a(new eib());
                return;
            case 27:
                ((ot9) obj).d.a(Boolean.TRUE);
                return;
            case 28:
                cxc cxcVar = ((cxc[]) obj)[0];
                if (cxcVar != null) {
                    cxcVar.a(Boolean.FALSE);
                    return;
                }
                return;
            default:
                cn.I3(((iv9) obj).Y1.d);
                return;
        }
    }
}
