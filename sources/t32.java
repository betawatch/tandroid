// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class t32 extends b14 {
    public final /* synthetic */ t42 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t32(t42 t42Var, Context context, c42 c42Var, krd krdVar) {
        super(context, c42Var, null, 1, true, krdVar);
        this.g0 = t42Var;
    }

    @Override // b14
    public final void g() {
        super.g();
        j94 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.A0 = false;
            emojiView.z2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.g0.W.e);
        }
    }

    @Override // b14
    public final void j(ActionMode actionMode, Menu menu) {
        e eVar = this.g0.n1;
        if (eVar instanceof rx1) {
            rx1.M6(menu, ((rx1) eVar).h, true, true, true, true);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        t42 t42Var = this.g0;
        t32 t32Var = t42Var.b2;
        if (!t42Var.D2) {
            if (motionEvent.getX() <= t32Var.getEditText().getLeft() || motionEvent.getX() >= t32Var.getEditText().getRight() || motionEvent.getY() <= t32Var.getEditText().getTop() || motionEvent.getY() >= t32Var.getEditText().getBottom()) {
                t42Var.A0(t32Var.getEditText(), false);
            } else {
                t42Var.A0(t32Var.getEditText(), true);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.g0.w1();
    }

    @Override // b14
    public final void r() {
        this.g0.i1();
    }

    @Override // b14
    public final void t(int i, int i2) {
        t42 t42Var = this.g0;
        t42Var.w1();
        if (t42Var.k1) {
            t42Var.Z0(i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim()));
        }
    }

    @Override // b14
    public final void x() {
        this.g0.t3 = true;
    }
}
