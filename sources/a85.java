// default package

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class a85 extends e11 implements m28 {
    public static a85 r2;
    public final boolean R1;
    public final fm0 S1;
    public final w75 T1;
    public final y75 U1;
    public jr2 V1;
    public jr2 W1;
    public jr2 X1;
    public final LinkedHashMap Y1;
    public final y71 Z1;
    public final ArrayList a2;
    public final HashMap b2;
    public final ArrayList c2;
    public final ArrayList d2;
    public final ArrayList e2;
    public final ArrayList f2;
    public final ArrayList g2;
    public kce h2;
    public final boolean i2;
    public String j2;
    public int k2;
    public boolean l2;
    public int m2;
    public int n2;
    public final o3b o2;
    public final ja5 p2;
    public final p75 q2;

    public a85(Context context, int i, boolean z, fm0 fm0Var, w75 w75Var, y75 y75Var, bqd bqdVar) {
        super(context, (e) null, true, false, bqdVar);
        boolean z2;
        boolean z3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.Y1 = linkedHashMap;
        ArrayList arrayList = new ArrayList();
        this.a2 = arrayList;
        HashMap hashMap = new HashMap();
        this.b2 = hashMap;
        ArrayList arrayList2 = new ArrayList();
        this.c2 = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.d2 = arrayList3;
        this.e2 = new ArrayList();
        this.f2 = new ArrayList();
        this.g2 = new ArrayList();
        this.k2 = -1;
        this.q2 = new p75(this, (byte) 0);
        this.a = i;
        this.R1 = z;
        this.S1 = w75Var != null ? null : fm0Var;
        this.T1 = w75Var;
        this.U1 = y75Var;
        this.t1 = 0.35f;
        int i2 = fqd.U6;
        q0(i2);
        G(i2);
        an.F2(this.n1);
        this.u1 = false;
        wi0 wi0Var = new wi0(this.Y0, new s55((Object) this, (byte) 2));
        pn9 pn9Var = this.m1;
        int i3 = this.v0;
        pn9Var.setPadding(i3, 0, i3, 0);
        this.m1.z1();
        kh3 kh3Var = new kh3();
        kh3Var.m = false;
        kh3Var.C = false;
        kh3Var.o(c93.h);
        kh3Var.n(350L);
        this.m1.setItemAnimator(kh3Var);
        this.m1.setOnScrollListener(new ss2(this, (byte) 16));
        this.m1.addOnLayoutChangeListener(new on1(this, (byte) 4));
        this.m1.setOnItemClickListener(new ht((Object) this, (Object) y75Var, (Object) w75Var, (byte) 1));
        o3b o3bVar = new o3b(context, bqdVar);
        this.o2 = o3bVar;
        o3bVar.setBackButtonImage(R.drawable.ic_ab_back);
        o3bVar.setTitle(F0());
        if (w75Var != null) {
            o3bVar.setSubtitle(null);
        }
        o3bVar.setActionBarMenuOnItemClick(new rk2(this, (byte) 20));
        v3b a = o3bVar.E().a(2, R.drawable.outline_header_search);
        a.setContentDescription(oo6.M0(2131745398, null));
        a.N();
        a.H0 = new h40(this, (byte) 11);
        o3bVar.setSearchFieldHint(oo6.M0(2131745398, null));
        wi0Var.j((FrameLayout) this.b, this.m1, o3bVar, bqdVar);
        int i4 = this.v0;
        an.A3(o3bVar, i4, 0, i4, 0);
        ja5 b = wi0Var.b(o3bVar);
        this.p2 = b;
        o3bVar.setBackground(b);
        this.Y0.i(this.b);
        if (w75Var != null) {
            int M = an.M(72.0f);
            pn9 pn9Var2 = this.m1;
            int i5 = this.v0;
            pn9Var2.setPadding(i5, 0, i5, M);
            this.m1.setClipToPadding(false);
            h22 h22Var = new h22(context);
            h22Var.setupColorKey(i2);
            h22Var.setFadeZoneBottom(M);
            h22Var.setFadeHeightBottom(an.M(24.0f));
            ViewGroup viewGroup = this.b;
            int i6 = this.v0;
            viewGroup.addView(h22Var, hyg.f(72.0f, -1, 80, i6, 0, i6, 0));
            y71 g = uwb.g(24, bqdVar, context, true);
            this.Z1 = g;
            g.setShowZero(false);
            g.i(w75Var.b, false, true);
            g.setOnClickListener(new s75(this, (byte) 0));
            this.b.addView(g, hyg.f(48.0f, -1, 80, an.M(12.0f) + this.v0, 0, an.M(12.0f) + this.v0, an.M(12.0f)));
            g.c(linkedHashMap.size(), false);
            g.setEnabled(!linkedHashMap.isEmpty());
        }
        arrayList.addAll(a03.r(i).i0);
        hashMap.putAll(a03.r(i).k0);
        arrayList2.addAll(a03.r(i).l0);
        arrayList3.addAll(c57.e0(i).m1);
        if (!z && w75Var == null && y75Var == null) {
            z2 = true;
            jq0.l(i, null, new q75(this, 1 == true ? 1 : 0));
            z3 = false;
            tfb.v(i, false).U();
        } else {
            z2 = true;
            z3 = false;
        }
        this.i2 = z2;
        this.h2.O(z3);
    }

    public static SpannableStringBuilder X0(int i, String str) {
        int length = str.length();
        int i2 = length - 8;
        int i3 = length - 4;
        String[] strArr = {str.substring(0, 4), str.substring(4, 8), str.substring(8, 10).concat(str.substring(length - 10, i2)), str.substring(i2, i3), str.substring(i3, length)};
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i4 = 0;
        while (i4 < 5) {
            int length2 = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) strArr[i4]);
            spannableStringBuilder.setSpan(new t75(i, i4 == 2), length2, spannableStringBuilder.length(), 33);
            i4++;
        }
        return spannableStringBuilder;
    }

    public static boolean Z0(Intent intent) {
        String path;
        Uri data = intent.getData();
        if (data != null && data.getScheme() != null) {
            String scheme = data.getScheme();
            if (scheme.equals("http") || scheme.equals("https")) {
                String lowerCase = data.getHost() == null ? "" : data.getHost().toLowerCase();
                if ((lowerCase.equals("telegram.me") || lowerCase.equals("t.me") || lowerCase.equals("telegram.dog")) && (path = data.getPath()) != null && path.startsWith("/premium_multigift")) {
                    c1(false, null);
                    return true;
                }
            } else if (scheme.equals("tg")) {
                String uri = data.toString();
                if (uri.startsWith("tg:premium_multigift") || uri.startsWith("tg://premium_multigift")) {
                    c1(false, null);
                    return true;
                }
            }
        }
        return false;
    }

    public static a85 b1(e eVar, boolean z, fm0 fm0Var, w75 w75Var) {
        if (eVar == null || eVar.getContext() == null) {
            return null;
        }
        a85 a85Var = r2;
        if (a85Var != null) {
            return a85Var;
        }
        a85 a85Var2 = new a85(eVar.getContext(), eVar.getCurrentAccount(), z, fm0Var, w75Var, null, eVar.getResourceProvider());
        if (!an.S1() && !an.w1(eVar)) {
            a85Var2.U(eVar);
        }
        eVar.showDialog(a85Var2);
        r2 = a85Var2;
        return a85Var2;
    }

    public static a85 c1(boolean z, fm0 fm0Var) {
        return b1(LaunchActivity.R(), z, fm0Var, null);
    }

    public static void d1(fm0 fm0Var) {
        c1(true, fm0Var);
    }

    public static int f1(String str, ArrayList arrayList) {
        int i;
        if (arrayList.size() > 1) {
            arrayList.add(zae.E(null));
            i = an.M(12.0f);
        } else {
            i = 0;
        }
        if (str == null) {
            return i;
        }
        arrayList.add(zae.v(str));
        return an.M(40.0f) + i;
    }

    @Override // d01
    public final void C() {
        super.C();
        r2 = null;
        an.r(this.q2);
        if (this.k2 > 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.k2, true);
        }
        this.k2 = -1;
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        kce kceVar = new kce(pn9Var, getContext(), this.a, 0, false, new i35((Object) this, (byte) 2), this.K0);
        this.h2 = kceVar;
        kceVar.r = false;
        return kceVar;
    }

    @Override // e11
    public final CharSequence F0() {
        w75 w75Var = this.T1;
        if (w75Var != null) {
            return w75Var.a;
        }
        y75 y75Var = this.U1;
        if (y75Var != null) {
            return y75Var.a;
        }
        return oo6.M0(this.R1 ? 2131749278 : 2131749272, null);
    }

    @Override // e11
    public final void J0(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (size != this.m2) {
            this.m2 = size;
            this.n2 = 0;
        }
        int max = Math.max(this.n2, this.p1);
        this.n2 = max;
        this.p1 = max;
    }

    @Override // e11
    public final void N0(Canvas canvas, View view) {
        g1();
        super.N0(canvas, view);
    }

    public final void U0(ArrayList arrayList, HashSet hashSet) {
        wp7 w1 = wp7.w1(this.a);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            long n = cm3.n((TLRPC.Peer) obj);
            if (n != 0 && hashSet.add(Long.valueOf(n))) {
                if (n < 0) {
                    TLRPC.Chat O0 = w1.O0(Long.valueOf(-n));
                    if (this.U1 != null && O0 != null && xg2.V(O0)) {
                        this.f2.add(O0);
                    }
                } else {
                    TLRPC.User b2 = w1.b2(Long.valueOf(n));
                    if (b2 != null) {
                        this.e2.add(b2);
                    }
                }
            }
        }
    }

    public final int V0(ArrayList arrayList, int i, String str, ArrayList arrayList2, String str2) {
        w75 w75Var;
        int size = arrayList2.size();
        boolean z = true;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            TLRPC.User user = (TLRPC.User) obj;
            if (user != null && !user.bot && !nee.C(user.id) && ((w75Var = this.T1) == null || (!user.self && !nee.z(user)))) {
                if (z) {
                    i2 += f1(str, arrayList);
                    z = false;
                }
                if (w75Var != null) {
                    boolean containsKey = this.Y1.containsKey(Long.valueOf(user.id));
                    int i4 = v75.b;
                    zae M = zae.M(v75.class);
                    M.d = i;
                    M.y = user.id;
                    M.H = user;
                    M.e = containsKey;
                    arrayList.add(M);
                } else {
                    pk3 pk3Var = (str2 == null && this.U1 == null) ? new pk3(this, user, (byte) 23) : null;
                    int i5 = z75.b;
                    zae M2 = zae.M(z75.class);
                    M2.d = i;
                    M2.y = user.id;
                    M2.H = user;
                    M2.n = str2;
                    M2.E = pk3Var;
                    arrayList.add(M2);
                }
                i2 += an.M(56.0f);
            }
        }
        return i2;
    }

    @Override // d01
    public final void W(Configuration configuration) {
        this.h2.O(false);
    }

    public final jr2 W0(int i, int i2) {
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        jr2 jr2Var = new jr2(fqd.I(an.M(40.0f), i2), mutate);
        int M = an.M(24.0f);
        int M2 = an.M(24.0f);
        jr2Var.e = M;
        jr2Var.f = M2;
        return jr2Var;
    }

    public final float Y0() {
        float f = Float.MAX_VALUE;
        int i = 0;
        while (true) {
            pn9 pn9Var = this.m1;
            if (i >= pn9Var.getChildCount()) {
                return f;
            }
            View childAt = pn9Var.getChildAt(i);
            int U = RecyclerView.U(childAt);
            if (U == 1) {
                return pn9Var.getY() + childAt.getY();
            }
            if (U > 1) {
                f = -3.4028235E38f;
            }
            i++;
        }
    }

    public final void a1(String str) {
        if (TextUtils.equals(this.j2, str)) {
            return;
        }
        this.j2 = str;
        p75 p75Var = this.q2;
        an.r(p75Var);
        if (this.k2 > 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.k2, true);
        }
        this.k2 = -1;
        this.e2.clear();
        this.f2.clear();
        if (!TextUtils.isEmpty(this.j2)) {
            this.k2 = 0;
            an.i3(p75Var, 350L);
        }
        this.h2.O(true);
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.V2) {
            dismiss();
            return;
        }
        if (i == q28.N) {
            ArrayList arrayList = this.a2;
            if (arrayList.isEmpty()) {
                a03 r = a03.r(this.a);
                arrayList.addAll(r.i0);
                this.b2.putAll(r.k0);
                this.c2.addAll(r.l0);
                this.h2.O(true);
                return;
            }
            return;
        }
        if (i != q28.U0) {
            if (i == q28.G0) {
                this.h2.O(true);
            }
        } else {
            ArrayList arrayList2 = this.d2;
            if (arrayList2.isEmpty()) {
                arrayList2.addAll(c57.e0(this.a).m1);
                this.h2.O(true);
            }
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        an.x1(this.o2);
        super.dismiss();
    }

    public final void e1(long j) {
        an.x1(this.o2);
        ege egeVar = this.U1.e;
        if (egeVar != null) {
            egeVar.a(Long.valueOf(j));
        }
    }

    public final void g1() {
        float Y0 = Y0();
        if (Y0 == Float.MAX_VALUE) {
            Y0 = this.m1.getHeight();
        }
        float max = Math.max(0.0f, Y0 - an.m);
        this.o2.setTranslationY(max);
        this.p2.setAlpha((int) (Utilities.l(1.0f - (max / an.M(24.0f))) * 255.0f));
    }

    @Override // d01
    public final void m0() {
        super.m0();
        if (this.V1 == null && this.W1 == null && this.X1 == null) {
            return;
        }
        this.X1 = null;
        this.W1 = null;
        this.V1 = null;
        this.h2.O(false);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q28 f = q28.f(this.a);
        f.b(this, q28.V2);
        f.b(this, q28.G0);
        f.b(this, q28.N);
        f.b(this, q28.U0);
    }

    @Override // d01, android.app.Dialog
    public final void onBackPressed() {
        if (this.o2.S()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q28 f = q28.f(this.a);
        f.n(this, q28.V2);
        f.n(this, q28.G0);
        f.n(this, q28.N);
        f.n(this, q28.U0);
    }
}
