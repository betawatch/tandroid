// default package

import java.util.Iterator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class qfa implements kfa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qfa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // kfa
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                lfa lfaVar = new lfa();
                lfaVar.c = ((b06) obj).create(lfaVar, lfaVar);
                return lfaVar;
            default:
                return (Iterator) obj;
        }
    }
}
