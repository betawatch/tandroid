// default package

import android.content.Context;
import android.os.Bundle;
import java.util.Set;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class rdd extends icd implements u35, v35 {
    public static final mv5 l = wdd.a;
    public final Context c;
    public final le9 d;
    public final mv5 e;
    public final Set f;
    public final zf4 i;
    public oqa j;
    public fdd k;

    public rdd(Context context, le9 le9Var, zf4 zf4Var) {
        super((byte) 1);
        this.c = context;
        this.d = le9Var;
        this.i = zf4Var;
        this.f = (Set) zf4Var.b;
        this.e = l;
    }

    @Override // icd
    public final void U(led ledVar) {
        this.d.post(new dxd((Object) this, (Object) ledVar, false, (byte) 13));
    }

    @Override // u35
    public final void onConnected(Bundle bundle) {
        this.j.B(this);
    }

    @Override // v35
    public final void onConnectionFailed(ru2 ru2Var) {
        this.k.b(ru2Var);
    }

    @Override // u35
    public final void onConnectionSuspended(int i) {
        fdd fddVar = this.k;
        ddd dddVar = (ddd) fddVar.f.s.get(fddVar.b);
        if (dddVar != null) {
            if (dddVar.k) {
                dddVar.k(new ru2(17, null, null));
            } else {
                dddVar.onConnectionSuspended(i);
            }
        }
    }
}
