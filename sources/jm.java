// default package

import android.graphics.Rect;
import android.text.Layout;
import android.view.View;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class jm implements lm {
    public final WeakReference a;
    public final boolean b;
    public Layout c;
    public om d;
    public Rect e;
    public dm f;
    public ox3 h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;

    public jm(View view, boolean z) {
        this.a = new WeakReference(view);
        this.b = z;
    }

    @Override // lm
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
