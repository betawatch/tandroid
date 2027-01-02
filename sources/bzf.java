// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class bzf extends TextView {
    public final fpf a;
    public final /* synthetic */ l65 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bzf(Context context, l65 l65Var) {
        super(context);
        this.b = l65Var;
        this.a = new fpf(this, (byte) 17);
    }

    public final void a() {
        fpf fpfVar = this.a;
        removeCallbacks(fpfVar);
        int o = this.b.o();
        setText(o > 0 ? md6.a0(null, null, 2131742280, l65.c(o)) : md6.M0(2131742279, null));
        if (o <= 0 || !isAttachedToWindow()) {
            return;
        }
        postDelayed(fpfVar, 1000L);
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
