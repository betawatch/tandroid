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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bo1 implements zkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ bo1(kw1 kw1Var, or1 or1Var, vd2 vd2Var, String str, CharacterStyle characterStyle) {
        this.a = (byte) 1;
        this.b = kw1Var;
        this.c = or1Var;
        this.d = vd2Var;
        this.e = str;
        this.f = characterStyle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x026e  */
    @Override // zkc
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
        byte b = 19;
        byte b2 = 5;
        TLRPC.User user = null;
        int i5 = 0;
        switch (this.a) {
            case 0:
                kw1 kw1Var = (kw1) this.b;
                boolean[] zArr = (boolean[]) this.d;
                or1 or1Var = (or1) this.c;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                xea xeaVar = (xea) this.f;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                if (!zArr[0]) {
                    if (or1Var != null) {
                        or1Var.c(false);
                    }
                    userArr[0] = (walletuseraddress == null || walletuseraddress.user_id == 0) ? null : kw1Var.getMessagesController().X1(Long.valueOf(walletuseraddress.user_id));
                    xeaVar.run();
                    break;
                }
                break;
            case 1:
                kw1 kw1Var2 = (kw1) this.b;
                or1 or1Var2 = (or1) this.c;
                vd2 vd2Var = (vd2) this.d;
                String str6 = (String) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                TLObject tLObject = (TLObject) obj;
                Boolean bool = (Boolean) obj2;
                or1Var2.c(false);
                if (tLObject instanceof TLRPC.User) {
                    j = ((TLRPC.User) tLObject).id;
                    objArr = true;
                    z = false;
                } else if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    j = -chat.id;
                    z = we2.V(chat);
                    objArr = false;
                } else {
                    z = false;
                    objArr = false;
                    j = 0;
                }
                wz5 L = wz5.L(kw1Var2, vd2Var);
                j2a j2aVar = new j2a(kw1Var2.getParentActivity(), kw1Var2.Da);
                L.p = new pn1(j2aVar, r10 ? (byte) 1 : (byte) 0);
                boolean z7 = z;
                if (j != 0) {
                    if (z) {
                        i = 2131743146;
                        i2 = R.drawable.msg_channel;
                    } else {
                        i = 2131745265;
                        i2 = R.drawable.msg_discussion;
                    }
                    objArr2 = objArr;
                    L.b(i2, kh6.M0(i, null), new fp0(kw1Var2, j, (byte) 4), false);
                    str = null;
                } else {
                    objArr2 = objArr;
                    str = null;
                }
                L.b(R.drawable.msg_copy, kh6.M0(2131746344, str), new yn1(kw1Var2, j2aVar, str6, (byte) 2), false);
                if (bool.booleanValue()) {
                    L.b(R.drawable.outline_gram_24, kh6.M0(2131752627, str), new um1(kw1Var2, str6, (byte) 11), false);
                }
                L.k();
                if (j != 0) {
                    spannableString = null;
                    L.n(tLObject, kh6.M0(objArr2 != false ? 2131743131 : z7 ? 2131743145 : 2131743138, null), new fp0(kw1Var2, j, (byte) 5));
                } else {
                    spannableString = null;
                    L.p(13, bm.M(200.0f), kh6.M0(2131747803, null));
                }
                j2aVar.e(L);
                j2aVar.f(vd2Var, characterStyle, spannableString, false);
                kw1Var2.showDialog(j2aVar);
                break;
            case 2:
                kw1 kw1Var3 = (kw1) this.b;
                pr1 pr1Var = (pr1) this.d;
                int[] iArr = (int[]) this.c;
                vd2 vd2Var2 = (vd2) this.e;
                pa7 pa7Var = (pa7) this.f;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                if (kw1Var3.yc == pr1Var) {
                    iArr[0] = 0;
                    pr1Var.c(false);
                    if (messages_messages != null) {
                        kw1Var3.getMessagesController().k4(messages_messages.users, false);
                        kw1Var3.getMessagesController().d4(messages_messages.chats, false);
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
                        if (richMessage != null && (message = pa7Var.k) != null) {
                            message.rich_message = richMessage;
                            pa7Var.y2 = null;
                            uv1 uv1Var = kw1Var3.td;
                            if (uv1Var != null && vd2Var2 != null) {
                                uv1Var.e(vd2Var2, true, false, true);
                                break;
                            }
                        }
                    }
                }
                break;
            case 3:
                c cVar = (c) this.b;
                np1 np1Var = (np1) this.d;
                e85 e85Var = (e85) this.c;
                h85 h85Var = (h85) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.f;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TL_update.TL_updateSentWalletTransaction G = c.G(updates);
                if (updates != null) {
                    Utilities.d.b(new di4(cVar, updates, b));
                }
                if (G != null) {
                    String str7 = G.msg_hash;
                    if (!TextUtils.isEmpty(str7) && c.x0(str7) != null) {
                        c.S("disable backup: transfer is sent, msg_hash=" + G.msg_hash + ", gasless=" + G.gasless);
                        a aVar = new a(cVar);
                        aVar.a = G.msg_hash;
                        aVar.c = e85Var.c;
                        aVar.b = h85Var;
                        if (G.transaction != null) {
                            aVar.a();
                        } else {
                            cVar.s.add(aVar);
                        }
                        cVar.d(wallettransaction, G);
                        break;
                    }
                }
                np1Var.run();
                if (tL_error != null && (str2 = tL_error.text) != null) {
                    str5 = str2;
                }
                c.m("disable backup: sendTransfer: ".concat(str5));
                break;
            case 4:
                c cVar2 = (c) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) this.d;
                qfa qfaVar = (qfa) this.c;
                pa7 pa7Var2 = (pa7) this.e;
                np1 np1Var2 = (np1) this.f;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                TL_update.TL_updateSentWalletTransaction G2 = c.G(updates2);
                if (tL_error2 == null && G2 != null) {
                    String str8 = G2.msg_hash;
                    if (!TextUtils.isEmpty(str8) && c.x0(str8) != null) {
                        z2 = true;
                        qfaVar.k(pa7Var2, updates2, !z2 || (wallettransaction2.pending && !wallettransaction2.failed && !TextUtils.isEmpty(wallettransaction2.id)));
                        if (updates2 != null) {
                            Utilities.d.b(new di4(cVar2, updates2, b));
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
                            np1Var2.run();
                            if (tL_error2 != null && (str3 = tL_error2.text) != null) {
                                str5 = str3;
                            }
                            c.m("sendTransfer: ".concat(str5));
                            break;
                        }
                    }
                }
                z2 = false;
                qfaVar.k(pa7Var2, updates2, !z2 || (wallettransaction2.pending && !wallettransaction2.failed && !TextUtils.isEmpty(wallettransaction2.id)));
                if (updates2 != null) {
                }
                if (!z2) {
                }
                break;
            case 5:
                ma5 ma5Var = (ma5) this.b;
                rd rdVar = (rd) this.d;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                String str9 = (String) this.e;
                byte[] bArr = (byte[]) this.f;
                h85 h85Var2 = (h85) obj;
                String str10 = (String) obj2;
                ma5Var.getClass();
                if (str10 == null) {
                    if (h85Var2 != null) {
                        h85 b3 = h85Var2.b();
                        u75 u75Var = new u75(b3, rdVar, b2);
                        TL_wallet.tonConnectGetNextEventId tonconnectgetnexteventid = new TL_wallet.tonConnectGetNextEventId();
                        tonconnectgetnexteventid.session_id = tonconnectsession.id;
                        ma5Var.f.sendRequestTyped(tonconnectgetnexteventid, new tc(r10 ? (byte) 1 : (byte) 0), new m95(ma5Var, u75Var, b3, tonconnectsession, str9, bArr));
                        break;
                    } else {
                        str10 = "Recovery phrase is unavailable";
                    }
                }
                rdVar.a(str10);
                break;
            case 6:
                ma5 ma5Var2 = (ma5) this.b;
                glc glcVar = (glc) this.d;
                ia5 ia5Var = (ia5) this.c;
                h85 h85Var3 = (h85) this.e;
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
                    Utilities.d.b(new di4(ma5Var2, updates3, (byte) 23));
                } else {
                    z3 = false;
                }
                if (tL_error3 != null && "WALLET_KEY_MISMATCH".equals(tL_error3.text)) {
                    ma5Var2.b.M();
                }
                if (tL_error3 == null) {
                    if (z3) {
                        i5 = -1;
                        str4 = Base64.encodeToString(sendtransfer.data_normal, 2);
                        z4 = null;
                        ma5Var2.y(ia5Var, h85Var3, str4, i5, z4, glcVar);
                        break;
                    }
                    glcVar.a(ma5.z(tL_error3, "sendTransfer"));
                    break;
                } else {
                    int i8 = tL_error3.code;
                    if (i8 >= 0 && i8 < 500) {
                        z4 = ma5.z(tL_error3, "sendTransfer");
                        str4 = null;
                        ma5Var2.y(ia5Var, h85Var3, str4, i5, z4, glcVar);
                    }
                    glcVar.a(ma5.z(tL_error3, "sendTransfer"));
                }
                break;
            case 7:
                nt7 nt7Var = (nt7) this.b;
                lu1 lu1Var = (lu1) this.d;
                ic6 ic6Var = (ic6) this.c;
                String str11 = (String) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                TLObject tLObject2 = (TLObject) obj;
                Boolean bool2 = (Boolean) obj2;
                nt7Var.getClass();
                lu1Var.c(false);
                zs7 zs7Var = nt7Var.a;
                if (zs7Var.getParentActivity() != null) {
                    if (tLObject2 instanceof TLRPC.User) {
                        j2 = ((TLRPC.User) tLObject2).id;
                        z5 = false;
                        z6 = true;
                    } else if (tLObject2 instanceof TLRPC.Chat) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) tLObject2;
                        j2 = -chat2.id;
                        z5 = we2.V(chat2);
                        z6 = false;
                    } else {
                        z5 = false;
                        z6 = false;
                        j2 = 0;
                    }
                    wz5 L2 = wz5.L(zs7Var, ic6Var);
                    j2a e = nt7Var.e(L2);
                    if (j2 != 0) {
                        if (z5) {
                            i3 = 2131743146;
                            i4 = R.drawable.msg_channel;
                        } else {
                            i3 = 2131745265;
                            i4 = R.drawable.msg_discussion;
                        }
                        L2.b(i4, kh6.M0(i3, null), new lt7(nt7Var, j2, r10 ? (byte) 1 : (byte) 0), false);
                    }
                    L2.b(R.drawable.msg_copy, kh6.M0(2131746344, null), new kt7(nt7Var, e, str11, (byte) 1), false);
                    if (bool2.booleanValue()) {
                        L2.b(R.drawable.outline_gram_24, kh6.M0(2131752627, null), new jt7(nt7Var, str11, (byte) 6), false);
                    }
                    L2.k();
                    if (j2 != 0) {
                        L2.n(tLObject2, kh6.M0(z6 ? 2131743131 : z5 ? 2131743145 : 2131743138, null), new lt7(nt7Var, j2, (byte) 1));
                    } else {
                        L2.p(13, bm.M(200.0f), kh6.M0(2131747803, null));
                    }
                    nt7Var.h(e, L2, ic6Var, characterStyle2, null);
                    break;
                }
                break;
            default:
                nt7 nt7Var2 = (nt7) this.b;
                boolean[] zArr2 = (boolean[]) this.d;
                lu1 lu1Var2 = (lu1) this.c;
                TLRPC.User[] userArr2 = (TLRPC.User[]) this.e;
                xea xeaVar2 = (xea) this.f;
                TL_wallet.walletUserAddress walletuseraddress2 = (TL_wallet.walletUserAddress) obj;
                if (!zArr2[0]) {
                    if (lu1Var2 != null) {
                        lu1Var2.c(false);
                    }
                    if (walletuseraddress2 != null && walletuseraddress2.user_id != 0) {
                        user = nt7Var2.a().X1(Long.valueOf(walletuseraddress2.user_id));
                    }
                    userArr2[0] = user;
                    xeaVar2.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ bo1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
