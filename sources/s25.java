// default package

import android.view.MotionEvent;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s25 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ st b;

    public /* synthetic */ s25(st stVar, byte b) {
        this.a = b;
        this.b = stVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        st stVar = this.b;
        switch (b) {
            case 0:
                return stVar.c(motionEvent);
            default:
                return stVar.d(motionEvent);
        }
    }
}
