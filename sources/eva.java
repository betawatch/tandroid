// default package

import android.content.SharedPreferences;
import android.os.Debug;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.utils.twidget.WidgetEngineService;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class eva implements Runnable {
    public final /* synthetic */ byte a;

    public /* synthetic */ eva(byte b) {
        this.a = b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e c0;
        int i = 0;
        switch (this.a) {
            case 0:
                return;
            case 1:
                e S = LaunchActivity.S();
                if (S != null) {
                    wyc wycVar = new wyc();
                    o1d o1dVar = wycVar.o0;
                    if (o1dVar != null) {
                        o1dVar.b(false);
                    }
                    if (wycVar.l0) {
                        wycVar.N0 = false;
                        wycVar.k0 = 1;
                        os1 os1Var = wycVar.x0;
                        if (os1Var != null) {
                            os1Var.setPosition(1);
                        }
                    } else {
                        wycVar.N0 = true;
                    }
                    S.presentFragment(wycVar);
                    return;
                }
                return;
            case 2:
                e S2 = LaunchActivity.S();
                if ((S2 instanceof fqc) && (c0 = ((fqc) S2).c0()) != null) {
                    S2 = c0;
                }
                z31 Q = (S2 != null ? h41.b0(S2) : h41.Y()).Q(R.raw.ic_delete, 36, fg6.M0(2131750168, null));
                Q.u = true;
                Q.j();
                return;
            case 3:
                by0.E.a();
                return;
            case 4:
                e S3 = LaunchActivity.S();
                if (S3 != null) {
                    S3.presentFragment(new c7b());
                    return;
                }
                return;
            case 5:
                yt7.f(uic.t0).m(yt7.v3, new Object[0]);
                return;
            case 6:
                qh7.e1().edit().putInt("storydualhint", qh7.e1().getInt("storydualhint", 0) + 1).apply();
                return;
            case 7:
                xnb.y = null;
                return;
            case 8:
                SharedPreferences.Editor edit = qh7.e1().edit();
                avb.f = Boolean.TRUE;
                edit.putBoolean("nothanos", true).apply();
                return;
            case 9:
                SharedPreferences.Editor edit2 = qh7.e1().edit();
                avb.f = Boolean.TRUE;
                edit2.putBoolean("nothanos", true).apply();
                return;
            case 10:
                svb.N = false;
                svb.E(false);
                return;
            case 11:
                mac.W = null;
                HashMap hashMap = mac.V;
                ArrayList arrayList = new ArrayList(hashMap.values());
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    mac.B((k97) obj);
                }
                hashMap.clear();
                return;
            case 12:
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    return;
                }
                return;
            case 13:
                dtc.b();
                return;
            case 14:
                etc.c();
                return;
            case 15:
                VoIPPreNotificationService.lambda$dismiss$5();
                return;
            case 16:
                VoIPService.lambda$startConferenceGroupCall$38();
                return;
            case 17:
                VoIPService.lambda$startOutgoingCall$6();
                return;
            case 18:
                VoIPService.lambda$startGroupCall$27();
                return;
            case 19:
                VoIPService.lambda$onDestroy$94();
                return;
            case 20:
                VoIPService.lambda$configureDeviceForCall$107();
                return;
            case 21:
                VoIPService.lambda$acceptIncomingCall$97();
                return;
            case 22:
                PhotoViewer.r0().B(false, false);
                return;
            case 23:
                return;
            case 24:
                break;
            case 25:
                z8d.i();
                return;
            default:
                if (z.a()) {
                    z8d.f.clear();
                    Iterator it = z8d.a.values().iterator();
                    while (it.hasNext()) {
                        f9d f9dVar = ((w8d) it.next()).v;
                        if (f9dVar != null && f9dVar.e != null) {
                            f9dVar.n();
                        }
                    }
                    return;
                }
                return;
        }
        while (true) {
            try {
                synchronized (wqd.a) {
                    while (wqd.b == 0) {
                        wqd.a.wait();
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

    public /* synthetic */ eva(Object obj, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }
}
