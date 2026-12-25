// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_feed_getFeed;
import org.telegram.tlgen.TLMethod_feed_getForYou;
import org.telegram.tlgen.TLMethod_feed_getInterestCategories;
import org.telegram.tlgen.TLMethod_feed_getSettings;
import org.telegram.tlgen.TLMethod_feed_getSponsoredMessages;
import org.telegram.tlgen.TLMethod_feed_setInterestCategories;
import org.telegram.tlgen.TLMethod_messages_clickSponsoredMessage;
import org.telegram.tlgen.TLMethod_messages_reportSponsoredMessage;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class o08 extends e implements ow6, r28, eod {
    public static final ti4 J0 = new ti4(null, 0, null);
    public int A0;
    public boolean B0;
    public boolean C0;
    public int D0;
    public ss5 E0;
    public final HashMap F0;
    public final int[] G0;
    public rp3 H;
    public wb H0;
    public float I;
    public jo0 I0;
    public ValueAnimator J;
    public int K;
    public s79 L;
    public d81 M;
    public Boolean N;
    public e08 O;
    public c4b P;
    public boolean Q;
    public boolean R;
    public int S;
    public int T;
    public String U;
    public oz7 V;
    public b4b W;
    public boolean X;
    public final l08 Y;
    public final HashMap Z;
    public fb5 a;
    public final HashMap a0;
    public final k08[] b;
    public final g08[] b0;
    public final ArrayList c;
    public final ri4[] c0;
    public final HashSet d;
    public final oz7 d0;
    public final HashSet e;
    public final cj4 e0;
    public boolean f;
    public String f0;
    public boolean g0;
    public boolean h;
    public int h0;
    public long i0;
    public boolean j0;
    public int k0;
    public boolean l0;
    public boolean m0;
    public boolean n;
    public byte n0;
    public final HashSet o0;
    public final HashSet p0;
    public int q0;
    public boolean r;
    public boolean r0;
    public boolean s;
    public HashSet s0;
    public final w18 t0;
    public boolean u0;
    public boolean v0;
    public int w;
    public final HashSet w0;
    public eu1 x;
    public final q08[] x0;
    public c08 y;
    public vi9 y0;
    public vi9 z0;

    public o08() {
        super(null);
        byte b = 1;
        this.b = new k08[]{new k08(), new k08(), new k08()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.w = xwa.S0;
        this.U = "";
        boolean z = cq7.g1().getBoolean("news_expanded", false);
        this.X = z;
        float f = z ? 1.0f : 0.0f;
        this.Y = new l08(this, f, f);
        this.Z = new HashMap();
        this.a0 = new HashMap();
        this.b0 = new g08[3];
        this.c0 = new ri4[3];
        this.d0 = new oz7(this, (byte) 12);
        this.e0 = new cj4(new fv3((byte) 28), new ng3(si4.i(this.currentAccount), b));
        this.h0 = -1;
        this.o0 = new HashSet();
        this.p0 = new HashSet();
        this.q0 = 1;
        this.t0 = new w18(this.currentAccount, new pz7(this, (byte) 5));
        this.w0 = new HashSet();
        this.x0 = new q08[2];
        this.A0 = -1;
        this.D0 = -1;
        this.F0 = new HashMap();
        this.G0 = new int[]{-1, -1, -1};
    }

    public static String I1(int i, qh7 qh7Var) {
        return i + "_" + qh7.E0(qh7Var.k) + "_" + qh7Var.i1();
    }

    public static String M1(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(qh7.E0(message));
        sb.append(":");
        if (message.grouped_id != 0) {
            valueOf = "g" + message.grouped_id;
        } else {
            valueOf = Integer.valueOf(message.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static String N1(k08 k08Var, int i) {
        ArrayList arrayList = k08Var.a;
        HashSet hashSet = k08Var.b;
        qh7 qh7Var = (qh7) arrayList.remove(i);
        ArrayList arrayList2 = (ArrayList) k08Var.c.remove(qh7Var);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                qh7 qh7Var2 = (qh7) obj;
                if (qh7Var2 != null && qh7Var2.k != null) {
                    hashSet.remove(qh7.E0(qh7Var2.k) + ":" + qh7Var2.k.id);
                }
            }
        } else {
            hashSet.remove(qh7.E0(qh7Var.k) + ":" + qh7Var.k.id);
        }
        String M1 = M1(qh7Var.k);
        k08Var.d.remove(M1);
        k08Var.e.remove(M1);
        return M1;
    }

    public static boolean W0(k08 k08Var) {
        ArrayList arrayList = k08Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof TL_feed.TL_feedItemInterestCategories) {
                return true;
            }
        }
        return false;
    }

    public static boolean X0(k08 k08Var) {
        ArrayList arrayList = k08Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof qh7) {
                return true;
            }
        }
        return false;
    }

    public static float Z0(View view, float f) {
        int height;
        if (view instanceof vh4) {
            vh4 vh4Var = (vh4) view;
            if (f < 0.0f) {
                f = vh4Var.getProgress();
            }
            height = cn.Y1(Math.max(0.0f, Math.min(1.0f, f)), vh4Var.k0, vh4Var.l0);
        } else {
            if (view instanceof eh4) {
                eh4 eh4Var = (eh4) view;
                if (f < 0.0f) {
                    f = eh4Var.getProgress();
                }
                return (1.0f - eh4Var.j0) * cn.Y1(Math.max(0.0f, Math.min(1.0f, f)), eh4Var.V.p, eh4Var.W.p);
            }
            height = view.getHeight();
        }
        return height;
    }

    public static boolean d1(TL_feed.FeedPosition feedPosition, TL_feed.FeedPosition feedPosition2) {
        int i;
        int i2;
        if (feedPosition2 == null || (i = feedPosition.date) > (i2 = feedPosition2.date)) {
            return true;
        }
        return i == i2 && feedPosition.id > feedPosition2.id;
    }

    public static void f2(k08 k08Var) {
        ArrayList arrayList = k08Var.a;
        int i = 0;
        int i2 = 0;
        while (i < arrayList.size()) {
            if ((arrayList.get(i) instanceof qh7) && (i2 = i2 + 1) > 300) {
                N1(k08Var, i);
                i--;
            }
            i++;
        }
    }

    public static void o0(ii4 ii4Var, int i, HashSet hashSet) {
        ArrayList arrayList = ii4Var.i;
        String l = w18.l(i);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(l);
        String l2 = w18.l(i);
        ArrayList arrayList3 = new ArrayList();
        ArrayList o = yoc.o(l2);
        int size = o.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = o.get(i3);
            i3++;
            String i4 = w18.i(((qoc) obj).a);
            if (!i4.isEmpty() && !i4.equals(l2) && !arrayList3.contains(i4)) {
                arrayList3.add(i4);
            }
        }
        String language = Locale.getDefault().getLanguage();
        String lowerCase = TextUtils.isEmpty(language) ? "en" : language.toLowerCase();
        if (!lowerCase.equals(l2) && !arrayList3.contains(lowerCase)) {
            arrayList3.add(0, lowerCase);
        }
        int size2 = arrayList3.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayList3.get(i5);
            i5++;
            String str = (String) obj2;
            if (!arrayList2.contains(str)) {
                arrayList2.add(str);
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (!arrayList2.contains(str2)) {
                arrayList2.add(str2);
            }
        }
        int size3 = arrayList2.size();
        while (i2 < size3) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            String str3 = (String) obj3;
            String H0 = onc.H0(str3);
            if (H0 == null) {
                H0 = str3;
            }
            arrayList.add(new gi4(H0, str3, null));
            if (str3.equals(l) || hashSet.contains(str3)) {
                ii4Var.j.add(str3);
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(uo6.M0(2131747830, null).concat(" ￼"));
        nr2 nr2Var = new nr2(R.drawable.news_chevron_down, 2);
        nr2Var.c(cn.M(12.0f));
        spannableStringBuilder.setSpan(nr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        arrayList.add(new gi4(spannableStringBuilder, "more", null));
    }

    public static void q0(ViewGroup viewGroup, boolean z) {
        viewGroup.animate().cancel();
        if (z) {
            viewGroup.setVisibility(0);
        }
        viewGroup.animate().alpha(z ? 1.0f : 0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(k93.h).withEndAction(z ? null : new r17(viewGroup, (byte) 24)).start();
    }

    public static void w0(k08 k08Var, List list, ti4 ti4Var) {
        HashMap hashMap = k08Var.d;
        if (ti4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(M1(message))) {
                    hashMap.put(M1(message), ti4Var);
                }
            }
        }
    }

    public final g08 A0(int i) {
        int U;
        j08 j08Var = this.b[i].h;
        if (j08Var == null || j08Var.getChildCount() == 0 || !j08Var.canScrollVertically(-1)) {
            return null;
        }
        float height = (j08Var.getHeight() - j08Var.getPaddingBottom()) / 2.0f;
        for (int i2 = 0; i2 < j08Var.getChildCount(); i2++) {
            View childAt = j08Var.getChildAt(i2);
            if (childAt.getTop() <= height && childAt.getBottom() >= height && (U = RecyclerView.U(childAt)) != -1) {
                g08 g08Var = new g08();
                g08Var.e = U;
                g08Var.f = height;
                g08Var.g = ((childAt.getBottom() + childAt.getTop()) / 2.0f) - height;
                return g08Var;
            }
        }
        return null;
    }

    public final void A1(int i) {
        if (this.h) {
            return;
        }
        if (i == 0) {
            G1();
            return;
        }
        if (i == 1) {
            k08[] k08VarArr = this.b;
            k08 k08Var = k08VarArr[1];
            if (!k08Var.E) {
                k08Var.G = true;
                return;
            }
            k08Var.G = false;
            if (!X0(k08Var) || k08Var.t || k08Var.F) {
                return;
            }
            k08 k08Var2 = k08VarArr[1];
            k08Var2.F = true;
            TLMethod_feed_getFeed tLMethod_feed_getFeed = new TLMethod_feed_getFeed();
            tLMethod_feed_getFeed.limit = 30;
            tLMethod_feed_getFeed.offset_position = null;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_feed_getFeed, new ao7(this, k08Var2, (byte) 2)), this.classGuid);
        }
    }

    public final void B0(int i, qh7 qh7Var) {
        String j;
        String str;
        TLRPC.Message message;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        w18 w18Var = this.t0;
        if (i != 0 || qh7Var == null || w18Var.k(qh7Var.k) != 2 || (j = w18Var.j(qh7Var.k)) == null || "?".equals(j)) {
            return;
        }
        yoc yocVar = getMessagesController().o4;
        String l = w18.l(this.currentAccount);
        yocVar.getClass();
        StringBuilder sb = new StringBuilder("opened ");
        if (qh7Var == null) {
            str = null;
        } else {
            str = qh7.E0(qh7Var.k) + "_" + qh7Var.i1();
        }
        jz6.w(sb, str, " ", j, ">");
        sb.append(l);
        sb.append(" text=");
        sb.append((qh7Var == null || qh7Var.k.translatedText == null) ? false : true);
        sb.append(" tlang=");
        sb.append(qh7Var != null ? qh7Var.k.translatedToLanguage : null);
        sb.append(" edit=");
        sb.append(qh7Var == null ? 0 : qh7Var.k.edit_date);
        Log.d("NEWSTR", sb.toString());
        if (qh7Var == null || qh7Var.k == null || TextUtils.isEmpty(j) || TextUtils.isEmpty(l) || j.equals(l) || (tL_textWithEntities = (message = qh7Var.k).translatedText) == null || TextUtils.isEmpty(tL_textWithEntities.text) || !l.equals(message.translatedToLanguage)) {
            return;
        }
        long E0 = qh7.E0(qh7Var.k);
        roc rocVar = new roc();
        rocVar.a = message.edit_date;
        rocVar.b = j;
        rocVar.c = l;
        rocVar.d = message.translatedText;
        synchronized (yocVar.w) {
            yocVar.w.put(E0 + "_" + message.id, rocVar);
        }
        Log.d("NEWSTR", "premium=" + yocVar.getUserConfig().p() + " chatTr=" + yocVar.r() + " avail=" + yocVar.v(E0) + " hasSetting=" + yocVar.a.indexOfKey(E0) + " hidden=" + yocVar.z(E0) + " restricted=" + yocVar.w(j) + " chatTo=" + yocVar.m(E0));
        if (!yocVar.getUserConfig().p() || !yocVar.r() || !yocVar.v(E0) || yocVar.a.indexOfKey(E0) >= 0 || yocVar.z(E0) || yocVar.w(j)) {
            return;
        }
        synchronized (yocVar) {
            yocVar.b.add(Long.valueOf(E0));
            yocVar.e.put(Long.valueOf(E0), j);
            if (!l.equals(yocVar.m(E0))) {
                yocVar.d.put(Long.valueOf(E0), l);
            }
            yocVar.a.put(E0, Boolean.TRUE);
        }
        yocVar.I();
        ArrayList arrayList = (ArrayList) yocVar.n.X.f(E0);
        if (arrayList != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                qh7 qh7Var2 = (qh7) obj;
                if (qh7Var2 != null && yocVar.a(qh7Var2.k) && qh7Var2.u6(false)) {
                    v28.f(yocVar.currentAccount).k(2, 0);
                }
            }
        }
        v28.f(yocVar.currentAccount).k(v28.R1, Long.valueOf(E0), Boolean.TRUE);
    }

    public final void B1() {
        int i = 0;
        k08 k08Var = this.b[0];
        while (true) {
            j08 j08Var = k08Var.h;
            if (j08Var == null || i >= j08Var.getChildCount()) {
                return;
            }
            View childAt = k08Var.h.getChildAt(i);
            if (childAt instanceof vh4) {
                vh4 vh4Var = (vh4) childAt;
                if (vh4Var.getMessage() != null) {
                    k08Var.g.add(M1(vh4Var.getMessage().k));
                }
            }
            i++;
        }
    }

    public final void C0() {
        int i = this.w;
        int i2 = xwa.S0;
        if (i != i2) {
            this.w = i2;
            for (k08 k08Var : this.b) {
                j08 j08Var = k08Var.h;
                if (j08Var != null) {
                    j08Var.getRecycledViewPool().a();
                    for (int i3 = 0; i3 < k08Var.h.getChildCount(); i3++) {
                        View childAt = k08Var.h.getChildAt(i3);
                        if (childAt instanceof vh4) {
                            vh4 vh4Var = (vh4) childAt;
                            if (vh4Var.J0 != xwa.S0) {
                                qh7 qh7Var = vh4Var.U;
                                if (qh7Var != null) {
                                    vh4Var.x(qh7Var, vh4Var.V);
                                } else {
                                    vh4Var.a();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void C1() {
        if (this.h) {
            return;
        }
        D1();
        l08 l08Var = this.Y;
        if (l08Var.b()) {
            return;
        }
        Iterator it = this.Z.values().iterator();
        boolean z = false;
        while (it.hasNext()) {
            l08 l08Var2 = (l08) it.next();
            if (l08Var2.b()) {
                z = true;
            } else if (l08Var2.b == l08Var.b) {
                it.remove();
            }
        }
        Iterator it2 = this.a0.values().iterator();
        while (it2.hasNext()) {
            z |= ((l08) it2.next()).b();
        }
        if (z) {
            return;
        }
        Arrays.fill(this.b0, (Object) null);
        k08[] k08VarArr = this.b;
        for (k08 k08Var : k08VarArr) {
            j08 j08Var = k08Var.h;
            if (k09.B(j08Var)) {
                int i = j08.G3;
                j08Var.U1();
            }
        }
        for (int i2 = 0; i2 < k08VarArr.length; i2++) {
            J1(i2);
            H1(i2);
        }
    }

    public final void D0(int i) {
        k08 k08Var = this.b[i];
        k08Var.a.clear();
        k08Var.b.clear();
        k08Var.c.clear();
        k08Var.d.clear();
        k08Var.e.clear();
        k08Var.g.clear();
        k08Var.q = null;
        k08Var.s = Utilities.b.nextInt(3);
        k08Var.I = null;
        k08Var.v = false;
        k08Var.L.clear();
        q08 n0 = n0(i);
        if (n0 != null) {
            n0.d.clear();
        }
    }

    public final void D1() {
        int i = 0;
        while (true) {
            k08[] k08VarArr = this.b;
            if (i >= k08VarArr.length) {
                return;
            }
            j08 j08Var = k08VarArr[i].h;
            if (j08Var != null) {
                for (int i2 = 0; i2 < j08Var.getChildCount(); i2++) {
                    View childAt = j08Var.getChildAt(i2);
                    if (childAt instanceof vh4) {
                        ((vh4) childAt).B();
                    } else if (childAt instanceof eh4) {
                        ((eh4) childAt).p();
                    }
                }
                t0(i);
            }
            i++;
        }
    }

    public final void E0() {
        rp3 rp3Var = this.H;
        if (rp3Var == null || !this.Q) {
            return;
        }
        rp3Var.post(new r17(rp3Var, (byte) 26));
        this.H.r.getText().clear();
        cn.x1(this.H.r);
        this.H.r.clearFocus();
        this.H.setCloseButtonVisible(false);
        Y1(false);
    }

    public final void E1(int i) {
        if (i == 0 || i == 1) {
            k08 k08Var = this.b[i];
            if (!k08Var.H) {
                k08Var.f.clear();
                j2(i, true);
                S1(i);
            } else {
                k08Var.A = i == 0;
                k08Var.C = true;
                k08Var.H = false;
                j2(i, true);
                y1(i, true);
            }
        }
    }

    @Override // ow6
    public final jb5 F() {
        return getBaseSimpleGlass().f();
    }

    public final void F0(String str) {
        if (cn.g(str)) {
            b61.b0(this).i(uo6.M0(2131743643, null)).j();
        }
    }

    public final void F1(p08 p08Var) {
        q08 q08Var;
        if (TextUtils.isEmpty(p08Var.f) || getParentActivity() == null) {
            return;
        }
        q08[] q08VarArr = this.x0;
        int length = q08VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                q08Var = null;
                break;
            }
            q08Var = q08VarArr[i];
            if (q08Var != null && (q08Var.d.contains(p08Var) || q08Var.c.contains(p08Var))) {
                break;
            } else {
                i++;
            }
        }
        if (q08Var != null) {
            TLMethod_messages_clickSponsoredMessage tLMethod_messages_clickSponsoredMessage = new TLMethod_messages_clickSponsoredMessage();
            tLMethod_messages_clickSponsoredMessage.random_id = p08Var.b.random_id;
            tLMethod_messages_clickSponsoredMessage.media = false;
            ConnectionsManager.getInstance(q08Var.a).sendRequest(tLMethod_messages_clickSponsoredMessage, null);
        }
        k31.t(getParentActivity(), Uri.parse(p08Var.f), true, false, false, null, null, false, getMessagesController().r4.P2.f, false, false);
    }

    public final FrameLayout G0(Context context, int i) {
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(cn.M(24.0f), cn.M(24.0f), cn.M(24.0f), cn.M(24.0f));
        frameLayout.addView(linearLayout, eff.e(-1, -2, 17));
        yg0 yg0Var = new yg0(context);
        linearLayout.addView(yg0Var, eff.r(v28.N1, v28.N1, 1));
        i57.e0(this.currentAccount).g2(yg0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        textView.setText(uo6.M0(i == 1 ? 2131747878 : i == 2 ? 2131747879 : 2131747880, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(cn.o());
        f8c.X(textView, d7c.A6, getResourceProvider());
        textView.setGravity(17);
        TextView l = hd9.l(linearLayout, textView, eff.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        l.setText(uo6.M0(i == 1 ? 2131747881 : i == 2 ? 2131747882 : 2131747883, null));
        l.setTextSize(14.0f);
        f8c.X(l, d7c.s6, getResourceProvider());
        l.setGravity(17);
        linearLayout.addView(l, eff.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final void G1() {
        k08 k08Var = this.b[0];
        if (k08Var.E && !k08Var.y && X0(k08Var)) {
            long max = Math.max(0L, System.currentTimeMillis() - this.i0);
            if (max >= 600000) {
                if (max < 3600000) {
                    k08Var.H = true;
                    j2(0, true);
                    return;
                }
                D0(0);
                k08Var.u = false;
                k08Var.w = false;
                k08Var.H = false;
                k08Var.A = true;
                k08Var.B = k08Var.t;
                this.b0[0] = null;
                j08 j08Var = k08Var.h;
                if (j08Var != null) {
                    j08Var.I0();
                    k08Var.h.j3.O(false);
                    k08Var.h.B0(0);
                }
                m2();
                j2(0, false);
                h2(true);
                z0(0);
                P1(0);
                y1(0, false);
            }
        }
    }

    public final gl2 H0(Context context) {
        yi9 yi9Var = new yi9(context);
        yi9Var.f(R.raw.utyan_empty, v28.N1, v28.N1, null);
        yi9Var.d();
        TextView textView = new TextView(context);
        textView.setText(uo6.M0(2131745362, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(cn.o());
        f8c.X(textView, d7c.A6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(uo6.M0(2131745369, null));
        textView2.setTextSize(14.0f);
        f8c.X(textView2, d7c.s6, getResourceProvider());
        textView2.setGravity(17);
        gl2 gl2Var = new gl2(context, textView, textView2, yi9Var);
        gl2Var.setOrientation(1);
        gl2Var.setGravity(17);
        gl2Var.setPadding(cn.M(24.0f), cn.M(12.0f), cn.M(24.0f), cn.M(12.0f));
        gl2Var.addView(yi9Var, eff.t(v28.N1, v28.N1, 1, 0, 0, 0, 16));
        gl2Var.addView(textView, eff.o(-1, -2));
        gl2Var.addView(textView2, eff.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return gl2Var;
    }

    public final void H1(int i) {
        j08 j08Var;
        int height;
        int i2;
        int i3;
        q08 q08Var;
        View view;
        Integer num;
        q08 n0 = n0(i);
        k08 k08Var = this.b[i];
        if (n0 != null) {
            ArrayList arrayList = n0.d;
            ArrayList arrayList2 = n0.c;
            if (this.h) {
                return;
            }
            j08 j08Var2 = k08Var.h;
            HashMap hashMap = k08Var.L;
            if (j08Var2 == null || !k08Var.u) {
                return;
            }
            if ((k08Var.t && k08Var.y) || k08Var.w || c1() || (height = (j08Var = k08Var.h).getHeight()) <= 0) {
                return;
            }
            HashMap hashMap2 = new HashMap();
            for (int i4 = 0; i4 < j08Var.getChildCount(); i4++) {
                View childAt = j08Var.getChildAt(i4);
                if (childAt instanceof vh4) {
                    vh4 vh4Var = (vh4) childAt;
                    if (vh4Var.getMessage() != null) {
                        String M1 = M1(vh4Var.getMessage().k);
                        hashMap2.put(M1, childAt);
                        hashMap.put(M1, Integer.valueOf(childAt.getHeight()));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = k08Var.a;
            int size = arrayList4.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList4.get(i5);
                i5++;
                if (obj instanceof qh7) {
                    arrayList3.add(M1(((qh7) obj).k));
                }
            }
            if (arrayList3.isEmpty()) {
                return;
            }
            int i6 = 1;
            int i7 = -1;
            for (int size2 = arrayList3.size() - 1; size2 >= 0 && i7 < 0; size2--) {
                if (hashMap2.containsKey(arrayList3.get(size2))) {
                    i7 = size2;
                }
            }
            float f = 0.0f;
            while (hashMap.values().iterator().hasNext()) {
                f += ((Integer) r10.next()).intValue();
            }
            float size3 = hashMap.isEmpty() ? height / 4.0f : f / hashMap.size();
            int i8 = 0;
            while (true) {
                if (arrayList2.isEmpty()) {
                    break;
                }
                p08 p08Var = arrayList.isEmpty() ? null : (p08) y50.g(i6, arrayList);
                int indexOf = p08Var == null ? -1 : arrayList3.indexOf(p08Var.i);
                if (p08Var == null) {
                    i2 = i6;
                    i3 = n0.e;
                } else {
                    if (indexOf < 0) {
                        break;
                    }
                    i2 = i6;
                    i3 = n0.f;
                }
                int i9 = i3 + indexOf;
                int size4 = (p08Var == null || !k08Var.v) ? arrayList3.size() : arrayList3.size() - 1;
                int i10 = indexOf + 1;
                float f2 = 0.0f;
                while (true) {
                    q08Var = n0;
                    if (i10 >= size4) {
                        break;
                    }
                    View view2 = (View) hashMap2.get(arrayList3.get(i10));
                    int i11 = (view2 != null || i10 <= i7) ? 0 : i2;
                    if (i11 != 0 && p08Var != null) {
                        break;
                    }
                    if (view2 != null) {
                        view = view2;
                        num = Integer.valueOf(view2.getHeight());
                    } else {
                        view = view2;
                        num = (Integer) hashMap.get(arrayList3.get(i10));
                    }
                    f2 += num != null ? num.intValue() : size3;
                    if (i10 >= i9 && (p08Var == null || f2 >= (height << 1))) {
                        if (view != null) {
                            if (view.getBottom() >= height) {
                                break;
                            }
                        } else {
                            if (i11 != 0) {
                                break;
                            }
                        }
                    }
                    i10++;
                    n0 = q08Var;
                }
                i10 = -1;
                if (i10 < 0 && p08Var == null && k08Var.v) {
                    i10 = Math.min(i9, arrayList3.size() - 1);
                }
                if (i10 < 0) {
                    break;
                }
                p08 p08Var2 = (p08) arrayList2.remove(0);
                p08Var2.i = (String) arrayList3.get(i10);
                arrayList.add(p08Var2);
                i6 = i2;
                i8 = i6;
                n0 = q08Var;
            }
            i2 = i6;
            if (i8 != 0) {
                g2(k08Var);
            }
            p08 p08Var3 = arrayList.isEmpty() ? null : (p08) y50.g(i2, arrayList);
            if (arrayList2.isEmpty()) {
                if (p08Var3 == null || (arrayList3.indexOf(p08Var3.i) <= i7 && !k08Var.v)) {
                    P1(i);
                }
            }
        }
    }

    public final j08 I0(Context context, int i) {
        k08 k08Var = this.b[i];
        j08 j08Var = new j08(this, context, i, new e((Object) this, i, (Object) k08Var, (Object) context, (byte) 7), new xg((Object) this, i, (Object) k08Var, (byte) 10), new ri((Object) this, i, (byte) 17));
        j08Var.setClipToPadding(false);
        j08Var.setPadding(0, R0(), 0, S0(i));
        j08Var.l(new f08(this, i, j08Var, k08Var));
        this.glassEngine.b(j08Var);
        return j08Var;
    }

    public final void J0(Context context, int i) {
        k08 k08Var = this.b[i];
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        m08 m08Var = new m08(context);
        jo0 jo0Var = this.I0;
        jo0 jo0Var2 = jo0Var;
        if (jo0Var == null) {
            fb5 fb5Var = new fb5();
            this.a = fb5Var;
            fb5Var.a(getThemedColor(d7c.X5));
            jo0 jo0Var3 = new jo0(fb5Var, fb5Var, fb5Var);
            this.I0 = jo0Var3;
            jo0Var2 = jo0Var3;
        }
        ho0 c = jo0Var2.c(m08Var, new ao0(d7c.X5, this.resourceProvider), false);
        c.r(cn.M(8.0f));
        c.s(cn.M(22.0f));
        m08Var.setBackground(c);
        m08Var.setPadding(cn.M(11.0f), cn.M(11.0f), cn.M(11.0f), cn.M(11.0f));
        slf.b(m08Var, 0.02f, 1.2f);
        int i2 = d7c.Bi;
        int themedColor = getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(cn.M(14.0f), 0, cn.M(16.0f), 0);
        linearLayout.setDuplicateParentStateEnabled(true);
        int M = cn.M(19.0f);
        int themedColor2 = getThemedColor(d7c.xi);
        int q1 = d7c.q1(0.18f, getThemedColor(i2));
        linearLayout.setBackground(d7c.h0(M, M, M, M, themedColor2, q1, q1));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.news_arrow_up);
        imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
        linearLayout.addView(imageView, eff.r(16, 16, 16));
        TextView textView = new TextView(context);
        textView.setTextSize(14.0f);
        textView.setTypeface(cn.o());
        textView.setSingleLine(true);
        textView.setTextColor(themedColor);
        textView.setText(uo6.M0(2131747865, null));
        linearLayout.addView(textView, eff.t(-2, -2, 16, 5, 0, 0, 0));
        m08Var.addView(linearLayout, eff.e(-2, -1, 17));
        m08Var.setOnClickListener(new v0(this, i, (byte) 14));
        m08Var.setVisibility(4);
        m08Var.setAlpha(0.0f);
        frameLayout.addView(m08Var, eff.e(-2, -1, 17));
        k08Var.k = frameLayout;
        k08Var.l = m08Var;
        k08Var.m = linearLayout;
        k08Var.n = imageView;
        k08Var.o = textView;
        k08Var.p = Boolean.FALSE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x009f, code lost:
    
        if (r10 != false) goto L53;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J1(int i) {
        jtc jtcVar;
        int M0;
        boolean z;
        int i2;
        ArrayList<qh7> arrayList;
        TLRPC.PhotoSize y;
        th4 th4Var;
        if (this.h || i < 0) {
            return;
        }
        k08[] k08VarArr = this.b;
        if (i < k08VarArr.length) {
            k08 k08Var = k08VarArr[i];
            j08 j08Var = k08Var.h;
            ArrayList arrayList2 = k08Var.a;
            if (j08Var == null || (jtcVar = j08Var.j3) == null || arrayList2.isEmpty() || (M0 = j08Var.i3.M0()) < 0) {
                return;
            }
            int[] iArr = this.G0;
            if (M0 != iArr[i]) {
                iArr[i] = M0;
                while (true) {
                    z = false;
                    if (M0 < 0) {
                        break;
                    }
                    yrc G = jtcVar.G(M0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof qh7) {
                            int i3 = 0;
                            while (true) {
                                if (i3 >= arrayList2.size()) {
                                    i3 = -1;
                                    break;
                                } else if (arrayList2.get(i3) == obj) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                            if (i3 >= 0) {
                                i2 = i3 + 1;
                            }
                        }
                    }
                    M0--;
                }
                i2 = 0;
                mk4 fileLoader = getFileLoader();
                int i4 = 0;
                while (i2 < arrayList2.size() && i4 < 6) {
                    Object obj2 = arrayList2.get(i2);
                    if (obj2 instanceof qh7) {
                        i4++;
                        qh7 qh7Var = (qh7) obj2;
                        ArrayList arrayList3 = (ArrayList) k08Var.c.get(qh7Var);
                        l08 l08Var = (l08) this.Z.get(I1(i, qh7Var));
                        if (l08Var == null) {
                            l08Var = this.Y;
                        }
                        boolean z2 = l08Var.a > 0.0f ? true : z;
                        if (arrayList3 != null) {
                            boolean isEmpty = arrayList3.isEmpty();
                            arrayList = arrayList3;
                        }
                        arrayList = Collections.singletonList(qh7Var);
                        ?? r9 = z;
                        for (qh7 qh7Var2 : arrayList) {
                            if (r9 < 3) {
                                int i5 = vh4.V0;
                                int b1 = z2 ? cn.b1(z) : cn.M(72.0f);
                                boolean z3 = !z2;
                                TLRPC.Photo s = vh4.s(qh7Var2);
                                k08 k08Var2 = k08Var;
                                if (s != null) {
                                    TLRPC.PhotoSize y2 = mk4.y(s.sizes, b1, z3, null, true);
                                    if (y2 != null && y2.location != null) {
                                        th4Var = new th4(tz5.i(y2, s), y2);
                                    }
                                    th4Var = null;
                                } else {
                                    TLRPC.Document I0 = qh7Var2.I0();
                                    if (I0 != null && (y = mk4.y(I0.thumbs, b1, z3, null, true)) != null && y.location != null) {
                                        th4Var = new th4(tz5.c(y, I0), y);
                                    }
                                    th4Var = null;
                                }
                                if (th4Var == null) {
                                    k08Var = k08Var2;
                                } else {
                                    TLRPC.PhotoSize photoSize = th4Var.b;
                                    int i6 = (r9 == true ? 1 : 0) + 1;
                                    String t = mk4.t(null, photoSize);
                                    if (!TextUtils.isEmpty(t)) {
                                        HashMap hashMap = this.F0;
                                        if (!hashMap.containsKey(t)) {
                                            fileLoader.getClass();
                                            if (!mk4.M(photoSize, "jpg", true, true).exists()) {
                                                hashMap.put(t, new n08(qh7Var, photoSize, i));
                                                fileLoader.Y(th4Var.a, qh7Var2, "jpg", 0, 1);
                                            }
                                        }
                                    }
                                    k08Var = k08Var2;
                                    r9 = i6;
                                }
                                z = false;
                                r9 = r9;
                            }
                        }
                    }
                    i2++;
                    k08Var = k08Var;
                    z = false;
                }
            }
        }
    }

    @Override // ow6
    public final void K() {
        C0();
        eu1 eu1Var = this.x;
        if (eu1Var != null) {
            A1(eu1Var.getCurrentPosition());
        }
    }

    public final void K0(String str) {
        HashSet g = g18.g(this.currentAccount);
        if (g == null) {
            g = new HashSet();
        }
        if (g.add(str)) {
            g18.o(this.currentAccount, g);
            g18.k(this.currentAccount, null);
        }
        v0();
        boolean[] zArr = new boolean[1];
        b61.b0(this).K(R.raw.msg_translate, onc.A0(cn.W2(uo6.a0(null, null, zArr[0] ? 2131754349 : 2131754348, onc.G0(str, zArr, null)))), uo6.M0(2131745051, null), new oz7(this, (byte) 13)).j();
    }

    public final void K1(wx1 wx1Var, int i, qh7 qh7Var) {
        vi4 M0 = M0(i, qh7Var, "open_post", null);
        ti4 ti4Var = M0.f;
        if (ti4Var != null) {
            wx1Var.Qb = new p11(ti4Var, new int[]{M0.d}, qh7Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        wx1Var.Rb = M0;
    }

    public final String L0(int i, qh7 qh7Var) {
        String j;
        if (i == 0 && qh7Var != null && w18.f(this.currentAccount)) {
            TLRPC.Message message = qh7Var.k;
            w18 w18Var = this.t0;
            if (w18Var.k(message) != 0 && (j = w18Var.j(qh7Var.k)) != null && !"?".equals(j) && onc.G0(j, null, null) != null) {
                return j;
            }
        }
        return null;
    }

    public final c8 L1(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, boolean z2, int i, String str, Runnable runnable) {
        c8 c8Var = new c8(0, this.resourceProvider, getParentActivity(), z, z2);
        c8Var.k(str, i, null);
        c8Var.setMinimumWidth(v28.p2);
        c8Var.setOnClickListener(new o46(this, runnable, (byte) 15));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        return c8Var;
    }

    public final vi4 M0(int i, qh7 qh7Var, String str, String str2) {
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-qh7.E0(qh7Var.k)));
        long E0 = qh7.E0(qh7Var.k);
        long j = (O0 == null || O0.min) ? 0L : O0.access_hash;
        k08[] k08VarArr = this.b;
        Integer num = (Integer) k08VarArr[i].e.get(M1(qh7Var.k));
        return new vi4(E0, j, num != null ? num.intValue() : qh7Var.i1(), str, str2, i == 2 ? "search" : i == 1 ? "added" : "feed", (ti4) k08VarArr[i].d.get(M1(qh7Var.k)), si4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final LinearLayout N0(int i, Runnable runnable, Runnable runnable2) {
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(cn.M(220.0f));
        linearLayout.setMinimumHeight(cn.M(64.0f));
        int themedColor = getThemedColor(d7c.z8);
        int themedColor2 = getThemedColor(d7c.y8);
        int themedColor3 = getThemedColor(d7c.C5);
        int i2 = 0;
        while (true) {
            byte b = 2;
            if (i2 >= 2) {
                return linearLayout;
            }
            boolean z = i2 == 0;
            LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
            linearLayout2.setOrientation(1);
            linearLayout2.setGravity(17);
            ImageView imageView = new ImageView(getParentActivity());
            imageView.setImageResource(z ? R.drawable.msg_rate_up : R.drawable.msg_rate_down);
            imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout2.addView(imageView, eff.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            textView.setText(uo6.M0(z ? 2131747870 : 2131747863, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, eff.t(-2, -2, 1, 0, 3, 0, 0));
            float M = cn.M(i);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            float[] fArr = new float[8];
            if (z) {
                fArr[0] = M;
                fArr[1] = M;
                fArr[2] = 0.0f;
                fArr[3] = 0.0f;
                fArr[4] = 0.0f;
                fArr[5] = 0.0f;
                fArr[6] = 0.0f;
                fArr[7] = 0.0f;
            } else {
                fArr[0] = 0.0f;
                fArr[1] = 0.0f;
                fArr[2] = M;
                fArr[3] = M;
                fArr[4] = 0.0f;
                fArr[5] = 0.0f;
                fArr[6] = 0.0f;
                fArr[7] = 0.0f;
            }
            gradientDrawable.setCornerRadii(fArr);
            linearLayout2.setBackground(new RippleDrawable(ColorStateList.valueOf(themedColor3), null, gradientDrawable));
            linearLayout2.setOnClickListener(new d13(z, runnable, runnable2, b));
            linearLayout.addView(linearLayout2, eff.l(1.0f, 0, -1));
            i2++;
        }
    }

    public final void O0() {
        if (cq7.w1(this.currentAccount).d4.getBoolean("news_pinch_done", false)) {
            return;
        }
        cq7.w1(this.currentAccount).d4.edit().putBoolean("news_pinch_done", true).apply();
        this.B0 = true;
        this.C0 = this.Y.b > 0.5f;
        k08[] k08VarArr = this.b;
        g2(k08VarArr[0]);
        g2(k08VarArr[1]);
    }

    public final void O1(vi4 vi4Var) {
        this.e0.b();
        String i = si4.i(this.currentAccount);
        if (i != null) {
            si4.e.postRunnable(new mi4(i, vi4Var, (byte) 0));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if (r0.equals(r4.e) == false) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int P0() {
        if (!this.Q) {
            eu1 eu1Var = this.x;
            int currentPosition = eu1Var != null ? eu1Var.getCurrentPosition() : 0;
            if (currentPosition == 0) {
                if (!this.f) {
                    if (W0(this.b[0]) && !this.c.isEmpty()) {
                        HashSet hashSet = this.d;
                        if (!hashSet.isEmpty()) {
                        }
                    }
                    if (this.u0 && !this.v0) {
                        return 3;
                    }
                }
                return 1;
            }
            if (currentPosition == 1 && this.n0 == 0 && this.r0 && b2() == 2 && !this.o0.equals(this.p0)) {
                return 2;
            }
        }
        return 0;
    }

    public final void P1(int i) {
        q08 n0 = n0(i);
        if (n0 == null || this.h) {
            return;
        }
        int i2 = this.classGuid;
        nz7 nz7Var = new nz7(this, i, (byte) 1);
        if (n0.g || n0.h || !n0.c.isEmpty()) {
            return;
        }
        n0.g = true;
        TLMethod_feed_getSponsoredMessages tLMethod_feed_getSponsoredMessages = new TLMethod_feed_getSponsoredMessages();
        tLMethod_feed_getSponsoredMessages.for_you = n0.b;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(n0.a);
        int sendRequestTyped = connectionsManager.sendRequestTyped(tLMethod_feed_getSponsoredMessages, new oc((byte) 0), new ym7(n0, nz7Var, (byte) 4));
        if (i2 != 0) {
            connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
        }
    }

    public final void Q0(int i, qh7 qh7Var, ArrayList arrayList) {
        String sb;
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-qh7.E0(qh7Var.k)));
        if (TextUtils.isEmpty(fh2.K(O0, false))) {
            sb = null;
        } else {
            String K = fh2.K(getMessagesController().O0(Long.valueOf(-qh7.E0(qh7Var.k))), false);
            String k = y50.k(new StringBuilder("https://"), getMessagesController().S2, "/");
            if (TextUtils.isEmpty(K)) {
                StringBuilder l = y50.l(k, "c/");
                l.append(-qh7.E0(qh7Var.k));
                l.append("/");
                l.append(qh7Var.i1());
                sb = l.toString();
            } else {
                StringBuilder p = k09.p(k, K, "/");
                p.append(qh7Var.i1());
                sb = p.toString();
            }
        }
        jwa jwaVar = new jwa(getParentActivity(), arrayList, null, fh2.V(O0), sb, false, this.resourceProvider);
        jwaVar.m2 = new lr((Object) this, i, (Object) qh7Var, (byte) 11);
        showDialog(jwaVar);
    }

    public final void Q1(int i) {
        TLRPC.Message message;
        if (i == 0 || i == 1) {
            k08 k08Var = this.b[i];
            qs7 messagesStorage = getMessagesStorage();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = k08Var.a;
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                if (obj instanceof qh7) {
                    i2++;
                    if (i2 > 300) {
                        break;
                    }
                    qh7 qh7Var = (qh7) obj;
                    ArrayList arrayList3 = (ArrayList) k08Var.c.get(qh7Var);
                    if (arrayList3 == null || arrayList3.isEmpty()) {
                        TLRPC.Message message2 = qh7Var.k;
                        if (message2 != null) {
                            arrayList.add(message2);
                        }
                    } else {
                        int size2 = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size2) {
                            Object obj2 = arrayList3.get(i4);
                            i4++;
                            qh7 qh7Var2 = (qh7) obj2;
                            if (qh7Var2 != null && (message = qh7Var2.k) != null) {
                                arrayList.add(message);
                            }
                        }
                    }
                }
            }
            TL_feed.FeedPosition feedPosition = k08Var.I;
            TL_feed.FeedPosition feedPosition2 = k08Var.J;
            messagesStorage.getClass();
            messagesStorage.a.b(new pk7((Object) messagesStorage, i, (Object) new ArrayList(arrayList), (Object) feedPosition, (Object) feedPosition2, (byte) 23));
        }
    }

    public final int R0() {
        v3b v3bVar = this.simpleActionBar;
        if (v3bVar == null) {
            return a.getCurrentActionBarHeight();
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + (v3bVar.getOccupyStatusBar() ? cn.m : 0);
    }

    public final void R1() {
        int U;
        if (this.i0 == 0) {
            return;
        }
        int i = 0;
        j08 j08Var = this.b[0].h;
        String str = null;
        if (j08Var != null && j08Var.canScrollVertically(-1)) {
            int i2 = Integer.MAX_VALUE;
            String str2 = null;
            int i3 = 0;
            while (i < j08Var.getChildCount()) {
                View childAt = j08Var.getChildAt(i);
                if (childAt instanceof vh4) {
                    vh4 vh4Var = (vh4) childAt;
                    if (vh4Var.getMessage() != null && (U = RecyclerView.U(childAt)) >= 0 && U < i2 && childAt.getBottom() > j08Var.getPaddingTop()) {
                        str2 = M1(vh4Var.getMessage().k);
                        i3 = childAt.getTop() - j08Var.getPaddingTop();
                        i2 = U;
                    }
                }
                i++;
            }
            i = i3;
            str = str2;
        }
        cq7.w1(this.currentAccount).d4.edit().putLong("news_for_you_viewed", this.i0).putString("news_for_you_post", str).putInt("news_for_you_offset", i).apply();
    }

    public final int S0(int i) {
        int M = cn.M((P0() != 0 ? 60 : 0) + 72) + this.K;
        return i == 2 ? Math.max(M, this.S) : M;
    }

    public final void S1(int i) {
        k08 k08Var;
        j08 j08Var;
        if (i >= 0) {
            k08[] k08VarArr = this.b;
            if (i >= k08VarArr.length || (j08Var = (k08Var = k08VarArr[i]).h) == null) {
                return;
            }
            if (j08Var.i3.K0() < 2) {
                k08Var.h.E0(0);
                return;
            }
            this.b0[i] = null;
            c97 c97Var = k08Var.i;
            if (c97Var == null) {
                j08 j08Var2 = k08Var.h;
                c97Var = new c97(j08Var2, j08Var2.i3);
                k08Var.i = c97Var;
                c97Var.h = new lz7(this);
                c97Var.i = new c34(this, (byte) 1);
            }
            c97Var.e(1);
            k08Var.i.d(0, 0, false, false);
        }
    }

    public final float T0(int i) {
        return Math.max(R0(), ((cn.M(48.0f) + (R0() - cn.M(9.0f))) - cn.M(4.0f)) - U1(i));
    }

    public final void T1(String str) {
        if (str.equals(this.U)) {
            return;
        }
        this.U = str;
        k08[] k08VarArr = this.b;
        k08 k08Var = k08VarArr[2];
        oz7 oz7Var = this.V;
        if (oz7Var != null) {
            cn.r(oz7Var);
        }
        this.V = null;
        k08Var.a.clear();
        k08Var.b.clear();
        k08Var.c.clear();
        k08Var.d.clear();
        z0(2);
        k08Var.e.clear();
        k08Var.q = null;
        k08Var.u = false;
        k08Var.w = false;
        k08Var.v = false;
        k08Var.x = false;
        g2(k08Var);
        byte b = 1;
        boolean z = this.Q && !TextUtils.isEmpty(this.U);
        if (this.R != z) {
            this.R = z;
            j08 j08Var = k08VarArr[2].h;
            q0(this.x, !z);
            q0(j08Var, z);
            if (z) {
                j08Var.B0(0);
            }
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
            duration.addUpdateListener(new rz7(this, (byte) 1));
            duration.start();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        oz7 oz7Var2 = new oz7(this, b);
        this.V = oz7Var2;
        cn.h3(oz7Var2, 500L);
    }

    public final int U0() {
        v3b v3bVar = this.simpleActionBar;
        return ((a.getCurrentActionBarHeight() - cn.M(48.0f)) / 2) + ((v3bVar == null || !v3bVar.getOccupyStatusBar()) ? 0 : cn.m);
    }

    public final float U1(int i) {
        j08 j08Var;
        View m;
        int M = cn.M(48.0f);
        if (i < 0 || i >= 2 || (j08Var = this.b[i].h) == null || j08Var.getChildCount() == 0) {
            return 0.0f;
        }
        return (j08Var.i3.K0() > 0 || (m = j08Var.i3.m(0)) == null || (j08Var.Z1 && m.getTranslationY() == 0.0f)) ? M : Math.max(0.0f, Math.min(M, j08Var.getPaddingTop() - m.getY()));
    }

    @Override // eod
    public final void V() {
        int i = this.T;
        if (this.S == i) {
            return;
        }
        this.S = i;
        h2(false);
    }

    public final void V0() {
        try {
            View view = this.fragmentView;
            if (view != null) {
                view.performHapticFeedback(3, 2);
            }
        } catch (Exception unused) {
        }
    }

    public final void V1(int i, qh7 qh7Var, boolean z) {
        if (z) {
            O1(M0(i, qh7Var, "feed.likePost", null));
            yw2.v(null, 2131747869, b61.b0(this), R.raw.news_thumb_up, 36);
            return;
        }
        wq7 wq7Var = new wq7(new WeakReference(this), new int[]{2}, (byte) 22);
        this.e0.b();
        int i2 = this.currentAccount;
        vi4 M0 = M0(i, qh7Var, "feed.dislikePost", null);
        String i3 = si4.i(i2);
        if (i3 != null) {
            si4.e.postRunnable(new v33(M0, wq7Var, i3));
        }
        g18.m(this.currentAccount, -qh7.E0(qh7Var.k), new fe5((Object) this, (Object) wq7Var, (byte) 15), true);
        k08 k08Var = this.b[i];
        if (k08Var.a.remove(qh7Var)) {
            k08Var.c.remove(qh7Var);
            g2(k08Var);
        }
        yw2.v(null, 2131747862, b61.b0(this), R.raw.news_thumb_down, 36);
    }

    public final void W1(boolean z, boolean z2) {
        k08[] k08VarArr;
        if (this.X != z) {
            this.X = z;
            Arrays.fill(this.G0, -1);
            i2(true);
            cq7.g1().edit().putBoolean("news_expanded", z).apply();
            V0();
            int i = 0;
            while (true) {
                k08VarArr = this.b;
                if (i >= k08VarArr.length) {
                    break;
                }
                g08[] g08VarArr = this.b0;
                if (z2) {
                    g08 g08Var = g08VarArr[i];
                    if (g08Var != null) {
                        g08Var.d = false;
                    }
                } else {
                    g08VarArr[i] = A0(i);
                }
                i++;
            }
            float f = z ? 1.0f : 0.0f;
            Iterator it = this.Z.values().iterator();
            while (it.hasNext()) {
                ((l08) it.next()).a(f);
            }
            this.Y.a(f);
            if (cq7.w1(this.currentAccount).d4.getBoolean("news_pinch_done", false) || this.B0) {
                return;
            }
            for (int i2 = 0; i2 < 2; i2++) {
                g2(k08VarArr[i2]);
            }
        }
    }

    @Override // eod
    public final View X() {
        return this.fragmentView;
    }

    public final void X1(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof pw6) {
                    ((pw6) eVar).I.a(z, true);
                }
            }
        }
    }

    public final mo0 Y0(boolean z) {
        mo0 mo0Var = new mo0(this.resourceProvider);
        mo0Var.e = new rs7((byte) 5);
        mo0Var.f(285212672, 117440511);
        mo0Var.e(TLObject.FLAG_29, 301989887);
        mo0Var.d(TLObject.FLAG_29, 83886079);
        float O = cn.O(z ? 1.75f : 2.667f);
        float O2 = cn.O(z ? 0.6f : 0.85f);
        mo0Var.n = O;
        mo0Var.r = O2;
        float O3 = cn.O(0.4f);
        float O4 = cn.O(0.4f);
        mo0Var.f = O3;
        mo0Var.h = O4;
        return mo0Var;
    }

    public final void Y1(boolean z) {
        if (this.Q == z) {
            return;
        }
        this.Q = z;
        if (!z) {
            T1("");
        }
        ValueAnimator valueAnimator = this.J;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.I, z ? 1.0f : 0.0f);
        this.J = ofFloat;
        ofFloat.addUpdateListener(new rz7(this, (byte) 0));
        this.J.setDuration(350L);
        this.J.setInterpolator(k93.h);
        this.J.start();
        j2(0, true);
        j2(1, true);
        h2(true);
    }

    public final void Z1(eh4 eh4Var) {
        final p08 ad = eh4Var.getAd();
        if (ad != null) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final d76 L = d76.L(this, eh4Var);
                d76 M = L.M();
                c8 c8Var = null;
                final byte b = 0;
                M.b(R.drawable.msg_arrow_back, uo6.M0(2131753710, null), new wq1(L, b), false);
                M.k();
                byte b2 = 5;
                if (!TextUtils.isEmpty(str)) {
                    String str2 = "";
                    if (str != null) {
                        try {
                            Uri parse = Uri.parse(str);
                            if (parse.getHost() != null) {
                                str = k31.x(parse, null, null, k31.a(parse.getHost()), null);
                            }
                        } catch (Exception unused) {
                        }
                        str2 = str.replaceFirst("(?i)^https?://", "");
                    }
                    M.b(R.drawable.msg_link2, str2, new Runnable(this) { // from class: wz7
                        public final /* synthetic */ o08 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            p08 p08Var = ad;
                            d76 d76Var = L;
                            o08 o08Var = this.b;
                            switch (b3) {
                                case 0:
                                    d76Var.v();
                                    o08Var.F1(p08Var);
                                    break;
                                default:
                                    o08Var.s1(d76Var, p08Var);
                                    break;
                            }
                        }
                    }, false);
                    View C = M.C();
                    if (C instanceof c8) {
                        c8 c8Var2 = (c8) C;
                        c8Var2.setMultiline(false);
                        bo textView = c8Var2.getTextView();
                        textView.setMaxWidth(cn.M(260.0f));
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                    }
                    if (C != null) {
                        C.setOnLongClickListener(new u0(this, ad, b2));
                    }
                }
                String str3 = ad.g;
                if (str3 != null) {
                    M.b(R.drawable.msg_channel, str3, new xz7(this, ad, b), false);
                }
                String str4 = ad.h;
                final byte b3 = 1;
                if (str4 != null) {
                    M.b(R.drawable.msg_info, str4, new xz7(this, ad, b3), false);
                }
                L.b(R.drawable.msg_channel, uo6.M0(2131744701, null), new u30(L, M, (byte) 6), false);
                L.k();
                L.b(R.drawable.msg_copy, uo6.M0(2131751690, null), new xz7(this, ad, (byte) 2), false);
                L.b(R.drawable.msg_info, uo6.M0(2131754939, null), new oz7(this, b2), false);
                if (tL_sponsoredMessage.can_report) {
                    L.b(R.drawable.msg_block2, uo6.M0(2131745792, null), new Runnable(this) { // from class: wz7
                        public final /* synthetic */ o08 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            p08 p08Var = ad;
                            d76 d76Var = L;
                            o08 o08Var = this.b;
                            switch (b32) {
                                case 0:
                                    d76Var.v();
                                    o08Var.F1(p08Var);
                                    break;
                                default:
                                    o08Var.s1(d76Var, p08Var);
                                    break;
                            }
                        }
                    }, false);
                }
                LinearLayout linearLayout = M.I;
                if (linearLayout != null) {
                    c8 c8Var3 = null;
                    for (int i = 0; i < linearLayout.getChildCount(); i++) {
                        if (linearLayout.getChildAt(i) instanceof c8) {
                            if (c8Var == null) {
                                c8Var = (c8) linearLayout.getChildAt(i);
                            }
                            c8Var3 = (c8) linearLayout.getChildAt(i);
                        }
                    }
                    if (c8Var != null) {
                        c8Var.n(12, true, c8Var == c8Var3);
                    }
                    if (c8Var3 != null && c8Var3 != c8Var) {
                        c8Var3.n(12, false, true);
                    }
                }
                int M2 = cn.M(16.0f) + cn.M(8.0f) + (cn.M(48.0f) * (tL_sponsoredMessage.can_report ? 4 : 3));
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                int R0 = R0() + iArr[1];
                int M3 = cn.M(72.0f) + ((this.fragmentView.getRootView().getHeight() - iArr[1]) - this.fragmentView.getHeight()) + this.K;
                int height = (this.fragmentView.getRootView().getHeight() - R0) - M3;
                int width = eh4Var.getWidth();
                int height2 = eh4Var.getHeight();
                float M4 = width - cn.M(16.0f);
                float f = width;
                float y = jz6.y((height - M2) - cn.M(16.0f), height2, M4 / f, 0.3f);
                float M5 = cn.M(22.0f) / y;
                V0();
                L.Z(new h08(M5, y, getThemedColor(d7c.X5)));
                L.y = true;
                L.z = true;
                L.D = 0.5f;
                L.l = (int) M5;
                L.k = 0;
                L.u = true;
                L.v = true;
                L.S = true;
                L.b0 = y;
                L.a0 = true;
                L.W = R0;
                L.X = M3;
                L.o0 = true;
                L.g0 = true;
                L.T = (byte) 3;
                L.d0(((1.0f - y) * f) / 2.0f, 0.0f);
                L.c0();
            }
        }
    }

    public final void a1() {
        wb wbVar = this.H0;
        if (wbVar == null || wbVar.getVisibility() != 0) {
            return;
        }
        this.H0.setVisibility(8);
        this.H0.setBackground(null);
        X1(true);
    }

    public final void a2() {
        v3b v3bVar;
        View backButton;
        j08 j08Var;
        if (this.h || !(this.fragmentView instanceof FrameLayout) || (v3bVar = this.simpleActionBar) == null || (backButton = v3bVar.getBackButton()) == null || backButton.getVisibility() != 0 || !backButton.isAttachedToWindow()) {
            return;
        }
        ss5 ss5Var = this.E0;
        if (ss5Var != null) {
            ss5Var.f(true);
        }
        ss5 ss5Var2 = new ss5(getParentActivity(), 1);
        ss5Var2.r(true);
        ss5Var2.d = 3500L;
        ss5Var2.a0 = true;
        ss5Var2.e = true;
        ss5Var2.s(12.0f);
        ss5Var2.o(11.0f, 7.15f, 11.0f, 6.85f);
        ss5Var2.x(14.0f);
        ss5Var2.j1 = cn.O(16.0f);
        ss5Var2.H = cn.O(7.0f);
        ss5Var2.I = cn.O(6.0f);
        ss5Var2.k1 = cn.O(2.5f);
        ss5Var2.l1 = cn.O(4.0f);
        this.E0 = ss5Var2;
        ss5Var2.setPadding(Math.round(this.simpleActionBar.getLeft() + backButton.getLeft()), 0, cn.M(8.0f), 0);
        eu1 eu1Var = this.x;
        k08 k08Var = this.b[eu1Var != null ? eu1Var.getCurrentPosition() : 0];
        if (Build.VERSION.SDK_INT < 31 || (j08Var = k08Var.h) == null) {
            ss5Var2.l(getBaseSimpleGlass().c, null);
        } else {
            ss5Var2.Y0 = j08Var;
            ss5Var2.invalidate();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(uo6.M0(2131747847, null));
        spannableStringBuilder.setSpan(new vrc(cn.o()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append('\n').append((CharSequence) uo6.M0(2131747846, null));
        ss5Var2.v(spannableStringBuilder);
        ss5Var2.u0 = new wq7(this, ss5Var2, (byte) 20);
        ((FrameLayout) this.fragmentView).addView(ss5Var2, eff.e(-1, v28.f2, 55));
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        backButton.getLocationInWindow(iArr);
        this.fragmentView.getLocationInWindow(iArr2);
        float scaleX = ((backButton.getScaleX() * backButton.getWidth()) / 2.0f) + (iArr[0] - iArr2[0]);
        float height = backButton.getHeight() + (iArr[1] - iArr2[1]);
        ss5Var2.q(0.0f, scaleX - ss5Var2.getPaddingLeft());
        ss5Var2.setTranslationY((height - cn.O(1.67f)) + cn.M(4.0f));
        ss5Var2.y();
    }

    public final boolean b1(int i) {
        if (i == 2 && TextUtils.isEmpty(this.U)) {
            return false;
        }
        k08 k08Var = this.b[i];
        if ((i != 2 && !k08Var.E) || !k08Var.a.isEmpty()) {
            return false;
        }
        if (i == 2 || !k08Var.y) {
            return k08Var.t || !k08Var.u;
        }
        return false;
    }

    public final int b2() {
        byte b = this.n0;
        if (b != 0) {
            return b;
        }
        if (cq7.w1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false) || g18.b(this.currentAccount) <= 0) {
            return (cq7.w1(this.currentAccount).d4.getBoolean("news_src_folders_answered", false) || g18.d(this.currentAccount).isEmpty()) ? 0 : 2;
        }
        return 1;
    }

    public final boolean c1() {
        if (this.Y.b()) {
            return true;
        }
        Iterator it = this.Z.values().iterator();
        while (it.hasNext()) {
            if (((l08) it.next()).b()) {
                return true;
            }
        }
        Iterator it2 = this.a0.values().iterator();
        while (it2.hasNext()) {
            if (((l08) it2.next()).b()) {
                return true;
            }
        }
        return false;
    }

    public final HashSet c2() {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList = this.b[1].a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof qh7) {
                long E0 = qh7.E0(((qh7) obj).k);
                if (hashSet2.add(Long.valueOf(E0)) && g18.h(this.currentAccount, E0)) {
                    hashSet.add(Long.valueOf(E0));
                }
            }
        }
        return hashSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean clipsScrimUnderOccluders() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 0;
        this.R = false;
        this.Q = false;
        this.U = "";
        this.simpleActionBar.setActionBarMenuOnItemClick(new y46(this, (byte) 11));
        b4b F = this.simpleActionBar.F();
        this.W = F;
        byte b2 = 1;
        this.P = F.a(1, this.X ? R.drawable.news_compact : R.drawable.news_expanded);
        i2(false);
        this.simpleActionBar.setBackButtonImage(R.drawable.news_customize);
        this.simpleActionBar.setBackButtonContentDescription(uo6.M0(2131747857, null));
        ff6 ff6Var = new ff6((byte) 5, context, this);
        lz7 lz7Var = new lz7(this);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(ff6Var, lz7Var);
        int i = d7c.X5;
        f8c.h(i, getResourceProvider(), ff6Var);
        this.fragmentView = ff6Var;
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.j1.d.add(this);
        }
        eu1 eu1Var = new eu1((byte) 4, context, this);
        this.x = eu1Var;
        eu1Var.setAllowDisallowInterceptTouch(false);
        this.x.setAdapter(new zp0((byte) 3, context, this));
        ff6Var.addView(this.x, eff.e(-1, -1, v28.D1));
        k08[] k08VarArr = this.b;
        k08VarArr[2].h = I0(context, 2);
        k08VarArr[2].h.setAlpha(0.0f);
        k08VarArr[2].h.setVisibility(8);
        ff6Var.addView(k08VarArr[2].h, eff.c(-1.0f, -1));
        zi0 baseSimpleGlass = getBaseSimpleGlass();
        eu1 eu1Var2 = this.x;
        v3b v3bVar = this.simpleActionBar;
        z6c z6cVar = this.resourceProvider;
        baseSimpleGlass.n = ff6Var;
        baseSimpleGlass.o = eu1Var2;
        baseSimpleGlass.a.c(eu1Var2);
        baseSimpleGlass.l(ff6Var, v3bVar, z6cVar);
        this.simpleActionBar.setButtonsGlassColorProvider(Y0(false));
        getBaseSimpleGlass().p = new yi0(this, ff6Var, (byte) 7);
        getBaseSimpleGlass().o = null;
        e08 e08Var = new e08(this, context);
        this.O = e08Var;
        e08Var.setImportantForAccessibility(2);
        ff6Var.addView(this.O, ff6Var.indexOfChild(this.simpleActionBar), eff.e(-1, 0, 48));
        rp3 rp3Var = new rp3(context, this.resourceProvider, b2);
        rp3Var.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
        rp3Var.setPivotX(0.0f);
        rp3Var.setPivotY(0.0f);
        String M0 = uo6.M0(2131745398, null);
        n7 n7Var = rp3Var.r;
        n7Var.setHint(M0);
        n7Var.setContentDescription(uo6.M0(2131745398, null));
        ho0 c = getBaseSimpleGlass().c.c(rp3Var, null, false);
        c.q(Y0(false));
        rp3Var.setupBlurredBackground(c);
        rp3Var.setBlurredBackgroundVisibility(0.0f);
        byte b3 = 15;
        n7Var.setOnFocusChangeListener(new pv0(this, b3));
        rp3Var.setCloseButtonOnClickListener(new oz7(this, b));
        rp3Var.setCloseButtonHideDuration(80L);
        n7Var.addTextChangedListener(new ms6(this, (byte) 6));
        this.H = rp3Var;
        ff6Var.addView(rp3Var, ff6Var.indexOfChild(this.O), eff.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        c08 c08Var = new c08(context, this.resourceProvider);
        ho0 c2 = getBaseSimpleGlass().c.c(c08Var, null, false);
        c2.q(Y0(true));
        c2.s(cn.M(18.0f));
        c2.r(cn.M(6.666f));
        c08Var.setBlurredBackground(c2);
        c08Var.setPadding(0, cn.M(7.0f), 0, cn.M(7.0f));
        c08Var.setDelegate(new sp4((Object) this, (byte) 24));
        c08Var.a(0, 0, uo6.M0(2131747872, null));
        c08Var.a(1, 1, uo6.M0(2131754355, null));
        c08Var.J.setItemAnimator(null);
        c08Var.M.f();
        c08Var.j(1.0f, 0);
        this.y = c08Var;
        this.simpleActionBar.addView(c08Var, eff.e(-2, -2, 1));
        jo0 jo0Var = this.I0;
        if (jo0Var == null) {
            fb5 fb5Var = new fb5();
            this.a = fb5Var;
            fb5Var.a(getThemedColor(i));
            jo0 jo0Var2 = new jo0(fb5Var, fb5Var, fb5Var);
            this.I0 = jo0Var2;
            jo0Var = jo0Var2;
        }
        s79 s79Var = new s79(context);
        this.L = s79Var;
        ho0 c3 = jo0Var.c(s79Var, new ao0(i, this.resourceProvider), false);
        c3.r(cn.M(8.0f));
        c3.s(cn.M(22.0f));
        this.L.setBackground(c3);
        slf.b(this.L, 0.02f, 1.2f);
        d81 d81Var = new d81(this.resourceProvider, context, true);
        this.M = d81Var;
        d81Var.setUseWrapContent(true);
        this.M.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        this.M.setRoundRadius(19);
        this.M.i(uo6.M0(2131747858, null), false, true);
        this.M.setShowZero(true);
        this.M.setStateListAnimator(null);
        this.L.addView(this.M, eff.e(-2, -1, 17));
        this.L.setOnClickListener(new mz7(this, b));
        ff6Var.addView(this.L, eff.e(-2, 60, 81));
        this.N = null;
        h2(false);
        x1();
        setBulletinDelegate(new k00(this, b3));
        int currentPosition = this.x.getCurrentPosition();
        int i2 = this.k0;
        if (currentPosition != i2) {
            this.l0 = true;
            this.x.setPosition(i2);
            this.l0 = false;
        }
        return ff6Var;
    }

    @Override // org.telegram.ui.ActionBar.e, ow6
    public final boolean d0(MotionEvent motionEvent, boolean z) {
        if (!f1(z)) {
            k08[] k08VarArr = this.b;
            int length = k08VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    j08 j08Var = k08VarArr[i].h;
                    if (k09.B(j08Var) && j08Var.x3) {
                        break;
                    }
                    i++;
                } else if (motionEvent.getPointerCount() <= 1) {
                    if (!this.R) {
                        eu1 eu1Var = this.x;
                        if (eu1Var != null && !eu1Var.s()) {
                            this.simpleActionBar.getLocationOnScreen(new int[2]);
                            if (motionEvent.getRawY() < this.simpleActionBar.getHeight() + r0[1] || z || this.x.getCurrentPosition() <= 0) {
                            }
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final void d2(int i) {
        j08 j08Var;
        if (this.h || this.Q || i != 1) {
            return;
        }
        eu1 eu1Var = this.x;
        if (eu1Var == null || eu1Var.getCurrentPosition() == i) {
            k08 k08Var = this.b[i];
            HashSet hashSet = k08Var.f;
            if (hashSet.isEmpty() || (j08Var = k08Var.h) == null || j08Var.getChildCount() == 0) {
                return;
            }
            j08 j08Var2 = k08Var.h;
            int round = Math.round(T0(i));
            int height = j08Var2.getHeight() - j08Var2.getPaddingBottom();
            View m = j08Var2.i3.m(0);
            if (m == null || m.getTop() < round - cn.M(1.0f)) {
                int i2 = -1;
                if (j08Var2.canScrollVertically(-1)) {
                    for (int i3 = 0; i3 < j08Var2.getChildCount(); i3++) {
                        View childAt = j08Var2.getChildAt(i3);
                        int U = RecyclerView.U(childAt);
                        if (U >= 0 && childAt.getTop() >= round - cn.M(1.0f) && childAt.getBottom() <= cn.M(1.0f) + height && (i2 < 0 || U < i2)) {
                            i2 = U;
                        }
                    }
                    if (i2 >= 0) {
                        HashSet hashSet2 = new HashSet();
                        for (int i4 = 0; i4 < i2; i4++) {
                            yrc G = j08Var2.j3.G(i4);
                            if (G != null) {
                                Object obj = G.H;
                                if (obj instanceof qh7) {
                                    String M1 = M1(((qh7) obj).k);
                                    if (hashSet.contains(M1)) {
                                        hashSet2.add(M1);
                                    }
                                }
                            }
                        }
                        hashSet.retainAll(hashSet2);
                        return;
                    }
                    return;
                }
            }
            hashSet.clear();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0139  */
    @Override // r28
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        int size;
        int i5;
        int i6;
        j08 j08Var;
        j08 j08Var2;
        TL_feed.FeedPosition feedPosition;
        if (i == v28.Q) {
            y1(1, true);
            return;
        }
        int i7 = v28.R;
        k08[] k08VarArr = this.b;
        if (i == i7) {
            g2(k08VarArr[0]);
            g2(k08VarArr[1]);
            v0();
            boolean z = g18.e(this.currentAccount).c;
            if (this.m0 || this.g0 || z == this.k0) {
                return;
            }
            this.k0 = z ? 1 : 0;
            eu1 eu1Var = this.x;
            if (eu1Var == null || eu1Var.getCurrentPosition() == z) {
                return;
            }
            this.l0 = true;
            this.x.setPosition(z ? 1 : 0);
            this.l0 = false;
            return;
        }
        if (i == v28.S) {
            TL_update.TL_updateReadFeed tL_updateReadFeed = (TL_update.TL_updateReadFeed) objArr[0];
            if (tL_updateReadFeed.filter_id != 0 || (feedPosition = tL_updateReadFeed.max_position) == null) {
                return;
            }
            k08 k08Var = k08VarArr[1];
            if (d1(feedPosition, k08Var.J)) {
                k08Var.J = tL_updateReadFeed.max_position;
                qs7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new gn7(messagesStorage, k08Var.I, k08Var.J, (byte) 9));
                j2(1, true);
                return;
            }
            return;
        }
        if (i == v28.r) {
            if (cq7.w1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false)) {
                return;
            }
            int b = g18.b(this.currentAccount);
            if (b != this.A0) {
                this.A0 = b;
                g2(k08VarArr[1]);
            }
            w1();
            return;
        }
        if (i != 1) {
            return;
        }
        long longValue = ((Long) objArr[0]).longValue();
        if (((Boolean) objArr[2]).booleanValue() || ((Integer) objArr[3]).intValue() != 0 || longValue >= 0) {
            return;
        }
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-longValue));
        if (!fh2.V(O0) || fh2.r0(O0)) {
            return;
        }
        k08 k08Var2 = k08VarArr[1];
        boolean z2 = k08Var2.u;
        ArrayList arrayList = k08Var2.a;
        if (!z2) {
            return;
        }
        if (k08Var2.t && k08Var2.y) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) objArr[1];
        boolean isEmpty = arrayList.isEmpty();
        if (isEmpty || (j08Var2 = k08Var2.h) == null || j08Var2.getChildCount() <= 0) {
            i3 = -1;
        } else {
            i3 = k08Var2.h.i3.K0();
            View m = i3 >= 0 ? k08Var2.h.i3.m(i3) : null;
            if (m != null) {
                i4 = m.getTop() - k08Var2.h.getPaddingTop();
                int size2 = arrayList.size();
                size = arrayList2.size();
                i5 = 0;
                i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList2.get(i6);
                    i6++;
                    TLRPC.Message message = ((qh7) obj).k;
                    if (message != null && message.id > 0 && !(message instanceof TLRPC.TL_messageService) && p0(k08Var2, message, 0)) {
                        i5++;
                        if (!isEmpty && k08Var2.J == null) {
                            k08Var2.f.add(M1(message));
                        }
                    }
                }
                if (i5 <= 0) {
                    int size3 = arrayList.size() - size2;
                    if (isEmpty || size3 <= 0 || (j08Var = k08Var2.h) == null) {
                        g2(k08Var2);
                    } else {
                        j08Var.j3.O(false);
                        if (i3 >= 0) {
                            k08Var2.h.i3.g1(i3 + size3, i4);
                        }
                        m2();
                        j2(1, true);
                    }
                    f2(k08Var2);
                    Q1(1);
                    return;
                }
                return;
            }
        }
        i4 = 0;
        int size22 = arrayList.size();
        size = arrayList2.size();
        i5 = 0;
        i6 = 0;
        while (i6 < size) {
        }
        if (i5 <= 0) {
        }
    }

    public final boolean e1(int i, qh7 qh7Var) {
        l08 l08Var = (l08) this.Z.get(I1(i, qh7Var));
        return (l08Var != null ? l08Var.b : this.Y.b) > 0.5f;
    }

    public final void e2(int i) {
        k08 k08Var;
        j08 j08Var;
        w18 w18Var;
        if (i != 0 || !w18.f(this.currentAccount) || (j08Var = (k08Var = this.b[i]).h) == null || j08Var.j3 == null) {
            return;
        }
        int K0 = j08Var.i3.K0();
        int M0 = k08Var.h.i3.M0();
        if (K0 >= 0) {
            int size = k08Var.h.j3.H.size();
            while (true) {
                w18Var = this.t0;
                byte b = 1;
                if (K0 > M0 || K0 >= size) {
                    break;
                }
                yrc G = k08Var.h.j3.G(K0);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof qh7) {
                        TLRPC.Message message = ((qh7) obj).k;
                        int i2 = w18Var.a;
                        if (w18.d(message) && w18.f(i2) && !w18Var.l) {
                            u18.b(i2).c(new q18(w18Var, message, b));
                        }
                    }
                }
                K0++;
            }
            byte b2 = 0;
            int i3 = 0;
            for (int i4 = M0 + 1; i4 < size && i3 < 12; i4++) {
                yrc G2 = k08Var.h.j3.G(i4);
                if (G2 != null) {
                    Object obj2 = G2.H;
                    if (obj2 instanceof qh7) {
                        TLRPC.Message message2 = ((qh7) obj2).k;
                        int i5 = w18Var.a;
                        if (w18.d(message2) && w18.f(i5) && !w18Var.l) {
                            String g = w18.g(message2);
                            if (!w18Var.c.containsKey(g) && !w18Var.d.containsKey(g)) {
                                u18.b(i5).c(new q18(w18Var, message2, b2));
                            }
                        }
                        i3++;
                    }
                }
            }
        }
    }

    public final boolean f1(boolean z) {
        j08 j08Var;
        k08 k08Var;
        if (uo6.a0 != z) {
            return false;
        }
        boolean z2 = this.R;
        k08[] k08VarArr = this.b;
        if (z2) {
            k08Var = k08VarArr[2];
        } else {
            eu1 eu1Var = this.x;
            if (eu1Var == null) {
                j08Var = null;
                return k09.B(j08Var) && j08Var.r3;
            }
            k08Var = k08VarArr[eu1Var.getCurrentPosition()];
        }
        j08Var = k08Var.h;
        if (k09.B(j08Var)) {
            return false;
        }
    }

    public final /* synthetic */ void g1(j08 j08Var) {
        this.s0 = null;
        if (this.b[1].h != j08Var) {
            return;
        }
        j08Var.j3.O(false);
        j08Var.B0(0);
        j08Var.setTranslationY(cn.M(12.0f));
        j08Var.animate().alpha(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(k93.h).withEndAction(null).start();
        this.glassEngine.g();
    }

    public final void g2(k08 k08Var) {
        j08 j08Var = k08Var.h;
        if (j08Var != null) {
            j08Var.j3.O(true);
        }
        if (k08Var.h == null || !w18.f(this.currentAccount)) {
            return;
        }
        byte b = 0;
        int i = 0;
        while (true) {
            k08[] k08VarArr = this.b;
            if (i >= k08VarArr.length) {
                i = -1;
                break;
            } else if (k08VarArr[i] == k08Var) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            k08Var.h.post(new nz7(this, i, b));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x038d, code lost:
    
        if (r7.booleanValue() != false) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x04fc, code lost:
    
        if (r28 != 2) goto L225;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h1(int i, k08 k08Var, Context context, ArrayList arrayList) {
        boolean z;
        ii4 ii4Var;
        ii4 ii4Var2;
        ii4 ii4Var3;
        ii4 ii4Var4;
        int i2;
        HashSet hashSet;
        boolean z2;
        HashSet hashSet2;
        int i3;
        boolean z3;
        ii4 ii4Var5;
        String str;
        if (i == 2 && TextUtils.isEmpty(this.U)) {
            return;
        }
        q08 n0 = n0(i);
        boolean z4 = n0 != null;
        HashMap hashMap = new HashMap();
        if (n0 != null) {
            ArrayList arrayList2 = n0.d;
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                p08 p08Var = (p08) obj;
                if (!p08Var.j && (str = p08Var.i) != null) {
                    hashMap.put(str, p08Var);
                }
            }
        }
        dh4 dh4Var = new dh4();
        dh4Var.a = z4;
        dh4Var.c = c3e.a[0];
        dh4Var.d = false;
        dh4Var.b = (byte) 4;
        boolean z5 = X0(k08Var) && !b1(i);
        if (i == 1 && z5) {
            int b2 = b2();
            if (b2 == 0) {
                z = z4;
                ii4Var = null;
            } else {
                if (b2 == 1) {
                    ii4Var = new ii4("news_sources", "archive");
                    int max = Math.max(1, g18.b(this.currentAccount));
                    ii4Var.c = uo6.G(max, "NewsSourcesArchive", Integer.valueOf(max));
                    ei4 ei4Var = new ei4(new oz7(this, (byte) 14), uo6.M0(2131747832, null), true);
                    ArrayList arrayList3 = ii4Var.l;
                    arrayList3.add(ei4Var);
                    arrayList3.add(new ei4(new oz7(this, (byte) 15), uo6.M0(2131747833, null), false));
                    z = z4;
                } else {
                    ii4 ii4Var6 = new ii4("news_sources", "folders");
                    ii4Var6.c = uo6.M0(2131747835, null);
                    ArrayList d = g18.d(this.currentAccount);
                    boolean z6 = this.r0;
                    HashSet hashSet3 = this.o0;
                    if (!z6) {
                        this.r0 = true;
                        hashSet3.clear();
                        if (cq7.w1(this.currentAccount).d4.getBoolean("news_src_folders_answered", false)) {
                            hashSet3.addAll(new HashSet(g18.e(this.currentAccount).b));
                        }
                        HashSet hashSet4 = this.p0;
                        hashSet4.clear();
                        hashSet4.addAll(hashSet3);
                    }
                    int size2 = d.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj2 = d.get(i5);
                        i5++;
                        ip7 ip7Var = (ip7) obj2;
                        ArrayList arrayList4 = d;
                        int i6 = size2;
                        boolean z7 = z4;
                        ii4Var6.i.add(new gi4(ip7Var.b, String.valueOf(ip7Var.a), null));
                        if (hashSet3.contains(Integer.valueOf(ip7Var.a))) {
                            ii4Var6.j.add(String.valueOf(ip7Var.a));
                        }
                        d = arrayList4;
                        size2 = i6;
                        z4 = z7;
                    }
                    z = z4;
                    ii4Var6.k = new pz7(this, (byte) 4);
                    ii4Var = ii4Var6;
                }
                if (this.n0 != 0) {
                    ii4Var.m = new oz7(this, (byte) 16);
                }
            }
        } else {
            z = z4;
            ii4Var = null;
        }
        if (ii4Var != null) {
            arrayList.add(hi4.i(ii4Var));
        }
        if (!z5 || i == 2 || (cq7.w1(this.currentAccount).d4.getBoolean("news_pinch_done", false) && !this.B0)) {
            ii4Var2 = null;
        } else {
            boolean z8 = this.B0 ? this.C0 : this.Y.b > 0.5f;
            ii4Var2 = new ii4("news_pinch", "hint");
            ii4Var2.c = uo6.M0(z8 ? 2131747861 : 2131747860, null);
            ii4Var2.g = "pinch";
            ii4Var2.f = Boolean.valueOf(!z8);
            ii4Var2.e = new a08(this, z8);
            ii4Var2.h = new oz7(this, (byte) 7);
            if (this.B0) {
                ii4Var2.m = new oz7(this, (byte) 8);
            }
        }
        if (ii4Var2 != null && this.D0 < 0) {
            this.D0 = this.X ? 1 : 2;
        }
        HashMap hashMap2 = i == 1 ? new HashMap() : null;
        HashSet hashSet5 = i == 0 ? new HashSet(new ArrayList(g18.e(this.currentAccount).g)) : null;
        if (i == 0 && z5 && ((!cq7.w1(this.currentAccount).d4.getBoolean("news_tr_answered", false) || this.v0) && (this.v0 || getUserConfig().p()))) {
            ii4Var4 = new ii4("news_translate", !this.u0 ? "ask" : "languages");
            if (this.u0) {
                ii4Var3 = ii4Var2;
                ii4Var4.c = uo6.M0(2131747826, null);
                o0(ii4Var4, this.currentAccount, this.w0);
                ii4Var4.k = new pz7(this, (byte) 3);
            } else {
                String l = w18.l(this.currentAccount);
                String H0 = onc.H0(l);
                if (H0 != null) {
                    l = H0;
                }
                ii4Var4.c = uo6.a0(null, null, 2131747828, l);
                ii4Var3 = ii4Var2;
                ei4 ei4Var2 = new ei4(new oz7(this, (byte) 9), uo6.M0(2131747825, null), true);
                ArrayList arrayList5 = ii4Var4.l;
                arrayList5.add(ei4Var2);
                arrayList5.add(new ei4(new oz7(this, (byte) 10), uo6.M0(2131747829, null), false));
            }
            if (this.v0) {
                ii4Var4.m = new oz7(this, (byte) 11);
            }
        } else {
            ii4Var3 = ii4Var2;
            ii4Var4 = null;
        }
        ArrayList arrayList6 = k08Var.a;
        int size3 = arrayList6.size();
        int i7 = 0;
        int i8 = 0;
        while (i8 < size3) {
            Object obj3 = arrayList6.get(i8);
            i8++;
            ArrayList arrayList7 = arrayList6;
            if (obj3 instanceof qh7) {
                qh7 qh7Var = (qh7) obj3;
                if (hashSet5 != null) {
                    i3 = size3;
                    if (hashSet5.contains(Long.valueOf(-qh7.E0(qh7Var.k)))) {
                        arrayList6 = arrayList7;
                        size3 = i3;
                    }
                } else {
                    i3 = size3;
                }
                if (ii4Var3 != null && i7 == this.D0) {
                    arrayList.add(hi4.i(ii4Var3));
                    ii4Var3 = null;
                }
                if (ii4Var4 != null && i7 == 3) {
                    arrayList.add(hi4.i(ii4Var4));
                    ii4Var4 = null;
                }
                if (hashMap2 != null) {
                    HashSet hashSet6 = this.s0;
                    TLRPC.Message message = qh7Var.k;
                    if (hashSet6 == null) {
                        Boolean bool = (Boolean) hashMap2.get(Long.valueOf(qh7.E0(message)));
                        if (bool == null) {
                            Long valueOf = Long.valueOf(qh7.E0(qh7Var.k));
                            hashSet2 = hashSet5;
                            ii4Var5 = ii4Var4;
                            z3 = z5;
                            Boolean valueOf2 = Boolean.valueOf(g18.h(this.currentAccount, qh7.E0(qh7Var.k)));
                            hashMap2.put(valueOf, valueOf2);
                            bool = valueOf2;
                        } else {
                            hashSet2 = hashSet5;
                            ii4Var5 = ii4Var4;
                            z3 = z5;
                        }
                    } else if (hashSet6.contains(Long.valueOf(qh7.E0(message)))) {
                        hashSet2 = hashSet5;
                        ii4Var5 = ii4Var4;
                        z3 = z5;
                    }
                    ii4Var4 = ii4Var5;
                }
                hashSet2 = hashSet5;
                ii4Var5 = ii4Var4;
                z3 = z5;
                ArrayList arrayList8 = (ArrayList) k08Var.c.get(qh7Var);
                int i9 = oh4.b;
                yrc M = yrc.M(oh4.class);
                M.H = qh7Var;
                M.I = arrayList8 == null ? null : new ArrayList(arrayList8);
                M.d = qh7Var.i1();
                M.C = qh7.E0(qh7Var.k);
                arrayList.add(M);
                i7++;
                p08 p08Var2 = (!z || hashMap.isEmpty()) ? null : (p08) hashMap.get(M1(qh7Var.k));
                if (p08Var2 != null) {
                    int i10 = ah4.b;
                    yrc M2 = yrc.M(ah4.class);
                    M2.H = p08Var2;
                    M2.I = dh4Var;
                    M2.d = (int) (-(p08Var2.a + 1000));
                    arrayList.add(M2);
                }
                ii4Var4 = ii4Var5;
            } else {
                hashSet2 = hashSet5;
                i3 = size3;
                z3 = z5;
                ArrayList arrayList9 = this.c;
                if (!arrayList9.isEmpty()) {
                    ArrayList j = g18.j(arrayList9);
                    pz7 pz7Var = new pz7(this, (byte) 2);
                    int i11 = fh4.b;
                    yrc M3 = yrc.M(fh4.class);
                    M3.H = new gh4(j, this.d, pz7Var);
                    arrayList.add(M3);
                } else if (this.r) {
                    arrayList.add(yrc.e(-2, uo6.M0(2131745613, null)));
                }
            }
            arrayList6 = arrayList7;
            size3 = i3;
            hashSet5 = hashSet2;
            z5 = z3;
        }
        boolean z9 = z5;
        if (b1(i)) {
            if (k08Var.r == null) {
                nt4 nt4Var = new nt4(context, this.resourceProvider);
                k08Var.r = nt4Var;
                nt4Var.setViewType(39);
                z2 = false;
                k08Var.r.setIsSingleCell(false);
            } else {
                z2 = false;
            }
            arrayList.add(yrc.r(k08Var.r, z2));
        } else if ((i == 2 || (!k08Var.y && k08Var.E)) && (k08Var.t || !k08Var.u)) {
            arrayList.add(yrc.q(-10, 39));
        } else if (k08Var.w) {
            ViewGroup viewGroup = k08Var.q;
            if (viewGroup == null) {
                viewGroup = i == 2 ? H0(context) : G0(context, k08Var.s);
                k08Var.q = viewGroup;
            }
            arrayList.add(yrc.r(viewGroup, true));
        } else {
            if (i == 1 && z9 && !k08Var.t && k08Var.u) {
                int size4 = arrayList.size();
                int i12 = 0;
                while (i12 < size4) {
                    Object obj4 = arrayList.get(i12);
                    i12++;
                    if (((yrc) obj4).H instanceof qh7) {
                    }
                }
                ViewGroup viewGroup2 = k08Var.q;
                if (viewGroup2 == null) {
                    viewGroup2 = G0(context, k08Var.s);
                    k08Var.q = viewGroup2;
                }
                yrc yrcVar = new yrc(-1);
                yrcVar.c = viewGroup2;
                yrcVar.A = -2;
                arrayList.add(yrcVar);
            }
            if (!k08Var.t && k08Var.u) {
                if (!arrayList.isEmpty()) {
                    i2 = k08Var.v ? 2 : 2;
                }
                if (k08Var.q == null) {
                    k08Var.q = i == i2 ? H0(context) : G0(context, k08Var.s);
                }
                if (arrayList.isEmpty()) {
                    arrayList.add(yrc.r(k08Var.q, true));
                } else {
                    ((yrc) y50.g(1, arrayList)).j = true;
                    ViewGroup viewGroup3 = k08Var.q;
                    yrc yrcVar2 = new yrc(-1);
                    yrcVar2.c = viewGroup3;
                    yrcVar2.A = -2;
                    arrayList.add(yrcVar2);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            ((yrc) y50.g(1, arrayList)).j = true;
        }
        if (i == 0) {
            HashSet hashSet7 = new HashSet();
            int size5 = arrayList.size();
            int i13 = 0;
            while (i13 < size5) {
                Object obj5 = arrayList.get(i13);
                i13++;
                Object obj6 = ((yrc) obj5).H;
                if (obj6 instanceof qh7) {
                    hashSet7.add(w18.g(((qh7) obj6).k));
                }
            }
            w18 w18Var = this.t0;
            HashSet hashSet8 = w18Var.e;
            ArrayList arrayList10 = w18Var.g;
            int i14 = w18Var.a;
            String l2 = w18.l(i14);
            ArrayList arrayList11 = w18Var.i;
            for (int size6 = arrayList11.size() - 1; size6 >= 0; size6--) {
                TLRPC.Message message2 = (TLRPC.Message) arrayList11.get(size6);
                if (!hashSet7.contains(w18.g(message2))) {
                    arrayList11.remove(size6);
                    hashSet8.remove(w18.a(message2, l2));
                    int i15 = w18Var.k;
                    String str2 = message2.message;
                    w18Var.k = i15 - (str2 == null ? 0 : str2.length());
                }
            }
            if (arrayList11.isEmpty()) {
                w18Var.k = 0;
                p18 p18Var = w18Var.j;
                if (p18Var != null) {
                    cn.r(p18Var);
                    w18Var.j = null;
                }
            }
            for (int size7 = arrayList10.size() - 1; size7 >= 0; size7--) {
                r18 r18Var = (r18) arrayList10.get(size7);
                int i16 = 0;
                while (true) {
                    ArrayList arrayList12 = r18Var.a;
                    hashSet = r18Var.c;
                    if (i16 >= arrayList12.size()) {
                        break;
                    }
                    String str3 = r18Var.b[i16];
                    if (hashSet.contains(str3) && !hashSet7.contains(w18.g((TLRPC.Message) r18Var.a.get(i16)))) {
                        hashSet.remove(str3);
                        hashSet8.remove(str3);
                    }
                    i16++;
                }
                if (hashSet.isEmpty()) {
                    r18Var.e = true;
                    arrayList10.remove(size7);
                    ConnectionsManager.getInstance(i14).cancelRequest(r18Var.d, true);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002e, code lost:
    
        if (r12.L.getVisibility() != (r0 ? 0 : 8)) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h2(boolean z) {
        int S0;
        int P0;
        boolean z2 = P0() != 0;
        if (this.L != null) {
            Boolean bool = this.N;
            boolean z3 = bool == null || bool.booleanValue() != z2;
            if (!z3) {
                if (!z) {
                }
                this.L.setEnabled((z2 || this.f) ? false : true);
                this.M.setLoading(this.f);
                P0 = P0();
                if (P0 != 0) {
                    this.q0 = P0;
                }
                int i = this.q0;
                int size = (i != 2 ? this.o0 : i == 3 ? this.w0 : this.d).size();
                int i2 = this.q0;
                String M0 = uo6.M0((i2 != 2 || i2 == 3) ? 2131747834 : 2131747858, null);
                this.M.i(M0, z, true);
                this.M.c(size, z);
                this.L.setContentDescription(M0 + ", " + size);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.L.getLayoutParams();
                layoutParams.bottomMargin = cn.M(72.0f) + this.K;
                this.L.setLayoutParams(layoutParams);
            }
            this.N = Boolean.valueOf(z2);
            this.L.animate().cancel();
            if (z && z3) {
                s79 s79Var = this.L;
                if (z2) {
                    if (s79Var.getVisibility() != 0) {
                        this.L.setAlpha(0.0f);
                        this.L.setScaleX(0.7f);
                        this.L.setScaleY(0.7f);
                        this.L.setTranslationY(cn.M(10.0f));
                    }
                    this.L.setVisibility(0);
                    this.L.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(k93.h).withEndAction(null).start();
                } else {
                    s79Var.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(cn.M(10.0f)).setDuration(320L).setInterpolator(k93.h).withEndAction(new oz7(this, (byte) 17)).start();
                }
            } else {
                this.L.setAlpha(z2 ? 1.0f : 0.0f);
                this.L.setScaleX(z2 ? 1.0f : 0.7f);
                this.L.setScaleY(z2 ? 1.0f : 0.7f);
                this.L.setTranslationY(z2 ? 0.0f : cn.M(10.0f));
                this.L.setVisibility(z2 ? 0 : 8);
            }
            this.L.setEnabled((z2 || this.f) ? false : true);
            this.M.setLoading(this.f);
            P0 = P0();
            if (P0 != 0) {
            }
            int i3 = this.q0;
            int size2 = (i3 != 2 ? this.o0 : i3 == 3 ? this.w0 : this.d).size();
            int i22 = this.q0;
            String M02 = uo6.M0((i22 != 2 || i22 == 3) ? 2131747834 : 2131747858, null);
            this.M.i(M02, z, true);
            this.M.c(size2, z);
            this.L.setContentDescription(M02 + ", " + size2);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.L.getLayoutParams();
            layoutParams2.bottomMargin = cn.M(72.0f) + this.K;
            this.L.setLayoutParams(layoutParams2);
        }
        int i4 = 0;
        while (true) {
            k08[] k08VarArr = this.b;
            if (i4 >= k08VarArr.length) {
                return;
            }
            k08 k08Var = k08VarArr[i4];
            if (k08Var.h != null && k08Var.h.getPaddingBottom() != (S0 = S0(i4))) {
                j08 j08Var = k08Var.h;
                j08Var.setPadding(0, j08Var.getPaddingTop(), 0, S0);
                ViewGroup viewGroup = k08Var.q;
                if (viewGroup != null) {
                    viewGroup.requestLayout();
                }
            }
            i4++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01d0, code lost:
    
        if (r2 >= r5.getPaddingTop()) goto L91;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i1(int i, k08 k08Var, yrc yrcVar, View view, Float f, Float f2) {
        int i2 = 0;
        if (view instanceof eh4) {
            eh4 eh4Var = (eh4) view;
            float floatValue = f.floatValue();
            float floatValue2 = f2.floatValue();
            float f3 = eh4Var.T;
            bh4 bh4Var = eh4Var.V;
            float f4 = bh4Var.i;
            bh4 bh4Var2 = eh4Var.W;
            float V1 = cn.V1(f4, bh4Var2.i, f3);
            float V12 = cn.V1(bh4Var.j, bh4Var2.j, f3);
            RectF rectF = eh4Var.y;
            rectF.set(V1 - cn.M(8.0f), V12 - cn.M(16.0f), V1 + eh4Var.e0 + cn.M(8.0f), V12 + cn.M(16.0f));
            if (rectF.contains(floatValue, floatValue2)) {
                i2 = 1;
            } else if (f3 > 0.5f && eh4Var.N.b != 4) {
                eh4Var.c(rectF, f3);
                if (!rectF.contains(floatValue, floatValue2) && (!eh4Var.a() || eh4Var.N.b != 3 || !eh4Var.k0.contains(floatValue, floatValue2))) {
                    int i3 = 0;
                    while (true) {
                        RectF[] rectFArr = bh4Var2.e;
                        if (i3 >= rectFArr.length) {
                            break;
                        }
                        eh4.l(f3, rectF, bh4Var.e[i3], rectFArr[i3]);
                        if (rectF.contains(floatValue, floatValue2)) {
                            i2 = i3 + 10;
                            break;
                        }
                        i3++;
                    }
                } else {
                    i2 = 2;
                }
            }
            if (i2 == 1) {
                Z1(eh4Var);
                return;
            }
            if (i2 == 1) {
                eq5.V0(getParentActivity(), this, this.resourceProvider, null);
                return;
            }
            p08 ad = eh4Var.getAd();
            if (ad != null) {
                F1(ad);
                return;
            }
            return;
        }
        Object obj = yrcVar.H;
        int i4 = -1;
        if (!(obj instanceof qh7)) {
            int i5 = yrcVar.d;
            if (i5 == -1) {
                y1(i, k08Var.z);
                return;
            } else {
                if (i5 == -2) {
                    x1();
                    return;
                }
                return;
            }
        }
        qh7 qh7Var = (qh7) obj;
        vh4 vh4Var = view instanceof vh4 ? (vh4) view : null;
        if (vh4Var != null) {
            float floatValue3 = f.floatValue();
            float floatValue4 = f2.floatValue();
            mh4 mh4Var = vh4Var.O;
            if (vh4Var.h0 >= 1.0f && mh4Var.getVisibility() == 0 && floatValue4 >= mh4Var.getTop() && floatValue4 <= mh4Var.getBottom()) {
                float scrollX = (floatValue3 + mh4Var.getScrollX()) - vh4.n();
                int i6 = 0;
                while (true) {
                    int[] iArr = vh4Var.K0;
                    if (i6 >= iArr.length) {
                        break;
                    }
                    if (scrollX >= iArr[i6] && scrollX <= r11 + vh4Var.L0[i6]) {
                        i4 = i6;
                        break;
                    }
                    i6++;
                }
            }
        }
        if (i4 >= 0) {
            ArrayList arrayList = new ArrayList(vh4Var.getMedia());
            if (i4 >= arrayList.size() || getParentActivity() == null) {
                return;
            }
            String f5 = si4.f((qh7) arrayList.get(i4));
            qh7 message = vh4Var.getMessage();
            vi4 M0 = f5 != null ? M0(i, message, "open_media", f5) : null;
            qh7 qh7Var2 = (qh7) arrayList.get(0);
            PhotoViewer.r0().U1(null, this, null);
            if (!PhotoViewer.r0().o1(arrayList, i4, qh7.E0(qh7Var2.k), 0L, 0L, new b08(this, i, message)) || M0 == null) {
                return;
            }
            x0(M0, true, null);
            return;
        }
        if (vh4Var != null && vh4Var.h0 > 0.5f && vh4Var.b0 && vh4Var.G0 > vh4Var.H0 && vh4Var.i0 < 1.0f) {
            if (vh4Var.getParent() instanceof View) {
                View view2 = (View) vh4Var.getParent();
                float showMoreBottom = vh4Var.getShowMoreBottom() + vh4Var.getY();
                if (showMoreBottom <= view2.getHeight() - view2.getPaddingBottom()) {
                }
            }
            String I1 = I1(i, qh7Var);
            HashMap hashMap = this.a0;
            l08 l08Var = (l08) hashMap.get(I1);
            if (l08Var == null || l08Var.b < 1.0f) {
                O1(M0(i, qh7Var, "expand", null));
            }
            if (l08Var == null) {
                l08Var = new l08(this, 0.0f, 0.0f);
                hashMap.put(I1, l08Var);
            }
            l08Var.a(1.0f);
            return;
        }
        Bundle bundle = new Bundle();
        long E0 = qh7.E0(qh7Var.k);
        bundle.putLong(E0 < 0 ? "chat_id" : "user_id", Math.abs(E0));
        bundle.putInt("message_id", qh7Var.i1());
        bundle.putBoolean("from_news", true);
        if (getMessagesController().C(bundle, this, null, null)) {
            B0(i, qh7Var);
            wx1 wx1Var = new wx1(bundle);
            wx1Var.Jb = qh7Var;
            this.e0.b();
            K1(wx1Var, i, qh7Var);
            presentFragment(wx1Var);
        }
    }

    public final void i2(boolean z) {
        c4b c4bVar = this.P;
        if (c4bVar != null) {
            c4bVar.setContentDescription(uo6.M0(this.X ? 2131747876 : 2131747873, null));
            yi9 iconView = this.P.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.y0 == null) {
                vi9 vi9Var = new vi9(R.raw.media_shrink, cn.M(24.0f), cn.M(24.0f));
                vi9Var.N(iconView);
                vi9Var.F(true);
                vi9Var.h = true;
                vi9Var.G(0);
                this.y0 = vi9Var;
                vi9 vi9Var2 = new vi9(R.raw.media_enlarge, cn.M(24.0f), cn.M(24.0f));
                vi9Var2.N(iconView);
                vi9Var2.F(true);
                vi9Var2.h = true;
                vi9Var2.G(0);
                this.z0 = vi9Var2;
            }
            vi9 vi9Var3 = this.X ? this.z0 : this.y0;
            if (!z || (Build.VERSION.SDK_INT >= 26 && !ValueAnimator.areAnimatorsEnabled())) {
                vi9Var3.stop();
                vi9Var3.J(vi9Var3.e[0] - 1, false, false);
                iconView.setImageDrawable(vi9Var3);
            } else {
                this.y0.I(0);
                this.z0.I(0);
                iconView.setImageDrawable(vi9Var3);
                vi9Var3.start();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final Boolean j1(final int i, yrc yrcVar, View view) {
        final qh7 qh7Var;
        d76 d76Var;
        final int i2;
        Bundle bundle;
        String str;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        int i3;
        final o08 o08Var = this;
        if (view instanceof eh4) {
            o08Var.Z1((eh4) view);
            return Boolean.TRUE;
        }
        Object obj = yrcVar.H;
        if (!(obj instanceof qh7) || !(view instanceof vh4)) {
            return Boolean.FALSE;
        }
        vh4 vh4Var = (vh4) view;
        final qh7 qh7Var2 = (qh7) obj;
        ArrayList arrayList = (ArrayList) yrcVar.I;
        l08 l08Var = (l08) o08Var.Z.get(I1(i, qh7Var2));
        if (l08Var == null) {
            l08Var = o08Var.Y;
        }
        if (!l08Var.b() && o08Var.fragmentView != null) {
            final byte b = 1;
            final byte b2 = 0;
            boolean z = i != 1;
            if (arrayList == null || arrayList.isEmpty()) {
                arrayList = new ArrayList(Collections.singletonList(qh7Var2));
            }
            final ArrayList arrayList2 = arrayList;
            byte b3 = 22;
            if (o08Var.e1(i, qh7Var2)) {
                final d76 K = d76.K(o08Var, vh4Var);
                if (z) {
                    final byte b4 = 0;
                    Runnable runnable = new Runnable(o08Var) { // from class: tz7
                        public final /* synthetic */ o08 b;

                        {
                            this.b = o08Var;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b4;
                            qh7 qh7Var3 = qh7Var2;
                            int i4 = i;
                            d76 d76Var2 = K;
                            o08 o08Var2 = this.b;
                            o08Var2.getClass();
                            switch (b5) {
                                case 0:
                                    d76Var2.v();
                                    o08Var2.V1(i4, qh7Var3, true);
                                    break;
                                default:
                                    d76Var2.B = true;
                                    d76Var2.v();
                                    o08Var2.V1(i4, qh7Var3, false);
                                    break;
                            }
                        }
                    };
                    final byte b5 = 1;
                    o08Var = this;
                    Runnable runnable2 = new Runnable(o08Var) { // from class: tz7
                        public final /* synthetic */ o08 b;

                        {
                            this.b = o08Var;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b52 = b5;
                            qh7 qh7Var3 = qh7Var2;
                            int i4 = i;
                            d76 d76Var2 = K;
                            o08 o08Var2 = this.b;
                            o08Var2.getClass();
                            switch (b52) {
                                case 0:
                                    d76Var2.v();
                                    o08Var2.V1(i4, qh7Var3, true);
                                    break;
                                default:
                                    d76Var2.B = true;
                                    d76Var2.v();
                                    o08Var2.V1(i4, qh7Var3, false);
                                    break;
                            }
                        }
                    };
                    d76Var = K;
                    i2 = i;
                    qh7Var = qh7Var2;
                    d76Var.q(o08Var.N0(22, runnable, runnable2));
                    d76Var.k();
                } else {
                    qh7Var = qh7Var2;
                    d76Var = K;
                    i2 = i;
                }
                final String L0 = o08Var.L0(i2, qh7Var);
                if (L0 != null) {
                    boolean[] zArr = new boolean[1];
                    d76Var.b(R.drawable.msg_block2, uo6.a0(null, null, zArr[0] ? 2131751280 : 2131751279, onc.G0(L0, zArr, null)), new Runnable(o08Var) { // from class: uz7
                        public final /* synthetic */ o08 b;

                        {
                            this.b = o08Var;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b6 = b2;
                            String str2 = L0;
                            o08 o08Var2 = this.b;
                            switch (b6) {
                                case 0:
                                    o08Var2.K0(str2);
                                    break;
                                default:
                                    o08Var2.K0(str2);
                                    break;
                            }
                        }
                    }, false);
                    d76Var.H();
                }
                final byte b6 = 0;
                d76Var.b(R.drawable.msg_share, uo6.M0(2131745015, null), new Runnable(o08Var) { // from class: vz7
                    public final /* synthetic */ o08 b;

                    {
                        this.b = o08Var;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b6) {
                            case 0:
                                this.b.Q0(i2, qh7Var, arrayList2);
                                break;
                            default:
                                this.b.Q0(i2, qh7Var, arrayList2);
                                break;
                        }
                    }
                }, false);
                int[] iArr = new int[2];
                o08Var.fragmentView.getLocationInWindow(iArr);
                int R0 = o08Var.R0() + iArr[1];
                int M = cn.M(72.0f) + ((o08Var.fragmentView.getRootView().getHeight() - iArr[1]) - o08Var.fragmentView.getHeight()) + o08Var.K;
                float M2 = (r2 - cn.M(16.0f)) / vh4Var.getWidth();
                float M3 = cn.M(22.0f) / M2;
                d76Var.Z(new h08(M3, M2, o08Var.getThemedColor(d7c.X5)));
                d76Var.C = cn.M(22.0f);
                d76Var.y = true;
                d76Var.z = true;
                d76Var.D = 0.5f;
                d76Var.l = (int) M3;
                d76Var.k = 0;
                d76Var.u = true;
                d76Var.v = true;
                d76Var.S = true;
                d76Var.b0 = M2;
                d76Var.c0 = true;
                d76Var.a0 = true;
                d76Var.W = R0;
                d76Var.X = M;
                d76Var.o0 = true;
                d76Var.g0 = true;
                d76Var.c0();
            } else if (o08Var.getParentActivity() != null) {
                Point point = cn.q;
                if (point.x <= point.y) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("chat_id", -qh7.E0(qh7Var2.k));
                    bundle2.putInt("message_id", qh7Var2.i1());
                    if (o08Var.getMessagesController().C(bundle2, o08Var, null, null)) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, o08Var.resourceProvider, o08Var.getParentActivity());
                        if (z) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.a(o08Var.N0(12, new Runnable(o08Var) { // from class: zz7
                                public final /* synthetic */ o08 b;

                                {
                                    this.b = o08Var;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b7 = b2;
                                    qh7 qh7Var3 = qh7Var2;
                                    int i4 = i;
                                    o08 o08Var2 = this.b;
                                    switch (b7) {
                                        case 0:
                                            o08Var2.finishPreviewFragment();
                                            o08Var2.V1(i4, qh7Var3, true);
                                            break;
                                        default:
                                            o08Var2.finishPreviewFragment();
                                            o08Var2.V1(i4, qh7Var3, false);
                                            break;
                                    }
                                }
                            }, new Runnable(o08Var) { // from class: zz7
                                public final /* synthetic */ o08 b;

                                {
                                    this.b = o08Var;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b7 = b;
                                    qh7 qh7Var3 = qh7Var2;
                                    int i4 = i;
                                    o08 o08Var2 = this.b;
                                    switch (b7) {
                                        case 0:
                                            o08Var2.finishPreviewFragment();
                                            o08Var2.V1(i4, qh7Var3, true);
                                            break;
                                        default:
                                            o08Var2.finishPreviewFragment();
                                            o08Var2.V1(i4, qh7Var3, false);
                                            break;
                                    }
                                }
                            }), eff.o(-1, 64));
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new l8(o08Var.getParentActivity(), o08Var.resourceProvider), eff.o(-1, 8));
                        }
                        final String L02 = o08Var.L0(i, qh7Var2);
                        if (L02 != null) {
                            boolean z2 = !z;
                            boolean[] zArr2 = new boolean[1];
                            String a0 = uo6.a0(null, null, zArr2[0] ? 2131751280 : 2131751279, onc.G0(L02, zArr2, null));
                            Runnable runnable3 = new Runnable(o08Var) { // from class: uz7
                                public final /* synthetic */ o08 b;

                                {
                                    this.b = o08Var;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b62 = b;
                                    String str2 = L02;
                                    o08 o08Var2 = this.b;
                                    switch (b62) {
                                        case 0:
                                            o08Var2.K0(str2);
                                            break;
                                        default:
                                            o08Var2.K0(str2);
                                            break;
                                    }
                                }
                            };
                            i3 = 2131745015;
                            bundle = bundle2;
                            str = null;
                            c8 L1 = L1(actionBarPopupWindow$ActionBarPopupWindowLayout2, z2, false, R.drawable.msg_block2, a0, runnable3);
                            actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                            L1.setMultiline(false);
                        } else {
                            bundle = bundle2;
                            str = null;
                            actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                            i3 = 2131745015;
                        }
                        final byte b7 = 1;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        L1(actionBarPopupWindow$ActionBarPopupWindowLayout3, !z && L02 == null, true, R.drawable.msg_share, uo6.M0(i3, str), new Runnable(this) { // from class: vz7
                            public final /* synthetic */ o08 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                switch (b7) {
                                    case 0:
                                        this.b.Q0(i, qh7Var2, arrayList2);
                                        break;
                                    default:
                                        this.b.Q0(i, qh7Var2, arrayList2);
                                        break;
                                }
                            }
                        });
                        V0();
                        View view2 = this.fragmentView;
                        if (view2 != null && view2.getWidth() != 0) {
                            if (this.H0 == null) {
                                wb wbVar = new wb(b3, getParentActivity(), this);
                                this.H0 = wbVar;
                                wbVar.setForeground(new ColorDrawable(mr2.p(getThemedColor(d7c.X5), 100)));
                                this.H0.setImportantForAccessibility(2);
                                this.H0.setOnClickListener(new mz7(this, (byte) 1));
                                ((FrameLayout) this.fragmentView).addView(this.H0, eff.c(-1.0f, -1));
                            }
                            int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
                            int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
                            Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                            createBitmap.eraseColor(getThemedColor(d7c.X5));
                            Canvas canvas = new Canvas(createBitmap);
                            canvas.scale(0.11111111f, 0.11111111f);
                            this.H0.setVisibility(8);
                            this.fragmentView.draw(canvas);
                            Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / v28.J2));
                            this.H0.setBackground(new BitmapDrawable(getParentActivity().getResources(), createBitmap));
                            this.H0.setAlpha(0.0f);
                            this.H0.setVisibility(0);
                            this.H0.bringToFront();
                            X1(false);
                        }
                        B0(i, qh7Var2);
                        wx1 wx1Var = new wx1(bundle);
                        if (presentFragmentAsPreviewWithMenu(wx1Var, actionBarPopupWindow$ActionBarPopupWindowLayout3)) {
                            wx1Var.ra = true;
                        } else {
                            a1();
                        }
                    }
                }
            }
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j2(int i, boolean z) {
        String str;
        boolean z2;
        Boolean bool;
        if (i != 0 && i != 1) {
            return;
        }
        k08[] k08VarArr = this.b;
        k08 k08Var = k08VarArr[i];
        if (k08Var.l == null) {
            return;
        }
        if (!this.Q) {
            boolean z3 = k08Var.H;
            if (i == 0) {
                if (z3) {
                    str = uo6.M0(2131747865, null);
                }
            } else if (z3) {
                str = uo6.M0(2131747865, null);
            } else if (k08Var.h != null) {
                k08 k08Var2 = k08VarArr[1];
                j08 j08Var = k08Var2.h;
                int i2 = -1;
                if (j08Var != null && j08Var.getChildCount() != 0) {
                    int round = Math.round(T0(1));
                    for (int i3 = 0; i3 < k08Var2.h.getChildCount(); i3++) {
                        View childAt = k08Var2.h.getChildAt(i3);
                        k08Var2.h.getClass();
                        int U = RecyclerView.U(childAt);
                        if (U >= 0 && childAt.getBottom() > cn.M(1.0f) + round && (i2 < 0 || U < i2)) {
                            i2 = U;
                        }
                    }
                }
                if (i2 > 0) {
                    int i4 = 0;
                    for (int i5 = 0; i5 < i2; i5++) {
                        yrc G = k08Var.h.j3.G(i5);
                        if (G != null) {
                            Object obj = G.H;
                            if (obj instanceof qh7) {
                                TLRPC.Message message = ((qh7) obj).k;
                                if (k08Var.J != null) {
                                    TL_feed.FeedPosition feedPosition = new TL_feed.FeedPosition();
                                    feedPosition.date = message.date;
                                    feedPosition.id = message.id;
                                    if (!d1(feedPosition, k08Var.J)) {
                                    }
                                    i4++;
                                } else {
                                    if (!k08Var.f.contains(M1(message))) {
                                    }
                                    i4++;
                                }
                            }
                        }
                    }
                    if (i4 > 0) {
                        str = uo6.a0(null, null, 2131747864, Integer.valueOf(i4));
                    }
                }
            }
            z2 = str != null;
            if (z2) {
                TextView textView = k08Var.o;
                if (textView != null && !TextUtils.equals(textView.getText(), str)) {
                    k08Var.o.setText(str);
                    m08 m08Var = k08Var.l;
                    if (m08Var.isInLayout()) {
                        m08Var.post(new r17(m08Var, (byte) 23));
                    }
                }
                k08Var.l.setContentDescription(str);
            }
            bool = k08Var.p;
            if (bool == null && bool.booleanValue() == z2) {
                return;
            }
            k08Var.p = Boolean.valueOf(z2);
            k08Var.l.animate().cancel();
            m08 m08Var2 = k08Var.l;
            if (z) {
                m08Var2.setAlpha(z2 ? 1.0f : 0.0f);
                k08Var.l.setScaleX(z2 ? 1.0f : 0.7f);
                k08Var.l.setScaleY(z2 ? 1.0f : 0.7f);
                k08Var.l.setTranslationY(z2 ? 0.0f : -cn.M(10.0f));
                k08Var.l.setVisibility(z2 ? 0 : 4);
                return;
            }
            if (!z2) {
                m08Var2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(-cn.M(10.0f)).setDuration(320L).setInterpolator(k93.h).withEndAction(new r17(k08Var, (byte) 25)).start();
                return;
            }
            if (m08Var2.getVisibility() != 0) {
                k08Var.l.setAlpha(0.0f);
                k08Var.l.setScaleX(0.7f);
                k08Var.l.setScaleY(0.7f);
                k08Var.l.setTranslationY(-cn.M(10.0f));
            }
            k08Var.l.setVisibility(0);
            k08Var.l.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(k93.h).withEndAction(null).start();
            return;
        }
        str = null;
        if (str != null) {
        }
        if (z2) {
        }
        bool = k08Var.p;
        if (bool == null) {
        }
        k08Var.p = Boolean.valueOf(z2);
        k08Var.l.animate().cancel();
        m08 m08Var22 = k08Var.l;
        if (z) {
        }
    }

    @Override // ow6
    public final jb5 k() {
        return getBaseSimpleGlass().e();
    }

    public final void k1() {
        int P0 = P0();
        byte b = 1;
        if (P0 != 2) {
            byte b2 = 3;
            if (P0 == 3) {
                s0(true);
                return;
            }
            if (this.f) {
                return;
            }
            HashSet hashSet = this.d;
            if (hashSet.isEmpty() || hashSet.equals(this.e)) {
                return;
            }
            this.f = true;
            h2(true);
            TLMethod_feed_setInterestCategories tLMethod_feed_setInterestCategories = new TLMethod_feed_setInterestCategories();
            tLMethod_feed_setInterestCategories.category_ids.addAll(hashSet);
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_feed_setInterestCategories, new ao7(this, tLMethod_feed_setInterestCategories, b2)), this.classGuid);
            return;
        }
        if (this.n0 == 0) {
            if (this.s0 == null) {
                this.s0 = c2();
            }
            HashSet hashSet2 = new HashSet();
            ArrayList d = g18.d(this.currentAccount);
            int size = d.size();
            int i = 0;
            while (i < size) {
                Object obj = d.get(i);
                i++;
                hashSet2.add(Integer.valueOf(((ip7) obj).a));
            }
            HashSet hashSet3 = new HashSet(this.o0);
            hashSet3.retainAll(hashSet2);
            g18.n(this.currentAccount, hashSet2, hashSet3);
            this.n0 = (byte) 2;
            g2(this.b[1]);
            h2(true);
            g18.l(this.currentAccount, new pz7(this, b));
        }
    }

    public final void k2(int i) {
        FrameLayout frameLayout;
        if ((i == 0 || i == 1) && (frameLayout = this.b[i].k) != null) {
            frameLayout.setTranslationY(T0(i) - cn.M(4.0f));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ void l1(TLObject tLObject, k08 k08Var) {
        int i;
        int i2;
        ArrayList arrayList;
        boolean z;
        j08 j08Var;
        if (this.h) {
            return;
        }
        if (tLObject instanceof TL_feed.FeedMessages) {
            g18.a(this.currentAccount, g18.p((TL_feed.FeedMessages) tLObject));
        }
        k08Var.F = false;
        ArrayList arrayList2 = k08Var.a;
        if (k08Var.t && k08Var.y) {
            return;
        }
        boolean X0 = X0(k08Var);
        if (X0 && (j08Var = k08Var.h) != null) {
            if (j08Var.getChildCount() > 0) {
                i = k08Var.h.i3.K0();
                View m = i >= 0 ? k08Var.h.i3.m(i) : null;
                if (m != null) {
                    i2 = m.getTop() - k08Var.h.getPaddingTop();
                }
            } else {
                i = 0;
                i2 = 0;
            }
            if (tLObject instanceof TL_feed.TL_feedMessages) {
                return;
            }
            TL_feed.TL_feedMessages tL_feedMessages = (TL_feed.TL_feedMessages) tLObject;
            y0(tL_feedMessages.users, tL_feedMessages.chats);
            TL_feed.FeedPosition feedPosition = tL_feedMessages.read_max_position;
            if (feedPosition != null && d1(feedPosition, k08Var.J)) {
                k08Var.J = tL_feedMessages.read_max_position;
            }
            ArrayList<TLRPC.Message> arrayList3 = tL_feedMessages.messages;
            int size = arrayList3.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    arrayList = arrayList2;
                    z = false;
                    break;
                }
                TLRPC.Message message = arrayList3.get(i3);
                i3++;
                TLRPC.Message message2 = message;
                if (message2 == null || message2.peer_id == null) {
                    arrayList = arrayList2;
                } else {
                    HashSet hashSet = k08Var.b;
                    StringBuilder sb = new StringBuilder();
                    arrayList = arrayList2;
                    sb.append(qh7.E0(message2));
                    sb.append(":");
                    sb.append(message2.id);
                    if (hashSet.contains(sb.toString())) {
                        z = true;
                        break;
                    }
                }
                arrayList2 = arrayList;
            }
            if (X0 && !z && tL_feedMessages.messages.size() >= 30) {
                k08Var.H = true;
                j2(1, true);
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList<TLRPC.Message> arrayList5 = tL_feedMessages.messages;
            int size2 = arrayList5.size();
            int i4 = 0;
            int i5 = 0;
            while (i5 < size2) {
                TLRPC.Message message3 = arrayList5.get(i5);
                i5++;
                TLRPC.Message message4 = message3;
                int size3 = arrayList.size();
                if (p0(k08Var, message4, i4)) {
                    if (arrayList.size() > size3) {
                        i4++;
                    }
                    arrayList4.add(M1(message4));
                }
            }
            if (i4 <= 0) {
                j2(1, true);
                return;
            }
            if (X0 && k08Var.J == null) {
                k08Var.f.addAll(arrayList4);
            }
            f2(k08Var);
            Q1(1);
            j08 j08Var2 = k08Var.h;
            if (j08Var2 != null) {
                j08Var2.j3.O(false);
                if (X0 && i >= 0) {
                    k08Var.h.i3.g1(i + i4, i2);
                }
                k08Var.h.post(new oz7(this, (byte) 3));
                return;
            }
            return;
        }
        i = -1;
        i2 = 0;
        if (tLObject instanceof TL_feed.TL_feedMessages) {
        }
    }

    public final void l2(int i) {
        k08 k08Var;
        String str;
        k08 k08Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        j08 j08Var = k08Var2.h;
        int i2 = 0;
        while (j08Var != null && i2 < j08Var.getChildCount()) {
            View childAt = j08Var.getChildAt(i2);
            if (childAt instanceof vh4) {
                vh4 vh4Var = (vh4) childAt;
                if (vh4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    qh7 message = vh4Var.getMessage();
                    float y = childAt.getY() + j08Var.getTranslationY();
                    ti4 ti4Var = (ti4) k08Var2.d.get(M1(message.k));
                    long E0 = qh7.E0(message.k);
                    Integer num = (Integer) k08Var2.e.get(M1(message.k));
                    int intValue = num != null ? num.intValue() : message.i1();
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = j08Var.getPaddingTop();
                    k08Var = k08Var2;
                    float height2 = j08Var.getHeight() - Math.max(j08Var.getPaddingBottom(), this.S);
                    if (ti4Var == null) {
                        ti4Var = J0;
                    }
                    qh7 message2 = vh4Var.getMessage();
                    if (e1(i, message2)) {
                        l08 l08Var = (l08) this.a0.get(I1(i, message2));
                        str = (!vh4Var.b0 || vh4Var.G0 <= vh4Var.H0 || (l08Var != null && l08Var.b >= 1.0f)) ? "whole" : "cut";
                    } else {
                        str = "card";
                    }
                    ui4 a = h9f.a(E0, intValue, j, y, height, paddingTop, height2, new ti4(ti4Var.a, ti4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    k08Var2 = k08Var;
                }
            }
            k08Var = k08Var2;
            i2++;
            k08Var2 = k08Var;
        }
        this.c0[i].a.d(arrayList);
    }

    public final void m1(TLObject tLObject) {
        if (this.h) {
            return;
        }
        this.n = false;
        boolean z = tLObject instanceof TL_feed.TL_interestCategories;
        k08[] k08VarArr = this.b;
        if (!z) {
            this.r = true;
            g2(k08VarArr[0]);
            return;
        }
        TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
        int i = this.currentAccount;
        g18 e = g18.e(i);
        e.i = true;
        e.h = tL_interestCategories;
        e.r(i);
        ArrayList arrayList = this.c;
        arrayList.clear();
        arrayList.addAll(tL_interestCategories.categories);
        if (!this.f) {
            HashSet hashSet = this.d;
            HashSet hashSet2 = this.e;
            if (hashSet.equals(hashSet2)) {
                hashSet.clear();
                hashSet.addAll(tL_interestCategories.selected);
                hashSet2.clear();
                hashSet2.addAll(tL_interestCategories.selected);
            }
        }
        h2(false);
        g2(k08VarArr[0]);
    }

    public final void m2() {
        eu1 eu1Var;
        if (this.H == null || (eu1Var = this.x) == null) {
            return;
        }
        int currentPosition = eu1Var.getCurrentPosition();
        float positionAnimated = this.x.getPositionAnimated();
        float f = currentPosition;
        float V1 = cn.V1(U1(currentPosition), U1(positionAnimated > f ? currentPosition + 1 : currentPosition - 1), Math.abs(positionAnimated - f));
        float M = cn.M(48.0f);
        float R0 = (R0() - cn.M(9.0f)) - V1;
        float U0 = U0();
        this.H.setTranslationY(cn.V1(R0, U0, this.I));
        this.x.setTranslationY((U0 - R0) * this.I);
        float V12 = cn.V1(1.0f - (V1 / M), 1.0f, this.I);
        this.H.setAlpha(V12);
        this.H.setVisibility(V12 > 0.0f ? 0 : 4);
        this.H.setBlurredBackgroundVisibility(this.I);
        this.H.setTranslationZ(this.I > 0.0f ? cn.M(1.0f) : 0.0f);
        float f2 = 1.0f - this.I;
        c08 c08Var = this.y;
        if (c08Var != null) {
            c08Var.setAlpha(f2);
        }
        b4b b4bVar = this.W;
        if (b4bVar != null) {
            b4bVar.setAlpha(f2);
            this.W.setVisibility(f2 > 0.0f ? 0 : 4);
            v3b v3bVar = this.simpleActionBar;
            if (v3bVar != null) {
                v3bVar.setMenuPillAlpha(f2);
            }
        }
        View backButton = this.simpleActionBar.getBackButton();
        if (backButton != null) {
            backButton.setAlpha(f2);
            backButton.setVisibility(f2 > 0.0f ? 0 : 4);
            this.simpleActionBar.invalidate();
        }
        k2(0);
        k2(1);
    }

    public final q08 n0(int i) {
        if (i < 0) {
            return null;
        }
        q08[] q08VarArr = this.x0;
        if (i >= q08VarArr.length) {
            return null;
        }
        if (q08VarArr[i] == null) {
            q08VarArr[i] = new q08(this.currentAccount, i == 0);
        }
        return q08VarArr[i];
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x01e8, code lost:
    
        r1 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n1(TLObject tLObject, k08 k08Var, int i, boolean z, String str, boolean z2) {
        boolean z3;
        int i2;
        int i3;
        int i4;
        byte b;
        boolean z4;
        j08 j08Var;
        d08 d08Var;
        j08 j08Var2;
        j08 j08Var3;
        ArrayList<TL_feed.FeedItem> arrayList;
        int i5;
        TLRPC.Message message;
        if (this.h) {
            return;
        }
        if (tLObject instanceof TL_feed.FeedMessages) {
            g18.a(this.currentAccount, g18.p((TL_feed.FeedMessages) tLObject));
        }
        boolean z5 = false;
        k08Var.t = false;
        if (k08Var.x) {
            k08Var.x = false;
            y1(i, true);
            return;
        }
        if (k08Var.B) {
            k08Var.A |= z;
            y1(i, false);
            return;
        }
        if (i == 2 && !str.equals(this.U)) {
            if (TextUtils.isEmpty(this.U) || this.V != null) {
                g2(k08Var);
                return;
            } else {
                y1(i, true);
                return;
            }
        }
        boolean z6 = z2 || !k08Var.u;
        k08Var.u = true;
        k08Var.y = false;
        if (z2 && ((tLObject instanceof TL_feed.ForYouFeed) || (tLObject instanceof TL_feed.TL_feedMessages))) {
            D0(i);
        }
        int i6 = -1;
        if (tLObject instanceof TL_feed.ForYouFeed) {
            TL_feed.ForYouFeed forYouFeed = (TL_feed.ForYouFeed) tLObject;
            Long valueOf = (forYouFeed.flags & 1) != 0 ? Long.valueOf(forYouFeed.recommendation_id) : null;
            y0(forYouFeed.users, forYouFeed.chats);
            i2 = forYouFeed.items.size();
            ArrayList<TL_feed.FeedItem> arrayList2 = forYouFeed.items;
            int size = arrayList2.size();
            int i7 = 0;
            i3 = 0;
            int i8 = 0;
            while (i8 < size) {
                TL_feed.FeedItem feedItem = arrayList2.get(i8);
                i8++;
                TL_feed.FeedItem feedItem2 = feedItem;
                if (feedItem2 instanceof TL_feed.TL_feedItemMessage) {
                    TL_feed.TL_feedItemMessage tL_feedItemMessage = (TL_feed.TL_feedItemMessage) feedItem2;
                    i7++;
                    w0(k08Var, Collections.singletonList(tL_feedItemMessage.message), new ti4(valueOf, i7, "preview"));
                    if (p0(k08Var, tL_feedItemMessage.message, i6)) {
                        i3++;
                    }
                } else if (feedItem2 instanceof TL_feed.TL_feedItemMessageGroup) {
                    ArrayList<TLRPC.Message> arrayList3 = ((TL_feed.TL_feedItemMessageGroup) feedItem2).messages;
                    if (arrayList3 != null) {
                        i7++;
                        w0(k08Var, arrayList3, new ti4(valueOf, i7, "preview"));
                    }
                    if (arrayList3 == null || arrayList3.isEmpty()) {
                        i5 = -1;
                        message = null;
                    } else {
                        int size2 = arrayList3.size();
                        int i9 = 0;
                        while (true) {
                            if (i9 >= size2) {
                                message = arrayList3.get(0);
                                break;
                            }
                            TLRPC.Message message2 = arrayList3.get(i9);
                            i9++;
                            message = message2;
                            if (message != null && !TextUtils.isEmpty(message.message)) {
                                break;
                            }
                        }
                        i5 = -1;
                    }
                    if (p0(k08Var, message, i5)) {
                        i3++;
                    }
                    if (arrayList3 != null) {
                        int size3 = arrayList3.size();
                        int i10 = 0;
                        while (i10 < size3) {
                            TLRPC.Message message3 = arrayList3.get(i10);
                            i10++;
                            TLRPC.Message message4 = message3;
                            ArrayList<TL_feed.FeedItem> arrayList4 = arrayList2;
                            if (message4 != message) {
                                p0(k08Var, message4, -1);
                            }
                            arrayList2 = arrayList4;
                        }
                    }
                } else {
                    arrayList = arrayList2;
                    if ((feedItem2 instanceof TL_feed.TL_feedItemInterestCategories) && i == 0 && !this.s && !W0(k08Var)) {
                        k08Var.a.add(feedItem2);
                    }
                    arrayList2 = arrayList;
                    z5 = false;
                    i6 = -1;
                }
                arrayList = arrayList2;
                arrayList2 = arrayList;
                z5 = false;
                i6 = -1;
            }
            z3 = z5;
        } else if (tLObject instanceof TL_feed.TL_feedMessages) {
            TL_feed.TL_feedMessages tL_feedMessages = (TL_feed.TL_feedMessages) tLObject;
            y0(tL_feedMessages.users, tL_feedMessages.chats);
            TL_feed.FeedPosition feedPosition = tL_feedMessages.read_max_position;
            if (feedPosition != null && d1(feedPosition, k08Var.J)) {
                k08Var.J = tL_feedMessages.read_max_position;
            }
            i2 = tL_feedMessages.messages.size();
            ArrayList<TLRPC.Message> arrayList5 = tL_feedMessages.messages;
            int size4 = arrayList5.size();
            int i11 = 0;
            i3 = 0;
            while (i11 < size4) {
                TLRPC.Message message5 = arrayList5.get(i11);
                i11++;
                if (p0(k08Var, message5, -1)) {
                    i3++;
                }
            }
            TL_feed.FeedPosition feedPosition2 = tL_feedMessages.min_position;
            if (feedPosition2 != null) {
                k08Var.I = feedPosition2;
            } else if (!tL_feedMessages.messages.isEmpty()) {
                TLRPC.Message message6 = (TLRPC.Message) y50.g(1, tL_feedMessages.messages);
                TL_feed.FeedPosition feedPosition3 = new TL_feed.FeedPosition();
                k08Var.I = feedPosition3;
                feedPosition3.date = message6.date;
                feedPosition3.peer = message6.peer_id;
                feedPosition3.id = message6.id;
            }
            z3 = false;
        } else {
            if (!(tLObject instanceof TL_feed.TL_feedMessagesNotModified)) {
                k08Var.w = true;
                k08Var.A = z;
                if (k08Var.C) {
                    k08Var.H = true;
                }
            }
            z3 = false;
            i2 = 0;
            i3 = 0;
        }
        k08Var.C = z3;
        if (!k08Var.w) {
            if (i != 2) {
                if (i == 0) {
                }
                k08Var.v = r1;
                if (i != 0 || i == 1) {
                    Q1(i);
                }
            }
            boolean z7 = true;
            k08Var.v = z7;
            if (i != 0) {
            }
            Q1(i);
        }
        boolean z8 = z6 & ((k08Var.w || k08Var.h == null) ? false : true);
        if (z8) {
            i4 = 0;
            k08Var.h.j3.O(false);
        } else {
            i4 = 0;
            g2(k08Var);
        }
        if (z2 && !k08Var.w && (j08Var3 = k08Var.h) != null) {
            j08Var3.B0(i4);
        }
        if (i == 0 && !k08Var.w && (z2 || z8)) {
            this.i0 = System.currentTimeMillis();
            cq7.w1(this.currentAccount).d4.edit().putLong("news_for_you_viewed", this.i0).remove("news_for_you_post").apply();
        }
        if (z8 && (j08Var2 = k08Var.h) != null) {
            j08Var2.getViewTreeObserver().addOnPreDrawListener(new jb(j08Var2, (byte) 6));
            j08Var2.invalidate();
        }
        if (!z2 || (d08Var = k08Var.j) == null) {
            b = 0;
        } else {
            b = 0;
            d08Var.setRefreshing(false);
        }
        if (i == 1 && (j08Var = k08Var.h) != null) {
            j08Var.post(new yz7(this, k08Var, b));
        }
        if (i == 0) {
            if (z2 && !this.f && !W0(k08Var)) {
                HashSet hashSet = this.d;
                hashSet.clear();
                hashSet.addAll(this.e);
            }
            z4 = true;
            h2(true);
        } else {
            z4 = true;
        }
        if (i == 0 || i == z4) {
            j2(i, z4);
        }
        if (z2) {
            z0(i);
        }
        j08 j08Var4 = k08Var.h;
        if (j08Var4 != null) {
            j08Var4.post(new nz7(this, i, (byte) 3));
        }
    }

    public final void o1(k08 k08Var, int i, ls7 ls7Var) {
        if (this.h) {
            return;
        }
        k08Var.D = false;
        k08Var.E = true;
        if (ls7Var != null) {
            ArrayList arrayList = ls7Var.c;
            ArrayList arrayList2 = ls7Var.b;
            ArrayList arrayList3 = ls7Var.a;
            if (!arrayList2.isEmpty()) {
                getMessagesController().p4(arrayList2, true);
            }
            if (!arrayList.isEmpty()) {
                getMessagesController().i4(arrayList, true);
            }
            if (i == 0 && this.i0 == 0) {
                this.i0 = ls7Var.f;
            }
            boolean z = i == 0 && !arrayList3.isEmpty() && Math.max(0L, System.currentTimeMillis() - this.i0) >= 3600000;
            if (z && !k08Var.u) {
                k08Var.A = true;
            }
            if (k08Var.a.isEmpty() && !arrayList3.isEmpty() && !z) {
                int size = arrayList3.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList3.get(i2);
                    i2++;
                    p0(k08Var, (TLRPC.Message) obj, -1);
                }
                k08Var.I = ls7Var.d;
                k08Var.J = ls7Var.e;
                k08Var.u = true;
                j08 j08Var = k08Var.h;
                if (j08Var != null) {
                    j08Var.j3.O(false);
                    if (i == 0) {
                        j08 j08Var2 = this.b[0].h;
                        String string = cq7.w1(this.currentAccount).d4.getString("news_for_you_post", null);
                        if (j08Var2 != null) {
                            jtc jtcVar = j08Var2.j3;
                            if (string != null) {
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= jtcVar.H.size()) {
                                        break;
                                    }
                                    yrc G = jtcVar.G(i3);
                                    if (G != null) {
                                        Object obj2 = G.H;
                                        if ((obj2 instanceof qh7) && string.equals(M1(((qh7) obj2).k))) {
                                            j08Var2.i3.g1(i3, cq7.w1(this.currentAccount).d4.getInt("news_for_you_offset", 0));
                                            break;
                                        }
                                    }
                                    i3++;
                                }
                            }
                        }
                    }
                    k08Var.h.post(new nz7(this, i, (byte) 4));
                }
                A1(i);
                return;
            }
        }
        if (!k08Var.u) {
            y1(i, false);
        } else if (k08Var.G) {
            A1(i);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.Q) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        E0();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        dx5 dx5Var = this.parentLayout;
        if (dx5Var == null || !((ActionBarLayout) dx5Var).w()) {
            a1();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        int i = 0;
        if (!super.onFragmentCreate()) {
            return false;
        }
        getNotificationCenter().b(this, v28.Q);
        byte b = 1;
        getNotificationCenter().b(this, 1);
        getNotificationCenter().b(this, v28.R);
        getNotificationCenter().b(this, v28.S);
        getNotificationCenter().b(this, v28.r);
        w1();
        this.k0 = g18.e(this.currentAccount).c ? 1 : 0;
        int i2 = this.currentAccount;
        ConnectionsManager.getInstance(i2).sendRequest(new TLMethod_feed_getSettings(), new zy0(i2, (byte) 3));
        this.i0 = cq7.w1(this.currentAccount).d4.getLong("news_for_you_viewed", 0L);
        while (true) {
            ri4[] ri4VarArr = this.c0;
            if (i >= ri4VarArr.length) {
                break;
            }
            ri4VarArr[i] = new ri4(this.currentAccount, i == 2 ? "search" : i == 1 ? "added" : "feed");
            i++;
        }
        cn.h3(this.d0, 100L);
        String i3 = si4.i(this.currentAccount);
        if (i3 != null) {
            si4.e.postRunnable(new nz2(i3, b));
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        HashMap hashMap = this.F0;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            getFileLoader().f(((n08) it.next()).b);
        }
        hashMap.clear();
        a1();
        this.h = true;
        cn.r(this.d0);
        cj4 cj4Var = this.e0;
        cj4Var.e &= cj4Var.d;
        cj4Var.b();
        for (ri4 ri4Var : this.c0) {
            ri4Var.a.b(false);
            ri4Var.a();
        }
        h8b h8bVar = this.Y.c;
        if (h8bVar != null) {
            h8bVar.d();
        }
        Iterator it2 = this.Z.values().iterator();
        while (it2.hasNext()) {
            h8b h8bVar2 = ((l08) it2.next()).c;
            if (h8bVar2 != null) {
                h8bVar2.d();
            }
        }
        Iterator it3 = this.a0.values().iterator();
        while (it3.hasNext()) {
            h8b h8bVar3 = ((l08) it3.next()).c;
            if (h8bVar3 != null) {
                h8bVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.j1.d.remove(this);
        }
        oz7 oz7Var = this.V;
        if (oz7Var != null) {
            cn.r(oz7Var);
        }
        getNotificationCenter().n(this, v28.Q);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, v28.R);
        getNotificationCenter().n(this, v28.S);
        getNotificationCenter().n(this, v28.r);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (k08 k08Var : this.b) {
            yz7 yz7Var = k08Var.K;
            if (yz7Var != null) {
                cn.r(yz7Var);
                k08Var.K.run();
            }
            k08Var.h = null;
            k08Var.i = null;
            k08Var.j = null;
            k08Var.k = null;
            k08Var.l = null;
            k08Var.m = null;
            k08Var.n = null;
            k08Var.o = null;
            k08Var.p = null;
            k08Var.q = null;
            k08Var.r = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        if (this.j0) {
            R1();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        eu1 eu1Var;
        super.onResume();
        dx5 dx5Var = this.parentLayout;
        if (dx5Var == null || !((ActionBarLayout) dx5Var).w()) {
            a1();
        }
        C0();
        if (!this.g0 || (eu1Var = this.x) == null) {
            return;
        }
        A1(eu1Var.getCurrentPosition());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            fb5 fb5Var = this.a;
            if (fb5Var != null) {
                fb5Var.a(getThemedColor(d7c.X5));
            }
            rp3 rp3Var = this.H;
            if (rp3Var != null) {
                rp3Var.updateColors();
            }
            getThemedColor(d7c.h6);
            for (int i = 0; i < 2; i++) {
                k08 k08Var = this.b[i];
                int i2 = d7c.Bi;
                int themedColor = getThemedColor(i2);
                TextView textView = k08Var.o;
                if (textView != null) {
                    textView.setTextColor(themedColor);
                }
                ImageView imageView = k08Var.n;
                if (imageView != null) {
                    imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                }
                LinearLayout linearLayout = k08Var.m;
                if (linearLayout != null) {
                    int M = cn.M(19.0f);
                    int themedColor2 = getThemedColor(d7c.xi);
                    int q1 = d7c.q1(0.18f, getThemedColor(i2));
                    linearLayout.setBackground(d7c.h0(M, M, M, M, themedColor2, q1, q1));
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            a1();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        wb wbVar = this.H0;
        if (wbVar == null || wbVar.getVisibility() != 0) {
            return;
        }
        wb wbVar2 = this.H0;
        if (z) {
            f = 1.0f - f;
        }
        wbVar2.setAlpha(f);
    }

    public final boolean p0(k08 k08Var, TLRPC.Message message, int i) {
        int i2 = 0;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = qh7.E0(message) + ":" + message.id;
            HashSet hashSet = k08Var.b;
            ArrayList arrayList = k08Var.a;
            if (hashSet.add(str)) {
                qh7 qh7Var = new qh7(this.currentAccount, message, false, false);
                byte b = 1;
                if (k08Var == this.b[2]) {
                    qh7Var.Y5(this.U, true);
                }
                HashMap hashMap = k08Var.e;
                String M1 = M1(message);
                int i3 = message.id;
                Integer num = (Integer) hashMap.get(M1);
                if (num == null || i3 < num.intValue()) {
                    hashMap.put(M1, Integer.valueOf(i3));
                }
                if (message.grouped_id != 0) {
                    long E0 = qh7.E0(qh7Var.k);
                    long j = qh7Var.k.grouped_id;
                    while (true) {
                        IdentityHashMap identityHashMap = k08Var.c;
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        if (obj instanceof qh7) {
                            qh7 qh7Var2 = (qh7) obj;
                            TLRPC.Message message2 = qh7Var2.k;
                            if (message2.grouped_id == j && qh7.E0(message2) == E0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(qh7Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = jz6.s(qh7Var2);
                                }
                                arrayList2.add(qh7Var);
                                Collections.sort(arrayList2, new iv7(b));
                                if (!TextUtils.isEmpty(qh7Var2.k.message) || TextUtils.isEmpty(qh7Var.k.message)) {
                                    qh7Var = qh7Var2;
                                } else {
                                    identityHashMap.remove(qh7Var2);
                                    arrayList.set(i2, qh7Var);
                                }
                                identityHashMap.put(qh7Var, arrayList2);
                                return true;
                            }
                        }
                        i2++;
                    }
                }
                if (i < 0) {
                    arrayList.add(qh7Var);
                    return true;
                }
                arrayList.add(i, qh7Var);
                return true;
            }
        }
        return false;
    }

    public final /* synthetic */ wh4 p1(Context context, boolean z) {
        return new wh4(this.resourceProvider, context, !z);
    }

    @Override // eod
    public final void q(ipd ipdVar) {
        int i = ipdVar.a.f(8).d;
        if (this.S == i) {
            return;
        }
        this.S = i;
        h2(false);
    }

    public final void q1(TLObject tLObject, TLMethod_feed_setInterestCategories tLMethod_feed_setInterestCategories) {
        if (this.h) {
            return;
        }
        this.f = false;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            HashSet hashSet = this.e;
            hashSet.clear();
            hashSet.addAll(tLMethod_feed_setInterestCategories.category_ids);
            int i = this.currentAccount;
            ArrayList<Integer> arrayList = tLMethod_feed_setInterestCategories.category_ids;
            TL_feed.TL_interestCategories f = g18.f(i);
            if (f != null) {
                f.selected = new ArrayList<>(arrayList);
                g18.e(i).r(i);
            }
            this.s = true;
            k08[] k08VarArr = this.b;
            for (int size = k08VarArr[0].a.size() - 1; size >= 0; size--) {
                if (k08VarArr[0].a.get(size) instanceof TL_feed.TL_feedItemInterestCategories) {
                    k08VarArr[0].a.remove(size);
                }
            }
            g2(k08VarArr[0]);
            u51 Q = b61.b0(this).Q(R.raw.contact_check, 36, uo6.M0(2131747866, null));
            y41 y41Var = Q.e;
            Q.l = true;
            y41Var.pillStyle = true;
            y41Var.f();
            if (y41Var instanceof b51) {
                int themedColor = getThemedColor(d7c.qj);
                ((b51) y41Var).a.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, Color.red(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.green(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.blue(themedColor), 0.33333334f, 0.33333334f, 0.33333334f, 0.0f, 0.0f}));
            }
            Q.j();
        } else {
            bxb.v(null, 2131747867, b61.b0(this), null);
        }
        h2(true);
    }

    public final void r0(boolean z) {
        if (this.n0 != 0) {
            return;
        }
        if (this.s0 == null) {
            this.s0 = c2();
        }
        int i = this.currentAccount;
        byte b = 1;
        if (!cq7.w1(i).d4.getBoolean("news_src_archive_answered", false)) {
            cq7.w1(i).d4.edit().putBoolean("news_src_archive_answered", true).apply();
        }
        g18 e = g18.e(i);
        e.a = z;
        e.q(i);
        if (b2() != 2) {
            this.n0 = (byte) 1;
        }
        this.r0 = false;
        g2(this.b[1]);
        g18.l(this.currentAccount, new pz7(this, b));
    }

    public final void r1() {
        eq5.V0(getParentActivity(), this, this.resourceProvider, null);
    }

    public final void s0(boolean z) {
        if (this.v0) {
            return;
        }
        if (z) {
            g18.o(this.currentAccount, this.w0);
        }
        int i = this.currentAccount;
        byte b = 0;
        if (!cq7.w1(i).d4.getBoolean("news_tr_answered", false)) {
            cq7.w1(i).d4.edit().putBoolean("news_tr_answered", true).apply();
        }
        g18 e = g18.e(i);
        e.d = z;
        e.q(i);
        this.v0 = true;
        g2(this.b[0]);
        h2(true);
        if (z) {
            g18.k(this.currentAccount, new pz7(this, b));
        } else {
            cn.h3(new oz7(this, (byte) 4), 420L);
        }
        v0();
    }

    public final void s1(d76 d76Var, p08 p08Var) {
        d76Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = p08Var.b;
            b61 b0 = b61.b0(this);
            z6c z6cVar = this.resourceProvider;
            oz7 oz7Var = new oz7(this, (byte) 6);
            xz7 xz7Var = new xz7(this, p08Var, (byte) 3);
            int i2 = gs9.u1;
            if (parentActivity == null) {
                return;
            }
            TLMethod_messages_reportSponsoredMessage tLMethod_messages_reportSponsoredMessage = new TLMethod_messages_reportSponsoredMessage();
            byte[] bArr = tL_sponsoredMessage.random_id;
            tLMethod_messages_reportSponsoredMessage.random_id = bArr;
            tLMethod_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_reportSponsoredMessage, new jd5(parentActivity, z6cVar, 0L, bArr, xz7Var, b0, oz7Var, i));
        }
    }

    public final void t0(int i) {
        View m;
        float Z0;
        g08 g08Var = this.b0[i];
        j08 j08Var = this.b[i].h;
        if (g08Var == null || j08Var == null || (m = j08Var.i3.m(g08Var.e)) == null) {
            return;
        }
        boolean z = g08Var.h;
        l08 l08Var = this.Y;
        if (z) {
            float Z02 = Z0(m, -1.0f);
            float f = g08Var.i - (g08Var.j * Z02);
            float f2 = g08Var.k;
            float max = f2 >= 1.0f ? 0.0f : Math.max(0.0f, Math.min(1.0f, (l08Var.a - f2) / (1.0f - f2)));
            float f3 = g08Var.n;
            float f4 = 1.0f - max;
            Z0 = f3 - (Math.max(0.0f, f3 - g08Var.l) * f4);
            float f5 = g08Var.o;
            float max2 = (Math.max(0.0f, g08Var.m - f5) * f4) + f5;
            if (f + Z02 > max2) {
                f = max2 - Z02;
            }
            if (f >= Z0) {
                Z0 = f;
            }
        } else {
            if (!g08Var.d) {
                g08Var.b = Math.round(r2) - ((g08Var.f + g08Var.g) - (Z0(m, l08Var.b) / 2.0f));
                g08Var.d = true;
            }
            Z0 = ((g08Var.f + g08Var.g) - (Z0(m, -1.0f) / 2.0f)) + g08Var.b;
        }
        g08Var.a = Z0;
        g08Var.c = true;
        j08Var.i3.g1(g08Var.e, Math.round(Z0) - j08Var.getPaddingTop());
    }

    public final /* synthetic */ void t1() {
        if (this.v0) {
            return;
        }
        this.u0 = true;
        HashSet hashSet = this.w0;
        hashSet.clear();
        HashSet g = g18.g(this.currentAccount);
        if (g == null) {
            g = g18.c(this.currentAccount);
        }
        hashSet.addAll(g);
        hashSet.remove(w18.l(this.currentAccount));
        g2(this.b[0]);
        h2(true);
    }

    public final void u1(String str) {
        if (str.equals(w18.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.w0;
        if (equals) {
            whf.b(this, ki4.S, w18.l(this.currentAccount), new HashSet(hashSet), null, new pz7(this, (byte) 6));
            return;
        }
        if (!hashSet.remove(str)) {
            hashSet.add(str);
        }
        g2(this.b[0]);
        h2(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        for (k08 k08Var : this.b) {
            if (k08Var.h != null) {
                for (int i = 0; i < k08Var.h.getChildCount(); i++) {
                    View childAt = k08Var.h.getChildAt(i);
                    if (childAt instanceof vh4) {
                        ((vh4) childAt).D(true);
                    }
                }
            }
        }
        e2(0);
    }

    public final /* synthetic */ void v1() {
        this.glassEngine.g();
    }

    public final void w1() {
        if (this.h || cq7.w1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false)) {
            return;
        }
        cq7 messagesController = getMessagesController();
        if (messagesController.Y1.get(1) || messagesController.Y0(1).size() >= 1000) {
            return;
        }
        boolean z = messagesController.Z1.get(1);
        boolean z2 = !z;
        if (z && messagesController.a2.get(1)) {
            return;
        }
        messagesController.i3(1, -1, 100, z2, null);
    }

    public final void x0(vi4 vi4Var, boolean z, String str) {
        this.e0.a(vi4Var, z, PhotoViewer.D0() && PhotoViewer.r0().W0());
        si4.c(this.currentAccount, vi4Var, str);
    }

    public final void x1() {
        if (this.n || this.h) {
            return;
        }
        this.n = true;
        this.r = false;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new TLMethod_feed_getInterestCategories(), new sz7(this, (byte) 0)), this.classGuid);
    }

    @Override // ow6
    public final void y() {
        int currentPosition;
        if (this.R) {
            currentPosition = 2;
        } else {
            eu1 eu1Var = this.x;
            currentPosition = eu1Var != null ? eu1Var.getCurrentPosition() : -1;
        }
        if (currentPosition >= 0) {
            k08[] k08VarArr = this.b;
            if (k08VarArr[currentPosition].h != null) {
                if (currentPosition == 1 && k08VarArr[1].H) {
                    E1(1);
                } else {
                    S1(currentPosition);
                }
            }
        }
    }

    public final void y0(ArrayList arrayList, ArrayList arrayList2) {
        getMessagesController().p4(arrayList, false);
        getMessagesController().i4(arrayList2, false);
        getMessagesStorage().q1(arrayList, arrayList2, true, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y1(int i, boolean z) {
        TLMethod_feed_getForYou tLMethod_feed_getForYou;
        d08 d08Var;
        k08 k08Var = this.b[i];
        if (this.h) {
            return;
        }
        if (k08Var.t) {
            k08Var.x |= z;
            return;
        }
        if (z || !k08Var.v) {
            if (i == 2) {
                if (TextUtils.isEmpty(this.U)) {
                    return;
                }
                if (!z && (this.V != null || !k08Var.u)) {
                    return;
                }
            }
            String str = this.U;
            k08Var.y = z;
            k08Var.z = z;
            if (z) {
                k08Var.f.clear();
                k08Var.H = false;
                if (i == 0 || i == 1) {
                    j2(i, true);
                }
            }
            if (z && (d08Var = k08Var.j) != null) {
                d08Var.setRefreshing(true);
            }
            k08Var.t = true;
            k08Var.B = false;
            k08Var.w = false;
            g2(k08Var);
            if (z) {
                P1(i);
            }
            boolean z2 = i == 0 && k08Var.A;
            if (i == 0 || i == 2) {
                TLMethod_feed_getForYou tLMethod_feed_getForYou2 = new TLMethod_feed_getForYou();
                tLMethod_feed_getForYou2.limit = 30;
                if (i == 2) {
                    tLMethod_feed_getForYou2.query = str;
                }
                tLMethod_feed_getForYou2.refresh = z2;
                k08Var.A = false;
                tLMethod_feed_getForYou = tLMethod_feed_getForYou2;
            } else {
                TLMethod_feed_getFeed tLMethod_feed_getFeed = new TLMethod_feed_getFeed();
                tLMethod_feed_getFeed.limit = 30;
                tLMethod_feed_getFeed.offset_position = z ? null : k08Var.I;
                tLMethod_feed_getForYou = tLMethod_feed_getFeed;
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_feed_getForYou, new nh1(this, k08Var, i, z2, str, z)), this.classGuid);
        }
    }

    public final void z0(int i) {
        this.G0[i] = -1;
        k08 k08Var = this.b[i];
        Iterator it = this.F0.entrySet().iterator();
        while (it.hasNext()) {
            n08 n08Var = (n08) ((Map.Entry) it.next()).getValue();
            if (n08Var.c == i) {
                ArrayList arrayList = k08Var.a;
                qh7 qh7Var = n08Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        i2 = -1;
                        break;
                    } else if (arrayList.get(i2) == qh7Var) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(n08Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void z1(k08 k08Var) {
        j08 j08Var;
        int i;
        int i2;
        if (this.h || (j08Var = k08Var.h) == null) {
            return;
        }
        int K0 = j08Var.i3.K0();
        int M0 = k08Var.h.i3.M0();
        if (K0 >= 0) {
            TLRPC.Message message = null;
            while (K0 <= M0) {
                yrc G = k08Var.h.j3.G(K0);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof qh7) {
                        TLRPC.Message message2 = ((qh7) obj).k;
                        if (message == null || (i = message2.date) > (i2 = message.date) || (i == i2 && message2.id > message.id)) {
                            message = message2;
                        }
                    }
                }
                K0++;
            }
            if (message != null) {
                TL_feed.FeedPosition feedPosition = new TL_feed.FeedPosition();
                feedPosition.date = message.date;
                feedPosition.peer = message.peer_id;
                feedPosition.id = message.id;
                if (d1(feedPosition, k08Var.J)) {
                    k08Var.J = feedPosition;
                    qs7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.b(new gn7(messagesStorage, k08Var.I, k08Var.J, (byte) 9));
                    byte b = 1;
                    j2(1, true);
                    yz7 yz7Var = k08Var.K;
                    if (yz7Var != null) {
                        cn.r(yz7Var);
                    }
                    yz7 yz7Var2 = new yz7(this, k08Var, b);
                    k08Var.K = yz7Var2;
                    cn.h3(yz7Var2, 500L);
                }
            }
        }
    }

    @Override // eod
    public final void z() {
    }
}
