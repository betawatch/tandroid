// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class j33 extends FrameLayout {
    public final dra a;
    public final ImageView b;
    public boolean c;
    public byte d;

    /* JADX WARN: Multi-variable type inference failed */
    public j33(int i, ysb ysbVar, Context context) {
        super(context);
        this.d = i;
        dra draVar = new dra(context);
        this.a = draVar;
        draVar.setTextSize(16);
        draVar.setGravity(ve6.a0 ? 5 : 3);
        int i2 = ctb.o6;
        aub.W(draVar, i2, ysbVar);
        draVar.setTag(Integer.valueOf(i2));
        addView(draVar);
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
            canvas.drawLine(gl.M(this.d), getMeasuredHeight() - 1, gl.M(23.0f) + getMeasuredWidth(), getMeasuredHeight(), ctb.j0);
        }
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
            M = (getMeasuredWidth() - draVar.getMeasuredWidth()) - gl.M(imageView.getVisibility() == 0 ? this.d : 25.0f);
        } else {
            M = gl.M(imageView.getVisibility() == 0 ? this.d : 25.0f);
        }
        draVar.layout(M, textHeight, draVar.getMeasuredWidth() + M, draVar.getMeasuredHeight() + textHeight);
        int M2 = !ve6.a0 ? (gl.M(this.d) - imageView.getMeasuredWidth()) / 2 : (i5 - imageView.getMeasuredWidth()) - gl.M(25.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = gl.a;
        this.a.measure(yo8.f(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, gl.M(50.0f));
    }
}
