// default package

import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qh3 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ dk3 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ HashSet f;

    public /* synthetic */ qh3(dk3 dk3Var, int i, ArrayList arrayList, boolean z, HashSet hashSet) {
        this.b = dk3Var;
        this.d = i;
        this.c = arrayList;
        this.e = z;
        this.f = hashSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.g4(this.d, this.c, this.e, this.f);
                break;
            default:
                this.b.S4(this.c, this.d, false, this.e, this.f);
                break;
        }
    }

    public /* synthetic */ qh3(dk3 dk3Var, ArrayList arrayList, int i, boolean z, HashSet hashSet) {
        this.b = dk3Var;
        this.c = arrayList;
        this.d = i;
        this.e = z;
        this.f = hashSet;
    }
}
