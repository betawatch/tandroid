// default package

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class qw3 extends rw3 implements ap7 {
    public final fu b;
    public final ow3 c;
    public final bx3 d;
    public final pw3 e;
    public final nw3 f;
    public final ArrayList h;
    public final ArrayList n;
    public final /* synthetic */ ix3 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qw3(ix3 ix3Var, Context context) {
        super(context);
        this.r = ix3Var;
        this.f = new nw3();
        this.h = new ArrayList();
        this.n = new ArrayList();
        fu fuVar = new fu((byte) 15, context, (Object) this);
        this.b = fuVar;
        ow3 ow3Var = new ow3(this);
        this.c = ow3Var;
        fuVar.setAdapter(ow3Var);
        pw3 pw3Var = new pw3(this);
        this.e = pw3Var;
        fuVar.setLayoutManager(pw3Var);
        byte b = 3;
        fuVar.i(new kr(this, b));
        fuVar.setClipToPadding(true);
        fuVar.setVerticalScrollBarEnabled(false);
        byte b2 = 22;
        u uVar = new u(this, b2);
        fuVar.setOnTouchListener(new f8(this, uVar, b));
        fuVar.setOnItemClickListener(uVar);
        fuVar.setOnScrollListener(new cp2(this, (byte) 6));
        addView(fuVar, que.d(-1, -1.0f, ep7.D1, 0.0f, 58.0f, 0.0f, 40.0f));
        int i = ix3.C1;
        bx3 bx3Var = new bx3(context, ix3Var.J0);
        this.d = bx3Var;
        bx3Var.x = new t82(this, b2);
        bx3Var.a(2, false);
        addView(bx3Var, que.e(-1, -2, 48));
    }

    @Override // rw3
    public final void a(int i) {
        ow3 ow3Var = this.c;
        ow3Var.H(false);
        if (this.n.isEmpty() && TextUtils.isEmpty(this.r.l1)) {
            ow3Var.F();
        }
        ow3Var.G(null);
    }

    @Override // rw3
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

    @Override // rw3
    public final void c() {
        this.d.setTranslationY(gl.M(10.0f) + Math.max(0.0f, b()));
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.X0) {
            this.c.H(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = ix3.C1;
        ep7.f(this.r.a).b(this, ep7.X0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = ix3.C1;
        ep7.f(this.r.a).n(this, ep7.X0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = ix3.C1;
        int i4 = this.r.u0;
        setPadding(i4, 0, i4, gl.n);
        super.onMeasure(i, i2);
    }
}
