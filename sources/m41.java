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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class m41 extends FrameLayout {
    public final xpa a;
    public final nta b;
    public final xpa c;
    public final trb d;
    public boolean e;
    public TL_account.TL_businessChatLink f;

    public m41(Context context, trb trbVar) {
        super(context);
        this.d = trbVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.msg_limit_links);
        imageView.setPadding(hl.M(9.0f), hl.M(9.0f), hl.M(9.0f), hl.M(9.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = hl.M(36.0f);
        int i = xrb.Fi;
        ShapeDrawable K = xrb.K(M, xrb.w0(null, i, false));
        rsb M2 = vsb.M(i);
        imageView.setBackground(K);
        vsb.j(imageView, K, M2, null, null);
        imageView.setOnClickListener(new k1(this, (byte) 26));
        addView(imageView, rwe.i(36.0f, 36.0f, 8388627, 14.0f, 0.0f, 14.0f, 0.0f));
        xpa xpaVar = new xpa(context);
        this.a = xpaVar;
        xpaVar.setTextSize(15);
        vsb.W(xpaVar, xrb.G6, null);
        xpaVar.setGravity(xd6.a0 ? 5 : 3);
        addView(xpaVar, rwe.i(-1.0f, 20.0f, 55, 64.0f, 10.0f, 14.0f, 0.0f));
        xpa xpaVar2 = new xpa(context);
        this.c = xpaVar2;
        xpaVar2.setTextSize(14);
        int i2 = xrb.z6;
        vsb.W(xpaVar2, i2, null);
        xpaVar2.setGravity(xd6.a0 ? 3 : 5);
        addView(xpaVar2, rwe.i(-1.0f, 18.0f, 55, 64.0f, 10.66f, 14.0f, 0.0f));
        nta ntaVar = new nta(context);
        this.b = ntaVar;
        ntaVar.setTextSize(1, 13.0f);
        ntaVar.setMaxLines(1);
        ntaVar.setEllipsize(TextUtils.TruncateAt.END);
        vsb.X(ntaVar, i2, trbVar);
        ntaVar.setGravity(xd6.a0 ? 5 : 3);
        ntaVar.r = false;
        ntaVar.setUseAlphaForEmoji(false);
        lq7.i(ntaVar);
        addView(ntaVar, rwe.i(-1.0f, 20.0f, 87, 64.0f, 0.0f, 14.0f, 6.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.e) {
            Paint U0 = xrb.U0("paintDivider", this.d);
            if (U0 == null) {
                U0 = xrb.j0;
            }
            canvas.drawRect(hl.M(xd6.a0 ? 0.0f : 64.0f), getMeasuredHeight() - 1, getWidth() - hl.M(xd6.a0 ? 64.0f : 0.0f), getMeasuredHeight(), U0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = xd6.a0;
        xpa xpaVar = this.c;
        xpa xpaVar2 = this.a;
        if (z2) {
            xpaVar2.setPadding(xpaVar.getTextWidth(), 0, 0, 0);
        } else {
            xpaVar2.setPadding(0, 0, xpaVar.getTextWidth(), 0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(56.0f) + (this.e ? 1 : 0), TLObject.FLAG_30));
    }
}
