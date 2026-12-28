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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class cnf extends lff {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ wie c;
    public final /* synthetic */ Rect d;
    public final /* synthetic */ int e;
    public final /* synthetic */ fs7[] f;

    public cnf(ArrayList arrayList, Context context, wie wieVar, Rect rect, int i, fs7[] fs7VarArr) {
        this.a = arrayList;
        this.b = context;
        this.c = wieVar;
        this.d = rect;
        this.e = i;
        this.f = fs7VarArr;
    }

    @Override // lff
    public final void b(View view, int i, int i2) {
        FrameLayout frameLayout = (FrameLayout) view;
        frameLayout.removeAllViews();
        frameLayout.addView(cof.s0(this.b, this.e, (TL_wallet.walletTransaction) this.a.get(i), null, null, null, null, this.c, this.f, true), nqh.c(-2.0f, -1));
    }

    @Override // lff
    public final View d(int i) {
        FrameLayout frameLayout = new FrameLayout(this.b);
        int M = nm.M(20.0f);
        int i2 = aje.X5;
        wie wieVar = this.c;
        ShapeDrawable a0 = aje.a0(M, 0, aje.u0(i2, wieVar));
        Rect rect = this.d;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) a0, rect.left, 0, rect.right, 0);
        yje M2 = cke.M(i2);
        frameLayout.setBackground(insetDrawable);
        cke.j(frameLayout, insetDrawable, M2, null, wieVar);
        return frameLayout;
    }

    @Override // lff
    public final int e() {
        return this.a.size();
    }
}
