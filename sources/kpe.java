// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class kpe extends npe {
    public boolean a = false;
    public int b = 0;
    public final /* synthetic */ lpe c;

    public kpe(lpe lpeVar) {
        this.c = lpeVar;
    }

    @Override // npe, mpe
    public final void b() {
        if (this.a) {
            return;
        }
        this.a = true;
        npe npeVar = (npe) this.c.e;
        if (npeVar != null) {
            npeVar.b();
        }
    }

    @Override // mpe
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        lpe lpeVar = this.c;
        if (i == ((ArrayList) lpeVar.c).size()) {
            npe npeVar = (npe) lpeVar.e;
            if (npeVar != null) {
                npeVar.c();
            }
            this.b = 0;
            this.a = false;
            lpeVar.b = false;
        }
    }
}
