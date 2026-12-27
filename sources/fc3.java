// default package

import android.content.Context;
import android.graphics.BitmapFactory;
import android.net.Uri;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class fc3 implements qm0 {
    public static final hyb e = e6h.a(new d70((byte) 1));
    public final du7 a;
    public final ea7 b;
    public final BitmapFactory.Options c;
    public final int d;

    public fc3(mqh mqhVar) {
        this.b = new ea7((Context) mqhVar.b, (byte) 20);
        du7 du7Var = (du7) mqhVar.c;
        if (du7Var == null) {
            du7Var = (du7) e.get();
            du7Var.getClass();
        }
        this.a = du7Var;
        this.c = (BitmapFactory.Options) mqhVar.d;
        this.d = mqhVar.a;
    }

    @Override // qm0
    public final vk6 M(f67 f67Var) {
        byte[] bArr = f67Var.k;
        if (bArr != null) {
            return S(bArr);
        }
        Uri uri = f67Var.n;
        if (uri != null) {
            return a(uri);
        }
        return null;
    }

    @Override // qm0
    public final vk6 S(byte[] bArr) {
        return this.a.a(new ec3(this, bArr, (byte) 0));
    }

    public final vk6 a(Uri uri) {
        return this.a.a(new ec3(this, uri, (byte) 1));
    }
}
