// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class lb2 extends rtb {
    public final /* synthetic */ rb2 E;
    public ValueAnimator x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lb2(rb2 rb2Var, Context context, ewb ewbVar) {
        super(12, ewbVar, context);
        this.E = rb2Var;
        this.y = -1;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.y != -1) {
            rb2 rb2Var = this.E;
            if (rb2Var.n != null) {
                ArrayList arrayList = new ArrayList();
                boolean z2 = false;
                for (int i5 = 0; i5 < rb2Var.n.getChildCount(); i5++) {
                    View childAt = rb2Var.n.getChildAt(i5);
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
                ofFloat.addUpdateListener(new zn1(arrayList, height, (byte) 4));
                this.x.setInterpolator(r63.h);
                this.x.setDuration(350L);
                this.x.start();
            }
        }
        this.y = getHeight();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, lb2, rtb] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.text.SpannableStringBuilder] */
    @Override // rtb
    public final void setText(CharSequence charSequence) {
        ewb ewbVar;
        if (charSequence != 0) {
            charSequence = am.V2(charSequence.toString());
            int indexOf = charSequence.toString().indexOf(10);
            rb2 rb2Var = this.E;
            if (indexOf >= 0) {
                charSequence.replace(indexOf, indexOf + 1, " ");
                int i = jwb.p7;
                ewbVar = ((e) rb2Var).resourceProvider;
                charSequence.setSpan(new pr4(i, ewbVar), 0, indexOf, 33);
            }
            dgc[] dgcVarArr = (dgc[]) charSequence.getSpans(0, charSequence.length(), dgc.class);
            n7 n7Var = rb2Var.b;
            String obj = (n7Var == null || n7Var.getText() == null) ? "" : rb2Var.b.getText().toString();
            for (int i2 = 0; i2 < dgcVarArr.length; i2++) {
                charSequence.setSpan(new r1((Object) this, (Object) obj, (byte) 4), charSequence.getSpanStart(dgcVarArr[i2]), charSequence.getSpanEnd(dgcVarArr[i2]), 33);
                charSequence.removeSpan(dgcVarArr[i2]);
            }
        }
        super.setText(charSequence);
    }
}
