// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class evc extends ky4 {
    public final n7 O;
    public final /* synthetic */ fvc P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public evc(fvc fvcVar, Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.P = fvcVar;
        n7 n7Var = this.r;
        this.O = n7Var;
        n7Var.setImeOptions(268435459);
        n7Var.setHint(on6.M0(2131742857, null));
        n7Var.addTextChangedListener(new xr6(this, (byte) 24));
        n7Var.setOnEditorActionListener(new dvc(this, (byte) 0));
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.P.y0(motionEvent, this.O);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
