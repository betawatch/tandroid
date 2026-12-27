// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class f02 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ z3b a;
    public final /* synthetic */ gpa b;

    public f02(z3b z3bVar, gpa gpaVar) {
        this.a = z3bVar;
        this.b = gpaVar;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        z3b z3bVar = this.a;
        z3bVar.post(new cr1(this, z3bVar, this.b, (byte) 7));
    }
}
