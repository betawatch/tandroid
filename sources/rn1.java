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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.a;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rn1 implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ rn1(cw1 cw1Var, er1 er1Var, md2 md2Var, String str, CharacterStyle characterStyle) {
        this.a = (byte) 1;
        this.b = cw1Var;
        this.c = er1Var;
        this.d = md2Var;
        this.e = str;
        this.f = characterStyle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x026e  */
    @Override // jic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        boolean z;
        Object[] objArr;
        long j;
        Object[] objArr2;
        String str;
        SpannableString spannableString;
        int i;
        int i2;
        TL_iv.RichMessage richMessage;
        TLRPC.Message message;
        String str2;
        boolean z2;
        String str3;
        boolean z3;
        String z4;
        String str4;
        boolean z5;
        boolean z6;
        long j2;
        int i3;
        int i4;
        String str5 = "NULL_ERROR";
        byte b = 14;
        byte b2 = 4;
        TLRPC.User user = null;
        int i5 = 0;
        switch (this.a) {
            case 0:
                cw1 cw1Var = (cw1) this.b;
                boolean[] zArr = (boolean[]) this.d;
                er1 er1Var = (er1) this.c;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                jca jcaVar = (jca) this.f;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                if (!zArr[0]) {
                    if (er1Var != null) {
                        er1Var.c(false);
                    }
                    userArr[0] = (walletuseraddress == null || walletuseraddress.user_id == 0) ? null : cw1Var.getMessagesController().X1(Long.valueOf(walletuseraddress.user_id));
                    jcaVar.run();
                    break;
                }
                break;
            case 1:
                cw1 cw1Var2 = (cw1) this.b;
                er1 er1Var2 = (er1) this.c;
                md2 md2Var = (md2) this.d;
                String str6 = (String) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                TLObject tLObject = (TLObject) obj;
                Boolean bool = (Boolean) obj2;
                er1Var2.c(false);
                if (tLObject instanceof TLRPC.User) {
                    j = ((TLRPC.User) tLObject).id;
                    objArr = true;
                    z = false;
                } else if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    j = -chat.id;
                    z = oe2.V(chat);
                    objArr = false;
                } else {
                    z = false;
                    objArr = false;
                    j = 0;
                }
                dy5 L = dy5.L(cw1Var2, md2Var);
                wz9 wz9Var = new wz9(cw1Var2.getParentActivity(), cw1Var2.Da);
                L.p = new fn1(wz9Var, r10 ? (byte) 1 : (byte) 0);
                boolean z7 = z;
                if (j != 0) {
                    if (z) {
                        i = 2131743197;
                        i2 = R.drawable.msg_channel;
                    } else {
                        i = 2131745314;
                        i2 = R.drawable.msg_discussion;
                    }
                    objArr2 = objArr;
                    L.b(i2, qf6.M0(i, null), new vo0(cw1Var2, j, (byte) 3), false);
                    str = null;
                } else {
                    objArr2 = objArr;
                    str = null;
                }
                L.b(R.drawable.msg_copy, qf6.M0(2131746392, str), new on1(cw1Var2, wz9Var, str6, (byte) 2), false);
                if (bool.booleanValue()) {
                    L.b(R.drawable.outline_gram_24, qf6.M0(2131752626, str), new jm1(cw1Var2, str6, (byte) 11), false);
                }
                L.k();
                if (j != 0) {
                    spannableString = null;
                    L.n(tLObject, qf6.M0(objArr2 != false ? 2131743182 : z7 ? 2131743196 : 2131743189, null), new vo0(cw1Var2, j, (byte) 4));
                } else {
                    spannableString = null;
                    L.p(13, pl.M(200.0f), qf6.M0(2131747851, null));
                }
                wz9Var.e(L);
                wz9Var.f(md2Var, characterStyle, spannableString, false);
                cw1Var2.showDialog(wz9Var);
                break;
            case 2:
                cw1 cw1Var3 = (cw1) this.b;
                fr1 fr1Var = (fr1) this.d;
                int[] iArr = (int[]) this.c;
                md2 md2Var2 = (md2) this.e;
                u87 u87Var = (u87) this.f;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                if (cw1Var3.tc == fr1Var) {
                    iArr[0] = 0;
                    fr1Var.c(false);
                    if (messages_messages != null) {
                        cw1Var3.getMessagesController().k4(messages_messages.users, false);
                        cw1Var3.getMessagesController().d4(messages_messages.chats, false);
                        int i6 = 0;
                        while (true) {
                            if (i6 < messages_messages.messages.size()) {
                                TLRPC.Message message2 = messages_messages.messages.get(i6);
                                if (message2 == null || (richMessage = message2.rich_message) == null) {
                                    i6++;
                                }
                            } else {
                                richMessage = null;
                            }
                        }
                        if (richMessage != null && (message = u87Var.k) != null) {
                            message.rich_message = richMessage;
                            u87Var.y2 = null;
                            mv1 mv1Var = cw1Var3.od;
                            if (mv1Var != null && md2Var2 != null) {
                                mv1Var.f(md2Var2, true, false, true);
                                break;
                            }
                        }
                    }
                }
                break;
            case 3:
                c cVar = (c) this.b;
                ep1 ep1Var = (ep1) this.d;
                k65 k65Var = (k65) this.c;
                n65 n65Var = (n65) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.f;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TL_update.TL_updateSentWalletTransaction G = c.G(updates);
                if (updates != null) {
                    Utilities.d.b(new ji4(cVar, updates, b));
                }
                if (G != null) {
                    String str7 = G.msg_hash;
                    if (!TextUtils.isEmpty(str7) && c.x0(str7) != null) {
                        c.S("disable backup: transfer is sent, msg_hash=" + G.msg_hash + ", gasless=" + G.gasless);
                        a aVar = new a(cVar);
                        aVar.a = G.msg_hash;
                        aVar.c = k65Var.c;
                        aVar.b = n65Var;
                        if (G.transaction != null) {
                            aVar.a();
                        } else {
                            cVar.s.add(aVar);
                        }
                        cVar.d(wallettransaction, G);
                        break;
                    }
                }
                ep1Var.run();
                if (tL_error != null && (str2 = tL_error.text) != null) {
                    str5 = str2;
                }
                c.m("disable backup: sendTransfer: ".concat(str5));
                break;
            case 4:
                c cVar2 = (c) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) this.d;
                dda ddaVar = (dda) this.c;
                u87 u87Var2 = (u87) this.e;
                ep1 ep1Var2 = (ep1) this.f;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                TL_update.TL_updateSentWalletTransaction G2 = c.G(updates2);
                if (tL_error2 == null && G2 != null) {
                    String str8 = G2.msg_hash;
                    if (!TextUtils.isEmpty(str8) && c.x0(str8) != null) {
                        z2 = true;
                        ddaVar.k(u87Var2, updates2, !z2 || (wallettransaction2.pending && !wallettransaction2.failed && !TextUtils.isEmpty(wallettransaction2.id)));
                        if (updates2 != null) {
                            Utilities.d.b(new ji4(cVar2, updates2, b));
                        }
                        if (!z2) {
                            c.S("transfer is sent, msg_hash=" + G2.msg_hash + ", gasless=" + G2.gasless);
                            Runnable runnable = (Runnable) cVar2.r.remove(wallettransaction2);
                            if (runnable != null) {
                                runnable.run();
                            }
                            cVar2.d(wallettransaction2, G2);
                            break;
                        } else {
                            ep1Var2.run();
                            if (tL_error2 != null && (str3 = tL_error2.text) != null) {
                                str5 = str3;
                            }
                            c.m("sendTransfer: ".concat(str5));
                            break;
                        }
                    }
                }
                z2 = false;
                ddaVar.k(u87Var2, updates2, !z2 || (wallettransaction2.pending && !wallettransaction2.failed && !TextUtils.isEmpty(wallettransaction2.id)));
                if (updates2 != null) {
                }
                if (!z2) {
                }
                break;
            case 5:
                t85 t85Var = (t85) this.b;
                tt ttVar = (tt) this.d;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                String str9 = (String) this.e;
                byte[] bArr = (byte[]) this.f;
                n65 n65Var2 = (n65) obj;
                String str10 = (String) obj2;
                t85Var.getClass();
                if (str10 == null) {
                    if (n65Var2 != null) {
                        n65 b3 = n65Var2.b();
                        v65 v65Var = new v65(b3, ttVar, b2);
                        TL_wallet.tonConnectGetNextEventId tonconnectgetnexteventid = new TL_wallet.tonConnectGetNextEventId();
                        tonconnectgetnexteventid.session_id = tonconnectsession.id;
                        t85Var.f.sendRequestTyped(tonconnectgetnexteventid, new qc(r10 ? (byte) 1 : (byte) 0), new t75(t85Var, v65Var, b3, tonconnectsession, str9, bArr));
                        break;
                    } else {
                        str10 = "Recovery phrase is unavailable";
                    }
                }
                ttVar.a(str10);
                break;
            case 6:
                t85 t85Var2 = (t85) this.b;
                qic qicVar = (qic) this.d;
                p85 p85Var = (p85) this.c;
                n65 n65Var3 = (n65) this.e;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) this.f;
                TLRPC.Updates updates3 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates3 != null) {
                    z3 = updates3.update instanceof TL_update.TL_updateSentWalletTransaction;
                    ArrayList<TLRPC.Update> arrayList = updates3.updates;
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        TLRPC.Update update = arrayList.get(i7);
                        i7++;
                        z3 |= update instanceof TL_update.TL_updateSentWalletTransaction;
                    }
                    Utilities.d.b(new ji4(t85Var2, updates3, (byte) 18));
                } else {
                    z3 = false;
                }
                if (tL_error3 != null && "WALLET_KEY_MISMATCH".equals(tL_error3.text)) {
                    t85Var2.b.M();
                }
                if (tL_error3 == null) {
                    if (z3) {
                        i5 = -1;
                        str4 = Base64.encodeToString(sendtransfer.data_normal, 2);
                        z4 = null;
                        t85Var2.y(p85Var, n65Var3, str4, i5, z4, qicVar);
                        break;
                    }
                    qicVar.a(t85.z(tL_error3, "sendTransfer"));
                    break;
                } else {
                    int i8 = tL_error3.code;
                    if (i8 >= 0 && i8 < 500) {
                        z4 = t85.z(tL_error3, "sendTransfer");
                        str4 = null;
                        t85Var2.y(p85Var, n65Var3, str4, i5, z4, qicVar);
                    }
                    qicVar.a(t85.z(tL_error3, "sendTransfer"));
                }
                break;
            case 7:
                gr7 gr7Var = (gr7) this.b;
                du1 du1Var = (du1) this.d;
                oa6 oa6Var = (oa6) this.c;
                String str11 = (String) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                TLObject tLObject2 = (TLObject) obj;
                Boolean bool2 = (Boolean) obj2;
                gr7Var.getClass();
                du1Var.c(false);
                xq7 xq7Var = gr7Var.a;
                if (xq7Var.getParentActivity() != null) {
                    if (tLObject2 instanceof TLRPC.User) {
                        j2 = ((TLRPC.User) tLObject2).id;
                        z5 = false;
                        z6 = true;
                    } else if (tLObject2 instanceof TLRPC.Chat) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) tLObject2;
                        j2 = -chat2.id;
                        z5 = oe2.V(chat2);
                        z6 = false;
                    } else {
                        z5 = false;
                        z6 = false;
                        j2 = 0;
                    }
                    dy5 L2 = dy5.L(xq7Var, oa6Var);
                    wz9 e = gr7Var.e(L2);
                    if (j2 != 0) {
                        if (z5) {
                            i3 = 2131743197;
                            i4 = R.drawable.msg_channel;
                        } else {
                            i3 = 2131745314;
                            i4 = R.drawable.msg_discussion;
                        }
                        L2.b(i4, qf6.M0(i3, null), new er7(gr7Var, j2, r10 ? (byte) 1 : (byte) 0), false);
                    }
                    L2.b(R.drawable.msg_copy, qf6.M0(2131746392, null), new dr7(gr7Var, e, str11, (byte) 1), false);
                    if (bool2.booleanValue()) {
                        L2.b(R.drawable.outline_gram_24, qf6.M0(2131752626, null), new br7(gr7Var, str11, (byte) 6), false);
                    }
                    L2.k();
                    if (j2 != 0) {
                        L2.n(tLObject2, qf6.M0(z6 ? 2131743182 : z5 ? 2131743196 : 2131743189, null), new er7(gr7Var, j2, (byte) 1));
                    } else {
                        L2.p(13, pl.M(200.0f), qf6.M0(2131747851, null));
                    }
                    gr7Var.h(e, L2, oa6Var, characterStyle2, null);
                    break;
                }
                break;
            default:
                gr7 gr7Var2 = (gr7) this.b;
                boolean[] zArr2 = (boolean[]) this.d;
                du1 du1Var2 = (du1) this.c;
                TLRPC.User[] userArr2 = (TLRPC.User[]) this.e;
                jca jcaVar2 = (jca) this.f;
                TL_wallet.walletUserAddress walletuseraddress2 = (TL_wallet.walletUserAddress) obj;
                if (!zArr2[0]) {
                    if (du1Var2 != null) {
                        du1Var2.c(false);
                    }
                    if (walletuseraddress2 != null && walletuseraddress2.user_id != 0) {
                        user = gr7Var2.a().X1(Long.valueOf(walletuseraddress2.user_id));
                    }
                    userArr2[0] = user;
                    jcaVar2.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ rn1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
