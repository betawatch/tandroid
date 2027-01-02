// default package

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.GestureDetector;
import android.view.animation.OvershootInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class j3a extends s2a {
    public final /* synthetic */ v9b R;
    public final /* synthetic */ p3a S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3a(p3a p3aVar, v9b v9bVar, Context context) {
        super(context);
        this.S = p3aVar;
        this.R = v9bVar;
        this.x = -1;
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.M = new GestureDetector(new q2a(this, (byte) 0));
        this.d = new Scroller(context, new OvershootInterpolator());
        this.L = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, im2.p(-16777216, jq7.p2)});
    }

    @Override // s2a
    public final void b(int i) {
        r9b r9bVar;
        p3a p3aVar = this.S;
        k3a k3aVar = p3aVar.I;
        if (p3aVar.x) {
            return;
        }
        if (k3aVar.getCurrentItem() != i) {
            try {
                k3aVar.x(i, false);
            } catch (Throwable th) {
                xc4.g(th, true);
                k3aVar.getAdapter().g();
                k3aVar.x(i, false);
            }
        }
        v9b v9bVar = this.R;
        if (v9bVar.R0 == null || (r9bVar = v9bVar.x0) == null) {
            return;
        }
        if (i < 10) {
            r9bVar.j(false);
        } else if (i >= this.I.size() - 10) {
            v9bVar.x0.j(true);
        }
    }
}
