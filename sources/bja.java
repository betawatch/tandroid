// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bja implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mja b;

    public /* synthetic */ bja(mja mjaVar, byte b) {
        this.a = b;
        this.b = mjaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mja mjaVar = this.b;
        switch (b) {
            case 0:
                mjaVar.d0();
                break;
            case 1:
                v11.u(mjaVar.getParentActivity(), jh6.M0(2131752113, null));
                break;
            default:
                mjaVar.c.h3.O(true);
                break;
        }
    }
}
