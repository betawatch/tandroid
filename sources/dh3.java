// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Toast;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dh3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk3 b;

    public /* synthetic */ dh3(gk3 gk3Var, byte b) {
        this.a = b;
        this.b = gk3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01aa  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        r7 r7Var;
        int i;
        byte b = 1;
        int i2 = 0;
        switch (this.a) {
            case 0:
                this.b.f0[0].d.f();
                break;
            case 1:
                gk3 gk3Var = this.b;
                SharedPreferences e1 = ef7.e1();
                long j = e1.getLong("cache_hint_period", 604800000L);
                if (j <= 604800000) {
                    j = 2592000000L;
                }
                e1.edit().putLong("cache_hint_showafter", System.currentTimeMillis() + j).putLong("cache_hint_period", j).apply();
                gk3Var.p5();
                break;
            case 2:
                gk3 gk3Var2 = this.b;
                UndoView v3 = gk3Var2.v3();
                if (v3 != null) {
                    v3.l(0L, 15, null, new dh3(gk3Var2, (byte) 25));
                    break;
                }
                break;
            case 3:
                this.b.t4();
                break;
            case 4:
                gk3 gk3Var3 = this.b;
                gk3Var3.getClass();
                gk3Var3.presentFragment(new UserInfoActivity());
                break;
            case 5:
                this.b.V3();
                break;
            case 6:
                gk3 gk3Var4 = this.b;
                bg0 bg0Var = new bg0();
                bg0Var.a = true;
                gk3Var4.showAsSheet(new PrivacyControlActivity(11, false), bg0Var);
                break;
            case 7:
                gk3 gk3Var5 = this.b;
                gk3Var5.T4(false, true);
                if (gk3Var5.f0 != null) {
                    int i3 = 0;
                    while (true) {
                        fk3[] fk3VarArr = gk3Var5.f0;
                        if (i3 >= fk3VarArr.length) {
                            break;
                        } else {
                            if (fk3VarArr[i3].getVisibility() == 0) {
                                fk3 fk3Var = gk3Var5.f0[i3];
                                if (!fk3Var.d.H) {
                                    fk3Var.b(false);
                                }
                            }
                            i3++;
                        }
                    }
                }
                break;
            case 8:
                gk3 gk3Var6 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", gk3Var6.a3);
                gk3Var6.presentFragment(new ho2(bundle));
                break;
            case 9:
                this.b.presentFragment(new zuc());
                break;
            case 10:
                this.b.presentFragment(new mfa(null));
                break;
            case 11:
                gk3 gk3Var7 = this.b;
                if (!gk3Var7.b3.collapsed_in_dialogs) {
                    gk3Var7.getMessagesController().s5(gk3Var7.a3, true);
                    gk3Var7.finishFragment();
                    break;
                }
                break;
            case 12:
                gk3 gk3Var8 = this.b;
                if (gk3Var8.b3.collapsed_in_dialogs) {
                    gk3Var8.getMessagesController().s5(gk3Var8.a3, false);
                    gk3Var8.finishFragment();
                    break;
                }
                break;
            case 13:
                this.b.presentFragment(new cs());
                break;
            case 14:
                this.b.a5();
                break;
            case 15:
                gk3 gk3Var9 = this.b;
                if (!gk3.E4) {
                    gk3.E4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (xrb.O0(string) == null || xrb.O0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (xrb.O0(string2) == null || !xrb.O0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    wrb wrbVar = xrb.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (wrbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean equals = str.equals(wrbVar.k());
                        wrb O0 = !equals ? xrb.O0(str2) : xrb.O0(str);
                        r7Var = gk3Var9.l0;
                        if (r7Var != null) {
                            int[] iArr = {(gk3Var9.l0.getIconView().getMeasuredWidth() / 2) + r3, (gk3Var9.l0.getIconView().getMeasuredHeight() / 2) + r3};
                            r7Var.getLocationInWindow(iArr);
                            int i4 = iArr[0];
                            int i5 = iArr[1];
                            lq7.e().k(lq7.w4, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(equals), null, null, null, Boolean.TRUE);
                        }
                        e31 b0 = e31.b0(gk3Var9);
                        oh3 oh3Var = new oh3(gk3Var9, b);
                        i = xrb.o;
                        if (i == 0) {
                            if (b0 != null) {
                                try {
                                    b0.J(R.raw.auto_night_off, i == 3 ? xd6.M0(2131753770, "AutoNightSystemModeOff") : xd6.M0(2131753775, "AutoNightModeOff"), xd6.M0(2131745215, "Settings"), 5000, false, oh3Var).j();
                                } catch (Exception e) {
                                    ed4.g(e, true);
                                }
                            }
                            xrb.o = 0;
                            xrb.u1();
                            xrb.A();
                            break;
                        }
                    }
                    str = string;
                    boolean equals2 = str.equals(wrbVar.k());
                    if (!equals2) {
                    }
                    r7Var = gk3Var9.l0;
                    if (r7Var != null) {
                    }
                    e31 b02 = e31.b0(gk3Var9);
                    oh3 oh3Var2 = new oh3(gk3Var9, b);
                    i = xrb.o;
                    if (i == 0) {
                    }
                }
                break;
            case 16:
                this.b.presentFragment(new ContactsActivity(null));
                break;
            case 17:
                this.b.presentFragment(new k91(null));
                break;
            case 18:
                this.b.presentFragment(new te5(new Bundle()));
                break;
            case 19:
                this.b.Z3();
                break;
            case 20:
                this.b.s4();
                break;
            case 21:
                this.b.p5();
                break;
            case 22:
                gk3 gk3Var10 = this.b;
                ArrayList arrayList = gk3Var10.K2;
                gk3Var10.O2 = true;
                if (gk3Var10.E2 != null && !arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    while (i2 < arrayList.size()) {
                        arrayList2.add(th7.a(((Long) arrayList.get(i2)).longValue(), 0L));
                        i2++;
                    }
                    gk3Var10.E2.q(gk3Var10, arrayList2, gk3Var10.D1.getFieldText(), false, gk3Var10.L2, gk3Var10.M2, gk3Var10.N2, null);
                    break;
                }
                break;
            case 23:
                gk3 gk3Var11 = this.b;
                ArrayList arrayList3 = gk3Var11.K2;
                gk3Var11.L2 = false;
                gk3Var11.O2 = false;
                if (gk3Var11.E2 != null && !arrayList3.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    while (i2 < arrayList3.size()) {
                        arrayList4.add(th7.a(((Long) arrayList3.get(i2)).longValue(), 0L));
                        i2++;
                    }
                    gk3Var11.E2.q(gk3Var11, arrayList4, gk3Var11.D1.getFieldText(), false, gk3Var11.L2, gk3Var11.M2, gk3Var11.N2, null);
                    break;
                }
                break;
            case 24:
                gk3 gk3Var12 = this.b;
                gk3Var12.Y.r.requestFocus();
                hl.F3(gk3Var12.Y.r);
                break;
            case 25:
                this.b.presentFragment(new FiltersSetupActivity());
                break;
            case 26:
                this.b.T4(false, true);
                break;
            case 27:
                this.b.presentFragment(new cs());
                break;
            case 28:
                gk3 gk3Var13 = this.b;
                uh7 messagesStorage = gk3Var13.getMessagesStorage();
                messagesStorage.a.c(new rf7(messagesStorage, (byte) 21));
                Toast.makeText(gk3Var13.getParentActivity(), xd6.M0(2131751608, null), 0).show();
                break;
            default:
                ef7 messagesController = this.b.getMessagesController();
                messagesController.u1.b();
                messagesController.v1.b();
                break;
        }
    }
}
