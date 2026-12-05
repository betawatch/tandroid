// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class o2d implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o2d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((wwc) obj).run();
                break;
            default:
                l5d l5dVar = (l5d) obj;
                l5dVar.a.c(!r3.b(), true);
                l5dVar.c.setEnabled(l5dVar.a.b());
                l5dVar.c.animate().alpha(l5dVar.a.b() ? 1.0f : 0.5f).start();
                break;
        }
    }
}
