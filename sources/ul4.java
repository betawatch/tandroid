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
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class ul4 implements jic {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ ul4(int i, c cVar, String str, byte[] bArr, byte[] bArr2, TL_wallet.sendTransfer sendtransfer, f95 f95Var) {
        this.b = i;
        this.c = cVar;
        this.d = str;
        this.e = bArr;
        this.f = bArr2;
        this.g = sendtransfer;
        this.h = f95Var;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        String str;
        TL_update.TL_updateSentWalletTransaction tL_updateSentWalletTransaction;
        String str2;
        int i;
        k65 k65Var;
        k65 k65Var2;
        switch (this.a) {
            case 0:
                CancellationToken cancellationToken = (CancellationToken) this.c;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
                Runnable[] runnableArr = (Runnable[]) this.e;
                f43 f43Var = (f43) this.f;
                Context context = (Context) this.g;
                x96 x96Var = (x96) this.h;
                int i2 = this.b;
                TLRPC.TL_auth_firebasePnvIntent tL_auth_firebasePnvIntent = (TLRPC.TL_auth_firebasePnvIntent) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (!cancellationToken.isCancellationRequested()) {
                    if (tL_auth_firebasePnvIntent == null || tL_error != null) {
                        taskCompletionSource.trySetException(new ConnectionsManager.RequestException(tL_error));
                        break;
                    } else {
                        try {
                            str = ow0.x(new JSONArray().put(ow0.y("protocol", "openid4vp-v1-unsigned", "data", ow0.z("response_type", "vp_token", "response_mode", "dc_api", "nonce", tL_auth_firebasePnvIntent.nonce, "dcql_query", ow0.x(new JSONArray().put(new JSONObject(tL_auth_firebasePnvIntent.digital_credential_payload)), "credentials")))), "requests").toString();
                        } catch (Exception unused) {
                            str = null;
                        }
                        if (str == null) {
                            taskCompletionSource.trySetException(new Exception("Failed to create Firebase PNV payload"));
                            break;
                        } else {
                            ly4 ly4Var = new ly4(str);
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(ly4Var);
                            jy4 jy4Var = new jy4(jn2.k(arrayList), false);
                            CancellationSignal cancellationSignal = new CancellationSignal();
                            runnableArr[0] = new vl4(cancellationSignal, (byte) 0);
                            if (cancellationToken.isCancellationRequested()) {
                                cancellationSignal.cancel();
                                break;
                            } else {
                                f43Var.d(context, jy4Var, cancellationSignal, new pc((byte) 0), new wl4(cancellationToken, taskCompletionSource, x96Var, i2, runnableArr));
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                int i3 = this.b;
                c cVar = (c) this.c;
                String str3 = (String) this.d;
                byte[] bArr = (byte[]) this.e;
                byte[] bArr2 = (byte[]) this.f;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) this.g;
                f95 f95Var = (f95) this.h;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                byte b = 2;
                if (updates != null) {
                    TLRPC.Update update = updates.update;
                    tL_updateSentWalletTransaction = update instanceof TL_update.TL_updateSentWalletTransaction ? (TL_update.TL_updateSentWalletTransaction) update : null;
                    ArrayList<TLRPC.Update> arrayList2 = updates.updates;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        TLRPC.Update update2 = arrayList2.get(i4);
                        i4++;
                        TLRPC.Update update3 = update2;
                        if (update3 instanceof TL_update.TL_updateSentWalletTransaction) {
                            tL_updateSentWalletTransaction = (TL_update.TL_updateSentWalletTransaction) update3;
                        }
                    }
                    Utilities.d.c(new ue(i3, updates, b));
                } else {
                    tL_updateSentWalletTransaction = null;
                }
                if (tL_error2 != null && "WALLET_KEY_MISMATCH".equals(tL_error2.text)) {
                    cVar.M();
                }
                if (tL_updateSentWalletTransaction != null && !TextUtils.isEmpty(tL_updateSentWalletTransaction.msg_hash)) {
                    TLRPC.TL_widgetQueryTypeSentTransaction tL_widgetQueryTypeSentTransaction = new TLRPC.TL_widgetQueryTypeSentTransaction();
                    TLRPC.TL_userWallet tL_userWallet = new TLRPC.TL_userWallet();
                    tL_userWallet.address = str3;
                    tL_userWallet.balance = cVar.A();
                    if (bArr2 != null) {
                        tL_userWallet.public_key = bArr;
                        tL_userWallet.state_init = bArr2;
                    }
                    tL_widgetQueryTypeSentTransaction.wallet = tL_userWallet;
                    String str4 = tL_updateSentWalletTransaction.msg_hash;
                    byte[] bArr3 = sendtransfer.data_normal;
                    try {
                        ByteBuffer wrap = ByteBuffer.wrap(bArr3);
                        if (wrap.getInt() == -1242653582) {
                            byte b2 = wrap.get();
                            int i5 = b2 & 7;
                            int i6 = wrap.get() & 255;
                            if (i5 >= 1) {
                                int i7 = 4;
                                if (i5 <= 4 && i6 >= 1) {
                                    char c = '\b';
                                    if (i6 <= 8) {
                                        int d = (int) q9f.d(i5, wrap);
                                        long d2 = q9f.d(i5, wrap);
                                        q9f.d(i5, wrap);
                                        q9f.d(i6, wrap);
                                        if (d2 == 1 && d >= 1 && d <= bArr3.length) {
                                            int d3 = (int) q9f.d(i5, wrap);
                                            if ((b2 & 128) != 0) {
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
                                                            iArr[i8][i11] = (int) q9f.d(i5, wrap);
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
                                                    for (int i13 = d - 1; i13 >= 0; i13--) {
                                                        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                                                        messageDigest.update((byte) iArr[i13].length);
                                                        messageDigest.update((byte) iArr2[i13]);
                                                        messageDigest.update(bArr4[i13]);
                                                        for (int i14 : iArr[i13]) {
                                                            iArr3[i13] = Math.max(iArr3[i13], iArr3[i14] + 1);
                                                            messageDigest.update((byte) (iArr3[i14] >> 8));
                                                            messageDigest.update((byte) iArr3[i14]);
                                                        }
                                                        for (int i15 : iArr[i13]) {
                                                            messageDigest.update(bArr6[i15]);
                                                        }
                                                        bArr6[i13] = messageDigest.digest();
                                                    }
                                                    int b3 = q9f.b(bArr4[d3], iArr[d3]);
                                                    if (b3 >= 0) {
                                                        byte[] bArr7 = new byte[35];
                                                        q9f.c(0, bArr7);
                                                        for (int i16 = 0; i16 < 267; i16++) {
                                                            int i17 = i16 + 4;
                                                            if (q9f.a(i17, bArr4[d3])) {
                                                                q9f.c(i17, bArr7);
                                                            }
                                                        }
                                                        q9f.c(es7.y4, bArr7);
                                                        q9f.c(es7.z4, bArr7);
                                                        MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-256");
                                                        messageDigest2.update((byte) 1);
                                                        messageDigest2.update((byte) 69);
                                                        messageDigest2.update(bArr7);
                                                        messageDigest2.update((byte) (iArr3[b3] >> 8));
                                                        messageDigest2.update((byte) iArr3[b3]);
                                                        messageDigest2.update(bArr6[b3]);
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
                        str4 = Base64.encodeToString(Utilities.v(str2), 2);
                    }
                    tL_widgetQueryTypeSentTransaction.msg_hash = str4;
                    f95Var.d = false;
                    if (!f95Var.f) {
                        f95Var.f = true;
                        f95Var.b.d(tL_widgetQueryTypeSentTransaction);
                    }
                    if (!f95Var.e) {
                        f95Var.a.dismiss();
                        break;
                    }
                } else {
                    b41.c0(s85.z(tL_error2, "widget sendTransfer"));
                    ym0 ym0Var = (tL_error2 == null || tL_error2.code != 400) ? new ym0((byte) 14) : new ym0((byte) 13);
                    f95Var.d = false;
                    if (!f95Var.f) {
                        f95Var.f = true;
                        ym0Var.a(f95Var.b);
                    }
                    if (!f95Var.e) {
                        f95Var.a.dismiss();
                        break;
                    }
                }
                break;
            default:
                qic qicVar = (qic) this.c;
                Context context2 = (Context) this.g;
                int i18 = this.b;
                stb stbVar = (stb) this.d;
                b41 b41Var = (b41) this.e;
                Boolean bool = (Boolean) this.f;
                jic jicVar = (jic) this.h;
                TL_stars.StarGiftOnchainSalePayload starGiftOnchainSalePayload = (TL_stars.StarGiftOnchainSalePayload) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                qicVar.a(Boolean.FALSE);
                boolean z = starGiftOnchainSalePayload instanceof TL_stars.TL_payments_starGiftOnchainFixedSalePayload;
                try {
                    if (z) {
                        TL_stars.TL_payments_starGiftOnchainFixedSalePayload tL_payments_starGiftOnchainFixedSalePayload = (TL_stars.TL_payments_starGiftOnchainFixedSalePayload) starGiftOnchainSalePayload;
                        ArrayList<TL_stars.TL_payments_starGiftOnchainOfferTxMessage> arrayList3 = tL_payments_starGiftOnchainFixedSalePayload.messages;
                        if (arrayList3 != null && !arrayList3.isEmpty()) {
                            k65 a = k65.a(tL_payments_starGiftOnchainFixedSalePayload.messages);
                            ArrayList<TL_stars.TL_payments_starGiftOnchainOfferTxMessage> arrayList4 = tL_payments_starGiftOnchainFixedSalePayload.gasless_messages;
                            if (arrayList4 != null && !arrayList4.isEmpty()) {
                                k65 a2 = k65.a(tL_payments_starGiftOnchainFixedSalePayload.gasless_messages);
                                List list = a2.g;
                                if (list == null) {
                                    list = Collections.singletonList(a2);
                                }
                                Iterator it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        k65Var2 = a2;
                                    } else if (((k65) it.next()).e != 3) {
                                        k65Var2 = null;
                                    }
                                }
                                a.f = k65Var2;
                            }
                            k65Var = a;
                        }
                        k65Var = null;
                    } else {
                        if (starGiftOnchainSalePayload instanceof TL_stars.TL_payments_starGiftOnchainSalePayload) {
                            TL_stars.TL_payments_starGiftOnchainSalePayload tL_payments_starGiftOnchainSalePayload = (TL_stars.TL_payments_starGiftOnchainSalePayload) starGiftOnchainSalePayload;
                            if (!TextUtils.isEmpty(tL_payments_starGiftOnchainSalePayload.nft_address)) {
                                k65Var = new k65(tL_payments_starGiftOnchainSalePayload.nft_address, tL_payments_starGiftOnchainSalePayload.amount, tL_payments_starGiftOnchainSalePayload.payload, null, 3);
                            }
                        }
                        k65Var = null;
                    }
                    if (k65Var == null) {
                        gy7.u(context2, i18, stbVar, b41Var, tL_error3, bool);
                        break;
                    } else {
                        List list2 = k65Var.g;
                        if (list2 == null) {
                            list2 = Collections.singletonList(k65Var);
                        }
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            if (((k65) it2.next()).e != 3) {
                                gy7.t(context2, i18, stbVar, b41Var, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                                break;
                            }
                        }
                        jicVar.a(k65Var, Boolean.valueOf(z));
                        break;
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
                    gy7.t(context2, i18, stbVar, b41Var, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                }
                break;
        }
    }

    public /* synthetic */ ul4(qic qicVar, Context context, int i, stb stbVar, b41 b41Var, Boolean bool, jic jicVar) {
        this.c = qicVar;
        this.g = context;
        this.b = i;
        this.d = stbVar;
        this.e = b41Var;
        this.f = bool;
        this.h = jicVar;
    }

    public /* synthetic */ ul4(CancellationToken cancellationToken, TaskCompletionSource taskCompletionSource, Runnable[] runnableArr, f43 f43Var, Context context, x96 x96Var, int i) {
        this.c = cancellationToken;
        this.d = taskCompletionSource;
        this.e = runnableArr;
        this.f = f43Var;
        this.g = context;
        this.h = x96Var;
        this.b = i;
    }
}
