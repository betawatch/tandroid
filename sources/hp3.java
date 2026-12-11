// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hp3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ xkc c;

    public /* synthetic */ hp3(xkc xkcVar, String str) {
        this.c = xkcVar;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xkc xkcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                xkcVar.a(str);
                break;
            default:
                am.f3(new iz8(xkcVar, r69.c(str, am.M(240.0f), a74.c, 0.75f, null), (byte) 19));
                break;
        }
    }

    public /* synthetic */ hp3(String str, xkc xkcVar) {
        this.b = str;
        this.c = xkcVar;
    }
}
