// default package

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class tw3 extends uw3 implements hq7 {
    public final fu b;
    public final rw3 c;
    public final ex3 d;
    public final sw3 e;
    public final qw3 f;
    public final ArrayList h;
    public final ArrayList n;
    public final /* synthetic */ lx3 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tw3(lx3 lx3Var, Context context) {
        super(context);
        this.r = lx3Var;
        this.f = new qw3();
        this.h = new ArrayList();
        this.n = new ArrayList();
        fu fuVar = new fu((byte) 15, context, (Object) this);
        this.b = fuVar;
        rw3 rw3Var = new rw3(this);
        this.c = rw3Var;
        fuVar.setAdapter(rw3Var);
        sw3 sw3Var = new sw3(this);
        this.e = sw3Var;
        fuVar.setLayoutManager(sw3Var);
        byte b = 3;
        fuVar.i(new kr(this, b));
        fuVar.setClipToPadding(true);
        fuVar.setVerticalScrollBarEnabled(false);
        byte b2 = 22;
        u uVar = new u(this, b2);
        fuVar.setOnTouchListener(new f8(this, uVar, b));
        fuVar.setOnItemClickListener(uVar);
        fuVar.setOnScrollListener(new dp2(this, (byte) 6));
        addView(fuVar, rwe.d(-1, -1.0f, lq7.D1, 0.0f, 58.0f, 0.0f, 40.0f));
        int i = lx3.C1;
        ex3 ex3Var = new ex3(context, lx3Var.J0);
        this.d = ex3Var;
        ex3Var.x = new u82(this, b2);
        ex3Var.a(2, false);
        addView(ex3Var, rwe.e(-1, -2, 48));
    }

    @Override // uw3
    public final void a(int i) {
        rw3 rw3Var = this.c;
        rw3Var.H(false);
        if (this.n.isEmpty() && TextUtils.isEmpty(this.r.l1)) {
            rw3Var.F();
        }
        rw3Var.G(null);
    }

    @Override // uw3
    public final float b() {
        int i = 0;
        while (true) {
            fu fuVar = this.b;
            if (i >= fuVar.getChildCount()) {
                return 0.0f;
            }
            Object tag = fuVar.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return Math.max(0, r2.getBottom());
            }
            i++;
        }
    }

    @Override // uw3
    public final void c() {
        this.d.setTranslationY(hl.M(10.0f) + Math.max(0.0f, b()));
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.X0) {
            this.c.H(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = lx3.C1;
        lq7.f(this.r.a).b(this, lq7.X0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = lx3.C1;
        lq7.f(this.r.a).n(this, lq7.X0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = lx3.C1;
        int i4 = this.r.u0;
        setPadding(i4, 0, i4, hl.n);
        super.onMeasure(i, i2);
    }
}
