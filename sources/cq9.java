// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class cq9 extends d0i {
    public final /* synthetic */ kq9 a;
    public final /* synthetic */ mq9 b;

    public cq9(mq9 mq9Var, kq9 kq9Var) {
        this.b = mq9Var;
        this.a = kq9Var;
    }

    @Override // d0i
    public final void a(boolean z) {
        this.a.w();
        mq9 mq9Var = this.b;
        if (z) {
            aq9 aq9Var = mq9Var.y3;
            mq9Var.A3 = aq9Var.B0;
            mq9Var.B3 = aq9Var.C0;
            mq9Var.C3 = aq9Var.D0;
            mq9Var.setEditTextsLocked(true);
            mq9Var.s3();
            mq9Var.a3();
            return;
        }
        final int i = mq9Var.A3;
        final int i2 = mq9Var.B3;
        final int i3 = mq9Var.C3;
        mq9Var.A3 = -1;
        mq9Var.B3 = -1;
        mq9Var.C3 = 0;
        boolean z2 = mq9Var.D3;
        final float f = mq9Var.E3;
        final float f2 = mq9Var.F3;
        mq9Var.D3 = false;
        mq9Var.setEditTextsLocked(false);
        mq9Var.a3();
        if (z2) {
            mq9Var.post(new Runnable() { // from class: bq9
                @Override // java.lang.Runnable
                public final void run() {
                    mq9 mq9Var2 = cq9.this.b;
                    for (int i4 = 0; i4 < mq9Var2.getChildCount(); i4++) {
                        KeyEvent.Callback childAt = mq9Var2.getChildAt(i4);
                        boolean z3 = childAt instanceof hu9;
                        float f3 = f;
                        float f4 = f2;
                        if (z3) {
                            hu9 hu9Var = (hu9) childAt;
                            if (mq9.q4(hu9Var.getEditText(), f3, f4)) {
                                return;
                            }
                            if (hu9Var.l() && mq9.q4(hu9Var.getAuthorEditText(), f3, f4)) {
                                return;
                            }
                        } else if (childAt instanceof kn9) {
                            if (mq9.q4(((kn9) childAt).getCaptionEditText(), f3, f4)) {
                                return;
                            }
                        } else if ((childAt instanceof rn9) && mq9.q4(((rn9) childAt).getEditText(), f3, f4)) {
                            return;
                        }
                    }
                    int i5 = i;
                    if (i5 >= 0) {
                        mq9Var2.H4(i5, i3, i2);
                    }
                }
            });
            return;
        }
        if (i >= 0) {
            mq9Var.post(new bn2(this, i, i3, i2, (byte) 3));
            return;
        }
        View findFocus = mq9Var.findFocus();
        if (findFocus instanceof do9) {
            mq9Var.post(new yn9((do9) findFocus, (byte) 2));
        }
    }
}
