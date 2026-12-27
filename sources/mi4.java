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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class mi4 {
    public static final jq9 a = new jq9();
    public static long b;
    public static long c;
    public static final HashMap d;
    public static final jv3 e;
    public static final HashMap f;
    public static final HashMap g;
    public static final si4 h;
    public static pi4 i;
    public static String j;
    public static final wl2 k;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        tt ttVar = tt.f;
        if (ttVar != null) {
            ttVar.d.add(new ii4());
        }
        d = new HashMap();
        e = new jv3("feedEvents", true);
        f = new HashMap();
        g = new HashMap();
        h = new si4((byte) 0, (boolean) (0 == true ? 1 : 0));
        k = new wl2();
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

    public static void c(int i2, pi4 pi4Var, String str) {
        i = str != null ? pi4Var : null;
        j = str;
        String i3 = i(i2);
        pi4 a2 = pi4.a(pi4Var.b());
        if (i3 != null) {
            e.postRunnable(new gi4(i3, a2, (byte) 1));
        }
    }

    public static boolean d(pn9 pn9Var) {
        if (pn9Var != null && pn9Var.isShown() && pn9Var.getWidth() > 0) {
            float f2 = 1.0f;
            View view = pn9Var;
            while (view != null) {
                f2 *= view.getAlpha();
                view = view.getParent() instanceof View ? (View) view.getParent() : null;
            }
            pn9Var.getLocationInWindow(new int[2]);
            if (f2 >= 0.5f) {
                if (Math.min(pn9Var.getWidth() + r2[0], pn9Var.getRootView().getWidth()) - Math.max(r2[0], 0) >= pn9Var.getWidth() / 2.0f) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean e(e eVar) {
        ww5 ww5Var = null;
        if ((eVar == null ? null : eVar.getParentActivity()) instanceof BubbleActivity) {
            if (a.H) {
                return false;
            }
        } else if (a.x) {
            return false;
        }
        ww5 parentLayout = eVar == null ? null : eVar.getParentLayout();
        LaunchActivity launchActivity = (eVar == null || !(eVar.getParentActivity() instanceof LaunchActivity)) ? null : (LaunchActivity) eVar.getParentActivity();
        ActionBarLayout actionBarLayout = launchActivity != null ? launchActivity.t0 : null;
        if (launchActivity != null) {
            ArrayList arrayList = launchActivity.T;
            if (!arrayList.isEmpty()) {
                ww5Var = (ww5) w50.g(1, arrayList);
            }
        }
        if (parentLayout == null || parentLayout.getSafeLastFragment() != eVar || e.hasSheets(eVar) || b(eVar) || pwa.A) {
            return false;
        }
        if (actionBarLayout != null && actionBarLayout != parentLayout && actionBarLayout.getLastFragment() != null) {
            return false;
        }
        if (ww5Var == null || ww5Var == parentLayout) {
            return (PhotoViewer.D0() && PhotoViewer.s0().W0()) ? false : true;
        }
        return false;
    }

    public static String f(hh7 hh7Var) {
        if (hh7Var.E4() || hh7Var.T2()) {
            return null;
        }
        return hh7Var.s4() ? "round" : hh7.F3(hh7Var.k) ? "gif" : hh7.X4(hh7Var.k) ? MediaStreamTrack.VIDEO_TRACK_KIND : hh7.d5(hh7Var.k) ? "voice" : hh7Var.I0() != null ? "document" : "photo";
    }

    public static int g(int i2) {
        return ConnectionsManager.getInstance(i2).getCurrentTime();
    }

    public static ri4 h(String str) {
        HashMap hashMap = f;
        if (hashMap.get(str) == null) {
            hashMap.put(str, new ri4(new ki4(str)));
        }
        return (ri4) hashMap.get(str);
    }

    public static String i(int i2) {
        aee h2 = aee.h(i2);
        if (!h2.o()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(h2.e());
        sb.append(ConnectionsManager.getInstance(i2).isTestBackend() ? "t" : "");
        return sb.toString();
    }

    public static TLRPC.InputPeer j(int i2, long j2, long j3, long j4, int i3) {
        TLRPC.Chat O0 = j3 != 0 ? null : wp7.w1(i2).O0(Long.valueOf(-j2));
        if (O0 != null && !O0.min) {
            long j5 = O0.access_hash;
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
        TLRPC.InputPeer n1 = j4 != 0 ? wp7.w1(i2).n1(j4) : null;
        if (n1 == null || (n1 instanceof TLRPC.TL_inputPeerEmpty)) {
            return null;
        }
        TLRPC.TL_inputPeerChannelFromMessage tL_inputPeerChannelFromMessage = new TLRPC.TL_inputPeerChannelFromMessage();
        tL_inputPeerChannelFromMessage.peer = n1;
        tL_inputPeerChannelFromMessage.msg_id = i3;
        tL_inputPeerChannelFromMessage.channel_id = -j2;
        return tL_inputPeerChannelFromMessage;
    }

    public static int k(String str, int i2, TLMethod tLMethod, RequestDelegate requestDelegate, int i3) {
        if (str == null || !str.equals(i(i2))) {
            return 0;
        }
        int[] iArr = {0};
        int sendRequestSync = ConnectionsManager.getInstance(i2).sendRequestSync(tLMethod, new io7(i2, (Object) iArr, (Object) requestDelegate, (byte) 5), null, null, 2, ConnectionsManager.DEFAULT_DATACENTER_ID, 1, true);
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
                return ((ww5) w50.g(1, arrayList)).getLastFragment();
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
