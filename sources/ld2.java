// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ld2 extends xod {
    public final /* synthetic */ qd2 H;
    public ValueAnimator x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld2(qd2 qd2Var, Context context, krd krdVar) {
        super(12, krdVar, context);
        this.H = qd2Var;
        this.y = -1;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.y != -1) {
            qd2 qd2Var = this.H;
            if (qd2Var.n != null) {
                ArrayList arrayList = new ArrayList();
                boolean z2 = false;
                for (int i5 = 0; i5 < qd2Var.n.getChildCount(); i5++) {
                    View childAt = qd2Var.n.getChildAt(i5);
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
                ofFloat.addUpdateListener(new lp1(arrayList, height, (byte) 4));
                this.x.setInterpolator(d93.h);
                this.x.setDuration(350L);
                this.x.start();
            }
        }
        this.y = getHeight();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, ld2, xod] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.text.SpannableStringBuilder] */
    @Override // xod
    public final void setText(CharSequence charSequence) {
        krd krdVar;
        if (charSequence != 0) {
            charSequence = an.X2(charSequence.toString());
            int indexOf = charSequence.toString().indexOf(10);
            qd2 qd2Var = this.H;
            if (indexOf >= 0) {
                charSequence.replace(indexOf, indexOf + 1, " ");
                int i = ord.j7;
                krdVar = ((e) qd2Var).resourceProvider;
                charSequence.setSpan(new zw4(i, krdVar), 0, indexOf, 33);
            }
            ice[] iceVarArr = (ice[]) charSequence.getSpans(0, charSequence.length(), ice.class);
            n7 n7Var = qd2Var.b;
            String obj = (n7Var == null || n7Var.getText() == null) ? "" : qd2Var.b.getText().toString();
            for (int i2 = 0; i2 < iceVarArr.length; i2++) {
                charSequence.setSpan(new q1((Object) this, (Object) obj, (byte) 4), charSequence.getSpanStart(iceVarArr[i2]), charSequence.getSpanEnd(iceVarArr[i2]), 33);
                charSequence.removeSpan(iceVarArr[i2]);
            }
        }
        super.setText(charSequence);
    }
}
