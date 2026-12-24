// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gbb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wbb b;

    public /* synthetic */ gbb(wbb wbbVar, byte b) {
        this.a = b;
        this.b = wbbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wbb wbbVar = this.b;
        switch (b) {
            case 0:
                wbbVar.J1 = true;
                wbbVar.A0(null);
                bm.h3(new gbb(wbbVar, (byte) 1), 240L);
                break;
            case 1:
                wbbVar.dismiss();
                break;
            default:
                lbb lbbVar = wbbVar.o1;
                lbbVar.G = false;
                lbbVar.invalidate();
                break;
        }
    }
}
