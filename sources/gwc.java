// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class gwc extends TextView {
    public final hqc a;
    public final /* synthetic */ a75 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gwc(Context context, a75 a75Var) {
        super(context);
        this.b = a75Var;
        this.a = new hqc(this, (byte) 13);
    }

    public final void a() {
        hqc hqcVar = this.a;
        removeCallbacks(hqcVar);
        int k = this.b.k();
        setText(k > 0 ? qf6.a0(null, null, 2131742574, a75.a(k)) : qf6.M0(2131742573, null));
        if (k <= 0 || !isAttachedToWindow()) {
            return;
        }
        postDelayed(hqcVar, 1000L);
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
