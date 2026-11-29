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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p implements kfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ p(c cVar, nv0 nv0Var, String str, String str2) {
        this.a = (byte) 16;
        this.b = nv0Var;
        this.c = str;
        this.d = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0b7c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0254  */
    @Override // kfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        String str;
        e S;
        z51 z51Var;
        long j;
        t45 t45Var;
        byte[] bArr;
        z51 z51Var2;
        String str2;
        String str3;
        byte b = 18;
        byte b2 = 7;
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
                l11 l11Var = (l11) this.c;
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) this.d;
                l11Var.c(false);
                jd R1 = ye7.t1(b1Var.a).R1();
                R1.b.remove(tL_aiComposeTone);
                R1.d();
                R1.c();
                b1Var.w1();
                break;
            case 1:
                f0 f0Var = (f0) this.b;
                wqb wqbVar = (wqb) this.c;
                TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                f0Var.a2.setLoading(false);
                if (tL_error != null) {
                    boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(tL_error.text);
                    FrameLayout frameLayout = f0Var.Z1;
                    if (equalsIgnoreCase) {
                        b1.s1(new d41(frameLayout, wqbVar), f0Var.a);
                        break;
                    } else {
                        um8.u(frameLayout, wqbVar, tL_error, false);
                        break;
                    }
                } else {
                    jd R12 = ye7.t1(f0Var.a).R1();
                    ArrayList arrayList = R12.b;
                    if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                        long j2 = ((TL_aicompose.TL_aiComposeTone) aiComposeTone).id;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if ((arrayList.get(i2) instanceof TL_aicompose.TL_aiComposeTone) && ((TL_aicompose.TL_aiComposeTone) arrayList.get(i2)).id == j2) {
                                f0Var.dismiss();
                                S = LaunchActivity.S();
                                if (S == null) {
                                    d41.b0(S).p(aiComposeTone.emoji_id, nd6.M0(2131754955, null), nd6.a0(null, null, 2131754956, aiComposeTone.title)).j();
                                    break;
                                }
                            }
                        }
                    }
                    arrayList.add(0, aiComposeTone);
                    R12.d();
                    R12.c();
                    f0Var.dismiss();
                    S = LaunchActivity.S();
                    if (S == null) {
                    }
                }
                break;
            case 2:
                s0 s0Var = (s0) this.b;
                l11 l11Var2 = (l11) this.c;
                ie ieVar = (ie) this.d;
                l11Var2.c(false);
                ieVar.dismiss();
                s0Var.dismiss();
                jd R13 = ye7.t1(s0Var.a).R1();
                R13.b.remove(s0Var.e2);
                R13.d();
                R13.c();
                break;
            case 3:
                e00 e00Var = (e00) this.b;
                ei5[] ei5VarArr = (ei5[]) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                View view = (View) obj;
                CharSequence charSequence = (CharSequence) obj2;
                ei5 ei5Var = ei5VarArr[0];
                if (ei5Var != null) {
                    ei5Var.f(true);
                }
                SpannableStringBuilder R2 = hm.R2(charSequence);
                float x = ((View) ((View) view.getParent()).getParent()).getX() + ((View) view.getParent()).getX() + view.getX();
                float y = ((View) ((View) view.getParent()).getParent()).getY() + ((View) view.getParent()).getY() + view.getY();
                if (view instanceof y51) {
                    Layout layout = ((y51) view).getLayout();
                    CharSequence text = layout.getText();
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        z51[] z51VarArr = (z51[]) spanned.getSpans(0, text.length(), z51.class);
                        if (z51VarArr.length > 0 && (z51Var = z51VarArr[0]) != null) {
                            x += layout.getPrimaryHorizontal(spanned.getSpanStart(z51Var)) + (z51VarArr[0].a() / 2);
                            y += layout.getLineTop(layout.getLineForOffset(r13));
                        }
                    }
                }
                ei5 ei5Var2 = new ei5(e00Var.getContext(), 3);
                ei5VarArr[0] = ei5Var2;
                ei5Var2.q(true);
                ei5Var2.n(11.0f, 8.0f, 11.0f, 7.0f);
                ei5Var2.r(10.0f);
                ei5Var2.u(R2);
                ei5Var2.r0 = new uh(ei5Var2, r2 ? (byte) 1 : (byte) 0);
                ei5Var2.setTranslationY((-hm.L(100.0f)) + y);
                ei5Var2.h = hm.L(300.0f);
                ei5Var2.setPadding(hm.L(4.0f), hm.L(4.0f), hm.L(4.0f), hm.L(4.0f));
                ei5Var2.p(0.0f, x - hm.L(4.0f));
                frameLayout2.addView(ei5Var2, dve.e(-1, 100, 55));
                ei5Var2.w();
                break;
            case 4:
                qw0 qw0Var = (qw0) this.b;
                ow0 ow0Var = (ow0) this.c;
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.d;
                String str4 = (String) obj;
                ArrayList arrayList2 = (ArrayList) obj2;
                if (TextUtils.isEmpty(str4)) {
                    qw0Var.u(ow0Var, "prepared_message_sent", null);
                    uv0 uv0Var = qw0Var.c;
                    if (uv0Var != null) {
                        uv0Var.c();
                    }
                    hm.d3(new x30(botWebViewContainer$BotWebViewProxy, arrayList2, (byte) 20), 500L);
                    break;
                } else {
                    qw0Var.u(ow0Var, "prepared_message_failed", qw0.x(str4, "error"));
                    break;
                }
            case 5:
                float[] fArr = (float[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                rb7 rb7Var = (rb7) this.d;
                fArr[0] = ((Float) obj).floatValue();
                zArr[0] = ((Boolean) obj2).booleanValue();
                hm.r(rb7Var);
                hm.c3(rb7Var);
                break;
            case 6:
                zv1 zv1Var = (zv1) this.b;
                TL_account.getWebPagePreview getwebpagepreview = (TL_account.getWebPagePreview) this.c;
                po1 po1Var = (po1) this.d;
                Boolean bool = (Boolean) obj;
                TLRPC.WebPage webPage = (TLRPC.WebPage) obj2;
                zv1Var.getClass();
                if (bool.booleanValue() && !(webPage instanceof TLRPC.TL_webPagePending)) {
                    Iterator it = zv1Var.cc.keySet().iterator();
                    while (it.hasNext() && zv1Var.cc.size() > 5) {
                        it.next();
                        it.remove();
                    }
                    zv1Var.cc.put(getwebpagepreview.message, webPage);
                }
                po1Var.a(bool, webPage);
                break;
            case 7:
                ((ConnectionsManager) this.b).lambda$sendRequestTypedAndProcessUpdates$5((Executor) this.c, (kfc) this.d, (TLRPC.Updates) obj, (TLRPC.TL_error) obj2);
                break;
            case 8:
                final bl3 bl3Var = (bl3) this.b;
                gj1 gj1Var = (gj1) this.c;
                ie ieVar2 = (ie) this.d;
                e eVar = (e) obj;
                final Long l = (Long) obj2;
                kv0 kv0Var = new kv0((Object) bl3Var, (Object) l, (Object) gj1Var, (Object) eVar, (byte) 7);
                gu guVar = new gu(bl3Var, ieVar2, l, (byte) 14);
                final Object[] objArr6 = objArr == true ? 1 : 0;
                rfc rfcVar = new rfc() { // from class: ri3
                    @Override // rfc
                    public final void a(Object obj3) {
                        byte b3 = objArr6;
                        Long l2 = l;
                        switch (b3) {
                            case 0:
                                Runnable runnable = (Runnable) obj3;
                                bl3 bl3Var2 = bl3Var;
                                if (bl3Var2.H.bot_admin_rights == null) {
                                    runnable.run();
                                    break;
                                } else {
                                    TLRPC.User Y1 = bl3Var2.getMessagesController().Y1(Long.valueOf(bl3Var2.I));
                                    ye7 messagesController = bl3Var2.getMessagesController();
                                    long longValue = l2.longValue();
                                    TLRPC.RequestPeerType requestPeerType = bl3Var2.H;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                                    Boolean bool2 = requestPeerType.bot_participant;
                                    messagesController.e5(longValue, Y1, tL_chatAdminRights, null, false, bl3Var2, bool2 == null || !bool2.booleanValue(), true, null, runnable, new te(runnable, (byte) 10));
                                    break;
                                }
                            default:
                                Runnable runnable2 = (Runnable) obj3;
                                bl3 bl3Var3 = bl3Var;
                                if (bl3Var3.H.user_admin_rights == null) {
                                    runnable2.run();
                                    break;
                                } else {
                                    bl3Var3.getMessagesController().e5(l2.longValue(), aec.h(bl3Var3.getAccountInstance().a).f(), we2.p0(bl3Var3.getMessagesController().N0(l2).admin_rights, bl3Var3.H.user_admin_rights), null, true, bl3Var3, false, true, null, runnable2, new te(runnable2, (byte) 9));
                                    break;
                                }
                        }
                    }
                };
                final byte b3 = r2 ? (byte) 1 : (byte) 0;
                Utilities.u(0, kv0Var, guVar, rfcVar, new rfc() { // from class: ri3
                    @Override // rfc
                    public final void a(Object obj3) {
                        byte b32 = b3;
                        Long l2 = l;
                        switch (b32) {
                            case 0:
                                Runnable runnable = (Runnable) obj3;
                                bl3 bl3Var2 = bl3Var;
                                if (bl3Var2.H.bot_admin_rights == null) {
                                    runnable.run();
                                    break;
                                } else {
                                    TLRPC.User Y1 = bl3Var2.getMessagesController().Y1(Long.valueOf(bl3Var2.I));
                                    ye7 messagesController = bl3Var2.getMessagesController();
                                    long longValue = l2.longValue();
                                    TLRPC.RequestPeerType requestPeerType = bl3Var2.H;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                                    Boolean bool2 = requestPeerType.bot_participant;
                                    messagesController.e5(longValue, Y1, tL_chatAdminRights, null, false, bl3Var2, bool2 == null || !bool2.booleanValue(), true, null, runnable, new te(runnable, (byte) 10));
                                    break;
                                }
                            default:
                                Runnable runnable2 = (Runnable) obj3;
                                bl3 bl3Var3 = bl3Var;
                                if (bl3Var3.H.user_admin_rights == null) {
                                    runnable2.run();
                                    break;
                                } else {
                                    bl3Var3.getMessagesController().e5(l2.longValue(), aec.h(bl3Var3.getAccountInstance().a).f(), we2.p0(bl3Var3.getMessagesController().N0(l2).admin_rights, bl3Var3.H.user_admin_rights), null, true, bl3Var3, false, true, null, runnable2, new te(runnable2, (byte) 9));
                                    break;
                                }
                        }
                    }
                }, new hv0(bl3Var, ieVar2, l, gj1Var, eVar, (byte) 5));
                break;
            case 9:
                gx4 gx4Var = (gx4) this.b;
                rfc rfcVar2 = (rfc) this.c;
                dx4 dx4Var = (dx4) this.d;
                TL_payments.TL_StarGiftAuctionAcquiredGifts tL_StarGiftAuctionAcquiredGifts = (TL_payments.TL_StarGiftAuctionAcquiredGifts) obj;
                if (tL_StarGiftAuctionAcquiredGifts == null) {
                    rfcVar2.a(null);
                    break;
                } else {
                    gx4Var.getMessagesController().k4(tL_StarGiftAuctionAcquiredGifts.users, false);
                    gx4Var.getMessagesController().d4(tL_StarGiftAuctionAcquiredGifts.chats, false);
                    ArrayList<TL_stars.TL_StarGiftAuctionAcquiredGift> arrayList3 = tL_StarGiftAuctionAcquiredGifts.gifts;
                    dx4Var.g = arrayList3;
                    rfcVar2.a(arrayList3);
                    break;
                }
            case 10:
                gx4 gx4Var2 = (gx4) this.b;
                dx4 dx4Var2 = (dx4) this.c;
                jz jzVar = (jz) this.d;
                TLRPC.payments_PaymentResult payments_paymentresult = (TLRPC.payments_PaymentResult) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                dx4Var2.f = false;
                if (payments_paymentresult instanceof TLRPC.TL_payments_paymentResult) {
                    Utilities.d.c(new bg2(gx4Var2, (TLRPC.TL_payments_paymentResult) payments_paymentresult, (byte) 4));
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
                hy4 hy4Var = (hy4) this.b;
                l11 l11Var3 = (l11) this.c;
                ie ieVar3 = (ie) this.d;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates != null && tL_error3 == null) {
                    ye7.t1(hy4Var.a).Z3(updates, false);
                }
                hm.c3(new pc7((Object) hy4Var, (Object) l11Var3, (Object) ieVar3, (Object) updates, (Object) tL_error3, (byte) 29));
                break;
            case 12:
                c cVar = (c) this.b;
                String str5 = (String) this.c;
                kfc kfcVar = (kfc) this.d;
                TL_wallet.userAddresses useraddresses = (TL_wallet.userAddresses) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                int i3 = cVar.a;
                if (useraddresses == null || useraddresses.addresses.size() <= 0) {
                    cVar.l0(new gu(cVar, kfcVar, str5, b), str5);
                    break;
                } else {
                    ye7.t1(i3).k4(useraddresses.users, false);
                    nh7.a0(i3).n1(useraddresses.users, null, true, true);
                    TL_wallet.walletUserAddress walletuseraddress = useraddresses.addresses.get(0);
                    long j3 = walletuseraddress.user_id;
                    if (j3 != 0) {
                        cVar.O.put(Long.valueOf(j3), walletuseraddress);
                    }
                    cVar.P.put(walletuseraddress.address, walletuseraddress);
                    kfcVar.a(walletuseraddress, tL_error4 != null ? tL_error4.text : null);
                    break;
                }
                break;
            case 13:
                c cVar2 = (c) this.b;
                kfc kfcVar2 = (kfc) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                TL_wallet.userAddresses useraddresses2 = (TL_wallet.userAddresses) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (useraddresses2 == null || useraddresses2.addresses.size() <= 0) {
                    kfcVar2.a(null, tL_error5 == null ? null : tL_error5.text);
                    break;
                } else {
                    ye7.t1(cVar2.a).k4(useraddresses2.users, false);
                    TL_wallet.walletUserAddress walletuseraddress2 = useraddresses2.addresses.get(0);
                    long j4 = walletuseraddress2.user_id;
                    if (j4 != 0) {
                        long j5 = user.id;
                        if (j4 == j5) {
                            cVar2.O.put(Long.valueOf(j5), walletuseraddress2);
                            cVar2.P.put(walletuseraddress2.address, walletuseraddress2);
                            kfcVar2.a(walletuseraddress2, null);
                            break;
                        }
                    }
                    kfcVar2.a(null, tL_error5 == null ? null : tL_error5.text);
                    break;
                }
                break;
            case 14:
                c cVar3 = (c) this.b;
                rfc rfcVar3 = (rfc) this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) this.d;
                v45 v45Var = (v45) obj;
                String str6 = (String) obj2;
                if (str6 == null) {
                    if (v45Var != null) {
                        d55 d55Var = cVar3.c;
                        if (d55Var == null) {
                            rfcVar3.a("STORAGE_NULL");
                            break;
                        } else if (TextUtils.equals(d55Var.c, tL_walletState.address)) {
                            cVar3.c.q(aec.h(cVar3.a).e(), tL_walletState.public_key, v45Var, new ox1((Object) v45Var.b(), (Object) rfcVar3, (byte) 26));
                            break;
                        } else {
                            rfcVar3.a("STORAGE_CHANGED");
                            break;
                        }
                    } else {
                        str6 = "LOCAL_STORAGE_ERROR";
                    }
                }
                rfcVar3.a(str6);
                break;
            case 15:
                c cVar4 = (c) this.b;
                e88 e88Var = (e88) this.c;
                String str7 = (String) this.d;
                TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                if (wallettransactions != null && !wallettransactions.transactions.isEmpty()) {
                    TL_wallet.walletTransaction wallettransaction = wallettransactions.transactions.get(0);
                    cVar4.N.put(str7, wallettransaction);
                    e88Var.a(wallettransaction);
                    break;
                } else {
                    e88Var.a(null);
                    break;
                }
                break;
            case 16:
                nv0 nv0Var = (nv0) this.b;
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                v45 v45Var2 = (v45) obj;
                String str10 = (String) obj2;
                if (v45Var2 == null) {
                    c.m("decrypting transaction comment, failed to get secret phrase");
                    if (str10 == null) {
                        str10 = "NULL_ERROR";
                    }
                    nv0Var.a(null, str10);
                    break;
                } else {
                    try {
                        nv0Var.a(WalletEngine2.decryptComment(v45Var2, str8, str9), null);
                        break;
                    } catch (Exception e) {
                        c.n("failed to decrypt comment", e);
                        nv0Var.a(null, e.getMessage() != null ? e.getMessage() : "NULL_ERROR");
                        return;
                    }
                }
            case 17:
                c cVar5 = (c) this.b;
                ox1 ox1Var = (ox1) this.c;
                TL_wallet.enableBackup enablebackup = (TL_wallet.enableBackup) this.d;
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj;
                String str11 = (String) obj2;
                if (importedWalletProof == null) {
                    if (str11 == null) {
                        str11 = "NULL_ERROR";
                    }
                    ox1Var.a(str11);
                    break;
                } else {
                    TL_wallet.walletOwnershipProof walletownershipproof = new TL_wallet.walletOwnershipProof();
                    enablebackup.proof = walletownershipproof;
                    walletownershipproof.timestamp = importedWalletProof.timestamp;
                    walletownershipproof.signature = importedWalletProof.signature;
                    ConnectionsManager.getInstance(cVar5.a).sendRequestTyped(enablebackup, new lc(objArr2 == true ? 1 : 0), new wf2((Object) cVar5, (Object) ox1Var, (byte) 21));
                    break;
                }
            case 18:
                c cVar6 = (c) this.b;
                jwc jwcVar = (jwc) this.c;
                s45 s45Var = (s45) this.d;
                v45 v45Var3 = (v45) obj;
                String str12 = (String) obj2;
                int i4 = cVar6.a;
                if (v45Var3 == null) {
                    c.m("disable backup: no current phrase ".concat(str12 == null ? "NULL_ERROR" : str12));
                    if (str12 == null) {
                        str12 = "NULL_ERROR";
                    }
                    jwcVar.a(str12);
                    break;
                } else {
                    c.P("disable backup: ready!");
                    if (cVar6.b == null) {
                        c.m("disable backup: no engine");
                        jwcVar.a("NULL_ENGINE");
                        break;
                    } else {
                        String x2 = cVar6.x();
                        byte[] D = cVar6.D();
                        if (TextUtils.isEmpty(x2)) {
                            c.m("disable backup: empty address");
                            jwcVar.a("NULL_ADDRESS");
                            break;
                        } else if (D == null || D.length <= 0) {
                            c.m("disable backup: no public key");
                            jwcVar.a("NULL_PUBLIC_KEY");
                            break;
                        } else {
                            try {
                                v45 b4 = s45Var.b.b();
                                b G = cVar6.G();
                                TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                                wallettransaction2.key_change = true;
                                wallettransaction2.incoming = false;
                                wallettransaction2.pending = true;
                                wallettransaction2.comment = null;
                                wallettransaction2.comment_encrypted = false;
                                wallettransaction2.date = ConnectionsManager.getInstance(i4).getCurrentTime();
                                wallettransaction2.amount = 0L;
                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress = new TL_wallet.walletTransactionPeerAddress();
                                wallettransactionpeeraddress.address = x2;
                                wallettransaction2.peer = wallettransactionpeeraddress;
                                bp1 bp1Var = new bp1(cVar6, b4, wallettransaction2, G, (byte) 23);
                                TL_wallet.sendTransfer sendtransfer = s45Var.a;
                                wallettransaction2.gasless = sendtransfer.data_gasless != null;
                                wallettransaction2.random_id = sendtransfer.random_id;
                                wallettransaction2.gaslessMessageBodyHash = sendtransfer.gaslessMessageBodyHash;
                                wallettransaction2.normalMessageBodyHash = sendtransfer.normalMessageBodyHash;
                                cVar6.p.add(0, wallettransaction2);
                                G.k();
                                G.i();
                                cVar6.a0();
                                jwcVar.a(null);
                                c.P("disable backup: prepared sendTransfer, sending");
                                ConnectionsManager.getInstance(i4).sendRequestTyped(s45Var.a, new lc(objArr3 == true ? 1 : 0), new pn1(cVar6, bp1Var, s45Var, b4, wallettransaction2, (byte) 3));
                                break;
                            } catch (IllegalStateException unused) {
                                jwcVar.a("CANCELLED");
                                return;
                            }
                        }
                    }
                }
                break;
            case 19:
                hm.c3(new my4(this.b, obj, this.c, this.d, obj2, (byte) 1));
                break;
            case 20:
                s65 s65Var = (s65) this.b;
                p65 p65Var = (p65) this.c;
                i45 i45Var = (i45) this.d;
                TLRPC.Bool bool3 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                s65Var.getClass();
                Arrays.fill(p65Var.b, (byte) 0);
                i45Var.a((tL_error6 == null && (bool3 instanceof TLRPC.TL_boolTrue)) ? null : s65.z(tL_error6, "submitConnectResult"));
                if (s65Var.e < 0) {
                    s65Var.e = s65Var.f.sendRequestTyped(new TL_wallet.tonConnectGetSessions(), new lc(objArr4 == true ? 1 : 0), new iv4(s65Var, b2));
                    break;
                }
                break;
            case 21:
                s65 s65Var2 = (s65) this.b;
                o65 o65Var = (o65) this.c;
                m82 m82Var = (m82) this.d;
                TL_wallet.walletTransaction wallettransaction3 = (TL_wallet.walletTransaction) obj;
                Object obj3 = (String) obj2;
                s65Var2.getClass();
                o65Var.p = (o65Var.n || s65Var2.i(o65Var) || !s65Var2.A(o65Var) || wallettransaction3 == null || !wallettransaction3.traceSucceeded || wallettransaction3.traceIncomplete) ? false : true;
                m82Var.a(wallettransaction3, obj3);
                break;
            case 22:
                boolean[] zArr2 = (boolean[]) this.b;
                kf7 kf7Var = (kf7) this.c;
                vs7 vs7Var = (vs7) this.d;
                TL_wallet.walletTransaction wallettransaction4 = (TL_wallet.walletTransaction) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    hm.r(kf7Var);
                    if (wallettransaction4 != null) {
                        long j6 = wallettransaction4.fee;
                        if (j6 > 0) {
                            j = j6;
                            vs7Var.a(Long.valueOf(j));
                            break;
                        }
                    }
                    j = 0;
                    vs7Var.a(Long.valueOf(j));
                }
                break;
            case 23:
                qua quaVar = (qua) this.b;
                kfc kfcVar3 = (kfc) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                TL_stars.StarGiftOnchainSalePayload starGiftOnchainSalePayload = (TL_stars.StarGiftOnchainSalePayload) obj;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                if (quaVar != null) {
                    quaVar.a(Boolean.FALSE);
                }
                if (starGiftOnchainSalePayload instanceof TL_stars.TL_payments_starGiftOnchainSalePayload) {
                    TL_stars.TL_payments_starGiftOnchainSalePayload tL_payments_starGiftOnchainSalePayload = (TL_stars.TL_payments_starGiftOnchainSalePayload) starGiftOnchainSalePayload;
                    if (!TextUtils.isEmpty(tL_payments_starGiftOnchainSalePayload.nft_address)) {
                        long j7 = tL_payments_starGiftOnchainSalePayload.amount;
                        if (j7 > 0 && (bArr = tL_payments_starGiftOnchainSalePayload.payload) != null && bArr.length > 0 && !tL_payments_starGiftOnchainSalePayload.gasless_available) {
                            t45Var = new t45(tL_payments_starGiftOnchainSalePayload.nft_address, j7, bArr, null, 3);
                            if (t45Var != null) {
                                if (tL_error7 == null) {
                                    tL_error7 = new TLRPC.TL_error();
                                    tL_error7.text = "WALLET_UNSUPPORTED_SEND_MODE";
                                }
                                kfcVar3.a(null, tL_error7);
                                break;
                            } else {
                                t45Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                                t45Var.i = tL_starGiftUnique;
                                t45Var.j = true;
                                kfcVar3.a(t45Var, null);
                                break;
                            }
                        }
                    }
                }
                t45Var = null;
                if (t45Var != null) {
                }
                break;
            case 24:
                my0 my0Var = (my0) this.b;
                TL_account.Passkey passkey = (TL_account.Passkey) this.c;
                String str13 = (String) this.d;
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                if (passkeys != null) {
                    my0Var.dismiss();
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
                        hm.d3(new vn7(passkeysActivity, passkey, (byte) 19), 150L);
                        break;
                    }
                } else if (tL_error8 != null) {
                    new d41(my0Var.F, my0Var.J0).f0(str13, false);
                    break;
                }
                break;
            case 25:
                gg9 gg9Var = (gg9) this.b;
                l11 l11Var4 = (l11) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.d;
                l11Var4.b();
                if (((Boolean) obj).booleanValue()) {
                    p72 p72Var = gg9Var.a2;
                    if (p72Var != null) {
                        p72Var.a(tL_starGiftUnique2);
                    }
                    gg9Var.dismiss();
                    break;
                }
                break;
            case 26:
                sxa sxaVar = (sxa) this.b;
                ei5[] ei5VarArr2 = (ei5[]) this.c;
                FrameLayout frameLayout3 = (FrameLayout) this.d;
                View view2 = (View) obj;
                CharSequence charSequence2 = (CharSequence) obj2;
                ei5 ei5Var3 = ei5VarArr2[0];
                if (ei5Var3 != null) {
                    ei5Var3.f(true);
                }
                SpannableStringBuilder R22 = hm.R2(charSequence2);
                float x3 = ((View) ((View) view2.getParent()).getParent()).getX() + ((View) view2.getParent()).getX() + view2.getX();
                float y2 = ((View) ((View) view2.getParent()).getParent()).getY() + ((View) view2.getParent()).getY() + view2.getY();
                if (view2 instanceof y51) {
                    Layout layout2 = ((y51) view2).getLayout();
                    CharSequence text2 = layout2.getText();
                    if (text2 instanceof Spanned) {
                        Spanned spanned2 = (Spanned) text2;
                        z51[] z51VarArr2 = (z51[]) spanned2.getSpans(0, text2.length(), z51.class);
                        if (z51VarArr2.length > 0 && (z51Var2 = z51VarArr2[0]) != null) {
                            x3 += layout2.getPrimaryHorizontal(spanned2.getSpanStart(z51Var2)) + (z51VarArr2[0].a() / 2);
                            y2 += layout2.getLineTop(layout2.getLineForOffset(r4));
                        }
                    }
                }
                ei5 ei5Var4 = new ei5(sxaVar.getContext(), 3);
                ei5VarArr2[0] = ei5Var4;
                ei5Var4.q(true);
                ei5Var4.n(11.0f, 8.0f, 11.0f, 7.0f);
                ei5Var4.r(10.0f);
                ei5Var4.u(R22);
                ei5Var4.r0 = new uh(ei5Var4, (byte) 9);
                ei5Var4.setTranslationY((-hm.L(100.0f)) + y2);
                ei5Var4.h = hm.L(300.0f);
                ei5Var4.setPadding(hm.L(4.0f), hm.L(4.0f), hm.L(4.0f), hm.L(4.0f));
                ei5Var4.p(0.0f, x3 - hm.L(4.0f));
                frameLayout3.addView(ei5Var4, dve.e(-1, 100, 55));
                ei5Var4.w();
                break;
            case 27:
                ksc kscVar = (ksc) this.b;
                c cVar7 = (c) this.c;
                ConnectionsManager connectionsManager = (ConnectionsManager) this.d;
                Vector vector = (Vector) obj;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) obj2;
                if (vector == null) {
                    if (tL_error9 == null || (str2 = tL_error9.text) == null) {
                        str2 = "NULL_ERROR";
                    }
                    kscVar.a(str2);
                    if (tL_error9 != null && (str3 = tL_error9.text) != null) {
                        str = str3;
                    }
                    d41.c0(str);
                    break;
                } else if (vector.objects.size() <= 0) {
                    kscVar.a("NO_PROVIDERS");
                    d41.c0("NO_PROVIDERS");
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
                                kscVar.a("NO_SUITABLE_PROVIDER");
                                d41.c0("NO_SUITABLE_PROVIDER");
                                break;
                            } else {
                                TL_toncenter.createOnrampSession createonrampsession = new TL_toncenter.createOnrampSession();
                                createonrampsession.address = cVar7.x();
                                createonrampsession.crypto_currency = "gram";
                                createonrampsession.base_currency = cVar7.h.g();
                                createonrampsession.provider = onrampproviderinfo.id;
                                connectionsManager.sendRequestTyped(createonrampsession, new lc(objArr5 == true ? 1 : 0), new jbb(kscVar, (byte) 11));
                                break;
                            }
                        }
                    }
                    if (onrampproviderinfo != null) {
                    }
                }
                break;
            default:
                mwc mwcVar = (mwc) this.b;
                ie ieVar4 = (ie) this.c;
                c cVar8 = (c) this.d;
                Long l2 = (Long) obj;
                String str14 = (String) obj2;
                ieVar4.dismiss();
                if (l2 == null) {
                    d41 b0 = d41.b0(mwcVar);
                    if (str14 == null) {
                        str14 = "NULL_ERROR";
                    }
                    b0.f0(str14, false);
                    break;
                } else {
                    Activity parentActivity = mwcVar.getParentActivity();
                    if (parentActivity != null) {
                        ai2 ai2Var = new ai2(1, mwcVar.getResourceProvider(), parentActivity);
                        int i6 = brb.i6;
                        hg0 f0 = brb.f0(mwcVar.getThemedColor(i6), 7, hm.L(12.0f));
                        wrb M = asb.M(i6);
                        wqb resourceProvider = mwcVar.getResourceProvider();
                        ai2Var.setBackground(f0);
                        asb.j(ai2Var, f0, null, M, resourceProvider);
                        ai2Var.e(nd6.M0(2131742568, null), "", false, false, false);
                        ai2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ai2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (nd6.a0 ? 5 : 3) | 16;
                        ai2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        ai2Var.setPadding(nd6.a0 ? hm.L(4.0f) : 0, hm.L(12.0f), nd6.a0 ? 0 : hm.L(4.0f), hm.L(12.0f));
                        TextView textView = new TextView(parentActivity);
                        textView.setTextSize(1, 14.0f);
                        asb.X(textView, brb.j5, mwcVar.getResourceProvider());
                        textView.setGravity(17);
                        int L = hm.L(10.0f);
                        int i7 = brb.a7;
                        ShapeDrawable b02 = brb.b0(L, mwcVar.getThemedColor(i7));
                        wrb M2 = asb.M(i7);
                        wqb resourceProvider2 = mwcVar.getResourceProvider();
                        textView.setBackground(b02);
                        asb.j(textView, b02, M2, null, resourceProvider2);
                        textView.setPadding(hm.L(16.0f), hm.L(12.0f), hm.L(16.0f), hm.L(12.0f));
                        textView.setText(l2.longValue() > 0 ? nd6.V(null, null, 2131742566, c.r(l2.longValue(), false), cVar8.q(l2.longValue(), true)) : nd6.M0(2131742567, null));
                        textView.setVisibility(8);
                        ai2Var.setOnClickListener(new jmb(ai2Var, textView, b));
                        LinearLayout m = ht2.m(parentActivity, 1);
                        m.addView(ai2Var, dve.t(-1, -2, 83, 8, 0, 8, 0));
                        m.addView(textView, dve.k(16.0f, 8.0f, 16.0f, 16.0f, -1, -2));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, mwcVar.getResourceProvider(), parentActivity);
                        alertDialog$Builder.a.S = nd6.M0(2131742750, null);
                        String M0 = nd6.M0(2131742751, null);
                        ie ieVar5 = alertDialog$Builder.a;
                        ieVar5.U = M0;
                        ieVar5.H = (byte) 6;
                        alertDialog$Builder.n(m);
                        alertDialog$Builder.a.a = hm.L(312.0f);
                        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                        alertDialog$Builder.j(nd6.M0(2131742755, null), new ou((Object) mwcVar, (Object) ai2Var, (Object) cVar8, (Object) l2, (byte) 27));
                        ie ieVar6 = alertDialog$Builder.a;
                        mwcVar.showDialog(ieVar6);
                        TextView textView2 = (TextView) ieVar6.c(-1);
                        if (textView2 != null) {
                            asb.X(textView2, brb.q7, ieVar6.j1);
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
}
