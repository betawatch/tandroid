// default package

import android.util.SparseArray;
import java.math.BigInteger;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class ofa implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tfa b;
    public final /* synthetic */ TLRPC.EncryptedChat c;

    public /* synthetic */ ofa(tfa tfaVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = tfaVar;
        this.c = encryptedChat;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte[] bArr;
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        tfa tfaVar = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                SparseArray sparseArray = tfaVar.e;
                if (tL_error != null) {
                    sparseArray.remove(encryptedChat.id);
                    break;
                } else {
                    mlc mlcVar = (mlc) tLObject;
                    if (tLObject instanceof nlc) {
                        byte[] bArr2 = mlcVar.p;
                        int i = mlcVar.g;
                        Pattern pattern = Utilities.a;
                        if (!ConnectionsManager.native_isGoodPrime(bArr2, i)) {
                            sparseArray.remove(encryptedChat.id);
                            tfaVar.f(encryptedChat.id, false);
                            break;
                        } else {
                            at7 messagesStorage = tfaVar.getMessagesStorage();
                            byte[] bArr3 = mlcVar.p;
                            messagesStorage.J();
                            messagesStorage.y = bArr3;
                            at7 messagesStorage2 = tfaVar.getMessagesStorage();
                            int i2 = mlcVar.g;
                            messagesStorage2.J();
                            messagesStorage2.H = i2;
                            at7 messagesStorage3 = tfaVar.getMessagesStorage();
                            int i3 = mlcVar.version;
                            messagesStorage3.J();
                            messagesStorage3.x = i3;
                            at7 messagesStorage4 = tfaVar.getMessagesStorage();
                            at7 messagesStorage5 = tfaVar.getMessagesStorage();
                            messagesStorage5.J();
                            int i4 = messagesStorage5.x;
                            at7 messagesStorage6 = tfaVar.getMessagesStorage();
                            messagesStorage6.J();
                            int i5 = messagesStorage6.H;
                            at7 messagesStorage7 = tfaVar.getMessagesStorage();
                            messagesStorage7.J();
                            messagesStorage4.a.b(new us1((Object) messagesStorage4, i4, i5, (Object) messagesStorage7.y, (byte) 10));
                        }
                    }
                    byte[] bArr4 = new byte[256];
                    for (int i6 = 0; i6 < 256; i6++) {
                        bArr4[i6] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ mlcVar.random[i6]);
                    }
                    encryptedChat.a_or_b = bArr4;
                    encryptedChat.seq_in = -1;
                    encryptedChat.seq_out = 0;
                    at7 messagesStorage8 = tfaVar.getMessagesStorage();
                    messagesStorage8.J();
                    BigInteger bigInteger = new BigInteger(1, messagesStorage8.y);
                    tfaVar.getMessagesStorage().J();
                    BigInteger modPow = BigInteger.valueOf(r5.H).modPow(new BigInteger(1, bArr4), bigInteger);
                    BigInteger bigInteger2 = new BigInteger(1, encryptedChat.g_a);
                    if (!Utilities.w(bigInteger2, bigInteger)) {
                        sparseArray.remove(encryptedChat.id);
                        tfaVar.f(encryptedChat.id, false);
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
                            encryptedChat.key_create_date = tfaVar.getConnectionsManager().getCurrentTime();
                            j3d j3dVar = new j3d();
                            j3dVar.g_b = byteArray;
                            l4c l4cVar = new l4c();
                            j3dVar.peer = l4cVar;
                            l4cVar.chat_id = encryptedChat.id;
                            l4cVar.access_hash = encryptedChat.access_hash;
                            j3dVar.key_fingerprint = Utilities.g(bArr6);
                            tfaVar.getConnectionsManager().sendRequest(j3dVar, new ofa(tfaVar, encryptedChat, b2), 64);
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
                        encryptedChat.key_create_date = tfaVar.getConnectionsManager().getCurrentTime();
                        j3d j3dVar2 = new j3d();
                        j3dVar2.g_b = byteArray;
                        l4c l4cVar2 = new l4c();
                        j3dVar2.peer = l4cVar2;
                        l4cVar2.chat_id = encryptedChat.id;
                        l4cVar2.access_hash = encryptedChat.access_hash;
                        j3dVar2.key_fingerprint = Utilities.g(bArr62);
                        tfaVar.getConnectionsManager().sendRequest(j3dVar2, new ofa(tfaVar, encryptedChat, b2), 64);
                    }
                }
            default:
                tfaVar.e.remove(encryptedChat.id);
                if (tL_error == null) {
                    TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) tLObject;
                    encryptedChat2.auth_key = encryptedChat.auth_key;
                    encryptedChat2.user_id = encryptedChat.user_id;
                    encryptedChat2.seq_in = encryptedChat.seq_in;
                    encryptedChat2.seq_out = encryptedChat.seq_out;
                    encryptedChat2.key_create_date = encryptedChat.key_create_date;
                    encryptedChat2.key_use_count_in = encryptedChat.key_use_count_in;
                    encryptedChat2.key_use_count_out = encryptedChat.key_use_count_out;
                    tfaVar.getMessagesStorage().b2(encryptedChat2);
                    tfaVar.getMessagesController().m4(encryptedChat2, false);
                    an.h3(new mfa(tfaVar, encryptedChat2, (byte) 1));
                    break;
                }
                break;
        }
    }
}
