// default package

import android.content.Context;
import android.graphics.RectF;
import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class qbf implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qbf(Object obj, long j, TLObject tLObject, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = tLObject;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [boolean] */
    @Override // yjf
    public final void a(Object obj) {
        ?? r0;
        byte b = this.a;
        boolean z = true;
        long j = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ecf ecfVar = (ecf) obj3;
                z77 z77Var = (z77) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                fac facVar = z77Var.k;
                facVar.summaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    facVar.summarizedOpen = false;
                }
                ecfVar.getMessagesStorage().e2(j, z77Var.k);
                ws7.f(ecfVar.currentAccount).k(ws7.O1, z77Var, Boolean.TRUE);
                break;
            case 1:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                Long l = (Long) obj;
                pm.r((n73) obj2);
                if (!dataSettingsActivity.Z && System.currentTimeMillis() - j <= 120) {
                    z = false;
                }
                dataSettingsActivity.Z = z;
                dataSettingsActivity.b0 = l.longValue();
                dataSettingsActivity.a0 = false;
                if (dataSettingsActivity.a != null && (r0 = dataSettingsActivity.s) >= 0) {
                    dataSettingsActivity.z0(r0 == true ? 1 : 0);
                    break;
                }
                break;
            case 2:
                Runnable runnable = (Runnable) obj;
                ((bf) obj2).r(150L);
                jl3 jl3Var = ((jk3) obj3).b;
                Boolean bool = jl3Var.K.bot_participant;
                if (bool != null && bool.booleanValue()) {
                    jl3Var.getMessagesController().k(this.b, jl3Var.getMessagesController().b2(Long.valueOf(jl3Var.L)), null, jl3Var, false, runnable, new eg(runnable, (byte) 12));
                    break;
                } else {
                    runnable.run();
                    break;
                }
                break;
            case 3:
                ry4 ry4Var = (ry4) obj3;
                ry4Var.d(j).c = (ArrayList) obj;
                ry4Var.f(j, (zqd) obj2);
                break;
            case 4:
                ((yjf) obj2).a(j == ((l85) obj3).l() ? (v75) obj : null);
                break;
            case 5:
                idc idcVar = (idc) obj2;
                ((ky7) obj3).run();
                if (!((Boolean) obj).booleanValue()) {
                    uy7.g(j);
                    uy7.s(2131749412, idcVar.gift);
                    break;
                }
                break;
            case 6:
                String str = (String) obj2;
                mz7.x((nxc) obj3, ((Boolean) obj).booleanValue() ? rf6.a0(null, null, 2131749404, str, mz7.n(j)) : rf6.a0(null, null, 2131749484, str), null);
                break;
            case 7:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj3).R2((Context) obj2, j, (iub) obj);
                break;
            case 8:
                zxa zxaVar = (zxa) obj3;
                gg7 gg7Var = (gg7) obj2;
                osd osdVar = (osd) obj;
                if (osdVar != null && osdVar.level < gg7Var.r4.p2.f()) {
                    e17 I0 = gg7Var.I0();
                    long j2 = this.b;
                    I0.G(j2, osdVar, new sbf((Object) zxaVar, (Object) osdVar, j2, (Object) gg7Var, (byte) 8));
                    break;
                } else {
                    zxaVar.e2.setLoading(false);
                    zxaVar.F2(true);
                    break;
                }
            default:
                qab qabVar = (qab) obj3;
                cof cofVar = (cof) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (!qabVar.i && qabVar.q == cofVar) {
                    StringBuilder sb = new StringBuilder("Dictation: captions: ");
                    sb.append(arrayList.size());
                    sb.append(" chunks kept, read in ");
                    sb.append(SystemClock.elapsedRealtime() - j);
                    dd8.q(" ms", sb);
                    qabVar.r = arrayList;
                    qabVar.s = true;
                    qabVar.a();
                    qabVar.q();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ qbf(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
