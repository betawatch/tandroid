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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ih3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dk3 b;

    public /* synthetic */ ih3(dk3 dk3Var, byte b) {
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
        t7 t7Var;
        int i;
        byte b = 1;
        int i2 = 0;
        switch (this.a) {
            case 0:
                this.b.i0[0].d.f();
                break;
            case 1:
                dk3 dk3Var = this.b;
                SharedPreferences g1 = rd7.g1();
                long j = g1.getLong("cache_hint_period", 604800000L);
                if (j <= 604800000) {
                    j = 2592000000L;
                }
                g1.edit().putLong("cache_hint_showafter", System.currentTimeMillis() + j).putLong("cache_hint_period", j).apply();
                dk3Var.A5();
                break;
            case 2:
                dk3 dk3Var2 = this.b;
                UndoView D3 = dk3Var2.D3();
                if (D3 != null) {
                    D3.l(0L, 15, null, new ih3(dk3Var2, (byte) 25));
                    break;
                }
                break;
            case 3:
                this.b.C4();
                break;
            case 4:
                dk3 dk3Var3 = this.b;
                dk3Var3.getClass();
                dk3Var3.presentFragment(new UserInfoActivity());
                break;
            case 5:
                this.b.e4();
                break;
            case 6:
                dk3 dk3Var4 = this.b;
                th0 th0Var = new th0();
                th0Var.a = true;
                dk3Var4.showAsSheet(new PrivacyControlActivity(11, false), th0Var);
                break;
            case 7:
                dk3 dk3Var5 = this.b;
                dk3Var5.c5(false, true);
                if (dk3Var5.i0 != null) {
                    int i3 = 0;
                    while (true) {
                        ck3[] ck3VarArr = dk3Var5.i0;
                        if (i3 >= ck3VarArr.length) {
                            break;
                        } else {
                            if (ck3VarArr[i3].getVisibility() == 0) {
                                ck3 ck3Var = dk3Var5.i0[i3];
                                if (!ck3Var.d.K) {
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
                bundle.putLong("community_id", dk3Var6.d3);
                dk3Var6.presentFragment(new kn2(bundle));
                break;
            case 9:
                this.b.presentFragment(new szf());
                break;
            case 10:
                this.b.presentFragment(new xaa(null));
                break;
            case 11:
                dk3 dk3Var7 = this.b;
                if (!dk3Var7.e3.collapsed_in_dialogs) {
                    dk3Var7.getMessagesController().x5(dk3Var7.d3, true);
                    dk3Var7.finishFragment();
                    break;
                }
                break;
            case 12:
                dk3 dk3Var8 = this.b;
                if (dk3Var8.e3.collapsed_in_dialogs) {
                    dk3Var8.getMessagesController().x5(dk3Var8.d3, false);
                    dk3Var8.finishFragment();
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
                dk3 dk3Var9 = this.b;
                if (!dk3.I4) {
                    dk3.I4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (eve.Q0(string) == null || eve.Q0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (eve.Q0(string2) == null || !eve.Q0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    dve dveVar = eve.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (dveVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean equals = str.equals(dveVar.k());
                        dve Q0 = !equals ? eve.Q0(str2) : eve.Q0(str);
                        t7Var = dk3Var9.o0;
                        if (t7Var != null) {
                            int[] iArr = {(dk3Var9.o0.getIconView().getMeasuredWidth() / 2) + r3, (dk3Var9.o0.getIconView().getMeasuredHeight() / 2) + r3};
                            t7Var.getLocationInWindow(iArr);
                            int i4 = iArr[0];
                            int i5 = iArr[1];
                            jq7.e().k(jq7.C4, Q0, Boolean.FALSE, iArr, -1, Boolean.valueOf(equals), null, null, null, Boolean.TRUE);
                        }
                        d41 b0 = d41.b0(dk3Var9);
                        uh3 uh3Var = new uh3(dk3Var9, b);
                        i = eve.o;
                        if (i == 0) {
                            if (b0 != null) {
                                try {
                                    b0.J(R.raw.auto_night_off, i == 3 ? md6.M0(2131753739, "AutoNightSystemModeOff") : md6.M0(2131753744, "AutoNightModeOff"), md6.M0(2131745018, "Settings"), 5000, false, uh3Var).j();
                                } catch (Exception e) {
                                    xc4.g(e, true);
                                }
                            }
                            eve.o = 0;
                            eve.v1();
                            eve.x();
                            break;
                        }
                    }
                    str = string;
                    boolean equals2 = str.equals(dveVar.k());
                    if (!equals2) {
                    }
                    t7Var = dk3Var9.o0;
                    if (t7Var != null) {
                    }
                    d41 b02 = d41.b0(dk3Var9);
                    uh3 uh3Var2 = new uh3(dk3Var9, b);
                    i = eve.o;
                    if (i == 0) {
                    }
                }
                break;
            case 16:
                this.b.presentFragment(new ContactsActivity(null));
                break;
            case 17:
                this.b.presentFragment(new fa1(null));
                break;
            case 18:
                this.b.presentFragment(new qe5(new Bundle()));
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
                dk3 dk3Var10 = this.b;
                ArrayList arrayList = dk3Var10.N2;
                dk3Var10.R2 = true;
                if (dk3Var10.H2 != null && !arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    while (i2 < arrayList.size()) {
                        arrayList2.add(gg7.a(((Long) arrayList.get(i2)).longValue(), 0L));
                        i2++;
                    }
                    dk3Var10.H2.s(dk3Var10, arrayList2, dk3Var10.G1.getFieldText(), false, dk3Var10.O2, dk3Var10.P2, dk3Var10.Q2, null);
                    break;
                }
                break;
            case 23:
                dk3 dk3Var11 = this.b;
                ArrayList arrayList3 = dk3Var11.N2;
                dk3Var11.O2 = false;
                dk3Var11.R2 = false;
                if (dk3Var11.H2 != null && !arrayList3.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    while (i2 < arrayList3.size()) {
                        arrayList4.add(gg7.a(((Long) arrayList3.get(i2)).longValue(), 0L));
                        i2++;
                    }
                    dk3Var11.H2.s(dk3Var11, arrayList4, dk3Var11.G1.getFieldText(), false, dk3Var11.O2, dk3Var11.P2, dk3Var11.Q2, null);
                    break;
                }
                break;
            case 24:
                dk3 dk3Var12 = this.b;
                dk3Var12.b0.r.requestFocus();
                pm.J3(dk3Var12.b0.r);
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
                dk3 dk3Var13 = this.b;
                hg7 messagesStorage = dk3Var13.getMessagesStorage();
                messagesStorage.a.b(new de7(messagesStorage, (byte) 23));
                Toast.makeText(dk3Var13.getParentActivity(), md6.M0(2131751574, null), 0).show();
                break;
            default:
                rd7 messagesController = this.b.getMessagesController();
                messagesController.z1.b();
                messagesController.A1.b();
                break;
        }
    }
}
