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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ai3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bl3 b;

    public /* synthetic */ ai3(bl3 bl3Var, byte b) {
        this.a = b;
        this.b = bl3Var;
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
                bl3 bl3Var = this.b;
                SharedPreferences f1 = ye7.f1();
                long j = f1.getLong("cache_hint_period", 604800000L);
                if (j <= 604800000) {
                    j = 2592000000L;
                }
                f1.edit().putLong("cache_hint_showafter", System.currentTimeMillis() + j).putLong("cache_hint_period", j).apply();
                bl3Var.q5();
                break;
            case 2:
                bl3 bl3Var2 = this.b;
                UndoView w3 = bl3Var2.w3();
                if (w3 != null) {
                    w3.l(0L, 15, null, new ai3(bl3Var2, (byte) 25));
                    break;
                }
                break;
            case 3:
                this.b.u4();
                break;
            case 4:
                bl3 bl3Var3 = this.b;
                bl3Var3.getClass();
                bl3Var3.presentFragment(new UserInfoActivity());
                break;
            case 5:
                this.b.W3();
                break;
            case 6:
                bl3 bl3Var4 = this.b;
                ch0 ch0Var = new ch0();
                ch0Var.a = true;
                bl3Var4.showAsSheet(new PrivacyControlActivity(11, false), ch0Var);
                break;
            case 7:
                bl3 bl3Var5 = this.b;
                bl3Var5.U4(false, true);
                if (bl3Var5.f0 != null) {
                    int i3 = 0;
                    while (true) {
                        al3[] al3VarArr = bl3Var5.f0;
                        if (i3 >= al3VarArr.length) {
                            break;
                        } else {
                            if (al3VarArr[i3].getVisibility() == 0) {
                                al3 al3Var = bl3Var5.f0[i3];
                                if (!al3Var.d.H) {
                                    al3Var.b(false);
                                }
                            }
                            i3++;
                        }
                    }
                }
                break;
            case 8:
                bl3 bl3Var6 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", bl3Var6.a3);
                bl3Var6.presentFragment(new dp2(bundle));
                break;
            case 9:
                this.b.presentFragment(new ytc());
                break;
            case 10:
                this.b.presentFragment(new mea(null));
                break;
            case 11:
                bl3 bl3Var7 = this.b;
                if (!bl3Var7.b3.collapsed_in_dialogs) {
                    bl3Var7.getMessagesController().t5(bl3Var7.a3, true);
                    bl3Var7.finishFragment();
                    break;
                }
                break;
            case 12:
                bl3 bl3Var8 = this.b;
                if (bl3Var8.b3.collapsed_in_dialogs) {
                    bl3Var8.getMessagesController().t5(bl3Var8.a3, false);
                    bl3Var8.finishFragment();
                    break;
                }
                break;
            case 13:
                this.b.presentFragment(new ct());
                break;
            case 14:
                this.b.b5();
                break;
            case 15:
                bl3 bl3Var9 = this.b;
                if (!bl3.E4) {
                    bl3.E4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (brb.O0(string) == null || brb.O0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (brb.O0(string2) == null || !brb.O0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    arb arbVar = brb.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (arbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean equals = str.equals(arbVar.k());
                        arb O0 = !equals ? brb.O0(str2) : brb.O0(str);
                        r7Var = bl3Var9.l0;
                        if (r7Var != null) {
                            int[] iArr = {(bl3Var9.l0.getIconView().getMeasuredWidth() / 2) + r3, (bl3Var9.l0.getIconView().getMeasuredHeight() / 2) + r3};
                            r7Var.getLocationInWindow(iArr);
                            int i4 = iArr[0];
                            int i5 = iArr[1];
                            op7.e().k(op7.w4, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(equals), null, null, null, Boolean.TRUE);
                        }
                        d41 b0 = d41.b0(bl3Var9);
                        ki3 ki3Var = new ki3(bl3Var9, b);
                        i = brb.o;
                        if (i == 0) {
                            if (b0 != null) {
                                try {
                                    b0.J(R.raw.auto_night_off, i == 3 ? nd6.M0(2131753746, "AutoNightSystemModeOff") : nd6.M0(2131753751, "AutoNightModeOff"), nd6.M0(2131745191, "Settings"), 5000, false, ki3Var).j();
                                } catch (Exception e) {
                                    fd4.g(e, true);
                                }
                            }
                            brb.o = 0;
                            brb.u1();
                            brb.A();
                            break;
                        }
                    }
                    str = string;
                    boolean equals2 = str.equals(arbVar.k());
                    if (!equals2) {
                    }
                    r7Var = bl3Var9.l0;
                    if (r7Var != null) {
                    }
                    d41 b02 = d41.b0(bl3Var9);
                    ki3 ki3Var2 = new ki3(bl3Var9, b);
                    i = brb.o;
                    if (i == 0) {
                    }
                }
                break;
            case 16:
                this.b.presentFragment(new ContactsActivity(null));
                break;
            case 17:
                this.b.presentFragment(new ka1(null));
                break;
            case 18:
                this.b.presentFragment(new le5(new Bundle()));
                break;
            case 19:
                this.b.a4();
                break;
            case 20:
                this.b.t4();
                break;
            case 21:
                this.b.q5();
                break;
            case 22:
                bl3 bl3Var10 = this.b;
                ArrayList arrayList = bl3Var10.K2;
                bl3Var10.O2 = true;
                if (bl3Var10.E2 != null && !arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    while (i2 < arrayList.size()) {
                        arrayList2.add(mh7.a(((Long) arrayList.get(i2)).longValue(), 0L));
                        i2++;
                    }
                    bl3Var10.E2.q(bl3Var10, arrayList2, bl3Var10.D1.getFieldText(), false, bl3Var10.L2, bl3Var10.M2, bl3Var10.N2, null);
                    break;
                }
                break;
            case 23:
                bl3 bl3Var11 = this.b;
                ArrayList arrayList3 = bl3Var11.K2;
                bl3Var11.L2 = false;
                bl3Var11.O2 = false;
                if (bl3Var11.E2 != null && !arrayList3.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    while (i2 < arrayList3.size()) {
                        arrayList4.add(mh7.a(((Long) arrayList3.get(i2)).longValue(), 0L));
                        i2++;
                    }
                    bl3Var11.E2.q(bl3Var11, arrayList4, bl3Var11.D1.getFieldText(), false, bl3Var11.L2, bl3Var11.M2, bl3Var11.N2, null);
                    break;
                }
                break;
            case 24:
                bl3 bl3Var12 = this.b;
                bl3Var12.Y.r.requestFocus();
                hm.E3(bl3Var12.Y.r);
                break;
            case 25:
                this.b.presentFragment(new FiltersSetupActivity());
                break;
            case 26:
                this.b.U4(false, true);
                break;
            case 27:
                this.b.presentFragment(new ct());
                break;
            case 28:
                bl3 bl3Var13 = this.b;
                nh7 messagesStorage = bl3Var13.getMessagesStorage();
                messagesStorage.a.c(new lf7(messagesStorage, (byte) 21));
                Toast.makeText(bl3Var13.getParentActivity(), nd6.M0(2131751584, null), 0).show();
                break;
            default:
                ye7 messagesController = this.b.getMessagesController();
                messagesController.u1.b();
                messagesController.v1.b();
                break;
        }
    }
}
