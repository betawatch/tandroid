// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class mc7 extends gwc {
    public final /* synthetic */ Context a;
    public final /* synthetic */ hd7 b;

    public mc7(hd7 hd7Var, Context context) {
        this.b = hd7Var;
        this.a = context;
    }

    @Override // gwc
    public final View d(int i) {
        return new bd7(this.b, this.a, i);
    }

    @Override // gwc
    public final int e() {
        return this.b.e.a.size();
    }

    @Override // gwc
    public final int h(int i) {
        return ((ed7) this.b.e.a.get(i)).a;
    }
}
