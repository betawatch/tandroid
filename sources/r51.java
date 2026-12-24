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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class r51 extends FrameLayout {
    public final xxa a;
    public final j1b b;
    public final xxa c;
    public final k0c d;
    public boolean e;
    public TL_account.TL_businessChatLink f;

    public r51(Context context, k0c k0cVar) {
        super(context);
        this.d = k0cVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.msg_limit_links);
        imageView.setPadding(bm.M(9.0f), bm.M(9.0f), bm.M(9.0f), bm.M(9.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = bm.M(36.0f);
        int i = p0c.xi;
        ShapeDrawable I = p0c.I(M, p0c.v0(null, i, false));
        n1c M2 = r1c.M(i);
        imageView.setBackground(I);
        r1c.j(imageView, I, M2, null, null);
        imageView.setOnClickListener(new k1(this, (byte) 27));
        addView(imageView, n6f.i(36.0f, 36.0f, 8388627, 14.0f, 0.0f, 14.0f, 0.0f));
        xxa xxaVar = new xxa(context);
        this.a = xxaVar;
        xxaVar.setTextSize(15);
        r1c.W(xxaVar, p0c.A6, null);
        xxaVar.setGravity(wi6.a0 ? 5 : 3);
        addView(xxaVar, n6f.i(-1.0f, 20.0f, 55, 64.0f, 10.0f, 14.0f, 0.0f));
        xxa xxaVar2 = new xxa(context);
        this.c = xxaVar2;
        xxaVar2.setTextSize(14);
        int i2 = p0c.t6;
        r1c.W(xxaVar2, i2, null);
        xxaVar2.setGravity(wi6.a0 ? 3 : 5);
        addView(xxaVar2, n6f.i(-1.0f, 18.0f, 55, 64.0f, 10.66f, 14.0f, 0.0f));
        j1b j1bVar = new j1b(context);
        this.b = j1bVar;
        j1bVar.setTextSize(1, 13.0f);
        j1bVar.setMaxLines(1);
        j1bVar.setEllipsize(TextUtils.TruncateAt.END);
        r1c.X(j1bVar, i2, k0cVar);
        j1bVar.setGravity(wi6.a0 ? 5 : 3);
        j1bVar.r = false;
        j1bVar.setUseAlphaForEmoji(false);
        xw7.i(j1bVar);
        addView(j1bVar, n6f.i(-1.0f, 20.0f, 87, 64.0f, 0.0f, 14.0f, 6.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.e) {
            Paint U0 = p0c.U0(this.d);
            if (U0 == null) {
                U0 = p0c.h0;
            }
            canvas.drawRect(bm.M(wi6.a0 ? 0.0f : 64.0f), getMeasuredHeight() - 1, getWidth() - bm.M(wi6.a0 ? 64.0f : 0.0f), getMeasuredHeight(), U0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = wi6.a0;
        xxa xxaVar = this.c;
        xxa xxaVar2 = this.a;
        if (z2) {
            xxaVar2.setPadding(xxaVar.getTextWidth(), 0, 0, 0);
        } else {
            xxaVar2.setPadding(0, 0, xxaVar.getTextWidth(), 0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(56.0f) + (this.e ? 1 : 0), TLObject.FLAG_30));
    }
}
