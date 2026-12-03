// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class rq4 implements lv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rq4(iv2 iv2Var, jv2 jv2Var) {
        this.a = (byte) 3;
        this.b = jv2Var;
    }

    @Override // lv2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                sq4 sq4Var = (sq4) obj;
                if (sq4Var == null) {
                    sq4Var = new sq4(-3);
                }
                ((n17) this.b).N(sq4Var);
                return;
            case 1:
                sq4 sq4Var2 = (sq4) obj;
                synchronized (tq4.c) {
                    lra lraVar = tq4.d;
                    ArrayList arrayList = (ArrayList) lraVar.get((String) this.b);
                    if (arrayList == null) {
                        return;
                    }
                    lraVar.remove((String) this.b);
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((lv2) arrayList.get(i)).accept(sq4Var2);
                    }
                    return;
                }
            case 2:
                ArrayList arrayList2 = new ArrayList();
                ((zi0) ((ah0) this.b).b).f((ej0) obj, arrayList2);
                return;
            default:
                ((jv2) this.b).d((ej0) obj);
                return;
        }
    }

    public /* synthetic */ rq4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
