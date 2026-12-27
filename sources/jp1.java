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
import org.telegram.ui.Wallet.a;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jp1 implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ jp1(qx1 qx1Var, vs1 vs1Var, vf2 vf2Var, String str, CharacterStyle characterStyle) {
        this.a = (byte) 1;
        this.b = qx1Var;
        this.c = vs1Var;
        this.d = vf2Var;
        this.e = str;
        this.f = characterStyle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0267  */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r1v5, types: [org.telegram.ui.ActionBar.e, qx1] */
    /* JADX WARN: Type inference failed for: r27v0 */
    /* JADX WARN: Type inference failed for: r27v1 */
    /* JADX WARN: Type inference failed for: r27v2 */
    /* JADX WARN: Type inference failed for: r27v4 */
    @Override // xfe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        long j;
        Boolean bool;
        SpannableString spannableString;
        int i;
        int i2;
        j6c j6cVar;
        TLRPC.Message message;
        String str;
        ?? r13;
        String str2;
        boolean z3;
        String z4;
        String str3;
        boolean z5;
        ?? r27;
        long j2;
        int i3;
        int i4;
        String str4 = "NULL_ERROR";
        byte b = 27;
        TLRPC.User user = null;
        r5 = null;
        TLRPC.User user2 = null;
        String str5 = null;
        user = null;
        boolean z6 = true;
        z6 = true;
        byte b2 = 0;
        switch (this.a) {
            case 0:
                qx1 qx1Var = (qx1) this.b;
                boolean[] zArr = (boolean[]) this.d;
                vs1 vs1Var = (vs1) this.c;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                sna snaVar = (sna) this.f;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                if (!zArr[0]) {
                    if (vs1Var != null) {
                        vs1Var.c(false);
                    }
                    if (walletuseraddress != null && walletuseraddress.user_id != 0) {
                        user = qx1Var.getMessagesController().b2(Long.valueOf(walletuseraddress.user_id));
                    }
                    userArr[0] = user;
                    snaVar.run();
                    break;
                }
                break;
            case 1:
                ?? r1 = (qx1) this.b;
                vs1 vs1Var2 = (vs1) this.c;
                vf2 vf2Var = (vf2) this.d;
                String str6 = (String) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                TLObject tLObject = (TLObject) obj;
                Boolean bool2 = (Boolean) obj2;
                vs1Var2.c(false);
                if (tLObject instanceof TLRPC.User) {
                    j = ((TLRPC.User) tLObject).id;
                    z = false;
                    z2 = true;
                } else if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    j = -chat.id;
                    z = xg2.V(chat);
                    z2 = false;
                } else {
                    z = false;
                    z2 = false;
                    j = 0;
                }
                w66 L = w66.L(r1, vf2Var);
                jba jbaVar = new jba(r1.getParentActivity(), r1.Na);
                L.p = new yo1(jbaVar, b2);
                boolean z7 = z;
                if (j != 0) {
                    if (z) {
                        i2 = 2131743007;
                        i = R.drawable.msg_channel;
                    } else {
                        i = R.drawable.msg_discussion;
                        i2 = 2131745157;
                    }
                    bool = bool2;
                    L.b(i, oo6.M0(i2, null), new sq0(r1, j, (byte) 4), false);
                    str5 = null;
                } else {
                    bool = bool2;
                }
                L.b(R.drawable.msg_copy, oo6.M0(2131746242, str5), new gp1(r1, jbaVar, str6, (byte) 3), false);
                if (bool.booleanValue()) {
                    L.b(R.drawable.outline_gram_24, oo6.M0(2131752596, str5), new co1(r1, str6, (byte) 11), false);
                }
                L.k();
                if (j != 0) {
                    spannableString = null;
                    L.n(tLObject, oo6.M0(z2 ? 2131742992 : z7 ? 2131743006 : 2131742999, null), new sq0(r1, j, (byte) 5));
                } else {
                    spannableString = null;
                    L.p(13, an.M(200.0f), oo6.M0(2131747702, null));
                }
                jbaVar.e(L);
                jbaVar.f(vf2Var, characterStyle, spannableString, false);
                r1.showDialog(jbaVar);
                break;
            case 2:
                qx1 qx1Var2 = (qx1) this.b;
                ws1 ws1Var = (ws1) this.d;
                int[] iArr = (int[]) this.c;
                vf2 vf2Var2 = (vf2) this.e;
                hh7 hh7Var = (hh7) this.f;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                if (qx1Var2.Kc == ws1Var) {
                    iArr[0] = 0;
                    ws1Var.c(false);
                    if (messages_messages != null) {
                        qx1Var2.getMessagesController().q4(messages_messages.users, false);
                        qx1Var2.getMessagesController().j4(messages_messages.chats, false);
                        int i5 = 0;
                        while (true) {
                            if (i5 < messages_messages.messages.size()) {
                                TLRPC.Message message2 = messages_messages.messages.get(i5);
                                if (message2 == null || (j6cVar = message2.rich_message) == null) {
                                    i5++;
                                }
                            } else {
                                j6cVar = null;
                            }
                        }
                        if (j6cVar != null && (message = hh7Var.k) != null) {
                            message.rich_message = j6cVar;
                            hh7Var.o0(null);
                            ax1 ax1Var = qx1Var2.Fd;
                            if (ax1Var != null && vf2Var2 != null) {
                                ax1Var.e(vf2Var2, true, false, true);
                                break;
                            }
                        }
                    }
                }
                break;
            case 3:
                c cVar = (c) this.b;
                wq1 wq1Var = (wq1) this.d;
                ne5 ne5Var = (ne5) this.c;
                qe5 qe5Var = (qe5) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.f;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                qdc I = c.I(updates);
                if (updates != null) {
                    Utilities.d.b(new dn4(cVar, updates, b));
                }
                if (I != null) {
                    String str7 = I.msg_hash;
                    if (!TextUtils.isEmpty(str7) && c.B0(str7) != null) {
                        c.V("disable backup: transfer is sent, msg_hash=" + I.msg_hash + ", gasless=" + I.gasless);
                        a aVar = new a(cVar);
                        aVar.a = I.msg_hash;
                        aVar.c = ne5Var.c;
                        aVar.b = qe5Var;
                        if (I.transaction != null) {
                            aVar.a();
                        } else {
                            cVar.s.add(aVar);
                        }
                        cVar.d(wallettransaction, I);
                        break;
                    }
                }
                wq1Var.run();
                if (tL_error != null && (str = tL_error.text) != null) {
                    str4 = str;
                }
                c.o("disable backup: sendTransfer: ".concat(str4));
                break;
            case 4:
                c cVar2 = (c) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) this.d;
                xoa xoaVar = (xoa) this.c;
                hh7 hh7Var2 = (hh7) this.e;
                wq1 wq1Var2 = (wq1) this.f;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                qdc I2 = c.I(updates2);
                if (tL_error2 == null && I2 != null) {
                    String str8 = I2.msg_hash;
                    if (!TextUtils.isEmpty(str8) && c.B0(str8) != null) {
                        r13 = true;
                        ?? r14 = (!wallettransaction2.pending || wallettransaction2.failed || TextUtils.isEmpty(wallettransaction2.id)) ? false : true;
                        if (r13 == false && r14 == false) {
                            z6 = false;
                        }
                        xoaVar.k(hh7Var2, updates2, z6);
                        if (updates2 != null) {
                            Utilities.d.b(new dn4(cVar2, updates2, b));
                        }
                        if (r13 != true) {
                            c.V("transfer is sent, msg_hash=" + I2.msg_hash + ", gasless=" + I2.gasless);
                            Runnable runnable = (Runnable) cVar2.r.remove(wallettransaction2);
                            if (runnable != null) {
                                runnable.run();
                            }
                            cVar2.d(wallettransaction2, I2);
                            break;
                        } else {
                            wq1Var2.run();
                            if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                str4 = str2;
                            }
                            c.o("sendTransfer: ".concat(str4));
                            break;
                        }
                    }
                }
                r13 = false;
                if (!wallettransaction2.pending) {
                }
                if (r13 == false) {
                    z6 = false;
                }
                xoaVar.k(hh7Var2, updates2, z6);
                if (updates2 != null) {
                }
                if (r13 != true) {
                }
                break;
            case 5:
                ug5 ug5Var = (ug5) this.b;
                ege egeVar = (ege) this.d;
                rg5 rg5Var = (rg5) this.c;
                qe5 qe5Var2 = (qe5) this.e;
                bjd bjdVar = (bjd) this.f;
                TLRPC.Updates updates3 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates3 != null) {
                    z3 = updates3.update instanceof qdc;
                    ArrayList<p8c> arrayList = updates3.updates;
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        p8c p8cVar = arrayList.get(i6);
                        i6++;
                        z3 |= p8cVar instanceof qdc;
                    }
                    Utilities.d.b(new xe5(ug5Var, updates3, z6 ? (byte) 1 : (byte) 0));
                } else {
                    z3 = false;
                }
                if (tL_error3 != null && "WALLET_KEY_MISMATCH".equals(tL_error3.text)) {
                    ug5Var.b.O();
                }
                if (tL_error3 == null) {
                    if (z3) {
                        b2 = -1;
                        str3 = Base64.encodeToString(bjdVar.data_normal, 2);
                        z4 = null;
                        ug5Var.y(rg5Var, qe5Var2, str3, b2, z4, egeVar);
                        break;
                    }
                    egeVar.a(ug5.z(tL_error3, "sendTransfer"));
                    break;
                } else {
                    int i7 = tL_error3.code;
                    if (i7 >= 0 && i7 < 500) {
                        z4 = ug5.z(tL_error3, "sendTransfer");
                        str3 = null;
                        ug5Var.y(rg5Var, qe5Var2, str3, b2, z4, egeVar);
                    }
                    egeVar.a(ug5.z(tL_error3, "sendTransfer"));
                }
                break;
            case 6:
                ug5 ug5Var2 = (ug5) this.b;
                ho7 ho7Var = (ho7) this.d;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                String str9 = (String) this.e;
                byte[] bArr = (byte[]) this.f;
                qe5 qe5Var3 = (qe5) obj;
                String str10 = (String) obj2;
                ug5Var2.getClass();
                if (str10 == null) {
                    if (qe5Var3 != null) {
                        qe5 b3 = qe5Var3.b();
                        de5 de5Var = new de5((Object) b3, (Object) ho7Var, (byte) 7);
                        jjd jjdVar = new jjd();
                        jjdVar.session_id = tonconnectsession.id;
                        ug5Var2.f.sendRequestTyped(jjdVar, new oc(b2), new sf5(ug5Var2, de5Var, b3, tonconnectsession, str9, bArr));
                        break;
                    } else {
                        str10 = "Recovery phrase is unavailable";
                    }
                }
                ho7Var.a(str10);
                break;
            case 7:
                y08 y08Var = (y08) this.b;
                pv1 pv1Var = (pv1) this.d;
                nj6 nj6Var = (nj6) this.c;
                String str11 = (String) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                TLObject tLObject2 = (TLObject) obj;
                Boolean bool3 = (Boolean) obj2;
                y08Var.getClass();
                pv1Var.c(false);
                k08 k08Var = y08Var.a;
                if (k08Var.getParentActivity() != null) {
                    if (tLObject2 instanceof TLRPC.User) {
                        j2 = ((TLRPC.User) tLObject2).id;
                        r27 = true;
                        z5 = false;
                    } else if (tLObject2 instanceof TLRPC.Chat) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) tLObject2;
                        j2 = -chat2.id;
                        z5 = xg2.V(chat2);
                        r27 = false;
                    } else {
                        z5 = false;
                        r27 = false;
                        j2 = 0;
                    }
                    w66 L2 = w66.L(k08Var, nj6Var);
                    jba e = y08Var.e(L2);
                    if (j2 != 0) {
                        if (z5) {
                            i4 = 2131743007;
                            i3 = R.drawable.msg_channel;
                        } else {
                            i3 = R.drawable.msg_discussion;
                            i4 = 2131745157;
                        }
                        L2.b(i3, oo6.M0(i4, null), new w08(y08Var, j2, b2), false);
                    }
                    L2.b(R.drawable.msg_copy, oo6.M0(2131746242, null), new v08(y08Var, e, str11, z6 ? (byte) 1 : (byte) 0), false);
                    if (bool3.booleanValue()) {
                        L2.b(R.drawable.outline_gram_24, oo6.M0(2131752596, null), new u08(y08Var, str11, (byte) 6), false);
                    }
                    L2.k();
                    if (j2 != 0) {
                        L2.n(tLObject2, oo6.M0(r27 != false ? 2131742992 : z5 ? 2131743006 : 2131742999, null), new w08(y08Var, j2, z6 ? (byte) 1 : (byte) 0));
                    } else {
                        L2.p(13, an.M(200.0f), oo6.M0(2131747702, null));
                    }
                    y08Var.h(e, L2, nj6Var, characterStyle2, null);
                    break;
                }
                break;
            default:
                y08 y08Var2 = (y08) this.b;
                boolean[] zArr2 = (boolean[]) this.d;
                pv1 pv1Var2 = (pv1) this.c;
                TLRPC.User[] userArr2 = (TLRPC.User[]) this.e;
                sna snaVar2 = (sna) this.f;
                TL_wallet.walletUserAddress walletuseraddress2 = (TL_wallet.walletUserAddress) obj;
                if (!zArr2[0]) {
                    if (pv1Var2 != null) {
                        pv1Var2.c(false);
                    }
                    if (walletuseraddress2 != null && walletuseraddress2.user_id != 0) {
                        user2 = y08Var2.a().b2(Long.valueOf(walletuseraddress2.user_id));
                    }
                    userArr2[0] = user2;
                    snaVar2.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ jp1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
