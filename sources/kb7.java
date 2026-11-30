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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kb7 implements Runnable {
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

    public /* synthetic */ kb7(wc4 wc4Var, boolean z, String str, boolean z2, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, pe4 pe4Var) {
        this.e = wc4Var;
        this.b = z;
        this.c = str;
        this.d = z2;
        this.f = inputFile;
        this.h = inputEncryptedFile;
        this.n = bArr;
        this.r = bArr2;
        this.s = pe4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        pe4 pe4Var;
        pe4 pe4Var2;
        String str;
        TLRPC.TL_secureData tL_secureData;
        switch (this.a) {
            case 0:
                ef7 ef7Var = (ef7) this.e;
                e eVar = (e) this.f;
                m01 m01Var = (m01) this.h;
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
                    if (m01Var != null) {
                        m01Var.b();
                    }
                    if (!zArr[0]) {
                        String E1 = ef7Var.E1(user.restriction_reason);
                        if (!TextUtils.isEmpty(E1)) {
                            ef7.f5(E1, eVar);
                            break;
                        } else if (!user.bot_has_main_app) {
                            TL_bots.BotInfo botInfo = botInfoArr[0];
                            if (botInfo != null && (botInfo.menu_button instanceof TL_bots.TL_botMenuButton)) {
                                if (eVar.getParentLayout() instanceof ActionBarLayout) {
                                    eVar = ((ActionBarLayout) eVar.getParentLayout()).getSheetFragment();
                                }
                                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botInfoArr[0].menu_button;
                                hl.u1(eVar.getFragmentView());
                                int i = ef7Var.currentAccount;
                                long j = user.id;
                                u3d b = u3d.b(i, j, j, tL_botMenuButton.text, tL_botMenuButton.url, 2, 0, 0L, null, false, str2, user, 0, z, z2);
                                LaunchActivity launchActivity = LaunchActivity.H1;
                                if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().l(b) == null) {
                                    xw0 xw0Var = new xw0(eVar.getContext(), eVar.getResourceProvider());
                                    xw0Var.B(false);
                                    xw0Var.C0 = true;
                                    xw0Var.m0 = eVar.getParentActivity();
                                    xw0Var.x(eVar, b);
                                    xw0Var.show();
                                    break;
                                }
                            } else {
                                eVar.presentFragment(cv1.fa(user.id));
                                break;
                            }
                        } else {
                            long j2 = user.id;
                            if (eVar instanceof cv1) {
                                j2 = ((cv1) eVar).a();
                            } else if (eVar instanceof ProfileActivity) {
                                j2 = ((ProfileActivity) eVar).a();
                            }
                            if (eVar.getParentLayout() instanceof ActionBarLayout) {
                                eVar = ((ActionBarLayout) eVar.getParentLayout()).getSheetFragment();
                            }
                            hl.u1(eVar.getFragmentView());
                            u3d b2 = u3d.b(ef7Var.currentAccount, j2, user.id, null, null, 4, 0, 0L, null, false, str2, user, 0, z, z2);
                            LaunchActivity launchActivity2 = LaunchActivity.H1;
                            if (launchActivity2 == null || launchActivity2.O() == null || LaunchActivity.H1.O().l(b2) == null) {
                                xw0 xw0Var2 = new xw0(eVar.getContext(), eVar.getResourceProvider());
                                xw0Var2.B(true);
                                xw0Var2.C0 = false;
                                xw0Var2.m0 = eVar.getParentActivity();
                                xw0Var2.x(eVar, b2);
                                xw0Var2.show();
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                wc4 wc4Var = (wc4) this.e;
                boolean z3 = this.b;
                String str3 = (String) this.c;
                boolean z4 = this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) this.f;
                TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) this.h;
                byte[] bArr = (byte[]) this.n;
                byte[] bArr2 = (byte[]) this.r;
                pe4 pe4Var3 = (pe4) this.s;
                zc4 zc4Var = wc4Var.d;
                if (z3) {
                    zc4Var.n.remove(str3);
                } else {
                    zc4Var.h.remove(str3);
                }
                zc4 zc4Var2 = wc4Var.d;
                if (z4) {
                    int i2 = zc4Var2.s - 1;
                    zc4Var2.s = i2;
                    if (i2 < 1 && (pe4Var2 = (pe4) zc4Var2.f.poll()) != null) {
                        wc4Var.d.s++;
                        pe4Var2.c();
                    }
                } else {
                    int i3 = zc4Var2.r - 1;
                    zc4Var2.r = i3;
                    if (i3 < 1 && (pe4Var = (pe4) zc4Var2.e.poll()) != null) {
                        wc4Var.d.r++;
                        pe4Var.c();
                    }
                }
                vo5 vo5Var = wc4Var.d.F;
                if (vo5Var != null) {
                    Utilities.d.c(new as0(vo5Var, vo5Var.a, str3, inputFile, inputEncryptedFile, bArr, bArr2, pe4Var3.t));
                    break;
                }
                break;
            case 2:
                np7 np7Var = (np7) this.e;
                boolean z5 = this.b;
                boolean z6 = this.d;
                qf7 qf7Var = (qf7) this.f;
                String str4 = (String) this.c;
                a77 a77Var = (a77) this.h;
                CharacterStyle characterStyle = (CharacterStyle) this.n;
                v86 v86Var = (v86) this.r;
                ArrayList arrayList = (ArrayList) this.s;
                if (z5 && !z6) {
                    qf7Var.run();
                    n01.p(str4);
                    break;
                } else if (!np7Var.c(a77Var, characterStyle)) {
                    np7Var.f(v86Var, a77Var, arrayList, characterStyle, true);
                    break;
                }
                break;
            default:
                g48 g48Var = (g48) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                a38 a38Var = (a38) this.h;
                boolean z7 = this.b;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) this.n;
                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) this.r;
                boolean z8 = this.d;
                ArrayList arrayList2 = (ArrayList) this.c;
                x28 x28Var = (x28) this.s;
                String str5 = null;
                if (tL_error == null) {
                    if (!z7) {
                        if (z8) {
                            g48Var.J1(tL_secureRequiredType2);
                        }
                        g48Var.J1(tL_secureRequiredType);
                    } else if (tL_secureRequiredType != null) {
                        g48Var.J1(tL_secureRequiredType);
                    } else {
                        g48Var.J1(tL_secureRequiredType2);
                    }
                    if (g48Var.b == 8) {
                        f48 f48Var = (f48) g48Var.r1.remove(tL_secureRequiredType2);
                        if (f48Var != null) {
                            g48Var.d0.removeView(f48Var);
                            View childAt = g48Var.d0.getChildAt(r1.getChildCount() - 6);
                            if (childAt instanceof f48) {
                                ((f48) childAt).setNeedDivider(false);
                            }
                        }
                        g48Var.T1();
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
                                    TLRPC.TL_secureValue k1 = g48Var.k1(tL_secureRequiredType3, false);
                                    if (k1 != null) {
                                        TLRPC.TL_secureData tL_secureData2 = k1.data;
                                        str = tL_secureData2 != null ? g48.Z0(tL_secureData2.data, g48Var.a1(tL_secureData2.secret, tL_secureData2.data_hash), k1.data.data_hash) : null;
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
                            g48Var.N1(tL_secureRequiredType2, null, null, tL_secureRequiredType, str, z7, arrayList2 != null ? arrayList2.size() : 0);
                        } else {
                            String str6 = str;
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = tL_secureRequiredType;
                            TLRPC.TL_secureValue k12 = g48Var.k1(tL_secureRequiredType2, false);
                            if (k12 != null && (tL_secureData = k12.data) != null) {
                                str5 = g48.Z0(tL_secureData.data, g48Var.a1(tL_secureData.secret, tL_secureData.data_hash), k12.data.data_hash);
                            }
                            g48Var.N1(tL_secureRequiredType2, null, str5, tL_secureRequiredType4, str6, z7, arrayList2 != null ? arrayList2.size() : 0);
                        }
                    }
                    if (x28Var != null) {
                        x28Var.run();
                        break;
                    }
                } else {
                    if (a38Var != null) {
                        String str7 = tL_error.text;
                        a38Var.b.z1();
                    }
                    g48Var.O1(xd6.M0(R.string.AppName, null), tL_error.text);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ kb7(ef7 ef7Var, e eVar, m01 m01Var, boolean[] zArr, TLRPC.User user, String str, boolean z, boolean z2, TL_bots.BotInfo[] botInfoArr) {
        this.e = ef7Var;
        this.f = eVar;
        this.h = m01Var;
        this.n = zArr;
        this.r = user;
        this.c = str;
        this.b = z;
        this.d = z2;
        this.s = botInfoArr;
    }

    public /* synthetic */ kb7(np7 np7Var, boolean z, boolean z2, qf7 qf7Var, Activity activity, String str, a77 a77Var, CharacterStyle characterStyle, v86 v86Var, ArrayList arrayList) {
        this.e = np7Var;
        this.b = z;
        this.d = z2;
        this.f = qf7Var;
        this.c = str;
        this.h = a77Var;
        this.n = characterStyle;
        this.r = v86Var;
        this.s = arrayList;
    }

    public /* synthetic */ kb7(g48 g48Var, TLRPC.TL_error tL_error, a38 a38Var, boolean z, TLRPC.TL_secureRequiredType tL_secureRequiredType, TLRPC.TL_secureRequiredType tL_secureRequiredType2, boolean z2, ArrayList arrayList, x28 x28Var) {
        this.e = g48Var;
        this.f = tL_error;
        this.h = a38Var;
        this.b = z;
        this.n = tL_secureRequiredType;
        this.r = tL_secureRequiredType2;
        this.d = z2;
        this.c = arrayList;
        this.s = x28Var;
    }
}
