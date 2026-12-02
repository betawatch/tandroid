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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public abstract class lo9 {
    public static EditTextBoldCursor a(Context context, stb stbVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        vub.X(editTextBoldCursor, xtb.j5, stbVar);
        editTextBoldCursor.setHintText(str);
        vub.l(editTextBoldCursor, 34, xtb.H6, stbVar);
        vub.l(editTextBoldCursor, 35, xtb.L6, stbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        vub.F(editTextBoldCursor, xtb.k6, xtb.l6, xtb.p7, stbVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        vub.C(editTextBoldCursor, xtb.lg, stbVar);
        vub.l(editTextBoldCursor, 36, xtb.mg, stbVar);
        return editTextBoldCursor;
    }

    public static cy5 b(cy5 cy5Var, e eVar, final xn9 xn9Var, final boolean z) {
        TL_iv.textButton textbutton;
        mo9 mo9Var = xn9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (mo9Var == null || (textbutton = mo9Var.a) == null) ? null : textbutton.type;
        final byte b = 1;
        if (inlineButtonType == null) {
            final byte b2 = 0;
            cy5Var.b(R.drawable.media_link_24, pf6.M0(2131752183, null), new Runnable() { // from class: ho9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    boolean z2 = z;
                    xn9 xn9Var2 = xn9Var;
                    switch (b3) {
                        case 0:
                            lo9.i(xn9Var2, z2);
                            break;
                        default:
                            lo9.h(xn9Var2, z2);
                            break;
                    }
                }
            }, false);
            cy5Var.b(R.drawable.msg_copy, pf6.M0(2131751724, null), new Runnable() { // from class: ho9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    boolean z2 = z;
                    xn9 xn9Var2 = xn9Var;
                    switch (b3) {
                        case 0:
                            lo9.i(xn9Var2, z2);
                            break;
                        default:
                            lo9.h(xn9Var2, z2);
                            break;
                    }
                }
            }, false);
            cy5Var.b(R.drawable.left_status_profile, pf6.M0(2131745713, null), new sv6((Object) eVar, (Object) xn9Var, z, (byte) 18), false);
            cy5Var.c0();
            return cy5Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            i(xn9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            h(xn9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            xn9Var.f.r3(true);
            k(eVar, z, new io9(xn9Var, (byte) 2));
        }
        return null;
    }

    public static cy5 c(cy5 cy5Var, e eVar, final Context context, final stb stbVar, final vn9 vn9Var, final boolean z) {
        int i = vn9Var.b;
        TL_iv.pageBlockButtonRow d = vn9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        if (inlineButtonType == null) {
            final byte b = 0;
            cy5Var.b(R.drawable.media_link_24, pf6.M0(2131752183, null), new Runnable() { // from class: jo9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z2 = z;
                    vn9 vn9Var2 = vn9Var;
                    stb stbVar2 = stbVar;
                    Context context2 = context;
                    switch (b2) {
                        case 0:
                            lo9.e(context2, stbVar2, vn9Var2, z2);
                            break;
                        default:
                            lo9.d(context2, stbVar2, vn9Var2, z2);
                            break;
                    }
                }
            }, false);
            final byte b2 = 1;
            cy5Var.b(R.drawable.msg_copy, pf6.M0(2131751724, null), new Runnable() { // from class: jo9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z2 = z;
                    vn9 vn9Var2 = vn9Var;
                    stb stbVar2 = stbVar;
                    Context context2 = context;
                    switch (b22) {
                        case 0:
                            lo9.e(context2, stbVar2, vn9Var2, z2);
                            break;
                        default:
                            lo9.d(context2, stbVar2, vn9Var2, z2);
                            break;
                    }
                }
            }, false);
            cy5Var.b(R.drawable.left_status_profile, pf6.M0(2131745713, null), new ze7(eVar, (Object) context, (Object) stbVar, (Object) vn9Var, z, (byte) 17), false);
            cy5Var.c0();
            return cy5Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            e(context, stbVar, vn9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            d(context, stbVar, vn9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            f(eVar, context, stbVar, vn9Var, z);
        }
        return null;
    }

    public static void d(Context context, stb stbVar, vn9 vn9Var, boolean z) {
        boolean c = vn9Var.c();
        int i = vn9Var.b;
        TL_iv.pageBlockButtonRow d = vn9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, stbVar, vn9Var, z, pf6.M0(c ? 2131745716 : 2131745720, null), pf6.M0(2131745724, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : "", new go9(vn9Var, (byte) 2));
    }

    public static void e(Context context, stb stbVar, vn9 vn9Var, boolean z) {
        boolean c = vn9Var.c();
        int i = vn9Var.b;
        TL_iv.pageBlockButtonRow d = vn9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, stbVar, vn9Var, z, pf6.M0(c ? 2131745715 : 2131745719, null), pf6.M0(2131745722, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://", new go9(vn9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, stb stbVar, vn9 vn9Var, boolean z) {
        boolean c = vn9Var.c();
        LinearLayout j = dn9.j(context, 1);
        int i = 0;
        j.setPadding(ol.M(24.0f), 0, ol.M(24.0f), 0);
        String M0 = pf6.M0(2131745723, null);
        int i2 = vn9Var.b;
        TL_iv.pageBlockButtonRow d = vn9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
        EditTextBoldCursor a = a(context, stbVar, M0, pageButton == null ? "" : wr9.l(pageButton.text));
        j.addView(a, tye.o(-1, 64));
        qf7 qf7Var = new qf7((Object) a, (Object) eVar, z, (Object) vn9Var, (byte) 11);
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, stbVar, context) : new ud(0, stbVar, context);
        String M02 = pf6.M0(c ? 2131745714 : 2131745718, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M02;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(pf6.M0(2131747545, null), new hg(c, (Object) qf7Var, (Object) a, (Object) vn9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(pf6.M0(2131745721, null), new jk9(qf7Var, (byte) 5));
            String M03 = pf6.M0(2131751555, null);
            go9 go9Var = new go9(vn9Var, (byte) 1);
            pdVar.q0 = M03;
            pdVar.r0 = go9Var;
            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
            pdVar.K0 = true;
            i = -4;
        } else {
            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
        }
        j(alertDialog$Builder, a, i, stbVar);
    }

    public static void g(Context context, stb stbVar, vn9 vn9Var, boolean z, String str, String str2, String str3, go9 go9Var) {
        LinearLayout j = dn9.j(context, 1);
        j.setPadding(ol.M(24.0f), 0, ol.M(24.0f), 0);
        String M0 = pf6.M0(2131745723, null);
        int i = vn9Var.b;
        TL_iv.pageBlockButtonRow d = vn9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        EditTextBoldCursor a = a(context, stbVar, M0, pageButton == null ? "" : wr9.l(pageButton.text));
        EditTextBoldCursor a2 = a(context, stbVar, str2, str3);
        j.addView(a, tye.o(-1, 64));
        j.addView(a2, tye.o(-1, 64));
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, stbVar, context) : new ud(0, stbVar, context);
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(pf6.M0(2131747545, null), new o98((Object) a, (Object) a2, (Object) go9Var, (byte) 7));
        if (vn9Var.c()) {
            alertDialog$Builder.h(pf6.M0(2131751555, null), new go9(vn9Var, (byte) 3));
            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
        } else {
            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        j(alertDialog$Builder, a, vn9Var.c() ? -3 : 0, stbVar);
    }

    public static void h(xn9 xn9Var, boolean z) {
        TL_iv.textButton textbutton;
        mo9 mo9Var = xn9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (mo9Var == null || (textbutton = mo9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        String l = z2 ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : wr9.l(xn9Var.e);
        xn9Var.f.r3(false);
        xn9Var.a.J(pf6.M0(z2 ? 2131745716 : 2131745720, null), pf6.M0(2131745724, null), l, false, !z, new io9(xn9Var, (byte) 1));
    }

    public static void i(xn9 xn9Var, boolean z) {
        TL_iv.textButton textbutton;
        mo9 mo9Var = xn9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (mo9Var == null || (textbutton = mo9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl;
        String str = z2 ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://";
        xn9Var.f.r3(false);
        xn9Var.a.J(pf6.M0(z2 ? 2131745715 : 2131745719, null), pf6.M0(2131745722, null), str, true, !z, new io9(xn9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, stb stbVar) {
        pd pdVar = alertDialog$Builder.a;
        pdVar.setOnShowListener(new yg4(editTextBoldCursor, (byte) 1));
        pdVar.q(250L);
        if (i == 0 || !(pdVar.c(i) instanceof TextView)) {
            return;
        }
        vub.X((TextView) pdVar.c(i), xtb.q7, stbVar);
    }

    public static void k(e eVar, boolean z, ko9 ko9Var) {
        if (eVar == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        rl3 rl3Var = new rl3(bundle);
        rl3Var.E2 = new jk9(ko9Var, (byte) 4);
        if (!z) {
            eVar.presentFragment(rl3Var);
            return;
        }
        yg0 yg0Var = new yg0();
        yg0Var.a = true;
        eVar.showAsSheet(rl3Var, yg0Var);
    }
}
