// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class q8e extends bda {
    public final /* synthetic */ b9e f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q8e(b9e b9eVar, Context context, bqd bqdVar) {
        super(context, 14.0f, bqdVar);
        this.f = b9eVar;
    }

    @Override // bda
    public final void a(String str) {
        jnb jnbVar = this.f.w;
        inb inbVar = jnbVar.W;
        int i = jnbVar.c;
        if (jnbVar.R != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(jnbVar.R, true);
            jnbVar.R = 0;
        }
        if (jnbVar.S != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(jnbVar.S, true);
            jnbVar.S = 0;
        }
        if (TextUtils.isEmpty(str)) {
            jnbVar.V = null;
            jnbVar.J.clear();
            jnbVar.M.clear();
            jnbVar.I.clear();
            jnbVar.e.b(false);
            jnbVar.f();
        } else {
            jnbVar.V = str.toLowerCase();
        }
        an.r(inbVar);
        an.i3(inbVar, 300L);
    }
}
