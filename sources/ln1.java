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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ln1 implements hj, oe3, zac, fd, bq5, xbb, yx4, pkb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ln1(Object obj, long j, e eVar, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = eVar;
        this.e = obj2;
    }

    @Override // bq5
    public final void T(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        cv1 cv1Var = (cv1) this.c;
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
        cv1Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new bs2(cv1Var, fileLocationArr, str, fileLocationArr2, this.b));
    }

    @Override // oe3
    public final ScheduledFuture a(final pdd pddVar) {
        byte b = this.a;
        Object obj = this.e;
        long j = this.b;
        Object obj2 = this.d;
        final ne3 ne3Var = (ne3) this.c;
        switch (b) {
            case 1:
                return ne3Var.b.schedule(new le3(ne3Var, (Runnable) obj2, pddVar, (byte) 1), j, (TimeUnit) obj);
            default:
                final Callable callable = (Callable) obj2;
                return ne3Var.b.schedule(new Callable() { // from class: me3
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return ne3.this.a.submit(new ie3(callable, pddVar, (byte) 0));
                    }
                }, j, (TimeUnit) obj);
        }
    }

    @Override // yx4
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        sya syaVar = (sya) this.c;
        zx4 zx4Var = (zx4) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        syaVar.getClass();
        if (zx4Var.F1) {
            return;
        }
        syaVar.e1(tL_starGiftUnique, this.b, tL_textWithEntities, z, zx4Var);
    }

    @Override // bq5
    public final boolean f() {
        return true;
    }

    @Override // zac
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        e eVar = (e) this.c;
        TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
        qs0 qs0Var = (qs0) this.e;
        int currentAccount = eVar.getCurrentAccount();
        boolean[] zArr = r35.a;
        if (zArr[currentAccount]) {
            return;
        }
        zArr[currentAccount] = true;
        r35.b(eVar, this.b, tL_inputCheckPasswordSRP, twoStepVerificationActivity, qs0Var, null);
    }

    @Override // bq5
    public final ng8 getCloseIntoObject() {
        return null;
    }

    @Override // bq5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // xbb
    public final Bitmap h(BitmapFactory.Options options) {
        zp8 zp8Var = (zp8) this.c;
        zbb zbbVar = (zbb) this.d;
        long j = this.b;
        String str = (String) this.e;
        if (!zbbVar.K) {
            return BitmapFactory.decodeFile(str, options);
        }
        String str2 = zbbVar.N;
        if (str2 != null) {
            return BitmapFactory.decodeFile(str2, options);
        }
        try {
            return MediaStore.Video.Thumbnails.getThumbnail(zp8Var.getContext().getContentResolver(), j, 1, options);
        } catch (Throwable unused) {
            zp8Var.invalidate();
            return null;
        }
    }

    @Override // pkb
    public final Object n() {
        ba0 ba0Var = (ba0) this.c;
        Iterable iterable = (Iterable) this.d;
        ta0 ta0Var = (ta0) this.e;
        uv9 uv9Var = (uv9) ba0Var.c;
        uv9Var.getClass();
        if (iterable.iterator().hasNext()) {
            String concat = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ".concat(uv9.g(iterable));
            SQLiteDatabase a = uv9Var.a();
            a.beginTransaction();
            try {
                a.compileStatement(concat).execute();
                Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                while (rawQuery.moveToNext()) {
                    try {
                        uv9Var.e(rawQuery.getInt(0), lg6.f, rawQuery.getString(1));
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
        uv9Var.c(new l02(((yj2) ba0Var.g).e() + this.b, ta0Var));
        return null;
    }

    @Override // fd
    public final void u(id idVar, int i) {
        byte b = this.a;
        boolean z = false;
        Object obj = this.e;
        Object obj2 = this.d;
        long j = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 4:
                ed2 ed2Var = (ed2) obj3;
                Runnable runnable = (Runnable) obj;
                ch2 ch2Var = ((ch2[]) obj2)[0];
                if (ch2Var != null && ch2Var.b()) {
                    z = true;
                }
                lb5.r1(ed2Var, z, j, runnable);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                ProfileActivity profileActivity = ((ru8) obj3).b;
                profileActivity.N1 = true;
                Bundle l = ls2.l("scrollToTopOnResume", true);
                long j2 = -j;
                l.putLong("chat_id", j2);
                if (profileActivity.getMessagesController().C(l, (gk3) obj2, null, null)) {
                    cv1 cv1Var = new cv1(l);
                    profileActivity.getNotificationCenter().n(profileActivity, 4);
                    profileActivity.getNotificationCenter().k(4, new Object[0]);
                    profileActivity.getMessagesController().k(j2, user, null, cv1Var, true, null, null);
                    profileActivity.presentFragment(cv1Var, true);
                    break;
                }
                break;
        }
    }

    @Override // bq5
    public final boolean w() {
        return false;
    }

    @Override // hj
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ((cv1) obj3).Q8((ArrayList) obj2, this.b, (dy9) obj, z, i);
                break;
            default:
                np7 np7Var = (np7) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                dy9 dy9Var = (dy9) obj;
                if (z) {
                    kba B = kba.B(np7Var.a.getCurrentAccount());
                    long j = this.b;
                    B.p0(arrayList, j, false, false, true, i, 0, null, -1, 0L, 0L, null);
                    hl.e3(new lp7(np7Var, j, (byte) 2), 400L);
                    dy9Var.dismiss();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ln1(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public /* synthetic */ ln1(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    @Override // bq5
    public final void G(float f) {
    }

    @Override // bq5
    public final void S() {
    }

    @Override // bq5
    public final void N(boolean z, boolean z2) {
    }
}
