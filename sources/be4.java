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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class be4 {
    public static final d65 a = new d65((byte) 28);
    public static long b;
    public static long c;
    public static final HashMap d;
    public static final xr3 e;
    public static final HashMap f;
    public static final HashMap g;
    public static final vj2 h;
    public static ee4 i;
    public static String j;
    public static final ak2 k;

    static {
        byte b2 = 28;
        ts tsVar = ts.f;
        if (tsVar != null) {
            tsVar.d.add(new xd4());
        }
        d = new HashMap();
        e = new xr3("feedEvents", true);
        f = new HashMap();
        g = new HashMap();
        h = new vj2(b2, false);
        ak2 ak2Var = new ak2();
        ak2Var.a = new ArrayList();
        k = ak2Var;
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

    public static void c(int i2, ee4 ee4Var, String str) {
        i = str != null ? ee4Var : null;
        j = str;
        String i3 = i(i2);
        ee4 a2 = ee4.a(ee4Var.b());
        if (i3 != null) {
            e.postRunnable(new ud4(i3, a2, (byte) 1));
        }
    }

    public static boolean d(bi9 bi9Var) {
        if (bi9Var != null && bi9Var.isShown() && bi9Var.getWidth() > 0) {
            float f2 = 1.0f;
            View view = bi9Var;
            while (view != null) {
                f2 *= view.getAlpha();
                view = view.getParent() instanceof View ? (View) view.getParent() : null;
            }
            bi9Var.getLocationInWindow(new int[2]);
            if (f2 >= 0.5f) {
                if (Math.min(bi9Var.getWidth() + r2[0], bi9Var.getRootView().getWidth()) - Math.max(r2[0], 0) >= bi9Var.getWidth() / 2.0f) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean e(e eVar) {
        tr5 tr5Var = null;
        if ((eVar == null ? null : eVar.getParentActivity()) instanceof BubbleActivity) {
            if (a.E) {
                return false;
            }
        } else if (a.x) {
            return false;
        }
        tr5 parentLayout = eVar == null ? null : eVar.getParentLayout();
        LaunchActivity launchActivity = (eVar == null || !(eVar.getParentActivity() instanceof LaunchActivity)) ? null : (LaunchActivity) eVar.getParentActivity();
        ActionBarLayout actionBarLayout = launchActivity != null ? launchActivity.q0 : null;
        if (launchActivity != null) {
            ArrayList arrayList = launchActivity.Q;
            if (!arrayList.isEmpty()) {
                tr5Var = (tr5) o40.h(1, arrayList);
            }
        }
        if (parentLayout == null || parentLayout.getSafeLastFragment() != eVar || e.hasSheets(eVar) || b(eVar) || hqa.A) {
            return false;
        }
        if (actionBarLayout != null && actionBarLayout != parentLayout && actionBarLayout.getLastFragment() != null) {
            return false;
        }
        if (tr5Var == null || tr5Var == parentLayout) {
            return (PhotoViewer.D0() && PhotoViewer.s0().W0()) ? false : true;
        }
        return false;
    }

    public static String f(fc7 fc7Var) {
        if (fc7Var.C4() || fc7Var.P2()) {
            return null;
        }
        return fc7Var.q4() ? "round" : fc7.D3(fc7Var.k) ? "gif" : fc7.V4(fc7Var.k) ? MediaStreamTrack.VIDEO_TRACK_KIND : fc7.b5(fc7Var.k) ? "voice" : fc7Var.I0() != null ? "document" : "photo";
    }

    public static int g(int i2) {
        return ConnectionsManager.getInstance(i2).getCurrentTime();
    }

    public static ge4 h(String str) {
        HashMap hashMap = f;
        if (hashMap.get(str) == null) {
            hashMap.put(str, new ge4(new zd4(str)));
        }
        return (ge4) hashMap.get(str);
    }

    public static String i(int i2) {
        znc h2 = znc.h(i2);
        if (!h2.o()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(h2.e());
        sb.append(ConnectionsManager.getInstance(i2).isTestBackend() ? "t" : "");
        return sb.toString();
    }

    public static TLRPC.InputPeer j(int i2, long j2, long j3, long j4, int i3) {
        TLRPC.Chat M0 = j3 != 0 ? null : pk7.u1(i2).M0(Long.valueOf(-j2));
        if (M0 != null && !M0.min) {
            long j5 = M0.access_hash;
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
        TLRPC.InputPeer l1 = j4 != 0 ? pk7.u1(i2).l1(j4) : null;
        if (l1 == null || (l1 instanceof TLRPC.TL_inputPeerEmpty)) {
            return null;
        }
        TLRPC.TL_inputPeerChannelFromMessage tL_inputPeerChannelFromMessage = new TLRPC.TL_inputPeerChannelFromMessage();
        tL_inputPeerChannelFromMessage.peer = l1;
        tL_inputPeerChannelFromMessage.msg_id = i3;
        tL_inputPeerChannelFromMessage.channel_id = -j2;
        return tL_inputPeerChannelFromMessage;
    }

    public static int k(String str, int i2, TLMethod tLMethod, RequestDelegate requestDelegate, int i3) {
        if (str == null || !str.equals(i(i2))) {
            return 0;
        }
        int[] iArr = {0};
        int sendRequestSync = ConnectionsManager.getInstance(i2).sendRequestSync(tLMethod, new aj7(i2, (Object) iArr, (Object) requestDelegate, (byte) 5), null, null, 2, ConnectionsManager.DEFAULT_DATACENTER_ID, 1, true);
        iArr[0] = sendRequestSync;
        k.a.add(new int[]{i2, sendRequestSync, i3});
        return iArr[0];
    }

    public static e l(e eVar) {
        ActionBarLayout actionBarLayout;
        LaunchActivity launchActivity = (eVar == null || !(eVar.getParentActivity() instanceof LaunchActivity)) ? null : (LaunchActivity) eVar.getParentActivity();
        if (launchActivity != null) {
            ArrayList arrayList = launchActivity.Q;
            if (!arrayList.isEmpty()) {
                return ((tr5) o40.h(1, arrayList)).getLastFragment();
            }
            actionBarLayout = launchActivity.q0;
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
