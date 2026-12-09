// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class frc implements we9, xe9 {
    public final /* synthetic */ lrc a;

    public /* synthetic */ frc(lrc lrcVar) {
        this.a = lrcVar;
    }

    @Override // we9
    public final void c(float f, float f2, int i, View view) {
        lrc lrcVar = this.a;
        krc krcVar = lrcVar.E;
        if (krcVar == null || krcVar.b()) {
            jrc jrcVar = (jrc) view;
            if (i != lrcVar.G || lrcVar.E == null) {
                alc alcVar = lrcVar.m0;
                if (alcVar == null || !((Boolean) alcVar.g(Integer.valueOf(jrcVar.a.a), Integer.valueOf(i))).booleanValue()) {
                    lrcVar.e(jrcVar.a.a, i);
                }
            }
        }
    }

    @Override // xe9
    public final boolean d(int i, View view) {
        alc alcVar = this.a.b;
        if (alcVar == null) {
            return false;
        }
        return ((Boolean) alcVar.g(Integer.valueOf(((jrc) view).a.a), view)).booleanValue();
    }

    @Override // we9
    public final boolean p0(View view) {
        return false;
    }

    @Override // we9
    public final void Q(View view, float f, float f2) {
    }
}
