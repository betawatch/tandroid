// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ldc extends ce9 {
    public final /* synthetic */ sdc g3;
    public final /* synthetic */ vdc h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ldc(vdc vdcVar, Context context, sdc sdcVar) {
        super(context, null);
        this.h3 = vdcVar;
        this.g3 = sdcVar;
    }

    @Override // ce9
    public final boolean J0(float f) {
        return f >= ((float) (ul.M(58.0f) + this.h3.F));
    }

    @Override // ce9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.h3.G = true;
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent) || this.g3.d(this, motionEvent);
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.h3.M != null) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.h3.I) {
            return;
        }
        super.requestLayout();
    }
}
