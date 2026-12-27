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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class qr4 implements jhe {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ qr4(int i, c cVar, String str, byte[] bArr, byte[] bArr2, lkd lkdVar, jh5 jh5Var) {
        this.b = i;
        this.c = cVar;
        this.d = str;
        this.e = bArr;
        this.f = bArr2;
        this.g = lkdVar;
        this.h = jh5Var;
    }

    @Override // jhe
    public final void a(Object obj, Object obj2) {
        String str;
        yec yecVar;
        sgc sgcVar;
        String str2;
        switch (this.a) {
            case 0:
                CancellationToken cancellationToken = (CancellationToken) this.c;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
                Runnable[] runnableArr = (Runnable[]) this.e;
                om0 om0Var = (om0) this.f;
                Context context = (Context) this.g;
                dt6 dt6Var = (dt6) this.h;
                int i = this.b;
                iic iicVar = (iic) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (!cancellationToken.isCancellationRequested()) {
                    if (iicVar == null || tL_error != null) {
                        taskCompletionSource.trySetException(new ConnectionsManager.RequestException(tL_error));
                        break;
                    } else {
                        try {
                            str = hy0.x(new JSONArray().put(hy0.y("protocol", "openid4vp-v1-unsigned", "data", hy0.z("response_type", "vp_token", "response_mode", "dc_api", "nonce", iicVar.nonce, "dcql_query", hy0.x(new JSONArray().put(new JSONObject(iicVar.digital_credential_payload)), "credentials")))), "requests").toString();
                        } catch (Exception unused) {
                            str = null;
                        }
                        if (str == null) {
                            taskCompletionSource.trySetException(new Exception("Failed to create Firebase PNV payload"));
                            break;
                        } else {
                            v45 v45Var = new v45(str);
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(v45Var);
                            t45 t45Var = new t45(bq2.k(arrayList), false);
                            CancellationSignal cancellationSignal = new CancellationSignal();
                            runnableArr[0] = new bp4(cancellationSignal, (byte) 4);
                            if (cancellationToken.isCancellationRequested()) {
                                cancellationSignal.cancel();
                                break;
                            } else {
                                om0Var.e(context, t45Var, cancellationSignal, new oc((byte) 0), new rr4(cancellationToken, taskCompletionSource, dt6Var, i, runnableArr));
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
                lkd lkdVar = (lkd) this.g;
                jh5 jh5Var = (jh5) this.h;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                byte b = 2;
                if (updates != null) {
                    x9c x9cVar = updates.update;
                    yecVar = x9cVar instanceof yec ? (yec) x9cVar : null;
                    ArrayList<x9c> arrayList2 = updates.updates;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        x9c x9cVar2 = arrayList2.get(i3);
                        i3++;
                        x9c x9cVar3 = x9cVar2;
                        if (x9cVar3 instanceof yec) {
                            yecVar = (yec) x9cVar3;
                        }
                    }
                    Utilities.d.b(new ig(i2, updates, b));
                } else {
                    yecVar = null;
                }
                if (tL_error2 != null && "WALLET_KEY_MISMATCH".equals(tL_error2.text)) {
                    cVar.O();
                }
                byte b2 = 1;
                if (yecVar != null && !TextUtils.isEmpty(yecVar.msg_hash)) {
                    sgc sgcVar2 = new sgc();
                    TLRPC.TL_userWallet tL_userWallet = new TLRPC.TL_userWallet();
                    tL_userWallet.address = str3;
                    tL_userWallet.balance = cVar.C();
                    if (bArr2 != null) {
                        tL_userWallet.public_key = bArr;
                        tL_userWallet.state_init = bArr2;
                    }
                    sgcVar2.wallet = tL_userWallet;
                    String str4 = yecVar.msg_hash;
                    byte[] bArr3 = lkdVar.data_normal;
                    try {
                        ByteBuffer wrap = ByteBuffer.wrap(bArr3);
                        if (wrap.getInt() == -1242653582) {
                            byte b3 = wrap.get();
                            int i4 = b3 & 7;
                            int i5 = wrap.get() & 255;
                            if (i4 >= 1 && i4 <= 4 && i5 >= 1) {
                                char c = '\b';
                                if (i5 <= 8) {
                                    int d = (int) gbh.d(i4, wrap);
                                    long d2 = gbh.d(i4, wrap);
                                    gbh.d(i4, wrap);
                                    gbh.d(i5, wrap);
                                    if (d2 == 1 && d >= 1 && d <= bArr3.length) {
                                        int d3 = (int) gbh.d(i4, wrap);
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
                                                        sgcVar = sgcVar2;
                                                        try {
                                                            iArr[i6][i9] = (int) gbh.d(i4, wrap);
                                                            int i10 = iArr[i6][i9];
                                                            if (i10 > i6 && i10 < d) {
                                                                i9++;
                                                                b2 = b4;
                                                                sgcVar2 = sgcVar;
                                                            }
                                                        } catch (RuntimeException | NoSuchAlgorithmException unused2) {
                                                        }
                                                    }
                                                    i6++;
                                                    c = c2;
                                                }
                                            } else {
                                                byte b5 = b2;
                                                sgcVar = sgcVar2;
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
                                                int b6 = gbh.b(bArr4[d3], iArr[d3]);
                                                if (b6 >= 0) {
                                                    byte[] bArr7 = new byte[35];
                                                    gbh.c(0, bArr7);
                                                    for (int i14 = 0; i14 < 267; i14++) {
                                                        int i15 = i14 + 4;
                                                        if (gbh.a(i15, bArr4[d3])) {
                                                            gbh.c(i15, bArr7);
                                                        }
                                                    }
                                                    gbh.c(e38.y4, bArr7);
                                                    gbh.c(e38.z4, bArr7);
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
                    sgcVar = sgcVar2;
                    str2 = null;
                    if (str2 != null) {
                        str4 = Base64.encodeToString(Utilities.v(str2), 2);
                    }
                    sgc sgcVar3 = sgcVar;
                    sgcVar3.msg_hash = str4;
                    jh5Var.d = false;
                    if (!jh5Var.f) {
                        jh5Var.f = true;
                        jh5Var.b.d(sgcVar3);
                    }
                    if (!jh5Var.e) {
                        jh5Var.a.dismiss();
                        break;
                    }
                } else {
                    x51.c0(wg5.z(tL_error2, "widget sendTransfer"));
                    wo0 wo0Var = (tL_error2 == null || tL_error2.code != 400) ? new wo0((byte) 14) : new wo0((byte) 13);
                    jh5Var.d = false;
                    if (!jh5Var.f) {
                        jh5Var.f = true;
                        wo0Var.a(jh5Var.b);
                    }
                    if (!jh5Var.e) {
                        jh5Var.a.dismiss();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ qr4(CancellationToken cancellationToken, TaskCompletionSource taskCompletionSource, Runnable[] runnableArr, om0 om0Var, Context context, dt6 dt6Var, int i) {
        this.c = cancellationToken;
        this.d = taskCompletionSource;
        this.e = runnableArr;
        this.f = om0Var;
        this.g = context;
        this.h = dt6Var;
        this.b = i;
    }
}
