// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class v2d implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v2d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((dxc) obj).run();
                break;
            default:
                s5d s5dVar = (s5d) obj;
                s5dVar.a.c(!r3.b(), true);
                s5dVar.c.setEnabled(s5dVar.a.b());
                s5dVar.c.animate().alpha(s5dVar.a.b() ? 1.0f : 0.5f).start();
                break;
        }
    }
}
