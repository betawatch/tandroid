// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cs8 extends ns8 {
    public final /* synthetic */ byte s0;
    public final /* synthetic */ m28 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cs8(m28 m28Var, Context context, qs8 qs8Var, FrameLayout frameLayout, byte b) {
        super(context, qs8Var, frameLayout);
        this.s0 = b;
        this.t0 = m28Var;
    }

    @Override // ns8
    public final boolean D() {
        switch (this.s0) {
            case 0:
                return !((PhotoViewer) this.t0).s;
            default:
                return super.D();
        }
    }

    @Override // ns8
    public final void E() {
        switch (this.s0) {
            case 1:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.t0;
                if (secretMediaViewer.N && getScrollY() <= 0) {
                    an.i3(secretMediaViewer.t1, 3000L);
                    break;
                }
                break;
        }
    }

    @Override // ns8
    public final void F() {
        switch (this.s0) {
            case 1:
                an.r(((SecretMediaViewer) this.t0).t1);
                break;
        }
    }

    @Override // ns8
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
                dr8[] dr8VarArr = photoViewer.a1;
                ImageView[] imageViewArr = photoViewer.B3;
                if (photoViewer.N) {
                    int scrollY = getScrollY();
                    float translationY = photoViewer.U1.getTranslationY();
                    boolean z = scrollY == 0 && translationY == 0.0f;
                    boolean z2 = scrollY == 0 && translationY == 0.0f;
                    if (!z) {
                        int b = dr8VarArr[0].b() + dr8VarArr[0].j;
                        int top = (((photoViewer.d2.getTop() + ((int) translationY)) - scrollY) + (a.getCurrentActionBarHeight() + (D() ? an.m : 0))) - an.M(12.0f);
                        boolean z3 = top > an.M(32.0f) + ((int) imageViewArr[0].getY());
                        z = top > b;
                        z2 = z3;
                    }
                    if (photoViewer.C3) {
                        if (imageViewArr[0].getTag() != null && ((Integer) imageViewArr[0].getTag()).intValue() == 3 && z2) {
                            imageViewArr[0].setTag(2);
                            imageViewArr[0].animate().alpha(1.0f).setDuration(150L).setListener(new v48(this, (byte) 17)).start();
                        } else if (imageViewArr[0].getTag() == null && !z2) {
                            imageViewArr[0].setTag(3);
                            imageViewArr[0].animate().alpha(0.0f).setListener(null).setDuration(150L).start();
                        }
                    }
                    dr8VarArr[0].e(2, z ? 1.0f : 0.0f, true);
                    break;
                }
                break;
            default:
                super.invalidate();
                break;
        }
    }
}
