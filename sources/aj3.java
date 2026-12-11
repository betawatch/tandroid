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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class aj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ am3 b;

    public /* synthetic */ aj3(am3 am3Var, byte b) {
        this.a = b;
        this.b = am3Var;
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
        t7 t7Var;
        int i;
        byte b = 1;
        int i2 = 0;
        switch (this.a) {
            case 0:
                this.b.f0[0].d.f();
                break;
            case 1:
                am3 am3Var = this.b;
                SharedPreferences e1 = li7.e1();
                long j = e1.getLong("cache_hint_period", 604800000L);
                if (j <= 604800000) {
                    j = 2592000000L;
                }
                e1.edit().putLong("cache_hint_showafter", System.currentTimeMillis() + j).putLong("cache_hint_period", j).apply();
                am3Var.r5();
                break;
            case 2:
                am3 am3Var2 = this.b;
                UndoView w3 = am3Var2.w3();
                if (w3 != null) {
                    w3.l(0L, 15, null, new aj3(am3Var2, (byte) 25));
                    break;
                }
                break;
            case 3:
                this.b.v4();
                break;
            case 4:
                am3 am3Var3 = this.b;
                am3Var3.getClass();
                am3Var3.presentFragment(new UserInfoActivity());
                break;
            case 5:
                this.b.X3();
                break;
            case 6:
                am3 am3Var4 = this.b;
                kh0 kh0Var = new kh0();
                kh0Var.a = true;
                am3Var4.showAsSheet(new PrivacyControlActivity(11, false), kh0Var);
                break;
            case 7:
                am3 am3Var5 = this.b;
                am3Var5.V4(false, true);
                if (am3Var5.f0 != null) {
                    int i3 = 0;
                    while (true) {
                        zl3[] zl3VarArr = am3Var5.f0;
                        if (i3 >= zl3VarArr.length) {
                            break;
                        } else {
                            if (zl3VarArr[i3].getVisibility() == 0) {
                                zl3 zl3Var = am3Var5.f0[i3];
                                if (!zl3Var.d.H) {
                                    zl3Var.b(false);
                                }
                            }
                            i3++;
                        }
                    }
                }
                break;
            case 8:
                am3 am3Var6 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", am3Var6.a3);
                am3Var6.presentFragment(new wp2(bundle));
                break;
            case 9:
                this.b.presentFragment(new hzc());
                break;
            case 10:
                this.b.presentFragment(new mja(null));
                break;
            case 11:
                am3 am3Var7 = this.b;
                if (!am3Var7.b3.collapsed_in_dialogs) {
                    am3Var7.getMessagesController().t5(am3Var7.a3, true);
                    am3Var7.finishFragment();
                    break;
                }
                break;
            case 12:
                am3 am3Var8 = this.b;
                if (am3Var8.b3.collapsed_in_dialogs) {
                    am3Var8.getMessagesController().t5(am3Var8.a3, false);
                    am3Var8.finishFragment();
                    break;
                }
                break;
            case 13:
                this.b.presentFragment(new at());
                break;
            case 14:
                this.b.c5();
                break;
            case 15:
                am3 am3Var9 = this.b;
                if (!am3.F4) {
                    am3.F4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (jwb.P0(string) == null || jwb.P0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (jwb.P0(string2) == null || !jwb.P0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    iwb iwbVar = jwb.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (iwbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean equals = str.equals(iwbVar.k());
                        iwb P0 = !equals ? jwb.P0(str2) : jwb.P0(str);
                        t7Var = am3Var9.l0;
                        if (t7Var != null) {
                            int[] iArr = {(am3Var9.l0.getIconView().getMeasuredWidth() / 2) + r3, (am3Var9.l0.getIconView().getMeasuredHeight() / 2) + r3};
                            t7Var.getLocationInWindow(iArr);
                            int i4 = iArr[0];
                            int i5 = iArr[1];
                            ru7.e().k(ru7.y4, P0, Boolean.FALSE, iArr, -1, Boolean.valueOf(equals), null, null, null, Boolean.TRUE);
                        }
                        m41 b0 = m41.b0(am3Var9);
                        kj3 kj3Var = new kj3(am3Var9, b);
                        i = jwb.o;
                        if (i == 0) {
                            if (b0 != null) {
                                try {
                                    b0.J(R.raw.auto_night_off, i == 3 ? jh6.M0(2131753771, "AutoNightSystemModeOff") : jh6.M0(2131753776, "AutoNightModeOff"), jh6.M0(2131745145, "Settings"), 5000, false, kj3Var).j();
                                } catch (Exception e) {
                                    lf4.g(e, true);
                                }
                            }
                            jwb.o = 0;
                            jwb.w1();
                            jwb.A();
                            break;
                        }
                    }
                    str = string;
                    boolean equals2 = str.equals(iwbVar.k());
                    if (!equals2) {
                    }
                    t7Var = am3Var9.l0;
                    if (t7Var != null) {
                    }
                    m41 b02 = m41.b0(am3Var9);
                    kj3 kj3Var2 = new kj3(am3Var9, b);
                    i = jwb.o;
                    if (i == 0) {
                    }
                }
                break;
            case 16:
                this.b.presentFragment(new ContactsActivity(null));
                break;
            case 17:
                this.b.presentFragment(new ta1(null));
                break;
            case 18:
                this.b.presentFragment(new ei5(new Bundle()));
                break;
            case 19:
                this.b.b4();
                break;
            case 20:
                this.b.u4();
                break;
            case 21:
                this.b.r5();
                break;
            case 22:
                am3 am3Var10 = this.b;
                ArrayList arrayList = am3Var10.K2;
                am3Var10.O2 = true;
                if (am3Var10.E2 != null && !arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    while (i2 < arrayList.size()) {
                        arrayList2.add(yk7.a(((Long) arrayList.get(i2)).longValue(), 0L));
                        i2++;
                    }
                    am3Var10.E2.t(am3Var10, arrayList2, am3Var10.D1.getFieldText(), false, am3Var10.L2, am3Var10.M2, am3Var10.N2, null);
                    break;
                }
                break;
            case 23:
                am3 am3Var11 = this.b;
                ArrayList arrayList3 = am3Var11.K2;
                am3Var11.L2 = false;
                am3Var11.O2 = false;
                if (am3Var11.E2 != null && !arrayList3.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    while (i2 < arrayList3.size()) {
                        arrayList4.add(yk7.a(((Long) arrayList3.get(i2)).longValue(), 0L));
                        i2++;
                    }
                    am3Var11.E2.t(am3Var11, arrayList4, am3Var11.D1.getFieldText(), false, am3Var11.L2, am3Var11.M2, am3Var11.N2, null);
                    break;
                }
                break;
            case 24:
                am3 am3Var12 = this.b;
                am3Var12.Y.r.requestFocus();
                am.H3(am3Var12.Y.r);
                break;
            case 25:
                this.b.presentFragment(new FiltersSetupActivity());
                break;
            case 26:
                this.b.V4(false, true);
                break;
            case 27:
                this.b.presentFragment(new at());
                break;
            case 28:
                am3 am3Var13 = this.b;
                zk7 messagesStorage = am3Var13.getMessagesStorage();
                messagesStorage.a.b(new xi7(messagesStorage, (byte) 22));
                Toast.makeText(am3Var13.getParentActivity(), jh6.M0(2131751610, null), 0).show();
                break;
            default:
                li7 messagesController = this.b.getMessagesController();
                messagesController.w1.b();
                messagesController.x1.b();
                break;
        }
    }
}
