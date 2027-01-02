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
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class pj4 implements qjf {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ pj4(int i, c cVar, String str, byte[] bArr, byte[] bArr2, joe joeVar, r85 r85Var) {
        this.b = i;
        this.c = cVar;
        this.d = str;
        this.e = bArr;
        this.f = bArr2;
        this.g = joeVar;
        this.h = r85Var;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        String str;
        f7d f7dVar;
        String str2;
        int i;
        switch (this.a) {
            case 0:
                CancellationToken cancellationToken = (CancellationToken) this.c;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
                Runnable[] runnableArr = (Runnable[]) this.e;
                m13 m13Var = (m13) this.f;
                Context context = (Context) this.g;
                hh6 hh6Var = (hh6) this.h;
                int i2 = this.b;
                mgd mgdVar = (mgd) obj;
                bvb bvbVar = (bvb) obj2;
                if (!cancellationToken.isCancellationRequested()) {
                    if (mgdVar == null || bvbVar != null) {
                        taskCompletionSource.trySetException(new ConnectionsManager.RequestException(bvbVar));
                        break;
                    } else {
                        try {
                            str = sw0.x(new JSONArray().put(sw0.y("protocol", "openid4vp-v1-unsigned", "data", sw0.z("response_type", "vp_token", "response_mode", "dc_api", "nonce", mgdVar.nonce, "dcql_query", sw0.x(new JSONArray().put(new JSONObject(mgdVar.digital_credential_payload)), "credentials")))), "requests").toString();
                        } catch (Exception unused) {
                            str = null;
                        }
                        if (str == null) {
                            taskCompletionSource.trySetException(new Exception("Failed to create Firebase PNV payload"));
                            break;
                        } else {
                            lw4 lw4Var = new lw4(str);
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(lw4Var);
                            jw4 jw4Var = new jw4(dl2.k(arrayList), false);
                            CancellationSignal cancellationSignal = new CancellationSignal();
                            runnableArr[0] = new sh4(cancellationSignal, (byte) 3);
                            if (cancellationToken.isCancellationRequested()) {
                                cancellationSignal.cancel();
                                break;
                            } else {
                                m13Var.d(context, jw4Var, cancellationSignal, new mc((byte) 0), new qj4(cancellationToken, taskCompletionSource, hh6Var, i2, runnableArr));
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                int i3 = this.b;
                c cVar = (c) this.c;
                String str3 = (String) this.d;
                byte[] bArr = (byte[]) this.e;
                byte[] bArr2 = (byte[]) this.f;
                joe joeVar = (joe) this.g;
                r85 r85Var = (r85) this.h;
                k8d k8dVar = (k8d) obj;
                bvb bvbVar2 = (bvb) obj2;
                byte b = 2;
                if (k8dVar != null) {
                    e2d e2dVar = k8dVar.update;
                    f7dVar = e2dVar instanceof f7d ? (f7d) e2dVar : null;
                    ArrayList<e2d> arrayList2 = k8dVar.updates;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        e2d e2dVar2 = arrayList2.get(i4);
                        i4++;
                        e2d e2dVar3 = e2dVar2;
                        if (e2dVar3 instanceof f7d) {
                            f7dVar = (f7d) e2dVar3;
                        }
                    }
                    Utilities.d.b(new rg(i3, k8dVar, b));
                } else {
                    f7dVar = null;
                }
                if (bvbVar2 != null && "WALLET_KEY_MISMATCH".equals(bvbVar2.text)) {
                    cVar.O();
                }
                byte b2 = 1;
                if (f7dVar != null && !TextUtils.isEmpty(f7dVar.msg_hash)) {
                    udd uddVar = new udd();
                    had hadVar = new had();
                    hadVar.address = str3;
                    hadVar.balance = cVar.C();
                    if (bArr2 != null) {
                        hadVar.public_key = bArr;
                        hadVar.state_init = bArr2;
                    }
                    uddVar.wallet = hadVar;
                    String str4 = f7dVar.msg_hash;
                    byte[] bArr3 = joeVar.data_normal;
                    try {
                        ByteBuffer wrap = ByteBuffer.wrap(bArr3);
                        if (wrap.getInt() == -1242653582) {
                            byte b3 = wrap.get();
                            int i5 = b3 & 7;
                            int i6 = wrap.get() & 255;
                            if (i5 >= 1) {
                                int i7 = 4;
                                if (i5 <= 4 && i6 >= 1) {
                                    char c = '\b';
                                    if (i6 <= 8) {
                                        int d = (int) lfi.d(i5, wrap);
                                        long d2 = lfi.d(i5, wrap);
                                        lfi.d(i5, wrap);
                                        lfi.d(i6, wrap);
                                        if (d2 == 1 && d >= 1 && d <= bArr3.length) {
                                            int d3 = (int) lfi.d(i5, wrap);
                                            if ((b3 & 128) != 0) {
                                                wrap.position((i6 * d) + wrap.position());
                                            }
                                            byte[][] bArr4 = new byte[d][];
                                            int[][] iArr = new int[d][];
                                            int[] iArr2 = new int[d];
                                            int i8 = 0;
                                            while (true) {
                                                if (i8 < d) {
                                                    int i9 = wrap.get() & 255;
                                                    char c2 = c;
                                                    int i10 = wrap.get() & 255;
                                                    if (i9 <= i7) {
                                                        iArr2[i8] = i10;
                                                        byte[] bArr5 = new byte[(i10 + 1) / 2];
                                                        bArr4[i8] = bArr5;
                                                        wrap.get(bArr5);
                                                        iArr[i8] = new int[i9];
                                                        while (i < i9) {
                                                            int i11 = i;
                                                            iArr[i8][i11] = (int) lfi.d(i5, wrap);
                                                            int i12 = iArr[i8][i11];
                                                            i = (i12 > i8 && i12 < d) ? i11 + 1 : 0;
                                                        }
                                                        i8++;
                                                        i7 = 4;
                                                        c = c2;
                                                    }
                                                } else {
                                                    int[] iArr3 = new int[d];
                                                    byte[][] bArr6 = new byte[d][];
                                                    int i13 = d - 1;
                                                    while (i13 >= 0) {
                                                        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                                                        messageDigest.update((byte) iArr[i13].length);
                                                        messageDigest.update((byte) iArr2[i13]);
                                                        messageDigest.update(bArr4[i13]);
                                                        int[] iArr4 = iArr[i13];
                                                        int length = iArr4.length;
                                                        int i14 = 0;
                                                        while (i14 < length) {
                                                            int i15 = iArr4[i14];
                                                            iArr3[i13] = Math.max(iArr3[i13], iArr3[i15] + 1);
                                                            messageDigest.update((byte) (iArr3[i15] >> 8));
                                                            messageDigest.update((byte) iArr3[i15]);
                                                            i14++;
                                                            b2 = b2;
                                                        }
                                                        byte b4 = b2;
                                                        for (int i16 : iArr[i13]) {
                                                            messageDigest.update(bArr6[i16]);
                                                        }
                                                        bArr6[i13] = messageDigest.digest();
                                                        i13--;
                                                        b2 = b4;
                                                    }
                                                    byte b5 = b2;
                                                    int b6 = lfi.b(bArr4[d3], iArr[d3]);
                                                    if (b6 >= 0) {
                                                        byte[] bArr7 = new byte[35];
                                                        lfi.c(0, bArr7);
                                                        for (int i17 = 0; i17 < 267; i17++) {
                                                            int i18 = i17 + 4;
                                                            if (lfi.a(i18, bArr4[d3])) {
                                                                lfi.c(i18, bArr7);
                                                            }
                                                        }
                                                        lfi.c(jq7.y4, bArr7);
                                                        lfi.c(jq7.z4, bArr7);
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
                        }
                    } catch (RuntimeException | NoSuchAlgorithmException unused2) {
                    }
                    str2 = null;
                    if (str2 != null) {
                        str4 = Base64.encodeToString(Utilities.w(str2), 2);
                    }
                    uddVar.msg_hash = str4;
                    r85Var.d = false;
                    if (!r85Var.f) {
                        r85Var.f = true;
                        r85Var.b.d(uddVar);
                    }
                    if (!r85Var.e) {
                        r85Var.a.dismiss();
                        break;
                    }
                } else {
                    d41.d0(e85.z(bvbVar2, "widget sendTransfer"));
                    rn0 rn0Var = (bvbVar2 == null || bvbVar2.code != 400) ? new rn0((byte) 14) : new rn0((byte) 13);
                    r85Var.d = false;
                    if (!r85Var.f) {
                        r85Var.f = true;
                        rn0Var.a(r85Var.b);
                    }
                    if (!r85Var.e) {
                        r85Var.a.dismiss();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ pj4(CancellationToken cancellationToken, TaskCompletionSource taskCompletionSource, Runnable[] runnableArr, m13 m13Var, Context context, hh6 hh6Var, int i) {
        this.c = cancellationToken;
        this.d = taskCompletionSource;
        this.e = runnableArr;
        this.f = m13Var;
        this.g = context;
        this.h = hh6Var;
        this.b = i;
    }
}
