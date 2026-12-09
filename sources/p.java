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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p implements zkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ p(nt7 nt7Var, String str, sj7 sj7Var, Activity activity) {
        this.a = (byte) 22;
        this.b = nt7Var;
        this.c = str;
        this.d = sj7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0bb6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0254  */
    @Override // zkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        String str;
        e S;
        i61 i61Var;
        long j;
        f85 f85Var;
        byte[] bArr;
        i61 i61Var2;
        String str2;
        String str3;
        byte b = 8;
        str = "NULL_ERROR";
        TL_toncenter.onrampProviderInfo onrampproviderinfo = null;
        int i = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        switch (this.a) {
            case 0:
                b1 b1Var = (b1) this.b;
                u11 u11Var = (u11) this.c;
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) this.d;
                u11Var.c(false);
                uc Q1 = xi7.s1(b1Var.a).Q1();
                Q1.b.remove(tL_aiComposeTone);
                Q1.d();
                Q1.c();
                b1Var.q1();
                break;
            case 1:
                f0 f0Var = (f0) this.b;
                iwb iwbVar = (iwb) this.c;
                TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                f0Var.W1.setLoading(false);
                if (tL_error != null) {
                    boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(tL_error.text);
                    FrameLayout frameLayout = f0Var.V1;
                    if (equalsIgnoreCase) {
                        b1.m1(new m41(frameLayout, iwbVar), f0Var.a);
                        break;
                    } else {
                        js8.u(frameLayout, iwbVar, tL_error, false);
                        break;
                    }
                } else {
                    uc Q12 = xi7.s1(f0Var.a).Q1();
                    ArrayList arrayList = Q12.b;
                    if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                        long j2 = ((TL_aicompose.TL_aiComposeTone) aiComposeTone).id;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if ((arrayList.get(i2) instanceof TL_aicompose.TL_aiComposeTone) && ((TL_aicompose.TL_aiComposeTone) arrayList.get(i2)).id == j2) {
                                f0Var.dismiss();
                                S = LaunchActivity.S();
                                if (S == null) {
                                    m41.b0(S).p(aiComposeTone.emoji_id, kh6.M0(2131754955, null), kh6.a0(null, null, 2131754956, aiComposeTone.title)).j();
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
                u11 u11Var2 = (u11) this.c;
                de deVar = (de) this.d;
                u11Var2.c(false);
                deVar.dismiss();
                s0Var.dismiss();
                uc Q13 = xi7.s1(s0Var.a).Q1();
                Q13.b.remove(s0Var.a2);
                Q13.d();
                Q13.c();
                break;
            case 3:
                p00 p00Var = (p00) this.b;
                yl5[] yl5VarArr = (yl5[]) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                View view = (View) obj;
                CharSequence charSequence = (CharSequence) obj2;
                yl5 yl5Var = yl5VarArr[0];
                if (yl5Var != null) {
                    yl5Var.f(true);
                }
                SpannableStringBuilder U2 = bm.U2(charSequence);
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
                            y += layout.getLineTop(layout.getLineForOffset(r10));
                        }
                    }
                }
                yl5 yl5Var2 = new yl5(p00Var.getContext(), 3);
                yl5VarArr[0] = yl5Var2;
                yl5Var2.q(true);
                yl5Var2.n(11.0f, 8.0f, 11.0f, 7.0f);
                yl5Var2.r(10.0f);
                yl5Var2.u(U2);
                yl5Var2.r0 = new oh(yl5Var2, r3 ? (byte) 1 : (byte) 0);
                yl5Var2.setTranslationY((-bm.M(100.0f)) + y);
                yl5Var2.h = bm.M(300.0f);
                yl5Var2.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
                yl5Var2.p(0.0f, x - bm.M(4.0f));
                frameLayout2.addView(yl5Var2, k1f.e(-1, 100, 55));
                yl5Var2.w();
                break;
            case 4:
                zw0 zw0Var = (zw0) this.b;
                xw0 xw0Var = (xw0) this.c;
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.d;
                String str4 = (String) obj;
                ArrayList arrayList2 = (ArrayList) obj2;
                if (TextUtils.isEmpty(str4)) {
                    zw0Var.u(xw0Var, "prepared_message_sent", null);
                    dw0 dw0Var = zw0Var.c;
                    if (dw0Var != null) {
                        dw0Var.c();
                    }
                    bm.g3(new f40(botWebViewContainer$BotWebViewProxy, arrayList2, (byte) 20), 500L);
                    break;
                } else {
                    zw0Var.u(xw0Var, "prepared_message_failed", zw0.x(str4, "error"));
                    break;
                }
            case 5:
                float[] fArr = (float[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                nf7 nf7Var = (nf7) this.d;
                fArr[0] = ((Float) obj).floatValue();
                zArr[0] = ((Boolean) obj2).booleanValue();
                bm.r(nf7Var);
                bm.f3(nf7Var);
                break;
            case 6:
                kw1 kw1Var = (kw1) this.b;
                TL_account.getWebPagePreview getwebpagepreview = (TL_account.getWebPagePreview) this.c;
                dp1 dp1Var = (dp1) this.d;
                Boolean bool = (Boolean) obj;
                TLRPC.WebPage webPage = (TLRPC.WebPage) obj2;
                kw1Var.getClass();
                if (bool.booleanValue() && !(webPage instanceof TLRPC.TL_webPagePending)) {
                    Iterator it = kw1Var.kc.keySet().iterator();
                    while (it.hasNext() && kw1Var.kc.size() > 5) {
                        it.next();
                        it.remove();
                    }
                    kw1Var.kc.put(getwebpagepreview.message, webPage);
                }
                dp1Var.a(bool, webPage);
                break;
            case 7:
                ((ConnectionsManager) this.b).lambda$sendRequestTypedAndProcessUpdates$5((Executor) this.c, (zkc) this.d, (TLRPC.Updates) obj, (TLRPC.TL_error) obj2);
                break;
            case 8:
                final bm3 bm3Var = (bm3) this.b;
                rj1 rj1Var = (rj1) this.c;
                de deVar2 = (de) this.d;
                e eVar = (e) obj;
                final Long l = (Long) obj2;
                tv0 tv0Var = new tv0((Object) bm3Var, (Object) l, (Object) rj1Var, (Object) eVar, (byte) 7);
                rd rdVar = new rd(bm3Var, deVar2, l, (byte) 15);
                final Object[] objArr6 = objArr == true ? 1 : 0;
                glc glcVar = new glc() { // from class: sj3
                    @Override // glc
                    public final void a(Object obj3) {
                        byte b2 = objArr6;
                        Long l2 = l;
                        switch (b2) {
                            case 0:
                                Runnable runnable = (Runnable) obj3;
                                bm3 bm3Var2 = bm3Var;
                                if (bm3Var2.H.bot_admin_rights == null) {
                                    runnable.run();
                                    break;
                                } else {
                                    TLRPC.User X1 = bm3Var2.getMessagesController().X1(Long.valueOf(bm3Var2.I));
                                    xi7 messagesController = bm3Var2.getMessagesController();
                                    long longValue = l2.longValue();
                                    TLRPC.RequestPeerType requestPeerType = bm3Var2.H;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                                    Boolean bool2 = requestPeerType.bot_participant;
                                    messagesController.e5(longValue, X1, tL_chatAdminRights, null, false, bm3Var2, bool2 == null || !bool2.booleanValue(), true, null, runnable, new oe(runnable, (byte) 10));
                                    break;
                                }
                            default:
                                Runnable runnable2 = (Runnable) obj3;
                                bm3 bm3Var3 = bm3Var;
                                if (bm3Var3.H.user_admin_rights == null) {
                                    runnable2.run();
                                    break;
                                } else {
                                    bm3Var3.getMessagesController().e5(l2.longValue(), njc.h(bm3Var3.getAccountInstance().a).f(), pf2.p0(bm3Var3.getMessagesController().M0(l2).admin_rights, bm3Var3.H.user_admin_rights), null, true, bm3Var3, false, true, null, runnable2, new oe(runnable2, (byte) 9));
                                    break;
                                }
                        }
                    }
                };
                final byte b2 = r3 ? (byte) 1 : (byte) 0;
                Utilities.u(0, tv0Var, rdVar, glcVar, new glc() { // from class: sj3
                    @Override // glc
                    public final void a(Object obj3) {
                        byte b22 = b2;
                        Long l2 = l;
                        switch (b22) {
                            case 0:
                                Runnable runnable = (Runnable) obj3;
                                bm3 bm3Var2 = bm3Var;
                                if (bm3Var2.H.bot_admin_rights == null) {
                                    runnable.run();
                                    break;
                                } else {
                                    TLRPC.User X1 = bm3Var2.getMessagesController().X1(Long.valueOf(bm3Var2.I));
                                    xi7 messagesController = bm3Var2.getMessagesController();
                                    long longValue = l2.longValue();
                                    TLRPC.RequestPeerType requestPeerType = bm3Var2.H;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                                    Boolean bool2 = requestPeerType.bot_participant;
                                    messagesController.e5(longValue, X1, tL_chatAdminRights, null, false, bm3Var2, bool2 == null || !bool2.booleanValue(), true, null, runnable, new oe(runnable, (byte) 10));
                                    break;
                                }
                            default:
                                Runnable runnable2 = (Runnable) obj3;
                                bm3 bm3Var3 = bm3Var;
                                if (bm3Var3.H.user_admin_rights == null) {
                                    runnable2.run();
                                    break;
                                } else {
                                    bm3Var3.getMessagesController().e5(l2.longValue(), njc.h(bm3Var3.getAccountInstance().a).f(), pf2.p0(bm3Var3.getMessagesController().M0(l2).admin_rights, bm3Var3.H.user_admin_rights), null, true, bm3Var3, false, true, null, runnable2, new oe(runnable2, (byte) 9));
                                    break;
                                }
                        }
                    }
                }, new qv0(bm3Var, deVar2, l, rj1Var, eVar, (byte) 5));
                break;
            case 9:
                qz4 qz4Var = (qz4) this.b;
                glc glcVar2 = (glc) this.c;
                nz4 nz4Var = (nz4) this.d;
                TL_payments.TL_StarGiftAuctionAcquiredGifts tL_StarGiftAuctionAcquiredGifts = (TL_payments.TL_StarGiftAuctionAcquiredGifts) obj;
                if (tL_StarGiftAuctionAcquiredGifts == null) {
                    glcVar2.a(null);
                    break;
                } else {
                    qz4Var.getMessagesController().k4(tL_StarGiftAuctionAcquiredGifts.users, false);
                    qz4Var.getMessagesController().d4(tL_StarGiftAuctionAcquiredGifts.chats, false);
                    ArrayList<TL_stars.TL_StarGiftAuctionAcquiredGift> arrayList3 = tL_StarGiftAuctionAcquiredGifts.gifts;
                    nz4Var.g = arrayList3;
                    glcVar2.a(arrayList3);
                    break;
                }
            case 10:
                qz4 qz4Var2 = (qz4) this.b;
                nz4 nz4Var2 = (nz4) this.c;
                uz uzVar = (uz) this.d;
                TLRPC.payments_PaymentResult payments_paymentresult = (TLRPC.payments_PaymentResult) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                nz4Var2.f = false;
                if (payments_paymentresult instanceof TLRPC.TL_payments_paymentResult) {
                    Utilities.d.b(new ug2(qz4Var2, (TLRPC.TL_payments_paymentResult) payments_paymentresult, (byte) 4));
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
                q15 q15Var = (q15) this.b;
                u11 u11Var3 = (u11) this.c;
                de deVar3 = (de) this.d;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates != null && tL_error3 == null) {
                    xi7.s1(q15Var.a).Z3(updates, false);
                }
                bm.f3(new ig7((byte) 29, (Object) q15Var, (Object) u11Var3, (Object) deVar3, (Object) updates, tL_error3));
                break;
            case 12:
                c cVar = (c) this.b;
                String str5 = (String) this.c;
                zkc zkcVar = (zkc) this.d;
                TL_wallet.userAddresses useraddresses = (TL_wallet.userAddresses) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                int i3 = cVar.a;
                if (useraddresses == null || useraddresses.addresses.size() <= 0) {
                    cVar.o0(new rd(cVar, zkcVar, str5, (byte) 19), str5);
                    break;
                } else {
                    xi7.s1(i3).k4(useraddresses.users, false);
                    ml7.a0(i3).o1(useraddresses.users, null, true, true);
                    TL_wallet.walletUserAddress walletuseraddress = useraddresses.addresses.get(0);
                    long j3 = walletuseraddress.user_id;
                    if (j3 != 0) {
                        cVar.O.put(Long.valueOf(j3), walletuseraddress);
                    }
                    cVar.P.put(walletuseraddress.address, walletuseraddress);
                    zkcVar.a(walletuseraddress, tL_error4 != null ? tL_error4.text : null);
                    break;
                }
                break;
            case 13:
                c cVar2 = (c) this.b;
                zkc zkcVar2 = (zkc) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                TL_wallet.userAddresses useraddresses2 = (TL_wallet.userAddresses) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (useraddresses2 == null || useraddresses2.addresses.size() <= 0) {
                    zkcVar2.a(null, tL_error5 == null ? null : tL_error5.text);
                    break;
                } else {
                    xi7.s1(cVar2.a).k4(useraddresses2.users, false);
                    TL_wallet.walletUserAddress walletuseraddress2 = useraddresses2.addresses.get(0);
                    long j4 = walletuseraddress2.user_id;
                    if (j4 != 0) {
                        long j5 = user.id;
                        if (j4 == j5) {
                            cVar2.O.put(Long.valueOf(j5), walletuseraddress2);
                            cVar2.P.put(walletuseraddress2.address, walletuseraddress2);
                            zkcVar2.a(walletuseraddress2, null);
                            break;
                        }
                    }
                    zkcVar2.a(null, tL_error5 == null ? null : tL_error5.text);
                    break;
                }
                break;
            case 14:
                c cVar3 = (c) this.b;
                glc glcVar3 = (glc) this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) this.d;
                h85 h85Var = (h85) obj;
                String str6 = (String) obj2;
                if (str6 == null) {
                    if (h85Var != null) {
                        x85 x85Var = cVar3.c;
                        if (x85Var == null) {
                            glcVar3.a("STORAGE_NULL");
                            break;
                        } else if (TextUtils.equals(x85Var.c, tL_walletState.address)) {
                            cVar3.c.q(njc.h(cVar3.a).e(), tL_walletState.public_key, h85Var, new xx1((Object) h85Var.b(), (Object) glcVar3, (byte) 26));
                            break;
                        } else {
                            glcVar3.a("STORAGE_CHANGED");
                            break;
                        }
                    } else {
                        str6 = "LOCAL_STORAGE_ERROR";
                    }
                }
                glcVar3.a(str6);
                break;
            case 15:
                c cVar4 = (c) this.b;
                cg7 cg7Var = (cg7) this.c;
                String str7 = (String) this.d;
                TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                if (wallettransactions != null && !wallettransactions.transactions.isEmpty()) {
                    TL_wallet.walletTransaction wallettransaction = wallettransactions.transactions.get(0);
                    cVar4.N.put(str7, wallettransaction);
                    cg7Var.a(wallettransaction);
                    break;
                } else {
                    cg7Var.a(null);
                    break;
                }
                break;
            case 16:
                wv0 wv0Var = (wv0) this.b;
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                h85 h85Var2 = (h85) obj;
                String str10 = (String) obj2;
                if (h85Var2 == null) {
                    c.m("decrypting transaction comment, failed to get secret phrase");
                    if (str10 == null) {
                        str10 = "NULL_ERROR";
                    }
                    wv0Var.a(null, str10);
                    break;
                } else {
                    try {
                        wv0Var.a(WalletEngine2.decryptComment(h85Var2, str8, str9), null);
                        break;
                    } catch (Exception e) {
                        c.n("failed to decrypt comment", e);
                        wv0Var.a(null, e.getMessage() != null ? e.getMessage() : "NULL_ERROR");
                        return;
                    }
                }
            case 17:
                c cVar5 = (c) this.b;
                xx1 xx1Var = (xx1) this.c;
                TL_wallet.enableBackup enablebackup = (TL_wallet.enableBackup) this.d;
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj;
                String str11 = (String) obj2;
                if (importedWalletProof == null) {
                    if (str11 == null) {
                        str11 = "NULL_ERROR";
                    }
                    xx1Var.a(str11);
                    break;
                } else {
                    TL_wallet.walletOwnershipProof walletownershipproof = new TL_wallet.walletOwnershipProof();
                    enablebackup.proof = walletownershipproof;
                    walletownershipproof.timestamp = importedWalletProof.timestamp;
                    walletownershipproof.signature = importedWalletProof.signature;
                    ConnectionsManager.getInstance(cVar5.a).sendRequestTyped(enablebackup, new tc(objArr2 == true ? 1 : 0), new pg2((Object) cVar5, (Object) xx1Var, (byte) 19));
                    break;
                }
            case 18:
                c cVar6 = (c) this.b;
                z1d z1dVar = (z1d) this.c;
                e85 e85Var = (e85) this.d;
                h85 h85Var3 = (h85) obj;
                String str12 = (String) obj2;
                int i4 = cVar6.a;
                if (h85Var3 == null) {
                    c.m("disable backup: no current phrase ".concat(str12 == null ? "NULL_ERROR" : str12));
                    if (str12 == null) {
                        str12 = "NULL_ERROR";
                    }
                    z1dVar.a(str12);
                    break;
                } else {
                    c.S("disable backup: ready!");
                    if (cVar6.b == null) {
                        c.m("disable backup: no engine");
                        z1dVar.a("NULL_ENGINE");
                        break;
                    } else {
                        String y2 = cVar6.y();
                        byte[] E = cVar6.E();
                        if (TextUtils.isEmpty(y2)) {
                            c.m("disable backup: empty address");
                            z1dVar.a("NULL_ADDRESS");
                            break;
                        } else if (E == null || E.length <= 0) {
                            c.m("disable backup: no public key");
                            z1dVar.a("NULL_PUBLIC_KEY");
                            break;
                        } else {
                            try {
                                h85 b3 = e85Var.b.b();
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
                                np1 np1Var = new np1(cVar6, b3, wallettransaction2, H, (byte) 23);
                                TL_wallet.sendTransfer sendtransfer = e85Var.a;
                                wallettransaction2.gasless = sendtransfer.data_gasless != null;
                                wallettransaction2.random_id = sendtransfer.random_id;
                                wallettransaction2.gaslessMessageBodyHash = sendtransfer.gaslessMessageBodyHash;
                                wallettransaction2.normalMessageBodyHash = sendtransfer.normalMessageBodyHash;
                                cVar6.p.add(0, wallettransaction2);
                                H.l();
                                H.j();
                                cVar6.d0();
                                z1dVar.a(null);
                                c.S("disable backup: prepared sendTransfer, sending");
                                ConnectionsManager.getInstance(i4).sendRequestTyped(e85Var.a, new tc(objArr3 == true ? 1 : 0), new bo1(cVar6, np1Var, e85Var, b3, wallettransaction2, (byte) 3));
                                break;
                            } catch (IllegalStateException unused) {
                                z1dVar.a("CANCELLED");
                                return;
                            }
                        }
                    }
                }
                break;
            case 19:
                bm.f3(new v15(this.b, obj, this.c, this.d, obj2, (byte) 1));
                break;
            case 20:
                ma5 ma5Var = (ma5) this.b;
                ja5 ja5Var = (ja5) this.c;
                u75 u75Var = (u75) this.d;
                TLRPC.Bool bool3 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                ma5Var.getClass();
                Arrays.fill(ja5Var.b, (byte) 0);
                u75Var.a((tL_error6 == null && (bool3 instanceof TLRPC.TL_boolTrue)) ? null : ma5.z(tL_error6, "submitConnectResult"));
                if (ma5Var.e < 0) {
                    ma5Var.e = ma5Var.f.sendRequestTyped(new TL_wallet.tonConnectGetSessions(), new tc(objArr4 == true ? 1 : 0), new sx4(ma5Var, b));
                    break;
                }
                break;
            case 21:
                ma5 ma5Var2 = (ma5) this.b;
                ia5 ia5Var = (ia5) this.c;
                h92 h92Var = (h92) this.d;
                TL_wallet.walletTransaction wallettransaction3 = (TL_wallet.walletTransaction) obj;
                Object obj3 = (String) obj2;
                ma5Var2.getClass();
                ia5Var.p = (ia5Var.n || ma5Var2.i(ia5Var) || !ma5Var2.A(ia5Var) || wallettransaction3 == null || !wallettransaction3.traceSucceeded || wallettransaction3.traceIncomplete) ? false : true;
                h92Var.a(wallettransaction3, obj3);
                break;
            case 22:
                nt7 nt7Var = (nt7) this.b;
                String str13 = (String) this.c;
                sj7 sj7Var = (sj7) this.d;
                Boolean bool4 = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool4.booleanValue()) {
                        nt7Var.a().m(str13, false);
                    }
                    sj7Var.run();
                    v11.p(str13);
                    break;
                }
                break;
            case 23:
                boolean[] zArr2 = (boolean[]) this.b;
                sj7 sj7Var2 = (sj7) this.c;
                jy7 jy7Var = (jy7) this.d;
                TL_wallet.walletTransaction wallettransaction4 = (TL_wallet.walletTransaction) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    bm.r(sj7Var2);
                    if (wallettransaction4 != null) {
                        long j6 = wallettransaction4.fee;
                        if (j6 > 0) {
                            j = j6;
                            jy7Var.a(Long.valueOf(j));
                            break;
                        }
                    }
                    j = 0;
                    jy7Var.a(Long.valueOf(j));
                }
                break;
            case 24:
                g0b g0bVar = (g0b) this.b;
                zkc zkcVar3 = (zkc) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                TL_stars.StarGiftOnchainSalePayload starGiftOnchainSalePayload = (TL_stars.StarGiftOnchainSalePayload) obj;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                if (g0bVar != null) {
                    g0bVar.a(Boolean.FALSE);
                }
                if (starGiftOnchainSalePayload instanceof TL_stars.TL_payments_starGiftOnchainSalePayload) {
                    TL_stars.TL_payments_starGiftOnchainSalePayload tL_payments_starGiftOnchainSalePayload = (TL_stars.TL_payments_starGiftOnchainSalePayload) starGiftOnchainSalePayload;
                    if (!TextUtils.isEmpty(tL_payments_starGiftOnchainSalePayload.nft_address)) {
                        long j7 = tL_payments_starGiftOnchainSalePayload.amount;
                        if (j7 > 0 && (bArr = tL_payments_starGiftOnchainSalePayload.payload) != null && bArr.length > 0 && !tL_payments_starGiftOnchainSalePayload.gasless_available) {
                            f85Var = new f85(tL_payments_starGiftOnchainSalePayload.nft_address, j7, bArr, null, 3);
                            if (f85Var != null) {
                                if (tL_error7 == null) {
                                    tL_error7 = new TLRPC.TL_error();
                                    tL_error7.text = "WALLET_UNSUPPORTED_SEND_MODE";
                                }
                                zkcVar3.a(null, tL_error7);
                                break;
                            } else {
                                f85Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                                f85Var.i = tL_starGiftUnique;
                                f85Var.j = true;
                                zkcVar3.a(f85Var, null);
                                break;
                            }
                        }
                    }
                }
                f85Var = null;
                if (f85Var != null) {
                }
                break;
            case 25:
                vy0 vy0Var = (vy0) this.b;
                TL_account.Passkey passkey = (TL_account.Passkey) this.c;
                String str14 = (String) this.d;
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                if (passkeys != null) {
                    vy0Var.dismiss();
                    while (i < passkeys.passkeys.size()) {
                        if (TextUtils.equals(passkeys.passkeys.get(i).id, passkey.id)) {
                            passkeys.passkeys.remove(i);
                            i--;
                        }
                        i++;
                    }
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        PasskeysActivity passkeysActivity = new PasskeysActivity(passkeys.passkeys);
                        S2.presentFragment(passkeysActivity);
                        bm.g3(new y38(passkeysActivity, passkey, (byte) 5), 150L);
                        break;
                    }
                } else if (tL_error8 != null) {
                    new m41(vy0Var.E, vy0Var.H0).f0(str14, false);
                    break;
                }
                break;
            case 26:
                il9 il9Var = (il9) this.b;
                u11 u11Var4 = (u11) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.d;
                u11Var4.b();
                if (((Boolean) obj).booleanValue()) {
                    j82 j82Var = il9Var.W1;
                    if (j82Var != null) {
                        j82Var.a(tL_starGiftUnique2);
                    }
                    il9Var.dismiss();
                    break;
                }
                break;
            case 27:
                h3b h3bVar = (h3b) this.b;
                yl5[] yl5VarArr2 = (yl5[]) this.c;
                FrameLayout frameLayout3 = (FrameLayout) this.d;
                View view2 = (View) obj;
                CharSequence charSequence2 = (CharSequence) obj2;
                yl5 yl5Var3 = yl5VarArr2[0];
                if (yl5Var3 != null) {
                    yl5Var3.f(true);
                }
                SpannableStringBuilder U22 = bm.U2(charSequence2);
                float x2 = ((View) ((View) view2.getParent()).getParent()).getX() + ((View) view2.getParent()).getX() + view2.getX();
                float y3 = ((View) ((View) view2.getParent()).getParent()).getY() + ((View) view2.getParent()).getY() + view2.getY();
                if (view2 instanceof h61) {
                    Layout layout2 = ((h61) view2).getLayout();
                    CharSequence text2 = layout2.getText();
                    if (text2 instanceof Spanned) {
                        Spanned spanned2 = (Spanned) text2;
                        i61[] i61VarArr2 = (i61[]) spanned2.getSpans(0, text2.length(), i61.class);
                        if (i61VarArr2.length > 0 && (i61Var2 = i61VarArr2[0]) != null) {
                            x2 = layout2.getPrimaryHorizontal(spanned2.getSpanStart(i61Var2)) + (i61VarArr2[0].a() / 2) + x2;
                            y3 += layout2.getLineTop(layout2.getLineForOffset(r12));
                        }
                    }
                }
                yl5 yl5Var4 = new yl5(h3bVar.getContext(), 3);
                yl5VarArr2[0] = yl5Var4;
                yl5Var4.q(true);
                yl5Var4.n(11.0f, 8.0f, 11.0f, 7.0f);
                yl5Var4.r(10.0f);
                yl5Var4.u(U22);
                yl5Var4.r0 = new oh(yl5Var4, (byte) 9);
                yl5Var4.setTranslationY((-bm.M(100.0f)) + y3);
                yl5Var4.h = bm.M(300.0f);
                yl5Var4.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
                yl5Var4.p(0.0f, x2 - bm.M(4.0f));
                frameLayout3.addView(yl5Var4, k1f.e(-1, 100, 55));
                yl5Var4.w();
                break;
            case 28:
                eyc eycVar = (eyc) this.b;
                c cVar7 = (c) this.c;
                ConnectionsManager connectionsManager = (ConnectionsManager) this.d;
                Vector vector = (Vector) obj;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) obj2;
                if (vector == null) {
                    if (tL_error9 == null || (str2 = tL_error9.text) == null) {
                        str2 = "NULL_ERROR";
                    }
                    eycVar.a(str2);
                    if (tL_error9 != null && (str3 = tL_error9.text) != null) {
                        str = str3;
                    }
                    m41.c0(str);
                    break;
                } else if (vector.objects.size() <= 0) {
                    eycVar.a("NO_PROVIDERS");
                    m41.c0("NO_PROVIDERS");
                    break;
                } else {
                    ArrayList<T> arrayList4 = vector.objects;
                    int size = arrayList4.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj4 = arrayList4.get(i5);
                        i5++;
                        TL_toncenter.onrampProviderInfo onrampproviderinfo2 = (TL_toncenter.onrampProviderInfo) obj4;
                        if (onrampproviderinfo2.supports_base_currencies && (onrampproviderinfo2.crypto_currencies.contains("GRAM") || onrampproviderinfo2.crypto_currencies.contains("gram"))) {
                            onrampproviderinfo = onrampproviderinfo2;
                            if (onrampproviderinfo != null) {
                                eycVar.a("NO_SUITABLE_PROVIDER");
                                m41.c0("NO_SUITABLE_PROVIDER");
                                break;
                            } else {
                                TL_toncenter.createOnrampSession createonrampsession = new TL_toncenter.createOnrampSession();
                                createonrampsession.address = cVar7.y();
                                createonrampsession.crypto_currency = "gram";
                                createonrampsession.base_currency = cVar7.h.g();
                                createonrampsession.provider = onrampproviderinfo.id;
                                connectionsManager.sendRequestTyped(createonrampsession, new tc(objArr5 == true ? 1 : 0), new u7b(eycVar, (byte) 13));
                                break;
                            }
                        }
                    }
                    if (onrampproviderinfo != null) {
                    }
                }
                break;
            default:
                c2d c2dVar = (c2d) this.b;
                de deVar4 = (de) this.c;
                c cVar8 = (c) this.d;
                Long l2 = (Long) obj;
                String str15 = (String) obj2;
                deVar4.dismiss();
                if (l2 == null) {
                    m41 b0 = m41.b0(c2dVar);
                    if (str15 == null) {
                        str15 = "NULL_ERROR";
                    }
                    b0.f0(str15, false);
                    break;
                } else {
                    Activity parentActivity = c2dVar.getParentActivity();
                    if (parentActivity != null) {
                        ri2 ri2Var = new ri2(1, c2dVar.getResourceProvider(), parentActivity);
                        int i6 = nwb.i6;
                        pg0 f0 = nwb.f0(c2dVar.getThemedColor(i6), 7, bm.M(12.0f));
                        hxb M = lxb.M(i6);
                        iwb resourceProvider = c2dVar.getResourceProvider();
                        ri2Var.setBackground(f0);
                        lxb.j(ri2Var, f0, null, M, resourceProvider);
                        ri2Var.e(kh6.M0(2131742460, null), "", false, false, false);
                        ri2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ri2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (kh6.a0 ? 5 : 3) | 16;
                        ri2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        ri2Var.setPadding(kh6.a0 ? bm.M(4.0f) : 0, bm.M(12.0f), kh6.a0 ? 0 : bm.M(4.0f), bm.M(12.0f));
                        TextView textView = new TextView(parentActivity);
                        textView.setTextSize(1, 14.0f);
                        lxb.X(textView, nwb.j5, c2dVar.getResourceProvider());
                        textView.setGravity(17);
                        int M2 = bm.M(10.0f);
                        int i7 = nwb.a7;
                        ShapeDrawable b02 = nwb.b0(M2, c2dVar.getThemedColor(i7));
                        hxb M3 = lxb.M(i7);
                        iwb resourceProvider2 = c2dVar.getResourceProvider();
                        textView.setBackground(b02);
                        lxb.j(textView, b02, M3, null, resourceProvider2);
                        textView.setPadding(bm.M(16.0f), bm.M(12.0f), bm.M(16.0f), bm.M(12.0f));
                        textView.setText(l2.longValue() > 0 ? kh6.V(null, null, 2131742458, c.r(l2.longValue(), false), cVar8.q(l2.longValue(), true)) : kh6.M0(2131742459, null));
                        textView.setVisibility(8);
                        ri2Var.setOnClickListener(new ahb(ri2Var, textView, (byte) 23));
                        LinearLayout l3 = lu2.l(parentActivity, 1);
                        l3.addView(ri2Var, k1f.t(-1, -2, 83, 8, 0, 8, 0));
                        l3.addView(textView, k1f.k(16.0f, 8.0f, 16.0f, 16.0f, -1, -2));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, c2dVar.getResourceProvider(), parentActivity);
                        alertDialog$Builder.a.S = kh6.M0(2131742715, null);
                        String M0 = kh6.M0(2131742716, null);
                        de deVar5 = alertDialog$Builder.a;
                        deVar5.U = M0;
                        deVar5.H = (byte) 6;
                        alertDialog$Builder.n(l3);
                        alertDialog$Builder.a.a = bm.M(312.0f);
                        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                        alertDialog$Builder.j(kh6.M0(2131742720, null), new lu((Object) c2dVar, (Object) ri2Var, (Object) cVar8, (Object) l2, (byte) 27));
                        de deVar6 = alertDialog$Builder.a;
                        c2dVar.showDialog(deVar6);
                        TextView textView2 = (TextView) deVar6.d(-1);
                        if (textView2 != null) {
                            lxb.X(textView2, nwb.q7, deVar6.j1);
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

    public /* synthetic */ p(c cVar, wv0 wv0Var, String str, String str2) {
        this.a = (byte) 16;
        this.b = wv0Var;
        this.c = str;
        this.d = str2;
    }
}
