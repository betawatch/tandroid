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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class ab4 {
    public static final sa9 a = new sa9((byte) 2);
    public static long b;
    public static long c;
    public static final HashMap d;
    public static final lp3 e;
    public static final HashMap f;
    public static final HashMap g;
    public static final nf3 h;
    public static db4 i;
    public static String j;
    public static final o53 k;

    static {
        ht htVar = ht.f;
        if (htVar != null) {
            htVar.d.add(new xa4());
        }
        d = new HashMap();
        e = new lp3("feedEvents", true);
        f = new HashMap();
        g = new HashMap();
        h = new nf3((byte) 7, false);
        k = new o53((byte) 7);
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

    public static void c(int i2, db4 db4Var, String str) {
        i = str != null ? db4Var : null;
        j = str;
        String i3 = i(i2);
        db4 a2 = db4.a(db4Var.b());
        if (i3 != null) {
            e.postRunnable(new va4(i3, a2, (byte) 1));
        }
    }

    public static boolean d(View view) {
        if (view != null && view.isShown() && view.getWidth() > 0) {
            float f2 = 1.0f;
            View view2 = view;
            while (view2 != null) {
                f2 *= view2.getAlpha();
                view2 = view2.getParent() instanceof View ? (View) view2.getParent() : null;
            }
            view.getLocationInWindow(new int[2]);
            if (f2 >= 0.5f) {
                if (Math.min(view.getWidth() + r2[0], view.getRootView().getWidth()) - Math.max(r2[0], 0) >= view.getWidth() / 2.0f) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean e(e eVar) {
        hm5 hm5Var = null;
        if ((eVar == null ? null : eVar.getParentActivity()) instanceof BubbleActivity) {
            if (a.H) {
                return false;
            }
        } else if (a.x) {
            return false;
        }
        hm5 parentLayout = eVar == null ? null : eVar.getParentLayout();
        LaunchActivity launchActivity = (eVar == null || !(eVar.getParentActivity() instanceof LaunchActivity)) ? null : (LaunchActivity) eVar.getParentActivity();
        ActionBarLayout actionBarLayout = launchActivity != null ? launchActivity.t0 : null;
        if (launchActivity != null) {
            ArrayList arrayList = launchActivity.T;
            if (!arrayList.isEmpty()) {
                hm5Var = (hm5) b50.g(1, arrayList);
            }
        }
        if (parentLayout == null || parentLayout.getSafeLastFragment() != eVar || e.hasSheets(eVar) || b(eVar) || yda.A) {
            return false;
        }
        if (actionBarLayout != null && actionBarLayout != parentLayout && actionBarLayout.getLastFragment() != null) {
            return false;
        }
        if (hm5Var == null || hm5Var == parentLayout) {
            return (PhotoViewer.D0() && PhotoViewer.s0().W0()) ? false : true;
        }
        return false;
    }

    public static String f(n57 n57Var) {
        if (n57Var.G4() || n57Var.V2()) {
            return null;
        }
        return n57Var.u4() ? "round" : n57.H3(n57Var.k) ? "gif" : n57.Z4(n57Var.k) ? MediaStreamTrack.VIDEO_TRACK_KIND : n57.f5(n57Var.k) ? "voice" : n57Var.I0() != null ? "document" : "photo";
    }

    public static int g(int i2) {
        return ConnectionsManager.getInstance(i2).getCurrentTime();
    }

    public static fb4 h(String str) {
        HashMap hashMap = f;
        if (hashMap.get(str) == null) {
            hashMap.put(str, new fb4(new za4(str, (byte) 0)));
        }
        return (fb4) hashMap.get(str);
    }

    public static String i(int i2) {
        yhf h2 = yhf.h(i2);
        if (!h2.o()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(h2.e());
        sb.append(ConnectionsManager.getInstance(i2).isTestBackend() ? "t" : "");
        return sb.toString();
    }

    public static r2c j(int i2, long j2, long j3, long j4, int i3) {
        jlb O0 = j3 != 0 ? null : rd7.w1(i2).O0(Long.valueOf(-j2));
        if (O0 != null && !O0.min) {
            long j5 = O0.access_hash;
            if (j5 != 0) {
                j3 = j5;
            }
        }
        if (j3 != 0) {
            t2c t2cVar = new t2c();
            t2cVar.channel_id = -j2;
            t2cVar.access_hash = j3;
            return t2cVar;
        }
        r2c n1 = j4 != 0 ? rd7.w1(i2).n1(j4) : null;
        if (n1 == null || (n1 instanceof z2c)) {
            return null;
        }
        u2c u2cVar = new u2c();
        u2cVar.peer = n1;
        u2cVar.msg_id = i3;
        u2cVar.channel_id = -j2;
        return u2cVar;
    }

    public static int k(String str, int i2, TLMethod tLMethod, RequestDelegate requestDelegate, int i3) {
        if (str == null || !str.equals(i(i2))) {
            return 0;
        }
        int[] iArr = {0};
        int sendRequestSync = ConnectionsManager.getInstance(i2).sendRequestSync(tLMethod, new gc7(i2, (Object) iArr, (Object) requestDelegate, (byte) 5), null, null, 2, ConnectionsManager.DEFAULT_DATACENTER_ID, 1, true);
        iArr[0] = sendRequestSync;
        ((ArrayList) k.b).add(new int[]{i2, sendRequestSync, i3});
        return iArr[0];
    }

    public static e l(e eVar) {
        ActionBarLayout actionBarLayout;
        LaunchActivity launchActivity = (eVar == null || !(eVar.getParentActivity() instanceof LaunchActivity)) ? null : (LaunchActivity) eVar.getParentActivity();
        if (launchActivity != null) {
            ArrayList arrayList = launchActivity.T;
            if (!arrayList.isEmpty()) {
                return ((hm5) b50.g(1, arrayList)).getLastFragment();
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
