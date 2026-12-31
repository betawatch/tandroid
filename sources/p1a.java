// default package

import android.util.SparseArray;
import java.math.BigInteger;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class p1a implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t1a b;
    public final /* synthetic */ TLRPC.EncryptedChat c;

    public /* synthetic */ p1a(t1a t1aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = t1aVar;
        this.c = encryptedChat;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte[] bArr;
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        t1a t1aVar = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                SparseArray sparseArray = t1aVar.e;
                if (jxbVar != null) {
                    sparseArray.remove(encryptedChat.id);
                    break;
                } else {
                    bmd bmdVar = (bmd) tLObject;
                    if (tLObject instanceof cmd) {
                        byte[] bArr2 = bmdVar.p;
                        int i = bmdVar.g;
                        Pattern pattern = Utilities.a;
                        if (!ConnectionsManager.native_isGoodPrime(bArr2, i)) {
                            sparseArray.remove(encryptedChat.id);
                            t1aVar.f(encryptedChat.id, false);
                            break;
                        } else {
                            wi7 messagesStorage = t1aVar.getMessagesStorage();
                            byte[] bArr3 = bmdVar.p;
                            messagesStorage.K();
                            messagesStorage.y = bArr3;
                            wi7 messagesStorage2 = t1aVar.getMessagesStorage();
                            int i2 = bmdVar.g;
                            messagesStorage2.K();
                            messagesStorage2.H = i2;
                            wi7 messagesStorage3 = t1aVar.getMessagesStorage();
                            int i3 = bmdVar.version;
                            messagesStorage3.K();
                            messagesStorage3.x = i3;
                            wi7 messagesStorage4 = t1aVar.getMessagesStorage();
                            wi7 messagesStorage5 = t1aVar.getMessagesStorage();
                            messagesStorage5.K();
                            int i4 = messagesStorage5.x;
                            wi7 messagesStorage6 = t1aVar.getMessagesStorage();
                            messagesStorage6.K();
                            int i5 = messagesStorage6.H;
                            wi7 messagesStorage7 = t1aVar.getMessagesStorage();
                            messagesStorage7.K();
                            messagesStorage4.a.b(new rq1((Object) messagesStorage4, i4, i5, (Object) messagesStorage7.y, (byte) 10));
                        }
                    }
                    byte[] bArr4 = new byte[256];
                    for (int i6 = 0; i6 < 256; i6++) {
                        bArr4[i6] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ bmdVar.random[i6]);
                    }
                    encryptedChat.a_or_b = bArr4;
                    encryptedChat.seq_in = -1;
                    encryptedChat.seq_out = 0;
                    wi7 messagesStorage8 = t1aVar.getMessagesStorage();
                    messagesStorage8.K();
                    BigInteger bigInteger = new BigInteger(1, messagesStorage8.y);
                    t1aVar.getMessagesStorage().K();
                    BigInteger modPow = BigInteger.valueOf(r5.H).modPow(new BigInteger(1, bArr4), bigInteger);
                    BigInteger bigInteger2 = new BigInteger(1, encryptedChat.g_a);
                    if (!Utilities.x(bigInteger2, bigInteger)) {
                        sparseArray.remove(encryptedChat.id);
                        t1aVar.f(encryptedChat.id, false);
                        break;
                    } else {
                        byte[] byteArray = modPow.toByteArray();
                        if (byteArray.length > 256) {
                            byte[] bArr5 = new byte[256];
                            System.arraycopy(byteArray, 1, bArr5, 0, 256);
                            byteArray = bArr5;
                        }
                        byte[] byteArray2 = bigInteger2.modPow(new BigInteger(1, bArr4), bigInteger).toByteArray();
                        if (byteArray2.length <= 256) {
                            if (byteArray2.length < 256) {
                                bArr = new byte[256];
                                System.arraycopy(byteArray2, 0, bArr, 256 - byteArray2.length, byteArray2.length);
                                for (int i7 = 0; i7 < 256 - byteArray2.length; i7++) {
                                    bArr[i7] = 0;
                                }
                            }
                            byte[] n = Utilities.n(byteArray2);
                            byte[] bArr6 = new byte[8];
                            System.arraycopy(n, n.length - 8, bArr6, 0, 8);
                            encryptedChat.auth_key = byteArray2;
                            encryptedChat.key_create_date = t1aVar.getConnectionsManager().getCurrentTime();
                            h7e h7eVar = new h7e();
                            h7eVar.g_b = byteArray;
                            e1c e1cVar = new e1c();
                            h7eVar.peer = e1cVar;
                            e1cVar.chat_id = encryptedChat.id;
                            e1cVar.access_hash = encryptedChat.access_hash;
                            h7eVar.key_fingerprint = Utilities.g(bArr6);
                            t1aVar.getConnectionsManager().sendRequest(h7eVar, new p1a(t1aVar, encryptedChat, b2), 64);
                            break;
                        } else {
                            bArr = new byte[256];
                            System.arraycopy(byteArray2, byteArray2.length - 256, bArr, 0, 256);
                        }
                        byteArray2 = bArr;
                        byte[] n2 = Utilities.n(byteArray2);
                        byte[] bArr62 = new byte[8];
                        System.arraycopy(n2, n2.length - 8, bArr62, 0, 8);
                        encryptedChat.auth_key = byteArray2;
                        encryptedChat.key_create_date = t1aVar.getConnectionsManager().getCurrentTime();
                        h7e h7eVar2 = new h7e();
                        h7eVar2.g_b = byteArray;
                        e1c e1cVar2 = new e1c();
                        h7eVar2.peer = e1cVar2;
                        e1cVar2.chat_id = encryptedChat.id;
                        e1cVar2.access_hash = encryptedChat.access_hash;
                        h7eVar2.key_fingerprint = Utilities.g(bArr62);
                        t1aVar.getConnectionsManager().sendRequest(h7eVar2, new p1a(t1aVar, encryptedChat, b2), 64);
                    }
                }
            default:
                t1aVar.e.remove(encryptedChat.id);
                if (jxbVar == null) {
                    TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) tLObject;
                    encryptedChat2.auth_key = encryptedChat.auth_key;
                    encryptedChat2.user_id = encryptedChat.user_id;
                    encryptedChat2.seq_in = encryptedChat.seq_in;
                    encryptedChat2.seq_out = encryptedChat.seq_out;
                    encryptedChat2.key_create_date = encryptedChat.key_create_date;
                    encryptedChat2.key_use_count_in = encryptedChat.key_use_count_in;
                    encryptedChat2.key_use_count_out = encryptedChat.key_use_count_out;
                    t1aVar.getMessagesStorage().c2(encryptedChat2);
                    t1aVar.getMessagesController().k4(encryptedChat2, false);
                    pm.h3(new n1a(t1aVar, encryptedChat2, (byte) 1));
                    break;
                }
                break;
        }
    }
}
