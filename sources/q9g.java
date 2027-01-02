// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class q9g implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r9g b;

    public /* synthetic */ q9g(r9g r9gVar, byte b) {
        this.a = b;
        this.b = r9gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        r9g r9gVar = this.b;
        switch (b) {
            case 0:
                z zVar = r9gVar.e;
                if (zVar != null) {
                    zVar.f(r9gVar.w);
                    break;
                }
                break;
            default:
                z zVar2 = r9gVar.e;
                if (zVar2 != null) {
                    zVar2.f(r9gVar.w);
                    break;
                }
                break;
        }
    }
}
