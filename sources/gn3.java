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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gq3 b;

    public /* synthetic */ gn3(gq3 gq3Var, byte b) {
        this.a = b;
        this.b = gq3Var;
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
                gq3 gq3Var = this.b;
                SharedPreferences f1 = pq7.f1();
                long j = f1.getLong("cache_hint_period", 604800000L);
                if (j <= 604800000) {
                    j = 2592000000L;
                }
                f1.edit().putLong("cache_hint_showafter", System.currentTimeMillis() + j).putLong("cache_hint_period", j).apply();
                gq3Var.y5();
                break;
            case 2:
                gq3 gq3Var2 = this.b;
                UndoView D3 = gq3Var2.D3();
                if (D3 != null) {
                    D3.l(0L, 15, null, new gn3(gq3Var2, (byte) 25));
                    break;
                }
                break;
            case 3:
                this.b.C4();
                break;
            case 4:
                gq3 gq3Var3 = this.b;
                gq3Var3.getClass();
                gq3Var3.presentFragment(new UserInfoActivity());
                break;
            case 5:
                this.b.e4();
                break;
            case 6:
                gq3 gq3Var4 = this.b;
                wi0 wi0Var = new wi0();
                wi0Var.a = true;
                gq3Var4.showAsSheet(new PrivacyControlActivity(11, false), wi0Var);
                break;
            case 7:
                gq3 gq3Var5 = this.b;
                gq3Var5.c5(false, true);
                if (gq3Var5.i0 != null) {
                    int i3 = 0;
                    while (true) {
                        fq3[] fq3VarArr = gq3Var5.i0;
                        if (i3 >= fq3VarArr.length) {
                            break;
                        } else {
                            if (fq3VarArr[i3].getVisibility() == 0) {
                                fq3 fq3Var = gq3Var5.i0[i3];
                                if (!fq3Var.d.K) {
                                    fq3Var.b(false);
                                }
                            }
                            i3++;
                        }
                    }
                }
                break;
            case 8:
                gq3 gq3Var6 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", gq3Var6.d3);
                gq3Var6.presentFragment(new qs2(bundle));
                break;
            case 9:
                this.b.presentFragment(new ied());
                break;
            case 10:
                this.b.presentFragment(new rua(null));
                break;
            case 11:
                gq3 gq3Var7 = this.b;
                if (!gq3Var7.e3.collapsed_in_dialogs) {
                    gq3Var7.getMessagesController().x5(gq3Var7.d3, true);
                    gq3Var7.finishFragment();
                    break;
                }
                break;
            case 12:
                gq3 gq3Var8 = this.b;
                if (gq3Var8.e3.collapsed_in_dialogs) {
                    gq3Var8.getMessagesController().x5(gq3Var8.d3, false);
                    gq3Var8.finishFragment();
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
                gq3 gq3Var9 = this.b;
                if (!gq3.I4) {
                    gq3.I4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (l8c.Q0(string) == null || l8c.Q0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (l8c.Q0(string2) == null || !l8c.Q0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    k8c k8cVar = l8c.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (k8cVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean equals = str.equals(k8cVar.k());
                        k8c Q0 = !equals ? l8c.Q0(str2) : l8c.Q0(str);
                        t7Var = gq3Var9.o0;
                        if (t7Var != null) {
                            int[] iArr = {(gq3Var9.o0.getIconView().getMeasuredWidth() / 2) + r3, (gq3Var9.o0.getIconView().getMeasuredHeight() / 2) + r3};
                            t7Var.getLocationInWindow(iArr);
                            int i4 = iArr[0];
                            int i5 = iArr[1];
                            j38.e().k(j38.C4, Q0, Boolean.FALSE, iArr, -1, Boolean.valueOf(equals), null, null, null, Boolean.TRUE);
                        }
                        d61 b0 = d61.b0(gq3Var9);
                        rn3 rn3Var = new rn3(gq3Var9, b);
                        i = l8c.o;
                        if (i == 0) {
                            if (b0 != null) {
                                try {
                                    b0.J(R.raw.auto_night_off, i == 3 ? xo6.M0(2131753739, "AutoNightSystemModeOff") : xo6.M0(2131753744, "AutoNightModeOff"), xo6.M0(2131745048, "Settings"), 5000, false, rn3Var).j();
                                } catch (Exception e) {
                                    tk4.g(e, true);
                                }
                            }
                            l8c.o = 0;
                            l8c.v1();
                            l8c.x();
                            break;
                        }
                    }
                    str = string;
                    boolean equals2 = str.equals(k8cVar.k());
                    if (!equals2) {
                    }
                    t7Var = gq3Var9.o0;
                    if (t7Var != null) {
                    }
                    d61 b02 = d61.b0(gq3Var9);
                    rn3 rn3Var2 = new rn3(gq3Var9, b);
                    i = l8c.o;
                    if (i == 0) {
                    }
                }
                break;
            case 16:
                this.b.presentFragment(new ContactsActivity(null));
                break;
            case 17:
                this.b.presentFragment(new mc1(null));
                break;
            case 18:
                this.b.presentFragment(new ep5(new Bundle()));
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
                gq3 gq3Var10 = this.b;
                ArrayList arrayList = gq3Var10.N2;
                gq3Var10.R2 = true;
                if (gq3Var10.H2 != null && !arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    while (i2 < arrayList.size()) {
                        arrayList2.add(dt7.a(((Long) arrayList.get(i2)).longValue(), 0L));
                        i2++;
                    }
                    gq3Var10.H2.t(gq3Var10, arrayList2, gq3Var10.G1.getFieldText(), false, gq3Var10.O2, gq3Var10.P2, gq3Var10.Q2, null);
                    break;
                }
                break;
            case 23:
                gq3 gq3Var11 = this.b;
                ArrayList arrayList3 = gq3Var11.N2;
                gq3Var11.O2 = false;
                gq3Var11.R2 = false;
                if (gq3Var11.H2 != null && !arrayList3.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    while (i2 < arrayList3.size()) {
                        arrayList4.add(dt7.a(((Long) arrayList3.get(i2)).longValue(), 0L));
                        i2++;
                    }
                    gq3Var11.H2.t(gq3Var11, arrayList4, gq3Var11.G1.getFieldText(), false, gq3Var11.O2, gq3Var11.P2, gq3Var11.Q2, null);
                    break;
                }
                break;
            case 24:
                gq3 gq3Var12 = this.b;
                gq3Var12.b0.r.requestFocus();
                cn.I3(gq3Var12.b0.r);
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
                gq3 gq3Var13 = this.b;
                et7 messagesStorage = gq3Var13.getMessagesStorage();
                messagesStorage.a.b(new cr7(messagesStorage, (byte) 23));
                Toast.makeText(gq3Var13.getParentActivity(), xo6.M0(2131751574, null), 0).show();
                break;
            default:
                pq7 messagesController = this.b.getMessagesController();
                messagesController.z1.b();
                messagesController.A1.b();
                break;
        }
    }
}
