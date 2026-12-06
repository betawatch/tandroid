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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ud7 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ ud7(af4 af4Var, boolean z, String str, boolean z2, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, ug4 ug4Var) {
        this.e = af4Var;
        this.b = z;
        this.c = str;
        this.d = z2;
        this.f = inputFile;
        this.h = inputEncryptedFile;
        this.n = bArr;
        this.r = bArr2;
        this.s = ug4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ug4 ug4Var;
        ug4 ug4Var2;
        String str;
        TLRPC.TL_secureData tL_secureData;
        switch (this.a) {
            case 0:
                qh7 qh7Var = (qh7) this.e;
                e eVar = (e) this.f;
                p11 p11Var = (p11) this.h;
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
                    if (p11Var != null) {
                        p11Var.b();
                    }
                    if (!zArr[0]) {
                        String E1 = qh7Var.E1(user.restriction_reason);
                        if (!TextUtils.isEmpty(E1)) {
                            qh7.g5(E1, eVar);
                            break;
                        } else if (!user.bot_has_main_app) {
                            TL_bots.BotInfo botInfo = botInfoArr[0];
                            if (botInfo != null && (botInfo.menu_button instanceof TL_bots.TL_botMenuButton)) {
                                if (eVar.getParentLayout() instanceof ActionBarLayout) {
                                    eVar = ((ActionBarLayout) eVar.getParentLayout()).getSheetFragment();
                                }
                                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botInfoArr[0].menu_button;
                                ul.v1(eVar.getFragmentView());
                                int i = qh7Var.currentAccount;
                                long j = user.id;
                                t7d b = t7d.b(i, j, j, tL_botMenuButton.text, tL_botMenuButton.url, 2, 0, 0L, null, false, str2, user, 0, z, z2);
                                LaunchActivity launchActivity = LaunchActivity.H1;
                                if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().l(b) == null) {
                                    ay0 ay0Var = new ay0(eVar.getContext(), eVar.getResourceProvider());
                                    ay0Var.B(false);
                                    ay0Var.C0 = true;
                                    ay0Var.m0 = eVar.getParentActivity();
                                    ay0Var.x(eVar, b);
                                    ay0Var.show();
                                    break;
                                }
                            } else {
                                eVar.presentFragment(gw1.ga(user.id));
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
                            ul.v1(eVar.getFragmentView());
                            t7d b2 = t7d.b(qh7Var.currentAccount, j2, user.id, null, null, 4, 0, 0L, null, false, str2, user, 0, z, z2);
                            LaunchActivity launchActivity2 = LaunchActivity.H1;
                            if (launchActivity2 == null || launchActivity2.O() == null || LaunchActivity.H1.O().l(b2) == null) {
                                ay0 ay0Var2 = new ay0(eVar.getContext(), eVar.getResourceProvider());
                                ay0Var2.B(true);
                                ay0Var2.C0 = false;
                                ay0Var2.m0 = eVar.getParentActivity();
                                ay0Var2.x(eVar, b2);
                                ay0Var2.show();
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                af4 af4Var = (af4) this.e;
                boolean z3 = this.b;
                String str3 = (String) this.c;
                boolean z4 = this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) this.f;
                TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) this.h;
                byte[] bArr = (byte[]) this.n;
                byte[] bArr2 = (byte[]) this.r;
                ug4 ug4Var3 = (ug4) this.s;
                df4 df4Var = af4Var.d;
                if (z3) {
                    df4Var.n.remove(str3);
                } else {
                    df4Var.h.remove(str3);
                }
                df4 df4Var2 = af4Var.d;
                if (z4) {
                    int i2 = df4Var2.s - 1;
                    df4Var2.s = i2;
                    if (i2 < 1 && (ug4Var2 = (ug4) df4Var2.f.poll()) != null) {
                        af4Var.d.s++;
                        ug4Var2.c();
                    }
                } else {
                    int i3 = df4Var2.r - 1;
                    df4Var2.r = i3;
                    if (i3 < 1 && (ug4Var = (ug4) df4Var2.e.poll()) != null) {
                        af4Var.d.r++;
                        ug4Var.c();
                    }
                }
                br5 br5Var = af4Var.d.F;
                if (br5Var != null) {
                    Utilities.d.b(new et0(br5Var, br5Var.a, str3, inputFile, inputEncryptedFile, bArr, bArr2, ug4Var3.t));
                    break;
                }
                break;
            case 2:
                hs7 hs7Var = (hs7) this.e;
                boolean z5 = this.b;
                boolean z6 = this.d;
                ci7 ci7Var = (ci7) this.f;
                String str4 = (String) this.c;
                k97 k97Var = (k97) this.h;
                CharacterStyle characterStyle = (CharacterStyle) this.n;
                db6 db6Var = (db6) this.r;
                ArrayList arrayList = (ArrayList) this.s;
                if (z5 && !z6) {
                    ci7Var.run();
                    q11.p(str4);
                    break;
                } else if (!hs7Var.c(k97Var, characterStyle)) {
                    hs7Var.f(db6Var, k97Var, arrayList, characterStyle, true);
                    break;
                }
                break;
            default:
                r78 r78Var = (r78) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                l68 l68Var = (l68) this.h;
                boolean z7 = this.b;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) this.n;
                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) this.r;
                boolean z8 = this.d;
                ArrayList arrayList2 = (ArrayList) this.c;
                i68 i68Var = (i68) this.s;
                String str5 = null;
                if (tL_error == null) {
                    if (!z7) {
                        if (z8) {
                            r78Var.K1(tL_secureRequiredType2);
                        }
                        r78Var.K1(tL_secureRequiredType);
                    } else if (tL_secureRequiredType != null) {
                        r78Var.K1(tL_secureRequiredType);
                    } else {
                        r78Var.K1(tL_secureRequiredType2);
                    }
                    if (r78Var.b == 8) {
                        q78 q78Var = (q78) r78Var.r1.remove(tL_secureRequiredType2);
                        if (q78Var != null) {
                            r78Var.d0.removeView(q78Var);
                            View childAt = r78Var.d0.getChildAt(r1.getChildCount() - 6);
                            if (childAt instanceof q78) {
                                ((q78) childAt).setNeedDivider(false);
                            }
                        }
                        r78Var.U1();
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
                                    TLRPC.TL_secureValue l1 = r78Var.l1(tL_secureRequiredType3, false);
                                    if (l1 != null) {
                                        TLRPC.TL_secureData tL_secureData2 = l1.data;
                                        str = tL_secureData2 != null ? r78.a1(tL_secureData2.data, r78Var.b1(tL_secureData2.secret, tL_secureData2.data_hash), l1.data.data_hash) : null;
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
                            r78Var.O1(tL_secureRequiredType2, null, null, tL_secureRequiredType, str, z7, arrayList2 != null ? arrayList2.size() : 0);
                        } else {
                            String str6 = str;
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = tL_secureRequiredType;
                            TLRPC.TL_secureValue l12 = r78Var.l1(tL_secureRequiredType2, false);
                            if (l12 != null && (tL_secureData = l12.data) != null) {
                                str5 = r78.a1(tL_secureData.data, r78Var.b1(tL_secureData.secret, tL_secureData.data_hash), l12.data.data_hash);
                            }
                            r78Var.O1(tL_secureRequiredType2, null, str5, tL_secureRequiredType4, str6, z7, arrayList2 != null ? arrayList2.size() : 0);
                        }
                    }
                    if (i68Var != null) {
                        i68Var.run();
                        break;
                    }
                } else {
                    if (l68Var != null) {
                        String str7 = tL_error.text;
                        l68Var.b.A1();
                    }
                    r78Var.P1(fg6.M0(R.string.AppName, null), tL_error.text);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ud7(qh7 qh7Var, e eVar, p11 p11Var, boolean[] zArr, TLRPC.User user, String str, boolean z, boolean z2, TL_bots.BotInfo[] botInfoArr) {
        this.e = qh7Var;
        this.f = eVar;
        this.h = p11Var;
        this.n = zArr;
        this.r = user;
        this.c = str;
        this.b = z;
        this.d = z2;
        this.s = botInfoArr;
    }

    public /* synthetic */ ud7(hs7 hs7Var, boolean z, boolean z2, ci7 ci7Var, Activity activity, String str, k97 k97Var, CharacterStyle characterStyle, db6 db6Var, ArrayList arrayList) {
        this.e = hs7Var;
        this.b = z;
        this.d = z2;
        this.f = ci7Var;
        this.c = str;
        this.h = k97Var;
        this.n = characterStyle;
        this.r = db6Var;
        this.s = arrayList;
    }

    public /* synthetic */ ud7(r78 r78Var, TLRPC.TL_error tL_error, l68 l68Var, boolean z, TLRPC.TL_secureRequiredType tL_secureRequiredType, TLRPC.TL_secureRequiredType tL_secureRequiredType2, boolean z2, ArrayList arrayList, i68 i68Var) {
        this.e = r78Var;
        this.f = tL_error;
        this.h = l68Var;
        this.b = z;
        this.n = tL_secureRequiredType;
        this.r = tL_secureRequiredType2;
        this.d = z2;
        this.c = arrayList;
        this.s = i68Var;
    }
}
