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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public abstract class bq9 {
    public static EditTextBoldCursor a(Context context, nvb nvbVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        qwb.X(editTextBoldCursor, svb.j5, nvbVar);
        editTextBoldCursor.setHintText(str);
        qwb.l(editTextBoldCursor, 34, svb.H6, nvbVar);
        qwb.l(editTextBoldCursor, 35, svb.L6, nvbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        qwb.F(editTextBoldCursor, svb.k6, svb.l6, svb.p7, nvbVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        qwb.C(editTextBoldCursor, svb.lg, nvbVar);
        qwb.l(editTextBoldCursor, 36, svb.mg, nvbVar);
        return editTextBoldCursor;
    }

    public static sy5 b(sy5 sy5Var, e eVar, final np9 np9Var, final boolean z) {
        TL_iv.textButton textbutton;
        cq9 cq9Var = np9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (cq9Var == null || (textbutton = cq9Var.a) == null) ? null : textbutton.type;
        final byte b = 1;
        if (inlineButtonType == null) {
            final byte b2 = 0;
            sy5Var.b(R.drawable.media_link_24, fg6.M0(2131752184, null), new Runnable() { // from class: xp9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    boolean z2 = z;
                    np9 np9Var2 = np9Var;
                    switch (b3) {
                        case 0:
                            bq9.i(np9Var2, z2);
                            break;
                        default:
                            bq9.h(np9Var2, z2);
                            break;
                    }
                }
            }, false);
            sy5Var.b(R.drawable.msg_copy, fg6.M0(2131751725, null), new Runnable() { // from class: xp9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    boolean z2 = z;
                    np9 np9Var2 = np9Var;
                    switch (b3) {
                        case 0:
                            bq9.i(np9Var2, z2);
                            break;
                        default:
                            bq9.h(np9Var2, z2);
                            break;
                    }
                }
            }, false);
            sy5Var.b(R.drawable.left_status_profile, fg6.M0(2131745671, null), new jw6((Object) eVar, (Object) np9Var, z, (byte) 19), false);
            sy5Var.c0();
            return sy5Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            i(np9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            h(np9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            np9Var.f.r3(true);
            k(eVar, z, new yp9(np9Var, (byte) 2));
        }
        return null;
    }

    public static sy5 c(sy5 sy5Var, e eVar, final Context context, final nvb nvbVar, final lp9 lp9Var, final boolean z) {
        int i = lp9Var.b;
        TL_iv.pageBlockButtonRow d = lp9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        if (inlineButtonType == null) {
            final byte b = 0;
            sy5Var.b(R.drawable.media_link_24, fg6.M0(2131752184, null), new Runnable() { // from class: zp9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z2 = z;
                    lp9 lp9Var2 = lp9Var;
                    nvb nvbVar2 = nvbVar;
                    Context context2 = context;
                    switch (b2) {
                        case 0:
                            bq9.e(context2, nvbVar2, lp9Var2, z2);
                            break;
                        default:
                            bq9.d(context2, nvbVar2, lp9Var2, z2);
                            break;
                    }
                }
            }, false);
            final byte b2 = 1;
            sy5Var.b(R.drawable.msg_copy, fg6.M0(2131751725, null), new Runnable() { // from class: zp9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z2 = z;
                    lp9 lp9Var2 = lp9Var;
                    nvb nvbVar2 = nvbVar;
                    Context context2 = context;
                    switch (b22) {
                        case 0:
                            bq9.e(context2, nvbVar2, lp9Var2, z2);
                            break;
                        default:
                            bq9.d(context2, nvbVar2, lp9Var2, z2);
                            break;
                    }
                }
            }, false);
            sy5Var.b(R.drawable.left_status_profile, fg6.M0(2131745671, null), new pf7(eVar, (Object) context, (Object) nvbVar, (Object) lp9Var, z, (byte) 17), false);
            sy5Var.c0();
            return sy5Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            e(context, nvbVar, lp9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            d(context, nvbVar, lp9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            f(eVar, context, nvbVar, lp9Var, z);
        }
        return null;
    }

    public static void d(Context context, nvb nvbVar, lp9 lp9Var, boolean z) {
        boolean c = lp9Var.c();
        int i = lp9Var.b;
        TL_iv.pageBlockButtonRow d = lp9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, nvbVar, lp9Var, z, fg6.M0(c ? 2131745674 : 2131745678, null), fg6.M0(2131745682, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : "", new wp9(lp9Var, (byte) 2));
    }

    public static void e(Context context, nvb nvbVar, lp9 lp9Var, boolean z) {
        boolean c = lp9Var.c();
        int i = lp9Var.b;
        TL_iv.pageBlockButtonRow d = lp9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, nvbVar, lp9Var, z, fg6.M0(c ? 2131745673 : 2131745677, null), fg6.M0(2131745680, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://", new wp9(lp9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, nvb nvbVar, lp9 lp9Var, boolean z) {
        boolean c = lp9Var.c();
        LinearLayout j = to9.j(context, 1);
        int i = 0;
        j.setPadding(ul.M(24.0f), 0, ul.M(24.0f), 0);
        String M0 = fg6.M0(2131745681, null);
        int i2 = lp9Var.b;
        TL_iv.pageBlockButtonRow d = lp9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
        EditTextBoldCursor a = a(context, nvbVar, M0, pageButton == null ? "" : mt9.l(pageButton.text));
        j.addView(a, n0f.o(-1, 64));
        hg7 hg7Var = new hg7((Object) a, (Object) eVar, z, (Object) lp9Var, (byte) 13);
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, nvbVar, context) : new be(0, nvbVar, context);
        String M02 = fg6.M0(c ? 2131745672 : 2131745676, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M02;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(fg6.M0(2131747506, null), new og(c, (Object) hg7Var, (Object) a, (Object) lp9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(fg6.M0(2131745679, null), new am9(hg7Var, (byte) 5));
            String M03 = fg6.M0(2131751556, null);
            wp9 wp9Var = new wp9(lp9Var, (byte) 1);
            wdVar.q0 = M03;
            wdVar.r0 = wp9Var;
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            wdVar.H0 = true;
            i = -4;
        } else {
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        }
        j(alertDialog$Builder, a, i, nvbVar);
    }

    public static void g(Context context, nvb nvbVar, lp9 lp9Var, boolean z, String str, String str2, String str3, wp9 wp9Var) {
        LinearLayout j = to9.j(context, 1);
        j.setPadding(ul.M(24.0f), 0, ul.M(24.0f), 0);
        String M0 = fg6.M0(2131745681, null);
        int i = lp9Var.b;
        TL_iv.pageBlockButtonRow d = lp9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        EditTextBoldCursor a = a(context, nvbVar, M0, pageButton == null ? "" : mt9.l(pageButton.text));
        EditTextBoldCursor a2 = a(context, nvbVar, str2, str3);
        j.addView(a, n0f.o(-1, 64));
        j.addView(a2, n0f.o(-1, 64));
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, nvbVar, context) : new be(0, nvbVar, context);
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(fg6.M0(2131747506, null), new db8((Object) a, (Object) a2, (Object) wp9Var, (byte) 7));
        if (lp9Var.c()) {
            alertDialog$Builder.h(fg6.M0(2131751556, null), new wp9(lp9Var, (byte) 3));
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        } else {
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        j(alertDialog$Builder, a, lp9Var.c() ? -3 : 0, nvbVar);
    }

    public static void h(np9 np9Var, boolean z) {
        TL_iv.textButton textbutton;
        cq9 cq9Var = np9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (cq9Var == null || (textbutton = cq9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        String l = z2 ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : mt9.l(np9Var.e);
        np9Var.f.r3(false);
        np9Var.a.J(fg6.M0(z2 ? 2131745674 : 2131745678, null), fg6.M0(2131745682, null), l, false, !z, new yp9(np9Var, (byte) 1));
    }

    public static void i(np9 np9Var, boolean z) {
        TL_iv.textButton textbutton;
        cq9 cq9Var = np9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (cq9Var == null || (textbutton = cq9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl;
        String str = z2 ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://";
        np9Var.f.r3(false);
        np9Var.a.J(fg6.M0(z2 ? 2131745673 : 2131745677, null), fg6.M0(2131745680, null), str, true, !z, new yp9(np9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, nvb nvbVar) {
        wd wdVar = alertDialog$Builder.a;
        wdVar.setOnShowListener(new mh4(editTextBoldCursor, (byte) 1));
        wdVar.t(250L);
        if (i == 0 || !(wdVar.f(i) instanceof TextView)) {
            return;
        }
        qwb.X((TextView) wdVar.f(i), svb.q7, nvbVar);
    }

    public static void k(e eVar, boolean z, aq9 aq9Var) {
        if (eVar == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        xl3 xl3Var = new xl3(bundle);
        xl3Var.E2 = new am9(aq9Var, (byte) 4);
        if (!z) {
            eVar.presentFragment(xl3Var);
            return;
        }
        eh0 eh0Var = new eh0();
        eh0Var.a = true;
        eVar.showAsSheet(xl3Var, eh0Var);
    }
}
