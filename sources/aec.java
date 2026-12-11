// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class aec extends ye9 {
    public final /* synthetic */ hec g3;
    public final /* synthetic */ kec h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aec(kec kecVar, Context context, hec hecVar) {
        super(context, null);
        this.h3 = kecVar;
        this.g3 = hecVar;
    }

    @Override // ye9
    public final boolean J0(float f) {
        return f >= ((float) (am.M(58.0f) + this.h3.F));
    }

    @Override // ye9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.h3.G = true;
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent) || this.g3.d(this, motionEvent);
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.h3.M != null) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.h3.I) {
            return;
        }
        super.requestLayout();
    }
}
