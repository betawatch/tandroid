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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f5b implements Runnable {
    public final /* synthetic */ byte a;

    public /* synthetic */ f5b(byte b) {
        this.a = b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e j0;
        int i = 0;
        switch (this.a) {
            case 0:
                return;
            case 1:
                e S = LaunchActivity.S();
                if (S != null) {
                    vbd vbdVar = new vbd();
                    ped pedVar = vbdVar.r0;
                    if (pedVar != null) {
                        pedVar.b(false);
                    }
                    if (vbdVar.o0) {
                        vbdVar.Q0 = false;
                        vbdVar.n0 = 1;
                        jt1 jt1Var = vbdVar.A0;
                        if (jt1Var != null) {
                            jt1Var.setPosition(1);
                        }
                    } else {
                        vbdVar.Q0 = true;
                    }
                    S.presentFragment(vbdVar);
                    return;
                }
                return;
            case 2:
                e S2 = LaunchActivity.S();
                if ((S2 instanceof c3d) && (j0 = ((c3d) S2).j0()) != null) {
                    S2 = j0;
                }
                w41 Q = (S2 != null ? d51.b0(S2) : d51.Y()).Q(R.raw.ic_delete, 36, on6.M0(2131750141, null));
                Q.u = true;
                Q.j();
                return;
            case 3:
                uy0.H.a();
                return;
            case 4:
                e S3 = LaunchActivity.S();
                if (S3 != null) {
                    S3.presentFragment(new fhb());
                    return;
                }
                return;
            case 5:
                v18.f(ztc.w0).m(v18.v3, new Object[0]);
                return;
            case 6:
                ep7.e1().edit().putInt("storydualhint", ep7.e1().getInt("storydualhint", 0) + 1).apply();
                return;
            case 7:
                oyb.x = null;
                return;
            case 8:
                SharedPreferences.Editor edit = ep7.e1().edit();
                r5c.f = Boolean.TRUE;
                edit.putBoolean("nothanos", true).apply();
                return;
            case 9:
                SharedPreferences.Editor edit2 = ep7.e1().edit();
                r5c.f = Boolean.TRUE;
                edit2.putBoolean("nothanos", true).apply();
                return;
            case 10:
                j6c.N = false;
                j6c.B(false);
                return;
            case 11:
                nlc.W = null;
                HashMap hashMap = nlc.V;
                ArrayList arrayList = new ArrayList(hashMap.values());
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    nlc.B((ug7) obj);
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
                a6d.b();
                return;
            case 14:
                b6d.d();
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
                PhotoViewer.q0().A(false, false);
                return;
            case 23:
                return;
            case 24:
                break;
            case 25:
                amd.i();
                return;
            default:
                if (z.a()) {
                    amd.f.clear();
                    Iterator it = amd.a.values().iterator();
                    while (it.hasNext()) {
                        hmd hmdVar = ((xld) it.next()).v;
                        if (hmdVar != null && hmdVar.e != null) {
                            hmdVar.n();
                        }
                    }
                    return;
                }
                return;
        }
        while (true) {
            try {
                synchronized (v3e.a) {
                    while (v3e.b == 0) {
                        v3e.a.wait();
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

    public /* synthetic */ f5b(Object obj, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }
}
