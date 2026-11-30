// default package

import android.text.InputFilter;
import android.widget.TextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class lz3 extends uoe {
    public final kz3 a;

    public lz3(TextView textView) {
        this.a = new kz3(textView);
    }

    @Override // uoe
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return !(sx3.j != null) ? inputFilterArr : this.a.a(inputFilterArr);
    }

    @Override // uoe
    public final void b(boolean z) {
        if (sx3.j != null) {
            this.a.b(z);
        }
    }

    @Override // uoe
    public final void c(boolean z) {
        boolean z2 = sx3.j != null;
        kz3 kz3Var = this.a;
        if (z2) {
            kz3Var.c(z);
        } else {
            kz3Var.c = z;
        }
    }
}
