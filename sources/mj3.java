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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om3 b;

    public /* synthetic */ mj3(om3 om3Var, byte b) {
        this.a = b;
        this.b = om3Var;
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
                om3 om3Var = this.b;
                SharedPreferences e1 = pk7.e1();
                long j = e1.getLong("cache_hint_period", 604800000L);
                if (j <= 604800000) {
                    j = 2592000000L;
                }
                e1.edit().putLong("cache_hint_showafter", System.currentTimeMillis() + j).putLong("cache_hint_period", j).apply();
                om3Var.r5();
                break;
            case 2:
                om3 om3Var2 = this.b;
                UndoView w3 = om3Var2.w3();
                if (w3 != null) {
                    w3.l(0L, 15, null, new mj3(om3Var2, (byte) 25));
                    break;
                }
                break;
            case 3:
                this.b.v4();
                break;
            case 4:
                om3 om3Var3 = this.b;
                om3Var3.getClass();
                om3Var3.presentFragment(new UserInfoActivity());
                break;
            case 5:
                this.b.X3();
                break;
            case 6:
                om3 om3Var4 = this.b;
                kh0 kh0Var = new kh0();
                kh0Var.a = true;
                om3Var4.showAsSheet(new PrivacyControlActivity(11, false), kh0Var);
                break;
            case 7:
                om3 om3Var5 = this.b;
                om3Var5.V4(false, true);
                if (om3Var5.f0 != null) {
                    int i3 = 0;
                    while (true) {
                        nm3[] nm3VarArr = om3Var5.f0;
                        if (i3 >= nm3VarArr.length) {
                            break;
                        } else {
                            if (nm3VarArr[i3].getVisibility() == 0) {
                                nm3 nm3Var = om3Var5.f0[i3];
                                if (!nm3Var.d.H) {
                                    nm3Var.b(false);
                                }
                            }
                            i3++;
                        }
                    }
                }
                break;
            case 8:
                om3 om3Var6 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", om3Var6.a3);
                om3Var6.presentFragment(new gq2(bundle));
                break;
            case 9:
                this.b.presentFragment(new s4d());
                break;
            case 10:
                this.b.presentFragment(new bna(null));
                break;
            case 11:
                om3 om3Var7 = this.b;
                if (!om3Var7.b3.collapsed_in_dialogs) {
                    om3Var7.getMessagesController().v5(om3Var7.a3, true);
                    om3Var7.finishFragment();
                    break;
                }
                break;
            case 12:
                om3 om3Var8 = this.b;
                if (om3Var8.b3.collapsed_in_dialogs) {
                    om3Var8.getMessagesController().v5(om3Var8.a3, false);
                    om3Var8.finishFragment();
                    break;
                }
                break;
            case 13:
                this.b.presentFragment(new bt());
                break;
            case 14:
                this.b.c5();
                break;
            case 15:
                om3 om3Var9 = this.b;
                if (!om3.F4) {
                    om3.F4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (p0c.P0(string) == null || p0c.P0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (p0c.P0(string2) == null || !p0c.P0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    o0c o0cVar = p0c.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (o0cVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean equals = str.equals(o0cVar.k());
                        o0c P0 = !equals ? p0c.P0(str2) : p0c.P0(str);
                        t7Var = om3Var9.l0;
                        if (t7Var != null) {
                            int[] iArr = {(om3Var9.l0.getIconView().getMeasuredWidth() / 2) + r3, (om3Var9.l0.getIconView().getMeasuredHeight() / 2) + r3};
                            t7Var.getLocationInWindow(iArr);
                            int i4 = iArr[0];
                            int i5 = iArr[1];
                            xw7.e().k(xw7.B4, P0, Boolean.FALSE, iArr, -1, Boolean.valueOf(equals), null, null, null, Boolean.TRUE);
                        }
                        j41 b0 = j41.b0(om3Var9);
                        yj3 yj3Var = new yj3(om3Var9, b);
                        i = p0c.o;
                        if (i == 0) {
                            if (b0 != null) {
                                try {
                                    b0.J(R.raw.auto_night_off, i == 3 ? wi6.M0(2131753771, "AutoNightSystemModeOff") : wi6.M0(2131753776, "AutoNightModeOff"), wi6.M0(2131745079, "Settings"), 5000, false, yj3Var).j();
                                } catch (Exception e) {
                                    zf4.g(e, true);
                                }
                            }
                            p0c.o = 0;
                            p0c.u1();
                            p0c.x();
                            break;
                        }
                    }
                    str = string;
                    boolean equals2 = str.equals(o0cVar.k());
                    if (!equals2) {
                    }
                    t7Var = om3Var9.l0;
                    if (t7Var != null) {
                    }
                    j41 b02 = j41.b0(om3Var9);
                    yj3 yj3Var2 = new yj3(om3Var9, b);
                    i = p0c.o;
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
                this.b.presentFragment(new pj5(new Bundle()));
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
                om3 om3Var10 = this.b;
                ArrayList arrayList = om3Var10.K2;
                om3Var10.O2 = true;
                if (om3Var10.E2 != null && !arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    while (i2 < arrayList.size()) {
                        arrayList2.add(dn7.a(((Long) arrayList.get(i2)).longValue(), 0L));
                        i2++;
                    }
                    om3Var10.E2.r(om3Var10, arrayList2, om3Var10.D1.getFieldText(), false, om3Var10.L2, om3Var10.M2, om3Var10.N2, null);
                    break;
                }
                break;
            case 23:
                om3 om3Var11 = this.b;
                ArrayList arrayList3 = om3Var11.K2;
                om3Var11.L2 = false;
                om3Var11.O2 = false;
                if (om3Var11.E2 != null && !arrayList3.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    while (i2 < arrayList3.size()) {
                        arrayList4.add(dn7.a(((Long) arrayList3.get(i2)).longValue(), 0L));
                        i2++;
                    }
                    om3Var11.E2.r(om3Var11, arrayList4, om3Var11.D1.getFieldText(), false, om3Var11.L2, om3Var11.M2, om3Var11.N2, null);
                    break;
                }
                break;
            case 24:
                om3 om3Var12 = this.b;
                om3Var12.Y.r.requestFocus();
                bm.I3(om3Var12.Y.r);
                break;
            case 25:
                this.b.presentFragment(new FiltersSetupActivity());
                break;
            case 26:
                this.b.V4(false, true);
                break;
            case 27:
                this.b.presentFragment(new bt());
                break;
            case 28:
                om3 om3Var13 = this.b;
                en7 messagesStorage = om3Var13.getMessagesStorage();
                messagesStorage.a.b(new bl7(messagesStorage, (byte) 23));
                Toast.makeText(om3Var13.getParentActivity(), wi6.M0(2131751607, null), 0).show();
                break;
            default:
                pk7 messagesController = this.b.getMessagesController();
                messagesController.w1.b();
                messagesController.x1.b();
                break;
        }
    }
}
