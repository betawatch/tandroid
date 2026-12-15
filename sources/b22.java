// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class b22 extends lx3 {
    public final /* synthetic */ b32 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b22(b32 b32Var, Context context, k22 k22Var, yxb yxbVar) {
        super(context, k22Var, null, 1, true, yxbVar);
        this.d0 = b32Var;
    }

    @Override // lx3
    public final void g() {
        super.g();
        o54 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.d0.T.e);
        }
    }

    @Override // lx3
    public final void j(ActionMode actionMode, Menu menu) {
        e eVar = this.d0.k1;
        if (eVar instanceof gw1) {
            gw1.D6(menu, ((gw1) eVar).h, true, true, true, true);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        b32 b32Var = this.d0;
        b22 b22Var = b32Var.Y1;
        if (!b32Var.A2) {
            if (motionEvent.getX() <= b22Var.getEditText().getLeft() || motionEvent.getX() >= b22Var.getEditText().getRight() || motionEvent.getY() <= b22Var.getEditText().getTop() || motionEvent.getY() >= b22Var.getEditText().getBottom()) {
                b32Var.A0(b22Var.getEditText(), false);
            } else {
                b32Var.A0(b22Var.getEditText(), true);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.d0.w1();
    }

    @Override // lx3
    public final void r() {
        this.d0.i1();
    }

    @Override // lx3
    public final void t(int i, int i2) {
        b32 b32Var = this.d0;
        b32Var.w1();
        if (b32Var.h1) {
            b32Var.Z0(i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim()));
        }
    }

    @Override // lx3
    public final void x() {
        this.d0.q3 = true;
    }
}
