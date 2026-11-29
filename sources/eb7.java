// default package

import android.text.TextUtils;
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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eb7 implements Runnable {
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

    public /* synthetic */ eb7(xc4 xc4Var, boolean z, String str, boolean z2, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, qe4 qe4Var) {
        this.e = xc4Var;
        this.b = z;
        this.c = str;
        this.d = z2;
        this.f = inputFile;
        this.h = inputEncryptedFile;
        this.n = bArr;
        this.r = bArr2;
        this.s = qe4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qe4 qe4Var;
        qe4 qe4Var2;
        String str;
        TLRPC.TL_secureData tL_secureData;
        switch (this.a) {
            case 0:
                ye7 ye7Var = (ye7) this.e;
                e eVar = (e) this.f;
                l11 l11Var = (l11) this.h;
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
                    if (l11Var != null) {
                        l11Var.b();
                    }
                    if (!zArr[0]) {
                        String F1 = ye7Var.F1(user.restriction_reason);
                        if (!TextUtils.isEmpty(F1)) {
                            ye7.g5(F1, eVar);
                            break;
                        } else if (!user.bot_has_main_app) {
                            TL_bots.BotInfo botInfo = botInfoArr[0];
                            if (botInfo != null && (botInfo.menu_button instanceof TL_bots.TL_botMenuButton)) {
                                if (eVar.getParentLayout() instanceof ActionBarLayout) {
                                    eVar = ((ActionBarLayout) eVar.getParentLayout()).getSheetFragment();
                                }
                                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botInfoArr[0].menu_button;
                                hm.t1(eVar.getFragmentView());
                                int i = ye7Var.currentAccount;
                                long j = user.id;
                                n2d b = n2d.b(i, j, j, tL_botMenuButton.text, tL_botMenuButton.url, 2, 0, 0L, null, false, str2, user, 0, z, z2);
                                LaunchActivity launchActivity = LaunchActivity.H1;
                                if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().l(b) == null) {
                                    wx0 wx0Var = new wx0(eVar.getContext(), eVar.getResourceProvider());
                                    wx0Var.B(false);
                                    wx0Var.C0 = true;
                                    wx0Var.m0 = eVar.getParentActivity();
                                    wx0Var.x(eVar, b);
                                    wx0Var.show();
                                    break;
                                }
                            } else {
                                eVar.presentFragment(zv1.ha(user.id));
                                break;
                            }
                        } else {
                            long j2 = user.id;
                            if (eVar instanceof zv1) {
                                j2 = ((zv1) eVar).a();
                            } else if (eVar instanceof ProfileActivity) {
                                j2 = ((ProfileActivity) eVar).a();
                            }
                            if (eVar.getParentLayout() instanceof ActionBarLayout) {
                                eVar = ((ActionBarLayout) eVar.getParentLayout()).getSheetFragment();
                            }
                            hm.t1(eVar.getFragmentView());
                            n2d b2 = n2d.b(ye7Var.currentAccount, j2, user.id, null, null, 4, 0, 0L, null, false, str2, user, 0, z, z2);
                            LaunchActivity launchActivity2 = LaunchActivity.H1;
                            if (launchActivity2 == null || launchActivity2.O() == null || LaunchActivity.H1.O().l(b2) == null) {
                                wx0 wx0Var2 = new wx0(eVar.getContext(), eVar.getResourceProvider());
                                wx0Var2.B(true);
                                wx0Var2.C0 = false;
                                wx0Var2.m0 = eVar.getParentActivity();
                                wx0Var2.x(eVar, b2);
                                wx0Var2.show();
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                xc4 xc4Var = (xc4) this.e;
                boolean z3 = this.b;
                String str3 = (String) this.c;
                boolean z4 = this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) this.f;
                TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) this.h;
                byte[] bArr = (byte[]) this.n;
                byte[] bArr2 = (byte[]) this.r;
                qe4 qe4Var3 = (qe4) this.s;
                ad4 ad4Var = xc4Var.d;
                if (z3) {
                    ad4Var.n.remove(str3);
                } else {
                    ad4Var.h.remove(str3);
                }
                ad4 ad4Var2 = xc4Var.d;
                if (z4) {
                    int i2 = ad4Var2.s - 1;
                    ad4Var2.s = i2;
                    if (i2 < 1 && (qe4Var2 = (qe4) ad4Var2.f.poll()) != null) {
                        xc4Var.d.s++;
                        qe4Var2.c();
                    }
                } else {
                    int i3 = ad4Var2.r - 1;
                    ad4Var2.r = i3;
                    if (i3 < 1 && (qe4Var = (qe4) ad4Var2.e.poll()) != null) {
                        xc4Var.d.r++;
                        qe4Var.c();
                    }
                }
                mo5 mo5Var = xc4Var.d.F;
                if (mo5Var != null) {
                    Utilities.d.c(new bt0(mo5Var, mo5Var.a, str3, inputFile, inputEncryptedFile, bArr, bArr2, qe4Var3.t));
                    break;
                }
                break;
            default:
                j38 j38Var = (j38) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                d28 d28Var = (d28) this.h;
                boolean z5 = this.b;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) this.n;
                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) this.r;
                boolean z6 = this.d;
                ArrayList arrayList = (ArrayList) this.c;
                a28 a28Var = (a28) this.s;
                String str4 = null;
                if (tL_error == null) {
                    if (!z5) {
                        if (z6) {
                            j38Var.K1(tL_secureRequiredType2);
                        }
                        j38Var.K1(tL_secureRequiredType);
                    } else if (tL_secureRequiredType != null) {
                        j38Var.K1(tL_secureRequiredType);
                    } else {
                        j38Var.K1(tL_secureRequiredType2);
                    }
                    if (j38Var.b == 8) {
                        i38 i38Var = (i38) j38Var.r1.remove(tL_secureRequiredType2);
                        if (i38Var != null) {
                            j38Var.d0.removeView(i38Var);
                            View childAt = j38Var.d0.getChildAt(r1.getChildCount() - 6);
                            if (childAt instanceof i38) {
                                ((i38) childAt).setNeedDivider(false);
                            }
                        }
                        j38Var.U1();
                    } else {
                        if (tL_secureRequiredType == null || arrayList == null || arrayList.size() <= 1) {
                            str = null;
                        } else {
                            int size = arrayList.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 >= size) {
                                    str = null;
                                } else {
                                    TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) arrayList.get(i4);
                                    TLRPC.TL_secureValue l1 = j38Var.l1(tL_secureRequiredType3, false);
                                    if (l1 != null) {
                                        TLRPC.TL_secureData tL_secureData2 = l1.data;
                                        str = tL_secureData2 != null ? j38.a1(tL_secureData2.data, j38Var.b1(tL_secureData2.secret, tL_secureData2.data_hash), l1.data.data_hash) : null;
                                        tL_secureRequiredType = tL_secureRequiredType3;
                                    } else {
                                        i4++;
                                    }
                                }
                            }
                            if (tL_secureRequiredType == null) {
                                tL_secureRequiredType = (TLRPC.TL_secureRequiredType) arrayList.get(0);
                            }
                        }
                        if (z6) {
                            j38Var.O1(tL_secureRequiredType2, null, null, tL_secureRequiredType, str, z5, arrayList != null ? arrayList.size() : 0);
                        } else {
                            String str5 = str;
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = tL_secureRequiredType;
                            TLRPC.TL_secureValue l12 = j38Var.l1(tL_secureRequiredType2, false);
                            if (l12 != null && (tL_secureData = l12.data) != null) {
                                str4 = j38.a1(tL_secureData.data, j38Var.b1(tL_secureData.secret, tL_secureData.data_hash), l12.data.data_hash);
                            }
                            j38Var.O1(tL_secureRequiredType2, null, str4, tL_secureRequiredType4, str5, z5, arrayList != null ? arrayList.size() : 0);
                        }
                    }
                    if (a28Var != null) {
                        a28Var.run();
                        break;
                    }
                } else {
                    if (d28Var != null) {
                        String str6 = tL_error.text;
                        d28Var.b.A1();
                    }
                    j38Var.P1(nd6.M0(R.string.AppName, null), tL_error.text);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ eb7(ye7 ye7Var, e eVar, l11 l11Var, boolean[] zArr, TLRPC.User user, String str, boolean z, boolean z2, TL_bots.BotInfo[] botInfoArr) {
        this.e = ye7Var;
        this.f = eVar;
        this.h = l11Var;
        this.n = zArr;
        this.r = user;
        this.c = str;
        this.b = z;
        this.d = z2;
        this.s = botInfoArr;
    }

    public /* synthetic */ eb7(j38 j38Var, TLRPC.TL_error tL_error, d28 d28Var, boolean z, TLRPC.TL_secureRequiredType tL_secureRequiredType, TLRPC.TL_secureRequiredType tL_secureRequiredType2, boolean z2, ArrayList arrayList, a28 a28Var) {
        this.e = j38Var;
        this.f = tL_error;
        this.h = d28Var;
        this.b = z;
        this.n = tL_secureRequiredType;
        this.r = tL_secureRequiredType2;
        this.d = z2;
        this.c = arrayList;
        this.s = a28Var;
    }
}
