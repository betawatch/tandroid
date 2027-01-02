// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ra extends FrameLayout {
    public final nka a;
    public final ImageView b;

    public ra(Context context, ave aveVar) {
        super(context);
        nka nkaVar = new nka(context);
        this.a = nkaVar;
        nkaVar.setTextSize(16);
        nkaVar.setGravity(md6.a0 ? 5 : 3);
        int i = eve.F6;
        fwe.W(nkaVar, i, aveVar);
        nkaVar.setTag(Integer.valueOf(i));
        addView(nkaVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        nkaVar.l(md6.M0(2131753558, null), false);
        Drawable drawable = getResources().getDrawable(R.drawable.poll_add_circle);
        Drawable drawable2 = getResources().getDrawable(R.drawable.poll_add_plus);
        int i2 = eve.H6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        fwe.x(this, drawable, i2, aveVar, mode);
        fwe.x(this, drawable2, eve.e7, aveVar, mode);
        imageView.setImageDrawable(new mm2(drawable, drawable2));
        fwe.h(eve.b5, aveVar, this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i3 - i;
        nka nkaVar = this.a;
        int textHeight = ((i4 - i2) - nkaVar.getTextHeight()) / 2;
        boolean z2 = md6.a0;
        ImageView imageView = this.b;
        if (z2) {
            M = (getMeasuredWidth() - nkaVar.getMeasuredWidth()) - pm.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        } else {
            M = pm.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        }
        nkaVar.layout(M, textHeight, nkaVar.getMeasuredWidth() + M, nkaVar.getMeasuredHeight() + textHeight);
        int M2 = !md6.a0 ? pm.M(24.0f) : (i5 - imageView.getMeasuredWidth()) - pm.M(24.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(qm8.g(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, pm.M(50.0f));
    }
}
