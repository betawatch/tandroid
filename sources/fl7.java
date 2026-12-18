// default package

import android.app.Activity;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class fl7 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ fl7(hj4 hj4Var, boolean z, String str, boolean z2, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, dl4 dl4Var) {
        this.e = hj4Var;
        this.b = z;
        this.c = str;
        this.d = z2;
        this.f = inputFile;
        this.h = inputEncryptedFile;
        this.n = bArr;
        this.r = bArr2;
        this.s = dl4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dl4 dl4Var;
        dl4 dl4Var2;
        String str;
        TLRPC.TL_secureData tL_secureData;
        switch (this.a) {
            case 0:
                ep7 ep7Var = (ep7) this.e;
                e eVar = (e) this.f;
                k21 k21Var = (k21) this.h;
                boolean[] zArr = (boolean[]) this.n;
                TLRPC.User user = (TLRPC.User) this.r;
                String str2 = (String) this.c;
                boolean z = this.b;
                boolean z2 = this.d;
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.s;
                if (eVar == null) {
                    eVar = LaunchActivity.S();
                }
                if (eVar != null) {
                    if (k21Var != null) {
                        k21Var.b();
                    }
                    if (!zArr[0]) {
                        String E1 = ep7Var.E1(user.restriction_reason);
                        if (!TextUtils.isEmpty(E1)) {
                            ep7.g5(E1, eVar);
                            break;
                        } else if (!user.bot_has_main_app) {
                            TL_bots.BotInfo botInfo = botInfoArr[0];
                            if (botInfo != null && (botInfo.menu_button instanceof TL_bots.TL_botMenuButton)) {
                                if (eVar.getParentLayout() instanceof ActionBarLayout) {
                                    eVar = ((ActionBarLayout) eVar.getParentLayout()).getSheetFragment();
                                }
                                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botInfoArr[0].menu_button;
                                cm.w1(eVar.getFragmentView());
                                int i = ep7Var.currentAccount;
                                long j = user.id;
                                tkd b = tkd.b(i, j, j, tL_botMenuButton.text, tL_botMenuButton.url, 2, 0, 0L, null, false, str2, user, 0, z, z2);
                                LaunchActivity launchActivity = LaunchActivity.L1;
                                if (launchActivity == null || launchActivity.O() == null || LaunchActivity.L1.O().l(b) == null) {
                                    ty0 ty0Var = new ty0(eVar.getContext(), eVar.getResourceProvider());
                                    ty0Var.B(false);
                                    ty0Var.F0 = true;
                                    ty0Var.p0 = eVar.getParentActivity();
                                    ty0Var.x(eVar, b);
                                    ty0Var.show();
                                    break;
                                }
                            } else {
                                eVar.presentFragment(zw1.ka(user.id));
                                break;
                            }
                        } else {
                            long j2 = user.id;
                            if (eVar instanceof zw1) {
                                j2 = ((zw1) eVar).a();
                            } else if (eVar instanceof ProfileActivity) {
                                j2 = ((ProfileActivity) eVar).a();
                            }
                            if (eVar.getParentLayout() instanceof ActionBarLayout) {
                                eVar = ((ActionBarLayout) eVar.getParentLayout()).getSheetFragment();
                            }
                            cm.w1(eVar.getFragmentView());
                            tkd b2 = tkd.b(ep7Var.currentAccount, j2, user.id, null, null, 4, 0, 0L, null, false, str2, user, 0, z, z2);
                            LaunchActivity launchActivity2 = LaunchActivity.L1;
                            if (launchActivity2 == null || launchActivity2.O() == null || LaunchActivity.L1.O().l(b2) == null) {
                                ty0 ty0Var2 = new ty0(eVar.getContext(), eVar.getResourceProvider());
                                ty0Var2.B(true);
                                ty0Var2.F0 = false;
                                ty0Var2.p0 = eVar.getParentActivity();
                                ty0Var2.x(eVar, b2);
                                ty0Var2.show();
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                hj4 hj4Var = (hj4) this.e;
                boolean z3 = this.b;
                String str3 = (String) this.c;
                boolean z4 = this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) this.f;
                TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) this.h;
                byte[] bArr = (byte[]) this.n;
                byte[] bArr2 = (byte[]) this.r;
                dl4 dl4Var3 = (dl4) this.s;
                kj4 kj4Var = hj4Var.d;
                if (z3) {
                    kj4Var.n.remove(str3);
                } else {
                    kj4Var.h.remove(str3);
                }
                kj4 kj4Var2 = hj4Var.d;
                if (z4) {
                    int i2 = kj4Var2.s - 1;
                    kj4Var2.s = i2;
                    if (i2 < 1 && (dl4Var2 = (dl4) kj4Var2.f.poll()) != null) {
                        hj4Var.d.s++;
                        dl4Var2.c();
                    }
                } else {
                    int i3 = kj4Var2.r - 1;
                    kj4Var2.r = i3;
                    if (i3 < 1 && (dl4Var = (dl4) kj4Var2.e.poll()) != null) {
                        hj4Var.d.r++;
                        dl4Var.c();
                    }
                }
                zx5 zx5Var = hj4Var.d.I;
                if (zx5Var != null) {
                    Utilities.d.b(new xt0(zx5Var, zx5Var.a, str3, inputFile, inputEncryptedFile, bArr, bArr2, dl4Var3.t));
                    break;
                }
                break;
            case 2:
                e08 e08Var = (e08) this.e;
                boolean z5 = this.b;
                boolean z6 = this.d;
                ln7 ln7Var = (ln7) this.f;
                String str4 = (String) this.c;
                ug7 ug7Var = (ug7) this.h;
                CharacterStyle characterStyle = (CharacterStyle) this.n;
                mi6 mi6Var = (mi6) this.r;
                ArrayList arrayList = (ArrayList) this.s;
                if (z5 && !z6) {
                    ln7Var.run();
                    l21.p(str4);
                    break;
                } else if (!e08Var.c(ug7Var, characterStyle)) {
                    e08Var.f(mi6Var, ug7Var, arrayList, characterStyle, true);
                    break;
                }
                break;
            default:
                lg8 lg8Var = (lg8) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                bf8 bf8Var = (bf8) this.h;
                boolean z7 = this.b;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) this.n;
                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) this.r;
                boolean z8 = this.d;
                ArrayList arrayList2 = (ArrayList) this.c;
                ye8 ye8Var = (ye8) this.s;
                String str5 = null;
                if (tL_error == null) {
                    if (!z7) {
                        if (z8) {
                            lg8Var.S1(tL_secureRequiredType2);
                        }
                        lg8Var.S1(tL_secureRequiredType);
                    } else if (tL_secureRequiredType != null) {
                        lg8Var.S1(tL_secureRequiredType);
                    } else {
                        lg8Var.S1(tL_secureRequiredType2);
                    }
                    if (lg8Var.b == 8) {
                        kg8 kg8Var = (kg8) lg8Var.u1.remove(tL_secureRequiredType2);
                        if (kg8Var != null) {
                            lg8Var.g0.removeView(kg8Var);
                            View childAt = lg8Var.g0.getChildAt(r1.getChildCount() - 6);
                            if (childAt instanceof kg8) {
                                ((kg8) childAt).setNeedDivider(false);
                            }
                        }
                        lg8Var.c2();
                    } else {
                        if (tL_secureRequiredType == null || arrayList2 == null || arrayList2.size() <= 1) {
                            str = null;
                        } else {
                            int size = arrayList2.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 >= size) {
                                    str = null;
                                } else {
                                    TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) arrayList2.get(i4);
                                    TLRPC.TL_secureValue t1 = lg8Var.t1(tL_secureRequiredType3, false);
                                    if (t1 != null) {
                                        TLRPC.TL_secureData tL_secureData2 = t1.data;
                                        str = tL_secureData2 != null ? lg8.i1(tL_secureData2.data, lg8Var.j1(tL_secureData2.secret, tL_secureData2.data_hash), t1.data.data_hash) : null;
                                        tL_secureRequiredType = tL_secureRequiredType3;
                                    } else {
                                        i4++;
                                    }
                                }
                            }
                            if (tL_secureRequiredType == null) {
                                tL_secureRequiredType = (TLRPC.TL_secureRequiredType) arrayList2.get(0);
                            }
                        }
                        if (z8) {
                            lg8Var.W1(tL_secureRequiredType2, null, null, tL_secureRequiredType, str, z7, arrayList2 != null ? arrayList2.size() : 0);
                        } else {
                            String str6 = str;
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = tL_secureRequiredType;
                            TLRPC.TL_secureValue t12 = lg8Var.t1(tL_secureRequiredType2, false);
                            if (t12 != null && (tL_secureData = t12.data) != null) {
                                str5 = lg8.i1(tL_secureData.data, lg8Var.j1(tL_secureData.secret, tL_secureData.data_hash), t12.data.data_hash);
                            }
                            lg8Var.W1(tL_secureRequiredType2, null, str5, tL_secureRequiredType4, str6, z7, arrayList2 != null ? arrayList2.size() : 0);
                        }
                    }
                    if (ye8Var != null) {
                        ye8Var.run();
                        break;
                    }
                } else {
                    if (bf8Var != null) {
                        String str7 = tL_error.text;
                        bf8Var.b.I1();
                    }
                    lg8Var.X1(on6.M0(R.string.AppName, null), tL_error.text);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ fl7(ep7 ep7Var, e eVar, k21 k21Var, boolean[] zArr, TLRPC.User user, String str, boolean z, boolean z2, TL_bots.BotInfo[] botInfoArr) {
        this.e = ep7Var;
        this.f = eVar;
        this.h = k21Var;
        this.n = zArr;
        this.r = user;
        this.c = str;
        this.b = z;
        this.d = z2;
        this.s = botInfoArr;
    }

    public /* synthetic */ fl7(e08 e08Var, boolean z, boolean z2, ln7 ln7Var, Activity activity, String str, ug7 ug7Var, CharacterStyle characterStyle, mi6 mi6Var, ArrayList arrayList) {
        this.e = e08Var;
        this.b = z;
        this.d = z2;
        this.f = ln7Var;
        this.c = str;
        this.h = ug7Var;
        this.n = characterStyle;
        this.r = mi6Var;
        this.s = arrayList;
    }

    public /* synthetic */ fl7(lg8 lg8Var, TLRPC.TL_error tL_error, bf8 bf8Var, boolean z, TLRPC.TL_secureRequiredType tL_secureRequiredType, TLRPC.TL_secureRequiredType tL_secureRequiredType2, boolean z2, ArrayList arrayList, ye8 ye8Var) {
        this.e = lg8Var;
        this.f = tL_error;
        this.h = bf8Var;
        this.b = z;
        this.n = tL_secureRequiredType;
        this.r = tL_secureRequiredType2;
        this.d = z2;
        this.c = arrayList;
        this.s = ye8Var;
    }
}
