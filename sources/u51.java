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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class u51 extends FrameLayout {
    public final yva a;
    public final nza b;
    public final yva c;
    public final cyb d;
    public boolean e;
    public TL_account.TL_businessChatLink f;

    public u51(Context context, cyb cybVar) {
        super(context);
        this.d = cybVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.msg_limit_links);
        imageView.setPadding(bm.M(9.0f), bm.M(9.0f), bm.M(9.0f), bm.M(9.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = bm.M(36.0f);
        int i = gyb.xi;
        ShapeDrawable H = gyb.H(M, gyb.v0(null, i, false));
        ezb M2 = izb.M(i);
        imageView.setBackground(H);
        izb.j(imageView, H, M2, null, null);
        imageView.setOnClickListener(new k1(this, (byte) 27));
        addView(imageView, l3f.i(36.0f, 36.0f, 8388627, 14.0f, 0.0f, 14.0f, 0.0f));
        yva yvaVar = new yva(context);
        this.a = yvaVar;
        yvaVar.setTextSize(15);
        izb.W(yvaVar, gyb.A6, null);
        yvaVar.setGravity(ki6.a0 ? 5 : 3);
        addView(yvaVar, l3f.i(-1.0f, 20.0f, 55, 64.0f, 10.0f, 14.0f, 0.0f));
        yva yvaVar2 = new yva(context);
        this.c = yvaVar2;
        yvaVar2.setTextSize(14);
        int i2 = gyb.t6;
        izb.W(yvaVar2, i2, null);
        yvaVar2.setGravity(ki6.a0 ? 3 : 5);
        addView(yvaVar2, l3f.i(-1.0f, 18.0f, 55, 64.0f, 10.66f, 14.0f, 0.0f));
        nza nzaVar = new nza(context);
        this.b = nzaVar;
        nzaVar.setTextSize(1, 13.0f);
        nzaVar.setMaxLines(1);
        nzaVar.setEllipsize(TextUtils.TruncateAt.END);
        izb.X(nzaVar, i2, cybVar);
        nzaVar.setGravity(ki6.a0 ? 5 : 3);
        nzaVar.r = false;
        nzaVar.setUseAlphaForEmoji(false);
        uv7.i(nzaVar);
        addView(nzaVar, l3f.i(-1.0f, 20.0f, 87, 64.0f, 0.0f, 14.0f, 6.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.e) {
            Paint T0 = gyb.T0(this.d);
            if (T0 == null) {
                T0 = gyb.h0;
            }
            canvas.drawRect(bm.M(ki6.a0 ? 0.0f : 64.0f), getMeasuredHeight() - 1, getWidth() - bm.M(ki6.a0 ? 64.0f : 0.0f), getMeasuredHeight(), T0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = ki6.a0;
        yva yvaVar = this.c;
        yva yvaVar2 = this.a;
        if (z2) {
            yvaVar2.setPadding(yvaVar.getTextWidth(), 0, 0, 0);
        } else {
            yvaVar2.setPadding(0, 0, yvaVar.getTextWidth(), 0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(56.0f) + (this.e ? 1 : 0), TLObject.FLAG_30));
    }
}
