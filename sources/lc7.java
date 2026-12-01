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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lc7 implements Runnable {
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

    public /* synthetic */ lc7(rd4 rd4Var, boolean z, String str, boolean z2, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, kf4 kf4Var) {
        this.e = rd4Var;
        this.b = z;
        this.c = str;
        this.d = z2;
        this.f = inputFile;
        this.h = inputEncryptedFile;
        this.n = bArr;
        this.r = bArr2;
        this.s = kf4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kf4 kf4Var;
        kf4 kf4Var2;
        String str;
        TLRPC.TL_secureData tL_secureData;
        switch (this.a) {
            case 0:
                fg7 fg7Var = (fg7) this.e;
                e eVar = (e) this.f;
                x01 x01Var = (x01) this.h;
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
                    if (x01Var != null) {
                        x01Var.b();
                    }
                    if (!zArr[0]) {
                        String E1 = fg7Var.E1(user.restriction_reason);
                        if (!TextUtils.isEmpty(E1)) {
                            fg7.f5(E1, eVar);
                            break;
                        } else if (!user.bot_has_main_app) {
                            TL_bots.BotInfo botInfo = botInfoArr[0];
                            if (botInfo != null && (botInfo.menu_button instanceof TL_bots.TL_botMenuButton)) {
                                if (eVar.getParentLayout() instanceof ActionBarLayout) {
                                    eVar = ((ActionBarLayout) eVar.getParentLayout()).getSheetFragment();
                                }
                                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botInfoArr[0].menu_button;
                                gl.u1(eVar.getFragmentView());
                                int i = fg7Var.currentAccount;
                                long j = user.id;
                                z4d b = z4d.b(i, j, j, tL_botMenuButton.text, tL_botMenuButton.url, 2, 0, 0L, null, false, str2, user, 0, z, z2);
                                LaunchActivity launchActivity = LaunchActivity.H1;
                                if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().l(b) == null) {
                                    ix0 ix0Var = new ix0(eVar.getContext(), eVar.getResourceProvider());
                                    ix0Var.B(false);
                                    ix0Var.C0 = true;
                                    ix0Var.m0 = eVar.getParentActivity();
                                    ix0Var.x(eVar, b);
                                    ix0Var.show();
                                    break;
                                }
                            } else {
                                eVar.presentFragment(ov1.ga(user.id));
                                break;
                            }
                        } else {
                            long j2 = user.id;
                            if (eVar instanceof ov1) {
                                j2 = ((ov1) eVar).a();
                            } else if (eVar instanceof ProfileActivity) {
                                j2 = ((ProfileActivity) eVar).a();
                            }
                            if (eVar.getParentLayout() instanceof ActionBarLayout) {
                                eVar = ((ActionBarLayout) eVar.getParentLayout()).getSheetFragment();
                            }
                            gl.u1(eVar.getFragmentView());
                            z4d b2 = z4d.b(fg7Var.currentAccount, j2, user.id, null, null, 4, 0, 0L, null, false, str2, user, 0, z, z2);
                            LaunchActivity launchActivity2 = LaunchActivity.H1;
                            if (launchActivity2 == null || launchActivity2.O() == null || LaunchActivity.H1.O().l(b2) == null) {
                                ix0 ix0Var2 = new ix0(eVar.getContext(), eVar.getResourceProvider());
                                ix0Var2.B(true);
                                ix0Var2.C0 = false;
                                ix0Var2.m0 = eVar.getParentActivity();
                                ix0Var2.x(eVar, b2);
                                ix0Var2.show();
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                rd4 rd4Var = (rd4) this.e;
                boolean z3 = this.b;
                String str3 = (String) this.c;
                boolean z4 = this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) this.f;
                TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) this.h;
                byte[] bArr = (byte[]) this.n;
                byte[] bArr2 = (byte[]) this.r;
                kf4 kf4Var3 = (kf4) this.s;
                ud4 ud4Var = rd4Var.d;
                if (z3) {
                    ud4Var.n.remove(str3);
                } else {
                    ud4Var.h.remove(str3);
                }
                ud4 ud4Var2 = rd4Var.d;
                if (z4) {
                    int i2 = ud4Var2.s - 1;
                    ud4Var2.s = i2;
                    if (i2 < 1 && (kf4Var2 = (kf4) ud4Var2.f.poll()) != null) {
                        rd4Var.d.s++;
                        kf4Var2.c();
                    }
                } else {
                    int i3 = ud4Var2.r - 1;
                    ud4Var2.r = i3;
                    if (i3 < 1 && (kf4Var = (kf4) ud4Var2.e.poll()) != null) {
                        rd4Var.d.r++;
                        kf4Var.c();
                    }
                }
                rp5 rp5Var = rd4Var.d.F;
                if (rp5Var != null) {
                    Utilities.d.c(new ms0(rp5Var, rp5Var.a, str3, inputFile, inputEncryptedFile, bArr, bArr2, kf4Var3.t));
                    break;
                }
                break;
            case 2:
                qq7 qq7Var = (qq7) this.e;
                boolean z5 = this.b;
                boolean z6 = this.d;
                ah7 ah7Var = (ah7) this.f;
                String str4 = (String) this.c;
                z77 z77Var = (z77) this.h;
                CharacterStyle characterStyle = (CharacterStyle) this.n;
                t96 t96Var = (t96) this.r;
                ArrayList arrayList = (ArrayList) this.s;
                if (z5 && !z6) {
                    ah7Var.run();
                    y01.p(str4);
                    break;
                } else if (!qq7Var.c(z77Var, characterStyle)) {
                    qq7Var.f(t96Var, z77Var, arrayList, characterStyle, true);
                    break;
                }
                break;
            default:
                l58 l58Var = (l58) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                e48 e48Var = (e48) this.h;
                boolean z7 = this.b;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) this.n;
                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) this.r;
                boolean z8 = this.d;
                ArrayList arrayList2 = (ArrayList) this.c;
                b48 b48Var = (b48) this.s;
                String str5 = null;
                if (tL_error == null) {
                    if (!z7) {
                        if (z8) {
                            l58Var.K1(tL_secureRequiredType2);
                        }
                        l58Var.K1(tL_secureRequiredType);
                    } else if (tL_secureRequiredType != null) {
                        l58Var.K1(tL_secureRequiredType);
                    } else {
                        l58Var.K1(tL_secureRequiredType2);
                    }
                    if (l58Var.b == 8) {
                        k58 k58Var = (k58) l58Var.r1.remove(tL_secureRequiredType2);
                        if (k58Var != null) {
                            l58Var.d0.removeView(k58Var);
                            View childAt = l58Var.d0.getChildAt(r1.getChildCount() - 6);
                            if (childAt instanceof k58) {
                                ((k58) childAt).setNeedDivider(false);
                            }
                        }
                        l58Var.U1();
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
                                    TLRPC.TL_secureValue l1 = l58Var.l1(tL_secureRequiredType3, false);
                                    if (l1 != null) {
                                        TLRPC.TL_secureData tL_secureData2 = l1.data;
                                        str = tL_secureData2 != null ? l58.a1(tL_secureData2.data, l58Var.b1(tL_secureData2.secret, tL_secureData2.data_hash), l1.data.data_hash) : null;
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
                            l58Var.O1(tL_secureRequiredType2, null, null, tL_secureRequiredType, str, z7, arrayList2 != null ? arrayList2.size() : 0);
                        } else {
                            String str6 = str;
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = tL_secureRequiredType;
                            TLRPC.TL_secureValue l12 = l58Var.l1(tL_secureRequiredType2, false);
                            if (l12 != null && (tL_secureData = l12.data) != null) {
                                str5 = l58.a1(tL_secureData.data, l58Var.b1(tL_secureData.secret, tL_secureData.data_hash), l12.data.data_hash);
                            }
                            l58Var.O1(tL_secureRequiredType2, null, str5, tL_secureRequiredType4, str6, z7, arrayList2 != null ? arrayList2.size() : 0);
                        }
                    }
                    if (b48Var != null) {
                        b48Var.run();
                        break;
                    }
                } else {
                    if (e48Var != null) {
                        String str7 = tL_error.text;
                        e48Var.b.A1();
                    }
                    l58Var.P1(ue6.M0(R.string.AppName, null), tL_error.text);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ lc7(fg7 fg7Var, e eVar, x01 x01Var, boolean[] zArr, TLRPC.User user, String str, boolean z, boolean z2, TL_bots.BotInfo[] botInfoArr) {
        this.e = fg7Var;
        this.f = eVar;
        this.h = x01Var;
        this.n = zArr;
        this.r = user;
        this.c = str;
        this.b = z;
        this.d = z2;
        this.s = botInfoArr;
    }

    public /* synthetic */ lc7(qq7 qq7Var, boolean z, boolean z2, ah7 ah7Var, Activity activity, String str, z77 z77Var, CharacterStyle characterStyle, t96 t96Var, ArrayList arrayList) {
        this.e = qq7Var;
        this.b = z;
        this.d = z2;
        this.f = ah7Var;
        this.c = str;
        this.h = z77Var;
        this.n = characterStyle;
        this.r = t96Var;
        this.s = arrayList;
    }

    public /* synthetic */ lc7(l58 l58Var, TLRPC.TL_error tL_error, e48 e48Var, boolean z, TLRPC.TL_secureRequiredType tL_secureRequiredType, TLRPC.TL_secureRequiredType tL_secureRequiredType2, boolean z2, ArrayList arrayList, b48 b48Var) {
        this.e = l58Var;
        this.f = tL_error;
        this.h = e48Var;
        this.b = z;
        this.n = tL_secureRequiredType;
        this.r = tL_secureRequiredType2;
        this.d = z2;
        this.c = arrayList;
        this.s = b48Var;
    }
}
