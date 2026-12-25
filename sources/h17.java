// default package

import android.app.DownloadManager;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.SystemClock;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class h17 implements r28 {
    public final k5 a;
    public final ef b;
    public final ArrayList c;
    public float e;
    public boolean f;
    public boolean h;
    public int n;
    public CountDownLatch r;
    public final js7 s;
    public final boolean w;
    public final HashMap d = new HashMap();
    public final AtomicBoolean x = new AtomicBoolean();

    public h17(Context context, k5 k5Var, ArrayList arrayList, js7 js7Var) {
        this.a = k5Var;
        this.c = arrayList;
        this.s = js7Var;
        this.w = ((qh7) arrayList.get(0)).U3();
        v28.f(k5Var.a).a(this, v28.a2);
        int i = k5Var.a;
        v28.f(i).a(this, v28.Z1);
        v28.f(i).a(this, v28.b2);
        ef efVar = new ef(2, PhotoViewer.r0().W0() ? new ab3() : null, context);
        this.b = efVar;
        efVar.n(uo6.M0(2131748418, null));
        efVar.setCancelable(true);
        efVar.L = true;
        efVar.setOnCancelListener(new yu0(this, (byte) 14));
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0183 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[Catch: all -> 0x018c, SYNTHETIC, TRY_LEAVE, TryCatch #4 {all -> 0x018c, blocks: (B:58:0x018b, B:57:0x0188, B:95:0x014d, B:114:0x0159, B:53:0x0183), top: B:6:0x0015, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(File file, File file2, String str) {
        File file3;
        boolean z;
        boolean z2;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        Throwable th;
        FileChannel channel;
        Throwable th2;
        String str2;
        if (cn.K1(Uri.fromFile(file), 0)) {
            return;
        }
        boolean z3 = true;
        try {
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    try {
                        channel = fileInputStream.getChannel();
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        try {
                            fileInputStream2.close();
                            throw th;
                        } catch (Throwable th4) {
                            th.addSuppressed(th4);
                            throw th;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    file3 = file2;
                    z = true;
                    fileInputStream2 = fileInputStream;
                    th = th;
                    fileInputStream2.close();
                    throw th;
                }
            } catch (Exception e) {
                e = e;
                z2 = z;
                rk4.g(e, z2);
                file3.delete();
                return;
            }
        } catch (Exception e2) {
            e = e2;
            file3 = file2;
            z = true;
            z2 = z;
            rk4.g(e, z2);
            file3.delete();
            return;
        }
        try {
            file3 = file2;
            try {
                try {
                    FileChannel channel2 = new FileOutputStream(file3).getChannel();
                    try {
                        long size = channel.size();
                        try {
                            if (cn.K1(null, ((Integer) FileDescriptor.class.getDeclaredMethod("getInt$", null).invoke(fileInputStream.getFD(), null)).intValue())) {
                                if (this.b != null) {
                                    cn.g3(new g17(this, (byte) 4));
                                }
                                if (channel2 != null) {
                                    try {
                                        channel2.close();
                                    } catch (Throwable th6) {
                                        th2 = th6;
                                        z = true;
                                        fileInputStream2 = fileInputStream;
                                        if (channel == null) {
                                        }
                                    }
                                }
                                try {
                                    channel.close();
                                    try {
                                        fileInputStream.close();
                                        return;
                                    } catch (Exception e3) {
                                        e = e3;
                                        z2 = true;
                                        rk4.g(e, z2);
                                        file3.delete();
                                        return;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    z = true;
                                    fileInputStream2 = fileInputStream;
                                    fileInputStream2.close();
                                    throw th;
                                }
                            }
                        } catch (Throwable th8) {
                            rk4.g(th8, true);
                        }
                        long j = 0;
                        long j2 = 0;
                        while (j < size && !this.f) {
                            z = z3;
                            fileInputStream2 = fileInputStream;
                            try {
                                channel2.transferFrom(channel, j, Math.min(4096L, size - j));
                                long j3 = 4096 + j;
                                if (j3 >= size || j2 <= SystemClock.elapsedRealtime() - 500) {
                                    long elapsedRealtime = SystemClock.elapsedRealtime();
                                    cn.g3(new f17(this, (int) ((((100.0f / this.c.size()) * j) / size) + this.e), (byte) 2));
                                    j2 = elapsedRealtime;
                                }
                                j = j3;
                                z3 = z;
                                fileInputStream = fileInputStream2;
                            } catch (Throwable th9) {
                                th = th9;
                                Throwable th10 = th;
                                if (channel2 == null) {
                                    throw th10;
                                }
                                try {
                                    channel2.close();
                                    throw th10;
                                } catch (Throwable th11) {
                                    th10.addSuppressed(th11);
                                    throw th10;
                                }
                            }
                        }
                        z = z3;
                        fileInputStream2 = fileInputStream;
                        if (this.f) {
                            if (channel2 != null) {
                                channel2.close();
                            }
                            channel.close();
                            fileInputStream2.close();
                            file3.delete();
                            return;
                        }
                        if (this.w) {
                            cn.d(file3);
                        } else {
                            DownloadManager downloadManager = (DownloadManager) a.b.getSystemService("download");
                            if (TextUtils.isEmpty(str)) {
                                MimeTypeMap singleton = MimeTypeMap.getSingleton();
                                String name = file3.getName();
                                int lastIndexOf = name.lastIndexOf(46);
                                if (lastIndexOf != -1) {
                                    String mimeTypeFromExtension = singleton.getMimeTypeFromExtension(name.substring(lastIndexOf + 1).toLowerCase());
                                    if (TextUtils.isEmpty(mimeTypeFromExtension)) {
                                        mimeTypeFromExtension = "text/plain";
                                    }
                                    str2 = mimeTypeFromExtension;
                                } else {
                                    str2 = "text/plain";
                                }
                            } else {
                                str2 = str;
                            }
                            downloadManager.addCompletedDownload(file3.getName(), file3.getName(), false, str2, file3.getAbsolutePath(), file3.length(), true);
                        }
                        float size2 = (100.0f / this.c.size()) + this.e;
                        this.e = size2;
                        cn.g3(new f17(this, (int) size2, (byte) 3));
                        if (channel2 != null) {
                            channel2.close();
                        }
                        channel.close();
                        fileInputStream2.close();
                    } catch (Throwable th12) {
                        th = th12;
                        z = true;
                        fileInputStream2 = fileInputStream;
                    }
                } catch (Throwable th13) {
                    th = th13;
                    th2 = th;
                    if (channel == null) {
                        throw th2;
                    }
                    try {
                        channel.close();
                        throw th2;
                    } catch (Throwable th14) {
                        th2.addSuppressed(th14);
                        throw th2;
                    }
                }
            } catch (Throwable th15) {
                th = th15;
                z = true;
                fileInputStream2 = fileInputStream;
                th2 = th;
                if (channel == null) {
                }
            }
        } catch (Throwable th16) {
            th = th16;
            file3 = file2;
        }
    }

    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v5 */
    public final boolean b(qh7 qh7Var) {
        TLRPC.MessageMedia r1;
        TLRPC.Photo photo;
        TLRPC.PhotoSize y;
        boolean z = false;
        if (!qh7Var.P3() || (r1 = qh7.r1(qh7Var.k)) == null || (photo = r1.photo) == null || r1.document == null || (y = mk4.y(photo.sizes, cn.b1(true), false, null, true)) == null) {
            return false;
        }
        mk4.I(this.a.a);
        File M = mk4.M(y, null, false, true);
        File M2 = mk4.M(r1.document, null, false, true);
        ?? r2 = (M == null || !M.exists()) ? 1 : 0;
        ?? r6 = (M2 == null || !M2.exists()) ? 1 : 0;
        int i = r2 + r6;
        if (i > 0) {
            this.r = new CountDownLatch(i);
            cn.g3(new z37(this, (boolean) r2, y, qh7Var, r1.photo, (boolean) r6, r1.document));
            this.r.await();
        }
        if (!this.f) {
            if (M == null || !M.exists()) {
                M = mk4.M(y, null, true, true);
            }
            if (M2 == null || !M2.exists()) {
                M2 = mk4.M(r1.document, null, true, true);
            }
            if (M != null && M.exists() && M2 != null && M2.exists()) {
                String F = mk4.F(M);
                if (TextUtils.isEmpty(F)) {
                    F = "jpg";
                }
                String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(F.toLowerCase());
                if (TextUtils.isEmpty(mimeTypeFromExtension)) {
                    mimeTypeFromExtension = "image/jpeg";
                }
                String q0 = cn.q0(0, F);
                if (Build.VERSION.SDK_INT >= 29) {
                    ContentValues contentValues = new ContentValues();
                    Uri contentUri = MediaStore.Downloads.getContentUri("external_primary");
                    contentValues.put("relative_path", new File(Environment.DIRECTORY_DOWNLOADS, "Telegram") + File.separator);
                    contentValues.put("_display_name", q0);
                    contentValues.put("mime_type", mimeTypeFromExtension);
                    Uri insert = a.b.getContentResolver().insert(contentUri, contentValues);
                    if (insert != null) {
                        OutputStream openOutputStream = a.b.getContentResolver().openOutputStream(insert);
                        if (openOutputStream != null) {
                            try {
                                MediaController.G0(M, M2, openOutputStream, null);
                                z = !this.f;
                                openOutputStream.close();
                            } finally {
                            }
                        }
                        if (z) {
                            this.n++;
                        } else {
                            try {
                                a.b.getContentResolver().delete(insert, null, null);
                            } catch (Exception unused) {
                            }
                        }
                    }
                } else {
                    File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "Telegram");
                    file.mkdirs();
                    File file2 = new File(file, q0);
                    if (!file2.exists()) {
                        file2.createNewFile();
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        MediaController.G0(M, M2, fileOutputStream, null);
                        fileOutputStream.close();
                        if (this.f) {
                            file2.delete();
                        } else {
                            ((DownloadManager) a.b.getSystemService("download")).addCompletedDownload(file2.getName(), file2.getName(), false, mimeTypeFromExtension, file2.getAbsolutePath(), file2.length(), true);
                            this.n++;
                        }
                    } finally {
                    }
                }
                float size = (100.0f / this.c.size()) + this.e;
                this.e = size;
                cn.g3(new f17(this, (int) size, (byte) 4));
                return true;
            }
        }
        return true;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v28.a2;
        HashMap hashMap = this.d;
        if (i == i3 || i == v28.b2) {
            if (hashMap.remove((String) objArr[0]) != null) {
                this.r.countDown();
            }
        } else if (i == v28.Z1 && hashMap.containsKey((String) objArr[0])) {
            cn.g3(new f17(this, (int) y50.B(((Long) objArr[1]).longValue() / ((Long) objArr[2]).longValue(), this.c.size(), 100.0f, this.e), (byte) 0));
        }
    }
}
