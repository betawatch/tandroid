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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hxa implements Runnable {
    public final /* synthetic */ byte a;

    public /* synthetic */ hxa(byte b) {
        this.a = b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e d0;
        int i = 0;
        switch (this.a) {
            case 0:
                return;
            case 1:
                e S = LaunchActivity.S();
                if ((S instanceof ssc) && (d0 = ((ssc) S).d0()) != null) {
                    S = d0;
                }
                e41 Q = (S != null ? m41.b0(S) : m41.Y()).Q(R.raw.ic_delete, 36, ii6.M0(2131750165, null));
                Q.u = true;
                Q.j();
                return;
            case 2:
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    k1d k1dVar = new k1d();
                    e4d e4dVar = k1dVar.o0;
                    if (e4dVar != null) {
                        e4dVar.b(false);
                    }
                    if (k1dVar.l0) {
                        k1dVar.N0 = false;
                        k1dVar.k0 = 1;
                        rs1 rs1Var = k1dVar.x0;
                        if (rs1Var != null) {
                            rs1Var.setPosition(1);
                        }
                    } else {
                        k1dVar.N0 = true;
                    }
                    S2.presentFragment(k1dVar);
                    return;
                }
                return;
            case 3:
                gy0.E.a();
                return;
            case 4:
                e S3 = LaunchActivity.S();
                if (S3 != null) {
                    S3.presentFragment(new k9b());
                    return;
                }
                return;
            case 5:
                sv7.f(glc.t0).m(sv7.v3, new Object[0]);
                return;
            case 6:
                mj7.e1().edit().putInt("storydualhint", mj7.e1().getInt("storydualhint", 0) + 1).apply();
                return;
            case 7:
                lqb.y = null;
                return;
            case 8:
                SharedPreferences.Editor edit = mj7.e1().edit();
                nxb.f = Boolean.TRUE;
                edit.putBoolean("nothanos", true).apply();
                return;
            case 9:
                SharedPreferences.Editor edit2 = mj7.e1().edit();
                nxb.f = Boolean.TRUE;
                edit2.putBoolean("nothanos", true).apply();
                return;
            case 10:
                eyb.N = false;
                eyb.B(false);
                return;
            case 11:
                cdc.W = null;
                HashMap hashMap = cdc.V;
                ArrayList arrayList = new ArrayList(hashMap.values());
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    cdc.B((bb7) obj);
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
                pvc.b();
                return;
            case 14:
                qvc.b();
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
                PhotoViewer.r0().A(false, false);
                return;
            case 23:
                return;
            case 24:
                break;
            case 25:
                pbd.i();
                return;
            default:
                if (z.a()) {
                    pbd.f.clear();
                    Iterator it = pbd.a.values().iterator();
                    while (it.hasNext()) {
                        vbd vbdVar = ((mbd) it.next()).v;
                        if (vbdVar != null && vbdVar.e != null) {
                            vbdVar.n();
                        }
                    }
                    return;
                }
                return;
        }
        while (true) {
            try {
                synchronized (mtd.a) {
                    while (mtd.b == 0) {
                        mtd.a.wait();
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

    public /* synthetic */ hxa(Object obj, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }
}
