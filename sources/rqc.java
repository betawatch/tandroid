// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class rqc extends uqc {
    public boolean a = false;
    public int b = 0;
    public final /* synthetic */ sqc c;

    public rqc(sqc sqcVar) {
        this.c = sqcVar;
    }

    @Override // uqc, tqc
    public final void b() {
        if (this.a) {
            return;
        }
        this.a = true;
        uqc uqcVar = (uqc) this.c.e;
        if (uqcVar != null) {
            uqcVar.b();
        }
    }

    @Override // tqc
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        sqc sqcVar = this.c;
        if (i == ((ArrayList) sqcVar.c).size()) {
            uqc uqcVar = (uqc) sqcVar.e;
            if (uqcVar != null) {
                uqcVar.c();
            }
            this.b = 0;
            this.a = false;
            sqcVar.b = false;
        }
    }
}
