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
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class tv0 implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ tv0(m3g m3gVar, c cVar, s8d s8dVar, String str) {
        this.a = (byte) 18;
        this.b = m3gVar;
        this.c = cVar;
        this.e = s8dVar;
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
    @Override // rjf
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
        z77 z77Var;
        str = "NULL_ERROR";
        int i2 = 0;
        switch (this.a) {
            case 0:
                ww0 ww0Var = (ww0) this.b;
                uw0 uw0Var = (uw0) this.c;
                String str5 = (String) this.d;
                s8d s8dVar = (s8d) this.e;
                g8d g8dVar = (g8d) obj;
                jxb jxbVar = (jxb) obj2;
                if (g8dVar == null) {
                    wue wueVar = ww0Var.e;
                    if (jxbVar != null) {
                        new j41(ww0Var, wueVar).f0(jxbVar, false);
                        ww0Var.u(uw0Var, "requested_chat_failed", ww0.x(str5, "req_id"));
                        return;
                    } else {
                        new j41(ww0Var, wueVar).g0("UNKNOWN_BUTTON", false);
                        ww0Var.u(uw0Var, "requested_chat_failed", ww0.x(str5, "req_id"));
                        return;
                    }
                }
                gg7.w1(ww0Var.Q).d4(g8dVar, false);
                ww0Var.u(uw0Var, "requested_chat_sent", ww0.x(str5, "req_id"));
                long j = ww0Var.b0.id;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", s8dVar.id);
                xv0 xv0Var = new xv0(ww0Var, bundle, s8dVar, j);
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(xv0Var);
                }
                aw0 aw0Var = ww0Var.c;
                if (aw0Var != null) {
                    aw0Var.e();
                    return;
                }
                return;
            case 1:
                ry4 ry4Var = (ry4) this.b;
                f00 f00Var = (f00) this.c;
                oy4 oy4Var = (oy4) this.d;
                ohe oheVar = (ohe) this.e;
                hqd hqdVar = (hqd) obj;
                jxb jxbVar2 = (jxb) obj2;
                if (jxbVar2 != null) {
                    f00Var.a(Boolean.FALSE, jxbVar2.text);
                    oy4Var.f = false;
                    return;
                }
                byte b = 0;
                if (!(hqdVar instanceof jqd)) {
                    f00Var.a(Boolean.FALSE, "NO_PAYMENT_FORM");
                    oy4Var.f = false;
                    return;
                } else {
                    xie xieVar = new xie();
                    xieVar.form_id = ((jqd) hqdVar).form_id;
                    xieVar.invoice = oheVar.invoice;
                    ry4Var.getConnectionsManager().sendRequestTyped(xieVar, new mc(b), new p((Object) ry4Var, (Object) oy4Var, (Object) f00Var, (byte) 10));
                    return;
                }
            case 2:
                c cVar = (c) this.b;
                o75 o75Var = (o75) this.c;
                String str6 = (String) this.d;
                Runnable runnable = (Runnable) this.e;
                otd otdVar = (otd) obj;
                if (otdVar != null) {
                    try {
                        o75Var.b = Long.parseLong(l8i.c(otdVar.response.data).getString("balance"));
                        if (cVar.R.get(str6) == o75Var) {
                            cVar.F0(o75Var);
                            cVar.Z();
                        }
                    } catch (Exception e) {
                        c.p("failed to get balance of " + str6, e);
                    }
                }
                runnable.run();
                return;
            case 3:
                ((c) this.b).k0((v75) this.c, true, new tv0(this.d, obj2, this.e, obj, (byte) 5));
                return;
            case 4:
                c cVar2 = (c) this.b;
                mw1 mw1Var = (mw1) this.c;
                v75 v75Var = (v75) this.d;
                byte[] bArr5 = (byte[]) this.e;
                Vector vector = (Vector) obj;
                jxb jxbVar3 = (jxb) obj2;
                if (vector == null) {
                    if (jxbVar3 == null || (str3 = jxbVar3.text) == null) {
                        str3 = "NULL_ERROR";
                    }
                    c.o("enable backup: didnt get backup holders: ".concat(str3));
                    if (jxbVar3 != null && (str4 = jxbVar3.text) != null) {
                        str = str4;
                    }
                    mw1Var.a(str);
                    return;
                }
                int size = vector.objects.size();
                if (size != 3) {
                    c.o("enable backup: expected three backup holders");
                    mw1Var.a("INVALID_BACKUP_HOLDERS_COUNT");
                    return;
                }
                byte[][] bArr6 = new byte[size][];
                try {
                    d = v75Var.d();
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
                        mw1Var.a(e.getMessage() == null ? str2 : e.getMessage());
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
                            if (n21.a) {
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
                                uud uudVar = (uud) vector.objects.get(i5);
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
                                                long key_from_public_key = ConferenceCall.key_from_public_key(uudVar.public_key);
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
                                    mw1Var.a("PART_" + i10 + "_NULL");
                                    return;
                                }
                            }
                            rne rneVar = new rne();
                            rneVar.parts = new ArrayList<>();
                            rneVar.parts = new ArrayList<>(Arrays.asList(bArr11));
                            rneVar.new_public_key = bArr5;
                            cVar2.k0(v75Var, false, new p((Object) cVar2, (Object) mw1Var, (Object) rneVar, (byte) 17));
                            return;
                        } catch (Exception e5) {
                            e = e5;
                            bArr = d;
                            c.p("enable backup", e);
                            mw1Var.a(e.getMessage() == null ? str2 : e.getMessage());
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
                    mw1Var.a(e.getMessage() == null ? str2 : e.getMessage());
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
                yjf yjfVar = (yjf) this.b;
                yjf yjfVar2 = (yjf) this.c;
                byte[] bArr12 = (byte[]) this.d;
                r0c r0cVar = (r0c) this.e;
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj;
                String str8 = (String) obj2;
                if (importedWalletProof == null) {
                    yjfVar.a(str8 != null ? str8 : "NULL_ERROR");
                    yjfVar2.a(null);
                    return;
                }
                boe boeVar = new boe();
                j8c j8cVar = new j8c();
                j8cVar.public_key = importedWalletProof.publicKey;
                j8cVar.anchor_public_key = bArr12;
                ybd ybdVar = new ybd();
                j8cVar.proof = ybdVar;
                ybdVar.signature = importedWalletProof.signature;
                ybdVar.timestamp = importedWalletProof.timestamp;
                boeVar.wallet = j8cVar;
                boeVar.password = r0cVar;
                yjfVar2.a(boeVar);
                return;
            case 6:
                n75 n75Var = (n75) this.b;
                wud wudVar = (wud) this.c;
                String str9 = (String) this.d;
                rjf rjfVar = (rjf) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str10 = (String) obj2;
                if (wallettransaction != null) {
                    wallettransaction.nft = wudVar;
                    wallettransaction.comment = str9;
                    wallettransaction.date = ConnectionsManager.getInstance(n75Var.h.a).getCurrentTime();
                }
                if (n75Var.a) {
                    return;
                }
                rjfVar.a(wallettransaction, str10);
                return;
            case 7:
                b bVar = (b) this.b;
                String str11 = (String) this.d;
                String str12 = (String) this.c;
                String str13 = (String) this.e;
                mcd mcdVar = (mcd) obj;
                bVar.getClass();
                if (mcdVar == null || mcdVar.user_id == 0 || gg7.w1(bVar.n.a).b2(Long.valueOf(mcdVar.user_id)) == null) {
                    return;
                }
                ArrayList arrayList = bVar.b;
                int size2 = arrayList.size();
                int i12 = 0;
                while (i12 < size2) {
                    Object obj3 = arrayList.get(i12);
                    i12++;
                    TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj3;
                    if (TextUtils.equals(wallettransaction2.id, str11) && (wallettransaction2.peer instanceof ecd)) {
                        lcd lcdVar = new lcd();
                        lcdVar.user_id = mcdVar.user_id;
                        lcdVar.address = str12;
                        lcdVar.domain = str13;
                        wallettransaction2.peer = lcdVar;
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
                aa5 aa5Var = (aa5) this.b;
                x95 x95Var = (x95) this.c;
                v75 v75Var2 = (v75) this.d;
                i75 i75Var = (i75) this.e;
                String str14 = (String) obj;
                String str15 = (String) obj2;
                if (str14 != null) {
                    try {
                        if (aa5Var.A(x95Var) && !aa5Var.i(x95Var)) {
                            aa5Var.y(x95Var, v75Var2, new JSONObject().put("internalBoc", str14), -1, null, i75Var);
                            return;
                        }
                    } catch (JSONException e7) {
                        aa5Var.y(x95Var, v75Var2, null, 0, aa5.h("sign message response", e7), i75Var);
                        return;
                    }
                }
                if (str15 == null) {
                    str15 = "Request expired or wallet changed";
                }
                aa5Var.y(x95Var, v75Var2, null, 0, str15, i75Var);
                return;
            case 9:
                aa5 aa5Var2 = (aa5) this.b;
                x95 x95Var2 = (x95) this.c;
                v75 v75Var3 = (v75) this.d;
                yjf yjfVar3 = (yjf) this.e;
                coe coeVar = (coe) obj;
                String str16 = (String) obj2;
                if (coeVar != null && str16 == null && aa5Var2.A(x95Var2) && !aa5Var2.i(x95Var2)) {
                    Utilities.e.b(new t05((Object) aa5Var2, (Object) coeVar, (Object) x95Var2, (Object) yjfVar3, (Object) v75Var3, (byte) 3));
                    return;
                }
                if (str16 == null) {
                    str16 = "Transfer unavailable or request expired";
                }
                aa5Var2.y(x95Var2, v75Var3, null, 0, str16, yjfVar3);
                return;
            case 10:
                i75 i75Var2 = (i75) this.b;
                v75 v75Var4 = (v75) this.c;
                x95 x95Var3 = (x95) this.d;
                s95 s95Var = (s95) this.e;
                evd evdVar = (evd) obj;
                jxb jxbVar4 = (jxb) obj2;
                if (evdVar == null || jxbVar4 != null) {
                    i75Var2.a(aa5.z(jxbVar4, "registerKey"));
                    return;
                } else {
                    Utilities.e.b(new t05((Object) v75Var4, (Object) x95Var3, (Object) evdVar, (Object) i75Var2, (Object) s95Var, (byte) 5));
                    return;
                }
            case 11:
                cw6 cw6Var = (cw6) this.b;
                aw6 aw6Var = (aw6) this.c;
                bw6 bw6Var = (bw6) this.d;
                yjf yjfVar4 = (yjf) this.e;
                fnd fndVar = (fnd) obj;
                cw6Var.V1.remove(aw6Var);
                if (bw6Var == null) {
                    bw6Var = new bw6();
                }
                ArrayList arrayList2 = bw6Var.a;
                if (fndVar instanceof gnd) {
                    gnd gndVar = (gnd) fndVar;
                    arrayList2.addAll(gndVar.stickers);
                    bw6Var.b = (gndVar.flags & 1) != 0 ? Integer.valueOf(gndVar.next_offset) : null;
                }
                cw6Var.W1.put(aw6Var, bw6Var);
                yjfVar4.a(arrayList2);
                return;
            case 12:
                cw6 cw6Var2 = (cw6) this.b;
                String str17 = (String) this.d;
                yjf yjfVar5 = (yjf) this.c;
                q6c q6cVar = (q6c) this.e;
                dpd dpdVar = (dpd) obj2;
                cw6Var2.M0.remove(str17);
                if (yjfVar5 != null) {
                    yjfVar5.a(dpdVar);
                }
                if (dpdVar != null) {
                    rzc rzcVar = dpdVar.set;
                    if (rzcVar != null) {
                        cw6Var2.M.k(rzcVar.id, dpdVar);
                        cw6Var2.R.put(dpdVar.set.short_name.toLowerCase(), dpdVar);
                        if (q6cVar instanceof w6c) {
                            cw6Var2.S = dpdVar;
                            cw6Var2.T = dpdVar;
                        }
                    }
                    cw6Var2.Z1(dpdVar);
                    cw6Var2.getNotificationCenter().k(67, Long.valueOf(dpdVar.set.id), dpdVar);
                    return;
                }
                return;
            case 13:
                sca scaVar = (sca) this.b;
                String str18 = (String) this.d;
                xc7 xc7Var = (xc7) this.c;
                Activity activity = (Activity) this.e;
                Boolean bool = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool.booleanValue()) {
                        scaVar.j().m(str18, true);
                    }
                    xc7Var.run();
                    j4h.o(activity, str18, false, null);
                    return;
                }
                return;
            case 14:
                bf bfVar = (bf) this.b;
                y85 y85Var = (y85) this.c;
                String str19 = (String) this.d;
                wue wueVar2 = (wue) this.e;
                bfVar.dismiss();
                if (loa.d(flb.b, (TLEnumObject) obj)) {
                    y85Var.run();
                    return;
                }
                sy0 sy0Var = gw7.a;
                if (sy0Var != null) {
                    sy0Var.dismiss();
                    gw7.a = null;
                }
                gw7.a().I(R.raw.error, rf6.M0(2131753083, null), TextUtils.isEmpty(str19) ? rf6.M0(2131753084, null) : pm.Q2(ave.u0(ave.pj, wueVar2), rf6.a0(null, null, 2131753085, str19))).j();
                return;
            case 15:
                zxa zxaVar = (zxa) this.b;
                t11 t11Var = (t11) this.c;
                i15 i15Var = (i15) this.d;
                kva kvaVar = (kva) this.e;
                drd drdVar = (drd) obj;
                jxb jxbVar5 = (jxb) obj2;
                if (drdVar != null) {
                    kvaVar.a(drdVar);
                    return;
                } else {
                    t11Var.b();
                    (i15Var != null ? new j41(i15Var.c, zxaVar.K0) : zxaVar.j()).f0(jxbVar5, false);
                    return;
                }
            case 16:
                zxa zxaVar2 = (zxa) this.b;
                rjf rjfVar2 = (rjf) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                Runnable runnable2 = (Runnable) this.e;
                g8d g8dVar2 = (g8d) obj;
                jxb jxbVar6 = (jxb) obj2;
                if (g8dVar2 == null) {
                    if (jxbVar6 != null) {
                        if ("STARGIFT_CRAFT_UNAVAILABLE".equalsIgnoreCase(jxbVar6.text)) {
                            alertDialog$Builder = new AlertDialog$Builder(0, new j63(), zxaVar2.getContext());
                            alertDialog$Builder.a.V = rf6.M0(2131749618, null);
                            alertDialog$Builder.a.X = pm.X2(rf6.M0(2131749620, null));
                        } else {
                            String str20 = jxbVar6.text;
                            if (str20 == null || !str20.startsWith("STARGIFT_CRAFT_TOO_EARLY_")) {
                                zxaVar2.j().f0(jxbVar6, false);
                                runnable2.run();
                                return;
                            } else {
                                long parseLong = Long.parseLong(jxbVar6.text.substring(25)) + ConnectionsManager.getInstance(zxaVar2.a).getCurrentTime();
                                alertDialog$Builder = new AlertDialog$Builder(0, new j63(), zxaVar2.getContext());
                                alertDialog$Builder.a.V = rf6.M0(2131749618, null);
                                alertDialog$Builder.a.X = pm.X2(rf6.a0(null, null, 2131749619, rf6.x(parseLong, true)));
                            }
                        }
                        c50.v(null, 2131747363, alertDialog$Builder, null);
                        runnable2.run();
                        return;
                    }
                    return;
                }
                ArrayList z0 = gg7.z0(g8dVar2, h5d.class);
                int size3 = z0.size();
                int i13 = 0;
                while (true) {
                    if (i13 < size3) {
                        Object obj4 = z0.get(i13);
                        i13++;
                        fac facVar = ((h5d) obj4).message;
                        if (facVar != null && (facVar.action instanceof ldc)) {
                            z77Var = new z77(zxaVar2.a, facVar, false, false);
                        }
                    } else {
                        z77Var = null;
                    }
                }
                gg7.w1(zxaVar2.a).d4(g8dVar2, false);
                if (z77Var != null) {
                    fwc fwcVar = ((ldc) z77Var.k.action).gift;
                    rjfVar2.a(fwcVar, new cva((Object) zxaVar2, (Object) z77Var, (Object) arrayList3, (Object) fwcVar, (byte) 3));
                    return;
                }
                rjfVar2.a(null, null);
                l0b.v(zxaVar2.a, false).L();
                c0b D = l0b.v(zxaVar2.a, false).D(zhf.h(zxaVar2.a).e(), false);
                if (D != null) {
                    D.m(arrayList3, null);
                    return;
                }
                return;
            case 17:
                boolean[] zArr = (boolean[]) this.b;
                ep7[] ep7VarArr = (ep7[]) this.c;
                wue wueVar3 = (wue) this.d;
                ysa ysaVar = (ysa) this.e;
                String str21 = (String) obj;
                String str22 = (String) obj2;
                zArr[0] = false;
                if (str22 != null) {
                    new j41(ep7VarArr[0].H, wueVar3).g0(str22, false);
                    return;
                }
                ysaVar.setPadding(pm.M(19.0f), pm.M(9.0f), pm.M(15.0f), pm.M(8.0f));
                SpannableString spannableString = new SpannableString(str21);
                qte qteVar = new qte();
                qteVar.a |= 256;
                spannableString.setSpan(new rte(qteVar, 0), 0, spannableString.length(), 33);
                ysaVar.setText(spannableString);
                ysaVar.setTextIsSelectable(true);
                ysaVar.setOnClickListener(null);
                ysaVar.setStateListAnimator(null);
                if (ysaVar.d || ysaVar.f) {
                    return;
                }
                ysaVar.e = true;
                if (ysaVar.getLayout() == null || ysaVar.isLayoutRequested()) {
                    return;
                }
                ysaVar.c((ysaVar.getWidth() / 2.0f) - ysaVar.getPaddingLeft(), ((ysaVar.getHeight() / 2.0f) - ysaVar.getPaddingTop()) + ysaVar.getScrollY());
                return;
            default:
                ((m3g) this.b).o0((c) this.c, (s8d) this.e, (String) this.d, (TL_wallet.walletTransaction) obj, (String) obj2);
                return;
        }
    }

    public /* synthetic */ tv0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ tv0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = str;
        this.c = obj2;
        this.e = obj3;
    }
}
