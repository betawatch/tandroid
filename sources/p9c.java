// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class p9c extends tz9 {
    public final /* synthetic */ aac f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p9c(aac aacVar, Context context, trb trbVar) {
        super(context, 14.0f, trbVar);
        this.f = aacVar;
    }

    @Override // tz9
    public final void a(String str) {
        w8b w8bVar = this.f.w;
        v8b v8bVar = w8bVar.T;
        int i = w8bVar.c;
        if (w8bVar.O != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(w8bVar.O, true);
            w8bVar.O = 0;
        }
        if (w8bVar.P != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(w8bVar.P, true);
            w8bVar.P = 0;
        }
        if (TextUtils.isEmpty(str)) {
            w8bVar.S = null;
            w8bVar.G.clear();
            w8bVar.J.clear();
            w8bVar.F.clear();
            w8bVar.e.b(false);
            w8bVar.f();
        } else {
            w8bVar.S = str.toLowerCase();
        }
        hl.r(v8bVar);
        hl.e3(v8bVar, 300L);
    }
}
