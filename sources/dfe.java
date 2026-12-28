// default package

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.media.MediaDescription;
import android.media.browse.MediaBrowser;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.service.media.MediaBrowserService;
import android.support.v4.media.session.PlaybackStateCompat;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicBrowserService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class dfe {
    public static volatile dfe p;
    public final Context a;
    public final w37 b;
    public int c;
    public long d;
    public boolean e;
    public boolean f;
    public Paint m;
    public RectF n;
    public final ArrayList g = new ArrayList();
    public final xo6 h = new xo6();
    public final xo6 i = new xo6();
    public final xo6 j = new xo6();
    public final xo6 k = new xo6();
    public final xo6 l = new xo6();
    public final ArrayList o = new ArrayList();

    public dfe(Context context) {
        this.a = context;
        int i = b6f.w0;
        this.c = i;
        this.d = nm.e1(gj7.w1(i).c4, "auto_lastSelectedDialog", 0L);
        w37 w37Var = new w37(context, "TelegramMediaSession", (ComponentName) null, (PendingIntent) null);
        this.b = w37Var;
        j37 j37Var = (j37) w37Var.b;
        j37Var.a.setFlags(3);
        w37Var.h0(new eq7(this, (byte) 1), null);
        j37Var.a.setSessionActivity(PendingIntent.getActivity(context, 99, new Intent(context, (Class<?>) LaunchActivity.class), 167772160));
        Bundle bundle = new Bundle();
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_QUEUE", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        j37Var.a.setExtras(bundle);
        w37Var.f0(true);
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        xa7 xa7Var = MediaController.x().y0;
        if (xa7Var != null) {
            r3 = MediaController.x().G() ? 2477828L : 2477830L;
            if (xa7Var.V3()) {
                r3 |= 48;
            }
        }
        w37Var.k0(new PlaybackStateCompat(0, 0L, 0L, 1.0f, r3, 0, null, elapsedRealtime, arrayList, -1L, null));
        f();
        w37Var.o0(fna.J0 ? 1 : 0);
        yv7.e().a(new jx2(this, (byte) 5), yv7.l4);
    }

    public static dfe a(MusicBrowserService musicBrowserService) {
        if (p == null) {
            synchronized (dfe.class) {
                if (p == null) {
                    p = new dfe(musicBrowserService.getApplicationContext());
                }
            }
        }
        return p;
    }

    public static boolean b() {
        int i;
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        if (fna.q.length() <= 0) {
            return false;
        }
        if (fna.v) {
            return true;
        }
        return !(fna.w == 0 || (i = fna.z) == 0 || i + fna.w > elapsedRealtime) || elapsedRealtime + 5 < fna.z;
    }

    public final void c(String str, vl6 vl6Var) {
        long j;
        if (!this.e) {
            this.o.add(new cfe(str, vl6Var));
            if (this.f) {
                return;
            }
            this.f = true;
            int i = this.c;
            xl7 b0 = xl7.b0(i);
            b0.a.b(new wz8(this, b0, i, (byte) 28));
            return;
        }
        if (str != null && str.startsWith("__CHAT_")) {
            try {
                j = Long.parseLong(str.substring(7));
            } catch (Exception e) {
                tg4.g(e, true);
            }
            if (j == 0 && this.j.f(j) == null) {
                e(new pdb(this, vl6Var, str, (byte) 8), j);
                return;
            } else {
                ((MediaBrowserService.Result) vl6Var.b).sendResult(d(str));
            }
        }
        j = 0;
        if (j == 0) {
        }
        ((MediaBrowserService.Result) vl6Var.b).sendResult(d(str));
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0062, code lost:
    
        if ((r0 instanceof org.telegram.tgnet.TLRPC.TL_fileLocationUnavailable) == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0084, code lost:
    
        if ((r0 instanceof org.telegram.tgnet.TLRPC.TL_fileLocationUnavailable) == false) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList d(String str) {
        long j;
        TLRPC.FileLocation fileLocation;
        TLRPC.FileLocation fileLocation2;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        if ("__ROOT__".equals(str)) {
            int i2 = 0;
            while (true) {
                ArrayList arrayList2 = this.g;
                if (i2 >= arrayList2.size()) {
                    break;
                }
                long longValue = ((Long) arrayList2.get(i2)).longValue();
                MediaDescription.Builder mediaId = new MediaDescription.Builder().setMediaId("__CHAT_" + longValue);
                Bitmap bitmap = null;
                if (fj3.D(longValue)) {
                    qzc qzcVar = (qzc) this.h.f(longValue);
                    if (qzcVar != null) {
                        mediaId.setTitle(hx2.m(i, qzcVar.first_name, qzcVar.last_name));
                        TLRPC.UserProfilePhoto userProfilePhoto = qzcVar.photo;
                        if (userProfilePhoto != null) {
                            fileLocation2 = userProfilePhoto.photo_small;
                        }
                    } else {
                        mediaId.setTitle("DELETED USER");
                    }
                    fileLocation2 = null;
                } else {
                    tub tubVar = (tub) this.i.f(-longValue);
                    if (tubVar != null) {
                        mediaId.setTitle(tubVar.title);
                        TLRPC.ChatPhoto chatPhoto = tubVar.photo;
                        if (chatPhoto != null) {
                            fileLocation2 = chatPhoto.photo_small;
                        }
                    } else {
                        mediaId.setTitle("DELETED CHAT");
                    }
                    fileLocation = null;
                    if (fileLocation != null) {
                        og4.I(this.c);
                        File M = og4.M(fileLocation, null, true, true);
                        try {
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inSampleSize = 2;
                            Bitmap decodeFile = BitmapFactory.decodeFile(M.toString(), options);
                            if (decodeFile != null) {
                                Bitmap createBitmap = Bitmap.createBitmap(decodeFile.getWidth(), decodeFile.getHeight(), Bitmap.Config.ARGB_8888);
                                createBitmap.eraseColor(i);
                                Canvas canvas = new Canvas(createBitmap);
                                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                BitmapShader bitmapShader = new BitmapShader(decodeFile, tileMode, tileMode);
                                if (this.m == null) {
                                    this.m = new Paint(1);
                                    this.n = new RectF();
                                }
                                this.m.setShader(bitmapShader);
                                this.n.set(0.0f, 0.0f, decodeFile.getWidth(), decodeFile.getHeight());
                                canvas.drawRoundRect(this.n, decodeFile.getWidth(), decodeFile.getHeight(), this.m);
                                bitmap = createBitmap;
                            }
                        } catch (Throwable th) {
                            tg4.g(th, true);
                        }
                        if (bitmap != null) {
                            mediaId.setIconBitmap(bitmap);
                        }
                    }
                    if (fileLocation != null || bitmap == null) {
                        mediaId.setIconUri(Uri.parse("android.resource://" + this.a.getPackageName() + "/drawable/contact_blue"));
                    }
                    arrayList.add(new MediaBrowser.MediaItem(mediaId.build(), 1));
                    i2++;
                    i = 0;
                }
                fileLocation = fileLocation2;
                if (fileLocation != null) {
                }
                if (fileLocation != null) {
                }
                mediaId.setIconUri(Uri.parse("android.resource://" + this.a.getPackageName() + "/drawable/contact_blue"));
                arrayList.add(new MediaBrowser.MediaItem(mediaId.build(), 1));
                i2++;
                i = 0;
            }
        } else if (str != null && str.startsWith("__CHAT_")) {
            try {
                j = Long.parseLong(str.replace("__CHAT_", ""));
            } catch (Exception e) {
                tg4.g(e, true);
                j = 0;
            }
            ArrayList arrayList3 = (ArrayList) this.j.f(j);
            if (arrayList3 != null) {
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    xa7 xa7Var = (xa7) arrayList3.get(i3);
                    MediaDescription.Builder mediaId2 = new MediaDescription.Builder().setMediaId(j + "_" + i3);
                    mediaId2.setTitle(xa7Var.D1(true));
                    mediaId2.setSubtitle(xa7Var.B1(true));
                    arrayList.add(new MediaBrowser.MediaItem(mediaId2.build(), 2));
                }
            }
        }
        return arrayList;
    }

    public final void e(Runnable runnable, long j) {
        xo6 xo6Var = this.l;
        ArrayList arrayList = (ArrayList) xo6Var.f(j);
        if (arrayList != null) {
            arrayList.add(runnable);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(runnable);
        xo6Var.k(j, arrayList2);
        int i = this.c;
        xl7 b0 = xl7.b0(i);
        b0.a.b(new xd7((Object) this, (Object) b0, j, i, (byte) 19));
    }

    public final void f() {
        int i = fna.O0;
        this.b.m0(i != 1 ? i != 2 ? 0 : 1 : 2);
    }
}
