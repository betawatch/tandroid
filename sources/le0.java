// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class le0 extends ImageView {
    public long a;
    public final /* synthetic */ me0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public le0(me0 me0Var, Activity activity) {
        super(activity);
        this.b = me0Var;
        this.a = 0L;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        mkc mkcVar;
        int action = motionEvent.getAction();
        me0 me0Var = this.b;
        if (action == 0) {
            if (System.currentTimeMillis() < this.a + 350) {
                return false;
            }
            this.a = System.currentTimeMillis();
            me0Var.b = true;
            me0Var.c = false;
            ul.f3(new ne(me0Var, yt7.U5, (byte) 8), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            me0Var.b = false;
            if (!me0Var.c && (mkcVar = me0Var.d) != null) {
                mkcVar.a(Boolean.FALSE);
                try {
                    me0Var.a.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
