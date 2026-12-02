// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class ab7 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ fg7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public /* synthetic */ ab7(fg7 fg7Var, long j, long j2, ArrayList arrayList) {
        this.b = fg7Var;
        this.d = j;
        this.e = j2;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fg7 fg7Var = this.b;
        switch (b) {
            case 0:
                vi7 messagesStorage = fg7Var.getMessagesStorage();
                int i = (int) this.e;
                long j = this.d;
                ArrayList arrayList = this.c;
                fg7Var.getMessagesStorage().T1(j, -j, arrayList, messagesStorage.P0(j, arrayList, false, true, 5, i));
                break;
            case 1:
                fg7 fg7Var2 = this.b;
                ArrayList arrayList2 = this.c;
                long j2 = this.d;
                gl.d3(new za7(fg7Var2, arrayList2, j2, (byte) 1));
                vi7 messagesStorage2 = fg7Var2.getMessagesStorage();
                long j3 = this.e;
                messagesStorage2.F(arrayList2, j3);
                fg7Var2.getMessagesStorage().T1(j3, j2, arrayList2, fg7Var2.getMessagesStorage().P0(j3, arrayList2, false, true, 0, 0));
                break;
            default:
                x3c x3cVar = fg7Var.getMessagesController().h4;
                long j4 = this.d;
                long j5 = this.e;
                x3cVar.B(0, j4, j5, false);
                fg7Var.getMessagesStorage().j2(0, j4, j5, false);
                fg7Var.getNotificationCenter().k(or7.c5, Long.valueOf(j4), Long.valueOf(j5), 0, this.c);
                break;
        }
    }

    public /* synthetic */ ab7(fg7 fg7Var, long j, ArrayList arrayList, long j2) {
        this.b = fg7Var;
        this.d = j;
        this.c = arrayList;
        this.e = j2;
    }

    public /* synthetic */ ab7(fg7 fg7Var, ArrayList arrayList, long j, long j2) {
        this.b = fg7Var;
        this.c = arrayList;
        this.d = j;
        this.e = j2;
    }
}
