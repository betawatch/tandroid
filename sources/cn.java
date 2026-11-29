// default package

import android.graphics.Rect;
import android.text.Layout;
import android.view.View;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class cn implements en {
    public final WeakReference a;
    public final boolean b;
    public Layout c;
    public hn d;
    public Rect e;
    public wm f;
    public qw3 h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;

    public cn(View view, boolean z) {
        this.a = new WeakReference(view);
        this.b = z;
    }

    @Override // en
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
