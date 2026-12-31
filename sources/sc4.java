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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class sc4 {
    public static final le9 a = new le9((byte) 1);
    public static long b;
    public static long c;
    public static final HashMap d;
    public static final uq3 e;
    public static final HashMap f;
    public static final HashMap g;
    public static final oj3 h;
    public static vc4 i;
    public static String j;
    public static final wc4 k;

    static {
        ht htVar = ht.f;
        if (htVar != null) {
            htVar.d.add(new qc4());
        }
        d = new HashMap();
        e = new uq3("feedEvents", true);
        f = new HashMap();
        g = new HashMap();
        h = new oj3((byte) 6, false);
        k = new wc4((byte) 0);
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

    public static void c(int i2, vc4 vc4Var, String str) {
        i = str != null ? vc4Var : null;
        j = str;
        String i3 = i(i2);
        vc4 a2 = vc4.a(vc4Var.b());
        if (i3 != null) {
            e.postRunnable(new oc4(i3, a2, (byte) 1));
        }
    }

    public static boolean d(rb9 rb9Var) {
        if (rb9Var != null && rb9Var.isShown() && rb9Var.getWidth() > 0) {
            float f2 = 1.0f;
            View view = rb9Var;
            while (view != null) {
                f2 *= view.getAlpha();
                view = view.getParent() instanceof View ? (View) view.getParent() : null;
            }
            rb9Var.getLocationInWindow(new int[2]);
            if (f2 >= 0.5f) {
                if (Math.min(rb9Var.getWidth() + r2[0], rb9Var.getRootView().getWidth()) - Math.max(r2[0], 0) >= rb9Var.getWidth() / 2.0f) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean e(e eVar) {
        fo5 fo5Var = null;
        if ((eVar == null ? null : eVar.getParentActivity()) instanceof BubbleActivity) {
            if (a.H) {
                return false;
            }
        } else if (a.x) {
            return false;
        }
        fo5 parentLayout = eVar == null ? null : eVar.getParentLayout();
        LaunchActivity launchActivity = (eVar == null || !(eVar.getParentActivity() instanceof LaunchActivity)) ? null : (LaunchActivity) eVar.getParentActivity();
        ActionBarLayout actionBarLayout = launchActivity != null ? launchActivity.t0 : null;
        if (launchActivity != null) {
            ArrayList arrayList = launchActivity.T;
            if (!arrayList.isEmpty()) {
                fo5Var = (fo5) c50.g(1, arrayList);
            }
        }
        if (parentLayout == null || parentLayout.getSafeLastFragment() != eVar || e.hasSheets(eVar) || b(eVar) || oia.A) {
            return false;
        }
        if (actionBarLayout != null && actionBarLayout != parentLayout && actionBarLayout.getLastFragment() != null) {
            return false;
        }
        if (fo5Var == null || fo5Var == parentLayout) {
            return (PhotoViewer.B0() && PhotoViewer.q0().W0()) ? false : true;
        }
        return false;
    }

    public static String f(z77 z77Var) {
        if (z77Var.G4() || z77Var.V2()) {
            return null;
        }
        return z77Var.u4() ? "round" : z77.H3(z77Var.k) ? "gif" : z77.Z4(z77Var.k) ? MediaStreamTrack.VIDEO_TRACK_KIND : z77.f5(z77Var.k) ? "voice" : z77Var.I0() != null ? "document" : "photo";
    }

    public static int g(int i2) {
        return ConnectionsManager.getInstance(i2).getCurrentTime();
    }

    public static yc4 h(String str) {
        HashMap hashMap = f;
        if (hashMap.get(str) == null) {
            hashMap.put(str, new yc4(new ud3(str)));
        }
        return (yc4) hashMap.get(str);
    }

    public static String i(int i2) {
        zhf h2 = zhf.h(i2);
        if (!h2.o()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(h2.e());
        sb.append(ConnectionsManager.getInstance(i2).isTestBackend() ? "t" : "");
        return sb.toString();
    }

    public static h4c j(int i2, long j2, long j3, long j4, int i3) {
        iqb O0 = j3 != 0 ? null : gg7.w1(i2).O0(Long.valueOf(-j2));
        if (O0 != null && !O0.min) {
            long j5 = O0.access_hash;
            if (j5 != 0) {
                j3 = j5;
            }
        }
        if (j3 != 0) {
            j4c j4cVar = new j4c();
            j4cVar.channel_id = -j2;
            j4cVar.access_hash = j3;
            return j4cVar;
        }
        h4c n1 = j4 != 0 ? gg7.w1(i2).n1(j4) : null;
        if (n1 == null || (n1 instanceof p4c)) {
            return null;
        }
        k4c k4cVar = new k4c();
        k4cVar.peer = n1;
        k4cVar.msg_id = i3;
        k4cVar.channel_id = -j2;
        return k4cVar;
    }

    public static int k(String str, int i2, TLMethod tLMethod, RequestDelegate requestDelegate, int i3) {
        if (str == null || !str.equals(i(i2))) {
            return 0;
        }
        int[] iArr = {0};
        int sendRequestSync = ConnectionsManager.getInstance(i2).sendRequestSync(tLMethod, new ue7(i2, (Object) iArr, (Object) requestDelegate, (byte) 5), null, null, 2, ConnectionsManager.DEFAULT_DATACENTER_ID, 1, true);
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
                return ((fo5) c50.g(1, arrayList)).getLastFragment();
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
