// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class r29 {
    public final short a;
    public final Object b;
    public final Object c;
    public Object d;

    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public r29(long j, i9b i9bVar) {
        this.a = (int) j;
        this.c = i9bVar;
        String str = pjf.a;
        this.b = Executors.newSingleThreadScheduledExecutor(new yr2("WatchdogTimer", (byte) 2));
    }

    public final int a() {
        short s = this.a;
        if (s != 2) {
            return s != 3 ? 0 : 512;
        }
        return 2048;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public r29(int i, String str, int i2, ArrayList arrayList, byte[] bArr) {
        List unmodifiableList;
        this.c = str;
        this.a = i2;
        if (arrayList == null) {
            unmodifiableList = Collections.EMPTY_LIST;
        } else {
            unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
        }
        this.d = unmodifiableList;
        this.b = bArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public r29(UUID uuid, int i, byte[] bArr, UUID[] uuidArr) {
        this.c = uuid;
        this.a = i;
        this.b = bArr;
        this.d = uuidArr;
    }
}
