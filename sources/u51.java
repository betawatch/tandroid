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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class u51 extends FrameLayout {
    public final vva a;
    public final kza b;
    public final vva c;
    public final yxb d;
    public boolean e;
    public TL_account.TL_businessChatLink f;

    public u51(Context context, yxb yxbVar) {
        super(context);
        this.d = yxbVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.msg_limit_links);
        imageView.setPadding(bm.M(9.0f), bm.M(9.0f), bm.M(9.0f), bm.M(9.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = bm.M(36.0f);
        int i = cyb.xi;
        ShapeDrawable H = cyb.H(M, cyb.v0(null, i, false));
        azb M2 = ezb.M(i);
        imageView.setBackground(H);
        ezb.j(imageView, H, M2, null, null);
        imageView.setOnClickListener(new k1(this, (byte) 27));
        addView(imageView, h3f.i(36.0f, 36.0f, 8388627, 14.0f, 0.0f, 14.0f, 0.0f));
        vva vvaVar = new vva(context);
        this.a = vvaVar;
        vvaVar.setTextSize(15);
        ezb.W(vvaVar, cyb.A6, null);
        vvaVar.setGravity(hi6.a0 ? 5 : 3);
        addView(vvaVar, h3f.i(-1.0f, 20.0f, 55, 64.0f, 10.0f, 14.0f, 0.0f));
        vva vvaVar2 = new vva(context);
        this.c = vvaVar2;
        vvaVar2.setTextSize(14);
        int i2 = cyb.t6;
        ezb.W(vvaVar2, i2, null);
        vvaVar2.setGravity(hi6.a0 ? 3 : 5);
        addView(vvaVar2, h3f.i(-1.0f, 18.0f, 55, 64.0f, 10.66f, 14.0f, 0.0f));
        kza kzaVar = new kza(context);
        this.b = kzaVar;
        kzaVar.setTextSize(1, 13.0f);
        kzaVar.setMaxLines(1);
        kzaVar.setEllipsize(TextUtils.TruncateAt.END);
        ezb.X(kzaVar, i2, yxbVar);
        kzaVar.setGravity(hi6.a0 ? 5 : 3);
        kzaVar.r = false;
        kzaVar.setUseAlphaForEmoji(false);
        rv7.i(kzaVar);
        addView(kzaVar, h3f.i(-1.0f, 20.0f, 87, 64.0f, 0.0f, 14.0f, 6.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.e) {
            Paint T0 = cyb.T0(this.d);
            if (T0 == null) {
                T0 = cyb.h0;
            }
            canvas.drawRect(bm.M(hi6.a0 ? 0.0f : 64.0f), getMeasuredHeight() - 1, getWidth() - bm.M(hi6.a0 ? 64.0f : 0.0f), getMeasuredHeight(), T0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = hi6.a0;
        vva vvaVar = this.c;
        vva vvaVar2 = this.a;
        if (z2) {
            vvaVar2.setPadding(vvaVar.getTextWidth(), 0, 0, 0);
        } else {
            vvaVar2.setPadding(0, 0, vvaVar.getTextWidth(), 0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(56.0f) + (this.e ? 1 : 0), TLObject.FLAG_30));
    }
}
