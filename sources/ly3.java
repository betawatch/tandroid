// default package

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ly3 extends my3 implements as7 {
    public final ru b;
    public final jy3 c;
    public final vy3 d;
    public final ky3 e;
    public final iy3 f;
    public final ArrayList h;
    public final ArrayList n;
    public final /* synthetic */ cz3 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ly3(cz3 cz3Var, Context context) {
        super(context);
        this.r = cz3Var;
        this.f = new iy3();
        this.h = new ArrayList();
        this.n = new ArrayList();
        ru ruVar = new ru((byte) 15, context, (Object) this);
        this.b = ruVar;
        jy3 jy3Var = new jy3(this);
        this.c = jy3Var;
        ruVar.setAdapter(jy3Var);
        ky3 ky3Var = new ky3(this);
        this.e = ky3Var;
        ruVar.setLayoutManager(ky3Var);
        byte b = 3;
        ruVar.i(new wr(this, b));
        ruVar.setClipToPadding(true);
        ruVar.setVerticalScrollBarEnabled(false);
        byte b2 = 22;
        u uVar = new u(this, b2);
        ruVar.setOnTouchListener(new f8(this, uVar, b));
        ruVar.setOnItemClickListener(uVar);
        ruVar.setOnScrollListener(new gq2(this, (byte) 7));
        addView(ruVar, tye.d(-1, -1.0f, es7.D1, 0.0f, 58.0f, 0.0f, 40.0f));
        int i = cz3.y1;
        vy3 vy3Var = new vy3(context, cz3Var.H0);
        this.d = vy3Var;
        vy3Var.x = new ba2(this, b2);
        vy3Var.a(2, false);
        addView(vy3Var, tye.e(-1, -2, 48));
    }

    @Override // my3
    public final void a(int i) {
        jy3 jy3Var = this.c;
        jy3Var.H(false);
        if (this.n.isEmpty() && TextUtils.isEmpty(this.r.h1)) {
            jy3Var.F();
        }
        jy3Var.G(null);
    }

    @Override // my3
    public final float b() {
        int i = 0;
        while (true) {
            ru ruVar = this.b;
            if (i >= ruVar.getChildCount()) {
                return 0.0f;
            }
            Object tag = ruVar.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return Math.max(0, r2.getBottom());
            }
            i++;
        }
    }

    @Override // my3
    public final void c() {
        this.d.setTranslationY(ol.M(10.0f) + Math.max(0.0f, b()));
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
        int i = cz3.y1;
        es7.f(this.r.a).b(this, es7.X0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = cz3.y1;
        es7.f(this.r.a).n(this, es7.X0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = cz3.y1;
        int i4 = this.r.s0;
        setPadding(i4, 0, i4, ol.n);
        super.onMeasure(i, i2);
    }
}
