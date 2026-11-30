package org.telegram.messenger;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.bluetooth.BluetoothAdapter;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.PowerManager;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Pair;
import android.util.Property;
import android.util.SparseArray;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.MimeTypeMap;
import android.widget.FrameLayout;
import android.widget.ImageView;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Set;
import java.util.Timer;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class MediaController implements AudioManager.OnAudioFocusChangeListener, ap7, SensorEventListener {
    public static final String[] W1;
    public static final String[] X1;
    public static final ConcurrentHashMap Y1;
    public static Runnable Z1;
    public static hp6 a2;
    public static hp6 b2;
    public static ArrayList c2;
    public static ArrayList d2;
    public static rt e2;
    public static boolean f2;
    public static volatile MediaController g2;
    public static long h2;
    public static final Object i2;
    public static boolean j2;
    public static boolean k2;
    public static int l2;
    public static boolean m2;
    public boolean B0;
    public boolean C0;
    public byte C1;
    public sp6 D0;
    public boolean D1;
    public byte E;
    public g00 E0;
    public int E1;
    public int F;
    public bic F0;
    public boolean F1;
    public int G;
    public boolean G0;
    public u20 G1;
    public long H;
    public TextureView H0;
    public lo6 H1;
    public sq9 I0;
    public boolean I1;
    public boolean J;
    public ImageView J0;
    public boolean J1;
    public boolean K;
    public LaunchActivity K0;
    public boolean K1;
    public ViewGroup L0;
    public m20 L1;
    public boolean M;
    public ix M0;
    public jo6 M1;
    public boolean N;
    public boolean N0;
    public final dp3 N1;
    public boolean O;
    public FrameLayout O0;
    public final dp3 O1;
    public boolean P;
    public float P0;
    public boolean Q;
    public boolean Q0;
    public float Q1;
    public float R;
    public xd7 R0;
    public ValueAnimator R1;
    public sv T1;
    public boolean U1;
    public byte V;
    public int V0;
    public up6 V1;
    public boolean W;
    public boolean W0;
    public boolean X;
    public boolean Y0;
    public boolean Z;
    public long Z0;
    public final zz a;
    public int a1;
    public wp6 b0;
    public long b1;
    public SensorManager c;
    public PowerManager.WakeLock d;
    public Sensor e;
    public boolean e0;
    public boolean e1;
    public Sensor f;
    public ArrayList f0;
    public AudioRecord f1;
    public SparseArray g0;
    public TLRPC.TL_document g1;
    public Sensor h;
    public int i1;
    public File j1;
    public File k1;
    public long l1;
    public boolean m0;
    public int m1;
    public Sensor n;
    public int n0;
    public long n1;
    public String o0;
    public long o1;
    public long p0;
    public long p1;
    public i87 q1;
    public boolean r;
    public y57 r1;
    public cv1 s;
    public y57 s1;
    public TL_stories.StoryItem t1;
    public float u0;
    public n7a u1;
    public y57 v0;
    public boolean w;
    public y57 w0;
    public long w1;
    public long x;
    public pp6 x0;
    public int y;
    public boolean y0;
    public final ByteBuffer z1;
    public final Object b = new Object();
    public long I = 0;
    public float L = -100.0f;
    public final float[] S = new float[3];
    public final float[] T = new float[3];
    public final float[] U = new float[3];
    public byte Y = 0;
    public final ArrayList a0 = new ArrayList();
    public final ArrayList c0 = new ArrayList();
    public final HashMap d0 = new HashMap();
    public boolean h0 = false;
    public boolean i0 = false;
    public bic j0 = null;
    public bic k0 = null;
    public int l0 = 0;
    public float q0 = 1.0f;
    public float r0 = 1.0f;
    public float s0 = 1.0f;
    public float t0 = 1.0f;
    public Timer z0 = null;
    public final Object A0 = new Object();
    public final ArrayList S0 = new ArrayList();
    public final HashMap T0 = new HashMap();
    public final ArrayList U0 = new ArrayList();
    public final boolean[] X0 = {false, false};
    public final int[] c1 = {ConnectionsManager.DEFAULT_DATACENTER_ID, ConnectionsManager.DEFAULT_DATACENTER_ID};
    public final cp6 d1 = new cp6(this);
    public int h1 = -1;
    public short[] v1 = new short[1024];
    public final Object x1 = new Object();
    public final ArrayList y1 = new ArrayList();
    public int A1 = 1280;
    public char B1 = 48000;
    public final i04 P1 = new i04(this, 24);
    public final ce0 S1 = new ce0(this, 8);

    static {
        int i = Build.VERSION.SDK_INT;
        W1 = new String[]{"_id", "bucket_id", "bucket_display_name", "_data", i > 28 ? "date_modified" : "datetaken", "orientation", "width", "height", "_size"};
        X1 = new String[]{"_id", "bucket_id", "bucket_display_name", "_data", i > 28 ? "date_modified" : "datetaken", "duration", "width", "height", "_size"};
        Y1 = new ConcurrentHashMap();
        c2 = new ArrayList();
        d2 = new ArrayList();
        i2 = new Object();
    }

    public MediaController() {
        byte b = 1;
        this.a = new zz(this, b);
        Handler handler = null;
        byte b3 = 2;
        dp3 dp3Var = new dp3("recordQueue");
        this.N1 = dp3Var;
        dp3Var.setPriority(10);
        dp3 dp3Var2 = new dp3("fileEncodingQueue");
        this.O1 = dp3Var2;
        dp3Var2.setPriority(10);
        dp3Var.c(new ho6(this, (byte) 0));
        Utilities.e.c(new ho6(this, b));
        this.z1 = ByteBuffer.allocateDirect(1920);
        gl.d3(new ho6(this, b3));
        ContentResolver contentResolver = a.b.getContentResolver();
        try {
            contentResolver.registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, new rd1(handler, b));
        } catch (Exception e) {
            yc4.g(e, true);
        }
        try {
            contentResolver.registerContentObserver(MediaStore.Images.Media.INTERNAL_CONTENT_URI, true, new rd1(handler, b3));
        } catch (Exception e3) {
            yc4.g(e3, true);
        }
        try {
            contentResolver.registerContentObserver(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, new rd1(handler, b));
        } catch (Exception e4) {
            yc4.g(e4, true);
        }
        try {
            contentResolver.registerContentObserver(MediaStore.Video.Media.INTERNAL_CONTENT_URI, true, new rd1(handler, b3));
        } catch (Exception e5) {
            yc4.g(e5, true);
        }
    }

    public static int C(String str) {
        int i;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(str);
            i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(20));
        } catch (Exception e) {
            yc4.g(e, true);
            i = 0;
        }
        try {
            mediaMetadataRetriever.release();
        } catch (Throwable th) {
            yc4.g(th, true);
        }
        return i;
    }

    public static boolean F(Uri uri) {
        InputStream inputStream = null;
        try {
            try {
                try {
                    inputStream = a.b.getContentResolver().openInputStream(uri);
                    byte[] bArr = new byte[3];
                    if (inputStream.read(bArr, 0, 3) == 3) {
                        if (new String(bArr).equalsIgnoreCase("gif")) {
                            try {
                                inputStream.close();
                                return true;
                            } catch (Exception e) {
                                yc4.g(e, true);
                                return true;
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e3) {
                    yc4.g(e3, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e4) {
                yc4.g(e4, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e5) {
                    yc4.g(e5, true);
                }
            }
            throw th;
        }
    }

    public static boolean L(Uri uri) {
        InputStream inputStream = null;
        try {
            try {
                try {
                    inputStream = a.b.getContentResolver().openInputStream(uri);
                    byte[] bArr = new byte[12];
                    if (inputStream.read(bArr, 0, 12) == 12) {
                        String lowerCase = new String(bArr).toLowerCase();
                        if (lowerCase.startsWith("riff")) {
                            if (lowerCase.endsWith("webp")) {
                                try {
                                    inputStream.close();
                                    return true;
                                } catch (Exception e) {
                                    yc4.g(e, true);
                                    return true;
                                }
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e3) {
                    yc4.g(e3, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e4) {
                yc4.g(e4, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e5) {
                    yc4.g(e5, true);
                }
            }
            throw th;
        }
    }

    public static void N0(File file, File file2, OutputStream outputStream, boolean[] zArr) {
        String n = km8.n(file2.length(), "<?xpacket begin=\"\ufeff\" id=\"W5M0MpCehiHzreSzNTczkc9d\"?><x:xmpmeta xmlns:x=\"adobe:ns:meta/\"><rdf:RDF xmlns:rdf=\"http://www.w3.org/1999/02/22-rdf-syntax-ns#\"><rdf:Description rdf:about=\"\" xmlns:GCamera=\"http://ns.google.com/photos/1.0/camera/\" xmlns:Container=\"http://ns.google.com/photos/1.0/container/\" xmlns:Item=\"http://ns.google.com/photos/1.0/container/item/\" GCamera:MotionPhoto=\"1\" GCamera:MotionPhotoVersion=\"1\" GCamera:MotionPhotoPresentationTimestampUs=\"0\"><Container:Directory><rdf:Seq><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"image/jpeg\" Item:Semantic=\"Primary\" Item:Length=\"0\" Item:Padding=\"0\"/></rdf:li><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"video/mp4\" Item:Semantic=\"MotionPhoto\" Item:Length=\"", "\" Item:Padding=\"0\"/></rdf:li></rdf:Seq></Container:Directory></rdf:Description></rdf:RDF></x:xmpmeta><?xpacket end=\"w\"?>");
        byte[] bytes = "http://ns.adobe.com/xap/1.0/\u0000".getBytes("UTF-8");
        byte[] bytes2 = n.getBytes("UTF-8");
        int length = bytes.length + bytes2.length + 2;
        if (length > 65535) {
            bv3.e(ck9.k(length, "XMP segment too large: "));
            return;
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            int read = fileInputStream.read();
            int read2 = fileInputStream.read();
            if (read != 255 || read2 != 216) {
                throw new IOException("Not a JPEG: " + file);
            }
            outputStream.write(ep7.d4);
            outputStream.write(ep7.s3);
            outputStream.write(ep7.d4);
            outputStream.write(ep7.B3);
            outputStream.write((length >> 8) & ep7.d4);
            outputStream.write(length & ep7.d4);
            outputStream.write(bytes);
            outputStream.write(bytes2);
            byte[] bArr = new byte[65536];
            while (true) {
                int read3 = fileInputStream.read(bArr);
                if (read3 <= 0) {
                    fileInputStream.close();
                    fileInputStream = new FileInputStream(file2);
                    try {
                        byte[] bArr2 = new byte[65536];
                        while (true) {
                            int read4 = fileInputStream.read(bArr2);
                            if (read4 <= 0 || (zArr != null && zArr[0])) {
                                break;
                            } else {
                                outputStream.write(bArr2, 0, read4);
                            }
                        }
                        fileInputStream.close();
                        return;
                    } finally {
                    }
                }
                if (zArr != null && zArr[0]) {
                    fileInputStream.close();
                    return;
                }
                outputStream.write(bArr, 0, read3);
            }
        } finally {
        }
    }

    public static void R(int i) {
        synchronized (i2) {
            if (j2) {
                if (!k2 || i != 0) {
                    l2 = i;
                }
                k2 = true;
                return;
            }
            j2 = true;
            Thread thread = new Thread(new gw0(i, (byte) 6));
            thread.setPriority(1);
            thread.start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x005b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int T(int i, int i3, int i4, int i5, int i6) {
        int i7;
        float f;
        float f3 = 1.0f;
        if (Math.min(i5, i6) >= 1080) {
            i7 = 6800000;
        } else {
            if (Math.min(i5, i6) < 720) {
                if (Math.min(i5, i6) >= 480) {
                    i7 = 1000000;
                    f3 = 0.75f;
                    f = 0.9f;
                } else {
                    i7 = 750000;
                    f3 = 0.6f;
                    f = 0.7f;
                }
                int min = (int) (((int) (i4 / Math.min(i / i5, i3 / i6))) * f3);
                int C = (int) (((int) mqb.C(f, 2000.0f, 1000.0f, 1.13f)) / (921600.0f / (i6 * i5)));
                return i4 >= C ? min : min > i7 ? i7 : Math.max(min, C);
            }
            i7 = 2600000;
        }
        f = 1.0f;
        int min2 = (int) (((int) (i4 / Math.min(i / i5, i3 / i6))) * f3);
        int C2 = (int) (((int) mqb.C(f, 2000.0f, 1000.0f, 1.13f)) / (921600.0f / (i6 * i5)));
        if (i4 >= C2) {
        }
    }

    public static void U() {
        if (a2 == null && b2 == null) {
            synchronized (i2) {
                if (!j2) {
                    return;
                }
            }
        }
        if (a.x) {
            f2 = true;
        } else {
            R(0);
        }
    }

    public static native boolean cropOpusFile(String str, String str2, long j, long j3);

    public static void g0(String str, String str2, Context context, gfc gfcVar) {
        hd hdVar;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || context == null) {
            return;
        }
        File file = new File(str);
        File file2 = new File(str2);
        if (!file.exists() || !file2.exists()) {
            h0(str, context, 0, null, null, gfcVar);
            return;
        }
        if (gl.H1(Uri.fromFile(file), 0) || gl.H1(Uri.fromFile(file2), 0)) {
            return;
        }
        byte b = 1;
        boolean[] zArr = {false};
        boolean[] zArr2 = new boolean[1];
        try {
            hd hdVar2 = new hd(2, null, context);
            hdVar2.m(sc6.M0(2131748525, null));
            hdVar2.setCanceledOnTouchOutside(false);
            hdVar2.setCancelable(true);
            hdVar2.setOnCancelListener(new bo1(zArr, (byte) 3));
            gl.e3(new no6(zArr2, hdVar2, b), 250L);
            hdVar = hdVar2;
        } catch (Exception e) {
            yc4.g(e, true);
            hdVar = null;
        }
        new Thread(new ga7(file, file2, zArr, gfcVar, hdVar, zArr2)).start();
    }

    public static native byte[] getWaveform(String str);

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void h0(String str, Context context, int i, String str2, String str3, gfc gfcVar) {
        File file;
        hd hdVar;
        if (str == null || context == null) {
            return;
        }
        byte b = 0;
        if (!TextUtils.isEmpty(str)) {
            File file2 = new File(str);
            if (file2.exists() && !gl.H1(Uri.fromFile(file2), 0)) {
                file = file2;
                if (file == null) {
                    boolean[] zArr = {false};
                    if (file.exists()) {
                        boolean[] zArr2 = new boolean[1];
                        if (i != 0) {
                            try {
                                hd hdVar2 = new hd(2, null, context);
                                hdVar2.m(sc6.M0(2131748525, null));
                                hdVar2.setCanceledOnTouchOutside(false);
                                hdVar2.setCancelable(true);
                                hdVar2.setOnCancelListener(new bo1(zArr, (byte) 2));
                                gl.e3(new no6(zArr2, hdVar2, b), 250L);
                                hdVar = hdVar2;
                            } catch (Exception e) {
                                yc4.g(e, true);
                            }
                            new Thread(new j84(i, file, str2, hdVar, zArr, str3, gfcVar, zArr2)).start();
                            return;
                        }
                        hdVar = null;
                        new Thread(new j84(i, file, str2, hdVar, zArr, str3, gfcVar, zArr2)).start();
                        return;
                    }
                    return;
                }
                return;
            }
        }
        file = null;
        if (file == null) {
        }
    }

    public static Uri i0(int i, File file, String str) {
        Uri contentUri;
        try {
            ContentValues contentValues = new ContentValues();
            String E = tc4.E(file);
            String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(E);
            if ((i == 0 || i == 1) && mimeTypeFromExtension != null) {
                if (mimeTypeFromExtension.startsWith("image")) {
                    i = 0;
                }
                if (mimeTypeFromExtension.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND)) {
                    i = 1;
                }
            }
            if (i == 0) {
                if (str == null) {
                    str = gl.q0(0, E);
                }
                contentUri = MediaStore.Images.Media.getContentUri("external_primary");
                contentValues.put("relative_path", new File(Environment.DIRECTORY_PICTURES, "Telegram") + File.separator);
                contentValues.put("_display_name", str);
                contentValues.put("mime_type", mimeTypeFromExtension);
            } else if (i == 1) {
                if (str == null) {
                    str = gl.q0(1, E);
                }
                contentValues.put("relative_path", new File(Environment.DIRECTORY_MOVIES, "Telegram") + File.separator);
                contentUri = MediaStore.Video.Media.getContentUri("external_primary");
                contentValues.put("_display_name", str);
            } else if (i == 2) {
                if (str == null) {
                    str = file.getName();
                }
                contentValues.put("relative_path", new File(Environment.DIRECTORY_DOWNLOADS, "Telegram") + File.separator);
                contentUri = MediaStore.Downloads.getContentUri("external_primary");
                contentValues.put("_display_name", str);
            } else {
                if (str == null) {
                    str = file.getName();
                }
                contentValues.put("relative_path", new File(Environment.DIRECTORY_MUSIC, "Telegram") + File.separator);
                contentUri = MediaStore.Audio.Media.getContentUri("external_primary");
                contentValues.put("_display_name", str);
            }
            contentValues.put("mime_type", mimeTypeFromExtension);
            Uri insert = a.b.getContentResolver().insert(contentUri, contentValues);
            if (insert != null) {
                FileInputStream fileInputStream = new FileInputStream(file);
                gl.D(fileInputStream, a.b.getContentResolver().openOutputStream(insert));
                fileInputStream.close();
            }
            return insert;
        } catch (Exception e) {
            yc4.g(e, true);
            return null;
        }
    }

    public static native int isOpusFile(String str);

    public static void j0(Context context, k5 k5Var, ArrayList arrayList, lg7 lg7Var) {
        if (arrayList.isEmpty()) {
            return;
        }
        np6 np6Var = new np6();
        np6Var.d = new HashMap();
        np6Var.a = k5Var;
        np6Var.c = arrayList;
        np6Var.s = lg7Var;
        np6Var.w = ((y57) arrayList.get(0)).I3();
        int i = k5Var.a;
        ep7.f(i).a(np6Var, ep7.Y1);
        ep7.f(i).a(np6Var, ep7.X1);
        ep7.f(i).a(np6Var, ep7.Z1);
        hd hdVar = new hd(2, PhotoViewer.q0().V0() ? new g63() : null, context);
        np6Var.b = hdVar;
        hdVar.m(sc6.M0(2131748525, null));
        hdVar.setCancelable(true);
        hdVar.I = true;
        hdVar.setOnCancelListener(new cs0(np6Var, (byte) 12));
        gl.e3(new mp6(np6Var, (byte) 1), 250L);
        new Thread(new mp6(np6Var, (byte) 2)).start();
    }

    public static native boolean joinOpusFiles(String str, String str2, String str3);

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0034, code lost:
    
        if (r1.getProfileConnectionState(1) != 2) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m0(boolean z) {
        AudioManager audioManager = (AudioManager) a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
        if (kha.r0 && !kye.d("android.permission.BLUETOOTH_CONNECT")) {
            kha.r0 = false;
            kha.x();
        }
        if (!(audioManager.isBluetoothScoAvailableOffCall() && kha.r0) && z) {
            return;
        }
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter != null) {
            try {
            } catch (SecurityException unused) {
                return;
            } catch (Throwable th) {
                yc4.g(th, true);
                return;
            }
        }
        if (z) {
            return;
        }
        if (z) {
            if (audioManager.isBluetoothScoOn()) {
                return;
            }
            audioManager.startBluetoothSco();
        } else if (audioManager.isBluetoothScoOn()) {
            audioManager.stopBluetoothSco();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x018f, code lost:
    
        if (r5 > r15) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f5, code lost:
    
        if (0 > r15) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0191, code lost:
    
        r7.delete();
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x012d, code lost:
    
        if (r11 > r15) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0131, code lost:
    
        r4 = r7.getAbsolutePath();
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0135, code lost:
    
        r6.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0139, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x013a, code lost:
    
        yc4.g(r0, true);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:129:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x019a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r8v19, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String q(long j, Uri uri, String str) {
        InputStream inputStream;
        File file;
        ?? r8;
        Throwable th;
        FileOutputStream fileOutputStream;
        File file2;
        int i;
        String absolutePath;
        int i3 = 0;
        try {
            try {
                String r = tc4.r(y(uri));
                if (r == null) {
                    int p = kha.p();
                    kha.x();
                    Locale locale = Locale.US;
                    r = p + "." + str;
                }
                file = gl.g1();
                try {
                    file.mkdirs();
                    if (!gl.H1(Uri.fromFile(file), 0)) {
                        int i4 = 0;
                        do {
                            File g1 = gl.g1();
                            if (i4 == 0) {
                                file2 = new File(g1, r);
                            } else {
                                int lastIndexOf = r.lastIndexOf(".");
                                if (lastIndexOf > 0) {
                                    file = new File(g1, r.substring(0, lastIndexOf) + " (" + i4 + ")" + r.substring(lastIndexOf));
                                    i4++;
                                } else {
                                    file2 = new File(g1, r + " (" + i4 + ")");
                                }
                            }
                            file = file2;
                            i4++;
                        } while (file.exists());
                        inputStream = a.b.getContentResolver().openInputStream(uri);
                        try {
                            if (inputStream instanceof FileInputStream) {
                                FileInputStream fileInputStream = (FileInputStream) inputStream;
                                try {
                                    r8 = FileDescriptor.class.getDeclaredMethod("getInt$", null);
                                    if (gl.H1(null, ((Integer) r8.invoke(fileInputStream.getFD(), null)).intValue())) {
                                        try {
                                            inputStream.close();
                                        } catch (Exception e) {
                                            yc4.g(e, true);
                                        }
                                        if (j > 0) {
                                        }
                                    }
                                } catch (Throwable th2) {
                                    yc4.g(th2, true);
                                }
                            }
                            r8 = new FileOutputStream(file);
                            try {
                                byte[] bArr = new byte[20480];
                                i = 0;
                                while (true) {
                                    try {
                                        int read = inputStream.read(bArr);
                                        if (read == -1) {
                                            break;
                                        }
                                        r8.write(bArr, 0, read);
                                        i += read;
                                        if (j > 0) {
                                            long j3 = i;
                                            if (j3 > j) {
                                                try {
                                                    inputStream.close();
                                                } catch (Exception e3) {
                                                    yc4.g(e3, true);
                                                }
                                                try {
                                                    r8.close();
                                                } catch (Exception e4) {
                                                    yc4.g(e4, true);
                                                }
                                                if (j > 0) {
                                                }
                                            }
                                        }
                                    } catch (Exception e5) {
                                        e = e5;
                                        i3 = i;
                                        yc4.g(e, true);
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                            } catch (Exception e6) {
                                                yc4.g(e6, true);
                                            }
                                        }
                                        if (r8 != 0) {
                                            try {
                                                r8.close();
                                            } catch (Exception e7) {
                                                yc4.g(e7, true);
                                            }
                                        }
                                        if (j > 0) {
                                        }
                                        return null;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        i3 = i;
                                        fileOutputStream = r8;
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                            } catch (Exception e8) {
                                                yc4.g(e8, true);
                                            }
                                        }
                                        if (fileOutputStream != null) {
                                            try {
                                                fileOutputStream.close();
                                            } catch (Exception e9) {
                                                yc4.g(e9, true);
                                            }
                                        }
                                        if (j > 0) {
                                            throw th;
                                        }
                                        if (i3 <= j) {
                                            throw th;
                                        }
                                        file.delete();
                                        throw th;
                                    }
                                }
                            } catch (Exception e10) {
                                e = e10;
                            }
                        } catch (Exception e11) {
                            e = e11;
                            r8 = 0;
                        } catch (Throwable th4) {
                            th = th4;
                            r8 = 0;
                            th = th;
                            fileOutputStream = r8;
                            if (inputStream != null) {
                            }
                            if (fileOutputStream != null) {
                            }
                            if (j > 0) {
                            }
                        }
                    } else if (j > 0 && 0 > j) {
                        file.delete();
                        return null;
                    }
                } catch (Exception e12) {
                    e = e12;
                    inputStream = null;
                    r8 = 0;
                } catch (Throwable th5) {
                    th = th5;
                    inputStream = null;
                    r8 = 0;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Exception e13) {
            e = e13;
            inputStream = null;
            file = null;
            r8 = 0;
        } catch (Throwable th7) {
            th = th7;
            inputStream = null;
            file = null;
            r8 = 0;
        }
        return null;
        if (j > 0 && i > j) {
            file.delete();
        }
        return absolutePath;
        try {
            r8.close();
        } catch (Exception e14) {
            yc4.g(e14, true);
        }
        if (j > 0) {
            file.delete();
        }
        return absolutePath;
    }

    public static File r(String str) {
        File file;
        try {
            File g1 = gl.g1();
            g1.mkdirs();
            if (gl.H1(Uri.fromFile(g1), 0)) {
                return null;
            }
            int i = 0;
            do {
                File g12 = gl.g1();
                if (i == 0) {
                    file = new File(g12, str);
                } else {
                    int lastIndexOf = str.lastIndexOf(".");
                    if (lastIndexOf > 0) {
                        file = new File(g12, str.substring(0, lastIndexOf) + " (" + i + ")" + str.substring(lastIndexOf));
                    } else {
                        file = new File(g12, str + " (" + i + ")");
                    }
                }
                i++;
            } while (file.exists());
            return file;
        } catch (Exception e) {
            yc4.g(e, true);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int s(int i, int i3, int i4, boolean z) {
        MediaCodec createEncoderByType;
        String str = i + "" + i3 + "" + i4;
        ConcurrentHashMap concurrentHashMap = Y1;
        Integer num = (Integer) concurrentHashMap.get(str);
        if (num != null) {
            return num.intValue();
        }
        if (z) {
            try {
                createEncoderByType = MediaCodec.createEncoderByType("video/hevc");
            } catch (Exception unused) {
            }
            if (createEncoderByType == null) {
                try {
                    createEncoderByType = MediaCodec.createEncoderByType("video/avc");
                } catch (Exception unused2) {
                    return i4;
                }
            }
            MediaFormat createVideoFormat = MediaFormat.createVideoFormat("video/avc", i, i3);
            createVideoFormat.setInteger("color-format", 2130708361);
            createVideoFormat.setInteger("max-bitrate", i4);
            createVideoFormat.setInteger("bitrate", i4);
            createVideoFormat.setInteger("frame-rate", 30);
            createVideoFormat.setInteger("i-frame-interval", 1);
            createEncoderByType.configure(createVideoFormat, (Surface) null, (MediaCrypto) null, 1);
            int integer = createEncoderByType.getOutputFormat().getInteger("bitrate");
            concurrentHashMap.put(str, Integer.valueOf(integer));
            createEncoderByType.release();
            return integer;
        }
        createEncoderByType = null;
        if (createEncoderByType == null) {
        }
        MediaFormat createVideoFormat2 = MediaFormat.createVideoFormat("video/avc", i, i3);
        createVideoFormat2.setInteger("color-format", 2130708361);
        createVideoFormat2.setInteger("max-bitrate", i4);
        createVideoFormat2.setInteger("bitrate", i4);
        createVideoFormat2.setInteger("frame-rate", 30);
        createVideoFormat2.setInteger("i-frame-interval", 1);
        createEncoderByType.configure(createVideoFormat2, (Surface) null, (MediaCrypto) null, 1);
        int integer2 = createEncoderByType.getOutputFormat().getInteger("bitrate");
        concurrentHashMap.put(str, Integer.valueOf(integer2));
        createEncoderByType.release();
        return integer2;
    }

    private native int startRecord(String str, int i);

    private native void stopRecord();

    public static int t(MediaExtractor mediaExtractor, boolean z) {
        int trackCount = mediaExtractor.getTrackCount();
        for (int i = 0; i < trackCount; i++) {
            String string = mediaExtractor.getTrackFormat(i).getString("mime");
            if (z) {
                if (string.startsWith("audio/")) {
                    return i;
                }
            } else {
                if (string.startsWith("video/")) {
                    return i;
                }
            }
        }
        return -5;
    }

    public static boolean v() {
        try {
            for (AudioDeviceInfo audioDeviceInfo : dr7.p0.getDevices(2)) {
                int type = audioDeviceInfo.getType();
                if ((type == 8 || type == 7 || type == 26 || type == 27 || type == 4 || type == 3) && audioDeviceInfo.isSink()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            yc4.g(e, true);
            return false;
        }
    }

    public static boolean w0(int i) {
        im0 im0Var = mkd.b;
        im0Var.a();
        if (!im0Var.c) {
            return !ce7.s1(i).l4.s0.f;
        }
        im0Var.a();
        return im0Var.d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native int writeFrame(ByteBuffer byteBuffer, int i);

    /* JADX WARN: Removed duplicated region for block: B:12:0x0054 A[Catch: Exception -> 0x0067, TryCatch #4 {Exception -> 0x0067, blocks: (B:7:0x0008, B:12:0x0054, B:14:0x0061, B:44:0x004d), top: B:6:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String y(Uri uri) {
        Uri uri2;
        if (uri == null) {
            return "";
        }
        try {
            String str = null;
            if (uri.getScheme().equals("content")) {
                try {
                    uri2 = uri;
                } catch (Exception e) {
                    e = e;
                    uri2 = uri;
                }
                try {
                    Cursor query = a.b.getContentResolver().query(uri2, new String[]{"_display_name"}, null, null, null);
                    try {
                        if (query.moveToFirst()) {
                            str = query.getString(query.getColumnIndex("_display_name"));
                        }
                        query.close();
                    } finally {
                    }
                } catch (Exception e3) {
                    e = e3;
                    yc4.g(e, true);
                    if (str == null) {
                    }
                }
            } else {
                uri2 = uri;
            }
            if (str == null) {
                return str;
            }
            String path = uri2.getPath();
            int lastIndexOf = path.lastIndexOf(47);
            return lastIndexOf != -1 ? path.substring(lastIndexOf + 1) : path;
        } catch (Exception e4) {
            yc4.g(e4, true);
            return "";
        }
    }

    public static MediaController z() {
        MediaController mediaController;
        MediaController mediaController2 = g2;
        if (mediaController2 != null) {
            return mediaController2;
        }
        synchronized (MediaController.class) {
            mediaController = g2;
            if (mediaController == null) {
                mediaController = new MediaController();
                g2 = mediaController;
            }
        }
        return mediaController;
    }

    public final float A(boolean z) {
        return z ? this.r0 : this.q0;
    }

    public final void A0(y57 y57Var) {
        synchronized (this.A0) {
            Timer timer = this.z0;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.z0 = null;
                } catch (Exception e) {
                    yc4.g(e, true);
                }
            }
            y57Var.S0();
            Timer timer2 = new Timer();
            this.z0 = timer2;
            timer2.schedule(new ry2(this, y57Var, (byte) 2), 0L, 17L);
        }
    }

    public final long B(y57 y57Var) {
        y57 y57Var2 = this.v0;
        if ((this.j0 != null || this.F0 != null) && y57Var != null && y57Var2 != null && K(y57Var)) {
            try {
                bic bicVar = this.j0;
                if (bicVar != null) {
                    return bicVar.S();
                }
                bic bicVar2 = this.F0;
                if (bicVar2 != null) {
                    return bicVar2.S();
                }
            } catch (Exception unused) {
            }
        }
        return -1L;
    }

    public final void B0(cv1 cv1Var) {
        if (cv1Var != null) {
            if ((this.f == null && this.n == null) || this.e == null) {
                return;
            }
            if (!kha.k(false)) {
                y57 y57Var = this.v0;
                if (y57Var == null) {
                    return;
                }
                if (!y57.Q4(y57Var.k) && !this.v0.g4()) {
                    return;
                }
            }
            this.s = cv1Var;
            if (this.Q) {
                return;
            }
            float[] fArr = this.S;
            fArr[2] = 0.0f;
            fArr[1] = 0.0f;
            fArr[0] = 0.0f;
            float[] fArr2 = this.U;
            fArr2[2] = 0.0f;
            fArr2[1] = 0.0f;
            fArr2[0] = 0.0f;
            float[] fArr3 = this.T;
            fArr3[2] = 0.0f;
            fArr3[1] = 0.0f;
            fArr3[0] = 0.0f;
            this.I = 0L;
            this.R = 0.0f;
            this.y = 0;
            this.E = (byte) 0;
            this.G = 0;
            this.F = 0;
            Utilities.e.c(new ho6(this, (byte) 4));
            this.Q = true;
        }
    }

    public final void C0(int i, long j, y57 y57Var, y57 y57Var2, TL_stories.StoryItem storyItem, int i3, boolean z, n7a n7aVar, long j3, i87 i87Var) {
        y57 y57Var3 = this.v0;
        boolean z2 = (y57Var3 == null || !H(y57Var3) || G()) ? false : true;
        this.y0 = z;
        c0(true);
        try {
            this.L0.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (this.I1 && !b0()) {
            gl.d3(new it2(i, i3, (byte) 5));
            return;
        }
        if (!w0(i)) {
            if (g11.a) {
                yc4.b("AudioRecorder legacy selected: account=" + i + ", dialog=" + j + ", guid=" + i3);
            }
            jo6 jo6Var = new jo6(this, i, i3, j, j3, i87Var, y57Var2, y57Var, storyItem, n7aVar);
            this.M1 = jo6Var;
            this.N1.d(jo6Var, z2 ? 500L : 50L);
            return;
        }
        this.I1 = true;
        this.J1 = false;
        this.K1 = false;
        this.i1 = i;
        this.h1 = i3;
        this.n1 = j;
        this.p1 = j3;
        this.q1 = i87Var;
        this.o1 = y57Var2 == null ? 0L : y57.b2(i, y57Var2.k, false, false);
        this.r1 = y57Var;
        this.s1 = y57Var2;
        this.t1 = storyItem;
        this.u1 = n7aVar;
        this.j1 = null;
        this.k1 = null;
        this.l1 = 0L;
        this.m1 = 0;
        this.w1 = 0L;
        this.C1 = (byte) 0;
        lo6 lo6Var = new lo6(this, i, j, i3, (byte) 0);
        this.H1 = lo6Var;
        gl.e3(lo6Var, z2 ? 500L : 50L);
    }

    public final boolean D() {
        ArrayList arrayList;
        y57 y57Var = this.v0;
        return y57Var == null || !(y57.Q4(y57Var.k) || this.v0.g4()) || (arrayList = this.f0) == null || arrayList.size() <= 1 || !this.f0.contains(this.v0) || this.f0.indexOf(this.v0) >= this.f0.size() - 1;
    }

    public final void D0() {
        if (this.c0.isEmpty()) {
            return;
        }
        wp6 wp6Var = (wp6) this.c0.get(0);
        fhc fhcVar = wp6Var.b;
        synchronized (this.b) {
            if (fhcVar != null) {
                fhcVar.V = false;
            }
        }
        new Thread(new gb6(wp6Var, (byte) 15)).start();
    }

    public final void E() {
        ImageView imageView = this.J0;
        if (imageView != null) {
            gl.C2(imageView);
            this.J0.setImageDrawable(null);
            this.J0 = null;
        }
    }

    public final void E0() {
        synchronized (this.A0) {
            Timer timer = this.z0;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.z0 = null;
                } catch (Exception e) {
                    yc4.g(e, true);
                }
            }
        }
    }

    public final void F0(cv1 cv1Var, boolean z, boolean z2) {
        if (this.P) {
            this.P = false;
            return;
        }
        if (z2) {
            if (this.g1 == null || J()) {
                G0(z ? 2 : 0, 0, false, false);
            } else {
                I0(false);
            }
        }
        if (!this.Q || this.P) {
            return;
        }
        if ((this.f == null && this.n == null) || this.e == null || this.s != cv1Var) {
            return;
        }
        this.s = null;
        this.Q = false;
        this.w = false;
        this.J = false;
        this.r = false;
        this.M = false;
        Utilities.e.c(new ho6(this, (byte) 3));
        PowerManager.WakeLock wakeLock = this.d;
        if (wakeLock == null || !wakeLock.isHeld()) {
            return;
        }
        this.d.release();
    }

    public final boolean G() {
        return this.h0 || this.B0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G0(final int i, final int i3, final boolean z, final boolean z2) {
        u20 u20Var;
        if (!this.I1) {
            jo6 jo6Var = this.M1;
            dp3 dp3Var = this.N1;
            if (jo6Var != null) {
                dp3Var.a(jo6Var);
                this.M1 = null;
            }
            dp3Var.c(new Runnable() { // from class: vo6
                @Override // java.lang.Runnable
                public final void run() {
                    String[] strArr = MediaController.W1;
                    MediaController mediaController = MediaController.this;
                    byte b = mediaController.C1;
                    byte b3 = i;
                    boolean z3 = z;
                    int i4 = i3;
                    boolean z4 = z2;
                    if (b == 3) {
                        mediaController.C1 = (byte) 0;
                        mediaController.H0(b3, i4, z3, z4);
                        return;
                    }
                    AudioRecord audioRecord = mediaController.f1;
                    if (audioRecord == null) {
                        mediaController.g1 = null;
                        mediaController.y0 = false;
                        mediaController.r = false;
                        mediaController.P = false;
                        return;
                    }
                    try {
                        mediaController.C1 = b3;
                        mediaController.D1 = z3;
                        mediaController.E1 = i4;
                        mediaController.F1 = z4;
                        audioRecord.stop();
                        MediaController.m0(false);
                    } catch (Exception e) {
                        yc4.g(e, true);
                        if (mediaController.k1 != null) {
                            if (g11.a) {
                                yc4.d("delete voice file");
                            }
                            mediaController.k1.delete();
                        }
                    }
                    if (b3 == 0) {
                        mediaController.H0(0, 0, false, false);
                    }
                    try {
                        mediaController.L0.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    gl.d3(new jw1(mediaController, b3, (byte) 4));
                }
            });
            return;
        }
        m20 m20Var = this.L1;
        if (m20Var != null) {
            this.L1 = null;
            if (i == 0) {
                u(false);
                return;
            }
            this.C1 = i;
            this.D1 = z;
            this.E1 = i3;
            this.F1 = z2;
            p(m20Var);
            return;
        }
        if (this.J1) {
            if (this.C1 == 3) {
                this.C1 = i;
                this.D1 = z;
                this.E1 = i3;
                this.F1 = z2;
                if (i == 0) {
                    u20 u20Var2 = this.G1;
                    if (u20Var2 != null) {
                        u20Var2.g = false;
                        u20Var2.b.b();
                    }
                    u(false);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2 && (u20Var = this.G1) != null && u20Var.b()) {
            this.y0 = false;
            this.r = false;
            this.P = false;
            return;
        }
        lo6 lo6Var = this.H1;
        if (lo6Var != null) {
            gl.r(lo6Var);
            this.H1 = null;
        }
        this.J1 = true;
        this.C1 = i;
        this.D1 = z;
        this.E1 = i3;
        this.F1 = z2;
        u20 u20Var3 = this.G1;
        if (u20Var3 == null) {
            u(false);
        } else {
            h30 h30Var = u20Var3.b;
            if (i == 0) {
                u20Var3.g = false;
                h30Var.b();
                u(false);
            } else {
                u20Var3.g = true;
                h30Var.getClass();
                h30.q();
                int i4 = h30Var.e().a;
                if (u20Var3.g && (i4 == 3 || i4 == 5)) {
                    u20Var3.g = false;
                    h30Var.h();
                }
            }
        }
        try {
            this.L0.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        final int i5 = this.i1;
        final int i6 = this.h1;
        gl.d3(new Runnable() { // from class: ko6
            @Override // java.lang.Runnable
            public final void run() {
                String[] strArr = MediaController.W1;
                ep7.f(i5).k(ep7.n2, Integer.valueOf(i6), Integer.valueOf(i == 2 ? 1 : 0));
            }
        });
    }

    public final boolean H(y57 y57Var) {
        y57 y57Var2;
        boolean z;
        if (y57Var != null && y57Var.j2) {
            return false;
        }
        if ((this.j0 == null && this.F0 == null) || y57Var == null || (y57Var2 = this.v0) == null) {
            return false;
        }
        long j = y57Var2.T;
        if (j != 0 && j == y57Var.T) {
            z = this.B0;
        } else {
            if (!K(y57Var)) {
                return false;
            }
            z = this.B0;
        }
        return !z;
    }

    public final void H0(final int i, final int i3, final boolean z, final boolean z2) {
        final MediaController mediaController;
        final File file;
        if (i == 0 || (file = this.k1) == null) {
            mediaController = this;
            t60.b(mediaController.k1);
            File file2 = mediaController.k1;
            if (file2 != null) {
                file2.delete();
            }
            mediaController.c0(false);
        } else {
            final TLRPC.TL_document tL_document = this.g1;
            final File file3 = this.j1;
            if (g11.a) {
                yc4.b("stop recording internal filename " + this.k1.getPath());
            }
            mediaController = this;
            mediaController.O1.c(new Runnable() { // from class: oo6
                @Override // java.lang.Runnable
                public final void run() {
                    String[] strArr = MediaController.W1;
                    MediaController.this.O(file3, file, tL_document, i, z, i3, z2);
                }
            });
        }
        try {
            AudioRecord audioRecord = mediaController.f1;
            if (audioRecord != null) {
                audioRecord.release();
                mediaController.f1 = null;
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
        mediaController.g1 = null;
        mediaController.j1 = null;
        mediaController.k1 = null;
        mediaController.y0 = false;
        mediaController.r = false;
        mediaController.P = false;
    }

    public final boolean I() {
        return (this.M1 == null && this.H1 == null && this.g1 == null) ? false : true;
    }

    public final void I0(boolean z) {
        if (!this.I1) {
            this.N1.c(new io6(this, z, r1));
            return;
        }
        this.K1 = z;
        u20 u20Var = this.G1;
        if (u20Var != null) {
            if (u20Var.b()) {
                c0(true);
                m0(true);
            }
            u20 u20Var2 = this.G1;
            h30 h30Var = u20Var2.b;
            h30Var.getClass();
            h30.q();
            int i = h30Var.e().a;
            if (i == 6) {
                u20Var2.i = !u20Var2.i;
                return;
            }
            u20Var2.i = false;
            if (i == 3) {
                u20Var2.b.n();
                return;
            }
            if (i == 5) {
                h30 h30Var2 = u20Var2.b;
                h30Var2.getClass();
                h30.q();
                if (h30Var2.G == 5) {
                    h30Var2.h.b("resume requested: trim=" + h30Var2.r + ".." + h30Var2.s + ", sourceDurationMs=" + h30Var2.j());
                    h30Var2.p();
                    h30Var2.s(6);
                    f30 f30Var = h30Var2.z;
                    if (f30Var == null) {
                        h30Var2.g(new IllegalStateException("Output generation is missing"));
                        return;
                    }
                    long j = h30Var2.r;
                    long j3 = h30Var2.s;
                    r1 = j3 >= h30.r(h30Var2.p) ? (byte) 1 : (byte) 0;
                    h30Var2.k(1);
                    long j4 = ((j3 - j) * 48000) / 1000;
                    h30Var2.p = j4;
                    h30Var2.r = 0L;
                    h30Var2.s = h30.r(j4);
                    h30Var2.d();
                    h30Var2.h.b("resume prefix selected: source=" + f30Var.b.getName() + ", trim=" + j + ".." + j3);
                    File file = f30Var.b;
                    if (r1 != 0) {
                        j3 = -1;
                    }
                    h30Var2.u(j, j3, file);
                }
            }
        }
    }

    public final boolean J() {
        if (!this.I1) {
            return this.e1;
        }
        u20 u20Var = this.G1;
        return u20Var != null && u20Var.b();
    }

    public final boolean J0(int i, ArrayList arrayList) {
        y57 y57Var;
        int i3;
        y57 y57Var2;
        int i4 = this.V0;
        boolean z = ConnectionsManager.getInstance(pdc.t0).getConnectionState() == 2;
        this.V0 += i;
        if (z) {
            while (this.V0 < arrayList.size() && (i3 = this.V0) >= 0 && ((y57Var2 = (y57) arrayList.get(i3)) == null || !y57Var2.z0)) {
                this.V0 += i;
            }
        }
        if (this.V0 < arrayList.size() && this.V0 >= 0) {
            return false;
        }
        this.V0 = this.V0 >= arrayList.size() ? 0 : arrayList.size() - 1;
        if (z) {
            while (true) {
                int i5 = this.V0;
                if (i5 < 0 || i5 >= arrayList.size()) {
                    break;
                }
                int i6 = this.V0;
                if (i > 0) {
                    if (i6 > i4) {
                        break;
                    }
                    y57Var = (y57) arrayList.get(i6);
                    if (y57Var == null && y57Var.z0) {
                        break;
                    }
                    this.V0 += i;
                } else {
                    if (i6 < i4) {
                        break;
                    }
                    y57Var = (y57) arrayList.get(i6);
                    if (y57Var == null) {
                    }
                    this.V0 += i;
                }
            }
            if (this.V0 >= arrayList.size() || this.V0 < 0) {
                this.V0 = this.V0 < arrayList.size() ? arrayList.size() - 1 : 0;
            }
        }
        return true;
    }

    public final boolean K(y57 y57Var) {
        y57 y57Var2 = this.v0;
        if (y57Var2 != null && y57.B0(y57Var2.k) == y57.B0(y57Var.k) && this.v0.e1() == y57Var.e1()) {
            if ((this.v0.T == 0) == (y57Var.T == 0)) {
                return true;
            }
        }
        return false;
    }

    public final void K0() {
        y57 y57Var = this.v0;
        if (y57Var != null && G() && this.i0 && (y57.Q4(y57Var.k) || y57Var.I3())) {
            W(y57Var);
        }
        this.i0 = false;
    }

    public final void L0(File file, long j, byte[] bArr) {
        TLRPC.TL_document tL_document = this.g1;
        if (tL_document == null) {
            return;
        }
        tL_document.date = ConnectionsManager.getInstance(this.i1).getCurrentTime();
        this.g1.size = (int) file.length();
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
        tL_documentAttributeAudio.voice = true;
        tL_documentAttributeAudio.waveform = bArr;
        if (bArr != null) {
            tL_documentAttributeAudio.flags |= 4;
        }
        tL_documentAttributeAudio.duration = j / 1000.0d;
        this.g1.attributes.clear();
        this.g1.attributes.add(tL_documentAttributeAudio);
    }

    public final File M(File file, File file2, TLRPC.TL_document tL_document) {
        if (file != null && file2 != null) {
            zo6 zo6Var = new zo6(tc4.A(1), System.currentTimeMillis() + "_" + tc4.s(null, tL_document));
            if (joinOpusFiles(file.getAbsolutePath(), file2.getAbsolutePath(), zo6Var.getAbsolutePath())) {
                file2.delete();
                if (file2 == this.k1) {
                    this.k1 = zo6Var;
                }
                file2 = zo6Var;
            }
            file.delete();
            if (file == this.j1) {
                this.j1 = null;
            }
        }
        return file2;
    }

    public final void M0(y57 y57Var, int[] iArr, boolean z, boolean z2, int i) {
        y57 y57Var2;
        if (this.F0 != null) {
            if (i == 4 || i == 1) {
                try {
                    this.K0.getWindow().clearFlags(128);
                } catch (Exception e) {
                    yc4.g(e, true);
                }
            } else {
                try {
                    this.K0.getWindow().addFlags(128);
                } catch (Exception e3) {
                    yc4.g(e3, true);
                }
            }
            cp6 cp6Var = this.d1;
            if (i == 3) {
                this.G0 = true;
                y57 y57Var3 = this.v0;
                if (y57Var3 != null && (y57.K4(y57Var3.k) || this.v0.g4())) {
                    gl.r(cp6Var);
                    tc4.H(y57Var.K1).a0(this.v0.F0(), true, false);
                }
                this.Q0 = true;
                return;
            }
            if (i == 2) {
                if (!z2 || (y57Var2 = this.v0) == null) {
                    return;
                }
                if (y57.K4(y57Var2.k) || this.v0.g4()) {
                    if (this.G0) {
                        cp6Var.run();
                        return;
                    } else {
                        gl.e3(cp6Var, 1000L);
                        return;
                    }
                }
                return;
            }
            if (this.F0.c0() && i == 4) {
                y57 y57Var4 = this.v0;
                if (y57Var4 == null || !y57.K4(y57Var4.k) || z || (iArr != null && iArr[0] >= 4)) {
                    if (e0()) {
                        return;
                    }
                    m(true, D(), true, false);
                } else {
                    this.F0.o0(0L);
                    if (iArr != null) {
                        iArr[0] = iArr[0] + 1;
                    }
                }
            }
        }
    }

    public final void N(final int i, final int i3, long j, long j3, i87 i87Var, y57 y57Var, y57 y57Var2, TL_stories.StoryItem storyItem, n7a n7aVar) {
        String absolutePath;
        final byte b = 0;
        if (this.f1 != null) {
            gl.d3(new Runnable(this) { // from class: mo6
                public final /* synthetic */ MediaController b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    int i4 = i3;
                    int i5 = i;
                    MediaController mediaController = this.b;
                    switch (b3) {
                        case 0:
                            String[] strArr = MediaController.W1;
                            mediaController.M1 = null;
                            ep7.f(i5).k(ep7.m2, Integer.valueOf(i4));
                            break;
                        case 1:
                            String[] strArr2 = MediaController.W1;
                            mediaController.M1 = null;
                            ep7.f(i5).k(ep7.m2, Integer.valueOf(i4));
                            break;
                        case 2:
                            String[] strArr3 = MediaController.W1;
                            mediaController.M1 = null;
                            ep7.f(i5).k(ep7.m2, Integer.valueOf(i4));
                            break;
                        default:
                            String[] strArr4 = MediaController.W1;
                            mediaController.M1 = null;
                            ep7.f(i5).k(ep7.l2, Integer.valueOf(i4), Boolean.TRUE);
                            break;
                    }
                }
            });
            return;
        }
        final byte b3 = 1;
        m0(true);
        this.C1 = (byte) 0;
        TLRPC.TL_document tL_document = new TLRPC.TL_document();
        this.g1 = tL_document;
        this.h1 = i3;
        tL_document.file_reference = new byte[0];
        tL_document.dc_id = TLObject.FLAG_31;
        tL_document.id = kha.p();
        this.g1.user_id = pdc.h(i).e();
        TLRPC.TL_document tL_document2 = this.g1;
        tL_document2.mime_type = "audio/ogg";
        tL_document2.file_reference = new byte[0];
        kha.x();
        this.k1 = new bp6(tc4.A(1), System.currentTimeMillis() + "_" + tc4.s(null, this.g1));
        tc4.A(4).mkdirs();
        if (g11.a) {
            yc4.b("start recording internal " + this.k1.getPath() + " " + this.k1.exists());
        }
        File file = this.k1;
        Set set = t60.a;
        if (file != null && (absolutePath = file.getAbsolutePath()) != null) {
            t60.a.add(absolutePath);
        }
        try {
            if (startRecord(this.k1.getPath(), this.B1) == 0) {
                gl.d3(new Runnable(this) { // from class: mo6
                    public final /* synthetic */ MediaController b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        int i4 = i3;
                        int i5 = i;
                        MediaController mediaController = this.b;
                        switch (b32) {
                            case 0:
                                String[] strArr = MediaController.W1;
                                mediaController.M1 = null;
                                ep7.f(i5).k(ep7.m2, Integer.valueOf(i4));
                                break;
                            case 1:
                                String[] strArr2 = MediaController.W1;
                                mediaController.M1 = null;
                                ep7.f(i5).k(ep7.m2, Integer.valueOf(i4));
                                break;
                            case 2:
                                String[] strArr3 = MediaController.W1;
                                mediaController.M1 = null;
                                ep7.f(i5).k(ep7.m2, Integer.valueOf(i4));
                                break;
                            default:
                                String[] strArr4 = MediaController.W1;
                                mediaController.M1 = null;
                                ep7.f(i5).k(ep7.l2, Integer.valueOf(i4), Boolean.TRUE);
                                break;
                        }
                    }
                });
                if (g11.a) {
                    yc4.b("cant init encoder");
                    return;
                }
                return;
            }
            this.e1 = false;
            this.f1 = new AudioRecord(0, this.B1, 16, 2, this.A1);
            System.currentTimeMillis();
            this.l1 = 0L;
            this.m1 = 0;
            this.w1 = 0L;
            this.n1 = j;
            this.p1 = j3;
            this.q1 = i87Var;
            this.o1 = y57Var != null ? y57.b2(this.i1, y57Var.k, false, false) : 0L;
            this.i1 = i;
            this.r1 = y57Var2;
            this.s1 = y57Var;
            this.t1 = storyItem;
            this.u1 = n7aVar;
            this.z1.rewind();
            this.f1.startRecording();
            this.N1.c(this.P1);
            final byte b4 = 3;
            gl.d3(new Runnable(this) { // from class: mo6
                public final /* synthetic */ MediaController b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b32 = b4;
                    int i4 = i3;
                    int i5 = i;
                    MediaController mediaController = this.b;
                    switch (b32) {
                        case 0:
                            String[] strArr = MediaController.W1;
                            mediaController.M1 = null;
                            ep7.f(i5).k(ep7.m2, Integer.valueOf(i4));
                            break;
                        case 1:
                            String[] strArr2 = MediaController.W1;
                            mediaController.M1 = null;
                            ep7.f(i5).k(ep7.m2, Integer.valueOf(i4));
                            break;
                        case 2:
                            String[] strArr3 = MediaController.W1;
                            mediaController.M1 = null;
                            ep7.f(i5).k(ep7.m2, Integer.valueOf(i4));
                            break;
                        default:
                            String[] strArr4 = MediaController.W1;
                            mediaController.M1 = null;
                            ep7.f(i5).k(ep7.l2, Integer.valueOf(i4), Boolean.TRUE);
                            break;
                    }
                }
            });
        } catch (Exception e) {
            yc4.g(e, true);
            this.g1 = null;
            stopRecord();
            t60.b(this.k1);
            this.k1.delete();
            this.k1 = null;
            File file2 = this.j1;
            if (file2 != null) {
                file2.delete();
                this.j1 = null;
            }
            try {
                this.f1.release();
                this.f1 = null;
            } catch (Exception e3) {
                yc4.g(e3, true);
            }
            m0(false);
            final byte b5 = 2;
            gl.d3(new Runnable(this) { // from class: mo6
                public final /* synthetic */ MediaController b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b32 = b5;
                    int i4 = i3;
                    int i5 = i;
                    MediaController mediaController = this.b;
                    switch (b32) {
                        case 0:
                            String[] strArr = MediaController.W1;
                            mediaController.M1 = null;
                            ep7.f(i5).k(ep7.m2, Integer.valueOf(i4));
                            break;
                        case 1:
                            String[] strArr2 = MediaController.W1;
                            mediaController.M1 = null;
                            ep7.f(i5).k(ep7.m2, Integer.valueOf(i4));
                            break;
                        case 2:
                            String[] strArr3 = MediaController.W1;
                            mediaController.M1 = null;
                            ep7.f(i5).k(ep7.m2, Integer.valueOf(i4));
                            break;
                        default:
                            String[] strArr4 = MediaController.W1;
                            mediaController.M1 = null;
                            ep7.f(i5).k(ep7.l2, Integer.valueOf(i4), Boolean.TRUE);
                            break;
                    }
                }
            });
        }
    }

    public final /* synthetic */ void O(File file, File file2, final TLRPC.TL_document tL_document, final int i, final boolean z, final int i3, final boolean z2) {
        stopRecord();
        final File M = M(file, file2, tL_document);
        if (M == null) {
            if (g11.a) {
                yc4.b("stop recording recordingAudioFileToSend == null in queue");
                return;
            }
            return;
        }
        if (g11.a) {
            yc4.b("stop recording internal in queue " + M.exists() + " " + M.length());
        }
        gl.d3(new Runnable() { // from class: to6
            @Override // java.lang.Runnable
            public final void run() {
                boolean z3;
                char c;
                byte b;
                String str;
                String[] strArr = MediaController.W1;
                MediaController mediaController = MediaController.this;
                mediaController.getClass();
                boolean z4 = g11.a;
                File file3 = M;
                if (z4) {
                    yc4.b("stop recording internal ".concat(file3.exists() + " " + file3.length() + "  recordTimeCount " + mediaController.l1 + " writedFrames" + mediaController.m1));
                }
                if (!file3.exists()) {
                    yc4.g(new RuntimeException("file not found :( recordTimeCount " + mediaController.l1 + " writedFrames" + mediaController.m1), true);
                }
                ot6.d0(mediaController.i1).E1(mediaController.n1, mediaController.o1, null);
                int currentTime = ConnectionsManager.getInstance(mediaController.i1).getCurrentTime();
                TLRPC.TL_document tL_document2 = tL_document;
                tL_document2.date = currentTime;
                tL_document2.size = (int) file3.length();
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                tL_documentAttributeAudio.voice = true;
                byte[] waveform = MediaController.getWaveform(file3.getAbsolutePath());
                tL_documentAttributeAudio.waveform = waveform;
                if (waveform != null) {
                    tL_documentAttributeAudio.flags |= 4;
                }
                long j = mediaController.l1;
                tL_documentAttributeAudio.duration = j / 1000.0d;
                tL_document2.attributes.clear();
                tL_document2.attributes.add(tL_documentAttributeAudio);
                if (j > 700) {
                    byte b3 = i;
                    if (b3 == 1) {
                        c = 1;
                        b = 2;
                        z3 = false;
                        caa f = caa.f(tL_document2, null, file3.getAbsolutePath(), mediaController.n1, mediaController.r1, mediaController.s1, null, null, null, null, z, i3, 0, z2 ? Integer.MAX_VALUE : 0, null, null, false);
                        f.R = mediaController.p1;
                        f.T = mediaController.q1;
                        f.H = mediaController.t1;
                        f.K = mediaController.u1;
                        f.Q = 0L;
                        eaa.B(mediaController.i1).q0(f);
                    } else {
                        c = 1;
                        b = 2;
                        z3 = false;
                    }
                    ep7 f3 = ep7.f(mediaController.i1);
                    Integer valueOf = Integer.valueOf(mediaController.h1);
                    if (b3 == b) {
                        str = file3.getAbsolutePath();
                    } else {
                        tL_document2 = null;
                        str = null;
                    }
                    Object[] objArr = new Object[3];
                    objArr[z3 ? 1 : 0] = valueOf;
                    objArr[c] = tL_document2;
                    objArr[b] = str;
                    f3.k(ep7.s2, objArr);
                } else {
                    z3 = false;
                    ep7.f(mediaController.i1).k(ep7.t2, Integer.valueOf(mediaController.h1), Boolean.FALSE, Integer.valueOf((int) j));
                    t60.b(file3);
                    file3.delete();
                }
                mediaController.c0(z3);
            }
        });
    }

    public final /* synthetic */ void P(boolean z) {
        stopRecord();
        TLRPC.TL_document tL_document = this.g1;
        File M = M(this.j1, this.k1, tL_document);
        if (tL_document == null || M == null) {
            return;
        }
        gl.d3(new kg((Object) this, (Object) M, z, (Object) tL_document, (byte) 24));
    }

    public final void Q() {
        this.j1 = this.k1;
        ap6 ap6Var = new ap6(tc4.A(1), System.currentTimeMillis() + "_" + tc4.s(null, this.g1), (byte) 1);
        this.k1 = ap6Var;
        if (startRecord(ap6Var.getPath(), this.B1) != 0) {
            gl.d3(new ho6(this, (byte) 7));
            return;
        }
        gl.d3(new ho6(this, (byte) 6));
        if (g11.a) {
            yc4.b("cant resume audio encoder");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S() {
        y57 y57Var;
        int i;
        long j;
        long j3;
        long j4;
        TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal;
        xd7 xd7Var = this.R0;
        if (xd7Var != null) {
            xd7Var.b();
            return;
        }
        if (this.Y0 || (y57Var = this.v0) == null || y57Var.r1 || fg3.B(y57.B0(y57Var.k)) || (i = this.a1) == 0) {
            return;
        }
        sp6 sp6Var = this.D0;
        byte b = 0;
        if (sp6Var == null) {
            boolean[] zArr = this.X0;
            boolean z = zArr[0];
            int[] iArr = this.c1;
            if (!z) {
                this.Y0 = true;
                ot6.d0(k5.a(this.v0.K1).a).Q0(y57.B0(this.v0.k), 50, iArr[0], 0, 4, this.b1, 1, this.a1, 0, null, null);
                return;
            } else {
                if (this.Z0 == 0 || zArr[1]) {
                    return;
                }
                this.Y0 = true;
                ot6.d0(k5.a(this.v0.K1).a).Q0(this.Z0, 50, iArr[0], 0, 4, 0L, 1, this.a1, 0, null, null);
                return;
            }
        }
        if (sp6Var.g) {
            return;
        }
        ArrayList arrayList = this.S0;
        if (arrayList.isEmpty()) {
            return;
        }
        int i3 = ((y57) arrayList.get(0)).K1;
        if (this.D0.c != 0) {
            TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
            sp6 sp6Var2 = this.D0;
            tL_messages_search.q = sp6Var2.a;
            tL_messages_search.limit = 20;
            mi4 mi4Var = sp6Var2.b;
            tL_messages_search.filter = mi4Var == null ? new TLRPC.TL_inputMessagesFilterEmpty() : mi4Var.e;
            tL_messages_search.peer = ce7.s1(k5.a(i3).a).j1(this.D0.c);
            tL_messages_search.offset_id = ((y57) b00.g(1, arrayList)).e1();
            sp6 sp6Var3 = this.D0;
            long j5 = sp6Var3.d;
            if (j5 > 0) {
                tL_messages_search.min_date = (int) (j5 / 1000);
            }
            long j6 = sp6Var3.e;
            tL_messages_searchGlobal = tL_messages_search;
            if (j6 > 0) {
                tL_messages_search.min_date = (int) (j6 / 1000);
                tL_messages_searchGlobal = tL_messages_search;
            }
        } else {
            TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = new TLRPC.TL_messages_searchGlobal();
            tL_messages_searchGlobal2.limit = 20;
            sp6 sp6Var4 = this.D0;
            tL_messages_searchGlobal2.q = sp6Var4.a;
            tL_messages_searchGlobal2.filter = sp6Var4.b.e;
            y57 y57Var2 = (y57) b00.g(1, arrayList);
            tL_messages_searchGlobal2.offset_id = y57Var2.e1();
            sp6 sp6Var5 = this.D0;
            tL_messages_searchGlobal2.offset_rate = sp6Var5.h;
            tL_messages_searchGlobal2.flags |= 1;
            tL_messages_searchGlobal2.folder_id = sp6Var5.i ? 1 : 0;
            TLRPC.Peer peer = y57Var2.k.peer_id;
            long j7 = peer.channel_id;
            if (j7 == 0) {
                j7 = peer.chat_id;
                if (j7 == 0) {
                    j = peer.user_id;
                    tL_messages_searchGlobal2.offset_peer = ce7.s1(i3).j1(j);
                    sp6 sp6Var6 = this.D0;
                    j3 = sp6Var6.d;
                    if (j3 > 0) {
                        tL_messages_searchGlobal2.min_date = (int) (j3 / 1000);
                    }
                    j4 = sp6Var6.e;
                    tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    if (j4 > 0) {
                        tL_messages_searchGlobal2.min_date = (int) (j4 / 1000);
                        tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    }
                }
            }
            j = -j7;
            tL_messages_searchGlobal2.offset_peer = ce7.s1(i3).j1(j);
            sp6 sp6Var62 = this.D0;
            j3 = sp6Var62.d;
            if (j3 > 0) {
            }
            j4 = sp6Var62.e;
            tL_messages_searchGlobal = tL_messages_searchGlobal2;
            if (j4 > 0) {
            }
        }
        this.Y0 = true;
        ConnectionsManager.getInstance(i3).sendRequest(tL_messages_searchGlobal, new qo6(this, i, i3, b));
    }

    public final boolean V(y57 y57Var, boolean z) {
        if ((this.j0 != null || this.F0 != null) && y57Var != null && this.v0 != null && K(y57Var)) {
            E0();
            try {
                if (this.j0 == null) {
                    bic bicVar = this.F0;
                    if (bicVar != null) {
                        bicVar.f0();
                    }
                } else if (!z || fo.w() || y57.Q4(this.v0.k) || this.v0.L0() * (1.0f - this.v0.b0) <= 1.0d || !LaunchActivity.G1) {
                    this.j0.f0();
                } else {
                    ValueAnimator valueAnimator = this.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllUpdateListeners();
                        this.R1.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                    this.R1 = ofFloat;
                    ofFloat.addUpdateListener(this.S1);
                    this.R1.setDuration(300L);
                    this.R1.addListener(new yd5((Object) this, (byte) 14));
                    this.R1.start();
                }
                this.h0 = true;
                ep7.f(this.v0.K1).k(ep7.g2, Integer.valueOf(this.v0.e1()));
                try {
                    fo.b(1);
                    if (!this.U1) {
                        if (th2.t().w()) {
                            th2.t().T(x());
                        }
                        fo.z(false);
                    }
                    return true;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return true;
                }
            } catch (Exception e3) {
                yc4.g(e3, true);
                this.h0 = false;
            }
        }
        return false;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(45:10|(1:14)|15|(6:17|(6:21|(1:310)(1:27)|28|29|(1:31)|32)|312|29|(0)|32)(1:317)|33|(1:309)(1:37)|39|(1:41)(1:308)|42|(4:44|(1:306)(2:48|(1:50))|52|(4:56|57|58|(19:77|(1:79)(1:304)|80|(1:82)|83|(12:253|(2:255|(8:302|(1:301)(1:263)|(1:265)|266|(1:300)(2:270|(1:272))|(3:274|(1:277)|278)(4:292|293|(1:295)|296)|279|(6:281|(1:283)(1:290)|284|(1:286)|287|(1:289))(1:291)))(1:303)|259|(1:261)|301|(0)|266|(1:268)|300|(0)(0)|279|(0)(0))(17:86|87|88|(3:90|(1:93)|94)(3:235|(1:237)|238)|95|96|(6:98|(3:102|(1:106)|107)|108|(1:110)|111|(1:113))(4:218|219|220|(4:224|(1:228)|229|(1:231)))|114|(1:116)|117|(2:215|(1:217))(8:123|(7:125|(1:127)|128|(1:130)|131|(1:133)|134)|214|128|(0)|131|(0)|134)|135|(1:139)|140|(1:142)(1:213)|143|(3:145|(1:147)|148)(1:212))|149|(1:151)|152|(1:160)|161|(4:198|199|(5:201|(1:203)|204|(1:206)|207)|209)(2:163|(3:186|187|(4:189|(1:191)|192|(1:194))))|165|(3:167|168|169)(1:185)|170|171|172|(3:174|(1:176)|177)|179)(6:63|(1:65)|66|(3:68|69|70)(1:76)|71|72)))(1:307)|305|57|58|(1:60)|77|(0)(0)|80|(0)|83|(0)|253|(0)(0)|259|(0)|301|(0)|266|(0)|300|(0)(0)|279|(0)(0)|149|(0)|152|(4:154|156|158|160)|161|(0)(0)|165|(0)(0)|170|171|172|(0)|179) */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0853, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0854, code lost:
    
        yc4.f(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x0128, code lost:
    
        if (r43.V1 == null) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x017d, code lost:
    
        if (r4 == false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01b2, code lost:
    
        if (r44.B() != false) goto L104;
     */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0475 A[Catch: Exception -> 0x0505, TryCatch #6 {Exception -> 0x0505, blocks: (B:88:0x0292, B:90:0x02b8, B:93:0x02be, B:94:0x02c8, B:95:0x036a, B:98:0x0372, B:100:0x0378, B:102:0x0385, B:106:0x039d, B:107:0x03a1, B:108:0x03a3, B:110:0x03af, B:111:0x03bf, B:113:0x03c4, B:114:0x0424, B:116:0x042a, B:117:0x0432, B:119:0x0438, B:121:0x043e, B:123:0x0448, B:125:0x044c, B:127:0x0452, B:128:0x045e, B:130:0x0475, B:131:0x047a, B:134:0x0488, B:135:0x04a1, B:137:0x04a7, B:139:0x04ab, B:140:0x04b3, B:143:0x04bc, B:145:0x04ca, B:147:0x04ce, B:148:0x04d6, B:212:0x04fc, B:214:0x0455, B:215:0x0497, B:217:0x049b, B:220:0x03d3, B:222:0x03dd, B:224:0x03ea, B:228:0x0402, B:229:0x0406, B:231:0x0414, B:234:0x03d0, B:235:0x02d6, B:237:0x033b, B:238:0x033e, B:219:0x03c8), top: B:87:0x0292, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x06fe  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x07a3  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x080a  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0836 A[Catch: Exception -> 0x0853, TryCatch #8 {Exception -> 0x0853, blocks: (B:172:0x082f, B:174:0x0836, B:176:0x0840, B:177:0x084b), top: B:171:0x082f }] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0820  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x073f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0569  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0587  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x05d4  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x05f6  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x06b0  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x06e7  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0610 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0581  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x024b  */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v50, types: [bic, y57] */
    /* JADX WARN: Type inference failed for: r2v51 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean W(final y57 y57Var) {
        boolean z;
        long j;
        boolean z2;
        File file;
        final File N;
        float f;
        boolean z3;
        boolean z4;
        boolean I3;
        ix ixVar;
        boolean G4;
        boolean z5;
        String str;
        File file2;
        boolean z6;
        boolean g4;
        bic bicVar;
        PowerManager.WakeLock wakeLock;
        ?? r2;
        pp6 pp6Var;
        TLRPC.TL_inputDocument tL_inputDocument;
        byte[] bArr;
        boolean z7;
        int i = ep7.e2;
        int i3 = ep7.g2;
        if (y57Var == null) {
            return false;
        }
        i();
        final byte b = 1;
        if (!(this.j0 == null && this.F0 == null) && K(y57Var)) {
            if (this.h0 && ((this.j0 != null || this.F0 != null) && this.v0 != null && K(y57Var))) {
                try {
                    A0(this.v0);
                    ValueAnimator valueAnimator = this.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        this.R1.cancel();
                    }
                    if (y57.Q4(y57Var.k) || y57Var.g4()) {
                        this.Q1 = 1.0f;
                        q0();
                    } else {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Q1, 1.0f);
                        this.R1 = ofFloat;
                        ofFloat.addUpdateListener(this.S1);
                        this.R1.setDuration(300L);
                        this.R1.start();
                    }
                    bic bicVar2 = this.j0;
                    if (bicVar2 != null) {
                        bicVar2.g0();
                    } else {
                        bic bicVar3 = this.F0;
                        if (bicVar3 != null) {
                            bicVar3.g0();
                        }
                    }
                    e(y57Var);
                    this.h0 = false;
                    ep7.f(this.v0.K1).k(i3, Integer.valueOf(this.v0.e1()));
                    try {
                        fo.b(1);
                        if (!this.U1) {
                            fo.z(true);
                        }
                    } catch (Exception e) {
                        yc4.g(e, true);
                    }
                } catch (Exception e3) {
                    yc4.g(e3, true);
                }
            }
            if (!kha.k(true)) {
                B0(this.s);
            }
            return true;
        }
        if (!y57Var.N3() && y57Var.k.media_unread) {
            ce7.s1(y57Var.K1).z3(y57Var);
        }
        boolean z8 = !this.C0;
        y57 y57Var2 = this.v0;
        if (y57Var2 != null) {
            if ((y57Var2.I3() && y57.Q4(y57Var.k)) || y57Var.g4() || y57.K4(y57Var.k)) {
                y57 y57Var3 = this.v0;
                if (y57Var3 != null && y57Var3.I3() && !this.S0.isEmpty()) {
                    this.V1 = new up6(this.v0);
                }
                z7 = true;
                if (!this.C0) {
                    this.v0.F5();
                    ep7.f(this.v0.K1).k(i, Integer.valueOf(this.v0.e1()), 0);
                }
                z = z7;
                z8 = false;
            }
            z7 = false;
            if (!this.C0) {
            }
            z = z7;
            z8 = false;
        } else {
            z = false;
        }
        m(z8, false, false, false);
        this.o0 = null;
        this.p0 = 0L;
        this.C0 = false;
        this.u0 = 0.0f;
        String str2 = y57Var.k.attachPath;
        if (str2 == null || str2.length() <= 0) {
            j = 0;
            z2 = false;
        } else {
            j = 0;
            file = new File(y57Var.k.attachPath);
            z2 = file.exists();
        }
        file = null;
        if (file != null) {
            N = file;
        } else {
            tc4.H(y57Var.K1);
            N = tc4.N(y57Var.k, false, true);
        }
        if (kha.x0) {
            if (y57Var.I3() || y57Var.g4()) {
                f = 0.0f;
            } else {
                f = 0.0f;
                if (y57.K4(y57Var.k)) {
                }
            }
            if (!y57Var.P5() && !fg3.B(y57Var.A0())) {
                z3 = true;
                if (N == file && !(z2 = N.exists()) && !z3) {
                    tc4.H(y57Var.K1).Y(y57Var.F0(), y57Var, 0, y57Var.P5() ? 2 : 0);
                    this.B0 = true;
                    this.h0 = false;
                    this.E0 = null;
                    this.v0 = y57Var;
                    if (c()) {
                        try {
                            a.b.startService(new Intent(a.b, (Class<?>) MusicPlayerService.class));
                        } catch (Throwable th) {
                            yc4.f(th);
                        }
                    } else {
                        a.b.stopService(new Intent(a.b, (Class<?>) MusicPlayerService.class));
                    }
                    ep7.f(this.v0.K1).k(i3, Integer.valueOf(this.v0.e1()));
                    return true;
                }
                z4 = z2;
                this.B0 = false;
                I3 = y57Var.I3();
                int i4 = y57Var.K1;
                if (I3) {
                    h(i4);
                } else {
                    g(i4);
                }
                ixVar = this.M0;
                if (ixVar != null) {
                    this.N0 = false;
                    ixVar.setDrawingReady(false);
                }
                G4 = y57Var.G4();
                z5 = z;
                if (!y57Var.g4() || G4) {
                    File file3 = file;
                    tc4.H(y57Var.K1).d0(y57Var.F0(), true);
                    this.G0 = false;
                    if (G4) {
                        str = "tg://";
                        file2 = N;
                    } else {
                        str = "tg://";
                        file2 = N;
                        if (y57Var.k.peer_id.channel_id != j || y57Var.b0 > 0.1f) {
                            z6 = false;
                            int[] iArr = (G4 || y57Var.L0() > 30.0d) ? null : new int[]{1};
                            if (!z5) {
                                n();
                            }
                            bic bicVar4 = new bic();
                            this.F0 = bicVar4;
                            bicVar4.r0(false);
                            int i5 = this.n0 + 1;
                            this.n0 = i5;
                            final File file4 = file2;
                            String str3 = str;
                            this.F0.K = new gp6(this, i5, y57Var, iArr, z6);
                            this.Q0 = false;
                            if (this.I0 == null || !ce7.s1(y57Var.K1).t2(y57Var.A0(), y57Var.r1)) {
                                x0(null);
                            } else {
                                TextureView textureView = this.H0;
                                if (textureView != null) {
                                    this.F0.z0(textureView);
                                }
                            }
                            if (z4) {
                                if (!y57Var.z0 && file4 != file3) {
                                    final byte b3 = 0;
                                    gl.d3(new Runnable() { // from class: uo6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b4 = b3;
                                            File file5 = file4;
                                            y57 y57Var4 = y57Var;
                                            switch (b4) {
                                                case 0:
                                                    String[] strArr = MediaController.W1;
                                                    ep7.f(y57Var4.K1).k(ep7.Y1, tc4.s(null, y57Var4.F0()), file5);
                                                    break;
                                                default:
                                                    String[] strArr2 = MediaController.W1;
                                                    ep7.f(y57Var4.K1).k(ep7.Y1, tc4.s(null, y57Var4.F0()), file5);
                                                    break;
                                            }
                                        }
                                    });
                                }
                                this.F0.i0(Uri.fromFile(file4), "other");
                            } else {
                                try {
                                    int G = tc4.H(y57Var.K1).G(y57Var);
                                    TLRPC.Document F0 = y57Var.F0();
                                    StringBuilder sb = new StringBuilder("?account=");
                                    sb.append(y57Var.K1);
                                    sb.append("&id=");
                                    sb.append(F0.id);
                                    sb.append("&hash=");
                                    sb.append(F0.access_hash);
                                    sb.append("&dc=");
                                    sb.append(F0.dc_id);
                                    sb.append("&size=");
                                    sb.append(F0.size);
                                    sb.append("&mime=");
                                    sb.append(URLEncoder.encode(F0.mime_type, "UTF-8"));
                                    sb.append("&rid=");
                                    sb.append(G);
                                    sb.append("&name=");
                                    sb.append(URLEncoder.encode(tc4.C(F0), "UTF-8"));
                                    sb.append("&reference=");
                                    byte[] bArr2 = F0.file_reference;
                                    if (bArr2 == null) {
                                        bArr2 = new byte[0];
                                    }
                                    sb.append(Utilities.f(bArr2));
                                    this.F0.i0(Uri.parse(str3 + y57Var.S0() + sb.toString()), "other");
                                } catch (Exception e4) {
                                    yc4.f(e4);
                                }
                            }
                            g4 = y57Var.g4();
                            bic bicVar5 = this.F0;
                            if (g4) {
                                bicVar5.w0(this.M ? 0 : 3);
                                if (Math.abs(this.q0 - 1.0f) > 0.001f) {
                                    this.F0.u0(Math.round(this.q0 * 10.0f) / 10.0f);
                                }
                                float f3 = y57Var.c0;
                                if (f3 >= f) {
                                    this.u0 = f3;
                                    y57Var.b0 = f3;
                                    y57Var.c0 = -1.0f;
                                }
                            } else {
                                bicVar5.w0(3);
                            }
                        }
                    }
                    z6 = true;
                    if (G4) {
                    }
                    if (!z5) {
                    }
                    bic bicVar42 = new bic();
                    this.F0 = bicVar42;
                    bicVar42.r0(false);
                    int i52 = this.n0 + 1;
                    this.n0 = i52;
                    final File file42 = file2;
                    String str32 = str;
                    this.F0.K = new gp6(this, i52, y57Var, iArr, z6);
                    this.Q0 = false;
                    if (this.I0 == null) {
                    }
                    x0(null);
                    if (z4) {
                    }
                    g4 = y57Var.g4();
                    bic bicVar52 = this.F0;
                    if (g4) {
                    }
                } else {
                    o();
                    try {
                        bic bicVar6 = new bic();
                        this.j0 = bicVar6;
                        int i6 = this.n0 + 1;
                        this.n0 = i6;
                        bicVar6.K = new wo6(this, i6, y57Var, (byte) 0);
                        bicVar6.L = new rlf((byte) 21);
                        if (z4) {
                            if (!y57Var.z0 && N != file) {
                                gl.d3(new Runnable() { // from class: uo6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b;
                                        File file5 = N;
                                        y57 y57Var4 = y57Var;
                                        switch (b4) {
                                            case 0:
                                                String[] strArr = MediaController.W1;
                                                ep7.f(y57Var4.K1).k(ep7.Y1, tc4.s(null, y57Var4.F0()), file5);
                                                break;
                                            default:
                                                String[] strArr2 = MediaController.W1;
                                                ep7.f(y57Var4.K1).k(ep7.Y1, tc4.s(null, y57Var4.F0()), file5);
                                                break;
                                        }
                                    }
                                });
                            }
                            this.j0.i0(Uri.fromFile(N), "other");
                            this.m0 = false;
                        } else {
                            int G2 = tc4.H(y57Var.K1).G(y57Var);
                            TLRPC.Document F02 = y57Var.F0();
                            StringBuilder sb2 = new StringBuilder("?account=");
                            sb2.append(y57Var.K1);
                            sb2.append("&id=");
                            sb2.append(F02.id);
                            sb2.append("&hash=");
                            sb2.append(F02.access_hash);
                            sb2.append("&dc=");
                            sb2.append(F02.dc_id);
                            sb2.append("&size=");
                            sb2.append(F02.size);
                            sb2.append("&mime=");
                            sb2.append(URLEncoder.encode(F02.mime_type, "UTF-8"));
                            sb2.append("&rid=");
                            sb2.append(G2);
                            sb2.append("&name=");
                            sb2.append(URLEncoder.encode(tc4.C(F02), "UTF-8"));
                            sb2.append("&reference=");
                            byte[] bArr3 = F02.file_reference;
                            if (bArr3 == null) {
                                bArr3 = new byte[0];
                            }
                            sb2.append(Utilities.f(bArr3));
                            this.j0.i0(Uri.parse("tg://" + y57Var.S0() + sb2.toString()), "other");
                            this.m0 = true;
                        }
                        if (y57Var.O4()) {
                            String S0 = y57Var.S0();
                            if (S0 != null && y57Var.L0() >= 300.0d) {
                                float f4 = a.b.getSharedPreferences("media_saved_pos", 0).getFloat(S0, -1.0f);
                                if (f4 > f && f4 < 0.99f) {
                                    this.u0 = f4;
                                    y57Var.b0 = f4;
                                }
                                this.o0 = S0;
                            }
                            if (Math.abs(this.q0 - 1.0f) > 0.001f) {
                                this.j0.u0(Math.round(this.q0 * 10.0f) / 10.0f);
                            }
                            this.E0 = null;
                            if (!z5) {
                                n();
                            }
                        } else {
                            try {
                                this.E0 = g00.a(N);
                            } catch (Exception e5) {
                                yc4.f(e5);
                            }
                            String S02 = y57Var.S0();
                            if (!TextUtils.isEmpty(S02) && y57Var.L0() >= 600.0d) {
                                float f5 = a.b.getSharedPreferences("media_saved_pos", 0).getFloat(S02, -1.0f);
                                if (f5 > f && f5 < 0.999f) {
                                    this.u0 = f5;
                                    y57Var.b0 = f5;
                                }
                                this.o0 = S02;
                                if (Math.abs(this.r0 - 1.0f) > 0.001f) {
                                    this.j0.u0(Math.round(this.r0 * 10.0f) / 10.0f);
                                }
                            }
                        }
                        float f6 = y57Var.c0;
                        if (f6 >= f) {
                            this.u0 = f6;
                            y57Var.b0 = f6;
                            y57Var.c0 = -1.0f;
                        }
                        if (!y57Var.I3() || y57Var.F0() == null || fg3.B(y57Var.A0())) {
                            pp6 pp6Var2 = this.x0;
                            if (pp6Var2 != null) {
                                pp6Var2.a();
                                this.x0 = null;
                            }
                        } else {
                            pp6 pp6Var3 = this.x0;
                            if (pp6Var3 != null) {
                                if (pp6Var3.a != y57Var.K1) {
                                    pp6Var3.a();
                                }
                                TLRPC.Document F03 = y57Var.F0();
                                tL_inputDocument = new TLRPC.TL_inputDocument();
                                tL_inputDocument.id = F03.id;
                                tL_inputDocument.access_hash = F03.access_hash;
                                bArr = F03.file_reference;
                                tL_inputDocument.file_reference = bArr;
                                if (bArr == null) {
                                    tL_inputDocument.file_reference = new byte[0];
                                }
                                pp6 pp6Var4 = this.x0;
                                gl.r(pp6Var4.e);
                                if (tL_inputDocument.id == j) {
                                    tL_inputDocument = null;
                                }
                                pp6Var4.b = tL_inputDocument;
                                pp6Var4.c = -9223372036854775807L;
                                pp6Var4.d.clear();
                            }
                            this.x0 = new pp6(y57Var.K1);
                            TLRPC.Document F032 = y57Var.F0();
                            tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_inputDocument.id = F032.id;
                            tL_inputDocument.access_hash = F032.access_hash;
                            bArr = F032.file_reference;
                            tL_inputDocument.file_reference = bArr;
                            if (bArr == null) {
                            }
                            pp6 pp6Var42 = this.x0;
                            gl.r(pp6Var42.e);
                            if (tL_inputDocument.id == j) {
                            }
                            pp6Var42.b = tL_inputDocument;
                            pp6Var42.c = -9223372036854775807L;
                            pp6Var42.d.clear();
                        }
                        b74 b74Var = this.j0.d;
                        if (b74Var != null && (pp6Var = this.x0) != null) {
                            b74Var.y(new op6(pp6Var, b74Var));
                        }
                        this.j0.w0(this.M ? 0 : 3);
                        this.j0.g0();
                        if (y57Var.O4()) {
                            this.Q1 = 1.0f;
                            q0();
                        } else {
                            ValueAnimator valueAnimator2 = this.R1;
                            if (valueAnimator2 != null) {
                                valueAnimator2.removeAllListeners();
                                this.R1.cancel();
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.Q1, 1.0f);
                            this.R1 = ofFloat2;
                            ofFloat2.addUpdateListener(this.S1);
                            this.R1.setDuration(300L);
                            this.R1.start();
                        }
                    } catch (Exception e6) {
                        yc4.f(e6);
                        ep7 f7 = ep7.f(y57Var.K1);
                        y57 y57Var4 = this.v0;
                        f7.k(i3, Integer.valueOf(y57Var4 != null ? y57Var4.e1() : 0));
                        if (this.j0 == null) {
                            return false;
                        }
                        pp6 pp6Var5 = this.x0;
                        if (pp6Var5 != null) {
                            pp6Var5.a();
                            r2 = 0;
                            this.x0 = null;
                        } else {
                            r2 = 0;
                        }
                        this.j0.l0();
                        this.j0 = r2;
                        pqb.L1(this.v0);
                        this.h0 = false;
                        this.v0 = r2;
                        this.B0 = false;
                        return false;
                    }
                }
                e(y57Var);
                q0();
                this.h0 = false;
                this.v0 = y57Var;
                if (!kha.k(true)) {
                    B0(this.s);
                }
                if (!a.x && (wakeLock = this.d) != null && !wakeLock.isHeld() && !this.v0.O4()) {
                    this.v0.g4();
                }
                A0(this.v0);
                ep7.f(y57Var.K1).k(ep7.h2, y57Var, y57Var2);
                bicVar = this.F0;
                if (bicVar == null) {
                    try {
                        if (this.v0.b0 != f) {
                            long U = bicVar.U();
                            if (U == -9223372036854775807L) {
                                U = ((long) this.v0.L0()) * 1000;
                            }
                            y57 y57Var5 = this.v0;
                            int i7 = (int) (U * y57Var5.b0);
                            int i8 = y57Var5.d0;
                            if (i8 != 0) {
                                y57Var5.d0 = 0;
                                i7 = i8;
                            }
                            this.F0.o0(i7);
                        }
                    } catch (Exception e7) {
                        y57 y57Var6 = this.v0;
                        y57Var6.b0 = f;
                        y57Var6.i0 = 0;
                        ep7.f(y57Var.K1).k(i, Integer.valueOf(this.v0.e1()), 0);
                        yc4.f(e7);
                    }
                    this.F0.g0();
                } else {
                    bic bicVar7 = this.j0;
                    if (bicVar7 != null) {
                        try {
                            if (this.v0.b0 != 0.0f) {
                                long U2 = bicVar7.U();
                                if (U2 == -9223372036854775807L) {
                                    U2 = ((long) this.v0.L0()) * 1000;
                                }
                                long j3 = (int) (U2 * this.v0.b0);
                                this.j0.o0(j3);
                                if (!this.U1) {
                                    fo.x(j3);
                                }
                            }
                        } catch (Exception e8) {
                            this.v0.F5();
                            ep7.f(y57Var.K1).k(i, Integer.valueOf(this.v0.e1()), 0);
                            yc4.f(e8);
                        }
                    }
                }
                if (c()) {
                    a.b.stopService(new Intent(a.b, (Class<?>) MusicPlayerService.class));
                } else {
                    try {
                        a.b.startService(new Intent(a.b, (Class<?>) MusicPlayerService.class));
                    } catch (Throwable th2) {
                        yc4.f(th2);
                    }
                }
                fo.b(1);
                if (!this.U1) {
                    if (th2.t().w()) {
                        th2.t().T(x());
                    }
                    fo.z(true);
                }
                return true;
            }
        } else {
            f = 0.0f;
        }
        z3 = false;
        if (N == file) {
        }
        z4 = z2;
        this.B0 = false;
        I3 = y57Var.I3();
        int i42 = y57Var.K1;
        if (I3) {
        }
        ixVar = this.M0;
        if (ixVar != null) {
        }
        G4 = y57Var.G4();
        z5 = z;
        if (y57Var.g4()) {
        }
        File file32 = file;
        tc4.H(y57Var.K1).d0(y57Var.F0(), true);
        this.G0 = false;
        if (G4) {
        }
        z6 = true;
        if (G4) {
        }
        if (!z5) {
        }
        bic bicVar422 = new bic();
        this.F0 = bicVar422;
        bicVar422.r0(false);
        int i522 = this.n0 + 1;
        this.n0 = i522;
        final File file422 = file2;
        String str322 = str;
        this.F0.K = new gp6(this, i522, y57Var, iArr, z6);
        this.Q0 = false;
        if (this.I0 == null) {
        }
        x0(null);
        if (z4) {
        }
        g4 = y57Var.g4();
        bic bicVar522 = this.F0;
        if (g4) {
        }
        e(y57Var);
        q0();
        this.h0 = false;
        this.v0 = y57Var;
        if (!kha.k(true)) {
        }
        if (!a.x) {
            this.v0.g4();
        }
        A0(this.v0);
        ep7.f(y57Var.K1).k(ep7.h2, y57Var, y57Var2);
        bicVar = this.F0;
        if (bicVar == null) {
        }
        if (c()) {
        }
        fo.b(1);
        if (!this.U1) {
        }
        return true;
    }

    public final void X(int i) {
        int i3 = this.V0;
        if (i3 >= 0) {
            ArrayList arrayList = this.S0;
            if (i3 < arrayList.size()) {
                this.V0 = i;
                this.C0 = true;
                y57 y57Var = (y57) arrayList.get(i);
                if (this.v0 != null && !K(y57Var)) {
                    this.v0.F5();
                }
                W(y57Var);
            }
        }
    }

    public final void Y(boolean z) {
        int i;
        ArrayList arrayList = kha.J0 ? this.U0 : this.S0;
        if (z && (((i = kha.O0) == 2 || (i == 1 && arrayList.size() == 1)) && !this.W0)) {
            m(false, false, false, false);
            int i3 = this.V0;
            if (i3 < 0 || i3 >= arrayList.size()) {
                return;
            }
            y57 y57Var = (y57) arrayList.get(this.V0);
            y57Var.b0 = 0.0f;
            y57Var.i0 = 0;
            W(y57Var);
            return;
        }
        if (!J0(this.R0 != null ? !kha.K0 : kha.K0 ? 1 : -1, arrayList) || !z || kha.O0 != 0 || this.W0) {
            int i4 = this.V0;
            if (i4 < 0 || i4 >= arrayList.size()) {
                return;
            }
            y57 y57Var2 = this.v0;
            if (y57Var2 != null) {
                y57Var2.F5();
            }
            this.C0 = true;
            W((y57) arrayList.get(this.V0));
            return;
        }
        if (this.j0 != null) {
            pp6 pp6Var = this.x0;
            if (pp6Var != null) {
                pp6Var.a();
                this.x0 = null;
            }
            try {
                this.j0.l0();
            } catch (Exception e) {
                yc4.g(e, true);
            }
            this.j0 = null;
            pqb.L1(this.v0);
        } else {
            if (this.F0 == null) {
                return;
            }
            E();
            this.M0 = null;
            this.O0 = null;
            this.Q0 = false;
            this.H0 = null;
            this.F0.l0();
            this.F0 = null;
            try {
                this.K0.getWindow().clearFlags(128);
            } catch (Exception e3) {
                yc4.g(e3, true);
            }
            gl.r(this.d1);
            tc4.H(this.v0.K1).a0(this.v0.F0(), true, false);
        }
        E0();
        this.h0 = true;
        y57 y57Var3 = this.v0;
        y57Var3.b0 = 0.0f;
        y57Var3.i0 = 0;
        ep7.f(y57Var3.K1).k(ep7.e2, Integer.valueOf(this.v0.e1()), 0);
        ep7.f(this.v0.K1).k(ep7.g2, Integer.valueOf(this.v0.e1()));
    }

    public final void Z() {
        int i;
        ArrayList arrayList = kha.J0 ? this.U0 : this.S0;
        if (arrayList.isEmpty() || (i = this.V0) < 0 || i >= arrayList.size()) {
            return;
        }
        y57 y57Var = (y57) arrayList.get(this.V0);
        if (y57Var.i0 > 10) {
            l0(y57Var, 0.0f);
            return;
        }
        J0(this.R0 != null ? !kha.K0 : kha.K0 ? -1 : 1, arrayList);
        if (this.V0 < arrayList.size()) {
            this.C0 = true;
            W((y57) arrayList.get(this.V0));
        }
    }

    public final void a0(boolean z) {
        if (this.g1 != null) {
            I0(false);
            return;
        }
        if (!z) {
            G0(2, 0, false, false);
            return;
        }
        int currentAccount = this.s.getCurrentAccount();
        long a = this.s.a();
        cv1 cv1Var = this.s;
        y57 y57Var = cv1Var.m4;
        int classGuid = cv1Var.getClassGuid();
        cv1 cv1Var2 = this.s;
        n7a W6 = cv1Var2 != null ? cv1Var2.W6() : null;
        cv1 cv1Var3 = this.s;
        long j7 = cv1Var3 != null ? cv1Var3.j7() : 0L;
        cv1 cv1Var4 = this.s;
        C0(currentAccount, a, null, y57Var, null, classGuid, false, W6, j7, cv1Var4 != null ? cv1Var4.y5 : null);
    }

    public final void b() {
        y57 y57Var;
        ArrayList arrayList = this.S0;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        ArrayList arrayList3 = this.U0;
        arrayList3.clear();
        int i = this.V0;
        if (i < 0 || i >= arrayList.size()) {
            y57Var = null;
        } else {
            y57Var = (y57) arrayList.get(this.V0);
            arrayList2.remove(this.V0);
        }
        int size = arrayList2.size();
        for (int i3 = 0; i3 < size; i3++) {
            int nextInt = Utilities.b.nextInt(arrayList2.size());
            arrayList3.add((y57) arrayList2.get(nextInt));
            arrayList2.remove(nextInt);
        }
        if (y57Var != null) {
            arrayList3.add(y57Var);
            this.V0 = arrayList3.size() - 1;
        }
    }

    public final boolean b0() {
        m20 m20Var = this.L1;
        if (m20Var != null) {
            File file = (File) m20Var.b;
            t60.b(file);
            file.delete();
            d0();
            return true;
        }
        u20 u20Var = this.G1;
        if (u20Var == null || !u20Var.b()) {
            return false;
        }
        this.G1 = null;
        if (!u20Var.a()) {
            u20Var.b.o();
            u20Var.h = true;
        }
        d0();
        return true;
    }

    public final boolean c() {
        y57 y57Var = this.v0;
        if (y57Var != null) {
            return ((!y57Var.I3() && !y57.Q4(this.v0.k) && !this.v0.g4()) || this.v0.R4() || this.v0.f4()) ? false : true;
        }
        return false;
    }

    public final void c0(boolean z) {
        boolean z2 = this.W;
        zz zzVar = this.a;
        if (!z) {
            if (z2) {
                dr7.p0.abandonAudioFocus(zzVar);
                this.W = false;
                return;
            }
            return;
        }
        if (!z2 && kha.B0 && dr7.p0.requestAudioFocus(zzVar, 3, 2) == 1) {
            this.W = true;
        }
    }

    public final void d(y57 y57Var) {
        if (y57Var == null || this.c0.isEmpty()) {
            return;
        }
        for (int i = 0; i < this.c0.size(); i++) {
            wp6 wp6Var = (wp6) this.c0.get(i);
            y57 y57Var2 = wp6Var.a;
            if (y57Var2.T(y57Var) && y57Var2.K1 == y57Var.K1) {
                if (i == 0) {
                    synchronized (this.b) {
                        wp6Var.b.V = true;
                    }
                    return;
                } else {
                    this.a0.remove((wp6) this.c0.remove(i));
                    f(true);
                    return;
                }
            }
        }
    }

    public final void d0() {
        this.g1 = null;
        this.j1 = null;
        this.k1 = null;
        this.I1 = false;
        this.J1 = false;
        this.K1 = false;
        this.L1 = null;
        this.C1 = (byte) 0;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i3, Object... objArr) {
        xd7 xd7Var;
        y57 y57Var;
        ArrayList arrayList;
        int indexOf;
        int i4 = 0;
        if (i == ep7.Y1 || i == ep7.R1) {
            String str = (String) objArr[0];
            y57 y57Var2 = this.v0;
            if (y57Var2 != null && y57Var2.K1 == i3 && tc4.s(null, y57Var2.F0()).equals(str)) {
                if (this.B0) {
                    this.C0 = true;
                    W(this.v0);
                    return;
                } else {
                    if (this.E0 == null) {
                        try {
                            tc4.H(pdc.t0);
                            this.E0 = g00.a(tc4.N(this.v0.k, false, true));
                            return;
                        } catch (Exception e) {
                            yc4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
            }
            return;
        }
        if (i == ep7.v) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            long longValue = ((Long) objArr[1]).longValue();
            ArrayList arrayList2 = (ArrayList) objArr[0];
            y57 y57Var3 = this.v0;
            if (y57Var3 != null && longValue == y57Var3.k.peer_id.channel_id && arrayList2.contains(Integer.valueOf(y57Var3.e1()))) {
                m(true, true, false, false);
            }
            ArrayList arrayList3 = this.f0;
            if (arrayList3 == null || arrayList3.isEmpty() || longValue != ((y57) this.f0.get(0)).k.peer_id.channel_id) {
                return;
            }
            while (i4 < arrayList2.size()) {
                Integer num = (Integer) arrayList2.get(i4);
                y57 y57Var4 = (y57) this.g0.get(num.intValue());
                this.g0.remove(num.intValue());
                if (y57Var4 != null) {
                    this.f0.remove(y57Var4);
                }
                i4++;
            }
            return;
        }
        if (i == ep7.e0) {
            long longValue2 = ((Long) objArr[0]).longValue();
            y57 y57Var5 = this.v0;
            if (y57Var5 == null || y57.B0(y57Var5.k) != longValue2) {
                return;
            }
            m(false, true, false, false);
            return;
        }
        int i5 = ep7.K0;
        int[] iArr = this.c1;
        HashMap hashMap = this.T0;
        ArrayList arrayList4 = this.S0;
        if (i == i5) {
            long longValue3 = ((Long) objArr[0]).longValue();
            long longValue4 = ((Long) objArr[3]).longValue();
            y57 y57Var6 = this.v0;
            if (y57Var6 != null && y57Var6.I3() && y57.B0(this.v0.k) == longValue3 && this.b1 == longValue4 && !this.v0.r1) {
                ArrayList arrayList5 = (ArrayList) objArr[1];
                ArrayList arrayList6 = (ArrayList) objArr[2];
                arrayList4.addAll(0, arrayList5);
                arrayList4.addAll(arrayList6);
                int size = arrayList4.size();
                for (int i6 = 0; i6 < size; i6++) {
                    y57 y57Var7 = (y57) arrayList4.get(i6);
                    hashMap.put(Integer.valueOf(y57Var7.e1()), y57Var7);
                    iArr[0] = Math.min(iArr[0], y57Var7.e1());
                }
                y0();
                if (kha.J0) {
                    b();
                } else {
                    y57 y57Var8 = this.v0;
                    if (y57Var8 != null && (indexOf = arrayList4.indexOf(y57Var8)) >= 0) {
                        this.V0 = indexOf;
                    }
                }
                this.a1 = ConnectionsManager.generateClassGuid();
                return;
            }
            return;
        }
        int i7 = ep7.V;
        int i8 = ep7.L0;
        if (i == i7) {
            if (((Integer) objArr[3]).intValue() != this.a1 || this.v0 == null) {
                return;
            }
            long longValue5 = ((Long) objArr[0]).longValue();
            ((Integer) objArr[4]).getClass();
            ArrayList arrayList7 = (ArrayList) objArr[2];
            char c = longValue5 == this.Z0 ? (char) 1 : (char) 0;
            if (!arrayList7.isEmpty()) {
                this.X0[c] = ((Boolean) objArr[5]).booleanValue();
            }
            int i9 = 0;
            for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                y57 y57Var9 = (y57) arrayList7.get(i10);
                if (!y57Var9.R4() && !hashMap.containsKey(Integer.valueOf(y57Var9.e1()))) {
                    i9++;
                    arrayList4.add(0, y57Var9);
                    hashMap.put(Integer.valueOf(y57Var9.e1()), y57Var9);
                    iArr[c] = Math.min(iArr[c], y57Var9.e1());
                }
            }
            y0();
            int indexOf2 = arrayList4.indexOf(this.v0);
            if (indexOf2 >= 0) {
                this.V0 = indexOf2;
            }
            this.Y0 = false;
            if (kha.J0) {
                b();
            }
            if (i9 != 0) {
                ep7.f(this.v0.K1).k(i8, Integer.valueOf(i9));
                return;
            }
            return;
        }
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue() || (arrayList = this.f0) == null || arrayList.isEmpty() || ((Long) objArr[0]).longValue() != y57.B0(((y57) this.f0.get(0)).k)) {
                return;
            }
            ArrayList arrayList8 = (ArrayList) objArr[1];
            while (i4 < arrayList8.size()) {
                y57 y57Var10 = (y57) arrayList8.get(i4);
                if ((y57.Q4(y57Var10.k) || y57Var10.g4()) && !y57Var10.R4() && !y57Var10.f4() && (!this.e0 || (y57Var10.k.media_unread && !y57Var10.N3()))) {
                    this.f0.add(y57Var10);
                    this.g0.put(y57Var10.e1(), y57Var10);
                }
                i4++;
            }
            return;
        }
        if (i == ep7.K4) {
            bic bicVar = (bic) objArr[0];
            if (this.F0 == bicVar || this.j0 == bicVar) {
                return;
            }
            y57 y57Var11 = this.v0;
            if (y57Var11 != null && H(y57Var11) && !G() && (y57Var11.I3() || y57.Q4(y57Var11.k))) {
                this.i0 = true;
            }
            V(y57Var11, true);
            return;
        }
        if (i == ep7.W3 && (xd7Var = this.R0) != null && objArr[0] == xd7Var) {
            int size2 = xd7Var.c.size() - arrayList4.size();
            arrayList4.clear();
            arrayList4.addAll(this.R0.c);
            y0();
            if (kha.J0) {
                b();
            } else {
                y57 y57Var12 = this.v0;
                if (y57Var12 != null) {
                    int indexOf3 = arrayList4.indexOf(y57Var12);
                    if (indexOf3 >= 0) {
                        this.V0 = indexOf3;
                    } else {
                        int i11 = this.V0;
                        if (i11 < 0 || i11 >= arrayList4.size()) {
                            this.V0 = 0;
                        }
                        if (arrayList4.size() == 0) {
                            k();
                        } else {
                            W((y57) arrayList4.get(0));
                        }
                    }
                }
            }
            if (size2 == 0 || (y57Var = this.v0) == null) {
                return;
            }
            ep7.f(y57Var.K1).k(i8, Integer.valueOf(size2));
        }
    }

    public final void e(y57 y57Var) {
        int requestAudioFocus;
        byte b = (y57.Q4(y57Var.k) || y57Var.g4()) ? this.M ? (byte) 3 : (byte) 2 : (byte) 1;
        if (this.V != b) {
            this.V = b;
            if (b == 3) {
                requestAudioFocus = dr7.p0.requestAudioFocus(this, 0, 1);
            } else {
                requestAudioFocus = dr7.p0.requestAudioFocus(this, 3, (b != 2 || kha.C0) ? 1 : 3);
            }
            if (requestAudioFocus == 1) {
                this.Y = (byte) 2;
            }
        }
    }

    public final boolean e0() {
        int i;
        y57 y57Var;
        up6 up6Var = this.V1;
        if (up6Var != null) {
            y57 y57Var2 = up6Var.a;
            this.V1 = null;
            ArrayList arrayList = kha.J0 ? this.U0 : this.S0;
            if (arrayList != null && (i = this.V0) >= 0 && i < arrayList.size() && (y57Var = (y57) arrayList.get(this.V0)) != null && y57.B0(y57Var.k) == y57.B0(y57Var2.k) && y57Var.e1() == y57Var2.e1()) {
                this.C0 = false;
                float f = up6Var.b;
                y57Var.c0 = f;
                y57Var.b0 = f;
                y57Var.d0 = up6Var.c;
                y57Var.i0 = up6Var.d;
                W(y57Var);
                V(y57Var, false);
                return true;
            }
        }
        return false;
    }

    public final void f(boolean z) {
        wp6 wp6Var;
        if (this.a0.isEmpty()) {
            wp6Var = null;
            this.b0 = null;
        } else {
            wp6Var = (wp6) this.a0.get(0);
            this.b0 = wp6Var;
        }
        if (wp6Var != null || z) {
            if (VideoEncodingService.e == null) {
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) VideoEncodingService.class));
                    return;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            }
            if (z) {
                wp6 wp6Var2 = z().b0;
                VideoEncodingService videoEncodingService = VideoEncodingService.e;
                if (videoEncodingService.b != wp6Var2) {
                    if (wp6Var2 != null) {
                        videoEncodingService.a(wp6Var2);
                    } else {
                        videoEncodingService.stopSelf();
                    }
                }
            }
        }
    }

    public final void f0() {
        y57 y57Var;
        bic bicVar = this.j0;
        if (bicVar == null || (y57Var = this.v0) == null || this.h0) {
            return;
        }
        if (bicVar.d == null || bicVar.M != 2) {
            bicVar.g0();
        } else {
            m(false, false, false, false);
            W(y57Var);
        }
    }

    public final void g(int i) {
        int i3;
        File N;
        vq3 q = vq3.q(i);
        int e = a.e();
        if (e == 1) {
            if (!q.O.g || !q.p().d) {
                return;
            }
        } else if (e == 2) {
            if (!q.P.g || !q.o().d) {
                return;
            }
        } else if (!q.N.g || !q.n().d) {
            return;
        }
        ArrayList arrayList = kha.J0 ? this.U0 : this.S0;
        if (arrayList == null || arrayList.size() < 2) {
            return;
        }
        boolean z = this.R0 != null ? !kha.K0 : kha.K0;
        int i4 = this.V0;
        if (z) {
            i3 = i4 + 1;
            if (i3 >= arrayList.size()) {
                i3 = 0;
            }
        } else {
            i3 = i4 - 1;
            if (i3 < 0) {
                i3 = arrayList.size() - 1;
            }
        }
        if (i3 < 0 || i3 >= arrayList.size()) {
            return;
        }
        y57 y57Var = (y57) arrayList.get(i3);
        File file = null;
        if (!TextUtils.isEmpty(y57Var.k.attachPath)) {
            File file2 = new File(y57Var.k.attachPath);
            if (file2.exists()) {
                file = file2;
            }
        }
        if (file != null) {
            N = file;
        } else {
            tc4.H(i);
            N = tc4.N(y57Var.k, false, true);
        }
        N.exists();
        if (N == file || N.exists() || !y57Var.I3()) {
            return;
        }
        tc4.H(i).Y(y57Var.F0(), y57Var, 0, y57.Q5(y57Var.k) ? 2 : 0);
    }

    public native byte[] getWaveform2(short[] sArr, int i);

    public final void h(int i) {
        File N;
        ArrayList arrayList = this.f0;
        if (arrayList != null) {
            if (arrayList.size() >= 2) {
                y57 y57Var = (y57) this.f0.get(1);
                String str = y57Var.k.attachPath;
                File file = null;
                if (str != null && str.length() > 0) {
                    File file2 = new File(y57Var.k.attachPath);
                    if (file2.exists()) {
                        file = file2;
                    }
                }
                if (file != null) {
                    N = file;
                } else {
                    tc4.H(i);
                    N = tc4.N(y57Var.k, false, true);
                }
                N.exists();
                if (N == file || N.exists()) {
                    return;
                }
                tc4.H(i).Y(y57Var.F0(), y57Var, 0, y57.Q5(y57Var.k) ? 2 : 0);
            }
        }
    }

    public final void i() {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            if (Math.abs(currentTimeMillis - h2) >= 5000) {
                AudioManager audioManager = (AudioManager) a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                int i = this.M ? 0 : 3;
                int streamVolume = audioManager.getStreamVolume(i);
                if (streamVolume == 0) {
                    audioManager.adjustStreamVolume(i, streamVolume, 1);
                    h2 = currentTimeMillis;
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void j(boolean z) {
        File file;
        File file2;
        File file3;
        u20 u20Var;
        u20 u20Var2;
        if (this.I1) {
            lo6 lo6Var = this.H1;
            if (lo6Var != null) {
                gl.r(lo6Var);
                this.H1 = null;
            }
            boolean a = (z || (u20Var2 = this.G1) == null) ? false : u20Var2.a();
            if (!a && (u20Var = this.G1) != null) {
                u20Var.g = false;
                u20Var.b.b();
            }
            if (a && (file3 = this.k1) != null) {
                t60.b(file3);
            }
            u(!z);
            return;
        }
        this.g1 = null;
        t60.b(this.k1);
        if (z && (file2 = this.k1) != null) {
            try {
                file2.delete();
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
        this.k1 = null;
        if (z && (file = this.j1) != null) {
            file.delete();
        }
        this.j1 = null;
        this.y0 = false;
        this.r = false;
        this.P = false;
    }

    public final void k() {
        m(true, true, false, false);
        this.E0 = null;
        this.C0 = false;
        for (int i = 0; i < 4; i++) {
            vq3 q = vq3.q(i);
            q.b.clear();
            q.c.clear();
            q.d.clear();
            q.e.clear();
            q.f.clear();
            q.h.clear();
            q.G.b();
        }
        this.c0.clear();
        this.d0.clear();
        this.V1 = null;
        this.f0 = null;
        this.g0 = null;
        n();
    }

    public final boolean k0(y57 y57Var, boolean z, boolean z2, boolean z3) {
        fhc fhcVar = y57Var != null ? y57Var.r0 : null;
        if (y57Var != null && fhcVar != null) {
            ArrayList arrayList = this.c0;
            if (z) {
                if (arrayList.isEmpty()) {
                    new File(y57Var.k.attachPath).delete();
                }
            }
            wp6 wp6Var = new wp6();
            wp6Var.a = y57Var;
            wp6Var.c = y57Var.K1;
            wp6Var.b = fhcVar;
            wp6Var.d = z3;
            arrayList.add(wp6Var);
            if (z2) {
                this.a0.add(wp6Var);
                f(false);
            }
            if (arrayList.size() == 1) {
                D0();
            }
            return true;
        }
        return false;
    }

    public final void l(boolean z, boolean z2) {
        m(z, z2, false, false);
    }

    public final void l0(y57 y57Var, float f) {
        y57 y57Var2 = this.v0;
        if ((this.j0 == null && this.F0 == null) || y57Var == null || y57Var2 == null || !K(y57Var)) {
            return;
        }
        try {
            bic bicVar = this.j0;
            if (bicVar != null) {
                long U = bicVar.U();
                if (U == -9223372036854775807L) {
                    this.u0 = f;
                } else {
                    y57Var2.b0 = f;
                    long j = (int) (U * f);
                    this.j0.p0(j, false);
                    y57Var2.e0 = j;
                    if (!this.U1) {
                        fo.x(j);
                    }
                }
            } else {
                bic bicVar2 = this.F0;
                if (bicVar2 != null) {
                    bicVar2.o0((long) (bicVar2.U() * f));
                    if (!this.U1) {
                        fo.x((long) (this.F0.U() * f));
                    }
                }
            }
            ep7.f(y57Var.K1).k(ep7.i2, Integer.valueOf(y57Var2.e1()), Float.valueOf(f));
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0242  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        y57 y57Var;
        int i = ep7.j2;
        if (z2 && e0()) {
            return;
        }
        boolean z6 = false;
        if (this.j0 != null) {
            pp6 pp6Var = this.x0;
            if (pp6Var != null) {
                pp6Var.a();
                this.x0 = null;
            }
            ValueAnimator valueAnimator = this.R1;
            if (valueAnimator != null) {
                valueAnimator.removeAllUpdateListeners();
                this.R1.cancel();
            }
            if (fo.w() || !this.j0.c0() || (y57Var = this.v0) == null || y57.Q4(y57Var.k)) {
                try {
                    this.j0.l0();
                } catch (Exception e) {
                    yc4.g(e, true);
                }
            } else {
                bic bicVar = this.j0;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Q1, 0.0f);
                ofFloat.addUpdateListener(new kk(this, bicVar, (byte) 17));
                ofFloat.addListener(new yd5((Object) bicVar, (byte) 15));
                ofFloat.setDuration(300L);
                ofFloat.start();
            }
            this.j0 = null;
            pqb.L1(this.v0);
        } else if (this.F0 != null) {
            E();
            this.M0 = null;
            this.O0 = null;
            this.Q0 = false;
            this.N0 = false;
            this.H0 = null;
            this.w0 = null;
            if (z4) {
                PhotoViewer.q0().S2 = this.F0;
                y57 y57Var2 = this.v0;
                this.w0 = y57Var2;
                ep7.f(y57Var2.K1).k(i, this.v0, Boolean.TRUE);
            } else {
                long S = this.F0.S();
                y57 y57Var3 = this.v0;
                if (y57Var3 != null && y57.K4(y57Var3.k) && S > 0) {
                    y57 y57Var4 = this.v0;
                    y57Var4.d0 = (int) S;
                    ep7.f(y57Var4.K1).k(i, this.v0, Boolean.FALSE);
                }
                this.F0.l0();
                this.F0 = null;
            }
            try {
                this.K0.getWindow().clearFlags(128);
            } catch (Exception e3) {
                yc4.g(e3, true);
            }
            if (this.v0 != null && !z4) {
                gl.r(this.d1);
                tc4.H(this.v0.K1).a0(this.v0.F0(), true, false);
            }
        }
        E0();
        this.h0 = false;
        y57 y57Var5 = this.v0;
        if (y57Var5 != null) {
            if (this.B0) {
                tc4.H(y57Var5.K1).g(this.v0.F0());
            }
            y57 y57Var6 = this.v0;
            if (z) {
                y57Var6.F5();
                ep7.f(y57Var6.K1).k(ep7.e2, Integer.valueOf(this.v0.e1()), 0);
            }
            this.v0 = null;
            this.B0 = false;
            if (z) {
                dr7.p0.abandonAudioFocus(this);
                this.V = (byte) 0;
                ArrayList arrayList = this.f0;
                int i3 = -1;
                if (arrayList != null) {
                    if (!z3 || (i3 = arrayList.indexOf(y57Var6)) < 0) {
                        this.f0 = null;
                        this.g0 = null;
                    } else {
                        this.f0.remove(i3);
                        this.g0.remove(y57Var6.e1());
                        if (this.f0.isEmpty()) {
                            this.f0 = null;
                            this.g0 = null;
                        }
                    }
                }
                ArrayList arrayList2 = this.f0;
                if (arrayList2 == null || i3 >= arrayList2.size()) {
                    if ((y57.Q4(y57Var6.k) || y57Var6.g4()) && y57Var6.e1() != 0 && this.M && this.s != null && this.O && kha.k(true)) {
                        this.r = true;
                        int currentAccount = this.s.getCurrentAccount();
                        long a = this.s.a();
                        cv1 cv1Var = this.s;
                        i87 i87Var = null;
                        y57 y57Var7 = cv1Var.m4;
                        int classGuid = cv1Var.getClassGuid();
                        cv1 cv1Var2 = this.s;
                        n7a W6 = cv1Var2 != null ? cv1Var2.W6() : null;
                        cv1 cv1Var3 = this.s;
                        long j7 = cv1Var3 != null ? cv1Var3.j7() : 0L;
                        cv1 cv1Var4 = this.s;
                        if (cv1Var4 != null) {
                            i87Var = cv1Var4.y5;
                        }
                        C0(currentAccount, a, null, y57Var7, null, classGuid, false, W6, j7, i87Var);
                        this.P = true;
                    }
                    z5 = false;
                    ep7.f(y57Var6.K1).k(ep7.f2, Integer.valueOf(y57Var6.e1()), Boolean.valueOf(z2));
                    o();
                } else {
                    y57 y57Var8 = (y57) this.f0.get(i3);
                    W(y57Var8);
                    if (!y57Var8.g4()) {
                        o();
                    }
                    z5 = false;
                    z6 = true;
                    if (z2) {
                        a.b.stopService(new Intent(a.b, (Class<?>) MusicPlayerService.class));
                    }
                }
            } else {
                z5 = false;
            }
            z6 = z5;
            if (z2) {
            }
        } else {
            z5 = false;
        }
        if (!z6 && z3 && !kha.k(true)) {
            cv1 cv1Var5 = this.s;
            F0(cv1Var5, z5, z5);
            this.s = cv1Var5;
        }
        if (!z2 || fo.f() == null) {
            return;
        }
        try {
            kd1 c = kd1.c(fo.f());
            if (c != null) {
                c.b().b(true);
            }
        } catch (Exception e4) {
            yc4.g(e4, true);
        }
    }

    public final void n() {
        this.R0 = null;
        this.S0.clear();
        this.T0.clear();
        this.U0.clear();
        this.a1 = 0;
        boolean[] zArr = this.X0;
        zArr[1] = false;
        zArr[0] = false;
        this.Z0 = 0L;
        this.b1 = 0L;
        int[] iArr = this.c1;
        iArr[1] = Integer.MAX_VALUE;
        iArr[0] = Integer.MAX_VALUE;
        this.Y0 = false;
        this.D0 = null;
        this.V1 = null;
    }

    public final void n0(boolean z) {
        if (this.M0 == null || this.F0 == null) {
            return;
        }
        sq9 sq9Var = this.I0;
        if (!z) {
            if (sq9Var == null) {
                x0(w());
            }
            if (this.I0 == null || this.M0.getParent() == null) {
                return;
            }
            E();
            this.O0.removeView(this.M0);
            return;
        }
        Bitmap d = sq9Var != null ? sq9Var.a.d() : null;
        boolean z2 = this.I0 != null;
        if (this.M0.getParent() == null) {
            this.O0.addView(this.M0);
        }
        if (this.N0) {
            this.M0.setDrawingReady(true);
        }
        this.F0.z0(this.H0);
        if (z2) {
            E();
            if (d != null && this.M0 != null) {
                ImageView imageView = new ImageView(this.M0.getContext());
                this.J0 = imageView;
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                this.J0.setImageBitmap(d);
                this.M0.addView(this.J0, que.c(-1.0f, -1));
            }
            o();
        }
    }

    public final void o() {
        sq9 sq9Var = this.I0;
        if (sq9Var != null) {
            this.I0 = null;
            sq9Var.a();
        }
    }

    public final void o0(int i) {
        boolean z = kha.J0;
        if (i == 2) {
            kha.J0 = true;
            kha.K0 = false;
        } else if (i == 1) {
            kha.K0 = true;
            kha.J0 = false;
        } else {
            kha.K0 = false;
            kha.J0 = false;
        }
        MediaController z2 = z();
        y57 y57Var = z2.v0;
        if (y57Var != null && y57Var.I3()) {
            z2.g(z2.v0.K1);
        }
        SharedPreferences.Editor edit = ce7.e1().edit();
        edit.putBoolean("shuffleMusic", kha.J0);
        edit.putBoolean("playOrderReversed", kha.K0);
        edit.apply();
        boolean z3 = kha.J0;
        if (z != z3) {
            if (z3) {
                b();
                return;
            }
            y57 y57Var2 = this.v0;
            if (y57Var2 != null) {
                int indexOf = this.S0.indexOf(y57Var2);
                this.V0 = indexOf;
                if (indexOf == -1) {
                    n();
                    m(true, true, false, false);
                }
            }
        }
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        gl.d3(new rl3((Object) this, i, (byte) 20));
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x03ca  */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r18v7 */
    @Override // android.hardware.SensorEventListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onSensorChanged(SensorEvent sensorEvent) {
        long j;
        byte b;
        boolean z;
        boolean z2;
        byte b3;
        boolean z3;
        ArrayList arrayList;
        y57 y57Var;
        if (this.Q && VoIPService.getSharedInstance() == null) {
            if (sensorEvent.sensor.getType() == 8) {
                if (g11.a) {
                    yc4.b("proximity changed to " + sensorEvent.values[0] + " max value = " + sensorEvent.sensor.getMaximumRange());
                }
                float f = this.L;
                float f3 = sensorEvent.values[0];
                if (f != f3) {
                    this.K = true;
                }
                this.L = f3;
                if (this.K) {
                    this.J = f3 < 5.0f && f3 != this.e.getMaximumRange();
                }
                j = 0;
                z = 1;
                b = 2;
            } else {
                Sensor sensor = sensorEvent.sensor;
                if (sensor == this.f) {
                    double d = this.I == 0 ? 0.9800000190734863d : 1.0d / (((sensorEvent.timestamp - r2) / 1.0E9d) + 1.0d);
                    this.I = sensorEvent.timestamp;
                    float[] fArr = this.S;
                    double d3 = 1.0d - d;
                    float[] fArr2 = sensorEvent.values;
                    j = 0;
                    float f4 = (float) ((fArr2[0] * d3) + (fArr[0] * d));
                    fArr[0] = f4;
                    z = 1;
                    b = 2;
                    float f5 = (float) ((fArr2[1] * d3) + (fArr[1] * d));
                    fArr[1] = f5;
                    float f6 = (float) ((d3 * fArr2[2]) + (d * fArr[2]));
                    fArr[2] = f6;
                    float[] fArr3 = this.T;
                    fArr3[0] = (fArr2[0] * 0.19999999f) + (f4 * 0.8f);
                    fArr3[1] = (fArr2[1] * 0.19999999f) + (f5 * 0.8f);
                    fArr3[2] = (fArr2[2] * 0.19999999f) + (f6 * 0.8f);
                    float[] fArr4 = this.U;
                    fArr4[0] = fArr2[0] - fArr[0];
                    fArr4[1] = fArr2[1] - fArr[1];
                    fArr4[2] = fArr2[2] - fArr[2];
                } else {
                    j = 0;
                    boolean z4 = true;
                    b = 2;
                    if (sensor == this.h) {
                        float[] fArr5 = this.U;
                        float[] fArr6 = sensorEvent.values;
                        fArr5[0] = fArr6[0];
                        fArr5[1] = fArr6[1];
                        fArr5[2] = fArr6[2];
                        z = z4;
                    } else {
                        z = z4;
                        if (sensor == this.n) {
                            float[] fArr7 = this.T;
                            float[] fArr8 = this.S;
                            float[] fArr9 = sensorEvent.values;
                            float f7 = fArr9[0];
                            fArr8[0] = f7;
                            fArr7[0] = f7;
                            float f8 = fArr9[1];
                            fArr8[1] = f8;
                            fArr7[1] = f8;
                            float f9 = fArr9[2];
                            fArr8[2] = f9;
                            fArr7[2] = f9;
                            z = z4;
                        }
                    }
                }
            }
            Sensor sensor2 = sensorEvent.sensor;
            if (sensor2 == this.h || sensor2 == this.n || sensor2 == this.f) {
                float[] fArr10 = this.S;
                float f10 = fArr10[0];
                float[] fArr11 = this.U;
                float f11 = (fArr10[b] * fArr11[b]) + (fArr10[z] * fArr11[z]) + (f10 * fArr11[0]);
                int i = this.F;
                if (i != 6 && ((f11 > 0.0f && this.R > 0.0f) || (f11 < 0.0f && this.R < 0.0f))) {
                    if (f11 > 0.0f) {
                        z2 = f11 > 15.0f ? z : false;
                        b3 = z;
                    } else {
                        z2 = f11 < -15.0f ? z : false;
                        b3 = b;
                    }
                    byte b4 = this.E;
                    if (b4 != 0 && b4 != b3) {
                        int i3 = this.y;
                        if (i3 != 6 || !z2) {
                            if (!z2) {
                                this.G++;
                            }
                            if (this.G == 10 || i3 != 6 || i != 0) {
                                this.y = 0;
                                this.E = (byte) 0;
                                this.F = 0;
                                this.G = 0;
                            }
                        } else if (i < 6) {
                            int i4 = i + 1;
                            this.F = i4;
                            if (i4 == 6) {
                                this.y = 0;
                                this.E = (byte) 0;
                                this.G = 0;
                                this.H = System.currentTimeMillis();
                                boolean z5 = g11.a;
                            }
                        }
                    } else if (z2 && i == 0 && (b4 == 0 || b4 == b3)) {
                        int i5 = this.y;
                        if (i5 < 6 && !this.J) {
                            this.E = b3;
                            int i6 = i5 + 1;
                            this.y = i6;
                            if (i6 == 6) {
                                this.G = 0;
                            }
                        }
                    } else {
                        if (!z2) {
                            this.G++;
                        }
                        if (b4 != b3 || this.G == 10 || this.y != 6 || i != 0) {
                            this.F = 0;
                            this.y = 0;
                            this.E = (byte) 0;
                            this.G = 0;
                        }
                    }
                }
                this.R = f11;
                float[] fArr12 = this.T;
                this.w = (fArr12[z] <= 2.5f || Math.abs(fArr12[b]) >= 4.0f || Math.abs(this.T[0]) <= 1.5f) ? false : z;
            }
            if (this.F == 6 || this.w) {
                this.x = System.currentTimeMillis();
            }
            boolean z6 = (this.y0 || this.v0 != null || !kha.k(z) || !a.w || this.N || !this.O || this.s == null || this.X) ? false : z;
            boolean z7 = (kha.k(false) && (y57Var = this.v0) != null && (y57.Q4(y57Var.k) || this.v0.g4())) ? z : false;
            boolean z8 = this.J;
            boolean z9 = (this.F == 6 || this.w || System.currentTimeMillis() - this.x < 60) ? z : false;
            boolean z10 = (this.M || this.r) ? z : false;
            boolean z11 = ((z9 || z10) && !v() && !VoIPService.isAnyKindOfCallActive() && (z6 || z7) && !PhotoViewer.q0().V0()) ? z : false;
            PowerManager.WakeLock wakeLock = this.d;
            if (wakeLock != null) {
                if (wakeLock.isHeld()) {
                    if (!z11) {
                        if (g11.a) {
                            yc4.b("wake lock releasing (proximityDetected=" + z8 + ", accelerometerDetected=" + z9 + ", alreadyPlaying=" + z10 + ")");
                        }
                        this.d.release();
                    }
                } else if (z11) {
                    if (g11.a) {
                        yc4.b("wake lock acquiring (proximityDetected=" + z8 + ", accelerometerDetected=" + z9 + ", alreadyPlaying=" + z10 + ")");
                    }
                    this.d.acquire();
                }
            }
            if (this.J) {
                if (z11) {
                    if (z6 && this.M1 == null) {
                        if (!this.r) {
                            if (g11.a) {
                                yc4.b("start record");
                            }
                            this.M = z;
                            if (this.g1 == null) {
                                cv1 cv1Var = this.s;
                                ArrayList arrayList2 = cv1Var.M6;
                                pr1 pr1Var = cv1Var.a0;
                                if (pr1Var == null || !pr1Var.X0()) {
                                    int size = arrayList2.size() - 1;
                                    while (true) {
                                        if (size >= 0) {
                                            y57 y57Var2 = (y57) arrayList2.get(size);
                                            if ((y57.Q4(y57Var2.k) || y57Var2.g4()) && y57Var2.k.media_unread && !y57Var2.N3()) {
                                                MediaController z12 = z();
                                                if (z().W(y57Var2)) {
                                                    z3 = true;
                                                    arrayList = cv1Var.i6(y57Var2, true);
                                                } else {
                                                    z3 = true;
                                                    arrayList = null;
                                                }
                                                z12.v0(arrayList, z3);
                                            } else {
                                                size--;
                                            }
                                        } else if (cv1Var.getParentActivity() != null && cv1Var.getParentActivity().checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                            cv1Var.getParentActivity().requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 3);
                                        }
                                    }
                                }
                                if (this.M) {
                                    u0();
                                }
                            }
                            this.r = true;
                            this.M = false;
                            a0(true);
                            if (this.M) {
                            }
                        }
                    } else if (z7 && !this.M) {
                        if (g11.a) {
                            yc4.b("start listen");
                        }
                        u0();
                        z0(false);
                    }
                    this.F = 0;
                    this.y = 0;
                    this.E = (byte) 0;
                    this.G = 0;
                } else if ((this.f == null || this.h == null) && this.n == null && !VoIPService.isAnyKindOfCallActive()) {
                    if (this.v0 != null && !a.x && z7 && !this.M && !this.y0 && !v()) {
                        if (g11.a) {
                            yc4.b("start listen by proximity only");
                        }
                        u0();
                        z0(false);
                    }
                }
                if (this.H == j && this.F == 6 && Math.abs(System.currentTimeMillis() - this.H) > 1000) {
                    this.F = 0;
                    this.y = 0;
                    this.E = (byte) 0;
                    this.G = 0;
                    this.H = j;
                    return;
                }
                return;
            }
            if (!this.J && !this.y0) {
                if (this.r) {
                    if (g11.a) {
                        yc4.b("stop record");
                    }
                    a0(false);
                    this.r = false;
                    this.P = false;
                } else if (this.M) {
                    if (g11.a) {
                        yc4.b("stop listen");
                    }
                    this.M = false;
                    z0(true);
                    this.P = false;
                }
            }
            if (this.H == j) {
            }
        }
    }

    public final void p(m20 m20Var) {
        TLRPC.TL_document tL_document;
        File file = (File) m20Var.b;
        this.k1 = file;
        long j = m20Var.a;
        this.l1 = j;
        byte[] bArr = (byte[]) m20Var.c;
        String str = null;
        L0(file, j, bArr == null ? null : (byte[]) bArr.clone());
        if (this.C1 == 3) {
            this.L1 = m20Var;
            u20 u20Var = this.G1;
            if (u20Var != null) {
                u20Var.b.o();
                u20Var.h = true;
                this.G1 = null;
            }
            c0(false);
            m0(false);
            return;
        }
        ot6.d0(this.i1).E1(this.n1, this.o1, null);
        if (this.C1 == 1) {
            caa f = caa.f(this.g1, null, file.getAbsolutePath(), this.n1, this.r1, this.s1, null, null, null, null, this.D1, this.E1, 0, this.F1 ? Integer.MAX_VALUE : 0, null, null, false);
            f.R = this.p1;
            f.T = this.q1;
            f.H = this.t1;
            f.K = this.u1;
            f.Q = 0L;
            eaa.B(this.i1).q0(f);
        }
        ep7 f3 = ep7.f(this.i1);
        Integer valueOf = Integer.valueOf(this.h1);
        if (this.C1 == 2) {
            TLRPC.TL_document tL_document2 = this.g1;
            str = file.getAbsolutePath();
            tL_document = tL_document2;
        } else {
            tL_document = null;
        }
        f3.k(ep7.s2, valueOf, tL_document, str);
        u(true);
    }

    public final void p0(boolean z, float f) {
        float f3;
        String str;
        if (z) {
            if (this.r0 >= 6.0f && f == 1.0f && this.v0 != null) {
                this.j0.f0();
                y57 y57Var = this.v0;
                gl.e3(new ct(this, y57Var, y57Var.b0, (byte) 1), 50L);
            }
            this.r0 = f;
            if (Math.abs(f - 1.0f) > 0.001f) {
                this.t0 = f;
            }
        } else {
            this.q0 = f;
            if (Math.abs(f - 1.0f) > 0.001f) {
                this.s0 = f;
            }
        }
        bic bicVar = this.j0;
        if (bicVar != null) {
            bicVar.u0(Math.round(f * 10.0f) / 10.0f);
        } else {
            bic bicVar2 = this.F0;
            if (bicVar2 != null) {
                bicVar2.u0(Math.round(f * 10.0f) / 10.0f);
            }
        }
        SharedPreferences.Editor putFloat = ce7.e1().edit().putFloat(z ? "musicPlaybackSpeed" : "playbackSpeed", f);
        if (z) {
            f3 = this.t0;
            str = "fastMusicPlaybackSpeed";
        } else {
            f3 = this.s0;
            str = "fastPlaybackSpeed";
        }
        putFloat.putFloat(str, f3).commit();
        ep7.e().k(ep7.M4, new Object[0]);
        if (this.U1) {
            return;
        }
        fo.B(f);
    }

    public final void q0() {
        try {
            float f = this.Y != 1 ? 1.0f : 0.2f;
            bic bicVar = this.j0;
            if (bicVar != null) {
                bicVar.A0(fo.w() ? 0.0f : f * this.Q1);
                return;
            }
            bic bicVar2 = this.F0;
            if (bicVar2 != null) {
                if (fo.w()) {
                    f = 0.0f;
                }
                bicVar2.A0(f);
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final boolean r0(ArrayList arrayList, y57 y57Var, long j, boolean z, sp6 sp6Var, long j3) {
        HashMap hashMap;
        y57 y57Var2 = this.v0;
        ArrayList arrayList2 = this.S0;
        if (y57Var2 == y57Var) {
            int indexOf = arrayList2.indexOf(y57Var);
            if (indexOf >= 0) {
                this.V0 = indexOf;
            }
            return W(y57Var);
        }
        this.W0 = !z;
        this.Z0 = j;
        this.C0 = !arrayList2.isEmpty();
        n();
        this.D0 = sp6Var;
        this.b1 = j3;
        boolean z2 = false;
        if (!arrayList.isEmpty() && fg3.B(y57.B0(((y57) arrayList.get(0)).k))) {
            z2 = true;
        }
        int size = arrayList.size() - 1;
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i3 = TLObject.FLAG_31;
        while (true) {
            hashMap = this.T0;
            if (size < 0) {
                break;
            }
            y57 y57Var3 = (y57) arrayList.get(size);
            if (y57Var3.I3()) {
                int e1 = y57Var3.e1();
                if (e1 > 0 || z2) {
                    i = Math.min(i, e1);
                    i3 = Math.max(i3, e1);
                }
                arrayList2.add(y57Var3);
                hashMap.put(Integer.valueOf(e1), y57Var3);
            }
            size--;
        }
        y0();
        int indexOf2 = arrayList2.indexOf(y57Var);
        this.V0 = indexOf2;
        if (indexOf2 == -1) {
            n();
            this.V0 = arrayList2.size();
            arrayList2.add(y57Var);
            hashMap.put(Integer.valueOf(y57Var.e1()), y57Var);
        }
        if (y57Var.I3() && !y57Var.r1) {
            if (kha.J0) {
                b();
            }
            if (z) {
                if (this.D0 == null) {
                    final ot6 d0 = ot6.d0(y57Var.K1);
                    final long B0 = y57.B0(y57Var.k);
                    final long j4 = this.b1;
                    final long j5 = i;
                    final long j6 = i3;
                    d0.getMessagesStorage().a.c(new Runnable() { // from class: us6
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:17:0x015d A[EXC_TOP_SPLITTER, SYNTHETIC] */
                        /* JADX WARN: Type inference failed for: r1v10 */
                        /* JADX WARN: Type inference failed for: r1v11 */
                        /* JADX WARN: Type inference failed for: r1v4 */
                        /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
                        /* JADX WARN: Type inference failed for: r1v6 */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() {
                            ArrayList arrayList3;
                            String str;
                            ?? r1;
                            SQLiteCursor sQLiteCursor;
                            boolean z3;
                            SQLiteCursor sQLiteCursor2;
                            us6 us6Var = this;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = new ArrayList();
                            int i4 = 0;
                            while (true) {
                                ot6 ot6Var = ot6.this;
                                long j7 = j4;
                                long j8 = B0;
                                if (i4 >= 2) {
                                    break;
                                }
                                ArrayList arrayList6 = i4 == 0 ? arrayList4 : arrayList5;
                                long j9 = j5;
                                long j10 = j6;
                                int i5 = i4;
                                if (j7 != 0) {
                                    try {
                                        SQLiteDatabase sQLiteDatabase = ot6Var.getMessagesStorage().b;
                                        Locale locale = Locale.US;
                                        if (i5 == 0) {
                                            str = "<";
                                        } else {
                                            str = ">";
                                            j9 = j10;
                                        }
                                        arrayList3 = arrayList4;
                                        sQLiteCursor2 = sQLiteDatabase.queryFinalized("SELECT data, mid FROM media_topics WHERE uid = " + j8 + " AND topic_id = " + j7 + " AND +mid " + str + " " + j9 + " AND type = 4 ORDER BY date DESC, mid DESC LIMIT 1000", new Object[0]);
                                    } catch (Exception e) {
                                        e = e;
                                        arrayList3 = arrayList4;
                                        yc4.g(e, true);
                                        gl.d3(new ew4(ot6Var, j8, arrayList3, arrayList5, j7));
                                    }
                                } else {
                                    arrayList3 = arrayList4;
                                    if (i5 == 0) {
                                        if (fg3.B(j8)) {
                                            SQLiteDatabase sQLiteDatabase2 = ot6Var.getMessagesStorage().b;
                                            Locale locale2 = Locale.US;
                                            sQLiteCursor2 = sQLiteDatabase2.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j8 + " AND +mid > " + j9 + " AND type = 4 ORDER BY date DESC, mid DESC LIMIT 1000", new Object[0]);
                                        } else {
                                            SQLiteDatabase sQLiteDatabase3 = ot6Var.getMessagesStorage().b;
                                            Locale locale3 = Locale.US;
                                            sQLiteCursor2 = sQLiteDatabase3.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j8 + " AND +mid < " + j9 + " AND type = 4 ORDER BY date DESC, mid DESC LIMIT 1000", new Object[0]);
                                        }
                                    } else if (fg3.B(j8)) {
                                        SQLiteDatabase sQLiteDatabase4 = ot6Var.getMessagesStorage().b;
                                        Locale locale4 = Locale.US;
                                        r1 = 0;
                                        sQLiteCursor = sQLiteDatabase4.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j8 + " AND +mid < " + j10 + " AND type = 4 ORDER BY date DESC, mid DESC LIMIT 1000", new Object[0]);
                                        while (sQLiteCursor.next()) {
                                            try {
                                                NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(r1);
                                                if (byteBufferValue != 0) {
                                                    TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r1), r1);
                                                    TLdeserialize.readAttachPath(byteBufferValue, ot6Var.getUserConfig().n);
                                                    byteBufferValue.reuse();
                                                    if (y57.K3(TLdeserialize)) {
                                                        TLdeserialize.id = sQLiteCursor.intValue(1);
                                                        TLdeserialize.dialog_id = j8;
                                                        z3 = false;
                                                        arrayList6.add(0, new y57(ot6Var.currentAccount, TLdeserialize, false, true));
                                                    } else {
                                                        z3 = false;
                                                    }
                                                } else {
                                                    z3 = r1;
                                                }
                                                r1 = z3;
                                            } catch (Exception e3) {
                                                e = e3;
                                                yc4.g(e, true);
                                                gl.d3(new ew4(ot6Var, j8, arrayList3, arrayList5, j7));
                                            }
                                        }
                                        sQLiteCursor.dispose();
                                        i4 = i5 + 1;
                                        us6Var = this;
                                        arrayList4 = arrayList3;
                                    } else {
                                        SQLiteDatabase sQLiteDatabase5 = ot6Var.getMessagesStorage().b;
                                        Locale locale5 = Locale.US;
                                        sQLiteCursor2 = sQLiteDatabase5.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j8 + " AND +mid > " + j10 + " AND type = 4 ORDER BY date DESC, mid DESC LIMIT 1000", new Object[0]);
                                    }
                                }
                                r1 = 0;
                                sQLiteCursor = sQLiteCursor2;
                                while (sQLiteCursor.next()) {
                                }
                                sQLiteCursor.dispose();
                                i4 = i5 + 1;
                                us6Var = this;
                                arrayList4 = arrayList3;
                                gl.d3(new ew4(ot6Var, j8, arrayList3, arrayList5, j7));
                            }
                            arrayList3 = arrayList4;
                            gl.d3(new ew4(ot6Var, j8, arrayList3, arrayList5, j7));
                        }
                    });
                } else {
                    this.a1 = ConnectionsManager.generateClassGuid();
                }
            }
        }
        return W(y57Var);
    }

    public final void s0(boolean z) {
        um4 um4Var;
        sq9 sq9Var = this.I0;
        if (sq9Var == null || (um4Var = sq9Var.a.e) == null || um4Var.P == z || um4Var.j == null) {
            return;
        }
        um4Var.P = z;
        if (z) {
            um4Var.d();
        }
        AnimatorSet animatorSet = um4Var.Q;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        um4Var.Q = animatorSet2;
        animatorSet2.setDuration(150L);
        um4Var.Q.setInterpolator(t43.f);
        um4Var.Q.playTogether(ObjectAnimator.ofFloat(um4Var.j, (Property<tm4, Float>) View.ALPHA, z ? 0.0f : 1.0f), ObjectAnimator.ofFloat(um4Var.j, (Property<tm4, Float>) View.SCALE_X, z ? 0.8f : 1.0f), ObjectAnimator.ofFloat(um4Var.j, (Property<tm4, Float>) View.SCALE_Y, z ? 0.8f : 1.0f));
        um4Var.Q.start();
    }

    public final void t0(TextureView textureView, ix ixVar, FrameLayout frameLayout, boolean z) {
        if (textureView != null) {
            if (!z && this.H0 == textureView) {
                if (this.F0 != null && this.I0 == null) {
                    x0(w());
                }
                E();
                this.H0 = null;
                this.M0 = null;
                this.O0 = null;
                return;
            }
            if (this.F0 == null || textureView == this.H0) {
                return;
            }
            E();
            this.N0 = ixVar != null && ixVar.d;
            this.H0 = textureView;
            if (this.I0 == null) {
                this.F0.z0(textureView);
            }
            this.M0 = ixVar;
            this.O0 = frameLayout;
            if (!this.Q0 || ixVar == null) {
                return;
            }
            ixVar.a(this.P0, 0);
        }
    }

    public final void u(boolean z) {
        File file;
        c0(false);
        m0(false);
        u20 u20Var = this.G1;
        if (u20Var != null) {
            u20Var.b.o();
            u20Var.h = true;
            this.G1 = null;
        }
        if (!z && (file = this.k1) != null) {
            t60.b(file);
            this.k1.delete();
        }
        d0();
        this.y0 = false;
        this.r = false;
        this.P = false;
    }

    public final void u0() {
        this.M = true;
        AudioManager audioManager = dr7.p0;
        audioManager.setBluetoothScoOn(false);
        audioManager.setSpeakerphoneOn(false);
    }

    public final void v0(ArrayList arrayList, boolean z) {
        ArrayList arrayList2 = arrayList != null ? new ArrayList(arrayList) : null;
        this.f0 = arrayList2;
        if (arrayList2 != null) {
            this.e0 = z;
            this.g0 = new SparseArray();
            for (int i = 0; i < this.f0.size(); i++) {
                y57 y57Var = (y57) this.f0.get(i);
                this.g0.put(y57Var.e1(), y57Var);
            }
        }
    }

    public final Bitmap w() {
        ix ixVar;
        if (this.H0 != null && (ixVar = this.M0) != null && ixVar.getParent() != null && this.H0.isAvailable()) {
            try {
                return this.H0.getBitmap();
            } catch (Throwable th) {
                yc4.g(th, true);
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01b1  */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [g00] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final yh2 x() {
        FileOutputStream fileOutputStream;
        vh2 vh2Var;
        vh2 vh2Var2;
        ?? r11;
        y57 y57Var = this.v0;
        FileOutputStream fileOutputStream2 = null;
        String str = null;
        if (y57Var != null) {
            ?? r2 = 1;
            r2 = 1;
            String y1 = y57Var.y1(true);
            String w1 = this.v0.w1(true);
            TLRPC.Document F0 = this.v0.F0();
            if (this.v0.g4() || y57.K4(this.v0.k) || this.v0.I3()) {
                y57 y57Var2 = this.v0;
                File file = (!y57Var2.y0 || y57Var2.k == null) ? null : new File(this.v0.k.attachPath);
                if (file == null || !file.exists()) {
                    tc4.H(this.v0.K1);
                    file = tc4.N(this.v0.k, false, true);
                }
                if (file != null && file.exists()) {
                    String t1 = this.v0.t1();
                    Uri parse = Uri.parse("file://" + file.getAbsolutePath());
                    qu6 qu6Var = new qu6(0);
                    g00 g00Var = this.E0;
                    if (g00Var != null) {
                        if (!TextUtils.isEmpty(g00Var.c)) {
                            qu6Var.b("com.google.android.gms.cast.metadata.TITLE", this.E0.c);
                        }
                        if (!TextUtils.isEmpty(this.E0.d)) {
                            qu6Var.b("com.google.android.gms.cast.metadata.ARTIST", this.E0.d);
                        }
                        if (!TextUtils.isEmpty(this.E0.f)) {
                            qu6Var.b("com.google.android.gms.cast.metadata.ALBUM_TITLE", this.E0.f);
                        }
                        if (!TextUtils.isEmpty(this.E0.e)) {
                            qu6Var.b("com.google.android.gms.cast.metadata.ALBUM_ARTIST", this.E0.e);
                        }
                        if (!TextUtils.isEmpty(this.E0.m)) {
                            qu6Var.b("com.google.android.gms.cast.metadata.COMPOSER", this.E0.m);
                        }
                        short s = this.E0.k;
                        Bundle bundle = qu6Var.b;
                        if (s != 0) {
                            r11 = "com.google.android.gms.cast.metadata.DISC_NUMBER";
                            qu6.c(2, "com.google.android.gms.cast.metadata.DISC_NUMBER");
                            bundle.putInt("com.google.android.gms.cast.metadata.DISC_NUMBER", s);
                        }
                        short s2 = this.E0.j;
                        FileOutputStream fileOutputStream3 = r11;
                        if (s2 != 0) {
                            qu6.c(2, "com.google.android.gms.cast.metadata.TRACK_NUMBER");
                            bundle.putInt("com.google.android.gms.cast.metadata.TRACK_NUMBER", s2);
                            fileOutputStream3 = "com.google.android.gms.cast.metadata.TRACK_NUMBER";
                        }
                        g00 g00Var2 = this.E0;
                        if (g00Var2.o != null) {
                            File file2 = g00Var2.q;
                            if (file2 == null || !file2.exists()) {
                                file2 = rab.w(pdc.t0, "jpg");
                                try {
                                    try {
                                        Bitmap bitmap = this.E0.o;
                                        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
                                        fileOutputStream = new FileOutputStream(file2);
                                        try {
                                            bitmap.compress(compressFormat, 80, fileOutputStream);
                                            try {
                                                fileOutputStream.close();
                                                fileOutputStream3 = fileOutputStream;
                                            } catch (Exception e) {
                                                yc4.g(e, true);
                                                fileOutputStream3 = fileOutputStream;
                                            }
                                        } catch (Exception e3) {
                                            e = e3;
                                            yc4.g(e, true);
                                            if (fileOutputStream != null) {
                                                try {
                                                    fileOutputStream.close();
                                                } catch (Exception e4) {
                                                    yc4.g(e4, true);
                                                }
                                            }
                                            file2 = null;
                                            fileOutputStream3 = fileOutputStream;
                                            r2 = this.E0;
                                            r2.q = file2;
                                            if (file2 != null) {
                                                vy6 vy6Var = (vy6) th2.t().b;
                                                vh2Var = (vh2) vy6Var.b;
                                                if (vh2Var != null) {
                                                }
                                                str = "/file" + Utilities.c.nextLong();
                                                vh2Var2 = (vh2) vy6Var.b;
                                                if (vh2Var2 == null) {
                                                }
                                                vh2Var2.k(file2, str);
                                                qu6Var.a.add(new h0d(Uri.parse(vh2.i(vh2.h(), str)), 0, 0));
                                            }
                                            wh2 wh2Var = new wh2(t1, parse, "/player_" + this.v0.e1());
                                            wh2Var.e = y1;
                                            wh2Var.f = w1;
                                            wh2Var.h = qu6Var;
                                            return new yh2(new xh2(wh2Var));
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        fileOutputStream2 = fileOutputStream3;
                                        if (fileOutputStream2 != null) {
                                            try {
                                                fileOutputStream2.close();
                                            } catch (Exception e5) {
                                                yc4.g(e5, r2);
                                            }
                                        }
                                        throw th;
                                    }
                                } catch (Exception e6) {
                                    e = e6;
                                    fileOutputStream = null;
                                } catch (Throwable th2) {
                                    th = th2;
                                    if (fileOutputStream2 != null) {
                                    }
                                    throw th;
                                }
                                r2 = this.E0;
                                r2.q = file2;
                            }
                            if (file2 != null && file2.exists()) {
                                vy6 vy6Var2 = (vy6) th2.t().b;
                                vh2Var = (vh2) vy6Var2.b;
                                if (vh2Var != null) {
                                    Pair pair = vh2Var.i;
                                    if ((pair == null ? null : (File) pair.second) != null) {
                                        if (TextUtils.equals((pair == null ? null : (File) pair.second).getAbsolutePath(), file2.getAbsolutePath())) {
                                            Pair pair2 = ((vh2) vy6Var2.b).i;
                                            if (pair2 != null) {
                                                str = (String) pair2.first;
                                            }
                                            qu6Var.a.add(new h0d(Uri.parse(vh2.i(vh2.h(), str)), 0, 0));
                                        }
                                    }
                                }
                                str = "/file" + Utilities.c.nextLong();
                                vh2Var2 = (vh2) vy6Var2.b;
                                if (vh2Var2 == null) {
                                    vh2Var2 = new vh2();
                                    vy6Var2.b = vh2Var2;
                                }
                                vh2Var2.k(file2, str);
                                qu6Var.a.add(new h0d(Uri.parse(vh2.i(vh2.h(), str)), 0, 0));
                            }
                        }
                    }
                    wh2 wh2Var2 = new wh2(t1, parse, "/player_" + this.v0.e1());
                    wh2Var2.e = y1;
                    wh2Var2.f = w1;
                    wh2Var2.h = qu6Var;
                    return new yh2(new xh2(wh2Var2));
                }
            }
            bic bicVar = this.F0;
            if (bicVar != null) {
                return bicVar.Q(uv6.p(new StringBuilder(), F0 != null ? F0.id : this.v0.e1(), ""), y1, w1);
            }
            bic bicVar2 = this.j0;
            if (bicVar2 != null) {
                return bicVar2.Q(uv6.p(new StringBuilder(), F0 != null ? F0.id : this.v0.e1(), ""), y1, w1);
            }
        }
        return null;
    }

    public final void x0(Bitmap bitmap) {
        if (this.F0 != null) {
            sq9 sq9Var = this.I0;
            if (sq9Var != null) {
                sq9Var.a.e();
            } else {
                if (this.K0 == null) {
                    return;
                }
                sq9 sq9Var2 = new sq9();
                this.I0 = sq9Var2;
                try {
                    sq9Var2.b = sq9Var2.a.i(this.K0, bitmap, true);
                } catch (Exception e) {
                    yc4.g(e, true);
                }
                if (sq9Var2.b == null) {
                    this.I0 = null;
                    sq9Var2.a();
                    return;
                }
            }
            E();
            this.F0.z0(this.I0.b);
        }
    }

    public final void y0() {
        Collections.sort(this.S0, new am6((byte) 1));
    }

    public final void z0(boolean z) {
        y57 y57Var = this.v0;
        if (y57Var != null) {
            byte b = 1;
            ep7.f(y57Var.K1).k(ep7.u2, Boolean.valueOf(this.M));
            bic bicVar = this.F0;
            if (bicVar != null) {
                bicVar.w0(this.M ? 0 : 3);
                if (z) {
                    V(this.v0, true);
                    return;
                }
                if (this.F0.S() < 1000) {
                    this.F0.o0(0L);
                }
                this.F0.g0();
                return;
            }
            bic bicVar2 = this.j0;
            boolean z2 = bicVar2 != null;
            y57 y57Var2 = this.v0;
            float f = y57Var2.b0;
            int i = y57Var2.j0;
            if (z || bicVar2 == null || !bicVar2.c0() || i * f > 1.0f) {
                y57Var2.b0 = f;
            } else {
                y57Var2.b0 = 0.0f;
            }
            m(false, true, false, false);
            W(y57Var2);
            if (z) {
                if (z2) {
                    gl.e3(new ro6(this, y57Var2, b), 100L);
                } else {
                    V(y57Var2, true);
                }
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
