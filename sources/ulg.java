// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ulg extends dkg {
    public final /* synthetic */ ylg r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ulg(ylg ylgVar) {
        super((byte) 2);
        this.r = ylgVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        ylg ylgVar = this.r;
        pni.a(i, ylgVar.w);
        Object[] objArr = ylgVar.s;
        int i2 = i << 1;
        Object obj = objArr[i2];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.w;
    }
}
