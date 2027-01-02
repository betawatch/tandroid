// default package

import android.app.Activity;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rv9 extends FrameLayout implements fq7 {
    public int H;
    public int I;
    public final Activity J;
    public final e K;
    public boolean L;
    public nh4 M;
    public final jh4 N;
    public String O;
    public String P;
    public lv9 Q;
    public final f79 R;
    public boolean S;
    public boolean T;
    public final r0b a;
    public final b78 b;
    public final xc c;
    public final int d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public final ArrayList n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public rv9(int i, e eVar) {
        super(eVar.getParentActivity());
        byte b = 21;
        xc xcVar = new xc(this, b);
        this.c = xcVar;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.s = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.H = -1;
        this.I = -1;
        this.N = new jh4(0, 0L);
        this.K = eVar;
        this.J = eVar.getParentActivity();
        this.d = i;
        b78 b78Var = new b78((byte) 3, getContext(), this);
        this.b = b78Var;
        new zv5(new n30(this, (byte) 6)).h(b78Var);
        addView(b78Var);
        eVar.getParentActivity();
        b78Var.setLayoutManager(new nt((byte) 15));
        b78Var.setAdapter(xcVar);
        b78Var.setOnScrollListener(new d67(this, b));
        wb3 wb3Var = new wb3();
        wb3Var.C = false;
        wb3Var.m = false;
        b78Var.setItemAnimator(wb3Var);
        b78Var.setOnItemClickListener(new nv9(this, i, (byte) 0));
        b78Var.setOnItemLongClickListener(new mr9(this, (byte) 1));
        this.R = new f79(b78Var, true);
        fl4 fl4Var = new fl4(getContext(), null);
        addView(fl4Var);
        fl4Var.setUseHeaderOffset(true);
        fl4Var.setViewType(3);
        fl4Var.setVisibility(8);
        r0b r0bVar = new r0b(getContext(), fl4Var, 1, null);
        this.a = r0bVar;
        addView(r0bVar);
        b78Var.setEmptyView(r0bVar);
        sc4.I(i).A(arrayList);
    }

    public final void a() {
        b78 b78Var;
        n57 message;
        int i = this.d;
        if (yhf.h(i).p() || (b78Var = this.b) == null) {
            return;
        }
        for (int i2 = 0; i2 < b78Var.getChildCount(); i2++) {
            try {
                View childAt = b78Var.getChildAt(i2);
                if ((childAt instanceof pv9) && (message = ((pv9) childAt).a.getMessage()) != null) {
                    int l = sc4.I(i).l(message.W0());
                    if (l != 0) {
                        c(false, l == 2);
                    } else {
                        int n = sc4.I(i).n(message.W0());
                        if (n != 0) {
                            c(true, n == 2);
                        } else {
                            continue;
                        }
                    }
                    return;
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
    }

    public final void b(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.T = z;
        setPadding(0, i, 0, i2);
        b78 b78Var = this.b;
        if (z) {
            b78Var.y1(0, i, 0, i2);
        } else {
            b78Var.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) b78Var.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.T = false;
    }

    public final void c(boolean z, boolean z2) {
        if (this.K == null || !this.b.K) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (z2 || currentTimeMillis - ConnectionsManager.lastPremiumFloodWaitShown >= rd7.w1(this.d).r4.B2.f() * 1000) {
            ConnectionsManager.lastPremiumFloodWaitShown = currentTimeMillis;
            if (yhf.h(this.d).p() || rd7.w1(this.d).R3()) {
                return;
            }
            int i = this.d;
            SpannableString spannableString = new SpannableString(Double.toString(Math.round(((float) (z ? rd7.w1(i).r4.H3.i : rd7.w1(i).r4.I3.i)) * 10.0f) / 10.0d).replaceAll("\\.0$", ""));
            spannableString.setSpan(new wef(pm.o()), 0, spannableString.length(), 33);
            if (this.K.hasStoryViewer()) {
                return;
            }
            w31 I = d41.b0(this.K).I(R.raw.speed_limit, md6.M0(z ? 2131743153 : 2131751271, null), pm.L2(pm.S2(md6.M0(z ? 2131743152 : 2131751270, null), -1, 2, new mv9(this, (byte) 1), null), spannableString, "%d"));
            I.j = 8000;
            I.k(false);
        }
    }

    public final void d(boolean z) {
        xc xcVar = this.c;
        xcVar.m(0, ((rv9) xcVar.d).r);
        if (!TextUtils.isEmpty(this.O)) {
            int i = this.d;
            if (!cr3.q(i).K.isEmpty() || !cr3.q(i).L.isEmpty()) {
                this.a.setStickerType(1);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                sc4.I(this.d).A(arrayList);
                sc4.I(this.d).S(arrayList2);
                String lowerCase = this.O.toLowerCase();
                boolean equals = lowerCase.equals(this.P);
                this.P = lowerCase;
                Utilities.g.a(this.Q);
                kp3 kp3Var = Utilities.g;
                lv9 lv9Var = new lv9(this, arrayList, lowerCase, arrayList2);
                this.Q = lv9Var;
                kp3Var.c(lv9Var, equals ? 0L : 300L);
                this.n.clear();
                this.h.clear();
                if (equals) {
                    return;
                }
                this.a.e(true, true);
                e(this.h, this.n, z);
                return;
            }
        }
        if (this.r == 0) {
            this.R.b(0);
        }
        if (this.S) {
            this.h.clear();
            this.n.clear();
        }
        sc4.I(this.d).A(this.h);
        sc4.I(this.d).S(this.n);
        for (int i2 = 0; i2 < this.e.size(); i2++) {
            ((n57) this.e.get(i2)).a6(null, true);
        }
        for (int i3 = 0; i3 < this.f.size(); i3++) {
            ((n57) this.f.get(i3)).a6(null, true);
        }
        this.P = null;
        e(this.h, this.n, z);
        if (this.r == 0) {
            this.a.e(false, false);
            this.a.d.setText(md6.M0(2131745337, null));
            this.a.e.setVisibility(8);
        }
        this.a.setStickerType(9);
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.k5) {
            if (getVisibility() == 0) {
                cr3.q(this.d).M.clear();
            }
            d(true);
        } else if (i == jq7.z3) {
            a();
        }
    }

    public final void e(ArrayList arrayList, ArrayList arrayList2, boolean z) {
        z89 W;
        xc xcVar = this.c;
        if (!z) {
            f(arrayList, arrayList2);
            xcVar.f();
            return;
        }
        int i = this.s;
        int i2 = this.w;
        int i3 = this.x;
        int i4 = this.y;
        int i5 = this.H;
        int i6 = this.I;
        int i7 = this.r;
        ArrayList arrayList3 = new ArrayList(this.e);
        ArrayList arrayList4 = new ArrayList(this.f);
        f(arrayList, arrayList2);
        vp7.a(new ov9(this, i7, i, i4, i2, i3, arrayList3, i5, i6, arrayList4), true).c(xcVar);
        int i8 = 0;
        while (true) {
            b78 b78Var = this.b;
            if (i8 >= b78Var.getChildCount()) {
                return;
            }
            View childAt = b78Var.getChildAt(i8);
            int U = RecyclerView.U(childAt);
            if (U >= 0 && (W = b78Var.W(childAt)) != null && !W.r()) {
                if (childAt instanceof u85) {
                    xcVar.t(W, U);
                } else if (childAt instanceof pv9) {
                    aea aeaVar = ((pv9) childAt).a;
                    aeaVar.g(true);
                    int j1 = aeaVar.getMessage().j1();
                    long E0 = n57.E0(aeaVar.getMessage().k);
                    jh4 jh4Var = this.N;
                    jh4Var.a = E0;
                    jh4Var.b = j1;
                    aeaVar.b(this.M.a(jh4Var), true);
                }
            }
            i8++;
        }
    }

    public final void f(ArrayList arrayList, ArrayList arrayList2) {
        ArrayList arrayList3 = this.e;
        arrayList3.clear();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            n57 n57Var = (n57) obj;
            if (!n57Var.u4() && !n57.f5(n57Var.k)) {
                arrayList3.add(n57Var);
            }
        }
        ArrayList arrayList4 = this.f;
        arrayList4.clear();
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            n57 n57Var2 = (n57) obj2;
            if (!n57Var2.u4() && !n57.f5(n57Var2.k)) {
                arrayList4.add(n57Var2);
            }
        }
        this.r = 0;
        this.s = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.H = -1;
        this.I = -1;
        this.L = false;
        if (!arrayList3.isEmpty()) {
            int i4 = this.r;
            int i5 = i4 + 1;
            this.r = i5;
            this.s = i4;
            this.w = i5;
            int size3 = arrayList3.size() + i5;
            this.r = size3;
            this.x = size3;
            while (true) {
                if (i >= arrayList3.size()) {
                    break;
                }
                if (sc4.I(this.d).V(((n57) arrayList3.get(i)).W0())) {
                    this.L = true;
                    break;
                }
                i++;
            }
        }
        if (arrayList4.isEmpty()) {
            return;
        }
        int i6 = this.r;
        int i7 = i6 + 1;
        this.r = i7;
        this.y = i6;
        this.H = i7;
        int size4 = arrayList4.size() + i7;
        this.r = size4;
        this.I = size4;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jq7.f(this.d).b(this, jq7.k5);
        jq7.f(this.d).b(this, jq7.z3);
        if (getVisibility() == 0) {
            cr3.q(this.d).M.clear();
        }
        byte b = 0;
        if (!this.S) {
            this.S = true;
            Utilities.g.b(new mv9(this, b));
        }
        d(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.d;
        jq7.f(i).n(this, jq7.k5);
        jq7.f(i).n(this, jq7.z3);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.T) {
            return;
        }
        super.requestLayout();
    }

    public void setUiCallback(nh4 nh4Var) {
        this.M = nh4Var;
    }
}
