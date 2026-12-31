// default package

import android.content.Context;
import android.content.pm.PackageInfo;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ml0 implements ldg {
    public final Context a;

    public ml0(Context context) {
        context.getClass();
        this.a = context;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0068, code lost:
    
        if (android.os.Build.VERSION.SDK_INT >= 26) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006f, code lost:
    
        if (android.os.Build.VERSION.SDK_INT >= 34) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int c(qq4 qq4Var) {
        String str = qq4Var.t;
        if (str == null || !rj7.k(str)) {
            return dd8.b(0, 0, 0, 0);
        }
        String str2 = qq4Var.t;
        str2.getClass();
        switch (str2) {
            case "image/jpeg":
            case "image/webp":
            case "image/bmp":
            case "image/png":
                return dd8.b(4, 0, 0, 0);
        }
        return dd8.b(1, 0, 0, 0);
    }

    @Override // pdg
    public final Object a() {
        return this.a;
    }

    public final PackageInfo b(int i, String str) {
        return this.a.getPackageManager().getPackageInfo(str, i);
    }
}
