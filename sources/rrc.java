// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class rrc extends urc {
    public boolean a = false;
    public int b = 0;
    public final /* synthetic */ src c;

    public rrc(src srcVar) {
        this.c = srcVar;
    }

    @Override // urc, trc
    public final void b() {
        if (this.a) {
            return;
        }
        this.a = true;
        urc urcVar = (urc) this.c.e;
        if (urcVar != null) {
            urcVar.b();
        }
    }

    @Override // trc
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        src srcVar = this.c;
        if (i == ((ArrayList) srcVar.c).size()) {
            urc urcVar = (urc) srcVar.e;
            if (urcVar != null) {
                urcVar.c();
            }
            this.b = 0;
            this.a = false;
            srcVar.b = false;
        }
    }
}
