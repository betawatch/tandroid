// default package

import android.app.Activity;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.Executor;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_messages_getWebPagePreview;
import org.telegram.tlgen.TLMethod_wallet_enableBackup;
import org.telegram.tlgen.TLMethod_wallet_sendTransfer;
import org.telegram.tlgen.TLMethod_wallet_tonConnectGetSessions;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o implements dyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ o(r18 r18Var, String str, vn7 vn7Var, Activity activity) {
        this.a = (byte) 23;
        this.b = r18Var;
        this.c = str;
        this.d = vn7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0993  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x023b  */
    @Override // dyc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        e T;
        c81 c81Var;
        long j;
        we5 we5Var;
        byte[] bArr;
        c81 c81Var2;
        int i = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        switch (this.a) {
            case 0:
                a1 a1Var = (a1) this.b;
                l31 l31Var = (l31) this.c;
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) this.d;
                l31Var.c(false);
                vd T1 = pq7.v1(a1Var.a).T1();
                T1.b.remove(tL_aiComposeTone);
                T1.d();
                T1.c();
                a1Var.r1();
                break;
            case 1:
                e0 e0Var = (e0) this.b;
                h8c h8cVar = (h8c) this.c;
                TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                e0Var.Z1.setLoading(false);
                if (tL_error != null) {
                    boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(tL_error.text);
                    FrameLayout frameLayout = e0Var.Y1;
                    if (equalsIgnoreCase) {
                        a1.n1(new d61(frameLayout, h8cVar), e0Var.a);
                        break;
                    } else {
                        j19.v(frameLayout, h8cVar, tL_error, false);
                        break;
                    }
                } else {
                    vd T12 = pq7.v1(e0Var.a).T1();
                    ArrayList arrayList = T12.b;
                    if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                        long j2 = ((TL_aicompose.TL_aiComposeTone) aiComposeTone).id;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if ((arrayList.get(i2) instanceof TL_aicompose.TL_aiComposeTone) && ((TL_aicompose.TL_aiComposeTone) arrayList.get(i2)).id == j2) {
                                e0Var.dismiss();
                                T = LaunchActivity.T();
                                if (T == null) {
                                    d61.b0(T).p(aiComposeTone.emoji_id, xo6.M0(2131754955, null), xo6.a0(null, null, 2131754956, aiComposeTone.title)).j();
                                    break;
                                }
                            }
                        }
                    }
                    arrayList.add(0, aiComposeTone);
                    T12.d();
                    T12.c();
                    e0Var.dismiss();
                    T = LaunchActivity.T();
                    if (T == null) {
                    }
                }
                break;
            case 2:
                r0 r0Var = (r0) this.b;
                l31 l31Var2 = (l31) this.c;
                ef efVar = (ef) this.d;
                l31Var2.c(false);
                efVar.dismiss();
                r0Var.dismiss();
                vd T13 = pq7.v1(r0Var.a).T1();
                T13.b.remove(r0Var.d2);
                T13.d();
                T13.c();
                break;
            case 3:
                v10 v10Var = (v10) this.b;
                ws5[] ws5VarArr = (ws5[]) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                View view = (View) obj;
                CharSequence charSequence = (CharSequence) obj2;
                ws5 ws5Var = ws5VarArr[0];
                if (ws5Var != null) {
                    ws5Var.f(true);
                }
                SpannableStringBuilder V2 = cn.V2(charSequence);
                float x = ((View) ((View) view.getParent()).getParent()).getX() + ((View) view.getParent()).getX() + view.getX();
                float y = ((View) ((View) view.getParent()).getParent()).getY() + ((View) view.getParent()).getY() + view.getY();
                if (view instanceof b81) {
                    Layout layout = ((b81) view).getLayout();
                    CharSequence text = layout.getText();
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        c81[] c81VarArr = (c81[]) spanned.getSpans(0, text.length(), c81.class);
                        if (c81VarArr.length > 0 && (c81Var = c81VarArr[0]) != null) {
                            x += layout.getPrimaryHorizontal(spanned.getSpanStart(c81Var)) + (c81VarArr[0].a() / 2);
                            y += layout.getLineTop(layout.getLineForOffset(r9));
                        }
                    }
                }
                ws5 ws5Var2 = new ws5(v10Var.getContext(), 3);
                ws5VarArr[0] = ws5Var2;
                ws5Var2.r(true);
                ws5Var2.o(11.0f, 8.0f, 11.0f, 7.0f);
                ws5Var2.s(10.0f);
                ws5Var2.v(V2);
                ws5Var2.u0 = new pi(ws5Var2, r2 ? (byte) 1 : (byte) 0);
                ws5Var2.setTranslationY((-cn.M(100.0f)) + y);
                ws5Var2.h = cn.M(300.0f);
                ws5Var2.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
                ws5Var2.q(0.0f, x - cn.M(4.0f));
                frameLayout2.addView(ws5Var2, mgf.e(-1, 100, 55));
                ws5Var2.y();
                break;
            case 4:
                my0 my0Var = (my0) this.b;
                jy0 jy0Var = (jy0) this.c;
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.d;
                String str = (String) obj;
                ArrayList arrayList2 = (ArrayList) obj2;
                if (TextUtils.isEmpty(str)) {
                    my0Var.u(jy0Var, "prepared_message_sent", null);
                    px0 px0Var = my0Var.c;
                    if (px0Var != null) {
                        px0Var.c();
                    }
                    cn.h3(new a30(botWebViewContainer$BotWebViewProxy, arrayList2, (byte) 22), 500L);
                    break;
                } else {
                    my0Var.u(jy0Var, "prepared_message_failed", my0.x(str, "error"));
                    break;
                }
            case 5:
                float[] fArr = (float[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                om7 om7Var = (om7) this.d;
                fArr[0] = ((Float) obj).floatValue();
                zArr[0] = ((Boolean) obj2).booleanValue();
                cn.r(om7Var);
                cn.g3(om7Var);
                break;
            case 6:
                yx1 yx1Var = (yx1) this.b;
                TLMethod_messages_getWebPagePreview tLMethod_messages_getWebPagePreview = (TLMethod_messages_getWebPagePreview) this.c;
                nq1 nq1Var = (nq1) this.d;
                Boolean bool = (Boolean) obj;
                TLRPC.WebPage webPage = (TLRPC.WebPage) obj2;
                yx1Var.getClass();
                if (bool.booleanValue() && !(webPage instanceof TLRPC.TL_webPagePending)) {
                    Iterator it = yx1Var.tc.keySet().iterator();
                    while (it.hasNext() && yx1Var.tc.size() > 5) {
                        it.next();
                        it.remove();
                    }
                    yx1Var.tc.put(tLMethod_messages_getWebPagePreview.message, webPage);
                }
                nq1Var.a(bool, webPage);
                break;
            case 7:
                ((ConnectionsManager) this.b).lambda$sendRequestTypedAndProcessUpdates$5((Executor) this.c, (dyc) this.d, (TLRPC.Updates) obj, (TLRPC.TL_error) obj2);
                break;
            case 8:
                final gq3 gq3Var = (gq3) this.b;
                ll1 ll1Var = (ll1) this.c;
                ef efVar2 = (ef) this.d;
                e eVar = (e) obj;
                final Long l = (Long) obj2;
                gx0 gx0Var = new gx0((Object) gq3Var, (Object) l, (Object) ll1Var, (Object) eVar, (byte) 7);
                se seVar = new se(gq3Var, efVar2, l, (byte) 15);
                final Object[] objArr5 = objArr == true ? 1 : 0;
                kyc kycVar = new kyc() { // from class: xn3
                    @Override // kyc
                    public final void a(Object obj3) {
                        byte b = objArr5;
                        Long l2 = l;
                        switch (b) {
                            case 0:
                                Runnable runnable = (Runnable) obj3;
                                gq3 gq3Var2 = gq3Var;
                                if (gq3Var2.K.bot_admin_rights == null) {
                                    runnable.run();
                                    break;
                                } else {
                                    TLRPC.User a2 = gq3Var2.getMessagesController().a2(Long.valueOf(gq3Var2.L));
                                    pq7 messagesController = gq3Var2.getMessagesController();
                                    long longValue = l2.longValue();
                                    TLRPC.RequestPeerType requestPeerType = gq3Var2.K;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                                    Boolean bool2 = requestPeerType.bot_participant;
                                    messagesController.i5(longValue, a2, tL_chatAdminRights, null, false, gq3Var2, bool2 == null || !bool2.booleanValue(), true, null, runnable, new qf(runnable, (byte) 10));
                                    break;
                                }
                            default:
                                Runnable runnable2 = (Runnable) obj3;
                                gq3 gq3Var3 = gq3Var;
                                if (gq3Var3.K.user_admin_rights == null) {
                                    runnable2.run();
                                    break;
                                } else {
                                    gq3Var3.getMessagesController().i5(l2.longValue(), hwc.h(gq3Var3.getAccountInstance().a).f(), di2.x0(gq3Var3.getMessagesController().N0(l2).admin_rights, gq3Var3.K.user_admin_rights), null, true, gq3Var3, false, true, null, runnable2, new qf(runnable2, (byte) 9));
                                    break;
                                }
                        }
                    }
                };
                final byte b = r2 ? (byte) 1 : (byte) 0;
                Utilities.u(0, gx0Var, seVar, kycVar, new kyc() { // from class: xn3
                    @Override // kyc
                    public final void a(Object obj3) {
                        byte b2 = b;
                        Long l2 = l;
                        switch (b2) {
                            case 0:
                                Runnable runnable = (Runnable) obj3;
                                gq3 gq3Var2 = gq3Var;
                                if (gq3Var2.K.bot_admin_rights == null) {
                                    runnable.run();
                                    break;
                                } else {
                                    TLRPC.User a2 = gq3Var2.getMessagesController().a2(Long.valueOf(gq3Var2.L));
                                    pq7 messagesController = gq3Var2.getMessagesController();
                                    long longValue = l2.longValue();
                                    TLRPC.RequestPeerType requestPeerType = gq3Var2.K;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                                    Boolean bool2 = requestPeerType.bot_participant;
                                    messagesController.i5(longValue, a2, tL_chatAdminRights, null, false, gq3Var2, bool2 == null || !bool2.booleanValue(), true, null, runnable, new qf(runnable, (byte) 10));
                                    break;
                                }
                            default:
                                Runnable runnable2 = (Runnable) obj3;
                                gq3 gq3Var3 = gq3Var;
                                if (gq3Var3.K.user_admin_rights == null) {
                                    runnable2.run();
                                    break;
                                } else {
                                    gq3Var3.getMessagesController().i5(l2.longValue(), hwc.h(gq3Var3.getAccountInstance().a).f(), di2.x0(gq3Var3.getMessagesController().N0(l2).admin_rights, gq3Var3.K.user_admin_rights), null, true, gq3Var3, false, true, null, runnable2, new qf(runnable2, (byte) 9));
                                    break;
                                }
                        }
                    }
                }, new dx0(gq3Var, efVar2, l, ll1Var, eVar, (byte) 5));
                break;
            case 9:
                m55 m55Var = (m55) this.b;
                kyc kycVar2 = (kyc) this.c;
                j55 j55Var = (j55) this.d;
                TL_payments.TL_StarGiftAuctionAcquiredGifts tL_StarGiftAuctionAcquiredGifts = (TL_payments.TL_StarGiftAuctionAcquiredGifts) obj;
                if (tL_StarGiftAuctionAcquiredGifts == null) {
                    kycVar2.a(null);
                    break;
                } else {
                    m55Var.getMessagesController().o4(tL_StarGiftAuctionAcquiredGifts.users, false);
                    m55Var.getMessagesController().h4(tL_StarGiftAuctionAcquiredGifts.chats, false);
                    ArrayList<TL_stars.TL_StarGiftAuctionAcquiredGift> arrayList3 = tL_StarGiftAuctionAcquiredGifts.gifts;
                    j55Var.g = arrayList3;
                    kycVar2.a(arrayList3);
                    break;
                }
            case 10:
                m55 m55Var2 = (m55) this.b;
                j55 j55Var2 = (j55) this.c;
                a10 a10Var = (a10) this.d;
                TLRPC.payments_PaymentResult payments_paymentresult = (TLRPC.payments_PaymentResult) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                j55Var2.f = false;
                if (payments_paymentresult instanceof TLRPC.TL_payments_paymentResult) {
                    Utilities.d.b(new jj2(m55Var2, (TLRPC.TL_payments_paymentResult) payments_paymentresult, (byte) 4));
                    a10Var.a(Boolean.TRUE, null);
                    break;
                } else {
                    Boolean bool2 = Boolean.FALSE;
                    if (tL_error2 != null) {
                        a10Var.a(bool2, tL_error2.text);
                        break;
                    } else {
                        a10Var.a(bool2, null);
                        break;
                    }
                }
            case 11:
                u75 u75Var = (u75) this.b;
                l31 l31Var3 = (l31) this.c;
                ef efVar3 = (ef) this.d;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates != null && tL_error3 == null) {
                    pq7.v1(u75Var.a).d4(updates, false);
                }
                cn.g3(new p75((Object) u75Var, (Object) l31Var3, (Object) efVar3, (Object) updates, (Object) tL_error3, (byte) 0));
                break;
            case 12:
                c cVar = (c) this.b;
                String str2 = (String) this.c;
                dyc dycVar = (dyc) this.d;
                TL_wallet.userAddresses useraddresses = (TL_wallet.userAddresses) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                int i3 = cVar.a;
                if (useraddresses == null || useraddresses.addresses.size() <= 0) {
                    cVar.r0(new se(cVar, dycVar, str2, (byte) 19), str2);
                    break;
                } else {
                    pq7.v1(i3).o4(useraddresses.users, false);
                    et7.a0(i3).q1(useraddresses.users, null, true, true);
                    TL_wallet.walletUserAddress walletuseraddress = useraddresses.addresses.get(0);
                    long j3 = walletuseraddress.user_id;
                    if (j3 != 0) {
                        cVar.P.put(Long.valueOf(j3), walletuseraddress);
                    }
                    cVar.Q.put(walletuseraddress.address, walletuseraddress);
                    dycVar.a(walletuseraddress, tL_error4 != null ? tL_error4.text : null);
                    break;
                }
                break;
            case 13:
                c cVar2 = (c) this.b;
                dyc dycVar2 = (dyc) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                TL_wallet.userAddresses useraddresses2 = (TL_wallet.userAddresses) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (useraddresses2 == null || useraddresses2.addresses.size() <= 0) {
                    dycVar2.a(null, tL_error5 == null ? null : tL_error5.text);
                    break;
                } else {
                    pq7.v1(cVar2.a).o4(useraddresses2.users, false);
                    TL_wallet.walletUserAddress walletuseraddress2 = useraddresses2.addresses.get(0);
                    long j4 = walletuseraddress2.user_id;
                    if (j4 != 0) {
                        long j5 = user.id;
                        if (j4 == j5) {
                            cVar2.P.put(Long.valueOf(j5), walletuseraddress2);
                            cVar2.Q.put(walletuseraddress2.address, walletuseraddress2);
                            dycVar2.a(walletuseraddress2, null);
                            break;
                        }
                    }
                    dycVar2.a(null, tL_error5 == null ? null : tL_error5.text);
                    break;
                }
                break;
            case 14:
                c cVar3 = (c) this.b;
                kyc kycVar3 = (kyc) this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) this.d;
                ye5 ye5Var = (ye5) obj;
                String str3 = (String) obj2;
                if (str3 == null) {
                    if (ye5Var != null) {
                        pf5 pf5Var = cVar3.c;
                        if (pf5Var == null) {
                            kycVar3.a("STORAGE_NULL");
                            break;
                        } else if (TextUtils.equals(pf5Var.c, tL_walletState.address)) {
                            cVar3.c.q(hwc.h(cVar3.a).e(), tL_walletState.public_key, ye5Var, new ww1(ye5Var.b(), kycVar3, (byte) 28));
                            break;
                        } else {
                            kycVar3.a("STORAGE_CHANGED");
                            break;
                        }
                    } else {
                        str3 = "LOCAL_STORAGE_ERROR";
                    }
                }
                kycVar3.a(str3);
                break;
            case 15:
                c cVar4 = (c) this.b;
                n18 n18Var = (n18) this.c;
                String str4 = (String) this.d;
                TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                if (wallettransactions != null && !wallettransactions.transactions.isEmpty()) {
                    TL_wallet.walletTransaction wallettransaction = wallettransactions.transactions.get(0);
                    cVar4.O.put(str4, wallettransaction);
                    n18Var.a(wallettransaction);
                    break;
                } else {
                    n18Var.a(null);
                    break;
                }
            case 16:
                jx0 jx0Var = (jx0) this.b;
                String str5 = (String) this.c;
                String str6 = (String) this.d;
                ye5 ye5Var2 = (ye5) obj;
                String str7 = (String) obj2;
                if (ye5Var2 == null) {
                    c.o("decrypting transaction comment, failed to get secret phrase");
                    jx0Var.a(null, str7 != null ? str7 : "NULL_ERROR");
                    break;
                } else {
                    try {
                        jx0Var.a(WalletEngine2.decryptComment(ye5Var2, str5, str6), null);
                        break;
                    } catch (Exception e) {
                        c.p("failed to decrypt comment", e);
                        jx0Var.a(null, e.getMessage() != null ? e.getMessage() : "NULL_ERROR");
                        return;
                    }
                }
            case 17:
                c cVar5 = (c) this.b;
                ww1 ww1Var = (ww1) this.c;
                TLMethod_wallet_enableBackup tLMethod_wallet_enableBackup = (TLMethod_wallet_enableBackup) this.d;
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj;
                String str8 = (String) obj2;
                if (importedWalletProof == null) {
                    ww1Var.a(str8 != null ? str8 : "NULL_ERROR");
                    break;
                } else {
                    TL_wallet.walletOwnershipProof walletownershipproof = new TL_wallet.walletOwnershipProof();
                    tLMethod_wallet_enableBackup.proof = walletownershipproof;
                    walletownershipproof.timestamp = importedWalletProof.timestamp;
                    walletownershipproof.signature = importedWalletProof.signature;
                    ConnectionsManager.getInstance(cVar5.a).sendRequestTyped(tLMethod_wallet_enableBackup, new oc(objArr2 == true ? 1 : 0), new ej2((Object) cVar5, (Object) ww1Var, (byte) 20));
                    break;
                }
            case 18:
                c cVar6 = (c) this.b;
                tgd tgdVar = (tgd) this.c;
                ve5 ve5Var = (ve5) this.d;
                ye5 ye5Var3 = (ye5) obj;
                String str9 = (String) obj2;
                int i4 = cVar6.a;
                if (ye5Var3 == null) {
                    c.o("disable backup: no current phrase ".concat(str9 == null ? "NULL_ERROR" : str9));
                    tgdVar.a(str9 != null ? str9 : "NULL_ERROR");
                    break;
                } else {
                    c.V("disable backup: ready!");
                    if (cVar6.b == null) {
                        c.o("disable backup: no engine");
                        tgdVar.a("NULL_ENGINE");
                        break;
                    } else {
                        String A = cVar6.A();
                        byte[] G = cVar6.G();
                        if (TextUtils.isEmpty(A)) {
                            c.o("disable backup: empty address");
                            tgdVar.a("NULL_ADDRESS");
                            break;
                        } else if (G == null || G.length <= 0) {
                            c.o("disable backup: no public key");
                            tgdVar.a("NULL_PUBLIC_KEY");
                            break;
                        } else {
                            try {
                                ye5 b2 = ve5Var.b.b();
                                b J = cVar6.J();
                                TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                                wallettransaction2.key_change = true;
                                wallettransaction2.incoming = false;
                                wallettransaction2.pending = true;
                                wallettransaction2.comment = null;
                                wallettransaction2.comment_encrypted = false;
                                wallettransaction2.date = ConnectionsManager.getInstance(i4).getCurrentTime();
                                wallettransaction2.amount = 0L;
                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress = new TL_wallet.walletTransactionPeerAddress();
                                wallettransactionpeeraddress.address = A;
                                wallettransaction2.peer = wallettransactionpeeraddress;
                                dr1 dr1Var = new dr1(cVar6, b2, wallettransaction2, J, (byte) 22);
                                TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer = ve5Var.a;
                                wallettransaction2.gasless = tLMethod_wallet_sendTransfer.data_gasless != null;
                                wallettransaction2.random_id = tLMethod_wallet_sendTransfer.random_id;
                                wallettransaction2.gaslessMessageBodyHash = tLMethod_wallet_sendTransfer.gaslessMessageBodyHash;
                                wallettransaction2.normalMessageBodyHash = tLMethod_wallet_sendTransfer.normalMessageBodyHash;
                                cVar6.p.add(0, wallettransaction2);
                                J.l();
                                J.j();
                                cVar6.g0();
                                tgdVar.a(null);
                                c.V("disable backup: prepared sendTransfer, sending");
                                ConnectionsManager.getInstance(i4).sendRequestTyped(ve5Var.a, new oc(objArr3 == true ? 1 : 0), new qp1(cVar6, dr1Var, ve5Var, b2, wallettransaction2, (byte) 3));
                                break;
                            } catch (IllegalStateException unused) {
                                tgdVar.a("CANCELLED");
                                return;
                            }
                        }
                    }
                }
                break;
            case 19:
                cn.g3(new p75(this.b, obj, this.c, this.d, obj2, (byte) 2));
                break;
            case 20:
                fh5 fh5Var = (fh5) this.b;
                ch5 ch5Var = (ch5) this.c;
                je5 je5Var = (je5) this.d;
                TLRPC.Bool bool3 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                fh5Var.getClass();
                Arrays.fill(ch5Var.b, (byte) 0);
                je5Var.a((tL_error6 == null && (bool3 instanceof TLRPC.TL_boolTrue)) ? null : fh5.z(tL_error6, "submitConnectResult"));
                if (fh5Var.e < 0) {
                    fh5Var.e = fh5Var.f.sendRequestTyped(new TLMethod_wallet_tonConnectGetSessions(), new oc(objArr4 == true ? 1 : 0), new o35((Object) fh5Var, (byte) 8));
                    break;
                }
                break;
            case 21:
                fh5 fh5Var2 = (fh5) this.b;
                bh5 bh5Var = (bh5) this.c;
                fb2 fb2Var = (fb2) this.d;
                TL_wallet.walletTransaction wallettransaction3 = (TL_wallet.walletTransaction) obj;
                Object obj3 = (String) obj2;
                fh5Var2.getClass();
                bh5Var.p = (bh5Var.n || fh5Var2.i(bh5Var) || !fh5Var2.A(bh5Var) || wallettransaction3 == null || !wallettransaction3.traceSucceeded || wallettransaction3.traceIncomplete) ? false : true;
                fb2Var.a(wallettransaction3, obj3);
                break;
            case 22:
                ((iu6) this.b).w((String) this.c, (TL_account.inputSimInfo) obj, (TL_account.inputSimStatus) obj2, (String) this.d, true);
                break;
            case 23:
                r18 r18Var = (r18) this.b;
                String str10 = (String) this.c;
                vn7 vn7Var = (vn7) this.d;
                Boolean bool4 = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool4.booleanValue()) {
                        r18Var.a().m(str10, false);
                    }
                    vn7Var.run();
                    m31.p(str10);
                    break;
                }
                break;
            case 24:
                boolean[] zArr2 = (boolean[]) this.b;
                vn7 vn7Var2 = (vn7) this.c;
                p68 p68Var = (p68) this.d;
                TL_wallet.walletTransaction wallettransaction4 = (TL_wallet.walletTransaction) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    cn.r(vn7Var2);
                    if (wallettransaction4 != null) {
                        long j6 = wallettransaction4.fee;
                        if (j6 > 0) {
                            j = j6;
                            p68Var.a(Long.valueOf(j));
                            break;
                        }
                    }
                    j = 0;
                    p68Var.a(Long.valueOf(j));
                }
                break;
            case 25:
                ibb ibbVar = (ibb) this.b;
                dyc dycVar3 = (dyc) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                TL_stars.StarGiftOnchainSalePayload starGiftOnchainSalePayload = (TL_stars.StarGiftOnchainSalePayload) obj;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                if (ibbVar != null) {
                    ibbVar.a(Boolean.FALSE);
                }
                if (starGiftOnchainSalePayload instanceof TL_stars.TL_payments_starGiftOnchainSalePayload) {
                    TL_stars.TL_payments_starGiftOnchainSalePayload tL_payments_starGiftOnchainSalePayload = (TL_stars.TL_payments_starGiftOnchainSalePayload) starGiftOnchainSalePayload;
                    if (!TextUtils.isEmpty(tL_payments_starGiftOnchainSalePayload.nft_address)) {
                        long j7 = tL_payments_starGiftOnchainSalePayload.amount;
                        if (j7 > 0 && (bArr = tL_payments_starGiftOnchainSalePayload.payload) != null && bArr.length > 0 && !tL_payments_starGiftOnchainSalePayload.gasless_available) {
                            we5Var = new we5(tL_payments_starGiftOnchainSalePayload.nft_address, j7, bArr, null, 3);
                            if (we5Var != null) {
                                if (tL_error7 == null) {
                                    tL_error7 = new TLRPC.TL_error();
                                    tL_error7.text = "WALLET_UNSUPPORTED_SEND_MODE";
                                }
                                dycVar3.a(null, tL_error7);
                                break;
                            } else {
                                we5Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                                we5Var.i = tL_starGiftUnique;
                                we5Var.j = true;
                                dycVar3.a(we5Var, null);
                                break;
                            }
                        }
                    }
                }
                we5Var = null;
                if (we5Var != null) {
                }
                break;
            case 26:
                i01 i01Var = (i01) this.b;
                TL_account.Passkey passkey = (TL_account.Passkey) this.c;
                String str11 = (String) this.d;
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                if (passkeys != null) {
                    i01Var.dismiss();
                    while (i < passkeys.passkeys.size()) {
                        if (TextUtils.equals(passkeys.passkeys.get(i).id, passkey.id)) {
                            passkeys.passkeys.remove(i);
                            i--;
                        }
                        i++;
                    }
                    e T2 = LaunchActivity.T();
                    if (T2 != null) {
                        PasskeysActivity passkeysActivity = new PasskeysActivity(passkeys.passkeys);
                        T2.presentFragment(passkeysActivity);
                        cn.h3(new d28(passkeysActivity, passkey, (byte) 21), 150L);
                        break;
                    }
                } else if (tL_error8 != null) {
                    new d61(i01Var.H, i01Var.K0).f0(str11, false);
                    break;
                }
                break;
            case 27:
                yu9 yu9Var = (yu9) this.b;
                l31 l31Var4 = (l31) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.d;
                l31Var4.b();
                if (((Boolean) obj).booleanValue()) {
                    yu9Var.S1.d.s(tL_starGiftUnique2);
                    ga2 ga2Var = yu9Var.c2;
                    if (ga2Var != null) {
                        ga2Var.a(tL_starGiftUnique2);
                    }
                    yu9Var.dismiss();
                    break;
                }
                break;
            case 28:
                meb mebVar = (meb) this.b;
                ws5[] ws5VarArr2 = (ws5[]) this.c;
                FrameLayout frameLayout3 = (FrameLayout) this.d;
                View view2 = (View) obj;
                CharSequence charSequence2 = (CharSequence) obj2;
                ws5 ws5Var3 = ws5VarArr2[0];
                if (ws5Var3 != null) {
                    ws5Var3.f(true);
                }
                SpannableStringBuilder V22 = cn.V2(charSequence2);
                float x2 = ((View) ((View) view2.getParent()).getParent()).getX() + ((View) view2.getParent()).getX() + view2.getX();
                float y2 = ((View) ((View) view2.getParent()).getParent()).getY() + ((View) view2.getParent()).getY() + view2.getY();
                if (view2 instanceof b81) {
                    Layout layout2 = ((b81) view2).getLayout();
                    CharSequence text2 = layout2.getText();
                    if (text2 instanceof Spanned) {
                        Spanned spanned2 = (Spanned) text2;
                        c81[] c81VarArr2 = (c81[]) spanned2.getSpans(0, text2.length(), c81.class);
                        if (c81VarArr2.length > 0 && (c81Var2 = c81VarArr2[0]) != null) {
                            x2 = layout2.getPrimaryHorizontal(spanned2.getSpanStart(c81Var2)) + (c81VarArr2[0].a() / 2) + x2;
                            y2 += layout2.getLineTop(layout2.getLineForOffset(r7));
                        }
                    }
                }
                ws5 ws5Var4 = new ws5(mebVar.getContext(), 3);
                ws5VarArr2[0] = ws5Var4;
                ws5Var4.r(true);
                ws5Var4.o(11.0f, 8.0f, 11.0f, 7.0f);
                ws5Var4.s(10.0f);
                ws5Var4.v(V22);
                ws5Var4.u0 = new pi(ws5Var4, (byte) 9);
                ws5Var4.setTranslationY((-cn.M(100.0f)) + y2);
                ws5Var4.h = cn.M(300.0f);
                ws5Var4.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
                ws5Var4.q(0.0f, x2 - cn.M(4.0f));
                frameLayout3.addView(ws5Var4, mgf.e(-1, 100, 55));
                ws5Var4.y();
                break;
            default:
                Activity activity = (Activity) this.b;
                String str12 = (String) this.c;
                h8c h8cVar2 = (h8c) this.d;
                TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) obj;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) obj2;
                if (tL_collectibleInfo != null) {
                    h05.b(activity, str12, tL_collectibleInfo, h8cVar2);
                    break;
                } else {
                    nxc.j(d61.Y(), tL_error9 != null ? tL_error9.text : null);
                    break;
                }
        }
    }

    public /* synthetic */ o(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ o(c cVar, jx0 jx0Var, String str, String str2) {
        this.a = (byte) 16;
        this.b = jx0Var;
        this.c = str;
        this.d = str2;
    }
}
