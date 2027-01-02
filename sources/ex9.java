// default package

import android.util.SparseArray;
import java.math.BigInteger;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ex9 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jx9 b;
    public final /* synthetic */ eub c;

    public /* synthetic */ ex9(jx9 jx9Var, eub eubVar, byte b) {
        this.a = b;
        this.b = jx9Var;
        this.c = eubVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte[] bArr;
        byte b = this.a;
        eub eubVar = this.c;
        jx9 jx9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = jx9Var.e;
                if (bvbVar != null) {
                    sparseArray.remove(eubVar.id);
                    break;
                } else {
                    fmd fmdVar = (fmd) tLObject;
                    if (tLObject instanceof gmd) {
                        byte[] bArr2 = fmdVar.p;
                        int i = fmdVar.g;
                        Pattern pattern = Utilities.a;
                        if (!ConnectionsManager.native_isGoodPrime(bArr2, i)) {
                            sparseArray.remove(eubVar.id);
                            jx9Var.f(eubVar.id, false);
                            break;
                        } else {
                            hg7 messagesStorage = jx9Var.getMessagesStorage();
                            byte[] bArr3 = fmdVar.p;
                            messagesStorage.K();
                            messagesStorage.y = bArr3;
                            hg7 messagesStorage2 = jx9Var.getMessagesStorage();
                            int i2 = fmdVar.g;
                            messagesStorage2.K();
                            messagesStorage2.H = i2;
                            hg7 messagesStorage3 = jx9Var.getMessagesStorage();
                            int i3 = fmdVar.version;
                            messagesStorage3.K();
                            messagesStorage3.x = i3;
                            hg7 messagesStorage4 = jx9Var.getMessagesStorage();
                            hg7 messagesStorage5 = jx9Var.getMessagesStorage();
                            messagesStorage5.K();
                            int i4 = messagesStorage5.x;
                            hg7 messagesStorage6 = jx9Var.getMessagesStorage();
                            messagesStorage6.K();
                            int i5 = messagesStorage6.H;
                            hg7 messagesStorage7 = jx9Var.getMessagesStorage();
                            messagesStorage7.K();
                            messagesStorage4.a.b(new kq1((Object) messagesStorage4, i4, i5, (Object) messagesStorage7.y, (byte) 10));
                        }
                    }
                    byte[] bArr4 = new byte[256];
                    for (int i6 = 0; i6 < 256; i6++) {
                        bArr4[i6] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ fmdVar.random[i6]);
                    }
                    eubVar.a_or_b = bArr4;
                    eubVar.seq_in = -1;
                    eubVar.seq_out = 0;
                    hg7 messagesStorage8 = jx9Var.getMessagesStorage();
                    messagesStorage8.K();
                    byte b2 = 1;
                    BigInteger bigInteger = new BigInteger(1, messagesStorage8.y);
                    jx9Var.getMessagesStorage().K();
                    BigInteger modPow = BigInteger.valueOf(r4.H).modPow(new BigInteger(1, bArr4), bigInteger);
                    BigInteger bigInteger2 = new BigInteger(1, eubVar.g_a);
                    if (!Utilities.x(bigInteger2, bigInteger)) {
                        sparseArray.remove(eubVar.id);
                        jx9Var.f(eubVar.id, false);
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
                            eubVar.auth_key = byteArray2;
                            eubVar.key_create_date = jx9Var.getConnectionsManager().getCurrentTime();
                            m7e m7eVar = new m7e();
                            m7eVar.g_b = byteArray;
                            jzb jzbVar = new jzb();
                            m7eVar.peer = jzbVar;
                            jzbVar.chat_id = eubVar.id;
                            jzbVar.access_hash = eubVar.access_hash;
                            m7eVar.key_fingerprint = Utilities.g(bArr6);
                            jx9Var.getConnectionsManager().sendRequest(m7eVar, new ex9(jx9Var, eubVar, b2), 64);
                            break;
                        } else {
                            bArr = new byte[256];
                            System.arraycopy(byteArray2, byteArray2.length - 256, bArr, 0, 256);
                        }
                        byteArray2 = bArr;
                        byte[] n2 = Utilities.n(byteArray2);
                        byte[] bArr62 = new byte[8];
                        System.arraycopy(n2, n2.length - 8, bArr62, 0, 8);
                        eubVar.auth_key = byteArray2;
                        eubVar.key_create_date = jx9Var.getConnectionsManager().getCurrentTime();
                        m7e m7eVar2 = new m7e();
                        m7eVar2.g_b = byteArray;
                        jzb jzbVar2 = new jzb();
                        m7eVar2.peer = jzbVar2;
                        jzbVar2.chat_id = eubVar.id;
                        jzbVar2.access_hash = eubVar.access_hash;
                        m7eVar2.key_fingerprint = Utilities.g(bArr62);
                        jx9Var.getConnectionsManager().sendRequest(m7eVar2, new ex9(jx9Var, eubVar, b2), 64);
                    }
                }
            default:
                jx9Var.e.remove(eubVar.id);
                if (bvbVar == null) {
                    eub eubVar2 = (eub) tLObject;
                    eubVar2.auth_key = eubVar.auth_key;
                    eubVar2.user_id = eubVar.user_id;
                    eubVar2.seq_in = eubVar.seq_in;
                    eubVar2.seq_out = eubVar.seq_out;
                    eubVar2.key_create_date = eubVar.key_create_date;
                    eubVar2.key_use_count_in = eubVar.key_use_count_in;
                    eubVar2.key_use_count_out = eubVar.key_use_count_out;
                    jx9Var.getMessagesStorage().c2(eubVar2);
                    jx9Var.getMessagesController().k4(eubVar2, false);
                    pm.h3(new cx9(jx9Var, eubVar2, (byte) 2));
                    break;
                }
                break;
        }
    }
}
