// default package

import android.view.View;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class k5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m5a b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ k5a(m5a m5aVar, Integer num, byte b) {
        this.a = b;
        this.b = m5aVar;
        this.c = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m5a m5aVar = this.b;
        switch (b) {
            case 0:
                m5aVar.d(this.c);
                break;
            default:
                Integer num = this.c;
                if (num != null) {
                    try {
                        m5aVar.T.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    f4a f4aVar = (f4a) m5aVar;
                    q5a q5aVar = f4aVar.W.e;
                    List list = q5a.e2;
                    q5aVar.j();
                    swb swbVar = new swb();
                    View view = f4aVar.U;
                    long j = ((z4a) view).e.documentId;
                    swbVar.document_id = j;
                    q5aVar.n(view, Long.valueOf(j), ((z4a) f4aVar.U).e.document, f4aVar.V, num);
                    if (f4aVar.V == null) {
                        cw6.e0(q5aVar.c0).G1(swbVar);
                        break;
                    }
                }
                break;
        }
    }
}
