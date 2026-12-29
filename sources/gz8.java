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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class gz8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gz8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b3  */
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
                RectF rectF = ProfileActivity.o7;
                ((d09) obj).a(0);
                return;
            case 1:
                e09 e09Var = (e09) obj;
                e09Var.a1(e09Var.getTabProgress());
                return;
            case 2:
                i09 i09Var = (i09) obj;
                i09Var.G.getNotificationCenter().j(i09Var.F);
                return;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) ((p8a) obj).c;
                if (profileActivity.C5 != 1.0f) {
                    af5 af5Var = profileActivity.r0;
                    while (af5Var.H0.k(i) != af5Var.getRealCount() - 1) {
                        i++;
                    }
                    af5Var.x(i, true);
                    return;
                }
                return;
            case 4:
                ProfileActivity profileActivity2 = ((h19) obj).b;
                RectF rectF2 = ProfileActivity.o7;
                profileActivity2.getMessagesController().w5(profileActivity2.h1, 0, true, new mq2(profileActivity2, true, b2));
                return;
            case 5:
                ((b29) obj).c();
                return;
            case 6:
                ((r29) obj).a();
                return;
            case 7:
                o29 o29Var = (o29) obj;
                o29Var.f.add(o29Var.c);
                o29Var.a();
                return;
            case 8:
                Runnable[] runnableArr = (Runnable[]) obj;
                runnableArr[0].run();
                runnableArr[0] = null;
                return;
            case 9:
                ((k59) obj).invalidate();
                return;
            case 10:
                l59 l59Var = (l59) obj;
                if (l59Var.getParent() instanceof ch9) {
                    ((ch9) l59Var.getParent()).getOnItemClickListener().f(RecyclerView.U(l59Var), l59Var);
                    return;
                } else {
                    l59Var.callOnClick();
                    return;
                }
            case 11:
                ((lfb) obj).f();
                return;
            case 12:
                int i2 = ProfileStoriesView.w0;
                nm.c4((ProfileStoriesView) obj);
                return;
            case 13:
                try {
                    i79 i79Var = ((h79) obj).b;
                    if (i79Var.getParent() instanceof ViewGroup) {
                        ((ViewGroup) i79Var.getParent()).removeView(i79Var);
                    }
                    i79Var.U.run();
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 14:
                q79 q79Var = (q79) obj;
                q79Var.a = true;
                int i3 = t9f.w0;
                int i4 = 0;
                boolean z = false;
                while (true) {
                    ArrayList arrayList = apa.v1;
                    if (i4 >= arrayList.size()) {
                        if (z) {
                            return;
                        }
                        q79Var.a = false;
                        q79Var.a();
                        return;
                    }
                    zoa zoaVar = (zoa) arrayList.get(i4);
                    if (!zoaVar.c && SystemClock.elapsedRealtime() - zoaVar.e >= 120000) {
                        zoaVar.c = true;
                        ConnectionsManager.getInstance(i3).checkProxy(zoaVar.a, new m79(zoaVar, b2));
                        z = true;
                    }
                    i4++;
                    z = z;
                }
                break;
            case 15:
                b bVar = (b) obj;
                try {
                    apa.h = SystemClock.elapsedRealtime();
                    en4.f(a.b);
                    synchronized (FirebaseMessaging.class) {
                        firebaseMessaging = FirebaseMessaging.getInstance(en4.c());
                    }
                    if (firebaseMessaging.d.t()) {
                        task = Tasks.forException(new IllegalStateException("API disabled. Please use {@link #register()} instead or enable this API by removing {@code <meta-data android:name=\"firebase_messaging_installation_id_enabled\" android:value=\"true\" />} from your app's manifest."));
                    } else {
                        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                        firebaseMessaging.g.execute(new nj4(firebaseMessaging, taskCompletionSource, (byte) 13));
                        task = taskCompletionSource.getTask();
                    }
                    task.addOnCompleteListener(new s98(bVar, (byte) 19));
                    return;
                } catch (Throwable th) {
                    ug4.g(th, true);
                    return;
                }
            case 16:
                ((bw0) obj).a(Boolean.FALSE);
                return;
            case 17:
                ex7.f(((jb9) obj).a).k(ex7.H1, new Object[0]);
                return;
            case 18:
                ((RLottieNative) obj).d();
                return;
            case 19:
                ne9 ne9Var = (ne9) obj;
                ne9Var.B0 = null;
                ne9Var.g();
                me9 me9Var = ne9Var.k0;
                if (me9Var != null) {
                    me9Var.b0();
                    return;
                }
                return;
            case 20:
                ((ke9) obj).L.a.setVisibility(4);
                return;
            case 21:
                ((sf9) obj).c.j3.O(true);
                return;
            case 22:
                ((rf9) obj).a();
                return;
            case 23:
                vf9 vf9Var = (vf9) ((tz0) obj).q;
                vf9Var.U = System.currentTimeMillis();
                vf9Var.V = 0L;
                vf9Var.v0 = true;
                ((skb) vf9Var.a).a.N0.a(0L, true);
                vf9Var.invalidate();
                return;
            case 24:
                ((ky1) obj).a();
                return;
            case 25:
                xf9 xf9Var = (xf9) obj;
                yff yffVar = xf9Var.n;
                if (yffVar != null) {
                    boolean c0 = yffVar.c0();
                    float S = xf9Var.n.S() / xf9Var.n.U();
                    float f = xf9Var.s;
                    if (S < f) {
                        xf9Var.n.p0((long) (f * r1.U()), false);
                    } else if (S > xf9Var.w || (xf9Var.g0 && !c0 && xf9Var.x && xf9Var.n.S() >= xf9Var.n.U() - 50)) {
                        xf9Var.setPlaying(false);
                        if (i != 0) {
                            nm.i3(xf9Var.y, 16L);
                        }
                        if (xf9Var.g0) {
                            xf9Var.i(true);
                        }
                    }
                    i = c0 ? 1 : 0;
                    if (i != 0) {
                    }
                    if (xf9Var.g0) {
                    }
                }
                xf9Var.invalidate();
                return;
            case 26:
                ch9 ch9Var = (ch9) obj;
                ch9Var.X1 = null;
                ch9Var.W1 = null;
                qw9 qw9Var = ch9Var.F1;
                if (qw9Var != null) {
                    Drawable current = qw9Var.getCurrent();
                    if (current instanceof TransitionDrawable) {
                        ((TransitionDrawable) current).resetTransition();
                    }
                }
                qw9 qw9Var2 = ch9Var.F1;
                if (qw9Var2 == null || !qw9Var2.isStateful()) {
                    return;
                }
                ch9Var.F1.setState(StateSet.NOTHING);
                return;
            case 27:
                ((kk9) ((hw6) obj).b).H.a.C();
                return;
            case 28:
                ((hn9) obj).y0();
                return;
            default:
                ((e45) obj).a(new l9b());
                return;
        }
    }
}
