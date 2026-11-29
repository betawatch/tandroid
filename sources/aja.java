// default package

import android.content.Context;
import android.graphics.Rect;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class aja extends vx8 {
    public final /* synthetic */ zla x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aja(zla zlaVar, Context context, o8b o8bVar, zia ziaVar) {
        super(context, o8bVar, ziaVar);
        this.x = zlaVar;
    }

    @Override // vx8
    public final void b() {
        eja ejaVar;
        int measuredWidth = getMeasuredWidth();
        int visualHeight = (int) getVisualHeight();
        Rect rect = this.s;
        rect.set(0, 0, measuredWidth, visualHeight);
        setClipBounds(rect);
        invalidate();
        zla zlaVar = this.x;
        uka[] ukaVarArr = zlaVar.n0;
        if (ukaVarArr != null) {
            for (uka ukaVar : ukaVarArr) {
                if (ukaVar != null && (ejaVar = ukaVar.h) != null) {
                    int paddingTop = ejaVar.getPaddingTop();
                    eja ejaVar2 = ukaVar.h;
                    int paddingLeft = ejaVar2.getPaddingLeft();
                    int T = zlaVar.T(ukaVar.F);
                    int paddingRight = ukaVar.h.getPaddingRight();
                    eja ejaVar3 = ukaVar.h;
                    int S = zlaVar.S(zlaVar.s0());
                    ejaVar3.i3 = S;
                    ejaVar2.setPadding(paddingLeft, T, paddingRight, S);
                    int paddingTop2 = paddingTop - ukaVar.h.getPaddingTop();
                    if (paddingTop2 != 0) {
                        hm.J(ukaVar.h, new dia(ukaVar, paddingTop2, (byte) 2));
                    }
                }
                if (ukaVar != null && ukaVar.s != null) {
                    zlaVar.I1(ukaVar);
                }
            }
        }
        el3 el3Var = zlaVar.S0;
        if (el3Var != null) {
            el3Var.setTranslationY(zlaVar.O1);
        }
    }
}
