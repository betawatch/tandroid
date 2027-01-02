// default package

import android.content.Context;
import android.graphics.RectF;
import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rbf implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ rbf(Object obj, long j, TLObject tLObject, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = tLObject;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [boolean] */
    @Override // xjf
    public final void a(Object obj) {
        ?? r0;
        byte b = this.a;
        boolean z = true;
        long j = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                fcf fcfVar = (fcf) obj3;
                n57 n57Var = (n57) obj2;
                h1d h1dVar = (h1d) obj;
                a9c a9cVar = n57Var.k;
                a9cVar.summaryText = h1dVar;
                if (h1dVar == null) {
                    a9cVar.summarizedOpen = false;
                }
                fcfVar.getMessagesStorage().e2(j, n57Var.k);
                jq7.f(fcfVar.currentAccount).k(jq7.O1, n57Var, Boolean.TRUE);
                break;
            case 1:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                Long l = (Long) obj;
                pm.r((j63) obj2);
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
                ((bf) obj2).r(150L);
                dk3 dk3Var = (dk3) ((xy6) obj3).c;
                if (!dk3Var.K.bot_participant) {
                    runnable.run();
                    break;
                } else {
                    dk3Var.getMessagesController().k(this.b, dk3Var.getMessagesController().b2(Long.valueOf(dk3Var.L)), null, dk3Var, false, runnable, new gg(runnable, (byte) 12));
                    break;
                }
            case 3:
                xw4 xw4Var = (xw4) obj3;
                xw4Var.d(j).c = (ArrayList) obj;
                xw4Var.f(j, (erd) obj2);
                break;
            case 4:
                ((xjf) obj2).a(j == ((p65) obj3).l() ? (z55) obj : null);
                break;
            case 5:
                dcc dccVar = (dcc) obj2;
                ((uv7) obj3).run();
                if (!((Boolean) obj).booleanValue()) {
                    ew7.g(j);
                    ew7.s(2131749412, dccVar.gift);
                    break;
                }
                break;
            case 6:
                String str = (String) obj2;
                ww7.x((kxc) obj3, ((Boolean) obj).booleanValue() ? md6.a0(null, null, 2131749404, str, ww7.n(j)) : md6.a0(null, null, 2131749484, str), null);
                break;
            case 7:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj3).R2((Context) obj2, j, (opb) obj);
                break;
            case 8:
                bta btaVar = (bta) obj3;
                rd7 rd7Var = (rd7) obj2;
                usd usdVar = (usd) obj;
                if (usdVar != null && usdVar.level < rd7Var.r4.p2.f()) {
                    xy6 I0 = rd7Var.I0();
                    long j2 = this.b;
                    I0.W(j2, usdVar, new tbf((Object) btaVar, (Object) usdVar, j2, (Object) rd7Var, (byte) 8));
                    break;
                } else {
                    btaVar.e2.setLoading(false);
                    btaVar.F2(true);
                    break;
                }
            default:
                j5b j5bVar = (j5b) obj3;
                bof bofVar = (bof) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (!j5bVar.i && j5bVar.q == bofVar) {
                    StringBuilder sb = new StringBuilder("Dictation: captions: ");
                    sb.append(arrayList.size());
                    sb.append(" chunks kept, read in ");
                    sb.append(SystemClock.elapsedRealtime() - j);
                    s98.q(" ms", sb);
                    j5bVar.r = arrayList;
                    j5bVar.s = true;
                    j5bVar.a();
                    j5bVar.p();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ rbf(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
