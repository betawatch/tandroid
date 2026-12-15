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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class of7 implements Runnable {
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

    public /* synthetic */ of7(uf4 uf4Var, boolean z, String str, boolean z2, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, oh4 oh4Var) {
        this.e = uf4Var;
        this.b = z;
        this.c = str;
        this.d = z2;
        this.f = inputFile;
        this.h = inputEncryptedFile;
        this.n = bArr;
        this.r = bArr2;
        this.s = oh4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        oh4 oh4Var;
        oh4 oh4Var2;
        String str;
        TLRPC.TL_secureData tL_secureData;
        switch (this.a) {
            case 0:
                mj7 mj7Var = (mj7) this.e;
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
                        String E1 = mj7Var.E1(user.restriction_reason);
                        if (!TextUtils.isEmpty(E1)) {
                            mj7.g5(E1, eVar);
                            break;
                        } else if (!user.bot_has_main_app) {
                            TL_bots.BotInfo botInfo = botInfoArr[0];
                            if (botInfo != null && (botInfo.menu_button instanceof TL_bots.TL_botMenuButton)) {
                                if (eVar.getParentLayout() instanceof ActionBarLayout) {
                                    eVar = ((ActionBarLayout) eVar.getParentLayout()).getSheetFragment();
                                }
                                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botInfoArr[0].menu_button;
                                bm.w1(eVar.getFragmentView());
                                int i = mj7Var.currentAccount;
                                long j = user.id;
                                kad b = kad.b(i, j, j, tL_botMenuButton.text, tL_botMenuButton.url, 2, 0, 0L, null, false, str2, user, 0, z, z2);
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
                            kad b2 = kad.b(mj7Var.currentAccount, j2, user.id, null, null, 4, 0, 0L, null, false, str2, user, 0, z, z2);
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
                uf4 uf4Var = (uf4) this.e;
                boolean z3 = this.b;
                String str3 = (String) this.c;
                boolean z4 = this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) this.f;
                TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) this.h;
                byte[] bArr = (byte[]) this.n;
                byte[] bArr2 = (byte[]) this.r;
                oh4 oh4Var3 = (oh4) this.s;
                xf4 xf4Var = uf4Var.d;
                if (z3) {
                    xf4Var.n.remove(str3);
                } else {
                    xf4Var.h.remove(str3);
                }
                xf4 xf4Var2 = uf4Var.d;
                if (z4) {
                    int i2 = xf4Var2.s - 1;
                    xf4Var2.s = i2;
                    if (i2 < 1 && (oh4Var2 = (oh4) xf4Var2.f.poll()) != null) {
                        uf4Var.d.s++;
                        oh4Var2.c();
                    }
                } else {
                    int i3 = xf4Var2.r - 1;
                    xf4Var2.r = i3;
                    if (i3 < 1 && (oh4Var = (oh4) xf4Var2.e.poll()) != null) {
                        uf4Var.d.r++;
                        oh4Var.c();
                    }
                }
                ct5 ct5Var = uf4Var.d.F;
                if (ct5Var != null) {
                    Utilities.d.b(new jt0(ct5Var, ct5Var.a, str3, inputFile, inputEncryptedFile, bArr, bArr2, oh4Var3.t));
                    break;
                }
                break;
            case 2:
                cu7 cu7Var = (cu7) this.e;
                boolean z5 = this.b;
                boolean z6 = this.d;
                gj7 gj7Var = (gj7) this.f;
                String str4 = (String) this.c;
                bb7 bb7Var = (bb7) this.h;
                CharacterStyle characterStyle = (CharacterStyle) this.n;
                gd6 gd6Var = (gd6) this.r;
                ArrayList arrayList = (ArrayList) this.s;
                if (z5 && !z6) {
                    gj7Var.run();
                    v11.p(str4);
                    break;
                } else if (!cu7Var.c(bb7Var, characterStyle)) {
                    cu7Var.f(gd6Var, bb7Var, arrayList, characterStyle, true);
                    break;
                }
                break;
            default:
                s98 s98Var = (s98) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                k88 k88Var = (k88) this.h;
                boolean z7 = this.b;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) this.n;
                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) this.r;
                boolean z8 = this.d;
                ArrayList arrayList2 = (ArrayList) this.c;
                h88 h88Var = (h88) this.s;
                String str5 = null;
                if (tL_error == null) {
                    if (!z7) {
                        if (z8) {
                            s98Var.L1(tL_secureRequiredType2);
                        }
                        s98Var.L1(tL_secureRequiredType);
                    } else if (tL_secureRequiredType != null) {
                        s98Var.L1(tL_secureRequiredType);
                    } else {
                        s98Var.L1(tL_secureRequiredType2);
                    }
                    if (s98Var.b == 8) {
                        r98 r98Var = (r98) s98Var.r1.remove(tL_secureRequiredType2);
                        if (r98Var != null) {
                            s98Var.d0.removeView(r98Var);
                            View childAt = s98Var.d0.getChildAt(r1.getChildCount() - 6);
                            if (childAt instanceof r98) {
                                ((r98) childAt).setNeedDivider(false);
                            }
                        }
                        s98Var.V1();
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
                                    TLRPC.TL_secureValue m1 = s98Var.m1(tL_secureRequiredType3, false);
                                    if (m1 != null) {
                                        TLRPC.TL_secureData tL_secureData2 = m1.data;
                                        str = tL_secureData2 != null ? s98.b1(tL_secureData2.data, s98Var.c1(tL_secureData2.secret, tL_secureData2.data_hash), m1.data.data_hash) : null;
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
                            s98Var.P1(tL_secureRequiredType2, null, null, tL_secureRequiredType, str, z7, arrayList2 != null ? arrayList2.size() : 0);
                        } else {
                            String str6 = str;
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = tL_secureRequiredType;
                            TLRPC.TL_secureValue m12 = s98Var.m1(tL_secureRequiredType2, false);
                            if (m12 != null && (tL_secureData = m12.data) != null) {
                                str5 = s98.b1(tL_secureData.data, s98Var.c1(tL_secureData.secret, tL_secureData.data_hash), m12.data.data_hash);
                            }
                            s98Var.P1(tL_secureRequiredType2, null, str5, tL_secureRequiredType4, str6, z7, arrayList2 != null ? arrayList2.size() : 0);
                        }
                    }
                    if (h88Var != null) {
                        h88Var.run();
                        break;
                    }
                } else {
                    if (k88Var != null) {
                        String str7 = tL_error.text;
                        k88Var.b.B1();
                    }
                    s98Var.Q1(ii6.M0(R.string.AppName, null), tL_error.text);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ of7(mj7 mj7Var, e eVar, u11 u11Var, boolean[] zArr, TLRPC.User user, String str, boolean z, boolean z2, TL_bots.BotInfo[] botInfoArr) {
        this.e = mj7Var;
        this.f = eVar;
        this.h = u11Var;
        this.n = zArr;
        this.r = user;
        this.c = str;
        this.b = z;
        this.d = z2;
        this.s = botInfoArr;
    }

    public /* synthetic */ of7(cu7 cu7Var, boolean z, boolean z2, gj7 gj7Var, Activity activity, String str, bb7 bb7Var, CharacterStyle characterStyle, gd6 gd6Var, ArrayList arrayList) {
        this.e = cu7Var;
        this.b = z;
        this.d = z2;
        this.f = gj7Var;
        this.c = str;
        this.h = bb7Var;
        this.n = characterStyle;
        this.r = gd6Var;
        this.s = arrayList;
    }

    public /* synthetic */ of7(s98 s98Var, TLRPC.TL_error tL_error, k88 k88Var, boolean z, TLRPC.TL_secureRequiredType tL_secureRequiredType, TLRPC.TL_secureRequiredType tL_secureRequiredType2, boolean z2, ArrayList arrayList, h88 h88Var) {
        this.e = s98Var;
        this.f = tL_error;
        this.h = k88Var;
        this.b = z;
        this.n = tL_secureRequiredType;
        this.r = tL_secureRequiredType2;
        this.d = z2;
        this.c = arrayList;
        this.s = h88Var;
    }
}
