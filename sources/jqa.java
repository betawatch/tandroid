// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jqa extends FrameLayout {
    public final fqa a;
    public final View b;

    public jqa(Context context, wue wueVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, g2i.o(-1, -1));
        bwe.h(ave.b5, wueVar, view);
        fqa fqaVar = new fqa(context, wueVar);
        this.a = fqaVar;
        addView(fqaVar, g2i.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        bwe.Z(this, getContext(), R.drawable.greydivider_top, ave.V6);
    }

    public void setCallBack(eqa eqaVar) {
        this.a.setCallback(eqaVar);
    }
}
