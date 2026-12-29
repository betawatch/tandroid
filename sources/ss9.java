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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public abstract class ss9 {
    public static EditTextBoldCursor a(Context context, ule uleVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        ane.X(editTextBoldCursor, yle.d5, uleVar);
        editTextBoldCursor.setHintText(str);
        ane.l(editTextBoldCursor, 34, yle.B6, uleVar);
        ane.l(editTextBoldCursor, 35, yle.F6, uleVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        ane.F(editTextBoldCursor, yle.e6, yle.f6, yle.j7, uleVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        ane.C(editTextBoldCursor, yle.fg, uleVar);
        ane.l(editTextBoldCursor, 36, yle.gg, uleVar);
        return editTextBoldCursor;
    }

    public static h16 b(h16 h16Var, e eVar, final es9 es9Var, final boolean z) {
        TL_iv.textButton textbutton;
        ts9 ts9Var = es9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (ts9Var == null || (textbutton = ts9Var.a) == null) ? null : textbutton.type;
        final byte b = 1;
        if (inlineButtonType == null) {
            final byte b2 = 0;
            h16Var.b(R.drawable.media_link_24, fj6.M0(2131752150, null), new Runnable() { // from class: os9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    boolean z2 = z;
                    es9 es9Var2 = es9Var;
                    switch (b3) {
                        case 0:
                            ss9.i(es9Var2, z2);
                            break;
                        default:
                            ss9.h(es9Var2, z2);
                            break;
                    }
                }
            }, false);
            h16Var.b(R.drawable.msg_copy, fj6.M0(2131751690, null), new Runnable() { // from class: os9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    boolean z2 = z;
                    es9 es9Var2 = es9Var;
                    switch (b3) {
                        case 0:
                            ss9.i(es9Var2, z2);
                            break;
                        default:
                            ss9.h(es9Var2, z2);
                            break;
                    }
                }
            }, false);
            h16Var.b(R.drawable.left_status_profile, fj6.M0(2131745527, null), new kz6((Object) eVar, (Object) es9Var, z, (byte) 20), false);
            h16Var.c0();
            return h16Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            i(es9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            h(es9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            es9Var.f.t3(true);
            k(eVar, z, new ps9(es9Var, (byte) 2));
        }
        return null;
    }

    public static h16 c(h16 h16Var, e eVar, final Context context, final ule uleVar, final cs9 cs9Var, final boolean z) {
        int i = cs9Var.b;
        TL_iv.pageBlockButtonRow d = cs9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        if (inlineButtonType == null) {
            final byte b = 0;
            h16Var.b(R.drawable.media_link_24, fj6.M0(2131752150, null), new Runnable() { // from class: qs9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z2 = z;
                    cs9 cs9Var2 = cs9Var;
                    ule uleVar2 = uleVar;
                    Context context2 = context;
                    switch (b2) {
                        case 0:
                            ss9.e(context2, uleVar2, cs9Var2, z2);
                            break;
                        default:
                            ss9.d(context2, uleVar2, cs9Var2, z2);
                            break;
                    }
                }
            }, false);
            final byte b2 = 1;
            h16Var.b(R.drawable.msg_copy, fj6.M0(2131751690, null), new Runnable() { // from class: qs9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z2 = z;
                    cs9 cs9Var2 = cs9Var;
                    ule uleVar2 = uleVar;
                    Context context2 = context;
                    switch (b22) {
                        case 0:
                            ss9.e(context2, uleVar2, cs9Var2, z2);
                            break;
                        default:
                            ss9.d(context2, uleVar2, cs9Var2, z2);
                            break;
                    }
                }
            }, false);
            h16Var.b(R.drawable.left_status_profile, fj6.M0(2131745527, null), new li7(eVar, (Object) context, (Object) uleVar, (Object) cs9Var, z, (byte) 17), false);
            h16Var.c0();
            return h16Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            e(context, uleVar, cs9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            d(context, uleVar, cs9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            f(eVar, context, uleVar, cs9Var, z);
        }
        return null;
    }

    public static void d(Context context, ule uleVar, cs9 cs9Var, boolean z) {
        boolean c = cs9Var.c();
        int i = cs9Var.b;
        TL_iv.pageBlockButtonRow d = cs9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, uleVar, cs9Var, z, fj6.M0(c ? 2131745530 : 2131745534, null), fj6.M0(2131745538, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : "", new ns9(cs9Var, (byte) 2));
    }

    public static void e(Context context, ule uleVar, cs9 cs9Var, boolean z) {
        boolean c = cs9Var.c();
        int i = cs9Var.b;
        TL_iv.pageBlockButtonRow d = cs9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, uleVar, cs9Var, z, fj6.M0(c ? 2131745529 : 2131745533, null), fj6.M0(2131745536, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://", new ns9(cs9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, ule uleVar, cs9 cs9Var, boolean z) {
        boolean c = cs9Var.c();
        LinearLayout j = y69.j(context, 1);
        int i = 0;
        j.setPadding(nm.M(24.0f), 0, nm.M(24.0f), 0);
        String M0 = fj6.M0(2131745537, null);
        int i2 = cs9Var.b;
        TL_iv.pageBlockButtonRow d = cs9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
        EditTextBoldCursor a = a(context, uleVar, M0, pageButton == null ? "" : dw9.l(pageButton.text));
        j.addView(a, euh.o(-1, 64));
        pj7 pj7Var = new pj7(a, eVar, z, cs9Var, (byte) 12);
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, uleVar, context) : new ef(0, uleVar, context);
        String M02 = fj6.M0(c ? 2131745528 : 2131745532, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M02;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(fj6.M0(2131747363, null), new rh(c, (Object) pj7Var, (Object) a, (Object) cs9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(fj6.M0(2131745535, null), new o79((Object) pj7Var, (byte) 13));
            String M03 = fj6.M0(2131751521, null);
            ns9 ns9Var = new ns9(cs9Var, (byte) 1);
            zeVar.t0 = M03;
            zeVar.u0 = ns9Var;
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
            zeVar.K0 = true;
            i = -4;
        } else {
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        }
        j(alertDialog$Builder, a, i, uleVar);
    }

    public static void g(Context context, ule uleVar, cs9 cs9Var, boolean z, String str, String str2, String str3, ns9 ns9Var) {
        LinearLayout j = y69.j(context, 1);
        j.setPadding(nm.M(24.0f), 0, nm.M(24.0f), 0);
        String M0 = fj6.M0(2131745537, null);
        int i = cs9Var.b;
        TL_iv.pageBlockButtonRow d = cs9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        EditTextBoldCursor a = a(context, uleVar, M0, pageButton == null ? "" : dw9.l(pageButton.text));
        EditTextBoldCursor a2 = a(context, uleVar, str2, str3);
        j.addView(a, euh.o(-1, 64));
        j.addView(a2, euh.o(-1, 64));
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, uleVar, context) : new ef(0, uleVar, context);
        alertDialog$Builder.a.V = str;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(fj6.M0(2131747363, null), new ue8((Object) a, (Object) a2, (Object) ns9Var, (byte) 7));
        if (cs9Var.c()) {
            alertDialog$Builder.h(fj6.M0(2131751521, null), new ns9(cs9Var, (byte) 3));
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        } else {
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        j(alertDialog$Builder, a, cs9Var.c() ? -3 : 0, uleVar);
    }

    public static void h(es9 es9Var, boolean z) {
        TL_iv.textButton textbutton;
        ts9 ts9Var = es9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (ts9Var == null || (textbutton = ts9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        String l = z2 ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : dw9.l(es9Var.e);
        es9Var.f.t3(false);
        es9Var.a.J(fj6.M0(z2 ? 2131745530 : 2131745534, null), fj6.M0(2131745538, null), l, false, !z, new ps9(es9Var, (byte) 1));
    }

    public static void i(es9 es9Var, boolean z) {
        TL_iv.textButton textbutton;
        ts9 ts9Var = es9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (ts9Var == null || (textbutton = ts9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl;
        String str = z2 ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://";
        es9Var.f.t3(false);
        es9Var.a.J(fj6.M0(z2 ? 2131745529 : 2131745533, null), fj6.M0(2131745536, null), str, true, !z, new ps9(es9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, ule uleVar) {
        ze zeVar = alertDialog$Builder.a;
        zeVar.setOnShowListener(new aj4(editTextBoldCursor, (byte) 1));
        zeVar.r(250L);
        if (i == 0 || !(zeVar.d(i) instanceof TextView)) {
            return;
        }
        ane.X((TextView) zeVar.d(i), yle.k7, uleVar);
    }

    public static void k(e eVar, boolean z, rs9 rs9Var) {
        if (eVar == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        an3 an3Var = new an3(bundle);
        an3Var.H2 = new o79((Object) rs9Var, (byte) 12);
        if (!z) {
            eVar.presentFragment(an3Var);
            return;
        }
        ai0 ai0Var = new ai0();
        ai0Var.a = true;
        eVar.showAsSheet(an3Var, ai0Var);
    }
}
