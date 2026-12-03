// default package

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class my3 extends ny3 implements as7 {
    public final su b;
    public final ky3 c;
    public final wy3 d;
    public final ly3 e;
    public final jy3 f;
    public final ArrayList h;
    public final ArrayList n;
    public final /* synthetic */ dz3 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public my3(dz3 dz3Var, Context context) {
        super(context);
        this.r = dz3Var;
        this.f = new jy3();
        this.h = new ArrayList();
        this.n = new ArrayList();
        su suVar = new su((byte) 15, context, (Object) this);
        this.b = suVar;
        ky3 ky3Var = new ky3(this);
        this.c = ky3Var;
        suVar.setAdapter(ky3Var);
        ly3 ly3Var = new ly3(this);
        this.e = ly3Var;
        suVar.setLayoutManager(ly3Var);
        byte b = 3;
        suVar.i(new xr(this, b));
        suVar.setClipToPadding(true);
        suVar.setVerticalScrollBarEnabled(false);
        byte b2 = 22;
        u uVar = new u(this, b2);
        suVar.setOnTouchListener(new f8(this, uVar, b));
        suVar.setOnItemClickListener(uVar);
        suVar.setOnScrollListener(new hq2(this, (byte) 7));
        addView(suVar, sye.d(-1, -1.0f, es7.D1, 0.0f, 58.0f, 0.0f, 40.0f));
        int i = dz3.y1;
        wy3 wy3Var = new wy3(context, dz3Var.H0);
        this.d = wy3Var;
        wy3Var.x = new ca2(this, b2);
        wy3Var.a(2, false);
        addView(wy3Var, sye.e(-1, -2, 48));
    }

    @Override // ny3
    public final void a(int i) {
        ky3 ky3Var = this.c;
        ky3Var.H(false);
        if (this.n.isEmpty() && TextUtils.isEmpty(this.r.h1)) {
            ky3Var.F();
        }
        ky3Var.G(null);
    }

    @Override // ny3
    public final float b() {
        int i = 0;
        while (true) {
            su suVar = this.b;
            if (i >= suVar.getChildCount()) {
                return 0.0f;
            }
            Object tag = suVar.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return Math.max(0, r2.getBottom());
            }
            i++;
        }
    }

    @Override // ny3
    public final void c() {
        this.d.setTranslationY(pl.M(10.0f) + Math.max(0.0f, b()));
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.X0) {
            this.c.H(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = dz3.y1;
        es7.f(this.r.a).b(this, es7.X0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = dz3.y1;
        es7.f(this.r.a).n(this, es7.X0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = dz3.y1;
        int i4 = this.r.s0;
        setPadding(i4, 0, i4, pl.n);
        super.onMeasure(i, i2);
    }
}
