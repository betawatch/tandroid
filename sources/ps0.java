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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ps0 implements s9c, zd3, ed, NativeLifecycleLock.NativePointerCallable, a99, qd7, ku9, ijb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ps0(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    @Override // a99
    public final boolean C(View view) {
        return false;
    }

    @Override // qd7
    public final void a(boolean z, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str) {
        gl.d3(new us0((it8) this.c, this.b, tL_chatAdminRights, str, z, (dk3) this.d));
    }

    @Override // ku9
    public final Object apply(Object obj) {
        String str = (String) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        byte b = ((gf6) this.d).a;
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(b)});
        try {
            boolean z = rawQuery.getCount() > 0;
            rawQuery.close();
            long j = this.b;
            if (z) {
                sQLiteDatabase.execSQL(km8.n(j, "UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", " WHERE log_source = ? AND reason = ?"), new String[]{str, Integer.toString(b)});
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

    @Override // a99
    public final void d(float f, float f2, int i, View view) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        Context context = (Context) this.d;
        RectF rectF = ProfileActivity.Z6;
        profileActivity.x2(context, this.b, view, i, f, f2);
    }

    @Override // zd3
    public final void g(bz8 bz8Var) {
        ((jz2) bz8Var.get()).d((String) this.c, this.b, (oa0) this.d);
    }

    @Override // s9c
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((at0) this.c).n0(true, this.b, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override // ijb
    public final Object j() {
        ba0 ba0Var = (ba0) this.c;
        ta0 ta0Var = (ta0) this.d;
        mu9 mu9Var = (mu9) ba0Var.c;
        long e = ((xj2) ba0Var.g).e() + this.b;
        mu9Var.getClass();
        mu9Var.c(new l02(e, ta0Var));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ed
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        int i2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        long j = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 2:
                h23 h23Var = (h23) obj2;
                d51 d51Var = (d51) obj;
                if (!d51Var.R) {
                    d51Var.setLoading(true);
                    TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
                    getgroupcallstreamrtmpurl.peer = ce7.s1(h23Var.a).j1(j);
                    getgroupcallstreamrtmpurl.revoke = true;
                    ConnectionsManager.getInstance(h23Var.a).sendRequest(getgroupcallstreamrtmpurl, new f23(h23Var, d51Var, objArr == true ? 1 : 0));
                    break;
                }
                break;
            case 3:
                e eVar = (e) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                ln1 ln1Var = new ln1((Object) eVar, this.b, (e) twoStepVerificationActivity, obj, (byte) 3);
                twoStepVerificationActivity.a0 = (byte) 1;
                twoStepVerificationActivity.c0 = ln1Var;
                twoStepVerificationActivity.w0(new m25(eVar, twoStepVerificationActivity, objArr2 == true ? 1 : 0));
                break;
            case 4:
                ha5 ha5Var = (ha5) obj2;
                ce7.s1(ha5Var.n1.a).k(ha5Var.a1(), (TLRPC.User) obj, null, (e) ha5Var.b2.N().getFragmentStack().get(ha5Var.b2.N().getFragmentStack().size() - 1), false, new jt((Object) ha5Var, j, (byte) 16), null);
                break;
            case 9:
                kxa kxaVar = (kxa) obj2;
                m01 g = hdVar.g(-1, true, true);
                g.d();
                TL_stars.deleteStarGift deletestargift = new TL_stars.deleteStarGift();
                deletestargift.stargift = (TL_stars.InputSavedStarGift) obj;
                ConnectionsManager.getInstance(kxaVar.a).sendRequest(deletestargift, new w97((Object) kxaVar, (Object) g, this.b, (byte) 16));
                break;
            default:
                jcb jcbVar = (jcb) obj2;
                ArrayList arrayList = (ArrayList) obj;
                jcbVar.d.put(Long.valueOf(j), arrayList);
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    jcbVar.b.k(((Long) obj3).longValue(), Boolean.TRUE);
                }
                jcbVar.j(true);
                jcbVar.f(true);
                jcbVar.g(true);
                hdVar.dismiss();
                jcbVar.y.M = true;
                break;
        }
    }

    public /* synthetic */ ps0(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }

    @Override // a99
    public final void u(View view, float f, float f2) {
    }
}
