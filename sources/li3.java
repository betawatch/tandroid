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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class li3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jl3 b;

    public /* synthetic */ li3(jl3 jl3Var, byte b) {
        this.a = b;
        this.b = jl3Var;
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
                jl3 jl3Var = this.b;
                SharedPreferences g1 = gg7.g1();
                long j = g1.getLong("cache_hint_period", 604800000L);
                if (j <= 604800000) {
                    j = 2592000000L;
                }
                g1.edit().putLong("cache_hint_showafter", System.currentTimeMillis() + j).putLong("cache_hint_period", j).apply();
                jl3Var.A5();
                break;
            case 2:
                jl3 jl3Var2 = this.b;
                UndoView D3 = jl3Var2.D3();
                if (D3 != null) {
                    D3.l(0L, 15, null, new li3(jl3Var2, (byte) 25));
                    break;
                }
                break;
            case 3:
                this.b.C4();
                break;
            case 4:
                jl3 jl3Var3 = this.b;
                jl3Var3.getClass();
                jl3Var3.presentFragment(new UserInfoActivity());
                break;
            case 5:
                this.b.e4();
                break;
            case 6:
                jl3 jl3Var4 = this.b;
                uh0 uh0Var = new uh0();
                uh0Var.a = true;
                jl3Var4.showAsSheet(new PrivacyControlActivity(11, false), uh0Var);
                break;
            case 7:
                jl3 jl3Var5 = this.b;
                jl3Var5.c5(false, true);
                if (jl3Var5.i0 != null) {
                    int i3 = 0;
                    while (true) {
                        il3[] il3VarArr = jl3Var5.i0;
                        if (i3 >= il3VarArr.length) {
                            break;
                        } else {
                            if (il3VarArr[i3].getVisibility() == 0) {
                                il3 il3Var = jl3Var5.i0[i3];
                                if (!il3Var.d.K) {
                                    il3Var.b(false);
                                }
                            }
                            i3++;
                        }
                    }
                }
                break;
            case 8:
                jl3 jl3Var6 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", jl3Var6.d3);
                jl3Var6.presentFragment(new go2(bundle));
                break;
            case 9:
                this.b.presentFragment(new wzf());
                break;
            case 10:
                this.b.presentFragment(new jfa(null));
                break;
            case 11:
                jl3 jl3Var7 = this.b;
                if (!jl3Var7.e3.collapsed_in_dialogs) {
                    jl3Var7.getMessagesController().x5(jl3Var7.d3, true);
                    jl3Var7.finishFragment();
                    break;
                }
                break;
            case 12:
                jl3 jl3Var8 = this.b;
                if (jl3Var8.e3.collapsed_in_dialogs) {
                    jl3Var8.getMessagesController().x5(jl3Var8.d3, false);
                    jl3Var8.finishFragment();
                    break;
                }
                break;
            case 13:
                this.b.presentFragment(new pt());
                break;
            case 14:
                this.b.k5();
                break;
            case 15:
                jl3 jl3Var9 = this.b;
                if (!jl3.I4) {
                    jl3.I4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (ave.Q0(string) == null || ave.Q0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (ave.Q0(string2) == null || !ave.Q0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    zue zueVar = ave.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (zueVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean equals = str.equals(zueVar.k());
                        zue Q0 = !equals ? ave.Q0(str2) : ave.Q0(str);
                        t7Var = jl3Var9.o0;
                        if (t7Var != null) {
                            int[] iArr = {(jl3Var9.o0.getIconView().getMeasuredWidth() / 2) + r3, (jl3Var9.o0.getIconView().getMeasuredHeight() / 2) + r3};
                            t7Var.getLocationInWindow(iArr);
                            int i4 = iArr[0];
                            int i5 = iArr[1];
                            ws7.e().k(ws7.C4, Q0, Boolean.FALSE, iArr, -1, Boolean.valueOf(equals), null, null, null, Boolean.TRUE);
                        }
                        j41 b0 = j41.b0(jl3Var9);
                        xi3 xi3Var = new xi3(jl3Var9, b);
                        i = ave.o;
                        if (i == 0) {
                            if (b0 != null) {
                                try {
                                    b0.J(R.raw.auto_night_off, i == 3 ? rf6.M0(2131753739, "AutoNightSystemModeOff") : rf6.M0(2131753744, "AutoNightModeOff"), rf6.M0(2131745018, "Settings"), 5000, false, xi3Var).j();
                                } catch (Exception e) {
                                    qe4.g(e, true);
                                }
                            }
                            ave.o = 0;
                            ave.v1();
                            ave.x();
                            break;
                        }
                    }
                    str = string;
                    boolean equals2 = str.equals(zueVar.k());
                    if (!equals2) {
                    }
                    t7Var = jl3Var9.o0;
                    if (t7Var != null) {
                    }
                    j41 b02 = j41.b0(jl3Var9);
                    xi3 xi3Var2 = new xi3(jl3Var9, b);
                    i = ave.o;
                    if (i == 0) {
                    }
                }
                break;
            case 16:
                this.b.presentFragment(new ContactsActivity(null));
                break;
            case 17:
                this.b.presentFragment(new la1(null));
                break;
            case 18:
                this.b.presentFragment(new mg5(new Bundle()));
                break;
            case 19:
                this.b.i4();
                break;
            case 20:
                this.b.B4();
                break;
            case 21:
                this.b.A5();
                break;
            case 22:
                jl3 jl3Var10 = this.b;
                ArrayList arrayList = jl3Var10.N2;
                jl3Var10.R2 = true;
                if (jl3Var10.H2 != null && !arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    while (i2 < arrayList.size()) {
                        arrayList2.add(vi7.a(((Long) arrayList.get(i2)).longValue(), 0L));
                        i2++;
                    }
                    jl3Var10.H2.t(jl3Var10, arrayList2, jl3Var10.G1.getFieldText(), false, jl3Var10.O2, jl3Var10.P2, jl3Var10.Q2, null);
                    break;
                }
                break;
            case 23:
                jl3 jl3Var11 = this.b;
                ArrayList arrayList3 = jl3Var11.N2;
                jl3Var11.O2 = false;
                jl3Var11.R2 = false;
                if (jl3Var11.H2 != null && !arrayList3.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    while (i2 < arrayList3.size()) {
                        arrayList4.add(vi7.a(((Long) arrayList3.get(i2)).longValue(), 0L));
                        i2++;
                    }
                    jl3Var11.H2.t(jl3Var11, arrayList4, jl3Var11.G1.getFieldText(), false, jl3Var11.O2, jl3Var11.P2, jl3Var11.Q2, null);
                    break;
                }
                break;
            case 24:
                jl3 jl3Var12 = this.b;
                jl3Var12.b0.r.requestFocus();
                pm.J3(jl3Var12.b0.r);
                break;
            case 25:
                this.b.presentFragment(new FiltersSetupActivity());
                break;
            case 26:
                this.b.c5(false, true);
                break;
            case 27:
                this.b.presentFragment(new pt());
                break;
            case 28:
                jl3 jl3Var13 = this.b;
                wi7 messagesStorage = jl3Var13.getMessagesStorage();
                messagesStorage.a.b(new sg7(messagesStorage, (byte) 23));
                Toast.makeText(jl3Var13.getParentActivity(), rf6.M0(2131751574, null), 0).show();
                break;
            default:
                gg7 messagesController = this.b.getMessagesController();
                messagesController.z1.b();
                messagesController.A1.b();
                break;
        }
    }
}
