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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ck3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ an3 b;

    public /* synthetic */ ck3(an3 an3Var, byte b) {
        this.a = b;
        this.b = an3Var;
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
                this.b.i0[0].d.f();
                break;
            case 1:
                an3 an3Var = this.b;
                SharedPreferences g1 = mk7.g1();
                long j = g1.getLong("cache_hint_period", 604800000L);
                if (j <= 604800000) {
                    j = 2592000000L;
                }
                g1.edit().putLong("cache_hint_showafter", System.currentTimeMillis() + j).putLong("cache_hint_period", j).apply();
                an3Var.y5();
                break;
            case 2:
                an3 an3Var2 = this.b;
                UndoView D3 = an3Var2.D3();
                if (D3 != null) {
                    D3.l(0L, 15, null, new ck3(an3Var2, (byte) 25));
                    break;
                }
                break;
            case 3:
                this.b.C4();
                break;
            case 4:
                an3 an3Var3 = this.b;
                an3Var3.getClass();
                an3Var3.presentFragment(new UserInfoActivity());
                break;
            case 5:
                this.b.e4();
                break;
            case 6:
                an3 an3Var4 = this.b;
                ai0 ai0Var = new ai0();
                ai0Var.a = true;
                an3Var4.showAsSheet(new PrivacyControlActivity(11, false), ai0Var);
                break;
            case 7:
                an3 an3Var5 = this.b;
                an3Var5.c5(false, true);
                if (an3Var5.i0 != null) {
                    int i3 = 0;
                    while (true) {
                        zm3[] zm3VarArr = an3Var5.i0;
                        if (i3 >= zm3VarArr.length) {
                            break;
                        } else {
                            if (zm3VarArr[i3].getVisibility() == 0) {
                                zm3 zm3Var = an3Var5.i0[i3];
                                if (!zm3Var.d.K) {
                                    zm3Var.b(false);
                                }
                            }
                            i3++;
                        }
                    }
                }
                break;
            case 8:
                an3 an3Var6 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", an3Var6.d3);
                an3Var6.presentFragment(new up2(bundle));
                break;
            case 9:
                this.b.presentFragment(new wrf());
                break;
            case 10:
                this.b.presentFragment(new ula(null));
                break;
            case 11:
                an3 an3Var7 = this.b;
                if (!an3Var7.e3.collapsed_in_dialogs) {
                    an3Var7.getMessagesController().x5(an3Var7.d3, true);
                    an3Var7.finishFragment();
                    break;
                }
                break;
            case 12:
                an3 an3Var8 = this.b;
                if (an3Var8.e3.collapsed_in_dialogs) {
                    an3Var8.getMessagesController().x5(an3Var8.d3, false);
                    an3Var8.finishFragment();
                    break;
                }
                break;
            case 13:
                this.b.presentFragment(new nt());
                break;
            case 14:
                this.b.j5();
                break;
            case 15:
                an3 an3Var9 = this.b;
                if (!an3.I4) {
                    an3.I4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (yle.Q0(string) == null || yle.Q0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (yle.Q0(string2) == null || !yle.Q0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    xle xleVar = yle.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (xleVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean equals = str.equals(xleVar.k());
                        xle Q0 = !equals ? yle.Q0(str2) : yle.Q0(str);
                        r7Var = an3Var9.o0;
                        if (r7Var != null) {
                            int[] iArr = {(an3Var9.o0.getIconView().getMeasuredWidth() / 2) + r3, (an3Var9.o0.getIconView().getMeasuredHeight() / 2) + r3};
                            r7Var.getLocationInWindow(iArr);
                            int i4 = iArr[0];
                            int i5 = iArr[1];
                            ex7.e().k(ex7.C4, Q0, Boolean.FALSE, iArr, -1, Boolean.valueOf(equals), null, null, null, Boolean.TRUE);
                        }
                        v41 b0 = v41.b0(an3Var9);
                        ok3 ok3Var = new ok3(an3Var9, b);
                        i = yle.o;
                        if (i == 0) {
                            if (b0 != null) {
                                try {
                                    b0.J(R.raw.auto_night_off, i == 3 ? fj6.M0(2131753739, "AutoNightSystemModeOff") : fj6.M0(2131753744, "AutoNightModeOff"), fj6.M0(2131745018, "Settings"), 5000, false, ok3Var).j();
                                } catch (Exception e) {
                                    ug4.g(e, true);
                                }
                            }
                            yle.o = 0;
                            yle.v1();
                            yle.x();
                            break;
                        }
                    }
                    str = string;
                    boolean equals2 = str.equals(xleVar.k());
                    if (!equals2) {
                    }
                    r7Var = an3Var9.o0;
                    if (r7Var != null) {
                    }
                    v41 b02 = v41.b0(an3Var9);
                    ok3 ok3Var2 = new ok3(an3Var9, b);
                    i = yle.o;
                    if (i == 0) {
                    }
                }
                break;
            case 16:
                this.b.presentFragment(new ContactsActivity(null));
                break;
            case 17:
                this.b.presentFragment(new ab1(null));
                break;
            case 18:
                this.b.presentFragment(new lj5(new Bundle()));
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
                an3 an3Var10 = this.b;
                ArrayList arrayList = an3Var10.N2;
                an3Var10.R2 = true;
                if (an3Var10.H2 != null && !arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    while (i2 < arrayList.size()) {
                        arrayList2.add(bn7.a(((Long) arrayList.get(i2)).longValue(), 0L));
                        i2++;
                    }
                    an3Var10.H2.t(an3Var10, arrayList2, an3Var10.G1.getFieldText(), false, an3Var10.O2, an3Var10.P2, an3Var10.Q2, null);
                    break;
                }
                break;
            case 23:
                an3 an3Var11 = this.b;
                ArrayList arrayList3 = an3Var11.N2;
                an3Var11.O2 = false;
                an3Var11.R2 = false;
                if (an3Var11.H2 != null && !arrayList3.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    while (i2 < arrayList3.size()) {
                        arrayList4.add(bn7.a(((Long) arrayList3.get(i2)).longValue(), 0L));
                        i2++;
                    }
                    an3Var11.H2.t(an3Var11, arrayList4, an3Var11.G1.getFieldText(), false, an3Var11.O2, an3Var11.P2, an3Var11.Q2, null);
                    break;
                }
                break;
            case 24:
                an3 an3Var12 = this.b;
                an3Var12.b0.r.requestFocus();
                nm.J3(an3Var12.b0.r);
                break;
            case 25:
                this.b.presentFragment(new FiltersSetupActivity());
                break;
            case 26:
                this.b.c5(false, true);
                break;
            case 27:
                this.b.presentFragment(new nt());
                break;
            case 28:
                an3 an3Var13 = this.b;
                cn7 messagesStorage = an3Var13.getMessagesStorage();
                messagesStorage.a.b(new rk7(messagesStorage, (byte) 23));
                Toast.makeText(an3Var13.getParentActivity(), fj6.M0(2131751574, null), 0).show();
                break;
            default:
                mk7 messagesController = this.b.getMessagesController();
                messagesController.z1.b();
                messagesController.A1.b();
                break;
        }
    }
}
