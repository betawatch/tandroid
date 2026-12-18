// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class d32 extends yz3 {
    public final /* synthetic */ d42 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d32(d42 d42Var, Context context, m32 m32Var, f6c f6cVar) {
        super(context, m32Var, null, 1, true, f6cVar);
        this.g0 = d42Var;
    }

    @Override // yz3
    public final void g() {
        super.g();
        i84 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.A0 = false;
            emojiView.z2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.g0.W.e);
        }
    }

    @Override // yz3
    public final void j(ActionMode actionMode, Menu menu) {
        e eVar = this.g0.n1;
        if (eVar instanceof zw1) {
            zw1.K6(menu, ((zw1) eVar).h, true, true, true, true);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        d42 d42Var = this.g0;
        d32 d32Var = d42Var.b2;
        if (!d42Var.D2) {
            if (motionEvent.getX() <= d32Var.getEditText().getLeft() || motionEvent.getX() >= d32Var.getEditText().getRight() || motionEvent.getY() <= d32Var.getEditText().getTop() || motionEvent.getY() >= d32Var.getEditText().getBottom()) {
                d42Var.A0(d32Var.getEditText(), false);
            } else {
                d42Var.A0(d32Var.getEditText(), true);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.g0.w1();
    }

    @Override // yz3
    public final void r() {
        this.g0.i1();
    }

    @Override // yz3
    public final void t(int i, int i2) {
        d42 d42Var = this.g0;
        d42Var.w1();
        if (d42Var.k1) {
            d42Var.Z0(i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim()));
        }
    }

    @Override // yz3
    public final void x() {
        this.g0.t3 = true;
    }
}
