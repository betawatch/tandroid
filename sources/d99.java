// default package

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
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d99 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d99(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e7  */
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
                ((e99) obj).c();
                return;
            case 1:
                ((u99) obj).a();
                return;
            case 2:
                r99 r99Var = (r99) obj;
                r99Var.f.add(r99Var.c);
                r99Var.a();
                return;
            case 3:
                Runnable[] runnableArr = (Runnable[]) obj;
                runnableArr[0].run();
                runnableArr[0] = null;
                return;
            case 4:
                ((oc9) obj).invalidate();
                return;
            case 5:
                pc9 pc9Var = (pc9) obj;
                if (pc9Var.getParent() instanceof oo9) {
                    ((oo9) pc9Var.getParent()).getOnItemClickListener().e(RecyclerView.U(pc9Var), pc9Var);
                    return;
                } else {
                    pc9Var.callOnClick();
                    return;
                }
            case 6:
                ((bpb) obj).f();
                return;
            case 7:
                int i = ProfileStoriesView.w0;
                an.c4((ProfileStoriesView) obj);
                return;
            case 8:
                try {
                    qe9 qe9Var = ((pe9) obj).b;
                    if (qe9Var.getParent() instanceof ViewGroup) {
                        ((ViewGroup) qe9Var.getParent()).removeView(qe9Var);
                    }
                    qe9Var.U.run();
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 9:
                xe9 xe9Var = (xe9) obj;
                xe9Var.a = true;
                int i2 = mfe.w0;
                int i3 = 0;
                boolean z2 = false;
                while (true) {
                    ArrayList arrayList = pxa.v1;
                    if (i3 >= arrayList.size()) {
                        if (z2) {
                            return;
                        }
                        xe9Var.a = false;
                        xe9Var.a();
                        return;
                    }
                    oxa oxaVar = (oxa) arrayList.get(i3);
                    if (!oxaVar.c && SystemClock.elapsedRealtime() - oxaVar.e >= 120000) {
                        oxaVar.c = true;
                        ConnectionsManager.getInstance(i2).checkProxy(oxaVar.a, new ue9(oxaVar, b2));
                        z2 = true;
                    }
                    i3++;
                }
                break;
            case 10:
                b bVar = (b) obj;
                try {
                    pxa.h = SystemClock.elapsedRealtime();
                    yq4.f(a.b);
                    synchronized (FirebaseMessaging.class) {
                        firebaseMessaging = FirebaseMessaging.getInstance(yq4.c());
                    }
                    if (firebaseMessaging.d.n()) {
                        task = Tasks.forException(new IllegalStateException("API disabled. Please use {@link #register()} instead or enable this API by removing {@code <meta-data android:name=\"firebase_messaging_installation_id_enabled\" android:value=\"true\" />} from your app's manifest."));
                    } else {
                        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                        firebaseMessaging.g.execute(new en4(firebaseMessaging, taskCompletionSource, (byte) 13));
                        task = taskCompletionSource.getTask();
                    }
                    task.addOnCompleteListener(new lf8(bVar, (byte) 20));
                    return;
                } catch (Throwable th) {
                    mk4.g(th, true);
                    return;
                }
            case 11:
                ((bx0) obj).a(Boolean.FALSE);
                return;
            case 12:
                e38.f(((pi9) obj).a).k(e38.H1, new Object[0]);
                return;
            case 13:
                ((RLottieNative) obj).d();
                return;
            case 14:
                vl9 vl9Var = (vl9) obj;
                vl9Var.B0 = null;
                vl9Var.g();
                ul9 ul9Var = vl9Var.k0;
                if (ul9Var != null) {
                    ul9Var.x0();
                    return;
                }
                return;
            case 15:
                ((sl9) obj).L.a.setVisibility(4);
                return;
            case 16:
                ((en9) obj).c.j3.O(true);
                return;
            case 17:
                ((dn9) obj).a();
                return;
            case 18:
                hn9 hn9Var = (hn9) ((t01) obj).q;
                hn9Var.U = System.currentTimeMillis();
                hn9Var.V = 0L;
                hn9Var.v0 = true;
                ((lub) hn9Var.a).a.N0.a(0L, true);
                hn9Var.invalidate();
                return;
            case 19:
                ((e02) obj).a();
                return;
            case 20:
                jn9 jn9Var = (jn9) obj;
                rle rleVar = jn9Var.n;
                if (rleVar != null) {
                    boolean c0 = rleVar.c0();
                    float S = jn9Var.n.S() / jn9Var.n.U();
                    float f = jn9Var.s;
                    if (S < f) {
                        jn9Var.n.p0((long) (f * r1.U()), false);
                    } else if (S > jn9Var.w || (jn9Var.g0 && !c0 && jn9Var.x && jn9Var.n.S() >= jn9Var.n.U() - 50)) {
                        jn9Var.setPlaying(false);
                        if (z) {
                            an.i3(jn9Var.y, 16L);
                        }
                        if (jn9Var.g0) {
                            jn9Var.i(true);
                        }
                    }
                    z = c0;
                    if (z) {
                    }
                    if (jn9Var.g0) {
                    }
                }
                jn9Var.invalidate();
                return;
            case 21:
                oo9 oo9Var = (oo9) obj;
                oo9Var.X1 = null;
                oo9Var.W1 = null;
                e4a e4aVar = oo9Var.F1;
                if (e4aVar != null) {
                    Drawable current = e4aVar.getCurrent();
                    if (current instanceof TransitionDrawable) {
                        ((TransitionDrawable) current).resetTransition();
                    }
                }
                e4a e4aVar2 = oo9Var.F1;
                if (e4aVar2 == null || !e4aVar2.isStateful()) {
                    return;
                }
                oo9Var.F1.setState(StateSet.NOTHING);
                return;
            case 22:
                ((xr9) ((ak7) obj).b).H.a.F();
                return;
            case 23:
                ((uu9) obj).z0();
                return;
            case 24:
                ((f85) obj).a(new wib());
                return;
            case 25:
                ((ju9) obj).d.a(Boolean.TRUE);
                return;
            case 26:
                qhe qheVar = ((qhe[]) obj)[0];
                if (qheVar != null) {
                    qheVar.a(Boolean.FALSE);
                    return;
                }
                return;
            case 27:
                an.J3(((cw9) obj).Y1.d);
                return;
            case 28:
                ((iw9) obj).invalidate();
                return;
            default:
                r1e r1eVar = (r1e) obj;
                r1eVar.d = null;
                r1eVar.e = null;
                r1eVar.f = null;
                r1eVar.g = null;
                r1eVar.g(null);
                return;
        }
    }
}
