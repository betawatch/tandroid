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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class si4 {
    public static final ob5 a = new ob5((byte) 29);
    public static long b;
    public static long c;
    public static final HashMap d;
    public static final ov3 e;
    public static final HashMap f;
    public static final HashMap g;
    public static final yi4 h;
    public static vi4 i;
    public static String j;
    public static final em2 k;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        vt vtVar = vt.f;
        if (vtVar != null) {
            vtVar.d.add(new oi4());
        }
        d = new HashMap();
        e = new ov3("feedEvents", true);
        f = new HashMap();
        g = new HashMap();
        h = new yi4((byte) 0, (boolean) (0 == true ? 1 : 0));
        k = new em2((byte) 1);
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

    public static void c(int i2, vi4 vi4Var, String str) {
        i = str != null ? vi4Var : null;
        j = str;
        String i3 = i(i2);
        vi4 a2 = vi4.a(vi4Var.b());
        if (i3 != null) {
            e.postRunnable(new mi4(i3, a2, (byte) 1));
        }
    }

    public static boolean d(un9 un9Var) {
        if (un9Var != null && un9Var.isShown() && un9Var.getWidth() > 0) {
            float f2 = 1.0f;
            View view = un9Var;
            while (view != null) {
                f2 *= view.getAlpha();
                view = view.getParent() instanceof View ? (View) view.getParent() : null;
            }
            un9Var.getLocationInWindow(new int[2]);
            if (f2 >= 0.5f) {
                if (Math.min(un9Var.getWidth() + r2[0], un9Var.getRootView().getWidth()) - Math.max(r2[0], 0) >= un9Var.getWidth() / 2.0f) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean e(e eVar) {
        dx5 dx5Var = null;
        if ((eVar == null ? null : eVar.getParentActivity()) instanceof BubbleActivity) {
            if (a.H) {
                return false;
            }
        } else if (a.x) {
            return false;
        }
        dx5 parentLayout = eVar == null ? null : eVar.getParentLayout();
        LaunchActivity launchActivity = (eVar == null || !(eVar.getParentActivity() instanceof LaunchActivity)) ? null : (LaunchActivity) eVar.getParentActivity();
        ActionBarLayout actionBarLayout = launchActivity != null ? launchActivity.t0 : null;
        if (launchActivity != null) {
            ArrayList arrayList = launchActivity.T;
            if (!arrayList.isEmpty()) {
                dx5Var = (dx5) y50.g(1, arrayList);
            }
        }
        if (parentLayout == null || parentLayout.getSafeLastFragment() != eVar || e.hasSheets(eVar) || b(eVar) || xwa.A) {
            return false;
        }
        if (actionBarLayout != null && actionBarLayout != parentLayout && actionBarLayout.getLastFragment() != null) {
            return false;
        }
        if (dx5Var == null || dx5Var == parentLayout) {
            return (PhotoViewer.D0() && PhotoViewer.r0().W0()) ? false : true;
        }
        return false;
    }

    public static String f(qh7 qh7Var) {
        if (qh7Var.E4() || qh7Var.T2()) {
            return null;
        }
        return qh7Var.s4() ? "round" : qh7.F3(qh7Var.k) ? "gif" : qh7.X4(qh7Var.k) ? MediaStreamTrack.VIDEO_TRACK_KIND : qh7.d5(qh7Var.k) ? "voice" : qh7Var.I0() != null ? "document" : "photo";
    }

    public static int g(int i2) {
        return ConnectionsManager.getInstance(i2).getCurrentTime();
    }

    public static xi4 h(String str) {
        HashMap hashMap = f;
        if (hashMap.get(str) == null) {
            hashMap.put(str, new xi4(new qi4(str)));
        }
        return (xi4) hashMap.get(str);
    }

    public static String i(int i2) {
        yuc h2 = yuc.h(i2);
        if (!h2.o()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(h2.e());
        sb.append(ConnectionsManager.getInstance(i2).isTestBackend() ? "t" : "");
        return sb.toString();
    }

    public static TLRPC.InputPeer j(int i2, long j2, long j3, long j4, int i3) {
        TLRPC.Chat O0 = j3 != 0 ? null : cq7.w1(i2).O0(Long.valueOf(-j2));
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
        TLRPC.InputPeer n1 = j4 != 0 ? cq7.w1(i2).n1(j4) : null;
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
        int sendRequestSync = ConnectionsManager.getInstance(i2).sendRequestSync(tLMethod, new no7(i2, (Object) iArr, (Object) requestDelegate, (byte) 5), null, null, 2, ConnectionsManager.DEFAULT_DATACENTER_ID, 1, true);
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
                return ((dx5) y50.g(1, arrayList)).getLastFragment();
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
