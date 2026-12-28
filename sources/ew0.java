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
import org.telegram.tgnet.TLEnumObject;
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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ew0 implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ew0(wrf wrfVar, c cVar, qzc qzcVar, String str) {
        this.a = (byte) 18;
        this.b = wrfVar;
        this.c = cVar;
        this.e = qzcVar;
        this.d = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:287:0x0693  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x06a8 A[Catch: Exception -> 0x06bd, all -> 0x0732, TRY_LEAVE, TryCatch #9 {all -> 0x0732, blocks: (B:225:0x0591, B:228:0x0595, B:243:0x05e0, B:244:0x05e3, B:249:0x05d5, B:252:0x05ed, B:269:0x0645, B:270:0x0648, B:272:0x0659, B:275:0x065d, B:288:0x0694, B:289:0x0697, B:291:0x06a8, B:294:0x06ac, B:301:0x06b6), top: B:224:0x0591 }] */
    /* JADX WARN: Removed duplicated region for block: B:344:0x075f  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x076c  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0771  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0776  */
    /* JADX WARN: Removed duplicated region for block: B:357:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0762 A[Catch: all -> 0x0784, TryCatch #3 {all -> 0x0784, blocks: (B:342:0x0754, B:345:0x0766, B:359:0x0762), top: B:341:0x0754 }] */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0788  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x078d  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0792  */
    @Override // w7f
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
        String str3;
        String str4;
        AlertDialog$Builder alertDialog$Builder;
        xa7 xa7Var;
        str = "NULL_ERROR";
        int i2 = 0;
        switch (this.a) {
            case 0:
                hx0 hx0Var = (hx0) this.b;
                ex0 ex0Var = (ex0) this.c;
                String str5 = (String) this.d;
                qzc qzcVar = (qzc) this.e;
                ezc ezcVar = (ezc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (ezcVar == null) {
                    wie wieVar = hx0Var.e;
                    if (tL_error != null) {
                        new u41(hx0Var, wieVar).g0(tL_error, false);
                        hx0Var.u(ex0Var, "requested_chat_failed", hx0.x(str5, "req_id"));
                        return;
                    } else {
                        new u41(hx0Var, wieVar).f0("UNKNOWN_BUTTON", false);
                        hx0Var.u(ex0Var, "requested_chat_failed", hx0.x(str5, "req_id"));
                        return;
                    }
                }
                gj7.w1(hx0Var.Q).f4(ezcVar, false);
                hx0Var.u(ex0Var, "requested_chat_sent", hx0.x(str5, "req_id"));
                long j = hx0Var.b0.id;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", qzcVar.id);
                iw0 iw0Var = new iw0(hx0Var, bundle, qzcVar, j);
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(iw0Var);
                }
                kw0 kw0Var = hx0Var.c;
                if (kw0Var != null) {
                    kw0Var.j();
                    return;
                }
                return;
            case 1:
                g15 g15Var = (g15) this.b;
                j00 j00Var = (j00) this.c;
                d15 d15Var = (d15) this.d;
                q5e q5eVar = (q5e) this.e;
                yed yedVar = (yed) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    j00Var.a(Boolean.FALSE, tL_error2.text);
                    d15Var.f = false;
                    return;
                }
                byte b = 0;
                if (!(yedVar instanceof afd)) {
                    j00Var.a(Boolean.FALSE, "NO_PAYMENT_FORM");
                    d15Var.f = false;
                    return;
                } else {
                    z6e z6eVar = new z6e();
                    z6eVar.form_id = ((afd) yedVar).form_id;
                    z6eVar.invoice = q5eVar.invoice;
                    g15Var.getConnectionsManager().sendRequestTyped(z6eVar, new lc(b), new p((Object) g15Var, (Object) d15Var, (Object) j00Var, (byte) 10));
                    return;
                }
            case 2:
                c cVar = (c) this.b;
                ha5 ha5Var = (ha5) this.c;
                String str6 = (String) this.d;
                Runnable runnable = (Runnable) this.e;
                zhd zhdVar = (zhd) obj;
                if (zhdVar != null) {
                    try {
                        ha5Var.b = Long.parseLong(twh.c(zhdVar.response.data).getString("balance"));
                        if (cVar.R.get(str6) == ha5Var) {
                            cVar.F0(ha5Var);
                            cVar.Z();
                        }
                    } catch (Exception e) {
                        c.p("failed to get balance of " + str6, e);
                    }
                }
                runnable.run();
                return;
            case 3:
                ((c) this.b).k0((oa5) this.c, true, new ew0(this.d, obj2, this.e, obj, (byte) 5));
                return;
            case 4:
                c cVar2 = (c) this.b;
                av1 av1Var = (av1) this.c;
                oa5 oa5Var = (oa5) this.d;
                byte[] bArr5 = (byte[]) this.e;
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
                    av1Var.a(str);
                    return;
                }
                int size = vector.objects.size();
                if (size != 3) {
                    c.o("enable backup: expected three backup holders");
                    av1Var.a("INVALID_BACKUP_HOLDERS_COUNT");
                    return;
                }
                byte[][] bArr6 = new byte[size][];
                try {
                    d = oa5Var.d();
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
                } catch (Exception e3) {
                    e = e3;
                    str2 = "NULL_ERROR";
                    bArr = d;
                    bArr2 = null;
                    bArr3 = null;
                    try {
                        c.p("enable backup", e);
                        av1Var.a(e.getMessage() == null ? str2 : e.getMessage());
                        byte b2 = 0;
                        if (bArr != null) {
                        }
                        if (bArr2 != null) {
                        }
                        if (bArr3 != null) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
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
                } catch (Throwable th3) {
                    th = th3;
                    bArr = d;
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
                try {
                    bArr3 = c.x0(bArr2, new SecureRandom());
                    try {
                        try {
                        } catch (Exception e4) {
                            e = e4;
                            str2 = "NULL_ERROR";
                        }
                        try {
                            if (y21.a) {
                                c = 2;
                                byte[] bArr7 = new byte[215];
                                try {
                                    int length2 = bArr3.length;
                                    c2 = 1;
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
                                    c.V("enable backup: diagnostics sharesReconstructPaddedMnemonic=" + Arrays.equals(bArr2, bArr7));
                                    Arrays.fill(bArr7, (byte) 0);
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                            } else {
                                c = 2;
                                c2 = 1;
                            }
                            int i5 = 0;
                            while (i5 < size) {
                                cjd cjdVar = (cjd) vector.objects.get(i5);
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
                                                long key_from_public_key = ConferenceCall.key_from_public_key(cjdVar.public_key);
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
                                                        lArr[c2] = l3;
                                                        lArr[c] = l2;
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
                                                        lArr2[c2] = l3;
                                                        lArr2[c] = l2;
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
                                            Arrays.fill(bArr4, (byte) 0);
                                        }
                                        serializedData.cleanup();
                                        Long[] lArr222 = new Long[3];
                                        lArr222[0] = l;
                                        lArr222[c2] = l3;
                                        lArr222[c] = l2;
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
                                } catch (Throwable th11) {
                                    th = th11;
                                    serializedData = serializedData2;
                                    bArr4 = null;
                                }
                            }
                            byte[][] bArr11 = bArr6;
                            byte b4 = 0;
                            Arrays.fill(d, (byte) 0);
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
                                    c.o("part " + i10 + " is null");
                                    av1Var.a("PART_" + i10 + "_NULL");
                                    return;
                                }
                            }
                            tbe tbeVar = new tbe();
                            tbeVar.parts = new ArrayList<>();
                            tbeVar.parts = new ArrayList<>(Arrays.asList(bArr11));
                            tbeVar.new_public_key = bArr5;
                            cVar2.k0(oa5Var, false, new p((Object) cVar2, (Object) av1Var, (Object) tbeVar, (byte) 17));
                            return;
                        } catch (Exception e5) {
                            e = e5;
                            bArr = d;
                            c.p("enable backup", e);
                            av1Var.a(e.getMessage() == null ? str2 : e.getMessage());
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
                        bArr = d;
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
                    bArr3 = null;
                    c.p("enable backup", e);
                    av1Var.a(e.getMessage() == null ? str2 : e.getMessage());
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
                d8f d8fVar = (d8f) this.b;
                d8f d8fVar2 = (d8f) this.c;
                byte[] bArr12 = (byte[]) this.d;
                w2c w2cVar = (w2c) this.e;
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj;
                String str8 = (String) obj2;
                if (importedWalletProof == null) {
                    d8fVar.a(str8 != null ? str8 : "NULL_ERROR");
                    d8fVar2.a(null);
                    return;
                }
                ece eceVar = new ece();
                o9c o9cVar = new o9c();
                o9cVar.public_key = importedWalletProof.publicKey;
                o9cVar.anchor_public_key = bArr12;
                y1d y1dVar = new y1d();
                o9cVar.proof = y1dVar;
                y1dVar.signature = importedWalletProof.signature;
                y1dVar.timestamp = importedWalletProof.timestamp;
                eceVar.wallet = o9cVar;
                eceVar.password = w2cVar;
                d8fVar2.a(eceVar);
                return;
            case 6:
                ga5 ga5Var = (ga5) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                String str9 = (String) this.d;
                w7f w7fVar = (w7f) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str10 = (String) obj2;
                if (wallettransaction != null) {
                    wallettransaction.nft = nftitem;
                    wallettransaction.comment = str9;
                    wallettransaction.date = ConnectionsManager.getInstance(ga5Var.h.a).getCurrentTime();
                }
                if (ga5Var.a) {
                    return;
                }
                w7fVar.a(wallettransaction, str10);
                return;
            case 7:
                b bVar = (b) this.b;
                String str11 = (String) this.d;
                String str12 = (String) this.c;
                String str13 = (String) this.e;
                d2d d2dVar = (d2d) obj;
                bVar.getClass();
                if (d2dVar == null || d2dVar.user_id == 0 || gj7.w1(bVar.n.a).b2(Long.valueOf(d2dVar.user_id)) == null) {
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
                        wallettransactionpeeruser.user_id = d2dVar.user_id;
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
                sc5 sc5Var = (sc5) this.b;
                pc5 pc5Var = (pc5) this.c;
                oa5 oa5Var2 = (oa5) this.d;
                aa5 aa5Var = (aa5) this.e;
                String str14 = (String) obj;
                String str15 = (String) obj2;
                if (str14 != null) {
                    try {
                        if (sc5Var.A(pc5Var) && !sc5Var.i(pc5Var)) {
                            sc5Var.y(pc5Var, oa5Var2, new JSONObject().put("internalBoc", str14), -1, null, aa5Var);
                            return;
                        }
                    } catch (JSONException e7) {
                        sc5Var.y(pc5Var, oa5Var2, null, 0, sc5.h("sign message response", e7), aa5Var);
                        return;
                    }
                }
                if (str15 == null) {
                    str15 = "Request expired or wallet changed";
                }
                sc5Var.y(pc5Var, oa5Var2, null, 0, str15, aa5Var);
                return;
            case 9:
                sc5 sc5Var2 = (sc5) this.b;
                pc5 pc5Var2 = (pc5) this.c;
                oa5 oa5Var3 = (oa5) this.d;
                d8f d8fVar3 = (d8f) this.e;
                fce fceVar = (fce) obj;
                String str16 = (String) obj2;
                if (fceVar != null && str16 == null && sc5Var2.A(pc5Var2) && !sc5Var2.i(pc5Var2)) {
                    Utilities.e.b(new i35((Object) sc5Var2, (Object) fceVar, (Object) pc5Var2, (Object) d8fVar3, (Object) oa5Var3, (byte) 3));
                    return;
                }
                if (str16 == null) {
                    str16 = "Transfer unavailable or request expired";
                }
                sc5Var2.y(pc5Var2, oa5Var3, null, 0, str16, d8fVar3);
                return;
            case 10:
                aa5 aa5Var2 = (aa5) this.b;
                oa5 oa5Var4 = (oa5) this.c;
                pc5 pc5Var3 = (pc5) this.d;
                kc5 kc5Var = (kc5) this.e;
                ijd ijdVar = (ijd) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (ijdVar == null || tL_error4 != null) {
                    aa5Var2.a(sc5.z(tL_error4, "registerKey"));
                    return;
                } else {
                    Utilities.e.b(new i35((Object) oa5Var4, (Object) pc5Var3, (Object) ijdVar, (Object) aa5Var2, (Object) kc5Var, (byte) 5));
                    return;
                }
            case 11:
                sy6 sy6Var = (sy6) this.b;
                qy6 qy6Var = (qy6) this.c;
                ry6 ry6Var = (ry6) this.d;
                d8f d8fVar4 = (d8f) this.e;
                ecd ecdVar = (ecd) obj;
                sy6Var.V1.remove(qy6Var);
                if (ry6Var == null) {
                    ry6Var = new ry6();
                }
                ArrayList arrayList2 = ry6Var.a;
                if (ecdVar instanceof fcd) {
                    fcd fcdVar = (fcd) ecdVar;
                    arrayList2.addAll(fcdVar.stickers);
                    ry6Var.b = (fcdVar.flags & 1) != 0 ? Integer.valueOf(fcdVar.next_offset) : null;
                }
                sy6Var.W1.put(qy6Var, ry6Var);
                d8fVar4.a(arrayList2);
                return;
            case 12:
                sy6 sy6Var2 = (sy6) this.b;
                String str17 = (String) this.d;
                d8f d8fVar5 = (d8f) this.c;
                x7c x7cVar = (x7c) this.e;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj2;
                sy6Var2.M0.remove(str17);
                if (d8fVar5 != null) {
                    d8fVar5.a(tL_messages_stickerSet);
                }
                if (tL_messages_stickerSet != null) {
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        sy6Var2.M.k(stickerSet.id, tL_messages_stickerSet);
                        sy6Var2.R.put(tL_messages_stickerSet.set.short_name.toLowerCase(), tL_messages_stickerSet);
                        if (x7cVar instanceof b8c) {
                            sy6Var2.S = tL_messages_stickerSet;
                            sy6Var2.T = tL_messages_stickerSet;
                        }
                    }
                    sy6Var2.Z1(tL_messages_stickerSet);
                    sy6Var2.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet.set.id), tL_messages_stickerSet);
                    return;
                }
                return;
            case 13:
                gu7 gu7Var = (gu7) this.b;
                String str18 = (String) this.d;
                jg7 jg7Var = (jg7) this.c;
                Activity activity = (Activity) this.e;
                Boolean bool = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool.booleanValue()) {
                        gu7Var.a().m(str18, true);
                    }
                    jg7Var.run();
                    e21.o(activity, str18, false, null);
                    return;
                }
                return;
            case 14:
                ze zeVar = (ze) this.b;
                qb5 qb5Var = (qb5) this.c;
                String str19 = (String) this.d;
                wie wieVar2 = (wie) this.e;
                zeVar.dismiss();
                if (emb.d(hqb.b, (TLEnumObject) obj)) {
                    qb5Var.run();
                    return;
                }
                dz0 dz0Var = hz7.a;
                if (dz0Var != null) {
                    dz0Var.dismiss();
                    hz7.a = null;
                }
                hz7.a().I(R.raw.error, ki6.M0(2131753083, null), TextUtils.isEmpty(str19) ? ki6.M0(2131753084, null) : nm.Q2(aje.u0(aje.pj, wieVar2), ki6.a0(null, null, 2131753085, str19))).j();
                return;
            case 15:
                c3b c3bVar = (c3b) this.b;
                d21 d21Var = (d21) this.c;
                z35 z35Var = (z35) this.d;
                d0b d0bVar = (d0b) this.e;
                rfd rfdVar = (rfd) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (rfdVar != null) {
                    d0bVar.a(rfdVar);
                    return;
                } else {
                    d21Var.b();
                    (z35Var != null ? new u41(z35Var.c, c3bVar.K0) : c3bVar.i()).g0(tL_error5, false);
                    return;
                }
            case 16:
                c3b c3bVar2 = (c3b) this.b;
                w7f w7fVar2 = (w7f) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                Runnable runnable2 = (Runnable) this.e;
                ezc ezcVar2 = (ezc) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (ezcVar2 == null) {
                    if (tL_error6 != null) {
                        if ("STARGIFT_CRAFT_UNAVAILABLE".equalsIgnoreCase(tL_error6.text)) {
                            alertDialog$Builder = new AlertDialog$Builder(0, new x73(), c3bVar2.getContext());
                            alertDialog$Builder.a.V = ki6.M0(2131749618, null);
                            alertDialog$Builder.a.X = nm.X2(ki6.M0(2131749620, null));
                        } else {
                            String str20 = tL_error6.text;
                            if (str20 == null || !str20.startsWith("STARGIFT_CRAFT_TOO_EARLY_")) {
                                c3bVar2.i().g0(tL_error6, false);
                                runnable2.run();
                                return;
                            } else {
                                long parseLong = Long.parseLong(tL_error6.text.substring(25)) + ConnectionsManager.getInstance(c3bVar2.a).getCurrentTime();
                                alertDialog$Builder = new AlertDialog$Builder(0, new x73(), c3bVar2.getContext());
                                alertDialog$Builder.a.V = ki6.M0(2131749618, null);
                                alertDialog$Builder.a.X = nm.X2(ki6.a0(null, null, 2131749619, ki6.x(parseLong, true)));
                            }
                        }
                        h50.v(null, 2131747396, alertDialog$Builder, null);
                        runnable2.run();
                        return;
                    }
                    return;
                }
                ArrayList z0 = gj7.z0(ezcVar2, gwc.class);
                int size3 = z0.size();
                int i13 = 0;
                while (true) {
                    if (i13 < size3) {
                        Object obj4 = z0.get(i13);
                        i13++;
                        TLRPC.Message message = ((gwc) obj4).message;
                        if (message != null && (message.action instanceof gec)) {
                            xa7Var = new xa7(c3bVar2.a, message, false, false);
                        }
                    } else {
                        xa7Var = null;
                    }
                }
                gj7.w1(c3bVar2.a).f4(ezcVar2, false);
                if (xa7Var != null) {
                    TL_stars.StarGift starGift = ((gec) xa7Var.k.action).gift;
                    w7fVar2.a(starGift, new k0b((Object) c3bVar2, (Object) xa7Var, (Object) arrayList3, (Object) starGift, (byte) 2));
                    return;
                }
                w7fVar2.a(null, null);
                o5b.v(c3bVar2.a, false).L();
                f5b D = o5b.v(c3bVar2.a, false).D(b6f.h(c3bVar2.a).e(), false);
                if (D != null) {
                    D.m(arrayList3, null);
                    return;
                }
                return;
            case 17:
                boolean[] zArr = (boolean[]) this.b;
                fs7[] fs7VarArr = (fs7[]) this.c;
                wie wieVar3 = (wie) this.d;
                vxa vxaVar = (vxa) this.e;
                String str21 = (String) obj;
                String str22 = (String) obj2;
                zArr[0] = false;
                if (str22 != null) {
                    new u41(fs7VarArr[0].H, wieVar3).f0(str22, false);
                    return;
                }
                vxaVar.setPadding(nm.M(19.0f), nm.M(9.0f), nm.M(15.0f), nm.M(8.0f));
                SpannableString spannableString = new SpannableString(str21);
                she sheVar = new she();
                sheVar.a |= 256;
                spannableString.setSpan(new the(sheVar, 0), 0, spannableString.length(), 33);
                vxaVar.setText(spannableString);
                vxaVar.setTextIsSelectable(true);
                vxaVar.setOnClickListener(null);
                vxaVar.setStateListAnimator(null);
                if (vxaVar.d || vxaVar.f) {
                    return;
                }
                vxaVar.e = true;
                if (vxaVar.getLayout() == null || vxaVar.isLayoutRequested()) {
                    return;
                }
                vxaVar.c((vxaVar.getWidth() / 2.0f) - vxaVar.getPaddingLeft(), ((vxaVar.getHeight() / 2.0f) - vxaVar.getPaddingTop()) + vxaVar.getScrollY());
                return;
            default:
                ((wrf) this.b).p0((c) this.c, (qzc) this.e, (String) this.d, (TL_wallet.walletTransaction) obj, (String) obj2);
                return;
        }
    }

    public /* synthetic */ ew0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ ew0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = str;
        this.c = obj2;
        this.e = obj3;
    }
}
