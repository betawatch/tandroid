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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class i9 extends FrameLayout implements ptb {
    public final b61 a;
    public final vn b;
    public final vn c;
    public final uy4 d;
    public final Paint e;
    public final zz2 f;
    public final no2 h;
    public final no2[] n;

    public i9(Context context, uy4 uy4Var) {
        super(context);
        Paint paint = new Paint(1);
        this.e = paint;
        this.f = new zz2(new m0(this, (byte) 3));
        this.h = new no2(R.drawable.filled_gift_sell_24, 0);
        this.n = new no2[1];
        this.d = uy4Var;
        setPadding(pl.M(14.0f), pl.M(9.0f), pl.M(14.0f), pl.M(9.0f));
        paint.setShadowLayer(pl.M(1.0f), 0.0f, 0.0f, TLObject.FLAG_29);
        paint.setColor(wtb.w0(null, wtb.d6, false));
        b61 b61Var = new b61(null, context, true);
        this.a = b61Var;
        un unVar = b61Var.d;
        unVar.E = false;
        unVar.F = true;
        unVar.G = true;
        unVar.H = true;
        unVar.I = false;
        o79 o79Var = new o79(context);
        vn vnVar = new vn(context, false, false, false);
        this.b = vnVar;
        vnVar.setTextSize(pl.M(14.0f));
        vnVar.setTypeface(pl.o());
        uub.U(vnVar, wtb.G6, null);
        vn vnVar2 = new vn(context, false, false, false);
        this.c = vnVar2;
        vnVar2.setTextSize(pl.M(12.0f));
        TLRPC.Document document = uy4Var.d.sticker;
        if (document != null) {
            o79Var.g(44, 44, document);
        }
        addView(vnVar, sye.d(-1, 18.0f, 51, 64.0f, 15.0f, 15.0f, 0.0f));
        addView(vnVar2, sye.d(-1, 17.0f, 51, 64.0f, 34.0f, 15.0f, 0.0f));
        addView(o79Var, sye.d(44, 44.0f, 51, 14.0f, 11.0f, 0.0f, 0.0f));
        addView(b61Var, sye.d(-1, 44.0f, 80, 15.0f, 0.0f, 15.0f, 15.0f));
        b(false);
    }

    public final void a(long j, boolean z) {
        String i0 = pl.i0((int) j, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(this.h, 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) qf6.M0(2131750368, null));
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) i0);
        this.a.i(spannableStringBuilder, z, true);
    }

    public final void b(boolean z) {
        uy4 uy4Var = this.d;
        if (uy4Var.f != null) {
            this.b.c(qf6.a0(null, null, 2131750367, qf6.E(r1.current_round, ','), qf6.E(uy4Var.f.total_rounds, ',')), z, true);
        }
        String concat = "⭐️".concat(qf6.E(uy4Var.e.bid_amount, ','));
        int d = uy4Var.d();
        no2[] no2VarArr = this.n;
        vn vnVar = this.c;
        if (d == 2 || d == 3) {
            vnVar.c(f5b.b1(false, pl.U2(qf6.a0(null, null, 2131750369, concat)), 0.66f, no2VarArr), z, true);
            uub.U(vnVar, wtb.q7, null);
        } else {
            vnVar.c(f5b.b1(false, pl.U2(qf6.a0(null, null, 2131750370, concat, Integer.valueOf(uy4Var.i))), 0.66f, no2VarArr), z, true);
            uub.U(vnVar, wtb.G6, null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawRoundRect(pl.M(14.0f), pl.M(9.0f), getMeasuredWidth() - pl.M(14.0f), getMeasuredHeight() - pl.M(9.0f), pl.M(8.0f), pl.M(8.0f), this.e);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(146.0f), TLObject.FLAG_30));
    }

    @Override // ptb
    public final void updateColors() {
        try {
            this.e.setColor(wtb.w0(null, wtb.d6, false));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
