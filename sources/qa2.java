// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class qa2 extends lqb {
    public final /* synthetic */ wa2 E;
    public ValueAnimator x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qa2(wa2 wa2Var, Context context, ysb ysbVar) {
        super(12, ysbVar, context);
        this.E = wa2Var;
        this.y = -1;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.y != -1) {
            wa2 wa2Var = this.E;
            if (wa2Var.n != null) {
                ArrayList arrayList = new ArrayList();
                boolean z2 = false;
                for (int i5 = 0; i5 < wa2Var.n.getChildCount(); i5++) {
                    View childAt = wa2Var.n.getChildAt(i5);
                    if (z2) {
                        arrayList.add(childAt);
                    } else if (childAt == this) {
                        z2 = true;
                    }
                }
                float height = this.y - getHeight();
                ValueAnimator valueAnimator = this.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.x = ofFloat;
                ofFloat.addUpdateListener(new en1(arrayList, height, (byte) 4));
                this.x.setInterpolator(q53.h);
                this.x.setDuration(350L);
                this.x.start();
            }
        }
        this.y = getHeight();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, lqb, qa2] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.text.SpannableStringBuilder] */
    @Override // lqb
    public final void setText(CharSequence charSequence) {
        ysb ysbVar;
        if (charSequence != 0) {
            charSequence = gl.T2(charSequence.toString());
            int indexOf = charSequence.toString().indexOf(10);
            wa2 wa2Var = this.E;
            if (indexOf >= 0) {
                charSequence.replace(indexOf, indexOf + 1, " ");
                int i = ctb.p7;
                ysbVar = ((e) wa2Var).resourceProvider;
                charSequence.setSpan(new hq4(i, ysbVar), 0, indexOf, 33);
            }
            cdc[] cdcVarArr = (cdc[]) charSequence.getSpans(0, charSequence.length(), cdc.class);
            l7 l7Var = wa2Var.b;
            String obj = (l7Var == null || l7Var.getText() == null) ? "" : wa2Var.b.getText().toString();
            for (int i2 = 0; i2 < cdcVarArr.length; i2++) {
                charSequence.setSpan(new r1((Object) this, (Object) obj, (byte) 4), charSequence.getSpanStart(cdcVarArr[i2]), charSequence.getSpanEnd(cdcVarArr[i2]), 33);
                charSequence.removeSpan(cdcVarArr[i2]);
            }
        }
        super.setText(charSequence);
    }
}
