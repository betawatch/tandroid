// default package

import android.util.SparseArray;
import java.math.BigInteger;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class p7a implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t7a b;
    public final /* synthetic */ TLRPC.EncryptedChat c;

    public /* synthetic */ p7a(t7a t7aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = t7aVar;
        this.c = encryptedChat;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte[] bArr;
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        t7a t7aVar = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                SparseArray sparseArray = t7aVar.e;
                if (tL_error != null) {
                    sparseArray.remove(encryptedChat.id);
                    break;
                } else {
                    udd uddVar = (udd) tLObject;
                    if (tLObject instanceof vdd) {
                        byte[] bArr2 = uddVar.p;
                        int i = uddVar.g;
                        Pattern pattern = Utilities.a;
                        if (!ConnectionsManager.native_isGoodPrime(bArr2, i)) {
                            sparseArray.remove(encryptedChat.id);
                            t7aVar.f(encryptedChat.id, false);
                            break;
                        } else {
                            cn7 messagesStorage = t7aVar.getMessagesStorage();
                            byte[] bArr3 = uddVar.p;
                            messagesStorage.K();
                            messagesStorage.y = bArr3;
                            cn7 messagesStorage2 = t7aVar.getMessagesStorage();
                            int i2 = uddVar.g;
                            messagesStorage2.K();
                            messagesStorage2.H = i2;
                            cn7 messagesStorage3 = t7aVar.getMessagesStorage();
                            int i3 = uddVar.version;
                            messagesStorage3.K();
                            messagesStorage3.x = i3;
                            cn7 messagesStorage4 = t7aVar.getMessagesStorage();
                            cn7 messagesStorage5 = t7aVar.getMessagesStorage();
                            messagesStorage5.K();
                            int i4 = messagesStorage5.x;
                            cn7 messagesStorage6 = t7aVar.getMessagesStorage();
                            messagesStorage6.K();
                            int i5 = messagesStorage6.H;
                            cn7 messagesStorage7 = t7aVar.getMessagesStorage();
                            messagesStorage7.K();
                            messagesStorage4.a.b(new kr1((Object) messagesStorage4, i4, i5, (Object) messagesStorage7.y, (byte) 10));
                        }
                    }
                    byte[] bArr4 = new byte[256];
                    for (int i6 = 0; i6 < 256; i6++) {
                        bArr4[i6] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ uddVar.random[i6]);
                    }
                    encryptedChat.a_or_b = bArr4;
                    encryptedChat.seq_in = -1;
                    encryptedChat.seq_out = 0;
                    cn7 messagesStorage8 = t7aVar.getMessagesStorage();
                    messagesStorage8.K();
                    BigInteger bigInteger = new BigInteger(1, messagesStorage8.y);
                    t7aVar.getMessagesStorage().K();
                    BigInteger modPow = BigInteger.valueOf(r5.H).modPow(new BigInteger(1, bArr4), bigInteger);
                    BigInteger bigInteger2 = new BigInteger(1, encryptedChat.g_a);
                    if (!Utilities.x(bigInteger2, bigInteger)) {
                        sparseArray.remove(encryptedChat.id);
                        t7aVar.f(encryptedChat.id, false);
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
                            encryptedChat.key_create_date = t7aVar.getConnectionsManager().getCurrentTime();
                            gyd gydVar = new gyd();
                            gydVar.g_b = byteArray;
                            a6c a6cVar = new a6c();
                            gydVar.peer = a6cVar;
                            a6cVar.chat_id = encryptedChat.id;
                            a6cVar.access_hash = encryptedChat.access_hash;
                            gydVar.key_fingerprint = Utilities.g(bArr6);
                            t7aVar.getConnectionsManager().sendRequest(gydVar, new p7a(t7aVar, encryptedChat, b2), 64);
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
                        encryptedChat.key_create_date = t7aVar.getConnectionsManager().getCurrentTime();
                        gyd gydVar2 = new gyd();
                        gydVar2.g_b = byteArray;
                        a6c a6cVar2 = new a6c();
                        gydVar2.peer = a6cVar2;
                        a6cVar2.chat_id = encryptedChat.id;
                        a6cVar2.access_hash = encryptedChat.access_hash;
                        gydVar2.key_fingerprint = Utilities.g(bArr62);
                        t7aVar.getConnectionsManager().sendRequest(gydVar2, new p7a(t7aVar, encryptedChat, b2), 64);
                    }
                }
            default:
                t7aVar.e.remove(encryptedChat.id);
                if (tL_error == null) {
                    TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) tLObject;
                    encryptedChat2.auth_key = encryptedChat.auth_key;
                    encryptedChat2.user_id = encryptedChat.user_id;
                    encryptedChat2.seq_in = encryptedChat.seq_in;
                    encryptedChat2.seq_out = encryptedChat.seq_out;
                    encryptedChat2.key_create_date = encryptedChat.key_create_date;
                    encryptedChat2.key_use_count_in = encryptedChat.key_use_count_in;
                    encryptedChat2.key_use_count_out = encryptedChat.key_use_count_out;
                    t7aVar.getMessagesStorage().c2(encryptedChat2);
                    t7aVar.getMessagesController().k4(encryptedChat2, false);
                    nm.h3(new m7a(t7aVar, encryptedChat2, (byte) 1));
                    break;
                }
                break;
        }
    }
}
