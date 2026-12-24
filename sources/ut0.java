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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_deleteStarGift;
import org.telegram.tlgen.TLMethod_phone_getGroupCallStreamRtmpUrl;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.AudioTrack;
import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ut0 implements bkc, jg3, vd, NativeLifecycleLock.NativePointerCallable, qh9, dk7, u2a, ftb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ut0(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    @Override // dk7
    public final void a(boolean z, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str) {
        bm.g3(new zt0((t19) this.c, this.b, tL_chatAdminRights, str, z, (om3) this.d));
    }

    @Override // u2a
    public final Object apply(Object obj) {
        String str = (String) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        byte b = ((kl6) this.d).a;
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(b)});
        try {
            boolean z = rawQuery.getCount() > 0;
            rawQuery.close();
            long j = this.b;
            if (z) {
                sQLiteDatabase.execSQL(vu8.n(j, "UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", " WHERE log_source = ? AND reason = ?"), new String[]{str, Integer.toString(b)});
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

    @Override // qh9
    public final void f(float f, float f2, int i, View view) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        Context context = (Context) this.d;
        RectF rectF = ProfileActivity.g7;
        profileActivity.L2(context, this.b, view, i, f, f2);
    }

    @Override // jg3
    public final void g(x79 x79Var) {
        ((o13) x79Var.get()).d((String) this.c, this.b, (xb0) this.d);
    }

    @Override // bkc
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((fu0) this.c).q0(true, this.b, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override // ftb
    public final Object n() {
        kb0 kb0Var = (kb0) this.c;
        cc0 cc0Var = (cc0) this.d;
        w2a w2aVar = (w2a) kb0Var.c;
        long d = ((zl2) kb0Var.g).d() + this.b;
        w2aVar.getClass();
        w2aVar.d(new f12(d, cc0Var));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vd
    public final void u(de deVar, int i) {
        byte b = this.a;
        int i2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        long j = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 2:
                n43 n43Var = (n43) obj2;
                l61 l61Var = (l61) obj;
                if (!l61Var.R) {
                    l61Var.setLoading(true);
                    TLMethod_phone_getGroupCallStreamRtmpUrl tLMethod_phone_getGroupCallStreamRtmpUrl = new TLMethod_phone_getGroupCallStreamRtmpUrl();
                    tLMethod_phone_getGroupCallStreamRtmpUrl.peer = pk7.u1(n43Var.a).l1(j);
                    tLMethod_phone_getGroupCallStreamRtmpUrl.revoke = true;
                    ConnectionsManager.getInstance(n43Var.a).sendRequest(tLMethod_phone_getGroupCallStreamRtmpUrl, new l43(n43Var, l61Var, objArr == true ? 1 : 0));
                    break;
                }
                break;
            case 3:
                e eVar = (e) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                cp1 cp1Var = new cp1((Object) eVar, this.b, (e) twoStepVerificationActivity, obj, (byte) 3);
                twoStepVerificationActivity.Z = (byte) 1;
                twoStepVerificationActivity.b0 = cp1Var;
                twoStepVerificationActivity.y0(new w75(eVar, twoStepVerificationActivity, objArr2 == true ? 1 : 0));
                break;
            case 4:
                jg5 jg5Var = (jg5) obj2;
                pk7.u1(jg5Var.j1.a).k(jg5Var.V0(), (TLRPC.User) obj, null, (e) jg5Var.X1.O().getFragmentStack().get(jg5Var.X1.O().getFragmentStack().size() - 1), false, new hu((Object) jg5Var, j, (byte) 17), null);
                break;
            case 9:
                o6b o6bVar = (o6b) obj2;
                r11 h = deVar.h(-1, true, true);
                h.d();
                TLMethod_payments_deleteStarGift tLMethod_payments_deleteStarGift = new TLMethod_payments_deleteStarGift();
                tLMethod_payments_deleteStarGift.stargift = (TL_stars.InputSavedStarGift) obj;
                ConnectionsManager.getInstance(o6bVar.a).sendRequest(tLMethod_payments_deleteStarGift, new ig7((Object) o6bVar, (Object) h, this.b, (byte) 16));
                break;
            default:
                vlb vlbVar = (vlb) obj2;
                ArrayList arrayList = (ArrayList) obj;
                vlbVar.d.put(Long.valueOf(j), arrayList);
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    vlbVar.b.k(((Long) obj3).longValue(), Boolean.TRUE);
                }
                vlbVar.j(true);
                vlbVar.f(true);
                vlbVar.g(true);
                deVar.dismiss();
                vlbVar.y.M = true;
                break;
        }
    }

    @Override // qh9
    public final boolean v(View view) {
        return false;
    }

    public /* synthetic */ ut0(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }

    @Override // qh9
    public final void s(View view, float f, float f2) {
    }
}
