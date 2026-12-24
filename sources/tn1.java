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
import org.telegram.tlgen.TLMethod_wallet_sendTransfer;
import org.telegram.tlgen.TLMethod_wallet_tonConnectNextEventId;
import org.telegram.ui.Wallet.a;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tn1 implements vpc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ tn1(zv1 zv1Var, er1 er1Var, yd2 yd2Var, String str, CharacterStyle characterStyle) {
        this.a = (byte) 1;
        this.b = zv1Var;
        this.c = er1Var;
        this.d = yd2Var;
        this.e = str;
        this.f = characterStyle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x026a  */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r1v8, types: [org.telegram.ui.ActionBar.e, zv1] */
    /* JADX WARN: Type inference failed for: r28v0 */
    /* JADX WARN: Type inference failed for: r28v1 */
    /* JADX WARN: Type inference failed for: r28v2 */
    /* JADX WARN: Type inference failed for: r28v4 */
    @Override // vpc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        boolean z;
        long j;
        int i;
        String str;
        SpannableString spannableString;
        int i2;
        int i3;
        TL_iv.RichMessage richMessage;
        TLRPC.Message message;
        String str2;
        ?? r12;
        String str3;
        boolean z2;
        String z3;
        String str4;
        boolean z4;
        ?? r28;
        long j2;
        int i4;
        int i5;
        String str5 = "NULL_ERROR";
        byte b = 19;
        TLRPC.User user = null;
        byte b2 = 1;
        r8 = true;
        boolean z5 = true;
        byte b3 = 0;
        switch (this.a) {
            case 0:
                zv1 zv1Var = (zv1) this.b;
                boolean[] zArr = (boolean[]) this.d;
                er1 er1Var = (er1) this.c;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                kha khaVar = (kha) this.f;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                if (!zArr[0]) {
                    if (er1Var != null) {
                        er1Var.c(false);
                    }
                    userArr[0] = (walletuseraddress == null || walletuseraddress.user_id == 0) ? null : zv1Var.getMessagesController().Z1(Long.valueOf(walletuseraddress.user_id));
                    khaVar.run();
                    break;
                }
                break;
            case 1:
                ?? r1 = (zv1) this.b;
                er1 er1Var2 = (er1) this.c;
                yd2 yd2Var = (yd2) this.d;
                String str6 = (String) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                TLObject tLObject = (TLObject) obj;
                Boolean bool = (Boolean) obj2;
                er1Var2.c(false);
                if (tLObject instanceof TLRPC.User) {
                    j = ((TLRPC.User) tLObject).id;
                    z = false;
                } else if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    j = -chat.id;
                    z = bf2.V(chat);
                    b2 = 0;
                } else {
                    z = false;
                    b2 = 0;
                    j = 0;
                }
                g16 L = g16.L(r1, yd2Var);
                g5a g5aVar = new g5a(r1.getParentActivity(), r1.Ia);
                L.p = new in1(g5aVar, b3);
                int i6 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                boolean z6 = z;
                if (i6 != 0) {
                    if (z) {
                        i2 = 2131743035;
                        i3 = R.drawable.msg_channel;
                    } else {
                        i2 = 2131745185;
                        i3 = R.drawable.msg_discussion;
                    }
                    i = i6;
                    L.b(i3, wi6.M0(i2, null), new ep0(r1, j, (byte) 3), false);
                    str = null;
                } else {
                    i = i6;
                    str = null;
                }
                L.b(R.drawable.msg_copy, wi6.M0(2131746270, str), new qn1(r1, g5aVar, str6, (byte) 2), false);
                if (bool.booleanValue()) {
                    L.b(R.drawable.outline_gram_24, wi6.M0(2131752628, str), new mm1(r1, str6, (byte) 11), false);
                }
                L.k();
                if (i != 0) {
                    spannableString = null;
                    L.n(tLObject, wi6.M0(b2 != 0 ? 2131743020 : z6 ? 2131743034 : 2131743027, null), new ep0(r1, j, (byte) 4));
                } else {
                    spannableString = null;
                    L.p(13, bm.M(200.0f), wi6.M0(2131747730, null));
                }
                g5aVar.e(L);
                g5aVar.f(yd2Var, characterStyle, spannableString, false);
                r1.showDialog(g5aVar);
                break;
            case 2:
                zv1 zv1Var2 = (zv1) this.b;
                fr1 fr1Var = (fr1) this.d;
                int[] iArr = (int[]) this.c;
                yd2 yd2Var2 = (yd2) this.e;
                fc7 fc7Var = (fc7) this.f;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                if (zv1Var2.Ec == fr1Var) {
                    iArr[0] = 0;
                    fr1Var.c(false);
                    if (messages_messages != null) {
                        zv1Var2.getMessagesController().m4(messages_messages.users, false);
                        zv1Var2.getMessagesController().f4(messages_messages.chats, false);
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
                        if (richMessage != null && (message = fc7Var.k) != null) {
                            message.rich_message = richMessage;
                            fc7Var.o0(null);
                            jv1 jv1Var = zv1Var2.zd;
                            if (jv1Var != null && yd2Var2 != null) {
                                jv1Var.e(yd2Var2, true, false, true);
                                break;
                            }
                        }
                    }
                }
                break;
            case 3:
                c cVar = (c) this.b;
                hp1 hp1Var = (hp1) this.d;
                g95 g95Var = (g95) this.c;
                j95 j95Var = (j95) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.f;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TL_update.TL_updateSentWalletTransaction I = c.I(updates);
                if (updates != null) {
                    Utilities.d.b(new pi4(cVar, updates, b));
                }
                if (I != null) {
                    String str7 = I.msg_hash;
                    if (!TextUtils.isEmpty(str7) && c.B0(str7) != null) {
                        c.V("disable backup: transfer is sent, msg_hash=" + I.msg_hash + ", gasless=" + I.gasless);
                        a aVar = new a(cVar);
                        aVar.a = I.msg_hash;
                        aVar.c = g95Var.c;
                        aVar.b = j95Var;
                        if (I.transaction != null) {
                            aVar.a();
                        } else {
                            cVar.s.add(aVar);
                        }
                        cVar.d(wallettransaction, I);
                        break;
                    }
                }
                hp1Var.run();
                if (tL_error != null && (str2 = tL_error.text) != null) {
                    str5 = str2;
                }
                c.o("disable backup: sendTransfer: ".concat(str5));
                break;
            case 4:
                c cVar2 = (c) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) this.d;
                pia piaVar = (pia) this.c;
                fc7 fc7Var2 = (fc7) this.e;
                hp1 hp1Var2 = (hp1) this.f;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                TL_update.TL_updateSentWalletTransaction I2 = c.I(updates2);
                if (tL_error2 == null && I2 != null) {
                    String str8 = I2.msg_hash;
                    if (!TextUtils.isEmpty(str8) && c.B0(str8) != null) {
                        r12 = true;
                        ?? r13 = (!wallettransaction2.pending || wallettransaction2.failed || TextUtils.isEmpty(wallettransaction2.id)) ? false : true;
                        if (r12 == false && r13 == false) {
                            z5 = false;
                        }
                        piaVar.k(fc7Var2, updates2, z5);
                        if (updates2 != null) {
                            Utilities.d.b(new pi4(cVar2, updates2, b));
                        }
                        if (r12 != true) {
                            c.V("transfer is sent, msg_hash=" + I2.msg_hash + ", gasless=" + I2.gasless);
                            Runnable runnable = (Runnable) cVar2.r.remove(wallettransaction2);
                            if (runnable != null) {
                                runnable.run();
                            }
                            cVar2.d(wallettransaction2, I2);
                            break;
                        } else {
                            hp1Var2.run();
                            if (tL_error2 != null && (str3 = tL_error2.text) != null) {
                                str5 = str3;
                            }
                            c.o("sendTransfer: ".concat(str5));
                            break;
                        }
                    }
                }
                r12 = false;
                if (!wallettransaction2.pending) {
                }
                if (r12 == false) {
                    z5 = false;
                }
                piaVar.k(fc7Var2, updates2, z5);
                if (updates2 != null) {
                }
                if (r12 != true) {
                }
                break;
            case 5:
                pb5 pb5Var = (pb5) this.b;
                cqc cqcVar = (cqc) this.d;
                lb5 lb5Var = (lb5) this.c;
                j95 j95Var2 = (j95) this.e;
                TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer = (TLMethod_wallet_sendTransfer) this.f;
                TLRPC.Updates updates3 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates3 != null) {
                    z2 = updates3.update instanceof TL_update.TL_updateSentWalletTransaction;
                    ArrayList<TLRPC.Update> arrayList = updates3.updates;
                    int size = arrayList.size();
                    int i8 = 0;
                    while (i8 < size) {
                        TLRPC.Update update = arrayList.get(i8);
                        i8++;
                        z2 |= update instanceof TL_update.TL_updateSentWalletTransaction;
                    }
                    Utilities.d.b(new pi4(pb5Var, updates3, (byte) 23));
                } else {
                    z2 = false;
                }
                if (tL_error3 != null && "WALLET_KEY_MISMATCH".equals(tL_error3.text)) {
                    pb5Var.b.O();
                }
                if (tL_error3 == null) {
                    if (z2) {
                        b3 = -1;
                        str4 = Base64.encodeToString(tLMethod_wallet_sendTransfer.data_normal, 2);
                        z3 = null;
                        pb5Var.y(lb5Var, j95Var2, str4, b3, z3, cqcVar);
                        break;
                    }
                    cqcVar.a(pb5.z(tL_error3, "sendTransfer"));
                    break;
                } else {
                    int i9 = tL_error3.code;
                    if (i9 >= 0 && i9 < 500) {
                        z3 = pb5.z(tL_error3, "sendTransfer");
                        str4 = null;
                        pb5Var.y(lb5Var, j95Var2, str4, b3, z3, cqcVar);
                    }
                    cqcVar.a(pb5.z(tL_error3, "sendTransfer"));
                }
                break;
            case 6:
                pb5 pb5Var2 = (pb5) this.b;
                rd rdVar = (rd) this.d;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                String str9 = (String) this.e;
                byte[] bArr = (byte[]) this.f;
                j95 j95Var3 = (j95) obj;
                String str10 = (String) obj2;
                pb5Var2.getClass();
                if (str10 == null) {
                    if (j95Var3 != null) {
                        j95 b4 = j95Var3.b();
                        w85 w85Var = new w85((Object) b4, (Object) rdVar, (byte) 6);
                        TLMethod_wallet_tonConnectNextEventId tLMethod_wallet_tonConnectNextEventId = new TLMethod_wallet_tonConnectNextEventId();
                        tLMethod_wallet_tonConnectNextEventId.session_id = tonconnectsession.id;
                        pb5Var2.f.sendRequestTyped(tLMethod_wallet_tonConnectNextEventId, new tc(b3), new oa5(pb5Var2, w85Var, b4, tonconnectsession, str9, bArr));
                        break;
                    } else {
                        str10 = "Recovery phrase is unavailable";
                    }
                }
                rdVar.a(str10);
                break;
            case 7:
                hv7 hv7Var = (hv7) this.b;
                au1 au1Var = (au1) this.d;
                ud6 ud6Var = (ud6) this.c;
                String str11 = (String) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                TLObject tLObject2 = (TLObject) obj;
                Boolean bool2 = (Boolean) obj2;
                hv7Var.getClass();
                au1Var.c(false);
                su7 su7Var = hv7Var.a;
                if (su7Var.getParentActivity() != null) {
                    if (tLObject2 instanceof TLRPC.User) {
                        j2 = ((TLRPC.User) tLObject2).id;
                        r28 = true;
                        z4 = false;
                    } else if (tLObject2 instanceof TLRPC.Chat) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) tLObject2;
                        j2 = -chat2.id;
                        z4 = bf2.V(chat2);
                        r28 = false;
                    } else {
                        z4 = false;
                        r28 = false;
                        j2 = 0;
                    }
                    g16 L2 = g16.L(su7Var, ud6Var);
                    g5a e = hv7Var.e(L2);
                    if (j2 != 0) {
                        if (z4) {
                            i4 = 2131743035;
                            i5 = R.drawable.msg_channel;
                        } else {
                            i4 = 2131745185;
                            i5 = R.drawable.msg_discussion;
                        }
                        L2.b(i5, wi6.M0(i4, null), new fv7(hv7Var, j2, b3), false);
                    }
                    L2.b(R.drawable.msg_copy, wi6.M0(2131746270, null), new ev7(hv7Var, e, str11, b2), false);
                    if (bool2.booleanValue()) {
                        L2.b(R.drawable.outline_gram_24, wi6.M0(2131752628, null), new cv7(hv7Var, str11, (byte) 6), false);
                    }
                    L2.k();
                    if (j2 != 0) {
                        L2.n(tLObject2, wi6.M0(r28 != false ? 2131743020 : z4 ? 2131743034 : 2131743027, null), new fv7(hv7Var, j2, b2));
                    } else {
                        L2.p(13, bm.M(200.0f), wi6.M0(2131747730, null));
                    }
                    hv7Var.h(e, L2, ud6Var, characterStyle2, null);
                    break;
                }
                break;
            default:
                hv7 hv7Var2 = (hv7) this.b;
                boolean[] zArr2 = (boolean[]) this.d;
                au1 au1Var2 = (au1) this.c;
                TLRPC.User[] userArr2 = (TLRPC.User[]) this.e;
                kha khaVar2 = (kha) this.f;
                TL_wallet.walletUserAddress walletuseraddress2 = (TL_wallet.walletUserAddress) obj;
                if (!zArr2[0]) {
                    if (au1Var2 != null) {
                        au1Var2.c(false);
                    }
                    if (walletuseraddress2 != null && walletuseraddress2.user_id != 0) {
                        user = hv7Var2.a().Z1(Long.valueOf(walletuseraddress2.user_id));
                    }
                    userArr2[0] = user;
                    khaVar2.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ tn1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
