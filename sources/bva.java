// default package

import android.content.SharedPreferences;
import android.os.Debug;
import android.util.Log;
import java.util.Iterator;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.utils.twidget.WidgetEngineService;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bva implements Runnable {
    public final /* synthetic */ byte a;

    @Override // java.lang.Runnable
    public final void run() {
        e a0;
        switch (this.a) {
            case 0:
                e S = LaunchActivity.S();
                if ((S instanceof zkc) && (a0 = ((zkc) S).a0()) != null) {
                    S = a0;
                }
                w21 Q = (S != null ? e31.b0(S) : e31.Y()).Q(R.raw.ic_delete, 36, sc6.M0(2131750167, null));
                Q.u = true;
                Q.j();
                return;
            case 1:
                yw0.E.a();
                return;
            case 2:
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    S2.presentFragment(new b2b());
                    return;
                }
                return;
            case 3:
                ep7.f(pdc.t0).m(ep7.u3, new Object[0]);
                return;
            case 4:
                ce7.e1().edit().putInt("storydualhint", ce7.e1().getInt("storydualhint", 0) + 1).apply();
                return;
            case 5:
                wib.y = null;
                return;
            case 6:
                SharedPreferences.Editor edit = ce7.e1().edit();
                xpb.f = Boolean.TRUE;
                edit.putBoolean("nothanos", true).apply();
                return;
            case 7:
                SharedPreferences.Editor edit2 = ce7.e1().edit();
                xpb.f = Boolean.TRUE;
                edit2.putBoolean("nothanos", true).apply();
                return;
            case 8:
                pqb.N = false;
                pqb.E(false);
                return;
            case 9:
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    return;
                }
                return;
            case 10:
                wnc.b();
                return;
            case 11:
                xnc.c();
                return;
            case 12:
                VoIPPreNotificationService.lambda$dismiss$5();
                return;
            case 13:
                VoIPService.lambda$startConferenceGroupCall$38();
                return;
            case 14:
                VoIPService.lambda$startOutgoingCall$6();
                return;
            case 15:
                VoIPService.lambda$startGroupCall$27();
                return;
            case 16:
                VoIPService.lambda$onDestroy$94();
                return;
            case 17:
                VoIPService.lambda$configureDeviceForCall$107();
                return;
            case 18:
                VoIPService.lambda$acceptIncomingCall$97();
                return;
            case 19:
                PhotoViewer.q0().A(false, false);
                return;
            case 20:
                return;
            case 21:
                break;
            case 22:
                h3d.i();
                return;
            default:
                if (z.a()) {
                    h3d.f.clear();
                    Iterator it = h3d.a.values().iterator();
                    while (it.hasNext()) {
                        n3d n3dVar = ((e3d) it.next()).v;
                        if (n3dVar != null && n3dVar.e != null) {
                            n3dVar.n();
                        }
                    }
                    return;
                }
                return;
        }
        while (true) {
            try {
                synchronized (dld.a) {
                    while (dld.b == 0) {
                        dld.a.wait();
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

    public /* synthetic */ bva(byte b) {
        this.a = b;
    }

    private final void a() {
    }
}
