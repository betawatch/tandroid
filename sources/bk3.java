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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bk3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zm3 b;

    public /* synthetic */ bk3(zm3 zm3Var, byte b) {
        this.a = b;
        this.b = zm3Var;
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
                zm3 zm3Var = this.b;
                SharedPreferences g1 = gj7.g1();
                long j = g1.getLong("cache_hint_period", 604800000L);
                if (j <= 604800000) {
                    j = 2592000000L;
                }
                g1.edit().putLong("cache_hint_showafter", System.currentTimeMillis() + j).putLong("cache_hint_period", j).apply();
                zm3Var.y5();
                break;
            case 2:
                zm3 zm3Var2 = this.b;
                UndoView D3 = zm3Var2.D3();
                if (D3 != null) {
                    D3.l(0L, 15, null, new bk3(zm3Var2, (byte) 25));
                    break;
                }
                break;
            case 3:
                this.b.C4();
                break;
            case 4:
                zm3 zm3Var3 = this.b;
                zm3Var3.getClass();
                zm3Var3.presentFragment(new UserInfoActivity());
                break;
            case 5:
                this.b.e4();
                break;
            case 6:
                zm3 zm3Var4 = this.b;
                ai0 ai0Var = new ai0();
                ai0Var.a = true;
                zm3Var4.showAsSheet(new PrivacyControlActivity(11, false), ai0Var);
                break;
            case 7:
                zm3 zm3Var5 = this.b;
                zm3Var5.c5(false, true);
                if (zm3Var5.i0 != null) {
                    int i3 = 0;
                    while (true) {
                        ym3[] ym3VarArr = zm3Var5.i0;
                        if (i3 >= ym3VarArr.length) {
                            break;
                        } else {
                            if (ym3VarArr[i3].getVisibility() == 0) {
                                ym3 ym3Var = zm3Var5.i0[i3];
                                if (!ym3Var.d.K) {
                                    ym3Var.b(false);
                                }
                            }
                            i3++;
                        }
                    }
                }
                break;
            case 8:
                zm3 zm3Var6 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", zm3Var6.d3);
                zm3Var6.presentFragment(new tp2(bundle));
                break;
            case 9:
                this.b.presentFragment(new cof());
                break;
            case 10:
                this.b.presentFragment(new zja(null));
                break;
            case 11:
                zm3 zm3Var7 = this.b;
                if (!zm3Var7.e3.collapsed_in_dialogs) {
                    zm3Var7.getMessagesController().z5(zm3Var7.d3, true);
                    zm3Var7.finishFragment();
                    break;
                }
                break;
            case 12:
                zm3 zm3Var8 = this.b;
                if (zm3Var8.e3.collapsed_in_dialogs) {
                    zm3Var8.getMessagesController().z5(zm3Var8.d3, false);
                    zm3Var8.finishFragment();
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
                zm3 zm3Var9 = this.b;
                if (!zm3.I4) {
                    zm3.I4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (aje.Q0(string) == null || aje.Q0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (aje.Q0(string2) == null || !aje.Q0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    zie zieVar = aje.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (zieVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean equals = str.equals(zieVar.k());
                        zie Q0 = !equals ? aje.Q0(str2) : aje.Q0(str);
                        r7Var = zm3Var9.o0;
                        if (r7Var != null) {
                            int[] iArr = {(zm3Var9.o0.getIconView().getMeasuredWidth() / 2) + r3, (zm3Var9.o0.getIconView().getMeasuredHeight() / 2) + r3};
                            r7Var.getLocationInWindow(iArr);
                            int i4 = iArr[0];
                            int i5 = iArr[1];
                            yv7.e().k(yv7.C4, Q0, Boolean.FALSE, iArr, -1, Boolean.valueOf(equals), null, null, null, Boolean.TRUE);
                        }
                        u41 b0 = u41.b0(zm3Var9);
                        nk3 nk3Var = new nk3(zm3Var9, b);
                        i = aje.o;
                        if (i == 0) {
                            if (b0 != null) {
                                try {
                                    b0.J(R.raw.auto_night_off, i == 3 ? ki6.M0(2131753739, "AutoNightSystemModeOff") : ki6.M0(2131753744, "AutoNightModeOff"), ki6.M0(2131745051, "Settings"), 5000, false, nk3Var).j();
                                } catch (Exception e) {
                                    tg4.g(e, true);
                                }
                            }
                            aje.o = 0;
                            aje.v1();
                            aje.x();
                            break;
                        }
                    }
                    str = string;
                    boolean equals2 = str.equals(zieVar.k());
                    if (!equals2) {
                    }
                    r7Var = zm3Var9.o0;
                    if (r7Var != null) {
                    }
                    u41 b02 = u41.b0(zm3Var9);
                    nk3 nk3Var2 = new nk3(zm3Var9, b);
                    i = aje.o;
                    if (i == 0) {
                    }
                }
                break;
            case 16:
                this.b.presentFragment(new ContactsActivity(null));
                break;
            case 17:
                this.b.presentFragment(new za1(null));
                break;
            case 18:
                this.b.presentFragment(new jj5(new Bundle()));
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
                zm3 zm3Var10 = this.b;
                ArrayList arrayList = zm3Var10.N2;
                zm3Var10.R2 = true;
                if (zm3Var10.H2 != null && !arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    while (i2 < arrayList.size()) {
                        arrayList2.add(wl7.a(((Long) arrayList.get(i2)).longValue(), 0L));
                        i2++;
                    }
                    zm3Var10.H2.t(zm3Var10, arrayList2, zm3Var10.G1.getFieldText(), false, zm3Var10.O2, zm3Var10.P2, zm3Var10.Q2, null);
                    break;
                }
                break;
            case 23:
                zm3 zm3Var11 = this.b;
                ArrayList arrayList3 = zm3Var11.N2;
                zm3Var11.O2 = false;
                zm3Var11.R2 = false;
                if (zm3Var11.H2 != null && !arrayList3.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    while (i2 < arrayList3.size()) {
                        arrayList4.add(wl7.a(((Long) arrayList3.get(i2)).longValue(), 0L));
                        i2++;
                    }
                    zm3Var11.H2.t(zm3Var11, arrayList4, zm3Var11.G1.getFieldText(), false, zm3Var11.O2, zm3Var11.P2, zm3Var11.Q2, null);
                    break;
                }
                break;
            case 24:
                zm3 zm3Var12 = this.b;
                zm3Var12.b0.r.requestFocus();
                nm.J3(zm3Var12.b0.r);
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
                zm3 zm3Var13 = this.b;
                xl7 messagesStorage = zm3Var13.getMessagesStorage();
                messagesStorage.a.b(new lj7(messagesStorage, (byte) 23));
                Toast.makeText(zm3Var13.getParentActivity(), ki6.M0(2131751574, null), 0).show();
                break;
            default:
                gj7 messagesController = this.b.getMessagesController();
                messagesController.z1.b();
                messagesController.A1.b();
                break;
        }
    }
}
