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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bp3 b;

    public /* synthetic */ bm3(bp3 bp3Var, byte b) {
        this.a = b;
        this.b = bp3Var;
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
                bp3 bp3Var = this.b;
                SharedPreferences e1 = ep7.e1();
                long j = e1.getLong("cache_hint_period", 604800000L);
                if (j <= 604800000) {
                    j = 2592000000L;
                }
                e1.edit().putLong("cache_hint_showafter", System.currentTimeMillis() + j).putLong("cache_hint_period", j).apply();
                bp3Var.z5();
                break;
            case 2:
                bp3 bp3Var2 = this.b;
                UndoView D3 = bp3Var2.D3();
                if (D3 != null) {
                    D3.l(0L, 15, null, new bm3(bp3Var2, (byte) 25));
                    break;
                }
                break;
            case 3:
                this.b.C4();
                break;
            case 4:
                bp3 bp3Var3 = this.b;
                bp3Var3.getClass();
                bp3Var3.presentFragment(new UserInfoActivity());
                break;
            case 5:
                this.b.e4();
                break;
            case 6:
                bp3 bp3Var4 = this.b;
                vh0 vh0Var = new vh0();
                vh0Var.a = true;
                bp3Var4.showAsSheet(new PrivacyControlActivity(11, false), vh0Var);
                break;
            case 7:
                bp3 bp3Var5 = this.b;
                bp3Var5.c5(false, true);
                if (bp3Var5.i0 != null) {
                    int i3 = 0;
                    while (true) {
                        ap3[] ap3VarArr = bp3Var5.i0;
                        if (i3 >= ap3VarArr.length) {
                            break;
                        } else {
                            if (ap3VarArr[i3].getVisibility() == 0) {
                                ap3 ap3Var = bp3Var5.i0[i3];
                                if (!ap3Var.d.K) {
                                    ap3Var.b(false);
                                }
                            }
                            i3++;
                        }
                    }
                }
                break;
            case 8:
                bp3 bp3Var6 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", bp3Var6.d3);
                bp3Var6.presentFragment(new nr2(bundle));
                break;
            case 9:
                this.b.presentFragment(new vbd());
                break;
            case 10:
                this.b.presentFragment(new ata(null));
                break;
            case 11:
                bp3 bp3Var7 = this.b;
                if (!bp3Var7.e3.collapsed_in_dialogs) {
                    bp3Var7.getMessagesController().t5(bp3Var7.d3, true);
                    bp3Var7.finishFragment();
                    break;
                }
                break;
            case 12:
                bp3 bp3Var8 = this.b;
                if (bp3Var8.e3.collapsed_in_dialogs) {
                    bp3Var8.getMessagesController().t5(bp3Var8.d3, false);
                    bp3Var8.finishFragment();
                    break;
                }
                break;
            case 13:
                this.b.presentFragment(new ct());
                break;
            case 14:
                this.b.j5();
                break;
            case 15:
                bp3 bp3Var9 = this.b;
                if (!bp3.I4) {
                    bp3.I4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (j6c.O0(string) == null || j6c.O0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (j6c.O0(string2) == null || !j6c.O0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    i6c i6cVar = j6c.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (i6cVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean equals = str.equals(i6cVar.k());
                        i6c O0 = !equals ? j6c.O0(str2) : j6c.O0(str);
                        t7Var = bp3Var9.o0;
                        if (t7Var != null) {
                            int[] iArr = {(bp3Var9.o0.getIconView().getMeasuredWidth() / 2) + r3, (bp3Var9.o0.getIconView().getMeasuredHeight() / 2) + r3};
                            t7Var.getLocationInWindow(iArr);
                            int i4 = iArr[0];
                            int i5 = iArr[1];
                            v18.e().k(v18.y4, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(equals), null, null, null, Boolean.TRUE);
                        }
                        d51 b0 = d51.b0(bp3Var9);
                        lm3 lm3Var = new lm3(bp3Var9, b);
                        i = j6c.o;
                        if (i == 0) {
                            if (b0 != null) {
                                try {
                                    b0.J(R.raw.auto_night_off, i == 3 ? on6.M0(2131753771, "AutoNightSystemModeOff") : on6.M0(2131753776, "AutoNightModeOff"), on6.M0(2131745093, "Settings"), 5000, false, lm3Var).j();
                                } catch (Exception e) {
                                    pj4.g(e, true);
                                }
                            }
                            j6c.o = 0;
                            j6c.u1();
                            j6c.x();
                            break;
                        }
                    }
                    str = string;
                    boolean equals2 = str.equals(i6cVar.k());
                    if (!equals2) {
                    }
                    t7Var = bp3Var9.o0;
                    if (t7Var != null) {
                    }
                    d51 b02 = d51.b0(bp3Var9);
                    lm3 lm3Var2 = new lm3(bp3Var9, b);
                    i = j6c.o;
                    if (i == 0) {
                    }
                }
                break;
            case 16:
                this.b.presentFragment(new ContactsActivity(null));
                break;
            case 17:
                this.b.presentFragment(new nb1(null));
                break;
            case 18:
                this.b.presentFragment(new xn5(new Bundle()));
                break;
            case 19:
                this.b.i4();
                break;
            case 20:
                this.b.B4();
                break;
            case 21:
                this.b.z5();
                break;
            case 22:
                bp3 bp3Var10 = this.b;
                ArrayList arrayList = bp3Var10.N2;
                bp3Var10.R2 = true;
                if (bp3Var10.H2 != null && !arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    while (i2 < arrayList.size()) {
                        arrayList2.add(rr7.a(((Long) arrayList.get(i2)).longValue(), 0L));
                        i2++;
                    }
                    bp3Var10.H2.t(bp3Var10, arrayList2, bp3Var10.G1.getFieldText(), false, bp3Var10.O2, bp3Var10.P2, bp3Var10.Q2, null);
                    break;
                }
                break;
            case 23:
                bp3 bp3Var11 = this.b;
                ArrayList arrayList3 = bp3Var11.N2;
                bp3Var11.O2 = false;
                bp3Var11.R2 = false;
                if (bp3Var11.H2 != null && !arrayList3.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    while (i2 < arrayList3.size()) {
                        arrayList4.add(rr7.a(((Long) arrayList3.get(i2)).longValue(), 0L));
                        i2++;
                    }
                    bp3Var11.H2.t(bp3Var11, arrayList4, bp3Var11.G1.getFieldText(), false, bp3Var11.O2, bp3Var11.P2, bp3Var11.Q2, null);
                    break;
                }
                break;
            case 24:
                bp3 bp3Var12 = this.b;
                bp3Var12.b0.r.requestFocus();
                cm.H3(bp3Var12.b0.r);
                break;
            case 25:
                this.b.presentFragment(new FiltersSetupActivity());
                break;
            case 26:
                this.b.c5(false, true);
                break;
            case 27:
                this.b.presentFragment(new ct());
                break;
            case 28:
                bp3 bp3Var13 = this.b;
                sr7 messagesStorage = bp3Var13.getMessagesStorage();
                messagesStorage.a.b(new qp7(messagesStorage, (byte) 23));
                Toast.makeText(bp3Var13.getParentActivity(), on6.M0(2131751610, null), 0).show();
                break;
            default:
                ep7 messagesController = this.b.getMessagesController();
                messagesController.z1.b();
                messagesController.A1.b();
                break;
        }
    }
}
