// default package

import android.content.SharedPreferences;
import android.widget.TextView;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class cwb extends d6 {
    public final /* synthetic */ ThemeActivity a;

    public cwb(ThemeActivity themeActivity) {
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
            qvb i2 = svb.C0().i(false);
            TLRPC.TL_theme tL_theme = i2.r;
            ThemeActivity themeActivity = this.a;
            if (tL_theme == null) {
                themeActivity.getMessagesController().K4(i2.b, i2);
                yt7.e().k(yt7.x4, i2.b, i2);
                return;
            }
            String str = "https://" + themeActivity.getMessagesController().P2 + "/addtheme/" + i2.r.slug;
            this.a.showDialog(new qla(this.a.getParentActivity(), null, str, false, str, false, null));
            return;
        }
        if (i == 3) {
            this.a.w0();
            return;
        }
        if (i == 4) {
            if (this.a.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.a.getParentActivity());
                alertDialog$Builder.a.S = fg6.M0(2131743741, "ThemeResetToDefaultsTitle");
                alertDialog$Builder.a.U = fg6.M0(2131743742, "ThemeResetToDefaultsText");
                alertDialog$Builder.j(fg6.M0(2131745790, "Reset"), new rqa(this, (byte) 27));
                alertDialog$Builder.g(fg6.M0(2131752563, "Cancel"), null);
                wd wdVar = alertDialog$Builder.a;
                this.a.showDialog(wdVar);
                TextView textView = (TextView) wdVar.f(-1);
                if (textView != null) {
                    qwb.X(textView, svb.q7, null);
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
            if (svb.P0(string) == null || svb.P0(string).o()) {
                string = "Blue";
            }
            String str3 = "Dark Blue";
            String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
            if (svb.P0(string2) == null || !svb.P0(string2).o()) {
                string2 = "Dark Blue";
            }
            rvb rvbVar = svb.I;
            if (!string.equals(string2)) {
                str3 = string2;
            } else if (rvbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                str3 = string2;
                boolean equals = str2.equals(rvbVar.k());
                rvb P0 = !equals ? svb.P0(str3) : svb.P0(str2);
                int[] iArr = {(this.a.s.getIconView().getMeasuredWidth() / 2) + r9, (this.a.s.getIconView().getMeasuredHeight() / 2) + r9};
                this.a.s.getIconView().getLocationInWindow(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                yt7.e().k(yt7.y4, P0, Boolean.FALSE, iArr, -1, Boolean.valueOf(equals), this.a.s.getIconView());
                this.a.F0(true);
                svb.M1(this.a);
            }
            str2 = string;
            boolean equals2 = str2.equals(rvbVar.k());
            if (!equals2) {
            }
            int[] iArr2 = {(this.a.s.getIconView().getMeasuredWidth() / 2) + i3, (this.a.s.getIconView().getMeasuredHeight() / 2) + i4};
            this.a.s.getIconView().getLocationInWindow(iArr2);
            int i32 = iArr2[0];
            int i42 = iArr2[1];
            yt7.e().k(yt7.y4, P0, Boolean.FALSE, iArr2, -1, Boolean.valueOf(equals2), this.a.s.getIconView());
            this.a.F0(true);
            svb.M1(this.a);
        }
    }
}
