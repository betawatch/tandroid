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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class p implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ p(hs7 hs7Var, String str, ci7 ci7Var, Activity activity) {
        this.a = (byte) 22;
        this.b = hs7Var;
        this.c = str;
        this.d = ci7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0bb7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0259  */
    @Override // fkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        String str;
        e S;
        d61 d61Var;
        long j;
        z65 z65Var;
        byte[] bArr;
        d61 d61Var2;
        String str2;
        String str3;
        byte b = 8;
        byte b2 = 2;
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
                p11 p11Var = (p11) this.c;
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) this.d;
                p11Var.c(false);
                tc Q1 = qh7.s1(b1Var.a).Q1();
                Q1.b.remove(tL_aiComposeTone);
                Q1.d();
                Q1.c();
                b1Var.q1();
                break;
            case 1:
                f0 f0Var = (f0) this.b;
                nvb nvbVar = (nvb) this.c;
                TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                f0Var.W1.setLoading(false);
                if (tL_error != null) {
                    boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(tL_error.text);
                    FrameLayout frameLayout = f0Var.V1;
                    if (equalsIgnoreCase) {
                        b1.m1(new h41(frameLayout, nvbVar), f0Var.a);
                        break;
                    } else {
                        er8.u(frameLayout, nvbVar, tL_error, false);
                        break;
                    }
                } else {
                    tc Q12 = qh7.s1(f0Var.a).Q1();
                    ArrayList arrayList = Q12.b;
                    if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                        long j2 = ((TL_aicompose.TL_aiComposeTone) aiComposeTone).id;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if ((arrayList.get(i2) instanceof TL_aicompose.TL_aiComposeTone) && ((TL_aicompose.TL_aiComposeTone) arrayList.get(i2)).id == j2) {
                                f0Var.dismiss();
                                S = LaunchActivity.S();
                                if (S == null) {
                                    h41.b0(S).p(aiComposeTone.emoji_id, fg6.M0(2131754955, null), fg6.a0(null, null, 2131754956, aiComposeTone.title)).j();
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
                p11 p11Var2 = (p11) this.c;
                wd wdVar = (wd) this.d;
                p11Var2.c(false);
                wdVar.dismiss();
                s0Var.dismiss();
                tc Q13 = qh7.s1(s0Var.a).Q1();
                Q13.b.remove(s0Var.a2);
                Q13.d();
                Q13.c();
                break;
            case 3:
                j00 j00Var = (j00) this.b;
                uk5[] uk5VarArr = (uk5[]) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                View view = (View) obj;
                CharSequence charSequence = (CharSequence) obj2;
                uk5 uk5Var = uk5VarArr[0];
                if (uk5Var != null) {
                    uk5Var.f(true);
                }
                SpannableStringBuilder T2 = ul.T2(charSequence);
                float x = ((View) ((View) view.getParent()).getParent()).getX() + ((View) view.getParent()).getX() + view.getX();
                float y = ((View) ((View) view.getParent()).getParent()).getY() + ((View) view.getParent()).getY() + view.getY();
                if (view instanceof c61) {
                    Layout layout = ((c61) view).getLayout();
                    CharSequence text = layout.getText();
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        d61[] d61VarArr = (d61[]) spanned.getSpans(0, text.length(), d61.class);
                        if (d61VarArr.length > 0 && (d61Var = d61VarArr[0]) != null) {
                            x += layout.getPrimaryHorizontal(spanned.getSpanStart(d61Var)) + (d61VarArr[0].a() / 2);
                            y += layout.getLineTop(layout.getLineForOffset(r10));
                        }
                    }
                }
                uk5 uk5Var2 = new uk5(j00Var.getContext(), 3);
                uk5VarArr[0] = uk5Var2;
                uk5Var2.q(true);
                uk5Var2.n(11.0f, 8.0f, 11.0f, 7.0f);
                uk5Var2.r(10.0f);
                uk5Var2.u(T2);
                uk5Var2.r0 = new ih(uk5Var2, r2 ? (byte) 1 : (byte) 0);
                uk5Var2.setTranslationY((-ul.M(100.0f)) + y);
                uk5Var2.h = ul.M(300.0f);
                uk5Var2.setPadding(ul.M(4.0f), ul.M(4.0f), ul.M(4.0f), ul.M(4.0f));
                uk5Var2.p(0.0f, x - ul.M(4.0f));
                frameLayout2.addView(uk5Var2, n0f.e(-1, 100, 55));
                uk5Var2.w();
                break;
            case 4:
                uw0 uw0Var = (uw0) this.b;
                sw0 sw0Var = (sw0) this.c;
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.d;
                String str4 = (String) obj;
                ArrayList arrayList2 = (ArrayList) obj2;
                if (TextUtils.isEmpty(str4)) {
                    uw0Var.u(sw0Var, "prepared_message_sent", null);
                    yv0 yv0Var = uw0Var.c;
                    if (yv0Var != null) {
                        yv0Var.c();
                    }
                    ul.f3(new c40(botWebViewContainer$BotWebViewProxy, arrayList2, (byte) 19), 500L);
                    break;
                } else {
                    uw0Var.u(sw0Var, "prepared_message_failed", uw0.x(str4, "error"));
                    break;
                }
            case 5:
                float[] fArr = (float[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ie7 ie7Var = (ie7) this.d;
                fArr[0] = ((Float) obj).floatValue();
                zArr[0] = ((Boolean) obj2).booleanValue();
                ul.r(ie7Var);
                ul.e3(ie7Var);
                break;
            case 6:
                gw1 gw1Var = (gw1) this.b;
                TL_account.getWebPagePreview getwebpagepreview = (TL_account.getWebPagePreview) this.c;
                yo1 yo1Var = (yo1) this.d;
                Boolean bool = (Boolean) obj;
                TLRPC.WebPage webPage = (TLRPC.WebPage) obj2;
                gw1Var.getClass();
                if (bool.booleanValue() && !(webPage instanceof TLRPC.TL_webPagePending)) {
                    Iterator it = gw1Var.kc.keySet().iterator();
                    while (it.hasNext() && gw1Var.kc.size() > 5) {
                        it.next();
                        it.remove();
                    }
                    gw1Var.kc.put(getwebpagepreview.message, webPage);
                }
                yo1Var.a(bool, webPage);
                break;
            case 7:
                ((ConnectionsManager) this.b).lambda$sendRequestTypedAndProcessUpdates$5((Executor) this.c, (fkc) this.d, (TLRPC.Updates) obj, (TLRPC.TL_error) obj2);
                break;
            case 8:
                final xl3 xl3Var = (xl3) this.b;
                nj1 nj1Var = (nj1) this.c;
                wd wdVar2 = (wd) this.d;
                e eVar = (e) obj;
                final Long l = (Long) obj2;
                ov0 ov0Var = new ov0((Object) xl3Var, (Object) l, (Object) nj1Var, (Object) eVar, (byte) 7);
                yt ytVar = new yt(xl3Var, wdVar2, l, (byte) 14);
                final Object[] objArr6 = objArr == true ? 1 : 0;
                mkc mkcVar = new mkc() { // from class: nj3
                    @Override // mkc
                    public final void a(Object obj3) {
                        byte b3 = objArr6;
                        Long l2 = l;
                        switch (b3) {
                            case 0:
                                Runnable runnable = (Runnable) obj3;
                                xl3 xl3Var2 = xl3Var;
                                if (xl3Var2.H.bot_admin_rights == null) {
                                    runnable.run();
                                    break;
                                } else {
                                    TLRPC.User X1 = xl3Var2.getMessagesController().X1(Long.valueOf(xl3Var2.I));
                                    qh7 messagesController = xl3Var2.getMessagesController();
                                    long longValue = l2.longValue();
                                    TLRPC.RequestPeerType requestPeerType = xl3Var2.H;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                                    Boolean bool2 = requestPeerType.bot_participant;
                                    messagesController.e5(longValue, X1, tL_chatAdminRights, null, false, xl3Var2, bool2 == null || !bool2.booleanValue(), true, null, runnable, new he(runnable, (byte) 10));
                                    break;
                                }
                            default:
                                Runnable runnable2 = (Runnable) obj3;
                                xl3 xl3Var3 = xl3Var;
                                if (xl3Var3.H.user_admin_rights == null) {
                                    runnable2.run();
                                    break;
                                } else {
                                    xl3Var3.getMessagesController().e5(l2.longValue(), uic.h(xl3Var3.getAccountInstance().a).f(), lf2.p0(xl3Var3.getMessagesController().M0(l2).admin_rights, xl3Var3.H.user_admin_rights), null, true, xl3Var3, false, true, null, runnable2, new he(runnable2, (byte) 9));
                                    break;
                                }
                        }
                    }
                };
                final byte b3 = r2 ? (byte) 1 : (byte) 0;
                Utilities.u(0, ov0Var, ytVar, mkcVar, new mkc() { // from class: nj3
                    @Override // mkc
                    public final void a(Object obj3) {
                        byte b32 = b3;
                        Long l2 = l;
                        switch (b32) {
                            case 0:
                                Runnable runnable = (Runnable) obj3;
                                xl3 xl3Var2 = xl3Var;
                                if (xl3Var2.H.bot_admin_rights == null) {
                                    runnable.run();
                                    break;
                                } else {
                                    TLRPC.User X1 = xl3Var2.getMessagesController().X1(Long.valueOf(xl3Var2.I));
                                    qh7 messagesController = xl3Var2.getMessagesController();
                                    long longValue = l2.longValue();
                                    TLRPC.RequestPeerType requestPeerType = xl3Var2.H;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                                    Boolean bool2 = requestPeerType.bot_participant;
                                    messagesController.e5(longValue, X1, tL_chatAdminRights, null, false, xl3Var2, bool2 == null || !bool2.booleanValue(), true, null, runnable, new he(runnable, (byte) 10));
                                    break;
                                }
                            default:
                                Runnable runnable2 = (Runnable) obj3;
                                xl3 xl3Var3 = xl3Var;
                                if (xl3Var3.H.user_admin_rights == null) {
                                    runnable2.run();
                                    break;
                                } else {
                                    xl3Var3.getMessagesController().e5(l2.longValue(), uic.h(xl3Var3.getAccountInstance().a).f(), lf2.p0(xl3Var3.getMessagesController().M0(l2).admin_rights, xl3Var3.H.user_admin_rights), null, true, xl3Var3, false, true, null, runnable2, new he(runnable2, (byte) 9));
                                    break;
                                }
                        }
                    }
                }, new lv0(xl3Var, wdVar2, l, nj1Var, eVar, (byte) 5));
                break;
            case 9:
                mz4 mz4Var = (mz4) this.b;
                mkc mkcVar2 = (mkc) this.c;
                jz4 jz4Var = (jz4) this.d;
                TL_payments.TL_StarGiftAuctionAcquiredGifts tL_StarGiftAuctionAcquiredGifts = (TL_payments.TL_StarGiftAuctionAcquiredGifts) obj;
                if (tL_StarGiftAuctionAcquiredGifts == null) {
                    mkcVar2.a(null);
                    break;
                } else {
                    mz4Var.getMessagesController().k4(tL_StarGiftAuctionAcquiredGifts.users, false);
                    mz4Var.getMessagesController().d4(tL_StarGiftAuctionAcquiredGifts.chats, false);
                    ArrayList<TL_stars.TL_StarGiftAuctionAcquiredGift> arrayList3 = tL_StarGiftAuctionAcquiredGifts.gifts;
                    jz4Var.g = arrayList3;
                    mkcVar2.a(arrayList3);
                    break;
                }
            case 10:
                mz4 mz4Var2 = (mz4) this.b;
                jz4 jz4Var2 = (jz4) this.c;
                oz ozVar = (oz) this.d;
                TLRPC.payments_PaymentResult payments_paymentresult = (TLRPC.payments_PaymentResult) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                jz4Var2.f = false;
                if (payments_paymentresult instanceof TLRPC.TL_payments_paymentResult) {
                    Utilities.d.b(new qg2(mz4Var2, (TLRPC.TL_payments_paymentResult) payments_paymentresult, (byte) 4));
                    ozVar.a(Boolean.TRUE, null);
                    break;
                } else {
                    Boolean bool2 = Boolean.FALSE;
                    if (tL_error2 != null) {
                        ozVar.a(bool2, tL_error2.text);
                        break;
                    } else {
                        ozVar.a(bool2, null);
                        break;
                    }
                }
            case 11:
                m05 m05Var = (m05) this.b;
                p11 p11Var3 = (p11) this.c;
                wd wdVar3 = (wd) this.d;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates != null && tL_error3 == null) {
                    qh7.s1(m05Var.a).Z3(updates, false);
                }
                ul.e3(new cf7((byte) 29, (Object) m05Var, (Object) p11Var3, (Object) wdVar3, (Object) updates, tL_error3));
                break;
            case 12:
                c cVar = (c) this.b;
                String str5 = (String) this.c;
                fkc fkcVar = (fkc) this.d;
                TL_wallet.userAddresses useraddresses = (TL_wallet.userAddresses) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                int i3 = cVar.a;
                if (useraddresses == null || useraddresses.addresses.size() <= 0) {
                    cVar.o0(new yt(cVar, fkcVar, str5, (byte) 18), str5);
                    break;
                } else {
                    qh7.s1(i3).k4(useraddresses.users, false);
                    gk7.a0(i3).o1(useraddresses.users, null, true, true);
                    TL_wallet.walletUserAddress walletuseraddress = useraddresses.addresses.get(0);
                    long j3 = walletuseraddress.user_id;
                    if (j3 != 0) {
                        cVar.O.put(Long.valueOf(j3), walletuseraddress);
                    }
                    cVar.P.put(walletuseraddress.address, walletuseraddress);
                    fkcVar.a(walletuseraddress, tL_error4 != null ? tL_error4.text : null);
                    break;
                }
                break;
            case 13:
                c cVar2 = (c) this.b;
                fkc fkcVar2 = (fkc) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                TL_wallet.userAddresses useraddresses2 = (TL_wallet.userAddresses) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (useraddresses2 == null || useraddresses2.addresses.size() <= 0) {
                    fkcVar2.a(null, tL_error5 == null ? null : tL_error5.text);
                    break;
                } else {
                    qh7.s1(cVar2.a).k4(useraddresses2.users, false);
                    TL_wallet.walletUserAddress walletuseraddress2 = useraddresses2.addresses.get(0);
                    long j4 = walletuseraddress2.user_id;
                    if (j4 != 0) {
                        long j5 = user.id;
                        if (j4 == j5) {
                            cVar2.O.put(Long.valueOf(j5), walletuseraddress2);
                            cVar2.P.put(walletuseraddress2.address, walletuseraddress2);
                            fkcVar2.a(walletuseraddress2, null);
                            break;
                        }
                    }
                    fkcVar2.a(null, tL_error5 == null ? null : tL_error5.text);
                    break;
                }
                break;
            case 14:
                c cVar3 = (c) this.b;
                mkc mkcVar3 = (mkc) this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) this.d;
                b75 b75Var = (b75) obj;
                String str6 = (String) obj2;
                if (str6 == null) {
                    if (b75Var != null) {
                        s75 s75Var = cVar3.c;
                        if (s75Var == null) {
                            mkcVar3.a("STORAGE_NULL");
                            break;
                        } else if (TextUtils.equals(s75Var.c, tL_walletState.address)) {
                            cVar3.c.q(uic.h(cVar3.a).e(), tL_walletState.public_key, b75Var, new yy1((Object) b75Var.b(), (Object) mkcVar3, (byte) 25));
                            break;
                        } else {
                            mkcVar3.a("STORAGE_CHANGED");
                            break;
                        }
                    } else {
                        str6 = "LOCAL_STORAGE_ERROR";
                    }
                }
                mkcVar3.a(str6);
                break;
            case 15:
                c cVar4 = (c) this.b;
                ds7 ds7Var = (ds7) this.c;
                String str7 = (String) this.d;
                TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                if (wallettransactions != null && !wallettransactions.transactions.isEmpty()) {
                    TL_wallet.walletTransaction wallettransaction = wallettransactions.transactions.get(0);
                    cVar4.N.put(str7, wallettransaction);
                    ds7Var.a(wallettransaction);
                    break;
                } else {
                    ds7Var.a(null);
                    break;
                }
            case 16:
                rv0 rv0Var = (rv0) this.b;
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                b75 b75Var2 = (b75) obj;
                String str10 = (String) obj2;
                if (b75Var2 == null) {
                    c.m("decrypting transaction comment, failed to get secret phrase");
                    if (str10 == null) {
                        str10 = "NULL_ERROR";
                    }
                    rv0Var.a(null, str10);
                    break;
                } else {
                    try {
                        rv0Var.a(WalletEngine2.decryptComment(b75Var2, str8, str9), null);
                        break;
                    } catch (Exception e) {
                        c.n("failed to decrypt comment", e);
                        rv0Var.a(null, e.getMessage() != null ? e.getMessage() : "NULL_ERROR");
                        return;
                    }
                }
            case 17:
                c cVar5 = (c) this.b;
                yy1 yy1Var = (yy1) this.c;
                TL_wallet.enableBackup enablebackup = (TL_wallet.enableBackup) this.d;
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj;
                String str11 = (String) obj2;
                if (importedWalletProof == null) {
                    if (str11 == null) {
                        str11 = "NULL_ERROR";
                    }
                    yy1Var.a(str11);
                    break;
                } else {
                    TL_wallet.walletOwnershipProof walletownershipproof = new TL_wallet.walletOwnershipProof();
                    enablebackup.proof = walletownershipproof;
                    walletownershipproof.timestamp = importedWalletProof.timestamp;
                    walletownershipproof.signature = importedWalletProof.signature;
                    ConnectionsManager.getInstance(cVar5.a).sendRequestTyped(enablebackup, new sc(objArr2 == true ? 1 : 0), new lg2((Object) cVar5, (Object) yy1Var, (byte) 19));
                    break;
                }
            case 18:
                c cVar6 = (c) this.b;
                g1d g1dVar = (g1d) this.c;
                y65 y65Var = (y65) this.d;
                b75 b75Var3 = (b75) obj;
                String str12 = (String) obj2;
                int i4 = cVar6.a;
                if (b75Var3 == null) {
                    c.m("disable backup: no current phrase ".concat(str12 == null ? "NULL_ERROR" : str12));
                    if (str12 == null) {
                        str12 = "NULL_ERROR";
                    }
                    g1dVar.a(str12);
                    break;
                } else {
                    c.S("disable backup: ready!");
                    if (cVar6.b == null) {
                        c.m("disable backup: no engine");
                        g1dVar.a("NULL_ENGINE");
                        break;
                    } else {
                        String y2 = cVar6.y();
                        byte[] E = cVar6.E();
                        if (TextUtils.isEmpty(y2)) {
                            c.m("disable backup: empty address");
                            g1dVar.a("NULL_ADDRESS");
                            break;
                        } else if (E == null || E.length <= 0) {
                            c.m("disable backup: no public key");
                            g1dVar.a("NULL_PUBLIC_KEY");
                            break;
                        } else {
                            try {
                                b75 b4 = y65Var.b.b();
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
                                jp1 jp1Var = new jp1(cVar6, b4, wallettransaction2, H, (byte) 23);
                                TL_wallet.sendTransfer sendtransfer = y65Var.a;
                                wallettransaction2.gasless = sendtransfer.data_gasless != null;
                                wallettransaction2.random_id = sendtransfer.random_id;
                                wallettransaction2.gaslessMessageBodyHash = sendtransfer.gaslessMessageBodyHash;
                                wallettransaction2.normalMessageBodyHash = sendtransfer.normalMessageBodyHash;
                                cVar6.p.add(0, wallettransaction2);
                                H.l();
                                H.j();
                                cVar6.d0();
                                g1dVar.a(null);
                                c.S("disable backup: prepared sendTransfer, sending");
                                ConnectionsManager.getInstance(i4).sendRequestTyped(y65Var.a, new sc(objArr3 == true ? 1 : 0), new wn1(cVar6, jp1Var, y65Var, b4, wallettransaction2, (byte) 3));
                                break;
                            } catch (IllegalStateException unused) {
                                g1dVar.a("CANCELLED");
                                return;
                            }
                        }
                    }
                }
                break;
            case 19:
                ul.e3(new r05(this.b, obj, this.c, this.d, obj2, (byte) 1));
                break;
            case 20:
                h95 h95Var = (h95) this.b;
                e95 e95Var = (e95) this.c;
                j75 j75Var = (j75) this.d;
                TLRPC.Bool bool3 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                h95Var.getClass();
                Arrays.fill(e95Var.b, (byte) 0);
                j75Var.a((tL_error6 == null && (bool3 instanceof TLRPC.TL_boolTrue)) ? null : h95.z(tL_error6, "submitConnectResult"));
                if (h95Var.e < 0) {
                    h95Var.e = h95Var.f.sendRequestTyped(new TL_wallet.tonConnectGetSessions(), new sc(objArr4 == true ? 1 : 0), new ox4(h95Var, b));
                    break;
                }
                break;
            case 21:
                h95 h95Var2 = (h95) this.b;
                d95 d95Var = (d95) this.c;
                d92 d92Var = (d92) this.d;
                TL_wallet.walletTransaction wallettransaction3 = (TL_wallet.walletTransaction) obj;
                Object obj3 = (String) obj2;
                h95Var2.getClass();
                d95Var.p = (d95Var.n || h95Var2.i(d95Var) || !h95Var2.A(d95Var) || wallettransaction3 == null || !wallettransaction3.traceSucceeded || wallettransaction3.traceIncomplete) ? false : true;
                d92Var.a(wallettransaction3, obj3);
                break;
            case 22:
                hs7 hs7Var = (hs7) this.b;
                String str13 = (String) this.c;
                ci7 ci7Var = (ci7) this.d;
                Boolean bool4 = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool4.booleanValue()) {
                        hs7Var.a().m(str13, false);
                    }
                    ci7Var.run();
                    q11.p(str13);
                    break;
                }
                break;
            case 23:
                boolean[] zArr2 = (boolean[]) this.b;
                ci7 ci7Var2 = (ci7) this.c;
                ex7 ex7Var = (ex7) this.d;
                TL_wallet.walletTransaction wallettransaction4 = (TL_wallet.walletTransaction) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    ul.r(ci7Var2);
                    if (wallettransaction4 != null) {
                        long j6 = wallettransaction4.fee;
                        if (j6 > 0) {
                            j = j6;
                            ex7Var.a(Long.valueOf(j));
                            break;
                        }
                    }
                    j = 0;
                    ex7Var.a(Long.valueOf(j));
                }
                break;
            case 24:
                kza kzaVar = (kza) this.b;
                fkc fkcVar3 = (fkc) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                TL_stars.StarGiftOnchainSalePayload starGiftOnchainSalePayload = (TL_stars.StarGiftOnchainSalePayload) obj;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                if (kzaVar != null) {
                    kzaVar.a(Boolean.FALSE);
                }
                if (starGiftOnchainSalePayload instanceof TL_stars.TL_payments_starGiftOnchainSalePayload) {
                    TL_stars.TL_payments_starGiftOnchainSalePayload tL_payments_starGiftOnchainSalePayload = (TL_stars.TL_payments_starGiftOnchainSalePayload) starGiftOnchainSalePayload;
                    if (!TextUtils.isEmpty(tL_payments_starGiftOnchainSalePayload.nft_address)) {
                        long j7 = tL_payments_starGiftOnchainSalePayload.amount;
                        if (j7 > 0 && (bArr = tL_payments_starGiftOnchainSalePayload.payload) != null && bArr.length > 0 && !tL_payments_starGiftOnchainSalePayload.gasless_available) {
                            z65Var = new z65(tL_payments_starGiftOnchainSalePayload.nft_address, j7, bArr, null, 3);
                            if (z65Var != null) {
                                if (tL_error7 == null) {
                                    tL_error7 = new TLRPC.TL_error();
                                    tL_error7.text = "WALLET_UNSUPPORTED_SEND_MODE";
                                }
                                fkcVar3.a(null, tL_error7);
                                break;
                            } else {
                                z65Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                                z65Var.i = tL_starGiftUnique;
                                z65Var.j = true;
                                fkcVar3.a(z65Var, null);
                                break;
                            }
                        }
                    }
                }
                z65Var = null;
                if (z65Var != null) {
                }
                break;
            case 25:
                qy0 qy0Var = (qy0) this.b;
                TL_account.Passkey passkey = (TL_account.Passkey) this.c;
                String str14 = (String) this.d;
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                if (passkeys != null) {
                    qy0Var.dismiss();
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
                        ul.f3(new b58(passkeysActivity, passkey, b2), 150L);
                        break;
                    }
                } else if (tL_error8 != null) {
                    new h41(qy0Var.E, qy0Var.H0).f0(str14, false);
                    break;
                }
                break;
            case 26:
                ok9 ok9Var = (ok9) this.b;
                p11 p11Var4 = (p11) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.d;
                p11Var4.b();
                if (((Boolean) obj).booleanValue()) {
                    f82 f82Var = ok9Var.W1;
                    if (f82Var != null) {
                        f82Var.a(tL_starGiftUnique2);
                    }
                    ok9Var.dismiss();
                    break;
                }
                break;
            case 27:
                m2b m2bVar = (m2b) this.b;
                uk5[] uk5VarArr2 = (uk5[]) this.c;
                FrameLayout frameLayout3 = (FrameLayout) this.d;
                View view2 = (View) obj;
                CharSequence charSequence2 = (CharSequence) obj2;
                uk5 uk5Var3 = uk5VarArr2[0];
                if (uk5Var3 != null) {
                    uk5Var3.f(true);
                }
                SpannableStringBuilder T22 = ul.T2(charSequence2);
                float x2 = ((View) ((View) view2.getParent()).getParent()).getX() + ((View) view2.getParent()).getX() + view2.getX();
                float y3 = ((View) ((View) view2.getParent()).getParent()).getY() + ((View) view2.getParent()).getY() + view2.getY();
                if (view2 instanceof c61) {
                    Layout layout2 = ((c61) view2).getLayout();
                    CharSequence text2 = layout2.getText();
                    if (text2 instanceof Spanned) {
                        Spanned spanned2 = (Spanned) text2;
                        d61[] d61VarArr2 = (d61[]) spanned2.getSpans(0, text2.length(), d61.class);
                        if (d61VarArr2.length > 0 && (d61Var2 = d61VarArr2[0]) != null) {
                            x2 = layout2.getPrimaryHorizontal(spanned2.getSpanStart(d61Var2)) + (d61VarArr2[0].a() / 2) + x2;
                            y3 += layout2.getLineTop(layout2.getLineForOffset(r6));
                        }
                    }
                }
                uk5 uk5Var4 = new uk5(m2bVar.getContext(), 3);
                uk5VarArr2[0] = uk5Var4;
                uk5Var4.q(true);
                uk5Var4.n(11.0f, 8.0f, 11.0f, 7.0f);
                uk5Var4.r(10.0f);
                uk5Var4.u(T22);
                uk5Var4.r0 = new ih(uk5Var4, (byte) 9);
                uk5Var4.setTranslationY((-ul.M(100.0f)) + y3);
                uk5Var4.h = ul.M(300.0f);
                uk5Var4.setPadding(ul.M(4.0f), ul.M(4.0f), ul.M(4.0f), ul.M(4.0f));
                uk5Var4.p(0.0f, x2 - ul.M(4.0f));
                frameLayout3.addView(uk5Var4, n0f.e(-1, 100, 55));
                uk5Var4.w();
                break;
            case 28:
                lxc lxcVar = (lxc) this.b;
                c cVar7 = (c) this.c;
                ConnectionsManager connectionsManager = (ConnectionsManager) this.d;
                Vector vector = (Vector) obj;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) obj2;
                if (vector == null) {
                    if (tL_error9 == null || (str2 = tL_error9.text) == null) {
                        str2 = "NULL_ERROR";
                    }
                    lxcVar.a(str2);
                    if (tL_error9 != null && (str3 = tL_error9.text) != null) {
                        str = str3;
                    }
                    h41.c0(str);
                    break;
                } else if (vector.objects.size() <= 0) {
                    lxcVar.a("NO_PROVIDERS");
                    h41.c0("NO_PROVIDERS");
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
                                lxcVar.a("NO_SUITABLE_PROVIDER");
                                h41.c0("NO_SUITABLE_PROVIDER");
                                break;
                            } else {
                                TL_toncenter.createOnrampSession createonrampsession = new TL_toncenter.createOnrampSession();
                                createonrampsession.address = cVar7.y();
                                createonrampsession.crypto_currency = "gram";
                                createonrampsession.base_currency = cVar7.h.g();
                                createonrampsession.provider = onrampproviderinfo.id;
                                connectionsManager.sendRequestTyped(createonrampsession, new sc(objArr5 == true ? 1 : 0), new x6b(lxcVar, (byte) 13));
                                break;
                            }
                        }
                    }
                    if (onrampproviderinfo != null) {
                    }
                }
                break;
            default:
                j1d j1dVar = (j1d) this.b;
                wd wdVar4 = (wd) this.c;
                c cVar8 = (c) this.d;
                Long l2 = (Long) obj;
                String str15 = (String) obj2;
                wdVar4.dismiss();
                if (l2 == null) {
                    h41 b0 = h41.b0(j1dVar);
                    if (str15 == null) {
                        str15 = "NULL_ERROR";
                    }
                    b0.f0(str15, false);
                    break;
                } else {
                    Activity parentActivity = j1dVar.getParentActivity();
                    if (parentActivity != null) {
                        ni2 ni2Var = new ni2(1, j1dVar.getResourceProvider(), parentActivity);
                        int i6 = svb.i6;
                        kg0 f0 = svb.f0(j1dVar.getThemedColor(i6), 7, ul.M(12.0f));
                        mwb M = qwb.M(i6);
                        nvb resourceProvider = j1dVar.getResourceProvider();
                        ni2Var.setBackground(f0);
                        qwb.j(ni2Var, f0, null, M, resourceProvider);
                        ni2Var.e(fg6.M0(2131742469, null), "", false, false, false);
                        ni2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ni2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (fg6.a0 ? 5 : 3) | 16;
                        ni2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        ni2Var.setPadding(fg6.a0 ? ul.M(4.0f) : 0, ul.M(12.0f), fg6.a0 ? 0 : ul.M(4.0f), ul.M(12.0f));
                        TextView textView = new TextView(parentActivity);
                        textView.setTextSize(1, 14.0f);
                        qwb.X(textView, svb.j5, j1dVar.getResourceProvider());
                        textView.setGravity(17);
                        int M2 = ul.M(10.0f);
                        int i7 = svb.a7;
                        ShapeDrawable b02 = svb.b0(M2, j1dVar.getThemedColor(i7));
                        mwb M3 = qwb.M(i7);
                        nvb resourceProvider2 = j1dVar.getResourceProvider();
                        textView.setBackground(b02);
                        qwb.j(textView, b02, M3, null, resourceProvider2);
                        textView.setPadding(ul.M(16.0f), ul.M(12.0f), ul.M(16.0f), ul.M(12.0f));
                        textView.setText(l2.longValue() > 0 ? fg6.V(null, null, 2131742467, c.r(l2.longValue(), false), cVar8.q(l2.longValue(), true)) : fg6.M0(2131742468, null));
                        textView.setVisibility(8);
                        ni2Var.setOnClickListener(new vpb(ni2Var, textView, (byte) 21));
                        LinearLayout l3 = gu2.l(parentActivity, 1);
                        l3.addView(ni2Var, n0f.t(-1, -2, 83, 8, 0, 8, 0));
                        l3.addView(textView, n0f.k(16.0f, 8.0f, 16.0f, 16.0f, -1, -2));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, j1dVar.getResourceProvider(), parentActivity);
                        alertDialog$Builder.a.S = fg6.M0(2131742724, null);
                        String M0 = fg6.M0(2131742725, null);
                        wd wdVar5 = alertDialog$Builder.a;
                        wdVar5.U = M0;
                        wdVar5.H = (byte) 6;
                        alertDialog$Builder.n(l3);
                        alertDialog$Builder.a.a = ul.M(312.0f);
                        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                        alertDialog$Builder.j(fg6.M0(2131742729, null), new gu((Object) j1dVar, (Object) ni2Var, (Object) cVar8, (Object) l2, (byte) 27));
                        wd wdVar6 = alertDialog$Builder.a;
                        j1dVar.showDialog(wdVar6);
                        TextView textView2 = (TextView) wdVar6.f(-1);
                        if (textView2 != null) {
                            qwb.X(textView2, svb.q7, wdVar6.r1);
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

    public /* synthetic */ p(c cVar, rv0 rv0Var, String str, String str2) {
        this.a = (byte) 16;
        this.b = rv0Var;
        this.c = str;
        this.d = str2;
    }
}
