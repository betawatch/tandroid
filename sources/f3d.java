// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class f3d extends o3d {
    public final /* synthetic */ p3d y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3d(p3d p3dVar, Context context, boolean z, int i, f6c f6cVar) {
        super(i, f6cVar, context, z);
        this.y0 = p3dVar;
    }

    @Override // o3d
    public final void g(float f, int i, int i2) {
        super.g(f, i, i2);
        this.y0.z(f <= 0.5f ? i : i2, i < i2);
    }
}
