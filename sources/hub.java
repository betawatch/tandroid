// default package

import android.content.SharedPreferences;
import android.widget.TextView;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class hub extends d6 {
    public final /* synthetic */ ThemeActivity a;

    public hub(ThemeActivity themeActivity) {
        this.a = themeActivity;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0151  */
    @Override // d6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i) {
        if (i == -1) {
            this.a.finishFragment();
            return;
        }
        if (i == 1) {
            this.a.v0();
            return;
        }
        if (i == 2) {
            vtb i2 = xtb.B0().i(false);
            TLRPC.TL_theme tL_theme = i2.r;
            ThemeActivity themeActivity = this.a;
            if (tL_theme == null) {
                themeActivity.getMessagesController().I4(i2.b, i2);
                es7.e().k(es7.v4, i2.b, i2);
                return;
            }
            String str = "https://" + themeActivity.getMessagesController().N2 + "/addtheme/" + i2.r.slug;
            this.a.showDialog(new zja(this.a.getParentActivity(), null, str, false, str, false, null));
            return;
        }
        if (i == 3) {
            this.a.w0();
            return;
        }
        if (i == 4) {
            if (this.a.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.a.getParentActivity());
                alertDialog$Builder.a.S = pf6.M0(2131743785, "ThemeResetToDefaultsTitle");
                alertDialog$Builder.a.U = pf6.M0(2131743786, "ThemeResetToDefaultsText");
                alertDialog$Builder.j(pf6.M0(2131745832, "Reset"), new xoa(this, (byte) 27));
                alertDialog$Builder.g(pf6.M0(2131752562, "Cancel"), null);
                pd pdVar = alertDialog$Builder.a;
                this.a.showDialog(pdVar);
                TextView textView = (TextView) pdVar.c(-1);
                if (textView != null) {
                    vub.X(textView, xtb.q7, null);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 5) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
            String str2 = "Blue";
            String string = sharedPreferences.getString("lastDayTheme", "Blue");
            if (xtb.O0(string) == null || xtb.O0(string).o()) {
                string = "Blue";
            }
            String str3 = "Dark Blue";
            String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
            if (xtb.O0(string2) == null || !xtb.O0(string2).o()) {
                string2 = "Dark Blue";
            }
            wtb wtbVar = xtb.I;
            if (!string.equals(string2)) {
                str3 = string2;
            } else if (wtbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                str3 = string2;
                boolean equals = str2.equals(wtbVar.k());
                wtb O0 = !equals ? xtb.O0(str3) : xtb.O0(str2);
                int[] iArr = {(this.a.s.getIconView().getMeasuredWidth() / 2) + r9, (this.a.s.getIconView().getMeasuredHeight() / 2) + r9};
                this.a.s.getIconView().getLocationInWindow(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                es7.e().k(es7.w4, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(equals), this.a.s.getIconView());
                this.a.F0(true);
                xtb.K1(this.a);
            }
            str2 = string;
            boolean equals2 = str2.equals(wtbVar.k());
            if (!equals2) {
            }
            int[] iArr2 = {(this.a.s.getIconView().getMeasuredWidth() / 2) + i3, (this.a.s.getIconView().getMeasuredHeight() / 2) + i4};
            this.a.s.getIconView().getLocationInWindow(iArr2);
            int i32 = iArr2[0];
            int i42 = iArr2[1];
            es7.e().k(es7.w4, O0, Boolean.FALSE, iArr2, -1, Boolean.valueOf(equals2), this.a.s.getIconView());
            this.a.F0(true);
            xtb.K1(this.a);
        }
    }
}
