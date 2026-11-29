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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pn1 implements kfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ pn1(zv1 zv1Var, cr1 cr1Var, bd2 bd2Var, String str, CharacterStyle characterStyle) {
        this.a = (byte) 1;
        this.b = zv1Var;
        this.c = cr1Var;
        this.d = bd2Var;
        this.e = str;
        this.f = characterStyle;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x015c  */
    @Override // kfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        boolean z;
        long j;
        int i;
        boolean z2;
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
        String str4 = "NULL_ERROR";
        byte b = 16;
        byte b2 = 4;
        boolean z6 = true;
        TLRPC.User user = null;
        byte b3 = 0;
        switch (this.a) {
            case 0:
                zv1 zv1Var = (zv1) this.b;
                boolean[] zArr = (boolean[]) this.d;
                cr1 cr1Var = (cr1) this.c;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                q9a q9aVar = (q9a) this.f;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                if (!zArr[0]) {
                    if (cr1Var != null) {
                        cr1Var.c(false);
                    }
                    if (walletuseraddress != null && walletuseraddress.user_id != 0) {
                        user = zv1Var.getMessagesController().Y1(Long.valueOf(walletuseraddress.user_id));
                    }
                    userArr[0] = user;
                    q9aVar.run();
                    break;
                }
                break;
            case 1:
                zv1 zv1Var2 = (zv1) this.b;
                cr1 cr1Var2 = (cr1) this.c;
                bd2 bd2Var = (bd2) this.d;
                String str5 = (String) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                TLObject tLObject = (TLObject) obj;
                Boolean bool = (Boolean) obj2;
                cr1Var2.c(false);
                if (tLObject instanceof TLRPC.User) {
                    j = ((TLRPC.User) tLObject).id;
                    z = false;
                } else if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    j = -chat.id;
                    z = de2.V(chat);
                    z6 = false;
                } else {
                    z = false;
                    z6 = false;
                    j = 0;
                }
                bw5 J = bw5.J(zv1Var2, bd2Var);
                ex9 ex9Var = new ex9(zv1Var2.getParentActivity(), zv1Var2.Ca);
                J.p = new dn1(ex9Var, b3);
                int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                if (i4 != 0) {
                    if (z) {
                        i2 = R.drawable.msg_channel;
                        i3 = 2131743181;
                    } else {
                        i2 = R.drawable.msg_discussion;
                        i3 = 2131745297;
                    }
                    i = i4;
                    z2 = false;
                    J.b(i2, nd6.M0(i3, null), new xo0(zv1Var2, j, (byte) 4), false);
                } else {
                    i = i4;
                    z2 = false;
                }
                J.b(R.drawable.msg_copy, nd6.M0(2131746373, null), new mn1(zv1Var2, ex9Var, str5, (byte) 3), z2);
                if (bool.booleanValue()) {
                    J.b(R.drawable.outline_gram_24, nd6.M0(2131752602, null), new hm1(zv1Var2, str5, (byte) 11), z2);
                }
                J.j();
                if (i != 0) {
                    spannableString = null;
                    J.m(tLObject, nd6.M0(z6 ? 2131743166 : z ? 2131743180 : 2131743173, null), new xo0(zv1Var2, j, (byte) 5));
                } else {
                    spannableString = null;
                    J.o(13, hm.L(200.0f), nd6.M0(2131747832, null));
                }
                ex9Var.e(J);
                ex9Var.f(bd2Var, characterStyle, spannableString, false);
                zv1Var2.showDialog(ex9Var);
                break;
            case 2:
                zv1 zv1Var3 = (zv1) this.b;
                dr1 dr1Var = (dr1) this.d;
                int[] iArr = (int[]) this.c;
                bd2 bd2Var2 = (bd2) this.e;
                s67 s67Var = (s67) this.f;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                if (zv1Var3.sc == dr1Var) {
                    iArr[0] = 0;
                    dr1Var.c(false);
                    if (messages_messages != null) {
                        zv1Var3.getMessagesController().k4(messages_messages.users, false);
                        zv1Var3.getMessagesController().d4(messages_messages.chats, false);
                        int i5 = 0;
                        while (true) {
                            if (i5 < messages_messages.messages.size()) {
                                TLRPC.Message message2 = messages_messages.messages.get(i5);
                                if (message2 == null || (richMessage = message2.rich_message) == null) {
                                    i5++;
                                }
                            } else {
                                richMessage = null;
                            }
                        }
                        if (richMessage != null && (message = s67Var.k) != null) {
                            message.rich_message = richMessage;
                            s67Var.y2 = null;
                            jv1 jv1Var = zv1Var3.nd;
                            if (jv1Var != null && bd2Var2 != null) {
                                jv1Var.f(bd2Var2, true, false, true);
                                break;
                            }
                        }
                    }
                }
                break;
            case 3:
                c cVar = (c) this.b;
                bp1 bp1Var = (bp1) this.d;
                s45 s45Var = (s45) this.c;
                v45 v45Var = (v45) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.f;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TL_update.TL_updateSentWalletTransaction F = c.F(updates);
                if (updates != null) {
                    Utilities.d.c(new vf4(cVar, updates, b));
                }
                if (F != null) {
                    String str6 = F.msg_hash;
                    if (!TextUtils.isEmpty(str6) && c.u0(str6) != null) {
                        c.P("disable backup: transfer is sent, msg_hash=" + F.msg_hash + ", gasless=" + F.gasless);
                        a aVar = new a(cVar);
                        aVar.a = F.msg_hash;
                        aVar.c = s45Var.c;
                        aVar.b = v45Var;
                        if (F.transaction != null) {
                            aVar.a();
                        } else {
                            cVar.s.add(aVar);
                        }
                        cVar.d(wallettransaction, F);
                        break;
                    }
                }
                bp1Var.run();
                if (tL_error != null && (str = tL_error.text) != null) {
                    str4 = str;
                }
                c.m("disable backup: sendTransfer: ".concat(str4));
                break;
            case 4:
                c cVar2 = (c) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) this.d;
                jaa jaaVar = (jaa) this.c;
                s67 s67Var2 = (s67) this.e;
                bp1 bp1Var2 = (bp1) this.f;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                TL_update.TL_updateSentWalletTransaction F2 = c.F(updates2);
                if (tL_error2 == null && F2 != null) {
                    String str7 = F2.msg_hash;
                    if (!TextUtils.isEmpty(str7) && c.u0(str7) != null) {
                        z3 = true;
                        boolean z7 = (!wallettransaction2.pending || wallettransaction2.failed || TextUtils.isEmpty(wallettransaction2.id)) ? false : true;
                        if (!z3 && !z7) {
                            z6 = false;
                        }
                        jaaVar.k(s67Var2, updates2, z6);
                        if (updates2 != null) {
                            Utilities.d.c(new vf4(cVar2, updates2, b));
                        }
                        if (!z3) {
                            c.P("transfer is sent, msg_hash=" + F2.msg_hash + ", gasless=" + F2.gasless);
                            Runnable runnable = (Runnable) cVar2.r.remove(wallettransaction2);
                            if (runnable != null) {
                                runnable.run();
                            }
                            cVar2.d(wallettransaction2, F2);
                            break;
                        } else {
                            bp1Var2.run();
                            if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                str4 = str2;
                            }
                            c.m("sendTransfer: ".concat(str4));
                            break;
                        }
                    }
                }
                z3 = false;
                if (!wallettransaction2.pending) {
                }
                if (!z3) {
                    z6 = false;
                }
                jaaVar.k(s67Var2, updates2, z6);
                if (updates2 != null) {
                }
                if (!z3) {
                }
                break;
            case 5:
                s65 s65Var = (s65) this.b;
                gu guVar = (gu) this.d;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                String str8 = (String) this.e;
                byte[] bArr = (byte[]) this.f;
                v45 v45Var2 = (v45) obj;
                String str9 = (String) obj2;
                s65Var.getClass();
                if (str9 == null) {
                    if (v45Var2 != null) {
                        v45 b4 = v45Var2.b();
                        i45 i45Var = new i45(b4, guVar, b2);
                        TL_wallet.tonConnectGetNextEventId tonconnectgetnexteventid = new TL_wallet.tonConnectGetNextEventId();
                        tonconnectgetnexteventid.session_id = tonconnectsession.id;
                        s65Var.f.sendRequestTyped(tonconnectgetnexteventid, new lc(b3), new s55(s65Var, i45Var, b4, tonconnectsession, str8, bArr));
                        break;
                    } else {
                        str9 = "Recovery phrase is unavailable";
                    }
                }
                guVar.a(str9);
                break;
            default:
                s65 s65Var2 = (s65) this.b;
                rfc rfcVar = (rfc) this.d;
                o65 o65Var = (o65) this.c;
                v45 v45Var3 = (v45) this.e;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) this.f;
                TLRPC.Updates updates3 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates3 != null) {
                    z4 = updates3.update instanceof TL_update.TL_updateSentWalletTransaction;
                    ArrayList<TLRPC.Update> arrayList = updates3.updates;
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        TLRPC.Update update = arrayList.get(i6);
                        i6++;
                        z4 |= update instanceof TL_update.TL_updateSentWalletTransaction;
                    }
                    Utilities.d.c(new vf4(s65Var2, updates3, (byte) 19));
                } else {
                    z4 = false;
                }
                if (tL_error3 != null && "WALLET_KEY_MISMATCH".equals(tL_error3.text)) {
                    s65Var2.b.J();
                }
                if (tL_error3 == null) {
                    if (z4) {
                        b3 = -1;
                        str3 = Base64.encodeToString(sendtransfer.data_normal, 2);
                        z5 = null;
                        s65Var2.y(o65Var, v45Var3, str3, b3, z5, rfcVar);
                        break;
                    }
                    rfcVar.a(s65.z(tL_error3, "sendTransfer"));
                    break;
                } else {
                    int i7 = tL_error3.code;
                    if (i7 >= 0 && i7 < 500) {
                        z5 = s65.z(tL_error3, "sendTransfer");
                        str3 = null;
                        s65Var2.y(o65Var, v45Var3, str3, b3, z5, rfcVar);
                    }
                    rfcVar.a(s65.z(tL_error3, "sendTransfer"));
                }
                break;
        }
    }

    public /* synthetic */ pn1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
