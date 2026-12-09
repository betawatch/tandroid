// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class f22 extends xw3 {
    public final /* synthetic */ f32 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f22(f32 f32Var, Context context, o22 o22Var, iwb iwbVar) {
        super(context, o22Var, null, 1, true, iwbVar);
        this.d0 = f32Var;
    }

    @Override // xw3
    public final void g() {
        super.g();
        a54 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.d0.T.e);
        }
    }

    @Override // xw3
    public final void j(ActionMode actionMode, Menu menu) {
        e eVar = this.d0.k1;
        if (eVar instanceof kw1) {
            kw1.E6(menu, ((kw1) eVar).h, true, true, true, true);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        f32 f32Var = this.d0;
        f22 f22Var = f32Var.Y1;
        if (!f32Var.A2) {
            if (motionEvent.getX() <= f22Var.getEditText().getLeft() || motionEvent.getX() >= f22Var.getEditText().getRight() || motionEvent.getY() <= f22Var.getEditText().getTop() || motionEvent.getY() >= f22Var.getEditText().getBottom()) {
                f32Var.A0(f22Var.getEditText(), false);
            } else {
                f32Var.A0(f22Var.getEditText(), true);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.d0.w1();
    }

    @Override // xw3
    public final void r() {
        this.d0.i1();
    }

    @Override // xw3
    public final void t(int i, int i2) {
        f32 f32Var = this.d0;
        f32Var.w1();
        if (f32Var.h1) {
            f32Var.Z0(i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim()));
        }
    }

    @Override // xw3
    public final void x() {
        this.d0.q3 = true;
    }
}
