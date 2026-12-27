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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ex0 implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ex0(vze vzeVar, c cVar, TLRPC.User user, String str) {
        this.a = (byte) 18;
        this.b = vzeVar;
        this.c = cVar;
        this.e = user;
        this.d = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:286:0x068f  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x06a4 A[Catch: Exception -> 0x06b9, all -> 0x072e, TRY_LEAVE, TryCatch #8 {all -> 0x072e, blocks: (B:224:0x058d, B:227:0x0591, B:242:0x05dc, B:243:0x05df, B:248:0x05d1, B:251:0x05e9, B:268:0x0641, B:269:0x0644, B:271:0x0655, B:274:0x0659, B:287:0x0690, B:288:0x0693, B:290:0x06a4, B:293:0x06a8, B:300:0x06b2), top: B:223:0x058d }] */
    /* JADX WARN: Removed duplicated region for block: B:343:0x075b  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0768  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x076d  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0772  */
    /* JADX WARN: Removed duplicated region for block: B:356:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:358:0x075e A[Catch: all -> 0x0780, TryCatch #0 {all -> 0x0780, blocks: (B:341:0x0750, B:344:0x0762, B:358:0x075e), top: B:340:0x0750 }] */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0784  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0789  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x078e  */
    @Override // xfe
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
        hh7 hh7Var;
        str = "NULL_ERROR";
        int i2 = 0;
        switch (this.a) {
            case 0:
                hy0 hy0Var = (hy0) this.b;
                ey0 ey0Var = (ey0) this.c;
                String str5 = (String) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (updates == null) {
                    bqd bqdVar = hy0Var.e;
                    if (tL_error != null) {
                        new w51(hy0Var, bqdVar).g0(tL_error, false);
                        hy0Var.u(ey0Var, "requested_chat_failed", hy0.x(str5, "req_id"));
                        return;
                    } else {
                        new w51(hy0Var, bqdVar).f0("UNKNOWN_BUTTON", false);
                        hy0Var.u(ey0Var, "requested_chat_failed", hy0.x(str5, "req_id"));
                        return;
                    }
                }
                wp7.w1(hy0Var.Q).f4(updates, false);
                hy0Var.u(ey0Var, "requested_chat_sent", hy0.x(str5, "req_id"));
                long j = hy0Var.b0.id;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                ix0 ix0Var = new ix0(hy0Var, bundle, user, j);
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(ix0Var);
                }
                kx0 kx0Var = hy0Var.c;
                if (kx0Var != null) {
                    kx0Var.b();
                    return;
                }
                return;
            case 1:
                g55 g55Var = (g55) this.b;
                y00 y00Var = (y00) this.c;
                d55 d55Var = (d55) this.d;
                icd icdVar = (icd) this.e;
                TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    y00Var.a(Boolean.FALSE, tL_error2.text);
                    d55Var.f = false;
                    return;
                }
                byte b = 0;
                if (!(paymentForm instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    y00Var.a(Boolean.FALSE, "NO_PAYMENT_FORM");
                    d55Var.f = false;
                    return;
                } else {
                    rdd rddVar = new rdd();
                    rddVar.form_id = ((TLRPC.TL_payments_paymentFormStarGift) paymentForm).form_id;
                    rddVar.invoice = icdVar.invoice;
                    g55Var.getConnectionsManager().sendRequestTyped(rddVar, new oc(b), new o((Object) g55Var, (Object) d55Var, (Object) y00Var, (byte) 10));
                    return;
                }
            case 2:
                c cVar = (c) this.b;
                je5 je5Var = (je5) this.c;
                String str6 = (String) this.d;
                Runnable runnable = (Runnable) this.e;
                uoc uocVar = (uoc) obj;
                if (uocVar != null) {
                    try {
                        je5Var.b = Long.parseLong(p4h.c(uocVar.response.data).getString("balance"));
                        if (cVar.R.get(str6) == je5Var) {
                            cVar.F0(je5Var);
                            cVar.Z();
                        }
                    } catch (Exception e) {
                        c.p("failed to get balance of " + str6, e);
                    }
                }
                runnable.run();
                return;
            case 3:
                ((c) this.b).k0((qe5) this.c, true, new ex0(this.d, obj2, this.e, obj, (byte) 5));
                return;
            case 4:
                c cVar2 = (c) this.b;
                ow1 ow1Var = (ow1) this.c;
                qe5 qe5Var = (qe5) this.d;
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
                    ow1Var.a(str);
                    return;
                }
                int size = vector.objects.size();
                if (size != 3) {
                    c.o("enable backup: expected three backup holders");
                    ow1Var.a("INVALID_BACKUP_HOLDERS_COUNT");
                    return;
                }
                byte[][] bArr7 = new byte[size][];
                try {
                    d = qe5Var.d();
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
                                if (z31.a) {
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
                                    lpc lpcVar = (lpc) vector.objects.get(i4);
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
                                                long key_from_public_key = ConferenceCall.key_from_public_key(lpcVar.public_key);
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
                                byte b2 = 0;
                                Arrays.fill(d, (byte) 0);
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
                                        c.o("part " + i9 + " is null");
                                        ow1Var.a("PART_" + i9 + "_NULL");
                                        return;
                                    }
                                }
                                nid nidVar = new nid();
                                nidVar.parts = new ArrayList<>();
                                nidVar.parts = new ArrayList<>(Arrays.asList(bArr11));
                                nidVar.new_public_key = bArr6;
                                cVar2.k0(qe5Var, false, new o((Object) cVar2, (Object) ow1Var, (Object) nidVar, (byte) 17));
                                return;
                            } catch (Exception e4) {
                                e = e4;
                                bArr = d;
                                try {
                                    c.p("enable backup", e);
                                    ow1Var.a(e.getMessage() == null ? str2 : e.getMessage());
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
                                        Arrays.fill(bArr, (byte) 0);
                                    }
                                    if (bArr2 != null) {
                                        Arrays.fill(bArr2, (byte) 0);
                                    }
                                    if (bArr3 != null) {
                                        int length4 = bArr3.length;
                                        int i11 = 0;
                                        while (i11 < length4) {
                                            Arrays.fill(bArr3[i11], b4);
                                            i11++;
                                            b4 = 0;
                                        }
                                    }
                                    throw th;
                                }
                            }
                        } catch (Throwable th11) {
                            th = th11;
                            bArr = d;
                            byte b42 = 0;
                            if (bArr != null) {
                            }
                            if (bArr2 != null) {
                            }
                            if (bArr3 != null) {
                            }
                            throw th;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        str2 = "NULL_ERROR";
                        bArr = d;
                        bArr3 = null;
                        c.p("enable backup", e);
                        ow1Var.a(e.getMessage() == null ? str2 : e.getMessage());
                        byte b32 = 0;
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
                    bArr = d;
                    bArr2 = null;
                    bArr3 = null;
                    c.p("enable backup", e);
                    ow1Var.a(e.getMessage() == null ? str2 : e.getMessage());
                    byte b322 = 0;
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
                ege egeVar = (ege) this.b;
                ege egeVar2 = (ege) this.c;
                byte[] bArr12 = (byte[]) this.d;
                u2c u2cVar = (u2c) this.e;
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj;
                String str8 = (String) obj2;
                if (importedWalletProof == null) {
                    egeVar.a(str8 != null ? str8 : "NULL_ERROR");
                    egeVar2.a(null);
                    return;
                }
                ajd ajdVar = new ajd();
                TL_wallet.inputWalletImported inputwalletimported = new TL_wallet.inputWalletImported();
                inputwalletimported.public_key = importedWalletProof.publicKey;
                inputwalletimported.anchor_public_key = bArr12;
                gfc gfcVar = new gfc();
                inputwalletimported.proof = gfcVar;
                gfcVar.signature = importedWalletProof.signature;
                gfcVar.timestamp = importedWalletProof.timestamp;
                ajdVar.wallet = inputwalletimported;
                ajdVar.password = u2cVar;
                egeVar2.a(ajdVar);
                return;
            case 6:
                ie5 ie5Var = (ie5) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                String str9 = (String) this.d;
                xfe xfeVar = (xfe) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str10 = (String) obj2;
                if (wallettransaction != null) {
                    wallettransaction.nft = nftitem;
                    wallettransaction.comment = str9;
                    wallettransaction.date = ConnectionsManager.getInstance(ie5Var.h.a).getCurrentTime();
                }
                if (ie5Var.a) {
                    return;
                }
                xfeVar.a(wallettransaction, str10);
                return;
            case 7:
                b bVar = (b) this.b;
                String str11 = (String) this.d;
                String str12 = (String) this.c;
                String str13 = (String) this.e;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                bVar.getClass();
                if (walletuseraddress == null || walletuseraddress.user_id == 0 || wp7.w1(bVar.n.a).b2(Long.valueOf(walletuseraddress.user_id)) == null) {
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
                ug5 ug5Var = (ug5) this.b;
                rg5 rg5Var = (rg5) this.c;
                qe5 qe5Var2 = (qe5) this.d;
                de5 de5Var = (de5) this.e;
                String str14 = (String) obj;
                String str15 = (String) obj2;
                if (str14 != null) {
                    try {
                        if (ug5Var.A(rg5Var) && !ug5Var.i(rg5Var)) {
                            ug5Var.y(rg5Var, qe5Var2, new JSONObject().put("internalBoc", str14), -1, null, de5Var);
                            return;
                        }
                    } catch (JSONException e7) {
                        ug5Var.y(rg5Var, qe5Var2, null, 0, ug5.h("sign message response", e7), de5Var);
                        return;
                    }
                }
                if (str15 == null) {
                    str15 = "Request expired or wallet changed";
                }
                ug5Var.y(rg5Var, qe5Var2, null, 0, str15, de5Var);
                return;
            case 9:
                ug5 ug5Var2 = (ug5) this.b;
                rg5 rg5Var2 = (rg5) this.c;
                qe5 qe5Var3 = (qe5) this.d;
                ege egeVar3 = (ege) this.e;
                bjd bjdVar = (bjd) obj;
                String str16 = (String) obj2;
                if (bjdVar != null && str16 == null && ug5Var2.A(rg5Var2) && !ug5Var2.i(rg5Var2)) {
                    Utilities.e.b(new i75((Object) ug5Var2, (Object) bjdVar, (Object) rg5Var2, (Object) egeVar3, (Object) qe5Var3, (byte) 3));
                    return;
                }
                if (str16 == null) {
                    str16 = "Transfer unavailable or request expired";
                }
                ug5Var2.y(rg5Var2, qe5Var3, null, 0, str16, egeVar3);
                return;
            case 10:
                de5 de5Var2 = (de5) this.b;
                qe5 qe5Var4 = (qe5) this.c;
                rg5 rg5Var3 = (rg5) this.d;
                ng5 ng5Var = (ng5) this.e;
                rpc rpcVar = (rpc) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (rpcVar == null || tL_error4 != null) {
                    de5Var2.a(ug5.z(tL_error4, "registerKey"));
                    return;
                } else {
                    Utilities.e.b(new i75((Object) qe5Var4, (Object) rg5Var3, (Object) rpcVar, (Object) de5Var2, (Object) ng5Var, (byte) 5));
                    return;
                }
            case 11:
                c57 c57Var = (c57) this.b;
                a57 a57Var = (a57) this.c;
                b57 b57Var = (b57) this.d;
                ege egeVar4 = (ege) this.e;
                wkc wkcVar = (wkc) obj;
                c57Var.V1.remove(a57Var);
                if (b57Var == null) {
                    b57Var = new b57();
                }
                ArrayList arrayList2 = b57Var.a;
                if (wkcVar instanceof xkc) {
                    xkc xkcVar = (xkc) wkcVar;
                    arrayList2.addAll(xkcVar.stickers);
                    b57Var.b = (xkcVar.flags & 1) != 0 ? Integer.valueOf(xkcVar.next_offset) : null;
                }
                c57Var.W1.put(a57Var, b57Var);
                egeVar4.a(arrayList2);
                return;
            case 12:
                c57 c57Var2 = (c57) this.b;
                String str17 = (String) this.d;
                ege egeVar5 = (ege) this.c;
                TLRPC.InputStickerSet inputStickerSet = (TLRPC.InputStickerSet) this.e;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj2;
                c57Var2.M0.remove(str17);
                if (egeVar5 != null) {
                    egeVar5.a(tL_messages_stickerSet);
                }
                if (tL_messages_stickerSet != null) {
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        c57Var2.M.k(stickerSet.id, tL_messages_stickerSet);
                        c57Var2.R.put(tL_messages_stickerSet.set.short_name.toLowerCase(), tL_messages_stickerSet);
                        if (inputStickerSet instanceof TLRPC.TL_inputStickerSetEmojiDefaultStatuses) {
                            c57Var2.S = tL_messages_stickerSet;
                            c57Var2.T = tL_messages_stickerSet;
                        }
                    }
                    c57Var2.Z1(tL_messages_stickerSet);
                    c57Var2.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet.set.id), tL_messages_stickerSet);
                    return;
                }
                return;
            case 13:
                y08 y08Var = (y08) this.b;
                String str18 = (String) this.d;
                cn7 cn7Var = (cn7) this.c;
                Activity activity = (Activity) this.e;
                Boolean bool = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool.booleanValue()) {
                        y08Var.a().m(str18, true);
                    }
                    cn7Var.run();
                    f31.o(activity, str18, false, null);
                    return;
                }
                return;
            case 14:
                df dfVar = (df) this.b;
                tf5 tf5Var = (tf5) this.c;
                String str19 = (String) this.d;
                bqd bqdVar2 = (bqd) this.e;
                dfVar.dismiss();
                if (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue) {
                    tf5Var.run();
                    return;
                }
                d01 d01Var = a68.a;
                if (d01Var != null) {
                    d01Var.dismiss();
                    a68.a = null;
                }
                a68.a().I(R.raw.error, oo6.M0(2131753083, null), TextUtils.isEmpty(str19) ? oo6.M0(2131753084, null) : an.Q2(fqd.u0(fqd.pj, bqdVar2), oo6.a0(null, null, 2131753085, str19))).j();
                return;
            case 15:
                hdb hdbVar = (hdb) this.b;
                e31 e31Var = (e31) this.c;
                a85 a85Var = (a85) this.d;
                fab fabVar = (fab) this.e;
                inc incVar = (inc) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (incVar != null) {
                    fabVar.a(incVar);
                    return;
                } else {
                    e31Var.b();
                    (a85Var != null ? new w51(a85Var.c, hdbVar.K0) : hdbVar.j()).g0(tL_error5, false);
                    return;
                }
            case 16:
                hdb hdbVar2 = (hdb) this.b;
                xfe xfeVar2 = (xfe) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                Runnable runnable2 = (Runnable) this.e;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (updates2 == null) {
                    if (tL_error6 != null) {
                        if ("STARGIFT_CRAFT_UNAVAILABLE".equalsIgnoreCase(tL_error6.text)) {
                            alertDialog$Builder = new AlertDialog$Builder(0, new ta3(), hdbVar2.getContext());
                            alertDialog$Builder.a.V = oo6.M0(2131749618, null);
                            alertDialog$Builder.a.X = an.X2(oo6.M0(2131749620, null));
                        } else {
                            String str20 = tL_error6.text;
                            if (str20 == null || !str20.startsWith("STARGIFT_CRAFT_TOO_EARLY_")) {
                                hdbVar2.j().g0(tL_error6, false);
                                runnable2.run();
                                return;
                            } else {
                                long parseLong = Long.parseLong(tL_error6.text.substring(25)) + ConnectionsManager.getInstance(hdbVar2.a).getCurrentTime();
                                alertDialog$Builder = new AlertDialog$Builder(0, new ta3(), hdbVar2.getContext());
                                alertDialog$Builder.a.V = oo6.M0(2131749618, null);
                                alertDialog$Builder.a.X = an.X2(oo6.a0(null, null, 2131749619, oo6.x(parseLong, true)));
                            }
                        }
                        w50.v(null, 2131747396, alertDialog$Builder, null);
                        runnable2.run();
                        return;
                    }
                    return;
                }
                ArrayList z0 = wp7.z0(updates2, wbc.class);
                int size3 = z0.size();
                int i13 = 0;
                while (true) {
                    if (i13 < size3) {
                        Object obj4 = z0.get(i13);
                        i13++;
                        TLRPC.Message message = ((wbc) obj4).message;
                        if (message != null && (message.action instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                            hh7Var = new hh7(hdbVar2.a, message, false, false);
                        }
                    } else {
                        hh7Var = null;
                    }
                }
                wp7.w1(hdbVar2.a).f4(updates2, false);
                if (hh7Var != null) {
                    TL_stars.StarGift starGift = ((TLRPC.TL_messageActionStarGiftUnique) hh7Var.k.action).gift;
                    xfeVar2.a(starGift, new nab((Object) hdbVar2, (Object) hh7Var, (Object) arrayList3, (Object) starGift, (byte) 2));
                    return;
                }
                xfeVar2.a(null, null);
                tfb.v(hdbVar2.a, false).L();
                kfb D = tfb.v(hdbVar2.a, false).D(aee.h(hdbVar2.a).e(), false);
                if (D != null) {
                    D.m(arrayList3, null);
                    return;
                }
                return;
            case 17:
                boolean[] zArr = (boolean[]) this.b;
                xy7[] xy7VarArr = (xy7[]) this.c;
                bqd bqdVar3 = (bqd) this.d;
                y7b y7bVar = (y7b) this.e;
                String str21 = (String) obj;
                String str22 = (String) obj2;
                zArr[0] = false;
                if (str22 != null) {
                    new w51(xy7VarArr[0].H, bqdVar3).f0(str22, false);
                    return;
                }
                y7bVar.setPadding(an.M(19.0f), an.M(9.0f), an.M(15.0f), an.M(8.0f));
                SpannableString spannableString = new SpannableString(str21);
                xod xodVar = new xod();
                xodVar.a |= 256;
                spannableString.setSpan(new yod(xodVar, 0), 0, spannableString.length(), 33);
                y7bVar.setText(spannableString);
                y7bVar.setTextIsSelectable(true);
                y7bVar.setOnClickListener(null);
                y7bVar.setStateListAnimator(null);
                if (y7bVar.d || y7bVar.f) {
                    return;
                }
                y7bVar.e = true;
                if (y7bVar.getLayout() == null || y7bVar.isLayoutRequested()) {
                    return;
                }
                y7bVar.c((y7bVar.getWidth() / 2.0f) - y7bVar.getPaddingLeft(), ((y7bVar.getHeight() / 2.0f) - y7bVar.getPaddingTop()) + y7bVar.getScrollY());
                return;
            default:
                ((vze) this.b).p0((c) this.c, (TLRPC.User) this.e, (String) this.d, (TL_wallet.walletTransaction) obj, (String) obj2);
                return;
        }
    }

    public /* synthetic */ ex0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ ex0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = str;
        this.c = obj2;
        this.e = obj3;
    }
}
