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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class nv8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nv8(Object obj, byte b) {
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
                ProfileActivity profileActivity = (ProfileActivity) ((o2a) obj).c;
                if (profileActivity.C5 != 1.0f) {
                    fc5 fc5Var = profileActivity.r0;
                    while (fc5Var.H0.k(i) != fc5Var.getRealCount() - 1) {
                        i++;
                    }
                    fc5Var.x(i, true);
                    return;
                }
                return;
            case 1:
                ProfileActivity profileActivity2 = ((fw8) obj).b;
                RectF rectF = ProfileActivity.o7;
                profileActivity2.getMessagesController().w5(profileActivity2.h1, 0, true, new xo2(profileActivity2, true, b2));
                return;
            case 2:
                ((yw8) obj).c();
                return;
            case 3:
                ((ox8) obj).a();
                return;
            case 4:
                lx8 lx8Var = (lx8) obj;
                lx8Var.f.add(lx8Var.c);
                lx8Var.a();
                return;
            case 5:
                Runnable[] runnableArr = (Runnable[]) obj;
                runnableArr[0].run();
                runnableArr[0] = null;
                return;
            case 6:
                ((e09) obj).invalidate();
                return;
            case 7:
                f09 f09Var = (f09) obj;
                if (f09Var.getParent() instanceof rb9) {
                    ((rb9) f09Var.getParent()).getOnItemClickListener().f(RecyclerView.U(f09Var), f09Var);
                    return;
                } else {
                    f09Var.callOnClick();
                    return;
                }
            case 8:
                ((h8b) obj).f();
                return;
            case 9:
                int i2 = ProfileStoriesView.w0;
                pm.c4((ProfileStoriesView) obj);
                return;
            case 10:
                try {
                    a29 a29Var = ((z19) obj).b;
                    if (a29Var.getParent() instanceof ViewGroup) {
                        ((ViewGroup) a29Var.getParent()).removeView(a29Var);
                    }
                    a29Var.U.run();
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 11:
                h29 h29Var = (h29) obj;
                h29Var.a = true;
                int i3 = zhf.w0;
                int i4 = 0;
                boolean z = false;
                while (true) {
                    ArrayList arrayList = oia.v1;
                    if (i4 >= arrayList.size()) {
                        if (z) {
                            return;
                        }
                        h29Var.a = false;
                        h29Var.a();
                        return;
                    }
                    nia niaVar = (nia) arrayList.get(i4);
                    if (!niaVar.c && SystemClock.elapsedRealtime() - niaVar.e >= 120000) {
                        niaVar.c = true;
                        ConnectionsManager.getInstance(i3).checkProxy(niaVar.a, new e29(niaVar, b2));
                        z = true;
                    }
                    i4++;
                    z = z;
                }
                break;
            case 12:
                b bVar = (b) obj;
                try {
                    oia.h = SystemClock.elapsedRealtime();
                    rk4.f(a.b);
                    synchronized (FirebaseMessaging.class) {
                        firebaseMessaging = FirebaseMessaging.getInstance(rk4.c());
                    }
                    if (firebaseMessaging.d.v()) {
                        task = Tasks.forException(new IllegalStateException("API disabled. Please use {@link #register()} instead or enable this API by removing {@code <meta-data android:name=\"firebase_messaging_installation_id_enabled\" android:value=\"true\" />} from your app's manifest."));
                    } else {
                        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                        firebaseMessaging.g.execute(new hh4(firebaseMessaging, taskCompletionSource, (byte) 13));
                        task = taskCompletionSource.getTask();
                    }
                    task.addOnCompleteListener(new h58(bVar, (byte) 19));
                    return;
                } catch (Throwable th) {
                    qe4.g(th, true);
                    return;
                }
            case 13:
                ((qv0) obj).a(Boolean.FALSE);
                return;
            case 14:
                ws7.f(((c69) obj).a).k(ws7.H1, new Object[0]);
                return;
            case 15:
                ((RLottieNative) obj).d();
                return;
            case 16:
                c99 c99Var = (c99) obj;
                c99Var.B0 = null;
                c99Var.g();
                b99 b99Var = c99Var.k0;
                if (b99Var != null) {
                    b99Var.p1();
                    return;
                }
                return;
            case 17:
                ((z89) obj).L.a.setVisibility(4);
                return;
            case 18:
                ((ha9) obj).c.j3.O(true);
                return;
            case 19:
                ((ga9) obj).a();
                return;
            case 20:
                ka9 ka9Var = (ka9) ((iz0) obj).q;
                ka9Var.U = System.currentTimeMillis();
                ka9Var.V = 0L;
                ka9Var.v0 = true;
                ((odb) ka9Var.a).a.N0.a(0L, true);
                ka9Var.invalidate();
                return;
            case 21:
                ((jx1) obj).a();
                return;
            case 22:
                ma9 ma9Var = (ma9) obj;
                bof bofVar = ma9Var.n;
                if (bofVar != null) {
                    boolean c0 = bofVar.c0();
                    float S = ma9Var.n.S() / ma9Var.n.U();
                    float f = ma9Var.s;
                    if (S < f) {
                        ma9Var.n.p0((long) (f * r1.U()), false);
                    } else if (S > ma9Var.w || (ma9Var.g0 && !c0 && ma9Var.x && ma9Var.n.S() >= ma9Var.n.U() - 50)) {
                        ma9Var.setPlaying(false);
                        if (i != 0) {
                            pm.i3(ma9Var.y, 16L);
                        }
                        if (ma9Var.g0) {
                            ma9Var.i(true);
                        }
                    }
                    i = c0 ? 1 : 0;
                    if (i != 0) {
                    }
                    if (ma9Var.g0) {
                    }
                }
                ma9Var.invalidate();
                return;
            case 23:
                rb9 rb9Var = (rb9) obj;
                rb9Var.X1 = null;
                rb9Var.W1 = null;
                rq9 rq9Var = rb9Var.F1;
                if (rq9Var != null) {
                    Drawable current = rq9Var.getCurrent();
                    if (current instanceof TransitionDrawable) {
                        ((TransitionDrawable) current).resetTransition();
                    }
                }
                rq9 rq9Var2 = rb9Var.F1;
                if (rq9Var2 == null || !rq9Var2.isStateful()) {
                    return;
                }
                rb9Var.F1.setState(StateSet.NOTHING);
                return;
            case 24:
                ((af9) ((js6) obj).b).H.a.z();
                return;
            case 25:
                ((uh9) obj).x0();
                return;
            case 26:
                ((m15) obj).a(new n2b());
                return;
            case 27:
                ((kh9) obj).d.a(Boolean.TRUE);
                return;
            case 28:
                yjf yjfVar = ((yjf[]) obj)[0];
                if (yjfVar != null) {
                    yjfVar.a(Boolean.FALSE);
                    return;
                }
                return;
            default:
                pm.J3(((dj9) obj).Y1.d);
                return;
        }
    }
}
