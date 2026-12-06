// default package

import java.io.FileOutputStream;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class on7 extends cz2 {
    public FileOutputStream a;
    public long b;
    public /* synthetic */ Object c;
    public final /* synthetic */ fje d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public on7(fje fjeVar, bz2 bz2Var) {
        super(bz2Var);
        this.d = fjeVar;
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.h(null, this);
    }
}
