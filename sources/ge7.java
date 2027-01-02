// default package

import android.graphics.Typeface;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ge7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hg7 b;
    public final /* synthetic */ eub c;

    public /* synthetic */ ge7(hg7 hg7Var, eub eubVar, byte b) {
        this.a = b;
        this.b = hg7Var;
        this.c = eubVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte[] bArr;
        byte b = this.a;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        eub eubVar = this.c;
        hg7 hg7Var = this.b;
        try {
            try {
                switch (b) {
                    case 0:
                        try {
                            try {
                                byte[] bArr2 = eubVar.key_hash;
                                if ((bArr2 == null || bArr2.length < 16) && (bArr = eubVar.auth_key) != null) {
                                    Typeface typeface = pm.a;
                                    byte[] bArr3 = new byte[16];
                                    System.arraycopy(Utilities.n(bArr), 0, bArr3, 0, 16);
                                    eubVar.key_hash = bArr3;
                                }
                                sQLitePreparedStatement = hg7Var.b.executeFast("UPDATE enc_chats SET data = ?, g = ?, authkey = ?, ttl = ?, layer = ?, seq_in = ?, seq_out = ?, use_count = ?, exchange_id = ?, key_date = ?, fprint = ?, fauthkey = ?, khash = ?, in_seq_no = ?, admin_id = ?, mtproto_seq = ? WHERE uid = ?");
                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(eubVar.getObjectSize());
                                byte[] bArr4 = eubVar.a_or_b;
                                NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(bArr4 != null ? bArr4.length : 1);
                                byte[] bArr5 = eubVar.auth_key;
                                NativeByteBuffer nativeByteBuffer3 = new NativeByteBuffer(bArr5 != null ? bArr5.length : 1);
                                byte[] bArr6 = eubVar.future_auth_key;
                                NativeByteBuffer nativeByteBuffer4 = new NativeByteBuffer(bArr6 != null ? bArr6.length : 1);
                                byte[] bArr7 = eubVar.key_hash;
                                NativeByteBuffer nativeByteBuffer5 = new NativeByteBuffer(bArr7 != null ? bArr7.length : 1);
                                eubVar.serializeToStream(nativeByteBuffer);
                                sQLitePreparedStatement.bindByteBuffer(1, nativeByteBuffer);
                                byte[] bArr8 = eubVar.a_or_b;
                                if (bArr8 != null) {
                                    nativeByteBuffer2.writeBytes(bArr8);
                                }
                                byte[] bArr9 = eubVar.auth_key;
                                if (bArr9 != null) {
                                    nativeByteBuffer3.writeBytes(bArr9);
                                }
                                byte[] bArr10 = eubVar.future_auth_key;
                                if (bArr10 != null) {
                                    nativeByteBuffer4.writeBytes(bArr10);
                                }
                                byte[] bArr11 = eubVar.key_hash;
                                if (bArr11 != null) {
                                    nativeByteBuffer5.writeBytes(bArr11);
                                }
                                sQLitePreparedStatement.bindByteBuffer(2, nativeByteBuffer2);
                                sQLitePreparedStatement.bindByteBuffer(3, nativeByteBuffer3);
                                sQLitePreparedStatement.bindInteger(4, eubVar.ttl);
                                sQLitePreparedStatement.bindInteger(5, eubVar.layer);
                                sQLitePreparedStatement.bindInteger(6, eubVar.seq_in);
                                sQLitePreparedStatement.bindInteger(7, eubVar.seq_out);
                                sQLitePreparedStatement.bindInteger(8, (eubVar.key_use_count_in << 16) | eubVar.key_use_count_out);
                                sQLitePreparedStatement.bindLong(9, eubVar.exchange_id);
                                sQLitePreparedStatement.bindInteger(10, eubVar.key_create_date);
                                sQLitePreparedStatement.bindLong(11, eubVar.future_key_fingerprint);
                                sQLitePreparedStatement.bindByteBuffer(12, nativeByteBuffer4);
                                sQLitePreparedStatement.bindByteBuffer(13, nativeByteBuffer5);
                                sQLitePreparedStatement.bindInteger(14, eubVar.in_seq_no);
                                sQLitePreparedStatement.bindLong(15, eubVar.admin_id);
                                sQLitePreparedStatement.bindInteger(16, eubVar.mtproto_seq);
                                sQLitePreparedStatement.bindInteger(17, eubVar.id);
                                sQLitePreparedStatement.step();
                                nativeByteBuffer.reuse();
                                nativeByteBuffer2.reuse();
                                nativeByteBuffer3.reuse();
                                nativeByteBuffer4.reuse();
                                nativeByteBuffer5.reuse();
                            } catch (Exception e) {
                                hg7Var.p(e, true);
                                if (sQLitePreparedStatement == null) {
                                    return;
                                }
                            }
                            sQLitePreparedStatement.dispose();
                            return;
                        } catch (Throwable th) {
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            throw th;
                        }
                    case 1:
                        try {
                            sQLitePreparedStatement = hg7Var.b.executeFast("UPDATE enc_chats SET ttl = ? WHERE uid = ?");
                            sQLitePreparedStatement.bindInteger(1, eubVar.ttl);
                            sQLitePreparedStatement.bindInteger(2, eubVar.id);
                            sQLitePreparedStatement.step();
                        } catch (Exception e2) {
                            hg7Var.p(e2, true);
                            if (sQLitePreparedStatement == null) {
                                return;
                            }
                        }
                        sQLitePreparedStatement.dispose();
                        return;
                    default:
                        try {
                            sQLitePreparedStatement = hg7Var.b.executeFast("UPDATE enc_chats SET layer = ? WHERE uid = ?");
                            sQLitePreparedStatement.bindInteger(1, eubVar.layer);
                            sQLitePreparedStatement.bindInteger(2, eubVar.id);
                            sQLitePreparedStatement.step();
                        } catch (Exception e3) {
                            hg7Var.p(e3, true);
                            if (sQLitePreparedStatement == null) {
                                return;
                            }
                        }
                        sQLitePreparedStatement.dispose();
                        return;
                }
            } catch (Throwable th2) {
                if (sQLitePreparedStatement != null) {
                    sQLitePreparedStatement.dispose();
                }
                throw th2;
            }
        } catch (Throwable th3) {
            if (sQLitePreparedStatement != null) {
                sQLitePreparedStatement.dispose();
            }
            throw th3;
        }
    }
}
