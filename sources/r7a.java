// default package

import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class r7a implements i7a {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r7a(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // i7a
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                m7a m7aVar = new m7a();
                m7aVar.c = ((fx5) obj).create(m7aVar, m7aVar);
                return m7aVar;
            default:
                return (Iterator) obj;
        }
    }
}
