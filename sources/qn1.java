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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qn1 implements iic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ qn1(bw1 bw1Var, dr1 dr1Var, ld2 ld2Var, String str, CharacterStyle characterStyle) {
        this.a = (byte) 1;
        this.b = bw1Var;
        this.c = dr1Var;
        this.d = ld2Var;
        this.e = str;
        this.f = characterStyle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0270  */
    @Override // iic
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
                bw1 bw1Var = (bw1) this.b;
                boolean[] zArr = (boolean[]) this.d;
                dr1 dr1Var = (dr1) this.c;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                ica icaVar = (ica) this.f;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                if (!zArr[0]) {
                    if (dr1Var != null) {
                        dr1Var.c(false);
                    }
                    if (walletuseraddress != null && walletuseraddress.user_id != 0) {
                        user = bw1Var.getMessagesController().X1(Long.valueOf(walletuseraddress.user_id));
                    }
                    userArr[0] = user;
                    icaVar.run();
                    break;
                }
                break;
            case 1:
                bw1 bw1Var2 = (bw1) this.b;
                dr1 dr1Var2 = (dr1) this.c;
                ld2 ld2Var = (ld2) this.d;
                String str6 = (String) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                TLObject tLObject = (TLObject) obj;
                Boolean bool2 = (Boolean) obj2;
                dr1Var2.c(false);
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
                        z = ne2.V(chat);
                        objArr = false;
                    } else {
                        z = false;
                        objArr = false;
                        j = 0;
                    }
                }
                by5 L = by5.L(bw1Var2, ld2Var);
                vz9 vz9Var = new vz9(bw1Var2.getParentActivity(), bw1Var2.Da);
                L.p = new en1(vz9Var, r10 ? (byte) 1 : (byte) 0);
                if (j != 0) {
                    if (z) {
                        i = 2131743199;
                        i2 = R.drawable.msg_channel;
                    } else {
                        i = 2131745316;
                        i2 = R.drawable.msg_discussion;
                    }
                    L.b(i2, of6.M0(i, null), new uo0(bw1Var2, j, b2), false);
                    str5 = null;
                }
                L.b(R.drawable.msg_copy, of6.M0(2131746392, str5), new nn1(bw1Var2, vz9Var, str6, (byte) 3), false);
                if (bool.booleanValue()) {
                    L.b(R.drawable.outline_gram_24, of6.M0(2131752626, null), new im1(bw1Var2, str6, (byte) 11), false);
                }
                L.k();
                if (j != 0) {
                    spannableString = null;
                    L.n(tLObject, of6.M0(objArr != false ? 2131743184 : z ? 2131743198 : 2131743191, null), new uo0(bw1Var2, j, (byte) 5));
                } else {
                    spannableString = null;
                    L.p(13, ol.M(200.0f), of6.M0(2131747851, null));
                }
                vz9Var.e(L);
                vz9Var.f(ld2Var, characterStyle, spannableString, false);
                bw1Var2.showDialog(vz9Var);
                break;
            case 2:
                bw1 bw1Var3 = (bw1) this.b;
                er1 er1Var = (er1) this.d;
                int[] iArr = (int[]) this.c;
                ld2 ld2Var2 = (ld2) this.e;
                s87 s87Var = (s87) this.f;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                if (bw1Var3.tc == er1Var) {
                    iArr[0] = 0;
                    er1Var.c(false);
                    if (messages_messages != null) {
                        bw1Var3.getMessagesController().i4(messages_messages.users, false);
                        bw1Var3.getMessagesController().b4(messages_messages.chats, false);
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
                        if (richMessage != null && (message = s87Var.k) != null) {
                            message.rich_message = richMessage;
                            s87Var.y2 = null;
                            lv1 lv1Var = bw1Var3.od;
                            if (lv1Var != null && ld2Var2 != null) {
                                lv1Var.f(ld2Var2, true, false, true);
                                break;
                            }
                        }
                    }
                }
                break;
            case 3:
                c cVar = (c) this.b;
                cp1 cp1Var = (cp1) this.d;
                i65 i65Var = (i65) this.c;
                l65 l65Var = (l65) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.f;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TL_update.TL_updateSentWalletTransaction G = c.G(updates);
                if (updates != null) {
                    Utilities.d.c(new ii4(cVar, updates, b));
                }
                if (G != null) {
                    String str7 = G.msg_hash;
                    if (!TextUtils.isEmpty(str7) && c.x0(str7) != null) {
                        c.S("disable backup: transfer is sent, msg_hash=" + G.msg_hash + ", gasless=" + G.gasless);
                        a aVar = new a(cVar);
                        aVar.a = G.msg_hash;
                        aVar.c = i65Var.c;
                        aVar.b = l65Var;
                        if (G.transaction != null) {
                            aVar.a();
                        } else {
                            cVar.s.add(aVar);
                        }
                        cVar.d(wallettransaction, G);
                        break;
                    }
                }
                cp1Var.run();
                if (tL_error != null && (str = tL_error.text) != null) {
                    str4 = str;
                }
                c.m("disable backup: sendTransfer: ".concat(str4));
                break;
            case 4:
                c cVar2 = (c) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) this.d;
                cda cdaVar = (cda) this.c;
                s87 s87Var2 = (s87) this.e;
                cp1 cp1Var2 = (cp1) this.f;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                TL_update.TL_updateSentWalletTransaction G2 = c.G(updates2);
                if (tL_error2 == null && G2 != null) {
                    String str8 = G2.msg_hash;
                    if (!TextUtils.isEmpty(str8) && c.x0(str8) != null) {
                        z2 = true;
                        cdaVar.k(s87Var2, updates2, !z2 || (wallettransaction2.pending && !wallettransaction2.failed && !TextUtils.isEmpty(wallettransaction2.id)));
                        if (updates2 != null) {
                            Utilities.d.c(new ii4(cVar2, updates2, b));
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
                            cp1Var2.run();
                            if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                str4 = str2;
                            }
                            c.m("sendTransfer: ".concat(str4));
                            break;
                        }
                    }
                }
                z2 = false;
                cdaVar.k(s87Var2, updates2, !z2 || (wallettransaction2.pending && !wallettransaction2.failed && !TextUtils.isEmpty(wallettransaction2.id)));
                if (updates2 != null) {
                }
                if (!z2) {
                }
                break;
            case 5:
                r85 r85Var = (r85) this.b;
                st stVar = (st) this.d;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                String str9 = (String) this.e;
                byte[] bArr = (byte[]) this.f;
                l65 l65Var2 = (l65) obj;
                String str10 = (String) obj2;
                r85Var.getClass();
                if (str10 == null) {
                    if (l65Var2 != null) {
                        l65 b3 = l65Var2.b();
                        t65 t65Var = new t65(b3, stVar, b2);
                        TL_wallet.tonConnectGetNextEventId tonconnectgetnexteventid = new TL_wallet.tonConnectGetNextEventId();
                        tonconnectgetnexteventid.session_id = tonconnectsession.id;
                        r85Var.f.sendRequestTyped(tonconnectgetnexteventid, new pc(r10 ? (byte) 1 : (byte) 0), new r75(r85Var, t65Var, b3, tonconnectsession, str9, bArr));
                        break;
                    } else {
                        str10 = "Recovery phrase is unavailable";
                    }
                }
                stVar.a(str10);
                break;
            case 6:
                r85 r85Var2 = (r85) this.b;
                pic picVar = (pic) this.d;
                n85 n85Var = (n85) this.c;
                l65 l65Var3 = (l65) this.e;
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
                    Utilities.d.c(new ii4(r85Var2, updates3, (byte) 18));
                } else {
                    z3 = false;
                }
                if (tL_error3 != null && "WALLET_KEY_MISMATCH".equals(tL_error3.text)) {
                    r85Var2.b.M();
                }
                if (tL_error3 == null) {
                    if (z3) {
                        i5 = -1;
                        str3 = Base64.encodeToString(sendtransfer.data_normal, 2);
                        z4 = null;
                        r85Var2.y(n85Var, l65Var3, str3, i5, z4, picVar);
                        break;
                    }
                    picVar.a(r85.z(tL_error3, "sendTransfer"));
                    break;
                } else {
                    int i8 = tL_error3.code;
                    if (i8 >= 0 && i8 < 500) {
                        z4 = r85.z(tL_error3, "sendTransfer");
                        str3 = null;
                        r85Var2.y(n85Var, l65Var3, str3, i5, z4, picVar);
                    }
                    picVar.a(r85.z(tL_error3, "sendTransfer"));
                }
                break;
            case 7:
                fr7 fr7Var = (fr7) this.b;
                cu1 cu1Var = (cu1) this.d;
                ma6 ma6Var = (ma6) this.c;
                String str11 = (String) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                TLObject tLObject2 = (TLObject) obj;
                Boolean bool3 = (Boolean) obj2;
                fr7Var.getClass();
                cu1Var.c(false);
                wq7 wq7Var = fr7Var.a;
                if (wq7Var.getParentActivity() != null) {
                    if (tLObject2 instanceof TLRPC.User) {
                        j2 = ((TLRPC.User) tLObject2).id;
                        z5 = false;
                        z6 = true;
                    } else if (tLObject2 instanceof TLRPC.Chat) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) tLObject2;
                        j2 = -chat2.id;
                        z5 = ne2.V(chat2);
                        z6 = false;
                    } else {
                        z5 = false;
                        z6 = false;
                        j2 = 0;
                    }
                    by5 L2 = by5.L(wq7Var, ma6Var);
                    vz9 e = fr7Var.e(L2);
                    if (j2 != 0) {
                        if (z5) {
                            i3 = 2131743199;
                            i4 = R.drawable.msg_channel;
                        } else {
                            i3 = 2131745316;
                            i4 = R.drawable.msg_discussion;
                        }
                        L2.b(i4, of6.M0(i3, null), new dr7(fr7Var, j2, r10 ? (byte) 1 : (byte) 0), false);
                    }
                    L2.b(R.drawable.msg_copy, of6.M0(2131746392, null), new cr7(fr7Var, e, str11, (byte) 1), false);
                    if (bool3.booleanValue()) {
                        L2.b(R.drawable.outline_gram_24, of6.M0(2131752626, null), new ar7(fr7Var, str11, (byte) 6), false);
                    }
                    L2.k();
                    if (j2 != 0) {
                        L2.n(tLObject2, of6.M0(z6 ? 2131743184 : z5 ? 2131743198 : 2131743191, null), new dr7(fr7Var, j2, (byte) 1));
                    } else {
                        L2.p(13, ol.M(200.0f), of6.M0(2131747851, null));
                    }
                    fr7Var.h(e, L2, ma6Var, characterStyle2, null);
                    break;
                }
                break;
            default:
                fr7 fr7Var2 = (fr7) this.b;
                boolean[] zArr2 = (boolean[]) this.d;
                cu1 cu1Var2 = (cu1) this.c;
                TLRPC.User[] userArr2 = (TLRPC.User[]) this.e;
                ica icaVar2 = (ica) this.f;
                TL_wallet.walletUserAddress walletuseraddress2 = (TL_wallet.walletUserAddress) obj;
                if (!zArr2[0]) {
                    if (cu1Var2 != null) {
                        cu1Var2.c(false);
                    }
                    if (walletuseraddress2 != null && walletuseraddress2.user_id != 0) {
                        user2 = fr7Var2.a().X1(Long.valueOf(walletuseraddress2.user_id));
                    }
                    userArr2[0] = user2;
                    icaVar2.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ qn1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
