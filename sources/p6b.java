// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class p6b extends FrameLayout {
    public final l6b a;
    public final View b;

    public p6b(Context context, h8c h8cVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, mgf.o(-1, -1));
        n9c.h(l8c.b5, h8cVar, view);
        l6b l6bVar = new l6b(context, h8cVar);
        this.a = l6bVar;
        addView(l6bVar, mgf.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        n9c.Z(this, getContext(), R.drawable.greydivider_top, l8c.V6);
    }

    public void setCallBack(k6b k6bVar) {
        this.a.setCallback(k6bVar);
    }
}
