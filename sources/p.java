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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p implements vpc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ p(hv7 hv7Var, String str, ki7 ki7Var, Activity activity) {
        this.a = (byte) 23;
        this.b = hv7Var;
        this.c = str;
        this.d = ki7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0993  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x023b  */
    @Override // vpc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        e T;
        i61 i61Var;
        long j;
        h95 h95Var;
        byte[] bArr;
        i61 i61Var2;
        int i = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        switch (this.a) {
            case 0:
                b1 b1Var = (b1) this.b;
                r11 r11Var = (r11) this.c;
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) this.d;
                r11Var.c(false);
                uc S1 = pk7.u1(b1Var.a).S1();
                S1.b.remove(tL_aiComposeTone);
                S1.d();
                S1.c();
                b1Var.r1();
                break;
            case 1:
                f0 f0Var = (f0) this.b;
                k0c k0cVar = (k0c) this.c;
                TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                f0Var.W1.setLoading(false);
                if (tL_error != null) {
                    boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(tL_error.text);
                    FrameLayout frameLayout = f0Var.V1;
                    if (equalsIgnoreCase) {
                        b1.n1(new j41(frameLayout, k0cVar), f0Var.a);
                        break;
                    } else {
                        vu8.v(frameLayout, k0cVar, tL_error, false);
                        break;
                    }
                } else {
                    uc S12 = pk7.u1(f0Var.a).S1();
                    ArrayList arrayList = S12.b;
                    if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                        long j2 = ((TL_aicompose.TL_aiComposeTone) aiComposeTone).id;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if ((arrayList.get(i2) instanceof TL_aicompose.TL_aiComposeTone) && ((TL_aicompose.TL_aiComposeTone) arrayList.get(i2)).id == j2) {
                                f0Var.dismiss();
                                T = LaunchActivity.T();
                                if (T == null) {
                                    j41.b0(T).p(aiComposeTone.emoji_id, wi6.M0(2131754955, null), wi6.a0(null, null, 2131754956, aiComposeTone.title)).j();
                                    break;
                                }
                            }
                        }
                    }
                    arrayList.add(0, aiComposeTone);
                    S12.d();
                    S12.c();
                    f0Var.dismiss();
                    T = LaunchActivity.T();
                    if (T == null) {
                    }
                }
                break;
            case 2:
                s0 s0Var = (s0) this.b;
                r11 r11Var2 = (r11) this.c;
                de deVar = (de) this.d;
                r11Var2.c(false);
                deVar.dismiss();
                s0Var.dismiss();
                uc S13 = pk7.u1(s0Var.a).S1();
                S13.b.remove(s0Var.a2);
                S13.d();
                S13.c();
                break;
            case 3:
                q00 q00Var = (q00) this.b;
                in5[] in5VarArr = (in5[]) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                View view = (View) obj;
                CharSequence charSequence = (CharSequence) obj2;
                in5 in5Var = in5VarArr[0];
                if (in5Var != null) {
                    in5Var.f(true);
                }
                SpannableStringBuilder V2 = bm.V2(charSequence);
                float x = ((View) ((View) view.getParent()).getParent()).getX() + ((View) view.getParent()).getX() + view.getX();
                float y = ((View) ((View) view.getParent()).getParent()).getY() + ((View) view.getParent()).getY() + view.getY();
                if (view instanceof h61) {
                    Layout layout = ((h61) view).getLayout();
                    CharSequence text = layout.getText();
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        i61[] i61VarArr = (i61[]) spanned.getSpans(0, text.length(), i61.class);
                        if (i61VarArr.length > 0 && (i61Var = i61VarArr[0]) != null) {
                            x += layout.getPrimaryHorizontal(spanned.getSpanStart(i61Var)) + (i61VarArr[0].a() / 2);
                            y += layout.getLineTop(layout.getLineForOffset(r9));
                        }
                    }
                }
                in5 in5Var2 = new in5(q00Var.getContext(), 3);
                in5VarArr[0] = in5Var2;
                in5Var2.q(true);
                in5Var2.n(11.0f, 8.0f, 11.0f, 7.0f);
                in5Var2.r(10.0f);
                in5Var2.u(V2);
                in5Var2.r0 = new oh(in5Var2, r2 ? (byte) 1 : (byte) 0);
                in5Var2.setTranslationY((-bm.M(100.0f)) + y);
                in5Var2.h = bm.M(300.0f);
                in5Var2.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
                in5Var2.p(0.0f, x - bm.M(4.0f));
                frameLayout2.addView(in5Var2, n6f.e(-1, 100, 55));
                in5Var2.x();
                break;
            case 4:
                vw0 vw0Var = (vw0) this.b;
                sw0 sw0Var = (sw0) this.c;
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.d;
                String str = (String) obj;
                ArrayList arrayList2 = (ArrayList) obj2;
                if (TextUtils.isEmpty(str)) {
                    vw0Var.u(sw0Var, "prepared_message_sent", null);
                    yv0 yv0Var = vw0Var.c;
                    if (yv0Var != null) {
                        yv0Var.c();
                    }
                    bm.h3(new d40(botWebViewContainer$BotWebViewProxy, arrayList2, (byte) 20), 500L);
                    break;
                } else {
                    vw0Var.u(sw0Var, "prepared_message_failed", vw0.x(str, "error"));
                    break;
                }
            case 5:
                float[] fArr = (float[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                og7 og7Var = (og7) this.d;
                fArr[0] = ((Float) obj).floatValue();
                zArr[0] = ((Boolean) obj2).booleanValue();
                bm.r(og7Var);
                bm.g3(og7Var);
                break;
            case 6:
                zv1 zv1Var = (zv1) this.b;
                TLMethod_messages_getWebPagePreview tLMethod_messages_getWebPagePreview = (TLMethod_messages_getWebPagePreview) this.c;
                vo1 vo1Var = (vo1) this.d;
                Boolean bool = (Boolean) obj;
                TLRPC.WebPage webPage = (TLRPC.WebPage) obj2;
                zv1Var.getClass();
                if (bool.booleanValue() && !(webPage instanceof TLRPC.TL_webPagePending)) {
                    Iterator it = zv1Var.qc.keySet().iterator();
                    while (it.hasNext() && zv1Var.qc.size() > 5) {
                        it.next();
                        it.remove();
                    }
                    zv1Var.qc.put(tLMethod_messages_getWebPagePreview.message, webPage);
                }
                vo1Var.a(bool, webPage);
                break;
            case 7:
                ((ConnectionsManager) this.b).lambda$sendRequestTypedAndProcessUpdates$5((Executor) this.c, (vpc) this.d, (TLRPC.Updates) obj, (TLRPC.TL_error) obj2);
                break;
            case 8:
                final om3 om3Var = (om3) this.b;
                pj1 pj1Var = (pj1) this.c;
                de deVar2 = (de) this.d;
                e eVar = (e) obj;
                final Long l = (Long) obj2;
                pv0 pv0Var = new pv0((Object) om3Var, (Object) l, (Object) pj1Var, (Object) eVar, (byte) 7);
                rd rdVar = new rd(om3Var, deVar2, l, (byte) 15);
                final Object[] objArr5 = objArr == true ? 1 : 0;
                cqc cqcVar = new cqc() { // from class: ek3
                    @Override // cqc
                    public final void a(Object obj3) {
                        byte b = objArr5;
                        Long l2 = l;
                        switch (b) {
                            case 0:
                                Runnable runnable = (Runnable) obj3;
                                om3 om3Var2 = om3Var;
                                if (om3Var2.H.bot_admin_rights == null) {
                                    runnable.run();
                                    break;
                                } else {
                                    TLRPC.User Z1 = om3Var2.getMessagesController().Z1(Long.valueOf(om3Var2.I));
                                    pk7 messagesController = om3Var2.getMessagesController();
                                    long longValue = l2.longValue();
                                    TLRPC.RequestPeerType requestPeerType = om3Var2.H;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                                    Boolean bool2 = requestPeerType.bot_participant;
                                    messagesController.g5(longValue, Z1, tL_chatAdminRights, null, false, om3Var2, bool2 == null || !bool2.booleanValue(), true, null, runnable, new oe(runnable, (byte) 10));
                                    break;
                                }
                            default:
                                Runnable runnable2 = (Runnable) obj3;
                                om3 om3Var3 = om3Var;
                                if (om3Var3.H.user_admin_rights == null) {
                                    runnable2.run();
                                    break;
                                } else {
                                    om3Var3.getMessagesController().g5(l2.longValue(), znc.h(om3Var3.getAccountInstance().a).f(), xf2.q0(om3Var3.getMessagesController().M0(l2).admin_rights, om3Var3.H.user_admin_rights), null, true, om3Var3, false, true, null, runnable2, new oe(runnable2, (byte) 9));
                                    break;
                                }
                        }
                    }
                };
                final byte b = r2 ? (byte) 1 : (byte) 0;
                Utilities.u(0, pv0Var, rdVar, cqcVar, new cqc() { // from class: ek3
                    @Override // cqc
                    public final void a(Object obj3) {
                        byte b2 = b;
                        Long l2 = l;
                        switch (b2) {
                            case 0:
                                Runnable runnable = (Runnable) obj3;
                                om3 om3Var2 = om3Var;
                                if (om3Var2.H.bot_admin_rights == null) {
                                    runnable.run();
                                    break;
                                } else {
                                    TLRPC.User Z1 = om3Var2.getMessagesController().Z1(Long.valueOf(om3Var2.I));
                                    pk7 messagesController = om3Var2.getMessagesController();
                                    long longValue = l2.longValue();
                                    TLRPC.RequestPeerType requestPeerType = om3Var2.H;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                                    Boolean bool2 = requestPeerType.bot_participant;
                                    messagesController.g5(longValue, Z1, tL_chatAdminRights, null, false, om3Var2, bool2 == null || !bool2.booleanValue(), true, null, runnable, new oe(runnable, (byte) 10));
                                    break;
                                }
                            default:
                                Runnable runnable2 = (Runnable) obj3;
                                om3 om3Var3 = om3Var;
                                if (om3Var3.H.user_admin_rights == null) {
                                    runnable2.run();
                                    break;
                                } else {
                                    om3Var3.getMessagesController().g5(l2.longValue(), znc.h(om3Var3.getAccountInstance().a).f(), xf2.q0(om3Var3.getMessagesController().M0(l2).admin_rights, om3Var3.H.user_admin_rights), null, true, om3Var3, false, true, null, runnable2, new oe(runnable2, (byte) 9));
                                    break;
                                }
                        }
                    }
                }, new mv0(om3Var, deVar2, l, pj1Var, eVar, (byte) 5));
                break;
            case 9:
                l05 l05Var = (l05) this.b;
                cqc cqcVar2 = (cqc) this.c;
                i05 i05Var = (i05) this.d;
                TL_payments.TL_StarGiftAuctionAcquiredGifts tL_StarGiftAuctionAcquiredGifts = (TL_payments.TL_StarGiftAuctionAcquiredGifts) obj;
                if (tL_StarGiftAuctionAcquiredGifts == null) {
                    cqcVar2.a(null);
                    break;
                } else {
                    l05Var.getMessagesController().m4(tL_StarGiftAuctionAcquiredGifts.users, false);
                    l05Var.getMessagesController().f4(tL_StarGiftAuctionAcquiredGifts.chats, false);
                    ArrayList<TL_stars.TL_StarGiftAuctionAcquiredGift> arrayList3 = tL_StarGiftAuctionAcquiredGifts.gifts;
                    i05Var.g = arrayList3;
                    cqcVar2.a(arrayList3);
                    break;
                }
            case 10:
                l05 l05Var2 = (l05) this.b;
                i05 i05Var2 = (i05) this.c;
                uz uzVar = (uz) this.d;
                TLRPC.payments_PaymentResult payments_paymentresult = (TLRPC.payments_PaymentResult) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                i05Var2.f = false;
                if (payments_paymentresult instanceof TLRPC.TL_payments_paymentResult) {
                    Utilities.d.b(new ch2(l05Var2, (TLRPC.TL_payments_paymentResult) payments_paymentresult, (byte) 4));
                    uzVar.a(Boolean.TRUE, null);
                    break;
                } else {
                    Boolean bool2 = Boolean.FALSE;
                    if (tL_error2 != null) {
                        uzVar.a(bool2, tL_error2.text);
                        break;
                    } else {
                        uzVar.a(bool2, null);
                        break;
                    }
                }
            case 11:
                s25 s25Var = (s25) this.b;
                r11 r11Var3 = (r11) this.c;
                de deVar3 = (de) this.d;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates != null && tL_error3 == null) {
                    pk7.u1(s25Var.a).b4(updates, false);
                }
                bm.g3(new n25((Object) s25Var, (Object) r11Var3, (Object) deVar3, (Object) updates, (Object) tL_error3, (byte) 0));
                break;
            case 12:
                c cVar = (c) this.b;
                String str2 = (String) this.c;
                vpc vpcVar = (vpc) this.d;
                TL_wallet.userAddresses useraddresses = (TL_wallet.userAddresses) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                int i3 = cVar.a;
                if (useraddresses == null || useraddresses.addresses.size() <= 0) {
                    cVar.r0(new rd(cVar, vpcVar, str2, (byte) 19), str2);
                    break;
                } else {
                    pk7.u1(i3).m4(useraddresses.users, false);
                    en7.a0(i3).q1(useraddresses.users, null, true, true);
                    TL_wallet.walletUserAddress walletuseraddress = useraddresses.addresses.get(0);
                    long j3 = walletuseraddress.user_id;
                    if (j3 != 0) {
                        cVar.P.put(Long.valueOf(j3), walletuseraddress);
                    }
                    cVar.Q.put(walletuseraddress.address, walletuseraddress);
                    vpcVar.a(walletuseraddress, tL_error4 != null ? tL_error4.text : null);
                    break;
                }
                break;
            case 13:
                c cVar2 = (c) this.b;
                vpc vpcVar2 = (vpc) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                TL_wallet.userAddresses useraddresses2 = (TL_wallet.userAddresses) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (useraddresses2 == null || useraddresses2.addresses.size() <= 0) {
                    vpcVar2.a(null, tL_error5 == null ? null : tL_error5.text);
                    break;
                } else {
                    pk7.u1(cVar2.a).m4(useraddresses2.users, false);
                    TL_wallet.walletUserAddress walletuseraddress2 = useraddresses2.addresses.get(0);
                    long j4 = walletuseraddress2.user_id;
                    if (j4 != 0) {
                        long j5 = user.id;
                        if (j4 == j5) {
                            cVar2.P.put(Long.valueOf(j5), walletuseraddress2);
                            cVar2.Q.put(walletuseraddress2.address, walletuseraddress2);
                            vpcVar2.a(walletuseraddress2, null);
                            break;
                        }
                    }
                    vpcVar2.a(null, tL_error5 == null ? null : tL_error5.text);
                    break;
                }
                break;
            case 14:
                c cVar3 = (c) this.b;
                cqc cqcVar3 = (cqc) this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) this.d;
                j95 j95Var = (j95) obj;
                String str3 = (String) obj2;
                if (str3 == null) {
                    if (j95Var != null) {
                        y95 y95Var = cVar3.c;
                        if (y95Var == null) {
                            cqcVar3.a("STORAGE_NULL");
                            break;
                        } else if (TextUtils.equals(y95Var.c, tL_walletState.address)) {
                            cVar3.c.q(znc.h(cVar3.a).e(), tL_walletState.public_key, j95Var, new nx1(j95Var.b(), cqcVar3, (byte) 27));
                            break;
                        } else {
                            cqcVar3.a("STORAGE_CHANGED");
                            break;
                        }
                    } else {
                        str3 = "LOCAL_STORAGE_ERROR";
                    }
                }
                cqcVar3.a(str3);
                break;
            case 15:
                c cVar4 = (c) this.b;
                dv7 dv7Var = (dv7) this.c;
                String str4 = (String) this.d;
                TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                if (wallettransactions != null && !wallettransactions.transactions.isEmpty()) {
                    TL_wallet.walletTransaction wallettransaction = wallettransactions.transactions.get(0);
                    cVar4.O.put(str4, wallettransaction);
                    dv7Var.a(wallettransaction);
                    break;
                } else {
                    dv7Var.a(null);
                    break;
                }
            case 16:
                sv0 sv0Var = (sv0) this.b;
                String str5 = (String) this.c;
                String str6 = (String) this.d;
                j95 j95Var2 = (j95) obj;
                String str7 = (String) obj2;
                if (j95Var2 == null) {
                    c.o("decrypting transaction comment, failed to get secret phrase");
                    sv0Var.a(null, str7 != null ? str7 : "NULL_ERROR");
                    break;
                } else {
                    try {
                        sv0Var.a(WalletEngine2.decryptComment(j95Var2, str5, str6), null);
                        break;
                    } catch (Exception e) {
                        c.p("failed to decrypt comment", e);
                        sv0Var.a(null, e.getMessage() != null ? e.getMessage() : "NULL_ERROR");
                        return;
                    }
                }
            case 17:
                c cVar5 = (c) this.b;
                nx1 nx1Var = (nx1) this.c;
                TLMethod_wallet_enableBackup tLMethod_wallet_enableBackup = (TLMethod_wallet_enableBackup) this.d;
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj;
                String str8 = (String) obj2;
                if (importedWalletProof == null) {
                    nx1Var.a(str8 != null ? str8 : "NULL_ERROR");
                    break;
                } else {
                    TL_wallet.walletOwnershipProof walletownershipproof = new TL_wallet.walletOwnershipProof();
                    tLMethod_wallet_enableBackup.proof = walletownershipproof;
                    walletownershipproof.timestamp = importedWalletProof.timestamp;
                    walletownershipproof.signature = importedWalletProof.signature;
                    ConnectionsManager.getInstance(cVar5.a).sendRequestTyped(tLMethod_wallet_enableBackup, new tc(objArr2 == true ? 1 : 0), new xg2((Object) cVar5, (Object) nx1Var, (byte) 18));
                    break;
                }
            case 18:
                c cVar6 = (c) this.b;
                e7d e7dVar = (e7d) this.c;
                g95 g95Var = (g95) this.d;
                j95 j95Var3 = (j95) obj;
                String str9 = (String) obj2;
                int i4 = cVar6.a;
                if (j95Var3 == null) {
                    c.o("disable backup: no current phrase ".concat(str9 == null ? "NULL_ERROR" : str9));
                    e7dVar.a(str9 != null ? str9 : "NULL_ERROR");
                    break;
                } else {
                    c.V("disable backup: ready!");
                    if (cVar6.b == null) {
                        c.o("disable backup: no engine");
                        e7dVar.a("NULL_ENGINE");
                        break;
                    } else {
                        String A = cVar6.A();
                        byte[] G = cVar6.G();
                        if (TextUtils.isEmpty(A)) {
                            c.o("disable backup: empty address");
                            e7dVar.a("NULL_ADDRESS");
                            break;
                        } else if (G == null || G.length <= 0) {
                            c.o("disable backup: no public key");
                            e7dVar.a("NULL_PUBLIC_KEY");
                            break;
                        } else {
                            try {
                                j95 b2 = g95Var.b.b();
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
                                hp1 hp1Var = new hp1(cVar6, b2, wallettransaction2, J, (byte) 22);
                                TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer = g95Var.a;
                                wallettransaction2.gasless = tLMethod_wallet_sendTransfer.data_gasless != null;
                                wallettransaction2.random_id = tLMethod_wallet_sendTransfer.random_id;
                                wallettransaction2.gaslessMessageBodyHash = tLMethod_wallet_sendTransfer.gaslessMessageBodyHash;
                                wallettransaction2.normalMessageBodyHash = tLMethod_wallet_sendTransfer.normalMessageBodyHash;
                                cVar6.p.add(0, wallettransaction2);
                                J.l();
                                J.j();
                                cVar6.g0();
                                e7dVar.a(null);
                                c.V("disable backup: prepared sendTransfer, sending");
                                ConnectionsManager.getInstance(i4).sendRequestTyped(g95Var.a, new tc(objArr3 == true ? 1 : 0), new tn1(cVar6, hp1Var, g95Var, b2, wallettransaction2, (byte) 3));
                                break;
                            } catch (IllegalStateException unused) {
                                e7dVar.a("CANCELLED");
                                return;
                            }
                        }
                    }
                }
                break;
            case 19:
                bm.g3(new n25(this.b, obj, this.c, this.d, obj2, (byte) 2));
                break;
            case 20:
                pb5 pb5Var = (pb5) this.b;
                mb5 mb5Var = (mb5) this.c;
                w85 w85Var = (w85) this.d;
                TLRPC.Bool bool3 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                pb5Var.getClass();
                Arrays.fill(mb5Var.b, (byte) 0);
                w85Var.a((tL_error6 == null && (bool3 instanceof TLRPC.TL_boolTrue)) ? null : pb5.z(tL_error6, "submitConnectResult"));
                if (pb5Var.e < 0) {
                    pb5Var.e = pb5Var.f.sendRequestTyped(new TLMethod_wallet_tonConnectGetSessions(), new tc(objArr4 == true ? 1 : 0), new ny4((Object) pb5Var, (byte) 8));
                    break;
                }
                break;
            case 21:
                pb5 pb5Var2 = (pb5) this.b;
                lb5 lb5Var = (lb5) this.c;
                a92 a92Var = (a92) this.d;
                TL_wallet.walletTransaction wallettransaction3 = (TL_wallet.walletTransaction) obj;
                Object obj3 = (String) obj2;
                pb5Var2.getClass();
                lb5Var.p = (lb5Var.n || pb5Var2.i(lb5Var) || !pb5Var2.A(lb5Var) || wallettransaction3 == null || !wallettransaction3.traceSucceeded || wallettransaction3.traceIncomplete) ? false : true;
                a92Var.a(wallettransaction3, obj3);
                break;
            case 22:
                ((fo6) this.b).w((String) this.c, (TL_account.inputSimInfo) obj, (TL_account.inputSimStatus) obj2, (String) this.d, true);
                break;
            case 23:
                hv7 hv7Var = (hv7) this.b;
                String str10 = (String) this.c;
                ki7 ki7Var = (ki7) this.d;
                Boolean bool4 = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool4.booleanValue()) {
                        hv7Var.a().m(str10, false);
                    }
                    ki7Var.run();
                    s11.p(str10);
                    break;
                }
                break;
            case 24:
                boolean[] zArr2 = (boolean[]) this.b;
                ki7 ki7Var2 = (ki7) this.c;
                d08 d08Var = (d08) this.d;
                TL_wallet.walletTransaction wallettransaction4 = (TL_wallet.walletTransaction) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    bm.r(ki7Var2);
                    if (wallettransaction4 != null) {
                        long j6 = wallettransaction4.fee;
                        if (j6 > 0) {
                            j = j6;
                            d08Var.a(Long.valueOf(j));
                            break;
                        }
                    }
                    j = 0;
                    d08Var.a(Long.valueOf(j));
                }
                break;
            case 25:
                l3b l3bVar = (l3b) this.b;
                vpc vpcVar3 = (vpc) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                TL_stars.StarGiftOnchainSalePayload starGiftOnchainSalePayload = (TL_stars.StarGiftOnchainSalePayload) obj;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                if (l3bVar != null) {
                    l3bVar.a(Boolean.FALSE);
                }
                if (starGiftOnchainSalePayload instanceof TL_stars.TL_payments_starGiftOnchainSalePayload) {
                    TL_stars.TL_payments_starGiftOnchainSalePayload tL_payments_starGiftOnchainSalePayload = (TL_stars.TL_payments_starGiftOnchainSalePayload) starGiftOnchainSalePayload;
                    if (!TextUtils.isEmpty(tL_payments_starGiftOnchainSalePayload.nft_address)) {
                        long j7 = tL_payments_starGiftOnchainSalePayload.amount;
                        if (j7 > 0 && (bArr = tL_payments_starGiftOnchainSalePayload.payload) != null && bArr.length > 0 && !tL_payments_starGiftOnchainSalePayload.gasless_available) {
                            h95Var = new h95(tL_payments_starGiftOnchainSalePayload.nft_address, j7, bArr, null, 3);
                            if (h95Var != null) {
                                if (tL_error7 == null) {
                                    tL_error7 = new TLRPC.TL_error();
                                    tL_error7.text = "WALLET_UNSUPPORTED_SEND_MODE";
                                }
                                vpcVar3.a(null, tL_error7);
                                break;
                            } else {
                                h95Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                                h95Var.i = tL_starGiftUnique;
                                h95Var.j = true;
                                vpcVar3.a(h95Var, null);
                                break;
                            }
                        }
                    }
                }
                h95Var = null;
                if (h95Var != null) {
                }
                break;
            case 26:
                ry0 ry0Var = (ry0) this.b;
                TL_account.Passkey passkey = (TL_account.Passkey) this.c;
                String str11 = (String) this.d;
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                if (passkeys != null) {
                    ry0Var.dismiss();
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
                        bm.h3(new b08(passkeysActivity, passkey, (byte) 11), 150L);
                        break;
                    }
                } else if (tL_error8 != null) {
                    new j41(ry0Var.E, ry0Var.H0).f0(str11, false);
                    break;
                }
                break;
            case 27:
                go9 go9Var = (go9) this.b;
                r11 r11Var4 = (r11) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.d;
                r11Var4.b();
                if (((Boolean) obj).booleanValue()) {
                    go9Var.P1.d.s(tL_starGiftUnique2);
                    b82 b82Var = go9Var.Z1;
                    if (b82Var != null) {
                        b82Var.a(tL_starGiftUnique2);
                    }
                    go9Var.dismiss();
                    break;
                }
                break;
            case 28:
                o6b o6bVar = (o6b) this.b;
                in5[] in5VarArr2 = (in5[]) this.c;
                FrameLayout frameLayout3 = (FrameLayout) this.d;
                View view2 = (View) obj;
                CharSequence charSequence2 = (CharSequence) obj2;
                in5 in5Var3 = in5VarArr2[0];
                if (in5Var3 != null) {
                    in5Var3.f(true);
                }
                SpannableStringBuilder V22 = bm.V2(charSequence2);
                float x2 = ((View) ((View) view2.getParent()).getParent()).getX() + ((View) view2.getParent()).getX() + view2.getX();
                float y2 = ((View) ((View) view2.getParent()).getParent()).getY() + ((View) view2.getParent()).getY() + view2.getY();
                if (view2 instanceof h61) {
                    Layout layout2 = ((h61) view2).getLayout();
                    CharSequence text2 = layout2.getText();
                    if (text2 instanceof Spanned) {
                        Spanned spanned2 = (Spanned) text2;
                        i61[] i61VarArr2 = (i61[]) spanned2.getSpans(0, text2.length(), i61.class);
                        if (i61VarArr2.length > 0 && (i61Var2 = i61VarArr2[0]) != null) {
                            x2 = layout2.getPrimaryHorizontal(spanned2.getSpanStart(i61Var2)) + (i61VarArr2[0].a() / 2) + x2;
                            y2 += layout2.getLineTop(layout2.getLineForOffset(r7));
                        }
                    }
                }
                in5 in5Var4 = new in5(o6bVar.getContext(), 3);
                in5VarArr2[0] = in5Var4;
                in5Var4.q(true);
                in5Var4.n(11.0f, 8.0f, 11.0f, 7.0f);
                in5Var4.r(10.0f);
                in5Var4.u(V22);
                in5Var4.r0 = new oh(in5Var4, (byte) 9);
                in5Var4.setTranslationY((-bm.M(100.0f)) + y2);
                in5Var4.h = bm.M(300.0f);
                in5Var4.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
                in5Var4.p(0.0f, x2 - bm.M(4.0f));
                frameLayout3.addView(in5Var4, n6f.e(-1, 100, 55));
                in5Var4.x();
                break;
            default:
                Activity activity = (Activity) this.b;
                String str12 = (String) this.c;
                k0c k0cVar2 = (k0c) this.d;
                TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) obj;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) obj2;
                if (tL_collectibleInfo != null) {
                    hv4.b(activity, str12, tL_collectibleInfo, k0cVar2);
                    break;
                } else {
                    epc.j(j41.Y(), tL_error9 != null ? tL_error9.text : null);
                    break;
                }
        }
    }

    public /* synthetic */ p(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ p(c cVar, sv0 sv0Var, String str, String str2) {
        this.a = (byte) 16;
        this.b = sv0Var;
        this.c = str;
        this.d = str2;
    }
}
