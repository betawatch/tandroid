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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class pb implements l93 {
    public final l93 a;
    public final byte[] b;
    public final byte[] c;
    public CipherInputStream d;

    public pb(l93 l93Var, byte[] bArr, byte[] bArr2) {
        this.a = l93Var;
        this.b = bArr;
        this.c = bArr2;
    }

    @Override // l93
    public final void addTransferListener(nac nacVar) {
        nacVar.getClass();
        this.a.addTransferListener(nacVar);
    }

    @Override // l93
    public final void close() {
        if (this.d != null) {
            this.d = null;
            this.a.close();
        }
    }

    @Override // l93
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // l93
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // l93
    public final long open(r93 r93Var) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                cipher.init(2, new SecretKeySpec(this.b, "AES"), new IvParameterSpec(this.c));
                p93 p93Var = new p93(this.a, r93Var);
                this.d = new CipherInputStream(p93Var, cipher);
                if (p93Var.d) {
                    return -1L;
                }
                p93Var.a.open(p93Var.b);
                p93Var.d = true;
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                fpb.d(e);
                return 0L;
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            fpb.d(e2);
            return 0L;
        }
    }

    @Override // d93
    public final int read(byte[] bArr, int i, int i2) {
        this.d.getClass();
        int read = this.d.read(bArr, i, i2);
        if (read < 0) {
            return -1;
        }
        return read;
    }
}
