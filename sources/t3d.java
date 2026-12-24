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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class t3d extends gwc {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ k0c c;
    public final /* synthetic */ Rect d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ct7[] f;

    public t3d(ArrayList arrayList, Context context, k0c k0cVar, Rect rect, int i, ct7[] ct7VarArr) {
        this.a = arrayList;
        this.b = context;
        this.c = k0cVar;
        this.d = rect;
        this.e = i;
        this.f = ct7VarArr;
    }

    @Override // gwc
    public final void b(View view, int i, int i2) {
        FrameLayout frameLayout = (FrameLayout) view;
        frameLayout.removeAllViews();
        frameLayout.addView(s4d.k0(this.b, this.e, (TL_wallet.walletTransaction) this.a.get(i), null, null, null, null, this.c, this.f, true), o6f.c(-2.0f, -1));
    }

    @Override // gwc
    public final View d(int i) {
        FrameLayout frameLayout = new FrameLayout(this.b);
        int M = bm.M(20.0f);
        int i2 = p0c.X5;
        k0c k0cVar = this.c;
        ShapeDrawable a0 = p0c.a0(M, 0, p0c.u0(i2, k0cVar));
        Rect rect = this.d;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) a0, rect.left, 0, rect.right, 0);
        n1c M2 = r1c.M(i2);
        frameLayout.setBackground(insetDrawable);
        r1c.j(frameLayout, insetDrawable, M2, null, k0cVar);
        return frameLayout;
    }

    @Override // gwc
    public final int e() {
        return this.a.size();
    }
}
