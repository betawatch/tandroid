// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class nd4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ud4 b;
    public final /* synthetic */ d6e c;
    public final /* synthetic */ Object[] d;

    public /* synthetic */ nd4(ud4 ud4Var, d6e d6eVar, Object[] objArr, byte b) {
        this.a = b;
        this.b = ud4Var;
        this.c = d6eVar;
        this.d = objArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = this.d;
        ud4 ud4Var = this.b;
        switch (b) {
            case 0:
                ud4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (k6a) objArr[4], ((Boolean) objArr[5]).booleanValue());
                break;
            default:
                ud4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (k6a) objArr[4], ((Boolean) objArr[5]).booleanValue());
                break;
        }
    }
}
