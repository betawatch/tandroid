// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class nza extends rgc {
    static {
        rgc.h(new nza());
    }

    public static sgc i(int i, mza mzaVar) {
        sgc L = sgc.L(nza.class);
        L.v = 1;
        L.A = i;
        L.H = mzaVar;
        return L;
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        String str;
        oza ozaVar = (oza) view;
        mza mzaVar = (mza) sgcVar.H;
        int i = sgcVar.A;
        Integer[] numArr = new Integer[1];
        ozaVar.s = i == 0;
        lf0 lf0Var = ozaVar.d;
        TextView textView = ozaVar.e;
        r25 r25Var = ozaVar.c;
        ozaVar.w = mzaVar;
        if (i == 0) {
            r25Var.e(null);
            r25Var.f(null);
            TL_stars.starGiftAttributeModel stargiftattributemodel = mzaVar.c;
            textView.setText(stargiftattributemodel.name);
            ozaVar.b(80, sgcVar.H, stargiftattributemodel.document, true);
            lf0Var.setColorFilter(null);
            r25Var.B = nwb.Di;
            str = h3b.u1(stargiftattributemodel.rarity, numArr);
        } else if (i == 1) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = mzaVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern = mzaVar.b;
            r25Var.e(stargiftattributebackdrop);
            r25Var.f(stargiftattributepattern);
            r25Var.B = nwb.d6;
            textView.setText(stargiftattributebackdrop.name);
            ozaVar.b(48, sgcVar.H, stargiftattributepattern.document, false);
            lf0Var.setColorFilter(new PorterDuffColorFilter(vo2.o(stargiftattributebackdrop.pattern_color, 64), PorterDuff.Mode.SRC_IN));
            str = h3b.u1(stargiftattributebackdrop.rarity, numArr);
        } else if (i == 2) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = mzaVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern2 = mzaVar.b;
            r25Var.e(stargiftattributebackdrop2);
            r25Var.f(stargiftattributepattern2);
            r25Var.B = nwb.d6;
            textView.setText(stargiftattributepattern2.name);
            ozaVar.b(64, sgcVar.H, stargiftattributepattern2.document, false);
            lf0Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            str = h3b.u1(stargiftattributepattern2.rarity, numArr);
        } else {
            str = "";
        }
        if (i == 0) {
            lxb.X(textView, nwb.j5, ozaVar.a);
        } else {
            lxb.q(textView);
            textView.setTextColor(-1);
        }
        ozaVar.f.setText(str);
        ozaVar.h = numArr[0];
        ozaVar.a();
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new oza(context, iwbVar);
    }
}
