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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p implements yjc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ p(bs7 bs7Var, String str, wh7 wh7Var, Activity activity) {
        this.a = (byte) 22;
        this.b = bs7Var;
        this.c = str;
        this.d = wh7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0bae  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0255  */
    @Override // yjc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        String str;
        e S;
        y51 y51Var;
        long j;
        t65 t65Var;
        byte[] bArr;
        y51 y51Var2;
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
                k11 k11Var = (k11) this.c;
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) this.d;
                k11Var.c(false);
                rc Q1 = kh7.s1(b1Var.a).Q1();
                Q1.b.remove(tL_aiComposeTone);
                Q1.d();
                Q1.c();
                b1Var.q1();
                break;
            case 1:
                f0 f0Var = (f0) this.b;
                hvb hvbVar = (hvb) this.c;
                TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                f0Var.W1.setLoading(false);
                if (tL_error != null) {
                    boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(tL_error.text);
                    FrameLayout frameLayout = f0Var.V1;
                    if (equalsIgnoreCase) {
                        b1.m1(new c41(frameLayout, hvbVar), f0Var.a);
                        break;
                    } else {
                        xq8.u(frameLayout, hvbVar, tL_error, false);
                        break;
                    }
                } else {
                    rc Q12 = kh7.s1(f0Var.a).Q1();
                    ArrayList arrayList = Q12.b;
                    if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                        long j2 = ((TL_aicompose.TL_aiComposeTone) aiComposeTone).id;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if ((arrayList.get(i2) instanceof TL_aicompose.TL_aiComposeTone) && ((TL_aicompose.TL_aiComposeTone) arrayList.get(i2)).id == j2) {
                                f0Var.dismiss();
                                S = LaunchActivity.S();
                                if (S == null) {
                                    c41.b0(S).p(aiComposeTone.emoji_id, ag6.M0(2131754955, null), ag6.a0(null, null, 2131754956, aiComposeTone.title)).j();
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
                k11 k11Var2 = (k11) this.c;
                qd qdVar = (qd) this.d;
                k11Var2.c(false);
                qdVar.dismiss();
                s0Var.dismiss();
                rc Q13 = kh7.s1(s0Var.a).Q1();
                Q13.b.remove(s0Var.a2);
                Q13.d();
                Q13.c();
                break;
            case 3:
                e00 e00Var = (e00) this.b;
                ok5[] ok5VarArr = (ok5[]) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                View view = (View) obj;
                CharSequence charSequence = (CharSequence) obj2;
                ok5 ok5Var = ok5VarArr[0];
                if (ok5Var != null) {
                    ok5Var.f(true);
                }
                SpannableStringBuilder T2 = pl.T2(charSequence);
                float x = ((View) ((View) view.getParent()).getParent()).getX() + ((View) view.getParent()).getX() + view.getX();
                float y = ((View) ((View) view.getParent()).getParent()).getY() + ((View) view.getParent()).getY() + view.getY();
                if (view instanceof x51) {
                    Layout layout = ((x51) view).getLayout();
                    CharSequence text = layout.getText();
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        y51[] y51VarArr = (y51[]) spanned.getSpans(0, text.length(), y51.class);
                        if (y51VarArr.length > 0 && (y51Var = y51VarArr[0]) != null) {
                            x += layout.getPrimaryHorizontal(spanned.getSpanStart(y51Var)) + (y51VarArr[0].a() / 2);
                            y += layout.getLineTop(layout.getLineForOffset(r10));
                        }
                    }
                }
                ok5 ok5Var2 = new ok5(e00Var.getContext(), 3);
                ok5VarArr[0] = ok5Var2;
                ok5Var2.q(true);
                ok5Var2.n(11.0f, 8.0f, 11.0f, 7.0f);
                ok5Var2.r(10.0f);
                ok5Var2.u(T2);
                ok5Var2.r0 = new ch(ok5Var2, r2 ? (byte) 1 : (byte) 0);
                ok5Var2.setTranslationY((-pl.M(100.0f)) + y);
                ok5Var2.h = pl.M(300.0f);
                ok5Var2.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
                ok5Var2.p(0.0f, x - pl.M(4.0f));
                frameLayout2.addView(ok5Var2, j0f.e(-1, 100, 55));
                ok5Var2.w();
                break;
            case 4:
                pw0 pw0Var = (pw0) this.b;
                nw0 nw0Var = (nw0) this.c;
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.d;
                String str4 = (String) obj;
                ArrayList arrayList2 = (ArrayList) obj2;
                if (TextUtils.isEmpty(str4)) {
                    pw0Var.u(nw0Var, "prepared_message_sent", null);
                    tv0 tv0Var = pw0Var.c;
                    if (tv0Var != null) {
                        tv0Var.c();
                    }
                    pl.f3(new x30(botWebViewContainer$BotWebViewProxy, arrayList2, (byte) 19), 500L);
                    break;
                } else {
                    pw0Var.u(nw0Var, "prepared_message_failed", pw0.x(str4, "error"));
                    break;
                }
            case 5:
                float[] fArr = (float[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ed7 ed7Var = (ed7) this.d;
                fArr[0] = ((Float) obj).floatValue();
                zArr[0] = ((Boolean) obj2).booleanValue();
                pl.r(ed7Var);
                pl.e3(ed7Var);
                break;
            case 6:
                bw1 bw1Var = (bw1) this.b;
                TL_account.getWebPagePreview getwebpagepreview = (TL_account.getWebPagePreview) this.c;
                so1 so1Var = (so1) this.d;
                Boolean bool = (Boolean) obj;
                TLRPC.WebPage webPage = (TLRPC.WebPage) obj2;
                bw1Var.getClass();
                if (bool.booleanValue() && !(webPage instanceof TLRPC.TL_webPagePending)) {
                    Iterator it = bw1Var.kc.keySet().iterator();
                    while (it.hasNext() && bw1Var.kc.size() > 5) {
                        it.next();
                        it.remove();
                    }
                    bw1Var.kc.put(getwebpagepreview.message, webPage);
                }
                so1Var.a(bool, webPage);
                break;
            case 7:
                ((ConnectionsManager) this.b).lambda$sendRequestTypedAndProcessUpdates$5((Executor) this.c, (yjc) this.d, (TLRPC.Updates) obj, (TLRPC.TL_error) obj2);
                break;
            case 8:
                final rl3 rl3Var = (rl3) this.b;
                hj1 hj1Var = (hj1) this.c;
                qd qdVar2 = (qd) this.d;
                e eVar = (e) obj;
                final Long l = (Long) obj2;
                jv0 jv0Var = new jv0((Object) rl3Var, (Object) l, (Object) hj1Var, (Object) eVar, (byte) 7);
                tt ttVar = new tt(rl3Var, qdVar2, l, (byte) 14);
                final Object[] objArr6 = objArr == true ? 1 : 0;
                fkc fkcVar = new fkc() { // from class: hj3
                    @Override // fkc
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
                                    kh7 messagesController = rl3Var2.getMessagesController();
                                    long longValue = l2.longValue();
                                    TLRPC.RequestPeerType requestPeerType = rl3Var2.H;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                                    Boolean bool2 = requestPeerType.bot_participant;
                                    messagesController.e5(longValue, X1, tL_chatAdminRights, null, false, rl3Var2, bool2 == null || !bool2.booleanValue(), true, null, runnable, new be(runnable, (byte) 10));
                                    break;
                                }
                            default:
                                Runnable runnable2 = (Runnable) obj3;
                                rl3 rl3Var3 = rl3Var;
                                if (rl3Var3.H.user_admin_rights == null) {
                                    runnable2.run();
                                    break;
                                } else {
                                    rl3Var3.getMessagesController().e5(l2.longValue(), nic.h(rl3Var3.getAccountInstance().a).f(), gf2.p0(rl3Var3.getMessagesController().M0(l2).admin_rights, rl3Var3.H.user_admin_rights), null, true, rl3Var3, false, true, null, runnable2, new be(runnable2, (byte) 9));
                                    break;
                                }
                        }
                    }
                };
                final byte b2 = r2 ? (byte) 1 : (byte) 0;
                Utilities.u(0, jv0Var, ttVar, fkcVar, new fkc() { // from class: hj3
                    @Override // fkc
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
                                    kh7 messagesController = rl3Var2.getMessagesController();
                                    long longValue = l2.longValue();
                                    TLRPC.RequestPeerType requestPeerType = rl3Var2.H;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                                    Boolean bool2 = requestPeerType.bot_participant;
                                    messagesController.e5(longValue, X1, tL_chatAdminRights, null, false, rl3Var2, bool2 == null || !bool2.booleanValue(), true, null, runnable, new be(runnable, (byte) 10));
                                    break;
                                }
                            default:
                                Runnable runnable2 = (Runnable) obj3;
                                rl3 rl3Var3 = rl3Var;
                                if (rl3Var3.H.user_admin_rights == null) {
                                    runnable2.run();
                                    break;
                                } else {
                                    rl3Var3.getMessagesController().e5(l2.longValue(), nic.h(rl3Var3.getAccountInstance().a).f(), gf2.p0(rl3Var3.getMessagesController().M0(l2).admin_rights, rl3Var3.H.user_admin_rights), null, true, rl3Var3, false, true, null, runnable2, new be(runnable2, (byte) 9));
                                    break;
                                }
                        }
                    }
                }, new gv0(rl3Var, qdVar2, l, hj1Var, eVar, (byte) 5));
                break;
            case 9:
                gz4 gz4Var = (gz4) this.b;
                fkc fkcVar2 = (fkc) this.c;
                dz4 dz4Var = (dz4) this.d;
                TL_payments.TL_StarGiftAuctionAcquiredGifts tL_StarGiftAuctionAcquiredGifts = (TL_payments.TL_StarGiftAuctionAcquiredGifts) obj;
                if (tL_StarGiftAuctionAcquiredGifts == null) {
                    fkcVar2.a(null);
                    break;
                } else {
                    gz4Var.getMessagesController().k4(tL_StarGiftAuctionAcquiredGifts.users, false);
                    gz4Var.getMessagesController().d4(tL_StarGiftAuctionAcquiredGifts.chats, false);
                    ArrayList<TL_stars.TL_StarGiftAuctionAcquiredGift> arrayList3 = tL_StarGiftAuctionAcquiredGifts.gifts;
                    dz4Var.g = arrayList3;
                    fkcVar2.a(arrayList3);
                    break;
                }
            case 10:
                gz4 gz4Var2 = (gz4) this.b;
                dz4 dz4Var2 = (dz4) this.c;
                jz jzVar = (jz) this.d;
                TLRPC.payments_PaymentResult payments_paymentresult = (TLRPC.payments_PaymentResult) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                dz4Var2.f = false;
                if (payments_paymentresult instanceof TLRPC.TL_payments_paymentResult) {
                    Utilities.d.b(new lg2(gz4Var2, (TLRPC.TL_payments_paymentResult) payments_paymentresult, (byte) 4));
                    jzVar.a(Boolean.TRUE, null);
                    break;
                } else {
                    Boolean bool2 = Boolean.FALSE;
                    if (tL_error2 != null) {
                        jzVar.a(bool2, tL_error2.text);
                        break;
                    } else {
                        jzVar.a(bool2, null);
                        break;
                    }
                }
            case 11:
                g05 g05Var = (g05) this.b;
                k11 k11Var3 = (k11) this.c;
                qd qdVar3 = (qd) this.d;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates != null && tL_error3 == null) {
                    kh7.s1(g05Var.a).Z3(updates, false);
                }
                pl.e3(new ze7((byte) 29, (Object) g05Var, (Object) k11Var3, (Object) qdVar3, (Object) updates, tL_error3));
                break;
            case 12:
                c cVar = (c) this.b;
                String str5 = (String) this.c;
                yjc yjcVar = (yjc) this.d;
                TL_wallet.userAddresses useraddresses = (TL_wallet.userAddresses) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                int i3 = cVar.a;
                if (useraddresses == null || useraddresses.addresses.size() <= 0) {
                    cVar.o0(new tt(cVar, yjcVar, str5, (byte) 18), str5);
                    break;
                } else {
                    kh7.s1(i3).k4(useraddresses.users, false);
                    ak7.a0(i3).o1(useraddresses.users, null, true, true);
                    TL_wallet.walletUserAddress walletuseraddress = useraddresses.addresses.get(0);
                    long j3 = walletuseraddress.user_id;
                    if (j3 != 0) {
                        cVar.O.put(Long.valueOf(j3), walletuseraddress);
                    }
                    cVar.P.put(walletuseraddress.address, walletuseraddress);
                    yjcVar.a(walletuseraddress, tL_error4 != null ? tL_error4.text : null);
                    break;
                }
                break;
            case 13:
                c cVar2 = (c) this.b;
                yjc yjcVar2 = (yjc) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                TL_wallet.userAddresses useraddresses2 = (TL_wallet.userAddresses) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (useraddresses2 == null || useraddresses2.addresses.size() <= 0) {
                    yjcVar2.a(null, tL_error5 == null ? null : tL_error5.text);
                    break;
                } else {
                    kh7.s1(cVar2.a).k4(useraddresses2.users, false);
                    TL_wallet.walletUserAddress walletuseraddress2 = useraddresses2.addresses.get(0);
                    long j4 = walletuseraddress2.user_id;
                    if (j4 != 0) {
                        long j5 = user.id;
                        if (j4 == j5) {
                            cVar2.O.put(Long.valueOf(j5), walletuseraddress2);
                            cVar2.P.put(walletuseraddress2.address, walletuseraddress2);
                            yjcVar2.a(walletuseraddress2, null);
                            break;
                        }
                    }
                    yjcVar2.a(null, tL_error5 == null ? null : tL_error5.text);
                    break;
                }
                break;
            case 14:
                c cVar3 = (c) this.b;
                fkc fkcVar3 = (fkc) this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) this.d;
                v65 v65Var = (v65) obj;
                String str6 = (String) obj2;
                if (str6 == null) {
                    if (v65Var != null) {
                        m75 m75Var = cVar3.c;
                        if (m75Var == null) {
                            fkcVar3.a("STORAGE_NULL");
                            break;
                        } else if (TextUtils.equals(m75Var.c, tL_walletState.address)) {
                            cVar3.c.q(nic.h(cVar3.a).e(), tL_walletState.public_key, v65Var, new ty1((Object) v65Var.b(), (Object) fkcVar3, (byte) 25));
                            break;
                        } else {
                            fkcVar3.a("STORAGE_CHANGED");
                            break;
                        }
                    } else {
                        str6 = "LOCAL_STORAGE_ERROR";
                    }
                }
                fkcVar3.a(str6);
                break;
            case 15:
                c cVar4 = (c) this.b;
                xr7 xr7Var = (xr7) this.c;
                String str7 = (String) this.d;
                TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                if (wallettransactions != null && !wallettransactions.transactions.isEmpty()) {
                    TL_wallet.walletTransaction wallettransaction = wallettransactions.transactions.get(0);
                    cVar4.N.put(str7, wallettransaction);
                    xr7Var.a(wallettransaction);
                    break;
                } else {
                    xr7Var.a(null);
                    break;
                }
                break;
            case 16:
                mv0 mv0Var = (mv0) this.b;
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                v65 v65Var2 = (v65) obj;
                String str10 = (String) obj2;
                if (v65Var2 == null) {
                    c.m("decrypting transaction comment, failed to get secret phrase");
                    if (str10 == null) {
                        str10 = "NULL_ERROR";
                    }
                    mv0Var.a(null, str10);
                    break;
                } else {
                    try {
                        mv0Var.a(WalletEngine2.decryptComment(v65Var2, str8, str9), null);
                        break;
                    } catch (Exception e) {
                        c.n("failed to decrypt comment", e);
                        mv0Var.a(null, e.getMessage() != null ? e.getMessage() : "NULL_ERROR");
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
                    ConnectionsManager.getInstance(cVar5.a).sendRequestTyped(enablebackup, new qc(objArr2 == true ? 1 : 0), new gg2((Object) cVar5, (Object) ty1Var, (byte) 19));
                    break;
                }
            case 18:
                c cVar6 = (c) this.b;
                z0d z0dVar = (z0d) this.c;
                s65 s65Var = (s65) this.d;
                v65 v65Var3 = (v65) obj;
                String str12 = (String) obj2;
                int i4 = cVar6.a;
                if (v65Var3 == null) {
                    c.m("disable backup: no current phrase ".concat(str12 == null ? "NULL_ERROR" : str12));
                    if (str12 == null) {
                        str12 = "NULL_ERROR";
                    }
                    z0dVar.a(str12);
                    break;
                } else {
                    c.S("disable backup: ready!");
                    if (cVar6.b == null) {
                        c.m("disable backup: no engine");
                        z0dVar.a("NULL_ENGINE");
                        break;
                    } else {
                        String y2 = cVar6.y();
                        byte[] E = cVar6.E();
                        if (TextUtils.isEmpty(y2)) {
                            c.m("disable backup: empty address");
                            z0dVar.a("NULL_ADDRESS");
                            break;
                        } else if (E == null || E.length <= 0) {
                            c.m("disable backup: no public key");
                            z0dVar.a("NULL_PUBLIC_KEY");
                            break;
                        } else {
                            try {
                                v65 b3 = s65Var.b.b();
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
                                dp1 dp1Var = new dp1(cVar6, b3, wallettransaction2, H, (byte) 23);
                                TL_wallet.sendTransfer sendtransfer = s65Var.a;
                                wallettransaction2.gasless = sendtransfer.data_gasless != null;
                                wallettransaction2.random_id = sendtransfer.random_id;
                                wallettransaction2.gaslessMessageBodyHash = sendtransfer.gaslessMessageBodyHash;
                                wallettransaction2.normalMessageBodyHash = sendtransfer.normalMessageBodyHash;
                                cVar6.p.add(0, wallettransaction2);
                                H.l();
                                H.j();
                                cVar6.d0();
                                z0dVar.a(null);
                                c.S("disable backup: prepared sendTransfer, sending");
                                ConnectionsManager.getInstance(i4).sendRequestTyped(s65Var.a, new qc(objArr3 == true ? 1 : 0), new qn1(cVar6, dp1Var, s65Var, b3, wallettransaction2, (byte) 3));
                                break;
                            } catch (IllegalStateException unused) {
                                z0dVar.a("CANCELLED");
                                return;
                            }
                        }
                    }
                }
                break;
            case 19:
                pl.e3(new l05(this.b, obj, this.c, this.d, obj2, (byte) 1));
                break;
            case 20:
                b95 b95Var = (b95) this.b;
                y85 y85Var = (y85) this.c;
                d75 d75Var = (d75) this.d;
                TLRPC.Bool bool3 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                b95Var.getClass();
                Arrays.fill(y85Var.b, (byte) 0);
                d75Var.a((tL_error6 == null && (bool3 instanceof TLRPC.TL_boolTrue)) ? null : b95.z(tL_error6, "submitConnectResult"));
                if (b95Var.e < 0) {
                    b95Var.e = b95Var.f.sendRequestTyped(new TL_wallet.tonConnectGetSessions(), new qc(objArr4 == true ? 1 : 0), new ix4(b95Var, b));
                    break;
                }
                break;
            case 21:
                b95 b95Var2 = (b95) this.b;
                x85 x85Var = (x85) this.c;
                y82 y82Var = (y82) this.d;
                TL_wallet.walletTransaction wallettransaction3 = (TL_wallet.walletTransaction) obj;
                Object obj3 = (String) obj2;
                b95Var2.getClass();
                x85Var.p = (x85Var.n || b95Var2.i(x85Var) || !b95Var2.A(x85Var) || wallettransaction3 == null || !wallettransaction3.traceSucceeded || wallettransaction3.traceIncomplete) ? false : true;
                y82Var.a(wallettransaction3, obj3);
                break;
            case 22:
                bs7 bs7Var = (bs7) this.b;
                String str13 = (String) this.c;
                wh7 wh7Var = (wh7) this.d;
                Boolean bool4 = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool4.booleanValue()) {
                        bs7Var.a().m(str13, false);
                    }
                    wh7Var.run();
                    l11.p(str13);
                    break;
                }
                break;
            case 23:
                boolean[] zArr2 = (boolean[]) this.b;
                wh7 wh7Var2 = (wh7) this.c;
                xw7 xw7Var = (xw7) this.d;
                TL_wallet.walletTransaction wallettransaction4 = (TL_wallet.walletTransaction) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    pl.r(wh7Var2);
                    if (wallettransaction4 != null) {
                        long j6 = wallettransaction4.fee;
                        if (j6 > 0) {
                            j = j6;
                            xw7Var.a(Long.valueOf(j));
                            break;
                        }
                    }
                    j = 0;
                    xw7Var.a(Long.valueOf(j));
                }
                break;
            case 24:
                bza bzaVar = (bza) this.b;
                yjc yjcVar3 = (yjc) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                TL_stars.StarGiftOnchainSalePayload starGiftOnchainSalePayload = (TL_stars.StarGiftOnchainSalePayload) obj;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                if (bzaVar != null) {
                    bzaVar.a(Boolean.FALSE);
                }
                if (starGiftOnchainSalePayload instanceof TL_stars.TL_payments_starGiftOnchainSalePayload) {
                    TL_stars.TL_payments_starGiftOnchainSalePayload tL_payments_starGiftOnchainSalePayload = (TL_stars.TL_payments_starGiftOnchainSalePayload) starGiftOnchainSalePayload;
                    if (!TextUtils.isEmpty(tL_payments_starGiftOnchainSalePayload.nft_address)) {
                        long j7 = tL_payments_starGiftOnchainSalePayload.amount;
                        if (j7 > 0 && (bArr = tL_payments_starGiftOnchainSalePayload.payload) != null && bArr.length > 0 && !tL_payments_starGiftOnchainSalePayload.gasless_available) {
                            t65Var = new t65(tL_payments_starGiftOnchainSalePayload.nft_address, j7, bArr, null, 3);
                            if (t65Var != null) {
                                if (tL_error7 == null) {
                                    tL_error7 = new TLRPC.TL_error();
                                    tL_error7.text = "WALLET_UNSUPPORTED_SEND_MODE";
                                }
                                yjcVar3.a(null, tL_error7);
                                break;
                            } else {
                                t65Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                                t65Var.i = tL_starGiftUnique;
                                t65Var.j = true;
                                yjcVar3.a(t65Var, null);
                                break;
                            }
                        }
                    }
                }
                t65Var = null;
                if (t65Var != null) {
                }
                break;
            case 25:
                ly0 ly0Var = (ly0) this.b;
                TL_account.Passkey passkey = (TL_account.Passkey) this.c;
                String str14 = (String) this.d;
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                if (passkeys != null) {
                    ly0Var.dismiss();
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
                        pl.f3(new s38(passkeysActivity, passkey, r15), 150L);
                        break;
                    }
                } else if (tL_error8 != null) {
                    new c41(ly0Var.E, ly0Var.H0).f0(str14, false);
                    break;
                }
                break;
            case 26:
                dk9 dk9Var = (dk9) this.b;
                k11 k11Var4 = (k11) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.d;
                k11Var4.b();
                if (((Boolean) obj).booleanValue()) {
                    a82 a82Var = dk9Var.W1;
                    if (a82Var != null) {
                        a82Var.a(tL_starGiftUnique2);
                    }
                    dk9Var.dismiss();
                    break;
                }
                break;
            case 27:
                d2b d2bVar = (d2b) this.b;
                ok5[] ok5VarArr2 = (ok5[]) this.c;
                FrameLayout frameLayout3 = (FrameLayout) this.d;
                View view2 = (View) obj;
                CharSequence charSequence2 = (CharSequence) obj2;
                ok5 ok5Var3 = ok5VarArr2[0];
                if (ok5Var3 != null) {
                    ok5Var3.f(true);
                }
                SpannableStringBuilder T22 = pl.T2(charSequence2);
                float x2 = ((View) ((View) view2.getParent()).getParent()).getX() + ((View) view2.getParent()).getX() + view2.getX();
                float y3 = ((View) ((View) view2.getParent()).getParent()).getY() + ((View) view2.getParent()).getY() + view2.getY();
                if (view2 instanceof x51) {
                    Layout layout2 = ((x51) view2).getLayout();
                    CharSequence text2 = layout2.getText();
                    if (text2 instanceof Spanned) {
                        Spanned spanned2 = (Spanned) text2;
                        y51[] y51VarArr2 = (y51[]) spanned2.getSpans(0, text2.length(), y51.class);
                        if (y51VarArr2.length > 0 && (y51Var2 = y51VarArr2[0]) != null) {
                            x2 = layout2.getPrimaryHorizontal(spanned2.getSpanStart(y51Var2)) + (y51VarArr2[0].a() / 2) + x2;
                            y3 += layout2.getLineTop(layout2.getLineForOffset(r6));
                        }
                    }
                }
                ok5 ok5Var4 = new ok5(d2bVar.getContext(), 3);
                ok5VarArr2[0] = ok5Var4;
                ok5Var4.q(true);
                ok5Var4.n(11.0f, 8.0f, 11.0f, 7.0f);
                ok5Var4.r(10.0f);
                ok5Var4.u(T22);
                ok5Var4.r0 = new ch(ok5Var4, (byte) 9);
                ok5Var4.setTranslationY((-pl.M(100.0f)) + y3);
                ok5Var4.h = pl.M(300.0f);
                ok5Var4.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
                ok5Var4.p(0.0f, x2 - pl.M(4.0f));
                frameLayout3.addView(ok5Var4, j0f.e(-1, 100, 55));
                ok5Var4.w();
                break;
            case 28:
                exc excVar = (exc) this.b;
                c cVar7 = (c) this.c;
                ConnectionsManager connectionsManager = (ConnectionsManager) this.d;
                Vector vector = (Vector) obj;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) obj2;
                if (vector == null) {
                    if (tL_error9 == null || (str2 = tL_error9.text) == null) {
                        str2 = "NULL_ERROR";
                    }
                    excVar.a(str2);
                    if (tL_error9 != null && (str3 = tL_error9.text) != null) {
                        str = str3;
                    }
                    c41.c0(str);
                    break;
                } else if (vector.objects.size() <= 0) {
                    excVar.a("NO_PROVIDERS");
                    c41.c0("NO_PROVIDERS");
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
                                excVar.a("NO_SUITABLE_PROVIDER");
                                c41.c0("NO_SUITABLE_PROVIDER");
                                break;
                            } else {
                                TL_toncenter.createOnrampSession createonrampsession = new TL_toncenter.createOnrampSession();
                                createonrampsession.address = cVar7.y();
                                createonrampsession.crypto_currency = "gram";
                                createonrampsession.base_currency = cVar7.h.g();
                                createonrampsession.provider = onrampproviderinfo.id;
                                connectionsManager.sendRequestTyped(createonrampsession, new qc(objArr5 == true ? 1 : 0), new o6b(excVar, (byte) 13));
                                break;
                            }
                        }
                    }
                    if (onrampproviderinfo != null) {
                    }
                }
                break;
            default:
                c1d c1dVar = (c1d) this.b;
                qd qdVar4 = (qd) this.c;
                c cVar8 = (c) this.d;
                Long l2 = (Long) obj;
                String str15 = (String) obj2;
                qdVar4.dismiss();
                if (l2 == null) {
                    c41 b0 = c41.b0(c1dVar);
                    if (str15 == null) {
                        str15 = "NULL_ERROR";
                    }
                    b0.f0(str15, false);
                    break;
                } else {
                    Activity parentActivity = c1dVar.getParentActivity();
                    if (parentActivity != null) {
                        ii2 ii2Var = new ii2(1, c1dVar.getResourceProvider(), parentActivity);
                        int i6 = lvb.i6;
                        fg0 f0 = lvb.f0(c1dVar.getThemedColor(i6), 7, pl.M(12.0f));
                        fwb M = jwb.M(i6);
                        hvb resourceProvider = c1dVar.getResourceProvider();
                        ii2Var.setBackground(f0);
                        jwb.j(ii2Var, f0, null, M, resourceProvider);
                        ii2Var.e(ag6.M0(2131742468, null), "", false, false, false);
                        ii2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ii2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (ag6.a0 ? (byte) 5 : (byte) 3) | 16;
                        ii2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        ii2Var.setPadding(ag6.a0 ? pl.M(4.0f) : 0, pl.M(12.0f), ag6.a0 ? 0 : pl.M(4.0f), pl.M(12.0f));
                        TextView textView = new TextView(parentActivity);
                        textView.setTextSize(1, 14.0f);
                        jwb.X(textView, lvb.j5, c1dVar.getResourceProvider());
                        textView.setGravity(17);
                        int M2 = pl.M(10.0f);
                        int i7 = lvb.a7;
                        ShapeDrawable b02 = lvb.b0(M2, c1dVar.getThemedColor(i7));
                        fwb M3 = jwb.M(i7);
                        hvb resourceProvider2 = c1dVar.getResourceProvider();
                        textView.setBackground(b02);
                        jwb.j(textView, b02, M3, null, resourceProvider2);
                        textView.setPadding(pl.M(16.0f), pl.M(12.0f), pl.M(16.0f), pl.M(12.0f));
                        textView.setText(l2.longValue() > 0 ? ag6.V(null, null, 2131742466, c.r(l2.longValue(), false), cVar8.q(l2.longValue(), true)) : ag6.M0(2131742467, null));
                        textView.setVisibility(8);
                        ii2Var.setOnClickListener(new npb(ii2Var, textView, (byte) 21));
                        LinearLayout l3 = tg4.l(parentActivity, 1);
                        l3.addView(ii2Var, j0f.t(-1, -2, 83, 8, 0, 8, 0));
                        l3.addView(textView, j0f.k(16.0f, 8.0f, 16.0f, 16.0f, -1, -2));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, c1dVar.getResourceProvider(), parentActivity);
                        alertDialog$Builder.a.S = ag6.M0(2131742723, null);
                        String M0 = ag6.M0(2131742724, null);
                        qd qdVar5 = alertDialog$Builder.a;
                        qdVar5.U = M0;
                        qdVar5.H = (byte) 6;
                        alertDialog$Builder.n(l3);
                        alertDialog$Builder.a.a = pl.M(312.0f);
                        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                        alertDialog$Builder.j(ag6.M0(2131742728, null), new bu((Object) c1dVar, (Object) ii2Var, (Object) cVar8, (Object) l2, (byte) 27));
                        qd qdVar6 = alertDialog$Builder.a;
                        c1dVar.showDialog(qdVar6);
                        TextView textView2 = (TextView) qdVar6.c(-1);
                        if (textView2 != null) {
                            jwb.X(textView2, lvb.q7, qdVar6.j1);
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

    public /* synthetic */ p(c cVar, mv0 mv0Var, String str, String str2) {
        this.a = (byte) 16;
        this.b = mv0Var;
        this.c = str;
        this.d = str2;
    }
}
