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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class gk4 implements kfc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ gk4(int i, c cVar, String str, byte[] bArr, byte[] bArr2, TL_wallet.sendTransfer sendtransfer, f75 f75Var) {
        this.b = i;
        this.c = cVar;
        this.d = str;
        this.e = bArr;
        this.f = bArr2;
        this.g = sendtransfer;
        this.h = f75Var;
    }

    @Override // kfc
    public final void a(Object obj, Object obj2) {
        String str;
        TL_update.TL_updateSentWalletTransaction tL_updateSentWalletTransaction;
        String str2;
        int i;
        t45 t45Var;
        t45 t45Var2;
        switch (this.a) {
            case 0:
                CancellationToken cancellationToken = (CancellationToken) this.c;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
                Runnable[] runnableArr = (Runnable[]) this.e;
                vk0 vk0Var = (vk0) this.f;
                Context context = (Context) this.g;
                x56 x56Var = (x56) this.h;
                int i2 = this.b;
                TLRPC.TL_auth_firebasePnvIntent tL_auth_firebasePnvIntent = (TLRPC.TL_auth_firebasePnvIntent) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (!cancellationToken.isCancellationRequested()) {
                    if (tL_auth_firebasePnvIntent == null || tL_error != null) {
                        taskCompletionSource.trySetException(new ConnectionsManager.RequestException(tL_error));
                        break;
                    } else {
                        try {
                            str = qw0.x(new JSONArray().put(qw0.y("protocol", "openid4vp-v1-unsigned", "data", qw0.z("response_type", "vp_token", "response_mode", "dc_api", "nonce", tL_auth_firebasePnvIntent.nonce, "dcql_query", qw0.x(new JSONArray().put(new JSONObject(tL_auth_firebasePnvIntent.digital_credential_payload)), "credentials")))), "requests").toString();
                        } catch (Exception unused) {
                            str = null;
                        }
                        if (str == null) {
                            taskCompletionSource.trySetException(new Exception("Failed to create Firebase PNV payload"));
                            break;
                        } else {
                            uw4 uw4Var = new uw4(str);
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(uw4Var);
                            sw4 sw4Var = new sw4(zm2.k(arrayList), false);
                            CancellationSignal cancellationSignal = new CancellationSignal();
                            runnableArr[0] = new qi4(cancellationSignal, (byte) 1);
                            if (cancellationToken.isCancellationRequested()) {
                                cancellationSignal.cancel();
                                break;
                            } else {
                                vk0Var.d(context, sw4Var, cancellationSignal, new lc((byte) 0), new hk4(cancellationToken, taskCompletionSource, x56Var, i2, runnableArr));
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
                f75 f75Var = (f75) this.h;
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
                    Utilities.d.c(new of(i3, updates, b));
                } else {
                    tL_updateSentWalletTransaction = null;
                }
                if (tL_error2 != null && "WALLET_KEY_MISMATCH".equals(tL_error2.text)) {
                    cVar.J();
                }
                if (tL_updateSentWalletTransaction != null && !TextUtils.isEmpty(tL_updateSentWalletTransaction.msg_hash)) {
                    TLRPC.TL_widgetQueryTypeSentTransaction tL_widgetQueryTypeSentTransaction = new TLRPC.TL_widgetQueryTypeSentTransaction();
                    TLRPC.TL_userWallet tL_userWallet = new TLRPC.TL_userWallet();
                    tL_userWallet.address = str3;
                    tL_userWallet.balance = cVar.z();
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
                                        int d = (int) e6f.d(i5, wrap);
                                        long d2 = e6f.d(i5, wrap);
                                        e6f.d(i5, wrap);
                                        e6f.d(i6, wrap);
                                        if (d2 == 1 && d >= 1 && d <= bArr3.length) {
                                            int d3 = (int) e6f.d(i5, wrap);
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
                                                            iArr[i8][i11] = (int) e6f.d(i5, wrap);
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
                                                    int b3 = e6f.b(bArr4[d3], iArr[d3]);
                                                    if (b3 >= 0) {
                                                        byte[] bArr7 = new byte[35];
                                                        e6f.c(0, bArr7);
                                                        for (int i16 = 0; i16 < 267; i16++) {
                                                            int i17 = i16 + 4;
                                                            if (e6f.a(i17, bArr4[d3])) {
                                                                e6f.c(i17, bArr7);
                                                            }
                                                        }
                                                        e6f.c(op7.y4, bArr7);
                                                        e6f.c(op7.z4, bArr7);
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
                    f75Var.d = false;
                    if (!f75Var.f) {
                        f75Var.f = true;
                        f75Var.b.d(tL_widgetQueryTypeSentTransaction);
                    }
                    if (!f75Var.e) {
                        f75Var.a.dismiss();
                        break;
                    }
                } else {
                    d41.c0(s65.z(tL_error2, "widget sendTransfer"));
                    bn0 bn0Var = (tL_error2 == null || tL_error2.code != 400) ? new bn0((byte) 14) : new bn0((byte) 13);
                    f75Var.d = false;
                    if (!f75Var.f) {
                        f75Var.f = true;
                        bn0Var.a(f75Var.b);
                    }
                    if (!f75Var.e) {
                        f75Var.a.dismiss();
                        break;
                    }
                }
                break;
            default:
                rfc rfcVar = (rfc) this.c;
                Context context2 = (Context) this.g;
                int i18 = this.b;
                wqb wqbVar = (wqb) this.d;
                d41 d41Var = (d41) this.e;
                Boolean bool = (Boolean) this.f;
                kfc kfcVar = (kfc) this.h;
                TL_stars.StarGiftOnchainSalePayload starGiftOnchainSalePayload = (TL_stars.StarGiftOnchainSalePayload) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                rfcVar.a(Boolean.FALSE);
                boolean z = starGiftOnchainSalePayload instanceof TL_stars.TL_payments_starGiftOnchainFixedSalePayload;
                try {
                    if (z) {
                        TL_stars.TL_payments_starGiftOnchainFixedSalePayload tL_payments_starGiftOnchainFixedSalePayload = (TL_stars.TL_payments_starGiftOnchainFixedSalePayload) starGiftOnchainSalePayload;
                        ArrayList<TL_stars.TL_payments_starGiftOnchainOfferTxMessage> arrayList3 = tL_payments_starGiftOnchainFixedSalePayload.messages;
                        if (arrayList3 != null && !arrayList3.isEmpty()) {
                            t45 a = t45.a(tL_payments_starGiftOnchainFixedSalePayload.messages);
                            ArrayList<TL_stars.TL_payments_starGiftOnchainOfferTxMessage> arrayList4 = tL_payments_starGiftOnchainFixedSalePayload.gasless_messages;
                            if (arrayList4 != null && !arrayList4.isEmpty()) {
                                t45 a2 = t45.a(tL_payments_starGiftOnchainFixedSalePayload.gasless_messages);
                                List list = a2.g;
                                if (list == null) {
                                    list = Collections.singletonList(a2);
                                }
                                Iterator it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        t45Var2 = a2;
                                    } else if (((t45) it.next()).e != 3) {
                                        t45Var2 = null;
                                    }
                                }
                                a.f = t45Var2;
                            }
                            t45Var = a;
                        }
                        t45Var = null;
                    } else {
                        if (starGiftOnchainSalePayload instanceof TL_stars.TL_payments_starGiftOnchainSalePayload) {
                            TL_stars.TL_payments_starGiftOnchainSalePayload tL_payments_starGiftOnchainSalePayload = (TL_stars.TL_payments_starGiftOnchainSalePayload) starGiftOnchainSalePayload;
                            if (!TextUtils.isEmpty(tL_payments_starGiftOnchainSalePayload.nft_address)) {
                                t45Var = new t45(tL_payments_starGiftOnchainSalePayload.nft_address, tL_payments_starGiftOnchainSalePayload.amount, tL_payments_starGiftOnchainSalePayload.payload, null, 3);
                            }
                        }
                        t45Var = null;
                    }
                    if (t45Var == null) {
                        nv7.u(context2, i18, wqbVar, d41Var, tL_error3, bool);
                        break;
                    } else {
                        List list2 = t45Var.g;
                        if (list2 == null) {
                            list2 = Collections.singletonList(t45Var);
                        }
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            if (((t45) it2.next()).e != 3) {
                                nv7.t(context2, i18, wqbVar, d41Var, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                                break;
                            }
                        }
                        kfcVar.a(t45Var, Boolean.valueOf(z));
                        break;
                    }
                } catch (Exception e) {
                    fd4.g(e, true);
                    nv7.t(context2, i18, wqbVar, d41Var, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                }
                break;
        }
    }

    public /* synthetic */ gk4(rfc rfcVar, Context context, int i, wqb wqbVar, d41 d41Var, Boolean bool, kfc kfcVar) {
        this.c = rfcVar;
        this.g = context;
        this.b = i;
        this.d = wqbVar;
        this.e = d41Var;
        this.f = bool;
        this.h = kfcVar;
    }

    public /* synthetic */ gk4(CancellationToken cancellationToken, TaskCompletionSource taskCompletionSource, Runnable[] runnableArr, vk0 vk0Var, Context context, x56 x56Var, int i) {
        this.c = cancellationToken;
        this.d = taskCompletionSource;
        this.e = runnableArr;
        this.f = vk0Var;
        this.g = context;
        this.h = x56Var;
        this.b = i;
    }
}
