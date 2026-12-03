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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class j51 extends FrameLayout {
    public final tra a;
    public final kva b;
    public final tra c;
    public final rtb d;
    public boolean e;
    public TL_account.TL_businessChatLink f;

    public j51(Context context, rtb rtbVar) {
        super(context);
        this.d = rtbVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.msg_limit_links);
        imageView.setPadding(ol.M(9.0f), ol.M(9.0f), ol.M(9.0f), ol.M(9.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = ol.M(36.0f);
        int i = wtb.Fi;
        ShapeDrawable K = wtb.K(M, wtb.w0(null, i, false));
        qub M2 = uub.M(i);
        imageView.setBackground(K);
        uub.j(imageView, K, M2, null, null);
        imageView.setOnClickListener(new k1(this, (byte) 26));
        addView(imageView, sye.i(36.0f, 36.0f, 8388627, 14.0f, 0.0f, 14.0f, 0.0f));
        tra traVar = new tra(context);
        this.a = traVar;
        traVar.setTextSize(15);
        uub.W(traVar, wtb.G6, null);
        traVar.setGravity(of6.a0 ? 5 : 3);
        addView(traVar, sye.i(-1.0f, 20.0f, 55, 64.0f, 10.0f, 14.0f, 0.0f));
        tra traVar2 = new tra(context);
        this.c = traVar2;
        traVar2.setTextSize(14);
        int i2 = wtb.z6;
        uub.W(traVar2, i2, null);
        traVar2.setGravity(of6.a0 ? 3 : 5);
        addView(traVar2, sye.i(-1.0f, 18.0f, 55, 64.0f, 10.66f, 14.0f, 0.0f));
        kva kvaVar = new kva(context);
        this.b = kvaVar;
        kvaVar.setTextSize(1, 13.0f);
        kvaVar.setMaxLines(1);
        kvaVar.setEllipsize(TextUtils.TruncateAt.END);
        uub.X(kvaVar, i2, rtbVar);
        kvaVar.setGravity(of6.a0 ? 5 : 3);
        kvaVar.r = false;
        kvaVar.setUseAlphaForEmoji(false);
        ds7.i(kvaVar);
        addView(kvaVar, sye.i(-1.0f, 20.0f, 87, 64.0f, 0.0f, 14.0f, 6.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.e) {
            Paint U0 = wtb.U0("paintDivider", this.d);
            if (U0 == null) {
                U0 = wtb.j0;
            }
            canvas.drawRect(ol.M(of6.a0 ? 0.0f : 64.0f), getMeasuredHeight() - 1, getWidth() - ol.M(of6.a0 ? 64.0f : 0.0f), getMeasuredHeight(), U0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = of6.a0;
        tra traVar = this.c;
        tra traVar2 = this.a;
        if (z2) {
            traVar2.setPadding(traVar.getTextWidth(), 0, 0, 0);
        } else {
            traVar2.setPadding(0, 0, traVar.getTextWidth(), 0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(56.0f) + (this.e ? 1 : 0), TLObject.FLAG_30));
    }
}
