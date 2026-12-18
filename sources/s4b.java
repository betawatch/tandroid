// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class s4b extends FrameLayout {
    public final o4b a;
    public final View b;

    public s4b(Context context, f6c f6cVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, zdf.o(-1, -1));
        m7c.h(j6c.b5, f6cVar, view);
        o4b o4bVar = new o4b(context, f6cVar);
        this.a = o4bVar;
        addView(o4bVar, zdf.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        m7c.Z(this, getContext(), R.drawable.greydivider_top, j6c.V6);
    }

    public void setCallBack(n4b n4bVar) {
        this.a.setCallback(n4bVar);
    }
}
