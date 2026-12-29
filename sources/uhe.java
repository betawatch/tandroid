// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class uhe {
    public final tc4[] a;
    public final boolean b;
    public final char c;

    /* JADX WARN: Multi-variable type inference failed */
    public uhe(tc4[] tc4VarArr, boolean z, int i) {
        this.a = tc4VarArr;
        boolean z2 = false;
        if (tc4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static the b() {
        the theVar = new the();
        theVar.b = true;
        theVar.d = (char) 0;
        return theVar;
    }

    public abstract void c(q75 q75Var, TaskCompletionSource taskCompletionSource);
}
