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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class rsb {
    public static volatile rsb p;
    public final Context a;
    public final j37 b;
    public int c;
    public long d;
    public boolean e;
    public boolean f;
    public Paint m;
    public RectF n;
    public final ArrayList g = new ArrayList();
    public final wn6 h = new wn6();
    public final wn6 i = new wn6();
    public final wn6 j = new wn6();
    public final wn6 k = new wn6();
    public final wn6 l = new wn6();
    public final ArrayList o = new ArrayList();

    public rsb(Context context) {
        this.a = context;
        int i = njc.t0;
        this.c = i;
        this.d = bm.d1(xi7.s1(i).Z3, "auto_lastSelectedDialog", 0L);
        j37 j37Var = new j37(context, "TelegramMediaSession", (ComponentName) null, (PendingIntent) null);
        this.b = j37Var;
        w27 w27Var = (w27) j37Var.b;
        w27Var.a.setFlags(3);
        j37Var.q0(new qsb(this), null);
        w27Var.a.setSessionActivity(PendingIntent.getActivity(context, 99, new Intent(context, (Class<?>) LaunchActivity.class), 167772160));
        Bundle bundle = new Bundle();
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_QUEUE", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        w27Var.a.setExtras(bundle);
        j37Var.o0(true);
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        pa7 pa7Var = MediaController.z().v0;
        if (pa7Var != null) {
            r3 = MediaController.z().G() ? 2477828L : 2477830L;
            if (pa7Var.J3()) {
                r3 |= 48;
            }
        }
        j37Var.t0(new PlaybackStateCompat(0, 0L, 0L, 1.0f, r3, 0, null, elapsedRealtime, arrayList, -1L, null));
        f();
        j37Var.w0(bna.I0 ? 1 : 0);
        dv7.e().a(new ux2(this, (byte) 4), dv7.h4);
    }

    public static rsb a(MusicBrowserService musicBrowserService) {
        if (p == null) {
            synchronized (rsb.class) {
                if (p == null) {
                    p = new rsb(musicBrowserService.getApplicationContext());
                }
            }
        }
        return p;
    }

    public static boolean b() {
        int i;
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        if (bna.r.length() <= 0) {
            return false;
        }
        if (bna.w) {
            return true;
        }
        return !(bna.x == 0 || (i = bna.A) == 0 || i + bna.x > elapsedRealtime) || elapsedRealtime + 5 < bna.A;
    }

    public final void c(String str, dp6 dp6Var) {
        long j;
        byte b = 26;
        if (!this.e) {
            this.o.add(new osb(str, dp6Var));
            if (this.f) {
                return;
            }
            this.f = true;
            int i = this.c;
            ml7 a0 = ml7.a0(i);
            a0.a.b(new qz8(this, a0, i, (byte) 26));
            return;
        }
        if (str != null && str.startsWith("__CHAT_")) {
            try {
                j = Long.parseLong(str.substring(7));
            } catch (Exception e) {
                mf4.g(e, true);
            }
            if (j == 0 && this.j.f(j) == null) {
                e(new n0b(this, dp6Var, str, b), j);
                return;
            } else {
                ((MediaBrowserService.Result) dp6Var.b).sendResult(d(str));
            }
        }
        j = 0;
        if (j == 0) {
        }
        ((MediaBrowserService.Result) dp6Var.b).sendResult(d(str));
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
                if (gi3.D(longValue)) {
                    TLRPC.User user = (TLRPC.User) this.h.f(longValue);
                    if (user != null) {
                        mediaId.setTitle(sx2.m(i, user.first_name, user.last_name));
                        TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                        if (userProfilePhoto != null) {
                            fileLocation2 = userProfilePhoto.photo_small;
                        }
                    } else {
                        mediaId.setTitle("DELETED USER");
                    }
                    fileLocation2 = null;
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) this.i.f(-longValue);
                    if (chat != null) {
                        mediaId.setTitle(chat.title);
                        TLRPC.ChatPhoto chatPhoto = chat.photo;
                        if (chatPhoto != null) {
                            fileLocation2 = chatPhoto.photo_small;
                        }
                    } else {
                        mediaId.setTitle("DELETED CHAT");
                    }
                    fileLocation = null;
                    if (fileLocation != null) {
                        hf4.H(this.c);
                        File L = hf4.L(fileLocation, null, true, true);
                        try {
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inSampleSize = 2;
                            Bitmap decodeFile = BitmapFactory.decodeFile(L.toString(), options);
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
                            mf4.g(th, true);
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
                mf4.g(e, true);
                j = 0;
            }
            ArrayList arrayList3 = (ArrayList) this.j.f(j);
            if (arrayList3 != null) {
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    pa7 pa7Var = (pa7) arrayList3.get(i3);
                    MediaDescription.Builder mediaId2 = new MediaDescription.Builder().setMediaId(j + "_" + i3);
                    mediaId2.setTitle(pa7Var.z1(true));
                    mediaId2.setSubtitle(pa7Var.x1(true));
                    arrayList.add(new MediaBrowser.MediaItem(mediaId2.build(), 2));
                }
            }
        }
        return arrayList;
    }

    public final void e(Runnable runnable, long j) {
        wn6 wn6Var = this.l;
        ArrayList arrayList = (ArrayList) wn6Var.f(j);
        if (arrayList != null) {
            arrayList.add(runnable);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(runnable);
        wn6Var.k(j, arrayList2);
        int i = this.c;
        ml7 a0 = ml7.a0(i);
        a0.a.b(new sd7((Object) this, (Object) a0, j, i, (byte) 19));
    }

    public final void f() {
        int i = bna.N0;
        this.b.v0(i != 1 ? i != 2 ? 0 : 1 : 2);
    }
}
