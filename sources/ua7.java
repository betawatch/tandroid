// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class ua7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fg7 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ ua7(fg7 fg7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = fg7Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        fg7 fg7Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new ua7(fg7Var, arrayList, (byte) 2));
                return;
            case 1:
                gl.d3(new ua7(fg7Var, arrayList, (byte) 3));
                return;
            case 2:
                fg7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 3:
                fg7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 4:
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    fg7Var.getNotificationCenter().k(80, arrayList.get(i));
                }
                return;
            case 5:
                break;
            case 6:
                fg7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 7:
                gl.d3(new ua7(fg7Var, arrayList, (byte) 8));
                return;
            default:
                fg7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            fg7Var.n4(fg7Var.j1(-((Long) arrayList.get(i2)).longValue()), 0L);
        }
    }
}
