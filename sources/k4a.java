// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class k4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u6a b;
    public final /* synthetic */ bvb c;
    public final /* synthetic */ e d;
    public final /* synthetic */ d9e e;

    public /* synthetic */ k4a(u6a u6aVar, bvb bvbVar, e eVar, d9e d9eVar, byte b) {
        this.a = b;
        this.b = u6aVar;
        this.c = bvbVar;
        this.d = eVar;
        this.e = d9eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d9e d9eVar = this.e;
        e eVar = this.d;
        bvb bvbVar = this.c;
        u6a u6aVar = this.b;
        switch (b) {
            case 0:
                sk.c0(u6aVar.currentAccount, bvbVar, eVar, d9eVar, new Object[0]);
                break;
            default:
                sk.c0(u6aVar.currentAccount, bvbVar, eVar, d9eVar, new Object[0]);
                break;
        }
    }
}
