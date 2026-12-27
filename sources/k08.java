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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class k08 extends e implements iw6, m28, e7f {
    public static final ni4 K0 = new ni4(null, 0, null);
    public qi9 A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public int E0;
    public ls5 F0;
    public final HashMap G0;
    public lp3 H;
    public final int[] H0;
    public float I;
    public wb I0;
    public ValueAnimator J;
    public go0 J0;
    public int K;
    public l69 L;
    public y71 M;
    public Boolean N;
    public a08 O;
    public v3b P;
    public boolean Q;
    public boolean R;
    public int S;
    public int T;
    public String U;
    public kz7 V;
    public u3b W;
    public boolean X;
    public final h08 Y;
    public final HashMap Z;
    public ab5 a;
    public final HashMap a0;
    public final g08[] b;
    public final c08[] b0;
    public final ArrayList c;
    public final li4[] c0;
    public final HashSet d;
    public final kz7 d0;
    public final HashSet e;
    public final wi4 e0;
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
    public boolean t0;
    public final q18 u0;
    public boolean v0;
    public int w;
    public boolean w0;
    public yt1 x;
    public final HashSet x0;
    public yz7 y;
    public final m08[] y0;
    public qi9 z0;

    public k08() {
        super(null);
        byte b = 1;
        this.b = new g08[]{new g08(), new g08(), new g08()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.w = pwa.S0;
        this.U = "";
        boolean z = wp7.g1().getBoolean("news_expanded", false);
        this.X = z;
        float f = z ? 1.0f : 0.0f;
        this.Y = new h08(this, f, f);
        this.Z = new HashMap();
        this.a0 = new HashMap();
        this.b0 = new c08[3];
        this.c0 = new li4[3];
        this.d0 = new kz7(this, (byte) 12);
        this.e0 = new wi4(new av3((byte) 28), new gg3(mi4.i(this.currentAccount), b));
        this.h0 = -1;
        this.o0 = new HashSet();
        this.p0 = new HashSet();
        this.q0 = 1;
        this.u0 = new q18(this.currentAccount, new lz7(this, (byte) 5));
        this.x0 = new HashSet();
        this.y0 = new m08[2];
        this.B0 = -1;
        this.E0 = -1;
        this.G0 = new HashMap();
        this.H0 = new int[]{-1, -1, -1};
    }

    public static String I1(int i, hh7 hh7Var) {
        return i + "_" + hh7.E0(hh7Var.k) + "_" + hh7Var.i1();
    }

    public static String M1(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(hh7.E0(message));
        sb.append(":");
        if (message.grouped_id != 0) {
            valueOf = "g" + message.grouped_id;
        } else {
            valueOf = Integer.valueOf(message.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static String N1(g08 g08Var, int i) {
        ArrayList arrayList = g08Var.a;
        HashSet hashSet = g08Var.b;
        hh7 hh7Var = (hh7) arrayList.remove(i);
        ArrayList arrayList2 = (ArrayList) g08Var.c.remove(hh7Var);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                hh7 hh7Var2 = (hh7) obj;
                if (hh7Var2 != null && hh7Var2.k != null) {
                    hashSet.remove(hh7.E0(hh7Var2.k) + ":" + hh7Var2.k.id);
                }
            }
        } else {
            hashSet.remove(hh7.E0(hh7Var.k) + ":" + hh7Var.k.id);
        }
        String M1 = M1(hh7Var.k);
        g08Var.d.remove(M1);
        g08Var.e.remove(M1);
        return M1;
    }

    public static boolean W0(g08 g08Var) {
        ArrayList arrayList = g08Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof x1c) {
                return true;
            }
        }
        return false;
    }

    public static boolean X0(g08 g08Var) {
        ArrayList arrayList = g08Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof hh7) {
                return true;
            }
        }
        return false;
    }

    public static float Z0(View view, float f) {
        int height;
        if (view instanceof ph4) {
            ph4 ph4Var = (ph4) view;
            if (f < 0.0f) {
                f = ph4Var.getProgress();
            }
            height = an.Y1(Math.max(0.0f, Math.min(1.0f, f)), ph4Var.k0, ph4Var.l0);
        } else {
            if (view instanceof yg4) {
                yg4 yg4Var = (yg4) view;
                if (f < 0.0f) {
                    f = yg4Var.getProgress();
                }
                return (1.0f - yg4Var.j0) * an.Y1(Math.max(0.0f, Math.min(1.0f, f)), yg4Var.V.p, yg4Var.W.p);
            }
            height = view.getHeight();
        }
        return height;
    }

    public static boolean d1(a2c a2cVar, a2c a2cVar2) {
        int i;
        int i2;
        if (a2cVar2 == null || (i = a2cVar.date) > (i2 = a2cVar2.date)) {
            return true;
        }
        return i == i2 && a2cVar.id > a2cVar2.id;
    }

    public static void f2(g08 g08Var) {
        ArrayList arrayList = g08Var.a;
        int i = 0;
        int i2 = 0;
        while (i < arrayList.size()) {
            if ((arrayList.get(i) instanceof hh7) && (i2 = i2 + 1) > 300) {
                N1(g08Var, i);
                i--;
            }
            i++;
        }
    }

    public static void p0(ci4 ci4Var, int i, HashSet hashSet) {
        ArrayList arrayList = ci4Var.i;
        String l = q18.l(i);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(l);
        String l2 = q18.l(i);
        ArrayList arrayList3 = new ArrayList();
        ArrayList o = z7e.o(l2);
        int size = o.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = o.get(i3);
            i3++;
            String i4 = q18.i(((r7e) obj).a);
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
            String H0 = o6e.H0(str3);
            if (H0 == null) {
                H0 = str3;
            }
            arrayList.add(new ai4(H0, str3, null));
            if (str3.equals(l) || hashSet.contains(str3)) {
                ci4Var.j.add(str3);
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(oo6.M0(2131747830, null).concat(" ￼"));
        gr2 gr2Var = new gr2(R.drawable.news_chevron_down, 2);
        gr2Var.c(an.M(12.0f));
        spannableStringBuilder.setSpan(gr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        arrayList.add(new ai4(spannableStringBuilder, "more", null));
    }

    public static void r0(ViewGroup viewGroup, boolean z) {
        viewGroup.animate().cancel();
        if (z) {
            viewGroup.setVisibility(0);
        }
        viewGroup.animate().alpha(z ? 1.0f : 0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(c93.h).withEndAction(z ? null : new o47(viewGroup, (byte) 22)).start();
    }

    public static void w0(g08 g08Var, List list, ni4 ni4Var) {
        HashMap hashMap = g08Var.d;
        if (ni4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(M1(message))) {
                    hashMap.put(M1(message), ni4Var);
                }
            }
        }
    }

    public final c08 A0(int i) {
        int U;
        f08 f08Var = this.b[i].h;
        if (f08Var == null || f08Var.getChildCount() == 0 || !f08Var.canScrollVertically(-1)) {
            return null;
        }
        float height = (f08Var.getHeight() - f08Var.getPaddingBottom()) / 2.0f;
        for (int i2 = 0; i2 < f08Var.getChildCount(); i2++) {
            View childAt = f08Var.getChildAt(i2);
            if (childAt.getTop() <= height && childAt.getBottom() >= height && (U = RecyclerView.U(childAt)) != -1) {
                c08 c08Var = new c08();
                c08Var.e = U;
                c08Var.f = height;
                c08Var.g = ((childAt.getBottom() + childAt.getTop()) / 2.0f) - height;
                return c08Var;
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
            g08[] g08VarArr = this.b;
            g08 g08Var = g08VarArr[1];
            if (!g08Var.E) {
                g08Var.G = true;
                return;
            }
            g08Var.G = false;
            if (!X0(g08Var) || g08Var.t || g08Var.F) {
                return;
            }
            g08 g08Var2 = g08VarArr[1];
            g08Var2.F = true;
            s0d s0dVar = new s0d();
            s0dVar.limit = 30;
            s0dVar.offset_position = null;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(s0dVar, new tn7(this, g08Var2, (byte) 2)), this.classGuid);
        }
    }

    public final void B0(int i, hh7 hh7Var) {
        String j;
        String str;
        TLRPC.Message message;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        q18 q18Var = this.u0;
        if (i != 0 || hh7Var == null || q18Var.k(hh7Var.k) != 2 || (j = q18Var.j(hh7Var.k)) == null || "?".equals(j)) {
            return;
        }
        z7e z7eVar = getMessagesController().o4;
        String l = q18.l(this.currentAccount);
        z7eVar.getClass();
        StringBuilder sb = new StringBuilder("opened ");
        if (hh7Var == null) {
            str = null;
        } else {
            str = hh7.E0(hh7Var.k) + "_" + hh7Var.i1();
        }
        cz6.w(sb, str, " ", j, ">");
        sb.append(l);
        sb.append(" text=");
        sb.append((hh7Var == null || hh7Var.k.translatedText == null) ? false : true);
        sb.append(" tlang=");
        sb.append(hh7Var != null ? hh7Var.k.translatedToLanguage : null);
        sb.append(" edit=");
        sb.append(hh7Var == null ? 0 : hh7Var.k.edit_date);
        Log.d("NEWSTR", sb.toString());
        if (hh7Var == null || hh7Var.k == null || TextUtils.isEmpty(j) || TextUtils.isEmpty(l) || j.equals(l) || (tL_textWithEntities = (message = hh7Var.k).translatedText) == null || TextUtils.isEmpty(tL_textWithEntities.text) || !l.equals(message.translatedToLanguage)) {
            return;
        }
        long E0 = hh7.E0(hh7Var.k);
        s7e s7eVar = new s7e();
        s7eVar.a = message.edit_date;
        s7eVar.b = j;
        s7eVar.c = l;
        s7eVar.d = message.translatedText;
        synchronized (z7eVar.w) {
            z7eVar.w.put(E0 + "_" + message.id, s7eVar);
        }
        Log.d("NEWSTR", "premium=" + z7eVar.getUserConfig().p() + " chatTr=" + z7eVar.s() + " avail=" + z7eVar.w(E0) + " hasSetting=" + z7eVar.a.indexOfKey(E0) + " hidden=" + z7eVar.A(E0) + " restricted=" + z7eVar.x(j) + " chatTo=" + z7eVar.m(E0));
        wp7 messagesController = z7eVar.getMessagesController();
        if ((messagesController.getUserConfig().p() || messagesController.r4.v0.f) && z7eVar.s() && !z7eVar.A(E0) && !z7eVar.x(j)) {
            boolean C = z7eVar.C(E0);
            z7eVar.x.add(Long.valueOf(E0));
            if (z7eVar.a.indexOfKey(E0) >= 0) {
                if (C || !z7eVar.C(E0)) {
                    return;
                }
                q28.f(z7eVar.currentAccount).k(q28.R1, Long.valueOf(E0), Boolean.TRUE);
                return;
            }
            synchronized (z7eVar) {
                z7eVar.b.add(Long.valueOf(E0));
                z7eVar.e.put(Long.valueOf(E0), j);
                if (!l.equals(z7eVar.m(E0))) {
                    z7eVar.d.put(Long.valueOf(E0), l);
                }
                z7eVar.a.put(E0, Boolean.TRUE);
            }
            z7eVar.J();
            ArrayList arrayList = (ArrayList) z7eVar.n.X.f(E0);
            if (arrayList != null) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    hh7 hh7Var2 = (hh7) obj;
                    if (hh7Var2 != null && z7eVar.a(hh7Var2.k) && hh7Var2.u6(false)) {
                        q28.f(z7eVar.currentAccount).k(2, 0);
                    }
                }
            }
            q28.f(z7eVar.currentAccount).k(q28.R1, Long.valueOf(E0), Boolean.TRUE);
        }
    }

    public final void B1() {
        int i = 0;
        g08 g08Var = this.b[0];
        while (true) {
            f08 f08Var = g08Var.h;
            if (f08Var == null || i >= f08Var.getChildCount()) {
                return;
            }
            View childAt = g08Var.h.getChildAt(i);
            if (childAt instanceof ph4) {
                ph4 ph4Var = (ph4) childAt;
                if (ph4Var.getMessage() != null) {
                    g08Var.g.add(M1(ph4Var.getMessage().k));
                }
            }
            i++;
        }
    }

    public final void C0() {
        int i = this.w;
        int i2 = pwa.S0;
        if (i != i2) {
            this.w = i2;
            for (g08 g08Var : this.b) {
                f08 f08Var = g08Var.h;
                if (f08Var != null) {
                    f08Var.getRecycledViewPool().a();
                    for (int i3 = 0; i3 < g08Var.h.getChildCount(); i3++) {
                        View childAt = g08Var.h.getChildAt(i3);
                        if (childAt instanceof ph4) {
                            ph4 ph4Var = (ph4) childAt;
                            if (ph4Var.J0 != pwa.S0) {
                                hh7 hh7Var = ph4Var.U;
                                if (hh7Var != null) {
                                    ph4Var.x(hh7Var, ph4Var.V);
                                } else {
                                    ph4Var.a();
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
        h08 h08Var = this.Y;
        if (h08Var.b()) {
            return;
        }
        Iterator it = this.Z.values().iterator();
        boolean z = false;
        while (it.hasNext()) {
            h08 h08Var2 = (h08) it.next();
            if (h08Var2.b()) {
                z = true;
            } else if (h08Var2.b == h08Var.b) {
                it.remove();
            }
        }
        Iterator it2 = this.a0.values().iterator();
        while (it2.hasNext()) {
            z |= ((h08) it2.next()).b();
        }
        if (z) {
            return;
        }
        Arrays.fill(this.b0, (Object) null);
        g08[] g08VarArr = this.b;
        for (g08 g08Var : g08VarArr) {
            f08 f08Var = g08Var.h;
            if (g09.B(f08Var)) {
                int i = f08.G3;
                f08Var.U1();
            }
        }
        for (int i2 = 0; i2 < g08VarArr.length; i2++) {
            J1(i2);
            H1(i2);
        }
    }

    public final void D0(int i) {
        g08 g08Var = this.b[i];
        g08Var.a.clear();
        g08Var.b.clear();
        g08Var.c.clear();
        g08Var.d.clear();
        g08Var.e.clear();
        g08Var.g.clear();
        g08Var.q = null;
        g08Var.s = Utilities.b.nextInt(3);
        g08Var.I = null;
        g08Var.v = false;
        g08Var.L.clear();
        m08 o0 = o0(i);
        if (o0 != null) {
            o0.d.clear();
        }
    }

    public final void D1() {
        int i = 0;
        while (true) {
            g08[] g08VarArr = this.b;
            if (i >= g08VarArr.length) {
                return;
            }
            f08 f08Var = g08VarArr[i].h;
            if (f08Var != null) {
                for (int i2 = 0; i2 < f08Var.getChildCount(); i2++) {
                    View childAt = f08Var.getChildAt(i2);
                    if (childAt instanceof ph4) {
                        ((ph4) childAt).B();
                    } else if (childAt instanceof yg4) {
                        ((yg4) childAt).p();
                    }
                }
                u0(i);
            }
            i++;
        }
    }

    @Override // iw6
    public final eb5 E() {
        return getBaseSimpleGlass().f();
    }

    public final void E0() {
        lp3 lp3Var = this.H;
        if (lp3Var == null || !this.Q) {
            return;
        }
        lp3Var.post(new o47(lp3Var, (byte) 24));
        this.H.r.getText().clear();
        an.x1(this.H.r);
        this.H.r.clearFocus();
        this.H.setCloseButtonVisible(false);
        Y1(false);
    }

    public final void E1(int i) {
        if (i == 0 || i == 1) {
            g08 g08Var = this.b[i];
            if (!g08Var.H) {
                g08Var.f.clear();
                j2(i, true);
                S1(i);
            } else {
                g08Var.A = i == 0;
                g08Var.C = true;
                g08Var.H = false;
                j2(i, true);
                y1(i, true);
            }
        }
    }

    public final void F0(String str) {
        if (an.g(str)) {
            w51.b0(this).i(oo6.M0(2131743643, null)).j();
        }
    }

    public final void F1(l08 l08Var) {
        m08 m08Var;
        if (TextUtils.isEmpty(l08Var.f) || getParentActivity() == null) {
            return;
        }
        m08[] m08VarArr = this.y0;
        int length = m08VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                m08Var = null;
                break;
            }
            m08Var = m08VarArr[i];
            if (m08Var != null && (m08Var.d.contains(l08Var) || m08Var.c.contains(l08Var))) {
                break;
            } else {
                i++;
            }
        }
        if (m08Var != null) {
            m2d m2dVar = new m2d();
            m2dVar.random_id = l08Var.b.random_id;
            m2dVar.media = false;
            ConnectionsManager.getInstance(m08Var.a).sendRequest(m2dVar, null);
        }
        f31.t(getParentActivity(), Uri.parse(l08Var.f), true, false, false, null, null, false, getMessagesController().r4.Q2.f, false, false);
    }

    public final FrameLayout G0(Context context, int i) {
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(an.M(24.0f), an.M(24.0f), an.M(24.0f), an.M(24.0f));
        frameLayout.addView(linearLayout, hyg.e(-1, -2, 17));
        vg0 vg0Var = new vg0(context);
        linearLayout.addView(vg0Var, hyg.r(q28.N1, q28.N1, 1));
        c57.e0(this.currentAccount).g2(vg0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        textView.setText(oo6.M0(i == 1 ? 2131747878 : i == 2 ? 2131747879 : 2131747880, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(an.o());
        hrd.X(textView, fqd.A6, getResourceProvider());
        textView.setGravity(17);
        TextView l = dd9.l(linearLayout, textView, hyg.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        l.setText(oo6.M0(i == 1 ? 2131747881 : i == 2 ? 2131747882 : 2131747883, null));
        l.setTextSize(14.0f);
        hrd.X(l, fqd.s6, getResourceProvider());
        l.setGravity(17);
        linearLayout.addView(l, hyg.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final void G1() {
        g08 g08Var = this.b[0];
        if (g08Var.E && !g08Var.y && X0(g08Var)) {
            long max = Math.max(0L, System.currentTimeMillis() - this.i0);
            if (max >= 600000) {
                if (max < 3600000) {
                    g08Var.H = true;
                    j2(0, true);
                    return;
                }
                D0(0);
                g08Var.u = false;
                g08Var.w = false;
                g08Var.H = false;
                g08Var.A = true;
                g08Var.B = g08Var.t;
                this.b0[0] = null;
                f08 f08Var = g08Var.h;
                if (f08Var != null) {
                    f08Var.I0();
                    g08Var.h.j3.O(false);
                    g08Var.h.B0(0);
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

    public final yk2 H0(Context context) {
        ti9 ti9Var = new ti9(context);
        ti9Var.f(R.raw.utyan_empty, q28.N1, q28.N1, null);
        ti9Var.d();
        TextView textView = new TextView(context);
        textView.setText(oo6.M0(2131745362, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(an.o());
        hrd.X(textView, fqd.A6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(oo6.M0(2131745369, null));
        textView2.setTextSize(14.0f);
        hrd.X(textView2, fqd.s6, getResourceProvider());
        textView2.setGravity(17);
        yk2 yk2Var = new yk2(context, textView, textView2, ti9Var);
        yk2Var.setOrientation(1);
        yk2Var.setGravity(17);
        yk2Var.setPadding(an.M(24.0f), an.M(12.0f), an.M(24.0f), an.M(12.0f));
        yk2Var.addView(ti9Var, hyg.t(q28.N1, q28.N1, 1, 0, 0, 0, 16));
        yk2Var.addView(textView, hyg.o(-1, -2));
        yk2Var.addView(textView2, hyg.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return yk2Var;
    }

    public final void H1(int i) {
        f08 f08Var;
        int height;
        int i2;
        int i3;
        m08 m08Var;
        View view;
        Integer num;
        m08 o0 = o0(i);
        g08 g08Var = this.b[i];
        if (o0 != null) {
            ArrayList arrayList = o0.d;
            ArrayList arrayList2 = o0.c;
            if (this.h) {
                return;
            }
            f08 f08Var2 = g08Var.h;
            HashMap hashMap = g08Var.L;
            if (f08Var2 == null || !g08Var.u) {
                return;
            }
            if ((g08Var.t && g08Var.y) || g08Var.w || c1() || (height = (f08Var = g08Var.h).getHeight()) <= 0) {
                return;
            }
            HashMap hashMap2 = new HashMap();
            for (int i4 = 0; i4 < f08Var.getChildCount(); i4++) {
                View childAt = f08Var.getChildAt(i4);
                if (childAt instanceof ph4) {
                    ph4 ph4Var = (ph4) childAt;
                    if (ph4Var.getMessage() != null) {
                        String M1 = M1(ph4Var.getMessage().k);
                        hashMap2.put(M1, childAt);
                        hashMap.put(M1, Integer.valueOf(childAt.getHeight()));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = g08Var.a;
            int size = arrayList4.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList4.get(i5);
                i5++;
                if (obj instanceof hh7) {
                    arrayList3.add(M1(((hh7) obj).k));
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
                l08 l08Var = arrayList.isEmpty() ? null : (l08) w50.g(i6, arrayList);
                int indexOf = l08Var == null ? -1 : arrayList3.indexOf(l08Var.i);
                if (l08Var == null) {
                    i2 = i6;
                    i3 = o0.e;
                } else {
                    if (indexOf < 0) {
                        break;
                    }
                    i2 = i6;
                    i3 = o0.f;
                }
                int i9 = i3 + indexOf;
                int size4 = (l08Var == null || !g08Var.v) ? arrayList3.size() : arrayList3.size() - 1;
                int i10 = indexOf + 1;
                float f2 = 0.0f;
                while (true) {
                    m08Var = o0;
                    if (i10 >= size4) {
                        break;
                    }
                    View view2 = (View) hashMap2.get(arrayList3.get(i10));
                    int i11 = (view2 != null || i10 <= i7) ? 0 : i2;
                    if (i11 != 0 && l08Var != null) {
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
                    if (i10 >= i9 && (l08Var == null || f2 >= (height << 1))) {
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
                    o0 = m08Var;
                }
                i10 = -1;
                if (i10 < 0 && l08Var == null && g08Var.v) {
                    i10 = Math.min(i9, arrayList3.size() - 1);
                }
                if (i10 < 0) {
                    break;
                }
                l08 l08Var2 = (l08) arrayList2.remove(0);
                l08Var2.i = (String) arrayList3.get(i10);
                arrayList.add(l08Var2);
                i6 = i2;
                i8 = i6;
                o0 = m08Var;
            }
            i2 = i6;
            if (i8 != 0) {
                g2(g08Var);
            }
            l08 l08Var3 = arrayList.isEmpty() ? null : (l08) w50.g(i2, arrayList);
            if (arrayList2.isEmpty()) {
                if (l08Var3 == null || (arrayList3.indexOf(l08Var3.i) <= i7 && !g08Var.v)) {
                    P1(i);
                }
            }
        }
    }

    public final f08 I0(Context context, int i) {
        g08 g08Var = this.b[i];
        f08 f08Var = new f08(this, context, i, new e((Object) this, i, (Object) g08Var, (Object) context, (byte) 7), new wg((Object) this, i, (Object) g08Var, (byte) 10), new qi((Object) this, i, (byte) 17));
        f08Var.setClipToPadding(false);
        f08Var.setPadding(0, R0(), 0, S0(i));
        f08Var.l(new b08(this, i, f08Var, g08Var));
        this.glassEngine.b(f08Var);
        return f08Var;
    }

    @Override // iw6
    public final void J() {
        C0();
        yt1 yt1Var = this.x;
        if (yt1Var != null) {
            A1(yt1Var.getCurrentPosition());
        }
    }

    public final void J0(Context context, int i) {
        g08 g08Var = this.b[i];
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        i08 i08Var = new i08(context);
        go0 go0Var = this.J0;
        go0 go0Var2 = go0Var;
        if (go0Var == null) {
            ab5 ab5Var = new ab5();
            this.a = ab5Var;
            ab5Var.a(getThemedColor(fqd.X5));
            go0 go0Var3 = new go0(ab5Var, ab5Var, ab5Var);
            this.J0 = go0Var3;
            go0Var2 = go0Var3;
        }
        eo0 c = go0Var2.c(i08Var, new xn0(fqd.X5, this.resourceProvider), false);
        c.r(an.M(8.0f));
        c.s(an.M(22.0f));
        i08Var.setBackground(c);
        i08Var.setPadding(an.M(11.0f), an.M(11.0f), an.M(11.0f), an.M(11.0f));
        y4h.b(i08Var, 0.02f, 1.2f);
        int i2 = fqd.Bi;
        int themedColor = getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(an.M(14.0f), 0, an.M(16.0f), 0);
        linearLayout.setDuplicateParentStateEnabled(true);
        int M = an.M(19.0f);
        int themedColor2 = getThemedColor(fqd.xi);
        int q1 = fqd.q1(0.18f, getThemedColor(i2));
        linearLayout.setBackground(fqd.h0(M, M, M, M, themedColor2, q1, q1));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.news_arrow_up);
        imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
        linearLayout.addView(imageView, hyg.r(16, 16, 16));
        TextView textView = new TextView(context);
        textView.setTextSize(14.0f);
        textView.setTypeface(an.o());
        textView.setSingleLine(true);
        textView.setTextColor(themedColor);
        textView.setText(oo6.M0(2131747865, null));
        linearLayout.addView(textView, hyg.t(-2, -2, 16, 5, 0, 0, 0));
        i08Var.addView(linearLayout, hyg.e(-2, -1, 17));
        i08Var.setOnClickListener(new v0(this, i, (byte) 14));
        i08Var.setVisibility(4);
        i08Var.setAlpha(0.0f);
        frameLayout.addView(i08Var, hyg.e(-2, -1, 17));
        g08Var.k = frameLayout;
        g08Var.l = i08Var;
        g08Var.m = linearLayout;
        g08Var.n = imageView;
        g08Var.o = textView;
        g08Var.p = Boolean.FALSE;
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
        kce kceVar;
        int M0;
        boolean z;
        int i2;
        ArrayList<hh7> arrayList;
        TLRPC.PhotoSize y;
        nh4 nh4Var;
        if (this.h || i < 0) {
            return;
        }
        g08[] g08VarArr = this.b;
        if (i < g08VarArr.length) {
            g08 g08Var = g08VarArr[i];
            f08 f08Var = g08Var.h;
            ArrayList arrayList2 = g08Var.a;
            if (f08Var == null || (kceVar = f08Var.j3) == null || arrayList2.isEmpty() || (M0 = f08Var.i3.M0()) < 0) {
                return;
            }
            int[] iArr = this.H0;
            if (M0 != iArr[i]) {
                iArr[i] = M0;
                while (true) {
                    z = false;
                    if (M0 < 0) {
                        break;
                    }
                    zae G = kceVar.G(M0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof hh7) {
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
                gk4 fileLoader = getFileLoader();
                int i4 = 0;
                while (i2 < arrayList2.size() && i4 < 6) {
                    Object obj2 = arrayList2.get(i2);
                    if (obj2 instanceof hh7) {
                        i4++;
                        hh7 hh7Var = (hh7) obj2;
                        ArrayList arrayList3 = (ArrayList) g08Var.c.get(hh7Var);
                        h08 h08Var = (h08) this.Z.get(I1(i, hh7Var));
                        if (h08Var == null) {
                            h08Var = this.Y;
                        }
                        boolean z2 = h08Var.a > 0.0f ? true : z;
                        if (arrayList3 != null) {
                            boolean isEmpty = arrayList3.isEmpty();
                            arrayList = arrayList3;
                        }
                        arrayList = Collections.singletonList(hh7Var);
                        ?? r9 = z;
                        for (hh7 hh7Var2 : arrayList) {
                            if (r9 < 3) {
                                int i5 = ph4.V0;
                                int b1 = z2 ? an.b1(z) : an.M(72.0f);
                                boolean z3 = !z2;
                                TLRPC.Photo s = ph4.s(hh7Var2);
                                g08 g08Var2 = g08Var;
                                if (s != null) {
                                    TLRPC.PhotoSize y2 = gk4.y(s.sizes, b1, z3, null, true);
                                    if (y2 != null && y2.location != null) {
                                        nh4Var = new nh4(mz5.i(y2, s), y2);
                                    }
                                    nh4Var = null;
                                } else {
                                    TLRPC.Document I0 = hh7Var2.I0();
                                    if (I0 != null && (y = gk4.y(I0.thumbs, b1, z3, null, true)) != null && y.location != null) {
                                        nh4Var = new nh4(mz5.c(y, I0), y);
                                    }
                                    nh4Var = null;
                                }
                                if (nh4Var == null) {
                                    g08Var = g08Var2;
                                } else {
                                    TLRPC.PhotoSize photoSize = nh4Var.b;
                                    int i6 = (r9 == true ? 1 : 0) + 1;
                                    String t = gk4.t(null, photoSize);
                                    if (!TextUtils.isEmpty(t)) {
                                        HashMap hashMap = this.G0;
                                        if (!hashMap.containsKey(t)) {
                                            fileLoader.getClass();
                                            if (!gk4.M(photoSize, "jpg", true, true).exists()) {
                                                hashMap.put(t, new j08(hh7Var, photoSize, i));
                                                fileLoader.Y(nh4Var.a, hh7Var2, "jpg", 0, 1);
                                            }
                                        }
                                    }
                                    g08Var = g08Var2;
                                    r9 = i6;
                                }
                                z = false;
                                r9 = r9;
                            }
                        }
                    }
                    i2++;
                    g08Var = g08Var;
                    z = false;
                }
            }
        }
    }

    public final void K0(String str) {
        HashSet g = b18.g(this.currentAccount);
        if (g == null) {
            g = new HashSet();
        }
        if (g.add(str)) {
            b18.o(this.currentAccount, g);
            b18.k(this.currentAccount, null);
        }
        v0();
        boolean[] zArr = new boolean[1];
        w51.b0(this).K(R.raw.msg_translate, o6e.A0(an.X2(oo6.a0(null, null, zArr[0] ? 2131754349 : 2131754348, o6e.G0(str, zArr, null)))), oo6.M0(2131745051, null), new kz7(this, (byte) 13)).j();
    }

    public final void K1(qx1 qx1Var, int i, hh7 hh7Var) {
        pi4 M0 = M0(i, hh7Var, "open_post", null);
        ni4 ni4Var = M0.f;
        if (ni4Var != null) {
            qx1Var.Rb = new k11(ni4Var, new int[]{M0.d}, hh7Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        qx1Var.Sb = M0;
    }

    public final String L0(int i, hh7 hh7Var) {
        String j;
        if (i == 0 && hh7Var != null && q18.f(this.currentAccount)) {
            TLRPC.Message message = hh7Var.k;
            q18 q18Var = this.u0;
            if (q18Var.k(message) != 0 && (j = q18Var.j(hh7Var.k)) != null && !"?".equals(j) && o6e.G0(j, null, null) != null) {
                return j;
            }
        }
        return null;
    }

    public final c8 L1(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, boolean z2, int i, String str, Runnable runnable) {
        c8 c8Var = new c8(0, this.resourceProvider, getParentActivity(), z, z2);
        c8Var.k(str, i, null);
        c8Var.setMinimumWidth(q28.p2);
        c8Var.setOnClickListener(new h46(this, runnable, (byte) 15));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        return c8Var;
    }

    public final pi4 M0(int i, hh7 hh7Var, String str, String str2) {
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-hh7.E0(hh7Var.k)));
        long E0 = hh7.E0(hh7Var.k);
        long j = (O0 == null || O0.min) ? 0L : O0.access_hash;
        g08[] g08VarArr = this.b;
        Integer num = (Integer) g08VarArr[i].e.get(M1(hh7Var.k));
        return new pi4(E0, j, num != null ? num.intValue() : hh7Var.i1(), str, str2, i == 2 ? "search" : i == 1 ? "added" : "feed", (ni4) g08VarArr[i].d.get(M1(hh7Var.k)), mi4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final LinearLayout N0(int i, Runnable runnable, Runnable runnable2) {
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(an.M(220.0f));
        linearLayout.setMinimumHeight(an.M(64.0f));
        int themedColor = getThemedColor(fqd.z8);
        int themedColor2 = getThemedColor(fqd.y8);
        int themedColor3 = getThemedColor(fqd.C5);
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
            linearLayout2.addView(imageView, hyg.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            textView.setText(oo6.M0(z ? 2131747870 : 2131747863, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, hyg.t(-2, -2, 1, 0, 3, 0, 0));
            float M = an.M(i);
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
            linearLayout2.setOnClickListener(new w03(z, runnable, runnable2, b));
            linearLayout.addView(linearLayout2, hyg.l(1.0f, 0, -1));
            i2++;
        }
    }

    public final void O0() {
        if (wp7.w1(this.currentAccount).d4.getBoolean("news_pinch_done", false)) {
            return;
        }
        wp7.w1(this.currentAccount).d4.edit().putBoolean("news_pinch_done", true).apply();
        this.C0 = true;
        this.D0 = this.Y.b > 0.5f;
        g08[] g08VarArr = this.b;
        g2(g08VarArr[0]);
        g2(g08VarArr[1]);
    }

    public final void O1(pi4 pi4Var) {
        this.e0.b();
        String i = mi4.i(this.currentAccount);
        if (i != null) {
            mi4.e.postRunnable(new gi4(i, pi4Var, (byte) 0));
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
            yt1 yt1Var = this.x;
            int currentPosition = yt1Var != null ? yt1Var.getCurrentPosition() : 0;
            if (currentPosition == 0) {
                if (!this.f) {
                    if (W0(this.b[0]) && !this.c.isEmpty()) {
                        HashSet hashSet = this.d;
                        if (!hashSet.isEmpty()) {
                        }
                    }
                    if (this.v0 && !this.w0) {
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
        m08 o0 = o0(i);
        if (o0 == null || this.h) {
            return;
        }
        int i2 = this.classGuid;
        jz7 jz7Var = new jz7(this, i, (byte) 1);
        if (o0.g || o0.h || !o0.c.isEmpty()) {
            return;
        }
        o0.g = true;
        w0d w0dVar = new w0d();
        w0dVar.for_you = o0.b;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(o0.a);
        int sendRequestTyped = connectionsManager.sendRequestTyped(w0dVar, new oc((byte) 0), new pm7(o0, jz7Var, (byte) 4));
        if (i2 != 0) {
            connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
        }
    }

    public final void Q0(int i, hh7 hh7Var, ArrayList arrayList) {
        String sb;
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-hh7.E0(hh7Var.k)));
        if (TextUtils.isEmpty(xg2.K(O0, false))) {
            sb = null;
        } else {
            String K = xg2.K(getMessagesController().O0(Long.valueOf(-hh7.E0(hh7Var.k))), false);
            String k = w50.k(new StringBuilder("https://"), getMessagesController().S2, "/");
            if (TextUtils.isEmpty(K)) {
                StringBuilder l = w50.l(k, "c/");
                l.append(-hh7.E0(hh7Var.k));
                l.append("/");
                l.append(hh7Var.i1());
                sb = l.toString();
            } else {
                StringBuilder p = g09.p(k, K, "/");
                p.append(hh7Var.i1());
                sb = p.toString();
            }
        }
        bwa bwaVar = new bwa(getParentActivity(), arrayList, null, xg2.V(O0), sb, false, this.resourceProvider);
        bwaVar.m2 = new jr((Object) this, i, (Object) hh7Var, (byte) 11);
        showDialog(bwaVar);
    }

    public final void Q1(int i) {
        TLRPC.Message message;
        if (i == 0 || i == 1) {
            g08 g08Var = this.b[i];
            ms7 messagesStorage = getMessagesStorage();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = g08Var.a;
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                if (obj instanceof hh7) {
                    i2++;
                    if (i2 > 300) {
                        break;
                    }
                    hh7 hh7Var = (hh7) obj;
                    ArrayList arrayList3 = (ArrayList) g08Var.c.get(hh7Var);
                    if (arrayList3 == null || arrayList3.isEmpty()) {
                        TLRPC.Message message2 = hh7Var.k;
                        if (message2 != null) {
                            arrayList.add(message2);
                        }
                    } else {
                        int size2 = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size2) {
                            Object obj2 = arrayList3.get(i4);
                            i4++;
                            hh7 hh7Var2 = (hh7) obj2;
                            if (hh7Var2 != null && (message = hh7Var2.k) != null) {
                                arrayList.add(message);
                            }
                        }
                    }
                }
            }
            a2c a2cVar = g08Var.I;
            a2c a2cVar2 = g08Var.J;
            messagesStorage.getClass();
            messagesStorage.a.b(new ek7((Object) messagesStorage, i, (Object) new ArrayList(arrayList), (Object) a2cVar, (Object) a2cVar2, (byte) 23));
        }
    }

    public final int R0() {
        o3b o3bVar = this.simpleActionBar;
        if (o3bVar == null) {
            return a.getCurrentActionBarHeight();
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + (o3bVar.getOccupyStatusBar() ? an.m : 0);
    }

    public final void R1() {
        int U;
        if (this.i0 == 0) {
            return;
        }
        int i = 0;
        f08 f08Var = this.b[0].h;
        String str = null;
        if (f08Var != null && f08Var.canScrollVertically(-1)) {
            int i2 = Integer.MAX_VALUE;
            String str2 = null;
            int i3 = 0;
            while (i < f08Var.getChildCount()) {
                View childAt = f08Var.getChildAt(i);
                if (childAt instanceof ph4) {
                    ph4 ph4Var = (ph4) childAt;
                    if (ph4Var.getMessage() != null && (U = RecyclerView.U(childAt)) >= 0 && U < i2 && childAt.getBottom() > f08Var.getPaddingTop()) {
                        str2 = M1(ph4Var.getMessage().k);
                        i3 = childAt.getTop() - f08Var.getPaddingTop();
                        i2 = U;
                    }
                }
                i++;
            }
            i = i3;
            str = str2;
        }
        wp7.w1(this.currentAccount).d4.edit().putLong("news_for_you_viewed", this.i0).putString("news_for_you_post", str).putInt("news_for_you_offset", i).apply();
    }

    public final int S0(int i) {
        int M = an.M((P0() != 0 ? 60 : 0) + 72) + this.K;
        return i == 2 ? Math.max(M, this.S) : M;
    }

    public final void S1(int i) {
        g08 g08Var;
        f08 f08Var;
        if (i >= 0) {
            g08[] g08VarArr = this.b;
            if (i >= g08VarArr.length || (f08Var = (g08Var = g08VarArr[i]).h) == null) {
                return;
            }
            if (f08Var.i3.K0() < 2) {
                g08Var.h.E0(0);
                return;
            }
            this.b0[i] = null;
            v87 v87Var = g08Var.i;
            if (v87Var == null) {
                f08 f08Var2 = g08Var.h;
                v87Var = new v87(f08Var2, f08Var2.i3);
                g08Var.i = v87Var;
                v87Var.h = new hz7(this);
                v87Var.i = new y24(this, (byte) 1);
            }
            v87Var.e(1);
            g08Var.i.d(0, 0, false, false);
        }
    }

    public final float T0(int i) {
        return Math.max(R0(), ((an.M(48.0f) + (R0() - an.M(9.0f))) - an.M(4.0f)) - U1(i));
    }

    public final void T1(String str) {
        if (str.equals(this.U)) {
            return;
        }
        this.U = str;
        g08[] g08VarArr = this.b;
        g08 g08Var = g08VarArr[2];
        kz7 kz7Var = this.V;
        if (kz7Var != null) {
            an.r(kz7Var);
        }
        this.V = null;
        g08Var.a.clear();
        g08Var.b.clear();
        g08Var.c.clear();
        g08Var.d.clear();
        z0(2);
        g08Var.e.clear();
        g08Var.q = null;
        g08Var.u = false;
        g08Var.w = false;
        g08Var.v = false;
        g08Var.x = false;
        g2(g08Var);
        byte b = 1;
        boolean z = this.Q && !TextUtils.isEmpty(this.U);
        if (this.R != z) {
            this.R = z;
            f08 f08Var = g08VarArr[2].h;
            r0(this.x, !z);
            r0(f08Var, z);
            if (z) {
                f08Var.B0(0);
            }
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
            duration.addUpdateListener(new nz7(this, (byte) 1));
            duration.start();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        kz7 kz7Var2 = new kz7(this, b);
        this.V = kz7Var2;
        an.i3(kz7Var2, 500L);
    }

    public final int U0() {
        o3b o3bVar = this.simpleActionBar;
        return ((a.getCurrentActionBarHeight() - an.M(48.0f)) / 2) + ((o3bVar == null || !o3bVar.getOccupyStatusBar()) ? 0 : an.m);
    }

    public final float U1(int i) {
        f08 f08Var;
        View m;
        int M = an.M(48.0f);
        if (i < 0 || i >= 2 || (f08Var = this.b[i].h) == null || f08Var.getChildCount() == 0) {
            return 0.0f;
        }
        return (f08Var.i3.K0() > 0 || (m = f08Var.i3.m(0)) == null || (f08Var.Z1 && m.getTranslationY() == 0.0f)) ? M : Math.max(0.0f, Math.min(M, f08Var.getPaddingTop() - m.getY()));
    }

    @Override // e7f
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

    public final void V1(int i, hh7 hh7Var, boolean z) {
        if (z) {
            O1(M0(i, hh7Var, "feed.likePost", null));
            rw2.v(null, 2131747869, w51.b0(this), R.raw.news_thumb_up, 36);
            return;
        }
        qq7 qq7Var = new qq7(new WeakReference(this), new int[]{2}, (byte) 22);
        this.e0.b();
        int i2 = this.currentAccount;
        pi4 M0 = M0(i, hh7Var, "feed.dislikePost", null);
        String i3 = mi4.i(i2);
        if (i3 != null) {
            mi4.e.postRunnable(new o33(M0, qq7Var, i3));
        }
        b18.m(this.currentAccount, -hh7.E0(hh7Var.k), new de5((Object) this, (Object) qq7Var, (byte) 15), true);
        g08 g08Var = this.b[i];
        if (g08Var.a.remove(hh7Var)) {
            g08Var.c.remove(hh7Var);
            g2(g08Var);
        }
        rw2.v(null, 2131747862, w51.b0(this), R.raw.news_thumb_down, 36);
    }

    public final void W1(boolean z, boolean z2) {
        g08[] g08VarArr;
        if (this.X != z) {
            this.X = z;
            Arrays.fill(this.H0, -1);
            i2(true);
            wp7.g1().edit().putBoolean("news_expanded", z).apply();
            V0();
            int i = 0;
            while (true) {
                g08VarArr = this.b;
                if (i >= g08VarArr.length) {
                    break;
                }
                c08[] c08VarArr = this.b0;
                if (z2) {
                    c08 c08Var = c08VarArr[i];
                    if (c08Var != null) {
                        c08Var.d = false;
                    }
                } else {
                    c08VarArr[i] = A0(i);
                }
                i++;
            }
            float f = z ? 1.0f : 0.0f;
            Iterator it = this.Z.values().iterator();
            while (it.hasNext()) {
                ((h08) it.next()).a(f);
            }
            this.Y.a(f);
            if (wp7.w1(this.currentAccount).d4.getBoolean("news_pinch_done", false) || this.C0) {
                return;
            }
            for (int i2 = 0; i2 < 2; i2++) {
                g2(g08VarArr[i2]);
            }
        }
    }

    @Override // e7f
    public final View X() {
        return this.fragmentView;
    }

    public final void X1(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof jw6) {
                    ((jw6) eVar).I.a(z, true);
                }
            }
        }
    }

    public final jo0 Y0(boolean z) {
        jo0 jo0Var = new jo0(this.resourceProvider);
        jo0Var.e = new ns7((byte) 5);
        jo0Var.f(285212672, 117440511);
        jo0Var.e(TLObject.FLAG_29, 301989887);
        jo0Var.d(TLObject.FLAG_29, 83886079);
        float O = an.O(z ? 1.75f : 2.667f);
        float O2 = an.O(z ? 0.6f : 0.85f);
        jo0Var.n = O;
        jo0Var.r = O2;
        float O3 = an.O(0.4f);
        float O4 = an.O(0.4f);
        jo0Var.f = O3;
        jo0Var.h = O4;
        return jo0Var;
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
        ofFloat.addUpdateListener(new nz7(this, (byte) 0));
        this.J.setDuration(350L);
        this.J.setInterpolator(c93.h);
        this.J.start();
        j2(0, true);
        j2(1, true);
        h2(true);
    }

    public final void Z1(yg4 yg4Var) {
        final l08 ad = yg4Var.getAd();
        if (ad != null) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final w66 L = w66.L(this, yg4Var);
                w66 M = L.M();
                c8 c8Var = null;
                final byte b = 0;
                M.b(R.drawable.msg_arrow_back, oo6.M0(2131753710, null), new rq1(L, b), false);
                M.k();
                byte b2 = 5;
                if (!TextUtils.isEmpty(str)) {
                    String str2 = "";
                    if (str != null) {
                        try {
                            Uri parse = Uri.parse(str);
                            if (parse.getHost() != null) {
                                str = f31.x(parse, null, null, f31.a(parse.getHost()), null);
                            }
                        } catch (Exception unused) {
                        }
                        str2 = str.replaceFirst("(?i)^https?://", "");
                    }
                    M.b(R.drawable.msg_link2, str2, new Runnable(this) { // from class: sz7
                        public final /* synthetic */ k08 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            l08 l08Var = ad;
                            w66 w66Var = L;
                            k08 k08Var = this.b;
                            switch (b3) {
                                case 0:
                                    w66Var.v();
                                    k08Var.F1(l08Var);
                                    break;
                                default:
                                    k08Var.s1(w66Var, l08Var);
                                    break;
                            }
                        }
                    }, false);
                    View C = M.C();
                    if (C instanceof c8) {
                        c8 c8Var2 = (c8) C;
                        c8Var2.setMultiline(false);
                        zn textView = c8Var2.getTextView();
                        textView.setMaxWidth(an.M(260.0f));
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                    }
                    if (C != null) {
                        C.setOnLongClickListener(new u0(this, ad, b2));
                    }
                }
                String str3 = ad.g;
                if (str3 != null) {
                    M.b(R.drawable.msg_channel, str3, new tz7(this, ad, b), false);
                }
                String str4 = ad.h;
                final byte b3 = 1;
                if (str4 != null) {
                    M.b(R.drawable.msg_info, str4, new tz7(this, ad, b3), false);
                }
                L.b(R.drawable.msg_channel, oo6.M0(2131744701, null), new s30(L, M, (byte) 6), false);
                L.k();
                L.b(R.drawable.msg_copy, oo6.M0(2131751690, null), new tz7(this, ad, (byte) 2), false);
                L.b(R.drawable.msg_info, oo6.M0(2131754939, null), new kz7(this, b2), false);
                if (tL_sponsoredMessage.can_report) {
                    L.b(R.drawable.msg_block2, oo6.M0(2131745792, null), new Runnable(this) { // from class: sz7
                        public final /* synthetic */ k08 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            l08 l08Var = ad;
                            w66 w66Var = L;
                            k08 k08Var = this.b;
                            switch (b32) {
                                case 0:
                                    w66Var.v();
                                    k08Var.F1(l08Var);
                                    break;
                                default:
                                    k08Var.s1(w66Var, l08Var);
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
                int M2 = an.M(16.0f) + an.M(8.0f) + (an.M(48.0f) * (tL_sponsoredMessage.can_report ? 4 : 3));
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                int R0 = R0() + iArr[1];
                int M3 = an.M(72.0f) + ((this.fragmentView.getRootView().getHeight() - iArr[1]) - this.fragmentView.getHeight()) + this.K;
                int height = (this.fragmentView.getRootView().getHeight() - R0) - M3;
                int width = yg4Var.getWidth();
                int height2 = yg4Var.getHeight();
                float M4 = width - an.M(16.0f);
                float f = width;
                float y = cz6.y((height - M2) - an.M(16.0f), height2, M4 / f, 0.3f);
                float M5 = an.M(22.0f) / y;
                V0();
                L.Z(new d08(M5, y, getThemedColor(fqd.X5)));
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
        wb wbVar = this.I0;
        if (wbVar == null || wbVar.getVisibility() != 0) {
            return;
        }
        this.I0.setVisibility(8);
        this.I0.setBackground(null);
        X1(true);
    }

    public final void a2() {
        o3b o3bVar;
        View backButton;
        f08 f08Var;
        if (this.h || !(this.fragmentView instanceof FrameLayout) || (o3bVar = this.simpleActionBar) == null || (backButton = o3bVar.getBackButton()) == null || backButton.getVisibility() != 0 || !backButton.isAttachedToWindow()) {
            return;
        }
        ls5 ls5Var = this.F0;
        if (ls5Var != null) {
            ls5Var.f(true);
        }
        ls5 ls5Var2 = new ls5(getParentActivity(), 1);
        ls5Var2.r(true);
        ls5Var2.d = 3500L;
        ls5Var2.a0 = true;
        ls5Var2.e = true;
        ls5Var2.s(12.0f);
        ls5Var2.o(11.0f, 7.15f, 11.0f, 6.85f);
        ls5Var2.x(14.0f);
        ls5Var2.j1 = an.O(16.0f);
        ls5Var2.H = an.O(7.0f);
        ls5Var2.I = an.O(6.0f);
        ls5Var2.k1 = an.O(2.5f);
        ls5Var2.l1 = an.O(4.0f);
        this.F0 = ls5Var2;
        ls5Var2.setPadding(Math.round(this.simpleActionBar.getLeft() + backButton.getLeft()), 0, an.M(8.0f), 0);
        yt1 yt1Var = this.x;
        g08 g08Var = this.b[yt1Var != null ? yt1Var.getCurrentPosition() : 0];
        if (Build.VERSION.SDK_INT < 31 || (f08Var = g08Var.h) == null) {
            ls5Var2.l(getBaseSimpleGlass().c, null);
        } else {
            ls5Var2.Y0 = f08Var;
            ls5Var2.invalidate();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(oo6.M0(2131747847, null));
        spannableStringBuilder.setSpan(new wae(an.o()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append('\n').append((CharSequence) oo6.M0(2131747846, null));
        ls5Var2.v(spannableStringBuilder);
        ls5Var2.u0 = new qq7(this, ls5Var2, (byte) 20);
        ((FrameLayout) this.fragmentView).addView(ls5Var2, hyg.e(-1, q28.f2, 55));
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        backButton.getLocationInWindow(iArr);
        this.fragmentView.getLocationInWindow(iArr2);
        float scaleX = ((backButton.getScaleX() * backButton.getWidth()) / 2.0f) + (iArr[0] - iArr2[0]);
        float height = backButton.getHeight() + (iArr[1] - iArr2[1]);
        ls5Var2.q(0.0f, scaleX - ls5Var2.getPaddingLeft());
        ls5Var2.setTranslationY((height - an.O(1.67f)) + an.M(4.0f));
        ls5Var2.y();
    }

    public final boolean b1(int i) {
        if (i == 2 && TextUtils.isEmpty(this.U)) {
            return false;
        }
        g08 g08Var = this.b[i];
        if ((i != 2 && !g08Var.E) || !g08Var.a.isEmpty()) {
            return false;
        }
        if (i == 2 || !g08Var.y) {
            return g08Var.t || !g08Var.u;
        }
        return false;
    }

    public final int b2() {
        byte b = this.n0;
        if (b != 0) {
            return b;
        }
        if (wp7.w1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false) || b18.b(this.currentAccount) <= 0) {
            return (wp7.w1(this.currentAccount).d4.getBoolean("news_src_folders_answered", false) || b18.d(this.currentAccount).isEmpty()) ? 0 : 2;
        }
        return 1;
    }

    public final boolean c1() {
        if (this.Y.b()) {
            return true;
        }
        Iterator it = this.Z.values().iterator();
        while (it.hasNext()) {
            if (((h08) it.next()).b()) {
                return true;
            }
        }
        Iterator it2 = this.a0.values().iterator();
        while (it2.hasNext()) {
            if (((h08) it2.next()).b()) {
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
            if (obj instanceof hh7) {
                long E0 = hh7.E0(((hh7) obj).k);
                if (hashSet2.add(Long.valueOf(E0)) && b18.h(this.currentAccount, E0)) {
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new r46(this, (byte) 11));
        u3b E = this.simpleActionBar.E();
        this.W = E;
        byte b2 = 1;
        this.P = E.a(1, this.X ? R.drawable.news_compact : R.drawable.news_expanded);
        i2(false);
        this.simpleActionBar.setBackButtonImage(R.drawable.news_customize);
        this.simpleActionBar.setBackButtonContentDescription(oo6.M0(2131747857, null));
        ye6 ye6Var = new ye6((byte) 5, context, this);
        hz7 hz7Var = new hz7(this);
        WeakHashMap weakHashMap = dme.a;
        vle.i(ye6Var, hz7Var);
        int i = fqd.X5;
        hrd.h(i, getResourceProvider(), ye6Var);
        this.fragmentView = ye6Var;
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.j1.d.add(this);
        }
        yt1 yt1Var = new yt1((byte) 4, context, this);
        this.x = yt1Var;
        yt1Var.setAllowDisallowInterceptTouch(false);
        this.x.setAdapter(new wp0((byte) 3, context, this));
        ye6Var.addView(this.x, hyg.e(-1, -1, q28.D1));
        g08[] g08VarArr = this.b;
        g08VarArr[2].h = I0(context, 2);
        g08VarArr[2].h.setAlpha(0.0f);
        g08VarArr[2].h.setVisibility(8);
        ye6Var.addView(g08VarArr[2].h, hyg.c(-1.0f, -1));
        wi0 baseSimpleGlass = getBaseSimpleGlass();
        yt1 yt1Var2 = this.x;
        o3b o3bVar = this.simpleActionBar;
        bqd bqdVar = this.resourceProvider;
        baseSimpleGlass.n = ye6Var;
        baseSimpleGlass.o = yt1Var2;
        baseSimpleGlass.a.c(yt1Var2);
        baseSimpleGlass.l(ye6Var, o3bVar, bqdVar);
        this.simpleActionBar.setButtonsGlassColorProvider(Y0(false));
        getBaseSimpleGlass().p = new vi0(this, ye6Var, (byte) 7);
        getBaseSimpleGlass().o = null;
        a08 a08Var = new a08(this, context);
        this.O = a08Var;
        a08Var.setImportantForAccessibility(2);
        ye6Var.addView(this.O, ye6Var.indexOfChild(this.simpleActionBar), hyg.e(-1, 0, 48));
        lp3 lp3Var = new lp3(context, this.resourceProvider, b2);
        lp3Var.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
        lp3Var.setPivotX(0.0f);
        lp3Var.setPivotY(0.0f);
        String M0 = oo6.M0(2131745398, null);
        n7 n7Var = lp3Var.r;
        n7Var.setHint(M0);
        n7Var.setContentDescription(oo6.M0(2131745398, null));
        eo0 c = getBaseSimpleGlass().c.c(lp3Var, null, false);
        c.q(Y0(false));
        lp3Var.setupBlurredBackground(c);
        lp3Var.setBlurredBackgroundVisibility(0.0f);
        byte b3 = 15;
        n7Var.setOnFocusChangeListener(new lv0(this, b3));
        lp3Var.setCloseButtonOnClickListener(new kz7(this, b));
        lp3Var.setCloseButtonHideDuration(80L);
        n7Var.addTextChangedListener(new gs6(this, (byte) 6));
        this.H = lp3Var;
        ye6Var.addView(lp3Var, ye6Var.indexOfChild(this.O), hyg.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        yz7 yz7Var = new yz7(context, this.resourceProvider);
        eo0 c2 = getBaseSimpleGlass().c.c(yz7Var, null, false);
        c2.q(Y0(true));
        c2.s(an.M(18.0f));
        c2.r(an.M(6.666f));
        yz7Var.setBlurredBackground(c2);
        yz7Var.setPadding(0, an.M(7.0f), 0, an.M(7.0f));
        yz7Var.setDelegate(new yo4((Object) this, (byte) 22));
        yz7Var.a(0, 0, oo6.M0(2131747872, null));
        yz7Var.a(1, 1, oo6.M0(2131754355, null));
        yz7Var.J.setItemAnimator(null);
        yz7Var.M.f();
        yz7Var.j(1.0f, 0);
        this.y = yz7Var;
        this.simpleActionBar.addView(yz7Var, hyg.e(-2, -2, 1));
        go0 go0Var = this.J0;
        if (go0Var == null) {
            ab5 ab5Var = new ab5();
            this.a = ab5Var;
            ab5Var.a(getThemedColor(i));
            go0 go0Var2 = new go0(ab5Var, ab5Var, ab5Var);
            this.J0 = go0Var2;
            go0Var = go0Var2;
        }
        l69 l69Var = new l69(context);
        this.L = l69Var;
        eo0 c3 = go0Var.c(l69Var, new xn0(i, this.resourceProvider), false);
        c3.r(an.M(8.0f));
        c3.s(an.M(22.0f));
        this.L.setBackground(c3);
        y4h.b(this.L, 0.02f, 1.2f);
        y71 y71Var = new y71(this.resourceProvider, context, true);
        this.M = y71Var;
        y71Var.setUseWrapContent(true);
        this.M.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        this.M.setRoundRadius(19);
        this.M.i(oo6.M0(2131747858, null), false, true);
        this.M.setShowZero(true);
        this.M.setStateListAnimator(null);
        this.L.addView(this.M, hyg.e(-2, -1, 17));
        this.L.setOnClickListener(new iz7(this, b));
        ye6Var.addView(this.L, hyg.e(-2, 60, 81));
        this.N = null;
        h2(false);
        x1();
        setBulletinDelegate(new i00(this, b3));
        int currentPosition = this.x.getCurrentPosition();
        int i2 = this.k0;
        if (currentPosition != i2) {
            this.l0 = true;
            this.x.setPosition(i2);
            this.l0 = false;
        }
        return ye6Var;
    }

    @Override // org.telegram.ui.ActionBar.e, iw6
    public final boolean d0(MotionEvent motionEvent, boolean z) {
        if (!f1(z)) {
            g08[] g08VarArr = this.b;
            int length = g08VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    f08 f08Var = g08VarArr[i].h;
                    if (g09.B(f08Var) && f08Var.x3) {
                        break;
                    }
                    i++;
                } else if (motionEvent.getPointerCount() <= 1) {
                    if (!this.R) {
                        yt1 yt1Var = this.x;
                        if (yt1Var != null && !yt1Var.r()) {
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
        f08 f08Var;
        if (this.h || this.Q || i != 1) {
            return;
        }
        yt1 yt1Var = this.x;
        if (yt1Var == null || yt1Var.getCurrentPosition() == i) {
            g08 g08Var = this.b[i];
            HashSet hashSet = g08Var.f;
            if (hashSet.isEmpty() || (f08Var = g08Var.h) == null || f08Var.getChildCount() == 0) {
                return;
            }
            f08 f08Var2 = g08Var.h;
            int round = Math.round(T0(i));
            int height = f08Var2.getHeight() - f08Var2.getPaddingBottom();
            View m = f08Var2.i3.m(0);
            if (m == null || m.getTop() < round - an.M(1.0f)) {
                int i2 = -1;
                if (f08Var2.canScrollVertically(-1)) {
                    for (int i3 = 0; i3 < f08Var2.getChildCount(); i3++) {
                        View childAt = f08Var2.getChildAt(i3);
                        int U = RecyclerView.U(childAt);
                        if (U >= 0 && childAt.getTop() >= round - an.M(1.0f) && childAt.getBottom() <= an.M(1.0f) + height && (i2 < 0 || U < i2)) {
                            i2 = U;
                        }
                    }
                    if (i2 >= 0) {
                        HashSet hashSet2 = new HashSet();
                        for (int i4 = 0; i4 < i2; i4++) {
                            zae G = f08Var2.j3.G(i4);
                            if (G != null) {
                                Object obj = G.H;
                                if (obj instanceof hh7) {
                                    String M1 = M1(((hh7) obj).k);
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

    /* JADX WARN: Removed duplicated region for block: B:115:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0154  */
    @Override // m28
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        int size;
        int i5;
        int i6;
        f08 f08Var;
        f08 f08Var2;
        a2c a2cVar;
        if (i == q28.Q) {
            y1(1, true);
            return;
        }
        int i7 = q28.R;
        g08[] g08VarArr = this.b;
        if (i == i7) {
            g2(g08VarArr[0]);
            g2(g08VarArr[1]);
            v0();
            boolean z = b18.e(this.currentAccount).c;
            if (this.m0 || this.g0 || z == this.k0) {
                return;
            }
            this.k0 = z ? 1 : 0;
            yt1 yt1Var = this.x;
            if (yt1Var == null || yt1Var.getCurrentPosition() == z) {
                return;
            }
            this.l0 = true;
            this.x.setPosition(z ? 1 : 0);
            this.l0 = false;
            return;
        }
        if (i == q28.W3) {
            boolean L3 = getMessagesController().L3();
            if (this.t0 != L3) {
                this.t0 = L3;
                g2(g08VarArr[0]);
                v0();
                return;
            }
            return;
        }
        if (i == q28.S) {
            adc adcVar = (adc) objArr[0];
            if (adcVar.filter_id != 0 || (a2cVar = adcVar.max_position) == null) {
                return;
            }
            g08 g08Var = g08VarArr[1];
            if (d1(a2cVar, g08Var.J)) {
                g08Var.J = adcVar.max_position;
                ms7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new cn7(messagesStorage, g08Var.I, g08Var.J, (byte) 9));
                j2(1, true);
                return;
            }
            return;
        }
        if (i == q28.r) {
            if (wp7.w1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false)) {
                return;
            }
            int b = b18.b(this.currentAccount);
            if (b != this.B0) {
                this.B0 = b;
                g2(g08VarArr[1]);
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
        if (!xg2.V(O0) || xg2.r0(O0)) {
            return;
        }
        g08 g08Var2 = g08VarArr[1];
        boolean z2 = g08Var2.u;
        ArrayList arrayList = g08Var2.a;
        if (!z2) {
            return;
        }
        if (g08Var2.t && g08Var2.y) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) objArr[1];
        boolean isEmpty = arrayList.isEmpty();
        if (isEmpty || (f08Var2 = g08Var2.h) == null || f08Var2.getChildCount() <= 0) {
            i3 = -1;
        } else {
            i3 = g08Var2.h.i3.K0();
            View m = i3 >= 0 ? g08Var2.h.i3.m(i3) : null;
            if (m != null) {
                i4 = m.getTop() - g08Var2.h.getPaddingTop();
                int size2 = arrayList.size();
                size = arrayList2.size();
                i5 = 0;
                i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList2.get(i6);
                    i6++;
                    TLRPC.Message message = ((hh7) obj).k;
                    if (message != null && message.id > 0 && !(message instanceof TLRPC.TL_messageService) && q0(g08Var2, message, 0)) {
                        i5++;
                        if (!isEmpty && g08Var2.J == null) {
                            g08Var2.f.add(M1(message));
                        }
                    }
                }
                if (i5 <= 0) {
                    int size3 = arrayList.size() - size2;
                    if (isEmpty || size3 <= 0 || (f08Var = g08Var2.h) == null) {
                        g2(g08Var2);
                    } else {
                        f08Var.j3.O(false);
                        if (i3 >= 0) {
                            g08Var2.h.i3.g1(i3 + size3, i4);
                        }
                        m2();
                        j2(1, true);
                    }
                    f2(g08Var2);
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

    public final boolean e1(int i, hh7 hh7Var) {
        h08 h08Var = (h08) this.Z.get(I1(i, hh7Var));
        return (h08Var != null ? h08Var.b : this.Y.b) > 0.5f;
    }

    public final void e2(int i) {
        g08 g08Var;
        f08 f08Var;
        q18 q18Var;
        if (i != 0 || !q18.f(this.currentAccount) || (f08Var = (g08Var = this.b[i]).h) == null || f08Var.j3 == null) {
            return;
        }
        int K02 = f08Var.i3.K0();
        int M0 = g08Var.h.i3.M0();
        if (K02 >= 0) {
            int size = g08Var.h.j3.H.size();
            while (true) {
                q18Var = this.u0;
                byte b = 1;
                if (K02 > M0 || K02 >= size) {
                    break;
                }
                zae G = g08Var.h.j3.G(K02);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof hh7) {
                        TLRPC.Message message = ((hh7) obj).k;
                        int i2 = q18Var.a;
                        if (q18.d(message) && q18.f(i2) && !q18Var.l) {
                            o18.b(i2).c(new k18(q18Var, message, b));
                        }
                    }
                }
                K02++;
            }
            byte b2 = 0;
            int i3 = 0;
            for (int i4 = M0 + 1; i4 < size && i3 < 12; i4++) {
                zae G2 = g08Var.h.j3.G(i4);
                if (G2 != null) {
                    Object obj2 = G2.H;
                    if (obj2 instanceof hh7) {
                        TLRPC.Message message2 = ((hh7) obj2).k;
                        int i5 = q18Var.a;
                        if (q18.d(message2) && q18.f(i5) && !q18Var.l) {
                            String g = q18.g(message2);
                            if (!q18Var.c.containsKey(g) && !q18Var.d.containsKey(g)) {
                                o18.b(i5).c(new k18(q18Var, message2, b2));
                            }
                        }
                        i3++;
                    }
                }
            }
        }
    }

    public final boolean f1(boolean z) {
        f08 f08Var;
        g08 g08Var;
        if (oo6.a0 != z) {
            return false;
        }
        boolean z2 = this.R;
        g08[] g08VarArr = this.b;
        if (z2) {
            g08Var = g08VarArr[2];
        } else {
            yt1 yt1Var = this.x;
            if (yt1Var == null) {
                f08Var = null;
                return g09.B(f08Var) && f08Var.r3;
            }
            g08Var = g08VarArr[yt1Var.getCurrentPosition()];
        }
        f08Var = g08Var.h;
        if (g09.B(f08Var)) {
            return false;
        }
    }

    public final /* synthetic */ void g1(f08 f08Var) {
        this.s0 = null;
        if (this.b[1].h != f08Var) {
            return;
        }
        f08Var.j3.O(false);
        f08Var.B0(0);
        f08Var.setTranslationY(an.M(12.0f));
        f08Var.animate().alpha(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(c93.h).withEndAction(null).start();
        this.glassEngine.g();
    }

    public final void g2(g08 g08Var) {
        f08 f08Var = g08Var.h;
        if (f08Var != null) {
            f08Var.j3.O(true);
        }
        if (g08Var.h == null || !q18.f(this.currentAccount)) {
            return;
        }
        byte b = 0;
        int i = 0;
        while (true) {
            g08[] g08VarArr = this.b;
            if (i >= g08VarArr.length) {
                i = -1;
                break;
            } else if (g08VarArr[i] == g08Var) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            g08Var.h.post(new jz7(this, i, b));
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
    public final void h1(int i, g08 g08Var, Context context, ArrayList arrayList) {
        boolean z;
        ci4 ci4Var;
        ci4 ci4Var2;
        ci4 ci4Var3;
        ci4 ci4Var4;
        int i2;
        HashSet hashSet;
        boolean z2;
        HashSet hashSet2;
        int i3;
        boolean z3;
        ci4 ci4Var5;
        String str;
        if (i == 2 && TextUtils.isEmpty(this.U)) {
            return;
        }
        m08 o0 = o0(i);
        boolean z4 = o0 != null;
        HashMap hashMap = new HashMap();
        if (o0 != null) {
            ArrayList arrayList2 = o0.d;
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                l08 l08Var = (l08) obj;
                if (!l08Var.j && (str = l08Var.i) != null) {
                    hashMap.put(str, l08Var);
                }
            }
        }
        xg4 xg4Var = new xg4();
        xg4Var.a = z4;
        xg4Var.c = hmf.a[0];
        xg4Var.d = false;
        xg4Var.b = (byte) 4;
        boolean z5 = X0(g08Var) && !b1(i);
        if (i == 1 && z5) {
            int b2 = b2();
            if (b2 == 0) {
                z = z4;
                ci4Var = null;
            } else {
                if (b2 == 1) {
                    ci4Var = new ci4("news_sources", "archive");
                    int max = Math.max(1, b18.b(this.currentAccount));
                    ci4Var.c = oo6.G(max, "NewsSourcesArchive", Integer.valueOf(max));
                    yh4 yh4Var = new yh4(new kz7(this, (byte) 14), oo6.M0(2131747832, null), true);
                    ArrayList arrayList3 = ci4Var.l;
                    arrayList3.add(yh4Var);
                    arrayList3.add(new yh4(new kz7(this, (byte) 15), oo6.M0(2131747833, null), false));
                    z = z4;
                } else {
                    ci4 ci4Var6 = new ci4("news_sources", "folders");
                    ci4Var6.c = oo6.M0(2131747835, null);
                    ArrayList d = b18.d(this.currentAccount);
                    boolean z6 = this.r0;
                    HashSet hashSet3 = this.o0;
                    if (!z6) {
                        this.r0 = true;
                        hashSet3.clear();
                        if (wp7.w1(this.currentAccount).d4.getBoolean("news_src_folders_answered", false)) {
                            hashSet3.addAll(new HashSet(b18.e(this.currentAccount).b));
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
                        cp7 cp7Var = (cp7) obj2;
                        ArrayList arrayList4 = d;
                        int i6 = size2;
                        boolean z7 = z4;
                        ci4Var6.i.add(new ai4(cp7Var.b, String.valueOf(cp7Var.a), null));
                        if (hashSet3.contains(Integer.valueOf(cp7Var.a))) {
                            ci4Var6.j.add(String.valueOf(cp7Var.a));
                        }
                        d = arrayList4;
                        size2 = i6;
                        z4 = z7;
                    }
                    z = z4;
                    ci4Var6.k = new lz7(this, (byte) 4);
                    ci4Var = ci4Var6;
                }
                if (this.n0 != 0) {
                    ci4Var.m = new kz7(this, (byte) 16);
                }
            }
        } else {
            z = z4;
            ci4Var = null;
        }
        if (ci4Var != null) {
            arrayList.add(bi4.i(ci4Var));
        }
        if (!z5 || i == 2 || (wp7.w1(this.currentAccount).d4.getBoolean("news_pinch_done", false) && !this.C0)) {
            ci4Var2 = null;
        } else {
            boolean z8 = this.C0 ? this.D0 : this.Y.b > 0.5f;
            ci4Var2 = new ci4("news_pinch", "hint");
            ci4Var2.c = oo6.M0(z8 ? 2131747861 : 2131747860, null);
            ci4Var2.g = "pinch";
            ci4Var2.f = Boolean.valueOf(!z8);
            ci4Var2.e = new wz7(this, z8);
            ci4Var2.h = new kz7(this, (byte) 7);
            if (this.C0) {
                ci4Var2.m = new kz7(this, (byte) 8);
            }
        }
        if (ci4Var2 != null && this.E0 < 0) {
            this.E0 = this.X ? 1 : 2;
        }
        HashMap hashMap2 = i == 1 ? new HashMap() : null;
        HashSet hashSet5 = i == 0 ? new HashSet(new ArrayList(b18.e(this.currentAccount).g)) : null;
        if (i == 0 && z5 && ((!wp7.w1(this.currentAccount).d4.getBoolean("news_tr_answered", false) || this.w0) && (this.w0 || getMessagesController().L3()))) {
            ci4Var4 = new ci4("news_translate", !this.v0 ? "ask" : "languages");
            if (this.v0) {
                ci4Var3 = ci4Var2;
                ci4Var4.c = oo6.M0(2131747826, null);
                p0(ci4Var4, this.currentAccount, this.x0);
                ci4Var4.k = new lz7(this, (byte) 3);
            } else {
                String l = q18.l(this.currentAccount);
                String H0 = o6e.H0(l);
                if (H0 != null) {
                    l = H0;
                }
                ci4Var4.c = oo6.a0(null, null, 2131747828, l);
                ci4Var3 = ci4Var2;
                yh4 yh4Var2 = new yh4(new kz7(this, (byte) 9), oo6.M0(2131747825, null), true);
                ArrayList arrayList5 = ci4Var4.l;
                arrayList5.add(yh4Var2);
                arrayList5.add(new yh4(new kz7(this, (byte) 10), oo6.M0(2131747829, null), false));
            }
            if (this.w0) {
                ci4Var4.m = new kz7(this, (byte) 11);
            }
        } else {
            ci4Var3 = ci4Var2;
            ci4Var4 = null;
        }
        ArrayList arrayList6 = g08Var.a;
        int size3 = arrayList6.size();
        int i7 = 0;
        int i8 = 0;
        while (i8 < size3) {
            Object obj3 = arrayList6.get(i8);
            i8++;
            ArrayList arrayList7 = arrayList6;
            if (obj3 instanceof hh7) {
                hh7 hh7Var = (hh7) obj3;
                if (hashSet5 != null) {
                    i3 = size3;
                    if (hashSet5.contains(Long.valueOf(-hh7.E0(hh7Var.k)))) {
                        arrayList6 = arrayList7;
                        size3 = i3;
                    }
                } else {
                    i3 = size3;
                }
                if (ci4Var3 != null && i7 == this.E0) {
                    arrayList.add(bi4.i(ci4Var3));
                    ci4Var3 = null;
                }
                if (ci4Var4 != null && i7 == 3) {
                    arrayList.add(bi4.i(ci4Var4));
                    ci4Var4 = null;
                }
                if (hashMap2 != null) {
                    HashSet hashSet6 = this.s0;
                    TLRPC.Message message = hh7Var.k;
                    if (hashSet6 == null) {
                        Boolean bool = (Boolean) hashMap2.get(Long.valueOf(hh7.E0(message)));
                        if (bool == null) {
                            Long valueOf = Long.valueOf(hh7.E0(hh7Var.k));
                            hashSet2 = hashSet5;
                            ci4Var5 = ci4Var4;
                            z3 = z5;
                            Boolean valueOf2 = Boolean.valueOf(b18.h(this.currentAccount, hh7.E0(hh7Var.k)));
                            hashMap2.put(valueOf, valueOf2);
                            bool = valueOf2;
                        } else {
                            hashSet2 = hashSet5;
                            ci4Var5 = ci4Var4;
                            z3 = z5;
                        }
                    } else if (hashSet6.contains(Long.valueOf(hh7.E0(message)))) {
                        hashSet2 = hashSet5;
                        ci4Var5 = ci4Var4;
                        z3 = z5;
                    }
                    ci4Var4 = ci4Var5;
                }
                hashSet2 = hashSet5;
                ci4Var5 = ci4Var4;
                z3 = z5;
                ArrayList arrayList8 = (ArrayList) g08Var.c.get(hh7Var);
                int i9 = ih4.b;
                zae M = zae.M(ih4.class);
                M.H = hh7Var;
                M.I = arrayList8 == null ? null : new ArrayList(arrayList8);
                M.d = hh7Var.i1();
                M.C = hh7.E0(hh7Var.k);
                arrayList.add(M);
                i7++;
                l08 l08Var2 = (!z || hashMap.isEmpty()) ? null : (l08) hashMap.get(M1(hh7Var.k));
                if (l08Var2 != null) {
                    int i10 = ug4.b;
                    zae M2 = zae.M(ug4.class);
                    M2.H = l08Var2;
                    M2.I = xg4Var;
                    M2.d = (int) (-(l08Var2.a + 1000));
                    arrayList.add(M2);
                }
                ci4Var4 = ci4Var5;
            } else {
                hashSet2 = hashSet5;
                i3 = size3;
                z3 = z5;
                ArrayList arrayList9 = this.c;
                if (!arrayList9.isEmpty()) {
                    ArrayList j = b18.j(arrayList9);
                    lz7 lz7Var = new lz7(this, (byte) 2);
                    int i11 = zg4.b;
                    zae M3 = zae.M(zg4.class);
                    M3.H = new ah4(j, this.d, lz7Var);
                    arrayList.add(M3);
                } else if (this.r) {
                    arrayList.add(zae.e(-2, oo6.M0(2131745613, null)));
                }
            }
            arrayList6 = arrayList7;
            size3 = i3;
            hashSet5 = hashSet2;
            z5 = z3;
        }
        boolean z9 = z5;
        if (b1(i)) {
            if (g08Var.r == null) {
                ht4 ht4Var = new ht4(context, this.resourceProvider);
                g08Var.r = ht4Var;
                ht4Var.setViewType(39);
                z2 = false;
                g08Var.r.setIsSingleCell(false);
            } else {
                z2 = false;
            }
            arrayList.add(zae.r(g08Var.r, z2));
        } else if ((i == 2 || (!g08Var.y && g08Var.E)) && (g08Var.t || !g08Var.u)) {
            arrayList.add(zae.q(-10, 39));
        } else if (g08Var.w) {
            ViewGroup viewGroup = g08Var.q;
            if (viewGroup == null) {
                viewGroup = i == 2 ? H0(context) : G0(context, g08Var.s);
                g08Var.q = viewGroup;
            }
            arrayList.add(zae.r(viewGroup, true));
        } else {
            if (i == 1 && z9 && !g08Var.t && g08Var.u) {
                int size4 = arrayList.size();
                int i12 = 0;
                while (i12 < size4) {
                    Object obj4 = arrayList.get(i12);
                    i12++;
                    if (((zae) obj4).H instanceof hh7) {
                    }
                }
                ViewGroup viewGroup2 = g08Var.q;
                if (viewGroup2 == null) {
                    viewGroup2 = G0(context, g08Var.s);
                    g08Var.q = viewGroup2;
                }
                zae zaeVar = new zae(-1);
                zaeVar.c = viewGroup2;
                zaeVar.A = -2;
                arrayList.add(zaeVar);
            }
            if (!g08Var.t && g08Var.u) {
                if (!arrayList.isEmpty()) {
                    i2 = g08Var.v ? 2 : 2;
                }
                if (g08Var.q == null) {
                    g08Var.q = i == i2 ? H0(context) : G0(context, g08Var.s);
                }
                if (arrayList.isEmpty()) {
                    arrayList.add(zae.r(g08Var.q, true));
                } else {
                    ((zae) w50.g(1, arrayList)).j = true;
                    ViewGroup viewGroup3 = g08Var.q;
                    zae zaeVar2 = new zae(-1);
                    zaeVar2.c = viewGroup3;
                    zaeVar2.A = -2;
                    arrayList.add(zaeVar2);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            ((zae) w50.g(1, arrayList)).j = true;
        }
        if (i == 0) {
            HashSet hashSet7 = new HashSet();
            int size5 = arrayList.size();
            int i13 = 0;
            while (i13 < size5) {
                Object obj5 = arrayList.get(i13);
                i13++;
                Object obj6 = ((zae) obj5).H;
                if (obj6 instanceof hh7) {
                    hashSet7.add(q18.g(((hh7) obj6).k));
                }
            }
            q18 q18Var = this.u0;
            HashSet hashSet8 = q18Var.e;
            ArrayList arrayList10 = q18Var.g;
            int i14 = q18Var.a;
            String l2 = q18.l(i14);
            ArrayList arrayList11 = q18Var.i;
            for (int size6 = arrayList11.size() - 1; size6 >= 0; size6--) {
                TLRPC.Message message2 = (TLRPC.Message) arrayList11.get(size6);
                if (!hashSet7.contains(q18.g(message2))) {
                    arrayList11.remove(size6);
                    hashSet8.remove(q18.a(message2, l2));
                    int i15 = q18Var.k;
                    String str2 = message2.message;
                    q18Var.k = i15 - (str2 == null ? 0 : str2.length());
                }
            }
            if (arrayList11.isEmpty()) {
                q18Var.k = 0;
                o47 o47Var = q18Var.j;
                if (o47Var != null) {
                    an.r(o47Var);
                    q18Var.j = null;
                }
            }
            for (int size7 = arrayList10.size() - 1; size7 >= 0; size7--) {
                l18 l18Var = (l18) arrayList10.get(size7);
                int i16 = 0;
                while (true) {
                    ArrayList arrayList12 = l18Var.a;
                    hashSet = l18Var.c;
                    if (i16 >= arrayList12.size()) {
                        break;
                    }
                    String str3 = l18Var.b[i16];
                    if (hashSet.contains(str3) && !hashSet7.contains(q18.g((TLRPC.Message) l18Var.a.get(i16)))) {
                        hashSet.remove(str3);
                        hashSet8.remove(str3);
                    }
                    i16++;
                }
                if (hashSet.isEmpty()) {
                    l18Var.e = true;
                    arrayList10.remove(size7);
                    ConnectionsManager.getInstance(i14).cancelRequest(l18Var.d, true);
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
                int size = (i != 2 ? this.o0 : i == 3 ? this.x0 : this.d).size();
                int i2 = this.q0;
                String M0 = oo6.M0((i2 != 2 || i2 == 3) ? 2131747834 : 2131747858, null);
                this.M.i(M0, z, true);
                this.M.c(size, z);
                this.L.setContentDescription(M0 + ", " + size);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.L.getLayoutParams();
                layoutParams.bottomMargin = an.M(72.0f) + this.K;
                this.L.setLayoutParams(layoutParams);
            }
            this.N = Boolean.valueOf(z2);
            this.L.animate().cancel();
            if (z && z3) {
                l69 l69Var = this.L;
                if (z2) {
                    if (l69Var.getVisibility() != 0) {
                        this.L.setAlpha(0.0f);
                        this.L.setScaleX(0.7f);
                        this.L.setScaleY(0.7f);
                        this.L.setTranslationY(an.M(10.0f));
                    }
                    this.L.setVisibility(0);
                    this.L.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(c93.h).withEndAction(null).start();
                } else {
                    l69Var.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(an.M(10.0f)).setDuration(320L).setInterpolator(c93.h).withEndAction(new kz7(this, (byte) 17)).start();
                }
            } else {
                this.L.setAlpha(z2 ? 1.0f : 0.0f);
                this.L.setScaleX(z2 ? 1.0f : 0.7f);
                this.L.setScaleY(z2 ? 1.0f : 0.7f);
                this.L.setTranslationY(z2 ? 0.0f : an.M(10.0f));
                this.L.setVisibility(z2 ? 0 : 8);
            }
            this.L.setEnabled((z2 || this.f) ? false : true);
            this.M.setLoading(this.f);
            P0 = P0();
            if (P0 != 0) {
            }
            int i3 = this.q0;
            int size2 = (i3 != 2 ? this.o0 : i3 == 3 ? this.x0 : this.d).size();
            int i22 = this.q0;
            String M02 = oo6.M0((i22 != 2 || i22 == 3) ? 2131747834 : 2131747858, null);
            this.M.i(M02, z, true);
            this.M.c(size2, z);
            this.L.setContentDescription(M02 + ", " + size2);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.L.getLayoutParams();
            layoutParams2.bottomMargin = an.M(72.0f) + this.K;
            this.L.setLayoutParams(layoutParams2);
        }
        int i4 = 0;
        while (true) {
            g08[] g08VarArr = this.b;
            if (i4 >= g08VarArr.length) {
                return;
            }
            g08 g08Var = g08VarArr[i4];
            if (g08Var.h != null && g08Var.h.getPaddingBottom() != (S0 = S0(i4))) {
                f08 f08Var = g08Var.h;
                f08Var.setPadding(0, f08Var.getPaddingTop(), 0, S0);
                ViewGroup viewGroup = g08Var.q;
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
    public final void i1(int i, g08 g08Var, zae zaeVar, View view, Float f, Float f2) {
        int i2 = 0;
        if (view instanceof yg4) {
            yg4 yg4Var = (yg4) view;
            float floatValue = f.floatValue();
            float floatValue2 = f2.floatValue();
            float f3 = yg4Var.T;
            vg4 vg4Var = yg4Var.V;
            float f4 = vg4Var.i;
            vg4 vg4Var2 = yg4Var.W;
            float V1 = an.V1(f4, vg4Var2.i, f3);
            float V12 = an.V1(vg4Var.j, vg4Var2.j, f3);
            RectF rectF = yg4Var.y;
            rectF.set(V1 - an.M(8.0f), V12 - an.M(16.0f), V1 + yg4Var.e0 + an.M(8.0f), V12 + an.M(16.0f));
            if (rectF.contains(floatValue, floatValue2)) {
                i2 = 1;
            } else if (f3 > 0.5f && yg4Var.N.b != 4) {
                yg4Var.c(rectF, f3);
                if (!rectF.contains(floatValue, floatValue2) && (!yg4Var.a() || yg4Var.N.b != 3 || !yg4Var.k0.contains(floatValue, floatValue2))) {
                    int i3 = 0;
                    while (true) {
                        RectF[] rectFArr = vg4Var2.e;
                        if (i3 >= rectFArr.length) {
                            break;
                        }
                        yg4.l(f3, rectF, vg4Var.e[i3], rectFArr[i3]);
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
                Z1(yg4Var);
                return;
            }
            if (i2 == 1) {
                xp5.V0(getParentActivity(), this, this.resourceProvider, null);
                return;
            }
            l08 ad = yg4Var.getAd();
            if (ad != null) {
                F1(ad);
                return;
            }
            return;
        }
        Object obj = zaeVar.H;
        int i4 = -1;
        if (!(obj instanceof hh7)) {
            int i5 = zaeVar.d;
            if (i5 == -1) {
                y1(i, g08Var.z);
                return;
            } else {
                if (i5 == -2) {
                    x1();
                    return;
                }
                return;
            }
        }
        hh7 hh7Var = (hh7) obj;
        ph4 ph4Var = view instanceof ph4 ? (ph4) view : null;
        if (ph4Var != null) {
            float floatValue3 = f.floatValue();
            float floatValue4 = f2.floatValue();
            gh4 gh4Var = ph4Var.O;
            if (ph4Var.h0 >= 1.0f && gh4Var.getVisibility() == 0 && floatValue4 >= gh4Var.getTop() && floatValue4 <= gh4Var.getBottom()) {
                float scrollX = (floatValue3 + gh4Var.getScrollX()) - ph4.n();
                int i6 = 0;
                while (true) {
                    int[] iArr = ph4Var.K0;
                    if (i6 >= iArr.length) {
                        break;
                    }
                    if (scrollX >= iArr[i6] && scrollX <= r11 + ph4Var.L0[i6]) {
                        i4 = i6;
                        break;
                    }
                    i6++;
                }
            }
        }
        if (i4 >= 0) {
            ArrayList arrayList = new ArrayList(ph4Var.getMedia());
            if (i4 >= arrayList.size() || getParentActivity() == null) {
                return;
            }
            String f5 = mi4.f((hh7) arrayList.get(i4));
            hh7 message = ph4Var.getMessage();
            pi4 M0 = f5 != null ? M0(i, message, "open_media", f5) : null;
            hh7 hh7Var2 = (hh7) arrayList.get(0);
            PhotoViewer.s0().U1(null, this, null);
            if (!PhotoViewer.s0().o1(arrayList, i4, hh7.E0(hh7Var2.k), 0L, 0L, new xz7(this, i, message)) || M0 == null) {
                return;
            }
            x0(M0, true, null);
            return;
        }
        if (ph4Var != null && ph4Var.h0 > 0.5f && ph4Var.b0 && ph4Var.G0 > ph4Var.H0 && ph4Var.i0 < 1.0f) {
            if (ph4Var.getParent() instanceof View) {
                View view2 = (View) ph4Var.getParent();
                float showMoreBottom = ph4Var.getShowMoreBottom() + ph4Var.getY();
                if (showMoreBottom <= view2.getHeight() - view2.getPaddingBottom()) {
                }
            }
            String I1 = I1(i, hh7Var);
            HashMap hashMap = this.a0;
            h08 h08Var = (h08) hashMap.get(I1);
            if (h08Var == null || h08Var.b < 1.0f) {
                O1(M0(i, hh7Var, "expand", null));
            }
            if (h08Var == null) {
                h08Var = new h08(this, 0.0f, 0.0f);
                hashMap.put(I1, h08Var);
            }
            h08Var.a(1.0f);
            return;
        }
        Bundle bundle = new Bundle();
        long E0 = hh7.E0(hh7Var.k);
        bundle.putLong(E0 < 0 ? "chat_id" : "user_id", Math.abs(E0));
        bundle.putInt("message_id", hh7Var.i1());
        bundle.putBoolean("from_news", true);
        if (getMessagesController().C(bundle, this, null, null)) {
            B0(i, hh7Var);
            qx1 qx1Var = new qx1(bundle);
            qx1Var.Kb = hh7Var;
            this.e0.b();
            K1(qx1Var, i, hh7Var);
            presentFragment(qx1Var);
        }
    }

    public final void i2(boolean z) {
        v3b v3bVar = this.P;
        if (v3bVar != null) {
            v3bVar.setContentDescription(oo6.M0(this.X ? 2131747876 : 2131747873, null));
            ti9 iconView = this.P.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.z0 == null) {
                qi9 qi9Var = new qi9(R.raw.media_shrink, an.M(24.0f), an.M(24.0f));
                qi9Var.N(iconView);
                qi9Var.F(true);
                qi9Var.h = true;
                qi9Var.G(0);
                this.z0 = qi9Var;
                qi9 qi9Var2 = new qi9(R.raw.media_enlarge, an.M(24.0f), an.M(24.0f));
                qi9Var2.N(iconView);
                qi9Var2.F(true);
                qi9Var2.h = true;
                qi9Var2.G(0);
                this.A0 = qi9Var2;
            }
            qi9 qi9Var3 = this.X ? this.A0 : this.z0;
            if (!z || (Build.VERSION.SDK_INT >= 26 && !ValueAnimator.areAnimatorsEnabled())) {
                qi9Var3.stop();
                qi9Var3.J(qi9Var3.e[0] - 1, false, false);
                iconView.setImageDrawable(qi9Var3);
            } else {
                this.z0.I(0);
                this.A0.I(0);
                iconView.setImageDrawable(qi9Var3);
                qi9Var3.start();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final Boolean j1(final int i, zae zaeVar, View view) {
        final hh7 hh7Var;
        w66 w66Var;
        final int i2;
        Bundle bundle;
        String str;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        int i3;
        final k08 k08Var = this;
        if (view instanceof yg4) {
            k08Var.Z1((yg4) view);
            return Boolean.TRUE;
        }
        Object obj = zaeVar.H;
        if (!(obj instanceof hh7) || !(view instanceof ph4)) {
            return Boolean.FALSE;
        }
        ph4 ph4Var = (ph4) view;
        final hh7 hh7Var2 = (hh7) obj;
        ArrayList arrayList = (ArrayList) zaeVar.I;
        h08 h08Var = (h08) k08Var.Z.get(I1(i, hh7Var2));
        if (h08Var == null) {
            h08Var = k08Var.Y;
        }
        if (!h08Var.b() && k08Var.fragmentView != null) {
            final byte b = 1;
            final byte b2 = 0;
            boolean z = i != 1;
            if (arrayList == null || arrayList.isEmpty()) {
                arrayList = new ArrayList(Collections.singletonList(hh7Var2));
            }
            final ArrayList arrayList2 = arrayList;
            byte b3 = 22;
            if (k08Var.e1(i, hh7Var2)) {
                final w66 K = w66.K(k08Var, ph4Var);
                if (z) {
                    final byte b4 = 0;
                    Runnable runnable = new Runnable(k08Var) { // from class: pz7
                        public final /* synthetic */ k08 b;

                        {
                            this.b = k08Var;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b4;
                            hh7 hh7Var3 = hh7Var2;
                            int i4 = i;
                            w66 w66Var2 = K;
                            k08 k08Var2 = this.b;
                            k08Var2.getClass();
                            switch (b5) {
                                case 0:
                                    w66Var2.v();
                                    k08Var2.V1(i4, hh7Var3, true);
                                    break;
                                default:
                                    w66Var2.B = true;
                                    w66Var2.v();
                                    k08Var2.V1(i4, hh7Var3, false);
                                    break;
                            }
                        }
                    };
                    final byte b5 = 1;
                    k08Var = this;
                    Runnable runnable2 = new Runnable(k08Var) { // from class: pz7
                        public final /* synthetic */ k08 b;

                        {
                            this.b = k08Var;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b52 = b5;
                            hh7 hh7Var3 = hh7Var2;
                            int i4 = i;
                            w66 w66Var2 = K;
                            k08 k08Var2 = this.b;
                            k08Var2.getClass();
                            switch (b52) {
                                case 0:
                                    w66Var2.v();
                                    k08Var2.V1(i4, hh7Var3, true);
                                    break;
                                default:
                                    w66Var2.B = true;
                                    w66Var2.v();
                                    k08Var2.V1(i4, hh7Var3, false);
                                    break;
                            }
                        }
                    };
                    w66Var = K;
                    i2 = i;
                    hh7Var = hh7Var2;
                    w66Var.q(k08Var.N0(22, runnable, runnable2));
                    w66Var.k();
                } else {
                    hh7Var = hh7Var2;
                    w66Var = K;
                    i2 = i;
                }
                final String L0 = k08Var.L0(i2, hh7Var);
                if (L0 != null) {
                    boolean[] zArr = new boolean[1];
                    w66Var.b(R.drawable.msg_block2, oo6.a0(null, null, zArr[0] ? 2131751280 : 2131751279, o6e.G0(L0, zArr, null)), new Runnable(k08Var) { // from class: qz7
                        public final /* synthetic */ k08 b;

                        {
                            this.b = k08Var;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b6 = b2;
                            String str2 = L0;
                            k08 k08Var2 = this.b;
                            switch (b6) {
                                case 0:
                                    k08Var2.K0(str2);
                                    break;
                                default:
                                    k08Var2.K0(str2);
                                    break;
                            }
                        }
                    }, false);
                    w66Var.H();
                }
                final byte b6 = 0;
                w66Var.b(R.drawable.msg_share, oo6.M0(2131745015, null), new Runnable(k08Var) { // from class: rz7
                    public final /* synthetic */ k08 b;

                    {
                        this.b = k08Var;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b6) {
                            case 0:
                                this.b.Q0(i2, hh7Var, arrayList2);
                                break;
                            default:
                                this.b.Q0(i2, hh7Var, arrayList2);
                                break;
                        }
                    }
                }, false);
                int[] iArr = new int[2];
                k08Var.fragmentView.getLocationInWindow(iArr);
                int R0 = k08Var.R0() + iArr[1];
                int M = an.M(72.0f) + ((k08Var.fragmentView.getRootView().getHeight() - iArr[1]) - k08Var.fragmentView.getHeight()) + k08Var.K;
                float M2 = (r2 - an.M(16.0f)) / ph4Var.getWidth();
                float M3 = an.M(22.0f) / M2;
                w66Var.Z(new d08(M3, M2, k08Var.getThemedColor(fqd.X5)));
                w66Var.C = an.M(22.0f);
                w66Var.y = true;
                w66Var.z = true;
                w66Var.D = 0.5f;
                w66Var.l = (int) M3;
                w66Var.k = 0;
                w66Var.u = true;
                w66Var.v = true;
                w66Var.S = true;
                w66Var.b0 = M2;
                w66Var.c0 = true;
                w66Var.a0 = true;
                w66Var.W = R0;
                w66Var.X = M;
                w66Var.o0 = true;
                w66Var.g0 = true;
                w66Var.c0();
            } else if (k08Var.getParentActivity() != null) {
                Point point = an.q;
                if (point.x <= point.y) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("chat_id", -hh7.E0(hh7Var2.k));
                    bundle2.putInt("message_id", hh7Var2.i1());
                    if (k08Var.getMessagesController().C(bundle2, k08Var, null, null)) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, k08Var.resourceProvider, k08Var.getParentActivity());
                        if (z) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.a(k08Var.N0(12, new Runnable(k08Var) { // from class: vz7
                                public final /* synthetic */ k08 b;

                                {
                                    this.b = k08Var;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b7 = b2;
                                    hh7 hh7Var3 = hh7Var2;
                                    int i4 = i;
                                    k08 k08Var2 = this.b;
                                    switch (b7) {
                                        case 0:
                                            k08Var2.finishPreviewFragment();
                                            k08Var2.V1(i4, hh7Var3, true);
                                            break;
                                        default:
                                            k08Var2.finishPreviewFragment();
                                            k08Var2.V1(i4, hh7Var3, false);
                                            break;
                                    }
                                }
                            }, new Runnable(k08Var) { // from class: vz7
                                public final /* synthetic */ k08 b;

                                {
                                    this.b = k08Var;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b7 = b;
                                    hh7 hh7Var3 = hh7Var2;
                                    int i4 = i;
                                    k08 k08Var2 = this.b;
                                    switch (b7) {
                                        case 0:
                                            k08Var2.finishPreviewFragment();
                                            k08Var2.V1(i4, hh7Var3, true);
                                            break;
                                        default:
                                            k08Var2.finishPreviewFragment();
                                            k08Var2.V1(i4, hh7Var3, false);
                                            break;
                                    }
                                }
                            }), hyg.o(-1, 64));
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new l8(k08Var.getParentActivity(), k08Var.resourceProvider), hyg.o(-1, 8));
                        }
                        final String L02 = k08Var.L0(i, hh7Var2);
                        if (L02 != null) {
                            boolean z2 = !z;
                            boolean[] zArr2 = new boolean[1];
                            String a0 = oo6.a0(null, null, zArr2[0] ? 2131751280 : 2131751279, o6e.G0(L02, zArr2, null));
                            Runnable runnable3 = new Runnable(k08Var) { // from class: qz7
                                public final /* synthetic */ k08 b;

                                {
                                    this.b = k08Var;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b62 = b;
                                    String str2 = L02;
                                    k08 k08Var2 = this.b;
                                    switch (b62) {
                                        case 0:
                                            k08Var2.K0(str2);
                                            break;
                                        default:
                                            k08Var2.K0(str2);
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
                        L1(actionBarPopupWindow$ActionBarPopupWindowLayout3, !z && L02 == null, true, R.drawable.msg_share, oo6.M0(i3, str), new Runnable(this) { // from class: rz7
                            public final /* synthetic */ k08 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                switch (b7) {
                                    case 0:
                                        this.b.Q0(i, hh7Var2, arrayList2);
                                        break;
                                    default:
                                        this.b.Q0(i, hh7Var2, arrayList2);
                                        break;
                                }
                            }
                        });
                        V0();
                        View view2 = this.fragmentView;
                        if (view2 != null && view2.getWidth() != 0) {
                            if (this.I0 == null) {
                                wb wbVar = new wb(b3, getParentActivity(), this);
                                this.I0 = wbVar;
                                wbVar.setForeground(new ColorDrawable(fr2.p(getThemedColor(fqd.X5), 100)));
                                this.I0.setImportantForAccessibility(2);
                                this.I0.setOnClickListener(new iz7(this, (byte) 1));
                                ((FrameLayout) this.fragmentView).addView(this.I0, hyg.c(-1.0f, -1));
                            }
                            int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
                            int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
                            Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                            createBitmap.eraseColor(getThemedColor(fqd.X5));
                            Canvas canvas = new Canvas(createBitmap);
                            canvas.scale(0.11111111f, 0.11111111f);
                            this.I0.setVisibility(8);
                            this.fragmentView.draw(canvas);
                            Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / q28.J2));
                            this.I0.setBackground(new BitmapDrawable(getParentActivity().getResources(), createBitmap));
                            this.I0.setAlpha(0.0f);
                            this.I0.setVisibility(0);
                            this.I0.bringToFront();
                            X1(false);
                        }
                        B0(i, hh7Var2);
                        qx1 qx1Var = new qx1(bundle);
                        if (presentFragmentAsPreviewWithMenu(qx1Var, actionBarPopupWindow$ActionBarPopupWindowLayout3)) {
                            qx1Var.sa = true;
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
        g08[] g08VarArr = this.b;
        g08 g08Var = g08VarArr[i];
        if (g08Var.l == null) {
            return;
        }
        if (!this.Q) {
            boolean z3 = g08Var.H;
            if (i == 0) {
                if (z3) {
                    str = oo6.M0(2131747865, null);
                }
            } else if (z3) {
                str = oo6.M0(2131747865, null);
            } else if (g08Var.h != null) {
                g08 g08Var2 = g08VarArr[1];
                f08 f08Var = g08Var2.h;
                int i2 = -1;
                if (f08Var != null && f08Var.getChildCount() != 0) {
                    int round = Math.round(T0(1));
                    for (int i3 = 0; i3 < g08Var2.h.getChildCount(); i3++) {
                        View childAt = g08Var2.h.getChildAt(i3);
                        g08Var2.h.getClass();
                        int U = RecyclerView.U(childAt);
                        if (U >= 0 && childAt.getBottom() > an.M(1.0f) + round && (i2 < 0 || U < i2)) {
                            i2 = U;
                        }
                    }
                }
                if (i2 > 0) {
                    int i4 = 0;
                    for (int i5 = 0; i5 < i2; i5++) {
                        zae G = g08Var.h.j3.G(i5);
                        if (G != null) {
                            Object obj = G.H;
                            if (obj instanceof hh7) {
                                TLRPC.Message message = ((hh7) obj).k;
                                if (g08Var.J != null) {
                                    a2c a2cVar = new a2c();
                                    a2cVar.date = message.date;
                                    a2cVar.id = message.id;
                                    if (!d1(a2cVar, g08Var.J)) {
                                    }
                                    i4++;
                                } else {
                                    if (!g08Var.f.contains(M1(message))) {
                                    }
                                    i4++;
                                }
                            }
                        }
                    }
                    if (i4 > 0) {
                        str = oo6.a0(null, null, 2131747864, Integer.valueOf(i4));
                    }
                }
            }
            z2 = str != null;
            if (z2) {
                TextView textView = g08Var.o;
                if (textView != null && !TextUtils.equals(textView.getText(), str)) {
                    g08Var.o.setText(str);
                    i08 i08Var = g08Var.l;
                    if (i08Var.isInLayout()) {
                        i08Var.post(new o47(i08Var, (byte) 21));
                    }
                }
                g08Var.l.setContentDescription(str);
            }
            bool = g08Var.p;
            if (bool == null && bool.booleanValue() == z2) {
                return;
            }
            g08Var.p = Boolean.valueOf(z2);
            g08Var.l.animate().cancel();
            i08 i08Var2 = g08Var.l;
            if (z) {
                i08Var2.setAlpha(z2 ? 1.0f : 0.0f);
                g08Var.l.setScaleX(z2 ? 1.0f : 0.7f);
                g08Var.l.setScaleY(z2 ? 1.0f : 0.7f);
                g08Var.l.setTranslationY(z2 ? 0.0f : -an.M(10.0f));
                g08Var.l.setVisibility(z2 ? 0 : 4);
                return;
            }
            if (!z2) {
                i08Var2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(-an.M(10.0f)).setDuration(320L).setInterpolator(c93.h).withEndAction(new o47(g08Var, (byte) 23)).start();
                return;
            }
            if (i08Var2.getVisibility() != 0) {
                g08Var.l.setAlpha(0.0f);
                g08Var.l.setScaleX(0.7f);
                g08Var.l.setScaleY(0.7f);
                g08Var.l.setTranslationY(-an.M(10.0f));
            }
            g08Var.l.setVisibility(0);
            g08Var.l.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(c93.h).withEndAction(null).start();
            return;
        }
        str = null;
        if (str != null) {
        }
        if (z2) {
        }
        bool = g08Var.p;
        if (bool == null) {
        }
        g08Var.p = Boolean.valueOf(z2);
        g08Var.l.animate().cancel();
        i08 i08Var22 = g08Var.l;
        if (z) {
        }
    }

    @Override // iw6
    public final eb5 k() {
        return getBaseSimpleGlass().e();
    }

    public final void k1() {
        int P0 = P0();
        byte b = 1;
        if (P0 != 2) {
            byte b2 = 3;
            if (P0 == 3) {
                t0(true);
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
            b1d b1dVar = new b1d();
            b1dVar.category_ids.addAll(hashSet);
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(b1dVar, new tn7(this, b1dVar, b2)), this.classGuid);
            return;
        }
        if (this.n0 == 0) {
            if (this.s0 == null) {
                this.s0 = c2();
            }
            HashSet hashSet2 = new HashSet();
            ArrayList d = b18.d(this.currentAccount);
            int size = d.size();
            int i = 0;
            while (i < size) {
                Object obj = d.get(i);
                i++;
                hashSet2.add(Integer.valueOf(((cp7) obj).a));
            }
            HashSet hashSet3 = new HashSet(this.o0);
            hashSet3.retainAll(hashSet2);
            b18.n(this.currentAccount, hashSet2, hashSet3);
            this.n0 = (byte) 2;
            g2(this.b[1]);
            h2(true);
            b18.l(this.currentAccount, new lz7(this, b));
        }
    }

    public final void k2(int i) {
        FrameLayout frameLayout;
        if ((i == 0 || i == 1) && (frameLayout = this.b[i].k) != null) {
            frameLayout.setTranslationY(T0(i) - an.M(4.0f));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ void l1(TLObject tLObject, g08 g08Var) {
        int i;
        int i2;
        ArrayList arrayList;
        boolean z;
        f08 f08Var;
        if (this.h) {
            return;
        }
        if (tLObject instanceof lic) {
            b18.a(this.currentAccount, b18.p((lic) tLObject));
        }
        g08Var.F = false;
        ArrayList arrayList2 = g08Var.a;
        if (g08Var.t && g08Var.y) {
            return;
        }
        boolean X0 = X0(g08Var);
        if (X0 && (f08Var = g08Var.h) != null) {
            if (f08Var.getChildCount() > 0) {
                i = g08Var.h.i3.K0();
                View m = i >= 0 ? g08Var.h.i3.m(i) : null;
                if (m != null) {
                    i2 = m.getTop() - g08Var.h.getPaddingTop();
                }
            } else {
                i = 0;
                i2 = 0;
            }
            if (tLObject instanceof mic) {
                return;
            }
            mic micVar = (mic) tLObject;
            y0(micVar.users, micVar.chats);
            a2c a2cVar = micVar.read_max_position;
            if (a2cVar != null && d1(a2cVar, g08Var.J)) {
                g08Var.J = micVar.read_max_position;
            }
            ArrayList<TLRPC.Message> arrayList3 = micVar.messages;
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
                    HashSet hashSet = g08Var.b;
                    StringBuilder sb = new StringBuilder();
                    arrayList = arrayList2;
                    sb.append(hh7.E0(message2));
                    sb.append(":");
                    sb.append(message2.id);
                    if (hashSet.contains(sb.toString())) {
                        z = true;
                        break;
                    }
                }
                arrayList2 = arrayList;
            }
            if (X0 && !z && micVar.messages.size() >= 30) {
                g08Var.H = true;
                j2(1, true);
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList<TLRPC.Message> arrayList5 = micVar.messages;
            int size2 = arrayList5.size();
            int i4 = 0;
            int i5 = 0;
            while (i5 < size2) {
                TLRPC.Message message3 = arrayList5.get(i5);
                i5++;
                TLRPC.Message message4 = message3;
                int size3 = arrayList.size();
                if (q0(g08Var, message4, i4)) {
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
            if (X0 && g08Var.J == null) {
                g08Var.f.addAll(arrayList4);
            }
            f2(g08Var);
            Q1(1);
            f08 f08Var2 = g08Var.h;
            if (f08Var2 != null) {
                f08Var2.j3.O(false);
                if (X0 && i >= 0) {
                    g08Var.h.i3.g1(i + i4, i2);
                }
                g08Var.h.post(new kz7(this, (byte) 3));
                return;
            }
            return;
        }
        i = -1;
        i2 = 0;
        if (tLObject instanceof mic) {
        }
    }

    public final void l2(int i) {
        g08 g08Var;
        String str;
        g08 g08Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        f08 f08Var = g08Var2.h;
        int i2 = 0;
        while (f08Var != null && i2 < f08Var.getChildCount()) {
            View childAt = f08Var.getChildAt(i2);
            if (childAt instanceof ph4) {
                ph4 ph4Var = (ph4) childAt;
                if (ph4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    hh7 message = ph4Var.getMessage();
                    float y = childAt.getY() + f08Var.getTranslationY();
                    ni4 ni4Var = (ni4) g08Var2.d.get(M1(message.k));
                    long E0 = hh7.E0(message.k);
                    Integer num = (Integer) g08Var2.e.get(M1(message.k));
                    int intValue = num != null ? num.intValue() : message.i1();
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = f08Var.getPaddingTop();
                    g08Var = g08Var2;
                    float height2 = f08Var.getHeight() - Math.max(f08Var.getPaddingBottom(), this.S);
                    if (ni4Var == null) {
                        ni4Var = K0;
                    }
                    hh7 message2 = ph4Var.getMessage();
                    if (e1(i, message2)) {
                        h08 h08Var = (h08) this.a0.get(I1(i, message2));
                        str = (!ph4Var.b0 || ph4Var.G0 <= ph4Var.H0 || (h08Var != null && h08Var.b >= 1.0f)) ? "whole" : "cut";
                    } else {
                        str = "card";
                    }
                    oi4 a = nsg.a(E0, intValue, j, y, height, paddingTop, height2, new ni4(ni4Var.a, ni4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    g08Var2 = g08Var;
                }
            }
            g08Var = g08Var2;
            i2++;
            g08Var2 = g08Var;
        }
        this.c0[i].a.d(arrayList);
    }

    public final void m1(TLObject tLObject) {
        if (this.h) {
            return;
        }
        this.n = false;
        boolean z = tLObject instanceof TL_feed.TL_interestCategories;
        g08[] g08VarArr = this.b;
        if (!z) {
            this.r = true;
            g2(g08VarArr[0]);
            return;
        }
        TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
        int i = this.currentAccount;
        b18 e = b18.e(i);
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
        g2(g08VarArr[0]);
    }

    public final void m2() {
        yt1 yt1Var;
        if (this.H == null || (yt1Var = this.x) == null) {
            return;
        }
        int currentPosition = yt1Var.getCurrentPosition();
        float positionAnimated = this.x.getPositionAnimated();
        float f = currentPosition;
        float V1 = an.V1(U1(currentPosition), U1(positionAnimated > f ? currentPosition + 1 : currentPosition - 1), Math.abs(positionAnimated - f));
        float M = an.M(48.0f);
        float R0 = (R0() - an.M(9.0f)) - V1;
        float U0 = U0();
        this.H.setTranslationY(an.V1(R0, U0, this.I));
        this.x.setTranslationY((U0 - R0) * this.I);
        float V12 = an.V1(1.0f - (V1 / M), 1.0f, this.I);
        this.H.setAlpha(V12);
        this.H.setVisibility(V12 > 0.0f ? 0 : 4);
        this.H.setBlurredBackgroundVisibility(this.I);
        this.H.setTranslationZ(this.I > 0.0f ? an.M(1.0f) : 0.0f);
        float f2 = 1.0f - this.I;
        yz7 yz7Var = this.y;
        if (yz7Var != null) {
            yz7Var.setAlpha(f2);
        }
        u3b u3bVar = this.W;
        if (u3bVar != null) {
            u3bVar.setAlpha(f2);
            this.W.setVisibility(f2 > 0.0f ? 0 : 4);
            o3b o3bVar = this.simpleActionBar;
            if (o3bVar != null) {
                o3bVar.setMenuPillAlpha(f2);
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

    /* JADX WARN: Code restructure failed: missing block: B:110:0x01e8, code lost:
    
        r1 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n1(TLObject tLObject, g08 g08Var, int i, boolean z, String str, boolean z2) {
        boolean z3;
        int i2;
        int i3;
        int i4;
        byte b;
        boolean z4;
        f08 f08Var;
        zz7 zz7Var;
        f08 f08Var2;
        f08 f08Var3;
        ArrayList<w1c> arrayList;
        int i5;
        TLRPC.Message message;
        if (this.h) {
            return;
        }
        if (tLObject instanceof lic) {
            b18.a(this.currentAccount, b18.p((lic) tLObject));
        }
        boolean z5 = false;
        g08Var.t = false;
        if (g08Var.x) {
            g08Var.x = false;
            y1(i, true);
            return;
        }
        if (g08Var.B) {
            g08Var.A |= z;
            y1(i, false);
            return;
        }
        if (i == 2 && !str.equals(this.U)) {
            if (TextUtils.isEmpty(this.U) || this.V != null) {
                g2(g08Var);
                return;
            } else {
                y1(i, true);
                return;
            }
        }
        boolean z6 = z2 || !g08Var.u;
        g08Var.u = true;
        g08Var.y = false;
        if (z2 && ((tLObject instanceof TL_feed.ForYouFeed) || (tLObject instanceof mic))) {
            D0(i);
        }
        int i6 = -1;
        if (tLObject instanceof TL_feed.ForYouFeed) {
            TL_feed.ForYouFeed forYouFeed = (TL_feed.ForYouFeed) tLObject;
            Long valueOf = (forYouFeed.flags & 1) != 0 ? Long.valueOf(forYouFeed.recommendation_id) : null;
            y0(forYouFeed.users, forYouFeed.chats);
            i2 = forYouFeed.items.size();
            ArrayList<w1c> arrayList2 = forYouFeed.items;
            int size = arrayList2.size();
            int i7 = 0;
            i3 = 0;
            int i8 = 0;
            while (i8 < size) {
                w1c w1cVar = arrayList2.get(i8);
                i8++;
                w1c w1cVar2 = w1cVar;
                if (w1cVar2 instanceof y1c) {
                    y1c y1cVar = (y1c) w1cVar2;
                    i7++;
                    w0(g08Var, Collections.singletonList(y1cVar.message), new ni4(valueOf, i7, "preview"));
                    if (q0(g08Var, y1cVar.message, i6)) {
                        i3++;
                    }
                } else if (w1cVar2 instanceof z1c) {
                    ArrayList<TLRPC.Message> arrayList3 = ((z1c) w1cVar2).messages;
                    if (arrayList3 != null) {
                        i7++;
                        w0(g08Var, arrayList3, new ni4(valueOf, i7, "preview"));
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
                    if (q0(g08Var, message, i5)) {
                        i3++;
                    }
                    if (arrayList3 != null) {
                        int size3 = arrayList3.size();
                        int i10 = 0;
                        while (i10 < size3) {
                            TLRPC.Message message3 = arrayList3.get(i10);
                            i10++;
                            TLRPC.Message message4 = message3;
                            ArrayList<w1c> arrayList4 = arrayList2;
                            if (message4 != message) {
                                q0(g08Var, message4, -1);
                            }
                            arrayList2 = arrayList4;
                        }
                    }
                } else {
                    arrayList = arrayList2;
                    if ((w1cVar2 instanceof x1c) && i == 0 && !this.s && !W0(g08Var)) {
                        g08Var.a.add(w1cVar2);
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
        } else if (tLObject instanceof mic) {
            mic micVar = (mic) tLObject;
            y0(micVar.users, micVar.chats);
            a2c a2cVar = micVar.read_max_position;
            if (a2cVar != null && d1(a2cVar, g08Var.J)) {
                g08Var.J = micVar.read_max_position;
            }
            i2 = micVar.messages.size();
            ArrayList<TLRPC.Message> arrayList5 = micVar.messages;
            int size4 = arrayList5.size();
            int i11 = 0;
            i3 = 0;
            while (i11 < size4) {
                TLRPC.Message message5 = arrayList5.get(i11);
                i11++;
                if (q0(g08Var, message5, -1)) {
                    i3++;
                }
            }
            a2c a2cVar2 = micVar.min_position;
            if (a2cVar2 != null) {
                g08Var.I = a2cVar2;
            } else if (!micVar.messages.isEmpty()) {
                TLRPC.Message message6 = (TLRPC.Message) w50.g(1, micVar.messages);
                a2c a2cVar3 = new a2c();
                g08Var.I = a2cVar3;
                a2cVar3.date = message6.date;
                a2cVar3.peer = message6.peer_id;
                a2cVar3.id = message6.id;
            }
            z3 = false;
        } else {
            if (!(tLObject instanceof nic)) {
                g08Var.w = true;
                g08Var.A = z;
                if (g08Var.C) {
                    g08Var.H = true;
                }
            }
            z3 = false;
            i2 = 0;
            i3 = 0;
        }
        g08Var.C = z3;
        if (!g08Var.w) {
            if (i != 2) {
                if (i == 0) {
                }
                g08Var.v = r1;
                if (i != 0 || i == 1) {
                    Q1(i);
                }
            }
            boolean z7 = true;
            g08Var.v = z7;
            if (i != 0) {
            }
            Q1(i);
        }
        boolean z8 = z6 & ((g08Var.w || g08Var.h == null) ? false : true);
        if (z8) {
            i4 = 0;
            g08Var.h.j3.O(false);
        } else {
            i4 = 0;
            g2(g08Var);
        }
        if (z2 && !g08Var.w && (f08Var3 = g08Var.h) != null) {
            f08Var3.B0(i4);
        }
        if (i == 0 && !g08Var.w && (z2 || z8)) {
            this.i0 = System.currentTimeMillis();
            wp7.w1(this.currentAccount).d4.edit().putLong("news_for_you_viewed", this.i0).remove("news_for_you_post").apply();
        }
        if (z8 && (f08Var2 = g08Var.h) != null) {
            f08Var2.getViewTreeObserver().addOnPreDrawListener(new jb(f08Var2, (byte) 6));
            f08Var2.invalidate();
        }
        if (!z2 || (zz7Var = g08Var.j) == null) {
            b = 0;
        } else {
            b = 0;
            zz7Var.setRefreshing(false);
        }
        if (i == 1 && (f08Var = g08Var.h) != null) {
            f08Var.post(new uz7(this, g08Var, b));
        }
        if (i == 0) {
            if (z2 && !this.f && !W0(g08Var)) {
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
        f08 f08Var4 = g08Var.h;
        if (f08Var4 != null) {
            f08Var4.post(new jz7(this, i, (byte) 3));
        }
    }

    public final m08 o0(int i) {
        if (i < 0) {
            return null;
        }
        m08[] m08VarArr = this.y0;
        if (i >= m08VarArr.length) {
            return null;
        }
        if (m08VarArr[i] == null) {
            m08VarArr[i] = new m08(this.currentAccount, i == 0);
        }
        return m08VarArr[i];
    }

    public final void o1(g08 g08Var, int i, hs7 hs7Var) {
        if (this.h) {
            return;
        }
        g08Var.D = false;
        g08Var.E = true;
        if (hs7Var != null) {
            ArrayList arrayList = hs7Var.c;
            ArrayList arrayList2 = hs7Var.b;
            ArrayList arrayList3 = hs7Var.a;
            if (!arrayList2.isEmpty()) {
                getMessagesController().q4(arrayList2, true);
            }
            if (!arrayList.isEmpty()) {
                getMessagesController().j4(arrayList, true);
            }
            if (i == 0 && this.i0 == 0) {
                this.i0 = hs7Var.f;
            }
            boolean z = i == 0 && !arrayList3.isEmpty() && Math.max(0L, System.currentTimeMillis() - this.i0) >= 3600000;
            if (z && !g08Var.u) {
                g08Var.A = true;
            }
            if (g08Var.a.isEmpty() && !arrayList3.isEmpty() && !z) {
                int size = arrayList3.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList3.get(i2);
                    i2++;
                    q0(g08Var, (TLRPC.Message) obj, -1);
                }
                g08Var.I = hs7Var.d;
                g08Var.J = hs7Var.e;
                g08Var.u = true;
                f08 f08Var = g08Var.h;
                if (f08Var != null) {
                    f08Var.j3.O(false);
                    if (i == 0) {
                        f08 f08Var2 = this.b[0].h;
                        String string = wp7.w1(this.currentAccount).d4.getString("news_for_you_post", null);
                        if (f08Var2 != null) {
                            kce kceVar = f08Var2.j3;
                            if (string != null) {
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= kceVar.H.size()) {
                                        break;
                                    }
                                    zae G = kceVar.G(i3);
                                    if (G != null) {
                                        Object obj2 = G.H;
                                        if ((obj2 instanceof hh7) && string.equals(M1(((hh7) obj2).k))) {
                                            f08Var2.i3.g1(i3, wp7.w1(this.currentAccount).d4.getInt("news_for_you_offset", 0));
                                            break;
                                        }
                                    }
                                    i3++;
                                }
                            }
                        }
                    }
                    g08Var.h.post(new jz7(this, i, (byte) 4));
                }
                A1(i);
                return;
            }
        }
        if (!g08Var.u) {
            y1(i, false);
        } else if (g08Var.G) {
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
        ww5 ww5Var = this.parentLayout;
        if (ww5Var == null || !((ActionBarLayout) ww5Var).w()) {
            a1();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        int i = 0;
        if (!super.onFragmentCreate()) {
            return false;
        }
        getNotificationCenter().b(this, q28.Q);
        byte b = 1;
        getNotificationCenter().b(this, 1);
        getNotificationCenter().b(this, q28.R);
        getNotificationCenter().b(this, q28.S);
        getNotificationCenter().b(this, q28.W3);
        this.t0 = getMessagesController().L3();
        getNotificationCenter().b(this, q28.r);
        w1();
        this.k0 = b18.e(this.currentAccount).c ? 1 : 0;
        int i2 = this.currentAccount;
        ConnectionsManager.getInstance(i2).sendRequest(new sqc((byte) 16), new vy0(i2, (byte) 3));
        this.i0 = wp7.w1(this.currentAccount).d4.getLong("news_for_you_viewed", 0L);
        while (true) {
            li4[] li4VarArr = this.c0;
            if (i >= li4VarArr.length) {
                break;
            }
            li4VarArr[i] = new li4(this.currentAccount, i == 2 ? "search" : i == 1 ? "added" : "feed");
            i++;
        }
        an.i3(this.d0, 100L);
        String i3 = mi4.i(this.currentAccount);
        if (i3 != null) {
            mi4.e.postRunnable(new gz2(i3, b));
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        HashMap hashMap = this.G0;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            getFileLoader().f(((j08) it.next()).b);
        }
        hashMap.clear();
        a1();
        this.h = true;
        an.r(this.d0);
        wi4 wi4Var = this.e0;
        wi4Var.e &= wi4Var.d;
        wi4Var.b();
        for (li4 li4Var : this.c0) {
            li4Var.a.b(false);
            li4Var.a();
        }
        a8b a8bVar = this.Y.c;
        if (a8bVar != null) {
            a8bVar.d();
        }
        Iterator it2 = this.Z.values().iterator();
        while (it2.hasNext()) {
            a8b a8bVar2 = ((h08) it2.next()).c;
            if (a8bVar2 != null) {
                a8bVar2.d();
            }
        }
        Iterator it3 = this.a0.values().iterator();
        while (it3.hasNext()) {
            a8b a8bVar3 = ((h08) it3.next()).c;
            if (a8bVar3 != null) {
                a8bVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.j1.d.remove(this);
        }
        kz7 kz7Var = this.V;
        if (kz7Var != null) {
            an.r(kz7Var);
        }
        getNotificationCenter().n(this, q28.Q);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, q28.R);
        getNotificationCenter().n(this, q28.S);
        getNotificationCenter().n(this, q28.W3);
        getNotificationCenter().n(this, q28.r);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (g08 g08Var : this.b) {
            uz7 uz7Var = g08Var.K;
            if (uz7Var != null) {
                an.r(uz7Var);
                g08Var.K.run();
            }
            g08Var.h = null;
            g08Var.i = null;
            g08Var.j = null;
            g08Var.k = null;
            g08Var.l = null;
            g08Var.m = null;
            g08Var.n = null;
            g08Var.o = null;
            g08Var.p = null;
            g08Var.q = null;
            g08Var.r = null;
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
        yt1 yt1Var;
        super.onResume();
        ww5 ww5Var = this.parentLayout;
        if (ww5Var == null || !((ActionBarLayout) ww5Var).w()) {
            a1();
        }
        C0();
        if (!this.g0 || (yt1Var = this.x) == null) {
            return;
        }
        A1(yt1Var.getCurrentPosition());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            ab5 ab5Var = this.a;
            if (ab5Var != null) {
                ab5Var.a(getThemedColor(fqd.X5));
            }
            lp3 lp3Var = this.H;
            if (lp3Var != null) {
                lp3Var.updateColors();
            }
            getThemedColor(fqd.h6);
            for (int i = 0; i < 2; i++) {
                g08 g08Var = this.b[i];
                int i2 = fqd.Bi;
                int themedColor = getThemedColor(i2);
                TextView textView = g08Var.o;
                if (textView != null) {
                    textView.setTextColor(themedColor);
                }
                ImageView imageView = g08Var.n;
                if (imageView != null) {
                    imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                }
                LinearLayout linearLayout = g08Var.m;
                if (linearLayout != null) {
                    int M = an.M(19.0f);
                    int themedColor2 = getThemedColor(fqd.xi);
                    int q1 = fqd.q1(0.18f, getThemedColor(i2));
                    linearLayout.setBackground(fqd.h0(M, M, M, M, themedColor2, q1, q1));
                }
            }
        } catch (Exception e) {
            lk4.g(e, true);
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
        wb wbVar = this.I0;
        if (wbVar == null || wbVar.getVisibility() != 0) {
            return;
        }
        wb wbVar2 = this.I0;
        if (z) {
            f = 1.0f - f;
        }
        wbVar2.setAlpha(f);
    }

    public final /* synthetic */ qh4 p1(Context context, boolean z) {
        return new qh4(this.resourceProvider, context, !z);
    }

    @Override // e7f
    public final void q(h8f h8fVar) {
        int i = h8fVar.a.f(8).d;
        if (this.S == i) {
            return;
        }
        this.S = i;
        h2(false);
    }

    public final boolean q0(g08 g08Var, TLRPC.Message message, int i) {
        int i2 = 0;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = hh7.E0(message) + ":" + message.id;
            HashSet hashSet = g08Var.b;
            ArrayList arrayList = g08Var.a;
            if (hashSet.add(str)) {
                hh7 hh7Var = new hh7(this.currentAccount, message, false, false);
                byte b = 1;
                if (g08Var == this.b[2]) {
                    hh7Var.Y5(this.U, true);
                }
                HashMap hashMap = g08Var.e;
                String M1 = M1(message);
                int i3 = message.id;
                Integer num = (Integer) hashMap.get(M1);
                if (num == null || i3 < num.intValue()) {
                    hashMap.put(M1, Integer.valueOf(i3));
                }
                if (message.grouped_id != 0) {
                    long E0 = hh7.E0(hh7Var.k);
                    long j = hh7Var.k.grouped_id;
                    while (true) {
                        IdentityHashMap identityHashMap = g08Var.c;
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        if (obj instanceof hh7) {
                            hh7 hh7Var2 = (hh7) obj;
                            TLRPC.Message message2 = hh7Var2.k;
                            if (message2.grouped_id == j && hh7.E0(message2) == E0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(hh7Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = cz6.s(hh7Var2);
                                }
                                arrayList2.add(hh7Var);
                                Collections.sort(arrayList2, new ev7(b));
                                if (!TextUtils.isEmpty(hh7Var2.k.message) || TextUtils.isEmpty(hh7Var.k.message)) {
                                    hh7Var = hh7Var2;
                                } else {
                                    identityHashMap.remove(hh7Var2);
                                    arrayList.set(i2, hh7Var);
                                }
                                identityHashMap.put(hh7Var, arrayList2);
                                return true;
                            }
                        }
                        i2++;
                    }
                }
                if (i < 0) {
                    arrayList.add(hh7Var);
                    return true;
                }
                arrayList.add(i, hh7Var);
                return true;
            }
        }
        return false;
    }

    public final void q1(TLObject tLObject, b1d b1dVar) {
        if (this.h) {
            return;
        }
        this.f = false;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            HashSet hashSet = this.e;
            hashSet.clear();
            hashSet.addAll(b1dVar.category_ids);
            int i = this.currentAccount;
            ArrayList<Integer> arrayList = b1dVar.category_ids;
            TL_feed.TL_interestCategories f = b18.f(i);
            if (f != null) {
                f.selected = new ArrayList<>(arrayList);
                b18.e(i).r(i);
            }
            this.s = true;
            g08[] g08VarArr = this.b;
            for (int size = g08VarArr[0].a.size() - 1; size >= 0; size--) {
                if (g08VarArr[0].a.get(size) instanceof x1c) {
                    g08VarArr[0].a.remove(size);
                }
            }
            g2(g08VarArr[0]);
            p51 Q = w51.b0(this).Q(R.raw.contact_check, 36, oo6.M0(2131747866, null));
            t41 t41Var = Q.e;
            Q.l = true;
            t41Var.pillStyle = true;
            t41Var.f();
            if (t41Var instanceof w41) {
                int themedColor = getThemedColor(fqd.qj);
                ((w41) t41Var).a.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, Color.red(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.green(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.blue(themedColor), 0.33333334f, 0.33333334f, 0.33333334f, 0.0f, 0.0f}));
            }
            Q.j();
        } else {
            uwb.v(null, 2131747867, w51.b0(this), null);
        }
        h2(true);
    }

    public final void r1() {
        xp5.V0(getParentActivity(), this, this.resourceProvider, null);
    }

    public final void s0(boolean z) {
        if (this.n0 != 0) {
            return;
        }
        if (this.s0 == null) {
            this.s0 = c2();
        }
        int i = this.currentAccount;
        byte b = 1;
        if (!wp7.w1(i).d4.getBoolean("news_src_archive_answered", false)) {
            wp7.w1(i).d4.edit().putBoolean("news_src_archive_answered", true).apply();
        }
        b18 e = b18.e(i);
        e.a = z;
        e.q(i);
        if (b2() != 2) {
            this.n0 = (byte) 1;
        }
        this.r0 = false;
        g2(this.b[1]);
        b18.l(this.currentAccount, new lz7(this, b));
    }

    public final void s1(w66 w66Var, l08 l08Var) {
        w66Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = l08Var.b;
            w51 b0 = w51.b0(this);
            bqd bqdVar = this.resourceProvider;
            kz7 kz7Var = new kz7(this, (byte) 6);
            tz7 tz7Var = new tz7(this, l08Var, (byte) 3);
            int i2 = as9.u1;
            if (parentActivity == null) {
                return;
            }
            t8d t8dVar = new t8d();
            byte[] bArr = tL_sponsoredMessage.random_id;
            t8dVar.random_id = bArr;
            t8dVar.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(t8dVar, new fd5(parentActivity, bqdVar, 0L, bArr, tz7Var, b0, kz7Var, i));
        }
    }

    public final void t0(boolean z) {
        if (this.w0) {
            return;
        }
        if (z) {
            b18.o(this.currentAccount, this.x0);
        }
        int i = this.currentAccount;
        byte b = 0;
        if (!wp7.w1(i).d4.getBoolean("news_tr_answered", false)) {
            wp7.w1(i).d4.edit().putBoolean("news_tr_answered", true).apply();
        }
        b18 e = b18.e(i);
        e.d = z;
        e.q(i);
        this.w0 = true;
        g2(this.b[0]);
        h2(true);
        if (z) {
            b18.k(this.currentAccount, new lz7(this, b));
        } else {
            an.i3(new kz7(this, (byte) 4), 420L);
        }
        v0();
    }

    public final /* synthetic */ void t1() {
        if (this.w0) {
            return;
        }
        this.v0 = true;
        HashSet hashSet = this.x0;
        hashSet.clear();
        HashSet g = b18.g(this.currentAccount);
        if (g == null) {
            g = b18.c(this.currentAccount);
        }
        hashSet.addAll(g);
        hashSet.remove(q18.l(this.currentAccount));
        g2(this.b[0]);
        h2(true);
    }

    public final void u0(int i) {
        View m;
        float Z0;
        c08 c08Var = this.b0[i];
        f08 f08Var = this.b[i].h;
        if (c08Var == null || f08Var == null || (m = f08Var.i3.m(c08Var.e)) == null) {
            return;
        }
        boolean z = c08Var.h;
        h08 h08Var = this.Y;
        if (z) {
            float Z02 = Z0(m, -1.0f);
            float f = c08Var.i - (c08Var.j * Z02);
            float f2 = c08Var.k;
            float max = f2 >= 1.0f ? 0.0f : Math.max(0.0f, Math.min(1.0f, (h08Var.a - f2) / (1.0f - f2)));
            float f3 = c08Var.n;
            float f4 = 1.0f - max;
            Z0 = f3 - (Math.max(0.0f, f3 - c08Var.l) * f4);
            float f5 = c08Var.o;
            float max2 = (Math.max(0.0f, c08Var.m - f5) * f4) + f5;
            if (f + Z02 > max2) {
                f = max2 - Z02;
            }
            if (f >= Z0) {
                Z0 = f;
            }
        } else {
            if (!c08Var.d) {
                c08Var.b = Math.round(r2) - ((c08Var.f + c08Var.g) - (Z0(m, h08Var.b) / 2.0f));
                c08Var.d = true;
            }
            Z0 = ((c08Var.f + c08Var.g) - (Z0(m, -1.0f) / 2.0f)) + c08Var.b;
        }
        c08Var.a = Z0;
        c08Var.c = true;
        f08Var.i3.g1(c08Var.e, Math.round(Z0) - f08Var.getPaddingTop());
    }

    public final void u1(String str) {
        if (str.equals(q18.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.x0;
        if (equals) {
            x0h.b(this, ei4.S, q18.l(this.currentAccount), new HashSet(hashSet), null, new lz7(this, (byte) 6));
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
        for (g08 g08Var : this.b) {
            if (g08Var.h != null) {
                for (int i = 0; i < g08Var.h.getChildCount(); i++) {
                    View childAt = g08Var.h.getChildAt(i);
                    if (childAt instanceof ph4) {
                        ((ph4) childAt).D(true);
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
        if (this.h || wp7.w1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false)) {
            return;
        }
        wp7 messagesController = getMessagesController();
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

    @Override // iw6
    public final void x() {
        int currentPosition;
        if (this.R) {
            currentPosition = 2;
        } else {
            yt1 yt1Var = this.x;
            currentPosition = yt1Var != null ? yt1Var.getCurrentPosition() : -1;
        }
        if (currentPosition >= 0) {
            g08[] g08VarArr = this.b;
            if (g08VarArr[currentPosition].h != null) {
                if (currentPosition == 1 && g08VarArr[1].H) {
                    E1(1);
                } else {
                    S1(currentPosition);
                }
            }
        }
    }

    public final void x0(pi4 pi4Var, boolean z, String str) {
        this.e0.a(pi4Var, z, PhotoViewer.D0() && PhotoViewer.s0().W0());
        mi4.c(this.currentAccount, pi4Var, str);
    }

    public final void x1() {
        if (this.n || this.h) {
            return;
        }
        this.n = true;
        this.r = false;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new v0d(), new oz7(this, (byte) 0)), this.classGuid);
    }

    public final void y0(ArrayList arrayList, ArrayList arrayList2) {
        getMessagesController().q4(arrayList, false);
        getMessagesController().j4(arrayList2, false);
        getMessagesStorage().r1(arrayList, arrayList2, true, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y1(int i, boolean z) {
        t0d t0dVar;
        zz7 zz7Var;
        g08 g08Var = this.b[i];
        if (this.h) {
            return;
        }
        if (g08Var.t) {
            g08Var.x |= z;
            return;
        }
        if (z || !g08Var.v) {
            if (i == 2) {
                if (TextUtils.isEmpty(this.U)) {
                    return;
                }
                if (!z && (this.V != null || !g08Var.u)) {
                    return;
                }
            }
            String str = this.U;
            g08Var.y = z;
            g08Var.z = z;
            if (z) {
                g08Var.f.clear();
                g08Var.H = false;
                if (i == 0 || i == 1) {
                    j2(i, true);
                }
            }
            if (z && (zz7Var = g08Var.j) != null) {
                zz7Var.setRefreshing(true);
            }
            g08Var.t = true;
            g08Var.B = false;
            g08Var.w = false;
            g2(g08Var);
            if (z) {
                P1(i);
            }
            boolean z2 = i == 0 && g08Var.A;
            if (i == 0 || i == 2) {
                t0d t0dVar2 = new t0d();
                t0dVar2.limit = 30;
                if (i == 2) {
                    t0dVar2.query = str;
                }
                t0dVar2.refresh = z2;
                g08Var.A = false;
                t0dVar = t0dVar2;
            } else {
                s0d s0dVar = new s0d();
                s0dVar.limit = 30;
                s0dVar.offset_position = z ? null : g08Var.I;
                t0dVar = s0dVar;
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(t0dVar, new jh1(this, g08Var, i, z2, str, z)), this.classGuid);
        }
    }

    public final void z0(int i) {
        this.H0[i] = -1;
        g08 g08Var = this.b[i];
        Iterator it = this.G0.entrySet().iterator();
        while (it.hasNext()) {
            j08 j08Var = (j08) ((Map.Entry) it.next()).getValue();
            if (j08Var.c == i) {
                ArrayList arrayList = g08Var.a;
                hh7 hh7Var = j08Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        i2 = -1;
                        break;
                    } else if (arrayList.get(i2) == hh7Var) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(j08Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void z1(g08 g08Var) {
        f08 f08Var;
        int i;
        int i2;
        if (this.h || (f08Var = g08Var.h) == null) {
            return;
        }
        int K02 = f08Var.i3.K0();
        int M0 = g08Var.h.i3.M0();
        if (K02 >= 0) {
            TLRPC.Message message = null;
            while (K02 <= M0) {
                zae G = g08Var.h.j3.G(K02);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof hh7) {
                        TLRPC.Message message2 = ((hh7) obj).k;
                        if (message == null || (i = message2.date) > (i2 = message.date) || (i == i2 && message2.id > message.id)) {
                            message = message2;
                        }
                    }
                }
                K02++;
            }
            if (message != null) {
                a2c a2cVar = new a2c();
                a2cVar.date = message.date;
                a2cVar.peer = message.peer_id;
                a2cVar.id = message.id;
                if (d1(a2cVar, g08Var.J)) {
                    g08Var.J = a2cVar;
                    ms7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.b(new cn7(messagesStorage, g08Var.I, g08Var.J, (byte) 9));
                    byte b = 1;
                    j2(1, true);
                    uz7 uz7Var = g08Var.K;
                    if (uz7Var != null) {
                        an.r(uz7Var);
                    }
                    uz7 uz7Var2 = new uz7(this, g08Var, b);
                    g08Var.K = uz7Var2;
                    an.i3(uz7Var2, 500L);
                }
            }
        }
    }

    @Override // e7f
    public final void y() {
    }
}
