// default package

import android.content.SharedPreferences;
import android.widget.TextView;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class qyb extends d6 {
    public final /* synthetic */ ThemeActivity a;

    public qyb(ThemeActivity themeActivity) {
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
            eyb i2 = gyb.A0().i(false);
            TLRPC.TL_theme tL_theme = i2.r;
            ThemeActivity themeActivity = this.a;
            if (tL_theme == null) {
                themeActivity.getMessagesController().K4(i2.b, i2);
                uv7.e().k(uv7.x4, i2.b, i2);
                return;
            }
            String str = "https://" + themeActivity.getMessagesController().P2 + "/addtheme/" + i2.r.slug;
            this.a.showDialog(new wna(this.a.getParentActivity(), null, str, false, str, false, null));
            return;
        }
        if (i == 3) {
            this.a.x0();
            return;
        }
        if (i == 4) {
            if (this.a.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.a.getParentActivity());
                alertDialog$Builder.a.S = ki6.M0(2131743702, "ThemeResetToDefaultsTitle");
                alertDialog$Builder.a.U = ki6.M0(2131743703, "ThemeResetToDefaultsText");
                alertDialog$Builder.j(ki6.M0(2131745757, "Reset"), new ppa(this, (byte) 28));
                alertDialog$Builder.g(ki6.M0(2131752564, "Cancel"), null);
                de deVar = alertDialog$Builder.a;
                this.a.showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    izb.X(textView, gyb.k7, null);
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
            if (gyb.O0(string) == null || gyb.O0(string).o()) {
                string = "Blue";
            }
            String str3 = "Dark Blue";
            String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
            if (gyb.O0(string2) == null || !gyb.O0(string2).o()) {
                string2 = "Dark Blue";
            }
            fyb fybVar = gyb.I;
            if (!string.equals(string2)) {
                str3 = string2;
            } else if (fybVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                str3 = string2;
                boolean equals = str2.equals(fybVar.k());
                fyb O0 = !equals ? gyb.O0(str3) : gyb.O0(str2);
                int[] iArr = {(this.a.s.getIconView().getMeasuredWidth() / 2) + r9, (this.a.s.getIconView().getMeasuredHeight() / 2) + r9};
                this.a.s.getIconView().getLocationInWindow(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                uv7.e().k(uv7.y4, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(equals), this.a.s.getIconView());
                this.a.H0(true);
                gyb.L1(this.a);
            }
            str2 = string;
            boolean equals2 = str2.equals(fybVar.k());
            if (!equals2) {
            }
            int[] iArr2 = {(this.a.s.getIconView().getMeasuredWidth() / 2) + i3, (this.a.s.getIconView().getMeasuredHeight() / 2) + i4};
            this.a.s.getIconView().getLocationInWindow(iArr2);
            int i32 = iArr2[0];
            int i42 = iArr2[1];
            uv7.e().k(uv7.y4, O0, Boolean.FALSE, iArr2, -1, Boolean.valueOf(equals2), this.a.s.getIconView());
            this.a.H0(true);
            gyb.L1(this.a);
        }
    }
}
