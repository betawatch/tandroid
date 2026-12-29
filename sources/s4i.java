// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class s4i extends a43 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s4i(byte b) {
        super((byte) 4);
        this.b = b;
    }

    @Override // a43
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                b2i b2iVar = (b2i) obj;
                do7 c = do7.c();
                return new n3i(c.b(), (ssa) c.a(ssa.class), new u2i(do7.c().b(), b2iVar), b2iVar.a);
            case 1:
                do7 c2 = do7.c();
                return new a7i(c2.b(), (ssa) c2.a(ssa.class), new r6i(do7.c().b(), (e6i) obj));
            case 2:
                do7 c3 = do7.c();
                return new v9i(c3.b(), (ssa) c3.a(ssa.class), new j9i(do7.c().b(), (c9i) obj));
            case 3:
                do7 c4 = do7.c();
                Context b = do7.c().b();
                ArrayList arrayList = new ArrayList();
                ((eii) obj).getClass();
                w2g w2gVar = new w2g();
                k71 k71Var = k71.e;
                h4f.b(b);
                h4f.a().c(k71Var);
                k71.d.contains(new w64("json"));
                arrayList.add(w2gVar);
                return new bji(c4.b(), (ssa) c4.a(ssa.class));
            default:
                do7 c5 = do7.c();
                return new mki(c5.b(), (ssa) c5.a(ssa.class), new hki(do7.c().b(), (aki) obj));
        }
    }
}
