// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ib2 extends atb {
    public final /* synthetic */ ob2 E;
    public ValueAnimator x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib2(ob2 ob2Var, Context context, nvb nvbVar) {
        super(12, nvbVar, context);
        this.E = ob2Var;
        this.y = -1;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.y != -1) {
            ob2 ob2Var = this.E;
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
                ofFloat.addUpdateListener(new xn1(arrayList, height, (byte) 4));
                this.x.setInterpolator(n63.h);
                this.x.setDuration(350L);
                this.x.start();
            }
        }
        this.y = getHeight();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [atb, ib2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.text.SpannableStringBuilder] */
    @Override // atb
    public final void setText(CharSequence charSequence) {
        nvb nvbVar;
        if (charSequence != 0) {
            charSequence = ul.U2(charSequence.toString());
            int indexOf = charSequence.toString().indexOf(10);
            ob2 ob2Var = this.E;
            if (indexOf >= 0) {
                charSequence.replace(indexOf, indexOf + 1, " ");
                int i = svb.p7;
                nvbVar = ((e) ob2Var).resourceProvider;
                charSequence.setSpan(new lr4(i, nvbVar), 0, indexOf, 33);
            }
            vfc[] vfcVarArr = (vfc[]) charSequence.getSpans(0, charSequence.length(), vfc.class);
            n7 n7Var = ob2Var.b;
            String obj = (n7Var == null || n7Var.getText() == null) ? "" : ob2Var.b.getText().toString();
            for (int i2 = 0; i2 < vfcVarArr.length; i2++) {
                charSequence.setSpan(new r1((Object) this, (Object) obj, (byte) 4), charSequence.getSpanStart(vfcVarArr[i2]), charSequence.getSpanEnd(vfcVarArr[i2]), 33);
                charSequence.removeSpan(vfcVarArr[i2]);
            }
        }
        super.setText(charSequence);
    }
}
