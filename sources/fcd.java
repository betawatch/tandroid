// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class fcd extends TextView {
    public final z5d a;
    public final /* synthetic */ hf5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fcd(Context context, hf5 hf5Var) {
        super(context);
        this.b = hf5Var;
        this.a = new z5d(this, (byte) 12);
    }

    public final void a() {
        z5d z5dVar = this.a;
        removeCallbacks(z5dVar);
        int n = this.b.n();
        setText(n > 0 ? uo6.a0(null, null, 2131742379, hf5.c(n)) : uo6.M0(2131742378, null));
        if (n <= 0 || !isAttachedToWindow()) {
            return;
        }
        postDelayed(z5dVar, 1000L);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.a);
        super.onDetachedFromWindow();
    }
}
