// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class qa2 extends nqb {
    public final /* synthetic */ wa2 E;
    public ValueAnimator x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qa2(wa2 wa2Var, Context context, atb atbVar) {
        super(12, atbVar, context);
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
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, nqb, qa2] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.text.SpannableStringBuilder] */
    @Override // nqb
    public final void setText(CharSequence charSequence) {
        atb atbVar;
        if (charSequence != 0) {
            charSequence = gl.T2(charSequence.toString());
            int indexOf = charSequence.toString().indexOf(10);
            wa2 wa2Var = this.E;
            if (indexOf >= 0) {
                charSequence.replace(indexOf, indexOf + 1, " ");
                int i = etb.p7;
                atbVar = ((e) wa2Var).resourceProvider;
                charSequence.setSpan(new gq4(i, atbVar), 0, indexOf, 33);
            }
            edc[] edcVarArr = (edc[]) charSequence.getSpans(0, charSequence.length(), edc.class);
            l7 l7Var = wa2Var.b;
            String obj = (l7Var == null || l7Var.getText() == null) ? "" : wa2Var.b.getText().toString();
            for (int i2 = 0; i2 < edcVarArr.length; i2++) {
                charSequence.setSpan(new r1((Object) this, (Object) obj, (byte) 4), charSequence.getSpanStart(edcVarArr[i2]), charSequence.getSpanEnd(edcVarArr[i2]), 33);
                charSequence.removeSpan(edcVarArr[i2]);
            }
        }
        super.setText(charSequence);
    }
}
