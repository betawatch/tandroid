// default package

import android.graphics.Rect;
import android.text.Layout;
import android.view.View;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class kn implements mn {
    public final WeakReference a;
    public final boolean b;
    public Layout c;
    public pn d;
    public Rect e;
    public en f;
    public sx3 h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;

    public kn(View view, boolean z) {
        this.a = new WeakReference(view);
        this.b = z;
    }

    @Override // mn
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
