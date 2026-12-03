// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class awc extends mp7 {
    public final /* synthetic */ ViewGroup S1;
    public final /* synthetic */ View[] T1;
    public final /* synthetic */ Context U1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public awc(Context context, ViewGroup viewGroup, stb stbVar, ViewGroup viewGroup2, View[] viewArr, Context context2) {
        super(context, viewGroup, stbVar);
        this.S1 = viewGroup2;
        this.T1 = viewArr;
        this.U1 = context2;
    }

    @Override // mp7, lz0
    public final void J0(float f) {
        super.J0(f);
        if (this.S1 instanceof woc) {
            this.q0.setBounds(0, (int) f, this.b.getWidth(), this.b.getHeight());
        }
    }

    @Override // lz0
    public final boolean P0() {
        return !(this.S1 instanceof woc);
    }

    @Override // mp7
    public final int T0() {
        return xtb.v0(xtb.d6, this.H0);
    }

    @Override // mp7, ky0, android.app.Dialog
    public final void show() {
        super.show();
        if (this.S1 instanceof woc) {
            View[] viewArr = this.T1;
            if (viewArr[0] == null) {
                y9a y9aVar = new y9a(this, this.U1);
                viewArr[0] = y9aVar;
                this.b.addView(y9aVar, 0, tye.e(-1, 50, 80));
            }
            this.b.setBackground(null);
            this.b.setPadding(0, 0, 0, 0);
            this.j1.setPadding(0, 0, 0, 0);
        }
    }
}
