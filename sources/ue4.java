// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class ue4 {
    public static final di9 a = new di9((byte) 2);
    public static long b;
    public static long c;
    public static final HashMap d;
    public static final js3 e;
    public static final HashMap f;
    public static final HashMap g;
    public static final dy3 h;
    public static xe4 i;
    public static String j;
    public static final ye4 k;

    static {
        ft ftVar = ft.f;
        if (ftVar != null) {
            ftVar.d.add(new qe4());
        }
        d = new HashMap();
        e = new js3("feedEvents", true);
        f = new HashMap();
        g = new HashMap();
        h = new dy3((byte) 4, false);
        k = new ye4((byte) 0);
    }

    public static void a(ArrayList arrayList) {
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            int[] iArr = (int[]) obj;
            ConnectionsManager.getInstance(iArr[0]).cancelRequest(iArr[1], false);
        }
    }

    public static boolean b(e eVar) {
        return eVar.getVisibleDialog() != null && eVar.getVisibleDialog().isShowing();
    }

    public static void c(int i2, xe4 xe4Var, String str) {
        i = str != null ? xe4Var : null;
        j = str;
        String i3 = i(i2);
        xe4 a2 = xe4.a(xe4Var.b());
        if (i3 != null) {
            e.postRunnable(new oe4(i3, a2, (byte) 1));
        }
    }

    public static boolean d(kf9 kf9Var) {
        if (kf9Var != null && kf9Var.isShown() && kf9Var.getWidth() > 0) {
            float f2 = 1.0f;
            View view = kf9Var;
            while (view != null) {
                f2 *= view.getAlpha();
                view = view.getParent() instanceof View ? (View) view.getParent() : null;
            }
            kf9Var.getLocationInWindow(new int[2]);
            if (f2 >= 0.5f) {
                if (Math.min(kf9Var.getWidth() + r2[0], kf9Var.getRootView().getWidth()) - Math.max(r2[0], 0) >= kf9Var.getWidth() / 2.0f) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean e(e eVar) {
        jr5 jr5Var = null;
        if ((eVar == null ? null : eVar.getParentActivity()) instanceof BubbleActivity) {
            if (a.H) {
                return false;
            }
        } else if (a.x) {
            return false;
        }
        jr5 parentLayout = eVar == null ? null : eVar.getParentLayout();
        LaunchActivity launchActivity = (eVar == null || !(eVar.getParentActivity() instanceof LaunchActivity)) ? null : (LaunchActivity) eVar.getParentActivity();
        ActionBarLayout actionBarLayout = launchActivity != null ? launchActivity.t0 : null;
        if (launchActivity != null) {
            ArrayList arrayList = launchActivity.T;
            if (!arrayList.isEmpty()) {
                jr5Var = (jr5) h50.g(1, arrayList);
            }
        }
        if (parentLayout == null || parentLayout.getSafeLastFragment() != eVar || e.hasSheets(eVar) || b(eVar) || fna.A) {
            return false;
        }
        if (actionBarLayout != null && actionBarLayout != parentLayout && actionBarLayout.getLastFragment() != null) {
            return false;
        }
        if (jr5Var == null || jr5Var == parentLayout) {
            return (PhotoViewer.D0() && PhotoViewer.s0().W0()) ? false : true;
        }
        return false;
    }

    public static String f(xa7 xa7Var) {
        if (xa7Var.F4() || xa7Var.U2()) {
            return null;
        }
        return xa7Var.t4() ? "round" : xa7.G3(xa7Var.k) ? "gif" : xa7.Y4(xa7Var.k) ? MediaStreamTrack.VIDEO_TRACK_KIND : xa7.e5(xa7Var.k) ? "voice" : xa7Var.I0() != null ? "document" : "photo";
    }

    public static int g(int i2) {
        return ConnectionsManager.getInstance(i2).getCurrentTime();
    }

    public static af4 h(String str) {
        HashMap hashMap = f;
        if (hashMap.get(str) == null) {
            hashMap.put(str, new af4(new se4(str)));
        }
        return (af4) hashMap.get(str);
    }

    public static String i(int i2) {
        b6f h2 = b6f.h(i2);
        if (!h2.o()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(h2.e());
        sb.append(ConnectionsManager.getInstance(i2).isTestBackend() ? "t" : "");
        return sb.toString();
    }

    public static p5c j(int i2, long j2, long j3, long j4, int i3) {
        tub O0 = j3 != 0 ? null : gj7.w1(i2).O0(Long.valueOf(-j2));
        if (O0 != null && !O0.min) {
            long j5 = O0.access_hash;
            if (j5 != 0) {
                j3 = j5;
            }
        }
        if (j3 != 0) {
            r5c r5cVar = new r5c();
            r5cVar.channel_id = -j2;
            r5cVar.access_hash = j3;
            return r5cVar;
        }
        p5c n1 = j4 != 0 ? gj7.w1(i2).n1(j4) : null;
        if (n1 == null || (n1 instanceof x5c)) {
            return null;
        }
        s5c s5cVar = new s5c();
        s5cVar.peer = n1;
        s5cVar.msg_id = i3;
        s5cVar.channel_id = -j2;
        return s5cVar;
    }

    public static int k(String str, int i2, TLMethod tLMethod, RequestDelegate requestDelegate, int i3) {
        if (str == null || !str.equals(i(i2))) {
            return 0;
        }
        int[] iArr = {0};
        int sendRequestSync = ConnectionsManager.getInstance(i2).sendRequestSync(tLMethod, new uh7(i2, (Object) iArr, (Object) requestDelegate, (byte) 5), null, null, 2, ConnectionsManager.DEFAULT_DATACENTER_ID, 1, true);
        iArr[0] = sendRequestSync;
        k.a.add(new int[]{i2, sendRequestSync, i3});
        return iArr[0];
    }

    public static e l(e eVar) {
        ActionBarLayout actionBarLayout;
        LaunchActivity launchActivity = (eVar == null || !(eVar.getParentActivity() instanceof LaunchActivity)) ? null : (LaunchActivity) eVar.getParentActivity();
        if (launchActivity != null) {
            ArrayList arrayList = launchActivity.T;
            if (!arrayList.isEmpty()) {
                return ((jr5) h50.g(1, arrayList)).getLastFragment();
            }
            actionBarLayout = launchActivity.t0;
        } else {
            actionBarLayout = null;
        }
        if (actionBarLayout != null && actionBarLayout.getLastFragment() != null) {
            return actionBarLayout.getLastFragment();
        }
        if (eVar == null || eVar.getParentLayout() == null) {
            return null;
        }
        return eVar.getParentLayout().getSafeLastFragment();
    }
}
