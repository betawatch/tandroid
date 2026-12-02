// default package

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class uw0 implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uw0(Object obj, byte b) {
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
                ix0 ix0Var = (ix0) obj;
                jq0 jq0Var = ix0Var.o0;
                zw0 zw0Var = ix0Var.x;
                zw0Var.setSwipeOffsetY(zw0Var.getHeight());
                ix0Var.f.setAlpha(1.0f);
                if (ix0Var.I0 != Float.MAX_VALUE) {
                    zw0Var.setSwipeOffsetAnimationDisallowed(true);
                    zw0Var.setOffsetY(ix0Var.I0);
                    zw0Var.setSwipeOffsetAnimationDisallowed(false);
                }
                ix0Var.E.l(true, true);
                on onVar = new on((int[]) null);
                onVar.d();
                if (ix0Var.H0 || ix0Var.p()) {
                    zw0Var.e(zw0Var.getTopActionBarOffsetY() + (-zw0Var.getOffsetY()), false, new gs0(onVar, (byte) 5));
                } else {
                    uua uuaVar = new uua((Object) zw0Var, (tm4) d32.c0, 0.0f);
                    vua vuaVar = new vua(0.0f);
                    vuaVar.a(0.75f);
                    vuaVar.b(500.0f);
                    uuaVar.m = vuaVar;
                    uuaVar.a(new tw0(onVar, objArr == true ? 1 : 0));
                    uuaVar.h();
                }
                zw0Var.L = true;
                if (ix0Var.f0 && jq0Var != null) {
                    jq0Var.setAlpha(0.0f);
                    jq0Var.animate().alpha(1.0f).setDuration(220L).start();
                    break;
                }
                break;
            case 1:
                ((s41) obj).m0();
                break;
            default:
                SearchView searchView = (SearchView) obj;
                SearchView.SearchAutoComplete searchAutoComplete = searchView.G;
                View view2 = searchView.O;
                if (view2.getWidth() > 1) {
                    Resources resources = searchView.getContext().getResources();
                    int paddingLeft = searchView.I.getPaddingLeft();
                    Rect rect = new Rect();
                    boolean a = moc.a(searchView);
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
