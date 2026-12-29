// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jb2 extends fje {
    public final /* synthetic */ ob2 H;
    public ValueAnimator x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jb2(ob2 ob2Var, Context context, ule uleVar) {
        super(12, uleVar, context);
        this.H = ob2Var;
        this.y = -1;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.y != -1) {
            ob2 ob2Var = this.H;
            if (ob2Var.n != null) {
                ArrayList arrayList = new ArrayList();
                boolean z2 = false;
                for (int i5 = 0; i5 < ob2Var.n.getChildCount(); i5++) {
                    View childAt = ob2Var.n.getChildAt(i5);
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
                ofFloat.addUpdateListener(new bo1(arrayList, height, (byte) 4));
                this.x.setInterpolator(i63.h);
                this.x.setDuration(350L);
                this.x.start();
            }
        }
        this.y = getHeight();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [fje, java.lang.Object, jb2] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.text.SpannableStringBuilder] */
    @Override // fje
    public final void setText(CharSequence charSequence) {
        ule uleVar;
        if (charSequence != 0) {
            charSequence = nm.X2(charSequence.toString());
            int indexOf = charSequence.toString().indexOf(10);
            ob2 ob2Var = this.H;
            if (indexOf >= 0) {
                charSequence.replace(indexOf, indexOf + 1, " ");
                int i = yle.j7;
                uleVar = ((e) ob2Var).resourceProvider;
                charSequence.setSpan(new bt4(i, uleVar), 0, indexOf, 33);
            }
            s6f[] s6fVarArr = (s6f[]) charSequence.getSpans(0, charSequence.length(), s6f.class);
            l7 l7Var = ob2Var.b;
            String obj = (l7Var == null || l7Var.getText() == null) ? "" : ob2Var.b.getText().toString();
            for (int i2 = 0; i2 < s6fVarArr.length; i2++) {
                charSequence.setSpan(new q1((Object) this, (Object) obj, (byte) 4), charSequence.getSpanStart(s6fVarArr[i2]), charSequence.getSpanEnd(s6fVarArr[i2]), 33);
                charSequence.removeSpan(s6fVarArr[i2]);
            }
        }
        super.setText(charSequence);
    }
}
