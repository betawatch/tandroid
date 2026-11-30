// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class na extends FrameLayout {
    public final qoa a;
    public final ImageView b;

    public na(Context context, kqb kqbVar) {
        super(context);
        qoa qoaVar = new qoa(context);
        this.a = qoaVar;
        qoaVar.setTextSize(16);
        qoaVar.setGravity(sc6.a0 ? 5 : 3);
        int i = pqb.L6;
        nrb.W(qoaVar, i, kqbVar);
        qoaVar.setTag(Integer.valueOf(i));
        addView(qoaVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        qoaVar.l(sc6.M0(2131753588, null), false);
        Drawable drawable = getResources().getDrawable(R.drawable.poll_add_circle);
        Drawable drawable2 = getResources().getDrawable(R.drawable.poll_add_plus);
        int i2 = pqb.N6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        nrb.x(this, drawable, i2, kqbVar, mode);
        nrb.x(this, drawable2, pqb.k7, kqbVar, mode);
        imageView.setImageDrawable(new in2(drawable, drawable2));
        nrb.h(pqb.h5, kqbVar, this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i3 - i;
        qoa qoaVar = this.a;
        int textHeight = ((i4 - i2) - qoaVar.getTextHeight()) / 2;
        boolean z2 = sc6.a0;
        ImageView imageView = this.b;
        if (z2) {
            M = (getMeasuredWidth() - qoaVar.getMeasuredWidth()) - gl.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        } else {
            M = gl.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        }
        qoaVar.layout(M, textHeight, qoaVar.getMeasuredWidth() + M, qoaVar.getMeasuredHeight() + textHeight);
        int M2 = !sc6.a0 ? gl.M(24.0f) : (i5 - imageView.getMeasuredWidth()) - gl.M(24.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(km8.f(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, gl.M(50.0f));
    }
}
