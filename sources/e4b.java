// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class e4b extends f98 {
    public final /* synthetic */ f4b J3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e4b(f4b f4bVar, Context context, v9b v9bVar, d98 d98Var, e53 e53Var) {
        super(context, v9bVar, d98Var, e53Var);
        this.J3 = f4bVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (fk5.c) {
            fk5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // f98
    public final boolean w0() {
        return getParent() != null && ((Integer) ((View) getParent()).getTag()).intValue() == this.J3.f.getCurrentItem();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (fk5.c) {
            fk5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
