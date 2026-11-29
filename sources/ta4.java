// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ta4 extends ViewGroup implements kp7 {
    public static final /* synthetic */ int e = 0;
    public final wqb a;
    public final TextView b;
    public final int c;
    public ArrayList d;

    public ta4(int i, wqb wqbVar, Context context) {
        super(context);
        this.a = wqbVar;
        this.c = i;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setText(nd6.M0(2131747957, null));
        textView.setTextSize(13.0f);
        textView.setTypeface(hm.o());
        textView.setIncludeFontPadding(false);
        asb.X(textView, brb.G6, wqbVar);
        addView(textView);
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        for (int i3 = 1; i3 < getChildCount(); i3++) {
            getChildAt(i3).invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7.e().b(this, op7.l4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        op7.e().n(this, op7.l4);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawLine(hm.L(14.0f), getHeight() - 1, getWidth() - hm.L(14.0f), getHeight() - 1, brb.j0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.b.layout(hm.L(14.0f), hm.L(10.0f), getWidth() - hm.L(14.0f), hm.L(24.0f));
        int L = hm.L(14.0f);
        int L2 = hm.L(32.0f);
        for (int i5 = 1; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (L > hm.L(14.0f) && childAt.getMeasuredWidth() + L > getWidth() - hm.L(14.0f)) {
                L = hm.L(14.0f);
                L2 = hm.L(34.0f) + L2;
            }
            int width = nd6.a0 ? (getWidth() - L) - childAt.getMeasuredWidth() : L;
            childAt.layout(width, L2, childAt.getMeasuredWidth() + width, hm.L(28.0f) + L2);
            L = mk9.w(5.0f, childAt.getMeasuredWidth(), L);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int L = size - hm.L(28.0f);
        this.b.measure(View.MeasureSpec.makeMeasureSpec(L, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(14.0f), TLObject.FLAG_30));
        int L2 = hm.L(32.0f);
        int i3 = 0;
        for (int i4 = 1; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            childAt.measure(View.MeasureSpec.makeMeasureSpec(L, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(28.0f), TLObject.FLAG_30));
            if (i3 > 0 && childAt.getMeasuredWidth() + i3 > L) {
                L2 = hm.L(34.0f) + L2;
                i3 = 0;
            }
            i3 = mk9.w(5.0f, childAt.getMeasuredWidth(), i3);
        }
        setMeasuredDimension(size, hm.L(12.0f) + L2 + (getChildCount() > 1 ? hm.L(28.0f) : 0));
    }
}
