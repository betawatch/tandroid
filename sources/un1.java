// default package

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.provider.MediaStore;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class un1 implements qk, te3, cef, te, ip5, q5b, ty4, meb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ un1(Object obj, long j, e eVar, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = eVar;
        this.e = obj2;
    }

    @Override // ip5
    public final boolean A() {
        return false;
    }

    @Override // ip5
    public final void N(qzb qzbVar, qzb qzbVar2, double d, String str, qnc qncVar, qnc qncVar2, boolean z, hbd hbdVar) {
        ku1 ku1Var = (ku1) this.c;
        TLRPC.FileLocation[] fileLocationArr = (TLRPC.FileLocation[]) this.d;
        TLRPC.FileLocation[] fileLocationArr2 = (TLRPC.FileLocation[]) this.e;
        if (qzbVar == null && qzbVar2 == null && hbdVar == null) {
            fileLocationArr[0] = qncVar2.location;
            fileLocationArr2[0] = qncVar.location;
            return;
        }
        kle kleVar = new kle();
        if (qzbVar != null) {
            kleVar.file = qzbVar;
        }
        if (qzbVar2 != null) {
            kleVar.video = qzbVar2;
            kleVar.video_start_ts = d;
            kleVar.flags |= 4;
        }
        if (hbdVar != null) {
            kleVar.video_emoji_markup = hbdVar;
        }
        ku1Var.getConnectionsManager().sendRequest(kleVar, new hr2(ku1Var, fileLocationArr, str, fileLocationArr2, this.b));
    }

    @Override // ty4
    public final void a(h1d h1dVar, boolean z) {
        bta btaVar = (bta) this.c;
        uy4 uy4Var = (uy4) this.d;
        kxc kxcVar = (kxc) this.e;
        if (uy4Var.F1) {
            return;
        }
        btaVar.a1(kxcVar, this.b, h1dVar, z, uy4Var);
    }

    @Override // te3
    public final ScheduledFuture b(se3 se3Var) {
        byte b = this.a;
        Object obj = this.e;
        long j = this.b;
        Object obj2 = this.d;
        re3 re3Var = (re3) this.c;
        switch (b) {
            case 1:
                return re3Var.b.schedule(new pe3(re3Var, (Runnable) obj2, se3Var, (byte) 1), j, (TimeUnit) obj);
            default:
                return re3Var.b.schedule(new qe3(re3Var, (Callable) obj2, se3Var, (byte) 0), j, (TimeUnit) obj);
        }
    }

    @Override // cef
    public final void e(yyb yybVar) {
        e eVar = (e) this.c;
        TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
        ut0 ut0Var = (ut0) this.e;
        int currentAccount = eVar.getCurrentAccount();
        boolean[] zArr = u45.a;
        if (zArr[currentAccount]) {
            return;
        }
        zArr[currentAccount] = true;
        u45.b(eVar, this.b, yybVar, twoStepVerificationActivity, ut0Var, null);
    }

    @Override // ip5
    public final boolean g() {
        return true;
    }

    @Override // ip5
    public final rf8 getCloseIntoObject() {
        return null;
    }

    @Override // ip5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // q5b
    public final Bitmap i(BitmapFactory.Options options) {
        ro8 ro8Var = (ro8) this.c;
        s5b s5bVar = (s5b) this.d;
        long j = this.b;
        String str = (String) this.e;
        if (!s5bVar.K) {
            return BitmapFactory.decodeFile(str, options);
        }
        String str2 = s5bVar.N;
        if (str2 != null) {
            return BitmapFactory.decodeFile(str2, options);
        }
        try {
            return MediaStore.Video.Thumbnails.getThumbnail(ro8Var.getContext().getContentResolver(), j, 1, options);
        } catch (Throwable unused) {
            ro8Var.invalidate();
            return null;
        }
    }

    @Override // meb
    public final Object n() {
        xb0 xb0Var = (xb0) this.c;
        Iterable iterable = (Iterable) this.d;
        pc0 pc0Var = (pc0) this.e;
        ur9 ur9Var = (ur9) xb0Var.c;
        ur9Var.getClass();
        if (iterable.iterator().hasNext()) {
            String concat = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ".concat(ur9.j(iterable));
            SQLiteDatabase a = ur9Var.a();
            a.beginTransaction();
            try {
                a.compileStatement(concat).execute();
                Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                while (rawQuery.moveToNext()) {
                    try {
                        ur9Var.f(rawQuery.getInt(0), xf6.f, rawQuery.getString(1));
                    } catch (Throwable th) {
                        rawQuery.close();
                        throw th;
                    }
                }
                rawQuery.close();
                a.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                a.setTransactionSuccessful();
            } finally {
                a.endTransaction();
            }
        }
        ur9Var.d(new tz1(((aj2) xb0Var.g).a() + this.b, pc0Var));
        return null;
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        boolean z = false;
        Object obj = this.e;
        Object obj2 = this.d;
        long j = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 4:
                jc2 jc2Var = (jc2) obj3;
                Runnable runnable = (Runnable) obj;
                gg2 gg2Var = ((gg2[]) obj2)[0];
                if (gg2Var != null && gg2Var.b()) {
                    z = true;
                }
                vb5.m1(jc2Var, z, j, runnable);
                break;
            default:
                w8d w8dVar = (w8d) obj;
                ProfileActivity profileActivity = ((zs8) obj3).b;
                profileActivity.Q1 = true;
                Bundle m = sr2.m("scrollToTopOnResume", true);
                long j2 = -j;
                m.putLong("chat_id", j2);
                if (profileActivity.getMessagesController().C(m, (dk3) obj2, null, null)) {
                    ku1 ku1Var = new ku1(m);
                    profileActivity.getNotificationCenter().n(profileActivity, 4);
                    profileActivity.getNotificationCenter().k(4, new Object[0]);
                    profileActivity.getMessagesController().k(j2, w8dVar, null, ku1Var, true, null, null);
                    profileActivity.presentFragment(ku1Var, true);
                    break;
                }
                break;
        }
    }

    @Override // qk
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ((ku1) obj3).c9((ArrayList) obj2, this.b, (fu9) obj, z, i);
                break;
            default:
                m7g m7gVar = (m7g) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                fu9 fu9Var = (fu9) obj;
                if (z) {
                    u6a B = u6a.B(((e) m7gVar.b).getCurrentAccount());
                    long j = this.b;
                    B.p0(arrayList, j, false, false, true, i, 0, null, -1, 0L, 0L, null);
                    pm.i3(new oo7(m7gVar, j, (byte) 2), 400L);
                    fu9Var.dismiss();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ un1(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public /* synthetic */ un1(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    @Override // ip5
    public final void b0() {
    }

    @Override // ip5
    public final void M(float f) {
    }

    @Override // ip5
    public final void V(boolean z, boolean z2) {
    }
}
