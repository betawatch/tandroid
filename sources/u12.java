// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class u12 extends nx3 {
    public final /* synthetic */ u22 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u12(u22 u22Var, Context context, d22 d22Var, k0c k0cVar) {
        super(context, d22Var, null, 1, true, k0cVar);
        this.d0 = u22Var;
    }

    @Override // nx3
    public final void g() {
        super.g();
        n54 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.w2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.d0.T.e);
        }
    }

    @Override // nx3
    public final void j(ActionMode actionMode, Menu menu) {
        e eVar = this.d0.k1;
        if (eVar instanceof zv1) {
            zv1.D6(menu, ((zv1) eVar).h, true, true, true, true);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        u22 u22Var = this.d0;
        u12 u12Var = u22Var.Y1;
        if (!u22Var.A2) {
            if (motionEvent.getX() <= u12Var.getEditText().getLeft() || motionEvent.getX() >= u12Var.getEditText().getRight() || motionEvent.getY() <= u12Var.getEditText().getTop() || motionEvent.getY() >= u12Var.getEditText().getBottom()) {
                u22Var.A0(u12Var.getEditText(), false);
            } else {
                u22Var.A0(u12Var.getEditText(), true);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.d0.w1();
    }

    @Override // nx3
    public final void r() {
        this.d0.i1();
    }

    @Override // nx3
    public final void t(int i, int i2) {
        u22 u22Var = this.d0;
        u22Var.w1();
        if (u22Var.h1) {
            u22Var.Z0(i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim()));
        }
    }

    @Override // nx3
    public final void x() {
        this.d0.q3 = true;
    }
}
