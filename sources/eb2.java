// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class eb2 extends grb {
    public final /* synthetic */ kb2 E;
    public ValueAnimator x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb2(kb2 kb2Var, Context context, stb stbVar) {
        super(12, stbVar, context);
        this.E = kb2Var;
        this.y = -1;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.y != -1) {
            kb2 kb2Var = this.E;
            if (kb2Var.n != null) {
                ArrayList arrayList = new ArrayList();
                boolean z2 = false;
                for (int i5 = 0; i5 < kb2Var.n.getChildCount(); i5++) {
                    View childAt = kb2Var.n.getChildAt(i5);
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
                ofFloat.addUpdateListener(new sn1(arrayList, height, (byte) 4));
                this.x.setInterpolator(k63.h);
                this.x.setDuration(350L);
                this.x.start();
            }
        }
        this.y = getHeight();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [eb2, grb, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.text.SpannableStringBuilder] */
    @Override // grb
    public final void setText(CharSequence charSequence) {
        stb stbVar;
        if (charSequence != 0) {
            charSequence = pl.U2(charSequence.toString());
            int indexOf = charSequence.toString().indexOf(10);
            kb2 kb2Var = this.E;
            if (indexOf >= 0) {
                charSequence.replace(indexOf, indexOf + 1, " ");
                int i = wtb.p7;
                stbVar = ((e) kb2Var).resourceProvider;
                charSequence.setSpan(new br4(i, stbVar), 0, indexOf, 33);
            }
            zdc[] zdcVarArr = (zdc[]) charSequence.getSpans(0, charSequence.length(), zdc.class);
            l7 l7Var = kb2Var.b;
            String obj = (l7Var == null || l7Var.getText() == null) ? "" : kb2Var.b.getText().toString();
            for (int i2 = 0; i2 < zdcVarArr.length; i2++) {
                charSequence.setSpan(new r1((Object) this, (Object) obj, (byte) 4), charSequence.getSpanStart(zdcVarArr[i2]), charSequence.getSpanEnd(zdcVarArr[i2]), 33);
                charSequence.removeSpan(zdcVarArr[i2]);
            }
        }
        super.setText(charSequence);
    }
}
