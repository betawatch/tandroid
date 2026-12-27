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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kp1 implements jhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ kp1(rx1 rx1Var, ws1 ws1Var, wf2 wf2Var, String str, CharacterStyle characterStyle) {
        this.a = (byte) 1;
        this.b = rx1Var;
        this.c = ws1Var;
        this.d = wf2Var;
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
    /* JADX WARN: Type inference failed for: r1v5, types: [org.telegram.ui.ActionBar.e, rx1] */
    /* JADX WARN: Type inference failed for: r27v0 */
    /* JADX WARN: Type inference failed for: r27v1 */
    /* JADX WARN: Type inference failed for: r27v2 */
    /* JADX WARN: Type inference failed for: r27v4 */
    @Override // jhe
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
        r7c r7cVar;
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
                rx1 rx1Var = (rx1) this.b;
                boolean[] zArr = (boolean[]) this.d;
                ws1 ws1Var = (ws1) this.c;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                roa roaVar = (roa) this.f;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                if (!zArr[0]) {
                    if (ws1Var != null) {
                        ws1Var.c(false);
                    }
                    if (walletuseraddress != null && walletuseraddress.user_id != 0) {
                        user = rx1Var.getMessagesController().b2(Long.valueOf(walletuseraddress.user_id));
                    }
                    userArr[0] = user;
                    roaVar.run();
                    break;
                }
                break;
            case 1:
                ?? r1 = (rx1) this.b;
                ws1 ws1Var2 = (ws1) this.c;
                wf2 wf2Var = (wf2) this.d;
                String str6 = (String) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                TLObject tLObject = (TLObject) obj;
                Boolean bool2 = (Boolean) obj2;
                ws1Var2.c(false);
                if (tLObject instanceof TLRPC.User) {
                    j = ((TLRPC.User) tLObject).id;
                    z = false;
                    z2 = true;
                } else if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    j = -chat.id;
                    z = yg2.V(chat);
                    z2 = false;
                } else {
                    z = false;
                    z2 = false;
                    j = 0;
                }
                y66 L = y66.L(r1, wf2Var);
                ica icaVar = new ica(r1.getParentActivity(), r1.Na);
                L.p = new zo1(icaVar, b2);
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
                    L.b(i, qo6.M0(i2, null), new sq0(r1, j, (byte) 4), false);
                    str5 = null;
                } else {
                    bool = bool2;
                }
                L.b(R.drawable.msg_copy, qo6.M0(2131746242, str5), new hp1(r1, icaVar, str6, (byte) 3), false);
                if (bool.booleanValue()) {
                    L.b(R.drawable.outline_gram_24, qo6.M0(2131752596, str5), new do1(r1, str6, (byte) 11), false);
                }
                L.k();
                if (j != 0) {
                    spannableString = null;
                    L.n(tLObject, qo6.M0(z2 ? 2131742992 : z7 ? 2131743006 : 2131742999, null), new sq0(r1, j, (byte) 5));
                } else {
                    spannableString = null;
                    L.p(13, an.M(200.0f), qo6.M0(2131747702, null));
                }
                icaVar.e(L);
                icaVar.f(wf2Var, characterStyle, spannableString, false);
                r1.showDialog(icaVar);
                break;
            case 2:
                rx1 rx1Var2 = (rx1) this.b;
                xs1 xs1Var = (xs1) this.d;
                int[] iArr = (int[]) this.c;
                wf2 wf2Var2 = (wf2) this.e;
                vh7 vh7Var = (vh7) this.f;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                if (rx1Var2.Kc == xs1Var) {
                    iArr[0] = 0;
                    xs1Var.c(false);
                    if (messages_messages != null) {
                        rx1Var2.getMessagesController().q4(messages_messages.users, false);
                        rx1Var2.getMessagesController().j4(messages_messages.chats, false);
                        int i5 = 0;
                        while (true) {
                            if (i5 < messages_messages.messages.size()) {
                                TLRPC.Message message2 = messages_messages.messages.get(i5);
                                if (message2 == null || (r7cVar = message2.rich_message) == null) {
                                    i5++;
                                }
                            } else {
                                r7cVar = null;
                            }
                        }
                        if (r7cVar != null && (message = vh7Var.k) != null) {
                            message.rich_message = r7cVar;
                            vh7Var.o0(null);
                            bx1 bx1Var = rx1Var2.Fd;
                            if (bx1Var != null && wf2Var2 != null) {
                                bx1Var.e(wf2Var2, true, false, true);
                                break;
                            }
                        }
                    }
                }
                break;
            case 3:
                c cVar = (c) this.b;
                xq1 xq1Var = (xq1) this.d;
                oe5 oe5Var = (oe5) this.c;
                re5 re5Var = (re5) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.f;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                yec I = c.I(updates);
                if (updates != null) {
                    Utilities.d.b(new en4(cVar, updates, b));
                }
                if (I != null) {
                    String str7 = I.msg_hash;
                    if (!TextUtils.isEmpty(str7) && c.B0(str7) != null) {
                        c.V("disable backup: transfer is sent, msg_hash=" + I.msg_hash + ", gasless=" + I.gasless);
                        a aVar = new a(cVar);
                        aVar.a = I.msg_hash;
                        aVar.c = oe5Var.c;
                        aVar.b = re5Var;
                        if (I.transaction != null) {
                            aVar.a();
                        } else {
                            cVar.s.add(aVar);
                        }
                        cVar.d(wallettransaction, I);
                        break;
                    }
                }
                xq1Var.run();
                if (tL_error != null && (str = tL_error.text) != null) {
                    str4 = str;
                }
                c.o("disable backup: sendTransfer: ".concat(str4));
                break;
            case 4:
                c cVar2 = (c) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) this.d;
                wpa wpaVar = (wpa) this.c;
                vh7 vh7Var2 = (vh7) this.e;
                xq1 xq1Var2 = (xq1) this.f;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                yec I2 = c.I(updates2);
                if (tL_error2 == null && I2 != null) {
                    String str8 = I2.msg_hash;
                    if (!TextUtils.isEmpty(str8) && c.B0(str8) != null) {
                        r13 = true;
                        ?? r14 = (!wallettransaction2.pending || wallettransaction2.failed || TextUtils.isEmpty(wallettransaction2.id)) ? false : true;
                        if (r13 == false && r14 == false) {
                            z6 = false;
                        }
                        wpaVar.k(vh7Var2, updates2, z6);
                        if (updates2 != null) {
                            Utilities.d.b(new en4(cVar2, updates2, b));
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
                            xq1Var2.run();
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
                wpaVar.k(vh7Var2, updates2, z6);
                if (updates2 != null) {
                }
                if (r13 != true) {
                }
                break;
            case 5:
                wg5 wg5Var = (wg5) this.b;
                qhe qheVar = (qhe) this.d;
                tg5 tg5Var = (tg5) this.c;
                re5 re5Var2 = (re5) this.e;
                lkd lkdVar = (lkd) this.f;
                TLRPC.Updates updates3 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates3 != null) {
                    z3 = updates3.update instanceof yec;
                    ArrayList<x9c> arrayList = updates3.updates;
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        x9c x9cVar = arrayList.get(i6);
                        i6++;
                        z3 |= x9cVar instanceof yec;
                    }
                    Utilities.d.b(new xe5(wg5Var, updates3, z6 ? (byte) 1 : (byte) 0));
                } else {
                    z3 = false;
                }
                if (tL_error3 != null && "WALLET_KEY_MISMATCH".equals(tL_error3.text)) {
                    wg5Var.b.O();
                }
                if (tL_error3 == null) {
                    if (z3) {
                        b2 = -1;
                        str3 = Base64.encodeToString(lkdVar.data_normal, 2);
                        z4 = null;
                        wg5Var.y(tg5Var, re5Var2, str3, b2, z4, qheVar);
                        break;
                    }
                    qheVar.a(wg5.z(tL_error3, "sendTransfer"));
                    break;
                } else {
                    int i7 = tL_error3.code;
                    if (i7 >= 0 && i7 < 500) {
                        z4 = wg5.z(tL_error3, "sendTransfer");
                        str3 = null;
                        wg5Var.y(tg5Var, re5Var2, str3, b2, z4, qheVar);
                    }
                    qheVar.a(wg5.z(tL_error3, "sendTransfer"));
                }
                break;
            case 6:
                wg5 wg5Var2 = (wg5) this.b;
                vo7 vo7Var = (vo7) this.d;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                String str9 = (String) this.e;
                byte[] bArr = (byte[]) this.f;
                re5 re5Var3 = (re5) obj;
                String str10 = (String) obj2;
                wg5Var2.getClass();
                if (str10 == null) {
                    if (re5Var3 != null) {
                        re5 b3 = re5Var3.b();
                        ee5 ee5Var = new ee5((Object) b3, (Object) vo7Var, (byte) 7);
                        tkd tkdVar = new tkd();
                        tkdVar.session_id = tonconnectsession.id;
                        wg5Var2.f.sendRequestTyped(tkdVar, new oc(b2), new uf5(wg5Var2, ee5Var, b3, tonconnectsession, str9, bArr));
                        break;
                    } else {
                        str10 = "Recovery phrase is unavailable";
                    }
                }
                vo7Var.a(str10);
                break;
            case 7:
                m18 m18Var = (m18) this.b;
                qv1 qv1Var = (qv1) this.d;
                pj6 pj6Var = (pj6) this.c;
                String str11 = (String) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                TLObject tLObject2 = (TLObject) obj;
                Boolean bool3 = (Boolean) obj2;
                m18Var.getClass();
                qv1Var.c(false);
                y08 y08Var = m18Var.a;
                if (y08Var.getParentActivity() != null) {
                    if (tLObject2 instanceof TLRPC.User) {
                        j2 = ((TLRPC.User) tLObject2).id;
                        r27 = true;
                        z5 = false;
                    } else if (tLObject2 instanceof TLRPC.Chat) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) tLObject2;
                        j2 = -chat2.id;
                        z5 = yg2.V(chat2);
                        r27 = false;
                    } else {
                        z5 = false;
                        r27 = false;
                        j2 = 0;
                    }
                    y66 L2 = y66.L(y08Var, pj6Var);
                    ica e = m18Var.e(L2);
                    if (j2 != 0) {
                        if (z5) {
                            i4 = 2131743007;
                            i3 = R.drawable.msg_channel;
                        } else {
                            i3 = R.drawable.msg_discussion;
                            i4 = 2131745157;
                        }
                        L2.b(i3, qo6.M0(i4, null), new k18(m18Var, j2, b2), false);
                    }
                    L2.b(R.drawable.msg_copy, qo6.M0(2131746242, null), new j18(m18Var, e, str11, z6 ? (byte) 1 : (byte) 0), false);
                    if (bool3.booleanValue()) {
                        L2.b(R.drawable.outline_gram_24, qo6.M0(2131752596, null), new i18(m18Var, str11, (byte) 6), false);
                    }
                    L2.k();
                    if (j2 != 0) {
                        L2.n(tLObject2, qo6.M0(r27 != false ? 2131742992 : z5 ? 2131743006 : 2131742999, null), new k18(m18Var, j2, z6 ? (byte) 1 : (byte) 0));
                    } else {
                        L2.p(13, an.M(200.0f), qo6.M0(2131747702, null));
                    }
                    m18Var.h(e, L2, pj6Var, characterStyle2, null);
                    break;
                }
                break;
            default:
                m18 m18Var2 = (m18) this.b;
                boolean[] zArr2 = (boolean[]) this.d;
                qv1 qv1Var2 = (qv1) this.c;
                TLRPC.User[] userArr2 = (TLRPC.User[]) this.e;
                roa roaVar2 = (roa) this.f;
                TL_wallet.walletUserAddress walletuseraddress2 = (TL_wallet.walletUserAddress) obj;
                if (!zArr2[0]) {
                    if (qv1Var2 != null) {
                        qv1Var2.c(false);
                    }
                    if (walletuseraddress2 != null && walletuseraddress2.user_id != 0) {
                        user2 = m18Var2.a().b2(Long.valueOf(walletuseraddress2.user_id));
                    }
                    userArr2[0] = user2;
                    roaVar2.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ kp1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
