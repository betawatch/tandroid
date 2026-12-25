// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ra extends FrameLayout {
    public final q4b a;
    public final ImageView b;

    public ra(Context context, z6c z6cVar) {
        super(context);
        q4b q4bVar = new q4b(context);
        this.a = q4bVar;
        q4bVar.setTextSize(16);
        q4bVar.setGravity(uo6.a0 ? 5 : 3);
        int i = d7c.F6;
        f8c.W(q4bVar, i, z6cVar);
        q4bVar.setTag(Integer.valueOf(i));
        addView(q4bVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        q4bVar.l(uo6.M0(2131753558, null), false);
        Drawable drawable = getResources().getDrawable(R.drawable.poll_add_circle);
        Drawable drawable2 = getResources().getDrawable(R.drawable.poll_add_plus);
        int i2 = d7c.H6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        f8c.x(this, drawable, i2, z6cVar, mode);
        f8c.x(this, drawable2, d7c.e7, z6cVar, mode);
        imageView.setImageDrawable(new qr2(drawable, drawable2));
        f8c.h(d7c.b5, z6cVar, this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i3 - i;
        q4b q4bVar = this.a;
        int textHeight = ((i4 - i2) - q4bVar.getTextHeight()) / 2;
        boolean z2 = uo6.a0;
        ImageView imageView = this.b;
        if (z2) {
            M = (getMeasuredWidth() - q4bVar.getMeasuredWidth()) - cn.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        } else {
            M = cn.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        }
        q4bVar.layout(M, textHeight, q4bVar.getMeasuredWidth() + M, q4bVar.getMeasuredHeight() + textHeight);
        int M2 = !uo6.a0 ? cn.M(24.0f) : (i5 - imageView.getMeasuredWidth()) - cn.M(24.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(k09.g(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, cn.M(50.0f));
    }
}
