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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class rq7 extends e implements gn6, ss7, nag {
    public static final tc4 K0 = new tc4(null, 0, null);
    public a79 A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public int E0;
    public wj5 F0;
    public final HashMap G0;
    public xk3 H;
    public final int[] H0;
    public float I;
    public wb I0;
    public ValueAnimator J;
    public en0 J0;
    public int K;
    public yi8 L;
    public k61 M;
    public Boolean N;
    public hq7 O;
    public woa P;
    public boolean Q;
    public boolean R;
    public int S;
    public int T;
    public String U;
    public rp7 V;
    public voa W;
    public boolean X;
    public final oq7 Y;
    public final HashMap Z;
    public g45 a;
    public final HashMap a0;
    public final nq7[] b;
    public final jq7[] b0;
    public final ArrayList c;
    public final mo6[] c0;
    public final HashSet d;
    public final rp7 d0;
    public final HashSet e;
    public final cd4 e0;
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
    public final xr7 u0;
    public boolean v0;
    public int w;
    public boolean w0;
    public tr1 x;
    public final HashSet x0;
    public fq7 y;
    public final joa[] y0;
    public a79 z0;

    public rq7() {
        super(null);
        byte b = 1;
        this.b = new nq7[]{new nq7(), new nq7(), new nq7()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.w = oia.S0;
        this.U = "";
        boolean z = gg7.g1().getBoolean("news_expanded", false);
        this.X = z;
        float f = z ? 1.0f : 0.0f;
        this.Y = new oq7(this, f, f);
        this.Z = new HashMap();
        this.a0 = new HashMap();
        this.b0 = new jq7[3];
        this.c0 = new mo6[3];
        this.d0 = new rp7(this, (byte) 12);
        this.e0 = new cd4(new lq3((byte) 27), new wb3(sc4.i(this.currentAccount), b));
        this.h0 = -1;
        this.o0 = new HashSet();
        this.p0 = new HashSet();
        this.q0 = 1;
        this.u0 = new xr7(this.currentAccount, new sp7(this, (byte) 5));
        this.x0 = new HashSet();
        this.y0 = new joa[2];
        this.B0 = -1;
        this.E0 = -1;
        this.G0 = new HashMap();
        this.H0 = new int[]{-1, -1, -1};
    }

    public static String I1(int i, z77 z77Var) {
        return i + "_" + z77.E0(z77Var.k) + "_" + z77Var.j1();
    }

    public static String M1(fac facVar) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(z77.E0(facVar));
        sb.append(":");
        if (facVar.grouped_id != 0) {
            valueOf = "g" + facVar.grouped_id;
        } else {
            valueOf = Integer.valueOf(facVar.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static String N1(nq7 nq7Var, int i) {
        ArrayList arrayList = nq7Var.a;
        HashSet hashSet = nq7Var.b;
        z77 z77Var = (z77) arrayList.remove(i);
        ArrayList arrayList2 = (ArrayList) nq7Var.c.remove(z77Var);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                z77 z77Var2 = (z77) obj;
                if (z77Var2 != null && z77Var2.k != null) {
                    hashSet.remove(z77.E0(z77Var2.k) + ":" + z77Var2.k.id);
                }
            }
        } else {
            hashSet.remove(z77.E0(z77Var.k) + ":" + z77Var.k.id);
        }
        String M1 = M1(z77Var.k);
        nq7Var.d.remove(M1);
        nq7Var.e.remove(M1);
        return M1;
    }

    public static boolean W0(nq7 nq7Var) {
        ArrayList arrayList = nq7Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof wxb) {
                return true;
            }
        }
        return false;
    }

    public static boolean X0(nq7 nq7Var) {
        ArrayList arrayList = nq7Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof z77) {
                return true;
            }
        }
        return false;
    }

    public static float Z0(View view, float f) {
        int height;
        if (view instanceof xb4) {
            xb4 xb4Var = (xb4) view;
            if (f < 0.0f) {
                f = xb4Var.getProgress();
            }
            height = pm.Y1(Math.max(0.0f, Math.min(1.0f, f)), xb4Var.k0, xb4Var.l0);
        } else {
            if (view instanceof gb4) {
                gb4 gb4Var = (gb4) view;
                if (f < 0.0f) {
                    f = gb4Var.getProgress();
                }
                return (1.0f - gb4Var.j0) * pm.Y1(Math.max(0.0f, Math.min(1.0f, f)), gb4Var.V.p, gb4Var.W.p);
            }
            height = view.getHeight();
        }
        return height;
    }

    public static boolean d1(zxb zxbVar, zxb zxbVar2) {
        int i;
        int i2;
        if (zxbVar2 == null || (i = zxbVar.date) > (i2 = zxbVar2.date)) {
            return true;
        }
        return i == i2 && zxbVar.id > zxbVar2.id;
    }

    public static void f2(nq7 nq7Var) {
        ArrayList arrayList = nq7Var.a;
        int i = 0;
        int i2 = 0;
        while (i < arrayList.size()) {
            if ((arrayList.get(i) instanceof z77) && (i2 = i2 + 1) > 300) {
                N1(nq7Var, i);
                i--;
            }
            i++;
        }
    }

    public static void o0(kc4 kc4Var, int i, HashSet hashSet) {
        ArrayList arrayList = kc4Var.i;
        String l = xr7.l(i);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(l);
        String l2 = xr7.l(i);
        ArrayList arrayList3 = new ArrayList();
        ArrayList q = ecf.q(l2);
        int size = q.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = q.get(i3);
            i3++;
            String i4 = xr7.i(((xbf) obj).a);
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
            String I0 = paf.I0(str3);
            if (I0 == null) {
                I0 = str3;
            }
            arrayList.add(new ic4(I0, str3, null));
            if (str3.equals(l) || hashSet.contains(str3)) {
                kc4Var.j.add(str3);
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131747797, null).concat(" ￼"));
        fn2 fn2Var = new fn2(R.drawable.news_chevron_down, 2);
        fn2Var.c(pm.M(12.0f));
        spannableStringBuilder.setSpan(fn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        arrayList.add(new ic4(spannableStringBuilder, "more", null));
    }

    public static void q0(ViewGroup viewGroup, boolean z) {
        viewGroup.animate().cancel();
        if (z) {
            viewGroup.setVisibility(0);
        }
        viewGroup.animate().alpha(z ? 1.0f : 0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(t43.h).withEndAction(z ? null : new pt6(viewGroup, (byte) 23)).start();
    }

    public static void v0(nq7 nq7Var, List list, tc4 tc4Var) {
        HashMap hashMap = nq7Var.d;
        if (tc4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                fac facVar = (fac) it.next();
                if (facVar != null && facVar.peer_id != null && !hashMap.containsKey(M1(facVar))) {
                    hashMap.put(M1(facVar), tc4Var);
                }
            }
        }
    }

    public final void A0(int i, z77 z77Var) {
        String j;
        String str;
        fac facVar;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        xr7 xr7Var = this.u0;
        if (i != 0 || z77Var == null || xr7Var.k(z77Var.k) != 2 || (j = xr7Var.j(z77Var.k)) == null || "?".equals(j)) {
            return;
        }
        ecf ecfVar = getMessagesController().o4;
        String l = xr7.l(this.currentAccount);
        ecfVar.getClass();
        StringBuilder sb = new StringBuilder("opened ");
        if (z77Var == null) {
            str = null;
        } else {
            str = z77.E0(z77Var.k) + "_" + z77Var.j1();
        }
        dd8.r(sb, str, " ", j, ">");
        sb.append(l);
        sb.append(" text=");
        sb.append((z77Var == null || z77Var.k.translatedText == null) ? false : true);
        sb.append(" tlang=");
        sb.append(z77Var != null ? z77Var.k.translatedToLanguage : null);
        sb.append(" edit=");
        sb.append(z77Var == null ? 0 : z77Var.k.edit_date);
        Log.d("NEWSTR", sb.toString());
        if (z77Var == null || z77Var.k == null || TextUtils.isEmpty(j) || TextUtils.isEmpty(l) || j.equals(l) || (tL_textWithEntities = (facVar = z77Var.k).translatedText) == null || TextUtils.isEmpty(tL_textWithEntities.text) || !l.equals(facVar.translatedToLanguage)) {
            return;
        }
        long E0 = z77.E0(z77Var.k);
        ybf ybfVar = new ybf();
        ybfVar.a = facVar.edit_date;
        ybfVar.b = j;
        ybfVar.c = l;
        ybfVar.d = facVar.translatedText;
        synchronized (ecfVar.w) {
            ecfVar.w.put(E0 + "_" + facVar.id, ybfVar);
        }
        Log.d("NEWSTR", "premium=" + ecfVar.getUserConfig().p() + " chatTr=" + ecfVar.v() + " avail=" + ecfVar.z(E0) + " hasSetting=" + ecfVar.a.indexOfKey(E0) + " hidden=" + ecfVar.D(E0) + " restricted=" + ecfVar.A(j) + " chatTo=" + ecfVar.o(E0));
        gg7 messagesController = ecfVar.getMessagesController();
        if ((messagesController.getUserConfig().p() || messagesController.r4.w0.f) && ecfVar.v() && !ecfVar.D(E0) && !ecfVar.A(j)) {
            boolean F = ecfVar.F(E0);
            ecfVar.x.add(Long.valueOf(E0));
            if (ecfVar.a.indexOfKey(E0) >= 0) {
                if (F || !ecfVar.F(E0)) {
                    return;
                }
                ws7.f(ecfVar.currentAccount).k(ws7.R1, Long.valueOf(E0), Boolean.TRUE);
                return;
            }
            synchronized (ecfVar) {
                ecfVar.b.add(Long.valueOf(E0));
                ecfVar.e.put(Long.valueOf(E0), j);
                if (!l.equals(ecfVar.o(E0))) {
                    ecfVar.d.put(Long.valueOf(E0), l);
                }
                ecfVar.a.put(E0, Boolean.TRUE);
            }
            ecfVar.P();
            ArrayList arrayList = (ArrayList) ecfVar.n.X.f(E0);
            if (arrayList != null) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    z77 z77Var2 = (z77) obj;
                    if (z77Var2 != null && ecfVar.b(z77Var2.k) && z77Var2.w6(false)) {
                        ws7.f(ecfVar.currentAccount).k(2, 0);
                    }
                }
            }
            ws7.f(ecfVar.currentAccount).k(ws7.R1, Long.valueOf(E0), Boolean.TRUE);
        }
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
            nq7[] nq7VarArr = this.b;
            nq7 nq7Var = nq7VarArr[1];
            if (!nq7Var.E) {
                nq7Var.G = true;
                return;
            }
            nq7Var.G = false;
            if (!X0(nq7Var) || nq7Var.t || nq7Var.F) {
                return;
            }
            nq7 nq7Var2 = nq7VarArr[1];
            nq7Var2.F = true;
            a6e a6eVar = new a6e();
            a6eVar.limit = 30;
            a6eVar.offset_position = null;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(a6eVar, new pa7(this, nq7Var2, (byte) 3)), this.classGuid);
        }
    }

    public final void B0() {
        int i = this.w;
        int i2 = oia.S0;
        if (i != i2) {
            this.w = i2;
            for (nq7 nq7Var : this.b) {
                mq7 mq7Var = nq7Var.h;
                if (mq7Var != null) {
                    mq7Var.getRecycledViewPool().a();
                    for (int i3 = 0; i3 < nq7Var.h.getChildCount(); i3++) {
                        View childAt = nq7Var.h.getChildAt(i3);
                        if (childAt instanceof xb4) {
                            xb4 xb4Var = (xb4) childAt;
                            if (xb4Var.J0 != oia.S0) {
                                z77 z77Var = xb4Var.U;
                                if (z77Var != null) {
                                    xb4Var.x(z77Var, xb4Var.V);
                                } else {
                                    xb4Var.a();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void B1() {
        int i = 0;
        nq7 nq7Var = this.b[0];
        while (true) {
            mq7 mq7Var = nq7Var.h;
            if (mq7Var == null || i >= mq7Var.getChildCount()) {
                return;
            }
            View childAt = nq7Var.h.getChildAt(i);
            if (childAt instanceof xb4) {
                xb4 xb4Var = (xb4) childAt;
                if (xb4Var.getMessage() != null) {
                    nq7Var.g.add(M1(xb4Var.getMessage().k));
                }
            }
            i++;
        }
    }

    public final void C0(int i) {
        nq7 nq7Var = this.b[i];
        nq7Var.a.clear();
        nq7Var.b.clear();
        nq7Var.c.clear();
        nq7Var.d.clear();
        nq7Var.e.clear();
        nq7Var.g.clear();
        nq7Var.q = null;
        nq7Var.s = Utilities.b.nextInt(3);
        nq7Var.I = null;
        nq7Var.v = false;
        nq7Var.L.clear();
        joa n0 = n0(i);
        if (n0 != null) {
            ((ArrayList) n0.i).clear();
        }
    }

    public final void C1() {
        if (this.h) {
            return;
        }
        D1();
        oq7 oq7Var = this.Y;
        if (oq7Var.b()) {
            return;
        }
        Iterator it = this.Z.values().iterator();
        boolean z = false;
        while (it.hasNext()) {
            oq7 oq7Var2 = (oq7) it.next();
            if (oq7Var2.b()) {
                z = true;
            } else if (oq7Var2.b == oq7Var.b) {
                it.remove();
            }
        }
        Iterator it2 = this.a0.values().iterator();
        while (it2.hasNext()) {
            z |= ((oq7) it2.next()).b();
        }
        if (z) {
            return;
        }
        Arrays.fill(this.b0, (Object) null);
        nq7[] nq7VarArr = this.b;
        for (nq7 nq7Var : nq7VarArr) {
            mq7 mq7Var = nq7Var.h;
            if (qp8.B(mq7Var)) {
                int i = mq7.G3;
                mq7Var.U1();
            }
        }
        for (int i2 = 0; i2 < nq7VarArr.length; i2++) {
            J1(i2);
            H1(i2);
        }
    }

    public final void D0() {
        xk3 xk3Var = this.H;
        if (xk3Var == null || !this.Q) {
            return;
        }
        xk3Var.post(new pt6(xk3Var, (byte) 25));
        this.H.r.getText().clear();
        pm.x1(this.H.r);
        this.H.r.clearFocus();
        this.H.setCloseButtonVisible(false);
        Y1(false);
    }

    public final void D1() {
        int i = 0;
        while (true) {
            nq7[] nq7VarArr = this.b;
            if (i >= nq7VarArr.length) {
                return;
            }
            mq7 mq7Var = nq7VarArr[i].h;
            if (mq7Var != null) {
                for (int i2 = 0; i2 < mq7Var.getChildCount(); i2++) {
                    View childAt = mq7Var.getChildAt(i2);
                    if (childAt instanceof xb4) {
                        ((xb4) childAt).B();
                    } else if (childAt instanceof gb4) {
                        ((gb4) childAt).p();
                    }
                }
                t0(i);
            }
            i++;
        }
    }

    public final void E0(String str) {
        if (pm.g(str)) {
            j41.b0(this).i(rf6.M0(2131743607, null)).j();
        }
    }

    public final void E1(int i) {
        if (i == 0 || i == 1) {
            nq7 nq7Var = this.b[i];
            if (!nq7Var.H) {
                nq7Var.f.clear();
                j2(i, true);
                S1(i);
            } else {
                nq7Var.A = i == 0;
                nq7Var.C = true;
                nq7Var.H = false;
                j2(i, true);
                y1(i, true);
            }
        }
    }

    @Override // gn6
    public final k45 F() {
        return getBaseSimpleGlass().f();
    }

    public final FrameLayout F0(Context context, int i) {
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(pm.M(24.0f), pm.M(24.0f), pm.M(24.0f), pm.M(24.0f));
        frameLayout.addView(linearLayout, g2i.e(-1, -2, 17));
        wf0 wf0Var = new wf0(context);
        linearLayout.addView(wf0Var, g2i.r(ws7.N1, ws7.N1, 1));
        cw6.e0(this.currentAccount).g2(wf0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        textView.setText(rf6.M0(i == 1 ? 2131747845 : i == 2 ? 2131747846 : 2131747847, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(pm.o());
        bwe.X(textView, ave.A6, getResourceProvider());
        textView.setGravity(17);
        TextView l = dd8.l(linearLayout, textView, g2i.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        l.setText(rf6.M0(i == 1 ? 2131747848 : i == 2 ? 2131747849 : 2131747850, null));
        l.setTextSize(14.0f);
        bwe.X(l, ave.s6, getResourceProvider());
        l.setGravity(17);
        linearLayout.addView(l, g2i.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final void F1(sq7 sq7Var) {
        joa joaVar;
        if (TextUtils.isEmpty(sq7Var.f) || getParentActivity() == null) {
            return;
        }
        joa[] joaVarArr = this.y0;
        int length = joaVarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                joaVar = null;
                break;
            }
            joaVar = joaVarArr[i];
            if (joaVar != null && (((ArrayList) joaVar.i).contains(sq7Var) || joaVar.c.contains(sq7Var))) {
                break;
            } else {
                i++;
            }
        }
        if (joaVar != null) {
            s7e s7eVar = new s7e();
            s7eVar.random_id = sq7Var.b.random_id;
            s7eVar.media = false;
            ConnectionsManager.getInstance(joaVar.a).sendRequest(s7eVar, null);
        }
        j4h.t(getParentActivity(), Uri.parse(sq7Var.f), true, false, false, null, null, false, getMessagesController().r4.S2.f, false, false);
    }

    public final void G1() {
        nq7 nq7Var = this.b[0];
        if (nq7Var.E && !nq7Var.y && X0(nq7Var)) {
            long max = Math.max(0L, System.currentTimeMillis() - this.i0);
            if (max >= 600000) {
                if (max < 3600000) {
                    nq7Var.H = true;
                    j2(0, true);
                    return;
                }
                C0(0);
                nq7Var.u = false;
                nq7Var.w = false;
                nq7Var.H = false;
                nq7Var.A = true;
                nq7Var.B = nq7Var.t;
                this.b0[0] = null;
                mq7 mq7Var = nq7Var.h;
                if (mq7Var != null) {
                    mq7Var.I0();
                    nq7Var.h.j3.O(false);
                    nq7Var.h.B0(0);
                }
                m2();
                j2(0, false);
                h2(true);
                y0(0);
                P1(0);
                y1(0, false);
            }
        }
    }

    public final ah2 H0(Context context) {
        d79 d79Var = new d79(context);
        d79Var.f(R.raw.utyan_empty, ws7.N1, ws7.N1, null);
        d79Var.d();
        TextView textView = new TextView(context);
        textView.setText(rf6.M0(2131745329, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(pm.o());
        bwe.X(textView, ave.A6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(rf6.M0(2131745336, null));
        textView2.setTextSize(14.0f);
        bwe.X(textView2, ave.s6, getResourceProvider());
        textView2.setGravity(17);
        ah2 ah2Var = new ah2(context, textView, textView2, d79Var);
        ah2Var.setOrientation(1);
        ah2Var.setGravity(17);
        ah2Var.setPadding(pm.M(24.0f), pm.M(12.0f), pm.M(24.0f), pm.M(12.0f));
        ah2Var.addView(d79Var, g2i.t(ws7.N1, ws7.N1, 1, 0, 0, 0, 16));
        ah2Var.addView(textView, g2i.o(-1, -2));
        ah2Var.addView(textView2, g2i.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return ah2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:90:0x0186, code lost:
    
        r14 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H1(int i) {
        mq7 mq7Var;
        int height;
        int i2;
        int i3;
        joa joaVar;
        View view;
        Integer num;
        joa n0 = n0(i);
        nq7 nq7Var = this.b[i];
        if (n0 != null) {
            ArrayList arrayList = (ArrayList) n0.i;
            ArrayList arrayList2 = n0.c;
            if (this.h) {
                return;
            }
            mq7 mq7Var2 = nq7Var.h;
            HashMap hashMap = nq7Var.L;
            if (mq7Var2 == null || !nq7Var.u) {
                return;
            }
            if ((nq7Var.t && nq7Var.y) || nq7Var.w || c1() || (height = (mq7Var = nq7Var.h).getHeight()) <= 0) {
                return;
            }
            HashMap hashMap2 = new HashMap();
            for (int i4 = 0; i4 < mq7Var.getChildCount(); i4++) {
                View childAt = mq7Var.getChildAt(i4);
                if (childAt instanceof xb4) {
                    xb4 xb4Var = (xb4) childAt;
                    if (xb4Var.getMessage() != null) {
                        String M1 = M1(xb4Var.getMessage().k);
                        hashMap2.put(M1, childAt);
                        hashMap.put(M1, Integer.valueOf(childAt.getHeight()));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = nq7Var.a;
            int size = arrayList4.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList4.get(i5);
                i5++;
                if (obj instanceof z77) {
                    arrayList3.add(M1(((z77) obj).k));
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
                sq7 sq7Var = arrayList.isEmpty() ? null : (sq7) c50.g(i6, arrayList);
                int indexOf = sq7Var == null ? -1 : arrayList3.indexOf(sq7Var.i);
                if (sq7Var == null) {
                    i2 = i6;
                    i3 = n0.d;
                } else {
                    if (indexOf < 0) {
                        break;
                    }
                    i2 = i6;
                    i3 = n0.e;
                }
                int i9 = i3 + indexOf;
                int size4 = (sq7Var == null || !nq7Var.v) ? arrayList3.size() : arrayList3.size() - 1;
                int i10 = indexOf + 1;
                float f2 = 0.0f;
                while (true) {
                    joaVar = n0;
                    if (i10 >= size4) {
                        break;
                    }
                    View view2 = (View) hashMap2.get(arrayList3.get(i10));
                    int i11 = (view2 != null || i10 <= i7) ? 0 : i2;
                    if (i11 != 0 && sq7Var != null) {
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
                    if (i10 >= i9 && (sq7Var == null || f2 >= (height << 1))) {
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
                    n0 = joaVar;
                }
                if (i10 < 0 && sq7Var == null && nq7Var.v) {
                    i10 = Math.min(i9, arrayList3.size() - 1);
                }
                if (i10 < 0) {
                    break;
                }
                sq7 sq7Var2 = (sq7) arrayList2.remove(0);
                sq7Var2.i = (String) arrayList3.get(i10);
                arrayList.add(sq7Var2);
                i6 = i2;
                i8 = i6;
                n0 = joaVar;
            }
            i2 = i6;
            if (i8 != 0) {
                g2(nq7Var);
            }
            sq7 sq7Var3 = arrayList.isEmpty() ? null : (sq7) c50.g(i2, arrayList);
            if (arrayList2.isEmpty()) {
                if (sq7Var3 == null || (arrayList3.indexOf(sq7Var3.i) <= i7 && !nq7Var.v)) {
                    P1(i);
                }
            }
        }
    }

    public final mq7 I0(Context context, int i) {
        nq7 nq7Var = this.b[i];
        mq7 mq7Var = new mq7(this, context, i, new e((Object) this, i, (Object) nq7Var, (Object) context, (byte) 7), new ug((Object) this, i, (Object) nq7Var, (byte) 10), new qi((Object) this, i, (byte) 17));
        mq7Var.setClipToPadding(false);
        mq7Var.setPadding(0, R0(), 0, S0(i));
        mq7Var.l(new iq7(this, i, mq7Var, nq7Var));
        this.glassEngine.b(mq7Var);
        return mq7Var;
    }

    public final void J0(Context context, int i) {
        nq7 nq7Var = this.b[i];
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        pq7 pq7Var = new pq7(context);
        en0 en0Var = this.J0;
        en0 en0Var2 = en0Var;
        if (en0Var == null) {
            g45 g45Var = new g45();
            this.a = g45Var;
            g45Var.a(getThemedColor(ave.X5));
            en0 en0Var3 = new en0(g45Var, g45Var, g45Var);
            this.J0 = en0Var3;
            en0Var2 = en0Var3;
        }
        cn0 c = en0Var2.c(pq7Var, new vm0(ave.X5, this.resourceProvider), false);
        c.r(pm.M(8.0f));
        c.s(pm.M(22.0f));
        pq7Var.setBackground(c);
        pq7Var.setPadding(pm.M(11.0f), pm.M(11.0f), pm.M(11.0f), pm.M(11.0f));
        u8i.b(pq7Var, 0.02f, 1.2f);
        int i2 = ave.Bi;
        int themedColor = getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(pm.M(14.0f), 0, pm.M(16.0f), 0);
        linearLayout.setDuplicateParentStateEnabled(true);
        int M = pm.M(19.0f);
        int themedColor2 = getThemedColor(ave.xi);
        int q1 = ave.q1(0.18f, getThemedColor(i2));
        linearLayout.setBackground(ave.h0(M, M, M, M, themedColor2, q1, q1));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.news_arrow_up);
        imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
        linearLayout.addView(imageView, g2i.r(16, 16, 16));
        TextView textView = new TextView(context);
        textView.setTextSize(14.0f);
        textView.setTypeface(pm.o());
        textView.setSingleLine(true);
        textView.setTextColor(themedColor);
        textView.setText(rf6.M0(2131747832, null));
        linearLayout.addView(textView, g2i.t(-2, -2, 16, 5, 0, 0, 0));
        pq7Var.addView(linearLayout, g2i.e(-2, -1, 17));
        pq7Var.setOnClickListener(new v0(this, i, (byte) 14));
        pq7Var.setVisibility(4);
        pq7Var.setAlpha(0.0f);
        frameLayout.addView(pq7Var, g2i.e(-2, -1, 17));
        nq7Var.k = frameLayout;
        nq7Var.l = pq7Var;
        nq7Var.m = linearLayout;
        nq7Var.n = imageView;
        nq7Var.o = textView;
        nq7Var.p = Boolean.FALSE;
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
        kgf kgfVar;
        int M0;
        boolean z;
        int i2;
        ArrayList<z77> arrayList;
        TLRPC.PhotoSize y;
        vb4 vb4Var;
        if (this.h || i < 0) {
            return;
        }
        nq7[] nq7VarArr = this.b;
        if (i < nq7VarArr.length) {
            nq7 nq7Var = nq7VarArr[i];
            mq7 mq7Var = nq7Var.h;
            ArrayList arrayList2 = nq7Var.a;
            if (mq7Var == null || (kgfVar = mq7Var.j3) == null || arrayList2.isEmpty() || (M0 = mq7Var.i3.M0()) < 0) {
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
                    aff G = kgfVar.G(M0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof z77) {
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
                le4 fileLoader = getFileLoader();
                int i4 = 0;
                while (i2 < arrayList2.size() && i4 < 6) {
                    Object obj2 = arrayList2.get(i2);
                    if (obj2 instanceof z77) {
                        i4++;
                        z77 z77Var = (z77) obj2;
                        ArrayList arrayList3 = (ArrayList) nq7Var.c.get(z77Var);
                        oq7 oq7Var = (oq7) this.Z.get(I1(i, z77Var));
                        if (oq7Var == null) {
                            oq7Var = this.Y;
                        }
                        boolean z2 = oq7Var.a > 0.0f ? true : z;
                        if (arrayList3 != null) {
                            boolean isEmpty = arrayList3.isEmpty();
                            arrayList = arrayList3;
                        }
                        arrayList = Collections.singletonList(z77Var);
                        ?? r9 = z;
                        for (z77 z77Var2 : arrayList) {
                            if (r9 < 3) {
                                int i5 = xb4.V0;
                                int b1 = z2 ? pm.b1(z) : pm.M(72.0f);
                                boolean z3 = !z2;
                                TLRPC.Photo s = xb4.s(z77Var2);
                                nq7 nq7Var2 = nq7Var;
                                if (s != null) {
                                    TLRPC.PhotoSize y2 = le4.y(s.sizes, b1, z3, null, true);
                                    if (y2 != null && y2.location != null) {
                                        vb4Var = new vb4(tq5.j(y2, s), y2);
                                    }
                                    vb4Var = null;
                                } else {
                                    TLRPC.Document I0 = z77Var2.I0();
                                    if (I0 != null && (y = le4.y(I0.thumbs, b1, z3, null, true)) != null && y.location != null) {
                                        vb4Var = new vb4(tq5.d(y, I0), y);
                                    }
                                    vb4Var = null;
                                }
                                if (vb4Var == null) {
                                    nq7Var = nq7Var2;
                                } else {
                                    TLRPC.PhotoSize photoSize = vb4Var.b;
                                    int i6 = (r9 == true ? 1 : 0) + 1;
                                    String t = le4.t(null, photoSize);
                                    if (!TextUtils.isEmpty(t)) {
                                        HashMap hashMap = this.G0;
                                        if (!hashMap.containsKey(t)) {
                                            fileLoader.getClass();
                                            if (!le4.M(photoSize, "jpg", true, true).exists()) {
                                                hashMap.put(t, new qq7(z77Var, photoSize, i));
                                                fileLoader.Y(vb4Var.a, z77Var2, "jpg", 0, 1);
                                            }
                                        }
                                    }
                                    nq7Var = nq7Var2;
                                    r9 = i6;
                                }
                                z = false;
                                r9 = r9;
                            }
                        }
                    }
                    i2++;
                    nq7Var = nq7Var;
                    z = false;
                }
            }
        }
    }

    @Override // gn6
    public final void K() {
        B0();
        tr1 tr1Var = this.x;
        if (tr1Var != null) {
            A1(tr1Var.getCurrentPosition());
        }
    }

    public final void K0(String str) {
        HashSet g = ir7.g(this.currentAccount);
        if (g == null) {
            g = new HashSet();
        }
        if (g.add(str)) {
            ir7.o(this.currentAccount, g);
            ir7.k(this.currentAccount, null);
        }
        u0();
        boolean[] zArr = new boolean[1];
        j41.b0(this).K(R.raw.msg_translate, paf.z0(pm.X2(rf6.a0(null, null, zArr[0] ? 2131754349 : 2131754348, paf.H0(str, zArr, null)))), rf6.M0(2131745018, null), new rp7(this, (byte) 13)).j();
    }

    public final void K1(wu1 wu1Var, int i, z77 z77Var) {
        vc4 M0 = M0(i, z77Var, "open_post", null);
        tc4 tc4Var = M0.f;
        if (tc4Var != null) {
            wu1Var.Rb = new yz0(tc4Var, new int[]{M0.d}, z77Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        wu1Var.Sb = M0;
    }

    public final String L0(int i, z77 z77Var) {
        String j;
        if (i == 0 && z77Var != null && xr7.f(this.currentAccount)) {
            fac facVar = z77Var.k;
            xr7 xr7Var = this.u0;
            if (xr7Var.k(facVar) != 0 && (j = xr7Var.j(z77Var.k)) != null && !"?".equals(j) && paf.H0(j, null, null) != null) {
                return j;
            }
        }
        return null;
    }

    public final c8 L1(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, boolean z2, int i, String str, Runnable runnable) {
        c8 c8Var = new c8(0, this.resourceProvider, getParentActivity(), z, z2);
        c8Var.k(str, i, null);
        c8Var.setMinimumWidth(ws7.p2);
        c8Var.setOnClickListener(new kx5(this, runnable, (byte) 14));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        return c8Var;
    }

    public final vc4 M0(int i, z77 z77Var, String str, String str2) {
        iqb O0 = getMessagesController().O0(Long.valueOf(-z77.E0(z77Var.k)));
        long E0 = z77.E0(z77Var.k);
        long j = (O0 == null || O0.min) ? 0L : O0.access_hash;
        nq7[] nq7VarArr = this.b;
        Integer num = (Integer) nq7VarArr[i].e.get(M1(z77Var.k));
        return new vc4(E0, j, num != null ? num.intValue() : z77Var.j1(), str, str2, i == 2 ? "search" : i == 1 ? "added" : "feed", (tc4) nq7VarArr[i].d.get(M1(z77Var.k)), sc4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final LinearLayout N0(int i, Runnable runnable, Runnable runnable2) {
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(pm.M(220.0f));
        linearLayout.setMinimumHeight(pm.M(64.0f));
        int themedColor = getThemedColor(ave.z8);
        int themedColor2 = getThemedColor(ave.y8);
        int themedColor3 = getThemedColor(ave.C5);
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
            linearLayout2.addView(imageView, g2i.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            textView.setText(rf6.M0(z ? 2131747837 : 2131747830, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, g2i.t(-2, -2, 1, 0, 3, 0, 0));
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
            linearLayout2.setOnClickListener(new qw2(z, runnable, runnable2, b));
            linearLayout.addView(linearLayout2, g2i.l(1.0f, 0, -1));
            i2++;
        }
    }

    public final void O0() {
        if (gg7.w1(this.currentAccount).d4.getBoolean("news_pinch_done", false)) {
            return;
        }
        gg7.w1(this.currentAccount).d4.edit().putBoolean("news_pinch_done", true).apply();
        this.C0 = true;
        this.D0 = this.Y.b > 0.5f;
        nq7[] nq7VarArr = this.b;
        g2(nq7VarArr[0]);
        g2(nq7VarArr[1]);
    }

    public final void O1(vc4 vc4Var) {
        this.e0.b();
        String i = sc4.i(this.currentAccount);
        if (i != null) {
            sc4.e.postRunnable(new oc4(i, vc4Var, (byte) 0));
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
            tr1 tr1Var = this.x;
            int currentPosition = tr1Var != null ? tr1Var.getCurrentPosition() : 0;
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
        joa n0 = n0(i);
        if (n0 == null || this.h) {
            return;
        }
        int i2 = this.classGuid;
        qp7 qp7Var = new qp7(this, i, (byte) 1);
        if (n0.f || n0.g || !n0.c.isEmpty()) {
            return;
        }
        n0.f = true;
        e6e e6eVar = new e6e();
        e6eVar.for_you = n0.b;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(n0.a);
        int sendRequestTyped = connectionsManager.sendRequestTyped(e6eVar, new mc((byte) 0), new cd7(n0, qp7Var, (byte) 4));
        if (i2 != 0) {
            connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
        }
    }

    public final void Q0(int i, z77 z77Var, ArrayList arrayList) {
        String sb;
        iqb O0 = getMessagesController().O0(Long.valueOf(-z77.E0(z77Var.k)));
        if (TextUtils.isEmpty(gd2.K(false, O0))) {
            sb = null;
        } else {
            String K = gd2.K(false, getMessagesController().O0(Long.valueOf(-z77.E0(z77Var.k))));
            String k = c50.k(new StringBuilder("https://"), getMessagesController().S2, "/");
            if (TextUtils.isEmpty(K)) {
                StringBuilder l = c50.l(k, "c/");
                l.append(-z77.E0(z77Var.k));
                l.append("/");
                l.append(z77Var.j1());
                sb = l.toString();
            } else {
                StringBuilder p = qp8.p(k, K, "/");
                p.append(z77Var.j1());
                sb = p.toString();
            }
        }
        bia biaVar = new bia(getParentActivity(), arrayList, null, gd2.V(O0), sb, false, this.resourceProvider);
        biaVar.m2 = new yq((Object) this, i, (Object) z77Var, (byte) 11);
        showDialog(biaVar);
    }

    public final void Q1(int i) {
        fac facVar;
        if (i == 0 || i == 1) {
            nq7 nq7Var = this.b[i];
            wi7 messagesStorage = getMessagesStorage();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = nq7Var.a;
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                if (obj instanceof z77) {
                    i2++;
                    if (i2 > 300) {
                        break;
                    }
                    z77 z77Var = (z77) obj;
                    ArrayList arrayList3 = (ArrayList) nq7Var.c.get(z77Var);
                    if (arrayList3 == null || arrayList3.isEmpty()) {
                        fac facVar2 = z77Var.k;
                        if (facVar2 != null) {
                            arrayList.add(facVar2);
                        }
                    } else {
                        int size2 = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size2) {
                            Object obj2 = arrayList3.get(i4);
                            i4++;
                            z77 z77Var2 = (z77) obj2;
                            if (z77Var2 != null && (facVar = z77Var2.k) != null) {
                                arrayList.add(facVar);
                            }
                        }
                    }
                }
            }
            zxb zxbVar = nq7Var.I;
            zxb zxbVar2 = nq7Var.J;
            messagesStorage.getClass();
            messagesStorage.a.b(new ua7((Object) messagesStorage, i, (Object) new ArrayList(arrayList), (Object) zxbVar, (Object) zxbVar2, (byte) 23));
        }
    }

    public final int R0() {
        poa poaVar = this.simpleActionBar;
        if (poaVar == null) {
            return a.getCurrentActionBarHeight();
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + (poaVar.getOccupyStatusBar() ? pm.m : 0);
    }

    public final void R1() {
        int U;
        if (this.i0 == 0) {
            return;
        }
        int i = 0;
        mq7 mq7Var = this.b[0].h;
        String str = null;
        if (mq7Var != null && mq7Var.canScrollVertically(-1)) {
            int i2 = Integer.MAX_VALUE;
            String str2 = null;
            int i3 = 0;
            while (i < mq7Var.getChildCount()) {
                View childAt = mq7Var.getChildAt(i);
                if (childAt instanceof xb4) {
                    xb4 xb4Var = (xb4) childAt;
                    if (xb4Var.getMessage() != null && (U = RecyclerView.U(childAt)) >= 0 && U < i2 && childAt.getBottom() > mq7Var.getPaddingTop()) {
                        str2 = M1(xb4Var.getMessage().k);
                        i3 = childAt.getTop() - mq7Var.getPaddingTop();
                        i2 = U;
                    }
                }
                i++;
            }
            i = i3;
            str = str2;
        }
        gg7.w1(this.currentAccount).d4.edit().putLong("news_for_you_viewed", this.i0).putString("news_for_you_post", str).putInt("news_for_you_offset", i).apply();
    }

    public final int S0(int i) {
        int M = pm.M((P0() != 0 ? 60 : 0) + 72) + this.K;
        return i == 2 ? Math.max(M, this.S) : M;
    }

    public final void S1(int i) {
        nq7 nq7Var;
        mq7 mq7Var;
        if (i >= 0) {
            nq7[] nq7VarArr = this.b;
            if (i >= nq7VarArr.length || (mq7Var = (nq7Var = nq7VarArr[i]).h) == null) {
                return;
            }
            if (mq7Var.i3.K0() < 2) {
                nq7Var.h.E0(0);
                return;
            }
            this.b0[i] = null;
            vz6 vz6Var = nq7Var.i;
            if (vz6Var == null) {
                mq7 mq7Var2 = nq7Var.h;
                vz6Var = new vz6(mq7Var2, mq7Var2.i3);
                nq7Var.i = vz6Var;
                vz6Var.h = new op7(this);
                vz6Var.i = new hy3(this, (byte) 2);
            }
            vz6Var.e(1);
            nq7Var.i.d(0, 0, false, false);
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
        nq7[] nq7VarArr = this.b;
        nq7 nq7Var = nq7VarArr[2];
        rp7 rp7Var = this.V;
        if (rp7Var != null) {
            pm.r(rp7Var);
        }
        this.V = null;
        nq7Var.a.clear();
        nq7Var.b.clear();
        nq7Var.c.clear();
        nq7Var.d.clear();
        y0(2);
        nq7Var.e.clear();
        nq7Var.q = null;
        nq7Var.u = false;
        nq7Var.w = false;
        nq7Var.v = false;
        nq7Var.x = false;
        g2(nq7Var);
        byte b = 1;
        boolean z = this.Q && !TextUtils.isEmpty(this.U);
        if (this.R != z) {
            this.R = z;
            mq7 mq7Var = nq7VarArr[2].h;
            q0(this.x, !z);
            q0(mq7Var, z);
            if (z) {
                mq7Var.B0(0);
            }
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
            duration.addUpdateListener(new tp7(this, (byte) 1));
            duration.start();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        rp7 rp7Var2 = new rp7(this, b);
        this.V = rp7Var2;
        pm.i3(rp7Var2, 500L);
    }

    public final int U0() {
        poa poaVar = this.simpleActionBar;
        return ((a.getCurrentActionBarHeight() - pm.M(48.0f)) / 2) + ((poaVar == null || !poaVar.getOccupyStatusBar()) ? 0 : pm.m);
    }

    public final float U1(int i) {
        mq7 mq7Var;
        View m;
        int M = pm.M(48.0f);
        if (i < 0 || i >= 2 || (mq7Var = this.b[i].h) == null || mq7Var.getChildCount() == 0) {
            return 0.0f;
        }
        return (mq7Var.i3.K0() > 0 || (m = mq7Var.i3.m(0)) == null || (mq7Var.Z1 && m.getTranslationY() == 0.0f)) ? M : Math.max(0.0f, Math.min(M, mq7Var.getPaddingTop() - m.getY()));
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

    public final void V1(int i, z77 z77Var, boolean z) {
        if (z) {
            O1(M0(i, z77Var, "feed.likePost", null));
            os2.v(null, 2131747836, j41.b0(this), R.raw.news_thumb_up, 36);
            return;
        }
        zf7 zf7Var = new zf7(new WeakReference(this), new int[]{2}, (byte) 25);
        this.e0.b();
        int i2 = this.currentAccount;
        vc4 M0 = M0(i, z77Var, "feed.dislikePost", null);
        String i3 = sc4.i(i2);
        if (i3 != null) {
            sc4.e.postRunnable(new ov2(M0, zf7Var, i3, (byte) 24));
        }
        ir7.m(this.currentAccount, -z77.E0(z77Var.k), new i75((Object) this, (Object) zf7Var, (byte) 14), true);
        nq7 nq7Var = this.b[i];
        if (nq7Var.a.remove(z77Var)) {
            nq7Var.c.remove(z77Var);
            g2(nq7Var);
        }
        os2.v(null, 2131747829, j41.b0(this), R.raw.news_thumb_down, 36);
    }

    @Override // nag
    public final void W() {
        int i = this.T;
        if (this.S == i) {
            return;
        }
        this.S = i;
        h2(false);
    }

    public final void W1(boolean z, boolean z2) {
        nq7[] nq7VarArr;
        if (this.X != z) {
            this.X = z;
            Arrays.fill(this.H0, -1);
            i2(true);
            gg7.g1().edit().putBoolean("news_expanded", z).apply();
            V0();
            int i = 0;
            while (true) {
                nq7VarArr = this.b;
                if (i >= nq7VarArr.length) {
                    break;
                }
                jq7[] jq7VarArr = this.b0;
                if (z2) {
                    jq7 jq7Var = jq7VarArr[i];
                    if (jq7Var != null) {
                        jq7Var.d = false;
                    }
                } else {
                    jq7VarArr[i] = z0(i);
                }
                i++;
            }
            float f = z ? 1.0f : 0.0f;
            Iterator it = this.Z.values().iterator();
            while (it.hasNext()) {
                ((oq7) it.next()).a(f);
            }
            this.Y.a(f);
            if (gg7.w1(this.currentAccount).d4.getBoolean("news_pinch_done", false) || this.C0) {
                return;
            }
            for (int i2 = 0; i2 < 2; i2++) {
                g2(nq7VarArr[i2]);
            }
        }
    }

    public final void X1(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof hn6) {
                    ((hn6) eVar).I.a(z, true);
                }
            }
        }
    }

    @Override // nag
    public final View Y() {
        return this.fragmentView;
    }

    public final hn0 Y0(boolean z) {
        hn0 hn0Var = new hn0(this.resourceProvider);
        hn0Var.e = new xi7((byte) 5);
        hn0Var.f(285212672, 117440511);
        hn0Var.e(TLObject.FLAG_29, 301989887);
        hn0Var.d(TLObject.FLAG_29, 83886079);
        float O = pm.O(z ? 1.75f : 2.667f);
        float O2 = pm.O(z ? 0.6f : 0.85f);
        hn0Var.n = O;
        hn0Var.r = O2;
        float O3 = pm.O(0.4f);
        float O4 = pm.O(0.4f);
        hn0Var.f = O3;
        hn0Var.h = O4;
        return hn0Var;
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
        ofFloat.addUpdateListener(new tp7(this, (byte) 0));
        this.J.setDuration(350L);
        this.J.setInterpolator(t43.h);
        this.J.start();
        j2(0, true);
        j2(1, true);
        h2(true);
    }

    public final void Z1(gb4 gb4Var) {
        final sq7 ad = gb4Var.getAd();
        if (ad != null) {
            cwc cwcVar = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final wx5 L = wx5.L(this, gb4Var);
                wx5 M = L.M();
                c8 c8Var = null;
                final byte b = 0;
                M.b(R.drawable.msg_arrow_back, rf6.M0(2131753710, null), new po1(L, b), false);
                M.k();
                byte b2 = 5;
                if (!TextUtils.isEmpty(str)) {
                    String str2 = "";
                    if (str != null) {
                        try {
                            Uri parse = Uri.parse(str);
                            if (parse.getHost() != null) {
                                str = j4h.x(parse, null, null, j4h.a(parse.getHost()), null);
                            }
                        } catch (Exception unused) {
                        }
                        str2 = str.replaceFirst("(?i)^https?://", "");
                    }
                    M.b(R.drawable.msg_link2, str2, new Runnable(this) { // from class: zp7
                        public final /* synthetic */ rq7 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            sq7 sq7Var = ad;
                            wx5 wx5Var = L;
                            rq7 rq7Var = this.b;
                            switch (b3) {
                                case 0:
                                    wx5Var.v();
                                    rq7Var.F1(sq7Var);
                                    break;
                                default:
                                    rq7Var.s1(wx5Var, sq7Var);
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
                    M.b(R.drawable.msg_channel, str3, new aq7(this, ad, b), false);
                }
                String str4 = ad.h;
                final byte b3 = 1;
                if (str4 != null) {
                    M.b(R.drawable.msg_info, str4, new aq7(this, ad, b3), false);
                }
                L.b(R.drawable.msg_channel, rf6.M0(2131744666, null), new y20(L, M, (byte) 6), false);
                L.k();
                L.b(R.drawable.msg_copy, rf6.M0(2131751690, null), new aq7(this, ad, (byte) 2), false);
                L.b(R.drawable.msg_info, rf6.M0(2131754939, null), new rp7(this, b2), false);
                if (cwcVar.can_report) {
                    L.b(R.drawable.msg_block2, rf6.M0(2131745759, null), new Runnable(this) { // from class: zp7
                        public final /* synthetic */ rq7 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            sq7 sq7Var = ad;
                            wx5 wx5Var = L;
                            rq7 rq7Var = this.b;
                            switch (b32) {
                                case 0:
                                    wx5Var.v();
                                    rq7Var.F1(sq7Var);
                                    break;
                                default:
                                    rq7Var.s1(wx5Var, sq7Var);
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
                int M2 = pm.M(16.0f) + pm.M(8.0f) + (pm.M(48.0f) * (cwcVar.can_report ? 4 : 3));
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                int R0 = R0() + iArr[1];
                int M3 = pm.M(72.0f) + ((this.fragmentView.getRootView().getHeight() - iArr[1]) - this.fragmentView.getHeight()) + this.K;
                int height = (this.fragmentView.getRootView().getHeight() - R0) - M3;
                int width = gb4Var.getWidth();
                int height2 = gb4Var.getHeight();
                float M4 = width - pm.M(16.0f);
                float f = width;
                float z = zo6.z((height - M2) - pm.M(16.0f), height2, M4 / f, 0.3f);
                float M5 = pm.M(22.0f) / z;
                V0();
                L.Z(new kq7(M5, z, getThemedColor(ave.X5)));
                L.y = true;
                L.z = true;
                L.D = 0.5f;
                L.l = (int) M5;
                L.k = 0;
                L.u = true;
                L.v = true;
                L.S = true;
                L.b0 = z;
                L.a0 = true;
                L.W = R0;
                L.X = M3;
                L.o0 = true;
                L.g0 = true;
                L.T = (byte) 3;
                L.d0(((1.0f - z) * f) / 2.0f, 0.0f);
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
        poa poaVar;
        View backButton;
        mq7 mq7Var;
        if (this.h || !(this.fragmentView instanceof FrameLayout) || (poaVar = this.simpleActionBar) == null || (backButton = poaVar.getBackButton()) == null || backButton.getVisibility() != 0 || !backButton.isAttachedToWindow()) {
            return;
        }
        wj5 wj5Var = this.F0;
        if (wj5Var != null) {
            wj5Var.f(true);
        }
        wj5 wj5Var2 = new wj5(getParentActivity(), 1);
        wj5Var2.r(true);
        wj5Var2.d = 3500L;
        wj5Var2.a0 = true;
        wj5Var2.e = true;
        wj5Var2.s(12.0f);
        wj5Var2.o(11.0f, 7.15f, 11.0f, 6.85f);
        wj5Var2.x(14.0f);
        wj5Var2.j1 = pm.O(16.0f);
        wj5Var2.H = pm.O(7.0f);
        wj5Var2.I = pm.O(6.0f);
        wj5Var2.k1 = pm.O(2.5f);
        wj5Var2.l1 = pm.O(4.0f);
        this.F0 = wj5Var2;
        wj5Var2.setPadding(Math.round(this.simpleActionBar.getLeft() + backButton.getLeft()), 0, pm.M(8.0f), 0);
        tr1 tr1Var = this.x;
        nq7 nq7Var = this.b[tr1Var != null ? tr1Var.getCurrentPosition() : 0];
        if (Build.VERSION.SDK_INT < 31 || (mq7Var = nq7Var.h) == null) {
            wj5Var2.l(getBaseSimpleGlass().c, null);
        } else {
            wj5Var2.Y0 = mq7Var;
            wj5Var2.invalidate();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131747814, null));
        spannableStringBuilder.setSpan(new xef(pm.o()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append('\n').append((CharSequence) rf6.M0(2131747813, null));
        wj5Var2.v(spannableStringBuilder);
        wj5Var2.u0 = new zf7(this, wj5Var2, (byte) 23);
        ((FrameLayout) this.fragmentView).addView(wj5Var2, g2i.e(-1, ws7.f2, 55));
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        backButton.getLocationInWindow(iArr);
        this.fragmentView.getLocationInWindow(iArr2);
        float scaleX = ((backButton.getScaleX() * backButton.getWidth()) / 2.0f) + (iArr[0] - iArr2[0]);
        float height = backButton.getHeight() + (iArr[1] - iArr2[1]);
        wj5Var2.q(0.0f, scaleX - wj5Var2.getPaddingLeft());
        wj5Var2.setTranslationY((height - pm.O(1.67f)) + pm.M(4.0f));
        wj5Var2.y();
    }

    public final boolean b1(int i) {
        if (i == 2 && TextUtils.isEmpty(this.U)) {
            return false;
        }
        nq7 nq7Var = this.b[i];
        if ((i != 2 && !nq7Var.E) || !nq7Var.a.isEmpty()) {
            return false;
        }
        if (i == 2 || !nq7Var.y) {
            return nq7Var.t || !nq7Var.u;
        }
        return false;
    }

    public final int b2() {
        byte b = this.n0;
        if (b != 0) {
            return b;
        }
        if (gg7.w1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false) || ir7.b(this.currentAccount) <= 0) {
            return (gg7.w1(this.currentAccount).d4.getBoolean("news_src_folders_answered", false) || ir7.d(this.currentAccount).isEmpty()) ? 0 : 2;
        }
        return 1;
    }

    @Override // org.telegram.ui.ActionBar.e, gn6
    public final boolean c0(MotionEvent motionEvent, boolean z) {
        if (!f1(z)) {
            nq7[] nq7VarArr = this.b;
            int length = nq7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    mq7 mq7Var = nq7VarArr[i].h;
                    if (qp8.B(mq7Var) && mq7Var.x3) {
                        break;
                    }
                    i++;
                } else if (motionEvent.getPointerCount() <= 1) {
                    if (!this.R) {
                        tr1 tr1Var = this.x;
                        if (tr1Var != null && !tr1Var.q()) {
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
            if (((oq7) it.next()).b()) {
                return true;
            }
        }
        Iterator it2 = this.a0.values().iterator();
        while (it2.hasNext()) {
            if (((oq7) it2.next()).b()) {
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
            if (obj instanceof z77) {
                long E0 = z77.E0(((z77) obj).k);
                if (hashSet2.add(Long.valueOf(E0)) && ir7.h(this.currentAccount, E0)) {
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv5(this, (byte) 12));
        voa E = this.simpleActionBar.E();
        this.W = E;
        byte b2 = 1;
        this.P = E.a(1, this.X ? R.drawable.news_compact : R.drawable.news_expanded);
        i2(false);
        this.simpleActionBar.setBackButtonImage(R.drawable.news_customize);
        this.simpleActionBar.setBackButtonContentDescription(rf6.M0(2131747824, null));
        ju5 ju5Var = new ju5((byte) 8, context, this);
        op7 op7Var = new op7(this);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(ju5Var, op7Var);
        int i = ave.X5;
        bwe.h(i, getResourceProvider(), ju5Var);
        this.fragmentView = ju5Var;
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.j1.d.add(this);
        }
        tr1 tr1Var = new tr1((byte) 5, context, this);
        this.x = tr1Var;
        tr1Var.setAllowDisallowInterceptTouch(false);
        byte b3 = 4;
        this.x.setAdapter(new to0(b3, context, this));
        ju5Var.addView(this.x, g2i.e(-1, -1, ws7.D1));
        nq7[] nq7VarArr = this.b;
        nq7VarArr[2].h = I0(context, 2);
        nq7VarArr[2].h.setAlpha(0.0f);
        nq7VarArr[2].h.setVisibility(8);
        ju5Var.addView(nq7VarArr[2].h, g2i.c(-1.0f, -1));
        xh0 baseSimpleGlass = getBaseSimpleGlass();
        tr1 tr1Var2 = this.x;
        poa poaVar = this.simpleActionBar;
        wue wueVar = this.resourceProvider;
        baseSimpleGlass.n = ju5Var;
        baseSimpleGlass.o = tr1Var2;
        baseSimpleGlass.a.c(tr1Var2);
        baseSimpleGlass.l(ju5Var, poaVar, wueVar);
        this.simpleActionBar.setButtonsGlassColorProvider(Y0(false));
        getBaseSimpleGlass().p = new wh0(this, ju5Var, (byte) 7);
        getBaseSimpleGlass().o = null;
        hq7 hq7Var = new hq7(this, context);
        this.O = hq7Var;
        hq7Var.setImportantForAccessibility(2);
        ju5Var.addView(this.O, ju5Var.indexOfChild(this.simpleActionBar), g2i.e(-1, 0, 48));
        xk3 xk3Var = new xk3(context, this.resourceProvider, b2);
        xk3Var.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
        xk3Var.setPivotX(0.0f);
        xk3Var.setPivotY(0.0f);
        String M0 = rf6.M0(2131745365, null);
        n7 n7Var = xk3Var.r;
        n7Var.setHint(M0);
        n7Var.setContentDescription(rf6.M0(2131745365, null));
        cn0 c = getBaseSimpleGlass().c.c(xk3Var, null, false);
        c.q(Y0(false));
        xk3Var.setupBlurredBackground(c);
        xk3Var.setBlurredBackgroundVisibility(0.0f);
        byte b4 = 15;
        n7Var.setOnFocusChangeListener(new au0(this, b4));
        xk3Var.setCloseButtonOnClickListener(new rp7(this, b));
        xk3Var.setCloseButtonHideDuration(80L);
        n7Var.addTextChangedListener(new ez4(this, (byte) 14));
        this.H = xk3Var;
        ju5Var.addView(xk3Var, ju5Var.indexOfChild(this.O), g2i.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        fq7 fq7Var = new fq7(context, this.resourceProvider);
        cn0 c2 = getBaseSimpleGlass().c.c(fq7Var, null, false);
        c2.q(Y0(true));
        c2.s(pm.M(18.0f));
        c2.r(pm.M(6.666f));
        fq7Var.setBlurredBackground(c2);
        fq7Var.setPadding(0, pm.M(7.0f), 0, pm.M(7.0f));
        fq7Var.setDelegate(new fx6(this, b3));
        fq7Var.a(0, 0, rf6.M0(2131747839, null));
        fq7Var.a(1, 1, rf6.M0(2131754355, null));
        fq7Var.J.setItemAnimator(null);
        fq7Var.M.f();
        fq7Var.j(1.0f, 0);
        this.y = fq7Var;
        this.simpleActionBar.addView(fq7Var, g2i.e(-2, -2, 1));
        en0 en0Var = this.J0;
        if (en0Var == null) {
            g45 g45Var = new g45();
            this.a = g45Var;
            g45Var.a(getThemedColor(i));
            en0 en0Var2 = new en0(g45Var, g45Var, g45Var);
            this.J0 = en0Var2;
            en0Var = en0Var2;
        }
        yi8 yi8Var = new yi8(context);
        this.L = yi8Var;
        cn0 c3 = en0Var.c(yi8Var, new vm0(i, this.resourceProvider), false);
        c3.r(pm.M(8.0f));
        c3.s(pm.M(22.0f));
        this.L.setBackground(c3);
        u8i.b(this.L, 0.02f, 1.2f);
        k61 k61Var = new k61(this.resourceProvider, context, true);
        this.M = k61Var;
        k61Var.setUseWrapContent(true);
        this.M.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        this.M.setRoundRadius(19);
        this.M.i(rf6.M0(2131747825, null), false, true);
        this.M.setShowZero(true);
        this.M.setStateListAnimator(null);
        this.L.addView(this.M, g2i.e(-2, -1, 17));
        this.L.setOnClickListener(new pp7(this, b));
        ju5Var.addView(this.L, g2i.e(-2, 60, 81));
        this.N = null;
        h2(false);
        x1();
        setBulletinDelegate(new pz(this, b4));
        int currentPosition = this.x.getCurrentPosition();
        int i2 = this.k0;
        if (currentPosition != i2) {
            this.l0 = true;
            this.x.setPosition(i2);
            this.l0 = false;
        }
        return ju5Var;
    }

    public final void d2(int i) {
        mq7 mq7Var;
        if (this.h || this.Q || i != 1) {
            return;
        }
        tr1 tr1Var = this.x;
        if (tr1Var == null || tr1Var.getCurrentPosition() == i) {
            nq7 nq7Var = this.b[i];
            HashSet hashSet = nq7Var.f;
            if (hashSet.isEmpty() || (mq7Var = nq7Var.h) == null || mq7Var.getChildCount() == 0) {
                return;
            }
            mq7 mq7Var2 = nq7Var.h;
            int round = Math.round(T0(i));
            int height = mq7Var2.getHeight() - mq7Var2.getPaddingBottom();
            View m = mq7Var2.i3.m(0);
            if (m == null || m.getTop() < round - pm.M(1.0f)) {
                int i2 = -1;
                if (mq7Var2.canScrollVertically(-1)) {
                    for (int i3 = 0; i3 < mq7Var2.getChildCount(); i3++) {
                        View childAt = mq7Var2.getChildAt(i3);
                        int U = RecyclerView.U(childAt);
                        if (U >= 0 && childAt.getTop() >= round - pm.M(1.0f) && childAt.getBottom() <= pm.M(1.0f) + height && (i2 < 0 || U < i2)) {
                            i2 = U;
                        }
                    }
                    if (i2 >= 0) {
                        HashSet hashSet2 = new HashSet();
                        for (int i4 = 0; i4 < i2; i4++) {
                            aff G = mq7Var2.j3.G(i4);
                            if (G != null) {
                                Object obj = G.H;
                                if (obj instanceof z77) {
                                    String M1 = M1(((z77) obj).k);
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
    @Override // ss7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        int size;
        int i5;
        int i6;
        mq7 mq7Var;
        mq7 mq7Var2;
        zxb zxbVar;
        if (i == ws7.Q) {
            y1(1, true);
            return;
        }
        int i7 = ws7.R;
        nq7[] nq7VarArr = this.b;
        if (i == i7) {
            g2(nq7VarArr[0]);
            g2(nq7VarArr[1]);
            u0();
            boolean z = ir7.e(this.currentAccount).c;
            if (this.m0 || this.g0 || z == this.k0) {
                return;
            }
            this.k0 = z ? 1 : 0;
            tr1 tr1Var = this.x;
            if (tr1Var == null || tr1Var.getCurrentPosition() == z) {
                return;
            }
            this.l0 = true;
            this.x.setPosition(z ? 1 : 0);
            this.l0 = false;
            return;
        }
        if (i == ws7.W3) {
            boolean J3 = getMessagesController().J3();
            if (this.t0 != J3) {
                this.t0 = J3;
                g2(nq7VarArr[0]);
                u0();
                return;
            }
            return;
        }
        if (i == ws7.S) {
            l6d l6dVar = (l6d) objArr[0];
            if (l6dVar.filter_id != 0 || (zxbVar = l6dVar.max_position) == null) {
                return;
            }
            nq7 nq7Var = nq7VarArr[1];
            if (d1(zxbVar, nq7Var.J)) {
                nq7Var.J = l6dVar.max_position;
                wi7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new xc7(messagesStorage, nq7Var.I, nq7Var.J, (byte) 10));
                j2(1, true);
                return;
            }
            return;
        }
        if (i == ws7.r) {
            if (gg7.w1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false)) {
                return;
            }
            int b = ir7.b(this.currentAccount);
            if (b != this.B0) {
                this.B0 = b;
                g2(nq7VarArr[1]);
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
        iqb O0 = getMessagesController().O0(Long.valueOf(-longValue));
        if (!gd2.V(O0) || gd2.r0(O0)) {
            return;
        }
        nq7 nq7Var2 = nq7VarArr[1];
        boolean z2 = nq7Var2.u;
        ArrayList arrayList = nq7Var2.a;
        if (!z2) {
            return;
        }
        if (nq7Var2.t && nq7Var2.y) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) objArr[1];
        boolean isEmpty = arrayList.isEmpty();
        if (isEmpty || (mq7Var2 = nq7Var2.h) == null || mq7Var2.getChildCount() <= 0) {
            i3 = -1;
        } else {
            i3 = nq7Var2.h.i3.K0();
            View m = i3 >= 0 ? nq7Var2.h.i3.m(i3) : null;
            if (m != null) {
                i4 = m.getTop() - nq7Var2.h.getPaddingTop();
                int size2 = arrayList.size();
                size = arrayList2.size();
                i5 = 0;
                i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList2.get(i6);
                    i6++;
                    fac facVar = ((z77) obj).k;
                    if (facVar != null && facVar.id > 0 && !(facVar instanceof whc) && p0(nq7Var2, facVar, 0)) {
                        i5++;
                        if (!isEmpty && nq7Var2.J == null) {
                            nq7Var2.f.add(M1(facVar));
                        }
                    }
                }
                if (i5 <= 0) {
                    int size3 = arrayList.size() - size2;
                    if (isEmpty || size3 <= 0 || (mq7Var = nq7Var2.h) == null) {
                        g2(nq7Var2);
                    } else {
                        mq7Var.j3.O(false);
                        if (i3 >= 0) {
                            nq7Var2.h.i3.g1(i3 + size3, i4);
                        }
                        m2();
                        j2(1, true);
                    }
                    f2(nq7Var2);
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

    public final boolean e1(int i, z77 z77Var) {
        oq7 oq7Var = (oq7) this.Z.get(I1(i, z77Var));
        return (oq7Var != null ? oq7Var.b : this.Y.b) > 0.5f;
    }

    public final void e2(int i) {
        nq7 nq7Var;
        mq7 mq7Var;
        xr7 xr7Var;
        if (i != 0 || !xr7.f(this.currentAccount) || (mq7Var = (nq7Var = this.b[i]).h) == null || mq7Var.j3 == null) {
            return;
        }
        int K02 = mq7Var.i3.K0();
        int M0 = nq7Var.h.i3.M0();
        if (K02 >= 0) {
            int size = nq7Var.h.j3.H.size();
            while (true) {
                xr7Var = this.u0;
                byte b = 1;
                if (K02 > M0 || K02 >= size) {
                    break;
                }
                aff G = nq7Var.h.j3.G(K02);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof z77) {
                        fac facVar = ((z77) obj).k;
                        int i2 = xr7Var.a;
                        if (xr7.d(facVar) && xr7.f(i2) && !xr7Var.l) {
                            vr7.b(i2).c(new rr7(xr7Var, facVar, b));
                        }
                    }
                }
                K02++;
            }
            byte b2 = 0;
            int i3 = 0;
            for (int i4 = M0 + 1; i4 < size && i3 < 12; i4++) {
                aff G2 = nq7Var.h.j3.G(i4);
                if (G2 != null) {
                    Object obj2 = G2.H;
                    if (obj2 instanceof z77) {
                        fac facVar2 = ((z77) obj2).k;
                        int i5 = xr7Var.a;
                        if (xr7.d(facVar2) && xr7.f(i5) && !xr7Var.l) {
                            String g = xr7.g(facVar2);
                            if (!xr7Var.c.containsKey(g) && !xr7Var.d.containsKey(g)) {
                                vr7.b(i5).c(new rr7(xr7Var, facVar2, b2));
                            }
                        }
                        i3++;
                    }
                }
            }
        }
    }

    public final boolean f1(boolean z) {
        mq7 mq7Var;
        nq7 nq7Var;
        if (rf6.a0 != z) {
            return false;
        }
        boolean z2 = this.R;
        nq7[] nq7VarArr = this.b;
        if (z2) {
            nq7Var = nq7VarArr[2];
        } else {
            tr1 tr1Var = this.x;
            if (tr1Var == null) {
                mq7Var = null;
                return qp8.B(mq7Var) && mq7Var.r3;
            }
            nq7Var = nq7VarArr[tr1Var.getCurrentPosition()];
        }
        mq7Var = nq7Var.h;
        if (qp8.B(mq7Var)) {
            return false;
        }
    }

    public final /* synthetic */ void g1(mq7 mq7Var) {
        this.s0 = null;
        if (this.b[1].h != mq7Var) {
            return;
        }
        mq7Var.j3.O(false);
        mq7Var.B0(0);
        mq7Var.setTranslationY(pm.M(12.0f));
        mq7Var.animate().alpha(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(t43.h).withEndAction(null).start();
        this.glassEngine.g();
    }

    public final void g2(nq7 nq7Var) {
        mq7 mq7Var = nq7Var.h;
        if (mq7Var != null) {
            mq7Var.j3.O(true);
        }
        if (nq7Var.h == null || !xr7.f(this.currentAccount)) {
            return;
        }
        byte b = 0;
        int i = 0;
        while (true) {
            nq7[] nq7VarArr = this.b;
            if (i >= nq7VarArr.length) {
                i = -1;
                break;
            } else if (nq7VarArr[i] == nq7Var) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            nq7Var.h.post(new qp7(this, i, b));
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
    public final void h1(int i, nq7 nq7Var, Context context, ArrayList arrayList) {
        boolean z;
        kc4 kc4Var;
        kc4 kc4Var2;
        kc4 kc4Var3;
        kc4 kc4Var4;
        int i2;
        HashSet hashSet;
        boolean z2;
        HashSet hashSet2;
        int i3;
        boolean z3;
        kc4 kc4Var5;
        String str;
        if (i == 2 && TextUtils.isEmpty(this.U)) {
            return;
        }
        joa n0 = n0(i);
        boolean z4 = n0 != null;
        HashMap hashMap = new HashMap();
        if (n0 != null) {
            ArrayList arrayList2 = (ArrayList) n0.i;
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                sq7 sq7Var = (sq7) obj;
                if (!sq7Var.j && (str = sq7Var.i) != null) {
                    hashMap.put(str, sq7Var);
                }
            }
        }
        fb4 fb4Var = new fb4();
        fb4Var.a = z4;
        fb4Var.c = npg.a[0];
        fb4Var.d = false;
        fb4Var.b = (byte) 4;
        boolean z5 = X0(nq7Var) && !b1(i);
        if (i == 1 && z5) {
            int b2 = b2();
            if (b2 == 0) {
                z = z4;
                kc4Var = null;
            } else {
                if (b2 == 1) {
                    kc4Var = new kc4("news_sources", "archive");
                    int max = Math.max(1, ir7.b(this.currentAccount));
                    kc4Var.c = rf6.G(max, "NewsSourcesArchive", Integer.valueOf(max));
                    gc4 gc4Var = new gc4(new rp7(this, (byte) 14), rf6.M0(2131747799, null), true);
                    ArrayList arrayList3 = kc4Var.l;
                    arrayList3.add(gc4Var);
                    arrayList3.add(new gc4(new rp7(this, (byte) 15), rf6.M0(2131747800, null), false));
                    z = z4;
                } else {
                    kc4 kc4Var6 = new kc4("news_sources", "folders");
                    kc4Var6.c = rf6.M0(2131747802, null);
                    ArrayList d = ir7.d(this.currentAccount);
                    boolean z6 = this.r0;
                    HashSet hashSet3 = this.o0;
                    if (!z6) {
                        this.r0 = true;
                        hashSet3.clear();
                        if (gg7.w1(this.currentAccount).d4.getBoolean("news_src_folders_answered", false)) {
                            hashSet3.addAll(new HashSet(ir7.e(this.currentAccount).b));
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
                        mf7 mf7Var = (mf7) obj2;
                        ArrayList arrayList4 = d;
                        int i6 = size2;
                        boolean z7 = z4;
                        kc4Var6.i.add(new ic4(mf7Var.b, String.valueOf(mf7Var.a), null));
                        if (hashSet3.contains(Integer.valueOf(mf7Var.a))) {
                            kc4Var6.j.add(String.valueOf(mf7Var.a));
                        }
                        d = arrayList4;
                        size2 = i6;
                        z4 = z7;
                    }
                    z = z4;
                    kc4Var6.k = new sp7(this, (byte) 4);
                    kc4Var = kc4Var6;
                }
                if (this.n0 != 0) {
                    kc4Var.m = new rp7(this, (byte) 16);
                }
            }
        } else {
            z = z4;
            kc4Var = null;
        }
        if (kc4Var != null) {
            arrayList.add(jc4.i(kc4Var));
        }
        if (!z5 || i == 2 || (gg7.w1(this.currentAccount).d4.getBoolean("news_pinch_done", false) && !this.C0)) {
            kc4Var2 = null;
        } else {
            boolean z8 = this.C0 ? this.D0 : this.Y.b > 0.5f;
            kc4Var2 = new kc4("news_pinch", "hint");
            kc4Var2.c = rf6.M0(z8 ? 2131747828 : 2131747827, null);
            kc4Var2.g = "pinch";
            kc4Var2.f = Boolean.valueOf(!z8);
            kc4Var2.e = new dq7(this, z8);
            kc4Var2.h = new rp7(this, (byte) 7);
            if (this.C0) {
                kc4Var2.m = new rp7(this, (byte) 8);
            }
        }
        if (kc4Var2 != null && this.E0 < 0) {
            this.E0 = this.X ? 1 : 2;
        }
        HashMap hashMap2 = i == 1 ? new HashMap() : null;
        HashSet hashSet5 = i == 0 ? new HashSet(new ArrayList(ir7.e(this.currentAccount).g)) : null;
        if (i == 0 && z5 && ((!gg7.w1(this.currentAccount).d4.getBoolean("news_tr_answered", false) || this.w0) && (this.w0 || getMessagesController().J3()))) {
            kc4Var4 = new kc4("news_translate", !this.v0 ? "ask" : "languages");
            if (this.v0) {
                kc4Var3 = kc4Var2;
                kc4Var4.c = rf6.M0(2131747793, null);
                o0(kc4Var4, this.currentAccount, this.x0);
                kc4Var4.k = new sp7(this, (byte) 3);
            } else {
                String l = xr7.l(this.currentAccount);
                String I0 = paf.I0(l);
                if (I0 != null) {
                    l = I0;
                }
                kc4Var4.c = rf6.a0(null, null, 2131747795, l);
                kc4Var3 = kc4Var2;
                gc4 gc4Var2 = new gc4(new rp7(this, (byte) 9), rf6.M0(2131747792, null), true);
                ArrayList arrayList5 = kc4Var4.l;
                arrayList5.add(gc4Var2);
                arrayList5.add(new gc4(new rp7(this, (byte) 10), rf6.M0(2131747796, null), false));
            }
            if (this.w0) {
                kc4Var4.m = new rp7(this, (byte) 11);
            }
        } else {
            kc4Var3 = kc4Var2;
            kc4Var4 = null;
        }
        ArrayList arrayList6 = nq7Var.a;
        int size3 = arrayList6.size();
        int i7 = 0;
        int i8 = 0;
        while (i8 < size3) {
            Object obj3 = arrayList6.get(i8);
            i8++;
            ArrayList arrayList7 = arrayList6;
            if (obj3 instanceof z77) {
                z77 z77Var = (z77) obj3;
                if (hashSet5 != null) {
                    i3 = size3;
                    if (hashSet5.contains(Long.valueOf(-z77.E0(z77Var.k)))) {
                        arrayList6 = arrayList7;
                        size3 = i3;
                    }
                } else {
                    i3 = size3;
                }
                if (kc4Var3 != null && i7 == this.E0) {
                    arrayList.add(jc4.i(kc4Var3));
                    kc4Var3 = null;
                }
                if (kc4Var4 != null && i7 == 3) {
                    arrayList.add(jc4.i(kc4Var4));
                    kc4Var4 = null;
                }
                if (hashMap2 != null) {
                    HashSet hashSet6 = this.s0;
                    fac facVar = z77Var.k;
                    if (hashSet6 == null) {
                        Boolean bool = (Boolean) hashMap2.get(Long.valueOf(z77.E0(facVar)));
                        if (bool == null) {
                            Long valueOf = Long.valueOf(z77.E0(z77Var.k));
                            hashSet2 = hashSet5;
                            kc4Var5 = kc4Var4;
                            z3 = z5;
                            Boolean valueOf2 = Boolean.valueOf(ir7.h(this.currentAccount, z77.E0(z77Var.k)));
                            hashMap2.put(valueOf, valueOf2);
                            bool = valueOf2;
                        } else {
                            hashSet2 = hashSet5;
                            kc4Var5 = kc4Var4;
                            z3 = z5;
                        }
                    } else if (hashSet6.contains(Long.valueOf(z77.E0(facVar)))) {
                        hashSet2 = hashSet5;
                        kc4Var5 = kc4Var4;
                        z3 = z5;
                    }
                    kc4Var4 = kc4Var5;
                }
                hashSet2 = hashSet5;
                kc4Var5 = kc4Var4;
                z3 = z5;
                ArrayList arrayList8 = (ArrayList) nq7Var.c.get(z77Var);
                int i9 = qb4.b;
                aff M = aff.M(qb4.class);
                M.H = z77Var;
                M.I = arrayList8 == null ? null : new ArrayList(arrayList8);
                M.d = z77Var.j1();
                M.C = z77.E0(z77Var.k);
                arrayList.add(M);
                i7++;
                sq7 sq7Var2 = (!z || hashMap.isEmpty()) ? null : (sq7) hashMap.get(M1(z77Var.k));
                if (sq7Var2 != null) {
                    int i10 = cb4.b;
                    aff M2 = aff.M(cb4.class);
                    M2.H = sq7Var2;
                    M2.I = fb4Var;
                    M2.d = (int) (-(sq7Var2.a + 1000));
                    arrayList.add(M2);
                }
                kc4Var4 = kc4Var5;
            } else {
                hashSet2 = hashSet5;
                i3 = size3;
                z3 = z5;
                ArrayList arrayList9 = this.c;
                if (!arrayList9.isEmpty()) {
                    ArrayList j = ir7.j(arrayList9);
                    sp7 sp7Var = new sp7(this, (byte) 2);
                    int i11 = hb4.b;
                    aff M3 = aff.M(hb4.class);
                    M3.H = new ib4(j, this.d, sp7Var);
                    arrayList.add(M3);
                } else if (this.r) {
                    arrayList.add(aff.e(-2, rf6.M0(2131745580, null)));
                }
            }
            arrayList6 = arrayList7;
            size3 = i3;
            hashSet5 = hashSet2;
            z5 = z3;
        }
        boolean z9 = z5;
        if (b1(i)) {
            if (nq7Var.r == null) {
                zm4 zm4Var = new zm4(context, this.resourceProvider);
                nq7Var.r = zm4Var;
                zm4Var.setViewType(39);
                z2 = false;
                nq7Var.r.setIsSingleCell(false);
            } else {
                z2 = false;
            }
            arrayList.add(aff.r(nq7Var.r, z2));
        } else if ((i == 2 || (!nq7Var.y && nq7Var.E)) && (nq7Var.t || !nq7Var.u)) {
            arrayList.add(aff.q(-10, 39));
        } else if (nq7Var.w) {
            ViewGroup viewGroup = nq7Var.q;
            if (viewGroup == null) {
                viewGroup = i == 2 ? H0(context) : F0(context, nq7Var.s);
                nq7Var.q = viewGroup;
            }
            arrayList.add(aff.r(viewGroup, true));
        } else {
            if (i == 1 && z9 && !nq7Var.t && nq7Var.u) {
                int size4 = arrayList.size();
                int i12 = 0;
                while (i12 < size4) {
                    Object obj4 = arrayList.get(i12);
                    i12++;
                    if (((aff) obj4).H instanceof z77) {
                    }
                }
                ViewGroup viewGroup2 = nq7Var.q;
                if (viewGroup2 == null) {
                    viewGroup2 = F0(context, nq7Var.s);
                    nq7Var.q = viewGroup2;
                }
                aff affVar = new aff(-1);
                affVar.c = viewGroup2;
                affVar.A = -2;
                arrayList.add(affVar);
            }
            if (!nq7Var.t && nq7Var.u) {
                if (!arrayList.isEmpty()) {
                    i2 = nq7Var.v ? 2 : 2;
                }
                if (nq7Var.q == null) {
                    nq7Var.q = i == i2 ? H0(context) : F0(context, nq7Var.s);
                }
                if (arrayList.isEmpty()) {
                    arrayList.add(aff.r(nq7Var.q, true));
                } else {
                    ((aff) c50.g(1, arrayList)).j = true;
                    ViewGroup viewGroup3 = nq7Var.q;
                    aff affVar2 = new aff(-1);
                    affVar2.c = viewGroup3;
                    affVar2.A = -2;
                    arrayList.add(affVar2);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            ((aff) c50.g(1, arrayList)).j = true;
        }
        if (i == 0) {
            HashSet hashSet7 = new HashSet();
            int size5 = arrayList.size();
            int i13 = 0;
            while (i13 < size5) {
                Object obj5 = arrayList.get(i13);
                i13++;
                Object obj6 = ((aff) obj5).H;
                if (obj6 instanceof z77) {
                    hashSet7.add(xr7.g(((z77) obj6).k));
                }
            }
            xr7 xr7Var = this.u0;
            HashSet hashSet8 = xr7Var.e;
            ArrayList arrayList10 = xr7Var.g;
            int i14 = xr7Var.a;
            String l2 = xr7.l(i14);
            ArrayList arrayList11 = xr7Var.i;
            for (int size6 = arrayList11.size() - 1; size6 >= 0; size6--) {
                fac facVar2 = (fac) arrayList11.get(size6);
                if (!hashSet7.contains(xr7.g(facVar2))) {
                    arrayList11.remove(size6);
                    hashSet8.remove(xr7.a(facVar2, l2));
                    int i15 = xr7Var.k;
                    String str2 = facVar2.message;
                    xr7Var.k = i15 - (str2 == null ? 0 : str2.length());
                }
            }
            if (arrayList11.isEmpty()) {
                xr7Var.k = 0;
                sr7 sr7Var = xr7Var.j;
                if (sr7Var != null) {
                    pm.r(sr7Var);
                    xr7Var.j = null;
                }
            }
            for (int size7 = arrayList10.size() - 1; size7 >= 0; size7--) {
                tr7 tr7Var = (tr7) arrayList10.get(size7);
                int i16 = 0;
                while (true) {
                    ArrayList arrayList12 = tr7Var.a;
                    hashSet = tr7Var.c;
                    if (i16 >= arrayList12.size()) {
                        break;
                    }
                    String str3 = tr7Var.b[i16];
                    if (hashSet.contains(str3) && !hashSet7.contains(xr7.g((fac) tr7Var.a.get(i16)))) {
                        hashSet.remove(str3);
                        hashSet8.remove(str3);
                    }
                    i16++;
                }
                if (hashSet.isEmpty()) {
                    tr7Var.e = true;
                    arrayList10.remove(size7);
                    ConnectionsManager.getInstance(i14).cancelRequest(tr7Var.d, true);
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
                String M0 = rf6.M0((i2 != 2 || i2 == 3) ? 2131747801 : 2131747825, null);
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
                yi8 yi8Var = this.L;
                if (z2) {
                    if (yi8Var.getVisibility() != 0) {
                        this.L.setAlpha(0.0f);
                        this.L.setScaleX(0.7f);
                        this.L.setScaleY(0.7f);
                        this.L.setTranslationY(pm.M(10.0f));
                    }
                    this.L.setVisibility(0);
                    this.L.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(t43.h).withEndAction(null).start();
                } else {
                    yi8Var.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(pm.M(10.0f)).setDuration(320L).setInterpolator(t43.h).withEndAction(new rp7(this, (byte) 17)).start();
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
            String M02 = rf6.M0((i22 != 2 || i22 == 3) ? 2131747801 : 2131747825, null);
            this.M.i(M02, z, true);
            this.M.c(size2, z);
            this.L.setContentDescription(M02 + ", " + size2);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.L.getLayoutParams();
            layoutParams2.bottomMargin = pm.M(72.0f) + this.K;
            this.L.setLayoutParams(layoutParams2);
        }
        int i4 = 0;
        while (true) {
            nq7[] nq7VarArr = this.b;
            if (i4 >= nq7VarArr.length) {
                return;
            }
            nq7 nq7Var = nq7VarArr[i4];
            if (nq7Var.h != null && nq7Var.h.getPaddingBottom() != (S0 = S0(i4))) {
                mq7 mq7Var = nq7Var.h;
                mq7Var.setPadding(0, mq7Var.getPaddingTop(), 0, S0);
                ViewGroup viewGroup = nq7Var.q;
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
    public final void i1(int i, nq7 nq7Var, aff affVar, View view, Float f, Float f2) {
        int i2 = 0;
        if (view instanceof gb4) {
            gb4 gb4Var = (gb4) view;
            float floatValue = f.floatValue();
            float floatValue2 = f2.floatValue();
            float f3 = gb4Var.T;
            db4 db4Var = gb4Var.V;
            float f4 = db4Var.i;
            db4 db4Var2 = gb4Var.W;
            float V1 = pm.V1(f4, db4Var2.i, f3);
            float V12 = pm.V1(db4Var.j, db4Var2.j, f3);
            RectF rectF = gb4Var.y;
            rectF.set(V1 - pm.M(8.0f), V12 - pm.M(16.0f), V1 + gb4Var.e0 + pm.M(8.0f), V12 + pm.M(16.0f));
            if (rectF.contains(floatValue, floatValue2)) {
                i2 = 1;
            } else if (f3 > 0.5f && gb4Var.N.b != 4) {
                gb4Var.e(rectF, f3);
                if (!rectF.contains(floatValue, floatValue2) && (!gb4Var.a() || gb4Var.N.b != 3 || !gb4Var.k0.contains(floatValue, floatValue2))) {
                    int i3 = 0;
                    while (true) {
                        RectF[] rectFArr = db4Var2.e;
                        if (i3 >= rectFArr.length) {
                            break;
                        }
                        gb4.l(f3, rectF, db4Var.e[i3], rectFArr[i3]);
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
                Z1(gb4Var);
                return;
            }
            if (i2 == 1) {
                lh5.V0(getParentActivity(), this, this.resourceProvider, null);
                return;
            }
            sq7 ad = gb4Var.getAd();
            if (ad != null) {
                F1(ad);
                return;
            }
            return;
        }
        Object obj = affVar.H;
        int i4 = -1;
        if (!(obj instanceof z77)) {
            int i5 = affVar.d;
            if (i5 == -1) {
                y1(i, nq7Var.z);
                return;
            } else {
                if (i5 == -2) {
                    x1();
                    return;
                }
                return;
            }
        }
        z77 z77Var = (z77) obj;
        xb4 xb4Var = view instanceof xb4 ? (xb4) view : null;
        if (xb4Var != null) {
            float floatValue3 = f.floatValue();
            float floatValue4 = f2.floatValue();
            ob4 ob4Var = xb4Var.O;
            if (xb4Var.h0 >= 1.0f && ob4Var.getVisibility() == 0 && floatValue4 >= ob4Var.getTop() && floatValue4 <= ob4Var.getBottom()) {
                float scrollX = (floatValue3 + ob4Var.getScrollX()) - xb4.n();
                int i6 = 0;
                while (true) {
                    int[] iArr = xb4Var.K0;
                    if (i6 >= iArr.length) {
                        break;
                    }
                    if (scrollX >= iArr[i6] && scrollX <= r11 + xb4Var.L0[i6]) {
                        i4 = i6;
                        break;
                    }
                    i6++;
                }
            }
        }
        if (i4 >= 0) {
            ArrayList arrayList = new ArrayList(xb4Var.getMedia());
            if (i4 >= arrayList.size() || getParentActivity() == null) {
                return;
            }
            String f5 = sc4.f((z77) arrayList.get(i4));
            z77 message = xb4Var.getMessage();
            vc4 M0 = f5 != null ? M0(i, message, "open_media", f5) : null;
            z77 z77Var2 = (z77) arrayList.get(0);
            PhotoViewer.q0().U1(null, this, null);
            if (!PhotoViewer.q0().o1(arrayList, i4, z77.E0(z77Var2.k), 0L, 0L, new eq7(this, i, message)) || M0 == null) {
                return;
            }
            w0(M0, true, null);
            return;
        }
        if (xb4Var != null && xb4Var.h0 > 0.5f && xb4Var.b0 && xb4Var.G0 > xb4Var.H0 && xb4Var.i0 < 1.0f) {
            if (xb4Var.getParent() instanceof View) {
                View view2 = (View) xb4Var.getParent();
                float showMoreBottom = xb4Var.getShowMoreBottom() + xb4Var.getY();
                if (showMoreBottom <= view2.getHeight() - view2.getPaddingBottom()) {
                }
            }
            String I1 = I1(i, z77Var);
            HashMap hashMap = this.a0;
            oq7 oq7Var = (oq7) hashMap.get(I1);
            if (oq7Var == null || oq7Var.b < 1.0f) {
                O1(M0(i, z77Var, "expand", null));
            }
            if (oq7Var == null) {
                oq7Var = new oq7(this, 0.0f, 0.0f);
                hashMap.put(I1, oq7Var);
            }
            oq7Var.a(1.0f);
            return;
        }
        Bundle bundle = new Bundle();
        long E0 = z77.E0(z77Var.k);
        bundle.putLong(E0 < 0 ? "chat_id" : "user_id", Math.abs(E0));
        bundle.putInt("message_id", z77Var.j1());
        bundle.putBoolean("from_news", true);
        if (getMessagesController().C(bundle, this, null, null)) {
            A0(i, z77Var);
            wu1 wu1Var = new wu1(bundle);
            wu1Var.Kb = z77Var;
            this.e0.b();
            K1(wu1Var, i, z77Var);
            presentFragment(wu1Var);
        }
    }

    public final void i2(boolean z) {
        woa woaVar = this.P;
        if (woaVar != null) {
            woaVar.setContentDescription(rf6.M0(this.X ? 2131747843 : 2131747840, null));
            d79 iconView = this.P.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.z0 == null) {
                a79 a79Var = new a79(R.raw.media_shrink, pm.M(24.0f), pm.M(24.0f));
                a79Var.N(iconView);
                a79Var.F(true);
                a79Var.h = true;
                a79Var.G(0);
                this.z0 = a79Var;
                a79 a79Var2 = new a79(R.raw.media_enlarge, pm.M(24.0f), pm.M(24.0f));
                a79Var2.N(iconView);
                a79Var2.F(true);
                a79Var2.h = true;
                a79Var2.G(0);
                this.A0 = a79Var2;
            }
            a79 a79Var3 = this.X ? this.A0 : this.z0;
            if (!z || (Build.VERSION.SDK_INT >= 26 && !ValueAnimator.areAnimatorsEnabled())) {
                a79Var3.stop();
                a79Var3.J(a79Var3.e[0] - 1, false, false);
                iconView.setImageDrawable(a79Var3);
            } else {
                this.z0.I(0);
                this.A0.I(0);
                iconView.setImageDrawable(a79Var3);
                a79Var3.start();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // gn6
    public final k45 j() {
        return getBaseSimpleGlass().e();
    }

    public final Boolean j1(final int i, aff affVar, View view) {
        final z77 z77Var;
        wx5 wx5Var;
        final int i2;
        Bundle bundle;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        int i3;
        final rq7 rq7Var = this;
        if (view instanceof gb4) {
            rq7Var.Z1((gb4) view);
            return Boolean.TRUE;
        }
        Object obj = affVar.H;
        if (!(obj instanceof z77) || !(view instanceof xb4)) {
            return Boolean.FALSE;
        }
        xb4 xb4Var = (xb4) view;
        final z77 z77Var2 = (z77) obj;
        ArrayList arrayList = (ArrayList) affVar.I;
        oq7 oq7Var = (oq7) rq7Var.Z.get(I1(i, z77Var2));
        if (oq7Var == null) {
            oq7Var = rq7Var.Y;
        }
        if (!oq7Var.b() && rq7Var.fragmentView != null) {
            final byte b = 1;
            final byte b2 = 0;
            boolean z = i != 1;
            if (arrayList == null || arrayList.isEmpty()) {
                arrayList = new ArrayList(Collections.singletonList(z77Var2));
            }
            final ArrayList arrayList2 = arrayList;
            if (rq7Var.e1(i, z77Var2)) {
                final wx5 K = wx5.K(rq7Var, xb4Var);
                if (z) {
                    final byte b3 = 0;
                    Runnable runnable = new Runnable(rq7Var) { // from class: wp7
                        public final /* synthetic */ rq7 b;

                        {
                            this.b = rq7Var;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            z77 z77Var3 = z77Var2;
                            int i4 = i;
                            wx5 wx5Var2 = K;
                            rq7 rq7Var2 = this.b;
                            rq7Var2.getClass();
                            switch (b4) {
                                case 0:
                                    wx5Var2.v();
                                    rq7Var2.V1(i4, z77Var3, true);
                                    break;
                                default:
                                    wx5Var2.B = true;
                                    wx5Var2.v();
                                    rq7Var2.V1(i4, z77Var3, false);
                                    break;
                            }
                        }
                    };
                    final byte b4 = 1;
                    rq7Var = this;
                    Runnable runnable2 = new Runnable(rq7Var) { // from class: wp7
                        public final /* synthetic */ rq7 b;

                        {
                            this.b = rq7Var;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b42 = b4;
                            z77 z77Var3 = z77Var2;
                            int i4 = i;
                            wx5 wx5Var2 = K;
                            rq7 rq7Var2 = this.b;
                            rq7Var2.getClass();
                            switch (b42) {
                                case 0:
                                    wx5Var2.v();
                                    rq7Var2.V1(i4, z77Var3, true);
                                    break;
                                default:
                                    wx5Var2.B = true;
                                    wx5Var2.v();
                                    rq7Var2.V1(i4, z77Var3, false);
                                    break;
                            }
                        }
                    };
                    wx5Var = K;
                    i2 = i;
                    z77Var = z77Var2;
                    wx5Var.q(rq7Var.N0(22, runnable, runnable2));
                    wx5Var.k();
                } else {
                    z77Var = z77Var2;
                    wx5Var = K;
                    i2 = i;
                }
                final String L0 = rq7Var.L0(i2, z77Var);
                if (L0 != null) {
                    boolean[] zArr = new boolean[1];
                    wx5Var.b(R.drawable.msg_block2, rf6.a0(null, null, zArr[0] ? 2131751280 : 2131751279, paf.H0(L0, zArr, null)), new Runnable(rq7Var) { // from class: xp7
                        public final /* synthetic */ rq7 b;

                        {
                            this.b = rq7Var;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b2;
                            String str = L0;
                            rq7 rq7Var2 = this.b;
                            switch (b5) {
                                case 0:
                                    rq7Var2.K0(str);
                                    break;
                                default:
                                    rq7Var2.K0(str);
                                    break;
                            }
                        }
                    }, false);
                    wx5Var.H();
                }
                final byte b5 = 0;
                wx5Var.b(R.drawable.msg_share, rf6.M0(2131744982, null), new Runnable(rq7Var) { // from class: yp7
                    public final /* synthetic */ rq7 b;

                    {
                        this.b = rq7Var;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b5) {
                            case 0:
                                this.b.Q0(i2, z77Var, arrayList2);
                                break;
                            default:
                                this.b.Q0(i2, z77Var, arrayList2);
                                break;
                        }
                    }
                }, false);
                int[] iArr = new int[2];
                rq7Var.fragmentView.getLocationInWindow(iArr);
                int R0 = rq7Var.R0() + iArr[1];
                int M = pm.M(72.0f) + ((rq7Var.fragmentView.getRootView().getHeight() - iArr[1]) - rq7Var.fragmentView.getHeight()) + rq7Var.K;
                float M2 = (r2 - pm.M(16.0f)) / xb4Var.getWidth();
                float M3 = pm.M(22.0f) / M2;
                wx5Var.Z(new kq7(M3, M2, rq7Var.getThemedColor(ave.X5)));
                wx5Var.C = pm.M(22.0f);
                wx5Var.y = true;
                wx5Var.z = true;
                wx5Var.D = 0.5f;
                wx5Var.l = (int) M3;
                wx5Var.k = 0;
                wx5Var.u = true;
                wx5Var.v = true;
                wx5Var.S = true;
                wx5Var.b0 = M2;
                wx5Var.c0 = true;
                wx5Var.a0 = true;
                wx5Var.W = R0;
                wx5Var.X = M;
                wx5Var.o0 = true;
                wx5Var.g0 = true;
                wx5Var.c0();
            } else if (rq7Var.getParentActivity() != null) {
                Point point = pm.q;
                if (point.x <= point.y) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("chat_id", -z77.E0(z77Var2.k));
                    bundle2.putInt("message_id", z77Var2.j1());
                    if (rq7Var.getMessagesController().C(bundle2, rq7Var, null, null)) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, rq7Var.resourceProvider, rq7Var.getParentActivity());
                        if (z) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.a(rq7Var.N0(12, new Runnable(rq7Var) { // from class: cq7
                                public final /* synthetic */ rq7 b;

                                {
                                    this.b = rq7Var;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b2;
                                    z77 z77Var3 = z77Var2;
                                    int i4 = i;
                                    rq7 rq7Var2 = this.b;
                                    switch (b6) {
                                        case 0:
                                            rq7Var2.finishPreviewFragment();
                                            rq7Var2.V1(i4, z77Var3, true);
                                            break;
                                        default:
                                            rq7Var2.finishPreviewFragment();
                                            rq7Var2.V1(i4, z77Var3, false);
                                            break;
                                    }
                                }
                            }, new Runnable(rq7Var) { // from class: cq7
                                public final /* synthetic */ rq7 b;

                                {
                                    this.b = rq7Var;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b;
                                    z77 z77Var3 = z77Var2;
                                    int i4 = i;
                                    rq7 rq7Var2 = this.b;
                                    switch (b6) {
                                        case 0:
                                            rq7Var2.finishPreviewFragment();
                                            rq7Var2.V1(i4, z77Var3, true);
                                            break;
                                        default:
                                            rq7Var2.finishPreviewFragment();
                                            rq7Var2.V1(i4, z77Var3, false);
                                            break;
                                    }
                                }
                            }), g2i.o(-1, 64));
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new l8(rq7Var.getParentActivity(), rq7Var.resourceProvider), g2i.o(-1, 8));
                        }
                        final String L02 = rq7Var.L0(i, z77Var2);
                        if (L02 != null) {
                            boolean z2 = !z;
                            boolean[] zArr2 = new boolean[1];
                            String a0 = rf6.a0(null, null, zArr2[0] ? 2131751280 : 2131751279, paf.H0(L02, zArr2, null));
                            Runnable runnable3 = new Runnable(rq7Var) { // from class: xp7
                                public final /* synthetic */ rq7 b;

                                {
                                    this.b = rq7Var;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b;
                                    String str = L02;
                                    rq7 rq7Var2 = this.b;
                                    switch (b52) {
                                        case 0:
                                            rq7Var2.K0(str);
                                            break;
                                        default:
                                            rq7Var2.K0(str);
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
                        L1(actionBarPopupWindow$ActionBarPopupWindowLayout3, !z && L02 == null, true, R.drawable.msg_share, rf6.M0(i3, null), new Runnable(this) { // from class: yp7
                            public final /* synthetic */ rq7 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                switch (b6) {
                                    case 0:
                                        this.b.Q0(i, z77Var2, arrayList2);
                                        break;
                                    default:
                                        this.b.Q0(i, z77Var2, arrayList2);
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
                                wbVar.setForeground(new ColorDrawable(en2.p(getThemedColor(ave.X5), 100)));
                                this.I0.setImportantForAccessibility(2);
                                this.I0.setOnClickListener(new pp7(this, (byte) 1));
                                ((FrameLayout) this.fragmentView).addView(this.I0, g2i.c(-1.0f, -1));
                            }
                            int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
                            int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
                            Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                            createBitmap.eraseColor(getThemedColor(ave.X5));
                            Canvas canvas = new Canvas(createBitmap);
                            canvas.scale(0.11111111f, 0.11111111f);
                            this.I0.setVisibility(8);
                            this.fragmentView.draw(canvas);
                            Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / ws7.J2));
                            this.I0.setBackground(new BitmapDrawable(getParentActivity().getResources(), createBitmap));
                            this.I0.setAlpha(0.0f);
                            this.I0.setVisibility(0);
                            this.I0.bringToFront();
                            X1(false);
                        }
                        A0(i, z77Var2);
                        wu1 wu1Var = new wu1(bundle);
                        if (presentFragmentAsPreviewWithMenu(wu1Var, actionBarPopupWindow$ActionBarPopupWindowLayout3)) {
                            wu1Var.sa = true;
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
        nq7[] nq7VarArr = this.b;
        nq7 nq7Var = nq7VarArr[i];
        if (nq7Var.l == null) {
            return;
        }
        if (!this.Q) {
            boolean z3 = nq7Var.H;
            if (i == 0) {
                if (z3) {
                    str = rf6.M0(2131747832, null);
                }
            } else if (z3) {
                str = rf6.M0(2131747832, null);
            } else if (nq7Var.h != null) {
                nq7 nq7Var2 = nq7VarArr[1];
                mq7 mq7Var = nq7Var2.h;
                int i2 = -1;
                if (mq7Var != null && mq7Var.getChildCount() != 0) {
                    int round = Math.round(T0(1));
                    for (int i3 = 0; i3 < nq7Var2.h.getChildCount(); i3++) {
                        View childAt = nq7Var2.h.getChildAt(i3);
                        nq7Var2.h.getClass();
                        int U = RecyclerView.U(childAt);
                        if (U >= 0 && childAt.getBottom() > pm.M(1.0f) + round && (i2 < 0 || U < i2)) {
                            i2 = U;
                        }
                    }
                }
                if (i2 > 0) {
                    int i4 = 0;
                    for (int i5 = 0; i5 < i2; i5++) {
                        aff G = nq7Var.h.j3.G(i5);
                        if (G != null) {
                            Object obj = G.H;
                            if (obj instanceof z77) {
                                fac facVar = ((z77) obj).k;
                                if (nq7Var.J != null) {
                                    zxb zxbVar = new zxb();
                                    zxbVar.date = facVar.date;
                                    zxbVar.id = facVar.id;
                                    if (!d1(zxbVar, nq7Var.J)) {
                                    }
                                    i4++;
                                } else {
                                    if (!nq7Var.f.contains(M1(facVar))) {
                                    }
                                    i4++;
                                }
                            }
                        }
                    }
                    if (i4 > 0) {
                        str = rf6.a0(null, null, 2131747831, Integer.valueOf(i4));
                    }
                }
            }
            z2 = str != null;
            if (z2) {
                TextView textView = nq7Var.o;
                if (textView != null && !TextUtils.equals(textView.getText(), str)) {
                    nq7Var.o.setText(str);
                    pq7 pq7Var = nq7Var.l;
                    if (pq7Var.isInLayout()) {
                        pq7Var.post(new pt6(pq7Var, (byte) 22));
                    }
                }
                nq7Var.l.setContentDescription(str);
            }
            bool = nq7Var.p;
            if (bool == null && bool.booleanValue() == z2) {
                return;
            }
            nq7Var.p = Boolean.valueOf(z2);
            nq7Var.l.animate().cancel();
            pq7 pq7Var2 = nq7Var.l;
            if (z) {
                pq7Var2.setAlpha(z2 ? 1.0f : 0.0f);
                nq7Var.l.setScaleX(z2 ? 1.0f : 0.7f);
                nq7Var.l.setScaleY(z2 ? 1.0f : 0.7f);
                nq7Var.l.setTranslationY(z2 ? 0.0f : -pm.M(10.0f));
                nq7Var.l.setVisibility(z2 ? 0 : 4);
                return;
            }
            if (!z2) {
                pq7Var2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(-pm.M(10.0f)).setDuration(320L).setInterpolator(t43.h).withEndAction(new pt6(nq7Var, (byte) 24)).start();
                return;
            }
            if (pq7Var2.getVisibility() != 0) {
                nq7Var.l.setAlpha(0.0f);
                nq7Var.l.setScaleX(0.7f);
                nq7Var.l.setScaleY(0.7f);
                nq7Var.l.setTranslationY(-pm.M(10.0f));
            }
            nq7Var.l.setVisibility(0);
            nq7Var.l.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(t43.h).withEndAction(null).start();
            return;
        }
        str = null;
        if (str != null) {
        }
        if (z2) {
        }
        bool = nq7Var.p;
        if (bool == null) {
        }
        nq7Var.p = Boolean.valueOf(z2);
        nq7Var.l.animate().cancel();
        pq7 pq7Var22 = nq7Var.l;
        if (z) {
        }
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
            j6e j6eVar = new j6e();
            j6eVar.category_ids.addAll(hashSet);
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(j6eVar, new pa7(this, j6eVar, (byte) 4)), this.classGuid);
            return;
        }
        if (this.n0 == 0) {
            if (this.s0 == null) {
                this.s0 = c2();
            }
            HashSet hashSet2 = new HashSet();
            ArrayList d = ir7.d(this.currentAccount);
            int size = d.size();
            int i = 0;
            while (i < size) {
                Object obj = d.get(i);
                i++;
                hashSet2.add(Integer.valueOf(((mf7) obj).a));
            }
            HashSet hashSet3 = new HashSet(this.o0);
            hashSet3.retainAll(hashSet2);
            ir7.n(this.currentAccount, hashSet2, hashSet3);
            this.n0 = (byte) 2;
            g2(this.b[1]);
            h2(true);
            ir7.l(this.currentAccount, new sp7(this, b));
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
    public final /* synthetic */ void l1(TLObject tLObject, nq7 nq7Var) {
        int i;
        int i2;
        ArrayList arrayList;
        boolean z;
        mq7 mq7Var;
        if (this.h) {
            return;
        }
        if (tLObject instanceof tid) {
            ir7.a(this.currentAccount, ir7.p((tid) tLObject));
        }
        nq7Var.F = false;
        ArrayList arrayList2 = nq7Var.a;
        if (nq7Var.t && nq7Var.y) {
            return;
        }
        boolean X0 = X0(nq7Var);
        if (X0 && (mq7Var = nq7Var.h) != null) {
            if (mq7Var.getChildCount() > 0) {
                i = nq7Var.h.i3.K0();
                View m = i >= 0 ? nq7Var.h.i3.m(i) : null;
                if (m != null) {
                    i2 = m.getTop() - nq7Var.h.getPaddingTop();
                }
            } else {
                i = 0;
                i2 = 0;
            }
            if (tLObject instanceof uid) {
                return;
            }
            uid uidVar = (uid) tLObject;
            x0(uidVar.users, uidVar.chats);
            zxb zxbVar = uidVar.read_max_position;
            if (zxbVar != null && d1(zxbVar, nq7Var.J)) {
                nq7Var.J = uidVar.read_max_position;
            }
            ArrayList<fac> arrayList3 = uidVar.messages;
            int size = arrayList3.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    arrayList = arrayList2;
                    z = false;
                    break;
                }
                fac facVar = arrayList3.get(i3);
                i3++;
                fac facVar2 = facVar;
                if (facVar2 == null || facVar2.peer_id == null) {
                    arrayList = arrayList2;
                } else {
                    HashSet hashSet = nq7Var.b;
                    StringBuilder sb = new StringBuilder();
                    arrayList = arrayList2;
                    sb.append(z77.E0(facVar2));
                    sb.append(":");
                    sb.append(facVar2.id);
                    if (hashSet.contains(sb.toString())) {
                        z = true;
                        break;
                    }
                }
                arrayList2 = arrayList;
            }
            if (X0 && !z && uidVar.messages.size() >= 30) {
                nq7Var.H = true;
                j2(1, true);
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList<fac> arrayList5 = uidVar.messages;
            int size2 = arrayList5.size();
            int i4 = 0;
            int i5 = 0;
            while (i5 < size2) {
                fac facVar3 = arrayList5.get(i5);
                i5++;
                fac facVar4 = facVar3;
                int size3 = arrayList.size();
                if (p0(nq7Var, facVar4, i4)) {
                    if (arrayList.size() > size3) {
                        i4++;
                    }
                    arrayList4.add(M1(facVar4));
                }
            }
            if (i4 <= 0) {
                j2(1, true);
                return;
            }
            if (X0 && nq7Var.J == null) {
                nq7Var.f.addAll(arrayList4);
            }
            f2(nq7Var);
            Q1(1);
            mq7 mq7Var2 = nq7Var.h;
            if (mq7Var2 != null) {
                mq7Var2.j3.O(false);
                if (X0 && i >= 0) {
                    nq7Var.h.i3.g1(i + i4, i2);
                }
                nq7Var.h.post(new rp7(this, (byte) 3));
                return;
            }
            return;
        }
        i = -1;
        i2 = 0;
        if (tLObject instanceof uid) {
        }
    }

    public final void l2(int i) {
        nq7 nq7Var;
        String str;
        nq7 nq7Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        mq7 mq7Var = nq7Var2.h;
        int i2 = 0;
        while (mq7Var != null && i2 < mq7Var.getChildCount()) {
            View childAt = mq7Var.getChildAt(i2);
            if (childAt instanceof xb4) {
                xb4 xb4Var = (xb4) childAt;
                if (xb4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    z77 message = xb4Var.getMessage();
                    float y = childAt.getY() + mq7Var.getTranslationY();
                    tc4 tc4Var = (tc4) nq7Var2.d.get(M1(message.k));
                    long E0 = z77.E0(message.k);
                    Integer num = (Integer) nq7Var2.e.get(M1(message.k));
                    int intValue = num != null ? num.intValue() : message.j1();
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = mq7Var.getPaddingTop();
                    nq7Var = nq7Var2;
                    float height2 = mq7Var.getHeight() - Math.max(mq7Var.getPaddingBottom(), this.S);
                    if (tc4Var == null) {
                        tc4Var = K0;
                    }
                    z77 message2 = xb4Var.getMessage();
                    if (e1(i, message2)) {
                        oq7 oq7Var = (oq7) this.a0.get(I1(i, message2));
                        str = (!xb4Var.b0 || xb4Var.G0 <= xb4Var.H0 || (oq7Var != null && oq7Var.b >= 1.0f)) ? "whole" : "cut";
                    } else {
                        str = "card";
                    }
                    uc4 a = twh.a(E0, intValue, j, y, height, paddingTop, height2, new tc4(tc4Var.a, tc4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    nq7Var2 = nq7Var;
                }
            }
            nq7Var = nq7Var2;
            i2++;
            nq7Var2 = nq7Var;
        }
        ((ad4) this.c0[i].c).d(arrayList);
    }

    public final void m1(TLObject tLObject) {
        if (this.h) {
            return;
        }
        this.n = false;
        boolean z = tLObject instanceof ajd;
        nq7[] nq7VarArr = this.b;
        if (!z) {
            this.r = true;
            g2(nq7VarArr[0]);
            return;
        }
        ajd ajdVar = (ajd) tLObject;
        int i = this.currentAccount;
        ir7 e = ir7.e(i);
        e.i = true;
        e.h = ajdVar;
        e.r(i);
        ArrayList arrayList = this.c;
        arrayList.clear();
        arrayList.addAll(ajdVar.categories);
        if (!this.f) {
            HashSet hashSet = this.d;
            HashSet hashSet2 = this.e;
            if (hashSet.equals(hashSet2)) {
                hashSet.clear();
                hashSet.addAll(ajdVar.selected);
                hashSet2.clear();
                hashSet2.addAll(ajdVar.selected);
            }
        }
        h2(false);
        g2(nq7VarArr[0]);
    }

    public final void m2() {
        tr1 tr1Var;
        if (this.H == null || (tr1Var = this.x) == null || this.simpleActionBar == null) {
            return;
        }
        int currentPosition = tr1Var.getCurrentPosition();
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
        fq7 fq7Var = this.y;
        if (fq7Var != null) {
            fq7Var.setAlpha(f2);
        }
        voa voaVar = this.W;
        if (voaVar != null) {
            voaVar.setAlpha(f2);
            this.W.setVisibility(f2 > 0.0f ? 0 : 4);
            poa poaVar = this.simpleActionBar;
            if (poaVar != null) {
                poaVar.setMenuPillAlpha(f2);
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

    public final joa n0(int i) {
        if (i < 0) {
            return null;
        }
        joa[] joaVarArr = this.y0;
        if (i >= joaVarArr.length) {
            return null;
        }
        if (joaVarArr[i] == null) {
            joaVarArr[i] = new joa(this.currentAccount, i == 0);
        }
        return joaVarArr[i];
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x01e8, code lost:
    
        r1 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n1(TLObject tLObject, nq7 nq7Var, int i, boolean z, String str, boolean z2) {
        boolean z3;
        int i2;
        int i3;
        int i4;
        byte b;
        boolean z4;
        mq7 mq7Var;
        gq7 gq7Var;
        mq7 mq7Var2;
        mq7 mq7Var3;
        ArrayList<vxb> arrayList;
        int i5;
        fac facVar;
        if (this.h) {
            return;
        }
        if (tLObject instanceof tid) {
            ir7.a(this.currentAccount, ir7.p((tid) tLObject));
        }
        boolean z5 = false;
        nq7Var.t = false;
        if (nq7Var.x) {
            nq7Var.x = false;
            y1(i, true);
            return;
        }
        if (nq7Var.B) {
            nq7Var.A |= z;
            y1(i, false);
            return;
        }
        if (i == 2 && !str.equals(this.U)) {
            if (TextUtils.isEmpty(this.U) || this.V != null) {
                g2(nq7Var);
                return;
            } else {
                y1(i, true);
                return;
            }
        }
        boolean z6 = z2 || !nq7Var.u;
        nq7Var.u = true;
        nq7Var.y = false;
        if (z2 && ((tLObject instanceof wid) || (tLObject instanceof uid))) {
            C0(i);
        }
        int i6 = -1;
        if (tLObject instanceof wid) {
            wid widVar = (wid) tLObject;
            Long valueOf = (widVar.flags & 1) != 0 ? Long.valueOf(widVar.recommendation_id) : null;
            x0(widVar.users, widVar.chats);
            i2 = widVar.items.size();
            ArrayList<vxb> arrayList2 = widVar.items;
            int size = arrayList2.size();
            int i7 = 0;
            i3 = 0;
            int i8 = 0;
            while (i8 < size) {
                vxb vxbVar = arrayList2.get(i8);
                i8++;
                vxb vxbVar2 = vxbVar;
                if (vxbVar2 instanceof xxb) {
                    xxb xxbVar = (xxb) vxbVar2;
                    i7++;
                    v0(nq7Var, Collections.singletonList(xxbVar.message), new tc4(valueOf, i7, "preview"));
                    if (p0(nq7Var, xxbVar.message, i6)) {
                        i3++;
                    }
                } else if (vxbVar2 instanceof yxb) {
                    ArrayList<fac> arrayList3 = ((yxb) vxbVar2).messages;
                    if (arrayList3 != null) {
                        i7++;
                        v0(nq7Var, arrayList3, new tc4(valueOf, i7, "preview"));
                    }
                    if (arrayList3 == null || arrayList3.isEmpty()) {
                        i5 = -1;
                        facVar = null;
                    } else {
                        int size2 = arrayList3.size();
                        int i9 = 0;
                        while (true) {
                            if (i9 >= size2) {
                                facVar = arrayList3.get(0);
                                break;
                            }
                            fac facVar2 = arrayList3.get(i9);
                            i9++;
                            facVar = facVar2;
                            if (facVar != null && !TextUtils.isEmpty(facVar.message)) {
                                break;
                            }
                        }
                        i5 = -1;
                    }
                    if (p0(nq7Var, facVar, i5)) {
                        i3++;
                    }
                    if (arrayList3 != null) {
                        int size3 = arrayList3.size();
                        int i10 = 0;
                        while (i10 < size3) {
                            fac facVar3 = arrayList3.get(i10);
                            i10++;
                            fac facVar4 = facVar3;
                            ArrayList<vxb> arrayList4 = arrayList2;
                            if (facVar4 != facVar) {
                                p0(nq7Var, facVar4, -1);
                            }
                            arrayList2 = arrayList4;
                        }
                    }
                } else {
                    arrayList = arrayList2;
                    if ((vxbVar2 instanceof wxb) && i == 0 && !this.s && !W0(nq7Var)) {
                        nq7Var.a.add(vxbVar2);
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
        } else if (tLObject instanceof uid) {
            uid uidVar = (uid) tLObject;
            x0(uidVar.users, uidVar.chats);
            zxb zxbVar = uidVar.read_max_position;
            if (zxbVar != null && d1(zxbVar, nq7Var.J)) {
                nq7Var.J = uidVar.read_max_position;
            }
            i2 = uidVar.messages.size();
            ArrayList<fac> arrayList5 = uidVar.messages;
            int size4 = arrayList5.size();
            int i11 = 0;
            i3 = 0;
            while (i11 < size4) {
                fac facVar5 = arrayList5.get(i11);
                i11++;
                if (p0(nq7Var, facVar5, -1)) {
                    i3++;
                }
            }
            zxb zxbVar2 = uidVar.min_position;
            if (zxbVar2 != null) {
                nq7Var.I = zxbVar2;
            } else if (!uidVar.messages.isEmpty()) {
                fac facVar6 = (fac) c50.g(1, uidVar.messages);
                zxb zxbVar3 = new zxb();
                nq7Var.I = zxbVar3;
                zxbVar3.date = facVar6.date;
                zxbVar3.peer = facVar6.peer_id;
                zxbVar3.id = facVar6.id;
            }
            z3 = false;
        } else {
            if (!(tLObject instanceof vid)) {
                nq7Var.w = true;
                nq7Var.A = z;
                if (nq7Var.C) {
                    nq7Var.H = true;
                }
            }
            z3 = false;
            i2 = 0;
            i3 = 0;
        }
        nq7Var.C = z3;
        if (!nq7Var.w) {
            if (i != 2) {
                if (i == 0) {
                }
                nq7Var.v = r1;
                if (i != 0 || i == 1) {
                    Q1(i);
                }
            }
            boolean z7 = true;
            nq7Var.v = z7;
            if (i != 0) {
            }
            Q1(i);
        }
        boolean z8 = z6 & ((nq7Var.w || nq7Var.h == null) ? false : true);
        if (z8) {
            i4 = 0;
            nq7Var.h.j3.O(false);
        } else {
            i4 = 0;
            g2(nq7Var);
        }
        if (z2 && !nq7Var.w && (mq7Var3 = nq7Var.h) != null) {
            mq7Var3.B0(i4);
        }
        if (i == 0 && !nq7Var.w && (z2 || z8)) {
            this.i0 = System.currentTimeMillis();
            gg7.w1(this.currentAccount).d4.edit().putLong("news_for_you_viewed", this.i0).remove("news_for_you_post").apply();
        }
        if (z8 && (mq7Var2 = nq7Var.h) != null) {
            mq7Var2.getViewTreeObserver().addOnPreDrawListener(new jb(mq7Var2, (byte) 6));
            mq7Var2.invalidate();
        }
        if (!z2 || (gq7Var = nq7Var.j) == null) {
            b = 0;
        } else {
            b = 0;
            gq7Var.setRefreshing(false);
        }
        if (i == 1 && (mq7Var = nq7Var.h) != null) {
            mq7Var.post(new bq7(this, nq7Var, b));
        }
        if (i == 0) {
            if (z2 && !this.f && !W0(nq7Var)) {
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
            y0(i);
        }
        mq7 mq7Var4 = nq7Var.h;
        if (mq7Var4 != null) {
            mq7Var4.post(new qp7(this, i, (byte) 3));
        }
    }

    public final void o1(nq7 nq7Var, int i, ri7 ri7Var) {
        if (this.h) {
            return;
        }
        nq7Var.D = false;
        nq7Var.E = true;
        if (ri7Var != null) {
            ArrayList arrayList = ri7Var.c;
            ArrayList arrayList2 = ri7Var.b;
            ArrayList arrayList3 = ri7Var.a;
            if (!arrayList2.isEmpty()) {
                getMessagesController().o4(arrayList2, true);
            }
            if (!arrayList.isEmpty()) {
                getMessagesController().h4(arrayList, true);
            }
            if (i == 0 && this.i0 == 0) {
                this.i0 = ri7Var.f;
            }
            boolean z = i == 0 && !arrayList3.isEmpty() && Math.max(0L, System.currentTimeMillis() - this.i0) >= 3600000;
            if (z && !nq7Var.u) {
                nq7Var.A = true;
            }
            if (nq7Var.a.isEmpty() && !arrayList3.isEmpty() && !z) {
                int size = arrayList3.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList3.get(i2);
                    i2++;
                    p0(nq7Var, (fac) obj, -1);
                }
                nq7Var.I = ri7Var.d;
                nq7Var.J = ri7Var.e;
                nq7Var.u = true;
                mq7 mq7Var = nq7Var.h;
                if (mq7Var != null) {
                    mq7Var.j3.O(false);
                    if (i == 0) {
                        mq7 mq7Var2 = this.b[0].h;
                        String string = gg7.w1(this.currentAccount).d4.getString("news_for_you_post", null);
                        if (mq7Var2 != null) {
                            kgf kgfVar = mq7Var2.j3;
                            if (string != null) {
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= kgfVar.H.size()) {
                                        break;
                                    }
                                    aff G = kgfVar.G(i3);
                                    if (G != null) {
                                        Object obj2 = G.H;
                                        if ((obj2 instanceof z77) && string.equals(M1(((z77) obj2).k))) {
                                            mq7Var2.i3.g1(i3, gg7.w1(this.currentAccount).d4.getInt("news_for_you_offset", 0));
                                            break;
                                        }
                                    }
                                    i3++;
                                }
                            }
                        }
                    }
                    nq7Var.h.post(new qp7(this, i, (byte) 4));
                }
                A1(i);
                return;
            }
        }
        if (!nq7Var.u) {
            y1(i, false);
        } else if (nq7Var.G) {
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
        D0();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        fo5 fo5Var = this.parentLayout;
        if (fo5Var == null || !((ActionBarLayout) fo5Var).w()) {
            a1();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        int i = 0;
        if (!super.onFragmentCreate()) {
            return false;
        }
        getNotificationCenter().b(this, ws7.Q);
        byte b = 1;
        getNotificationCenter().b(this, 1);
        getNotificationCenter().b(this, ws7.R);
        getNotificationCenter().b(this, ws7.S);
        getNotificationCenter().b(this, ws7.W3);
        this.t0 = getMessagesController().J3();
        getNotificationCenter().b(this, ws7.r);
        w1();
        this.k0 = ir7.e(this.currentAccount).c ? 1 : 0;
        int i2 = this.currentAccount;
        ConnectionsManager.getInstance(i2).sendRequest(new ewd((byte) 23), new kx0(i2, (byte) 3));
        this.i0 = gg7.w1(this.currentAccount).d4.getLong("news_for_you_viewed", 0L);
        while (true) {
            mo6[] mo6VarArr = this.c0;
            if (i >= mo6VarArr.length) {
                break;
            }
            mo6VarArr[i] = new mo6(this.currentAccount, i == 2 ? "search" : i == 1 ? "added" : "feed");
            i++;
        }
        pm.i3(this.d0, 100L);
        String i3 = sc4.i(this.currentAccount);
        if (i3 != null) {
            sc4.e.postRunnable(new av2(i3, b));
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        HashMap hashMap = this.G0;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            getFileLoader().f(((qq7) it.next()).b);
        }
        hashMap.clear();
        a1();
        this.h = true;
        pm.r(this.d0);
        cd4 cd4Var = this.e0;
        cd4Var.e &= cd4Var.d;
        cd4Var.b();
        for (mo6 mo6Var : this.c0) {
            ((ad4) mo6Var.c).b(false);
            mo6Var.q();
        }
        ata ataVar = this.Y.c;
        if (ataVar != null) {
            ataVar.d();
        }
        Iterator it2 = this.Z.values().iterator();
        while (it2.hasNext()) {
            ata ataVar2 = ((oq7) it2.next()).c;
            if (ataVar2 != null) {
                ataVar2.d();
            }
        }
        Iterator it3 = this.a0.values().iterator();
        while (it3.hasNext()) {
            ata ataVar3 = ((oq7) it3.next()).c;
            if (ataVar3 != null) {
                ataVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.j1.d.remove(this);
        }
        rp7 rp7Var = this.V;
        if (rp7Var != null) {
            pm.r(rp7Var);
        }
        getNotificationCenter().n(this, ws7.Q);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, ws7.R);
        getNotificationCenter().n(this, ws7.S);
        getNotificationCenter().n(this, ws7.W3);
        getNotificationCenter().n(this, ws7.r);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (nq7 nq7Var : this.b) {
            bq7 bq7Var = nq7Var.K;
            if (bq7Var != null) {
                pm.r(bq7Var);
                nq7Var.K.run();
            }
            nq7Var.h = null;
            nq7Var.i = null;
            nq7Var.j = null;
            nq7Var.k = null;
            nq7Var.l = null;
            nq7Var.m = null;
            nq7Var.n = null;
            nq7Var.o = null;
            nq7Var.p = null;
            nq7Var.q = null;
            nq7Var.r = null;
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
        tr1 tr1Var;
        super.onResume();
        fo5 fo5Var = this.parentLayout;
        if (fo5Var == null || !((ActionBarLayout) fo5Var).w()) {
            a1();
        }
        B0();
        if (!this.g0 || (tr1Var = this.x) == null) {
            return;
        }
        A1(tr1Var.getCurrentPosition());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            g45 g45Var = this.a;
            if (g45Var != null) {
                g45Var.a(getThemedColor(ave.X5));
            }
            xk3 xk3Var = this.H;
            if (xk3Var != null) {
                xk3Var.updateColors();
            }
            getThemedColor(ave.h6);
            for (int i = 0; i < 2; i++) {
                nq7 nq7Var = this.b[i];
                int i2 = ave.Bi;
                int themedColor = getThemedColor(i2);
                TextView textView = nq7Var.o;
                if (textView != null) {
                    textView.setTextColor(themedColor);
                }
                ImageView imageView = nq7Var.n;
                if (imageView != null) {
                    imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                }
                LinearLayout linearLayout = nq7Var.m;
                if (linearLayout != null) {
                    int M = pm.M(19.0f);
                    int themedColor2 = getThemedColor(ave.xi);
                    int q1 = ave.q1(0.18f, getThemedColor(i2));
                    linearLayout.setBackground(ave.h0(M, M, M, M, themedColor2, q1, q1));
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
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

    public final boolean p0(nq7 nq7Var, fac facVar, int i) {
        int i2 = 0;
        if (facVar != null && !(facVar instanceof uhc) && facVar.peer_id != null) {
            String str = z77.E0(facVar) + ":" + facVar.id;
            HashSet hashSet = nq7Var.b;
            ArrayList arrayList = nq7Var.a;
            if (hashSet.add(str)) {
                z77 z77Var = new z77(this.currentAccount, facVar, false, false);
                if (nq7Var == this.b[2]) {
                    z77Var.a6(this.U, true);
                }
                HashMap hashMap = nq7Var.e;
                String M1 = M1(facVar);
                int i3 = facVar.id;
                Integer num = (Integer) hashMap.get(M1);
                if (num == null || i3 < num.intValue()) {
                    hashMap.put(M1, Integer.valueOf(i3));
                }
                if (facVar.grouped_id != 0) {
                    long E0 = z77.E0(z77Var.k);
                    long j = z77Var.k.grouped_id;
                    while (true) {
                        IdentityHashMap identityHashMap = nq7Var.c;
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        if (obj instanceof z77) {
                            z77 z77Var2 = (z77) obj;
                            fac facVar2 = z77Var2.k;
                            if (facVar2.grouped_id == j && z77.E0(facVar2) == E0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(z77Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = zo6.t(z77Var2);
                                }
                                arrayList2.add(z77Var);
                                Collections.sort(arrayList2, new eh7((byte) 5));
                                if (!TextUtils.isEmpty(z77Var2.k.message) || TextUtils.isEmpty(z77Var.k.message)) {
                                    z77Var = z77Var2;
                                } else {
                                    identityHashMap.remove(z77Var2);
                                    arrayList.set(i2, z77Var);
                                }
                                identityHashMap.put(z77Var, arrayList2);
                                return true;
                            }
                        }
                        i2++;
                    }
                }
                if (i < 0) {
                    arrayList.add(z77Var);
                    return true;
                }
                arrayList.add(i, z77Var);
                return true;
            }
        }
        return false;
    }

    public final /* synthetic */ yb4 p1(Context context, boolean z) {
        return new yb4(this.resourceProvider, context, !z);
    }

    @Override // nag
    public final void q(qbg qbgVar) {
        int i = qbgVar.a.f(8).d;
        if (this.S == i) {
            return;
        }
        this.S = i;
        h2(false);
    }

    public final void q1(TLObject tLObject, j6e j6eVar) {
        if (this.h) {
            return;
        }
        this.f = false;
        if (loa.d(flb.b, tLObject)) {
            HashSet hashSet = this.e;
            hashSet.clear();
            hashSet.addAll(j6eVar.category_ids);
            int i = this.currentAccount;
            ArrayList<Integer> arrayList = j6eVar.category_ids;
            ajd f = ir7.f(i);
            if (f != null) {
                f.selected = new ArrayList<>(arrayList);
                ir7.e(i).r(i);
            }
            this.s = true;
            nq7[] nq7VarArr = this.b;
            for (int size = nq7VarArr[0].a.size() - 1; size >= 0; size--) {
                if (nq7VarArr[0].a.get(size) instanceof wxb) {
                    nq7VarArr[0].a.remove(size);
                }
            }
            g2(nq7VarArr[0]);
            c41 Q = j41.b0(this).Q(R.raw.contact_check, 36, rf6.M0(2131747833, null));
            h31 h31Var = Q.e;
            Q.l = true;
            h31Var.pillStyle = true;
            h31Var.f();
            if (h31Var instanceof j31) {
                int themedColor = getThemedColor(ave.qj);
                ((j31) h31Var).a.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, Color.red(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.green(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.blue(themedColor), 0.33333334f, 0.33333334f, 0.33333334f, 0.0f, 0.0f}));
            }
            Q.j();
        } else {
            loa.v(null, 2131747834, j41.b0(this), null);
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
        if (!gg7.w1(i).d4.getBoolean("news_src_archive_answered", false)) {
            gg7.w1(i).d4.edit().putBoolean("news_src_archive_answered", true).apply();
        }
        ir7 e = ir7.e(i);
        e.a = z;
        e.q(i);
        if (b2() != 2) {
            this.n0 = (byte) 1;
        }
        this.r0 = false;
        g2(this.b[1]);
        ir7.l(this.currentAccount, new sp7(this, b));
    }

    public final void r1() {
        lh5.V0(getParentActivity(), this, this.resourceProvider, null);
    }

    public final void s0(boolean z) {
        if (this.w0) {
            return;
        }
        if (z) {
            ir7.o(this.currentAccount, this.x0);
        }
        int i = this.currentAccount;
        byte b = 0;
        if (!gg7.w1(i).d4.getBoolean("news_tr_answered", false)) {
            gg7.w1(i).d4.edit().putBoolean("news_tr_answered", true).apply();
        }
        ir7 e = ir7.e(i);
        e.d = z;
        e.q(i);
        this.w0 = true;
        g2(this.b[0]);
        h2(true);
        if (z) {
            ir7.k(this.currentAccount, new sp7(this, b));
        } else {
            pm.i3(new rp7(this, (byte) 4), 420L);
        }
        u0();
    }

    public final void s1(wx5 wx5Var, sq7 sq7Var) {
        wx5Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            cwc cwcVar = sq7Var.b;
            j41 b0 = j41.b0(this);
            wue wueVar = this.resourceProvider;
            rp7 rp7Var = new rp7(this, (byte) 6);
            aq7 aq7Var = new aq7(this, sq7Var, (byte) 3);
            int i2 = bg9.u1;
            if (parentActivity == null) {
                return;
            }
            zde zdeVar = new zde();
            byte[] bArr = cwcVar.random_id;
            zdeVar.random_id = bArr;
            zdeVar.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(zdeVar, new j65(parentActivity, wueVar, 0L, bArr, aq7Var, b0, rp7Var, i));
        }
    }

    public final void t0(int i) {
        View m;
        float Z0;
        jq7 jq7Var = this.b0[i];
        mq7 mq7Var = this.b[i].h;
        if (jq7Var == null || mq7Var == null || (m = mq7Var.i3.m(jq7Var.e)) == null) {
            return;
        }
        boolean z = jq7Var.h;
        oq7 oq7Var = this.Y;
        if (z) {
            float Z02 = Z0(m, -1.0f);
            float f = jq7Var.i - (jq7Var.j * Z02);
            float f2 = jq7Var.k;
            float max = f2 >= 1.0f ? 0.0f : Math.max(0.0f, Math.min(1.0f, (oq7Var.a - f2) / (1.0f - f2)));
            float f3 = jq7Var.n;
            float f4 = 1.0f - max;
            Z0 = f3 - (Math.max(0.0f, f3 - jq7Var.l) * f4);
            float f5 = jq7Var.o;
            float max2 = (Math.max(0.0f, jq7Var.m - f5) * f4) + f5;
            if (f + Z02 > max2) {
                f = max2 - Z02;
            }
            if (f >= Z0) {
                Z0 = f;
            }
        } else {
            if (!jq7Var.d) {
                jq7Var.b = Math.round(r2) - ((jq7Var.f + jq7Var.g) - (Z0(m, oq7Var.b) / 2.0f));
                jq7Var.d = true;
            }
            Z0 = ((jq7Var.f + jq7Var.g) - (Z0(m, -1.0f) / 2.0f)) + jq7Var.b;
        }
        jq7Var.a = Z0;
        jq7Var.c = true;
        mq7Var.i3.g1(jq7Var.e, Math.round(Z0) - mq7Var.getPaddingTop());
    }

    public final /* synthetic */ void t1() {
        if (this.w0) {
            return;
        }
        this.v0 = true;
        HashSet hashSet = this.x0;
        hashSet.clear();
        HashSet g = ir7.g(this.currentAccount);
        if (g == null) {
            g = ir7.c(this.currentAccount);
        }
        hashSet.addAll(g);
        hashSet.remove(xr7.l(this.currentAccount));
        g2(this.b[0]);
        h2(true);
    }

    public final void u0() {
        for (nq7 nq7Var : this.b) {
            if (nq7Var.h != null) {
                for (int i = 0; i < nq7Var.h.getChildCount(); i++) {
                    View childAt = nq7Var.h.getChildAt(i);
                    if (childAt instanceof xb4) {
                        ((xb4) childAt).D(true);
                    }
                }
            }
        }
        e2(0);
    }

    public final void u1(String str) {
        if (str.equals(xr7.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.x0;
        if (equals) {
            b5i.b(this, mc4.S, xr7.l(this.currentAccount), new HashSet(hashSet), null, new sp7(this, (byte) 6));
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

    @Override // gn6
    public final void v() {
        int currentPosition;
        if (this.R) {
            currentPosition = 2;
        } else {
            tr1 tr1Var = this.x;
            currentPosition = tr1Var != null ? tr1Var.getCurrentPosition() : -1;
        }
        if (currentPosition >= 0) {
            nq7[] nq7VarArr = this.b;
            if (nq7VarArr[currentPosition].h != null) {
                if (currentPosition == 1 && nq7VarArr[1].H) {
                    E1(1);
                } else {
                    S1(currentPosition);
                }
            }
        }
    }

    public final /* synthetic */ void v1() {
        this.glassEngine.g();
    }

    public final void w0(vc4 vc4Var, boolean z, String str) {
        this.e0.a(vc4Var, z, PhotoViewer.B0() && PhotoViewer.q0().W0());
        sc4.c(this.currentAccount, vc4Var, str);
    }

    public final void w1() {
        if (this.h || gg7.w1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false)) {
            return;
        }
        gg7 messagesController = getMessagesController();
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

    public final void x0(ArrayList arrayList, ArrayList arrayList2) {
        getMessagesController().o4(arrayList, false);
        getMessagesController().h4(arrayList2, false);
        getMessagesStorage().s1(arrayList, arrayList2, true, true);
    }

    public final void x1() {
        if (this.n || this.h) {
            return;
        }
        this.n = true;
        this.r = false;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new d6e(), new up7(this, (byte) 0)), this.classGuid);
    }

    public final void y0(int i) {
        this.H0[i] = -1;
        nq7 nq7Var = this.b[i];
        Iterator it = this.G0.entrySet().iterator();
        while (it.hasNext()) {
            qq7 qq7Var = (qq7) ((Map.Entry) it.next()).getValue();
            if (qq7Var.c == i) {
                ArrayList arrayList = nq7Var.a;
                z77 z77Var = qq7Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        i2 = -1;
                        break;
                    } else if (arrayList.get(i2) == z77Var) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(qq7Var.b);
                    it.remove();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y1(int i, boolean z) {
        b6e b6eVar;
        gq7 gq7Var;
        nq7 nq7Var = this.b[i];
        if (this.h) {
            return;
        }
        if (nq7Var.t) {
            nq7Var.x |= z;
            return;
        }
        if (z || !nq7Var.v) {
            if (i == 2) {
                if (TextUtils.isEmpty(this.U)) {
                    return;
                }
                if (!z && (this.V != null || !nq7Var.u)) {
                    return;
                }
            }
            String str = this.U;
            nq7Var.y = z;
            nq7Var.z = z;
            if (z) {
                nq7Var.f.clear();
                nq7Var.H = false;
                if (i == 0 || i == 1) {
                    j2(i, true);
                }
            }
            if (z && (gq7Var = nq7Var.j) != null) {
                gq7Var.setRefreshing(true);
            }
            nq7Var.t = true;
            nq7Var.B = false;
            nq7Var.w = false;
            g2(nq7Var);
            if (z) {
                P1(i);
            }
            boolean z2 = i == 0 && nq7Var.A;
            if (i == 0 || i == 2) {
                b6e b6eVar2 = new b6e();
                b6eVar2.limit = 30;
                if (i == 2) {
                    b6eVar2.query = str;
                }
                b6eVar2.refresh = z2;
                nq7Var.A = false;
                b6eVar = b6eVar2;
            } else {
                a6e a6eVar = new a6e();
                a6eVar.limit = 30;
                a6eVar.offset_position = z ? null : nq7Var.I;
                b6eVar = a6eVar;
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(b6eVar, new of1(this, nq7Var, i, z2, str, z)), this.classGuid);
        }
    }

    public final jq7 z0(int i) {
        int U;
        mq7 mq7Var = this.b[i].h;
        if (mq7Var == null || mq7Var.getChildCount() == 0 || !mq7Var.canScrollVertically(-1)) {
            return null;
        }
        float height = (mq7Var.getHeight() - mq7Var.getPaddingBottom()) / 2.0f;
        for (int i2 = 0; i2 < mq7Var.getChildCount(); i2++) {
            View childAt = mq7Var.getChildAt(i2);
            if (childAt.getTop() <= height && childAt.getBottom() >= height && (U = RecyclerView.U(childAt)) != -1) {
                jq7 jq7Var = new jq7();
                jq7Var.e = U;
                jq7Var.f = height;
                jq7Var.g = ((childAt.getBottom() + childAt.getTop()) / 2.0f) - height;
                return jq7Var;
            }
        }
        return null;
    }

    public final void z1(nq7 nq7Var) {
        mq7 mq7Var;
        int i;
        int i2;
        if (this.h || (mq7Var = nq7Var.h) == null) {
            return;
        }
        int K02 = mq7Var.i3.K0();
        int M0 = nq7Var.h.i3.M0();
        if (K02 >= 0) {
            fac facVar = null;
            while (K02 <= M0) {
                aff G = nq7Var.h.j3.G(K02);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof z77) {
                        fac facVar2 = ((z77) obj).k;
                        if (facVar == null || (i = facVar2.date) > (i2 = facVar.date) || (i == i2 && facVar2.id > facVar.id)) {
                            facVar = facVar2;
                        }
                    }
                }
                K02++;
            }
            if (facVar != null) {
                zxb zxbVar = new zxb();
                zxbVar.date = facVar.date;
                zxbVar.peer = facVar.peer_id;
                zxbVar.id = facVar.id;
                if (d1(zxbVar, nq7Var.J)) {
                    nq7Var.J = zxbVar;
                    wi7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.b(new xc7(messagesStorage, nq7Var.I, nq7Var.J, (byte) 10));
                    byte b = 1;
                    j2(1, true);
                    bq7 bq7Var = nq7Var.K;
                    if (bq7Var != null) {
                        pm.r(bq7Var);
                    }
                    bq7 bq7Var2 = new bq7(this, nq7Var, b);
                    nq7Var.K = bq7Var2;
                    pm.i3(bq7Var2, 500L);
                }
            }
        }
    }

    @Override // nag
    public final void y() {
    }
}
