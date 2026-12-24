// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ls0 extends FrameLayout {
    public static final /* synthetic */ int H = 0;
    public boolean E;
    public final is0 F;
    public final /* synthetic */ lra G;
    public lhb a;
    public int b;
    public final fs0 c;
    public final mmc d;
    public final qe3 e;
    public final q22 f;
    public final pc5 h;
    public final gs0 n;
    public final hs0 r;
    public final teb s;
    public final w8 w;
    public final l61 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ls0(lra lraVar, Context context) {
        super(context);
        this.G = lraVar;
        this.b = Utilities.j(hqa.r1, 6, 2);
        this.f = new q22();
        byte b = 0;
        this.y = false;
        this.E = false;
        mmc mmcVar = new mmc();
        this.d = mmcVar;
        mmcVar.O = new es0(this, b);
        mmcVar.x1(this.b);
        qe3 qe3Var = new qe3();
        this.e = qe3Var;
        qe3Var.n(280L);
        qe3Var.o(a73.h);
        qe3Var.m = false;
        fs0 fs0Var = new fs0(this, context);
        this.c = fs0Var;
        byte b2 = 1;
        fs0Var.setScrollingTouchSlop(1);
        fs0Var.setPinnedSectionOffsetY(-bm.M(2.0f));
        fs0Var.setPadding(0, bm.M(2.0f), 0, 0);
        fs0Var.setItemAnimator(null);
        fs0Var.setClipToPadding(false);
        fs0Var.setSectionsType(2);
        fs0Var.setLayoutManager(mmcVar);
        addView(fs0Var, n6f.c(-1.0f, -1));
        fs0Var.i(new ks(this, b2));
        fs0Var.setOnItemClickListener(new u(this, (byte) 7));
        fs0Var.setOnItemLongClickListener(new mh0(this, (byte) 11));
        gs0 gs0Var = new gs0(this, context);
        this.n = gs0Var;
        fs0Var.setAdapter(gs0Var);
        hs0 hs0Var = new hs0(this, context);
        this.r = hs0Var;
        hs0Var.x = false;
        teb tebVar = new teb(context, hs0Var, 1, null);
        this.s = tebVar;
        tebVar.setVisibility(8);
        tebVar.setAnimateLayoutChange(true);
        addView(tebVar, n6f.c(-1.0f, -1));
        tebVar.setOnTouchListener(new s8((byte) 17));
        tebVar.e(true, false);
        tebVar.b.setVisibility(8);
        tebVar.d.setText(wi6.M0(2131746290, null));
        tebVar.e.setText(wi6.G(pk7.u1(lraVar.b).n4.H2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
        String M0 = wi6.M0(2131746294, null);
        l61 l61Var = tebVar.f;
        l61Var.i(M0, false, true);
        l61Var.setVisibility(0);
        l61Var.setOnClickListener(new ds0(this, b));
        w8 w8Var = new w8(this, context);
        this.w = w8Var;
        int i = p0c.s6;
        k0c k0cVar = lraVar.c;
        r1c.X(w8Var, i, k0cVar);
        w8Var.setText(wi6.M0(2131746295, null));
        w8Var.setTextSize(1, 14.0f);
        w8Var.setTextAlignment(4);
        w8Var.setGravity(17);
        w8Var.setTypeface(bm.o());
        LinearLayout.LayoutParams t = n6f.t(xw7.u2, -2, 17, 0, 17, 0, 12);
        d1c d1cVar = tebVar.a;
        d1cVar.addView(w8Var, t);
        l61 l61Var2 = new l61(k0cVar, context, false);
        this.x = l61Var2;
        l61Var2.setMinWidth(bm.M(200.0f));
        d1cVar.addView(l61Var2, n6f.r(-2, 44, 17));
        tebVar.addView(hs0Var, 0, n6f.c(-1.0f, -1));
        fs0Var.setEmptyView(tebVar);
        fs0Var.X1 = true;
        fs0Var.Y1 = false;
        new m16(new z20(this, b2)).h(fs0Var);
        a57 a57Var = new a57(this);
        pc5 pc5Var = new pc5(fs0Var, a57Var, ps0.H);
        this.h = pc5Var;
        tc5 tc5Var = new tc5(fs0Var, pc5Var, a57Var);
        fs0Var.p3 = pc5Var;
        fs0Var.q3 = tc5Var;
        fs0Var.k(pc5Var.d);
        is0 is0Var = new is0(context, k0cVar);
        this.F = is0Var;
        addView(is0Var, n6f.e(-1, -2, 48));
    }

    public final void a(nua nuaVar) {
        pc5 pc5Var = this.h;
        if (pc5Var != null && pc5Var.g()) {
            nuaVar.a0 = false;
            nuaVar.W = false;
            nuaVar.b0 = false;
            return;
        }
        this.c.getClass();
        int U = RecyclerView.U(nuaVar);
        int i = this.d.J;
        nuaVar.b0 = U >= 0 && U < i;
        int i2 = U % i;
        nuaVar.W = i2 == 0;
        nuaVar.a0 = i2 == i - 1;
    }

    public final void b() {
        fs0 fs0Var = this.c;
        int childCount = fs0Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = fs0Var.getChildAt(i);
            if (childAt instanceof nua) {
                a((nua) childAt);
                childAt.invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        int i;
        String M0;
        int i2 = this.G.b;
        lhb lhbVar = this.a;
        int size = lhbVar == null ? 0 : lhbVar.i.size();
        lhb lhbVar2 = this.a;
        byte b = 1;
        boolean z = lhbVar2 == null || TextUtils.isEmpty(lhbVar2.E);
        int i3 = size > 0 ? 0 : 8;
        is0 is0Var = this.F;
        is0Var.setVisibility(i3);
        String M02 = z ? wi6.M0(2131746287, null) : wi6.a0(null, null, 2131746286, qgc.G0(this.a.E, null, null));
        String M03 = wi6.M0(2131746309, null);
        vz vzVar = new vz(this, (byte) 26);
        if (z) {
            i = 2131746289;
        } else {
            if (size > 0) {
                M0 = null;
                ync yncVar = (!z || size <= 0) ? new ync((byte) 4, this, z) : null;
                l61 l61Var = (l61) is0Var.e;
                ((TextView) is0Var.b).setText(M02);
                xb xbVar = (xb) is0Var.c;
                xbVar.i(M03, false, true);
                xbVar.setOnClickListener(new k1(vzVar, (byte) 20));
                w8 w8Var = (w8) is0Var.d;
                if (M0 != null) {
                    w8Var.setVisibility(8);
                    l61Var.setVisibility(8);
                } else {
                    w8Var.setVisibility(0);
                    l61Var.setVisibility(0);
                    l61Var.i(M0, false, true);
                    l61Var.setOnClickListener(new k1(yncVar, (byte) 21));
                }
                w8 w8Var2 = this.w;
                l61 l61Var2 = this.x;
                teb tebVar = this.s;
                if (z) {
                    tebVar.d.setVisibility(8);
                    tebVar.e.setText(wi6.a0(null, null, 2131746286, qgc.G0(this.a.E, null, null)));
                    tebVar.f.i(wi6.M0(2131746294, null), false, true);
                    w8Var2.setVisibility(0);
                    l61Var2.setVisibility(0);
                    l61Var2.i(wi6.M0(2131746288, null), false, true);
                    l61Var2.setOnClickListener(new ds0(this, b));
                } else {
                    tebVar.d.setVisibility(0);
                    tebVar.d.setText(wi6.M0(2131746290, null));
                    tebVar.e.setText(wi6.G(pk7.u1(i2).n4.H2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
                    tebVar.f.i(wi6.M0(2131746294, null), false, true);
                    w8Var2.setVisibility(8);
                    l61Var2.setVisibility(8);
                }
                tebVar.f.setVisibility(this.n.b() >= pk7.u1(i2).n4.H2.f() ? 8 : 0);
            }
            i = 2131746288;
        }
        M0 = wi6.M0(i, null);
        if (z) {
        }
        l61 l61Var3 = (l61) is0Var.e;
        ((TextView) is0Var.b).setText(M02);
        xb xbVar2 = (xb) is0Var.c;
        xbVar2.i(M03, false, true);
        xbVar2.setOnClickListener(new k1(vzVar, (byte) 20));
        w8 w8Var3 = (w8) is0Var.d;
        if (M0 != null) {
        }
        w8 w8Var22 = this.w;
        l61 l61Var22 = this.x;
        teb tebVar2 = this.s;
        if (z) {
        }
        tebVar2.f.setVisibility(this.n.b() >= pk7.u1(i2).n4.H2.f() ? 8 : 0);
    }

    public final void d(int i) {
        if (i > 0) {
            int M = bm.M(2.0f);
            int i2 = this.d.J;
            int M2 = bm.M(2.0f);
            q22 q22Var = this.f;
            q22Var.b(i, M, i2, M2);
            int i3 = q22Var.d;
            int i4 = q22Var.e;
            fs0 fs0Var = this.c;
            if (fs0Var.getPaddingLeft() == i3 && fs0Var.getPaddingRight() == i4) {
                return;
            }
            fs0Var.setPadding(i3, fs0Var.getPaddingTop(), i4, fs0Var.getPaddingBottom());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        fs0 fs0Var = this.c;
        fs0Var.setPadding(fs0Var.getPaddingLeft(), fs0Var.f3, fs0Var.getPaddingRight(), this.F.getMeasuredHeight() + bm.M(42.0f));
    }

    public void setList(lhb lhbVar) {
        if (this.a != lhbVar) {
            this.h.c();
            this.y = false;
            this.E = false;
            this.b = this.G.E;
        }
        this.a = lhbVar;
        gs0 gs0Var = this.n;
        gs0Var.e = lhbVar;
        gs0Var.M();
        gs0Var.f();
        c();
    }

    public void setVisibleHeight(int i) {
        float f = (-(getMeasuredHeight() - Math.max(i, bm.M(280.0f)))) / 2.0f;
        this.s.setTranslationY(f);
        this.r.setTranslationY(-f);
    }
}
