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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class l9 extends FrameLayout implements xue {
    public final e61 a;
    public final xo b;
    public final xo c;
    public final tw4 d;
    public final Paint e;
    public final jx2 f;
    public final jm2 h;
    public final jm2[] n;

    public l9(Context context, tw4 tw4Var) {
        super(context);
        Paint paint = new Paint(1);
        this.e = paint;
        this.f = new jx2(new l0(this, (byte) 3));
        this.h = new jm2(R.drawable.filled_gift_sell_24, 0);
        this.n = new jm2[1];
        this.d = tw4Var;
        setPadding(pm.M(14.0f), pm.M(9.0f), pm.M(14.0f), pm.M(9.0f));
        paint.setShadowLayer(pm.M(1.0f), 0.0f, 0.0f, TLObject.FLAG_29);
        paint.setColor(eve.v0(null, eve.X5, false));
        e61 e61Var = new e61(null, context, true);
        this.a = e61Var;
        wo woVar = e61Var.d;
        woVar.E = false;
        woVar.F = true;
        woVar.G = true;
        woVar.H = true;
        woVar.I = false;
        p39 p39Var = new p39(context);
        xo xoVar = new xo(context, false, false, false);
        this.b = xoVar;
        xoVar.setTextSize(pm.M(14.0f));
        xoVar.setTypeface(pm.o());
        fwe.U(xoVar, eve.A6, null);
        xo xoVar2 = new xo(context, false, false, false);
        this.c = xoVar2;
        xoVar2.setTextSize(pm.M(12.0f));
        dsb dsbVar = tw4Var.d.sticker;
        if (dsbVar != null) {
            p39Var.g(44, 44, dsbVar);
        }
        addView(xoVar, f2i.d(-1, 18.0f, 51, 64.0f, 15.0f, 15.0f, 0.0f));
        addView(xoVar2, f2i.d(-1, 17.0f, 51, 64.0f, 34.0f, 15.0f, 0.0f));
        addView(p39Var, f2i.d(44, 44.0f, 51, 14.0f, 11.0f, 0.0f, 0.0f));
        addView(e61Var, f2i.d(-1, 44.0f, 80, 15.0f, 0.0f, 15.0f, 15.0f));
        b(false);
    }

    public final void a(long j, boolean z) {
        String i0 = pm.i0((int) j, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(this.h, 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) md6.M0(2131750295, null));
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) i0);
        this.a.i(spannableStringBuilder, z, true);
    }

    public final void b(boolean z) {
        tw4 tw4Var = this.d;
        if (tw4Var.f != null) {
            this.b.c(md6.a0(null, null, 2131750294, md6.E(r1.current_round, ','), md6.E(tw4Var.f.total_rounds, ',')), z, true);
        }
        String concat = "⭐️".concat(md6.E(tw4Var.e.bid_amount, ','));
        int d = tw4Var.d();
        jm2[] jm2VarArr = this.n;
        xo xoVar = this.c;
        if (d == 2 || d == 3) {
            xoVar.c(oxa.j1(false, pm.X2(md6.a0(null, null, 2131750296, concat)), 0.66f, jm2VarArr), z, true);
            fwe.U(xoVar, eve.k7, null);
        } else {
            xoVar.c(oxa.j1(false, pm.X2(md6.a0(null, null, 2131750297, concat, Integer.valueOf(tw4Var.i))), 0.66f, jm2VarArr), z, true);
            fwe.U(xoVar, eve.A6, null);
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

    @Override // xue
    public final void updateColors() {
        try {
            this.e.setColor(eve.v0(null, eve.X5, false));
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
