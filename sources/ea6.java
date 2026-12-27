// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ea6 extends FrameLayout implements ypd {
    public final j4b a;
    public final bf0 b;
    public boolean c;
    public int d;
    public final /* synthetic */ fa6 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea6(fa6 fa6Var, Context context) {
        super(context);
        this.e = fa6Var;
        int i = fqd.c6;
        this.d = fqd.v0(null, i, false);
        j4b j4bVar = new j4b(context);
        this.a = j4bVar;
        j4bVar.setTextSize(16);
        j4bVar.setEllipsizeByGradient(true);
        j4bVar.setRightPadding(an.M(68.0f));
        hrd.W(j4bVar, fqd.d5, null);
        addView(j4bVar, hyg.d(0, -2.0f, 19, 19.0f, 0.0f, 19.0f, 0.0f));
        bf0 bf0Var = new bf0(context, false);
        this.b = bf0Var;
        bf0Var.a.a = true;
        bf0Var.setStyle(11);
        bf0Var.setAvatarsTextSize(an.M(22.0f));
        addView(bf0Var, hyg.d(56, -1.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        setBackground(fqd.W(fqd.v0(null, i, false), 0, 4));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), TLObject.FLAG_30);
        }
        this.c = true;
        j4b j4bVar = this.a;
        j4bVar.setVisibility(8);
        super.onMeasure(i, i2);
        j4bVar.setVisibility(0);
        j4bVar.getLayoutParams().width = getMeasuredWidth();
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

    @Override // ypd
    public final void updateColors() {
        try {
            int v0 = fqd.v0(null, fqd.c6, false);
            if (v0 != this.d) {
                this.d = v0;
                fqd.G1(getBackground(), v0, true);
                invalidate();
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
