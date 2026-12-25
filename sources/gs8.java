// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gs8 extends rs8 {
    public final /* synthetic */ byte s0;
    public final /* synthetic */ r28 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gs8(r28 r28Var, Context context, us8 us8Var, FrameLayout frameLayout, byte b) {
        super(context, us8Var, frameLayout);
        this.s0 = b;
        this.t0 = r28Var;
    }

    @Override // rs8
    public final boolean D() {
        switch (this.s0) {
            case 0:
                return !((PhotoViewer) this.t0).s;
            default:
                return super.D();
        }
    }

    @Override // rs8
    public final void E() {
        switch (this.s0) {
            case 1:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.t0;
                if (secretMediaViewer.N && getScrollY() <= 0) {
                    cn.h3(secretMediaViewer.t1, 3000L);
                    break;
                }
                break;
        }
    }

    @Override // rs8
    public final void F() {
        switch (this.s0) {
            case 1:
                cn.r(((SecretMediaViewer) this.t0).t1);
                break;
        }
    }

    @Override // rs8
    public final void G() {
        switch (this.s0) {
            case 1:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.t0;
                if (secretMediaViewer.M0 == null) {
                    secretMediaViewer.l(((float) getScrollY()) < ((float) getMeasuredHeight()) / 3.0f && secretMediaViewer.m0, true);
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.s0) {
            case 0:
                super.invalidate();
                PhotoViewer photoViewer = (PhotoViewer) this.t0;
                ir8[] ir8VarArr = photoViewer.a1;
                ImageView[] imageViewArr = photoViewer.B3;
                if (photoViewer.N) {
                    int scrollY = getScrollY();
                    float translationY = photoViewer.U1.getTranslationY();
                    boolean z = scrollY == 0 && translationY == 0.0f;
                    boolean z2 = scrollY == 0 && translationY == 0.0f;
                    if (!z) {
                        int b = ir8VarArr[0].b() + ir8VarArr[0].j;
                        int top = (((photoViewer.d2.getTop() + ((int) translationY)) - scrollY) + (a.getCurrentActionBarHeight() + (D() ? cn.m : 0))) - cn.M(12.0f);
                        boolean z3 = top > cn.M(32.0f) + ((int) imageViewArr[0].getY());
                        z = top > b;
                        z2 = z3;
                    }
                    if (photoViewer.C3) {
                        if (imageViewArr[0].getTag() != null && ((Integer) imageViewArr[0].getTag()).intValue() == 3 && z2) {
                            imageViewArr[0].setTag(2);
                            imageViewArr[0].animate().alpha(1.0f).setDuration(150L).setListener(new a58(this, (byte) 17)).start();
                        } else if (imageViewArr[0].getTag() == null && !z2) {
                            imageViewArr[0].setTag(3);
                            imageViewArr[0].animate().alpha(0.0f).setListener(null).setDuration(150L).start();
                        }
                    }
                    ir8VarArr[0].e(2, z ? 1.0f : 0.0f, true);
                    break;
                }
                break;
            default:
                super.invalidate();
                break;
        }
    }
}
