// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ob2 extends mvb {
    public final /* synthetic */ ub2 E;
    public ValueAnimator x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ob2(ub2 ub2Var, Context context, yxb yxbVar) {
        super(12, yxbVar, context);
        this.E = ub2Var;
        this.y = -1;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.y != -1) {
            ub2 ub2Var = this.E;
            if (ub2Var.n != null) {
                ArrayList arrayList = new ArrayList();
                boolean z2 = false;
                for (int i5 = 0; i5 < ub2Var.n.getChildCount(); i5++) {
                    View childAt = ub2Var.n.getChildAt(i5);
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
                ofFloat.addUpdateListener(new yn1(arrayList, height, (byte) 4));
                this.x.setInterpolator(f73.h);
                this.x.setDuration(350L);
                this.x.start();
            }
        }
        this.y = getHeight();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, mvb, ob2] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.text.SpannableStringBuilder] */
    @Override // mvb
    public final void setText(CharSequence charSequence) {
        yxb yxbVar;
        if (charSequence != 0) {
            charSequence = bm.V2(charSequence.toString());
            int indexOf = charSequence.toString().indexOf(10);
            ub2 ub2Var = this.E;
            if (indexOf >= 0) {
                charSequence.replace(indexOf, indexOf + 1, " ");
                int i = cyb.j7;
                yxbVar = ((e) ub2Var).resourceProvider;
                charSequence.setSpan(new es4(i, yxbVar), 0, indexOf, 33);
            }
            dic[] dicVarArr = (dic[]) charSequence.getSpans(0, charSequence.length(), dic.class);
            n7 n7Var = ub2Var.b;
            String obj = (n7Var == null || n7Var.getText() == null) ? "" : ub2Var.b.getText().toString();
            for (int i2 = 0; i2 < dicVarArr.length; i2++) {
                charSequence.setSpan(new r1((Object) this, (Object) obj, (byte) 4), charSequence.getSpanStart(dicVarArr[i2]), charSequence.getSpanEnd(dicVarArr[i2]), 33);
                charSequence.removeSpan(dicVarArr[i2]);
            }
        }
        super.setText(charSequence);
    }
}
