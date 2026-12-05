// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class oa extends FrameLayout {
    public final gta a;
    public final ImageView b;

    public oa(Context context, hvb hvbVar) {
        super(context);
        gta gtaVar = new gta(context);
        this.a = gtaVar;
        gtaVar.setTextSize(16);
        gtaVar.setGravity(ag6.a0 ? 5 : 3);
        int i = lvb.L6;
        jwb.W(gtaVar, i, hvbVar);
        gtaVar.setTag(Integer.valueOf(i));
        addView(gtaVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        gtaVar.l(ag6.M0(2131753588, null), false);
        Drawable drawable = getResources().getDrawable(R.drawable.poll_add_circle);
        Drawable drawable2 = getResources().getDrawable(R.drawable.poll_add_plus);
        int i2 = lvb.N6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        jwb.x(this, drawable, i2, hvbVar, mode);
        jwb.x(this, drawable2, lvb.k7, hvbVar, mode);
        imageView.setImageDrawable(new qo2(drawable, drawable2));
        jwb.h(lvb.h5, hvbVar, this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i3 - i;
        gta gtaVar = this.a;
        int textHeight = ((i4 - i2) - gtaVar.getTextHeight()) / 2;
        boolean z2 = ag6.a0;
        ImageView imageView = this.b;
        if (z2) {
            M = (getMeasuredWidth() - gtaVar.getMeasuredWidth()) - pl.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        } else {
            M = pl.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        }
        gtaVar.layout(M, textHeight, gtaVar.getMeasuredWidth() + M, gtaVar.getMeasuredHeight() + textHeight);
        int M2 = !ag6.a0 ? pl.M(24.0f) : (i5 - imageView.getMeasuredWidth()) - pl.M(24.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(xq8.f(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, pl.M(50.0f));
    }
}
