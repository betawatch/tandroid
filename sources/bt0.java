// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bt0 extends FrameLayout {
    public static final /* synthetic */ int K = 0;
    public boolean H;
    public final ys0 I;
    public final /* synthetic */ dqa J;
    public jfb a;
    public int b;
    public final us0 c;
    public final j8f d;
    public final re3 e;
    public final s22 f;
    public final vd5 h;
    public final vs0 n;
    public final ws0 r;
    public final scb s;
    public final u8 w;
    public final w61 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bt0(dqa dqaVar, Context context) {
        super(context);
        this.J = dqaVar;
        this.b = Utilities.j(apa.q1, 6, 2);
        this.f = new s22();
        byte b = 0;
        this.y = false;
        this.H = false;
        j8f j8fVar = new j8f();
        this.d = j8fVar;
        j8fVar.O = new ts0(this, b);
        j8fVar.x1(this.b);
        re3 re3Var = new re3();
        this.e = re3Var;
        re3Var.n(280L);
        re3Var.o(i63.h);
        re3Var.m = false;
        us0 us0Var = new us0(this, context);
        this.c = us0Var;
        byte b2 = 1;
        us0Var.setScrollingTouchSlop(1);
        us0Var.setPinnedSectionOffsetY(-nm.M(2.0f));
        us0Var.setPadding(0, nm.M(2.0f), 0, 0);
        us0Var.setItemAnimator(null);
        us0Var.setClipToPadding(false);
        us0Var.setSectionsType(2);
        us0Var.setLayoutManager(j8fVar);
        addView(us0Var, euh.c(-1.0f, -1));
        us0Var.i(new ws(this, b2));
        us0Var.setOnItemClickListener(new t(this, (byte) 8));
        us0Var.setOnItemLongClickListener(new ag0(this, (byte) 13));
        vs0 vs0Var = new vs0(this, context);
        this.n = vs0Var;
        us0Var.setAdapter(vs0Var);
        ws0 ws0Var = new ws0(this, context);
        this.r = ws0Var;
        ws0Var.x = false;
        scb scbVar = new scb(context, ws0Var, 1, null);
        this.s = scbVar;
        scbVar.setVisibility(8);
        scbVar.setAnimateLayoutChange(true);
        addView(scbVar, euh.c(-1.0f, -1));
        scbVar.setOnTouchListener(new q8((byte) 17));
        scbVar.e(true, false);
        scbVar.b.setVisibility(8);
        scbVar.d.setText(fj6.M0(2131746229, null));
        scbVar.e.setText(fj6.G(mk7.w1(dqaVar.b).r4.K2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
        String M0 = fj6.M0(2131746233, null);
        w61 w61Var = scbVar.f;
        w61Var.i(M0, false, true);
        w61Var.setVisibility(0);
        w61Var.setOnClickListener(new ss0(this, b));
        u8 u8Var = new u8(this, context);
        this.w = u8Var;
        int i = yle.s6;
        ule uleVar = dqaVar.c;
        ane.X(u8Var, i, uleVar);
        u8Var.setText(fj6.M0(2131746234, null));
        u8Var.setTextSize(1, 14.0f);
        u8Var.setTextAlignment(4);
        u8Var.setGravity(17);
        u8Var.setTypeface(nm.o());
        LinearLayout.LayoutParams t = euh.t(ex7.u2, -2, 17, 0, 17, 0, 12);
        mme mmeVar = scbVar.a;
        mmeVar.addView(u8Var, t);
        w61 w61Var2 = new w61(uleVar, context, false);
        this.x = w61Var2;
        w61Var2.setMinWidth(nm.M(200.0f));
        mmeVar.addView(w61Var2, euh.r(-2, 44, 17));
        scbVar.addView(ws0Var, 0, euh.c(-1.0f, -1));
        us0Var.setEmptyView(scbVar);
        us0Var.a2 = true;
        us0Var.b2 = false;
        new n16(new t30(this, b2)).h(us0Var);
        gj2 gj2Var = new gj2(this);
        vd5 vd5Var = new vd5(us0Var, gj2Var, ft0.K);
        this.h = vd5Var;
        zd5 zd5Var = new zd5(us0Var, vd5Var, gj2Var);
        us0Var.s3 = vd5Var;
        us0Var.t3 = zd5Var;
        us0Var.k(vd5Var.d);
        ys0 ys0Var = new ys0(context, uleVar);
        this.I = ys0Var;
        addView(ys0Var, euh.e(-1, -2, 48));
    }

    public final void a(qsa qsaVar) {
        vd5 vd5Var = this.h;
        if (vd5Var != null && vd5Var.g()) {
            qsaVar.d0 = false;
            qsaVar.c0 = false;
            qsaVar.e0 = false;
            return;
        }
        this.c.getClass();
        int U = RecyclerView.U(qsaVar);
        int i = this.d.J;
        qsaVar.e0 = U >= 0 && U < i;
        int i2 = U % i;
        qsaVar.c0 = i2 == 0;
        qsaVar.d0 = i2 == i - 1;
    }

    public final void b() {
        us0 us0Var = this.c;
        int childCount = us0Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = us0Var.getChildAt(i);
            if (childAt instanceof qsa) {
                a((qsa) childAt);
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
        jfb jfbVar = this.a;
        int size = jfbVar == null ? 0 : jfbVar.i.size();
        jfb jfbVar2 = this.a;
        byte b = 1;
        boolean z = jfbVar2 == null || TextUtils.isEmpty(jfbVar2.E);
        int i3 = size > 0 ? 0 : 8;
        ys0 ys0Var = this.I;
        ys0Var.setVisibility(i3);
        String M02 = z ? fj6.M0(2131746226, null) : fj6.a0(null, null, 2131746225, h2f.H0(this.a.E, null, null));
        String M03 = fj6.M0(2131746248, null);
        qz qzVar = new qz(this, (byte) 27);
        if (z) {
            i = 2131746228;
        } else {
            if (size > 0) {
                M0 = null;
                s9f s9fVar = (!z || size <= 0) ? new s9f(this, z, (byte) 4) : null;
                w61 w61Var = (w61) ys0Var.e;
                ((TextView) ys0Var.b).setText(M02);
                vb vbVar = (vb) ys0Var.c;
                vbVar.i(M03, false, true);
                vbVar.setOnClickListener(new j1(qzVar, (byte) 21));
                xs0 xs0Var = (xs0) ys0Var.d;
                if (M0 != null) {
                    xs0Var.setVisibility(8);
                    w61Var.setVisibility(8);
                } else {
                    xs0Var.setVisibility(0);
                    w61Var.setVisibility(0);
                    w61Var.i(M0, false, true);
                    w61Var.setOnClickListener(new j1(s9fVar, (byte) 22));
                }
                u8 u8Var = this.w;
                w61 w61Var2 = this.x;
                scb scbVar = this.s;
                if (z) {
                    scbVar.d.setVisibility(8);
                    scbVar.e.setText(fj6.a0(null, null, 2131746225, h2f.H0(this.a.E, null, null)));
                    scbVar.f.i(fj6.M0(2131746233, null), false, true);
                    u8Var.setVisibility(0);
                    w61Var2.setVisibility(0);
                    w61Var2.i(fj6.M0(2131746227, null), false, true);
                    w61Var2.setOnClickListener(new ss0(this, b));
                } else {
                    scbVar.d.setVisibility(0);
                    scbVar.d.setText(fj6.M0(2131746229, null));
                    scbVar.e.setText(fj6.G(mk7.w1(i2).r4.K2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
                    scbVar.f.i(fj6.M0(2131746233, null), false, true);
                    u8Var.setVisibility(8);
                    w61Var2.setVisibility(8);
                }
                scbVar.f.setVisibility(this.n.b() >= mk7.w1(i2).r4.K2.f() ? 8 : 0);
            }
            i = 2131746227;
        }
        M0 = fj6.M0(i, null);
        if (z) {
        }
        w61 w61Var3 = (w61) ys0Var.e;
        ((TextView) ys0Var.b).setText(M02);
        vb vbVar2 = (vb) ys0Var.c;
        vbVar2.i(M03, false, true);
        vbVar2.setOnClickListener(new j1(qzVar, (byte) 21));
        xs0 xs0Var2 = (xs0) ys0Var.d;
        if (M0 != null) {
        }
        u8 u8Var2 = this.w;
        w61 w61Var22 = this.x;
        scb scbVar2 = this.s;
        if (z) {
        }
        scbVar2.f.setVisibility(this.n.b() >= mk7.w1(i2).r4.K2.f() ? 8 : 0);
    }

    public final void d(int i) {
        if (i > 0) {
            int M = nm.M(2.0f);
            int i2 = this.d.J;
            int M2 = nm.M(2.0f);
            s22 s22Var = this.f;
            s22Var.b(i, M, i2, M2);
            int i3 = s22Var.d;
            int i4 = s22Var.e;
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

    public void setList(jfb jfbVar) {
        if (this.a != jfbVar) {
            this.h.c();
            this.y = false;
            this.H = false;
            this.b = this.J.H;
        }
        this.a = jfbVar;
        vs0 vs0Var = this.n;
        vs0Var.e = jfbVar;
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
