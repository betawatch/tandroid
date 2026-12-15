// default package

import android.content.SharedPreferences;
import android.widget.TextView;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class myb extends d6 {
    public final /* synthetic */ ThemeActivity a;

    public myb(ThemeActivity themeActivity) {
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
            this.a.w0();
            return;
        }
        if (i == 2) {
            ayb i2 = cyb.A0().i(false);
            TLRPC.TL_theme tL_theme = i2.r;
            ThemeActivity themeActivity = this.a;
            if (tL_theme == null) {
                themeActivity.getMessagesController().K4(i2.b, i2);
                rv7.e().k(rv7.x4, i2.b, i2);
                return;
            }
            String str = "https://" + themeActivity.getMessagesController().P2 + "/addtheme/" + i2.r.slug;
            this.a.showDialog(new tna(this.a.getParentActivity(), null, str, false, str, false, null));
            return;
        }
        if (i == 3) {
            this.a.x0();
            return;
        }
        if (i == 4) {
            if (this.a.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.a.getParentActivity());
                alertDialog$Builder.a.S = hi6.M0(2131743702, "ThemeResetToDefaultsTitle");
                alertDialog$Builder.a.U = hi6.M0(2131743703, "ThemeResetToDefaultsText");
                alertDialog$Builder.j(hi6.M0(2131745757, "Reset"), new mpa(this, (byte) 28));
                alertDialog$Builder.g(hi6.M0(2131752564, "Cancel"), null);
                de deVar = alertDialog$Builder.a;
                this.a.showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    ezb.X(textView, cyb.k7, null);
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
            if (cyb.O0(string) == null || cyb.O0(string).o()) {
                string = "Blue";
            }
            String str3 = "Dark Blue";
            String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
            if (cyb.O0(string2) == null || !cyb.O0(string2).o()) {
                string2 = "Dark Blue";
            }
            byb bybVar = cyb.I;
            if (!string.equals(string2)) {
                str3 = string2;
            } else if (bybVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                str3 = string2;
                boolean equals = str2.equals(bybVar.k());
                byb O0 = !equals ? cyb.O0(str3) : cyb.O0(str2);
                int[] iArr = {(this.a.s.getIconView().getMeasuredWidth() / 2) + r9, (this.a.s.getIconView().getMeasuredHeight() / 2) + r9};
                this.a.s.getIconView().getLocationInWindow(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                rv7.e().k(rv7.y4, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(equals), this.a.s.getIconView());
                this.a.H0(true);
                cyb.L1(this.a);
            }
            str2 = string;
            boolean equals2 = str2.equals(bybVar.k());
            if (!equals2) {
            }
            int[] iArr2 = {(this.a.s.getIconView().getMeasuredWidth() / 2) + i3, (this.a.s.getIconView().getMeasuredHeight() / 2) + i4};
            this.a.s.getIconView().getLocationInWindow(iArr2);
            int i32 = iArr2[0];
            int i42 = iArr2[1];
            rv7.e().k(rv7.y4, O0, Boolean.FALSE, iArr2, -1, Boolean.valueOf(equals2), this.a.s.getIconView());
            this.a.H0(true);
            cyb.L1(this.a);
        }
    }
}
