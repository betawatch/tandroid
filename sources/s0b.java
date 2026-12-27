// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class s0b {
    public final int a;
    public final int b;
    public final r0b c;
    public final /* synthetic */ t0b d;

    public s0b(t0b t0bVar, Context context, int i) {
        this.d = t0bVar;
        this.b = i;
        int i2 = t0bVar.d2;
        t0bVar.d2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new r0b(this, context, i);
    }
}
