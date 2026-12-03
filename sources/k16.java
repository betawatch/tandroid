// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class k16 extends FrameLayout implements ptb {
    public final ura a;
    public final hd0 b;
    public boolean c;
    public int d;
    public final /* synthetic */ l16 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k16(l16 l16Var, Context context) {
        super(context);
        this.e = l16Var;
        int i = wtb.i6;
        this.d = wtb.w0(null, i, false);
        ura uraVar = new ura(context);
        this.a = uraVar;
        uraVar.setTextSize(16);
        uraVar.setEllipsizeByGradient(true);
        uraVar.setRightPadding(pl.M(68.0f));
        uub.W(uraVar, wtb.j5, null);
        addView(uraVar, sye.d(0, -2.0f, 19, 19.0f, 0.0f, 19.0f, 0.0f));
        hd0 hd0Var = new hd0(context, false);
        this.b = hd0Var;
        hd0Var.a.a = true;
        hd0Var.setStyle(11);
        hd0Var.setAvatarsTextSize(pl.M(22.0f));
        addView(hd0Var, sye.d(56, -1.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        setBackground(wtb.Y(wtb.w0(null, i, false), 0, 4));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), TLObject.FLAG_30);
        }
        this.c = true;
        ura uraVar = this.a;
        uraVar.setVisibility(8);
        super.onMeasure(i, i2);
        uraVar.setVisibility(0);
        uraVar.getLayoutParams().width = getMeasuredWidth();
        this.c = false;
        this.e.g();
        super.onMeasure(i, i2);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.c) {
            return;
        }
        super.requestLayout();
    }

    @Override // ptb
    public final void updateColors() {
        try {
            int w0 = wtb.w0(null, wtb.i6, false);
            if (w0 != this.d) {
                this.d = w0;
                wtb.F1(getBackground(), w0, true);
                invalidate();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
