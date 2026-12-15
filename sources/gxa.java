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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gxa implements Runnable {
    public final /* synthetic */ byte a;

    public /* synthetic */ gxa(byte b) {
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
                if ((S instanceof qsc) && (d0 = ((qsc) S).d0()) != null) {
                    S = d0;
                }
                e41 Q = (S != null ? m41.b0(S) : m41.Y()).Q(R.raw.ic_delete, 36, hi6.M0(2131750165, null));
                Q.u = true;
                Q.j();
                return;
            case 2:
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    i1d i1dVar = new i1d();
                    c4d c4dVar = i1dVar.o0;
                    if (c4dVar != null) {
                        c4dVar.b(false);
                    }
                    if (i1dVar.l0) {
                        i1dVar.N0 = false;
                        i1dVar.k0 = 1;
                        rs1 rs1Var = i1dVar.x0;
                        if (rs1Var != null) {
                            rs1Var.setPosition(1);
                        }
                    } else {
                        i1dVar.N0 = true;
                    }
                    S2.presentFragment(i1dVar);
                    return;
                }
                return;
            case 3:
                gy0.E.a();
                return;
            case 4:
                e S3 = LaunchActivity.S();
                if (S3 != null) {
                    S3.presentFragment(new j9b());
                    return;
                }
                return;
            case 5:
                rv7.f(dlc.t0).m(rv7.v3, new Object[0]);
                return;
            case 6:
                lj7.e1().edit().putInt("storydualhint", lj7.e1().getInt("storydualhint", 0) + 1).apply();
                return;
            case 7:
                hqb.y = null;
                return;
            case 8:
                SharedPreferences.Editor edit = lj7.e1().edit();
                lxb.f = Boolean.TRUE;
                edit.putBoolean("nothanos", true).apply();
                return;
            case 9:
                SharedPreferences.Editor edit2 = lj7.e1().edit();
                lxb.f = Boolean.TRUE;
                edit2.putBoolean("nothanos", true).apply();
                return;
            case 10:
                cyb.N = false;
                cyb.B(false);
                return;
            case 11:
                adc.W = null;
                HashMap hashMap = adc.V;
                ArrayList arrayList = new ArrayList(hashMap.values());
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    adc.B((ab7) obj);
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
                nvc.b();
                return;
            case 14:
                ovc.b();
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
                nbd.i();
                return;
            default:
                if (z.a()) {
                    nbd.f.clear();
                    Iterator it = nbd.a.values().iterator();
                    while (it.hasNext()) {
                        tbd tbdVar = ((kbd) it.next()).v;
                        if (tbdVar != null && tbdVar.e != null) {
                            tbdVar.n();
                        }
                    }
                    return;
                }
                return;
        }
        while (true) {
            try {
                synchronized (ktd.a) {
                    while (ktd.b == 0) {
                        ktd.a.wait();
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

    public /* synthetic */ gxa(Object obj, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }
}
