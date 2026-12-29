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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class p implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ p(ov7 ov7Var, String str, kh7 kh7Var, Activity activity) {
        this.a = (byte) 23;
        this.b = ov7Var;
        this.c = str;
        this.d = kh7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0975  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0215  */
    @Override // nbf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        e T;
        t61 t61Var;
        long j;
        na5 na5Var;
        byte[] bArr;
        t61 t61Var2;
        int i = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        switch (this.a) {
            case 0:
                a1 a1Var = (a1) this.b;
                e21 e21Var = (e21) this.c;
                urb urbVar = (urb) this.d;
                e21Var.c(false);
                rd U1 = mk7.w1(a1Var.a).U1();
                U1.b.remove(urbVar);
                U1.d();
                U1.c();
                a1Var.r1();
                break;
            case 1:
                e0 e0Var = (e0) this.b;
                ule uleVar = (ule) this.c;
                srb srbVar = (srb) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                e0Var.Z1.setLoading(false);
                if (tL_error != null) {
                    boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(tL_error.text);
                    FrameLayout frameLayout = e0Var.Y1;
                    if (equalsIgnoreCase) {
                        a1.n1(new v41(frameLayout, uleVar), e0Var.a);
                        break;
                    } else {
                        nu8.v(frameLayout, uleVar, tL_error, false);
                        break;
                    }
                } else {
                    rd U12 = mk7.w1(e0Var.a).U1();
                    ArrayList arrayList = U12.b;
                    if (srbVar instanceof urb) {
                        long j2 = ((urb) srbVar).id;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if ((arrayList.get(i2) instanceof urb) && ((urb) arrayList.get(i2)).id == j2) {
                                e0Var.dismiss();
                                T = LaunchActivity.T();
                                if (T == null) {
                                    v41.b0(T).p(srbVar.emoji_id, fj6.M0(2131754955, null), fj6.a0(null, null, 2131754956, srbVar.title)).j();
                                    break;
                                }
                            }
                        }
                    }
                    arrayList.add(0, srbVar);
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
                e21 e21Var2 = (e21) this.c;
                ze zeVar = (ze) this.d;
                e21Var2.c(false);
                zeVar.dismiss();
                r0Var.dismiss();
                rd U13 = mk7.w1(r0Var.a).U1();
                U13.b.remove(r0Var.d2);
                U13.d();
                U13.c();
                break;
            case 3:
                e10 e10Var = (e10) this.b;
                an5[] an5VarArr = (an5[]) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                View view = (View) obj;
                CharSequence charSequence = (CharSequence) obj2;
                an5 an5Var = an5VarArr[0];
                if (an5Var != null) {
                    an5Var.f(true);
                }
                SpannableStringBuilder W2 = nm.W2(charSequence);
                float x = ((View) ((View) view.getParent()).getParent()).getX() + ((View) view.getParent()).getX() + view.getX();
                float y = ((View) ((View) view.getParent()).getParent()).getY() + ((View) view.getParent()).getY() + view.getY();
                if (view instanceof s61) {
                    Layout layout = ((s61) view).getLayout();
                    CharSequence text = layout.getText();
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        t61[] t61VarArr = (t61[]) spanned.getSpans(0, text.length(), t61.class);
                        if (t61VarArr.length > 0 && (t61Var = t61VarArr[0]) != null) {
                            x += layout.getPrimaryHorizontal(spanned.getSpanStart(t61Var)) + (t61VarArr[0].a() / 2);
                            y += layout.getLineTop(layout.getLineForOffset(r9));
                        }
                    }
                }
                an5 an5Var2 = new an5(e10Var.getContext(), 3);
                an5VarArr[0] = an5Var2;
                an5Var2.r(true);
                an5Var2.o(11.0f, 8.0f, 11.0f, 7.0f);
                an5Var2.s(10.0f);
                an5Var2.v(W2);
                an5Var2.u0 = new ni(an5Var2, r2 ? (byte) 1 : (byte) 0);
                an5Var2.setTranslationY((-nm.M(100.0f)) + y);
                an5Var2.h = nm.M(300.0f);
                an5Var2.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
                an5Var2.q(0.0f, x - nm.M(4.0f));
                frameLayout2.addView(an5Var2, euh.e(-1, 100, 55));
                an5Var2.y();
                break;
            case 4:
                hx0 hx0Var = (hx0) this.b;
                fx0 fx0Var = (fx0) this.c;
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.d;
                String str = (String) obj;
                ArrayList arrayList2 = (ArrayList) obj2;
                if (TextUtils.isEmpty(str)) {
                    hx0Var.u(fx0Var, "prepared_message_sent", null);
                    lw0 lw0Var = hx0Var.c;
                    if (lw0Var != null) {
                        lw0Var.l();
                    }
                    nm.i3(new j20(botWebViewContainer$BotWebViewProxy, arrayList2, (byte) 22), 500L);
                    break;
                } else {
                    hx0Var.u(fx0Var, "prepared_message_failed", hx0.x(str, "error"));
                    break;
                }
            case 5:
                float[] fArr = (float[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                jg7 jg7Var = (jg7) this.d;
                fArr[0] = ((Float) obj).floatValue();
                zArr[0] = ((Boolean) obj2).booleanValue();
                nm.r(jg7Var);
                nm.h3(jg7Var);
                break;
            case 6:
                yv1 yv1Var = (yv1) this.b;
                o3e o3eVar = (o3e) this.c;
                ap1 ap1Var = (ap1) this.d;
                Boolean bool = (Boolean) obj;
                d5d d5dVar = (d5d) obj2;
                yv1Var.getClass();
                if (bool.booleanValue() && !(d5dVar instanceof j5d)) {
                    Iterator it = yv1Var.uc.keySet().iterator();
                    while (it.hasNext() && yv1Var.uc.size() > 5) {
                        it.next();
                        it.remove();
                    }
                    yv1Var.uc.put(o3eVar.message, d5dVar);
                }
                ap1Var.a(bool, d5dVar);
                break;
            case 7:
                ((ConnectionsManager) this.b).lambda$sendRequestTypedAndProcessUpdates$4((Executor) this.c, (nbf) this.d, (y1d) obj, (TLRPC.TL_error) obj2);
                break;
            case 8:
                final an3 an3Var = (an3) this.b;
                vj1 vj1Var = (vj1) this.c;
                ze zeVar2 = (ze) this.d;
                e eVar = (e) obj;
                final Long l = (Long) obj2;
                bw0 bw0Var = new bw0((Object) an3Var, (Object) l, (Object) vj1Var, (Object) eVar, (byte) 7);
                xi7 xi7Var = new xi7(an3Var, zeVar2, l, (byte) 17);
                final Object[] objArr5 = objArr == true ? 1 : 0;
                ubf ubfVar = new ubf() { // from class: tk3
                    @Override // ubf
                    public final void a(Object obj3) {
                        byte b = objArr5;
                        Long l2 = l;
                        switch (b) {
                            case 0:
                                Runnable runnable = (Runnable) obj3;
                                an3 an3Var2 = an3Var;
                                if (an3Var2.K.bot_admin_rights == null) {
                                    runnable.run();
                                    break;
                                } else {
                                    k2d b2 = an3Var2.getMessagesController().b2(Long.valueOf(an3Var2.L));
                                    mk7 messagesController = an3Var2.getMessagesController();
                                    long longValue = l2.longValue();
                                    TLRPC.RequestPeerType requestPeerType = an3Var2.K;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                                    Boolean bool2 = requestPeerType.bot_participant;
                                    messagesController.i5(longValue, b2, tL_chatAdminRights, null, false, an3Var2, bool2 == null || !bool2.booleanValue(), true, null, runnable, new cg(runnable, (byte) 10));
                                    break;
                                }
                            default:
                                Runnable runnable2 = (Runnable) obj3;
                                an3 an3Var3 = an3Var;
                                if (an3Var3.K.user_admin_rights == null) {
                                    runnable2.run();
                                    break;
                                } else {
                                    an3Var3.getMessagesController().i5(l2.longValue(), t9f.h(an3Var3.getAccountInstance().a).f(), mf2.x0(an3Var3.getMessagesController().O0(l2).admin_rights, an3Var3.K.user_admin_rights), null, true, an3Var3, false, true, null, runnable2, new cg(runnable2, (byte) 9));
                                    break;
                                }
                        }
                    }
                };
                final byte b = r2 ? (byte) 1 : (byte) 0;
                Utilities.v(0, bw0Var, xi7Var, ubfVar, new ubf() { // from class: tk3
                    @Override // ubf
                    public final void a(Object obj3) {
                        byte b2 = b;
                        Long l2 = l;
                        switch (b2) {
                            case 0:
                                Runnable runnable = (Runnable) obj3;
                                an3 an3Var2 = an3Var;
                                if (an3Var2.K.bot_admin_rights == null) {
                                    runnable.run();
                                    break;
                                } else {
                                    k2d b22 = an3Var2.getMessagesController().b2(Long.valueOf(an3Var2.L));
                                    mk7 messagesController = an3Var2.getMessagesController();
                                    long longValue = l2.longValue();
                                    TLRPC.RequestPeerType requestPeerType = an3Var2.K;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                                    Boolean bool2 = requestPeerType.bot_participant;
                                    messagesController.i5(longValue, b22, tL_chatAdminRights, null, false, an3Var2, bool2 == null || !bool2.booleanValue(), true, null, runnable, new cg(runnable, (byte) 10));
                                    break;
                                }
                            default:
                                Runnable runnable2 = (Runnable) obj3;
                                an3 an3Var3 = an3Var;
                                if (an3Var3.K.user_admin_rights == null) {
                                    runnable2.run();
                                    break;
                                } else {
                                    an3Var3.getMessagesController().i5(l2.longValue(), t9f.h(an3Var3.getAccountInstance().a).f(), mf2.x0(an3Var3.getMessagesController().O0(l2).admin_rights, an3Var3.K.user_admin_rights), null, true, an3Var3, false, true, null, runnable2, new cg(runnable2, (byte) 9));
                                    break;
                                }
                        }
                    }
                }, new yv0(an3Var, zeVar2, l, vj1Var, eVar, (byte) 5));
                break;
            case 9:
                h15 h15Var = (h15) this.b;
                ubf ubfVar2 = (ubf) this.c;
                e15 e15Var = (e15) this.d;
                gid gidVar = (gid) obj;
                if (gidVar == null) {
                    ubfVar2.a(null);
                    break;
                } else {
                    h15Var.getMessagesController().o4(gidVar.users, false);
                    h15Var.getMessagesController().h4(gidVar.chats, false);
                    ArrayList<rsc> arrayList3 = gidVar.gifts;
                    e15Var.g = arrayList3;
                    ubfVar2.a(arrayList3);
                    break;
                }
            case 10:
                h15 h15Var2 = (h15) this.b;
                e15 e15Var2 = (e15) this.c;
                j00 j00Var = (j00) this.d;
                zhd zhdVar = (zhd) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                e15Var2.f = false;
                if (zhdVar instanceof aid) {
                    Utilities.d.b(new pg2(h15Var2, (aid) zhdVar, (byte) 4));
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
                o35 o35Var = (o35) this.b;
                e21 e21Var3 = (e21) this.c;
                ze zeVar3 = (ze) this.d;
                y1d y1dVar = (y1d) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (y1dVar != null && tL_error3 == null) {
                    mk7.w1(o35Var.a).d4(y1dVar, false);
                }
                nm.h3(new j35((Object) o35Var, (Object) e21Var3, (Object) zeVar3, (Object) y1dVar, (Object) tL_error3, (byte) 0));
                break;
            case 12:
                c cVar = (c) this.b;
                String str2 = (String) this.c;
                nbf nbfVar = (nbf) this.d;
                gmd gmdVar = (gmd) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                int i3 = cVar.a;
                if (gmdVar == null || gmdVar.addresses.size() <= 0) {
                    cVar.r0(new xi7(cVar, nbfVar, str2, (byte) 21), str2);
                    break;
                } else {
                    mk7.w1(i3).o4(gmdVar.users, false);
                    cn7.c0(i3).s1(gmdVar.users, null, true, true);
                    x4d x4dVar = gmdVar.addresses.get(0);
                    long j3 = x4dVar.user_id;
                    if (j3 != 0) {
                        cVar.P.put(Long.valueOf(j3), x4dVar);
                    }
                    cVar.Q.put(x4dVar.address, x4dVar);
                    nbfVar.a(x4dVar, tL_error4 != null ? tL_error4.text : null);
                    break;
                }
                break;
            case 13:
                c cVar2 = (c) this.b;
                nbf nbfVar2 = (nbf) this.c;
                k2d k2dVar = (k2d) this.d;
                gmd gmdVar2 = (gmd) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (gmdVar2 == null || gmdVar2.addresses.size() <= 0) {
                    nbfVar2.a(null, tL_error5 == null ? null : tL_error5.text);
                    break;
                } else {
                    mk7.w1(cVar2.a).o4(gmdVar2.users, false);
                    x4d x4dVar2 = gmdVar2.addresses.get(0);
                    long j4 = x4dVar2.user_id;
                    if (j4 != 0) {
                        long j5 = k2dVar.id;
                        if (j4 == j5) {
                            cVar2.P.put(Long.valueOf(j5), x4dVar2);
                            cVar2.Q.put(x4dVar2.address, x4dVar2);
                            nbfVar2.a(x4dVar2, null);
                            break;
                        }
                    }
                    nbfVar2.a(null, tL_error5 == null ? null : tL_error5.text);
                    break;
                }
                break;
            case 14:
                c cVar3 = (c) this.b;
                ubf ubfVar3 = (ubf) this.c;
                v4d v4dVar = (v4d) this.d;
                pa5 pa5Var = (pa5) obj;
                String str3 = (String) obj2;
                if (str3 == null) {
                    if (pa5Var != null) {
                        fb5 fb5Var = cVar3.c;
                        if (fb5Var == null) {
                            ubfVar3.a("STORAGE_NULL");
                            break;
                        } else if (TextUtils.equals(fb5Var.c, v4dVar.address)) {
                            cVar3.c.q(t9f.h(cVar3.a).e(), v4dVar.public_key, pa5Var, new ox1(pa5Var.b(), ubfVar3, (byte) 27));
                            break;
                        } else {
                            ubfVar3.a("STORAGE_CHANGED");
                            break;
                        }
                    } else {
                        str3 = "LOCAL_STORAGE_ERROR";
                    }
                }
                ubfVar3.a(str3);
                break;
            case 15:
                c cVar4 = (c) this.b;
                wy6 wy6Var = (wy6) this.c;
                String str4 = (String) this.d;
                fmd fmdVar = (fmd) obj;
                if (fmdVar != null && !fmdVar.transactions.isEmpty()) {
                    TL_wallet.walletTransaction wallettransaction = fmdVar.transactions.get(0);
                    cVar4.O.put(str4, wallettransaction);
                    wy6Var.a(wallettransaction);
                    break;
                } else {
                    wy6Var.a(null);
                    break;
                }
            case 16:
                ew0 ew0Var = (ew0) this.b;
                String str5 = (String) this.c;
                String str6 = (String) this.d;
                pa5 pa5Var2 = (pa5) obj;
                String str7 = (String) obj2;
                if (pa5Var2 == null) {
                    c.o("decrypting transaction comment, failed to get secret phrase");
                    ew0Var.a(null, str7 != null ? str7 : "NULL_ERROR");
                    break;
                } else {
                    try {
                        ew0Var.a(WalletEngine2.decryptComment(pa5Var2, str5, str6), null);
                        break;
                    } catch (Exception e) {
                        c.p("failed to decrypt comment", e);
                        ew0Var.a(null, e.getMessage() != null ? e.getMessage() : "NULL_ERROR");
                        return;
                    }
                }
            case 17:
                c cVar5 = (c) this.b;
                ox1 ox1Var = (ox1) this.c;
                qee qeeVar = (qee) this.d;
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj;
                String str8 = (String) obj2;
                if (importedWalletProof == null) {
                    ox1Var.a(str8 != null ? str8 : "NULL_ERROR");
                    break;
                } else {
                    s4d s4dVar = new s4d();
                    qeeVar.proof = s4dVar;
                    s4dVar.timestamp = importedWalletProof.timestamp;
                    s4dVar.signature = importedWalletProof.signature;
                    ConnectionsManager.getInstance(cVar5.a).sendRequestTyped(qeeVar, new lc(objArr2 == true ? 1 : 0), new kg2((Object) cVar5, (Object) ox1Var, (byte) 20));
                    break;
                }
            case 18:
                c cVar6 = (c) this.b;
                iuf iufVar = (iuf) this.c;
                ma5 ma5Var = (ma5) this.d;
                pa5 pa5Var3 = (pa5) obj;
                String str9 = (String) obj2;
                int i4 = cVar6.a;
                if (pa5Var3 == null) {
                    c.o("disable backup: no current phrase ".concat(str9 == null ? "NULL_ERROR" : str9));
                    iufVar.a(str9 != null ? str9 : "NULL_ERROR");
                    break;
                } else {
                    c.V("disable backup: ready!");
                    if (cVar6.b == null) {
                        c.o("disable backup: no engine");
                        iufVar.a("NULL_ENGINE");
                        break;
                    } else {
                        String A = cVar6.A();
                        byte[] G = cVar6.G();
                        if (TextUtils.isEmpty(A)) {
                            c.o("disable backup: empty address");
                            iufVar.a("NULL_ADDRESS");
                            break;
                        } else if (G == null || G.length <= 0) {
                            c.o("disable backup: no public key");
                            iufVar.a("NULL_PUBLIC_KEY");
                            break;
                        } else {
                            try {
                                pa5 b2 = ma5Var.b.b();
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
                                qp1 qp1Var = new qp1(cVar6, b2, wallettransaction2, J, (byte) 22);
                                bfe bfeVar = ma5Var.a;
                                wallettransaction2.gasless = bfeVar.data_gasless != null;
                                wallettransaction2.random_id = bfeVar.random_id;
                                wallettransaction2.gaslessMessageBodyHash = bfeVar.gaslessMessageBodyHash;
                                wallettransaction2.normalMessageBodyHash = bfeVar.normalMessageBodyHash;
                                cVar6.p.add(0, wallettransaction2);
                                J.l();
                                J.j();
                                cVar6.g0();
                                iufVar.a(null);
                                c.V("disable backup: prepared sendTransfer, sending");
                                ConnectionsManager.getInstance(i4).sendRequestTyped(ma5Var.a, new lc(objArr3 == true ? 1 : 0), new ao1(cVar6, qp1Var, ma5Var, b2, wallettransaction2, (byte) 3));
                                break;
                            } catch (IllegalStateException unused) {
                                iufVar.a("CANCELLED");
                                return;
                            }
                        }
                    }
                }
                break;
            case 19:
                nm.h3(new j35(this.b, obj, this.c, this.d, obj2, (byte) 2));
                break;
            case 20:
                uc5 uc5Var = (uc5) this.b;
                zzf zzfVar = (zzf) this.c;
                ca5 ca5Var = (ca5) this.d;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                uc5Var.getClass();
                Arrays.fill((byte[]) zzfVar.c, (byte) 0);
                ca5Var.a((tL_error6 == null && mob.d(psb.b, tLEnumObject)) ? null : uc5.z(tL_error6, "submitConnectResult"));
                if (uc5Var.e < 0) {
                    uc5Var.e = uc5Var.f.sendRequestTyped(new r0e((byte) 15), new lc(objArr4 == true ? 1 : 0), new jz4((Object) uc5Var, (byte) 8));
                    break;
                }
                break;
            case 21:
                uc5 uc5Var2 = (uc5) this.b;
                rc5 rc5Var = (rc5) this.c;
                z82 z82Var = (z82) this.d;
                TL_wallet.walletTransaction wallettransaction3 = (TL_wallet.walletTransaction) obj;
                Object obj3 = (String) obj2;
                uc5Var2.getClass();
                rc5Var.p = (rc5Var.n || uc5Var2.i(rc5Var) || !uc5Var2.A(rc5Var) || wallettransaction3 == null || !wallettransaction3.traceSucceeded || wallettransaction3.traceIncomplete) ? false : true;
                z82Var.a(wallettransaction3, obj3);
                break;
            case 22:
                ((po6) this.b).x((String) this.c, (hac) obj, (jac) obj2, (String) this.d, true);
                break;
            case 23:
                ov7 ov7Var = (ov7) this.b;
                String str10 = (String) this.c;
                kh7 kh7Var = (kh7) this.d;
                Boolean bool3 = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool3.booleanValue()) {
                        ov7Var.d().m(str10, false);
                    }
                    kh7Var.run();
                    f21.p(str10);
                    break;
                }
                break;
            case 24:
                boolean[] zArr2 = (boolean[]) this.b;
                s28 s28Var = (s28) this.c;
                k08 k08Var = (k08) this.d;
                TL_wallet.walletTransaction wallettransaction4 = (TL_wallet.walletTransaction) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    nm.r(s28Var);
                    if (wallettransaction4 != null) {
                        long j6 = wallettransaction4.fee;
                        if (j6 > 0) {
                            j = j6;
                            k08Var.a(Long.valueOf(j));
                            break;
                        }
                    }
                    j = 0;
                    k08Var.a(Long.valueOf(j));
                }
                break;
            case 25:
                u1b u1bVar = (u1b) this.b;
                nbf nbfVar3 = (nbf) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                pid pidVar = (pid) obj;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                if (u1bVar != null) {
                    u1bVar.a(Boolean.FALSE);
                }
                if (pidVar instanceof rid) {
                    rid ridVar = (rid) pidVar;
                    if (!TextUtils.isEmpty(ridVar.nft_address)) {
                        long j7 = ridVar.amount;
                        if (j7 > 0 && (bArr = ridVar.payload) != null && bArr.length > 0 && !ridVar.gasless_available) {
                            na5Var = new na5(ridVar.nft_address, j7, bArr, null, 3);
                            if (na5Var != null) {
                                if (tL_error7 == null) {
                                    tL_error7 = new TLRPC.TL_error();
                                    tL_error7.text = "WALLET_UNSUPPORTED_SEND_MODE";
                                }
                                nbfVar3.a(null, tL_error7);
                                break;
                            } else {
                                na5Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                                na5Var.i = tL_starGiftUnique;
                                na5Var.j = true;
                                nbfVar3.a(na5Var, null);
                                break;
                            }
                        }
                    }
                }
                na5Var = null;
                if (na5Var != null) {
                }
                break;
            case 26:
                dz0 dz0Var = (dz0) this.b;
                mkc mkcVar = (mkc) this.c;
                String str11 = (String) this.d;
                i6d i6dVar = (i6d) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                if (i6dVar != null) {
                    dz0Var.dismiss();
                    while (i < i6dVar.passkeys.size()) {
                        if (TextUtils.equals(i6dVar.passkeys.get(i).id, mkcVar.id)) {
                            i6dVar.passkeys.remove(i);
                            i--;
                        }
                        i++;
                    }
                    e T2 = LaunchActivity.T();
                    if (T2 != null) {
                        PasskeysActivity passkeysActivity = new PasskeysActivity(i6dVar.passkeys);
                        T2.presentFragment(passkeysActivity);
                        nm.i3(new lv7(passkeysActivity, mkcVar, (byte) 23), 150L);
                        break;
                    }
                } else if (tL_error8 != null) {
                    new v41(dz0Var.H, dz0Var.K0).f0(str11, false);
                    break;
                }
                break;
            case 27:
                gn9 gn9Var = (gn9) this.b;
                e21 e21Var4 = (e21) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.d;
                e21Var4.b();
                if (((Boolean) obj).booleanValue()) {
                    gn9Var.S1.d.t(tL_starGiftUnique2);
                    a82 a82Var = gn9Var.c2;
                    if (a82Var != null) {
                        a82Var.a(tL_starGiftUnique2);
                    }
                    gn9Var.dismiss();
                    break;
                }
                break;
            default:
                v4b v4bVar = (v4b) this.b;
                an5[] an5VarArr2 = (an5[]) this.c;
                FrameLayout frameLayout3 = (FrameLayout) this.d;
                View view2 = (View) obj;
                CharSequence charSequence2 = (CharSequence) obj2;
                an5 an5Var3 = an5VarArr2[0];
                if (an5Var3 != null) {
                    an5Var3.f(true);
                }
                SpannableStringBuilder W22 = nm.W2(charSequence2);
                float x2 = ((View) ((View) view2.getParent()).getParent()).getX() + ((View) view2.getParent()).getX() + view2.getX();
                float y2 = ((View) ((View) view2.getParent()).getParent()).getY() + ((View) view2.getParent()).getY() + view2.getY();
                if (view2 instanceof s61) {
                    Layout layout2 = ((s61) view2).getLayout();
                    CharSequence text2 = layout2.getText();
                    if (text2 instanceof Spanned) {
                        Spanned spanned2 = (Spanned) text2;
                        t61[] t61VarArr2 = (t61[]) spanned2.getSpans(0, text2.length(), t61.class);
                        if (t61VarArr2.length > 0 && (t61Var2 = t61VarArr2[0]) != null) {
                            x2 = layout2.getPrimaryHorizontal(spanned2.getSpanStart(t61Var2)) + (t61VarArr2[0].a() / 2) + x2;
                            y2 += layout2.getLineTop(layout2.getLineForOffset(r7));
                        }
                    }
                }
                an5 an5Var4 = new an5(v4bVar.getContext(), 3);
                an5VarArr2[0] = an5Var4;
                an5Var4.r(true);
                an5Var4.o(11.0f, 8.0f, 11.0f, 7.0f);
                an5Var4.s(10.0f);
                an5Var4.v(W22);
                an5Var4.u0 = new ni(an5Var4, (byte) 9);
                an5Var4.setTranslationY((-nm.M(100.0f)) + y2);
                an5Var4.h = nm.M(300.0f);
                an5Var4.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
                an5Var4.q(0.0f, x2 - nm.M(4.0f));
                frameLayout3.addView(an5Var4, euh.e(-1, 100, 55));
                an5Var4.y();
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
