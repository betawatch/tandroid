// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rka extends bda {
    public wz9 f;
    public final /* synthetic */ ela h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rka(ela elaVar, Context context, ta3 ta3Var) {
        super(context, 13.0f, ta3Var);
        this.h = elaVar;
    }

    @Override // bda
    public final void a(String str) {
        wz9 wz9Var = this.f;
        if (wz9Var != null) {
            an.r(wz9Var);
        }
        this.f = new wz9(this, str, (byte) 29);
        boolean isEmpty = TextUtils.isEmpty(str);
        wz9 wz9Var2 = this.f;
        if (isEmpty) {
            wz9Var2.run();
        } else {
            an.i3(wz9Var2, 300L);
        }
        if (this.f != null) {
            ela elaVar = this.h;
            if (elaVar.U) {
                return;
            }
            elaVar.U = true;
            elaVar.x.E();
            elaVar.y.g1(0, -elaVar.r.getPaddingTop());
        }
    }
}
