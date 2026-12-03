// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class twa extends lfc {
    public final /* synthetic */ ywa Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public twa(ywa ywaVar, mc9 mc9Var, Context context, int i, rn8 rn8Var, stb stbVar) {
        super(mc9Var, context, i, 0, true, rn8Var, stbVar);
        this.Q = ywaVar;
    }

    @Override // lfc, sc9
    public final void t(pd9 pd9Var, int i) {
        super.t(pd9Var, i);
        View view = pd9Var.a;
        if (view instanceof wwa) {
            wwa wwaVar = (wwa) view;
            uwa uwaVar = wwaVar.w;
            boolean V0 = this.Q.V0(uwaVar);
            wwaVar.c.f(V0, false);
            wwaVar.r.a(V0, false);
            wwaVar.setOnClickListener(new w29(this, uwaVar, (byte) 17));
        }
    }
}
