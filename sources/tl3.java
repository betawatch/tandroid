// default package

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tl3 implements zl3, q79 {
    public final /* synthetic */ uw9 a;

    public /* synthetic */ tl3(uw9 uw9Var) {
        this.a = uw9Var;
    }

    @Override // zl3
    public final void c(xj6 xj6Var, ArrayList arrayList) {
        uw9 uw9Var = this.a;
        int i = uw9Var.w0;
        uw9Var.x0 = arrayList;
        uw9Var.B0 = xj6Var;
        for (int i2 = 0; i2 < uw9Var.x0.size(); i2++) {
            am3 am3Var = (am3) uw9Var.x0.get(i2);
            TLObject tLObject = am3Var.a;
            if (tLObject instanceof w8d) {
                rd7.w1(i).n4((w8d) am3Var.a, true, false);
            } else if (tLObject instanceof jlb) {
                rd7.w1(i).f4(true, (jlb) am3Var.a);
            } else if (tLObject instanceof eub) {
                rd7.w1(i).k4((eub) am3Var.a, true);
            }
        }
        uw9Var.G(null);
        uw9Var.f();
    }

    @Override // q79
    public final boolean f(int i, View view) {
        w8d b2;
        ki3 ki3Var = this.a.Y;
        if (ki3Var != null) {
            Long l = (Long) view.getTag();
            long longValue = l.longValue();
            dk3 dk3Var = ki3Var.a;
            if (dk3Var.getParentActivity() != null && (b2 = dk3Var.getMessagesController().b2(l)) != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dk3Var.getParentActivity());
                String M0 = md6.M0(2131752158, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = pm.X2(md6.a0("ChatHintsDeleteAlert", null, 2131752159, wu2.m(0, b2.first_name, b2.last_name)));
                alertDialog$Builder.j(md6.M0(2131744238, null), new tz1((Object) ki3Var, longValue, (byte) 2));
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                dk3Var.showDialog(bfVar);
                TextView textView = (TextView) bfVar.d(-1);
                if (textView != null) {
                    fwe.X(textView, eve.k7, dk3Var.getResourceProvider());
                }
            }
        }
        return true;
    }
}
