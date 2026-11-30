// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class jdb extends rdb {
    public final /* synthetic */ pdb N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jdb(pdb pdbVar, Context context, trb trbVar, gdb gdbVar) {
        super(context, trbVar, gdbVar);
        this.N = pdbVar;
    }

    @Override // rdb
    public final void setContainerHeight(float f) {
        super.setContainerHeight(f);
        pdb pdbVar = this.N;
        p75 p75Var = pdbVar.E;
        float y = getY();
        FrameLayout frameLayout = pdbVar.e;
        p75Var.setTranslationY((Math.min(hl.M(150.0f), this.K) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        pdb pdbVar = this.N;
        p75 p75Var = pdbVar.E;
        float y = getY();
        FrameLayout frameLayout = pdbVar.e;
        p75Var.setTranslationY((Math.min(hl.M(150.0f), this.K) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}
