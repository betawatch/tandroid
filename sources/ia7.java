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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ia7 implements Runnable {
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

    public /* synthetic */ ia7(qc4 qc4Var, boolean z, String str, boolean z2, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, je4 je4Var) {
        this.e = qc4Var;
        this.b = z;
        this.c = str;
        this.d = z2;
        this.f = inputFile;
        this.h = inputEncryptedFile;
        this.n = bArr;
        this.r = bArr2;
        this.s = je4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        je4 je4Var;
        je4 je4Var2;
        String str;
        TLRPC.TL_secureData tL_secureData;
        switch (this.a) {
            case 0:
                ce7 ce7Var = (ce7) this.e;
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
                        String E1 = ce7Var.E1(user.restriction_reason);
                        if (!TextUtils.isEmpty(E1)) {
                            ce7.f5(E1, eVar);
                            break;
                        } else if (!user.bot_has_main_app) {
                            TL_bots.BotInfo botInfo = botInfoArr[0];
                            if (botInfo != null && (botInfo.menu_button instanceof TL_bots.TL_botMenuButton)) {
                                if (eVar.getParentLayout() instanceof ActionBarLayout) {
                                    eVar = ((ActionBarLayout) eVar.getParentLayout()).getSheetFragment();
                                }
                                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botInfoArr[0].menu_button;
                                gl.u1(eVar.getFragmentView());
                                int i = ce7Var.currentAccount;
                                long j = user.id;
                                d2d b = d2d.b(i, j, j, tL_botMenuButton.text, tL_botMenuButton.url, 2, 0, 0L, null, false, str2, user, 0, z, z2);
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
                                eVar.presentFragment(cv1.ga(user.id));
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
                            gl.u1(eVar.getFragmentView());
                            d2d b2 = d2d.b(ce7Var.currentAccount, j2, user.id, null, null, 4, 0, 0L, null, false, str2, user, 0, z, z2);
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
                qc4 qc4Var = (qc4) this.e;
                boolean z3 = this.b;
                String str3 = (String) this.c;
                boolean z4 = this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) this.f;
                TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) this.h;
                byte[] bArr = (byte[]) this.n;
                byte[] bArr2 = (byte[]) this.r;
                je4 je4Var3 = (je4) this.s;
                tc4 tc4Var = qc4Var.d;
                if (z3) {
                    tc4Var.n.remove(str3);
                } else {
                    tc4Var.h.remove(str3);
                }
                tc4 tc4Var2 = qc4Var.d;
                if (z4) {
                    int i2 = tc4Var2.s - 1;
                    tc4Var2.s = i2;
                    if (i2 < 1 && (je4Var2 = (je4) tc4Var2.f.poll()) != null) {
                        qc4Var.d.s++;
                        je4Var2.c();
                    }
                } else {
                    int i3 = tc4Var2.r - 1;
                    tc4Var2.r = i3;
                    if (i3 < 1 && (je4Var = (je4) tc4Var2.e.poll()) != null) {
                        qc4Var.d.r++;
                        je4Var.c();
                    }
                }
                rn5 rn5Var = qc4Var.d.F;
                if (rn5Var != null) {
                    Utilities.d.c(new as0(rn5Var, rn5Var.a, str3, inputFile, inputEncryptedFile, bArr, bArr2, je4Var3.t));
                    break;
                }
                break;
            case 2:
                go7 go7Var = (go7) this.e;
                boolean z5 = this.b;
                boolean z6 = this.d;
                oe7 oe7Var = (oe7) this.f;
                String str4 = (String) this.c;
                y57 y57Var = (y57) this.h;
                CharacterStyle characterStyle = (CharacterStyle) this.n;
                s76 s76Var = (s76) this.r;
                ArrayList arrayList = (ArrayList) this.s;
                if (z5 && !z6) {
                    oe7Var.run();
                    n01.p(str4);
                    break;
                } else if (!go7Var.c(y57Var, characterStyle)) {
                    go7Var.f(s76Var, y57Var, arrayList, characterStyle, true);
                    break;
                }
                break;
            default:
                z28 z28Var = (z28) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                t18 t18Var = (t18) this.h;
                boolean z7 = this.b;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) this.n;
                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) this.r;
                boolean z8 = this.d;
                ArrayList arrayList2 = (ArrayList) this.c;
                q18 q18Var = (q18) this.s;
                String str5 = null;
                if (tL_error == null) {
                    if (!z7) {
                        if (z8) {
                            z28Var.J1(tL_secureRequiredType2);
                        }
                        z28Var.J1(tL_secureRequiredType);
                    } else if (tL_secureRequiredType != null) {
                        z28Var.J1(tL_secureRequiredType);
                    } else {
                        z28Var.J1(tL_secureRequiredType2);
                    }
                    if (z28Var.b == 8) {
                        y28 y28Var = (y28) z28Var.r1.remove(tL_secureRequiredType2);
                        if (y28Var != null) {
                            z28Var.d0.removeView(y28Var);
                            View childAt = z28Var.d0.getChildAt(r1.getChildCount() - 6);
                            if (childAt instanceof y28) {
                                ((y28) childAt).setNeedDivider(false);
                            }
                        }
                        z28Var.T1();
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
                                    TLRPC.TL_secureValue k1 = z28Var.k1(tL_secureRequiredType3, false);
                                    if (k1 != null) {
                                        TLRPC.TL_secureData tL_secureData2 = k1.data;
                                        str = tL_secureData2 != null ? z28.Z0(tL_secureData2.data, z28Var.a1(tL_secureData2.secret, tL_secureData2.data_hash), k1.data.data_hash) : null;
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
                            z28Var.N1(tL_secureRequiredType2, null, null, tL_secureRequiredType, str, z7, arrayList2 != null ? arrayList2.size() : 0);
                        } else {
                            String str6 = str;
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = tL_secureRequiredType;
                            TLRPC.TL_secureValue k12 = z28Var.k1(tL_secureRequiredType2, false);
                            if (k12 != null && (tL_secureData = k12.data) != null) {
                                str5 = z28.Z0(tL_secureData.data, z28Var.a1(tL_secureData.secret, tL_secureData.data_hash), k12.data.data_hash);
                            }
                            z28Var.N1(tL_secureRequiredType2, null, str5, tL_secureRequiredType4, str6, z7, arrayList2 != null ? arrayList2.size() : 0);
                        }
                    }
                    if (q18Var != null) {
                        q18Var.run();
                        break;
                    }
                } else {
                    if (t18Var != null) {
                        String str7 = tL_error.text;
                        t18Var.b.z1();
                    }
                    z28Var.O1(sc6.M0(R.string.AppName, null), tL_error.text);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ia7(ce7 ce7Var, e eVar, m01 m01Var, boolean[] zArr, TLRPC.User user, String str, boolean z, boolean z2, TL_bots.BotInfo[] botInfoArr) {
        this.e = ce7Var;
        this.f = eVar;
        this.h = m01Var;
        this.n = zArr;
        this.r = user;
        this.c = str;
        this.b = z;
        this.d = z2;
        this.s = botInfoArr;
    }

    public /* synthetic */ ia7(go7 go7Var, boolean z, boolean z2, oe7 oe7Var, Activity activity, String str, y57 y57Var, CharacterStyle characterStyle, s76 s76Var, ArrayList arrayList) {
        this.e = go7Var;
        this.b = z;
        this.d = z2;
        this.f = oe7Var;
        this.c = str;
        this.h = y57Var;
        this.n = characterStyle;
        this.r = s76Var;
        this.s = arrayList;
    }

    public /* synthetic */ ia7(z28 z28Var, TLRPC.TL_error tL_error, t18 t18Var, boolean z, TLRPC.TL_secureRequiredType tL_secureRequiredType, TLRPC.TL_secureRequiredType tL_secureRequiredType2, boolean z2, ArrayList arrayList, q18 q18Var) {
        this.e = z28Var;
        this.f = tL_error;
        this.h = t18Var;
        this.b = z;
        this.n = tL_secureRequiredType;
        this.r = tL_secureRequiredType2;
        this.d = z2;
        this.c = arrayList;
        this.s = q18Var;
    }
}
