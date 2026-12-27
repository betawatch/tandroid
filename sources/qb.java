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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qb implements dc3 {
    public final dc3 a;
    public final byte[] b;
    public final byte[] c;
    public CipherInputStream d;

    public qb(dc3 dc3Var, byte[] bArr, byte[] bArr2) {
        this.a = dc3Var;
        this.b = bArr;
        this.c = bArr2;
    }

    @Override // dc3
    public final void addTransferListener(k5e k5eVar) {
        k5eVar.getClass();
        this.a.addTransferListener(k5eVar);
    }

    @Override // dc3
    public final void close() {
        if (this.d != null) {
            this.d = null;
            this.a.close();
        }
    }

    @Override // dc3
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // dc3
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // dc3
    public final long open(jc3 jc3Var) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                cipher.init(2, new SecretKeySpec(this.b, "AES"), new IvParameterSpec(this.c));
                hc3 hc3Var = new hc3(this.a, jc3Var);
                this.d = new CipherInputStream(hc3Var, cipher);
                if (hc3Var.d) {
                    return -1L;
                }
                hc3Var.a.open(hc3Var.b);
                hc3Var.d = true;
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                mvd.j(e);
                return 0L;
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            mvd.j(e2);
            return 0L;
        }
    }

    @Override // vb3
    public final int read(byte[] bArr, int i, int i2) {
        this.d.getClass();
        int read = this.d.read(bArr, i, i2);
        if (read < 0) {
            return -1;
        }
        return read;
    }
}
