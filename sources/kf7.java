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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class kf7 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ kf7(rf4 rf4Var, boolean z, String str, boolean z2, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, lh4 lh4Var) {
        this.e = rf4Var;
        this.b = z;
        this.c = str;
        this.d = z2;
        this.f = inputFile;
        this.h = inputEncryptedFile;
        this.n = bArr;
        this.r = bArr2;
        this.s = lh4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lh4 lh4Var;
        lh4 lh4Var2;
        String str;
        TLRPC.TL_secureData tL_secureData;
        switch (this.a) {
            case 0:
                ij7 ij7Var = (ij7) this.e;
                e eVar = (e) this.f;
                u11 u11Var = (u11) this.h;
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
                    if (u11Var != null) {
                        u11Var.b();
                    }
                    if (!zArr[0]) {
                        String E1 = ij7Var.E1(user.restriction_reason);
                        if (!TextUtils.isEmpty(E1)) {
                            ij7.g5(E1, eVar);
                            break;
                        } else if (!user.bot_has_main_app) {
                            TL_bots.BotInfo botInfo = botInfoArr[0];
                            if (botInfo != null && (botInfo.menu_button instanceof TL_bots.TL_botMenuButton)) {
                                if (eVar.getParentLayout() instanceof ActionBarLayout) {
                                    eVar = ((ActionBarLayout) eVar.getParentLayout()).getSheetFragment();
                                }
                                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botInfoArr[0].menu_button;
                                bm.w1(eVar.getFragmentView());
                                int i = ij7Var.currentAccount;
                                long j = user.id;
                                z9d b = z9d.b(i, j, j, tL_botMenuButton.text, tL_botMenuButton.url, 2, 0, 0L, null, false, str2, user, 0, z, z2);
                                LaunchActivity launchActivity = LaunchActivity.I1;
                                if (launchActivity == null || launchActivity.O() == null || LaunchActivity.I1.O().l(b) == null) {
                                    fy0 fy0Var = new fy0(eVar.getContext(), eVar.getResourceProvider());
                                    fy0Var.B(false);
                                    fy0Var.C0 = true;
                                    fy0Var.m0 = eVar.getParentActivity();
                                    fy0Var.x(eVar, b);
                                    fy0Var.show();
                                    break;
                                }
                            } else {
                                eVar.presentFragment(gw1.da(user.id));
                                break;
                            }
                        } else {
                            long j2 = user.id;
                            if (eVar instanceof gw1) {
                                j2 = ((gw1) eVar).a();
                            } else if (eVar instanceof ProfileActivity) {
                                j2 = ((ProfileActivity) eVar).a();
                            }
                            if (eVar.getParentLayout() instanceof ActionBarLayout) {
                                eVar = ((ActionBarLayout) eVar.getParentLayout()).getSheetFragment();
                            }
                            bm.w1(eVar.getFragmentView());
                            z9d b2 = z9d.b(ij7Var.currentAccount, j2, user.id, null, null, 4, 0, 0L, null, false, str2, user, 0, z, z2);
                            LaunchActivity launchActivity2 = LaunchActivity.I1;
                            if (launchActivity2 == null || launchActivity2.O() == null || LaunchActivity.I1.O().l(b2) == null) {
                                fy0 fy0Var2 = new fy0(eVar.getContext(), eVar.getResourceProvider());
                                fy0Var2.B(true);
                                fy0Var2.C0 = false;
                                fy0Var2.m0 = eVar.getParentActivity();
                                fy0Var2.x(eVar, b2);
                                fy0Var2.show();
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                rf4 rf4Var = (rf4) this.e;
                boolean z3 = this.b;
                String str3 = (String) this.c;
                boolean z4 = this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) this.f;
                TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) this.h;
                byte[] bArr = (byte[]) this.n;
                byte[] bArr2 = (byte[]) this.r;
                lh4 lh4Var3 = (lh4) this.s;
                uf4 uf4Var = rf4Var.d;
                if (z3) {
                    uf4Var.n.remove(str3);
                } else {
                    uf4Var.h.remove(str3);
                }
                uf4 uf4Var2 = rf4Var.d;
                if (z4) {
                    int i2 = uf4Var2.s - 1;
                    uf4Var2.s = i2;
                    if (i2 < 1 && (lh4Var2 = (lh4) uf4Var2.f.poll()) != null) {
                        rf4Var.d.s++;
                        lh4Var2.c();
                    }
                } else {
                    int i3 = uf4Var2.r - 1;
                    uf4Var2.r = i3;
                    if (i3 < 1 && (lh4Var = (lh4) uf4Var2.e.poll()) != null) {
                        rf4Var.d.r++;
                        lh4Var.c();
                    }
                }
                zs5 zs5Var = rf4Var.d.F;
                if (zs5Var != null) {
                    Utilities.d.b(new jt0(zs5Var, zs5Var.a, str3, inputFile, inputEncryptedFile, bArr, bArr2, lh4Var3.t));
                    break;
                }
                break;
            case 2:
                yt7 yt7Var = (yt7) this.e;
                boolean z5 = this.b;
                boolean z6 = this.d;
                cj7 cj7Var = (cj7) this.f;
                String str4 = (String) this.c;
                xa7 xa7Var = (xa7) this.h;
                CharacterStyle characterStyle = (CharacterStyle) this.n;
                dd6 dd6Var = (dd6) this.r;
                ArrayList arrayList = (ArrayList) this.s;
                if (z5 && !z6) {
                    cj7Var.run();
                    v11.p(str4);
                    break;
                } else if (!yt7Var.c(xa7Var, characterStyle)) {
                    yt7Var.f(dd6Var, xa7Var, arrayList, characterStyle, true);
                    break;
                }
                break;
            default:
                o98 o98Var = (o98) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                g88 g88Var = (g88) this.h;
                boolean z7 = this.b;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) this.n;
                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) this.r;
                boolean z8 = this.d;
                ArrayList arrayList2 = (ArrayList) this.c;
                d88 d88Var = (d88) this.s;
                String str5 = null;
                if (tL_error == null) {
                    if (!z7) {
                        if (z8) {
                            o98Var.L1(tL_secureRequiredType2);
                        }
                        o98Var.L1(tL_secureRequiredType);
                    } else if (tL_secureRequiredType != null) {
                        o98Var.L1(tL_secureRequiredType);
                    } else {
                        o98Var.L1(tL_secureRequiredType2);
                    }
                    if (o98Var.b == 8) {
                        n98 n98Var = (n98) o98Var.r1.remove(tL_secureRequiredType2);
                        if (n98Var != null) {
                            o98Var.d0.removeView(n98Var);
                            View childAt = o98Var.d0.getChildAt(r1.getChildCount() - 6);
                            if (childAt instanceof n98) {
                                ((n98) childAt).setNeedDivider(false);
                            }
                        }
                        o98Var.V1();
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
                                    TLRPC.TL_secureValue m1 = o98Var.m1(tL_secureRequiredType3, false);
                                    if (m1 != null) {
                                        TLRPC.TL_secureData tL_secureData2 = m1.data;
                                        str = tL_secureData2 != null ? o98.b1(tL_secureData2.data, o98Var.c1(tL_secureData2.secret, tL_secureData2.data_hash), m1.data.data_hash) : null;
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
                            o98Var.P1(tL_secureRequiredType2, null, null, tL_secureRequiredType, str, z7, arrayList2 != null ? arrayList2.size() : 0);
                        } else {
                            String str6 = str;
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = tL_secureRequiredType;
                            TLRPC.TL_secureValue m12 = o98Var.m1(tL_secureRequiredType2, false);
                            if (m12 != null && (tL_secureData = m12.data) != null) {
                                str5 = o98.b1(tL_secureData.data, o98Var.c1(tL_secureData.secret, tL_secureData.data_hash), m12.data.data_hash);
                            }
                            o98Var.P1(tL_secureRequiredType2, null, str5, tL_secureRequiredType4, str6, z7, arrayList2 != null ? arrayList2.size() : 0);
                        }
                    }
                    if (d88Var != null) {
                        d88Var.run();
                        break;
                    }
                } else {
                    if (g88Var != null) {
                        String str7 = tL_error.text;
                        g88Var.b.B1();
                    }
                    o98Var.Q1(fi6.M0(R.string.AppName, null), tL_error.text);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ kf7(ij7 ij7Var, e eVar, u11 u11Var, boolean[] zArr, TLRPC.User user, String str, boolean z, boolean z2, TL_bots.BotInfo[] botInfoArr) {
        this.e = ij7Var;
        this.f = eVar;
        this.h = u11Var;
        this.n = zArr;
        this.r = user;
        this.c = str;
        this.b = z;
        this.d = z2;
        this.s = botInfoArr;
    }

    public /* synthetic */ kf7(yt7 yt7Var, boolean z, boolean z2, cj7 cj7Var, Activity activity, String str, xa7 xa7Var, CharacterStyle characterStyle, dd6 dd6Var, ArrayList arrayList) {
        this.e = yt7Var;
        this.b = z;
        this.d = z2;
        this.f = cj7Var;
        this.c = str;
        this.h = xa7Var;
        this.n = characterStyle;
        this.r = dd6Var;
        this.s = arrayList;
    }

    public /* synthetic */ kf7(o98 o98Var, TLRPC.TL_error tL_error, g88 g88Var, boolean z, TLRPC.TL_secureRequiredType tL_secureRequiredType, TLRPC.TL_secureRequiredType tL_secureRequiredType2, boolean z2, ArrayList arrayList, d88 d88Var) {
        this.e = o98Var;
        this.f = tL_error;
        this.h = g88Var;
        this.b = z;
        this.n = tL_secureRequiredType;
        this.r = tL_secureRequiredType2;
        this.d = z2;
        this.c = arrayList;
        this.s = d88Var;
    }
}
