// default package

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class cm9 implements dub {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final /* synthetic */ Object c;

    public cm9(StaticLayout staticLayout, Rect rect) {
        this.b = staticLayout;
        this.c = rect;
    }

    @Override // dub
    public final Layout a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return (StaticLayout) obj;
            default:
                t9d t9dVar = (t9d) obj;
                u9d u9dVar = t9dVar.h;
                if (u9dVar != null) {
                    return u9dVar;
                }
                u9d u9dVar2 = new u9d(t9dVar);
                t9dVar.h = u9dVar2;
                return u9dVar2;
        }
    }

    @Override // dub
    public final Rect c() {
        switch (this.a) {
            case 0:
                return (Rect) this.c;
            default:
                return null;
        }
    }

    @Override // dub
    public final CharSequence getPrefix() {
        byte b = this.a;
        return null;
    }

    @Override // dub
    public final int getRow() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((nt9) this.c).X;
        }
    }

    @Override // dub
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

    @Override // dub
    public final int getX() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                nt9 nt9Var = (nt9) this.c;
                return (nt9Var.V - nt9Var.m0) + ((t9d) this.b).b;
        }
    }

    @Override // dub
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((nt9) this.c).W + ((t9d) this.b).c;
        }
    }

    public cm9(nt9 nt9Var, t9d t9dVar) {
        this.c = nt9Var;
        this.b = t9dVar;
    }
}
