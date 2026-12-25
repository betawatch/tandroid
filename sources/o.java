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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class o implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ o(d18 d18Var, String str, gn7 gn7Var, Activity activity) {
        this.a = (byte) 23;
        this.b = d18Var;
        this.c = str;
        this.d = gn7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:323:0x096d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0215  */
    @Override // vwc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        e T;
        a81 a81Var;
        long j;
        se5 se5Var;
        byte[] bArr;
        a81 a81Var2;
        int i = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        switch (this.a) {
            case 0:
                a1 a1Var = (a1) this.b;
                j31 j31Var = (j31) this.c;
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) this.d;
                j31Var.c(false);
                vd U1 = cq7.w1(a1Var.a).U1();
                U1.b.remove(tL_aiComposeTone);
                U1.d();
                U1.c();
                a1Var.r1();
                break;
            case 1:
                e0 e0Var = (e0) this.b;
                z6c z6cVar = (z6c) this.c;
                TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                e0Var.Z1.setLoading(false);
                if (tL_error != null) {
                    boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(tL_error.text);
                    FrameLayout frameLayout = e0Var.Y1;
                    if (equalsIgnoreCase) {
                        a1.n1(new b61(frameLayout, z6cVar), e0Var.a);
                        break;
                    } else {
                        k09.v(frameLayout, z6cVar, tL_error, false);
                        break;
                    }
                } else {
                    vd U12 = cq7.w1(e0Var.a).U1();
                    ArrayList arrayList = U12.b;
                    if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                        long j2 = ((TL_aicompose.TL_aiComposeTone) aiComposeTone).id;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if ((arrayList.get(i2) instanceof TL_aicompose.TL_aiComposeTone) && ((TL_aicompose.TL_aiComposeTone) arrayList.get(i2)).id == j2) {
                                e0Var.dismiss();
                                T = LaunchActivity.T();
                                if (T == null) {
                                    b61.b0(T).p(aiComposeTone.emoji_id, uo6.M0(2131754955, null), uo6.a0(null, null, 2131754956, aiComposeTone.title)).j();
                                    break;
                                }
                            }
                        }
                    }
                    arrayList.add(0, aiComposeTone);
                    U12.d();
                    U12.c();
                    e0Var.dismiss();
                    T = LaunchActivity.T();
                    if (T == null) {
                    }
                }
                break;
            case 2:
                r0 r0Var = (r0) this.b;
                j31 j31Var2 = (j31) this.c;
                ef efVar = (ef) this.d;
                j31Var2.c(false);
                efVar.dismiss();
                r0Var.dismiss();
                vd U13 = cq7.w1(r0Var.a).U1();
                U13.b.remove(r0Var.d2);
                U13.d();
                U13.c();
                break;
            case 3:
                v10 v10Var = (v10) this.b;
                ss5[] ss5VarArr = (ss5[]) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                View view = (View) obj;
                CharSequence charSequence = (CharSequence) obj2;
                ss5 ss5Var = ss5VarArr[0];
                if (ss5Var != null) {
                    ss5Var.f(true);
                }
                SpannableStringBuilder V2 = cn.V2(charSequence);
                float x = ((View) ((View) view.getParent()).getParent()).getX() + ((View) view.getParent()).getX() + view.getX();
                float y = ((View) ((View) view.getParent()).getParent()).getY() + ((View) view.getParent()).getY() + view.getY();
                if (view instanceof z71) {
                    Layout layout = ((z71) view).getLayout();
                    CharSequence text = layout.getText();
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        a81[] a81VarArr = (a81[]) spanned.getSpans(0, text.length(), a81.class);
                        if (a81VarArr.length > 0 && (a81Var = a81VarArr[0]) != null) {
                            x += layout.getPrimaryHorizontal(spanned.getSpanStart(a81Var)) + (a81VarArr[0].a() / 2);
                            y += layout.getLineTop(layout.getLineForOffset(r9));
                        }
                    }
                }
                ss5 ss5Var2 = new ss5(v10Var.getContext(), 3);
                ss5VarArr[0] = ss5Var2;
                ss5Var2.r(true);
                ss5Var2.o(11.0f, 8.0f, 11.0f, 7.0f);
                ss5Var2.s(10.0f);
                ss5Var2.v(V2);
                ss5Var2.u0 = new pi(ss5Var2, r2 ? (byte) 1 : (byte) 0);
                ss5Var2.setTranslationY((-cn.M(100.0f)) + y);
                ss5Var2.h = cn.M(300.0f);
                ss5Var2.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
                ss5Var2.q(0.0f, x - cn.M(4.0f));
                frameLayout2.addView(ss5Var2, eff.e(-1, 100, 55));
                ss5Var2.y();
                break;
            case 4:
                ly0 ly0Var = (ly0) this.b;
                iy0 iy0Var = (iy0) this.c;
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.d;
                String str = (String) obj;
                ArrayList arrayList2 = (ArrayList) obj2;
                if (TextUtils.isEmpty(str)) {
                    ly0Var.u(iy0Var, "prepared_message_sent", null);
                    ox0 ox0Var = ly0Var.c;
                    if (ox0Var != null) {
                        ox0Var.c();
                    }
                    cn.h3(new a30(botWebViewContainer$BotWebViewProxy, arrayList2, (byte) 22), 500L);
                    break;
                } else {
                    ly0Var.u(iy0Var, "prepared_message_failed", ly0.x(str, "error"));
                    break;
                }
            case 5:
                float[] fArr = (float[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                xl7 xl7Var = (xl7) this.d;
                fArr[0] = ((Float) obj).floatValue();
                zArr[0] = ((Boolean) obj2).booleanValue();
                cn.r(xl7Var);
                cn.g3(xl7Var);
                break;
            case 6:
                wx1 wx1Var = (wx1) this.b;
                TLMethod_messages_getWebPagePreview tLMethod_messages_getWebPagePreview = (TLMethod_messages_getWebPagePreview) this.c;
                lq1 lq1Var = (lq1) this.d;
                Boolean bool = (Boolean) obj;
                TLRPC.WebPage webPage = (TLRPC.WebPage) obj2;
                wx1Var.getClass();
                if (bool.booleanValue() && !(webPage instanceof TLRPC.TL_webPagePending)) {
                    Iterator it = wx1Var.tc.keySet().iterator();
                    while (it.hasNext() && wx1Var.tc.size() > 5) {
                        it.next();
                        it.remove();
                    }
                    wx1Var.tc.put(tLMethod_messages_getWebPagePreview.message, webPage);
                }
                lq1Var.a(bool, webPage);
                break;
            case 7:
                ((ConnectionsManager) this.b).lambda$sendRequestTypedAndProcessUpdates$5((Executor) this.c, (vwc) this.d, (TLRPC.Updates) obj, (TLRPC.TL_error) obj2);
                break;
            case 8:
                final eq3 eq3Var = (eq3) this.b;
                jl1 jl1Var = (jl1) this.c;
                ef efVar2 = (ef) this.d;
                e eVar = (e) obj;
                final Long l = (Long) obj2;
                fx0 fx0Var = new fx0((Object) eq3Var, (Object) l, (Object) jl1Var, (Object) eVar, (byte) 7);
                se seVar = new se(eq3Var, efVar2, l, (byte) 15);
                final Object[] objArr5 = objArr == true ? 1 : 0;
                cxc cxcVar = new cxc() { // from class: vn3
                    @Override // cxc
                    public final void a(Object obj3) {
                        byte b = objArr5;
                        Long l2 = l;
                        switch (b) {
                            case 0:
                                Runnable runnable = (Runnable) obj3;
                                eq3 eq3Var2 = eq3Var;
                                if (eq3Var2.K.bot_admin_rights == null) {
                                    runnable.run();
                                    break;
                                } else {
                                    TLRPC.User b2 = eq3Var2.getMessagesController().b2(Long.valueOf(eq3Var2.L));
                                    cq7 messagesController = eq3Var2.getMessagesController();
                                    long longValue = l2.longValue();
                                    TLRPC.RequestPeerType requestPeerType = eq3Var2.K;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                                    Boolean bool2 = requestPeerType.bot_participant;
                                    messagesController.j5(longValue, b2, tL_chatAdminRights, null, false, eq3Var2, bool2 == null || !bool2.booleanValue(), true, null, runnable, new qf(runnable, (byte) 10));
                                    break;
                                }
                            default:
                                Runnable runnable2 = (Runnable) obj3;
                                eq3 eq3Var3 = eq3Var;
                                if (eq3Var3.K.user_admin_rights == null) {
                                    runnable2.run();
                                    break;
                                } else {
                                    eq3Var3.getMessagesController().j5(l2.longValue(), yuc.h(eq3Var3.getAccountInstance().a).f(), bi2.x0(eq3Var3.getMessagesController().O0(l2).admin_rights, eq3Var3.K.user_admin_rights), null, true, eq3Var3, false, true, null, runnable2, new qf(runnable2, (byte) 9));
                                    break;
                                }
                        }
                    }
                };
                final byte b = r2 ? (byte) 1 : (byte) 0;
                Utilities.u(0, fx0Var, seVar, cxcVar, new cxc() { // from class: vn3
                    @Override // cxc
                    public final void a(Object obj3) {
                        byte b2 = b;
                        Long l2 = l;
                        switch (b2) {
                            case 0:
                                Runnable runnable = (Runnable) obj3;
                                eq3 eq3Var2 = eq3Var;
                                if (eq3Var2.K.bot_admin_rights == null) {
                                    runnable.run();
                                    break;
                                } else {
                                    TLRPC.User b22 = eq3Var2.getMessagesController().b2(Long.valueOf(eq3Var2.L));
                                    cq7 messagesController = eq3Var2.getMessagesController();
                                    long longValue = l2.longValue();
                                    TLRPC.RequestPeerType requestPeerType = eq3Var2.K;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                                    Boolean bool2 = requestPeerType.bot_participant;
                                    messagesController.j5(longValue, b22, tL_chatAdminRights, null, false, eq3Var2, bool2 == null || !bool2.booleanValue(), true, null, runnable, new qf(runnable, (byte) 10));
                                    break;
                                }
                            default:
                                Runnable runnable2 = (Runnable) obj3;
                                eq3 eq3Var3 = eq3Var;
                                if (eq3Var3.K.user_admin_rights == null) {
                                    runnable2.run();
                                    break;
                                } else {
                                    eq3Var3.getMessagesController().j5(l2.longValue(), yuc.h(eq3Var3.getAccountInstance().a).f(), bi2.x0(eq3Var3.getMessagesController().O0(l2).admin_rights, eq3Var3.K.user_admin_rights), null, true, eq3Var3, false, true, null, runnable2, new qf(runnable2, (byte) 9));
                                    break;
                                }
                        }
                    }
                }, new cx0(eq3Var, efVar2, l, jl1Var, eVar, (byte) 5));
                break;
            case 9:
                k55 k55Var = (k55) this.b;
                cxc cxcVar2 = (cxc) this.c;
                h55 h55Var = (h55) this.d;
                TL_payments.TL_StarGiftAuctionAcquiredGifts tL_StarGiftAuctionAcquiredGifts = (TL_payments.TL_StarGiftAuctionAcquiredGifts) obj;
                if (tL_StarGiftAuctionAcquiredGifts == null) {
                    cxcVar2.a(null);
                    break;
                } else {
                    k55Var.getMessagesController().p4(tL_StarGiftAuctionAcquiredGifts.users, false);
                    k55Var.getMessagesController().i4(tL_StarGiftAuctionAcquiredGifts.chats, false);
                    ArrayList<TL_stars.TL_StarGiftAuctionAcquiredGift> arrayList3 = tL_StarGiftAuctionAcquiredGifts.gifts;
                    h55Var.g = arrayList3;
                    cxcVar2.a(arrayList3);
                    break;
                }
            case 10:
                k55 k55Var2 = (k55) this.b;
                h55 h55Var2 = (h55) this.c;
                a10 a10Var = (a10) this.d;
                TLRPC.payments_PaymentResult payments_paymentresult = (TLRPC.payments_PaymentResult) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                h55Var2.f = false;
                if (payments_paymentresult instanceof TLRPC.TL_payments_paymentResult) {
                    Utilities.d.b(new hj2(k55Var2, (TLRPC.TL_payments_paymentResult) payments_paymentresult, (byte) 4));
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
                r75 r75Var = (r75) this.b;
                j31 j31Var3 = (j31) this.c;
                ef efVar3 = (ef) this.d;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates != null && tL_error3 == null) {
                    cq7.w1(r75Var.a).e4(updates, false);
                }
                cn.g3(new m75((Object) r75Var, (Object) j31Var3, (Object) efVar3, (Object) updates, (Object) tL_error3, (byte) 0));
                break;
            case 12:
                c cVar = (c) this.b;
                String str2 = (String) this.c;
                vwc vwcVar = (vwc) this.d;
                TL_wallet.userAddresses useraddresses = (TL_wallet.userAddresses) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                int i3 = cVar.a;
                if (useraddresses == null || useraddresses.addresses.size() <= 0) {
                    cVar.r0(new se(cVar, vwcVar, str2, (byte) 19), str2);
                    break;
                } else {
                    cq7.w1(i3).p4(useraddresses.users, false);
                    qs7.a0(i3).q1(useraddresses.users, null, true, true);
                    TL_wallet.walletUserAddress walletuseraddress = useraddresses.addresses.get(0);
                    long j3 = walletuseraddress.user_id;
                    if (j3 != 0) {
                        cVar.P.put(Long.valueOf(j3), walletuseraddress);
                    }
                    cVar.Q.put(walletuseraddress.address, walletuseraddress);
                    vwcVar.a(walletuseraddress, tL_error4 != null ? tL_error4.text : null);
                    break;
                }
                break;
            case 13:
                c cVar2 = (c) this.b;
                vwc vwcVar2 = (vwc) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                TL_wallet.userAddresses useraddresses2 = (TL_wallet.userAddresses) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (useraddresses2 == null || useraddresses2.addresses.size() <= 0) {
                    vwcVar2.a(null, tL_error5 == null ? null : tL_error5.text);
                    break;
                } else {
                    cq7.w1(cVar2.a).p4(useraddresses2.users, false);
                    TL_wallet.walletUserAddress walletuseraddress2 = useraddresses2.addresses.get(0);
                    long j4 = walletuseraddress2.user_id;
                    if (j4 != 0) {
                        long j5 = user.id;
                        if (j4 == j5) {
                            cVar2.P.put(Long.valueOf(j5), walletuseraddress2);
                            cVar2.Q.put(walletuseraddress2.address, walletuseraddress2);
                            vwcVar2.a(walletuseraddress2, null);
                            break;
                        }
                    }
                    vwcVar2.a(null, tL_error5 == null ? null : tL_error5.text);
                    break;
                }
                break;
            case 14:
                c cVar3 = (c) this.b;
                cxc cxcVar3 = (cxc) this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) this.d;
                ue5 ue5Var = (ue5) obj;
                String str3 = (String) obj2;
                if (str3 == null) {
                    if (ue5Var != null) {
                        lf5 lf5Var = cVar3.c;
                        if (lf5Var == null) {
                            cxcVar3.a("STORAGE_NULL");
                            break;
                        } else if (TextUtils.equals(lf5Var.c, tL_walletState.address)) {
                            cVar3.c.q(yuc.h(cVar3.a).e(), tL_walletState.public_key, ue5Var, new uw1(ue5Var.b(), cxcVar3, (byte) 28));
                            break;
                        } else {
                            cxcVar3.a("STORAGE_CHANGED");
                            break;
                        }
                    } else {
                        str3 = "LOCAL_STORAGE_ERROR";
                    }
                }
                cxcVar3.a(str3);
                break;
            case 15:
                c cVar4 = (c) this.b;
                z08 z08Var = (z08) this.c;
                String str4 = (String) this.d;
                TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                if (wallettransactions != null && !wallettransactions.transactions.isEmpty()) {
                    TL_wallet.walletTransaction wallettransaction = wallettransactions.transactions.get(0);
                    cVar4.O.put(str4, wallettransaction);
                    z08Var.a(wallettransaction);
                    break;
                } else {
                    z08Var.a(null);
                    break;
                }
                break;
            case 16:
                ix0 ix0Var = (ix0) this.b;
                String str5 = (String) this.c;
                String str6 = (String) this.d;
                ue5 ue5Var2 = (ue5) obj;
                String str7 = (String) obj2;
                if (ue5Var2 == null) {
                    c.o("decrypting transaction comment, failed to get secret phrase");
                    ix0Var.a(null, str7 != null ? str7 : "NULL_ERROR");
                    break;
                } else {
                    try {
                        ix0Var.a(WalletEngine2.decryptComment(ue5Var2, str5, str6), null);
                        break;
                    } catch (Exception e) {
                        c.p("failed to decrypt comment", e);
                        ix0Var.a(null, e.getMessage() != null ? e.getMessage() : "NULL_ERROR");
                        return;
                    }
                }
            case 17:
                c cVar5 = (c) this.b;
                uw1 uw1Var = (uw1) this.c;
                TLMethod_wallet_enableBackup tLMethod_wallet_enableBackup = (TLMethod_wallet_enableBackup) this.d;
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj;
                String str8 = (String) obj2;
                if (importedWalletProof == null) {
                    uw1Var.a(str8 != null ? str8 : "NULL_ERROR");
                    break;
                } else {
                    TL_wallet.walletOwnershipProof walletownershipproof = new TL_wallet.walletOwnershipProof();
                    tLMethod_wallet_enableBackup.proof = walletownershipproof;
                    walletownershipproof.timestamp = importedWalletProof.timestamp;
                    walletownershipproof.signature = importedWalletProof.signature;
                    ConnectionsManager.getInstance(cVar5.a).sendRequestTyped(tLMethod_wallet_enableBackup, new oc(objArr2 == true ? 1 : 0), new cj2((Object) cVar5, (Object) uw1Var, (byte) 20));
                    break;
                }
            case 18:
                c cVar6 = (c) this.b;
                mfd mfdVar = (mfd) this.c;
                re5 re5Var = (re5) this.d;
                ue5 ue5Var3 = (ue5) obj;
                String str9 = (String) obj2;
                int i4 = cVar6.a;
                if (ue5Var3 == null) {
                    c.o("disable backup: no current phrase ".concat(str9 == null ? "NULL_ERROR" : str9));
                    mfdVar.a(str9 != null ? str9 : "NULL_ERROR");
                    break;
                } else {
                    c.V("disable backup: ready!");
                    if (cVar6.b == null) {
                        c.o("disable backup: no engine");
                        mfdVar.a("NULL_ENGINE");
                        break;
                    } else {
                        String A = cVar6.A();
                        byte[] G = cVar6.G();
                        if (TextUtils.isEmpty(A)) {
                            c.o("disable backup: empty address");
                            mfdVar.a("NULL_ADDRESS");
                            break;
                        } else if (G == null || G.length <= 0) {
                            c.o("disable backup: no public key");
                            mfdVar.a("NULL_PUBLIC_KEY");
                            break;
                        } else {
                            try {
                                ue5 b2 = re5Var.b.b();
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
                                br1 br1Var = new br1(cVar6, b2, wallettransaction2, J, (byte) 22);
                                TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer = re5Var.a;
                                wallettransaction2.gasless = tLMethod_wallet_sendTransfer.data_gasless != null;
                                wallettransaction2.random_id = tLMethod_wallet_sendTransfer.random_id;
                                wallettransaction2.gaslessMessageBodyHash = tLMethod_wallet_sendTransfer.gaslessMessageBodyHash;
                                wallettransaction2.normalMessageBodyHash = tLMethod_wallet_sendTransfer.normalMessageBodyHash;
                                cVar6.p.add(0, wallettransaction2);
                                J.l();
                                J.j();
                                cVar6.g0();
                                mfdVar.a(null);
                                c.V("disable backup: prepared sendTransfer, sending");
                                ConnectionsManager.getInstance(i4).sendRequestTyped(re5Var.a, new oc(objArr3 == true ? 1 : 0), new op1(cVar6, br1Var, re5Var, b2, wallettransaction2, (byte) 3));
                                break;
                            } catch (IllegalStateException unused) {
                                mfdVar.a("CANCELLED");
                                return;
                            }
                        }
                    }
                }
                break;
            case 19:
                cn.g3(new m75(this.b, obj, this.c, this.d, obj2, (byte) 2));
                break;
            case 20:
                bh5 bh5Var = (bh5) this.b;
                yg5 yg5Var = (yg5) this.c;
                fe5 fe5Var = (fe5) this.d;
                TLRPC.Bool bool3 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                bh5Var.getClass();
                Arrays.fill(yg5Var.b, (byte) 0);
                fe5Var.a((tL_error6 == null && (bool3 instanceof TLRPC.TL_boolTrue)) ? null : bh5.z(tL_error6, "submitConnectResult"));
                if (bh5Var.e < 0) {
                    bh5Var.e = bh5Var.f.sendRequestTyped(new TLMethod_wallet_tonConnectGetSessions(), new oc(objArr4 == true ? 1 : 0), new m35((Object) bh5Var, (byte) 8));
                    break;
                }
                break;
            case 21:
                bh5 bh5Var2 = (bh5) this.b;
                xg5 xg5Var = (xg5) this.c;
                db2 db2Var = (db2) this.d;
                TL_wallet.walletTransaction wallettransaction3 = (TL_wallet.walletTransaction) obj;
                Object obj3 = (String) obj2;
                bh5Var2.getClass();
                xg5Var.p = (xg5Var.n || bh5Var2.i(xg5Var) || !bh5Var2.A(xg5Var) || wallettransaction3 == null || !wallettransaction3.traceSucceeded || wallettransaction3.traceIncomplete) ? false : true;
                db2Var.a(wallettransaction3, obj3);
                break;
            case 22:
                ((fu6) this.b).w((String) this.c, (TL_account.inputSimInfo) obj, (TL_account.inputSimStatus) obj2, (String) this.d, true);
                break;
            case 23:
                d18 d18Var = (d18) this.b;
                String str10 = (String) this.c;
                gn7 gn7Var = (gn7) this.d;
                Boolean bool4 = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool4.booleanValue()) {
                        d18Var.a().m(str10, false);
                    }
                    gn7Var.run();
                    k31.p(str10);
                    break;
                }
                break;
            case 24:
                boolean[] zArr2 = (boolean[]) this.b;
                gn7 gn7Var2 = (gn7) this.c;
                b68 b68Var = (b68) this.d;
                TL_wallet.walletTransaction wallettransaction4 = (TL_wallet.walletTransaction) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    cn.r(gn7Var2);
                    if (wallettransaction4 != null) {
                        long j6 = wallettransaction4.fee;
                        if (j6 > 0) {
                            j = j6;
                            b68Var.a(Long.valueOf(j));
                            break;
                        }
                    }
                    j = 0;
                    b68Var.a(Long.valueOf(j));
                }
                break;
            case 25:
                jab jabVar = (jab) this.b;
                vwc vwcVar3 = (vwc) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                TL_stars.StarGiftOnchainSalePayload starGiftOnchainSalePayload = (TL_stars.StarGiftOnchainSalePayload) obj;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                if (jabVar != null) {
                    jabVar.a(Boolean.FALSE);
                }
                if (starGiftOnchainSalePayload instanceof TL_stars.TL_payments_starGiftOnchainSalePayload) {
                    TL_stars.TL_payments_starGiftOnchainSalePayload tL_payments_starGiftOnchainSalePayload = (TL_stars.TL_payments_starGiftOnchainSalePayload) starGiftOnchainSalePayload;
                    if (!TextUtils.isEmpty(tL_payments_starGiftOnchainSalePayload.nft_address)) {
                        long j7 = tL_payments_starGiftOnchainSalePayload.amount;
                        if (j7 > 0 && (bArr = tL_payments_starGiftOnchainSalePayload.payload) != null && bArr.length > 0 && !tL_payments_starGiftOnchainSalePayload.gasless_available) {
                            se5Var = new se5(tL_payments_starGiftOnchainSalePayload.nft_address, j7, bArr, null, 3);
                            if (se5Var != null) {
                                if (tL_error7 == null) {
                                    tL_error7 = new TLRPC.TL_error();
                                    tL_error7.text = "WALLET_UNSUPPORTED_SEND_MODE";
                                }
                                vwcVar3.a(null, tL_error7);
                                break;
                            } else {
                                se5Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                                se5Var.i = tL_starGiftUnique;
                                se5Var.j = true;
                                vwcVar3.a(se5Var, null);
                                break;
                            }
                        }
                    }
                }
                se5Var = null;
                if (se5Var != null) {
                }
                break;
            case 26:
                h01 h01Var = (h01) this.b;
                TL_account.Passkey passkey = (TL_account.Passkey) this.c;
                String str11 = (String) this.d;
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                if (passkeys != null) {
                    h01Var.dismiss();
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
                        cn.h3(new t18(passkeysActivity, passkey, (byte) 18), 150L);
                        break;
                    }
                } else if (tL_error8 != null) {
                    new b61(h01Var.H, h01Var.K0).f0(str11, false);
                    break;
                }
                break;
            case 27:
                yt9 yt9Var = (yt9) this.b;
                j31 j31Var4 = (j31) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.d;
                j31Var4.b();
                if (((Boolean) obj).booleanValue()) {
                    yt9Var.S1.d.s(tL_starGiftUnique2);
                    ea2 ea2Var = yt9Var.c2;
                    if (ea2Var != null) {
                        ea2Var.a(tL_starGiftUnique2);
                    }
                    yt9Var.dismiss();
                    break;
                }
                break;
            default:
                ndb ndbVar = (ndb) this.b;
                ss5[] ss5VarArr2 = (ss5[]) this.c;
                FrameLayout frameLayout3 = (FrameLayout) this.d;
                View view2 = (View) obj;
                CharSequence charSequence2 = (CharSequence) obj2;
                ss5 ss5Var3 = ss5VarArr2[0];
                if (ss5Var3 != null) {
                    ss5Var3.f(true);
                }
                SpannableStringBuilder V22 = cn.V2(charSequence2);
                float x2 = ((View) ((View) view2.getParent()).getParent()).getX() + ((View) view2.getParent()).getX() + view2.getX();
                float y2 = ((View) ((View) view2.getParent()).getParent()).getY() + ((View) view2.getParent()).getY() + view2.getY();
                if (view2 instanceof z71) {
                    Layout layout2 = ((z71) view2).getLayout();
                    CharSequence text2 = layout2.getText();
                    if (text2 instanceof Spanned) {
                        Spanned spanned2 = (Spanned) text2;
                        a81[] a81VarArr2 = (a81[]) spanned2.getSpans(0, text2.length(), a81.class);
                        if (a81VarArr2.length > 0 && (a81Var2 = a81VarArr2[0]) != null) {
                            x2 = layout2.getPrimaryHorizontal(spanned2.getSpanStart(a81Var2)) + (a81VarArr2[0].a() / 2) + x2;
                            y2 += layout2.getLineTop(layout2.getLineForOffset(r7));
                        }
                    }
                }
                ss5 ss5Var4 = new ss5(ndbVar.getContext(), 3);
                ss5VarArr2[0] = ss5Var4;
                ss5Var4.r(true);
                ss5Var4.o(11.0f, 8.0f, 11.0f, 7.0f);
                ss5Var4.s(10.0f);
                ss5Var4.v(V22);
                ss5Var4.u0 = new pi(ss5Var4, (byte) 9);
                ss5Var4.setTranslationY((-cn.M(100.0f)) + y2);
                ss5Var4.h = cn.M(300.0f);
                ss5Var4.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
                ss5Var4.q(0.0f, x2 - cn.M(4.0f));
                frameLayout3.addView(ss5Var4, eff.e(-1, 100, 55));
                ss5Var4.y();
                break;
        }
    }

    public /* synthetic */ o(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ o(c cVar, ix0 ix0Var, String str, String str2) {
        this.a = (byte) 16;
        this.b = ix0Var;
        this.c = str;
        this.d = str2;
    }
}
