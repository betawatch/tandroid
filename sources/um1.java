// default package

import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Base64;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.a;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class um1 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ um1(ku1 ku1Var, mq1 mq1Var, nb2 nb2Var, String str, CharacterStyle characterStyle) {
        this.a = (byte) 1;
        this.b = ku1Var;
        this.c = mq1Var;
        this.d = nb2Var;
        this.e = str;
        this.f = characterStyle;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0267  */
    @Override // qjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        boolean z;
        long j;
        boolean z2;
        SpannableString spannableString;
        int i;
        int i2;
        prc prcVar;
        a9c a9cVar;
        String str;
        boolean z3;
        String str2;
        boolean z4;
        String z5;
        String str3;
        boolean z6;
        boolean z7;
        long j2;
        int i3;
        int i4;
        String str4 = "NULL_ERROR";
        byte b = 27;
        byte b2 = 3;
        w8d w8dVar = null;
        r4 = null;
        w8d w8dVar2 = null;
        String str5 = null;
        w8dVar = null;
        int i5 = 0;
        switch (this.a) {
            case 0:
                ku1 ku1Var = (ku1) this.b;
                boolean[] zArr = (boolean[]) this.d;
                mq1 mq1Var = (mq1) this.c;
                w8d[] w8dVarArr = (w8d[]) this.e;
                d6a d6aVar = (d6a) this.f;
                qcd qcdVar = (qcd) obj;
                if (!zArr[0]) {
                    if (mq1Var != null) {
                        mq1Var.c(false);
                    }
                    if (qcdVar != null && qcdVar.user_id != 0) {
                        w8dVar = ku1Var.getMessagesController().b2(Long.valueOf(qcdVar.user_id));
                    }
                    w8dVarArr[0] = w8dVar;
                    d6aVar.run();
                    break;
                }
                break;
            case 1:
                boolean z8 = true;
                ku1 ku1Var2 = (ku1) this.b;
                mq1 mq1Var2 = (mq1) this.c;
                nb2 nb2Var = (nb2) this.d;
                String str6 = (String) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                TLObject tLObject = (TLObject) obj;
                Boolean bool = (Boolean) obj2;
                mq1Var2.c(false);
                if (tLObject instanceof w8d) {
                    j = ((w8d) tLObject).id;
                    z = false;
                } else if (tLObject instanceof jlb) {
                    jlb jlbVar = (jlb) tLObject;
                    j = -jlbVar.id;
                    z = lc2.V(jlbVar);
                    z8 = false;
                } else {
                    z = false;
                    z8 = false;
                    j = 0;
                }
                uv5 L = uv5.L(ku1Var2, nb2Var);
                fu9 fu9Var = new fu9(ku1Var2.getParentActivity(), ku1Var2.Na);
                L.p = new pm1(fu9Var, r8 ? (byte) 1 : (byte) 0);
                boolean z9 = z;
                if (j != 0) {
                    if (z) {
                        i = 2131742908;
                        i2 = R.drawable.msg_channel;
                    } else {
                        i = 2131745124;
                        i2 = R.drawable.msg_discussion;
                    }
                    z2 = z8;
                    L.b(i2, md6.M0(i, null), new lp0(ku1Var2, j, (byte) 4), false);
                    str5 = null;
                } else {
                    z2 = z8;
                }
                L.b(R.drawable.msg_copy, md6.M0(2131746209, str5), new pn1(ku1Var2, fu9Var, str6, (byte) 3), false);
                if (bool.booleanValue()) {
                    L.b(R.drawable.outline_gram_24, md6.M0(2131752596, str5), new tl1(ku1Var2, str6, (byte) 11), false);
                }
                L.k();
                if (j != 0) {
                    spannableString = null;
                    L.n(tLObject, md6.M0(z2 ? 2131742893 : z9 ? 2131742907 : 2131742900, null), new lp0(ku1Var2, j, (byte) 5));
                } else {
                    spannableString = null;
                    L.p(13, pm.M(200.0f), md6.M0(2131747669, null));
                }
                fu9Var.e(L);
                fu9Var.f(nb2Var, characterStyle, spannableString, false);
                ku1Var2.showDialog(fu9Var);
                break;
            case 2:
                ku1 ku1Var3 = (ku1) this.b;
                nq1 nq1Var = (nq1) this.d;
                int[] iArr = (int[]) this.c;
                nb2 nb2Var2 = (nb2) this.e;
                n57 n57Var = (n57) this.f;
                und undVar = (und) obj;
                if (ku1Var3.Kc == nq1Var) {
                    iArr[0] = 0;
                    nq1Var.c(false);
                    if (undVar != null) {
                        ku1Var3.getMessagesController().o4(undVar.users, false);
                        ku1Var3.getMessagesController().h4(undVar.chats, false);
                        int i6 = 0;
                        while (true) {
                            if (i6 < undVar.messages.size()) {
                                a9c a9cVar2 = undVar.messages.get(i6);
                                if (a9cVar2 == null || (prcVar = a9cVar2.rich_message) == null) {
                                    i6++;
                                }
                            } else {
                                prcVar = null;
                            }
                        }
                        if (prcVar != null && (a9cVar = n57Var.k) != null) {
                            a9cVar.rich_message = prcVar;
                            n57Var.o0(null);
                            wt1 wt1Var = ku1Var3.Fd;
                            if (wt1Var != null && nb2Var2 != null) {
                                wt1Var.e(nb2Var2, true, false, true);
                                break;
                            }
                        }
                    }
                }
                break;
            case 3:
                c cVar = (c) this.b;
                po1 po1Var = (po1) this.d;
                w55 w55Var = (w55) this.c;
                z55 z55Var = (z55) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.f;
                k8d k8dVar = (k8d) obj;
                bvb bvbVar = (bvb) obj2;
                f7d I = c.I(k8dVar);
                if (k8dVar != null) {
                    Utilities.d.b(new of4(cVar, k8dVar, b));
                }
                if (I != null) {
                    String str7 = I.msg_hash;
                    if (!TextUtils.isEmpty(str7) && c.B0(str7) != null) {
                        c.V("disable backup: transfer is sent, msg_hash=" + I.msg_hash + ", gasless=" + I.gasless);
                        a aVar = new a(cVar);
                        aVar.a = I.msg_hash;
                        aVar.c = w55Var.c;
                        aVar.b = z55Var;
                        if (I.transaction != null) {
                            aVar.a();
                        } else {
                            cVar.s.add(aVar);
                        }
                        cVar.d(wallettransaction, I);
                        break;
                    }
                }
                po1Var.run();
                if (bvbVar != null && (str = bvbVar.text) != null) {
                    str4 = str;
                }
                c.o("disable backup: sendTransfer: ".concat(str4));
                break;
            case 4:
                c cVar2 = (c) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) this.d;
                u6a u6aVar = (u6a) this.c;
                n57 n57Var2 = (n57) this.e;
                po1 po1Var2 = (po1) this.f;
                k8d k8dVar2 = (k8d) obj;
                bvb bvbVar2 = (bvb) obj2;
                f7d I2 = c.I(k8dVar2);
                if (bvbVar2 == null && I2 != null) {
                    String str8 = I2.msg_hash;
                    if (!TextUtils.isEmpty(str8) && c.B0(str8) != null) {
                        z3 = true;
                        u6aVar.k(n57Var2, k8dVar2, !z3 || (wallettransaction2.pending && !wallettransaction2.failed && !TextUtils.isEmpty(wallettransaction2.id)));
                        if (k8dVar2 != null) {
                            Utilities.d.b(new of4(cVar2, k8dVar2, b));
                        }
                        if (!z3) {
                            c.V("transfer is sent, msg_hash=" + I2.msg_hash + ", gasless=" + I2.gasless);
                            Runnable runnable = (Runnable) cVar2.r.remove(wallettransaction2);
                            if (runnable != null) {
                                runnable.run();
                            }
                            cVar2.d(wallettransaction2, I2);
                            break;
                        } else {
                            po1Var2.run();
                            if (bvbVar2 != null && (str2 = bvbVar2.text) != null) {
                                str4 = str2;
                            }
                            c.o("sendTransfer: ".concat(str4));
                            break;
                        }
                    }
                }
                z3 = false;
                u6aVar.k(n57Var2, k8dVar2, !z3 || (wallettransaction2.pending && !wallettransaction2.failed && !TextUtils.isEmpty(wallettransaction2.id)));
                if (k8dVar2 != null) {
                }
                if (!z3) {
                }
                break;
            case 5:
                e85 e85Var = (e85) this.b;
                xjf xjfVar = (xjf) this.d;
                b85 b85Var = (b85) this.c;
                z55 z55Var2 = (z55) this.e;
                joe joeVar = (joe) this.f;
                k8d k8dVar3 = (k8d) obj;
                bvb bvbVar3 = (bvb) obj2;
                if (k8dVar3 != null) {
                    z4 = k8dVar3.update instanceof f7d;
                    ArrayList<e2d> arrayList = k8dVar3.updates;
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        e2d e2dVar = arrayList.get(i7);
                        i7++;
                        z4 |= e2dVar instanceof f7d;
                    }
                    Utilities.d.b(new f65(e85Var, k8dVar3, (byte) 1));
                } else {
                    z4 = false;
                }
                if (bvbVar3 != null && "WALLET_KEY_MISMATCH".equals(bvbVar3.text)) {
                    e85Var.b.O();
                }
                if (bvbVar3 == null) {
                    if (z4) {
                        i5 = -1;
                        str3 = Base64.encodeToString(joeVar.data_normal, 2);
                        z5 = null;
                        e85Var.y(b85Var, z55Var2, str3, i5, z5, xjfVar);
                        break;
                    }
                    xjfVar.a(e85.z(bvbVar3, "sendTransfer"));
                    break;
                } else {
                    int i8 = bvbVar3.code;
                    if (i8 >= 0 && i8 < 500) {
                        z5 = e85.z(bvbVar3, "sendTransfer");
                        str3 = null;
                        e85Var.y(b85Var, z55Var2, str3, i5, z5, xjfVar);
                    }
                    xjfVar.a(e85.z(bvbVar3, "sendTransfer"));
                }
                break;
            case 6:
                e85 e85Var2 = (e85) this.b;
                ec7 ec7Var = (ec7) this.d;
                y1d y1dVar = (y1d) this.c;
                String str9 = (String) this.e;
                byte[] bArr = (byte[]) this.f;
                z55 z55Var3 = (z55) obj;
                String str10 = (String) obj2;
                e85Var2.getClass();
                if (str10 == null) {
                    if (z55Var3 != null) {
                        z55 b3 = z55Var3.b();
                        m55 m55Var = new m55((Object) b3, (Object) ec7Var, (byte) 6);
                        qoe qoeVar = new qoe();
                        qoeVar.session_id = y1dVar.id;
                        e85Var2.f.sendRequestTyped(qoeVar, new mc(r8 ? (byte) 1 : (byte) 0), new e75(e85Var2, m55Var, b3, y1dVar, str9, bArr));
                        break;
                    } else {
                        str10 = "Recovery phrase is unavailable";
                    }
                }
                ec7Var.a(str10);
                break;
            case 7:
                m7g m7gVar = (m7g) this.b;
                boolean[] zArr2 = (boolean[]) this.d;
                fv fvVar = (fv) this.c;
                w8d[] w8dVarArr2 = (w8d[]) this.e;
                d6a d6aVar2 = (d6a) this.f;
                qcd qcdVar2 = (qcd) obj;
                if (!zArr2[0]) {
                    if (fvVar != null) {
                        fvVar.c(false);
                    }
                    if (qcdVar2 != null && qcdVar2.user_id != 0) {
                        w8dVar2 = m7gVar.s().b2(Long.valueOf(qcdVar2.user_id));
                    }
                    w8dVarArr2[0] = w8dVar2;
                    d6aVar2.run();
                    break;
                }
                break;
            default:
                m7g m7gVar2 = (m7g) this.b;
                fv fvVar2 = (fv) this.d;
                x76 x76Var = (x76) this.c;
                String str11 = (String) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                TLObject tLObject2 = (TLObject) obj;
                Boolean bool2 = (Boolean) obj2;
                m7gVar2.getClass();
                fvVar2.c(false);
                e eVar = (e) m7gVar2.b;
                if (eVar.getParentActivity() != null) {
                    if (tLObject2 instanceof w8d) {
                        j2 = ((w8d) tLObject2).id;
                        z6 = false;
                        z7 = true;
                    } else if (tLObject2 instanceof jlb) {
                        jlb jlbVar2 = (jlb) tLObject2;
                        j2 = -jlbVar2.id;
                        z6 = lc2.V(jlbVar2);
                        z7 = false;
                    } else {
                        z6 = false;
                        z7 = false;
                        j2 = 0;
                    }
                    uv5 L2 = uv5.L(eVar, x76Var);
                    fu9 L3 = m7gVar2.L(L2);
                    if (j2 != 0) {
                        if (z6) {
                            i3 = 2131742908;
                            i4 = R.drawable.msg_channel;
                        } else {
                            i3 = 2131745124;
                            i4 = R.drawable.msg_discussion;
                        }
                        L2.b(i4, md6.M0(i3, null), new oo7(m7gVar2, j2, r8 ? (byte) 1 : (byte) 0), false);
                    }
                    L2.b(R.drawable.msg_copy, md6.M0(2131746209, null), new mo7(m7gVar2, L3, str11, b2), false);
                    if (bool2.booleanValue()) {
                        L2.b(R.drawable.outline_gram_24, md6.M0(2131752596, null), new no7(m7gVar2, str11, (byte) 2), false);
                    }
                    L2.k();
                    if (j2 != 0) {
                        L2.n(tLObject2, md6.M0(z7 ? 2131742893 : z6 ? 2131742907 : 2131742900, null), new oo7(m7gVar2, j2, (byte) 1));
                    } else {
                        L2.p(13, pm.M(200.0f), md6.M0(2131747669, null));
                    }
                    m7gVar2.j0(L3, L2, x76Var, characterStyle2, null);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ um1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
