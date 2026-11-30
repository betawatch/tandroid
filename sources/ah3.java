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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ah3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dk3 b;

    public /* synthetic */ ah3(dk3 dk3Var, byte b) {
        this.a = b;
        this.b = dk3Var;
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
                dk3 dk3Var = this.b;
                SharedPreferences e1 = ce7.e1();
                long j = e1.getLong("cache_hint_period", 604800000L);
                if (j <= 604800000) {
                    j = 2592000000L;
                }
                e1.edit().putLong("cache_hint_showafter", System.currentTimeMillis() + j).putLong("cache_hint_period", j).apply();
                dk3Var.p5();
                break;
            case 2:
                dk3 dk3Var2 = this.b;
                UndoView v3 = dk3Var2.v3();
                if (v3 != null) {
                    v3.l(0L, 15, null, new ah3(dk3Var2, (byte) 25));
                    break;
                }
                break;
            case 3:
                this.b.t4();
                break;
            case 4:
                dk3 dk3Var3 = this.b;
                dk3Var3.getClass();
                dk3Var3.presentFragment(new UserInfoActivity());
                break;
            case 5:
                this.b.V3();
                break;
            case 6:
                dk3 dk3Var4 = this.b;
                bg0 bg0Var = new bg0();
                bg0Var.a = true;
                dk3Var4.showAsSheet(new PrivacyControlActivity(11, false), bg0Var);
                break;
            case 7:
                dk3 dk3Var5 = this.b;
                dk3Var5.T4(false, true);
                if (dk3Var5.f0 != null) {
                    int i3 = 0;
                    while (true) {
                        ck3[] ck3VarArr = dk3Var5.f0;
                        if (i3 >= ck3VarArr.length) {
                            break;
                        } else {
                            if (ck3VarArr[i3].getVisibility() == 0) {
                                ck3 ck3Var = dk3Var5.f0[i3];
                                if (!ck3Var.d.H) {
                                    ck3Var.b(false);
                                }
                            }
                            i3++;
                        }
                    }
                }
                break;
            case 8:
                dk3 dk3Var6 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", dk3Var6.a3);
                dk3Var6.presentFragment(new go2(bundle));
                break;
            case 9:
                this.b.presentFragment(new otc());
                break;
            case 10:
                this.b.presentFragment(new gea(null));
                break;
            case 11:
                dk3 dk3Var7 = this.b;
                if (!dk3Var7.b3.collapsed_in_dialogs) {
                    dk3Var7.getMessagesController().s5(dk3Var7.a3, true);
                    dk3Var7.finishFragment();
                    break;
                }
                break;
            case 12:
                dk3 dk3Var8 = this.b;
                if (dk3Var8.b3.collapsed_in_dialogs) {
                    dk3Var8.getMessagesController().s5(dk3Var8.a3, false);
                    dk3Var8.finishFragment();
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
                dk3 dk3Var9 = this.b;
                if (!dk3.E4) {
                    dk3.E4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (pqb.O0(string) == null || pqb.O0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (pqb.O0(string2) == null || !pqb.O0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    oqb oqbVar = pqb.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (oqbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean equals = str.equals(oqbVar.k());
                        oqb O0 = !equals ? pqb.O0(str2) : pqb.O0(str);
                        r7Var = dk3Var9.l0;
                        if (r7Var != null) {
                            int[] iArr = {(dk3Var9.l0.getIconView().getMeasuredWidth() / 2) + r3, (dk3Var9.l0.getIconView().getMeasuredHeight() / 2) + r3};
                            r7Var.getLocationInWindow(iArr);
                            int i4 = iArr[0];
                            int i5 = iArr[1];
                            ep7.e().k(ep7.w4, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(equals), null, null, null, Boolean.TRUE);
                        }
                        e31 b0 = e31.b0(dk3Var9);
                        lh3 lh3Var = new lh3(dk3Var9, b);
                        i = pqb.o;
                        if (i == 0) {
                            if (b0 != null) {
                                try {
                                    b0.J(R.raw.auto_night_off, i == 3 ? sc6.M0(2131753770, "AutoNightSystemModeOff") : sc6.M0(2131753775, "AutoNightModeOff"), sc6.M0(2131745215, "Settings"), 5000, false, lh3Var).j();
                                } catch (Exception e) {
                                    yc4.g(e, true);
                                }
                            }
                            pqb.o = 0;
                            pqb.u1();
                            pqb.A();
                            break;
                        }
                    }
                    str = string;
                    boolean equals2 = str.equals(oqbVar.k());
                    if (!equals2) {
                    }
                    r7Var = dk3Var9.l0;
                    if (r7Var != null) {
                    }
                    e31 b02 = e31.b0(dk3Var9);
                    lh3 lh3Var2 = new lh3(dk3Var9, b);
                    i = pqb.o;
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
                this.b.presentFragment(new pd5(new Bundle()));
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
                dk3 dk3Var10 = this.b;
                ArrayList arrayList = dk3Var10.K2;
                dk3Var10.O2 = true;
                if (dk3Var10.E2 != null && !arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    while (i2 < arrayList.size()) {
                        arrayList2.add(qg7.a(((Long) arrayList.get(i2)).longValue(), 0L));
                        i2++;
                    }
                    dk3Var10.E2.q(dk3Var10, arrayList2, dk3Var10.D1.getFieldText(), false, dk3Var10.L2, dk3Var10.M2, dk3Var10.N2, null);
                    break;
                }
                break;
            case 23:
                dk3 dk3Var11 = this.b;
                ArrayList arrayList3 = dk3Var11.K2;
                dk3Var11.L2 = false;
                dk3Var11.O2 = false;
                if (dk3Var11.E2 != null && !arrayList3.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    while (i2 < arrayList3.size()) {
                        arrayList4.add(qg7.a(((Long) arrayList3.get(i2)).longValue(), 0L));
                        i2++;
                    }
                    dk3Var11.E2.q(dk3Var11, arrayList4, dk3Var11.D1.getFieldText(), false, dk3Var11.L2, dk3Var11.M2, dk3Var11.N2, null);
                    break;
                }
                break;
            case 24:
                dk3 dk3Var12 = this.b;
                dk3Var12.Y.r.requestFocus();
                gl.F3(dk3Var12.Y.r);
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
                dk3 dk3Var13 = this.b;
                rg7 messagesStorage = dk3Var13.getMessagesStorage();
                messagesStorage.a.c(new pe7(messagesStorage, (byte) 21));
                Toast.makeText(dk3Var13.getParentActivity(), sc6.M0(2131751608, null), 0).show();
                break;
            default:
                ce7 messagesController = this.b.getMessagesController();
                messagesController.u1.b();
                messagesController.v1.b();
                break;
        }
    }
}
