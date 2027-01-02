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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qb implements p63 {
    public final p63 a;
    public final byte[] b;
    public final byte[] c;
    public CipherInputStream d;

    public qb(p63 p63Var, byte[] bArr, byte[] bArr2) {
        this.a = p63Var;
        this.b = bArr;
        this.c = bArr2;
    }

    @Override // p63
    public final void addTransferListener(m9f m9fVar) {
        m9fVar.getClass();
        this.a.addTransferListener(m9fVar);
    }

    @Override // p63
    public final void close() {
        if (this.d != null) {
            this.d = null;
            this.a.close();
        }
    }

    @Override // p63
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // p63
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // p63
    public final long open(v63 v63Var) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                cipher.init(2, new SecretKeySpec(this.b, "AES"), new IvParameterSpec(this.c));
                t63 t63Var = new t63(this.a, v63Var);
                this.d = new CipherInputStream(t63Var, cipher);
                if (t63Var.d) {
                    return -1L;
                }
                t63Var.a.open(t63Var.b);
                t63Var.d = true;
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                o7f.i(e);
                return 0L;
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            o7f.i(e2);
            return 0L;
        }
    }

    @Override // h63
    public final int read(byte[] bArr, int i, int i2) {
        this.d.getClass();
        int read = this.d.read(bArr, i, i2);
        if (read < 0) {
            return -1;
        }
        return read;
    }
}
