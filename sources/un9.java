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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public abstract class un9 {
    public static EditTextBoldCursor a(Context context, ysb ysbVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        aub.X(editTextBoldCursor, ctb.j5, ysbVar);
        editTextBoldCursor.setHintText(str);
        aub.l(editTextBoldCursor, 34, ctb.H6, ysbVar);
        aub.l(editTextBoldCursor, 35, ctb.L6, ysbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        aub.F(editTextBoldCursor, ctb.k6, ctb.l6, ctb.p7, ysbVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        aub.C(editTextBoldCursor, ctb.lg, ysbVar);
        aub.l(editTextBoldCursor, 36, ctb.mg, ysbVar);
        return editTextBoldCursor;
    }

    public static ix5 b(ix5 ix5Var, e eVar, final gn9 gn9Var, final boolean z) {
        TL_iv.textButton textbutton;
        vn9 vn9Var = gn9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (vn9Var == null || (textbutton = vn9Var.a) == null) ? null : textbutton.type;
        final byte b = 1;
        if (inlineButtonType == null) {
            final byte b2 = 0;
            ix5Var.b(R.drawable.media_link_24, ve6.M0(2131752183, null), new Runnable() { // from class: qn9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    boolean z2 = z;
                    gn9 gn9Var2 = gn9Var;
                    switch (b3) {
                        case 0:
                            un9.i(gn9Var2, z2);
                            break;
                        default:
                            un9.h(gn9Var2, z2);
                            break;
                    }
                }
            }, false);
            ix5Var.b(R.drawable.msg_copy, ve6.M0(2131751724, null), new Runnable() { // from class: qn9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    boolean z2 = z;
                    gn9 gn9Var2 = gn9Var;
                    switch (b3) {
                        case 0:
                            un9.i(gn9Var2, z2);
                            break;
                        default:
                            un9.h(gn9Var2, z2);
                            break;
                    }
                }
            }, false);
            ix5Var.b(R.drawable.left_status_profile, ve6.M0(2131745718, null), new zu6((Object) eVar, (Object) gn9Var, z, (byte) 18), false);
            ix5Var.c0();
            return ix5Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            i(gn9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            h(gn9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            gn9Var.f.q3(true);
            k(eVar, z, new rn9(gn9Var, (byte) 2));
        }
        return null;
    }

    public static ix5 c(ix5 ix5Var, e eVar, final Context context, final ysb ysbVar, final en9 en9Var, final boolean z) {
        int i = en9Var.b;
        TL_iv.pageBlockButtonRow d = en9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        if (inlineButtonType == null) {
            final byte b = 0;
            ix5Var.b(R.drawable.media_link_24, ve6.M0(2131752183, null), new Runnable() { // from class: sn9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z2 = z;
                    en9 en9Var2 = en9Var;
                    ysb ysbVar2 = ysbVar;
                    Context context2 = context;
                    switch (b2) {
                        case 0:
                            un9.e(context2, ysbVar2, en9Var2, z2);
                            break;
                        default:
                            un9.d(context2, ysbVar2, en9Var2, z2);
                            break;
                    }
                }
            }, false);
            final byte b2 = 1;
            ix5Var.b(R.drawable.msg_copy, ve6.M0(2131751724, null), new Runnable() { // from class: sn9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z2 = z;
                    en9 en9Var2 = en9Var;
                    ysb ysbVar2 = ysbVar;
                    Context context2 = context;
                    switch (b22) {
                        case 0:
                            un9.e(context2, ysbVar2, en9Var2, z2);
                            break;
                        default:
                            un9.d(context2, ysbVar2, en9Var2, z2);
                            break;
                    }
                }
            }, false);
            ix5Var.b(R.drawable.left_status_profile, ve6.M0(2131745718, null), new ge7(eVar, (Object) context, (Object) ysbVar, (Object) en9Var, z, (byte) 17), false);
            ix5Var.c0();
            return ix5Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            e(context, ysbVar, en9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            d(context, ysbVar, en9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            f(eVar, context, ysbVar, en9Var, z);
        }
        return null;
    }

    public static void d(Context context, ysb ysbVar, en9 en9Var, boolean z) {
        boolean c = en9Var.c();
        int i = en9Var.b;
        TL_iv.pageBlockButtonRow d = en9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, ysbVar, en9Var, z, ve6.M0(c ? 2131745721 : 2131745725, null), ve6.M0(2131745729, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : "", new pn9(en9Var, (byte) 2));
    }

    public static void e(Context context, ysb ysbVar, en9 en9Var, boolean z) {
        boolean c = en9Var.c();
        int i = en9Var.b;
        TL_iv.pageBlockButtonRow d = en9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, ysbVar, en9Var, z, ve6.M0(c ? 2131745720 : 2131745724, null), ve6.M0(2131745727, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://", new pn9(en9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, ysb ysbVar, en9 en9Var, boolean z) {
        boolean c = en9Var.c();
        LinearLayout i = mm9.i(context, 1);
        int i2 = 0;
        i.setPadding(gl.M(24.0f), 0, gl.M(24.0f), 0);
        String M0 = ve6.M0(2131745728, null);
        int i3 = en9Var.b;
        TL_iv.pageBlockButtonRow d = en9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i3 < 0 || i3 >= d.buttons.size()) ? null : d.buttons.get(i3);
        EditTextBoldCursor a = a(context, ysbVar, M0, pageButton == null ? "" : fr9.l(pageButton.text));
        i.addView(a, uxe.o(-1, 64));
        we7 we7Var = new we7((Object) a, (Object) eVar, z, (Object) en9Var, (byte) 11);
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, ysbVar, context) : new md(0, ysbVar, context);
        String M02 = ve6.M0(c ? 2131745719 : 2131745723, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M02;
        alertDialog$Builder.n(i);
        alertDialog$Builder.j(ve6.M0(2131747550, null), new zf(c, (Object) we7Var, (Object) a, (Object) en9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(ve6.M0(2131745726, null), new fg9(we7Var, (byte) 6));
            String M03 = ve6.M0(2131751555, null);
            pn9 pn9Var = new pn9(en9Var, (byte) 1);
            hdVar.q0 = M03;
            hdVar.r0 = pn9Var;
            alertDialog$Builder.g(ve6.M0(2131752562, null), null);
            hdVar.K0 = true;
            i2 = -4;
        } else {
            alertDialog$Builder.g(ve6.M0(2131752562, null), null);
        }
        j(alertDialog$Builder, a, i2, ysbVar);
    }

    public static void g(Context context, ysb ysbVar, en9 en9Var, boolean z, String str, String str2, String str3, pn9 pn9Var) {
        LinearLayout i = mm9.i(context, 1);
        i.setPadding(gl.M(24.0f), 0, gl.M(24.0f), 0);
        String M0 = ve6.M0(2131745728, null);
        int i2 = en9Var.b;
        TL_iv.pageBlockButtonRow d = en9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
        EditTextBoldCursor a = a(context, ysbVar, M0, pageButton == null ? "" : fr9.l(pageButton.text));
        EditTextBoldCursor a2 = a(context, ysbVar, str2, str3);
        i.addView(a, uxe.o(-1, 64));
        i.addView(a2, uxe.o(-1, 64));
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, ysbVar, context) : new md(0, ysbVar, context);
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(i);
        alertDialog$Builder.j(ve6.M0(2131747550, null), new x88((Object) a, (Object) a2, (Object) pn9Var, (byte) 7));
        if (en9Var.c()) {
            alertDialog$Builder.h(ve6.M0(2131751555, null), new pn9(en9Var, (byte) 3));
            alertDialog$Builder.g(ve6.M0(2131752562, null), null);
        } else {
            alertDialog$Builder.g(ve6.M0(2131752562, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        j(alertDialog$Builder, a, en9Var.c() ? -3 : 0, ysbVar);
    }

    public static void h(gn9 gn9Var, boolean z) {
        TL_iv.textButton textbutton;
        vn9 vn9Var = gn9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (vn9Var == null || (textbutton = vn9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        String l = z2 ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : fr9.l(gn9Var.e);
        gn9Var.f.q3(false);
        gn9Var.a.I(ve6.M0(z2 ? 2131745721 : 2131745725, null), ve6.M0(2131745729, null), l, false, !z, new rn9(gn9Var, (byte) 1));
    }

    public static void i(gn9 gn9Var, boolean z) {
        TL_iv.textButton textbutton;
        vn9 vn9Var = gn9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (vn9Var == null || (textbutton = vn9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl;
        String str = z2 ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://";
        gn9Var.f.q3(false);
        gn9Var.a.I(ve6.M0(z2 ? 2131745720 : 2131745724, null), ve6.M0(2131745727, null), str, true, !z, new rn9(gn9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, ysb ysbVar) {
        hd hdVar = alertDialog$Builder.a;
        hdVar.setOnShowListener(new dg4(editTextBoldCursor, (byte) 1));
        hdVar.q(250L);
        if (i == 0 || !(hdVar.c(i) instanceof TextView)) {
            return;
        }
        aub.X((TextView) hdVar.c(i), ctb.q7, ysbVar);
    }

    public static void k(e eVar, boolean z, tn9 tn9Var) {
        if (eVar == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        yk3 yk3Var = new yk3(bundle);
        yk3Var.E2 = new fg9(tn9Var, (byte) 5);
        if (!z) {
            eVar.presentFragment(yk3Var);
            return;
        }
        lg0 lg0Var = new lg0();
        lg0Var.a = true;
        eVar.showAsSheet(yk3Var, lg0Var);
    }
}
