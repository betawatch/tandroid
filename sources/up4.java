// default package

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class up4 extends eyh implements rqf, r46, pt9, yq4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final vq4 d;
    public final /* synthetic */ vp4 e;

    public up4(vp4 vp4Var) {
        this.e = vp4Var;
        Handler handler = new Handler();
        this.a = vp4Var;
        this.b = vp4Var;
        this.c = handler;
        this.d = new vq4();
    }

    @Override // eyh
    public final View b(int i) {
        return this.e.findViewById(i);
    }

    @Override // eyh
    public final boolean c() {
        Window window = this.e.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // rqf
    public final qqf f() {
        return this.e.f();
    }

    @Override // pt9
    public final cq g() {
        return (cq) this.e.e.d;
    }

    @Override // r46
    public final t46 m() {
        return this.e.O;
    }

    @Override // yq4
    public final void a() {
    }
}
