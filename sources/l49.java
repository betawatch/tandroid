// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.UUID;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class l49 {
    public final short a;
    public final byte[] b;
    public final Object c;
    public final Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public l49(int i, String str, int i2, ArrayList arrayList, byte[] bArr) {
        this.c = str;
        this.a = i2;
        this.d = arrayList == null ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(arrayList);
        this.b = bArr;
    }

    public final int a() {
        short s = this.a;
        if (s != 2) {
            return s != 3 ? 0 : 512;
        }
        return 2048;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public l49(UUID uuid, int i, byte[] bArr, UUID[] uuidArr) {
        this.c = uuid;
        this.a = i;
        this.b = bArr;
        this.d = uuidArr;
    }
}
