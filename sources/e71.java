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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class e71 extends FrameLayout {
    public final j4b a;
    public final y7b b;
    public final j4b c;
    public final bqd d;
    public boolean e;
    public TL_account.TL_businessChatLink f;

    public e71(Context context, bqd bqdVar) {
        super(context);
        this.d = bqdVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.msg_limit_links);
        imageView.setPadding(an.M(9.0f), an.M(9.0f), an.M(9.0f), an.M(9.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = an.M(36.0f);
        int i = fqd.xi;
        ShapeDrawable I = fqd.I(M, fqd.v0(null, i, false));
        drd M2 = hrd.M(i);
        imageView.setBackground(I);
        hrd.j(imageView, I, M2, null, null);
        imageView.setOnClickListener(new j1(this, (byte) 28));
        addView(imageView, hyg.i(36.0f, 36.0f, 8388627, 14.0f, 0.0f, 14.0f, 0.0f));
        j4b j4bVar = new j4b(context);
        this.a = j4bVar;
        j4bVar.setTextSize(15);
        hrd.W(j4bVar, fqd.A6, null);
        j4bVar.setGravity(oo6.a0 ? 5 : 3);
        addView(j4bVar, hyg.i(-1.0f, 20.0f, 55, 64.0f, 10.0f, 14.0f, 0.0f));
        j4b j4bVar2 = new j4b(context);
        this.c = j4bVar2;
        j4bVar2.setTextSize(14);
        int i2 = fqd.t6;
        hrd.W(j4bVar2, i2, null);
        j4bVar2.setGravity(oo6.a0 ? 3 : 5);
        addView(j4bVar2, hyg.i(-1.0f, 18.0f, 55, 64.0f, 10.66f, 14.0f, 0.0f));
        y7b y7bVar = new y7b(context);
        this.b = y7bVar;
        y7bVar.setTextSize(1, 13.0f);
        y7bVar.setMaxLines(1);
        y7bVar.setEllipsize(TextUtils.TruncateAt.END);
        hrd.X(y7bVar, i2, bqdVar);
        y7bVar.setGravity(oo6.a0 ? 5 : 3);
        y7bVar.r = false;
        y7bVar.setUseAlphaForEmoji(false);
        q28.i(y7bVar);
        addView(y7bVar, hyg.i(-1.0f, 20.0f, 87, 64.0f, 0.0f, 14.0f, 6.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.e) {
            Paint V0 = fqd.V0(this.d);
            if (V0 == null) {
                V0 = fqd.h0;
            }
            canvas.drawRect(an.M(oo6.a0 ? 0.0f : 64.0f), getMeasuredHeight() - 1, getWidth() - an.M(oo6.a0 ? 64.0f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = oo6.a0;
        j4b j4bVar = this.c;
        j4b j4bVar2 = this.a;
        if (z2) {
            j4bVar2.setPadding(j4bVar.getTextWidth(), 0, 0, 0);
        } else {
            j4bVar2.setPadding(0, 0, j4bVar.getTextWidth(), 0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(56.0f) + (this.e ? 1 : 0), TLObject.FLAG_30));
    }
}
