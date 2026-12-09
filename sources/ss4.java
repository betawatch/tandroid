// default package

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ss4 extends owe implements kqc, b96, s1a, yt4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final vt4 d;
    public final /* synthetic */ ts4 e;

    public ss4(ts4 ts4Var) {
        this.e = ts4Var;
        Handler handler = new Handler();
        this.a = ts4Var;
        this.b = ts4Var;
        this.c = handler;
        this.d = new vt4();
    }

    @Override // owe
    public final View b(int i) {
        return this.e.findViewById(i);
    }

    @Override // owe
    public final boolean c() {
        Window window = this.e.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // kqc
    public final jqc f() {
        return this.e.f();
    }

    @Override // s1a
    public final np g() {
        return (np) this.e.e.d;
    }

    @Override // b96
    public final d96 m() {
        return this.e.L;
    }

    @Override // yt4
    public final void a() {
    }
}
