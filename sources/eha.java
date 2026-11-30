// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class eha extends ra9 {
    public final /* synthetic */ byte f3;
    public final /* synthetic */ dia g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eha(dia diaVar, Context context, trb trbVar, byte b) {
        super(context, trbVar);
        this.f3 = b;
        this.g3 = diaVar;
    }

    @Override // ra9
    public final boolean H0(float f) {
        byte b = this.f3;
        float f2 = 58.0f;
        dia diaVar = this.g3;
        switch (b) {
            case 0:
                if (diaVar.c2 && diaVar.j2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= hl.M(f2) + diaVar.B2.b) {
                    break;
                }
                break;
            default:
                if (diaVar.c2 && diaVar.j2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= hl.M(f2) + diaVar.B2.b) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        byte b = this.f3;
        float f = 58.0f;
        dia diaVar = this.g3;
        switch (b) {
            case 0:
                ra9 ra9Var = diaVar.z1;
                if (ra9Var.getVisibility() != 8) {
                    canvas.save();
                    int i = diaVar.k2;
                    if (diaVar.c2 && diaVar.j2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, hl.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (ra9Var.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
            default:
                ra9 ra9Var2 = diaVar.z1;
                if (ra9Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = diaVar.k2;
                    if (diaVar.c2 && diaVar.j2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, hl.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (ra9Var2.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
        }
    }
}
