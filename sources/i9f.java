// default package

import java.io.File;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class i9f implements fq7 {
    public final /* synthetic */ String a;
    public final /* synthetic */ jq7 b;
    public final /* synthetic */ n57 c;

    public i9f(String str, jq7 jq7Var, n57 n57Var, gb2 gb2Var) {
        this.a = str;
        this.b = jq7Var;
        this.c = n57Var;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.a.equals(objArr[0])) {
            jq7 jq7Var = this.b;
            int i3 = jq7.a2;
            jq7Var.n(this, i3);
            jq7Var.n(this, jq7.b2);
            n57 n57Var = this.c;
            if (i == i3 && objArr.length > 1) {
                Object obj = objArr[1];
                if (obj instanceof File) {
                    l9f.D(n57Var, ((File) obj).getAbsolutePath());
                    return;
                }
            }
            l9f.r(n57Var);
        }
    }
}
