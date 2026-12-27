// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class g9b extends yae {
    static {
        yae.h(new g9b());
    }

    public static zae i(int i, f9b f9bVar) {
        zae M = zae.M(g9b.class);
        M.v = 1;
        M.A = i;
        M.H = f9bVar;
        return M;
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        String str;
        h9b h9bVar = (h9b) view;
        f9b f9bVar = (f9b) zaeVar.H;
        int i = zaeVar.A;
        Integer[] numArr = new Integer[1];
        h9bVar.s = i == 0;
        vg0 vg0Var = h9bVar.d;
        TextView textView = h9bVar.e;
        n85 n85Var = h9bVar.c;
        h9bVar.w = f9bVar;
        if (i == 0) {
            n85Var.d(null);
            n85Var.e(null);
            TL_stars.starGiftAttributeModel stargiftattributemodel = f9bVar.c;
            textView.setText(stargiftattributemodel.name);
            h9bVar.b(80, zaeVar.H, stargiftattributemodel.document, true);
            vg0Var.setColorFilter(null);
            n85Var.A = fqd.xi;
            str = hdb.y1(stargiftattributemodel.rarity, numArr);
        } else if (i == 1) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = f9bVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern = f9bVar.b;
            n85Var.d(stargiftattributebackdrop);
            n85Var.e(stargiftattributepattern);
            n85Var.A = fqd.X5;
            textView.setText(stargiftattributebackdrop.name);
            h9bVar.b(48, zaeVar.H, stargiftattributepattern.document, false);
            vg0Var.setColorFilter(new PorterDuffColorFilter(fr2.p(stargiftattributebackdrop.pattern_color, 64), PorterDuff.Mode.SRC_IN));
            str = hdb.y1(stargiftattributebackdrop.rarity, numArr);
        } else if (i == 2) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = f9bVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern2 = f9bVar.b;
            n85Var.d(stargiftattributebackdrop2);
            n85Var.e(stargiftattributepattern2);
            n85Var.A = fqd.X5;
            textView.setText(stargiftattributepattern2.name);
            h9bVar.b(64, zaeVar.H, stargiftattributepattern2.document, false);
            vg0Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            str = hdb.y1(stargiftattributepattern2.rarity, numArr);
        } else {
            str = "";
        }
        if (i == 0) {
            hrd.X(textView, fqd.d5, h9bVar.a);
        } else {
            hrd.q(textView);
            textView.setTextColor(-1);
        }
        h9bVar.f.setText(str);
        h9bVar.h = numArr[0];
        h9bVar.a();
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new h9b(context, bqdVar);
    }
}
