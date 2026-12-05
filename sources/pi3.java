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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pi3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rl3 b;

    public /* synthetic */ pi3(rl3 rl3Var, byte b) {
        this.a = b;
        this.b = rl3Var;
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
        s7 s7Var;
        int i;
        byte b = 1;
        int i2 = 0;
        switch (this.a) {
            case 0:
                this.b.f0[0].d.f();
                break;
            case 1:
                rl3 rl3Var = this.b;
                SharedPreferences e1 = kh7.e1();
                long j = e1.getLong("cache_hint_period", 604800000L);
                if (j <= 604800000) {
                    j = 2592000000L;
                }
                e1.edit().putLong("cache_hint_showafter", System.currentTimeMillis() + j).putLong("cache_hint_period", j).apply();
                rl3Var.q5();
                break;
            case 2:
                rl3 rl3Var2 = this.b;
                UndoView w3 = rl3Var2.w3();
                if (w3 != null) {
                    w3.l(0L, 15, null, new pi3(rl3Var2, (byte) 25));
                    break;
                }
                break;
            case 3:
                this.b.u4();
                break;
            case 4:
                rl3 rl3Var3 = this.b;
                rl3Var3.getClass();
                rl3Var3.presentFragment(new UserInfoActivity());
                break;
            case 5:
                this.b.W3();
                break;
            case 6:
                rl3 rl3Var4 = this.b;
                zg0 zg0Var = new zg0();
                zg0Var.a = true;
                rl3Var4.showAsSheet(new PrivacyControlActivity(11, false), zg0Var);
                break;
            case 7:
                rl3 rl3Var5 = this.b;
                rl3Var5.U4(false, true);
                if (rl3Var5.f0 != null) {
                    int i3 = 0;
                    while (true) {
                        ql3[] ql3VarArr = rl3Var5.f0;
                        if (i3 >= ql3VarArr.length) {
                            break;
                        } else {
                            if (ql3VarArr[i3].getVisibility() == 0) {
                                ql3 ql3Var = rl3Var5.f0[i3];
                                if (!ql3Var.d.H) {
                                    ql3Var.b(false);
                                }
                            }
                            i3++;
                        }
                    }
                }
                break;
            case 8:
                rl3 rl3Var6 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", rl3Var6.a3);
                rl3Var6.presentFragment(new op2(bundle));
                break;
            case 9:
                this.b.presentFragment(new pyc());
                break;
            case 10:
                this.b.presentFragment(new nia(null));
                break;
            case 11:
                rl3 rl3Var7 = this.b;
                if (!rl3Var7.b3.collapsed_in_dialogs) {
                    rl3Var7.getMessagesController().t5(rl3Var7.a3, true);
                    rl3Var7.finishFragment();
                    break;
                }
                break;
            case 12:
                rl3 rl3Var8 = this.b;
                if (rl3Var8.b3.collapsed_in_dialogs) {
                    rl3Var8.getMessagesController().t5(rl3Var8.a3, false);
                    rl3Var8.finishFragment();
                    break;
                }
                break;
            case 13:
                this.b.presentFragment(new ps());
                break;
            case 14:
                this.b.b5();
                break;
            case 15:
                rl3 rl3Var9 = this.b;
                if (!rl3.F4) {
                    rl3.F4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (lvb.O0(string) == null || lvb.O0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (lvb.O0(string2) == null || !lvb.O0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    kvb kvbVar = lvb.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (kvbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean equals = str.equals(kvbVar.k());
                        kvb O0 = !equals ? lvb.O0(str2) : lvb.O0(str);
                        s7Var = rl3Var9.l0;
                        if (s7Var != null) {
                            int[] iArr = {(rl3Var9.l0.getIconView().getMeasuredWidth() / 2) + r3, (rl3Var9.l0.getIconView().getMeasuredHeight() / 2) + r3};
                            s7Var.getLocationInWindow(iArr);
                            int i4 = iArr[0];
                            int i5 = iArr[1];
                            rt7.e().k(rt7.y4, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(equals), null, null, null, Boolean.TRUE);
                        }
                        c41 b0 = c41.b0(rl3Var9);
                        aj3 aj3Var = new aj3(rl3Var9, b);
                        i = lvb.o;
                        if (i == 0) {
                            if (b0 != null) {
                                try {
                                    b0.J(R.raw.auto_night_off, i == 3 ? ag6.M0(2131753770, "AutoNightSystemModeOff") : ag6.M0(2131753775, "AutoNightModeOff"), ag6.M0(2131745167, "Settings"), 5000, false, aj3Var).j();
                                } catch (Exception e) {
                                    ef4.g(e, true);
                                }
                            }
                            lvb.o = 0;
                            lvb.u1();
                            lvb.A();
                            break;
                        }
                    }
                    str = string;
                    boolean equals2 = str.equals(kvbVar.k());
                    if (!equals2) {
                    }
                    s7Var = rl3Var9.l0;
                    if (s7Var != null) {
                    }
                    c41 b02 = c41.b0(rl3Var9);
                    aj3 aj3Var2 = new aj3(rl3Var9, b);
                    i = lvb.o;
                    if (i == 0) {
                    }
                }
                break;
            case 16:
                this.b.presentFragment(new ContactsActivity(null));
                break;
            case 17:
                this.b.presentFragment(new ja1(null));
                break;
            case 18:
                this.b.presentFragment(new ug5(new Bundle()));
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
                rl3 rl3Var10 = this.b;
                ArrayList arrayList = rl3Var10.K2;
                rl3Var10.O2 = true;
                if (rl3Var10.E2 != null && !arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    while (i2 < arrayList.size()) {
                        arrayList2.add(zj7.a(((Long) arrayList.get(i2)).longValue(), 0L));
                        i2++;
                    }
                    rl3Var10.E2.r(rl3Var10, arrayList2, rl3Var10.D1.getFieldText(), false, rl3Var10.L2, rl3Var10.M2, rl3Var10.N2, null);
                    break;
                }
                break;
            case 23:
                rl3 rl3Var11 = this.b;
                ArrayList arrayList3 = rl3Var11.K2;
                rl3Var11.L2 = false;
                rl3Var11.O2 = false;
                if (rl3Var11.E2 != null && !arrayList3.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    while (i2 < arrayList3.size()) {
                        arrayList4.add(zj7.a(((Long) arrayList3.get(i2)).longValue(), 0L));
                        i2++;
                    }
                    rl3Var11.E2.r(rl3Var11, arrayList4, rl3Var11.D1.getFieldText(), false, rl3Var11.L2, rl3Var11.M2, rl3Var11.N2, null);
                    break;
                }
                break;
            case 24:
                rl3 rl3Var12 = this.b;
                rl3Var12.Y.r.requestFocus();
                pl.G3(rl3Var12.Y.r);
                break;
            case 25:
                this.b.presentFragment(new FiltersSetupActivity());
                break;
            case 26:
                this.b.U4(false, true);
                break;
            case 27:
                this.b.presentFragment(new ps());
                break;
            case 28:
                rl3 rl3Var13 = this.b;
                ak7 messagesStorage = rl3Var13.getMessagesStorage();
                messagesStorage.a.b(new xh7(messagesStorage, (byte) 22));
                Toast.makeText(rl3Var13.getParentActivity(), ag6.M0(2131751608, null), 0).show();
                break;
            default:
                kh7 messagesController = this.b.getMessagesController();
                messagesController.w1.b();
                messagesController.x1.b();
                break;
        }
    }
}
