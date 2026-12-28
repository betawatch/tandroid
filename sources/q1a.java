// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class q1a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s1a b;

    public /* synthetic */ q1a(s1a s1aVar, byte b) {
        this.a = b;
        this.b = s1aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s1a s1aVar = this.b;
        switch (b) {
            case 0:
                s1aVar.o = false;
                s1aVar.l = false;
                break;
            case 1:
                s1aVar.o = false;
                break;
            case 2:
                s1aVar.k();
                break;
            case 3:
                s1aVar.g(false);
                break;
            default:
                if (!s1aVar.o) {
                    s1aVar.o = true;
                    ArrayList arrayList = new ArrayList(s1aVar.j);
                    xl7 b0 = xl7.b0(s1aVar.a);
                    b0.a.b(new d89((Object) s1aVar, (Object) b0, (Object) arrayList, (byte) 18));
                    break;
                }
                break;
        }
    }
}
