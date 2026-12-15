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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r implements anc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ r(Context context, ayb aybVar, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 4;
        this.d = context;
        this.c = aybVar;
        this.b = editTextBoldCursor;
    }

    @Override // anc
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
                final ayb aybVar = (ayb) obj3;
                Context context = (Context) obj4;
                z0 z0Var = (z0) obj;
                TL_aicompose.AiComposeTone aiComposeTone = z0Var.e;
                if (!(aiComposeTone instanceof TL_aicompose.TL_aiComposeTone)) {
                    return Boolean.FALSE;
                }
                final TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
                t06 I = t06.I(b1Var.c, aybVar, z0Var);
                I.Z(eyb.Y(bm.M(12.0f), eyb.u0(eyb.X5, aybVar)));
                I.l(R.drawable.msg_edit, ii6.M0(2131754993, null), new Runnable() { // from class: g
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                        ayb aybVar2 = aybVar;
                        b1 b1Var2 = b1Var;
                        switch (b3) {
                            case 0:
                                s0 s0Var = new s0(b1Var2.getContext(), aybVar2);
                                s0Var.a2 = tL_aiComposeTone2;
                                s0Var.Y1 = Long.valueOf(tL_aiComposeTone2.emoji_id);
                                s0Var.V0();
                                s0Var.R1.setText(s0Var.a2.title);
                                s0Var.S1.setText(s0Var.a2.prompt);
                                s0Var.U1.a(s0Var.a2.author_id != 0, false);
                                s0Var.k1.setTitle(ii6.M0(2131754993, null));
                                s0Var.X1.setText(ii6.M0(2131754976, null));
                                s0Var.U0();
                                s0Var.e2.O(false);
                                s0Var.c2 = new h(b1Var2, (byte) 2);
                                s0Var.show();
                                break;
                            default:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar2, b1Var2.getContext());
                                String M0 = ii6.M0(2131754995, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M0;
                                deVar.U = ii6.M0(2131754994, null);
                                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                                alertDialog$Builder.j(ii6.M0(2131751557, null), new o(b1Var2, tL_aiComposeTone2, (byte) 0));
                                alertDialog$Builder.c(-1);
                                alertDialog$Builder.o();
                                break;
                        }
                    }
                }, tL_aiComposeTone.creator);
                I.b(R.drawable.msg_share, ii6.M0(2131754980, null), new cg7(b1Var, tL_aiComposeTone, context, aybVar, (byte) 5), false);
                I.m(R.drawable.msg_delete, new ch2(b1Var, tL_aiComposeTone, (byte) 15), ii6.M0(2131754982, null), !tL_aiComposeTone.creator, true);
                boolean z2 = tL_aiComposeTone.creator;
                String M0 = ii6.M0(2131754995, null);
                final char c4 = c == true ? 1 : 0;
                I.m(R.drawable.msg_delete, new Runnable() { // from class: g
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = c4;
                        TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                        ayb aybVar2 = aybVar;
                        b1 b1Var2 = b1Var;
                        switch (b3) {
                            case 0:
                                s0 s0Var = new s0(b1Var2.getContext(), aybVar2);
                                s0Var.a2 = tL_aiComposeTone2;
                                s0Var.Y1 = Long.valueOf(tL_aiComposeTone2.emoji_id);
                                s0Var.V0();
                                s0Var.R1.setText(s0Var.a2.title);
                                s0Var.S1.setText(s0Var.a2.prompt);
                                s0Var.U1.a(s0Var.a2.author_id != 0, false);
                                s0Var.k1.setTitle(ii6.M0(2131754993, null));
                                s0Var.X1.setText(ii6.M0(2131754976, null));
                                s0Var.U0();
                                s0Var.e2.O(false);
                                s0Var.c2 = new h(b1Var2, (byte) 2);
                                s0Var.show();
                                break;
                            default:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar2, b1Var2.getContext());
                                String M02 = ii6.M0(2131754995, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M02;
                                deVar.U = ii6.M0(2131754994, null);
                                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                                alertDialog$Builder.j(ii6.M0(2131751557, null), new o(b1Var2, tL_aiComposeTone2, (byte) 0));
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
                bb7 bb7Var = ((cq8) obj4).b;
                return xp8.d(view, (String) obj2, (String) obj3, bb7Var.F0(), bb7Var);
            case 2:
                s58 s58Var = (s58) obj2;
                boolean[] zArr = (boolean[]) obj3;
                h58 h58Var = (h58) obj4;
                my0 my0Var = h58Var.c;
                Integer num = (Integer) obj;
                n58 n58Var = s58Var.s0;
                er5 er5Var = s58Var.h1;
                if (num.intValue() == 0) {
                    zArr[0] = false;
                    s58Var.F0(null, new hy4((Object) s58Var, (byte) 27));
                    return Boolean.TRUE;
                }
                if (num.intValue() == 5) {
                    zArr[0] = false;
                    z6f.c(R.raw.permission_request_location, 2131746944, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new va((byte) 11, new va((byte) 10, new m85(s58Var, h58Var, (byte) 19), z), c3 == true ? 1 : 0));
                    return Boolean.FALSE;
                }
                if (num.intValue() == 6) {
                    td1 td1Var = s58Var.L1;
                    if (td1Var != null) {
                        td1Var.a();
                    }
                    return Boolean.TRUE;
                }
                if (num.intValue() == 2) {
                    h58Var.dismiss();
                    xlb xlbVar = ((blb) s58Var).f2;
                    xlbVar.d1.M.b(true);
                    xlbVar.v();
                    xlbVar.s(true);
                    xlbVar.d(true);
                    return Boolean.TRUE;
                }
                byte b3 = 3;
                if (num.intValue() == 1) {
                    zArr[0] = false;
                    raa raaVar = new raa(s58Var.getContext(), false, null, new mb7(s58Var, (byte) 9), new s83());
                    raaVar.n(new v48(s58Var, b3));
                    raaVar.show();
                    return Boolean.TRUE;
                }
                if (num.intValue() == 3) {
                    s58Var.Q1 = true;
                    s58Var.U(s58Var.c0(true));
                    return Boolean.TRUE;
                }
                if (num.intValue() != 4) {
                    return Boolean.FALSE;
                }
                if (!glc.h(s58Var.g1).p()) {
                    try {
                        my0Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                    new m41(my0Var, er5Var).Q(R.raw.star_premium_2, 36, bm.Q2(ii6.M0(2131744192, null), -1, 2, new v48(s58Var, c2 == true ? 1 : 0), null)).k(true);
                    return Boolean.FALSE;
                }
                int i = 0;
                for (int i2 = 0; i2 < n58Var.getChildCount(); i2++) {
                    if (n58Var.getChildAt(i2) instanceof jd6) {
                        i++;
                    }
                }
                if (i >= 3) {
                    new m41(my0Var, er5Var).I(R.raw.linkbroken, ii6.M0(2131744195, null), ii6.G(3, "StoryLinkLimitMessage", new Object[0])).k(true);
                    return Boolean.FALSE;
                }
                zArr[0] = false;
                s58Var.E0(null);
                h58Var.dismiss();
                return Boolean.TRUE;
            case 3:
                eg9 eg9Var = (eg9) obj2;
                anc ancVar = (anc) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj4;
                View view2 = (View) obj;
                try {
                    if (view2.getParent() != eg9Var) {
                        return Boolean.FALSE;
                    }
                    Boolean bool = (Boolean) ancVar.a(view2);
                    boolean booleanValue = bool.booleanValue();
                    fh9 V = eg9Var.V(view2);
                    if (V != null) {
                        sparseIntArray.put(V.f, booleanValue ? 1 : 0);
                    }
                    return bool;
                } catch (Exception unused2) {
                    return Boolean.FALSE;
                }
            default:
                ayb aybVar2 = (ayb) obj3;
                Long l = (Long) obj;
                TextView textView = new TextView((Context) obj4);
                textView.setGravity(17);
                textView.setTextSize(1, 13.0f);
                textView.setTypeface(bm.o());
                int i3 = eyb.xi;
                gzb.X(textView, i3, aybVar2);
                ShapeDrawable Y = eyb.Y(bm.M(13.0f), eyb.p1(0.15f, eyb.u0(i3, aybVar2)));
                czb K = gzb.K(0.15f, i3);
                textView.setBackground(Y);
                gzb.j(textView, Y, K, null, aybVar2);
                textView.setText(k9b.S0(k9b.L0(l.longValue()) + " 💎", 0.75f));
                t9f.a(textView);
                textView.setOnClickListener(new ly8((EditTextBoldCursor) obj2, l, (byte) 17));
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
