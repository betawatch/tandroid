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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e89 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e89(Object obj, byte b) {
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
                ((f89) obj).c();
                return;
            case 1:
                ((v89) obj).a();
                return;
            case 2:
                s89 s89Var = (s89) obj;
                s89Var.f.add(s89Var.c);
                s89Var.a();
                return;
            case 3:
                Runnable[] runnableArr = (Runnable[]) obj;
                runnableArr[0].run();
                runnableArr[0] = null;
                return;
            case 4:
                ((pb9) obj).invalidate();
                return;
            case 5:
                qb9 qb9Var = (qb9) obj;
                if (qb9Var.getParent() instanceof pn9) {
                    ((pn9) qb9Var.getParent()).getOnItemClickListener().e(RecyclerView.U(qb9Var), qb9Var);
                    return;
                } else {
                    qb9Var.callOnClick();
                    return;
                }
            case 6:
                ((cob) obj).f();
                return;
            case 7:
                int i = ProfileStoriesView.w0;
                an.c4((ProfileStoriesView) obj);
                return;
            case 8:
                try {
                    qd9 qd9Var = ((pd9) obj).b;
                    if (qd9Var.getParent() instanceof ViewGroup) {
                        ((ViewGroup) qd9Var.getParent()).removeView(qd9Var);
                    }
                    qd9Var.U.run();
                    return;
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
            case 9:
                xd9 xd9Var = (xd9) obj;
                xd9Var.a = true;
                int i2 = aee.w0;
                int i3 = 0;
                boolean z2 = false;
                while (true) {
                    ArrayList arrayList = pwa.v1;
                    if (i3 >= arrayList.size()) {
                        if (z2) {
                            return;
                        }
                        xd9Var.a = false;
                        xd9Var.a();
                        return;
                    }
                    owa owaVar = (owa) arrayList.get(i3);
                    if (!owaVar.c && SystemClock.elapsedRealtime() - owaVar.e >= 120000) {
                        owaVar.c = true;
                        ConnectionsManager.getInstance(i2).checkProxy(owaVar.a, new ud9(owaVar, b2));
                        z2 = true;
                    }
                    i3++;
                }
                break;
            case 10:
                b bVar = (b) obj;
                try {
                    pwa.h = SystemClock.elapsedRealtime();
                    xq4.f(a.b);
                    synchronized (FirebaseMessaging.class) {
                        firebaseMessaging = FirebaseMessaging.getInstance(xq4.c());
                    }
                    if (firebaseMessaging.d.n()) {
                        task = Tasks.forException(new IllegalStateException("API disabled. Please use {@link #register()} instead or enable this API by removing {@code <meta-data android:name=\"firebase_messaging_installation_id_enabled\" android:value=\"true\" />} from your app's manifest."));
                    } else {
                        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                        firebaseMessaging.g.execute(new dn4(firebaseMessaging, taskCompletionSource, (byte) 13));
                        task = taskCompletionSource.getTask();
                    }
                    task.addOnCompleteListener(new le8(bVar, (byte) 20));
                    return;
                } catch (Throwable th) {
                    lk4.g(th, true);
                    return;
                }
            case 11:
                ((bx0) obj).a(Boolean.FALSE);
                return;
            case 12:
                q28.f(((qh9) obj).a).k(q28.H1, new Object[0]);
                return;
            case 13:
                ((RLottieNative) obj).d();
                return;
            case 14:
                wk9 wk9Var = (wk9) obj;
                wk9Var.B0 = null;
                wk9Var.g();
                vk9 vk9Var = wk9Var.k0;
                if (vk9Var != null) {
                    vk9Var.w0();
                    return;
                }
                return;
            case 15:
                ((tk9) obj).L.a.setVisibility(4);
                return;
            case 16:
                ((fm9) obj).c.j3.O(true);
                return;
            case 17:
                ((em9) obj).a();
                return;
            case 18:
                im9 im9Var = (im9) ((t01) obj).q;
                im9Var.U = System.currentTimeMillis();
                im9Var.V = 0L;
                im9Var.v0 = true;
                ((mtb) im9Var.a).a.N0.a(0L, true);
                im9Var.invalidate();
                return;
            case 19:
                ((d02) obj).a();
                return;
            case 20:
                km9 km9Var = (km9) obj;
                cke ckeVar = km9Var.n;
                if (ckeVar != null) {
                    boolean c0 = ckeVar.c0();
                    float S = km9Var.n.S() / km9Var.n.U();
                    float f = km9Var.s;
                    if (S < f) {
                        km9Var.n.p0((long) (f * r1.U()), false);
                    } else if (S > km9Var.w || (km9Var.g0 && !c0 && km9Var.x && km9Var.n.S() >= km9Var.n.U() - 50)) {
                        km9Var.setPlaying(false);
                        if (z) {
                            an.i3(km9Var.y, 16L);
                        }
                        if (km9Var.g0) {
                            km9Var.i(true);
                        }
                    }
                    z = c0;
                    if (z) {
                    }
                    if (km9Var.g0) {
                    }
                }
                km9Var.invalidate();
                return;
            case 21:
                pn9 pn9Var = (pn9) obj;
                pn9Var.X1 = null;
                pn9Var.W1 = null;
                f3a f3aVar = pn9Var.F1;
                if (f3aVar != null) {
                    Drawable current = f3aVar.getCurrent();
                    if (current instanceof TransitionDrawable) {
                        ((TransitionDrawable) current).resetTransition();
                    }
                }
                f3a f3aVar2 = pn9Var.F1;
                if (f3aVar2 == null || !f3aVar2.isStateful()) {
                    return;
                }
                pn9Var.F1.setState(StateSet.NOTHING);
                return;
            case 22:
                ((yq9) ((mj7) obj).b).H.a.F();
                return;
            case 23:
                ((vt9) obj).z0();
                return;
            case 24:
                ((e85) obj).a(new xhb());
                return;
            case 25:
                ((kt9) obj).d.a(Boolean.TRUE);
                return;
            case 26:
                ege egeVar = ((ege[]) obj)[0];
                if (egeVar != null) {
                    egeVar.a(Boolean.FALSE);
                    return;
                }
                return;
            case 27:
                an.J3(((dv9) obj).Y1.d);
                return;
            case 28:
                ((jv9) obj).invalidate();
                return;
            default:
                f0e f0eVar = (f0e) obj;
                f0eVar.d = null;
                f0eVar.e = null;
                f0eVar.f = null;
                f0eVar.g = null;
                f0eVar.g(null);
                return;
        }
    }
}
