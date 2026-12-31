// default package

import android.content.SharedPreferences;
import android.os.Debug;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.utils.twidget.WidgetEngineService;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class doa implements Runnable {
    public final /* synthetic */ byte a;

    public /* synthetic */ doa(byte b) {
        this.a = b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e j0;
        int i = 0;
        switch (this.a) {
            case 0:
                hoa.t();
                return;
            case 1:
                for (int i2 = 0; i2 < 4; i2++) {
                    hoa hoaVar = hoa.a0[i2];
                    if (hoaVar != null && hoaVar.getUserConfig().o()) {
                        hoaVar.v("sim event: " + w4.q(a.b));
                        if (hoaVar.R.f()) {
                            if (hoaVar.W != null) {
                                Utilities.d.a(hoaVar.W);
                            }
                            hoaVar.W = new coa(hoaVar, (byte) 6);
                            Utilities.d.c(hoaVar.W, 5000L);
                        }
                        if (hoaVar.r()) {
                            hoaVar.E(5000L, "subscription_changed", false);
                        } else if (!hoaVar.s()) {
                            Utilities.d.c(new coa(hoaVar, (byte) 7), 5000L);
                        }
                    }
                }
                return;
            case 2:
                return;
            case 3:
                e T = LaunchActivity.T();
                if ((T instanceof hrf) && (j0 = ((hrf) T).j0()) != null) {
                    T = j0;
                }
                c41 Q = (T != null ? j41.b0(T) : j41.Y()).Q(R.raw.ic_delete, 36, rf6.M0(2131750094, null));
                Q.u = true;
                Q.j();
                return;
            case 4:
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    wzf wzfVar = new wzf();
                    o2g o2gVar = wzfVar.r0;
                    if (o2gVar != null) {
                        o2gVar.b(false);
                    }
                    if (wzfVar.o0) {
                        wzfVar.Q0 = false;
                        wzfVar.n0 = 1;
                        tr1 tr1Var = wzfVar.A0;
                        if (tr1Var != null) {
                            tr1Var.setPosition(1);
                        }
                    } else {
                        wzfVar.Q0 = true;
                    }
                    T2.presentFragment(wzfVar);
                    return;
                }
                return;
            case 5:
                dy0.H.a();
                return;
            case 6:
                e T3 = LaunchActivity.T();
                if (T3 != null) {
                    T3.presentFragment(new n2b());
                    return;
                }
                return;
            case 7:
                ws7.f(zhf.w0).m(ws7.y3, new Object[0]);
                return;
            case 8:
                gg7.g1().edit().putInt("storydualhint", gg7.g1().getInt("storydualhint", 0) + 1).apply();
                return;
            case 9:
                ijb.x = null;
                return;
            case 10:
                SharedPreferences.Editor edit = gg7.g1().edit();
                jue.f = Boolean.TRUE;
                edit.putBoolean("nothanos", true).apply();
                return;
            case 11:
                SharedPreferences.Editor edit2 = gg7.g1().edit();
                jue.f = Boolean.TRUE;
                edit2.putBoolean("nothanos", true).apply();
                return;
            case 12:
                ave.N = false;
                ave.B(false);
                return;
            case 13:
                k9f.X = null;
                HashMap hashMap = k9f.W;
                ArrayList arrayList = new ArrayList(hashMap.values());
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    k9f.B((z77) obj);
                }
                hashMap.clear();
                return;
            case 14:
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    return;
                }
                return;
            case 15:
                duf.b();
                return;
            case 16:
                euf.b();
                return;
            case 17:
                VoIPPreNotificationService.lambda$dismiss$5();
                return;
            case 18:
                VoIPService.lambda$startConferenceGroupCall$38();
                return;
            case 19:
                VoIPService.lambda$startOutgoingCall$6();
                return;
            case 20:
                VoIPService.lambda$startGroupCall$27();
                return;
            case 21:
                VoIPService.lambda$onDestroy$94();
                return;
            case 22:
                VoIPService.lambda$configureDeviceForCall$107();
                return;
            case 23:
                VoIPService.lambda$acceptIncomingCall$97();
                return;
            case 24:
                PhotoViewer.q0().A(false, false);
                return;
            case 25:
                return;
            case 26:
                break;
            case 27:
                q9g.i();
                return;
            default:
                if (z.a()) {
                    q9g.f.clear();
                    Iterator it = q9g.a.values().iterator();
                    while (it.hasNext()) {
                        w9g w9gVar = ((n9g) it.next()).v;
                        if (w9gVar != null && w9gVar.e != null) {
                            w9gVar.n();
                        }
                    }
                    return;
                }
                return;
        }
        while (true) {
            try {
                synchronized (lrg.a) {
                    while (lrg.b == 0) {
                        lrg.a.wait();
                    }
                }
                long nativeHeapAllocatedSize = Debug.getNativeHeapAllocatedSize();
                if (nativeHeapAllocatedSize > 419430400) {
                    Log.e("WidgetEngine", "native heap " + (nativeHeapAllocatedSize >> 20) + " MB, over 400 MB: the engine stops");
                    WidgetEngineService.exitNow(1);
                }
                Thread.sleep(500L);
            } catch (InterruptedException unused) {
                return;
            }
        }
    }

    public /* synthetic */ doa(Object obj, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }
}
