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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ne7 implements Runnable {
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

    public /* synthetic */ ne7(df4 df4Var, boolean z, String str, boolean z2, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, xg4 xg4Var) {
        this.e = df4Var;
        this.b = z;
        this.c = str;
        this.d = z2;
        this.f = inputFile;
        this.h = inputEncryptedFile;
        this.n = bArr;
        this.r = bArr2;
        this.s = xg4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xg4 xg4Var;
        xg4 xg4Var2;
        String str;
        TLRPC.TL_secureData tL_secureData;
        switch (this.a) {
            case 0:
                li7 li7Var = (li7) this.e;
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
                        String E1 = li7Var.E1(user.restriction_reason);
                        if (!TextUtils.isEmpty(E1)) {
                            li7.g5(E1, eVar);
                            break;
                        } else if (!user.bot_has_main_app) {
                            TL_bots.BotInfo botInfo = botInfoArr[0];
                            if (botInfo != null && (botInfo.menu_button instanceof TL_bots.TL_botMenuButton)) {
                                if (eVar.getParentLayout() instanceof ActionBarLayout) {
                                    eVar = ((ActionBarLayout) eVar.getParentLayout()).getSheetFragment();
                                }
                                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botInfoArr[0].menu_button;
                                am.w1(eVar.getFragmentView());
                                int i = li7Var.currentAccount;
                                long j = user.id;
                                e8d b = e8d.b(i, j, j, tL_botMenuButton.text, tL_botMenuButton.url, 2, 0, 0L, null, false, str2, user, 0, z, z2);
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
                                eVar.presentFragment(hw1.ha(user.id));
                                break;
                            }
                        } else {
                            long j2 = user.id;
                            if (eVar instanceof hw1) {
                                j2 = ((hw1) eVar).a();
                            } else if (eVar instanceof ProfileActivity) {
                                j2 = ((ProfileActivity) eVar).a();
                            }
                            if (eVar.getParentLayout() instanceof ActionBarLayout) {
                                eVar = ((ActionBarLayout) eVar.getParentLayout()).getSheetFragment();
                            }
                            am.w1(eVar.getFragmentView());
                            e8d b2 = e8d.b(li7Var.currentAccount, j2, user.id, null, null, 4, 0, 0L, null, false, str2, user, 0, z, z2);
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
                df4 df4Var = (df4) this.e;
                boolean z3 = this.b;
                String str3 = (String) this.c;
                boolean z4 = this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) this.f;
                TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) this.h;
                byte[] bArr = (byte[]) this.n;
                byte[] bArr2 = (byte[]) this.r;
                xg4 xg4Var3 = (xg4) this.s;
                gf4 gf4Var = df4Var.d;
                if (z3) {
                    gf4Var.n.remove(str3);
                } else {
                    gf4Var.h.remove(str3);
                }
                gf4 gf4Var2 = df4Var.d;
                if (z4) {
                    int i2 = gf4Var2.s - 1;
                    gf4Var2.s = i2;
                    if (i2 < 1 && (xg4Var2 = (xg4) gf4Var2.f.poll()) != null) {
                        df4Var.d.s++;
                        xg4Var2.c();
                    }
                } else {
                    int i3 = gf4Var2.r - 1;
                    gf4Var2.r = i3;
                    if (i3 < 1 && (xg4Var = (xg4) gf4Var2.e.poll()) != null) {
                        df4Var.d.r++;
                        xg4Var.c();
                    }
                }
                es5 es5Var = df4Var.d.F;
                if (es5Var != null) {
                    Utilities.d.b(new jt0(es5Var, es5Var.a, str3, inputFile, inputEncryptedFile, bArr, bArr2, xg4Var3.t));
                    break;
                }
                break;
            case 2:
                bt7 bt7Var = (bt7) this.e;
                boolean z5 = this.b;
                boolean z6 = this.d;
                fi7 fi7Var = (fi7) this.f;
                String str4 = (String) this.c;
                ca7 ca7Var = (ca7) this.h;
                CharacterStyle characterStyle = (CharacterStyle) this.n;
                hc6 hc6Var = (hc6) this.r;
                ArrayList arrayList = (ArrayList) this.s;
                if (z5 && !z6) {
                    fi7Var.run();
                    v11.p(str4);
                    break;
                } else if (!bt7Var.c(ca7Var, characterStyle)) {
                    bt7Var.f(hc6Var, ca7Var, arrayList, characterStyle, true);
                    break;
                }
                break;
            default:
                m88 m88Var = (m88) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                f78 f78Var = (f78) this.h;
                boolean z7 = this.b;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) this.n;
                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) this.r;
                boolean z8 = this.d;
                ArrayList arrayList2 = (ArrayList) this.c;
                c78 c78Var = (c78) this.s;
                String str5 = null;
                if (tL_error == null) {
                    if (!z7) {
                        if (z8) {
                            m88Var.L1(tL_secureRequiredType2);
                        }
                        m88Var.L1(tL_secureRequiredType);
                    } else if (tL_secureRequiredType != null) {
                        m88Var.L1(tL_secureRequiredType);
                    } else {
                        m88Var.L1(tL_secureRequiredType2);
                    }
                    if (m88Var.b == 8) {
                        l88 l88Var = (l88) m88Var.r1.remove(tL_secureRequiredType2);
                        if (l88Var != null) {
                            m88Var.d0.removeView(l88Var);
                            View childAt = m88Var.d0.getChildAt(r1.getChildCount() - 6);
                            if (childAt instanceof l88) {
                                ((l88) childAt).setNeedDivider(false);
                            }
                        }
                        m88Var.V1();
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
                                    TLRPC.TL_secureValue m1 = m88Var.m1(tL_secureRequiredType3, false);
                                    if (m1 != null) {
                                        TLRPC.TL_secureData tL_secureData2 = m1.data;
                                        str = tL_secureData2 != null ? m88.b1(tL_secureData2.data, m88Var.c1(tL_secureData2.secret, tL_secureData2.data_hash), m1.data.data_hash) : null;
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
                            m88Var.P1(tL_secureRequiredType2, null, null, tL_secureRequiredType, str, z7, arrayList2 != null ? arrayList2.size() : 0);
                        } else {
                            String str6 = str;
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = tL_secureRequiredType;
                            TLRPC.TL_secureValue m12 = m88Var.m1(tL_secureRequiredType2, false);
                            if (m12 != null && (tL_secureData = m12.data) != null) {
                                str5 = m88.b1(tL_secureData.data, m88Var.c1(tL_secureData.secret, tL_secureData.data_hash), m12.data.data_hash);
                            }
                            m88Var.P1(tL_secureRequiredType2, null, str5, tL_secureRequiredType4, str6, z7, arrayList2 != null ? arrayList2.size() : 0);
                        }
                    }
                    if (c78Var != null) {
                        c78Var.run();
                        break;
                    }
                } else {
                    if (f78Var != null) {
                        String str7 = tL_error.text;
                        f78Var.b.B1();
                    }
                    m88Var.Q1(jh6.M0(R.string.AppName, null), tL_error.text);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ne7(li7 li7Var, e eVar, u11 u11Var, boolean[] zArr, TLRPC.User user, String str, boolean z, boolean z2, TL_bots.BotInfo[] botInfoArr) {
        this.e = li7Var;
        this.f = eVar;
        this.h = u11Var;
        this.n = zArr;
        this.r = user;
        this.c = str;
        this.b = z;
        this.d = z2;
        this.s = botInfoArr;
    }

    public /* synthetic */ ne7(bt7 bt7Var, boolean z, boolean z2, fi7 fi7Var, Activity activity, String str, ca7 ca7Var, CharacterStyle characterStyle, hc6 hc6Var, ArrayList arrayList) {
        this.e = bt7Var;
        this.b = z;
        this.d = z2;
        this.f = fi7Var;
        this.c = str;
        this.h = ca7Var;
        this.n = characterStyle;
        this.r = hc6Var;
        this.s = arrayList;
    }

    public /* synthetic */ ne7(m88 m88Var, TLRPC.TL_error tL_error, f78 f78Var, boolean z, TLRPC.TL_secureRequiredType tL_secureRequiredType, TLRPC.TL_secureRequiredType tL_secureRequiredType2, boolean z2, ArrayList arrayList, c78 c78Var) {
        this.e = m88Var;
        this.f = tL_error;
        this.h = f78Var;
        this.b = z;
        this.n = tL_secureRequiredType;
        this.r = tL_secureRequiredType2;
        this.d = z2;
        this.c = arrayList;
        this.s = c78Var;
    }
}
