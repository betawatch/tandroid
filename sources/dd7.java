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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dd7 implements Runnable {
    public final /* synthetic */ byte a = 3;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ dd7(me4 me4Var, boolean z, String str, boolean z2, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, fg4 fg4Var) {
        this.e = me4Var;
        this.b = z;
        this.c = str;
        this.d = z2;
        this.f = inputFile;
        this.h = inputEncryptedFile;
        this.n = bArr;
        this.r = bArr2;
        this.s = fg4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fg4 fg4Var;
        fg4 fg4Var2;
        String str;
        TLRPC.TL_secureData tL_secureData;
        switch (this.a) {
            case 0:
                yg7 yg7Var = (yg7) this.e;
                e eVar = (e) this.f;
                j11 j11Var = (j11) this.h;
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
                    if (j11Var != null) {
                        j11Var.b();
                    }
                    if (!zArr[0]) {
                        String E1 = yg7Var.E1(user.restriction_reason);
                        if (!TextUtils.isEmpty(E1)) {
                            yg7.e5(E1, eVar);
                            break;
                        } else if (!user.bot_has_main_app) {
                            TL_bots.BotInfo botInfo = botInfoArr[0];
                            if (botInfo != null && (botInfo.menu_button instanceof TL_bots.TL_botMenuButton)) {
                                if (eVar.getParentLayout() instanceof ActionBarLayout) {
                                    eVar = ((ActionBarLayout) eVar.getParentLayout()).getSheetFragment();
                                }
                                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botInfoArr[0].menu_button;
                                ol.u1(eVar.getFragmentView());
                                int i = yg7Var.currentAccount;
                                long j = user.id;
                                w5d b = w5d.b(i, j, j, tL_botMenuButton.text, tL_botMenuButton.url, 2, 0, 0L, null, false, str2, user, 0, z, z2);
                                LaunchActivity launchActivity = LaunchActivity.H1;
                                if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().l(b) == null) {
                                    ux0 ux0Var = new ux0(eVar.getContext(), eVar.getResourceProvider());
                                    ux0Var.B(false);
                                    ux0Var.C0 = true;
                                    ux0Var.m0 = eVar.getParentActivity();
                                    ux0Var.x(eVar, b);
                                    ux0Var.show();
                                    break;
                                }
                            } else {
                                eVar.presentFragment(bw1.ga(user.id));
                                break;
                            }
                        } else {
                            long j2 = user.id;
                            if (eVar instanceof bw1) {
                                j2 = ((bw1) eVar).a();
                            } else if (eVar instanceof ProfileActivity) {
                                j2 = ((ProfileActivity) eVar).a();
                            }
                            if (eVar.getParentLayout() instanceof ActionBarLayout) {
                                eVar = ((ActionBarLayout) eVar.getParentLayout()).getSheetFragment();
                            }
                            ol.u1(eVar.getFragmentView());
                            w5d b2 = w5d.b(yg7Var.currentAccount, j2, user.id, null, null, 4, 0, 0L, null, false, str2, user, 0, z, z2);
                            LaunchActivity launchActivity2 = LaunchActivity.H1;
                            if (launchActivity2 == null || launchActivity2.O() == null || LaunchActivity.H1.O().l(b2) == null) {
                                ux0 ux0Var2 = new ux0(eVar.getContext(), eVar.getResourceProvider());
                                ux0Var2.B(true);
                                ux0Var2.C0 = false;
                                ux0Var2.m0 = eVar.getParentActivity();
                                ux0Var2.x(eVar, b2);
                                ux0Var2.show();
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                me4 me4Var = (me4) this.e;
                boolean z3 = this.b;
                String str3 = (String) this.c;
                boolean z4 = this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) this.f;
                TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) this.h;
                byte[] bArr = (byte[]) this.n;
                byte[] bArr2 = (byte[]) this.r;
                fg4 fg4Var3 = (fg4) this.s;
                pe4 pe4Var = me4Var.d;
                if (z3) {
                    pe4Var.n.remove(str3);
                } else {
                    pe4Var.h.remove(str3);
                }
                pe4 pe4Var2 = me4Var.d;
                if (z4) {
                    int i2 = pe4Var2.s - 1;
                    pe4Var2.s = i2;
                    if (i2 < 1 && (fg4Var2 = (fg4) pe4Var2.f.poll()) != null) {
                        me4Var.d.s++;
                        fg4Var2.c();
                    }
                } else {
                    int i3 = pe4Var2.r - 1;
                    pe4Var2.r = i3;
                    if (i3 < 1 && (fg4Var = (fg4) pe4Var2.e.poll()) != null) {
                        me4Var.d.r++;
                        fg4Var.c();
                    }
                }
                lq5 lq5Var = me4Var.d.F;
                if (lq5Var != null) {
                    Utilities.d.c(new ys0(lq5Var, lq5Var.a, str3, inputFile, inputEncryptedFile, bArr, bArr2, fg4Var3.t));
                    break;
                }
                break;
            case 2:
                fr7 fr7Var = (fr7) this.e;
                boolean z5 = this.b;
                boolean z6 = this.d;
                th7 th7Var = (th7) this.f;
                String str4 = (String) this.c;
                s87 s87Var = (s87) this.h;
                CharacterStyle characterStyle = (CharacterStyle) this.n;
                ma6 ma6Var = (ma6) this.r;
                ArrayList arrayList = (ArrayList) this.s;
                if (z5 && !z6) {
                    th7Var.run();
                    k11.p(str4);
                    break;
                } else if (!fr7Var.c(s87Var, characterStyle)) {
                    fr7Var.f(ma6Var, s87Var, arrayList, characterStyle, true);
                    break;
                }
                break;
            default:
                a68 a68Var = (a68) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                t48 t48Var = (t48) this.h;
                boolean z7 = this.b;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) this.n;
                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) this.r;
                boolean z8 = this.d;
                ArrayList arrayList2 = (ArrayList) this.c;
                q48 q48Var = (q48) this.s;
                String str5 = null;
                if (tL_error == null) {
                    if (!z7) {
                        if (z8) {
                            a68Var.K1(tL_secureRequiredType2);
                        }
                        a68Var.K1(tL_secureRequiredType);
                    } else if (tL_secureRequiredType != null) {
                        a68Var.K1(tL_secureRequiredType);
                    } else {
                        a68Var.K1(tL_secureRequiredType2);
                    }
                    if (a68Var.b == 8) {
                        z58 z58Var = (z58) a68Var.r1.remove(tL_secureRequiredType2);
                        if (z58Var != null) {
                            a68Var.d0.removeView(z58Var);
                            View childAt = a68Var.d0.getChildAt(r1.getChildCount() - 6);
                            if (childAt instanceof z58) {
                                ((z58) childAt).setNeedDivider(false);
                            }
                        }
                        a68Var.U1();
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
                                    TLRPC.TL_secureValue l1 = a68Var.l1(tL_secureRequiredType3, false);
                                    if (l1 != null) {
                                        TLRPC.TL_secureData tL_secureData2 = l1.data;
                                        str = tL_secureData2 != null ? a68.a1(tL_secureData2.data, a68Var.b1(tL_secureData2.secret, tL_secureData2.data_hash), l1.data.data_hash) : null;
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
                            a68Var.O1(tL_secureRequiredType2, null, null, tL_secureRequiredType, str, z7, arrayList2 != null ? arrayList2.size() : 0);
                        } else {
                            String str6 = str;
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = tL_secureRequiredType;
                            TLRPC.TL_secureValue l12 = a68Var.l1(tL_secureRequiredType2, false);
                            if (l12 != null && (tL_secureData = l12.data) != null) {
                                str5 = a68.a1(tL_secureData.data, a68Var.b1(tL_secureData.secret, tL_secureData.data_hash), l12.data.data_hash);
                            }
                            a68Var.O1(tL_secureRequiredType2, null, str5, tL_secureRequiredType4, str6, z7, arrayList2 != null ? arrayList2.size() : 0);
                        }
                    }
                    if (q48Var != null) {
                        q48Var.run();
                        break;
                    }
                } else {
                    if (t48Var != null) {
                        String str7 = tL_error.text;
                        t48Var.b.A1();
                    }
                    a68Var.P1(of6.M0(R.string.AppName, null), tL_error.text);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ dd7(yg7 yg7Var, e eVar, j11 j11Var, boolean[] zArr, TLRPC.User user, String str, boolean z, boolean z2, TL_bots.BotInfo[] botInfoArr) {
        this.e = yg7Var;
        this.f = eVar;
        this.h = j11Var;
        this.n = zArr;
        this.r = user;
        this.c = str;
        this.b = z;
        this.d = z2;
        this.s = botInfoArr;
    }

    public /* synthetic */ dd7(fr7 fr7Var, boolean z, boolean z2, th7 th7Var, Activity activity, String str, s87 s87Var, CharacterStyle characterStyle, ma6 ma6Var, ArrayList arrayList) {
        this.e = fr7Var;
        this.b = z;
        this.d = z2;
        this.f = th7Var;
        this.c = str;
        this.h = s87Var;
        this.n = characterStyle;
        this.r = ma6Var;
        this.s = arrayList;
    }

    public /* synthetic */ dd7(a68 a68Var, TLRPC.TL_error tL_error, t48 t48Var, boolean z, TLRPC.TL_secureRequiredType tL_secureRequiredType, TLRPC.TL_secureRequiredType tL_secureRequiredType2, boolean z2, ArrayList arrayList, q48 q48Var) {
        this.e = a68Var;
        this.f = tL_error;
        this.h = t48Var;
        this.b = z;
        this.n = tL_secureRequiredType;
        this.r = tL_secureRequiredType2;
        this.d = z2;
        this.c = arrayList;
        this.s = q48Var;
    }
}
