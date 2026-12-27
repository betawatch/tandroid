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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o implements jhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ o(m18 m18Var, String str, rn7 rn7Var, Activity activity) {
        this.a = (byte) 23;
        this.b = m18Var;
        this.c = str;
        this.d = rn7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0976  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0215  */
    @Override // jhe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        e T;
        w71 w71Var;
        long j;
        pe5 pe5Var;
        byte[] bArr;
        w71 w71Var2;
        int i = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        switch (this.a) {
            case 0:
                a1 a1Var = (a1) this.b;
                f31 f31Var = (f31) this.c;
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) this.d;
                f31Var.c(false);
                vd U1 = kq7.w1(a1Var.a).U1();
                U1.b.remove(tL_aiComposeTone);
                U1.d();
                U1.c();
                a1Var.r1();
                break;
            case 1:
                e0 e0Var = (e0) this.b;
                krd krdVar = (krd) this.c;
                TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                e0Var.Z1.setLoading(false);
                if (tL_error != null) {
                    boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(tL_error.text);
                    FrameLayout frameLayout = e0Var.Y1;
                    if (equalsIgnoreCase) {
                        a1.n1(new x51(frameLayout, krdVar), e0Var.a);
                        break;
                    } else {
                        g19.v(frameLayout, krdVar, tL_error, false);
                        break;
                    }
                } else {
                    vd U12 = kq7.w1(e0Var.a).U1();
                    ArrayList arrayList = U12.b;
                    if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                        long j2 = ((TL_aicompose.TL_aiComposeTone) aiComposeTone).id;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if ((arrayList.get(i2) instanceof TL_aicompose.TL_aiComposeTone) && ((TL_aicompose.TL_aiComposeTone) arrayList.get(i2)).id == j2) {
                                e0Var.dismiss();
                                T = LaunchActivity.T();
                                if (T == null) {
                                    x51.b0(T).p(aiComposeTone.emoji_id, qo6.M0(2131754955, null), qo6.a0(null, null, 2131754956, aiComposeTone.title)).j();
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
                f31 f31Var2 = (f31) this.c;
                df dfVar = (df) this.d;
                f31Var2.c(false);
                dfVar.dismiss();
                r0Var.dismiss();
                vd U13 = kq7.w1(r0Var.a).U1();
                U13.b.remove(r0Var.d2);
                U13.d();
                U13.c();
                break;
            case 3:
                t10 t10Var = (t10) this.b;
                ns5[] ns5VarArr = (ns5[]) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                View view = (View) obj;
                CharSequence charSequence = (CharSequence) obj2;
                ns5 ns5Var = ns5VarArr[0];
                if (ns5Var != null) {
                    ns5Var.f(true);
                }
                SpannableStringBuilder W2 = an.W2(charSequence);
                float x = ((View) ((View) view.getParent()).getParent()).getX() + ((View) view.getParent()).getX() + view.getX();
                float y = ((View) ((View) view.getParent()).getParent()).getY() + ((View) view.getParent()).getY() + view.getY();
                if (view instanceof v71) {
                    Layout layout = ((v71) view).getLayout();
                    CharSequence text = layout.getText();
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        w71[] w71VarArr = (w71[]) spanned.getSpans(0, text.length(), w71.class);
                        if (w71VarArr.length > 0 && (w71Var = w71VarArr[0]) != null) {
                            x += layout.getPrimaryHorizontal(spanned.getSpanStart(w71Var)) + (w71VarArr[0].a() / 2);
                            y += layout.getLineTop(layout.getLineForOffset(r10));
                        }
                    }
                }
                ns5 ns5Var2 = new ns5(t10Var.getContext(), 3);
                ns5VarArr[0] = ns5Var2;
                ns5Var2.r(true);
                ns5Var2.o(11.0f, 8.0f, 11.0f, 7.0f);
                ns5Var2.s(10.0f);
                ns5Var2.v(W2);
                ns5Var2.u0 = new oi(ns5Var2, r4 ? (byte) 1 : (byte) 0);
                ns5Var2.setTranslationY((-an.M(100.0f)) + y);
                ns5Var2.h = an.M(300.0f);
                ns5Var2.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
                ns5Var2.q(0.0f, x - an.M(4.0f));
                frameLayout2.addView(ns5Var2, tzg.e(-1, 100, 55));
                ns5Var2.y();
                break;
            case 4:
                hy0 hy0Var = (hy0) this.b;
                ey0 ey0Var = (ey0) this.c;
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.d;
                String str = (String) obj;
                ArrayList arrayList2 = (ArrayList) obj2;
                if (TextUtils.isEmpty(str)) {
                    hy0Var.u(ey0Var, "prepared_message_sent", null);
                    kx0 kx0Var = hy0Var.c;
                    if (kx0Var != null) {
                        kx0Var.c();
                    }
                    an.i3(new y20(botWebViewContainer$BotWebViewProxy, arrayList2, (byte) 22), 500L);
                    break;
                } else {
                    hy0Var.u(ey0Var, "prepared_message_failed", hy0.x(str, "error"));
                    break;
                }
            case 5:
                float[] fArr = (float[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                dm7 dm7Var = (dm7) this.d;
                fArr[0] = ((Float) obj).floatValue();
                zArr[0] = ((Boolean) obj2).booleanValue();
                an.r(dm7Var);
                an.h3(dm7Var);
                break;
            case 6:
                rx1 rx1Var = (rx1) this.b;
                t8d t8dVar = (t8d) this.c;
                hq1 hq1Var = (hq1) this.d;
                Boolean bool = (Boolean) obj;
                TLRPC.WebPage webPage = (TLRPC.WebPage) obj2;
                rx1Var.getClass();
                if (bool.booleanValue() && !(webPage instanceof TLRPC.TL_webPagePending)) {
                    Iterator it = rx1Var.uc.keySet().iterator();
                    while (it.hasNext() && rx1Var.uc.size() > 5) {
                        it.next();
                        it.remove();
                    }
                    rx1Var.uc.put(t8dVar.message, webPage);
                }
                hq1Var.a(bool, webPage);
                break;
            case 7:
                ((ConnectionsManager) this.b).lambda$sendRequestTypedAndProcessUpdates$4((Executor) this.c, (jhe) this.d, (TLRPC.Updates) obj, (TLRPC.TL_error) obj2);
                break;
            case 8:
                final zp3 zp3Var = (zp3) this.b;
                fl1 fl1Var = (fl1) this.c;
                df dfVar2 = (df) this.d;
                e eVar = (e) obj;
                final Long l = (Long) obj2;
                bx0 bx0Var = new bx0((Object) zp3Var, (Object) l, (Object) fl1Var, (Object) eVar, (byte) 7);
                vo7 vo7Var = new vo7(zp3Var, dfVar2, l, (byte) 16);
                final Object[] objArr5 = objArr == true ? 1 : 0;
                qhe qheVar = new qhe() { // from class: qn3
                    @Override // qhe
                    public final void a(Object obj3) {
                        byte b = objArr5;
                        Long l2 = l;
                        switch (b) {
                            case 0:
                                Runnable runnable = (Runnable) obj3;
                                zp3 zp3Var2 = zp3Var;
                                if (zp3Var2.K.bot_admin_rights == null) {
                                    runnable.run();
                                    break;
                                } else {
                                    TLRPC.User b2 = zp3Var2.getMessagesController().b2(Long.valueOf(zp3Var2.L));
                                    kq7 messagesController = zp3Var2.getMessagesController();
                                    long longValue = l2.longValue();
                                    TLRPC.RequestPeerType requestPeerType = zp3Var2.K;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                                    Boolean bool2 = requestPeerType.bot_participant;
                                    messagesController.k5(longValue, b2, tL_chatAdminRights, null, false, zp3Var2, bool2 == null || !bool2.booleanValue(), true, null, runnable, new pf(runnable, (byte) 10));
                                    break;
                                }
                            default:
                                Runnable runnable2 = (Runnable) obj3;
                                zp3 zp3Var3 = zp3Var;
                                if (zp3Var3.K.user_admin_rights == null) {
                                    runnable2.run();
                                    break;
                                } else {
                                    zp3Var3.getMessagesController().k5(l2.longValue(), mfe.h(zp3Var3.getAccountInstance().a).f(), uh2.x0(zp3Var3.getMessagesController().O0(l2).admin_rights, zp3Var3.K.user_admin_rights), null, true, zp3Var3, false, true, null, runnable2, new pf(runnable2, (byte) 9));
                                    break;
                                }
                        }
                    }
                };
                final byte b = r4 ? (byte) 1 : (byte) 0;
                Utilities.u(0, bx0Var, vo7Var, qheVar, new qhe() { // from class: qn3
                    @Override // qhe
                    public final void a(Object obj3) {
                        byte b2 = b;
                        Long l2 = l;
                        switch (b2) {
                            case 0:
                                Runnable runnable = (Runnable) obj3;
                                zp3 zp3Var2 = zp3Var;
                                if (zp3Var2.K.bot_admin_rights == null) {
                                    runnable.run();
                                    break;
                                } else {
                                    TLRPC.User b22 = zp3Var2.getMessagesController().b2(Long.valueOf(zp3Var2.L));
                                    kq7 messagesController = zp3Var2.getMessagesController();
                                    long longValue = l2.longValue();
                                    TLRPC.RequestPeerType requestPeerType = zp3Var2.K;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                                    Boolean bool2 = requestPeerType.bot_participant;
                                    messagesController.k5(longValue, b22, tL_chatAdminRights, null, false, zp3Var2, bool2 == null || !bool2.booleanValue(), true, null, runnable, new pf(runnable, (byte) 10));
                                    break;
                                }
                            default:
                                Runnable runnable2 = (Runnable) obj3;
                                zp3 zp3Var3 = zp3Var;
                                if (zp3Var3.K.user_admin_rights == null) {
                                    runnable2.run();
                                    break;
                                } else {
                                    zp3Var3.getMessagesController().k5(l2.longValue(), mfe.h(zp3Var3.getAccountInstance().a).f(), uh2.x0(zp3Var3.getMessagesController().O0(l2).admin_rights, zp3Var3.K.user_admin_rights), null, true, zp3Var3, false, true, null, runnable2, new pf(runnable2, (byte) 9));
                                    break;
                                }
                        }
                    }
                }, new yw0(zp3Var, dfVar2, l, fl1Var, eVar, (byte) 5));
                break;
            case 9:
                h55 h55Var = (h55) this.b;
                qhe qheVar2 = (qhe) this.c;
                e55 e55Var = (e55) this.d;
                moc mocVar = (moc) obj;
                if (mocVar == null) {
                    qheVar2.a(null);
                    break;
                } else {
                    h55Var.getMessagesController().q4(mocVar.users, false);
                    h55Var.getMessagesController().j4(mocVar.chats, false);
                    ArrayList<TL_stars.TL_StarGiftAuctionAcquiredGift> arrayList3 = mocVar.gifts;
                    e55Var.g = arrayList3;
                    qheVar2.a(arrayList3);
                    break;
                }
            case 10:
                h55 h55Var2 = (h55) this.b;
                e55 e55Var2 = (e55) this.c;
                y00 y00Var = (y00) this.d;
                goc gocVar = (goc) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                e55Var2.f = false;
                if (gocVar instanceof hoc) {
                    Utilities.d.b(new aj2(h55Var2, (hoc) gocVar, (byte) 4));
                    y00Var.a(Boolean.TRUE, null);
                    break;
                } else {
                    Boolean bool2 = Boolean.FALSE;
                    if (tL_error2 != null) {
                        y00Var.a(bool2, tL_error2.text);
                        break;
                    } else {
                        y00Var.a(bool2, null);
                        break;
                    }
                }
            case 11:
                o75 o75Var = (o75) this.b;
                f31 f31Var3 = (f31) this.c;
                df dfVar3 = (df) this.d;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates != null && tL_error3 == null) {
                    kq7.w1(o75Var.a).f4(updates, false);
                }
                an.h3(new j75((Object) o75Var, (Object) f31Var3, (Object) dfVar3, (Object) updates, (Object) tL_error3, (byte) 0));
                break;
            case 12:
                c cVar = (c) this.b;
                String str2 = (String) this.c;
                jhe jheVar = (jhe) this.d;
                drc drcVar = (drc) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                int i3 = cVar.a;
                if (drcVar == null || drcVar.addresses.size() <= 0) {
                    cVar.r0(new vo7(cVar, jheVar, str2, (byte) 20), str2);
                    break;
                } else {
                    kq7.w1(i3).q4(drcVar.users, false);
                    at7.b0(i3).r1(drcVar.users, null, true, true);
                    TL_wallet.walletUserAddress walletuseraddress = drcVar.addresses.get(0);
                    long j3 = walletuseraddress.user_id;
                    if (j3 != 0) {
                        cVar.P.put(Long.valueOf(j3), walletuseraddress);
                    }
                    cVar.Q.put(walletuseraddress.address, walletuseraddress);
                    jheVar.a(walletuseraddress, tL_error4 != null ? tL_error4.text : null);
                    break;
                }
                break;
            case 13:
                c cVar2 = (c) this.b;
                jhe jheVar2 = (jhe) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                drc drcVar2 = (drc) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (drcVar2 == null || drcVar2.addresses.size() <= 0) {
                    jheVar2.a(null, tL_error5 == null ? null : tL_error5.text);
                    break;
                } else {
                    kq7.w1(cVar2.a).q4(drcVar2.users, false);
                    TL_wallet.walletUserAddress walletuseraddress2 = drcVar2.addresses.get(0);
                    long j4 = walletuseraddress2.user_id;
                    if (j4 != 0) {
                        long j5 = user.id;
                        if (j4 == j5) {
                            cVar2.P.put(Long.valueOf(j5), walletuseraddress2);
                            cVar2.Q.put(walletuseraddress2.address, walletuseraddress2);
                            jheVar2.a(walletuseraddress2, null);
                            break;
                        }
                    }
                    jheVar2.a(null, tL_error5 == null ? null : tL_error5.text);
                    break;
                }
                break;
            case 14:
                c cVar3 = (c) this.b;
                qhe qheVar3 = (qhe) this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) this.d;
                re5 re5Var = (re5) obj;
                String str3 = (String) obj2;
                if (str3 == null) {
                    if (re5Var != null) {
                        hf5 hf5Var = cVar3.c;
                        if (hf5Var == null) {
                            qheVar3.a("STORAGE_NULL");
                            break;
                        } else if (TextUtils.equals(hf5Var.c, tL_walletState.address)) {
                            cVar3.c.q(mfe.h(cVar3.a).e(), tL_walletState.public_key, re5Var, new pw1(re5Var.b(), qheVar3, (byte) 28));
                            break;
                        } else {
                            qheVar3.a("STORAGE_CHANGED");
                            break;
                        }
                    } else {
                        str3 = "LOCAL_STORAGE_ERROR";
                    }
                }
                qheVar3.a(str3);
                break;
            case 15:
                c cVar4 = (c) this.b;
                mn7 mn7Var = (mn7) this.c;
                String str4 = (String) this.d;
                crc crcVar = (crc) obj;
                if (crcVar != null && !crcVar.transactions.isEmpty()) {
                    TL_wallet.walletTransaction wallettransaction = crcVar.transactions.get(0);
                    cVar4.O.put(str4, wallettransaction);
                    mn7Var.a(wallettransaction);
                    break;
                } else {
                    mn7Var.a(null);
                    break;
                }
            case 16:
                ex0 ex0Var = (ex0) this.b;
                String str5 = (String) this.c;
                String str6 = (String) this.d;
                re5 re5Var2 = (re5) obj;
                String str7 = (String) obj2;
                if (re5Var2 == null) {
                    c.o("decrypting transaction comment, failed to get secret phrase");
                    if (str7 == null) {
                        str7 = "NULL_ERROR";
                    }
                    ex0Var.a(null, str7);
                    break;
                } else {
                    try {
                        ex0Var.a(WalletEngine2.decryptComment(re5Var2, str5, str6), null);
                        break;
                    } catch (Exception e) {
                        c.p("failed to decrypt comment", e);
                        ex0Var.a(null, e.getMessage() != null ? e.getMessage() : "NULL_ERROR");
                        return;
                    }
                }
            case 17:
                c cVar5 = (c) this.b;
                pw1 pw1Var = (pw1) this.c;
                xjd xjdVar = (xjd) this.d;
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj;
                String str8 = (String) obj2;
                if (importedWalletProof == null) {
                    if (str8 == null) {
                        str8 = "NULL_ERROR";
                    }
                    pw1Var.a(str8);
                    break;
                } else {
                    ogc ogcVar = new ogc();
                    xjdVar.proof = ogcVar;
                    ogcVar.timestamp = importedWalletProof.timestamp;
                    ogcVar.signature = importedWalletProof.signature;
                    ConnectionsManager.getInstance(cVar5.a).sendRequestTyped(xjdVar, new oc(objArr2 == true ? 1 : 0), new vi2((Object) cVar5, (Object) pw1Var, (byte) 20));
                    break;
                }
            case 18:
                c cVar6 = (c) this.b;
                c0f c0fVar = (c0f) this.c;
                oe5 oe5Var = (oe5) this.d;
                re5 re5Var3 = (re5) obj;
                String str9 = (String) obj2;
                int i4 = cVar6.a;
                if (re5Var3 == null) {
                    c.o("disable backup: no current phrase ".concat(str9 == null ? "NULL_ERROR" : str9));
                    if (str9 == null) {
                        str9 = "NULL_ERROR";
                    }
                    c0fVar.a(str9);
                    break;
                } else {
                    c.V("disable backup: ready!");
                    if (cVar6.b == null) {
                        c.o("disable backup: no engine");
                        c0fVar.a("NULL_ENGINE");
                        break;
                    } else {
                        String A = cVar6.A();
                        byte[] G = cVar6.G();
                        if (TextUtils.isEmpty(A)) {
                            c.o("disable backup: empty address");
                            c0fVar.a("NULL_ADDRESS");
                            break;
                        } else if (G == null || G.length <= 0) {
                            c.o("disable backup: no public key");
                            c0fVar.a("NULL_PUBLIC_KEY");
                            break;
                        } else {
                            try {
                                re5 b2 = oe5Var.b.b();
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
                                xq1 xq1Var = new xq1(cVar6, b2, wallettransaction2, J, (byte) 22);
                                lkd lkdVar = oe5Var.a;
                                wallettransaction2.gasless = lkdVar.data_gasless != null;
                                wallettransaction2.random_id = lkdVar.random_id;
                                wallettransaction2.gaslessMessageBodyHash = lkdVar.gaslessMessageBodyHash;
                                wallettransaction2.normalMessageBodyHash = lkdVar.normalMessageBodyHash;
                                cVar6.p.add(0, wallettransaction2);
                                J.l();
                                J.j();
                                cVar6.g0();
                                c0fVar.a(null);
                                c.V("disable backup: prepared sendTransfer, sending");
                                ConnectionsManager.getInstance(i4).sendRequestTyped(oe5Var.a, new oc(objArr3 == true ? 1 : 0), new kp1(cVar6, xq1Var, oe5Var, b2, wallettransaction2, (byte) 3));
                                break;
                            } catch (IllegalStateException unused) {
                                c0fVar.a("CANCELLED");
                                return;
                            }
                        }
                    }
                }
                break;
            case 19:
                an.h3(new j75(this.b, obj, this.c, this.d, obj2, (byte) 2));
                break;
            case 20:
                wg5 wg5Var = (wg5) this.b;
                ira iraVar = (ira) this.c;
                ee5 ee5Var = (ee5) this.d;
                TLRPC.Bool bool3 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                wg5Var.getClass();
                Arrays.fill((byte[]) iraVar.c, (byte) 0);
                ee5Var.a((tL_error6 == null && (bool3 instanceof TLRPC.TL_boolTrue)) ? null : wg5.z(tL_error6, "submitConnectResult"));
                if (wg5Var.e < 0) {
                    wg5Var.e = wg5Var.f.sendRequestTyped(new skd((byte) 0), new oc(objArr4 == true ? 1 : 0), new j35((Object) wg5Var, (byte) 8));
                    break;
                }
                break;
            case 21:
                wg5 wg5Var2 = (wg5) this.b;
                tg5 tg5Var = (tg5) this.c;
                ya2 ya2Var = (ya2) this.d;
                TL_wallet.walletTransaction wallettransaction3 = (TL_wallet.walletTransaction) obj;
                Object obj3 = (String) obj2;
                wg5Var2.getClass();
                tg5Var.p = (tg5Var.n || wg5Var2.i(tg5Var) || !wg5Var2.A(tg5Var) || wallettransaction3 == null || !wallettransaction3.traceSucceeded || wallettransaction3.traceIncomplete) ? false : true;
                ya2Var.a(wallettransaction3, obj3);
                break;
            case 22:
                ((cu6) this.b).w((String) this.c, (TL_account.inputSimInfo) obj, (TL_account.inputSimStatus) obj2, (String) this.d, true);
                break;
            case 23:
                m18 m18Var = (m18) this.b;
                String str10 = (String) this.c;
                rn7 rn7Var = (rn7) this.d;
                Boolean bool4 = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool4.booleanValue()) {
                        m18Var.a().m(str10, false);
                    }
                    rn7Var.run();
                    g31.p(str10);
                    break;
                }
                break;
            case 24:
                boolean[] zArr2 = (boolean[]) this.b;
                rn7 rn7Var2 = (rn7) this.c;
                k68 k68Var = (k68) this.d;
                TL_wallet.walletTransaction wallettransaction4 = (TL_wallet.walletTransaction) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    an.r(rn7Var2);
                    if (wallettransaction4 != null) {
                        long j6 = wallettransaction4.fee;
                        if (j6 > 0) {
                            j = j6;
                            k68Var.a(Long.valueOf(j));
                            break;
                        }
                    }
                    j = 0;
                    k68Var.a(Long.valueOf(j));
                }
                break;
            case 25:
                zab zabVar = (zab) this.b;
                jhe jheVar3 = (jhe) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                uoc uocVar = (uoc) obj;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                if (zabVar != null) {
                    zabVar.a(Boolean.FALSE);
                }
                if (uocVar instanceof woc) {
                    woc wocVar = (woc) uocVar;
                    if (!TextUtils.isEmpty(wocVar.nft_address)) {
                        long j7 = wocVar.amount;
                        if (j7 > 0 && (bArr = wocVar.payload) != null && bArr.length > 0 && !wocVar.gasless_available) {
                            pe5Var = new pe5(wocVar.nft_address, j7, bArr, null, 3);
                            if (pe5Var != null) {
                                if (tL_error7 == null) {
                                    tL_error7 = new TLRPC.TL_error();
                                    tL_error7.text = "WALLET_UNSUPPORTED_SEND_MODE";
                                }
                                jheVar3.a(null, tL_error7);
                                break;
                            } else {
                                pe5Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                                pe5Var.i = tL_starGiftUnique;
                                pe5Var.j = true;
                                jheVar3.a(pe5Var, null);
                                break;
                            }
                        }
                    }
                }
                pe5Var = null;
                if (pe5Var != null) {
                }
                break;
            case 26:
                d01 d01Var = (d01) this.b;
                m6c m6cVar = (m6c) this.c;
                String str11 = (String) this.d;
                ghc ghcVar = (ghc) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                if (ghcVar != null) {
                    d01Var.dismiss();
                    while (i < ghcVar.passkeys.size()) {
                        if (TextUtils.equals(ghcVar.passkeys.get(i).id, m6cVar.id)) {
                            ghcVar.passkeys.remove(i);
                            i--;
                        }
                        i++;
                    }
                    e T2 = LaunchActivity.T();
                    if (T2 != null) {
                        PasskeysActivity passkeysActivity = new PasskeysActivity(ghcVar.passkeys);
                        T2.presentFragment(passkeysActivity);
                        an.i3(new y18(passkeysActivity, m6cVar, (byte) 21), 150L);
                        break;
                    }
                } else if (tL_error8 != null) {
                    new x51(d01Var.H, d01Var.K0).f0(str11, false);
                    break;
                }
                break;
            case 27:
                tu9 tu9Var = (tu9) this.b;
                f31 f31Var4 = (f31) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.d;
                f31Var4.b();
                if (((Boolean) obj).booleanValue()) {
                    tu9Var.S1.d.s(tL_starGiftUnique2);
                    z92 z92Var = tu9Var.c2;
                    if (z92Var != null) {
                        z92Var.a(tL_starGiftUnique2);
                    }
                    tu9Var.dismiss();
                    break;
                }
                break;
            default:
                geb gebVar = (geb) this.b;
                ns5[] ns5VarArr2 = (ns5[]) this.c;
                FrameLayout frameLayout3 = (FrameLayout) this.d;
                View view2 = (View) obj;
                CharSequence charSequence2 = (CharSequence) obj2;
                ns5 ns5Var3 = ns5VarArr2[0];
                if (ns5Var3 != null) {
                    ns5Var3.f(true);
                }
                SpannableStringBuilder W22 = an.W2(charSequence2);
                float x2 = ((View) ((View) view2.getParent()).getParent()).getX() + ((View) view2.getParent()).getX() + view2.getX();
                float y2 = ((View) ((View) view2.getParent()).getParent()).getY() + ((View) view2.getParent()).getY() + view2.getY();
                if (view2 instanceof v71) {
                    Layout layout2 = ((v71) view2).getLayout();
                    CharSequence text2 = layout2.getText();
                    if (text2 instanceof Spanned) {
                        Spanned spanned2 = (Spanned) text2;
                        w71[] w71VarArr2 = (w71[]) spanned2.getSpans(0, text2.length(), w71.class);
                        if (w71VarArr2.length > 0 && (w71Var2 = w71VarArr2[0]) != null) {
                            x2 = layout2.getPrimaryHorizontal(spanned2.getSpanStart(w71Var2)) + (w71VarArr2[0].a() / 2) + x2;
                            y2 += layout2.getLineTop(layout2.getLineForOffset(r8));
                        }
                    }
                }
                ns5 ns5Var4 = new ns5(gebVar.getContext(), 3);
                ns5VarArr2[0] = ns5Var4;
                ns5Var4.r(true);
                ns5Var4.o(11.0f, 8.0f, 11.0f, 7.0f);
                ns5Var4.s(10.0f);
                ns5Var4.v(W22);
                ns5Var4.u0 = new oi(ns5Var4, (byte) 9);
                ns5Var4.setTranslationY((-an.M(100.0f)) + y2);
                ns5Var4.h = an.M(300.0f);
                ns5Var4.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
                ns5Var4.q(0.0f, x2 - an.M(4.0f));
                frameLayout3.addView(ns5Var4, tzg.e(-1, 100, 55));
                ns5Var4.y();
                break;
        }
    }

    public /* synthetic */ o(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ o(c cVar, ex0 ex0Var, String str, String str2) {
        this.a = (byte) 16;
        this.b = ex0Var;
        this.c = str;
        this.d = str2;
    }
}
