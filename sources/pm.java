// default package

import android.graphics.Rect;
import android.text.Layout;
import android.view.View;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class pm implements rm {
    public final WeakReference a;
    public final boolean b;
    public Layout c;
    public um d;
    public Rect e;
    public jm f;
    public ux3 h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;

    public pm(View view, boolean z) {
        this.a = new WeakReference(view);
        this.b = z;
    }

    @Override // rm
    public final void invalidate() {
        View view = (View) this.a.get();
        if (view == null) {
            return;
        }
        if (!this.b || view.getParent() == null) {
            view.invalidate();
        } else {
            ((View) view.getParent()).invalidate();
        }
    }
}
