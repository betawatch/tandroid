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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pv0 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ pv0(j3g j3gVar, c cVar, w8d w8dVar, String str) {
        this.a = (byte) 18;
        this.b = j3gVar;
        this.c = cVar;
        this.e = w8dVar;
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
    @Override // qjf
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
        n57 n57Var;
        str = "NULL_ERROR";
        int i2 = 0;
        switch (this.a) {
            case 0:
                sw0 sw0Var = (sw0) this.b;
                qw0 qw0Var = (qw0) this.c;
                String str5 = (String) this.d;
                w8d w8dVar = (w8d) this.e;
                k8d k8dVar = (k8d) obj;
                bvb bvbVar = (bvb) obj2;
                if (k8dVar == null) {
                    ave aveVar = sw0Var.e;
                    if (bvbVar != null) {
                        new d41(sw0Var, aveVar).f0(bvbVar, false);
                        sw0Var.u(qw0Var, "requested_chat_failed", sw0.x(str5, "req_id"));
                        return;
                    } else {
                        new d41(sw0Var, aveVar).g0("UNKNOWN_BUTTON", false);
                        sw0Var.u(qw0Var, "requested_chat_failed", sw0.x(str5, "req_id"));
                        return;
                    }
                }
                rd7.w1(sw0Var.Q).d4(k8dVar, false);
                sw0Var.u(qw0Var, "requested_chat_sent", sw0.x(str5, "req_id"));
                long j = sw0Var.b0.id;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", w8dVar.id);
                tv0 tv0Var = new tv0(sw0Var, bundle, w8dVar, j);
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(tv0Var);
                }
                wv0 wv0Var = sw0Var.c;
                if (wv0Var != null) {
                    wv0Var.h();
                    return;
                }
                return;
            case 1:
                xw4 xw4Var = (xw4) this.b;
                e00 e00Var = (e00) this.c;
                uw4 uw4Var = (uw4) this.d;
                whe wheVar = (whe) this.e;
                mqd mqdVar = (mqd) obj;
                bvb bvbVar2 = (bvb) obj2;
                if (bvbVar2 != null) {
                    e00Var.a(Boolean.FALSE, bvbVar2.text);
                    uw4Var.f = false;
                    return;
                }
                byte b = 0;
                if (!(mqdVar instanceof oqd)) {
                    e00Var.a(Boolean.FALSE, "NO_PAYMENT_FORM");
                    uw4Var.f = false;
                    return;
                } else {
                    fje fjeVar = new fje();
                    fjeVar.form_id = ((oqd) mqdVar).form_id;
                    fjeVar.invoice = wheVar.invoice;
                    xw4Var.getConnectionsManager().sendRequestTyped(fjeVar, new mc(b), new p((Object) xw4Var, (Object) uw4Var, (Object) e00Var, (byte) 10));
                    return;
                }
            case 2:
                c cVar = (c) this.b;
                s55 s55Var = (s55) this.c;
                String str6 = (String) this.d;
                Runnable runnable = (Runnable) this.e;
                ttd ttdVar = (ttd) obj;
                if (ttdVar != null) {
                    try {
                        s55Var.b = Long.parseLong(y8i.c(ttdVar.response.data).getString("balance"));
                        if (cVar.R.get(str6) == s55Var) {
                            cVar.F0(s55Var);
                            cVar.Z();
                        }
                    } catch (Exception e) {
                        c.p("failed to get balance of " + str6, e);
                    }
                }
                runnable.run();
                return;
            case 3:
                ((c) this.b).k0((z55) this.c, true, new pv0(this.d, obj2, this.e, obj, (byte) 5));
                return;
            case 4:
                c cVar2 = (c) this.b;
                aw1 aw1Var = (aw1) this.c;
                z55 z55Var = (z55) this.d;
                byte[] bArr5 = (byte[]) this.e;
                Vector vector = (Vector) obj;
                bvb bvbVar3 = (bvb) obj2;
                if (vector == null) {
                    if (bvbVar3 == null || (str3 = bvbVar3.text) == null) {
                        str3 = "NULL_ERROR";
                    }
                    c.o("enable backup: didnt get backup holders: ".concat(str3));
                    if (bvbVar3 != null && (str4 = bvbVar3.text) != null) {
                        str = str4;
                    }
                    aw1Var.a(str);
                    return;
                }
                int size = vector.objects.size();
                if (size != 3) {
                    c.o("enable backup: expected three backup holders");
                    aw1Var.a("INVALID_BACKUP_HOLDERS_COUNT");
                    return;
                }
                byte[][] bArr6 = new byte[size][];
                try {
                    d = z55Var.d();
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
                        aw1Var.a(e.getMessage() == null ? str2 : e.getMessage());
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
                            if (i21.a) {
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
                                zud zudVar = (zud) vector.objects.get(i5);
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
                                                long key_from_public_key = ConferenceCall.key_from_public_key(zudVar.public_key);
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
                                    aw1Var.a("PART_" + i10 + "_NULL");
                                    return;
                                }
                            }
                            zne zneVar = new zne();
                            zneVar.parts = new ArrayList<>();
                            zneVar.parts = new ArrayList<>(Arrays.asList(bArr11));
                            zneVar.new_public_key = bArr5;
                            cVar2.k0(z55Var, false, new p((Object) cVar2, (Object) aw1Var, (Object) zneVar, (byte) 17));
                            return;
                        } catch (Exception e5) {
                            e = e5;
                            bArr = d;
                            c.p("enable backup", e);
                            aw1Var.a(e.getMessage() == null ? str2 : e.getMessage());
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
                    aw1Var.a(e.getMessage() == null ? str2 : e.getMessage());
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
                xjf xjfVar = (xjf) this.b;
                xjf xjfVar2 = (xjf) this.c;
                byte[] bArr12 = (byte[]) this.d;
                wyb wybVar = (wyb) this.e;
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj;
                String str8 = (String) obj2;
                if (importedWalletProof == null) {
                    xjfVar.a(str8 != null ? str8 : "NULL_ERROR");
                    xjfVar2.a(null);
                    return;
                }
                ioe ioeVar = new ioe();
                t6c t6cVar = new t6c();
                t6cVar.public_key = importedWalletProof.publicKey;
                t6cVar.anchor_public_key = bArr12;
                ccd ccdVar = new ccd();
                t6cVar.proof = ccdVar;
                ccdVar.signature = importedWalletProof.signature;
                ccdVar.timestamp = importedWalletProof.timestamp;
                ioeVar.wallet = t6cVar;
                ioeVar.password = wybVar;
                xjfVar2.a(ioeVar);
                return;
            case 6:
                r55 r55Var = (r55) this.b;
                bvd bvdVar = (bvd) this.c;
                String str9 = (String) this.d;
                qjf qjfVar = (qjf) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str10 = (String) obj2;
                if (wallettransaction != null) {
                    wallettransaction.nft = bvdVar;
                    wallettransaction.comment = str9;
                    wallettransaction.date = ConnectionsManager.getInstance(r55Var.h.a).getCurrentTime();
                }
                if (r55Var.a) {
                    return;
                }
                qjfVar.a(wallettransaction, str10);
                return;
            case 7:
                b bVar = (b) this.b;
                String str11 = (String) this.d;
                String str12 = (String) this.c;
                String str13 = (String) this.e;
                qcd qcdVar = (qcd) obj;
                bVar.getClass();
                if (qcdVar == null || qcdVar.user_id == 0 || rd7.w1(bVar.n.a).b2(Long.valueOf(qcdVar.user_id)) == null) {
                    return;
                }
                ArrayList arrayList = bVar.b;
                int size2 = arrayList.size();
                int i12 = 0;
                while (i12 < size2) {
                    Object obj3 = arrayList.get(i12);
                    i12++;
                    TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj3;
                    if (TextUtils.equals(wallettransaction2.id, str11) && (wallettransaction2.peer instanceof icd)) {
                        pcd pcdVar = new pcd();
                        pcdVar.user_id = qcdVar.user_id;
                        pcdVar.address = str12;
                        pcdVar.domain = str13;
                        wallettransaction2.peer = pcdVar;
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
                e85 e85Var = (e85) this.b;
                b85 b85Var = (b85) this.c;
                z55 z55Var2 = (z55) this.d;
                m55 m55Var = (m55) this.e;
                String str14 = (String) obj;
                String str15 = (String) obj2;
                if (str14 != null) {
                    try {
                        if (e85Var.A(b85Var) && !e85Var.i(b85Var)) {
                            e85Var.y(b85Var, z55Var2, new JSONObject().put("internalBoc", str14), -1, null, m55Var);
                            return;
                        }
                    } catch (JSONException e7) {
                        e85Var.y(b85Var, z55Var2, null, 0, e85.h("sign message response", e7), m55Var);
                        return;
                    }
                }
                if (str15 == null) {
                    str15 = "Request expired or wallet changed";
                }
                e85Var.y(b85Var, z55Var2, null, 0, str15, m55Var);
                return;
            case 9:
                e85 e85Var2 = (e85) this.b;
                b85 b85Var2 = (b85) this.c;
                z55 z55Var3 = (z55) this.d;
                xjf xjfVar3 = (xjf) this.e;
                joe joeVar = (joe) obj;
                String str16 = (String) obj2;
                if (joeVar != null && str16 == null && e85Var2.A(b85Var2) && !e85Var2.i(b85Var2)) {
                    Utilities.e.b(new xy4((Object) e85Var2, (Object) joeVar, (Object) b85Var2, (Object) xjfVar3, (Object) z55Var3, (byte) 3));
                    return;
                }
                if (str16 == null) {
                    str16 = "Transfer unavailable or request expired";
                }
                e85Var2.y(b85Var2, z55Var3, null, 0, str16, xjfVar3);
                return;
            case 10:
                m55 m55Var2 = (m55) this.b;
                z55 z55Var4 = (z55) this.c;
                b85 b85Var3 = (b85) this.d;
                w75 w75Var = (w75) this.e;
                jvd jvdVar = (jvd) obj;
                bvb bvbVar4 = (bvb) obj2;
                if (jvdVar == null || bvbVar4 != null) {
                    m55Var2.a(e85.z(bvbVar4, "registerKey"));
                    return;
                } else {
                    Utilities.e.b(new xy4((Object) z55Var4, (Object) b85Var3, (Object) jvdVar, (Object) m55Var2, (Object) w75Var, (byte) 5));
                    return;
                }
            case 11:
                ut6 ut6Var = (ut6) this.b;
                st6 st6Var = (st6) this.c;
                tt6 tt6Var = (tt6) this.d;
                xjf xjfVar4 = (xjf) this.e;
                knd kndVar = (knd) obj;
                ut6Var.V1.remove(st6Var);
                if (tt6Var == null) {
                    tt6Var = new tt6();
                }
                ArrayList arrayList2 = tt6Var.a;
                if (kndVar instanceof lnd) {
                    lnd lndVar = (lnd) kndVar;
                    arrayList2.addAll(lndVar.stickers);
                    tt6Var.b = (lndVar.flags & 1) != 0 ? Integer.valueOf(lndVar.next_offset) : null;
                }
                ut6Var.W1.put(st6Var, tt6Var);
                xjfVar4.a(arrayList2);
                return;
            case 12:
                ut6 ut6Var2 = (ut6) this.b;
                String str17 = (String) this.d;
                xjf xjfVar5 = (xjf) this.c;
                a5c a5cVar = (a5c) this.e;
                jpd jpdVar = (jpd) obj2;
                ut6Var2.M0.remove(str17);
                if (xjfVar5 != null) {
                    xjfVar5.a(jpdVar);
                }
                if (jpdVar != null) {
                    uzc uzcVar = jpdVar.set;
                    if (uzcVar != null) {
                        ut6Var2.M.k(uzcVar.id, jpdVar);
                        ut6Var2.R.put(jpdVar.set.short_name.toLowerCase(), jpdVar);
                        if (a5cVar instanceof g5c) {
                            ut6Var2.S = jpdVar;
                            ut6Var2.T = jpdVar;
                        }
                    }
                    ut6Var2.Z1(jpdVar);
                    ut6Var2.getNotificationCenter().k(67, Long.valueOf(jpdVar.set.id), jpdVar);
                    return;
                }
                return;
            case 13:
                m7g m7gVar = (m7g) this.b;
                String str18 = (String) this.d;
                ka7 ka7Var = (ka7) this.c;
                Activity activity = (Activity) this.e;
                Boolean bool = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool.booleanValue()) {
                        m7gVar.s().m(str18, true);
                    }
                    ka7Var.run();
                    i4h.o(activity, str18, false, null);
                    return;
                }
                return;
            case 14:
                bf bfVar = (bf) this.b;
                c75 c75Var = (c75) this.c;
                String str19 = (String) this.d;
                ave aveVar2 = (ave) this.e;
                bfVar.dismiss();
                if (dja.b(xfb.b, (TLEnumObject) obj)) {
                    c75Var.run();
                    return;
                }
                ny0 ny0Var = q5i.a;
                if (ny0Var != null) {
                    ny0Var.dismiss();
                    q5i.a = null;
                }
                q5i.a().I(R.raw.error, md6.M0(2131753083, null), TextUtils.isEmpty(str19) ? md6.M0(2131753084, null) : pm.Q2(eve.u0(eve.pj, aveVar2), md6.a0(null, null, 2131753085, str19))).j();
                return;
            case 15:
                bta btaVar = (bta) this.b;
                o11 o11Var = (o11) this.c;
                mz4 mz4Var = (mz4) this.d;
                oqa oqaVar = (oqa) this.e;
                ird irdVar = (ird) obj;
                bvb bvbVar5 = (bvb) obj2;
                if (irdVar != null) {
                    oqaVar.a(irdVar);
                    return;
                } else {
                    o11Var.b();
                    (mz4Var != null ? new d41(mz4Var.c, btaVar.K0) : btaVar.j()).f0(bvbVar5, false);
                    return;
                }
            case 16:
                bta btaVar2 = (bta) this.b;
                qjf qjfVar2 = (qjf) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                Runnable runnable2 = (Runnable) this.e;
                k8d k8dVar2 = (k8d) obj;
                bvb bvbVar6 = (bvb) obj2;
                if (k8dVar2 == null) {
                    if (bvbVar6 != null) {
                        if ("STARGIFT_CRAFT_UNAVAILABLE".equalsIgnoreCase(bvbVar6.text)) {
                            alertDialog$Builder = new AlertDialog$Builder(0, new e53(), btaVar2.getContext());
                            alertDialog$Builder.a.V = md6.M0(2131749618, null);
                            alertDialog$Builder.a.X = pm.X2(md6.M0(2131749620, null));
                        } else {
                            String str20 = bvbVar6.text;
                            if (str20 == null || !str20.startsWith("STARGIFT_CRAFT_TOO_EARLY_")) {
                                btaVar2.j().f0(bvbVar6, false);
                                runnable2.run();
                                return;
                            } else {
                                long parseLong = Long.parseLong(bvbVar6.text.substring(25)) + ConnectionsManager.getInstance(btaVar2.a).getCurrentTime();
                                alertDialog$Builder = new AlertDialog$Builder(0, new e53(), btaVar2.getContext());
                                alertDialog$Builder.a.V = md6.M0(2131749618, null);
                                alertDialog$Builder.a.X = pm.X2(md6.a0(null, null, 2131749619, md6.x(parseLong, true)));
                            }
                        }
                        b50.v(null, 2131747363, alertDialog$Builder, null);
                        runnable2.run();
                        return;
                    }
                    return;
                }
                ArrayList z0 = rd7.z0(k8dVar2, l5d.class);
                int size3 = z0.size();
                int i13 = 0;
                while (true) {
                    if (i13 < size3) {
                        Object obj4 = z0.get(i13);
                        i13++;
                        a9c a9cVar = ((l5d) obj4).message;
                        if (a9cVar != null && (a9cVar.action instanceof gcc)) {
                            n57Var = new n57(btaVar2.a, a9cVar, false, false);
                        }
                    } else {
                        n57Var = null;
                    }
                }
                rd7.w1(btaVar2.a).d4(k8dVar2, false);
                if (n57Var != null) {
                    cwc cwcVar = ((gcc) n57Var.k.action).gift;
                    qjfVar2.a(cwcVar, new fqa((Object) btaVar2, (Object) n57Var, (Object) arrayList3, (Object) cwcVar, (byte) 3));
                    return;
                }
                qjfVar2.a(null, null);
                nva.v(btaVar2.a, false).L();
                eva D = nva.v(btaVar2.a, false).D(yhf.h(btaVar2.a).e(), false);
                if (D != null) {
                    D.m(arrayList3, null);
                    return;
                }
                return;
            case 17:
                boolean[] zArr = (boolean[]) this.b;
                qm7[] qm7VarArr = (qm7[]) this.c;
                ave aveVar3 = (ave) this.d;
                coa coaVar = (coa) this.e;
                String str21 = (String) obj;
                String str22 = (String) obj2;
                zArr[0] = false;
                if (str22 != null) {
                    new d41(qm7VarArr[0].H, aveVar3).g0(str22, false);
                    return;
                }
                coaVar.setPadding(pm.M(19.0f), pm.M(9.0f), pm.M(15.0f), pm.M(8.0f));
                SpannableString spannableString = new SpannableString(str21);
                ute uteVar = new ute();
                uteVar.a |= 256;
                spannableString.setSpan(new vte(uteVar, 0), 0, spannableString.length(), 33);
                coaVar.setText(spannableString);
                coaVar.setTextIsSelectable(true);
                coaVar.setOnClickListener(null);
                coaVar.setStateListAnimator(null);
                if (coaVar.d || coaVar.f) {
                    return;
                }
                coaVar.e = true;
                if (coaVar.getLayout() == null || coaVar.isLayoutRequested()) {
                    return;
                }
                coaVar.c((coaVar.getWidth() / 2.0f) - coaVar.getPaddingLeft(), ((coaVar.getHeight() / 2.0f) - coaVar.getPaddingTop()) + coaVar.getScrollY());
                return;
            default:
                ((j3g) this.b).n0((c) this.c, (w8d) this.e, (String) this.d, (TL_wallet.walletTransaction) obj, (String) obj2);
                return;
        }
    }

    public /* synthetic */ pv0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ pv0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = str;
        this.c = obj2;
        this.e = obj3;
    }
}
