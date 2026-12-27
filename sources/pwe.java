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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class pwe extends xoe {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ krd c;
    public final /* synthetic */ Rect d;
    public final /* synthetic */ int e;
    public final /* synthetic */ lz7[] f;

    public pwe(ArrayList arrayList, Context context, krd krdVar, Rect rect, int i, lz7[] lz7VarArr) {
        this.a = arrayList;
        this.b = context;
        this.c = krdVar;
        this.d = rect;
        this.e = i;
        this.f = lz7VarArr;
    }

    @Override // xoe
    public final void b(View view, int i, int i2) {
        FrameLayout frameLayout = (FrameLayout) view;
        frameLayout.removeAllViews();
        frameLayout.addView(pxe.s0(this.b, this.e, (TL_wallet.walletTransaction) this.a.get(i), null, null, null, null, this.c, this.f, true), tzg.c(-2.0f, -1));
    }

    @Override // xoe
    public final View d(int i) {
        FrameLayout frameLayout = new FrameLayout(this.b);
        int M = an.M(20.0f);
        int i2 = ord.X5;
        krd krdVar = this.c;
        ShapeDrawable a0 = ord.a0(M, 0, ord.u0(i2, krdVar));
        Rect rect = this.d;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) a0, rect.left, 0, rect.right, 0);
        msd M2 = qsd.M(i2);
        frameLayout.setBackground(insetDrawable);
        qsd.j(frameLayout, insetDrawable, M2, null, krdVar);
        return frameLayout;
    }

    @Override // xoe
    public final int e() {
        return this.a.size();
    }
}
