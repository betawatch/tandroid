// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class m07 implements u07 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v07 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ m07(v07 v07Var, Object obj, byte b) {
        this.a = b;
        this.b = v07Var;
        this.c = obj;
    }

    @Override // u07
    public final void a(cz6 cz6Var) {
        byte b = this.a;
        Object obj = this.c;
        v07 v07Var = this.b;
        switch (b) {
            case 0:
                d07 d07Var = v07Var.j;
                d07Var.t();
                ((ln2) obj).e(d07Var.t);
                break;
            default:
                String str = ((tu6) obj).a;
                if (TextUtils.isEmpty(str)) {
                    xjd.f("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    break;
                } else {
                    d07 d07Var2 = v07Var.j;
                    d07Var2.t();
                    yj8 yj8Var = d07Var2.t;
                    if (yj8Var.m0(17)) {
                        xvb y0 = yj8Var.y0();
                        wvb wvbVar = new wvb();
                        for (int i = 0; i < y0.o(); i++) {
                            if (TextUtils.equals(y0.m(i, wvbVar, 0L).b.a, str)) {
                                yj8Var.O(i);
                                break;
                            }
                        }
                        break;
                    } else {
                        xjd.f("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                        break;
                    }
                }
        }
    }
}
