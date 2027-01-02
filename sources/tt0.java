// default package

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.AudioTrack;
import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tt0 implements cef, he3, te, NativeLifecycleLock.NativePointerCallable, p79, fd7, sr9, meb {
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

    @Override // p79
    public final boolean H(View view) {
        return false;
    }

    @Override // fd7
    public final void a(boolean z, klb klbVar, String str) {
        pm.h3(new yt0((zs8) this.c, this.b, klbVar, str, z, (dk3) this.d));
    }

    @Override // sr9
    public final Object apply(Object obj) {
        String str = (String) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        byte b = ((xf6) this.d).a;
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(b)});
        try {
            boolean z = rawQuery.getCount() > 0;
            rawQuery.close();
            long j = this.b;
            if (z) {
                sQLiteDatabase.execSQL(qm8.n(j, "UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", " WHERE log_source = ? AND reason = ?"), new String[]{str, Integer.toString(b)});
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

    @Override // cef
    public final void e(yyb yybVar) {
        ((du0) this.c).x0(true, this.b, yybVar, (TwoStepVerificationActivity) this.d);
    }

    @Override // p79
    public final void g(float f, float f2, int i, View view) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        Context context = (Context) this.d;
        RectF rectF = ProfileActivity.o7;
        profileActivity.U2(context, this.b, view, i, f, f2);
    }

    @Override // he3
    public final void i(oy8 oy8Var) {
        ((hy2) oy8Var.get()).d((String) this.c, this.b, (kc0) this.d);
    }

    @Override // meb
    public final Object n() {
        xb0 xb0Var = (xb0) this.c;
        pc0 pc0Var = (pc0) this.d;
        ur9 ur9Var = (ur9) xb0Var.c;
        long a = ((aj2) xb0Var.g).a() + this.b;
        ur9Var.getClass();
        ur9Var.d(new tz1(a, pc0Var));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        int i2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        long j = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 2:
                d13 d13Var = (d13) obj2;
                e61 e61Var = (e61) obj;
                if (!e61Var.U) {
                    e61Var.setLoading(true);
                    jke jkeVar = new jke();
                    jkeVar.peer = rd7.w1(d13Var.a).n1(j);
                    jkeVar.revoke = true;
                    ConnectionsManager.getInstance(d13Var.a).sendRequest(jkeVar, new b13(d13Var, e61Var, objArr == true ? 1 : 0));
                    break;
                }
                break;
            case 3:
                e eVar = (e) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                un1 un1Var = new un1((Object) eVar, this.b, (e) twoStepVerificationActivity, obj, (byte) 3);
                twoStepVerificationActivity.c0 = (byte) 1;
                twoStepVerificationActivity.e0 = un1Var;
                twoStepVerificationActivity.F0(new m45(eVar, twoStepVerificationActivity, objArr2 == true ? 1 : 0));
                break;
            case 4:
                vb5 vb5Var = (vb5) obj2;
                rd7.w1(vb5Var.m1.a).k(vb5Var.V0(), (w8d) obj, null, (e) vb5Var.a2.O().getFragmentStack().get(vb5Var.a2.O().getFragmentStack().size() - 1), false, new uu((Object) vb5Var, j, (byte) 16), null);
                break;
            case 9:
                bta btaVar = (bta) obj2;
                o11 h = bfVar.h(-1, true, true);
                h.d();
                khe kheVar = new khe();
                kheVar.stargift = (i4c) obj;
                ConnectionsManager.getInstance(btaVar.a).sendRequest(kheVar, new r97((Object) btaVar, (Object) h, this.b, (byte) 16));
                break;
            default:
                e7b e7bVar = (e7b) obj2;
                ArrayList arrayList = (ArrayList) obj;
                e7bVar.d.put(Long.valueOf(j), arrayList);
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    e7bVar.b.k(((Long) obj3).longValue(), Boolean.TRUE);
                }
                e7bVar.j(true);
                e7bVar.f(true);
                e7bVar.g(true);
                bfVar.dismiss();
                e7bVar.y.P = true;
                break;
        }
    }

    public /* synthetic */ tt0(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }

    @Override // p79
    public final void q(View view, float f, float f2) {
    }
}
