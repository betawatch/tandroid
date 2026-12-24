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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class c18 extends e implements rw6, f38, opd {
    public static final vi4 J0 = new vi4(null, 0, null);
    public int A0;
    public boolean B0;
    public boolean C0;
    public int D0;
    public ws5 E0;
    public final HashMap F0;
    public final int[] G0;
    public tp3 H;
    public wb H0;
    public float I;
    public ko0 I0;
    public ValueAnimator J;
    public int K;
    public p89 L;
    public f81 M;
    public Boolean N;
    public s08 O;
    public c5b P;
    public boolean Q;
    public boolean R;
    public int S;
    public int T;
    public String U;
    public c08 V;
    public b5b W;
    public boolean X;
    public final z08 Y;
    public final HashMap Z;
    public hb5 a;
    public final HashMap a0;
    public final y08[] b;
    public final u08[] b0;
    public final ArrayList c;
    public final ti4[] c0;
    public final HashSet d;
    public final c08 d0;
    public final HashSet e;
    public final ej4 e0;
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
    public final j28 t0;
    public boolean u0;
    public boolean v0;
    public int w;
    public final HashSet w0;
    public gu1 x;
    public final e18[] x0;
    public q08 y;
    public vj9 y0;
    public vj9 z0;

    public c18() {
        super(null);
        byte b = 1;
        this.b = new y08[]{new y08(), new y08(), new y08()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.w = yxa.S0;
        this.U = "";
        boolean z = pq7.f1().getBoolean("news_expanded", false);
        this.X = z;
        float f = z ? 1.0f : 0.0f;
        this.Y = new z08(this, f, f);
        this.Z = new HashMap();
        this.a0 = new HashMap();
        this.b0 = new u08[3];
        this.c0 = new ti4[3];
        this.d0 = new c08(this, (byte) 12);
        this.e0 = new ej4(new hv3((byte) 27), new pg3(ui4.i(this.currentAccount), b));
        this.h0 = -1;
        this.o0 = new HashSet();
        this.p0 = new HashSet();
        this.q0 = 1;
        this.t0 = new j28(this.currentAccount, new d08(this, (byte) 5));
        this.w0 = new HashSet();
        this.x0 = new e18[2];
        this.A0 = -1;
        this.D0 = -1;
        this.F0 = new HashMap();
        this.G0 = new int[]{-1, -1, -1};
    }

    public static String I1(int i, fi7 fi7Var) {
        return i + "_" + fi7.E0(fi7Var.k) + "_" + fi7Var.i1();
    }

    public static String M1(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(fi7.E0(message));
        sb.append(":");
        if (message.grouped_id != 0) {
            valueOf = "g" + message.grouped_id;
        } else {
            valueOf = Integer.valueOf(message.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static String N1(y08 y08Var, int i) {
        ArrayList arrayList = y08Var.a;
        HashSet hashSet = y08Var.b;
        fi7 fi7Var = (fi7) arrayList.remove(i);
        ArrayList arrayList2 = (ArrayList) y08Var.c.remove(fi7Var);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                fi7 fi7Var2 = (fi7) obj;
                if (fi7Var2 != null && fi7Var2.k != null) {
                    hashSet.remove(fi7.E0(fi7Var2.k) + ":" + fi7Var2.k.id);
                }
            }
        } else {
            hashSet.remove(fi7.E0(fi7Var.k) + ":" + fi7Var.k.id);
        }
        String M1 = M1(fi7Var.k);
        y08Var.d.remove(M1);
        y08Var.e.remove(M1);
        return M1;
    }

    public static boolean W0(y08 y08Var) {
        ArrayList arrayList = y08Var.a;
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

    public static boolean X0(y08 y08Var) {
        ArrayList arrayList = y08Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof fi7) {
                return true;
            }
        }
        return false;
    }

    public static float Z0(View view, float f) {
        int height;
        if (view instanceof xh4) {
            xh4 xh4Var = (xh4) view;
            if (f < 0.0f) {
                f = xh4Var.getProgress();
            }
            height = cn.Y1(Math.max(0.0f, Math.min(1.0f, f)), xh4Var.k0, xh4Var.l0);
        } else {
            if (view instanceof gh4) {
                gh4 gh4Var = (gh4) view;
                if (f < 0.0f) {
                    f = gh4Var.getProgress();
                }
                return (1.0f - gh4Var.j0) * cn.Y1(Math.max(0.0f, Math.min(1.0f, f)), gh4Var.V.p, gh4Var.W.p);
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

    public static void f2(y08 y08Var) {
        ArrayList arrayList = y08Var.a;
        int i = 0;
        int i2 = 0;
        while (i < arrayList.size()) {
            if ((arrayList.get(i) instanceof fi7) && (i2 = i2 + 1) > 300) {
                N1(y08Var, i);
                i--;
            }
            i++;
        }
    }

    public static void o0(ki4 ki4Var, int i, HashSet hashSet) {
        ArrayList arrayList = ki4Var.i;
        String l = j28.l(i);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(l);
        String l2 = j28.l(i);
        ArrayList arrayList3 = new ArrayList();
        ArrayList o = hqc.o(l2);
        int size = o.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = o.get(i3);
            i3++;
            String i4 = j28.i(((zpc) obj).a);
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
            String H0 = voc.H0(str3);
            if (H0 == null) {
                H0 = str3;
            }
            arrayList.add(new ii4(H0, str3, null));
            if (str3.equals(l) || hashSet.contains(str3)) {
                ki4Var.j.add(str3);
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xo6.M0(2131747827, null).concat(" ￼"));
        pr2 pr2Var = new pr2(R.drawable.news_chevron_down, 2);
        pr2Var.c(cn.M(12.0f));
        spannableStringBuilder.setSpan(pr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        arrayList.add(new ii4(spannableStringBuilder, "more", null));
    }

    public static void q0(ViewGroup viewGroup, boolean z) {
        viewGroup.animate().cancel();
        if (z) {
            viewGroup.setVisibility(0);
        }
        viewGroup.animate().alpha(z ? 1.0f : 0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(m93.h).withEndAction(z ? null : new j57(viewGroup, (byte) 22)).start();
    }

    public static void w0(y08 y08Var, List list, vi4 vi4Var) {
        HashMap hashMap = y08Var.d;
        if (vi4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(M1(message))) {
                    hashMap.put(M1(message), vi4Var);
                }
            }
        }
    }

    public final u08 A0(int i) {
        int U;
        x08 x08Var = this.b[i].h;
        if (x08Var == null || x08Var.getChildCount() == 0 || !x08Var.canScrollVertically(-1)) {
            return null;
        }
        float height = (x08Var.getHeight() - x08Var.getPaddingBottom()) / 2.0f;
        for (int i2 = 0; i2 < x08Var.getChildCount(); i2++) {
            View childAt = x08Var.getChildAt(i2);
            if (childAt.getTop() <= height && childAt.getBottom() >= height && (U = RecyclerView.U(childAt)) != -1) {
                u08 u08Var = new u08();
                u08Var.e = U;
                u08Var.f = height;
                u08Var.g = ((childAt.getBottom() + childAt.getTop()) / 2.0f) - height;
                return u08Var;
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
            y08[] y08VarArr = this.b;
            y08 y08Var = y08VarArr[1];
            if (!y08Var.E) {
                y08Var.G = true;
                return;
            }
            y08Var.G = false;
            if (!X0(y08Var) || y08Var.t || y08Var.F) {
                return;
            }
            y08 y08Var2 = y08VarArr[1];
            y08Var2.F = true;
            TLMethod_feed_getFeed tLMethod_feed_getFeed = new TLMethod_feed_getFeed();
            tLMethod_feed_getFeed.limit = 30;
            tLMethod_feed_getFeed.offset_position = null;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_feed_getFeed, new al7(this, y08Var2, (byte) 3)), this.classGuid);
        }
    }

    public final void B0(int i, fi7 fi7Var) {
        String j;
        String str;
        TLRPC.Message message;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        j28 j28Var = this.t0;
        if (i != 0 || fi7Var == null || j28Var.k(fi7Var.k) != 2 || (j = j28Var.j(fi7Var.k)) == null || "?".equals(j)) {
            return;
        }
        hqc hqcVar = getMessagesController().o4;
        String l = j28.l(this.currentAccount);
        hqcVar.getClass();
        StringBuilder sb = new StringBuilder("opened ");
        if (fi7Var == null) {
            str = null;
        } else {
            str = fi7.E0(fi7Var.k) + "_" + fi7Var.i1();
        }
        yz6.v(sb, str, " ", j, ">");
        sb.append(l);
        sb.append(" text=");
        sb.append((fi7Var == null || fi7Var.k.translatedText == null) ? false : true);
        sb.append(" tlang=");
        sb.append(fi7Var != null ? fi7Var.k.translatedToLanguage : null);
        sb.append(" edit=");
        sb.append(fi7Var == null ? 0 : fi7Var.k.edit_date);
        Log.d("NEWSTR", sb.toString());
        if (fi7Var == null || fi7Var.k == null || TextUtils.isEmpty(j) || TextUtils.isEmpty(l) || j.equals(l) || (tL_textWithEntities = (message = fi7Var.k).translatedText) == null || TextUtils.isEmpty(tL_textWithEntities.text) || !l.equals(message.translatedToLanguage)) {
            return;
        }
        long E0 = fi7.E0(fi7Var.k);
        aqc aqcVar = new aqc();
        aqcVar.a = message.edit_date;
        aqcVar.b = j;
        aqcVar.c = l;
        aqcVar.d = message.translatedText;
        synchronized (hqcVar.w) {
            hqcVar.w.put(E0 + "_" + message.id, aqcVar);
        }
        Log.d("NEWSTR", "premium=" + hqcVar.getUserConfig().p() + " chatTr=" + hqcVar.r() + " avail=" + hqcVar.v(E0) + " hasSetting=" + hqcVar.a.indexOfKey(E0) + " hidden=" + hqcVar.z(E0) + " restricted=" + hqcVar.w(j) + " chatTo=" + hqcVar.m(E0));
        if (!hqcVar.getUserConfig().p() || !hqcVar.r() || !hqcVar.v(E0) || hqcVar.a.indexOfKey(E0) >= 0 || hqcVar.z(E0) || hqcVar.w(j)) {
            return;
        }
        synchronized (hqcVar) {
            hqcVar.b.add(Long.valueOf(E0));
            hqcVar.e.put(Long.valueOf(E0), j);
            if (!l.equals(hqcVar.m(E0))) {
                hqcVar.d.put(Long.valueOf(E0), l);
            }
            hqcVar.a.put(E0, Boolean.TRUE);
        }
        hqcVar.I();
        ArrayList arrayList = (ArrayList) hqcVar.n.X.f(E0);
        if (arrayList != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                fi7 fi7Var2 = (fi7) obj;
                if (fi7Var2 != null && hqcVar.a(fi7Var2.k) && fi7Var2.u6(false)) {
                    j38.f(hqcVar.currentAccount).k(2, 0);
                }
            }
        }
        j38.f(hqcVar.currentAccount).k(j38.R1, Long.valueOf(E0), Boolean.TRUE);
    }

    public final void B1() {
        int i = 0;
        y08 y08Var = this.b[0];
        while (true) {
            x08 x08Var = y08Var.h;
            if (x08Var == null || i >= x08Var.getChildCount()) {
                return;
            }
            View childAt = y08Var.h.getChildAt(i);
            if (childAt instanceof xh4) {
                xh4 xh4Var = (xh4) childAt;
                if (xh4Var.getMessage() != null) {
                    y08Var.g.add(M1(xh4Var.getMessage().k));
                }
            }
            i++;
        }
    }

    public final void C0() {
        int i = this.w;
        int i2 = yxa.S0;
        if (i != i2) {
            this.w = i2;
            for (y08 y08Var : this.b) {
                x08 x08Var = y08Var.h;
                if (x08Var != null) {
                    x08Var.getRecycledViewPool().a();
                    for (int i3 = 0; i3 < y08Var.h.getChildCount(); i3++) {
                        View childAt = y08Var.h.getChildAt(i3);
                        if (childAt instanceof xh4) {
                            xh4 xh4Var = (xh4) childAt;
                            if (xh4Var.J0 != yxa.S0) {
                                fi7 fi7Var = xh4Var.U;
                                if (fi7Var != null) {
                                    xh4Var.x(fi7Var, xh4Var.V);
                                } else {
                                    xh4Var.a();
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
        z08 z08Var = this.Y;
        if (z08Var.b()) {
            return;
        }
        Iterator it = this.Z.values().iterator();
        boolean z = false;
        while (it.hasNext()) {
            z08 z08Var2 = (z08) it.next();
            if (z08Var2.b()) {
                z = true;
            } else if (z08Var2.b == z08Var.b) {
                it.remove();
            }
        }
        Iterator it2 = this.a0.values().iterator();
        while (it2.hasNext()) {
            z |= ((z08) it2.next()).b();
        }
        if (z) {
            return;
        }
        Arrays.fill(this.b0, (Object) null);
        y08[] y08VarArr = this.b;
        for (y08 y08Var : y08VarArr) {
            x08 x08Var = y08Var.h;
            if (j19.B(x08Var)) {
                int i = x08.G3;
                x08Var.T1();
            }
        }
        for (int i2 = 0; i2 < y08VarArr.length; i2++) {
            J1(i2);
            H1(i2);
        }
    }

    public final void D0(int i) {
        y08 y08Var = this.b[i];
        y08Var.a.clear();
        y08Var.b.clear();
        y08Var.c.clear();
        y08Var.d.clear();
        y08Var.e.clear();
        y08Var.g.clear();
        y08Var.q = null;
        y08Var.s = Utilities.b.nextInt(3);
        y08Var.I = null;
        y08Var.v = false;
        y08Var.L.clear();
        e18 n0 = n0(i);
        if (n0 != null) {
            n0.d.clear();
        }
    }

    public final void D1() {
        int i = 0;
        while (true) {
            y08[] y08VarArr = this.b;
            if (i >= y08VarArr.length) {
                return;
            }
            x08 x08Var = y08VarArr[i].h;
            if (x08Var != null) {
                for (int i2 = 0; i2 < x08Var.getChildCount(); i2++) {
                    View childAt = x08Var.getChildAt(i2);
                    if (childAt instanceof xh4) {
                        ((xh4) childAt).B();
                    } else if (childAt instanceof gh4) {
                        ((gh4) childAt).p();
                    }
                }
                t0(i);
            }
            i++;
        }
    }

    public final void E0() {
        tp3 tp3Var = this.H;
        if (tp3Var == null || !this.Q) {
            return;
        }
        tp3Var.post(new j57(tp3Var, (byte) 24));
        this.H.r.getText().clear();
        cn.x1(this.H.r);
        this.H.r.clearFocus();
        this.H.setCloseButtonVisible(false);
        Y1(false);
    }

    public final void E1(int i) {
        if (i == 0 || i == 1) {
            y08 y08Var = this.b[i];
            if (!y08Var.H) {
                y08Var.f.clear();
                j2(i, true);
                S1(i);
            } else {
                y08Var.A = i == 0;
                y08Var.C = true;
                y08Var.H = false;
                j2(i, true);
                y1(i, true);
            }
        }
    }

    @Override // rw6
    public final lb5 F() {
        return getBaseSimpleGlass().f();
    }

    public final void F0(String str) {
        if (cn.g(str)) {
            d61.b0(this).i(xo6.M0(2131743640, null)).j();
        }
    }

    public final void F1(d18 d18Var) {
        e18 e18Var;
        if (TextUtils.isEmpty(d18Var.f) || getParentActivity() == null) {
            return;
        }
        e18[] e18VarArr = this.x0;
        int length = e18VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                e18Var = null;
                break;
            }
            e18Var = e18VarArr[i];
            if (e18Var != null && (e18Var.d.contains(d18Var) || e18Var.c.contains(d18Var))) {
                break;
            } else {
                i++;
            }
        }
        if (e18Var != null) {
            TLMethod_messages_clickSponsoredMessage tLMethod_messages_clickSponsoredMessage = new TLMethod_messages_clickSponsoredMessage();
            tLMethod_messages_clickSponsoredMessage.random_id = d18Var.b.random_id;
            tLMethod_messages_clickSponsoredMessage.media = false;
            ConnectionsManager.getInstance(e18Var.a).sendRequest(tLMethod_messages_clickSponsoredMessage, null);
        }
        m31.t(getParentActivity(), Uri.parse(d18Var.f), true, false, false, null, null, false, getMessagesController().r4.P2.f, false, false);
    }

    public final FrameLayout G0(Context context, int i) {
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(cn.M(24.0f), cn.M(24.0f), cn.M(24.0f), cn.M(24.0f));
        frameLayout.addView(linearLayout, mgf.e(-1, -2, 17));
        yg0 yg0Var = new yg0(context);
        linearLayout.addView(yg0Var, mgf.r(j38.N1, j38.N1, 1));
        x57.e0(this.currentAccount).g2(yg0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        textView.setText(xo6.M0(i == 1 ? 2131747875 : i == 2 ? 2131747876 : 2131747877, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(cn.o());
        n9c.X(textView, l8c.A6, getResourceProvider());
        textView.setGravity(17);
        TextView l = dg9.l(linearLayout, textView, mgf.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        l.setText(xo6.M0(i == 1 ? 2131747878 : i == 2 ? 2131747879 : 2131747880, null));
        l.setTextSize(14.0f);
        n9c.X(l, l8c.s6, getResourceProvider());
        l.setGravity(17);
        linearLayout.addView(l, mgf.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final void G1() {
        y08 y08Var = this.b[0];
        if (y08Var.E && !y08Var.y && X0(y08Var)) {
            long max = Math.max(0L, System.currentTimeMillis() - this.i0);
            if (max >= 600000) {
                if (max < 3600000) {
                    y08Var.H = true;
                    j2(0, true);
                    return;
                }
                D0(0);
                y08Var.u = false;
                y08Var.w = false;
                y08Var.H = false;
                y08Var.A = true;
                y08Var.B = y08Var.t;
                this.b0[0] = null;
                x08 x08Var = y08Var.h;
                if (x08Var != null) {
                    x08Var.I0();
                    y08Var.h.j3.O(false);
                    y08Var.h.B0(0);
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

    public final il2 H0(Context context) {
        yj9 yj9Var = new yj9(context);
        yj9Var.f(R.raw.utyan_empty, j38.N1, j38.N1, null);
        yj9Var.d();
        TextView textView = new TextView(context);
        textView.setText(xo6.M0(2131745359, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(cn.o());
        n9c.X(textView, l8c.A6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(xo6.M0(2131745366, null));
        textView2.setTextSize(14.0f);
        n9c.X(textView2, l8c.s6, getResourceProvider());
        textView2.setGravity(17);
        il2 il2Var = new il2(context, textView, textView2, yj9Var);
        il2Var.setOrientation(1);
        il2Var.setGravity(17);
        il2Var.setPadding(cn.M(24.0f), cn.M(12.0f), cn.M(24.0f), cn.M(12.0f));
        il2Var.addView(yj9Var, mgf.t(j38.N1, j38.N1, 1, 0, 0, 0, 16));
        il2Var.addView(textView, mgf.o(-1, -2));
        il2Var.addView(textView2, mgf.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return il2Var;
    }

    public final void H1(int i) {
        x08 x08Var;
        int height;
        int i2;
        int i3;
        e18 e18Var;
        View view;
        Integer num;
        e18 n0 = n0(i);
        y08 y08Var = this.b[i];
        if (n0 != null) {
            ArrayList arrayList = n0.d;
            ArrayList arrayList2 = n0.c;
            if (this.h) {
                return;
            }
            x08 x08Var2 = y08Var.h;
            HashMap hashMap = y08Var.L;
            if (x08Var2 == null || !y08Var.u) {
                return;
            }
            if ((y08Var.t && y08Var.y) || y08Var.w || c1() || (height = (x08Var = y08Var.h).getHeight()) <= 0) {
                return;
            }
            HashMap hashMap2 = new HashMap();
            for (int i4 = 0; i4 < x08Var.getChildCount(); i4++) {
                View childAt = x08Var.getChildAt(i4);
                if (childAt instanceof xh4) {
                    xh4 xh4Var = (xh4) childAt;
                    if (xh4Var.getMessage() != null) {
                        String M1 = M1(xh4Var.getMessage().k);
                        hashMap2.put(M1, childAt);
                        hashMap.put(M1, Integer.valueOf(childAt.getHeight()));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = y08Var.a;
            int size = arrayList4.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList4.get(i5);
                i5++;
                if (obj instanceof fi7) {
                    arrayList3.add(M1(((fi7) obj).k));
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
                d18 d18Var = arrayList.isEmpty() ? null : (d18) y50.g(i6, arrayList);
                int indexOf = d18Var == null ? -1 : arrayList3.indexOf(d18Var.i);
                if (d18Var == null) {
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
                int size4 = (d18Var == null || !y08Var.v) ? arrayList3.size() : arrayList3.size() - 1;
                int i10 = indexOf + 1;
                float f2 = 0.0f;
                while (true) {
                    e18Var = n0;
                    if (i10 >= size4) {
                        break;
                    }
                    View view2 = (View) hashMap2.get(arrayList3.get(i10));
                    int i11 = (view2 != null || i10 <= i7) ? 0 : i2;
                    if (i11 != 0 && d18Var != null) {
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
                    if (i10 >= i9 && (d18Var == null || f2 >= (height << 1))) {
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
                    n0 = e18Var;
                }
                i10 = -1;
                if (i10 < 0 && d18Var == null && y08Var.v) {
                    i10 = Math.min(i9, arrayList3.size() - 1);
                }
                if (i10 < 0) {
                    break;
                }
                d18 d18Var2 = (d18) arrayList2.remove(0);
                d18Var2.i = (String) arrayList3.get(i10);
                arrayList.add(d18Var2);
                i6 = i2;
                i8 = i6;
                n0 = e18Var;
            }
            i2 = i6;
            if (i8 != 0) {
                g2(y08Var);
            }
            d18 d18Var3 = arrayList.isEmpty() ? null : (d18) y50.g(i2, arrayList);
            if (arrayList2.isEmpty()) {
                if (d18Var3 == null || (arrayList3.indexOf(d18Var3.i) <= i7 && !y08Var.v)) {
                    P1(i);
                }
            }
        }
    }

    public final x08 I0(Context context, int i) {
        y08 y08Var = this.b[i];
        x08 x08Var = new x08(this, context, i, new e((Object) this, i, (Object) y08Var, (Object) context, (byte) 7), new xg((Object) this, i, (Object) y08Var, (byte) 10), new ri((Object) this, i, (byte) 17));
        x08Var.setClipToPadding(false);
        x08Var.setPadding(0, R0(), 0, S0(i));
        x08Var.l(new t08(this, i, x08Var, y08Var));
        this.glassEngine.b(x08Var);
        return x08Var;
    }

    public final void J0(Context context, int i) {
        y08 y08Var = this.b[i];
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        a18 a18Var = new a18(context);
        ko0 ko0Var = this.I0;
        ko0 ko0Var2 = ko0Var;
        if (ko0Var == null) {
            hb5 hb5Var = new hb5();
            this.a = hb5Var;
            hb5Var.a(getThemedColor(l8c.X5));
            ko0 ko0Var3 = new ko0(hb5Var, hb5Var, hb5Var);
            this.I0 = ko0Var3;
            ko0Var2 = ko0Var3;
        }
        io0 c = ko0Var2.c(a18Var, new bo0(l8c.X5, this.resourceProvider), false);
        c.r(cn.M(8.0f));
        c.s(cn.M(22.0f));
        a18Var.setBackground(c);
        a18Var.setPadding(cn.M(11.0f), cn.M(11.0f), cn.M(11.0f), cn.M(11.0f));
        anf.b(a18Var, 0.02f, 1.2f);
        int i2 = l8c.Bi;
        int themedColor = getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(cn.M(14.0f), 0, cn.M(16.0f), 0);
        linearLayout.setDuplicateParentStateEnabled(true);
        int M = cn.M(19.0f);
        int themedColor2 = getThemedColor(l8c.xi);
        int q1 = l8c.q1(0.18f, getThemedColor(i2));
        linearLayout.setBackground(l8c.h0(M, M, M, M, themedColor2, q1, q1));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.news_arrow_up);
        imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
        linearLayout.addView(imageView, mgf.r(16, 16, 16));
        TextView textView = new TextView(context);
        textView.setTextSize(14.0f);
        textView.setTypeface(cn.o());
        textView.setSingleLine(true);
        textView.setTextColor(themedColor);
        textView.setText(xo6.M0(2131747862, null));
        linearLayout.addView(textView, mgf.t(-2, -2, 16, 5, 0, 0, 0));
        a18Var.addView(linearLayout, mgf.e(-2, -1, 17));
        a18Var.setOnClickListener(new v0(this, i, (byte) 14));
        a18Var.setVisibility(4);
        a18Var.setAlpha(0.0f);
        frameLayout.addView(a18Var, mgf.e(-2, -1, 17));
        y08Var.k = frameLayout;
        y08Var.l = a18Var;
        y08Var.m = linearLayout;
        y08Var.n = imageView;
        y08Var.o = textView;
        y08Var.p = Boolean.FALSE;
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
        suc sucVar;
        int M0;
        boolean z;
        int i2;
        ArrayList<fi7> arrayList;
        TLRPC.PhotoSize y;
        vh4 vh4Var;
        if (this.h || i < 0) {
            return;
        }
        y08[] y08VarArr = this.b;
        if (i < y08VarArr.length) {
            y08 y08Var = y08VarArr[i];
            x08 x08Var = y08Var.h;
            ArrayList arrayList2 = y08Var.a;
            if (x08Var == null || (sucVar = x08Var.j3) == null || arrayList2.isEmpty() || (M0 = x08Var.i3.M0()) < 0) {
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
                    htc G = sucVar.G(M0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof fi7) {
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
                ok4 fileLoader = getFileLoader();
                int i4 = 0;
                while (i2 < arrayList2.size() && i4 < 6) {
                    Object obj2 = arrayList2.get(i2);
                    if (obj2 instanceof fi7) {
                        i4++;
                        fi7 fi7Var = (fi7) obj2;
                        ArrayList arrayList3 = (ArrayList) y08Var.c.get(fi7Var);
                        z08 z08Var = (z08) this.Z.get(I1(i, fi7Var));
                        if (z08Var == null) {
                            z08Var = this.Y;
                        }
                        boolean z2 = z08Var.a > 0.0f ? true : z;
                        if (arrayList3 != null) {
                            boolean isEmpty = arrayList3.isEmpty();
                            arrayList = arrayList3;
                        }
                        arrayList = Collections.singletonList(fi7Var);
                        ?? r9 = z;
                        for (fi7 fi7Var2 : arrayList) {
                            if (r9 < 3) {
                                int i5 = xh4.V0;
                                int b1 = z2 ? cn.b1(z) : cn.M(72.0f);
                                boolean z3 = !z2;
                                TLRPC.Photo s = xh4.s(fi7Var2);
                                y08 y08Var2 = y08Var;
                                if (s != null) {
                                    TLRPC.PhotoSize y2 = ok4.y(s.sizes, b1, z3, null, true);
                                    if (y2 != null && y2.location != null) {
                                        vh4Var = new vh4(xz5.i(y2, s), y2);
                                    }
                                    vh4Var = null;
                                } else {
                                    TLRPC.Document I0 = fi7Var2.I0();
                                    if (I0 != null && (y = ok4.y(I0.thumbs, b1, z3, null, true)) != null && y.location != null) {
                                        vh4Var = new vh4(xz5.c(y, I0), y);
                                    }
                                    vh4Var = null;
                                }
                                if (vh4Var == null) {
                                    y08Var = y08Var2;
                                } else {
                                    TLRPC.PhotoSize photoSize = vh4Var.b;
                                    int i6 = (r9 == true ? 1 : 0) + 1;
                                    String t = ok4.t(null, photoSize);
                                    if (!TextUtils.isEmpty(t)) {
                                        HashMap hashMap = this.F0;
                                        if (!hashMap.containsKey(t)) {
                                            fileLoader.getClass();
                                            if (!ok4.M(photoSize, "jpg", true, true).exists()) {
                                                hashMap.put(t, new b18(fi7Var, photoSize, i));
                                                fileLoader.Y(vh4Var.a, fi7Var2, "jpg", 0, 1);
                                            }
                                        }
                                    }
                                    y08Var = y08Var2;
                                    r9 = i6;
                                }
                                z = false;
                                r9 = r9;
                            }
                        }
                    }
                    i2++;
                    y08Var = y08Var;
                    z = false;
                }
            }
        }
    }

    @Override // rw6
    public final void K() {
        C0();
        gu1 gu1Var = this.x;
        if (gu1Var != null) {
            A1(gu1Var.getCurrentPosition());
        }
    }

    public final void K0(String str) {
        HashSet g = u18.g(this.currentAccount);
        if (g == null) {
            g = new HashSet();
        }
        if (g.add(str)) {
            u18.o(this.currentAccount, g);
            u18.k(this.currentAccount, null);
        }
        u0();
        boolean[] zArr = new boolean[1];
        d61.b0(this).K(R.raw.msg_translate, voc.A0(cn.W2(xo6.a0(null, null, zArr[0] ? 2131754349 : 2131754348, voc.G0(str, zArr, null)))), xo6.M0(2131745048, null), new c08(this, (byte) 13)).j();
    }

    public final void K1(yx1 yx1Var, int i, fi7 fi7Var) {
        xi4 M0 = M0(i, fi7Var, "open_post", null);
        vi4 vi4Var = M0.f;
        if (vi4Var != null) {
            yx1Var.Qb = new q11(vi4Var, new int[]{M0.d}, fi7Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        yx1Var.Rb = M0;
    }

    public final String L0(int i, fi7 fi7Var) {
        String j;
        if (i == 0 && fi7Var != null && j28.f(this.currentAccount)) {
            TLRPC.Message message = fi7Var.k;
            j28 j28Var = this.t0;
            if (j28Var.k(message) != 0 && (j = j28Var.j(fi7Var.k)) != null && !"?".equals(j) && voc.G0(j, null, null) != null) {
                return j;
            }
        }
        return null;
    }

    public final c8 L1(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, boolean z2, int i, String str, Runnable runnable) {
        c8 c8Var = new c8(0, this.resourceProvider, getParentActivity(), z, z2);
        c8Var.k(str, i, null);
        c8Var.setMinimumWidth(j38.p2);
        c8Var.setOnClickListener(new r46(this, runnable, (byte) 15));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        return c8Var;
    }

    public final xi4 M0(int i, fi7 fi7Var, String str, String str2) {
        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-fi7.E0(fi7Var.k)));
        long E0 = fi7.E0(fi7Var.k);
        long j = (N0 == null || N0.min) ? 0L : N0.access_hash;
        y08[] y08VarArr = this.b;
        Integer num = (Integer) y08VarArr[i].e.get(M1(fi7Var.k));
        return new xi4(E0, j, num != null ? num.intValue() : fi7Var.i1(), str, str2, i == 2 ? "search" : i == 1 ? "added" : "feed", (vi4) y08VarArr[i].d.get(M1(fi7Var.k)), ui4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final LinearLayout N0(int i, Runnable runnable, Runnable runnable2) {
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(cn.M(220.0f));
        linearLayout.setMinimumHeight(cn.M(64.0f));
        int themedColor = getThemedColor(l8c.z8);
        int themedColor2 = getThemedColor(l8c.y8);
        int themedColor3 = getThemedColor(l8c.C5);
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
            linearLayout2.addView(imageView, mgf.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            textView.setText(xo6.M0(z ? 2131747867 : 2131747860, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, mgf.t(-2, -2, 1, 0, 3, 0, 0));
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
            linearLayout2.setOnClickListener(new f13(z, runnable, runnable2, b));
            linearLayout.addView(linearLayout2, mgf.l(1.0f, 0, -1));
            i2++;
        }
    }

    public final void O0() {
        if (pq7.v1(this.currentAccount).d4.getBoolean("news_pinch_done", false)) {
            return;
        }
        pq7.v1(this.currentAccount).d4.edit().putBoolean("news_pinch_done", true).apply();
        this.B0 = true;
        this.C0 = this.Y.b > 0.5f;
        y08[] y08VarArr = this.b;
        g2(y08VarArr[0]);
        g2(y08VarArr[1]);
    }

    public final void O1(xi4 xi4Var) {
        this.e0.b();
        String i = ui4.i(this.currentAccount);
        if (i != null) {
            ui4.e.postRunnable(new oi4(i, xi4Var, (byte) 0));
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
            gu1 gu1Var = this.x;
            int currentPosition = gu1Var != null ? gu1Var.getCurrentPosition() : 0;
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
        e18 n0 = n0(i);
        if (n0 == null || this.h) {
            return;
        }
        int i2 = this.classGuid;
        b08 b08Var = new b08(this, i, (byte) 1);
        if (n0.g || n0.h || !n0.c.isEmpty()) {
            return;
        }
        n0.g = true;
        TLMethod_feed_getSponsoredMessages tLMethod_feed_getSponsoredMessages = new TLMethod_feed_getSponsoredMessages();
        tLMethod_feed_getSponsoredMessages.for_you = n0.b;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(n0.a);
        int sendRequestTyped = connectionsManager.sendRequestTyped(tLMethod_feed_getSponsoredMessages, new oc((byte) 0), new nn7(n0, b08Var, (byte) 4));
        if (i2 != 0) {
            connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
        }
    }

    public final void Q0(int i, fi7 fi7Var, ArrayList arrayList) {
        String sb;
        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-fi7.E0(fi7Var.k)));
        if (TextUtils.isEmpty(hh2.K(N0, false))) {
            sb = null;
        } else {
            String K = hh2.K(getMessagesController().N0(Long.valueOf(-fi7.E0(fi7Var.k))), false);
            String k = y50.k(new StringBuilder("https://"), getMessagesController().S2, "/");
            if (TextUtils.isEmpty(K)) {
                StringBuilder l = y50.l(k, "c/");
                l.append(-fi7.E0(fi7Var.k));
                l.append("/");
                l.append(fi7Var.i1());
                sb = l.toString();
            } else {
                StringBuilder p = j19.p(k, K, "/");
                p.append(fi7Var.i1());
                sb = p.toString();
            }
        }
        jxa jxaVar = new jxa(getParentActivity(), arrayList, null, hh2.V(N0), sb, false, this.resourceProvider);
        jxaVar.m2 = new lr((Object) this, i, (Object) fi7Var, (byte) 11);
        showDialog(jxaVar);
    }

    public final void Q1(int i) {
        TLRPC.Message message;
        if (i == 0 || i == 1) {
            y08 y08Var = this.b[i];
            et7 messagesStorage = getMessagesStorage();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = y08Var.a;
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                if (obj instanceof fi7) {
                    i2++;
                    if (i2 > 300) {
                        break;
                    }
                    fi7 fi7Var = (fi7) obj;
                    ArrayList arrayList3 = (ArrayList) y08Var.c.get(fi7Var);
                    if (arrayList3 == null || arrayList3.isEmpty()) {
                        TLRPC.Message message2 = fi7Var.k;
                        if (message2 != null) {
                            arrayList.add(message2);
                        }
                    } else {
                        int size2 = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size2) {
                            Object obj2 = arrayList3.get(i4);
                            i4++;
                            fi7 fi7Var2 = (fi7) obj2;
                            if (fi7Var2 != null && (message = fi7Var2.k) != null) {
                                arrayList.add(message);
                            }
                        }
                    }
                }
            }
            TL_feed.FeedPosition feedPosition = y08Var.I;
            TL_feed.FeedPosition feedPosition2 = y08Var.J;
            messagesStorage.getClass();
            messagesStorage.a.b(new fl7((Object) messagesStorage, i, (Object) new ArrayList(arrayList), (Object) feedPosition, (Object) feedPosition2, (byte) 23));
        }
    }

    public final int R0() {
        v4b v4bVar = this.simpleActionBar;
        if (v4bVar == null) {
            return a.getCurrentActionBarHeight();
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + (v4bVar.getOccupyStatusBar() ? cn.m : 0);
    }

    public final void R1() {
        int U;
        if (this.i0 == 0) {
            return;
        }
        int i = 0;
        x08 x08Var = this.b[0].h;
        String str = null;
        if (x08Var != null && x08Var.canScrollVertically(-1)) {
            int i2 = Integer.MAX_VALUE;
            String str2 = null;
            int i3 = 0;
            while (i < x08Var.getChildCount()) {
                View childAt = x08Var.getChildAt(i);
                if (childAt instanceof xh4) {
                    xh4 xh4Var = (xh4) childAt;
                    if (xh4Var.getMessage() != null && (U = RecyclerView.U(childAt)) >= 0 && U < i2 && childAt.getBottom() > x08Var.getPaddingTop()) {
                        str2 = M1(xh4Var.getMessage().k);
                        i3 = childAt.getTop() - x08Var.getPaddingTop();
                        i2 = U;
                    }
                }
                i++;
            }
            i = i3;
            str = str2;
        }
        pq7.v1(this.currentAccount).d4.edit().putLong("news_for_you_viewed", this.i0).putString("news_for_you_post", str).putInt("news_for_you_offset", i).apply();
    }

    public final int S0(int i) {
        int M = cn.M((P0() != 0 ? 60 : 0) + 72) + this.K;
        return i == 2 ? Math.max(M, this.S) : M;
    }

    public final void S1(int i) {
        y08 y08Var;
        x08 x08Var;
        if (i >= 0) {
            y08[] y08VarArr = this.b;
            if (i >= y08VarArr.length || (x08Var = (y08Var = y08VarArr[i]).h) == null) {
                return;
            }
            if (x08Var.i3.K0() < 2) {
                y08Var.h.E0(0);
                return;
            }
            this.b0[i] = null;
            r97 r97Var = y08Var.i;
            if (r97Var == null) {
                x08 x08Var2 = y08Var.h;
                r97Var = new r97(x08Var2, x08Var2.i3);
                y08Var.i = r97Var;
                r97Var.h = new zz7(this);
                r97Var.i = new e34(this, (byte) 1);
            }
            r97Var.e(1);
            y08Var.i.d(0, 0, false, false);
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
        y08[] y08VarArr = this.b;
        y08 y08Var = y08VarArr[2];
        c08 c08Var = this.V;
        if (c08Var != null) {
            cn.r(c08Var);
        }
        this.V = null;
        y08Var.a.clear();
        y08Var.b.clear();
        y08Var.c.clear();
        y08Var.d.clear();
        z0(2);
        y08Var.e.clear();
        y08Var.q = null;
        y08Var.u = false;
        y08Var.w = false;
        y08Var.v = false;
        y08Var.x = false;
        g2(y08Var);
        byte b = 1;
        boolean z = this.Q && !TextUtils.isEmpty(this.U);
        if (this.R != z) {
            this.R = z;
            x08 x08Var = y08VarArr[2].h;
            q0(this.x, !z);
            q0(x08Var, z);
            if (z) {
                x08Var.B0(0);
            }
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
            duration.addUpdateListener(new f08(this, (byte) 1));
            duration.start();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        c08 c08Var2 = new c08(this, b);
        this.V = c08Var2;
        cn.h3(c08Var2, 500L);
    }

    public final int U0() {
        v4b v4bVar = this.simpleActionBar;
        return ((a.getCurrentActionBarHeight() - cn.M(48.0f)) / 2) + ((v4bVar == null || !v4bVar.getOccupyStatusBar()) ? 0 : cn.m);
    }

    public final float U1(int i) {
        x08 x08Var;
        View m;
        int M = cn.M(48.0f);
        if (i < 0 || i >= 2 || (x08Var = this.b[i].h) == null || x08Var.getChildCount() == 0) {
            return 0.0f;
        }
        return (x08Var.i3.K0() > 0 || (m = x08Var.i3.m(0)) == null || (x08Var.Z1 && m.getTranslationY() == 0.0f)) ? M : Math.max(0.0f, Math.min(M, x08Var.getPaddingTop() - m.getY()));
    }

    @Override // opd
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

    public final void V1(int i, fi7 fi7Var, boolean z) {
        if (z) {
            O1(M0(i, fi7Var, "feed.likePost", null));
            ax2.v(null, 2131747866, d61.b0(this), R.raw.news_thumb_up, 36);
            return;
        }
        ar7 ar7Var = new ar7(new WeakReference(this), new int[]{2}, (byte) 23);
        this.e0.b();
        int i2 = this.currentAccount;
        xi4 M0 = M0(i, fi7Var, "feed.dislikePost", null);
        String i3 = ui4.i(i2);
        if (i3 != null) {
            ui4.e.postRunnable(new x33(M0, ar7Var, i3));
        }
        u18.m(this.currentAccount, -fi7.E0(fi7Var.k), new je5((Object) this, (Object) ar7Var, (byte) 16), true);
        y08 y08Var = this.b[i];
        if (y08Var.a.remove(fi7Var)) {
            y08Var.c.remove(fi7Var);
            g2(y08Var);
        }
        ax2.v(null, 2131747859, d61.b0(this), R.raw.news_thumb_down, 36);
    }

    public final void W1(boolean z, boolean z2) {
        y08[] y08VarArr;
        if (this.X != z) {
            this.X = z;
            Arrays.fill(this.G0, -1);
            i2(true);
            pq7.f1().edit().putBoolean("news_expanded", z).apply();
            V0();
            int i = 0;
            while (true) {
                y08VarArr = this.b;
                if (i >= y08VarArr.length) {
                    break;
                }
                u08[] u08VarArr = this.b0;
                if (z2) {
                    u08 u08Var = u08VarArr[i];
                    if (u08Var != null) {
                        u08Var.d = false;
                    }
                } else {
                    u08VarArr[i] = A0(i);
                }
                i++;
            }
            float f = z ? 1.0f : 0.0f;
            Iterator it = this.Z.values().iterator();
            while (it.hasNext()) {
                ((z08) it.next()).a(f);
            }
            this.Y.a(f);
            if (pq7.v1(this.currentAccount).d4.getBoolean("news_pinch_done", false) || this.B0) {
                return;
            }
            for (int i2 = 0; i2 < 2; i2++) {
                g2(y08VarArr[i2]);
            }
        }
    }

    @Override // opd
    public final View X() {
        return this.fragmentView;
    }

    public final void X1(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof sw6) {
                    ((sw6) eVar).I.a(z, true);
                }
            }
        }
    }

    public final no0 Y0(boolean z) {
        no0 no0Var = new no0(this.resourceProvider);
        no0Var.e = new ft7((byte) 5);
        no0Var.f(285212672, 117440511);
        no0Var.e(TLObject.FLAG_29, 301989887);
        no0Var.d(TLObject.FLAG_29, 83886079);
        float O = cn.O(z ? 1.75f : 2.667f);
        float O2 = cn.O(z ? 0.6f : 0.85f);
        no0Var.n = O;
        no0Var.r = O2;
        float O3 = cn.O(0.4f);
        float O4 = cn.O(0.4f);
        no0Var.f = O3;
        no0Var.h = O4;
        return no0Var;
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
        ofFloat.addUpdateListener(new f08(this, (byte) 0));
        this.J.setDuration(350L);
        this.J.setInterpolator(m93.h);
        this.J.start();
        j2(0, true);
        j2(1, true);
        h2(true);
    }

    public final void Z1(gh4 gh4Var) {
        final d18 ad = gh4Var.getAd();
        if (ad != null) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final g76 L = g76.L(this, gh4Var);
                g76 M = L.M();
                c8 c8Var = null;
                final byte b = 0;
                M.b(R.drawable.msg_arrow_back, xo6.M0(2131753710, null), new yq1(L, b), false);
                M.k();
                byte b2 = 5;
                if (!TextUtils.isEmpty(str)) {
                    String str2 = "";
                    if (str != null) {
                        try {
                            Uri parse = Uri.parse(str);
                            if (parse.getHost() != null) {
                                str = m31.x(parse, null, null, m31.a(parse.getHost()), null);
                            }
                        } catch (Exception unused) {
                        }
                        str2 = str.replaceFirst("(?i)^https?://", "");
                    }
                    M.b(R.drawable.msg_link2, str2, new Runnable(this) { // from class: k08
                        public final /* synthetic */ c18 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            d18 d18Var = ad;
                            g76 g76Var = L;
                            c18 c18Var = this.b;
                            switch (b3) {
                                case 0:
                                    g76Var.v();
                                    c18Var.F1(d18Var);
                                    break;
                                default:
                                    c18Var.s1(g76Var, d18Var);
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
                    M.b(R.drawable.msg_channel, str3, new l08(this, ad, b), false);
                }
                String str4 = ad.h;
                final byte b3 = 1;
                if (str4 != null) {
                    M.b(R.drawable.msg_info, str4, new l08(this, ad, b3), false);
                }
                L.b(R.drawable.msg_channel, xo6.M0(2131744698, null), new u30(L, M, (byte) 6), false);
                L.k();
                L.b(R.drawable.msg_copy, xo6.M0(2131751690, null), new l08(this, ad, (byte) 2), false);
                L.b(R.drawable.msg_info, xo6.M0(2131754939, null), new c08(this, b2), false);
                if (tL_sponsoredMessage.can_report) {
                    L.b(R.drawable.msg_block2, xo6.M0(2131745789, null), new Runnable(this) { // from class: k08
                        public final /* synthetic */ c18 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            d18 d18Var = ad;
                            g76 g76Var = L;
                            c18 c18Var = this.b;
                            switch (b32) {
                                case 0:
                                    g76Var.v();
                                    c18Var.F1(d18Var);
                                    break;
                                default:
                                    c18Var.s1(g76Var, d18Var);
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
                int width = gh4Var.getWidth();
                int height2 = gh4Var.getHeight();
                float M4 = width - cn.M(16.0f);
                float f = width;
                float x = yz6.x((height - M2) - cn.M(16.0f), height2, M4 / f, 0.3f);
                float M5 = cn.M(22.0f) / x;
                V0();
                L.Z(new v08(M5, x, getThemedColor(l8c.X5)));
                L.y = true;
                L.z = true;
                L.D = 0.5f;
                L.l = (int) M5;
                L.k = 0;
                L.u = true;
                L.v = true;
                L.S = true;
                L.b0 = x;
                L.a0 = true;
                L.W = R0;
                L.X = M3;
                L.o0 = true;
                L.g0 = true;
                L.T = (byte) 3;
                L.d0(((1.0f - x) * f) / 2.0f, 0.0f);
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
        v4b v4bVar;
        View backButton;
        x08 x08Var;
        if (this.h || !(this.fragmentView instanceof FrameLayout) || (v4bVar = this.simpleActionBar) == null || (backButton = v4bVar.getBackButton()) == null || backButton.getVisibility() != 0 || !backButton.isAttachedToWindow()) {
            return;
        }
        ws5 ws5Var = this.E0;
        if (ws5Var != null) {
            ws5Var.f(true);
        }
        ws5 ws5Var2 = new ws5(getParentActivity(), 1);
        ws5Var2.r(true);
        ws5Var2.d = 3500L;
        ws5Var2.a0 = true;
        ws5Var2.e = true;
        ws5Var2.s(12.0f);
        ws5Var2.o(11.0f, 7.15f, 11.0f, 6.85f);
        ws5Var2.x(14.0f);
        ws5Var2.j1 = cn.O(16.0f);
        ws5Var2.H = cn.O(7.0f);
        ws5Var2.I = cn.O(6.0f);
        ws5Var2.k1 = cn.O(2.5f);
        ws5Var2.l1 = cn.O(4.0f);
        this.E0 = ws5Var2;
        ws5Var2.setPadding(Math.round(this.simpleActionBar.getLeft() + backButton.getLeft()), 0, cn.M(8.0f), 0);
        gu1 gu1Var = this.x;
        y08 y08Var = this.b[gu1Var != null ? gu1Var.getCurrentPosition() : 0];
        if (Build.VERSION.SDK_INT < 31 || (x08Var = y08Var.h) == null) {
            ws5Var2.l(getBaseSimpleGlass().c, null);
        } else {
            ws5Var2.Y0 = x08Var;
            ws5Var2.invalidate();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xo6.M0(2131747844, null));
        spannableStringBuilder.setSpan(new etc(cn.o()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append('\n').append((CharSequence) xo6.M0(2131747843, null));
        ws5Var2.v(spannableStringBuilder);
        ws5Var2.u0 = new ar7(this, ws5Var2, (byte) 21);
        ((FrameLayout) this.fragmentView).addView(ws5Var2, mgf.e(-1, j38.f2, 55));
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        backButton.getLocationInWindow(iArr);
        this.fragmentView.getLocationInWindow(iArr2);
        float scaleX = ((backButton.getScaleX() * backButton.getWidth()) / 2.0f) + (iArr[0] - iArr2[0]);
        float height = backButton.getHeight() + (iArr[1] - iArr2[1]);
        ws5Var2.q(0.0f, scaleX - ws5Var2.getPaddingLeft());
        ws5Var2.setTranslationY((height - cn.O(1.67f)) + cn.M(4.0f));
        ws5Var2.y();
    }

    public final boolean b1(int i) {
        if (i == 2 && TextUtils.isEmpty(this.U)) {
            return false;
        }
        y08 y08Var = this.b[i];
        if ((i != 2 && !y08Var.E) || !y08Var.a.isEmpty()) {
            return false;
        }
        if (i == 2 || !y08Var.y) {
            return y08Var.t || !y08Var.u;
        }
        return false;
    }

    public final int b2() {
        byte b = this.n0;
        if (b != 0) {
            return b;
        }
        if (pq7.v1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false) || u18.b(this.currentAccount) <= 0) {
            return (pq7.v1(this.currentAccount).d4.getBoolean("news_src_folders_answered", false) || u18.d(this.currentAccount).isEmpty()) ? 0 : 2;
        }
        return 1;
    }

    public final boolean c1() {
        if (this.Y.b()) {
            return true;
        }
        Iterator it = this.Z.values().iterator();
        while (it.hasNext()) {
            if (((z08) it.next()).b()) {
                return true;
            }
        }
        Iterator it2 = this.a0.values().iterator();
        while (it2.hasNext()) {
            if (((z08) it2.next()).b()) {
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
            if (obj instanceof fi7) {
                long E0 = fi7.E0(((fi7) obj).k);
                if (hashSet2.add(Long.valueOf(E0)) && u18.h(this.currentAccount, E0)) {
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new b56(this, (byte) 11));
        b5b E = this.simpleActionBar.E();
        this.W = E;
        byte b2 = 1;
        this.P = E.a(1, this.X ? R.drawable.news_compact : R.drawable.news_expanded);
        i2(false);
        this.simpleActionBar.setBackButtonImage(R.drawable.news_customize);
        this.simpleActionBar.setBackButtonContentDescription(xo6.M0(2131747854, null));
        if6 if6Var = new if6((byte) 5, context, this);
        zz7 zz7Var = new zz7(this);
        WeakHashMap weakHashMap = m4d.a;
        e4d.i(if6Var, zz7Var);
        int i = l8c.X5;
        n9c.h(i, getResourceProvider(), if6Var);
        this.fragmentView = if6Var;
        LaunchActivity launchActivity = LaunchActivity.O1;
        if (launchActivity != null) {
            launchActivity.j1.d.add(this);
        }
        gu1 gu1Var = new gu1((byte) 4, context, this);
        this.x = gu1Var;
        gu1Var.setAllowDisallowInterceptTouch(false);
        this.x.setAdapter(new aq0((byte) 3, context, this));
        if6Var.addView(this.x, mgf.e(-1, -1, j38.D1));
        y08[] y08VarArr = this.b;
        y08VarArr[2].h = I0(context, 2);
        y08VarArr[2].h.setAlpha(0.0f);
        y08VarArr[2].h.setVisibility(8);
        if6Var.addView(y08VarArr[2].h, mgf.c(-1.0f, -1));
        zi0 baseSimpleGlass = getBaseSimpleGlass();
        gu1 gu1Var2 = this.x;
        v4b v4bVar = this.simpleActionBar;
        h8c h8cVar = this.resourceProvider;
        baseSimpleGlass.n = if6Var;
        baseSimpleGlass.o = gu1Var2;
        baseSimpleGlass.a.c(gu1Var2);
        baseSimpleGlass.l(if6Var, v4bVar, h8cVar);
        this.simpleActionBar.setButtonsGlassColorProvider(Y0(false));
        getBaseSimpleGlass().p = new yi0(this, if6Var, (byte) 7);
        getBaseSimpleGlass().o = null;
        s08 s08Var = new s08(this, context);
        this.O = s08Var;
        s08Var.setImportantForAccessibility(2);
        if6Var.addView(this.O, if6Var.indexOfChild(this.simpleActionBar), mgf.e(-1, 0, 48));
        tp3 tp3Var = new tp3(context, this.resourceProvider, b2);
        tp3Var.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
        tp3Var.setPivotX(0.0f);
        tp3Var.setPivotY(0.0f);
        String M0 = xo6.M0(2131745395, null);
        n7 n7Var = tp3Var.r;
        n7Var.setHint(M0);
        n7Var.setContentDescription(xo6.M0(2131745395, null));
        io0 c = getBaseSimpleGlass().c.c(tp3Var, null, false);
        c.q(Y0(false));
        tp3Var.setupBlurredBackground(c);
        tp3Var.setBlurredBackgroundVisibility(0.0f);
        byte b3 = 15;
        n7Var.setOnFocusChangeListener(new qv0(this, b3));
        tp3Var.setCloseButtonOnClickListener(new c08(this, b));
        tp3Var.setCloseButtonHideDuration(80L);
        n7Var.addTextChangedListener(new os6(this, (byte) 6));
        this.H = tp3Var;
        if6Var.addView(tp3Var, if6Var.indexOfChild(this.O), mgf.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        q08 q08Var = new q08(context, this.resourceProvider);
        io0 c2 = getBaseSimpleGlass().c.c(q08Var, null, false);
        c2.q(Y0(true));
        c2.s(cn.M(18.0f));
        c2.r(cn.M(6.666f));
        q08Var.setBlurredBackground(c2);
        q08Var.setPadding(0, cn.M(7.0f), 0, cn.M(7.0f));
        q08Var.setDelegate(new up4((Object) this, (byte) 24));
        q08Var.a(0, 0, xo6.M0(2131747869, null));
        q08Var.a(1, 1, xo6.M0(2131754355, null));
        q08Var.J.setItemAnimator(null);
        q08Var.M.f();
        q08Var.j(1.0f, 0);
        this.y = q08Var;
        this.simpleActionBar.addView(q08Var, mgf.e(-2, -2, 1));
        ko0 ko0Var = this.I0;
        if (ko0Var == null) {
            hb5 hb5Var = new hb5();
            this.a = hb5Var;
            hb5Var.a(getThemedColor(i));
            ko0 ko0Var2 = new ko0(hb5Var, hb5Var, hb5Var);
            this.I0 = ko0Var2;
            ko0Var = ko0Var2;
        }
        p89 p89Var = new p89(context);
        this.L = p89Var;
        io0 c3 = ko0Var.c(p89Var, new bo0(i, this.resourceProvider), false);
        c3.r(cn.M(8.0f));
        c3.s(cn.M(22.0f));
        this.L.setBackground(c3);
        anf.b(this.L, 0.02f, 1.2f);
        f81 f81Var = new f81(this.resourceProvider, context, true);
        this.M = f81Var;
        f81Var.setUseWrapContent(true);
        this.M.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        this.M.setRoundRadius(19);
        this.M.i(xo6.M0(2131747855, null), false, true);
        this.M.setShowZero(true);
        this.M.setStateListAnimator(null);
        this.L.addView(this.M, mgf.e(-2, -1, 17));
        this.L.setOnClickListener(new a08(this, b));
        if6Var.addView(this.L, mgf.e(-2, 60, 81));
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
        return if6Var;
    }

    @Override // org.telegram.ui.ActionBar.e, rw6
    public final boolean d0(MotionEvent motionEvent, boolean z) {
        if (!f1(z)) {
            y08[] y08VarArr = this.b;
            int length = y08VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    x08 x08Var = y08VarArr[i].h;
                    if (j19.B(x08Var) && x08Var.x3) {
                        break;
                    }
                    i++;
                } else if (motionEvent.getPointerCount() <= 1) {
                    if (!this.R) {
                        gu1 gu1Var = this.x;
                        if (gu1Var != null && !gu1Var.s()) {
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
        x08 x08Var;
        if (this.h || this.Q || i != 1) {
            return;
        }
        gu1 gu1Var = this.x;
        if (gu1Var == null || gu1Var.getCurrentPosition() == i) {
            y08 y08Var = this.b[i];
            HashSet hashSet = y08Var.f;
            if (hashSet.isEmpty() || (x08Var = y08Var.h) == null || x08Var.getChildCount() == 0) {
                return;
            }
            x08 x08Var2 = y08Var.h;
            int round = Math.round(T0(i));
            int height = x08Var2.getHeight() - x08Var2.getPaddingBottom();
            View m = x08Var2.i3.m(0);
            if (m == null || m.getTop() < round - cn.M(1.0f)) {
                int i2 = -1;
                if (x08Var2.canScrollVertically(-1)) {
                    for (int i3 = 0; i3 < x08Var2.getChildCount(); i3++) {
                        View childAt = x08Var2.getChildAt(i3);
                        int U = RecyclerView.U(childAt);
                        if (U >= 0 && childAt.getTop() >= round - cn.M(1.0f) && childAt.getBottom() <= cn.M(1.0f) + height && (i2 < 0 || U < i2)) {
                            i2 = U;
                        }
                    }
                    if (i2 >= 0) {
                        HashSet hashSet2 = new HashSet();
                        for (int i4 = 0; i4 < i2; i4++) {
                            htc G = x08Var2.j3.G(i4);
                            if (G != null) {
                                Object obj = G.H;
                                if (obj instanceof fi7) {
                                    String M1 = M1(((fi7) obj).k);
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
    @Override // f38
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        int size;
        int i5;
        int i6;
        x08 x08Var;
        x08 x08Var2;
        TL_feed.FeedPosition feedPosition;
        if (i == j38.Q) {
            y1(1, true);
            return;
        }
        int i7 = j38.R;
        y08[] y08VarArr = this.b;
        if (i == i7) {
            g2(y08VarArr[0]);
            g2(y08VarArr[1]);
            u0();
            boolean z = u18.e(this.currentAccount).c;
            if (this.m0 || this.g0 || z == this.k0) {
                return;
            }
            this.k0 = z ? 1 : 0;
            gu1 gu1Var = this.x;
            if (gu1Var == null || gu1Var.getCurrentPosition() == z) {
                return;
            }
            this.l0 = true;
            this.x.setPosition(z ? 1 : 0);
            this.l0 = false;
            return;
        }
        if (i == j38.S) {
            TL_update.TL_updateReadFeed tL_updateReadFeed = (TL_update.TL_updateReadFeed) objArr[0];
            if (tL_updateReadFeed.filter_id != 0 || (feedPosition = tL_updateReadFeed.max_position) == null) {
                return;
            }
            y08 y08Var = y08VarArr[1];
            if (d1(feedPosition, y08Var.J)) {
                y08Var.J = tL_updateReadFeed.max_position;
                et7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new vn7(messagesStorage, y08Var.I, y08Var.J, (byte) 9));
                j2(1, true);
                return;
            }
            return;
        }
        if (i == j38.r) {
            if (pq7.v1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false)) {
                return;
            }
            int b = u18.b(this.currentAccount);
            if (b != this.A0) {
                this.A0 = b;
                g2(y08VarArr[1]);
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
        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-longValue));
        if (!hh2.V(N0) || hh2.r0(N0)) {
            return;
        }
        y08 y08Var2 = y08VarArr[1];
        boolean z2 = y08Var2.u;
        ArrayList arrayList = y08Var2.a;
        if (!z2) {
            return;
        }
        if (y08Var2.t && y08Var2.y) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) objArr[1];
        boolean isEmpty = arrayList.isEmpty();
        if (isEmpty || (x08Var2 = y08Var2.h) == null || x08Var2.getChildCount() <= 0) {
            i3 = -1;
        } else {
            i3 = y08Var2.h.i3.K0();
            View m = i3 >= 0 ? y08Var2.h.i3.m(i3) : null;
            if (m != null) {
                i4 = m.getTop() - y08Var2.h.getPaddingTop();
                int size2 = arrayList.size();
                size = arrayList2.size();
                i5 = 0;
                i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList2.get(i6);
                    i6++;
                    TLRPC.Message message = ((fi7) obj).k;
                    if (message != null && message.id > 0 && !(message instanceof TLRPC.TL_messageService) && p0(y08Var2, message, 0)) {
                        i5++;
                        if (!isEmpty && y08Var2.J == null) {
                            y08Var2.f.add(M1(message));
                        }
                    }
                }
                if (i5 <= 0) {
                    int size3 = arrayList.size() - size2;
                    if (isEmpty || size3 <= 0 || (x08Var = y08Var2.h) == null) {
                        g2(y08Var2);
                    } else {
                        x08Var.j3.O(false);
                        if (i3 >= 0) {
                            y08Var2.h.i3.g1(i3 + size3, i4);
                        }
                        m2();
                        j2(1, true);
                    }
                    f2(y08Var2);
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

    public final boolean e1(int i, fi7 fi7Var) {
        z08 z08Var = (z08) this.Z.get(I1(i, fi7Var));
        return (z08Var != null ? z08Var.b : this.Y.b) > 0.5f;
    }

    public final void e2(int i) {
        y08 y08Var;
        x08 x08Var;
        j28 j28Var;
        if (i != 0 || !j28.f(this.currentAccount) || (x08Var = (y08Var = this.b[i]).h) == null || x08Var.j3 == null) {
            return;
        }
        int K0 = x08Var.i3.K0();
        int M0 = y08Var.h.i3.M0();
        if (K0 >= 0) {
            int size = y08Var.h.j3.H.size();
            while (true) {
                j28Var = this.t0;
                byte b = 1;
                if (K0 > M0 || K0 >= size) {
                    break;
                }
                htc G = y08Var.h.j3.G(K0);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof fi7) {
                        TLRPC.Message message = ((fi7) obj).k;
                        int i2 = j28Var.a;
                        if (j28.d(message) && j28.f(i2) && !j28Var.l) {
                            h28.b(i2).c(new e28(j28Var, message, b));
                        }
                    }
                }
                K0++;
            }
            byte b2 = 0;
            int i3 = 0;
            for (int i4 = M0 + 1; i4 < size && i3 < 12; i4++) {
                htc G2 = y08Var.h.j3.G(i4);
                if (G2 != null) {
                    Object obj2 = G2.H;
                    if (obj2 instanceof fi7) {
                        TLRPC.Message message2 = ((fi7) obj2).k;
                        int i5 = j28Var.a;
                        if (j28.d(message2) && j28.f(i5) && !j28Var.l) {
                            String g = j28.g(message2);
                            if (!j28Var.c.containsKey(g) && !j28Var.d.containsKey(g)) {
                                h28.b(i5).c(new e28(j28Var, message2, b2));
                            }
                        }
                        i3++;
                    }
                }
            }
        }
    }

    public final boolean f1(boolean z) {
        x08 x08Var;
        y08 y08Var;
        if (xo6.a0 != z) {
            return false;
        }
        boolean z2 = this.R;
        y08[] y08VarArr = this.b;
        if (z2) {
            y08Var = y08VarArr[2];
        } else {
            gu1 gu1Var = this.x;
            if (gu1Var == null) {
                x08Var = null;
                return j19.B(x08Var) && x08Var.r3;
            }
            y08Var = y08VarArr[gu1Var.getCurrentPosition()];
        }
        x08Var = y08Var.h;
        if (j19.B(x08Var)) {
            return false;
        }
    }

    public final /* synthetic */ void g1(x08 x08Var) {
        this.s0 = null;
        if (this.b[1].h != x08Var) {
            return;
        }
        x08Var.j3.O(false);
        x08Var.B0(0);
        x08Var.setTranslationY(cn.M(12.0f));
        x08Var.animate().alpha(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(m93.h).withEndAction(null).start();
        this.glassEngine.g();
    }

    public final void g2(y08 y08Var) {
        x08 x08Var = y08Var.h;
        if (x08Var != null) {
            x08Var.j3.O(true);
        }
        if (y08Var.h == null || !j28.f(this.currentAccount)) {
            return;
        }
        byte b = 0;
        int i = 0;
        while (true) {
            y08[] y08VarArr = this.b;
            if (i >= y08VarArr.length) {
                i = -1;
                break;
            } else if (y08VarArr[i] == y08Var) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            y08Var.h.post(new b08(this, i, b));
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
    public final void h1(int i, y08 y08Var, Context context, ArrayList arrayList) {
        boolean z;
        ki4 ki4Var;
        ki4 ki4Var2;
        ki4 ki4Var3;
        ki4 ki4Var4;
        int i2;
        HashSet hashSet;
        boolean z2;
        HashSet hashSet2;
        int i3;
        boolean z3;
        ki4 ki4Var5;
        String str;
        if (i == 2 && TextUtils.isEmpty(this.U)) {
            return;
        }
        e18 n0 = n0(i);
        boolean z4 = n0 != null;
        HashMap hashMap = new HashMap();
        if (n0 != null) {
            ArrayList arrayList2 = n0.d;
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                d18 d18Var = (d18) obj;
                if (!d18Var.j && (str = d18Var.i) != null) {
                    hashMap.put(str, d18Var);
                }
            }
        }
        fh4 fh4Var = new fh4();
        fh4Var.a = z4;
        fh4Var.c = k4e.a[0];
        fh4Var.d = false;
        fh4Var.b = (byte) 4;
        boolean z5 = X0(y08Var) && !b1(i);
        if (i == 1 && z5) {
            int b2 = b2();
            if (b2 == 0) {
                z = z4;
                ki4Var = null;
            } else {
                if (b2 == 1) {
                    ki4Var = new ki4("news_sources", "archive");
                    int max = Math.max(1, u18.b(this.currentAccount));
                    ki4Var.c = xo6.G(max, "NewsSourcesArchive", Integer.valueOf(max));
                    gi4 gi4Var = new gi4(new c08(this, (byte) 14), xo6.M0(2131747829, null), true);
                    ArrayList arrayList3 = ki4Var.l;
                    arrayList3.add(gi4Var);
                    arrayList3.add(new gi4(new c08(this, (byte) 15), xo6.M0(2131747830, null), false));
                    z = z4;
                } else {
                    ki4 ki4Var6 = new ki4("news_sources", "folders");
                    ki4Var6.c = xo6.M0(2131747832, null);
                    ArrayList d = u18.d(this.currentAccount);
                    boolean z6 = this.r0;
                    HashSet hashSet3 = this.o0;
                    if (!z6) {
                        this.r0 = true;
                        hashSet3.clear();
                        if (pq7.v1(this.currentAccount).d4.getBoolean("news_src_folders_answered", false)) {
                            hashSet3.addAll(new HashSet(u18.e(this.currentAccount).b));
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
                        vp7 vp7Var = (vp7) obj2;
                        ArrayList arrayList4 = d;
                        int i6 = size2;
                        boolean z7 = z4;
                        ki4Var6.i.add(new ii4(vp7Var.b, String.valueOf(vp7Var.a), null));
                        if (hashSet3.contains(Integer.valueOf(vp7Var.a))) {
                            ki4Var6.j.add(String.valueOf(vp7Var.a));
                        }
                        d = arrayList4;
                        size2 = i6;
                        z4 = z7;
                    }
                    z = z4;
                    ki4Var6.k = new d08(this, (byte) 4);
                    ki4Var = ki4Var6;
                }
                if (this.n0 != 0) {
                    ki4Var.m = new c08(this, (byte) 16);
                }
            }
        } else {
            z = z4;
            ki4Var = null;
        }
        if (ki4Var != null) {
            arrayList.add(ji4.i(ki4Var));
        }
        if (!z5 || i == 2 || (pq7.v1(this.currentAccount).d4.getBoolean("news_pinch_done", false) && !this.B0)) {
            ki4Var2 = null;
        } else {
            boolean z8 = this.B0 ? this.C0 : this.Y.b > 0.5f;
            ki4Var2 = new ki4("news_pinch", "hint");
            ki4Var2.c = xo6.M0(z8 ? 2131747858 : 2131747857, null);
            ki4Var2.g = "pinch";
            ki4Var2.f = Boolean.valueOf(!z8);
            ki4Var2.e = new o08(this, z8);
            ki4Var2.h = new c08(this, (byte) 7);
            if (this.B0) {
                ki4Var2.m = new c08(this, (byte) 8);
            }
        }
        if (ki4Var2 != null && this.D0 < 0) {
            this.D0 = this.X ? 1 : 2;
        }
        HashMap hashMap2 = i == 1 ? new HashMap() : null;
        HashSet hashSet5 = i == 0 ? new HashSet(new ArrayList(u18.e(this.currentAccount).g)) : null;
        if (i == 0 && z5 && ((!pq7.v1(this.currentAccount).d4.getBoolean("news_tr_answered", false) || this.v0) && (this.v0 || getUserConfig().p()))) {
            ki4Var4 = new ki4("news_translate", !this.u0 ? "ask" : "languages");
            if (this.u0) {
                ki4Var3 = ki4Var2;
                ki4Var4.c = xo6.M0(2131747823, null);
                o0(ki4Var4, this.currentAccount, this.w0);
                ki4Var4.k = new d08(this, (byte) 3);
            } else {
                String l = j28.l(this.currentAccount);
                String H0 = voc.H0(l);
                if (H0 != null) {
                    l = H0;
                }
                ki4Var4.c = xo6.a0(null, null, 2131747825, l);
                ki4Var3 = ki4Var2;
                gi4 gi4Var2 = new gi4(new c08(this, (byte) 9), xo6.M0(2131747822, null), true);
                ArrayList arrayList5 = ki4Var4.l;
                arrayList5.add(gi4Var2);
                arrayList5.add(new gi4(new c08(this, (byte) 10), xo6.M0(2131747826, null), false));
            }
            if (this.v0) {
                ki4Var4.m = new c08(this, (byte) 11);
            }
        } else {
            ki4Var3 = ki4Var2;
            ki4Var4 = null;
        }
        ArrayList arrayList6 = y08Var.a;
        int size3 = arrayList6.size();
        int i7 = 0;
        int i8 = 0;
        while (i8 < size3) {
            Object obj3 = arrayList6.get(i8);
            i8++;
            ArrayList arrayList7 = arrayList6;
            if (obj3 instanceof fi7) {
                fi7 fi7Var = (fi7) obj3;
                if (hashSet5 != null) {
                    i3 = size3;
                    if (hashSet5.contains(Long.valueOf(-fi7.E0(fi7Var.k)))) {
                        arrayList6 = arrayList7;
                        size3 = i3;
                    }
                } else {
                    i3 = size3;
                }
                if (ki4Var3 != null && i7 == this.D0) {
                    arrayList.add(ji4.i(ki4Var3));
                    ki4Var3 = null;
                }
                if (ki4Var4 != null && i7 == 3) {
                    arrayList.add(ji4.i(ki4Var4));
                    ki4Var4 = null;
                }
                if (hashMap2 != null) {
                    HashSet hashSet6 = this.s0;
                    TLRPC.Message message = fi7Var.k;
                    if (hashSet6 == null) {
                        Boolean bool = (Boolean) hashMap2.get(Long.valueOf(fi7.E0(message)));
                        if (bool == null) {
                            Long valueOf = Long.valueOf(fi7.E0(fi7Var.k));
                            hashSet2 = hashSet5;
                            ki4Var5 = ki4Var4;
                            z3 = z5;
                            Boolean valueOf2 = Boolean.valueOf(u18.h(this.currentAccount, fi7.E0(fi7Var.k)));
                            hashMap2.put(valueOf, valueOf2);
                            bool = valueOf2;
                        } else {
                            hashSet2 = hashSet5;
                            ki4Var5 = ki4Var4;
                            z3 = z5;
                        }
                    } else if (hashSet6.contains(Long.valueOf(fi7.E0(message)))) {
                        hashSet2 = hashSet5;
                        ki4Var5 = ki4Var4;
                        z3 = z5;
                    }
                    ki4Var4 = ki4Var5;
                }
                hashSet2 = hashSet5;
                ki4Var5 = ki4Var4;
                z3 = z5;
                ArrayList arrayList8 = (ArrayList) y08Var.c.get(fi7Var);
                int i9 = qh4.b;
                htc M = htc.M(qh4.class);
                M.H = fi7Var;
                M.I = arrayList8 == null ? null : new ArrayList(arrayList8);
                M.d = fi7Var.i1();
                M.C = fi7.E0(fi7Var.k);
                arrayList.add(M);
                i7++;
                d18 d18Var2 = (!z || hashMap.isEmpty()) ? null : (d18) hashMap.get(M1(fi7Var.k));
                if (d18Var2 != null) {
                    int i10 = ch4.b;
                    htc M2 = htc.M(ch4.class);
                    M2.H = d18Var2;
                    M2.I = fh4Var;
                    M2.d = (int) (-(d18Var2.a + 1000));
                    arrayList.add(M2);
                }
                ki4Var4 = ki4Var5;
            } else {
                hashSet2 = hashSet5;
                i3 = size3;
                z3 = z5;
                ArrayList arrayList9 = this.c;
                if (!arrayList9.isEmpty()) {
                    ArrayList j = u18.j(arrayList9);
                    d08 d08Var = new d08(this, (byte) 2);
                    int i11 = hh4.b;
                    htc M3 = htc.M(hh4.class);
                    M3.H = new ih4(j, this.d, d08Var);
                    arrayList.add(M3);
                } else if (this.r) {
                    arrayList.add(htc.e(-2, xo6.M0(2131745610, null)));
                }
            }
            arrayList6 = arrayList7;
            size3 = i3;
            hashSet5 = hashSet2;
            z5 = z3;
        }
        boolean z9 = z5;
        if (b1(i)) {
            if (y08Var.r == null) {
                pt4 pt4Var = new pt4(context, this.resourceProvider);
                y08Var.r = pt4Var;
                pt4Var.setViewType(39);
                z2 = false;
                y08Var.r.setIsSingleCell(false);
            } else {
                z2 = false;
            }
            arrayList.add(htc.r(y08Var.r, z2));
        } else if ((i == 2 || (!y08Var.y && y08Var.E)) && (y08Var.t || !y08Var.u)) {
            arrayList.add(htc.q(-10, 39));
        } else if (y08Var.w) {
            ViewGroup viewGroup = y08Var.q;
            if (viewGroup == null) {
                viewGroup = i == 2 ? H0(context) : G0(context, y08Var.s);
                y08Var.q = viewGroup;
            }
            arrayList.add(htc.r(viewGroup, true));
        } else {
            if (i == 1 && z9 && !y08Var.t && y08Var.u) {
                int size4 = arrayList.size();
                int i12 = 0;
                while (i12 < size4) {
                    Object obj4 = arrayList.get(i12);
                    i12++;
                    if (((htc) obj4).H instanceof fi7) {
                    }
                }
                ViewGroup viewGroup2 = y08Var.q;
                if (viewGroup2 == null) {
                    viewGroup2 = G0(context, y08Var.s);
                    y08Var.q = viewGroup2;
                }
                htc htcVar = new htc(-1);
                htcVar.c = viewGroup2;
                htcVar.A = -2;
                arrayList.add(htcVar);
            }
            if (!y08Var.t && y08Var.u) {
                if (!arrayList.isEmpty()) {
                    i2 = y08Var.v ? 2 : 2;
                }
                if (y08Var.q == null) {
                    y08Var.q = i == i2 ? H0(context) : G0(context, y08Var.s);
                }
                if (arrayList.isEmpty()) {
                    arrayList.add(htc.r(y08Var.q, true));
                } else {
                    ((htc) y50.g(1, arrayList)).j = true;
                    ViewGroup viewGroup3 = y08Var.q;
                    htc htcVar2 = new htc(-1);
                    htcVar2.c = viewGroup3;
                    htcVar2.A = -2;
                    arrayList.add(htcVar2);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            ((htc) y50.g(1, arrayList)).j = true;
        }
        if (i == 0) {
            HashSet hashSet7 = new HashSet();
            int size5 = arrayList.size();
            int i13 = 0;
            while (i13 < size5) {
                Object obj5 = arrayList.get(i13);
                i13++;
                Object obj6 = ((htc) obj5).H;
                if (obj6 instanceof fi7) {
                    hashSet7.add(j28.g(((fi7) obj6).k));
                }
            }
            j28 j28Var = this.t0;
            HashSet hashSet8 = j28Var.e;
            ArrayList arrayList10 = j28Var.g;
            int i14 = j28Var.a;
            String l2 = j28.l(i14);
            ArrayList arrayList11 = j28Var.i;
            for (int size6 = arrayList11.size() - 1; size6 >= 0; size6--) {
                TLRPC.Message message2 = (TLRPC.Message) arrayList11.get(size6);
                if (!hashSet7.contains(j28.g(message2))) {
                    arrayList11.remove(size6);
                    hashSet8.remove(j28.a(message2, l2));
                    int i15 = j28Var.k;
                    String str2 = message2.message;
                    j28Var.k = i15 - (str2 == null ? 0 : str2.length());
                }
            }
            if (arrayList11.isEmpty()) {
                j28Var.k = 0;
                j57 j57Var = j28Var.j;
                if (j57Var != null) {
                    cn.r(j57Var);
                    j28Var.j = null;
                }
            }
            for (int size7 = arrayList10.size() - 1; size7 >= 0; size7--) {
                f28 f28Var = (f28) arrayList10.get(size7);
                int i16 = 0;
                while (true) {
                    ArrayList arrayList12 = f28Var.a;
                    hashSet = f28Var.c;
                    if (i16 >= arrayList12.size()) {
                        break;
                    }
                    String str3 = f28Var.b[i16];
                    if (hashSet.contains(str3) && !hashSet7.contains(j28.g((TLRPC.Message) f28Var.a.get(i16)))) {
                        hashSet.remove(str3);
                        hashSet8.remove(str3);
                    }
                    i16++;
                }
                if (hashSet.isEmpty()) {
                    f28Var.e = true;
                    arrayList10.remove(size7);
                    ConnectionsManager.getInstance(i14).cancelRequest(f28Var.d, true);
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
                String M0 = xo6.M0((i2 != 2 || i2 == 3) ? 2131747831 : 2131747855, null);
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
                p89 p89Var = this.L;
                if (z2) {
                    if (p89Var.getVisibility() != 0) {
                        this.L.setAlpha(0.0f);
                        this.L.setScaleX(0.7f);
                        this.L.setScaleY(0.7f);
                        this.L.setTranslationY(cn.M(10.0f));
                    }
                    this.L.setVisibility(0);
                    this.L.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(m93.h).withEndAction(null).start();
                } else {
                    p89Var.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(cn.M(10.0f)).setDuration(320L).setInterpolator(m93.h).withEndAction(new c08(this, (byte) 17)).start();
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
            String M02 = xo6.M0((i22 != 2 || i22 == 3) ? 2131747831 : 2131747855, null);
            this.M.i(M02, z, true);
            this.M.c(size2, z);
            this.L.setContentDescription(M02 + ", " + size2);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.L.getLayoutParams();
            layoutParams2.bottomMargin = cn.M(72.0f) + this.K;
            this.L.setLayoutParams(layoutParams2);
        }
        int i4 = 0;
        while (true) {
            y08[] y08VarArr = this.b;
            if (i4 >= y08VarArr.length) {
                return;
            }
            y08 y08Var = y08VarArr[i4];
            if (y08Var.h != null && y08Var.h.getPaddingBottom() != (S0 = S0(i4))) {
                x08 x08Var = y08Var.h;
                x08Var.setPadding(0, x08Var.getPaddingTop(), 0, S0);
                ViewGroup viewGroup = y08Var.q;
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
    public final void i1(int i, y08 y08Var, htc htcVar, View view, Float f, Float f2) {
        int i2 = 0;
        if (view instanceof gh4) {
            gh4 gh4Var = (gh4) view;
            float floatValue = f.floatValue();
            float floatValue2 = f2.floatValue();
            float f3 = gh4Var.T;
            dh4 dh4Var = gh4Var.V;
            float f4 = dh4Var.i;
            dh4 dh4Var2 = gh4Var.W;
            float V1 = cn.V1(f4, dh4Var2.i, f3);
            float V12 = cn.V1(dh4Var.j, dh4Var2.j, f3);
            RectF rectF = gh4Var.y;
            rectF.set(V1 - cn.M(8.0f), V12 - cn.M(16.0f), V1 + gh4Var.e0 + cn.M(8.0f), V12 + cn.M(16.0f));
            if (rectF.contains(floatValue, floatValue2)) {
                i2 = 1;
            } else if (f3 > 0.5f && gh4Var.N.b != 4) {
                gh4Var.c(rectF, f3);
                if (!rectF.contains(floatValue, floatValue2) && (!gh4Var.a() || gh4Var.N.b != 3 || !gh4Var.k0.contains(floatValue, floatValue2))) {
                    int i3 = 0;
                    while (true) {
                        RectF[] rectFArr = dh4Var2.e;
                        if (i3 >= rectFArr.length) {
                            break;
                        }
                        gh4.l(f3, rectF, dh4Var.e[i3], rectFArr[i3]);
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
                Z1(gh4Var);
                return;
            }
            if (i2 == 1) {
                iq5.V0(getParentActivity(), this, this.resourceProvider, null);
                return;
            }
            d18 ad = gh4Var.getAd();
            if (ad != null) {
                F1(ad);
                return;
            }
            return;
        }
        Object obj = htcVar.H;
        int i4 = -1;
        if (!(obj instanceof fi7)) {
            int i5 = htcVar.d;
            if (i5 == -1) {
                y1(i, y08Var.z);
                return;
            } else {
                if (i5 == -2) {
                    x1();
                    return;
                }
                return;
            }
        }
        fi7 fi7Var = (fi7) obj;
        xh4 xh4Var = view instanceof xh4 ? (xh4) view : null;
        if (xh4Var != null) {
            float floatValue3 = f.floatValue();
            float floatValue4 = f2.floatValue();
            oh4 oh4Var = xh4Var.O;
            if (xh4Var.h0 >= 1.0f && oh4Var.getVisibility() == 0 && floatValue4 >= oh4Var.getTop() && floatValue4 <= oh4Var.getBottom()) {
                float scrollX = (floatValue3 + oh4Var.getScrollX()) - xh4.n();
                int i6 = 0;
                while (true) {
                    int[] iArr = xh4Var.K0;
                    if (i6 >= iArr.length) {
                        break;
                    }
                    if (scrollX >= iArr[i6] && scrollX <= r11 + xh4Var.L0[i6]) {
                        i4 = i6;
                        break;
                    }
                    i6++;
                }
            }
        }
        if (i4 >= 0) {
            ArrayList arrayList = new ArrayList(xh4Var.getMedia());
            if (i4 >= arrayList.size() || getParentActivity() == null) {
                return;
            }
            String f5 = ui4.f((fi7) arrayList.get(i4));
            fi7 message = xh4Var.getMessage();
            xi4 M0 = f5 != null ? M0(i, message, "open_media", f5) : null;
            fi7 fi7Var2 = (fi7) arrayList.get(0);
            PhotoViewer.r0().U1(null, this, null);
            if (!PhotoViewer.r0().o1(arrayList, i4, fi7.E0(fi7Var2.k), 0L, 0L, new p08(this, i, message)) || M0 == null) {
                return;
            }
            x0(M0, true, null);
            return;
        }
        if (xh4Var != null && xh4Var.h0 > 0.5f && xh4Var.b0 && xh4Var.G0 > xh4Var.H0 && xh4Var.i0 < 1.0f) {
            if (xh4Var.getParent() instanceof View) {
                View view2 = (View) xh4Var.getParent();
                float showMoreBottom = xh4Var.getShowMoreBottom() + xh4Var.getY();
                if (showMoreBottom <= view2.getHeight() - view2.getPaddingBottom()) {
                }
            }
            String I1 = I1(i, fi7Var);
            HashMap hashMap = this.a0;
            z08 z08Var = (z08) hashMap.get(I1);
            if (z08Var == null || z08Var.b < 1.0f) {
                O1(M0(i, fi7Var, "expand", null));
            }
            if (z08Var == null) {
                z08Var = new z08(this, 0.0f, 0.0f);
                hashMap.put(I1, z08Var);
            }
            z08Var.a(1.0f);
            return;
        }
        Bundle bundle = new Bundle();
        long E0 = fi7.E0(fi7Var.k);
        bundle.putLong(E0 < 0 ? "chat_id" : "user_id", Math.abs(E0));
        bundle.putInt("message_id", fi7Var.i1());
        bundle.putBoolean("from_news", true);
        if (getMessagesController().C(bundle, this, null, null)) {
            B0(i, fi7Var);
            yx1 yx1Var = new yx1(bundle);
            yx1Var.Jb = fi7Var;
            this.e0.b();
            K1(yx1Var, i, fi7Var);
            presentFragment(yx1Var);
        }
    }

    public final void i2(boolean z) {
        c5b c5bVar = this.P;
        if (c5bVar != null) {
            c5bVar.setContentDescription(xo6.M0(this.X ? 2131747873 : 2131747870, null));
            yj9 iconView = this.P.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.y0 == null) {
                vj9 vj9Var = new vj9(R.raw.media_shrink, cn.M(24.0f), cn.M(24.0f));
                vj9Var.N(iconView);
                vj9Var.F(true);
                vj9Var.h = true;
                vj9Var.G(0);
                this.y0 = vj9Var;
                vj9 vj9Var2 = new vj9(R.raw.media_enlarge, cn.M(24.0f), cn.M(24.0f));
                vj9Var2.N(iconView);
                vj9Var2.F(true);
                vj9Var2.h = true;
                vj9Var2.G(0);
                this.z0 = vj9Var2;
            }
            vj9 vj9Var3 = this.X ? this.z0 : this.y0;
            if (!z || (Build.VERSION.SDK_INT >= 26 && !ValueAnimator.areAnimatorsEnabled())) {
                vj9Var3.stop();
                vj9Var3.J(vj9Var3.e[0] - 1, false, false);
                iconView.setImageDrawable(vj9Var3);
            } else {
                this.y0.I(0);
                this.z0.I(0);
                iconView.setImageDrawable(vj9Var3);
                vj9Var3.start();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final Boolean j1(final int i, htc htcVar, View view) {
        final fi7 fi7Var;
        g76 g76Var;
        final int i2;
        Bundle bundle;
        String str;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        int i3;
        final c18 c18Var = this;
        if (view instanceof gh4) {
            c18Var.Z1((gh4) view);
            return Boolean.TRUE;
        }
        Object obj = htcVar.H;
        if (!(obj instanceof fi7) || !(view instanceof xh4)) {
            return Boolean.FALSE;
        }
        xh4 xh4Var = (xh4) view;
        final fi7 fi7Var2 = (fi7) obj;
        ArrayList arrayList = (ArrayList) htcVar.I;
        z08 z08Var = (z08) c18Var.Z.get(I1(i, fi7Var2));
        if (z08Var == null) {
            z08Var = c18Var.Y;
        }
        if (!z08Var.b() && c18Var.fragmentView != null) {
            final byte b = 1;
            final byte b2 = 0;
            boolean z = i != 1;
            if (arrayList == null || arrayList.isEmpty()) {
                arrayList = new ArrayList(Collections.singletonList(fi7Var2));
            }
            final ArrayList arrayList2 = arrayList;
            byte b3 = 22;
            if (c18Var.e1(i, fi7Var2)) {
                final g76 K = g76.K(c18Var, xh4Var);
                if (z) {
                    final byte b4 = 0;
                    Runnable runnable = new Runnable(c18Var) { // from class: h08
                        public final /* synthetic */ c18 b;

                        {
                            this.b = c18Var;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b4;
                            fi7 fi7Var3 = fi7Var2;
                            int i4 = i;
                            g76 g76Var2 = K;
                            c18 c18Var2 = this.b;
                            c18Var2.getClass();
                            switch (b5) {
                                case 0:
                                    g76Var2.v();
                                    c18Var2.V1(i4, fi7Var3, true);
                                    break;
                                default:
                                    g76Var2.B = true;
                                    g76Var2.v();
                                    c18Var2.V1(i4, fi7Var3, false);
                                    break;
                            }
                        }
                    };
                    final byte b5 = 1;
                    c18Var = this;
                    Runnable runnable2 = new Runnable(c18Var) { // from class: h08
                        public final /* synthetic */ c18 b;

                        {
                            this.b = c18Var;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b52 = b5;
                            fi7 fi7Var3 = fi7Var2;
                            int i4 = i;
                            g76 g76Var2 = K;
                            c18 c18Var2 = this.b;
                            c18Var2.getClass();
                            switch (b52) {
                                case 0:
                                    g76Var2.v();
                                    c18Var2.V1(i4, fi7Var3, true);
                                    break;
                                default:
                                    g76Var2.B = true;
                                    g76Var2.v();
                                    c18Var2.V1(i4, fi7Var3, false);
                                    break;
                            }
                        }
                    };
                    g76Var = K;
                    i2 = i;
                    fi7Var = fi7Var2;
                    g76Var.q(c18Var.N0(22, runnable, runnable2));
                    g76Var.k();
                } else {
                    fi7Var = fi7Var2;
                    g76Var = K;
                    i2 = i;
                }
                final String L0 = c18Var.L0(i2, fi7Var);
                if (L0 != null) {
                    boolean[] zArr = new boolean[1];
                    g76Var.b(R.drawable.msg_block2, xo6.a0(null, null, zArr[0] ? 2131751280 : 2131751279, voc.G0(L0, zArr, null)), new Runnable(c18Var) { // from class: i08
                        public final /* synthetic */ c18 b;

                        {
                            this.b = c18Var;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b6 = b2;
                            String str2 = L0;
                            c18 c18Var2 = this.b;
                            switch (b6) {
                                case 0:
                                    c18Var2.K0(str2);
                                    break;
                                default:
                                    c18Var2.K0(str2);
                                    break;
                            }
                        }
                    }, false);
                    g76Var.H();
                }
                final byte b6 = 0;
                g76Var.b(R.drawable.msg_share, xo6.M0(2131745012, null), new Runnable(c18Var) { // from class: j08
                    public final /* synthetic */ c18 b;

                    {
                        this.b = c18Var;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b6) {
                            case 0:
                                this.b.Q0(i2, fi7Var, arrayList2);
                                break;
                            default:
                                this.b.Q0(i2, fi7Var, arrayList2);
                                break;
                        }
                    }
                }, false);
                int[] iArr = new int[2];
                c18Var.fragmentView.getLocationInWindow(iArr);
                int R0 = c18Var.R0() + iArr[1];
                int M = cn.M(72.0f) + ((c18Var.fragmentView.getRootView().getHeight() - iArr[1]) - c18Var.fragmentView.getHeight()) + c18Var.K;
                float M2 = (r2 - cn.M(16.0f)) / xh4Var.getWidth();
                float M3 = cn.M(22.0f) / M2;
                g76Var.Z(new v08(M3, M2, c18Var.getThemedColor(l8c.X5)));
                g76Var.C = cn.M(22.0f);
                g76Var.y = true;
                g76Var.z = true;
                g76Var.D = 0.5f;
                g76Var.l = (int) M3;
                g76Var.k = 0;
                g76Var.u = true;
                g76Var.v = true;
                g76Var.S = true;
                g76Var.b0 = M2;
                g76Var.c0 = true;
                g76Var.a0 = true;
                g76Var.W = R0;
                g76Var.X = M;
                g76Var.o0 = true;
                g76Var.g0 = true;
                g76Var.c0();
            } else if (c18Var.getParentActivity() != null) {
                Point point = cn.q;
                if (point.x <= point.y) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("chat_id", -fi7.E0(fi7Var2.k));
                    bundle2.putInt("message_id", fi7Var2.i1());
                    if (c18Var.getMessagesController().C(bundle2, c18Var, null, null)) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, c18Var.resourceProvider, c18Var.getParentActivity());
                        if (z) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c18Var.N0(12, new Runnable(c18Var) { // from class: n08
                                public final /* synthetic */ c18 b;

                                {
                                    this.b = c18Var;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b7 = b2;
                                    fi7 fi7Var3 = fi7Var2;
                                    int i4 = i;
                                    c18 c18Var2 = this.b;
                                    switch (b7) {
                                        case 0:
                                            c18Var2.finishPreviewFragment();
                                            c18Var2.V1(i4, fi7Var3, true);
                                            break;
                                        default:
                                            c18Var2.finishPreviewFragment();
                                            c18Var2.V1(i4, fi7Var3, false);
                                            break;
                                    }
                                }
                            }, new Runnable(c18Var) { // from class: n08
                                public final /* synthetic */ c18 b;

                                {
                                    this.b = c18Var;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b7 = b;
                                    fi7 fi7Var3 = fi7Var2;
                                    int i4 = i;
                                    c18 c18Var2 = this.b;
                                    switch (b7) {
                                        case 0:
                                            c18Var2.finishPreviewFragment();
                                            c18Var2.V1(i4, fi7Var3, true);
                                            break;
                                        default:
                                            c18Var2.finishPreviewFragment();
                                            c18Var2.V1(i4, fi7Var3, false);
                                            break;
                                    }
                                }
                            }), mgf.o(-1, 64));
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new l8(c18Var.getParentActivity(), c18Var.resourceProvider), mgf.o(-1, 8));
                        }
                        final String L02 = c18Var.L0(i, fi7Var2);
                        if (L02 != null) {
                            boolean z2 = !z;
                            boolean[] zArr2 = new boolean[1];
                            String a0 = xo6.a0(null, null, zArr2[0] ? 2131751280 : 2131751279, voc.G0(L02, zArr2, null));
                            Runnable runnable3 = new Runnable(c18Var) { // from class: i08
                                public final /* synthetic */ c18 b;

                                {
                                    this.b = c18Var;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b62 = b;
                                    String str2 = L02;
                                    c18 c18Var2 = this.b;
                                    switch (b62) {
                                        case 0:
                                            c18Var2.K0(str2);
                                            break;
                                        default:
                                            c18Var2.K0(str2);
                                            break;
                                    }
                                }
                            };
                            i3 = 2131745012;
                            bundle = bundle2;
                            str = null;
                            c8 L1 = L1(actionBarPopupWindow$ActionBarPopupWindowLayout2, z2, false, R.drawable.msg_block2, a0, runnable3);
                            actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                            L1.setMultiline(false);
                        } else {
                            bundle = bundle2;
                            str = null;
                            actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                            i3 = 2131745012;
                        }
                        final byte b7 = 1;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        L1(actionBarPopupWindow$ActionBarPopupWindowLayout3, !z && L02 == null, true, R.drawable.msg_share, xo6.M0(i3, str), new Runnable(this) { // from class: j08
                            public final /* synthetic */ c18 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                switch (b7) {
                                    case 0:
                                        this.b.Q0(i, fi7Var2, arrayList2);
                                        break;
                                    default:
                                        this.b.Q0(i, fi7Var2, arrayList2);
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
                                wbVar.setForeground(new ColorDrawable(or2.p(getThemedColor(l8c.X5), 100)));
                                this.H0.setImportantForAccessibility(2);
                                this.H0.setOnClickListener(new a08(this, (byte) 1));
                                ((FrameLayout) this.fragmentView).addView(this.H0, mgf.c(-1.0f, -1));
                            }
                            int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
                            int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
                            Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                            createBitmap.eraseColor(getThemedColor(l8c.X5));
                            Canvas canvas = new Canvas(createBitmap);
                            canvas.scale(0.11111111f, 0.11111111f);
                            this.H0.setVisibility(8);
                            this.fragmentView.draw(canvas);
                            Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / j38.J2));
                            this.H0.setBackground(new BitmapDrawable(getParentActivity().getResources(), createBitmap));
                            this.H0.setAlpha(0.0f);
                            this.H0.setVisibility(0);
                            this.H0.bringToFront();
                            X1(false);
                        }
                        B0(i, fi7Var2);
                        yx1 yx1Var = new yx1(bundle);
                        if (presentFragmentAsPreviewWithMenu(yx1Var, actionBarPopupWindow$ActionBarPopupWindowLayout3)) {
                            yx1Var.ra = true;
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
        y08[] y08VarArr = this.b;
        y08 y08Var = y08VarArr[i];
        if (y08Var.l == null) {
            return;
        }
        if (!this.Q) {
            boolean z3 = y08Var.H;
            if (i == 0) {
                if (z3) {
                    str = xo6.M0(2131747862, null);
                }
            } else if (z3) {
                str = xo6.M0(2131747862, null);
            } else if (y08Var.h != null) {
                y08 y08Var2 = y08VarArr[1];
                x08 x08Var = y08Var2.h;
                int i2 = -1;
                if (x08Var != null && x08Var.getChildCount() != 0) {
                    int round = Math.round(T0(1));
                    for (int i3 = 0; i3 < y08Var2.h.getChildCount(); i3++) {
                        View childAt = y08Var2.h.getChildAt(i3);
                        y08Var2.h.getClass();
                        int U = RecyclerView.U(childAt);
                        if (U >= 0 && childAt.getBottom() > cn.M(1.0f) + round && (i2 < 0 || U < i2)) {
                            i2 = U;
                        }
                    }
                }
                if (i2 > 0) {
                    int i4 = 0;
                    for (int i5 = 0; i5 < i2; i5++) {
                        htc G = y08Var.h.j3.G(i5);
                        if (G != null) {
                            Object obj = G.H;
                            if (obj instanceof fi7) {
                                TLRPC.Message message = ((fi7) obj).k;
                                if (y08Var.J != null) {
                                    TL_feed.FeedPosition feedPosition = new TL_feed.FeedPosition();
                                    feedPosition.date = message.date;
                                    feedPosition.id = message.id;
                                    if (!d1(feedPosition, y08Var.J)) {
                                    }
                                    i4++;
                                } else {
                                    if (!y08Var.f.contains(M1(message))) {
                                    }
                                    i4++;
                                }
                            }
                        }
                    }
                    if (i4 > 0) {
                        str = xo6.a0(null, null, 2131747861, Integer.valueOf(i4));
                    }
                }
            }
            z2 = str != null;
            if (z2) {
                TextView textView = y08Var.o;
                if (textView != null && !TextUtils.equals(textView.getText(), str)) {
                    y08Var.o.setText(str);
                    a18 a18Var = y08Var.l;
                    if (a18Var.isInLayout()) {
                        a18Var.post(new j57(a18Var, (byte) 21));
                    }
                }
                y08Var.l.setContentDescription(str);
            }
            bool = y08Var.p;
            if (bool == null && bool.booleanValue() == z2) {
                return;
            }
            y08Var.p = Boolean.valueOf(z2);
            y08Var.l.animate().cancel();
            a18 a18Var2 = y08Var.l;
            if (z) {
                a18Var2.setAlpha(z2 ? 1.0f : 0.0f);
                y08Var.l.setScaleX(z2 ? 1.0f : 0.7f);
                y08Var.l.setScaleY(z2 ? 1.0f : 0.7f);
                y08Var.l.setTranslationY(z2 ? 0.0f : -cn.M(10.0f));
                y08Var.l.setVisibility(z2 ? 0 : 4);
                return;
            }
            if (!z2) {
                a18Var2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(-cn.M(10.0f)).setDuration(320L).setInterpolator(m93.h).withEndAction(new j57(y08Var, (byte) 23)).start();
                return;
            }
            if (a18Var2.getVisibility() != 0) {
                y08Var.l.setAlpha(0.0f);
                y08Var.l.setScaleX(0.7f);
                y08Var.l.setScaleY(0.7f);
                y08Var.l.setTranslationY(-cn.M(10.0f));
            }
            y08Var.l.setVisibility(0);
            y08Var.l.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(m93.h).withEndAction(null).start();
            return;
        }
        str = null;
        if (str != null) {
        }
        if (z2) {
        }
        bool = y08Var.p;
        if (bool == null) {
        }
        y08Var.p = Boolean.valueOf(z2);
        y08Var.l.animate().cancel();
        a18 a18Var22 = y08Var.l;
        if (z) {
        }
    }

    @Override // rw6
    public final lb5 k() {
        return getBaseSimpleGlass().e();
    }

    public final void k1() {
        int P0 = P0();
        byte b = 1;
        if (P0 != 2) {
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
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_feed_setInterestCategories, new al7(this, tLMethod_feed_setInterestCategories, (byte) 4)), this.classGuid);
            return;
        }
        if (this.n0 == 0) {
            if (this.s0 == null) {
                this.s0 = c2();
            }
            HashSet hashSet2 = new HashSet();
            ArrayList d = u18.d(this.currentAccount);
            int size = d.size();
            int i = 0;
            while (i < size) {
                Object obj = d.get(i);
                i++;
                hashSet2.add(Integer.valueOf(((vp7) obj).a));
            }
            HashSet hashSet3 = new HashSet(this.o0);
            hashSet3.retainAll(hashSet2);
            u18.n(this.currentAccount, hashSet2, hashSet3);
            this.n0 = (byte) 2;
            g2(this.b[1]);
            h2(true);
            u18.l(this.currentAccount, new d08(this, b));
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
    public final /* synthetic */ void l1(TLObject tLObject, y08 y08Var) {
        int i;
        int i2;
        ArrayList arrayList;
        boolean z;
        x08 x08Var;
        if (this.h) {
            return;
        }
        if (tLObject instanceof TL_feed.FeedMessages) {
            u18.a(this.currentAccount, u18.p((TL_feed.FeedMessages) tLObject));
        }
        y08Var.F = false;
        ArrayList arrayList2 = y08Var.a;
        if (y08Var.t && y08Var.y) {
            return;
        }
        boolean X0 = X0(y08Var);
        if (X0 && (x08Var = y08Var.h) != null) {
            if (x08Var.getChildCount() > 0) {
                i = y08Var.h.i3.K0();
                View m = i >= 0 ? y08Var.h.i3.m(i) : null;
                if (m != null) {
                    i2 = m.getTop() - y08Var.h.getPaddingTop();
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
            if (feedPosition != null && d1(feedPosition, y08Var.J)) {
                y08Var.J = tL_feedMessages.read_max_position;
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
                    HashSet hashSet = y08Var.b;
                    StringBuilder sb = new StringBuilder();
                    arrayList = arrayList2;
                    sb.append(fi7.E0(message2));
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
                y08Var.H = true;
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
                if (p0(y08Var, message4, i4)) {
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
            if (X0 && y08Var.J == null) {
                y08Var.f.addAll(arrayList4);
            }
            f2(y08Var);
            Q1(1);
            x08 x08Var2 = y08Var.h;
            if (x08Var2 != null) {
                x08Var2.j3.O(false);
                if (X0 && i >= 0) {
                    y08Var.h.i3.g1(i + i4, i2);
                }
                y08Var.h.post(new c08(this, (byte) 3));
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
        y08 y08Var;
        String str;
        y08 y08Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        x08 x08Var = y08Var2.h;
        int i2 = 0;
        while (x08Var != null && i2 < x08Var.getChildCount()) {
            View childAt = x08Var.getChildAt(i2);
            if (childAt instanceof xh4) {
                xh4 xh4Var = (xh4) childAt;
                if (xh4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    fi7 message = xh4Var.getMessage();
                    float y = childAt.getY() + x08Var.getTranslationY();
                    vi4 vi4Var = (vi4) y08Var2.d.get(M1(message.k));
                    long E0 = fi7.E0(message.k);
                    Integer num = (Integer) y08Var2.e.get(M1(message.k));
                    int intValue = num != null ? num.intValue() : message.i1();
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = x08Var.getPaddingTop();
                    y08Var = y08Var2;
                    float height2 = x08Var.getHeight() - Math.max(x08Var.getPaddingBottom(), this.S);
                    if (vi4Var == null) {
                        vi4Var = J0;
                    }
                    fi7 message2 = xh4Var.getMessage();
                    if (e1(i, message2)) {
                        z08 z08Var = (z08) this.a0.get(I1(i, message2));
                        str = (!xh4Var.b0 || xh4Var.G0 <= xh4Var.H0 || (z08Var != null && z08Var.b >= 1.0f)) ? "whole" : "cut";
                    } else {
                        str = "card";
                    }
                    wi4 a = naf.a(E0, intValue, j, y, height, paddingTop, height2, new vi4(vi4Var.a, vi4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    y08Var2 = y08Var;
                }
            }
            y08Var = y08Var2;
            i2++;
            y08Var2 = y08Var;
        }
        this.c0[i].a.d(arrayList);
    }

    public final void m1(TLObject tLObject) {
        if (this.h) {
            return;
        }
        this.n = false;
        boolean z = tLObject instanceof TL_feed.TL_interestCategories;
        y08[] y08VarArr = this.b;
        if (!z) {
            this.r = true;
            g2(y08VarArr[0]);
            return;
        }
        TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
        int i = this.currentAccount;
        u18 e = u18.e(i);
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
        g2(y08VarArr[0]);
    }

    public final void m2() {
        gu1 gu1Var;
        if (this.H == null || (gu1Var = this.x) == null) {
            return;
        }
        int currentPosition = gu1Var.getCurrentPosition();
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
        q08 q08Var = this.y;
        if (q08Var != null) {
            q08Var.setAlpha(f2);
        }
        b5b b5bVar = this.W;
        if (b5bVar != null) {
            b5bVar.setAlpha(f2);
            this.W.setVisibility(f2 > 0.0f ? 0 : 4);
            v4b v4bVar = this.simpleActionBar;
            if (v4bVar != null) {
                v4bVar.setMenuPillAlpha(f2);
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

    public final e18 n0(int i) {
        if (i < 0) {
            return null;
        }
        e18[] e18VarArr = this.x0;
        if (i >= e18VarArr.length) {
            return null;
        }
        if (e18VarArr[i] == null) {
            e18VarArr[i] = new e18(this.currentAccount, i == 0);
        }
        return e18VarArr[i];
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x01e8, code lost:
    
        r1 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n1(TLObject tLObject, y08 y08Var, int i, boolean z, String str, boolean z2) {
        boolean z3;
        int i2;
        int i3;
        int i4;
        byte b;
        boolean z4;
        x08 x08Var;
        r08 r08Var;
        x08 x08Var2;
        x08 x08Var3;
        ArrayList<TL_feed.FeedItem> arrayList;
        int i5;
        TLRPC.Message message;
        if (this.h) {
            return;
        }
        if (tLObject instanceof TL_feed.FeedMessages) {
            u18.a(this.currentAccount, u18.p((TL_feed.FeedMessages) tLObject));
        }
        boolean z5 = false;
        y08Var.t = false;
        if (y08Var.x) {
            y08Var.x = false;
            y1(i, true);
            return;
        }
        if (y08Var.B) {
            y08Var.A |= z;
            y1(i, false);
            return;
        }
        if (i == 2 && !str.equals(this.U)) {
            if (TextUtils.isEmpty(this.U) || this.V != null) {
                g2(y08Var);
                return;
            } else {
                y1(i, true);
                return;
            }
        }
        boolean z6 = z2 || !y08Var.u;
        y08Var.u = true;
        y08Var.y = false;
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
                    w0(y08Var, Collections.singletonList(tL_feedItemMessage.message), new vi4(valueOf, i7, "preview"));
                    if (p0(y08Var, tL_feedItemMessage.message, i6)) {
                        i3++;
                    }
                } else if (feedItem2 instanceof TL_feed.TL_feedItemMessageGroup) {
                    ArrayList<TLRPC.Message> arrayList3 = ((TL_feed.TL_feedItemMessageGroup) feedItem2).messages;
                    if (arrayList3 != null) {
                        i7++;
                        w0(y08Var, arrayList3, new vi4(valueOf, i7, "preview"));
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
                    if (p0(y08Var, message, i5)) {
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
                                p0(y08Var, message4, -1);
                            }
                            arrayList2 = arrayList4;
                        }
                    }
                } else {
                    arrayList = arrayList2;
                    if ((feedItem2 instanceof TL_feed.TL_feedItemInterestCategories) && i == 0 && !this.s && !W0(y08Var)) {
                        y08Var.a.add(feedItem2);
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
            if (feedPosition != null && d1(feedPosition, y08Var.J)) {
                y08Var.J = tL_feedMessages.read_max_position;
            }
            i2 = tL_feedMessages.messages.size();
            ArrayList<TLRPC.Message> arrayList5 = tL_feedMessages.messages;
            int size4 = arrayList5.size();
            int i11 = 0;
            i3 = 0;
            while (i11 < size4) {
                TLRPC.Message message5 = arrayList5.get(i11);
                i11++;
                if (p0(y08Var, message5, -1)) {
                    i3++;
                }
            }
            TL_feed.FeedPosition feedPosition2 = tL_feedMessages.min_position;
            if (feedPosition2 != null) {
                y08Var.I = feedPosition2;
            } else if (!tL_feedMessages.messages.isEmpty()) {
                TLRPC.Message message6 = (TLRPC.Message) y50.g(1, tL_feedMessages.messages);
                TL_feed.FeedPosition feedPosition3 = new TL_feed.FeedPosition();
                y08Var.I = feedPosition3;
                feedPosition3.date = message6.date;
                feedPosition3.peer = message6.peer_id;
                feedPosition3.id = message6.id;
            }
            z3 = false;
        } else {
            if (!(tLObject instanceof TL_feed.TL_feedMessagesNotModified)) {
                y08Var.w = true;
                y08Var.A = z;
                if (y08Var.C) {
                    y08Var.H = true;
                }
            }
            z3 = false;
            i2 = 0;
            i3 = 0;
        }
        y08Var.C = z3;
        if (!y08Var.w) {
            if (i != 2) {
                if (i == 0) {
                }
                y08Var.v = r1;
                if (i != 0 || i == 1) {
                    Q1(i);
                }
            }
            boolean z7 = true;
            y08Var.v = z7;
            if (i != 0) {
            }
            Q1(i);
        }
        boolean z8 = z6 & ((y08Var.w || y08Var.h == null) ? false : true);
        if (z8) {
            i4 = 0;
            y08Var.h.j3.O(false);
        } else {
            i4 = 0;
            g2(y08Var);
        }
        if (z2 && !y08Var.w && (x08Var3 = y08Var.h) != null) {
            x08Var3.B0(i4);
        }
        if (i == 0 && !y08Var.w && (z2 || z8)) {
            this.i0 = System.currentTimeMillis();
            pq7.v1(this.currentAccount).d4.edit().putLong("news_for_you_viewed", this.i0).remove("news_for_you_post").apply();
        }
        if (z8 && (x08Var2 = y08Var.h) != null) {
            x08Var2.getViewTreeObserver().addOnPreDrawListener(new jb(x08Var2, (byte) 6));
            x08Var2.invalidate();
        }
        if (!z2 || (r08Var = y08Var.j) == null) {
            b = 0;
        } else {
            b = 0;
            r08Var.setRefreshing(false);
        }
        if (i == 1 && (x08Var = y08Var.h) != null) {
            x08Var.post(new m08(this, y08Var, b));
        }
        if (i == 0) {
            if (z2 && !this.f && !W0(y08Var)) {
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
        x08 x08Var4 = y08Var.h;
        if (x08Var4 != null) {
            x08Var4.post(new b08(this, i, (byte) 3));
        }
    }

    public final void o1(y08 y08Var, int i, zs7 zs7Var) {
        if (this.h) {
            return;
        }
        y08Var.D = false;
        y08Var.E = true;
        if (zs7Var != null) {
            ArrayList arrayList = zs7Var.c;
            ArrayList arrayList2 = zs7Var.b;
            ArrayList arrayList3 = zs7Var.a;
            if (!arrayList2.isEmpty()) {
                getMessagesController().o4(arrayList2, true);
            }
            if (!arrayList.isEmpty()) {
                getMessagesController().h4(arrayList, true);
            }
            if (i == 0 && this.i0 == 0) {
                this.i0 = zs7Var.f;
            }
            boolean z = i == 0 && !arrayList3.isEmpty() && Math.max(0L, System.currentTimeMillis() - this.i0) >= 3600000;
            if (z && !y08Var.u) {
                y08Var.A = true;
            }
            if (y08Var.a.isEmpty() && !arrayList3.isEmpty() && !z) {
                int size = arrayList3.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList3.get(i2);
                    i2++;
                    p0(y08Var, (TLRPC.Message) obj, -1);
                }
                y08Var.I = zs7Var.d;
                y08Var.J = zs7Var.e;
                y08Var.u = true;
                x08 x08Var = y08Var.h;
                if (x08Var != null) {
                    x08Var.j3.O(false);
                    if (i == 0) {
                        x08 x08Var2 = this.b[0].h;
                        String string = pq7.v1(this.currentAccount).d4.getString("news_for_you_post", null);
                        if (x08Var2 != null) {
                            suc sucVar = x08Var2.j3;
                            if (string != null) {
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= sucVar.H.size()) {
                                        break;
                                    }
                                    htc G = sucVar.G(i3);
                                    if (G != null) {
                                        Object obj2 = G.H;
                                        if ((obj2 instanceof fi7) && string.equals(M1(((fi7) obj2).k))) {
                                            x08Var2.i3.g1(i3, pq7.v1(this.currentAccount).d4.getInt("news_for_you_offset", 0));
                                            break;
                                        }
                                    }
                                    i3++;
                                }
                            }
                        }
                    }
                    y08Var.h.post(new b08(this, i, (byte) 4));
                }
                A1(i);
                return;
            }
        }
        if (!y08Var.u) {
            y1(i, false);
        } else if (y08Var.G) {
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
        hx5 hx5Var = this.parentLayout;
        if (hx5Var == null || !((ActionBarLayout) hx5Var).w()) {
            a1();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        int i = 0;
        if (!super.onFragmentCreate()) {
            return false;
        }
        getNotificationCenter().b(this, j38.Q);
        byte b = 1;
        getNotificationCenter().b(this, 1);
        getNotificationCenter().b(this, j38.R);
        getNotificationCenter().b(this, j38.S);
        getNotificationCenter().b(this, j38.r);
        w1();
        this.k0 = u18.e(this.currentAccount).c ? 1 : 0;
        int i2 = this.currentAccount;
        ConnectionsManager.getInstance(i2).sendRequest(new TLMethod_feed_getSettings(), new az0(i2, (byte) 3));
        this.i0 = pq7.v1(this.currentAccount).d4.getLong("news_for_you_viewed", 0L);
        while (true) {
            ti4[] ti4VarArr = this.c0;
            if (i >= ti4VarArr.length) {
                break;
            }
            ti4VarArr[i] = new ti4(this.currentAccount, i == 2 ? "search" : i == 1 ? "added" : "feed");
            i++;
        }
        cn.h3(this.d0, 100L);
        String i3 = ui4.i(this.currentAccount);
        if (i3 != null) {
            ui4.e.postRunnable(new pz2(i3, b));
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        HashMap hashMap = this.F0;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            getFileLoader().f(((b18) it.next()).b);
        }
        hashMap.clear();
        a1();
        this.h = true;
        cn.r(this.d0);
        ej4 ej4Var = this.e0;
        ej4Var.e &= ej4Var.d;
        ej4Var.b();
        for (ti4 ti4Var : this.c0) {
            ti4Var.a.b(false);
            ti4Var.a();
        }
        g9b g9bVar = this.Y.c;
        if (g9bVar != null) {
            g9bVar.d();
        }
        Iterator it2 = this.Z.values().iterator();
        while (it2.hasNext()) {
            g9b g9bVar2 = ((z08) it2.next()).c;
            if (g9bVar2 != null) {
                g9bVar2.d();
            }
        }
        Iterator it3 = this.a0.values().iterator();
        while (it3.hasNext()) {
            g9b g9bVar3 = ((z08) it3.next()).c;
            if (g9bVar3 != null) {
                g9bVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.O1;
        if (launchActivity != null) {
            launchActivity.j1.d.remove(this);
        }
        c08 c08Var = this.V;
        if (c08Var != null) {
            cn.r(c08Var);
        }
        getNotificationCenter().n(this, j38.Q);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, j38.R);
        getNotificationCenter().n(this, j38.S);
        getNotificationCenter().n(this, j38.r);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (y08 y08Var : this.b) {
            m08 m08Var = y08Var.K;
            if (m08Var != null) {
                cn.r(m08Var);
                y08Var.K.run();
            }
            y08Var.h = null;
            y08Var.i = null;
            y08Var.j = null;
            y08Var.k = null;
            y08Var.l = null;
            y08Var.m = null;
            y08Var.n = null;
            y08Var.o = null;
            y08Var.p = null;
            y08Var.q = null;
            y08Var.r = null;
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
        gu1 gu1Var;
        super.onResume();
        hx5 hx5Var = this.parentLayout;
        if (hx5Var == null || !((ActionBarLayout) hx5Var).w()) {
            a1();
        }
        C0();
        if (!this.g0 || (gu1Var = this.x) == null) {
            return;
        }
        A1(gu1Var.getCurrentPosition());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            hb5 hb5Var = this.a;
            if (hb5Var != null) {
                hb5Var.a(getThemedColor(l8c.X5));
            }
            tp3 tp3Var = this.H;
            if (tp3Var != null) {
                tp3Var.updateColors();
            }
            getThemedColor(l8c.h6);
            for (int i = 0; i < 2; i++) {
                y08 y08Var = this.b[i];
                int i2 = l8c.Bi;
                int themedColor = getThemedColor(i2);
                TextView textView = y08Var.o;
                if (textView != null) {
                    textView.setTextColor(themedColor);
                }
                ImageView imageView = y08Var.n;
                if (imageView != null) {
                    imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                }
                LinearLayout linearLayout = y08Var.m;
                if (linearLayout != null) {
                    int M = cn.M(19.0f);
                    int themedColor2 = getThemedColor(l8c.xi);
                    int q1 = l8c.q1(0.18f, getThemedColor(i2));
                    linearLayout.setBackground(l8c.h0(M, M, M, M, themedColor2, q1, q1));
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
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

    public final boolean p0(y08 y08Var, TLRPC.Message message, int i) {
        int i2 = 0;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = fi7.E0(message) + ":" + message.id;
            HashSet hashSet = y08Var.b;
            ArrayList arrayList = y08Var.a;
            if (hashSet.add(str)) {
                fi7 fi7Var = new fi7(this.currentAccount, message, false, false);
                byte b = 1;
                if (y08Var == this.b[2]) {
                    fi7Var.Y5(this.U, true);
                }
                HashMap hashMap = y08Var.e;
                String M1 = M1(message);
                int i3 = message.id;
                Integer num = (Integer) hashMap.get(M1);
                if (num == null || i3 < num.intValue()) {
                    hashMap.put(M1, Integer.valueOf(i3));
                }
                if (message.grouped_id != 0) {
                    long E0 = fi7.E0(fi7Var.k);
                    long j = fi7Var.k.grouped_id;
                    while (true) {
                        IdentityHashMap identityHashMap = y08Var.c;
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        if (obj instanceof fi7) {
                            fi7 fi7Var2 = (fi7) obj;
                            TLRPC.Message message2 = fi7Var2.k;
                            if (message2.grouped_id == j && fi7.E0(message2) == E0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(fi7Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = yz6.r(fi7Var2);
                                }
                                arrayList2.add(fi7Var);
                                Collections.sort(arrayList2, new wv7(b));
                                if (!TextUtils.isEmpty(fi7Var2.k.message) || TextUtils.isEmpty(fi7Var.k.message)) {
                                    fi7Var = fi7Var2;
                                } else {
                                    identityHashMap.remove(fi7Var2);
                                    arrayList.set(i2, fi7Var);
                                }
                                identityHashMap.put(fi7Var, arrayList2);
                                return true;
                            }
                        }
                        i2++;
                    }
                }
                if (i < 0) {
                    arrayList.add(fi7Var);
                    return true;
                }
                arrayList.add(i, fi7Var);
                return true;
            }
        }
        return false;
    }

    public final /* synthetic */ yh4 p1(Context context, boolean z) {
        return new yh4(this.resourceProvider, context, !z);
    }

    @Override // opd
    public final void q(rqd rqdVar) {
        int i = rqdVar.a.f(8).d;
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
            TL_feed.TL_interestCategories f = u18.f(i);
            if (f != null) {
                f.selected = new ArrayList<>(arrayList);
                u18.e(i).r(i);
            }
            this.s = true;
            y08[] y08VarArr = this.b;
            for (int size = y08VarArr[0].a.size() - 1; size >= 0; size--) {
                if (y08VarArr[0].a.get(size) instanceof TL_feed.TL_feedItemInterestCategories) {
                    y08VarArr[0].a.remove(size);
                }
            }
            g2(y08VarArr[0]);
            w51 Q = d61.b0(this).Q(R.raw.contact_check, 36, xo6.M0(2131747863, null));
            a51 a51Var = Q.e;
            Q.l = true;
            a51Var.pillStyle = true;
            a51Var.f();
            if (a51Var instanceof d51) {
                int themedColor = getThemedColor(l8c.qj);
                ((d51) a51Var).a.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, Color.red(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.green(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.blue(themedColor), 0.33333334f, 0.33333334f, 0.33333334f, 0.0f, 0.0f}));
            }
            Q.j();
        } else {
            xyb.v(null, 2131747864, d61.b0(this), null);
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
        if (!pq7.v1(i).d4.getBoolean("news_src_archive_answered", false)) {
            pq7.v1(i).d4.edit().putBoolean("news_src_archive_answered", true).apply();
        }
        u18 e = u18.e(i);
        e.a = z;
        e.q(i);
        if (b2() != 2) {
            this.n0 = (byte) 1;
        }
        this.r0 = false;
        g2(this.b[1]);
        u18.l(this.currentAccount, new d08(this, b));
    }

    public final void r1() {
        iq5.V0(getParentActivity(), this, this.resourceProvider, null);
    }

    public final void s0(boolean z) {
        if (this.v0) {
            return;
        }
        if (z) {
            u18.o(this.currentAccount, this.w0);
        }
        int i = this.currentAccount;
        byte b = 0;
        if (!pq7.v1(i).d4.getBoolean("news_tr_answered", false)) {
            pq7.v1(i).d4.edit().putBoolean("news_tr_answered", true).apply();
        }
        u18 e = u18.e(i);
        e.d = z;
        e.q(i);
        this.v0 = true;
        g2(this.b[0]);
        h2(true);
        if (z) {
            u18.k(this.currentAccount, new d08(this, b));
        } else {
            cn.h3(new c08(this, (byte) 4), 420L);
        }
        u0();
    }

    public final void s1(g76 g76Var, d18 d18Var) {
        g76Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = d18Var.b;
            d61 b0 = d61.b0(this);
            h8c h8cVar = this.resourceProvider;
            c08 c08Var = new c08(this, (byte) 6);
            l08 l08Var = new l08(this, d18Var, (byte) 3);
            int i2 = gt9.u1;
            if (parentActivity == null) {
                return;
            }
            TLMethod_messages_reportSponsoredMessage tLMethod_messages_reportSponsoredMessage = new TLMethod_messages_reportSponsoredMessage();
            byte[] bArr = tL_sponsoredMessage.random_id;
            tLMethod_messages_reportSponsoredMessage.random_id = bArr;
            tLMethod_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_reportSponsoredMessage, new md5(parentActivity, h8cVar, 0L, bArr, l08Var, b0, c08Var, i));
        }
    }

    public final void t0(int i) {
        View m;
        float Z0;
        u08 u08Var = this.b0[i];
        x08 x08Var = this.b[i].h;
        if (u08Var == null || x08Var == null || (m = x08Var.i3.m(u08Var.e)) == null) {
            return;
        }
        boolean z = u08Var.h;
        z08 z08Var = this.Y;
        if (z) {
            float Z02 = Z0(m, -1.0f);
            float f = u08Var.i - (u08Var.j * Z02);
            float f2 = u08Var.k;
            float max = f2 >= 1.0f ? 0.0f : Math.max(0.0f, Math.min(1.0f, (z08Var.a - f2) / (1.0f - f2)));
            float f3 = u08Var.n;
            float f4 = 1.0f - max;
            Z0 = f3 - (Math.max(0.0f, f3 - u08Var.l) * f4);
            float f5 = u08Var.o;
            float max2 = (Math.max(0.0f, u08Var.m - f5) * f4) + f5;
            if (f + Z02 > max2) {
                f = max2 - Z02;
            }
            if (f >= Z0) {
                Z0 = f;
            }
        } else {
            if (!u08Var.d) {
                u08Var.b = Math.round(r2) - ((u08Var.f + u08Var.g) - (Z0(m, z08Var.b) / 2.0f));
                u08Var.d = true;
            }
            Z0 = ((u08Var.f + u08Var.g) - (Z0(m, -1.0f) / 2.0f)) + u08Var.b;
        }
        u08Var.a = Z0;
        u08Var.c = true;
        x08Var.i3.g1(u08Var.e, Math.round(Z0) - x08Var.getPaddingTop());
    }

    public final /* synthetic */ void t1() {
        if (this.v0) {
            return;
        }
        this.u0 = true;
        HashSet hashSet = this.w0;
        hashSet.clear();
        HashSet g = u18.g(this.currentAccount);
        if (g == null) {
            g = u18.c(this.currentAccount);
        }
        hashSet.addAll(g);
        hashSet.remove(j28.l(this.currentAccount));
        g2(this.b[0]);
        h2(true);
    }

    public final void u0() {
        for (y08 y08Var : this.b) {
            if (y08Var.h != null) {
                for (int i = 0; i < y08Var.h.getChildCount(); i++) {
                    View childAt = y08Var.h.getChildAt(i);
                    if (childAt instanceof xh4) {
                        ((xh4) childAt).D(true);
                    }
                }
            }
        }
        e2(0);
    }

    public final void u1(String str) {
        if (str.equals(j28.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.w0;
        if (equals) {
            ejf.b(this, mi4.S, j28.l(this.currentAccount), new HashSet(hashSet), null, new d08(this, (byte) 6));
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

    public final /* synthetic */ void v1() {
        this.glassEngine.g();
    }

    public final void w1() {
        if (this.h || pq7.v1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false)) {
            return;
        }
        pq7 messagesController = getMessagesController();
        if (messagesController.Y1.get(1) || messagesController.X0(1).size() >= 1000) {
            return;
        }
        boolean z = messagesController.Z1.get(1);
        boolean z2 = !z;
        if (z && messagesController.a2.get(1)) {
            return;
        }
        messagesController.h3(1, -1, 100, z2, null);
    }

    public final void x0(xi4 xi4Var, boolean z, String str) {
        this.e0.a(xi4Var, z, PhotoViewer.D0() && PhotoViewer.r0().W0());
        ui4.c(this.currentAccount, xi4Var, str);
    }

    public final void x1() {
        if (this.n || this.h) {
            return;
        }
        this.n = true;
        this.r = false;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new TLMethod_feed_getInterestCategories(), new g08(this, (byte) 0)), this.classGuid);
    }

    @Override // rw6
    public final void y() {
        int currentPosition;
        if (this.R) {
            currentPosition = 2;
        } else {
            gu1 gu1Var = this.x;
            currentPosition = gu1Var != null ? gu1Var.getCurrentPosition() : -1;
        }
        if (currentPosition >= 0) {
            y08[] y08VarArr = this.b;
            if (y08VarArr[currentPosition].h != null) {
                if (currentPosition == 1 && y08VarArr[1].H) {
                    E1(1);
                } else {
                    S1(currentPosition);
                }
            }
        }
    }

    public final void y0(ArrayList arrayList, ArrayList arrayList2) {
        getMessagesController().o4(arrayList, false);
        getMessagesController().h4(arrayList2, false);
        getMessagesStorage().q1(arrayList, arrayList2, true, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y1(int i, boolean z) {
        TLMethod_feed_getForYou tLMethod_feed_getForYou;
        r08 r08Var;
        y08 y08Var = this.b[i];
        if (this.h) {
            return;
        }
        if (y08Var.t) {
            y08Var.x |= z;
            return;
        }
        if (z || !y08Var.v) {
            if (i == 2) {
                if (TextUtils.isEmpty(this.U)) {
                    return;
                }
                if (!z && (this.V != null || !y08Var.u)) {
                    return;
                }
            }
            String str = this.U;
            y08Var.y = z;
            y08Var.z = z;
            if (z) {
                y08Var.f.clear();
                y08Var.H = false;
                if (i == 0 || i == 1) {
                    j2(i, true);
                }
            }
            if (z && (r08Var = y08Var.j) != null) {
                r08Var.setRefreshing(true);
            }
            y08Var.t = true;
            y08Var.B = false;
            y08Var.w = false;
            g2(y08Var);
            if (z) {
                P1(i);
            }
            boolean z2 = i == 0 && y08Var.A;
            if (i == 0 || i == 2) {
                TLMethod_feed_getForYou tLMethod_feed_getForYou2 = new TLMethod_feed_getForYou();
                tLMethod_feed_getForYou2.limit = 30;
                if (i == 2) {
                    tLMethod_feed_getForYou2.query = str;
                }
                tLMethod_feed_getForYou2.refresh = z2;
                y08Var.A = false;
                tLMethod_feed_getForYou = tLMethod_feed_getForYou2;
            } else {
                TLMethod_feed_getFeed tLMethod_feed_getFeed = new TLMethod_feed_getFeed();
                tLMethod_feed_getFeed.limit = 30;
                tLMethod_feed_getFeed.offset_position = z ? null : y08Var.I;
                tLMethod_feed_getForYou = tLMethod_feed_getFeed;
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_feed_getForYou, new ph1(this, y08Var, i, z2, str, z)), this.classGuid);
        }
    }

    public final void z0(int i) {
        this.G0[i] = -1;
        y08 y08Var = this.b[i];
        Iterator it = this.F0.entrySet().iterator();
        while (it.hasNext()) {
            b18 b18Var = (b18) ((Map.Entry) it.next()).getValue();
            if (b18Var.c == i) {
                ArrayList arrayList = y08Var.a;
                fi7 fi7Var = b18Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        i2 = -1;
                        break;
                    } else if (arrayList.get(i2) == fi7Var) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(b18Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void z1(y08 y08Var) {
        x08 x08Var;
        int i;
        int i2;
        if (this.h || (x08Var = y08Var.h) == null) {
            return;
        }
        int K0 = x08Var.i3.K0();
        int M0 = y08Var.h.i3.M0();
        if (K0 >= 0) {
            TLRPC.Message message = null;
            while (K0 <= M0) {
                htc G = y08Var.h.j3.G(K0);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof fi7) {
                        TLRPC.Message message2 = ((fi7) obj).k;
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
                if (d1(feedPosition, y08Var.J)) {
                    y08Var.J = feedPosition;
                    et7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.b(new vn7(messagesStorage, y08Var.I, y08Var.J, (byte) 9));
                    byte b = 1;
                    j2(1, true);
                    m08 m08Var = y08Var.K;
                    if (m08Var != null) {
                        cn.r(m08Var);
                    }
                    m08 m08Var2 = new m08(this, y08Var, b);
                    y08Var.K = m08Var2;
                    cn.h3(m08Var2, 500L);
                }
            }
        }
    }

    @Override // opd
    public final void z() {
    }
}
