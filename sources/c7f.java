// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class c7f extends c3f {
    static {
        c3f.h(new c7f());
    }

    public static d3f i(TLObject tLObject, String str, CharSequence charSequence, boolean z) {
        d3f M = d3f.M(c7f.class);
        M.H = tLObject;
        M.y = tLObject instanceof qzc ? ((qzc) tLObject).id : tLObject instanceof tub ? -((tub) tLObject).id : 0L;
        M.m = str;
        if (z) {
            charSequence = ki6.M0(2131750413, null);
        }
        M.n = charSequence;
        M.e = z;
        return M;
    }

    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        b7f b7fVar = (b7f) view;
        b7fVar.getClass();
        int i = aje.s6;
        wie wieVar = b7fVar.f0;
        int u0 = aje.u0(i, wieVar);
        int u02 = aje.u0(aje.Rl, wieVar);
        if (d3fVar.e) {
            u0 = u02;
        }
        b7fVar.e0 = true;
        b7fVar.U = u0;
        b7fVar.V = u02;
        boolean z2 = d3fVar.H == null;
        b7fVar.h0 = z2;
        if (z2 && b7fVar.g0 == null) {
            b7fVar.g0 = f7f.m(b7fVar.getContext(), wieVar);
        }
        b7fVar.e(d3fVar.H, d3fVar.m, d3fVar.n, z);
    }

    @Override // c3f
    public final boolean c(d3f d3fVar, d3f d3fVar2) {
        return d3fVar.y == d3fVar2.y && d3fVar.e == d3fVar2.e && TextUtils.equals(d3fVar.n, d3fVar2.n);
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new b7f(context, wieVar);
    }

    @Override // c3f
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        return d3fVar.y == d3fVar2.y;
    }
}
