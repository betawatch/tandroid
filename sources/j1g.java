// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class j1g extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new j1g());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        k1g k1gVar = (k1g) view;
        u1g u1gVar = k1gVar.C0;
        if (u1gVar != null) {
            u1gVar.h.remove(k1gVar);
        }
        ValueAnimator valueAnimator = k1gVar.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        k1gVar.D0 = 1.0f;
        k1gVar.H.setAlpha(1.0f);
        k1gVar.B0 = (bvd) zefVar.H;
        k1gVar.C0 = (u1g) zefVar.I;
        ctc ctcVar = new ctc();
        ctcVar.gift = k1gVar.B0.gift;
        k1gVar.k(false, true, 0.0f);
        k1gVar.i(ctcVar, true, false);
        u1g u1gVar2 = k1gVar.C0;
        if (u1gVar2 != null) {
            u1gVar2.i(k1gVar);
        }
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        k1g k1gVar = new k1g(i, aveVar, context);
        k1gVar.D0 = 1.0f;
        k1gVar.setStateListAnimator(null);
        k1gVar.setWillNotDraw(false);
        return k1gVar;
    }

    @Override // yef
    public final boolean e(zef zefVar, zef zefVar2) {
        return TextUtils.equals(((bvd) zefVar.H).address, ((bvd) zefVar2.H).address);
    }

    @Override // yef
    public final boolean f() {
        return true;
    }
}
