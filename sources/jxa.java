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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jxa implements Runnable {
    public final /* synthetic */ byte a;

    public /* synthetic */ jxa(byte b) {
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
                if ((S instanceof usc) && (d0 = ((usc) S).d0()) != null) {
                    S = d0;
                }
                e41 Q = (S != null ? m41.b0(S) : m41.Y()).Q(R.raw.ic_delete, 36, ki6.M0(2131750165, null));
                Q.u = true;
                Q.j();
                return;
            case 2:
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    m1d m1dVar = new m1d();
                    g4d g4dVar = m1dVar.o0;
                    if (g4dVar != null) {
                        g4dVar.b(false);
                    }
                    if (m1dVar.l0) {
                        m1dVar.N0 = false;
                        m1dVar.k0 = 1;
                        rs1 rs1Var = m1dVar.x0;
                        if (rs1Var != null) {
                            rs1Var.setPosition(1);
                        }
                    } else {
                        m1dVar.N0 = true;
                    }
                    S2.presentFragment(m1dVar);
                    return;
                }
                return;
            case 3:
                gy0.E.a();
                return;
            case 4:
                e S3 = LaunchActivity.S();
                if (S3 != null) {
                    S3.presentFragment(new m9b());
                    return;
                }
                return;
            case 5:
                uv7.f(ilc.t0).m(uv7.v3, new Object[0]);
                return;
            case 6:
                oj7.e1().edit().putInt("storydualhint", oj7.e1().getInt("storydualhint", 0) + 1).apply();
                return;
            case 7:
                nqb.y = null;
                return;
            case 8:
                SharedPreferences.Editor edit = oj7.e1().edit();
                pxb.f = Boolean.TRUE;
                edit.putBoolean("nothanos", true).apply();
                return;
            case 9:
                SharedPreferences.Editor edit2 = oj7.e1().edit();
                pxb.f = Boolean.TRUE;
                edit2.putBoolean("nothanos", true).apply();
                return;
            case 10:
                gyb.N = false;
                gyb.B(false);
                return;
            case 11:
                edc.W = null;
                HashMap hashMap = edc.V;
                ArrayList arrayList = new ArrayList(hashMap.values());
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    edc.B((db7) obj);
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
                rvc.b();
                return;
            case 14:
                svc.b();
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
                rbd.i();
                return;
            default:
                if (z.a()) {
                    rbd.f.clear();
                    Iterator it = rbd.a.values().iterator();
                    while (it.hasNext()) {
                        xbd xbdVar = ((obd) it.next()).v;
                        if (xbdVar != null && xbdVar.e != null) {
                            xbdVar.n();
                        }
                    }
                    return;
                }
                return;
        }
        while (true) {
            try {
                synchronized (otd.a) {
                    while (otd.b == 0) {
                        otd.a.wait();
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

    public /* synthetic */ jxa(Object obj, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }
}
