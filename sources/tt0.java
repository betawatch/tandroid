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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class tt0 implements xec, wf3, td, NativeLifecycleLock.NativePointerCallable, rd9, eh7, dz9, job {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ tt0(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    @Override // eh7
    public final void a(boolean z, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str) {
        ul.e3(new yt0((cy8) this.c, this.b, tL_chatAdminRights, str, z, (xl3) this.d));
    }

    @Override // dz9
    public final Object apply(Object obj) {
        String str = (String) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        byte b = ((ti6) this.d).a;
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(b)});
        try {
            boolean z = rawQuery.getCount() > 0;
            rawQuery.close();
            long j = this.b;
            if (z) {
                sQLiteDatabase.execSQL(er8.n(j, "UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", " WHERE log_source = ? AND reason = ?"), new String[]{str, Integer.toString(b)});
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

    @Override // rd9
    public final void c(float f, float f2, int i, View view) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        Context context = (Context) this.d;
        RectF rectF = ProfileActivity.s7;
        profileActivity.I2(context, this.b, view, i, f, f2);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$addTrack$0;
        lambda$addTrack$0 = ((MediaStream) this.c).lambda$addTrack$0(this.b, (AudioTrack) this.d, j);
        return lambda$addTrack$0;
    }

    @Override // job
    public final Object f() {
        eb0 eb0Var = (eb0) this.c;
        wb0 wb0Var = (wb0) this.d;
        fz9 fz9Var = (fz9) eb0Var.c;
        long d = ((jl2) eb0Var.g).d() + this.b;
        fz9Var.getClass();
        fz9Var.c(new m12(d, wb0Var));
        return null;
    }

    @Override // wf3
    public final void g(v39 v39Var) {
        ((b13) v39Var.get()).d((String) this.c, this.b, (rb0) this.d);
    }

    @Override // xec
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((eu0) this.c).p0(true, this.b, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override // rd9
    public final boolean o0(View view) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        int i2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        long j = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 2:
                a43 a43Var = (a43) obj2;
                g61 g61Var = (g61) obj;
                if (!g61Var.R) {
                    g61Var.setLoading(true);
                    TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
                    getgroupcallstreamrtmpurl.peer = qh7.s1(a43Var.a).j1(j);
                    getgroupcallstreamrtmpurl.revoke = true;
                    ConnectionsManager.getInstance(a43Var.a).sendRequest(getgroupcallstreamrtmpurl, new y33(a43Var, g61Var, objArr == true ? 1 : 0));
                    break;
                }
                break;
            case 3:
                e eVar = (e) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                fp1 fp1Var = new fp1((Object) eVar, this.b, (e) twoStepVerificationActivity, obj, (byte) 3);
                twoStepVerificationActivity.a0 = (byte) 1;
                twoStepVerificationActivity.c0 = fp1Var;
                twoStepVerificationActivity.x0(new o55(eVar, twoStepVerificationActivity, objArr2 == true ? 1 : 0));
                break;
            case 4:
                td5 td5Var = (td5) obj2;
                qh7.s1(td5Var.j1.a).k(td5Var.U0(), (TLRPC.User) obj, null, (e) td5Var.X1.N().getFragmentStack().get(td5Var.X1.N().getFragmentStack().size() - 1), false, new bu((Object) td5Var, j, (byte) 16), null);
                break;
            case 9:
                m2b m2bVar = (m2b) obj2;
                p11 j2 = wdVar.j(-1, true, true);
                j2.d();
                TL_stars.deleteStarGift deletestargift = new TL_stars.deleteStarGift();
                deletestargift.stargift = (TL_stars.InputSavedStarGift) obj;
                ConnectionsManager.getInstance(m2bVar.a).sendRequest(deletestargift, new jd7((Object) m2bVar, (Object) j2, this.b, (byte) 16));
                break;
            default:
                jhb jhbVar = (jhb) obj2;
                ArrayList arrayList = (ArrayList) obj;
                jhbVar.d.put(Long.valueOf(j), arrayList);
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    jhbVar.b.k(((Long) obj3).longValue(), Boolean.TRUE);
                }
                jhbVar.j(true);
                jhbVar.f(true);
                jhbVar.g(true);
                wdVar.dismiss();
                jhbVar.y.M = true;
                break;
        }
    }

    public /* synthetic */ tt0(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }

    @Override // rd9
    public final void Q(View view, float f, float f2) {
    }
}
