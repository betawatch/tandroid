// default package

import android.content.Context;
import android.graphics.RectF;
import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class i3f implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ i3f(Object obj, long j, TLObject tLObject, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = tLObject;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [boolean] */
    @Override // ubf
    public final void a(Object obj) {
        ?? r0;
        byte b = this.a;
        boolean z = true;
        long j = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                x3f x3fVar = (x3f) obj3;
                dc7 dc7Var = (dc7) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = dc7Var.k;
                message.summaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                x3fVar.getMessagesStorage().e2(j, dc7Var.k);
                ex7.f(x3fVar.currentAccount).k(ex7.O1, dc7Var, Boolean.TRUE);
                break;
            case 1:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                Long l = (Long) obj;
                nm.r((c93) obj2);
                if (!dataSettingsActivity.Z && System.currentTimeMillis() - j <= 120) {
                    z = false;
                }
                dataSettingsActivity.Z = z;
                dataSettingsActivity.b0 = l.longValue();
                dataSettingsActivity.a0 = false;
                if (dataSettingsActivity.a != null && (r0 = dataSettingsActivity.s) >= 0) {
                    dataSettingsActivity.A0(r0 == true ? 1 : 0);
                    break;
                }
                break;
            case 2:
                Runnable runnable = (Runnable) obj;
                ((ze) obj2).r(150L);
                an3 an3Var = ((zl3) obj3).b;
                Boolean bool = an3Var.K.bot_participant;
                if (bool != null && bool.booleanValue()) {
                    an3Var.getMessagesController().k(this.b, an3Var.getMessagesController().b2(Long.valueOf(an3Var.L)), null, an3Var, false, runnable, new cg(runnable, (byte) 12));
                    break;
                } else {
                    runnable.run();
                    break;
                }
                break;
            case 3:
                h15 h15Var = (h15) obj3;
                h15Var.d(j).c = (ArrayList) obj;
                h15Var.f(j, (hid) obj2);
                break;
            case 4:
                ((ubf) obj2).a(j == ((fb5) obj3).l() ? (pa5) obj : null);
                break;
            case 5:
                vgc vgcVar = (vgc) obj2;
                ((s28) obj3).run();
                if (!((Boolean) obj).booleanValue()) {
                    d38.g(j);
                    d38.s(2131749412, vgcVar.gift);
                    break;
                }
                break;
            case 6:
                String str = (String) obj2;
                v38.x((TL_stars.TL_starGiftUnique) obj3, ((Boolean) obj).booleanValue() ? fj6.a0(null, null, 2131749404, str, v38.n(j)) : fj6.a0(null, null, 2131749484, str), null);
                break;
            case 7:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj3).R2((Context) obj2, j, (yzb) obj);
                break;
            case 8:
                v4b v4bVar = (v4b) obj3;
                mk7 mk7Var = (mk7) obj2;
                ujd ujdVar = (ujd) obj;
                if (ujdVar != null && ujdVar.level < mk7Var.r4.p2.f()) {
                    li1 I0 = mk7Var.I0();
                    long j2 = this.b;
                    I0.b(j2, ujdVar, new k3f((Object) v4bVar, (Object) ujdVar, j2, (Object) mk7Var, (byte) 8));
                    break;
                } else {
                    v4bVar.e2.setLoading(false);
                    v4bVar.E2(true);
                    break;
                }
            default:
                uhb uhbVar = (uhb) obj3;
                agf agfVar = (agf) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (!uhbVar.i && uhbVar.q == agfVar) {
                    StringBuilder sb = new StringBuilder("Dictation: captions: ");
                    sb.append(arrayList.size());
                    sb.append(" chunks kept, read in ");
                    sb.append(SystemClock.elapsedRealtime() - j);
                    y69.r(" ms", sb);
                    uhbVar.r = arrayList;
                    uhbVar.s = true;
                    uhbVar.a();
                    uhbVar.q();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ i3f(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
