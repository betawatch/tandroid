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
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o39 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o39(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x015a  */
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
                ((geb) obj).f();
                return;
            case 1:
                int i = ProfileStoriesView.t0;
                bm.Z3((ProfileStoriesView) obj);
                return;
            case 2:
                try {
                    m59 m59Var = ((l59) obj).b;
                    if (m59Var.getParent() instanceof ViewGroup) {
                        ((ViewGroup) m59Var.getParent()).removeView(m59Var);
                    }
                    m59Var.R.run();
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 3:
                t59 t59Var = (t59) obj;
                t59Var.a = true;
                int i2 = njc.t0;
                int i3 = 0;
                boolean z2 = false;
                while (true) {
                    ArrayList arrayList = bna.u1;
                    if (i3 >= arrayList.size()) {
                        if (z2) {
                            return;
                        }
                        t59Var.a = false;
                        t59Var.a();
                        return;
                    }
                    ana anaVar = (ana) arrayList.get(i3);
                    if (!anaVar.c && SystemClock.elapsedRealtime() - anaVar.e >= 120000) {
                        anaVar.c = true;
                        ConnectionsManager.getInstance(i2).checkProxy(anaVar.a, new q59(anaVar, b2));
                        z2 = true;
                    }
                    i3++;
                }
                break;
            case 4:
                b bVar = (b) obj;
                try {
                    bna.h = SystemClock.elapsedRealtime();
                    sl4.f(a.b);
                    synchronized (FirebaseMessaging.class) {
                        firebaseMessaging = FirebaseMessaging.getInstance(sl4.c());
                    }
                    if (firebaseMessaging.d.r()) {
                        task = Tasks.forException(new IllegalStateException("API disabled. Please use {@link #register()} instead or enable this API by removing {@code <meta-data android:name=\"firebase_messaging_installation_id_enabled\" android:value=\"true\" />} from your app's manifest."));
                    } else {
                        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                        firebaseMessaging.g.execute(new di4(firebaseMessaging, taskCompletionSource, (byte) 7));
                        task = taskCompletionSource.getTask();
                    }
                    task.addOnCompleteListener(new mc8(bVar, (byte) 14));
                    return;
                } catch (Throwable th) {
                    mf4.g(th, true);
                    return;
                }
            case 5:
                ((tv0) obj).a(Boolean.FALSE);
                return;
            case 6:
                dv7.f(((i99) obj).a).k(dv7.H1, new Object[0]);
                return;
            case 7:
                ((RLottieNative) obj).d();
                return;
            case 8:
                nc9 nc9Var = (nc9) obj;
                nc9Var.y0 = null;
                nc9Var.g();
                mc9 mc9Var = nc9Var.h0;
                if (mc9Var != null) {
                    mc9Var.s();
                    return;
                }
                return;
            case 9:
                ((kc9) obj).I.a.setVisibility(4);
                return;
            case 10:
                ((wd9) obj).c.h3.O(true);
                return;
            case 11:
                ((vd9) obj).a();
                return;
            case 12:
                zd9 zd9Var = (zd9) ((lz0) obj).q;
                zd9Var.R = System.currentTimeMillis();
                zd9Var.S = 0L;
                zd9Var.s0 = true;
                ((gjb) zd9Var.a).a.K0.a(0L, true);
                zd9Var.invalidate();
                return;
            case 13:
                ((ty1) obj).a();
                return;
            case 14:
                be9 be9Var = (be9) obj;
                doc docVar = be9Var.n;
                if (docVar != null) {
                    boolean c0 = docVar.c0();
                    float S = be9Var.n.S() / be9Var.n.U();
                    float f = be9Var.s;
                    if (S < f) {
                        be9Var.n.p0((long) (f * r1.U()), false);
                    } else if (S > be9Var.w || (be9Var.d0 && !c0 && be9Var.x && be9Var.n.S() >= be9Var.n.U() - 50)) {
                        be9Var.setPlaying(false);
                        if (z) {
                            bm.g3(be9Var.y, 16L);
                        }
                        if (be9Var.d0) {
                            be9Var.i(true);
                        }
                    }
                    z = c0;
                    if (z) {
                    }
                    if (be9Var.d0) {
                    }
                }
                be9Var.invalidate();
                return;
            case 15:
                hf9 hf9Var = (hf9) obj;
                hf9Var.U1 = null;
                hf9Var.T1 = null;
                pg0 pg0Var = hf9Var.C1;
                if (pg0Var != null) {
                    Drawable current = pg0Var.getCurrent();
                    if (current instanceof TransitionDrawable) {
                        ((TransitionDrawable) current).resetTransition();
                    }
                }
                pg0 pg0Var2 = hf9Var.C1;
                if (pg0Var2 == null || !pg0Var2.isStateful()) {
                    return;
                }
                hf9Var.C1.setState(StateSet.NOTHING);
                return;
            case 16:
                ((qi9) ((va7) obj).b).E.a.m();
                return;
            case 17:
                ((i25) obj).a(new y7b());
                return;
            case 18:
                ((al9) obj).d.a(Boolean.TRUE);
                return;
            case 19:
                bm.H3(((rm9) obj).V1.d);
                return;
            case 20:
                ((ym9) obj).invalidate();
                return;
            case 21:
                d6c d6cVar = (d6c) obj;
                d6cVar.c = null;
                d6cVar.d = null;
                d6cVar.e = null;
                d6cVar.f = null;
                d6cVar.c(null);
                return;
            case 22:
                ((po9) obj).invalidateSelf();
                return;
            case 23:
                ((wo9) obj).c();
                return;
            case 24:
                tr9 tr9Var = (tr9) obj;
                bt9 bt9Var = tr9Var.e;
                if (bt9Var == null || !bt9Var.G()) {
                    tr9Var.w.k0();
                    return;
                }
                return;
            case 25:
                View view = ((zr9) obj).Y;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 26:
                View view2 = ((as9) obj).h;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 27:
                pd2 pd2Var = ((bt9) obj).F;
                if (pd2Var != null) {
                    pd2Var.g();
                    return;
                }
                return;
            case 28:
                at9 at9Var = (at9) obj;
                at9Var.K = null;
                if (at9Var.R == null) {
                    if (at9Var.N != null) {
                        at9Var.L = true;
                        View view3 = at9Var.T;
                        if (view3 != null) {
                            try {
                                view3.performHapticFeedback(0);
                            } catch (Exception unused) {
                            }
                        }
                        at9Var.g(at9Var.N, true);
                        fc6 fc6Var = at9Var.J;
                        if (fc6Var != null) {
                            fc6Var.e(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                at9Var.L = true;
                View view4 = at9Var.T;
                if (view4 != null) {
                    try {
                        view4.performHapticFeedback(0);
                    } catch (Exception unused2) {
                    }
                }
                as9 as9Var = at9Var.R;
                bt9 bt9Var2 = at9Var.a;
                vd2 vd2Var = bt9Var2.E;
                pd2 pd2Var2 = bt9Var2.F;
                as9Var.getClass();
                if (vd2Var == null || pd2Var2 == null) {
                    return;
                }
                pd2Var2.l0(vd2Var, as9Var.b);
                return;
            default:
                iu9 iu9Var = (iu9) obj;
                if (!iu9Var.h0 || iu9Var.l0() == iu9Var.l0) {
                    return;
                }
                iu9Var.r0("on screen, settled after start", true);
                return;
        }
    }
}
