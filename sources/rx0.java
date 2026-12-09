// default package

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class rx0 implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rx0(Object obj, byte b) {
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
                fy0 fy0Var = (fy0) obj;
                gr0 gr0Var = fy0Var.o0;
                wx0 wx0Var = fy0Var.x;
                wx0Var.setSwipeOffsetY(wx0Var.getHeight());
                fy0Var.f.setAlpha(1.0f);
                if (fy0Var.I0 != Float.MAX_VALUE) {
                    wx0Var.setSwipeOffsetAnimationDisallowed(true);
                    wx0Var.setOffsetY(fy0Var.I0);
                    wx0Var.setSwipeOffsetAnimationDisallowed(false);
                }
                fy0Var.E.l(true, true);
                po poVar = new po((int[]) null);
                poVar.d();
                if (fy0Var.H0 || fy0Var.p()) {
                    wx0Var.e(wx0Var.getTopActionBarOffsetY() + (-wx0Var.getOffsetY()), false, new ct0(poVar, (byte) 7));
                } else {
                    fya fyaVar = new fya((Object) wx0Var, (do4) z32.c0, 0.0f);
                    gya gyaVar = new gya(0.0f);
                    gyaVar.a(0.75f);
                    gyaVar.b(500.0f);
                    fyaVar.m = gyaVar;
                    fyaVar.a(new qx0(poVar, objArr == true ? 1 : 0));
                    fyaVar.h();
                }
                wx0Var.L = true;
                if (fy0Var.f0 && gr0Var != null) {
                    gr0Var.setAlpha(0.0f);
                    gr0Var.animate().alpha(1.0f).setDuration(220L).start();
                    break;
                }
                break;
            case 1:
                ((p51) obj).m0();
                break;
            default:
                SearchView searchView = (SearchView) obj;
                SearchView.SearchAutoComplete searchAutoComplete = searchView.G;
                View view2 = searchView.O;
                if (view2.getWidth() > 1) {
                    Resources resources = searchView.getContext().getResources();
                    int paddingLeft = searchView.I.getPaddingLeft();
                    Rect rect = new Rect();
                    boolean a = wrc.a(searchView);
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
