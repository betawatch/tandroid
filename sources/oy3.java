// default package

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class oy3 extends py3 implements ss7 {
    public final pv b;
    public final my3 c;
    public final yy3 d;
    public final ny3 e;
    public final yj2 f;
    public final ArrayList h;
    public final ArrayList n;
    public final /* synthetic */ fz3 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oy3(fz3 fz3Var, Context context) {
        super(context);
        this.r = fz3Var;
        this.f = new yj2((byte) 20);
        this.h = new ArrayList();
        this.n = new ArrayList();
        pv pvVar = new pv((byte) 15, context, (Object) this);
        this.b = pvVar;
        my3 my3Var = new my3(this);
        this.c = my3Var;
        pvVar.setAdapter(my3Var);
        ny3 ny3Var = new ny3(this);
        this.e = ny3Var;
        pvVar.setLayoutManager(ny3Var);
        pvVar.i(new ys(this, (byte) 6));
        pvVar.setClipToPadding(true);
        pvVar.setVerticalScrollBarEnabled(false);
        t tVar = new t(this, (byte) 23);
        pvVar.setOnTouchListener(new h8(this, tVar, (byte) 3));
        pvVar.setOnItemClickListener(tVar);
        pvVar.setOnScrollListener(new qo2(this, (byte) 8));
        addView(pvVar, g2i.d(-1, -1.0f, ws7.D1, 0.0f, 58.0f, 0.0f, 40.0f));
        int i = fz3.B1;
        yy3 yy3Var = new yy3(context, fz3Var.K0);
        this.d = yy3Var;
        yy3Var.x = new z82(this, (byte) 22);
        yy3Var.a(2, false);
        addView(yy3Var, g2i.e(-1, -2, 48));
    }

    @Override // py3
    public final void a(int i) {
        my3 my3Var = this.c;
        my3Var.H(false);
        if (this.n.isEmpty() && TextUtils.isEmpty(this.r.k1)) {
            my3Var.F();
        }
        my3Var.G(null);
    }

    @Override // py3
    public final float b() {
        int i = 0;
        while (true) {
            pv pvVar = this.b;
            if (i >= pvVar.getChildCount()) {
                return 0.0f;
            }
            Object tag = pvVar.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return Math.max(0, r2.getBottom());
            }
            i++;
        }
    }

    @Override // py3
    public final void c() {
        this.d.setTranslationY(pm.M(10.0f) + Math.max(0.0f, b()));
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.Z0) {
            this.c.H(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = fz3.B1;
        ws7.f(this.r.a).b(this, ws7.Z0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = fz3.B1;
        ws7.f(this.r.a).n(this, ws7.Z0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = fz3.B1;
        int i4 = this.r.v0;
        setPadding(i4, 0, i4, pm.n);
        super.onMeasure(i, i2);
    }
}
