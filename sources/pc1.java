// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class pc1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v8b b;

    public /* synthetic */ pc1(v8b v8bVar, byte b) {
        this.a = b;
        this.b = v8bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v8b v8bVar = this.b;
        switch (b) {
            case 0:
                v8bVar.n();
                break;
            case 1:
                v8bVar.N0 = false;
                v8bVar.O0 = TLObject.FLAG_31;
                v8bVar.invalidate();
                v8bVar.V0.setVisibility(0);
                v8bVar.W0.setVisibility(0);
                break;
            default:
                e9b e9bVar = v8bVar.V1;
                u8b u8bVar = e9bVar.b1;
                if (u8bVar != null) {
                    u8bVar.S = false;
                    u8bVar.b();
                    u8b u8bVar2 = e9bVar.b1;
                    u8bVar2.m(0L);
                    sze szeVar = u8bVar2.J;
                    if (szeVar != null) {
                        szeVar.setProgress(0L);
                        break;
                    }
                }
                break;
        }
    }
}
