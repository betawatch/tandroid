// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class pm6 extends FrameLayout {
    public final dra a;
    public final dra b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;

    public pm6(Context context) {
        super(context);
        this.e = 0;
        this.f = 71;
        dra draVar = new dra(context);
        this.a = draVar;
        aub.W(draVar, ctb.G6, null);
        draVar.setTextSize(16);
        draVar.setGravity(ve6.a0 ? 5 : 3);
        addView(draVar);
        dra draVar2 = new dra(context);
        this.b = draVar2;
        aub.W(draVar2, ctb.I6, null);
        draVar2.setTextSize(16);
        draVar2.setGravity(ve6.a0 ? 3 : 5);
        addView(draVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        aub.s(imageView, ctb.m6, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        dra draVar = this.a;
        aub.W(draVar, i2, null);
        draVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        aub.s(imageView, i, null, mode);
        imageView.setTag(Integer.valueOf(i));
    }

    public final void b(int i, int i2, String str, boolean z) {
        this.a.l(str, false);
        this.b.setVisibility(4);
        int M = gl.M(i2);
        ImageView imageView = this.c;
        imageView.setPadding(0, M, 0, 0);
        imageView.setImageResource(i);
        this.d = z;
        setWillNotDraw(!z);
    }

    public int getFullHeight() {
        return gl.M(56.0f);
    }

    public dra getTextView() {
        return this.a;
    }

    public dra getValueTextView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.d) {
            int i = this.e;
            if (i != 0) {
                ctb.k0.setColor(ctb.w0(null, i, false));
            }
            canvas.drawLine(gl.M(this.f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, this.e != 0 ? ctb.k0 : ctb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i4 - i2;
        int i6 = i3 - i;
        dra draVar = this.b;
        int textHeight = (i5 - draVar.getTextHeight()) / 2;
        int M = ve6.a0 ? gl.M(24.0f) : 0;
        draVar.layout(M, textHeight, draVar.getMeasuredWidth() + M, draVar.getMeasuredHeight() + textHeight);
        dra draVar2 = this.a;
        int textHeight2 = (i5 - draVar2.getTextHeight()) / 2;
        int M2 = !ve6.a0 ? gl.M(this.f) : gl.M(24.0f);
        draVar2.layout(M2, textHeight2, draVar2.getMeasuredWidth() + M2, draVar2.getMeasuredHeight() + textHeight2);
        int M3 = gl.M(9.0f);
        boolean z2 = ve6.a0;
        ImageView imageView = this.c;
        int M4 = !z2 ? gl.M(21.0f) : (i6 - imageView.getMeasuredWidth()) - gl.M(21.0f);
        imageView.layout(M4, M3, imageView.getMeasuredWidth() + M4, imageView.getMeasuredHeight() + M3);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = gl.M(48.0f);
        this.b.measure(yo8.f(24.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
        this.a.measure(yo8.f(this.f + 24, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
        this.c.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        setMeasuredDimension(size, getFullHeight() + (this.d ? 1 : 0));
    }

    public void setDividerColor(int i) {
        this.e = i;
    }

    public void setTextColor(int i) {
        this.a.setTextColor(i);
    }

    public void setTextLeft(int i) {
        this.f = i;
        requestLayout();
    }
}
