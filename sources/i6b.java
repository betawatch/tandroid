// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class i6b extends FrameLayout {
    public final e6b a;
    public final View b;

    public i6b(Context context, krd krdVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, tzg.o(-1, -1));
        qsd.h(ord.b5, krdVar, view);
        e6b e6bVar = new e6b(context, krdVar);
        this.a = e6bVar;
        addView(e6bVar, tzg.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        qsd.Z(this, getContext(), R.drawable.greydivider_top, ord.V6);
    }

    public void setCallBack(d6b d6bVar) {
        this.a.setCallback(d6bVar);
    }
}
