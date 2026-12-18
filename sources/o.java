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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o implements rvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ o(e08 e08Var, String str, ln7 ln7Var, Activity activity) {
        this.a = (byte) 22;
        this.b = e08Var;
        this.c = str;
        this.d = ln7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0bcb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0258  */
    @Override // rvc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        String str;
        e S;
        c71 c71Var;
        long j;
        nd5 nd5Var;
        byte[] bArr;
        c71 c71Var2;
        String str2;
        String str3;
        int i;
        CharSequence M0;
        byte b = 15;
        byte b2 = 21;
        byte b3 = 8;
        str = "NULL_ERROR";
        TL_toncenter.onrampProviderInfo onrampproviderinfo = null;
        switch (this.a) {
            case 0:
                a1 a1Var = (a1) this.b;
                k21 k21Var = (k21) this.c;
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) this.d;
                k21Var.c(false);
                uc Q1 = ep7.s1(a1Var.a).Q1();
                Q1.b.remove(tL_aiComposeTone);
                Q1.d();
                Q1.c();
                a1Var.q1();
                break;
            case 1:
                e0 e0Var = (e0) this.b;
                f6c f6cVar = (f6c) this.c;
                TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                e0Var.Z1.setLoading(false);
                if (tL_error != null) {
                    boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(tL_error.text);
                    FrameLayout frameLayout = e0Var.Y1;
                    if (equalsIgnoreCase) {
                        a1.m1(new d51(frameLayout, f6cVar), e0Var.a);
                        break;
                    } else {
                        wz8.v(frameLayout, f6cVar, tL_error, false);
                        break;
                    }
                } else {
                    uc Q12 = ep7.s1(e0Var.a).Q1();
                    ArrayList arrayList = Q12.b;
                    if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                        long j2 = ((TL_aicompose.TL_aiComposeTone) aiComposeTone).id;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if ((arrayList.get(i2) instanceof TL_aicompose.TL_aiComposeTone) && ((TL_aicompose.TL_aiComposeTone) arrayList.get(i2)).id == j2) {
                                e0Var.dismiss();
                                S = LaunchActivity.S();
                                if (S == null) {
                                    d51.b0(S).p(aiComposeTone.emoji_id, on6.M0(2131754955, null), on6.a0(null, null, 2131754956, aiComposeTone.title)).j();
                                    break;
                                }
                            }
                        }
                    }
                    arrayList.add(0, aiComposeTone);
                    Q12.d();
                    Q12.c();
                    e0Var.dismiss();
                    S = LaunchActivity.S();
                    if (S == null) {
                    }
                }
                break;
            case 2:
                r0 r0Var = (r0) this.b;
                k21 k21Var2 = (k21) this.c;
                ee eeVar = (ee) this.d;
                k21Var2.c(false);
                eeVar.dismiss();
                r0Var.dismiss();
                uc Q13 = ep7.s1(r0Var.a).Q1();
                Q13.b.remove(r0Var.d2);
                Q13.d();
                Q13.c();
                break;
            case 3:
                v00 v00Var = (v00) this.b;
                pr5[] pr5VarArr = (pr5[]) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                View view = (View) obj;
                CharSequence charSequence = (CharSequence) obj2;
                pr5 pr5Var = pr5VarArr[0];
                if (pr5Var != null) {
                    pr5Var.f(true);
                }
                SpannableStringBuilder U2 = cm.U2(charSequence);
                float x = ((View) ((View) view.getParent()).getParent()).getX() + ((View) view.getParent()).getX() + view.getX();
                float y = ((View) ((View) view.getParent()).getParent()).getY() + ((View) view.getParent()).getY() + view.getY();
                if (view instanceof b71) {
                    Layout layout = ((b71) view).getLayout();
                    CharSequence text = layout.getText();
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        c71[] c71VarArr = (c71[]) spanned.getSpans(0, text.length(), c71.class);
                        if (c71VarArr.length > 0 && (c71Var = c71VarArr[0]) != null) {
                            x += layout.getPrimaryHorizontal(spanned.getSpanStart(c71Var)) + (c71VarArr[0].a() / 2);
                            y += layout.getLineTop(layout.getLineForOffset(r12));
                        }
                    }
                }
                pr5 pr5Var2 = new pr5(v00Var.getContext(), 3);
                pr5VarArr[0] = pr5Var2;
                pr5Var2.r(true);
                pr5Var2.o(11.0f, 8.0f, 11.0f, 7.0f);
                pr5Var2.s(10.0f);
                pr5Var2.v(U2);
                pr5Var2.u0 = new ph(pr5Var2, r2 ? (byte) 1 : (byte) 0);
                pr5Var2.setTranslationY((-cm.M(100.0f)) + y);
                pr5Var2.h = cm.M(300.0f);
                pr5Var2.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
                pr5Var2.q(0.0f, x - cm.M(4.0f));
                frameLayout2.addView(pr5Var2, zdf.e(-1, 100, 55));
                pr5Var2.x();
                break;
            case 4:
                nx0 nx0Var = (nx0) this.b;
                kx0 kx0Var = (kx0) this.c;
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.d;
                String str4 = (String) obj;
                ArrayList arrayList2 = (ArrayList) obj2;
                if (TextUtils.isEmpty(str4)) {
                    nx0Var.u(kx0Var, "prepared_message_sent", null);
                    qw0 qw0Var = nx0Var.c;
                    if (qw0Var != null) {
                        qw0Var.c();
                    }
                    cm.g3(new n40(botWebViewContainer$BotWebViewProxy, arrayList2, b2), 500L);
                    break;
                } else {
                    nx0Var.u(kx0Var, "prepared_message_failed", nx0.x(str4, "error"));
                    break;
                }
            case 5:
                float[] fArr = (float[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                tl7 tl7Var = (tl7) this.d;
                fArr[0] = ((Float) obj).floatValue();
                zArr[0] = ((Boolean) obj2).booleanValue();
                cm.r(tl7Var);
                cm.f3(tl7Var);
                break;
            case 6:
                zw1 zw1Var = (zw1) this.b;
                TL_account.getWebPagePreview getwebpagepreview = (TL_account.getWebPagePreview) this.c;
                pp1 pp1Var = (pp1) this.d;
                Boolean bool = (Boolean) obj;
                TLRPC.WebPage webPage = (TLRPC.WebPage) obj2;
                zw1Var.getClass();
                if (bool.booleanValue() && !(webPage instanceof TLRPC.TL_webPagePending)) {
                    Iterator it = zw1Var.rc.keySet().iterator();
                    while (it.hasNext() && zw1Var.rc.size() > 5) {
                        it.next();
                        it.remove();
                    }
                    zw1Var.rc.put(getwebpagepreview.message, webPage);
                }
                pp1Var.a(bool, webPage);
                break;
            case 7:
                ((ConnectionsManager) this.b).lambda$sendRequestTypedAndProcessUpdates$5((Executor) this.c, (rvc) this.d, (TLRPC.Updates) obj, (TLRPC.TL_error) obj2);
                break;
            case 8:
                final bp3 bp3Var = (bp3) this.b;
                mk1 mk1Var = (mk1) this.c;
                ee eeVar2 = (ee) this.d;
                e eVar = (e) obj;
                final Long l = (Long) obj2;
                hw0 hw0Var = new hw0((Object) bp3Var, (Object) l, (Object) mk1Var, (Object) eVar, (byte) 7);
                sd sdVar = new sd(bp3Var, eeVar2, l, b);
                final byte b4 = 0;
                yvc yvcVar = new yvc() { // from class: sm3
                    @Override // yvc
                    public final void a(Object obj3) {
                        byte b5 = b4;
                        Long l2 = l;
                        switch (b5) {
                            case 0:
                                Runnable runnable = (Runnable) obj3;
                                bp3 bp3Var2 = bp3Var;
                                if (bp3Var2.K.bot_admin_rights == null) {
                                    runnable.run();
                                    break;
                                } else {
                                    TLRPC.User X1 = bp3Var2.getMessagesController().X1(Long.valueOf(bp3Var2.L));
                                    ep7 messagesController = bp3Var2.getMessagesController();
                                    long longValue = l2.longValue();
                                    TLRPC.RequestPeerType requestPeerType = bp3Var2.K;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                                    Boolean bool2 = requestPeerType.bot_participant;
                                    messagesController.e5(longValue, X1, tL_chatAdminRights, null, false, bp3Var2, bool2 == null || !bool2.booleanValue(), true, null, runnable, new pe(runnable, (byte) 10));
                                    break;
                                }
                            default:
                                Runnable runnable2 = (Runnable) obj3;
                                bp3 bp3Var3 = bp3Var;
                                if (bp3Var3.K.user_admin_rights == null) {
                                    runnable2.run();
                                    break;
                                } else {
                                    bp3Var3.getMessagesController().e5(l2.longValue(), ztc.h(bp3Var3.getAccountInstance().a).f(), ah2.w0(bp3Var3.getMessagesController().M0(l2).admin_rights, bp3Var3.K.user_admin_rights), null, true, bp3Var3, false, true, null, runnable2, new pe(runnable2, (byte) 9));
                                    break;
                                }
                        }
                    }
                };
                final byte b5 = r2 ? (byte) 1 : (byte) 0;
                Utilities.u(0, hw0Var, sdVar, yvcVar, new yvc() { // from class: sm3
                    @Override // yvc
                    public final void a(Object obj3) {
                        byte b52 = b5;
                        Long l2 = l;
                        switch (b52) {
                            case 0:
                                Runnable runnable = (Runnable) obj3;
                                bp3 bp3Var2 = bp3Var;
                                if (bp3Var2.K.bot_admin_rights == null) {
                                    runnable.run();
                                    break;
                                } else {
                                    TLRPC.User X1 = bp3Var2.getMessagesController().X1(Long.valueOf(bp3Var2.L));
                                    ep7 messagesController = bp3Var2.getMessagesController();
                                    long longValue = l2.longValue();
                                    TLRPC.RequestPeerType requestPeerType = bp3Var2.K;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                                    Boolean bool2 = requestPeerType.bot_participant;
                                    messagesController.e5(longValue, X1, tL_chatAdminRights, null, false, bp3Var2, bool2 == null || !bool2.booleanValue(), true, null, runnable, new pe(runnable, (byte) 10));
                                    break;
                                }
                            default:
                                Runnable runnable2 = (Runnable) obj3;
                                bp3 bp3Var3 = bp3Var;
                                if (bp3Var3.K.user_admin_rights == null) {
                                    runnable2.run();
                                    break;
                                } else {
                                    bp3Var3.getMessagesController().e5(l2.longValue(), ztc.h(bp3Var3.getAccountInstance().a).f(), ah2.w0(bp3Var3.getMessagesController().M0(l2).admin_rights, bp3Var3.K.user_admin_rights), null, true, bp3Var3, false, true, null, runnable2, new pe(runnable2, (byte) 9));
                                    break;
                                }
                        }
                    }
                }, new ew0(bp3Var, eeVar2, l, mk1Var, eVar, (byte) 5));
                break;
            case 9:
                i45 i45Var = (i45) this.b;
                yvc yvcVar2 = (yvc) this.c;
                f45 f45Var = (f45) this.d;
                TL_payments.TL_StarGiftAuctionAcquiredGifts tL_StarGiftAuctionAcquiredGifts = (TL_payments.TL_StarGiftAuctionAcquiredGifts) obj;
                if (tL_StarGiftAuctionAcquiredGifts == null) {
                    yvcVar2.a(null);
                    break;
                } else {
                    i45Var.getMessagesController().k4(tL_StarGiftAuctionAcquiredGifts.users, false);
                    i45Var.getMessagesController().d4(tL_StarGiftAuctionAcquiredGifts.chats, false);
                    ArrayList<TL_stars.TL_StarGiftAuctionAcquiredGift> arrayList3 = tL_StarGiftAuctionAcquiredGifts.gifts;
                    f45Var.g = arrayList3;
                    yvcVar2.a(arrayList3);
                    break;
                }
            case 10:
                i45 i45Var2 = (i45) this.b;
                f45 f45Var2 = (f45) this.c;
                zz zzVar = (zz) this.d;
                TLRPC.payments_PaymentResult payments_paymentresult = (TLRPC.payments_PaymentResult) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                f45Var2.f = false;
                if (payments_paymentresult instanceof TLRPC.TL_payments_paymentResult) {
                    Utilities.d.b(new fi2(i45Var2, (TLRPC.TL_payments_paymentResult) payments_paymentresult, (byte) 4));
                    zzVar.a(Boolean.TRUE, null);
                    break;
                } else {
                    Boolean bool2 = Boolean.FALSE;
                    if (tL_error2 != null) {
                        zzVar.a(bool2, tL_error2.text);
                        break;
                    } else {
                        zzVar.a(bool2, null);
                        break;
                    }
                }
            case 11:
                l65 l65Var = (l65) this.b;
                k21 k21Var3 = (k21) this.c;
                ee eeVar3 = (ee) this.d;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates != null && tL_error3 == null) {
                    ep7.s1(l65Var.a).Z3(updates, false);
                }
                cm.f3(new nm7((byte) 29, (Object) l65Var, (Object) k21Var3, (Object) eeVar3, (Object) updates, tL_error3));
                break;
            case 12:
                c cVar = (c) this.b;
                String str5 = (String) this.c;
                rvc rvcVar = (rvc) this.d;
                TL_wallet.userAddresses useraddresses = (TL_wallet.userAddresses) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                int i3 = cVar.a;
                if (useraddresses == null || useraddresses.addresses.size() <= 0) {
                    cVar.o0(new sd(cVar, rvcVar, str5, (byte) 19), str5);
                    break;
                } else {
                    ep7.s1(i3).k4(useraddresses.users, false);
                    sr7.a0(i3).q1(useraddresses.users, null, true, true);
                    TL_wallet.walletUserAddress walletuseraddress = useraddresses.addresses.get(0);
                    long j3 = walletuseraddress.user_id;
                    if (j3 != 0) {
                        cVar.P.put(Long.valueOf(j3), walletuseraddress);
                    }
                    cVar.Q.put(walletuseraddress.address, walletuseraddress);
                    rvcVar.a(walletuseraddress, tL_error4 != null ? tL_error4.text : null);
                    break;
                }
                break;
            case 13:
                c cVar2 = (c) this.b;
                rvc rvcVar2 = (rvc) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                TL_wallet.userAddresses useraddresses2 = (TL_wallet.userAddresses) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (useraddresses2 == null || useraddresses2.addresses.size() <= 0) {
                    rvcVar2.a(null, tL_error5 == null ? null : tL_error5.text);
                    break;
                } else {
                    ep7.s1(cVar2.a).k4(useraddresses2.users, false);
                    TL_wallet.walletUserAddress walletuseraddress2 = useraddresses2.addresses.get(0);
                    long j4 = walletuseraddress2.user_id;
                    if (j4 != 0) {
                        long j5 = user.id;
                        if (j4 == j5) {
                            cVar2.P.put(Long.valueOf(j5), walletuseraddress2);
                            cVar2.Q.put(walletuseraddress2.address, walletuseraddress2);
                            rvcVar2.a(walletuseraddress2, null);
                            break;
                        }
                    }
                    rvcVar2.a(null, tL_error5 == null ? null : tL_error5.text);
                    break;
                }
                break;
            case 14:
                c cVar3 = (c) this.b;
                yvc yvcVar3 = (yvc) this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) this.d;
                pd5 pd5Var = (pd5) obj;
                String str6 = (String) obj2;
                if (str6 == null) {
                    if (pd5Var != null) {
                        ge5 ge5Var = cVar3.c;
                        if (ge5Var == null) {
                            yvcVar3.a("STORAGE_NULL");
                            break;
                        } else if (TextUtils.equals(ge5Var.c, tL_walletState.address)) {
                            cVar3.c.q(ztc.h(cVar3.a).e(), tL_walletState.public_key, pd5Var, new py1((Object) pd5Var.b(), (Object) yvcVar3, (byte) 26));
                            break;
                        } else {
                            yvcVar3.a("STORAGE_CHANGED");
                            break;
                        }
                    } else {
                        str6 = "LOCAL_STORAGE_ERROR";
                    }
                }
                yvcVar3.a(str6);
                break;
            case 15:
                c cVar4 = (c) this.b;
                a08 a08Var = (a08) this.c;
                String str7 = (String) this.d;
                TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                if (wallettransactions != null && !wallettransactions.transactions.isEmpty()) {
                    TL_wallet.walletTransaction wallettransaction = wallettransactions.transactions.get(0);
                    cVar4.O.put(str7, wallettransaction);
                    a08Var.a(wallettransaction);
                    break;
                } else {
                    a08Var.a(null);
                    break;
                }
            case 16:
                kw0 kw0Var = (kw0) this.b;
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                pd5 pd5Var2 = (pd5) obj;
                String str10 = (String) obj2;
                if (pd5Var2 == null) {
                    c.m("decrypting transaction comment, failed to get secret phrase");
                    if (str10 == null) {
                        str10 = "NULL_ERROR";
                    }
                    kw0Var.a(null, str10);
                    break;
                } else {
                    try {
                        kw0Var.a(WalletEngine2.decryptComment(pd5Var2, str8, str9), null);
                        break;
                    } catch (Exception e) {
                        c.n("failed to decrypt comment", e);
                        kw0Var.a(null, e.getMessage() != null ? e.getMessage() : "NULL_ERROR");
                        return;
                    }
                }
            case 17:
                c cVar5 = (c) this.b;
                py1 py1Var = (py1) this.c;
                TL_wallet.enableBackup enablebackup = (TL_wallet.enableBackup) this.d;
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj;
                String str11 = (String) obj2;
                if (importedWalletProof == null) {
                    if (str11 == null) {
                        str11 = "NULL_ERROR";
                    }
                    py1Var.a(str11);
                    break;
                } else {
                    TL_wallet.walletOwnershipProof walletownershipproof = new TL_wallet.walletOwnershipProof();
                    enablebackup.proof = walletownershipproof;
                    walletownershipproof.timestamp = importedWalletProof.timestamp;
                    walletownershipproof.signature = importedWalletProof.signature;
                    ConnectionsManager.getInstance(cVar5.a).sendRequestTyped(enablebackup, new tc((byte) 0), new ai2((Object) cVar5, (Object) py1Var, (byte) 18));
                    break;
                }
            case 18:
                c cVar6 = (c) this.b;
                ged gedVar = (ged) this.c;
                md5 md5Var = (md5) this.d;
                pd5 pd5Var3 = (pd5) obj;
                String str12 = (String) obj2;
                int i4 = cVar6.a;
                if (pd5Var3 == null) {
                    c.m("disable backup: no current phrase ".concat(str12 == null ? "NULL_ERROR" : str12));
                    if (str12 == null) {
                        str12 = "NULL_ERROR";
                    }
                    gedVar.a(str12);
                    break;
                } else {
                    c.S("disable backup: ready!");
                    if (cVar6.b == null) {
                        c.m("disable backup: no engine");
                        gedVar.a("NULL_ENGINE");
                        break;
                    } else {
                        String y2 = cVar6.y();
                        byte[] E = cVar6.E();
                        if (TextUtils.isEmpty(y2)) {
                            c.m("disable backup: empty address");
                            gedVar.a("NULL_ADDRESS");
                            break;
                        } else if (E == null || E.length <= 0) {
                            c.m("disable backup: no public key");
                            gedVar.a("NULL_PUBLIC_KEY");
                            break;
                        } else {
                            try {
                                pd5 b6 = md5Var.b.b();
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
                                eq1 eq1Var = new eq1((Object) cVar6, (Object) b6, (Object) wallettransaction2, (Object) H, (byte) 24);
                                TL_wallet.sendTransfer sendtransfer = md5Var.a;
                                wallettransaction2.gasless = sendtransfer.data_gasless != null;
                                wallettransaction2.random_id = sendtransfer.random_id;
                                wallettransaction2.gaslessMessageBodyHash = sendtransfer.gaslessMessageBodyHash;
                                wallettransaction2.normalMessageBodyHash = sendtransfer.normalMessageBodyHash;
                                cVar6.p.add(0, wallettransaction2);
                                H.l();
                                H.j();
                                cVar6.d0();
                                gedVar.a(null);
                                c.S("disable backup: prepared sendTransfer, sending");
                                ConnectionsManager.getInstance(i4).sendRequestTyped(md5Var.a, new tc((byte) 0), new so1(cVar6, eq1Var, md5Var, b6, wallettransaction2, (byte) 3));
                                break;
                            } catch (IllegalStateException unused) {
                                gedVar.a("CANCELLED");
                                return;
                            }
                        }
                    }
                }
                break;
            case 19:
                cm.f3(new q65(this.b, obj, this.c, this.d, obj2, (byte) 1));
                break;
            case 20:
                wf5 wf5Var = (wf5) this.b;
                tf5 tf5Var = (tf5) this.c;
                cd5 cd5Var = (cd5) this.d;
                TLRPC.Bool bool3 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                wf5Var.getClass();
                Arrays.fill(tf5Var.b, (byte) 0);
                cd5Var.a((tL_error6 == null && (bool3 instanceof TLRPC.TL_boolTrue)) ? null : wf5.z(tL_error6, "submitConnectResult"));
                if (wf5Var.e < 0) {
                    wf5Var.e = wf5Var.f.sendRequestTyped(new TL_wallet.tonConnectGetSessions(), new tc((byte) 0), new k25(wf5Var, b3));
                    break;
                }
                break;
            case 21:
                wf5 wf5Var2 = (wf5) this.b;
                sf5 sf5Var = (sf5) this.c;
                ia2 ia2Var = (ia2) this.d;
                TL_wallet.walletTransaction wallettransaction3 = (TL_wallet.walletTransaction) obj;
                Object obj3 = (String) obj2;
                wf5Var2.getClass();
                sf5Var.p = (sf5Var.n || wf5Var2.i(sf5Var) || !wf5Var2.A(sf5Var) || wallettransaction3 == null || !wallettransaction3.traceSucceeded || wallettransaction3.traceIncomplete) ? false : true;
                ia2Var.a(wallettransaction3, obj3);
                break;
            case 22:
                e08 e08Var = (e08) this.b;
                String str13 = (String) this.c;
                ln7 ln7Var = (ln7) this.d;
                Boolean bool4 = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool4.booleanValue()) {
                        e08Var.a().m(str13, false);
                    }
                    ln7Var.run();
                    l21.p(str13);
                    break;
                }
                break;
            case 23:
                boolean[] zArr2 = (boolean[]) this.b;
                ln7 ln7Var2 = (ln7) this.c;
                a58 a58Var = (a58) this.d;
                TL_wallet.walletTransaction wallettransaction4 = (TL_wallet.walletTransaction) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    cm.r(ln7Var2);
                    if (wallettransaction4 != null) {
                        long j6 = wallettransaction4.fee;
                        if (j6 > 0) {
                            j = j6;
                            a58Var.a(Long.valueOf(j));
                            break;
                        }
                    }
                    j = 0;
                    a58Var.a(Long.valueOf(j));
                }
                break;
            case 24:
                i9b i9bVar = (i9b) this.b;
                rvc rvcVar3 = (rvc) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                TL_stars.StarGiftOnchainSalePayload starGiftOnchainSalePayload = (TL_stars.StarGiftOnchainSalePayload) obj;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                if (i9bVar != null) {
                    i9bVar.a(Boolean.FALSE);
                }
                if (starGiftOnchainSalePayload instanceof TL_stars.TL_payments_starGiftOnchainSalePayload) {
                    TL_stars.TL_payments_starGiftOnchainSalePayload tL_payments_starGiftOnchainSalePayload = (TL_stars.TL_payments_starGiftOnchainSalePayload) starGiftOnchainSalePayload;
                    if (!TextUtils.isEmpty(tL_payments_starGiftOnchainSalePayload.nft_address)) {
                        long j7 = tL_payments_starGiftOnchainSalePayload.amount;
                        if (j7 > 0 && (bArr = tL_payments_starGiftOnchainSalePayload.payload) != null && bArr.length > 0 && !tL_payments_starGiftOnchainSalePayload.gasless_available) {
                            nd5Var = new nd5(tL_payments_starGiftOnchainSalePayload.nft_address, j7, bArr, null, 3);
                            if (nd5Var != null) {
                                if (tL_error7 == null) {
                                    tL_error7 = new TLRPC.TL_error();
                                    tL_error7.text = "WALLET_UNSUPPORTED_SEND_MODE";
                                }
                                rvcVar3.a(null, tL_error7);
                                break;
                            } else {
                                nd5Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                                nd5Var.i = tL_starGiftUnique;
                                nd5Var.j = true;
                                rvcVar3.a(nd5Var, null);
                                break;
                            }
                        }
                    }
                }
                nd5Var = null;
                if (nd5Var != null) {
                }
                break;
            case 25:
                jz0 jz0Var = (jz0) this.b;
                TL_account.Passkey passkey = (TL_account.Passkey) this.c;
                String str14 = (String) this.d;
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                if (passkeys != null) {
                    jz0Var.dismiss();
                    int i5 = 0;
                    while (i5 < passkeys.passkeys.size()) {
                        if (TextUtils.equals(passkeys.passkeys.get(i5).id, passkey.id)) {
                            passkeys.passkeys.remove(i5);
                            i5--;
                        }
                        i5++;
                    }
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        PasskeysActivity passkeysActivity = new PasskeysActivity(passkeys.passkeys);
                        S2.presentFragment(passkeysActivity);
                        cm.g3(new j18(passkeysActivity, passkey, (byte) 18), 150L);
                        break;
                    }
                } else if (tL_error8 != null) {
                    new d51(jz0Var.H, jz0Var.K0).f0(str14, false);
                    break;
                }
                break;
            case 26:
                ht9 ht9Var = (ht9) this.b;
                k21 k21Var4 = (k21) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.d;
                k21Var4.b();
                if (((Boolean) obj).booleanValue()) {
                    ht9Var.S1.c.s(tL_starGiftUnique2);
                    j92 j92Var = ht9Var.c2;
                    if (j92Var != null) {
                        j92Var.a(tL_starGiftUnique2);
                    }
                    ht9Var.dismiss();
                    break;
                }
                break;
            case 27:
                pcb pcbVar = (pcb) this.b;
                pr5[] pr5VarArr2 = (pr5[]) this.c;
                FrameLayout frameLayout3 = (FrameLayout) this.d;
                View view2 = (View) obj;
                CharSequence charSequence2 = (CharSequence) obj2;
                pr5 pr5Var3 = pr5VarArr2[0];
                if (pr5Var3 != null) {
                    pr5Var3.f(true);
                }
                SpannableStringBuilder U22 = cm.U2(charSequence2);
                float x2 = ((View) ((View) view2.getParent()).getParent()).getX() + ((View) view2.getParent()).getX() + view2.getX();
                float y3 = ((View) ((View) view2.getParent()).getParent()).getY() + ((View) view2.getParent()).getY() + view2.getY();
                if (view2 instanceof b71) {
                    Layout layout2 = ((b71) view2).getLayout();
                    CharSequence text2 = layout2.getText();
                    if (text2 instanceof Spanned) {
                        Spanned spanned2 = (Spanned) text2;
                        c71[] c71VarArr2 = (c71[]) spanned2.getSpans(0, text2.length(), c71.class);
                        if (c71VarArr2.length > 0 && (c71Var2 = c71VarArr2[0]) != null) {
                            x2 += layout2.getPrimaryHorizontal(spanned2.getSpanStart(c71Var2)) + (c71VarArr2[0].a() / 2);
                            y3 += layout2.getLineTop(layout2.getLineForOffset(r5));
                        }
                    }
                }
                pr5 pr5Var4 = new pr5(pcbVar.getContext(), 3);
                pr5VarArr2[0] = pr5Var4;
                pr5Var4.r(true);
                pr5Var4.o(11.0f, 8.0f, 11.0f, 7.0f);
                pr5Var4.s(10.0f);
                pr5Var4.v(U22);
                pr5Var4.u0 = new ph(pr5Var4, (byte) 9);
                pr5Var4.setTranslationY((-cm.M(100.0f)) + y3);
                pr5Var4.h = cm.M(300.0f);
                pr5Var4.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
                pr5Var4.q(0.0f, x2 - cm.M(4.0f));
                frameLayout3.addView(pr5Var4, zdf.e(-1, 100, 55));
                pr5Var4.x();
                break;
            case 28:
                kad kadVar = (kad) this.b;
                c cVar7 = (c) this.c;
                ConnectionsManager connectionsManager = (ConnectionsManager) this.d;
                Vector vector = (Vector) obj;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) obj2;
                if (vector == null) {
                    if (tL_error9 == null || (str2 = tL_error9.text) == null) {
                        str2 = "NULL_ERROR";
                    }
                    kadVar.a(str2);
                    if (tL_error9 != null && (str3 = tL_error9.text) != null) {
                        str = str3;
                    }
                    d51.c0(str);
                    break;
                } else if (vector.objects.size() <= 0) {
                    kadVar.a("NO_PROVIDERS");
                    d51.c0("NO_PROVIDERS");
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
                                kadVar.a("NO_SUITABLE_PROVIDER");
                                d51.c0("NO_SUITABLE_PROVIDER");
                                break;
                            } else {
                                TL_toncenter.createOnrampSession createonrampsession = new TL_toncenter.createOnrampSession();
                                createonrampsession.address = cVar7.y();
                                createonrampsession.crypto_currency = "gram";
                                createonrampsession.base_currency = cVar7.h.g();
                                createonrampsession.provider = onrampproviderinfo.id;
                                connectionsManager.sendRequestTyped(createonrampsession, new tc((byte) 0), new bhb(kadVar, b));
                                break;
                            }
                        }
                    }
                    if (onrampproviderinfo != null) {
                    }
                }
                break;
            default:
                jed jedVar = (jed) this.b;
                ee eeVar4 = (ee) this.c;
                c cVar8 = (c) this.d;
                Long l2 = (Long) obj;
                String str15 = (String) obj2;
                eeVar4.dismiss();
                if (l2 == null) {
                    d51 b0 = d51.b0(jedVar);
                    if (str15 == null) {
                        str15 = "NULL_ERROR";
                    }
                    b0.f0(str15, false);
                    break;
                } else {
                    Activity parentActivity = jedVar.getParentActivity();
                    if (parentActivity != null) {
                        gk2 gk2Var = new gk2(1, jedVar.getResourceProvider(), parentActivity);
                        int i7 = j6c.c6;
                        w2a c0 = j6c.c0(jedVar.getThemedColor(i7), 7, cm.M(12.0f));
                        i7c M = m7c.M(i7);
                        f6c resourceProvider = jedVar.getResourceProvider();
                        gk2Var.setBackground(c0);
                        m7c.j(gk2Var, c0, null, M, resourceProvider);
                        gk2Var.e(on6.M0(2131742388, null), "", false, false, false);
                        gk2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gk2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (on6.a0 ? 5 : 3) | 16;
                        gk2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        gk2Var.setPadding(on6.a0 ? cm.M(4.0f) : 0, cm.M(12.0f), on6.a0 ? 0 : cm.M(4.0f), cm.M(12.0f));
                        TextView textView = new TextView(parentActivity);
                        textView.setTextSize(1, 14.0f);
                        m7c.X(textView, j6c.d5, jedVar.getResourceProvider());
                        textView.setGravity(17);
                        int M2 = cm.M(10.0f);
                        int i8 = j6c.U6;
                        ShapeDrawable Y = j6c.Y(M2, jedVar.getThemedColor(i8));
                        i7c M3 = m7c.M(i8);
                        f6c resourceProvider2 = jedVar.getResourceProvider();
                        textView.setBackground(Y);
                        m7c.j(textView, Y, M3, null, resourceProvider2);
                        textView.setPadding(cm.M(16.0f), cm.M(12.0f), cm.M(16.0f), cm.M(12.0f));
                        if (l2.longValue() > 0) {
                            i = 0;
                            M0 = on6.V(null, null, 2131742386, c.r(l2.longValue(), false), cVar8.q(l2.longValue(), true));
                        } else {
                            i = 0;
                            M0 = on6.M0(2131742387, null);
                        }
                        textView.setText(M0);
                        textView.setVisibility(8);
                        gk2Var.setOnClickListener(new n0c(gk2Var, textView, b2));
                        LinearLayout m = nk4.m(parentActivity, 1);
                        m.addView(gk2Var, zdf.t(-1, -2, 83, 8, 0, 8, 0));
                        m.addView(textView, zdf.k(16.0f, 8.0f, 16.0f, 16.0f, -1, -2));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i, jedVar.getResourceProvider(), parentActivity);
                        alertDialog$Builder.a.V = on6.M0(2131742647, null);
                        String M02 = on6.M0(2131742648, null);
                        ee eeVar5 = alertDialog$Builder.a;
                        eeVar5.X = M02;
                        eeVar5.K = (byte) 6;
                        alertDialog$Builder.n(m);
                        alertDialog$Builder.a.a = cm.M(312.0f);
                        alertDialog$Builder.g(on6.M0(2131752564, null), null);
                        alertDialog$Builder.j(on6.M0(2131742652, null), new ou((Object) jedVar, (Object) gk2Var, (Object) cVar8, (Object) l2, (byte) 28));
                        ee eeVar6 = alertDialog$Builder.a;
                        jedVar.showDialog(eeVar6);
                        TextView textView2 = (TextView) eeVar6.d(-1);
                        if (textView2 != null) {
                            m7c.X(textView2, j6c.k7, eeVar6.m1);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ o(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ o(c cVar, kw0 kw0Var, String str, String str2) {
        this.a = (byte) 16;
        this.b = kw0Var;
        this.c = str;
        this.d = str2;
    }
}
