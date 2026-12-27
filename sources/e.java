// default package

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PrivacySettingsActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ e(int i, org.telegram.ui.ActionBar.e eVar, e31 e31Var, df dfVar) {
        this.a = (byte) 6;
        this.d = i;
        this.b = eVar;
        this.c = e31Var;
        this.e = dfVar;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        byte b;
        byte b2 = this.a;
        byte b3 = 1;
        int i = this.d;
        byte b4 = 0;
        Object obj3 = this.e;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b2) {
            case 0:
                a1 a1Var = (a1) obj5;
                j4b j4bVar = (j4b) obj4;
                n2d n2dVar = (n2d) obj3;
                ckc ckcVar = (ckc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                FrameLayout frameLayout = a1Var.C2;
                a1Var.V2 = -1;
                a1Var.W2 = false;
                if (tL_error != null) {
                    if (!"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text) && !"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text)) {
                        g09.v(frameLayout, a1Var.K0, tL_error, false);
                        j4bVar.i(null);
                        a1Var.F2 = true;
                        a1Var.G2 = false;
                        a1Var.p1(true);
                        break;
                    } else {
                        new w51(frameLayout, a1Var.K0).I(R.raw.star_premium_2, oo6.M0(2131754986, null), an.X2(oo6.M0(2131754987, null))).j();
                        a1Var.G2 = true;
                        a1Var.p1(true);
                        break;
                    }
                } else if (ckcVar == null) {
                    j4bVar.i(null);
                    a1Var.F2 = true;
                    a1Var.G2 = false;
                    a1Var.p1(true);
                    break;
                } else {
                    j4bVar.i(null);
                    a1Var.G2 = false;
                    a1Var.p1(true);
                    a1Var.X2[i] = n2dVar;
                    if (i == 0) {
                        a1Var.T1 = false;
                        a1Var.U1 = hh7.i0(ckcVar.result_text, false);
                    } else if (i == 1) {
                        a1Var.W1 = false;
                        a1Var.X1 = hh7.i0(ckcVar.result_text, false);
                    } else if (i == 2) {
                        a1Var.Z1 = false;
                        TLRPC.TL_textWithEntities tL_textWithEntities = ckcVar.diff_text;
                        if (tL_textWithEntities != null) {
                            a1Var.a2 = hh7.i0(tL_textWithEntities, false);
                            a1Var.c2 = hh7.i0(ckcVar.result_text, false);
                        } else {
                            CharSequence i0 = hh7.i0(ckcVar.result_text, false);
                            a1Var.c2 = i0;
                            a1Var.a2 = i0;
                        }
                    }
                    a1Var.P2.O(true);
                    break;
                }
                break;
            case 1:
                a1 a1Var2 = (a1) obj5;
                j4b j4bVar2 = (j4b) obj4;
                o2d o2dVar = (o2d) obj3;
                dkc dkcVar = (dkc) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                FrameLayout frameLayout2 = a1Var2.C2;
                a1Var2.V2 = -1;
                a1Var2.W2 = false;
                if (tL_error2 != null) {
                    if (!"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error2.text) && !"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error2.text)) {
                        g09.v(frameLayout2, a1Var2.K0, tL_error2, false);
                        j4bVar2.i(null);
                        a1Var2.F2 = true;
                        a1Var2.G2 = false;
                        a1Var2.p1(true);
                        break;
                    } else {
                        new w51(frameLayout2, a1Var2.K0).I(R.raw.star_premium_2, oo6.M0(2131754986, null), an.X2(oo6.M0(2131754987, null))).j();
                        a1Var2.G2 = true;
                        a1Var2.p1(true);
                        break;
                    }
                } else if (dkcVar == null) {
                    j4bVar2.i(null);
                    a1Var2.F2 = true;
                    a1Var2.G2 = false;
                    a1Var2.p1(true);
                    break;
                } else {
                    j4bVar2.i(null);
                    a1Var2.G2 = false;
                    a1Var2.p1(true);
                    a1Var2.Y2[i] = o2dVar;
                    if (i == 0) {
                        a1Var2.T1 = false;
                        a1Var2.V1 = dkcVar.result;
                    } else if (i == 1) {
                        a1Var2.W1 = false;
                        a1Var2.Y1 = dkcVar.result;
                    } else if (i == 2) {
                        a1Var2.Z1 = false;
                        a1Var2.b2 = dkcVar.result;
                    }
                    a1Var2.P2.O(true);
                    break;
                }
                break;
            case 2:
                bw bwVar = (bw) obj5;
                rxc rxcVar = (rxc) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                vjc vjcVar = (vjc) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                int i2 = this.d;
                if (tL_error3 != null) {
                    an.h3(new z17((Object) bwVar, i2, (Object) tL_error3, (Object) rxcVar, (byte) 3));
                    break;
                } else {
                    if (vjcVar instanceof wjc) {
                        TLRPC.Updates updates = ((wjc) vjcVar).updates;
                        int i3 = 0;
                        while (true) {
                            if (i3 < updates.updates.size()) {
                                p8c p8cVar = updates.updates.get(i3);
                                if ((p8cVar instanceof tbc) && (((tbc) p8cVar).message.action instanceof TLRPC.TL_messageActionChatAddUser)) {
                                    b = 1;
                                } else {
                                    i3++;
                                }
                            } else {
                                b = 0;
                            }
                        }
                        wp7.w1(i2).f4(updates, false);
                        b4 = b;
                    } else if (vjcVar instanceof xjc) {
                        an.h3(new bs7(i2, vjcVar, (Object) chat, (byte) 4));
                        b4 = 1;
                    }
                    if (b4 == 0) {
                        wp7.w1(i2).C0(chat.id, true);
                    }
                    an.h3(new b1(bwVar, (byte) 22));
                    an.i3(new bf(i2, (Object) chat, (byte) 3), 1000L);
                    ms7 b0 = ms7.b0(i2);
                    long j = chat.id;
                    b0.X1(-j, j, new ArrayList(), null);
                    break;
                }
                break;
            case 3:
                su0 su0Var = (su0) obj4;
                m28[] m28VarArr = (m28[]) obj3;
                ((int[]) obj5)[0] = -1;
                TLRPC.MessageMedia messageMedia = ((TL_account.webPagePreview) obj).media;
                if (!(messageMedia instanceof TLRPC.TL_messageMediaEmpty)) {
                    TLRPC.WebPage webPage = messageMedia.webpage;
                    if (!(webPage instanceof TLRPC.TL_webPageEmpty)) {
                        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                            if (webPage instanceof TLRPC.TL_webPagePending) {
                                long j2 = webPage.id;
                                int i4 = this.d;
                                wu0 wu0Var = new wu0(j2, m28VarArr, i4, su0Var);
                                m28VarArr[0] = wu0Var;
                                q28.f(i4).a(wu0Var, 62);
                                break;
                            } else {
                                su0Var.a(webPage instanceof TLRPC.TL_webPage ? webPage : null);
                                break;
                            }
                        } else {
                            su0Var.a(null);
                            break;
                        }
                    }
                }
                su0Var.a(null);
                break;
            case 4:
                y91 y91Var = (y91) obj5;
                Pair pair = (Pair) obj4;
                Long l = (Long) obj;
                if (y91Var.i(pair)) {
                    Object obj6 = this.e;
                    if (obj2 != null && y91Var.b(obj6)) {
                        y91Var.a(pair, obj2);
                        fi fiVar = new fi((Object) y91Var, (Object) pair, obj2, false, (byte) 2);
                        y91Var = y91Var;
                        pair = pair;
                        an.h3(fiVar);
                    }
                    long longValue = l.longValue();
                    int i5 = this.d;
                    y91Var.f(i5, obj6, longValue, new x91(y91Var, pair, obj2, i5, obj6));
                    break;
                } else {
                    y91Var.a(pair, obj2);
                    an.h3(new fi((Object) y91Var, (Object) pair, obj2, true, (byte) 2));
                    break;
                }
                break;
            case 5:
                df[] dfVarArr = (df[]) obj5;
                org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) obj4;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                df dfVar = dfVarArr[0];
                if (dfVar != null) {
                    dfVar.dismiss();
                    dfVarArr[0] = null;
                }
                if (tL_error4 != null) {
                    w51.b0(eVar).g0(tL_error4, false);
                    break;
                } else if (arrayList != null) {
                    if (arrayList.isEmpty()) {
                        rw2.v(null, 2131751828, w51.b0(eVar), R.raw.info, 36);
                        break;
                    } else if (arrayList.isEmpty()) {
                        w51.b0(eVar).Q(R.raw.info, 36, "").j();
                        break;
                    } else {
                        eVar.showDialog(new ht2(eVar, 0L, arrayList, new e91(eVar, chat2, i, b3)));
                        break;
                    }
                }
                break;
            case 6:
                org.telegram.ui.ActionBar.e eVar2 = (org.telegram.ui.ActionBar.e) obj5;
                e31 e31Var = (e31) obj4;
                df dfVar2 = (df) obj3;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (updates2 != null && tL_error5 == null) {
                    wp7.w1(i).f4(updates2, false);
                }
                an.h3(new wq1(eVar2, tL_error5, e31Var, dfVar2));
                break;
            case 7:
                ((k08) obj5).h1(i, (g08) obj4, (Context) obj3, (ArrayList) obj);
                break;
            case 8:
                Context context = (Context) obj4;
                d01 d01Var = (d01) obj3;
                e5c e5cVar = (e5c) obj;
                String str = (String) obj2;
                ((y71) obj5).setLoading(false);
                if (!"CANCELLED".equalsIgnoreCase(str)) {
                    if ("EMPTY".equalsIgnoreCase(str)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                        String M0 = oo6.M0(2131747197, null);
                        df dfVar3 = alertDialog$Builder.a;
                        dfVar3.V = M0;
                        dfVar3.X = oo6.M0(2131747198, null);
                        alertDialog$Builder.j(oo6.M0(2131747396, null), null);
                        dfVar3.setOnDismissListener(new n1(d01Var, (byte) 28));
                        alertDialog$Builder.o();
                        break;
                    } else {
                        org.telegram.ui.ActionBar.e T = LaunchActivity.T();
                        if (T != null) {
                            if (str != null) {
                                new w51(d01Var.H, d01Var.K0).f0(str, false);
                                break;
                            } else if (e5cVar != null) {
                                wp7.w1(i).C4(0L, "SETUP_PASSKEY");
                                if (T instanceof PasskeysActivity) {
                                    d01Var.dismiss();
                                    ((PasskeysActivity) T).h0(e5cVar);
                                    break;
                                } else if (T instanceof PrivacySettingsActivity) {
                                    d01Var.dismiss();
                                    PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) T;
                                    ArrayList arrayList2 = privacySettingsActivity.e;
                                    if (arrayList2 == null) {
                                        arrayList2 = new ArrayList();
                                    }
                                    arrayList2.add(e5cVar);
                                    privacySettingsActivity.N0(true);
                                    T.presentFragment(new PasskeysActivity(arrayList2));
                                    break;
                                } else {
                                    ConnectionsManager.getInstance(i).sendRequestTyped(new sqc((byte) 5), new oc(b4), new o((Object) d01Var, (Object) e5cVar, (Object) str, (byte) 26));
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 9:
                boolean[] zArr = (boolean[]) obj5;
                Context context2 = (Context) obj4;
                bqd bqdVar = (bqd) obj3;
                Long l2 = (Long) obj;
                String str2 = (String) obj2;
                if (l2 != null && l2.longValue() != 0) {
                    int i6 = this.d;
                    g55.c(i6).j(l2.longValue(), new fe6((byte) 1, i6, zArr, context2, bqdVar, str2));
                    break;
                } else {
                    zArr[0] = false;
                    break;
                }
                break;
            case 10:
                boolean[] zArr2 = (boolean[]) obj5;
                ArrayList arrayList3 = (ArrayList) obj4;
                xfe xfeVar = (xfe) obj3;
                String str3 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (!zArr2[0]) {
                    if (str3 != null) {
                        arrayList3.set(i, str3);
                        for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                            if (arrayList3.get(i7) == null) {
                                break;
                            }
                        }
                        zArr2[0] = true;
                        xfeVar.a(TextUtils.join("", arrayList3), Boolean.FALSE);
                        break;
                    } else {
                        zArr2[0] = true;
                        xfeVar.a(null, bool);
                        break;
                    }
                }
                break;
            default:
                bqd bqdVar2 = (bqd) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                ((Runnable[]) obj5)[0] = null;
                TextView textView = ((TextView[]) obj4)[0];
                if (textView != null && wallettransaction != null) {
                    long j3 = wallettransaction.fee;
                    if (j3 > 0) {
                        textView.setText(bwe.x0(i, j3, bqdVar2));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ e(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = i;
        this.c = obj2;
        this.e = obj3;
    }

    public /* synthetic */ e(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = i;
        this.e = obj3;
    }

    public /* synthetic */ e(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.d = i;
    }
}
