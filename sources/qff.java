// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class qff implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rff b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ j71 d;
    public final /* synthetic */ bvb e;

    public /* synthetic */ qff(rff rffVar, TLObject tLObject, j71 j71Var, bvb bvbVar) {
        this.a = (byte) 1;
        this.b = rffVar;
        this.c = tLObject;
        this.d = j71Var;
        this.e = bvbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xfb xfbVar = xfb.b;
        bvb bvbVar = this.e;
        TLObject tLObject = this.c;
        j71 j71Var = this.d;
        rff rffVar = this.b;
        switch (b) {
            case 0:
                sff sffVar = rffVar.i;
                if (!dja.b(xfbVar, tLObject) || bvbVar != null) {
                    sffVar.getClass();
                    r2 = false;
                }
                j71Var.a(Boolean.valueOf(r2));
                sffVar.getClass();
                break;
            case 1:
                sff sffVar2 = rffVar.i;
                boolean z = tLObject instanceof k8d;
                if (z) {
                    rd7.w1(sffVar2.a).d4((k8d) tLObject, false);
                }
                y41.a(sffVar2.a).b();
                j71Var.a(Boolean.valueOf(z && bvbVar == null));
                break;
            default:
                sff sffVar3 = rffVar.i;
                if (!dja.b(xfbVar, tLObject) || bvbVar != null) {
                    sffVar3.getClass();
                    r2 = false;
                }
                j71Var.a(Boolean.valueOf(r2));
                sffVar3.getClass();
                break;
        }
    }

    public /* synthetic */ qff(rff rffVar, j71 j71Var, TLObject tLObject, bvb bvbVar, byte b) {
        this.a = b;
        this.b = rffVar;
        this.d = j71Var;
        this.c = tLObject;
        this.e = bvbVar;
    }
}
