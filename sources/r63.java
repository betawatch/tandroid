// default package

import android.content.Context;
import android.graphics.BitmapFactory;
import android.net.Uri;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class r63 implements ll0 {
    public static final fdb e = wbi.a(new i60((byte) 1));
    public final yh7 a;
    public final yg2 b;
    public final BitmapFactory.Options c;
    public final int d;

    public r63(gti gtiVar) {
        this.b = new yg2((Context) gtiVar.b);
        yh7 yh7Var = (yh7) gtiVar.c;
        if (yh7Var == null) {
            yh7Var = (yh7) e.get();
            yh7Var.getClass();
        }
        this.a = yh7Var;
        this.c = (BitmapFactory.Options) gtiVar.d;
        this.d = gtiVar.a;
    }

    @Override // ll0
    public final f96 L(xu6 xu6Var) {
        byte[] bArr = xu6Var.k;
        if (bArr != null) {
            return V(bArr);
        }
        Uri uri = xu6Var.n;
        if (uri != null) {
            return a(uri);
        }
        return null;
    }

    @Override // ll0
    public final f96 V(byte[] bArr) {
        return this.a.a(new q63(this, bArr, (byte) 0));
    }

    public final f96 a(Uri uri) {
        return this.a.a(new q63(this, uri, (byte) 1));
    }
}
