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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class so1 implements rvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ so1(zw1 zw1Var, es1 es1Var, bf2 bf2Var, String str, CharacterStyle characterStyle) {
        this.a = (byte) 1;
        this.b = zw1Var;
        this.c = es1Var;
        this.d = bf2Var;
        this.e = str;
        this.f = characterStyle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0270  */
    @Override // rvc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        Boolean bool;
        boolean z;
        Object[] objArr;
        long j;
        boolean z2;
        int i;
        SpannableString spannableString;
        int i2;
        int i3;
        TL_iv.RichMessage richMessage;
        TLRPC.Message message;
        String str;
        boolean z3;
        String str2;
        boolean z4;
        String z5;
        String str3;
        boolean z6;
        boolean z7;
        long j2;
        int i4;
        int i5;
        String str4 = "NULL_ERROR";
        byte b = 25;
        byte b2 = 5;
        TLRPC.User user = null;
        r6 = null;
        TLRPC.User user2 = null;
        String str5 = null;
        user = null;
        int i6 = 0;
        switch (this.a) {
            case 0:
                zw1 zw1Var = (zw1) this.b;
                boolean[] zArr = (boolean[]) this.d;
                es1 es1Var = (es1) this.c;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                una unaVar = (una) this.f;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                if (!zArr[0]) {
                    if (es1Var != null) {
                        es1Var.c(false);
                    }
                    if (walletuseraddress != null && walletuseraddress.user_id != 0) {
                        user = zw1Var.getMessagesController().X1(Long.valueOf(walletuseraddress.user_id));
                    }
                    userArr[0] = user;
                    unaVar.run();
                    break;
                }
                break;
            case 1:
                zw1 zw1Var2 = (zw1) this.b;
                es1 es1Var2 = (es1) this.c;
                bf2 bf2Var = (bf2) this.d;
                String str6 = (String) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                TLObject tLObject = (TLObject) obj;
                Boolean bool2 = (Boolean) obj2;
                es1Var2.c(false);
                if (tLObject instanceof TLRPC.User) {
                    bool = bool2;
                    j = ((TLRPC.User) tLObject).id;
                    objArr = true;
                    z = false;
                } else {
                    bool = bool2;
                    if (tLObject instanceof TLRPC.Chat) {
                        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                        j = -chat.id;
                        z = dg2.V(chat);
                        objArr = false;
                    } else {
                        z = false;
                        objArr = false;
                        j = 0;
                    }
                }
                y56 L = y56.L(zw1Var2, bf2Var);
                cba cbaVar = new cba(zw1Var2.getParentActivity(), zw1Var2.Ka);
                L.p = new go1(cbaVar, r10 ? (byte) 1 : (byte) 0);
                if (j != 0) {
                    if (z) {
                        i2 = 2131743080;
                        i3 = R.drawable.msg_channel;
                    } else {
                        i2 = 2131745199;
                        i3 = R.drawable.msg_discussion;
                    }
                    z2 = z;
                    L.b(i3, on6.M0(i2, null), new wp0(zw1Var2, j, (byte) 4), false);
                    i = 2131746284;
                    str5 = null;
                } else {
                    z2 = z;
                    i = 2131746284;
                }
                L.b(R.drawable.msg_copy, on6.M0(i, str5), new po1(zw1Var2, cbaVar, str6, (byte) 3), false);
                if (bool.booleanValue()) {
                    L.b(R.drawable.outline_gram_24, on6.M0(2131752628, str5), new ln1(zw1Var2, str6, (byte) 11), false);
                }
                L.k();
                if (j != 0) {
                    spannableString = null;
                    L.n(tLObject, on6.M0(objArr != false ? 2131743065 : z2 ? 2131743079 : 2131743072, null), new wp0(zw1Var2, j, (byte) 5));
                } else {
                    spannableString = null;
                    L.p(13, cm.M(200.0f), on6.M0(2131747743, null));
                }
                cbaVar.e(L);
                cbaVar.f(bf2Var, characterStyle, spannableString, false);
                zw1Var2.showDialog(cbaVar);
                break;
            case 2:
                zw1 zw1Var3 = (zw1) this.b;
                fs1 fs1Var = (fs1) this.d;
                int[] iArr = (int[]) this.c;
                bf2 bf2Var2 = (bf2) this.e;
                ug7 ug7Var = (ug7) this.f;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                if (zw1Var3.Fc == fs1Var) {
                    iArr[0] = 0;
                    fs1Var.c(false);
                    if (messages_messages != null) {
                        zw1Var3.getMessagesController().k4(messages_messages.users, false);
                        zw1Var3.getMessagesController().d4(messages_messages.chats, false);
                        int i7 = 0;
                        while (true) {
                            if (i7 < messages_messages.messages.size()) {
                                TLRPC.Message message2 = messages_messages.messages.get(i7);
                                if (message2 == null || (richMessage = message2.rich_message) == null) {
                                    i7++;
                                }
                            } else {
                                richMessage = null;
                            }
                        }
                        if (richMessage != null && (message = ug7Var.k) != null) {
                            message.rich_message = richMessage;
                            ug7Var.n0(null);
                            jw1 jw1Var = zw1Var3.Ad;
                            if (jw1Var != null && bf2Var2 != null) {
                                jw1Var.e(bf2Var2, true, false, true);
                                break;
                            }
                        }
                    }
                }
                break;
            case 3:
                c cVar = (c) this.b;
                eq1 eq1Var = (eq1) this.d;
                md5 md5Var = (md5) this.c;
                pd5 pd5Var = (pd5) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.f;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TL_update.TL_updateSentWalletTransaction G = c.G(updates);
                if (updates != null) {
                    Utilities.d.b(new hm4(cVar, updates, b));
                }
                if (G != null) {
                    String str7 = G.msg_hash;
                    if (!TextUtils.isEmpty(str7) && c.y0(str7) != null) {
                        c.S("disable backup: transfer is sent, msg_hash=" + G.msg_hash + ", gasless=" + G.gasless);
                        a aVar = new a(cVar);
                        aVar.a = G.msg_hash;
                        aVar.c = md5Var.c;
                        aVar.b = pd5Var;
                        if (G.transaction != null) {
                            aVar.a();
                        } else {
                            cVar.s.add(aVar);
                        }
                        cVar.d(wallettransaction, G);
                        break;
                    }
                }
                eq1Var.run();
                if (tL_error != null && (str = tL_error.text) != null) {
                    str4 = str;
                }
                c.m("disable backup: sendTransfer: ".concat(str4));
                break;
            case 4:
                c cVar2 = (c) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) this.d;
                noa noaVar = (noa) this.c;
                ug7 ug7Var2 = (ug7) this.e;
                eq1 eq1Var2 = (eq1) this.f;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                TL_update.TL_updateSentWalletTransaction G2 = c.G(updates2);
                if (tL_error2 == null && G2 != null) {
                    String str8 = G2.msg_hash;
                    if (!TextUtils.isEmpty(str8) && c.y0(str8) != null) {
                        z3 = true;
                        noaVar.k(ug7Var2, updates2, !z3 || (wallettransaction2.pending && !wallettransaction2.failed && !TextUtils.isEmpty(wallettransaction2.id)));
                        if (updates2 != null) {
                            Utilities.d.b(new hm4(cVar2, updates2, b));
                        }
                        if (!z3) {
                            c.S("transfer is sent, msg_hash=" + G2.msg_hash + ", gasless=" + G2.gasless);
                            Runnable runnable = (Runnable) cVar2.r.remove(wallettransaction2);
                            if (runnable != null) {
                                runnable.run();
                            }
                            cVar2.d(wallettransaction2, G2);
                            break;
                        } else {
                            eq1Var2.run();
                            if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                str4 = str2;
                            }
                            c.m("sendTransfer: ".concat(str4));
                            break;
                        }
                    }
                }
                z3 = false;
                noaVar.k(ug7Var2, updates2, !z3 || (wallettransaction2.pending && !wallettransaction2.failed && !TextUtils.isEmpty(wallettransaction2.id)));
                if (updates2 != null) {
                }
                if (!z3) {
                }
                break;
            case 5:
                wf5 wf5Var = (wf5) this.b;
                sd sdVar = (sd) this.d;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                String str9 = (String) this.e;
                byte[] bArr = (byte[]) this.f;
                pd5 pd5Var2 = (pd5) obj;
                String str10 = (String) obj2;
                wf5Var.getClass();
                if (str10 == null) {
                    if (pd5Var2 != null) {
                        pd5 b3 = pd5Var2.b();
                        cd5 cd5Var = new cd5(b3, sdVar, b2);
                        TL_wallet.tonConnectGetNextEventId tonconnectgetnexteventid = new TL_wallet.tonConnectGetNextEventId();
                        tonconnectgetnexteventid.session_id = tonconnectsession.id;
                        wf5Var.f.sendRequestTyped(tonconnectgetnexteventid, new tc(r10 ? (byte) 1 : (byte) 0), new ve5(wf5Var, cd5Var, b3, tonconnectsession, str9, bArr));
                        break;
                    } else {
                        str10 = "Recovery phrase is unavailable";
                    }
                }
                sdVar.a(str10);
                break;
            case 6:
                wf5 wf5Var2 = (wf5) this.b;
                yvc yvcVar = (yvc) this.d;
                sf5 sf5Var = (sf5) this.c;
                pd5 pd5Var3 = (pd5) this.e;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) this.f;
                TLRPC.Updates updates3 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates3 != null) {
                    z4 = updates3.update instanceof TL_update.TL_updateSentWalletTransaction;
                    ArrayList<TLRPC.Update> arrayList = updates3.updates;
                    int size = arrayList.size();
                    int i8 = 0;
                    while (i8 < size) {
                        TLRPC.Update update = arrayList.get(i8);
                        i8++;
                        z4 |= update instanceof TL_update.TL_updateSentWalletTransaction;
                    }
                    Utilities.d.b(new hm4(wf5Var2, updates3, (byte) 29));
                } else {
                    z4 = false;
                }
                if (tL_error3 != null && "WALLET_KEY_MISMATCH".equals(tL_error3.text)) {
                    wf5Var2.b.M();
                }
                if (tL_error3 == null) {
                    if (z4) {
                        i6 = -1;
                        str3 = Base64.encodeToString(sendtransfer.data_normal, 2);
                        z5 = null;
                        wf5Var2.y(sf5Var, pd5Var3, str3, i6, z5, yvcVar);
                        break;
                    }
                    yvcVar.a(wf5.z(tL_error3, "sendTransfer"));
                    break;
                } else {
                    int i9 = tL_error3.code;
                    if (i9 >= 0 && i9 < 500) {
                        z5 = wf5.z(tL_error3, "sendTransfer");
                        str3 = null;
                        wf5Var2.y(sf5Var, pd5Var3, str3, i6, z5, yvcVar);
                    }
                    yvcVar.a(wf5.z(tL_error3, "sendTransfer"));
                }
                break;
            case 7:
                e08 e08Var = (e08) this.b;
                zu1 zu1Var = (zu1) this.d;
                mi6 mi6Var = (mi6) this.c;
                String str11 = (String) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                TLObject tLObject2 = (TLObject) obj;
                Boolean bool3 = (Boolean) obj2;
                e08Var.getClass();
                zu1Var.c(false);
                pz7 pz7Var = e08Var.a;
                if (pz7Var.getParentActivity() != null) {
                    if (tLObject2 instanceof TLRPC.User) {
                        j2 = ((TLRPC.User) tLObject2).id;
                        z6 = false;
                        z7 = true;
                    } else if (tLObject2 instanceof TLRPC.Chat) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) tLObject2;
                        j2 = -chat2.id;
                        z6 = dg2.V(chat2);
                        z7 = false;
                    } else {
                        z6 = false;
                        z7 = false;
                        j2 = 0;
                    }
                    y56 L2 = y56.L(pz7Var, mi6Var);
                    cba e = e08Var.e(L2);
                    if (j2 != 0) {
                        if (z6) {
                            i4 = 2131743080;
                            i5 = R.drawable.msg_channel;
                        } else {
                            i4 = 2131745199;
                            i5 = R.drawable.msg_discussion;
                        }
                        L2.b(i5, on6.M0(i4, null), new c08(e08Var, j2, r10 ? (byte) 1 : (byte) 0), false);
                    }
                    L2.b(R.drawable.msg_copy, on6.M0(2131746284, null), new b08(e08Var, e, str11, (byte) 1), false);
                    if (bool3.booleanValue()) {
                        L2.b(R.drawable.outline_gram_24, on6.M0(2131752628, null), new zz7(e08Var, str11, (byte) 6), false);
                    }
                    L2.k();
                    if (j2 != 0) {
                        L2.n(tLObject2, on6.M0(z7 ? 2131743065 : z6 ? 2131743079 : 2131743072, null), new c08(e08Var, j2, (byte) 1));
                    } else {
                        L2.p(13, cm.M(200.0f), on6.M0(2131747743, null));
                    }
                    e08Var.h(e, L2, mi6Var, characterStyle2, null);
                    break;
                }
                break;
            default:
                e08 e08Var2 = (e08) this.b;
                boolean[] zArr2 = (boolean[]) this.d;
                zu1 zu1Var2 = (zu1) this.c;
                TLRPC.User[] userArr2 = (TLRPC.User[]) this.e;
                una unaVar2 = (una) this.f;
                TL_wallet.walletUserAddress walletuseraddress2 = (TL_wallet.walletUserAddress) obj;
                if (!zArr2[0]) {
                    if (zu1Var2 != null) {
                        zu1Var2.c(false);
                    }
                    if (walletuseraddress2 != null && walletuseraddress2.user_id != 0) {
                        user2 = e08Var2.a().X1(Long.valueOf(walletuseraddress2.user_id));
                    }
                    userArr2[0] = user2;
                    unaVar2.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ so1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
