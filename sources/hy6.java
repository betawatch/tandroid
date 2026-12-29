// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class hy6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zz6 b;
    public final /* synthetic */ ifd c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ long e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ int h;
    public final /* synthetic */ int n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ int w;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ hy6(zz6 zz6Var, ifd ifdVar, int i, long j, ArrayList arrayList, int i2, int i3, boolean z, int i4, int i5, byte b) {
        this.a = b;
        this.b = zz6Var;
        this.c = ifdVar;
        this.d = i;
        this.e = j;
        this.f = arrayList;
        this.h = i2;
        this.n = i3;
        this.r = z;
        this.s = i4;
        this.w = i5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                nm.h3(new hy6(this.b, this.c, this.d ? 1 : 0, this.e, this.f, this.h, this.n, this.r, this.s, this.w, (byte) 1));
                break;
            default:
                ifd ifdVar = this.c;
                int i = ifdVar.count;
                zz6 zz6Var = this.b;
                mk7 messagesController = zz6Var.getMessagesController();
                ArrayList<k2d> arrayList = ifdVar.users;
                boolean z = this.d;
                messagesController.o4(arrayList, z);
                zz6Var.getMessagesController().h4(ifdVar.chats, z);
                zz6Var.getNotificationCenter().k(35, Long.valueOf(this.e), Integer.valueOf(i), this.f, Integer.valueOf(this.h), Integer.valueOf(this.n), Boolean.valueOf(this.r), Boolean.valueOf(this.s != 0), Integer.valueOf(this.w));
                break;
        }
    }
}
