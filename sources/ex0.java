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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ex0 implements jhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ex0(k1f k1fVar, c cVar, TLRPC.User user, String str) {
        this.a = (byte) 18;
        this.b = k1fVar;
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
    @Override // jhe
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
        vh7 vh7Var;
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
                    krd krdVar = hy0Var.e;
                    if (tL_error != null) {
                        new x51(hy0Var, krdVar).g0(tL_error, false);
                        hy0Var.u(ey0Var, "requested_chat_failed", hy0.x(str5, "req_id"));
                        return;
                    } else {
                        new x51(hy0Var, krdVar).f0("UNKNOWN_BUTTON", false);
                        hy0Var.u(ey0Var, "requested_chat_failed", hy0.x(str5, "req_id"));
                        return;
                    }
                }
                kq7.w1(hy0Var.Q).f4(updates, false);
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
                h55 h55Var = (h55) this.b;
                y00 y00Var = (y00) this.c;
                e55 e55Var = (e55) this.d;
                sdd sddVar = (sdd) this.e;
                TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    y00Var.a(Boolean.FALSE, tL_error2.text);
                    e55Var.f = false;
                    return;
                }
                byte b = 0;
                if (!(paymentForm instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    y00Var.a(Boolean.FALSE, "NO_PAYMENT_FORM");
                    e55Var.f = false;
                    return;
                } else {
                    bfd bfdVar = new bfd();
                    bfdVar.form_id = ((TLRPC.TL_payments_paymentFormStarGift) paymentForm).form_id;
                    bfdVar.invoice = sddVar.invoice;
                    h55Var.getConnectionsManager().sendRequestTyped(bfdVar, new oc(b), new o((Object) h55Var, (Object) e55Var, (Object) y00Var, (byte) 10));
                    return;
                }
            case 2:
                c cVar = (c) this.b;
                ke5 ke5Var = (ke5) this.c;
                String str6 = (String) this.d;
                Runnable runnable = (Runnable) this.e;
                cqc cqcVar = (cqc) obj;
                if (cqcVar != null) {
                    try {
                        ke5Var.b = Long.parseLong(d6h.c(cqcVar.response.data).getString("balance"));
                        if (cVar.R.get(str6) == ke5Var) {
                            cVar.F0(ke5Var);
                            cVar.Z();
                        }
                    } catch (Exception e) {
                        c.p("failed to get balance of " + str6, e);
                    }
                }
                runnable.run();
                return;
            case 3:
                ((c) this.b).k0((re5) this.c, true, new ex0(this.d, obj2, this.e, obj, (byte) 5));
                return;
            case 4:
                c cVar2 = (c) this.b;
                pw1 pw1Var = (pw1) this.c;
                re5 re5Var = (re5) this.d;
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
                    pw1Var.a(str);
                    return;
                }
                int size = vector.objects.size();
                if (size != 3) {
                    c.o("enable backup: expected three backup holders");
                    pw1Var.a("INVALID_BACKUP_HOLDERS_COUNT");
                    return;
                }
                byte[][] bArr7 = new byte[size][];
                try {
                    d = re5Var.d();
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
                                if (a41.a) {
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
                                    tqc tqcVar = (tqc) vector.objects.get(i4);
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
                                                long key_from_public_key = ConferenceCall.key_from_public_key(tqcVar.public_key);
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
                                        pw1Var.a("PART_" + i9 + "_NULL");
                                        return;
                                    }
                                }
                                xjd xjdVar = new xjd();
                                xjdVar.parts = new ArrayList<>();
                                xjdVar.parts = new ArrayList<>(Arrays.asList(bArr11));
                                xjdVar.new_public_key = bArr6;
                                cVar2.k0(re5Var, false, new o((Object) cVar2, (Object) pw1Var, (Object) xjdVar, (byte) 17));
                                return;
                            } catch (Exception e4) {
                                e = e4;
                                bArr = d;
                                try {
                                    c.p("enable backup", e);
                                    pw1Var.a(e.getMessage() == null ? str2 : e.getMessage());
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
                        pw1Var.a(e.getMessage() == null ? str2 : e.getMessage());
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
                    pw1Var.a(e.getMessage() == null ? str2 : e.getMessage());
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
                qhe qheVar = (qhe) this.b;
                qhe qheVar2 = (qhe) this.c;
                byte[] bArr12 = (byte[]) this.d;
                b4c b4cVar = (b4c) this.e;
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj;
                String str8 = (String) obj2;
                if (importedWalletProof == null) {
                    qheVar.a(str8 != null ? str8 : "NULL_ERROR");
                    qheVar2.a(null);
                    return;
                }
                kkd kkdVar = new kkd();
                TL_wallet.inputWalletImported inputwalletimported = new TL_wallet.inputWalletImported();
                inputwalletimported.public_key = importedWalletProof.publicKey;
                inputwalletimported.anchor_public_key = bArr12;
                ogc ogcVar = new ogc();
                inputwalletimported.proof = ogcVar;
                ogcVar.signature = importedWalletProof.signature;
                ogcVar.timestamp = importedWalletProof.timestamp;
                kkdVar.wallet = inputwalletimported;
                kkdVar.password = b4cVar;
                qheVar2.a(kkdVar);
                return;
            case 6:
                je5 je5Var = (je5) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                String str9 = (String) this.d;
                jhe jheVar = (jhe) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str10 = (String) obj2;
                if (wallettransaction != null) {
                    wallettransaction.nft = nftitem;
                    wallettransaction.comment = str9;
                    wallettransaction.date = ConnectionsManager.getInstance(je5Var.h.a).getCurrentTime();
                }
                if (je5Var.a) {
                    return;
                }
                jheVar.a(wallettransaction, str10);
                return;
            case 7:
                b bVar = (b) this.b;
                String str11 = (String) this.d;
                String str12 = (String) this.c;
                String str13 = (String) this.e;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                bVar.getClass();
                if (walletuseraddress == null || walletuseraddress.user_id == 0 || kq7.w1(bVar.n.a).b2(Long.valueOf(walletuseraddress.user_id)) == null) {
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
                wg5 wg5Var = (wg5) this.b;
                tg5 tg5Var = (tg5) this.c;
                re5 re5Var2 = (re5) this.d;
                ee5 ee5Var = (ee5) this.e;
                String str14 = (String) obj;
                String str15 = (String) obj2;
                if (str14 != null) {
                    try {
                        if (wg5Var.A(tg5Var) && !wg5Var.i(tg5Var)) {
                            wg5Var.y(tg5Var, re5Var2, new JSONObject().put("internalBoc", str14), -1, null, ee5Var);
                            return;
                        }
                    } catch (JSONException e7) {
                        wg5Var.y(tg5Var, re5Var2, null, 0, wg5.h("sign message response", e7), ee5Var);
                        return;
                    }
                }
                if (str15 == null) {
                    str15 = "Request expired or wallet changed";
                }
                wg5Var.y(tg5Var, re5Var2, null, 0, str15, ee5Var);
                return;
            case 9:
                wg5 wg5Var2 = (wg5) this.b;
                tg5 tg5Var2 = (tg5) this.c;
                re5 re5Var3 = (re5) this.d;
                qhe qheVar3 = (qhe) this.e;
                lkd lkdVar = (lkd) obj;
                String str16 = (String) obj2;
                if (lkdVar != null && str16 == null && wg5Var2.A(tg5Var2) && !wg5Var2.i(tg5Var2)) {
                    Utilities.e.b(new j75((Object) wg5Var2, (Object) lkdVar, (Object) tg5Var2, (Object) qheVar3, (Object) re5Var3, (byte) 3));
                    return;
                }
                if (str16 == null) {
                    str16 = "Transfer unavailable or request expired";
                }
                wg5Var2.y(tg5Var2, re5Var3, null, 0, str16, qheVar3);
                return;
            case 10:
                ee5 ee5Var2 = (ee5) this.b;
                re5 re5Var4 = (re5) this.c;
                tg5 tg5Var3 = (tg5) this.d;
                pg5 pg5Var = (pg5) this.e;
                zqc zqcVar = (zqc) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (zqcVar == null || tL_error4 != null) {
                    ee5Var2.a(wg5.z(tL_error4, "registerKey"));
                    return;
                } else {
                    Utilities.e.b(new j75((Object) re5Var4, (Object) tg5Var3, (Object) zqcVar, (Object) ee5Var2, (Object) pg5Var, (byte) 5));
                    return;
                }
            case 11:
                q57 q57Var = (q57) this.b;
                o57 o57Var = (o57) this.c;
                p57 p57Var = (p57) this.d;
                qhe qheVar4 = (qhe) this.e;
                emc emcVar = (emc) obj;
                q57Var.V1.remove(o57Var);
                if (p57Var == null) {
                    p57Var = new p57();
                }
                ArrayList arrayList2 = p57Var.a;
                if (emcVar instanceof fmc) {
                    fmc fmcVar = (fmc) emcVar;
                    arrayList2.addAll(fmcVar.stickers);
                    p57Var.b = (fmcVar.flags & 1) != 0 ? Integer.valueOf(fmcVar.next_offset) : null;
                }
                q57Var.W1.put(o57Var, p57Var);
                qheVar4.a(arrayList2);
                return;
            case 12:
                q57 q57Var2 = (q57) this.b;
                String str17 = (String) this.d;
                qhe qheVar5 = (qhe) this.c;
                TLRPC.InputStickerSet inputStickerSet = (TLRPC.InputStickerSet) this.e;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj2;
                q57Var2.M0.remove(str17);
                if (qheVar5 != null) {
                    qheVar5.a(tL_messages_stickerSet);
                }
                if (tL_messages_stickerSet != null) {
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        q57Var2.M.k(stickerSet.id, tL_messages_stickerSet);
                        q57Var2.R.put(tL_messages_stickerSet.set.short_name.toLowerCase(), tL_messages_stickerSet);
                        if (inputStickerSet instanceof TLRPC.TL_inputStickerSetEmojiDefaultStatuses) {
                            q57Var2.S = tL_messages_stickerSet;
                            q57Var2.T = tL_messages_stickerSet;
                        }
                    }
                    q57Var2.Z1(tL_messages_stickerSet);
                    q57Var2.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet.set.id), tL_messages_stickerSet);
                    return;
                }
                return;
            case 13:
                m18 m18Var = (m18) this.b;
                String str18 = (String) this.d;
                rn7 rn7Var = (rn7) this.c;
                Activity activity = (Activity) this.e;
                Boolean bool = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool.booleanValue()) {
                        m18Var.a().m(str18, true);
                    }
                    rn7Var.run();
                    g31.o(activity, str18, false, null);
                    return;
                }
                return;
            case 14:
                df dfVar = (df) this.b;
                vf5 vf5Var = (vf5) this.c;
                String str19 = (String) this.d;
                krd krdVar2 = (krd) this.e;
                dfVar.dismiss();
                if (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue) {
                    vf5Var.run();
                    return;
                }
                d01 d01Var = o68.a;
                if (d01Var != null) {
                    d01Var.dismiss();
                    o68.a = null;
                }
                o68.a().I(R.raw.error, qo6.M0(2131753083, null), TextUtils.isEmpty(str19) ? qo6.M0(2131753084, null) : an.Q2(ord.u0(ord.pj, krdVar2), qo6.a0(null, null, 2131753085, str19))).j();
                return;
            case 15:
                geb gebVar = (geb) this.b;
                f31 f31Var = (f31) this.c;
                b85 b85Var = (b85) this.d;
                ebb ebbVar = (ebb) this.e;
                qoc qocVar = (qoc) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (qocVar != null) {
                    ebbVar.a(qocVar);
                    return;
                } else {
                    f31Var.b();
                    (b85Var != null ? new x51(b85Var.c, gebVar.K0) : gebVar.j()).g0(tL_error5, false);
                    return;
                }
            case 16:
                geb gebVar2 = (geb) this.b;
                jhe jheVar2 = (jhe) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                Runnable runnable2 = (Runnable) this.e;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (updates2 == null) {
                    if (tL_error6 != null) {
                        if ("STARGIFT_CRAFT_UNAVAILABLE".equalsIgnoreCase(tL_error6.text)) {
                            alertDialog$Builder = new AlertDialog$Builder(0, new ua3(), gebVar2.getContext());
                            alertDialog$Builder.a.V = qo6.M0(2131749618, null);
                            alertDialog$Builder.a.X = an.X2(qo6.M0(2131749620, null));
                        } else {
                            String str20 = tL_error6.text;
                            if (str20 == null || !str20.startsWith("STARGIFT_CRAFT_TOO_EARLY_")) {
                                gebVar2.j().g0(tL_error6, false);
                                runnable2.run();
                                return;
                            } else {
                                long parseLong = Long.parseLong(tL_error6.text.substring(25)) + ConnectionsManager.getInstance(gebVar2.a).getCurrentTime();
                                alertDialog$Builder = new AlertDialog$Builder(0, new ua3(), gebVar2.getContext());
                                alertDialog$Builder.a.V = qo6.M0(2131749618, null);
                                alertDialog$Builder.a.X = an.X2(qo6.a0(null, null, 2131749619, qo6.x(parseLong, true)));
                            }
                        }
                        w50.v(null, 2131747396, alertDialog$Builder, null);
                        runnable2.run();
                        return;
                    }
                    return;
                }
                ArrayList z0 = kq7.z0(updates2, edc.class);
                int size3 = z0.size();
                int i13 = 0;
                while (true) {
                    if (i13 < size3) {
                        Object obj4 = z0.get(i13);
                        i13++;
                        TLRPC.Message message = ((edc) obj4).message;
                        if (message != null && (message.action instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                            vh7Var = new vh7(gebVar2.a, message, false, false);
                        }
                    } else {
                        vh7Var = null;
                    }
                }
                kq7.w1(gebVar2.a).f4(updates2, false);
                if (vh7Var != null) {
                    TL_stars.StarGift starGift = ((TLRPC.TL_messageActionStarGiftUnique) vh7Var.k.action).gift;
                    jheVar2.a(starGift, new nbb((Object) gebVar2, (Object) vh7Var, (Object) arrayList3, (Object) starGift, (byte) 2));
                    return;
                }
                jheVar2.a(null, null);
                sgb.v(gebVar2.a, false).L();
                jgb D = sgb.v(gebVar2.a, false).D(mfe.h(gebVar2.a).e(), false);
                if (D != null) {
                    D.m(arrayList3, null);
                    return;
                }
                return;
            case 17:
                boolean[] zArr = (boolean[]) this.b;
                lz7[] lz7VarArr = (lz7[]) this.c;
                krd krdVar3 = (krd) this.d;
                x8b x8bVar = (x8b) this.e;
                String str21 = (String) obj;
                String str22 = (String) obj2;
                zArr[0] = false;
                if (str22 != null) {
                    new x51(lz7VarArr[0].H, krdVar3).f0(str22, false);
                    return;
                }
                x8bVar.setPadding(an.M(19.0f), an.M(9.0f), an.M(15.0f), an.M(8.0f));
                SpannableString spannableString = new SpannableString(str21);
                gqd gqdVar = new gqd();
                gqdVar.a |= 256;
                spannableString.setSpan(new hqd(gqdVar, 0), 0, spannableString.length(), 33);
                x8bVar.setText(spannableString);
                x8bVar.setTextIsSelectable(true);
                x8bVar.setOnClickListener(null);
                x8bVar.setStateListAnimator(null);
                if (x8bVar.d || x8bVar.f) {
                    return;
                }
                x8bVar.e = true;
                if (x8bVar.getLayout() == null || x8bVar.isLayoutRequested()) {
                    return;
                }
                x8bVar.c((x8bVar.getWidth() / 2.0f) - x8bVar.getPaddingLeft(), ((x8bVar.getHeight() / 2.0f) - x8bVar.getPaddingTop()) + x8bVar.getScrollY());
                return;
            default:
                ((k1f) this.b).p0((c) this.c, (TLRPC.User) this.e, (String) this.d, (TL_wallet.walletTransaction) obj, (String) obj2);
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
