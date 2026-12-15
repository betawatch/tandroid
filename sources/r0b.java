// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class r0b extends yhc {
    static {
        yhc.h(new r0b());
    }

    public static zhc i(int i, q0b q0bVar) {
        zhc M = zhc.M(r0b.class);
        M.v = 1;
        M.A = i;
        M.H = q0bVar;
        return M;
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        String str;
        s0b s0bVar = (s0b) view;
        q0b q0bVar = (q0b) zhcVar.H;
        int i = zhcVar.A;
        Integer[] numArr = new Integer[1];
        s0bVar.s = i == 0;
        mf0 mf0Var = s0bVar.d;
        TextView textView = s0bVar.e;
        e35 e35Var = s0bVar.c;
        s0bVar.w = q0bVar;
        if (i == 0) {
            e35Var.e(null);
            e35Var.f(null);
            TL_stars.starGiftAttributeModel stargiftattributemodel = q0bVar.c;
            textView.setText(stargiftattributemodel.name);
            s0bVar.b(80, zhcVar.H, stargiftattributemodel.document, true);
            mf0Var.setColorFilter(null);
            e35Var.B = vxb.xi;
            str = p4b.v1(stargiftattributemodel.rarity, numArr);
        } else if (i == 1) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = q0bVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern = q0bVar.b;
            e35Var.e(stargiftattributebackdrop);
            e35Var.f(stargiftattributepattern);
            e35Var.B = vxb.X5;
            textView.setText(stargiftattributebackdrop.name);
            s0bVar.b(48, zhcVar.H, stargiftattributepattern.document, false);
            mf0Var.setColorFilter(new PorterDuffColorFilter(hp2.o(stargiftattributebackdrop.pattern_color, 64), PorterDuff.Mode.SRC_IN));
            str = p4b.v1(stargiftattributebackdrop.rarity, numArr);
        } else if (i == 2) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = q0bVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern2 = q0bVar.b;
            e35Var.e(stargiftattributebackdrop2);
            e35Var.f(stargiftattributepattern2);
            e35Var.B = vxb.X5;
            textView.setText(stargiftattributepattern2.name);
            s0bVar.b(64, zhcVar.H, stargiftattributepattern2.document, false);
            mf0Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            str = p4b.v1(stargiftattributepattern2.rarity, numArr);
        } else {
            str = "";
        }
        if (i == 0) {
            xyb.X(textView, vxb.d5, s0bVar.a);
        } else {
            xyb.q(textView);
            textView.setTextColor(-1);
        }
        s0bVar.f.setText(str);
        s0bVar.h = numArr[0];
        s0bVar.a();
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new s0b(context, rxbVar);
    }
}
