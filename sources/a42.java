// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class a42 extends g14 {
    public final /* synthetic */ a52 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a42(a52 a52Var, Context context, j42 j42Var, h8c h8cVar) {
        super(context, j42Var, null, 1, true, h8cVar);
        this.g0 = a52Var;
    }

    @Override // g14
    public final void g() {
        super.g();
        p94 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.A0 = false;
            emojiView.z2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.g0.W.e);
        }
    }

    @Override // g14
    public final void j(ActionMode actionMode, Menu menu) {
        e eVar = this.g0.n1;
        if (eVar instanceof yx1) {
            yx1.L6(menu, ((yx1) eVar).h, true, true, true, true);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a52 a52Var = this.g0;
        a42 a42Var = a52Var.b2;
        if (!a52Var.D2) {
            if (motionEvent.getX() <= a42Var.getEditText().getLeft() || motionEvent.getX() >= a42Var.getEditText().getRight() || motionEvent.getY() <= a42Var.getEditText().getTop() || motionEvent.getY() >= a42Var.getEditText().getBottom()) {
                a52Var.A0(a42Var.getEditText(), false);
            } else {
                a52Var.A0(a42Var.getEditText(), true);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.g0.w1();
    }

    @Override // g14
    public final void r() {
        this.g0.i1();
    }

    @Override // g14
    public final void t(int i, int i2) {
        a52 a52Var = this.g0;
        a52Var.w1();
        if (a52Var.k1) {
            a52Var.Z0(i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim()));
        }
    }

    @Override // g14
    public final void x() {
        this.g0.t3 = true;
    }
}
