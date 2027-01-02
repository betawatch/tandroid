// default package

import android.graphics.Rect;
import android.text.Layout;
import android.view.View;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kn implements mn {
    public final WeakReference a;
    public final boolean b;
    public Layout c;
    public pn d;
    public Rect e;
    public en f;
    public hw3 h;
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
