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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qb implements ec3 {
    public final ec3 a;
    public final byte[] b;
    public final byte[] c;
    public CipherInputStream d;

    public qb(ec3 ec3Var, byte[] bArr, byte[] bArr2) {
        this.a = ec3Var;
        this.b = bArr;
        this.c = bArr2;
    }

    @Override // ec3
    public final void addTransferListener(w6e w6eVar) {
        w6eVar.getClass();
        this.a.addTransferListener(w6eVar);
    }

    @Override // ec3
    public final void close() {
        if (this.d != null) {
            this.d = null;
            this.a.close();
        }
    }

    @Override // ec3
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // ec3
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // ec3
    public final long open(kc3 kc3Var) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                cipher.init(2, new SecretKeySpec(this.b, "AES"), new IvParameterSpec(this.c));
                ic3 ic3Var = new ic3(this.a, kc3Var);
                this.d = new CipherInputStream(ic3Var, cipher);
                if (ic3Var.d) {
                    return -1L;
                }
                ic3Var.a.open(ic3Var.b);
                ic3Var.d = true;
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                zwd.j(e);
                return 0L;
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            zwd.j(e2);
            return 0L;
        }
    }

    @Override // wb3
    public final int read(byte[] bArr, int i, int i2) {
        this.d.getClass();
        int read = this.d.read(bArr, i, i2);
        if (read < 0) {
            return -1;
        }
        return read;
    }
}
