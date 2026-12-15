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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class tr9 {
    public static EditTextBoldCursor a(Context context, rxb rxbVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        xyb.X(editTextBoldCursor, vxb.d5, rxbVar);
        editTextBoldCursor.setHintText(str);
        xyb.l(editTextBoldCursor, 34, vxb.B6, rxbVar);
        xyb.l(editTextBoldCursor, 35, vxb.F6, rxbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        xyb.F(editTextBoldCursor, vxb.e6, vxb.f6, vxb.j7, rxbVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        xyb.C(editTextBoldCursor, vxb.fg, rxbVar);
        xyb.l(editTextBoldCursor, 36, vxb.gg, rxbVar);
        return editTextBoldCursor;
    }

    public static q06 b(q06 q06Var, e eVar, final fr9 fr9Var, final boolean z) {
        TL_iv.textButton textbutton;
        ur9 ur9Var = fr9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (ur9Var == null || (textbutton = ur9Var.a) == null) ? null : textbutton.type;
        final byte b = 1;
        if (inlineButtonType == null) {
            final byte b2 = 0;
            q06Var.b(R.drawable.media_link_24, fi6.M0(2131752185, null), new Runnable() { // from class: pr9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    boolean z2 = z;
                    fr9 fr9Var2 = fr9Var;
                    switch (b3) {
                        case 0:
                            tr9.i(fr9Var2, z2);
                            break;
                        default:
                            tr9.h(fr9Var2, z2);
                            break;
                    }
                }
            }, false);
            q06Var.b(R.drawable.msg_copy, fi6.M0(2131751726, null), new Runnable() { // from class: pr9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    boolean z2 = z;
                    fr9 fr9Var2 = fr9Var;
                    switch (b3) {
                        case 0:
                            tr9.i(fr9Var2, z2);
                            break;
                        default:
                            tr9.h(fr9Var2, z2);
                            break;
                    }
                }
            }, false);
            q06Var.b(R.drawable.left_status_profile, fi6.M0(2131745638, null), new ey6((Object) eVar, (Object) fr9Var, z, (byte) 19), false);
            q06Var.c0();
            return q06Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            i(fr9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            h(fr9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            fr9Var.f.r3(true);
            k(eVar, z, new qr9(fr9Var, (byte) 2));
        }
        return null;
    }

    public static q06 c(q06 q06Var, e eVar, final Context context, final rxb rxbVar, final dr9 dr9Var, final boolean z) {
        int i = dr9Var.b;
        TL_iv.pageBlockButtonRow d = dr9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        if (inlineButtonType == null) {
            final byte b = 0;
            q06Var.b(R.drawable.media_link_24, fi6.M0(2131752185, null), new Runnable() { // from class: rr9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z2 = z;
                    dr9 dr9Var2 = dr9Var;
                    rxb rxbVar2 = rxbVar;
                    Context context2 = context;
                    switch (b2) {
                        case 0:
                            tr9.e(context2, rxbVar2, dr9Var2, z2);
                            break;
                        default:
                            tr9.d(context2, rxbVar2, dr9Var2, z2);
                            break;
                    }
                }
            }, false);
            final byte b2 = 1;
            q06Var.b(R.drawable.msg_copy, fi6.M0(2131751726, null), new Runnable() { // from class: rr9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z2 = z;
                    dr9 dr9Var2 = dr9Var;
                    rxb rxbVar2 = rxbVar;
                    Context context2 = context;
                    switch (b22) {
                        case 0:
                            tr9.e(context2, rxbVar2, dr9Var2, z2);
                            break;
                        default:
                            tr9.d(context2, rxbVar2, dr9Var2, z2);
                            break;
                    }
                }
            }, false);
            q06Var.b(R.drawable.left_status_profile, fi6.M0(2131745638, null), new fh7(eVar, (Object) context, (Object) rxbVar, (Object) dr9Var, z, (byte) 17), false);
            q06Var.c0();
            return q06Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            e(context, rxbVar, dr9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            d(context, rxbVar, dr9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            f(eVar, context, rxbVar, dr9Var, z);
        }
        return null;
    }

    public static void d(Context context, rxb rxbVar, dr9 dr9Var, boolean z) {
        boolean c = dr9Var.c();
        int i = dr9Var.b;
        TL_iv.pageBlockButtonRow d = dr9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, rxbVar, dr9Var, z, fi6.M0(c ? 2131745641 : 2131745645, null), fi6.M0(2131745649, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : "", new or9(dr9Var, (byte) 2));
    }

    public static void e(Context context, rxb rxbVar, dr9 dr9Var, boolean z) {
        boolean c = dr9Var.c();
        int i = dr9Var.b;
        TL_iv.pageBlockButtonRow d = dr9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, rxbVar, dr9Var, z, fi6.M0(c ? 2131745640 : 2131745644, null), fi6.M0(2131745647, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://", new or9(dr9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, rxb rxbVar, dr9 dr9Var, boolean z) {
        boolean c = dr9Var.c();
        LinearLayout i = ms9.i(context, 1);
        int i2 = 0;
        i.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
        String M0 = fi6.M0(2131745648, null);
        int i3 = dr9Var.b;
        TL_iv.pageBlockButtonRow d = dr9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i3 < 0 || i3 >= d.buttons.size()) ? null : d.buttons.get(i3);
        EditTextBoldCursor a = a(context, rxbVar, M0, pageButton == null ? "" : ev9.l(pageButton.text));
        i.addView(a, x2f.o(-1, 64));
        ki7 ki7Var = new ki7((Object) a, (Object) eVar, z, (Object) dr9Var, (byte) 12);
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, rxbVar, context) : new ie(0, rxbVar, context);
        String M02 = fi6.M0(c ? 2131745639 : 2131745643, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M02;
        alertDialog$Builder.n(i);
        alertDialog$Builder.j(fi6.M0(2131747473, null), new ug(c, (Object) ki7Var, (Object) a, (Object) dr9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(fi6.M0(2131745646, null), new qn9(ki7Var, (byte) 5));
            String M03 = fi6.M0(2131751557, null);
            or9 or9Var = new or9(dr9Var, (byte) 1);
            deVar.q0 = M03;
            deVar.r0 = or9Var;
            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
            deVar.H0 = true;
            i2 = -4;
        } else {
            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
        }
        j(alertDialog$Builder, a, i2, rxbVar);
    }

    public static void g(Context context, rxb rxbVar, dr9 dr9Var, boolean z, String str, String str2, String str3, or9 or9Var) {
        LinearLayout i = ms9.i(context, 1);
        i.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
        String M0 = fi6.M0(2131745648, null);
        int i2 = dr9Var.b;
        TL_iv.pageBlockButtonRow d = dr9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
        EditTextBoldCursor a = a(context, rxbVar, M0, pageButton == null ? "" : ev9.l(pageButton.text));
        EditTextBoldCursor a2 = a(context, rxbVar, str2, str3);
        i.addView(a, x2f.o(-1, 64));
        i.addView(a2, x2f.o(-1, 64));
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, rxbVar, context) : new ie(0, rxbVar, context);
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(i);
        alertDialog$Builder.j(fi6.M0(2131747473, null), new bd8((Object) a, (Object) a2, (Object) or9Var, (byte) 7));
        if (dr9Var.c()) {
            alertDialog$Builder.h(fi6.M0(2131751557, null), new or9(dr9Var, (byte) 3));
            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
        } else {
            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        j(alertDialog$Builder, a, dr9Var.c() ? -3 : 0, rxbVar);
    }

    public static void h(fr9 fr9Var, boolean z) {
        TL_iv.textButton textbutton;
        ur9 ur9Var = fr9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (ur9Var == null || (textbutton = ur9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        String l = z2 ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : ev9.l(fr9Var.e);
        fr9Var.f.r3(false);
        fr9Var.a.J(fi6.M0(z2 ? 2131745641 : 2131745645, null), fi6.M0(2131745649, null), l, false, !z, new qr9(fr9Var, (byte) 1));
    }

    public static void i(fr9 fr9Var, boolean z) {
        TL_iv.textButton textbutton;
        ur9 ur9Var = fr9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (ur9Var == null || (textbutton = ur9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl;
        String str = z2 ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://";
        fr9Var.f.r3(false);
        fr9Var.a.J(fi6.M0(z2 ? 2131745640 : 2131745644, null), fi6.M0(2131745647, null), str, true, !z, new qr9(fr9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, rxb rxbVar) {
        de deVar = alertDialog$Builder.a;
        deVar.setOnShowListener(new ci4(editTextBoldCursor, (byte) 1));
        deVar.r(250L);
        if (i == 0 || !(deVar.d(i) instanceof TextView)) {
            return;
        }
        xyb.X((TextView) deVar.d(i), vxb.k7, rxbVar);
    }

    public static void k(e eVar, boolean z, sr9 sr9Var) {
        if (eVar == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        nm3 nm3Var = new nm3(bundle);
        nm3Var.E2 = new qn9(sr9Var, (byte) 4);
        if (!z) {
            eVar.presentFragment(nm3Var);
            return;
        }
        kh0 kh0Var = new kh0();
        kh0Var.a = true;
        eVar.showAsSheet(nm3Var, kh0Var);
    }
}
