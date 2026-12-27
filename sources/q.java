// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q implements fge {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ q(Context context, bqd bqdVar, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 4;
        this.d = context;
        this.c = bqdVar;
        this.b = editTextBoldCursor;
    }

    @Override // fge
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
                final bqd bqdVar = (bqd) obj3;
                Context context = (Context) obj4;
                y0 y0Var = (y0) obj;
                TL_aicompose.AiComposeTone aiComposeTone = y0Var.e;
                if (!(aiComposeTone instanceof TL_aicompose.TL_aiComposeTone)) {
                    return Boolean.FALSE;
                }
                final TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
                w66 I = w66.I(a1Var.c, bqdVar, y0Var);
                I.Z(fqd.Z(an.M(12.0f), fqd.u0(fqd.X5, bqdVar)));
                I.l(R.drawable.msg_edit, oo6.M0(2131754993, null), new Runnable() { // from class: f
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                        bqd bqdVar2 = bqdVar;
                        a1 a1Var2 = a1Var;
                        switch (b3) {
                            case 0:
                                r0 r0Var = new r0(a1Var2.getContext(), bqdVar2);
                                r0Var.d2 = tL_aiComposeTone2;
                                r0Var.b2 = Long.valueOf(tL_aiComposeTone2.emoji_id);
                                r0Var.W0();
                                r0Var.U1.setText(r0Var.d2.title);
                                r0Var.V1.setText(r0Var.d2.prompt);
                                r0Var.X1.a(r0Var.d2.author_id != 0, false);
                                r0Var.n1.setTitle(oo6.M0(2131754993, null));
                                r0Var.a2.setText(oo6.M0(2131754976, null));
                                r0Var.V0();
                                r0Var.h2.O(false);
                                r0Var.f2 = new g(a1Var2, (byte) 2);
                                r0Var.show();
                                break;
                            default:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqdVar2, a1Var2.getContext());
                                String M0 = oo6.M0(2131754995, null);
                                df dfVar = alertDialog$Builder.a;
                                dfVar.V = M0;
                                dfVar.X = oo6.M0(2131754994, null);
                                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                                alertDialog$Builder.j(oo6.M0(2131751521, null), new n(a1Var2, tL_aiComposeTone2, (byte) 0));
                                alertDialog$Builder.c(-1);
                                alertDialog$Builder.o();
                                break;
                        }
                    }
                }, tL_aiComposeTone.creator);
                I.b(R.drawable.msg_share, oo6.M0(2131754980, null), new ol7(a1Var, tL_aiComposeTone, context, bqdVar, (byte) 5), false);
                I.m(R.drawable.msg_delete, new zi2(a1Var, tL_aiComposeTone, (byte) 15), oo6.M0(2131754982, null), !tL_aiComposeTone.creator, true);
                boolean z2 = tL_aiComposeTone.creator;
                String M0 = oo6.M0(2131754995, null);
                final char c4 = c == true ? 1 : 0;
                I.m(R.drawable.msg_delete, new Runnable() { // from class: f
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = c4;
                        TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                        bqd bqdVar2 = bqdVar;
                        a1 a1Var2 = a1Var;
                        switch (b3) {
                            case 0:
                                r0 r0Var = new r0(a1Var2.getContext(), bqdVar2);
                                r0Var.d2 = tL_aiComposeTone2;
                                r0Var.b2 = Long.valueOf(tL_aiComposeTone2.emoji_id);
                                r0Var.W0();
                                r0Var.U1.setText(r0Var.d2.title);
                                r0Var.V1.setText(r0Var.d2.prompt);
                                r0Var.X1.a(r0Var.d2.author_id != 0, false);
                                r0Var.n1.setTitle(oo6.M0(2131754993, null));
                                r0Var.a2.setText(oo6.M0(2131754976, null));
                                r0Var.V0();
                                r0Var.h2.O(false);
                                r0Var.f2 = new g(a1Var2, (byte) 2);
                                r0Var.show();
                                break;
                            default:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqdVar2, a1Var2.getContext());
                                String M02 = oo6.M0(2131754995, null);
                                df dfVar = alertDialog$Builder.a;
                                dfVar.V = M02;
                                dfVar.X = oo6.M0(2131754994, null);
                                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                                alertDialog$Builder.j(oo6.M0(2131751521, null), new n(a1Var2, tL_aiComposeTone2, (byte) 0));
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
                hh7 hh7Var = ((dx8) obj4).b;
                return yw8.d(view, (String) obj2, (String) obj3, hh7Var.I0(), hh7Var);
            case 2:
                sc8 sc8Var = (sc8) obj2;
                boolean[] zArr = (boolean[]) obj3;
                ic8 ic8Var = (ic8) obj4;
                uz0 uz0Var = ic8Var.c;
                Integer num = (Integer) obj;
                oc8 oc8Var = sc8Var.v0;
                uw5 uw5Var = sc8Var.m1;
                if (num.intValue() == 0) {
                    zArr[0] = false;
                    sc8Var.F0(null, new i35((Object) sc8Var, (byte) 27));
                    return Boolean.TRUE;
                }
                if (num.intValue() == 5) {
                    zArr[0] = false;
                    a2h.c(R.raw.permission_request_location, 2131746867, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new va((byte) 11, new va((byte) 10, new de5((Object) sc8Var, (Object) ic8Var, (byte) 21), z), c3 == true ? 1 : 0));
                    return Boolean.FALSE;
                }
                if (num.intValue() == 6) {
                    df1 df1Var = sc8Var.Q1;
                    if (df1Var != null) {
                        df1Var.a();
                    }
                    return Boolean.TRUE;
                }
                if (num.intValue() == 2) {
                    ic8Var.dismiss();
                    nub nubVar = ((rtb) sc8Var).k2;
                    nubVar.g1.P.b(true);
                    nubVar.v();
                    nubVar.s(true);
                    nubVar.d(true);
                    return Boolean.TRUE;
                }
                byte b3 = 3;
                if (num.intValue() == 1) {
                    zArr[0] = false;
                    uia uiaVar = new uia(sc8Var.getContext(), false, null, new sh7(sc8Var, (byte) 9), new ta3());
                    uiaVar.m(new ub8(sc8Var, b3));
                    uiaVar.show();
                    return Boolean.TRUE;
                }
                if (num.intValue() == 3) {
                    sc8Var.V1 = true;
                    sc8Var.U(sc8Var.c0(true));
                    return Boolean.TRUE;
                }
                if (num.intValue() != 4) {
                    return Boolean.FALSE;
                }
                if (!aee.h(sc8Var.l1).p()) {
                    try {
                        uz0Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                    new w51(uz0Var, uw5Var).Q(R.raw.star_premium_2, 36, an.S2(oo6.M0(2131744085, null), -1, 2, new ub8(sc8Var, c2 == true ? 1 : 0), null)).k(true);
                    return Boolean.FALSE;
                }
                int i = 0;
                for (int i2 = 0; i2 < oc8Var.getChildCount(); i2++) {
                    if (oc8Var.getChildAt(i2) instanceof qj6) {
                        i++;
                    }
                }
                if (i >= 3) {
                    new w51(uz0Var, uw5Var).I(R.raw.linkbroken, oo6.M0(2131744088, null), oo6.G(3, "StoryLinkLimitMessage", new Object[0])).k(true);
                    return Boolean.FALSE;
                }
                zArr[0] = false;
                sc8Var.E0(null);
                ic8Var.dismiss();
                return Boolean.TRUE;
            case 3:
                pn9 pn9Var = (pn9) obj2;
                fge fgeVar = (fge) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj4;
                View view2 = (View) obj;
                try {
                    if (view2.getParent() != pn9Var) {
                        return Boolean.FALSE;
                    }
                    Boolean bool = (Boolean) fgeVar.a(view2);
                    boolean booleanValue = bool.booleanValue();
                    qo9 W = pn9Var.W(view2);
                    if (W != null) {
                        sparseIntArray.put(W.f, booleanValue ? 1 : 0);
                    }
                    return bool;
                } catch (Exception unused2) {
                    return Boolean.FALSE;
                }
            default:
                bqd bqdVar2 = (bqd) obj3;
                Long l = (Long) obj;
                TextView textView = new TextView((Context) obj4);
                textView.setGravity(17);
                textView.setTextSize(1, 13.0f);
                textView.setTypeface(an.o());
                int i3 = fqd.xi;
                hrd.X(textView, i3, bqdVar2);
                ShapeDrawable Z = fqd.Z(an.M(13.0f), fqd.q1(0.15f, fqd.u0(i3, bqdVar2)));
                drd K = hrd.K(0.15f, i3);
                textView.setBackground(Z);
                hrd.j(textView, Z, K, null, bqdVar2);
                textView.setText(xhb.Z0(xhb.S0(l.longValue()) + " 💎", 0.75f));
                y4h.a(textView);
                textView.setOnClickListener(new o59((EditTextBoldCursor) obj2, l, (byte) 17));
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
