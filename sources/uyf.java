// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class uyf extends krf {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ ave c;
    public final /* synthetic */ Rect d;
    public final /* synthetic */ int e;
    public final /* synthetic */ qm7[] f;

    public uyf(ArrayList arrayList, Context context, ave aveVar, Rect rect, int i, qm7[] qm7VarArr) {
        this.a = arrayList;
        this.b = context;
        this.c = aveVar;
        this.d = rect;
        this.e = i;
        this.f = qm7VarArr;
    }

    @Override // krf
    public final void b(View view, int i, int i2) {
        FrameLayout frameLayout = (FrameLayout) view;
        frameLayout.removeAllViews();
        frameLayout.addView(szf.s0(this.b, this.e, (TL_wallet.walletTransaction) this.a.get(i), null, null, null, null, this.c, this.f, true), f2i.c(-2.0f, -1));
    }

    @Override // krf
    public final View d(int i) {
        FrameLayout frameLayout = new FrameLayout(this.b);
        int M = pm.M(20.0f);
        int i2 = eve.X5;
        ave aveVar = this.c;
        ShapeDrawable a0 = eve.a0(M, 0, eve.u0(i2, aveVar));
        Rect rect = this.d;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) a0, rect.left, 0, rect.right, 0);
        bwe M2 = fwe.M(i2);
        frameLayout.setBackground(insetDrawable);
        fwe.j(frameLayout, insetDrawable, M2, null, aveVar);
        return frameLayout;
    }

    @Override // krf
    public final int e() {
        return this.a.size();
    }
}
