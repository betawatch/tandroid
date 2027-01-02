// default package

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kx0 implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kx0(Object obj, byte b) {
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
                xx0 xx0Var = (xx0) obj;
                jr0 jr0Var = xx0Var.r0;
                px0 px0Var = xx0Var.x;
                px0Var.setSwipeOffsetY(px0Var.getHeight());
                xx0Var.f.setAlpha(1.0f);
                if (xx0Var.L0 != Float.MAX_VALUE) {
                    px0Var.setSwipeOffsetAnimationDisallowed(true);
                    px0Var.setOffsetY(xx0Var.L0);
                    px0Var.setSwipeOffsetAnimationDisallowed(false);
                }
                xx0Var.H.l(true, true);
                ep epVar = new ep((int[]) null);
                epVar.d();
                if (xx0Var.K0 || xx0Var.p()) {
                    px0Var.e(px0Var.getTopActionBarOffsetY() + (-px0Var.getOffsetY()), false, new zs0(epVar, (byte) 7));
                } else {
                    eoa eoaVar = new eoa((Object) px0Var, (hl4) y12.f0, 0.0f);
                    foa foaVar = new foa(0.0f);
                    foaVar.a(0.75f);
                    foaVar.b(500.0f);
                    eoaVar.m = foaVar;
                    eoaVar.a(new jx0(epVar, objArr == true ? 1 : 0));
                    eoaVar.h();
                }
                px0Var.O = true;
                if (xx0Var.i0 && jr0Var != null) {
                    jr0Var.setAlpha(0.0f);
                    jr0Var.animate().alpha(1.0f).setDuration(220L).start();
                    break;
                }
                break;
            case 1:
                ((g51) obj).u0();
                break;
            case 2:
                SearchView searchView = (SearchView) obj;
                SearchView.SearchAutoComplete searchAutoComplete = searchView.J;
                View view2 = searchView.R;
                if (view2.getWidth() > 1) {
                    Resources resources = searchView.getContext().getResources();
                    int paddingLeft = searchView.L.getPaddingLeft();
                    Rect rect = new Rect();
                    boolean a = csf.a(searchView);
                    int dimensionPixelSize = searchView.j0 ? resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_icon_width) + resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_text_padding_left) : 0;
                    searchAutoComplete.getDropDownBackground().getPadding(rect);
                    int i9 = rect.left;
                    searchAutoComplete.setDropDownHorizontalOffset(a ? -i9 : paddingLeft - (i9 + dimensionPixelSize));
                    searchAutoComplete.setDropDownWidth((((view2.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
                    break;
                }
                break;
            case 3:
                ((m1a) obj).W0();
                break;
            default:
                t7 t7Var = ((yga) obj).e0;
                if (t7Var != null) {
                    t7Var.setTranslationX(((View) t7Var.getParent()).getMeasuredWidth() - t7Var.getRight());
                    break;
                }
                break;
        }
    }
}
