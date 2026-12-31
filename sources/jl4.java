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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class jl4 implements rjf {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ jl4(int i, c cVar, String str, byte[] bArr, byte[] bArr2, coe coeVar, na5 na5Var) {
        this.b = i;
        this.c = cVar;
        this.d = str;
        this.e = bArr;
        this.f = bArr2;
        this.g = coeVar;
        this.h = na5Var;
    }

    @Override // rjf
    public final void a(Object obj, Object obj2) {
        String str;
        b7d b7dVar;
        String str2;
        int i;
        switch (this.a) {
            case 0:
                CancellationToken cancellationToken = (CancellationToken) this.c;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
                Runnable[] runnableArr = (Runnable[]) this.e;
                wk0 wk0Var = (wk0) this.f;
                Context context = (Context) this.g;
                mj6 mj6Var = (mj6) this.h;
                int i2 = this.b;
                jgd jgdVar = (jgd) obj;
                jxb jxbVar = (jxb) obj2;
                if (!cancellationToken.isCancellationRequested()) {
                    if (jgdVar == null || jxbVar != null) {
                        taskCompletionSource.trySetException(new ConnectionsManager.RequestException(jxbVar));
                        break;
                    } else {
                        try {
                            str = ww0.x(new JSONArray().put(ww0.y("protocol", "openid4vp-v1-unsigned", "data", ww0.z("response_type", "vp_token", "response_mode", "dc_api", "nonce", jgdVar.nonce, "dcql_query", ww0.x(new JSONArray().put(new JSONObject(jgdVar.digital_credential_payload)), "credentials")))), "requests").toString();
                        } catch (Exception unused) {
                            str = null;
                        }
                        if (str == null) {
                            taskCompletionSource.trySetException(new Exception("Failed to create Firebase PNV payload"));
                            break;
                        } else {
                            fy4 fy4Var = new fy4(str);
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(fy4Var);
                            dy4 dy4Var = new dy4(zl2.k(arrayList), false);
                            CancellationSignal cancellationSignal = new CancellationSignal();
                            runnableArr[0] = new lj4(cancellationSignal, (byte) 3);
                            if (cancellationToken.isCancellationRequested()) {
                                cancellationSignal.cancel();
                                break;
                            } else {
                                wk0Var.d(context, dy4Var, cancellationSignal, new mc((byte) 0), new kl4(cancellationToken, taskCompletionSource, mj6Var, i2, runnableArr));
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
                coe coeVar = (coe) this.g;
                na5 na5Var = (na5) this.h;
                g8d g8dVar = (g8d) obj;
                jxb jxbVar2 = (jxb) obj2;
                byte b = 2;
                if (g8dVar != null) {
                    a2d a2dVar = g8dVar.update;
                    b7dVar = a2dVar instanceof b7d ? (b7d) a2dVar : null;
                    ArrayList<a2d> arrayList2 = g8dVar.updates;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        a2d a2dVar2 = arrayList2.get(i4);
                        i4++;
                        a2d a2dVar3 = a2dVar2;
                        if (a2dVar3 instanceof b7d) {
                            b7dVar = (b7d) a2dVar3;
                        }
                    }
                    Utilities.d.b(new og(i3, g8dVar, b));
                } else {
                    b7dVar = null;
                }
                if (jxbVar2 != null && "WALLET_KEY_MISMATCH".equals(jxbVar2.text)) {
                    cVar.O();
                }
                byte b2 = 1;
                if (b7dVar != null && !TextUtils.isEmpty(b7dVar.msg_hash)) {
                    rdd rddVar = new rdd();
                    dad dadVar = new dad();
                    dadVar.address = str3;
                    dadVar.balance = cVar.C();
                    if (bArr2 != null) {
                        dadVar.public_key = bArr;
                        dadVar.state_init = bArr2;
                    }
                    rddVar.wallet = dadVar;
                    String str4 = b7dVar.msg_hash;
                    byte[] bArr3 = coeVar.data_normal;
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
                                        int d = (int) uei.d(i5, wrap);
                                        long d2 = uei.d(i5, wrap);
                                        uei.d(i5, wrap);
                                        uei.d(i6, wrap);
                                        if (d2 == 1 && d >= 1 && d <= bArr3.length) {
                                            int d3 = (int) uei.d(i5, wrap);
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
                                                            iArr[i8][i11] = (int) uei.d(i5, wrap);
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
                                                    int b6 = uei.b(bArr4[d3], iArr[d3]);
                                                    if (b6 >= 0) {
                                                        byte[] bArr7 = new byte[35];
                                                        uei.c(0, bArr7);
                                                        for (int i17 = 0; i17 < 267; i17++) {
                                                            int i18 = i17 + 4;
                                                            if (uei.a(i18, bArr4[d3])) {
                                                                uei.c(i18, bArr7);
                                                            }
                                                        }
                                                        uei.c(ws7.y4, bArr7);
                                                        uei.c(ws7.z4, bArr7);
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
                    rddVar.msg_hash = str4;
                    na5Var.d = false;
                    if (!na5Var.f) {
                        na5Var.f = true;
                        na5Var.b.d(rddVar);
                    }
                    if (!na5Var.e) {
                        na5Var.a.dismiss();
                        break;
                    }
                } else {
                    j41.d0(aa5.z(jxbVar2, "widget sendTransfer"));
                    un0 un0Var = (jxbVar2 == null || jxbVar2.code != 400) ? new un0((byte) 14) : new un0((byte) 13);
                    na5Var.d = false;
                    if (!na5Var.f) {
                        na5Var.f = true;
                        un0Var.a(na5Var.b);
                    }
                    if (!na5Var.e) {
                        na5Var.a.dismiss();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ jl4(CancellationToken cancellationToken, TaskCompletionSource taskCompletionSource, Runnable[] runnableArr, wk0 wk0Var, Context context, mj6 mj6Var, int i) {
        this.c = cancellationToken;
        this.d = taskCompletionSource;
        this.e = runnableArr;
        this.f = wk0Var;
        this.g = context;
        this.h = mj6Var;
        this.b = i;
    }
}
