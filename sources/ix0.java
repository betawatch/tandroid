// default package

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ix0 implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ix0(Object obj, byte b) {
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
                wx0 wx0Var = (wx0) obj;
                yq0 yq0Var = wx0Var.o0;
                nx0 nx0Var = wx0Var.x;
                nx0Var.setSwipeOffsetY(nx0Var.getHeight());
                wx0Var.f.setAlpha(1.0f);
                if (wx0Var.I0 != Float.MAX_VALUE) {
                    nx0Var.setSwipeOffsetAnimationDisallowed(true);
                    nx0Var.setOffsetY(wx0Var.I0);
                    nx0Var.setSwipeOffsetAnimationDisallowed(false);
                }
                wx0Var.E.l(true, true);
                qo qoVar = new qo((int[]) null);
                qoVar.d();
                if (wx0Var.H0 || wx0Var.p()) {
                    nx0Var.e(nx0Var.getTopActionBarOffsetY() + (-nx0Var.getOffsetY()), false, new vs0(qoVar, (byte) 5));
                } else {
                    qsa qsaVar = new qsa((Object) nx0Var, (zl4) j32.c0, 0.0f);
                    rsa rsaVar = new rsa(0.0f);
                    rsaVar.a(0.75f);
                    rsaVar.b(500.0f);
                    qsaVar.m = rsaVar;
                    qsaVar.a(new hx0(qoVar, objArr == true ? 1 : 0));
                    qsaVar.h();
                }
                nx0Var.L = true;
                if (wx0Var.f0 && yq0Var != null) {
                    yq0Var.setAlpha(0.0f);
                    yq0Var.animate().alpha(1.0f).setDuration(220L).start();
                    break;
                }
                break;
            case 1:
                ((g51) obj).m0();
                break;
            default:
                SearchView searchView = (SearchView) obj;
                SearchView.SearchAutoComplete searchAutoComplete = searchView.G;
                View view2 = searchView.O;
                if (view2.getWidth() > 1) {
                    Resources resources = searchView.getContext().getResources();
                    int paddingLeft = searchView.I.getPaddingLeft();
                    Rect rect = new Rect();
                    boolean a = hmc.a(searchView);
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
