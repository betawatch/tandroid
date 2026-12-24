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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class qb implements mc3 {
    public final mc3 a;
    public final byte[] b;
    public final byte[] c;
    public CipherInputStream d;

    public qb(mc3 mc3Var, byte[] bArr, byte[] bArr2) {
        this.a = mc3Var;
        this.b = bArr;
        this.c = bArr2;
    }

    @Override // mc3
    public final void addTransferListener(snc sncVar) {
        sncVar.getClass();
        this.a.addTransferListener(sncVar);
    }

    @Override // mc3
    public final void close() {
        if (this.d != null) {
            this.d = null;
            this.a.close();
        }
    }

    @Override // mc3
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // mc3
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // mc3
    public final long open(sc3 sc3Var) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                cipher.init(2, new SecretKeySpec(this.b, "AES"), new IvParameterSpec(this.c));
                qc3 qc3Var = new qc3(this.a, sc3Var);
                this.d = new CipherInputStream(qc3Var, cipher);
                if (qc3Var.d) {
                    return -1L;
                }
                qc3Var.a.open(qc3Var.b);
                qc3Var.d = true;
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                w5c.m(e);
                return 0L;
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            w5c.m(e2);
            return 0L;
        }
    }

    @Override // ec3
    public final int read(byte[] bArr, int i, int i2) {
        this.d.getClass();
        int read = this.d.read(bArr, i, i2);
        if (read < 0) {
            return -1;
        }
        return read;
    }
}
