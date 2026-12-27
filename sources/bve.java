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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class bve extends ine {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ bqd c;
    public final /* synthetic */ Rect d;
    public final /* synthetic */ int e;
    public final /* synthetic */ xy7[] f;

    public bve(ArrayList arrayList, Context context, bqd bqdVar, Rect rect, int i, xy7[] xy7VarArr) {
        this.a = arrayList;
        this.b = context;
        this.c = bqdVar;
        this.d = rect;
        this.e = i;
        this.f = xy7VarArr;
    }

    @Override // ine
    public final void b(View view, int i, int i2) {
        FrameLayout frameLayout = (FrameLayout) view;
        frameLayout.removeAllViews();
        frameLayout.addView(bwe.s0(this.b, this.e, (TL_wallet.walletTransaction) this.a.get(i), null, null, null, null, this.c, this.f, true), hyg.c(-2.0f, -1));
    }

    @Override // ine
    public final View d(int i) {
        FrameLayout frameLayout = new FrameLayout(this.b);
        int M = an.M(20.0f);
        int i2 = fqd.X5;
        bqd bqdVar = this.c;
        ShapeDrawable a0 = fqd.a0(M, 0, fqd.u0(i2, bqdVar));
        Rect rect = this.d;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) a0, rect.left, 0, rect.right, 0);
        drd M2 = hrd.M(i2);
        frameLayout.setBackground(insetDrawable);
        hrd.j(frameLayout, insetDrawable, M2, null, bqdVar);
        return frameLayout;
    }

    @Override // ine
    public final int e() {
        return this.a.size();
    }
}
