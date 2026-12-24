// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tac implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yac b;

    public /* synthetic */ tac(yac yacVar, byte b) {
        this.a = b;
        this.b = yacVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yac yacVar = this.b;
        switch (b) {
            case 0:
                new lv8((e) yacVar, 11, false).show();
                break;
            default:
                yacVar.e.requestFocus();
                bm.I3(yacVar.e);
                break;
        }
    }
}
