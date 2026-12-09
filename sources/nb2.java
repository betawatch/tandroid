// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class nb2 extends wtb {
    public final /* synthetic */ tb2 E;
    public ValueAnimator x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb2(tb2 tb2Var, Context context, iwb iwbVar) {
        super(12, iwbVar, context);
        this.E = tb2Var;
        this.y = -1;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.y != -1) {
            tb2 tb2Var = this.E;
            if (tb2Var.n != null) {
                ArrayList arrayList = new ArrayList();
                boolean z2 = false;
                for (int i5 = 0; i5 < tb2Var.n.getChildCount(); i5++) {
                    View childAt = tb2Var.n.getChildAt(i5);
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
                ofFloat.addUpdateListener(new co1(arrayList, height, (byte) 4));
                this.x.setInterpolator(t63.h);
                this.x.setDuration(350L);
                this.x.start();
            }
        }
        this.y = getHeight();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, nb2, wtb] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.text.SpannableStringBuilder] */
    @Override // wtb
    public final void setText(CharSequence charSequence) {
        iwb iwbVar;
        if (charSequence != 0) {
            charSequence = bm.V2(charSequence.toString());
            int indexOf = charSequence.toString().indexOf(10);
            tb2 tb2Var = this.E;
            if (indexOf >= 0) {
                charSequence.replace(indexOf, indexOf + 1, " ");
                int i = nwb.p7;
                iwbVar = ((e) tb2Var).resourceProvider;
                charSequence.setSpan(new rr4(i, iwbVar), 0, indexOf, 33);
            }
            pgc[] pgcVarArr = (pgc[]) charSequence.getSpans(0, charSequence.length(), pgc.class);
            n7 n7Var = tb2Var.b;
            String obj = (n7Var == null || n7Var.getText() == null) ? "" : tb2Var.b.getText().toString();
            for (int i2 = 0; i2 < pgcVarArr.length; i2++) {
                charSequence.setSpan(new r1((Object) this, (Object) obj, (byte) 4), charSequence.getSpanStart(pgcVarArr[i2]), charSequence.getSpanEnd(pgcVarArr[i2]), 33);
                charSequence.removeSpan(pgcVarArr[i2]);
            }
        }
        super.setText(charSequence);
    }
}
