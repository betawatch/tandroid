// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mff implements ze9, af9 {
    public final /* synthetic */ sff a;

    public /* synthetic */ mff(sff sffVar) {
        this.a = sffVar;
    }

    @Override // ze9
    public final void e(float f, float f2, int i, View view) {
        sff sffVar = this.a;
        rff rffVar = sffVar.H;
        if (rffVar == null || rffVar.c()) {
            qff qffVar = (qff) view;
            if (i != sffVar.J || sffVar.H == null) {
                x7f x7fVar = sffVar.p0;
                if (x7fVar == null || !((Boolean) x7fVar.h(Integer.valueOf(qffVar.a.a), Integer.valueOf(i))).booleanValue()) {
                    sffVar.f(qffVar.a.a, i);
                }
            }
        }
    }

    @Override // af9
    public final boolean f(int i, View view) {
        x7f x7fVar = this.a.b;
        if (x7fVar == null) {
            return false;
        }
        return ((Boolean) x7fVar.h(Integer.valueOf(((qff) view).a.a), view)).booleanValue();
    }

    @Override // ze9
    public final boolean z(View view) {
        return false;
    }

    @Override // ze9
    public final void r(View view, float f, float f2) {
    }
}
