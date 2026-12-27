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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class oq1 implements bl, hk3, bae, ve, b06, tqb, e75, ozb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ oq1(Object obj, long j, e eVar, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = eVar;
        this.e = obj2;
    }

    @Override // b06
    public final boolean A() {
        return false;
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ((qx1) obj3).c9((ArrayList) obj2, this.b, (jba) obj, z, i);
                break;
            default:
                y08 y08Var = (y08) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                jba jbaVar = (jba) obj;
                if (z) {
                    xoa B = xoa.B(y08Var.a.getCurrentAccount());
                    long j = this.b;
                    B.p0(arrayList, j, false, false, true, i, 0, null, -1, 0L, 0L, null);
                    an.i3(new w08(y08Var, j, (byte) 2), 400L);
                    jbaVar.dismiss();
                    break;
                }
                break;
        }
    }

    @Override // e75
    public final void a(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        hdb hdbVar = (hdb) this.c;
        f75 f75Var = (f75) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        if (f75Var.F1) {
            return;
        }
        hdbVar.a1(tL_starGiftUnique, this.b, tL_textWithEntities, z, f75Var);
    }

    @Override // hk3
    public final ScheduledFuture b(gk3 gk3Var) {
        byte b = this.a;
        Object obj = this.e;
        long j = this.b;
        Object obj2 = this.d;
        fk3 fk3Var = (fk3) this.c;
        switch (b) {
            case 1:
                return fk3Var.b.schedule(new dk3(fk3Var, (Runnable) obj2, gk3Var, (byte) 1), j, (TimeUnit) obj);
            default:
                return fk3Var.b.schedule(new ek3(fk3Var, (Callable) obj2, gk3Var, (byte) 0), j, (TimeUnit) obj);
        }
    }

    @Override // b06
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        qx1 qx1Var = (qx1) this.c;
        TLRPC.FileLocation[] fileLocationArr = (TLRPC.FileLocation[]) this.d;
        TLRPC.FileLocation[] fileLocationArr2 = (TLRPC.FileLocation[]) this.e;
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            fileLocationArr[0] = photoSize2.location;
            fileLocationArr2[0] = photoSize.location;
            return;
        }
        wfd wfdVar = new wfd();
        if (inputFile != null) {
            wfdVar.file = inputFile;
            wfdVar.flags |= 1;
        }
        if (inputFile2 != null) {
            wfdVar.video = inputFile2;
            int i = wfdVar.flags;
            wfdVar.video_start_ts = d;
            wfdVar.flags = i | 6;
        }
        if (videoSize != null) {
            wfdVar.video_emoji_markup = videoSize;
            wfdVar.flags |= 16;
        }
        qx1Var.getConnectionsManager().sendRequest(wfdVar, new hw2(qx1Var, fileLocationArr, str, fileLocationArr2, this.b));
    }

    @Override // bae
    public final void e(w2c w2cVar) {
        e eVar = (e) this.c;
        TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
        iv0 iv0Var = (iv0) this.e;
        int currentAccount = eVar.getCurrentAccount();
        boolean[] zArr = md5.a;
        if (zArr[currentAccount]) {
            return;
        }
        zArr[currentAccount] = true;
        md5.b(eVar, this.b, w2cVar, twoStepVerificationActivity, iv0Var, null);
    }

    @Override // ozb
    public final Object f() {
        tc0 tc0Var = (tc0) this.c;
        Iterable iterable = (Iterable) this.d;
        ld0 ld0Var = (ld0) this.e;
        x8a x8aVar = (x8a) tc0Var.c;
        x8aVar.getClass();
        if (iterable.iterator().hasNext()) {
            String concat = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ".concat(x8a.j(iterable));
            SQLiteDatabase a = x8aVar.a();
            a.beginTransaction();
            try {
                a.compileStatement(concat).execute();
                Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                while (rawQuery.moveToNext()) {
                    try {
                        x8aVar.f(rawQuery.getInt(0), dr6.f, rawQuery.getString(1));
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
        x8aVar.d(new d32(((wn2) tc0Var.g).t() + this.b, ld0Var));
        return null;
    }

    @Override // b06
    public final boolean g() {
        return true;
    }

    @Override // b06
    public final zs8 getCloseIntoObject() {
        return null;
    }

    @Override // b06
    public final String getInitialSearchString() {
        return null;
    }

    @Override // tqb
    public final Bitmap i(BitmapFactory.Options options) {
        n29 n29Var = (n29) this.c;
        vqb vqbVar = (vqb) this.d;
        long j = this.b;
        String str = (String) this.e;
        if (!vqbVar.K) {
            return BitmapFactory.decodeFile(str, options);
        }
        String str2 = vqbVar.N;
        if (str2 != null) {
            return BitmapFactory.decodeFile(str2, options);
        }
        try {
            return MediaStore.Video.Thumbnails.getThumbnail(n29Var.getContext().getContentResolver(), j, 1, options);
        } catch (Throwable unused) {
            n29Var.invalidate();
            return null;
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        boolean z = false;
        Object obj = this.e;
        Object obj2 = this.d;
        long j = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 4:
                vg2 vg2Var = (vg2) obj3;
                Runnable runnable = (Runnable) obj;
                zk2 zk2Var = ((zk2[]) obj2)[0];
                if (zk2Var != null && zk2Var.b()) {
                    z = true;
                }
                nl5.m1(vg2Var, z, j, runnable);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                ProfileActivity profileActivity = ((j79) obj3).b;
                profileActivity.Q1 = true;
                Bundle m = rw2.m("scrollToTopOnResume", true);
                long j2 = -j;
                m.putLong("chat_id", j2);
                if (profileActivity.getMessagesController().C(m, (yp3) obj2, null, null)) {
                    qx1 qx1Var = new qx1(m);
                    profileActivity.getNotificationCenter().n(profileActivity, 4);
                    profileActivity.getNotificationCenter().k(4, new Object[0]);
                    profileActivity.getMessagesController().k(j2, user, null, qx1Var, true, null, null);
                    profileActivity.presentFragment(qx1Var, true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ oq1(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public /* synthetic */ oq1(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    @Override // b06
    public final void a0() {
    }

    @Override // b06
    public final void L(float f) {
    }

    @Override // b06
    public final void U(boolean z, boolean z2) {
    }
}
