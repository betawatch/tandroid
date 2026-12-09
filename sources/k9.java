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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class k9 extends FrameLayout implements fwb {
    public final l61 a;
    public final io b;
    public final io c;
    public final mz4 d;
    public final Paint e;
    public final i03 f;
    public final wo2 h;
    public final wo2[] n;

    public k9(Context context, mz4 mz4Var) {
        super(context);
        Paint paint = new Paint(1);
        this.e = paint;
        this.f = new i03(new m0(this, (byte) 3));
        this.h = new wo2(R.drawable.filled_gift_sell_24, 0);
        this.n = new wo2[1];
        this.d = mz4Var;
        setPadding(bm.M(14.0f), bm.M(9.0f), bm.M(14.0f), bm.M(9.0f));
        paint.setShadowLayer(bm.M(1.0f), 0.0f, 0.0f, TLObject.FLAG_29);
        paint.setColor(nwb.x0(null, nwb.d6, false));
        l61 l61Var = new l61(null, context, true);
        this.a = l61Var;
        ho hoVar = l61Var.d;
        hoVar.E = false;
        hoVar.F = true;
        hoVar.G = true;
        hoVar.H = true;
        hoVar.I = false;
        la9 la9Var = new la9(context);
        io ioVar = new io(context, false, false, false);
        this.b = ioVar;
        ioVar.setTextSize(bm.M(14.0f));
        ioVar.setTypeface(bm.o());
        lxb.U(ioVar, nwb.G6, null);
        io ioVar2 = new io(context, false, false, false);
        this.c = ioVar2;
        ioVar2.setTextSize(bm.M(12.0f));
        TLRPC.Document document = mz4Var.d.sticker;
        if (document != null) {
            la9Var.g(44, 44, document);
        }
        addView(ioVar, k1f.d(-1, 18.0f, 51, 64.0f, 15.0f, 15.0f, 0.0f));
        addView(ioVar2, k1f.d(-1, 17.0f, 51, 64.0f, 34.0f, 15.0f, 0.0f));
        addView(la9Var, k1f.d(44, 44.0f, 51, 14.0f, 11.0f, 0.0f, 0.0f));
        addView(l61Var, k1f.d(-1, 44.0f, 80, 15.0f, 0.0f, 15.0f, 15.0f));
        b(false);
    }

    public final void a(long j, boolean z) {
        String i0 = bm.i0((int) j, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(this.h, 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) kh6.M0(2131750369, null));
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) i0);
        this.a.i(spannableStringBuilder, z, true);
    }

    public final void b(boolean z) {
        mz4 mz4Var = this.d;
        if (mz4Var.f != null) {
            this.b.c(kh6.a0(null, null, 2131750368, kh6.E(r1.current_round, ','), kh6.E(mz4Var.f.total_rounds, ',')), z, true);
        }
        String concat = "⭐️".concat(kh6.E(mz4Var.e.bid_amount, ','));
        int d = mz4Var.d();
        wo2[] wo2VarArr = this.n;
        io ioVar = this.c;
        if (d == 2 || d == 3) {
            ioVar.c(y7b.b1(false, bm.V2(kh6.a0(null, null, 2131750370, concat)), 0.66f, wo2VarArr), z, true);
            lxb.U(ioVar, nwb.q7, null);
        } else {
            ioVar.c(y7b.b1(false, bm.V2(kh6.a0(null, null, 2131750371, concat, Integer.valueOf(mz4Var.i))), 0.66f, wo2VarArr), z, true);
            lxb.U(ioVar, nwb.G6, null);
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

    @Override // fwb
    public final void updateColors() {
        try {
            this.e.setColor(nwb.x0(null, nwb.d6, false));
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
