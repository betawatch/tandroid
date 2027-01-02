// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class q implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ q(Context context, ave aveVar, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 4;
        this.d = context;
        this.c = aveVar;
        this.b = editTextBoldCursor;
    }

    @Override // yjf
    public final Object a(Object obj) {
        byte b = this.a;
        final byte b2 = 0;
        boolean z = true;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        Object obj2 = this.b;
        Object obj3 = this.c;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                final a1 a1Var = (a1) obj2;
                final ave aveVar = (ave) obj3;
                Context context = (Context) obj4;
                y0 y0Var = (y0) obj;
                afb afbVar = y0Var.e;
                if (!(afbVar instanceof cfb)) {
                    return Boolean.FALSE;
                }
                final cfb cfbVar = (cfb) afbVar;
                uv5 I = uv5.I(a1Var.c, aveVar, y0Var);
                I.Z(eve.Z(pm.M(12.0f), eve.u0(eve.X5, aveVar)));
                I.l(R.drawable.msg_edit, md6.M0(2131754993, null), new Runnable() { // from class: f
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        cfb cfbVar2 = cfbVar;
                        ave aveVar2 = aveVar;
                        a1 a1Var2 = a1Var;
                        switch (b3) {
                            case 0:
                                r0 r0Var = new r0(a1Var2.getContext(), aveVar2);
                                r0Var.d2 = cfbVar2;
                                r0Var.b2 = Long.valueOf(cfbVar2.emoji_id);
                                r0Var.W0();
                                r0Var.U1.setText(r0Var.d2.title);
                                r0Var.V1.setText(r0Var.d2.prompt);
                                r0Var.X1.a(r0Var.d2.author_id != 0, false);
                                r0Var.n1.setTitle(md6.M0(2131754993, null));
                                r0Var.a2.setText(md6.M0(2131754976, null));
                                r0Var.V0();
                                r0Var.h2.O(false);
                                r0Var.f2 = new g(a1Var2, (byte) 2);
                                r0Var.show();
                                break;
                            default:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar2, a1Var2.getContext());
                                String M0 = md6.M0(2131754995, null);
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.V = M0;
                                bfVar.X = md6.M0(2131754994, null);
                                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                alertDialog$Builder.j(md6.M0(2131751521, null), new n(a1Var2, cfbVar2, (byte) 0));
                                alertDialog$Builder.c(-1);
                                alertDialog$Builder.o();
                                break;
                        }
                    }
                }, cfbVar.creator);
                I.b(R.drawable.msg_share, md6.M0(2131754980, null), new v97(a1Var, cfbVar, context, aveVar, (byte) 5), false);
                I.m(R.drawable.msg_delete, new he2(a1Var, cfbVar, (byte) 15), md6.M0(2131754982, null), !cfbVar.creator, true);
                boolean z2 = cfbVar.creator;
                String M0 = md6.M0(2131754995, null);
                final char c4 = c == true ? 1 : 0;
                I.m(R.drawable.msg_delete, new Runnable() { // from class: f
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = c4;
                        cfb cfbVar2 = cfbVar;
                        ave aveVar2 = aveVar;
                        a1 a1Var2 = a1Var;
                        switch (b3) {
                            case 0:
                                r0 r0Var = new r0(a1Var2.getContext(), aveVar2);
                                r0Var.d2 = cfbVar2;
                                r0Var.b2 = Long.valueOf(cfbVar2.emoji_id);
                                r0Var.W0();
                                r0Var.U1.setText(r0Var.d2.title);
                                r0Var.V1.setText(r0Var.d2.prompt);
                                r0Var.X1.a(r0Var.d2.author_id != 0, false);
                                r0Var.n1.setTitle(md6.M0(2131754993, null));
                                r0Var.a2.setText(md6.M0(2131754976, null));
                                r0Var.V0();
                                r0Var.h2.O(false);
                                r0Var.f2 = new g(a1Var2, (byte) 2);
                                r0Var.show();
                                break;
                            default:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar2, a1Var2.getContext());
                                String M02 = md6.M0(2131754995, null);
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.V = M02;
                                bfVar.X = md6.M0(2131754994, null);
                                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                alertDialog$Builder.j(md6.M0(2131751521, null), new n(a1Var2, cfbVar2, (byte) 0));
                                alertDialog$Builder.c(-1);
                                alertDialog$Builder.o();
                                break;
                        }
                    }
                }, M0, z2, true);
                I.c0();
                return Boolean.TRUE;
            case 1:
                View view = (View) obj;
                n57 n57Var = ((wj8) obj4).b;
                return rj8.d(view, (String) obj2, (String) obj3, n57Var.I0(), n57Var);
            case 2:
                q08 q08Var = (q08) obj2;
                boolean[] zArr = (boolean[]) obj3;
                h08 h08Var = (h08) obj4;
                ey0 ey0Var = h08Var.c;
                Integer num = (Integer) obj;
                m08 m08Var = q08Var.v0;
                fm5 fm5Var = q08Var.m1;
                if (num.intValue() == 0) {
                    zArr[0] = false;
                    q08Var.F0(null, new zu4((Object) q08Var, (byte) 27));
                    return Boolean.TRUE;
                }
                if (num.intValue() == 5) {
                    zArr[0] = false;
                    s6i.c(R.raw.permission_request_location, 2131746834, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new va(new va(new m55((Object) q08Var, (Object) h08Var, (byte) 20), z, (byte) 10), c3 == true ? 1 : 0, (byte) 11));
                    return Boolean.FALSE;
                }
                if (num.intValue() == 6) {
                    bd1 bd1Var = q08Var.Q1;
                    if (bd1Var != null) {
                        bd1Var.a();
                    }
                    return Boolean.TRUE;
                }
                if (num.intValue() == 2) {
                    h08Var.dismiss();
                    e9b e9bVar = ((j8b) q08Var).k2;
                    e9bVar.g1.P.b(true);
                    e9bVar.v();
                    e9bVar.s(true);
                    e9bVar.d(true);
                    return Boolean.TRUE;
                }
                byte b3 = 3;
                if (num.intValue() == 1) {
                    zArr[0] = false;
                    h1a h1aVar = new h1a(q08Var.getContext(), false, null, new w57(q08Var, (byte) 9), new e53());
                    h1aVar.m(new tz7(q08Var, b3));
                    h1aVar.show();
                    return Boolean.TRUE;
                }
                if (num.intValue() == 3) {
                    q08Var.V1 = true;
                    q08Var.U(q08Var.c0(true));
                    return Boolean.TRUE;
                }
                if (num.intValue() != 4) {
                    return Boolean.FALSE;
                }
                if (!yhf.h(q08Var.l1).p()) {
                    try {
                        ey0Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                    new d41(ey0Var, fm5Var).Q(R.raw.star_premium_2, 36, pm.S2(md6.M0(2131744014, null), -1, 2, new tz7(q08Var, c2 == true ? 1 : 0), null)).k(true);
                    return Boolean.FALSE;
                }
                int i = 0;
                for (int i2 = 0; i2 < m08Var.getChildCount(); i2++) {
                    if (m08Var.getChildAt(i2) instanceof a86) {
                        i++;
                    }
                }
                if (i >= 3) {
                    new d41(ey0Var, fm5Var).I(R.raw.linkbroken, md6.M0(2131744017, null), md6.G(3, "StoryLinkLimitMessage", new Object[0])).k(true);
                    return Boolean.FALSE;
                }
                zArr[0] = false;
                q08Var.E0(null);
                h08Var.dismiss();
                return Boolean.TRUE;
            case 3:
                a89 a89Var = (a89) obj2;
                yjf yjfVar = (yjf) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj4;
                View view2 = (View) obj;
                try {
                    if (view2.getParent() != a89Var) {
                        return Boolean.FALSE;
                    }
                    Boolean bool = (Boolean) yjfVar.a(view2);
                    boolean booleanValue = bool.booleanValue();
                    z89 W = a89Var.W(view2);
                    if (W != null) {
                        sparseIntArray.put(W.f, booleanValue ? 1 : 0);
                    }
                    return bool;
                } catch (Exception unused2) {
                    return Boolean.FALSE;
                }
            default:
                ave aveVar2 = (ave) obj3;
                Long l = (Long) obj;
                TextView textView = new TextView((Context) obj4);
                textView.setGravity(17);
                textView.setTextSize(1, 13.0f);
                textView.setTypeface(pm.o());
                int i3 = eve.xi;
                fwe.X(textView, i3, aveVar2);
                ShapeDrawable Z = eve.Z(pm.M(13.0f), eve.q1(0.15f, eve.u0(i3, aveVar2)));
                bwe K = fwe.K(0.15f, i3);
                textView.setBackground(Z);
                fwe.j(textView, Z, K, null, aveVar2);
                textView.setText(oxa.Z0(oxa.S0(l.longValue()) + " 💎", 0.75f));
                bai.a(textView);
                textView.setOnClickListener(new pr8((EditTextBoldCursor) obj2, l, (byte) 16));
                return textView;
        }
    }

    public /* synthetic */ q(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
