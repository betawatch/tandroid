// default package

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class gq4 extends xpe implements jkc, k46, ew9, lr4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final ir4 d;
    public final /* synthetic */ hq4 e;

    public gq4(hq4 hq4Var) {
        this.e = hq4Var;
        Handler handler = new Handler();
        this.a = hq4Var;
        this.b = hq4Var;
        this.c = handler;
        this.d = new ir4();
    }

    @Override // xpe
    public final View b(int i) {
        return this.e.findViewById(i);
    }

    @Override // xpe
    public final boolean c() {
        Window window = this.e.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // jkc
    public final ikc f() {
        return this.e.f();
    }

    @Override // ew9
    public final oo g() {
        return (oo) this.e.e.d;
    }

    @Override // k46
    public final m46 m() {
        return this.e.L;
    }

    @Override // lr4
    public final void a() {
    }
}
