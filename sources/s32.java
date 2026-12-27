// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class s32 extends a14 {
    public final /* synthetic */ s42 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s32(s42 s42Var, Context context, b42 b42Var, bqd bqdVar) {
        super(context, b42Var, null, 1, true, bqdVar);
        this.g0 = s42Var;
    }

    @Override // a14
    public final void g() {
        super.g();
        i94 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.A0 = false;
            emojiView.z2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.g0.W.e);
        }
    }

    @Override // a14
    public final void j(ActionMode actionMode, Menu menu) {
        e eVar = this.g0.n1;
        if (eVar instanceof qx1) {
            qx1.M6(menu, ((qx1) eVar).h, true, true, true, true);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        s42 s42Var = this.g0;
        s32 s32Var = s42Var.b2;
        if (!s42Var.D2) {
            if (motionEvent.getX() <= s32Var.getEditText().getLeft() || motionEvent.getX() >= s32Var.getEditText().getRight() || motionEvent.getY() <= s32Var.getEditText().getTop() || motionEvent.getY() >= s32Var.getEditText().getBottom()) {
                s42Var.A0(s32Var.getEditText(), false);
            } else {
                s42Var.A0(s32Var.getEditText(), true);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.g0.w1();
    }

    @Override // a14
    public final void r() {
        this.g0.i1();
    }

    @Override // a14
    public final void t(int i, int i2) {
        s42 s42Var = this.g0;
        s42Var.w1();
        if (s42Var.k1) {
            s42Var.Z0(i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim()));
        }
    }

    @Override // a14
    public final void x() {
        this.g0.t3 = true;
    }
}
