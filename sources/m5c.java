// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class m5c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r5c b;

    public /* synthetic */ m5c(r5c r5cVar, byte b) {
        this.a = b;
        this.b = r5cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        r5c r5cVar = this.b;
        switch (b) {
            case 0:
                new tr8((e) r5cVar, 11, false).show();
                break;
            default:
                r5cVar.e.requestFocus();
                ul.G3(r5cVar.e);
                break;
        }
    }
}
