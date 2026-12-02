// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class na extends FrameLayout {
    public final era a;
    public final ImageView b;

    public na(Context context, atb atbVar) {
        super(context);
        era eraVar = new era(context);
        this.a = eraVar;
        eraVar.setTextSize(16);
        eraVar.setGravity(ue6.a0 ? 5 : 3);
        int i = etb.L6;
        cub.W(eraVar, i, atbVar);
        eraVar.setTag(Integer.valueOf(i));
        addView(eraVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        eraVar.l(ue6.M0(2131753588, null), false);
        Drawable drawable = getResources().getDrawable(R.drawable.poll_add_circle);
        Drawable drawable2 = getResources().getDrawable(R.drawable.poll_add_plus);
        int i2 = etb.N6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        cub.x(this, drawable, i2, atbVar, mode);
        cub.x(this, drawable2, etb.k7, atbVar, mode);
        imageView.setImageDrawable(new co2(drawable, drawable2));
        cub.h(etb.h5, atbVar, this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i3 - i;
        era eraVar = this.a;
        int textHeight = ((i4 - i2) - eraVar.getTextHeight()) / 2;
        boolean z2 = ue6.a0;
        ImageView imageView = this.b;
        if (z2) {
            M = (getMeasuredWidth() - eraVar.getMeasuredWidth()) - gl.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        } else {
            M = gl.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        }
        eraVar.layout(M, textHeight, eraVar.getMeasuredWidth() + M, eraVar.getMeasuredHeight() + textHeight);
        int M2 = !ue6.a0 ? gl.M(24.0f) : (i5 - imageView.getMeasuredWidth()) - gl.M(24.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(zo8.f(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, gl.M(50.0f));
    }
}
