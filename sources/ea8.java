// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ea8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pa8 b;

    public /* synthetic */ ea8(pa8 pa8Var, byte b) {
        this.a = b;
        this.b = pa8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pa8 pa8Var = this.b;
        switch (b) {
            case 0:
                if (pa8Var.H) {
                    pa8Var.b.invalidate();
                    break;
                }
                break;
            case 1:
                pa8Var.h();
                break;
            default:
                int i = pa8.r0;
                pa8Var.h();
                break;
        }
    }
}
