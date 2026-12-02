// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class bb4 extends ViewGroup implements kr7 {
    public static final /* synthetic */ int e = 0;
    public final atb a;
    public final TextView b;
    public final int c;
    public ArrayList d;

    public bb4(int i, atb atbVar, Context context) {
        super(context);
        this.a = atbVar;
        this.c = i;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setText(ue6.M0(2131747978, null));
        textView.setTextSize(13.0f);
        textView.setTypeface(gl.o());
        textView.setIncludeFontPadding(false);
        textView.setGravity(1);
        cub.X(textView, etb.G6, atbVar);
        addView(textView);
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        for (int i3 = 1; i3 < getChildCount(); i3++) {
            getChildAt(i3).invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        or7.e().b(this, or7.l4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        or7.e().n(this, or7.l4);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawLine(gl.M(14.0f), getHeight() - 1, getWidth() - gl.M(14.0f), getHeight() - 1, etb.j0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        this.b.layout(gl.M(14.0f), gl.M(11.0f), getWidth() - gl.M(14.0f), gl.M(31.0f));
        int width = getWidth() - gl.M(28.0f);
        int childCount = getChildCount();
        int M = gl.M(36.0f);
        for (int i6 = 1; i6 < childCount; i6 = i5) {
            int i7 = 0;
            i5 = i6;
            while (i5 < childCount) {
                int measuredWidth = getChildAt(i5).getMeasuredWidth();
                if (i7 != 0) {
                    measuredWidth = nm9.v(5.0f, i7, measuredWidth);
                }
                if (i7 > 0 && measuredWidth > width) {
                    break;
                }
                i5++;
                i7 = measuredWidth;
            }
            int width2 = (getWidth() - i7) / 2;
            for (int i8 = i6; i8 < i5; i8++) {
                View childAt = getChildAt(ue6.a0 ? ((i6 + i5) - 1) - i8 : i8);
                childAt.layout(width2, M, childAt.getMeasuredWidth() + width2, gl.M(28.0f) + M);
                width2 = nm9.v(5.0f, childAt.getMeasuredWidth(), width2);
            }
            M += gl.M(34.0f);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = size - gl.M(28.0f);
        this.b.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
        int M2 = gl.M(36.0f);
        int i3 = 0;
        for (int i4 = 1; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            childAt.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(28.0f), TLObject.FLAG_30));
            if (i3 > 0 && childAt.getMeasuredWidth() + i3 > M) {
                M2 = gl.M(34.0f) + M2;
                i3 = 0;
            }
            i3 = nm9.v(5.0f, childAt.getMeasuredWidth(), i3);
        }
        setMeasuredDimension(size, gl.M(13.0f) + M2 + (getChildCount() > 1 ? gl.M(28.0f) : 0));
    }
}
