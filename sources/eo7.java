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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class eo7 extends e implements cl6, fq7, iag {
    public static final bb4 K0 = new bb4(null, 0, null);
    public n39 A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public int E0;
    public yh5 F0;
    public final HashMap G0;
    public rj3 H;
    public final int[] H0;
    public float I;
    public wb I0;
    public ValueAnimator J;
    public bn0 J0;
    public int K;
    public eg8 L;
    public e61 M;
    public Boolean N;
    public un7 O;
    public zja P;
    public boolean Q;
    public boolean R;
    public int S;
    public int T;
    public String U;
    public en7 V;
    public yja W;
    public boolean X;
    public final bo7 Y;
    public final HashMap Z;
    public k25 a;
    public final HashMap a0;
    public final ao7[] b;
    public final wn7[] b0;
    public final ArrayList c;
    public final hm6[] c0;
    public final HashSet d;
    public final en7 d0;
    public final HashSet e;
    public final jb4 e0;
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
    public final jp7 u0;
    public boolean v0;
    public int w;
    public boolean w0;
    public lr1 x;
    public final HashSet x0;
    public sn7 y;
    public final nja[] y0;
    public n39 z0;

    public eo7() {
        super(null);
        byte b = 1;
        this.b = new ao7[]{new ao7(), new ao7(), new ao7()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.w = yda.S0;
        this.U = "";
        boolean z = rd7.g1().getBoolean("news_expanded", false);
        this.X = z;
        float f = z ? 1.0f : 0.0f;
        this.Y = new bo7(this, f, f);
        this.Z = new HashMap();
        this.a0 = new HashMap();
        this.b0 = new wn7[3];
        this.c0 = new hm6[3];
        this.d0 = new en7(this, (byte) 12);
        this.e0 = new jb4(new cp3((byte) 27), new ra3(ab4.i(this.currentAccount), b));
        this.h0 = -1;
        this.o0 = new HashSet();
        this.p0 = new HashSet();
        this.q0 = 1;
        this.u0 = new jp7(this.currentAccount, new fn7(this, (byte) 5));
        this.x0 = new HashSet();
        this.y0 = new nja[2];
        this.B0 = -1;
        this.E0 = -1;
        this.G0 = new HashMap();
        this.H0 = new int[]{-1, -1, -1};
    }

    public static String I1(int i, n57 n57Var) {
        return i + "_" + n57.E0(n57Var.k) + "_" + n57Var.j1();
    }

    public static String M1(a9c a9cVar) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(n57.E0(a9cVar));
        sb.append(":");
        if (a9cVar.grouped_id != 0) {
            valueOf = "g" + a9cVar.grouped_id;
        } else {
            valueOf = Integer.valueOf(a9cVar.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static String N1(ao7 ao7Var, int i) {
        ArrayList arrayList = ao7Var.a;
        HashSet hashSet = ao7Var.b;
        n57 n57Var = (n57) arrayList.remove(i);
        ArrayList arrayList2 = (ArrayList) ao7Var.c.remove(n57Var);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                n57 n57Var2 = (n57) obj;
                if (n57Var2 != null && n57Var2.k != null) {
                    hashSet.remove(n57.E0(n57Var2.k) + ":" + n57Var2.k.id);
                }
            }
        } else {
            hashSet.remove(n57.E0(n57Var.k) + ":" + n57Var.k.id);
        }
        String M1 = M1(n57Var.k);
        ao7Var.d.remove(M1);
        ao7Var.e.remove(M1);
        return M1;
    }

    public static boolean W0(ao7 ao7Var) {
        ArrayList arrayList = ao7Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof ovb) {
                return true;
            }
        }
        return false;
    }

    public static boolean X0(ao7 ao7Var) {
        ArrayList arrayList = ao7Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof n57) {
                return true;
            }
        }
        return false;
    }

    public static float Z0(View view, float f) {
        int height;
        if (view instanceof ea4) {
            ea4 ea4Var = (ea4) view;
            if (f < 0.0f) {
                f = ea4Var.getProgress();
            }
            height = pm.Y1(Math.max(0.0f, Math.min(1.0f, f)), ea4Var.k0, ea4Var.l0);
        } else {
            if (view instanceof o94) {
                o94 o94Var = (o94) view;
                if (f < 0.0f) {
                    f = o94Var.getProgress();
                }
                return (1.0f - o94Var.j0) * pm.Y1(Math.max(0.0f, Math.min(1.0f, f)), o94Var.V.p, o94Var.W.p);
            }
            height = view.getHeight();
        }
        return height;
    }

    public static boolean d1(rvb rvbVar, rvb rvbVar2) {
        int i;
        int i2;
        if (rvbVar2 == null || (i = rvbVar.date) > (i2 = rvbVar2.date)) {
            return true;
        }
        return i == i2 && rvbVar.id > rvbVar2.id;
    }

    public static void f2(ao7 ao7Var) {
        ArrayList arrayList = ao7Var.a;
        int i = 0;
        int i2 = 0;
        while (i < arrayList.size()) {
            if ((arrayList.get(i) instanceof n57) && (i2 = i2 + 1) > 300) {
                N1(ao7Var, i);
                i--;
            }
            i++;
        }
    }

    public static void n0(ra4 ra4Var, int i, HashSet hashSet) {
        ArrayList arrayList = ra4Var.i;
        String l = jp7.l(i);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(l);
        String l2 = jp7.l(i);
        ArrayList arrayList3 = new ArrayList();
        ArrayList q = fcf.q(l2);
        int size = q.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = q.get(i3);
            i3++;
            String i4 = jp7.i(((ybf) obj).a);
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
            String I0 = qaf.I0(str3);
            if (I0 == null) {
                I0 = str3;
            }
            arrayList.add(new pa4(I0, str3, null));
            if (str3.equals(l) || hashSet.contains(str3)) {
                ra4Var.j.add(str3);
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(md6.M0(2131747797, null).concat(" ￼"));
        jm2 jm2Var = new jm2(R.drawable.news_chevron_down, 2);
        jm2Var.c(pm.M(12.0f));
        spannableStringBuilder.setSpan(jm2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        arrayList.add(new pa4(spannableStringBuilder, "more", null));
    }

    public static void r0(ViewGroup viewGroup, boolean z) {
        viewGroup.animate().cancel();
        if (z) {
            viewGroup.setVisibility(0);
        }
        viewGroup.animate().alpha(z ? 1.0f : 0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(q33.h).withEndAction(z ? null : new ht6(viewGroup, (byte) 22)).start();
    }

    public static void w0(ao7 ao7Var, List list, bb4 bb4Var) {
        HashMap hashMap = ao7Var.d;
        if (bb4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                a9c a9cVar = (a9c) it.next();
                if (a9cVar != null && a9cVar.peer_id != null && !hashMap.containsKey(M1(a9cVar))) {
                    hashMap.put(M1(a9cVar), bb4Var);
                }
            }
        }
    }

    public final wn7 A0(int i) {
        int U;
        zn7 zn7Var = this.b[i].h;
        if (zn7Var == null || zn7Var.getChildCount() == 0 || !zn7Var.canScrollVertically(-1)) {
            return null;
        }
        float height = (zn7Var.getHeight() - zn7Var.getPaddingBottom()) / 2.0f;
        for (int i2 = 0; i2 < zn7Var.getChildCount(); i2++) {
            View childAt = zn7Var.getChildAt(i2);
            if (childAt.getTop() <= height && childAt.getBottom() >= height && (U = RecyclerView.U(childAt)) != -1) {
                wn7 wn7Var = new wn7();
                wn7Var.e = U;
                wn7Var.f = height;
                wn7Var.g = ((childAt.getBottom() + childAt.getTop()) / 2.0f) - height;
                return wn7Var;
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
            ao7[] ao7VarArr = this.b;
            ao7 ao7Var = ao7VarArr[1];
            if (!ao7Var.E) {
                ao7Var.G = true;
                return;
            }
            ao7Var.G = false;
            if (!X0(ao7Var) || ao7Var.t || ao7Var.F) {
                return;
            }
            ao7 ao7Var2 = ao7VarArr[1];
            ao7Var2.F = true;
            f6e f6eVar = new f6e();
            f6eVar.limit = 30;
            f6eVar.offset_position = null;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(f6eVar, new c87(this, ao7Var2, (byte) 3)), this.classGuid);
        }
    }

    public final void B0(int i, n57 n57Var) {
        String j;
        String str;
        a9c a9cVar;
        h1d h1dVar;
        jp7 jp7Var = this.u0;
        if (i != 0 || n57Var == null || jp7Var.k(n57Var.k) != 2 || (j = jp7Var.j(n57Var.k)) == null || "?".equals(j)) {
            return;
        }
        fcf fcfVar = getMessagesController().o4;
        String l = jp7.l(this.currentAccount);
        fcfVar.getClass();
        StringBuilder sb = new StringBuilder("opened ");
        if (n57Var == null) {
            str = null;
        } else {
            str = n57.E0(n57Var.k) + "_" + n57Var.j1();
        }
        s98.r(sb, str, " ", j, ">");
        sb.append(l);
        sb.append(" text=");
        sb.append((n57Var == null || n57Var.k.translatedText == null) ? false : true);
        sb.append(" tlang=");
        sb.append(n57Var != null ? n57Var.k.translatedToLanguage : null);
        sb.append(" edit=");
        sb.append(n57Var == null ? 0 : n57Var.k.edit_date);
        Log.d("NEWSTR", sb.toString());
        if (n57Var == null || n57Var.k == null || TextUtils.isEmpty(j) || TextUtils.isEmpty(l) || j.equals(l) || (h1dVar = (a9cVar = n57Var.k).translatedText) == null || TextUtils.isEmpty(h1dVar.text) || !l.equals(a9cVar.translatedToLanguage)) {
            return;
        }
        long E0 = n57.E0(n57Var.k);
        zbf zbfVar = new zbf();
        zbfVar.a = a9cVar.edit_date;
        zbfVar.b = j;
        zbfVar.c = l;
        zbfVar.d = a9cVar.translatedText;
        synchronized (fcfVar.w) {
            fcfVar.w.put(E0 + "_" + a9cVar.id, zbfVar);
        }
        Log.d("NEWSTR", "premium=" + fcfVar.getUserConfig().p() + " chatTr=" + fcfVar.v() + " avail=" + fcfVar.z(E0) + " hasSetting=" + fcfVar.a.indexOfKey(E0) + " hidden=" + fcfVar.D(E0) + " restricted=" + fcfVar.A(j) + " chatTo=" + fcfVar.o(E0));
        rd7 messagesController = fcfVar.getMessagesController();
        if ((messagesController.getUserConfig().p() || messagesController.r4.w0.f) && fcfVar.v() && !fcfVar.D(E0) && !fcfVar.A(j)) {
            boolean F = fcfVar.F(E0);
            fcfVar.x.add(Long.valueOf(E0));
            if (fcfVar.a.indexOfKey(E0) >= 0) {
                if (F || !fcfVar.F(E0)) {
                    return;
                }
                jq7.f(fcfVar.currentAccount).k(jq7.R1, Long.valueOf(E0), Boolean.TRUE);
                return;
            }
            synchronized (fcfVar) {
                fcfVar.b.add(Long.valueOf(E0));
                fcfVar.e.put(Long.valueOf(E0), j);
                if (!l.equals(fcfVar.o(E0))) {
                    fcfVar.d.put(Long.valueOf(E0), l);
                }
                fcfVar.a.put(E0, Boolean.TRUE);
            }
            fcfVar.P();
            ArrayList arrayList = (ArrayList) fcfVar.n.X.f(E0);
            if (arrayList != null) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    n57 n57Var2 = (n57) obj;
                    if (n57Var2 != null && fcfVar.b(n57Var2.k) && n57Var2.w6(false)) {
                        jq7.f(fcfVar.currentAccount).k(2, 0);
                    }
                }
            }
            jq7.f(fcfVar.currentAccount).k(jq7.R1, Long.valueOf(E0), Boolean.TRUE);
        }
    }

    public final void B1() {
        int i = 0;
        ao7 ao7Var = this.b[0];
        while (true) {
            zn7 zn7Var = ao7Var.h;
            if (zn7Var == null || i >= zn7Var.getChildCount()) {
                return;
            }
            View childAt = ao7Var.h.getChildAt(i);
            if (childAt instanceof ea4) {
                ea4 ea4Var = (ea4) childAt;
                if (ea4Var.getMessage() != null) {
                    ao7Var.g.add(M1(ea4Var.getMessage().k));
                }
            }
            i++;
        }
    }

    public final void C0() {
        int i = this.w;
        int i2 = yda.S0;
        if (i != i2) {
            this.w = i2;
            for (ao7 ao7Var : this.b) {
                zn7 zn7Var = ao7Var.h;
                if (zn7Var != null) {
                    zn7Var.getRecycledViewPool().a();
                    for (int i3 = 0; i3 < ao7Var.h.getChildCount(); i3++) {
                        View childAt = ao7Var.h.getChildAt(i3);
                        if (childAt instanceof ea4) {
                            ea4 ea4Var = (ea4) childAt;
                            if (ea4Var.J0 != yda.S0) {
                                n57 n57Var = ea4Var.U;
                                if (n57Var != null) {
                                    ea4Var.x(n57Var, ea4Var.V);
                                } else {
                                    ea4Var.a();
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
        bo7 bo7Var = this.Y;
        if (bo7Var.b()) {
            return;
        }
        Iterator it = this.Z.values().iterator();
        boolean z = false;
        while (it.hasNext()) {
            bo7 bo7Var2 = (bo7) it.next();
            if (bo7Var2.b()) {
                z = true;
            } else if (bo7Var2.b == bo7Var.b) {
                it.remove();
            }
        }
        Iterator it2 = this.a0.values().iterator();
        while (it2.hasNext()) {
            z |= ((bo7) it2.next()).b();
        }
        if (z) {
            return;
        }
        Arrays.fill(this.b0, (Object) null);
        ao7[] ao7VarArr = this.b;
        for (ao7 ao7Var : ao7VarArr) {
            zn7 zn7Var = ao7Var.h;
            if (qm8.B(zn7Var)) {
                int i = zn7.G3;
                zn7Var.U1();
            }
        }
        for (int i2 = 0; i2 < ao7VarArr.length; i2++) {
            J1(i2);
            H1(i2);
        }
    }

    public final void D0(int i) {
        ao7 ao7Var = this.b[i];
        ao7Var.a.clear();
        ao7Var.b.clear();
        ao7Var.c.clear();
        ao7Var.d.clear();
        ao7Var.e.clear();
        ao7Var.g.clear();
        ao7Var.q = null;
        ao7Var.s = Utilities.b.nextInt(3);
        ao7Var.I = null;
        ao7Var.v = false;
        ao7Var.L.clear();
        nja m0 = m0(i);
        if (m0 != null) {
            ((ArrayList) m0.i).clear();
        }
    }

    public final void D1() {
        int i = 0;
        while (true) {
            ao7[] ao7VarArr = this.b;
            if (i >= ao7VarArr.length) {
                return;
            }
            zn7 zn7Var = ao7VarArr[i].h;
            if (zn7Var != null) {
                for (int i2 = 0; i2 < zn7Var.getChildCount(); i2++) {
                    View childAt = zn7Var.getChildAt(i2);
                    if (childAt instanceof ea4) {
                        ((ea4) childAt).B();
                    } else if (childAt instanceof o94) {
                        ((o94) childAt).p();
                    }
                }
                u0(i);
            }
            i++;
        }
    }

    @Override // cl6
    public final o25 E() {
        return getBaseSimpleGlass().f();
    }

    public final void E0() {
        rj3 rj3Var = this.H;
        if (rj3Var == null || !this.Q) {
            return;
        }
        rj3Var.post(new ht6(rj3Var, (byte) 24));
        this.H.r.getText().clear();
        pm.x1(this.H.r);
        this.H.r.clearFocus();
        this.H.setCloseButtonVisible(false);
        Y1(false);
    }

    public final void E1(int i) {
        if (i == 0 || i == 1) {
            ao7 ao7Var = this.b[i];
            if (!ao7Var.H) {
                ao7Var.f.clear();
                j2(i, true);
                S1(i);
            } else {
                ao7Var.A = i == 0;
                ao7Var.C = true;
                ao7Var.H = false;
                j2(i, true);
                y1(i, true);
            }
        }
    }

    public final void F0(String str) {
        if (pm.g(str)) {
            d41.b0(this).i(md6.M0(2131743545, null)).j();
        }
    }

    public final void F1(fo7 fo7Var) {
        nja njaVar;
        if (TextUtils.isEmpty(fo7Var.f) || getParentActivity() == null) {
            return;
        }
        nja[] njaVarArr = this.y0;
        int length = njaVarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                njaVar = null;
                break;
            }
            njaVar = njaVarArr[i];
            if (njaVar != null && (((ArrayList) njaVar.i).contains(fo7Var) || njaVar.c.contains(fo7Var))) {
                break;
            } else {
                i++;
            }
        }
        if (njaVar != null) {
            x7e x7eVar = new x7e();
            x7eVar.random_id = fo7Var.b.random_id;
            x7eVar.media = false;
            ConnectionsManager.getInstance(njaVar.a).sendRequest(x7eVar, null);
        }
        i4h.t(getParentActivity(), Uri.parse(fo7Var.f), true, false, false, null, null, false, getMessagesController().r4.S2.f, false, false);
    }

    public final FrameLayout G0(Context context, int i) {
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(pm.M(24.0f), pm.M(24.0f), pm.M(24.0f), pm.M(24.0f));
        frameLayout.addView(linearLayout, f2i.e(-1, -2, 17));
        vf0 vf0Var = new vf0(context);
        linearLayout.addView(vf0Var, f2i.r(jq7.N1, jq7.N1, 1));
        ut6.e0(this.currentAccount).g2(vf0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        textView.setText(md6.M0(i == 1 ? 2131747845 : i == 2 ? 2131747846 : 2131747847, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(pm.o());
        fwe.X(textView, eve.A6, getResourceProvider());
        textView.setGravity(17);
        TextView i2 = dja.i(linearLayout, textView, f2i.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        i2.setText(md6.M0(i == 1 ? 2131747848 : i == 2 ? 2131747849 : 2131747850, null));
        i2.setTextSize(14.0f);
        fwe.X(i2, eve.s6, getResourceProvider());
        i2.setGravity(17);
        linearLayout.addView(i2, f2i.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final void G1() {
        ao7 ao7Var = this.b[0];
        if (ao7Var.E && !ao7Var.y && X0(ao7Var)) {
            long max = Math.max(0L, System.currentTimeMillis() - this.i0);
            if (max >= 600000) {
                if (max < 3600000) {
                    ao7Var.H = true;
                    j2(0, true);
                    return;
                }
                D0(0);
                ao7Var.u = false;
                ao7Var.w = false;
                ao7Var.H = false;
                ao7Var.A = true;
                ao7Var.B = ao7Var.t;
                this.b0[0] = null;
                zn7 zn7Var = ao7Var.h;
                if (zn7Var != null) {
                    zn7Var.I0();
                    ao7Var.h.j3.O(false);
                    ao7Var.h.B0(0);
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

    public final fg2 H0(Context context) {
        p39 p39Var = new p39(context);
        p39Var.f(R.raw.utyan_empty, jq7.N1, jq7.N1, null);
        p39Var.d();
        TextView textView = new TextView(context);
        textView.setText(md6.M0(2131745329, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(pm.o());
        fwe.X(textView, eve.A6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(md6.M0(2131745336, null));
        textView2.setTextSize(14.0f);
        fwe.X(textView2, eve.s6, getResourceProvider());
        textView2.setGravity(17);
        fg2 fg2Var = new fg2(context, textView, textView2, p39Var);
        fg2Var.setOrientation(1);
        fg2Var.setGravity(17);
        fg2Var.setPadding(pm.M(24.0f), pm.M(12.0f), pm.M(24.0f), pm.M(12.0f));
        fg2Var.addView(p39Var, f2i.t(jq7.N1, jq7.N1, 1, 0, 0, 0, 16));
        fg2Var.addView(textView, f2i.o(-1, -2));
        fg2Var.addView(textView2, f2i.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return fg2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:90:0x0186, code lost:
    
        r14 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H1(int i) {
        zn7 zn7Var;
        int height;
        int i2;
        int i3;
        nja njaVar;
        View view;
        Integer num;
        nja m0 = m0(i);
        ao7 ao7Var = this.b[i];
        if (m0 != null) {
            ArrayList arrayList = (ArrayList) m0.i;
            ArrayList arrayList2 = m0.c;
            if (this.h) {
                return;
            }
            zn7 zn7Var2 = ao7Var.h;
            HashMap hashMap = ao7Var.L;
            if (zn7Var2 == null || !ao7Var.u) {
                return;
            }
            if ((ao7Var.t && ao7Var.y) || ao7Var.w || c1() || (height = (zn7Var = ao7Var.h).getHeight()) <= 0) {
                return;
            }
            HashMap hashMap2 = new HashMap();
            for (int i4 = 0; i4 < zn7Var.getChildCount(); i4++) {
                View childAt = zn7Var.getChildAt(i4);
                if (childAt instanceof ea4) {
                    ea4 ea4Var = (ea4) childAt;
                    if (ea4Var.getMessage() != null) {
                        String M1 = M1(ea4Var.getMessage().k);
                        hashMap2.put(M1, childAt);
                        hashMap.put(M1, Integer.valueOf(childAt.getHeight()));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = ao7Var.a;
            int size = arrayList4.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList4.get(i5);
                i5++;
                if (obj instanceof n57) {
                    arrayList3.add(M1(((n57) obj).k));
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
                fo7 fo7Var = arrayList.isEmpty() ? null : (fo7) b50.g(i6, arrayList);
                int indexOf = fo7Var == null ? -1 : arrayList3.indexOf(fo7Var.i);
                if (fo7Var == null) {
                    i2 = i6;
                    i3 = m0.d;
                } else {
                    if (indexOf < 0) {
                        break;
                    }
                    i2 = i6;
                    i3 = m0.e;
                }
                int i9 = i3 + indexOf;
                int size4 = (fo7Var == null || !ao7Var.v) ? arrayList3.size() : arrayList3.size() - 1;
                int i10 = indexOf + 1;
                float f2 = 0.0f;
                while (true) {
                    njaVar = m0;
                    if (i10 >= size4) {
                        break;
                    }
                    View view2 = (View) hashMap2.get(arrayList3.get(i10));
                    int i11 = (view2 != null || i10 <= i7) ? 0 : i2;
                    if (i11 != 0 && fo7Var != null) {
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
                    if (i10 >= i9 && (fo7Var == null || f2 >= (height << 1))) {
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
                    m0 = njaVar;
                }
                if (i10 < 0 && fo7Var == null && ao7Var.v) {
                    i10 = Math.min(i9, arrayList3.size() - 1);
                }
                if (i10 < 0) {
                    break;
                }
                fo7 fo7Var2 = (fo7) arrayList2.remove(0);
                fo7Var2.i = (String) arrayList3.get(i10);
                arrayList.add(fo7Var2);
                i6 = i2;
                i8 = i6;
                m0 = njaVar;
            }
            i2 = i6;
            if (i8 != 0) {
                g2(ao7Var);
            }
            fo7 fo7Var3 = arrayList.isEmpty() ? null : (fo7) b50.g(i2, arrayList);
            if (arrayList2.isEmpty()) {
                if (fo7Var3 == null || (arrayList3.indexOf(fo7Var3.i) <= i7 && !ao7Var.v)) {
                    P1(i);
                }
            }
        }
    }

    public final zn7 I0(Context context, int i) {
        ao7 ao7Var = this.b[i];
        zn7 zn7Var = new zn7(this, context, i, new e((Object) this, i, (Object) ao7Var, (Object) context, (byte) 7), new xg((Object) this, i, (Object) ao7Var, (byte) 10), new ri((Object) this, i, (byte) 17));
        zn7Var.setClipToPadding(false);
        zn7Var.setPadding(0, R0(), 0, S0(i));
        zn7Var.l(new vn7(this, i, zn7Var, ao7Var));
        this.glassEngine.b(zn7Var);
        return zn7Var;
    }

    @Override // cl6
    public final void J() {
        C0();
        lr1 lr1Var = this.x;
        if (lr1Var != null) {
            A1(lr1Var.getCurrentPosition());
        }
    }

    public final void J0(Context context, int i) {
        ao7 ao7Var = this.b[i];
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        co7 co7Var = new co7(context);
        bn0 bn0Var = this.J0;
        bn0 bn0Var2 = bn0Var;
        if (bn0Var == null) {
            k25 k25Var = new k25();
            this.a = k25Var;
            k25Var.a(getThemedColor(eve.X5));
            bn0 bn0Var3 = new bn0(k25Var, k25Var, k25Var);
            this.J0 = bn0Var3;
            bn0Var2 = bn0Var3;
        }
        zm0 c = bn0Var2.c(co7Var, new sm0(eve.X5, this.resourceProvider), false);
        c.r(pm.M(8.0f));
        c.s(pm.M(22.0f));
        co7Var.setBackground(c);
        co7Var.setPadding(pm.M(11.0f), pm.M(11.0f), pm.M(11.0f), pm.M(11.0f));
        bai.b(co7Var, 0.02f, 1.2f);
        int i2 = eve.Bi;
        int themedColor = getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(pm.M(14.0f), 0, pm.M(16.0f), 0);
        linearLayout.setDuplicateParentStateEnabled(true);
        int M = pm.M(19.0f);
        int themedColor2 = getThemedColor(eve.xi);
        int q1 = eve.q1(0.18f, getThemedColor(i2));
        linearLayout.setBackground(eve.h0(M, M, M, M, themedColor2, q1, q1));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.news_arrow_up);
        imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
        linearLayout.addView(imageView, f2i.r(16, 16, 16));
        TextView textView = new TextView(context);
        textView.setTextSize(14.0f);
        textView.setTypeface(pm.o());
        textView.setSingleLine(true);
        textView.setTextColor(themedColor);
        textView.setText(md6.M0(2131747832, null));
        linearLayout.addView(textView, f2i.t(-2, -2, 16, 5, 0, 0, 0));
        co7Var.addView(linearLayout, f2i.e(-2, -1, 17));
        co7Var.setOnClickListener(new v0(this, i, (byte) 14));
        co7Var.setVisibility(4);
        co7Var.setAlpha(0.0f);
        frameLayout.addView(co7Var, f2i.e(-2, -1, 17));
        ao7Var.k = frameLayout;
        ao7Var.l = co7Var;
        ao7Var.m = linearLayout;
        ao7Var.n = imageView;
        ao7Var.o = textView;
        ao7Var.p = Boolean.FALSE;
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
        jgf jgfVar;
        int M0;
        boolean z;
        int i2;
        ArrayList<n57> arrayList;
        boolean z2;
        cu3 cu3Var;
        qnc y;
        boolean z3;
        if (this.h || i < 0) {
            return;
        }
        ao7[] ao7VarArr = this.b;
        if (i < ao7VarArr.length) {
            ao7 ao7Var = ao7VarArr[i];
            zn7 zn7Var = ao7Var.h;
            ArrayList arrayList2 = ao7Var.a;
            if (zn7Var == null || (jgfVar = zn7Var.j3) == null || arrayList2.isEmpty() || (M0 = zn7Var.i3.M0()) < 0) {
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
                    zef G = jgfVar.G(M0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof n57) {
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
                sc4 fileLoader = getFileLoader();
                int i4 = 0;
                while (i2 < arrayList2.size() && i4 < 6) {
                    Object obj2 = arrayList2.get(i2);
                    if (obj2 instanceof n57) {
                        i4++;
                        n57 n57Var = (n57) obj2;
                        ArrayList arrayList3 = (ArrayList) ao7Var.c.get(n57Var);
                        bo7 bo7Var = (bo7) this.Z.get(I1(i, n57Var));
                        if (bo7Var == null) {
                            bo7Var = this.Y;
                        }
                        boolean z4 = bo7Var.a > 0.0f ? true : z;
                        if (arrayList3 != null) {
                            boolean isEmpty = arrayList3.isEmpty();
                            arrayList = arrayList3;
                        }
                        arrayList = Collections.singletonList(n57Var);
                        ?? r9 = z;
                        for (n57 n57Var2 : arrayList) {
                            if (r9 < 3) {
                                int i5 = ea4.V0;
                                int b1 = z4 ? pm.b1(z) : pm.M(72.0f);
                                boolean z5 = !z4;
                                TLRPC.Photo s = ea4.s(n57Var2);
                                ao7 ao7Var2 = ao7Var;
                                if (s != null) {
                                    qnc y2 = sc4.y(s.sizes, b1, z5, null, true);
                                    if (y2 == null || y2.location == null) {
                                        cu3Var = null;
                                        z2 = false;
                                    } else {
                                        cu3Var = new cu3(vo5.h(y2, s), y2, false, (byte) 5);
                                        z2 = false;
                                    }
                                } else {
                                    dsb I0 = n57Var2.I0();
                                    if (I0 == null || (y = sc4.y(I0.thumbs, b1, z5, null, true)) == null || y.location == null) {
                                        z2 = false;
                                        cu3Var = null;
                                    } else {
                                        z2 = false;
                                        cu3Var = new cu3(vo5.c(y, I0), y, z2, (byte) 5);
                                    }
                                }
                                if (cu3Var == null) {
                                    z = z2;
                                } else {
                                    qnc qncVar = (qnc) cu3Var.c;
                                    int i6 = (r9 == true ? 1 : 0) + 1;
                                    String t = sc4.t(null, qncVar);
                                    if (!TextUtils.isEmpty(t)) {
                                        HashMap hashMap = this.G0;
                                        if (!hashMap.containsKey(t)) {
                                            fileLoader.getClass();
                                            if (sc4.M(qncVar, "jpg", true, true).exists()) {
                                                z3 = false;
                                            } else {
                                                hashMap.put(t, new do7(n57Var, qncVar, i));
                                                z3 = false;
                                                fileLoader.Y((vo5) cu3Var.b, n57Var2, "jpg", 0, 1);
                                            }
                                            r9 = i6;
                                            z = z3;
                                        }
                                    }
                                    z3 = z2;
                                    r9 = i6;
                                    z = z3;
                                }
                                ao7Var = ao7Var2;
                                r9 = r9;
                            }
                        }
                    }
                    i2++;
                    z = z;
                    ao7Var = ao7Var;
                }
            }
        }
    }

    public final void K0(String str) {
        HashSet g = vo7.g(this.currentAccount);
        if (g == null) {
            g = new HashSet();
        }
        if (g.add(str)) {
            vo7.o(this.currentAccount, g);
            vo7.k(this.currentAccount, null);
        }
        v0();
        boolean[] zArr = new boolean[1];
        d41.b0(this).K(R.raw.msg_translate, qaf.A0(pm.X2(md6.a0(null, null, zArr[0] ? 2131754349 : 2131754348, qaf.H0(str, zArr, null)))), md6.M0(2131745018, null), new en7(this, (byte) 13)).j();
    }

    public final void K1(ku1 ku1Var, int i, n57 n57Var) {
        db4 M0 = M0(i, n57Var, "open_post", null);
        bb4 bb4Var = M0.f;
        if (bb4Var != null) {
            ku1Var.Rb = new tz0(bb4Var, new int[]{M0.d}, n57Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        ku1Var.Sb = M0;
    }

    public final String L0(int i, n57 n57Var) {
        String j;
        if (i == 0 && n57Var != null && jp7.f(this.currentAccount)) {
            a9c a9cVar = n57Var.k;
            jp7 jp7Var = this.u0;
            if (jp7Var.k(a9cVar) != 0 && (j = jp7Var.j(n57Var.k)) != null && !"?".equals(j) && qaf.H0(j, null, null) != null) {
                return j;
            }
        }
        return null;
    }

    public final c8 L1(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, boolean z2, int i, String str, Runnable runnable) {
        c8 c8Var = new c8(0, this.resourceProvider, getParentActivity(), z, z2);
        c8Var.k(str, i, null);
        c8Var.setMinimumWidth(jq7.p2);
        c8Var.setOnClickListener(new iv5(this, runnable, (byte) 14));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        return c8Var;
    }

    public final db4 M0(int i, n57 n57Var, String str, String str2) {
        jlb O0 = getMessagesController().O0(Long.valueOf(-n57.E0(n57Var.k)));
        long E0 = n57.E0(n57Var.k);
        long j = (O0 == null || O0.min) ? 0L : O0.access_hash;
        ao7[] ao7VarArr = this.b;
        Integer num = (Integer) ao7VarArr[i].e.get(M1(n57Var.k));
        return new db4(E0, j, num != null ? num.intValue() : n57Var.j1(), str, str2, i == 2 ? "search" : i == 1 ? "added" : "feed", (bb4) ao7VarArr[i].d.get(M1(n57Var.k)), ab4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final LinearLayout N0(int i, Runnable runnable, Runnable runnable2) {
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(pm.M(220.0f));
        linearLayout.setMinimumHeight(pm.M(64.0f));
        int themedColor = getThemedColor(eve.z8);
        int themedColor2 = getThemedColor(eve.y8);
        int themedColor3 = getThemedColor(eve.C5);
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
            linearLayout2.addView(imageView, f2i.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            textView.setText(md6.M0(z ? 2131747837 : 2131747830, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, f2i.t(-2, -2, 1, 0, 3, 0, 0));
            float M = pm.M(i);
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
            linearLayout2.setOnClickListener(new sv2(z, runnable, runnable2, b));
            linearLayout.addView(linearLayout2, f2i.l(1.0f, 0, -1));
            i2++;
        }
    }

    public final void O0() {
        if (rd7.w1(this.currentAccount).d4.getBoolean("news_pinch_done", false)) {
            return;
        }
        rd7.w1(this.currentAccount).d4.edit().putBoolean("news_pinch_done", true).apply();
        this.C0 = true;
        this.D0 = this.Y.b > 0.5f;
        ao7[] ao7VarArr = this.b;
        g2(ao7VarArr[0]);
        g2(ao7VarArr[1]);
    }

    public final void O1(db4 db4Var) {
        this.e0.b();
        String i = ab4.i(this.currentAccount);
        if (i != null) {
            ab4.e.postRunnable(new va4(i, db4Var, (byte) 0));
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
            lr1 lr1Var = this.x;
            int currentPosition = lr1Var != null ? lr1Var.getCurrentPosition() : 0;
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
        nja m0 = m0(i);
        if (m0 == null || this.h) {
            return;
        }
        int i2 = this.classGuid;
        dn7 dn7Var = new dn7(this, i, (byte) 1);
        if (m0.f || m0.g || !m0.c.isEmpty()) {
            return;
        }
        m0.f = true;
        j6e j6eVar = new j6e();
        j6eVar.for_you = m0.b;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(m0.a);
        int sendRequestTyped = connectionsManager.sendRequestTyped(j6eVar, new mc((byte) 0), new pa7(m0, dn7Var, (byte) 4));
        if (i2 != 0) {
            connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
        }
    }

    public final void Q0(int i, n57 n57Var, ArrayList arrayList) {
        String sb;
        jlb O0 = getMessagesController().O0(Long.valueOf(-n57.E0(n57Var.k)));
        if (TextUtils.isEmpty(lc2.K(false, O0))) {
            sb = null;
        } else {
            String K = lc2.K(false, getMessagesController().O0(Long.valueOf(-n57.E0(n57Var.k))));
            String k = b50.k(new StringBuilder("https://"), getMessagesController().S2, "/");
            if (TextUtils.isEmpty(K)) {
                StringBuilder l = b50.l(k, "c/");
                l.append(-n57.E0(n57Var.k));
                l.append("/");
                l.append(n57Var.j1());
                sb = l.toString();
            } else {
                StringBuilder p = qm8.p(k, K, "/");
                p.append(n57Var.j1());
                sb = p.toString();
            }
        }
        lda ldaVar = new lda(getParentActivity(), arrayList, null, lc2.V(O0), sb, false, this.resourceProvider);
        ldaVar.m2 = new yq((Object) this, i, (Object) n57Var, (byte) 11);
        showDialog(ldaVar);
    }

    public final void Q1(int i) {
        a9c a9cVar;
        if (i == 0 || i == 1) {
            ao7 ao7Var = this.b[i];
            hg7 messagesStorage = getMessagesStorage();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = ao7Var.a;
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                if (obj instanceof n57) {
                    i2++;
                    if (i2 > 300) {
                        break;
                    }
                    n57 n57Var = (n57) obj;
                    ArrayList arrayList3 = (ArrayList) ao7Var.c.get(n57Var);
                    if (arrayList3 == null || arrayList3.isEmpty()) {
                        a9c a9cVar2 = n57Var.k;
                        if (a9cVar2 != null) {
                            arrayList.add(a9cVar2);
                        }
                    } else {
                        int size2 = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size2) {
                            Object obj2 = arrayList3.get(i4);
                            i4++;
                            n57 n57Var2 = (n57) obj2;
                            if (n57Var2 != null && (a9cVar = n57Var2.k) != null) {
                                arrayList.add(a9cVar);
                            }
                        }
                    }
                }
            }
            rvb rvbVar = ao7Var.I;
            rvb rvbVar2 = ao7Var.J;
            messagesStorage.getClass();
            messagesStorage.a.b(new h87((Object) messagesStorage, i, (Object) new ArrayList(arrayList), (Object) rvbVar, (Object) rvbVar2, (byte) 23));
        }
    }

    public final int R0() {
        sja sjaVar = this.simpleActionBar;
        if (sjaVar == null) {
            return a.getCurrentActionBarHeight();
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + (sjaVar.getOccupyStatusBar() ? pm.m : 0);
    }

    public final void R1() {
        int U;
        if (this.i0 == 0) {
            return;
        }
        int i = 0;
        zn7 zn7Var = this.b[0].h;
        String str = null;
        if (zn7Var != null && zn7Var.canScrollVertically(-1)) {
            int i2 = Integer.MAX_VALUE;
            String str2 = null;
            int i3 = 0;
            while (i < zn7Var.getChildCount()) {
                View childAt = zn7Var.getChildAt(i);
                if (childAt instanceof ea4) {
                    ea4 ea4Var = (ea4) childAt;
                    if (ea4Var.getMessage() != null && (U = RecyclerView.U(childAt)) >= 0 && U < i2 && childAt.getBottom() > zn7Var.getPaddingTop()) {
                        str2 = M1(ea4Var.getMessage().k);
                        i3 = childAt.getTop() - zn7Var.getPaddingTop();
                        i2 = U;
                    }
                }
                i++;
            }
            i = i3;
            str = str2;
        }
        rd7.w1(this.currentAccount).d4.edit().putLong("news_for_you_viewed", this.i0).putString("news_for_you_post", str).putInt("news_for_you_offset", i).apply();
    }

    public final int S0(int i) {
        int M = pm.M((P0() != 0 ? 60 : 0) + 72) + this.K;
        return i == 2 ? Math.max(M, this.S) : M;
    }

    public final void S1(int i) {
        ao7 ao7Var;
        zn7 zn7Var;
        if (i >= 0) {
            ao7[] ao7VarArr = this.b;
            if (i >= ao7VarArr.length || (zn7Var = (ao7Var = ao7VarArr[i]).h) == null) {
                return;
            }
            if (zn7Var.i3.K0() < 2) {
                ao7Var.h.E0(0);
                return;
            }
            this.b0[i] = null;
            ox6 ox6Var = ao7Var.i;
            if (ox6Var == null) {
                zn7 zn7Var2 = ao7Var.h;
                ox6Var = new ox6(zn7Var2, zn7Var2.i3);
                ao7Var.i = ox6Var;
                ox6Var.i = new bn7(this);
                ox6Var.d = new uw3(this, (byte) 2);
            }
            ox6Var.h(1);
            ao7Var.i.g(0, 0, false, false);
        }
    }

    public final float T0(int i) {
        return Math.max(R0(), ((pm.M(48.0f) + (R0() - pm.M(9.0f))) - pm.M(4.0f)) - U1(i));
    }

    public final void T1(String str) {
        if (str.equals(this.U)) {
            return;
        }
        this.U = str;
        ao7[] ao7VarArr = this.b;
        ao7 ao7Var = ao7VarArr[2];
        en7 en7Var = this.V;
        if (en7Var != null) {
            pm.r(en7Var);
        }
        this.V = null;
        ao7Var.a.clear();
        ao7Var.b.clear();
        ao7Var.c.clear();
        ao7Var.d.clear();
        z0(2);
        ao7Var.e.clear();
        ao7Var.q = null;
        ao7Var.u = false;
        ao7Var.w = false;
        ao7Var.v = false;
        ao7Var.x = false;
        g2(ao7Var);
        byte b = 1;
        boolean z = this.Q && !TextUtils.isEmpty(this.U);
        if (this.R != z) {
            this.R = z;
            zn7 zn7Var = ao7VarArr[2].h;
            r0(this.x, !z);
            r0(zn7Var, z);
            if (z) {
                zn7Var.B0(0);
            }
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
            duration.addUpdateListener(new gn7(this, (byte) 1));
            duration.start();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        en7 en7Var2 = new en7(this, b);
        this.V = en7Var2;
        pm.i3(en7Var2, 500L);
    }

    public final int U0() {
        sja sjaVar = this.simpleActionBar;
        return ((a.getCurrentActionBarHeight() - pm.M(48.0f)) / 2) + ((sjaVar == null || !sjaVar.getOccupyStatusBar()) ? 0 : pm.m);
    }

    public final float U1(int i) {
        zn7 zn7Var;
        View m;
        int M = pm.M(48.0f);
        if (i < 0 || i >= 2 || (zn7Var = this.b[i].h) == null || zn7Var.getChildCount() == 0) {
            return 0.0f;
        }
        return (zn7Var.i3.K0() > 0 || (m = zn7Var.i3.m(0)) == null || (zn7Var.Z1 && m.getTranslationY() == 0.0f)) ? M : Math.max(0.0f, Math.min(M, zn7Var.getPaddingTop() - m.getY()));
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

    public final void V1(int i, n57 n57Var, boolean z) {
        if (z) {
            O1(M0(i, n57Var, "feed.likePost", null));
            sr2.u(null, 2131747836, d41.b0(this), R.raw.news_thumb_up, 36);
            return;
        }
        kd7 kd7Var = new kd7(new WeakReference(this), new int[]{2}, (byte) 25);
        this.e0.b();
        int i2 = this.currentAccount;
        db4 M0 = M0(i, n57Var, "feed.dislikePost", null);
        String i3 = ab4.i(i2);
        if (i3 != null) {
            ab4.e.postRunnable(new qu2(M0, kd7Var, i3, (byte) 24));
        }
        vo7.m(this.currentAccount, -n57.E0(n57Var.k), new m55((Object) this, (Object) kd7Var, (byte) 14), true);
        ao7 ao7Var = this.b[i];
        if (ao7Var.a.remove(n57Var)) {
            ao7Var.c.remove(n57Var);
            g2(ao7Var);
        }
        sr2.u(null, 2131747829, d41.b0(this), R.raw.news_thumb_down, 36);
    }

    @Override // iag
    public final void W() {
        int i = this.T;
        if (this.S == i) {
            return;
        }
        this.S = i;
        h2(false);
    }

    public final void W1(boolean z, boolean z2) {
        ao7[] ao7VarArr;
        if (this.X != z) {
            this.X = z;
            Arrays.fill(this.H0, -1);
            i2(true);
            rd7.g1().edit().putBoolean("news_expanded", z).apply();
            V0();
            int i = 0;
            while (true) {
                ao7VarArr = this.b;
                if (i >= ao7VarArr.length) {
                    break;
                }
                wn7[] wn7VarArr = this.b0;
                if (z2) {
                    wn7 wn7Var = wn7VarArr[i];
                    if (wn7Var != null) {
                        wn7Var.d = false;
                    }
                } else {
                    wn7VarArr[i] = A0(i);
                }
                i++;
            }
            float f = z ? 1.0f : 0.0f;
            Iterator it = this.Z.values().iterator();
            while (it.hasNext()) {
                ((bo7) it.next()).a(f);
            }
            this.Y.a(f);
            if (rd7.w1(this.currentAccount).d4.getBoolean("news_pinch_done", false) || this.C0) {
                return;
            }
            for (int i2 = 0; i2 < 2; i2++) {
                g2(ao7VarArr[i2]);
            }
        }
    }

    public final void X1(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof dl6) {
                    ((dl6) eVar).I.a(z, true);
                }
            }
        }
    }

    @Override // iag
    public final View Y() {
        return this.fragmentView;
    }

    public final en0 Y0(boolean z) {
        en0 en0Var = new en0(this.resourceProvider);
        en0Var.e = new ig7((byte) 5);
        en0Var.f(285212672, 117440511);
        en0Var.e(TLObject.FLAG_29, 301989887);
        en0Var.d(TLObject.FLAG_29, 83886079);
        float O = pm.O(z ? 1.75f : 2.667f);
        float O2 = pm.O(z ? 0.6f : 0.85f);
        en0Var.n = O;
        en0Var.r = O2;
        float O3 = pm.O(0.4f);
        float O4 = pm.O(0.4f);
        en0Var.f = O3;
        en0Var.h = O4;
        return en0Var;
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
        ofFloat.addUpdateListener(new gn7(this, (byte) 0));
        this.J.setDuration(350L);
        this.J.setInterpolator(q33.h);
        this.J.start();
        j2(0, true);
        j2(1, true);
        h2(true);
    }

    public final void Z1(o94 o94Var) {
        final fo7 ad = o94Var.getAd();
        if (ad != null) {
            zvc zvcVar = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final uv5 L = uv5.L(this, o94Var);
                uv5 M = L.M();
                c8 c8Var = null;
                final byte b = 0;
                M.b(R.drawable.msg_arrow_back, md6.M0(2131753710, null), new io1(L, b), false);
                M.k();
                byte b2 = 5;
                if (!TextUtils.isEmpty(str)) {
                    String str2 = "";
                    if (str != null) {
                        try {
                            Uri parse = Uri.parse(str);
                            if (parse.getHost() != null) {
                                str = i4h.x(parse, null, null, i4h.a(parse.getHost()), null);
                            }
                        } catch (Exception unused) {
                        }
                        str2 = str.replaceFirst("(?i)^https?://", "");
                    }
                    M.b(R.drawable.msg_link2, str2, new Runnable(this) { // from class: mn7
                        public final /* synthetic */ eo7 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            fo7 fo7Var = ad;
                            uv5 uv5Var = L;
                            eo7 eo7Var = this.b;
                            switch (b3) {
                                case 0:
                                    uv5Var.v();
                                    eo7Var.F1(fo7Var);
                                    break;
                                default:
                                    eo7Var.s1(uv5Var, fo7Var);
                                    break;
                            }
                        }
                    }, false);
                    View C = M.C();
                    if (C instanceof c8) {
                        c8 c8Var2 = (c8) C;
                        c8Var2.setMultiline(false);
                        on textView = c8Var2.getTextView();
                        textView.setMaxWidth(pm.M(260.0f));
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                    }
                    if (C != null) {
                        C.setOnLongClickListener(new u0(this, ad, b2));
                    }
                }
                String str3 = ad.g;
                if (str3 != null) {
                    M.b(R.drawable.msg_channel, str3, new nn7(this, ad, b), false);
                }
                String str4 = ad.h;
                final byte b3 = 1;
                if (str4 != null) {
                    M.b(R.drawable.msg_info, str4, new nn7(this, ad, b3), false);
                }
                L.b(R.drawable.msg_channel, md6.M0(2131744665, null), new x20(L, M, (byte) 6), false);
                L.k();
                L.b(R.drawable.msg_copy, md6.M0(2131751690, null), new nn7(this, ad, (byte) 2), false);
                L.b(R.drawable.msg_info, md6.M0(2131754939, null), new en7(this, b2), false);
                if (zvcVar.can_report) {
                    L.b(R.drawable.msg_block2, md6.M0(2131745759, null), new Runnable(this) { // from class: mn7
                        public final /* synthetic */ eo7 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            fo7 fo7Var = ad;
                            uv5 uv5Var = L;
                            eo7 eo7Var = this.b;
                            switch (b32) {
                                case 0:
                                    uv5Var.v();
                                    eo7Var.F1(fo7Var);
                                    break;
                                default:
                                    eo7Var.s1(uv5Var, fo7Var);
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
                int M2 = pm.M(16.0f) + pm.M(8.0f) + (pm.M(48.0f) * (zvcVar.can_report ? 4 : 3));
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                int R0 = R0() + iArr[1];
                int M3 = pm.M(72.0f) + ((this.fragmentView.getRootView().getHeight() - iArr[1]) - this.fragmentView.getHeight()) + this.K;
                int height = (this.fragmentView.getRootView().getHeight() - R0) - M3;
                int width = o94Var.getWidth();
                int height2 = o94Var.getHeight();
                float M4 = width - pm.M(16.0f);
                float f = width;
                float A = tm6.A((height - M2) - pm.M(16.0f), height2, M4 / f, 0.3f);
                float M5 = pm.M(22.0f) / A;
                V0();
                L.Z(new xn7(M5, A, getThemedColor(eve.X5)));
                L.y = true;
                L.z = true;
                L.D = 0.5f;
                L.l = (int) M5;
                L.k = 0;
                L.u = true;
                L.v = true;
                L.S = true;
                L.b0 = A;
                L.a0 = true;
                L.W = R0;
                L.X = M3;
                L.o0 = true;
                L.g0 = true;
                L.T = (byte) 3;
                L.d0(((1.0f - A) * f) / 2.0f, 0.0f);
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
        sja sjaVar;
        View backButton;
        zn7 zn7Var;
        if (this.h || !(this.fragmentView instanceof FrameLayout) || (sjaVar = this.simpleActionBar) == null || (backButton = sjaVar.getBackButton()) == null || backButton.getVisibility() != 0 || !backButton.isAttachedToWindow()) {
            return;
        }
        yh5 yh5Var = this.F0;
        if (yh5Var != null) {
            yh5Var.f(true);
        }
        yh5 yh5Var2 = new yh5(getParentActivity(), 1);
        yh5Var2.r(true);
        yh5Var2.d = 3500L;
        yh5Var2.a0 = true;
        yh5Var2.e = true;
        yh5Var2.s(12.0f);
        yh5Var2.o(11.0f, 7.15f, 11.0f, 6.85f);
        yh5Var2.x(14.0f);
        yh5Var2.j1 = pm.O(16.0f);
        yh5Var2.H = pm.O(7.0f);
        yh5Var2.I = pm.O(6.0f);
        yh5Var2.k1 = pm.O(2.5f);
        yh5Var2.l1 = pm.O(4.0f);
        this.F0 = yh5Var2;
        yh5Var2.setPadding(Math.round(this.simpleActionBar.getLeft() + backButton.getLeft()), 0, pm.M(8.0f), 0);
        lr1 lr1Var = this.x;
        ao7 ao7Var = this.b[lr1Var != null ? lr1Var.getCurrentPosition() : 0];
        if (Build.VERSION.SDK_INT < 31 || (zn7Var = ao7Var.h) == null) {
            yh5Var2.l(getBaseSimpleGlass().c, null);
        } else {
            yh5Var2.Y0 = zn7Var;
            yh5Var2.invalidate();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(md6.M0(2131747814, null));
        spannableStringBuilder.setSpan(new wef(pm.o()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append('\n').append((CharSequence) md6.M0(2131747813, null));
        yh5Var2.v(spannableStringBuilder);
        yh5Var2.u0 = new kd7(this, yh5Var2, (byte) 23);
        ((FrameLayout) this.fragmentView).addView(yh5Var2, f2i.e(-1, jq7.f2, 55));
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        backButton.getLocationInWindow(iArr);
        this.fragmentView.getLocationInWindow(iArr2);
        float scaleX = ((backButton.getScaleX() * backButton.getWidth()) / 2.0f) + (iArr[0] - iArr2[0]);
        float height = backButton.getHeight() + (iArr[1] - iArr2[1]);
        yh5Var2.q(0.0f, scaleX - yh5Var2.getPaddingLeft());
        yh5Var2.setTranslationY((height - pm.O(1.67f)) + pm.M(4.0f));
        yh5Var2.y();
    }

    public final boolean b1(int i) {
        if (i == 2 && TextUtils.isEmpty(this.U)) {
            return false;
        }
        ao7 ao7Var = this.b[i];
        if ((i != 2 && !ao7Var.E) || !ao7Var.a.isEmpty()) {
            return false;
        }
        if (i == 2 || !ao7Var.y) {
            return ao7Var.t || !ao7Var.u;
        }
        return false;
    }

    public final int b2() {
        byte b = this.n0;
        if (b != 0) {
            return b;
        }
        if (rd7.w1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false) || vo7.b(this.currentAccount) <= 0) {
            return (rd7.w1(this.currentAccount).d4.getBoolean("news_src_folders_answered", false) || vo7.d(this.currentAccount).isEmpty()) ? 0 : 2;
        }
        return 1;
    }

    @Override // org.telegram.ui.ActionBar.e, cl6
    public final boolean c0(MotionEvent motionEvent, boolean z) {
        if (!f1(z)) {
            ao7[] ao7VarArr = this.b;
            int length = ao7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    zn7 zn7Var = ao7VarArr[i].h;
                    if (qm8.B(zn7Var) && zn7Var.x3) {
                        break;
                    }
                    i++;
                } else if (motionEvent.getPointerCount() <= 1) {
                    if (!this.R) {
                        lr1 lr1Var = this.x;
                        if (lr1Var != null && !lr1Var.s()) {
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

    public final boolean c1() {
        if (this.Y.b()) {
            return true;
        }
        Iterator it = this.Z.values().iterator();
        while (it.hasNext()) {
            if (((bo7) it.next()).b()) {
                return true;
            }
        }
        Iterator it2 = this.a0.values().iterator();
        while (it2.hasNext()) {
            if (((bo7) it2.next()).b()) {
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
            if (obj instanceof n57) {
                long E0 = n57.E0(((n57) obj).k);
                if (hashSet2.add(Long.valueOf(E0)) && vo7.h(this.currentAccount, E0)) {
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new kn5(this, (byte) 13));
        yja E = this.simpleActionBar.E();
        this.W = E;
        byte b2 = 1;
        this.P = E.a(1, this.X ? R.drawable.news_compact : R.drawable.news_expanded);
        i2(false);
        this.simpleActionBar.setBackButtonImage(R.drawable.news_customize);
        this.simpleActionBar.setBackButtonContentDescription(md6.M0(2131747824, null));
        ks5 ks5Var = new ks5((byte) 8, context, this);
        bn7 bn7Var = new bn7(this);
        WeakHashMap weakHashMap = eqf.a;
        wpf.i(ks5Var, bn7Var);
        int i = eve.X5;
        fwe.h(i, getResourceProvider(), ks5Var);
        this.fragmentView = ks5Var;
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.j1.d.add(this);
        }
        lr1 lr1Var = new lr1((byte) 5, context, this);
        this.x = lr1Var;
        lr1Var.setAllowDisallowInterceptTouch(false);
        this.x.setAdapter(new qo0((byte) 4, context, this));
        ks5Var.addView(this.x, f2i.e(-1, -1, jq7.D1));
        ao7[] ao7VarArr = this.b;
        ao7VarArr[2].h = I0(context, 2);
        ao7VarArr[2].h.setAlpha(0.0f);
        ao7VarArr[2].h.setVisibility(8);
        ks5Var.addView(ao7VarArr[2].h, f2i.c(-1.0f, -1));
        wh0 baseSimpleGlass = getBaseSimpleGlass();
        lr1 lr1Var2 = this.x;
        sja sjaVar = this.simpleActionBar;
        ave aveVar = this.resourceProvider;
        baseSimpleGlass.n = ks5Var;
        baseSimpleGlass.o = lr1Var2;
        baseSimpleGlass.a.c(lr1Var2);
        baseSimpleGlass.l(ks5Var, sjaVar, aveVar);
        this.simpleActionBar.setButtonsGlassColorProvider(Y0(false));
        getBaseSimpleGlass().p = new vh0(this, ks5Var, (byte) 7);
        getBaseSimpleGlass().o = null;
        un7 un7Var = new un7(this, context);
        this.O = un7Var;
        un7Var.setImportantForAccessibility(2);
        ks5Var.addView(this.O, ks5Var.indexOfChild(this.simpleActionBar), f2i.e(-1, 0, 48));
        rj3 rj3Var = new rj3(context, this.resourceProvider, b2);
        rj3Var.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
        rj3Var.setPivotX(0.0f);
        rj3Var.setPivotY(0.0f);
        String M0 = md6.M0(2131745365, null);
        n7 n7Var = rj3Var.r;
        n7Var.setHint(M0);
        n7Var.setContentDescription(md6.M0(2131745365, null));
        zm0 c = getBaseSimpleGlass().c.c(rj3Var, null, false);
        c.q(Y0(false));
        rj3Var.setupBlurredBackground(c);
        rj3Var.setBlurredBackgroundVisibility(0.0f);
        byte b3 = 15;
        n7Var.setOnFocusChangeListener(new xt0(this, b3));
        rj3Var.setCloseButtonOnClickListener(new en7(this, b));
        rj3Var.setCloseButtonHideDuration(80L);
        n7Var.addTextChangedListener(new jx4(this, (byte) 14));
        this.H = rj3Var;
        ks5Var.addView(rj3Var, ks5Var.indexOfChild(this.O), f2i.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        sn7 sn7Var = new sn7(context, this.resourceProvider);
        zm0 c2 = getBaseSimpleGlass().c.c(sn7Var, null, false);
        c2.q(Y0(true));
        c2.s(pm.M(18.0f));
        c2.r(pm.M(6.666f));
        sn7Var.setBlurredBackground(c2);
        sn7Var.setPadding(0, pm.M(7.0f), 0, pm.M(7.0f));
        sn7Var.setDelegate(new kg4(this));
        sn7Var.a(0, 0, md6.M0(2131747839, null));
        sn7Var.a(1, 1, md6.M0(2131754355, null));
        sn7Var.J.setItemAnimator(null);
        sn7Var.M.f();
        sn7Var.j(1.0f, 0);
        this.y = sn7Var;
        this.simpleActionBar.addView(sn7Var, f2i.e(-2, -2, 1));
        bn0 bn0Var = this.J0;
        if (bn0Var == null) {
            k25 k25Var = new k25();
            this.a = k25Var;
            k25Var.a(getThemedColor(i));
            bn0 bn0Var2 = new bn0(k25Var, k25Var, k25Var);
            this.J0 = bn0Var2;
            bn0Var = bn0Var2;
        }
        eg8 eg8Var = new eg8(context);
        this.L = eg8Var;
        zm0 c3 = bn0Var.c(eg8Var, new sm0(i, this.resourceProvider), false);
        c3.r(pm.M(8.0f));
        c3.s(pm.M(22.0f));
        this.L.setBackground(c3);
        bai.b(this.L, 0.02f, 1.2f);
        e61 e61Var = new e61(this.resourceProvider, context, true);
        this.M = e61Var;
        e61Var.setUseWrapContent(true);
        this.M.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        this.M.setRoundRadius(19);
        this.M.i(md6.M0(2131747825, null), false, true);
        this.M.setShowZero(true);
        this.M.setStateListAnimator(null);
        this.L.addView(this.M, f2i.e(-2, -1, 17));
        this.L.setOnClickListener(new cn7(this, b));
        ks5Var.addView(this.L, f2i.e(-2, 60, 81));
        this.N = null;
        h2(false);
        x1();
        setBulletinDelegate(new oz(this, b3));
        int currentPosition = this.x.getCurrentPosition();
        int i2 = this.k0;
        if (currentPosition != i2) {
            this.l0 = true;
            this.x.setPosition(i2);
            this.l0 = false;
        }
        return ks5Var;
    }

    public final void d2(int i) {
        zn7 zn7Var;
        if (this.h || this.Q || i != 1) {
            return;
        }
        lr1 lr1Var = this.x;
        if (lr1Var == null || lr1Var.getCurrentPosition() == i) {
            ao7 ao7Var = this.b[i];
            HashSet hashSet = ao7Var.f;
            if (hashSet.isEmpty() || (zn7Var = ao7Var.h) == null || zn7Var.getChildCount() == 0) {
                return;
            }
            zn7 zn7Var2 = ao7Var.h;
            int round = Math.round(T0(i));
            int height = zn7Var2.getHeight() - zn7Var2.getPaddingBottom();
            View m = zn7Var2.i3.m(0);
            if (m == null || m.getTop() < round - pm.M(1.0f)) {
                int i2 = -1;
                if (zn7Var2.canScrollVertically(-1)) {
                    for (int i3 = 0; i3 < zn7Var2.getChildCount(); i3++) {
                        View childAt = zn7Var2.getChildAt(i3);
                        int U = RecyclerView.U(childAt);
                        if (U >= 0 && childAt.getTop() >= round - pm.M(1.0f) && childAt.getBottom() <= pm.M(1.0f) + height && (i2 < 0 || U < i2)) {
                            i2 = U;
                        }
                    }
                    if (i2 >= 0) {
                        HashSet hashSet2 = new HashSet();
                        for (int i4 = 0; i4 < i2; i4++) {
                            zef G = zn7Var2.j3.G(i4);
                            if (G != null) {
                                Object obj = G.H;
                                if (obj instanceof n57) {
                                    String M1 = M1(((n57) obj).k);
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
    @Override // fq7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        int size;
        int i5;
        int i6;
        zn7 zn7Var;
        zn7 zn7Var2;
        rvb rvbVar;
        if (i == jq7.Q) {
            y1(1, true);
            return;
        }
        int i7 = jq7.R;
        ao7[] ao7VarArr = this.b;
        if (i == i7) {
            g2(ao7VarArr[0]);
            g2(ao7VarArr[1]);
            v0();
            boolean z = vo7.e(this.currentAccount).c;
            if (this.m0 || this.g0 || z == this.k0) {
                return;
            }
            this.k0 = z ? 1 : 0;
            lr1 lr1Var = this.x;
            if (lr1Var == null || lr1Var.getCurrentPosition() == z) {
                return;
            }
            this.l0 = true;
            this.x.setPosition(z ? 1 : 0);
            this.l0 = false;
            return;
        }
        if (i == jq7.W3) {
            boolean J3 = getMessagesController().J3();
            if (this.t0 != J3) {
                this.t0 = J3;
                g2(ao7VarArr[0]);
                v0();
                return;
            }
            return;
        }
        if (i == jq7.S) {
            p6d p6dVar = (p6d) objArr[0];
            if (p6dVar.filter_id != 0 || (rvbVar = p6dVar.max_position) == null) {
                return;
            }
            ao7 ao7Var = ao7VarArr[1];
            if (d1(rvbVar, ao7Var.J)) {
                ao7Var.J = p6dVar.max_position;
                hg7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new ka7(messagesStorage, ao7Var.I, ao7Var.J, (byte) 10));
                j2(1, true);
                return;
            }
            return;
        }
        if (i == jq7.r) {
            if (rd7.w1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false)) {
                return;
            }
            int b = vo7.b(this.currentAccount);
            if (b != this.B0) {
                this.B0 = b;
                g2(ao7VarArr[1]);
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
        jlb O0 = getMessagesController().O0(Long.valueOf(-longValue));
        if (!lc2.V(O0) || lc2.r0(O0)) {
            return;
        }
        ao7 ao7Var2 = ao7VarArr[1];
        boolean z2 = ao7Var2.u;
        ArrayList arrayList = ao7Var2.a;
        if (!z2) {
            return;
        }
        if (ao7Var2.t && ao7Var2.y) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) objArr[1];
        boolean isEmpty = arrayList.isEmpty();
        if (isEmpty || (zn7Var2 = ao7Var2.h) == null || zn7Var2.getChildCount() <= 0) {
            i3 = -1;
        } else {
            i3 = ao7Var2.h.i3.K0();
            View m = i3 >= 0 ? ao7Var2.h.i3.m(i3) : null;
            if (m != null) {
                i4 = m.getTop() - ao7Var2.h.getPaddingTop();
                int size2 = arrayList.size();
                size = arrayList2.size();
                i5 = 0;
                i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList2.get(i6);
                    i6++;
                    a9c a9cVar = ((n57) obj).k;
                    if (a9cVar != null && a9cVar.id > 0 && !(a9cVar instanceof ogc) && p0(ao7Var2, a9cVar, 0)) {
                        i5++;
                        if (!isEmpty && ao7Var2.J == null) {
                            ao7Var2.f.add(M1(a9cVar));
                        }
                    }
                }
                if (i5 <= 0) {
                    int size3 = arrayList.size() - size2;
                    if (isEmpty || size3 <= 0 || (zn7Var = ao7Var2.h) == null) {
                        g2(ao7Var2);
                    } else {
                        zn7Var.j3.O(false);
                        if (i3 >= 0) {
                            ao7Var2.h.i3.g1(i3 + size3, i4);
                        }
                        m2();
                        j2(1, true);
                    }
                    f2(ao7Var2);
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

    @Override // cl6
    public final o25 e() {
        return getBaseSimpleGlass().e();
    }

    public final boolean e1(int i, n57 n57Var) {
        bo7 bo7Var = (bo7) this.Z.get(I1(i, n57Var));
        return (bo7Var != null ? bo7Var.b : this.Y.b) > 0.5f;
    }

    public final void e2(int i) {
        ao7 ao7Var;
        zn7 zn7Var;
        jp7 jp7Var;
        if (i != 0 || !jp7.f(this.currentAccount) || (zn7Var = (ao7Var = this.b[i]).h) == null || zn7Var.j3 == null) {
            return;
        }
        int K02 = zn7Var.i3.K0();
        int M0 = ao7Var.h.i3.M0();
        if (K02 >= 0) {
            int size = ao7Var.h.j3.H.size();
            while (true) {
                jp7Var = this.u0;
                byte b = 1;
                if (K02 > M0 || K02 >= size) {
                    break;
                }
                zef G = ao7Var.h.j3.G(K02);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof n57) {
                        a9c a9cVar = ((n57) obj).k;
                        int i2 = jp7Var.a;
                        if (jp7.d(a9cVar) && jp7.f(i2) && !jp7Var.l) {
                            hp7.b(i2).c(new ep7(jp7Var, a9cVar, b));
                        }
                    }
                }
                K02++;
            }
            byte b2 = 0;
            int i3 = 0;
            for (int i4 = M0 + 1; i4 < size && i3 < 12; i4++) {
                zef G2 = ao7Var.h.j3.G(i4);
                if (G2 != null) {
                    Object obj2 = G2.H;
                    if (obj2 instanceof n57) {
                        a9c a9cVar2 = ((n57) obj2).k;
                        int i5 = jp7Var.a;
                        if (jp7.d(a9cVar2) && jp7.f(i5) && !jp7Var.l) {
                            String g = jp7.g(a9cVar2);
                            if (!jp7Var.c.containsKey(g) && !jp7Var.d.containsKey(g)) {
                                hp7.b(i5).c(new ep7(jp7Var, a9cVar2, b2));
                            }
                        }
                        i3++;
                    }
                }
            }
        }
    }

    public final boolean f1(boolean z) {
        zn7 zn7Var;
        ao7 ao7Var;
        if (md6.a0 != z) {
            return false;
        }
        boolean z2 = this.R;
        ao7[] ao7VarArr = this.b;
        if (z2) {
            ao7Var = ao7VarArr[2];
        } else {
            lr1 lr1Var = this.x;
            if (lr1Var == null) {
                zn7Var = null;
                return qm8.B(zn7Var) && zn7Var.r3;
            }
            ao7Var = ao7VarArr[lr1Var.getCurrentPosition()];
        }
        zn7Var = ao7Var.h;
        if (qm8.B(zn7Var)) {
            return false;
        }
    }

    public final /* synthetic */ void g1(zn7 zn7Var) {
        this.s0 = null;
        if (this.b[1].h != zn7Var) {
            return;
        }
        zn7Var.j3.O(false);
        zn7Var.B0(0);
        zn7Var.setTranslationY(pm.M(12.0f));
        zn7Var.animate().alpha(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(q33.h).withEndAction(null).start();
        this.glassEngine.g();
    }

    public final void g2(ao7 ao7Var) {
        zn7 zn7Var = ao7Var.h;
        if (zn7Var != null) {
            zn7Var.j3.O(true);
        }
        if (ao7Var.h == null || !jp7.f(this.currentAccount)) {
            return;
        }
        byte b = 0;
        int i = 0;
        while (true) {
            ao7[] ao7VarArr = this.b;
            if (i >= ao7VarArr.length) {
                i = -1;
                break;
            } else if (ao7VarArr[i] == ao7Var) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            ao7Var.h.post(new dn7(this, i, b));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x038f, code lost:
    
        if (r7.booleanValue() != false) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x04fe, code lost:
    
        if (r28 != 2) goto L225;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h1(int i, ao7 ao7Var, Context context, ArrayList arrayList) {
        boolean z;
        ra4 ra4Var;
        ra4 ra4Var2;
        ra4 ra4Var3;
        ra4 ra4Var4;
        int i2;
        HashSet hashSet;
        boolean z2;
        HashSet hashSet2;
        int i3;
        boolean z3;
        ra4 ra4Var5;
        String str;
        if (i == 2 && TextUtils.isEmpty(this.U)) {
            return;
        }
        nja m0 = m0(i);
        boolean z4 = m0 != null;
        HashMap hashMap = new HashMap();
        if (m0 != null) {
            ArrayList arrayList2 = (ArrayList) m0.i;
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                fo7 fo7Var = (fo7) obj;
                if (!fo7Var.j && (str = fo7Var.i) != null) {
                    hashMap.put(str, fo7Var);
                }
            }
        }
        n94 n94Var = new n94();
        n94Var.a = z4;
        n94Var.c = epg.a[0];
        n94Var.d = false;
        n94Var.b = (byte) 4;
        boolean z5 = X0(ao7Var) && !b1(i);
        if (i == 1 && z5) {
            int b2 = b2();
            if (b2 == 0) {
                z = z4;
                ra4Var = null;
            } else {
                if (b2 == 1) {
                    ra4Var = new ra4("news_sources", "archive");
                    int max = Math.max(1, vo7.b(this.currentAccount));
                    ra4Var.c = md6.G(max, "NewsSourcesArchive", Integer.valueOf(max));
                    na4 na4Var = new na4(new en7(this, (byte) 14), md6.M0(2131747799, null), true);
                    ArrayList arrayList3 = ra4Var.l;
                    arrayList3.add(na4Var);
                    arrayList3.add(new na4(new en7(this, (byte) 15), md6.M0(2131747800, null), false));
                    z = z4;
                } else {
                    ra4 ra4Var6 = new ra4("news_sources", "folders");
                    ra4Var6.c = md6.M0(2131747802, null);
                    ArrayList d = vo7.d(this.currentAccount);
                    boolean z6 = this.r0;
                    HashSet hashSet3 = this.o0;
                    if (!z6) {
                        this.r0 = true;
                        hashSet3.clear();
                        if (rd7.w1(this.currentAccount).d4.getBoolean("news_src_folders_answered", false)) {
                            hashSet3.addAll(new HashSet(vo7.e(this.currentAccount).b));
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
                        xc7 xc7Var = (xc7) obj2;
                        ArrayList arrayList4 = d;
                        int i6 = size2;
                        boolean z7 = z4;
                        ra4Var6.i.add(new pa4(xc7Var.b, String.valueOf(xc7Var.a), null));
                        if (hashSet3.contains(Integer.valueOf(xc7Var.a))) {
                            ra4Var6.j.add(String.valueOf(xc7Var.a));
                        }
                        d = arrayList4;
                        size2 = i6;
                        z4 = z7;
                    }
                    z = z4;
                    ra4Var6.k = new fn7(this, (byte) 4);
                    ra4Var = ra4Var6;
                }
                if (this.n0 != 0) {
                    ra4Var.m = new en7(this, (byte) 16);
                }
            }
        } else {
            z = z4;
            ra4Var = null;
        }
        if (ra4Var != null) {
            arrayList.add(qa4.i(ra4Var));
        }
        if (!z5 || i == 2 || (rd7.w1(this.currentAccount).d4.getBoolean("news_pinch_done", false) && !this.C0)) {
            ra4Var2 = null;
        } else {
            boolean z8 = this.C0 ? this.D0 : this.Y.b > 0.5f;
            ra4Var2 = new ra4("news_pinch", "hint");
            ra4Var2.c = md6.M0(z8 ? 2131747828 : 2131747827, null);
            ra4Var2.g = "pinch";
            ra4Var2.f = Boolean.valueOf(!z8);
            ra4Var2.e = new qn7(this, z8);
            ra4Var2.h = new en7(this, (byte) 7);
            if (this.C0) {
                ra4Var2.m = new en7(this, (byte) 8);
            }
        }
        if (ra4Var2 != null && this.E0 < 0) {
            this.E0 = this.X ? 1 : 2;
        }
        HashMap hashMap2 = i == 1 ? new HashMap() : null;
        HashSet hashSet5 = i == 0 ? new HashSet(new ArrayList(vo7.e(this.currentAccount).g)) : null;
        if (i == 0 && z5 && ((!rd7.w1(this.currentAccount).d4.getBoolean("news_tr_answered", false) || this.w0) && (this.w0 || getMessagesController().J3()))) {
            ra4Var4 = new ra4("news_translate", !this.v0 ? "ask" : "languages");
            if (this.v0) {
                ra4Var3 = ra4Var2;
                ra4Var4.c = md6.M0(2131747793, null);
                n0(ra4Var4, this.currentAccount, this.x0);
                ra4Var4.k = new fn7(this, (byte) 3);
            } else {
                String l = jp7.l(this.currentAccount);
                String I0 = qaf.I0(l);
                if (I0 != null) {
                    l = I0;
                }
                ra4Var4.c = md6.a0(null, null, 2131747795, l);
                ra4Var3 = ra4Var2;
                na4 na4Var2 = new na4(new en7(this, (byte) 9), md6.M0(2131747792, null), true);
                ArrayList arrayList5 = ra4Var4.l;
                arrayList5.add(na4Var2);
                arrayList5.add(new na4(new en7(this, (byte) 10), md6.M0(2131747796, null), false));
            }
            if (this.w0) {
                ra4Var4.m = new en7(this, (byte) 11);
            }
        } else {
            ra4Var3 = ra4Var2;
            ra4Var4 = null;
        }
        ArrayList arrayList6 = ao7Var.a;
        int size3 = arrayList6.size();
        int i7 = 0;
        int i8 = 0;
        while (i8 < size3) {
            Object obj3 = arrayList6.get(i8);
            i8++;
            ArrayList arrayList7 = arrayList6;
            if (obj3 instanceof n57) {
                n57 n57Var = (n57) obj3;
                if (hashSet5 != null) {
                    i3 = size3;
                    if (hashSet5.contains(Long.valueOf(-n57.E0(n57Var.k)))) {
                        arrayList6 = arrayList7;
                        size3 = i3;
                    }
                } else {
                    i3 = size3;
                }
                if (ra4Var3 != null && i7 == this.E0) {
                    arrayList.add(qa4.i(ra4Var3));
                    ra4Var3 = null;
                }
                if (ra4Var4 != null && i7 == 3) {
                    arrayList.add(qa4.i(ra4Var4));
                    ra4Var4 = null;
                }
                if (hashMap2 != null) {
                    HashSet hashSet6 = this.s0;
                    a9c a9cVar = n57Var.k;
                    if (hashSet6 == null) {
                        Boolean bool = (Boolean) hashMap2.get(Long.valueOf(n57.E0(a9cVar)));
                        if (bool == null) {
                            Long valueOf = Long.valueOf(n57.E0(n57Var.k));
                            hashSet2 = hashSet5;
                            ra4Var5 = ra4Var4;
                            z3 = z5;
                            Boolean valueOf2 = Boolean.valueOf(vo7.h(this.currentAccount, n57.E0(n57Var.k)));
                            hashMap2.put(valueOf, valueOf2);
                            bool = valueOf2;
                        } else {
                            hashSet2 = hashSet5;
                            ra4Var5 = ra4Var4;
                            z3 = z5;
                        }
                    } else if (hashSet6.contains(Long.valueOf(n57.E0(a9cVar)))) {
                        hashSet2 = hashSet5;
                        ra4Var5 = ra4Var4;
                        z3 = z5;
                    }
                    ra4Var4 = ra4Var5;
                }
                hashSet2 = hashSet5;
                ra4Var5 = ra4Var4;
                z3 = z5;
                ArrayList arrayList8 = (ArrayList) ao7Var.c.get(n57Var);
                int i9 = y94.b;
                zef M = zef.M(y94.class);
                M.H = n57Var;
                M.I = arrayList8 == null ? null : new ArrayList(arrayList8);
                M.d = n57Var.j1();
                M.C = n57.E0(n57Var.k);
                arrayList.add(M);
                i7++;
                fo7 fo7Var2 = (!z || hashMap.isEmpty()) ? null : (fo7) hashMap.get(M1(n57Var.k));
                if (fo7Var2 != null) {
                    int i10 = k94.b;
                    zef M2 = zef.M(k94.class);
                    M2.H = fo7Var2;
                    M2.I = n94Var;
                    M2.d = (int) (-(fo7Var2.a + 1000));
                    arrayList.add(M2);
                }
                ra4Var4 = ra4Var5;
            } else {
                hashSet2 = hashSet5;
                i3 = size3;
                z3 = z5;
                ArrayList arrayList9 = this.c;
                if (!arrayList9.isEmpty()) {
                    ArrayList j = vo7.j(arrayList9);
                    fn7 fn7Var = new fn7(this, (byte) 2);
                    int i11 = p94.b;
                    zef M3 = zef.M(p94.class);
                    M3.H = new q94(j, this.d, fn7Var);
                    arrayList.add(M3);
                } else if (this.r) {
                    arrayList.add(zef.e(-2, md6.M0(2131745580, null)));
                }
            }
            arrayList6 = arrayList7;
            size3 = i3;
            hashSet5 = hashSet2;
            z5 = z3;
        }
        boolean z9 = z5;
        if (b1(i)) {
            if (ao7Var.r == null) {
                fl4 fl4Var = new fl4(context, this.resourceProvider);
                ao7Var.r = fl4Var;
                fl4Var.setViewType(39);
                z2 = false;
                ao7Var.r.setIsSingleCell(false);
            } else {
                z2 = false;
            }
            arrayList.add(zef.r(ao7Var.r, z2));
        } else if ((i == 2 || (!ao7Var.y && ao7Var.E)) && (ao7Var.t || !ao7Var.u)) {
            arrayList.add(zef.q(-10, 39));
        } else if (ao7Var.w) {
            ViewGroup viewGroup = ao7Var.q;
            if (viewGroup == null) {
                viewGroup = i == 2 ? H0(context) : G0(context, ao7Var.s);
                ao7Var.q = viewGroup;
            }
            arrayList.add(zef.r(viewGroup, true));
        } else {
            if (i == 1 && z9 && !ao7Var.t && ao7Var.u) {
                int size4 = arrayList.size();
                int i12 = 0;
                while (i12 < size4) {
                    Object obj4 = arrayList.get(i12);
                    i12++;
                    if (((zef) obj4).H instanceof n57) {
                    }
                }
                ViewGroup viewGroup2 = ao7Var.q;
                if (viewGroup2 == null) {
                    viewGroup2 = G0(context, ao7Var.s);
                    ao7Var.q = viewGroup2;
                }
                zef zefVar = new zef(-1);
                zefVar.c = viewGroup2;
                zefVar.A = -2;
                arrayList.add(zefVar);
            }
            if (!ao7Var.t && ao7Var.u) {
                if (!arrayList.isEmpty()) {
                    i2 = ao7Var.v ? 2 : 2;
                }
                if (ao7Var.q == null) {
                    ao7Var.q = i == i2 ? H0(context) : G0(context, ao7Var.s);
                }
                if (arrayList.isEmpty()) {
                    arrayList.add(zef.r(ao7Var.q, true));
                } else {
                    ((zef) b50.g(1, arrayList)).j = true;
                    ViewGroup viewGroup3 = ao7Var.q;
                    zef zefVar2 = new zef(-1);
                    zefVar2.c = viewGroup3;
                    zefVar2.A = -2;
                    arrayList.add(zefVar2);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            ((zef) b50.g(1, arrayList)).j = true;
        }
        if (i == 0) {
            HashSet hashSet7 = new HashSet();
            int size5 = arrayList.size();
            int i13 = 0;
            while (i13 < size5) {
                Object obj5 = arrayList.get(i13);
                i13++;
                Object obj6 = ((zef) obj5).H;
                if (obj6 instanceof n57) {
                    hashSet7.add(jp7.g(((n57) obj6).k));
                }
            }
            jp7 jp7Var = this.u0;
            HashSet hashSet8 = jp7Var.e;
            ArrayList arrayList10 = jp7Var.g;
            int i14 = jp7Var.a;
            String l2 = jp7.l(i14);
            ArrayList arrayList11 = jp7Var.i;
            for (int size6 = arrayList11.size() - 1; size6 >= 0; size6--) {
                a9c a9cVar2 = (a9c) arrayList11.get(size6);
                if (!hashSet7.contains(jp7.g(a9cVar2))) {
                    arrayList11.remove(size6);
                    hashSet8.remove(jp7.a(a9cVar2, l2));
                    int i15 = jp7Var.k;
                    String str2 = a9cVar2.message;
                    jp7Var.k = i15 - (str2 == null ? 0 : str2.length());
                }
            }
            if (arrayList11.isEmpty()) {
                jp7Var.k = 0;
                ht6 ht6Var = jp7Var.j;
                if (ht6Var != null) {
                    pm.r(ht6Var);
                    jp7Var.j = null;
                }
            }
            for (int size7 = arrayList10.size() - 1; size7 >= 0; size7--) {
                fp7 fp7Var = (fp7) arrayList10.get(size7);
                int i16 = 0;
                while (true) {
                    ArrayList arrayList12 = fp7Var.a;
                    hashSet = fp7Var.c;
                    if (i16 >= arrayList12.size()) {
                        break;
                    }
                    String str3 = fp7Var.b[i16];
                    if (hashSet.contains(str3) && !hashSet7.contains(jp7.g((a9c) fp7Var.a.get(i16)))) {
                        hashSet.remove(str3);
                        hashSet8.remove(str3);
                    }
                    i16++;
                }
                if (hashSet.isEmpty()) {
                    fp7Var.e = true;
                    arrayList10.remove(size7);
                    ConnectionsManager.getInstance(i14).cancelRequest(fp7Var.d, true);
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
                String M0 = md6.M0((i2 != 2 || i2 == 3) ? 2131747801 : 2131747825, null);
                this.M.i(M0, z, true);
                this.M.c(size, z);
                this.L.setContentDescription(M0 + ", " + size);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.L.getLayoutParams();
                layoutParams.bottomMargin = pm.M(72.0f) + this.K;
                this.L.setLayoutParams(layoutParams);
            }
            this.N = Boolean.valueOf(z2);
            this.L.animate().cancel();
            if (z && z3) {
                eg8 eg8Var = this.L;
                if (z2) {
                    if (eg8Var.getVisibility() != 0) {
                        this.L.setAlpha(0.0f);
                        this.L.setScaleX(0.7f);
                        this.L.setScaleY(0.7f);
                        this.L.setTranslationY(pm.M(10.0f));
                    }
                    this.L.setVisibility(0);
                    this.L.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(q33.h).withEndAction(null).start();
                } else {
                    eg8Var.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(pm.M(10.0f)).setDuration(320L).setInterpolator(q33.h).withEndAction(new en7(this, (byte) 17)).start();
                }
            } else {
                this.L.setAlpha(z2 ? 1.0f : 0.0f);
                this.L.setScaleX(z2 ? 1.0f : 0.7f);
                this.L.setScaleY(z2 ? 1.0f : 0.7f);
                this.L.setTranslationY(z2 ? 0.0f : pm.M(10.0f));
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
            String M02 = md6.M0((i22 != 2 || i22 == 3) ? 2131747801 : 2131747825, null);
            this.M.i(M02, z, true);
            this.M.c(size2, z);
            this.L.setContentDescription(M02 + ", " + size2);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.L.getLayoutParams();
            layoutParams2.bottomMargin = pm.M(72.0f) + this.K;
            this.L.setLayoutParams(layoutParams2);
        }
        int i4 = 0;
        while (true) {
            ao7[] ao7VarArr = this.b;
            if (i4 >= ao7VarArr.length) {
                return;
            }
            ao7 ao7Var = ao7VarArr[i4];
            if (ao7Var.h != null && ao7Var.h.getPaddingBottom() != (S0 = S0(i4))) {
                zn7 zn7Var = ao7Var.h;
                zn7Var.setPadding(0, zn7Var.getPaddingTop(), 0, S0);
                ViewGroup viewGroup = ao7Var.q;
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
    public final void i1(int i, ao7 ao7Var, zef zefVar, View view, Float f, Float f2) {
        int i2 = 0;
        if (view instanceof o94) {
            o94 o94Var = (o94) view;
            float floatValue = f.floatValue();
            float floatValue2 = f2.floatValue();
            float f3 = o94Var.T;
            l94 l94Var = o94Var.V;
            float f4 = l94Var.i;
            l94 l94Var2 = o94Var.W;
            float V1 = pm.V1(f4, l94Var2.i, f3);
            float V12 = pm.V1(l94Var.j, l94Var2.j, f3);
            RectF rectF = o94Var.y;
            rectF.set(V1 - pm.M(8.0f), V12 - pm.M(16.0f), V1 + o94Var.e0 + pm.M(8.0f), V12 + pm.M(16.0f));
            if (rectF.contains(floatValue, floatValue2)) {
                i2 = 1;
            } else if (f3 > 0.5f && o94Var.N.b != 4) {
                o94Var.e(rectF, f3);
                if (!rectF.contains(floatValue, floatValue2) && (!o94Var.a() || o94Var.N.b != 3 || !o94Var.k0.contains(floatValue, floatValue2))) {
                    int i3 = 0;
                    while (true) {
                        RectF[] rectFArr = l94Var2.e;
                        if (i3 >= rectFArr.length) {
                            break;
                        }
                        o94.l(f3, rectF, l94Var.e[i3], rectFArr[i3]);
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
                Z1(o94Var);
                return;
            }
            if (i2 == 1) {
                pf5.V0(getParentActivity(), this, this.resourceProvider, null);
                return;
            }
            fo7 ad = o94Var.getAd();
            if (ad != null) {
                F1(ad);
                return;
            }
            return;
        }
        Object obj = zefVar.H;
        int i4 = -1;
        if (!(obj instanceof n57)) {
            int i5 = zefVar.d;
            if (i5 == -1) {
                y1(i, ao7Var.z);
                return;
            } else {
                if (i5 == -2) {
                    x1();
                    return;
                }
                return;
            }
        }
        n57 n57Var = (n57) obj;
        ea4 ea4Var = view instanceof ea4 ? (ea4) view : null;
        if (ea4Var != null) {
            float floatValue3 = f.floatValue();
            float floatValue4 = f2.floatValue();
            w94 w94Var = ea4Var.O;
            if (ea4Var.h0 >= 1.0f && w94Var.getVisibility() == 0 && floatValue4 >= w94Var.getTop() && floatValue4 <= w94Var.getBottom()) {
                float scrollX = (floatValue3 + w94Var.getScrollX()) - ea4.n();
                int i6 = 0;
                while (true) {
                    int[] iArr = ea4Var.K0;
                    if (i6 >= iArr.length) {
                        break;
                    }
                    if (scrollX >= iArr[i6] && scrollX <= r11 + ea4Var.L0[i6]) {
                        i4 = i6;
                        break;
                    }
                    i6++;
                }
            }
        }
        if (i4 >= 0) {
            ArrayList arrayList = new ArrayList(ea4Var.getMedia());
            if (i4 >= arrayList.size() || getParentActivity() == null) {
                return;
            }
            String f5 = ab4.f((n57) arrayList.get(i4));
            n57 message = ea4Var.getMessage();
            db4 M0 = f5 != null ? M0(i, message, "open_media", f5) : null;
            n57 n57Var2 = (n57) arrayList.get(0);
            PhotoViewer.s0().U1(null, this, null);
            if (!PhotoViewer.s0().o1(arrayList, i4, n57.E0(n57Var2.k), 0L, 0L, new rn7(this, i, message)) || M0 == null) {
                return;
            }
            x0(M0, true, null);
            return;
        }
        if (ea4Var != null && ea4Var.h0 > 0.5f && ea4Var.b0 && ea4Var.G0 > ea4Var.H0 && ea4Var.i0 < 1.0f) {
            if (ea4Var.getParent() instanceof View) {
                View view2 = (View) ea4Var.getParent();
                float showMoreBottom = ea4Var.getShowMoreBottom() + ea4Var.getY();
                if (showMoreBottom <= view2.getHeight() - view2.getPaddingBottom()) {
                }
            }
            String I1 = I1(i, n57Var);
            HashMap hashMap = this.a0;
            bo7 bo7Var = (bo7) hashMap.get(I1);
            if (bo7Var == null || bo7Var.b < 1.0f) {
                O1(M0(i, n57Var, "expand", null));
            }
            if (bo7Var == null) {
                bo7Var = new bo7(this, 0.0f, 0.0f);
                hashMap.put(I1, bo7Var);
            }
            bo7Var.a(1.0f);
            return;
        }
        Bundle bundle = new Bundle();
        long E0 = n57.E0(n57Var.k);
        bundle.putLong(E0 < 0 ? "chat_id" : "user_id", Math.abs(E0));
        bundle.putInt("message_id", n57Var.j1());
        bundle.putBoolean("from_news", true);
        if (getMessagesController().C(bundle, this, null, null)) {
            B0(i, n57Var);
            ku1 ku1Var = new ku1(bundle);
            ku1Var.Kb = n57Var;
            this.e0.b();
            K1(ku1Var, i, n57Var);
            presentFragment(ku1Var);
        }
    }

    public final void i2(boolean z) {
        zja zjaVar = this.P;
        if (zjaVar != null) {
            zjaVar.setContentDescription(md6.M0(this.X ? 2131747843 : 2131747840, null));
            p39 iconView = this.P.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.z0 == null) {
                n39 n39Var = new n39(R.raw.media_shrink, pm.M(24.0f), pm.M(24.0f));
                n39Var.N(iconView);
                n39Var.F(true);
                n39Var.h = true;
                n39Var.G(0);
                this.z0 = n39Var;
                n39 n39Var2 = new n39(R.raw.media_enlarge, pm.M(24.0f), pm.M(24.0f));
                n39Var2.N(iconView);
                n39Var2.F(true);
                n39Var2.h = true;
                n39Var2.G(0);
                this.A0 = n39Var2;
            }
            n39 n39Var3 = this.X ? this.A0 : this.z0;
            if (!z || (Build.VERSION.SDK_INT >= 26 && !ValueAnimator.areAnimatorsEnabled())) {
                n39Var3.stop();
                n39Var3.J(n39Var3.e[0] - 1, false, false);
                iconView.setImageDrawable(n39Var3);
            } else {
                this.z0.I(0);
                this.A0.I(0);
                iconView.setImageDrawable(n39Var3);
                n39Var3.start();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final Boolean j1(final int i, zef zefVar, View view) {
        final n57 n57Var;
        uv5 uv5Var;
        final int i2;
        Bundle bundle;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        int i3;
        final eo7 eo7Var = this;
        if (view instanceof o94) {
            eo7Var.Z1((o94) view);
            return Boolean.TRUE;
        }
        Object obj = zefVar.H;
        if (!(obj instanceof n57) || !(view instanceof ea4)) {
            return Boolean.FALSE;
        }
        ea4 ea4Var = (ea4) view;
        final n57 n57Var2 = (n57) obj;
        ArrayList arrayList = (ArrayList) zefVar.I;
        bo7 bo7Var = (bo7) eo7Var.Z.get(I1(i, n57Var2));
        if (bo7Var == null) {
            bo7Var = eo7Var.Y;
        }
        if (!bo7Var.b() && eo7Var.fragmentView != null) {
            final byte b = 1;
            final byte b2 = 0;
            boolean z = i != 1;
            if (arrayList == null || arrayList.isEmpty()) {
                arrayList = new ArrayList(Collections.singletonList(n57Var2));
            }
            final ArrayList arrayList2 = arrayList;
            if (eo7Var.e1(i, n57Var2)) {
                final uv5 K = uv5.K(eo7Var, ea4Var);
                if (z) {
                    final byte b3 = 0;
                    Runnable runnable = new Runnable(eo7Var) { // from class: jn7
                        public final /* synthetic */ eo7 b;

                        {
                            this.b = eo7Var;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            n57 n57Var3 = n57Var2;
                            int i4 = i;
                            uv5 uv5Var2 = K;
                            eo7 eo7Var2 = this.b;
                            eo7Var2.getClass();
                            switch (b4) {
                                case 0:
                                    uv5Var2.v();
                                    eo7Var2.V1(i4, n57Var3, true);
                                    break;
                                default:
                                    uv5Var2.B = true;
                                    uv5Var2.v();
                                    eo7Var2.V1(i4, n57Var3, false);
                                    break;
                            }
                        }
                    };
                    final byte b4 = 1;
                    eo7Var = this;
                    Runnable runnable2 = new Runnable(eo7Var) { // from class: jn7
                        public final /* synthetic */ eo7 b;

                        {
                            this.b = eo7Var;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b42 = b4;
                            n57 n57Var3 = n57Var2;
                            int i4 = i;
                            uv5 uv5Var2 = K;
                            eo7 eo7Var2 = this.b;
                            eo7Var2.getClass();
                            switch (b42) {
                                case 0:
                                    uv5Var2.v();
                                    eo7Var2.V1(i4, n57Var3, true);
                                    break;
                                default:
                                    uv5Var2.B = true;
                                    uv5Var2.v();
                                    eo7Var2.V1(i4, n57Var3, false);
                                    break;
                            }
                        }
                    };
                    uv5Var = K;
                    i2 = i;
                    n57Var = n57Var2;
                    uv5Var.q(eo7Var.N0(22, runnable, runnable2));
                    uv5Var.k();
                } else {
                    n57Var = n57Var2;
                    uv5Var = K;
                    i2 = i;
                }
                final String L0 = eo7Var.L0(i2, n57Var);
                if (L0 != null) {
                    boolean[] zArr = new boolean[1];
                    uv5Var.b(R.drawable.msg_block2, md6.a0(null, null, zArr[0] ? 2131751280 : 2131751279, qaf.H0(L0, zArr, null)), new Runnable(eo7Var) { // from class: kn7
                        public final /* synthetic */ eo7 b;

                        {
                            this.b = eo7Var;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b2;
                            String str = L0;
                            eo7 eo7Var2 = this.b;
                            switch (b5) {
                                case 0:
                                    eo7Var2.K0(str);
                                    break;
                                default:
                                    eo7Var2.K0(str);
                                    break;
                            }
                        }
                    }, false);
                    uv5Var.H();
                }
                final byte b5 = 0;
                uv5Var.b(R.drawable.msg_share, md6.M0(2131744982, null), new Runnable(eo7Var) { // from class: ln7
                    public final /* synthetic */ eo7 b;

                    {
                        this.b = eo7Var;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b5) {
                            case 0:
                                this.b.Q0(i2, n57Var, arrayList2);
                                break;
                            default:
                                this.b.Q0(i2, n57Var, arrayList2);
                                break;
                        }
                    }
                }, false);
                int[] iArr = new int[2];
                eo7Var.fragmentView.getLocationInWindow(iArr);
                int R0 = eo7Var.R0() + iArr[1];
                int M = pm.M(72.0f) + ((eo7Var.fragmentView.getRootView().getHeight() - iArr[1]) - eo7Var.fragmentView.getHeight()) + eo7Var.K;
                float M2 = (r2 - pm.M(16.0f)) / ea4Var.getWidth();
                float M3 = pm.M(22.0f) / M2;
                uv5Var.Z(new xn7(M3, M2, eo7Var.getThemedColor(eve.X5)));
                uv5Var.C = pm.M(22.0f);
                uv5Var.y = true;
                uv5Var.z = true;
                uv5Var.D = 0.5f;
                uv5Var.l = (int) M3;
                uv5Var.k = 0;
                uv5Var.u = true;
                uv5Var.v = true;
                uv5Var.S = true;
                uv5Var.b0 = M2;
                uv5Var.c0 = true;
                uv5Var.a0 = true;
                uv5Var.W = R0;
                uv5Var.X = M;
                uv5Var.o0 = true;
                uv5Var.g0 = true;
                uv5Var.c0();
            } else if (eo7Var.getParentActivity() != null) {
                Point point = pm.q;
                if (point.x <= point.y) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("chat_id", -n57.E0(n57Var2.k));
                    bundle2.putInt("message_id", n57Var2.j1());
                    if (eo7Var.getMessagesController().C(bundle2, eo7Var, null, null)) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, eo7Var.resourceProvider, eo7Var.getParentActivity());
                        if (z) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.a(eo7Var.N0(12, new Runnable(eo7Var) { // from class: pn7
                                public final /* synthetic */ eo7 b;

                                {
                                    this.b = eo7Var;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b2;
                                    n57 n57Var3 = n57Var2;
                                    int i4 = i;
                                    eo7 eo7Var2 = this.b;
                                    switch (b6) {
                                        case 0:
                                            eo7Var2.finishPreviewFragment();
                                            eo7Var2.V1(i4, n57Var3, true);
                                            break;
                                        default:
                                            eo7Var2.finishPreviewFragment();
                                            eo7Var2.V1(i4, n57Var3, false);
                                            break;
                                    }
                                }
                            }, new Runnable(eo7Var) { // from class: pn7
                                public final /* synthetic */ eo7 b;

                                {
                                    this.b = eo7Var;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b;
                                    n57 n57Var3 = n57Var2;
                                    int i4 = i;
                                    eo7 eo7Var2 = this.b;
                                    switch (b6) {
                                        case 0:
                                            eo7Var2.finishPreviewFragment();
                                            eo7Var2.V1(i4, n57Var3, true);
                                            break;
                                        default:
                                            eo7Var2.finishPreviewFragment();
                                            eo7Var2.V1(i4, n57Var3, false);
                                            break;
                                    }
                                }
                            }), f2i.o(-1, 64));
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new l8(eo7Var.getParentActivity(), eo7Var.resourceProvider), f2i.o(-1, 8));
                        }
                        final String L02 = eo7Var.L0(i, n57Var2);
                        if (L02 != null) {
                            boolean z2 = !z;
                            boolean[] zArr2 = new boolean[1];
                            String a0 = md6.a0(null, null, zArr2[0] ? 2131751280 : 2131751279, qaf.H0(L02, zArr2, null));
                            Runnable runnable3 = new Runnable(eo7Var) { // from class: kn7
                                public final /* synthetic */ eo7 b;

                                {
                                    this.b = eo7Var;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b;
                                    String str = L02;
                                    eo7 eo7Var2 = this.b;
                                    switch (b52) {
                                        case 0:
                                            eo7Var2.K0(str);
                                            break;
                                        default:
                                            eo7Var2.K0(str);
                                            break;
                                    }
                                }
                            };
                            i3 = 2131744982;
                            bundle = bundle2;
                            c8 L1 = L1(actionBarPopupWindow$ActionBarPopupWindowLayout2, z2, false, R.drawable.msg_block2, a0, runnable3);
                            actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                            L1.setMultiline(false);
                        } else {
                            bundle = bundle2;
                            actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                            i3 = 2131744982;
                        }
                        final byte b6 = 1;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        L1(actionBarPopupWindow$ActionBarPopupWindowLayout3, !z && L02 == null, true, R.drawable.msg_share, md6.M0(i3, null), new Runnable(this) { // from class: ln7
                            public final /* synthetic */ eo7 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                switch (b6) {
                                    case 0:
                                        this.b.Q0(i, n57Var2, arrayList2);
                                        break;
                                    default:
                                        this.b.Q0(i, n57Var2, arrayList2);
                                        break;
                                }
                            }
                        });
                        V0();
                        View view2 = this.fragmentView;
                        if (view2 != null && view2.getWidth() != 0) {
                            if (this.I0 == null) {
                                wb wbVar = new wb((byte) 24, getParentActivity(), this);
                                this.I0 = wbVar;
                                wbVar.setForeground(new ColorDrawable(im2.p(getThemedColor(eve.X5), 100)));
                                this.I0.setImportantForAccessibility(2);
                                this.I0.setOnClickListener(new cn7(this, (byte) 1));
                                ((FrameLayout) this.fragmentView).addView(this.I0, f2i.c(-1.0f, -1));
                            }
                            int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
                            int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
                            Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                            createBitmap.eraseColor(getThemedColor(eve.X5));
                            Canvas canvas = new Canvas(createBitmap);
                            canvas.scale(0.11111111f, 0.11111111f);
                            this.I0.setVisibility(8);
                            this.fragmentView.draw(canvas);
                            Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / jq7.J2));
                            this.I0.setBackground(new BitmapDrawable(getParentActivity().getResources(), createBitmap));
                            this.I0.setAlpha(0.0f);
                            this.I0.setVisibility(0);
                            this.I0.bringToFront();
                            X1(false);
                        }
                        B0(i, n57Var2);
                        ku1 ku1Var = new ku1(bundle);
                        if (presentFragmentAsPreviewWithMenu(ku1Var, actionBarPopupWindow$ActionBarPopupWindowLayout3)) {
                            ku1Var.sa = true;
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
        ao7[] ao7VarArr = this.b;
        ao7 ao7Var = ao7VarArr[i];
        if (ao7Var.l == null) {
            return;
        }
        if (!this.Q) {
            boolean z3 = ao7Var.H;
            if (i == 0) {
                if (z3) {
                    str = md6.M0(2131747832, null);
                }
            } else if (z3) {
                str = md6.M0(2131747832, null);
            } else if (ao7Var.h != null) {
                ao7 ao7Var2 = ao7VarArr[1];
                zn7 zn7Var = ao7Var2.h;
                int i2 = -1;
                if (zn7Var != null && zn7Var.getChildCount() != 0) {
                    int round = Math.round(T0(1));
                    for (int i3 = 0; i3 < ao7Var2.h.getChildCount(); i3++) {
                        View childAt = ao7Var2.h.getChildAt(i3);
                        ao7Var2.h.getClass();
                        int U = RecyclerView.U(childAt);
                        if (U >= 0 && childAt.getBottom() > pm.M(1.0f) + round && (i2 < 0 || U < i2)) {
                            i2 = U;
                        }
                    }
                }
                if (i2 > 0) {
                    int i4 = 0;
                    for (int i5 = 0; i5 < i2; i5++) {
                        zef G = ao7Var.h.j3.G(i5);
                        if (G != null) {
                            Object obj = G.H;
                            if (obj instanceof n57) {
                                a9c a9cVar = ((n57) obj).k;
                                if (ao7Var.J != null) {
                                    rvb rvbVar = new rvb();
                                    rvbVar.date = a9cVar.date;
                                    rvbVar.id = a9cVar.id;
                                    if (!d1(rvbVar, ao7Var.J)) {
                                    }
                                    i4++;
                                } else {
                                    if (!ao7Var.f.contains(M1(a9cVar))) {
                                    }
                                    i4++;
                                }
                            }
                        }
                    }
                    if (i4 > 0) {
                        str = md6.a0(null, null, 2131747831, Integer.valueOf(i4));
                    }
                }
            }
            z2 = str != null;
            if (z2) {
                TextView textView = ao7Var.o;
                if (textView != null && !TextUtils.equals(textView.getText(), str)) {
                    ao7Var.o.setText(str);
                    co7 co7Var = ao7Var.l;
                    if (co7Var.isInLayout()) {
                        co7Var.post(new ht6(co7Var, (byte) 21));
                    }
                }
                ao7Var.l.setContentDescription(str);
            }
            bool = ao7Var.p;
            if (bool == null && bool.booleanValue() == z2) {
                return;
            }
            ao7Var.p = Boolean.valueOf(z2);
            ao7Var.l.animate().cancel();
            co7 co7Var2 = ao7Var.l;
            if (z) {
                co7Var2.setAlpha(z2 ? 1.0f : 0.0f);
                ao7Var.l.setScaleX(z2 ? 1.0f : 0.7f);
                ao7Var.l.setScaleY(z2 ? 1.0f : 0.7f);
                ao7Var.l.setTranslationY(z2 ? 0.0f : -pm.M(10.0f));
                ao7Var.l.setVisibility(z2 ? 0 : 4);
                return;
            }
            if (!z2) {
                co7Var2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(-pm.M(10.0f)).setDuration(320L).setInterpolator(q33.h).withEndAction(new ht6(ao7Var, (byte) 23)).start();
                return;
            }
            if (co7Var2.getVisibility() != 0) {
                ao7Var.l.setAlpha(0.0f);
                ao7Var.l.setScaleX(0.7f);
                ao7Var.l.setScaleY(0.7f);
                ao7Var.l.setTranslationY(-pm.M(10.0f));
            }
            ao7Var.l.setVisibility(0);
            ao7Var.l.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(q33.h).withEndAction(null).start();
            return;
        }
        str = null;
        if (str != null) {
        }
        if (z2) {
        }
        bool = ao7Var.p;
        if (bool == null) {
        }
        ao7Var.p = Boolean.valueOf(z2);
        ao7Var.l.animate().cancel();
        co7 co7Var22 = ao7Var.l;
        if (z) {
        }
    }

    public final void k1() {
        int P0 = P0();
        byte b = 1;
        if (P0 != 2) {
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
            o6e o6eVar = new o6e();
            o6eVar.category_ids.addAll(hashSet);
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(o6eVar, new c87(this, o6eVar, (byte) 4)), this.classGuid);
            return;
        }
        if (this.n0 == 0) {
            if (this.s0 == null) {
                this.s0 = c2();
            }
            HashSet hashSet2 = new HashSet();
            ArrayList d = vo7.d(this.currentAccount);
            int size = d.size();
            int i = 0;
            while (i < size) {
                Object obj = d.get(i);
                i++;
                hashSet2.add(Integer.valueOf(((xc7) obj).a));
            }
            HashSet hashSet3 = new HashSet(this.o0);
            hashSet3.retainAll(hashSet2);
            vo7.n(this.currentAccount, hashSet2, hashSet3);
            this.n0 = (byte) 2;
            g2(this.b[1]);
            h2(true);
            vo7.l(this.currentAccount, new fn7(this, b));
        }
    }

    public final void k2(int i) {
        FrameLayout frameLayout;
        if ((i == 0 || i == 1) && (frameLayout = this.b[i].k) != null) {
            frameLayout.setTranslationY(T0(i) - pm.M(4.0f));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ void l1(TLObject tLObject, ao7 ao7Var) {
        int i;
        int i2;
        ArrayList arrayList;
        boolean z;
        zn7 zn7Var;
        if (this.h) {
            return;
        }
        if (tLObject instanceof xid) {
            vo7.a(this.currentAccount, vo7.p((xid) tLObject));
        }
        ao7Var.F = false;
        ArrayList arrayList2 = ao7Var.a;
        if (ao7Var.t && ao7Var.y) {
            return;
        }
        boolean X0 = X0(ao7Var);
        if (X0 && (zn7Var = ao7Var.h) != null) {
            if (zn7Var.getChildCount() > 0) {
                i = ao7Var.h.i3.K0();
                View m = i >= 0 ? ao7Var.h.i3.m(i) : null;
                if (m != null) {
                    i2 = m.getTop() - ao7Var.h.getPaddingTop();
                }
            } else {
                i = 0;
                i2 = 0;
            }
            if (tLObject instanceof yid) {
                return;
            }
            yid yidVar = (yid) tLObject;
            y0(yidVar.users, yidVar.chats);
            rvb rvbVar = yidVar.read_max_position;
            if (rvbVar != null && d1(rvbVar, ao7Var.J)) {
                ao7Var.J = yidVar.read_max_position;
            }
            ArrayList<a9c> arrayList3 = yidVar.messages;
            int size = arrayList3.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    arrayList = arrayList2;
                    z = false;
                    break;
                }
                a9c a9cVar = arrayList3.get(i3);
                i3++;
                a9c a9cVar2 = a9cVar;
                if (a9cVar2 == null || a9cVar2.peer_id == null) {
                    arrayList = arrayList2;
                } else {
                    HashSet hashSet = ao7Var.b;
                    StringBuilder sb = new StringBuilder();
                    arrayList = arrayList2;
                    sb.append(n57.E0(a9cVar2));
                    sb.append(":");
                    sb.append(a9cVar2.id);
                    if (hashSet.contains(sb.toString())) {
                        z = true;
                        break;
                    }
                }
                arrayList2 = arrayList;
            }
            if (X0 && !z && yidVar.messages.size() >= 30) {
                ao7Var.H = true;
                j2(1, true);
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList<a9c> arrayList5 = yidVar.messages;
            int size2 = arrayList5.size();
            int i4 = 0;
            int i5 = 0;
            while (i5 < size2) {
                a9c a9cVar3 = arrayList5.get(i5);
                i5++;
                a9c a9cVar4 = a9cVar3;
                int size3 = arrayList.size();
                if (p0(ao7Var, a9cVar4, i4)) {
                    if (arrayList.size() > size3) {
                        i4++;
                    }
                    arrayList4.add(M1(a9cVar4));
                }
            }
            if (i4 <= 0) {
                j2(1, true);
                return;
            }
            if (X0 && ao7Var.J == null) {
                ao7Var.f.addAll(arrayList4);
            }
            f2(ao7Var);
            Q1(1);
            zn7 zn7Var2 = ao7Var.h;
            if (zn7Var2 != null) {
                zn7Var2.j3.O(false);
                if (X0 && i >= 0) {
                    ao7Var.h.i3.g1(i + i4, i2);
                }
                ao7Var.h.post(new en7(this, (byte) 3));
                return;
            }
            return;
        }
        i = -1;
        i2 = 0;
        if (tLObject instanceof yid) {
        }
    }

    public final void l2(int i) {
        ao7 ao7Var;
        String str;
        ao7 ao7Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        zn7 zn7Var = ao7Var2.h;
        int i2 = 0;
        while (zn7Var != null && i2 < zn7Var.getChildCount()) {
            View childAt = zn7Var.getChildAt(i2);
            if (childAt instanceof ea4) {
                ea4 ea4Var = (ea4) childAt;
                if (ea4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    n57 message = ea4Var.getMessage();
                    float y = childAt.getY() + zn7Var.getTranslationY();
                    bb4 bb4Var = (bb4) ao7Var2.d.get(M1(message.k));
                    long E0 = n57.E0(message.k);
                    Integer num = (Integer) ao7Var2.e.get(M1(message.k));
                    int intValue = num != null ? num.intValue() : message.j1();
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = zn7Var.getPaddingTop();
                    ao7Var = ao7Var2;
                    float height2 = zn7Var.getHeight() - Math.max(zn7Var.getPaddingBottom(), this.S);
                    if (bb4Var == null) {
                        bb4Var = K0;
                    }
                    n57 message2 = ea4Var.getMessage();
                    if (e1(i, message2)) {
                        bo7 bo7Var = (bo7) this.a0.get(I1(i, message2));
                        str = (!ea4Var.b0 || ea4Var.G0 <= ea4Var.H0 || (bo7Var != null && bo7Var.b >= 1.0f)) ? "whole" : "cut";
                    } else {
                        str = "card";
                    }
                    cb4 a = uwh.a(E0, intValue, j, y, height, paddingTop, height2, new bb4(bb4Var.a, bb4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    ao7Var2 = ao7Var;
                }
            }
            ao7Var = ao7Var2;
            i2++;
            ao7Var2 = ao7Var;
        }
        ((hb4) this.c0[i].c).d(arrayList);
    }

    public final nja m0(int i) {
        if (i < 0) {
            return null;
        }
        nja[] njaVarArr = this.y0;
        if (i >= njaVarArr.length) {
            return null;
        }
        if (njaVarArr[i] == null) {
            njaVarArr[i] = new nja(this.currentAccount, i == 0);
        }
        return njaVarArr[i];
    }

    public final void m1(TLObject tLObject) {
        if (this.h) {
            return;
        }
        this.n = false;
        boolean z = tLObject instanceof ejd;
        ao7[] ao7VarArr = this.b;
        if (!z) {
            this.r = true;
            g2(ao7VarArr[0]);
            return;
        }
        ejd ejdVar = (ejd) tLObject;
        int i = this.currentAccount;
        vo7 e = vo7.e(i);
        e.i = true;
        e.h = ejdVar;
        e.r(i);
        ArrayList arrayList = this.c;
        arrayList.clear();
        arrayList.addAll(ejdVar.categories);
        if (!this.f) {
            HashSet hashSet = this.d;
            HashSet hashSet2 = this.e;
            if (hashSet.equals(hashSet2)) {
                hashSet.clear();
                hashSet.addAll(ejdVar.selected);
                hashSet2.clear();
                hashSet2.addAll(ejdVar.selected);
            }
        }
        h2(false);
        g2(ao7VarArr[0]);
    }

    public final void m2() {
        lr1 lr1Var;
        if (this.H == null || (lr1Var = this.x) == null || this.simpleActionBar == null) {
            return;
        }
        int currentPosition = lr1Var.getCurrentPosition();
        float positionAnimated = this.x.getPositionAnimated();
        float f = currentPosition;
        float V1 = pm.V1(U1(currentPosition), U1(positionAnimated > f ? currentPosition + 1 : currentPosition - 1), Math.abs(positionAnimated - f));
        float M = pm.M(48.0f);
        float R0 = (R0() - pm.M(9.0f)) - V1;
        float U0 = U0();
        this.H.setTranslationY(pm.V1(R0, U0, this.I));
        this.x.setTranslationY((U0 - R0) * this.I);
        float V12 = pm.V1(1.0f - (V1 / M), 1.0f, this.I);
        this.H.setAlpha(V12);
        this.H.setVisibility(V12 > 0.0f ? 0 : 4);
        this.H.setBlurredBackgroundVisibility(this.I);
        this.H.setTranslationZ(this.I > 0.0f ? pm.M(1.0f) : 0.0f);
        float f2 = 1.0f - this.I;
        sn7 sn7Var = this.y;
        if (sn7Var != null) {
            sn7Var.setAlpha(f2);
        }
        yja yjaVar = this.W;
        if (yjaVar != null) {
            yjaVar.setAlpha(f2);
            this.W.setVisibility(f2 > 0.0f ? 0 : 4);
            sja sjaVar = this.simpleActionBar;
            if (sjaVar != null) {
                sjaVar.setMenuPillAlpha(f2);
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
    public final void n1(TLObject tLObject, ao7 ao7Var, int i, boolean z, String str, boolean z2) {
        boolean z3;
        int i2;
        int i3;
        int i4;
        byte b;
        boolean z4;
        zn7 zn7Var;
        tn7 tn7Var;
        zn7 zn7Var2;
        zn7 zn7Var3;
        ArrayList<nvb> arrayList;
        int i5;
        a9c a9cVar;
        if (this.h) {
            return;
        }
        if (tLObject instanceof xid) {
            vo7.a(this.currentAccount, vo7.p((xid) tLObject));
        }
        boolean z5 = false;
        ao7Var.t = false;
        if (ao7Var.x) {
            ao7Var.x = false;
            y1(i, true);
            return;
        }
        if (ao7Var.B) {
            ao7Var.A |= z;
            y1(i, false);
            return;
        }
        if (i == 2 && !str.equals(this.U)) {
            if (TextUtils.isEmpty(this.U) || this.V != null) {
                g2(ao7Var);
                return;
            } else {
                y1(i, true);
                return;
            }
        }
        boolean z6 = z2 || !ao7Var.u;
        ao7Var.u = true;
        ao7Var.y = false;
        if (z2 && ((tLObject instanceof ajd) || (tLObject instanceof yid))) {
            D0(i);
        }
        int i6 = -1;
        if (tLObject instanceof ajd) {
            ajd ajdVar = (ajd) tLObject;
            Long valueOf = (ajdVar.flags & 1) != 0 ? Long.valueOf(ajdVar.recommendation_id) : null;
            y0(ajdVar.users, ajdVar.chats);
            i2 = ajdVar.items.size();
            ArrayList<nvb> arrayList2 = ajdVar.items;
            int size = arrayList2.size();
            int i7 = 0;
            i3 = 0;
            int i8 = 0;
            while (i8 < size) {
                nvb nvbVar = arrayList2.get(i8);
                i8++;
                nvb nvbVar2 = nvbVar;
                if (nvbVar2 instanceof pvb) {
                    pvb pvbVar = (pvb) nvbVar2;
                    i7++;
                    w0(ao7Var, Collections.singletonList(pvbVar.message), new bb4(valueOf, i7, "preview"));
                    if (p0(ao7Var, pvbVar.message, i6)) {
                        i3++;
                    }
                } else if (nvbVar2 instanceof qvb) {
                    ArrayList<a9c> arrayList3 = ((qvb) nvbVar2).messages;
                    if (arrayList3 != null) {
                        i7++;
                        w0(ao7Var, arrayList3, new bb4(valueOf, i7, "preview"));
                    }
                    if (arrayList3 == null || arrayList3.isEmpty()) {
                        i5 = -1;
                        a9cVar = null;
                    } else {
                        int size2 = arrayList3.size();
                        int i9 = 0;
                        while (true) {
                            if (i9 >= size2) {
                                a9cVar = arrayList3.get(0);
                                break;
                            }
                            a9c a9cVar2 = arrayList3.get(i9);
                            i9++;
                            a9cVar = a9cVar2;
                            if (a9cVar != null && !TextUtils.isEmpty(a9cVar.message)) {
                                break;
                            }
                        }
                        i5 = -1;
                    }
                    if (p0(ao7Var, a9cVar, i5)) {
                        i3++;
                    }
                    if (arrayList3 != null) {
                        int size3 = arrayList3.size();
                        int i10 = 0;
                        while (i10 < size3) {
                            a9c a9cVar3 = arrayList3.get(i10);
                            i10++;
                            a9c a9cVar4 = a9cVar3;
                            ArrayList<nvb> arrayList4 = arrayList2;
                            if (a9cVar4 != a9cVar) {
                                p0(ao7Var, a9cVar4, -1);
                            }
                            arrayList2 = arrayList4;
                        }
                    }
                } else {
                    arrayList = arrayList2;
                    if ((nvbVar2 instanceof ovb) && i == 0 && !this.s && !W0(ao7Var)) {
                        ao7Var.a.add(nvbVar2);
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
        } else if (tLObject instanceof yid) {
            yid yidVar = (yid) tLObject;
            y0(yidVar.users, yidVar.chats);
            rvb rvbVar = yidVar.read_max_position;
            if (rvbVar != null && d1(rvbVar, ao7Var.J)) {
                ao7Var.J = yidVar.read_max_position;
            }
            i2 = yidVar.messages.size();
            ArrayList<a9c> arrayList5 = yidVar.messages;
            int size4 = arrayList5.size();
            int i11 = 0;
            i3 = 0;
            while (i11 < size4) {
                a9c a9cVar5 = arrayList5.get(i11);
                i11++;
                if (p0(ao7Var, a9cVar5, -1)) {
                    i3++;
                }
            }
            rvb rvbVar2 = yidVar.min_position;
            if (rvbVar2 != null) {
                ao7Var.I = rvbVar2;
            } else if (!yidVar.messages.isEmpty()) {
                a9c a9cVar6 = (a9c) b50.g(1, yidVar.messages);
                rvb rvbVar3 = new rvb();
                ao7Var.I = rvbVar3;
                rvbVar3.date = a9cVar6.date;
                rvbVar3.peer = a9cVar6.peer_id;
                rvbVar3.id = a9cVar6.id;
            }
            z3 = false;
        } else {
            if (!(tLObject instanceof zid)) {
                ao7Var.w = true;
                ao7Var.A = z;
                if (ao7Var.C) {
                    ao7Var.H = true;
                }
            }
            z3 = false;
            i2 = 0;
            i3 = 0;
        }
        ao7Var.C = z3;
        if (!ao7Var.w) {
            if (i != 2) {
                if (i == 0) {
                }
                ao7Var.v = r1;
                if (i != 0 || i == 1) {
                    Q1(i);
                }
            }
            boolean z7 = true;
            ao7Var.v = z7;
            if (i != 0) {
            }
            Q1(i);
        }
        boolean z8 = z6 & ((ao7Var.w || ao7Var.h == null) ? false : true);
        if (z8) {
            i4 = 0;
            ao7Var.h.j3.O(false);
        } else {
            i4 = 0;
            g2(ao7Var);
        }
        if (z2 && !ao7Var.w && (zn7Var3 = ao7Var.h) != null) {
            zn7Var3.B0(i4);
        }
        if (i == 0 && !ao7Var.w && (z2 || z8)) {
            this.i0 = System.currentTimeMillis();
            rd7.w1(this.currentAccount).d4.edit().putLong("news_for_you_viewed", this.i0).remove("news_for_you_post").apply();
        }
        if (z8 && (zn7Var2 = ao7Var.h) != null) {
            zn7Var2.getViewTreeObserver().addOnPreDrawListener(new jb(zn7Var2, (byte) 6));
            zn7Var2.invalidate();
        }
        if (!z2 || (tn7Var = ao7Var.j) == null) {
            b = 0;
        } else {
            b = 0;
            tn7Var.setRefreshing(false);
        }
        if (i == 1 && (zn7Var = ao7Var.h) != null) {
            zn7Var.post(new on7(this, ao7Var, b));
        }
        if (i == 0) {
            if (z2 && !this.f && !W0(ao7Var)) {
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
        zn7 zn7Var4 = ao7Var.h;
        if (zn7Var4 != null) {
            zn7Var4.post(new dn7(this, i, (byte) 3));
        }
    }

    public final void o1(ao7 ao7Var, int i, cg7 cg7Var) {
        if (this.h) {
            return;
        }
        ao7Var.D = false;
        ao7Var.E = true;
        if (cg7Var != null) {
            ArrayList arrayList = cg7Var.c;
            ArrayList arrayList2 = cg7Var.b;
            ArrayList arrayList3 = cg7Var.a;
            if (!arrayList2.isEmpty()) {
                getMessagesController().o4(arrayList2, true);
            }
            if (!arrayList.isEmpty()) {
                getMessagesController().h4(arrayList, true);
            }
            if (i == 0 && this.i0 == 0) {
                this.i0 = cg7Var.f;
            }
            boolean z = i == 0 && !arrayList3.isEmpty() && Math.max(0L, System.currentTimeMillis() - this.i0) >= 3600000;
            if (z && !ao7Var.u) {
                ao7Var.A = true;
            }
            if (ao7Var.a.isEmpty() && !arrayList3.isEmpty() && !z) {
                int size = arrayList3.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList3.get(i2);
                    i2++;
                    p0(ao7Var, (a9c) obj, -1);
                }
                ao7Var.I = cg7Var.d;
                ao7Var.J = cg7Var.e;
                ao7Var.u = true;
                zn7 zn7Var = ao7Var.h;
                if (zn7Var != null) {
                    zn7Var.j3.O(false);
                    if (i == 0) {
                        zn7 zn7Var2 = this.b[0].h;
                        String string = rd7.w1(this.currentAccount).d4.getString("news_for_you_post", null);
                        if (zn7Var2 != null) {
                            jgf jgfVar = zn7Var2.j3;
                            if (string != null) {
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= jgfVar.H.size()) {
                                        break;
                                    }
                                    zef G = jgfVar.G(i3);
                                    if (G != null) {
                                        Object obj2 = G.H;
                                        if ((obj2 instanceof n57) && string.equals(M1(((n57) obj2).k))) {
                                            zn7Var2.i3.g1(i3, rd7.w1(this.currentAccount).d4.getInt("news_for_you_offset", 0));
                                            break;
                                        }
                                    }
                                    i3++;
                                }
                            }
                        }
                    }
                    ao7Var.h.post(new dn7(this, i, (byte) 4));
                }
                A1(i);
                return;
            }
        }
        if (!ao7Var.u) {
            y1(i, false);
        } else if (ao7Var.G) {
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
        hm5 hm5Var = this.parentLayout;
        if (hm5Var == null || !((ActionBarLayout) hm5Var).w()) {
            a1();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        int i = 0;
        if (!super.onFragmentCreate()) {
            return false;
        }
        getNotificationCenter().b(this, jq7.Q);
        byte b = 1;
        getNotificationCenter().b(this, 1);
        getNotificationCenter().b(this, jq7.R);
        getNotificationCenter().b(this, jq7.S);
        getNotificationCenter().b(this, jq7.W3);
        this.t0 = getMessagesController().J3();
        getNotificationCenter().b(this, jq7.r);
        w1();
        this.k0 = vo7.e(this.currentAccount).c ? 1 : 0;
        int i2 = this.currentAccount;
        ConnectionsManager.getInstance(i2).sendRequest(new jwd((byte) 23), new gx0(i2, (byte) 3));
        this.i0 = rd7.w1(this.currentAccount).d4.getLong("news_for_you_viewed", 0L);
        while (true) {
            hm6[] hm6VarArr = this.c0;
            if (i >= hm6VarArr.length) {
                break;
            }
            hm6VarArr[i] = new hm6(this.currentAccount, i == 2 ? "search" : i == 1 ? "added" : "feed");
            i++;
        }
        pm.i3(this.d0, 100L);
        String i3 = ab4.i(this.currentAccount);
        if (i3 != null) {
            ab4.e.postRunnable(new cu2(i3, b));
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        HashMap hashMap = this.G0;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            getFileLoader().f(((do7) it.next()).b);
        }
        hashMap.clear();
        a1();
        this.h = true;
        pm.r(this.d0);
        jb4 jb4Var = this.e0;
        jb4Var.e &= jb4Var.d;
        jb4Var.b();
        for (hm6 hm6Var : this.c0) {
            ((hb4) hm6Var.c).b(false);
            hm6Var.u();
        }
        eoa eoaVar = this.Y.c;
        if (eoaVar != null) {
            eoaVar.d();
        }
        Iterator it2 = this.Z.values().iterator();
        while (it2.hasNext()) {
            eoa eoaVar2 = ((bo7) it2.next()).c;
            if (eoaVar2 != null) {
                eoaVar2.d();
            }
        }
        Iterator it3 = this.a0.values().iterator();
        while (it3.hasNext()) {
            eoa eoaVar3 = ((bo7) it3.next()).c;
            if (eoaVar3 != null) {
                eoaVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.j1.d.remove(this);
        }
        en7 en7Var = this.V;
        if (en7Var != null) {
            pm.r(en7Var);
        }
        getNotificationCenter().n(this, jq7.Q);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, jq7.R);
        getNotificationCenter().n(this, jq7.S);
        getNotificationCenter().n(this, jq7.W3);
        getNotificationCenter().n(this, jq7.r);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (ao7 ao7Var : this.b) {
            on7 on7Var = ao7Var.K;
            if (on7Var != null) {
                pm.r(on7Var);
                ao7Var.K.run();
            }
            ao7Var.h = null;
            ao7Var.i = null;
            ao7Var.j = null;
            ao7Var.k = null;
            ao7Var.l = null;
            ao7Var.m = null;
            ao7Var.n = null;
            ao7Var.o = null;
            ao7Var.p = null;
            ao7Var.q = null;
            ao7Var.r = null;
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
        lr1 lr1Var;
        super.onResume();
        hm5 hm5Var = this.parentLayout;
        if (hm5Var == null || !((ActionBarLayout) hm5Var).w()) {
            a1();
        }
        C0();
        if (!this.g0 || (lr1Var = this.x) == null) {
            return;
        }
        A1(lr1Var.getCurrentPosition());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            k25 k25Var = this.a;
            if (k25Var != null) {
                k25Var.a(getThemedColor(eve.X5));
            }
            rj3 rj3Var = this.H;
            if (rj3Var != null) {
                rj3Var.updateColors();
            }
            getThemedColor(eve.h6);
            for (int i = 0; i < 2; i++) {
                ao7 ao7Var = this.b[i];
                int i2 = eve.Bi;
                int themedColor = getThemedColor(i2);
                TextView textView = ao7Var.o;
                if (textView != null) {
                    textView.setTextColor(themedColor);
                }
                ImageView imageView = ao7Var.n;
                if (imageView != null) {
                    imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                }
                LinearLayout linearLayout = ao7Var.m;
                if (linearLayout != null) {
                    int M = pm.M(19.0f);
                    int themedColor2 = getThemedColor(eve.xi);
                    int q1 = eve.q1(0.18f, getThemedColor(i2));
                    linearLayout.setBackground(eve.h0(M, M, M, M, themedColor2, q1, q1));
                }
            }
        } catch (Exception e) {
            xc4.g(e, true);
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

    public final boolean p0(ao7 ao7Var, a9c a9cVar, int i) {
        int i2 = 0;
        if (a9cVar != null && !(a9cVar instanceof mgc) && a9cVar.peer_id != null) {
            String str = n57.E0(a9cVar) + ":" + a9cVar.id;
            HashSet hashSet = ao7Var.b;
            ArrayList arrayList = ao7Var.a;
            if (hashSet.add(str)) {
                n57 n57Var = new n57(this.currentAccount, a9cVar, false, false);
                if (ao7Var == this.b[2]) {
                    n57Var.a6(this.U, true);
                }
                HashMap hashMap = ao7Var.e;
                String M1 = M1(a9cVar);
                int i3 = a9cVar.id;
                Integer num = (Integer) hashMap.get(M1);
                if (num == null || i3 < num.intValue()) {
                    hashMap.put(M1, Integer.valueOf(i3));
                }
                if (a9cVar.grouped_id != 0) {
                    long E0 = n57.E0(n57Var.k);
                    long j = n57Var.k.grouped_id;
                    while (true) {
                        IdentityHashMap identityHashMap = ao7Var.c;
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        if (obj instanceof n57) {
                            n57 n57Var2 = (n57) obj;
                            a9c a9cVar2 = n57Var2.k;
                            if (a9cVar2.grouped_id == j && n57.E0(a9cVar2) == E0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(n57Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = tm6.u(n57Var2);
                                }
                                arrayList2.add(n57Var);
                                Collections.sort(arrayList2, new pe7((byte) 5));
                                if (!TextUtils.isEmpty(n57Var2.k.message) || TextUtils.isEmpty(n57Var.k.message)) {
                                    n57Var = n57Var2;
                                } else {
                                    identityHashMap.remove(n57Var2);
                                    arrayList.set(i2, n57Var);
                                }
                                identityHashMap.put(n57Var, arrayList2);
                                return true;
                            }
                        }
                        i2++;
                    }
                }
                if (i < 0) {
                    arrayList.add(n57Var);
                    return true;
                }
                arrayList.add(i, n57Var);
                return true;
            }
        }
        return false;
    }

    public final /* synthetic */ fa4 p1(Context context, boolean z) {
        return new fa4(this.resourceProvider, context, !z);
    }

    @Override // iag
    public final void q(mbg mbgVar) {
        int i = mbgVar.a.f(8).d;
        if (this.S == i) {
            return;
        }
        this.S = i;
        h2(false);
    }

    public final void q1(TLObject tLObject, o6e o6eVar) {
        if (this.h) {
            return;
        }
        this.f = false;
        if (dja.b(xfb.b, tLObject)) {
            HashSet hashSet = this.e;
            hashSet.clear();
            hashSet.addAll(o6eVar.category_ids);
            int i = this.currentAccount;
            ArrayList<Integer> arrayList = o6eVar.category_ids;
            ejd f = vo7.f(i);
            if (f != null) {
                f.selected = new ArrayList<>(arrayList);
                vo7.e(i).r(i);
            }
            this.s = true;
            ao7[] ao7VarArr = this.b;
            for (int size = ao7VarArr[0].a.size() - 1; size >= 0; size--) {
                if (ao7VarArr[0].a.get(size) instanceof ovb) {
                    ao7VarArr[0].a.remove(size);
                }
            }
            g2(ao7VarArr[0]);
            w31 Q = d41.b0(this).Q(R.raw.contact_check, 36, md6.M0(2131747833, null));
            c31 c31Var = Q.e;
            Q.l = true;
            c31Var.pillStyle = true;
            c31Var.f();
            if (c31Var instanceof e31) {
                int themedColor = getThemedColor(eve.qj);
                ((e31) c31Var).a.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, Color.red(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.green(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.blue(themedColor), 0.33333334f, 0.33333334f, 0.33333334f, 0.0f, 0.0f}));
            }
            Q.j();
        } else {
            dja.u(null, 2131747834, d41.b0(this), null);
        }
        h2(true);
    }

    public final void r1() {
        pf5.V0(getParentActivity(), this, this.resourceProvider, null);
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
        if (!rd7.w1(i).d4.getBoolean("news_src_archive_answered", false)) {
            rd7.w1(i).d4.edit().putBoolean("news_src_archive_answered", true).apply();
        }
        vo7 e = vo7.e(i);
        e.a = z;
        e.q(i);
        if (b2() != 2) {
            this.n0 = (byte) 1;
        }
        this.r0 = false;
        g2(this.b[1]);
        vo7.l(this.currentAccount, new fn7(this, b));
    }

    public final void s1(uv5 uv5Var, fo7 fo7Var) {
        uv5Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            zvc zvcVar = fo7Var.b;
            d41 b0 = d41.b0(this);
            ave aveVar = this.resourceProvider;
            en7 en7Var = new en7(this, (byte) 6);
            nn7 nn7Var = new nn7(this, fo7Var, (byte) 3);
            int i2 = ic9.u1;
            if (parentActivity == null) {
                return;
            }
            fee feeVar = new fee();
            byte[] bArr = zvcVar.random_id;
            feeVar.random_id = bArr;
            feeVar.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(feeVar, new n45(parentActivity, aveVar, 0L, bArr, nn7Var, b0, en7Var, i));
        }
    }

    public final void t0(boolean z) {
        if (this.w0) {
            return;
        }
        if (z) {
            vo7.o(this.currentAccount, this.x0);
        }
        int i = this.currentAccount;
        byte b = 0;
        if (!rd7.w1(i).d4.getBoolean("news_tr_answered", false)) {
            rd7.w1(i).d4.edit().putBoolean("news_tr_answered", true).apply();
        }
        vo7 e = vo7.e(i);
        e.d = z;
        e.q(i);
        this.w0 = true;
        g2(this.b[0]);
        h2(true);
        if (z) {
            vo7.k(this.currentAccount, new fn7(this, b));
        } else {
            pm.i3(new en7(this, (byte) 4), 420L);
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
        HashSet g = vo7.g(this.currentAccount);
        if (g == null) {
            g = vo7.c(this.currentAccount);
        }
        hashSet.addAll(g);
        hashSet.remove(jp7.l(this.currentAccount));
        g2(this.b[0]);
        h2(true);
    }

    public final void u0(int i) {
        View m;
        float Z0;
        wn7 wn7Var = this.b0[i];
        zn7 zn7Var = this.b[i].h;
        if (wn7Var == null || zn7Var == null || (m = zn7Var.i3.m(wn7Var.e)) == null) {
            return;
        }
        boolean z = wn7Var.h;
        bo7 bo7Var = this.Y;
        if (z) {
            float Z02 = Z0(m, -1.0f);
            float f = wn7Var.i - (wn7Var.j * Z02);
            float f2 = wn7Var.k;
            float max = f2 >= 1.0f ? 0.0f : Math.max(0.0f, Math.min(1.0f, (bo7Var.a - f2) / (1.0f - f2)));
            float f3 = wn7Var.n;
            float f4 = 1.0f - max;
            Z0 = f3 - (Math.max(0.0f, f3 - wn7Var.l) * f4);
            float f5 = wn7Var.o;
            float max2 = (Math.max(0.0f, wn7Var.m - f5) * f4) + f5;
            if (f + Z02 > max2) {
                f = max2 - Z02;
            }
            if (f >= Z0) {
                Z0 = f;
            }
        } else {
            if (!wn7Var.d) {
                wn7Var.b = Math.round(r2) - ((wn7Var.f + wn7Var.g) - (Z0(m, bo7Var.b) / 2.0f));
                wn7Var.d = true;
            }
            Z0 = ((wn7Var.f + wn7Var.g) - (Z0(m, -1.0f) / 2.0f)) + wn7Var.b;
        }
        wn7Var.a = Z0;
        wn7Var.c = true;
        zn7Var.i3.g1(wn7Var.e, Math.round(Z0) - zn7Var.getPaddingTop());
    }

    public final void u1(String str) {
        if (str.equals(jp7.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.x0;
        if (equals) {
            m5i.b(this, ta4.S, jp7.l(this.currentAccount), new HashSet(hashSet), null, new fn7(this, (byte) 6));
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
        for (ao7 ao7Var : this.b) {
            if (ao7Var.h != null) {
                for (int i = 0; i < ao7Var.h.getChildCount(); i++) {
                    View childAt = ao7Var.h.getChildAt(i);
                    if (childAt instanceof ea4) {
                        ((ea4) childAt).D(true);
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
        if (this.h || rd7.w1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false)) {
            return;
        }
        rd7 messagesController = getMessagesController();
        if (messagesController.Y1.get(1) || messagesController.Y0(1).size() >= 1000) {
            return;
        }
        boolean z = messagesController.Z1.get(1);
        boolean z2 = !z;
        if (z && messagesController.a2.get(1)) {
            return;
        }
        messagesController.g3(1, -1, 100, z2, null);
    }

    @Override // cl6
    public final void x() {
        int currentPosition;
        if (this.R) {
            currentPosition = 2;
        } else {
            lr1 lr1Var = this.x;
            currentPosition = lr1Var != null ? lr1Var.getCurrentPosition() : -1;
        }
        if (currentPosition >= 0) {
            ao7[] ao7VarArr = this.b;
            if (ao7VarArr[currentPosition].h != null) {
                if (currentPosition == 1 && ao7VarArr[1].H) {
                    E1(1);
                } else {
                    S1(currentPosition);
                }
            }
        }
    }

    public final void x0(db4 db4Var, boolean z, String str) {
        this.e0.a(db4Var, z, PhotoViewer.D0() && PhotoViewer.s0().W0());
        ab4.c(this.currentAccount, db4Var, str);
    }

    public final void x1() {
        if (this.n || this.h) {
            return;
        }
        this.n = true;
        this.r = false;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new i6e(), new hn7(this, (byte) 0)), this.classGuid);
    }

    public final void y0(ArrayList arrayList, ArrayList arrayList2) {
        getMessagesController().o4(arrayList, false);
        getMessagesController().h4(arrayList2, false);
        getMessagesStorage().s1(arrayList, arrayList2, true, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y1(int i, boolean z) {
        g6e g6eVar;
        tn7 tn7Var;
        ao7 ao7Var = this.b[i];
        if (this.h) {
            return;
        }
        if (ao7Var.t) {
            ao7Var.x |= z;
            return;
        }
        if (z || !ao7Var.v) {
            if (i == 2) {
                if (TextUtils.isEmpty(this.U)) {
                    return;
                }
                if (!z && (this.V != null || !ao7Var.u)) {
                    return;
                }
            }
            String str = this.U;
            ao7Var.y = z;
            ao7Var.z = z;
            if (z) {
                ao7Var.f.clear();
                ao7Var.H = false;
                if (i == 0 || i == 1) {
                    j2(i, true);
                }
            }
            if (z && (tn7Var = ao7Var.j) != null) {
                tn7Var.setRefreshing(true);
            }
            ao7Var.t = true;
            ao7Var.B = false;
            ao7Var.w = false;
            g2(ao7Var);
            if (z) {
                P1(i);
            }
            boolean z2 = i == 0 && ao7Var.A;
            if (i == 0 || i == 2) {
                g6e g6eVar2 = new g6e();
                g6eVar2.limit = 30;
                if (i == 2) {
                    g6eVar2.query = str;
                }
                g6eVar2.refresh = z2;
                ao7Var.A = false;
                g6eVar = g6eVar2;
            } else {
                f6e f6eVar = new f6e();
                f6eVar.limit = 30;
                f6eVar.offset_position = z ? null : ao7Var.I;
                g6eVar = f6eVar;
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(g6eVar, new if1(this, ao7Var, i, z2, str, z)), this.classGuid);
        }
    }

    public final void z0(int i) {
        this.H0[i] = -1;
        ao7 ao7Var = this.b[i];
        Iterator it = this.G0.entrySet().iterator();
        while (it.hasNext()) {
            do7 do7Var = (do7) ((Map.Entry) it.next()).getValue();
            if (do7Var.c == i) {
                ArrayList arrayList = ao7Var.a;
                n57 n57Var = do7Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        i2 = -1;
                        break;
                    } else if (arrayList.get(i2) == n57Var) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(do7Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void z1(ao7 ao7Var) {
        zn7 zn7Var;
        int i;
        int i2;
        if (this.h || (zn7Var = ao7Var.h) == null) {
            return;
        }
        int K02 = zn7Var.i3.K0();
        int M0 = ao7Var.h.i3.M0();
        if (K02 >= 0) {
            a9c a9cVar = null;
            while (K02 <= M0) {
                zef G = ao7Var.h.j3.G(K02);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof n57) {
                        a9c a9cVar2 = ((n57) obj).k;
                        if (a9cVar == null || (i = a9cVar2.date) > (i2 = a9cVar.date) || (i == i2 && a9cVar2.id > a9cVar.id)) {
                            a9cVar = a9cVar2;
                        }
                    }
                }
                K02++;
            }
            if (a9cVar != null) {
                rvb rvbVar = new rvb();
                rvbVar.date = a9cVar.date;
                rvbVar.peer = a9cVar.peer_id;
                rvbVar.id = a9cVar.id;
                if (d1(rvbVar, ao7Var.J)) {
                    ao7Var.J = rvbVar;
                    hg7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.b(new ka7(messagesStorage, ao7Var.I, ao7Var.J, (byte) 10));
                    byte b = 1;
                    j2(1, true);
                    on7 on7Var = ao7Var.K;
                    if (on7Var != null) {
                        pm.r(on7Var);
                    }
                    on7 on7Var2 = new on7(this, ao7Var, b);
                    ao7Var.K = on7Var2;
                    pm.i3(on7Var2, 500L);
                }
            }
        }
    }

    @Override // iag
    public final void y() {
    }
}
