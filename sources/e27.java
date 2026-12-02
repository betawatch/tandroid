// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class e27 implements m27 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n27 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e27(n27 n27Var, Object obj, byte b) {
        this.a = b;
        this.b = n27Var;
        this.c = obj;
    }

    @Override // m27
    public final void a(u07 u07Var) {
        byte b = this.a;
        Object obj = this.c;
        n27 n27Var = this.b;
        switch (b) {
            case 0:
                v17 v17Var = n27Var.j;
                v17Var.t();
                ((ro2) obj).e(v17Var.t);
                break;
            default:
                String str = ((kw6) obj).a;
                if (TextUtils.isEmpty(str)) {
                    bmd.f("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    break;
                } else {
                    v17 v17Var2 = n27Var.j;
                    v17Var2.t();
                    ul8 ul8Var = v17Var2.t;
                    if (ul8Var.m0(17)) {
                        xxb y0 = ul8Var.y0();
                        wxb wxbVar = new wxb();
                        for (int i = 0; i < y0.o(); i++) {
                            if (TextUtils.equals(y0.m(i, wxbVar, 0L).b.a, str)) {
                                ul8Var.O(i);
                                break;
                            }
                        }
                        break;
                    } else {
                        bmd.f("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                        break;
                    }
                }
        }
    }
}
