// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rc2 extends r3c {
    public final /* synthetic */ xc2 H;
    public ValueAnimator x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rc2(xc2 xc2Var, Context context, f6c f6cVar) {
        super(12, f6cVar, context);
        this.H = xc2Var;
        this.y = -1;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.y != -1) {
            xc2 xc2Var = this.H;
            if (xc2Var.n != null) {
                ArrayList arrayList = new ArrayList();
                boolean z2 = false;
                for (int i5 = 0; i5 < xc2Var.n.getChildCount(); i5++) {
                    View childAt = xc2Var.n.getChildAt(i5);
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
                ofFloat.addUpdateListener(new to1(arrayList, height, (byte) 4));
                this.x.setInterpolator(i83.h);
                this.x.setDuration(350L);
                this.x.start();
            }
        }
        this.y = getHeight();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, r3c, rc2] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.text.SpannableStringBuilder] */
    @Override // r3c
    public final void setText(CharSequence charSequence) {
        f6c f6cVar;
        if (charSequence != 0) {
            charSequence = cm.V2(charSequence.toString());
            int indexOf = charSequence.toString().indexOf(10);
            xc2 xc2Var = this.H;
            if (indexOf >= 0) {
                charSequence.replace(indexOf, indexOf + 1, " ");
                int i = j6c.j7;
                f6cVar = ((e) xc2Var).resourceProvider;
                charSequence.setSpan(new bw4(i, f6cVar), 0, indexOf, 33);
            }
            wqc[] wqcVarArr = (wqc[]) charSequence.getSpans(0, charSequence.length(), wqc.class);
            n7 n7Var = xc2Var.b;
            String obj = (n7Var == null || n7Var.getText() == null) ? "" : xc2Var.b.getText().toString();
            for (int i2 = 0; i2 < wqcVarArr.length; i2++) {
                charSequence.setSpan(new q1((Object) this, (Object) obj, (byte) 4), charSequence.getSpanStart(wqcVarArr[i2]), charSequence.getSpanEnd(wqcVarArr[i2]), 33);
                charSequence.removeSpan(wqcVarArr[i2]);
            }
        }
        super.setText(charSequence);
    }
}
