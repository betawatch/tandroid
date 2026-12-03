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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gya implements Runnable {
    public final /* synthetic */ byte a;

    @Override // java.lang.Runnable
    public final void run() {
        e c0;
        int i = 0;
        switch (this.a) {
            case 0:
                e S = LaunchActivity.S();
                if ((S instanceof ioc) && (c0 = ((ioc) S).c0()) != null) {
                    S = c0;
                }
                t31 Q = (S != null ? b41.b0(S) : b41.Y()).Q(R.raw.ic_delete, 36, of6.M0(2131750167, null));
                Q.u = true;
                Q.j();
                return;
            case 1:
                vx0.E.a();
                return;
            case 2:
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    S2.presentFragment(new e5b());
                    return;
                }
                return;
            case 3:
                ds7.f(xgc.t0).m(ds7.t3, new Object[0]);
                return;
            case 4:
                yg7.e1().edit().putInt("storydualhint", yg7.e1().getInt("storydualhint", 0) + 1).apply();
                return;
            case 5:
                bmb.y = null;
                return;
            case 6:
                SharedPreferences.Editor edit = yg7.e1().edit();
                etb.f = Boolean.TRUE;
                edit.putBoolean("nothanos", true).apply();
                return;
            case 7:
                SharedPreferences.Editor edit2 = yg7.e1().edit();
                etb.f = Boolean.TRUE;
                edit2.putBoolean("nothanos", true).apply();
                return;
            case 8:
                wtb.N = false;
                wtb.E(false);
                return;
            case 9:
                r8c.W = null;
                HashMap hashMap = r8c.V;
                ArrayList arrayList = new ArrayList(hashMap.values());
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    r8c.B((s87) obj);
                }
                hashMap.clear();
                return;
            case 10:
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    return;
                }
                return;
            case 11:
                grc.b();
                return;
            case 12:
                hrc.c();
                return;
            case 13:
                VoIPPreNotificationService.lambda$dismiss$5();
                return;
            case 14:
                VoIPService.lambda$startConferenceGroupCall$38();
                return;
            case 15:
                VoIPService.lambda$startOutgoingCall$6();
                return;
            case 16:
                VoIPService.lambda$startGroupCall$27();
                return;
            case 17:
                VoIPService.lambda$onDestroy$94();
                return;
            case 18:
                VoIPService.lambda$configureDeviceForCall$107();
                return;
            case 19:
                VoIPService.lambda$acceptIncomingCall$97();
                return;
            case 20:
                PhotoViewer.r0().z(false, false);
                return;
            case 21:
                return;
            case 22:
                break;
            case 23:
                b7d.i();
                return;
            default:
                if (z.a()) {
                    b7d.f.clear();
                    Iterator it = b7d.a.values().iterator();
                    while (it.hasNext()) {
                        i7d i7dVar = ((x6d) it.next()).v;
                        if (i7dVar != null && i7dVar.e != null) {
                            i7dVar.n();
                        }
                    }
                    return;
                }
                return;
        }
        while (true) {
            try {
                synchronized (cpd.a) {
                    while (cpd.b == 0) {
                        cpd.a.wait();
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

    public /* synthetic */ gya(byte b) {
        this.a = b;
    }

    private final void a() {
    }
}
