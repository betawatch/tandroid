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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dn1 implements ohc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ dn1(ov1 ov1Var, qq1 qq1Var, yc2 yc2Var, String str, CharacterStyle characterStyle) {
        this.a = (byte) 1;
        this.b = ov1Var;
        this.c = qq1Var;
        this.d = yc2Var;
        this.e = str;
        this.f = characterStyle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0270  */
    @Override // ohc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        Boolean bool;
        boolean z;
        Object[] objArr;
        long j;
        SpannableString spannableString;
        int i;
        int i2;
        TL_iv.RichMessage richMessage;
        TLRPC.Message message;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        String z4;
        String str3;
        boolean z5;
        boolean z6;
        long j2;
        int i3;
        int i4;
        String str4 = "NULL_ERROR";
        byte b = 14;
        byte b2 = 4;
        TLRPC.User user = null;
        r6 = null;
        TLRPC.User user2 = null;
        String str5 = null;
        user = null;
        int i5 = 0;
        switch (this.a) {
            case 0:
                ov1 ov1Var = (ov1) this.b;
                boolean[] zArr = (boolean[]) this.d;
                qq1 qq1Var = (qq1) this.c;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                uba ubaVar = (uba) this.f;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                if (!zArr[0]) {
                    if (qq1Var != null) {
                        qq1Var.c(false);
                    }
                    if (walletuseraddress != null && walletuseraddress.user_id != 0) {
                        user = ov1Var.getMessagesController().X1(Long.valueOf(walletuseraddress.user_id));
                    }
                    userArr[0] = user;
                    ubaVar.run();
                    break;
                }
                break;
            case 1:
                ov1 ov1Var2 = (ov1) this.b;
                qq1 qq1Var2 = (qq1) this.c;
                yc2 yc2Var = (yc2) this.d;
                String str6 = (String) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                TLObject tLObject = (TLObject) obj;
                Boolean bool2 = (Boolean) obj2;
                qq1Var2.c(false);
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
                        z = ae2.V(chat);
                        objArr = false;
                    } else {
                        z = false;
                        objArr = false;
                        j = 0;
                    }
                }
                hx5 L = hx5.L(ov1Var2, yc2Var);
                gz9 gz9Var = new gz9(ov1Var2.getParentActivity(), ov1Var2.Da);
                L.p = new rm1(gz9Var, r10 ? (byte) 1 : (byte) 0);
                if (j != 0) {
                    if (z) {
                        i = 2131743200;
                        i2 = R.drawable.msg_channel;
                    } else {
                        i = 2131745316;
                        i2 = R.drawable.msg_discussion;
                    }
                    L.b(i2, ue6.M0(i, null), new io0(ov1Var2, j, b2), false);
                    str5 = null;
                }
                L.b(R.drawable.msg_copy, ue6.M0(2131746392, str5), new an1(ov1Var2, gz9Var, str6, (byte) 3), false);
                if (bool.booleanValue()) {
                    L.b(R.drawable.outline_gram_24, ue6.M0(2131752626, null), new vl1(ov1Var2, str6, (byte) 11), false);
                }
                L.k();
                if (j != 0) {
                    spannableString = null;
                    L.n(tLObject, ue6.M0(objArr != false ? 2131743185 : z ? 2131743199 : 2131743192, null), new io0(ov1Var2, j, (byte) 5));
                } else {
                    spannableString = null;
                    L.p(13, gl.M(200.0f), ue6.M0(2131747851, null));
                }
                gz9Var.e(L);
                gz9Var.f(yc2Var, characterStyle, spannableString, false);
                ov1Var2.showDialog(gz9Var);
                break;
            case 2:
                ov1 ov1Var3 = (ov1) this.b;
                rq1 rq1Var = (rq1) this.d;
                int[] iArr = (int[]) this.c;
                yc2 yc2Var2 = (yc2) this.e;
                z77 z77Var = (z77) this.f;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                if (ov1Var3.tc == rq1Var) {
                    iArr[0] = 0;
                    rq1Var.c(false);
                    if (messages_messages != null) {
                        ov1Var3.getMessagesController().j4(messages_messages.users, false);
                        ov1Var3.getMessagesController().c4(messages_messages.chats, false);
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
                        if (richMessage != null && (message = z77Var.k) != null) {
                            message.rich_message = richMessage;
                            z77Var.y2 = null;
                            yu1 yu1Var = ov1Var3.od;
                            if (yu1Var != null && yc2Var2 != null) {
                                yu1Var.f(yc2Var2, true, false, true);
                                break;
                            }
                        }
                    }
                }
                break;
            case 3:
                c cVar = (c) this.b;
                po1 po1Var = (po1) this.d;
                o55 o55Var = (o55) this.c;
                r55 r55Var = (r55) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.f;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TL_update.TL_updateSentWalletTransaction G = c.G(updates);
                if (updates != null) {
                    Utilities.d.c(new nh4(cVar, updates, b));
                }
                if (G != null) {
                    String str7 = G.msg_hash;
                    if (!TextUtils.isEmpty(str7) && c.x0(str7) != null) {
                        c.S("disable backup: transfer is sent, msg_hash=" + G.msg_hash + ", gasless=" + G.gasless);
                        a aVar = new a(cVar);
                        aVar.a = G.msg_hash;
                        aVar.c = o55Var.c;
                        aVar.b = r55Var;
                        if (G.transaction != null) {
                            aVar.a();
                        } else {
                            cVar.s.add(aVar);
                        }
                        cVar.d(wallettransaction, G);
                        break;
                    }
                }
                po1Var.run();
                if (tL_error != null && (str = tL_error.text) != null) {
                    str4 = str;
                }
                c.m("disable backup: sendTransfer: ".concat(str4));
                break;
            case 4:
                c cVar2 = (c) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) this.d;
                oca ocaVar = (oca) this.c;
                z77 z77Var2 = (z77) this.e;
                po1 po1Var2 = (po1) this.f;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                TL_update.TL_updateSentWalletTransaction G2 = c.G(updates2);
                if (tL_error2 == null && G2 != null) {
                    String str8 = G2.msg_hash;
                    if (!TextUtils.isEmpty(str8) && c.x0(str8) != null) {
                        z2 = true;
                        ocaVar.k(z77Var2, updates2, !z2 || (wallettransaction2.pending && !wallettransaction2.failed && !TextUtils.isEmpty(wallettransaction2.id)));
                        if (updates2 != null) {
                            Utilities.d.c(new nh4(cVar2, updates2, b));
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
                            po1Var2.run();
                            if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                str4 = str2;
                            }
                            c.m("sendTransfer: ".concat(str4));
                            break;
                        }
                    }
                }
                z2 = false;
                ocaVar.k(z77Var2, updates2, !z2 || (wallettransaction2.pending && !wallettransaction2.failed && !TextUtils.isEmpty(wallettransaction2.id)));
                if (updates2 != null) {
                }
                if (!z2) {
                }
                break;
            case 5:
                x75 x75Var = (x75) this.b;
                et etVar = (et) this.d;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                String str9 = (String) this.e;
                byte[] bArr = (byte[]) this.f;
                r55 r55Var2 = (r55) obj;
                String str10 = (String) obj2;
                x75Var.getClass();
                if (str10 == null) {
                    if (r55Var2 != null) {
                        r55 b3 = r55Var2.b();
                        z55 z55Var = new z55(b3, etVar, b2);
                        TL_wallet.tonConnectGetNextEventId tonconnectgetnexteventid = new TL_wallet.tonConnectGetNextEventId();
                        tonconnectgetnexteventid.session_id = tonconnectsession.id;
                        x75Var.f.sendRequestTyped(tonconnectgetnexteventid, new hc(r10 ? (byte) 1 : (byte) 0), new x65(x75Var, z55Var, b3, tonconnectsession, str9, bArr));
                        break;
                    } else {
                        str10 = "Recovery phrase is unavailable";
                    }
                }
                etVar.a(str10);
                break;
            case 6:
                x75 x75Var2 = (x75) this.b;
                vhc vhcVar = (vhc) this.d;
                t75 t75Var = (t75) this.c;
                r55 r55Var3 = (r55) this.e;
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
                    Utilities.d.c(new nh4(x75Var2, updates3, (byte) 18));
                } else {
                    z3 = false;
                }
                if (tL_error3 != null && "WALLET_KEY_MISMATCH".equals(tL_error3.text)) {
                    x75Var2.b.M();
                }
                if (tL_error3 == null) {
                    if (z3) {
                        i5 = -1;
                        str3 = Base64.encodeToString(sendtransfer.data_normal, 2);
                        z4 = null;
                        x75Var2.y(t75Var, r55Var3, str3, i5, z4, vhcVar);
                        break;
                    }
                    vhcVar.a(x75.z(tL_error3, "sendTransfer"));
                    break;
                } else {
                    int i8 = tL_error3.code;
                    if (i8 >= 0 && i8 < 500) {
                        z4 = x75.z(tL_error3, "sendTransfer");
                        str3 = null;
                        x75Var2.y(t75Var, r55Var3, str3, i5, z4, vhcVar);
                    }
                    vhcVar.a(x75.z(tL_error3, "sendTransfer"));
                }
                break;
            case 7:
                qq7 qq7Var = (qq7) this.b;
                pt1 pt1Var = (pt1) this.d;
                t96 t96Var = (t96) this.c;
                String str11 = (String) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                TLObject tLObject2 = (TLObject) obj;
                Boolean bool3 = (Boolean) obj2;
                qq7Var.getClass();
                pt1Var.c(false);
                hq7 hq7Var = qq7Var.a;
                if (hq7Var.getParentActivity() != null) {
                    if (tLObject2 instanceof TLRPC.User) {
                        j2 = ((TLRPC.User) tLObject2).id;
                        z5 = false;
                        z6 = true;
                    } else if (tLObject2 instanceof TLRPC.Chat) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) tLObject2;
                        j2 = -chat2.id;
                        z5 = ae2.V(chat2);
                        z6 = false;
                    } else {
                        z5 = false;
                        z6 = false;
                        j2 = 0;
                    }
                    hx5 L2 = hx5.L(hq7Var, t96Var);
                    gz9 e = qq7Var.e(L2);
                    if (j2 != 0) {
                        if (z5) {
                            i3 = 2131743200;
                            i4 = R.drawable.msg_channel;
                        } else {
                            i3 = 2131745316;
                            i4 = R.drawable.msg_discussion;
                        }
                        L2.b(i4, ue6.M0(i3, null), new oq7(qq7Var, j2, r10 ? (byte) 1 : (byte) 0), false);
                    }
                    L2.b(R.drawable.msg_copy, ue6.M0(2131746392, null), new nq7(qq7Var, e, str11, (byte) 1), false);
                    if (bool3.booleanValue()) {
                        L2.b(R.drawable.outline_gram_24, ue6.M0(2131752626, null), new lq7(qq7Var, str11, (byte) 6), false);
                    }
                    L2.k();
                    if (j2 != 0) {
                        L2.n(tLObject2, ue6.M0(z6 ? 2131743185 : z5 ? 2131743199 : 2131743192, null), new oq7(qq7Var, j2, (byte) 1));
                    } else {
                        L2.p(13, gl.M(200.0f), ue6.M0(2131747851, null));
                    }
                    qq7Var.h(e, L2, t96Var, characterStyle2, null);
                    break;
                }
                break;
            default:
                qq7 qq7Var2 = (qq7) this.b;
                boolean[] zArr2 = (boolean[]) this.d;
                pt1 pt1Var2 = (pt1) this.c;
                TLRPC.User[] userArr2 = (TLRPC.User[]) this.e;
                uba ubaVar2 = (uba) this.f;
                TL_wallet.walletUserAddress walletuseraddress2 = (TL_wallet.walletUserAddress) obj;
                if (!zArr2[0]) {
                    if (pt1Var2 != null) {
                        pt1Var2.c(false);
                    }
                    if (walletuseraddress2 != null && walletuseraddress2.user_id != 0) {
                        user2 = qq7Var2.a().X1(Long.valueOf(walletuseraddress2.user_id));
                    }
                    userArr2[0] = user2;
                    ubaVar2.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ dn1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
