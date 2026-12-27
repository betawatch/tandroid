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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class hz9 {
    public static EditTextBoldCursor a(Context context, bqd bqdVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        hrd.X(editTextBoldCursor, fqd.d5, bqdVar);
        editTextBoldCursor.setHintText(str);
        hrd.l(editTextBoldCursor, 34, fqd.B6, bqdVar);
        hrd.l(editTextBoldCursor, 35, fqd.F6, bqdVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        hrd.F(editTextBoldCursor, fqd.e6, fqd.f6, fqd.j7, bqdVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        hrd.C(editTextBoldCursor, fqd.fg, bqdVar);
        hrd.l(editTextBoldCursor, 36, fqd.gg, bqdVar);
        return editTextBoldCursor;
    }

    public static w66 b(w66 w66Var, e eVar, final ty9 ty9Var, final boolean z) {
        TL_iv.textButton textbutton;
        iz9 iz9Var = ty9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (iz9Var == null || (textbutton = iz9Var.a) == null) ? null : textbutton.type;
        final byte b = 1;
        if (inlineButtonType == null) {
            final byte b2 = 0;
            w66Var.b(R.drawable.media_link_24, oo6.M0(2131752150, null), new Runnable() { // from class: dz9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    boolean z2 = z;
                    ty9 ty9Var2 = ty9Var;
                    switch (b3) {
                        case 0:
                            hz9.i(ty9Var2, z2);
                            break;
                        default:
                            hz9.h(ty9Var2, z2);
                            break;
                    }
                }
            }, false);
            w66Var.b(R.drawable.msg_copy, oo6.M0(2131751690, null), new Runnable() { // from class: dz9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    boolean z2 = z;
                    ty9 ty9Var2 = ty9Var;
                    switch (b3) {
                        case 0:
                            hz9.i(ty9Var2, z2);
                            break;
                        default:
                            hz9.h(ty9Var2, z2);
                            break;
                    }
                }
            }, false);
            w66Var.b(R.drawable.left_status_profile, oo6.M0(2131745560, null), new k47((Object) eVar, (Object) ty9Var, z, (byte) 20), false);
            w66Var.c0();
            return w66Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            i(ty9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            h(ty9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            ty9Var.f.t3(true);
            k(eVar, z, new ez9(ty9Var, (byte) 2));
        }
        return null;
    }

    public static w66 c(w66 w66Var, e eVar, final Context context, final bqd bqdVar, final ry9 ry9Var, final boolean z) {
        int i = ry9Var.b;
        TL_iv.pageBlockButtonRow d = ry9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        if (inlineButtonType == null) {
            final byte b = 0;
            w66Var.b(R.drawable.media_link_24, oo6.M0(2131752150, null), new Runnable() { // from class: fz9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z2 = z;
                    ry9 ry9Var2 = ry9Var;
                    bqd bqdVar2 = bqdVar;
                    Context context2 = context;
                    switch (b2) {
                        case 0:
                            hz9.e(context2, bqdVar2, ry9Var2, z2);
                            break;
                        default:
                            hz9.d(context2, bqdVar2, ry9Var2, z2);
                            break;
                    }
                }
            }, false);
            final byte b2 = 1;
            w66Var.b(R.drawable.msg_copy, oo6.M0(2131751690, null), new Runnable() { // from class: fz9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z2 = z;
                    ry9 ry9Var2 = ry9Var;
                    bqd bqdVar2 = bqdVar;
                    Context context2 = context;
                    switch (b22) {
                        case 0:
                            hz9.e(context2, bqdVar2, ry9Var2, z2);
                            break;
                        default:
                            hz9.d(context2, bqdVar2, ry9Var2, z2);
                            break;
                    }
                }
            }, false);
            w66Var.b(R.drawable.left_status_profile, oo6.M0(2131745560, null), new un7(eVar, (Object) context, (Object) bqdVar, (Object) ry9Var, z, (byte) 17), false);
            w66Var.c0();
            return w66Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            e(context, bqdVar, ry9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            d(context, bqdVar, ry9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            f(eVar, context, bqdVar, ry9Var, z);
        }
        return null;
    }

    public static void d(Context context, bqd bqdVar, ry9 ry9Var, boolean z) {
        boolean c = ry9Var.c();
        int i = ry9Var.b;
        TL_iv.pageBlockButtonRow d = ry9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, bqdVar, ry9Var, z, oo6.M0(c ? 2131745563 : 2131745567, null), oo6.M0(2131745571, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : "", new cz9(ry9Var, (byte) 2));
    }

    public static void e(Context context, bqd bqdVar, ry9 ry9Var, boolean z) {
        boolean c = ry9Var.c();
        int i = ry9Var.b;
        TL_iv.pageBlockButtonRow d = ry9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, bqdVar, ry9Var, z, oo6.M0(c ? 2131745562 : 2131745566, null), oo6.M0(2131745569, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://", new cz9(ry9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, bqd bqdVar, ry9 ry9Var, boolean z) {
        boolean c = ry9Var.c();
        LinearLayout j = dd9.j(context, 1);
        int i = 0;
        j.setPadding(an.M(24.0f), 0, an.M(24.0f), 0);
        String M0 = oo6.M0(2131745570, null);
        int i2 = ry9Var.b;
        TL_iv.pageBlockButtonRow d = ry9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
        EditTextBoldCursor a = a(context, bqdVar, M0, pageButton == null ? "" : s2a.l(pageButton.text));
        j.addView(a, hyg.o(-1, 64));
        zo7 zo7Var = new zo7(a, eVar, z, ry9Var, (byte) 12);
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, bqdVar, context) : new jf(0, bqdVar, context);
        String M02 = oo6.M0(c ? 2131745561 : 2131745565, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M02;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(oo6.M0(2131747396, null), new uh(c, (Object) zo7Var, (Object) a, (Object) ry9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(oo6.M0(2131745568, null), new uj9((Object) zo7Var, (byte) 9));
            String M03 = oo6.M0(2131751521, null);
            cz9 cz9Var = new cz9(ry9Var, (byte) 1);
            dfVar.t0 = M03;
            dfVar.u0 = cz9Var;
            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
            dfVar.K0 = true;
            i = -4;
        } else {
            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
        }
        j(alertDialog$Builder, a, i, bqdVar);
    }

    public static void g(Context context, bqd bqdVar, ry9 ry9Var, boolean z, String str, String str2, String str3, cz9 cz9Var) {
        LinearLayout j = dd9.j(context, 1);
        j.setPadding(an.M(24.0f), 0, an.M(24.0f), 0);
        String M0 = oo6.M0(2131745570, null);
        int i = ry9Var.b;
        TL_iv.pageBlockButtonRow d = ry9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        EditTextBoldCursor a = a(context, bqdVar, M0, pageButton == null ? "" : s2a.l(pageButton.text));
        EditTextBoldCursor a2 = a(context, bqdVar, str2, str3);
        j.addView(a, hyg.o(-1, 64));
        j.addView(a2, hyg.o(-1, 64));
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, bqdVar, context) : new jf(0, bqdVar, context);
        alertDialog$Builder.a.V = str;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(oo6.M0(2131747396, null), new ek8((Object) a, (Object) a2, (Object) cz9Var, (byte) 7));
        if (ry9Var.c()) {
            alertDialog$Builder.h(oo6.M0(2131751521, null), new cz9(ry9Var, (byte) 3));
            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
        } else {
            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        j(alertDialog$Builder, a, ry9Var.c() ? -3 : 0, bqdVar);
    }

    public static void h(ty9 ty9Var, boolean z) {
        TL_iv.textButton textbutton;
        iz9 iz9Var = ty9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (iz9Var == null || (textbutton = iz9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        String l = z2 ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : s2a.l(ty9Var.e);
        ty9Var.f.t3(false);
        ty9Var.a.J(oo6.M0(z2 ? 2131745563 : 2131745567, null), oo6.M0(2131745571, null), l, false, !z, new ez9(ty9Var, (byte) 1));
    }

    public static void i(ty9 ty9Var, boolean z) {
        TL_iv.textButton textbutton;
        iz9 iz9Var = ty9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (iz9Var == null || (textbutton = iz9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl;
        String str = z2 ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://";
        ty9Var.f.t3(false);
        ty9Var.a.J(oo6.M0(z2 ? 2131745562 : 2131745566, null), oo6.M0(2131745569, null), str, true, !z, new ez9(ty9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, bqd bqdVar) {
        df dfVar = alertDialog$Builder.a;
        dfVar.setOnShowListener(new qm4(editTextBoldCursor, (byte) 1));
        dfVar.r(250L);
        if (i == 0 || !(dfVar.d(i) instanceof TextView)) {
            return;
        }
        hrd.X((TextView) dfVar.d(i), fqd.k7, bqdVar);
    }

    public static void k(e eVar, boolean z, gz9 gz9Var) {
        if (eVar == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        yp3 yp3Var = new yp3(bundle);
        yp3Var.H2 = new uj9((Object) gz9Var, (byte) 8);
        if (!z) {
            eVar.presentFragment(yp3Var);
            return;
        }
        ti0 ti0Var = new ti0();
        ti0Var.a = true;
        eVar.showAsSheet(yp3Var, ti0Var);
    }
}
