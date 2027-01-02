// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class il0 extends f93 {
    public Bitmap a;
    public final /* synthetic */ kl0 b;

    public il0(kl0 kl0Var) {
        this.b = kl0Var;
    }

    @Override // f93, y11
    public final void clear() {
        this.a = null;
        super.clear();
    }

    @Override // f93
    public final void release() {
        this.b.o(this);
    }
}
