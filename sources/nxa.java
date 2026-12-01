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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nxa implements Runnable {
    public final /* synthetic */ byte a;

    @Override // java.lang.Runnable
    public final void run() {
        e b0;
        int i = 0;
        switch (this.a) {
            case 0:
                e S = LaunchActivity.S();
                if ((S instanceof knc) && (b0 = ((knc) S).b0()) != null) {
                    S = b0;
                }
                h31 Q = (S != null ? p31.b0(S) : p31.Y()).Q(R.raw.ic_delete, 36, ve6.M0(2131750167, null));
                Q.u = true;
                Q.j();
                return;
            case 1:
                jx0.E.a();
                return;
            case 2:
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    S2.presentFragment(new l4b());
                    return;
                }
                return;
            case 3:
                nr7.f(bgc.t0).m(nr7.t3, new Object[0]);
                return;
            case 4:
                fg7.e1().edit().putInt("storydualhint", fg7.e1().getInt("storydualhint", 0) + 1).apply();
                return;
            case 5:
                ilb.y = null;
                return;
            case 6:
                SharedPreferences.Editor edit = fg7.e1().edit();
                ksb.f = Boolean.TRUE;
                edit.putBoolean("nothanos", true).apply();
                return;
            case 7:
                SharedPreferences.Editor edit2 = fg7.e1().edit();
                ksb.f = Boolean.TRUE;
                edit2.putBoolean("nothanos", true).apply();
                return;
            case 8:
                ctb.N = false;
                ctb.E(false);
                return;
            case 9:
                x7c.W = null;
                HashMap hashMap = x7c.V;
                ArrayList arrayList = new ArrayList(hashMap.values());
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    x7c.B((a87) obj);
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
                jqc.b();
                return;
            case 12:
                kqc.c();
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
                PhotoViewer.r0().A(false, false);
                return;
            case 21:
                return;
            case 22:
                break;
            case 23:
                d6d.i();
                return;
            default:
                if (z.a()) {
                    d6d.f.clear();
                    Iterator it = d6d.a.values().iterator();
                    while (it.hasNext()) {
                        j6d j6dVar = ((z5d) it.next()).v;
                        if (j6dVar != null && j6dVar.e != null) {
                            j6dVar.n();
                        }
                    }
                    return;
                }
                return;
        }
        while (true) {
            try {
                synchronized (cod.a) {
                    while (cod.b == 0) {
                        cod.a.wait();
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

    public /* synthetic */ nxa(byte b) {
        this.a = b;
    }

    private final void a() {
    }
}
