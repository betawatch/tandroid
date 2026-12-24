// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class ui4 {
    public static final qb5 a = new qb5((byte) 29);
    public static long b;
    public static long c;
    public static final HashMap d;
    public static final qv3 e;
    public static final HashMap f;
    public static final HashMap g;
    public static final aj4 h;
    public static xi4 i;
    public static String j;
    public static final gm2 k;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        vt vtVar = vt.f;
        if (vtVar != null) {
            vtVar.d.add(new qi4());
        }
        d = new HashMap();
        e = new qv3("feedEvents", true);
        f = new HashMap();
        g = new HashMap();
        h = new aj4((byte) 0, (boolean) (0 == true ? 1 : 0));
        k = new gm2((byte) 1);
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

    public static void c(int i2, xi4 xi4Var, String str) {
        i = str != null ? xi4Var : null;
        j = str;
        String i3 = i(i2);
        xi4 a2 = xi4.a(xi4Var.b());
        if (i3 != null) {
            e.postRunnable(new oi4(i3, a2, (byte) 1));
        }
    }

    public static boolean d(uo9 uo9Var) {
        if (uo9Var != null && uo9Var.isShown() && uo9Var.getWidth() > 0) {
            float f2 = 1.0f;
            View view = uo9Var;
            while (view != null) {
                f2 *= view.getAlpha();
                view = view.getParent() instanceof View ? (View) view.getParent() : null;
            }
            uo9Var.getLocationInWindow(new int[2]);
            if (f2 >= 0.5f) {
                if (Math.min(uo9Var.getWidth() + r2[0], uo9Var.getRootView().getWidth()) - Math.max(r2[0], 0) >= uo9Var.getWidth() / 2.0f) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean e(e eVar) {
        hx5 hx5Var = null;
        if ((eVar == null ? null : eVar.getParentActivity()) instanceof BubbleActivity) {
            if (a.H) {
                return false;
            }
        } else if (a.x) {
            return false;
        }
        hx5 parentLayout = eVar == null ? null : eVar.getParentLayout();
        LaunchActivity launchActivity = (eVar == null || !(eVar.getParentActivity() instanceof LaunchActivity)) ? null : (LaunchActivity) eVar.getParentActivity();
        ActionBarLayout actionBarLayout = launchActivity != null ? launchActivity.t0 : null;
        if (launchActivity != null) {
            ArrayList arrayList = launchActivity.T;
            if (!arrayList.isEmpty()) {
                hx5Var = (hx5) y50.g(1, arrayList);
            }
        }
        if (parentLayout == null || parentLayout.getSafeLastFragment() != eVar || e.hasSheets(eVar) || b(eVar) || yxa.A) {
            return false;
        }
        if (actionBarLayout != null && actionBarLayout != parentLayout && actionBarLayout.getLastFragment() != null) {
            return false;
        }
        if (hx5Var == null || hx5Var == parentLayout) {
            return (PhotoViewer.D0() && PhotoViewer.r0().W0()) ? false : true;
        }
        return false;
    }

    public static String f(fi7 fi7Var) {
        if (fi7Var.E4() || fi7Var.T2()) {
            return null;
        }
        return fi7Var.s4() ? "round" : fi7.F3(fi7Var.k) ? "gif" : fi7.X4(fi7Var.k) ? MediaStreamTrack.VIDEO_TRACK_KIND : fi7.d5(fi7Var.k) ? "voice" : fi7Var.I0() != null ? "document" : "photo";
    }

    public static int g(int i2) {
        return ConnectionsManager.getInstance(i2).getCurrentTime();
    }

    public static zi4 h(String str) {
        HashMap hashMap = f;
        if (hashMap.get(str) == null) {
            hashMap.put(str, new zi4(new si4(str)));
        }
        return (zi4) hashMap.get(str);
    }

    public static String i(int i2) {
        hwc h2 = hwc.h(i2);
        if (!h2.o()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(h2.e());
        sb.append(ConnectionsManager.getInstance(i2).isTestBackend() ? "t" : "");
        return sb.toString();
    }

    public static TLRPC.InputPeer j(int i2, long j2, long j3, long j4, int i3) {
        TLRPC.Chat N0 = j3 != 0 ? null : pq7.v1(i2).N0(Long.valueOf(-j2));
        if (N0 != null && !N0.min) {
            long j5 = N0.access_hash;
            if (j5 != 0) {
                j3 = j5;
            }
        }
        if (j3 != 0) {
            TLRPC.TL_inputPeerChannel tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
            tL_inputPeerChannel.channel_id = -j2;
            tL_inputPeerChannel.access_hash = j3;
            return tL_inputPeerChannel;
        }
        TLRPC.InputPeer m1 = j4 != 0 ? pq7.v1(i2).m1(j4) : null;
        if (m1 == null || (m1 instanceof TLRPC.TL_inputPeerEmpty)) {
            return null;
        }
        TLRPC.TL_inputPeerChannelFromMessage tL_inputPeerChannelFromMessage = new TLRPC.TL_inputPeerChannelFromMessage();
        tL_inputPeerChannelFromMessage.peer = m1;
        tL_inputPeerChannelFromMessage.msg_id = i3;
        tL_inputPeerChannelFromMessage.channel_id = -j2;
        return tL_inputPeerChannelFromMessage;
    }

    public static int k(String str, int i2, TLMethod tLMethod, RequestDelegate requestDelegate, int i3) {
        if (str == null || !str.equals(i(i2))) {
            return 0;
        }
        int[] iArr = {0};
        int sendRequestSync = ConnectionsManager.getInstance(i2).sendRequestSync(tLMethod, new ap7(i2, (Object) iArr, (Object) requestDelegate, (byte) 5), null, null, 2, ConnectionsManager.DEFAULT_DATACENTER_ID, 1, true);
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
                return ((hx5) y50.g(1, arrayList)).getLastFragment();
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
