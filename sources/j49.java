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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j49(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x015d  */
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
                ((rfb) obj).f();
                return;
            case 1:
                int i = ProfileStoriesView.t0;
                bm.Z3((ProfileStoriesView) obj);
                return;
            case 2:
                try {
                    h69 h69Var = ((g69) obj).b;
                    if (h69Var.getParent() instanceof ViewGroup) {
                        ((ViewGroup) h69Var.getParent()).removeView(h69Var);
                    }
                    h69Var.R.run();
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 3:
                o69 o69Var = (o69) obj;
                o69Var.a = true;
                int i2 = glc.t0;
                int i3 = 0;
                boolean z2 = false;
                while (true) {
                    ArrayList arrayList = hoa.v1;
                    if (i3 >= arrayList.size()) {
                        if (z2) {
                            return;
                        }
                        o69Var.a = false;
                        o69Var.a();
                        return;
                    }
                    goa goaVar = (goa) arrayList.get(i3);
                    if (!goaVar.c && SystemClock.elapsedRealtime() - goaVar.e >= 120000) {
                        goaVar.c = true;
                        ConnectionsManager.getInstance(i2).checkProxy(goaVar.a, new l69(goaVar, b2));
                        z2 = true;
                    }
                    i3++;
                }
                break;
            case 4:
                b bVar = (b) obj;
                try {
                    hoa.h = SystemClock.elapsedRealtime();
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
                    task.addOnCompleteListener(new jd8(bVar, (byte) 15));
                    return;
                } catch (Throwable th) {
                    cg4.g(th, true);
                    return;
                }
            case 5:
                ((tv0) obj).a(Boolean.FALSE);
                return;
            case 6:
                sv7.f(((ea9) obj).a).k(sv7.H1, new Object[0]);
                return;
            case 7:
                ((RLottieNative) obj).d();
                return;
            case 8:
                kd9 kd9Var = (kd9) obj;
                kd9Var.y0 = null;
                kd9Var.g();
                jd9 jd9Var = kd9Var.h0;
                if (jd9Var != null) {
                    jd9Var.u();
                    return;
                }
                return;
            case 9:
                ((hd9) obj).I.a.setVisibility(4);
                return;
            case 10:
                ((te9) obj).c.h3.O(true);
                return;
            case 11:
                ((se9) obj).a();
                return;
            case 12:
                we9 we9Var = (we9) ((lz0) obj).q;
                we9Var.R = System.currentTimeMillis();
                we9Var.S = 0L;
                we9Var.s0 = true;
                ((xkb) we9Var.a).a.K0.a(0L, true);
                we9Var.invalidate();
                return;
            case 13:
                ((py1) obj).a();
                return;
            case 14:
                ye9 ye9Var = (ye9) obj;
                vpc vpcVar = ye9Var.n;
                if (vpcVar != null) {
                    boolean c0 = vpcVar.c0();
                    float S = ye9Var.n.S() / ye9Var.n.U();
                    float f = ye9Var.s;
                    if (S < f) {
                        ye9Var.n.p0((long) (f * r1.U()), false);
                    } else if (S > ye9Var.w || (ye9Var.d0 && !c0 && ye9Var.x && ye9Var.n.S() >= ye9Var.n.U() - 50)) {
                        ye9Var.setPlaying(false);
                        if (z) {
                            bm.g3(ye9Var.y, 16L);
                        }
                        if (ye9Var.d0) {
                            ye9Var.i(true);
                        }
                    }
                    z = c0;
                    if (z) {
                    }
                    if (ye9Var.d0) {
                    }
                }
                ye9Var.invalidate();
                return;
            case 15:
                eg9 eg9Var = (eg9) obj;
                eg9Var.U1 = null;
                eg9Var.T1 = null;
                xv9 xv9Var = eg9Var.C1;
                if (xv9Var != null) {
                    Drawable current = xv9Var.getCurrent();
                    if (current instanceof TransitionDrawable) {
                        ((TransitionDrawable) current).resetTransition();
                    }
                }
                xv9 xv9Var2 = eg9Var.C1;
                if (xv9Var2 == null || !xv9Var2.isStateful()) {
                    return;
                }
                eg9Var.C1.setState(StateSet.NOTHING);
                return;
            case 16:
                ((nj9) ((hd7) obj).b).E.a.s();
                return;
            case 17:
                ((y25) obj).a(new k9b());
                return;
            case 18:
                ((yl9) obj).d.a(Boolean.TRUE);
                return;
            case 19:
                zmc zmcVar = ((zmc[]) obj)[0];
                if (zmcVar != null) {
                    zmcVar.a(Boolean.FALSE);
                    return;
                }
                return;
            case 20:
                bm.H3(((rn9) obj).V1.d);
                return;
            case 21:
                ((yn9) obj).invalidate();
                return;
            case 22:
                z7c z7cVar = (z7c) obj;
                z7cVar.c = null;
                z7cVar.d = null;
                z7cVar.e = null;
                z7cVar.f = null;
                z7cVar.c(null);
                return;
            case 23:
                ((rp9) obj).invalidateSelf();
                return;
            case 24:
                ((yp9) obj).c();
                return;
            case 25:
                vs9 vs9Var = (vs9) obj;
                du9 du9Var = vs9Var.e;
                if (du9Var == null || !du9Var.G()) {
                    vs9Var.w.k0();
                    return;
                }
                return;
            case 26:
                View view = ((bt9) obj).Y;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 27:
                View view2 = ((ct9) obj).h;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 28:
                sd2 sd2Var = ((du9) obj).F;
                if (sd2Var != null) {
                    sd2Var.q();
                    return;
                }
                return;
            default:
                cu9 cu9Var = (cu9) obj;
                cu9Var.K = null;
                if (cu9Var.R == null) {
                    if (cu9Var.N != null) {
                        cu9Var.L = true;
                        View view3 = cu9Var.T;
                        if (view3 != null) {
                            try {
                                view3.performHapticFeedback(0);
                            } catch (Exception unused) {
                            }
                        }
                        cu9Var.g(cu9Var.N, true);
                        dd6 dd6Var = cu9Var.J;
                        if (dd6Var != null) {
                            dd6Var.e(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                cu9Var.L = true;
                View view4 = cu9Var.T;
                if (view4 != null) {
                    try {
                        view4.performHapticFeedback(0);
                    } catch (Exception unused2) {
                    }
                }
                ct9 ct9Var = cu9Var.R;
                du9 du9Var2 = cu9Var.a;
                yd2 yd2Var = du9Var2.E;
                sd2 sd2Var2 = du9Var2.F;
                ct9Var.getClass();
                if (yd2Var == null || sd2Var2 == null) {
                    return;
                }
                sd2Var2.x0(yd2Var, ct9Var.b);
                return;
        }
    }
}
