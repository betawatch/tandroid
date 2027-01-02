// default package

import android.graphics.Rect;
import android.text.Layout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class jl9 implements ote {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ dlc e;

    public jl9(Layout layout, int i, int i2, int i3, dlc dlcVar) {
        this.a = layout;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = dlcVar;
    }

    @Override // ote
    public final Layout a() {
        return this.a;
    }

    @Override // ote
    public final Rect c() {
        return null;
    }

    @Override // ote
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // ote
    public final int getRow() {
        return this.d;
    }

    @Override // ote
    public final CharSequence getText() {
        return lqe.h(this.e);
    }

    @Override // ote
    public final int getX() {
        return this.b;
    }

    @Override // ote
    public final int getY() {
        return this.c;
    }
}
