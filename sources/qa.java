// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qa extends FrameLayout {
    public final tta a;
    public final ImageView b;

    public qa(Context context, nvb nvbVar) {
        super(context);
        tta ttaVar = new tta(context);
        this.a = ttaVar;
        ttaVar.setTextSize(16);
        ttaVar.setGravity(fg6.a0 ? 5 : 3);
        int i = svb.L6;
        qwb.W(ttaVar, i, nvbVar);
        ttaVar.setTag(Integer.valueOf(i));
        addView(ttaVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        ttaVar.l(fg6.M0(2131753589, null), false);
        Drawable drawable = getResources().getDrawable(R.drawable.poll_add_circle);
        Drawable drawable2 = getResources().getDrawable(R.drawable.poll_add_plus);
        int i2 = svb.N6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        qwb.x(this, drawable, i2, nvbVar, mode);
        qwb.x(this, drawable2, svb.k7, nvbVar, mode);
        imageView.setImageDrawable(new uo2(drawable, drawable2));
        qwb.h(svb.h5, nvbVar, this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i3 - i;
        tta ttaVar = this.a;
        int textHeight = ((i4 - i2) - ttaVar.getTextHeight()) / 2;
        boolean z2 = fg6.a0;
        ImageView imageView = this.b;
        if (z2) {
            M = (getMeasuredWidth() - ttaVar.getMeasuredWidth()) - ul.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        } else {
            M = ul.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        }
        ttaVar.layout(M, textHeight, ttaVar.getMeasuredWidth() + M, ttaVar.getMeasuredHeight() + textHeight);
        int M2 = !fg6.a0 ? ul.M(24.0f) : (i5 - imageView.getMeasuredWidth()) - ul.M(24.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(er8.f(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, ul.M(50.0f));
    }
}
