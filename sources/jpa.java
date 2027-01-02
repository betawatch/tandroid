// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jpa extends yef {
    static {
        yef.h(new jpa());
    }

    public static zef i(int i, ipa ipaVar) {
        zef M = zef.M(jpa.class);
        M.v = 1;
        M.A = i;
        M.H = ipaVar;
        return M;
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        String str;
        kpa kpaVar = (kpa) view;
        ipa ipaVar = (ipa) zefVar.H;
        int i = zefVar.A;
        Integer[] numArr = new Integer[1];
        kpaVar.s = i == 0;
        vf0 vf0Var = kpaVar.d;
        TextView textView = kpaVar.e;
        yz4 yz4Var = kpaVar.c;
        kpaVar.w = ipaVar;
        if (i == 0) {
            yz4Var.d(null);
            yz4Var.e(null);
            swc swcVar = ipaVar.c;
            textView.setText(swcVar.name);
            kpaVar.b(80, swcVar.document, zefVar.H, true);
            vf0Var.setColorFilter(null);
            yz4Var.A = eve.xi;
            str = bta.z1(swcVar.rarity, numArr);
        } else if (i == 1) {
            qwc qwcVar = ipaVar.a;
            wwc wwcVar = ipaVar.b;
            yz4Var.d(qwcVar);
            yz4Var.e(wwcVar);
            yz4Var.A = eve.X5;
            textView.setText(qwcVar.name);
            kpaVar.b(48, wwcVar.document, zefVar.H, false);
            vf0Var.setColorFilter(new PorterDuffColorFilter(im2.p(qwcVar.pattern_color, 64), PorterDuff.Mode.SRC_IN));
            str = bta.z1(qwcVar.rarity, numArr);
        } else if (i == 2) {
            qwc qwcVar2 = ipaVar.a;
            wwc wwcVar2 = ipaVar.b;
            yz4Var.d(qwcVar2);
            yz4Var.e(wwcVar2);
            yz4Var.A = eve.X5;
            textView.setText(wwcVar2.name);
            kpaVar.b(64, wwcVar2.document, zefVar.H, false);
            vf0Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            str = bta.z1(wwcVar2.rarity, numArr);
        } else {
            str = "";
        }
        if (i == 0) {
            fwe.X(textView, eve.d5, kpaVar.a);
        } else {
            fwe.q(textView);
            textView.setTextColor(-1);
        }
        kpaVar.f.setText(str);
        kpaVar.h = numArr[0];
        kpaVar.a();
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new kpa(context, aveVar);
    }
}
