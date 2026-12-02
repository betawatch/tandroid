// default package

import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class unc implements jb9, kb9 {
    public final /* synthetic */ aoc a;

    public /* synthetic */ unc(aoc aocVar) {
        this.a = aocVar;
    }

    @Override // kb9
    public final boolean c(int i, View view) {
        phc phcVar = this.a.b;
        if (phcVar == null) {
            return false;
        }
        return ((Boolean) phcVar.g(Integer.valueOf(((ync) view).a.a), view)).booleanValue();
    }

    @Override // jb9
    public final boolean f0(View view) {
        return false;
    }

    @Override // jb9
    public final void h(float f, float f2, int i, View view) {
        aoc aocVar = this.a;
        znc zncVar = aocVar.E;
        if (zncVar == null || zncVar.b()) {
            ync yncVar = (ync) view;
            if (i != aocVar.G || aocVar.E == null) {
                phc phcVar = aocVar.m0;
                if (phcVar == null || !((Boolean) phcVar.g(Integer.valueOf(yncVar.a.a), Integer.valueOf(i))).booleanValue()) {
                    aocVar.e(yncVar.a.a, i);
                }
            }
        }
    }

    @Override // jb9
    public final void H(View view, float f, float f2) {
    }
}
