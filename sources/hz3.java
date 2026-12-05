// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class hz3 extends lse {
    public final /* synthetic */ bk a;

    public hz3(bk bkVar) {
        this.a = bkVar;
    }

    @Override // lse
    public final void a(Throwable th) {
        ((lz3) this.a.b).d(th);
    }

    @Override // lse
    public final void b(ofa ofaVar) {
        bk bkVar = this.a;
        bkVar.c = ofaVar;
        bkVar.a = new aj2((ofa) bkVar.c, new gl2((byte) 19), ((lz3) bkVar.b).h);
        lz3 lz3Var = (lz3) bkVar.b;
        ArrayList arrayList = new ArrayList();
        lz3Var.a.writeLock().lock();
        try {
            lz3Var.c = (byte) 1;
            arrayList.addAll(lz3Var.b);
            lz3Var.b.clear();
            lz3Var.a.writeLock().unlock();
            lz3Var.d.post(new jz3(arrayList, lz3Var.c, null));
        } catch (Throwable th) {
            lz3Var.a.writeLock().unlock();
            throw th;
        }
    }
}
