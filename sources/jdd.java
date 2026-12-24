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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class jdd extends r5d {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ h8c c;
    public final /* synthetic */ Rect d;
    public final /* synthetic */ int e;
    public final /* synthetic */ oz7[] f;

    public jdd(ArrayList arrayList, Context context, h8c h8cVar, Rect rect, int i, oz7[] oz7VarArr) {
        this.a = arrayList;
        this.b = context;
        this.c = h8cVar;
        this.d = rect;
        this.e = i;
        this.f = oz7VarArr;
    }

    @Override // r5d
    public final void b(View view, int i, int i2) {
        FrameLayout frameLayout = (FrameLayout) view;
        frameLayout.removeAllViews();
        frameLayout.addView(ied.r0(this.b, this.e, (TL_wallet.walletTransaction) this.a.get(i), null, null, null, null, this.c, this.f, true), mgf.c(-2.0f, -1));
    }

    @Override // r5d
    public final View d(int i) {
        FrameLayout frameLayout = new FrameLayout(this.b);
        int M = cn.M(20.0f);
        int i2 = l8c.X5;
        h8c h8cVar = this.c;
        ShapeDrawable a0 = l8c.a0(M, 0, l8c.u0(i2, h8cVar));
        Rect rect = this.d;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) a0, rect.left, 0, rect.right, 0);
        j9c M2 = n9c.M(i2);
        frameLayout.setBackground(insetDrawable);
        n9c.j(frameLayout, insetDrawable, M2, null, h8cVar);
        return frameLayout;
    }

    @Override // r5d
    public final int e() {
        return this.a.size();
    }
}
