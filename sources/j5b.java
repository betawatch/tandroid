// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class j5b extends FrameLayout {
    public final f5b a;
    public final View b;

    public j5b(Context context, bqd bqdVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, hyg.o(-1, -1));
        hrd.h(fqd.b5, bqdVar, view);
        f5b f5bVar = new f5b(context, bqdVar);
        this.a = f5bVar;
        addView(f5bVar, hyg.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        hrd.Z(this, getContext(), R.drawable.greydivider_top, fqd.V6);
    }

    public void setCallBack(e5b e5bVar) {
        this.a.setCallback(e5bVar);
    }
}
