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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ed7 implements Runnable {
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

    public /* synthetic */ ed7(ne4 ne4Var, boolean z, String str, boolean z2, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, gg4 gg4Var) {
        this.e = ne4Var;
        this.b = z;
        this.c = str;
        this.d = z2;
        this.f = inputFile;
        this.h = inputEncryptedFile;
        this.n = bArr;
        this.r = bArr2;
        this.s = gg4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gg4 gg4Var;
        gg4 gg4Var2;
        String str;
        TLRPC.TL_secureData tL_secureData;
        switch (this.a) {
            case 0:
                zg7 zg7Var = (zg7) this.e;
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
                        String E1 = zg7Var.E1(user.restriction_reason);
                        if (!TextUtils.isEmpty(E1)) {
                            zg7.e5(E1, eVar);
                            break;
                        } else if (!user.bot_has_main_app) {
                            TL_bots.BotInfo botInfo = botInfoArr[0];
                            if (botInfo != null && (botInfo.menu_button instanceof TL_bots.TL_botMenuButton)) {
                                if (eVar.getParentLayout() instanceof ActionBarLayout) {
                                    eVar = ((ActionBarLayout) eVar.getParentLayout()).getSheetFragment();
                                }
                                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botInfoArr[0].menu_button;
                                ol.u1(eVar.getFragmentView());
                                int i = zg7Var.currentAccount;
                                long j = user.id;
                                x5d b = x5d.b(i, j, j, tL_botMenuButton.text, tL_botMenuButton.url, 2, 0, 0L, null, false, str2, user, 0, z, z2);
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
                            x5d b2 = x5d.b(zg7Var.currentAccount, j2, user.id, null, null, 4, 0, 0L, null, false, str2, user, 0, z, z2);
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
                ne4 ne4Var = (ne4) this.e;
                boolean z3 = this.b;
                String str3 = (String) this.c;
                boolean z4 = this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) this.f;
                TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) this.h;
                byte[] bArr = (byte[]) this.n;
                byte[] bArr2 = (byte[]) this.r;
                gg4 gg4Var3 = (gg4) this.s;
                qe4 qe4Var = ne4Var.d;
                if (z3) {
                    qe4Var.n.remove(str3);
                } else {
                    qe4Var.h.remove(str3);
                }
                qe4 qe4Var2 = ne4Var.d;
                if (z4) {
                    int i2 = qe4Var2.s - 1;
                    qe4Var2.s = i2;
                    if (i2 < 1 && (gg4Var2 = (gg4) qe4Var2.f.poll()) != null) {
                        ne4Var.d.s++;
                        gg4Var2.c();
                    }
                } else {
                    int i3 = qe4Var2.r - 1;
                    qe4Var2.r = i3;
                    if (i3 < 1 && (gg4Var = (gg4) qe4Var2.e.poll()) != null) {
                        ne4Var.d.r++;
                        gg4Var.c();
                    }
                }
                mq5 mq5Var = ne4Var.d.F;
                if (mq5Var != null) {
                    Utilities.d.c(new ys0(mq5Var, mq5Var.a, str3, inputFile, inputEncryptedFile, bArr, bArr2, gg4Var3.t));
                    break;
                }
                break;
            case 2:
                gr7 gr7Var = (gr7) this.e;
                boolean z5 = this.b;
                boolean z6 = this.d;
                uh7 uh7Var = (uh7) this.f;
                String str4 = (String) this.c;
                t87 t87Var = (t87) this.h;
                CharacterStyle characterStyle = (CharacterStyle) this.n;
                na6 na6Var = (na6) this.r;
                ArrayList arrayList = (ArrayList) this.s;
                if (z5 && !z6) {
                    uh7Var.run();
                    k11.p(str4);
                    break;
                } else if (!gr7Var.c(t87Var, characterStyle)) {
                    gr7Var.f(na6Var, t87Var, arrayList, characterStyle, true);
                    break;
                }
                break;
            default:
                b68 b68Var = (b68) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                u48 u48Var = (u48) this.h;
                boolean z7 = this.b;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) this.n;
                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) this.r;
                boolean z8 = this.d;
                ArrayList arrayList2 = (ArrayList) this.c;
                r48 r48Var = (r48) this.s;
                String str5 = null;
                if (tL_error == null) {
                    if (!z7) {
                        if (z8) {
                            b68Var.K1(tL_secureRequiredType2);
                        }
                        b68Var.K1(tL_secureRequiredType);
                    } else if (tL_secureRequiredType != null) {
                        b68Var.K1(tL_secureRequiredType);
                    } else {
                        b68Var.K1(tL_secureRequiredType2);
                    }
                    if (b68Var.b == 8) {
                        a68 a68Var = (a68) b68Var.r1.remove(tL_secureRequiredType2);
                        if (a68Var != null) {
                            b68Var.d0.removeView(a68Var);
                            View childAt = b68Var.d0.getChildAt(r1.getChildCount() - 6);
                            if (childAt instanceof a68) {
                                ((a68) childAt).setNeedDivider(false);
                            }
                        }
                        b68Var.U1();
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
                                    TLRPC.TL_secureValue l1 = b68Var.l1(tL_secureRequiredType3, false);
                                    if (l1 != null) {
                                        TLRPC.TL_secureData tL_secureData2 = l1.data;
                                        str = tL_secureData2 != null ? b68.a1(tL_secureData2.data, b68Var.b1(tL_secureData2.secret, tL_secureData2.data_hash), l1.data.data_hash) : null;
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
                            b68Var.O1(tL_secureRequiredType2, null, null, tL_secureRequiredType, str, z7, arrayList2 != null ? arrayList2.size() : 0);
                        } else {
                            String str6 = str;
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = tL_secureRequiredType;
                            TLRPC.TL_secureValue l12 = b68Var.l1(tL_secureRequiredType2, false);
                            if (l12 != null && (tL_secureData = l12.data) != null) {
                                str5 = b68.a1(tL_secureData.data, b68Var.b1(tL_secureData.secret, tL_secureData.data_hash), l12.data.data_hash);
                            }
                            b68Var.O1(tL_secureRequiredType2, null, str5, tL_secureRequiredType4, str6, z7, arrayList2 != null ? arrayList2.size() : 0);
                        }
                    }
                    if (r48Var != null) {
                        r48Var.run();
                        break;
                    }
                } else {
                    if (u48Var != null) {
                        String str7 = tL_error.text;
                        u48Var.b.A1();
                    }
                    b68Var.P1(pf6.M0(R.string.AppName, null), tL_error.text);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ed7(zg7 zg7Var, e eVar, j11 j11Var, boolean[] zArr, TLRPC.User user, String str, boolean z, boolean z2, TL_bots.BotInfo[] botInfoArr) {
        this.e = zg7Var;
        this.f = eVar;
        this.h = j11Var;
        this.n = zArr;
        this.r = user;
        this.c = str;
        this.b = z;
        this.d = z2;
        this.s = botInfoArr;
    }

    public /* synthetic */ ed7(gr7 gr7Var, boolean z, boolean z2, uh7 uh7Var, Activity activity, String str, t87 t87Var, CharacterStyle characterStyle, na6 na6Var, ArrayList arrayList) {
        this.e = gr7Var;
        this.b = z;
        this.d = z2;
        this.f = uh7Var;
        this.c = str;
        this.h = t87Var;
        this.n = characterStyle;
        this.r = na6Var;
        this.s = arrayList;
    }

    public /* synthetic */ ed7(b68 b68Var, TLRPC.TL_error tL_error, u48 u48Var, boolean z, TLRPC.TL_secureRequiredType tL_secureRequiredType, TLRPC.TL_secureRequiredType tL_secureRequiredType2, boolean z2, ArrayList arrayList, r48 r48Var) {
        this.e = b68Var;
        this.f = tL_error;
        this.h = u48Var;
        this.b = z;
        this.n = tL_secureRequiredType;
        this.r = tL_secureRequiredType2;
        this.d = z2;
        this.c = arrayList;
        this.s = r48Var;
    }
}
