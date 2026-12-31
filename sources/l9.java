// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class l9 extends FrameLayout implements tue {
    public final k61 a;
    public final xo b;
    public final xo c;
    public final ny4 d;
    public final Paint e;
    public final jy2 f;
    public final fn2 h;
    public final fn2[] n;

    public l9(Context context, ny4 ny4Var) {
        super(context);
        Paint paint = new Paint(1);
        this.e = paint;
        this.f = new jy2(new l0(this, (byte) 3));
        this.h = new fn2(R.drawable.filled_gift_sell_24, 0);
        this.n = new fn2[1];
        this.d = ny4Var;
        setPadding(pm.M(14.0f), pm.M(9.0f), pm.M(14.0f), pm.M(9.0f));
        paint.setShadowLayer(pm.M(1.0f), 0.0f, 0.0f, TLObject.FLAG_29);
        paint.setColor(ave.v0(null, ave.X5, false));
        k61 k61Var = new k61(null, context, true);
        this.a = k61Var;
        wo woVar = k61Var.d;
        woVar.E = false;
        woVar.F = true;
        woVar.G = true;
        woVar.H = true;
        woVar.I = false;
        d79 d79Var = new d79(context);
        xo xoVar = new xo(context, false, false, false);
        this.b = xoVar;
        xoVar.setTextSize(pm.M(14.0f));
        xoVar.setTypeface(pm.o());
        bwe.U(xoVar, ave.A6, null);
        xo xoVar2 = new xo(context, false, false, false);
        this.c = xoVar2;
        xoVar2.setTextSize(pm.M(12.0f));
        TLRPC.Document document = ny4Var.d.sticker;
        if (document != null) {
            d79Var.g(44, 44, document);
        }
        addView(xoVar, g2i.d(-1, 18.0f, 51, 64.0f, 15.0f, 15.0f, 0.0f));
        addView(xoVar2, g2i.d(-1, 17.0f, 51, 64.0f, 34.0f, 15.0f, 0.0f));
        addView(d79Var, g2i.d(44, 44.0f, 51, 14.0f, 11.0f, 0.0f, 0.0f));
        addView(k61Var, g2i.d(-1, 44.0f, 80, 15.0f, 0.0f, 15.0f, 15.0f));
        b(false);
    }

    public final void a(long j, boolean z) {
        String i0 = pm.i0((int) j, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(this.h, 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) rf6.M0(2131750295, null));
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) i0);
        this.a.i(spannableStringBuilder, z, true);
    }

    public final void b(boolean z) {
        ny4 ny4Var = this.d;
        if (ny4Var.f != null) {
            this.b.c(rf6.a0(null, null, 2131750294, rf6.E(r1.current_round, ','), rf6.E(ny4Var.f.total_rounds, ',')), z, true);
        }
        String concat = "⭐️".concat(rf6.E(ny4Var.e.bid_amount, ','));
        int d = ny4Var.d();
        fn2[] fn2VarArr = this.n;
        xo xoVar = this.c;
        if (d == 2 || d == 3) {
            xoVar.c(n2b.j1(false, pm.X2(rf6.a0(null, null, 2131750296, concat)), 0.66f, fn2VarArr), z, true);
            bwe.U(xoVar, ave.k7, null);
        } else {
            xoVar.c(n2b.j1(false, pm.X2(rf6.a0(null, null, 2131750297, concat, Integer.valueOf(ny4Var.i))), 0.66f, fn2VarArr), z, true);
            bwe.U(xoVar, ave.A6, null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawRoundRect(pm.M(14.0f), pm.M(9.0f), getMeasuredWidth() - pm.M(14.0f), getMeasuredHeight() - pm.M(9.0f), pm.M(8.0f), pm.M(8.0f), this.e);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(146.0f), TLObject.FLAG_30));
    }

    @Override // tue
    public final void updateColors() {
        try {
            this.e.setColor(ave.v0(null, ave.X5, false));
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
