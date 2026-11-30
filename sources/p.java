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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p implements zec {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ p(go7 go7Var, String str, oe7 oe7Var, Activity activity) {
        this.a = (byte) 22;
        this.b = go7Var;
        this.c = str;
        this.d = oe7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0ba8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0254  */
    @Override // zec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        String str;
        e S;
        a51 a51Var;
        long j;
        x35 x35Var;
        byte[] bArr;
        a51 a51Var2;
        String str2;
        String str3;
        byte b = 7;
        byte b2 = 19;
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
                m01 m01Var = (m01) this.c;
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) this.d;
                m01Var.c(false);
                ic Q1 = ce7.s1(b1Var.a).Q1();
                Q1.b.remove(tL_aiComposeTone);
                Q1.d();
                Q1.c();
                b1Var.w1();
                break;
            case 1:
                f0 f0Var = (f0) this.b;
                kqb kqbVar = (kqb) this.c;
                TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                f0Var.a2.setLoading(false);
                if (tL_error != null) {
                    boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(tL_error.text);
                    FrameLayout frameLayout = f0Var.Z1;
                    if (equalsIgnoreCase) {
                        b1.s1(new e31(frameLayout, kqbVar), f0Var.a);
                        break;
                    } else {
                        km8.u(frameLayout, kqbVar, tL_error, false);
                        break;
                    }
                } else {
                    ic Q12 = ce7.s1(f0Var.a).Q1();
                    ArrayList arrayList = Q12.b;
                    if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                        long j2 = ((TL_aicompose.TL_aiComposeTone) aiComposeTone).id;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if ((arrayList.get(i2) instanceof TL_aicompose.TL_aiComposeTone) && ((TL_aicompose.TL_aiComposeTone) arrayList.get(i2)).id == j2) {
                                f0Var.dismiss();
                                S = LaunchActivity.S();
                                if (S == null) {
                                    e31.b0(S).p(aiComposeTone.emoji_id, sc6.M0(2131754955, null), sc6.a0(null, null, 2131754956, aiComposeTone.title)).j();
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
                m01 m01Var2 = (m01) this.c;
                hd hdVar = (hd) this.d;
                m01Var2.c(false);
                hdVar.dismiss();
                s0Var.dismiss();
                ic Q13 = ce7.s1(s0Var.a).Q1();
                Q13.b.remove(s0Var.e2);
                Q13.d();
                Q13.c();
                break;
            case 3:
                ez ezVar = (ez) this.b;
                jh5[] jh5VarArr = (jh5[]) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                View view = (View) obj;
                CharSequence charSequence = (CharSequence) obj2;
                jh5 jh5Var = jh5VarArr[0];
                if (jh5Var != null) {
                    jh5Var.f(true);
                }
                SpannableStringBuilder S2 = gl.S2(charSequence);
                float x = ((View) ((View) view.getParent()).getParent()).getX() + ((View) view.getParent()).getX() + view.getX();
                float y = ((View) ((View) view.getParent()).getParent()).getY() + ((View) view.getParent()).getY() + view.getY();
                if (view instanceof z41) {
                    Layout layout = ((z41) view).getLayout();
                    CharSequence text = layout.getText();
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        a51[] a51VarArr = (a51[]) spanned.getSpans(0, text.length(), a51.class);
                        if (a51VarArr.length > 0 && (a51Var = a51VarArr[0]) != null) {
                            x += layout.getPrimaryHorizontal(spanned.getSpanStart(a51Var)) + (a51VarArr[0].a() / 2);
                            y += layout.getLineTop(layout.getLineForOffset(r13));
                        }
                    }
                }
                jh5 jh5Var2 = new jh5(ezVar.getContext(), 3);
                jh5VarArr[0] = jh5Var2;
                jh5Var2.q(true);
                jh5Var2.n(11.0f, 8.0f, 11.0f, 7.0f);
                jh5Var2.r(10.0f);
                jh5Var2.u(S2);
                jh5Var2.r0 = new tg(jh5Var2, r2 ? (byte) 1 : (byte) 0);
                jh5Var2.setTranslationY((-gl.M(100.0f)) + y);
                jh5Var2.h = gl.M(300.0f);
                jh5Var2.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
                jh5Var2.p(0.0f, x - gl.M(4.0f));
                frameLayout2.addView(jh5Var2, que.e(-1, 100, 55));
                jh5Var2.w();
                break;
            case 4:
                rv0 rv0Var = (rv0) this.b;
                pv0 pv0Var = (pv0) this.c;
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.d;
                String str4 = (String) obj;
                ArrayList arrayList2 = (ArrayList) obj2;
                if (TextUtils.isEmpty(str4)) {
                    rv0Var.u(pv0Var, "prepared_message_sent", null);
                    uu0 uu0Var = rv0Var.c;
                    if (uu0Var != null) {
                        uu0Var.c();
                    }
                    gl.e3(new z20(botWebViewContainer$BotWebViewProxy, arrayList2, b2), 500L);
                    break;
                } else {
                    rv0Var.u(pv0Var, "prepared_message_failed", rv0.x(str4, "error"));
                    break;
                }
            case 5:
                float[] fArr = (float[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                va7 va7Var = (va7) this.d;
                fArr[0] = ((Float) obj).floatValue();
                zArr[0] = ((Boolean) obj2).booleanValue();
                gl.r(va7Var);
                gl.d3(va7Var);
                break;
            case 6:
                cv1 cv1Var = (cv1) this.b;
                TL_account.getWebPagePreview getwebpagepreview = (TL_account.getWebPagePreview) this.c;
                rn1 rn1Var = (rn1) this.d;
                Boolean bool = (Boolean) obj;
                TLRPC.WebPage webPage = (TLRPC.WebPage) obj2;
                cv1Var.getClass();
                if (bool.booleanValue() && !(webPage instanceof TLRPC.TL_webPagePending)) {
                    Iterator it = cv1Var.cc.keySet().iterator();
                    while (it.hasNext() && cv1Var.cc.size() > 5) {
                        it.next();
                        it.remove();
                    }
                    cv1Var.cc.put(getwebpagepreview.message, webPage);
                }
                rn1Var.a(bool, webPage);
                break;
            case 7:
                ((ConnectionsManager) this.b).lambda$sendRequestTypedAndProcessUpdates$5((Executor) this.c, (zec) this.d, (TLRPC.Updates) obj, (TLRPC.TL_error) obj2);
                break;
            case 8:
                final dk3 dk3Var = (dk3) this.b;
                ii1 ii1Var = (ii1) this.c;
                hd hdVar2 = (hd) this.d;
                e eVar = (e) obj;
                final Long l = (Long) obj2;
                ku0 ku0Var = new ku0((Object) dk3Var, (Object) l, (Object) ii1Var, (Object) eVar, (byte) 7);
                ft ftVar = new ft(dk3Var, hdVar2, l, (byte) 14);
                final Object[] objArr6 = objArr == true ? 1 : 0;
                gfc gfcVar = new gfc() { // from class: sh3
                    @Override // gfc
                    public final void a(Object obj3) {
                        byte b3 = objArr6;
                        Long l2 = l;
                        switch (b3) {
                            case 0:
                                Runnable runnable = (Runnable) obj3;
                                dk3 dk3Var2 = dk3Var;
                                if (dk3Var2.H.bot_admin_rights == null) {
                                    runnable.run();
                                    break;
                                } else {
                                    TLRPC.User X1 = dk3Var2.getMessagesController().X1(Long.valueOf(dk3Var2.I));
                                    ce7 messagesController = dk3Var2.getMessagesController();
                                    long longValue = l2.longValue();
                                    TLRPC.RequestPeerType requestPeerType = dk3Var2.H;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                                    Boolean bool2 = requestPeerType.bot_participant;
                                    messagesController.d5(longValue, X1, tL_chatAdminRights, null, false, dk3Var2, bool2 == null || !bool2.booleanValue(), true, null, runnable, new sd(runnable, (byte) 10));
                                    break;
                                }
                            default:
                                Runnable runnable2 = (Runnable) obj3;
                                dk3 dk3Var3 = dk3Var;
                                if (dk3Var3.H.user_admin_rights == null) {
                                    runnable2.run();
                                    break;
                                } else {
                                    dk3Var3.getMessagesController().d5(l2.longValue(), pdc.h(dk3Var3.getAccountInstance().a).f(), yd2.n0(dk3Var3.getMessagesController().M0(l2).admin_rights, dk3Var3.H.user_admin_rights), null, true, dk3Var3, false, true, null, runnable2, new sd(runnable2, (byte) 9));
                                    break;
                                }
                        }
                    }
                };
                final byte b3 = r2 ? (byte) 1 : (byte) 0;
                Utilities.u(0, ku0Var, ftVar, gfcVar, new gfc() { // from class: sh3
                    @Override // gfc
                    public final void a(Object obj3) {
                        byte b32 = b3;
                        Long l2 = l;
                        switch (b32) {
                            case 0:
                                Runnable runnable = (Runnable) obj3;
                                dk3 dk3Var2 = dk3Var;
                                if (dk3Var2.H.bot_admin_rights == null) {
                                    runnable.run();
                                    break;
                                } else {
                                    TLRPC.User X1 = dk3Var2.getMessagesController().X1(Long.valueOf(dk3Var2.I));
                                    ce7 messagesController = dk3Var2.getMessagesController();
                                    long longValue = l2.longValue();
                                    TLRPC.RequestPeerType requestPeerType = dk3Var2.H;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                                    Boolean bool2 = requestPeerType.bot_participant;
                                    messagesController.d5(longValue, X1, tL_chatAdminRights, null, false, dk3Var2, bool2 == null || !bool2.booleanValue(), true, null, runnable, new sd(runnable, (byte) 10));
                                    break;
                                }
                            default:
                                Runnable runnable2 = (Runnable) obj3;
                                dk3 dk3Var3 = dk3Var;
                                if (dk3Var3.H.user_admin_rights == null) {
                                    runnable2.run();
                                    break;
                                } else {
                                    dk3Var3.getMessagesController().d5(l2.longValue(), pdc.h(dk3Var3.getAccountInstance().a).f(), yd2.n0(dk3Var3.getMessagesController().M0(l2).admin_rights, dk3Var3.H.user_admin_rights), null, true, dk3Var3, false, true, null, runnable2, new sd(runnable2, (byte) 9));
                                    break;
                                }
                        }
                    }
                }, new hu0(dk3Var, hdVar2, l, ii1Var, eVar, (byte) 5));
                break;
            case 9:
                lw4 lw4Var = (lw4) this.b;
                gfc gfcVar2 = (gfc) this.c;
                iw4 iw4Var = (iw4) this.d;
                TL_payments.TL_StarGiftAuctionAcquiredGifts tL_StarGiftAuctionAcquiredGifts = (TL_payments.TL_StarGiftAuctionAcquiredGifts) obj;
                if (tL_StarGiftAuctionAcquiredGifts == null) {
                    gfcVar2.a(null);
                    break;
                } else {
                    lw4Var.getMessagesController().j4(tL_StarGiftAuctionAcquiredGifts.users, false);
                    lw4Var.getMessagesController().c4(tL_StarGiftAuctionAcquiredGifts.chats, false);
                    ArrayList<TL_stars.TL_StarGiftAuctionAcquiredGift> arrayList3 = tL_StarGiftAuctionAcquiredGifts.gifts;
                    iw4Var.g = arrayList3;
                    gfcVar2.a(arrayList3);
                    break;
                }
            case 10:
                lw4 lw4Var2 = (lw4) this.b;
                iw4 iw4Var2 = (iw4) this.c;
                jy jyVar = (jy) this.d;
                TLRPC.payments_PaymentResult payments_paymentresult = (TLRPC.payments_PaymentResult) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                iw4Var2.f = false;
                if (payments_paymentresult instanceof TLRPC.TL_payments_paymentResult) {
                    Utilities.d.c(new ef2(lw4Var2, (TLRPC.TL_payments_paymentResult) payments_paymentresult, (byte) 4));
                    jyVar.a(Boolean.TRUE, null);
                    break;
                } else {
                    Boolean bool2 = Boolean.FALSE;
                    if (tL_error2 != null) {
                        jyVar.a(bool2, tL_error2.text);
                        break;
                    } else {
                        jyVar.a(bool2, null);
                        break;
                    }
                }
            case 11:
                lx4 lx4Var = (lx4) this.b;
                m01 m01Var3 = (m01) this.c;
                hd hdVar3 = (hd) this.d;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates != null && tL_error3 == null) {
                    ce7.s1(lx4Var.a).Y3(updates, false);
                }
                gl.d3(new tb7((Object) lx4Var, (Object) m01Var3, (Object) hdVar3, (Object) updates, (Object) tL_error3, (byte) 29));
                break;
            case 12:
                c cVar = (c) this.b;
                String str5 = (String) this.c;
                zec zecVar = (zec) this.d;
                TL_wallet.userAddresses useraddresses = (TL_wallet.userAddresses) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                int i3 = cVar.a;
                if (useraddresses == null || useraddresses.addresses.size() <= 0) {
                    cVar.l0(new ft(cVar, zecVar, str5, (byte) 18), str5);
                    break;
                } else {
                    ce7.s1(i3).j4(useraddresses.users, false);
                    rg7.a0(i3).n1(useraddresses.users, null, true, true);
                    TL_wallet.walletUserAddress walletuseraddress = useraddresses.addresses.get(0);
                    long j3 = walletuseraddress.user_id;
                    if (j3 != 0) {
                        cVar.O.put(Long.valueOf(j3), walletuseraddress);
                    }
                    cVar.P.put(walletuseraddress.address, walletuseraddress);
                    zecVar.a(walletuseraddress, tL_error4 != null ? tL_error4.text : null);
                    break;
                }
                break;
            case 13:
                c cVar2 = (c) this.b;
                zec zecVar2 = (zec) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                TL_wallet.userAddresses useraddresses2 = (TL_wallet.userAddresses) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (useraddresses2 == null || useraddresses2.addresses.size() <= 0) {
                    zecVar2.a(null, tL_error5 == null ? null : tL_error5.text);
                    break;
                } else {
                    ce7.s1(cVar2.a).j4(useraddresses2.users, false);
                    TL_wallet.walletUserAddress walletuseraddress2 = useraddresses2.addresses.get(0);
                    long j4 = walletuseraddress2.user_id;
                    if (j4 != 0) {
                        long j5 = user.id;
                        if (j4 == j5) {
                            cVar2.O.put(Long.valueOf(j5), walletuseraddress2);
                            cVar2.P.put(walletuseraddress2.address, walletuseraddress2);
                            zecVar2.a(walletuseraddress2, null);
                            break;
                        }
                    }
                    zecVar2.a(null, tL_error5 == null ? null : tL_error5.text);
                    break;
                }
                break;
            case 14:
                c cVar3 = (c) this.b;
                gfc gfcVar3 = (gfc) this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) this.d;
                z35 z35Var = (z35) obj;
                String str6 = (String) obj2;
                if (str6 == null) {
                    if (z35Var != null) {
                        h45 h45Var = cVar3.c;
                        if (h45Var == null) {
                            gfcVar3.a("STORAGE_NULL");
                            break;
                        } else if (TextUtils.equals(h45Var.c, tL_walletState.address)) {
                            cVar3.c.q(pdc.h(cVar3.a).e(), tL_walletState.public_key, z35Var, new ux1((Object) z35Var.b(), (Object) gfcVar3, (byte) 25));
                            break;
                        } else {
                            gfcVar3.a("STORAGE_CHANGED");
                            break;
                        }
                    } else {
                        str6 = "LOCAL_STORAGE_ERROR";
                    }
                }
                gfcVar3.a(str6);
                break;
            case 15:
                c cVar4 = (c) this.b;
                uu7 uu7Var = (uu7) this.c;
                String str7 = (String) this.d;
                TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                if (wallettransactions != null && !wallettransactions.transactions.isEmpty()) {
                    TL_wallet.walletTransaction wallettransaction = wallettransactions.transactions.get(0);
                    cVar4.N.put(str7, wallettransaction);
                    uu7Var.a(wallettransaction);
                    break;
                } else {
                    uu7Var.a(null);
                    break;
                }
                break;
            case 16:
                nu0 nu0Var = (nu0) this.b;
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                z35 z35Var2 = (z35) obj;
                String str10 = (String) obj2;
                if (z35Var2 == null) {
                    c.m("decrypting transaction comment, failed to get secret phrase");
                    if (str10 == null) {
                        str10 = "NULL_ERROR";
                    }
                    nu0Var.a(null, str10);
                    break;
                } else {
                    try {
                        nu0Var.a(WalletEngine2.decryptComment(z35Var2, str8, str9), null);
                        break;
                    } catch (Exception e) {
                        c.n("failed to decrypt comment", e);
                        nu0Var.a(null, e.getMessage() != null ? e.getMessage() : "NULL_ERROR");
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
                    ConnectionsManager.getInstance(cVar5.a).sendRequestTyped(enablebackup, new hc(objArr2 == true ? 1 : 0), new ze2(cVar5, ux1Var, b2));
                    break;
                }
            case 18:
                c cVar6 = (c) this.b;
                zvc zvcVar = (zvc) this.c;
                w35 w35Var = (w35) this.d;
                z35 z35Var3 = (z35) obj;
                String str12 = (String) obj2;
                int i4 = cVar6.a;
                if (z35Var3 == null) {
                    c.m("disable backup: no current phrase ".concat(str12 == null ? "NULL_ERROR" : str12));
                    if (str12 == null) {
                        str12 = "NULL_ERROR";
                    }
                    zvcVar.a(str12);
                    break;
                } else {
                    c.P("disable backup: ready!");
                    if (cVar6.b == null) {
                        c.m("disable backup: no engine");
                        zvcVar.a("NULL_ENGINE");
                        break;
                    } else {
                        String x2 = cVar6.x();
                        byte[] D = cVar6.D();
                        if (TextUtils.isEmpty(x2)) {
                            c.m("disable backup: empty address");
                            zvcVar.a("NULL_ADDRESS");
                            break;
                        } else if (D == null || D.length <= 0) {
                            c.m("disable backup: no public key");
                            zvcVar.a("NULL_PUBLIC_KEY");
                            break;
                        } else {
                            try {
                                z35 b4 = w35Var.b.b();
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
                                co1 co1Var = new co1(cVar6, b4, wallettransaction2, G, (byte) 23);
                                TL_wallet.sendTransfer sendtransfer = w35Var.a;
                                wallettransaction2.gasless = sendtransfer.data_gasless != null;
                                wallettransaction2.random_id = sendtransfer.random_id;
                                wallettransaction2.gaslessMessageBodyHash = sendtransfer.gaslessMessageBodyHash;
                                wallettransaction2.normalMessageBodyHash = sendtransfer.normalMessageBodyHash;
                                cVar6.p.add(0, wallettransaction2);
                                G.k();
                                G.i();
                                cVar6.a0();
                                zvcVar.a(null);
                                c.P("disable backup: prepared sendTransfer, sending");
                                ConnectionsManager.getInstance(i4).sendRequestTyped(w35Var.a, new hc(objArr3 == true ? 1 : 0), new rm1(cVar6, co1Var, w35Var, b4, wallettransaction2, (byte) 3));
                                break;
                            } catch (IllegalStateException unused) {
                                zvcVar.a("CANCELLED");
                                return;
                            }
                        }
                    }
                }
                break;
            case 19:
                gl.d3(new qx4(this.b, obj, this.c, this.d, obj2, (byte) 1));
                break;
            case 20:
                x55 x55Var = (x55) this.b;
                u55 u55Var = (u55) this.c;
                s45 s45Var = (s45) this.d;
                TLRPC.Bool bool3 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                x55Var.getClass();
                Arrays.fill(u55Var.b, (byte) 0);
                s45Var.a((tL_error6 == null && (bool3 instanceof TLRPC.TL_boolTrue)) ? null : x55.z(tL_error6, "submitConnectResult"));
                if (x55Var.e < 0) {
                    x55Var.e = x55Var.f.sendRequestTyped(new TL_wallet.tonConnectGetSessions(), new hc(objArr4 == true ? 1 : 0), new vu4(x55Var, b));
                    break;
                }
                break;
            case 21:
                x55 x55Var2 = (x55) this.b;
                t55 t55Var = (t55) this.c;
                p72 p72Var = (p72) this.d;
                TL_wallet.walletTransaction wallettransaction3 = (TL_wallet.walletTransaction) obj;
                Object obj3 = (String) obj2;
                x55Var2.getClass();
                t55Var.p = (t55Var.n || x55Var2.i(t55Var) || !x55Var2.A(t55Var) || wallettransaction3 == null || !wallettransaction3.traceSucceeded || wallettransaction3.traceIncomplete) ? false : true;
                p72Var.a(wallettransaction3, obj3);
                break;
            case 22:
                go7 go7Var = (go7) this.b;
                String str13 = (String) this.c;
                oe7 oe7Var = (oe7) this.d;
                Boolean bool4 = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool4.booleanValue()) {
                        go7Var.a().m(str13, false);
                    }
                    oe7Var.run();
                    n01.p(str13);
                    break;
                }
                break;
            case 23:
                boolean[] zArr2 = (boolean[]) this.b;
                oe7 oe7Var2 = (oe7) this.c;
                ks7 ks7Var = (ks7) this.d;
                TL_wallet.walletTransaction wallettransaction4 = (TL_wallet.walletTransaction) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    gl.r(oe7Var2);
                    if (wallettransaction4 != null) {
                        long j6 = wallettransaction4.fee;
                        if (j6 > 0) {
                            j = j6;
                            ks7Var.a(Long.valueOf(j));
                            break;
                        }
                    }
                    j = 0;
                    ks7Var.a(Long.valueOf(j));
                }
                break;
            case 24:
                hua huaVar = (hua) this.b;
                zec zecVar3 = (zec) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                TL_stars.StarGiftOnchainSalePayload starGiftOnchainSalePayload = (TL_stars.StarGiftOnchainSalePayload) obj;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                if (huaVar != null) {
                    huaVar.a(Boolean.FALSE);
                }
                if (starGiftOnchainSalePayload instanceof TL_stars.TL_payments_starGiftOnchainSalePayload) {
                    TL_stars.TL_payments_starGiftOnchainSalePayload tL_payments_starGiftOnchainSalePayload = (TL_stars.TL_payments_starGiftOnchainSalePayload) starGiftOnchainSalePayload;
                    if (!TextUtils.isEmpty(tL_payments_starGiftOnchainSalePayload.nft_address)) {
                        long j7 = tL_payments_starGiftOnchainSalePayload.amount;
                        if (j7 > 0 && (bArr = tL_payments_starGiftOnchainSalePayload.payload) != null && bArr.length > 0 && !tL_payments_starGiftOnchainSalePayload.gasless_available) {
                            x35Var = new x35(tL_payments_starGiftOnchainSalePayload.nft_address, j7, bArr, null, 3);
                            if (x35Var != null) {
                                if (tL_error7 == null) {
                                    tL_error7 = new TLRPC.TL_error();
                                    tL_error7.text = "WALLET_UNSUPPORTED_SEND_MODE";
                                }
                                zecVar3.a(null, tL_error7);
                                break;
                            } else {
                                x35Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                                x35Var.i = tL_starGiftUnique;
                                x35Var.j = true;
                                zecVar3.a(x35Var, null);
                                break;
                            }
                        }
                    }
                }
                x35Var = null;
                if (x35Var != null) {
                }
                break;
            case 25:
                nx0 nx0Var = (nx0) this.b;
                TL_account.Passkey passkey = (TL_account.Passkey) this.c;
                String str14 = (String) this.d;
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                if (passkeys != null) {
                    nx0Var.dismiss();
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
                        gl.e3(new an7(passkeysActivity, passkey, (byte) 22), 150L);
                        break;
                    }
                } else if (tL_error8 != null) {
                    new e31(nx0Var.F, nx0Var.J0).f0(str14, false);
                    break;
                }
                break;
            case 26:
                wf9 wf9Var = (wf9) this.b;
                m01 m01Var4 = (m01) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.d;
                m01Var4.b();
                if (((Boolean) obj).booleanValue()) {
                    s62 s62Var = wf9Var.a2;
                    if (s62Var != null) {
                        s62Var.a(tL_starGiftUnique2);
                    }
                    wf9Var.dismiss();
                    break;
                }
                break;
            case 27:
                kxa kxaVar = (kxa) this.b;
                jh5[] jh5VarArr2 = (jh5[]) this.c;
                FrameLayout frameLayout3 = (FrameLayout) this.d;
                View view2 = (View) obj;
                CharSequence charSequence2 = (CharSequence) obj2;
                jh5 jh5Var3 = jh5VarArr2[0];
                if (jh5Var3 != null) {
                    jh5Var3.f(true);
                }
                SpannableStringBuilder S22 = gl.S2(charSequence2);
                float x3 = ((View) ((View) view2.getParent()).getParent()).getX() + ((View) view2.getParent()).getX() + view2.getX();
                float y2 = ((View) ((View) view2.getParent()).getParent()).getY() + ((View) view2.getParent()).getY() + view2.getY();
                if (view2 instanceof z41) {
                    Layout layout2 = ((z41) view2).getLayout();
                    CharSequence text2 = layout2.getText();
                    if (text2 instanceof Spanned) {
                        Spanned spanned2 = (Spanned) text2;
                        a51[] a51VarArr2 = (a51[]) spanned2.getSpans(0, text2.length(), a51.class);
                        if (a51VarArr2.length > 0 && (a51Var2 = a51VarArr2[0]) != null) {
                            x3 += layout2.getPrimaryHorizontal(spanned2.getSpanStart(a51Var2)) + (a51VarArr2[0].a() / 2);
                            y2 += layout2.getLineTop(layout2.getLineForOffset(r4));
                        }
                    }
                }
                jh5 jh5Var4 = new jh5(kxaVar.getContext(), 3);
                jh5VarArr2[0] = jh5Var4;
                jh5Var4.q(true);
                jh5Var4.n(11.0f, 8.0f, 11.0f, 7.0f);
                jh5Var4.r(10.0f);
                jh5Var4.u(S22);
                jh5Var4.r0 = new tg(jh5Var4, (byte) 9);
                jh5Var4.setTranslationY((-gl.M(100.0f)) + y2);
                jh5Var4.h = gl.M(300.0f);
                jh5Var4.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
                jh5Var4.p(0.0f, x3 - gl.M(4.0f));
                frameLayout3.addView(jh5Var4, que.e(-1, 100, 55));
                jh5Var4.w();
                break;
            case 28:
                asc ascVar = (asc) this.b;
                c cVar7 = (c) this.c;
                ConnectionsManager connectionsManager = (ConnectionsManager) this.d;
                Vector vector = (Vector) obj;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) obj2;
                if (vector == null) {
                    if (tL_error9 == null || (str2 = tL_error9.text) == null) {
                        str2 = "NULL_ERROR";
                    }
                    ascVar.a(str2);
                    if (tL_error9 != null && (str3 = tL_error9.text) != null) {
                        str = str3;
                    }
                    e31.c0(str);
                    break;
                } else if (vector.objects.size() <= 0) {
                    ascVar.a("NO_PROVIDERS");
                    e31.c0("NO_PROVIDERS");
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
                                ascVar.a("NO_SUITABLE_PROVIDER");
                                e31.c0("NO_SUITABLE_PROVIDER");
                                break;
                            } else {
                                TL_toncenter.createOnrampSession createonrampsession = new TL_toncenter.createOnrampSession();
                                createonrampsession.address = cVar7.x();
                                createonrampsession.crypto_currency = "gram";
                                createonrampsession.base_currency = cVar7.h.g();
                                createonrampsession.provider = onrampproviderinfo.id;
                                connectionsManager.sendRequestTyped(createonrampsession, new hc(objArr5 == true ? 1 : 0), new bbb(ascVar, (byte) 11));
                                break;
                            }
                        }
                    }
                    if (onrampproviderinfo != null) {
                    }
                }
                break;
            default:
                cwc cwcVar = (cwc) this.b;
                hd hdVar4 = (hd) this.c;
                c cVar8 = (c) this.d;
                Long l2 = (Long) obj;
                String str15 = (String) obj2;
                hdVar4.dismiss();
                if (l2 == null) {
                    e31 b0 = e31.b0(cwcVar);
                    if (str15 == null) {
                        str15 = "NULL_ERROR";
                    }
                    b0.f0(str15, false);
                    break;
                } else {
                    Activity parentActivity = cwcVar.getParentActivity();
                    if (parentActivity != null) {
                        bh2 bh2Var = new bh2(1, cwcVar.getResourceProvider(), parentActivity);
                        int i6 = pqb.i6;
                        hf0 f0 = pqb.f0(cwcVar.getThemedColor(i6), 7, gl.M(12.0f));
                        jrb M = nrb.M(i6);
                        kqb resourceProvider = cwcVar.getResourceProvider();
                        bh2Var.setBackground(f0);
                        nrb.j(bh2Var, f0, null, M, resourceProvider);
                        bh2Var.e(sc6.M0(2131742592, null), "", false, false, false);
                        bh2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) bh2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (sc6.a0 ? 5 : 3) | 16;
                        bh2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        bh2Var.setPadding(sc6.a0 ? gl.M(4.0f) : 0, gl.M(12.0f), sc6.a0 ? 0 : gl.M(4.0f), gl.M(12.0f));
                        TextView textView = new TextView(parentActivity);
                        textView.setTextSize(1, 14.0f);
                        nrb.X(textView, pqb.j5, cwcVar.getResourceProvider());
                        textView.setGravity(17);
                        int M2 = gl.M(10.0f);
                        int i7 = pqb.a7;
                        ShapeDrawable b02 = pqb.b0(M2, cwcVar.getThemedColor(i7));
                        jrb M3 = nrb.M(i7);
                        kqb resourceProvider2 = cwcVar.getResourceProvider();
                        textView.setBackground(b02);
                        nrb.j(textView, b02, M3, null, resourceProvider2);
                        textView.setPadding(gl.M(16.0f), gl.M(12.0f), gl.M(16.0f), gl.M(12.0f));
                        textView.setText(l2.longValue() > 0 ? sc6.V(null, null, 2131742590, c.r(l2.longValue(), false), cVar8.q(l2.longValue(), true)) : sc6.M0(2131742591, null));
                        textView.setVisibility(8);
                        bh2Var.setOnClickListener(new slb(bh2Var, textView, b2));
                        LinearLayout m = ks2.m(parentActivity, 1);
                        m.addView(bh2Var, que.t(-1, -2, 83, 8, 0, 8, 0));
                        m.addView(textView, que.k(16.0f, 8.0f, 16.0f, 16.0f, -1, -2));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cwcVar.getResourceProvider(), parentActivity);
                        alertDialog$Builder.a.S = sc6.M0(2131742774, null);
                        String M0 = sc6.M0(2131742775, null);
                        hd hdVar5 = alertDialog$Builder.a;
                        hdVar5.U = M0;
                        hdVar5.H = (byte) 6;
                        alertDialog$Builder.n(m);
                        alertDialog$Builder.a.a = gl.M(312.0f);
                        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                        alertDialog$Builder.j(sc6.M0(2131742779, null), new ot((Object) cwcVar, (Object) bh2Var, (Object) cVar8, (Object) l2, (byte) 27));
                        hd hdVar6 = alertDialog$Builder.a;
                        cwcVar.showDialog(hdVar6);
                        TextView textView2 = (TextView) hdVar6.c(-1);
                        if (textView2 != null) {
                            nrb.X(textView2, pqb.q7, hdVar6.j1);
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

    public /* synthetic */ p(c cVar, nu0 nu0Var, String str, String str2) {
        this.a = (byte) 16;
        this.b = nu0Var;
        this.c = str;
        this.d = str2;
    }
}
