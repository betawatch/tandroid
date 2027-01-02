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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class p implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ p(m7g m7gVar, String str, ka7 ka7Var, Activity activity) {
        this.a = (byte) 23;
        this.b = m7gVar;
        this.c = str;
        this.d = ka7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:324:0x097a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0217  */
    @Override // qjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        e T;
        b61 b61Var;
        long j;
        x55 x55Var;
        byte[] bArr;
        b61 b61Var2;
        byte b = 17;
        int i = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        switch (this.a) {
            case 0:
                a1 a1Var = (a1) this.b;
                o11 o11Var = (o11) this.c;
                cfb cfbVar = (cfb) this.d;
                o11Var.c(false);
                td U1 = rd7.w1(a1Var.a).U1();
                U1.b.remove(cfbVar);
                U1.d();
                U1.c();
                a1Var.r1();
                break;
            case 1:
                e0 e0Var = (e0) this.b;
                ave aveVar = (ave) this.c;
                afb afbVar = (afb) this.d;
                bvb bvbVar = (bvb) obj2;
                e0Var.Z1.setLoading(false);
                if (bvbVar != null) {
                    boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(bvbVar.text);
                    FrameLayout frameLayout = e0Var.Y1;
                    if (equalsIgnoreCase) {
                        a1.n1(new d41(frameLayout, aveVar), e0Var.a);
                        break;
                    } else {
                        qm8.v(frameLayout, aveVar, bvbVar, false);
                        break;
                    }
                } else {
                    td U12 = rd7.w1(e0Var.a).U1();
                    ArrayList arrayList = U12.b;
                    if (afbVar instanceof cfb) {
                        long j2 = ((cfb) afbVar).id;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if ((arrayList.get(i2) instanceof cfb) && ((cfb) arrayList.get(i2)).id == j2) {
                                e0Var.dismiss();
                                T = LaunchActivity.T();
                                if (T == null) {
                                    d41.b0(T).p(afbVar.emoji_id, md6.M0(2131754955, null), md6.a0(null, null, 2131754956, afbVar.title)).j();
                                    break;
                                }
                            }
                        }
                    }
                    arrayList.add(0, afbVar);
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
                o11 o11Var2 = (o11) this.c;
                bf bfVar = (bf) this.d;
                o11Var2.c(false);
                bfVar.dismiss();
                r0Var.dismiss();
                td U13 = rd7.w1(r0Var.a).U1();
                U13.b.remove(r0Var.d2);
                U13.d();
                U13.c();
                break;
            case 3:
                z00 z00Var = (z00) this.b;
                yh5[] yh5VarArr = (yh5[]) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                View view = (View) obj;
                CharSequence charSequence = (CharSequence) obj2;
                yh5 yh5Var = yh5VarArr[0];
                if (yh5Var != null) {
                    yh5Var.f(true);
                }
                SpannableStringBuilder W2 = pm.W2(charSequence);
                float x = ((View) ((View) view.getParent()).getParent()).getX() + ((View) view.getParent()).getX() + view.getX();
                float y = ((View) ((View) view.getParent()).getParent()).getY() + ((View) view.getParent()).getY() + view.getY();
                if (view instanceof a61) {
                    Layout layout = ((a61) view).getLayout();
                    CharSequence text = layout.getText();
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        b61[] b61VarArr = (b61[]) spanned.getSpans(0, text.length(), b61.class);
                        if (b61VarArr.length > 0 && (b61Var = b61VarArr[0]) != null) {
                            x += layout.getPrimaryHorizontal(spanned.getSpanStart(b61Var)) + (b61VarArr[0].a() / 2);
                            y += layout.getLineTop(layout.getLineForOffset(r10));
                        }
                    }
                }
                yh5 yh5Var2 = new yh5(z00Var.getContext(), 3);
                yh5VarArr[0] = yh5Var2;
                yh5Var2.r(true);
                yh5Var2.o(11.0f, 8.0f, 11.0f, 7.0f);
                yh5Var2.s(10.0f);
                yh5Var2.v(W2);
                yh5Var2.u0 = new qi(yh5Var2, r2 ? (byte) 1 : (byte) 0);
                yh5Var2.setTranslationY((-pm.M(100.0f)) + y);
                yh5Var2.h = pm.M(300.0f);
                yh5Var2.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
                yh5Var2.q(0.0f, x - pm.M(4.0f));
                frameLayout2.addView(yh5Var2, f2i.e(-1, 100, 55));
                yh5Var2.y();
                break;
            case 4:
                sw0 sw0Var = (sw0) this.b;
                qw0 qw0Var = (qw0) this.c;
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.d;
                String str = (String) obj;
                ArrayList arrayList2 = (ArrayList) obj2;
                if (TextUtils.isEmpty(str)) {
                    sw0Var.u(qw0Var, "prepared_message_sent", null);
                    wv0 wv0Var = sw0Var.c;
                    if (wv0Var != null) {
                        wv0Var.o();
                    }
                    pm.i3(new d20(botWebViewContainer$BotWebViewProxy, arrayList2, (byte) 22), 500L);
                    break;
                } else {
                    sw0Var.u(qw0Var, "prepared_message_failed", sw0.x(str, "error"));
                    break;
                }
            case 5:
                float[] fArr = (float[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                v97 v97Var = (v97) this.d;
                fArr[0] = ((Float) obj).floatValue();
                zArr[0] = ((Boolean) obj2).booleanValue();
                pm.r(v97Var);
                pm.h3(v97Var);
                break;
            case 6:
                ku1 ku1Var = (ku1) this.b;
                vce vceVar = (vce) this.c;
                co1 co1Var = (co1) this.d;
                Boolean bool = (Boolean) obj;
                xcd xcdVar = (xcd) obj2;
                ku1Var.getClass();
                if (bool.booleanValue() && !(xcdVar instanceof mdd)) {
                    Iterator it = ku1Var.uc.keySet().iterator();
                    while (it.hasNext() && ku1Var.uc.size() > 5) {
                        it.next();
                        it.remove();
                    }
                    ku1Var.uc.put(vceVar.message, xcdVar);
                }
                co1Var.a(bool, xcdVar);
                break;
            case 7:
                ((ConnectionsManager) this.b).lambda$sendRequestTypedAndProcessUpdates$4((Executor) this.c, (qjf) this.d, (k8d) obj, (bvb) obj2);
                break;
            case 8:
                final dk3 dk3Var = (dk3) this.b;
                xi1 xi1Var = (xi1) this.c;
                bf bfVar2 = (bf) this.d;
                e eVar = (e) obj;
                final Long l = (Long) obj2;
                mv0 mv0Var = new mv0((Object) dk3Var, (Object) l, (Object) xi1Var, (Object) eVar, (byte) 7);
                ec7 ec7Var = new ec7(dk3Var, bfVar2, l, b);
                final Object[] objArr5 = objArr == true ? 1 : 0;
                xjf xjfVar = new xjf() { // from class: zh3
                    @Override // xjf
                    public final void a(Object obj3) {
                        byte b2 = objArr5;
                        Long l2 = l;
                        switch (b2) {
                            case 0:
                                Runnable runnable = (Runnable) obj3;
                                dk3 dk3Var2 = dk3Var;
                                if (dk3Var2.K.bot_admin_rights == null) {
                                    runnable.run();
                                    break;
                                } else {
                                    w8d b22 = dk3Var2.getMessagesController().b2(Long.valueOf(dk3Var2.L));
                                    dk3Var2.getMessagesController().i5(l2.longValue(), b22, dk3Var2.K.bot_admin_rights, null, false, dk3Var2, !r4.bot_participant, true, null, runnable, new gg(runnable, (byte) 10));
                                    break;
                                }
                            default:
                                Runnable runnable2 = (Runnable) obj3;
                                dk3 dk3Var3 = dk3Var;
                                if (dk3Var3.K.user_admin_rights == null) {
                                    runnable2.run();
                                    break;
                                } else {
                                    dk3Var3.getMessagesController().i5(l2.longValue(), yhf.h(dk3Var3.getAccountInstance().a).f(), hd2.x0(dk3Var3.getMessagesController().O0(l2).admin_rights, dk3Var3.K.user_admin_rights), null, true, dk3Var3, false, true, null, runnable2, new gg(runnable2, (byte) 9));
                                    break;
                                }
                        }
                    }
                };
                final byte b2 = r2 ? (byte) 1 : (byte) 0;
                Utilities.v(0, mv0Var, ec7Var, xjfVar, new xjf() { // from class: zh3
                    @Override // xjf
                    public final void a(Object obj3) {
                        byte b22 = b2;
                        Long l2 = l;
                        switch (b22) {
                            case 0:
                                Runnable runnable = (Runnable) obj3;
                                dk3 dk3Var2 = dk3Var;
                                if (dk3Var2.K.bot_admin_rights == null) {
                                    runnable.run();
                                    break;
                                } else {
                                    w8d b222 = dk3Var2.getMessagesController().b2(Long.valueOf(dk3Var2.L));
                                    dk3Var2.getMessagesController().i5(l2.longValue(), b222, dk3Var2.K.bot_admin_rights, null, false, dk3Var2, !r4.bot_participant, true, null, runnable, new gg(runnable, (byte) 10));
                                    break;
                                }
                            default:
                                Runnable runnable2 = (Runnable) obj3;
                                dk3 dk3Var3 = dk3Var;
                                if (dk3Var3.K.user_admin_rights == null) {
                                    runnable2.run();
                                    break;
                                } else {
                                    dk3Var3.getMessagesController().i5(l2.longValue(), yhf.h(dk3Var3.getAccountInstance().a).f(), hd2.x0(dk3Var3.getMessagesController().O0(l2).admin_rights, dk3Var3.K.user_admin_rights), null, true, dk3Var3, false, true, null, runnable2, new gg(runnable2, (byte) 9));
                                    break;
                                }
                        }
                    }
                }, new jv0(dk3Var, bfVar2, l, xi1Var, eVar, (byte) 5));
                break;
            case 9:
                xw4 xw4Var = (xw4) this.b;
                xjf xjfVar2 = (xjf) this.c;
                uw4 uw4Var = (uw4) this.d;
                drd drdVar = (drd) obj;
                if (drdVar == null) {
                    xjfVar2.a(null);
                    break;
                } else {
                    xw4Var.getMessagesController().o4(drdVar.users, false);
                    xw4Var.getMessagesController().h4(drdVar.chats, false);
                    ArrayList<ywc> arrayList3 = drdVar.gifts;
                    uw4Var.g = arrayList3;
                    xjfVar2.a(arrayList3);
                    break;
                }
            case 10:
                xw4 xw4Var2 = (xw4) this.b;
                uw4 uw4Var2 = (uw4) this.c;
                e00 e00Var = (e00) this.d;
                tqd tqdVar = (tqd) obj;
                bvb bvbVar2 = (bvb) obj2;
                uw4Var2.f = false;
                if (tqdVar instanceof uqd) {
                    Utilities.d.b(new he2(xw4Var2, (uqd) tqdVar, (byte) 4));
                    e00Var.a(Boolean.TRUE, null);
                    break;
                } else {
                    Boolean bool2 = Boolean.FALSE;
                    if (bvbVar2 != null) {
                        e00Var.a(bool2, bvbVar2.text);
                        break;
                    } else {
                        e00Var.a(bool2, null);
                        break;
                    }
                }
            case 11:
                bz4 bz4Var = (bz4) this.b;
                o11 o11Var3 = (o11) this.c;
                bf bfVar3 = (bf) this.d;
                k8d k8dVar = (k8d) obj;
                bvb bvbVar3 = (bvb) obj2;
                if (k8dVar != null && bvbVar3 == null) {
                    rd7.w1(bz4Var.a).d4(k8dVar, false);
                }
                pm.h3(new xy4((Object) bz4Var, (Object) o11Var3, (Object) bfVar3, (Object) k8dVar, (Object) bvbVar3, (byte) 0));
                break;
            case 12:
                c cVar = (c) this.b;
                String str2 = (String) this.c;
                qjf qjfVar = (qjf) this.d;
                nvd nvdVar = (nvd) obj;
                bvb bvbVar4 = (bvb) obj2;
                int i3 = cVar.a;
                if (nvdVar == null || nvdVar.addresses.size() <= 0) {
                    cVar.r0(new ec7(cVar, qjfVar, str2, (byte) 21), str2);
                    break;
                } else {
                    rd7.w1(i3).o4(nvdVar.users, false);
                    hg7.c0(i3).s1(nvdVar.users, null, true, true);
                    qcd qcdVar = nvdVar.addresses.get(0);
                    long j3 = qcdVar.user_id;
                    if (j3 != 0) {
                        cVar.P.put(Long.valueOf(j3), qcdVar);
                    }
                    cVar.Q.put(qcdVar.address, qcdVar);
                    qjfVar.a(qcdVar, bvbVar4 != null ? bvbVar4.text : null);
                    break;
                }
                break;
            case 13:
                c cVar2 = (c) this.b;
                qjf qjfVar2 = (qjf) this.c;
                w8d w8dVar = (w8d) this.d;
                nvd nvdVar2 = (nvd) obj;
                bvb bvbVar5 = (bvb) obj2;
                if (nvdVar2 == null || nvdVar2.addresses.size() <= 0) {
                    qjfVar2.a(null, bvbVar5 == null ? null : bvbVar5.text);
                    break;
                } else {
                    rd7.w1(cVar2.a).o4(nvdVar2.users, false);
                    qcd qcdVar2 = nvdVar2.addresses.get(0);
                    long j4 = qcdVar2.user_id;
                    if (j4 != 0) {
                        long j5 = w8dVar.id;
                        if (j4 == j5) {
                            cVar2.P.put(Long.valueOf(j5), qcdVar2);
                            cVar2.Q.put(qcdVar2.address, qcdVar2);
                            qjfVar2.a(qcdVar2, null);
                            break;
                        }
                    }
                    qjfVar2.a(null, bvbVar5 == null ? null : bvbVar5.text);
                    break;
                }
                break;
            case 14:
                c cVar3 = (c) this.b;
                xjf xjfVar3 = (xjf) this.c;
                fcd fcdVar = (fcd) this.d;
                z55 z55Var = (z55) obj;
                String str3 = (String) obj2;
                if (str3 == null) {
                    if (z55Var != null) {
                        p65 p65Var = cVar3.c;
                        if (p65Var == null) {
                            xjfVar3.a("STORAGE_NULL");
                            break;
                        } else if (TextUtils.equals(p65Var.c, fcdVar.address)) {
                            cVar3.c.q(yhf.h(cVar3.a).e(), fcdVar.public_key, z55Var, new aw1(z55Var.b(), xjfVar3, (byte) 27));
                            break;
                        } else {
                            xjfVar3.a("STORAGE_CHANGED");
                            break;
                        }
                    } else {
                        str3 = "LOCAL_STORAGE_ERROR";
                    }
                }
                xjfVar3.a(str3);
                break;
            case 15:
                c cVar4 = (c) this.b;
                rq6 rq6Var = (rq6) this.c;
                String str4 = (String) this.d;
                mvd mvdVar = (mvd) obj;
                if (mvdVar != null && !mvdVar.transactions.isEmpty()) {
                    TL_wallet.walletTransaction wallettransaction = mvdVar.transactions.get(0);
                    cVar4.O.put(str4, wallettransaction);
                    rq6Var.a(wallettransaction);
                    break;
                } else {
                    rq6Var.a(null);
                    break;
                }
                break;
            case 16:
                pv0 pv0Var = (pv0) this.b;
                String str5 = (String) this.c;
                String str6 = (String) this.d;
                z55 z55Var2 = (z55) obj;
                String str7 = (String) obj2;
                if (z55Var2 == null) {
                    c.o("decrypting transaction comment, failed to get secret phrase");
                    if (str7 == null) {
                        str7 = "NULL_ERROR";
                    }
                    pv0Var.a(null, str7);
                    break;
                } else {
                    try {
                        pv0Var.a(WalletEngine2.decryptComment(z55Var2, str5, str6), null);
                        break;
                    } catch (Exception e) {
                        c.p("failed to decrypt comment", e);
                        pv0Var.a(null, e.getMessage() != null ? e.getMessage() : "NULL_ERROR");
                        return;
                    }
                }
            case 17:
                c cVar5 = (c) this.b;
                aw1 aw1Var = (aw1) this.c;
                zne zneVar = (zne) this.d;
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj;
                String str8 = (String) obj2;
                if (importedWalletProof == null) {
                    if (str8 == null) {
                        str8 = "NULL_ERROR";
                    }
                    aw1Var.a(str8);
                    break;
                } else {
                    ccd ccdVar = new ccd();
                    zneVar.proof = ccdVar;
                    ccdVar.timestamp = importedWalletProof.timestamp;
                    ccdVar.signature = importedWalletProof.signature;
                    ConnectionsManager.getInstance(cVar5.a).sendRequestTyped(zneVar, new mc(objArr2 == true ? 1 : 0), new de2((Object) cVar5, (Object) aw1Var, (byte) 20));
                    break;
                }
            case 18:
                c cVar6 = (c) this.b;
                c2g c2gVar = (c2g) this.c;
                w55 w55Var = (w55) this.d;
                z55 z55Var3 = (z55) obj;
                String str9 = (String) obj2;
                int i4 = cVar6.a;
                if (z55Var3 == null) {
                    c.o("disable backup: no current phrase ".concat(str9 == null ? "NULL_ERROR" : str9));
                    if (str9 == null) {
                        str9 = "NULL_ERROR";
                    }
                    c2gVar.a(str9);
                    break;
                } else {
                    c.V("disable backup: ready!");
                    if (cVar6.b == null) {
                        c.o("disable backup: no engine");
                        c2gVar.a("NULL_ENGINE");
                        break;
                    } else {
                        String A = cVar6.A();
                        byte[] G = cVar6.G();
                        if (TextUtils.isEmpty(A)) {
                            c.o("disable backup: empty address");
                            c2gVar.a("NULL_ADDRESS");
                            break;
                        } else if (G == null || G.length <= 0) {
                            c.o("disable backup: no public key");
                            c2gVar.a("NULL_PUBLIC_KEY");
                            break;
                        } else {
                            try {
                                z55 b3 = w55Var.b.b();
                                b J = cVar6.J();
                                TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                                wallettransaction2.key_change = true;
                                wallettransaction2.incoming = false;
                                wallettransaction2.pending = true;
                                wallettransaction2.comment = null;
                                wallettransaction2.comment_encrypted = false;
                                wallettransaction2.date = ConnectionsManager.getInstance(i4).getCurrentTime();
                                wallettransaction2.amount = 0L;
                                icd icdVar = new icd();
                                icdVar.address = A;
                                wallettransaction2.peer = icdVar;
                                po1 po1Var = new po1(cVar6, b3, wallettransaction2, J, (byte) 22);
                                joe joeVar = w55Var.a;
                                wallettransaction2.gasless = joeVar.data_gasless != null;
                                wallettransaction2.random_id = joeVar.random_id;
                                wallettransaction2.gaslessMessageBodyHash = joeVar.gaslessMessageBodyHash;
                                wallettransaction2.normalMessageBodyHash = joeVar.normalMessageBodyHash;
                                cVar6.p.add(0, wallettransaction2);
                                J.l();
                                J.j();
                                cVar6.g0();
                                c2gVar.a(null);
                                c.V("disable backup: prepared sendTransfer, sending");
                                ConnectionsManager.getInstance(i4).sendRequestTyped(w55Var.a, new mc(objArr3 == true ? 1 : 0), new um1(cVar6, po1Var, w55Var, b3, wallettransaction2, (byte) 3));
                                break;
                            } catch (IllegalStateException unused) {
                                c2gVar.a("CANCELLED");
                                return;
                            }
                        }
                    }
                }
                break;
            case 19:
                pm.h3(new xy4(this.b, obj, this.c, this.d, obj2, (byte) 2));
                break;
            case 20:
                e85 e85Var = (e85) this.b;
                f8a f8aVar = (f8a) this.c;
                m55 m55Var = (m55) this.d;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                bvb bvbVar6 = (bvb) obj2;
                e85Var.getClass();
                Arrays.fill((byte[]) f8aVar.b, (byte) 0);
                m55Var.a((bvbVar6 == null && dja.b(xfb.b, tLEnumObject)) ? null : e85.z(bvbVar6, "submitConnectResult"));
                if (e85Var.e < 0) {
                    e85Var.e = e85Var.f.sendRequestTyped(new j9e(b), new mc(objArr4 == true ? 1 : 0), new zu4((Object) e85Var, (byte) 8));
                    break;
                }
                break;
            case 21:
                e85 e85Var2 = (e85) this.b;
                b85 b85Var = (b85) this.c;
                c72 c72Var = (c72) this.d;
                TL_wallet.walletTransaction wallettransaction3 = (TL_wallet.walletTransaction) obj;
                Object obj3 = (String) obj2;
                e85Var2.getClass();
                b85Var.p = (b85Var.n || e85Var2.i(b85Var) || !e85Var2.A(b85Var) || wallettransaction3 == null || !wallettransaction3.traceSucceeded || wallettransaction3.traceIncomplete) ? false : true;
                c72Var.a(wallettransaction3, obj3);
                break;
            case 22:
                ((ui6) this.b).w((String) this.c, (t4c) obj, (v4c) obj2, (String) this.d, true);
                break;
            case 23:
                m7g m7gVar = (m7g) this.b;
                String str10 = (String) this.c;
                ka7 ka7Var = (ka7) this.d;
                Boolean bool3 = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool3.booleanValue()) {
                        m7gVar.s().m(str10, false);
                    }
                    ka7Var.run();
                    i4h.p(str10);
                    break;
                }
                break;
            case 24:
                boolean[] zArr2 = (boolean[]) this.b;
                uv7 uv7Var = (uv7) this.c;
                ot7 ot7Var = (ot7) this.d;
                TL_wallet.walletTransaction wallettransaction4 = (TL_wallet.walletTransaction) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    pm.r(uv7Var);
                    if (wallettransaction4 != null) {
                        long j6 = wallettransaction4.fee;
                        if (j6 > 0) {
                            j = j6;
                            ot7Var.a(Long.valueOf(j));
                            break;
                        }
                    }
                    j = 0;
                    ot7Var.a(Long.valueOf(j));
                }
                break;
            case 25:
                lqa lqaVar = (lqa) this.b;
                qjf qjfVar3 = (qjf) this.c;
                kxc kxcVar = (kxc) this.d;
                mrd mrdVar = (mrd) obj;
                bvb bvbVar7 = (bvb) obj2;
                if (lqaVar != null) {
                    lqaVar.a(Boolean.FALSE);
                }
                if (mrdVar instanceof ord) {
                    ord ordVar = (ord) mrdVar;
                    if (!TextUtils.isEmpty(ordVar.nft_address)) {
                        long j7 = ordVar.amount;
                        if (j7 > 0 && (bArr = ordVar.payload) != null && bArr.length > 0 && !ordVar.gasless_available) {
                            x55Var = new x55(ordVar.nft_address, j7, bArr, null, 3);
                            if (x55Var != null) {
                                if (bvbVar7 == null) {
                                    bvbVar7 = new bvb();
                                    bvbVar7.text = "WALLET_UNSUPPORTED_SEND_MODE";
                                }
                                qjfVar3.a(null, bvbVar7);
                                break;
                            } else {
                                x55Var.h = new ubd();
                                x55Var.i = kxcVar;
                                x55Var.j = true;
                                qjfVar3.a(x55Var, null);
                                break;
                            }
                        }
                    }
                }
                x55Var = null;
                if (x55Var != null) {
                }
                break;
            case 26:
                ny0 ny0Var = (ny0) this.b;
                qlc qlcVar = (qlc) this.c;
                String str11 = (String) this.d;
                ned nedVar = (ned) obj;
                bvb bvbVar8 = (bvb) obj2;
                if (nedVar != null) {
                    ny0Var.dismiss();
                    while (i < nedVar.passkeys.size()) {
                        if (TextUtils.equals(nedVar.passkeys.get(i).id, qlcVar.id)) {
                            nedVar.passkeys.remove(i);
                            i--;
                        }
                        i++;
                    }
                    e T2 = LaunchActivity.T();
                    if (T2 != null) {
                        PasskeysActivity passkeysActivity = new PasskeysActivity(nedVar.passkeys);
                        T2.presentFragment(passkeysActivity);
                        pm.i3(new qo7(passkeysActivity, qlcVar, (byte) 23), 150L);
                        break;
                    }
                } else if (bvbVar8 != null) {
                    new d41(ny0Var.H, ny0Var.K0).g0(str11, false);
                    break;
                }
                break;
            case 27:
                yd9 yd9Var = (yd9) this.b;
                o11 o11Var4 = (o11) this.c;
                kxc kxcVar2 = (kxc) this.d;
                o11Var4.b();
                if (((Boolean) obj).booleanValue()) {
                    yd9Var.S1.d.t(kxcVar2);
                    h62 h62Var = yd9Var.c2;
                    if (h62Var != null) {
                        h62Var.a(kxcVar2);
                    }
                    yd9Var.dismiss();
                    break;
                }
                break;
            default:
                bta btaVar = (bta) this.b;
                yh5[] yh5VarArr2 = (yh5[]) this.c;
                FrameLayout frameLayout3 = (FrameLayout) this.d;
                View view2 = (View) obj;
                CharSequence charSequence2 = (CharSequence) obj2;
                yh5 yh5Var3 = yh5VarArr2[0];
                if (yh5Var3 != null) {
                    yh5Var3.f(true);
                }
                SpannableStringBuilder W22 = pm.W2(charSequence2);
                float x2 = ((View) ((View) view2.getParent()).getParent()).getX() + ((View) view2.getParent()).getX() + view2.getX();
                float y2 = ((View) ((View) view2.getParent()).getParent()).getY() + ((View) view2.getParent()).getY() + view2.getY();
                if (view2 instanceof a61) {
                    Layout layout2 = ((a61) view2).getLayout();
                    CharSequence text2 = layout2.getText();
                    if (text2 instanceof Spanned) {
                        Spanned spanned2 = (Spanned) text2;
                        b61[] b61VarArr2 = (b61[]) spanned2.getSpans(0, text2.length(), b61.class);
                        if (b61VarArr2.length > 0 && (b61Var2 = b61VarArr2[0]) != null) {
                            x2 = layout2.getPrimaryHorizontal(spanned2.getSpanStart(b61Var2)) + (b61VarArr2[0].a() / 2) + x2;
                            y2 += layout2.getLineTop(layout2.getLineForOffset(r8));
                        }
                    }
                }
                yh5 yh5Var4 = new yh5(btaVar.getContext(), 3);
                yh5VarArr2[0] = yh5Var4;
                yh5Var4.r(true);
                yh5Var4.o(11.0f, 8.0f, 11.0f, 7.0f);
                yh5Var4.s(10.0f);
                yh5Var4.v(W22);
                yh5Var4.u0 = new qi(yh5Var4, (byte) 9);
                yh5Var4.setTranslationY((-pm.M(100.0f)) + y2);
                yh5Var4.h = pm.M(300.0f);
                yh5Var4.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
                yh5Var4.q(0.0f, x2 - pm.M(4.0f));
                frameLayout3.addView(yh5Var4, f2i.e(-1, 100, 55));
                yh5Var4.y();
                break;
        }
    }

    public /* synthetic */ p(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ p(c cVar, pv0 pv0Var, String str, String str2) {
        this.a = (byte) 16;
        this.b = pv0Var;
        this.c = str;
        this.d = str2;
    }
}
