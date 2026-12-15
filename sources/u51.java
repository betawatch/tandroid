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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class u51 extends FrameLayout {
    public final wva a;
    public final lza b;
    public final wva c;
    public final ayb d;
    public boolean e;
    public TL_account.TL_businessChatLink f;

    public u51(Context context, ayb aybVar) {
        super(context);
        this.d = aybVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.msg_limit_links);
        imageView.setPadding(bm.M(9.0f), bm.M(9.0f), bm.M(9.0f), bm.M(9.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = bm.M(36.0f);
        int i = eyb.xi;
        ShapeDrawable H = eyb.H(M, eyb.v0(null, i, false));
        czb M2 = gzb.M(i);
        imageView.setBackground(H);
        gzb.j(imageView, H, M2, null, null);
        imageView.setOnClickListener(new k1(this, (byte) 27));
        addView(imageView, j3f.i(36.0f, 36.0f, 8388627, 14.0f, 0.0f, 14.0f, 0.0f));
        wva wvaVar = new wva(context);
        this.a = wvaVar;
        wvaVar.setTextSize(15);
        gzb.W(wvaVar, eyb.A6, null);
        wvaVar.setGravity(ii6.a0 ? 5 : 3);
        addView(wvaVar, j3f.i(-1.0f, 20.0f, 55, 64.0f, 10.0f, 14.0f, 0.0f));
        wva wvaVar2 = new wva(context);
        this.c = wvaVar2;
        wvaVar2.setTextSize(14);
        int i2 = eyb.t6;
        gzb.W(wvaVar2, i2, null);
        wvaVar2.setGravity(ii6.a0 ? 3 : 5);
        addView(wvaVar2, j3f.i(-1.0f, 18.0f, 55, 64.0f, 10.66f, 14.0f, 0.0f));
        lza lzaVar = new lza(context);
        this.b = lzaVar;
        lzaVar.setTextSize(1, 13.0f);
        lzaVar.setMaxLines(1);
        lzaVar.setEllipsize(TextUtils.TruncateAt.END);
        gzb.X(lzaVar, i2, aybVar);
        lzaVar.setGravity(ii6.a0 ? 5 : 3);
        lzaVar.r = false;
        lzaVar.setUseAlphaForEmoji(false);
        sv7.i(lzaVar);
        addView(lzaVar, j3f.i(-1.0f, 20.0f, 87, 64.0f, 0.0f, 14.0f, 6.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.e) {
            Paint T0 = eyb.T0(this.d);
            if (T0 == null) {
                T0 = eyb.h0;
            }
            canvas.drawRect(bm.M(ii6.a0 ? 0.0f : 64.0f), getMeasuredHeight() - 1, getWidth() - bm.M(ii6.a0 ? 64.0f : 0.0f), getMeasuredHeight(), T0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = ii6.a0;
        wva wvaVar = this.c;
        wva wvaVar2 = this.a;
        if (z2) {
            wvaVar2.setPadding(wvaVar.getTextWidth(), 0, 0, 0);
        } else {
            wvaVar2.setPadding(0, 0, wvaVar.getTextWidth(), 0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(56.0f) + (this.e ? 1 : 0), TLObject.FLAG_30));
    }
}
