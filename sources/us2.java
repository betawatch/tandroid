// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class us2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qjf b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ bvb d;

    public /* synthetic */ us2(qjf qjfVar, TLObject tLObject, bvb bvbVar, byte b) {
        this.a = b;
        this.b = qjfVar;
        this.c = tLObject;
        this.d = bvbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bvb bvbVar = this.d;
        TLObject tLObject = this.c;
        qjf qjfVar = this.b;
        switch (b) {
            case 0:
                qjfVar.a(tLObject, bvbVar);
                break;
            case 1:
                qjfVar.a(tLObject instanceof wrd ? ((wrd) tLObject).status : null, bvbVar);
                break;
            case 2:
                qjfVar.a(tLObject instanceof kjd ? (kjd) tLObject : null, bvbVar);
                break;
            default:
                qjfVar.a(tLObject, bvbVar);
                break;
        }
    }
}
