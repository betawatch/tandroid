// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class sa2 extends job {
    public final /* synthetic */ ya2 E;
    public ValueAnimator x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa2(ya2 ya2Var, Context context, wqb wqbVar) {
        super(12, wqbVar, context);
        this.E = ya2Var;
        this.y = -1;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.y != -1) {
            ya2 ya2Var = this.E;
            if (ya2Var.n != null) {
                ArrayList arrayList = new ArrayList();
                boolean z2 = false;
                for (int i5 = 0; i5 < ya2Var.n.getChildCount(); i5++) {
                    View childAt = ya2Var.n.getChildAt(i5);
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
                ofFloat.addUpdateListener(new qn1(arrayList, height, (byte) 4));
                this.x.setInterpolator(r53.h);
                this.x.setDuration(350L);
                this.x.start();
            }
        }
        this.y = getHeight();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, job, sa2] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.text.SpannableStringBuilder] */
    @Override // job
    public final void setText(CharSequence charSequence) {
        wqb wqbVar;
        if (charSequence != 0) {
            charSequence = hm.S2(charSequence.toString());
            int indexOf = charSequence.toString().indexOf(10);
            ya2 ya2Var = this.E;
            if (indexOf >= 0) {
                charSequence.replace(indexOf, indexOf + 1, " ");
                int i = brb.p7;
                wqbVar = ((e) ya2Var).resourceProvider;
                charSequence.setSpan(new kp4(i, wqbVar), 0, indexOf, 33);
            }
            bbc[] bbcVarArr = (bbc[]) charSequence.getSpans(0, charSequence.length(), bbc.class);
            l7 l7Var = ya2Var.b;
            String obj = (l7Var == null || l7Var.getText() == null) ? "" : ya2Var.b.getText().toString();
            for (int i2 = 0; i2 < bbcVarArr.length; i2++) {
                charSequence.setSpan(new r1((Object) this, (Object) obj, (byte) 4), charSequence.getSpanStart(bbcVarArr[i2]), charSequence.getSpanEnd(bbcVarArr[i2]), 33);
                charSequence.removeSpan(bbcVarArr[i2]);
            }
        }
        super.setText(charSequence);
    }
}
