// default package

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class ri9 implements iqb {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final /* synthetic */ Object c;

    public ri9(StaticLayout staticLayout, Rect rect) {
        this.b = staticLayout;
        this.c = rect;
    }

    @Override // iqb
    public final Layout a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return (StaticLayout) obj;
            default:
                u5d u5dVar = (u5d) obj;
                v5d v5dVar = u5dVar.h;
                if (v5dVar != null) {
                    return v5dVar;
                }
                v5d v5dVar2 = new v5d(u5dVar);
                u5dVar.h = v5dVar2;
                return v5dVar2;
        }
    }

    @Override // iqb
    public final Rect c() {
        switch (this.a) {
            case 0:
                return (Rect) this.c;
            default:
                return null;
        }
    }

    @Override // iqb
    public final CharSequence getPrefix() {
        byte b = this.a;
        return null;
    }

    @Override // iqb
    public final int getRow() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((dq9) this.c).X;
        }
    }

    @Override // iqb
    public final CharSequence getText() {
        switch (this.a) {
            case 0:
                StaticLayout staticLayout = (StaticLayout) this.b;
                if (staticLayout != null) {
                    return staticLayout.getText();
                }
                return null;
            default:
                Layout a = a();
                if (a != null) {
                    return a.getText();
                }
                return null;
        }
    }

    @Override // iqb
    public final int getX() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                dq9 dq9Var = (dq9) this.c;
                return (dq9Var.V - dq9Var.m0) + ((u5d) this.b).b;
        }
    }

    @Override // iqb
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((dq9) this.c).W + ((u5d) this.b).c;
        }
    }

    public ri9(dq9 dq9Var, u5d u5dVar) {
        this.c = dq9Var;
        this.b = u5dVar;
    }
}
