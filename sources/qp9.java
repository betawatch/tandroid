// default package

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public abstract class qp9 {
    public static EditTextBoldCursor a(Context context, hvb hvbVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        jwb.X(editTextBoldCursor, lvb.j5, hvbVar);
        editTextBoldCursor.setHintText(str);
        jwb.l(editTextBoldCursor, 34, lvb.H6, hvbVar);
        jwb.l(editTextBoldCursor, 35, lvb.L6, hvbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        jwb.F(editTextBoldCursor, lvb.k6, lvb.l6, lvb.p7, hvbVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        jwb.C(editTextBoldCursor, lvb.lg, hvbVar);
        jwb.l(editTextBoldCursor, 36, lvb.mg, hvbVar);
        return editTextBoldCursor;
    }

    public static ny5 b(ny5 ny5Var, e eVar, final cp9 cp9Var, final boolean z) {
        TL_iv.textButton textbutton;
        rp9 rp9Var = cp9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (rp9Var == null || (textbutton = rp9Var.a) == null) ? null : textbutton.type;
        final byte b = 1;
        if (inlineButtonType == null) {
            final byte b2 = 0;
            ny5Var.b(R.drawable.media_link_24, ag6.M0(2131752183, null), new Runnable() { // from class: mp9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    boolean z2 = z;
                    cp9 cp9Var2 = cp9Var;
                    switch (b3) {
                        case 0:
                            qp9.i(cp9Var2, z2);
                            break;
                        default:
                            qp9.h(cp9Var2, z2);
                            break;
                    }
                }
            }, false);
            ny5Var.b(R.drawable.msg_copy, ag6.M0(2131751724, null), new Runnable() { // from class: mp9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    boolean z2 = z;
                    cp9 cp9Var2 = cp9Var;
                    switch (b3) {
                        case 0:
                            qp9.i(cp9Var2, z2);
                            break;
                        default:
                            qp9.h(cp9Var2, z2);
                            break;
                    }
                }
            }, false);
            ny5Var.b(R.drawable.left_status_profile, ag6.M0(2131745670, null), new dw6((Object) eVar, (Object) cp9Var, z, (byte) 18), false);
            ny5Var.c0();
            return ny5Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            i(cp9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            h(cp9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            cp9Var.f.q3(true);
            k(eVar, z, new np9(cp9Var, (byte) 2));
        }
        return null;
    }

    public static ny5 c(ny5 ny5Var, e eVar, final Context context, final hvb hvbVar, final ap9 ap9Var, final boolean z) {
        int i = ap9Var.b;
        TL_iv.pageBlockButtonRow d = ap9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        if (inlineButtonType == null) {
            final byte b = 0;
            ny5Var.b(R.drawable.media_link_24, ag6.M0(2131752183, null), new Runnable() { // from class: op9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z2 = z;
                    ap9 ap9Var2 = ap9Var;
                    hvb hvbVar2 = hvbVar;
                    Context context2 = context;
                    switch (b2) {
                        case 0:
                            qp9.e(context2, hvbVar2, ap9Var2, z2);
                            break;
                        default:
                            qp9.d(context2, hvbVar2, ap9Var2, z2);
                            break;
                    }
                }
            }, false);
            final byte b2 = 1;
            ny5Var.b(R.drawable.msg_copy, ag6.M0(2131751724, null), new Runnable() { // from class: op9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z2 = z;
                    ap9 ap9Var2 = ap9Var;
                    hvb hvbVar2 = hvbVar;
                    Context context2 = context;
                    switch (b22) {
                        case 0:
                            qp9.e(context2, hvbVar2, ap9Var2, z2);
                            break;
                        default:
                            qp9.d(context2, hvbVar2, ap9Var2, z2);
                            break;
                    }
                }
            }, false);
            ny5Var.b(R.drawable.left_status_profile, ag6.M0(2131745670, null), new kf7(eVar, (Object) context, (Object) hvbVar, (Object) ap9Var, z, (byte) 17), false);
            ny5Var.c0();
            return ny5Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            e(context, hvbVar, ap9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            d(context, hvbVar, ap9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            f(eVar, context, hvbVar, ap9Var, z);
        }
        return null;
    }

    public static void d(Context context, hvb hvbVar, ap9 ap9Var, boolean z) {
        boolean c = ap9Var.c();
        int i = ap9Var.b;
        TL_iv.pageBlockButtonRow d = ap9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, hvbVar, ap9Var, z, ag6.M0(c ? 2131745673 : 2131745677, null), ag6.M0(2131745681, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : "", new lp9(ap9Var, (byte) 2));
    }

    public static void e(Context context, hvb hvbVar, ap9 ap9Var, boolean z) {
        boolean c = ap9Var.c();
        int i = ap9Var.b;
        TL_iv.pageBlockButtonRow d = ap9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, hvbVar, ap9Var, z, ag6.M0(c ? 2131745672 : 2131745676, null), ag6.M0(2131745679, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://", new lp9(ap9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, hvb hvbVar, ap9 ap9Var, boolean z) {
        boolean c = ap9Var.c();
        LinearLayout i = io9.i(context, 1);
        int i2 = 0;
        i.setPadding(pl.M(24.0f), 0, pl.M(24.0f), 0);
        String M0 = ag6.M0(2131745680, null);
        int i3 = ap9Var.b;
        TL_iv.pageBlockButtonRow d = ap9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i3 < 0 || i3 >= d.buttons.size()) ? null : d.buttons.get(i3);
        EditTextBoldCursor a = a(context, hvbVar, M0, pageButton == null ? "" : bt9.l(pageButton.text));
        i.addView(a, j0f.o(-1, 64));
        ag7 ag7Var = new ag7((Object) a, (Object) eVar, z, (Object) ap9Var, (byte) 13);
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, hvbVar, context) : new vd(0, hvbVar, context);
        String M02 = ag6.M0(c ? 2131745671 : 2131745675, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M02;
        alertDialog$Builder.n(i);
        alertDialog$Builder.j(ag6.M0(2131747505, null), new ig(c, (Object) ag7Var, (Object) a, (Object) ap9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(ag6.M0(2131745678, null), new pl9(ag7Var, (byte) 5));
            String M03 = ag6.M0(2131751555, null);
            lp9 lp9Var = new lp9(ap9Var, (byte) 1);
            qdVar.q0 = M03;
            qdVar.r0 = lp9Var;
            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
            qdVar.K0 = true;
            i2 = -4;
        } else {
            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
        }
        j(alertDialog$Builder, a, i2, hvbVar);
    }

    public static void g(Context context, hvb hvbVar, ap9 ap9Var, boolean z, String str, String str2, String str3, lp9 lp9Var) {
        LinearLayout i = io9.i(context, 1);
        i.setPadding(pl.M(24.0f), 0, pl.M(24.0f), 0);
        String M0 = ag6.M0(2131745680, null);
        int i2 = ap9Var.b;
        TL_iv.pageBlockButtonRow d = ap9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
        EditTextBoldCursor a = a(context, hvbVar, M0, pageButton == null ? "" : bt9.l(pageButton.text));
        EditTextBoldCursor a2 = a(context, hvbVar, str2, str3);
        i.addView(a, j0f.o(-1, 64));
        i.addView(a2, j0f.o(-1, 64));
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, hvbVar, context) : new vd(0, hvbVar, context);
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(i);
        alertDialog$Builder.j(ag6.M0(2131747505, null), new wa8((Object) a, (Object) a2, (Object) lp9Var, (byte) 7));
        if (ap9Var.c()) {
            alertDialog$Builder.h(ag6.M0(2131751555, null), new lp9(ap9Var, (byte) 3));
            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
        } else {
            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        j(alertDialog$Builder, a, ap9Var.c() ? -3 : 0, hvbVar);
    }

    public static void h(cp9 cp9Var, boolean z) {
        TL_iv.textButton textbutton;
        rp9 rp9Var = cp9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (rp9Var == null || (textbutton = rp9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        String l = z2 ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : bt9.l(cp9Var.e);
        cp9Var.f.q3(false);
        cp9Var.a.J(ag6.M0(z2 ? 2131745673 : 2131745677, null), ag6.M0(2131745681, null), l, false, !z, new np9(cp9Var, (byte) 1));
    }

    public static void i(cp9 cp9Var, boolean z) {
        TL_iv.textButton textbutton;
        rp9 rp9Var = cp9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (rp9Var == null || (textbutton = rp9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl;
        String str = z2 ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://";
        cp9Var.f.q3(false);
        cp9Var.a.J(ag6.M0(z2 ? 2131745672 : 2131745676, null), ag6.M0(2131745679, null), str, true, !z, new np9(cp9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, hvb hvbVar) {
        qd qdVar = alertDialog$Builder.a;
        qdVar.setOnShowListener(new ih4(editTextBoldCursor, (byte) 1));
        qdVar.q(250L);
        if (i == 0 || !(qdVar.c(i) instanceof TextView)) {
            return;
        }
        jwb.X((TextView) qdVar.c(i), lvb.q7, hvbVar);
    }

    public static void k(e eVar, boolean z, pp9 pp9Var) {
        if (eVar == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        rl3 rl3Var = new rl3(bundle);
        rl3Var.E2 = new pl9(pp9Var, (byte) 4);
        if (!z) {
            eVar.presentFragment(rl3Var);
            return;
        }
        zg0 zg0Var = new zg0();
        zg0Var.a = true;
        eVar.showAsSheet(rl3Var, zg0Var);
    }
}
