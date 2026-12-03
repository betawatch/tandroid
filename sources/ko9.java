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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public abstract class ko9 {
    public static EditTextBoldCursor a(Context context, rtb rtbVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        uub.X(editTextBoldCursor, wtb.j5, rtbVar);
        editTextBoldCursor.setHintText(str);
        uub.l(editTextBoldCursor, 34, wtb.H6, rtbVar);
        uub.l(editTextBoldCursor, 35, wtb.L6, rtbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        uub.F(editTextBoldCursor, wtb.k6, wtb.l6, wtb.p7, rtbVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        uub.C(editTextBoldCursor, wtb.lg, rtbVar);
        uub.l(editTextBoldCursor, 36, wtb.mg, rtbVar);
        return editTextBoldCursor;
    }

    public static by5 b(by5 by5Var, e eVar, final wn9 wn9Var, final boolean z) {
        TL_iv.textButton textbutton;
        lo9 lo9Var = wn9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (lo9Var == null || (textbutton = lo9Var.a) == null) ? null : textbutton.type;
        final byte b = 1;
        if (inlineButtonType == null) {
            final byte b2 = 0;
            by5Var.b(R.drawable.media_link_24, of6.M0(2131752183, null), new Runnable() { // from class: go9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    boolean z2 = z;
                    wn9 wn9Var2 = wn9Var;
                    switch (b3) {
                        case 0:
                            ko9.i(wn9Var2, z2);
                            break;
                        default:
                            ko9.h(wn9Var2, z2);
                            break;
                    }
                }
            }, false);
            by5Var.b(R.drawable.msg_copy, of6.M0(2131751724, null), new Runnable() { // from class: go9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    boolean z2 = z;
                    wn9 wn9Var2 = wn9Var;
                    switch (b3) {
                        case 0:
                            ko9.i(wn9Var2, z2);
                            break;
                        default:
                            ko9.h(wn9Var2, z2);
                            break;
                    }
                }
            }, false);
            by5Var.b(R.drawable.left_status_profile, of6.M0(2131745713, null), new rv6((Object) eVar, (Object) wn9Var, z, (byte) 18), false);
            by5Var.c0();
            return by5Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            i(wn9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            h(wn9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            wn9Var.f.r3(true);
            k(eVar, z, new ho9(wn9Var, (byte) 2));
        }
        return null;
    }

    public static by5 c(by5 by5Var, e eVar, final Context context, final rtb rtbVar, final un9 un9Var, final boolean z) {
        int i = un9Var.b;
        TL_iv.pageBlockButtonRow d = un9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        if (inlineButtonType == null) {
            final byte b = 0;
            by5Var.b(R.drawable.media_link_24, of6.M0(2131752183, null), new Runnable() { // from class: io9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z2 = z;
                    un9 un9Var2 = un9Var;
                    rtb rtbVar2 = rtbVar;
                    Context context2 = context;
                    switch (b2) {
                        case 0:
                            ko9.e(context2, rtbVar2, un9Var2, z2);
                            break;
                        default:
                            ko9.d(context2, rtbVar2, un9Var2, z2);
                            break;
                    }
                }
            }, false);
            final byte b2 = 1;
            by5Var.b(R.drawable.msg_copy, of6.M0(2131751724, null), new Runnable() { // from class: io9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z2 = z;
                    un9 un9Var2 = un9Var;
                    rtb rtbVar2 = rtbVar;
                    Context context2 = context;
                    switch (b22) {
                        case 0:
                            ko9.e(context2, rtbVar2, un9Var2, z2);
                            break;
                        default:
                            ko9.d(context2, rtbVar2, un9Var2, z2);
                            break;
                    }
                }
            }, false);
            by5Var.b(R.drawable.left_status_profile, of6.M0(2131745713, null), new ye7(eVar, (Object) context, (Object) rtbVar, (Object) un9Var, z, (byte) 17), false);
            by5Var.c0();
            return by5Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            e(context, rtbVar, un9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            d(context, rtbVar, un9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            f(eVar, context, rtbVar, un9Var, z);
        }
        return null;
    }

    public static void d(Context context, rtb rtbVar, un9 un9Var, boolean z) {
        boolean c = un9Var.c();
        int i = un9Var.b;
        TL_iv.pageBlockButtonRow d = un9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, rtbVar, un9Var, z, of6.M0(c ? 2131745716 : 2131745720, null), of6.M0(2131745724, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : "", new fo9(un9Var, (byte) 2));
    }

    public static void e(Context context, rtb rtbVar, un9 un9Var, boolean z) {
        boolean c = un9Var.c();
        int i = un9Var.b;
        TL_iv.pageBlockButtonRow d = un9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, rtbVar, un9Var, z, of6.M0(c ? 2131745715 : 2131745719, null), of6.M0(2131745722, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://", new fo9(un9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, rtb rtbVar, un9 un9Var, boolean z) {
        boolean c = un9Var.c();
        LinearLayout j = cn9.j(context, 1);
        int i = 0;
        j.setPadding(ol.M(24.0f), 0, ol.M(24.0f), 0);
        String M0 = of6.M0(2131745723, null);
        int i2 = un9Var.b;
        TL_iv.pageBlockButtonRow d = un9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
        EditTextBoldCursor a = a(context, rtbVar, M0, pageButton == null ? "" : vr9.l(pageButton.text));
        j.addView(a, sye.o(-1, 64));
        pf7 pf7Var = new pf7((Object) a, (Object) eVar, z, (Object) un9Var, (byte) 11);
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, rtbVar, context) : new ud(0, rtbVar, context);
        String M02 = of6.M0(c ? 2131745714 : 2131745718, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M02;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(of6.M0(2131747545, null), new hg(c, (Object) pf7Var, (Object) a, (Object) un9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(of6.M0(2131745721, null), new ik9(pf7Var, (byte) 5));
            String M03 = of6.M0(2131751555, null);
            fo9 fo9Var = new fo9(un9Var, (byte) 1);
            pdVar.q0 = M03;
            pdVar.r0 = fo9Var;
            alertDialog$Builder.g(of6.M0(2131752562, null), null);
            pdVar.K0 = true;
            i = -4;
        } else {
            alertDialog$Builder.g(of6.M0(2131752562, null), null);
        }
        j(alertDialog$Builder, a, i, rtbVar);
    }

    public static void g(Context context, rtb rtbVar, un9 un9Var, boolean z, String str, String str2, String str3, fo9 fo9Var) {
        LinearLayout j = cn9.j(context, 1);
        j.setPadding(ol.M(24.0f), 0, ol.M(24.0f), 0);
        String M0 = of6.M0(2131745723, null);
        int i = un9Var.b;
        TL_iv.pageBlockButtonRow d = un9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        EditTextBoldCursor a = a(context, rtbVar, M0, pageButton == null ? "" : vr9.l(pageButton.text));
        EditTextBoldCursor a2 = a(context, rtbVar, str2, str3);
        j.addView(a, sye.o(-1, 64));
        j.addView(a2, sye.o(-1, 64));
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, rtbVar, context) : new ud(0, rtbVar, context);
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(of6.M0(2131747545, null), new n98((Object) a, (Object) a2, (Object) fo9Var, (byte) 7));
        if (un9Var.c()) {
            alertDialog$Builder.h(of6.M0(2131751555, null), new fo9(un9Var, (byte) 3));
            alertDialog$Builder.g(of6.M0(2131752562, null), null);
        } else {
            alertDialog$Builder.g(of6.M0(2131752562, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        j(alertDialog$Builder, a, un9Var.c() ? -3 : 0, rtbVar);
    }

    public static void h(wn9 wn9Var, boolean z) {
        TL_iv.textButton textbutton;
        lo9 lo9Var = wn9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (lo9Var == null || (textbutton = lo9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        String l = z2 ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : vr9.l(wn9Var.e);
        wn9Var.f.r3(false);
        wn9Var.a.J(of6.M0(z2 ? 2131745716 : 2131745720, null), of6.M0(2131745724, null), l, false, !z, new ho9(wn9Var, (byte) 1));
    }

    public static void i(wn9 wn9Var, boolean z) {
        TL_iv.textButton textbutton;
        lo9 lo9Var = wn9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (lo9Var == null || (textbutton = lo9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl;
        String str = z2 ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://";
        wn9Var.f.r3(false);
        wn9Var.a.J(of6.M0(z2 ? 2131745715 : 2131745719, null), of6.M0(2131745722, null), str, true, !z, new ho9(wn9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, rtb rtbVar) {
        pd pdVar = alertDialog$Builder.a;
        pdVar.setOnShowListener(new xg4(editTextBoldCursor, (byte) 1));
        pdVar.q(250L);
        if (i == 0 || !(pdVar.c(i) instanceof TextView)) {
            return;
        }
        uub.X((TextView) pdVar.c(i), wtb.q7, rtbVar);
    }

    public static void k(e eVar, boolean z, jo9 jo9Var) {
        if (eVar == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        rl3 rl3Var = new rl3(bundle);
        rl3Var.E2 = new ik9(jo9Var, (byte) 4);
        if (!z) {
            eVar.presentFragment(rl3Var);
            return;
        }
        yg0 yg0Var = new yg0();
        yg0Var.a = true;
        eVar.showAsSheet(rl3Var, yg0Var);
    }
}
