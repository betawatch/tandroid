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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ o(y08 y08Var, String str, cn7 cn7Var, Activity activity) {
        this.a = (byte) 23;
        this.b = y08Var;
        this.c = str;
        this.d = cn7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0976  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0215  */
    @Override // xfe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        e T;
        v71 v71Var;
        long j;
        oe5 oe5Var;
        byte[] bArr;
        v71 v71Var2;
        int i = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        switch (this.a) {
            case 0:
                a1 a1Var = (a1) this.b;
                e31 e31Var = (e31) this.c;
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) this.d;
                e31Var.c(false);
                vd U1 = wp7.w1(a1Var.a).U1();
                U1.b.remove(tL_aiComposeTone);
                U1.d();
                U1.c();
                a1Var.r1();
                break;
            case 1:
                e0 e0Var = (e0) this.b;
                bqd bqdVar = (bqd) this.c;
                TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                e0Var.Z1.setLoading(false);
                if (tL_error != null) {
                    boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(tL_error.text);
                    FrameLayout frameLayout = e0Var.Y1;
                    if (equalsIgnoreCase) {
                        a1.n1(new w51(frameLayout, bqdVar), e0Var.a);
                        break;
                    } else {
                        g09.v(frameLayout, bqdVar, tL_error, false);
                        break;
                    }
                } else {
                    vd U12 = wp7.w1(e0Var.a).U1();
                    ArrayList arrayList = U12.b;
                    if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                        long j2 = ((TL_aicompose.TL_aiComposeTone) aiComposeTone).id;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if ((arrayList.get(i2) instanceof TL_aicompose.TL_aiComposeTone) && ((TL_aicompose.TL_aiComposeTone) arrayList.get(i2)).id == j2) {
                                e0Var.dismiss();
                                T = LaunchActivity.T();
                                if (T == null) {
                                    w51.b0(T).p(aiComposeTone.emoji_id, oo6.M0(2131754955, null), oo6.a0(null, null, 2131754956, aiComposeTone.title)).j();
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
                e31 e31Var2 = (e31) this.c;
                df dfVar = (df) this.d;
                e31Var2.c(false);
                dfVar.dismiss();
                r0Var.dismiss();
                vd U13 = wp7.w1(r0Var.a).U1();
                U13.b.remove(r0Var.d2);
                U13.d();
                U13.c();
                break;
            case 3:
                t10 t10Var = (t10) this.b;
                ls5[] ls5VarArr = (ls5[]) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                View view = (View) obj;
                CharSequence charSequence = (CharSequence) obj2;
                ls5 ls5Var = ls5VarArr[0];
                if (ls5Var != null) {
                    ls5Var.f(true);
                }
                SpannableStringBuilder W2 = an.W2(charSequence);
                float x = ((View) ((View) view.getParent()).getParent()).getX() + ((View) view.getParent()).getX() + view.getX();
                float y = ((View) ((View) view.getParent()).getParent()).getY() + ((View) view.getParent()).getY() + view.getY();
                if (view instanceof u71) {
                    Layout layout = ((u71) view).getLayout();
                    CharSequence text = layout.getText();
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        v71[] v71VarArr = (v71[]) spanned.getSpans(0, text.length(), v71.class);
                        if (v71VarArr.length > 0 && (v71Var = v71VarArr[0]) != null) {
                            x += layout.getPrimaryHorizontal(spanned.getSpanStart(v71Var)) + (v71VarArr[0].a() / 2);
                            y += layout.getLineTop(layout.getLineForOffset(r10));
                        }
                    }
                }
                ls5 ls5Var2 = new ls5(t10Var.getContext(), 3);
                ls5VarArr[0] = ls5Var2;
                ls5Var2.r(true);
                ls5Var2.o(11.0f, 8.0f, 11.0f, 7.0f);
                ls5Var2.s(10.0f);
                ls5Var2.v(W2);
                ls5Var2.u0 = new oi(ls5Var2, r4 ? (byte) 1 : (byte) 0);
                ls5Var2.setTranslationY((-an.M(100.0f)) + y);
                ls5Var2.h = an.M(300.0f);
                ls5Var2.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
                ls5Var2.q(0.0f, x - an.M(4.0f));
                frameLayout2.addView(ls5Var2, hyg.e(-1, 100, 55));
                ls5Var2.y();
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
                ol7 ol7Var = (ol7) this.d;
                fArr[0] = ((Float) obj).floatValue();
                zArr[0] = ((Boolean) obj2).booleanValue();
                an.r(ol7Var);
                an.h3(ol7Var);
                break;
            case 6:
                qx1 qx1Var = (qx1) this.b;
                j7d j7dVar = (j7d) this.c;
                gq1 gq1Var = (gq1) this.d;
                Boolean bool = (Boolean) obj;
                TLRPC.WebPage webPage = (TLRPC.WebPage) obj2;
                qx1Var.getClass();
                if (bool.booleanValue() && !(webPage instanceof TLRPC.TL_webPagePending)) {
                    Iterator it = qx1Var.uc.keySet().iterator();
                    while (it.hasNext() && qx1Var.uc.size() > 5) {
                        it.next();
                        it.remove();
                    }
                    qx1Var.uc.put(j7dVar.message, webPage);
                }
                gq1Var.a(bool, webPage);
                break;
            case 7:
                ((ConnectionsManager) this.b).lambda$sendRequestTypedAndProcessUpdates$4((Executor) this.c, (xfe) this.d, (TLRPC.Updates) obj, (TLRPC.TL_error) obj2);
                break;
            case 8:
                final yp3 yp3Var = (yp3) this.b;
                el1 el1Var = (el1) this.c;
                df dfVar2 = (df) this.d;
                e eVar = (e) obj;
                final Long l = (Long) obj2;
                bx0 bx0Var = new bx0((Object) yp3Var, (Object) l, (Object) el1Var, (Object) eVar, (byte) 7);
                ho7 ho7Var = new ho7(yp3Var, dfVar2, l, (byte) 16);
                final Object[] objArr5 = objArr == true ? 1 : 0;
                ege egeVar = new ege() { // from class: pn3
                    @Override // ege
                    public final void a(Object obj3) {
                        byte b = objArr5;
                        Long l2 = l;
                        switch (b) {
                            case 0:
                                Runnable runnable = (Runnable) obj3;
                                yp3 yp3Var2 = yp3Var;
                                if (yp3Var2.K.bot_admin_rights == null) {
                                    runnable.run();
                                    break;
                                } else {
                                    TLRPC.User b2 = yp3Var2.getMessagesController().b2(Long.valueOf(yp3Var2.L));
                                    wp7 messagesController = yp3Var2.getMessagesController();
                                    long longValue = l2.longValue();
                                    TLRPC.RequestPeerType requestPeerType = yp3Var2.K;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                                    Boolean bool2 = requestPeerType.bot_participant;
                                    messagesController.k5(longValue, b2, tL_chatAdminRights, null, false, yp3Var2, bool2 == null || !bool2.booleanValue(), true, null, runnable, new pf(runnable, (byte) 10));
                                    break;
                                }
                            default:
                                Runnable runnable2 = (Runnable) obj3;
                                yp3 yp3Var3 = yp3Var;
                                if (yp3Var3.K.user_admin_rights == null) {
                                    runnable2.run();
                                    break;
                                } else {
                                    yp3Var3.getMessagesController().k5(l2.longValue(), aee.h(yp3Var3.getAccountInstance().a).f(), th2.x0(yp3Var3.getMessagesController().O0(l2).admin_rights, yp3Var3.K.user_admin_rights), null, true, yp3Var3, false, true, null, runnable2, new pf(runnable2, (byte) 9));
                                    break;
                                }
                        }
                    }
                };
                final byte b = r4 ? (byte) 1 : (byte) 0;
                Utilities.u(0, bx0Var, ho7Var, egeVar, new ege() { // from class: pn3
                    @Override // ege
                    public final void a(Object obj3) {
                        byte b2 = b;
                        Long l2 = l;
                        switch (b2) {
                            case 0:
                                Runnable runnable = (Runnable) obj3;
                                yp3 yp3Var2 = yp3Var;
                                if (yp3Var2.K.bot_admin_rights == null) {
                                    runnable.run();
                                    break;
                                } else {
                                    TLRPC.User b22 = yp3Var2.getMessagesController().b2(Long.valueOf(yp3Var2.L));
                                    wp7 messagesController = yp3Var2.getMessagesController();
                                    long longValue = l2.longValue();
                                    TLRPC.RequestPeerType requestPeerType = yp3Var2.K;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                                    Boolean bool2 = requestPeerType.bot_participant;
                                    messagesController.k5(longValue, b22, tL_chatAdminRights, null, false, yp3Var2, bool2 == null || !bool2.booleanValue(), true, null, runnable, new pf(runnable, (byte) 10));
                                    break;
                                }
                            default:
                                Runnable runnable2 = (Runnable) obj3;
                                yp3 yp3Var3 = yp3Var;
                                if (yp3Var3.K.user_admin_rights == null) {
                                    runnable2.run();
                                    break;
                                } else {
                                    yp3Var3.getMessagesController().k5(l2.longValue(), aee.h(yp3Var3.getAccountInstance().a).f(), th2.x0(yp3Var3.getMessagesController().O0(l2).admin_rights, yp3Var3.K.user_admin_rights), null, true, yp3Var3, false, true, null, runnable2, new pf(runnable2, (byte) 9));
                                    break;
                                }
                        }
                    }
                }, new yw0(yp3Var, dfVar2, l, el1Var, eVar, (byte) 5));
                break;
            case 9:
                g55 g55Var = (g55) this.b;
                ege egeVar2 = (ege) this.c;
                d55 d55Var = (d55) this.d;
                enc encVar = (enc) obj;
                if (encVar == null) {
                    egeVar2.a(null);
                    break;
                } else {
                    g55Var.getMessagesController().q4(encVar.users, false);
                    g55Var.getMessagesController().j4(encVar.chats, false);
                    ArrayList<TL_stars.TL_StarGiftAuctionAcquiredGift> arrayList3 = encVar.gifts;
                    d55Var.g = arrayList3;
                    egeVar2.a(arrayList3);
                    break;
                }
            case 10:
                g55 g55Var2 = (g55) this.b;
                d55 d55Var2 = (d55) this.c;
                y00 y00Var = (y00) this.d;
                ymc ymcVar = (ymc) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                d55Var2.f = false;
                if (ymcVar instanceof zmc) {
                    Utilities.d.b(new zi2(g55Var2, (zmc) ymcVar, (byte) 4));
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
                n75 n75Var = (n75) this.b;
                e31 e31Var3 = (e31) this.c;
                df dfVar3 = (df) this.d;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates != null && tL_error3 == null) {
                    wp7.w1(n75Var.a).f4(updates, false);
                }
                an.h3(new i75((Object) n75Var, (Object) e31Var3, (Object) dfVar3, (Object) updates, (Object) tL_error3, (byte) 0));
                break;
            case 12:
                c cVar = (c) this.b;
                String str2 = (String) this.c;
                xfe xfeVar = (xfe) this.d;
                vpc vpcVar = (vpc) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                int i3 = cVar.a;
                if (vpcVar == null || vpcVar.addresses.size() <= 0) {
                    cVar.r0(new ho7(cVar, xfeVar, str2, (byte) 20), str2);
                    break;
                } else {
                    wp7.w1(i3).q4(vpcVar.users, false);
                    ms7.b0(i3).r1(vpcVar.users, null, true, true);
                    TL_wallet.walletUserAddress walletuseraddress = vpcVar.addresses.get(0);
                    long j3 = walletuseraddress.user_id;
                    if (j3 != 0) {
                        cVar.P.put(Long.valueOf(j3), walletuseraddress);
                    }
                    cVar.Q.put(walletuseraddress.address, walletuseraddress);
                    xfeVar.a(walletuseraddress, tL_error4 != null ? tL_error4.text : null);
                    break;
                }
                break;
            case 13:
                c cVar2 = (c) this.b;
                xfe xfeVar2 = (xfe) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                vpc vpcVar2 = (vpc) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (vpcVar2 == null || vpcVar2.addresses.size() <= 0) {
                    xfeVar2.a(null, tL_error5 == null ? null : tL_error5.text);
                    break;
                } else {
                    wp7.w1(cVar2.a).q4(vpcVar2.users, false);
                    TL_wallet.walletUserAddress walletuseraddress2 = vpcVar2.addresses.get(0);
                    long j4 = walletuseraddress2.user_id;
                    if (j4 != 0) {
                        long j5 = user.id;
                        if (j4 == j5) {
                            cVar2.P.put(Long.valueOf(j5), walletuseraddress2);
                            cVar2.Q.put(walletuseraddress2.address, walletuseraddress2);
                            xfeVar2.a(walletuseraddress2, null);
                            break;
                        }
                    }
                    xfeVar2.a(null, tL_error5 == null ? null : tL_error5.text);
                    break;
                }
                break;
            case 14:
                c cVar3 = (c) this.b;
                ege egeVar3 = (ege) this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) this.d;
                qe5 qe5Var = (qe5) obj;
                String str3 = (String) obj2;
                if (str3 == null) {
                    if (qe5Var != null) {
                        ff5 ff5Var = cVar3.c;
                        if (ff5Var == null) {
                            egeVar3.a("STORAGE_NULL");
                            break;
                        } else if (TextUtils.equals(ff5Var.c, tL_walletState.address)) {
                            cVar3.c.q(aee.h(cVar3.a).e(), tL_walletState.public_key, qe5Var, new ow1(qe5Var.b(), egeVar3, (byte) 28));
                            break;
                        } else {
                            egeVar3.a("STORAGE_CHANGED");
                            break;
                        }
                    } else {
                        str3 = "LOCAL_STORAGE_ERROR";
                    }
                }
                egeVar3.a(str3);
                break;
            case 15:
                c cVar4 = (c) this.b;
                xm7 xm7Var = (xm7) this.c;
                String str4 = (String) this.d;
                upc upcVar = (upc) obj;
                if (upcVar != null && !upcVar.transactions.isEmpty()) {
                    TL_wallet.walletTransaction wallettransaction = upcVar.transactions.get(0);
                    cVar4.O.put(str4, wallettransaction);
                    xm7Var.a(wallettransaction);
                    break;
                } else {
                    xm7Var.a(null);
                    break;
                }
            case 16:
                ex0 ex0Var = (ex0) this.b;
                String str5 = (String) this.c;
                String str6 = (String) this.d;
                qe5 qe5Var2 = (qe5) obj;
                String str7 = (String) obj2;
                if (qe5Var2 == null) {
                    c.o("decrypting transaction comment, failed to get secret phrase");
                    if (str7 == null) {
                        str7 = "NULL_ERROR";
                    }
                    ex0Var.a(null, str7);
                    break;
                } else {
                    try {
                        ex0Var.a(WalletEngine2.decryptComment(qe5Var2, str5, str6), null);
                        break;
                    } catch (Exception e) {
                        c.p("failed to decrypt comment", e);
                        ex0Var.a(null, e.getMessage() != null ? e.getMessage() : "NULL_ERROR");
                        return;
                    }
                }
            case 17:
                c cVar5 = (c) this.b;
                ow1 ow1Var = (ow1) this.c;
                nid nidVar = (nid) this.d;
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj;
                String str8 = (String) obj2;
                if (importedWalletProof == null) {
                    if (str8 == null) {
                        str8 = "NULL_ERROR";
                    }
                    ow1Var.a(str8);
                    break;
                } else {
                    gfc gfcVar = new gfc();
                    nidVar.proof = gfcVar;
                    gfcVar.timestamp = importedWalletProof.timestamp;
                    gfcVar.signature = importedWalletProof.signature;
                    ConnectionsManager.getInstance(cVar5.a).sendRequestTyped(nidVar, new oc(objArr2 == true ? 1 : 0), new ui2((Object) cVar5, (Object) ow1Var, (byte) 20));
                    break;
                }
            case 18:
                c cVar6 = (c) this.b;
                oye oyeVar = (oye) this.c;
                ne5 ne5Var = (ne5) this.d;
                qe5 qe5Var3 = (qe5) obj;
                String str9 = (String) obj2;
                int i4 = cVar6.a;
                if (qe5Var3 == null) {
                    c.o("disable backup: no current phrase ".concat(str9 == null ? "NULL_ERROR" : str9));
                    if (str9 == null) {
                        str9 = "NULL_ERROR";
                    }
                    oyeVar.a(str9);
                    break;
                } else {
                    c.V("disable backup: ready!");
                    if (cVar6.b == null) {
                        c.o("disable backup: no engine");
                        oyeVar.a("NULL_ENGINE");
                        break;
                    } else {
                        String A = cVar6.A();
                        byte[] G = cVar6.G();
                        if (TextUtils.isEmpty(A)) {
                            c.o("disable backup: empty address");
                            oyeVar.a("NULL_ADDRESS");
                            break;
                        } else if (G == null || G.length <= 0) {
                            c.o("disable backup: no public key");
                            oyeVar.a("NULL_PUBLIC_KEY");
                            break;
                        } else {
                            try {
                                qe5 b2 = ne5Var.b.b();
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
                                wq1 wq1Var = new wq1(cVar6, b2, wallettransaction2, J, (byte) 22);
                                bjd bjdVar = ne5Var.a;
                                wallettransaction2.gasless = bjdVar.data_gasless != null;
                                wallettransaction2.random_id = bjdVar.random_id;
                                wallettransaction2.gaslessMessageBodyHash = bjdVar.gaslessMessageBodyHash;
                                wallettransaction2.normalMessageBodyHash = bjdVar.normalMessageBodyHash;
                                cVar6.p.add(0, wallettransaction2);
                                J.l();
                                J.j();
                                cVar6.g0();
                                oyeVar.a(null);
                                c.V("disable backup: prepared sendTransfer, sending");
                                ConnectionsManager.getInstance(i4).sendRequestTyped(ne5Var.a, new oc(objArr3 == true ? 1 : 0), new jp1(cVar6, wq1Var, ne5Var, b2, wallettransaction2, (byte) 3));
                                break;
                            } catch (IllegalStateException unused) {
                                oyeVar.a("CANCELLED");
                                return;
                            }
                        }
                    }
                }
                break;
            case 19:
                an.h3(new i75(this.b, obj, this.c, this.d, obj2, (byte) 2));
                break;
            case 20:
                ug5 ug5Var = (ug5) this.b;
                jqa jqaVar = (jqa) this.c;
                de5 de5Var = (de5) this.d;
                TLRPC.Bool bool3 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                ug5Var.getClass();
                Arrays.fill((byte[]) jqaVar.c, (byte) 0);
                de5Var.a((tL_error6 == null && (bool3 instanceof TLRPC.TL_boolTrue)) ? null : ug5.z(tL_error6, "submitConnectResult"));
                if (ug5Var.e < 0) {
                    ug5Var.e = ug5Var.f.sendRequestTyped(new ijd((byte) 0), new oc(objArr4 == true ? 1 : 0), new i35((Object) ug5Var, (byte) 8));
                    break;
                }
                break;
            case 21:
                ug5 ug5Var2 = (ug5) this.b;
                rg5 rg5Var = (rg5) this.c;
                xa2 xa2Var = (xa2) this.d;
                TL_wallet.walletTransaction wallettransaction3 = (TL_wallet.walletTransaction) obj;
                Object obj3 = (String) obj2;
                ug5Var2.getClass();
                rg5Var.p = (rg5Var.n || ug5Var2.i(rg5Var) || !ug5Var2.A(rg5Var) || wallettransaction3 == null || !wallettransaction3.traceSucceeded || wallettransaction3.traceIncomplete) ? false : true;
                xa2Var.a(wallettransaction3, obj3);
                break;
            case 22:
                ((au6) this.b).w((String) this.c, (TL_account.inputSimInfo) obj, (TL_account.inputSimStatus) obj2, (String) this.d, true);
                break;
            case 23:
                y08 y08Var = (y08) this.b;
                String str10 = (String) this.c;
                cn7 cn7Var = (cn7) this.d;
                Boolean bool4 = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool4.booleanValue()) {
                        y08Var.a().m(str10, false);
                    }
                    cn7Var.run();
                    f31.p(str10);
                    break;
                }
                break;
            case 24:
                boolean[] zArr2 = (boolean[]) this.b;
                cn7 cn7Var2 = (cn7) this.c;
                w58 w58Var = (w58) this.d;
                TL_wallet.walletTransaction wallettransaction4 = (TL_wallet.walletTransaction) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    an.r(cn7Var2);
                    if (wallettransaction4 != null) {
                        long j6 = wallettransaction4.fee;
                        if (j6 > 0) {
                            j = j6;
                            w58Var.a(Long.valueOf(j));
                            break;
                        }
                    }
                    j = 0;
                    w58Var.a(Long.valueOf(j));
                }
                break;
            case 25:
                aab aabVar = (aab) this.b;
                xfe xfeVar3 = (xfe) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                mnc mncVar = (mnc) obj;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                if (aabVar != null) {
                    aabVar.a(Boolean.FALSE);
                }
                if (mncVar instanceof onc) {
                    onc oncVar = (onc) mncVar;
                    if (!TextUtils.isEmpty(oncVar.nft_address)) {
                        long j7 = oncVar.amount;
                        if (j7 > 0 && (bArr = oncVar.payload) != null && bArr.length > 0 && !oncVar.gasless_available) {
                            oe5Var = new oe5(oncVar.nft_address, j7, bArr, null, 3);
                            if (oe5Var != null) {
                                if (tL_error7 == null) {
                                    tL_error7 = new TLRPC.TL_error();
                                    tL_error7.text = "WALLET_UNSUPPORTED_SEND_MODE";
                                }
                                xfeVar3.a(null, tL_error7);
                                break;
                            } else {
                                oe5Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                                oe5Var.i = tL_starGiftUnique;
                                oe5Var.j = true;
                                xfeVar3.a(oe5Var, null);
                                break;
                            }
                        }
                    }
                }
                oe5Var = null;
                if (oe5Var != null) {
                }
                break;
            case 26:
                d01 d01Var = (d01) this.b;
                e5c e5cVar = (e5c) this.c;
                String str11 = (String) this.d;
                yfc yfcVar = (yfc) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                if (yfcVar != null) {
                    d01Var.dismiss();
                    while (i < yfcVar.passkeys.size()) {
                        if (TextUtils.equals(yfcVar.passkeys.get(i).id, e5cVar.id)) {
                            yfcVar.passkeys.remove(i);
                            i--;
                        }
                        i++;
                    }
                    e T2 = LaunchActivity.T();
                    if (T2 != null) {
                        PasskeysActivity passkeysActivity = new PasskeysActivity(yfcVar.passkeys);
                        T2.presentFragment(passkeysActivity);
                        an.i3(new n18(passkeysActivity, e5cVar, (byte) 18), 150L);
                        break;
                    }
                } else if (tL_error8 != null) {
                    new w51(d01Var.H, d01Var.K0).f0(str11, false);
                    break;
                }
                break;
            case 27:
                ut9 ut9Var = (ut9) this.b;
                e31 e31Var4 = (e31) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.d;
                e31Var4.b();
                if (((Boolean) obj).booleanValue()) {
                    ut9Var.S1.d.s(tL_starGiftUnique2);
                    y92 y92Var = ut9Var.c2;
                    if (y92Var != null) {
                        y92Var.a(tL_starGiftUnique2);
                    }
                    ut9Var.dismiss();
                    break;
                }
                break;
            default:
                hdb hdbVar = (hdb) this.b;
                ls5[] ls5VarArr2 = (ls5[]) this.c;
                FrameLayout frameLayout3 = (FrameLayout) this.d;
                View view2 = (View) obj;
                CharSequence charSequence2 = (CharSequence) obj2;
                ls5 ls5Var3 = ls5VarArr2[0];
                if (ls5Var3 != null) {
                    ls5Var3.f(true);
                }
                SpannableStringBuilder W22 = an.W2(charSequence2);
                float x2 = ((View) ((View) view2.getParent()).getParent()).getX() + ((View) view2.getParent()).getX() + view2.getX();
                float y2 = ((View) ((View) view2.getParent()).getParent()).getY() + ((View) view2.getParent()).getY() + view2.getY();
                if (view2 instanceof u71) {
                    Layout layout2 = ((u71) view2).getLayout();
                    CharSequence text2 = layout2.getText();
                    if (text2 instanceof Spanned) {
                        Spanned spanned2 = (Spanned) text2;
                        v71[] v71VarArr2 = (v71[]) spanned2.getSpans(0, text2.length(), v71.class);
                        if (v71VarArr2.length > 0 && (v71Var2 = v71VarArr2[0]) != null) {
                            x2 = layout2.getPrimaryHorizontal(spanned2.getSpanStart(v71Var2)) + (v71VarArr2[0].a() / 2) + x2;
                            y2 += layout2.getLineTop(layout2.getLineForOffset(r8));
                        }
                    }
                }
                ls5 ls5Var4 = new ls5(hdbVar.getContext(), 3);
                ls5VarArr2[0] = ls5Var4;
                ls5Var4.r(true);
                ls5Var4.o(11.0f, 8.0f, 11.0f, 7.0f);
                ls5Var4.s(10.0f);
                ls5Var4.v(W22);
                ls5Var4.u0 = new oi(ls5Var4, (byte) 9);
                ls5Var4.setTranslationY((-an.M(100.0f)) + y2);
                ls5Var4.h = an.M(300.0f);
                ls5Var4.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
                ls5Var4.q(0.0f, x2 - an.M(4.0f));
                frameLayout3.addView(ls5Var4, hyg.e(-1, 100, 55));
                ls5Var4.y();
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
