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
import org.telegram.tlgen.TLMethod_payments_getPaymentForm;
import org.telegram.tlgen.TLMethod_payments_sendStarsForm;
import org.telegram.tlgen.TLMethod_wallet_enableBackup;
import org.telegram.tlgen.TLMethod_wallet_replaceWallet;
import org.telegram.tlgen.TLMethod_wallet_sendTransfer;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jx0 implements dyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ jx0(cid cidVar, c cVar, TLRPC.User user, String str) {
        this.a = (byte) 18;
        this.b = cidVar;
        this.c = cVar;
        this.e = user;
        this.d = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:286:0x068f  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x06a4 A[Catch: Exception -> 0x06b9, all -> 0x0727, TRY_LEAVE, TryCatch #3 {all -> 0x0727, blocks: (B:224:0x058d, B:227:0x0591, B:242:0x05dc, B:243:0x05df, B:248:0x05d1, B:251:0x05e9, B:268:0x0641, B:269:0x0644, B:271:0x0655, B:274:0x0659, B:287:0x0690, B:288:0x0693, B:290:0x06a4, B:293:0x06a8, B:300:0x06b2), top: B:223:0x058d }] */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0754  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0761  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0766  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x076b  */
    /* JADX WARN: Removed duplicated region for block: B:356:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0757 A[Catch: all -> 0x0779, TryCatch #18 {all -> 0x0779, blocks: (B:341:0x0749, B:344:0x075b, B:358:0x0757), top: B:340:0x0749 }] */
    /* JADX WARN: Removed duplicated region for block: B:362:0x077d  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0782  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0787  */
    @Override // dyc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        String str;
        byte[] bArr;
        String str2;
        byte[] bArr2;
        byte[][] bArr3;
        byte[] d;
        char c;
        char c2;
        SerializedData serializedData;
        byte[] bArr4;
        Long l;
        Long l2;
        Long l3;
        int i;
        byte[] byteArray;
        byte[][] bArr5;
        String str3;
        String str4;
        AlertDialog$Builder alertDialog$Builder;
        fi7 fi7Var;
        str = "NULL_ERROR";
        int i2 = 0;
        switch (this.a) {
            case 0:
                my0 my0Var = (my0) this.b;
                jy0 jy0Var = (jy0) this.c;
                String str5 = (String) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (updates == null) {
                    h8c h8cVar = my0Var.e;
                    if (tL_error != null) {
                        new d61(my0Var, h8cVar).g0(tL_error, false);
                        my0Var.u(jy0Var, "requested_chat_failed", my0.x(str5, "req_id"));
                        return;
                    } else {
                        new d61(my0Var, h8cVar).f0("UNKNOWN_BUTTON", false);
                        my0Var.u(jy0Var, "requested_chat_failed", my0.x(str5, "req_id"));
                        return;
                    }
                }
                pq7.v1(my0Var.Q).d4(updates, false);
                my0Var.u(jy0Var, "requested_chat_sent", my0.x(str5, "req_id"));
                long j = my0Var.b0.id;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                nx0 nx0Var = new nx0(my0Var, bundle, user, j);
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(nx0Var);
                }
                px0 px0Var = my0Var.c;
                if (px0Var != null) {
                    px0Var.b();
                    return;
                }
                return;
            case 1:
                m55 m55Var = (m55) this.b;
                a10 a10Var = (a10) this.c;
                j55 j55Var = (j55) this.d;
                TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = (TLMethod_payments_getPaymentForm) this.e;
                TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    a10Var.a(Boolean.FALSE, tL_error2.text);
                    j55Var.f = false;
                    return;
                } else if (!(paymentForm instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    a10Var.a(Boolean.FALSE, "NO_PAYMENT_FORM");
                    j55Var.f = false;
                    return;
                } else {
                    TLMethod_payments_sendStarsForm tLMethod_payments_sendStarsForm = new TLMethod_payments_sendStarsForm();
                    tLMethod_payments_sendStarsForm.form_id = ((TLRPC.TL_payments_paymentFormStarGift) paymentForm).form_id;
                    tLMethod_payments_sendStarsForm.invoice = tLMethod_payments_getPaymentForm.invoice;
                    m55Var.getConnectionsManager().sendRequestTyped(tLMethod_payments_sendStarsForm, new oc((byte) 0), new o((Object) m55Var, (Object) j55Var, (Object) a10Var, (byte) 10));
                    return;
                }
            case 2:
                c cVar = (c) this.b;
                re5 re5Var = (re5) this.c;
                String str6 = (String) this.d;
                Runnable runnable = (Runnable) this.e;
                TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                if (apiresponse != null) {
                    try {
                        re5Var.b = Long.parseLong(new JSONObject(apiresponse.response.data).getString("balance"));
                        if (cVar.R.get(str6) == re5Var) {
                            cVar.F0(re5Var);
                            cVar.Z();
                        }
                    } catch (Exception e) {
                        c.p("failed to get balance of " + str6, e);
                    }
                }
                runnable.run();
                return;
            case 3:
                ((c) this.b).k0((ye5) this.c, true, new jx0(this.d, obj2, this.e, obj, (byte) 5));
                return;
            case 4:
                c cVar2 = (c) this.b;
                ww1 ww1Var = (ww1) this.c;
                ye5 ye5Var = (ye5) this.d;
                byte[] bArr6 = (byte[]) this.e;
                Vector vector = (Vector) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (vector == null) {
                    if (tL_error3 == null || (str3 = tL_error3.text) == null) {
                        str3 = "NULL_ERROR";
                    }
                    c.o("enable backup: didnt get backup holders: ".concat(str3));
                    if (tL_error3 != null && (str4 = tL_error3.text) != null) {
                        str = str4;
                    }
                    ww1Var.a(str);
                    return;
                }
                int size = vector.objects.size();
                if (size != 3) {
                    c.o("enable backup: expected three backup holders");
                    ww1Var.a("INVALID_BACKUP_HOLDERS_COUNT");
                    return;
                }
                byte[][] bArr7 = new byte[size][];
                try {
                    d = ye5Var.d();
                } catch (Exception e2) {
                    e = e2;
                    str2 = "NULL_ERROR";
                    bArr = null;
                } catch (Throwable th) {
                    th = th;
                    bArr = null;
                }
                try {
                    bArr2 = c.h0(d);
                    try {
                        bArr3 = c.x0(bArr2, new SecureRandom());
                        try {
                            try {
                            } catch (Exception e3) {
                                e = e3;
                                str2 = "NULL_ERROR";
                            }
                            try {
                                if (g41.a) {
                                    c = 2;
                                    byte[] bArr8 = new byte[215];
                                    try {
                                        int length = bArr3.length;
                                        c2 = 1;
                                        int i3 = 0;
                                        while (i3 < length) {
                                            byte[] bArr9 = bArr3[i3];
                                            String str7 = str;
                                            while (i2 < bArr9.length) {
                                                try {
                                                    bArr8[i2] = (byte) (bArr8[i2] ^ bArr9[i2]);
                                                    i2++;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    Arrays.fill(bArr8, (byte) 0);
                                                    throw th;
                                                }
                                            }
                                            i3++;
                                            str = str7;
                                            i2 = 0;
                                        }
                                        c.V("enable backup: diagnostics sharesReconstructPaddedMnemonic=" + Arrays.equals(bArr2, bArr8));
                                        Arrays.fill(bArr8, (byte) 0);
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                } else {
                                    c = 2;
                                    c2 = 1;
                                }
                                int i4 = 0;
                                while (i4 < size) {
                                    TL_wallet.holderDc holderdc = (TL_wallet.holderDc) vector.objects.get(i4);
                                    SerializedData serializedData2 = new SerializedData();
                                    try {
                                        TL_wallet.mnemonic_decryptedKeyPart mnemonic_decryptedkeypart = new TL_wallet.mnemonic_decryptedKeyPart();
                                        mnemonic_decryptedkeypart.share = bArr3[i4];
                                        mnemonic_decryptedkeypart.serializeToStream(serializedData2);
                                        byteArray = serializedData2.toByteArray();
                                        bArr5 = bArr7;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        serializedData = serializedData2;
                                        bArr4 = null;
                                    }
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
                                                        bArr5[i5] = bArr10;
                                                        if (byteArray != null) {
                                                            Arrays.fill(byteArray, (byte) 0);
                                                        }
                                                        serializedData.cleanup();
                                                        Long[] lArr = new Long[3];
                                                        lArr[0] = valueOf;
                                                        lArr[c2] = l3;
                                                        lArr[c] = l2;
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
                                                        bArr7 = bArr5;
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        bArr4 = byteArray;
                                                        l = valueOf;
                                                        if (bArr4 != null) {
                                                            Arrays.fill(bArr4, (byte) 0);
                                                        }
                                                        serializedData.cleanup();
                                                        Long[] lArr2 = new Long[3];
                                                        lArr2[0] = l;
                                                        lArr2[c2] = l3;
                                                        lArr2[c] = l2;
                                                        for (i = 0; i < 3; i++) {
                                                            Long l5 = lArr2[i];
                                                            if (l5 != null) {
                                                                try {
                                                                    ConferenceCall.key_destroy(l5.longValue());
                                                                } catch (Exception unused2) {
                                                                }
                                                            }
                                                        }
                                                        throw th;
                                                    }
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    bArr4 = byteArray;
                                                    l = null;
                                                }
                                            } catch (Throwable th7) {
                                                th = th7;
                                                bArr4 = byteArray;
                                                l = null;
                                                l3 = null;
                                                if (bArr4 != null) {
                                                }
                                                serializedData.cleanup();
                                                Long[] lArr22 = new Long[3];
                                                lArr22[0] = l;
                                                lArr22[c2] = l3;
                                                lArr22[c] = l2;
                                                while (i < 3) {
                                                }
                                                throw th;
                                            }
                                        } catch (Throwable th8) {
                                            th = th8;
                                            serializedData = serializedData2;
                                        }
                                    } catch (Throwable th9) {
                                        th = th9;
                                        serializedData = serializedData2;
                                        bArr4 = byteArray;
                                        l = null;
                                        l2 = null;
                                        l3 = null;
                                        if (bArr4 != null) {
                                        }
                                        serializedData.cleanup();
                                        Long[] lArr222 = new Long[3];
                                        lArr222[0] = l;
                                        lArr222[c2] = l3;
                                        lArr222[c] = l2;
                                        while (i < 3) {
                                        }
                                        throw th;
                                    }
                                }
                                byte[][] bArr11 = bArr7;
                                byte b = 0;
                                Arrays.fill(d, (byte) 0);
                                Arrays.fill(bArr2, (byte) 0);
                                int length2 = bArr3.length;
                                int i8 = 0;
                                while (i8 < length2) {
                                    Arrays.fill(bArr3[i8], b);
                                    i8++;
                                    b = 0;
                                }
                                for (int i9 = 0; i9 < size; i9++) {
                                    if (bArr11[i9] == null) {
                                        c.o("part " + i9 + " is null");
                                        ww1Var.a("PART_" + i9 + "_NULL");
                                        return;
                                    }
                                }
                                TLMethod_wallet_enableBackup tLMethod_wallet_enableBackup = new TLMethod_wallet_enableBackup();
                                tLMethod_wallet_enableBackup.parts = new ArrayList<>(Arrays.asList(bArr11));
                                tLMethod_wallet_enableBackup.new_public_key = bArr6;
                                cVar2.k0(ye5Var, false, new o((Object) cVar2, (Object) ww1Var, (Object) tLMethod_wallet_enableBackup, (byte) 17));
                                return;
                            } catch (Exception e4) {
                                e = e4;
                                bArr = d;
                                try {
                                    c.p("enable backup", e);
                                    ww1Var.a(e.getMessage() == null ? str2 : e.getMessage());
                                    byte b2 = 0;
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
                                            Arrays.fill(bArr3[i10], b2);
                                            i10++;
                                            b2 = 0;
                                        }
                                        return;
                                    }
                                    return;
                                } catch (Throwable th10) {
                                    th = th10;
                                    byte b3 = 0;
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
                            bArr = d;
                            byte b32 = 0;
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
                                    Arrays.fill(bArr3[i11], b32);
                                    i11++;
                                    b32 = 0;
                                }
                            }
                            throw th;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        str2 = "NULL_ERROR";
                        bArr = d;
                        bArr3 = null;
                        c.p("enable backup", e);
                        ww1Var.a(e.getMessage() == null ? str2 : e.getMessage());
                        byte b22 = 0;
                        if (bArr != null) {
                        }
                        if (bArr2 != null) {
                        }
                        if (bArr3 != null) {
                        }
                    } catch (Throwable th12) {
                        th = th12;
                        bArr = d;
                        bArr3 = null;
                        byte b322 = 0;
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
                    bArr = d;
                    bArr2 = null;
                    bArr3 = null;
                    c.p("enable backup", e);
                    ww1Var.a(e.getMessage() == null ? str2 : e.getMessage());
                    byte b222 = 0;
                    if (bArr != null) {
                    }
                    if (bArr2 != null) {
                    }
                    if (bArr3 != null) {
                    }
                } catch (Throwable th13) {
                    th = th13;
                    bArr = d;
                    bArr2 = null;
                    bArr3 = null;
                    byte b3222 = 0;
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
                kyc kycVar = (kyc) this.b;
                kyc kycVar2 = (kyc) this.c;
                byte[] bArr12 = (byte[]) this.d;
                TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP = (TLRPC.InputCheckPasswordSRP) this.e;
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj;
                String str8 = (String) obj2;
                if (importedWalletProof == null) {
                    kycVar.a(str8 != null ? str8 : "NULL_ERROR");
                    kycVar2.a(null);
                    return;
                }
                TLMethod_wallet_replaceWallet tLMethod_wallet_replaceWallet = new TLMethod_wallet_replaceWallet();
                TL_wallet.inputWalletImported inputwalletimported = new TL_wallet.inputWalletImported();
                inputwalletimported.public_key = importedWalletProof.publicKey;
                inputwalletimported.anchor_public_key = bArr12;
                TL_wallet.walletOwnershipProof walletownershipproof = new TL_wallet.walletOwnershipProof();
                inputwalletimported.proof = walletownershipproof;
                walletownershipproof.signature = importedWalletProof.signature;
                walletownershipproof.timestamp = importedWalletProof.timestamp;
                tLMethod_wallet_replaceWallet.wallet = inputwalletimported;
                tLMethod_wallet_replaceWallet.password = inputCheckPasswordSRP;
                kycVar2.a(tLMethod_wallet_replaceWallet);
                return;
            case 6:
                qe5 qe5Var = (qe5) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                String str9 = (String) this.d;
                dyc dycVar = (dyc) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str10 = (String) obj2;
                if (wallettransaction != null) {
                    wallettransaction.nft = nftitem;
                    wallettransaction.comment = str9;
                    wallettransaction.date = ConnectionsManager.getInstance(qe5Var.h.a).getCurrentTime();
                }
                if (qe5Var.a) {
                    return;
                }
                dycVar.a(wallettransaction, str10);
                return;
            case 7:
                b bVar = (b) this.b;
                String str11 = (String) this.d;
                String str12 = (String) this.c;
                String str13 = (String) this.e;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                bVar.getClass();
                if (walletuseraddress == null || walletuseraddress.user_id == 0 || pq7.v1(bVar.n.a).a2(Long.valueOf(walletuseraddress.user_id)) == null) {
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
                fh5 fh5Var = (fh5) this.b;
                bh5 bh5Var = (bh5) this.c;
                ye5 ye5Var2 = (ye5) this.d;
                je5 je5Var = (je5) this.e;
                String str14 = (String) obj;
                String str15 = (String) obj2;
                if (str14 != null) {
                    try {
                        if (fh5Var.A(bh5Var) && !fh5Var.i(bh5Var)) {
                            fh5Var.y(bh5Var, ye5Var2, new JSONObject().put("internalBoc", str14), -1, null, je5Var);
                            return;
                        }
                    } catch (JSONException e7) {
                        fh5Var.y(bh5Var, ye5Var2, null, 0, fh5.h("sign message response", e7), je5Var);
                        return;
                    }
                }
                if (str15 == null) {
                    str15 = "Request expired or wallet changed";
                }
                fh5Var.y(bh5Var, ye5Var2, null, 0, str15, je5Var);
                return;
            case 9:
                fh5 fh5Var2 = (fh5) this.b;
                bh5 bh5Var2 = (bh5) this.c;
                ye5 ye5Var3 = (ye5) this.d;
                kyc kycVar3 = (kyc) this.e;
                TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer = (TLMethod_wallet_sendTransfer) obj;
                String str16 = (String) obj2;
                if (tLMethod_wallet_sendTransfer != null && str16 == null && fh5Var2.A(bh5Var2) && !fh5Var2.i(bh5Var2)) {
                    Utilities.e.b(new p75((Object) fh5Var2, (Object) tLMethod_wallet_sendTransfer, (Object) bh5Var2, (Object) kycVar3, (Object) ye5Var3, (byte) 4));
                    return;
                }
                if (str16 == null) {
                    str16 = "Transfer unavailable or request expired";
                }
                fh5Var2.y(bh5Var2, ye5Var3, null, 0, str16, kycVar3);
                return;
            case 10:
                je5 je5Var2 = (je5) this.b;
                ye5 ye5Var4 = (ye5) this.c;
                bh5 bh5Var3 = (bh5) this.d;
                xg5 xg5Var = (xg5) this.e;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (tonconnectchallenge == null || tL_error4 != null) {
                    je5Var2.a(fh5.z(tL_error4, "registerKey"));
                    return;
                } else {
                    Utilities.e.b(new p75((Object) ye5Var4, (Object) bh5Var3, (Object) tonconnectchallenge, (Object) je5Var2, (Object) xg5Var, (byte) 3));
                    return;
                }
            case 11:
                x57 x57Var = (x57) this.b;
                v57 v57Var = (v57) this.c;
                w57 w57Var = (w57) this.d;
                kyc kycVar4 = (kyc) this.e;
                TLRPC.messages_FoundStickers messages_foundstickers = (TLRPC.messages_FoundStickers) obj;
                x57Var.V1.remove(v57Var);
                if (w57Var == null) {
                    w57Var = new w57();
                }
                ArrayList arrayList2 = w57Var.a;
                if (messages_foundstickers instanceof TLRPC.TL_messages_foundStickers) {
                    TLRPC.TL_messages_foundStickers tL_messages_foundStickers = (TLRPC.TL_messages_foundStickers) messages_foundstickers;
                    arrayList2.addAll(tL_messages_foundStickers.stickers);
                    w57Var.b = (tL_messages_foundStickers.flags & 1) != 0 ? Integer.valueOf(tL_messages_foundStickers.next_offset) : null;
                }
                x57Var.W1.put(v57Var, w57Var);
                kycVar4.a(arrayList2);
                return;
            case 12:
                x57 x57Var2 = (x57) this.b;
                String str17 = (String) this.d;
                kyc kycVar5 = (kyc) this.c;
                TLRPC.InputStickerSet inputStickerSet = (TLRPC.InputStickerSet) this.e;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj2;
                x57Var2.M0.remove(str17);
                if (kycVar5 != null) {
                    kycVar5.a(tL_messages_stickerSet);
                }
                if (tL_messages_stickerSet != null) {
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        x57Var2.M.k(stickerSet.id, tL_messages_stickerSet);
                        x57Var2.R.put(tL_messages_stickerSet.set.short_name.toLowerCase(), tL_messages_stickerSet);
                        if (inputStickerSet instanceof TLRPC.TL_inputStickerSetEmojiDefaultStatuses) {
                            x57Var2.S = tL_messages_stickerSet;
                            x57Var2.T = tL_messages_stickerSet;
                        }
                    }
                    x57Var2.Z1(tL_messages_stickerSet);
                    x57Var2.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet.set.id), tL_messages_stickerSet);
                    return;
                }
                return;
            case 13:
                r18 r18Var = (r18) this.b;
                String str18 = (String) this.d;
                vn7 vn7Var = (vn7) this.c;
                Activity activity = (Activity) this.e;
                Boolean bool = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool.booleanValue()) {
                        r18Var.a().m(str18, true);
                    }
                    vn7Var.run();
                    m31.o(activity, str18, false, null);
                    return;
                }
                return;
            case 14:
                ef efVar = (ef) this.b;
                cg5 cg5Var = (cg5) this.c;
                String str19 = (String) this.d;
                h8c h8cVar2 = (h8c) this.e;
                efVar.dismiss();
                if (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue) {
                    cg5Var.run();
                    return;
                }
                i01 i01Var = t68.a;
                if (i01Var != null) {
                    i01Var.dismiss();
                    t68.a = null;
                }
                t68.a().I(R.raw.error, xo6.M0(2131753083, null), TextUtils.isEmpty(str19) ? xo6.M0(2131753084, null) : cn.P2(l8c.u0(l8c.pj, h8cVar2), xo6.a0(null, null, 2131753085, str19))).j();
                return;
            case 15:
                meb mebVar = (meb) this.b;
                dyc dycVar2 = (dyc) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                Runnable runnable2 = (Runnable) this.e;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (updates2 == null) {
                    if (tL_error5 != null) {
                        if ("STARGIFT_CRAFT_UNAVAILABLE".equalsIgnoreCase(tL_error5.text)) {
                            alertDialog$Builder = new AlertDialog$Builder(0, new cb3(), mebVar.getContext());
                            alertDialog$Builder.a.V = xo6.M0(2131749619, null);
                            alertDialog$Builder.a.X = cn.W2(xo6.M0(2131749621, null));
                        } else {
                            String str20 = tL_error5.text;
                            if (str20 == null || !str20.startsWith("STARGIFT_CRAFT_TOO_EARLY_")) {
                                mebVar.j().g0(tL_error5, false);
                                runnable2.run();
                                return;
                            } else {
                                long parseLong = Long.parseLong(tL_error5.text.substring(25)) + ConnectionsManager.getInstance(mebVar.a).getCurrentTime();
                                alertDialog$Builder = new AlertDialog$Builder(0, new cb3(), mebVar.getContext());
                                alertDialog$Builder.a.V = xo6.M0(2131749619, null);
                                alertDialog$Builder.a.X = cn.W2(xo6.a0(null, null, 2131749620, xo6.x(parseLong, true)));
                            }
                        }
                        y50.v(null, 2131747393, alertDialog$Builder, null);
                        runnable2.run();
                        return;
                    }
                    return;
                }
                ArrayList y0 = pq7.y0(updates2, TL_update.TL_updateNewMessage.class);
                int size3 = y0.size();
                int i13 = 0;
                while (true) {
                    if (i13 < size3) {
                        Object obj4 = y0.get(i13);
                        i13++;
                        TLRPC.Message message = ((TL_update.TL_updateNewMessage) obj4).message;
                        if (message != null && (message.action instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                            fi7Var = new fi7(mebVar.a, message, false, false);
                        }
                    } else {
                        fi7Var = null;
                    }
                }
                pq7.v1(mebVar.a).d4(updates2, false);
                if (fi7Var != null) {
                    TL_stars.StarGift starGift = ((TLRPC.TL_messageActionStarGiftUnique) fi7Var.k.action).gift;
                    dycVar2.a(starGift, new bbb(mebVar, fi7Var, arrayList3, starGift, (byte) 2));
                    return;
                }
                dycVar2.a(null, null);
                ygb.v(mebVar.a, false).L();
                pgb D = ygb.v(mebVar.a, false).D(hwc.h(mebVar.a).e(), false);
                if (D != null) {
                    D.m(arrayList3, null);
                    return;
                }
                return;
            case 16:
                meb mebVar2 = (meb) this.b;
                l31 l31Var = (l31) this.c;
                g85 g85Var = (g85) this.d;
                ubb ubbVar = (ubb) this.e;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (stargiftdepositpayload != null) {
                    ubbVar.a(stargiftdepositpayload);
                    return;
                } else {
                    l31Var.b();
                    (g85Var != null ? new d61(g85Var.c, mebVar2.K0) : mebVar2.j()).g0(tL_error6, false);
                    return;
                }
            case 17:
                boolean[] zArr = (boolean[]) this.b;
                oz7[] oz7VarArr = (oz7[]) this.c;
                h8c h8cVar3 = (h8c) this.d;
                e9b e9bVar = (e9b) this.e;
                String str21 = (String) obj;
                String str22 = (String) obj2;
                zArr[0] = false;
                if (str22 != null) {
                    new d61(oz7VarArr[0].H, h8cVar3).f0(str22, false);
                    return;
                }
                e9bVar.setPadding(cn.M(19.0f), cn.M(9.0f), cn.M(15.0f), cn.M(8.0f));
                SpannableString spannableString = new SpannableString(str21);
                c7c c7cVar = new c7c();
                c7cVar.a |= 256;
                spannableString.setSpan(new d7c(c7cVar, 0), 0, spannableString.length(), 33);
                e9bVar.setText(spannableString);
                e9bVar.setTextIsSelectable(true);
                e9bVar.setOnClickListener(null);
                e9bVar.setStateListAnimator(null);
                if (e9bVar.d || e9bVar.f) {
                    return;
                }
                e9bVar.e = true;
                if (e9bVar.getLayout() == null || e9bVar.isLayoutRequested()) {
                    return;
                }
                e9bVar.c((e9bVar.getWidth() / 2.0f) - e9bVar.getPaddingLeft(), ((e9bVar.getHeight() / 2.0f) - e9bVar.getPaddingTop()) + e9bVar.getScrollY());
                return;
            default:
                ((cid) this.b).o0((c) this.c, (TLRPC.User) this.e, (String) this.d, (TL_wallet.walletTransaction) obj, (String) obj2);
                return;
        }
    }

    public /* synthetic */ jx0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ jx0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = str;
        this.c = obj2;
        this.e = obj3;
    }
}
