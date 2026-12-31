// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class u02 extends jw3 {
    public final /* synthetic */ s12 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u02(s12 s12Var, Context context, c12 c12Var, wue wueVar) {
        super(context, c12Var, null, 1, true, wueVar);
        this.g0 = s12Var;
    }

    @Override // jw3
    public final void g() {
        super.g();
        w34 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.A0 = false;
            emojiView.z2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.g0.W.e);
        }
    }

    @Override // jw3
    public final void j(ActionMode actionMode, Menu menu) {
        e eVar = this.g0.n1;
        if (eVar instanceof wu1) {
            wu1.M6(menu, ((wu1) eVar).h, true, true, true, true);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        s12 s12Var = this.g0;
        u02 u02Var = s12Var.b2;
        if (!s12Var.D2) {
            if (motionEvent.getX() <= u02Var.getEditText().getLeft() || motionEvent.getX() >= u02Var.getEditText().getRight() || motionEvent.getY() <= u02Var.getEditText().getTop() || motionEvent.getY() >= u02Var.getEditText().getBottom()) {
                s12Var.z0(u02Var.getEditText(), false);
            } else {
                s12Var.z0(u02Var.getEditText(), true);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.g0.w1();
    }

    @Override // jw3
    public final void r() {
        this.g0.i1();
    }

    @Override // jw3
    public final void t(int i, int i2) {
        s12 s12Var = this.g0;
        s12Var.w1();
        if (s12Var.k1) {
            s12Var.Z0(i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim()));
        }
    }

    @Override // jw3
    public final void x() {
        this.g0.t3 = true;
    }
}
