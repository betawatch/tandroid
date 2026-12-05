// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class db2 extends tsb {
    public final /* synthetic */ jb2 E;
    public ValueAnimator x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db2(jb2 jb2Var, Context context, hvb hvbVar) {
        super(12, hvbVar, context);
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
    /* JADX WARN: Type inference failed for: r7v0, types: [db2, java.lang.Object, tsb] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.text.SpannableStringBuilder] */
    @Override // tsb
    public final void setText(CharSequence charSequence) {
        hvb hvbVar;
        if (charSequence != 0) {
            charSequence = pl.U2(charSequence.toString());
            int indexOf = charSequence.toString().indexOf(10);
            jb2 jb2Var = this.E;
            if (indexOf >= 0) {
                charSequence.replace(indexOf, indexOf + 1, " ");
                int i = lvb.p7;
                hvbVar = ((e) jb2Var).resourceProvider;
                charSequence.setSpan(new jr4(i, hvbVar), 0, indexOf, 33);
            }
            ofc[] ofcVarArr = (ofc[]) charSequence.getSpans(0, charSequence.length(), ofc.class);
            m7 m7Var = jb2Var.b;
            String obj = (m7Var == null || m7Var.getText() == null) ? "" : jb2Var.b.getText().toString();
            for (int i2 = 0; i2 < ofcVarArr.length; i2++) {
                charSequence.setSpan(new r1((Object) this, (Object) obj, (byte) 4), charSequence.getSpanStart(ofcVarArr[i2]), charSequence.getSpanEnd(ofcVarArr[i2]), 33);
                charSequence.removeSpan(ofcVarArr[i2]);
            }
        }
        super.setText(charSequence);
    }
}
