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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class l9 extends FrameLayout implements h0c {
    public final l61 a;
    public final jo b;
    public final jo c;
    public final h05 d;
    public final Paint e;
    public final p03 f;
    public final gp2 h;
    public final gp2[] n;

    public l9(Context context, h05 h05Var) {
        super(context);
        Paint paint = new Paint(1);
        this.e = paint;
        this.f = new p03(new m0(this, (byte) 3));
        this.h = new gp2(R.drawable.filled_gift_sell_24, 0);
        this.n = new gp2[1];
        this.d = h05Var;
        setPadding(bm.M(14.0f), bm.M(9.0f), bm.M(14.0f), bm.M(9.0f));
        paint.setShadowLayer(bm.M(1.0f), 0.0f, 0.0f, TLObject.FLAG_29);
        paint.setColor(p0c.v0(null, p0c.X5, false));
        l61 l61Var = new l61(null, context, true);
        this.a = l61Var;
        io ioVar = l61Var.d;
        ioVar.E = false;
        ioVar.F = true;
        ioVar.G = true;
        ioVar.H = true;
        ioVar.I = false;
        fd9 fd9Var = new fd9(context);
        jo joVar = new jo(context, false, false, false);
        this.b = joVar;
        joVar.setTextSize(bm.M(14.0f));
        joVar.setTypeface(bm.o());
        r1c.U(joVar, p0c.A6, null);
        jo joVar2 = new jo(context, false, false, false);
        this.c = joVar2;
        joVar2.setTextSize(bm.M(12.0f));
        TLRPC.Document document = h05Var.d.sticker;
        if (document != null) {
            fd9Var.g(44, 44, document);
        }
        addView(joVar, n6f.d(-1, 18.0f, 51, 64.0f, 15.0f, 15.0f, 0.0f));
        addView(joVar2, n6f.d(-1, 17.0f, 51, 64.0f, 34.0f, 15.0f, 0.0f));
        addView(fd9Var, n6f.d(44, 44.0f, 51, 14.0f, 11.0f, 0.0f, 0.0f));
        addView(l61Var, n6f.d(-1, 44.0f, 80, 15.0f, 0.0f, 15.0f, 15.0f));
        b(false);
    }

    public final void a(long j, boolean z) {
        String i0 = bm.i0((int) j, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(this.h, 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) wi6.M0(2131750329, null));
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) i0);
        this.a.i(spannableStringBuilder, z, true);
    }

    public final void b(boolean z) {
        h05 h05Var = this.d;
        if (h05Var.f != null) {
            this.b.c(wi6.a0(null, null, 2131750328, wi6.E(r1.current_round, ','), wi6.E(h05Var.f.total_rounds, ',')), z, true);
        }
        String concat = "⭐️".concat(wi6.E(h05Var.e.bid_amount, ','));
        int d = h05Var.d();
        gp2[] gp2VarArr = this.n;
        jo joVar = this.c;
        if (d == 2 || d == 3) {
            joVar.c(fbb.c1(false, bm.W2(wi6.a0(null, null, 2131750330, concat)), 0.66f, gp2VarArr), z, true);
            r1c.U(joVar, p0c.k7, null);
        } else {
            joVar.c(fbb.c1(false, bm.W2(wi6.a0(null, null, 2131750331, concat, Integer.valueOf(h05Var.i))), 0.66f, gp2VarArr), z, true);
            r1c.U(joVar, p0c.A6, null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawRoundRect(bm.M(14.0f), bm.M(9.0f), getMeasuredWidth() - bm.M(14.0f), getMeasuredHeight() - bm.M(9.0f), bm.M(8.0f), bm.M(8.0f), this.e);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(146.0f), TLObject.FLAG_30));
    }

    @Override // h0c
    public final void updateColors() {
        try {
            this.e.setColor(p0c.v0(null, p0c.X5, false));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
