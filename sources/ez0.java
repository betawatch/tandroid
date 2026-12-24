// default package

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ez0 implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ez0(Object obj, byte b) {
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
                sz0 sz0Var = (sz0) obj;
                xs0 xs0Var = sz0Var.r0;
                jz0 jz0Var = sz0Var.x;
                jz0Var.setSwipeOffsetY(jz0Var.getHeight());
                sz0Var.f.setAlpha(1.0f);
                if (sz0Var.L0 != Float.MAX_VALUE) {
                    jz0Var.setSwipeOffsetAnimationDisallowed(true);
                    jz0Var.setOffsetY(sz0Var.L0);
                    jz0Var.setSwipeOffsetAnimationDisallowed(false);
                }
                sz0Var.H.l(true, true);
                rp rpVar = new rp((int[]) null);
                rpVar.d();
                if (sz0Var.K0 || sz0Var.p()) {
                    jz0Var.e(jz0Var.getTopActionBarOffsetY() + (-jz0Var.getOffsetY()), false, new qu0(rpVar, (byte) 7));
                } else {
                    g9b g9bVar = new g9b((Object) jz0Var, (rt4) t52.f0, 0.0f);
                    h9b h9bVar = new h9b(0.0f);
                    h9bVar.a(0.75f);
                    h9bVar.b(500.0f);
                    g9bVar.m = h9bVar;
                    g9bVar.a(new dz0(rpVar, objArr == true ? 1 : 0));
                    g9bVar.h();
                }
                jz0Var.O = true;
                if (sz0Var.i0 && xs0Var != null) {
                    xs0Var.setAlpha(0.0f);
                    xs0Var.animate().alpha(1.0f).setDuration(220L).start();
                    break;
                }
                break;
            case 1:
                ((g71) obj).t0();
                break;
            default:
                SearchView searchView = (SearchView) obj;
                SearchView.SearchAutoComplete searchAutoComplete = searchView.J;
                View view2 = searchView.R;
                if (view2.getWidth() > 1) {
                    Resources resources = searchView.getContext().getResources();
                    int paddingLeft = searchView.L.getPaddingLeft();
                    Rect rect = new Rect();
                    boolean a = j6d.a(searchView);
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
