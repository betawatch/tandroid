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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class a0d extends nsc {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ rxb c;
    public final /* synthetic */ Rect d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ur7[] f;

    public a0d(ArrayList arrayList, Context context, rxb rxbVar, Rect rect, int i, ur7[] ur7VarArr) {
        this.a = arrayList;
        this.b = context;
        this.c = rxbVar;
        this.d = rect;
        this.e = i;
        this.f = ur7VarArr;
    }

    @Override // nsc
    public final void b(View view, int i, int i2) {
        FrameLayout frameLayout = (FrameLayout) view;
        frameLayout.removeAllViews();
        frameLayout.addView(z0d.l0(this.b, this.e, (TL_wallet.walletTransaction) this.a.get(i), null, null, null, null, this.c, this.f, true), x2f.c(-2.0f, -1));
    }

    @Override // nsc
    public final View d(int i) {
        FrameLayout frameLayout = new FrameLayout(this.b);
        int M = bm.M(20.0f);
        int i2 = vxb.X5;
        rxb rxbVar = this.c;
        ShapeDrawable Z = vxb.Z(M, 0, vxb.u0(i2, rxbVar));
        Rect rect = this.d;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) Z, rect.left, 0, rect.right, 0);
        tyb M2 = xyb.M(i2);
        frameLayout.setBackground(insetDrawable);
        xyb.j(frameLayout, insetDrawable, M2, null, rxbVar);
        return frameLayout;
    }

    @Override // nsc
    public final int e() {
        return this.a.size();
    }
}
