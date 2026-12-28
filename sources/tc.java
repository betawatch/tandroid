// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class tc extends ViewGroup {
    public final TextView a;
    public final TextView b;
    public boolean c;
    public final /* synthetic */ uc d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tc(uc ucVar, Context context) {
        super(context);
        this.d = ucVar;
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(nm.o());
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(16);
        addView(textView);
        TextView textView2 = new TextView(context);
        this.b = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setSingleLine();
        textView2.setGravity(16);
        addView(textView2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M = nm.M(10.0f);
        int M2 = nm.M(6.83f);
        int i5 = i4 - i2;
        int i6 = i3 - i;
        boolean z2 = ki6.a0;
        TextView textView = this.a;
        int measuredWidth = textView.getMeasuredWidth();
        int i7 = z2 ? (i6 - M) - measuredWidth : M;
        int measuredHeight = textView.getMeasuredHeight();
        int i8 = (i5 - measuredHeight) / 2;
        textView.layout(i7, i8, textView.getMeasuredWidth() + i7, measuredHeight + i8);
        int i9 = measuredWidth + M2 + M;
        TextView textView2 = this.b;
        if (textView2.getVisibility() != 8) {
            if (!this.c) {
                textView2.layout(0, 0, 0, 0);
                return;
            }
            int measuredWidth2 = textView2.getMeasuredWidth();
            if (z2) {
                i9 = (i6 - i9) - measuredWidth2;
            }
            int measuredHeight2 = textView2.getMeasuredHeight();
            int i10 = (i5 - measuredHeight2) / 2;
            textView2.layout(i9, i10, textView2.getMeasuredWidth() + i9, measuredHeight2 + i10);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        int M = nm.M(10.0f);
        int M2 = nm.M(6.83f);
        int i3 = M << 1;
        int min = Math.min(this.d.e, View.MeasureSpec.getSize(i)) - i3;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        this.c = false;
        TextView textView = this.b;
        int visibility = textView.getVisibility();
        TextView textView2 = this.a;
        if (visibility != 8) {
            textView2.measure(0, makeMeasureSpec);
            textView.measure(0, makeMeasureSpec);
            boolean z = textView.getMeasuredWidth() + (textView2.getMeasuredWidth() + M2) <= min;
            this.c = z;
            if (z) {
                min -= textView.getMeasuredWidth() + M2;
                i3 += textView.getMeasuredWidth() + M2;
            } else {
                textView.measure(TLObject.FLAG_30, makeMeasureSpec);
            }
        }
        textView2.measure(View.MeasureSpec.makeMeasureSpec(Math.max(nm.M(48.0f), min), TLObject.FLAG_31), makeMeasureSpec);
        setMeasuredDimension(textView2.getMeasuredWidth() + i3, size);
    }
}
