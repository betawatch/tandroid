// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class hrc extends krc {
    public boolean a = false;
    public int b = 0;
    public final /* synthetic */ irc c;

    public hrc(irc ircVar) {
        this.c = ircVar;
    }

    @Override // krc, jrc
    public final void b() {
        if (this.a) {
            return;
        }
        this.a = true;
        krc krcVar = (krc) this.c.e;
        if (krcVar != null) {
            krcVar.b();
        }
    }

    @Override // jrc
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        irc ircVar = this.c;
        if (i == ((ArrayList) ircVar.c).size()) {
            krc krcVar = (krc) ircVar.e;
            if (krcVar != null) {
                krcVar.c();
            }
            this.b = 0;
            this.a = false;
            ircVar.b = false;
        }
    }
}
