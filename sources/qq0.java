// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class qq0 {
    public final ArrayList a = new ArrayList();
    public int b;

    public final void a() {
        this.a.add(new rq0[]{new tq0(4, 2131753050, 0)});
    }

    public final void b(dd ddVar) {
        if (ddVar != null) {
            rq0[][] rq0VarArr = (rq0[][]) ddVar.c;
            int length = rq0VarArr.length;
            for (int i = 0; i < length; i++) {
                int length2 = rq0VarArr[i].length;
                rq0[] rq0VarArr2 = new rq0[length2];
                for (int i2 = 0; i2 < length2; i2++) {
                    rq0VarArr2[i2] = rq0VarArr[i][i2];
                }
                ArrayList arrayList = this.a;
                arrayList.add(rq0VarArr2);
                if ((ddVar.b & (1 << i)) != 0 && !arrayList.isEmpty()) {
                    this.b |= 1 << (arrayList.size() - 1);
                }
            }
        }
    }

    public final dd c() {
        ArrayList arrayList = this.a;
        return new dd((rq0[][]) arrayList.toArray(new rq0[arrayList.size()][]), this.b, (byte) 2);
    }
}
