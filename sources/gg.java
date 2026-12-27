// default package

import android.app.Activity;
import android.content.SharedPreferences;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gg implements qhe {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Serializable h;

    public /* synthetic */ gg(int i, long j, krd krdVar, qhe qheVar, Activity activity, ArrayList arrayList, HashMap hashMap) {
        this.c = i;
        this.d = arrayList;
        this.b = j;
        this.e = activity;
        this.f = krdVar;
        this.g = qheVar;
        this.h = hashMap;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        Serializable serializable = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj5;
                Activity activity = (Activity) obj4;
                krd krdVar = (krd) obj3;
                qhe qheVar = (qhe) obj2;
                HashMap hashMap = (HashMap) serializable;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                int i = this.c;
                if (booleanValue) {
                    SharedPreferences.Editor edit = kq7.w1(i).d4.edit();
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj6 = arrayList.get(i2);
                        i2++;
                        Long l = (Long) obj6;
                        long longValue = l.longValue();
                        long Q1 = kq7.w1(i).Q1(longValue);
                        if (Q1 <= 0 && longValue > 0) {
                            Q1 = dm3.j(kq7.w1(i).T2(longValue));
                        }
                        edit.putLong(g19.n(longValue, "ask_paid_message_", "_price"), Q1);
                        sgb.v(i, false).O.put(l, Long.valueOf(System.currentTimeMillis()));
                    }
                    edit.apply();
                }
                lg lgVar = new lg(i, this.b, krdVar, qheVar, activity, arrayList, hashMap);
                if (!sgb.v(i, false).e) {
                    sgb v = sgb.v(i, false);
                    v.e = false;
                    v.n(lgVar, false, true);
                    v.e = true;
                    break;
                } else {
                    lgVar.run();
                    break;
                }
            case 1:
                hk2 hk2Var = (hk2) obj5;
                TLObject tLObject = (TLObject) obj4;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) obj3;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) obj2;
                String str = (String) serializable;
                int intValue = ((Integer) obj).intValue();
                boolean[] zArr = new boolean[1];
                boolean z = (tLObject instanceof TLRPC.TL_channelParticipantAdmin) || (tLObject instanceof TLRPC.TL_chatParticipantAdmin);
                long j = hk2Var.Q;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = hk2Var.H;
                long j2 = this.b;
                pj2 pj2Var = new pj2(hk2Var, j2, j, tL_chatAdminRights, tL_chatBannedRights2, tL_chatBannedRights, str, intValue, zArr, j2);
                pj2Var.b1 = new qj2(hk2Var, intValue, j2, this.c, z, zArr);
                hk2Var.presentFragment(pj2Var);
                break;
            default:
                String str2 = LaunchActivity.I1;
                tbd tbdVar = new tbd();
                int i3 = this.c;
                tbdVar.bot = kq7.w1(i3).s1(this.b);
                tbdVar.enabled = true;
                tbdVar.write_allowed = true;
                ConnectionsManager.getInstance(i3).sendRequest(tbdVar, new ov((LaunchActivity) obj5, i3, (zp3) obj4, (e) obj3, (TLRPC.User) obj2, (String) serializable), 66);
                break;
        }
    }

    public /* synthetic */ gg(hk2 hk2Var, long j, int i, TLObject tLObject, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        this.d = hk2Var;
        this.b = j;
        this.c = i;
        this.e = tLObject;
        this.f = tL_chatAdminRights;
        this.g = tL_chatBannedRights;
        this.h = str;
    }

    public /* synthetic */ gg(LaunchActivity launchActivity, int i, long j, zp3 zp3Var, e eVar, TLRPC.User user, String str) {
        this.d = launchActivity;
        this.c = i;
        this.b = j;
        this.e = zp3Var;
        this.f = eVar;
        this.g = user;
        this.h = str;
    }
}
