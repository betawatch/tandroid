// default package

import android.graphics.Rect;
import android.text.Layout;
import android.view.View;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class in implements kn {
    public final WeakReference a;
    public final boolean b;
    public Layout c;
    public nn d;
    public Rect e;
    public cn f;
    public kz3 h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;

    public in(View view, boolean z) {
        this.a = new WeakReference(view);
        this.b = z;
    }

    @Override // kn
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
