// default package

import android.content.Context;
import android.os.Bundle;
import java.util.Set;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class qdd extends hcd implements v35, w35 {
    public static final nv5 l = vdd.a;
    public final Context c;
    public final le9 d;
    public final nv5 e;
    public final Set f;
    public final ag4 i;
    public oqa j;
    public edd k;

    public qdd(Context context, le9 le9Var, ag4 ag4Var) {
        super((byte) 1);
        this.c = context;
        this.d = le9Var;
        this.i = ag4Var;
        this.f = (Set) ag4Var.b;
        this.e = l;
    }

    @Override // hcd
    public final void U(ked kedVar) {
        this.d.post(new cxd((Object) this, (Object) kedVar, false, (byte) 13));
    }

    @Override // v35
    public final void onConnected(Bundle bundle) {
        this.j.B(this);
    }

    @Override // w35
    public final void onConnectionFailed(su2 su2Var) {
        this.k.b(su2Var);
    }

    @Override // v35
    public final void onConnectionSuspended(int i) {
        edd eddVar = this.k;
        cdd cddVar = (cdd) eddVar.f.s.get(eddVar.b);
        if (cddVar != null) {
            if (cddVar.k) {
                cddVar.k(new su2(17, null, null));
            } else {
                cddVar.onConnectionSuspended(i);
            }
        }
    }
}
