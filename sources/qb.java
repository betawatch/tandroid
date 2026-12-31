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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qb implements t73 {
    public final t73 a;
    public final byte[] b;
    public final byte[] c;
    public CipherInputStream d;

    public qb(t73 t73Var, byte[] bArr, byte[] bArr2) {
        this.a = t73Var;
        this.b = bArr;
        this.c = bArr2;
    }

    @Override // t73
    public final void addTransferListener(l9f l9fVar) {
        l9fVar.getClass();
        this.a.addTransferListener(l9fVar);
    }

    @Override // t73
    public final void close() {
        if (this.d != null) {
            this.d = null;
            this.a.close();
        }
    }

    @Override // t73
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // t73
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // t73
    public final long open(z73 z73Var) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                cipher.init(2, new SecretKeySpec(this.b, "AES"), new IvParameterSpec(this.c));
                x73 x73Var = new x73(this.a, z73Var);
                this.d = new CipherInputStream(x73Var, cipher);
                if (x73Var.d) {
                    return -1L;
                }
                x73Var.a.open(x73Var.b);
                x73Var.d = true;
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                une.c(e);
                return 0L;
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            une.c(e2);
            return 0L;
        }
    }

    @Override // l73
    public final int read(byte[] bArr, int i, int i2) {
        this.d.getClass();
        int read = this.d.read(bArr, i, i2);
        if (read < 0) {
            return -1;
        }
        return read;
    }
}
