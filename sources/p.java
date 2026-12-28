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
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ p(gu7 gu7Var, String str, jg7 jg7Var, Activity activity) {
        this.a = (byte) 23;
        this.b = gu7Var;
        this.c = str;
        this.d = jg7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:324:0x097c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0215  */
    @Override // w7f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        e T;
        s61 s61Var;
        long j;
        ma5 ma5Var;
        byte[] bArr;
        s61 s61Var2;
        int i = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        switch (this.a) {
            case 0:
                a1 a1Var = (a1) this.b;
                d21 d21Var = (d21) this.c;
                npb npbVar = (npb) this.d;
                d21Var.c(false);
                rd U1 = gj7.w1(a1Var.a).U1();
                U1.b.remove(npbVar);
                U1.d();
                U1.c();
                a1Var.r1();
                break;
            case 1:
                e0 e0Var = (e0) this.b;
                wie wieVar = (wie) this.c;
                lpb lpbVar = (lpb) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                e0Var.Z1.setLoading(false);
                if (tL_error != null) {
                    boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(tL_error.text);
                    FrameLayout frameLayout = e0Var.Y1;
                    if (equalsIgnoreCase) {
                        a1.n1(new u41(frameLayout, wieVar), e0Var.a);
                        break;
                    } else {
                        vs8.v(frameLayout, wieVar, tL_error, false);
                        break;
                    }
                } else {
                    rd U12 = gj7.w1(e0Var.a).U1();
                    ArrayList arrayList = U12.b;
                    if (lpbVar instanceof npb) {
                        long j2 = ((npb) lpbVar).id;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if ((arrayList.get(i2) instanceof npb) && ((npb) arrayList.get(i2)).id == j2) {
                                e0Var.dismiss();
                                T = LaunchActivity.T();
                                if (T == null) {
                                    u41.b0(T).p(lpbVar.emoji_id, ki6.M0(2131754955, null), ki6.a0(null, null, 2131754956, lpbVar.title)).j();
                                    break;
                                }
                            }
                        }
                    }
                    arrayList.add(0, lpbVar);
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
                d21 d21Var2 = (d21) this.c;
                ze zeVar = (ze) this.d;
                d21Var2.c(false);
                zeVar.dismiss();
                r0Var.dismiss();
                rd U13 = gj7.w1(r0Var.a).U1();
                U13.b.remove(r0Var.d2);
                U13.d();
                U13.c();
                break;
            case 3:
                e10 e10Var = (e10) this.b;
                ym5[] ym5VarArr = (ym5[]) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                View view = (View) obj;
                CharSequence charSequence = (CharSequence) obj2;
                ym5 ym5Var = ym5VarArr[0];
                if (ym5Var != null) {
                    ym5Var.f(true);
                }
                SpannableStringBuilder W2 = nm.W2(charSequence);
                float x = ((View) ((View) view.getParent()).getParent()).getX() + ((View) view.getParent()).getX() + view.getX();
                float y = ((View) ((View) view.getParent()).getParent()).getY() + ((View) view.getParent()).getY() + view.getY();
                if (view instanceof r61) {
                    Layout layout = ((r61) view).getLayout();
                    CharSequence text = layout.getText();
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        s61[] s61VarArr = (s61[]) spanned.getSpans(0, text.length(), s61.class);
                        if (s61VarArr.length > 0 && (s61Var = s61VarArr[0]) != null) {
                            x += layout.getPrimaryHorizontal(spanned.getSpanStart(s61Var)) + (s61VarArr[0].a() / 2);
                            y += layout.getLineTop(layout.getLineForOffset(r10));
                        }
                    }
                }
                ym5 ym5Var2 = new ym5(e10Var.getContext(), 3);
                ym5VarArr[0] = ym5Var2;
                ym5Var2.r(true);
                ym5Var2.o(11.0f, 8.0f, 11.0f, 7.0f);
                ym5Var2.s(10.0f);
                ym5Var2.v(W2);
                ym5Var2.u0 = new ni(ym5Var2, r4 ? (byte) 1 : (byte) 0);
                ym5Var2.setTranslationY((-nm.M(100.0f)) + y);
                ym5Var2.h = nm.M(300.0f);
                ym5Var2.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
                ym5Var2.q(0.0f, x - nm.M(4.0f));
                frameLayout2.addView(ym5Var2, nqh.e(-1, 100, 55));
                ym5Var2.y();
                break;
            case 4:
                hx0 hx0Var = (hx0) this.b;
                ex0 ex0Var = (ex0) this.c;
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.d;
                String str = (String) obj;
                ArrayList arrayList2 = (ArrayList) obj2;
                if (TextUtils.isEmpty(str)) {
                    hx0Var.u(ex0Var, "prepared_message_sent", null);
                    kw0 kw0Var = hx0Var.c;
                    if (kw0Var != null) {
                        kw0Var.l();
                    }
                    nm.i3(new j20(botWebViewContainer$BotWebViewProxy, arrayList2, (byte) 22), 500L);
                    break;
                } else {
                    hx0Var.u(ex0Var, "prepared_message_failed", hx0.x(str, "error"));
                    break;
                }
            case 5:
                float[] fArr = (float[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                cf7 cf7Var = (cf7) this.d;
                fArr[0] = ((Float) obj).floatValue();
                zArr[0] = ((Boolean) obj2).booleanValue();
                nm.r(cf7Var);
                nm.h3(cf7Var);
                break;
            case 6:
                yv1 yv1Var = (yv1) this.b;
                r0e r0eVar = (r0e) this.c;
                wo1 wo1Var = (wo1) this.d;
                Boolean bool = (Boolean) obj;
                j2d j2dVar = (j2d) obj2;
                yv1Var.getClass();
                if (bool.booleanValue() && !(j2dVar instanceof p2d)) {
                    Iterator it = yv1Var.uc.keySet().iterator();
                    while (it.hasNext() && yv1Var.uc.size() > 5) {
                        it.next();
                        it.remove();
                    }
                    yv1Var.uc.put(r0eVar.message, j2dVar);
                }
                wo1Var.a(bool, j2dVar);
                break;
            case 7:
                ((ConnectionsManager) this.b).lambda$sendRequestTypedAndProcessUpdates$4((Executor) this.c, (w7f) this.d, (ezc) obj, (TLRPC.TL_error) obj2);
                break;
            case 8:
                final zm3 zm3Var = (zm3) this.b;
                uj1 uj1Var = (uj1) this.c;
                ze zeVar2 = (ze) this.d;
                e eVar = (e) obj;
                final Long l = (Long) obj2;
                bw0 bw0Var = new bw0((Object) zm3Var, (Object) l, (Object) uj1Var, (Object) eVar, (byte) 7);
                sh7 sh7Var = new sh7(zm3Var, zeVar2, l, (byte) 16);
                final Object[] objArr5 = objArr == true ? 1 : 0;
                d8f d8fVar = new d8f() { // from class: sk3
                    @Override // d8f
                    public final void a(Object obj3) {
                        byte b = objArr5;
                        Long l2 = l;
                        switch (b) {
                            case 0:
                                Runnable runnable = (Runnable) obj3;
                                zm3 zm3Var2 = zm3Var;
                                if (zm3Var2.K.bot_admin_rights == null) {
                                    runnable.run();
                                    break;
                                } else {
                                    qzc b2 = zm3Var2.getMessagesController().b2(Long.valueOf(zm3Var2.L));
                                    gj7 messagesController = zm3Var2.getMessagesController();
                                    long longValue = l2.longValue();
                                    TLRPC.RequestPeerType requestPeerType = zm3Var2.K;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                                    Boolean bool2 = requestPeerType.bot_participant;
                                    messagesController.k5(longValue, b2, tL_chatAdminRights, null, false, zm3Var2, bool2 == null || !bool2.booleanValue(), true, null, runnable, new cg(runnable, (byte) 10));
                                    break;
                                }
                            default:
                                Runnable runnable2 = (Runnable) obj3;
                                zm3 zm3Var3 = zm3Var;
                                if (zm3Var3.K.user_admin_rights == null) {
                                    runnable2.run();
                                    break;
                                } else {
                                    zm3Var3.getMessagesController().k5(l2.longValue(), b6f.h(zm3Var3.getAccountInstance().a).f(), lf2.x0(zm3Var3.getMessagesController().O0(l2).admin_rights, zm3Var3.K.user_admin_rights), null, true, zm3Var3, false, true, null, runnable2, new cg(runnable2, (byte) 9));
                                    break;
                                }
                        }
                    }
                };
                final byte b = r4 ? (byte) 1 : (byte) 0;
                Utilities.v(0, bw0Var, sh7Var, d8fVar, new d8f() { // from class: sk3
                    @Override // d8f
                    public final void a(Object obj3) {
                        byte b2 = b;
                        Long l2 = l;
                        switch (b2) {
                            case 0:
                                Runnable runnable = (Runnable) obj3;
                                zm3 zm3Var2 = zm3Var;
                                if (zm3Var2.K.bot_admin_rights == null) {
                                    runnable.run();
                                    break;
                                } else {
                                    qzc b22 = zm3Var2.getMessagesController().b2(Long.valueOf(zm3Var2.L));
                                    gj7 messagesController = zm3Var2.getMessagesController();
                                    long longValue = l2.longValue();
                                    TLRPC.RequestPeerType requestPeerType = zm3Var2.K;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                                    Boolean bool2 = requestPeerType.bot_participant;
                                    messagesController.k5(longValue, b22, tL_chatAdminRights, null, false, zm3Var2, bool2 == null || !bool2.booleanValue(), true, null, runnable, new cg(runnable, (byte) 10));
                                    break;
                                }
                            default:
                                Runnable runnable2 = (Runnable) obj3;
                                zm3 zm3Var3 = zm3Var;
                                if (zm3Var3.K.user_admin_rights == null) {
                                    runnable2.run();
                                    break;
                                } else {
                                    zm3Var3.getMessagesController().k5(l2.longValue(), b6f.h(zm3Var3.getAccountInstance().a).f(), lf2.x0(zm3Var3.getMessagesController().O0(l2).admin_rights, zm3Var3.K.user_admin_rights), null, true, zm3Var3, false, true, null, runnable2, new cg(runnable2, (byte) 9));
                                    break;
                                }
                        }
                    }
                }, new yv0(zm3Var, zeVar2, l, uj1Var, eVar, (byte) 5));
                break;
            case 9:
                g15 g15Var = (g15) this.b;
                d8f d8fVar2 = (d8f) this.c;
                d15 d15Var = (d15) this.d;
                mfd mfdVar = (mfd) obj;
                if (mfdVar == null) {
                    d8fVar2.a(null);
                    break;
                } else {
                    g15Var.getMessagesController().q4(mfdVar.users, false);
                    g15Var.getMessagesController().j4(mfdVar.chats, false);
                    ArrayList<zpc> arrayList3 = mfdVar.gifts;
                    d15Var.g = arrayList3;
                    d8fVar2.a(arrayList3);
                    break;
                }
            case 10:
                g15 g15Var2 = (g15) this.b;
                d15 d15Var2 = (d15) this.c;
                j00 j00Var = (j00) this.d;
                ffd ffdVar = (ffd) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                d15Var2.f = false;
                if (ffdVar instanceof gfd) {
                    Utilities.d.b(new og2(g15Var2, (gfd) ffdVar, (byte) 4));
                    j00Var.a(Boolean.TRUE, null);
                    break;
                } else {
                    Boolean bool2 = Boolean.FALSE;
                    if (tL_error2 != null) {
                        j00Var.a(bool2, tL_error2.text);
                        break;
                    } else {
                        j00Var.a(bool2, null);
                        break;
                    }
                }
            case 11:
                n35 n35Var = (n35) this.b;
                d21 d21Var3 = (d21) this.c;
                ze zeVar3 = (ze) this.d;
                ezc ezcVar = (ezc) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (ezcVar != null && tL_error3 == null) {
                    gj7.w1(n35Var.a).f4(ezcVar, false);
                }
                nm.h3(new i35((Object) n35Var, (Object) d21Var3, (Object) zeVar3, (Object) ezcVar, (Object) tL_error3, (byte) 0));
                break;
            case 12:
                c cVar = (c) this.b;
                String str2 = (String) this.c;
                w7f w7fVar = (w7f) this.d;
                mjd mjdVar = (mjd) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                int i3 = cVar.a;
                if (mjdVar == null || mjdVar.addresses.size() <= 0) {
                    cVar.r0(new sh7(cVar, w7fVar, str2, (byte) 20), str2);
                    break;
                } else {
                    gj7.w1(i3).q4(mjdVar.users, false);
                    xl7.b0(i3).r1(mjdVar.users, null, true, true);
                    d2d d2dVar = mjdVar.addresses.get(0);
                    long j3 = d2dVar.user_id;
                    if (j3 != 0) {
                        cVar.P.put(Long.valueOf(j3), d2dVar);
                    }
                    cVar.Q.put(d2dVar.address, d2dVar);
                    w7fVar.a(d2dVar, tL_error4 != null ? tL_error4.text : null);
                    break;
                }
                break;
            case 13:
                c cVar2 = (c) this.b;
                w7f w7fVar2 = (w7f) this.c;
                qzc qzcVar = (qzc) this.d;
                mjd mjdVar2 = (mjd) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (mjdVar2 == null || mjdVar2.addresses.size() <= 0) {
                    w7fVar2.a(null, tL_error5 == null ? null : tL_error5.text);
                    break;
                } else {
                    gj7.w1(cVar2.a).q4(mjdVar2.users, false);
                    d2d d2dVar2 = mjdVar2.addresses.get(0);
                    long j4 = d2dVar2.user_id;
                    if (j4 != 0) {
                        long j5 = qzcVar.id;
                        if (j4 == j5) {
                            cVar2.P.put(Long.valueOf(j5), d2dVar2);
                            cVar2.Q.put(d2dVar2.address, d2dVar2);
                            w7fVar2.a(d2dVar2, null);
                            break;
                        }
                    }
                    w7fVar2.a(null, tL_error5 == null ? null : tL_error5.text);
                    break;
                }
                break;
            case 14:
                c cVar3 = (c) this.b;
                d8f d8fVar3 = (d8f) this.c;
                b2d b2dVar = (b2d) this.d;
                oa5 oa5Var = (oa5) obj;
                String str3 = (String) obj2;
                if (str3 == null) {
                    if (oa5Var != null) {
                        db5 db5Var = cVar3.c;
                        if (db5Var == null) {
                            d8fVar3.a("STORAGE_NULL");
                            break;
                        } else if (TextUtils.equals(db5Var.c, b2dVar.address)) {
                            cVar3.c.q(b6f.h(cVar3.a).e(), b2dVar.public_key, oa5Var, new av1(oa5Var.b(), d8fVar3, (byte) 28));
                            break;
                        } else {
                            d8fVar3.a("STORAGE_CHANGED");
                            break;
                        }
                    } else {
                        str3 = "LOCAL_STORAGE_ERROR";
                    }
                }
                d8fVar3.a(str3);
                break;
            case 15:
                c cVar4 = (c) this.b;
                bg7 bg7Var = (bg7) this.c;
                String str4 = (String) this.d;
                ljd ljdVar = (ljd) obj;
                if (ljdVar != null && !ljdVar.transactions.isEmpty()) {
                    TL_wallet.walletTransaction wallettransaction = ljdVar.transactions.get(0);
                    cVar4.O.put(str4, wallettransaction);
                    bg7Var.a(wallettransaction);
                    break;
                } else {
                    bg7Var.a(null);
                    break;
                }
                break;
            case 16:
                ew0 ew0Var = (ew0) this.b;
                String str5 = (String) this.c;
                String str6 = (String) this.d;
                oa5 oa5Var2 = (oa5) obj;
                String str7 = (String) obj2;
                if (oa5Var2 == null) {
                    c.o("decrypting transaction comment, failed to get secret phrase");
                    if (str7 == null) {
                        str7 = "NULL_ERROR";
                    }
                    ew0Var.a(null, str7);
                    break;
                } else {
                    try {
                        ew0Var.a(WalletEngine2.decryptComment(oa5Var2, str5, str6), null);
                        break;
                    } catch (Exception e) {
                        c.p("failed to decrypt comment", e);
                        ew0Var.a(null, e.getMessage() != null ? e.getMessage() : "NULL_ERROR");
                        return;
                    }
                }
            case 17:
                c cVar5 = (c) this.b;
                av1 av1Var = (av1) this.c;
                tbe tbeVar = (tbe) this.d;
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj;
                String str8 = (String) obj2;
                if (importedWalletProof == null) {
                    if (str8 == null) {
                        str8 = "NULL_ERROR";
                    }
                    av1Var.a(str8);
                    break;
                } else {
                    y1d y1dVar = new y1d();
                    tbeVar.proof = y1dVar;
                    y1dVar.timestamp = importedWalletProof.timestamp;
                    y1dVar.signature = importedWalletProof.signature;
                    ConnectionsManager.getInstance(cVar5.a).sendRequestTyped(tbeVar, new lc(objArr2 == true ? 1 : 0), new jg2((Object) cVar5, (Object) av1Var, (byte) 20));
                    break;
                }
            case 18:
                c cVar6 = (c) this.b;
                pqf pqfVar = (pqf) this.c;
                la5 la5Var = (la5) this.d;
                oa5 oa5Var3 = (oa5) obj;
                String str9 = (String) obj2;
                int i4 = cVar6.a;
                if (oa5Var3 == null) {
                    c.o("disable backup: no current phrase ".concat(str9 == null ? "NULL_ERROR" : str9));
                    if (str9 == null) {
                        str9 = "NULL_ERROR";
                    }
                    pqfVar.a(str9);
                    break;
                } else {
                    c.V("disable backup: ready!");
                    if (cVar6.b == null) {
                        c.o("disable backup: no engine");
                        pqfVar.a("NULL_ENGINE");
                        break;
                    } else {
                        String A = cVar6.A();
                        byte[] G = cVar6.G();
                        if (TextUtils.isEmpty(A)) {
                            c.o("disable backup: empty address");
                            pqfVar.a("NULL_ADDRESS");
                            break;
                        } else if (G == null || G.length <= 0) {
                            c.o("disable backup: no public key");
                            pqfVar.a("NULL_PUBLIC_KEY");
                            break;
                        } else {
                            try {
                                oa5 b2 = la5Var.b.b();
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
                                mp1 mp1Var = new mp1(cVar6, b2, wallettransaction2, J, (byte) 22);
                                fce fceVar = la5Var.a;
                                wallettransaction2.gasless = fceVar.data_gasless != null;
                                wallettransaction2.random_id = fceVar.random_id;
                                wallettransaction2.gaslessMessageBodyHash = fceVar.gaslessMessageBodyHash;
                                wallettransaction2.normalMessageBodyHash = fceVar.normalMessageBodyHash;
                                cVar6.p.add(0, wallettransaction2);
                                J.l();
                                J.j();
                                cVar6.g0();
                                pqfVar.a(null);
                                c.V("disable backup: prepared sendTransfer, sending");
                                ConnectionsManager.getInstance(i4).sendRequestTyped(la5Var.a, new lc(objArr3 == true ? 1 : 0), new zn1(cVar6, mp1Var, la5Var, b2, wallettransaction2, (byte) 3));
                                break;
                            } catch (IllegalStateException unused) {
                                pqfVar.a("CANCELLED");
                                return;
                            }
                        }
                    }
                }
                break;
            case 19:
                nm.h3(new i35(this.b, obj, this.c, this.d, obj2, (byte) 2));
                break;
            case 20:
                sc5 sc5Var = (sc5) this.b;
                ewf ewfVar = (ewf) this.c;
                aa5 aa5Var = (aa5) this.d;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                sc5Var.getClass();
                Arrays.fill((byte[]) ewfVar.c, (byte) 0);
                aa5Var.a((tL_error6 == null && emb.d(hqb.b, tLEnumObject)) ? null : sc5.z(tL_error6, "submitConnectResult"));
                if (sc5Var.e < 0) {
                    sc5Var.e = sc5Var.f.sendRequestTyped(new wxd((byte) 15), new lc(objArr4 == true ? 1 : 0), new iz4((Object) sc5Var, (byte) 8));
                    break;
                }
                break;
            case 21:
                sc5 sc5Var2 = (sc5) this.b;
                pc5 pc5Var = (pc5) this.c;
                y82 y82Var = (y82) this.d;
                TL_wallet.walletTransaction wallettransaction3 = (TL_wallet.walletTransaction) obj;
                Object obj3 = (String) obj2;
                sc5Var2.getClass();
                pc5Var.p = (pc5Var.n || sc5Var2.i(pc5Var) || !sc5Var2.A(pc5Var) || wallettransaction3 == null || !wallettransaction3.traceSucceeded || wallettransaction3.traceIncomplete) ? false : true;
                y82Var.a(wallettransaction3, obj3);
                break;
            case 22:
                ((un6) this.b).x((String) this.c, (q7c) obj, (s7c) obj2, (String) this.d, true);
                break;
            case 23:
                gu7 gu7Var = (gu7) this.b;
                String str10 = (String) this.c;
                jg7 jg7Var = (jg7) this.d;
                Boolean bool3 = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool3.booleanValue()) {
                        gu7Var.a().m(str10, false);
                    }
                    jg7Var.run();
                    e21.p(str10);
                    break;
                }
                break;
            case 24:
                boolean[] zArr2 = (boolean[]) this.b;
                jg7 jg7Var2 = (jg7) this.c;
                ez7 ez7Var = (ez7) this.d;
                TL_wallet.walletTransaction wallettransaction4 = (TL_wallet.walletTransaction) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    nm.r(jg7Var2);
                    if (wallettransaction4 != null) {
                        long j6 = wallettransaction4.fee;
                        if (j6 > 0) {
                            j = j6;
                            ez7Var.a(Long.valueOf(j));
                            break;
                        }
                    }
                    j = 0;
                    ez7Var.a(Long.valueOf(j));
                }
                break;
            case 25:
                yza yzaVar = (yza) this.b;
                w7f w7fVar3 = (w7f) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                vfd vfdVar = (vfd) obj;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                if (yzaVar != null) {
                    yzaVar.a(Boolean.FALSE);
                }
                if (vfdVar instanceof xfd) {
                    xfd xfdVar = (xfd) vfdVar;
                    if (!TextUtils.isEmpty(xfdVar.nft_address)) {
                        long j7 = xfdVar.amount;
                        if (j7 > 0 && (bArr = xfdVar.payload) != null && bArr.length > 0 && !xfdVar.gasless_available) {
                            ma5Var = new ma5(xfdVar.nft_address, j7, bArr, null, 3);
                            if (ma5Var != null) {
                                if (tL_error7 == null) {
                                    tL_error7 = new TLRPC.TL_error();
                                    tL_error7.text = "WALLET_UNSUPPORTED_SEND_MODE";
                                }
                                w7fVar3.a(null, tL_error7);
                                break;
                            } else {
                                ma5Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                                ma5Var.i = tL_starGiftUnique;
                                ma5Var.j = true;
                                w7fVar3.a(ma5Var, null);
                                break;
                            }
                        }
                    }
                }
                ma5Var = null;
                if (ma5Var != null) {
                }
                break;
            case 26:
                dz0 dz0Var = (dz0) this.b;
                uhc uhcVar = (uhc) this.c;
                String str11 = (String) this.d;
                o3d o3dVar = (o3d) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                if (o3dVar != null) {
                    dz0Var.dismiss();
                    while (i < o3dVar.passkeys.size()) {
                        if (TextUtils.equals(o3dVar.passkeys.get(i).id, uhcVar.id)) {
                            o3dVar.passkeys.remove(i);
                            i--;
                        }
                        i++;
                    }
                    e T2 = LaunchActivity.T();
                    if (T2 != null) {
                        PasskeysActivity passkeysActivity = new PasskeysActivity(o3dVar.passkeys);
                        T2.presentFragment(passkeysActivity);
                        nm.i3(new wu7(passkeysActivity, uhcVar, (byte) 18), 150L);
                        break;
                    }
                } else if (tL_error8 != null) {
                    new u41(dz0Var.H, dz0Var.K0).f0(str11, false);
                    break;
                }
                break;
            case 27:
                nl9 nl9Var = (nl9) this.b;
                d21 d21Var4 = (d21) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.d;
                d21Var4.b();
                if (((Boolean) obj).booleanValue()) {
                    nl9Var.S1.d.s(tL_starGiftUnique2);
                    z72 z72Var = nl9Var.c2;
                    if (z72Var != null) {
                        z72Var.a(tL_starGiftUnique2);
                    }
                    nl9Var.dismiss();
                    break;
                }
                break;
            default:
                c3b c3bVar = (c3b) this.b;
                ym5[] ym5VarArr2 = (ym5[]) this.c;
                FrameLayout frameLayout3 = (FrameLayout) this.d;
                View view2 = (View) obj;
                CharSequence charSequence2 = (CharSequence) obj2;
                ym5 ym5Var3 = ym5VarArr2[0];
                if (ym5Var3 != null) {
                    ym5Var3.f(true);
                }
                SpannableStringBuilder W22 = nm.W2(charSequence2);
                float x2 = ((View) ((View) view2.getParent()).getParent()).getX() + ((View) view2.getParent()).getX() + view2.getX();
                float y2 = ((View) ((View) view2.getParent()).getParent()).getY() + ((View) view2.getParent()).getY() + view2.getY();
                if (view2 instanceof r61) {
                    Layout layout2 = ((r61) view2).getLayout();
                    CharSequence text2 = layout2.getText();
                    if (text2 instanceof Spanned) {
                        Spanned spanned2 = (Spanned) text2;
                        s61[] s61VarArr2 = (s61[]) spanned2.getSpans(0, text2.length(), s61.class);
                        if (s61VarArr2.length > 0 && (s61Var2 = s61VarArr2[0]) != null) {
                            x2 = layout2.getPrimaryHorizontal(spanned2.getSpanStart(s61Var2)) + (s61VarArr2[0].a() / 2) + x2;
                            y2 += layout2.getLineTop(layout2.getLineForOffset(r8));
                        }
                    }
                }
                ym5 ym5Var4 = new ym5(c3bVar.getContext(), 3);
                ym5VarArr2[0] = ym5Var4;
                ym5Var4.r(true);
                ym5Var4.o(11.0f, 8.0f, 11.0f, 7.0f);
                ym5Var4.s(10.0f);
                ym5Var4.v(W22);
                ym5Var4.u0 = new ni(ym5Var4, (byte) 9);
                ym5Var4.setTranslationY((-nm.M(100.0f)) + y2);
                ym5Var4.h = nm.M(300.0f);
                ym5Var4.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
                ym5Var4.q(0.0f, x2 - nm.M(4.0f));
                frameLayout3.addView(ym5Var4, nqh.e(-1, 100, 55));
                ym5Var4.y();
                break;
        }
    }

    public /* synthetic */ p(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ p(c cVar, ew0 ew0Var, String str, String str2) {
        this.a = (byte) 16;
        this.b = ew0Var;
        this.c = str;
        this.d = str2;
    }
}
