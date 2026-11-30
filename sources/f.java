// default package

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PrivacySettingsActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f implements ggc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ f(int i, e eVar, m01 m01Var, id idVar) {
        this.a = (byte) 6;
        this.d = i;
        this.b = eVar;
        this.c = m01Var;
        this.e = idVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:149:0x02c8, code lost:
    
        if (r4 != 2) goto L122;
     */
    @Override // ggc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        int i;
        ba4 ba4Var;
        ArrayList arrayList;
        boolean z3;
        String str;
        byte b = this.a;
        int i2 = 2;
        ArrayList arrayList2 = null;
        int i3 = this.d;
        Object obj3 = this.e;
        byte b2 = 0;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                b1 b1Var = (b1) obj5;
                xpa xpaVar = (xpa) obj4;
                TLRPC.TL_messages_composeMessageWithAI tL_messages_composeMessageWithAI = (TLRPC.TL_messages_composeMessageWithAI) obj3;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                FrameLayout frameLayout = b1Var.D2;
                b1Var.W2 = -1;
                b1Var.X2 = false;
                if (tL_error != null) {
                    if (!"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text) && !"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text)) {
                        tn8.u(frameLayout, b1Var.J0, tL_error, false);
                        xpaVar.i(null);
                        b1Var.G2 = true;
                        b1Var.H2 = false;
                        b1Var.u1(true);
                        break;
                    } else {
                        new e31(frameLayout, b1Var.J0).I(R.raw.star_premium_2, xd6.M0(2131754986, null), hl.T2(xd6.M0(2131754987, null))).j();
                        b1Var.H2 = true;
                        b1Var.u1(true);
                        break;
                    }
                } else if (tL_composedMessageWithAI == null) {
                    xpaVar.i(null);
                    b1Var.G2 = true;
                    b1Var.H2 = false;
                    b1Var.u1(true);
                    break;
                } else {
                    xpaVar.i(null);
                    b1Var.H2 = false;
                    b1Var.u1(true);
                    b1Var.Y2[i3] = tL_messages_composeMessageWithAI;
                    if (i3 == 0) {
                        b1Var.U1 = false;
                        b1Var.V1 = a77.h0(tL_composedMessageWithAI.result_text, false);
                    } else if (i3 == 1) {
                        b1Var.X1 = false;
                        b1Var.Y1 = a77.h0(tL_composedMessageWithAI.result_text, false);
                    } else if (i3 == 2) {
                        b1Var.a2 = false;
                        TLRPC.TL_textWithEntities tL_textWithEntities = tL_composedMessageWithAI.diff_text;
                        if (tL_textWithEntities != null) {
                            b1Var.b2 = a77.h0(tL_textWithEntities, false);
                            b1Var.d2 = a77.h0(tL_composedMessageWithAI.result_text, false);
                        } else {
                            CharSequence h0 = a77.h0(tL_composedMessageWithAI.result_text, false);
                            b1Var.d2 = h0;
                            b1Var.b2 = h0;
                        }
                    }
                    b1Var.Q2.O(true);
                    break;
                }
                break;
            case 1:
                b1 b1Var2 = (b1) obj5;
                xpa xpaVar2 = (xpa) obj4;
                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = (TLRPC.TL_messages_composeRichMessageWithAI) obj3;
                TLRPC.TL_composedRichMessageWithAI tL_composedRichMessageWithAI = (TLRPC.TL_composedRichMessageWithAI) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                FrameLayout frameLayout2 = b1Var2.D2;
                b1Var2.W2 = -1;
                b1Var2.X2 = false;
                if (tL_error2 != null) {
                    if (!"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error2.text) && !"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error2.text)) {
                        tn8.u(frameLayout2, b1Var2.J0, tL_error2, false);
                        xpaVar2.i(null);
                        b1Var2.G2 = true;
                        b1Var2.H2 = false;
                        b1Var2.u1(true);
                        break;
                    } else {
                        new e31(frameLayout2, b1Var2.J0).I(R.raw.star_premium_2, xd6.M0(2131754986, null), hl.T2(xd6.M0(2131754987, null))).j();
                        b1Var2.H2 = true;
                        b1Var2.u1(true);
                        break;
                    }
                } else if (tL_composedRichMessageWithAI == null) {
                    xpaVar2.i(null);
                    b1Var2.G2 = true;
                    b1Var2.H2 = false;
                    b1Var2.u1(true);
                    break;
                } else {
                    xpaVar2.i(null);
                    b1Var2.H2 = false;
                    b1Var2.u1(true);
                    b1Var2.Z2[i3] = tL_messages_composeRichMessageWithAI;
                    if (i3 == 0) {
                        b1Var2.U1 = false;
                        b1Var2.W1 = tL_composedRichMessageWithAI.result;
                    } else if (i3 == 1) {
                        b1Var2.X1 = false;
                        b1Var2.Z1 = tL_composedRichMessageWithAI.result;
                    } else if (i3 == 2) {
                        b1Var2.a2 = false;
                        b1Var2.c2 = tL_composedRichMessageWithAI.result;
                    }
                    b1Var2.Q2.O(true);
                    break;
                }
                break;
            case 2:
                eu euVar = (eu) obj5;
                TLRPC.TL_channels_joinChannel tL_channels_joinChannel = (TLRPC.TL_channels_joinChannel) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                int i4 = this.d;
                if (tL_error3 != null) {
                    hl.d3(new nr6((Object) euVar, i4, (Object) tL_error3, (Object) tL_channels_joinChannel, (byte) 3));
                    break;
                } else {
                    if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultOk) {
                        TLRPC.Updates updates = ((TLRPC.TL_chatInviteJoinResultOk) chatInviteJoinResult).updates;
                        int i5 = 0;
                        while (true) {
                            if (i5 < updates.updates.size()) {
                                TLRPC.Update update = updates.updates.get(i5);
                                if ((update instanceof TL_update.TL_updateNewChannelMessage) && (((TL_update.TL_updateNewChannelMessage) update).message.action instanceof TLRPC.TL_messageActionChatAddUser)) {
                                    z2 = true;
                                } else {
                                    i5++;
                                }
                            } else {
                                z2 = false;
                            }
                        }
                        ef7.s1(i4).Y3(updates, false);
                        z = z2;
                    } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                        hl.d3(new lh7(i4, chatInviteJoinResult, (Object) chat, (byte) 4));
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        ef7.s1(i4).B0(chat.id, true);
                    }
                    hl.d3(new c1(euVar, (byte) 19));
                    hl.e3(new zd(i4, (Object) chat, (byte) 2), 1000L);
                    uh7 a0 = uh7.a0(i4);
                    long j = chat.id;
                    a0.T1(-j, j, new ArrayList(), null);
                    break;
                }
            case 3:
                bs0 bs0Var = (bs0) obj4;
                hq7[] hq7VarArr = (hq7[]) obj3;
                ((int[]) obj5)[0] = -1;
                TLRPC.MessageMedia messageMedia = ((TL_account.webPagePreview) obj).media;
                if (!(messageMedia instanceof TLRPC.TL_messageMediaEmpty)) {
                    TLRPC.WebPage webPage = messageMedia.webpage;
                    if (!(webPage instanceof TLRPC.TL_webPageEmpty)) {
                        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                            if (webPage instanceof TLRPC.TL_webPagePending) {
                                long j2 = webPage.id;
                                int i6 = this.d;
                                es0 es0Var = new es0(j2, hq7VarArr, i6, bs0Var);
                                hq7VarArr[0] = es0Var;
                                lq7.f(i6).a(es0Var, 60);
                                break;
                            } else {
                                if (!(webPage instanceof TLRPC.TL_webPage)) {
                                    webPage = null;
                                }
                                bs0Var.a(webPage);
                                break;
                            }
                        } else {
                            bs0Var.a(null);
                            break;
                        }
                    }
                }
                bs0Var.a(null);
                break;
            case 4:
                c71 c71Var = (c71) obj5;
                Pair pair = (Pair) obj4;
                Long l = (Long) obj;
                if (c71Var.i(pair)) {
                    Object obj6 = this.e;
                    if (obj2 != null && c71Var.b(obj6)) {
                        c71Var.a(pair, obj2);
                        lg lgVar = new lg((Object) c71Var, (Object) pair, obj2, false, (byte) 2);
                        c71Var = c71Var;
                        pair = pair;
                        hl.d3(lgVar);
                    }
                    long longValue = l.longValue();
                    int i7 = this.d;
                    c71Var.f(i7, obj6, longValue, new b71(c71Var, pair, obj2, i7, obj6));
                    break;
                } else {
                    c71Var.a(pair, obj2);
                    hl.d3(new lg((Object) c71Var, (Object) pair, obj2, true, (byte) 2));
                    break;
                }
            case 5:
                id[] idVarArr = (id[]) obj5;
                e eVar = (e) obj4;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                ArrayList arrayList3 = (ArrayList) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                id idVar = idVarArr[0];
                if (idVar != null) {
                    idVar.dismiss();
                    idVarArr[0] = null;
                }
                if (tL_error4 != null) {
                    e31.b0(eVar).g0(tL_error4, false);
                    break;
                } else if (arrayList3 != null) {
                    if (arrayList3.isEmpty()) {
                        ls2.u(null, 2131751862, e31.b0(eVar), R.raw.info, 36);
                        break;
                    } else if (arrayList3.isEmpty()) {
                        e31.b0(eVar).Q(R.raw.info, 36, "").j();
                        break;
                    } else {
                        eVar.showDialog(new hp2(eVar, 0L, arrayList3, new j61((Object) eVar, (Object) chat2, i3, (byte) 1)));
                        break;
                    }
                }
                break;
            case 6:
                e eVar2 = (e) obj5;
                m01 m01Var = (m01) obj4;
                id idVar2 = (id) obj3;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (updates2 != null && tL_error5 == null) {
                    ef7.s1(i3).Y3(updates2, false);
                }
                hl.d3(new co1(eVar2, tL_error5, m01Var, idVar2, false, (byte) 22));
                break;
            case 7:
                ep7 ep7Var = (ep7) obj5;
                bp7 bp7Var = (bp7) obj4;
                Context context = (Context) obj3;
                ArrayList arrayList4 = (ArrayList) obj;
                ArrayList arrayList5 = ep7Var.c;
                if (i3 != 2 || !TextUtils.isEmpty(ep7Var.Q)) {
                    gp7 e0 = ep7Var.e0(i3);
                    boolean z4 = e0 != null;
                    HashMap hashMap = new HashMap();
                    if (e0 != null) {
                        ArrayList arrayList6 = e0.d;
                        int size = arrayList6.size();
                        int i8 = 0;
                        while (i8 < size) {
                            Object obj7 = arrayList6.get(i8);
                            i8++;
                            fp7 fp7Var = (fp7) obj7;
                            if (!fp7Var.j && (str = fp7Var.i) != null) {
                                hashMap.put(str, fp7Var);
                            }
                        }
                    }
                    ba4 ba4Var2 = new ba4();
                    ba4Var2.a = z4;
                    ba4Var2.c = jkd.c[0];
                    ba4Var2.d = false;
                    ba4Var2.b = (byte) 4;
                    ArrayList arrayList7 = bp7Var.a;
                    int size2 = arrayList7.size();
                    int i9 = 0;
                    while (i9 < size2) {
                        Object obj8 = arrayList7.get(i9);
                        i9++;
                        if (obj8 instanceof a77) {
                            a77 a77Var = (a77) obj8;
                            ArrayList arrayList8 = (ArrayList) bp7Var.c.get(a77Var);
                            int i10 = ma4.b;
                            acc K = acc.K(ma4.class);
                            K.H = a77Var;
                            if (arrayList8 != null) {
                                arrayList2 = new ArrayList(arrayList8);
                            }
                            K.I = arrayList2;
                            K.d = a77Var.e1();
                            arrayList = arrayList7;
                            z3 = z4;
                            K.C = a77.B0(a77Var.k);
                            arrayList4.add(K);
                            fp7 fp7Var2 = (!z3 || hashMap.isEmpty()) ? null : (fp7) hashMap.get(ep7.Q0(a77Var.k));
                            if (fp7Var2 != null) {
                                int i11 = y94.b;
                                acc K2 = acc.K(y94.class);
                                K2.H = fp7Var2;
                                K2.I = ba4Var2;
                                ba4Var = ba4Var2;
                                K2.d = (int) (-(fp7Var2.a + 1000));
                                arrayList4.add(K2);
                            } else {
                                ba4Var = ba4Var2;
                            }
                        } else {
                            ba4Var = ba4Var2;
                            arrayList = arrayList7;
                            z3 = z4;
                            if (!arrayList5.isEmpty()) {
                                HashSet hashSet = ep7Var.d;
                                uk7 uk7Var = new uk7(ep7Var, (byte) 4);
                                int i12 = da4.b;
                                acc K3 = acc.K(da4.class);
                                K3.H = new ea4(arrayList5, hashSet, uk7Var);
                                arrayList4.add(K3);
                            } else if (ep7Var.r) {
                                arrayList4.add(acc.e(-2, xd6.M0(2131745771, null)));
                            }
                        }
                        ba4Var2 = ba4Var;
                        z4 = z3;
                        arrayList7 = arrayList;
                        arrayList2 = null;
                        i2 = 2;
                    }
                    if ((i3 == i2 || !bp7Var.p) && (bp7Var.k || !bp7Var.l)) {
                        int i13 = 0;
                        while (true) {
                            if (i13 < ((bp7Var.a.isEmpty() || i3 == 2) ? 3 : 1)) {
                                arrayList4.add(acc.q((-10) - i13, 39));
                                i13++;
                            }
                        }
                    } else if (bp7Var.n) {
                        ViewGroup viewGroup = bp7Var.i;
                        if (viewGroup == null) {
                            viewGroup = i3 == 2 ? ep7Var.n0(context) : ep7Var.m0(context, bp7Var.j);
                            bp7Var.i = viewGroup;
                        }
                        acc accVar = new acc(-3);
                        accVar.c = viewGroup;
                        accVar.A = 0;
                        accVar.z = 1;
                        arrayList4.add(accVar);
                    } else if (!bp7Var.k && bp7Var.l) {
                        if (arrayList4.isEmpty()) {
                            i = 2;
                        } else if (bp7Var.m) {
                            i = 2;
                            break;
                        }
                        if (bp7Var.i == null) {
                            bp7Var.i = i3 == i ? ep7Var.n0(context) : ep7Var.m0(context, bp7Var.j);
                        }
                        if (arrayList4.isEmpty()) {
                            ViewGroup viewGroup2 = bp7Var.i;
                            acc accVar2 = new acc(-3);
                            accVar2.c = viewGroup2;
                            accVar2.A = 0;
                            accVar2.z = 1;
                            arrayList4.add(accVar2);
                        } else {
                            ((acc) b00.g(1, arrayList4)).j = true;
                            ViewGroup viewGroup3 = bp7Var.i;
                            acc accVar3 = new acc(-1);
                            accVar3.c = viewGroup3;
                            accVar3.A = -2;
                            arrayList4.add(accVar3);
                        }
                    }
                    if (!arrayList4.isEmpty()) {
                        ((acc) b00.g(1, arrayList4)).j = true;
                        break;
                    }
                }
                break;
            case 8:
                Context context2 = (Context) obj4;
                nx0 nx0Var = (nx0) obj3;
                TL_account.Passkey passkey = (TL_account.Passkey) obj;
                String str2 = (String) obj2;
                ((d51) obj5).setLoading(false);
                if (!"CANCELLED".equalsIgnoreCase(str2)) {
                    if ("EMPTY".equalsIgnoreCase(str2)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context2);
                        String M0 = xd6.M0(2131747351, null);
                        id idVar3 = alertDialog$Builder.a;
                        idVar3.S = M0;
                        idVar3.U = xd6.M0(2131747352, null);
                        alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                        idVar3.setOnDismissListener(new o1(nx0Var, (byte) 27));
                        alertDialog$Builder.o();
                        break;
                    } else {
                        e S = LaunchActivity.S();
                        if (S != null) {
                            if (str2 != null) {
                                new e31(nx0Var.F, nx0Var.J0).f0(str2, false);
                                break;
                            } else if (passkey != null) {
                                ef7.s1(i3).v4(0L, "SETUP_PASSKEY");
                                if (S instanceof PasskeysActivity) {
                                    nx0Var.dismiss();
                                    ((PasskeysActivity) S).Y(passkey);
                                    break;
                                } else if (S instanceof PrivacySettingsActivity) {
                                    nx0Var.dismiss();
                                    PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) S;
                                    ArrayList arrayList9 = privacySettingsActivity.e;
                                    if (arrayList9 == null) {
                                        arrayList9 = new ArrayList();
                                    }
                                    arrayList9.add(passkey);
                                    privacySettingsActivity.E0(true);
                                    S.presentFragment(new PasskeysActivity(arrayList9));
                                    break;
                                } else {
                                    ConnectionsManager.getInstance(i3).sendRequestTyped(new TL_account.getPasskeys(), new ic(b2), new p((Object) nx0Var, (Object) passkey, (Object) str2, (byte) 25));
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 9:
                boolean[] zArr = (boolean[]) obj5;
                Context context3 = (Context) obj4;
                trb trbVar = (trb) obj3;
                Long l2 = (Long) obj;
                String str3 = (String) obj2;
                if (l2 != null && l2.longValue() != 0) {
                    int i14 = this.d;
                    gx4.c(i14).j(l2.longValue(), new p36(zArr, context3, trbVar, i14, str3, (byte) 1));
                    break;
                } else {
                    zArr[0] = false;
                    break;
                }
            case 10:
                boolean[] zArr2 = (boolean[]) obj5;
                ArrayList arrayList10 = (ArrayList) obj4;
                ggc ggcVar = (ggc) obj3;
                String str4 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (!zArr2[0]) {
                    if (str4 != null) {
                        arrayList10.set(i3, str4);
                        for (int i15 = 0; i15 < arrayList10.size(); i15++) {
                            if (arrayList10.get(i15) == null) {
                                break;
                            }
                        }
                        zArr2[0] = true;
                        ggcVar.a(TextUtils.join("", arrayList10), Boolean.FALSE);
                        break;
                    } else {
                        zArr2[0] = true;
                        ggcVar.a(null, bool);
                        break;
                    }
                }
                break;
            default:
                trb trbVar2 = (trb) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                ((Runnable[]) obj5)[0] = null;
                TextView textView = ((TextView[]) obj4)[0];
                if (textView != null && wallettransaction != null) {
                    long j3 = wallettransaction.fee;
                    if (j3 > 0) {
                        textView.setText(zuc.o0(i3, j3, trbVar2));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ f(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = i;
        this.c = obj2;
        this.e = obj3;
    }

    public /* synthetic */ f(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = i;
        this.e = obj3;
    }

    public /* synthetic */ f(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.d = i;
    }
}
