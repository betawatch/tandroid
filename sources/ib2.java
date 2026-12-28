// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ib2 extends jge {
    public final /* synthetic */ nb2 H;
    public ValueAnimator x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib2(nb2 nb2Var, Context context, wie wieVar) {
        super(12, wieVar, context);
        this.H = nb2Var;
        this.y = -1;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.y != -1) {
            nb2 nb2Var = this.H;
            if (nb2Var.n != null) {
                ArrayList arrayList = new ArrayList();
                boolean z2 = false;
                for (int i5 = 0; i5 < nb2Var.n.getChildCount(); i5++) {
                    View childAt = nb2Var.n.getChildAt(i5);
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
                ofFloat.addUpdateListener(new ao1(arrayList, height, (byte) 4));
                this.x.setInterpolator(h63.h);
                this.x.setDuration(350L);
                this.x.start();
            }
        }
        this.y = getHeight();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [ib2, java.lang.Object, jge] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.text.SpannableStringBuilder] */
    @Override // jge
    public final void setText(CharSequence charSequence) {
        wie wieVar;
        if (charSequence != 0) {
            charSequence = nm.X2(charSequence.toString());
            int indexOf = charSequence.toString().indexOf(10);
            nb2 nb2Var = this.H;
            if (indexOf >= 0) {
                charSequence.replace(indexOf, indexOf + 1, " ");
                int i = aje.j7;
                wieVar = ((e) nb2Var).resourceProvider;
                charSequence.setSpan(new at4(i, wieVar), 0, indexOf, 33);
            }
            a3f[] a3fVarArr = (a3f[]) charSequence.getSpans(0, charSequence.length(), a3f.class);
            l7 l7Var = nb2Var.b;
            String obj = (l7Var == null || l7Var.getText() == null) ? "" : nb2Var.b.getText().toString();
            for (int i2 = 0; i2 < a3fVarArr.length; i2++) {
                charSequence.setSpan(new q1((Object) this, (Object) obj, (byte) 4), charSequence.getSpanStart(a3fVarArr[i2]), charSequence.getSpanEnd(a3fVarArr[i2]), 33);
                charSequence.removeSpan(a3fVarArr[i2]);
            }
        }
        super.setText(charSequence);
    }
}
