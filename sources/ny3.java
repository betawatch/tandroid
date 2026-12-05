// default package

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ny3 extends oy3 implements nt7 {
    public final su b;
    public final ly3 c;
    public final xy3 d;
    public final my3 e;
    public final ky3 f;
    public final ArrayList h;
    public final ArrayList n;
    public final /* synthetic */ ez3 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ny3(ez3 ez3Var, Context context) {
        super(context);
        this.r = ez3Var;
        this.f = new ky3();
        this.h = new ArrayList();
        this.n = new ArrayList();
        su suVar = new su((byte) 15, context, (Object) this);
        this.b = suVar;
        ly3 ly3Var = new ly3(this);
        this.c = ly3Var;
        suVar.setAdapter(ly3Var);
        my3 my3Var = new my3(this);
        this.e = my3Var;
        suVar.setLayoutManager(my3Var);
        byte b = 3;
        suVar.i(new xr(this, b));
        suVar.setClipToPadding(true);
        suVar.setVerticalScrollBarEnabled(false);
        byte b2 = 22;
        u uVar = new u(this, b2);
        suVar.setOnTouchListener(new g8(this, uVar, b));
        suVar.setOnItemClickListener(uVar);
        suVar.setOnScrollListener(new hq2(this, (byte) 7));
        addView(suVar, j0f.d(-1, -1.0f, rt7.D1, 0.0f, 58.0f, 0.0f, 40.0f));
        int i = ez3.y1;
        xy3 xy3Var = new xy3(context, ez3Var.H0);
        this.d = xy3Var;
        xy3Var.x = new ba2(this, b2);
        xy3Var.a(2, false);
        addView(xy3Var, j0f.e(-1, -2, 48));
    }

    @Override // oy3
    public final void a(int i) {
        ly3 ly3Var = this.c;
        ly3Var.H(false);
        if (this.n.isEmpty() && TextUtils.isEmpty(this.r.h1)) {
            ly3Var.F();
        }
        ly3Var.G(null);
    }

    @Override // oy3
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

    @Override // oy3
    public final void c() {
        this.d.setTranslationY(pl.M(10.0f) + Math.max(0.0f, b()));
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.Z0) {
            this.c.H(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = ez3.y1;
        rt7.f(this.r.a).b(this, rt7.Z0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = ez3.y1;
        rt7.f(this.r.a).n(this, rt7.Z0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = ez3.y1;
        int i4 = this.r.s0;
        setPadding(i4, 0, i4, pl.n);
        super.onMeasure(i, i2);
    }
}
