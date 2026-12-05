// default package

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.AudioTrack;
import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ot0 implements qec, qf3, nd, NativeLifecycleLock.NativePointerCallable, id9, yg7, sy9, bob {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ot0(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    @Override // yg7
    public final void a(boolean z, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str) {
        pl.e3(new tt0((sx8) this.c, this.b, tL_chatAdminRights, str, z, (rl3) this.d));
    }

    @Override // sy9
    public final Object apply(Object obj) {
        String str = (String) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        byte b = ((oi6) this.d).a;
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(b)});
        try {
            boolean z = rawQuery.getCount() > 0;
            rawQuery.close();
            long j = this.b;
            if (z) {
                sQLiteDatabase.execSQL(xq8.n(j, "UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", " WHERE log_source = ? AND reason = ?"), new String[]{str, Integer.toString(b)});
                return null;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put("reason", Integer.valueOf(b));
            contentValues.put("events_dropped_count", Long.valueOf(j));
            sQLiteDatabase.insert("log_event_dropped", null, contentValues);
            return null;
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$addTrack$0;
        lambda$addTrack$0 = ((MediaStream) this.c).lambda$addTrack$0(this.b, (AudioTrack) this.d, j);
        return lambda$addTrack$0;
    }

    @Override // id9
    public final boolean e0(View view) {
        return false;
    }

    @Override // id9
    public final void f(float f, float f2, int i, View view) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        Context context = (Context) this.d;
        RectF rectF = ProfileActivity.a7;
        profileActivity.y2(context, this.b, view, i, f, f2);
    }

    @Override // qf3
    public final void h(m39 m39Var) {
        ((w03) m39Var.get()).d((String) this.c, this.b, (mb0) this.d);
    }

    @Override // bob
    public final Object i() {
        za0 za0Var = (za0) this.c;
        rb0 rb0Var = (rb0) this.d;
        uy9 uy9Var = (uy9) za0Var.c;
        long e = ((el2) za0Var.g).e() + this.b;
        uy9Var.getClass();
        uy9Var.c(new h12(e, rb0Var));
        return null;
    }

    @Override // qec
    public final void j(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((zt0) this.c).p0(true, this.b, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        int i2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        long j = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 2:
                v33 v33Var = (v33) obj2;
                b61 b61Var = (b61) obj;
                if (!b61Var.R) {
                    b61Var.setLoading(true);
                    TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
                    getgroupcallstreamrtmpurl.peer = kh7.s1(v33Var.a).j1(j);
                    getgroupcallstreamrtmpurl.revoke = true;
                    ConnectionsManager.getInstance(v33Var.a).sendRequest(getgroupcallstreamrtmpurl, new t33(v33Var, b61Var, objArr == true ? 1 : 0));
                    break;
                }
                break;
            case 3:
                e eVar = (e) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                zo1 zo1Var = new zo1((Object) eVar, this.b, (e) twoStepVerificationActivity, obj, (byte) 3);
                twoStepVerificationActivity.a0 = (byte) 1;
                twoStepVerificationActivity.c0 = zo1Var;
                twoStepVerificationActivity.x0(new i55(eVar, twoStepVerificationActivity, objArr2 == true ? 1 : 0));
                break;
            case 4:
                nd5 nd5Var = (nd5) obj2;
                kh7.s1(nd5Var.j1.a).k(nd5Var.U0(), (TLRPC.User) obj, null, (e) nd5Var.X1.N().getFragmentStack().get(nd5Var.X1.N().getFragmentStack().size() - 1), false, new wt((Object) nd5Var, j, (byte) 16), null);
                break;
            case 9:
                d2b d2bVar = (d2b) obj2;
                k11 g = qdVar.g(-1, true, true);
                g.d();
                TL_stars.deleteStarGift deletestargift = new TL_stars.deleteStarGift();
                deletestargift.stargift = (TL_stars.InputSavedStarGift) obj;
                ConnectionsManager.getInstance(d2bVar.a).sendRequest(deletestargift, new gd7((Object) d2bVar, (Object) g, this.b, (byte) 16));
                break;
            default:
                ahb ahbVar = (ahb) obj2;
                ArrayList arrayList = (ArrayList) obj;
                ahbVar.d.put(Long.valueOf(j), arrayList);
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    ahbVar.b.k(((Long) obj3).longValue(), Boolean.TRUE);
                }
                ahbVar.j(true);
                ahbVar.f(true);
                ahbVar.g(true);
                qdVar.dismiss();
                ahbVar.y.M = true;
                break;
        }
    }

    public /* synthetic */ ot0(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }

    @Override // id9
    public final void H(View view, float f, float f2) {
    }
}
