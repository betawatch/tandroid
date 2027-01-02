// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class p5f implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ int b;
    public final /* synthetic */ t5f c;

    public p5f(t5f t5fVar, long j, int i) {
        this.c = t5fVar;
        this.a = j;
        this.b = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        if (bvbVar == null) {
            ald aldVar = (ald) tLObject;
            t5f t5fVar = this.c;
            rd7 messagesController = t5fVar.getMessagesController();
            int i = aldVar.pts;
            int i2 = aldVar.pts_count;
            long j = this.a;
            messagesController.a4(i, i2, j);
            int i3 = aldVar.offset;
            if (i3 > 0) {
                t5fVar.d(this.b, i3, j);
            }
        }
    }
}
