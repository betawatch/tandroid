package androidx.car.app.utils;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements nr9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ RemoteUtils$SurfaceCallbackStub b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;

    public /* synthetic */ b(RemoteUtils$SurfaceCallbackStub remoteUtils$SurfaceCallbackStub, float f, float f2, byte b) {
        this.a = b;
        this.b = remoteUtils$SurfaceCallbackStub;
        this.c = f;
        this.d = f2;
    }

    @Override // nr9
    public final Object a() {
        Object lambda$onClick$7;
        Object lambda$onScroll$4;
        Object lambda$onFling$5;
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        RemoteUtils$SurfaceCallbackStub remoteUtils$SurfaceCallbackStub = this.b;
        switch (b) {
            case 0:
                lambda$onClick$7 = remoteUtils$SurfaceCallbackStub.lambda$onClick$7(f2, f);
                return lambda$onClick$7;
            case 1:
                lambda$onScroll$4 = remoteUtils$SurfaceCallbackStub.lambda$onScroll$4(f2, f);
                return lambda$onScroll$4;
            default:
                lambda$onFling$5 = remoteUtils$SurfaceCallbackStub.lambda$onFling$5(f2, f);
                return lambda$onFling$5;
        }
    }
}
