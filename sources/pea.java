// default package

import android.util.SparseArray;
import java.math.BigInteger;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class pea implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uea b;
    public final /* synthetic */ TLRPC.EncryptedChat c;

    public /* synthetic */ pea(uea ueaVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = ueaVar;
        this.c = encryptedChat;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte[] bArr;
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        uea ueaVar = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                SparseArray sparseArray = ueaVar.e;
                if (tL_error != null) {
                    sparseArray.remove(encryptedChat.id);
                    break;
                } else {
                    ekc ekcVar = (ekc) tLObject;
                    if (tLObject instanceof fkc) {
                        byte[] bArr2 = ekcVar.p;
                        int i = ekcVar.g;
                        Pattern pattern = Utilities.a;
                        if (!ConnectionsManager.native_isGoodPrime(bArr2, i)) {
                            sparseArray.remove(encryptedChat.id);
                            ueaVar.f(encryptedChat.id, false);
                            break;
                        } else {
                            ms7 messagesStorage = ueaVar.getMessagesStorage();
                            byte[] bArr3 = ekcVar.p;
                            messagesStorage.J();
                            messagesStorage.y = bArr3;
                            ms7 messagesStorage2 = ueaVar.getMessagesStorage();
                            int i2 = ekcVar.g;
                            messagesStorage2.J();
                            messagesStorage2.H = i2;
                            ms7 messagesStorage3 = ueaVar.getMessagesStorage();
                            int i3 = ekcVar.version;
                            messagesStorage3.J();
                            messagesStorage3.x = i3;
                            ms7 messagesStorage4 = ueaVar.getMessagesStorage();
                            ms7 messagesStorage5 = ueaVar.getMessagesStorage();
                            messagesStorage5.J();
                            int i4 = messagesStorage5.x;
                            ms7 messagesStorage6 = ueaVar.getMessagesStorage();
                            messagesStorage6.J();
                            int i5 = messagesStorage6.H;
                            ms7 messagesStorage7 = ueaVar.getMessagesStorage();
                            messagesStorage7.J();
                            messagesStorage4.a.b(new ts1((Object) messagesStorage4, i4, i5, (Object) messagesStorage7.y, (byte) 10));
                        }
                    }
                    byte[] bArr4 = new byte[256];
                    for (int i6 = 0; i6 < 256; i6++) {
                        bArr4[i6] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ ekcVar.random[i6]);
                    }
                    encryptedChat.a_or_b = bArr4;
                    encryptedChat.seq_in = -1;
                    encryptedChat.seq_out = 0;
                    ms7 messagesStorage8 = ueaVar.getMessagesStorage();
                    messagesStorage8.J();
                    BigInteger bigInteger = new BigInteger(1, messagesStorage8.y);
                    ueaVar.getMessagesStorage().J();
                    BigInteger modPow = BigInteger.valueOf(r5.H).modPow(new BigInteger(1, bArr4), bigInteger);
                    BigInteger bigInteger2 = new BigInteger(1, encryptedChat.g_a);
                    if (!Utilities.w(bigInteger2, bigInteger)) {
                        sparseArray.remove(encryptedChat.id);
                        ueaVar.f(encryptedChat.id, false);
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
                            encryptedChat.key_create_date = ueaVar.getConnectionsManager().getCurrentTime();
                            b2d b2dVar = new b2d();
                            b2dVar.g_b = byteArray;
                            e3c e3cVar = new e3c();
                            b2dVar.peer = e3cVar;
                            e3cVar.chat_id = encryptedChat.id;
                            e3cVar.access_hash = encryptedChat.access_hash;
                            b2dVar.key_fingerprint = Utilities.g(bArr6);
                            ueaVar.getConnectionsManager().sendRequest(b2dVar, new pea(ueaVar, encryptedChat, b2), 64);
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
                        encryptedChat.key_create_date = ueaVar.getConnectionsManager().getCurrentTime();
                        b2d b2dVar2 = new b2d();
                        b2dVar2.g_b = byteArray;
                        e3c e3cVar2 = new e3c();
                        b2dVar2.peer = e3cVar2;
                        e3cVar2.chat_id = encryptedChat.id;
                        e3cVar2.access_hash = encryptedChat.access_hash;
                        b2dVar2.key_fingerprint = Utilities.g(bArr62);
                        ueaVar.getConnectionsManager().sendRequest(b2dVar2, new pea(ueaVar, encryptedChat, b2), 64);
                    }
                }
            default:
                ueaVar.e.remove(encryptedChat.id);
                if (tL_error == null) {
                    TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) tLObject;
                    encryptedChat2.auth_key = encryptedChat.auth_key;
                    encryptedChat2.user_id = encryptedChat.user_id;
                    encryptedChat2.seq_in = encryptedChat.seq_in;
                    encryptedChat2.seq_out = encryptedChat.seq_out;
                    encryptedChat2.key_create_date = encryptedChat.key_create_date;
                    encryptedChat2.key_use_count_in = encryptedChat.key_use_count_in;
                    encryptedChat2.key_use_count_out = encryptedChat.key_use_count_out;
                    ueaVar.getMessagesStorage().b2(encryptedChat2);
                    ueaVar.getMessagesController().m4(encryptedChat2, false);
                    an.h3(new nea(ueaVar, encryptedChat2, (byte) 1));
                    break;
                }
                break;
        }
    }
}
