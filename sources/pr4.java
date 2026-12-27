// default package

import android.content.Context;
import android.os.CancellationSignal;
import android.text.TextUtils;
import android.util.Base64;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class pr4 implements xfe {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ pr4(int i, c cVar, String str, byte[] bArr, byte[] bArr2, bjd bjdVar, hh5 hh5Var) {
        this.b = i;
        this.c = cVar;
        this.d = str;
        this.e = bArr;
        this.f = bArr2;
        this.g = bjdVar;
        this.h = hh5Var;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        String str;
        qdc qdcVar;
        kfc kfcVar;
        String str2;
        switch (this.a) {
            case 0:
                CancellationToken cancellationToken = (CancellationToken) this.c;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
                Runnable[] runnableArr = (Runnable[]) this.e;
                om0 om0Var = (om0) this.f;
                Context context = (Context) this.g;
                bt6 bt6Var = (bt6) this.h;
                int i = this.b;
                ahc ahcVar = (ahc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (!cancellationToken.isCancellationRequested()) {
                    if (ahcVar == null || tL_error != null) {
                        taskCompletionSource.trySetException(new ConnectionsManager.RequestException(tL_error));
                        break;
                    } else {
                        try {
                            str = hy0.x(new JSONArray().put(hy0.y("protocol", "openid4vp-v1-unsigned", "data", hy0.z("response_type", "vp_token", "response_mode", "dc_api", "nonce", ahcVar.nonce, "dcql_query", hy0.x(new JSONArray().put(new JSONObject(ahcVar.digital_credential_payload)), "credentials")))), "requests").toString();
                        } catch (Exception unused) {
                            str = null;
                        }
                        if (str == null) {
                            taskCompletionSource.trySetException(new Exception("Failed to create Firebase PNV payload"));
                            break;
                        } else {
                            u45 u45Var = new u45(str);
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(u45Var);
                            s45 s45Var = new s45(aq2.l(arrayList), false);
                            CancellationSignal cancellationSignal = new CancellationSignal();
                            runnableArr[0] = new ap4(cancellationSignal, (byte) 4);
                            if (cancellationToken.isCancellationRequested()) {
                                cancellationSignal.cancel();
                                break;
                            } else {
                                om0Var.e(context, s45Var, cancellationSignal, new oc((byte) 0), new qr4(cancellationToken, taskCompletionSource, bt6Var, i, runnableArr));
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                int i2 = this.b;
                c cVar = (c) this.c;
                String str3 = (String) this.d;
                byte[] bArr = (byte[]) this.e;
                byte[] bArr2 = (byte[]) this.f;
                bjd bjdVar = (bjd) this.g;
                hh5 hh5Var = (hh5) this.h;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                byte b = 2;
                if (updates != null) {
                    p8c p8cVar = updates.update;
                    qdcVar = p8cVar instanceof qdc ? (qdc) p8cVar : null;
                    ArrayList<p8c> arrayList2 = updates.updates;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        p8c p8cVar2 = arrayList2.get(i3);
                        i3++;
                        p8c p8cVar3 = p8cVar2;
                        if (p8cVar3 instanceof qdc) {
                            qdcVar = (qdc) p8cVar3;
                        }
                    }
                    Utilities.d.b(new ig(i2, updates, b));
                } else {
                    qdcVar = null;
                }
                if (tL_error2 != null && "WALLET_KEY_MISMATCH".equals(tL_error2.text)) {
                    cVar.O();
                }
                byte b2 = 1;
                if (qdcVar != null && !TextUtils.isEmpty(qdcVar.msg_hash)) {
                    kfc kfcVar2 = new kfc();
                    TLRPC.TL_userWallet tL_userWallet = new TLRPC.TL_userWallet();
                    tL_userWallet.address = str3;
                    tL_userWallet.balance = cVar.C();
                    if (bArr2 != null) {
                        tL_userWallet.public_key = bArr;
                        tL_userWallet.state_init = bArr2;
                    }
                    kfcVar2.wallet = tL_userWallet;
                    String str4 = qdcVar.msg_hash;
                    byte[] bArr3 = bjdVar.data_normal;
                    try {
                        ByteBuffer wrap = ByteBuffer.wrap(bArr3);
                        if (wrap.getInt() == -1242653582) {
                            byte b3 = wrap.get();
                            int i4 = b3 & 7;
                            int i5 = wrap.get() & 255;
                            if (i4 >= 1 && i4 <= 4 && i5 >= 1) {
                                char c = '\b';
                                if (i5 <= 8) {
                                    int d = (int) s9h.d(i4, wrap);
                                    long d2 = s9h.d(i4, wrap);
                                    s9h.d(i4, wrap);
                                    s9h.d(i5, wrap);
                                    if (d2 == 1 && d >= 1 && d <= bArr3.length) {
                                        int d3 = (int) s9h.d(i4, wrap);
                                        if ((b3 & 128) != 0) {
                                            wrap.position((i5 * d) + wrap.position());
                                        }
                                        byte[][] bArr4 = new byte[d][];
                                        int[][] iArr = new int[d][];
                                        int[] iArr2 = new int[d];
                                        int i6 = 0;
                                        while (true) {
                                            if (i6 < d) {
                                                int i7 = wrap.get() & 255;
                                                int i8 = wrap.get() & 255;
                                                char c2 = c;
                                                if (i7 <= 4) {
                                                    iArr2[i6] = i8;
                                                    byte[] bArr5 = new byte[(i8 + 1) / 2];
                                                    bArr4[i6] = bArr5;
                                                    wrap.get(bArr5);
                                                    iArr[i6] = new int[i7];
                                                    int i9 = 0;
                                                    while (i9 < i7) {
                                                        byte b4 = b2;
                                                        kfcVar = kfcVar2;
                                                        try {
                                                            iArr[i6][i9] = (int) s9h.d(i4, wrap);
                                                            int i10 = iArr[i6][i9];
                                                            if (i10 > i6 && i10 < d) {
                                                                i9++;
                                                                b2 = b4;
                                                                kfcVar2 = kfcVar;
                                                            }
                                                        } catch (RuntimeException | NoSuchAlgorithmException unused2) {
                                                        }
                                                    }
                                                    i6++;
                                                    c = c2;
                                                }
                                            } else {
                                                byte b5 = b2;
                                                kfcVar = kfcVar2;
                                                int[] iArr3 = new int[d];
                                                byte[][] bArr6 = new byte[d][];
                                                for (int i11 = d - 1; i11 >= 0; i11--) {
                                                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                                                    messageDigest.update((byte) iArr[i11].length);
                                                    messageDigest.update((byte) iArr2[i11]);
                                                    messageDigest.update(bArr4[i11]);
                                                    for (int i12 : iArr[i11]) {
                                                        iArr3[i11] = Math.max(iArr3[i11], iArr3[i12] + 1);
                                                        messageDigest.update((byte) (iArr3[i12] >> 8));
                                                        messageDigest.update((byte) iArr3[i12]);
                                                    }
                                                    for (int i13 : iArr[i11]) {
                                                        messageDigest.update(bArr6[i13]);
                                                    }
                                                    bArr6[i11] = messageDigest.digest();
                                                }
                                                int b6 = s9h.b(bArr4[d3], iArr[d3]);
                                                if (b6 >= 0) {
                                                    byte[] bArr7 = new byte[35];
                                                    s9h.c(0, bArr7);
                                                    for (int i14 = 0; i14 < 267; i14++) {
                                                        int i15 = i14 + 4;
                                                        if (s9h.a(i15, bArr4[d3])) {
                                                            s9h.c(i15, bArr7);
                                                        }
                                                    }
                                                    s9h.c(q28.y4, bArr7);
                                                    s9h.c(q28.z4, bArr7);
                                                    MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-256");
                                                    messageDigest2.update(b5);
                                                    messageDigest2.update((byte) 69);
                                                    messageDigest2.update(bArr7);
                                                    messageDigest2.update((byte) (iArr3[b6] >> 8));
                                                    messageDigest2.update((byte) iArr3[b6]);
                                                    messageDigest2.update(bArr6[b6]);
                                                    str2 = Utilities.f(messageDigest2.digest()).toLowerCase(Locale.ROOT);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } catch (RuntimeException | NoSuchAlgorithmException unused3) {
                    }
                    kfcVar = kfcVar2;
                    str2 = null;
                    if (str2 != null) {
                        str4 = Base64.encodeToString(Utilities.v(str2), 2);
                    }
                    kfc kfcVar3 = kfcVar;
                    kfcVar3.msg_hash = str4;
                    hh5Var.d = false;
                    if (!hh5Var.f) {
                        hh5Var.f = true;
                        hh5Var.b.d(kfcVar3);
                    }
                    if (!hh5Var.e) {
                        hh5Var.a.dismiss();
                        break;
                    }
                } else {
                    w51.c0(ug5.z(tL_error2, "widget sendTransfer"));
                    wo0 wo0Var = (tL_error2 == null || tL_error2.code != 400) ? new wo0((byte) 14) : new wo0((byte) 13);
                    hh5Var.d = false;
                    if (!hh5Var.f) {
                        hh5Var.f = true;
                        wo0Var.a(hh5Var.b);
                    }
                    if (!hh5Var.e) {
                        hh5Var.a.dismiss();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ pr4(CancellationToken cancellationToken, TaskCompletionSource taskCompletionSource, Runnable[] runnableArr, om0 om0Var, Context context, bt6 bt6Var, int i) {
        this.c = cancellationToken;
        this.d = taskCompletionSource;
        this.e = runnableArr;
        this.f = om0Var;
        this.g = context;
        this.h = bt6Var;
        this.b = i;
    }
}
