// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class bt0 extends FrameLayout {
    public static final /* synthetic */ int K = 0;
    public boolean H;
    public final ys0 I;
    public final /* synthetic */ koa J;
    public qdb a;
    public int b;
    public final us0 c;
    public final r4f d;
    public final qe3 e;
    public final r22 f;
    public final td5 h;
    public final vs0 n;
    public final ws0 r;
    public final zab s;
    public final u8 w;
    public final v61 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bt0(koa koaVar, Context context) {
        super(context);
        this.J = koaVar;
        this.b = Utilities.j(fna.q1, 6, 2);
        this.f = new r22();
        byte b = 0;
        this.y = false;
        this.H = false;
        r4f r4fVar = new r4f();
        this.d = r4fVar;
        r4fVar.O = new ts0(this, b);
        r4fVar.x1(this.b);
        qe3 qe3Var = new qe3();
        this.e = qe3Var;
        qe3Var.n(280L);
        qe3Var.o(h63.h);
        qe3Var.m = false;
        us0 us0Var = new us0(this, context);
        this.c = us0Var;
        byte b2 = 1;
        us0Var.setScrollingTouchSlop(1);
        us0Var.setPinnedSectionOffsetY(-nm.M(2.0f));
        us0Var.setPadding(0, nm.M(2.0f), 0, 0);
        us0Var.setItemAnimator(null);
        us0Var.setClipToPadding(false);
        us0Var.setSectionsType(2);
        us0Var.setLayoutManager(r4fVar);
        addView(us0Var, nqh.c(-1.0f, -1));
        us0Var.i(new ws(this, b2));
        us0Var.setOnItemClickListener(new t(this, (byte) 8));
        us0Var.setOnItemLongClickListener(new ag0(this, (byte) 13));
        vs0 vs0Var = new vs0(this, context);
        this.n = vs0Var;
        us0Var.setAdapter(vs0Var);
        ws0 ws0Var = new ws0(this, context);
        this.r = ws0Var;
        ws0Var.x = false;
        zab zabVar = new zab(context, ws0Var, 1, null);
        this.s = zabVar;
        zabVar.setVisibility(8);
        zabVar.setAnimateLayoutChange(true);
        addView(zabVar, nqh.c(-1.0f, -1));
        zabVar.setOnTouchListener(new q8((byte) 17));
        zabVar.e(true, false);
        zabVar.b.setVisibility(8);
        zabVar.d.setText(ki6.M0(2131746262, null));
        zabVar.e.setText(ki6.G(gj7.w1(koaVar.b).r4.I2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
        String M0 = ki6.M0(2131746266, null);
        v61 v61Var = zabVar.f;
        v61Var.i(M0, false, true);
        v61Var.setVisibility(0);
        v61Var.setOnClickListener(new ss0(this, b));
        u8 u8Var = new u8(this, context);
        this.w = u8Var;
        int i = aje.s6;
        wie wieVar = koaVar.c;
        cke.X(u8Var, i, wieVar);
        u8Var.setText(ki6.M0(2131746267, null));
        u8Var.setTextSize(1, 14.0f);
        u8Var.setTextAlignment(4);
        u8Var.setGravity(17);
        u8Var.setTypeface(nm.o());
        LinearLayout.LayoutParams t = nqh.t(yv7.u2, -2, 17, 0, 17, 0, 12);
        oje ojeVar = zabVar.a;
        ojeVar.addView(u8Var, t);
        v61 v61Var2 = new v61(wieVar, context, false);
        this.x = v61Var2;
        v61Var2.setMinWidth(nm.M(200.0f));
        ojeVar.addView(v61Var2, nqh.r(-2, 44, 17));
        zabVar.addView(ws0Var, 0, nqh.c(-1.0f, -1));
        us0Var.setEmptyView(zabVar);
        us0Var.a2 = true;
        us0Var.b2 = false;
        new m16(new t30(this, b2)).h(us0Var);
        fj2 fj2Var = new fj2(this);
        td5 td5Var = new td5(us0Var, fj2Var, ft0.K);
        this.h = td5Var;
        xd5 xd5Var = new xd5(us0Var, td5Var, fj2Var);
        us0Var.s3 = td5Var;
        us0Var.t3 = xd5Var;
        us0Var.k(td5Var.d);
        ys0 ys0Var = new ys0(context, wieVar);
        this.I = ys0Var;
        addView(ys0Var, nqh.e(-1, -2, 48));
    }

    public final void a(xqa xqaVar) {
        td5 td5Var = this.h;
        if (td5Var != null && td5Var.g()) {
            xqaVar.d0 = false;
            xqaVar.c0 = false;
            xqaVar.e0 = false;
            return;
        }
        this.c.getClass();
        int U = RecyclerView.U(xqaVar);
        int i = this.d.J;
        xqaVar.e0 = U >= 0 && U < i;
        int i2 = U % i;
        xqaVar.c0 = i2 == 0;
        xqaVar.d0 = i2 == i - 1;
    }

    public final void b() {
        us0 us0Var = this.c;
        int childCount = us0Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = us0Var.getChildAt(i);
            if (childAt instanceof xqa) {
                a((xqa) childAt);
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
        int i2 = this.J.b;
        qdb qdbVar = this.a;
        int size = qdbVar == null ? 0 : qdbVar.i.size();
        qdb qdbVar2 = this.a;
        byte b = 1;
        boolean z = qdbVar2 == null || TextUtils.isEmpty(qdbVar2.E);
        int i3 = size > 0 ? 0 : 8;
        ys0 ys0Var = this.I;
        ys0Var.setVisibility(i3);
        String M02 = z ? ki6.M0(2131746259, null) : ki6.a0(null, null, 2131746258, yye.G0(this.a.E, null, null));
        String M03 = ki6.M0(2131746281, null);
        qz qzVar = new qz(this, (byte) 27);
        if (z) {
            i = 2131746261;
        } else {
            if (size > 0) {
                M0 = null;
                a6f a6fVar = (!z || size <= 0) ? new a6f(this, z, (byte) 4) : null;
                v61 v61Var = (v61) ys0Var.e;
                ((TextView) ys0Var.b).setText(M02);
                vb vbVar = (vb) ys0Var.c;
                vbVar.i(M03, false, true);
                vbVar.setOnClickListener(new j1(qzVar, (byte) 21));
                xs0 xs0Var = (xs0) ys0Var.d;
                if (M0 != null) {
                    xs0Var.setVisibility(8);
                    v61Var.setVisibility(8);
                } else {
                    xs0Var.setVisibility(0);
                    v61Var.setVisibility(0);
                    v61Var.i(M0, false, true);
                    v61Var.setOnClickListener(new j1(a6fVar, (byte) 22));
                }
                u8 u8Var = this.w;
                v61 v61Var2 = this.x;
                zab zabVar = this.s;
                if (z) {
                    zabVar.d.setVisibility(8);
                    zabVar.e.setText(ki6.a0(null, null, 2131746258, yye.G0(this.a.E, null, null)));
                    zabVar.f.i(ki6.M0(2131746266, null), false, true);
                    u8Var.setVisibility(0);
                    v61Var2.setVisibility(0);
                    v61Var2.i(ki6.M0(2131746260, null), false, true);
                    v61Var2.setOnClickListener(new ss0(this, b));
                } else {
                    zabVar.d.setVisibility(0);
                    zabVar.d.setText(ki6.M0(2131746262, null));
                    zabVar.e.setText(ki6.G(gj7.w1(i2).r4.I2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
                    zabVar.f.i(ki6.M0(2131746266, null), false, true);
                    u8Var.setVisibility(8);
                    v61Var2.setVisibility(8);
                }
                zabVar.f.setVisibility(this.n.b() >= gj7.w1(i2).r4.I2.f() ? 8 : 0);
            }
            i = 2131746260;
        }
        M0 = ki6.M0(i, null);
        if (z) {
        }
        v61 v61Var3 = (v61) ys0Var.e;
        ((TextView) ys0Var.b).setText(M02);
        vb vbVar2 = (vb) ys0Var.c;
        vbVar2.i(M03, false, true);
        vbVar2.setOnClickListener(new j1(qzVar, (byte) 21));
        xs0 xs0Var2 = (xs0) ys0Var.d;
        if (M0 != null) {
        }
        u8 u8Var2 = this.w;
        v61 v61Var22 = this.x;
        zab zabVar2 = this.s;
        if (z) {
        }
        zabVar2.f.setVisibility(this.n.b() >= gj7.w1(i2).r4.I2.f() ? 8 : 0);
    }

    public final void d(int i) {
        if (i > 0) {
            int M = nm.M(2.0f);
            int i2 = this.d.J;
            int M2 = nm.M(2.0f);
            r22 r22Var = this.f;
            r22Var.b(i, M, i2, M2);
            int i3 = r22Var.d;
            int i4 = r22Var.e;
            us0 us0Var = this.c;
            if (us0Var.getPaddingLeft() == i3 && us0Var.getPaddingRight() == i4) {
                return;
            }
            us0Var.setPadding(i3, us0Var.getPaddingTop(), i4, us0Var.getPaddingBottom());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        us0 us0Var = this.c;
        us0Var.setPadding(us0Var.getPaddingLeft(), us0Var.i3, us0Var.getPaddingRight(), this.I.getMeasuredHeight() + nm.M(42.0f));
    }

    public void setList(qdb qdbVar) {
        if (this.a != qdbVar) {
            this.h.c();
            this.y = false;
            this.H = false;
            this.b = this.J.H;
        }
        this.a = qdbVar;
        vs0 vs0Var = this.n;
        vs0Var.e = qdbVar;
        vs0Var.M();
        vs0Var.f();
        c();
    }

    public void setVisibleHeight(int i) {
        float f = (-(getMeasuredHeight() - Math.max(i, nm.M(280.0f)))) / 2.0f;
        this.s.setTranslationY(f);
        this.r.setTranslationY(-f);
    }
}
