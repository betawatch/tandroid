// default package

import android.graphics.Rect;
import android.text.Layout;
import android.view.View;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
