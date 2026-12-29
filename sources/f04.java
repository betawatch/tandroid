// default package

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class f04 extends g04 implements ax7 {
    public final ov b;
    public final d04 c;
    public final p04 d;
    public final e04 e;
    public final ll2 f;
    public final ArrayList h;
    public final ArrayList n;
    public final /* synthetic */ w04 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f04(w04 w04Var, Context context) {
        super(context);
        this.r = w04Var;
        this.f = new ll2((byte) 20);
        this.h = new ArrayList();
        this.n = new ArrayList();
        ov ovVar = new ov((byte) 15, context, (Object) this);
        this.b = ovVar;
        d04 d04Var = new d04(this);
        this.c = d04Var;
        ovVar.setAdapter(d04Var);
        e04 e04Var = new e04(this);
        this.e = e04Var;
        ovVar.setLayoutManager(e04Var);
        ovVar.i(new ws(this, (byte) 5));
        ovVar.setClipToPadding(true);
        ovVar.setVerticalScrollBarEnabled(false);
        t tVar = new t(this, (byte) 23);
        ovVar.setOnTouchListener(new f8(this, tVar, (byte) 3));
        ovVar.setOnItemClickListener(tVar);
        ovVar.setOnScrollListener(new fq2(this, (byte) 8));
        addView(ovVar, euh.d(-1, -1.0f, ex7.D1, 0.0f, 58.0f, 0.0f, 40.0f));
        int i = w04.B1;
        p04 p04Var = new p04(context, w04Var.K0);
        this.d = p04Var;
        p04Var.x = new ga2(this, (byte) 22);
        p04Var.a(2, false);
        addView(p04Var, euh.e(-1, -2, 48));
    }

    @Override // g04
    public final void a(int i) {
        d04 d04Var = this.c;
        d04Var.H(false);
        if (this.n.isEmpty() && TextUtils.isEmpty(this.r.k1)) {
            d04Var.F();
        }
        d04Var.G(null);
    }

    @Override // g04
    public final float b() {
        int i = 0;
        while (true) {
            ov ovVar = this.b;
            if (i >= ovVar.getChildCount()) {
                return 0.0f;
            }
            Object tag = ovVar.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return Math.max(0, r2.getBottom());
            }
            i++;
        }
    }

    @Override // g04
    public final void c() {
        this.d.setTranslationY(nm.M(10.0f) + Math.max(0.0f, b()));
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.Z0) {
            this.c.H(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = w04.B1;
        ex7.f(this.r.a).b(this, ex7.Z0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = w04.B1;
        ex7.f(this.r.a).n(this, ex7.Z0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = w04.B1;
        int i4 = this.r.v0;
        setPadding(i4, 0, i4, nm.n);
        super.onMeasure(i, i2);
    }
}
