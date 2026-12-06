// default package

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class mx0 implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mx0(Object obj, byte b) {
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
                ay0 ay0Var = (ay0) obj;
                br0 br0Var = ay0Var.o0;
                rx0 rx0Var = ay0Var.x;
                rx0Var.setSwipeOffsetY(rx0Var.getHeight());
                ay0Var.f.setAlpha(1.0f);
                if (ay0Var.I0 != Float.MAX_VALUE) {
                    rx0Var.setSwipeOffsetAnimationDisallowed(true);
                    rx0Var.setOffsetY(ay0Var.I0);
                    rx0Var.setSwipeOffsetAnimationDisallowed(false);
                }
                ay0Var.E.l(true, true);
                io ioVar = new io((int[]) null);
                ioVar.d();
                if (ay0Var.H0 || ay0Var.p()) {
                    rx0Var.e(rx0Var.getTopActionBarOffsetY() + (-rx0Var.getOffsetY()), false, new ys0(ioVar, (byte) 5));
                } else {
                    jxa jxaVar = new jxa((Object) rx0Var, (yn4) v32.c0, 0.0f);
                    kxa kxaVar = new kxa(0.0f);
                    kxaVar.a(0.75f);
                    kxaVar.b(500.0f);
                    jxaVar.m = kxaVar;
                    jxaVar.a(new lx0(ioVar, objArr == true ? 1 : 0));
                    jxaVar.h();
                }
                rx0Var.L = true;
                if (ay0Var.f0 && br0Var != null) {
                    br0Var.setAlpha(0.0f);
                    br0Var.animate().alpha(1.0f).setDuration(220L).start();
                    break;
                }
                break;
            case 1:
                ((k51) obj).m0();
                break;
            default:
                SearchView searchView = (SearchView) obj;
                SearchView.SearchAutoComplete searchAutoComplete = searchView.G;
                View view2 = searchView.O;
                if (view2.getWidth() > 1) {
                    Resources resources = searchView.getContext().getResources();
                    int paddingLeft = searchView.I.getPaddingLeft();
                    Rect rect = new Rect();
                    boolean a = drc.a(searchView);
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
