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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bt0 implements gcc, xe3, ed, NativeLifecycleLock.NativePointerCallable, jb9, tf7, vw9, vlb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bt0(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    @Override // tf7
    public final void a(boolean z, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str) {
        gl.d3(new gt0((vv8) this.c, this.b, tL_chatAdminRights, str, z, (yk3) this.d));
    }

    @Override // vw9
    public final Object apply(Object obj) {
        String str = (String) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        byte b = ((ih6) this.d).a;
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(b)});
        try {
            boolean z = rawQuery.getCount() > 0;
            rawQuery.close();
            long j = this.b;
            if (z) {
                sQLiteDatabase.execSQL(zo8.n(j, "UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", " WHERE log_source = ? AND reason = ?"), new String[]{str, Integer.toString(b)});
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

    @Override // jb9
    public final boolean f0(View view) {
        return false;
    }

    @Override // gcc
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((mt0) this.c).p0(true, this.b, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override // jb9
    public final void h(float f, float f2, int i, View view) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        Context context = (Context) this.d;
        RectF rectF = ProfileActivity.Z6;
        profileActivity.y2(context, this.b, view, i, f, f2);
    }

    @Override // xe3
    public final void i(o19 o19Var) {
        ((d03) o19Var.get()).d((String) this.c, this.b, (ya0) this.d);
    }

    @Override // vlb
    public final Object j() {
        la0 la0Var = (la0) this.c;
        db0 db0Var = (db0) this.d;
        xw9 xw9Var = (xw9) la0Var.c;
        long e = ((rk2) la0Var.g).e() + this.b;
        xw9Var.getClass();
        xw9Var.c(new u02(e, db0Var));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        int i2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        long j = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 2:
                c33 c33Var = (c33) obj2;
                o51 o51Var = (o51) obj;
                if (!o51Var.R) {
                    o51Var.setLoading(true);
                    TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
                    getgroupcallstreamrtmpurl.peer = fg7.s1(c33Var.a).j1(j);
                    getgroupcallstreamrtmpurl.revoke = true;
                    ConnectionsManager.getInstance(c33Var.a).sendRequest(getgroupcallstreamrtmpurl, new a33(c33Var, o51Var, objArr == true ? 1 : 0));
                    break;
                }
                break;
            case 3:
                e eVar = (e) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                xn1 xn1Var = new xn1((Object) eVar, this.b, (e) twoStepVerificationActivity, obj, (byte) 3);
                twoStepVerificationActivity.a0 = (byte) 1;
                twoStepVerificationActivity.c0 = xn1Var;
                twoStepVerificationActivity.x0(new e45(eVar, twoStepVerificationActivity, objArr2 == true ? 1 : 0));
                break;
            case 4:
                jc5 jc5Var = (jc5) obj2;
                fg7.s1(jc5Var.j1.a).k(jc5Var.U0(), (TLRPC.User) obj, null, (e) jc5Var.X1.N().getFragmentStack().get(jc5Var.X1.N().getFragmentStack().size() - 1), false, new ht((Object) jc5Var, j, (byte) 16), null);
                break;
            case 9:
                xza xzaVar = (xza) obj2;
                x01 g = hdVar.g(-1, true, true);
                g.d();
                TL_stars.deleteStarGift deletestargift = new TL_stars.deleteStarGift();
                deletestargift.stargift = (TL_stars.InputSavedStarGift) obj;
                ConnectionsManager.getInstance(xzaVar.a).sendRequest(deletestargift, new zb7((Object) xzaVar, (Object) g, this.b, (byte) 16));
                break;
            default:
                ueb uebVar = (ueb) obj2;
                ArrayList arrayList = (ArrayList) obj;
                uebVar.d.put(Long.valueOf(j), arrayList);
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    uebVar.b.k(((Long) obj3).longValue(), Boolean.TRUE);
                }
                uebVar.j(true);
                uebVar.f(true);
                uebVar.g(true);
                hdVar.dismiss();
                uebVar.y.M = true;
                break;
        }
    }

    public /* synthetic */ bt0(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }

    @Override // jb9
    public final void H(View view, float f, float f2) {
    }
}
