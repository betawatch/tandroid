// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class v02 extends w02 {
    public byte b;
    public final /* synthetic */ f12 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v02(f12 f12Var, Context context) {
        super(context);
        this.c = f12Var;
        setWillNotDraw(false);
        setFocusable(true);
        ave aveVar = f12Var.a;
        r25 r25Var = new r25(context);
        r25Var.d = aveVar;
        r25Var.U = true;
        r25Var.a0 = true;
        TextView textView = r25Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        r25Var.b(false);
        r25Var.b.setLayoutParams(f2i.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        r25Var.x = eve.u0(eve.Ll, aveVar);
        r25Var.s = eve.u0(eve.Jl, aveVar);
        r25Var.w = eve.u0(eve.Kl, aveVar);
        r25Var.a();
        this.a = r25Var;
        addView(r25Var, f2i.c(-1.0f, -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, String str, q25 q25Var) {
        this.a.setText(str);
        this.a.setTabAnimation(q25Var);
        this.b = i;
    }

    public final void b(boolean z) {
        this.a.f(((long) this.b) == this.c.i2, z);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        b(false);
    }
}
