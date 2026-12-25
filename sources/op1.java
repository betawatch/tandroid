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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class op1 implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ op1(wx1 wx1Var, at1 at1Var, dg2 dg2Var, String str, CharacterStyle characterStyle) {
        this.a = (byte) 1;
        this.b = wx1Var;
        this.c = at1Var;
        this.d = dg2Var;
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
    /* JADX WARN: Type inference failed for: r1v5, types: [org.telegram.ui.ActionBar.e, wx1] */
    /* JADX WARN: Type inference failed for: r27v0 */
    /* JADX WARN: Type inference failed for: r27v1 */
    /* JADX WARN: Type inference failed for: r27v2 */
    /* JADX WARN: Type inference failed for: r27v4 */
    @Override // vwc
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
                wx1 wx1Var = (wx1) this.b;
                boolean[] zArr = (boolean[]) this.d;
                at1 at1Var = (at1) this.c;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                zna znaVar = (zna) this.f;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                if (!zArr[0]) {
                    if (at1Var != null) {
                        at1Var.c(false);
                    }
                    if (walletuseraddress != null && walletuseraddress.user_id != 0) {
                        user = wx1Var.getMessagesController().b2(Long.valueOf(walletuseraddress.user_id));
                    }
                    userArr[0] = user;
                    znaVar.run();
                    break;
                }
                break;
            case 1:
                ?? r1 = (wx1) this.b;
                at1 at1Var2 = (at1) this.c;
                dg2 dg2Var = (dg2) this.d;
                String str6 = (String) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                TLObject tLObject = (TLObject) obj;
                Boolean bool2 = (Boolean) obj2;
                at1Var2.c(false);
                if (tLObject instanceof TLRPC.User) {
                    j = ((TLRPC.User) tLObject).id;
                    z = false;
                    z2 = true;
                } else if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    j = -chat.id;
                    z = fh2.V(chat);
                    z2 = false;
                } else {
                    z = false;
                    z2 = false;
                    j = 0;
                }
                d76 L = d76.L(r1, dg2Var);
                qba qbaVar = new qba(r1.getParentActivity(), r1.Ma);
                L.p = new dp1(qbaVar, b2);
                boolean z7 = z;
                if (j != 0) {
                    if (z) {
                        i2 = 2131743007;
                        i = R.drawable.msg_channel;
                    } else {
                        i = R.drawable.msg_discussion;
                        i2 = 2131745157;
                    }
                    bool = bool2;
                    L.b(i, uo6.M0(i2, null), new vq0(r1, j, (byte) 4), false);
                    str5 = null;
                } else {
                    bool = bool2;
                }
                L.b(R.drawable.msg_copy, uo6.M0(2131746242, str5), new lp1(r1, qbaVar, str6, (byte) 3), false);
                if (bool.booleanValue()) {
                    L.b(R.drawable.outline_gram_24, uo6.M0(2131752596, str5), new ho1(r1, str6, (byte) 11), false);
                }
                L.k();
                if (j != 0) {
                    spannableString = null;
                    L.n(tLObject, uo6.M0(z2 ? 2131742992 : z7 ? 2131743006 : 2131742999, null), new vq0(r1, j, (byte) 5));
                } else {
                    spannableString = null;
                    L.p(13, cn.M(200.0f), uo6.M0(2131747702, null));
                }
                qbaVar.e(L);
                qbaVar.f(dg2Var, characterStyle, spannableString, false);
                r1.showDialog(qbaVar);
                break;
            case 2:
                wx1 wx1Var2 = (wx1) this.b;
                bt1 bt1Var = (bt1) this.d;
                int[] iArr = (int[]) this.c;
                dg2 dg2Var2 = (dg2) this.e;
                qh7 qh7Var = (qh7) this.f;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                if (wx1Var2.Jc == bt1Var) {
                    iArr[0] = 0;
                    bt1Var.c(false);
                    if (messages_messages != null) {
                        wx1Var2.getMessagesController().p4(messages_messages.users, false);
                        wx1Var2.getMessagesController().i4(messages_messages.chats, false);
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
                        if (richMessage != null && (message = qh7Var.k) != null) {
                            message.rich_message = richMessage;
                            qh7Var.o0(null);
                            gx1 gx1Var = wx1Var2.Ed;
                            if (gx1Var != null && dg2Var2 != null) {
                                gx1Var.e(dg2Var2, true, false, true);
                                break;
                            }
                        }
                    }
                }
                break;
            case 3:
                c cVar = (c) this.b;
                br1 br1Var = (br1) this.d;
                re5 re5Var = (re5) this.c;
                ue5 ue5Var = (ue5) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.f;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TL_update.TL_updateSentWalletTransaction I = c.I(updates);
                if (updates != null) {
                    Utilities.d.b(new jn4(cVar, updates, b));
                }
                if (I != null) {
                    String str7 = I.msg_hash;
                    if (!TextUtils.isEmpty(str7) && c.B0(str7) != null) {
                        c.V("disable backup: transfer is sent, msg_hash=" + I.msg_hash + ", gasless=" + I.gasless);
                        a aVar = new a(cVar);
                        aVar.a = I.msg_hash;
                        aVar.c = re5Var.c;
                        aVar.b = ue5Var;
                        if (I.transaction != null) {
                            aVar.a();
                        } else {
                            cVar.s.add(aVar);
                        }
                        cVar.d(wallettransaction, I);
                        break;
                    }
                }
                br1Var.run();
                if (tL_error != null && (str = tL_error.text) != null) {
                    str4 = str;
                }
                c.o("disable backup: sendTransfer: ".concat(str4));
                break;
            case 4:
                c cVar2 = (c) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) this.d;
                epa epaVar = (epa) this.c;
                qh7 qh7Var2 = (qh7) this.e;
                br1 br1Var2 = (br1) this.f;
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
                        epaVar.k(qh7Var2, updates2, z6);
                        if (updates2 != null) {
                            Utilities.d.b(new jn4(cVar2, updates2, b));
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
                            br1Var2.run();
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
                epaVar.k(qh7Var2, updates2, z6);
                if (updates2 != null) {
                }
                if (r13 != true) {
                }
                break;
            case 5:
                bh5 bh5Var = (bh5) this.b;
                cxc cxcVar = (cxc) this.d;
                xg5 xg5Var = (xg5) this.c;
                ue5 ue5Var2 = (ue5) this.e;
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
                    Utilities.d.b(new af5(bh5Var, updates3, z6 ? (byte) 1 : (byte) 0));
                } else {
                    z3 = false;
                }
                if (tL_error3 != null && "WALLET_KEY_MISMATCH".equals(tL_error3.text)) {
                    bh5Var.b.O();
                }
                if (tL_error3 == null) {
                    if (z3) {
                        b2 = -1;
                        str3 = Base64.encodeToString(tLMethod_wallet_sendTransfer.data_normal, 2);
                        z4 = null;
                        bh5Var.y(xg5Var, ue5Var2, str3, b2, z4, cxcVar);
                        break;
                    }
                    cxcVar.a(bh5.z(tL_error3, "sendTransfer"));
                    break;
                } else {
                    int i7 = tL_error3.code;
                    if (i7 >= 0 && i7 < 500) {
                        z4 = bh5.z(tL_error3, "sendTransfer");
                        str3 = null;
                        bh5Var.y(xg5Var, ue5Var2, str3, b2, z4, cxcVar);
                    }
                    cxcVar.a(bh5.z(tL_error3, "sendTransfer"));
                }
                break;
            case 6:
                bh5 bh5Var2 = (bh5) this.b;
                se seVar = (se) this.d;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                String str9 = (String) this.e;
                byte[] bArr = (byte[]) this.f;
                ue5 ue5Var3 = (ue5) obj;
                String str10 = (String) obj2;
                bh5Var2.getClass();
                if (str10 == null) {
                    if (ue5Var3 != null) {
                        ue5 b3 = ue5Var3.b();
                        fe5 fe5Var = new fe5((Object) b3, (Object) seVar, (byte) 7);
                        TLMethod_wallet_tonConnectNextEventId tLMethod_wallet_tonConnectNextEventId = new TLMethod_wallet_tonConnectNextEventId();
                        tLMethod_wallet_tonConnectNextEventId.session_id = tonconnectsession.id;
                        bh5Var2.f.sendRequestTyped(tLMethod_wallet_tonConnectNextEventId, new oc(b2), new bg5(bh5Var2, fe5Var, b3, tonconnectsession, str9, bArr));
                        break;
                    } else {
                        str10 = "Recovery phrase is unavailable";
                    }
                }
                seVar.a(str10);
                break;
            case 7:
                d18 d18Var = (d18) this.b;
                vv1 vv1Var = (vv1) this.d;
                tj6 tj6Var = (tj6) this.c;
                String str11 = (String) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                TLObject tLObject2 = (TLObject) obj;
                Boolean bool3 = (Boolean) obj2;
                d18Var.getClass();
                vv1Var.c(false);
                o08 o08Var = d18Var.a;
                if (o08Var.getParentActivity() != null) {
                    if (tLObject2 instanceof TLRPC.User) {
                        j2 = ((TLRPC.User) tLObject2).id;
                        r27 = true;
                        z5 = false;
                    } else if (tLObject2 instanceof TLRPC.Chat) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) tLObject2;
                        j2 = -chat2.id;
                        z5 = fh2.V(chat2);
                        r27 = false;
                    } else {
                        z5 = false;
                        r27 = false;
                        j2 = 0;
                    }
                    d76 L2 = d76.L(o08Var, tj6Var);
                    qba e = d18Var.e(L2);
                    if (j2 != 0) {
                        if (z5) {
                            i4 = 2131743007;
                            i3 = R.drawable.msg_channel;
                        } else {
                            i3 = R.drawable.msg_discussion;
                            i4 = 2131745157;
                        }
                        L2.b(i3, uo6.M0(i4, null), new b18(d18Var, j2, b2), false);
                    }
                    L2.b(R.drawable.msg_copy, uo6.M0(2131746242, null), new a18(d18Var, e, str11, z6 ? (byte) 1 : (byte) 0), false);
                    if (bool3.booleanValue()) {
                        L2.b(R.drawable.outline_gram_24, uo6.M0(2131752596, null), new y08(d18Var, str11, (byte) 6), false);
                    }
                    L2.k();
                    if (j2 != 0) {
                        L2.n(tLObject2, uo6.M0(r27 != false ? 2131742992 : z5 ? 2131743006 : 2131742999, null), new b18(d18Var, j2, z6 ? (byte) 1 : (byte) 0));
                    } else {
                        L2.p(13, cn.M(200.0f), uo6.M0(2131747702, null));
                    }
                    d18Var.h(e, L2, tj6Var, characterStyle2, null);
                    break;
                }
                break;
            default:
                d18 d18Var2 = (d18) this.b;
                boolean[] zArr2 = (boolean[]) this.d;
                vv1 vv1Var2 = (vv1) this.c;
                TLRPC.User[] userArr2 = (TLRPC.User[]) this.e;
                zna znaVar2 = (zna) this.f;
                TL_wallet.walletUserAddress walletuseraddress2 = (TL_wallet.walletUserAddress) obj;
                if (!zArr2[0]) {
                    if (vv1Var2 != null) {
                        vv1Var2.c(false);
                    }
                    if (walletuseraddress2 != null && walletuseraddress2.user_id != 0) {
                        user2 = d18Var2.a().b2(Long.valueOf(walletuseraddress2.user_id));
                    }
                    userArr2[0] = user2;
                    znaVar2.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ op1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
