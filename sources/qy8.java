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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qy8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qy8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c9  */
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
                ry8 ry8Var = (ry8) obj;
                ry8Var.G.getNotificationCenter().j(ry8Var.F);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) ((u6a) obj).c;
                if (profileActivity.C5 != 1.0f) {
                    ye5 ye5Var = profileActivity.r0;
                    while (ye5Var.H0.k(i) != ye5Var.getRealCount() - 1) {
                        i++;
                    }
                    ye5Var.x(i, true);
                    return;
                }
                return;
            case 2:
                ProfileActivity profileActivity2 = ((qz8) obj).b;
                RectF rectF = ProfileActivity.o7;
                profileActivity2.getMessagesController().y5(profileActivity2.h1, 0, true, new lq2(profileActivity2, true, b2));
                return;
            case 3:
                ((k09) obj).c();
                return;
            case 4:
                ((a19) obj).a();
                return;
            case 5:
                x09 x09Var = (x09) obj;
                x09Var.f.add(x09Var.c);
                x09Var.a();
                return;
            case 6:
                Runnable[] runnableArr = (Runnable[]) obj;
                runnableArr[0].run();
                runnableArr[0] = null;
                return;
            case 7:
                ((s39) obj).invalidate();
                return;
            case 8:
                t39 t39Var = (t39) obj;
                if (t39Var.getParent() instanceof kf9) {
                    ((kf9) t39Var.getParent()).getOnItemClickListener().f(RecyclerView.U(t39Var), t39Var);
                    return;
                } else {
                    t39Var.callOnClick();
                    return;
                }
            case 9:
                ((sdb) obj).f();
                return;
            case 10:
                int i2 = ProfileStoriesView.w0;
                nm.c4((ProfileStoriesView) obj);
                return;
            case 11:
                try {
                    q59 q59Var = ((p59) obj).b;
                    if (q59Var.getParent() instanceof ViewGroup) {
                        ((ViewGroup) q59Var.getParent()).removeView(q59Var);
                    }
                    q59Var.U.run();
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 12:
                x59 x59Var = (x59) obj;
                x59Var.a = true;
                int i3 = b6f.w0;
                int i4 = 0;
                boolean z = false;
                while (true) {
                    ArrayList arrayList = fna.v1;
                    if (i4 >= arrayList.size()) {
                        if (z) {
                            return;
                        }
                        x59Var.a = false;
                        x59Var.a();
                        return;
                    }
                    ena enaVar = (ena) arrayList.get(i4);
                    if (!enaVar.c && SystemClock.elapsedRealtime() - enaVar.e >= 120000) {
                        enaVar.c = true;
                        ConnectionsManager.getInstance(i3).checkProxy(enaVar.a, new u59(enaVar, b2));
                        z = true;
                    }
                    i4++;
                    z = z;
                }
                break;
            case 13:
                b bVar = (b) obj;
                try {
                    fna.h = SystemClock.elapsedRealtime();
                    dn4.f(a.b);
                    synchronized (FirebaseMessaging.class) {
                        firebaseMessaging = FirebaseMessaging.getInstance(dn4.c());
                    }
                    if (firebaseMessaging.d.t()) {
                        task = Tasks.forException(new IllegalStateException("API disabled. Please use {@link #register()} instead or enable this API by removing {@code <meta-data android:name=\"firebase_messaging_installation_id_enabled\" android:value=\"true\" />} from your app's manifest."));
                    } else {
                        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                        firebaseMessaging.g.execute(new mj4(firebaseMessaging, taskCompletionSource, (byte) 13));
                        task = taskCompletionSource.getTask();
                    }
                    task.addOnCompleteListener(new q78(bVar, (byte) 20));
                    return;
                } catch (Throwable th) {
                    tg4.g(th, true);
                    return;
                }
            case 14:
                ((bw0) obj).a(Boolean.FALSE);
                return;
            case 15:
                yv7.f(((q99) obj).a).k(yv7.H1, new Object[0]);
                return;
            case 16:
                ((RLottieNative) obj).d();
                return;
            case 17:
                vc9 vc9Var = (vc9) obj;
                vc9Var.B0 = null;
                vc9Var.g();
                uc9 uc9Var = vc9Var.k0;
                if (uc9Var != null) {
                    uc9Var.b0();
                    return;
                }
                return;
            case 18:
                ((sc9) obj).L.a.setVisibility(4);
                return;
            case 19:
                ((ae9) obj).c.j3.O(true);
                return;
            case 20:
                ((zd9) obj).a();
                return;
            case 21:
                de9 de9Var = (de9) ((tz0) obj).q;
                de9Var.U = System.currentTimeMillis();
                de9Var.V = 0L;
                de9Var.v0 = true;
                ((xib) de9Var.a).a.N0.a(0L, true);
                de9Var.invalidate();
                return;
            case 22:
                ((jy1) obj).a();
                return;
            case 23:
                fe9 fe9Var = (fe9) obj;
                ccf ccfVar = fe9Var.n;
                if (ccfVar != null) {
                    boolean c0 = ccfVar.c0();
                    float S = fe9Var.n.S() / fe9Var.n.U();
                    float f = fe9Var.s;
                    if (S < f) {
                        fe9Var.n.p0((long) (f * r1.U()), false);
                    } else if (S > fe9Var.w || (fe9Var.g0 && !c0 && fe9Var.x && fe9Var.n.S() >= fe9Var.n.U() - 50)) {
                        fe9Var.setPlaying(false);
                        if (i != 0) {
                            nm.i3(fe9Var.y, 16L);
                        }
                        if (fe9Var.g0) {
                            fe9Var.i(true);
                        }
                    }
                    i = c0 ? 1 : 0;
                    if (i != 0) {
                    }
                    if (fe9Var.g0) {
                    }
                }
                fe9Var.invalidate();
                return;
            case 24:
                kf9 kf9Var = (kf9) obj;
                kf9Var.X1 = null;
                kf9Var.W1 = null;
                wu9 wu9Var = kf9Var.F1;
                if (wu9Var != null) {
                    Drawable current = wu9Var.getCurrent();
                    if (current instanceof TransitionDrawable) {
                        ((TransitionDrawable) current).resetTransition();
                    }
                }
                wu9 wu9Var2 = kf9Var.F1;
                if (wu9Var2 == null || !wu9Var2.isStateful()) {
                    return;
                }
                kf9Var.F1.setState(StateSet.NOTHING);
                return;
            case 25:
                ((si9) ((bv6) obj).b).H.a.C();
                return;
            case 26:
                ((ol9) obj).z0();
                return;
            case 27:
                ((d45) obj).a(new s7b());
                return;
            case 28:
                ((dl9) obj).d.a(Boolean.TRUE);
                return;
            default:
                d8f d8fVar = ((d8f[]) obj)[0];
                if (d8fVar != null) {
                    d8fVar.a(Boolean.FALSE);
                    return;
                }
                return;
        }
    }
}
