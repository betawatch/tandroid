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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ew0 implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ew0(pvf pvfVar, c cVar, k2d k2dVar, String str) {
        this.a = (byte) 18;
        this.b = pvfVar;
        this.c = cVar;
        this.e = k2dVar;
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
    @Override // nbf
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
        dc7 dc7Var;
        str = "NULL_ERROR";
        int i2 = 0;
        switch (this.a) {
            case 0:
                hx0 hx0Var = (hx0) this.b;
                fx0 fx0Var = (fx0) this.c;
                String str5 = (String) this.d;
                k2d k2dVar = (k2d) this.e;
                y1d y1dVar = (y1d) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (y1dVar == null) {
                    ule uleVar = hx0Var.e;
                    if (tL_error != null) {
                        new v41(hx0Var, uleVar).g0(tL_error, false);
                        hx0Var.u(fx0Var, "requested_chat_failed", hx0.x(str5, "req_id"));
                        return;
                    } else {
                        new v41(hx0Var, uleVar).f0("UNKNOWN_BUTTON", false);
                        hx0Var.u(fx0Var, "requested_chat_failed", hx0.x(str5, "req_id"));
                        return;
                    }
                }
                mk7.w1(hx0Var.Q).d4(y1dVar, false);
                hx0Var.u(fx0Var, "requested_chat_sent", hx0.x(str5, "req_id"));
                long j = hx0Var.b0.id;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", k2dVar.id);
                iw0 iw0Var = new iw0(hx0Var, bundle, k2dVar, j);
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(iw0Var);
                }
                lw0 lw0Var = hx0Var.c;
                if (lw0Var != null) {
                    lw0Var.j();
                    return;
                }
                return;
            case 1:
                h15 h15Var = (h15) this.b;
                j00 j00Var = (j00) this.c;
                e15 e15Var = (e15) this.d;
                n8e n8eVar = (n8e) this.e;
                shd shdVar = (shd) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    j00Var.a(Boolean.FALSE, tL_error2.text);
                    e15Var.f = false;
                    return;
                }
                byte b = 0;
                if (!(shdVar instanceof uhd)) {
                    j00Var.a(Boolean.FALSE, "NO_PAYMENT_FORM");
                    e15Var.f = false;
                    return;
                } else {
                    w9e w9eVar = new w9e();
                    w9eVar.form_id = ((uhd) shdVar).form_id;
                    w9eVar.invoice = n8eVar.invoice;
                    h15Var.getConnectionsManager().sendRequestTyped(w9eVar, new lc(b), new p((Object) h15Var, (Object) e15Var, (Object) j00Var, (byte) 10));
                    return;
                }
            case 2:
                c cVar = (c) this.b;
                ia5 ia5Var = (ia5) this.c;
                String str6 = (String) this.d;
                Runnable runnable = (Runnable) this.e;
                tkd tkdVar = (tkd) obj;
                if (tkdVar != null) {
                    try {
                        ia5Var.b = Long.parseLong(j0i.c(tkdVar.response.data).getString("balance"));
                        if (cVar.R.get(str6) == ia5Var) {
                            cVar.F0(ia5Var);
                            cVar.Z();
                        }
                    } catch (Exception e) {
                        c.p("failed to get balance of " + str6, e);
                    }
                }
                runnable.run();
                return;
            case 3:
                ((c) this.b).k0((pa5) this.c, true, new ew0(this.d, obj2, this.e, obj, (byte) 5));
                return;
            case 4:
                c cVar2 = (c) this.b;
                ox1 ox1Var = (ox1) this.c;
                pa5 pa5Var = (pa5) this.d;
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
                    ox1Var.a(str);
                    return;
                }
                int size = vector.objects.size();
                if (size != 3) {
                    c.o("enable backup: expected three backup holders");
                    ox1Var.a("INVALID_BACKUP_HOLDERS_COUNT");
                    return;
                }
                byte[][] bArr6 = new byte[size][];
                try {
                    d = pa5Var.d();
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
                        ox1Var.a(e.getMessage() == null ? str2 : e.getMessage());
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
                            if (z21.a) {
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
                                wld wldVar = (wld) vector.objects.get(i5);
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
                                                long key_from_public_key = ConferenceCall.key_from_public_key(wldVar.public_key);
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
                                    ox1Var.a("PART_" + i10 + "_NULL");
                                    return;
                                }
                            }
                            qee qeeVar = new qee();
                            qeeVar.parts = new ArrayList<>();
                            qeeVar.parts = new ArrayList<>(Arrays.asList(bArr11));
                            qeeVar.new_public_key = bArr5;
                            cVar2.k0(pa5Var, false, new p((Object) cVar2, (Object) ox1Var, (Object) qeeVar, (byte) 17));
                            return;
                        } catch (Exception e5) {
                            e = e5;
                            bArr = d;
                            c.p("enable backup", e);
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
                ubf ubfVar = (ubf) this.b;
                ubf ubfVar2 = (ubf) this.c;
                byte[] bArr12 = (byte[]) this.d;
                n5c n5cVar = (n5c) this.e;
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj;
                String str8 = (String) obj2;
                if (importedWalletProof == null) {
                    ubfVar.a(str8 != null ? str8 : "NULL_ERROR");
                    ubfVar2.a(null);
                    return;
                }
                afe afeVar = new afe();
                fcc fccVar = new fcc();
                fccVar.public_key = importedWalletProof.publicKey;
                fccVar.anchor_public_key = bArr12;
                s4d s4dVar = new s4d();
                fccVar.proof = s4dVar;
                s4dVar.signature = importedWalletProof.signature;
                s4dVar.timestamp = importedWalletProof.timestamp;
                afeVar.wallet = fccVar;
                afeVar.password = n5cVar;
                ubfVar2.a(afeVar);
                return;
            case 6:
                ha5 ha5Var = (ha5) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                String str9 = (String) this.d;
                nbf nbfVar = (nbf) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str10 = (String) obj2;
                if (wallettransaction != null) {
                    wallettransaction.nft = nftitem;
                    wallettransaction.comment = str9;
                    wallettransaction.date = ConnectionsManager.getInstance(ha5Var.h.a).getCurrentTime();
                }
                if (ha5Var.a) {
                    return;
                }
                nbfVar.a(wallettransaction, str10);
                return;
            case 7:
                b bVar = (b) this.b;
                String str11 = (String) this.d;
                String str12 = (String) this.c;
                String str13 = (String) this.e;
                x4d x4dVar = (x4d) obj;
                bVar.getClass();
                if (x4dVar == null || x4dVar.user_id == 0 || mk7.w1(bVar.n.a).b2(Long.valueOf(x4dVar.user_id)) == null) {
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
                        wallettransactionpeeruser.user_id = x4dVar.user_id;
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
                uc5 uc5Var = (uc5) this.b;
                rc5 rc5Var = (rc5) this.c;
                pa5 pa5Var2 = (pa5) this.d;
                ca5 ca5Var = (ca5) this.e;
                String str14 = (String) obj;
                String str15 = (String) obj2;
                if (str14 != null) {
                    try {
                        if (uc5Var.A(rc5Var) && !uc5Var.i(rc5Var)) {
                            uc5Var.y(rc5Var, pa5Var2, new JSONObject().put("internalBoc", str14), -1, null, ca5Var);
                            return;
                        }
                    } catch (JSONException e7) {
                        uc5Var.y(rc5Var, pa5Var2, null, 0, uc5.h("sign message response", e7), ca5Var);
                        return;
                    }
                }
                if (str15 == null) {
                    str15 = "Request expired or wallet changed";
                }
                uc5Var.y(rc5Var, pa5Var2, null, 0, str15, ca5Var);
                return;
            case 9:
                uc5 uc5Var2 = (uc5) this.b;
                rc5 rc5Var2 = (rc5) this.c;
                pa5 pa5Var3 = (pa5) this.d;
                ubf ubfVar3 = (ubf) this.e;
                bfe bfeVar = (bfe) obj;
                String str16 = (String) obj2;
                if (bfeVar != null && str16 == null && uc5Var2.A(rc5Var2) && !uc5Var2.i(rc5Var2)) {
                    Utilities.e.b(new j35((Object) uc5Var2, (Object) bfeVar, (Object) rc5Var2, (Object) ubfVar3, (Object) pa5Var3, (byte) 3));
                    return;
                }
                if (str16 == null) {
                    str16 = "Transfer unavailable or request expired";
                }
                uc5Var2.y(rc5Var2, pa5Var3, null, 0, str16, ubfVar3);
                return;
            case 10:
                ca5 ca5Var2 = (ca5) this.b;
                pa5 pa5Var4 = (pa5) this.c;
                rc5 rc5Var3 = (rc5) this.d;
                mc5 mc5Var = (mc5) this.e;
                cmd cmdVar = (cmd) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (cmdVar == null || tL_error4 != null) {
                    ca5Var2.a(uc5.z(tL_error4, "registerKey"));
                    return;
                } else {
                    Utilities.e.b(new j35((Object) pa5Var4, (Object) rc5Var3, (Object) cmdVar, (Object) ca5Var2, (Object) mc5Var, (byte) 5));
                    return;
                }
            case 11:
                zz6 zz6Var = (zz6) this.b;
                xz6 xz6Var = (xz6) this.c;
                yz6 yz6Var = (yz6) this.d;
                ubf ubfVar4 = (ubf) this.e;
                yed yedVar = (yed) obj;
                zz6Var.V1.remove(xz6Var);
                if (yz6Var == null) {
                    yz6Var = new yz6();
                }
                ArrayList arrayList2 = yz6Var.a;
                if (yedVar instanceof zed) {
                    zed zedVar = (zed) yedVar;
                    arrayList2.addAll(zedVar.stickers);
                    yz6Var.b = (zedVar.flags & 1) != 0 ? Integer.valueOf(zedVar.next_offset) : null;
                }
                zz6Var.W1.put(xz6Var, yz6Var);
                ubfVar4.a(arrayList2);
                return;
            case 12:
                zz6 zz6Var2 = (zz6) this.b;
                String str17 = (String) this.d;
                ubf ubfVar5 = (ubf) this.c;
                oac oacVar = (oac) this.e;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj2;
                zz6Var2.M0.remove(str17);
                if (ubfVar5 != null) {
                    ubfVar5.a(tL_messages_stickerSet);
                }
                if (tL_messages_stickerSet != null) {
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        zz6Var2.M.k(stickerSet.id, tL_messages_stickerSet);
                        zz6Var2.R.put(tL_messages_stickerSet.set.short_name.toLowerCase(), tL_messages_stickerSet);
                        if (oacVar instanceof sac) {
                            zz6Var2.S = tL_messages_stickerSet;
                            zz6Var2.T = tL_messages_stickerSet;
                        }
                    }
                    zz6Var2.Z1(tL_messages_stickerSet);
                    zz6Var2.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet.set.id), tL_messages_stickerSet);
                    return;
                }
                return;
            case 13:
                ov7 ov7Var = (ov7) this.b;
                String str18 = (String) this.d;
                kh7 kh7Var = (kh7) this.c;
                Activity activity = (Activity) this.e;
                Boolean bool = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool.booleanValue()) {
                        ov7Var.d().m(str18, true);
                    }
                    kh7Var.run();
                    f21.o(activity, str18, false, null);
                    return;
                }
                return;
            case 14:
                ze zeVar = (ze) this.b;
                sb5 sb5Var = (sb5) this.c;
                String str19 = (String) this.d;
                ule uleVar2 = (ule) this.e;
                zeVar.dismiss();
                if (mob.d(psb.b, (TLEnumObject) obj)) {
                    sb5Var.run();
                    return;
                }
                dz0 dz0Var = n08.a;
                if (dz0Var != null) {
                    dz0Var.dismiss();
                    n08.a = null;
                }
                n08.a().I(R.raw.error, fj6.M0(2131753083, null), TextUtils.isEmpty(str19) ? fj6.M0(2131753084, null) : nm.Q2(yle.u0(yle.pj, uleVar2), fj6.a0(null, null, 2131753085, str19))).j();
                return;
            case 15:
                v4b v4bVar = (v4b) this.b;
                e21 e21Var = (e21) this.c;
                a45 a45Var = (a45) this.d;
                z1b z1bVar = (z1b) this.e;
                lid lidVar = (lid) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (lidVar != null) {
                    z1bVar.a(lidVar);
                    return;
                } else {
                    e21Var.b();
                    (a45Var != null ? new v41(a45Var.c, v4bVar.K0) : v4bVar.i()).g0(tL_error5, false);
                    return;
                }
            case 16:
                v4b v4bVar2 = (v4b) this.b;
                nbf nbfVar2 = (nbf) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                Runnable runnable2 = (Runnable) this.e;
                y1d y1dVar2 = (y1d) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (y1dVar2 == null) {
                    if (tL_error6 != null) {
                        if ("STARGIFT_CRAFT_UNAVAILABLE".equalsIgnoreCase(tL_error6.text)) {
                            alertDialog$Builder = new AlertDialog$Builder(0, new y73(), v4bVar2.getContext());
                            alertDialog$Builder.a.V = fj6.M0(2131749618, null);
                            alertDialog$Builder.a.X = nm.X2(fj6.M0(2131749620, null));
                        } else {
                            String str20 = tL_error6.text;
                            if (str20 == null || !str20.startsWith("STARGIFT_CRAFT_TOO_EARLY_")) {
                                v4bVar2.i().g0(tL_error6, false);
                                runnable2.run();
                                return;
                            } else {
                                long parseLong = Long.parseLong(tL_error6.text.substring(25)) + ConnectionsManager.getInstance(v4bVar2.a).getCurrentTime();
                                alertDialog$Builder = new AlertDialog$Builder(0, new y73(), v4bVar2.getContext());
                                alertDialog$Builder.a.V = fj6.M0(2131749618, null);
                                alertDialog$Builder.a.X = nm.X2(fj6.a0(null, null, 2131749619, fj6.x(parseLong, true)));
                            }
                        }
                        h50.v(null, 2131747363, alertDialog$Builder, null);
                        runnable2.run();
                        return;
                    }
                    return;
                }
                ArrayList z0 = mk7.z0(y1dVar2, zyc.class);
                int size3 = z0.size();
                int i13 = 0;
                while (true) {
                    if (i13 < size3) {
                        Object obj4 = z0.get(i13);
                        i13++;
                        TLRPC.Message message = ((zyc) obj4).message;
                        if (message != null && (message.action instanceof ygc)) {
                            dc7Var = new dc7(v4bVar2.a, message, false, false);
                        }
                    } else {
                        dc7Var = null;
                    }
                }
                mk7.w1(v4bVar2.a).d4(y1dVar2, false);
                if (dc7Var != null) {
                    TL_stars.StarGift starGift = ((ygc) dc7Var.k.action).gift;
                    nbfVar2.a(starGift, new p1b(v4bVar2, dc7Var, arrayList3, starGift, (byte) 3));
                    return;
                }
                nbfVar2.a(null, null);
                h7b.v(v4bVar2.a, false).L();
                y6b D = h7b.v(v4bVar2.a, false).D(t9f.h(v4bVar2.a).e(), false);
                if (D != null) {
                    D.m(arrayList3, null);
                    return;
                }
                return;
            case 17:
                boolean[] zArr = (boolean[]) this.b;
                kt7[] kt7VarArr = (kt7[]) this.c;
                ule uleVar3 = (ule) this.d;
                qza qzaVar = (qza) this.e;
                String str21 = (String) obj;
                String str22 = (String) obj2;
                zArr[0] = false;
                if (str22 != null) {
                    new v41(kt7VarArr[0].H, uleVar3).f0(str22, false);
                    return;
                }
                qzaVar.setPadding(nm.M(19.0f), nm.M(9.0f), nm.M(15.0f), nm.M(8.0f));
                SpannableString spannableString = new SpannableString(str21);
                oke okeVar = new oke();
                okeVar.a |= 256;
                spannableString.setSpan(new pke(okeVar, 0), 0, spannableString.length(), 33);
                qzaVar.setText(spannableString);
                qzaVar.setTextIsSelectable(true);
                qzaVar.setOnClickListener(null);
                qzaVar.setStateListAnimator(null);
                if (qzaVar.d || qzaVar.f) {
                    return;
                }
                qzaVar.e = true;
                if (qzaVar.getLayout() == null || qzaVar.isLayoutRequested()) {
                    return;
                }
                qzaVar.c((qzaVar.getWidth() / 2.0f) - qzaVar.getPaddingLeft(), ((qzaVar.getHeight() / 2.0f) - qzaVar.getPaddingTop()) + qzaVar.getScrollY());
                return;
            default:
                ((pvf) this.b).p0((c) this.c, (k2d) this.e, (String) this.d, (TL_wallet.walletTransaction) obj, (String) obj2);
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
