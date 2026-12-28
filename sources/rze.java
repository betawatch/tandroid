// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class rze implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i0f b;
    public final /* synthetic */ long c;

    public /* synthetic */ rze(i0f i0fVar, long j, byte b) {
        this.a = b;
        this.b = i0fVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        i0f i0fVar = this.b;
        switch (b) {
            case 0:
                yv7.f(i0fVar.currentAccount).k(yv7.Q1, Long.valueOf(j));
                break;
            default:
                ArrayList arrayList = (ArrayList) i0fVar.n.X.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        xa7 xa7Var = (xa7) arrayList.get(i);
                        if (xa7Var == null || xa7Var.k == null) {
                            arrayList2.add(null);
                        } else {
                            arrayList2.add(i0fVar.getMessagesStorage().f0(xa7Var.j1(), xa7.E0(xa7Var.k)));
                        }
                    }
                    nm.h3(new jy6((Object) i0fVar, (Object) arrayList2, (Object) arrayList, (byte) 5));
                    break;
                }
                break;
        }
    }
}
