// default package

import android.net.Uri;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class qb implements ib3 {
    public final ib3 a;
    public final byte[] b;
    public final byte[] c;
    public CipherInputStream d;

    public qb(ib3 ib3Var, byte[] bArr, byte[] bArr2) {
        this.a = ib3Var;
        this.b = bArr;
        this.c = bArr2;
    }

    @Override // ib3
    public final void addTransferListener(olc olcVar) {
        olcVar.getClass();
        this.a.addTransferListener(olcVar);
    }

    @Override // ib3
    public final void close() {
        if (this.d != null) {
            this.d = null;
            this.a.close();
        }
    }

    @Override // ib3
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // ib3
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // ib3
    public final long open(ob3 ob3Var) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                cipher.init(2, new SecretKeySpec(this.b, "AES"), new IvParameterSpec(this.c));
                mb3 mb3Var = new mb3(this.a, ob3Var);
                this.d = new CipherInputStream(mb3Var, cipher);
                if (mb3Var.d) {
                    return -1L;
                }
                mb3Var.a.open(mb3Var.b);
                mb3Var.d = true;
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                nhc.n(e);
                return 0L;
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            nhc.n(e2);
            return 0L;
        }
    }

    @Override // ab3
    public final int read(byte[] bArr, int i, int i2) {
        this.d.getClass();
        int read = this.d.read(bArr, i, i2);
        if (read < 0) {
            return -1;
        }
        return read;
    }
}
