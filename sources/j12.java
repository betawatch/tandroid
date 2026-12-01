// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class j12 extends tv3 {
    public final /* synthetic */ j22 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j12(j22 j22Var, Context context, s12 s12Var, atb atbVar) {
        super(context, s12Var, null, 1, true, atbVar);
        this.d0 = j22Var;
    }

    @Override // tv3
    public final void g() {
        super.g();
        w34 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.d0.T.e);
        }
    }

    @Override // tv3
    public final void j(ActionMode actionMode, Menu menu) {
        e eVar = this.d0.k1;
        if (eVar instanceof ov1) {
            ov1.E6(menu, ((ov1) eVar).h, true, true, true, true);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        j22 j22Var = this.d0;
        j12 j12Var = j22Var.Y1;
        if (!j22Var.A2) {
            if (motionEvent.getX() <= j12Var.getEditText().getLeft() || motionEvent.getX() >= j12Var.getEditText().getRight() || motionEvent.getY() <= j12Var.getEditText().getTop() || motionEvent.getY() >= j12Var.getEditText().getBottom()) {
                j22Var.A0(j12Var.getEditText(), false);
            } else {
                j22Var.A0(j12Var.getEditText(), true);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.d0.w1();
    }

    @Override // tv3
    public final void r() {
        this.d0.i1();
    }

    @Override // tv3
    public final void t(int i, int i2) {
        j22 j22Var = this.d0;
        j22Var.w1();
        if (j22Var.h1) {
            j22Var.Z0(i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim()));
        }
    }

    @Override // tv3
    public final void x() {
        this.d0.q3 = true;
    }
}
