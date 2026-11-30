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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class mb implements q73 {
    public final q73 a;
    public final byte[] b;
    public final byte[] c;
    public CipherInputStream d;

    public mb(q73 q73Var, byte[] bArr, byte[] bArr2) {
        this.a = q73Var;
        this.b = bArr;
        this.c = bArr2;
    }

    @Override // q73
    public final void addTransferListener(m5c m5cVar) {
        m5cVar.getClass();
        this.a.addTransferListener(m5cVar);
    }

    @Override // q73
    public final void close() {
        if (this.d != null) {
            this.d = null;
            this.a.close();
        }
    }

    @Override // q73
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // q73
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // q73
    public final long open(w73 w73Var) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                cipher.init(2, new SecretKeySpec(this.b, "AES"), new IvParameterSpec(this.c));
                u73 u73Var = new u73(this.a, w73Var);
                this.d = new CipherInputStream(u73Var, cipher);
                if (u73Var.d) {
                    return -1L;
                }
                u73Var.a.open(u73Var.b);
                u73Var.d = true;
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                wtb.m(e);
                return 0L;
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            wtb.m(e2);
            return 0L;
        }
    }

    @Override // i73
    public final int read(byte[] bArr, int i, int i2) {
        this.d.getClass();
        int read = this.d.read(bArr, i, i2);
        if (read < 0) {
            return -1;
        }
        return read;
    }
}
