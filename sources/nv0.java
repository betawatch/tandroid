// default package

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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nv0 implements kfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ nv0(rxc rxcVar, c cVar, TLRPC.User user, String str) {
        this.a = (byte) 17;
        this.b = rxcVar;
        this.c = cVar;
        this.e = user;
        this.d = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:278:0x065e  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0673 A[Catch: Exception -> 0x0688, all -> 0x06f6, TRY_LEAVE, TryCatch #16 {all -> 0x06f6, blocks: (B:216:0x055c, B:219:0x0560, B:233:0x05ab, B:234:0x05ae, B:239:0x05a0, B:242:0x05b8, B:260:0x0610, B:261:0x0613, B:263:0x0624, B:266:0x0628, B:279:0x065f, B:280:0x0662, B:282:0x0673, B:285:0x0677, B:292:0x0681), top: B:215:0x055c }] */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0723  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0730  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0735  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x073a  */
    /* JADX WARN: Removed duplicated region for block: B:348:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0726 A[Catch: all -> 0x0748, TryCatch #7 {all -> 0x0748, blocks: (B:333:0x0718, B:336:0x072a, B:350:0x0726), top: B:332:0x0718 }] */
    /* JADX WARN: Removed duplicated region for block: B:354:0x074c  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0751  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0756  */
    @Override // kfc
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
        s67 s67Var;
        str = "NULL_ERROR";
        int i2 = 0;
        switch (this.a) {
            case 0:
                qw0 qw0Var = (qw0) this.b;
                ow0 ow0Var = (ow0) this.c;
                String str5 = (String) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (updates == null) {
                    wqb wqbVar = qw0Var.e;
                    if (tL_error != null) {
                        new d41(qw0Var, wqbVar).g0(tL_error, false);
                        qw0Var.u(ow0Var, "requested_chat_failed", qw0.x(str5, "req_id"));
                        return;
                    } else {
                        new d41(qw0Var, wqbVar).f0("UNKNOWN_BUTTON", false);
                        qw0Var.u(ow0Var, "requested_chat_failed", qw0.x(str5, "req_id"));
                        return;
                    }
                }
                ye7.t1(qw0Var.N).Z3(updates, false);
                qw0Var.u(ow0Var, "requested_chat_sent", qw0.x(str5, "req_id"));
                long j = qw0Var.V.id;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                rv0 rv0Var = new rv0(qw0Var, bundle, user, j);
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(rv0Var);
                }
                uv0 uv0Var = qw0Var.c;
                if (uv0Var != null) {
                    uv0Var.b();
                    return;
                }
                return;
            case 1:
                gx4 gx4Var = (gx4) this.b;
                jz jzVar = (jz) this.c;
                dx4 dx4Var = (dx4) this.d;
                TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = (TLRPC.TL_payments_getPaymentForm) this.e;
                TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    jzVar.a(Boolean.FALSE, tL_error2.text);
                    dx4Var.f = false;
                    return;
                }
                byte b = 0;
                if (!(paymentForm instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    jzVar.a(Boolean.FALSE, "NO_PAYMENT_FORM");
                    dx4Var.f = false;
                    return;
                } else {
                    TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                    tL_payments_sendStarsForm.form_id = ((TLRPC.TL_payments_paymentFormStarGift) paymentForm).form_id;
                    tL_payments_sendStarsForm.invoice = tL_payments_getPaymentForm.invoice;
                    gx4Var.getConnectionsManager().sendRequestTyped(tL_payments_sendStarsForm, new lc(b), new p((Object) gx4Var, (Object) dx4Var, (Object) jzVar, (byte) 10));
                    return;
                }
            case 2:
                c cVar = (c) this.b;
                o45 o45Var = (o45) this.c;
                String str6 = (String) this.d;
                Runnable runnable = (Runnable) this.e;
                TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                if (apiresponse != null) {
                    try {
                        o45Var.b = Long.parseLong(new JSONObject(apiresponse.response.data).getString("balance"));
                        if (cVar.Q.get(str6) == o45Var) {
                            cVar.y0(o45Var);
                            cVar.T();
                        }
                    } catch (Exception e) {
                        c.n("failed to get balance of " + str6, e);
                    }
                }
                runnable.run();
                return;
            case 3:
                ((c) this.b).e0((v45) this.c, true, new nv0(this.d, obj2, this.e, obj, (byte) 5));
                return;
            case 4:
                c cVar2 = (c) this.b;
                ox1 ox1Var = (ox1) this.c;
                v45 v45Var = (v45) this.d;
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
                    ox1Var.a(str);
                    return;
                }
                int size = vector.objects.size();
                if (size != 3) {
                    c.m("enable backup: expected three backup holders");
                    ox1Var.a("INVALID_BACKUP_HOLDERS_COUNT");
                    return;
                }
                byte[][] bArr6 = new byte[size][];
                try {
                    c = v45Var.c();
                    try {
                        bArr2 = c.b0(c);
                    } catch (Exception e2) {
                        e = e2;
                        str2 = "NULL_ERROR";
                        bArr = c;
                        bArr2 = null;
                        bArr3 = null;
                        try {
                            c.n("enable backup", e);
                            ox1Var.a(e.getMessage() == null ? str2 : e.getMessage());
                            byte b2 = 0;
                            if (bArr != null) {
                            }
                            if (bArr2 != null) {
                            }
                            if (bArr3 != null) {
                            }
                        } catch (Throwable th) {
                            th = th;
                            byte b3 = 0;
                            if (bArr != null) {
                                Arrays.fill(bArr, (byte) 0);
                            }
                            if (bArr2 != null) {
                                Arrays.fill(bArr2, (byte) 0);
                            }
                            if (bArr3 != null) {
                                int length = bArr3.length;
                                int i3 = 0;
                                while (i3 < length) {
                                    Arrays.fill(bArr3[i3], b3);
                                    i3++;
                                    b3 = 0;
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bArr = c;
                        bArr2 = null;
                        bArr3 = null;
                        byte b32 = 0;
                        if (bArr != null) {
                        }
                        if (bArr2 != null) {
                        }
                        if (bArr3 != null) {
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                    str2 = "NULL_ERROR";
                    bArr = null;
                } catch (Throwable th3) {
                    th = th3;
                    bArr = null;
                }
                try {
                    bArr3 = c.q0(bArr2, new SecureRandom());
                    try {
                        try {
                        } catch (Exception e4) {
                            e = e4;
                            str2 = "NULL_ERROR";
                        }
                        try {
                            if (f21.a) {
                                c2 = 2;
                                byte[] bArr7 = new byte[op7.r3];
                                try {
                                    int length2 = bArr3.length;
                                    c3 = 1;
                                    int i4 = 0;
                                    while (i4 < length2) {
                                        byte[] bArr8 = bArr3[i4];
                                        String str7 = str;
                                        while (i2 < bArr8.length) {
                                            try {
                                                bArr7[i2] = (byte) (bArr7[i2] ^ bArr8[i2]);
                                                i2++;
                                            } catch (Throwable th4) {
                                                th = th4;
                                                Arrays.fill(bArr7, (byte) 0);
                                                throw th;
                                            }
                                        }
                                        i4++;
                                        str = str7;
                                        i2 = 0;
                                    }
                                    c.P("enable backup: diagnostics sharesReconstructPaddedMnemonic=" + Arrays.equals(bArr2, bArr7));
                                    Arrays.fill(bArr7, (byte) 0);
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                            } else {
                                c2 = 2;
                                c3 = 1;
                            }
                            int i5 = 0;
                            while (i5 < size) {
                                TL_wallet.holderDc holderdc = (TL_wallet.holderDc) vector.objects.get(i5);
                                SerializedData serializedData2 = new SerializedData();
                                try {
                                    TL_wallet.mnemonic_decryptedKeyPart mnemonic_decryptedkeypart = new TL_wallet.mnemonic_decryptedKeyPart();
                                    mnemonic_decryptedkeypart.share = bArr3[i5];
                                    mnemonic_decryptedkeypart.serializeToStream(serializedData2);
                                    byte[] byteArray = serializedData2.toByteArray();
                                    byte[][] bArr9 = bArr6;
                                    try {
                                        long key_generate_temporary_private_key = ConferenceCall.key_generate_temporary_private_key();
                                        l2 = Long.valueOf(key_generate_temporary_private_key);
                                        int i6 = i5;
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
                                                        bArr9[i6] = bArr10;
                                                        if (byteArray != null) {
                                                            Arrays.fill(byteArray, (byte) 0);
                                                        }
                                                        serializedData.cleanup();
                                                        Long[] lArr = new Long[3];
                                                        lArr[0] = valueOf;
                                                        lArr[c3] = l3;
                                                        lArr[c2] = l2;
                                                        int i7 = 0;
                                                        for (int i8 = 3; i7 < i8; i8 = 3) {
                                                            Long l4 = lArr[i7];
                                                            if (l4 != null) {
                                                                try {
                                                                    ConferenceCall.key_destroy(l4.longValue());
                                                                } catch (Exception unused) {
                                                                }
                                                            }
                                                            i7++;
                                                        }
                                                        i5 = i6 + 1;
                                                        bArr6 = bArr9;
                                                    } catch (Throwable th6) {
                                                        th = th6;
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
                                                } catch (Throwable th7) {
                                                    th = th7;
                                                    bArr4 = byteArray;
                                                    l = null;
                                                }
                                            } catch (Throwable th8) {
                                                th = th8;
                                                bArr4 = byteArray;
                                                l = null;
                                                l3 = null;
                                                if (bArr4 != null) {
                                                    Arrays.fill(bArr4, (byte) 0);
                                                }
                                                serializedData.cleanup();
                                                Long[] lArr22 = new Long[3];
                                                lArr22[0] = l;
                                                lArr22[c3] = l3;
                                                lArr22[c2] = l2;
                                                for (i = 0; i < 3; i++) {
                                                    Long l5 = lArr22[i];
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
                                        }
                                    } catch (Throwable th10) {
                                        th = th10;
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
                                        lArr222[c3] = l3;
                                        lArr222[c2] = l2;
                                        while (i < 3) {
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th11) {
                                    th = th11;
                                    serializedData = serializedData2;
                                    bArr4 = null;
                                }
                            }
                            byte[][] bArr11 = bArr6;
                            byte b4 = 0;
                            Arrays.fill(c, (byte) 0);
                            Arrays.fill(bArr2, (byte) 0);
                            int length3 = bArr3.length;
                            int i9 = 0;
                            while (i9 < length3) {
                                Arrays.fill(bArr3[i9], b4);
                                i9++;
                                b4 = 0;
                            }
                            for (int i10 = 0; i10 < size; i10++) {
                                if (bArr11[i10] == null) {
                                    c.m("part " + i10 + " is null");
                                    ox1Var.a("PART_" + i10 + "_NULL");
                                    return;
                                }
                            }
                            TL_wallet.enableBackup enablebackup = new TL_wallet.enableBackup();
                            enablebackup.parts = new ArrayList<>(Arrays.asList(bArr11));
                            enablebackup.new_public_key = bArr5;
                            cVar2.e0(v45Var, false, new p((Object) cVar2, (Object) ox1Var, (Object) enablebackup, (byte) 17));
                            return;
                        } catch (Exception e5) {
                            e = e5;
                            bArr = c;
                            c.n("enable backup", e);
                            ox1Var.a(e.getMessage() == null ? str2 : e.getMessage());
                            byte b22 = 0;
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
                                    Arrays.fill(bArr3[i11], b22);
                                    i11++;
                                    b22 = 0;
                                }
                                return;
                            }
                            return;
                        }
                    } catch (Throwable th12) {
                        th = th12;
                        bArr = c;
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
                    bArr = c;
                    bArr3 = null;
                    c.n("enable backup", e);
                    ox1Var.a(e.getMessage() == null ? str2 : e.getMessage());
                    byte b222 = 0;
                    if (bArr != null) {
                    }
                    if (bArr2 != null) {
                    }
                    if (bArr3 != null) {
                    }
                } catch (Throwable th13) {
                    th = th13;
                    bArr = c;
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
                rfc rfcVar = (rfc) this.b;
                rfc rfcVar2 = (rfc) this.c;
                byte[] bArr12 = (byte[]) this.d;
                TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP = (TLRPC.InputCheckPasswordSRP) this.e;
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj;
                String str8 = (String) obj2;
                if (importedWalletProof == null) {
                    rfcVar.a(str8 != null ? str8 : "NULL_ERROR");
                    rfcVar2.a(null);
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
                rfcVar2.a(replacewallet);
                return;
            case 6:
                n45 n45Var = (n45) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                String str9 = (String) this.d;
                kfc kfcVar = (kfc) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str10 = (String) obj2;
                if (wallettransaction != null) {
                    wallettransaction.nft = nftitem;
                    wallettransaction.comment = str9;
                    wallettransaction.date = ConnectionsManager.getInstance(n45Var.h.a).getCurrentTime();
                }
                if (n45Var.a) {
                    return;
                }
                kfcVar.a(wallettransaction, str10);
                return;
            case 7:
                b bVar = (b) this.b;
                String str11 = (String) this.d;
                String str12 = (String) this.c;
                String str13 = (String) this.e;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                bVar.getClass();
                if (walletuseraddress == null || walletuseraddress.user_id == 0 || ye7.t1(bVar.m.a).Y1(Long.valueOf(walletuseraddress.user_id)) == null) {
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
                    bVar.k();
                    bVar.i();
                    return;
                }
                return;
            case 8:
                s65 s65Var = (s65) this.b;
                o65 o65Var = (o65) this.c;
                v45 v45Var2 = (v45) this.d;
                i45 i45Var = (i45) this.e;
                String str14 = (String) obj;
                String str15 = (String) obj2;
                if (str14 != null) {
                    try {
                        if (s65Var.A(o65Var) && !s65Var.i(o65Var)) {
                            s65Var.y(o65Var, v45Var2, new JSONObject().put("internalBoc", str14), -1, null, i45Var);
                            return;
                        }
                    } catch (JSONException e7) {
                        s65Var.y(o65Var, v45Var2, null, 0, s65.h("sign message response", e7), i45Var);
                        return;
                    }
                }
                if (str15 == null) {
                    str15 = "Request expired or wallet changed";
                }
                s65Var.y(o65Var, v45Var2, null, 0, str15, i45Var);
                return;
            case 9:
                s65 s65Var2 = (s65) this.b;
                o65 o65Var2 = (o65) this.c;
                v45 v45Var3 = (v45) this.d;
                rfc rfcVar3 = (rfc) this.e;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                String str16 = (String) obj2;
                if (sendtransfer != null && str16 == null && s65Var2.A(o65Var2) && !s65Var2.i(o65Var2)) {
                    Utilities.e.c(new my4((Object) s65Var2, (Object) sendtransfer, (Object) o65Var2, (Object) rfcVar3, (Object) v45Var3, (byte) 3));
                    return;
                }
                if (str16 == null) {
                    str16 = "Transfer unavailable or request expired";
                }
                s65Var2.y(o65Var2, v45Var3, null, 0, str16, rfcVar3);
                return;
            case 10:
                i45 i45Var2 = (i45) this.b;
                v45 v45Var4 = (v45) this.c;
                o65 o65Var3 = (o65) this.d;
                k65 k65Var = (k65) this.e;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (tonconnectchallenge == null || tL_error4 != null) {
                    i45Var2.a(s65.z(tL_error4, "registerKey"));
                    return;
                } else {
                    Utilities.e.c(new my4((Object) v45Var4, (Object) o65Var3, (Object) tonconnectchallenge, (Object) i45Var2, (Object) k65Var, (byte) 2));
                    return;
                }
            case 11:
                iu6 iu6Var = (iu6) this.b;
                gu6 gu6Var = (gu6) this.c;
                hu6 hu6Var = (hu6) this.d;
                rfc rfcVar4 = (rfc) this.e;
                TLRPC.messages_FoundStickers messages_foundstickers = (TLRPC.messages_FoundStickers) obj;
                iu6Var.S1.remove(gu6Var);
                if (hu6Var == null) {
                    hu6Var = new hu6();
                }
                ArrayList arrayList2 = hu6Var.a;
                if (messages_foundstickers instanceof TLRPC.TL_messages_foundStickers) {
                    TLRPC.TL_messages_foundStickers tL_messages_foundStickers = (TLRPC.TL_messages_foundStickers) messages_foundstickers;
                    arrayList2.addAll(tL_messages_foundStickers.stickers);
                    hu6Var.b = (tL_messages_foundStickers.flags & 1) != 0 ? Integer.valueOf(tL_messages_foundStickers.next_offset) : null;
                }
                iu6Var.T1.put(gu6Var, hu6Var);
                rfcVar4.a(arrayList2);
                return;
            case 12:
                iu6 iu6Var2 = (iu6) this.b;
                String str17 = (String) this.d;
                rfc rfcVar5 = (rfc) this.c;
                TLRPC.InputStickerSet inputStickerSet = (TLRPC.InputStickerSet) this.e;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj2;
                iu6Var2.J0.remove(str17);
                if (rfcVar5 != null) {
                    rfcVar5.a(tL_messages_stickerSet);
                }
                if (tL_messages_stickerSet != null) {
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        iu6Var2.J.k(stickerSet.id, tL_messages_stickerSet);
                        iu6Var2.O.put(tL_messages_stickerSet.set.short_name.toLowerCase(), tL_messages_stickerSet);
                        if (inputStickerSet instanceof TLRPC.TL_inputStickerSetEmojiDefaultStatuses) {
                            iu6Var2.P = tL_messages_stickerSet;
                            iu6Var2.Q = tL_messages_stickerSet;
                        }
                    }
                    iu6Var2.Y1(tL_messages_stickerSet);
                    iu6Var2.getNotificationCenter().k(65, Long.valueOf(tL_messages_stickerSet.set.id), tL_messages_stickerSet);
                    return;
                }
                return;
            case 13:
                ie ieVar = (ie) this.b;
                p55 p55Var = (p55) this.c;
                String str18 = (String) this.d;
                wqb wqbVar2 = (wqb) this.e;
                ieVar.dismiss();
                if (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue) {
                    p55Var.run();
                    return;
                }
                my0 my0Var = zs7.a;
                if (my0Var != null) {
                    my0Var.dismiss();
                    zs7.a = null;
                }
                zs7.a().I(R.raw.error, nd6.M0(2131753089, null), TextUtils.isEmpty(str18) ? nd6.M0(2131753090, null) : hm.L2(brb.v0(brb.xj, wqbVar2), nd6.a0(null, null, 2131753091, str18))).j();
                return;
            case 14:
                sxa sxaVar = (sxa) this.b;
                kfc kfcVar2 = (kfc) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                Runnable runnable2 = (Runnable) this.e;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (updates2 == null) {
                    if (tL_error5 != null) {
                        if ("STARGIFT_CRAFT_UNAVAILABLE".equalsIgnoreCase(tL_error5.text)) {
                            alertDialog$Builder = new AlertDialog$Builder(0, new f73(), sxaVar.getContext());
                            alertDialog$Builder.a.S = nd6.M0(2131749669, null);
                            alertDialog$Builder.a.U = hm.S2(nd6.M0(2131749671, null));
                        } else {
                            String str19 = tL_error5.text;
                            if (str19 == null || !str19.startsWith("STARGIFT_CRAFT_TOO_EARLY_")) {
                                sxaVar.j().g0(tL_error5, false);
                                runnable2.run();
                                return;
                            } else {
                                long parseLong = Long.parseLong(tL_error5.text.substring(25)) + ConnectionsManager.getInstance(sxaVar.a).getCurrentTime();
                                alertDialog$Builder = new AlertDialog$Builder(0, new f73(), sxaVar.getContext());
                                alertDialog$Builder.a.S = nd6.M0(2131749669, null);
                                alertDialog$Builder.a.U = hm.S2(nd6.a0(null, null, 2131749670, nd6.x(parseLong, true)));
                            }
                        }
                        b10.u(null, 2131747526, alertDialog$Builder, null);
                        runnable2.run();
                        return;
                    }
                    return;
                }
                ArrayList y0 = ye7.y0(updates2, TL_update.TL_updateNewMessage.class);
                int size3 = y0.size();
                int i13 = 0;
                while (true) {
                    if (i13 < size3) {
                        Object obj4 = y0.get(i13);
                        i13++;
                        TLRPC.Message message = ((TL_update.TL_updateNewMessage) obj4).message;
                        if (message != null && (message.action instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                            s67Var = new s67(sxaVar.a, message, false, false);
                        }
                    } else {
                        s67Var = null;
                    }
                }
                ye7.t1(sxaVar.a).Z3(updates2, false);
                if (s67Var != null) {
                    TL_stars.StarGift starGift = ((TLRPC.TL_messageActionStarGiftUnique) s67Var.k.action).gift;
                    kfcVar2.a(starGift, new as8((Object) sxaVar, (Object) s67Var, (Object) arrayList3, (Object) starGift, (byte) 28));
                    return;
                }
                kfcVar2.a(null, null);
                e0b.v(sxaVar.a, false).L();
                vza D = e0b.v(sxaVar.a, false).D(aec.h(sxaVar.a).e(), false);
                if (D != null) {
                    D.l(arrayList3, null);
                    return;
                }
                return;
            case 15:
                sxa sxaVar2 = (sxa) this.b;
                l11 l11Var = (l11) this.c;
                uy4 uy4Var = (uy4) this.d;
                cva cvaVar = (cva) this.e;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (stargiftdepositpayload != null) {
                    cvaVar.a(stargiftdepositpayload);
                    return;
                } else {
                    l11Var.b();
                    (uy4Var != null ? new d41(uy4Var.c, sxaVar2.J0) : sxaVar2.j()).g0(tL_error6, false);
                    return;
                }
            case 16:
                boolean[] zArr = (boolean[]) this.b;
                pn7[] pn7VarArr = (pn7[]) this.c;
                wqb wqbVar3 = (wqb) this.d;
                osa osaVar = (osa) this.e;
                String str20 = (String) obj;
                String str21 = (String) obj2;
                zArr[0] = false;
                if (str21 != null) {
                    new d41(pn7VarArr[0].F, wqbVar3).f0(str21, false);
                    return;
                }
                osaVar.setPadding(hm.L(19.0f), hm.L(9.0f), hm.L(15.0f), hm.L(8.0f));
                SpannableString spannableString = new SpannableString(str20);
                spb spbVar = new spb();
                spbVar.a |= 256;
                spannableString.setSpan(new tpb(spbVar, 0), 0, spannableString.length(), 33);
                osaVar.setText(spannableString);
                osaVar.setTextIsSelectable(true);
                osaVar.setOnClickListener(null);
                osaVar.setStateListAnimator(null);
                if (osaVar.d || osaVar.f) {
                    return;
                }
                osaVar.e = true;
                if (osaVar.getLayout() == null || osaVar.isLayoutRequested()) {
                    return;
                }
                osaVar.c((osaVar.getWidth() / 2.0f) - osaVar.getPaddingLeft(), ((osaVar.getHeight() / 2.0f) - osaVar.getPaddingTop()) + osaVar.getScrollY());
                return;
            default:
                ((rxc) this.b).h0((c) this.c, (TLRPC.User) this.e, (String) this.d, (TL_wallet.walletTransaction) obj, (String) obj2);
                return;
        }
    }

    public /* synthetic */ nv0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ nv0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = str;
        this.c = obj2;
        this.e = obj3;
    }
}
