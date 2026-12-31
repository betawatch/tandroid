// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class n1g extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new n1g());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        o1g o1gVar = (o1g) view;
        y1g y1gVar = o1gVar.C0;
        if (y1gVar != null) {
            y1gVar.h.remove(o1gVar);
        }
        ValueAnimator valueAnimator = o1gVar.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        o1gVar.D0 = 1.0f;
        o1gVar.H.setAlpha(1.0f);
        o1gVar.B0 = (wud) affVar.H;
        o1gVar.C0 = (y1g) affVar.I;
        ftc ftcVar = new ftc();
        ftcVar.gift = o1gVar.B0.gift;
        o1gVar.k(false, true, 0.0f);
        o1gVar.i(ftcVar, true, false);
        y1g y1gVar2 = o1gVar.C0;
        if (y1gVar2 != null) {
            y1gVar2.i(o1gVar);
        }
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        o1g o1gVar = new o1g(i, wueVar, context);
        o1gVar.D0 = 1.0f;
        o1gVar.setStateListAnimator(null);
        o1gVar.setWillNotDraw(false);
        return o1gVar;
    }

    @Override // zef
    public final boolean e(aff affVar, aff affVar2) {
        return TextUtils.equals(((wud) affVar.H).address, ((wud) affVar2.H).address);
    }

    @Override // zef
    public final boolean f() {
        return true;
    }
}
