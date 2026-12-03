// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class gwc extends TextView {
    public final iqc a;
    public final /* synthetic */ z65 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gwc(Context context, z65 z65Var) {
        super(context);
        this.b = z65Var;
        this.a = new iqc(this, (byte) 12);
    }

    public final void a() {
        iqc iqcVar = this.a;
        removeCallbacks(iqcVar);
        int k = this.b.k();
        setText(k > 0 ? pf6.a0(null, null, 2131742577, z65.a(k)) : pf6.M0(2131742576, null));
        if (k <= 0 || !isAttachedToWindow()) {
            return;
        }
        postDelayed(iqcVar, 1000L);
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
