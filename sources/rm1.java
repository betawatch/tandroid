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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rm1 implements ggc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ rm1(cv1 cv1Var, eq1 eq1Var, fc2 fc2Var, String str, CharacterStyle characterStyle) {
        this.a = (byte) 1;
        this.b = cv1Var;
        this.c = eq1Var;
        this.d = fc2Var;
        this.e = str;
        this.f = characterStyle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0270  */
    @Override // ggc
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
        byte b = 15;
        byte b2 = 4;
        TLRPC.User user = null;
        r6 = null;
        TLRPC.User user2 = null;
        String str5 = null;
        user = null;
        int i5 = 0;
        switch (this.a) {
            case 0:
                cv1 cv1Var = (cv1) this.b;
                boolean[] zArr = (boolean[]) this.d;
                eq1 eq1Var = (eq1) this.c;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                qaa qaaVar = (qaa) this.f;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                if (!zArr[0]) {
                    if (eq1Var != null) {
                        eq1Var.c(false);
                    }
                    if (walletuseraddress != null && walletuseraddress.user_id != 0) {
                        user = cv1Var.getMessagesController().X1(Long.valueOf(walletuseraddress.user_id));
                    }
                    userArr[0] = user;
                    qaaVar.run();
                    break;
                }
                break;
            case 1:
                cv1 cv1Var2 = (cv1) this.b;
                eq1 eq1Var2 = (eq1) this.c;
                fc2 fc2Var = (fc2) this.d;
                String str6 = (String) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                TLObject tLObject = (TLObject) obj;
                Boolean bool2 = (Boolean) obj2;
                eq1Var2.c(false);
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
                        z = gd2.V(chat);
                        objArr = false;
                    } else {
                        z = false;
                        objArr = false;
                        j = 0;
                    }
                }
                jw5 L = jw5.L(cv1Var2, fc2Var);
                dy9 dy9Var = new dy9(cv1Var2.getParentActivity(), cv1Var2.Da);
                L.p = new fm1(dy9Var, r10 ? (byte) 1 : (byte) 0);
                if (j != 0) {
                    if (z) {
                        i = 2131743205;
                        i2 = R.drawable.msg_channel;
                    } else {
                        i = 2131745321;
                        i2 = R.drawable.msg_discussion;
                    }
                    L.b(i2, xd6.M0(i, null), new xn0(cv1Var2, j, b2), false);
                    str5 = null;
                }
                L.b(R.drawable.msg_copy, xd6.M0(2131746397, str5), new om1(cv1Var2, dy9Var, str6, (byte) 3), false);
                if (bool.booleanValue()) {
                    L.b(R.drawable.outline_gram_24, xd6.M0(2131752626, null), new jl1(cv1Var2, str6, (byte) 11), false);
                }
                L.k();
                if (j != 0) {
                    spannableString = null;
                    L.n(tLObject, xd6.M0(objArr != false ? 2131743190 : z ? 2131743204 : 2131743197, null), new xn0(cv1Var2, j, (byte) 5));
                } else {
                    spannableString = null;
                    L.p(13, hl.M(200.0f), xd6.M0(2131747856, null));
                }
                dy9Var.e(L);
                dy9Var.f(fc2Var, characterStyle, spannableString, false);
                cv1Var2.showDialog(dy9Var);
                break;
            case 2:
                cv1 cv1Var3 = (cv1) this.b;
                fq1 fq1Var = (fq1) this.d;
                int[] iArr = (int[]) this.c;
                fc2 fc2Var2 = (fc2) this.e;
                a77 a77Var = (a77) this.f;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                if (cv1Var3.tc == fq1Var) {
                    iArr[0] = 0;
                    fq1Var.c(false);
                    if (messages_messages != null) {
                        cv1Var3.getMessagesController().j4(messages_messages.users, false);
                        cv1Var3.getMessagesController().c4(messages_messages.chats, false);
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
                        if (richMessage != null && (message = a77Var.k) != null) {
                            message.rich_message = richMessage;
                            a77Var.y2 = null;
                            mu1 mu1Var = cv1Var3.od;
                            if (mu1Var != null && fc2Var2 != null) {
                                mu1Var.f(fc2Var2, true, false, true);
                                break;
                            }
                        }
                    }
                }
                break;
            case 3:
                c cVar = (c) this.b;
                co1 co1Var = (co1) this.d;
                r45 r45Var = (r45) this.c;
                u45 u45Var = (u45) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.f;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TL_update.TL_updateSentWalletTransaction G = c.G(updates);
                if (updates != null) {
                    Utilities.d.c(new vf4(cVar, updates, b));
                }
                if (G != null) {
                    String str7 = G.msg_hash;
                    if (!TextUtils.isEmpty(str7) && c.x0(str7) != null) {
                        c.S("disable backup: transfer is sent, msg_hash=" + G.msg_hash + ", gasless=" + G.gasless);
                        a aVar = new a(cVar);
                        aVar.a = G.msg_hash;
                        aVar.c = r45Var.c;
                        aVar.b = u45Var;
                        if (G.transaction != null) {
                            aVar.a();
                        } else {
                            cVar.s.add(aVar);
                        }
                        cVar.d(wallettransaction, G);
                        break;
                    }
                }
                co1Var.run();
                if (tL_error != null && (str = tL_error.text) != null) {
                    str4 = str;
                }
                c.m("disable backup: sendTransfer: ".concat(str4));
                break;
            case 4:
                c cVar2 = (c) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) this.d;
                kba kbaVar = (kba) this.c;
                a77 a77Var2 = (a77) this.e;
                co1 co1Var2 = (co1) this.f;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                TL_update.TL_updateSentWalletTransaction G2 = c.G(updates2);
                if (tL_error2 == null && G2 != null) {
                    String str8 = G2.msg_hash;
                    if (!TextUtils.isEmpty(str8) && c.x0(str8) != null) {
                        z2 = true;
                        kbaVar.k(a77Var2, updates2, !z2 || (wallettransaction2.pending && !wallettransaction2.failed && !TextUtils.isEmpty(wallettransaction2.id)));
                        if (updates2 != null) {
                            Utilities.d.c(new vf4(cVar2, updates2, b));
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
                            co1Var2.run();
                            if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                str4 = str2;
                            }
                            c.m("sendTransfer: ".concat(str4));
                            break;
                        }
                    }
                }
                z2 = false;
                kbaVar.k(a77Var2, updates2, !z2 || (wallettransaction2.pending && !wallettransaction2.failed && !TextUtils.isEmpty(wallettransaction2.id)));
                if (updates2 != null) {
                }
                if (!z2) {
                }
                break;
            case 5:
                a75 a75Var = (a75) this.b;
                ft ftVar = (ft) this.d;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                String str9 = (String) this.e;
                byte[] bArr = (byte[]) this.f;
                u45 u45Var2 = (u45) obj;
                String str10 = (String) obj2;
                a75Var.getClass();
                if (str10 == null) {
                    if (u45Var2 != null) {
                        u45 b3 = u45Var2.b();
                        c55 c55Var = new c55(b3, ftVar, b2);
                        TL_wallet.tonConnectGetNextEventId tonconnectgetnexteventid = new TL_wallet.tonConnectGetNextEventId();
                        tonconnectgetnexteventid.session_id = tonconnectsession.id;
                        a75Var.f.sendRequestTyped(tonconnectgetnexteventid, new ic(r10 ? (byte) 1 : (byte) 0), new a65(a75Var, c55Var, b3, tonconnectsession, str9, bArr));
                        break;
                    } else {
                        str10 = "Recovery phrase is unavailable";
                    }
                }
                ftVar.a(str10);
                break;
            case 6:
                a75 a75Var2 = (a75) this.b;
                ngc ngcVar = (ngc) this.d;
                w65 w65Var = (w65) this.c;
                u45 u45Var3 = (u45) this.e;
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
                    Utilities.d.c(new vf4(a75Var2, updates3, (byte) 19));
                } else {
                    z3 = false;
                }
                if (tL_error3 != null && "WALLET_KEY_MISMATCH".equals(tL_error3.text)) {
                    a75Var2.b.M();
                }
                if (tL_error3 == null) {
                    if (z3) {
                        i5 = -1;
                        str3 = Base64.encodeToString(sendtransfer.data_normal, 2);
                        z4 = null;
                        a75Var2.y(w65Var, u45Var3, str3, i5, z4, ngcVar);
                        break;
                    }
                    ngcVar.a(a75.z(tL_error3, "sendTransfer"));
                    break;
                } else {
                    int i8 = tL_error3.code;
                    if (i8 >= 0 && i8 < 500) {
                        z4 = a75.z(tL_error3, "sendTransfer");
                        str3 = null;
                        a75Var2.y(w65Var, u45Var3, str3, i5, z4, ngcVar);
                    }
                    ngcVar.a(a75.z(tL_error3, "sendTransfer"));
                }
                break;
            case 7:
                np7 np7Var = (np7) this.b;
                dt1 dt1Var = (dt1) this.d;
                v86 v86Var = (v86) this.c;
                String str11 = (String) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                TLObject tLObject2 = (TLObject) obj;
                Boolean bool3 = (Boolean) obj2;
                np7Var.getClass();
                dt1Var.c(false);
                ep7 ep7Var = np7Var.a;
                if (ep7Var.getParentActivity() != null) {
                    if (tLObject2 instanceof TLRPC.User) {
                        j2 = ((TLRPC.User) tLObject2).id;
                        z5 = false;
                        z6 = true;
                    } else if (tLObject2 instanceof TLRPC.Chat) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) tLObject2;
                        j2 = -chat2.id;
                        z5 = gd2.V(chat2);
                        z6 = false;
                    } else {
                        z5 = false;
                        z6 = false;
                        j2 = 0;
                    }
                    jw5 L2 = jw5.L(ep7Var, v86Var);
                    dy9 e = np7Var.e(L2);
                    if (j2 != 0) {
                        if (z5) {
                            i3 = 2131743205;
                            i4 = R.drawable.msg_channel;
                        } else {
                            i3 = 2131745321;
                            i4 = R.drawable.msg_discussion;
                        }
                        L2.b(i4, xd6.M0(i3, null), new lp7(np7Var, j2, r10 ? (byte) 1 : (byte) 0), false);
                    }
                    L2.b(R.drawable.msg_copy, xd6.M0(2131746397, null), new kp7(np7Var, e, str11, (byte) 1), false);
                    if (bool3.booleanValue()) {
                        L2.b(R.drawable.outline_gram_24, xd6.M0(2131752626, null), new ip7(np7Var, str11, (byte) 6), false);
                    }
                    L2.k();
                    if (j2 != 0) {
                        L2.n(tLObject2, xd6.M0(z6 ? 2131743190 : z5 ? 2131743204 : 2131743197, null), new lp7(np7Var, j2, (byte) 1));
                    } else {
                        L2.p(13, hl.M(200.0f), xd6.M0(2131747856, null));
                    }
                    np7Var.h(e, L2, v86Var, characterStyle2, null);
                    break;
                }
                break;
            default:
                np7 np7Var2 = (np7) this.b;
                boolean[] zArr2 = (boolean[]) this.d;
                dt1 dt1Var2 = (dt1) this.c;
                TLRPC.User[] userArr2 = (TLRPC.User[]) this.e;
                qaa qaaVar2 = (qaa) this.f;
                TL_wallet.walletUserAddress walletuseraddress2 = (TL_wallet.walletUserAddress) obj;
                if (!zArr2[0]) {
                    if (dt1Var2 != null) {
                        dt1Var2.c(false);
                    }
                    if (walletuseraddress2 != null && walletuseraddress2.user_id != 0) {
                        user2 = np7Var2.a().X1(Long.valueOf(walletuseraddress2.user_id));
                    }
                    userArr2[0] = user2;
                    qaaVar2.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ rm1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
