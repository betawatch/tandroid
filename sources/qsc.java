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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class qsc extends elc {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ kqb c;
    public final /* synthetic */ Rect d;
    public final /* synthetic */ int e;
    public final /* synthetic */ um7[] f;

    public qsc(ArrayList arrayList, Context context, kqb kqbVar, Rect rect, int i, um7[] um7VarArr) {
        this.a = arrayList;
        this.b = context;
        this.c = kqbVar;
        this.d = rect;
        this.e = i;
        this.f = um7VarArr;
    }

    @Override // elc
    public final void b(View view, int i, int i2) {
        FrameLayout frameLayout = (FrameLayout) view;
        frameLayout.removeAllViews();
        frameLayout.addView(otc.i0(this.b, this.e, (TL_wallet.walletTransaction) this.a.get(i), null, null, null, null, this.c, this.f, true), que.c(-2.0f, -1));
    }

    @Override // elc
    public final View d(int i) {
        FrameLayout frameLayout = new FrameLayout(this.b);
        int M = gl.M(20.0f);
        int i2 = pqb.d6;
        kqb kqbVar = this.c;
        ShapeDrawable c0 = pqb.c0(M, 0, pqb.v0(i2, kqbVar));
        Rect rect = this.d;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) c0, rect.left, 0, rect.right, 0);
        jrb M2 = nrb.M(i2);
        frameLayout.setBackground(insetDrawable);
        nrb.j(frameLayout, insetDrawable, M2, null, kqbVar);
        return frameLayout;
    }

    @Override // elc
    public final int e() {
        return this.a.size();
    }
}
