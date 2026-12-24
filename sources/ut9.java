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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public abstract class ut9 {
    public static EditTextBoldCursor a(Context context, k0c k0cVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        r1c.X(editTextBoldCursor, p0c.d5, k0cVar);
        editTextBoldCursor.setHintText(str);
        r1c.l(editTextBoldCursor, 34, p0c.B6, k0cVar);
        r1c.l(editTextBoldCursor, 35, p0c.F6, k0cVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        r1c.F(editTextBoldCursor, p0c.e6, p0c.f6, p0c.j7, k0cVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        r1c.C(editTextBoldCursor, p0c.fg, k0cVar);
        r1c.l(editTextBoldCursor, 36, p0c.gg, k0cVar);
        return editTextBoldCursor;
    }

    public static g16 b(g16 g16Var, e eVar, final gt9 gt9Var, final boolean z) {
        TL_iv.textButton textbutton;
        vt9 vt9Var = gt9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (vt9Var == null || (textbutton = vt9Var.a) == null) ? null : textbutton.type;
        final byte b = 1;
        if (inlineButtonType == null) {
            final byte b2 = 0;
            g16Var.b(R.drawable.media_link_24, wi6.M0(2131752182, null), new Runnable() { // from class: qt9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    boolean z2 = z;
                    gt9 gt9Var2 = gt9Var;
                    switch (b3) {
                        case 0:
                            ut9.i(gt9Var2, z2);
                            break;
                        default:
                            ut9.h(gt9Var2, z2);
                            break;
                    }
                }
            }, false);
            g16Var.b(R.drawable.msg_copy, wi6.M0(2131751723, null), new Runnable() { // from class: qt9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    boolean z2 = z;
                    gt9 gt9Var2 = gt9Var;
                    switch (b3) {
                        case 0:
                            ut9.i(gt9Var2, z2);
                            break;
                        default:
                            ut9.h(gt9Var2, z2);
                            break;
                    }
                }
            }, false);
            g16Var.b(R.drawable.left_status_profile, wi6.M0(2131745588, null), new kz6((Object) eVar, (Object) gt9Var, z, (byte) 19), false);
            g16Var.c0();
            return g16Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            i(gt9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            h(gt9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            gt9Var.f.s3(true);
            k(eVar, z, new rt9(gt9Var, (byte) 2));
        }
        return null;
    }

    public static g16 c(g16 g16Var, e eVar, final Context context, final k0c k0cVar, final et9 et9Var, final boolean z) {
        int i = et9Var.b;
        TL_iv.pageBlockButtonRow d = et9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        if (inlineButtonType == null) {
            final byte b = 0;
            g16Var.b(R.drawable.media_link_24, wi6.M0(2131752182, null), new Runnable() { // from class: st9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z2 = z;
                    et9 et9Var2 = et9Var;
                    k0c k0cVar2 = k0cVar;
                    Context context2 = context;
                    switch (b2) {
                        case 0:
                            ut9.e(context2, k0cVar2, et9Var2, z2);
                            break;
                        default:
                            ut9.d(context2, k0cVar2, et9Var2, z2);
                            break;
                    }
                }
            }, false);
            final byte b2 = 1;
            g16Var.b(R.drawable.msg_copy, wi6.M0(2131751723, null), new Runnable() { // from class: st9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z2 = z;
                    et9 et9Var2 = et9Var;
                    k0c k0cVar2 = k0cVar;
                    Context context2 = context;
                    switch (b22) {
                        case 0:
                            ut9.e(context2, k0cVar2, et9Var2, z2);
                            break;
                        default:
                            ut9.d(context2, k0cVar2, et9Var2, z2);
                            break;
                    }
                }
            }, false);
            g16Var.b(R.drawable.left_status_profile, wi6.M0(2131745588, null), new oi7(eVar, (Object) context, (Object) k0cVar, (Object) et9Var, z, (byte) 17), false);
            g16Var.c0();
            return g16Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            e(context, k0cVar, et9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            d(context, k0cVar, et9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            f(eVar, context, k0cVar, et9Var, z);
        }
        return null;
    }

    public static void d(Context context, k0c k0cVar, et9 et9Var, boolean z) {
        boolean c = et9Var.c();
        int i = et9Var.b;
        TL_iv.pageBlockButtonRow d = et9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, k0cVar, et9Var, z, wi6.M0(c ? 2131745591 : 2131745595, null), wi6.M0(2131745599, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : "", new pt9(et9Var, (byte) 2));
    }

    public static void e(Context context, k0c k0cVar, et9 et9Var, boolean z) {
        boolean c = et9Var.c();
        int i = et9Var.b;
        TL_iv.pageBlockButtonRow d = et9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, k0cVar, et9Var, z, wi6.M0(c ? 2131745590 : 2131745594, null), wi6.M0(2131745597, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://", new pt9(et9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, k0c k0cVar, et9 et9Var, boolean z) {
        boolean c = et9Var.c();
        LinearLayout i = nu9.i(context, 1);
        int i2 = 0;
        i.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
        String M0 = wi6.M0(2131745598, null);
        int i3 = et9Var.b;
        TL_iv.pageBlockButtonRow d = et9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i3 < 0 || i3 >= d.buttons.size()) ? null : d.buttons.get(i3);
        EditTextBoldCursor a = a(context, k0cVar, M0, pageButton == null ? "" : fx9.l(pageButton.text));
        i.addView(a, o6f.o(-1, 64));
        sj7 sj7Var = new sj7((Object) a, (Object) eVar, z, (Object) et9Var, (byte) 12);
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, k0cVar, context) : new ie(0, k0cVar, context);
        String M02 = wi6.M0(c ? 2131745589 : 2131745593, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M02;
        alertDialog$Builder.n(i);
        alertDialog$Builder.j(wi6.M0(2131747424, null), new ug(c, (Object) sj7Var, (Object) a, (Object) et9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(wi6.M0(2131745596, null), new gh9((Object) sj7Var, (byte) 8));
            String M03 = wi6.M0(2131751554, null);
            pt9 pt9Var = new pt9(et9Var, (byte) 1);
            deVar.q0 = M03;
            deVar.r0 = pt9Var;
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
            deVar.H0 = true;
            i2 = -4;
        } else {
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        }
        j(alertDialog$Builder, a, i2, k0cVar);
    }

    public static void g(Context context, k0c k0cVar, et9 et9Var, boolean z, String str, String str2, String str3, pt9 pt9Var) {
        LinearLayout i = nu9.i(context, 1);
        i.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
        String M0 = wi6.M0(2131745598, null);
        int i2 = et9Var.b;
        TL_iv.pageBlockButtonRow d = et9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
        EditTextBoldCursor a = a(context, k0cVar, M0, pageButton == null ? "" : fx9.l(pageButton.text));
        EditTextBoldCursor a2 = a(context, k0cVar, str2, str3);
        i.addView(a, o6f.o(-1, 64));
        i.addView(a2, o6f.o(-1, 64));
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, k0cVar, context) : new ie(0, k0cVar, context);
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(i);
        alertDialog$Builder.j(wi6.M0(2131747424, null), new ve8((Object) a, (Object) a2, (Object) pt9Var, (byte) 7));
        if (et9Var.c()) {
            alertDialog$Builder.h(wi6.M0(2131751554, null), new pt9(et9Var, (byte) 3));
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        } else {
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        j(alertDialog$Builder, a, et9Var.c() ? -3 : 0, k0cVar);
    }

    public static void h(gt9 gt9Var, boolean z) {
        TL_iv.textButton textbutton;
        vt9 vt9Var = gt9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (vt9Var == null || (textbutton = vt9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        String l = z2 ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : fx9.l(gt9Var.e);
        gt9Var.f.s3(false);
        gt9Var.a.J(wi6.M0(z2 ? 2131745591 : 2131745595, null), wi6.M0(2131745599, null), l, false, !z, new rt9(gt9Var, (byte) 1));
    }

    public static void i(gt9 gt9Var, boolean z) {
        TL_iv.textButton textbutton;
        vt9 vt9Var = gt9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (vt9Var == null || (textbutton = vt9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl;
        String str = z2 ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://";
        gt9Var.f.s3(false);
        gt9Var.a.J(wi6.M0(z2 ? 2131745590 : 2131745594, null), wi6.M0(2131745597, null), str, true, !z, new rt9(gt9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, k0c k0cVar) {
        de deVar = alertDialog$Builder.a;
        deVar.setOnShowListener(new ci4(editTextBoldCursor, (byte) 1));
        deVar.r(250L);
        if (i == 0 || !(deVar.d(i) instanceof TextView)) {
            return;
        }
        r1c.X((TextView) deVar.d(i), p0c.k7, k0cVar);
    }

    public static void k(e eVar, boolean z, tt9 tt9Var) {
        if (eVar == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        om3 om3Var = new om3(bundle);
        om3Var.E2 = new gh9((Object) tt9Var, (byte) 7);
        if (!z) {
            eVar.presentFragment(om3Var);
            return;
        }
        kh0 kh0Var = new kh0();
        kh0Var.a = true;
        eVar.showAsSheet(om3Var, kh0Var);
    }
}
