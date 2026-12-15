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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p implements vmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ p(eu7 eu7Var, String str, ij7 ij7Var, Activity activity) {
        this.a = (byte) 22;
        this.b = eu7Var;
        this.c = str;
        this.d = ij7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0bdd  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x025d  */
    @Override // vmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        String str;
        e S;
        l61 l61Var;
        long j;
        z85 z85Var;
        byte[] bArr;
        l61 l61Var2;
        String str2;
        String str3;
        int i;
        Activity activity;
        CharSequence M0;
        byte b = 6;
        byte b2 = 8;
        str = "NULL_ERROR";
        TL_toncenter.onrampProviderInfo onrampproviderinfo = null;
        switch (this.a) {
            case 0:
                b1 b1Var = (b1) this.b;
                u11 u11Var = (u11) this.c;
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) this.d;
                u11Var.c(false);
                uc Q1 = oj7.s1(b1Var.a).Q1();
                Q1.b.remove(tL_aiComposeTone);
                Q1.d();
                Q1.c();
                b1Var.q1();
                break;
            case 1:
                f0 f0Var = (f0) this.b;
                cyb cybVar = (cyb) this.c;
                TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                f0Var.W1.setLoading(false);
                if (tL_error != null) {
                    boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(tL_error.text);
                    FrameLayout frameLayout = f0Var.V1;
                    if (equalsIgnoreCase) {
                        b1.m1(new m41(frameLayout, cybVar), f0Var.a);
                        break;
                    } else {
                        ft8.v(frameLayout, cybVar, tL_error, false);
                        break;
                    }
                } else {
                    uc Q12 = oj7.s1(f0Var.a).Q1();
                    ArrayList arrayList = Q12.b;
                    if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                        long j2 = ((TL_aicompose.TL_aiComposeTone) aiComposeTone).id;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if ((arrayList.get(i2) instanceof TL_aicompose.TL_aiComposeTone) && ((TL_aicompose.TL_aiComposeTone) arrayList.get(i2)).id == j2) {
                                f0Var.dismiss();
                                S = LaunchActivity.S();
                                if (S == null) {
                                    m41.b0(S).p(aiComposeTone.emoji_id, ki6.M0(2131754955, null), ki6.a0(null, null, 2131754956, aiComposeTone.title)).j();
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
                uc Q13 = oj7.s1(s0Var.a).Q1();
                Q13.b.remove(s0Var.a2);
                Q13.d();
                Q13.c();
                break;
            case 3:
                p00 p00Var = (p00) this.b;
                xm5[] xm5VarArr = (xm5[]) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                View view = (View) obj;
                CharSequence charSequence = (CharSequence) obj2;
                xm5 xm5Var = xm5VarArr[0];
                if (xm5Var != null) {
                    xm5Var.f(true);
                }
                SpannableStringBuilder U2 = bm.U2(charSequence);
                float x = ((View) ((View) view.getParent()).getParent()).getX() + ((View) view.getParent()).getX() + view.getX();
                float y = ((View) ((View) view.getParent()).getParent()).getY() + ((View) view.getParent()).getY() + view.getY();
                if (view instanceof k61) {
                    Layout layout = ((k61) view).getLayout();
                    CharSequence text = layout.getText();
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        l61[] l61VarArr = (l61[]) spanned.getSpans(0, text.length(), l61.class);
                        if (l61VarArr.length > 0 && (l61Var = l61VarArr[0]) != null) {
                            x = layout.getPrimaryHorizontal(spanned.getSpanStart(l61Var)) + (l61VarArr[0].a() / 2) + x;
                            y += layout.getLineTop(layout.getLineForOffset(r14));
                        }
                    }
                }
                xm5 xm5Var2 = new xm5(p00Var.getContext(), 3);
                xm5VarArr[0] = xm5Var2;
                xm5Var2.q(true);
                xm5Var2.n(11.0f, 8.0f, 11.0f, 7.0f);
                xm5Var2.r(10.0f);
                xm5Var2.u(U2);
                xm5Var2.r0 = new oh(xm5Var2, r2 ? (byte) 1 : (byte) 0);
                xm5Var2.setTranslationY((-bm.M(100.0f)) + y);
                xm5Var2.h = bm.M(300.0f);
                xm5Var2.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
                xm5Var2.p(0.0f, x - bm.M(4.0f));
                frameLayout2.addView(xm5Var2, l3f.e(-1, 100, 55));
                xm5Var2.w();
                break;
            case 4:
                zw0 zw0Var = (zw0) this.b;
                ww0 ww0Var = (ww0) this.c;
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.d;
                String str4 = (String) obj;
                ArrayList arrayList2 = (ArrayList) obj2;
                if (TextUtils.isEmpty(str4)) {
                    zw0Var.u(ww0Var, "prepared_message_sent", null);
                    cw0 cw0Var = zw0Var.c;
                    if (cw0Var != null) {
                        cw0Var.c();
                    }
                    bm.g3(new d40(botWebViewContainer$BotWebViewProxy, arrayList2, (byte) 20), 500L);
                    break;
                } else {
                    zw0Var.u(ww0Var, "prepared_message_failed", zw0.x(str4, "error"));
                    break;
                }
            case 5:
                float[] fArr = (float[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                eg7 eg7Var = (eg7) this.d;
                fArr[0] = ((Float) obj).floatValue();
                zArr[0] = ((Boolean) obj2).booleanValue();
                bm.r(eg7Var);
                bm.f3(eg7Var);
                break;
            case 6:
                gw1 gw1Var = (gw1) this.b;
                TL_account.getWebPagePreview getwebpagepreview = (TL_account.getWebPagePreview) this.c;
                yo1 yo1Var = (yo1) this.d;
                Boolean bool = (Boolean) obj;
                TLRPC.WebPage webPage = (TLRPC.WebPage) obj2;
                gw1Var.getClass();
                if (bool.booleanValue() && !(webPage instanceof TLRPC.TL_webPagePending)) {
                    Iterator it = gw1Var.nc.keySet().iterator();
                    while (it.hasNext() && gw1Var.nc.size() > 5) {
                        it.next();
                        it.remove();
                    }
                    gw1Var.nc.put(getwebpagepreview.message, webPage);
                }
                yo1Var.a(bool, webPage);
                break;
            case 7:
                ((ConnectionsManager) this.b).lambda$sendRequestTypedAndProcessUpdates$5((Executor) this.c, (vmc) this.d, (TLRPC.Updates) obj, (TLRPC.TL_error) obj2);
                break;
            case 8:
                final om3 om3Var = (om3) this.b;
                sj1 sj1Var = (sj1) this.c;
                de deVar2 = (de) this.d;
                e eVar = (e) obj;
                final Long l = (Long) obj2;
                tv0 tv0Var = new tv0((Object) om3Var, (Object) l, (Object) sj1Var, (Object) eVar, (byte) 7);
                rd rdVar = new rd(om3Var, deVar2, l, (byte) 15);
                final byte b3 = 0;
                cnc cncVar = new cnc() { // from class: fk3
                    @Override // cnc
                    public final void a(Object obj3) {
                        byte b4 = b3;
                        Long l2 = l;
                        switch (b4) {
                            case 0:
                                Runnable runnable = (Runnable) obj3;
                                om3 om3Var2 = om3Var;
                                if (om3Var2.H.bot_admin_rights == null) {
                                    runnable.run();
                                    break;
                                } else {
                                    TLRPC.User X1 = om3Var2.getMessagesController().X1(Long.valueOf(om3Var2.I));
                                    oj7 messagesController = om3Var2.getMessagesController();
                                    long longValue = l2.longValue();
                                    TLRPC.RequestPeerType requestPeerType = om3Var2.H;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                                    Boolean bool2 = requestPeerType.bot_participant;
                                    messagesController.e5(longValue, X1, tL_chatAdminRights, null, false, om3Var2, bool2 == null || !bool2.booleanValue(), true, null, runnable, new oe(runnable, (byte) 10));
                                    break;
                                }
                            default:
                                Runnable runnable2 = (Runnable) obj3;
                                om3 om3Var3 = om3Var;
                                if (om3Var3.H.user_admin_rights == null) {
                                    runnable2.run();
                                    break;
                                } else {
                                    om3Var3.getMessagesController().e5(l2.longValue(), ilc.h(om3Var3.getAccountInstance().a).f(), xf2.q0(om3Var3.getMessagesController().M0(l2).admin_rights, om3Var3.H.user_admin_rights), null, true, om3Var3, false, true, null, runnable2, new oe(runnable2, (byte) 9));
                                    break;
                                }
                        }
                    }
                };
                final byte b4 = r2 ? (byte) 1 : (byte) 0;
                Utilities.u(0, tv0Var, rdVar, cncVar, new cnc() { // from class: fk3
                    @Override // cnc
                    public final void a(Object obj3) {
                        byte b42 = b4;
                        Long l2 = l;
                        switch (b42) {
                            case 0:
                                Runnable runnable = (Runnable) obj3;
                                om3 om3Var2 = om3Var;
                                if (om3Var2.H.bot_admin_rights == null) {
                                    runnable.run();
                                    break;
                                } else {
                                    TLRPC.User X1 = om3Var2.getMessagesController().X1(Long.valueOf(om3Var2.I));
                                    oj7 messagesController = om3Var2.getMessagesController();
                                    long longValue = l2.longValue();
                                    TLRPC.RequestPeerType requestPeerType = om3Var2.H;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                                    Boolean bool2 = requestPeerType.bot_participant;
                                    messagesController.e5(longValue, X1, tL_chatAdminRights, null, false, om3Var2, bool2 == null || !bool2.booleanValue(), true, null, runnable, new oe(runnable, (byte) 10));
                                    break;
                                }
                            default:
                                Runnable runnable2 = (Runnable) obj3;
                                om3 om3Var3 = om3Var;
                                if (om3Var3.H.user_admin_rights == null) {
                                    runnable2.run();
                                    break;
                                } else {
                                    om3Var3.getMessagesController().e5(l2.longValue(), ilc.h(om3Var3.getAccountInstance().a).f(), xf2.q0(om3Var3.getMessagesController().M0(l2).admin_rights, om3Var3.H.user_admin_rights), null, true, om3Var3, false, true, null, runnable2, new oe(runnable2, (byte) 9));
                                    break;
                                }
                        }
                    }
                }, new qv0(om3Var, deVar2, l, sj1Var, eVar, (byte) 5));
                break;
            case 9:
                h05 h05Var = (h05) this.b;
                cnc cncVar2 = (cnc) this.c;
                e05 e05Var = (e05) this.d;
                TL_payments.TL_StarGiftAuctionAcquiredGifts tL_StarGiftAuctionAcquiredGifts = (TL_payments.TL_StarGiftAuctionAcquiredGifts) obj;
                if (tL_StarGiftAuctionAcquiredGifts == null) {
                    cncVar2.a(null);
                    break;
                } else {
                    h05Var.getMessagesController().k4(tL_StarGiftAuctionAcquiredGifts.users, false);
                    h05Var.getMessagesController().d4(tL_StarGiftAuctionAcquiredGifts.chats, false);
                    ArrayList<TL_stars.TL_StarGiftAuctionAcquiredGift> arrayList3 = tL_StarGiftAuctionAcquiredGifts.gifts;
                    e05Var.g = arrayList3;
                    cncVar2.a(arrayList3);
                    break;
                }
            case 10:
                h05 h05Var2 = (h05) this.b;
                e05 e05Var2 = (e05) this.c;
                tz tzVar = (tz) this.d;
                TLRPC.payments_PaymentResult payments_paymentresult = (TLRPC.payments_PaymentResult) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                e05Var2.f = false;
                if (payments_paymentresult instanceof TLRPC.TL_payments_paymentResult) {
                    Utilities.d.b(new ch2(h05Var2, (TLRPC.TL_payments_paymentResult) payments_paymentresult, (byte) 4));
                    tzVar.a(Boolean.TRUE, null);
                    break;
                } else {
                    Boolean bool2 = Boolean.FALSE;
                    if (tL_error2 != null) {
                        tzVar.a(bool2, tL_error2.text);
                        break;
                    } else {
                        tzVar.a(bool2, null);
                        break;
                    }
                }
            case 11:
                j25 j25Var = (j25) this.b;
                u11 u11Var3 = (u11) this.c;
                de deVar3 = (de) this.d;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates != null && tL_error3 == null) {
                    oj7.s1(j25Var.a).Z3(updates, false);
                }
                bm.f3(new yg7((byte) 29, (Object) j25Var, (Object) u11Var3, (Object) deVar3, (Object) updates, tL_error3));
                break;
            case 12:
                c cVar = (c) this.b;
                String str5 = (String) this.c;
                vmc vmcVar = (vmc) this.d;
                TL_wallet.userAddresses useraddresses = (TL_wallet.userAddresses) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                int i3 = cVar.a;
                if (useraddresses == null || useraddresses.addresses.size() <= 0) {
                    cVar.o0(new rd(cVar, vmcVar, str5, (byte) 19), str5);
                    break;
                } else {
                    oj7.s1(i3).k4(useraddresses.users, false);
                    cm7.a0(i3).q1(useraddresses.users, null, true, true);
                    TL_wallet.walletUserAddress walletuseraddress = useraddresses.addresses.get(0);
                    long j3 = walletuseraddress.user_id;
                    if (j3 != 0) {
                        cVar.P.put(Long.valueOf(j3), walletuseraddress);
                    }
                    cVar.Q.put(walletuseraddress.address, walletuseraddress);
                    vmcVar.a(walletuseraddress, tL_error4 != null ? tL_error4.text : null);
                    break;
                }
                break;
            case 13:
                c cVar2 = (c) this.b;
                vmc vmcVar2 = (vmc) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                TL_wallet.userAddresses useraddresses2 = (TL_wallet.userAddresses) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (useraddresses2 == null || useraddresses2.addresses.size() <= 0) {
                    vmcVar2.a(null, tL_error5 == null ? null : tL_error5.text);
                    break;
                } else {
                    oj7.s1(cVar2.a).k4(useraddresses2.users, false);
                    TL_wallet.walletUserAddress walletuseraddress2 = useraddresses2.addresses.get(0);
                    long j4 = walletuseraddress2.user_id;
                    if (j4 != 0) {
                        long j5 = user.id;
                        if (j4 == j5) {
                            cVar2.P.put(Long.valueOf(j5), walletuseraddress2);
                            cVar2.Q.put(walletuseraddress2.address, walletuseraddress2);
                            vmcVar2.a(walletuseraddress2, null);
                            break;
                        }
                    }
                    vmcVar2.a(null, tL_error5 == null ? null : tL_error5.text);
                    break;
                }
                break;
            case 14:
                c cVar3 = (c) this.b;
                cnc cncVar3 = (cnc) this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) this.d;
                b95 b95Var = (b95) obj;
                String str6 = (String) obj2;
                if (str6 == null) {
                    if (b95Var != null) {
                        s95 s95Var = cVar3.c;
                        if (s95Var == null) {
                            cncVar3.a("STORAGE_NULL");
                            break;
                        } else if (TextUtils.equals(s95Var.c, tL_walletState.address)) {
                            cVar3.c.q(ilc.h(cVar3.a).e(), tL_walletState.public_key, b95Var, new ux1((Object) b95Var.b(), (Object) cncVar3, (byte) 26));
                            break;
                        } else {
                            cncVar3.a("STORAGE_CHANGED");
                            break;
                        }
                    } else {
                        str6 = "LOCAL_STORAGE_ERROR";
                    }
                }
                cncVar3.a(str6);
                break;
            case 15:
                c cVar4 = (c) this.b;
                au7 au7Var = (au7) this.c;
                String str7 = (String) this.d;
                TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                if (wallettransactions != null && !wallettransactions.transactions.isEmpty()) {
                    TL_wallet.walletTransaction wallettransaction = wallettransactions.transactions.get(0);
                    cVar4.O.put(str7, wallettransaction);
                    au7Var.a(wallettransaction);
                    break;
                } else {
                    au7Var.a(null);
                    break;
                }
                break;
            case 16:
                wv0 wv0Var = (wv0) this.b;
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                b95 b95Var2 = (b95) obj;
                String str10 = (String) obj2;
                if (b95Var2 == null) {
                    c.m("decrypting transaction comment, failed to get secret phrase");
                    if (str10 == null) {
                        str10 = "NULL_ERROR";
                    }
                    wv0Var.a(null, str10);
                    break;
                } else {
                    try {
                        wv0Var.a(WalletEngine2.decryptComment(b95Var2, str8, str9), null);
                        break;
                    } catch (Exception e) {
                        c.n("failed to decrypt comment", e);
                        wv0Var.a(null, e.getMessage() != null ? e.getMessage() : "NULL_ERROR");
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
                    ConnectionsManager.getInstance(cVar5.a).sendRequestTyped(enablebackup, new tc((byte) 0), new xg2((Object) cVar5, (Object) ux1Var, (byte) 18));
                    break;
                }
            case 18:
                c cVar6 = (c) this.b;
                y3d y3dVar = (y3d) this.c;
                y85 y85Var = (y85) this.d;
                b95 b95Var3 = (b95) obj;
                String str12 = (String) obj2;
                int i4 = cVar6.a;
                if (b95Var3 == null) {
                    c.m("disable backup: no current phrase ".concat(str12 == null ? "NULL_ERROR" : str12));
                    if (str12 == null) {
                        str12 = "NULL_ERROR";
                    }
                    y3dVar.a(str12);
                    break;
                } else {
                    c.S("disable backup: ready!");
                    if (cVar6.b == null) {
                        c.m("disable backup: no engine");
                        y3dVar.a("NULL_ENGINE");
                        break;
                    } else {
                        String y2 = cVar6.y();
                        byte[] E = cVar6.E();
                        if (TextUtils.isEmpty(y2)) {
                            c.m("disable backup: empty address");
                            y3dVar.a("NULL_ADDRESS");
                            break;
                        } else if (E == null || E.length <= 0) {
                            c.m("disable backup: no public key");
                            y3dVar.a("NULL_PUBLIC_KEY");
                            break;
                        } else {
                            try {
                                b95 b5 = y85Var.b.b();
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
                                kp1 kp1Var = new kp1(cVar6, b5, wallettransaction2, H, (byte) 24);
                                TL_wallet.sendTransfer sendtransfer = y85Var.a;
                                wallettransaction2.gasless = sendtransfer.data_gasless != null;
                                wallettransaction2.random_id = sendtransfer.random_id;
                                wallettransaction2.gaslessMessageBodyHash = sendtransfer.gaslessMessageBodyHash;
                                wallettransaction2.normalMessageBodyHash = sendtransfer.normalMessageBodyHash;
                                cVar6.p.add(0, wallettransaction2);
                                H.l();
                                H.j();
                                cVar6.d0();
                                y3dVar.a(null);
                                c.S("disable backup: prepared sendTransfer, sending");
                                ConnectionsManager.getInstance(i4).sendRequestTyped(y85Var.a, new tc((byte) 0), new xn1(cVar6, kp1Var, y85Var, b5, wallettransaction2, (byte) 3));
                                break;
                            } catch (IllegalStateException unused) {
                                y3dVar.a("CANCELLED");
                                return;
                            }
                        }
                    }
                }
                break;
            case 19:
                bm.f3(new o25(this.b, obj, this.c, this.d, obj2, (byte) 1));
                break;
            case 20:
                ib5 ib5Var = (ib5) this.b;
                fb5 fb5Var = (fb5) this.c;
                o85 o85Var = (o85) this.d;
                TLRPC.Bool bool3 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                ib5Var.getClass();
                Arrays.fill(fb5Var.b, (byte) 0);
                o85Var.a((tL_error6 == null && (bool3 instanceof TLRPC.TL_boolTrue)) ? null : ib5.z(tL_error6, "submitConnectResult"));
                if (ib5Var.e < 0) {
                    ib5Var.e = ib5Var.f.sendRequestTyped(new TL_wallet.tonConnectGetSessions(), new tc((byte) 0), new jy4(ib5Var, b2));
                    break;
                }
                break;
            case 21:
                ib5 ib5Var2 = (ib5) this.b;
                eb5 eb5Var = (eb5) this.c;
                f92 f92Var = (f92) this.d;
                TL_wallet.walletTransaction wallettransaction3 = (TL_wallet.walletTransaction) obj;
                Object obj3 = (String) obj2;
                ib5Var2.getClass();
                eb5Var.p = (eb5Var.n || ib5Var2.i(eb5Var) || !ib5Var2.A(eb5Var) || wallettransaction3 == null || !wallettransaction3.traceSucceeded || wallettransaction3.traceIncomplete) ? false : true;
                f92Var.a(wallettransaction3, obj3);
                break;
            case 22:
                eu7 eu7Var = (eu7) this.b;
                String str13 = (String) this.c;
                ij7 ij7Var = (ij7) this.d;
                Boolean bool4 = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool4.booleanValue()) {
                        eu7Var.a().m(str13, false);
                    }
                    ij7Var.run();
                    v11.p(str13);
                    break;
                }
                break;
            case 23:
                boolean[] zArr2 = (boolean[]) this.b;
                ij7 ij7Var2 = (ij7) this.c;
                zy7 zy7Var = (zy7) this.d;
                TL_wallet.walletTransaction wallettransaction4 = (TL_wallet.walletTransaction) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    bm.r(ij7Var2);
                    if (wallettransaction4 != null) {
                        long j6 = wallettransaction4.fee;
                        if (j6 > 0) {
                            j = j6;
                            zy7Var.a(Long.valueOf(j));
                            break;
                        }
                    }
                    j = 0;
                    zy7Var.a(Long.valueOf(j));
                }
                break;
            case 24:
                q1b q1bVar = (q1b) this.b;
                vmc vmcVar3 = (vmc) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                TL_stars.StarGiftOnchainSalePayload starGiftOnchainSalePayload = (TL_stars.StarGiftOnchainSalePayload) obj;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                if (q1bVar != null) {
                    q1bVar.a(Boolean.FALSE);
                }
                if (starGiftOnchainSalePayload instanceof TL_stars.TL_payments_starGiftOnchainSalePayload) {
                    TL_stars.TL_payments_starGiftOnchainSalePayload tL_payments_starGiftOnchainSalePayload = (TL_stars.TL_payments_starGiftOnchainSalePayload) starGiftOnchainSalePayload;
                    if (!TextUtils.isEmpty(tL_payments_starGiftOnchainSalePayload.nft_address)) {
                        long j7 = tL_payments_starGiftOnchainSalePayload.amount;
                        if (j7 > 0 && (bArr = tL_payments_starGiftOnchainSalePayload.payload) != null && bArr.length > 0 && !tL_payments_starGiftOnchainSalePayload.gasless_available) {
                            z85Var = new z85(tL_payments_starGiftOnchainSalePayload.nft_address, j7, bArr, null, 3);
                            if (z85Var != null) {
                                if (tL_error7 == null) {
                                    tL_error7 = new TLRPC.TL_error();
                                    tL_error7.text = "WALLET_UNSUPPORTED_SEND_MODE";
                                }
                                vmcVar3.a(null, tL_error7);
                                break;
                            } else {
                                z85Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                                z85Var.i = tL_starGiftUnique;
                                z85Var.j = true;
                                vmcVar3.a(z85Var, null);
                                break;
                            }
                        }
                    }
                }
                z85Var = null;
                if (z85Var != null) {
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
                        bm.g3(new k28(passkeysActivity, passkey, b), 150L);
                        break;
                    }
                } else if (tL_error8 != null) {
                    new m41(vy0Var.E, vy0Var.H0).f0(str14, false);
                    break;
                }
                break;
            case 26:
                jm9 jm9Var = (jm9) this.b;
                u11 u11Var4 = (u11) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.d;
                u11Var4.b();
                if (((Boolean) obj).booleanValue()) {
                    jm9Var.P1.c.s(tL_starGiftUnique2);
                    g82 g82Var = jm9Var.Z1;
                    if (g82Var != null) {
                        g82Var.a(tL_starGiftUnique2);
                    }
                    jm9Var.dismiss();
                    break;
                }
                break;
            case 27:
                v4b v4bVar = (v4b) this.b;
                xm5[] xm5VarArr2 = (xm5[]) this.c;
                FrameLayout frameLayout3 = (FrameLayout) this.d;
                View view2 = (View) obj;
                CharSequence charSequence2 = (CharSequence) obj2;
                xm5 xm5Var3 = xm5VarArr2[0];
                if (xm5Var3 != null) {
                    xm5Var3.f(true);
                }
                SpannableStringBuilder U22 = bm.U2(charSequence2);
                float x2 = ((View) ((View) view2.getParent()).getParent()).getX() + ((View) view2.getParent()).getX() + view2.getX();
                float y3 = ((View) ((View) view2.getParent()).getParent()).getY() + ((View) view2.getParent()).getY() + view2.getY();
                if (view2 instanceof k61) {
                    Layout layout2 = ((k61) view2).getLayout();
                    CharSequence text2 = layout2.getText();
                    if (text2 instanceof Spanned) {
                        Spanned spanned2 = (Spanned) text2;
                        l61[] l61VarArr2 = (l61[]) spanned2.getSpans(0, text2.length(), l61.class);
                        if (l61VarArr2.length > 0 && (l61Var2 = l61VarArr2[0]) != null) {
                            x2 = layout2.getPrimaryHorizontal(spanned2.getSpanStart(l61Var2)) + (l61VarArr2[0].a() / 2) + x2;
                            y3 += layout2.getLineTop(layout2.getLineForOffset(r11));
                        }
                    }
                }
                xm5 xm5Var4 = new xm5(v4bVar.getContext(), 3);
                xm5VarArr2[0] = xm5Var4;
                xm5Var4.q(true);
                xm5Var4.n(11.0f, 8.0f, 11.0f, 7.0f);
                xm5Var4.r(10.0f);
                xm5Var4.u(U22);
                xm5Var4.r0 = new oh(xm5Var4, (byte) 9);
                xm5Var4.setTranslationY((-bm.M(100.0f)) + y3);
                xm5Var4.h = bm.M(300.0f);
                xm5Var4.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
                xm5Var4.p(0.0f, x2 - bm.M(4.0f));
                frameLayout3.addView(xm5Var4, l3f.e(-1, 100, 55));
                xm5Var4.w();
                break;
            case 28:
                b0d b0dVar = (b0d) this.b;
                c cVar7 = (c) this.c;
                ConnectionsManager connectionsManager = (ConnectionsManager) this.d;
                Vector vector = (Vector) obj;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) obj2;
                if (vector == null) {
                    if (tL_error9 == null || (str2 = tL_error9.text) == null) {
                        str2 = "NULL_ERROR";
                    }
                    b0dVar.a(str2);
                    if (tL_error9 != null && (str3 = tL_error9.text) != null) {
                        str = str3;
                    }
                    m41.c0(str);
                    break;
                } else if (vector.objects.size() <= 0) {
                    b0dVar.a("NO_PROVIDERS");
                    m41.c0("NO_PROVIDERS");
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
                                b0dVar.a("NO_SUITABLE_PROVIDER");
                                m41.c0("NO_SUITABLE_PROVIDER");
                                break;
                            } else {
                                TL_toncenter.createOnrampSession createonrampsession = new TL_toncenter.createOnrampSession();
                                createonrampsession.address = cVar7.y();
                                createonrampsession.crypto_currency = "gram";
                                createonrampsession.base_currency = cVar7.h.g();
                                createonrampsession.provider = onrampproviderinfo.id;
                                connectionsManager.sendRequestTyped(createonrampsession, new tc((byte) 0), new i9b(b0dVar, (byte) 13));
                                break;
                            }
                        }
                    }
                    if (onrampproviderinfo != null) {
                    }
                }
                break;
            default:
                b4d b4dVar = (b4d) this.b;
                de deVar4 = (de) this.c;
                c cVar8 = (c) this.d;
                Long l2 = (Long) obj;
                String str15 = (String) obj2;
                deVar4.dismiss();
                if (l2 == null) {
                    m41 b0 = m41.b0(b4dVar);
                    if (str15 == null) {
                        str15 = "NULL_ERROR";
                    }
                    b0.f0(str15, false);
                    break;
                } else {
                    Activity parentActivity = b4dVar.getParentActivity();
                    if (parentActivity != null) {
                        dj2 dj2Var = new dj2(1, b4dVar.getResourceProvider(), parentActivity);
                        int i7 = gyb.c6;
                        zv9 c0 = gyb.c0(b4dVar.getThemedColor(i7), 7, bm.M(12.0f));
                        ezb M = izb.M(i7);
                        cyb resourceProvider = b4dVar.getResourceProvider();
                        dj2Var.setBackground(c0);
                        izb.j(dj2Var, c0, null, M, resourceProvider);
                        dj2Var.e(ki6.M0(2131742426, null), "", false, false, false);
                        dj2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) dj2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (ki6.a0 ? 5 : 3) | 16;
                        dj2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        dj2Var.setPadding(ki6.a0 ? bm.M(4.0f) : 0, bm.M(12.0f), ki6.a0 ? 0 : bm.M(4.0f), bm.M(12.0f));
                        TextView textView = new TextView(parentActivity);
                        textView.setTextSize(1, 14.0f);
                        izb.X(textView, gyb.d5, b4dVar.getResourceProvider());
                        textView.setGravity(17);
                        int M2 = bm.M(10.0f);
                        int i8 = gyb.U6;
                        ShapeDrawable Y = gyb.Y(M2, b4dVar.getThemedColor(i8));
                        ezb M3 = izb.M(i8);
                        cyb resourceProvider2 = b4dVar.getResourceProvider();
                        textView.setBackground(Y);
                        izb.j(textView, Y, M3, null, resourceProvider2);
                        textView.setPadding(bm.M(16.0f), bm.M(12.0f), bm.M(16.0f), bm.M(12.0f));
                        if (l2.longValue() > 0) {
                            i = 0;
                            activity = parentActivity;
                            M0 = ki6.V(null, null, 2131742424, c.r(l2.longValue(), false), cVar8.q(l2.longValue(), true));
                        } else {
                            i = 0;
                            activity = parentActivity;
                            M0 = ki6.M0(2131742425, null);
                        }
                        textView.setText(M0);
                        textView.setVisibility(8);
                        dj2Var.setOnClickListener(new msb(dj2Var, textView, (byte) 21));
                        Activity activity2 = activity;
                        LinearLayout k = zu2.k(activity2, 1);
                        k.addView(dj2Var, l3f.t(-1, -2, 83, 8, 0, 8, 0));
                        k.addView(textView, l3f.k(16.0f, 8.0f, 16.0f, 16.0f, -1, -2));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i, b4dVar.getResourceProvider(), activity2);
                        alertDialog$Builder.a.S = ki6.M0(2131742684, null);
                        String M02 = ki6.M0(2131742685, null);
                        de deVar5 = alertDialog$Builder.a;
                        deVar5.U = M02;
                        deVar5.H = (byte) 6;
                        alertDialog$Builder.n(k);
                        alertDialog$Builder.a.a = bm.M(312.0f);
                        alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                        alertDialog$Builder.j(ki6.M0(2131742689, null), new mu((Object) b4dVar, (Object) dj2Var, (Object) cVar8, (Object) l2, (byte) 27));
                        de deVar6 = alertDialog$Builder.a;
                        b4dVar.showDialog(deVar6);
                        TextView textView2 = (TextView) deVar6.d(-1);
                        if (textView2 != null) {
                            izb.X(textView2, gyb.k7, deVar6.j1);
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
