// default package

import android.content.SharedPreferences;
import android.widget.TextView;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class gub extends d6 {
    public final /* synthetic */ ThemeActivity a;

    public gub(ThemeActivity themeActivity) {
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
            utb i2 = wtb.B0().i(false);
            TLRPC.TL_theme tL_theme = i2.r;
            ThemeActivity themeActivity = this.a;
            if (tL_theme == null) {
                themeActivity.getMessagesController().K4(i2.b, i2);
                es7.e().k(es7.v4, i2.b, i2);
                return;
            }
            String str = "https://" + themeActivity.getMessagesController().P2 + "/addtheme/" + i2.r.slug;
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
                alertDialog$Builder.a.S = qf6.M0(2131743783, "ThemeResetToDefaultsTitle");
                alertDialog$Builder.a.U = qf6.M0(2131743784, "ThemeResetToDefaultsText");
                alertDialog$Builder.j(qf6.M0(2131745830, "Reset"), new xoa(this, (byte) 27));
                alertDialog$Builder.g(qf6.M0(2131752562, "Cancel"), null);
                qd qdVar = alertDialog$Builder.a;
                this.a.showDialog(qdVar);
                TextView textView = (TextView) qdVar.c(-1);
                if (textView != null) {
                    uub.X(textView, wtb.q7, null);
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
            if (wtb.O0(string) == null || wtb.O0(string).o()) {
                string = "Blue";
            }
            String str3 = "Dark Blue";
            String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
            if (wtb.O0(string2) == null || !wtb.O0(string2).o()) {
                string2 = "Dark Blue";
            }
            vtb vtbVar = wtb.I;
            if (!string.equals(string2)) {
                str3 = string2;
            } else if (vtbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                str3 = string2;
                boolean equals = str2.equals(vtbVar.k());
                vtb O0 = !equals ? wtb.O0(str3) : wtb.O0(str2);
                int[] iArr = {(this.a.s.getIconView().getMeasuredWidth() / 2) + r9, (this.a.s.getIconView().getMeasuredHeight() / 2) + r9};
                this.a.s.getIconView().getLocationInWindow(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                es7.e().k(es7.w4, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(equals), this.a.s.getIconView());
                this.a.F0(true);
                wtb.K1(this.a);
            }
            str2 = string;
            boolean equals2 = str2.equals(vtbVar.k());
            if (!equals2) {
            }
            int[] iArr2 = {(this.a.s.getIconView().getMeasuredWidth() / 2) + i3, (this.a.s.getIconView().getMeasuredHeight() / 2) + i4};
            this.a.s.getIconView().getLocationInWindow(iArr2);
            int i32 = iArr2[0];
            int i42 = iArr2[1];
            es7.e().k(es7.w4, O0, Boolean.FALSE, iArr2, -1, Boolean.valueOf(equals2), this.a.s.getIconView());
            this.a.F0(true);
            wtb.K1(this.a);
        }
    }
}
