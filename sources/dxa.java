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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dxa implements Runnable {
    public final /* synthetic */ byte a;

    public /* synthetic */ dxa(byte b) {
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
                if ((S instanceof isc) && (d0 = ((isc) S).d0()) != null) {
                    S = d0;
                }
                e41 Q = (S != null ? m41.b0(S) : m41.Y()).Q(R.raw.ic_delete, 36, fi6.M0(2131750165, null));
                Q.u = true;
                Q.j();
                return;
            case 2:
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    z0d z0dVar = new z0d();
                    s3d s3dVar = z0dVar.o0;
                    if (s3dVar != null) {
                        s3dVar.b(false);
                    }
                    if (z0dVar.l0) {
                        z0dVar.N0 = false;
                        z0dVar.k0 = 1;
                        rs1 rs1Var = z0dVar.x0;
                        if (rs1Var != null) {
                            rs1Var.setPosition(1);
                        }
                    } else {
                        z0dVar.N0 = true;
                    }
                    S2.presentFragment(z0dVar);
                    return;
                }
                return;
            case 3:
                gy0.E.a();
                return;
            case 4:
                e S3 = LaunchActivity.S();
                if (S3 != null) {
                    S3.presentFragment(new g9b());
                    return;
                }
                return;
            case 5:
                ov7.f(wkc.t0).m(ov7.v3, new Object[0]);
                return;
            case 6:
                ij7.e1().edit().putInt("storydualhint", ij7.e1().getInt("storydualhint", 0) + 1).apply();
                return;
            case 7:
                aqb.y = null;
                return;
            case 8:
                SharedPreferences.Editor edit = ij7.e1().edit();
                exb.f = Boolean.TRUE;
                edit.putBoolean("nothanos", true).apply();
                return;
            case 9:
                SharedPreferences.Editor edit2 = ij7.e1().edit();
                exb.f = Boolean.TRUE;
                edit2.putBoolean("nothanos", true).apply();
                return;
            case 10:
                vxb.N = false;
                vxb.B(false);
                return;
            case 11:
                tcc.W = null;
                HashMap hashMap = tcc.V;
                ArrayList arrayList = new ArrayList(hashMap.values());
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    tcc.B((xa7) obj);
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
                fvc.b();
                return;
            case 14:
                gvc.b();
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
                ebd.i();
                return;
            default:
                if (z.a()) {
                    ebd.f.clear();
                    Iterator it = ebd.a.values().iterator();
                    while (it.hasNext()) {
                        kbd kbdVar = ((bbd) it.next()).v;
                        if (kbdVar != null && kbdVar.e != null) {
                            kbdVar.n();
                        }
                    }
                    return;
                }
                return;
        }
        while (true) {
            try {
                synchronized (atd.a) {
                    while (atd.b == 0) {
                        atd.a.wait();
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

    public /* synthetic */ dxa(Object obj, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }
}
