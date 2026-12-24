// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class e6d extends h6d {
    public boolean a = false;
    public int b = 0;
    public final /* synthetic */ f6d c;

    public e6d(f6d f6dVar) {
        this.c = f6dVar;
    }

    @Override // h6d, g6d
    public final void b() {
        if (this.a) {
            return;
        }
        this.a = true;
        h6d h6dVar = (h6d) this.c.e;
        if (h6dVar != null) {
            h6dVar.b();
        }
    }

    @Override // g6d
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        f6d f6dVar = this.c;
        if (i == ((ArrayList) f6dVar.c).size()) {
            h6d h6dVar = (h6d) f6dVar.e;
            if (h6dVar != null) {
                h6dVar.c();
            }
            this.b = 0;
            this.a = false;
            f6dVar.b = false;
        }
    }
}
