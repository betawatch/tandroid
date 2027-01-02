// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class i92 extends mse {
    public final /* synthetic */ m92 H;
    public ValueAnimator x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i92(m92 m92Var, Context context, ave aveVar) {
        super(12, aveVar, context);
        this.H = m92Var;
        this.y = -1;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.y != -1) {
            m92 m92Var = this.H;
            if (m92Var.n != null) {
                ArrayList arrayList = new ArrayList();
                boolean z2 = false;
                for (int i5 = 0; i5 < m92Var.n.getChildCount(); i5++) {
                    View childAt = m92Var.n.getChildAt(i5);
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
                ofFloat.addUpdateListener(new zm1(arrayList, height, (byte) 4));
                this.x.setInterpolator(q33.h);
                this.x.setDuration(350L);
                this.x.start();
            }
        }
        this.y = getHeight();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [i92, java.lang.Object, mse] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.text.SpannableStringBuilder] */
    @Override // mse
    public final void setText(CharSequence charSequence) {
        ave aveVar;
        if (charSequence != 0) {
            charSequence = pm.X2(charSequence.toString());
            int indexOf = charSequence.toString().indexOf(10);
            m92 m92Var = this.H;
            if (indexOf >= 0) {
                charSequence.replace(indexOf, indexOf + 1, " ");
                int i = eve.j7;
                aveVar = ((e) m92Var).resourceProvider;
                charSequence.setSpan(new to4(i, aveVar), 0, indexOf, 33);
            }
            wef[] wefVarArr = (wef[]) charSequence.getSpans(0, charSequence.length(), wef.class);
            n7 n7Var = m92Var.b;
            String obj = (n7Var == null || n7Var.getText() == null) ? "" : m92Var.b.getText().toString();
            for (int i2 = 0; i2 < wefVarArr.length; i2++) {
                charSequence.setSpan(new q1((Object) this, (Object) obj, (byte) 4), charSequence.getSpanStart(wefVarArr[i2]), charSequence.getSpanEnd(wefVarArr[i2]), 33);
                charSequence.removeSpan(wefVarArr[i2]);
            }
        }
        super.setText(charSequence);
    }
}
