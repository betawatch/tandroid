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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.AudioTrack;
import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hv0 implements bae, vj3, ve, NativeLifecycleLock.NativePointerCallable, en9, kp7, v8a, ozb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ hv0(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    @Override // kp7
    public final void a(boolean z, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str) {
        an.h3(new mv0((j79) this.c, this.b, tL_chatAdminRights, str, z, (yp3) this.d));
    }

    @Override // v8a
    public final Object apply(Object obj) {
        String str = (String) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        byte b = ((dr6) this.d).a;
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(b)});
        try {
            boolean z = rawQuery.getCount() > 0;
            rawQuery.close();
            long j = this.b;
            if (z) {
                sQLiteDatabase.execSQL(g09.n(j, "UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", " WHERE log_source = ? AND reason = ?"), new String[]{str, Integer.toString(b)});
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

    @Override // en9
    public final void d(float f, float f2, int i, View view) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        Context context = (Context) this.d;
        RectF rectF = ProfileActivity.o7;
        profileActivity.U2(context, this.b, view, i, f, f2);
    }

    @Override // bae
    public final void e(w2c w2cVar) {
        ((rv0) this.c).x0(true, this.b, w2cVar, (TwoStepVerificationActivity) this.d);
    }

    @Override // ozb
    public final Object f() {
        tc0 tc0Var = (tc0) this.c;
        ld0 ld0Var = (ld0) this.d;
        x8a x8aVar = (x8a) tc0Var.c;
        long t = ((wn2) tc0Var.g).t() + this.b;
        x8aVar.getClass();
        x8aVar.d(new d32(t, ld0Var));
        return null;
    }

    @Override // vj3
    public final void g(kd9 kd9Var) {
        ((p33) kd9Var.get()).d((String) this.c, this.b, (gd0) this.d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        int i2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        long j = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 2:
                p63 p63Var = (p63) obj2;
                y71 y71Var = (y71) obj;
                if (!y71Var.U) {
                    y71Var.setLoading(true);
                    ved vedVar = new ved();
                    vedVar.peer = wp7.w1(p63Var.a).n1(j);
                    vedVar.revoke = true;
                    ConnectionsManager.getInstance(p63Var.a).sendRequest(vedVar, new n63(p63Var, y71Var, objArr == true ? 1 : 0));
                    break;
                }
                break;
            case 3:
                e eVar = (e) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                oq1 oq1Var = new oq1((Object) eVar, this.b, (e) twoStepVerificationActivity, obj, (byte) 3);
                twoStepVerificationActivity.c0 = (byte) 1;
                twoStepVerificationActivity.e0 = oq1Var;
                twoStepVerificationActivity.F0(new ed5(eVar, twoStepVerificationActivity, objArr2 == true ? 1 : 0));
                break;
            case 4:
                nl5 nl5Var = (nl5) obj2;
                wp7.w1(nl5Var.m1.a).k(nl5Var.V0(), (TLRPC.User) obj, null, (e) nl5Var.a2.O().getFragmentStack().get(nl5Var.a2.O().getFragmentStack().size() - 1), false, new hv((Object) nl5Var, j, (byte) 16), null);
                break;
            case 9:
                hdb hdbVar = (hdb) obj2;
                e31 h = dfVar.h(-1, true, true);
                h.d();
                wbd wbdVar = new wbd();
                wbdVar.stargift = (m3c) obj;
                ConnectionsManager.getInstance(hdbVar.a).sendRequest(wbdVar, new kl7((Object) hdbVar, (Object) h, this.b, (byte) 16));
                break;
            default:
                lsb lsbVar = (lsb) obj2;
                ArrayList arrayList = (ArrayList) obj;
                lsbVar.d.put(Long.valueOf(j), arrayList);
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    lsbVar.b.k(((Long) obj3).longValue(), Boolean.TRUE);
                }
                lsbVar.j(true);
                lsbVar.f(true);
                lsbVar.g(true);
                dfVar.dismiss();
                lsbVar.y.P = true;
                break;
        }
    }

    @Override // en9
    public final boolean u(View view) {
        return false;
    }

    public /* synthetic */ hv0(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }

    @Override // en9
    public final void q(View view, float f, float f2) {
    }
}
