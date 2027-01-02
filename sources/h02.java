// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class h02 extends zu3 {
    public final /* synthetic */ f12 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h02(f12 f12Var, Context context, p02 p02Var, ave aveVar) {
        super(context, p02Var, null, 1, true, aveVar);
        this.g0 = f12Var;
    }

    @Override // zu3
    public final void g() {
        super.g();
        d24 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.A0 = false;
            emojiView.z2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.g0.W.e);
        }
    }

    @Override // zu3
    public final void j(ActionMode actionMode, Menu menu) {
        e eVar = this.g0.n1;
        if (eVar instanceof ku1) {
            ku1.M6(menu, ((ku1) eVar).h, true, true, true, true);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        f12 f12Var = this.g0;
        h02 h02Var = f12Var.b2;
        if (!f12Var.D2) {
            if (motionEvent.getX() <= h02Var.getEditText().getLeft() || motionEvent.getX() >= h02Var.getEditText().getRight() || motionEvent.getY() <= h02Var.getEditText().getTop() || motionEvent.getY() >= h02Var.getEditText().getBottom()) {
                f12Var.A0(h02Var.getEditText(), false);
            } else {
                f12Var.A0(h02Var.getEditText(), true);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.g0.w1();
    }

    @Override // zu3
    public final void r() {
        this.g0.i1();
    }

    @Override // zu3
    public final void t(int i, int i2) {
        f12 f12Var = this.g0;
        f12Var.w1();
        if (f12Var.k1) {
            f12Var.Z0(i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim()));
        }
    }

    @Override // zu3
    public final void x() {
        this.g0.t3 = true;
    }
}
