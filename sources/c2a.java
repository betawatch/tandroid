// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class c2a implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e2a b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ c2a(e2a e2aVar, boolean z, byte b) {
        this.a = b;
        this.b = e2aVar;
        this.c = z;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        e2a e2aVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = e2aVar.a2;
                if (z) {
                    e2aVar.b2.addAll(list);
                }
                if (e2aVar.l2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    e2aVar.e1(true, true);
                    e2aVar.a1(true);
                    break;
                }
                break;
            default:
                e2aVar.V0(z, (Pair) obj);
                break;
        }
    }
}
