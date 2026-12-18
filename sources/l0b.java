// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class l0b {
    public final int a;
    public final int b;
    public final k0b c;
    public final /* synthetic */ m0b d;

    public l0b(m0b m0bVar, Context context, int i) {
        this.d = m0bVar;
        this.b = i;
        int i2 = m0bVar.c2;
        m0bVar.c2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new k0b(this, context, i);
    }
}
