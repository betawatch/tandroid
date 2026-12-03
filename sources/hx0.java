// default package

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class hx0 implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        byte b = this.a;
        Object[] objArr = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                view.removeOnLayoutChangeListener(this);
                vx0 vx0Var = (vx0) obj;
                wq0 wq0Var = vx0Var.o0;
                mx0 mx0Var = vx0Var.x;
                mx0Var.setSwipeOffsetY(mx0Var.getHeight());
                vx0Var.f.setAlpha(1.0f);
                if (vx0Var.I0 != Float.MAX_VALUE) {
                    mx0Var.setSwipeOffsetAnimationDisallowed(true);
                    mx0Var.setOffsetY(vx0Var.I0);
                    mx0Var.setSwipeOffsetAnimationDisallowed(false);
                }
                vx0Var.E.l(true, true);
                co coVar = new co((int[]) null);
                coVar.d();
                if (vx0Var.H0 || vx0Var.p()) {
                    mx0Var.e(mx0Var.getTopActionBarOffsetY() + (-mx0Var.getOffsetY()), false, new ts0(coVar, (byte) 5));
                } else {
                    nva nvaVar = new nva((Object) mx0Var, (on4) r32.c0, 0.0f);
                    ova ovaVar = new ova(0.0f);
                    ovaVar.a(0.75f);
                    ovaVar.b(500.0f);
                    nvaVar.m = ovaVar;
                    nvaVar.a(new gx0(coVar, objArr == true ? 1 : 0));
                    nvaVar.h();
                }
                mx0Var.L = true;
                if (vx0Var.f0 && wq0Var != null) {
                    wq0Var.setAlpha(0.0f);
                    wq0Var.animate().alpha(1.0f).setDuration(220L).start();
                    break;
                }
                break;
            case 1:
                ((f51) obj).m0();
                break;
            default:
                SearchView searchView = (SearchView) obj;
                SearchView.SearchAutoComplete searchAutoComplete = searchView.G;
                View view2 = searchView.O;
                if (view2.getWidth() > 1) {
                    Resources resources = searchView.getContext().getResources();
                    int paddingLeft = searchView.I.getPaddingLeft();
                    Rect rect = new Rect();
                    boolean a = hpc.a(searchView);
                    int dimensionPixelSize = searchView.g0 ? resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_icon_width) + resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_text_padding_left) : 0;
                    searchAutoComplete.getDropDownBackground().getPadding(rect);
                    int i9 = rect.left;
                    searchAutoComplete.setDropDownHorizontalOffset(a ? -i9 : paddingLeft - (i9 + dimensionPixelSize));
                    searchAutoComplete.setDropDownWidth((((view2.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
                    break;
                }
                break;
        }
    }
}
