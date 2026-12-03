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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p implements iic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ p(fr7 fr7Var, String str, th7 th7Var, Activity activity) {
        this.a = (byte) 22;
        this.b = fr7Var;
        this.c = str;
        this.d = th7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0bb0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0255  */
    @Override // iic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        String str;
        e S;
        x51 x51Var;
        long j;
        j65 j65Var;
        byte[] bArr;
        x51 x51Var2;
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
                j11 j11Var = (j11) this.c;
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) this.d;
                j11Var.c(false);
                qc Q1 = yg7.s1(b1Var.a).Q1();
                Q1.b.remove(tL_aiComposeTone);
                Q1.d();
                Q1.c();
                b1Var.q1();
                break;
            case 1:
                f0 f0Var = (f0) this.b;
                rtb rtbVar = (rtb) this.c;
                TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                f0Var.W1.setLoading(false);
                if (tL_error != null) {
                    boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(tL_error.text);
                    FrameLayout frameLayout = f0Var.V1;
                    if (equalsIgnoreCase) {
                        b1.m1(new b41(frameLayout, rtbVar), f0Var.a);
                        break;
                    } else {
                        np8.u(frameLayout, rtbVar, tL_error, false);
                        break;
                    }
                } else {
                    qc Q12 = yg7.s1(f0Var.a).Q1();
                    ArrayList arrayList = Q12.b;
                    if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                        long j2 = ((TL_aicompose.TL_aiComposeTone) aiComposeTone).id;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if ((arrayList.get(i2) instanceof TL_aicompose.TL_aiComposeTone) && ((TL_aicompose.TL_aiComposeTone) arrayList.get(i2)).id == j2) {
                                f0Var.dismiss();
                                S = LaunchActivity.S();
                                if (S == null) {
                                    b41.b0(S).p(aiComposeTone.emoji_id, of6.M0(2131754955, null), of6.a0(null, null, 2131754956, aiComposeTone.title)).j();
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
                j11 j11Var2 = (j11) this.c;
                pd pdVar = (pd) this.d;
                j11Var2.c(false);
                pdVar.dismiss();
                s0Var.dismiss();
                qc Q13 = yg7.s1(s0Var.a).Q1();
                Q13.b.remove(s0Var.a2);
                Q13.d();
                Q13.c();
                break;
            case 3:
                d00 d00Var = (d00) this.b;
                ek5[] ek5VarArr = (ek5[]) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                View view = (View) obj;
                CharSequence charSequence = (CharSequence) obj2;
                ek5 ek5Var = ek5VarArr[0];
                if (ek5Var != null) {
                    ek5Var.f(true);
                }
                SpannableStringBuilder S2 = ol.S2(charSequence);
                float x = ((View) ((View) view.getParent()).getParent()).getX() + ((View) view.getParent()).getX() + view.getX();
                float y = ((View) ((View) view.getParent()).getParent()).getY() + ((View) view.getParent()).getY() + view.getY();
                if (view instanceof w51) {
                    Layout layout = ((w51) view).getLayout();
                    CharSequence text = layout.getText();
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        x51[] x51VarArr = (x51[]) spanned.getSpans(0, text.length(), x51.class);
                        if (x51VarArr.length > 0 && (x51Var = x51VarArr[0]) != null) {
                            x += layout.getPrimaryHorizontal(spanned.getSpanStart(x51Var)) + (x51VarArr[0].a() / 2);
                            y += layout.getLineTop(layout.getLineForOffset(r10));
                        }
                    }
                }
                ek5 ek5Var2 = new ek5(d00Var.getContext(), 3);
                ek5VarArr[0] = ek5Var2;
                ek5Var2.q(true);
                ek5Var2.n(11.0f, 8.0f, 11.0f, 7.0f);
                ek5Var2.r(10.0f);
                ek5Var2.u(S2);
                ek5Var2.r0 = new bh(ek5Var2, r2 ? (byte) 1 : (byte) 0);
                ek5Var2.setTranslationY((-ol.M(100.0f)) + y);
                ek5Var2.h = ol.M(300.0f);
                ek5Var2.setPadding(ol.M(4.0f), ol.M(4.0f), ol.M(4.0f), ol.M(4.0f));
                ek5Var2.p(0.0f, x - ol.M(4.0f));
                frameLayout2.addView(ek5Var2, sye.e(-1, 100, 55));
                ek5Var2.w();
                break;
            case 4:
                ow0 ow0Var = (ow0) this.b;
                mw0 mw0Var = (mw0) this.c;
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.d;
                String str4 = (String) obj;
                ArrayList arrayList2 = (ArrayList) obj2;
                if (TextUtils.isEmpty(str4)) {
                    ow0Var.u(mw0Var, "prepared_message_sent", null);
                    sv0 sv0Var = ow0Var.c;
                    if (sv0Var != null) {
                        sv0Var.c();
                    }
                    ol.e3(new w30(botWebViewContainer$BotWebViewProxy, arrayList2, (byte) 19), 500L);
                    break;
                } else {
                    ow0Var.u(mw0Var, "prepared_message_failed", ow0.x(str4, "error"));
                    break;
                }
            case 5:
                float[] fArr = (float[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                qd7 qd7Var = (qd7) this.d;
                fArr[0] = ((Float) obj).floatValue();
                zArr[0] = ((Boolean) obj2).booleanValue();
                ol.r(qd7Var);
                ol.d3(qd7Var);
                break;
            case 6:
                bw1 bw1Var = (bw1) this.b;
                TL_account.getWebPagePreview getwebpagepreview = (TL_account.getWebPagePreview) this.c;
                qo1 qo1Var = (qo1) this.d;
                Boolean bool = (Boolean) obj;
                TLRPC.WebPage webPage = (TLRPC.WebPage) obj2;
                bw1Var.getClass();
                if (bool.booleanValue() && !(webPage instanceof TLRPC.TL_webPagePending)) {
                    Iterator it = bw1Var.fc.keySet().iterator();
                    while (it.hasNext() && bw1Var.fc.size() > 5) {
                        it.next();
                        it.remove();
                    }
                    bw1Var.fc.put(getwebpagepreview.message, webPage);
                }
                qo1Var.a(bool, webPage);
                break;
            case 7:
                ((ConnectionsManager) this.b).lambda$sendRequestTypedAndProcessUpdates$5((Executor) this.c, (iic) this.d, (TLRPC.Updates) obj, (TLRPC.TL_error) obj2);
                break;
            case 8:
                final rl3 rl3Var = (rl3) this.b;
                hj1 hj1Var = (hj1) this.c;
                pd pdVar2 = (pd) this.d;
                e eVar = (e) obj;
                final Long l = (Long) obj2;
                iv0 iv0Var = new iv0((Object) rl3Var, (Object) l, (Object) hj1Var, (Object) eVar, (byte) 7);
                st stVar = new st(rl3Var, pdVar2, l, (byte) 14);
                final Object[] objArr6 = objArr == true ? 1 : 0;
                pic picVar = new pic() { // from class: hj3
                    @Override // pic
                    public final void a(Object obj3) {
                        byte b2 = objArr6;
                        Long l2 = l;
                        switch (b2) {
                            case 0:
                                Runnable runnable = (Runnable) obj3;
                                rl3 rl3Var2 = rl3Var;
                                if (rl3Var2.H.bot_admin_rights == null) {
                                    runnable.run();
                                    break;
                                } else {
                                    TLRPC.User X1 = rl3Var2.getMessagesController().X1(Long.valueOf(rl3Var2.I));
                                    yg7 messagesController = rl3Var2.getMessagesController();
                                    long longValue = l2.longValue();
                                    TLRPC.RequestPeerType requestPeerType = rl3Var2.H;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                                    Boolean bool2 = requestPeerType.bot_participant;
                                    messagesController.c5(longValue, X1, tL_chatAdminRights, null, false, rl3Var2, bool2 == null || !bool2.booleanValue(), true, null, runnable, new ae(runnable, (byte) 10));
                                    break;
                                }
                            default:
                                Runnable runnable2 = (Runnable) obj3;
                                rl3 rl3Var3 = rl3Var;
                                if (rl3Var3.H.user_admin_rights == null) {
                                    runnable2.run();
                                    break;
                                } else {
                                    rl3Var3.getMessagesController().c5(l2.longValue(), xgc.h(rl3Var3.getAccountInstance().a).f(), gf2.p0(rl3Var3.getMessagesController().M0(l2).admin_rights, rl3Var3.H.user_admin_rights), null, true, rl3Var3, false, true, null, runnable2, new ae(runnable2, (byte) 9));
                                    break;
                                }
                        }
                    }
                };
                final byte b2 = r2 ? (byte) 1 : (byte) 0;
                Utilities.u(0, iv0Var, stVar, picVar, new pic() { // from class: hj3
                    @Override // pic
                    public final void a(Object obj3) {
                        byte b22 = b2;
                        Long l2 = l;
                        switch (b22) {
                            case 0:
                                Runnable runnable = (Runnable) obj3;
                                rl3 rl3Var2 = rl3Var;
                                if (rl3Var2.H.bot_admin_rights == null) {
                                    runnable.run();
                                    break;
                                } else {
                                    TLRPC.User X1 = rl3Var2.getMessagesController().X1(Long.valueOf(rl3Var2.I));
                                    yg7 messagesController = rl3Var2.getMessagesController();
                                    long longValue = l2.longValue();
                                    TLRPC.RequestPeerType requestPeerType = rl3Var2.H;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                                    Boolean bool2 = requestPeerType.bot_participant;
                                    messagesController.c5(longValue, X1, tL_chatAdminRights, null, false, rl3Var2, bool2 == null || !bool2.booleanValue(), true, null, runnable, new ae(runnable, (byte) 10));
                                    break;
                                }
                            default:
                                Runnable runnable2 = (Runnable) obj3;
                                rl3 rl3Var3 = rl3Var;
                                if (rl3Var3.H.user_admin_rights == null) {
                                    runnable2.run();
                                    break;
                                } else {
                                    rl3Var3.getMessagesController().c5(l2.longValue(), xgc.h(rl3Var3.getAccountInstance().a).f(), gf2.p0(rl3Var3.getMessagesController().M0(l2).admin_rights, rl3Var3.H.user_admin_rights), null, true, rl3Var3, false, true, null, runnable2, new ae(runnable2, (byte) 9));
                                    break;
                                }
                        }
                    }
                }, new fv0(rl3Var, pdVar2, l, hj1Var, eVar, (byte) 5));
                break;
            case 9:
                wy4 wy4Var = (wy4) this.b;
                pic picVar2 = (pic) this.c;
                ty4 ty4Var = (ty4) this.d;
                TL_payments.TL_StarGiftAuctionAcquiredGifts tL_StarGiftAuctionAcquiredGifts = (TL_payments.TL_StarGiftAuctionAcquiredGifts) obj;
                if (tL_StarGiftAuctionAcquiredGifts == null) {
                    picVar2.a(null);
                    break;
                } else {
                    wy4Var.getMessagesController().i4(tL_StarGiftAuctionAcquiredGifts.users, false);
                    wy4Var.getMessagesController().b4(tL_StarGiftAuctionAcquiredGifts.chats, false);
                    ArrayList<TL_stars.TL_StarGiftAuctionAcquiredGift> arrayList3 = tL_StarGiftAuctionAcquiredGifts.gifts;
                    ty4Var.g = arrayList3;
                    picVar2.a(arrayList3);
                    break;
                }
            case 10:
                wy4 wy4Var2 = (wy4) this.b;
                ty4 ty4Var2 = (ty4) this.c;
                iz izVar = (iz) this.d;
                TLRPC.payments_PaymentResult payments_paymentresult = (TLRPC.payments_PaymentResult) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ty4Var2.f = false;
                if (payments_paymentresult instanceof TLRPC.TL_payments_paymentResult) {
                    Utilities.d.c(new lg2(wy4Var2, (TLRPC.TL_payments_paymentResult) payments_paymentresult, (byte) 4));
                    izVar.a(Boolean.TRUE, null);
                    break;
                } else {
                    Boolean bool2 = Boolean.FALSE;
                    if (tL_error2 != null) {
                        izVar.a(bool2, tL_error2.text);
                        break;
                    } else {
                        izVar.a(bool2, null);
                        break;
                    }
                }
            case 11:
                wz4 wz4Var = (wz4) this.b;
                j11 j11Var3 = (j11) this.c;
                pd pdVar3 = (pd) this.d;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates != null && tL_error3 == null) {
                    yg7.s1(wz4Var.a).X3(updates, false);
                }
                ol.d3(new oe7((Object) wz4Var, (Object) j11Var3, (Object) pdVar3, (Object) updates, (Object) tL_error3, (byte) 29));
                break;
            case 12:
                c cVar = (c) this.b;
                String str5 = (String) this.c;
                iic iicVar = (iic) this.d;
                TL_wallet.userAddresses useraddresses = (TL_wallet.userAddresses) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                int i3 = cVar.a;
                if (useraddresses == null || useraddresses.addresses.size() <= 0) {
                    cVar.o0(new st(cVar, iicVar, str5, (byte) 18), str5);
                    break;
                } else {
                    yg7.s1(i3).i4(useraddresses.users, false);
                    oj7.a0(i3).n1(useraddresses.users, null, true, true);
                    TL_wallet.walletUserAddress walletuseraddress = useraddresses.addresses.get(0);
                    long j3 = walletuseraddress.user_id;
                    if (j3 != 0) {
                        cVar.O.put(Long.valueOf(j3), walletuseraddress);
                    }
                    cVar.P.put(walletuseraddress.address, walletuseraddress);
                    iicVar.a(walletuseraddress, tL_error4 != null ? tL_error4.text : null);
                    break;
                }
                break;
            case 13:
                c cVar2 = (c) this.b;
                iic iicVar2 = (iic) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                TL_wallet.userAddresses useraddresses2 = (TL_wallet.userAddresses) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (useraddresses2 == null || useraddresses2.addresses.size() <= 0) {
                    iicVar2.a(null, tL_error5 == null ? null : tL_error5.text);
                    break;
                } else {
                    yg7.s1(cVar2.a).i4(useraddresses2.users, false);
                    TL_wallet.walletUserAddress walletuseraddress2 = useraddresses2.addresses.get(0);
                    long j4 = walletuseraddress2.user_id;
                    if (j4 != 0) {
                        long j5 = user.id;
                        if (j4 == j5) {
                            cVar2.O.put(Long.valueOf(j5), walletuseraddress2);
                            cVar2.P.put(walletuseraddress2.address, walletuseraddress2);
                            iicVar2.a(walletuseraddress2, null);
                            break;
                        }
                    }
                    iicVar2.a(null, tL_error5 == null ? null : tL_error5.text);
                    break;
                }
                break;
            case 14:
                c cVar3 = (c) this.b;
                pic picVar3 = (pic) this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) this.d;
                l65 l65Var = (l65) obj;
                String str6 = (String) obj2;
                if (str6 == null) {
                    if (l65Var != null) {
                        c75 c75Var = cVar3.c;
                        if (c75Var == null) {
                            picVar3.a("STORAGE_NULL");
                            break;
                        } else if (TextUtils.equals(c75Var.c, tL_walletState.address)) {
                            cVar3.c.q(xgc.h(cVar3.a).e(), tL_walletState.public_key, l65Var, new ty1((Object) l65Var.b(), (Object) picVar3, (byte) 25));
                            break;
                        } else {
                            picVar3.a("STORAGE_CHANGED");
                            break;
                        }
                    } else {
                        str6 = "LOCAL_STORAGE_ERROR";
                    }
                }
                picVar3.a(str6);
                break;
            case 15:
                c cVar4 = (c) this.b;
                br7 br7Var = (br7) this.c;
                String str7 = (String) this.d;
                TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                if (wallettransactions != null && !wallettransactions.transactions.isEmpty()) {
                    TL_wallet.walletTransaction wallettransaction = wallettransactions.transactions.get(0);
                    cVar4.N.put(str7, wallettransaction);
                    br7Var.a(wallettransaction);
                    break;
                } else {
                    br7Var.a(null);
                    break;
                }
                break;
            case 16:
                lv0 lv0Var = (lv0) this.b;
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                l65 l65Var2 = (l65) obj;
                String str10 = (String) obj2;
                if (l65Var2 == null) {
                    c.m("decrypting transaction comment, failed to get secret phrase");
                    if (str10 == null) {
                        str10 = "NULL_ERROR";
                    }
                    lv0Var.a(null, str10);
                    break;
                } else {
                    try {
                        lv0Var.a(WalletEngine2.decryptComment(l65Var2, str8, str9), null);
                        break;
                    } catch (Exception e) {
                        c.n("failed to decrypt comment", e);
                        lv0Var.a(null, e.getMessage() != null ? e.getMessage() : "NULL_ERROR");
                        return;
                    }
                }
            case 17:
                c cVar5 = (c) this.b;
                ty1 ty1Var = (ty1) this.c;
                TL_wallet.enableBackup enablebackup = (TL_wallet.enableBackup) this.d;
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj;
                String str11 = (String) obj2;
                if (importedWalletProof == null) {
                    if (str11 == null) {
                        str11 = "NULL_ERROR";
                    }
                    ty1Var.a(str11);
                    break;
                } else {
                    TL_wallet.walletOwnershipProof walletownershipproof = new TL_wallet.walletOwnershipProof();
                    enablebackup.proof = walletownershipproof;
                    walletownershipproof.timestamp = importedWalletProof.timestamp;
                    walletownershipproof.signature = importedWalletProof.signature;
                    ConnectionsManager.getInstance(cVar5.a).sendRequestTyped(enablebackup, new pc(objArr2 == true ? 1 : 0), new gg2((Object) cVar5, (Object) ty1Var, (byte) 19));
                    break;
                }
            case 18:
                c cVar6 = (c) this.b;
                jzc jzcVar = (jzc) this.c;
                i65 i65Var = (i65) this.d;
                l65 l65Var3 = (l65) obj;
                String str12 = (String) obj2;
                int i4 = cVar6.a;
                if (l65Var3 == null) {
                    c.m("disable backup: no current phrase ".concat(str12 == null ? "NULL_ERROR" : str12));
                    if (str12 == null) {
                        str12 = "NULL_ERROR";
                    }
                    jzcVar.a(str12);
                    break;
                } else {
                    c.S("disable backup: ready!");
                    if (cVar6.b == null) {
                        c.m("disable backup: no engine");
                        jzcVar.a("NULL_ENGINE");
                        break;
                    } else {
                        String y2 = cVar6.y();
                        byte[] E = cVar6.E();
                        if (TextUtils.isEmpty(y2)) {
                            c.m("disable backup: empty address");
                            jzcVar.a("NULL_ADDRESS");
                            break;
                        } else if (E == null || E.length <= 0) {
                            c.m("disable backup: no public key");
                            jzcVar.a("NULL_PUBLIC_KEY");
                            break;
                        } else {
                            try {
                                l65 b3 = i65Var.b.b();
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
                                cp1 cp1Var = new cp1(cVar6, b3, wallettransaction2, H, (byte) 23);
                                TL_wallet.sendTransfer sendtransfer = i65Var.a;
                                wallettransaction2.gasless = sendtransfer.data_gasless != null;
                                wallettransaction2.random_id = sendtransfer.random_id;
                                wallettransaction2.gaslessMessageBodyHash = sendtransfer.gaslessMessageBodyHash;
                                wallettransaction2.normalMessageBodyHash = sendtransfer.normalMessageBodyHash;
                                cVar6.p.add(0, wallettransaction2);
                                H.l();
                                H.j();
                                cVar6.d0();
                                jzcVar.a(null);
                                c.S("disable backup: prepared sendTransfer, sending");
                                ConnectionsManager.getInstance(i4).sendRequestTyped(i65Var.a, new pc(objArr3 == true ? 1 : 0), new qn1(cVar6, cp1Var, i65Var, b3, wallettransaction2, (byte) 3));
                                break;
                            } catch (IllegalStateException unused) {
                                jzcVar.a("CANCELLED");
                                return;
                            }
                        }
                    }
                }
                break;
            case 19:
                ol.d3(new b05(this.b, obj, this.c, this.d, obj2, (byte) 1));
                break;
            case 20:
                r85 r85Var = (r85) this.b;
                o85 o85Var = (o85) this.c;
                t65 t65Var = (t65) this.d;
                TLRPC.Bool bool3 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                r85Var.getClass();
                Arrays.fill(o85Var.b, (byte) 0);
                t65Var.a((tL_error6 == null && (bool3 instanceof TLRPC.TL_boolTrue)) ? null : r85.z(tL_error6, "submitConnectResult"));
                if (r85Var.e < 0) {
                    r85Var.e = r85Var.f.sendRequestTyped(new TL_wallet.tonConnectGetSessions(), new pc(objArr4 == true ? 1 : 0), new yw4(r85Var, b));
                    break;
                }
                break;
            case 21:
                r85 r85Var2 = (r85) this.b;
                n85 n85Var = (n85) this.c;
                y82 y82Var = (y82) this.d;
                TL_wallet.walletTransaction wallettransaction3 = (TL_wallet.walletTransaction) obj;
                Object obj3 = (String) obj2;
                r85Var2.getClass();
                n85Var.p = (n85Var.n || r85Var2.i(n85Var) || !r85Var2.A(n85Var) || wallettransaction3 == null || !wallettransaction3.traceSucceeded || wallettransaction3.traceIncomplete) ? false : true;
                y82Var.a(wallettransaction3, obj3);
                break;
            case 22:
                fr7 fr7Var = (fr7) this.b;
                String str13 = (String) this.c;
                th7 th7Var = (th7) this.d;
                Boolean bool4 = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool4.booleanValue()) {
                        fr7Var.a().m(str13, false);
                    }
                    th7Var.run();
                    k11.p(str13);
                    break;
                }
                break;
            case 23:
                boolean[] zArr2 = (boolean[]) this.b;
                th7 th7Var2 = (th7) this.c;
                mv7 mv7Var = (mv7) this.d;
                TL_wallet.walletTransaction wallettransaction4 = (TL_wallet.walletTransaction) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    ol.r(th7Var2);
                    if (wallettransaction4 != null) {
                        long j6 = wallettransaction4.fee;
                        if (j6 > 0) {
                            j = j6;
                            mv7Var.a(Long.valueOf(j));
                            break;
                        }
                    }
                    j = 0;
                    mv7Var.a(Long.valueOf(j));
                }
                break;
            case 24:
                mxa mxaVar = (mxa) this.b;
                iic iicVar3 = (iic) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                TL_stars.StarGiftOnchainSalePayload starGiftOnchainSalePayload = (TL_stars.StarGiftOnchainSalePayload) obj;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                if (mxaVar != null) {
                    mxaVar.a(Boolean.FALSE);
                }
                if (starGiftOnchainSalePayload instanceof TL_stars.TL_payments_starGiftOnchainSalePayload) {
                    TL_stars.TL_payments_starGiftOnchainSalePayload tL_payments_starGiftOnchainSalePayload = (TL_stars.TL_payments_starGiftOnchainSalePayload) starGiftOnchainSalePayload;
                    if (!TextUtils.isEmpty(tL_payments_starGiftOnchainSalePayload.nft_address)) {
                        long j7 = tL_payments_starGiftOnchainSalePayload.amount;
                        if (j7 > 0 && (bArr = tL_payments_starGiftOnchainSalePayload.payload) != null && bArr.length > 0 && !tL_payments_starGiftOnchainSalePayload.gasless_available) {
                            j65Var = new j65(tL_payments_starGiftOnchainSalePayload.nft_address, j7, bArr, null, 3);
                            if (j65Var != null) {
                                if (tL_error7 == null) {
                                    tL_error7 = new TLRPC.TL_error();
                                    tL_error7.text = "WALLET_UNSUPPORTED_SEND_MODE";
                                }
                                iicVar3.a(null, tL_error7);
                                break;
                            } else {
                                j65Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                                j65Var.i = tL_starGiftUnique;
                                j65Var.j = true;
                                iicVar3.a(j65Var, null);
                                break;
                            }
                        }
                    }
                }
                j65Var = null;
                if (j65Var != null) {
                }
                break;
            case 25:
                ky0 ky0Var = (ky0) this.b;
                TL_account.Passkey passkey = (TL_account.Passkey) this.c;
                String str14 = (String) this.d;
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                if (passkeys != null) {
                    ky0Var.dismiss();
                    while (i < passkeys.passkeys.size()) {
                        if (TextUtils.equals(passkeys.passkeys.get(i).id, passkey.id)) {
                            passkeys.passkeys.remove(i);
                            i--;
                        }
                        i++;
                    }
                    e S3 = LaunchActivity.S();
                    if (S3 != null) {
                        PasskeysActivity passkeysActivity = new PasskeysActivity(passkeys.passkeys);
                        S3.presentFragment(passkeysActivity);
                        ol.e3(new rp7(passkeysActivity, passkey, (byte) 23), 150L);
                        break;
                    }
                } else if (tL_error8 != null) {
                    new b41(ky0Var.E, ky0Var.H0).f0(str14, false);
                    break;
                }
                break;
            case 26:
                wi9 wi9Var = (wi9) this.b;
                j11 j11Var4 = (j11) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.d;
                j11Var4.b();
                if (((Boolean) obj).booleanValue()) {
                    a82 a82Var = wi9Var.W1;
                    if (a82Var != null) {
                        a82Var.a(tL_starGiftUnique2);
                    }
                    wi9Var.dismiss();
                    break;
                }
                break;
            case 27:
                p0b p0bVar = (p0b) this.b;
                ek5[] ek5VarArr2 = (ek5[]) this.c;
                FrameLayout frameLayout3 = (FrameLayout) this.d;
                View view2 = (View) obj;
                CharSequence charSequence2 = (CharSequence) obj2;
                ek5 ek5Var3 = ek5VarArr2[0];
                if (ek5Var3 != null) {
                    ek5Var3.f(true);
                }
                SpannableStringBuilder S22 = ol.S2(charSequence2);
                float x2 = ((View) ((View) view2.getParent()).getParent()).getX() + ((View) view2.getParent()).getX() + view2.getX();
                float y3 = ((View) ((View) view2.getParent()).getParent()).getY() + ((View) view2.getParent()).getY() + view2.getY();
                if (view2 instanceof w51) {
                    Layout layout2 = ((w51) view2).getLayout();
                    CharSequence text2 = layout2.getText();
                    if (text2 instanceof Spanned) {
                        Spanned spanned2 = (Spanned) text2;
                        x51[] x51VarArr2 = (x51[]) spanned2.getSpans(0, text2.length(), x51.class);
                        if (x51VarArr2.length > 0 && (x51Var2 = x51VarArr2[0]) != null) {
                            x2 = layout2.getPrimaryHorizontal(spanned2.getSpanStart(x51Var2)) + (x51VarArr2[0].a() / 2) + x2;
                            y3 += layout2.getLineTop(layout2.getLineForOffset(r6));
                        }
                    }
                }
                ek5 ek5Var4 = new ek5(p0bVar.getContext(), 3);
                ek5VarArr2[0] = ek5Var4;
                ek5Var4.q(true);
                ek5Var4.n(11.0f, 8.0f, 11.0f, 7.0f);
                ek5Var4.r(10.0f);
                ek5Var4.u(S22);
                ek5Var4.r0 = new bh(ek5Var4, (byte) 9);
                ek5Var4.setTranslationY((-ol.M(100.0f)) + y3);
                ek5Var4.h = ol.M(300.0f);
                ek5Var4.setPadding(ol.M(4.0f), ol.M(4.0f), ol.M(4.0f), ol.M(4.0f));
                ek5Var4.p(0.0f, x2 - ol.M(4.0f));
                frameLayout3.addView(ek5Var4, sye.e(-1, 100, 55));
                ek5Var4.w();
                break;
            case 28:
                nvc nvcVar = (nvc) this.b;
                c cVar7 = (c) this.c;
                ConnectionsManager connectionsManager = (ConnectionsManager) this.d;
                Vector vector = (Vector) obj;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) obj2;
                if (vector == null) {
                    if (tL_error9 == null || (str2 = tL_error9.text) == null) {
                        str2 = "NULL_ERROR";
                    }
                    nvcVar.a(str2);
                    if (tL_error9 != null && (str3 = tL_error9.text) != null) {
                        str = str3;
                    }
                    b41.c0(str);
                    break;
                } else if (vector.objects.size() <= 0) {
                    nvcVar.a("NO_PROVIDERS");
                    b41.c0("NO_PROVIDERS");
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
                                nvcVar.a("NO_SUITABLE_PROVIDER");
                                b41.c0("NO_SUITABLE_PROVIDER");
                                break;
                            } else {
                                TL_toncenter.createOnrampSession createonrampsession = new TL_toncenter.createOnrampSession();
                                createonrampsession.address = cVar7.y();
                                createonrampsession.crypto_currency = "gram";
                                createonrampsession.base_currency = cVar7.h.g();
                                createonrampsession.provider = onrampproviderinfo.id;
                                connectionsManager.sendRequestTyped(createonrampsession, new pc(objArr5 == true ? 1 : 0), new z9b(nvcVar, (byte) 12));
                                break;
                            }
                        }
                    }
                    if (onrampproviderinfo != null) {
                    }
                }
                break;
            default:
                mzc mzcVar = (mzc) this.b;
                pd pdVar4 = (pd) this.c;
                c cVar8 = (c) this.d;
                Long l2 = (Long) obj;
                String str15 = (String) obj2;
                pdVar4.dismiss();
                if (l2 == null) {
                    b41 b0 = b41.b0(mzcVar);
                    if (str15 == null) {
                        str15 = "NULL_ERROR";
                    }
                    b0.f0(str15, false);
                    break;
                } else {
                    Activity parentActivity = mzcVar.getParentActivity();
                    if (parentActivity != null) {
                        ii2 ii2Var = new ii2(1, mzcVar.getResourceProvider(), parentActivity);
                        int i6 = wtb.i6;
                        eg0 f0 = wtb.f0(mzcVar.getThemedColor(i6), 7, ol.M(12.0f));
                        qub M = uub.M(i6);
                        rtb resourceProvider = mzcVar.getResourceProvider();
                        ii2Var.setBackground(f0);
                        uub.j(ii2Var, f0, null, M, resourceProvider);
                        ii2Var.e(of6.M0(2131742513, null), "", false, false, false);
                        ii2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ii2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (of6.a0 ? 5 : 3) | 16;
                        ii2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        ii2Var.setPadding(of6.a0 ? ol.M(4.0f) : 0, ol.M(12.0f), of6.a0 ? 0 : ol.M(4.0f), ol.M(12.0f));
                        TextView textView = new TextView(parentActivity);
                        textView.setTextSize(1, 14.0f);
                        uub.X(textView, wtb.j5, mzcVar.getResourceProvider());
                        textView.setGravity(17);
                        int M2 = ol.M(10.0f);
                        int i7 = wtb.a7;
                        ShapeDrawable b02 = wtb.b0(M2, mzcVar.getThemedColor(i7));
                        qub M3 = uub.M(i7);
                        rtb resourceProvider2 = mzcVar.getResourceProvider();
                        textView.setBackground(b02);
                        uub.j(textView, b02, M3, null, resourceProvider2);
                        textView.setPadding(ol.M(16.0f), ol.M(12.0f), ol.M(16.0f), ol.M(12.0f));
                        textView.setText(l2.longValue() > 0 ? of6.V(null, null, 2131742511, c.r(l2.longValue(), false), cVar8.q(l2.longValue(), true)) : of6.M0(2131742512, null));
                        textView.setVisibility(8);
                        ii2Var.setOnClickListener(new znb(ii2Var, textView, (byte) 20));
                        LinearLayout m = wt2.m(parentActivity, 1);
                        m.addView(ii2Var, sye.t(-1, -2, 83, 8, 0, 8, 0));
                        m.addView(textView, sye.k(16.0f, 8.0f, 16.0f, 16.0f, -1, -2));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, mzcVar.getResourceProvider(), parentActivity);
                        alertDialog$Builder.a.S = of6.M0(2131742768, null);
                        String M0 = of6.M0(2131742769, null);
                        pd pdVar5 = alertDialog$Builder.a;
                        pdVar5.U = M0;
                        pdVar5.H = (byte) 6;
                        alertDialog$Builder.n(m);
                        alertDialog$Builder.a.a = ol.M(312.0f);
                        alertDialog$Builder.g(of6.M0(2131752562, null), null);
                        alertDialog$Builder.j(of6.M0(2131742773, null), new au((Object) mzcVar, (Object) ii2Var, (Object) cVar8, (Object) l2, (byte) 27));
                        pd pdVar6 = alertDialog$Builder.a;
                        mzcVar.showDialog(pdVar6);
                        TextView textView2 = (TextView) pdVar6.c(-1);
                        if (textView2 != null) {
                            uub.X(textView2, wtb.q7, pdVar6.j1);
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

    public /* synthetic */ p(c cVar, lv0 lv0Var, String str, String str2) {
        this.a = (byte) 16;
        this.b = lv0Var;
        this.c = str;
        this.d = str2;
    }
}
