// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class s4f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y4f b;

    public /* synthetic */ s4f(y4f y4fVar, byte b) {
        this.a = b;
        this.b = y4fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y4f y4fVar = this.b;
        switch (b) {
            case 0:
                new gq8((e) y4fVar, 11, false).show();
                break;
            default:
                y4fVar.e.requestFocus();
                pm.J3(y4fVar.e);
                break;
        }
    }
}
