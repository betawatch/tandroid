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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ix0 implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ix0(tgd tgdVar, c cVar, TLRPC.User user, String str) {
        this.a = (byte) 18;
        this.b = tgdVar;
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
    @Override // vwc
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
        qh7 qh7Var;
        str = "NULL_ERROR";
        int i2 = 0;
        switch (this.a) {
            case 0:
                ly0 ly0Var = (ly0) this.b;
                iy0 iy0Var = (iy0) this.c;
                String str5 = (String) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (updates == null) {
                    z6c z6cVar = ly0Var.e;
                    if (tL_error != null) {
                        new b61(ly0Var, z6cVar).g0(tL_error, false);
                        ly0Var.u(iy0Var, "requested_chat_failed", ly0.x(str5, "req_id"));
                        return;
                    } else {
                        new b61(ly0Var, z6cVar).f0("UNKNOWN_BUTTON", false);
                        ly0Var.u(iy0Var, "requested_chat_failed", ly0.x(str5, "req_id"));
                        return;
                    }
                }
                cq7.w1(ly0Var.Q).e4(updates, false);
                ly0Var.u(iy0Var, "requested_chat_sent", ly0.x(str5, "req_id"));
                long j = ly0Var.b0.id;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                mx0 mx0Var = new mx0(ly0Var, bundle, user, j);
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(mx0Var);
                }
                ox0 ox0Var = ly0Var.c;
                if (ox0Var != null) {
                    ox0Var.b();
                    return;
                }
                return;
            case 1:
                k55 k55Var = (k55) this.b;
                a10 a10Var = (a10) this.c;
                h55 h55Var = (h55) this.d;
                TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = (TLMethod_payments_getPaymentForm) this.e;
                TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    a10Var.a(Boolean.FALSE, tL_error2.text);
                    h55Var.f = false;
                    return;
                } else if (!(paymentForm instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    a10Var.a(Boolean.FALSE, "NO_PAYMENT_FORM");
                    h55Var.f = false;
                    return;
                } else {
                    TLMethod_payments_sendStarsForm tLMethod_payments_sendStarsForm = new TLMethod_payments_sendStarsForm();
                    tLMethod_payments_sendStarsForm.form_id = ((TLRPC.TL_payments_paymentFormStarGift) paymentForm).form_id;
                    tLMethod_payments_sendStarsForm.invoice = tLMethod_payments_getPaymentForm.invoice;
                    k55Var.getConnectionsManager().sendRequestTyped(tLMethod_payments_sendStarsForm, new oc((byte) 0), new o((Object) k55Var, (Object) h55Var, (Object) a10Var, (byte) 10));
                    return;
                }
            case 2:
                c cVar = (c) this.b;
                ne5 ne5Var = (ne5) this.c;
                String str6 = (String) this.d;
                Runnable runnable = (Runnable) this.e;
                TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                if (apiresponse != null) {
                    try {
                        ne5Var.b = Long.parseLong(new JSONObject(apiresponse.response.data).getString("balance"));
                        if (cVar.R.get(str6) == ne5Var) {
                            cVar.F0(ne5Var);
                            cVar.Z();
                        }
                    } catch (Exception e) {
                        c.p("failed to get balance of " + str6, e);
                    }
                }
                runnable.run();
                return;
            case 3:
                ((c) this.b).k0((ue5) this.c, true, new ix0(this.d, obj2, this.e, obj, (byte) 5));
                return;
            case 4:
                c cVar2 = (c) this.b;
                uw1 uw1Var = (uw1) this.c;
                ue5 ue5Var = (ue5) this.d;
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
                    uw1Var.a(str);
                    return;
                }
                int size = vector.objects.size();
                if (size != 3) {
                    c.o("enable backup: expected three backup holders");
                    uw1Var.a("INVALID_BACKUP_HOLDERS_COUNT");
                    return;
                }
                byte[][] bArr7 = new byte[size][];
                try {
                    d = ue5Var.d();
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
                                if (e41.a) {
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
                                        uw1Var.a("PART_" + i9 + "_NULL");
                                        return;
                                    }
                                }
                                TLMethod_wallet_enableBackup tLMethod_wallet_enableBackup = new TLMethod_wallet_enableBackup();
                                tLMethod_wallet_enableBackup.parts = new ArrayList<>(Arrays.asList(bArr11));
                                tLMethod_wallet_enableBackup.new_public_key = bArr6;
                                cVar2.k0(ue5Var, false, new o((Object) cVar2, (Object) uw1Var, (Object) tLMethod_wallet_enableBackup, (byte) 17));
                                return;
                            } catch (Exception e4) {
                                e = e4;
                                bArr = d;
                                try {
                                    c.p("enable backup", e);
                                    uw1Var.a(e.getMessage() == null ? str2 : e.getMessage());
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
                        uw1Var.a(e.getMessage() == null ? str2 : e.getMessage());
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
                    uw1Var.a(e.getMessage() == null ? str2 : e.getMessage());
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
                cxc cxcVar = (cxc) this.b;
                cxc cxcVar2 = (cxc) this.c;
                byte[] bArr12 = (byte[]) this.d;
                TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP = (TLRPC.InputCheckPasswordSRP) this.e;
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj;
                String str8 = (String) obj2;
                if (importedWalletProof == null) {
                    cxcVar.a(str8 != null ? str8 : "NULL_ERROR");
                    cxcVar2.a(null);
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
                cxcVar2.a(tLMethod_wallet_replaceWallet);
                return;
            case 6:
                me5 me5Var = (me5) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                String str9 = (String) this.d;
                vwc vwcVar = (vwc) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str10 = (String) obj2;
                if (wallettransaction != null) {
                    wallettransaction.nft = nftitem;
                    wallettransaction.comment = str9;
                    wallettransaction.date = ConnectionsManager.getInstance(me5Var.h.a).getCurrentTime();
                }
                if (me5Var.a) {
                    return;
                }
                vwcVar.a(wallettransaction, str10);
                return;
            case 7:
                b bVar = (b) this.b;
                String str11 = (String) this.d;
                String str12 = (String) this.c;
                String str13 = (String) this.e;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                bVar.getClass();
                if (walletuseraddress == null || walletuseraddress.user_id == 0 || cq7.w1(bVar.n.a).b2(Long.valueOf(walletuseraddress.user_id)) == null) {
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
                bh5 bh5Var = (bh5) this.b;
                xg5 xg5Var = (xg5) this.c;
                ue5 ue5Var2 = (ue5) this.d;
                fe5 fe5Var = (fe5) this.e;
                String str14 = (String) obj;
                String str15 = (String) obj2;
                if (str14 != null) {
                    try {
                        if (bh5Var.A(xg5Var) && !bh5Var.i(xg5Var)) {
                            bh5Var.y(xg5Var, ue5Var2, new JSONObject().put("internalBoc", str14), -1, null, fe5Var);
                            return;
                        }
                    } catch (JSONException e7) {
                        bh5Var.y(xg5Var, ue5Var2, null, 0, bh5.h("sign message response", e7), fe5Var);
                        return;
                    }
                }
                if (str15 == null) {
                    str15 = "Request expired or wallet changed";
                }
                bh5Var.y(xg5Var, ue5Var2, null, 0, str15, fe5Var);
                return;
            case 9:
                bh5 bh5Var2 = (bh5) this.b;
                xg5 xg5Var2 = (xg5) this.c;
                ue5 ue5Var3 = (ue5) this.d;
                cxc cxcVar3 = (cxc) this.e;
                TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer = (TLMethod_wallet_sendTransfer) obj;
                String str16 = (String) obj2;
                if (tLMethod_wallet_sendTransfer != null && str16 == null && bh5Var2.A(xg5Var2) && !bh5Var2.i(xg5Var2)) {
                    Utilities.e.b(new m75((Object) bh5Var2, (Object) tLMethod_wallet_sendTransfer, (Object) xg5Var2, (Object) cxcVar3, (Object) ue5Var3, (byte) 4));
                    return;
                }
                if (str16 == null) {
                    str16 = "Transfer unavailable or request expired";
                }
                bh5Var2.y(xg5Var2, ue5Var3, null, 0, str16, cxcVar3);
                return;
            case 10:
                fe5 fe5Var2 = (fe5) this.b;
                ue5 ue5Var4 = (ue5) this.c;
                xg5 xg5Var3 = (xg5) this.d;
                tg5 tg5Var = (tg5) this.e;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (tonconnectchallenge == null || tL_error4 != null) {
                    fe5Var2.a(bh5.z(tL_error4, "registerKey"));
                    return;
                } else {
                    Utilities.e.b(new m75((Object) ue5Var4, (Object) xg5Var3, (Object) tonconnectchallenge, (Object) fe5Var2, (Object) tg5Var, (byte) 3));
                    return;
                }
            case 11:
                i57 i57Var = (i57) this.b;
                g57 g57Var = (g57) this.c;
                h57 h57Var = (h57) this.d;
                cxc cxcVar4 = (cxc) this.e;
                TLRPC.messages_FoundStickers messages_foundstickers = (TLRPC.messages_FoundStickers) obj;
                i57Var.V1.remove(g57Var);
                if (h57Var == null) {
                    h57Var = new h57();
                }
                ArrayList arrayList2 = h57Var.a;
                if (messages_foundstickers instanceof TLRPC.TL_messages_foundStickers) {
                    TLRPC.TL_messages_foundStickers tL_messages_foundStickers = (TLRPC.TL_messages_foundStickers) messages_foundstickers;
                    arrayList2.addAll(tL_messages_foundStickers.stickers);
                    h57Var.b = (tL_messages_foundStickers.flags & 1) != 0 ? Integer.valueOf(tL_messages_foundStickers.next_offset) : null;
                }
                i57Var.W1.put(g57Var, h57Var);
                cxcVar4.a(arrayList2);
                return;
            case 12:
                i57 i57Var2 = (i57) this.b;
                String str17 = (String) this.d;
                cxc cxcVar5 = (cxc) this.c;
                TLRPC.InputStickerSet inputStickerSet = (TLRPC.InputStickerSet) this.e;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj2;
                i57Var2.M0.remove(str17);
                if (cxcVar5 != null) {
                    cxcVar5.a(tL_messages_stickerSet);
                }
                if (tL_messages_stickerSet != null) {
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        i57Var2.M.k(stickerSet.id, tL_messages_stickerSet);
                        i57Var2.R.put(tL_messages_stickerSet.set.short_name.toLowerCase(), tL_messages_stickerSet);
                        if (inputStickerSet instanceof TLRPC.TL_inputStickerSetEmojiDefaultStatuses) {
                            i57Var2.S = tL_messages_stickerSet;
                            i57Var2.T = tL_messages_stickerSet;
                        }
                    }
                    i57Var2.Z1(tL_messages_stickerSet);
                    i57Var2.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet.set.id), tL_messages_stickerSet);
                    return;
                }
                return;
            case 13:
                d18 d18Var = (d18) this.b;
                String str18 = (String) this.d;
                gn7 gn7Var = (gn7) this.c;
                Activity activity = (Activity) this.e;
                Boolean bool = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool.booleanValue()) {
                        d18Var.a().m(str18, true);
                    }
                    gn7Var.run();
                    k31.o(activity, str18, false, null);
                    return;
                }
                return;
            case 14:
                ef efVar = (ef) this.b;
                yf5 yf5Var = (yf5) this.c;
                String str19 = (String) this.d;
                z6c z6cVar2 = (z6c) this.e;
                efVar.dismiss();
                if (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue) {
                    yf5Var.run();
                    return;
                }
                h01 h01Var = f68.a;
                if (h01Var != null) {
                    h01Var.dismiss();
                    f68.a = null;
                }
                f68.a().I(R.raw.error, uo6.M0(2131753083, null), TextUtils.isEmpty(str19) ? uo6.M0(2131753084, null) : cn.P2(d7c.u0(d7c.pj, z6cVar2), uo6.a0(null, null, 2131753085, str19))).j();
                return;
            case 15:
                ndb ndbVar = (ndb) this.b;
                vwc vwcVar2 = (vwc) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                Runnable runnable2 = (Runnable) this.e;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (updates2 == null) {
                    if (tL_error5 != null) {
                        if ("STARGIFT_CRAFT_UNAVAILABLE".equalsIgnoreCase(tL_error5.text)) {
                            alertDialog$Builder = new AlertDialog$Builder(0, new ab3(), ndbVar.getContext());
                            alertDialog$Builder.a.V = uo6.M0(2131749618, null);
                            alertDialog$Builder.a.X = cn.W2(uo6.M0(2131749620, null));
                        } else {
                            String str20 = tL_error5.text;
                            if (str20 == null || !str20.startsWith("STARGIFT_CRAFT_TOO_EARLY_")) {
                                ndbVar.j().g0(tL_error5, false);
                                runnable2.run();
                                return;
                            } else {
                                long parseLong = Long.parseLong(tL_error5.text.substring(25)) + ConnectionsManager.getInstance(ndbVar.a).getCurrentTime();
                                alertDialog$Builder = new AlertDialog$Builder(0, new ab3(), ndbVar.getContext());
                                alertDialog$Builder.a.V = uo6.M0(2131749618, null);
                                alertDialog$Builder.a.X = cn.W2(uo6.a0(null, null, 2131749619, uo6.x(parseLong, true)));
                            }
                        }
                        y50.v(null, 2131747396, alertDialog$Builder, null);
                        runnable2.run();
                        return;
                    }
                    return;
                }
                ArrayList z0 = cq7.z0(updates2, TL_update.TL_updateNewMessage.class);
                int size3 = z0.size();
                int i13 = 0;
                while (true) {
                    if (i13 < size3) {
                        Object obj4 = z0.get(i13);
                        i13++;
                        TLRPC.Message message = ((TL_update.TL_updateNewMessage) obj4).message;
                        if (message != null && (message.action instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                            qh7Var = new qh7(ndbVar.a, message, false, false);
                        }
                    } else {
                        qh7Var = null;
                    }
                }
                cq7.w1(ndbVar.a).e4(updates2, false);
                if (qh7Var != null) {
                    TL_stars.StarGift starGift = ((TLRPC.TL_messageActionStarGiftUnique) qh7Var.k.action).gift;
                    vwcVar2.a(starGift, new bab(ndbVar, qh7Var, arrayList3, starGift, (byte) 2));
                    return;
                }
                vwcVar2.a(null, null);
                zfb.v(ndbVar.a, false).L();
                qfb D = zfb.v(ndbVar.a, false).D(yuc.h(ndbVar.a).e(), false);
                if (D != null) {
                    D.m(arrayList3, null);
                    return;
                }
                return;
            case 16:
                ndb ndbVar2 = (ndb) this.b;
                j31 j31Var = (j31) this.c;
                e85 e85Var = (e85) this.d;
                vab vabVar = (vab) this.e;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (stargiftdepositpayload != null) {
                    vabVar.a(stargiftdepositpayload);
                    return;
                } else {
                    j31Var.b();
                    (e85Var != null ? new b61(e85Var.c, ndbVar2.K0) : ndbVar2.j()).g0(tL_error6, false);
                    return;
                }
            case 17:
                boolean[] zArr = (boolean[]) this.b;
                az7[] az7VarArr = (az7[]) this.c;
                z6c z6cVar3 = (z6c) this.d;
                f8b f8bVar = (f8b) this.e;
                String str21 = (String) obj;
                String str22 = (String) obj2;
                zArr[0] = false;
                if (str22 != null) {
                    new b61(az7VarArr[0].H, z6cVar3).f0(str22, false);
                    return;
                }
                f8bVar.setPadding(cn.M(19.0f), cn.M(9.0f), cn.M(15.0f), cn.M(8.0f));
                SpannableString spannableString = new SpannableString(str21);
                v5c v5cVar = new v5c();
                v5cVar.a |= 256;
                spannableString.setSpan(new w5c(v5cVar, 0), 0, spannableString.length(), 33);
                f8bVar.setText(spannableString);
                f8bVar.setTextIsSelectable(true);
                f8bVar.setOnClickListener(null);
                f8bVar.setStateListAnimator(null);
                if (f8bVar.d || f8bVar.f) {
                    return;
                }
                f8bVar.e = true;
                if (f8bVar.getLayout() == null || f8bVar.isLayoutRequested()) {
                    return;
                }
                f8bVar.c((f8bVar.getWidth() / 2.0f) - f8bVar.getPaddingLeft(), ((f8bVar.getHeight() / 2.0f) - f8bVar.getPaddingTop()) + f8bVar.getScrollY());
                return;
            default:
                ((tgd) this.b).o0((c) this.c, (TLRPC.User) this.e, (String) this.d, (TL_wallet.walletTransaction) obj, (String) obj2);
                return;
        }
    }

    public /* synthetic */ ix0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ ix0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = str;
        this.c = obj2;
        this.e = obj3;
    }
}
