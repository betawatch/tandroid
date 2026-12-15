// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oqb implements ly7, ny7 {
    public final /* synthetic */ qqb a;

    @Override // ly7
    public final String c(int i) {
        return this.a.n[i];
    }

    @Override // ny7
    public final void k(py7 py7Var, int i) {
        qqb qqbVar = this.a;
        qqbVar.b();
        hoa.n1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", hoa.n1).apply();
        qqbVar.invalidate();
        try {
            py7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
