// default package

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bx3 extends cx3 implements fq7 {
    public final pv b;
    public final zw3 c;
    public final lx3 d;
    public final ax3 e;
    public final cj2 f;
    public final ArrayList h;
    public final ArrayList n;
    public final /* synthetic */ sx3 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bx3(sx3 sx3Var, Context context) {
        super(context);
        this.r = sx3Var;
        this.f = new cj2((byte) 20);
        this.h = new ArrayList();
        this.n = new ArrayList();
        pv pvVar = new pv((byte) 15, context, (Object) this);
        this.b = pvVar;
        zw3 zw3Var = new zw3(this);
        this.c = zw3Var;
        pvVar.setAdapter(zw3Var);
        ax3 ax3Var = new ax3(this);
        this.e = ax3Var;
        pvVar.setLayoutManager(ax3Var);
        pvVar.i(new ys(this, (byte) 6));
        pvVar.setClipToPadding(true);
        pvVar.setVerticalScrollBarEnabled(false);
        t tVar = new t(this, (byte) 23);
        pvVar.setOnTouchListener(new h8(this, tVar, (byte) 3));
        pvVar.setOnItemClickListener(tVar);
        pvVar.setOnScrollListener(new un2(this, (byte) 8));
        addView(pvVar, f2i.d(-1, -1.0f, jq7.D1, 0.0f, 58.0f, 0.0f, 40.0f));
        int i = sx3.B1;
        lx3 lx3Var = new lx3(context, sx3Var.K0);
        this.d = lx3Var;
        lx3Var.x = new i82(this, (byte) 22);
        lx3Var.a(2, false);
        addView(lx3Var, f2i.e(-1, -2, 48));
    }

    @Override // cx3
    public final void a(int i) {
        zw3 zw3Var = this.c;
        zw3Var.H(false);
        if (this.n.isEmpty() && TextUtils.isEmpty(this.r.k1)) {
            zw3Var.F();
        }
        zw3Var.G(null);
    }

    @Override // cx3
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

    @Override // cx3
    public final void c() {
        this.d.setTranslationY(pm.M(10.0f) + Math.max(0.0f, b()));
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.Z0) {
            this.c.H(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = sx3.B1;
        jq7.f(this.r.a).b(this, jq7.Z0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = sx3.B1;
        jq7.f(this.r.a).n(this, jq7.Z0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = sx3.B1;
        int i4 = this.r.v0;
        setPadding(i4, 0, i4, pm.n);
        super.onMeasure(i, i2);
    }
}
