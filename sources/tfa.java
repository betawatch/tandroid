// default package

import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class tfa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oha b;
    public final /* synthetic */ String c;
    public final /* synthetic */ List d;

    public /* synthetic */ tfa(oha ohaVar, String str, List list, byte b) {
        this.a = b;
        this.b = ohaVar;
        this.c = str;
        this.d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        oha ohaVar = this.b;
        switch (b) {
            case 0:
                ohaVar.r.remove(str);
                list.remove(str);
                break;
            default:
                ohaVar.r.remove(str);
                list.remove(str);
                break;
        }
    }
}
