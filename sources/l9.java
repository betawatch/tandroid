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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class l9 extends FrameLayout implements ypd {
    public final y71 a;
    public final ip b;
    public final ip c;
    public final c55 d;
    public final Paint e;
    public final q23 f;
    public final gr2 h;
    public final gr2[] n;

    public l9(Context context, c55 c55Var) {
        super(context);
        Paint paint = new Paint(1);
        this.e = paint;
        this.f = new q23(new l0(this, (byte) 3));
        this.h = new gr2(R.drawable.filled_gift_sell_24, 0);
        this.n = new gr2[1];
        this.d = c55Var;
        setPadding(an.M(14.0f), an.M(9.0f), an.M(14.0f), an.M(9.0f));
        paint.setShadowLayer(an.M(1.0f), 0.0f, 0.0f, TLObject.FLAG_29);
        paint.setColor(fqd.v0(null, fqd.X5, false));
        y71 y71Var = new y71(null, context, true);
        this.a = y71Var;
        hp hpVar = y71Var.d;
        hpVar.E = false;
        hpVar.F = true;
        hpVar.G = true;
        hpVar.H = true;
        hpVar.I = false;
        ti9 ti9Var = new ti9(context);
        ip ipVar = new ip(context, false, false, false);
        this.b = ipVar;
        ipVar.setTextSize(an.M(14.0f));
        ipVar.setTypeface(an.o());
        hrd.U(ipVar, fqd.A6, null);
        ip ipVar2 = new ip(context, false, false, false);
        this.c = ipVar2;
        ipVar2.setTextSize(an.M(12.0f));
        TLRPC.Document document = c55Var.d.sticker;
        if (document != null) {
            ti9Var.g(44, 44, document);
        }
        addView(ipVar, hyg.d(-1, 18.0f, 51, 64.0f, 15.0f, 15.0f, 0.0f));
        addView(ipVar2, hyg.d(-1, 17.0f, 51, 64.0f, 34.0f, 15.0f, 0.0f));
        addView(ti9Var, hyg.d(44, 44.0f, 51, 14.0f, 11.0f, 0.0f, 0.0f));
        addView(y71Var, hyg.d(-1, 44.0f, 80, 15.0f, 0.0f, 15.0f, 15.0f));
        b(false);
    }

    public final void a(long j, boolean z) {
        String i0 = an.i0((int) j, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(this.h, 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) oo6.M0(2131750295, null));
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) i0);
        this.a.i(spannableStringBuilder, z, true);
    }

    public final void b(boolean z) {
        c55 c55Var = this.d;
        if (c55Var.f != null) {
            this.b.c(oo6.a0(null, null, 2131750294, oo6.E(r1.current_round, ','), oo6.E(c55Var.f.total_rounds, ',')), z, true);
        }
        String concat = "⭐️".concat(oo6.E(c55Var.e.bid_amount, ','));
        int d = c55Var.d();
        gr2[] gr2VarArr = this.n;
        ip ipVar = this.c;
        if (d == 2 || d == 3) {
            ipVar.c(xhb.j1(false, an.X2(oo6.a0(null, null, 2131750296, concat)), 0.66f, gr2VarArr), z, true);
            hrd.U(ipVar, fqd.k7, null);
        } else {
            ipVar.c(xhb.j1(false, an.X2(oo6.a0(null, null, 2131750297, concat, Integer.valueOf(c55Var.i))), 0.66f, gr2VarArr), z, true);
            hrd.U(ipVar, fqd.A6, null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawRoundRect(an.M(14.0f), an.M(9.0f), getMeasuredWidth() - an.M(14.0f), getMeasuredHeight() - an.M(9.0f), an.M(8.0f), an.M(8.0f), this.e);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(146.0f), TLObject.FLAG_30));
    }

    @Override // ypd
    public final void updateColors() {
        try {
            this.e.setColor(fqd.v0(null, fqd.X5, false));
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
