// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class k51 extends FrameLayout {
    public final ura a;
    public final lva b;
    public final ura c;
    public final stb d;
    public boolean e;
    public TL_account.TL_businessChatLink f;

    public k51(Context context, stb stbVar) {
        super(context);
        this.d = stbVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.msg_limit_links);
        imageView.setPadding(pl.M(9.0f), pl.M(9.0f), pl.M(9.0f), pl.M(9.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = pl.M(36.0f);
        int i = wtb.Fi;
        ShapeDrawable K = wtb.K(M, wtb.w0(null, i, false));
        qub M2 = uub.M(i);
        imageView.setBackground(K);
        uub.j(imageView, K, M2, null, null);
        imageView.setOnClickListener(new k1(this, (byte) 26));
        addView(imageView, sye.i(36.0f, 36.0f, 8388627, 14.0f, 0.0f, 14.0f, 0.0f));
        ura uraVar = new ura(context);
        this.a = uraVar;
        uraVar.setTextSize(15);
        uub.W(uraVar, wtb.G6, null);
        uraVar.setGravity(qf6.a0 ? 5 : 3);
        addView(uraVar, sye.i(-1.0f, 20.0f, 55, 64.0f, 10.0f, 14.0f, 0.0f));
        ura uraVar2 = new ura(context);
        this.c = uraVar2;
        uraVar2.setTextSize(14);
        int i2 = wtb.z6;
        uub.W(uraVar2, i2, null);
        uraVar2.setGravity(qf6.a0 ? 3 : 5);
        addView(uraVar2, sye.i(-1.0f, 18.0f, 55, 64.0f, 10.66f, 14.0f, 0.0f));
        lva lvaVar = new lva(context);
        this.b = lvaVar;
        lvaVar.setTextSize(1, 13.0f);
        lvaVar.setMaxLines(1);
        lvaVar.setEllipsize(TextUtils.TruncateAt.END);
        uub.X(lvaVar, i2, stbVar);
        lvaVar.setGravity(qf6.a0 ? 5 : 3);
        lvaVar.r = false;
        lvaVar.setUseAlphaForEmoji(false);
        es7.i(lvaVar);
        addView(lvaVar, sye.i(-1.0f, 20.0f, 87, 64.0f, 0.0f, 14.0f, 6.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.e) {
            Paint U0 = wtb.U0("paintDivider", this.d);
            if (U0 == null) {
                U0 = wtb.j0;
            }
            canvas.drawRect(pl.M(qf6.a0 ? 0.0f : 64.0f), getMeasuredHeight() - 1, getWidth() - pl.M(qf6.a0 ? 64.0f : 0.0f), getMeasuredHeight(), U0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = qf6.a0;
        ura uraVar = this.c;
        ura uraVar2 = this.a;
        if (z2) {
            uraVar2.setPadding(uraVar.getTextWidth(), 0, 0, 0);
        } else {
            uraVar2.setPadding(0, 0, uraVar.getTextWidth(), 0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(56.0f) + (this.e ? 1 : 0), TLObject.FLAG_30));
    }
}
