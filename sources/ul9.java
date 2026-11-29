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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class ul9 {
    public static EditTextBoldCursor a(Context context, wqb wqbVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        asb.X(editTextBoldCursor, brb.j5, wqbVar);
        editTextBoldCursor.setHintText(str);
        asb.l(editTextBoldCursor, 34, brb.H6, wqbVar);
        asb.l(editTextBoldCursor, 35, brb.L6, wqbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        asb.F(editTextBoldCursor, brb.k6, brb.l6, brb.p7, wqbVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        asb.C(editTextBoldCursor, brb.lg, wqbVar);
        asb.l(editTextBoldCursor, 36, brb.mg, wqbVar);
        return editTextBoldCursor;
    }

    public static bw5 b(bw5 bw5Var, e eVar, final gl9 gl9Var, final boolean z) {
        TL_iv.textButton textbutton;
        vl9 vl9Var = gl9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (vl9Var == null || (textbutton = vl9Var.a) == null) ? null : textbutton.type;
        final byte b = 1;
        if (inlineButtonType == null) {
            final byte b2 = 0;
            bw5Var.b(R.drawable.media_link_24, nd6.M0(2131752159, null), new Runnable() { // from class: ql9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    boolean z2 = z;
                    gl9 gl9Var2 = gl9Var;
                    switch (b3) {
                        case 0:
                            ul9.i(gl9Var2, z2);
                            break;
                        default:
                            ul9.h(gl9Var2, z2);
                            break;
                    }
                }
            }, false);
            bw5Var.b(R.drawable.msg_copy, nd6.M0(2131751700, null), new Runnable() { // from class: ql9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    boolean z2 = z;
                    gl9 gl9Var2 = gl9Var;
                    switch (b3) {
                        case 0:
                            ul9.i(gl9Var2, z2);
                            break;
                        default:
                            ul9.h(gl9Var2, z2);
                            break;
                    }
                }
            }, false);
            bw5Var.b(R.drawable.left_status_profile, nd6.M0(2131745694, null), new tt6((Object) eVar, (Object) gl9Var, z, (byte) 18), false);
            bw5Var.a0();
            return bw5Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            i(gl9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            h(gl9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            gl9Var.f.m3(true);
            k(eVar, z, new rl9(gl9Var, (byte) 2));
        }
        return null;
    }

    public static bw5 c(bw5 bw5Var, e eVar, final Context context, final wqb wqbVar, final el9 el9Var, final boolean z) {
        int i = el9Var.b;
        TL_iv.pageBlockButtonRow d = el9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        if (inlineButtonType == null) {
            final byte b = 0;
            bw5Var.b(R.drawable.media_link_24, nd6.M0(2131752159, null), new Runnable() { // from class: sl9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z2 = z;
                    el9 el9Var2 = el9Var;
                    wqb wqbVar2 = wqbVar;
                    Context context2 = context;
                    switch (b2) {
                        case 0:
                            ul9.e(context2, wqbVar2, el9Var2, z2);
                            break;
                        default:
                            ul9.d(context2, wqbVar2, el9Var2, z2);
                            break;
                    }
                }
            }, false);
            final byte b2 = 1;
            bw5Var.b(R.drawable.msg_copy, nd6.M0(2131751700, null), new Runnable() { // from class: sl9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z2 = z;
                    el9 el9Var2 = el9Var;
                    wqb wqbVar2 = wqbVar;
                    Context context2 = context;
                    switch (b22) {
                        case 0:
                            ul9.e(context2, wqbVar2, el9Var2, z2);
                            break;
                        default:
                            ul9.d(context2, wqbVar2, el9Var2, z2);
                            break;
                    }
                }
            }, false);
            bw5Var.b(R.drawable.left_status_profile, nd6.M0(2131745694, null), new zc7(eVar, (Object) context, (Object) wqbVar, (Object) el9Var, z, (byte) 17), false);
            bw5Var.a0();
            return bw5Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            e(context, wqbVar, el9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            d(context, wqbVar, el9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            f(eVar, context, wqbVar, el9Var, z);
        }
        return null;
    }

    public static void d(Context context, wqb wqbVar, el9 el9Var, boolean z) {
        boolean c = el9Var.c();
        int i = el9Var.b;
        TL_iv.pageBlockButtonRow d = el9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, wqbVar, el9Var, z, nd6.M0(c ? 2131745697 : 2131745701, null), nd6.M0(2131745705, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : "", new pl9(el9Var, (byte) 2));
    }

    public static void e(Context context, wqb wqbVar, el9 el9Var, boolean z) {
        boolean c = el9Var.c();
        int i = el9Var.b;
        TL_iv.pageBlockButtonRow d = el9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, wqbVar, el9Var, z, nd6.M0(c ? 2131745696 : 2131745700, null), nd6.M0(2131745703, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://", new pl9(el9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, wqb wqbVar, el9 el9Var, boolean z) {
        boolean c = el9Var.c();
        LinearLayout j = mk9.j(context, 1);
        int i = 0;
        j.setPadding(hm.L(24.0f), 0, hm.L(24.0f), 0);
        String M0 = nd6.M0(2131745704, null);
        int i2 = el9Var.b;
        TL_iv.pageBlockButtonRow d = el9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
        EditTextBoldCursor a = a(context, wqbVar, M0, pageButton == null ? "" : ep9.l(pageButton.text));
        j.addView(a, dve.o(-1, 64));
        pd7 pd7Var = new pd7((Object) a, (Object) eVar, z, (Object) el9Var, (byte) 10);
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, wqbVar, context) : new ne(0, wqbVar, context);
        String M02 = nd6.M0(c ? 2131745695 : 2131745699, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M02;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(nd6.M0(2131747526, null), new ah(c, (Object) pd7Var, (Object) a, (Object) el9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(nd6.M0(2131745702, null), new y89((Object) pd7Var, (byte) 8));
            String M03 = nd6.M0(2131751531, null);
            pl9 pl9Var = new pl9(el9Var, (byte) 1);
            ieVar.q0 = M03;
            ieVar.r0 = pl9Var;
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            ieVar.K0 = true;
            i = -4;
        } else {
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        }
        j(alertDialog$Builder, a, i, wqbVar);
    }

    public static void g(Context context, wqb wqbVar, el9 el9Var, boolean z, String str, String str2, String str3, pl9 pl9Var) {
        LinearLayout j = mk9.j(context, 1);
        j.setPadding(hm.L(24.0f), 0, hm.L(24.0f), 0);
        String M0 = nd6.M0(2131745704, null);
        int i = el9Var.b;
        TL_iv.pageBlockButtonRow d = el9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        EditTextBoldCursor a = a(context, wqbVar, M0, pageButton == null ? "" : ep9.l(pageButton.text));
        EditTextBoldCursor a2 = a(context, wqbVar, str2, str3);
        j.addView(a, dve.o(-1, 64));
        j.addView(a2, dve.o(-1, 64));
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, wqbVar, context) : new ne(0, wqbVar, context);
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(nd6.M0(2131747526, null), new w68((Object) a, (Object) a2, (Object) pl9Var, (byte) 7));
        if (el9Var.c()) {
            alertDialog$Builder.h(nd6.M0(2131751531, null), new pl9(el9Var, (byte) 3));
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        } else {
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        j(alertDialog$Builder, a, el9Var.c() ? -3 : 0, wqbVar);
    }

    public static void h(gl9 gl9Var, boolean z) {
        TL_iv.textButton textbutton;
        vl9 vl9Var = gl9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (vl9Var == null || (textbutton = vl9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        String l = z2 ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : ep9.l(gl9Var.e);
        gl9Var.f.m3(false);
        gl9Var.a.I(nd6.M0(z2 ? 2131745697 : 2131745701, null), nd6.M0(2131745705, null), l, false, !z, new rl9(gl9Var, (byte) 1));
    }

    public static void i(gl9 gl9Var, boolean z) {
        TL_iv.textButton textbutton;
        vl9 vl9Var = gl9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (vl9Var == null || (textbutton = vl9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl;
        String str = z2 ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://";
        gl9Var.f.m3(false);
        gl9Var.a.I(nd6.M0(z2 ? 2131745696 : 2131745700, null), nd6.M0(2131745703, null), str, true, !z, new rl9(gl9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, wqb wqbVar) {
        ie ieVar = alertDialog$Builder.a;
        ieVar.setOnShowListener(new if4(editTextBoldCursor, (byte) 1));
        ieVar.q(250L);
        if (i == 0 || !(ieVar.c(i) instanceof TextView)) {
            return;
        }
        asb.X((TextView) ieVar.c(i), brb.q7, wqbVar);
    }

    public static void k(e eVar, boolean z, tl9 tl9Var) {
        if (eVar == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        bl3 bl3Var = new bl3(bundle);
        bl3Var.E2 = new y89((Object) tl9Var, (byte) 7);
        if (!z) {
            eVar.presentFragment(bl3Var);
            return;
        }
        ch0 ch0Var = new ch0();
        ch0Var.a = true;
        eVar.showAsSheet(bl3Var, ch0Var);
    }
}
