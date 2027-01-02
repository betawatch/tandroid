// default package

import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class a5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u6a b;
    public final /* synthetic */ String c;
    public final /* synthetic */ List d;

    public /* synthetic */ a5a(u6a u6aVar, String str, List list, byte b) {
        this.a = b;
        this.b = u6aVar;
        this.c = str;
        this.d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        u6a u6aVar = this.b;
        switch (b) {
            case 0:
                u6aVar.r.remove(str);
                list.remove(str);
                break;
            default:
                u6aVar.r.remove(str);
                list.remove(str);
                break;
        }
    }
}
