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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ob implements i93 {
    public final i93 a;
    public final byte[] b;
    public final byte[] c;
    public CipherInputStream d;

    public ob(i93 i93Var, byte[] bArr, byte[] bArr2) {
        this.a = i93Var;
        this.b = bArr;
        this.c = bArr2;
    }

    @Override // i93
    public final void addTransferListener(b1f b1fVar) {
        b1fVar.getClass();
        this.a.addTransferListener(b1fVar);
    }

    @Override // i93
    public final void close() {
        if (this.d != null) {
            this.d = null;
            this.a.close();
        }
    }

    @Override // i93
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // i93
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // i93
    public final long open(o93 o93Var) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                cipher.init(2, new SecretKeySpec(this.b, "AES"), new IvParameterSpec(this.c));
                m93 m93Var = new m93(this.a, o93Var);
                this.d = new CipherInputStream(m93Var, cipher);
                if (m93Var.d) {
                    return -1L;
                }
                m93Var.a.open(m93Var.b);
                m93Var.d = true;
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                cze.i(e);
                return 0L;
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            cze.i(e2);
            return 0L;
        }
    }

    @Override // a93
    public final int read(byte[] bArr, int i, int i2) {
        this.d.getClass();
        int read = this.d.read(bArr, i, i2);
        if (read < 0) {
            return -1;
        }
        return read;
    }
}
