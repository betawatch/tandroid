// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class t3e extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new t3e());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        u3e u3eVar = (u3e) view;
        boolean z2 = false;
        if (zaeVar.s) {
            u3eVar.f();
        } else {
            Object obj = zaeVar.H;
            if (obj == null) {
                if (zaeVar.d == -2) {
                    u3eVar.c();
                } else {
                    u3eVar.d((zaeVar.z & 1) != 0, zaeVar.r, zaeVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z3 = zaeVar.J;
                long j = zaeVar.y;
                if (z3) {
                    u3eVar.b(j, (TLRPC.TL_forumTopic) obj, zaeVar.e);
                } else {
                    u3eVar.g(j, (TLRPC.TL_forumTopic) obj, zaeVar.e);
                }
            }
        }
        u3eVar.P = wzf.a(zaeVar.z, 8) ? an.M(10.0f) : 0;
        if (qceVar != null && qceVar.n3 && u3eVar.s) {
            z2 = true;
        }
        u3eVar.setReorder(z2);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new u3e(i, bqdVar, context);
    }
}
