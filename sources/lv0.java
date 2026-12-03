// default package

import android.app.Activity;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lv0 implements iic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ lv0(r0d r0dVar, c cVar, TLRPC.User user, String str) {
        this.a = (byte) 18;
        this.b = r0dVar;
        this.c = cVar;
        this.e = user;
        this.d = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:286:0x0690  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x06a5 A[Catch: Exception -> 0x06ba, all -> 0x0728, TRY_LEAVE, TryCatch #4 {all -> 0x0728, blocks: (B:224:0x058e, B:227:0x0592, B:242:0x05dd, B:243:0x05e0, B:248:0x05d2, B:251:0x05ea, B:268:0x0642, B:269:0x0645, B:271:0x0656, B:274:0x065a, B:287:0x0691, B:288:0x0694, B:290:0x06a5, B:293:0x06a9, B:300:0x06b3), top: B:223:0x058e }] */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0755  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0762  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0767  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x076c  */
    /* JADX WARN: Removed duplicated region for block: B:356:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0758 A[Catch: all -> 0x077a, TryCatch #18 {all -> 0x077a, blocks: (B:341:0x074a, B:344:0x075c, B:358:0x0758), top: B:340:0x074a }] */
    /* JADX WARN: Removed duplicated region for block: B:362:0x077e  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0783  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0788  */
    @Override // iic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        String str;
        byte[] bArr;
        String str2;
        byte[] bArr2;
        byte[][] bArr3;
        byte[] c;
        char c2;
        char c3;
        SerializedData serializedData;
        byte[] bArr4;
        Long l;
        Long l2;
        Long l3;
        int i;
        String str3;
        String str4;
        AlertDialog$Builder alertDialog$Builder;
        s87 s87Var;
        str = "NULL_ERROR";
        int i2 = 0;
        switch (this.a) {
            case 0:
                ow0 ow0Var = (ow0) this.b;
                mw0 mw0Var = (mw0) this.c;
                String str5 = (String) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (updates == null) {
                    rtb rtbVar = ow0Var.e;
                    if (tL_error != null) {
                        new b41(ow0Var, rtbVar).g0(tL_error, false);
                        ow0Var.u(mw0Var, "requested_chat_failed", ow0.x(str5, "req_id"));
                        return;
                    } else {
                        new b41(ow0Var, rtbVar).f0("UNKNOWN_BUTTON", false);
                        ow0Var.u(mw0Var, "requested_chat_failed", ow0.x(str5, "req_id"));
                        return;
                    }
                }
                yg7.s1(ow0Var.N).X3(updates, false);
                ow0Var.u(mw0Var, "requested_chat_sent", ow0.x(str5, "req_id"));
                long j = ow0Var.V.id;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                pv0 pv0Var = new pv0(ow0Var, bundle, user, j);
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(pv0Var);
                }
                sv0 sv0Var = ow0Var.c;
                if (sv0Var != null) {
                    sv0Var.b();
                    return;
                }
                return;
            case 1:
                wy4 wy4Var = (wy4) this.b;
                iz izVar = (iz) this.c;
                ty4 ty4Var = (ty4) this.d;
                TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = (TLRPC.TL_payments_getPaymentForm) this.e;
                TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    izVar.a(Boolean.FALSE, tL_error2.text);
                    ty4Var.f = false;
                    return;
                }
                byte b = 0;
                if (!(paymentForm instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    izVar.a(Boolean.FALSE, "NO_PAYMENT_FORM");
                    ty4Var.f = false;
                    return;
                } else {
                    TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                    tL_payments_sendStarsForm.form_id = ((TLRPC.TL_payments_paymentFormStarGift) paymentForm).form_id;
                    tL_payments_sendStarsForm.invoice = tL_payments_getPaymentForm.invoice;
                    wy4Var.getConnectionsManager().sendRequestTyped(tL_payments_sendStarsForm, new pc(b), new p((Object) wy4Var, (Object) ty4Var, (Object) izVar, (byte) 10));
                    return;
                }
            case 2:
                c cVar = (c) this.b;
                e65 e65Var = (e65) this.c;
                String str6 = (String) this.d;
                Runnable runnable = (Runnable) this.e;
                TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                if (apiresponse != null) {
                    try {
                        e65Var.b = Long.parseLong(new JSONObject(apiresponse.response.data).getString("balance"));
                        if (cVar.Q.get(str6) == e65Var) {
                            cVar.B0(e65Var);
                            cVar.W();
                        }
                    } catch (Exception e) {
                        c.n("failed to get balance of " + str6, e);
                    }
                }
                runnable.run();
                return;
            case 3:
                ((c) this.b).h0((l65) this.c, true, new lv0(this.d, obj2, this.e, obj, (byte) 5));
                return;
            case 4:
                c cVar2 = (c) this.b;
                ty1 ty1Var = (ty1) this.c;
                l65 l65Var = (l65) this.d;
                byte[] bArr5 = (byte[]) this.e;
                Vector vector = (Vector) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (vector == null) {
                    if (tL_error3 == null || (str3 = tL_error3.text) == null) {
                        str3 = "NULL_ERROR";
                    }
                    c.m("enable backup: didnt get backup holders: ".concat(str3));
                    if (tL_error3 != null && (str4 = tL_error3.text) != null) {
                        str = str4;
                    }
                    ty1Var.a(str);
                    return;
                }
                int size = vector.objects.size();
                if (size != 3) {
                    c.m("enable backup: expected three backup holders");
                    ty1Var.a("INVALID_BACKUP_HOLDERS_COUNT");
                    return;
                }
                byte[][] bArr6 = new byte[size][];
                try {
                    c = l65Var.c();
                } catch (Exception e2) {
                    e = e2;
                    str2 = "NULL_ERROR";
                    bArr = null;
                } catch (Throwable th) {
                    th = th;
                    bArr = null;
                }
                try {
                    bArr2 = c.e0(c);
                    try {
                        bArr3 = c.t0(bArr2, new SecureRandom());
                        try {
                            try {
                            } catch (Exception e3) {
                                e = e3;
                                str2 = "NULL_ERROR";
                            }
                            try {
                                if (d21.a) {
                                    c2 = 2;
                                    byte[] bArr7 = new byte[ds7.r3];
                                    try {
                                        int length = bArr3.length;
                                        c3 = 1;
                                        int i3 = 0;
                                        while (i3 < length) {
                                            byte[] bArr8 = bArr3[i3];
                                            String str7 = str;
                                            while (i2 < bArr8.length) {
                                                try {
                                                    bArr7[i2] = (byte) (bArr7[i2] ^ bArr8[i2]);
                                                    i2++;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    Arrays.fill(bArr7, (byte) 0);
                                                    throw th;
                                                }
                                            }
                                            i3++;
                                            str = str7;
                                            i2 = 0;
                                        }
                                        c.S("enable backup: diagnostics sharesReconstructPaddedMnemonic=" + Arrays.equals(bArr2, bArr7));
                                        Arrays.fill(bArr7, (byte) 0);
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                } else {
                                    c2 = 2;
                                    c3 = 1;
                                }
                                int i4 = 0;
                                while (i4 < size) {
                                    TL_wallet.holderDc holderdc = (TL_wallet.holderDc) vector.objects.get(i4);
                                    SerializedData serializedData2 = new SerializedData();
                                    try {
                                        TL_wallet.mnemonic_decryptedKeyPart mnemonic_decryptedkeypart = new TL_wallet.mnemonic_decryptedKeyPart();
                                        mnemonic_decryptedkeypart.share = bArr3[i4];
                                        mnemonic_decryptedkeypart.serializeToStream(serializedData2);
                                        byte[] byteArray = serializedData2.toByteArray();
                                        byte[][] bArr9 = bArr6;
                                        try {
                                            long key_generate_temporary_private_key = ConferenceCall.key_generate_temporary_private_key();
                                            l2 = Long.valueOf(key_generate_temporary_private_key);
                                            int i5 = i4;
                                            try {
                                                byte[] key_to_public_key = ConferenceCall.key_to_public_key(key_generate_temporary_private_key);
                                                serializedData = serializedData2;
                                                try {
                                                    long key_from_public_key = ConferenceCall.key_from_public_key(holderdc.public_key);
                                                    l3 = Long.valueOf(key_from_public_key);
                                                    try {
                                                        long key_from_ecdh = ConferenceCall.key_from_ecdh(key_generate_temporary_private_key, key_from_public_key);
                                                        Long valueOf = Long.valueOf(key_from_ecdh);
                                                        try {
                                                            byte[] encrypt_message_for_one = ConferenceCall.encrypt_message_for_one(key_from_ecdh, byteArray);
                                                            byte[] bArr10 = new byte[encrypt_message_for_one.length + 32];
                                                            System.arraycopy(key_to_public_key, 0, bArr10, 0, 32);
                                                            System.arraycopy(encrypt_message_for_one, 0, bArr10, 32, encrypt_message_for_one.length);
                                                            bArr9[i5] = bArr10;
                                                            if (byteArray != null) {
                                                                Arrays.fill(byteArray, (byte) 0);
                                                            }
                                                            serializedData.cleanup();
                                                            Long[] lArr = new Long[3];
                                                            lArr[0] = valueOf;
                                                            lArr[c3] = l3;
                                                            lArr[c2] = l2;
                                                            int i6 = 0;
                                                            for (int i7 = 3; i6 < i7; i7 = 3) {
                                                                Long l4 = lArr[i6];
                                                                if (l4 != null) {
                                                                    try {
                                                                        ConferenceCall.key_destroy(l4.longValue());
                                                                    } catch (Exception unused) {
                                                                    }
                                                                }
                                                                i6++;
                                                            }
                                                            i4 = i5 + 1;
                                                            bArr6 = bArr9;
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            bArr4 = byteArray;
                                                            l = valueOf;
                                                            if (bArr4 != null) {
                                                            }
                                                            serializedData.cleanup();
                                                            Long[] lArr2 = new Long[3];
                                                            lArr2[0] = l;
                                                            lArr2[c3] = l3;
                                                            lArr2[c2] = l2;
                                                            while (i < 3) {
                                                            }
                                                            throw th;
                                                        }
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        bArr4 = byteArray;
                                                        l = null;
                                                    }
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    bArr4 = byteArray;
                                                    l = null;
                                                    l3 = null;
                                                    if (bArr4 != null) {
                                                    }
                                                    serializedData.cleanup();
                                                    Long[] lArr22 = new Long[3];
                                                    lArr22[0] = l;
                                                    lArr22[c3] = l3;
                                                    lArr22[c2] = l2;
                                                    while (i < 3) {
                                                    }
                                                    throw th;
                                                }
                                            } catch (Throwable th7) {
                                                th = th7;
                                                serializedData = serializedData2;
                                            }
                                        } catch (Throwable th8) {
                                            th = th8;
                                            serializedData = serializedData2;
                                            bArr4 = byteArray;
                                            l = null;
                                            l2 = null;
                                            l3 = null;
                                            if (bArr4 != null) {
                                                Arrays.fill(bArr4, (byte) 0);
                                            }
                                            serializedData.cleanup();
                                            Long[] lArr222 = new Long[3];
                                            lArr222[0] = l;
                                            lArr222[c3] = l3;
                                            lArr222[c2] = l2;
                                            for (i = 0; i < 3; i++) {
                                                Long l5 = lArr222[i];
                                                if (l5 != null) {
                                                    try {
                                                        ConferenceCall.key_destroy(l5.longValue());
                                                    } catch (Exception unused2) {
                                                    }
                                                }
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th9) {
                                        th = th9;
                                        serializedData = serializedData2;
                                        bArr4 = null;
                                    }
                                }
                                byte[][] bArr11 = bArr6;
                                byte b2 = 0;
                                Arrays.fill(c, (byte) 0);
                                Arrays.fill(bArr2, (byte) 0);
                                int length2 = bArr3.length;
                                int i8 = 0;
                                while (i8 < length2) {
                                    Arrays.fill(bArr3[i8], b2);
                                    i8++;
                                    b2 = 0;
                                }
                                for (int i9 = 0; i9 < size; i9++) {
                                    if (bArr11[i9] == null) {
                                        c.m("part " + i9 + " is null");
                                        ty1Var.a("PART_" + i9 + "_NULL");
                                        return;
                                    }
                                }
                                TL_wallet.enableBackup enablebackup = new TL_wallet.enableBackup();
                                enablebackup.parts = new ArrayList<>(Arrays.asList(bArr11));
                                enablebackup.new_public_key = bArr5;
                                cVar2.h0(l65Var, false, new p((Object) cVar2, (Object) ty1Var, (Object) enablebackup, (byte) 17));
                                return;
                            } catch (Exception e4) {
                                e = e4;
                                bArr = c;
                                try {
                                    c.n("enable backup", e);
                                    ty1Var.a(e.getMessage() == null ? str2 : e.getMessage());
                                    byte b3 = 0;
                                    if (bArr != null) {
                                        Arrays.fill(bArr, (byte) 0);
                                    }
                                    if (bArr2 != null) {
                                        Arrays.fill(bArr2, (byte) 0);
                                    }
                                    if (bArr3 != null) {
                                        int length3 = bArr3.length;
                                        int i10 = 0;
                                        while (i10 < length3) {
                                            Arrays.fill(bArr3[i10], b3);
                                            i10++;
                                            b3 = 0;
                                        }
                                        return;
                                    }
                                    return;
                                } catch (Throwable th10) {
                                    th = th10;
                                    byte b4 = 0;
                                    if (bArr != null) {
                                    }
                                    if (bArr2 != null) {
                                    }
                                    if (bArr3 != null) {
                                    }
                                    throw th;
                                }
                            }
                        } catch (Throwable th11) {
                            th = th11;
                            bArr = c;
                            byte b42 = 0;
                            if (bArr != null) {
                                Arrays.fill(bArr, (byte) 0);
                            }
                            if (bArr2 != null) {
                                Arrays.fill(bArr2, (byte) 0);
                            }
                            if (bArr3 != null) {
                                int length4 = bArr3.length;
                                int i11 = 0;
                                while (i11 < length4) {
                                    Arrays.fill(bArr3[i11], b42);
                                    i11++;
                                    b42 = 0;
                                }
                            }
                            throw th;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        str2 = "NULL_ERROR";
                        bArr = c;
                        bArr3 = null;
                        c.n("enable backup", e);
                        ty1Var.a(e.getMessage() == null ? str2 : e.getMessage());
                        byte b32 = 0;
                        if (bArr != null) {
                        }
                        if (bArr2 != null) {
                        }
                        if (bArr3 != null) {
                        }
                    } catch (Throwable th12) {
                        th = th12;
                        bArr = c;
                        bArr3 = null;
                        byte b422 = 0;
                        if (bArr != null) {
                        }
                        if (bArr2 != null) {
                        }
                        if (bArr3 != null) {
                        }
                        throw th;
                    }
                } catch (Exception e6) {
                    e = e6;
                    str2 = "NULL_ERROR";
                    bArr = c;
                    bArr2 = null;
                    bArr3 = null;
                    c.n("enable backup", e);
                    ty1Var.a(e.getMessage() == null ? str2 : e.getMessage());
                    byte b322 = 0;
                    if (bArr != null) {
                    }
                    if (bArr2 != null) {
                    }
                    if (bArr3 != null) {
                    }
                } catch (Throwable th13) {
                    th = th13;
                    bArr = c;
                    bArr2 = null;
                    bArr3 = null;
                    byte b4222 = 0;
                    if (bArr != null) {
                    }
                    if (bArr2 != null) {
                    }
                    if (bArr3 != null) {
                    }
                    throw th;
                }
                break;
            case 5:
                pic picVar = (pic) this.b;
                pic picVar2 = (pic) this.c;
                byte[] bArr12 = (byte[]) this.d;
                TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP = (TLRPC.InputCheckPasswordSRP) this.e;
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj;
                String str8 = (String) obj2;
                if (importedWalletProof == null) {
                    picVar.a(str8 != null ? str8 : "NULL_ERROR");
                    picVar2.a(null);
                    return;
                }
                TL_wallet.replaceWallet replacewallet = new TL_wallet.replaceWallet();
                TL_wallet.inputWalletImported inputwalletimported = new TL_wallet.inputWalletImported();
                inputwalletimported.public_key = importedWalletProof.publicKey;
                inputwalletimported.anchor_public_key = bArr12;
                TL_wallet.walletOwnershipProof walletownershipproof = new TL_wallet.walletOwnershipProof();
                inputwalletimported.proof = walletownershipproof;
                walletownershipproof.signature = importedWalletProof.signature;
                walletownershipproof.timestamp = importedWalletProof.timestamp;
                replacewallet.wallet = inputwalletimported;
                replacewallet.password = inputCheckPasswordSRP;
                picVar2.a(replacewallet);
                return;
            case 6:
                d65 d65Var = (d65) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                String str9 = (String) this.d;
                iic iicVar = (iic) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str10 = (String) obj2;
                if (wallettransaction != null) {
                    wallettransaction.nft = nftitem;
                    wallettransaction.comment = str9;
                    wallettransaction.date = ConnectionsManager.getInstance(d65Var.h.a).getCurrentTime();
                }
                if (d65Var.a) {
                    return;
                }
                iicVar.a(wallettransaction, str10);
                return;
            case 7:
                b bVar = (b) this.b;
                String str11 = (String) this.d;
                String str12 = (String) this.c;
                String str13 = (String) this.e;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                bVar.getClass();
                if (walletuseraddress == null || walletuseraddress.user_id == 0 || yg7.s1(bVar.n.a).X1(Long.valueOf(walletuseraddress.user_id)) == null) {
                    return;
                }
                ArrayList arrayList = bVar.b;
                int size2 = arrayList.size();
                int i12 = 0;
                while (i12 < size2) {
                    Object obj3 = arrayList.get(i12);
                    i12++;
                    TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj3;
                    if (TextUtils.equals(wallettransaction2.id, str11) && (wallettransaction2.peer instanceof TL_wallet.walletTransactionPeerAddress)) {
                        TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = new TL_wallet.walletTransactionPeerUser();
                        wallettransactionpeeruser.user_id = walletuseraddress.user_id;
                        wallettransactionpeeruser.address = str12;
                        wallettransactionpeeruser.domain = str13;
                        wallettransaction2.peer = wallettransactionpeeruser;
                        i2 = 1;
                    }
                }
                if (i2 != 0) {
                    bVar.l();
                    bVar.j();
                    return;
                }
                return;
            case 8:
                r85 r85Var = (r85) this.b;
                n85 n85Var = (n85) this.c;
                l65 l65Var2 = (l65) this.d;
                t65 t65Var = (t65) this.e;
                String str14 = (String) obj;
                String str15 = (String) obj2;
                if (str14 != null) {
                    try {
                        if (r85Var.A(n85Var) && !r85Var.i(n85Var)) {
                            r85Var.y(n85Var, l65Var2, new JSONObject().put("internalBoc", str14), -1, null, t65Var);
                            return;
                        }
                    } catch (JSONException e7) {
                        r85Var.y(n85Var, l65Var2, null, 0, r85.h("sign message response", e7), t65Var);
                        return;
                    }
                }
                if (str15 == null) {
                    str15 = "Request expired or wallet changed";
                }
                r85Var.y(n85Var, l65Var2, null, 0, str15, t65Var);
                return;
            case 9:
                r85 r85Var2 = (r85) this.b;
                n85 n85Var2 = (n85) this.c;
                l65 l65Var3 = (l65) this.d;
                pic picVar3 = (pic) this.e;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                String str16 = (String) obj2;
                if (sendtransfer != null && str16 == null && r85Var2.A(n85Var2) && !r85Var2.i(n85Var2)) {
                    Utilities.e.c(new b05((Object) r85Var2, (Object) sendtransfer, (Object) n85Var2, (Object) picVar3, (Object) l65Var3, (byte) 3));
                    return;
                }
                if (str16 == null) {
                    str16 = "Transfer unavailable or request expired";
                }
                r85Var2.y(n85Var2, l65Var3, null, 0, str16, picVar3);
                return;
            case 10:
                t65 t65Var2 = (t65) this.b;
                l65 l65Var4 = (l65) this.c;
                n85 n85Var3 = (n85) this.d;
                j85 j85Var = (j85) this.e;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (tonconnectchallenge == null || tL_error4 != null) {
                    t65Var2.a(r85.z(tL_error4, "registerKey"));
                    return;
                } else {
                    Utilities.e.c(new b05((Object) l65Var4, (Object) n85Var3, (Object) tonconnectchallenge, (Object) t65Var2, (Object) j85Var, (byte) 2));
                    return;
                }
            case 11:
                gw6 gw6Var = (gw6) this.b;
                ew6 ew6Var = (ew6) this.c;
                fw6 fw6Var = (fw6) this.d;
                pic picVar4 = (pic) this.e;
                TLRPC.messages_FoundStickers messages_foundstickers = (TLRPC.messages_FoundStickers) obj;
                gw6Var.S1.remove(ew6Var);
                if (fw6Var == null) {
                    fw6Var = new fw6();
                }
                ArrayList arrayList2 = fw6Var.a;
                if (messages_foundstickers instanceof TLRPC.TL_messages_foundStickers) {
                    TLRPC.TL_messages_foundStickers tL_messages_foundStickers = (TLRPC.TL_messages_foundStickers) messages_foundstickers;
                    arrayList2.addAll(tL_messages_foundStickers.stickers);
                    fw6Var.b = (tL_messages_foundStickers.flags & 1) != 0 ? Integer.valueOf(tL_messages_foundStickers.next_offset) : null;
                }
                gw6Var.T1.put(ew6Var, fw6Var);
                picVar4.a(arrayList2);
                return;
            case 12:
                gw6 gw6Var2 = (gw6) this.b;
                String str17 = (String) this.d;
                pic picVar5 = (pic) this.c;
                TLRPC.InputStickerSet inputStickerSet = (TLRPC.InputStickerSet) this.e;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj2;
                gw6Var2.J0.remove(str17);
                if (picVar5 != null) {
                    picVar5.a(tL_messages_stickerSet);
                }
                if (tL_messages_stickerSet != null) {
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        gw6Var2.J.k(stickerSet.id, tL_messages_stickerSet);
                        gw6Var2.O.put(tL_messages_stickerSet.set.short_name.toLowerCase(), tL_messages_stickerSet);
                        if (inputStickerSet instanceof TLRPC.TL_inputStickerSetEmojiDefaultStatuses) {
                            gw6Var2.P = tL_messages_stickerSet;
                            gw6Var2.Q = tL_messages_stickerSet;
                        }
                    }
                    gw6Var2.Y1(tL_messages_stickerSet);
                    gw6Var2.getNotificationCenter().k(65, Long.valueOf(tL_messages_stickerSet.set.id), tL_messages_stickerSet);
                    return;
                }
                return;
            case 13:
                fr7 fr7Var = (fr7) this.b;
                String str18 = (String) this.d;
                th7 th7Var = (th7) this.c;
                Activity activity = (Activity) this.e;
                Boolean bool = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool.booleanValue()) {
                        fr7Var.a().m(str18, true);
                    }
                    th7Var.run();
                    k11.o(activity, str18, false, null);
                    return;
                }
                return;
            case 14:
                pd pdVar = (pd) this.b;
                o75 o75Var = (o75) this.c;
                String str19 = (String) this.d;
                rtb rtbVar2 = (rtb) this.e;
                pdVar.dismiss();
                if (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue) {
                    o75Var.run();
                    return;
                }
                ky0 ky0Var = rv7.a;
                if (ky0Var != null) {
                    ky0Var.dismiss();
                    rv7.a = null;
                }
                rv7.a().I(R.raw.error, of6.M0(2131753113, null), TextUtils.isEmpty(str19) ? of6.M0(2131753114, null) : ol.M2(wtb.v0(wtb.xj, rtbVar2), of6.a0(null, null, 2131753115, str19))).j();
                return;
            case 15:
                p0b p0bVar = (p0b) this.b;
                iic iicVar2 = (iic) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                Runnable runnable2 = (Runnable) this.e;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (updates2 == null) {
                    if (tL_error5 != null) {
                        if ("STARGIFT_CRAFT_UNAVAILABLE".equalsIgnoreCase(tL_error5.text)) {
                            alertDialog$Builder = new AlertDialog$Builder(0, new w73(), p0bVar.getContext());
                            alertDialog$Builder.a.S = of6.M0(2131749693, null);
                            alertDialog$Builder.a.U = ol.T2(of6.M0(2131749695, null));
                        } else {
                            String str20 = tL_error5.text;
                            if (str20 == null || !str20.startsWith("STARGIFT_CRAFT_TOO_EARLY_")) {
                                p0bVar.j().g0(tL_error5, false);
                                runnable2.run();
                                return;
                            } else {
                                long parseLong = Long.parseLong(tL_error5.text.substring(25)) + ConnectionsManager.getInstance(p0bVar.a).getCurrentTime();
                                alertDialog$Builder = new AlertDialog$Builder(0, new w73(), p0bVar.getContext());
                                alertDialog$Builder.a.S = of6.M0(2131749693, null);
                                alertDialog$Builder.a.U = ol.T2(of6.a0(null, null, 2131749694, of6.x(parseLong, true)));
                            }
                        }
                        z00.u(null, 2131747545, alertDialog$Builder, null);
                        runnable2.run();
                        return;
                    }
                    return;
                }
                ArrayList y0 = yg7.y0(updates2, TL_update.TL_updateNewMessage.class);
                int size3 = y0.size();
                int i13 = 0;
                while (true) {
                    if (i13 < size3) {
                        Object obj4 = y0.get(i13);
                        i13++;
                        TLRPC.Message message = ((TL_update.TL_updateNewMessage) obj4).message;
                        if (message != null && (message.action instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                            s87Var = new s87(p0bVar.a, message, false, false);
                        }
                    } else {
                        s87Var = null;
                    }
                }
                yg7.s1(p0bVar.a).X3(updates2, false);
                if (s87Var != null) {
                    TL_stars.StarGift starGift = ((TLRPC.TL_messageActionStarGiftUnique) s87Var.k.action).gift;
                    iicVar2.a(starGift, new uu8((Object) p0bVar, (Object) s87Var, (Object) arrayList3, (Object) starGift, (byte) 29));
                    return;
                }
                iicVar2.a(null, null);
                b3b.v(p0bVar.a, false).L();
                s2b D = b3b.v(p0bVar.a, false).D(xgc.h(p0bVar.a).e(), false);
                if (D != null) {
                    D.l(arrayList3, null);
                    return;
                }
                return;
            case 16:
                p0b p0bVar2 = (p0b) this.b;
                j11 j11Var = (j11) this.c;
                j05 j05Var = (j05) this.d;
                xxa xxaVar = (xxa) this.e;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (stargiftdepositpayload != null) {
                    xxaVar.a(stargiftdepositpayload);
                    return;
                } else {
                    j11Var.b();
                    (j05Var != null ? new b41(j05Var.c, p0bVar2.H0) : p0bVar2.j()).g0(tL_error6, false);
                    return;
                }
            case 17:
                boolean[] zArr = (boolean[]) this.b;
                lp7[] lp7VarArr = (lp7[]) this.c;
                rtb rtbVar3 = (rtb) this.d;
                kva kvaVar = (kva) this.e;
                String str21 = (String) obj;
                String str22 = (String) obj2;
                zArr[0] = false;
                if (str22 != null) {
                    new b41(lp7VarArr[0].E, rtbVar3).f0(str22, false);
                    return;
                }
                kvaVar.setPadding(ol.M(19.0f), ol.M(9.0f), ol.M(15.0f), ol.M(8.0f));
                SpannableString spannableString = new SpannableString(str21);
                osb osbVar = new osb();
                osbVar.a |= 256;
                spannableString.setSpan(new psb(osbVar, 0), 0, spannableString.length(), 33);
                kvaVar.setText(spannableString);
                kvaVar.setTextIsSelectable(true);
                kvaVar.setOnClickListener(null);
                kvaVar.setStateListAnimator(null);
                if (kvaVar.d || kvaVar.f) {
                    return;
                }
                kvaVar.e = true;
                if (kvaVar.getLayout() == null || kvaVar.isLayoutRequested()) {
                    return;
                }
                kvaVar.c((kvaVar.getWidth() / 2.0f) - kvaVar.getPaddingLeft(), ((kvaVar.getHeight() / 2.0f) - kvaVar.getPaddingTop()) + kvaVar.getScrollY());
                return;
            default:
                ((r0d) this.b).h0((c) this.c, (TLRPC.User) this.e, (String) this.d, (TL_wallet.walletTransaction) obj, (String) obj2);
                return;
        }
    }

    public /* synthetic */ lv0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ lv0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = str;
        this.c = obj2;
        this.e = obj3;
    }
}
