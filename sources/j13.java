// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class j13 extends FrameLayout {
    public final nka a;
    public final ImageView b;
    public boolean c;
    public byte d;

    /* JADX WARN: Multi-variable type inference failed */
    public j13(int i, ave aveVar, Context context) {
        super(context);
        this.d = i;
        nka nkaVar = new nka(context);
        this.a = nkaVar;
        nkaVar.setTextSize(16);
        nkaVar.setGravity(md6.a0 ? 5 : 3);
        int i2 = eve.i6;
        fwe.W(nkaVar, i2, aveVar);
        nkaVar.setTag(Integer.valueOf(i2));
        addView(nkaVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        setWillNotDraw(false);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.c) {
            canvas.drawLine(pm.M(this.d), getMeasuredHeight() - 1, pm.M(23.0f) + getMeasuredWidth(), getMeasuredHeight(), eve.h0);
        }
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
            M = (getMeasuredWidth() - nkaVar.getMeasuredWidth()) - pm.M(imageView.getVisibility() == 0 ? this.d : 25.0f);
        } else {
            M = pm.M(imageView.getVisibility() == 0 ? this.d : 25.0f);
        }
        nkaVar.layout(M, textHeight, nkaVar.getMeasuredWidth() + M, nkaVar.getMeasuredHeight() + textHeight);
        int M2 = !md6.a0 ? (pm.M(this.d) - imageView.getMeasuredWidth()) / 2 : (i5 - imageView.getMeasuredWidth()) - pm.M(25.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = pm.a;
        this.a.measure(qm8.g(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, pm.M(50.0f));
    }
}
