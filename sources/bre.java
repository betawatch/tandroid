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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class bre {
    public static volatile bre p;
    public final Context a;
    public final f17 b;
    public int c;
    public long d;
    public boolean e;
    public boolean f;
    public Paint m;
    public RectF n;
    public final ArrayList g = new ArrayList();
    public final bm6 h = new bm6();
    public final bm6 i = new bm6();
    public final bm6 j = new bm6();
    public final bm6 k = new bm6();
    public final bm6 l = new bm6();
    public final ArrayList o = new ArrayList();

    public bre(Context context) {
        this.a = context;
        int i = zhf.w0;
        this.c = i;
        this.d = pm.e1(gg7.w1(i).c4, "auto_lastSelectedDialog", 0L);
        f17 f17Var = new f17(context, "TelegramMediaSession", (ComponentName) null, (PendingIntent) null);
        this.b = f17Var;
        s07 s07Var = (s07) f17Var.b;
        s07Var.a.setFlags(3);
        f17Var.m0(new en7(this, (byte) 1), null);
        s07Var.a.setSessionActivity(PendingIntent.getActivity(context, 99, new Intent(context, (Class<?>) LaunchActivity.class), 167772160));
        Bundle bundle = new Bundle();
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_QUEUE", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        s07Var.a.setExtras(bundle);
        f17Var.k0(true);
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        z77 z77Var = MediaController.x().y0;
        if (z77Var != null) {
            r3 = MediaController.x().G() ? 2477828L : 2477830L;
            if (z77Var.W3()) {
                r3 |= 48;
            }
        }
        f17Var.r0(new PlaybackStateCompat(0, 0L, 0L, 1.0f, r3, 0, null, elapsedRealtime, arrayList, -1L, null));
        f();
        f17Var.v0(oia.J0 ? 1 : 0);
        ws7.e().a(new wv2(this, (byte) 5), ws7.l4);
    }

    public static bre a(MusicBrowserService musicBrowserService) {
        if (p == null) {
            synchronized (bre.class) {
                if (p == null) {
                    p = new bre(musicBrowserService.getApplicationContext());
                }
            }
        }
        return p;
    }

    public static boolean b() {
        int i;
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        if (oia.q.length() <= 0) {
            return false;
        }
        if (oia.v) {
            return true;
        }
        return !(oia.w == 0 || (i = oia.z) == 0 || i + oia.w > elapsedRealtime) || elapsedRealtime + 5 < oia.z;
    }

    public final void c(String str, q56 q56Var) {
        long j;
        if (!this.e) {
            this.o.add(new are(str, q56Var));
            if (this.f) {
                return;
            }
            this.f = true;
            int i = this.c;
            wi7 c0 = wi7.c0(i);
            c0.a.b(new lw8(this, c0, i, (byte) 26));
            return;
        }
        if (str != null && str.startsWith("__CHAT_")) {
            try {
                j = Long.parseLong(str.substring(7));
            } catch (Exception e) {
                qe4.g(e, true);
            }
            if (j == 0 && this.j.f(j) == null) {
                e(new w7b((Object) this, (Object) q56Var, (Object) str, (byte) 10), j);
                return;
            } else {
                ((MediaBrowserService.Result) q56Var.b).sendResult(d(str));
            }
        }
        j = 0;
        if (j == 0) {
        }
        ((MediaBrowserService.Result) q56Var.b).sendResult(d(str));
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
                if (nth.D(longValue)) {
                    s8d s8dVar = (s8d) this.h.f(longValue);
                    if (s8dVar != null) {
                        mediaId.setTitle(uv2.m(i, s8dVar.first_name, s8dVar.last_name));
                        q9d q9dVar = s8dVar.photo;
                        if (q9dVar != null) {
                            fileLocation2 = q9dVar.photo_small;
                        }
                    } else {
                        mediaId.setTitle("DELETED USER");
                    }
                    fileLocation2 = null;
                } else {
                    iqb iqbVar = (iqb) this.i.f(-longValue);
                    if (iqbVar != null) {
                        mediaId.setTitle(iqbVar.title);
                        wsb wsbVar = iqbVar.photo;
                        if (wsbVar != null) {
                            fileLocation2 = wsbVar.photo_small;
                        }
                    } else {
                        mediaId.setTitle("DELETED CHAT");
                    }
                    fileLocation = null;
                    if (fileLocation != null) {
                        le4.I(this.c);
                        File M = le4.M(fileLocation, null, true, true);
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
                            qe4.g(th, true);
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
                qe4.g(e, true);
                j = 0;
            }
            ArrayList arrayList3 = (ArrayList) this.j.f(j);
            if (arrayList3 != null) {
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    z77 z77Var = (z77) arrayList3.get(i3);
                    MediaDescription.Builder mediaId2 = new MediaDescription.Builder().setMediaId(j + "_" + i3);
                    mediaId2.setTitle(z77Var.D1(true));
                    mediaId2.setSubtitle(z77Var.B1(true));
                    arrayList.add(new MediaBrowser.MediaItem(mediaId2.build(), 2));
                }
            }
        }
        return arrayList;
    }

    public final void e(Runnable runnable, long j) {
        bm6 bm6Var = this.l;
        ArrayList arrayList = (ArrayList) bm6Var.f(j);
        if (arrayList != null) {
            arrayList.add(runnable);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(runnable);
        bm6Var.k(j, arrayList2);
        int i = this.c;
        wi7 c0 = wi7.c0(i);
        c0.a.b(new bb7((Object) this, (Object) c0, j, i, (byte) 19));
    }

    public final void f() {
        int i = oia.O0;
        this.b.u0(i != 1 ? i != 2 ? 0 : 1 : 2);
    }
}
