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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rm1 implements zec {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ rm1(cv1 cv1Var, eq1 eq1Var, ec2 ec2Var, String str, CharacterStyle characterStyle) {
        this.a = (byte) 1;
        this.b = cv1Var;
        this.c = eq1Var;
        this.d = ec2Var;
        this.e = str;
        this.f = characterStyle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0270  */
    @Override // zec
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
        byte b = 15;
        byte b2 = 3;
        TLRPC.User user = null;
        r6 = null;
        TLRPC.User user2 = null;
        String str5 = null;
        user = null;
        int i6 = 0;
        switch (this.a) {
            case 0:
                cv1 cv1Var = (cv1) this.b;
                boolean[] zArr = (boolean[]) this.d;
                eq1 eq1Var = (eq1) this.c;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                k9a k9aVar = (k9a) this.f;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                if (!zArr[0]) {
                    if (eq1Var != null) {
                        eq1Var.c(false);
                    }
                    if (walletuseraddress != null && walletuseraddress.user_id != 0) {
                        user = cv1Var.getMessagesController().X1(Long.valueOf(walletuseraddress.user_id));
                    }
                    userArr[0] = user;
                    k9aVar.run();
                    break;
                }
                break;
            case 1:
                cv1 cv1Var2 = (cv1) this.b;
                eq1 eq1Var2 = (eq1) this.c;
                ec2 ec2Var = (ec2) this.d;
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
                        z = fd2.V(chat);
                        objArr = false;
                    } else {
                        z = false;
                        objArr = false;
                        j = 0;
                    }
                }
                gv5 L = gv5.L(cv1Var2, ec2Var);
                ww9 ww9Var = new ww9(cv1Var2.getParentActivity(), cv1Var2.Ca);
                L.p = new fm1(ww9Var, r10 ? (byte) 1 : (byte) 0);
                if (j != 0) {
                    if (z) {
                        i2 = 2131743205;
                        i3 = R.drawable.msg_channel;
                    } else {
                        i2 = 2131745321;
                        i3 = R.drawable.msg_discussion;
                    }
                    z2 = z;
                    L.b(i3, sc6.M0(i2, null), new xn0(cv1Var2, j, (byte) 4), false);
                    i = 2131746397;
                    str5 = null;
                } else {
                    z2 = z;
                    i = 2131746397;
                }
                L.b(R.drawable.msg_copy, sc6.M0(i, str5), new om1(cv1Var2, ww9Var, str6, (byte) 3), false);
                if (bool.booleanValue()) {
                    L.b(R.drawable.outline_gram_24, sc6.M0(2131752626, str5), new jl1(cv1Var2, str6, (byte) 11), false);
                }
                L.k();
                if (j != 0) {
                    spannableString = null;
                    L.n(tLObject, sc6.M0(objArr != false ? 2131743190 : z2 ? 2131743204 : 2131743197, null), new xn0(cv1Var2, j, (byte) 5));
                } else {
                    spannableString = null;
                    L.p(13, gl.M(200.0f), sc6.M0(2131747856, null));
                }
                ww9Var.e(L);
                ww9Var.f(ec2Var, characterStyle, spannableString, false);
                cv1Var2.showDialog(ww9Var);
                break;
            case 2:
                cv1 cv1Var3 = (cv1) this.b;
                fq1 fq1Var = (fq1) this.d;
                int[] iArr = (int[]) this.c;
                ec2 ec2Var2 = (ec2) this.e;
                y57 y57Var = (y57) this.f;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                if (cv1Var3.qc == fq1Var) {
                    iArr[0] = 0;
                    fq1Var.c(false);
                    if (messages_messages != null) {
                        cv1Var3.getMessagesController().j4(messages_messages.users, false);
                        cv1Var3.getMessagesController().c4(messages_messages.chats, false);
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
                        if (richMessage != null && (message = y57Var.k) != null) {
                            message.rich_message = richMessage;
                            y57Var.y2 = null;
                            mu1 mu1Var = cv1Var3.ld;
                            if (mu1Var != null && ec2Var2 != null) {
                                mu1Var.f(ec2Var2, true, false, true);
                                break;
                            }
                        }
                    }
                }
                break;
            case 3:
                c cVar = (c) this.b;
                co1 co1Var = (co1) this.d;
                w35 w35Var = (w35) this.c;
                z35 z35Var = (z35) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.f;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TL_update.TL_updateSentWalletTransaction F = c.F(updates);
                if (updates != null) {
                    Utilities.d.c(new pf4(cVar, updates, b));
                }
                if (F != null) {
                    String str7 = F.msg_hash;
                    if (!TextUtils.isEmpty(str7) && c.u0(str7) != null) {
                        c.P("disable backup: transfer is sent, msg_hash=" + F.msg_hash + ", gasless=" + F.gasless);
                        a aVar = new a(cVar);
                        aVar.a = F.msg_hash;
                        aVar.c = w35Var.c;
                        aVar.b = z35Var;
                        if (F.transaction != null) {
                            aVar.a();
                        } else {
                            cVar.s.add(aVar);
                        }
                        cVar.d(wallettransaction, F);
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
                eaa eaaVar = (eaa) this.c;
                y57 y57Var2 = (y57) this.e;
                co1 co1Var2 = (co1) this.f;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                TL_update.TL_updateSentWalletTransaction F2 = c.F(updates2);
                if (tL_error2 == null && F2 != null) {
                    String str8 = F2.msg_hash;
                    if (!TextUtils.isEmpty(str8) && c.u0(str8) != null) {
                        z3 = true;
                        eaaVar.k(y57Var2, updates2, !z3 || (wallettransaction2.pending && !wallettransaction2.failed && !TextUtils.isEmpty(wallettransaction2.id)));
                        if (updates2 != null) {
                            Utilities.d.c(new pf4(cVar2, updates2, b));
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
                            co1Var2.run();
                            if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                str4 = str2;
                            }
                            c.m("sendTransfer: ".concat(str4));
                            break;
                        }
                    }
                }
                z3 = false;
                eaaVar.k(y57Var2, updates2, !z3 || (wallettransaction2.pending && !wallettransaction2.failed && !TextUtils.isEmpty(wallettransaction2.id)));
                if (updates2 != null) {
                }
                if (!z3) {
                }
                break;
            case 5:
                x55 x55Var = (x55) this.b;
                ft ftVar = (ft) this.d;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                String str9 = (String) this.e;
                byte[] bArr = (byte[]) this.f;
                z35 z35Var2 = (z35) obj;
                String str10 = (String) obj2;
                x55Var.getClass();
                if (str10 == null) {
                    if (z35Var2 != null) {
                        z35 b3 = z35Var2.b();
                        s45 s45Var = new s45(b3, ftVar, b2);
                        TL_wallet.tonConnectGetNextEventId tonconnectgetnexteventid = new TL_wallet.tonConnectGetNextEventId();
                        tonconnectgetnexteventid.session_id = tonconnectsession.id;
                        x55Var.f.sendRequestTyped(tonconnectgetnexteventid, new hc(r10 ? (byte) 1 : (byte) 0), new x45(x55Var, s45Var, b3, tonconnectsession, str9, bArr));
                        break;
                    } else {
                        str10 = "Recovery phrase is unavailable";
                    }
                }
                ftVar.a(str10);
                break;
            case 6:
                x55 x55Var2 = (x55) this.b;
                gfc gfcVar = (gfc) this.d;
                t55 t55Var = (t55) this.c;
                z35 z35Var3 = (z35) this.e;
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
                    Utilities.d.c(new pf4(x55Var2, updates3, (byte) 18));
                } else {
                    z4 = false;
                }
                if (tL_error3 != null && "WALLET_KEY_MISMATCH".equals(tL_error3.text)) {
                    x55Var2.b.J();
                }
                if (tL_error3 == null) {
                    if (z4) {
                        i6 = -1;
                        str3 = Base64.encodeToString(sendtransfer.data_normal, 2);
                        z5 = null;
                        x55Var2.y(t55Var, z35Var3, str3, i6, z5, gfcVar);
                        break;
                    }
                    gfcVar.a(x55.z(tL_error3, "sendTransfer"));
                    break;
                } else {
                    int i9 = tL_error3.code;
                    if (i9 >= 0 && i9 < 500) {
                        z5 = x55.z(tL_error3, "sendTransfer");
                        str3 = null;
                        x55Var2.y(t55Var, z35Var3, str3, i6, z5, gfcVar);
                    }
                    gfcVar.a(x55.z(tL_error3, "sendTransfer"));
                }
                break;
            case 7:
                go7 go7Var = (go7) this.b;
                dt1 dt1Var = (dt1) this.d;
                s76 s76Var = (s76) this.c;
                String str11 = (String) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                TLObject tLObject2 = (TLObject) obj;
                Boolean bool3 = (Boolean) obj2;
                go7Var.getClass();
                dt1Var.c(false);
                zn7 zn7Var = go7Var.a;
                if (zn7Var.getParentActivity() != null) {
                    if (tLObject2 instanceof TLRPC.User) {
                        j2 = ((TLRPC.User) tLObject2).id;
                        z6 = false;
                        z7 = true;
                    } else if (tLObject2 instanceof TLRPC.Chat) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) tLObject2;
                        j2 = -chat2.id;
                        z6 = fd2.V(chat2);
                        z7 = false;
                    } else {
                        z6 = false;
                        z7 = false;
                        j2 = 0;
                    }
                    gv5 L2 = gv5.L(zn7Var, s76Var);
                    ww9 e = go7Var.e(L2);
                    if (j2 != 0) {
                        if (z6) {
                            i4 = 2131743205;
                            i5 = R.drawable.msg_channel;
                        } else {
                            i4 = 2131745321;
                            i5 = R.drawable.msg_discussion;
                        }
                        L2.b(i5, sc6.M0(i4, null), new eo7(go7Var, j2, r10 ? (byte) 1 : (byte) 0), false);
                    }
                    L2.b(R.drawable.msg_copy, sc6.M0(2131746397, null), new do7(go7Var, e, str11, (byte) 1), false);
                    if (bool3.booleanValue()) {
                        L2.b(R.drawable.outline_gram_24, sc6.M0(2131752626, null), new co7(go7Var, str11, (byte) 6), false);
                    }
                    L2.k();
                    if (j2 != 0) {
                        L2.n(tLObject2, sc6.M0(z7 ? 2131743190 : z6 ? 2131743204 : 2131743197, null), new eo7(go7Var, j2, (byte) 1));
                    } else {
                        L2.p(13, gl.M(200.0f), sc6.M0(2131747856, null));
                    }
                    go7Var.h(e, L2, s76Var, characterStyle2, null);
                    break;
                }
                break;
            default:
                go7 go7Var2 = (go7) this.b;
                boolean[] zArr2 = (boolean[]) this.d;
                dt1 dt1Var2 = (dt1) this.c;
                TLRPC.User[] userArr2 = (TLRPC.User[]) this.e;
                k9a k9aVar2 = (k9a) this.f;
                TL_wallet.walletUserAddress walletuseraddress2 = (TL_wallet.walletUserAddress) obj;
                if (!zArr2[0]) {
                    if (dt1Var2 != null) {
                        dt1Var2.c(false);
                    }
                    if (walletuseraddress2 != null && walletuseraddress2.user_id != 0) {
                        user2 = go7Var2.a().X1(Long.valueOf(walletuseraddress2.user_id));
                    }
                    userArr2[0] = user2;
                    k9aVar2.run();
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
