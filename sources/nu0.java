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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nu0 implements ggc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ nu0(syc sycVar, c cVar, TLRPC.User user, String str) {
        this.a = (byte) 18;
        this.b = sycVar;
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
    @Override // ggc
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
        a77 a77Var;
        str = "NULL_ERROR";
        int i2 = 0;
        switch (this.a) {
            case 0:
                rv0 rv0Var = (rv0) this.b;
                pv0 pv0Var = (pv0) this.c;
                String str5 = (String) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (updates == null) {
                    trb trbVar = rv0Var.e;
                    if (tL_error != null) {
                        new e31(rv0Var, trbVar).g0(tL_error, false);
                        rv0Var.u(pv0Var, "requested_chat_failed", rv0.x(str5, "req_id"));
                        return;
                    } else {
                        new e31(rv0Var, trbVar).f0("UNKNOWN_BUTTON", false);
                        rv0Var.u(pv0Var, "requested_chat_failed", rv0.x(str5, "req_id"));
                        return;
                    }
                }
                ef7.s1(rv0Var.N).Y3(updates, false);
                rv0Var.u(pv0Var, "requested_chat_sent", rv0.x(str5, "req_id"));
                long j = rv0Var.V.id;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                ru0 ru0Var = new ru0(rv0Var, bundle, user, j);
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ru0Var);
                }
                uu0 uu0Var = rv0Var.c;
                if (uu0Var != null) {
                    uu0Var.b();
                    return;
                }
                return;
            case 1:
                gx4 gx4Var = (gx4) this.b;
                jy jyVar = (jy) this.c;
                dx4 dx4Var = (dx4) this.d;
                TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = (TLRPC.TL_payments_getPaymentForm) this.e;
                TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    jyVar.a(Boolean.FALSE, tL_error2.text);
                    dx4Var.f = false;
                    return;
                }
                byte b = 0;
                if (!(paymentForm instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    jyVar.a(Boolean.FALSE, "NO_PAYMENT_FORM");
                    dx4Var.f = false;
                    return;
                } else {
                    TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                    tL_payments_sendStarsForm.form_id = ((TLRPC.TL_payments_paymentFormStarGift) paymentForm).form_id;
                    tL_payments_sendStarsForm.invoice = tL_payments_getPaymentForm.invoice;
                    gx4Var.getConnectionsManager().sendRequestTyped(tL_payments_sendStarsForm, new ic(b), new p((Object) gx4Var, (Object) dx4Var, (Object) jyVar, (byte) 10));
                    return;
                }
            case 2:
                c cVar = (c) this.b;
                n45 n45Var = (n45) this.c;
                String str6 = (String) this.d;
                Runnable runnable = (Runnable) this.e;
                TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                if (apiresponse != null) {
                    try {
                        n45Var.b = Long.parseLong(new JSONObject(apiresponse.response.data).getString("balance"));
                        if (cVar.Q.get(str6) == n45Var) {
                            cVar.B0(n45Var);
                            cVar.W();
                        }
                    } catch (Exception e) {
                        c.n("failed to get balance of " + str6, e);
                    }
                }
                runnable.run();
                return;
            case 3:
                ((c) this.b).h0((u45) this.c, true, new nu0(this.d, obj2, this.e, obj, (byte) 5));
                return;
            case 4:
                c cVar2 = (c) this.b;
                ux1 ux1Var = (ux1) this.c;
                u45 u45Var = (u45) this.d;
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
                    ux1Var.a(str);
                    return;
                }
                int size = vector.objects.size();
                if (size != 3) {
                    c.m("enable backup: expected three backup holders");
                    ux1Var.a("INVALID_BACKUP_HOLDERS_COUNT");
                    return;
                }
                byte[][] bArr6 = new byte[size][];
                try {
                    c = u45Var.c();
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
                                if (g11.a) {
                                    c2 = 2;
                                    byte[] bArr7 = new byte[lq7.r3];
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
                                        ux1Var.a("PART_" + i9 + "_NULL");
                                        return;
                                    }
                                }
                                TL_wallet.enableBackup enablebackup = new TL_wallet.enableBackup();
                                enablebackup.parts = new ArrayList<>(Arrays.asList(bArr11));
                                enablebackup.new_public_key = bArr5;
                                cVar2.h0(u45Var, false, new p((Object) cVar2, (Object) ux1Var, (Object) enablebackup, (byte) 17));
                                return;
                            } catch (Exception e4) {
                                e = e4;
                                bArr = c;
                                try {
                                    c.n("enable backup", e);
                                    ux1Var.a(e.getMessage() == null ? str2 : e.getMessage());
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
                        ux1Var.a(e.getMessage() == null ? str2 : e.getMessage());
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
                    ux1Var.a(e.getMessage() == null ? str2 : e.getMessage());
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
                ngc ngcVar = (ngc) this.b;
                ngc ngcVar2 = (ngc) this.c;
                byte[] bArr12 = (byte[]) this.d;
                TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP = (TLRPC.InputCheckPasswordSRP) this.e;
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj;
                String str8 = (String) obj2;
                if (importedWalletProof == null) {
                    ngcVar.a(str8 != null ? str8 : "NULL_ERROR");
                    ngcVar2.a(null);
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
                ngcVar2.a(replacewallet);
                return;
            case 6:
                m45 m45Var = (m45) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                String str9 = (String) this.d;
                ggc ggcVar = (ggc) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str10 = (String) obj2;
                if (wallettransaction != null) {
                    wallettransaction.nft = nftitem;
                    wallettransaction.comment = str9;
                    wallettransaction.date = ConnectionsManager.getInstance(m45Var.h.a).getCurrentTime();
                }
                if (m45Var.a) {
                    return;
                }
                ggcVar.a(wallettransaction, str10);
                return;
            case 7:
                b bVar = (b) this.b;
                String str11 = (String) this.d;
                String str12 = (String) this.c;
                String str13 = (String) this.e;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                bVar.getClass();
                if (walletuseraddress == null || walletuseraddress.user_id == 0 || ef7.s1(bVar.n.a).X1(Long.valueOf(walletuseraddress.user_id)) == null) {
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
                a75 a75Var = (a75) this.b;
                w65 w65Var = (w65) this.c;
                u45 u45Var2 = (u45) this.d;
                c55 c55Var = (c55) this.e;
                String str14 = (String) obj;
                String str15 = (String) obj2;
                if (str14 != null) {
                    try {
                        if (a75Var.A(w65Var) && !a75Var.i(w65Var)) {
                            a75Var.y(w65Var, u45Var2, new JSONObject().put("internalBoc", str14), -1, null, c55Var);
                            return;
                        }
                    } catch (JSONException e7) {
                        a75Var.y(w65Var, u45Var2, null, 0, a75.h("sign message response", e7), c55Var);
                        return;
                    }
                }
                if (str15 == null) {
                    str15 = "Request expired or wallet changed";
                }
                a75Var.y(w65Var, u45Var2, null, 0, str15, c55Var);
                return;
            case 9:
                a75 a75Var2 = (a75) this.b;
                w65 w65Var2 = (w65) this.c;
                u45 u45Var3 = (u45) this.d;
                ngc ngcVar3 = (ngc) this.e;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                String str16 = (String) obj2;
                if (sendtransfer != null && str16 == null && a75Var2.A(w65Var2) && !a75Var2.i(w65Var2)) {
                    Utilities.e.c(new ly4((Object) a75Var2, (Object) sendtransfer, (Object) w65Var2, (Object) ngcVar3, (Object) u45Var3, (byte) 3));
                    return;
                }
                if (str16 == null) {
                    str16 = "Transfer unavailable or request expired";
                }
                a75Var2.y(w65Var2, u45Var3, null, 0, str16, ngcVar3);
                return;
            case 10:
                c55 c55Var2 = (c55) this.b;
                u45 u45Var4 = (u45) this.c;
                w65 w65Var3 = (w65) this.d;
                s65 s65Var = (s65) this.e;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (tonconnectchallenge == null || tL_error4 != null) {
                    c55Var2.a(a75.z(tL_error4, "registerKey"));
                    return;
                } else {
                    Utilities.e.c(new ly4((Object) u45Var4, (Object) w65Var3, (Object) tonconnectchallenge, (Object) c55Var2, (Object) s65Var, (byte) 2));
                    return;
                }
            case 11:
                qu6 qu6Var = (qu6) this.b;
                ou6 ou6Var = (ou6) this.c;
                pu6 pu6Var = (pu6) this.d;
                ngc ngcVar4 = (ngc) this.e;
                TLRPC.messages_FoundStickers messages_foundstickers = (TLRPC.messages_FoundStickers) obj;
                qu6Var.S1.remove(ou6Var);
                if (pu6Var == null) {
                    pu6Var = new pu6();
                }
                ArrayList arrayList2 = pu6Var.a;
                if (messages_foundstickers instanceof TLRPC.TL_messages_foundStickers) {
                    TLRPC.TL_messages_foundStickers tL_messages_foundStickers = (TLRPC.TL_messages_foundStickers) messages_foundstickers;
                    arrayList2.addAll(tL_messages_foundStickers.stickers);
                    pu6Var.b = (tL_messages_foundStickers.flags & 1) != 0 ? Integer.valueOf(tL_messages_foundStickers.next_offset) : null;
                }
                qu6Var.T1.put(ou6Var, pu6Var);
                ngcVar4.a(arrayList2);
                return;
            case 12:
                qu6 qu6Var2 = (qu6) this.b;
                String str17 = (String) this.d;
                ngc ngcVar5 = (ngc) this.c;
                TLRPC.InputStickerSet inputStickerSet = (TLRPC.InputStickerSet) this.e;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj2;
                qu6Var2.J0.remove(str17);
                if (ngcVar5 != null) {
                    ngcVar5.a(tL_messages_stickerSet);
                }
                if (tL_messages_stickerSet != null) {
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        qu6Var2.J.k(stickerSet.id, tL_messages_stickerSet);
                        qu6Var2.O.put(tL_messages_stickerSet.set.short_name.toLowerCase(), tL_messages_stickerSet);
                        if (inputStickerSet instanceof TLRPC.TL_inputStickerSetEmojiDefaultStatuses) {
                            qu6Var2.P = tL_messages_stickerSet;
                            qu6Var2.Q = tL_messages_stickerSet;
                        }
                    }
                    qu6Var2.Y1(tL_messages_stickerSet);
                    qu6Var2.getNotificationCenter().k(65, Long.valueOf(tL_messages_stickerSet.set.id), tL_messages_stickerSet);
                    return;
                }
                return;
            case 13:
                np7 np7Var = (np7) this.b;
                String str18 = (String) this.d;
                qf7 qf7Var = (qf7) this.c;
                Activity activity = (Activity) this.e;
                Boolean bool = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool.booleanValue()) {
                        np7Var.a().m(str18, true);
                    }
                    qf7Var.run();
                    n01.o(activity, str18, false, null);
                    return;
                }
                return;
            case 14:
                id idVar = (id) this.b;
                x55 x55Var = (x55) this.c;
                String str19 = (String) this.d;
                trb trbVar2 = (trb) this.e;
                idVar.dismiss();
                if (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue) {
                    x55Var.run();
                    return;
                }
                nx0 nx0Var = xt7.a;
                if (nx0Var != null) {
                    nx0Var.dismiss();
                    xt7.a = null;
                }
                xt7.a().I(R.raw.error, xd6.M0(2131753113, null), TextUtils.isEmpty(str19) ? xd6.M0(2131753114, null) : hl.M2(xrb.v0(xrb.xj, trbVar2), xd6.a0(null, null, 2131753115, str19))).j();
                return;
            case 15:
                sya syaVar = (sya) this.b;
                ggc ggcVar2 = (ggc) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                Runnable runnable2 = (Runnable) this.e;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (updates2 == null) {
                    if (tL_error5 != null) {
                        if ("STARGIFT_CRAFT_UNAVAILABLE".equalsIgnoreCase(tL_error5.text)) {
                            alertDialog$Builder = new AlertDialog$Builder(0, new j63(), syaVar.getContext());
                            alertDialog$Builder.a.S = xd6.M0(2131749693, null);
                            alertDialog$Builder.a.U = hl.T2(xd6.M0(2131749695, null));
                        } else {
                            String str20 = tL_error5.text;
                            if (str20 == null || !str20.startsWith("STARGIFT_CRAFT_TOO_EARLY_")) {
                                syaVar.j().g0(tL_error5, false);
                                runnable2.run();
                                return;
                            } else {
                                long parseLong = Long.parseLong(tL_error5.text.substring(25)) + ConnectionsManager.getInstance(syaVar.a).getCurrentTime();
                                alertDialog$Builder = new AlertDialog$Builder(0, new j63(), syaVar.getContext());
                                alertDialog$Builder.a.S = xd6.M0(2131749693, null);
                                alertDialog$Builder.a.U = hl.T2(xd6.a0(null, null, 2131749694, xd6.x(parseLong, true)));
                            }
                        }
                        b00.u(null, 2131747550, alertDialog$Builder, null);
                        runnable2.run();
                        return;
                    }
                    return;
                }
                ArrayList y0 = ef7.y0(updates2, TL_update.TL_updateNewMessage.class);
                int size3 = y0.size();
                int i13 = 0;
                while (true) {
                    if (i13 < size3) {
                        Object obj4 = y0.get(i13);
                        i13++;
                        TLRPC.Message message = ((TL_update.TL_updateNewMessage) obj4).message;
                        if (message != null && (message.action instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                            a77Var = new a77(syaVar.a, message, false, false);
                        }
                    } else {
                        a77Var = null;
                    }
                }
                ef7.s1(syaVar.a).Y3(updates2, false);
                if (a77Var != null) {
                    TL_stars.StarGift starGift = ((TLRPC.TL_messageActionStarGiftUnique) a77Var.k.action).gift;
                    ggcVar2.a(starGift, new at8((Object) syaVar, (Object) a77Var, (Object) arrayList3, (Object) starGift, (byte) 29));
                    return;
                }
                ggcVar2.a(null, null);
                e1b.v(syaVar.a, false).L();
                v0b D = e1b.v(syaVar.a, false).D(wec.h(syaVar.a).e(), false);
                if (D != null) {
                    D.l(arrayList3, null);
                    return;
                }
                return;
            case 16:
                sya syaVar2 = (sya) this.b;
                m01 m01Var = (m01) this.c;
                ty4 ty4Var = (ty4) this.d;
                awa awaVar = (awa) this.e;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (stargiftdepositpayload != null) {
                    awaVar.a(stargiftdepositpayload);
                    return;
                } else {
                    m01Var.b();
                    (ty4Var != null ? new e31(ty4Var.c, syaVar2.J0) : syaVar2.j()).g0(tL_error6, false);
                    return;
                }
            case 17:
                boolean[] zArr = (boolean[]) this.b;
                wn7[] wn7VarArr = (wn7[]) this.c;
                trb trbVar3 = (trb) this.d;
                nta ntaVar = (nta) this.e;
                String str21 = (String) obj;
                String str22 = (String) obj2;
                zArr[0] = false;
                if (str22 != null) {
                    new e31(wn7VarArr[0].F, trbVar3).f0(str22, false);
                    return;
                }
                ntaVar.setPadding(hl.M(19.0f), hl.M(9.0f), hl.M(15.0f), hl.M(8.0f));
                SpannableString spannableString = new SpannableString(str21);
                pqb pqbVar = new pqb();
                pqbVar.a |= 256;
                spannableString.setSpan(new qqb(pqbVar, 0), 0, spannableString.length(), 33);
                ntaVar.setText(spannableString);
                ntaVar.setTextIsSelectable(true);
                ntaVar.setOnClickListener(null);
                ntaVar.setStateListAnimator(null);
                if (ntaVar.d || ntaVar.f) {
                    return;
                }
                ntaVar.e = true;
                if (ntaVar.getLayout() == null || ntaVar.isLayoutRequested()) {
                    return;
                }
                ntaVar.c((ntaVar.getWidth() / 2.0f) - ntaVar.getPaddingLeft(), ((ntaVar.getHeight() / 2.0f) - ntaVar.getPaddingTop()) + ntaVar.getScrollY());
                return;
            default:
                ((syc) this.b).g0((c) this.c, (TLRPC.User) this.e, (String) this.d, (TL_wallet.walletTransaction) obj, (String) obj2);
                return;
        }
    }

    public /* synthetic */ nu0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ nu0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = str;
        this.c = obj2;
        this.e = obj3;
    }
}
