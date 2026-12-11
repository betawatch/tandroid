// default package

import android.content.SharedPreferences;
import android.os.Debug;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.utils.twidget.WidgetEngineService;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class fta implements Runnable {
    public final /* synthetic */ byte a;

    public /* synthetic */ fta(byte b) {
        this.a = b;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.lang.Runnable
    public final void run() {
        e d0;
        int i = 0;
        switch (this.a) {
            case 0:
                while (i < 4) {
                    hta htaVar = hta.e[i];
                    if (htaVar != null && htaVar.getUserConfig().o() && htaVar.a.e()) {
                        if (htaVar.d != null) {
                            Utilities.d.a(htaVar.d);
                        }
                        htaVar.d = new eta(htaVar, (byte) 2);
                        Utilities.d.c(htaVar.d, 5000L);
                    }
                    i++;
                }
                break;
            case 1:
                break;
            case 2:
                e S = LaunchActivity.S();
                if ((S instanceof pqc) && (d0 = ((pqc) S).d0()) != null) {
                    S = d0;
                }
                e41 Q = (S != null ? m41.b0(S) : m41.Y()).Q(R.raw.ic_delete, 36, jh6.M0(2131750169, null));
                Q.u = true;
                Q.j();
                break;
            case 3:
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    hzc hzcVar = new hzc();
                    y1d y1dVar = hzcVar.o0;
                    if (y1dVar != null) {
                        y1dVar.b(false);
                    }
                    if (hzcVar.l0) {
                        hzcVar.N0 = false;
                        hzcVar.k0 = 1;
                        rs1 rs1Var = hzcVar.x0;
                        if (rs1Var != null) {
                            rs1Var.setPosition(1);
                        }
                    } else {
                        hzcVar.N0 = true;
                    }
                    S2.presentFragment(hzcVar);
                    break;
                }
                break;
            case 4:
                gy0.E.a();
                break;
            case 5:
                e S3 = LaunchActivity.S();
                if (S3 != null) {
                    S3.presentFragment(new t7b());
                    break;
                }
                break;
            case 6:
                ru7.f(djc.t0).m(ru7.v3, new Object[0]);
                break;
            case 7:
                li7.e1().edit().putInt("storydualhint", li7.e1().getInt("storydualhint", 0) + 1).apply();
                break;
            case 8:
                pob.y = null;
                break;
            case 9:
                SharedPreferences.Editor edit = li7.e1().edit();
                rvb.f = Boolean.TRUE;
                edit.putBoolean("nothanos", true).apply();
                break;
            case 10:
                SharedPreferences.Editor edit2 = li7.e1().edit();
                rvb.f = Boolean.TRUE;
                edit2.putBoolean("nothanos", true).apply();
                break;
            case 11:
                jwb.N = false;
                jwb.E(false);
                break;
            case 12:
                abc.W = null;
                HashMap hashMap = abc.V;
                ArrayList arrayList = new ArrayList(hashMap.values());
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    abc.B((ca7) obj);
                }
                hashMap.clear();
                break;
            case 13:
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    break;
                }
                break;
            case 14:
                mtc.b();
                break;
            case 15:
                ntc.c();
                break;
            case 16:
                VoIPPreNotificationService.lambda$dismiss$5();
                break;
            case 17:
                VoIPService.lambda$startConferenceGroupCall$38();
                break;
            case 18:
                VoIPService.lambda$startOutgoingCall$6();
                break;
            case 19:
                VoIPService.lambda$startGroupCall$27();
                break;
            case 20:
                VoIPService.lambda$onDestroy$94();
                break;
            case 21:
                VoIPService.lambda$configureDeviceForCall$107();
                break;
            case 22:
                VoIPService.lambda$acceptIncomingCall$97();
                break;
            case 23:
                PhotoViewer.r0().A(false, false);
                break;
            case 24:
                break;
            case 25:
                while (true) {
                    try {
                        synchronized (ird.a) {
                            while (ird.b == 0) {
                                ird.a.wait();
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
            case 26:
                j9d.i();
                break;
            default:
                if (z.a()) {
                    j9d.f.clear();
                    Iterator it = j9d.a.values().iterator();
                    while (it.hasNext()) {
                        q9d q9dVar = ((g9d) it.next()).v;
                        if (q9dVar != null && q9dVar.e != null) {
                            q9dVar.n();
                        }
                    }
                    break;
                }
                break;
        }
    }

    public /* synthetic */ fta(Object obj, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }
}
