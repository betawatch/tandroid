// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class nr0 {
    public final ArrayList a = new ArrayList();
    public int b;

    public final void a() {
        this.a.add(new or0[]{new qr0(4, 2131753051, 0)});
    }

    public final void b(qd qdVar) {
        if (qdVar != null) {
            or0[][] or0VarArr = (or0[][]) qdVar.c;
            int length = or0VarArr.length;
            for (int i = 0; i < length; i++) {
                int length2 = or0VarArr[i].length;
                or0[] or0VarArr2 = new or0[length2];
                for (int i2 = 0; i2 < length2; i2++) {
                    or0VarArr2[i2] = or0VarArr[i][i2];
                }
                ArrayList arrayList = this.a;
                arrayList.add(or0VarArr2);
                if ((qdVar.b & (1 << i)) != 0 && !arrayList.isEmpty()) {
                    this.b |= 1 << (arrayList.size() - 1);
                }
            }
        }
    }

    public final qd c() {
        ArrayList arrayList = this.a;
        return new qd((or0[][]) arrayList.toArray(new or0[arrayList.size()][]), this.b, (byte) 2);
    }
}
