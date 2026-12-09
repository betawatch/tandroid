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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bm3 b;

    public /* synthetic */ bj3(bm3 bm3Var, byte b) {
        this.a = b;
        this.b = bm3Var;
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
                bm3 bm3Var = this.b;
                SharedPreferences e1 = xi7.e1();
                long j = e1.getLong("cache_hint_period", 604800000L);
                if (j <= 604800000) {
                    j = 2592000000L;
                }
                e1.edit().putLong("cache_hint_showafter", System.currentTimeMillis() + j).putLong("cache_hint_period", j).apply();
                bm3Var.q5();
                break;
            case 2:
                bm3 bm3Var2 = this.b;
                UndoView v3 = bm3Var2.v3();
                if (v3 != null) {
                    v3.l(0L, 15, null, new bj3(bm3Var2, (byte) 25));
                    break;
                }
                break;
            case 3:
                this.b.u4();
                break;
            case 4:
                bm3 bm3Var3 = this.b;
                bm3Var3.getClass();
                bm3Var3.presentFragment(new UserInfoActivity());
                break;
            case 5:
                this.b.W3();
                break;
            case 6:
                bm3 bm3Var4 = this.b;
                jh0 jh0Var = new jh0();
                jh0Var.a = true;
                bm3Var4.showAsSheet(new PrivacyControlActivity(11, false), jh0Var);
                break;
            case 7:
                bm3 bm3Var5 = this.b;
                bm3Var5.U4(false, true);
                if (bm3Var5.f0 != null) {
                    int i3 = 0;
                    while (true) {
                        am3[] am3VarArr = bm3Var5.f0;
                        if (i3 >= am3VarArr.length) {
                            break;
                        } else {
                            if (am3VarArr[i3].getVisibility() == 0) {
                                am3 am3Var = bm3Var5.f0[i3];
                                if (!am3Var.d.H) {
                                    am3Var.b(false);
                                }
                            }
                            i3++;
                        }
                    }
                }
                break;
            case 8:
                bm3 bm3Var6 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", bm3Var6.a3);
                bm3Var6.presentFragment(new xp2(bundle));
                break;
            case 9:
                this.b.presentFragment(new ozc());
                break;
            case 10:
                this.b.presentFragment(new tja(null));
                break;
            case 11:
                bm3 bm3Var7 = this.b;
                if (!bm3Var7.b3.collapsed_in_dialogs) {
                    bm3Var7.getMessagesController().t5(bm3Var7.a3, true);
                    bm3Var7.finishFragment();
                    break;
                }
                break;
            case 12:
                bm3 bm3Var8 = this.b;
                if (bm3Var8.b3.collapsed_in_dialogs) {
                    bm3Var8.getMessagesController().t5(bm3Var8.a3, false);
                    bm3Var8.finishFragment();
                    break;
                }
                break;
            case 13:
                this.b.presentFragment(new at());
                break;
            case 14:
                this.b.b5();
                break;
            case 15:
                bm3 bm3Var9 = this.b;
                if (!bm3.F4) {
                    bm3.F4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (nwb.P0(string) == null || nwb.P0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (nwb.P0(string2) == null || !nwb.P0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    mwb mwbVar = nwb.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (mwbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean equals = str.equals(mwbVar.k());
                        mwb P0 = !equals ? nwb.P0(str2) : nwb.P0(str);
                        t7Var = bm3Var9.l0;
                        if (t7Var != null) {
                            int[] iArr = {(bm3Var9.l0.getIconView().getMeasuredWidth() / 2) + r3, (bm3Var9.l0.getIconView().getMeasuredHeight() / 2) + r3};
                            t7Var.getLocationInWindow(iArr);
                            int i4 = iArr[0];
                            int i5 = iArr[1];
                            dv7.e().k(dv7.y4, P0, Boolean.FALSE, iArr, -1, Boolean.valueOf(equals), null, null, null, Boolean.TRUE);
                        }
                        m41 b0 = m41.b0(bm3Var9);
                        lj3 lj3Var = new lj3(bm3Var9, b);
                        i = nwb.o;
                        if (i == 0) {
                            if (b0 != null) {
                                try {
                                    b0.J(R.raw.auto_night_off, i == 3 ? kh6.M0(2131753770, "AutoNightSystemModeOff") : kh6.M0(2131753775, "AutoNightModeOff"), kh6.M0(2131745159, "Settings"), 5000, false, lj3Var).j();
                                } catch (Exception e) {
                                    mf4.g(e, true);
                                }
                            }
                            nwb.o = 0;
                            nwb.w1();
                            nwb.A();
                            break;
                        }
                    }
                    str = string;
                    boolean equals2 = str.equals(mwbVar.k());
                    if (!equals2) {
                    }
                    t7Var = bm3Var9.l0;
                    if (t7Var != null) {
                    }
                    m41 b02 = m41.b0(bm3Var9);
                    lj3 lj3Var2 = new lj3(bm3Var9, b);
                    i = nwb.o;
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
                this.b.a4();
                break;
            case 20:
                this.b.t4();
                break;
            case 21:
                this.b.q5();
                break;
            case 22:
                bm3 bm3Var10 = this.b;
                ArrayList arrayList = bm3Var10.K2;
                bm3Var10.O2 = true;
                if (bm3Var10.E2 != null && !arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    while (i2 < arrayList.size()) {
                        arrayList2.add(ll7.a(((Long) arrayList.get(i2)).longValue(), 0L));
                        i2++;
                    }
                    bm3Var10.E2.r(bm3Var10, arrayList2, bm3Var10.D1.getFieldText(), false, bm3Var10.L2, bm3Var10.M2, bm3Var10.N2, null);
                    break;
                }
                break;
            case 23:
                bm3 bm3Var11 = this.b;
                ArrayList arrayList3 = bm3Var11.K2;
                bm3Var11.L2 = false;
                bm3Var11.O2 = false;
                if (bm3Var11.E2 != null && !arrayList3.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    while (i2 < arrayList3.size()) {
                        arrayList4.add(ll7.a(((Long) arrayList3.get(i2)).longValue(), 0L));
                        i2++;
                    }
                    bm3Var11.E2.r(bm3Var11, arrayList4, bm3Var11.D1.getFieldText(), false, bm3Var11.L2, bm3Var11.M2, bm3Var11.N2, null);
                    break;
                }
                break;
            case 24:
                bm3 bm3Var12 = this.b;
                bm3Var12.Y.r.requestFocus();
                bm.H3(bm3Var12.Y.r);
                break;
            case 25:
                this.b.presentFragment(new FiltersSetupActivity());
                break;
            case 26:
                this.b.U4(false, true);
                break;
            case 27:
                this.b.presentFragment(new at());
                break;
            case 28:
                bm3 bm3Var13 = this.b;
                ml7 messagesStorage = bm3Var13.getMessagesStorage();
                messagesStorage.a.b(new jj7(messagesStorage, (byte) 22));
                Toast.makeText(bm3Var13.getParentActivity(), kh6.M0(2131751609, null), 0).show();
                break;
            default:
                xi7 messagesController = this.b.getMessagesController();
                messagesController.w1.b();
                messagesController.x1.b();
                break;
        }
    }
}
