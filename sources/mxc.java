// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class mxc extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pyc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mxc(pyc pycVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = pycVar;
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
                pyc pycVar = this.b;
                if (pycVar.v0) {
                    wa waVar = pycVar.a;
                    i = -(waVar != null ? waVar.getPaddingTop() : 0);
                } else {
                    i = 0;
                }
                canvas.save();
                int width = getWidth();
                int height = getHeight();
                wa waVar2 = pycVar.a;
                canvas.clipRect(0, i, width, (waVar2 != null ? waVar2.getPaddingBottom() : 0) + height);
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
                pyc pycVar = this.b;
                is1 is1Var = pycVar.x0;
                wa waVar = pycVar.a;
                int i5 = -(waVar != null ? waVar.getPaddingTop() : 0);
                int i6 = i3 - i;
                int i7 = i4 - i2;
                wa waVar2 = pycVar.a;
                is1Var.layout(0, i5, i6, (waVar2 != null ? waVar2.getPaddingBottom() : 0) + i7);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        pyc pycVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                pycVar.h1(0);
                pycVar.h1(1);
                is1 is1Var = pycVar.x0;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                wa waVar = pycVar.a;
                int paddingTop = (waVar != null ? waVar.getPaddingTop() : 0) + size2;
                wa waVar2 = pycVar.a;
                is1Var.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec((waVar2 != null ? waVar2.getPaddingBottom() : 0) + paddingTop, TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                setMeasuredDimension(getMeasuredWidth(), (int) Math.ceil(pycVar.T.c(pl.M(4.0f))));
                break;
        }
    }

    private final void a(boolean z) {
    }
}
