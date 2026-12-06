// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class kdc extends e3a {
    public final /* synthetic */ vdc f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kdc(vdc vdcVar, Context context, nvb nvbVar) {
        super(context, 14.0f, nvbVar);
        this.f = vdcVar;
    }

    @Override // e3a
    public final void a(String str) {
        pcb pcbVar = this.f.w;
        ocb ocbVar = pcbVar.T;
        int i = pcbVar.c;
        if (pcbVar.O != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(pcbVar.O, true);
            pcbVar.O = 0;
        }
        if (pcbVar.P != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(pcbVar.P, true);
            pcbVar.P = 0;
        }
        if (TextUtils.isEmpty(str)) {
            pcbVar.S = null;
            pcbVar.G.clear();
            pcbVar.J.clear();
            pcbVar.F.clear();
            pcbVar.e.b(false);
            pcbVar.f();
        } else {
            pcbVar.S = str.toLowerCase();
        }
        ul.r(ocbVar);
        ul.f3(ocbVar, 300L);
    }
}
