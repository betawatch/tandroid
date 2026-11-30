// default package

import android.app.Activity;
import android.graphics.drawable.ShapeDrawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.Executor;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p implements ggc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ p(np7 np7Var, String str, qf7 qf7Var, Activity activity) {
        this.a = (byte) 22;
        this.b = np7Var;
        this.c = str;
        this.d = qf7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0bd4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x025d  */
    @Override // ggc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        String str;
        e S;
        a51 a51Var;
        long j;
        s45 s45Var;
        byte[] bArr;
        a51 a51Var2;
        String str2;
        String str3;
        int i;
        Activity activity;
        CharSequence M0;
        byte b = 8;
        byte b2 = 19;
        str = "NULL_ERROR";
        TL_toncenter.onrampProviderInfo onrampproviderinfo = null;
        switch (this.a) {
            case 0:
                b1 b1Var = (b1) this.b;
                m01 m01Var = (m01) this.c;
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) this.d;
                m01Var.c(false);
                jc Q1 = ef7.s1(b1Var.a).Q1();
                Q1.b.remove(tL_aiComposeTone);
                Q1.d();
                Q1.c();
                b1Var.w1();
                break;
            case 1:
                f0 f0Var = (f0) this.b;
                trb trbVar = (trb) this.c;
                TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                f0Var.a2.setLoading(false);
                if (tL_error != null) {
                    boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(tL_error.text);
                    FrameLayout frameLayout = f0Var.Z1;
                    if (equalsIgnoreCase) {
                        b1.s1(new e31(frameLayout, trbVar), f0Var.a);
                        break;
                    } else {
                        tn8.u(frameLayout, trbVar, tL_error, false);
                        break;
                    }
                } else {
                    jc Q12 = ef7.s1(f0Var.a).Q1();
                    ArrayList arrayList = Q12.b;
                    if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                        long j2 = ((TL_aicompose.TL_aiComposeTone) aiComposeTone).id;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if ((arrayList.get(i2) instanceof TL_aicompose.TL_aiComposeTone) && ((TL_aicompose.TL_aiComposeTone) arrayList.get(i2)).id == j2) {
                                f0Var.dismiss();
                                S = LaunchActivity.S();
                                if (S == null) {
                                    e31.b0(S).p(aiComposeTone.emoji_id, xd6.M0(2131754955, null), xd6.a0(null, null, 2131754956, aiComposeTone.title)).j();
                                    break;
                                }
                            }
                        }
                    }
                    arrayList.add(0, aiComposeTone);
                    Q12.d();
                    Q12.c();
                    f0Var.dismiss();
                    S = LaunchActivity.S();
                    if (S == null) {
                    }
                }
                break;
            case 2:
                s0 s0Var = (s0) this.b;
                m01 m01Var2 = (m01) this.c;
                id idVar = (id) this.d;
                m01Var2.c(false);
                idVar.dismiss();
                s0Var.dismiss();
                jc Q13 = ef7.s1(s0Var.a).Q1();
                Q13.b.remove(s0Var.e2);
                Q13.d();
                Q13.c();
                break;
            case 3:
                ez ezVar = (ez) this.b;
                ni5[] ni5VarArr = (ni5[]) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                View view = (View) obj;
                CharSequence charSequence = (CharSequence) obj2;
                ni5 ni5Var = ni5VarArr[0];
                if (ni5Var != null) {
                    ni5Var.f(true);
                }
                SpannableStringBuilder S2 = hl.S2(charSequence);
                float x = ((View) ((View) view.getParent()).getParent()).getX() + ((View) view.getParent()).getX() + view.getX();
                float y = ((View) ((View) view.getParent()).getParent()).getY() + ((View) view.getParent()).getY() + view.getY();
                if (view instanceof z41) {
                    Layout layout = ((z41) view).getLayout();
                    CharSequence text = layout.getText();
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        a51[] a51VarArr = (a51[]) spanned.getSpans(0, text.length(), a51.class);
                        if (a51VarArr.length > 0 && (a51Var = a51VarArr[0]) != null) {
                            x = layout.getPrimaryHorizontal(spanned.getSpanStart(a51Var)) + (a51VarArr[0].a() / 2) + x;
                            y += layout.getLineTop(layout.getLineForOffset(r14));
                        }
                    }
                }
                ni5 ni5Var2 = new ni5(ezVar.getContext(), 3);
                ni5VarArr[0] = ni5Var2;
                ni5Var2.q(true);
                ni5Var2.n(11.0f, 8.0f, 11.0f, 7.0f);
                ni5Var2.r(10.0f);
                ni5Var2.u(S2);
                ni5Var2.r0 = new ug(ni5Var2, r2 ? (byte) 1 : (byte) 0);
                ni5Var2.setTranslationY((-hl.M(100.0f)) + y);
                ni5Var2.h = hl.M(300.0f);
                ni5Var2.setPadding(hl.M(4.0f), hl.M(4.0f), hl.M(4.0f), hl.M(4.0f));
                ni5Var2.p(0.0f, x - hl.M(4.0f));
                frameLayout2.addView(ni5Var2, rwe.e(-1, 100, 55));
                ni5Var2.w();
                break;
            case 4:
                rv0 rv0Var = (rv0) this.b;
                pv0 pv0Var = (pv0) this.c;
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.d;
                String str4 = (String) obj;
                ArrayList arrayList2 = (ArrayList) obj2;
                if (TextUtils.isEmpty(str4)) {
                    rv0Var.u(pv0Var, "prepared_message_sent", null);
                    uu0 uu0Var = rv0Var.c;
                    if (uu0Var != null) {
                        uu0Var.c();
                    }
                    hl.e3(new z20(botWebViewContainer$BotWebViewProxy, arrayList2, b2), 500L);
                    break;
                } else {
                    rv0Var.u(pv0Var, "prepared_message_failed", rv0.x(str4, "error"));
                    break;
                }
            case 5:
                float[] fArr = (float[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                xb7 xb7Var = (xb7) this.d;
                fArr[0] = ((Float) obj).floatValue();
                zArr[0] = ((Boolean) obj2).booleanValue();
                hl.r(xb7Var);
                hl.d3(xb7Var);
                break;
            case 6:
                cv1 cv1Var = (cv1) this.b;
                TL_account.getWebPagePreview getwebpagepreview = (TL_account.getWebPagePreview) this.c;
                rn1 rn1Var = (rn1) this.d;
                Boolean bool = (Boolean) obj;
                TLRPC.WebPage webPage = (TLRPC.WebPage) obj2;
                cv1Var.getClass();
                if (bool.booleanValue() && !(webPage instanceof TLRPC.TL_webPagePending)) {
                    Iterator it = cv1Var.fc.keySet().iterator();
                    while (it.hasNext() && cv1Var.fc.size() > 5) {
                        it.next();
                        it.remove();
                    }
                    cv1Var.fc.put(getwebpagepreview.message, webPage);
                }
                rn1Var.a(bool, webPage);
                break;
            case 7:
                ((ConnectionsManager) this.b).lambda$sendRequestTypedAndProcessUpdates$5((Executor) this.c, (ggc) this.d, (TLRPC.Updates) obj, (TLRPC.TL_error) obj2);
                break;
            case 8:
                final gk3 gk3Var = (gk3) this.b;
                ii1 ii1Var = (ii1) this.c;
                id idVar2 = (id) this.d;
                e eVar = (e) obj;
                final Long l = (Long) obj2;
                ku0 ku0Var = new ku0((Object) gk3Var, (Object) l, (Object) ii1Var, (Object) eVar, (byte) 7);
                ft ftVar = new ft(gk3Var, idVar2, l, (byte) 14);
                final byte b3 = 0;
                ngc ngcVar = new ngc() { // from class: vh3
                    @Override // ngc
                    public final void a(Object obj3) {
                        byte b4 = b3;
                        Long l2 = l;
                        switch (b4) {
                            case 0:
                                Runnable runnable = (Runnable) obj3;
                                gk3 gk3Var2 = gk3Var;
                                if (gk3Var2.H.bot_admin_rights == null) {
                                    runnable.run();
                                    break;
                                } else {
                                    TLRPC.User X1 = gk3Var2.getMessagesController().X1(Long.valueOf(gk3Var2.I));
                                    ef7 messagesController = gk3Var2.getMessagesController();
                                    long longValue = l2.longValue();
                                    TLRPC.RequestPeerType requestPeerType = gk3Var2.H;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                                    Boolean bool2 = requestPeerType.bot_participant;
                                    messagesController.d5(longValue, X1, tL_chatAdminRights, null, false, gk3Var2, bool2 == null || !bool2.booleanValue(), true, null, runnable, new td(runnable, (byte) 10));
                                    break;
                                }
                            default:
                                Runnable runnable2 = (Runnable) obj3;
                                gk3 gk3Var3 = gk3Var;
                                if (gk3Var3.H.user_admin_rights == null) {
                                    runnable2.run();
                                    break;
                                } else {
                                    gk3Var3.getMessagesController().d5(l2.longValue(), wec.h(gk3Var3.getAccountInstance().a).f(), zd2.o0(gk3Var3.getMessagesController().M0(l2).admin_rights, gk3Var3.H.user_admin_rights), null, true, gk3Var3, false, true, null, runnable2, new td(runnable2, (byte) 9));
                                    break;
                                }
                        }
                    }
                };
                final byte b4 = r2 ? (byte) 1 : (byte) 0;
                Utilities.u(0, ku0Var, ftVar, ngcVar, new ngc() { // from class: vh3
                    @Override // ngc
                    public final void a(Object obj3) {
                        byte b42 = b4;
                        Long l2 = l;
                        switch (b42) {
                            case 0:
                                Runnable runnable = (Runnable) obj3;
                                gk3 gk3Var2 = gk3Var;
                                if (gk3Var2.H.bot_admin_rights == null) {
                                    runnable.run();
                                    break;
                                } else {
                                    TLRPC.User X1 = gk3Var2.getMessagesController().X1(Long.valueOf(gk3Var2.I));
                                    ef7 messagesController = gk3Var2.getMessagesController();
                                    long longValue = l2.longValue();
                                    TLRPC.RequestPeerType requestPeerType = gk3Var2.H;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                                    Boolean bool2 = requestPeerType.bot_participant;
                                    messagesController.d5(longValue, X1, tL_chatAdminRights, null, false, gk3Var2, bool2 == null || !bool2.booleanValue(), true, null, runnable, new td(runnable, (byte) 10));
                                    break;
                                }
                            default:
                                Runnable runnable2 = (Runnable) obj3;
                                gk3 gk3Var3 = gk3Var;
                                if (gk3Var3.H.user_admin_rights == null) {
                                    runnable2.run();
                                    break;
                                } else {
                                    gk3Var3.getMessagesController().d5(l2.longValue(), wec.h(gk3Var3.getAccountInstance().a).f(), zd2.o0(gk3Var3.getMessagesController().M0(l2).admin_rights, gk3Var3.H.user_admin_rights), null, true, gk3Var3, false, true, null, runnable2, new td(runnable2, (byte) 9));
                                    break;
                                }
                        }
                    }
                }, new hu0(gk3Var, idVar2, l, ii1Var, eVar, (byte) 5));
                break;
            case 9:
                gx4 gx4Var = (gx4) this.b;
                ngc ngcVar2 = (ngc) this.c;
                dx4 dx4Var = (dx4) this.d;
                TL_payments.TL_StarGiftAuctionAcquiredGifts tL_StarGiftAuctionAcquiredGifts = (TL_payments.TL_StarGiftAuctionAcquiredGifts) obj;
                if (tL_StarGiftAuctionAcquiredGifts == null) {
                    ngcVar2.a(null);
                    break;
                } else {
                    gx4Var.getMessagesController().j4(tL_StarGiftAuctionAcquiredGifts.users, false);
                    gx4Var.getMessagesController().c4(tL_StarGiftAuctionAcquiredGifts.chats, false);
                    ArrayList<TL_stars.TL_StarGiftAuctionAcquiredGift> arrayList3 = tL_StarGiftAuctionAcquiredGifts.gifts;
                    dx4Var.g = arrayList3;
                    ngcVar2.a(arrayList3);
                    break;
                }
            case 10:
                gx4 gx4Var2 = (gx4) this.b;
                dx4 dx4Var2 = (dx4) this.c;
                jy jyVar = (jy) this.d;
                TLRPC.payments_PaymentResult payments_paymentresult = (TLRPC.payments_PaymentResult) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                dx4Var2.f = false;
                if (payments_paymentresult instanceof TLRPC.TL_payments_paymentResult) {
                    Utilities.d.c(new ff2(gx4Var2, (TLRPC.TL_payments_paymentResult) payments_paymentresult, (byte) 4));
                    jyVar.a(Boolean.TRUE, null);
                    break;
                } else {
                    Boolean bool2 = Boolean.FALSE;
                    if (tL_error2 != null) {
                        jyVar.a(bool2, tL_error2.text);
                        break;
                    } else {
                        jyVar.a(bool2, null);
                        break;
                    }
                }
            case 11:
                gy4 gy4Var = (gy4) this.b;
                m01 m01Var3 = (m01) this.c;
                id idVar3 = (id) this.d;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates != null && tL_error3 == null) {
                    ef7.s1(gy4Var.a).Y3(updates, false);
                }
                hl.d3(new vc7((Object) gy4Var, (Object) m01Var3, (Object) idVar3, (Object) updates, (Object) tL_error3, (byte) 29));
                break;
            case 12:
                c cVar = (c) this.b;
                String str5 = (String) this.c;
                ggc ggcVar = (ggc) this.d;
                TL_wallet.userAddresses useraddresses = (TL_wallet.userAddresses) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                int i3 = cVar.a;
                if (useraddresses == null || useraddresses.addresses.size() <= 0) {
                    cVar.o0(new ft(cVar, ggcVar, str5, (byte) 18), str5);
                    break;
                } else {
                    ef7.s1(i3).j4(useraddresses.users, false);
                    uh7.a0(i3).n1(useraddresses.users, null, true, true);
                    TL_wallet.walletUserAddress walletuseraddress = useraddresses.addresses.get(0);
                    long j3 = walletuseraddress.user_id;
                    if (j3 != 0) {
                        cVar.O.put(Long.valueOf(j3), walletuseraddress);
                    }
                    cVar.P.put(walletuseraddress.address, walletuseraddress);
                    ggcVar.a(walletuseraddress, tL_error4 != null ? tL_error4.text : null);
                    break;
                }
                break;
            case 13:
                c cVar2 = (c) this.b;
                ggc ggcVar2 = (ggc) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                TL_wallet.userAddresses useraddresses2 = (TL_wallet.userAddresses) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (useraddresses2 == null || useraddresses2.addresses.size() <= 0) {
                    ggcVar2.a(null, tL_error5 == null ? null : tL_error5.text);
                    break;
                } else {
                    ef7.s1(cVar2.a).j4(useraddresses2.users, false);
                    TL_wallet.walletUserAddress walletuseraddress2 = useraddresses2.addresses.get(0);
                    long j4 = walletuseraddress2.user_id;
                    if (j4 != 0) {
                        long j5 = user.id;
                        if (j4 == j5) {
                            cVar2.O.put(Long.valueOf(j5), walletuseraddress2);
                            cVar2.P.put(walletuseraddress2.address, walletuseraddress2);
                            ggcVar2.a(walletuseraddress2, null);
                            break;
                        }
                    }
                    ggcVar2.a(null, tL_error5 == null ? null : tL_error5.text);
                    break;
                }
                break;
            case 14:
                c cVar3 = (c) this.b;
                ngc ngcVar3 = (ngc) this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) this.d;
                u45 u45Var = (u45) obj;
                String str6 = (String) obj2;
                if (str6 == null) {
                    if (u45Var != null) {
                        l55 l55Var = cVar3.c;
                        if (l55Var == null) {
                            ngcVar3.a("STORAGE_NULL");
                            break;
                        } else if (TextUtils.equals(l55Var.c, tL_walletState.address)) {
                            cVar3.c.q(wec.h(cVar3.a).e(), tL_walletState.public_key, u45Var, new ux1((Object) u45Var.b(), (Object) ngcVar3, (byte) 25));
                            break;
                        } else {
                            ngcVar3.a("STORAGE_CHANGED");
                            break;
                        }
                    } else {
                        str6 = "LOCAL_STORAGE_ERROR";
                    }
                }
                ngcVar3.a(str6);
                break;
            case 15:
                c cVar4 = (c) this.b;
                jp7 jp7Var = (jp7) this.c;
                String str7 = (String) this.d;
                TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                if (wallettransactions != null && !wallettransactions.transactions.isEmpty()) {
                    TL_wallet.walletTransaction wallettransaction = wallettransactions.transactions.get(0);
                    cVar4.N.put(str7, wallettransaction);
                    jp7Var.a(wallettransaction);
                    break;
                } else {
                    jp7Var.a(null);
                    break;
                }
            case 16:
                nu0 nu0Var = (nu0) this.b;
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                u45 u45Var2 = (u45) obj;
                String str10 = (String) obj2;
                if (u45Var2 == null) {
                    c.m("decrypting transaction comment, failed to get secret phrase");
                    if (str10 == null) {
                        str10 = "NULL_ERROR";
                    }
                    nu0Var.a(null, str10);
                    break;
                } else {
                    try {
                        nu0Var.a(WalletEngine2.decryptComment(u45Var2, str8, str9), null);
                        break;
                    } catch (Exception e) {
                        c.n("failed to decrypt comment", e);
                        nu0Var.a(null, e.getMessage() != null ? e.getMessage() : "NULL_ERROR");
                        return;
                    }
                }
            case 17:
                c cVar5 = (c) this.b;
                ux1 ux1Var = (ux1) this.c;
                TL_wallet.enableBackup enablebackup = (TL_wallet.enableBackup) this.d;
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj;
                String str11 = (String) obj2;
                if (importedWalletProof == null) {
                    if (str11 == null) {
                        str11 = "NULL_ERROR";
                    }
                    ux1Var.a(str11);
                    break;
                } else {
                    TL_wallet.walletOwnershipProof walletownershipproof = new TL_wallet.walletOwnershipProof();
                    enablebackup.proof = walletownershipproof;
                    walletownershipproof.timestamp = importedWalletProof.timestamp;
                    walletownershipproof.signature = importedWalletProof.signature;
                    ConnectionsManager.getInstance(cVar5.a).sendRequestTyped(enablebackup, new ic((byte) 0), new af2(cVar5, ux1Var, b2));
                    break;
                }
            case 18:
                c cVar6 = (c) this.b;
                kxc kxcVar = (kxc) this.c;
                r45 r45Var = (r45) this.d;
                u45 u45Var3 = (u45) obj;
                String str12 = (String) obj2;
                int i4 = cVar6.a;
                if (u45Var3 == null) {
                    c.m("disable backup: no current phrase ".concat(str12 == null ? "NULL_ERROR" : str12));
                    if (str12 == null) {
                        str12 = "NULL_ERROR";
                    }
                    kxcVar.a(str12);
                    break;
                } else {
                    c.S("disable backup: ready!");
                    if (cVar6.b == null) {
                        c.m("disable backup: no engine");
                        kxcVar.a("NULL_ENGINE");
                        break;
                    } else {
                        String y2 = cVar6.y();
                        byte[] E = cVar6.E();
                        if (TextUtils.isEmpty(y2)) {
                            c.m("disable backup: empty address");
                            kxcVar.a("NULL_ADDRESS");
                            break;
                        } else if (E == null || E.length <= 0) {
                            c.m("disable backup: no public key");
                            kxcVar.a("NULL_PUBLIC_KEY");
                            break;
                        } else {
                            try {
                                u45 b5 = r45Var.b.b();
                                b H = cVar6.H();
                                TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                                wallettransaction2.key_change = true;
                                wallettransaction2.incoming = false;
                                wallettransaction2.pending = true;
                                wallettransaction2.comment = null;
                                wallettransaction2.comment_encrypted = false;
                                wallettransaction2.date = ConnectionsManager.getInstance(i4).getCurrentTime();
                                wallettransaction2.amount = 0L;
                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress = new TL_wallet.walletTransactionPeerAddress();
                                wallettransactionpeeraddress.address = y2;
                                wallettransaction2.peer = wallettransactionpeeraddress;
                                co1 co1Var = new co1(cVar6, b5, wallettransaction2, H, (byte) 23);
                                TL_wallet.sendTransfer sendtransfer = r45Var.a;
                                wallettransaction2.gasless = sendtransfer.data_gasless != null;
                                wallettransaction2.random_id = sendtransfer.random_id;
                                wallettransaction2.gaslessMessageBodyHash = sendtransfer.gaslessMessageBodyHash;
                                wallettransaction2.normalMessageBodyHash = sendtransfer.normalMessageBodyHash;
                                cVar6.p.add(0, wallettransaction2);
                                H.l();
                                H.j();
                                cVar6.d0();
                                kxcVar.a(null);
                                c.S("disable backup: prepared sendTransfer, sending");
                                ConnectionsManager.getInstance(i4).sendRequestTyped(r45Var.a, new ic((byte) 0), new rm1(cVar6, co1Var, r45Var, b5, wallettransaction2, (byte) 3));
                                break;
                            } catch (IllegalStateException unused) {
                                kxcVar.a("CANCELLED");
                                return;
                            }
                        }
                    }
                }
                break;
            case 19:
                hl.d3(new ly4(this.b, obj, this.c, this.d, obj2, (byte) 1));
                break;
            case 20:
                a75 a75Var = (a75) this.b;
                x65 x65Var = (x65) this.c;
                c55 c55Var = (c55) this.d;
                TLRPC.Bool bool3 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                a75Var.getClass();
                Arrays.fill(x65Var.b, (byte) 0);
                c55Var.a((tL_error6 == null && (bool3 instanceof TLRPC.TL_boolTrue)) ? null : a75.z(tL_error6, "submitConnectResult"));
                if (a75Var.e < 0) {
                    a75Var.e = a75Var.f.sendRequestTyped(new TL_wallet.tonConnectGetSessions(), new ic((byte) 0), new iv4(a75Var, b));
                    break;
                }
                break;
            case 21:
                a75 a75Var2 = (a75) this.b;
                w65 w65Var = (w65) this.c;
                q72 q72Var = (q72) this.d;
                TL_wallet.walletTransaction wallettransaction3 = (TL_wallet.walletTransaction) obj;
                Object obj3 = (String) obj2;
                a75Var2.getClass();
                w65Var.p = (w65Var.n || a75Var2.i(w65Var) || !a75Var2.A(w65Var) || wallettransaction3 == null || !wallettransaction3.traceSucceeded || wallettransaction3.traceIncomplete) ? false : true;
                q72Var.a(wallettransaction3, obj3);
                break;
            case 22:
                np7 np7Var = (np7) this.b;
                String str13 = (String) this.c;
                qf7 qf7Var = (qf7) this.d;
                Boolean bool4 = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool4.booleanValue()) {
                        np7Var.a().m(str13, false);
                    }
                    qf7Var.run();
                    n01.p(str13);
                    break;
                }
                break;
            case 23:
                boolean[] zArr2 = (boolean[]) this.b;
                qf7 qf7Var2 = (qf7) this.c;
                st7 st7Var = (st7) this.d;
                TL_wallet.walletTransaction wallettransaction4 = (TL_wallet.walletTransaction) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    hl.r(qf7Var2);
                    if (wallettransaction4 != null) {
                        long j6 = wallettransaction4.fee;
                        if (j6 > 0) {
                            j = j6;
                            st7Var.a(Long.valueOf(j));
                            break;
                        }
                    }
                    j = 0;
                    st7Var.a(Long.valueOf(j));
                }
                break;
            case 24:
                pva pvaVar = (pva) this.b;
                ggc ggcVar3 = (ggc) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                TL_stars.StarGiftOnchainSalePayload starGiftOnchainSalePayload = (TL_stars.StarGiftOnchainSalePayload) obj;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                if (pvaVar != null) {
                    pvaVar.a(Boolean.FALSE);
                }
                if (starGiftOnchainSalePayload instanceof TL_stars.TL_payments_starGiftOnchainSalePayload) {
                    TL_stars.TL_payments_starGiftOnchainSalePayload tL_payments_starGiftOnchainSalePayload = (TL_stars.TL_payments_starGiftOnchainSalePayload) starGiftOnchainSalePayload;
                    if (!TextUtils.isEmpty(tL_payments_starGiftOnchainSalePayload.nft_address)) {
                        long j7 = tL_payments_starGiftOnchainSalePayload.amount;
                        if (j7 > 0 && (bArr = tL_payments_starGiftOnchainSalePayload.payload) != null && bArr.length > 0 && !tL_payments_starGiftOnchainSalePayload.gasless_available) {
                            s45Var = new s45(tL_payments_starGiftOnchainSalePayload.nft_address, j7, bArr, null, 3);
                            if (s45Var != null) {
                                if (tL_error7 == null) {
                                    tL_error7 = new TLRPC.TL_error();
                                    tL_error7.text = "WALLET_UNSUPPORTED_SEND_MODE";
                                }
                                ggcVar3.a(null, tL_error7);
                                break;
                            } else {
                                s45Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                                s45Var.i = tL_starGiftUnique;
                                s45Var.j = true;
                                ggcVar3.a(s45Var, null);
                                break;
                            }
                        }
                    }
                }
                s45Var = null;
                if (s45Var != null) {
                }
                break;
            case 25:
                nx0 nx0Var = (nx0) this.b;
                TL_account.Passkey passkey = (TL_account.Passkey) this.c;
                String str14 = (String) this.d;
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                if (passkeys != null) {
                    nx0Var.dismiss();
                    int i5 = 0;
                    while (i5 < passkeys.passkeys.size()) {
                        if (TextUtils.equals(passkeys.passkeys.get(i5).id, passkey.id)) {
                            passkeys.passkeys.remove(i5);
                            i5--;
                        }
                        i5++;
                    }
                    e S3 = LaunchActivity.S();
                    if (S3 != null) {
                        PasskeysActivity passkeysActivity = new PasskeysActivity(passkeys.passkeys);
                        S3.presentFragment(passkeysActivity);
                        hl.e3(new co7(passkeysActivity, passkey, (byte) 23), 150L);
                        break;
                    }
                } else if (tL_error8 != null) {
                    new e31(nx0Var.F, nx0Var.J0).f0(str14, false);
                    break;
                }
                break;
            case 26:
                dh9 dh9Var = (dh9) this.b;
                m01 m01Var4 = (m01) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.d;
                m01Var4.b();
                if (((Boolean) obj).booleanValue()) {
                    t62 t62Var = dh9Var.a2;
                    if (t62Var != null) {
                        t62Var.a(tL_starGiftUnique2);
                    }
                    dh9Var.dismiss();
                    break;
                }
                break;
            case 27:
                sya syaVar = (sya) this.b;
                ni5[] ni5VarArr2 = (ni5[]) this.c;
                FrameLayout frameLayout3 = (FrameLayout) this.d;
                View view2 = (View) obj;
                CharSequence charSequence2 = (CharSequence) obj2;
                ni5 ni5Var3 = ni5VarArr2[0];
                if (ni5Var3 != null) {
                    ni5Var3.f(true);
                }
                SpannableStringBuilder S22 = hl.S2(charSequence2);
                float x2 = ((View) ((View) view2.getParent()).getParent()).getX() + ((View) view2.getParent()).getX() + view2.getX();
                float y3 = ((View) ((View) view2.getParent()).getParent()).getY() + ((View) view2.getParent()).getY() + view2.getY();
                if (view2 instanceof z41) {
                    Layout layout2 = ((z41) view2).getLayout();
                    CharSequence text2 = layout2.getText();
                    if (text2 instanceof Spanned) {
                        Spanned spanned2 = (Spanned) text2;
                        a51[] a51VarArr2 = (a51[]) spanned2.getSpans(0, text2.length(), a51.class);
                        if (a51VarArr2.length > 0 && (a51Var2 = a51VarArr2[0]) != null) {
                            x2 = layout2.getPrimaryHorizontal(spanned2.getSpanStart(a51Var2)) + (a51VarArr2[0].a() / 2) + x2;
                            y3 += layout2.getLineTop(layout2.getLineForOffset(r11));
                        }
                    }
                }
                ni5 ni5Var4 = new ni5(syaVar.getContext(), 3);
                ni5VarArr2[0] = ni5Var4;
                ni5Var4.q(true);
                ni5Var4.n(11.0f, 8.0f, 11.0f, 7.0f);
                ni5Var4.r(10.0f);
                ni5Var4.u(S22);
                ni5Var4.r0 = new ug(ni5Var4, (byte) 9);
                ni5Var4.setTranslationY((-hl.M(100.0f)) + y3);
                ni5Var4.h = hl.M(300.0f);
                ni5Var4.setPadding(hl.M(4.0f), hl.M(4.0f), hl.M(4.0f), hl.M(4.0f));
                ni5Var4.p(0.0f, x2 - hl.M(4.0f));
                frameLayout3.addView(ni5Var4, rwe.e(-1, 100, 55));
                ni5Var4.w();
                break;
            case 28:
                otc otcVar = (otc) this.b;
                c cVar7 = (c) this.c;
                ConnectionsManager connectionsManager = (ConnectionsManager) this.d;
                Vector vector = (Vector) obj;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) obj2;
                if (vector == null) {
                    if (tL_error9 == null || (str2 = tL_error9.text) == null) {
                        str2 = "NULL_ERROR";
                    }
                    otcVar.a(str2);
                    if (tL_error9 != null && (str3 = tL_error9.text) != null) {
                        str = str3;
                    }
                    e31.c0(str);
                    break;
                } else if (vector.objects.size() <= 0) {
                    otcVar.a("NO_PROVIDERS");
                    e31.c0("NO_PROVIDERS");
                    break;
                } else {
                    ArrayList<T> arrayList4 = vector.objects;
                    int size = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj4 = arrayList4.get(i6);
                        i6++;
                        TL_toncenter.onrampProviderInfo onrampproviderinfo2 = (TL_toncenter.onrampProviderInfo) obj4;
                        if (onrampproviderinfo2.supports_base_currencies && (onrampproviderinfo2.crypto_currencies.contains("GRAM") || onrampproviderinfo2.crypto_currencies.contains("gram"))) {
                            onrampproviderinfo = onrampproviderinfo2;
                            if (onrampproviderinfo != null) {
                                otcVar.a("NO_SUITABLE_PROVIDER");
                                e31.c0("NO_SUITABLE_PROVIDER");
                                break;
                            } else {
                                TL_toncenter.createOnrampSession createonrampsession = new TL_toncenter.createOnrampSession();
                                createonrampsession.address = cVar7.y();
                                createonrampsession.crypto_currency = "gram";
                                createonrampsession.base_currency = cVar7.h.g();
                                createonrampsession.provider = onrampproviderinfo.id;
                                connectionsManager.sendRequestTyped(createonrampsession, new ic((byte) 0), new b8b(otcVar, (byte) 12));
                                break;
                            }
                        }
                    }
                    if (onrampproviderinfo != null) {
                    }
                }
                break;
            default:
                nxc nxcVar = (nxc) this.b;
                id idVar4 = (id) this.c;
                c cVar8 = (c) this.d;
                Long l2 = (Long) obj;
                String str15 = (String) obj2;
                idVar4.dismiss();
                if (l2 == null) {
                    e31 b0 = e31.b0(nxcVar);
                    if (str15 == null) {
                        str15 = "NULL_ERROR";
                    }
                    b0.f0(str15, false);
                    break;
                } else {
                    Activity parentActivity = nxcVar.getParentActivity();
                    if (parentActivity != null) {
                        ch2 ch2Var = new ch2(1, nxcVar.getResourceProvider(), parentActivity);
                        int i7 = xrb.i6;
                        hf0 f0 = xrb.f0(nxcVar.getThemedColor(i7), 7, hl.M(12.0f));
                        rsb M = vsb.M(i7);
                        trb resourceProvider = nxcVar.getResourceProvider();
                        ch2Var.setBackground(f0);
                        vsb.j(ch2Var, f0, null, M, resourceProvider);
                        ch2Var.e(xd6.M0(2131742519, null), "", false, false, false);
                        ch2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ch2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (xd6.a0 ? 5 : 3) | 16;
                        ch2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        ch2Var.setPadding(xd6.a0 ? hl.M(4.0f) : 0, hl.M(12.0f), xd6.a0 ? 0 : hl.M(4.0f), hl.M(12.0f));
                        TextView textView = new TextView(parentActivity);
                        textView.setTextSize(1, 14.0f);
                        vsb.X(textView, xrb.j5, nxcVar.getResourceProvider());
                        textView.setGravity(17);
                        int M2 = hl.M(10.0f);
                        int i8 = xrb.a7;
                        ShapeDrawable b02 = xrb.b0(M2, nxcVar.getThemedColor(i8));
                        rsb M3 = vsb.M(i8);
                        trb resourceProvider2 = nxcVar.getResourceProvider();
                        textView.setBackground(b02);
                        vsb.j(textView, b02, M3, null, resourceProvider2);
                        textView.setPadding(hl.M(16.0f), hl.M(12.0f), hl.M(16.0f), hl.M(12.0f));
                        if (l2.longValue() > 0) {
                            i = 0;
                            activity = parentActivity;
                            M0 = xd6.V(null, null, 2131742517, c.r(l2.longValue(), false), cVar8.q(l2.longValue(), true));
                        } else {
                            i = 0;
                            activity = parentActivity;
                            M0 = xd6.M0(2131742518, null);
                        }
                        textView.setText(M0);
                        textView.setVisibility(8);
                        ch2Var.setOnClickListener(new anb(ch2Var, textView, b2));
                        Activity activity2 = activity;
                        LinearLayout l3 = se4.l(activity2, 1);
                        l3.addView(ch2Var, rwe.t(-1, -2, 83, 8, 0, 8, 0));
                        l3.addView(textView, rwe.k(16.0f, 8.0f, 16.0f, 16.0f, -1, -2));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i, nxcVar.getResourceProvider(), activity2);
                        alertDialog$Builder.a.S = xd6.M0(2131742774, null);
                        String M02 = xd6.M0(2131742775, null);
                        id idVar5 = alertDialog$Builder.a;
                        idVar5.U = M02;
                        idVar5.H = (byte) 6;
                        alertDialog$Builder.n(l3);
                        alertDialog$Builder.a.a = hl.M(312.0f);
                        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                        alertDialog$Builder.j(xd6.M0(2131742779, null), new ot((Object) nxcVar, (Object) ch2Var, (Object) cVar8, (Object) l2, (byte) 27));
                        id idVar6 = alertDialog$Builder.a;
                        nxcVar.showDialog(idVar6);
                        TextView textView2 = (TextView) idVar6.c(-1);
                        if (textView2 != null) {
                            vsb.X(textView2, xrb.q7, idVar6.j1);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ p(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ p(c cVar, nu0 nu0Var, String str, String str2) {
        this.a = (byte) 16;
        this.b = nu0Var;
        this.c = str;
        this.d = str2;
    }
}
