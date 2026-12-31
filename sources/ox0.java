// default package

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ox0 implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ox0(Object obj, byte b) {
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
                cy0 cy0Var = (cy0) obj;
                mr0 mr0Var = cy0Var.r0;
                tx0 tx0Var = cy0Var.x;
                tx0Var.setSwipeOffsetY(tx0Var.getHeight());
                cy0Var.f.setAlpha(1.0f);
                if (cy0Var.L0 != Float.MAX_VALUE) {
                    tx0Var.setSwipeOffsetAnimationDisallowed(true);
                    tx0Var.setOffsetY(cy0Var.L0);
                    tx0Var.setSwipeOffsetAnimationDisallowed(false);
                }
                cy0Var.H.l(true, true);
                ep epVar = new ep((int[]) null);
                epVar.d();
                if (cy0Var.K0 || cy0Var.p()) {
                    tx0Var.e(tx0Var.getTopActionBarOffsetY() + (-tx0Var.getOffsetY()), false, new ct0(epVar, (byte) 7));
                } else {
                    ata ataVar = new ata((Object) tx0Var, (bn4) l22.f0, 0.0f);
                    bta btaVar = new bta(0.0f);
                    btaVar.a(0.75f);
                    btaVar.b(500.0f);
                    ataVar.m = btaVar;
                    ataVar.a(new nx0(epVar, objArr == true ? 1 : 0));
                    ataVar.h();
                }
                tx0Var.O = true;
                if (cy0Var.i0 && mr0Var != null) {
                    mr0Var.setAlpha(0.0f);
                    mr0Var.animate().alpha(1.0f).setDuration(220L).start();
                    break;
                }
                break;
            case 1:
                ((m51) obj).t0();
                break;
            case 2:
                SearchView searchView = (SearchView) obj;
                SearchView.SearchAutoComplete searchAutoComplete = searchView.J;
                View view2 = searchView.R;
                if (view2.getWidth() > 1) {
                    Resources resources = searchView.getContext().getResources();
                    int paddingLeft = searchView.L.getPaddingLeft();
                    Rect rect = new Rect();
                    boolean a = esf.a(searchView);
                    int dimensionPixelSize = searchView.j0 ? resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_icon_width) + resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_text_padding_left) : 0;
                    searchAutoComplete.getDropDownBackground().getPadding(rect);
                    int i9 = rect.left;
                    searchAutoComplete.setDropDownHorizontalOffset(a ? -i9 : paddingLeft - (i9 + dimensionPixelSize));
                    searchAutoComplete.setDropDownWidth((((view2.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
                    break;
                }
                break;
            case 3:
                ((y5a) obj).W0();
                break;
            default:
                t7 t7Var = ((tla) obj).e0;
                if (t7Var != null) {
                    t7Var.setTranslationX(((View) t7Var.getParent()).getMeasuredWidth() - t7Var.getRight());
                    break;
                }
                break;
        }
    }
}
