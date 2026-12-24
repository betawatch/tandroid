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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qp1 implements dyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ qp1(yx1 yx1Var, ct1 ct1Var, eg2 eg2Var, String str, CharacterStyle characterStyle) {
        this.a = (byte) 1;
        this.b = yx1Var;
        this.c = ct1Var;
        this.d = eg2Var;
        this.e = str;
        this.f = characterStyle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0267  */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r1v5, types: [org.telegram.ui.ActionBar.e, yx1] */
    /* JADX WARN: Type inference failed for: r27v0 */
    /* JADX WARN: Type inference failed for: r27v1 */
    /* JADX WARN: Type inference failed for: r27v2 */
    /* JADX WARN: Type inference failed for: r27v4 */
    @Override // dyc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        long j;
        Boolean bool;
        SpannableString spannableString;
        int i;
        int i2;
        TL_iv.RichMessage richMessage;
        TLRPC.Message message;
        String str;
        ?? r13;
        String str2;
        boolean z3;
        String z4;
        String str3;
        boolean z5;
        ?? r27;
        long j2;
        int i3;
        int i4;
        String str4 = "NULL_ERROR";
        byte b = 27;
        TLRPC.User user = null;
        r5 = null;
        TLRPC.User user2 = null;
        String str5 = null;
        user = null;
        boolean z6 = true;
        z6 = true;
        byte b2 = 0;
        switch (this.a) {
            case 0:
                yx1 yx1Var = (yx1) this.b;
                boolean[] zArr = (boolean[]) this.d;
                ct1 ct1Var = (ct1) this.c;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                zoa zoaVar = (zoa) this.f;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                if (!zArr[0]) {
                    if (ct1Var != null) {
                        ct1Var.c(false);
                    }
                    if (walletuseraddress != null && walletuseraddress.user_id != 0) {
                        user = yx1Var.getMessagesController().a2(Long.valueOf(walletuseraddress.user_id));
                    }
                    userArr[0] = user;
                    zoaVar.run();
                    break;
                }
                break;
            case 1:
                ?? r1 = (yx1) this.b;
                ct1 ct1Var2 = (ct1) this.c;
                eg2 eg2Var = (eg2) this.d;
                String str6 = (String) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                TLObject tLObject = (TLObject) obj;
                Boolean bool2 = (Boolean) obj2;
                ct1Var2.c(false);
                if (tLObject instanceof TLRPC.User) {
                    j = ((TLRPC.User) tLObject).id;
                    z = false;
                    z2 = true;
                } else if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    j = -chat.id;
                    z = hh2.V(chat);
                    z2 = false;
                } else {
                    z = false;
                    z2 = false;
                    j = 0;
                }
                g76 L = g76.L(r1, eg2Var);
                qca qcaVar = new qca(r1.getParentActivity(), r1.Ma);
                L.p = new fp1(qcaVar, b2);
                boolean z7 = z;
                if (j != 0) {
                    if (z) {
                        i2 = 2131743004;
                        i = R.drawable.msg_channel;
                    } else {
                        i = R.drawable.msg_discussion;
                        i2 = 2131745154;
                    }
                    bool = bool2;
                    L.b(i, xo6.M0(i2, null), new wq0(r1, j, (byte) 4), false);
                    str5 = null;
                } else {
                    bool = bool2;
                }
                L.b(R.drawable.msg_copy, xo6.M0(2131746239, str5), new np1(r1, qcaVar, str6, (byte) 3), false);
                if (bool.booleanValue()) {
                    L.b(R.drawable.outline_gram_24, xo6.M0(2131752596, str5), new jo1(r1, str6, (byte) 11), false);
                }
                L.k();
                if (j != 0) {
                    spannableString = null;
                    L.n(tLObject, xo6.M0(z2 ? 2131742989 : z7 ? 2131743003 : 2131742996, null), new wq0(r1, j, (byte) 5));
                } else {
                    spannableString = null;
                    L.p(13, cn.M(200.0f), xo6.M0(2131747699, null));
                }
                qcaVar.e(L);
                qcaVar.f(eg2Var, characterStyle, spannableString, false);
                r1.showDialog(qcaVar);
                break;
            case 2:
                yx1 yx1Var2 = (yx1) this.b;
                dt1 dt1Var = (dt1) this.d;
                int[] iArr = (int[]) this.c;
                eg2 eg2Var2 = (eg2) this.e;
                fi7 fi7Var = (fi7) this.f;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                if (yx1Var2.Jc == dt1Var) {
                    iArr[0] = 0;
                    dt1Var.c(false);
                    if (messages_messages != null) {
                        yx1Var2.getMessagesController().o4(messages_messages.users, false);
                        yx1Var2.getMessagesController().h4(messages_messages.chats, false);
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
                        if (richMessage != null && (message = fi7Var.k) != null) {
                            message.rich_message = richMessage;
                            fi7Var.o0(null);
                            ix1 ix1Var = yx1Var2.Ed;
                            if (ix1Var != null && eg2Var2 != null) {
                                ix1Var.e(eg2Var2, true, false, true);
                                break;
                            }
                        }
                    }
                }
                break;
            case 3:
                c cVar = (c) this.b;
                dr1 dr1Var = (dr1) this.d;
                ve5 ve5Var = (ve5) this.c;
                ye5 ye5Var = (ye5) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.f;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TL_update.TL_updateSentWalletTransaction I = c.I(updates);
                if (updates != null) {
                    Utilities.d.b(new ln4(cVar, updates, b));
                }
                if (I != null) {
                    String str7 = I.msg_hash;
                    if (!TextUtils.isEmpty(str7) && c.B0(str7) != null) {
                        c.V("disable backup: transfer is sent, msg_hash=" + I.msg_hash + ", gasless=" + I.gasless);
                        a aVar = new a(cVar);
                        aVar.a = I.msg_hash;
                        aVar.c = ve5Var.c;
                        aVar.b = ye5Var;
                        if (I.transaction != null) {
                            aVar.a();
                        } else {
                            cVar.s.add(aVar);
                        }
                        cVar.d(wallettransaction, I);
                        break;
                    }
                }
                dr1Var.run();
                if (tL_error != null && (str = tL_error.text) != null) {
                    str4 = str;
                }
                c.o("disable backup: sendTransfer: ".concat(str4));
                break;
            case 4:
                c cVar2 = (c) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) this.d;
                eqa eqaVar = (eqa) this.c;
                fi7 fi7Var2 = (fi7) this.e;
                dr1 dr1Var2 = (dr1) this.f;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                TL_update.TL_updateSentWalletTransaction I2 = c.I(updates2);
                if (tL_error2 == null && I2 != null) {
                    String str8 = I2.msg_hash;
                    if (!TextUtils.isEmpty(str8) && c.B0(str8) != null) {
                        r13 = true;
                        ?? r14 = (!wallettransaction2.pending || wallettransaction2.failed || TextUtils.isEmpty(wallettransaction2.id)) ? false : true;
                        if (r13 == false && r14 == false) {
                            z6 = false;
                        }
                        eqaVar.k(fi7Var2, updates2, z6);
                        if (updates2 != null) {
                            Utilities.d.b(new ln4(cVar2, updates2, b));
                        }
                        if (r13 != true) {
                            c.V("transfer is sent, msg_hash=" + I2.msg_hash + ", gasless=" + I2.gasless);
                            Runnable runnable = (Runnable) cVar2.r.remove(wallettransaction2);
                            if (runnable != null) {
                                runnable.run();
                            }
                            cVar2.d(wallettransaction2, I2);
                            break;
                        } else {
                            dr1Var2.run();
                            if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                str4 = str2;
                            }
                            c.o("sendTransfer: ".concat(str4));
                            break;
                        }
                    }
                }
                r13 = false;
                if (!wallettransaction2.pending) {
                }
                if (r13 == false) {
                    z6 = false;
                }
                eqaVar.k(fi7Var2, updates2, z6);
                if (updates2 != null) {
                }
                if (r13 != true) {
                }
                break;
            case 5:
                fh5 fh5Var = (fh5) this.b;
                kyc kycVar = (kyc) this.d;
                bh5 bh5Var = (bh5) this.c;
                ye5 ye5Var2 = (ye5) this.e;
                TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer = (TLMethod_wallet_sendTransfer) this.f;
                TLRPC.Updates updates3 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates3 != null) {
                    z3 = updates3.update instanceof TL_update.TL_updateSentWalletTransaction;
                    ArrayList<TLRPC.Update> arrayList = updates3.updates;
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        TLRPC.Update update = arrayList.get(i6);
                        i6++;
                        z3 |= update instanceof TL_update.TL_updateSentWalletTransaction;
                    }
                    Utilities.d.b(new ef5(fh5Var, updates3, z6 ? (byte) 1 : (byte) 0));
                } else {
                    z3 = false;
                }
                if (tL_error3 != null && "WALLET_KEY_MISMATCH".equals(tL_error3.text)) {
                    fh5Var.b.O();
                }
                if (tL_error3 == null) {
                    if (z3) {
                        b2 = -1;
                        str3 = Base64.encodeToString(tLMethod_wallet_sendTransfer.data_normal, 2);
                        z4 = null;
                        fh5Var.y(bh5Var, ye5Var2, str3, b2, z4, kycVar);
                        break;
                    }
                    kycVar.a(fh5.z(tL_error3, "sendTransfer"));
                    break;
                } else {
                    int i7 = tL_error3.code;
                    if (i7 >= 0 && i7 < 500) {
                        z4 = fh5.z(tL_error3, "sendTransfer");
                        str3 = null;
                        fh5Var.y(bh5Var, ye5Var2, str3, b2, z4, kycVar);
                    }
                    kycVar.a(fh5.z(tL_error3, "sendTransfer"));
                }
                break;
            case 6:
                fh5 fh5Var2 = (fh5) this.b;
                se seVar = (se) this.d;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                String str9 = (String) this.e;
                byte[] bArr = (byte[]) this.f;
                ye5 ye5Var3 = (ye5) obj;
                String str10 = (String) obj2;
                fh5Var2.getClass();
                if (str10 == null) {
                    if (ye5Var3 != null) {
                        ye5 b3 = ye5Var3.b();
                        je5 je5Var = new je5((Object) b3, (Object) seVar, (byte) 7);
                        TLMethod_wallet_tonConnectNextEventId tLMethod_wallet_tonConnectNextEventId = new TLMethod_wallet_tonConnectNextEventId();
                        tLMethod_wallet_tonConnectNextEventId.session_id = tonconnectsession.id;
                        fh5Var2.f.sendRequestTyped(tLMethod_wallet_tonConnectNextEventId, new oc(b2), new fg5(fh5Var2, je5Var, b3, tonconnectsession, str9, bArr));
                        break;
                    } else {
                        str10 = "Recovery phrase is unavailable";
                    }
                }
                seVar.a(str10);
                break;
            case 7:
                r18 r18Var = (r18) this.b;
                xv1 xv1Var = (xv1) this.d;
                vj6 vj6Var = (vj6) this.c;
                String str11 = (String) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                TLObject tLObject2 = (TLObject) obj;
                Boolean bool3 = (Boolean) obj2;
                r18Var.getClass();
                xv1Var.c(false);
                c18 c18Var = r18Var.a;
                if (c18Var.getParentActivity() != null) {
                    if (tLObject2 instanceof TLRPC.User) {
                        j2 = ((TLRPC.User) tLObject2).id;
                        r27 = true;
                        z5 = false;
                    } else if (tLObject2 instanceof TLRPC.Chat) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) tLObject2;
                        j2 = -chat2.id;
                        z5 = hh2.V(chat2);
                        r27 = false;
                    } else {
                        z5 = false;
                        r27 = false;
                        j2 = 0;
                    }
                    g76 L2 = g76.L(c18Var, vj6Var);
                    qca e = r18Var.e(L2);
                    if (j2 != 0) {
                        if (z5) {
                            i4 = 2131743004;
                            i3 = R.drawable.msg_channel;
                        } else {
                            i3 = R.drawable.msg_discussion;
                            i4 = 2131745154;
                        }
                        L2.b(i3, xo6.M0(i4, null), new p18(r18Var, j2, b2), false);
                    }
                    L2.b(R.drawable.msg_copy, xo6.M0(2131746239, null), new o18(r18Var, e, str11, z6 ? (byte) 1 : (byte) 0), false);
                    if (bool3.booleanValue()) {
                        L2.b(R.drawable.outline_gram_24, xo6.M0(2131752596, null), new m18(r18Var, str11, (byte) 6), false);
                    }
                    L2.k();
                    if (j2 != 0) {
                        L2.n(tLObject2, xo6.M0(r27 != false ? 2131742989 : z5 ? 2131743003 : 2131742996, null), new p18(r18Var, j2, z6 ? (byte) 1 : (byte) 0));
                    } else {
                        L2.p(13, cn.M(200.0f), xo6.M0(2131747699, null));
                    }
                    r18Var.h(e, L2, vj6Var, characterStyle2, null);
                    break;
                }
                break;
            default:
                r18 r18Var2 = (r18) this.b;
                boolean[] zArr2 = (boolean[]) this.d;
                xv1 xv1Var2 = (xv1) this.c;
                TLRPC.User[] userArr2 = (TLRPC.User[]) this.e;
                zoa zoaVar2 = (zoa) this.f;
                TL_wallet.walletUserAddress walletuseraddress2 = (TL_wallet.walletUserAddress) obj;
                if (!zArr2[0]) {
                    if (xv1Var2 != null) {
                        xv1Var2.c(false);
                    }
                    if (walletuseraddress2 != null && walletuseraddress2.user_id != 0) {
                        user2 = r18Var2.a().a2(Long.valueOf(walletuseraddress2.user_id));
                    }
                    userArr2[0] = user2;
                    zoaVar2.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ qp1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
