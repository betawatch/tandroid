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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class nt0 implements bdc, qf3, md, NativeLifecycleLock.NativePointerCallable, bc9, ng7, lx9, omb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ nt0(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    @Override // ng7
    public final void a(boolean z, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str) {
        ol.d3(new st0((mw8) this.c, this.b, tL_chatAdminRights, str, z, (rl3) this.d));
    }

    @Override // lx9
    public final Object apply(Object obj) {
        String str = (String) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        byte b = ((di6) this.d).a;
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(b)});
        try {
            boolean z = rawQuery.getCount() > 0;
            rawQuery.close();
            long j = this.b;
            if (z) {
                sQLiteDatabase.execSQL(op8.n(j, "UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", " WHERE log_source = ? AND reason = ?"), new String[]{str, Integer.toString(b)});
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

    @Override // bc9
    public final boolean f0(View view) {
        return false;
    }

    @Override // bdc
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((yt0) this.c).p0(true, this.b, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override // bc9
    public final void h(float f, float f2, int i, View view) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        Context context = (Context) this.d;
        RectF rectF = ProfileActivity.Z6;
        profileActivity.y2(context, this.b, view, i, f, f2);
    }

    @Override // qf3
    public final void i(f29 f29Var) {
        ((w03) f29Var.get()).d((String) this.c, this.b, (lb0) this.d);
    }

    @Override // omb
    public final Object m() {
        ya0 ya0Var = (ya0) this.c;
        qb0 qb0Var = (qb0) this.d;
        nx9 nx9Var = (nx9) ya0Var.c;
        long e = ((el2) ya0Var.g).e() + this.b;
        nx9Var.getClass();
        nx9Var.c(new h12(e, qb0Var));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // md
    public final void n(pd pdVar, int i) {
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
                a61 a61Var = (a61) obj;
                if (!a61Var.R) {
                    a61Var.setLoading(true);
                    TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
                    getgroupcallstreamrtmpurl.peer = zg7.s1(v33Var.a).j1(j);
                    getgroupcallstreamrtmpurl.revoke = true;
                    ConnectionsManager.getInstance(v33Var.a).sendRequest(getgroupcallstreamrtmpurl, new t33(v33Var, a61Var, objArr == true ? 1 : 0));
                    break;
                }
                break;
            case 3:
                e eVar = (e) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                ko1 ko1Var = new ko1((Object) eVar, this.b, (e) twoStepVerificationActivity, obj, (byte) 3);
                twoStepVerificationActivity.a0 = (byte) 1;
                twoStepVerificationActivity.c0 = ko1Var;
                twoStepVerificationActivity.x0(new z45(eVar, twoStepVerificationActivity, objArr2 == true ? 1 : 0));
                break;
            case 4:
                ed5 ed5Var = (ed5) obj2;
                zg7.s1(ed5Var.j1.a).k(ed5Var.U0(), (TLRPC.User) obj, null, (e) ed5Var.X1.N().getFragmentStack().get(ed5Var.X1.N().getFragmentStack().size() - 1), false, new vt((Object) ed5Var, j, (byte) 16), null);
                break;
            case 9:
                q0b q0bVar = (q0b) obj2;
                j11 g = pdVar.g(-1, true, true);
                g.d();
                TL_stars.deleteStarGift deletestargift = new TL_stars.deleteStarGift();
                deletestargift.stargift = (TL_stars.InputSavedStarGift) obj;
                ConnectionsManager.getInstance(q0bVar.a).sendRequest(deletestargift, new sc7((Object) q0bVar, (Object) g, this.b, (byte) 16));
                break;
            default:
                nfb nfbVar = (nfb) obj2;
                ArrayList arrayList = (ArrayList) obj;
                nfbVar.d.put(Long.valueOf(j), arrayList);
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    nfbVar.b.k(((Long) obj3).longValue(), Boolean.TRUE);
                }
                nfbVar.j(true);
                nfbVar.f(true);
                nfbVar.g(true);
                pdVar.dismiss();
                nfbVar.y.M = true;
                break;
        }
    }

    public /* synthetic */ nt0(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }

    @Override // bc9
    public final void J(View view, float f, float f2) {
    }
}
