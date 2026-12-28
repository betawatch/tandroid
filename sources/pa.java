// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class pa extends FrameLayout {
    public final hua a;
    public final ImageView b;

    public pa(Context context, wie wieVar) {
        super(context);
        hua huaVar = new hua(context);
        this.a = huaVar;
        huaVar.setTextSize(16);
        huaVar.setGravity(ki6.a0 ? 5 : 3);
        int i = aje.F6;
        cke.W(huaVar, i, wieVar);
        huaVar.setTag(Integer.valueOf(i));
        addView(huaVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        huaVar.l(ki6.M0(2131753558, null), false);
        Drawable drawable = getResources().getDrawable(R.drawable.poll_add_circle);
        Drawable drawable2 = getResources().getDrawable(R.drawable.poll_add_plus);
        int i2 = aje.H6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        cke.x(this, drawable, i2, wieVar, mode);
        cke.x(this, drawable2, aje.e7, wieVar, mode);
        imageView.setImageDrawable(new vo2(drawable, drawable2));
        cke.h(aje.b5, wieVar, this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i3 - i;
        hua huaVar = this.a;
        int textHeight = ((i4 - i2) - huaVar.getTextHeight()) / 2;
        boolean z2 = ki6.a0;
        ImageView imageView = this.b;
        if (z2) {
            M = (getMeasuredWidth() - huaVar.getMeasuredWidth()) - nm.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        } else {
            M = nm.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        }
        huaVar.layout(M, textHeight, huaVar.getMeasuredWidth() + M, huaVar.getMeasuredHeight() + textHeight);
        int M2 = !ki6.a0 ? nm.M(24.0f) : (i5 - imageView.getMeasuredWidth()) - nm.M(24.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(vs8.g(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, nm.M(50.0f));
    }
}
