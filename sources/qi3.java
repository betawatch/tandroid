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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qi3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sl3 b;

    public /* synthetic */ qi3(sl3 sl3Var, byte b) {
        this.a = b;
        this.b = sl3Var;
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
                sl3 sl3Var = this.b;
                SharedPreferences e1 = ah7.e1();
                long j = e1.getLong("cache_hint_period", 604800000L);
                if (j <= 604800000) {
                    j = 2592000000L;
                }
                e1.edit().putLong("cache_hint_showafter", System.currentTimeMillis() + j).putLong("cache_hint_period", j).apply();
                sl3Var.q5();
                break;
            case 2:
                sl3 sl3Var2 = this.b;
                UndoView w3 = sl3Var2.w3();
                if (w3 != null) {
                    w3.l(0L, 15, null, new qi3(sl3Var2, (byte) 25));
                    break;
                }
                break;
            case 3:
                this.b.u4();
                break;
            case 4:
                sl3 sl3Var3 = this.b;
                sl3Var3.getClass();
                sl3Var3.presentFragment(new UserInfoActivity());
                break;
            case 5:
                this.b.W3();
                break;
            case 6:
                sl3 sl3Var4 = this.b;
                zg0 zg0Var = new zg0();
                zg0Var.a = true;
                sl3Var4.showAsSheet(new PrivacyControlActivity(11, false), zg0Var);
                break;
            case 7:
                sl3 sl3Var5 = this.b;
                sl3Var5.U4(false, true);
                if (sl3Var5.f0 != null) {
                    int i3 = 0;
                    while (true) {
                        rl3[] rl3VarArr = sl3Var5.f0;
                        if (i3 >= rl3VarArr.length) {
                            break;
                        } else {
                            if (rl3VarArr[i3].getVisibility() == 0) {
                                rl3 rl3Var = sl3Var5.f0[i3];
                                if (!rl3Var.d.H) {
                                    rl3Var.b(false);
                                }
                            }
                            i3++;
                        }
                    }
                }
                break;
            case 8:
                sl3 sl3Var6 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", sl3Var6.a3);
                sl3Var6.presentFragment(new op2(bundle));
                break;
            case 9:
                this.b.presentFragment(new ywc());
                break;
            case 10:
                this.b.presentFragment(new gha(null));
                break;
            case 11:
                sl3 sl3Var7 = this.b;
                if (!sl3Var7.b3.collapsed_in_dialogs) {
                    sl3Var7.getMessagesController().t5(sl3Var7.a3, true);
                    sl3Var7.finishFragment();
                    break;
                }
                break;
            case 12:
                sl3 sl3Var8 = this.b;
                if (sl3Var8.b3.collapsed_in_dialogs) {
                    sl3Var8.getMessagesController().t5(sl3Var8.a3, false);
                    sl3Var8.finishFragment();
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
                sl3 sl3Var9 = this.b;
                if (!sl3.E4) {
                    sl3.E4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (wtb.O0(string) == null || wtb.O0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (wtb.O0(string2) == null || !wtb.O0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    vtb vtbVar = wtb.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (vtbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean equals = str.equals(vtbVar.k());
                        vtb O0 = !equals ? wtb.O0(str2) : wtb.O0(str);
                        r7Var = sl3Var9.l0;
                        if (r7Var != null) {
                            int[] iArr = {(sl3Var9.l0.getIconView().getMeasuredWidth() / 2) + r3, (sl3Var9.l0.getIconView().getMeasuredHeight() / 2) + r3};
                            r7Var.getLocationInWindow(iArr);
                            int i4 = iArr[0];
                            int i5 = iArr[1];
                            es7.e().k(es7.w4, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(equals), null, null, null, Boolean.TRUE);
                        }
                        c41 b0 = c41.b0(sl3Var9);
                        bj3 bj3Var = new bj3(sl3Var9, b);
                        i = wtb.o;
                        if (i == 0) {
                            if (b0 != null) {
                                try {
                                    b0.J(R.raw.auto_night_off, i == 3 ? qf6.M0(2131753770, "AutoNightSystemModeOff") : qf6.M0(2131753775, "AutoNightModeOff"), qf6.M0(2131745208, "Settings"), 5000, false, bj3Var).j();
                                } catch (Exception e) {
                                    ve4.g(e, true);
                                }
                            }
                            wtb.o = 0;
                            wtb.u1();
                            wtb.A();
                            break;
                        }
                    }
                    str = string;
                    boolean equals2 = str.equals(vtbVar.k());
                    if (!equals2) {
                    }
                    r7Var = sl3Var9.l0;
                    if (r7Var != null) {
                    }
                    c41 b02 = c41.b0(sl3Var9);
                    bj3 bj3Var2 = new bj3(sl3Var9, b);
                    i = wtb.o;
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
                this.b.presentFragment(new ng5(new Bundle()));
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
                sl3 sl3Var10 = this.b;
                ArrayList arrayList = sl3Var10.K2;
                sl3Var10.O2 = true;
                if (sl3Var10.E2 != null && !arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    while (i2 < arrayList.size()) {
                        arrayList2.add(oj7.a(((Long) arrayList.get(i2)).longValue(), 0L));
                        i2++;
                    }
                    sl3Var10.E2.r(sl3Var10, arrayList2, sl3Var10.D1.getFieldText(), false, sl3Var10.L2, sl3Var10.M2, sl3Var10.N2, null);
                    break;
                }
                break;
            case 23:
                sl3 sl3Var11 = this.b;
                ArrayList arrayList3 = sl3Var11.K2;
                sl3Var11.L2 = false;
                sl3Var11.O2 = false;
                if (sl3Var11.E2 != null && !arrayList3.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    while (i2 < arrayList3.size()) {
                        arrayList4.add(oj7.a(((Long) arrayList3.get(i2)).longValue(), 0L));
                        i2++;
                    }
                    sl3Var11.E2.r(sl3Var11, arrayList4, sl3Var11.D1.getFieldText(), false, sl3Var11.L2, sl3Var11.M2, sl3Var11.N2, null);
                    break;
                }
                break;
            case 24:
                sl3 sl3Var12 = this.b;
                sl3Var12.Y.r.requestFocus();
                pl.G3(sl3Var12.Y.r);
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
                sl3 sl3Var13 = this.b;
                pj7 messagesStorage = sl3Var13.getMessagesStorage();
                messagesStorage.a.b(new mh7(messagesStorage, (byte) 22));
                Toast.makeText(sl3Var13.getParentActivity(), qf6.M0(2131751608, null), 0).show();
                break;
            default:
                ah7 messagesController = this.b.getMessagesController();
                messagesController.w1.b();
                messagesController.x1.b();
                break;
        }
    }
}
