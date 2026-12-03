// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class cr0 {
    public final ArrayList a = new ArrayList();
    public int b;

    public final void a() {
        this.a.add(new dr0[]{new fr0(4, 2131753050, 0)});
    }

    public final void b(ld ldVar) {
        if (ldVar != null) {
            dr0[][] dr0VarArr = (dr0[][]) ldVar.c;
            int length = dr0VarArr.length;
            for (int i = 0; i < length; i++) {
                int length2 = dr0VarArr[i].length;
                dr0[] dr0VarArr2 = new dr0[length2];
                for (int i2 = 0; i2 < length2; i2++) {
                    dr0VarArr2[i2] = dr0VarArr[i][i2];
                }
                ArrayList arrayList = this.a;
                arrayList.add(dr0VarArr2);
                if ((ldVar.b & (1 << i)) != 0 && !arrayList.isEmpty()) {
                    this.b |= 1 << (arrayList.size() - 1);
                }
            }
        }
    }

    public final ld c() {
        ArrayList arrayList = this.a;
        return new ld((dr0[][]) arrayList.toArray(new dr0[arrayList.size()][]), this.b, (byte) 2);
    }
}
