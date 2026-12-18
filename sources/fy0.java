// default package

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fy0 implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fy0(Object obj, byte b) {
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
                ty0 ty0Var = (ty0) obj;
                xr0 xr0Var = ty0Var.r0;
                ky0 ky0Var = ty0Var.x;
                ky0Var.setSwipeOffsetY(ky0Var.getHeight());
                ty0Var.f.setAlpha(1.0f);
                if (ty0Var.L0 != Float.MAX_VALUE) {
                    ky0Var.setSwipeOffsetAnimationDisallowed(true);
                    ky0Var.setOffsetY(ty0Var.L0);
                    ky0Var.setSwipeOffsetAnimationDisallowed(false);
                }
                ty0Var.H.l(true, true);
                ro roVar = new ro((int[]) null);
                roVar.d();
                if (ty0Var.K0 || ty0Var.p()) {
                    ky0Var.e(ky0Var.getTopActionBarOffsetY() + (-ky0Var.getOffsetY()), false, new rt0(roVar, (byte) 5));
                } else {
                    j7b j7bVar = new j7b((Object) ky0Var, (ls4) w42.f0, 0.0f);
                    k7b k7bVar = new k7b(0.0f);
                    k7bVar.a(0.75f);
                    k7bVar.b(500.0f);
                    j7bVar.m = k7bVar;
                    j7bVar.a(new ey0(roVar, objArr == true ? 1 : 0));
                    j7bVar.h();
                }
                ky0Var.O = true;
                if (ty0Var.i0 && xr0Var != null) {
                    xr0Var.setAlpha(0.0f);
                    xr0Var.animate().alpha(1.0f).setDuration(220L).start();
                    break;
                }
                break;
            case 1:
                ((g61) obj).t0();
                break;
            default:
                SearchView searchView = (SearchView) obj;
                SearchView.SearchAutoComplete searchAutoComplete = searchView.J;
                View view2 = searchView.R;
                if (view2.getWidth() > 1) {
                    Resources resources = searchView.getContext().getResources();
                    int paddingLeft = searchView.L.getPaddingLeft();
                    Rect rect = new Rect();
                    boolean a = z3d.a(searchView);
                    int dimensionPixelSize = searchView.j0 ? resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_icon_width) + resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_text_padding_left) : 0;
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
