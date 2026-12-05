// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class dr0 {
    public final ArrayList a = new ArrayList();
    public int b;

    public final void a() {
        this.a.add(new er0[]{new gr0(4, 2131753050, 0)});
    }

    public final void b(md mdVar) {
        if (mdVar != null) {
            er0[][] er0VarArr = (er0[][]) mdVar.c;
            int length = er0VarArr.length;
            for (int i = 0; i < length; i++) {
                int length2 = er0VarArr[i].length;
                er0[] er0VarArr2 = new er0[length2];
                for (int i2 = 0; i2 < length2; i2++) {
                    er0VarArr2[i2] = er0VarArr[i][i2];
                }
                ArrayList arrayList = this.a;
                arrayList.add(er0VarArr2);
                if ((mdVar.b & (1 << i)) != 0 && !arrayList.isEmpty()) {
                    this.b |= 1 << (arrayList.size() - 1);
                }
            }
        }
    }

    public final md c() {
        ArrayList arrayList = this.a;
        return new md((er0[][]) arrayList.toArray(new er0[arrayList.size()][]), this.b, (byte) 2);
    }
}
