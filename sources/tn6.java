// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class tn6 extends FrameLayout {
    public final gta a;
    public final gta b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;

    public tn6(Context context) {
        super(context);
        this.e = 0;
        this.f = 71;
        gta gtaVar = new gta(context);
        this.a = gtaVar;
        jwb.W(gtaVar, lvb.G6, null);
        gtaVar.setTextSize(16);
        gtaVar.setGravity(ag6.a0 ? 5 : 3);
        addView(gtaVar);
        gta gtaVar2 = new gta(context);
        this.b = gtaVar2;
        jwb.W(gtaVar2, lvb.I6, null);
        gtaVar2.setTextSize(16);
        gtaVar2.setGravity(ag6.a0 ? 3 : 5);
        addView(gtaVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        jwb.s(imageView, lvb.m6, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        gta gtaVar = this.a;
        jwb.W(gtaVar, i2, null);
        gtaVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        jwb.s(imageView, i, null, mode);
        imageView.setTag(Integer.valueOf(i));
    }

    public final void b(int i, int i2, String str, boolean z) {
        this.a.l(str, false);
        this.b.setVisibility(4);
        int M = pl.M(i2);
        ImageView imageView = this.c;
        imageView.setPadding(0, M, 0, 0);
        imageView.setImageResource(i);
        this.d = z;
        setWillNotDraw(!z);
    }

    public int getFullHeight() {
        return pl.M(56.0f);
    }

    public gta getTextView() {
        return this.a;
    }

    public gta getValueTextView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.d) {
            int i = this.e;
            if (i != 0) {
                lvb.k0.setColor(lvb.w0(null, i, false));
            }
            canvas.drawLine(pl.M(this.f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, this.e != 0 ? lvb.k0 : lvb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i4 - i2;
        int i6 = i3 - i;
        gta gtaVar = this.b;
        int textHeight = (i5 - gtaVar.getTextHeight()) / 2;
        int M = ag6.a0 ? pl.M(24.0f) : 0;
        gtaVar.layout(M, textHeight, gtaVar.getMeasuredWidth() + M, gtaVar.getMeasuredHeight() + textHeight);
        gta gtaVar2 = this.a;
        int textHeight2 = (i5 - gtaVar2.getTextHeight()) / 2;
        int M2 = !ag6.a0 ? pl.M(this.f) : pl.M(24.0f);
        gtaVar2.layout(M2, textHeight2, gtaVar2.getMeasuredWidth() + M2, gtaVar2.getMeasuredHeight() + textHeight2);
        int M3 = pl.M(9.0f);
        boolean z2 = ag6.a0;
        ImageView imageView = this.c;
        int M4 = !z2 ? pl.M(21.0f) : (i6 - imageView.getMeasuredWidth()) - pl.M(21.0f);
        imageView.layout(M4, M3, imageView.getMeasuredWidth() + M4, imageView.getMeasuredHeight() + M3);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = pl.M(48.0f);
        this.b.measure(xq8.f(24.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), TLObject.FLAG_30));
        this.a.measure(xq8.f(this.f + 24, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), TLObject.FLAG_30));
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
