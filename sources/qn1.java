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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qn1 implements yjc {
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
    /* JADX WARN: Removed duplicated region for block: B:100:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x026e  */
    @Override // yjc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        String str;
        boolean z;
        Object[] objArr;
        long j;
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
        byte b = 16;
        byte b2 = 4;
        String str6 = null;
        r6 = null;
        TLRPC.User user = null;
        int i5 = 0;
        switch (this.a) {
            case 0:
                bw1 bw1Var = (bw1) this.b;
                boolean[] zArr = (boolean[]) this.d;
                dr1 dr1Var = (dr1) this.c;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                rda rdaVar = (rda) this.f;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                if (!zArr[0]) {
                    if (dr1Var != null) {
                        dr1Var.c(false);
                    }
                    userArr[0] = (walletuseraddress == null || walletuseraddress.user_id == 0) ? null : bw1Var.getMessagesController().X1(Long.valueOf(walletuseraddress.user_id));
                    rdaVar.run();
                    break;
                }
                break;
            case 1:
                bw1 bw1Var2 = (bw1) this.b;
                dr1 dr1Var2 = (dr1) this.c;
                ld2 ld2Var = (ld2) this.d;
                String str7 = (String) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                TLObject tLObject = (TLObject) obj;
                Boolean bool = (Boolean) obj2;
                dr1Var2.c(false);
                if (tLObject instanceof TLRPC.User) {
                    str = str7;
                    j = ((TLRPC.User) tLObject).id;
                    objArr = true;
                    z = false;
                } else {
                    str = str7;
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
                ny5 L = ny5.L(bw1Var2, ld2Var);
                d1a d1aVar = new d1a(bw1Var2.getParentActivity(), bw1Var2.Da);
                L.p = new en1(d1aVar, r10 ? (byte) 1 : (byte) 0);
                if (j != 0) {
                    if (z) {
                        i = 2131743154;
                        i2 = R.drawable.msg_channel;
                    } else {
                        i = 2131745273;
                        i2 = R.drawable.msg_discussion;
                    }
                    L.b(i2, ag6.M0(i, null), new vo0(bw1Var2, j, b2), false);
                    str6 = null;
                }
                String M0 = ag6.M0(2131746352, str6);
                boolean z7 = z;
                String str8 = str;
                L.b(R.drawable.msg_copy, M0, new nn1(bw1Var2, d1aVar, str8, (byte) 2), false);
                if (bool.booleanValue()) {
                    L.b(R.drawable.outline_gram_24, ag6.M0(2131752626, null), new jm1(bw1Var2, str8, (byte) 11), false);
                }
                L.k();
                if (j != 0) {
                    spannableString = null;
                    L.n(tLObject, ag6.M0(objArr != false ? 2131743139 : z7 ? 2131743153 : 2131743146, null), new vo0(bw1Var2, j, (byte) 5));
                } else {
                    spannableString = null;
                    L.p(13, pl.M(200.0f), ag6.M0(2131747811, null));
                }
                d1aVar.e(L);
                d1aVar.f(ld2Var, characterStyle, spannableString, false);
                bw1Var2.showDialog(d1aVar);
                break;
            case 2:
                bw1 bw1Var3 = (bw1) this.b;
                er1 er1Var = (er1) this.d;
                int[] iArr = (int[]) this.c;
                ld2 ld2Var2 = (ld2) this.e;
                e97 e97Var = (e97) this.f;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                if (bw1Var3.yc == er1Var) {
                    iArr[0] = 0;
                    er1Var.c(false);
                    if (messages_messages != null) {
                        bw1Var3.getMessagesController().k4(messages_messages.users, false);
                        bw1Var3.getMessagesController().d4(messages_messages.chats, false);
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
                        if (richMessage != null && (message = e97Var.k) != null) {
                            message.rich_message = richMessage;
                            e97Var.y2 = null;
                            lv1 lv1Var = bw1Var3.td;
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
                dp1 dp1Var = (dp1) this.d;
                s65 s65Var = (s65) this.c;
                v65 v65Var = (v65) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.f;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TL_update.TL_updateSentWalletTransaction G = c.G(updates);
                if (updates != null) {
                    Utilities.d.b(new vh4(cVar, updates, b));
                }
                if (G != null) {
                    String str9 = G.msg_hash;
                    if (!TextUtils.isEmpty(str9) && c.x0(str9) != null) {
                        c.S("disable backup: transfer is sent, msg_hash=" + G.msg_hash + ", gasless=" + G.gasless);
                        a aVar = new a(cVar);
                        aVar.a = G.msg_hash;
                        aVar.c = s65Var.c;
                        aVar.b = v65Var;
                        if (G.transaction != null) {
                            aVar.a();
                        } else {
                            cVar.s.add(aVar);
                        }
                        cVar.d(wallettransaction, G);
                        break;
                    }
                }
                dp1Var.run();
                if (tL_error != null && (str2 = tL_error.text) != null) {
                    str5 = str2;
                }
                c.m("disable backup: sendTransfer: ".concat(str5));
                break;
            case 4:
                c cVar2 = (c) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) this.d;
                kea keaVar = (kea) this.c;
                e97 e97Var2 = (e97) this.e;
                dp1 dp1Var2 = (dp1) this.f;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                TL_update.TL_updateSentWalletTransaction G2 = c.G(updates2);
                if (tL_error2 == null && G2 != null) {
                    String str10 = G2.msg_hash;
                    if (!TextUtils.isEmpty(str10) && c.x0(str10) != null) {
                        z2 = true;
                        keaVar.k(e97Var2, updates2, !z2 || (wallettransaction2.pending && !wallettransaction2.failed && !TextUtils.isEmpty(wallettransaction2.id)));
                        if (updates2 != null) {
                            Utilities.d.b(new vh4(cVar2, updates2, b));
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
                            dp1Var2.run();
                            if (tL_error2 != null && (str3 = tL_error2.text) != null) {
                                str5 = str3;
                            }
                            c.m("sendTransfer: ".concat(str5));
                            break;
                        }
                    }
                }
                z2 = false;
                keaVar.k(e97Var2, updates2, !z2 || (wallettransaction2.pending && !wallettransaction2.failed && !TextUtils.isEmpty(wallettransaction2.id)));
                if (updates2 != null) {
                }
                if (!z2) {
                }
                break;
            case 5:
                b95 b95Var = (b95) this.b;
                tt ttVar = (tt) this.d;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                String str11 = (String) this.e;
                byte[] bArr = (byte[]) this.f;
                v65 v65Var2 = (v65) obj;
                String str12 = (String) obj2;
                b95Var.getClass();
                if (str12 == null) {
                    if (v65Var2 != null) {
                        v65 b3 = v65Var2.b();
                        d75 d75Var = new d75(b3, ttVar, b2);
                        TL_wallet.tonConnectGetNextEventId tonconnectgetnexteventid = new TL_wallet.tonConnectGetNextEventId();
                        tonconnectgetnexteventid.session_id = tonconnectsession.id;
                        b95Var.f.sendRequestTyped(tonconnectgetnexteventid, new qc(r10 ? (byte) 1 : (byte) 0), new b85(b95Var, d75Var, b3, tonconnectsession, str11, bArr));
                        break;
                    } else {
                        str12 = "Recovery phrase is unavailable";
                    }
                }
                ttVar.a(str12);
                break;
            case 6:
                b95 b95Var2 = (b95) this.b;
                fkc fkcVar = (fkc) this.d;
                x85 x85Var = (x85) this.c;
                v65 v65Var3 = (v65) this.e;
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
                    Utilities.d.b(new vh4(b95Var2, updates3, (byte) 20));
                } else {
                    z3 = false;
                }
                if (tL_error3 != null && "WALLET_KEY_MISMATCH".equals(tL_error3.text)) {
                    b95Var2.b.M();
                }
                if (tL_error3 == null) {
                    if (z3) {
                        i5 = -1;
                        str4 = Base64.encodeToString(sendtransfer.data_normal, 2);
                        z4 = null;
                        b95Var2.y(x85Var, v65Var3, str4, i5, z4, fkcVar);
                        break;
                    }
                    fkcVar.a(b95.z(tL_error3, "sendTransfer"));
                    break;
                } else {
                    int i8 = tL_error3.code;
                    if (i8 >= 0 && i8 < 500) {
                        z4 = b95.z(tL_error3, "sendTransfer");
                        str4 = null;
                        b95Var2.y(x85Var, v65Var3, str4, i5, z4, fkcVar);
                    }
                    fkcVar.a(b95.z(tL_error3, "sendTransfer"));
                }
                break;
            case 7:
                bs7 bs7Var = (bs7) this.b;
                cu1 cu1Var = (cu1) this.d;
                ya6 ya6Var = (ya6) this.c;
                String str13 = (String) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                TLObject tLObject2 = (TLObject) obj;
                Boolean bool2 = (Boolean) obj2;
                bs7Var.getClass();
                cu1Var.c(false);
                lr7 lr7Var = bs7Var.a;
                if (lr7Var.getParentActivity() != null) {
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
                    ny5 L2 = ny5.L(lr7Var, ya6Var);
                    d1a e = bs7Var.e(L2);
                    if (j2 != 0) {
                        if (z5) {
                            i3 = 2131743154;
                            i4 = R.drawable.msg_channel;
                        } else {
                            i3 = 2131745273;
                            i4 = R.drawable.msg_discussion;
                        }
                        L2.b(i4, ag6.M0(i3, null), new zr7(bs7Var, j2, r10 ? (byte) 1 : (byte) 0), false);
                    }
                    L2.b(R.drawable.msg_copy, ag6.M0(2131746352, null), new yr7(bs7Var, e, str13, (byte) 1), false);
                    if (bool2.booleanValue()) {
                        L2.b(R.drawable.outline_gram_24, ag6.M0(2131752626, null), new wr7(bs7Var, str13, (byte) 6), false);
                    }
                    L2.k();
                    if (j2 != 0) {
                        L2.n(tLObject2, ag6.M0(z6 ? 2131743139 : z5 ? 2131743153 : 2131743146, null), new zr7(bs7Var, j2, (byte) 1));
                    } else {
                        L2.p(13, pl.M(200.0f), ag6.M0(2131747811, null));
                    }
                    bs7Var.h(e, L2, ya6Var, characterStyle2, null);
                    break;
                }
                break;
            default:
                bs7 bs7Var2 = (bs7) this.b;
                boolean[] zArr2 = (boolean[]) this.d;
                cu1 cu1Var2 = (cu1) this.c;
                TLRPC.User[] userArr2 = (TLRPC.User[]) this.e;
                rda rdaVar2 = (rda) this.f;
                TL_wallet.walletUserAddress walletuseraddress2 = (TL_wallet.walletUserAddress) obj;
                if (!zArr2[0]) {
                    if (cu1Var2 != null) {
                        cu1Var2.c(false);
                    }
                    if (walletuseraddress2 != null && walletuseraddress2.user_id != 0) {
                        user = bs7Var2.a().X1(Long.valueOf(walletuseraddress2.user_id));
                    }
                    userArr2[0] = user;
                    rdaVar2.run();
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
