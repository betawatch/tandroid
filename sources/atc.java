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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class atc extends plc {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ wqb c;
    public final /* synthetic */ Rect d;
    public final /* synthetic */ int e;
    public final /* synthetic */ pn7[] f;

    public atc(ArrayList arrayList, Context context, wqb wqbVar, Rect rect, int i, pn7[] pn7VarArr) {
        this.a = arrayList;
        this.b = context;
        this.c = wqbVar;
        this.d = rect;
        this.e = i;
        this.f = pn7VarArr;
    }

    @Override // plc
    public final void b(View view, int i, int i2) {
        FrameLayout frameLayout = (FrameLayout) view;
        frameLayout.removeAllViews();
        frameLayout.addView(ytc.k0(this.b, this.e, (TL_wallet.walletTransaction) this.a.get(i), null, null, null, null, this.c, this.f, true), dve.c(-2.0f, -1));
    }

    @Override // plc
    public final View d(int i) {
        FrameLayout frameLayout = new FrameLayout(this.b);
        int L = hm.L(20.0f);
        int i2 = brb.d6;
        wqb wqbVar = this.c;
        ShapeDrawable c0 = brb.c0(L, 0, brb.v0(i2, wqbVar));
        Rect rect = this.d;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) c0, rect.left, 0, rect.right, 0);
        wrb M = asb.M(i2);
        frameLayout.setBackground(insetDrawable);
        asb.j(frameLayout, insetDrawable, M, null, wqbVar);
        return frameLayout;
    }

    @Override // plc
    public final int e() {
        return this.a.size();
    }
}
