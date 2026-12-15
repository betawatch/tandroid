// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class v0b extends hic {
    static {
        hic.h(new v0b());
    }

    public static iic i(int i, u0b u0bVar) {
        iic M = iic.M(v0b.class);
        M.v = 1;
        M.A = i;
        M.H = u0bVar;
        return M;
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        String str;
        w0b w0bVar = (w0b) view;
        u0b u0bVar = (u0b) iicVar.H;
        int i = iicVar.A;
        Integer[] numArr = new Integer[1];
        w0bVar.s = i == 0;
        mf0 mf0Var = w0bVar.d;
        TextView textView = w0bVar.e;
        h35 h35Var = w0bVar.c;
        w0bVar.w = u0bVar;
        if (i == 0) {
            h35Var.e(null);
            h35Var.f(null);
            TL_stars.starGiftAttributeModel stargiftattributemodel = u0bVar.c;
            textView.setText(stargiftattributemodel.name);
            w0bVar.b(80, iicVar.H, stargiftattributemodel.document, true);
            mf0Var.setColorFilter(null);
            h35Var.B = eyb.xi;
            str = t4b.v1(stargiftattributemodel.rarity, numArr);
        } else if (i == 1) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = u0bVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern = u0bVar.b;
            h35Var.e(stargiftattributebackdrop);
            h35Var.f(stargiftattributepattern);
            h35Var.B = eyb.X5;
            textView.setText(stargiftattributebackdrop.name);
            w0bVar.b(48, iicVar.H, stargiftattributepattern.document, false);
            mf0Var.setColorFilter(new PorterDuffColorFilter(hp2.o(stargiftattributebackdrop.pattern_color, 64), PorterDuff.Mode.SRC_IN));
            str = t4b.v1(stargiftattributebackdrop.rarity, numArr);
        } else if (i == 2) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = u0bVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern2 = u0bVar.b;
            h35Var.e(stargiftattributebackdrop2);
            h35Var.f(stargiftattributepattern2);
            h35Var.B = eyb.X5;
            textView.setText(stargiftattributepattern2.name);
            w0bVar.b(64, iicVar.H, stargiftattributepattern2.document, false);
            mf0Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            str = t4b.v1(stargiftattributepattern2.rarity, numArr);
        } else {
            str = "";
        }
        if (i == 0) {
            gzb.X(textView, eyb.d5, w0bVar.a);
        } else {
            gzb.q(textView);
            textView.setTextColor(-1);
        }
        w0bVar.f.setText(str);
        w0bVar.h = numArr[0];
        w0bVar.a();
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new w0b(context, aybVar);
    }
}
