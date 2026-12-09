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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class mta implements Runnable {
    public final /* synthetic */ byte a;

    public /* synthetic */ mta(byte b) {
        this.a = b;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.lang.Runnable
    public final void run() {
        e c0;
        int i = 0;
        switch (this.a) {
            case 0:
                while (i < 4) {
                    ota otaVar = ota.e[i];
                    if (otaVar != null && otaVar.getUserConfig().o() && otaVar.a.e()) {
                        if (otaVar.d != null) {
                            Utilities.d.a(otaVar.d);
                        }
                        otaVar.d = new lta(otaVar, (byte) 2);
                        Utilities.d.c(otaVar.d, 5000L);
                    }
                    i++;
                }
                break;
            case 1:
                break;
            case 2:
                e S = LaunchActivity.S();
                if ((S instanceof zqc) && (c0 = ((zqc) S).c0()) != null) {
                    S = c0;
                }
                e41 Q = (S != null ? m41.b0(S) : m41.Y()).Q(R.raw.ic_delete, 36, kh6.M0(2131750168, null));
                Q.u = true;
                Q.j();
                break;
            case 3:
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    ozc ozcVar = new ozc();
                    i2d i2dVar = ozcVar.o0;
                    if (i2dVar != null) {
                        i2dVar.b(false);
                    }
                    if (ozcVar.l0) {
                        ozcVar.N0 = false;
                        ozcVar.k0 = 1;
                        ts1 ts1Var = ozcVar.x0;
                        if (ts1Var != null) {
                            ts1Var.setPosition(1);
                        }
                    } else {
                        ozcVar.N0 = true;
                    }
                    S2.presentFragment(ozcVar);
                    break;
                }
                break;
            case 4:
                gy0.E.a();
                break;
            case 5:
                e S3 = LaunchActivity.S();
                if (S3 != null) {
                    S3.presentFragment(new y7b());
                    break;
                }
                break;
            case 6:
                dv7.f(njc.t0).m(dv7.v3, new Object[0]);
                break;
            case 7:
                xi7.e1().edit().putInt("storydualhint", xi7.e1().getInt("storydualhint", 0) + 1).apply();
                break;
            case 8:
                tob.y = null;
                break;
            case 9:
                SharedPreferences.Editor edit = xi7.e1().edit();
                vvb.f = Boolean.TRUE;
                edit.putBoolean("nothanos", true).apply();
                break;
            case 10:
                SharedPreferences.Editor edit2 = xi7.e1().edit();
                vvb.f = Boolean.TRUE;
                edit2.putBoolean("nothanos", true).apply();
                break;
            case 11:
                nwb.N = false;
                nwb.E(false);
                break;
            case 12:
                gbc.W = null;
                HashMap hashMap = gbc.V;
                ArrayList arrayList = new ArrayList(hashMap.values());
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    gbc.B((pa7) obj);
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
                vtc.b();
                break;
            case 15:
                wtc.c();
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
                PhotoViewer.r0().B(false, false);
                break;
            case 24:
                break;
            case 25:
                while (true) {
                    try {
                        synchronized (prd.a) {
                            while (prd.b == 0) {
                                prd.a.wait();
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
                s9d.i();
                break;
            default:
                if (z.a()) {
                    s9d.f.clear();
                    Iterator it = s9d.a.values().iterator();
                    while (it.hasNext()) {
                        y9d y9dVar = ((p9d) it.next()).v;
                        if (y9dVar != null && y9dVar.e != null) {
                            y9dVar.n();
                        }
                    }
                    break;
                }
                break;
        }
    }

    public /* synthetic */ mta(Object obj, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }
}
