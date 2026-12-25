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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class em7 implements Runnable {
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

    public /* synthetic */ em7(jk4 jk4Var, boolean z, String str, boolean z2, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, fm4 fm4Var) {
        this.e = jk4Var;
        this.b = z;
        this.c = str;
        this.d = z2;
        this.f = inputFile;
        this.h = inputEncryptedFile;
        this.n = bArr;
        this.r = bArr2;
        this.s = fm4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fm4 fm4Var;
        fm4 fm4Var2;
        String str;
        TLRPC.TL_secureData tL_secureData;
        switch (this.a) {
            case 0:
                cq7 cq7Var = (cq7) this.e;
                e eVar = (e) this.f;
                j31 j31Var = (j31) this.h;
                boolean[] zArr = (boolean[]) this.n;
                TLRPC.User user = (TLRPC.User) this.r;
                String str2 = (String) this.c;
                boolean z = this.b;
                boolean z2 = this.d;
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.s;
                if (eVar == null) {
                    eVar = LaunchActivity.T();
                }
                if (eVar != null) {
                    if (j31Var != null) {
                        j31Var.b();
                    }
                    if (!zArr[0]) {
                        String I1 = cq7Var.I1(user.restriction_reason);
                        if (!TextUtils.isEmpty(I1)) {
                            cq7.l5(I1, eVar);
                            break;
                        } else if (!user.bot_has_main_app) {
                            TL_bots.BotInfo botInfo = botInfoArr[0];
                            if (botInfo != null && (botInfo.menu_button instanceof TL_bots.TL_botMenuButton)) {
                                if (eVar.getParentLayout() instanceof ActionBarLayout) {
                                    eVar = ((ActionBarLayout) eVar.getParentLayout()).getSheetFragment();
                                }
                                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botInfoArr[0].menu_button;
                                cn.x1(eVar.getFragmentView());
                                int i = cq7Var.currentAccount;
                                long j = user.id;
                                amd b = amd.b(i, j, j, tL_botMenuButton.text, tL_botMenuButton.url, 2, 0, 0L, null, false, str2, user, 0, z, z2);
                                LaunchActivity launchActivity = LaunchActivity.N1;
                                if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().l(b) == null) {
                                    rz0 rz0Var = new rz0(eVar.getContext(), eVar.getResourceProvider());
                                    rz0Var.B(false);
                                    rz0Var.F0 = true;
                                    rz0Var.p0 = eVar.getParentActivity();
                                    rz0Var.x(eVar, b);
                                    rz0Var.show();
                                    break;
                                }
                            } else {
                                eVar.presentFragment(wx1.oa(user.id));
                                break;
                            }
                        } else {
                            long j2 = user.id;
                            if (eVar instanceof wx1) {
                                j2 = ((wx1) eVar).a();
                            } else if (eVar instanceof ProfileActivity) {
                                j2 = ((ProfileActivity) eVar).a();
                            }
                            if (eVar.getParentLayout() instanceof ActionBarLayout) {
                                eVar = ((ActionBarLayout) eVar.getParentLayout()).getSheetFragment();
                            }
                            cn.x1(eVar.getFragmentView());
                            amd b2 = amd.b(cq7Var.currentAccount, j2, user.id, null, null, 4, 0, 0L, null, false, str2, user, 0, z, z2);
                            LaunchActivity launchActivity2 = LaunchActivity.N1;
                            if (launchActivity2 == null || launchActivity2.P() == null || LaunchActivity.N1.P().l(b2) == null) {
                                rz0 rz0Var2 = new rz0(eVar.getContext(), eVar.getResourceProvider());
                                rz0Var2.B(true);
                                rz0Var2.F0 = false;
                                rz0Var2.p0 = eVar.getParentActivity();
                                rz0Var2.x(eVar, b2);
                                rz0Var2.show();
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                jk4 jk4Var = (jk4) this.e;
                boolean z3 = this.b;
                String str3 = (String) this.c;
                boolean z4 = this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) this.f;
                TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) this.h;
                byte[] bArr = (byte[]) this.n;
                byte[] bArr2 = (byte[]) this.r;
                fm4 fm4Var3 = (fm4) this.s;
                mk4 mk4Var = jk4Var.d;
                if (z3) {
                    mk4Var.n.remove(str3);
                } else {
                    mk4Var.h.remove(str3);
                }
                mk4 mk4Var2 = jk4Var.d;
                if (z4) {
                    int i2 = mk4Var2.s - 1;
                    mk4Var2.s = i2;
                    if (i2 < 1 && (fm4Var2 = (fm4) mk4Var2.f.poll()) != null) {
                        jk4Var.d.s++;
                        fm4Var2.c();
                    }
                } else {
                    int i3 = mk4Var2.r - 1;
                    mk4Var2.r = i3;
                    if (i3 < 1 && (fm4Var = (fm4) mk4Var2.e.poll()) != null) {
                        jk4Var.d.r++;
                        fm4Var.c();
                    }
                }
                cz5 cz5Var = jk4Var.d.I;
                if (cz5Var != null) {
                    Utilities.d.b(new wu0(cz5Var, cz5Var.a, str3, inputFile, inputEncryptedFile, bArr, bArr2, fm4Var3.t));
                    break;
                }
                break;
            case 2:
                d18 d18Var = (d18) this.e;
                boolean z5 = this.b;
                boolean z6 = this.d;
                gn7 gn7Var = (gn7) this.f;
                String str4 = (String) this.c;
                qh7 qh7Var = (qh7) this.h;
                CharacterStyle characterStyle = (CharacterStyle) this.n;
                tj6 tj6Var = (tj6) this.r;
                ArrayList arrayList = (ArrayList) this.s;
                if (z5 && !z6) {
                    gn7Var.run();
                    k31.p(str4);
                    break;
                } else if (!d18Var.c(qh7Var, characterStyle)) {
                    d18Var.f(tj6Var, qh7Var, arrayList, characterStyle, true);
                    break;
                }
                break;
            default:
                wg8 wg8Var = (wg8) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                pf8 pf8Var = (pf8) this.h;
                boolean z7 = this.b;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) this.n;
                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) this.r;
                boolean z8 = this.d;
                ArrayList arrayList2 = (ArrayList) this.c;
                mf8 mf8Var = (mf8) this.s;
                String str5 = null;
                if (tL_error == null) {
                    if (!z7) {
                        if (z8) {
                            wg8Var.S1(tL_secureRequiredType2);
                        }
                        wg8Var.S1(tL_secureRequiredType);
                    } else if (tL_secureRequiredType != null) {
                        wg8Var.S1(tL_secureRequiredType);
                    } else {
                        wg8Var.S1(tL_secureRequiredType2);
                    }
                    if (wg8Var.b == 8) {
                        vg8 vg8Var = (vg8) wg8Var.u1.remove(tL_secureRequiredType2);
                        if (vg8Var != null) {
                            wg8Var.g0.removeView(vg8Var);
                            View childAt = wg8Var.g0.getChildAt(r1.getChildCount() - 6);
                            if (childAt instanceof vg8) {
                                ((vg8) childAt).setNeedDivider(false);
                            }
                        }
                        wg8Var.c2();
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
                                    TLRPC.TL_secureValue t1 = wg8Var.t1(tL_secureRequiredType3, false);
                                    if (t1 != null) {
                                        TLRPC.TL_secureData tL_secureData2 = t1.data;
                                        str = tL_secureData2 != null ? wg8.i1(tL_secureData2.data, wg8Var.j1(tL_secureData2.secret, tL_secureData2.data_hash), t1.data.data_hash) : null;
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
                            wg8Var.W1(tL_secureRequiredType2, null, null, tL_secureRequiredType, str, z7, arrayList2 != null ? arrayList2.size() : 0);
                        } else {
                            String str6 = str;
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = tL_secureRequiredType;
                            TLRPC.TL_secureValue t12 = wg8Var.t1(tL_secureRequiredType2, false);
                            if (t12 != null && (tL_secureData = t12.data) != null) {
                                str5 = wg8.i1(tL_secureData.data, wg8Var.j1(tL_secureData.secret, tL_secureData.data_hash), t12.data.data_hash);
                            }
                            wg8Var.W1(tL_secureRequiredType2, null, str5, tL_secureRequiredType4, str6, z7, arrayList2 != null ? arrayList2.size() : 0);
                        }
                    }
                    if (mf8Var != null) {
                        mf8Var.run();
                        break;
                    }
                } else {
                    if (pf8Var != null) {
                        String str7 = tL_error.text;
                        pf8Var.b.I1();
                    }
                    wg8Var.X1(uo6.M0(R.string.AppName, null), tL_error.text);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ em7(cq7 cq7Var, e eVar, j31 j31Var, boolean[] zArr, TLRPC.User user, String str, boolean z, boolean z2, TL_bots.BotInfo[] botInfoArr) {
        this.e = cq7Var;
        this.f = eVar;
        this.h = j31Var;
        this.n = zArr;
        this.r = user;
        this.c = str;
        this.b = z;
        this.d = z2;
        this.s = botInfoArr;
    }

    public /* synthetic */ em7(d18 d18Var, boolean z, boolean z2, gn7 gn7Var, Activity activity, String str, qh7 qh7Var, CharacterStyle characterStyle, tj6 tj6Var, ArrayList arrayList) {
        this.e = d18Var;
        this.b = z;
        this.d = z2;
        this.f = gn7Var;
        this.c = str;
        this.h = qh7Var;
        this.n = characterStyle;
        this.r = tj6Var;
        this.s = arrayList;
    }

    public /* synthetic */ em7(wg8 wg8Var, TLRPC.TL_error tL_error, pf8 pf8Var, boolean z, TLRPC.TL_secureRequiredType tL_secureRequiredType, TLRPC.TL_secureRequiredType tL_secureRequiredType2, boolean z2, ArrayList arrayList, mf8 mf8Var) {
        this.e = wg8Var;
        this.f = tL_error;
        this.h = pf8Var;
        this.b = z;
        this.n = tL_secureRequiredType;
        this.r = tL_secureRequiredType2;
        this.d = z2;
        this.c = arrayList;
        this.s = mf8Var;
    }
}
