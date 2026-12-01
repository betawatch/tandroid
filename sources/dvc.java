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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class dvc extends pnc {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ ysb c;
    public final /* synthetic */ Rect d;
    public final /* synthetic */ int e;
    public final /* synthetic */ wo7[] f;

    public dvc(ArrayList arrayList, Context context, ysb ysbVar, Rect rect, int i, wo7[] wo7VarArr) {
        this.a = arrayList;
        this.b = context;
        this.c = ysbVar;
        this.d = rect;
        this.e = i;
        this.f = wo7VarArr;
    }

    @Override // pnc
    public final void b(View view, int i, int i2) {
        FrameLayout frameLayout = (FrameLayout) view;
        frameLayout.removeAllViews();
        frameLayout.addView(cwc.j0(this.b, this.e, (TL_wallet.walletTransaction) this.a.get(i), null, null, null, null, this.c, this.f, true), uxe.c(-2.0f, -1));
    }

    @Override // pnc
    public final View d(int i) {
        FrameLayout frameLayout = new FrameLayout(this.b);
        int M = gl.M(20.0f);
        int i2 = ctb.d6;
        ysb ysbVar = this.c;
        ShapeDrawable c0 = ctb.c0(M, 0, ctb.v0(i2, ysbVar));
        Rect rect = this.d;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) c0, rect.left, 0, rect.right, 0);
        wtb M2 = aub.M(i2);
        frameLayout.setBackground(insetDrawable);
        aub.j(frameLayout, insetDrawable, M2, null, ysbVar);
        return frameLayout;
    }

    @Override // pnc
    public final int e() {
        return this.a.size();
    }
}
