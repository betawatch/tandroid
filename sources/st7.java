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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class st7 extends e implements cq6, uv7, dzf {
    public static final ve4 K0 = new ve4(null, 0, null);
    public pa9 A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public int E0;
    public ym5 F0;
    public final HashMap G0;
    public mm3 H;
    public final int[] H0;
    public float I;
    public ub I0;
    public ValueAnimator J;
    public kn0 J0;
    public int K;
    public am8 L;
    public v61 M;
    public Boolean N;
    public it7 O;
    public tta P;
    public boolean Q;
    public boolean R;
    public int S;
    public int T;
    public String U;
    public ss7 V;
    public sta W;
    public boolean X;
    public final pt7 Y;
    public final HashMap Z;
    public z65 a;
    public final HashMap a0;
    public final ot7[] b;
    public final kt7[] b0;
    public final ArrayList c;
    public final te4[] c0;
    public final HashSet d;
    public final ss7 d0;
    public final HashSet e;
    public final ef4 e0;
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
    public final zu7 u0;
    public boolean v0;
    public int w;
    public boolean w0;
    public ms1 x;
    public final HashSet x0;
    public gt7 y;
    public final ut7[] y0;
    public pa9 z0;

    public st7() {
        super(null);
        byte b = 1;
        this.b = new ot7[]{new ot7(), new ot7(), new ot7()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.w = fna.S0;
        this.U = "";
        boolean z = gj7.g1().getBoolean("news_expanded", false);
        this.X = z;
        float f = z ? 1.0f : 0.0f;
        this.Y = new pt7(this, f, f);
        this.Z = new HashMap();
        this.a0 = new HashMap();
        this.b0 = new kt7[3];
        this.c0 = new te4[3];
        this.d0 = new ss7(this, (byte) 12);
        this.e0 = new ef4(new as3((byte) 28), new kd3(ue4.i(this.currentAccount), b));
        this.h0 = -1;
        this.o0 = new HashSet();
        this.p0 = new HashSet();
        this.q0 = 1;
        this.u0 = new zu7(this.currentAccount, new ts7(this, (byte) 5));
        this.x0 = new HashSet();
        this.y0 = new ut7[2];
        this.B0 = -1;
        this.E0 = -1;
        this.G0 = new HashMap();
        this.H0 = new int[]{-1, -1, -1};
    }

    public static String I1(int i, xa7 xa7Var) {
        return i + "_" + xa7.E0(xa7Var.k) + "_" + xa7Var.j1();
    }

    public static String M1(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(xa7.E0(message));
        sb.append(":");
        if (message.grouped_id != 0) {
            valueOf = "g" + message.grouped_id;
        } else {
            valueOf = Integer.valueOf(message.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static String N1(ot7 ot7Var, int i) {
        ArrayList arrayList = ot7Var.a;
        HashSet hashSet = ot7Var.b;
        xa7 xa7Var = (xa7) arrayList.remove(i);
        ArrayList arrayList2 = (ArrayList) ot7Var.c.remove(xa7Var);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                xa7 xa7Var2 = (xa7) obj;
                if (xa7Var2 != null && xa7Var2.k != null) {
                    hashSet.remove(xa7.E0(xa7Var2.k) + ":" + xa7Var2.k.id);
                }
            }
        } else {
            hashSet.remove(xa7.E0(xa7Var.k) + ":" + xa7Var.k.id);
        }
        String M1 = M1(xa7Var.k);
        ot7Var.d.remove(M1);
        ot7Var.e.remove(M1);
        return M1;
    }

    public static boolean W0(ot7 ot7Var) {
        ArrayList arrayList = ot7Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof i0c) {
                return true;
            }
        }
        return false;
    }

    public static boolean X0(ot7 ot7Var) {
        ArrayList arrayList = ot7Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof xa7) {
                return true;
            }
        }
        return false;
    }

    public static float Z0(View view, float f) {
        int height;
        if (view instanceof xd4) {
            xd4 xd4Var = (xd4) view;
            if (f < 0.0f) {
                f = xd4Var.getProgress();
            }
            height = nm.Y1(Math.max(0.0f, Math.min(1.0f, f)), xd4Var.k0, xd4Var.l0);
        } else {
            if (view instanceof gd4) {
                gd4 gd4Var = (gd4) view;
                if (f < 0.0f) {
                    f = gd4Var.getProgress();
                }
                return (1.0f - gd4Var.j0) * nm.Y1(Math.max(0.0f, Math.min(1.0f, f)), gd4Var.V.p, gd4Var.W.p);
            }
            height = view.getHeight();
        }
        return height;
    }

    public static boolean d1(l0c l0cVar, l0c l0cVar2) {
        int i;
        int i2;
        if (l0cVar2 == null || (i = l0cVar.date) > (i2 = l0cVar2.date)) {
            return true;
        }
        return i == i2 && l0cVar.id > l0cVar2.id;
    }

    public static void f2(ot7 ot7Var) {
        ArrayList arrayList = ot7Var.a;
        int i = 0;
        int i2 = 0;
        while (i < arrayList.size()) {
            if ((arrayList.get(i) instanceof xa7) && (i2 = i2 + 1) > 300) {
                N1(ot7Var, i);
                i--;
            }
            i++;
        }
    }

    public static void p0(ke4 ke4Var, int i, HashSet hashSet) {
        ArrayList arrayList = ke4Var.i;
        String l = zu7.l(i);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(l);
        String l2 = zu7.l(i);
        ArrayList arrayList3 = new ArrayList();
        ArrayList o = i0f.o(l2);
        int size = o.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = o.get(i3);
            i3++;
            String i4 = zu7.i(((a0f) obj).a);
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
            String H0 = yye.H0(str3);
            if (H0 == null) {
                H0 = str3;
            }
            arrayList.add(new ie4(H0, str3, null));
            if (str3.equals(l) || hashSet.contains(str3)) {
                ke4Var.j.add(str3);
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131747830, null).concat(" ￼"));
        so2 so2Var = new so2(R.drawable.news_chevron_down, 2);
        so2Var.c(nm.M(12.0f));
        spannableStringBuilder.setSpan(so2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        arrayList.add(new ie4(spannableStringBuilder, "more", null));
    }

    public static void r0(ViewGroup viewGroup, boolean z) {
        viewGroup.animate().cancel();
        if (z) {
            viewGroup.setVisibility(0);
        }
        viewGroup.animate().alpha(z ? 1.0f : 0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(h63.h).withEndAction(z ? null : new av6(viewGroup, (byte) 24)).start();
    }

    public static void w0(ot7 ot7Var, List list, ve4 ve4Var) {
        HashMap hashMap = ot7Var.d;
        if (ve4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(M1(message))) {
                    hashMap.put(M1(message), ve4Var);
                }
            }
        }
    }

    public final kt7 A0(int i) {
        int U;
        nt7 nt7Var = this.b[i].h;
        if (nt7Var == null || nt7Var.getChildCount() == 0 || !nt7Var.canScrollVertically(-1)) {
            return null;
        }
        float height = (nt7Var.getHeight() - nt7Var.getPaddingBottom()) / 2.0f;
        for (int i2 = 0; i2 < nt7Var.getChildCount(); i2++) {
            View childAt = nt7Var.getChildAt(i2);
            if (childAt.getTop() <= height && childAt.getBottom() >= height && (U = RecyclerView.U(childAt)) != -1) {
                kt7 kt7Var = new kt7();
                kt7Var.e = U;
                kt7Var.f = height;
                kt7Var.g = ((childAt.getBottom() + childAt.getTop()) / 2.0f) - height;
                return kt7Var;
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
            ot7[] ot7VarArr = this.b;
            ot7 ot7Var = ot7VarArr[1];
            if (!ot7Var.E) {
                ot7Var.G = true;
                return;
            }
            ot7Var.G = false;
            if (!X0(ot7Var) || ot7Var.t || ot7Var.F) {
                return;
            }
            ot7 ot7Var2 = ot7VarArr[1];
            ot7Var2.F = true;
            dud dudVar = new dud();
            dudVar.limit = 30;
            dudVar.offset_position = null;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(dudVar, new eh7(this, ot7Var2, (byte) 2)), this.classGuid);
        }
    }

    public final void B0(int i, xa7 xa7Var) {
        String j;
        String str;
        TLRPC.Message message;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        zu7 zu7Var = this.u0;
        if (i != 0 || xa7Var == null || zu7Var.k(xa7Var.k) != 2 || (j = zu7Var.j(xa7Var.k)) == null || "?".equals(j)) {
            return;
        }
        i0f i0fVar = getMessagesController().o4;
        String l = zu7.l(this.currentAccount);
        i0fVar.getClass();
        StringBuilder sb = new StringBuilder("opened ");
        if (xa7Var == null) {
            str = null;
        } else {
            str = xa7.E0(xa7Var.k) + "_" + xa7Var.j1();
        }
        ss6.x(sb, str, " ", j, ">");
        sb.append(l);
        sb.append(" text=");
        sb.append((xa7Var == null || xa7Var.k.translatedText == null) ? false : true);
        sb.append(" tlang=");
        sb.append(xa7Var != null ? xa7Var.k.translatedToLanguage : null);
        sb.append(" edit=");
        sb.append(xa7Var == null ? 0 : xa7Var.k.edit_date);
        Log.d("NEWSTR", sb.toString());
        if (xa7Var == null || xa7Var.k == null || TextUtils.isEmpty(j) || TextUtils.isEmpty(l) || j.equals(l) || (tL_textWithEntities = (message = xa7Var.k).translatedText) == null || TextUtils.isEmpty(tL_textWithEntities.text) || !l.equals(message.translatedToLanguage)) {
            return;
        }
        long E0 = xa7.E0(xa7Var.k);
        b0f b0fVar = new b0f();
        b0fVar.a = message.edit_date;
        b0fVar.b = j;
        b0fVar.c = l;
        b0fVar.d = message.translatedText;
        synchronized (i0fVar.w) {
            i0fVar.w.put(E0 + "_" + message.id, b0fVar);
        }
        Log.d("NEWSTR", "premium=" + i0fVar.getUserConfig().p() + " chatTr=" + i0fVar.s() + " avail=" + i0fVar.w(E0) + " hasSetting=" + i0fVar.a.indexOfKey(E0) + " hidden=" + i0fVar.A(E0) + " restricted=" + i0fVar.x(j) + " chatTo=" + i0fVar.m(E0));
        gj7 messagesController = i0fVar.getMessagesController();
        if ((messagesController.getUserConfig().p() || messagesController.r4.v0.f) && i0fVar.s() && !i0fVar.A(E0) && !i0fVar.x(j)) {
            boolean C = i0fVar.C(E0);
            i0fVar.x.add(Long.valueOf(E0));
            if (i0fVar.a.indexOfKey(E0) >= 0) {
                if (C || !i0fVar.C(E0)) {
                    return;
                }
                yv7.f(i0fVar.currentAccount).k(yv7.R1, Long.valueOf(E0), Boolean.TRUE);
                return;
            }
            synchronized (i0fVar) {
                i0fVar.b.add(Long.valueOf(E0));
                i0fVar.e.put(Long.valueOf(E0), j);
                if (!l.equals(i0fVar.m(E0))) {
                    i0fVar.d.put(Long.valueOf(E0), l);
                }
                i0fVar.a.put(E0, Boolean.TRUE);
            }
            i0fVar.J();
            ArrayList arrayList = (ArrayList) i0fVar.n.X.f(E0);
            if (arrayList != null) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    xa7 xa7Var2 = (xa7) obj;
                    if (xa7Var2 != null && i0fVar.a(xa7Var2.k) && xa7Var2.v6(false)) {
                        yv7.f(i0fVar.currentAccount).k(2, 0);
                    }
                }
            }
            yv7.f(i0fVar.currentAccount).k(yv7.R1, Long.valueOf(E0), Boolean.TRUE);
        }
    }

    public final void B1() {
        int i = 0;
        ot7 ot7Var = this.b[0];
        while (true) {
            nt7 nt7Var = ot7Var.h;
            if (nt7Var == null || i >= nt7Var.getChildCount()) {
                return;
            }
            View childAt = ot7Var.h.getChildAt(i);
            if (childAt instanceof xd4) {
                xd4 xd4Var = (xd4) childAt;
                if (xd4Var.getMessage() != null) {
                    ot7Var.g.add(M1(xd4Var.getMessage().k));
                }
            }
            i++;
        }
    }

    public final void C0() {
        int i = this.w;
        int i2 = fna.S0;
        if (i != i2) {
            this.w = i2;
            for (ot7 ot7Var : this.b) {
                nt7 nt7Var = ot7Var.h;
                if (nt7Var != null) {
                    nt7Var.getRecycledViewPool().a();
                    for (int i3 = 0; i3 < ot7Var.h.getChildCount(); i3++) {
                        View childAt = ot7Var.h.getChildAt(i3);
                        if (childAt instanceof xd4) {
                            xd4 xd4Var = (xd4) childAt;
                            if (xd4Var.J0 != fna.S0) {
                                xa7 xa7Var = xd4Var.U;
                                if (xa7Var != null) {
                                    xd4Var.x(xa7Var, xd4Var.V);
                                } else {
                                    xd4Var.a();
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
        pt7 pt7Var = this.Y;
        if (pt7Var.b()) {
            return;
        }
        Iterator it = this.Z.values().iterator();
        boolean z = false;
        while (it.hasNext()) {
            pt7 pt7Var2 = (pt7) it.next();
            if (pt7Var2.b()) {
                z = true;
            } else if (pt7Var2.b == pt7Var.b) {
                it.remove();
            }
        }
        Iterator it2 = this.a0.values().iterator();
        while (it2.hasNext()) {
            z |= ((pt7) it2.next()).b();
        }
        if (z) {
            return;
        }
        Arrays.fill(this.b0, (Object) null);
        ot7[] ot7VarArr = this.b;
        for (ot7 ot7Var : ot7VarArr) {
            nt7 nt7Var = ot7Var.h;
            if (vs8.B(nt7Var)) {
                int i = nt7.G3;
                nt7Var.U1();
            }
        }
        for (int i2 = 0; i2 < ot7VarArr.length; i2++) {
            J1(i2);
            H1(i2);
        }
    }

    public final void D0(int i) {
        ot7 ot7Var = this.b[i];
        ot7Var.a.clear();
        ot7Var.b.clear();
        ot7Var.c.clear();
        ot7Var.d.clear();
        ot7Var.e.clear();
        ot7Var.g.clear();
        ot7Var.q = null;
        ot7Var.s = Utilities.b.nextInt(3);
        ot7Var.I = null;
        ot7Var.v = false;
        ot7Var.L.clear();
        ut7 o0 = o0(i);
        if (o0 != null) {
            o0.d.clear();
        }
    }

    public final void D1() {
        int i = 0;
        while (true) {
            ot7[] ot7VarArr = this.b;
            if (i >= ot7VarArr.length) {
                return;
            }
            nt7 nt7Var = ot7VarArr[i].h;
            if (nt7Var != null) {
                for (int i2 = 0; i2 < nt7Var.getChildCount(); i2++) {
                    View childAt = nt7Var.getChildAt(i2);
                    if (childAt instanceof xd4) {
                        ((xd4) childAt).B();
                    } else if (childAt instanceof gd4) {
                        ((gd4) childAt).p();
                    }
                }
                u0(i);
            }
            i++;
        }
    }

    public final void E0() {
        mm3 mm3Var = this.H;
        if (mm3Var == null || !this.Q) {
            return;
        }
        mm3Var.post(new av6(mm3Var, (byte) 26));
        this.H.r.getText().clear();
        nm.x1(this.H.r);
        this.H.r.clearFocus();
        this.H.setCloseButtonVisible(false);
        Y1(false);
    }

    public final void E1(int i) {
        if (i == 0 || i == 1) {
            ot7 ot7Var = this.b[i];
            if (!ot7Var.H) {
                ot7Var.f.clear();
                j2(i, true);
                S1(i);
            } else {
                ot7Var.A = i == 0;
                ot7Var.C = true;
                ot7Var.H = false;
                j2(i, true);
                y1(i, true);
            }
        }
    }

    @Override // cq6
    public final d75 F() {
        return getBaseSimpleGlass().f();
    }

    public final void F0(String str) {
        if (nm.g(str)) {
            u41.b0(this).i(ki6.M0(2131743643, null)).j();
        }
    }

    public final void F1(tt7 tt7Var) {
        ut7 ut7Var;
        if (TextUtils.isEmpty(tt7Var.f) || getParentActivity() == null) {
            return;
        }
        ut7[] ut7VarArr = this.y0;
        int length = ut7VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                ut7Var = null;
                break;
            }
            ut7Var = ut7VarArr[i];
            if (ut7Var != null && (ut7Var.d.contains(tt7Var) || ut7Var.c.contains(tt7Var))) {
                break;
            } else {
                i++;
            }
        }
        if (ut7Var != null) {
            wvd wvdVar = new wvd();
            wvdVar.random_id = tt7Var.b.random_id;
            wvdVar.media = false;
            ConnectionsManager.getInstance(ut7Var.a).sendRequest(wvdVar, null);
        }
        e21.t(getParentActivity(), Uri.parse(tt7Var.f), true, false, false, null, null, false, getMessagesController().r4.Q2.f, false, false);
    }

    public final FrameLayout G0(Context context, int i) {
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(nm.M(24.0f), nm.M(24.0f), nm.M(24.0f), nm.M(24.0f));
        frameLayout.addView(linearLayout, nqh.e(-1, -2, 17));
        cg0 cg0Var = new cg0(context);
        linearLayout.addView(cg0Var, nqh.r(yv7.N1, yv7.N1, 1));
        sy6.e0(this.currentAccount).g2(cg0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        textView.setText(ki6.M0(i == 1 ? 2131747878 : i == 2 ? 2131747879 : 2131747880, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(nm.o());
        cke.X(textView, aje.A6, getResourceProvider());
        textView.setGravity(17);
        TextView l = g59.l(linearLayout, textView, nqh.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        l.setText(ki6.M0(i == 1 ? 2131747881 : i == 2 ? 2131747882 : 2131747883, null));
        l.setTextSize(14.0f);
        cke.X(l, aje.s6, getResourceProvider());
        l.setGravity(17);
        linearLayout.addView(l, nqh.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final void G1() {
        ot7 ot7Var = this.b[0];
        if (ot7Var.E && !ot7Var.y && X0(ot7Var)) {
            long max = Math.max(0L, System.currentTimeMillis() - this.i0);
            if (max >= 600000) {
                if (max < 3600000) {
                    ot7Var.H = true;
                    j2(0, true);
                    return;
                }
                D0(0);
                ot7Var.u = false;
                ot7Var.w = false;
                ot7Var.H = false;
                ot7Var.A = true;
                ot7Var.B = ot7Var.t;
                this.b0[0] = null;
                nt7 nt7Var = ot7Var.h;
                if (nt7Var != null) {
                    nt7Var.I0();
                    ot7Var.h.j3.O(false);
                    ot7Var.h.B0(0);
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

    public final mi2 H0(Context context) {
        sa9 sa9Var = new sa9(context);
        sa9Var.f(R.raw.utyan_empty, yv7.N1, yv7.N1, null);
        sa9Var.d();
        TextView textView = new TextView(context);
        textView.setText(ki6.M0(2131745362, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(nm.o());
        cke.X(textView, aje.A6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(ki6.M0(2131745369, null));
        textView2.setTextSize(14.0f);
        cke.X(textView2, aje.s6, getResourceProvider());
        textView2.setGravity(17);
        mi2 mi2Var = new mi2(context, textView, textView2, sa9Var);
        mi2Var.setOrientation(1);
        mi2Var.setGravity(17);
        mi2Var.setPadding(nm.M(24.0f), nm.M(12.0f), nm.M(24.0f), nm.M(12.0f));
        mi2Var.addView(sa9Var, nqh.t(yv7.N1, yv7.N1, 1, 0, 0, 0, 16));
        mi2Var.addView(textView, nqh.o(-1, -2));
        mi2Var.addView(textView2, nqh.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return mi2Var;
    }

    public final void H1(int i) {
        nt7 nt7Var;
        int height;
        int i2;
        int i3;
        ut7 ut7Var;
        View view;
        Integer num;
        ut7 o0 = o0(i);
        ot7 ot7Var = this.b[i];
        if (o0 != null) {
            ArrayList arrayList = o0.d;
            ArrayList arrayList2 = o0.c;
            if (this.h) {
                return;
            }
            nt7 nt7Var2 = ot7Var.h;
            HashMap hashMap = ot7Var.L;
            if (nt7Var2 == null || !ot7Var.u) {
                return;
            }
            if ((ot7Var.t && ot7Var.y) || ot7Var.w || c1() || (height = (nt7Var = ot7Var.h).getHeight()) <= 0) {
                return;
            }
            HashMap hashMap2 = new HashMap();
            for (int i4 = 0; i4 < nt7Var.getChildCount(); i4++) {
                View childAt = nt7Var.getChildAt(i4);
                if (childAt instanceof xd4) {
                    xd4 xd4Var = (xd4) childAt;
                    if (xd4Var.getMessage() != null) {
                        String M1 = M1(xd4Var.getMessage().k);
                        hashMap2.put(M1, childAt);
                        hashMap.put(M1, Integer.valueOf(childAt.getHeight()));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = ot7Var.a;
            int size = arrayList4.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList4.get(i5);
                i5++;
                if (obj instanceof xa7) {
                    arrayList3.add(M1(((xa7) obj).k));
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
                tt7 tt7Var = arrayList.isEmpty() ? null : (tt7) h50.g(i6, arrayList);
                int indexOf = tt7Var == null ? -1 : arrayList3.indexOf(tt7Var.i);
                if (tt7Var == null) {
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
                int size4 = (tt7Var == null || !ot7Var.v) ? arrayList3.size() : arrayList3.size() - 1;
                int i10 = indexOf + 1;
                float f2 = 0.0f;
                while (true) {
                    ut7Var = o0;
                    if (i10 >= size4) {
                        break;
                    }
                    View view2 = (View) hashMap2.get(arrayList3.get(i10));
                    int i11 = (view2 != null || i10 <= i7) ? 0 : i2;
                    if (i11 != 0 && tt7Var != null) {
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
                    if (i10 >= i9 && (tt7Var == null || f2 >= (height << 1))) {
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
                    o0 = ut7Var;
                }
                i10 = -1;
                if (i10 < 0 && tt7Var == null && ot7Var.v) {
                    i10 = Math.min(i9, arrayList3.size() - 1);
                }
                if (i10 < 0) {
                    break;
                }
                tt7 tt7Var2 = (tt7) arrayList2.remove(0);
                tt7Var2.i = (String) arrayList3.get(i10);
                arrayList.add(tt7Var2);
                i6 = i2;
                i8 = i6;
                o0 = ut7Var;
            }
            i2 = i6;
            if (i8 != 0) {
                g2(ot7Var);
            }
            tt7 tt7Var3 = arrayList.isEmpty() ? null : (tt7) h50.g(i2, arrayList);
            if (arrayList2.isEmpty()) {
                if (tt7Var3 == null || (arrayList3.indexOf(tt7Var3.i) <= i7 && !ot7Var.v)) {
                    P1(i);
                }
            }
        }
    }

    public final nt7 I0(Context context, int i) {
        ot7 ot7Var = this.b[i];
        nt7 nt7Var = new nt7(this, context, i, new e((Object) this, i, (Object) ot7Var, (Object) context, (byte) 7), new tg((Object) this, i, (Object) ot7Var, (byte) 10), new oi((Object) this, i, (byte) 17));
        nt7Var.setClipToPadding(false);
        nt7Var.setPadding(0, R0(), 0, S0(i));
        nt7Var.l(new jt7(this, i, nt7Var, ot7Var));
        this.glassEngine.b(nt7Var);
        return nt7Var;
    }

    public final void J0(Context context, int i) {
        ot7 ot7Var = this.b[i];
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        qt7 qt7Var = new qt7(context);
        kn0 kn0Var = this.J0;
        kn0 kn0Var2 = kn0Var;
        if (kn0Var == null) {
            z65 z65Var = new z65();
            this.a = z65Var;
            z65Var.a(getThemedColor(aje.X5));
            kn0 kn0Var3 = new kn0(z65Var, z65Var, z65Var);
            this.J0 = kn0Var3;
            kn0Var2 = kn0Var3;
        }
        in0 c = kn0Var2.c(qt7Var, new bn0(aje.X5, this.resourceProvider), false);
        c.r(nm.M(8.0f));
        c.s(nm.M(22.0f));
        qt7Var.setBackground(c);
        qt7Var.setPadding(nm.M(11.0f), nm.M(11.0f), nm.M(11.0f), nm.M(11.0f));
        cxh.b(qt7Var, 0.02f, 1.2f);
        int i2 = aje.Bi;
        int themedColor = getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(nm.M(14.0f), 0, nm.M(16.0f), 0);
        linearLayout.setDuplicateParentStateEnabled(true);
        int M = nm.M(19.0f);
        int themedColor2 = getThemedColor(aje.xi);
        int q1 = aje.q1(0.18f, getThemedColor(i2));
        linearLayout.setBackground(aje.h0(M, M, M, M, themedColor2, q1, q1));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.news_arrow_up);
        imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
        linearLayout.addView(imageView, nqh.r(16, 16, 16));
        TextView textView = new TextView(context);
        textView.setTextSize(14.0f);
        textView.setTypeface(nm.o());
        textView.setSingleLine(true);
        textView.setTextColor(themedColor);
        textView.setText(ki6.M0(2131747865, null));
        linearLayout.addView(textView, nqh.t(-2, -2, 16, 5, 0, 0, 0));
        qt7Var.addView(linearLayout, nqh.e(-2, -1, 17));
        qt7Var.setOnClickListener(new v0(this, i, (byte) 14));
        qt7Var.setVisibility(4);
        qt7Var.setAlpha(0.0f);
        frameLayout.addView(qt7Var, nqh.e(-2, -1, 17));
        ot7Var.k = frameLayout;
        ot7Var.l = qt7Var;
        ot7Var.m = linearLayout;
        ot7Var.n = imageView;
        ot7Var.o = textView;
        ot7Var.p = Boolean.FALSE;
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
        o4f o4fVar;
        int M0;
        boolean z;
        int i2;
        ArrayList<xa7> arrayList;
        TLRPC.PhotoSize y;
        vd4 vd4Var;
        if (this.h || i < 0) {
            return;
        }
        ot7[] ot7VarArr = this.b;
        if (i < ot7VarArr.length) {
            ot7 ot7Var = ot7VarArr[i];
            nt7 nt7Var = ot7Var.h;
            ArrayList arrayList2 = ot7Var.a;
            if (nt7Var == null || (o4fVar = nt7Var.j3) == null || arrayList2.isEmpty() || (M0 = nt7Var.i3.M0()) < 0) {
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
                    d3f G = o4fVar.G(M0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof xa7) {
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
                og4 fileLoader = getFileLoader();
                int i4 = 0;
                while (i2 < arrayList2.size() && i4 < 6) {
                    Object obj2 = arrayList2.get(i2);
                    if (obj2 instanceof xa7) {
                        i4++;
                        xa7 xa7Var = (xa7) obj2;
                        ArrayList arrayList3 = (ArrayList) ot7Var.c.get(xa7Var);
                        pt7 pt7Var = (pt7) this.Z.get(I1(i, xa7Var));
                        if (pt7Var == null) {
                            pt7Var = this.Y;
                        }
                        boolean z2 = pt7Var.a > 0.0f ? true : z;
                        if (arrayList3 != null) {
                            boolean isEmpty = arrayList3.isEmpty();
                            arrayList = arrayList3;
                        }
                        arrayList = Collections.singletonList(xa7Var);
                        ?? r9 = z;
                        for (xa7 xa7Var2 : arrayList) {
                            if (r9 < 3) {
                                int i5 = xd4.V0;
                                int b1 = z2 ? nm.b1(z) : nm.M(72.0f);
                                boolean z3 = !z2;
                                TLRPC.Photo s = xd4.s(xa7Var2);
                                ot7 ot7Var2 = ot7Var;
                                if (s != null) {
                                    TLRPC.PhotoSize y2 = og4.y(s.sizes, b1, z3, null, true);
                                    if (y2 != null && y2.location != null) {
                                        vd4Var = new vd4(yt5.i(y2, s), y2);
                                    }
                                    vd4Var = null;
                                } else {
                                    TLRPC.Document I0 = xa7Var2.I0();
                                    if (I0 != null && (y = og4.y(I0.thumbs, b1, z3, null, true)) != null && y.location != null) {
                                        vd4Var = new vd4(yt5.c(y, I0), y);
                                    }
                                    vd4Var = null;
                                }
                                if (vd4Var == null) {
                                    ot7Var = ot7Var2;
                                } else {
                                    TLRPC.PhotoSize photoSize = vd4Var.b;
                                    int i6 = (r9 == true ? 1 : 0) + 1;
                                    String t = og4.t(null, photoSize);
                                    if (!TextUtils.isEmpty(t)) {
                                        HashMap hashMap = this.G0;
                                        if (!hashMap.containsKey(t)) {
                                            fileLoader.getClass();
                                            if (!og4.M(photoSize, "jpg", true, true).exists()) {
                                                hashMap.put(t, new rt7(xa7Var, photoSize, i));
                                                fileLoader.Y(vd4Var.a, xa7Var2, "jpg", 0, 1);
                                            }
                                        }
                                    }
                                    ot7Var = ot7Var2;
                                    r9 = i6;
                                }
                                z = false;
                                r9 = r9;
                            }
                        }
                    }
                    i2++;
                    ot7Var = ot7Var;
                    z = false;
                }
            }
        }
    }

    public final void K0(String str) {
        HashSet g = ju7.g(this.currentAccount);
        if (g == null) {
            g = new HashSet();
        }
        if (g.add(str)) {
            ju7.o(this.currentAccount, g);
            ju7.k(this.currentAccount, null);
        }
        v0();
        boolean[] zArr = new boolean[1];
        u41.b0(this).K(R.raw.msg_translate, yye.A0(nm.X2(ki6.a0(null, null, zArr[0] ? 2131754349 : 2131754348, yye.G0(str, zArr, null)))), ki6.M0(2131745051, null), new ss7(this, (byte) 13)).j();
    }

    public final void K1(yv1 yv1Var, int i, xa7 xa7Var) {
        xe4 M0 = M0(i, xa7Var, "open_post", null);
        ve4 ve4Var = M0.f;
        if (ve4Var != null) {
            yv1Var.Rb = new j01(ve4Var, new int[]{M0.d}, xa7Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        yv1Var.Sb = M0;
    }

    @Override // cq6
    public final void L() {
        C0();
        ms1 ms1Var = this.x;
        if (ms1Var != null) {
            A1(ms1Var.getCurrentPosition());
        }
    }

    public final String L0(int i, xa7 xa7Var) {
        String j;
        if (i == 0 && xa7Var != null && zu7.f(this.currentAccount)) {
            TLRPC.Message message = xa7Var.k;
            zu7 zu7Var = this.u0;
            if (zu7Var.k(message) != 0 && (j = zu7Var.j(xa7Var.k)) != null && !"?".equals(j) && yye.G0(j, null, null) != null) {
                return j;
            }
        }
        return null;
    }

    public final a8 L1(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, boolean z2, int i, String str, Runnable runnable) {
        a8 a8Var = new a8(0, this.resourceProvider, getParentActivity(), z, z2);
        a8Var.k(str, i, null);
        a8Var.setMinimumWidth(yv7.p2);
        a8Var.setOnClickListener(new vy5(this, runnable, (byte) 15));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
        return a8Var;
    }

    public final xe4 M0(int i, xa7 xa7Var, String str, String str2) {
        tub O0 = getMessagesController().O0(Long.valueOf(-xa7.E0(xa7Var.k)));
        long E0 = xa7.E0(xa7Var.k);
        long j = (O0 == null || O0.min) ? 0L : O0.access_hash;
        ot7[] ot7VarArr = this.b;
        Integer num = (Integer) ot7VarArr[i].e.get(M1(xa7Var.k));
        return new xe4(E0, j, num != null ? num.intValue() : xa7Var.j1(), str, str2, i == 2 ? "search" : i == 1 ? "added" : "feed", (ve4) ot7VarArr[i].d.get(M1(xa7Var.k)), ue4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final LinearLayout N0(int i, Runnable runnable, Runnable runnable2) {
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(nm.M(220.0f));
        linearLayout.setMinimumHeight(nm.M(64.0f));
        int themedColor = getThemedColor(aje.z8);
        int themedColor2 = getThemedColor(aje.y8);
        int themedColor3 = getThemedColor(aje.C5);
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
            linearLayout2.addView(imageView, nqh.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            textView.setText(ki6.M0(z ? 2131747870 : 2131747863, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, nqh.t(-2, -2, 1, 0, 3, 0, 0));
            float M = nm.M(i);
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
            linearLayout2.setOnClickListener(new dy2(z, runnable, runnable2, b));
            linearLayout.addView(linearLayout2, nqh.l(1.0f, 0, -1));
            i2++;
        }
    }

    public final void O0() {
        if (gj7.w1(this.currentAccount).d4.getBoolean("news_pinch_done", false)) {
            return;
        }
        gj7.w1(this.currentAccount).d4.edit().putBoolean("news_pinch_done", true).apply();
        this.C0 = true;
        this.D0 = this.Y.b > 0.5f;
        ot7[] ot7VarArr = this.b;
        g2(ot7VarArr[0]);
        g2(ot7VarArr[1]);
    }

    public final void O1(xe4 xe4Var) {
        this.e0.b();
        String i = ue4.i(this.currentAccount);
        if (i != null) {
            ue4.e.postRunnable(new oe4(i, xe4Var, (byte) 0));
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
            ms1 ms1Var = this.x;
            int currentPosition = ms1Var != null ? ms1Var.getCurrentPosition() : 0;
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
        ut7 o0 = o0(i);
        if (o0 == null || this.h) {
            return;
        }
        int i2 = this.classGuid;
        rs7 rs7Var = new rs7(this, i, (byte) 1);
        if (o0.g || o0.h || !o0.c.isEmpty()) {
            return;
        }
        o0.g = true;
        hud hudVar = new hud();
        hudVar.for_you = o0.b;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(o0.a);
        int sendRequestTyped = connectionsManager.sendRequestTyped(hudVar, new lc((byte) 0), new yf7(o0, rs7Var, (byte) 4));
        if (i2 != 0) {
            connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
        }
    }

    public final void Q0(int i, xa7 xa7Var, ArrayList arrayList) {
        String sb;
        tub O0 = getMessagesController().O0(Long.valueOf(-xa7.E0(xa7Var.k)));
        if (TextUtils.isEmpty(pe2.K(O0, false))) {
            sb = null;
        } else {
            String K = pe2.K(getMessagesController().O0(Long.valueOf(-xa7.E0(xa7Var.k))), false);
            String k = h50.k(new StringBuilder("https://"), getMessagesController().S2, "/");
            if (TextUtils.isEmpty(K)) {
                StringBuilder l = h50.l(k, "c/");
                l.append(-xa7.E0(xa7Var.k));
                l.append("/");
                l.append(xa7Var.j1());
                sb = l.toString();
            } else {
                StringBuilder p = vs8.p(k, K, "/");
                p.append(xa7Var.j1());
                sb = p.toString();
            }
        }
        rma rmaVar = new rma(getParentActivity(), arrayList, null, pe2.V(O0), sb, false, this.resourceProvider);
        rmaVar.m2 = new wq((Object) this, i, (Object) xa7Var, (byte) 11);
        showDialog(rmaVar);
    }

    public final void Q1(int i) {
        TLRPC.Message message;
        if (i == 0 || i == 1) {
            ot7 ot7Var = this.b[i];
            xl7 messagesStorage = getMessagesStorage();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = ot7Var.a;
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                if (obj instanceof xa7) {
                    i2++;
                    if (i2 > 300) {
                        break;
                    }
                    xa7 xa7Var = (xa7) obj;
                    ArrayList arrayList3 = (ArrayList) ot7Var.c.get(xa7Var);
                    if (arrayList3 == null || arrayList3.isEmpty()) {
                        TLRPC.Message message2 = xa7Var.k;
                        if (message2 != null) {
                            arrayList.add(message2);
                        }
                    } else {
                        int size2 = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size2) {
                            Object obj2 = arrayList3.get(i4);
                            i4++;
                            xa7 xa7Var2 = (xa7) obj2;
                            if (xa7Var2 != null && (message = xa7Var2.k) != null) {
                                arrayList.add(message);
                            }
                        }
                    }
                }
            }
            l0c l0cVar = ot7Var.I;
            l0c l0cVar2 = ot7Var.J;
            messagesStorage.getClass();
            messagesStorage.a.b(new qd7((Object) messagesStorage, i, (Object) new ArrayList(arrayList), (Object) l0cVar, (Object) l0cVar2, (byte) 23));
        }
    }

    public final int R0() {
        mta mtaVar = this.simpleActionBar;
        if (mtaVar == null) {
            return a.getCurrentActionBarHeight();
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + (mtaVar.getOccupyStatusBar() ? nm.m : 0);
    }

    public final void R1() {
        int U;
        if (this.i0 == 0) {
            return;
        }
        int i = 0;
        nt7 nt7Var = this.b[0].h;
        String str = null;
        if (nt7Var != null && nt7Var.canScrollVertically(-1)) {
            int i2 = Integer.MAX_VALUE;
            String str2 = null;
            int i3 = 0;
            while (i < nt7Var.getChildCount()) {
                View childAt = nt7Var.getChildAt(i);
                if (childAt instanceof xd4) {
                    xd4 xd4Var = (xd4) childAt;
                    if (xd4Var.getMessage() != null && (U = RecyclerView.U(childAt)) >= 0 && U < i2 && childAt.getBottom() > nt7Var.getPaddingTop()) {
                        str2 = M1(xd4Var.getMessage().k);
                        i3 = childAt.getTop() - nt7Var.getPaddingTop();
                        i2 = U;
                    }
                }
                i++;
            }
            i = i3;
            str = str2;
        }
        gj7.w1(this.currentAccount).d4.edit().putLong("news_for_you_viewed", this.i0).putString("news_for_you_post", str).putInt("news_for_you_offset", i).apply();
    }

    public final int S0(int i) {
        int M = nm.M((P0() != 0 ? 60 : 0) + 72) + this.K;
        return i == 2 ? Math.max(M, this.S) : M;
    }

    public final void S1(int i) {
        ot7 ot7Var;
        nt7 nt7Var;
        if (i >= 0) {
            ot7[] ot7VarArr = this.b;
            if (i >= ot7VarArr.length || (nt7Var = (ot7Var = ot7VarArr[i]).h) == null) {
                return;
            }
            if (nt7Var.i3.K0() < 2) {
                ot7Var.h.E0(0);
                return;
            }
            this.b0[i] = null;
            m27 m27Var = ot7Var.i;
            if (m27Var == null) {
                nt7 nt7Var2 = ot7Var.h;
                m27Var = new m27(nt7Var2, nt7Var2.i3);
                ot7Var.i = m27Var;
                m27Var.h = new ps7(this);
                m27Var.i = new xz3(this, (byte) 2);
            }
            m27Var.e(1);
            ot7Var.i.d(0, 0, false, false);
        }
    }

    public final float T0(int i) {
        return Math.max(R0(), ((nm.M(48.0f) + (R0() - nm.M(9.0f))) - nm.M(4.0f)) - U1(i));
    }

    public final void T1(String str) {
        if (str.equals(this.U)) {
            return;
        }
        this.U = str;
        ot7[] ot7VarArr = this.b;
        ot7 ot7Var = ot7VarArr[2];
        ss7 ss7Var = this.V;
        if (ss7Var != null) {
            nm.r(ss7Var);
        }
        this.V = null;
        ot7Var.a.clear();
        ot7Var.b.clear();
        ot7Var.c.clear();
        ot7Var.d.clear();
        z0(2);
        ot7Var.e.clear();
        ot7Var.q = null;
        ot7Var.u = false;
        ot7Var.w = false;
        ot7Var.v = false;
        ot7Var.x = false;
        g2(ot7Var);
        byte b = 1;
        boolean z = this.Q && !TextUtils.isEmpty(this.U);
        if (this.R != z) {
            this.R = z;
            nt7 nt7Var = ot7VarArr[2].h;
            r0(this.x, !z);
            r0(nt7Var, z);
            if (z) {
                nt7Var.B0(0);
            }
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
            duration.addUpdateListener(new vs7(this, (byte) 1));
            duration.start();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ss7 ss7Var2 = new ss7(this, b);
        this.V = ss7Var2;
        nm.i3(ss7Var2, 500L);
    }

    public final int U0() {
        mta mtaVar = this.simpleActionBar;
        return ((a.getCurrentActionBarHeight() - nm.M(48.0f)) / 2) + ((mtaVar == null || !mtaVar.getOccupyStatusBar()) ? 0 : nm.m);
    }

    public final float U1(int i) {
        nt7 nt7Var;
        View m;
        int M = nm.M(48.0f);
        if (i < 0 || i >= 2 || (nt7Var = this.b[i].h) == null || nt7Var.getChildCount() == 0) {
            return 0.0f;
        }
        return (nt7Var.i3.K0() > 0 || (m = nt7Var.i3.m(0)) == null || (nt7Var.Z1 && m.getTranslationY() == 0.0f)) ? M : Math.max(0.0f, Math.min(M, nt7Var.getPaddingTop() - m.getY()));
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

    public final void V1(int i, xa7 xa7Var, boolean z) {
        if (z) {
            O1(M0(i, xa7Var, "feed.likePost", null));
            du2.v(null, 2131747869, u41.b0(this), R.raw.news_thumb_up, 36);
            return;
        }
        yj7 yj7Var = new yj7(new WeakReference(this), new int[]{2}, (byte) 22);
        this.e0.b();
        int i2 = this.currentAccount;
        xe4 M0 = M0(i, xa7Var, "feed.dislikePost", null);
        String i3 = ue4.i(i2);
        if (i3 != null) {
            ue4.e.postRunnable(new u03(M0, yj7Var, i3));
        }
        ju7.m(this.currentAccount, -xa7.E0(xa7Var.k), new aa5((Object) this, (Object) yj7Var, (byte) 15), true);
        ot7 ot7Var = this.b[i];
        if (ot7Var.a.remove(xa7Var)) {
            ot7Var.c.remove(xa7Var);
            g2(ot7Var);
        }
        du2.v(null, 2131747862, u41.b0(this), R.raw.news_thumb_down, 36);
    }

    @Override // dzf
    public final void W() {
        int i = this.T;
        if (this.S == i) {
            return;
        }
        this.S = i;
        h2(false);
    }

    public final void W1(boolean z, boolean z2) {
        ot7[] ot7VarArr;
        if (this.X != z) {
            this.X = z;
            Arrays.fill(this.H0, -1);
            i2(true);
            gj7.g1().edit().putBoolean("news_expanded", z).apply();
            V0();
            int i = 0;
            while (true) {
                ot7VarArr = this.b;
                if (i >= ot7VarArr.length) {
                    break;
                }
                kt7[] kt7VarArr = this.b0;
                if (z2) {
                    kt7 kt7Var = kt7VarArr[i];
                    if (kt7Var != null) {
                        kt7Var.d = false;
                    }
                } else {
                    kt7VarArr[i] = A0(i);
                }
                i++;
            }
            float f = z ? 1.0f : 0.0f;
            Iterator it = this.Z.values().iterator();
            while (it.hasNext()) {
                ((pt7) it.next()).a(f);
            }
            this.Y.a(f);
            if (gj7.w1(this.currentAccount).d4.getBoolean("news_pinch_done", false) || this.C0) {
                return;
            }
            for (int i2 = 0; i2 < 2; i2++) {
                g2(ot7VarArr[i2]);
            }
        }
    }

    public final void X1(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof dq6) {
                    ((dq6) eVar).I.a(z, true);
                }
            }
        }
    }

    @Override // dzf
    public final View Y() {
        return this.fragmentView;
    }

    public final nn0 Y0(boolean z) {
        nn0 nn0Var = new nn0(this.resourceProvider);
        nn0Var.e = new yl7((byte) 5);
        nn0Var.f(285212672, 117440511);
        nn0Var.e(TLObject.FLAG_29, 301989887);
        nn0Var.d(TLObject.FLAG_29, 83886079);
        float O = nm.O(z ? 1.75f : 2.667f);
        float O2 = nm.O(z ? 0.6f : 0.85f);
        nn0Var.n = O;
        nn0Var.r = O2;
        float O3 = nm.O(0.4f);
        float O4 = nm.O(0.4f);
        nn0Var.f = O3;
        nn0Var.h = O4;
        return nn0Var;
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
        ofFloat.addUpdateListener(new vs7(this, (byte) 0));
        this.J.setDuration(350L);
        this.J.setInterpolator(h63.h);
        this.J.start();
        j2(0, true);
        j2(1, true);
        h2(true);
    }

    public final void Z1(gd4 gd4Var) {
        final tt7 ad = gd4Var.getAd();
        if (ad != null) {
            bpc bpcVar = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final g16 L = g16.L(this, gd4Var);
                g16 M = L.M();
                a8 a8Var = null;
                final byte b = 0;
                M.b(R.drawable.msg_arrow_back, ki6.M0(2131753710, null), new dp1(L, b), false);
                M.k();
                byte b2 = 5;
                if (!TextUtils.isEmpty(str)) {
                    String str2 = "";
                    if (str != null) {
                        try {
                            Uri parse = Uri.parse(str);
                            if (parse.getHost() != null) {
                                str = e21.x(parse, null, null, e21.a(parse.getHost()), null);
                            }
                        } catch (Exception unused) {
                        }
                        str2 = str.replaceFirst("(?i)^https?://", "");
                    }
                    M.b(R.drawable.msg_link2, str2, new Runnable(this) { // from class: at7
                        public final /* synthetic */ st7 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            tt7 tt7Var = ad;
                            g16 g16Var = L;
                            st7 st7Var = this.b;
                            switch (b3) {
                                case 0:
                                    g16Var.v();
                                    st7Var.F1(tt7Var);
                                    break;
                                default:
                                    st7Var.s1(g16Var, tt7Var);
                                    break;
                            }
                        }
                    }, false);
                    View C = M.C();
                    if (C instanceof a8) {
                        a8 a8Var2 = (a8) C;
                        a8Var2.setMultiline(false);
                        mn textView = a8Var2.getTextView();
                        textView.setMaxWidth(nm.M(260.0f));
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                    }
                    if (C != null) {
                        C.setOnLongClickListener(new u0(this, ad, b2));
                    }
                }
                String str3 = ad.g;
                if (str3 != null) {
                    M.b(R.drawable.msg_channel, str3, new bt7(this, ad, b), false);
                }
                String str4 = ad.h;
                final byte b3 = 1;
                if (str4 != null) {
                    M.b(R.drawable.msg_info, str4, new bt7(this, ad, b3), false);
                }
                L.b(R.drawable.msg_channel, ki6.M0(2131744701, null), new d30(L, M, (byte) 6), false);
                L.k();
                L.b(R.drawable.msg_copy, ki6.M0(2131751690, null), new bt7(this, ad, (byte) 2), false);
                L.b(R.drawable.msg_info, ki6.M0(2131754939, null), new ss7(this, b2), false);
                if (bpcVar.can_report) {
                    L.b(R.drawable.msg_block2, ki6.M0(2131745792, null), new Runnable(this) { // from class: at7
                        public final /* synthetic */ st7 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            tt7 tt7Var = ad;
                            g16 g16Var = L;
                            st7 st7Var = this.b;
                            switch (b32) {
                                case 0:
                                    g16Var.v();
                                    st7Var.F1(tt7Var);
                                    break;
                                default:
                                    st7Var.s1(g16Var, tt7Var);
                                    break;
                            }
                        }
                    }, false);
                }
                LinearLayout linearLayout = M.I;
                if (linearLayout != null) {
                    a8 a8Var3 = null;
                    for (int i = 0; i < linearLayout.getChildCount(); i++) {
                        if (linearLayout.getChildAt(i) instanceof a8) {
                            if (a8Var == null) {
                                a8Var = (a8) linearLayout.getChildAt(i);
                            }
                            a8Var3 = (a8) linearLayout.getChildAt(i);
                        }
                    }
                    if (a8Var != null) {
                        a8Var.n(12, true, a8Var == a8Var3);
                    }
                    if (a8Var3 != null && a8Var3 != a8Var) {
                        a8Var3.n(12, false, true);
                    }
                }
                int M2 = nm.M(16.0f) + nm.M(8.0f) + (nm.M(48.0f) * (bpcVar.can_report ? 4 : 3));
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                int R0 = R0() + iArr[1];
                int M3 = nm.M(72.0f) + ((this.fragmentView.getRootView().getHeight() - iArr[1]) - this.fragmentView.getHeight()) + this.K;
                int height = (this.fragmentView.getRootView().getHeight() - R0) - M3;
                int width = gd4Var.getWidth();
                int height2 = gd4Var.getHeight();
                float M4 = width - nm.M(16.0f);
                float f = width;
                float z = ss6.z((height - M2) - nm.M(16.0f), height2, M4 / f, 0.3f);
                float M5 = nm.M(22.0f) / z;
                V0();
                L.Z(new lt7(M5, z, getThemedColor(aje.X5)));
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
        ub ubVar = this.I0;
        if (ubVar == null || ubVar.getVisibility() != 0) {
            return;
        }
        this.I0.setVisibility(8);
        this.I0.setBackground(null);
        X1(true);
    }

    public final void a2() {
        mta mtaVar;
        View backButton;
        nt7 nt7Var;
        if (this.h || !(this.fragmentView instanceof FrameLayout) || (mtaVar = this.simpleActionBar) == null || (backButton = mtaVar.getBackButton()) == null || backButton.getVisibility() != 0 || !backButton.isAttachedToWindow()) {
            return;
        }
        ym5 ym5Var = this.F0;
        if (ym5Var != null) {
            ym5Var.f(true);
        }
        ym5 ym5Var2 = new ym5(getParentActivity(), 1);
        ym5Var2.r(true);
        ym5Var2.d = 3500L;
        ym5Var2.a0 = true;
        ym5Var2.e = true;
        ym5Var2.s(12.0f);
        ym5Var2.o(11.0f, 7.15f, 11.0f, 6.85f);
        ym5Var2.x(14.0f);
        ym5Var2.j1 = nm.O(16.0f);
        ym5Var2.H = nm.O(7.0f);
        ym5Var2.I = nm.O(6.0f);
        ym5Var2.k1 = nm.O(2.5f);
        ym5Var2.l1 = nm.O(4.0f);
        this.F0 = ym5Var2;
        ym5Var2.setPadding(Math.round(this.simpleActionBar.getLeft() + backButton.getLeft()), 0, nm.M(8.0f), 0);
        ms1 ms1Var = this.x;
        ot7 ot7Var = this.b[ms1Var != null ? ms1Var.getCurrentPosition() : 0];
        if (Build.VERSION.SDK_INT < 31 || (nt7Var = ot7Var.h) == null) {
            ym5Var2.l(getBaseSimpleGlass().c, null);
        } else {
            ym5Var2.Y0 = nt7Var;
            ym5Var2.invalidate();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131747847, null));
        spannableStringBuilder.setSpan(new a3f(nm.o()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append('\n').append((CharSequence) ki6.M0(2131747846, null));
        ym5Var2.v(spannableStringBuilder);
        ym5Var2.u0 = new yj7(this, ym5Var2, (byte) 20);
        ((FrameLayout) this.fragmentView).addView(ym5Var2, nqh.e(-1, yv7.f2, 55));
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        backButton.getLocationInWindow(iArr);
        this.fragmentView.getLocationInWindow(iArr2);
        float scaleX = ((backButton.getScaleX() * backButton.getWidth()) / 2.0f) + (iArr[0] - iArr2[0]);
        float height = backButton.getHeight() + (iArr[1] - iArr2[1]);
        ym5Var2.q(0.0f, scaleX - ym5Var2.getPaddingLeft());
        ym5Var2.setTranslationY((height - nm.O(1.67f)) + nm.M(4.0f));
        ym5Var2.y();
    }

    public final boolean b1(int i) {
        if (i == 2 && TextUtils.isEmpty(this.U)) {
            return false;
        }
        ot7 ot7Var = this.b[i];
        if ((i != 2 && !ot7Var.E) || !ot7Var.a.isEmpty()) {
            return false;
        }
        if (i == 2 || !ot7Var.y) {
            return ot7Var.t || !ot7Var.u;
        }
        return false;
    }

    public final int b2() {
        byte b = this.n0;
        if (b != 0) {
            return b;
        }
        if (gj7.w1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false) || ju7.b(this.currentAccount) <= 0) {
            return (gj7.w1(this.currentAccount).d4.getBoolean("news_src_folders_answered", false) || ju7.d(this.currentAccount).isEmpty()) ? 0 : 2;
        }
        return 1;
    }

    public final boolean c1() {
        if (this.Y.b()) {
            return true;
        }
        Iterator it = this.Z.values().iterator();
        while (it.hasNext()) {
            if (((pt7) it.next()).b()) {
                return true;
            }
        }
        Iterator it2 = this.a0.values().iterator();
        while (it2.hasNext()) {
            if (((pt7) it2.next()).b()) {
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
            if (obj instanceof xa7) {
                long E0 = xa7.E0(((xa7) obj).k);
                if (hashSet2.add(Long.valueOf(E0)) && ju7.h(this.currentAccount, E0)) {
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
        byte b2 = 11;
        this.simpleActionBar.setActionBarMenuOnItemClick(new fz5(this, b2));
        sta E = this.simpleActionBar.E();
        this.W = E;
        byte b3 = 1;
        this.P = E.a(1, this.X ? R.drawable.news_compact : R.drawable.news_expanded);
        i2(false);
        this.simpleActionBar.setBackButtonImage(R.drawable.news_customize);
        this.simpleActionBar.setBackButtonContentDescription(ki6.M0(2131747857, null));
        sx5 sx5Var = new sx5((byte) 8, context, this);
        ps7 ps7Var = new ps7(this);
        WeakHashMap weakHashMap = fef.a;
        xdf.i(sx5Var, ps7Var);
        int i = aje.X5;
        cke.h(i, getResourceProvider(), sx5Var);
        this.fragmentView = sx5Var;
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.j1.d.add(this);
        }
        ms1 ms1Var = new ms1((byte) 5, context, this);
        this.x = ms1Var;
        ms1Var.setAllowDisallowInterceptTouch(false);
        this.x.setAdapter(new ap0((byte) 4, context, this));
        sx5Var.addView(this.x, nqh.e(-1, -1, yv7.D1));
        ot7[] ot7VarArr = this.b;
        ot7VarArr[2].h = I0(context, 2);
        ot7VarArr[2].h.setAlpha(0.0f);
        ot7VarArr[2].h.setVisibility(8);
        sx5Var.addView(ot7VarArr[2].h, nqh.c(-1.0f, -1));
        di0 baseSimpleGlass = getBaseSimpleGlass();
        ms1 ms1Var2 = this.x;
        mta mtaVar = this.simpleActionBar;
        wie wieVar = this.resourceProvider;
        baseSimpleGlass.n = sx5Var;
        baseSimpleGlass.o = ms1Var2;
        baseSimpleGlass.a.c(ms1Var2);
        baseSimpleGlass.l(sx5Var, mtaVar, wieVar);
        this.simpleActionBar.setButtonsGlassColorProvider(Y0(false));
        getBaseSimpleGlass().p = new ci0(this, sx5Var, (byte) 7);
        getBaseSimpleGlass().o = null;
        it7 it7Var = new it7(this, context);
        this.O = it7Var;
        it7Var.setImportantForAccessibility(2);
        sx5Var.addView(this.O, sx5Var.indexOfChild(this.simpleActionBar), nqh.e(-1, 0, 48));
        mm3 mm3Var = new mm3(context, this.resourceProvider, b3);
        mm3Var.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        mm3Var.setPivotX(0.0f);
        mm3Var.setPivotY(0.0f);
        String M0 = ki6.M0(2131745398, null);
        l7 l7Var = mm3Var.r;
        l7Var.setHint(M0);
        l7Var.setContentDescription(ki6.M0(2131745398, null));
        in0 c = getBaseSimpleGlass().c.c(mm3Var, null, false);
        c.q(Y0(false));
        mm3Var.setupBlurredBackground(c);
        mm3Var.setBlurredBackgroundVisibility(0.0f);
        byte b4 = 15;
        l7Var.setOnFocusChangeListener(new lu0(this, b4));
        mm3Var.setCloseButtonOnClickListener(new ss7(this, b));
        mm3Var.setCloseButtonHideDuration(80L);
        l7Var.addTextChangedListener(new h25(this, b2));
        this.H = mm3Var;
        sx5Var.addView(mm3Var, sx5Var.indexOfChild(this.O), nqh.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        gt7 gt7Var = new gt7(context, this.resourceProvider);
        in0 c2 = getBaseSimpleGlass().c.c(gt7Var, null, false);
        c2.q(Y0(true));
        c2.s(nm.M(18.0f));
        c2.r(nm.M(6.666f));
        gt7Var.setBlurredBackground(c2);
        gt7Var.setPadding(0, nm.M(7.0f), 0, nm.M(7.0f));
        gt7Var.setDelegate(new ae3((Object) this, (byte) 27));
        gt7Var.a(0, 0, ki6.M0(2131747872, null));
        gt7Var.a(1, 1, ki6.M0(2131754355, null));
        gt7Var.J.setItemAnimator(null);
        gt7Var.M.f();
        gt7Var.j(1.0f, 0);
        this.y = gt7Var;
        this.simpleActionBar.addView(gt7Var, nqh.e(-2, -2, 1));
        kn0 kn0Var = this.J0;
        if (kn0Var == null) {
            z65 z65Var = new z65();
            this.a = z65Var;
            z65Var.a(getThemedColor(i));
            kn0 kn0Var2 = new kn0(z65Var, z65Var, z65Var);
            this.J0 = kn0Var2;
            kn0Var = kn0Var2;
        }
        am8 am8Var = new am8(context);
        this.L = am8Var;
        in0 c3 = kn0Var.c(am8Var, new bn0(i, this.resourceProvider), false);
        c3.r(nm.M(8.0f));
        c3.s(nm.M(22.0f));
        this.L.setBackground(c3);
        cxh.b(this.L, 0.02f, 1.2f);
        v61 v61Var = new v61(this.resourceProvider, context, true);
        this.M = v61Var;
        v61Var.setUseWrapContent(true);
        this.M.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        this.M.setRoundRadius(19);
        this.M.i(ki6.M0(2131747858, null), false, true);
        this.M.setShowZero(true);
        this.M.setStateListAnimator(null);
        this.L.addView(this.M, nqh.e(-2, -1, 17));
        this.L.setOnClickListener(new qs7(this, b));
        sx5Var.addView(this.L, nqh.e(-2, 60, 81));
        this.N = null;
        h2(false);
        x1();
        setBulletinDelegate(new tz(this, b4));
        int currentPosition = this.x.getCurrentPosition();
        int i2 = this.k0;
        if (currentPosition != i2) {
            this.l0 = true;
            this.x.setPosition(i2);
            this.l0 = false;
        }
        return sx5Var;
    }

    public final void d2(int i) {
        nt7 nt7Var;
        if (this.h || this.Q || i != 1) {
            return;
        }
        ms1 ms1Var = this.x;
        if (ms1Var == null || ms1Var.getCurrentPosition() == i) {
            ot7 ot7Var = this.b[i];
            HashSet hashSet = ot7Var.f;
            if (hashSet.isEmpty() || (nt7Var = ot7Var.h) == null || nt7Var.getChildCount() == 0) {
                return;
            }
            nt7 nt7Var2 = ot7Var.h;
            int round = Math.round(T0(i));
            int height = nt7Var2.getHeight() - nt7Var2.getPaddingBottom();
            View m = nt7Var2.i3.m(0);
            if (m == null || m.getTop() < round - nm.M(1.0f)) {
                int i2 = -1;
                if (nt7Var2.canScrollVertically(-1)) {
                    for (int i3 = 0; i3 < nt7Var2.getChildCount(); i3++) {
                        View childAt = nt7Var2.getChildAt(i3);
                        int U = RecyclerView.U(childAt);
                        if (U >= 0 && childAt.getTop() >= round - nm.M(1.0f) && childAt.getBottom() <= nm.M(1.0f) + height && (i2 < 0 || U < i2)) {
                            i2 = U;
                        }
                    }
                    if (i2 >= 0) {
                        HashSet hashSet2 = new HashSet();
                        for (int i4 = 0; i4 < i2; i4++) {
                            d3f G = nt7Var2.j3.G(i4);
                            if (G != null) {
                                Object obj = G.H;
                                if (obj instanceof xa7) {
                                    String M1 = M1(((xa7) obj).k);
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
    @Override // uv7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        int size;
        int i5;
        int i6;
        nt7 nt7Var;
        nt7 nt7Var2;
        l0c l0cVar;
        if (i == yv7.Q) {
            y1(1, true);
            return;
        }
        int i7 = yv7.R;
        ot7[] ot7VarArr = this.b;
        if (i == i7) {
            g2(ot7VarArr[0]);
            g2(ot7VarArr[1]);
            v0();
            boolean z = ju7.e(this.currentAccount).c;
            if (this.m0 || this.g0 || z == this.k0) {
                return;
            }
            this.k0 = z ? 1 : 0;
            ms1 ms1Var = this.x;
            if (ms1Var == null || ms1Var.getCurrentPosition() == z) {
                return;
            }
            this.l0 = true;
            this.x.setPosition(z ? 1 : 0);
            this.l0 = false;
            return;
        }
        if (i == yv7.W3) {
            boolean L3 = getMessagesController().L3();
            if (this.t0 != L3) {
                this.t0 = L3;
                g2(ot7VarArr[0]);
                v0();
                return;
            }
            return;
        }
        if (i == yv7.S) {
            kxc kxcVar = (kxc) objArr[0];
            if (kxcVar.filter_id != 0 || (l0cVar = kxcVar.max_position) == null) {
                return;
            }
            ot7 ot7Var = ot7VarArr[1];
            if (d1(l0cVar, ot7Var.J)) {
                ot7Var.J = kxcVar.max_position;
                xl7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new jg7(messagesStorage, ot7Var.I, ot7Var.J, (byte) 9));
                j2(1, true);
                return;
            }
            return;
        }
        if (i == yv7.r) {
            if (gj7.w1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false)) {
                return;
            }
            int b = ju7.b(this.currentAccount);
            if (b != this.B0) {
                this.B0 = b;
                g2(ot7VarArr[1]);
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
        tub O0 = getMessagesController().O0(Long.valueOf(-longValue));
        if (!pe2.V(O0) || pe2.r0(O0)) {
            return;
        }
        ot7 ot7Var2 = ot7VarArr[1];
        boolean z2 = ot7Var2.u;
        ArrayList arrayList = ot7Var2.a;
        if (!z2) {
            return;
        }
        if (ot7Var2.t && ot7Var2.y) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) objArr[1];
        boolean isEmpty = arrayList.isEmpty();
        if (isEmpty || (nt7Var2 = ot7Var2.h) == null || nt7Var2.getChildCount() <= 0) {
            i3 = -1;
        } else {
            i3 = ot7Var2.h.i3.K0();
            View m = i3 >= 0 ? ot7Var2.h.i3.m(i3) : null;
            if (m != null) {
                i4 = m.getTop() - ot7Var2.h.getPaddingTop();
                int size2 = arrayList.size();
                size = arrayList2.size();
                i5 = 0;
                i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList2.get(i6);
                    i6++;
                    TLRPC.Message message = ((xa7) obj).k;
                    if (message != null && message.id > 0 && !(message instanceof TLRPC.TL_messageService) && q0(ot7Var2, message, 0)) {
                        i5++;
                        if (!isEmpty && ot7Var2.J == null) {
                            ot7Var2.f.add(M1(message));
                        }
                    }
                }
                if (i5 <= 0) {
                    int size3 = arrayList.size() - size2;
                    if (isEmpty || size3 <= 0 || (nt7Var = ot7Var2.h) == null) {
                        g2(ot7Var2);
                    } else {
                        nt7Var.j3.O(false);
                        if (i3 >= 0) {
                            ot7Var2.h.i3.g1(i3 + size3, i4);
                        }
                        m2();
                        j2(1, true);
                    }
                    f2(ot7Var2);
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

    @Override // org.telegram.ui.ActionBar.e, cq6
    public final boolean e0(MotionEvent motionEvent, boolean z) {
        if (!f1(z)) {
            ot7[] ot7VarArr = this.b;
            int length = ot7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    nt7 nt7Var = ot7VarArr[i].h;
                    if (vs8.B(nt7Var) && nt7Var.x3) {
                        break;
                    }
                    i++;
                } else if (motionEvent.getPointerCount() <= 1) {
                    if (!this.R) {
                        ms1 ms1Var = this.x;
                        if (ms1Var != null && !ms1Var.s()) {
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

    public final boolean e1(int i, xa7 xa7Var) {
        pt7 pt7Var = (pt7) this.Z.get(I1(i, xa7Var));
        return (pt7Var != null ? pt7Var.b : this.Y.b) > 0.5f;
    }

    public final void e2(int i) {
        ot7 ot7Var;
        nt7 nt7Var;
        zu7 zu7Var;
        if (i != 0 || !zu7.f(this.currentAccount) || (nt7Var = (ot7Var = this.b[i]).h) == null || nt7Var.j3 == null) {
            return;
        }
        int K02 = nt7Var.i3.K0();
        int M0 = ot7Var.h.i3.M0();
        if (K02 >= 0) {
            int size = ot7Var.h.j3.H.size();
            while (true) {
                zu7Var = this.u0;
                byte b = 1;
                if (K02 > M0 || K02 >= size) {
                    break;
                }
                d3f G = ot7Var.h.j3.G(K02);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof xa7) {
                        TLRPC.Message message = ((xa7) obj).k;
                        int i2 = zu7Var.a;
                        if (zu7.d(message) && zu7.f(i2) && !zu7Var.l) {
                            xu7.b(i2).c(new tu7(zu7Var, message, b));
                        }
                    }
                }
                K02++;
            }
            byte b2 = 0;
            int i3 = 0;
            for (int i4 = M0 + 1; i4 < size && i3 < 12; i4++) {
                d3f G2 = ot7Var.h.j3.G(i4);
                if (G2 != null) {
                    Object obj2 = G2.H;
                    if (obj2 instanceof xa7) {
                        TLRPC.Message message2 = ((xa7) obj2).k;
                        int i5 = zu7Var.a;
                        if (zu7.d(message2) && zu7.f(i5) && !zu7Var.l) {
                            String g = zu7.g(message2);
                            if (!zu7Var.c.containsKey(g) && !zu7Var.d.containsKey(g)) {
                                xu7.b(i5).c(new tu7(zu7Var, message2, b2));
                            }
                        }
                        i3++;
                    }
                }
            }
        }
    }

    public final boolean f1(boolean z) {
        nt7 nt7Var;
        ot7 ot7Var;
        if (ki6.a0 != z) {
            return false;
        }
        boolean z2 = this.R;
        ot7[] ot7VarArr = this.b;
        if (z2) {
            ot7Var = ot7VarArr[2];
        } else {
            ms1 ms1Var = this.x;
            if (ms1Var == null) {
                nt7Var = null;
                return vs8.B(nt7Var) && nt7Var.r3;
            }
            ot7Var = ot7VarArr[ms1Var.getCurrentPosition()];
        }
        nt7Var = ot7Var.h;
        if (vs8.B(nt7Var)) {
            return false;
        }
    }

    public final /* synthetic */ void g1(nt7 nt7Var) {
        this.s0 = null;
        if (this.b[1].h != nt7Var) {
            return;
        }
        nt7Var.j3.O(false);
        nt7Var.B0(0);
        nt7Var.setTranslationY(nm.M(12.0f));
        nt7Var.animate().alpha(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(h63.h).withEndAction(null).start();
        this.glassEngine.g();
    }

    public final void g2(ot7 ot7Var) {
        nt7 nt7Var = ot7Var.h;
        if (nt7Var != null) {
            nt7Var.j3.O(true);
        }
        if (ot7Var.h == null || !zu7.f(this.currentAccount)) {
            return;
        }
        byte b = 0;
        int i = 0;
        while (true) {
            ot7[] ot7VarArr = this.b;
            if (i >= ot7VarArr.length) {
                i = -1;
                break;
            } else if (ot7VarArr[i] == ot7Var) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            ot7Var.h.post(new rs7(this, i, b));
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
    public final void h1(int i, ot7 ot7Var, Context context, ArrayList arrayList) {
        boolean z;
        ke4 ke4Var;
        ke4 ke4Var2;
        ke4 ke4Var3;
        ke4 ke4Var4;
        int i2;
        HashSet hashSet;
        boolean z2;
        HashSet hashSet2;
        int i3;
        boolean z3;
        ke4 ke4Var5;
        String str;
        if (i == 2 && TextUtils.isEmpty(this.U)) {
            return;
        }
        ut7 o0 = o0(i);
        boolean z4 = o0 != null;
        HashMap hashMap = new HashMap();
        if (o0 != null) {
            ArrayList arrayList2 = o0.d;
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                tt7 tt7Var = (tt7) obj;
                if (!tt7Var.j && (str = tt7Var.i) != null) {
                    hashMap.put(str, tt7Var);
                }
            }
        }
        fd4 fd4Var = new fd4();
        fd4Var.a = z4;
        fd4Var.c = eeg.a[0];
        fd4Var.d = false;
        fd4Var.b = (byte) 4;
        boolean z5 = X0(ot7Var) && !b1(i);
        if (i == 1 && z5) {
            int b2 = b2();
            if (b2 == 0) {
                z = z4;
                ke4Var = null;
            } else {
                if (b2 == 1) {
                    ke4Var = new ke4("news_sources", "archive");
                    int max = Math.max(1, ju7.b(this.currentAccount));
                    ke4Var.c = ki6.G(max, "NewsSourcesArchive", Integer.valueOf(max));
                    ge4 ge4Var = new ge4(new ss7(this, (byte) 14), ki6.M0(2131747832, null), true);
                    ArrayList arrayList3 = ke4Var.l;
                    arrayList3.add(ge4Var);
                    arrayList3.add(new ge4(new ss7(this, (byte) 15), ki6.M0(2131747833, null), false));
                    z = z4;
                } else {
                    ke4 ke4Var6 = new ke4("news_sources", "folders");
                    ke4Var6.c = ki6.M0(2131747835, null);
                    ArrayList d = ju7.d(this.currentAccount);
                    boolean z6 = this.r0;
                    HashSet hashSet3 = this.o0;
                    if (!z6) {
                        this.r0 = true;
                        hashSet3.clear();
                        if (gj7.w1(this.currentAccount).d4.getBoolean("news_src_folders_answered", false)) {
                            hashSet3.addAll(new HashSet(ju7.e(this.currentAccount).b));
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
                        ni7 ni7Var = (ni7) obj2;
                        ArrayList arrayList4 = d;
                        int i6 = size2;
                        boolean z7 = z4;
                        ke4Var6.i.add(new ie4(ni7Var.b, String.valueOf(ni7Var.a), null));
                        if (hashSet3.contains(Integer.valueOf(ni7Var.a))) {
                            ke4Var6.j.add(String.valueOf(ni7Var.a));
                        }
                        d = arrayList4;
                        size2 = i6;
                        z4 = z7;
                    }
                    z = z4;
                    ke4Var6.k = new ts7(this, (byte) 4);
                    ke4Var = ke4Var6;
                }
                if (this.n0 != 0) {
                    ke4Var.m = new ss7(this, (byte) 16);
                }
            }
        } else {
            z = z4;
            ke4Var = null;
        }
        if (ke4Var != null) {
            arrayList.add(je4.i(ke4Var));
        }
        if (!z5 || i == 2 || (gj7.w1(this.currentAccount).d4.getBoolean("news_pinch_done", false) && !this.C0)) {
            ke4Var2 = null;
        } else {
            boolean z8 = this.C0 ? this.D0 : this.Y.b > 0.5f;
            ke4Var2 = new ke4("news_pinch", "hint");
            ke4Var2.c = ki6.M0(z8 ? 2131747861 : 2131747860, null);
            ke4Var2.g = "pinch";
            ke4Var2.f = Boolean.valueOf(!z8);
            ke4Var2.e = new et7(this, z8);
            ke4Var2.h = new ss7(this, (byte) 7);
            if (this.C0) {
                ke4Var2.m = new ss7(this, (byte) 8);
            }
        }
        if (ke4Var2 != null && this.E0 < 0) {
            this.E0 = this.X ? 1 : 2;
        }
        HashMap hashMap2 = i == 1 ? new HashMap() : null;
        HashSet hashSet5 = i == 0 ? new HashSet(new ArrayList(ju7.e(this.currentAccount).g)) : null;
        if (i == 0 && z5 && ((!gj7.w1(this.currentAccount).d4.getBoolean("news_tr_answered", false) || this.w0) && (this.w0 || getMessagesController().L3()))) {
            ke4Var4 = new ke4("news_translate", !this.v0 ? "ask" : "languages");
            if (this.v0) {
                ke4Var3 = ke4Var2;
                ke4Var4.c = ki6.M0(2131747826, null);
                p0(ke4Var4, this.currentAccount, this.x0);
                ke4Var4.k = new ts7(this, (byte) 3);
            } else {
                String l = zu7.l(this.currentAccount);
                String H0 = yye.H0(l);
                if (H0 != null) {
                    l = H0;
                }
                ke4Var4.c = ki6.a0(null, null, 2131747828, l);
                ke4Var3 = ke4Var2;
                ge4 ge4Var2 = new ge4(new ss7(this, (byte) 9), ki6.M0(2131747825, null), true);
                ArrayList arrayList5 = ke4Var4.l;
                arrayList5.add(ge4Var2);
                arrayList5.add(new ge4(new ss7(this, (byte) 10), ki6.M0(2131747829, null), false));
            }
            if (this.w0) {
                ke4Var4.m = new ss7(this, (byte) 11);
            }
        } else {
            ke4Var3 = ke4Var2;
            ke4Var4 = null;
        }
        ArrayList arrayList6 = ot7Var.a;
        int size3 = arrayList6.size();
        int i7 = 0;
        int i8 = 0;
        while (i8 < size3) {
            Object obj3 = arrayList6.get(i8);
            i8++;
            ArrayList arrayList7 = arrayList6;
            if (obj3 instanceof xa7) {
                xa7 xa7Var = (xa7) obj3;
                if (hashSet5 != null) {
                    i3 = size3;
                    if (hashSet5.contains(Long.valueOf(-xa7.E0(xa7Var.k)))) {
                        arrayList6 = arrayList7;
                        size3 = i3;
                    }
                } else {
                    i3 = size3;
                }
                if (ke4Var3 != null && i7 == this.E0) {
                    arrayList.add(je4.i(ke4Var3));
                    ke4Var3 = null;
                }
                if (ke4Var4 != null && i7 == 3) {
                    arrayList.add(je4.i(ke4Var4));
                    ke4Var4 = null;
                }
                if (hashMap2 != null) {
                    HashSet hashSet6 = this.s0;
                    TLRPC.Message message = xa7Var.k;
                    if (hashSet6 == null) {
                        Boolean bool = (Boolean) hashMap2.get(Long.valueOf(xa7.E0(message)));
                        if (bool == null) {
                            Long valueOf = Long.valueOf(xa7.E0(xa7Var.k));
                            hashSet2 = hashSet5;
                            ke4Var5 = ke4Var4;
                            z3 = z5;
                            Boolean valueOf2 = Boolean.valueOf(ju7.h(this.currentAccount, xa7.E0(xa7Var.k)));
                            hashMap2.put(valueOf, valueOf2);
                            bool = valueOf2;
                        } else {
                            hashSet2 = hashSet5;
                            ke4Var5 = ke4Var4;
                            z3 = z5;
                        }
                    } else if (hashSet6.contains(Long.valueOf(xa7.E0(message)))) {
                        hashSet2 = hashSet5;
                        ke4Var5 = ke4Var4;
                        z3 = z5;
                    }
                    ke4Var4 = ke4Var5;
                }
                hashSet2 = hashSet5;
                ke4Var5 = ke4Var4;
                z3 = z5;
                ArrayList arrayList8 = (ArrayList) ot7Var.c.get(xa7Var);
                int i9 = qd4.b;
                d3f M = d3f.M(qd4.class);
                M.H = xa7Var;
                M.I = arrayList8 == null ? null : new ArrayList(arrayList8);
                M.d = xa7Var.j1();
                M.C = xa7.E0(xa7Var.k);
                arrayList.add(M);
                i7++;
                tt7 tt7Var2 = (!z || hashMap.isEmpty()) ? null : (tt7) hashMap.get(M1(xa7Var.k));
                if (tt7Var2 != null) {
                    int i10 = cd4.b;
                    d3f M2 = d3f.M(cd4.class);
                    M2.H = tt7Var2;
                    M2.I = fd4Var;
                    M2.d = (int) (-(tt7Var2.a + 1000));
                    arrayList.add(M2);
                }
                ke4Var4 = ke4Var5;
            } else {
                hashSet2 = hashSet5;
                i3 = size3;
                z3 = z5;
                ArrayList arrayList9 = this.c;
                if (!arrayList9.isEmpty()) {
                    ArrayList j = ju7.j(arrayList9);
                    ts7 ts7Var = new ts7(this, (byte) 2);
                    int i11 = hd4.b;
                    d3f M3 = d3f.M(hd4.class);
                    M3.H = new id4(j, this.d, ts7Var);
                    arrayList.add(M3);
                } else if (this.r) {
                    arrayList.add(d3f.e(-2, ki6.M0(2131745613, null)));
                }
            }
            arrayList6 = arrayList7;
            size3 = i3;
            hashSet5 = hashSet2;
            z5 = z3;
        }
        boolean z9 = z5;
        if (b1(i)) {
            if (ot7Var.r == null) {
                kp4 kp4Var = new kp4(context, this.resourceProvider);
                ot7Var.r = kp4Var;
                kp4Var.setViewType(39);
                z2 = false;
                ot7Var.r.setIsSingleCell(false);
            } else {
                z2 = false;
            }
            arrayList.add(d3f.r(ot7Var.r, z2));
        } else if ((i == 2 || (!ot7Var.y && ot7Var.E)) && (ot7Var.t || !ot7Var.u)) {
            arrayList.add(d3f.q(-10, 39));
        } else if (ot7Var.w) {
            ViewGroup viewGroup = ot7Var.q;
            if (viewGroup == null) {
                viewGroup = i == 2 ? H0(context) : G0(context, ot7Var.s);
                ot7Var.q = viewGroup;
            }
            arrayList.add(d3f.r(viewGroup, true));
        } else {
            if (i == 1 && z9 && !ot7Var.t && ot7Var.u) {
                int size4 = arrayList.size();
                int i12 = 0;
                while (i12 < size4) {
                    Object obj4 = arrayList.get(i12);
                    i12++;
                    if (((d3f) obj4).H instanceof xa7) {
                    }
                }
                ViewGroup viewGroup2 = ot7Var.q;
                if (viewGroup2 == null) {
                    viewGroup2 = G0(context, ot7Var.s);
                    ot7Var.q = viewGroup2;
                }
                d3f d3fVar = new d3f(-1);
                d3fVar.c = viewGroup2;
                d3fVar.A = -2;
                arrayList.add(d3fVar);
            }
            if (!ot7Var.t && ot7Var.u) {
                if (!arrayList.isEmpty()) {
                    i2 = ot7Var.v ? 2 : 2;
                }
                if (ot7Var.q == null) {
                    ot7Var.q = i == i2 ? H0(context) : G0(context, ot7Var.s);
                }
                if (arrayList.isEmpty()) {
                    arrayList.add(d3f.r(ot7Var.q, true));
                } else {
                    ((d3f) h50.g(1, arrayList)).j = true;
                    ViewGroup viewGroup3 = ot7Var.q;
                    d3f d3fVar2 = new d3f(-1);
                    d3fVar2.c = viewGroup3;
                    d3fVar2.A = -2;
                    arrayList.add(d3fVar2);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            ((d3f) h50.g(1, arrayList)).j = true;
        }
        if (i == 0) {
            HashSet hashSet7 = new HashSet();
            int size5 = arrayList.size();
            int i13 = 0;
            while (i13 < size5) {
                Object obj5 = arrayList.get(i13);
                i13++;
                Object obj6 = ((d3f) obj5).H;
                if (obj6 instanceof xa7) {
                    hashSet7.add(zu7.g(((xa7) obj6).k));
                }
            }
            zu7 zu7Var = this.u0;
            HashSet hashSet8 = zu7Var.e;
            ArrayList arrayList10 = zu7Var.g;
            int i14 = zu7Var.a;
            String l2 = zu7.l(i14);
            ArrayList arrayList11 = zu7Var.i;
            for (int size6 = arrayList11.size() - 1; size6 >= 0; size6--) {
                TLRPC.Message message2 = (TLRPC.Message) arrayList11.get(size6);
                if (!hashSet7.contains(zu7.g(message2))) {
                    arrayList11.remove(size6);
                    hashSet8.remove(zu7.a(message2, l2));
                    int i15 = zu7Var.k;
                    String str2 = message2.message;
                    zu7Var.k = i15 - (str2 == null ? 0 : str2.length());
                }
            }
            if (arrayList11.isEmpty()) {
                zu7Var.k = 0;
                su7 su7Var = zu7Var.j;
                if (su7Var != null) {
                    nm.r(su7Var);
                    zu7Var.j = null;
                }
            }
            for (int size7 = arrayList10.size() - 1; size7 >= 0; size7--) {
                uu7 uu7Var = (uu7) arrayList10.get(size7);
                int i16 = 0;
                while (true) {
                    ArrayList arrayList12 = uu7Var.a;
                    hashSet = uu7Var.c;
                    if (i16 >= arrayList12.size()) {
                        break;
                    }
                    String str3 = uu7Var.b[i16];
                    if (hashSet.contains(str3) && !hashSet7.contains(zu7.g((TLRPC.Message) uu7Var.a.get(i16)))) {
                        hashSet.remove(str3);
                        hashSet8.remove(str3);
                    }
                    i16++;
                }
                if (hashSet.isEmpty()) {
                    uu7Var.e = true;
                    arrayList10.remove(size7);
                    ConnectionsManager.getInstance(i14).cancelRequest(uu7Var.d, true);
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
                String M0 = ki6.M0((i2 != 2 || i2 == 3) ? 2131747834 : 2131747858, null);
                this.M.i(M0, z, true);
                this.M.c(size, z);
                this.L.setContentDescription(M0 + ", " + size);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.L.getLayoutParams();
                layoutParams.bottomMargin = nm.M(72.0f) + this.K;
                this.L.setLayoutParams(layoutParams);
            }
            this.N = Boolean.valueOf(z2);
            this.L.animate().cancel();
            if (z && z3) {
                am8 am8Var = this.L;
                if (z2) {
                    if (am8Var.getVisibility() != 0) {
                        this.L.setAlpha(0.0f);
                        this.L.setScaleX(0.7f);
                        this.L.setScaleY(0.7f);
                        this.L.setTranslationY(nm.M(10.0f));
                    }
                    this.L.setVisibility(0);
                    this.L.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(h63.h).withEndAction(null).start();
                } else {
                    am8Var.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(nm.M(10.0f)).setDuration(320L).setInterpolator(h63.h).withEndAction(new ss7(this, (byte) 17)).start();
                }
            } else {
                this.L.setAlpha(z2 ? 1.0f : 0.0f);
                this.L.setScaleX(z2 ? 1.0f : 0.7f);
                this.L.setScaleY(z2 ? 1.0f : 0.7f);
                this.L.setTranslationY(z2 ? 0.0f : nm.M(10.0f));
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
            String M02 = ki6.M0((i22 != 2 || i22 == 3) ? 2131747834 : 2131747858, null);
            this.M.i(M02, z, true);
            this.M.c(size2, z);
            this.L.setContentDescription(M02 + ", " + size2);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.L.getLayoutParams();
            layoutParams2.bottomMargin = nm.M(72.0f) + this.K;
            this.L.setLayoutParams(layoutParams2);
        }
        int i4 = 0;
        while (true) {
            ot7[] ot7VarArr = this.b;
            if (i4 >= ot7VarArr.length) {
                return;
            }
            ot7 ot7Var = ot7VarArr[i4];
            if (ot7Var.h != null && ot7Var.h.getPaddingBottom() != (S0 = S0(i4))) {
                nt7 nt7Var = ot7Var.h;
                nt7Var.setPadding(0, nt7Var.getPaddingTop(), 0, S0);
                ViewGroup viewGroup = ot7Var.q;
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
    public final void i1(int i, ot7 ot7Var, d3f d3fVar, View view, Float f, Float f2) {
        int i2 = 0;
        if (view instanceof gd4) {
            gd4 gd4Var = (gd4) view;
            float floatValue = f.floatValue();
            float floatValue2 = f2.floatValue();
            float f3 = gd4Var.T;
            dd4 dd4Var = gd4Var.V;
            float f4 = dd4Var.i;
            dd4 dd4Var2 = gd4Var.W;
            float V1 = nm.V1(f4, dd4Var2.i, f3);
            float V12 = nm.V1(dd4Var.j, dd4Var2.j, f3);
            RectF rectF = gd4Var.y;
            rectF.set(V1 - nm.M(8.0f), V12 - nm.M(16.0f), V1 + gd4Var.e0 + nm.M(8.0f), V12 + nm.M(16.0f));
            if (rectF.contains(floatValue, floatValue2)) {
                i2 = 1;
            } else if (f3 > 0.5f && gd4Var.N.b != 4) {
                gd4Var.c(rectF, f3);
                if (!rectF.contains(floatValue, floatValue2) && (!gd4Var.a() || gd4Var.N.b != 3 || !gd4Var.k0.contains(floatValue, floatValue2))) {
                    int i3 = 0;
                    while (true) {
                        RectF[] rectFArr = dd4Var2.e;
                        if (i3 >= rectFArr.length) {
                            break;
                        }
                        gd4.l(f3, rectF, dd4Var.e[i3], rectFArr[i3]);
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
                Z1(gd4Var);
                return;
            }
            if (i2 == 1) {
                lk5.V0(getParentActivity(), this, this.resourceProvider, null);
                return;
            }
            tt7 ad = gd4Var.getAd();
            if (ad != null) {
                F1(ad);
                return;
            }
            return;
        }
        Object obj = d3fVar.H;
        int i4 = -1;
        if (!(obj instanceof xa7)) {
            int i5 = d3fVar.d;
            if (i5 == -1) {
                y1(i, ot7Var.z);
                return;
            } else {
                if (i5 == -2) {
                    x1();
                    return;
                }
                return;
            }
        }
        xa7 xa7Var = (xa7) obj;
        xd4 xd4Var = view instanceof xd4 ? (xd4) view : null;
        if (xd4Var != null) {
            float floatValue3 = f.floatValue();
            float floatValue4 = f2.floatValue();
            od4 od4Var = xd4Var.O;
            if (xd4Var.h0 >= 1.0f && od4Var.getVisibility() == 0 && floatValue4 >= od4Var.getTop() && floatValue4 <= od4Var.getBottom()) {
                float scrollX = (floatValue3 + od4Var.getScrollX()) - xd4.n();
                int i6 = 0;
                while (true) {
                    int[] iArr = xd4Var.K0;
                    if (i6 >= iArr.length) {
                        break;
                    }
                    if (scrollX >= iArr[i6] && scrollX <= r11 + xd4Var.L0[i6]) {
                        i4 = i6;
                        break;
                    }
                    i6++;
                }
            }
        }
        if (i4 >= 0) {
            ArrayList arrayList = new ArrayList(xd4Var.getMedia());
            if (i4 >= arrayList.size() || getParentActivity() == null) {
                return;
            }
            String f5 = ue4.f((xa7) arrayList.get(i4));
            xa7 message = xd4Var.getMessage();
            xe4 M0 = f5 != null ? M0(i, message, "open_media", f5) : null;
            xa7 xa7Var2 = (xa7) arrayList.get(0);
            PhotoViewer.s0().U1(null, this, null);
            if (!PhotoViewer.s0().o1(arrayList, i4, xa7.E0(xa7Var2.k), 0L, 0L, new ft7(this, i, message)) || M0 == null) {
                return;
            }
            x0(M0, true, null);
            return;
        }
        if (xd4Var != null && xd4Var.h0 > 0.5f && xd4Var.b0 && xd4Var.G0 > xd4Var.H0 && xd4Var.i0 < 1.0f) {
            if (xd4Var.getParent() instanceof View) {
                View view2 = (View) xd4Var.getParent();
                float showMoreBottom = xd4Var.getShowMoreBottom() + xd4Var.getY();
                if (showMoreBottom <= view2.getHeight() - view2.getPaddingBottom()) {
                }
            }
            String I1 = I1(i, xa7Var);
            HashMap hashMap = this.a0;
            pt7 pt7Var = (pt7) hashMap.get(I1);
            if (pt7Var == null || pt7Var.b < 1.0f) {
                O1(M0(i, xa7Var, "expand", null));
            }
            if (pt7Var == null) {
                pt7Var = new pt7(this, 0.0f, 0.0f);
                hashMap.put(I1, pt7Var);
            }
            pt7Var.a(1.0f);
            return;
        }
        Bundle bundle = new Bundle();
        long E0 = xa7.E0(xa7Var.k);
        bundle.putLong(E0 < 0 ? "chat_id" : "user_id", Math.abs(E0));
        bundle.putInt("message_id", xa7Var.j1());
        bundle.putBoolean("from_news", true);
        if (getMessagesController().C(bundle, this, null, null)) {
            B0(i, xa7Var);
            yv1 yv1Var = new yv1(bundle);
            yv1Var.Kb = xa7Var;
            this.e0.b();
            K1(yv1Var, i, xa7Var);
            presentFragment(yv1Var);
        }
    }

    public final void i2(boolean z) {
        tta ttaVar = this.P;
        if (ttaVar != null) {
            ttaVar.setContentDescription(ki6.M0(this.X ? 2131747876 : 2131747873, null));
            sa9 iconView = this.P.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.z0 == null) {
                pa9 pa9Var = new pa9(R.raw.media_shrink, nm.M(24.0f), nm.M(24.0f));
                pa9Var.N(iconView);
                pa9Var.F(true);
                pa9Var.h = true;
                pa9Var.G(0);
                this.z0 = pa9Var;
                pa9 pa9Var2 = new pa9(R.raw.media_enlarge, nm.M(24.0f), nm.M(24.0f));
                pa9Var2.N(iconView);
                pa9Var2.F(true);
                pa9Var2.h = true;
                pa9Var2.G(0);
                this.A0 = pa9Var2;
            }
            pa9 pa9Var3 = this.X ? this.A0 : this.z0;
            if (!z || (Build.VERSION.SDK_INT >= 26 && !ValueAnimator.areAnimatorsEnabled())) {
                pa9Var3.stop();
                pa9Var3.J(pa9Var3.e[0] - 1, false, false);
                iconView.setImageDrawable(pa9Var3);
            } else {
                this.z0.I(0);
                this.A0.I(0);
                iconView.setImageDrawable(pa9Var3);
                pa9Var3.start();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final Boolean j1(final int i, d3f d3fVar, View view) {
        final xa7 xa7Var;
        g16 g16Var;
        final int i2;
        Bundle bundle;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        int i3;
        final st7 st7Var = this;
        if (view instanceof gd4) {
            st7Var.Z1((gd4) view);
            return Boolean.TRUE;
        }
        Object obj = d3fVar.H;
        if (!(obj instanceof xa7) || !(view instanceof xd4)) {
            return Boolean.FALSE;
        }
        xd4 xd4Var = (xd4) view;
        final xa7 xa7Var2 = (xa7) obj;
        ArrayList arrayList = (ArrayList) d3fVar.I;
        pt7 pt7Var = (pt7) st7Var.Z.get(I1(i, xa7Var2));
        if (pt7Var == null) {
            pt7Var = st7Var.Y;
        }
        if (!pt7Var.b() && st7Var.fragmentView != null) {
            final byte b = 1;
            final byte b2 = 0;
            boolean z = i != 1;
            if (arrayList == null || arrayList.isEmpty()) {
                arrayList = new ArrayList(Collections.singletonList(xa7Var2));
            }
            final ArrayList arrayList2 = arrayList;
            if (st7Var.e1(i, xa7Var2)) {
                final g16 K = g16.K(st7Var, xd4Var);
                if (z) {
                    final byte b3 = 0;
                    Runnable runnable = new Runnable(st7Var) { // from class: xs7
                        public final /* synthetic */ st7 b;

                        {
                            this.b = st7Var;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            xa7 xa7Var3 = xa7Var2;
                            int i4 = i;
                            g16 g16Var2 = K;
                            st7 st7Var2 = this.b;
                            st7Var2.getClass();
                            switch (b4) {
                                case 0:
                                    g16Var2.v();
                                    st7Var2.V1(i4, xa7Var3, true);
                                    break;
                                default:
                                    g16Var2.B = true;
                                    g16Var2.v();
                                    st7Var2.V1(i4, xa7Var3, false);
                                    break;
                            }
                        }
                    };
                    final byte b4 = 1;
                    st7Var = this;
                    Runnable runnable2 = new Runnable(st7Var) { // from class: xs7
                        public final /* synthetic */ st7 b;

                        {
                            this.b = st7Var;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b42 = b4;
                            xa7 xa7Var3 = xa7Var2;
                            int i4 = i;
                            g16 g16Var2 = K;
                            st7 st7Var2 = this.b;
                            st7Var2.getClass();
                            switch (b42) {
                                case 0:
                                    g16Var2.v();
                                    st7Var2.V1(i4, xa7Var3, true);
                                    break;
                                default:
                                    g16Var2.B = true;
                                    g16Var2.v();
                                    st7Var2.V1(i4, xa7Var3, false);
                                    break;
                            }
                        }
                    };
                    g16Var = K;
                    i2 = i;
                    xa7Var = xa7Var2;
                    g16Var.q(st7Var.N0(22, runnable, runnable2));
                    g16Var.k();
                } else {
                    xa7Var = xa7Var2;
                    g16Var = K;
                    i2 = i;
                }
                final String L0 = st7Var.L0(i2, xa7Var);
                if (L0 != null) {
                    boolean[] zArr = new boolean[1];
                    g16Var.b(R.drawable.msg_block2, ki6.a0(null, null, zArr[0] ? 2131751280 : 2131751279, yye.G0(L0, zArr, null)), new Runnable(st7Var) { // from class: ys7
                        public final /* synthetic */ st7 b;

                        {
                            this.b = st7Var;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b2;
                            String str = L0;
                            st7 st7Var2 = this.b;
                            switch (b5) {
                                case 0:
                                    st7Var2.K0(str);
                                    break;
                                default:
                                    st7Var2.K0(str);
                                    break;
                            }
                        }
                    }, false);
                    g16Var.H();
                }
                final byte b5 = 0;
                g16Var.b(R.drawable.msg_share, ki6.M0(2131745015, null), new Runnable(st7Var) { // from class: zs7
                    public final /* synthetic */ st7 b;

                    {
                        this.b = st7Var;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b5) {
                            case 0:
                                this.b.Q0(i2, xa7Var, arrayList2);
                                break;
                            default:
                                this.b.Q0(i2, xa7Var, arrayList2);
                                break;
                        }
                    }
                }, false);
                int[] iArr = new int[2];
                st7Var.fragmentView.getLocationInWindow(iArr);
                int R0 = st7Var.R0() + iArr[1];
                int M = nm.M(72.0f) + ((st7Var.fragmentView.getRootView().getHeight() - iArr[1]) - st7Var.fragmentView.getHeight()) + st7Var.K;
                float M2 = (r2 - nm.M(16.0f)) / xd4Var.getWidth();
                float M3 = nm.M(22.0f) / M2;
                g16Var.Z(new lt7(M3, M2, st7Var.getThemedColor(aje.X5)));
                g16Var.C = nm.M(22.0f);
                g16Var.y = true;
                g16Var.z = true;
                g16Var.D = 0.5f;
                g16Var.l = (int) M3;
                g16Var.k = 0;
                g16Var.u = true;
                g16Var.v = true;
                g16Var.S = true;
                g16Var.b0 = M2;
                g16Var.c0 = true;
                g16Var.a0 = true;
                g16Var.W = R0;
                g16Var.X = M;
                g16Var.o0 = true;
                g16Var.g0 = true;
                g16Var.c0();
            } else if (st7Var.getParentActivity() != null) {
                Point point = nm.q;
                if (point.x <= point.y) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("chat_id", -xa7.E0(xa7Var2.k));
                    bundle2.putInt("message_id", xa7Var2.j1());
                    if (st7Var.getMessagesController().C(bundle2, st7Var, null, null)) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, st7Var.resourceProvider, st7Var.getParentActivity());
                        if (z) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.a(st7Var.N0(12, new Runnable(st7Var) { // from class: dt7
                                public final /* synthetic */ st7 b;

                                {
                                    this.b = st7Var;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b2;
                                    xa7 xa7Var3 = xa7Var2;
                                    int i4 = i;
                                    st7 st7Var2 = this.b;
                                    switch (b6) {
                                        case 0:
                                            st7Var2.finishPreviewFragment();
                                            st7Var2.V1(i4, xa7Var3, true);
                                            break;
                                        default:
                                            st7Var2.finishPreviewFragment();
                                            st7Var2.V1(i4, xa7Var3, false);
                                            break;
                                    }
                                }
                            }, new Runnable(st7Var) { // from class: dt7
                                public final /* synthetic */ st7 b;

                                {
                                    this.b = st7Var;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b;
                                    xa7 xa7Var3 = xa7Var2;
                                    int i4 = i;
                                    st7 st7Var2 = this.b;
                                    switch (b6) {
                                        case 0:
                                            st7Var2.finishPreviewFragment();
                                            st7Var2.V1(i4, xa7Var3, true);
                                            break;
                                        default:
                                            st7Var2.finishPreviewFragment();
                                            st7Var2.V1(i4, xa7Var3, false);
                                            break;
                                    }
                                }
                            }), nqh.o(-1, 64));
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new j8(st7Var.getParentActivity(), st7Var.resourceProvider), nqh.o(-1, 8));
                        }
                        final String L02 = st7Var.L0(i, xa7Var2);
                        if (L02 != null) {
                            boolean z2 = !z;
                            boolean[] zArr2 = new boolean[1];
                            String a0 = ki6.a0(null, null, zArr2[0] ? 2131751280 : 2131751279, yye.G0(L02, zArr2, null));
                            Runnable runnable3 = new Runnable(st7Var) { // from class: ys7
                                public final /* synthetic */ st7 b;

                                {
                                    this.b = st7Var;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b;
                                    String str = L02;
                                    st7 st7Var2 = this.b;
                                    switch (b52) {
                                        case 0:
                                            st7Var2.K0(str);
                                            break;
                                        default:
                                            st7Var2.K0(str);
                                            break;
                                    }
                                }
                            };
                            i3 = 2131745015;
                            bundle = bundle2;
                            a8 L1 = L1(actionBarPopupWindow$ActionBarPopupWindowLayout2, z2, false, R.drawable.msg_block2, a0, runnable3);
                            actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                            L1.setMultiline(false);
                        } else {
                            bundle = bundle2;
                            actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                            i3 = 2131745015;
                        }
                        final byte b6 = 1;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        L1(actionBarPopupWindow$ActionBarPopupWindowLayout3, !z && L02 == null, true, R.drawable.msg_share, ki6.M0(i3, null), new Runnable(this) { // from class: zs7
                            public final /* synthetic */ st7 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                switch (b6) {
                                    case 0:
                                        this.b.Q0(i, xa7Var2, arrayList2);
                                        break;
                                    default:
                                        this.b.Q0(i, xa7Var2, arrayList2);
                                        break;
                                }
                            }
                        });
                        V0();
                        View view2 = this.fragmentView;
                        if (view2 != null && view2.getWidth() != 0) {
                            if (this.I0 == null) {
                                ub ubVar = new ub((byte) 23, getParentActivity(), this);
                                this.I0 = ubVar;
                                ubVar.setForeground(new ColorDrawable(ro2.p(getThemedColor(aje.X5), 100)));
                                this.I0.setImportantForAccessibility(2);
                                this.I0.setOnClickListener(new qs7(this, (byte) 1));
                                ((FrameLayout) this.fragmentView).addView(this.I0, nqh.c(-1.0f, -1));
                            }
                            int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
                            int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
                            Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                            createBitmap.eraseColor(getThemedColor(aje.X5));
                            Canvas canvas = new Canvas(createBitmap);
                            canvas.scale(0.11111111f, 0.11111111f);
                            this.I0.setVisibility(8);
                            this.fragmentView.draw(canvas);
                            Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / yv7.J2));
                            this.I0.setBackground(new BitmapDrawable(getParentActivity().getResources(), createBitmap));
                            this.I0.setAlpha(0.0f);
                            this.I0.setVisibility(0);
                            this.I0.bringToFront();
                            X1(false);
                        }
                        B0(i, xa7Var2);
                        yv1 yv1Var = new yv1(bundle);
                        if (presentFragmentAsPreviewWithMenu(yv1Var, actionBarPopupWindow$ActionBarPopupWindowLayout3)) {
                            yv1Var.sa = true;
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
        ot7[] ot7VarArr = this.b;
        ot7 ot7Var = ot7VarArr[i];
        if (ot7Var.l == null) {
            return;
        }
        if (!this.Q) {
            boolean z3 = ot7Var.H;
            if (i == 0) {
                if (z3) {
                    str = ki6.M0(2131747865, null);
                }
            } else if (z3) {
                str = ki6.M0(2131747865, null);
            } else if (ot7Var.h != null) {
                ot7 ot7Var2 = ot7VarArr[1];
                nt7 nt7Var = ot7Var2.h;
                int i2 = -1;
                if (nt7Var != null && nt7Var.getChildCount() != 0) {
                    int round = Math.round(T0(1));
                    for (int i3 = 0; i3 < ot7Var2.h.getChildCount(); i3++) {
                        View childAt = ot7Var2.h.getChildAt(i3);
                        ot7Var2.h.getClass();
                        int U = RecyclerView.U(childAt);
                        if (U >= 0 && childAt.getBottom() > nm.M(1.0f) + round && (i2 < 0 || U < i2)) {
                            i2 = U;
                        }
                    }
                }
                if (i2 > 0) {
                    int i4 = 0;
                    for (int i5 = 0; i5 < i2; i5++) {
                        d3f G = ot7Var.h.j3.G(i5);
                        if (G != null) {
                            Object obj = G.H;
                            if (obj instanceof xa7) {
                                TLRPC.Message message = ((xa7) obj).k;
                                if (ot7Var.J != null) {
                                    l0c l0cVar = new l0c();
                                    l0cVar.date = message.date;
                                    l0cVar.id = message.id;
                                    if (!d1(l0cVar, ot7Var.J)) {
                                    }
                                    i4++;
                                } else {
                                    if (!ot7Var.f.contains(M1(message))) {
                                    }
                                    i4++;
                                }
                            }
                        }
                    }
                    if (i4 > 0) {
                        str = ki6.a0(null, null, 2131747864, Integer.valueOf(i4));
                    }
                }
            }
            z2 = str != null;
            if (z2) {
                TextView textView = ot7Var.o;
                if (textView != null && !TextUtils.equals(textView.getText(), str)) {
                    ot7Var.o.setText(str);
                    qt7 qt7Var = ot7Var.l;
                    if (qt7Var.isInLayout()) {
                        qt7Var.post(new av6(qt7Var, (byte) 23));
                    }
                }
                ot7Var.l.setContentDescription(str);
            }
            bool = ot7Var.p;
            if (bool == null && bool.booleanValue() == z2) {
                return;
            }
            ot7Var.p = Boolean.valueOf(z2);
            ot7Var.l.animate().cancel();
            qt7 qt7Var2 = ot7Var.l;
            if (z) {
                qt7Var2.setAlpha(z2 ? 1.0f : 0.0f);
                ot7Var.l.setScaleX(z2 ? 1.0f : 0.7f);
                ot7Var.l.setScaleY(z2 ? 1.0f : 0.7f);
                ot7Var.l.setTranslationY(z2 ? 0.0f : -nm.M(10.0f));
                ot7Var.l.setVisibility(z2 ? 0 : 4);
                return;
            }
            if (!z2) {
                qt7Var2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(-nm.M(10.0f)).setDuration(320L).setInterpolator(h63.h).withEndAction(new av6(ot7Var, (byte) 25)).start();
                return;
            }
            if (qt7Var2.getVisibility() != 0) {
                ot7Var.l.setAlpha(0.0f);
                ot7Var.l.setScaleX(0.7f);
                ot7Var.l.setScaleY(0.7f);
                ot7Var.l.setTranslationY(-nm.M(10.0f));
            }
            ot7Var.l.setVisibility(0);
            ot7Var.l.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(h63.h).withEndAction(null).start();
            return;
        }
        str = null;
        if (str != null) {
        }
        if (z2) {
        }
        bool = ot7Var.p;
        if (bool == null) {
        }
        ot7Var.p = Boolean.valueOf(z2);
        ot7Var.l.animate().cancel();
        qt7 qt7Var22 = ot7Var.l;
        if (z) {
        }
    }

    @Override // cq6
    public final d75 k() {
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
            mud mudVar = new mud();
            mudVar.category_ids.addAll(hashSet);
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(mudVar, new eh7(this, mudVar, b2)), this.classGuid);
            return;
        }
        if (this.n0 == 0) {
            if (this.s0 == null) {
                this.s0 = c2();
            }
            HashSet hashSet2 = new HashSet();
            ArrayList d = ju7.d(this.currentAccount);
            int size = d.size();
            int i = 0;
            while (i < size) {
                Object obj = d.get(i);
                i++;
                hashSet2.add(Integer.valueOf(((ni7) obj).a));
            }
            HashSet hashSet3 = new HashSet(this.o0);
            hashSet3.retainAll(hashSet2);
            ju7.n(this.currentAccount, hashSet2, hashSet3);
            this.n0 = (byte) 2;
            g2(this.b[1]);
            h2(true);
            ju7.l(this.currentAccount, new ts7(this, b));
        }
    }

    public final void k2(int i) {
        FrameLayout frameLayout;
        if ((i == 0 || i == 1) && (frameLayout = this.b[i].k) != null) {
            frameLayout.setTranslationY(T0(i) - nm.M(4.0f));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ void l1(TLObject tLObject, ot7 ot7Var) {
        int i;
        int i2;
        ArrayList arrayList;
        boolean z;
        nt7 nt7Var;
        if (this.h) {
            return;
        }
        if (tLObject instanceof w7d) {
            ju7.a(this.currentAccount, ju7.p((w7d) tLObject));
        }
        ot7Var.F = false;
        ArrayList arrayList2 = ot7Var.a;
        if (ot7Var.t && ot7Var.y) {
            return;
        }
        boolean X0 = X0(ot7Var);
        if (X0 && (nt7Var = ot7Var.h) != null) {
            if (nt7Var.getChildCount() > 0) {
                i = ot7Var.h.i3.K0();
                View m = i >= 0 ? ot7Var.h.i3.m(i) : null;
                if (m != null) {
                    i2 = m.getTop() - ot7Var.h.getPaddingTop();
                }
            } else {
                i = 0;
                i2 = 0;
            }
            if (tLObject instanceof x7d) {
                return;
            }
            x7d x7dVar = (x7d) tLObject;
            y0(x7dVar.users, x7dVar.chats);
            l0c l0cVar = x7dVar.read_max_position;
            if (l0cVar != null && d1(l0cVar, ot7Var.J)) {
                ot7Var.J = x7dVar.read_max_position;
            }
            ArrayList<TLRPC.Message> arrayList3 = x7dVar.messages;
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
                    HashSet hashSet = ot7Var.b;
                    StringBuilder sb = new StringBuilder();
                    arrayList = arrayList2;
                    sb.append(xa7.E0(message2));
                    sb.append(":");
                    sb.append(message2.id);
                    if (hashSet.contains(sb.toString())) {
                        z = true;
                        break;
                    }
                }
                arrayList2 = arrayList;
            }
            if (X0 && !z && x7dVar.messages.size() >= 30) {
                ot7Var.H = true;
                j2(1, true);
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList<TLRPC.Message> arrayList5 = x7dVar.messages;
            int size2 = arrayList5.size();
            int i4 = 0;
            int i5 = 0;
            while (i5 < size2) {
                TLRPC.Message message3 = arrayList5.get(i5);
                i5++;
                TLRPC.Message message4 = message3;
                int size3 = arrayList.size();
                if (q0(ot7Var, message4, i4)) {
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
            if (X0 && ot7Var.J == null) {
                ot7Var.f.addAll(arrayList4);
            }
            f2(ot7Var);
            Q1(1);
            nt7 nt7Var2 = ot7Var.h;
            if (nt7Var2 != null) {
                nt7Var2.j3.O(false);
                if (X0 && i >= 0) {
                    ot7Var.h.i3.g1(i + i4, i2);
                }
                ot7Var.h.post(new ss7(this, (byte) 3));
                return;
            }
            return;
        }
        i = -1;
        i2 = 0;
        if (tLObject instanceof x7d) {
        }
    }

    public final void l2(int i) {
        ot7 ot7Var;
        String str;
        ot7 ot7Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        nt7 nt7Var = ot7Var2.h;
        int i2 = 0;
        while (nt7Var != null && i2 < nt7Var.getChildCount()) {
            View childAt = nt7Var.getChildAt(i2);
            if (childAt instanceof xd4) {
                xd4 xd4Var = (xd4) childAt;
                if (xd4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    xa7 message = xd4Var.getMessage();
                    float y = childAt.getY() + nt7Var.getTranslationY();
                    ve4 ve4Var = (ve4) ot7Var2.d.get(M1(message.k));
                    long E0 = xa7.E0(message.k);
                    Integer num = (Integer) ot7Var2.e.get(M1(message.k));
                    int intValue = num != null ? num.intValue() : message.j1();
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = nt7Var.getPaddingTop();
                    ot7Var = ot7Var2;
                    float height2 = nt7Var.getHeight() - Math.max(nt7Var.getPaddingBottom(), this.S);
                    if (ve4Var == null) {
                        ve4Var = K0;
                    }
                    xa7 message2 = xd4Var.getMessage();
                    if (e1(i, message2)) {
                        pt7 pt7Var = (pt7) this.a0.get(I1(i, message2));
                        str = (!xd4Var.b0 || xd4Var.G0 <= xd4Var.H0 || (pt7Var != null && pt7Var.b >= 1.0f)) ? "whole" : "cut";
                    } else {
                        str = "card";
                    }
                    we4 a = ukh.a(E0, intValue, j, y, height, paddingTop, height2, new ve4(ve4Var.a, ve4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    ot7Var2 = ot7Var;
                }
            }
            ot7Var = ot7Var2;
            i2++;
            ot7Var2 = ot7Var;
        }
        this.c0[i].a.d(arrayList);
    }

    public final void m1(TLObject tLObject) {
        if (this.h) {
            return;
        }
        this.n = false;
        boolean z = tLObject instanceof d8d;
        ot7[] ot7VarArr = this.b;
        if (!z) {
            this.r = true;
            g2(ot7VarArr[0]);
            return;
        }
        d8d d8dVar = (d8d) tLObject;
        int i = this.currentAccount;
        ju7 e = ju7.e(i);
        e.i = true;
        e.h = d8dVar;
        e.r(i);
        ArrayList arrayList = this.c;
        arrayList.clear();
        arrayList.addAll(d8dVar.categories);
        if (!this.f) {
            HashSet hashSet = this.d;
            HashSet hashSet2 = this.e;
            if (hashSet.equals(hashSet2)) {
                hashSet.clear();
                hashSet.addAll(d8dVar.selected);
                hashSet2.clear();
                hashSet2.addAll(d8dVar.selected);
            }
        }
        h2(false);
        g2(ot7VarArr[0]);
    }

    public final void m2() {
        ms1 ms1Var;
        if (this.H == null || (ms1Var = this.x) == null) {
            return;
        }
        int currentPosition = ms1Var.getCurrentPosition();
        float positionAnimated = this.x.getPositionAnimated();
        float f = currentPosition;
        float V1 = nm.V1(U1(currentPosition), U1(positionAnimated > f ? currentPosition + 1 : currentPosition - 1), Math.abs(positionAnimated - f));
        float M = nm.M(48.0f);
        float R0 = (R0() - nm.M(9.0f)) - V1;
        float U0 = U0();
        this.H.setTranslationY(nm.V1(R0, U0, this.I));
        this.x.setTranslationY((U0 - R0) * this.I);
        float V12 = nm.V1(1.0f - (V1 / M), 1.0f, this.I);
        this.H.setAlpha(V12);
        this.H.setVisibility(V12 > 0.0f ? 0 : 4);
        this.H.setBlurredBackgroundVisibility(this.I);
        this.H.setTranslationZ(this.I > 0.0f ? nm.M(1.0f) : 0.0f);
        float f2 = 1.0f - this.I;
        gt7 gt7Var = this.y;
        if (gt7Var != null) {
            gt7Var.setAlpha(f2);
        }
        sta staVar = this.W;
        if (staVar != null) {
            staVar.setAlpha(f2);
            this.W.setVisibility(f2 > 0.0f ? 0 : 4);
            mta mtaVar = this.simpleActionBar;
            if (mtaVar != null) {
                mtaVar.setMenuPillAlpha(f2);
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
    public final void n1(TLObject tLObject, ot7 ot7Var, int i, boolean z, String str, boolean z2) {
        boolean z3;
        int i2;
        int i3;
        int i4;
        byte b;
        boolean z4;
        nt7 nt7Var;
        ht7 ht7Var;
        nt7 nt7Var2;
        nt7 nt7Var3;
        ArrayList<h0c> arrayList;
        int i5;
        TLRPC.Message message;
        if (this.h) {
            return;
        }
        if (tLObject instanceof w7d) {
            ju7.a(this.currentAccount, ju7.p((w7d) tLObject));
        }
        boolean z5 = false;
        ot7Var.t = false;
        if (ot7Var.x) {
            ot7Var.x = false;
            y1(i, true);
            return;
        }
        if (ot7Var.B) {
            ot7Var.A |= z;
            y1(i, false);
            return;
        }
        if (i == 2 && !str.equals(this.U)) {
            if (TextUtils.isEmpty(this.U) || this.V != null) {
                g2(ot7Var);
                return;
            } else {
                y1(i, true);
                return;
            }
        }
        boolean z6 = z2 || !ot7Var.u;
        ot7Var.u = true;
        ot7Var.y = false;
        if (z2 && ((tLObject instanceof z7d) || (tLObject instanceof x7d))) {
            D0(i);
        }
        int i6 = -1;
        if (tLObject instanceof z7d) {
            z7d z7dVar = (z7d) tLObject;
            Long valueOf = (z7dVar.flags & 1) != 0 ? Long.valueOf(z7dVar.recommendation_id) : null;
            y0(z7dVar.users, z7dVar.chats);
            i2 = z7dVar.items.size();
            ArrayList<h0c> arrayList2 = z7dVar.items;
            int size = arrayList2.size();
            int i7 = 0;
            i3 = 0;
            int i8 = 0;
            while (i8 < size) {
                h0c h0cVar = arrayList2.get(i8);
                i8++;
                h0c h0cVar2 = h0cVar;
                if (h0cVar2 instanceof j0c) {
                    j0c j0cVar = (j0c) h0cVar2;
                    i7++;
                    w0(ot7Var, Collections.singletonList(j0cVar.message), new ve4(valueOf, i7, "preview"));
                    if (q0(ot7Var, j0cVar.message, i6)) {
                        i3++;
                    }
                } else if (h0cVar2 instanceof k0c) {
                    ArrayList<TLRPC.Message> arrayList3 = ((k0c) h0cVar2).messages;
                    if (arrayList3 != null) {
                        i7++;
                        w0(ot7Var, arrayList3, new ve4(valueOf, i7, "preview"));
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
                    if (q0(ot7Var, message, i5)) {
                        i3++;
                    }
                    if (arrayList3 != null) {
                        int size3 = arrayList3.size();
                        int i10 = 0;
                        while (i10 < size3) {
                            TLRPC.Message message3 = arrayList3.get(i10);
                            i10++;
                            TLRPC.Message message4 = message3;
                            ArrayList<h0c> arrayList4 = arrayList2;
                            if (message4 != message) {
                                q0(ot7Var, message4, -1);
                            }
                            arrayList2 = arrayList4;
                        }
                    }
                } else {
                    arrayList = arrayList2;
                    if ((h0cVar2 instanceof i0c) && i == 0 && !this.s && !W0(ot7Var)) {
                        ot7Var.a.add(h0cVar2);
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
        } else if (tLObject instanceof x7d) {
            x7d x7dVar = (x7d) tLObject;
            y0(x7dVar.users, x7dVar.chats);
            l0c l0cVar = x7dVar.read_max_position;
            if (l0cVar != null && d1(l0cVar, ot7Var.J)) {
                ot7Var.J = x7dVar.read_max_position;
            }
            i2 = x7dVar.messages.size();
            ArrayList<TLRPC.Message> arrayList5 = x7dVar.messages;
            int size4 = arrayList5.size();
            int i11 = 0;
            i3 = 0;
            while (i11 < size4) {
                TLRPC.Message message5 = arrayList5.get(i11);
                i11++;
                if (q0(ot7Var, message5, -1)) {
                    i3++;
                }
            }
            l0c l0cVar2 = x7dVar.min_position;
            if (l0cVar2 != null) {
                ot7Var.I = l0cVar2;
            } else if (!x7dVar.messages.isEmpty()) {
                TLRPC.Message message6 = (TLRPC.Message) h50.g(1, x7dVar.messages);
                l0c l0cVar3 = new l0c();
                ot7Var.I = l0cVar3;
                l0cVar3.date = message6.date;
                l0cVar3.peer = message6.peer_id;
                l0cVar3.id = message6.id;
            }
            z3 = false;
        } else {
            if (!(tLObject instanceof y7d)) {
                ot7Var.w = true;
                ot7Var.A = z;
                if (ot7Var.C) {
                    ot7Var.H = true;
                }
            }
            z3 = false;
            i2 = 0;
            i3 = 0;
        }
        ot7Var.C = z3;
        if (!ot7Var.w) {
            if (i != 2) {
                if (i == 0) {
                }
                ot7Var.v = r1;
                if (i != 0 || i == 1) {
                    Q1(i);
                }
            }
            boolean z7 = true;
            ot7Var.v = z7;
            if (i != 0) {
            }
            Q1(i);
        }
        boolean z8 = z6 & ((ot7Var.w || ot7Var.h == null) ? false : true);
        if (z8) {
            i4 = 0;
            ot7Var.h.j3.O(false);
        } else {
            i4 = 0;
            g2(ot7Var);
        }
        if (z2 && !ot7Var.w && (nt7Var3 = ot7Var.h) != null) {
            nt7Var3.B0(i4);
        }
        if (i == 0 && !ot7Var.w && (z2 || z8)) {
            this.i0 = System.currentTimeMillis();
            gj7.w1(this.currentAccount).d4.edit().putLong("news_for_you_viewed", this.i0).remove("news_for_you_post").apply();
        }
        if (z8 && (nt7Var2 = ot7Var.h) != null) {
            nt7Var2.getViewTreeObserver().addOnPreDrawListener(new hb(nt7Var2, (byte) 6));
            nt7Var2.invalidate();
        }
        if (!z2 || (ht7Var = ot7Var.j) == null) {
            b = 0;
        } else {
            b = 0;
            ht7Var.setRefreshing(false);
        }
        if (i == 1 && (nt7Var = ot7Var.h) != null) {
            nt7Var.post(new ct7(this, ot7Var, b));
        }
        if (i == 0) {
            if (z2 && !this.f && !W0(ot7Var)) {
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
        nt7 nt7Var4 = ot7Var.h;
        if (nt7Var4 != null) {
            nt7Var4.post(new rs7(this, i, (byte) 3));
        }
    }

    public final ut7 o0(int i) {
        if (i < 0) {
            return null;
        }
        ut7[] ut7VarArr = this.y0;
        if (i >= ut7VarArr.length) {
            return null;
        }
        if (ut7VarArr[i] == null) {
            ut7VarArr[i] = new ut7(this.currentAccount, i == 0);
        }
        return ut7VarArr[i];
    }

    public final void o1(ot7 ot7Var, int i, sl7 sl7Var) {
        if (this.h) {
            return;
        }
        ot7Var.D = false;
        ot7Var.E = true;
        if (sl7Var != null) {
            ArrayList arrayList = sl7Var.c;
            ArrayList arrayList2 = sl7Var.b;
            ArrayList arrayList3 = sl7Var.a;
            if (!arrayList2.isEmpty()) {
                getMessagesController().q4(arrayList2, true);
            }
            if (!arrayList.isEmpty()) {
                getMessagesController().j4(arrayList, true);
            }
            if (i == 0 && this.i0 == 0) {
                this.i0 = sl7Var.f;
            }
            boolean z = i == 0 && !arrayList3.isEmpty() && Math.max(0L, System.currentTimeMillis() - this.i0) >= 3600000;
            if (z && !ot7Var.u) {
                ot7Var.A = true;
            }
            if (ot7Var.a.isEmpty() && !arrayList3.isEmpty() && !z) {
                int size = arrayList3.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList3.get(i2);
                    i2++;
                    q0(ot7Var, (TLRPC.Message) obj, -1);
                }
                ot7Var.I = sl7Var.d;
                ot7Var.J = sl7Var.e;
                ot7Var.u = true;
                nt7 nt7Var = ot7Var.h;
                if (nt7Var != null) {
                    nt7Var.j3.O(false);
                    if (i == 0) {
                        nt7 nt7Var2 = this.b[0].h;
                        String string = gj7.w1(this.currentAccount).d4.getString("news_for_you_post", null);
                        if (nt7Var2 != null) {
                            o4f o4fVar = nt7Var2.j3;
                            if (string != null) {
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= o4fVar.H.size()) {
                                        break;
                                    }
                                    d3f G = o4fVar.G(i3);
                                    if (G != null) {
                                        Object obj2 = G.H;
                                        if ((obj2 instanceof xa7) && string.equals(M1(((xa7) obj2).k))) {
                                            nt7Var2.i3.g1(i3, gj7.w1(this.currentAccount).d4.getInt("news_for_you_offset", 0));
                                            break;
                                        }
                                    }
                                    i3++;
                                }
                            }
                        }
                    }
                    ot7Var.h.post(new rs7(this, i, (byte) 4));
                }
                A1(i);
                return;
            }
        }
        if (!ot7Var.u) {
            y1(i, false);
        } else if (ot7Var.G) {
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
        jr5 jr5Var = this.parentLayout;
        if (jr5Var == null || !((ActionBarLayout) jr5Var).w()) {
            a1();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        int i = 0;
        if (!super.onFragmentCreate()) {
            return false;
        }
        getNotificationCenter().b(this, yv7.Q);
        byte b = 1;
        getNotificationCenter().b(this, 1);
        getNotificationCenter().b(this, yv7.R);
        getNotificationCenter().b(this, yv7.S);
        getNotificationCenter().b(this, yv7.W3);
        this.t0 = getMessagesController().L3();
        getNotificationCenter().b(this, yv7.r);
        w1();
        this.k0 = ju7.e(this.currentAccount).c ? 1 : 0;
        int i2 = this.currentAccount;
        ConnectionsManager.getInstance(i2).sendRequest(new hkd((byte) 23), new vx0(i2, (byte) 3));
        this.i0 = gj7.w1(this.currentAccount).d4.getLong("news_for_you_viewed", 0L);
        while (true) {
            te4[] te4VarArr = this.c0;
            if (i >= te4VarArr.length) {
                break;
            }
            te4VarArr[i] = new te4(this.currentAccount, i == 2 ? "search" : i == 1 ? "added" : "feed");
            i++;
        }
        nm.i3(this.d0, 100L);
        String i3 = ue4.i(this.currentAccount);
        if (i3 != null) {
            ue4.e.postRunnable(new nw2(i3, b));
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        HashMap hashMap = this.G0;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            getFileLoader().f(((rt7) it.next()).b);
        }
        hashMap.clear();
        a1();
        this.h = true;
        nm.r(this.d0);
        ef4 ef4Var = this.e0;
        ef4Var.e &= ef4Var.d;
        ef4Var.b();
        for (te4 te4Var : this.c0) {
            te4Var.a.b(false);
            te4Var.a();
        }
        xxa xxaVar = this.Y.c;
        if (xxaVar != null) {
            xxaVar.d();
        }
        Iterator it2 = this.Z.values().iterator();
        while (it2.hasNext()) {
            xxa xxaVar2 = ((pt7) it2.next()).c;
            if (xxaVar2 != null) {
                xxaVar2.d();
            }
        }
        Iterator it3 = this.a0.values().iterator();
        while (it3.hasNext()) {
            xxa xxaVar3 = ((pt7) it3.next()).c;
            if (xxaVar3 != null) {
                xxaVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.j1.d.remove(this);
        }
        ss7 ss7Var = this.V;
        if (ss7Var != null) {
            nm.r(ss7Var);
        }
        getNotificationCenter().n(this, yv7.Q);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, yv7.R);
        getNotificationCenter().n(this, yv7.S);
        getNotificationCenter().n(this, yv7.W3);
        getNotificationCenter().n(this, yv7.r);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (ot7 ot7Var : this.b) {
            ct7 ct7Var = ot7Var.K;
            if (ct7Var != null) {
                nm.r(ct7Var);
                ot7Var.K.run();
            }
            ot7Var.h = null;
            ot7Var.i = null;
            ot7Var.j = null;
            ot7Var.k = null;
            ot7Var.l = null;
            ot7Var.m = null;
            ot7Var.n = null;
            ot7Var.o = null;
            ot7Var.p = null;
            ot7Var.q = null;
            ot7Var.r = null;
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
        ms1 ms1Var;
        super.onResume();
        jr5 jr5Var = this.parentLayout;
        if (jr5Var == null || !((ActionBarLayout) jr5Var).w()) {
            a1();
        }
        C0();
        if (!this.g0 || (ms1Var = this.x) == null) {
            return;
        }
        A1(ms1Var.getCurrentPosition());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            z65 z65Var = this.a;
            if (z65Var != null) {
                z65Var.a(getThemedColor(aje.X5));
            }
            mm3 mm3Var = this.H;
            if (mm3Var != null) {
                mm3Var.updateColors();
            }
            getThemedColor(aje.h6);
            for (int i = 0; i < 2; i++) {
                ot7 ot7Var = this.b[i];
                int i2 = aje.Bi;
                int themedColor = getThemedColor(i2);
                TextView textView = ot7Var.o;
                if (textView != null) {
                    textView.setTextColor(themedColor);
                }
                ImageView imageView = ot7Var.n;
                if (imageView != null) {
                    imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                }
                LinearLayout linearLayout = ot7Var.m;
                if (linearLayout != null) {
                    int M = nm.M(19.0f);
                    int themedColor2 = getThemedColor(aje.xi);
                    int q1 = aje.q1(0.18f, getThemedColor(i2));
                    linearLayout.setBackground(aje.h0(M, M, M, M, themedColor2, q1, q1));
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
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
        ub ubVar = this.I0;
        if (ubVar == null || ubVar.getVisibility() != 0) {
            return;
        }
        ub ubVar2 = this.I0;
        if (z) {
            f = 1.0f - f;
        }
        ubVar2.setAlpha(f);
    }

    public final /* synthetic */ yd4 p1(Context context, boolean z) {
        return new yd4(this.resourceProvider, context, !z);
    }

    public final boolean q0(ot7 ot7Var, TLRPC.Message message, int i) {
        int i2 = 0;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = xa7.E0(message) + ":" + message.id;
            HashSet hashSet = ot7Var.b;
            ArrayList arrayList = ot7Var.a;
            if (hashSet.add(str)) {
                xa7 xa7Var = new xa7(this.currentAccount, message, false, false);
                byte b = 2;
                if (ot7Var == this.b[2]) {
                    xa7Var.Z5(this.U, true);
                }
                HashMap hashMap = ot7Var.e;
                String M1 = M1(message);
                int i3 = message.id;
                Integer num = (Integer) hashMap.get(M1);
                if (num == null || i3 < num.intValue()) {
                    hashMap.put(M1, Integer.valueOf(i3));
                }
                if (message.grouped_id != 0) {
                    long E0 = xa7.E0(xa7Var.k);
                    long j = xa7Var.k.grouped_id;
                    while (true) {
                        IdentityHashMap identityHashMap = ot7Var.c;
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        if (obj instanceof xa7) {
                            xa7 xa7Var2 = (xa7) obj;
                            TLRPC.Message message2 = xa7Var2.k;
                            if (message2.grouped_id == j && xa7.E0(message2) == E0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(xa7Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = ss6.t(xa7Var2);
                                }
                                arrayList2.add(xa7Var);
                                Collections.sort(arrayList2, new yk7(b));
                                if (!TextUtils.isEmpty(xa7Var2.k.message) || TextUtils.isEmpty(xa7Var.k.message)) {
                                    xa7Var = xa7Var2;
                                } else {
                                    identityHashMap.remove(xa7Var2);
                                    arrayList.set(i2, xa7Var);
                                }
                                identityHashMap.put(xa7Var, arrayList2);
                                return true;
                            }
                        }
                        i2++;
                    }
                }
                if (i < 0) {
                    arrayList.add(xa7Var);
                    return true;
                }
                arrayList.add(i, xa7Var);
                return true;
            }
        }
        return false;
    }

    public final void q1(TLObject tLObject, mud mudVar) {
        if (this.h) {
            return;
        }
        this.f = false;
        if (emb.d(hqb.b, tLObject)) {
            HashSet hashSet = this.e;
            hashSet.clear();
            hashSet.addAll(mudVar.category_ids);
            int i = this.currentAccount;
            ArrayList<Integer> arrayList = mudVar.category_ids;
            d8d f = ju7.f(i);
            if (f != null) {
                f.selected = new ArrayList<>(arrayList);
                ju7.e(i).r(i);
            }
            this.s = true;
            ot7[] ot7VarArr = this.b;
            for (int size = ot7VarArr[0].a.size() - 1; size >= 0; size--) {
                if (ot7VarArr[0].a.get(size) instanceof i0c) {
                    ot7VarArr[0].a.remove(size);
                }
            }
            g2(ot7VarArr[0]);
            n41 Q = u41.b0(this).Q(R.raw.contact_check, 36, ki6.M0(2131747866, null));
            s31 s31Var = Q.e;
            Q.l = true;
            s31Var.pillStyle = true;
            s31Var.f();
            if (s31Var instanceof u31) {
                int themedColor = getThemedColor(aje.qj);
                ((u31) s31Var).a.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, Color.red(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.green(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.blue(themedColor), 0.33333334f, 0.33333334f, 0.33333334f, 0.0f, 0.0f}));
            }
            Q.j();
        } else {
            emb.w(null, 2131747867, u41.b0(this), null);
        }
        h2(true);
    }

    @Override // dzf
    public final void r(g0g g0gVar) {
        int i = g0gVar.a.f(8).d;
        if (this.S == i) {
            return;
        }
        this.S = i;
        h2(false);
    }

    public final void r1() {
        lk5.V0(getParentActivity(), this, this.resourceProvider, null);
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
        if (!gj7.w1(i).d4.getBoolean("news_src_archive_answered", false)) {
            gj7.w1(i).d4.edit().putBoolean("news_src_archive_answered", true).apply();
        }
        ju7 e = ju7.e(i);
        e.a = z;
        e.q(i);
        if (b2() != 2) {
            this.n0 = (byte) 1;
        }
        this.r0 = false;
        g2(this.b[1]);
        ju7.l(this.currentAccount, new ts7(this, b));
    }

    public final void s1(g16 g16Var, tt7 tt7Var) {
        g16Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            bpc bpcVar = tt7Var.b;
            u41 b0 = u41.b0(this);
            wie wieVar = this.resourceProvider;
            ss7 ss7Var = new ss7(this, (byte) 6);
            bt7 bt7Var = new bt7(this, tt7Var, (byte) 3);
            int i2 = uj9.u1;
            if (parentActivity == null) {
                return;
            }
            b2e b2eVar = new b2e();
            byte[] bArr = bpcVar.random_id;
            b2eVar.random_id = bArr;
            b2eVar.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(b2eVar, new d95(parentActivity, wieVar, 0L, bArr, bt7Var, b0, ss7Var, i));
        }
    }

    public final void t0(boolean z) {
        if (this.w0) {
            return;
        }
        if (z) {
            ju7.o(this.currentAccount, this.x0);
        }
        int i = this.currentAccount;
        byte b = 0;
        if (!gj7.w1(i).d4.getBoolean("news_tr_answered", false)) {
            gj7.w1(i).d4.edit().putBoolean("news_tr_answered", true).apply();
        }
        ju7 e = ju7.e(i);
        e.d = z;
        e.q(i);
        this.w0 = true;
        g2(this.b[0]);
        h2(true);
        if (z) {
            ju7.k(this.currentAccount, new ts7(this, b));
        } else {
            nm.i3(new ss7(this, (byte) 4), 420L);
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
        HashSet g = ju7.g(this.currentAccount);
        if (g == null) {
            g = ju7.c(this.currentAccount);
        }
        hashSet.addAll(g);
        hashSet.remove(zu7.l(this.currentAccount));
        g2(this.b[0]);
        h2(true);
    }

    public final void u0(int i) {
        View m;
        float Z0;
        kt7 kt7Var = this.b0[i];
        nt7 nt7Var = this.b[i].h;
        if (kt7Var == null || nt7Var == null || (m = nt7Var.i3.m(kt7Var.e)) == null) {
            return;
        }
        boolean z = kt7Var.h;
        pt7 pt7Var = this.Y;
        if (z) {
            float Z02 = Z0(m, -1.0f);
            float f = kt7Var.i - (kt7Var.j * Z02);
            float f2 = kt7Var.k;
            float max = f2 >= 1.0f ? 0.0f : Math.max(0.0f, Math.min(1.0f, (pt7Var.a - f2) / (1.0f - f2)));
            float f3 = kt7Var.n;
            float f4 = 1.0f - max;
            Z0 = f3 - (Math.max(0.0f, f3 - kt7Var.l) * f4);
            float f5 = kt7Var.o;
            float max2 = (Math.max(0.0f, kt7Var.m - f5) * f4) + f5;
            if (f + Z02 > max2) {
                f = max2 - Z02;
            }
            if (f >= Z0) {
                Z0 = f;
            }
        } else {
            if (!kt7Var.d) {
                kt7Var.b = Math.round(r2) - ((kt7Var.f + kt7Var.g) - (Z0(m, pt7Var.b) / 2.0f));
                kt7Var.d = true;
            }
            Z0 = ((kt7Var.f + kt7Var.g) - (Z0(m, -1.0f) / 2.0f)) + kt7Var.b;
        }
        kt7Var.a = Z0;
        kt7Var.c = true;
        nt7Var.i3.g1(kt7Var.e, Math.round(Z0) - nt7Var.getPaddingTop());
    }

    public final void u1(String str) {
        if (str.equals(zu7.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.x0;
        if (equals) {
            gth.b(this, me4.S, zu7.l(this.currentAccount), new HashSet(hashSet), null, new ts7(this, (byte) 6));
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
        for (ot7 ot7Var : this.b) {
            if (ot7Var.h != null) {
                for (int i = 0; i < ot7Var.h.getChildCount(); i++) {
                    View childAt = ot7Var.h.getChildAt(i);
                    if (childAt instanceof xd4) {
                        ((xd4) childAt).D(true);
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
        if (this.h || gj7.w1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false)) {
            return;
        }
        gj7 messagesController = getMessagesController();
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

    public final void x0(xe4 xe4Var, boolean z, String str) {
        this.e0.a(xe4Var, z, PhotoViewer.D0() && PhotoViewer.s0().W0());
        ue4.c(this.currentAccount, xe4Var, str);
    }

    public final void x1() {
        if (this.n || this.h) {
            return;
        }
        this.n = true;
        this.r = false;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new gud(), new ws7(this, (byte) 0)), this.classGuid);
    }

    @Override // cq6
    public final void y() {
        int currentPosition;
        if (this.R) {
            currentPosition = 2;
        } else {
            ms1 ms1Var = this.x;
            currentPosition = ms1Var != null ? ms1Var.getCurrentPosition() : -1;
        }
        if (currentPosition >= 0) {
            ot7[] ot7VarArr = this.b;
            if (ot7VarArr[currentPosition].h != null) {
                if (currentPosition == 1 && ot7VarArr[1].H) {
                    E1(1);
                } else {
                    S1(currentPosition);
                }
            }
        }
    }

    public final void y0(ArrayList arrayList, ArrayList arrayList2) {
        getMessagesController().q4(arrayList, false);
        getMessagesController().j4(arrayList2, false);
        getMessagesStorage().r1(arrayList, arrayList2, true, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y1(int i, boolean z) {
        eud eudVar;
        ht7 ht7Var;
        ot7 ot7Var = this.b[i];
        if (this.h) {
            return;
        }
        if (ot7Var.t) {
            ot7Var.x |= z;
            return;
        }
        if (z || !ot7Var.v) {
            if (i == 2) {
                if (TextUtils.isEmpty(this.U)) {
                    return;
                }
                if (!z && (this.V != null || !ot7Var.u)) {
                    return;
                }
            }
            String str = this.U;
            ot7Var.y = z;
            ot7Var.z = z;
            if (z) {
                ot7Var.f.clear();
                ot7Var.H = false;
                if (i == 0 || i == 1) {
                    j2(i, true);
                }
            }
            if (z && (ht7Var = ot7Var.j) != null) {
                ht7Var.setRefreshing(true);
            }
            ot7Var.t = true;
            ot7Var.B = false;
            ot7Var.w = false;
            g2(ot7Var);
            if (z) {
                P1(i);
            }
            boolean z2 = i == 0 && ot7Var.A;
            if (i == 0 || i == 2) {
                eud eudVar2 = new eud();
                eudVar2.limit = 30;
                if (i == 2) {
                    eudVar2.query = str;
                }
                eudVar2.refresh = z2;
                ot7Var.A = false;
                eudVar = eudVar2;
            } else {
                dud dudVar = new dud();
                dudVar.limit = 30;
                dudVar.offset_position = z ? null : ot7Var.I;
                eudVar = dudVar;
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(eudVar, new cg1(this, ot7Var, i, z2, str, z)), this.classGuid);
        }
    }

    public final void z0(int i) {
        this.H0[i] = -1;
        ot7 ot7Var = this.b[i];
        Iterator it = this.G0.entrySet().iterator();
        while (it.hasNext()) {
            rt7 rt7Var = (rt7) ((Map.Entry) it.next()).getValue();
            if (rt7Var.c == i) {
                ArrayList arrayList = ot7Var.a;
                xa7 xa7Var = rt7Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        i2 = -1;
                        break;
                    } else if (arrayList.get(i2) == xa7Var) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(rt7Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void z1(ot7 ot7Var) {
        nt7 nt7Var;
        int i;
        int i2;
        if (this.h || (nt7Var = ot7Var.h) == null) {
            return;
        }
        int K02 = nt7Var.i3.K0();
        int M0 = ot7Var.h.i3.M0();
        if (K02 >= 0) {
            TLRPC.Message message = null;
            while (K02 <= M0) {
                d3f G = ot7Var.h.j3.G(K02);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof xa7) {
                        TLRPC.Message message2 = ((xa7) obj).k;
                        if (message == null || (i = message2.date) > (i2 = message.date) || (i == i2 && message2.id > message.id)) {
                            message = message2;
                        }
                    }
                }
                K02++;
            }
            if (message != null) {
                l0c l0cVar = new l0c();
                l0cVar.date = message.date;
                l0cVar.peer = message.peer_id;
                l0cVar.id = message.id;
                if (d1(l0cVar, ot7Var.J)) {
                    ot7Var.J = l0cVar;
                    xl7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.b(new jg7(messagesStorage, ot7Var.I, ot7Var.J, (byte) 9));
                    byte b = 1;
                    j2(1, true);
                    ct7 ct7Var = ot7Var.K;
                    if (ct7Var != null) {
                        nm.r(ct7Var);
                    }
                    ct7 ct7Var2 = new ct7(this, ot7Var, b);
                    ot7Var.K = ct7Var2;
                    nm.i3(ct7Var2, 500L);
                }
            }
        }
    }

    @Override // dzf
    public final void z() {
    }
}
