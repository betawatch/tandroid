// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class na extends FrameLayout {
    public final dra a;
    public final ImageView b;

    public na(Context context, ysb ysbVar) {
        super(context);
        dra draVar = new dra(context);
        this.a = draVar;
        draVar.setTextSize(16);
        draVar.setGravity(ve6.a0 ? 5 : 3);
        int i = ctb.L6;
        aub.W(draVar, i, ysbVar);
        draVar.setTag(Integer.valueOf(i));
        addView(draVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        draVar.l(ve6.M0(2131753588, null), false);
        Drawable drawable = getResources().getDrawable(R.drawable.poll_add_circle);
        Drawable drawable2 = getResources().getDrawable(R.drawable.poll_add_plus);
        int i2 = ctb.N6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        aub.x(this, drawable, i2, ysbVar, mode);
        aub.x(this, drawable2, ctb.k7, ysbVar, mode);
        imageView.setImageDrawable(new co2(drawable, drawable2));
        aub.h(ctb.h5, ysbVar, this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i3 - i;
        dra draVar = this.a;
        int textHeight = ((i4 - i2) - draVar.getTextHeight()) / 2;
        boolean z2 = ve6.a0;
        ImageView imageView = this.b;
        if (z2) {
            M = (getMeasuredWidth() - draVar.getMeasuredWidth()) - gl.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        } else {
            M = gl.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        }
        draVar.layout(M, textHeight, draVar.getMeasuredWidth() + M, draVar.getMeasuredHeight() + textHeight);
        int M2 = !ve6.a0 ? gl.M(24.0f) : (i5 - imageView.getMeasuredWidth()) - gl.M(24.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(yo8.f(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, gl.M(50.0f));
    }
}
