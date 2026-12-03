// default package

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class gx0 implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gx0(Object obj, byte b) {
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
                ux0 ux0Var = (ux0) obj;
                vq0 vq0Var = ux0Var.o0;
                lx0 lx0Var = ux0Var.x;
                lx0Var.setSwipeOffsetY(lx0Var.getHeight());
                ux0Var.f.setAlpha(1.0f);
                if (ux0Var.I0 != Float.MAX_VALUE) {
                    lx0Var.setSwipeOffsetAnimationDisallowed(true);
                    lx0Var.setOffsetY(ux0Var.I0);
                    lx0Var.setSwipeOffsetAnimationDisallowed(false);
                }
                ux0Var.E.l(true, true);
                bo boVar = new bo((int[]) null);
                boVar.d();
                if (ux0Var.H0 || ux0Var.p()) {
                    lx0Var.e(lx0Var.getTopActionBarOffsetY() + (-lx0Var.getOffsetY()), false, new ss0(boVar, (byte) 5));
                } else {
                    mva mvaVar = new mva((Object) lx0Var, (mn4) q32.c0, 0.0f);
                    nva nvaVar = new nva(0.0f);
                    nvaVar.a(0.75f);
                    nvaVar.b(500.0f);
                    mvaVar.m = nvaVar;
                    mvaVar.a(new fx0(boVar, objArr == true ? 1 : 0));
                    mvaVar.h();
                }
                lx0Var.L = true;
                if (ux0Var.f0 && vq0Var != null) {
                    vq0Var.setAlpha(0.0f);
                    vq0Var.animate().alpha(1.0f).setDuration(220L).start();
                    break;
                }
                break;
            case 1:
                ((e51) obj).m0();
                break;
            default:
                SearchView searchView = (SearchView) obj;
                SearchView.SearchAutoComplete searchAutoComplete = searchView.G;
                View view2 = searchView.O;
                if (view2.getWidth() > 1) {
                    Resources resources = searchView.getContext().getResources();
                    int paddingLeft = searchView.I.getPaddingLeft();
                    Rect rect = new Rect();
                    boolean a = gpc.a(searchView);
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
