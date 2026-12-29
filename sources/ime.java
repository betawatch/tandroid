// default package

import android.content.SharedPreferences;
import android.widget.TextView;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ime extends c6 {
    public final /* synthetic */ ThemeActivity a;

    public ime(ThemeActivity themeActivity) {
        this.a = themeActivity;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0150  */
    @Override // c6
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
            wle i2 = yle.B0().i(false);
            TLRPC.TL_theme tL_theme = i2.r;
            ThemeActivity themeActivity = this.a;
            if (tL_theme == null) {
                themeActivity.getMessagesController().O4(i2.b, i2);
                ex7.e().k(ex7.B4, i2.b, i2);
                return;
            }
            String str = "https://" + themeActivity.getMessagesController().S2 + "/addtheme/" + i2.r.slug;
            this.a.showDialog(new noa(this.a.getParentActivity(), null, str, false, str, false, null));
            return;
        }
        if (i == 3) {
            this.a.E0();
            return;
        }
        if (i == 4) {
            if (this.a.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.a.getParentActivity());
                alertDialog$Builder.a.V = fj6.M0(2131743561, "ThemeResetToDefaultsTitle");
                alertDialog$Builder.a.X = fj6.M0(2131743562, "ThemeResetToDefaultsText");
                alertDialog$Builder.j(fj6.M0(2131745646, "Reset"), new tlb(this, (byte) 6));
                alertDialog$Builder.g(fj6.M0(2131752532, "Cancel"), null);
                ze zeVar = alertDialog$Builder.a;
                this.a.showDialog(zeVar);
                TextView textView = (TextView) zeVar.d(-1);
                if (textView != null) {
                    ane.X(textView, yle.k7, null);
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
            if (yle.Q0(string) == null || yle.Q0(string).o()) {
                string = "Blue";
            }
            String str3 = "Dark Blue";
            String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
            if (yle.Q0(string2) == null || !yle.Q0(string2).o()) {
                string2 = "Dark Blue";
            }
            xle xleVar = yle.I;
            if (!string.equals(string2)) {
                str3 = string2;
            } else if (xleVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                str3 = string2;
                boolean equals = str2.equals(xleVar.k());
                xle Q0 = !equals ? yle.Q0(str3) : yle.Q0(str2);
                int[] iArr = {(this.a.s.getIconView().getMeasuredWidth() / 2) + r10, (this.a.s.getIconView().getMeasuredHeight() / 2) + r10};
                this.a.s.getIconView().getLocationInWindow(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                ex7.e().k(ex7.C4, Q0, Boolean.FALSE, iArr, -1, Boolean.valueOf(equals), this.a.s.getIconView());
                this.a.O0(true);
                yle.M1(this.a);
            }
            str2 = string;
            boolean equals2 = str2.equals(xleVar.k());
            if (!equals2) {
            }
            int[] iArr2 = {(this.a.s.getIconView().getMeasuredWidth() / 2) + i3, (this.a.s.getIconView().getMeasuredHeight() / 2) + i4};
            this.a.s.getIconView().getLocationInWindow(iArr2);
            int i32 = iArr2[0];
            int i42 = iArr2[1];
            ex7.e().k(ex7.C4, Q0, Boolean.FALSE, iArr2, -1, Boolean.valueOf(equals2), this.a.s.getIconView());
            this.a.O0(true);
            yle.M1(this.a);
        }
    }
}
