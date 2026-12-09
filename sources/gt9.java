// default package

import android.graphics.Rect;
import android.text.Layout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class gt9 implements zub {
    public final /* synthetic */ byte a;
    public final Object b;
    public final int c;
    public final int d;

    public /* synthetic */ gt9(Object obj, int i, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = i;
        this.d = i2;
    }

    @Override // zub
    public final Layout a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return (Layout) obj;
            case 1:
                return (Layout) obj;
            case 2:
                return (Layout) obj;
            default:
                return ((zub) obj).a();
        }
    }

    @Override // zub
    public final Rect c() {
        byte b = this.a;
        return null;
    }

    @Override // zub
    public final CharSequence getPrefix() {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
                return null;
            default:
                return ((zub) this.b).getPrefix();
        }
    }

    @Override // zub
    public final int getRow() {
        switch (this.a) {
            case 0:
            case 1:
                return 0;
            case 2:
                return 1;
            default:
                return ((zub) this.b).getRow();
        }
    }

    @Override // zub
    public final CharSequence getText() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((Layout) obj).getText();
            case 1:
                return ((Layout) obj).getText();
            case 2:
                return ((Layout) obj).getText();
            default:
                return ((zub) obj).getText();
        }
    }

    @Override // zub
    public final int getX() {
        switch (this.a) {
            case 0:
                return this.c;
            case 1:
                return this.c;
            case 2:
                return this.c;
            default:
                return ((zub) this.b).getX() + this.c;
        }
    }

    @Override // zub
    public final int getY() {
        switch (this.a) {
            case 0:
                return this.d;
            case 1:
                return this.d;
            case 2:
                return this.d;
            default:
                return ((zub) this.b).getY() + this.d;
        }
    }
}
