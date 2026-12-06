// default package

import android.net.Uri;
import android.util.Base64;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class e93 extends vg0 {
    public r93 a;
    public byte[] b;
    public int c;
    public int d;

    @Override // l93
    public final void close() {
        if (this.b != null) {
            this.b = null;
            transferEnded();
        }
        this.a = null;
    }

    @Override // l93
    public final Uri getUri() {
        r93 r93Var = this.a;
        if (r93Var != null) {
            return r93Var.a;
        }
        return null;
    }

    @Override // l93
    public final long open(r93 r93Var) {
        byte[] decode;
        transferInitializing(r93Var);
        this.a = r93Var;
        Uri uri = r93Var.a;
        long j = r93Var.f;
        Uri normalizeScheme = uri.normalizeScheme();
        String scheme = normalizeScheme.getScheme();
        u4f.h("data".equals(scheme), "Unsupported scheme: %s", scheme);
        String schemeSpecificPart = normalizeScheme.getSchemeSpecificPart();
        String str = dkc.a;
        String[] split = schemeSpecificPart.split(",", -1);
        if (split.length != 2) {
            throw new u48("Unexpected URI format: " + normalizeScheme, null, true, 0);
        }
        String str2 = split[1];
        if (split[0].contains(";base64")) {
            try {
                decode = Base64.decode(str2, 0);
                this.b = decode;
            } catch (IllegalArgumentException e) {
                throw new u48(f10.i("Error while parsing Base64 encoded string: ", str2), e, true, 0);
            }
        } else {
            decode = URLDecoder.decode(str2, StandardCharsets.US_ASCII.name()).getBytes(StandardCharsets.UTF_8);
            this.b = decode;
        }
        long j2 = r93Var.e;
        if (j2 > decode.length) {
            this.b = null;
            throw new o93(2008);
        }
        int i = (int) j2;
        this.c = i;
        int length = decode.length - i;
        this.d = length;
        if (j != -1) {
            this.d = (int) Math.min(length, j);
        }
        transferStarted(r93Var);
        return j != -1 ? j : this.d;
    }

    @Override // d93
    public final int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.d;
        if (i3 == 0) {
            return -1;
        }
        int min = Math.min(i2, i3);
        byte[] bArr2 = this.b;
        String str = dkc.a;
        System.arraycopy(bArr2, this.c, bArr, i, min);
        this.c += min;
        this.d -= min;
        bytesTransferred(min);
        return min;
    }
}
