// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ar4 implements lv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ar4(iv2 iv2Var, jv2 jv2Var) {
        this.a = (byte) 3;
        this.b = jv2Var;
    }

    @Override // lv2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                br4 br4Var = (br4) obj;
                if (br4Var == null) {
                    br4Var = new br4(-3);
                }
                ((y17) this.b).O(br4Var);
                return;
            case 1:
                br4 br4Var2 = (br4) obj;
                synchronized (cr4.c) {
                    xsa xsaVar = cr4.d;
                    ArrayList arrayList = (ArrayList) xsaVar.get((String) this.b);
                    if (arrayList == null) {
                        return;
                    }
                    xsaVar.remove((String) this.b);
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((lv2) arrayList.get(i)).accept(br4Var2);
                    }
                    return;
                }
            case 2:
                ArrayList arrayList2 = new ArrayList();
                ((aj0) ((bh0) this.b).b).b((fj0) obj, arrayList2);
                return;
            default:
                ((jv2) this.b).d((fj0) obj);
                return;
        }
    }

    public /* synthetic */ ar4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
