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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class gd4 {
    public static final ap3 a = new ap3((byte) 2);
    public static long b;
    public static long c;
    public static final HashMap d;
    public static final wq3 e;
    public static final HashMap f;
    public static final aj2 g;
    public static jd4 h;
    public static String i;
    public static final fj2 j;

    static {
        hs hsVar = hs.f;
        if (hsVar != null) {
            hsVar.d.add(new cd4());
        }
        d = new HashMap();
        e = new wq3("feedEvents", true);
        f = new HashMap();
        g = new aj2((byte) 28, false);
        j = new fj2((byte) 1);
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

    public static void c(int i2, jd4 jd4Var, String str) {
        h = str != null ? jd4Var : null;
        i = str;
        String i3 = i(i2);
        jd4 a2 = jd4.a(jd4Var.b());
        if (i3 != null) {
            e.postRunnable(new zc4(i3, a2, (byte) 1));
        }
    }

    public static boolean d(td9 td9Var) {
        if (td9Var != null && td9Var.isShown() && td9Var.getWidth() > 0) {
            float f2 = 1.0f;
            View view = td9Var;
            while (view != null) {
                f2 *= view.getAlpha();
                view = view.getParent() instanceof View ? (View) view.getParent() : null;
            }
            td9Var.getLocationInWindow(new int[2]);
            if (f2 >= 0.5f) {
                if (Math.min(td9Var.getWidth() + r2[0], td9Var.getRootView().getWidth()) - Math.max(r2[0], 0) >= td9Var.getWidth() / 2.0f) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean e(e eVar) {
        zo5 zo5Var = null;
        if ((eVar == null ? null : eVar.getParentActivity()) instanceof BubbleActivity) {
            if (a.E) {
                return false;
            }
        } else if (a.x) {
            return false;
        }
        zo5 parentLayout = eVar == null ? null : eVar.getParentLayout();
        LaunchActivity launchActivity = (eVar == null || !(eVar.getParentActivity() instanceof LaunchActivity)) ? null : (LaunchActivity) eVar.getParentActivity();
        ActionBarLayout actionBarLayout = launchActivity != null ? launchActivity.q0 : null;
        if (launchActivity != null) {
            ArrayList arrayList = launchActivity.Q;
            if (!arrayList.isEmpty()) {
                zo5Var = (zo5) a10.g(1, arrayList);
            }
        }
        if (parentLayout == null || parentLayout.getSafeLastFragment() != eVar || e.hasSheets(eVar) || b(eVar) || tla.A) {
            return false;
        }
        if (actionBarLayout != null && actionBarLayout != parentLayout && actionBarLayout.getLastFragment() != null) {
            return false;
        }
        if (zo5Var == null || zo5Var == parentLayout) {
            return (PhotoViewer.C0() && PhotoViewer.r0().V0()) ? false : true;
        }
        return false;
    }

    public static String f(e97 e97Var) {
        if (e97Var.t4() || e97Var.K2()) {
            return null;
        }
        return e97Var.h4() ? "round" : e97.u3(e97Var.k) ? "gif" : e97.L4(e97Var.k) ? MediaStreamTrack.VIDEO_TRACK_KIND : e97.R4(e97Var.k) ? "voice" : e97Var.F0() != null ? "document" : "photo";
    }

    public static int g(int i2) {
        return ConnectionsManager.getInstance(i2).getCurrentTime();
    }

    public static ld4 h(String str) {
        HashMap hashMap = f;
        if (hashMap.get(str) == null) {
            hashMap.put(str, new ld4(new ed4(str)));
        }
        return (ld4) hashMap.get(str);
    }

    public static String i(int i2) {
        nic h2 = nic.h(i2);
        if (!h2.o()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(h2.e());
        sb.append(ConnectionsManager.getInstance(i2).isTestBackend() ? "t" : "");
        return sb.toString();
    }

    public static TLRPC.InputPeer j(int i2, long j2, long j3, long j4, int i3) {
        TLRPC.Chat M0 = j3 != 0 ? null : kh7.s1(i2).M0(Long.valueOf(-j2));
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
        TLRPC.InputPeer j1 = j4 != 0 ? kh7.s1(i2).j1(j4) : null;
        if (j1 == null || (j1 instanceof TLRPC.TL_inputPeerEmpty)) {
            return null;
        }
        TLRPC.TL_inputPeerChannelFromMessage tL_inputPeerChannelFromMessage = new TLRPC.TL_inputPeerChannelFromMessage();
        tL_inputPeerChannelFromMessage.peer = j1;
        tL_inputPeerChannelFromMessage.msg_id = i3;
        tL_inputPeerChannelFromMessage.channel_id = -j2;
        return tL_inputPeerChannelFromMessage;
    }

    public static int k(String str, int i2, TLMethod tLMethod, RequestDelegate requestDelegate, int i3) {
        if (str == null || !str.equals(i(i2))) {
            return 0;
        }
        int[] iArr = {0};
        int sendRequestSync = ConnectionsManager.getInstance(i2).sendRequestSync(tLMethod, new vf7(i2, (Object) iArr, (Object) requestDelegate, (byte) 5), null, null, 2, ConnectionsManager.DEFAULT_DATACENTER_ID, 1, true);
        iArr[0] = sendRequestSync;
        j.a.add(new int[]{i2, sendRequestSync, i3});
        return iArr[0];
    }

    public static e l(e eVar) {
        ActionBarLayout actionBarLayout;
        LaunchActivity launchActivity = (eVar == null || !(eVar.getParentActivity() instanceof LaunchActivity)) ? null : (LaunchActivity) eVar.getParentActivity();
        if (launchActivity != null) {
            ArrayList arrayList = launchActivity.Q;
            if (!arrayList.isEmpty()) {
                return ((zo5) a10.g(1, arrayList)).getLastFragment();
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
