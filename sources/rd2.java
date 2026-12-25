// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class rd2 extends m4c {
    public final /* synthetic */ xd2 H;
    public ValueAnimator x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rd2(xd2 xd2Var, Context context, z6c z6cVar) {
        super(12, z6cVar, context);
        this.H = xd2Var;
        this.y = -1;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.y != -1) {
            xd2 xd2Var = this.H;
            if (xd2Var.n != null) {
                ArrayList arrayList = new ArrayList();
                boolean z2 = false;
                for (int i5 = 0; i5 < xd2Var.n.getChildCount(); i5++) {
                    View childAt = xd2Var.n.getChildAt(i5);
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
                ofFloat.addUpdateListener(new pp1(arrayList, height, (byte) 4));
                this.x.setInterpolator(k93.h);
                this.x.setDuration(350L);
                this.x.start();
            }
        }
        this.y = getHeight();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, m4c, rd2] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.text.SpannableStringBuilder] */
    @Override // m4c
    public final void setText(CharSequence charSequence) {
        z6c z6cVar;
        if (charSequence != 0) {
            charSequence = cn.W2(charSequence.toString());
            int indexOf = charSequence.toString().indexOf(10);
            xd2 xd2Var = this.H;
            if (indexOf >= 0) {
                charSequence.replace(indexOf, indexOf + 1, " ");
                int i = d7c.j7;
                z6cVar = ((e) xd2Var).resourceProvider;
                charSequence.setSpan(new dx4(i, z6cVar), 0, indexOf, 33);
            }
            vrc[] vrcVarArr = (vrc[]) charSequence.getSpans(0, charSequence.length(), vrc.class);
            n7 n7Var = xd2Var.b;
            String obj = (n7Var == null || n7Var.getText() == null) ? "" : xd2Var.b.getText().toString();
            for (int i2 = 0; i2 < vrcVarArr.length; i2++) {
                charSequence.setSpan(new q1((Object) this, (Object) obj, (byte) 4), charSequence.getSpanStart(vrcVarArr[i2]), charSequence.getSpanEnd(vrcVarArr[i2]), 33);
                charSequence.removeSpan(vrcVarArr[i2]);
            }
        }
        super.setText(charSequence);
    }
}
