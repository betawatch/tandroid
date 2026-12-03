// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class db2 extends frb {
    public final /* synthetic */ jb2 E;
    public ValueAnimator x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db2(jb2 jb2Var, Context context, rtb rtbVar) {
        super(12, rtbVar, context);
        this.E = jb2Var;
        this.y = -1;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.y != -1) {
            jb2 jb2Var = this.E;
            if (jb2Var.n != null) {
                ArrayList arrayList = new ArrayList();
                boolean z2 = false;
                for (int i5 = 0; i5 < jb2Var.n.getChildCount(); i5++) {
                    View childAt = jb2Var.n.getChildAt(i5);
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
                ofFloat.addUpdateListener(new rn1(arrayList, height, (byte) 4));
                this.x.setInterpolator(j63.h);
                this.x.setDuration(350L);
                this.x.start();
            }
        }
        this.y = getHeight();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [db2, frb, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.text.SpannableStringBuilder] */
    @Override // frb
    public final void setText(CharSequence charSequence) {
        rtb rtbVar;
        if (charSequence != 0) {
            charSequence = ol.T2(charSequence.toString());
            int indexOf = charSequence.toString().indexOf(10);
            jb2 jb2Var = this.E;
            if (indexOf >= 0) {
                charSequence.replace(indexOf, indexOf + 1, " ");
                int i = wtb.p7;
                rtbVar = ((e) jb2Var).resourceProvider;
                charSequence.setSpan(new zq4(i, rtbVar), 0, indexOf, 33);
            }
            ydc[] ydcVarArr = (ydc[]) charSequence.getSpans(0, charSequence.length(), ydc.class);
            l7 l7Var = jb2Var.b;
            String obj = (l7Var == null || l7Var.getText() == null) ? "" : jb2Var.b.getText().toString();
            for (int i2 = 0; i2 < ydcVarArr.length; i2++) {
                charSequence.setSpan(new r1((Object) this, (Object) obj, (byte) 4), charSequence.getSpanStart(ydcVarArr[i2]), charSequence.getSpanEnd(ydcVarArr[i2]), 33);
                charSequence.removeSpan(ydcVarArr[i2]);
            }
        }
        super.setText(charSequence);
    }
}
