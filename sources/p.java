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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class p implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ p(sca scaVar, String str, xc7 xc7Var, Activity activity) {
        this.a = (byte) 23;
        this.b = scaVar;
        this.c = str;
        this.d = xc7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:324:0x097a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0217  */
    @Override // rjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        e T;
        h61 h61Var;
        long j;
        t75 t75Var;
        byte[] bArr;
        h61 h61Var2;
        byte b = 17;
        int i = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        switch (this.a) {
            case 0:
                a1 a1Var = (a1) this.b;
                t11 t11Var = (t11) this.c;
                kkb kkbVar = (kkb) this.d;
                t11Var.c(false);
                td U1 = gg7.w1(a1Var.a).U1();
                U1.b.remove(kkbVar);
                U1.d();
                U1.c();
                a1Var.r1();
                break;
            case 1:
                e0 e0Var = (e0) this.b;
                wue wueVar = (wue) this.c;
                ikb ikbVar = (ikb) this.d;
                jxb jxbVar = (jxb) obj2;
                e0Var.Z1.setLoading(false);
                if (jxbVar != null) {
                    boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(jxbVar.text);
                    FrameLayout frameLayout = e0Var.Y1;
                    if (equalsIgnoreCase) {
                        a1.n1(new j41(frameLayout, wueVar), e0Var.a);
                        break;
                    } else {
                        qp8.v(frameLayout, wueVar, jxbVar, false);
                        break;
                    }
                } else {
                    td U12 = gg7.w1(e0Var.a).U1();
                    ArrayList arrayList = U12.b;
                    if (ikbVar instanceof kkb) {
                        long j2 = ((kkb) ikbVar).id;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if ((arrayList.get(i2) instanceof kkb) && ((kkb) arrayList.get(i2)).id == j2) {
                                e0Var.dismiss();
                                T = LaunchActivity.T();
                                if (T == null) {
                                    j41.b0(T).p(ikbVar.emoji_id, rf6.M0(2131754955, null), rf6.a0(null, null, 2131754956, ikbVar.title)).j();
                                    break;
                                }
                            }
                        }
                    }
                    arrayList.add(0, ikbVar);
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
                t11 t11Var2 = (t11) this.c;
                bf bfVar = (bf) this.d;
                t11Var2.c(false);
                bfVar.dismiss();
                r0Var.dismiss();
                td U13 = gg7.w1(r0Var.a).U1();
                U13.b.remove(r0Var.d2);
                U13.d();
                U13.c();
                break;
            case 3:
                a10 a10Var = (a10) this.b;
                wj5[] wj5VarArr = (wj5[]) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                View view = (View) obj;
                CharSequence charSequence = (CharSequence) obj2;
                wj5 wj5Var = wj5VarArr[0];
                if (wj5Var != null) {
                    wj5Var.f(true);
                }
                SpannableStringBuilder W2 = pm.W2(charSequence);
                float x = ((View) ((View) view.getParent()).getParent()).getX() + ((View) view.getParent()).getX() + view.getX();
                float y = ((View) ((View) view.getParent()).getParent()).getY() + ((View) view.getParent()).getY() + view.getY();
                if (view instanceof g61) {
                    Layout layout = ((g61) view).getLayout();
                    CharSequence text = layout.getText();
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        h61[] h61VarArr = (h61[]) spanned.getSpans(0, text.length(), h61.class);
                        if (h61VarArr.length > 0 && (h61Var = h61VarArr[0]) != null) {
                            x += layout.getPrimaryHorizontal(spanned.getSpanStart(h61Var)) + (h61VarArr[0].a() / 2);
                            y += layout.getLineTop(layout.getLineForOffset(r10));
                        }
                    }
                }
                wj5 wj5Var2 = new wj5(a10Var.getContext(), 3);
                wj5VarArr[0] = wj5Var2;
                wj5Var2.r(true);
                wj5Var2.o(11.0f, 8.0f, 11.0f, 7.0f);
                wj5Var2.s(10.0f);
                wj5Var2.v(W2);
                wj5Var2.u0 = new pi(wj5Var2, r2 ? (byte) 1 : (byte) 0);
                wj5Var2.setTranslationY((-pm.M(100.0f)) + y);
                wj5Var2.h = pm.M(300.0f);
                wj5Var2.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
                wj5Var2.q(0.0f, x - pm.M(4.0f));
                frameLayout2.addView(wj5Var2, g2i.e(-1, 100, 55));
                wj5Var2.y();
                break;
            case 4:
                ww0 ww0Var = (ww0) this.b;
                uw0 uw0Var = (uw0) this.c;
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.d;
                String str = (String) obj;
                ArrayList arrayList2 = (ArrayList) obj2;
                if (TextUtils.isEmpty(str)) {
                    ww0Var.u(uw0Var, "prepared_message_sent", null);
                    aw0 aw0Var = ww0Var.c;
                    if (aw0Var != null) {
                        aw0Var.k();
                    }
                    pm.i3(new e20(botWebViewContainer$BotWebViewProxy, arrayList2, (byte) 22), 500L);
                    break;
                } else {
                    ww0Var.u(uw0Var, "prepared_message_failed", ww0.x(str, "error"));
                    break;
                }
            case 5:
                float[] fArr = (float[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ic7 ic7Var = (ic7) this.d;
                fArr[0] = ((Float) obj).floatValue();
                zArr[0] = ((Boolean) obj2).booleanValue();
                pm.r(ic7Var);
                pm.h3(ic7Var);
                break;
            case 6:
                wu1 wu1Var = (wu1) this.b;
                pce pceVar = (pce) this.c;
                jo1 jo1Var = (jo1) this.d;
                Boolean bool = (Boolean) obj;
                tcd tcdVar = (tcd) obj2;
                wu1Var.getClass();
                if (bool.booleanValue() && !(tcdVar instanceof jdd)) {
                    Iterator it = wu1Var.uc.keySet().iterator();
                    while (it.hasNext() && wu1Var.uc.size() > 5) {
                        it.next();
                        it.remove();
                    }
                    wu1Var.uc.put(pceVar.message, tcdVar);
                }
                jo1Var.a(bool, tcdVar);
                break;
            case 7:
                ((ConnectionsManager) this.b).lambda$sendRequestTypedAndProcessUpdates$4((Executor) this.c, (rjf) this.d, (g8d) obj, (jxb) obj2);
                break;
            case 8:
                final jl3 jl3Var = (jl3) this.b;
                ej1 ej1Var = (ej1) this.c;
                bf bfVar2 = (bf) this.d;
                e eVar = (e) obj;
                final Long l = (Long) obj2;
                qv0 qv0Var = new qv0((Object) jl3Var, (Object) l, (Object) ej1Var, (Object) eVar, (byte) 7);
                se7 se7Var = new se7(jl3Var, bfVar2, l, b);
                final Object[] objArr5 = objArr == true ? 1 : 0;
                yjf yjfVar = new yjf() { // from class: cj3
                    @Override // yjf
                    public final void a(Object obj3) {
                        byte b2 = objArr5;
                        Long l2 = l;
                        switch (b2) {
                            case 0:
                                Runnable runnable = (Runnable) obj3;
                                jl3 jl3Var2 = jl3Var;
                                if (jl3Var2.K.bot_admin_rights == null) {
                                    runnable.run();
                                    break;
                                } else {
                                    s8d b22 = jl3Var2.getMessagesController().b2(Long.valueOf(jl3Var2.L));
                                    gg7 messagesController = jl3Var2.getMessagesController();
                                    long longValue = l2.longValue();
                                    TLRPC.RequestPeerType requestPeerType = jl3Var2.K;
                                    jqb jqbVar = requestPeerType.bot_admin_rights;
                                    Boolean bool2 = requestPeerType.bot_participant;
                                    messagesController.i5(longValue, b22, jqbVar, null, false, jl3Var2, bool2 == null || !bool2.booleanValue(), true, null, runnable, new eg(runnable, (byte) 10));
                                    break;
                                }
                            default:
                                Runnable runnable2 = (Runnable) obj3;
                                jl3 jl3Var3 = jl3Var;
                                if (jl3Var3.K.user_admin_rights == null) {
                                    runnable2.run();
                                    break;
                                } else {
                                    jl3Var3.getMessagesController().i5(l2.longValue(), zhf.h(jl3Var3.getAccountInstance().a).f(), ce2.w0(jl3Var3.getMessagesController().O0(l2).admin_rights, jl3Var3.K.user_admin_rights), null, true, jl3Var3, false, true, null, runnable2, new eg(runnable2, (byte) 9));
                                    break;
                                }
                        }
                    }
                };
                final byte b2 = r2 ? (byte) 1 : (byte) 0;
                Utilities.v(0, qv0Var, se7Var, yjfVar, new yjf() { // from class: cj3
                    @Override // yjf
                    public final void a(Object obj3) {
                        byte b22 = b2;
                        Long l2 = l;
                        switch (b22) {
                            case 0:
                                Runnable runnable = (Runnable) obj3;
                                jl3 jl3Var2 = jl3Var;
                                if (jl3Var2.K.bot_admin_rights == null) {
                                    runnable.run();
                                    break;
                                } else {
                                    s8d b222 = jl3Var2.getMessagesController().b2(Long.valueOf(jl3Var2.L));
                                    gg7 messagesController = jl3Var2.getMessagesController();
                                    long longValue = l2.longValue();
                                    TLRPC.RequestPeerType requestPeerType = jl3Var2.K;
                                    jqb jqbVar = requestPeerType.bot_admin_rights;
                                    Boolean bool2 = requestPeerType.bot_participant;
                                    messagesController.i5(longValue, b222, jqbVar, null, false, jl3Var2, bool2 == null || !bool2.booleanValue(), true, null, runnable, new eg(runnable, (byte) 10));
                                    break;
                                }
                            default:
                                Runnable runnable2 = (Runnable) obj3;
                                jl3 jl3Var3 = jl3Var;
                                if (jl3Var3.K.user_admin_rights == null) {
                                    runnable2.run();
                                    break;
                                } else {
                                    jl3Var3.getMessagesController().i5(l2.longValue(), zhf.h(jl3Var3.getAccountInstance().a).f(), ce2.w0(jl3Var3.getMessagesController().O0(l2).admin_rights, jl3Var3.K.user_admin_rights), null, true, jl3Var3, false, true, null, runnable2, new eg(runnable2, (byte) 9));
                                    break;
                                }
                        }
                    }
                }, new nv0(jl3Var, bfVar2, l, ej1Var, eVar, (byte) 5));
                break;
            case 9:
                ry4 ry4Var = (ry4) this.b;
                yjf yjfVar2 = (yjf) this.c;
                oy4 oy4Var = (oy4) this.d;
                yqd yqdVar = (yqd) obj;
                if (yqdVar == null) {
                    yjfVar2.a(null);
                    break;
                } else {
                    ry4Var.getMessagesController().o4(yqdVar.users, false);
                    ry4Var.getMessagesController().h4(yqdVar.chats, false);
                    ArrayList<bxc> arrayList3 = yqdVar.gifts;
                    oy4Var.g = arrayList3;
                    yjfVar2.a(arrayList3);
                    break;
                }
            case 10:
                ry4 ry4Var2 = (ry4) this.b;
                oy4 oy4Var2 = (oy4) this.c;
                f00 f00Var = (f00) this.d;
                oqd oqdVar = (oqd) obj;
                jxb jxbVar2 = (jxb) obj2;
                oy4Var2.f = false;
                if (oqdVar instanceof pqd) {
                    Utilities.d.b(new cf2(ry4Var2, (pqd) oqdVar, (byte) 4));
                    f00Var.a(Boolean.TRUE, null);
                    break;
                } else {
                    Boolean bool2 = Boolean.FALSE;
                    if (jxbVar2 != null) {
                        f00Var.a(bool2, jxbVar2.text);
                        break;
                    } else {
                        f00Var.a(bool2, null);
                        break;
                    }
                }
            case 11:
                x05 x05Var = (x05) this.b;
                t11 t11Var3 = (t11) this.c;
                bf bfVar3 = (bf) this.d;
                g8d g8dVar = (g8d) obj;
                jxb jxbVar3 = (jxb) obj2;
                if (g8dVar != null && jxbVar3 == null) {
                    gg7.w1(x05Var.a).d4(g8dVar, false);
                }
                pm.h3(new t05((Object) x05Var, (Object) t11Var3, (Object) bfVar3, (Object) g8dVar, (Object) jxbVar3, (byte) 0));
                break;
            case 12:
                c cVar = (c) this.b;
                String str2 = (String) this.c;
                rjf rjfVar = (rjf) this.d;
                ivd ivdVar = (ivd) obj;
                jxb jxbVar4 = (jxb) obj2;
                int i3 = cVar.a;
                if (ivdVar == null || ivdVar.addresses.size() <= 0) {
                    cVar.r0(new se7(cVar, rjfVar, str2, (byte) 21), str2);
                    break;
                } else {
                    gg7.w1(i3).o4(ivdVar.users, false);
                    wi7.c0(i3).s1(ivdVar.users, null, true, true);
                    mcd mcdVar = ivdVar.addresses.get(0);
                    long j3 = mcdVar.user_id;
                    if (j3 != 0) {
                        cVar.P.put(Long.valueOf(j3), mcdVar);
                    }
                    cVar.Q.put(mcdVar.address, mcdVar);
                    rjfVar.a(mcdVar, jxbVar4 != null ? jxbVar4.text : null);
                    break;
                }
                break;
            case 13:
                c cVar2 = (c) this.b;
                rjf rjfVar2 = (rjf) this.c;
                s8d s8dVar = (s8d) this.d;
                ivd ivdVar2 = (ivd) obj;
                jxb jxbVar5 = (jxb) obj2;
                if (ivdVar2 == null || ivdVar2.addresses.size() <= 0) {
                    rjfVar2.a(null, jxbVar5 == null ? null : jxbVar5.text);
                    break;
                } else {
                    gg7.w1(cVar2.a).o4(ivdVar2.users, false);
                    mcd mcdVar2 = ivdVar2.addresses.get(0);
                    long j4 = mcdVar2.user_id;
                    if (j4 != 0) {
                        long j5 = s8dVar.id;
                        if (j4 == j5) {
                            cVar2.P.put(Long.valueOf(j5), mcdVar2);
                            cVar2.Q.put(mcdVar2.address, mcdVar2);
                            rjfVar2.a(mcdVar2, null);
                            break;
                        }
                    }
                    rjfVar2.a(null, jxbVar5 == null ? null : jxbVar5.text);
                    break;
                }
                break;
            case 14:
                c cVar3 = (c) this.b;
                yjf yjfVar3 = (yjf) this.c;
                bcd bcdVar = (bcd) this.d;
                v75 v75Var = (v75) obj;
                String str3 = (String) obj2;
                if (str3 == null) {
                    if (v75Var != null) {
                        l85 l85Var = cVar3.c;
                        if (l85Var == null) {
                            yjfVar3.a("STORAGE_NULL");
                            break;
                        } else if (TextUtils.equals(l85Var.c, bcdVar.address)) {
                            cVar3.c.q(zhf.h(cVar3.a).e(), bcdVar.public_key, v75Var, new mw1(v75Var.b(), yjfVar3, (byte) 27));
                            break;
                        } else {
                            yjfVar3.a("STORAGE_CHANGED");
                            break;
                        }
                    } else {
                        str3 = "LOCAL_STORAGE_ERROR";
                    }
                }
                yjfVar3.a(str3);
                break;
            case 15:
                c cVar4 = (c) this.b;
                av6 av6Var = (av6) this.c;
                String str4 = (String) this.d;
                hvd hvdVar = (hvd) obj;
                if (hvdVar != null && !hvdVar.transactions.isEmpty()) {
                    TL_wallet.walletTransaction wallettransaction = hvdVar.transactions.get(0);
                    cVar4.O.put(str4, wallettransaction);
                    av6Var.a(wallettransaction);
                    break;
                } else {
                    av6Var.a(null);
                    break;
                }
                break;
            case 16:
                tv0 tv0Var = (tv0) this.b;
                String str5 = (String) this.c;
                String str6 = (String) this.d;
                v75 v75Var2 = (v75) obj;
                String str7 = (String) obj2;
                if (v75Var2 == null) {
                    c.o("decrypting transaction comment, failed to get secret phrase");
                    if (str7 == null) {
                        str7 = "NULL_ERROR";
                    }
                    tv0Var.a(null, str7);
                    break;
                } else {
                    try {
                        tv0Var.a(WalletEngine2.decryptComment(v75Var2, str5, str6), null);
                        break;
                    } catch (Exception e) {
                        c.p("failed to decrypt comment", e);
                        tv0Var.a(null, e.getMessage() != null ? e.getMessage() : "NULL_ERROR");
                        return;
                    }
                }
            case 17:
                c cVar5 = (c) this.b;
                mw1 mw1Var = (mw1) this.c;
                rne rneVar = (rne) this.d;
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj;
                String str8 = (String) obj2;
                if (importedWalletProof == null) {
                    if (str8 == null) {
                        str8 = "NULL_ERROR";
                    }
                    mw1Var.a(str8);
                    break;
                } else {
                    ybd ybdVar = new ybd();
                    rneVar.proof = ybdVar;
                    ybdVar.timestamp = importedWalletProof.timestamp;
                    ybdVar.signature = importedWalletProof.signature;
                    ConnectionsManager.getInstance(cVar5.a).sendRequestTyped(rneVar, new mc(objArr2 == true ? 1 : 0), new ye2((Object) cVar5, (Object) mw1Var, (byte) 20));
                    break;
                }
            case 18:
                c cVar6 = (c) this.b;
                g2g g2gVar = (g2g) this.c;
                s75 s75Var = (s75) this.d;
                v75 v75Var3 = (v75) obj;
                String str9 = (String) obj2;
                int i4 = cVar6.a;
                if (v75Var3 == null) {
                    c.o("disable backup: no current phrase ".concat(str9 == null ? "NULL_ERROR" : str9));
                    if (str9 == null) {
                        str9 = "NULL_ERROR";
                    }
                    g2gVar.a(str9);
                    break;
                } else {
                    c.V("disable backup: ready!");
                    if (cVar6.b == null) {
                        c.o("disable backup: no engine");
                        g2gVar.a("NULL_ENGINE");
                        break;
                    } else {
                        String A = cVar6.A();
                        byte[] G = cVar6.G();
                        if (TextUtils.isEmpty(A)) {
                            c.o("disable backup: empty address");
                            g2gVar.a("NULL_ADDRESS");
                            break;
                        } else if (G == null || G.length <= 0) {
                            c.o("disable backup: no public key");
                            g2gVar.a("NULL_PUBLIC_KEY");
                            break;
                        } else {
                            try {
                                v75 b3 = s75Var.b.b();
                                b J = cVar6.J();
                                TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                                wallettransaction2.key_change = true;
                                wallettransaction2.incoming = false;
                                wallettransaction2.pending = true;
                                wallettransaction2.comment = null;
                                wallettransaction2.comment_encrypted = false;
                                wallettransaction2.date = ConnectionsManager.getInstance(i4).getCurrentTime();
                                wallettransaction2.amount = 0L;
                                ecd ecdVar = new ecd();
                                ecdVar.address = A;
                                wallettransaction2.peer = ecdVar;
                                wo1 wo1Var = new wo1(cVar6, b3, wallettransaction2, J, (byte) 22);
                                coe coeVar = s75Var.a;
                                wallettransaction2.gasless = coeVar.data_gasless != null;
                                wallettransaction2.random_id = coeVar.random_id;
                                wallettransaction2.gaslessMessageBodyHash = coeVar.gaslessMessageBodyHash;
                                wallettransaction2.normalMessageBodyHash = coeVar.normalMessageBodyHash;
                                cVar6.p.add(0, wallettransaction2);
                                J.l();
                                J.j();
                                cVar6.g0();
                                g2gVar.a(null);
                                c.V("disable backup: prepared sendTransfer, sending");
                                ConnectionsManager.getInstance(i4).sendRequestTyped(s75Var.a, new mc(objArr3 == true ? 1 : 0), new bn1(cVar6, wo1Var, s75Var, b3, wallettransaction2, (byte) 3));
                                break;
                            } catch (IllegalStateException unused) {
                                g2gVar.a("CANCELLED");
                                return;
                            }
                        }
                    }
                }
                break;
            case 19:
                pm.h3(new t05(this.b, obj, this.c, this.d, obj2, (byte) 2));
                break;
            case 20:
                aa5 aa5Var = (aa5) this.b;
                r7g r7gVar = (r7g) this.c;
                i75 i75Var = (i75) this.d;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                jxb jxbVar6 = (jxb) obj2;
                aa5Var.getClass();
                Arrays.fill((byte[]) r7gVar.b, (byte) 0);
                i75Var.a((jxbVar6 == null && loa.d(flb.b, tLEnumObject)) ? null : aa5.z(jxbVar6, "submitConnectResult"));
                if (aa5Var.e < 0) {
                    aa5Var.e = aa5Var.f.sendRequestTyped(new e9e(b), new mc(objArr4 == true ? 1 : 0), new tw4((Object) aa5Var, (byte) 8));
                    break;
                }
                break;
            case 21:
                aa5 aa5Var2 = (aa5) this.b;
                x95 x95Var = (x95) this.c;
                s72 s72Var = (s72) this.d;
                TL_wallet.walletTransaction wallettransaction3 = (TL_wallet.walletTransaction) obj;
                Object obj3 = (String) obj2;
                aa5Var2.getClass();
                x95Var.p = (x95Var.n || aa5Var2.i(x95Var) || !aa5Var2.A(x95Var) || wallettransaction3 == null || !wallettransaction3.traceSucceeded || wallettransaction3.traceIncomplete) ? false : true;
                s72Var.a(wallettransaction3, obj3);
                break;
            case 22:
                ((yk6) this.b).w((String) this.c, (j6c) obj, (l6c) obj2, (String) this.d, true);
                break;
            case 23:
                sca scaVar = (sca) this.b;
                String str10 = (String) this.c;
                xc7 xc7Var = (xc7) this.d;
                Boolean bool3 = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool3.booleanValue()) {
                        scaVar.j().m(str10, false);
                    }
                    xc7Var.run();
                    j4h.p(str10);
                    break;
                }
                break;
            case 24:
                boolean[] zArr2 = (boolean[]) this.b;
                ky7 ky7Var = (ky7) this.c;
                dw7 dw7Var = (dw7) this.d;
                TL_wallet.walletTransaction wallettransaction4 = (TL_wallet.walletTransaction) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    pm.r(ky7Var);
                    if (wallettransaction4 != null) {
                        long j6 = wallettransaction4.fee;
                        if (j6 > 0) {
                            j = j6;
                            dw7Var.a(Long.valueOf(j));
                            break;
                        }
                    }
                    j = 0;
                    dw7Var.a(Long.valueOf(j));
                }
                break;
            case 25:
                gva gvaVar = (gva) this.b;
                rjf rjfVar3 = (rjf) this.c;
                nxc nxcVar = (nxc) this.d;
                hrd hrdVar = (hrd) obj;
                jxb jxbVar7 = (jxb) obj2;
                if (gvaVar != null) {
                    gvaVar.a(Boolean.FALSE);
                }
                if (hrdVar instanceof jrd) {
                    jrd jrdVar = (jrd) hrdVar;
                    if (!TextUtils.isEmpty(jrdVar.nft_address)) {
                        long j7 = jrdVar.amount;
                        if (j7 > 0 && (bArr = jrdVar.payload) != null && bArr.length > 0 && !jrdVar.gasless_available) {
                            t75Var = new t75(jrdVar.nft_address, j7, bArr, null, 3);
                            if (t75Var != null) {
                                if (jxbVar7 == null) {
                                    jxbVar7 = new jxb();
                                    jxbVar7.text = "WALLET_UNSUPPORTED_SEND_MODE";
                                }
                                rjfVar3.a(null, jxbVar7);
                                break;
                            } else {
                                t75Var.h = new qbd();
                                t75Var.i = nxcVar;
                                t75Var.j = true;
                                rjfVar3.a(t75Var, null);
                                break;
                            }
                        }
                    }
                }
                t75Var = null;
                if (t75Var != null) {
                }
                break;
            case 26:
                sy0 sy0Var = (sy0) this.b;
                tmc tmcVar = (tmc) this.c;
                String str11 = (String) this.d;
                ked kedVar = (ked) obj;
                jxb jxbVar8 = (jxb) obj2;
                if (kedVar != null) {
                    sy0Var.dismiss();
                    while (i < kedVar.passkeys.size()) {
                        if (TextUtils.equals(kedVar.passkeys.get(i).id, tmcVar.id)) {
                            kedVar.passkeys.remove(i);
                            i--;
                        }
                        i++;
                    }
                    e T2 = LaunchActivity.T();
                    if (T2 != null) {
                        PasskeysActivity passkeysActivity = new PasskeysActivity(kedVar.passkeys);
                        T2.presentFragment(passkeysActivity);
                        pm.i3(new dr7(passkeysActivity, tmcVar, (byte) 23), 150L);
                        break;
                    }
                } else if (jxbVar8 != null) {
                    new j41(sy0Var.H, sy0Var.K0).g0(str11, false);
                    break;
                }
                break;
            case 27:
                th9 th9Var = (th9) this.b;
                t11 t11Var4 = (t11) this.c;
                nxc nxcVar2 = (nxc) this.d;
                t11Var4.b();
                if (((Boolean) obj).booleanValue()) {
                    th9Var.S1.d.t(nxcVar2);
                    v62 v62Var = th9Var.c2;
                    if (v62Var != null) {
                        v62Var.a(nxcVar2);
                    }
                    th9Var.dismiss();
                    break;
                }
                break;
            default:
                zxa zxaVar = (zxa) this.b;
                wj5[] wj5VarArr2 = (wj5[]) this.c;
                FrameLayout frameLayout3 = (FrameLayout) this.d;
                View view2 = (View) obj;
                CharSequence charSequence2 = (CharSequence) obj2;
                wj5 wj5Var3 = wj5VarArr2[0];
                if (wj5Var3 != null) {
                    wj5Var3.f(true);
                }
                SpannableStringBuilder W22 = pm.W2(charSequence2);
                float x2 = ((View) ((View) view2.getParent()).getParent()).getX() + ((View) view2.getParent()).getX() + view2.getX();
                float y2 = ((View) ((View) view2.getParent()).getParent()).getY() + ((View) view2.getParent()).getY() + view2.getY();
                if (view2 instanceof g61) {
                    Layout layout2 = ((g61) view2).getLayout();
                    CharSequence text2 = layout2.getText();
                    if (text2 instanceof Spanned) {
                        Spanned spanned2 = (Spanned) text2;
                        h61[] h61VarArr2 = (h61[]) spanned2.getSpans(0, text2.length(), h61.class);
                        if (h61VarArr2.length > 0 && (h61Var2 = h61VarArr2[0]) != null) {
                            x2 = layout2.getPrimaryHorizontal(spanned2.getSpanStart(h61Var2)) + (h61VarArr2[0].a() / 2) + x2;
                            y2 += layout2.getLineTop(layout2.getLineForOffset(r8));
                        }
                    }
                }
                wj5 wj5Var4 = new wj5(zxaVar.getContext(), 3);
                wj5VarArr2[0] = wj5Var4;
                wj5Var4.r(true);
                wj5Var4.o(11.0f, 8.0f, 11.0f, 7.0f);
                wj5Var4.s(10.0f);
                wj5Var4.v(W22);
                wj5Var4.u0 = new pi(wj5Var4, (byte) 9);
                wj5Var4.setTranslationY((-pm.M(100.0f)) + y2);
                wj5Var4.h = pm.M(300.0f);
                wj5Var4.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
                wj5Var4.q(0.0f, x2 - pm.M(4.0f));
                frameLayout3.addView(wj5Var4, g2i.e(-1, 100, 55));
                wj5Var4.y();
                break;
        }
    }

    public /* synthetic */ p(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ p(c cVar, tv0 tv0Var, String str, String str2) {
        this.a = (byte) 16;
        this.b = tv0Var;
        this.c = str;
        this.d = str2;
    }
}
