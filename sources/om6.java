// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public class om6 extends FrameLayout {
    public final era a;
    public final era b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;

    public om6(Context context) {
        super(context);
        this.e = 0;
        this.f = 71;
        era eraVar = new era(context);
        this.a = eraVar;
        cub.W(eraVar, etb.G6, null);
        eraVar.setTextSize(16);
        eraVar.setGravity(ue6.a0 ? 5 : 3);
        addView(eraVar);
        era eraVar2 = new era(context);
        this.b = eraVar2;
        cub.W(eraVar2, etb.I6, null);
        eraVar2.setTextSize(16);
        eraVar2.setGravity(ue6.a0 ? 3 : 5);
        addView(eraVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        cub.s(imageView, etb.m6, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        era eraVar = this.a;
        cub.W(eraVar, i2, null);
        eraVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        cub.s(imageView, i, null, mode);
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

    public era getTextView() {
        return this.a;
    }

    public era getValueTextView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.d) {
            int i = this.e;
            if (i != 0) {
                etb.k0.setColor(etb.w0(null, i, false));
            }
            canvas.drawLine(gl.M(this.f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, this.e != 0 ? etb.k0 : etb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i4 - i2;
        int i6 = i3 - i;
        era eraVar = this.b;
        int textHeight = (i5 - eraVar.getTextHeight()) / 2;
        int M = ue6.a0 ? gl.M(24.0f) : 0;
        eraVar.layout(M, textHeight, eraVar.getMeasuredWidth() + M, eraVar.getMeasuredHeight() + textHeight);
        era eraVar2 = this.a;
        int textHeight2 = (i5 - eraVar2.getTextHeight()) / 2;
        int M2 = !ue6.a0 ? gl.M(this.f) : gl.M(24.0f);
        eraVar2.layout(M2, textHeight2, eraVar2.getMeasuredWidth() + M2, eraVar2.getMeasuredHeight() + textHeight2);
        int M3 = gl.M(9.0f);
        boolean z2 = ue6.a0;
        ImageView imageView = this.c;
        int M4 = !z2 ? gl.M(21.0f) : (i6 - imageView.getMeasuredWidth()) - gl.M(21.0f);
        imageView.layout(M4, M3, imageView.getMeasuredWidth() + M4, imageView.getMeasuredHeight() + M3);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = gl.M(48.0f);
        this.b.measure(zo8.f(24.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
        this.a.measure(zo8.f(this.f + 24, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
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
