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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class en3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eq3 b;

    public /* synthetic */ en3(eq3 eq3Var, byte b) {
        this.a = b;
        this.b = eq3Var;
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
                this.b.i0[0].d.f();
                break;
            case 1:
                eq3 eq3Var = this.b;
                SharedPreferences g1 = cq7.g1();
                long j = g1.getLong("cache_hint_period", 604800000L);
                if (j <= 604800000) {
                    j = 2592000000L;
                }
                g1.edit().putLong("cache_hint_showafter", System.currentTimeMillis() + j).putLong("cache_hint_period", j).apply();
                eq3Var.y5();
                break;
            case 2:
                eq3 eq3Var2 = this.b;
                UndoView D3 = eq3Var2.D3();
                if (D3 != null) {
                    D3.l(0L, 15, null, new en3(eq3Var2, (byte) 25));
                    break;
                }
                break;
            case 3:
                this.b.C4();
                break;
            case 4:
                eq3 eq3Var3 = this.b;
                eq3Var3.getClass();
                eq3Var3.presentFragment(new UserInfoActivity());
                break;
            case 5:
                this.b.e4();
                break;
            case 6:
                eq3 eq3Var4 = this.b;
                wi0 wi0Var = new wi0();
                wi0Var.a = true;
                eq3Var4.showAsSheet(new PrivacyControlActivity(11, false), wi0Var);
                break;
            case 7:
                eq3 eq3Var5 = this.b;
                eq3Var5.c5(false, true);
                if (eq3Var5.i0 != null) {
                    int i3 = 0;
                    while (true) {
                        dq3[] dq3VarArr = eq3Var5.i0;
                        if (i3 >= dq3VarArr.length) {
                            break;
                        } else {
                            if (dq3VarArr[i3].getVisibility() == 0) {
                                dq3 dq3Var = eq3Var5.i0[i3];
                                if (!dq3Var.d.K) {
                                    dq3Var.b(false);
                                }
                            }
                            i3++;
                        }
                    }
                }
                break;
            case 8:
                eq3 eq3Var6 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", eq3Var6.d3);
                eq3Var6.presentFragment(new os2(bundle));
                break;
            case 9:
                this.b.presentFragment(new ycd());
                break;
            case 10:
                this.b.presentFragment(new rta(null));
                break;
            case 11:
                eq3 eq3Var7 = this.b;
                if (!eq3Var7.e3.collapsed_in_dialogs) {
                    eq3Var7.getMessagesController().y5(eq3Var7.d3, true);
                    eq3Var7.finishFragment();
                    break;
                }
                break;
            case 12:
                eq3 eq3Var8 = this.b;
                if (eq3Var8.e3.collapsed_in_dialogs) {
                    eq3Var8.getMessagesController().y5(eq3Var8.d3, false);
                    eq3Var8.finishFragment();
                    break;
                }
                break;
            case 13:
                this.b.presentFragment(new du());
                break;
            case 14:
                this.b.j5();
                break;
            case 15:
                eq3 eq3Var9 = this.b;
                if (!eq3.I4) {
                    eq3.I4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (d7c.Q0(string) == null || d7c.Q0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (d7c.Q0(string2) == null || !d7c.Q0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    c7c c7cVar = d7c.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (c7cVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean equals = str.equals(c7cVar.k());
                        c7c Q0 = !equals ? d7c.Q0(str2) : d7c.Q0(str);
                        t7Var = eq3Var9.o0;
                        if (t7Var != null) {
                            int[] iArr = {(eq3Var9.o0.getIconView().getMeasuredWidth() / 2) + r3, (eq3Var9.o0.getIconView().getMeasuredHeight() / 2) + r3};
                            t7Var.getLocationInWindow(iArr);
                            int i4 = iArr[0];
                            int i5 = iArr[1];
                            v28.e().k(v28.C4, Q0, Boolean.FALSE, iArr, -1, Boolean.valueOf(equals), null, null, null, Boolean.TRUE);
                        }
                        b61 b0 = b61.b0(eq3Var9);
                        pn3 pn3Var = new pn3(eq3Var9, b);
                        i = d7c.o;
                        if (i == 0) {
                            if (b0 != null) {
                                try {
                                    b0.J(R.raw.auto_night_off, i == 3 ? uo6.M0(2131753739, "AutoNightSystemModeOff") : uo6.M0(2131753744, "AutoNightModeOff"), uo6.M0(2131745051, "Settings"), 5000, false, pn3Var).j();
                                } catch (Exception e) {
                                    rk4.g(e, true);
                                }
                            }
                            d7c.o = 0;
                            d7c.v1();
                            d7c.x();
                            break;
                        }
                    }
                    str = string;
                    boolean equals2 = str.equals(c7cVar.k());
                    if (!equals2) {
                    }
                    t7Var = eq3Var9.o0;
                    if (t7Var != null) {
                    }
                    b61 b02 = b61.b0(eq3Var9);
                    pn3 pn3Var2 = new pn3(eq3Var9, b);
                    i = d7c.o;
                    if (i == 0) {
                    }
                }
                break;
            case 16:
                this.b.presentFragment(new ContactsActivity(null));
                break;
            case 17:
                this.b.presentFragment(new kc1(null));
                break;
            case 18:
                this.b.presentFragment(new ap5(new Bundle()));
                break;
            case 19:
                this.b.i4();
                break;
            case 20:
                this.b.B4();
                break;
            case 21:
                this.b.y5();
                break;
            case 22:
                eq3 eq3Var10 = this.b;
                ArrayList arrayList = eq3Var10.N2;
                eq3Var10.R2 = true;
                if (eq3Var10.H2 != null && !arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    while (i2 < arrayList.size()) {
                        arrayList2.add(ps7.a(((Long) arrayList.get(i2)).longValue(), 0L));
                        i2++;
                    }
                    eq3Var10.H2.t(eq3Var10, arrayList2, eq3Var10.G1.getFieldText(), false, eq3Var10.O2, eq3Var10.P2, eq3Var10.Q2, null);
                    break;
                }
                break;
            case 23:
                eq3 eq3Var11 = this.b;
                ArrayList arrayList3 = eq3Var11.N2;
                eq3Var11.O2 = false;
                eq3Var11.R2 = false;
                if (eq3Var11.H2 != null && !arrayList3.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    while (i2 < arrayList3.size()) {
                        arrayList4.add(ps7.a(((Long) arrayList3.get(i2)).longValue(), 0L));
                        i2++;
                    }
                    eq3Var11.H2.t(eq3Var11, arrayList4, eq3Var11.G1.getFieldText(), false, eq3Var11.O2, eq3Var11.P2, eq3Var11.Q2, null);
                    break;
                }
                break;
            case 24:
                eq3 eq3Var12 = this.b;
                eq3Var12.b0.r.requestFocus();
                cn.I3(eq3Var12.b0.r);
                break;
            case 25:
                this.b.presentFragment(new FiltersSetupActivity());
                break;
            case 26:
                this.b.c5(false, true);
                break;
            case 27:
                this.b.presentFragment(new du());
                break;
            case 28:
                eq3 eq3Var13 = this.b;
                qs7 messagesStorage = eq3Var13.getMessagesStorage();
                messagesStorage.a.b(new oq7(messagesStorage, (byte) 23));
                Toast.makeText(eq3Var13.getParentActivity(), uo6.M0(2131751574, null), 0).show();
                break;
            default:
                cq7 messagesController = this.b.getMessagesController();
                messagesController.z1.b();
                messagesController.A1.b();
                break;
        }
    }
}
