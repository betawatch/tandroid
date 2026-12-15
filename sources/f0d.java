// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class f0d extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i1d b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f0d(i1d i1dVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = i1dVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSetPressed(boolean z) {
        switch (this.a) {
            case 0:
                break;
            default:
                super.dispatchSetPressed(z);
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        switch (this.a) {
            case 0:
                i1d i1dVar = this.b;
                if (i1dVar.v0) {
                    za zaVar = i1dVar.a;
                    i = -(zaVar != null ? zaVar.getPaddingTop() : 0);
                } else {
                    i = 0;
                }
                canvas.save();
                int width = getWidth();
                int height = getHeight();
                za zaVar2 = i1dVar.a;
                canvas.clipRect(0, i, width, (zaVar2 != null ? zaVar2.getPaddingBottom() : 0) + height);
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 0:
                super.onAttachedToWindow();
                if (getParent() instanceof ViewGroup) {
                    ((ViewGroup) getParent()).setClipChildren(false);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                i1d i1dVar = this.b;
                rs1 rs1Var = i1dVar.x0;
                za zaVar = i1dVar.a;
                int i5 = -(zaVar != null ? zaVar.getPaddingTop() : 0);
                int i6 = i3 - i;
                int i7 = i4 - i2;
                za zaVar2 = i1dVar.a;
                rs1Var.layout(0, i5, i6, (zaVar2 != null ? zaVar2.getPaddingBottom() : 0) + i7);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        i1d i1dVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                i1dVar.i1(0);
                i1dVar.i1(1);
                rs1 rs1Var = i1dVar.x0;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                za zaVar = i1dVar.a;
                int paddingTop = (zaVar != null ? zaVar.getPaddingTop() : 0) + size2;
                za zaVar2 = i1dVar.a;
                rs1Var.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec((zaVar2 != null ? zaVar2.getPaddingBottom() : 0) + paddingTop, TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                setMeasuredDimension(getMeasuredWidth(), (int) Math.ceil(i1dVar.T.c(bm.M(4.0f))));
                break;
        }
    }

    private final void a(boolean z) {
    }
}
