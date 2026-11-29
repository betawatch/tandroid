// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class s12 extends qv3 {
    public final /* synthetic */ o22 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s12(o22 o22Var, Context context, b22 b22Var, wqb wqbVar) {
        super(context, b22Var, null, 1, true, wqbVar);
        this.W = o22Var;
    }

    @Override // qv3
    public final void f() {
        super.f();
        t34 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(hm.n);
        }
    }

    @Override // qv3
    public final void i(ActionMode actionMode, Menu menu) {
        e eVar = this.W.Z1;
        if (eVar instanceof zv1) {
            zv1.E6(menu, ((zv1) eVar).h, true, true, true, true);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        o22 o22Var = this.W;
        s12 s12Var = o22Var.M2;
        if (!o22Var.r3) {
            if (motionEvent.getX() <= s12Var.getEditText().getLeft() || motionEvent.getX() >= s12Var.getEditText().getRight() || motionEvent.getY() <= s12Var.getEditText().getTop() || motionEvent.getY() >= s12Var.getEditText().getBottom()) {
                o22Var.d1(s12Var.getEditText(), false);
            } else {
                o22Var.d1(s12Var.getEditText(), true);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.W.M1();
    }

    @Override // qv3
    public final void q(int i, int i2) {
        o22 o22Var = this.W;
        o22Var.M1();
        if (o22Var.W1) {
            o22Var.x1(i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim()));
        }
    }
}
