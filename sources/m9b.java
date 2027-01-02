// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class m9b extends h4b {
    public final /* synthetic */ v9b V0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m9b(v9b v9bVar, int i, Context context, v9b v9bVar2, e53 e53Var) {
        super(i, context, v9bVar2, e53Var);
        this.V0 = v9bVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (fk5.c) {
            fk5.b.add(this);
        } else {
            super.invalidate();
        }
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
