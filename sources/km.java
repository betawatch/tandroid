// default package

import android.graphics.Rect;
import android.text.Layout;
import android.view.View;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class km implements mm {
    public final WeakReference a;
    public final boolean b;
    public Layout c;
    public pm d;
    public Rect e;
    public em f;
    public px3 h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;

    public km(View view, boolean z) {
        this.a = new WeakReference(view);
        this.b = z;
    }

    @Override // mm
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
