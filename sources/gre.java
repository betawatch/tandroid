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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gre {
    public static volatile gre p;
    public final Context a;
    public final yy6 b;
    public int c;
    public long d;
    public boolean e;
    public boolean f;
    public Paint m;
    public RectF n;
    public final ArrayList g = new ArrayList();
    public final xj6 h = new xj6();
    public final xj6 i = new xj6();
    public final xj6 j = new xj6();
    public final xj6 k = new xj6();
    public final xj6 l = new xj6();
    public final ArrayList o = new ArrayList();

    public gre(Context context) {
        this.a = context;
        int i = yhf.w0;
        this.c = i;
        this.d = pm.e1(rd7.w1(i).c4, "auto_lastSelectedDialog", 0L);
        yy6 yy6Var = new yy6(context, "TelegramMediaSession", (ComponentName) null, (PendingIntent) null);
        this.b = yy6Var;
        ly6 ly6Var = (ly6) yy6Var.b;
        ly6Var.a.setFlags(3);
        yy6Var.o0(new pk7(this, (byte) 1), null);
        ly6Var.a.setSessionActivity(PendingIntent.getActivity(context, 99, new Intent(context, (Class<?>) LaunchActivity.class), 167772160));
        Bundle bundle = new Bundle();
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_QUEUE", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        ly6Var.a.setExtras(bundle);
        yy6Var.m0(true);
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        n57 n57Var = MediaController.x().y0;
        if (n57Var != null) {
            r3 = MediaController.x().G() ? 2477828L : 2477830L;
            if (n57Var.W3()) {
                r3 |= 48;
            }
        }
        yy6Var.r0(new PlaybackStateCompat(0, 0L, 0L, 1.0f, r3, 0, null, elapsedRealtime, arrayList, -1L, null));
        f();
        yy6Var.u0(yda.J0 ? 1 : 0);
        jq7.e().a(new yu2(this, (byte) 5), jq7.l4);
    }

    public static gre a(MusicBrowserService musicBrowserService) {
        if (p == null) {
            synchronized (gre.class) {
                if (p == null) {
                    p = new gre(musicBrowserService.getApplicationContext());
                }
            }
        }
        return p;
    }

    public static boolean b() {
        int i;
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        if (yda.q.length() <= 0) {
            return false;
        }
        if (yda.v) {
            return true;
        }
        return !(yda.w == 0 || (i = yda.z) == 0 || i + yda.w > elapsedRealtime) || elapsedRealtime + 5 < yda.z;
    }

    public final void c(String str, l36 l36Var) {
        long j;
        if (!this.e) {
            this.o.add(new fre(str, l36Var));
            if (this.f) {
                return;
            }
            this.f = true;
            int i = this.c;
            hg7 c0 = hg7.c0(i);
            c0.a.b(new ft8(this, c0, i, (byte) 26));
            return;
        }
        if (str != null && str.startsWith("__CHAT_")) {
            try {
                j = Long.parseLong(str.substring(7));
            } catch (Exception e) {
                xc4.g(e, true);
            }
            if (j == 0 && this.j.f(j) == null) {
                e(new r2b((Object) this, (Object) l36Var, (Object) str, (byte) 10), j);
                return;
            } else {
                ((MediaBrowserService.Result) l36Var.b).sendResult(d(str));
            }
        }
        j = 0;
        if (j == 0) {
        }
        ((MediaBrowserService.Result) l36Var.b).sendResult(d(str));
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
                if (pth.D(longValue)) {
                    w8d w8dVar = (w8d) this.h.f(longValue);
                    if (w8dVar != null) {
                        mediaId.setTitle(wu2.m(i, w8dVar.first_name, w8dVar.last_name));
                        u9d u9dVar = w8dVar.photo;
                        if (u9dVar != null) {
                            fileLocation2 = u9dVar.photo_small;
                        }
                    } else {
                        mediaId.setTitle("DELETED USER");
                    }
                    fileLocation2 = null;
                } else {
                    jlb jlbVar = (jlb) this.i.f(-longValue);
                    if (jlbVar != null) {
                        mediaId.setTitle(jlbVar.title);
                        cob cobVar = jlbVar.photo;
                        if (cobVar != null) {
                            fileLocation2 = cobVar.photo_small;
                        }
                    } else {
                        mediaId.setTitle("DELETED CHAT");
                    }
                    fileLocation = null;
                    if (fileLocation != null) {
                        sc4.I(this.c);
                        File M = sc4.M(fileLocation, null, true, true);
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
                            xc4.g(th, true);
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
                xc4.g(e, true);
                j = 0;
            }
            ArrayList arrayList3 = (ArrayList) this.j.f(j);
            if (arrayList3 != null) {
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    n57 n57Var = (n57) arrayList3.get(i3);
                    MediaDescription.Builder mediaId2 = new MediaDescription.Builder().setMediaId(j + "_" + i3);
                    mediaId2.setTitle(n57Var.D1(true));
                    mediaId2.setSubtitle(n57Var.B1(true));
                    arrayList.add(new MediaBrowser.MediaItem(mediaId2.build(), 2));
                }
            }
        }
        return arrayList;
    }

    public final void e(Runnable runnable, long j) {
        xj6 xj6Var = this.l;
        ArrayList arrayList = (ArrayList) xj6Var.f(j);
        if (arrayList != null) {
            arrayList.add(runnable);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(runnable);
        xj6Var.k(j, arrayList2);
        int i = this.c;
        hg7 c0 = hg7.c0(i);
        c0.a.b(new o87((Object) this, (Object) c0, j, i, (byte) 19));
    }

    public final void f() {
        int i = yda.O0;
        this.b.t0(i != 1 ? i != 2 ? 0 : 1 : 2);
    }
}
