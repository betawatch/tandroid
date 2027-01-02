// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ns0 extends FrameLayout {
    public static final /* synthetic */ int K = 0;
    public boolean H;
    public final ls0 I;
    public final /* synthetic */ bfa J;
    public a3b a;
    public int b;
    public final hs0 c;
    public final mgf d;
    public final wb3 e;
    public final b12 f;
    public final f95 h;
    public final is0 n;
    public final js0 r;
    public final r0b s;
    public final w8 w;
    public final e61 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ns0(bfa bfaVar, Context context) {
        super(context);
        this.J = bfaVar;
        this.b = Utilities.j(yda.q1, 6, 2);
        this.f = new b12();
        this.y = false;
        this.H = false;
        mgf mgfVar = new mgf();
        this.d = mgfVar;
        byte b = 1;
        mgfVar.O = new rv(this, b);
        mgfVar.x1(this.b);
        wb3 wb3Var = new wb3();
        this.e = wb3Var;
        wb3Var.n(280L);
        wb3Var.o(q33.h);
        wb3Var.m = false;
        hs0 hs0Var = new hs0(this, context);
        this.c = hs0Var;
        hs0Var.setScrollingTouchSlop(1);
        hs0Var.setPinnedSectionOffsetY(-pm.M(2.0f));
        hs0Var.setPadding(0, pm.M(2.0f), 0, 0);
        hs0Var.setItemAnimator(null);
        hs0Var.setClipToPadding(false);
        hs0Var.setSectionsType(2);
        hs0Var.setLayoutManager(mgfVar);
        addView(hs0Var, f2i.c(-1.0f, -1));
        hs0Var.i(new ys(this, (byte) 2));
        hs0Var.setOnItemClickListener(new t(this, (byte) 8));
        hs0Var.setOnItemLongClickListener(new tf0(this, (byte) 13));
        is0 is0Var = new is0(this, context);
        this.n = is0Var;
        hs0Var.setAdapter(is0Var);
        js0 js0Var = new js0(this, context);
        this.r = js0Var;
        js0Var.x = false;
        r0b r0bVar = new r0b(context, js0Var, 1, null);
        this.s = r0bVar;
        r0bVar.setVisibility(8);
        r0bVar.setAnimateLayoutChange(true);
        addView(r0bVar, f2i.c(-1.0f, -1));
        r0bVar.setOnTouchListener(new s8((byte) 17));
        r0bVar.e(true, false);
        r0bVar.b.setVisibility(8);
        r0bVar.d.setText(md6.M0(2131746229, null));
        r0bVar.e.setText(md6.G(rd7.w1(bfaVar.b).r4.K2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
        String M0 = md6.M0(2131746233, null);
        e61 e61Var = r0bVar.f;
        e61Var.i(M0, false, true);
        e61Var.setVisibility(0);
        e61Var.setOnClickListener(new gs0(this, (byte) 0));
        w8 w8Var = new w8(this, context);
        this.w = w8Var;
        int i = eve.s6;
        ave aveVar = bfaVar.c;
        fwe.X(w8Var, i, aveVar);
        w8Var.setText(md6.M0(2131746234, null));
        w8Var.setTextSize(1, 14.0f);
        w8Var.setTextAlignment(4);
        w8Var.setGravity(17);
        w8Var.setTypeface(pm.o());
        LinearLayout.LayoutParams t = f2i.t(jq7.u2, -2, 17, 0, 17, 0, 12);
        rve rveVar = r0bVar.a;
        rveVar.addView(w8Var, t);
        e61 e61Var2 = new e61(aveVar, context, false);
        this.x = e61Var2;
        e61Var2.setMinWidth(pm.M(200.0f));
        rveVar.addView(e61Var2, f2i.r(-2, 44, 17));
        r0bVar.addView(js0Var, 0, f2i.c(-1.0f, -1));
        hs0Var.setEmptyView(r0bVar);
        hs0Var.a2 = true;
        hs0Var.b2 = false;
        new zv5(new n30(this, b)).h(hs0Var);
        yg2 yg2Var = new yg2(this);
        f95 f95Var = new f95(hs0Var, yg2Var, rs0.K);
        this.h = f95Var;
        j95 j95Var = new j95(hs0Var, f95Var, yg2Var);
        hs0Var.s3 = f95Var;
        hs0Var.t3 = j95Var;
        hs0Var.k(f95Var.d);
        ls0 ls0Var = new ls0(context, aveVar);
        this.I = ls0Var;
        addView(ls0Var, f2i.e(-1, -2, 48));
    }

    public final void a(bha bhaVar) {
        f95 f95Var = this.h;
        if (f95Var != null && f95Var.g()) {
            bhaVar.d0 = false;
            bhaVar.c0 = false;
            bhaVar.e0 = false;
            return;
        }
        this.c.getClass();
        int U = RecyclerView.U(bhaVar);
        int i = this.d.J;
        bhaVar.e0 = U >= 0 && U < i;
        int i2 = U % i;
        bhaVar.c0 = i2 == 0;
        bhaVar.d0 = i2 == i - 1;
    }

    public final void b() {
        hs0 hs0Var = this.c;
        int childCount = hs0Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = hs0Var.getChildAt(i);
            if (childAt instanceof bha) {
                a((bha) childAt);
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
        a3b a3bVar = this.a;
        int size = a3bVar == null ? 0 : a3bVar.i.size();
        a3b a3bVar2 = this.a;
        byte b = 1;
        boolean z = a3bVar2 == null || TextUtils.isEmpty(a3bVar2.E);
        int i3 = size > 0 ? 0 : 8;
        ls0 ls0Var = this.I;
        ls0Var.setVisibility(i3);
        String M02 = z ? md6.M0(2131746226, null) : md6.a0(null, null, 2131746225, qaf.H0(this.a.E, null, null));
        String M03 = md6.M0(2131746248, null);
        lz lzVar = new lz(this, (byte) 27);
        if (z) {
            i = 2131746228;
        } else {
            if (size > 0) {
                M0 = null;
                xhf xhfVar = (!z || size <= 0) ? new xhf(this, z, (byte) 4) : null;
                e61 e61Var = (e61) ls0Var.e;
                ((TextView) ls0Var.b).setText(M02);
                xb xbVar = (xb) ls0Var.c;
                xbVar.i(M03, false, true);
                xbVar.setOnClickListener(new j1(lzVar, (byte) 21));
                ks0 ks0Var = (ks0) ls0Var.d;
                if (M0 != null) {
                    ks0Var.setVisibility(8);
                    e61Var.setVisibility(8);
                } else {
                    ks0Var.setVisibility(0);
                    e61Var.setVisibility(0);
                    e61Var.i(M0, false, true);
                    e61Var.setOnClickListener(new j1(xhfVar, (byte) 22));
                }
                w8 w8Var = this.w;
                e61 e61Var2 = this.x;
                r0b r0bVar = this.s;
                if (z) {
                    r0bVar.d.setVisibility(8);
                    r0bVar.e.setText(md6.a0(null, null, 2131746225, qaf.H0(this.a.E, null, null)));
                    r0bVar.f.i(md6.M0(2131746233, null), false, true);
                    w8Var.setVisibility(0);
                    e61Var2.setVisibility(0);
                    e61Var2.i(md6.M0(2131746227, null), false, true);
                    e61Var2.setOnClickListener(new gs0(this, b));
                } else {
                    r0bVar.d.setVisibility(0);
                    r0bVar.d.setText(md6.M0(2131746229, null));
                    r0bVar.e.setText(md6.G(rd7.w1(i2).r4.K2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
                    r0bVar.f.i(md6.M0(2131746233, null), false, true);
                    w8Var.setVisibility(8);
                    e61Var2.setVisibility(8);
                }
                r0bVar.f.setVisibility(this.n.b() >= rd7.w1(i2).r4.K2.f() ? 8 : 0);
            }
            i = 2131746227;
        }
        M0 = md6.M0(i, null);
        if (z) {
        }
        e61 e61Var3 = (e61) ls0Var.e;
        ((TextView) ls0Var.b).setText(M02);
        xb xbVar2 = (xb) ls0Var.c;
        xbVar2.i(M03, false, true);
        xbVar2.setOnClickListener(new j1(lzVar, (byte) 21));
        ks0 ks0Var2 = (ks0) ls0Var.d;
        if (M0 != null) {
        }
        w8 w8Var2 = this.w;
        e61 e61Var22 = this.x;
        r0b r0bVar2 = this.s;
        if (z) {
        }
        r0bVar2.f.setVisibility(this.n.b() >= rd7.w1(i2).r4.K2.f() ? 8 : 0);
    }

    public final void d(int i) {
        if (i > 0) {
            int M = pm.M(2.0f);
            int i2 = this.d.J;
            int M2 = pm.M(2.0f);
            b12 b12Var = this.f;
            b12Var.e(i, M, i2, M2);
            int i3 = b12Var.d;
            int i4 = b12Var.e;
            hs0 hs0Var = this.c;
            if (hs0Var.getPaddingLeft() == i3 && hs0Var.getPaddingRight() == i4) {
                return;
            }
            hs0Var.setPadding(i3, hs0Var.getPaddingTop(), i4, hs0Var.getPaddingBottom());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        hs0 hs0Var = this.c;
        hs0Var.setPadding(hs0Var.getPaddingLeft(), hs0Var.i3, hs0Var.getPaddingRight(), this.I.getMeasuredHeight() + pm.M(42.0f));
    }

    public void setList(a3b a3bVar) {
        if (this.a != a3bVar) {
            this.h.c();
            this.y = false;
            this.H = false;
            this.b = this.J.H;
        }
        this.a = a3bVar;
        is0 is0Var = this.n;
        is0Var.e = a3bVar;
        is0Var.M();
        is0Var.f();
        c();
    }

    public void setVisibleHeight(int i) {
        float f = (-(getMeasuredHeight() - Math.max(i, pm.M(280.0f)))) / 2.0f;
        this.s.setTranslationY(f);
        this.r.setTranslationY(-f);
    }
}
