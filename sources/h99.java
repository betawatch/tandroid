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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h99 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h99(Object obj, byte b) {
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
                ((i99) obj).c();
                return;
            case 1:
                ((y99) obj).a();
                return;
            case 2:
                v99 v99Var = (v99) obj;
                v99Var.f.add(v99Var.c);
                v99Var.a();
                return;
            case 3:
                Runnable[] runnableArr = (Runnable[]) obj;
                runnableArr[0].run();
                runnableArr[0] = null;
                return;
            case 4:
                ((sc9) obj).invalidate();
                return;
            case 5:
                tc9 tc9Var = (tc9) obj;
                if (tc9Var.getParent() instanceof uo9) {
                    ((uo9) tc9Var.getParent()).getOnItemClickListener().d(RecyclerView.U(tc9Var), tc9Var);
                    return;
                } else {
                    tc9Var.callOnClick();
                    return;
                }
            case 6:
                ((ipb) obj).f();
                return;
            case 7:
                int i = ProfileStoriesView.w0;
                cn.b4((ProfileStoriesView) obj);
                return;
            case 8:
                try {
                    te9 te9Var = ((se9) obj).b;
                    if (te9Var.getParent() instanceof ViewGroup) {
                        ((ViewGroup) te9Var.getParent()).removeView(te9Var);
                    }
                    te9Var.U.run();
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 9:
                af9 af9Var = (af9) obj;
                af9Var.a = true;
                int i2 = hwc.w0;
                int i3 = 0;
                boolean z2 = false;
                while (true) {
                    ArrayList arrayList = yxa.v1;
                    if (i3 >= arrayList.size()) {
                        if (z2) {
                            return;
                        }
                        af9Var.a = false;
                        af9Var.a();
                        return;
                    }
                    xxa xxaVar = (xxa) arrayList.get(i3);
                    if (!xxaVar.c && SystemClock.elapsedRealtime() - xxaVar.e >= 120000) {
                        xxaVar.c = true;
                        ConnectionsManager.getInstance(i2).checkProxy(xxaVar.a, new xe9(xxaVar, b2));
                        z2 = true;
                    }
                    i3++;
                }
                break;
            case 10:
                b bVar = (b) obj;
                try {
                    yxa.h = SystemClock.elapsedRealtime();
                    hr4.f(a.b);
                    synchronized (FirebaseMessaging.class) {
                        firebaseMessaging = FirebaseMessaging.getInstance(hr4.c());
                    }
                    if (firebaseMessaging.d.r()) {
                        task = Tasks.forException(new IllegalStateException("API disabled. Please use {@link #register()} instead or enable this API by removing {@code <meta-data android:name=\"firebase_messaging_installation_id_enabled\" android:value=\"true\" />} from your app's manifest."));
                    } else {
                        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                        firebaseMessaging.g.execute(new ln4(firebaseMessaging, taskCompletionSource, (byte) 13));
                        task = taskCompletionSource.getTask();
                    }
                    task.addOnCompleteListener(new qf8(bVar, (byte) 20));
                    return;
                } catch (Throwable th) {
                    tk4.g(th, true);
                    return;
                }
            case 11:
                ((gx0) obj).a(Boolean.FALSE);
                return;
            case 12:
                j38.f(((vi9) obj).a).k(j38.H1, new Object[0]);
                return;
            case 13:
                ((RLottieNative) obj).d();
                return;
            case 14:
                bm9 bm9Var = (bm9) obj;
                bm9Var.B0 = null;
                bm9Var.g();
                am9 am9Var = bm9Var.k0;
                if (am9Var != null) {
                    am9Var.M();
                    return;
                }
                return;
            case 15:
                ((yl9) obj).L.a.setVisibility(4);
                return;
            case 16:
                ((kn9) obj).c.j3.O(true);
                return;
            case 17:
                ((jn9) obj).a();
                return;
            case 18:
                nn9 nn9Var = (nn9) ((z01) obj).q;
                nn9Var.U = System.currentTimeMillis();
                nn9Var.V = 0L;
                nn9Var.v0 = true;
                ((sub) nn9Var.a).a.N0.a(0L, true);
                nn9Var.invalidate();
                return;
            case 19:
                ((l02) obj).a();
                return;
            case 20:
                pn9 pn9Var = (pn9) obj;
                m2d m2dVar = pn9Var.n;
                if (m2dVar != null) {
                    boolean c0 = m2dVar.c0();
                    float S = pn9Var.n.S() / pn9Var.n.U();
                    float f = pn9Var.s;
                    if (S < f) {
                        pn9Var.n.p0((long) (f * r1.U()), false);
                    } else if (S > pn9Var.w || (pn9Var.g0 && !c0 && pn9Var.x && pn9Var.n.S() >= pn9Var.n.U() - 50)) {
                        pn9Var.setPlaying(false);
                        if (z) {
                            cn.h3(pn9Var.y, 16L);
                        }
                        if (pn9Var.g0) {
                            pn9Var.i(true);
                        }
                    }
                    z = c0;
                    if (z) {
                    }
                    if (pn9Var.g0) {
                    }
                }
                pn9Var.invalidate();
                return;
            case 21:
                uo9 uo9Var = (uo9) obj;
                uo9Var.X1 = null;
                uo9Var.W1 = null;
                l4a l4aVar = uo9Var.F1;
                if (l4aVar != null) {
                    Drawable current = l4aVar.getCurrent();
                    if (current instanceof TransitionDrawable) {
                        ((TransitionDrawable) current).resetTransition();
                    }
                }
                l4a l4aVar2 = uo9Var.F1;
                if (l4aVar2 == null || !l4aVar2.isStateful()) {
                    return;
                }
                uo9Var.F1.setState(StateSet.NOTHING);
                return;
            case 22:
                ((ds9) ((kk7) obj).b).H.a.B();
                return;
            case 23:
                ((zu9) obj).C0();
                return;
            case 24:
                ((k85) obj).a(new djb());
                return;
            case 25:
                ((pu9) obj).d.a(Boolean.TRUE);
                return;
            case 26:
                kyc kycVar = ((kyc[]) obj)[0];
                if (kycVar != null) {
                    kycVar.a(Boolean.FALSE);
                    return;
                }
                return;
            case 27:
                cn.I3(((jw9) obj).Y1.d);
                return;
            case 28:
                ((pw9) obj).invalidate();
                return;
            default:
                oic oicVar = (oic) obj;
                oicVar.d = null;
                oicVar.e = null;
                oicVar.f = null;
                oicVar.g = null;
                oicVar.g(null);
                return;
        }
    }
}
