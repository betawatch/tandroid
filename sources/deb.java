// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class deb implements ct7, et7 {
    public final /* synthetic */ feb a;

    @Override // ct7
    public final String c(int i) {
        return this.a.n[i];
    }

    @Override // et7
    public final void f(gt7 gt7Var, int i) {
        feb febVar = this.a;
        febVar.b();
        yda.n1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", yda.n1).apply();
        febVar.invalidate();
        try {
            gt7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
