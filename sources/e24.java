// default package

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class e24 extends f24 implements r18 {
    public final ev b;
    public final c24 c;
    public final o24 d;
    public final d24 e;
    public final a24 f;
    public final ArrayList h;
    public final ArrayList n;
    public final /* synthetic */ v24 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e24(v24 v24Var, Context context) {
        super(context);
        this.r = v24Var;
        this.f = new a24();
        this.h = new ArrayList();
        this.n = new ArrayList();
        ev evVar = new ev((byte) 15, context, (Object) this);
        this.b = evVar;
        c24 c24Var = new c24(this);
        this.c = c24Var;
        evVar.setAdapter(c24Var);
        d24 d24Var = new d24(this);
        this.e = d24Var;
        evVar.setLayoutManager(d24Var);
        evVar.i(new ls(this, (byte) 4));
        evVar.setClipToPadding(true);
        evVar.setVerticalScrollBarEnabled(false);
        byte b = 22;
        t tVar = new t(this, b);
        evVar.setOnTouchListener(new h8(this, tVar, (byte) 3));
        evVar.setOnItemClickListener(tVar);
        evVar.setOnScrollListener(new gs2(this, (byte) 7));
        addView(evVar, zdf.d(-1, -1.0f, v18.D1, 0.0f, 58.0f, 0.0f, 40.0f));
        int i = v24.B1;
        o24 o24Var = new o24(context, v24Var.K0);
        this.d = o24Var;
        o24Var.x = new ob2(this, b);
        o24Var.a(2, false);
        addView(o24Var, zdf.e(-1, -2, 48));
    }

    @Override // f24
    public final void a(int i) {
        c24 c24Var = this.c;
        c24Var.H(false);
        if (this.n.isEmpty() && TextUtils.isEmpty(this.r.k1)) {
            c24Var.F();
        }
        c24Var.G(null);
    }

    @Override // f24
    public final float b() {
        int i = 0;
        while (true) {
            ev evVar = this.b;
            if (i >= evVar.getChildCount()) {
                return 0.0f;
            }
            Object tag = evVar.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return Math.max(0, r2.getBottom());
            }
            i++;
        }
    }

    @Override // f24
    public final void c() {
        this.d.setTranslationY(cm.M(10.0f) + Math.max(0.0f, b()));
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.Z0) {
            this.c.H(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = v24.B1;
        v18.f(this.r.a).b(this, v18.Z0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = v24.B1;
        v18.f(this.r.a).n(this, v18.Z0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = v24.B1;
        int i4 = this.r.v0;
        setPadding(i4, 0, i4, cm.n);
        super.onMeasure(i, i2);
    }
}
