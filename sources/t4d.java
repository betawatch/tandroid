// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class t4d extends w4d {
    public boolean a = false;
    public int b = 0;
    public final /* synthetic */ u4d c;

    public t4d(u4d u4dVar) {
        this.c = u4dVar;
    }

    @Override // w4d, v4d
    public final void b() {
        if (this.a) {
            return;
        }
        this.a = true;
        w4d w4dVar = (w4d) this.c.e;
        if (w4dVar != null) {
            w4dVar.b();
        }
    }

    @Override // v4d
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        u4d u4dVar = this.c;
        if (i == ((ArrayList) u4dVar.c).size()) {
            w4d w4dVar = (w4d) u4dVar.e;
            if (w4dVar != null) {
                w4dVar.c();
            }
            this.b = 0;
            this.a = false;
            u4dVar.b = false;
        }
    }
}
