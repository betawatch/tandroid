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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p implements lhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ p(pq7 pq7Var, String str, zg7 zg7Var, Activity activity) {
        this.a = (byte) 22;
        this.b = pq7Var;
        this.c = str;
        this.d = zg7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0bb0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0255  */
    @Override // lhc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        String str;
        e S;
        l51 l51Var;
        long j;
        q55 q55Var;
        byte[] bArr;
        l51 l51Var2;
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
                x01 x01Var = (x01) this.c;
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) this.d;
                x01Var.c(false);
                ic Q1 = fg7.s1(b1Var.a).Q1();
                Q1.b.remove(tL_aiComposeTone);
                Q1.d();
                Q1.c();
                b1Var.q1();
                break;
            case 1:
                f0 f0Var = (f0) this.b;
                ysb ysbVar = (ysb) this.c;
                TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                f0Var.W1.setLoading(false);
                if (tL_error != null) {
                    boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(tL_error.text);
                    FrameLayout frameLayout = f0Var.V1;
                    if (equalsIgnoreCase) {
                        b1.m1(new p31(frameLayout, ysbVar), f0Var.a);
                        break;
                    } else {
                        yo8.u(frameLayout, ysbVar, tL_error, false);
                        break;
                    }
                } else {
                    ic Q12 = fg7.s1(f0Var.a).Q1();
                    ArrayList arrayList = Q12.b;
                    if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                        long j2 = ((TL_aicompose.TL_aiComposeTone) aiComposeTone).id;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if ((arrayList.get(i2) instanceof TL_aicompose.TL_aiComposeTone) && ((TL_aicompose.TL_aiComposeTone) arrayList.get(i2)).id == j2) {
                                f0Var.dismiss();
                                S = LaunchActivity.S();
                                if (S == null) {
                                    p31.b0(S).p(aiComposeTone.emoji_id, ve6.M0(2131754955, null), ve6.a0(null, null, 2131754956, aiComposeTone.title)).j();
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
                x01 x01Var2 = (x01) this.c;
                hd hdVar = (hd) this.d;
                x01Var2.c(false);
                hdVar.dismiss();
                s0Var.dismiss();
                ic Q13 = fg7.s1(s0Var.a).Q1();
                Q13.b.remove(s0Var.a2);
                Q13.d();
                Q13.c();
                break;
            case 3:
                qz qzVar = (qz) this.b;
                lj5[] lj5VarArr = (lj5[]) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                View view = (View) obj;
                CharSequence charSequence = (CharSequence) obj2;
                lj5 lj5Var = lj5VarArr[0];
                if (lj5Var != null) {
                    lj5Var.f(true);
                }
                SpannableStringBuilder S2 = gl.S2(charSequence);
                float x = ((View) ((View) view.getParent()).getParent()).getX() + ((View) view.getParent()).getX() + view.getX();
                float y = ((View) ((View) view.getParent()).getParent()).getY() + ((View) view.getParent()).getY() + view.getY();
                if (view instanceof k51) {
                    Layout layout = ((k51) view).getLayout();
                    CharSequence text = layout.getText();
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        l51[] l51VarArr = (l51[]) spanned.getSpans(0, text.length(), l51.class);
                        if (l51VarArr.length > 0 && (l51Var = l51VarArr[0]) != null) {
                            x += layout.getPrimaryHorizontal(spanned.getSpanStart(l51Var)) + (l51VarArr[0].a() / 2);
                            y += layout.getLineTop(layout.getLineForOffset(r10));
                        }
                    }
                }
                lj5 lj5Var2 = new lj5(qzVar.getContext(), 3);
                lj5VarArr[0] = lj5Var2;
                lj5Var2.q(true);
                lj5Var2.n(11.0f, 8.0f, 11.0f, 7.0f);
                lj5Var2.r(10.0f);
                lj5Var2.u(S2);
                lj5Var2.r0 = new tg(lj5Var2, r2 ? (byte) 1 : (byte) 0);
                lj5Var2.setTranslationY((-gl.M(100.0f)) + y);
                lj5Var2.h = gl.M(300.0f);
                lj5Var2.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
                lj5Var2.p(0.0f, x - gl.M(4.0f));
                frameLayout2.addView(lj5Var2, uxe.e(-1, 100, 55));
                lj5Var2.w();
                break;
            case 4:
                cw0 cw0Var = (cw0) this.b;
                aw0 aw0Var = (aw0) this.c;
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.d;
                String str4 = (String) obj;
                ArrayList arrayList2 = (ArrayList) obj2;
                if (TextUtils.isEmpty(str4)) {
                    cw0Var.u(aw0Var, "prepared_message_sent", null);
                    gv0 gv0Var = cw0Var.c;
                    if (gv0Var != null) {
                        gv0Var.c();
                    }
                    gl.e3(new j30(botWebViewContainer$BotWebViewProxy, arrayList2, (byte) 19), 500L);
                    break;
                } else {
                    cw0Var.u(aw0Var, "prepared_message_failed", cw0.x(str4, "error"));
                    break;
                }
            case 5:
                float[] fArr = (float[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                yc7 yc7Var = (yc7) this.d;
                fArr[0] = ((Float) obj).floatValue();
                zArr[0] = ((Boolean) obj2).booleanValue();
                gl.r(yc7Var);
                gl.d3(yc7Var);
                break;
            case 6:
                ov1 ov1Var = (ov1) this.b;
                TL_account.getWebPagePreview getwebpagepreview = (TL_account.getWebPagePreview) this.c;
                do1 do1Var = (do1) this.d;
                Boolean bool = (Boolean) obj;
                TLRPC.WebPage webPage = (TLRPC.WebPage) obj2;
                ov1Var.getClass();
                if (bool.booleanValue() && !(webPage instanceof TLRPC.TL_webPagePending)) {
                    Iterator it = ov1Var.fc.keySet().iterator();
                    while (it.hasNext() && ov1Var.fc.size() > 5) {
                        it.next();
                        it.remove();
                    }
                    ov1Var.fc.put(getwebpagepreview.message, webPage);
                }
                do1Var.a(bool, webPage);
                break;
            case 7:
                ((ConnectionsManager) this.b).lambda$sendRequestTypedAndProcessUpdates$5((Executor) this.c, (lhc) this.d, (TLRPC.Updates) obj, (TLRPC.TL_error) obj2);
                break;
            case 8:
                final yk3 yk3Var = (yk3) this.b;
                ui1 ui1Var = (ui1) this.c;
                hd hdVar2 = (hd) this.d;
                e eVar = (e) obj;
                final Long l = (Long) obj2;
                wu0 wu0Var = new wu0((Object) yk3Var, (Object) l, (Object) ui1Var, (Object) eVar, (byte) 7);
                et etVar = new et(yk3Var, hdVar2, l, (byte) 14);
                final Object[] objArr6 = objArr == true ? 1 : 0;
                shc shcVar = new shc() { // from class: oi3
                    @Override // shc
                    public final void a(Object obj3) {
                        byte b2 = objArr6;
                        Long l2 = l;
                        switch (b2) {
                            case 0:
                                Runnable runnable = (Runnable) obj3;
                                yk3 yk3Var2 = yk3Var;
                                if (yk3Var2.H.bot_admin_rights == null) {
                                    runnable.run();
                                    break;
                                } else {
                                    TLRPC.User X1 = yk3Var2.getMessagesController().X1(Long.valueOf(yk3Var2.I));
                                    fg7 messagesController = yk3Var2.getMessagesController();
                                    long longValue = l2.longValue();
                                    TLRPC.RequestPeerType requestPeerType = yk3Var2.H;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                                    Boolean bool2 = requestPeerType.bot_participant;
                                    messagesController.d5(longValue, X1, tL_chatAdminRights, null, false, yk3Var2, bool2 == null || !bool2.booleanValue(), true, null, runnable, new sd(runnable, (byte) 10));
                                    break;
                                }
                            default:
                                Runnable runnable2 = (Runnable) obj3;
                                yk3 yk3Var3 = yk3Var;
                                if (yk3Var3.H.user_admin_rights == null) {
                                    runnable2.run();
                                    break;
                                } else {
                                    yk3Var3.getMessagesController().d5(l2.longValue(), bgc.h(yk3Var3.getAccountInstance().a).f(), te2.o0(yk3Var3.getMessagesController().M0(l2).admin_rights, yk3Var3.H.user_admin_rights), null, true, yk3Var3, false, true, null, runnable2, new sd(runnable2, (byte) 9));
                                    break;
                                }
                        }
                    }
                };
                final byte b2 = r2 ? (byte) 1 : (byte) 0;
                Utilities.u(0, wu0Var, etVar, shcVar, new shc() { // from class: oi3
                    @Override // shc
                    public final void a(Object obj3) {
                        byte b22 = b2;
                        Long l2 = l;
                        switch (b22) {
                            case 0:
                                Runnable runnable = (Runnable) obj3;
                                yk3 yk3Var2 = yk3Var;
                                if (yk3Var2.H.bot_admin_rights == null) {
                                    runnable.run();
                                    break;
                                } else {
                                    TLRPC.User X1 = yk3Var2.getMessagesController().X1(Long.valueOf(yk3Var2.I));
                                    fg7 messagesController = yk3Var2.getMessagesController();
                                    long longValue = l2.longValue();
                                    TLRPC.RequestPeerType requestPeerType = yk3Var2.H;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                                    Boolean bool2 = requestPeerType.bot_participant;
                                    messagesController.d5(longValue, X1, tL_chatAdminRights, null, false, yk3Var2, bool2 == null || !bool2.booleanValue(), true, null, runnable, new sd(runnable, (byte) 10));
                                    break;
                                }
                            default:
                                Runnable runnable2 = (Runnable) obj3;
                                yk3 yk3Var3 = yk3Var;
                                if (yk3Var3.H.user_admin_rights == null) {
                                    runnable2.run();
                                    break;
                                } else {
                                    yk3Var3.getMessagesController().d5(l2.longValue(), bgc.h(yk3Var3.getAccountInstance().a).f(), te2.o0(yk3Var3.getMessagesController().M0(l2).admin_rights, yk3Var3.H.user_admin_rights), null, true, yk3Var3, false, true, null, runnable2, new sd(runnable2, (byte) 9));
                                    break;
                                }
                        }
                    }
                }, new tu0(yk3Var, hdVar2, l, ui1Var, eVar, (byte) 5));
                break;
            case 9:
                dy4 dy4Var = (dy4) this.b;
                shc shcVar2 = (shc) this.c;
                ay4 ay4Var = (ay4) this.d;
                TL_payments.TL_StarGiftAuctionAcquiredGifts tL_StarGiftAuctionAcquiredGifts = (TL_payments.TL_StarGiftAuctionAcquiredGifts) obj;
                if (tL_StarGiftAuctionAcquiredGifts == null) {
                    shcVar2.a(null);
                    break;
                } else {
                    dy4Var.getMessagesController().j4(tL_StarGiftAuctionAcquiredGifts.users, false);
                    dy4Var.getMessagesController().c4(tL_StarGiftAuctionAcquiredGifts.chats, false);
                    ArrayList<TL_stars.TL_StarGiftAuctionAcquiredGift> arrayList3 = tL_StarGiftAuctionAcquiredGifts.gifts;
                    ay4Var.g = arrayList3;
                    shcVar2.a(arrayList3);
                    break;
                }
            case 10:
                dy4 dy4Var2 = (dy4) this.b;
                ay4 ay4Var2 = (ay4) this.c;
                vy vyVar = (vy) this.d;
                TLRPC.payments_PaymentResult payments_paymentresult = (TLRPC.payments_PaymentResult) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ay4Var2.f = false;
                if (payments_paymentresult instanceof TLRPC.TL_payments_paymentResult) {
                    Utilities.d.c(new yf2(dy4Var2, (TLRPC.TL_payments_paymentResult) payments_paymentresult, (byte) 4));
                    vyVar.a(Boolean.TRUE, null);
                    break;
                } else {
                    Boolean bool2 = Boolean.FALSE;
                    if (tL_error2 != null) {
                        vyVar.a(bool2, tL_error2.text);
                        break;
                    } else {
                        vyVar.a(bool2, null);
                        break;
                    }
                }
            case 11:
                dz4 dz4Var = (dz4) this.b;
                x01 x01Var3 = (x01) this.c;
                hd hdVar3 = (hd) this.d;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates != null && tL_error3 == null) {
                    fg7.s1(dz4Var.a).Y3(updates, false);
                }
                gl.d3(new wd7((Object) dz4Var, (Object) x01Var3, (Object) hdVar3, (Object) updates, (Object) tL_error3, (byte) 29));
                break;
            case 12:
                c cVar = (c) this.b;
                String str5 = (String) this.c;
                lhc lhcVar = (lhc) this.d;
                TL_wallet.userAddresses useraddresses = (TL_wallet.userAddresses) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                int i3 = cVar.a;
                if (useraddresses == null || useraddresses.addresses.size() <= 0) {
                    cVar.o0(new et(cVar, lhcVar, str5, (byte) 18), str5);
                    break;
                } else {
                    fg7.s1(i3).j4(useraddresses.users, false);
                    vi7.a0(i3).n1(useraddresses.users, null, true, true);
                    TL_wallet.walletUserAddress walletuseraddress = useraddresses.addresses.get(0);
                    long j3 = walletuseraddress.user_id;
                    if (j3 != 0) {
                        cVar.O.put(Long.valueOf(j3), walletuseraddress);
                    }
                    cVar.P.put(walletuseraddress.address, walletuseraddress);
                    lhcVar.a(walletuseraddress, tL_error4 != null ? tL_error4.text : null);
                    break;
                }
                break;
            case 13:
                c cVar2 = (c) this.b;
                lhc lhcVar2 = (lhc) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                TL_wallet.userAddresses useraddresses2 = (TL_wallet.userAddresses) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (useraddresses2 == null || useraddresses2.addresses.size() <= 0) {
                    lhcVar2.a(null, tL_error5 == null ? null : tL_error5.text);
                    break;
                } else {
                    fg7.s1(cVar2.a).j4(useraddresses2.users, false);
                    TL_wallet.walletUserAddress walletuseraddress2 = useraddresses2.addresses.get(0);
                    long j4 = walletuseraddress2.user_id;
                    if (j4 != 0) {
                        long j5 = user.id;
                        if (j4 == j5) {
                            cVar2.O.put(Long.valueOf(j5), walletuseraddress2);
                            cVar2.P.put(walletuseraddress2.address, walletuseraddress2);
                            lhcVar2.a(walletuseraddress2, null);
                            break;
                        }
                    }
                    lhcVar2.a(null, tL_error5 == null ? null : tL_error5.text);
                    break;
                }
                break;
            case 14:
                c cVar3 = (c) this.b;
                shc shcVar3 = (shc) this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) this.d;
                s55 s55Var = (s55) obj;
                String str6 = (String) obj2;
                if (str6 == null) {
                    if (s55Var != null) {
                        j65 j65Var = cVar3.c;
                        if (j65Var == null) {
                            shcVar3.a("STORAGE_NULL");
                            break;
                        } else if (TextUtils.equals(j65Var.c, tL_walletState.address)) {
                            cVar3.c.q(bgc.h(cVar3.a).e(), tL_walletState.public_key, s55Var, new gy1((Object) s55Var.b(), (Object) shcVar3, (byte) 25));
                            break;
                        } else {
                            shcVar3.a("STORAGE_CHANGED");
                            break;
                        }
                    } else {
                        str6 = "LOCAL_STORAGE_ERROR";
                    }
                }
                shcVar3.a(str6);
                break;
            case 15:
                c cVar4 = (c) this.b;
                lq7 lq7Var = (lq7) this.c;
                String str7 = (String) this.d;
                TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                if (wallettransactions != null && !wallettransactions.transactions.isEmpty()) {
                    TL_wallet.walletTransaction wallettransaction = wallettransactions.transactions.get(0);
                    cVar4.N.put(str7, wallettransaction);
                    lq7Var.a(wallettransaction);
                    break;
                } else {
                    lq7Var.a(null);
                    break;
                }
                break;
            case 16:
                zu0 zu0Var = (zu0) this.b;
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                s55 s55Var2 = (s55) obj;
                String str10 = (String) obj2;
                if (s55Var2 == null) {
                    c.m("decrypting transaction comment, failed to get secret phrase");
                    if (str10 == null) {
                        str10 = "NULL_ERROR";
                    }
                    zu0Var.a(null, str10);
                    break;
                } else {
                    try {
                        zu0Var.a(WalletEngine2.decryptComment(s55Var2, str8, str9), null);
                        break;
                    } catch (Exception e) {
                        c.n("failed to decrypt comment", e);
                        zu0Var.a(null, e.getMessage() != null ? e.getMessage() : "NULL_ERROR");
                        return;
                    }
                }
            case 17:
                c cVar5 = (c) this.b;
                gy1 gy1Var = (gy1) this.c;
                TL_wallet.enableBackup enablebackup = (TL_wallet.enableBackup) this.d;
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj;
                String str11 = (String) obj2;
                if (importedWalletProof == null) {
                    if (str11 == null) {
                        str11 = "NULL_ERROR";
                    }
                    gy1Var.a(str11);
                    break;
                } else {
                    TL_wallet.walletOwnershipProof walletownershipproof = new TL_wallet.walletOwnershipProof();
                    enablebackup.proof = walletownershipproof;
                    walletownershipproof.timestamp = importedWalletProof.timestamp;
                    walletownershipproof.signature = importedWalletProof.signature;
                    ConnectionsManager.getInstance(cVar5.a).sendRequestTyped(enablebackup, new hc(objArr2 == true ? 1 : 0), new tf2((Object) cVar5, (Object) gy1Var, (byte) 19));
                    break;
                }
            case 18:
                c cVar6 = (c) this.b;
                oyc oycVar = (oyc) this.c;
                p55 p55Var = (p55) this.d;
                s55 s55Var3 = (s55) obj;
                String str12 = (String) obj2;
                int i4 = cVar6.a;
                if (s55Var3 == null) {
                    c.m("disable backup: no current phrase ".concat(str12 == null ? "NULL_ERROR" : str12));
                    if (str12 == null) {
                        str12 = "NULL_ERROR";
                    }
                    oycVar.a(str12);
                    break;
                } else {
                    c.S("disable backup: ready!");
                    if (cVar6.b == null) {
                        c.m("disable backup: no engine");
                        oycVar.a("NULL_ENGINE");
                        break;
                    } else {
                        String y2 = cVar6.y();
                        byte[] E = cVar6.E();
                        if (TextUtils.isEmpty(y2)) {
                            c.m("disable backup: empty address");
                            oycVar.a("NULL_ADDRESS");
                            break;
                        } else if (E == null || E.length <= 0) {
                            c.m("disable backup: no public key");
                            oycVar.a("NULL_PUBLIC_KEY");
                            break;
                        } else {
                            try {
                                s55 b3 = p55Var.b.b();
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
                                po1 po1Var = new po1(cVar6, b3, wallettransaction2, H, (byte) 23);
                                TL_wallet.sendTransfer sendtransfer = p55Var.a;
                                wallettransaction2.gasless = sendtransfer.data_gasless != null;
                                wallettransaction2.random_id = sendtransfer.random_id;
                                wallettransaction2.gaslessMessageBodyHash = sendtransfer.gaslessMessageBodyHash;
                                wallettransaction2.normalMessageBodyHash = sendtransfer.normalMessageBodyHash;
                                cVar6.p.add(0, wallettransaction2);
                                H.l();
                                H.j();
                                cVar6.d0();
                                oycVar.a(null);
                                c.S("disable backup: prepared sendTransfer, sending");
                                ConnectionsManager.getInstance(i4).sendRequestTyped(p55Var.a, new hc(objArr3 == true ? 1 : 0), new dn1(cVar6, po1Var, p55Var, b3, wallettransaction2, (byte) 3));
                                break;
                            } catch (IllegalStateException unused) {
                                oycVar.a("CANCELLED");
                                return;
                            }
                        }
                    }
                }
                break;
            case 19:
                gl.d3(new iz4(this.b, obj, this.c, this.d, obj2, (byte) 1));
                break;
            case 20:
                y75 y75Var = (y75) this.b;
                v75 v75Var = (v75) this.c;
                a65 a65Var = (a65) this.d;
                TLRPC.Bool bool3 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                y75Var.getClass();
                Arrays.fill(v75Var.b, (byte) 0);
                a65Var.a((tL_error6 == null && (bool3 instanceof TLRPC.TL_boolTrue)) ? null : y75.z(tL_error6, "submitConnectResult"));
                if (y75Var.e < 0) {
                    y75Var.e = y75Var.f.sendRequestTyped(new TL_wallet.tonConnectGetSessions(), new hc(objArr4 == true ? 1 : 0), new fw4(y75Var, b));
                    break;
                }
                break;
            case 21:
                y75 y75Var2 = (y75) this.b;
                u75 u75Var = (u75) this.c;
                l82 l82Var = (l82) this.d;
                TL_wallet.walletTransaction wallettransaction3 = (TL_wallet.walletTransaction) obj;
                Object obj3 = (String) obj2;
                y75Var2.getClass();
                u75Var.p = (u75Var.n || y75Var2.i(u75Var) || !y75Var2.A(u75Var) || wallettransaction3 == null || !wallettransaction3.traceSucceeded || wallettransaction3.traceIncomplete) ? false : true;
                l82Var.a(wallettransaction3, obj3);
                break;
            case 22:
                pq7 pq7Var = (pq7) this.b;
                String str13 = (String) this.c;
                zg7 zg7Var = (zg7) this.d;
                Boolean bool4 = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool4.booleanValue()) {
                        pq7Var.a().m(str13, false);
                    }
                    zg7Var.run();
                    y01.p(str13);
                    break;
                }
                break;
            case 23:
                boolean[] zArr2 = (boolean[]) this.b;
                zg7 zg7Var2 = (zg7) this.c;
                wu7 wu7Var = (wu7) this.d;
                TL_wallet.walletTransaction wallettransaction4 = (TL_wallet.walletTransaction) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    gl.r(zg7Var2);
                    if (wallettransaction4 != null) {
                        long j6 = wallettransaction4.fee;
                        if (j6 > 0) {
                            j = j6;
                            wu7Var.a(Long.valueOf(j));
                            break;
                        }
                    }
                    j = 0;
                    wu7Var.a(Long.valueOf(j));
                }
                break;
            case 24:
                twa twaVar = (twa) this.b;
                lhc lhcVar3 = (lhc) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                TL_stars.StarGiftOnchainSalePayload starGiftOnchainSalePayload = (TL_stars.StarGiftOnchainSalePayload) obj;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                if (twaVar != null) {
                    twaVar.a(Boolean.FALSE);
                }
                if (starGiftOnchainSalePayload instanceof TL_stars.TL_payments_starGiftOnchainSalePayload) {
                    TL_stars.TL_payments_starGiftOnchainSalePayload tL_payments_starGiftOnchainSalePayload = (TL_stars.TL_payments_starGiftOnchainSalePayload) starGiftOnchainSalePayload;
                    if (!TextUtils.isEmpty(tL_payments_starGiftOnchainSalePayload.nft_address)) {
                        long j7 = tL_payments_starGiftOnchainSalePayload.amount;
                        if (j7 > 0 && (bArr = tL_payments_starGiftOnchainSalePayload.payload) != null && bArr.length > 0 && !tL_payments_starGiftOnchainSalePayload.gasless_available) {
                            q55Var = new q55(tL_payments_starGiftOnchainSalePayload.nft_address, j7, bArr, null, 3);
                            if (q55Var != null) {
                                if (tL_error7 == null) {
                                    tL_error7 = new TLRPC.TL_error();
                                    tL_error7.text = "WALLET_UNSUPPORTED_SEND_MODE";
                                }
                                lhcVar3.a(null, tL_error7);
                                break;
                            } else {
                                q55Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                                q55Var.i = tL_starGiftUnique;
                                q55Var.j = true;
                                lhcVar3.a(q55Var, null);
                                break;
                            }
                        }
                    }
                }
                q55Var = null;
                if (q55Var != null) {
                }
                break;
            case 25:
                yx0 yx0Var = (yx0) this.b;
                TL_account.Passkey passkey = (TL_account.Passkey) this.c;
                String str14 = (String) this.d;
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                if (passkeys != null) {
                    yx0Var.dismiss();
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
                        gl.e3(new cp7(passkeysActivity, passkey, (byte) 22), 150L);
                        break;
                    }
                } else if (tL_error8 != null) {
                    new p31(yx0Var.E, yx0Var.H0).f0(str14, false);
                    break;
                }
                break;
            case 26:
                hi9 hi9Var = (hi9) this.b;
                x01 x01Var4 = (x01) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.d;
                x01Var4.b();
                if (((Boolean) obj).booleanValue()) {
                    n72 n72Var = hi9Var.W1;
                    if (n72Var != null) {
                        n72Var.a(tL_starGiftUnique2);
                    }
                    hi9Var.dismiss();
                    break;
                }
                break;
            case 27:
                wza wzaVar = (wza) this.b;
                lj5[] lj5VarArr2 = (lj5[]) this.c;
                FrameLayout frameLayout3 = (FrameLayout) this.d;
                View view2 = (View) obj;
                CharSequence charSequence2 = (CharSequence) obj2;
                lj5 lj5Var3 = lj5VarArr2[0];
                if (lj5Var3 != null) {
                    lj5Var3.f(true);
                }
                SpannableStringBuilder S22 = gl.S2(charSequence2);
                float x2 = ((View) ((View) view2.getParent()).getParent()).getX() + ((View) view2.getParent()).getX() + view2.getX();
                float y3 = ((View) ((View) view2.getParent()).getParent()).getY() + ((View) view2.getParent()).getY() + view2.getY();
                if (view2 instanceof k51) {
                    Layout layout2 = ((k51) view2).getLayout();
                    CharSequence text2 = layout2.getText();
                    if (text2 instanceof Spanned) {
                        Spanned spanned2 = (Spanned) text2;
                        l51[] l51VarArr2 = (l51[]) spanned2.getSpans(0, text2.length(), l51.class);
                        if (l51VarArr2.length > 0 && (l51Var2 = l51VarArr2[0]) != null) {
                            x2 = layout2.getPrimaryHorizontal(spanned2.getSpanStart(l51Var2)) + (l51VarArr2[0].a() / 2) + x2;
                            y3 += layout2.getLineTop(layout2.getLineForOffset(r6));
                        }
                    }
                }
                lj5 lj5Var4 = new lj5(wzaVar.getContext(), 3);
                lj5VarArr2[0] = lj5Var4;
                lj5Var4.q(true);
                lj5Var4.n(11.0f, 8.0f, 11.0f, 7.0f);
                lj5Var4.r(10.0f);
                lj5Var4.u(S22);
                lj5Var4.r0 = new tg(lj5Var4, (byte) 9);
                lj5Var4.setTranslationY((-gl.M(100.0f)) + y3);
                lj5Var4.h = gl.M(300.0f);
                lj5Var4.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
                lj5Var4.p(0.0f, x2 - gl.M(4.0f));
                frameLayout3.addView(lj5Var4, uxe.e(-1, 100, 55));
                lj5Var4.w();
                break;
            case 28:
                ruc rucVar = (ruc) this.b;
                c cVar7 = (c) this.c;
                ConnectionsManager connectionsManager = (ConnectionsManager) this.d;
                Vector vector = (Vector) obj;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) obj2;
                if (vector == null) {
                    if (tL_error9 == null || (str2 = tL_error9.text) == null) {
                        str2 = "NULL_ERROR";
                    }
                    rucVar.a(str2);
                    if (tL_error9 != null && (str3 = tL_error9.text) != null) {
                        str = str3;
                    }
                    p31.c0(str);
                    break;
                } else if (vector.objects.size() <= 0) {
                    rucVar.a("NO_PROVIDERS");
                    p31.c0("NO_PROVIDERS");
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
                                rucVar.a("NO_SUITABLE_PROVIDER");
                                p31.c0("NO_SUITABLE_PROVIDER");
                                break;
                            } else {
                                TL_toncenter.createOnrampSession createonrampsession = new TL_toncenter.createOnrampSession();
                                createonrampsession.address = cVar7.y();
                                createonrampsession.crypto_currency = "gram";
                                createonrampsession.base_currency = cVar7.h.g();
                                createonrampsession.provider = onrampproviderinfo.id;
                                connectionsManager.sendRequestTyped(createonrampsession, new hc(objArr5 == true ? 1 : 0), new g9b(rucVar, (byte) 12));
                                break;
                            }
                        }
                    }
                    if (onrampproviderinfo != null) {
                    }
                }
                break;
            default:
                ryc rycVar = (ryc) this.b;
                hd hdVar4 = (hd) this.c;
                c cVar8 = (c) this.d;
                Long l2 = (Long) obj;
                String str15 = (String) obj2;
                hdVar4.dismiss();
                if (l2 == null) {
                    p31 b0 = p31.b0(rycVar);
                    if (str15 == null) {
                        str15 = "NULL_ERROR";
                    }
                    b0.f0(str15, false);
                    break;
                } else {
                    Activity parentActivity = rycVar.getParentActivity();
                    if (parentActivity != null) {
                        vh2 vh2Var = new vh2(1, rycVar.getResourceProvider(), parentActivity);
                        int i6 = ctb.i6;
                        rf0 f0 = ctb.f0(rycVar.getThemedColor(i6), 7, gl.M(12.0f));
                        wtb M = aub.M(i6);
                        ysb resourceProvider = rycVar.getResourceProvider();
                        vh2Var.setBackground(f0);
                        aub.j(vh2Var, f0, null, M, resourceProvider);
                        vh2Var.e(ve6.M0(2131742519, null), "", false, false, false);
                        vh2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) vh2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (ve6.a0 ? 5 : 3) | 16;
                        vh2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        vh2Var.setPadding(ve6.a0 ? gl.M(4.0f) : 0, gl.M(12.0f), ve6.a0 ? 0 : gl.M(4.0f), gl.M(12.0f));
                        TextView textView = new TextView(parentActivity);
                        textView.setTextSize(1, 14.0f);
                        aub.X(textView, ctb.j5, rycVar.getResourceProvider());
                        textView.setGravity(17);
                        int M2 = gl.M(10.0f);
                        int i7 = ctb.a7;
                        ShapeDrawable b02 = ctb.b0(M2, rycVar.getThemedColor(i7));
                        wtb M3 = aub.M(i7);
                        ysb resourceProvider2 = rycVar.getResourceProvider();
                        textView.setBackground(b02);
                        aub.j(textView, b02, M3, null, resourceProvider2);
                        textView.setPadding(gl.M(16.0f), gl.M(12.0f), gl.M(16.0f), gl.M(12.0f));
                        textView.setText(l2.longValue() > 0 ? ve6.V(null, null, 2131742517, c.r(l2.longValue(), false), cVar8.q(l2.longValue(), true)) : ve6.M0(2131742518, null));
                        textView.setVisibility(8);
                        vh2Var.setOnClickListener(new gnb(vh2Var, textView, (byte) 20));
                        LinearLayout l3 = of4.l(parentActivity, 1);
                        l3.addView(vh2Var, uxe.t(-1, -2, 83, 8, 0, 8, 0));
                        l3.addView(textView, uxe.k(16.0f, 8.0f, 16.0f, 16.0f, -1, -2));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rycVar.getResourceProvider(), parentActivity);
                        alertDialog$Builder.a.S = ve6.M0(2131742774, null);
                        String M0 = ve6.M0(2131742775, null);
                        hd hdVar5 = alertDialog$Builder.a;
                        hdVar5.U = M0;
                        hdVar5.H = (byte) 6;
                        alertDialog$Builder.n(l3);
                        alertDialog$Builder.a.a = gl.M(312.0f);
                        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                        alertDialog$Builder.j(ve6.M0(2131742779, null), new nt((Object) rycVar, (Object) vh2Var, (Object) cVar8, (Object) l2, (byte) 27));
                        hd hdVar6 = alertDialog$Builder.a;
                        rycVar.showDialog(hdVar6);
                        TextView textView2 = (TextView) hdVar6.c(-1);
                        if (textView2 != null) {
                            aub.X(textView2, ctb.q7, hdVar6.j1);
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

    public /* synthetic */ p(c cVar, zu0 zu0Var, String str, String str2) {
        this.a = (byte) 16;
        this.b = zu0Var;
        this.c = str;
        this.d = str2;
    }
}
