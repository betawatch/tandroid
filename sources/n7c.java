// default package

import android.content.SharedPreferences;
import android.widget.TextView;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class n7c extends d6 {
    public final /* synthetic */ ThemeActivity a;

    public n7c(ThemeActivity themeActivity) {
        this.a = themeActivity;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x014f  */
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
            this.a.D0();
            return;
        }
        if (i == 2) {
            b7c i2 = d7c.B0().i(false);
            TLRPC.TL_theme tL_theme = i2.r;
            ThemeActivity themeActivity = this.a;
            if (tL_theme == null) {
                themeActivity.getMessagesController().P4(i2.b, i2);
                v28.e().k(v28.B4, i2.b, i2);
                return;
            }
            String str = "https://" + themeActivity.getMessagesController().S2 + "/addtheme/" + i2.r.slug;
            this.a.showDialog(new jwa(this.a.getParentActivity(), null, str, false, str, false, null));
            return;
        }
        if (i == 3) {
            this.a.E0();
            return;
        }
        if (i == 4) {
            if (this.a.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.a.getParentActivity());
                alertDialog$Builder.a.V = uo6.M0(2131743595, "ThemeResetToDefaultsTitle");
                alertDialog$Builder.a.X = uo6.M0(2131743596, "ThemeResetToDefaultsText");
                alertDialog$Builder.j(uo6.M0(2131745679, "Reset"), new p0c(this, (byte) 3));
                alertDialog$Builder.g(uo6.M0(2131752532, "Cancel"), null);
                ef efVar = alertDialog$Builder.a;
                this.a.showDialog(efVar);
                TextView textView = (TextView) efVar.d(-1);
                if (textView != null) {
                    f8c.X(textView, d7c.k7, null);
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
            if (d7c.Q0(string) == null || d7c.Q0(string).o()) {
                string = "Blue";
            }
            String str3 = "Dark Blue";
            String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
            if (d7c.Q0(string2) == null || !d7c.Q0(string2).o()) {
                string2 = "Dark Blue";
            }
            c7c c7cVar = d7c.I;
            if (!string.equals(string2)) {
                str3 = string2;
            } else if (c7cVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                str3 = string2;
                boolean equals = str2.equals(c7cVar.k());
                c7c Q0 = !equals ? d7c.Q0(str3) : d7c.Q0(str2);
                int[] iArr = {(this.a.s.getIconView().getMeasuredWidth() / 2) + r9, (this.a.s.getIconView().getMeasuredHeight() / 2) + r9};
                this.a.s.getIconView().getLocationInWindow(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                v28.e().k(v28.C4, Q0, Boolean.FALSE, iArr, -1, Boolean.valueOf(equals), this.a.s.getIconView());
                this.a.O0(true);
                d7c.M1(this.a);
            }
            str2 = string;
            boolean equals2 = str2.equals(c7cVar.k());
            if (!equals2) {
            }
            int[] iArr2 = {(this.a.s.getIconView().getMeasuredWidth() / 2) + i3, (this.a.s.getIconView().getMeasuredHeight() / 2) + i4};
            this.a.s.getIconView().getLocationInWindow(iArr2);
            int i32 = iArr2[0];
            int i42 = iArr2[1];
            v28.e().k(v28.C4, Q0, Boolean.FALSE, iArr2, -1, Boolean.valueOf(equals2), this.a.s.getIconView());
            this.a.O0(true);
            d7c.M1(this.a);
        }
    }
}
