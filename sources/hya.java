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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class hya implements Runnable {
    public final /* synthetic */ byte a;

    @Override // java.lang.Runnable
    public final void run() {
        e c0;
        int i = 0;
        switch (this.a) {
            case 0:
                e S = LaunchActivity.S();
                if ((S instanceof joc) && (c0 = ((joc) S).c0()) != null) {
                    S = c0;
                }
                t31 Q = (S != null ? b41.b0(S) : b41.Y()).Q(R.raw.ic_delete, 36, pf6.M0(2131750167, null));
                Q.u = true;
                Q.j();
                return;
            case 1:
                vx0.E.a();
                return;
            case 2:
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    S2.presentFragment(new f5b());
                    return;
                }
                return;
            case 3:
                es7.f(ygc.t0).m(es7.t3, new Object[0]);
                return;
            case 4:
                zg7.e1().edit().putInt("storydualhint", zg7.e1().getInt("storydualhint", 0) + 1).apply();
                return;
            case 5:
                cmb.y = null;
                return;
            case 6:
                SharedPreferences.Editor edit = zg7.e1().edit();
                ftb.f = Boolean.TRUE;
                edit.putBoolean("nothanos", true).apply();
                return;
            case 7:
                SharedPreferences.Editor edit2 = zg7.e1().edit();
                ftb.f = Boolean.TRUE;
                edit2.putBoolean("nothanos", true).apply();
                return;
            case 8:
                xtb.N = false;
                xtb.E(false);
                return;
            case 9:
                s8c.W = null;
                HashMap hashMap = s8c.V;
                ArrayList arrayList = new ArrayList(hashMap.values());
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    s8c.B((t87) obj);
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
                hrc.b();
                return;
            case 12:
                irc.c();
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
                c7d.i();
                return;
            default:
                if (z.a()) {
                    c7d.f.clear();
                    Iterator it = c7d.a.values().iterator();
                    while (it.hasNext()) {
                        j7d j7dVar = ((y6d) it.next()).v;
                        if (j7dVar != null && j7dVar.e != null) {
                            j7dVar.n();
                        }
                    }
                    return;
                }
                return;
        }
        while (true) {
            try {
                synchronized (dpd.a) {
                    while (dpd.b == 0) {
                        dpd.a.wait();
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

    public /* synthetic */ hya(byte b) {
        this.a = b;
    }

    private final void a() {
    }
}
