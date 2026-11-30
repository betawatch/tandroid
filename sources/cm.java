// default package

import android.graphics.Rect;
import android.text.Layout;
import android.view.View;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class cm implements em {
    public final WeakReference a;
    public final boolean b;
    public Layout c;
    public hm d;
    public Rect e;
    public wl f;
    public xv3 h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;

    public cm(View view, boolean z) {
        this.a = new WeakReference(view);
        this.b = z;
    }

    @Override // em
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
