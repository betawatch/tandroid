// default package

import android.content.SharedPreferences;
import android.widget.TextView;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class oyb extends d6 {
    public final /* synthetic */ ThemeActivity a;

    public oyb(ThemeActivity themeActivity) {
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
            cyb i2 = eyb.A0().i(false);
            TLRPC.TL_theme tL_theme = i2.r;
            ThemeActivity themeActivity = this.a;
            if (tL_theme == null) {
                themeActivity.getMessagesController().K4(i2.b, i2);
                sv7.e().k(sv7.x4, i2.b, i2);
                return;
            }
            String str = "https://" + themeActivity.getMessagesController().P2 + "/addtheme/" + i2.r.slug;
            this.a.showDialog(new una(this.a.getParentActivity(), null, str, false, str, false, null));
            return;
        }
        if (i == 3) {
            this.a.x0();
            return;
        }
        if (i == 4) {
            if (this.a.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.a.getParentActivity());
                alertDialog$Builder.a.S = ii6.M0(2131743702, "ThemeResetToDefaultsTitle");
                alertDialog$Builder.a.U = ii6.M0(2131743703, "ThemeResetToDefaultsText");
                alertDialog$Builder.j(ii6.M0(2131745757, "Reset"), new npa(this, (byte) 28));
                alertDialog$Builder.g(ii6.M0(2131752564, "Cancel"), null);
                de deVar = alertDialog$Builder.a;
                this.a.showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    gzb.X(textView, eyb.k7, null);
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
            if (eyb.O0(string) == null || eyb.O0(string).o()) {
                string = "Blue";
            }
            String str3 = "Dark Blue";
            String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
            if (eyb.O0(string2) == null || !eyb.O0(string2).o()) {
                string2 = "Dark Blue";
            }
            dyb dybVar = eyb.I;
            if (!string.equals(string2)) {
                str3 = string2;
            } else if (dybVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                str3 = string2;
                boolean equals = str2.equals(dybVar.k());
                dyb O0 = !equals ? eyb.O0(str3) : eyb.O0(str2);
                int[] iArr = {(this.a.s.getIconView().getMeasuredWidth() / 2) + r9, (this.a.s.getIconView().getMeasuredHeight() / 2) + r9};
                this.a.s.getIconView().getLocationInWindow(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                sv7.e().k(sv7.y4, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(equals), this.a.s.getIconView());
                this.a.H0(true);
                eyb.L1(this.a);
            }
            str2 = string;
            boolean equals2 = str2.equals(dybVar.k());
            if (!equals2) {
            }
            int[] iArr2 = {(this.a.s.getIconView().getMeasuredWidth() / 2) + i3, (this.a.s.getIconView().getMeasuredHeight() / 2) + i4};
            this.a.s.getIconView().getLocationInWindow(iArr2);
            int i32 = iArr2[0];
            int i42 = iArr2[1];
            sv7.e().k(sv7.y4, O0, Boolean.FALSE, iArr2, -1, Boolean.valueOf(equals2), this.a.s.getIconView());
            this.a.H0(true);
            eyb.L1(this.a);
        }
    }
}
