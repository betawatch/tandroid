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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class pyc extends erc {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ iwb c;
    public final /* synthetic */ Rect d;
    public final /* synthetic */ int e;
    public final /* synthetic */ lr7[] f;

    public pyc(ArrayList arrayList, Context context, iwb iwbVar, Rect rect, int i, lr7[] lr7VarArr) {
        this.a = arrayList;
        this.b = context;
        this.c = iwbVar;
        this.d = rect;
        this.e = i;
        this.f = lr7VarArr;
    }

    @Override // erc
    public final void b(View view, int i, int i2) {
        FrameLayout frameLayout = (FrameLayout) view;
        frameLayout.removeAllViews();
        frameLayout.addView(ozc.k0(this.b, this.e, (TL_wallet.walletTransaction) this.a.get(i), null, null, null, null, this.c, this.f, true), k1f.c(-2.0f, -1));
    }

    @Override // erc
    public final View d(int i) {
        FrameLayout frameLayout = new FrameLayout(this.b);
        int M = bm.M(20.0f);
        int i2 = nwb.d6;
        iwb iwbVar = this.c;
        ShapeDrawable c0 = nwb.c0(M, 0, nwb.w0(i2, iwbVar));
        Rect rect = this.d;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) c0, rect.left, 0, rect.right, 0);
        hxb M2 = lxb.M(i2);
        frameLayout.setBackground(insetDrawable);
        lxb.j(frameLayout, insetDrawable, M2, null, iwbVar);
        return frameLayout;
    }

    @Override // erc
    public final int e() {
        return this.a.size();
    }
}
