// default package

import android.view.View;
import android.view.Window;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class i8f extends z9h {
    public final Window a;
    public final h8a b;

    public i8f(Window window, h8a h8aVar) {
        this.a = window;
        this.b = h8aVar;
    }

    @Override // z9h
    public final void a() {
        for (int i = 1; i <= 512; i <<= 1) {
            if ((519 & i) != 0) {
                if (i == 1) {
                    h(4);
                } else if (i == 2) {
                    h(2);
                } else if (i == 8) {
                    ((d79) this.b.b).q2();
                }
            }
        }
    }

    @Override // z9h
    public final boolean c() {
        return (this.a.getDecorView().getSystemUiVisibility() & TLObject.FLAG_13) != 0;
    }

    @Override // z9h
    public final void e(boolean z) {
        if (!z) {
            i(TLObject.FLAG_13);
            return;
        }
        Window window = this.a;
        window.clearFlags(67108864);
        window.addFlags(TLObject.FLAG_31);
        h(TLObject.FLAG_13);
    }

    @Override // z9h
    public final void f() {
        this.a.getDecorView().setTag(356039078, 2);
        i(2048);
        h(TLObject.FLAG_12);
    }

    @Override // z9h
    public final void g() {
        for (int i = 1; i <= 512; i <<= 1) {
            if ((519 & i) != 0) {
                if (i == 1) {
                    i(4);
                    this.a.clearFlags(1024);
                } else if (i == 2) {
                    i(2);
                } else if (i == 8) {
                    ((d79) this.b.b).t2();
                }
            }
        }
    }

    public final void h(int i) {
        View decorView = this.a.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | i);
    }

    public final void i(int i) {
        View decorView = this.a.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (~i));
    }
}
