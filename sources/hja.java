// default package

import android.content.SharedPreferences;
import android.os.Debug;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.utils.twidget.WidgetEngineService;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class hja implements Runnable {
    public final /* synthetic */ byte a;

    public /* synthetic */ hja(byte b) {
        this.a = b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e u0;
        int i = 0;
        switch (this.a) {
            case 0:
                lja.t();
                return;
            case 1:
                for (int i2 = 0; i2 < 4; i2++) {
                    lja ljaVar = lja.a0[i2];
                    if (ljaVar != null && ljaVar.getUserConfig().o()) {
                        ljaVar.v("sim event: " + w4.q(a.b));
                        if (ljaVar.R.f()) {
                            if (ljaVar.W != null) {
                                Utilities.d.a(ljaVar.W);
                            }
                            ljaVar.W = new gja(ljaVar, (byte) 6);
                            Utilities.d.c(ljaVar.W, 5000L);
                        }
                        if (ljaVar.r()) {
                            ljaVar.E(5000L, "subscription_changed", false);
                        } else if (!ljaVar.s()) {
                            Utilities.d.c(new gja(ljaVar, (byte) 7), 5000L);
                        }
                    }
                }
                return;
            case 2:
                return;
            case 3:
                e T = LaunchActivity.T();
                if ((T instanceof dl6) && (u0 = ((dl6) T).u0()) != null) {
                    T = u0;
                }
                w31 Q = (T != null ? d41.b0(T) : d41.Y()).Q(R.raw.ic_delete, 36, md6.M0(2131750094, null));
                Q.u = true;
                Q.j();
                return;
            case 4:
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    szf szfVar = new szf();
                    l2g l2gVar = szfVar.r0;
                    if (l2gVar != null) {
                        l2gVar.b(false);
                    }
                    if (szfVar.o0) {
                        szfVar.Q0 = false;
                        szfVar.n0 = 1;
                        lr1 lr1Var = szfVar.A0;
                        if (lr1Var != null) {
                            lr1Var.setPosition(1);
                        }
                    } else {
                        szfVar.Q0 = true;
                    }
                    T2.presentFragment(szfVar);
                    return;
                }
                return;
            case 5:
                yx0.H.a();
                return;
            case 6:
                e T3 = LaunchActivity.T();
                if (T3 != null) {
                    T3.presentFragment(new oxa());
                    return;
                }
                return;
            case 7:
                jq7.f(yhf.w0).m(jq7.y3, new Object[0]);
                return;
            case 8:
                rd7.g1().edit().putInt("storydualhint", rd7.g1().getInt("storydualhint", 0) + 1).apply();
                return;
            case 9:
                aeb.x = null;
                return;
            case 10:
                SharedPreferences.Editor edit = rd7.g1().edit();
                nue.f = Boolean.TRUE;
                edit.putBoolean("nothanos", true).apply();
                return;
            case 11:
                SharedPreferences.Editor edit2 = rd7.g1().edit();
                nue.f = Boolean.TRUE;
                edit2.putBoolean("nothanos", true).apply();
                return;
            case 12:
                eve.N = false;
                eve.B(false);
                return;
            case 13:
                l9f.X = null;
                HashMap hashMap = l9f.W;
                ArrayList arrayList = new ArrayList(hashMap.values());
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    l9f.B((n57) obj);
                }
                hashMap.clear();
                return;
            case 14:
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    return;
                }
                return;
            case 15:
                buf.b();
                return;
            case 16:
                cuf.c();
                return;
            case 17:
                VoIPPreNotificationService.lambda$dismiss$5();
                return;
            case 18:
                VoIPService.lambda$startConferenceGroupCall$38();
                return;
            case 19:
                VoIPService.lambda$startOutgoingCall$6();
                return;
            case 20:
                VoIPService.lambda$startGroupCall$27();
                return;
            case 21:
                VoIPService.lambda$onDestroy$94();
                return;
            case 22:
                VoIPService.lambda$configureDeviceForCall$107();
                return;
            case 23:
                VoIPService.lambda$acceptIncomingCall$97();
                return;
            case 24:
                PhotoViewer.s0().A(false, false);
                return;
            case 25:
                return;
            case 26:
                break;
            case 27:
                l9g.i();
                return;
            default:
                if (z.a()) {
                    l9g.f.clear();
                    Iterator it = l9g.a.values().iterator();
                    while (it.hasNext()) {
                        r9g r9gVar = ((i9g) it.next()).v;
                        if (r9gVar != null && r9gVar.e != null) {
                            r9gVar.n();
                        }
                    }
                    return;
                }
                return;
        }
        while (true) {
            try {
                synchronized (erg.a) {
                    while (erg.b == 0) {
                        erg.a.wait();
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

    public /* synthetic */ hja(Object obj, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }
}
