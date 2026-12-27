// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u1e implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a2e b;

    public /* synthetic */ u1e(a2e a2eVar, byte b) {
        this.a = b;
        this.b = a2eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a2e a2eVar = this.b;
        switch (b) {
            case 0:
                new w19((e) a2eVar, 11, false).show();
                break;
            default:
                a2eVar.e.requestFocus();
                an.J3(a2eVar.e);
                break;
        }
    }
}
