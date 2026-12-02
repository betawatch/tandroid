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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r implements ric {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ r(Context context, stb stbVar, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 4;
        this.d = context;
        this.c = stbVar;
        this.b = editTextBoldCursor;
    }

    @Override // ric
    public final Object a(Object obj) {
        byte b = this.a;
        byte b2 = 15;
        byte b3 = 17;
        final byte b4 = 0;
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
                final stb stbVar = (stb) obj3;
                Context context = (Context) obj4;
                z0 z0Var = (z0) obj;
                TL_aicompose.AiComposeTone aiComposeTone = z0Var.e;
                if (!(aiComposeTone instanceof TL_aicompose.TL_aiComposeTone)) {
                    return Boolean.FALSE;
                }
                final TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
                cy5 I = cy5.I(b1Var.c, stbVar, z0Var);
                I.Z(xtb.b0(ol.M(12.0f), xtb.v0(xtb.d6, stbVar)));
                I.l(R.drawable.msg_edit, pf6.M0(2131754993, null), new Runnable() { // from class: g
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                        stb stbVar2 = stbVar;
                        b1 b1Var2 = b1Var;
                        switch (b5) {
                            case 0:
                                s0 s0Var = new s0(b1Var2.getContext(), stbVar2);
                                s0Var.a2 = tL_aiComposeTone2;
                                s0Var.Y1 = Long.valueOf(tL_aiComposeTone2.emoji_id);
                                s0Var.V0();
                                s0Var.R1.setText(s0Var.a2.title);
                                s0Var.S1.setText(s0Var.a2.prompt);
                                s0Var.U1.a(s0Var.a2.author_id != 0, false);
                                s0Var.k1.setTitle(pf6.M0(2131754993, null));
                                s0Var.X1.setText(pf6.M0(2131754976, null));
                                s0Var.U0();
                                s0Var.e2.O(false);
                                s0Var.c2 = new h(b1Var2, (byte) 2);
                                s0Var.show();
                                break;
                            default:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar2, b1Var2.getContext());
                                String M0 = pf6.M0(2131754995, null);
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.S = M0;
                                pdVar.U = pf6.M0(2131754994, null);
                                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                                alertDialog$Builder.j(pf6.M0(2131751555, null), new o(b1Var2, tL_aiComposeTone2, (byte) 0));
                                alertDialog$Builder.c(-1);
                                alertDialog$Builder.o();
                                break;
                        }
                    }
                }, tL_aiComposeTone.creator);
                I.b(R.drawable.msg_share, pf6.M0(2131754980, null), new rd7(b1Var, tL_aiComposeTone, context, stbVar, (byte) 5), false);
                I.m(R.drawable.msg_delete, new lg2(b1Var, tL_aiComposeTone, b2), pf6.M0(2131754982, null), !tL_aiComposeTone.creator, true);
                boolean z2 = tL_aiComposeTone.creator;
                String M0 = pf6.M0(2131754995, null);
                final char c4 = c == true ? 1 : 0;
                I.m(R.drawable.msg_delete, new Runnable() { // from class: g
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = c4;
                        TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                        stb stbVar2 = stbVar;
                        b1 b1Var2 = b1Var;
                        switch (b5) {
                            case 0:
                                s0 s0Var = new s0(b1Var2.getContext(), stbVar2);
                                s0Var.a2 = tL_aiComposeTone2;
                                s0Var.Y1 = Long.valueOf(tL_aiComposeTone2.emoji_id);
                                s0Var.V0();
                                s0Var.R1.setText(s0Var.a2.title);
                                s0Var.S1.setText(s0Var.a2.prompt);
                                s0Var.U1.a(s0Var.a2.author_id != 0, false);
                                s0Var.k1.setTitle(pf6.M0(2131754993, null));
                                s0Var.X1.setText(pf6.M0(2131754976, null));
                                s0Var.U0();
                                s0Var.e2.O(false);
                                s0Var.c2 = new h(b1Var2, (byte) 2);
                                s0Var.show();
                                break;
                            default:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar2, b1Var2.getContext());
                                String M02 = pf6.M0(2131754995, null);
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.S = M02;
                                pdVar.U = pf6.M0(2131754994, null);
                                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                                alertDialog$Builder.j(pf6.M0(2131751555, null), new o(b1Var2, tL_aiComposeTone2, (byte) 0));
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
                t87 t87Var = ((nm8) obj4).b;
                return im8.d(view, (String) obj2, (String) obj3, t87Var.F0(), t87Var);
            case 2:
                c28 c28Var = (c28) obj2;
                boolean[] zArr = (boolean[]) obj3;
                r18 r18Var = (r18) obj4;
                by0 by0Var = r18Var.c;
                Integer num = (Integer) obj;
                x18 x18Var = c28Var.L0;
                po5 po5Var = c28Var.A1;
                if (num.intValue() == 0) {
                    zArr[0] = false;
                    c28Var.M0(null, new zw4((Object) c28Var, (byte) 26));
                    return Boolean.TRUE;
                }
                if (num.intValue() == 5) {
                    zArr[0] = false;
                    i2f.c(R.raw.permission_request_location, 2131747016, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new sa((byte) 10, new sa((byte) 9, new u65(c28Var, r18Var, b3), z), c3 == true ? 1 : 0));
                    return Boolean.FALSE;
                }
                if (num.intValue() == 6) {
                    fd1 fd1Var = c28Var.e2;
                    if (fd1Var != null) {
                        fd1Var.a();
                    }
                    return Boolean.TRUE;
                }
                if (num.intValue() == 2) {
                    r18Var.dismiss();
                    ohb ohbVar = ((sgb) c28Var).y2;
                    ohbVar.d1.M.b(true);
                    ohbVar.v();
                    ohbVar.s(true);
                    ohbVar.d(true);
                    return Boolean.TRUE;
                }
                byte b5 = 3;
                if (num.intValue() == 1) {
                    zArr[0] = false;
                    c7a c7aVar = new c7a(c28Var.getContext(), false, null, new lm7(c28Var, (byte) 8), new w73());
                    c7aVar.n(new f18(c28Var, b5));
                    c7aVar.show();
                    return Boolean.TRUE;
                }
                if (num.intValue() == 3) {
                    c28Var.j2 = true;
                    c28Var.c0(c28Var.k0(true));
                    return Boolean.TRUE;
                }
                if (num.intValue() != 4) {
                    return Boolean.FALSE;
                }
                if (!ygc.h(c28Var.z1).p()) {
                    try {
                        by0Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                    new b41(by0Var, po5Var).Q(R.raw.star_premium_2, 36, ol.O2(pf6.M0(2131744275, null), -1, 2, new f18(c28Var, c2 == true ? 1 : 0), null)).k(true);
                    return Boolean.FALSE;
                }
                int i = 0;
                for (int i2 = 0; i2 < x18Var.getChildCount(); i2++) {
                    if (x18Var.getChildAt(i2) instanceof qa6) {
                        i++;
                    }
                }
                if (i >= 3) {
                    new b41(by0Var, po5Var).I(R.raw.linkbroken, pf6.M0(2131744278, null), pf6.G(3, "StoryLinkLimitMessage", new Object[0])).k(true);
                    return Boolean.FALSE;
                }
                zArr[0] = false;
                c28Var.L0(null);
                r18Var.dismiss();
                return Boolean.TRUE;
            case 3:
                mc9 mc9Var = (mc9) obj2;
                ric ricVar = (ric) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj4;
                View view2 = (View) obj;
                try {
                    if (view2.getParent() != mc9Var) {
                        return Boolean.FALSE;
                    }
                    Boolean bool = (Boolean) ricVar.a(view2);
                    boolean booleanValue = bool.booleanValue();
                    pd9 U = mc9Var.U(view2);
                    if (U != null) {
                        sparseIntArray.put(U.f, booleanValue ? 1 : 0);
                    }
                    return bool;
                } catch (Exception unused2) {
                    return Boolean.FALSE;
                }
            default:
                stb stbVar2 = (stb) obj3;
                Long l = (Long) obj;
                TextView textView = new TextView((Context) obj4);
                textView.setGravity(17);
                textView.setTextSize(1, 13.0f);
                textView.setTypeface(ol.o());
                int i3 = xtb.Fi;
                vub.X(textView, i3, stbVar2);
                ShapeDrawable b0 = xtb.b0(ol.M(13.0f), xtb.p1(0.15f, xtb.v0(i3, stbVar2)));
                rub K = vub.K(0.15f, i3);
                textView.setBackground(b0);
                vub.j(textView, b0, K, null, stbVar2);
                textView.setText(f5b.R0(f5b.K0(l.longValue()) + " 💎", 0.75f));
                e5f.a(textView);
                textView.setOnClickListener(new w29((EditTextBoldCursor) obj2, l, b2));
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
