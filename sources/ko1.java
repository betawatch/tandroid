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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ko1 implements oj, bg3, bdc, md, sr5, udb, pz4, omb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ko1(Object obj, long j, e eVar, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = eVar;
        this.e = obj2;
    }

    @Override // sr5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        bw1 bw1Var = (bw1) this.c;
        TLRPC.FileLocation[] fileLocationArr = (TLRPC.FileLocation[]) this.d;
        TLRPC.FileLocation[] fileLocationArr2 = (TLRPC.FileLocation[]) this.e;
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            fileLocationArr[0] = photoSize2.location;
            fileLocationArr2[0] = photoSize.location;
            return;
        }
        TLRPC.TL_photos_uploadProfilePhoto tL_photos_uploadProfilePhoto = new TLRPC.TL_photos_uploadProfilePhoto();
        if (inputFile != null) {
            tL_photos_uploadProfilePhoto.file = inputFile;
            tL_photos_uploadProfilePhoto.flags |= 1;
        }
        if (inputFile2 != null) {
            tL_photos_uploadProfilePhoto.video = inputFile2;
            int i = tL_photos_uploadProfilePhoto.flags;
            tL_photos_uploadProfilePhoto.video_start_ts = d;
            tL_photos_uploadProfilePhoto.flags = i | 6;
        }
        if (videoSize != null) {
            tL_photos_uploadProfilePhoto.video_emoji_markup = videoSize;
            tL_photos_uploadProfilePhoto.flags |= 16;
        }
        bw1Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new mt2(bw1Var, fileLocationArr, str, fileLocationArr2, this.b));
    }

    @Override // bg3
    public final ScheduledFuture a(final uu2 uu2Var) {
        byte b = this.a;
        Object obj = this.e;
        long j = this.b;
        Object obj2 = this.d;
        final ag3 ag3Var = (ag3) this.c;
        switch (b) {
            case 1:
                return ag3Var.b.schedule(new yf3(ag3Var, (Runnable) obj2, uu2Var, (byte) 1), j, (TimeUnit) obj);
            default:
                final Callable callable = (Callable) obj2;
                return ag3Var.b.schedule(new Callable() { // from class: zf3
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return ag3.this.a.submit(new yw2(callable, uu2Var, (byte) 29));
                    }
                }, j, (TimeUnit) obj);
        }
    }

    @Override // pz4
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        q0b q0bVar = (q0b) this.c;
        qz4 qz4Var = (qz4) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        q0bVar.getClass();
        if (qz4Var.B1) {
            return;
        }
        q0bVar.Y0(tL_starGiftUnique, this.b, tL_textWithEntities, z, qz4Var);
    }

    @Override // sr5
    public final boolean d() {
        return true;
    }

    @Override // bdc
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        e eVar = (e) this.c;
        TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
        ot0 ot0Var = (ot0) this.e;
        int currentAccount = eVar.getCurrentAccount();
        boolean[] zArr = j55.a;
        if (zArr[currentAccount]) {
            return;
        }
        zArr[currentAccount] = true;
        j55.b(eVar, this.b, tL_inputCheckPasswordSRP, twoStepVerificationActivity, ot0Var, null);
    }

    @Override // sr5
    public final ii8 getCloseIntoObject() {
        return null;
    }

    @Override // sr5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // udb
    public final Bitmap h(BitmapFactory.Options options) {
        tr8 tr8Var = (tr8) this.c;
        wdb wdbVar = (wdb) this.d;
        long j = this.b;
        String str = (String) this.e;
        if (!wdbVar.K) {
            return BitmapFactory.decodeFile(str, options);
        }
        String str2 = wdbVar.N;
        if (str2 != null) {
            return BitmapFactory.decodeFile(str2, options);
        }
        try {
            return MediaStore.Video.Thumbnails.getThumbnail(tr8Var.getContext().getContentResolver(), j, 1, options);
        } catch (Throwable unused) {
            tr8Var.invalidate();
            return null;
        }
    }

    @Override // omb
    public final Object m() {
        ya0 ya0Var = (ya0) this.c;
        Iterable iterable = (Iterable) this.d;
        qb0 qb0Var = (qb0) this.e;
        nx9 nx9Var = (nx9) ya0Var.c;
        nx9Var.getClass();
        if (iterable.iterator().hasNext()) {
            String concat = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ".concat(nx9.g(iterable));
            SQLiteDatabase a = nx9Var.a();
            a.beginTransaction();
            try {
                a.compileStatement(concat).execute();
                Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                while (rawQuery.moveToNext()) {
                    try {
                        nx9Var.e(rawQuery.getInt(0), di6.f, rawQuery.getString(1));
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
        nx9Var.c(new h12(((el2) ya0Var.g).e() + this.b, qb0Var));
        return null;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        boolean z = false;
        Object obj = this.e;
        Object obj2 = this.d;
        long j = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 4:
                le2 le2Var = (le2) obj3;
                Runnable runnable = (Runnable) obj;
                ii2 ii2Var = ((ii2[]) obj2)[0];
                if (ii2Var != null && ii2Var.b()) {
                    z = true;
                }
                ed5.l1(le2Var, z, j, runnable);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                ProfileActivity profileActivity = ((mw8) obj3).b;
                profileActivity.N1 = true;
                Bundle l = wt2.l("scrollToTopOnResume", true);
                long j2 = -j;
                l.putLong("chat_id", j2);
                if (profileActivity.getMessagesController().C(l, (rl3) obj2, null, null)) {
                    bw1 bw1Var = new bw1(l);
                    profileActivity.getNotificationCenter().n(profileActivity, 4);
                    profileActivity.getNotificationCenter().k(4, new Object[0]);
                    profileActivity.getMessagesController().k(j2, user, null, bw1Var, true, null, null);
                    profileActivity.presentFragment(bw1Var, true);
                    break;
                }
                break;
        }
    }

    @Override // sr5
    public final boolean x() {
        return false;
    }

    @Override // oj
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ((bw1) obj3).R8((ArrayList) obj2, this.b, (wz9) obj, z, i);
                break;
            default:
                gr7 gr7Var = (gr7) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                wz9 wz9Var = (wz9) obj;
                if (z) {
                    dda B = dda.B(gr7Var.a.getCurrentAccount());
                    long j = this.b;
                    B.p0(arrayList, j, false, false, true, i, 0, null, -1, 0L, 0L, null);
                    ol.e3(new er7(gr7Var, j, (byte) 2), 400L);
                    wz9Var.dismiss();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ko1(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public /* synthetic */ ko1(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    @Override // sr5
    public final void J(float f) {
    }

    @Override // sr5
    public final void U() {
    }

    @Override // sr5
    public final void P(boolean z, boolean z2) {
    }
}
