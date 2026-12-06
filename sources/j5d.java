// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class j5d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ou b;

    public /* synthetic */ j5d(ou ouVar, byte b) {
        this.a = b;
        this.b = ouVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ou ouVar = this.b;
        switch (b) {
            case 0:
                boolean z = ouVar.a0;
                bu0 bu0Var = ouVar.c0;
                if (!z) {
                    bu0Var.clearFocus();
                    ul.v1(bu0Var);
                    break;
                } else {
                    bu0Var.requestFocus();
                    ul.G3(bu0Var);
                    break;
                }
            default:
                ouVar.B0 = true;
                if (ouVar.getParent() != null) {
                    ouVar.getParent().requestDisallowInterceptTouchEvent(true);
                }
                try {
                    ouVar.performHapticFeedback(0, 1);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
