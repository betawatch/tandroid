// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kd2 extends ond {
    public final /* synthetic */ pd2 H;
    public ValueAnimator x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd2(pd2 pd2Var, Context context, bqd bqdVar) {
        super(12, bqdVar, context);
        this.H = pd2Var;
        this.y = -1;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.y != -1) {
            pd2 pd2Var = this.H;
            if (pd2Var.n != null) {
                ArrayList arrayList = new ArrayList();
                boolean z2 = false;
                for (int i5 = 0; i5 < pd2Var.n.getChildCount(); i5++) {
                    View childAt = pd2Var.n.getChildAt(i5);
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
                ofFloat.addUpdateListener(new kp1(arrayList, height, (byte) 4));
                this.x.setInterpolator(c93.h);
                this.x.setDuration(350L);
                this.x.start();
            }
        }
        this.y = getHeight();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, kd2, ond] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.text.SpannableStringBuilder] */
    @Override // ond
    public final void setText(CharSequence charSequence) {
        bqd bqdVar;
        if (charSequence != 0) {
            charSequence = an.X2(charSequence.toString());
            int indexOf = charSequence.toString().indexOf(10);
            pd2 pd2Var = this.H;
            if (indexOf >= 0) {
                charSequence.replace(indexOf, indexOf + 1, " ");
                int i = fqd.j7;
                bqdVar = ((e) pd2Var).resourceProvider;
                charSequence.setSpan(new yw4(i, bqdVar), 0, indexOf, 33);
            }
            wae[] waeVarArr = (wae[]) charSequence.getSpans(0, charSequence.length(), wae.class);
            n7 n7Var = pd2Var.b;
            String obj = (n7Var == null || n7Var.getText() == null) ? "" : pd2Var.b.getText().toString();
            for (int i2 = 0; i2 < waeVarArr.length; i2++) {
                charSequence.setSpan(new q1((Object) this, (Object) obj, (byte) 4), charSequence.getSpanStart(waeVarArr[i2]), charSequence.getSpanEnd(waeVarArr[i2]), 33);
                charSequence.removeSpan(waeVarArr[i2]);
            }
        }
        super.setText(charSequence);
    }
}
