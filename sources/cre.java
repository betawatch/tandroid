// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class cre {
    public final a94[] a;
    public final boolean b;
    public final char c;

    /* JADX WARN: Multi-variable type inference failed */
    public cre(a94[] a94VarArr, boolean z, int i) {
        this.a = a94VarArr;
        boolean z2 = false;
        if (a94VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static bre b() {
        bre breVar = new bre();
        breVar.b = true;
        breVar.d = (char) 0;
        return breVar;
    }

    public abstract void c(a35 a35Var, TaskCompletionSource taskCompletionSource);
}
