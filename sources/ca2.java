// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ca2 extends hse {
    public final /* synthetic */ ga2 H;
    public ValueAnimator x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca2(ga2 ga2Var, Context context, wue wueVar) {
        super(12, wueVar, context);
        this.H = ga2Var;
        this.y = -1;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.y != -1) {
            ga2 ga2Var = this.H;
            if (ga2Var.n != null) {
                ArrayList arrayList = new ArrayList();
                boolean z2 = false;
                for (int i5 = 0; i5 < ga2Var.n.getChildCount(); i5++) {
                    View childAt = ga2Var.n.getChildAt(i5);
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
                ofFloat.addUpdateListener(new gn1(arrayList, height, (byte) 4));
                this.x.setInterpolator(t43.h);
                this.x.setDuration(350L);
                this.x.start();
            }
        }
        this.y = getHeight();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [ca2, hse, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.text.SpannableStringBuilder] */
    @Override // hse
    public final void setText(CharSequence charSequence) {
        wue wueVar;
        if (charSequence != 0) {
            charSequence = pm.X2(charSequence.toString());
            int indexOf = charSequence.toString().indexOf(10);
            ga2 ga2Var = this.H;
            if (indexOf >= 0) {
                charSequence.replace(indexOf, indexOf + 1, " ");
                int i = ave.j7;
                wueVar = ((e) ga2Var).resourceProvider;
                charSequence.setSpan(new nq4(i, wueVar), 0, indexOf, 33);
            }
            xef[] xefVarArr = (xef[]) charSequence.getSpans(0, charSequence.length(), xef.class);
            n7 n7Var = ga2Var.b;
            String obj = (n7Var == null || n7Var.getText() == null) ? "" : ga2Var.b.getText().toString();
            for (int i2 = 0; i2 < xefVarArr.length; i2++) {
                charSequence.setSpan(new q1((Object) this, (Object) obj, (byte) 4), charSequence.getSpanStart(xefVarArr[i2]), charSequence.getSpanEnd(xefVarArr[i2]), 33);
                charSequence.removeSpan(xefVarArr[i2]);
            }
        }
        super.setText(charSequence);
    }
}
