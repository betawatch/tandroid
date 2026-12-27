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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class b85 extends e11 implements a38 {
    public static b85 r2;
    public final boolean R1;
    public final fm0 S1;
    public final x75 T1;
    public final z75 U1;
    public kr2 V1;
    public kr2 W1;
    public kr2 X1;
    public final LinkedHashMap Y1;
    public final z71 Z1;
    public final ArrayList a2;
    public final HashMap b2;
    public final ArrayList c2;
    public final ArrayList d2;
    public final ArrayList e2;
    public final ArrayList f2;
    public final ArrayList g2;
    public wde h2;
    public final boolean i2;
    public String j2;
    public int k2;
    public boolean l2;
    public int m2;
    public int n2;
    public final n4b o2;
    public final ka5 p2;
    public final q75 q2;

    public b85(Context context, int i, boolean z, fm0 fm0Var, x75 x75Var, z75 z75Var, krd krdVar) {
        super(context, (e) null, true, false, krdVar);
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
        this.q2 = new q75(this, (byte) 0);
        this.a = i;
        this.R1 = z;
        this.S1 = x75Var != null ? null : fm0Var;
        this.T1 = x75Var;
        this.U1 = z75Var;
        this.t1 = 0.35f;
        int i2 = ord.U6;
        q0(i2);
        G(i2);
        an.F2(this.n1);
        this.u1 = false;
        wi0 wi0Var = new wi0(this.Y0, new t55((Object) this, (byte) 2));
        oo9 oo9Var = this.m1;
        int i3 = this.v0;
        oo9Var.setPadding(i3, 0, i3, 0);
        this.m1.z1();
        lh3 lh3Var = new lh3();
        lh3Var.m = false;
        lh3Var.C = false;
        lh3Var.o(d93.h);
        lh3Var.n(350L);
        this.m1.setItemAnimator(lh3Var);
        this.m1.setOnScrollListener(new ts2(this, (byte) 16));
        this.m1.addOnLayoutChangeListener(new pn1(this, (byte) 4));
        this.m1.setOnItemClickListener(new ht((Object) this, (Object) z75Var, (Object) x75Var, (byte) 1));
        n4b n4bVar = new n4b(context, krdVar);
        this.o2 = n4bVar;
        n4bVar.setBackButtonImage(R.drawable.ic_ab_back);
        n4bVar.setTitle(F0());
        if (x75Var != null) {
            n4bVar.setSubtitle(null);
        }
        n4bVar.setActionBarMenuOnItemClick(new sk2(this, (byte) 20));
        u4b a = n4bVar.E().a(2, R.drawable.outline_header_search);
        a.setContentDescription(qo6.M0(2131745398, null));
        a.N();
        a.H0 = new h40(this, (byte) 11);
        n4bVar.setSearchFieldHint(qo6.M0(2131745398, null));
        wi0Var.j((FrameLayout) this.b, this.m1, n4bVar, krdVar);
        int i4 = this.v0;
        an.A3(n4bVar, i4, 0, i4, 0);
        ka5 b = wi0Var.b(n4bVar);
        this.p2 = b;
        n4bVar.setBackground(b);
        this.Y0.i(this.b);
        if (x75Var != null) {
            int M = an.M(72.0f);
            oo9 oo9Var2 = this.m1;
            int i5 = this.v0;
            oo9Var2.setPadding(i5, 0, i5, M);
            this.m1.setClipToPadding(false);
            i22 i22Var = new i22(context);
            i22Var.setupColorKey(i2);
            i22Var.setFadeZoneBottom(M);
            i22Var.setFadeHeightBottom(an.M(24.0f));
            ViewGroup viewGroup = this.b;
            int i6 = this.v0;
            viewGroup.addView(i22Var, tzg.f(72.0f, -1, 80, i6, 0, i6, 0));
            z71 g = ayb.g(24, krdVar, context, true);
            this.Z1 = g;
            g.setShowZero(false);
            g.i(x75Var.b, false, true);
            g.setOnClickListener(new t75(this, (byte) 0));
            this.b.addView(g, tzg.f(48.0f, -1, 80, an.M(12.0f) + this.v0, 0, an.M(12.0f) + this.v0, an.M(12.0f)));
            g.c(linkedHashMap.size(), false);
            g.setEnabled(!linkedHashMap.isEmpty());
        }
        arrayList.addAll(b03.r(i).i0);
        hashMap.putAll(b03.r(i).k0);
        arrayList2.addAll(b03.r(i).l0);
        arrayList3.addAll(q57.e0(i).m1);
        if (!z && x75Var == null && z75Var == null) {
            z2 = true;
            jq0.l(i, null, new r75(this, 1 == true ? 1 : 0));
            z3 = false;
            sgb.v(i, false).U();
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
            spannableStringBuilder.setSpan(new u75(i, i4 == 2), length2, spannableStringBuilder.length(), 33);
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

    public static b85 b1(e eVar, boolean z, fm0 fm0Var, x75 x75Var) {
        if (eVar == null || eVar.getContext() == null) {
            return null;
        }
        b85 b85Var = r2;
        if (b85Var != null) {
            return b85Var;
        }
        b85 b85Var2 = new b85(eVar.getContext(), eVar.getCurrentAccount(), z, fm0Var, x75Var, null, eVar.getResourceProvider());
        if (!an.S1() && !an.w1(eVar)) {
            b85Var2.U(eVar);
        }
        eVar.showDialog(b85Var2);
        r2 = b85Var2;
        return b85Var2;
    }

    public static b85 c1(boolean z, fm0 fm0Var) {
        return b1(LaunchActivity.R(), z, fm0Var, null);
    }

    public static void d1(fm0 fm0Var) {
        c1(true, fm0Var);
    }

    public static int f1(String str, ArrayList arrayList) {
        int i;
        if (arrayList.size() > 1) {
            arrayList.add(lce.E(null));
            i = an.M(12.0f);
        } else {
            i = 0;
        }
        if (str == null) {
            return i;
        }
        arrayList.add(lce.v(str));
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
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(oo9Var, getContext(), this.a, 0, false, new j35((Object) this, (byte) 2), this.K0);
        this.h2 = wdeVar;
        wdeVar.r = false;
        return wdeVar;
    }

    @Override // e11
    public final CharSequence F0() {
        x75 x75Var = this.T1;
        if (x75Var != null) {
            return x75Var.a;
        }
        z75 z75Var = this.U1;
        if (z75Var != null) {
            return z75Var.a;
        }
        return qo6.M0(this.R1 ? 2131749278 : 2131749272, null);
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
        kq7 w1 = kq7.w1(this.a);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            long n = dm3.n((TLRPC.Peer) obj);
            if (n != 0 && hashSet.add(Long.valueOf(n))) {
                if (n < 0) {
                    TLRPC.Chat O0 = w1.O0(Long.valueOf(-n));
                    if (this.U1 != null && O0 != null && yg2.V(O0)) {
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
        x75 x75Var;
        int size = arrayList2.size();
        boolean z = true;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            TLRPC.User user = (TLRPC.User) obj;
            if (user != null && !user.bot && !zfe.C(user.id) && ((x75Var = this.T1) == null || (!user.self && !zfe.z(user)))) {
                if (z) {
                    i2 += f1(str, arrayList);
                    z = false;
                }
                if (x75Var != null) {
                    boolean containsKey = this.Y1.containsKey(Long.valueOf(user.id));
                    int i4 = w75.b;
                    lce M = lce.M(w75.class);
                    M.d = i;
                    M.y = user.id;
                    M.H = user;
                    M.e = containsKey;
                    arrayList.add(M);
                } else {
                    qk3 qk3Var = (str2 == null && this.U1 == null) ? new qk3(this, user, (byte) 23) : null;
                    int i5 = a85.b;
                    lce M2 = lce.M(a85.class);
                    M2.d = i;
                    M2.y = user.id;
                    M2.H = user;
                    M2.n = str2;
                    M2.E = qk3Var;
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

    public final kr2 W0(int i, int i2) {
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        kr2 kr2Var = new kr2(ord.I(an.M(40.0f), i2), mutate);
        int M = an.M(24.0f);
        int M2 = an.M(24.0f);
        kr2Var.e = M;
        kr2Var.f = M2;
        return kr2Var;
    }

    public final float Y0() {
        float f = Float.MAX_VALUE;
        int i = 0;
        while (true) {
            oo9 oo9Var = this.m1;
            if (i >= oo9Var.getChildCount()) {
                return f;
            }
            View childAt = oo9Var.getChildAt(i);
            int U = RecyclerView.U(childAt);
            if (U == 1) {
                return oo9Var.getY() + childAt.getY();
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
        q75 q75Var = this.q2;
        an.r(q75Var);
        if (this.k2 > 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.k2, true);
        }
        this.k2 = -1;
        this.e2.clear();
        this.f2.clear();
        if (!TextUtils.isEmpty(this.j2)) {
            this.k2 = 0;
            an.i3(q75Var, 350L);
        }
        this.h2.O(true);
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.V2) {
            dismiss();
            return;
        }
        if (i == e38.N) {
            ArrayList arrayList = this.a2;
            if (arrayList.isEmpty()) {
                b03 r = b03.r(this.a);
                arrayList.addAll(r.i0);
                this.b2.putAll(r.k0);
                this.c2.addAll(r.l0);
                this.h2.O(true);
                return;
            }
            return;
        }
        if (i != e38.U0) {
            if (i == e38.G0) {
                this.h2.O(true);
            }
        } else {
            ArrayList arrayList2 = this.d2;
            if (arrayList2.isEmpty()) {
                arrayList2.addAll(q57.e0(this.a).m1);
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
        qhe qheVar = this.U1.e;
        if (qheVar != null) {
            qheVar.a(Long.valueOf(j));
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
        e38 f = e38.f(this.a);
        f.b(this, e38.V2);
        f.b(this, e38.G0);
        f.b(this, e38.N);
        f.b(this, e38.U0);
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
        e38 f = e38.f(this.a);
        f.n(this, e38.V2);
        f.n(this, e38.G0);
        f.n(this, e38.N);
        f.n(this, e38.U0);
    }
}
