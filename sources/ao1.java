// default package

import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Base64;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.a;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ao1 implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ao1(yv1 yv1Var, mr1 mr1Var, pd2 pd2Var, String str, CharacterStyle characterStyle) {
        this.a = (byte) 1;
        this.b = yv1Var;
        this.c = mr1Var;
        this.d = pd2Var;
        this.e = str;
        this.f = characterStyle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0267  */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r1v5, types: [org.telegram.ui.ActionBar.e, yv1] */
    /* JADX WARN: Type inference failed for: r28v0 */
    /* JADX WARN: Type inference failed for: r28v1 */
    /* JADX WARN: Type inference failed for: r28v2 */
    /* JADX WARN: Type inference failed for: r28v3 */
    @Override // nbf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        boolean z;
        long j;
        int i;
        String str;
        SpannableString spannableString;
        int i2;
        int i3;
        qoc qocVar;
        TLRPC.Message message;
        String str2;
        ?? r12;
        String str3;
        boolean z2;
        String z3;
        String str4;
        boolean z4;
        ?? r28;
        long j2;
        int i4;
        int i5;
        String str5 = "NULL_ERROR";
        byte b = 27;
        k2d k2dVar = null;
        byte b2 = 1;
        r8 = true;
        boolean z5 = true;
        byte b3 = 0;
        switch (this.a) {
            case 0:
                yv1 yv1Var = (yv1) this.b;
                boolean[] zArr = (boolean[]) this.d;
                mr1 mr1Var = (mr1) this.c;
                k2d[] k2dVarArr = (k2d[]) this.e;
                jga jgaVar = (jga) this.f;
                x4d x4dVar = (x4d) obj;
                if (!zArr[0]) {
                    if (mr1Var != null) {
                        mr1Var.c(false);
                    }
                    k2dVarArr[0] = (x4dVar == null || x4dVar.user_id == 0) ? null : yv1Var.getMessagesController().b2(Long.valueOf(x4dVar.user_id));
                    jgaVar.run();
                    break;
                }
                break;
            case 1:
                ?? r1 = (yv1) this.b;
                mr1 mr1Var2 = (mr1) this.c;
                pd2 pd2Var = (pd2) this.d;
                String str6 = (String) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                TLObject tLObject = (TLObject) obj;
                Boolean bool = (Boolean) obj2;
                mr1Var2.c(false);
                if (tLObject instanceof k2d) {
                    j = ((k2d) tLObject).id;
                    z = false;
                } else if (tLObject instanceof bxb) {
                    bxb bxbVar = (bxb) tLObject;
                    j = -bxbVar.id;
                    z = qe2.V(bxbVar);
                    b2 = 0;
                } else {
                    z = false;
                    b2 = 0;
                    j = 0;
                }
                h16 L = h16.L(r1, pd2Var);
                l4a l4aVar = new l4a(r1.getParentActivity(), r1.Na);
                L.p = new pn1(l4aVar, b3);
                int i6 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                boolean z6 = z;
                if (i6 != 0) {
                    if (z) {
                        i3 = 2131742972;
                        i2 = R.drawable.msg_channel;
                    } else {
                        i2 = R.drawable.msg_discussion;
                        i3 = 2131745124;
                    }
                    i = i6;
                    L.b(i2, fj6.M0(i3, null), new vp0(r1, j, (byte) 4), false);
                    str = null;
                } else {
                    i = i6;
                    str = null;
                }
                L.b(R.drawable.msg_copy, fj6.M0(2131746209, str), new xn1(r1, l4aVar, str6, (byte) 3), false);
                if (bool.booleanValue()) {
                    L.b(R.drawable.outline_gram_24, fj6.M0(2131752596, str), new tm1(r1, str6, (byte) 11), false);
                }
                L.k();
                if (i != 0) {
                    spannableString = null;
                    L.n(tLObject, fj6.M0(b2 != 0 ? 2131742957 : z6 ? 2131742971 : 2131742964, null), new vp0(r1, j, (byte) 5));
                } else {
                    spannableString = null;
                    L.p(13, nm.M(200.0f), fj6.M0(2131747669, null));
                }
                l4aVar.e(L);
                l4aVar.f(pd2Var, characterStyle, spannableString, false);
                r1.showDialog(l4aVar);
                break;
            case 2:
                yv1 yv1Var2 = (yv1) this.b;
                nr1 nr1Var = (nr1) this.d;
                int[] iArr = (int[]) this.c;
                pd2 pd2Var2 = (pd2) this.e;
                dc7 dc7Var = (dc7) this.f;
                ifd ifdVar = (ifd) obj;
                if (yv1Var2.Kc == nr1Var) {
                    iArr[0] = 0;
                    nr1Var.c(false);
                    if (ifdVar != null) {
                        yv1Var2.getMessagesController().o4(ifdVar.users, false);
                        yv1Var2.getMessagesController().h4(ifdVar.chats, false);
                        int i7 = 0;
                        while (true) {
                            if (i7 < ifdVar.messages.size()) {
                                TLRPC.Message message2 = ifdVar.messages.get(i7);
                                if (message2 == null || (qocVar = message2.rich_message) == null) {
                                    i7++;
                                }
                            } else {
                                qocVar = null;
                            }
                        }
                        if (qocVar != null && (message = dc7Var.k) != null) {
                            message.rich_message = qocVar;
                            dc7Var.o0(null);
                            kv1 kv1Var = yv1Var2.Fd;
                            if (kv1Var != null && pd2Var2 != null) {
                                kv1Var.e(pd2Var2, true, false, true);
                                break;
                            }
                        }
                    }
                }
                break;
            case 3:
                c cVar = (c) this.b;
                qp1 qp1Var = (qp1) this.d;
                ma5 ma5Var = (ma5) this.c;
                pa5 pa5Var = (pa5) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.f;
                y1d y1dVar = (y1d) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                t0d I = c.I(y1dVar);
                if (y1dVar != null) {
                    Utilities.d.b(new nj4(cVar, y1dVar, b));
                }
                if (I != null) {
                    String str7 = I.msg_hash;
                    if (!TextUtils.isEmpty(str7) && c.B0(str7) != null) {
                        c.V("disable backup: transfer is sent, msg_hash=" + I.msg_hash + ", gasless=" + I.gasless);
                        a aVar = new a(cVar);
                        aVar.a = I.msg_hash;
                        aVar.c = ma5Var.c;
                        aVar.b = pa5Var;
                        if (I.transaction != null) {
                            aVar.a();
                        } else {
                            cVar.s.add(aVar);
                        }
                        cVar.d(wallettransaction, I);
                        break;
                    }
                }
                qp1Var.run();
                if (tL_error != null && (str2 = tL_error.text) != null) {
                    str5 = str2;
                }
                c.o("disable backup: sendTransfer: ".concat(str5));
                break;
            case 4:
                c cVar2 = (c) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) this.d;
                oha ohaVar = (oha) this.c;
                dc7 dc7Var2 = (dc7) this.e;
                qp1 qp1Var2 = (qp1) this.f;
                y1d y1dVar2 = (y1d) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                t0d I2 = c.I(y1dVar2);
                if (tL_error2 == null && I2 != null) {
                    String str8 = I2.msg_hash;
                    if (!TextUtils.isEmpty(str8) && c.B0(str8) != null) {
                        r12 = true;
                        ?? r13 = (!wallettransaction2.pending || wallettransaction2.failed || TextUtils.isEmpty(wallettransaction2.id)) ? false : true;
                        if (r12 == false && r13 == false) {
                            z5 = false;
                        }
                        ohaVar.k(dc7Var2, y1dVar2, z5);
                        if (y1dVar2 != null) {
                            Utilities.d.b(new nj4(cVar2, y1dVar2, b));
                        }
                        if (r12 != true) {
                            c.V("transfer is sent, msg_hash=" + I2.msg_hash + ", gasless=" + I2.gasless);
                            Runnable runnable = (Runnable) cVar2.r.remove(wallettransaction2);
                            if (runnable != null) {
                                runnable.run();
                            }
                            cVar2.d(wallettransaction2, I2);
                            break;
                        } else {
                            qp1Var2.run();
                            if (tL_error2 != null && (str3 = tL_error2.text) != null) {
                                str5 = str3;
                            }
                            c.o("sendTransfer: ".concat(str5));
                            break;
                        }
                    }
                }
                r12 = false;
                if (!wallettransaction2.pending) {
                }
                if (r12 == false) {
                    z5 = false;
                }
                ohaVar.k(dc7Var2, y1dVar2, z5);
                if (y1dVar2 != null) {
                }
                if (r12 != true) {
                }
                break;
            case 5:
                uc5 uc5Var = (uc5) this.b;
                ubf ubfVar = (ubf) this.d;
                rc5 rc5Var = (rc5) this.c;
                pa5 pa5Var2 = (pa5) this.e;
                bfe bfeVar = (bfe) this.f;
                y1d y1dVar3 = (y1d) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (y1dVar3 != null) {
                    z2 = y1dVar3.update instanceof t0d;
                    ArrayList<rvc> arrayList = y1dVar3.updates;
                    int size = arrayList.size();
                    int i8 = 0;
                    while (i8 < size) {
                        rvc rvcVar = arrayList.get(i8);
                        i8++;
                        z2 |= rvcVar instanceof t0d;
                    }
                    Utilities.d.b(new va5(uc5Var, y1dVar3, b2));
                } else {
                    z2 = false;
                }
                if (tL_error3 != null && "WALLET_KEY_MISMATCH".equals(tL_error3.text)) {
                    uc5Var.b.O();
                }
                if (tL_error3 == null) {
                    if (z2) {
                        b3 = -1;
                        str4 = Base64.encodeToString(bfeVar.data_normal, 2);
                        z3 = null;
                        uc5Var.y(rc5Var, pa5Var2, str4, b3, z3, ubfVar);
                        break;
                    }
                    ubfVar.a(uc5.z(tL_error3, "sendTransfer"));
                    break;
                } else {
                    int i9 = tL_error3.code;
                    if (i9 >= 0 && i9 < 500) {
                        z3 = uc5.z(tL_error3, "sendTransfer");
                        str4 = null;
                        uc5Var.y(rc5Var, pa5Var2, str4, b3, z3, ubfVar);
                    }
                    ubfVar.a(uc5.z(tL_error3, "sendTransfer"));
                }
                break;
            case 6:
                uc5 uc5Var2 = (uc5) this.b;
                xi7 xi7Var = (xi7) this.d;
                lvc lvcVar = (lvc) this.c;
                String str9 = (String) this.e;
                byte[] bArr = (byte[]) this.f;
                pa5 pa5Var3 = (pa5) obj;
                String str10 = (String) obj2;
                uc5Var2.getClass();
                if (str10 == null) {
                    if (pa5Var3 != null) {
                        pa5 b4 = pa5Var3.b();
                        ca5 ca5Var = new ca5((Object) b4, (Object) xi7Var, (byte) 6);
                        ife ifeVar = new ife();
                        ifeVar.session_id = lvcVar.id;
                        uc5Var2.f.sendRequestTyped(ifeVar, new lc(b3), new rb5(uc5Var2, ca5Var, b4, lvcVar, str9, bArr));
                        break;
                    } else {
                        str10 = "Recovery phrase is unavailable";
                    }
                }
                xi7Var.a(str10);
                break;
            case 7:
                ov7 ov7Var = (ov7) this.b;
                boolean[] zArr2 = (boolean[]) this.d;
                ev evVar = (ev) this.c;
                k2d[] k2dVarArr2 = (k2d[]) this.e;
                jga jgaVar2 = (jga) this.f;
                x4d x4dVar2 = (x4d) obj;
                if (!zArr2[0]) {
                    if (evVar != null) {
                        evVar.c(false);
                    }
                    if (x4dVar2 != null && x4dVar2.user_id != 0) {
                        k2dVar = ov7Var.d().b2(Long.valueOf(x4dVar2.user_id));
                    }
                    k2dVarArr2[0] = k2dVar;
                    jgaVar2.run();
                    break;
                }
                break;
            default:
                ov7 ov7Var2 = (ov7) this.b;
                ev evVar2 = (ev) this.d;
                od6 od6Var = (od6) this.c;
                String str11 = (String) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                TLObject tLObject2 = (TLObject) obj;
                Boolean bool2 = (Boolean) obj2;
                ov7Var2.getClass();
                evVar2.c(false);
                e eVar = ov7Var2.a;
                if (eVar.getParentActivity() != null) {
                    if (tLObject2 instanceof k2d) {
                        j2 = ((k2d) tLObject2).id;
                        r28 = true;
                        z4 = false;
                    } else if (tLObject2 instanceof bxb) {
                        bxb bxbVar2 = (bxb) tLObject2;
                        j2 = -bxbVar2.id;
                        z4 = qe2.V(bxbVar2);
                        r28 = false;
                    } else {
                        z4 = false;
                        r28 = false;
                        j2 = 0;
                    }
                    h16 L2 = h16.L(eVar, od6Var);
                    l4a h = ov7Var2.h(L2);
                    if (j2 != 0) {
                        if (z4) {
                            i5 = 2131742972;
                            i4 = R.drawable.msg_channel;
                        } else {
                            i4 = R.drawable.msg_discussion;
                            i5 = 2131745124;
                        }
                        L2.b(i4, fj6.M0(i5, null), new iv7(ov7Var2, j2, b2), false);
                    }
                    L2.b(R.drawable.msg_copy, fj6.M0(2131746209, null), new gv7(ov7Var2, h, str11, (byte) 3), false);
                    if (bool2.booleanValue()) {
                        L2.b(R.drawable.outline_gram_24, fj6.M0(2131752596, null), new hv7(ov7Var2, str11, (byte) 2), false);
                    }
                    L2.k();
                    if (j2 != 0) {
                        L2.n(tLObject2, fj6.M0(r28 != false ? 2131742957 : z4 ? 2131742971 : 2131742964, null), new iv7(ov7Var2, j2, (byte) 2));
                    } else {
                        L2.p(13, nm.M(200.0f), fj6.M0(2131747669, null));
                    }
                    ov7Var2.n(h, L2, od6Var, characterStyle2, null);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ao1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
