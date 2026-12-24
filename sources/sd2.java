// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class sd2 extends s5c {
    public final /* synthetic */ yd2 H;
    public ValueAnimator x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd2(yd2 yd2Var, Context context, h8c h8cVar) {
        super(12, h8cVar, context);
        this.H = yd2Var;
        this.y = -1;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.y != -1) {
            yd2 yd2Var = this.H;
            if (yd2Var.n != null) {
                ArrayList arrayList = new ArrayList();
                boolean z2 = false;
                for (int i5 = 0; i5 < yd2Var.n.getChildCount(); i5++) {
                    View childAt = yd2Var.n.getChildAt(i5);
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
                ofFloat.addUpdateListener(new rp1(arrayList, height, (byte) 4));
                this.x.setInterpolator(m93.h);
                this.x.setDuration(350L);
                this.x.start();
            }
        }
        this.y = getHeight();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, s5c, sd2] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.text.SpannableStringBuilder] */
    @Override // s5c
    public final void setText(CharSequence charSequence) {
        h8c h8cVar;
        if (charSequence != 0) {
            charSequence = cn.W2(charSequence.toString());
            int indexOf = charSequence.toString().indexOf(10);
            yd2 yd2Var = this.H;
            if (indexOf >= 0) {
                charSequence.replace(indexOf, indexOf + 1, " ");
                int i = l8c.j7;
                h8cVar = ((e) yd2Var).resourceProvider;
                charSequence.setSpan(new fx4(i, h8cVar), 0, indexOf, 33);
            }
            etc[] etcVarArr = (etc[]) charSequence.getSpans(0, charSequence.length(), etc.class);
            n7 n7Var = yd2Var.b;
            String obj = (n7Var == null || n7Var.getText() == null) ? "" : yd2Var.b.getText().toString();
            for (int i2 = 0; i2 < etcVarArr.length; i2++) {
                charSequence.setSpan(new q1((Object) this, (Object) obj, (byte) 4), charSequence.getSpanStart(etcVarArr[i2]), charSequence.getSpanEnd(etcVarArr[i2]), 33);
                charSequence.removeSpan(etcVarArr[i2]);
            }
        }
        super.setText(charSequence);
    }
}
