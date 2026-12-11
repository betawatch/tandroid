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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class r implements ykc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ r(Context context, ewb ewbVar, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 4;
        this.d = context;
        this.c = ewbVar;
        this.b = editTextBoldCursor;
    }

    @Override // ykc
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
                final b1 b1Var = (b1) obj2;
                final ewb ewbVar = (ewb) obj3;
                Context context = (Context) obj4;
                z0 z0Var = (z0) obj;
                TL_aicompose.AiComposeTone aiComposeTone = z0Var.e;
                if (!(aiComposeTone instanceof TL_aicompose.TL_aiComposeTone)) {
                    return Boolean.FALSE;
                }
                final TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
                uz5 I = uz5.I(b1Var.c, ewbVar, z0Var);
                I.Z(jwb.b0(am.M(12.0f), jwb.w0(jwb.d6, ewbVar)));
                I.l(R.drawable.msg_edit, jh6.M0(2131754993, null), new Runnable() { // from class: g
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                        ewb ewbVar2 = ewbVar;
                        b1 b1Var2 = b1Var;
                        switch (b3) {
                            case 0:
                                s0 s0Var = new s0(b1Var2.getContext(), ewbVar2);
                                s0Var.a2 = tL_aiComposeTone2;
                                s0Var.Y1 = Long.valueOf(tL_aiComposeTone2.emoji_id);
                                s0Var.V0();
                                s0Var.R1.setText(s0Var.a2.title);
                                s0Var.S1.setText(s0Var.a2.prompt);
                                s0Var.U1.a(s0Var.a2.author_id != 0, false);
                                s0Var.k1.setTitle(jh6.M0(2131754993, null));
                                s0Var.X1.setText(jh6.M0(2131754976, null));
                                s0Var.U0();
                                s0Var.e2.O(false);
                                s0Var.c2 = new h(b1Var2, (byte) 2);
                                s0Var.show();
                                break;
                            default:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar2, b1Var2.getContext());
                                String M0 = jh6.M0(2131754995, null);
                                ce ceVar = alertDialog$Builder.a;
                                ceVar.S = M0;
                                ceVar.U = jh6.M0(2131754994, null);
                                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                alertDialog$Builder.j(jh6.M0(2131751557, null), new o(b1Var2, tL_aiComposeTone2, (byte) 0));
                                alertDialog$Builder.c(-1);
                                alertDialog$Builder.o();
                                break;
                        }
                    }
                }, tL_aiComposeTone.creator);
                I.b(R.drawable.msg_share, jh6.M0(2131754980, null), new bf7(b1Var, tL_aiComposeTone, context, ewbVar, (byte) 5), false);
                I.m(R.drawable.msg_delete, new tg2(b1Var, tL_aiComposeTone, (byte) 15), jh6.M0(2131754982, null), !tL_aiComposeTone.creator, true);
                boolean z2 = tL_aiComposeTone.creator;
                String M0 = jh6.M0(2131754995, null);
                final char c4 = c == true ? 1 : 0;
                I.m(R.drawable.msg_delete, new Runnable() { // from class: g
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = c4;
                        TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                        ewb ewbVar2 = ewbVar;
                        b1 b1Var2 = b1Var;
                        switch (b3) {
                            case 0:
                                s0 s0Var = new s0(b1Var2.getContext(), ewbVar2);
                                s0Var.a2 = tL_aiComposeTone2;
                                s0Var.Y1 = Long.valueOf(tL_aiComposeTone2.emoji_id);
                                s0Var.V0();
                                s0Var.R1.setText(s0Var.a2.title);
                                s0Var.S1.setText(s0Var.a2.prompt);
                                s0Var.U1.a(s0Var.a2.author_id != 0, false);
                                s0Var.k1.setTitle(jh6.M0(2131754993, null));
                                s0Var.X1.setText(jh6.M0(2131754976, null));
                                s0Var.U0();
                                s0Var.e2.O(false);
                                s0Var.c2 = new h(b1Var2, (byte) 2);
                                s0Var.show();
                                break;
                            default:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar2, b1Var2.getContext());
                                String M02 = jh6.M0(2131754995, null);
                                ce ceVar = alertDialog$Builder.a;
                                ceVar.S = M02;
                                ceVar.U = jh6.M0(2131754994, null);
                                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                alertDialog$Builder.j(jh6.M0(2131751557, null), new o(b1Var2, tL_aiComposeTone2, (byte) 0));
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
                ca7 ca7Var = ((yo8) obj4).b;
                return to8.d(view, (String) obj2, (String) obj3, ca7Var.F0(), ca7Var);
            case 2:
                m48 m48Var = (m48) obj2;
                boolean[] zArr = (boolean[]) obj3;
                a48 a48Var = (a48) obj4;
                my0 my0Var = a48Var.c;
                Integer num = (Integer) obj;
                g48 g48Var = m48Var.r0;
                gq5 gq5Var = m48Var.g1;
                if (num.intValue() == 0) {
                    zArr[0] = false;
                    m48Var.F0(null, new qx4((Object) m48Var, (byte) 27));
                    return Boolean.TRUE;
                }
                if (num.intValue() == 5) {
                    zArr[0] = false;
                    t4f.c(R.raw.permission_request_location, 2131746960, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new ua((byte) 11, new ua((byte) 10, new t75(m48Var, a48Var, (byte) 19), z), c3 == true ? 1 : 0));
                    return Boolean.FALSE;
                }
                if (num.intValue() == 6) {
                    qd1 qd1Var = m48Var.K1;
                    if (qd1Var != null) {
                        qd1Var.a();
                    }
                    return Boolean.TRUE;
                }
                if (num.intValue() == 2) {
                    a48Var.dismiss();
                    bkb bkbVar = ((fjb) m48Var).e2;
                    bkbVar.d1.M.b(true);
                    bkbVar.v();
                    bkbVar.s(true);
                    bkbVar.d(true);
                    return Boolean.TRUE;
                }
                byte b3 = 3;
                if (num.intValue() == 1) {
                    zArr[0] = false;
                    i9a i9aVar = new i9a(m48Var.getContext(), false, null, new vn7(m48Var, (byte) 7), new e83());
                    i9aVar.n(new o38(m48Var, b3));
                    i9aVar.show();
                    return Boolean.TRUE;
                }
                if (num.intValue() == 3) {
                    m48Var.P1 = true;
                    m48Var.U(m48Var.c0(true));
                    return Boolean.TRUE;
                }
                if (num.intValue() != 4) {
                    return Boolean.FALSE;
                }
                if (!djc.h(m48Var.f1).p()) {
                    try {
                        my0Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                    new m41(my0Var, gq5Var).Q(R.raw.star_premium_2, 36, am.Q2(jh6.M0(2131744208, null), -1, 2, new o38(m48Var, c2 == true ? 1 : 0), null)).k(true);
                    return Boolean.FALSE;
                }
                int i = 0;
                for (int i2 = 0; i2 < g48Var.getChildCount(); i2++) {
                    if (g48Var.getChildAt(i2) instanceof kc6) {
                        i++;
                    }
                }
                if (i >= 3) {
                    new m41(my0Var, gq5Var).I(R.raw.linkbroken, jh6.M0(2131744211, null), jh6.G(3, "StoryLinkLimitMessage", new Object[0])).k(true);
                    return Boolean.FALSE;
                }
                zArr[0] = false;
                m48Var.E0(null);
                a48Var.dismiss();
                return Boolean.TRUE;
            case 3:
                ye9 ye9Var = (ye9) obj2;
                ykc ykcVar = (ykc) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj4;
                View view2 = (View) obj;
                try {
                    if (view2.getParent() != ye9Var) {
                        return Boolean.FALSE;
                    }
                    Boolean bool = (Boolean) ykcVar.a(view2);
                    boolean booleanValue = bool.booleanValue();
                    zf9 U = ye9Var.U(view2);
                    if (U != null) {
                        sparseIntArray.put(U.f, booleanValue ? 1 : 0);
                    }
                    return bool;
                } catch (Exception unused2) {
                    return Boolean.FALSE;
                }
            default:
                ewb ewbVar2 = (ewb) obj3;
                Long l = (Long) obj;
                TextView textView = new TextView((Context) obj4);
                textView.setGravity(17);
                textView.setTextSize(1, 13.0f);
                textView.setTypeface(am.o());
                int i3 = jwb.Di;
                hxb.X(textView, i3, ewbVar2);
                ShapeDrawable b0 = jwb.b0(am.M(13.0f), jwb.r1(0.15f, jwb.w0(i3, ewbVar2)));
                dxb K = hxb.K(0.15f, i3);
                textView.setBackground(b0);
                hxb.j(textView, b0, K, null, ewbVar2);
                textView.setText(t7b.S0(t7b.L0(l.longValue()) + " 💎", 0.75f));
                n7f.a(textView);
                textView.setOnClickListener(new gx8((EditTextBoldCursor) obj2, l, (byte) 17));
                return textView;
        }
    }

    public /* synthetic */ r(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
