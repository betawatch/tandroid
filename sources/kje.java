// default package

import android.content.SharedPreferences;
import android.widget.TextView;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class kje extends c6 {
    public final /* synthetic */ ThemeActivity a;

    public kje(ThemeActivity themeActivity) {
        this.a = themeActivity;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x014f  */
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
            yie i2 = aje.B0().i(false);
            TLRPC.TL_theme tL_theme = i2.r;
            ThemeActivity themeActivity = this.a;
            if (tL_theme == null) {
                themeActivity.getMessagesController().Q4(i2.b, i2);
                yv7.e().k(yv7.B4, i2.b, i2);
                return;
            }
            String str = "https://" + themeActivity.getMessagesController().S2 + "/addtheme/" + i2.r.slug;
            this.a.showDialog(new rma(this.a.getParentActivity(), null, str, false, str, false, null));
            return;
        }
        if (i == 3) {
            this.a.E0();
            return;
        }
        if (i == 4) {
            if (this.a.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.a.getParentActivity());
                alertDialog$Builder.a.V = ki6.M0(2131743595, "ThemeResetToDefaultsTitle");
                alertDialog$Builder.a.X = ki6.M0(2131743596, "ThemeResetToDefaultsText");
                alertDialog$Builder.j(ki6.M0(2131745679, "Reset"), new uce(this, (byte) 3));
                alertDialog$Builder.g(ki6.M0(2131752532, "Cancel"), null);
                ze zeVar = alertDialog$Builder.a;
                this.a.showDialog(zeVar);
                TextView textView = (TextView) zeVar.d(-1);
                if (textView != null) {
                    cke.X(textView, aje.k7, null);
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
            if (aje.Q0(string) == null || aje.Q0(string).o()) {
                string = "Blue";
            }
            String str3 = "Dark Blue";
            String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
            if (aje.Q0(string2) == null || !aje.Q0(string2).o()) {
                string2 = "Dark Blue";
            }
            zie zieVar = aje.I;
            if (!string.equals(string2)) {
                str3 = string2;
            } else if (zieVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                str3 = string2;
                boolean equals = str2.equals(zieVar.k());
                zie Q0 = !equals ? aje.Q0(str3) : aje.Q0(str2);
                int[] iArr = {(this.a.s.getIconView().getMeasuredWidth() / 2) + r9, (this.a.s.getIconView().getMeasuredHeight() / 2) + r9};
                this.a.s.getIconView().getLocationInWindow(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                yv7.e().k(yv7.C4, Q0, Boolean.FALSE, iArr, -1, Boolean.valueOf(equals), this.a.s.getIconView());
                this.a.O0(true);
                aje.M1(this.a);
            }
            str2 = string;
            boolean equals2 = str2.equals(zieVar.k());
            if (!equals2) {
            }
            int[] iArr2 = {(this.a.s.getIconView().getMeasuredWidth() / 2) + i3, (this.a.s.getIconView().getMeasuredHeight() / 2) + i4};
            this.a.s.getIconView().getLocationInWindow(iArr2);
            int i32 = iArr2[0];
            int i42 = iArr2[1];
            yv7.e().k(yv7.C4, Q0, Boolean.FALSE, iArr2, -1, Boolean.valueOf(equals2), this.a.s.getIconView());
            this.a.O0(true);
            aje.M1(this.a);
        }
    }
}
