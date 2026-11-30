package org.telegram.messenger;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.bluetooth.BluetoothAdapter;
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
import android.os.Bundle;
import android.os.Environment;
import android.os.Looper;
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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class MediaController implements AudioManager.OnAudioFocusChangeListener, hq7, SensorEventListener {
    public static final ConcurrentHashMap W1 = new ConcurrentHashMap();
    public static volatile MediaController X1;
    public static long Y1;
    public static boolean Z1;
    public boolean B0;
    public boolean C0;
    public byte C1;
    public vq6 D0;
    public boolean D1;
    public byte E;
    public g00 E0;
    public int E1;
    public int F;
    public jjc F0;
    public boolean F1;
    public int G;
    public boolean G0;
    public u20 G1;
    public long H;
    public TextureView H0;
    public op6 H1;
    public as9 I0;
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
    public mp6 M1;
    public boolean N;
    public boolean N0;
    public final gp3 N1;
    public boolean O;
    public FrameLayout O0;
    public final gp3 O1;
    public boolean P;
    public float P0;
    public boolean Q;
    public boolean Q0;
    public float Q1;
    public float R;
    public ze7 R0;
    public ValueAnimator R1;
    public sv T1;
    public boolean U1;
    public byte V;
    public int V0;
    public xq6 V1;
    public boolean W;
    public boolean W0;
    public boolean X;
    public boolean Y0;
    public boolean Z;
    public long Z0;
    public final zz a;
    public int a1;
    public zq6 b0;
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
    public k97 q1;
    public boolean r;
    public a77 r1;
    public cv1 s;
    public a77 s1;
    public TL_stories.StoryItem t1;
    public float u0;
    public u8a u1;
    public a77 v0;
    public boolean w;
    public a77 w0;
    public long w1;
    public long x;
    public sq6 x0;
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
    public jjc j0 = null;
    public jjc k0 = null;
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
    public final fq6 d1 = new fq6(this);
    public int h1 = -1;
    public short[] v1 = new short[1024];
    public final Object x1 = new Object();
    public final ArrayList y1 = new ArrayList();
    public int A1 = 1280;
    public char B1 = 48000;
    public final l04 P1 = new l04(this, 24);
    public final ce0 S1 = new ce0(this, 8);

    public MediaController() {
        byte b = 1;
        this.a = new zz(this, b);
        gp3 gp3Var = new gp3("recordQueue");
        this.N1 = gp3Var;
        gp3Var.setPriority(10);
        gp3 gp3Var2 = new gp3("fileEncodingQueue");
        this.O1 = gp3Var2;
        gp3Var2.setPriority(10);
        gp3Var.c(new kp6(this, (byte) 0));
        Utilities.e.c(new kp6(this, b));
        this.z1 = ByteBuffer.allocateDirect(1920);
        hl.d3(new kp6(this, (byte) 2));
    }

    public static int C(String str) {
        int i;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(str);
            i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(20));
        } catch (Exception e) {
            ed4.g(e, true);
            i = 0;
        }
        try {
            mediaMetadataRetriever.release();
        } catch (Throwable th) {
            ed4.g(th, true);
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
                                ed4.g(e, true);
                                return true;
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e3) {
                ed4.g(e3, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    ed4.g(e4, true);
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
                                    ed4.g(e, true);
                                    return true;
                                }
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e3) {
                ed4.g(e3, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    ed4.g(e4, true);
                }
            }
            throw th;
        }
    }

    public static void M0(File file, File file2, OutputStream outputStream, boolean[] zArr) {
        String n = tn8.n(file2.length(), "<?xpacket begin=\"\ufeff\" id=\"W5M0MpCehiHzreSzNTczkc9d\"?><x:xmpmeta xmlns:x=\"adobe:ns:meta/\"><rdf:RDF xmlns:rdf=\"http://www.w3.org/1999/02/22-rdf-syntax-ns#\"><rdf:Description rdf:about=\"\" xmlns:GCamera=\"http://ns.google.com/photos/1.0/camera/\" xmlns:Container=\"http://ns.google.com/photos/1.0/container/\" xmlns:Item=\"http://ns.google.com/photos/1.0/container/item/\" GCamera:MotionPhoto=\"1\" GCamera:MotionPhotoVersion=\"1\" GCamera:MotionPhotoPresentationTimestampUs=\"0\"><Container:Directory><rdf:Seq><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"image/jpeg\" Item:Semantic=\"Primary\" Item:Length=\"0\" Item:Padding=\"0\"/></rdf:li><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"video/mp4\" Item:Semantic=\"MotionPhoto\" Item:Length=\"", "\" Item:Padding=\"0\"/></rdf:li></rdf:Seq></Container:Directory></rdf:Description></rdf:RDF></x:xmpmeta><?xpacket end=\"w\"?>");
        byte[] bytes = "http://ns.adobe.com/xap/1.0/\u0000".getBytes("UTF-8");
        byte[] bytes2 = n.getBytes("UTF-8");
        int length = bytes.length + bytes2.length + 2;
        if (length > 65535) {
            js3.e(jl9.j(length, "XMP segment too large: "));
            return;
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            int read = fileInputStream.read();
            int read2 = fileInputStream.read();
            if (read != 255 || read2 != 216) {
                throw new IOException("Not a JPEG: " + file);
            }
            outputStream.write(lq7.d4);
            outputStream.write(lq7.s3);
            outputStream.write(lq7.d4);
            outputStream.write(lq7.B3);
            outputStream.write((length >> 8) & lq7.d4);
            outputStream.write(length & lq7.d4);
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

    public static void R() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            hl.d3(new zi6((byte) 2));
        } else {
            rv4.a().b(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x005b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int T(int i, int i2, int i3, int i4, int i5) {
        int i6;
        float f;
        float f2 = 1.0f;
        if (Math.min(i4, i5) >= 1080) {
            i6 = 6800000;
        } else {
            if (Math.min(i4, i5) < 720) {
                if (Math.min(i4, i5) >= 480) {
                    i6 = 1000000;
                    f2 = 0.75f;
                    f = 0.9f;
                } else {
                    i6 = 750000;
                    f2 = 0.6f;
                    f = 0.7f;
                }
                int min = (int) (((int) (i3 / Math.min(i / i4, i2 / i5))) * f2);
                int C = (int) (((int) irb.C(f, 2000.0f, 1000.0f, 1.13f)) / (921600.0f / (i5 * i4)));
                return i3 >= C ? min : min > i6 ? i6 : Math.max(min, C);
            }
            i6 = 2600000;
        }
        f = 1.0f;
        int min2 = (int) (((int) (i3 / Math.min(i / i4, i2 / i5))) * f2);
        int C2 = (int) (((int) irb.C(f, 2000.0f, 1000.0f, 1.13f)) / (921600.0f / (i5 * i4)));
        if (i3 >= C2) {
        }
    }

    public static native boolean cropOpusFile(String str, String str2, long j, long j2);

    public static void f0(String str, String str2, Context context, ngc ngcVar) {
        id idVar;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || context == null) {
            return;
        }
        File file = new File(str);
        File file2 = new File(str2);
        if (!file.exists() || !file2.exists()) {
            g0(str, context, 0, null, null, ngcVar);
            return;
        }
        if (hl.H1(Uri.fromFile(file), 0) || hl.H1(Uri.fromFile(file2), 0)) {
            return;
        }
        byte b = 1;
        boolean[] zArr = {false};
        boolean[] zArr2 = new boolean[1];
        try {
            id idVar2 = new id(2, null, context);
            idVar2.m(xd6.M0(2131748525, null));
            idVar2.setCanceledOnTouchOutside(false);
            idVar2.setCancelable(true);
            idVar2.setOnCancelListener(new bo1(zArr, (byte) 3));
            hl.e3(new qp6(zArr2, idVar2, b), 250L);
            idVar = idVar2;
        } catch (Exception e) {
            ed4.g(e, true);
            idVar = null;
        }
        new Thread(new ib7(file, file2, zArr, ngcVar, idVar, zArr2)).start();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void g0(String str, Context context, int i, String str2, String str3, ngc ngcVar) {
        File file;
        id idVar;
        if (str == null || context == null) {
            return;
        }
        byte b = 0;
        if (!TextUtils.isEmpty(str)) {
            File file2 = new File(str);
            if (file2.exists() && !hl.H1(Uri.fromFile(file2), 0)) {
                file = file2;
                if (file == null) {
                    boolean[] zArr = {false};
                    if (file.exists()) {
                        boolean[] zArr2 = new boolean[1];
                        if (i != 0) {
                            try {
                                id idVar2 = new id(2, null, context);
                                idVar2.m(xd6.M0(2131748525, null));
                                idVar2.setCanceledOnTouchOutside(false);
                                idVar2.setCancelable(true);
                                idVar2.setOnCancelListener(new bo1(zArr, (byte) 2));
                                hl.e3(new qp6(zArr2, idVar2, b), 250L);
                                idVar = idVar2;
                            } catch (Exception e) {
                                ed4.g(e, true);
                            }
                            new Thread(new l84(i, file, str2, idVar, zArr, str3, ngcVar, zArr2)).start();
                            return;
                        }
                        idVar = null;
                        new Thread(new l84(i, file, str2, idVar, zArr, str3, ngcVar, zArr2)).start();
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

    public static native byte[] getWaveform(String str);

    public static Uri h0(int i, File file, String str) {
        Uri contentUri;
        try {
            ContentValues contentValues = new ContentValues();
            String E = zc4.E(file);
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
                    str = hl.q0(0, E);
                }
                contentUri = MediaStore.Images.Media.getContentUri("external_primary");
                contentValues.put("relative_path", new File(Environment.DIRECTORY_PICTURES, "Telegram") + File.separator);
                contentValues.put("_display_name", str);
                contentValues.put("mime_type", mimeTypeFromExtension);
            } else if (i == 1) {
                if (str == null) {
                    str = hl.q0(1, E);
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
                hl.D(fileInputStream, a.b.getContentResolver().openOutputStream(insert));
                fileInputStream.close();
            }
            return insert;
        } catch (Exception e) {
            ed4.g(e, true);
            return null;
        }
    }

    public static void i0(Context context, k5 k5Var, ArrayList arrayList, oh7 oh7Var) {
        if (arrayList.isEmpty()) {
            return;
        }
        qq6 qq6Var = new qq6();
        qq6Var.d = new HashMap();
        qq6Var.a = k5Var;
        qq6Var.c = arrayList;
        qq6Var.s = oh7Var;
        qq6Var.w = ((a77) arrayList.get(0)).I3();
        int i = k5Var.a;
        lq7.f(i).a(qq6Var, lq7.Y1);
        lq7.f(i).a(qq6Var, lq7.X1);
        lq7.f(i).a(qq6Var, lq7.Z1);
        id idVar = new id(2, PhotoViewer.r0().V0() ? new j63() : null, context);
        qq6Var.b = idVar;
        idVar.m(xd6.M0(2131748525, null));
        idVar.setCancelable(true);
        idVar.I = true;
        idVar.setOnCancelListener(new cs0(qq6Var, (byte) 12));
        hl.e3(new pq6(qq6Var, (byte) 1), 250L);
        new Thread(new pq6(qq6Var, (byte) 2)).start();
    }

    public static native int isOpusFile(String str);

    public static native boolean joinOpusFiles(String str, String str2, String str3);

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0034, code lost:
    
        if (r1.getProfileConnectionState(1) != 2) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void l0(boolean z) {
        AudioManager audioManager = (AudioManager) a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
        if (qia.r0 && !e0f.d("android.permission.BLUETOOTH_CONNECT")) {
            qia.r0 = false;
            qia.x();
        }
        if (!(audioManager.isBluetoothScoAvailableOffCall() && qia.r0) && z) {
            return;
        }
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter != null) {
            try {
            } catch (SecurityException unused) {
                return;
            } catch (Throwable th) {
                ed4.g(th, true);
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
    
        ed4.g(r0, true);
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
        int i2 = 0;
        try {
            try {
                String r = zc4.r(y(uri));
                if (r == null) {
                    int p = qia.p();
                    qia.x();
                    Locale locale = Locale.US;
                    r = p + "." + str;
                }
                file = hl.g1();
                try {
                    file.mkdirs();
                    if (!hl.H1(Uri.fromFile(file), 0)) {
                        int i3 = 0;
                        do {
                            File g1 = hl.g1();
                            if (i3 == 0) {
                                file2 = new File(g1, r);
                            } else {
                                int lastIndexOf = r.lastIndexOf(".");
                                if (lastIndexOf > 0) {
                                    file = new File(g1, r.substring(0, lastIndexOf) + " (" + i3 + ")" + r.substring(lastIndexOf));
                                    i3++;
                                } else {
                                    file2 = new File(g1, r + " (" + i3 + ")");
                                }
                            }
                            file = file2;
                            i3++;
                        } while (file.exists());
                        inputStream = a.b.getContentResolver().openInputStream(uri);
                        try {
                            if (inputStream instanceof FileInputStream) {
                                FileInputStream fileInputStream = (FileInputStream) inputStream;
                                try {
                                    r8 = FileDescriptor.class.getDeclaredMethod("getInt$", null);
                                    if (hl.H1(null, ((Integer) r8.invoke(fileInputStream.getFD(), null)).intValue())) {
                                        try {
                                            inputStream.close();
                                        } catch (Exception e) {
                                            ed4.g(e, true);
                                        }
                                        if (j > 0) {
                                        }
                                    }
                                } catch (Throwable th2) {
                                    ed4.g(th2, true);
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
                                            long j2 = i;
                                            if (j2 > j) {
                                                try {
                                                    inputStream.close();
                                                } catch (Exception e2) {
                                                    ed4.g(e2, true);
                                                }
                                                try {
                                                    r8.close();
                                                } catch (Exception e3) {
                                                    ed4.g(e3, true);
                                                }
                                                if (j > 0) {
                                                }
                                            }
                                        }
                                    } catch (Exception e4) {
                                        e = e4;
                                        i2 = i;
                                        ed4.g(e, true);
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                            } catch (Exception e5) {
                                                ed4.g(e5, true);
                                            }
                                        }
                                        if (r8 != 0) {
                                            try {
                                                r8.close();
                                            } catch (Exception e6) {
                                                ed4.g(e6, true);
                                            }
                                        }
                                        if (j > 0) {
                                        }
                                        return null;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        i2 = i;
                                        fileOutputStream = r8;
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                            } catch (Exception e7) {
                                                ed4.g(e7, true);
                                            }
                                        }
                                        if (fileOutputStream != null) {
                                            try {
                                                fileOutputStream.close();
                                            } catch (Exception e8) {
                                                ed4.g(e8, true);
                                            }
                                        }
                                        if (j > 0) {
                                            throw th;
                                        }
                                        if (i2 <= j) {
                                            throw th;
                                        }
                                        file.delete();
                                        throw th;
                                    }
                                }
                            } catch (Exception e9) {
                                e = e9;
                            }
                        } catch (Exception e10) {
                            e = e10;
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
                } catch (Exception e11) {
                    e = e11;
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
        } catch (Exception e12) {
            e = e12;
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
        } catch (Exception e13) {
            ed4.g(e13, true);
        }
        if (j > 0) {
            file.delete();
        }
        return absolutePath;
    }

    public static File r(String str) {
        File file;
        try {
            File g1 = hl.g1();
            g1.mkdirs();
            if (hl.H1(Uri.fromFile(g1), 0)) {
                return null;
            }
            int i = 0;
            do {
                File g12 = hl.g1();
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
            ed4.g(e, true);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int s(int i, int i2, int i3, boolean z) {
        MediaCodec createEncoderByType;
        String str = i + "" + i2 + "" + i3;
        ConcurrentHashMap concurrentHashMap = W1;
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
                    return i3;
                }
            }
            MediaFormat createVideoFormat = MediaFormat.createVideoFormat("video/avc", i, i2);
            createVideoFormat.setInteger("color-format", 2130708361);
            createVideoFormat.setInteger("max-bitrate", i3);
            createVideoFormat.setInteger("bitrate", i3);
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
        MediaFormat createVideoFormat2 = MediaFormat.createVideoFormat("video/avc", i, i2);
        createVideoFormat2.setInteger("color-format", 2130708361);
        createVideoFormat2.setInteger("max-bitrate", i3);
        createVideoFormat2.setInteger("bitrate", i3);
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
            for (AudioDeviceInfo audioDeviceInfo : ls7.p0.getDevices(2)) {
                int type = audioDeviceInfo.getType();
                if ((type == 8 || type == 7 || type == 26 || type == 27 || type == 4 || type == 3) && audioDeviceInfo.isSink()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            ed4.g(e, true);
            return false;
        }
    }

    public static boolean v0(int i) {
        im0 im0Var = gmd.b;
        im0Var.a();
        if (!im0Var.d) {
            return !ef7.s1(i).l4.s0.f;
        }
        im0Var.a();
        return im0Var.e;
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
                } catch (Exception e2) {
                    e = e2;
                    ed4.g(e, true);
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
        } catch (Exception e3) {
            ed4.g(e3, true);
            return "";
        }
    }

    public static MediaController z() {
        MediaController mediaController;
        MediaController mediaController2 = X1;
        if (mediaController2 != null) {
            return mediaController2;
        }
        synchronized (MediaController.class) {
            mediaController = X1;
            if (mediaController == null) {
                mediaController = new MediaController();
                X1 = mediaController;
            }
        }
        return mediaController;
    }

    public final float A(boolean z) {
        return z ? this.r0 : this.q0;
    }

    public final void A0(cv1 cv1Var) {
        if (cv1Var != null) {
            if ((this.f == null && this.n == null) || this.e == null) {
                return;
            }
            if (!qia.k(false)) {
                a77 a77Var = this.v0;
                if (a77Var == null) {
                    return;
                }
                if (!a77.Q4(a77Var.k) && !this.v0.g4()) {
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
            Utilities.e.c(new kp6(this, (byte) 4));
            this.Q = true;
        }
    }

    public final long B(a77 a77Var) {
        a77 a77Var2 = this.v0;
        if ((this.j0 != null || this.F0 != null) && a77Var != null && a77Var2 != null && K(a77Var)) {
            try {
                jjc jjcVar = this.j0;
                if (jjcVar != null) {
                    return jjcVar.S();
                }
                jjc jjcVar2 = this.F0;
                if (jjcVar2 != null) {
                    return jjcVar2.S();
                }
            } catch (Exception unused) {
            }
        }
        return -1L;
    }

    public final void B0(int i, long j, a77 a77Var, a77 a77Var2, TL_stories.StoryItem storyItem, int i2, boolean z, u8a u8aVar, long j2, k97 k97Var) {
        a77 a77Var3 = this.v0;
        boolean z2 = (a77Var3 == null || !H(a77Var3) || G()) ? false : true;
        this.y0 = z;
        b0(true);
        try {
            this.L0.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (this.I1 && !a0()) {
            hl.d3(new jt2(i, i2, (byte) 5));
            return;
        }
        if (!v0(i)) {
            if (g11.a) {
                ed4.b("AudioRecorder legacy selected: account=" + i + ", dialog=" + j + ", guid=" + i2);
            }
            mp6 mp6Var = new mp6(this, i, i2, j, j2, k97Var, a77Var2, a77Var, storyItem, u8aVar);
            this.M1 = mp6Var;
            this.N1.d(mp6Var, z2 ? 500L : 50L);
            return;
        }
        this.I1 = true;
        this.J1 = false;
        this.K1 = false;
        this.i1 = i;
        this.h1 = i2;
        this.n1 = j;
        this.p1 = j2;
        this.q1 = k97Var;
        this.o1 = a77Var2 == null ? 0L : a77.b2(i, a77Var2.k, false, false);
        this.r1 = a77Var;
        this.s1 = a77Var2;
        this.t1 = storyItem;
        this.u1 = u8aVar;
        this.j1 = null;
        this.k1 = null;
        this.l1 = 0L;
        this.m1 = 0;
        this.w1 = 0L;
        this.C1 = (byte) 0;
        op6 op6Var = new op6(this, i, j, i2, (byte) 0);
        this.H1 = op6Var;
        hl.e3(op6Var, z2 ? 500L : 50L);
    }

    public final void C0() {
        if (this.c0.isEmpty()) {
            return;
        }
        zq6 zq6Var = (zq6) this.c0.get(0);
        nic nicVar = zq6Var.b;
        synchronized (this.b) {
            if (nicVar != null) {
                nicVar.V = false;
            }
        }
        new Thread(new hb6(zq6Var, (byte) 16)).start();
    }

    public final boolean D() {
        ArrayList arrayList;
        a77 a77Var = this.v0;
        return a77Var == null || !(a77.Q4(a77Var.k) || this.v0.g4()) || (arrayList = this.f0) == null || arrayList.size() <= 1 || !this.f0.contains(this.v0) || this.f0.indexOf(this.v0) >= this.f0.size() - 1;
    }

    public final void D0() {
        synchronized (this.A0) {
            Timer timer = this.z0;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.z0 = null;
                } catch (Exception e) {
                    ed4.g(e, true);
                }
            }
        }
    }

    public final void E() {
        ImageView imageView = this.J0;
        if (imageView != null) {
            hl.C2(imageView);
            this.J0.setImageDrawable(null);
            this.J0 = null;
        }
    }

    public final void E0(cv1 cv1Var, boolean z, boolean z2) {
        if (this.P) {
            this.P = false;
            return;
        }
        if (z2) {
            if (this.g1 == null || J()) {
                F0(z ? 2 : 0, 0, false, false);
            } else {
                H0(false);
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
        Utilities.e.c(new kp6(this, (byte) 3));
        PowerManager.WakeLock wakeLock = this.d;
        if (wakeLock == null || !wakeLock.isHeld()) {
            return;
        }
        this.d.release();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F0(final int i, final int i2, final boolean z, final boolean z2) {
        u20 u20Var;
        if (!this.I1) {
            mp6 mp6Var = this.M1;
            gp3 gp3Var = this.N1;
            if (mp6Var != null) {
                gp3Var.a(mp6Var);
                this.M1 = null;
            }
            gp3Var.c(new Runnable() { // from class: yp6
                @Override // java.lang.Runnable
                public final void run() {
                    ConcurrentHashMap concurrentHashMap = MediaController.W1;
                    MediaController mediaController = MediaController.this;
                    byte b = mediaController.C1;
                    byte b2 = i;
                    boolean z3 = z;
                    int i3 = i2;
                    boolean z4 = z2;
                    if (b == 3) {
                        mediaController.C1 = (byte) 0;
                        mediaController.G0(b2, i3, z3, z4);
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
                        mediaController.C1 = b2;
                        mediaController.D1 = z3;
                        mediaController.E1 = i3;
                        mediaController.F1 = z4;
                        audioRecord.stop();
                        MediaController.l0(false);
                    } catch (Exception e) {
                        ed4.g(e, true);
                        if (mediaController.k1 != null) {
                            if (g11.a) {
                                ed4.d("delete voice file");
                            }
                            mediaController.k1.delete();
                        }
                    }
                    if (b2 == 0) {
                        mediaController.G0(0, 0, false, false);
                    }
                    try {
                        mediaController.L0.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    hl.d3(new jw1(mediaController, b2, (byte) 4));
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
            this.E1 = i2;
            this.F1 = z2;
            p(m20Var);
            return;
        }
        if (this.J1) {
            if (this.C1 == 3) {
                this.C1 = i;
                this.D1 = z;
                this.E1 = i2;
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
        op6 op6Var = this.H1;
        if (op6Var != null) {
            hl.r(op6Var);
            this.H1 = null;
        }
        this.J1 = true;
        this.C1 = i;
        this.D1 = z;
        this.E1 = i2;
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
                int i3 = h30Var.e().a;
                if (u20Var3.g && (i3 == 3 || i3 == 5)) {
                    u20Var3.g = false;
                    h30Var.h();
                }
            }
        }
        try {
            this.L0.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        final int i4 = this.i1;
        final int i5 = this.h1;
        hl.d3(new Runnable() { // from class: np6
            @Override // java.lang.Runnable
            public final void run() {
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                lq7.f(i4).k(lq7.n2, Integer.valueOf(i5), Integer.valueOf(i == 2 ? 1 : 0));
            }
        });
    }

    public final boolean G() {
        return this.h0 || this.B0;
    }

    public final void G0(final int i, final int i2, final boolean z, final boolean z2) {
        final MediaController mediaController;
        final File file;
        if (i == 0 || (file = this.k1) == null) {
            mediaController = this;
            t60.b(mediaController.k1);
            File file2 = mediaController.k1;
            if (file2 != null) {
                file2.delete();
            }
            mediaController.b0(false);
        } else {
            final TLRPC.TL_document tL_document = this.g1;
            final File file3 = this.j1;
            if (g11.a) {
                ed4.b("stop recording internal filename " + this.k1.getPath());
            }
            mediaController = this;
            mediaController.O1.c(new Runnable() { // from class: rp6
                @Override // java.lang.Runnable
                public final void run() {
                    ConcurrentHashMap concurrentHashMap = MediaController.W1;
                    MediaController.this.O(file3, file, tL_document, i, z, i2, z2);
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
            ed4.g(e, true);
        }
        mediaController.g1 = null;
        mediaController.j1 = null;
        mediaController.k1 = null;
        mediaController.y0 = false;
        mediaController.r = false;
        mediaController.P = false;
    }

    public final boolean H(a77 a77Var) {
        a77 a77Var2;
        boolean z;
        if (a77Var != null && a77Var.j2) {
            return false;
        }
        if ((this.j0 == null && this.F0 == null) || a77Var == null || (a77Var2 = this.v0) == null) {
            return false;
        }
        long j = a77Var2.T;
        if (j != 0 && j == a77Var.T) {
            z = this.B0;
        } else {
            if (!K(a77Var)) {
                return false;
            }
            z = this.B0;
        }
        return !z;
    }

    public final void H0(boolean z) {
        if (!this.I1) {
            this.N1.c(new lp6(this, z, r1));
            return;
        }
        this.K1 = z;
        u20 u20Var = this.G1;
        if (u20Var != null) {
            if (u20Var.b()) {
                b0(true);
                l0(true);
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
                    long j2 = h30Var2.s;
                    r1 = j2 >= h30.r(h30Var2.p) ? (byte) 1 : (byte) 0;
                    h30Var2.k(1);
                    long j3 = ((j2 - j) * 48000) / 1000;
                    h30Var2.p = j3;
                    h30Var2.r = 0L;
                    h30Var2.s = h30.r(j3);
                    h30Var2.d();
                    h30Var2.h.b("resume prefix selected: source=" + f30Var.b.getName() + ", trim=" + j + ".." + j2);
                    File file = f30Var.b;
                    if (r1 != 0) {
                        j2 = -1;
                    }
                    h30Var2.u(j, j2, file);
                }
            }
        }
    }

    public final boolean I() {
        return (this.M1 == null && this.H1 == null && this.g1 == null) ? false : true;
    }

    public final boolean I0(int i, ArrayList arrayList) {
        a77 a77Var;
        int i2;
        a77 a77Var2;
        int i3 = this.V0;
        boolean z = ConnectionsManager.getInstance(wec.t0).getConnectionState() == 2;
        this.V0 += i;
        if (z) {
            while (this.V0 < arrayList.size() && (i2 = this.V0) >= 0 && ((a77Var2 = (a77) arrayList.get(i2)) == null || !a77Var2.z0)) {
                this.V0 += i;
            }
        }
        if (this.V0 < arrayList.size() && this.V0 >= 0) {
            return false;
        }
        this.V0 = this.V0 >= arrayList.size() ? 0 : arrayList.size() - 1;
        if (z) {
            while (true) {
                int i4 = this.V0;
                if (i4 < 0 || i4 >= arrayList.size()) {
                    break;
                }
                int i5 = this.V0;
                if (i > 0) {
                    if (i5 > i3) {
                        break;
                    }
                    a77Var = (a77) arrayList.get(i5);
                    if (a77Var == null && a77Var.z0) {
                        break;
                    }
                    this.V0 += i;
                } else {
                    if (i5 < i3) {
                        break;
                    }
                    a77Var = (a77) arrayList.get(i5);
                    if (a77Var == null) {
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

    public final boolean J() {
        if (!this.I1) {
            return this.e1;
        }
        u20 u20Var = this.G1;
        return u20Var != null && u20Var.b();
    }

    public final void J0() {
        a77 a77Var = this.v0;
        if (a77Var != null && G() && this.i0 && (a77.Q4(a77Var.k) || a77Var.I3())) {
            V(a77Var);
        }
        this.i0 = false;
    }

    public final boolean K(a77 a77Var) {
        a77 a77Var2 = this.v0;
        if (a77Var2 != null && a77.B0(a77Var2.k) == a77.B0(a77Var.k) && this.v0.e1() == a77Var.e1()) {
            if ((this.v0.T == 0) == (a77Var.T == 0)) {
                return true;
            }
        }
        return false;
    }

    public final void K0(File file, long j, byte[] bArr) {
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

    public final void L0(a77 a77Var, int[] iArr, boolean z, boolean z2, int i) {
        a77 a77Var2;
        if (this.F0 != null) {
            if (i == 4 || i == 1) {
                try {
                    this.K0.getWindow().clearFlags(128);
                } catch (Exception e) {
                    ed4.g(e, true);
                }
            } else {
                try {
                    this.K0.getWindow().addFlags(128);
                } catch (Exception e2) {
                    ed4.g(e2, true);
                }
            }
            fq6 fq6Var = this.d1;
            if (i == 3) {
                this.G0 = true;
                a77 a77Var3 = this.v0;
                if (a77Var3 != null && (a77.K4(a77Var3.k) || this.v0.g4())) {
                    hl.r(fq6Var);
                    zc4.H(a77Var.K1).a0(this.v0.F0(), true, false);
                }
                this.Q0 = true;
                return;
            }
            if (i == 2) {
                if (!z2 || (a77Var2 = this.v0) == null) {
                    return;
                }
                if (a77.K4(a77Var2.k) || this.v0.g4()) {
                    if (this.G0) {
                        fq6Var.run();
                        return;
                    } else {
                        hl.e3(fq6Var, 1000L);
                        return;
                    }
                }
                return;
            }
            if (this.F0.c0() && i == 4) {
                a77 a77Var4 = this.v0;
                if (a77Var4 == null || !a77.K4(a77Var4.k) || z || (iArr != null && iArr[0] >= 4)) {
                    if (d0()) {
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

    public final File M(File file, File file2, TLRPC.TL_document tL_document) {
        if (file != null && file2 != null) {
            cq6 cq6Var = new cq6(zc4.A(1), System.currentTimeMillis() + "_" + zc4.s(null, tL_document));
            if (joinOpusFiles(file.getAbsolutePath(), file2.getAbsolutePath(), cq6Var.getAbsolutePath())) {
                file2.delete();
                if (file2 == this.k1) {
                    this.k1 = cq6Var;
                }
                file2 = cq6Var;
            }
            file.delete();
            if (file == this.j1) {
                this.j1 = null;
            }
        }
        return file2;
    }

    public final void N(final int i, final int i2, long j, long j2, k97 k97Var, a77 a77Var, a77 a77Var2, TL_stories.StoryItem storyItem, u8a u8aVar) {
        String absolutePath;
        final byte b = 0;
        if (this.f1 != null) {
            hl.d3(new Runnable(this) { // from class: pp6
                public final /* synthetic */ MediaController b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    int i3 = i2;
                    int i4 = i;
                    MediaController mediaController = this.b;
                    switch (b2) {
                        case 0:
                            ConcurrentHashMap concurrentHashMap = MediaController.W1;
                            mediaController.M1 = null;
                            lq7.f(i4).k(lq7.m2, Integer.valueOf(i3));
                            break;
                        case 1:
                            ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                            mediaController.M1 = null;
                            lq7.f(i4).k(lq7.m2, Integer.valueOf(i3));
                            break;
                        case 2:
                            ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                            mediaController.M1 = null;
                            lq7.f(i4).k(lq7.m2, Integer.valueOf(i3));
                            break;
                        default:
                            ConcurrentHashMap concurrentHashMap4 = MediaController.W1;
                            mediaController.M1 = null;
                            lq7.f(i4).k(lq7.l2, Integer.valueOf(i3), Boolean.TRUE);
                            break;
                    }
                }
            });
            return;
        }
        final byte b2 = 1;
        l0(true);
        this.C1 = (byte) 0;
        TLRPC.TL_document tL_document = new TLRPC.TL_document();
        this.g1 = tL_document;
        this.h1 = i2;
        tL_document.file_reference = new byte[0];
        tL_document.dc_id = TLObject.FLAG_31;
        tL_document.id = qia.p();
        this.g1.user_id = wec.h(i).e();
        TLRPC.TL_document tL_document2 = this.g1;
        tL_document2.mime_type = "audio/ogg";
        tL_document2.file_reference = new byte[0];
        qia.x();
        this.k1 = new eq6(zc4.A(1), System.currentTimeMillis() + "_" + zc4.s(null, this.g1));
        zc4.A(4).mkdirs();
        if (g11.a) {
            ed4.b("start recording internal " + this.k1.getPath() + " " + this.k1.exists());
        }
        File file = this.k1;
        Set set = t60.a;
        if (file != null && (absolutePath = file.getAbsolutePath()) != null) {
            t60.a.add(absolutePath);
        }
        try {
            if (startRecord(this.k1.getPath(), this.B1) == 0) {
                hl.d3(new Runnable(this) { // from class: pp6
                    public final /* synthetic */ MediaController b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        int i3 = i2;
                        int i4 = i;
                        MediaController mediaController = this.b;
                        switch (b22) {
                            case 0:
                                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                                mediaController.M1 = null;
                                lq7.f(i4).k(lq7.m2, Integer.valueOf(i3));
                                break;
                            case 1:
                                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                                mediaController.M1 = null;
                                lq7.f(i4).k(lq7.m2, Integer.valueOf(i3));
                                break;
                            case 2:
                                ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                                mediaController.M1 = null;
                                lq7.f(i4).k(lq7.m2, Integer.valueOf(i3));
                                break;
                            default:
                                ConcurrentHashMap concurrentHashMap4 = MediaController.W1;
                                mediaController.M1 = null;
                                lq7.f(i4).k(lq7.l2, Integer.valueOf(i3), Boolean.TRUE);
                                break;
                        }
                    }
                });
                if (g11.a) {
                    ed4.b("cant init encoder");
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
            this.p1 = j2;
            this.q1 = k97Var;
            this.o1 = a77Var != null ? a77.b2(this.i1, a77Var.k, false, false) : 0L;
            this.i1 = i;
            this.r1 = a77Var2;
            this.s1 = a77Var;
            this.t1 = storyItem;
            this.u1 = u8aVar;
            this.z1.rewind();
            this.f1.startRecording();
            this.N1.c(this.P1);
            final byte b3 = 3;
            hl.d3(new Runnable(this) { // from class: pp6
                public final /* synthetic */ MediaController b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b3;
                    int i3 = i2;
                    int i4 = i;
                    MediaController mediaController = this.b;
                    switch (b22) {
                        case 0:
                            ConcurrentHashMap concurrentHashMap = MediaController.W1;
                            mediaController.M1 = null;
                            lq7.f(i4).k(lq7.m2, Integer.valueOf(i3));
                            break;
                        case 1:
                            ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                            mediaController.M1 = null;
                            lq7.f(i4).k(lq7.m2, Integer.valueOf(i3));
                            break;
                        case 2:
                            ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                            mediaController.M1 = null;
                            lq7.f(i4).k(lq7.m2, Integer.valueOf(i3));
                            break;
                        default:
                            ConcurrentHashMap concurrentHashMap4 = MediaController.W1;
                            mediaController.M1 = null;
                            lq7.f(i4).k(lq7.l2, Integer.valueOf(i3), Boolean.TRUE);
                            break;
                    }
                }
            });
        } catch (Exception e) {
            ed4.g(e, true);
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
            } catch (Exception e2) {
                ed4.g(e2, true);
            }
            l0(false);
            final byte b4 = 2;
            hl.d3(new Runnable(this) { // from class: pp6
                public final /* synthetic */ MediaController b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b4;
                    int i3 = i2;
                    int i4 = i;
                    MediaController mediaController = this.b;
                    switch (b22) {
                        case 0:
                            ConcurrentHashMap concurrentHashMap = MediaController.W1;
                            mediaController.M1 = null;
                            lq7.f(i4).k(lq7.m2, Integer.valueOf(i3));
                            break;
                        case 1:
                            ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                            mediaController.M1 = null;
                            lq7.f(i4).k(lq7.m2, Integer.valueOf(i3));
                            break;
                        case 2:
                            ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                            mediaController.M1 = null;
                            lq7.f(i4).k(lq7.m2, Integer.valueOf(i3));
                            break;
                        default:
                            ConcurrentHashMap concurrentHashMap4 = MediaController.W1;
                            mediaController.M1 = null;
                            lq7.f(i4).k(lq7.l2, Integer.valueOf(i3), Boolean.TRUE);
                            break;
                    }
                }
            });
        }
    }

    public final /* synthetic */ void O(File file, File file2, final TLRPC.TL_document tL_document, final int i, final boolean z, final int i2, final boolean z2) {
        stopRecord();
        final File M = M(file, file2, tL_document);
        if (M == null) {
            if (g11.a) {
                ed4.b("stop recording recordingAudioFileToSend == null in queue");
                return;
            }
            return;
        }
        if (g11.a) {
            ed4.b("stop recording internal in queue " + M.exists() + " " + M.length());
        }
        hl.d3(new Runnable() { // from class: up6
            @Override // java.lang.Runnable
            public final void run() {
                boolean z3;
                char c;
                byte b;
                String str;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                MediaController mediaController = MediaController.this;
                mediaController.getClass();
                boolean z4 = g11.a;
                File file3 = M;
                if (z4) {
                    ed4.b("stop recording internal ".concat(file3.exists() + " " + file3.length() + "  recordTimeCount " + mediaController.l1 + " writedFrames" + mediaController.m1));
                }
                if (!file3.exists()) {
                    ed4.g(new RuntimeException("file not found :( recordTimeCount " + mediaController.l1 + " writedFrames" + mediaController.m1), true);
                }
                qu6.d0(mediaController.i1).E1(mediaController.n1, mediaController.o1, null);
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
                    byte b2 = i;
                    if (b2 == 1) {
                        c = 1;
                        b = 2;
                        z3 = false;
                        iba f = iba.f(tL_document2, null, file3.getAbsolutePath(), mediaController.n1, mediaController.r1, mediaController.s1, null, null, null, null, z, i2, 0, z2 ? Integer.MAX_VALUE : 0, null, null, false);
                        f.R = mediaController.p1;
                        f.T = mediaController.q1;
                        f.H = mediaController.t1;
                        f.K = mediaController.u1;
                        f.Q = 0L;
                        kba.B(mediaController.i1).q0(f);
                    } else {
                        c = 1;
                        b = 2;
                        z3 = false;
                    }
                    lq7 f2 = lq7.f(mediaController.i1);
                    Integer valueOf = Integer.valueOf(mediaController.h1);
                    if (b2 == b) {
                        str = file3.getAbsolutePath();
                    } else {
                        tL_document2 = null;
                        str = null;
                    }
                    Object[] objArr = new Object[3];
                    objArr[z3 ? 1 : 0] = valueOf;
                    objArr[c] = tL_document2;
                    objArr[b] = str;
                    f2.k(lq7.r2, objArr);
                } else {
                    z3 = false;
                    lq7.f(mediaController.i1).k(lq7.s2, Integer.valueOf(mediaController.h1), Boolean.FALSE, Integer.valueOf((int) j));
                    t60.b(file3);
                    file3.delete();
                }
                mediaController.b0(z3);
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
        hl.d3(new lg((Object) this, (Object) M, z, (Object) tL_document, (byte) 24));
    }

    public final void Q() {
        this.j1 = this.k1;
        dq6 dq6Var = new dq6(zc4.A(1), System.currentTimeMillis() + "_" + zc4.s(null, this.g1), (byte) 1);
        this.k1 = dq6Var;
        if (startRecord(dq6Var.getPath(), this.B1) != 0) {
            hl.d3(new kp6(this, (byte) 7));
            return;
        }
        hl.d3(new kp6(this, (byte) 6));
        if (g11.a) {
            ed4.b("cant resume audio encoder");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S() {
        a77 a77Var;
        int i;
        long j;
        long j2;
        long j3;
        TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal;
        ze7 ze7Var = this.R0;
        if (ze7Var != null) {
            ze7Var.b();
            return;
        }
        if (this.Y0 || (a77Var = this.v0) == null || a77Var.r1 || ig3.B(a77.B0(a77Var.k)) || (i = this.a1) == 0) {
            return;
        }
        vq6 vq6Var = this.D0;
        byte b = 0;
        if (vq6Var == null) {
            boolean[] zArr = this.X0;
            boolean z = zArr[0];
            int[] iArr = this.c1;
            if (!z) {
                this.Y0 = true;
                qu6.d0(k5.a(this.v0.K1).a).Q0(a77.B0(this.v0.k), 50, iArr[0], 0, 4, this.b1, 1, this.a1, 0, null, null);
                return;
            } else {
                if (this.Z0 == 0 || zArr[1]) {
                    return;
                }
                this.Y0 = true;
                qu6.d0(k5.a(this.v0.K1).a).Q0(this.Z0, 50, iArr[0], 0, 4, 0L, 1, this.a1, 0, null, null);
                return;
            }
        }
        if (vq6Var.g) {
            return;
        }
        ArrayList arrayList = this.S0;
        if (arrayList.isEmpty()) {
            return;
        }
        int i2 = ((a77) arrayList.get(0)).K1;
        if (this.D0.c != 0) {
            TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
            vq6 vq6Var2 = this.D0;
            tL_messages_search.q = vq6Var2.a;
            tL_messages_search.limit = 20;
            ti4 ti4Var = vq6Var2.b;
            tL_messages_search.filter = ti4Var == null ? new TLRPC.TL_inputMessagesFilterEmpty() : ti4Var.e;
            tL_messages_search.peer = ef7.s1(k5.a(i2).a).j1(this.D0.c);
            tL_messages_search.offset_id = ((a77) b00.g(1, arrayList)).e1();
            vq6 vq6Var3 = this.D0;
            long j4 = vq6Var3.d;
            if (j4 > 0) {
                tL_messages_search.min_date = (int) (j4 / 1000);
            }
            long j5 = vq6Var3.e;
            tL_messages_searchGlobal = tL_messages_search;
            if (j5 > 0) {
                tL_messages_search.min_date = (int) (j5 / 1000);
                tL_messages_searchGlobal = tL_messages_search;
            }
        } else {
            TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = new TLRPC.TL_messages_searchGlobal();
            tL_messages_searchGlobal2.limit = 20;
            vq6 vq6Var4 = this.D0;
            tL_messages_searchGlobal2.q = vq6Var4.a;
            tL_messages_searchGlobal2.filter = vq6Var4.b.e;
            a77 a77Var2 = (a77) b00.g(1, arrayList);
            tL_messages_searchGlobal2.offset_id = a77Var2.e1();
            vq6 vq6Var5 = this.D0;
            tL_messages_searchGlobal2.offset_rate = vq6Var5.h;
            tL_messages_searchGlobal2.flags |= 1;
            tL_messages_searchGlobal2.folder_id = vq6Var5.i ? 1 : 0;
            TLRPC.Peer peer = a77Var2.k.peer_id;
            long j6 = peer.channel_id;
            if (j6 == 0) {
                j6 = peer.chat_id;
                if (j6 == 0) {
                    j = peer.user_id;
                    tL_messages_searchGlobal2.offset_peer = ef7.s1(i2).j1(j);
                    vq6 vq6Var6 = this.D0;
                    j2 = vq6Var6.d;
                    if (j2 > 0) {
                        tL_messages_searchGlobal2.min_date = (int) (j2 / 1000);
                    }
                    j3 = vq6Var6.e;
                    tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    if (j3 > 0) {
                        tL_messages_searchGlobal2.min_date = (int) (j3 / 1000);
                        tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    }
                }
            }
            j = -j6;
            tL_messages_searchGlobal2.offset_peer = ef7.s1(i2).j1(j);
            vq6 vq6Var62 = this.D0;
            j2 = vq6Var62.d;
            if (j2 > 0) {
            }
            j3 = vq6Var62.e;
            tL_messages_searchGlobal = tL_messages_searchGlobal2;
            if (j3 > 0) {
            }
        }
        this.Y0 = true;
        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_searchGlobal, new tp6(this, i, i2, b));
    }

    public final boolean U(a77 a77Var, boolean z) {
        if ((this.j0 != null || this.F0 != null) && a77Var != null && this.v0 != null && K(a77Var)) {
            D0();
            try {
                if (this.j0 == null) {
                    jjc jjcVar = this.F0;
                    if (jjcVar != null) {
                        jjcVar.f0();
                    }
                } else if (!z || go.w() || a77.Q4(this.v0.k) || this.v0.L0() * (1.0f - this.v0.b0) <= 1.0d || !LaunchActivity.G1) {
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
                    this.R1.addListener(new cf5((Object) this, (byte) 14));
                    this.R1.start();
                }
                this.h0 = true;
                lq7.f(this.v0.K1).k(lq7.g2, Integer.valueOf(this.v0.e1()));
                try {
                    go.b(1);
                    if (!this.U1) {
                        if (uh2.G().H()) {
                            uh2.G().V(x());
                        }
                        go.z(false);
                    }
                    return true;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return true;
                }
            } catch (Exception e2) {
                ed4.g(e2, true);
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
    
        ed4.f(r0);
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
    /* JADX WARN: Type inference failed for: r2v50, types: [a77, jjc] */
    /* JADX WARN: Type inference failed for: r2v51 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean V(final a77 a77Var) {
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
        jjc jjcVar;
        PowerManager.WakeLock wakeLock;
        ?? r2;
        sq6 sq6Var;
        TLRPC.TL_inputDocument tL_inputDocument;
        byte[] bArr;
        boolean z7;
        int i = lq7.e2;
        int i2 = lq7.g2;
        if (a77Var == null) {
            return false;
        }
        i();
        final byte b = 1;
        if (!(this.j0 == null && this.F0 == null) && K(a77Var)) {
            if (this.h0 && ((this.j0 != null || this.F0 != null) && this.v0 != null && K(a77Var))) {
                try {
                    z0(this.v0);
                    ValueAnimator valueAnimator = this.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        this.R1.cancel();
                    }
                    if (a77.Q4(a77Var.k) || a77Var.g4()) {
                        this.Q1 = 1.0f;
                        p0();
                    } else {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Q1, 1.0f);
                        this.R1 = ofFloat;
                        ofFloat.addUpdateListener(this.S1);
                        this.R1.setDuration(300L);
                        this.R1.start();
                    }
                    jjc jjcVar2 = this.j0;
                    if (jjcVar2 != null) {
                        jjcVar2.g0();
                    } else {
                        jjc jjcVar3 = this.F0;
                        if (jjcVar3 != null) {
                            jjcVar3.g0();
                        }
                    }
                    e(a77Var);
                    this.h0 = false;
                    lq7.f(this.v0.K1).k(i2, Integer.valueOf(this.v0.e1()));
                    try {
                        go.b(1);
                        if (!this.U1) {
                            go.z(true);
                        }
                    } catch (Exception e) {
                        ed4.g(e, true);
                    }
                } catch (Exception e2) {
                    ed4.g(e2, true);
                }
            }
            if (!qia.k(true)) {
                A0(this.s);
            }
            return true;
        }
        if (!a77Var.N3() && a77Var.k.media_unread) {
            ef7.s1(a77Var.K1).z3(a77Var);
        }
        boolean z8 = !this.C0;
        a77 a77Var2 = this.v0;
        if (a77Var2 != null) {
            if ((a77Var2.I3() && a77.Q4(a77Var.k)) || a77Var.g4() || a77.K4(a77Var.k)) {
                a77 a77Var3 = this.v0;
                if (a77Var3 != null && a77Var3.I3() && !this.S0.isEmpty()) {
                    this.V1 = new xq6(this.v0);
                }
                z7 = true;
                if (!this.C0) {
                    this.v0.F5();
                    lq7.f(this.v0.K1).k(i, Integer.valueOf(this.v0.e1()), 0);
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
        String str2 = a77Var.k.attachPath;
        if (str2 == null || str2.length() <= 0) {
            j = 0;
            z2 = false;
        } else {
            j = 0;
            file = new File(a77Var.k.attachPath);
            z2 = file.exists();
        }
        file = null;
        if (file != null) {
            N = file;
        } else {
            zc4.H(a77Var.K1);
            N = zc4.N(a77Var.k, false, true);
        }
        if (qia.x0) {
            if (a77Var.I3() || a77Var.g4()) {
                f = 0.0f;
            } else {
                f = 0.0f;
                if (a77.K4(a77Var.k)) {
                }
            }
            if (!a77Var.P5() && !ig3.B(a77Var.A0())) {
                z3 = true;
                if (N == file && !(z2 = N.exists()) && !z3) {
                    zc4.H(a77Var.K1).Y(a77Var.F0(), a77Var, 0, a77Var.P5() ? 2 : 0);
                    this.B0 = true;
                    this.h0 = false;
                    this.E0 = null;
                    this.v0 = a77Var;
                    if (c()) {
                        try {
                            a.b.startService(new Intent(a.b, (Class<?>) MusicPlayerService.class));
                        } catch (Throwable th) {
                            ed4.f(th);
                        }
                    } else {
                        a.b.stopService(new Intent(a.b, (Class<?>) MusicPlayerService.class));
                    }
                    lq7.f(this.v0.K1).k(i2, Integer.valueOf(this.v0.e1()));
                    return true;
                }
                z4 = z2;
                this.B0 = false;
                I3 = a77Var.I3();
                int i3 = a77Var.K1;
                if (I3) {
                    h(i3);
                } else {
                    g(i3);
                }
                ixVar = this.M0;
                if (ixVar != null) {
                    this.N0 = false;
                    ixVar.setDrawingReady(false);
                }
                G4 = a77Var.G4();
                z5 = z;
                if (!a77Var.g4() || G4) {
                    File file3 = file;
                    zc4.H(a77Var.K1).d0(a77Var.F0(), true);
                    this.G0 = false;
                    if (G4) {
                        str = "tg://";
                        file2 = N;
                    } else {
                        str = "tg://";
                        file2 = N;
                        if (a77Var.k.peer_id.channel_id != j || a77Var.b0 > 0.1f) {
                            z6 = false;
                            int[] iArr = (G4 || a77Var.L0() > 30.0d) ? null : new int[]{1};
                            if (!z5) {
                                n();
                            }
                            jjc jjcVar4 = new jjc();
                            this.F0 = jjcVar4;
                            jjcVar4.r0(false);
                            int i4 = this.n0 + 1;
                            this.n0 = i4;
                            final File file4 = file2;
                            String str3 = str;
                            this.F0.K = new jq6(this, i4, a77Var, iArr, z6);
                            this.Q0 = false;
                            if (this.I0 == null || !ef7.s1(a77Var.K1).t2(a77Var.A0(), a77Var.r1)) {
                                w0(null);
                            } else {
                                TextureView textureView = this.H0;
                                if (textureView != null) {
                                    this.F0.z0(textureView);
                                }
                            }
                            if (z4) {
                                if (!a77Var.z0 && file4 != file3) {
                                    final byte b2 = 0;
                                    hl.d3(new Runnable() { // from class: xp6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b3 = b2;
                                            File file5 = file4;
                                            a77 a77Var4 = a77Var;
                                            switch (b3) {
                                                case 0:
                                                    ConcurrentHashMap concurrentHashMap = MediaController.W1;
                                                    lq7.f(a77Var4.K1).k(lq7.Y1, zc4.s(null, a77Var4.F0()), file5);
                                                    break;
                                                default:
                                                    ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                                                    lq7.f(a77Var4.K1).k(lq7.Y1, zc4.s(null, a77Var4.F0()), file5);
                                                    break;
                                            }
                                        }
                                    });
                                }
                                this.F0.i0(Uri.fromFile(file4), "other");
                            } else {
                                try {
                                    int G = zc4.H(a77Var.K1).G(a77Var);
                                    TLRPC.Document F0 = a77Var.F0();
                                    StringBuilder sb = new StringBuilder("?account=");
                                    sb.append(a77Var.K1);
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
                                    sb.append(URLEncoder.encode(zc4.C(F0), "UTF-8"));
                                    sb.append("&reference=");
                                    byte[] bArr2 = F0.file_reference;
                                    if (bArr2 == null) {
                                        bArr2 = new byte[0];
                                    }
                                    sb.append(Utilities.f(bArr2));
                                    this.F0.i0(Uri.parse(str3 + a77Var.S0() + sb.toString()), "other");
                                } catch (Exception e3) {
                                    ed4.f(e3);
                                }
                            }
                            g4 = a77Var.g4();
                            jjc jjcVar5 = this.F0;
                            if (g4) {
                                jjcVar5.w0(this.M ? 0 : 3);
                                if (Math.abs(this.q0 - 1.0f) > 0.001f) {
                                    this.F0.u0(Math.round(this.q0 * 10.0f) / 10.0f);
                                }
                                float f2 = a77Var.c0;
                                if (f2 >= f) {
                                    this.u0 = f2;
                                    a77Var.b0 = f2;
                                    a77Var.c0 = -1.0f;
                                }
                            } else {
                                jjcVar5.w0(3);
                            }
                        }
                    }
                    z6 = true;
                    if (G4) {
                    }
                    if (!z5) {
                    }
                    jjc jjcVar42 = new jjc();
                    this.F0 = jjcVar42;
                    jjcVar42.r0(false);
                    int i42 = this.n0 + 1;
                    this.n0 = i42;
                    final File file42 = file2;
                    String str32 = str;
                    this.F0.K = new jq6(this, i42, a77Var, iArr, z6);
                    this.Q0 = false;
                    if (this.I0 == null) {
                    }
                    w0(null);
                    if (z4) {
                    }
                    g4 = a77Var.g4();
                    jjc jjcVar52 = this.F0;
                    if (g4) {
                    }
                } else {
                    o();
                    try {
                        jjc jjcVar6 = new jjc();
                        this.j0 = jjcVar6;
                        int i5 = this.n0 + 1;
                        this.n0 = i5;
                        jjcVar6.K = new zp6(this, i5, a77Var, (byte) 0);
                        jjcVar6.L = new jnf((byte) 21);
                        if (z4) {
                            if (!a77Var.z0 && N != file) {
                                hl.d3(new Runnable() { // from class: xp6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b;
                                        File file5 = N;
                                        a77 a77Var4 = a77Var;
                                        switch (b3) {
                                            case 0:
                                                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                                                lq7.f(a77Var4.K1).k(lq7.Y1, zc4.s(null, a77Var4.F0()), file5);
                                                break;
                                            default:
                                                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                                                lq7.f(a77Var4.K1).k(lq7.Y1, zc4.s(null, a77Var4.F0()), file5);
                                                break;
                                        }
                                    }
                                });
                            }
                            this.j0.i0(Uri.fromFile(N), "other");
                            this.m0 = false;
                        } else {
                            int G2 = zc4.H(a77Var.K1).G(a77Var);
                            TLRPC.Document F02 = a77Var.F0();
                            StringBuilder sb2 = new StringBuilder("?account=");
                            sb2.append(a77Var.K1);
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
                            sb2.append(URLEncoder.encode(zc4.C(F02), "UTF-8"));
                            sb2.append("&reference=");
                            byte[] bArr3 = F02.file_reference;
                            if (bArr3 == null) {
                                bArr3 = new byte[0];
                            }
                            sb2.append(Utilities.f(bArr3));
                            this.j0.i0(Uri.parse("tg://" + a77Var.S0() + sb2.toString()), "other");
                            this.m0 = true;
                        }
                        if (a77Var.O4()) {
                            String S0 = a77Var.S0();
                            if (S0 != null && a77Var.L0() >= 300.0d) {
                                float f3 = a.b.getSharedPreferences("media_saved_pos", 0).getFloat(S0, -1.0f);
                                if (f3 > f && f3 < 0.99f) {
                                    this.u0 = f3;
                                    a77Var.b0 = f3;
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
                            } catch (Exception e4) {
                                ed4.f(e4);
                            }
                            String S02 = a77Var.S0();
                            if (!TextUtils.isEmpty(S02) && a77Var.L0() >= 600.0d) {
                                float f4 = a.b.getSharedPreferences("media_saved_pos", 0).getFloat(S02, -1.0f);
                                if (f4 > f && f4 < 0.999f) {
                                    this.u0 = f4;
                                    a77Var.b0 = f4;
                                }
                                this.o0 = S02;
                                if (Math.abs(this.r0 - 1.0f) > 0.001f) {
                                    this.j0.u0(Math.round(this.r0 * 10.0f) / 10.0f);
                                }
                            }
                        }
                        float f5 = a77Var.c0;
                        if (f5 >= f) {
                            this.u0 = f5;
                            a77Var.b0 = f5;
                            a77Var.c0 = -1.0f;
                        }
                        if (!a77Var.I3() || a77Var.F0() == null || ig3.B(a77Var.A0())) {
                            sq6 sq6Var2 = this.x0;
                            if (sq6Var2 != null) {
                                sq6Var2.a();
                                this.x0 = null;
                            }
                        } else {
                            sq6 sq6Var3 = this.x0;
                            if (sq6Var3 != null) {
                                if (sq6Var3.a != a77Var.K1) {
                                    sq6Var3.a();
                                }
                                TLRPC.Document F03 = a77Var.F0();
                                tL_inputDocument = new TLRPC.TL_inputDocument();
                                tL_inputDocument.id = F03.id;
                                tL_inputDocument.access_hash = F03.access_hash;
                                bArr = F03.file_reference;
                                tL_inputDocument.file_reference = bArr;
                                if (bArr == null) {
                                    tL_inputDocument.file_reference = new byte[0];
                                }
                                sq6 sq6Var4 = this.x0;
                                hl.r(sq6Var4.e);
                                if (tL_inputDocument.id == j) {
                                    tL_inputDocument = null;
                                }
                                sq6Var4.b = tL_inputDocument;
                                sq6Var4.c = -9223372036854775807L;
                                sq6Var4.d.clear();
                            }
                            this.x0 = new sq6(a77Var.K1);
                            TLRPC.Document F032 = a77Var.F0();
                            tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_inputDocument.id = F032.id;
                            tL_inputDocument.access_hash = F032.access_hash;
                            bArr = F032.file_reference;
                            tL_inputDocument.file_reference = bArr;
                            if (bArr == null) {
                            }
                            sq6 sq6Var42 = this.x0;
                            hl.r(sq6Var42.e);
                            if (tL_inputDocument.id == j) {
                            }
                            sq6Var42.b = tL_inputDocument;
                            sq6Var42.c = -9223372036854775807L;
                            sq6Var42.d.clear();
                        }
                        d74 d74Var = this.j0.d;
                        if (d74Var != null && (sq6Var = this.x0) != null) {
                            d74Var.y(new rq6(sq6Var, d74Var));
                        }
                        this.j0.w0(this.M ? 0 : 3);
                        this.j0.g0();
                        if (a77Var.O4()) {
                            this.Q1 = 1.0f;
                            p0();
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
                    } catch (Exception e5) {
                        ed4.f(e5);
                        lq7 f6 = lq7.f(a77Var.K1);
                        a77 a77Var4 = this.v0;
                        f6.k(i2, Integer.valueOf(a77Var4 != null ? a77Var4.e1() : 0));
                        if (this.j0 == null) {
                            return false;
                        }
                        sq6 sq6Var5 = this.x0;
                        if (sq6Var5 != null) {
                            sq6Var5.a();
                            r2 = 0;
                            this.x0 = null;
                        } else {
                            r2 = 0;
                        }
                        this.j0.l0();
                        this.j0 = r2;
                        xrb.L1(this.v0);
                        this.h0 = false;
                        this.v0 = r2;
                        this.B0 = false;
                        return false;
                    }
                }
                e(a77Var);
                p0();
                this.h0 = false;
                this.v0 = a77Var;
                if (!qia.k(true)) {
                    A0(this.s);
                }
                if (!a.x && (wakeLock = this.d) != null && !wakeLock.isHeld() && !this.v0.O4()) {
                    this.v0.g4();
                }
                z0(this.v0);
                lq7.f(a77Var.K1).k(lq7.h2, a77Var, a77Var2);
                jjcVar = this.F0;
                if (jjcVar == null) {
                    try {
                        if (this.v0.b0 != f) {
                            long U = jjcVar.U();
                            if (U == -9223372036854775807L) {
                                U = ((long) this.v0.L0()) * 1000;
                            }
                            a77 a77Var5 = this.v0;
                            int i6 = (int) (U * a77Var5.b0);
                            int i7 = a77Var5.d0;
                            if (i7 != 0) {
                                a77Var5.d0 = 0;
                                i6 = i7;
                            }
                            this.F0.o0(i6);
                        }
                    } catch (Exception e6) {
                        a77 a77Var6 = this.v0;
                        a77Var6.b0 = f;
                        a77Var6.i0 = 0;
                        lq7.f(a77Var.K1).k(i, Integer.valueOf(this.v0.e1()), 0);
                        ed4.f(e6);
                    }
                    this.F0.g0();
                } else {
                    jjc jjcVar7 = this.j0;
                    if (jjcVar7 != null) {
                        try {
                            if (this.v0.b0 != 0.0f) {
                                long U2 = jjcVar7.U();
                                if (U2 == -9223372036854775807L) {
                                    U2 = ((long) this.v0.L0()) * 1000;
                                }
                                long j2 = (int) (U2 * this.v0.b0);
                                this.j0.o0(j2);
                                if (!this.U1) {
                                    go.x(j2);
                                }
                            }
                        } catch (Exception e7) {
                            this.v0.F5();
                            lq7.f(a77Var.K1).k(i, Integer.valueOf(this.v0.e1()), 0);
                            ed4.f(e7);
                        }
                    }
                }
                if (c()) {
                    a.b.stopService(new Intent(a.b, (Class<?>) MusicPlayerService.class));
                } else {
                    try {
                        a.b.startService(new Intent(a.b, (Class<?>) MusicPlayerService.class));
                    } catch (Throwable th2) {
                        ed4.f(th2);
                    }
                }
                go.b(1);
                if (!this.U1) {
                    if (uh2.G().H()) {
                        uh2.G().V(x());
                    }
                    go.z(true);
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
        I3 = a77Var.I3();
        int i32 = a77Var.K1;
        if (I3) {
        }
        ixVar = this.M0;
        if (ixVar != null) {
        }
        G4 = a77Var.G4();
        z5 = z;
        if (a77Var.g4()) {
        }
        File file32 = file;
        zc4.H(a77Var.K1).d0(a77Var.F0(), true);
        this.G0 = false;
        if (G4) {
        }
        z6 = true;
        if (G4) {
        }
        if (!z5) {
        }
        jjc jjcVar422 = new jjc();
        this.F0 = jjcVar422;
        jjcVar422.r0(false);
        int i422 = this.n0 + 1;
        this.n0 = i422;
        final File file422 = file2;
        String str322 = str;
        this.F0.K = new jq6(this, i422, a77Var, iArr, z6);
        this.Q0 = false;
        if (this.I0 == null) {
        }
        w0(null);
        if (z4) {
        }
        g4 = a77Var.g4();
        jjc jjcVar522 = this.F0;
        if (g4) {
        }
        e(a77Var);
        p0();
        this.h0 = false;
        this.v0 = a77Var;
        if (!qia.k(true)) {
        }
        if (!a.x) {
            this.v0.g4();
        }
        z0(this.v0);
        lq7.f(a77Var.K1).k(lq7.h2, a77Var, a77Var2);
        jjcVar = this.F0;
        if (jjcVar == null) {
        }
        if (c()) {
        }
        go.b(1);
        if (!this.U1) {
        }
        return true;
    }

    public final void W(int i) {
        int i2 = this.V0;
        if (i2 >= 0) {
            ArrayList arrayList = this.S0;
            if (i2 < arrayList.size()) {
                this.V0 = i;
                this.C0 = true;
                a77 a77Var = (a77) arrayList.get(i);
                if (this.v0 != null && !K(a77Var)) {
                    this.v0.F5();
                }
                V(a77Var);
            }
        }
    }

    public final void X(boolean z) {
        int i;
        ArrayList arrayList = qia.J0 ? this.U0 : this.S0;
        if (z && (((i = qia.O0) == 2 || (i == 1 && arrayList.size() == 1)) && !this.W0)) {
            m(false, false, false, false);
            int i2 = this.V0;
            if (i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            a77 a77Var = (a77) arrayList.get(this.V0);
            a77Var.b0 = 0.0f;
            a77Var.i0 = 0;
            V(a77Var);
            return;
        }
        if (!I0(this.R0 != null ? !qia.K0 : qia.K0 ? 1 : -1, arrayList) || !z || qia.O0 != 0 || this.W0) {
            int i3 = this.V0;
            if (i3 < 0 || i3 >= arrayList.size()) {
                return;
            }
            a77 a77Var2 = this.v0;
            if (a77Var2 != null) {
                a77Var2.F5();
            }
            this.C0 = true;
            V((a77) arrayList.get(this.V0));
            return;
        }
        if (this.j0 != null) {
            sq6 sq6Var = this.x0;
            if (sq6Var != null) {
                sq6Var.a();
                this.x0 = null;
            }
            try {
                this.j0.l0();
            } catch (Exception e) {
                ed4.g(e, true);
            }
            this.j0 = null;
            xrb.L1(this.v0);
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
            } catch (Exception e2) {
                ed4.g(e2, true);
            }
            hl.r(this.d1);
            zc4.H(this.v0.K1).a0(this.v0.F0(), true, false);
        }
        D0();
        this.h0 = true;
        a77 a77Var3 = this.v0;
        a77Var3.b0 = 0.0f;
        a77Var3.i0 = 0;
        lq7.f(a77Var3.K1).k(lq7.e2, Integer.valueOf(this.v0.e1()), 0);
        lq7.f(this.v0.K1).k(lq7.g2, Integer.valueOf(this.v0.e1()));
    }

    public final void Y() {
        int i;
        ArrayList arrayList = qia.J0 ? this.U0 : this.S0;
        if (arrayList.isEmpty() || (i = this.V0) < 0 || i >= arrayList.size()) {
            return;
        }
        a77 a77Var = (a77) arrayList.get(this.V0);
        if (a77Var.i0 > 10) {
            k0(a77Var, 0.0f);
            return;
        }
        I0(this.R0 != null ? !qia.K0 : qia.K0 ? -1 : 1, arrayList);
        if (this.V0 < arrayList.size()) {
            this.C0 = true;
            V((a77) arrayList.get(this.V0));
        }
    }

    public final void Z(boolean z) {
        if (this.g1 != null) {
            H0(false);
            return;
        }
        if (!z) {
            F0(2, 0, false, false);
            return;
        }
        int currentAccount = this.s.getCurrentAccount();
        long a = this.s.a();
        cv1 cv1Var = this.s;
        a77 a77Var = cv1Var.m4;
        int classGuid = cv1Var.getClassGuid();
        cv1 cv1Var2 = this.s;
        u8a W6 = cv1Var2 != null ? cv1Var2.W6() : null;
        cv1 cv1Var3 = this.s;
        long i7 = cv1Var3 != null ? cv1Var3.i7() : 0L;
        cv1 cv1Var4 = this.s;
        B0(currentAccount, a, null, a77Var, null, classGuid, false, W6, i7, cv1Var4 != null ? cv1Var4.y5 : null);
    }

    public final boolean a0() {
        m20 m20Var = this.L1;
        if (m20Var != null) {
            File file = (File) m20Var.b;
            t60.b(file);
            file.delete();
            c0();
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
        c0();
        return true;
    }

    public final void b() {
        a77 a77Var;
        ArrayList arrayList = this.S0;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        ArrayList arrayList3 = this.U0;
        arrayList3.clear();
        int i = this.V0;
        if (i < 0 || i >= arrayList.size()) {
            a77Var = null;
        } else {
            a77Var = (a77) arrayList.get(this.V0);
            arrayList2.remove(this.V0);
        }
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            int nextInt = Utilities.b.nextInt(arrayList2.size());
            arrayList3.add((a77) arrayList2.get(nextInt));
            arrayList2.remove(nextInt);
        }
        if (a77Var != null) {
            arrayList3.add(a77Var);
            this.V0 = arrayList3.size() - 1;
        }
    }

    public final void b0(boolean z) {
        boolean z2 = this.W;
        zz zzVar = this.a;
        if (!z) {
            if (z2) {
                ls7.p0.abandonAudioFocus(zzVar);
                this.W = false;
                return;
            }
            return;
        }
        if (!z2 && qia.B0 && ls7.p0.requestAudioFocus(zzVar, 3, 2) == 1) {
            this.W = true;
        }
    }

    public final boolean c() {
        a77 a77Var = this.v0;
        if (a77Var != null) {
            return ((!a77Var.I3() && !a77.Q4(this.v0.k) && !this.v0.g4()) || this.v0.R4() || this.v0.f4()) ? false : true;
        }
        return false;
    }

    public final void c0() {
        this.g1 = null;
        this.j1 = null;
        this.k1 = null;
        this.I1 = false;
        this.J1 = false;
        this.K1 = false;
        this.L1 = null;
        this.C1 = (byte) 0;
    }

    public final void d(a77 a77Var) {
        if (a77Var == null || this.c0.isEmpty()) {
            return;
        }
        for (int i = 0; i < this.c0.size(); i++) {
            zq6 zq6Var = (zq6) this.c0.get(i);
            a77 a77Var2 = zq6Var.a;
            if (a77Var2.T(a77Var) && a77Var2.K1 == a77Var.K1) {
                if (i == 0) {
                    synchronized (this.b) {
                        zq6Var.b.V = true;
                    }
                    return;
                } else {
                    this.a0.remove((zq6) this.c0.remove(i));
                    f(true);
                    return;
                }
            }
        }
    }

    public final boolean d0() {
        int i;
        a77 a77Var;
        xq6 xq6Var = this.V1;
        if (xq6Var != null) {
            a77 a77Var2 = xq6Var.a;
            this.V1 = null;
            ArrayList arrayList = qia.J0 ? this.U0 : this.S0;
            if (arrayList != null && (i = this.V0) >= 0 && i < arrayList.size() && (a77Var = (a77) arrayList.get(this.V0)) != null && a77.B0(a77Var.k) == a77.B0(a77Var2.k) && a77Var.e1() == a77Var2.e1()) {
                this.C0 = false;
                float f = xq6Var.b;
                a77Var.c0 = f;
                a77Var.b0 = f;
                a77Var.d0 = xq6Var.c;
                a77Var.i0 = xq6Var.d;
                V(a77Var);
                U(a77Var, false);
                return true;
            }
        }
        return false;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ze7 ze7Var;
        a77 a77Var;
        ArrayList arrayList;
        int indexOf;
        int i3 = 0;
        if (i == lq7.Y1 || i == lq7.R1) {
            String str = (String) objArr[0];
            a77 a77Var2 = this.v0;
            if (a77Var2 != null && a77Var2.K1 == i2 && zc4.s(null, a77Var2.F0()).equals(str)) {
                if (this.B0) {
                    this.C0 = true;
                    V(this.v0);
                    return;
                } else {
                    if (this.E0 == null) {
                        try {
                            zc4.H(wec.t0);
                            this.E0 = g00.a(zc4.N(this.v0.k, false, true));
                            return;
                        } catch (Exception e) {
                            ed4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
            }
            return;
        }
        if (i == lq7.v) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            long longValue = ((Long) objArr[1]).longValue();
            ArrayList arrayList2 = (ArrayList) objArr[0];
            a77 a77Var3 = this.v0;
            if (a77Var3 != null && longValue == a77Var3.k.peer_id.channel_id && arrayList2.contains(Integer.valueOf(a77Var3.e1()))) {
                m(true, true, false, false);
            }
            ArrayList arrayList3 = this.f0;
            if (arrayList3 == null || arrayList3.isEmpty() || longValue != ((a77) this.f0.get(0)).k.peer_id.channel_id) {
                return;
            }
            while (i3 < arrayList2.size()) {
                Integer num = (Integer) arrayList2.get(i3);
                a77 a77Var4 = (a77) this.g0.get(num.intValue());
                this.g0.remove(num.intValue());
                if (a77Var4 != null) {
                    this.f0.remove(a77Var4);
                }
                i3++;
            }
            return;
        }
        if (i == lq7.e0) {
            long longValue2 = ((Long) objArr[0]).longValue();
            a77 a77Var5 = this.v0;
            if (a77Var5 == null || a77.B0(a77Var5.k) != longValue2) {
                return;
            }
            m(false, true, false, false);
            return;
        }
        int i4 = lq7.K0;
        int[] iArr = this.c1;
        HashMap hashMap = this.T0;
        ArrayList arrayList4 = this.S0;
        if (i == i4) {
            long longValue3 = ((Long) objArr[0]).longValue();
            long longValue4 = ((Long) objArr[3]).longValue();
            a77 a77Var6 = this.v0;
            if (a77Var6 != null && a77Var6.I3() && a77.B0(this.v0.k) == longValue3 && this.b1 == longValue4 && !this.v0.r1) {
                ArrayList arrayList5 = (ArrayList) objArr[1];
                ArrayList arrayList6 = (ArrayList) objArr[2];
                arrayList4.addAll(0, arrayList5);
                arrayList4.addAll(arrayList6);
                int size = arrayList4.size();
                for (int i5 = 0; i5 < size; i5++) {
                    a77 a77Var7 = (a77) arrayList4.get(i5);
                    hashMap.put(Integer.valueOf(a77Var7.e1()), a77Var7);
                    iArr[0] = Math.min(iArr[0], a77Var7.e1());
                }
                x0();
                if (qia.J0) {
                    b();
                } else {
                    a77 a77Var8 = this.v0;
                    if (a77Var8 != null && (indexOf = arrayList4.indexOf(a77Var8)) >= 0) {
                        this.V0 = indexOf;
                    }
                }
                this.a1 = ConnectionsManager.generateClassGuid();
                return;
            }
            return;
        }
        int i6 = lq7.V;
        int i7 = lq7.L0;
        if (i == i6) {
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
            int i8 = 0;
            for (int i9 = 0; i9 < arrayList7.size(); i9++) {
                a77 a77Var9 = (a77) arrayList7.get(i9);
                if (!a77Var9.R4() && !hashMap.containsKey(Integer.valueOf(a77Var9.e1()))) {
                    i8++;
                    arrayList4.add(0, a77Var9);
                    hashMap.put(Integer.valueOf(a77Var9.e1()), a77Var9);
                    iArr[c] = Math.min(iArr[c], a77Var9.e1());
                }
            }
            x0();
            int indexOf2 = arrayList4.indexOf(this.v0);
            if (indexOf2 >= 0) {
                this.V0 = indexOf2;
            }
            this.Y0 = false;
            if (qia.J0) {
                b();
            }
            if (i8 != 0) {
                lq7.f(this.v0.K1).k(i7, Integer.valueOf(i8));
                return;
            }
            return;
        }
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue() || (arrayList = this.f0) == null || arrayList.isEmpty() || ((Long) objArr[0]).longValue() != a77.B0(((a77) this.f0.get(0)).k)) {
                return;
            }
            ArrayList arrayList8 = (ArrayList) objArr[1];
            while (i3 < arrayList8.size()) {
                a77 a77Var10 = (a77) arrayList8.get(i3);
                if ((a77.Q4(a77Var10.k) || a77Var10.g4()) && !a77Var10.R4() && !a77Var10.f4() && (!this.e0 || (a77Var10.k.media_unread && !a77Var10.N3()))) {
                    this.f0.add(a77Var10);
                    this.g0.put(a77Var10.e1(), a77Var10);
                }
                i3++;
            }
            return;
        }
        if (i == lq7.K4) {
            jjc jjcVar = (jjc) objArr[0];
            if (this.F0 == jjcVar || this.j0 == jjcVar) {
                return;
            }
            a77 a77Var11 = this.v0;
            if (a77Var11 != null && H(a77Var11) && !G() && (a77Var11.I3() || a77.Q4(a77Var11.k))) {
                this.i0 = true;
            }
            U(a77Var11, true);
            return;
        }
        if (i == lq7.V3 && (ze7Var = this.R0) != null && objArr[0] == ze7Var) {
            int size2 = ze7Var.c.size() - arrayList4.size();
            arrayList4.clear();
            arrayList4.addAll(this.R0.c);
            x0();
            if (qia.J0) {
                b();
            } else {
                a77 a77Var12 = this.v0;
                if (a77Var12 != null) {
                    int indexOf3 = arrayList4.indexOf(a77Var12);
                    if (indexOf3 >= 0) {
                        this.V0 = indexOf3;
                    } else {
                        int i10 = this.V0;
                        if (i10 < 0 || i10 >= arrayList4.size()) {
                            this.V0 = 0;
                        }
                        if (arrayList4.size() == 0) {
                            k();
                        } else {
                            V((a77) arrayList4.get(0));
                        }
                    }
                }
            }
            if (size2 == 0 || (a77Var = this.v0) == null) {
                return;
            }
            lq7.f(a77Var.K1).k(i7, Integer.valueOf(size2));
        }
    }

    public final void e(a77 a77Var) {
        int requestAudioFocus;
        byte b = (a77.Q4(a77Var.k) || a77Var.g4()) ? this.M ? (byte) 3 : (byte) 2 : (byte) 1;
        if (this.V != b) {
            this.V = b;
            if (b == 3) {
                requestAudioFocus = ls7.p0.requestAudioFocus(this, 0, 1);
            } else {
                requestAudioFocus = ls7.p0.requestAudioFocus(this, 3, (b != 2 || qia.C0) ? 1 : 3);
            }
            if (requestAudioFocus == 1) {
                this.Y = (byte) 2;
            }
        }
    }

    public final void e0() {
        a77 a77Var;
        jjc jjcVar = this.j0;
        if (jjcVar == null || (a77Var = this.v0) == null || this.h0) {
            return;
        }
        if (jjcVar.d == null || jjcVar.M != 2) {
            jjcVar.g0();
        } else {
            m(false, false, false, false);
            V(a77Var);
        }
    }

    public final void f(boolean z) {
        zq6 zq6Var;
        if (this.a0.isEmpty()) {
            zq6Var = null;
            this.b0 = null;
        } else {
            zq6Var = (zq6) this.a0.get(0);
            this.b0 = zq6Var;
        }
        if (zq6Var != null || z) {
            if (VideoEncodingService.e == null) {
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) VideoEncodingService.class));
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            }
            if (z) {
                zq6 zq6Var2 = z().b0;
                VideoEncodingService videoEncodingService = VideoEncodingService.e;
                if (videoEncodingService.b != zq6Var2) {
                    if (zq6Var2 != null) {
                        videoEncodingService.a(zq6Var2);
                    } else {
                        videoEncodingService.stopSelf();
                    }
                }
            }
        }
    }

    public final void g(int i) {
        int i2;
        File N;
        yq3 q = yq3.q(i);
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
        ArrayList arrayList = qia.J0 ? this.U0 : this.S0;
        if (arrayList == null || arrayList.size() < 2) {
            return;
        }
        boolean z = this.R0 != null ? !qia.K0 : qia.K0;
        int i3 = this.V0;
        if (z) {
            i2 = i3 + 1;
            if (i2 >= arrayList.size()) {
                i2 = 0;
            }
        } else {
            i2 = i3 - 1;
            if (i2 < 0) {
                i2 = arrayList.size() - 1;
            }
        }
        if (i2 < 0 || i2 >= arrayList.size()) {
            return;
        }
        a77 a77Var = (a77) arrayList.get(i2);
        File file = null;
        if (!TextUtils.isEmpty(a77Var.k.attachPath)) {
            File file2 = new File(a77Var.k.attachPath);
            if (file2.exists()) {
                file = file2;
            }
        }
        if (file != null) {
            N = file;
        } else {
            zc4.H(i);
            N = zc4.N(a77Var.k, false, true);
        }
        N.exists();
        if (N == file || N.exists() || !a77Var.I3()) {
            return;
        }
        zc4.H(i).Y(a77Var.F0(), a77Var, 0, a77.Q5(a77Var.k) ? 2 : 0);
    }

    public native byte[] getWaveform2(short[] sArr, int i);

    public final void h(int i) {
        File N;
        ArrayList arrayList = this.f0;
        if (arrayList != null) {
            if (arrayList.size() >= 2) {
                a77 a77Var = (a77) this.f0.get(1);
                String str = a77Var.k.attachPath;
                File file = null;
                if (str != null && str.length() > 0) {
                    File file2 = new File(a77Var.k.attachPath);
                    if (file2.exists()) {
                        file = file2;
                    }
                }
                if (file != null) {
                    N = file;
                } else {
                    zc4.H(i);
                    N = zc4.N(a77Var.k, false, true);
                }
                N.exists();
                if (N == file || N.exists()) {
                    return;
                }
                zc4.H(i).Y(a77Var.F0(), a77Var, 0, a77.Q5(a77Var.k) ? 2 : 0);
            }
        }
    }

    public final void i() {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            if (Math.abs(currentTimeMillis - Y1) >= 5000) {
                AudioManager audioManager = (AudioManager) a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                int i = this.M ? 0 : 3;
                int streamVolume = audioManager.getStreamVolume(i);
                if (streamVolume == 0) {
                    audioManager.adjustStreamVolume(i, streamVolume, 1);
                    Y1 = currentTimeMillis;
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
            op6 op6Var = this.H1;
            if (op6Var != null) {
                hl.r(op6Var);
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
                ed4.g(e, true);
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

    public final boolean j0(a77 a77Var, boolean z, boolean z2, boolean z3) {
        nic nicVar = a77Var != null ? a77Var.r0 : null;
        if (a77Var != null && nicVar != null) {
            ArrayList arrayList = this.c0;
            if (z) {
                if (arrayList.isEmpty()) {
                    new File(a77Var.k.attachPath).delete();
                }
            }
            zq6 zq6Var = new zq6();
            zq6Var.a = a77Var;
            zq6Var.c = a77Var.K1;
            zq6Var.b = nicVar;
            zq6Var.d = z3;
            arrayList.add(zq6Var);
            if (z2) {
                this.a0.add(zq6Var);
                f(false);
            }
            if (arrayList.size() == 1) {
                C0();
            }
            return true;
        }
        return false;
    }

    public final void k() {
        m(true, true, false, false);
        this.E0 = null;
        this.C0 = false;
        for (int i = 0; i < 4; i++) {
            yq3 q = yq3.q(i);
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

    public final void k0(a77 a77Var, float f) {
        a77 a77Var2 = this.v0;
        if ((this.j0 == null && this.F0 == null) || a77Var == null || a77Var2 == null || !K(a77Var)) {
            return;
        }
        try {
            jjc jjcVar = this.j0;
            if (jjcVar != null) {
                long U = jjcVar.U();
                if (U == -9223372036854775807L) {
                    this.u0 = f;
                } else {
                    a77Var2.b0 = f;
                    long j = (int) (U * f);
                    this.j0.p0(j, false);
                    a77Var2.e0 = j;
                    if (!this.U1) {
                        go.x(j);
                    }
                }
            } else {
                jjc jjcVar2 = this.F0;
                if (jjcVar2 != null) {
                    jjcVar2.o0((long) (jjcVar2.U() * f));
                    if (!this.U1) {
                        go.x((long) (this.F0.U() * f));
                    }
                }
            }
            lq7.f(a77Var.K1).k(lq7.i2, Integer.valueOf(a77Var2.e1()), Float.valueOf(f));
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void l(boolean z, boolean z2) {
        m(z, z2, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0242  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        a77 a77Var;
        int i = lq7.j2;
        if (z2 && d0()) {
            return;
        }
        boolean z6 = false;
        if (this.j0 != null) {
            sq6 sq6Var = this.x0;
            if (sq6Var != null) {
                sq6Var.a();
                this.x0 = null;
            }
            ValueAnimator valueAnimator = this.R1;
            if (valueAnimator != null) {
                valueAnimator.removeAllUpdateListeners();
                this.R1.cancel();
            }
            if (go.w() || !this.j0.c0() || (a77Var = this.v0) == null || a77.Q4(a77Var.k)) {
                try {
                    this.j0.l0();
                } catch (Exception e) {
                    ed4.g(e, true);
                }
            } else {
                jjc jjcVar = this.j0;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Q1, 0.0f);
                ofFloat.addUpdateListener(new lk(this, jjcVar, (byte) 17));
                ofFloat.addListener(new cf5((Object) jjcVar, (byte) 15));
                ofFloat.setDuration(300L);
                ofFloat.start();
            }
            this.j0 = null;
            xrb.L1(this.v0);
        } else if (this.F0 != null) {
            E();
            this.M0 = null;
            this.O0 = null;
            this.Q0 = false;
            this.N0 = false;
            this.H0 = null;
            this.w0 = null;
            if (z4) {
                PhotoViewer.r0().S2 = this.F0;
                a77 a77Var2 = this.v0;
                this.w0 = a77Var2;
                lq7.f(a77Var2.K1).k(i, this.v0, Boolean.TRUE);
            } else {
                long S = this.F0.S();
                a77 a77Var3 = this.v0;
                if (a77Var3 != null && a77.K4(a77Var3.k) && S > 0) {
                    a77 a77Var4 = this.v0;
                    a77Var4.d0 = (int) S;
                    lq7.f(a77Var4.K1).k(i, this.v0, Boolean.FALSE);
                }
                this.F0.l0();
                this.F0 = null;
            }
            try {
                this.K0.getWindow().clearFlags(128);
            } catch (Exception e2) {
                ed4.g(e2, true);
            }
            if (this.v0 != null && !z4) {
                hl.r(this.d1);
                zc4.H(this.v0.K1).a0(this.v0.F0(), true, false);
            }
        }
        D0();
        this.h0 = false;
        a77 a77Var5 = this.v0;
        if (a77Var5 != null) {
            if (this.B0) {
                zc4.H(a77Var5.K1).g(this.v0.F0());
            }
            a77 a77Var6 = this.v0;
            if (z) {
                a77Var6.F5();
                lq7.f(a77Var6.K1).k(lq7.e2, Integer.valueOf(this.v0.e1()), 0);
            }
            this.v0 = null;
            this.B0 = false;
            if (z) {
                ls7.p0.abandonAudioFocus(this);
                this.V = (byte) 0;
                ArrayList arrayList = this.f0;
                int i2 = -1;
                if (arrayList != null) {
                    if (!z3 || (i2 = arrayList.indexOf(a77Var6)) < 0) {
                        this.f0 = null;
                        this.g0 = null;
                    } else {
                        this.f0.remove(i2);
                        this.g0.remove(a77Var6.e1());
                        if (this.f0.isEmpty()) {
                            this.f0 = null;
                            this.g0 = null;
                        }
                    }
                }
                ArrayList arrayList2 = this.f0;
                if (arrayList2 == null || i2 >= arrayList2.size()) {
                    if ((a77.Q4(a77Var6.k) || a77Var6.g4()) && a77Var6.e1() != 0 && this.M && this.s != null && this.O && qia.k(true)) {
                        this.r = true;
                        int currentAccount = this.s.getCurrentAccount();
                        long a = this.s.a();
                        cv1 cv1Var = this.s;
                        k97 k97Var = null;
                        a77 a77Var7 = cv1Var.m4;
                        int classGuid = cv1Var.getClassGuid();
                        cv1 cv1Var2 = this.s;
                        u8a W6 = cv1Var2 != null ? cv1Var2.W6() : null;
                        cv1 cv1Var3 = this.s;
                        long i7 = cv1Var3 != null ? cv1Var3.i7() : 0L;
                        cv1 cv1Var4 = this.s;
                        if (cv1Var4 != null) {
                            k97Var = cv1Var4.y5;
                        }
                        B0(currentAccount, a, null, a77Var7, null, classGuid, false, W6, i7, k97Var);
                        this.P = true;
                    }
                    z5 = false;
                    lq7.f(a77Var6.K1).k(lq7.f2, Integer.valueOf(a77Var6.e1()), Boolean.valueOf(z2));
                    o();
                } else {
                    a77 a77Var8 = (a77) this.f0.get(i2);
                    V(a77Var8);
                    if (!a77Var8.g4()) {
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
        if (!z6 && z3 && !qia.k(true)) {
            cv1 cv1Var5 = this.s;
            E0(cv1Var5, z5, z5);
            this.s = cv1Var5;
        }
        if (!z2 || go.f() == null) {
            return;
        }
        try {
            kd1 c = kd1.c(go.f());
            if (c != null) {
                c.b().b(true);
            }
        } catch (Exception e3) {
            ed4.g(e3, true);
        }
    }

    public final void m0(boolean z) {
        if (this.M0 == null || this.F0 == null) {
            return;
        }
        as9 as9Var = this.I0;
        if (!z) {
            if (as9Var == null) {
                w0(w());
            }
            if (this.I0 == null || this.M0.getParent() == null) {
                return;
            }
            E();
            this.O0.removeView(this.M0);
            return;
        }
        Bitmap d = as9Var != null ? as9Var.a.d() : null;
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
                this.M0.addView(this.J0, rwe.c(-1.0f, -1));
            }
            o();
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

    public final void n0(int i) {
        boolean z = qia.J0;
        if (i == 2) {
            qia.J0 = true;
            qia.K0 = false;
        } else if (i == 1) {
            qia.K0 = true;
            qia.J0 = false;
        } else {
            qia.K0 = false;
            qia.J0 = false;
        }
        MediaController z2 = z();
        a77 a77Var = z2.v0;
        if (a77Var != null && a77Var.I3()) {
            z2.g(z2.v0.K1);
        }
        SharedPreferences.Editor edit = ef7.e1().edit();
        edit.putBoolean("shuffleMusic", qia.J0);
        edit.putBoolean("playOrderReversed", qia.K0);
        edit.apply();
        boolean z3 = qia.J0;
        if (z != z3) {
            if (z3) {
                b();
                return;
            }
            a77 a77Var2 = this.v0;
            if (a77Var2 != null) {
                int indexOf = this.S0.indexOf(a77Var2);
                this.V0 = indexOf;
                if (indexOf == -1) {
                    n();
                    m(true, true, false, false);
                }
            }
        }
    }

    public final void o() {
        as9 as9Var = this.I0;
        if (as9Var != null) {
            this.I0 = null;
            as9Var.a();
        }
    }

    public final void o0(boolean z, float f) {
        float f2;
        String str;
        if (z) {
            if (this.r0 >= 6.0f && f == 1.0f && this.v0 != null) {
                this.j0.f0();
                a77 a77Var = this.v0;
                hl.e3(new ct(this, a77Var, a77Var.b0, (byte) 1), 50L);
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
        jjc jjcVar = this.j0;
        if (jjcVar != null) {
            jjcVar.u0(Math.round(f * 10.0f) / 10.0f);
        } else {
            jjc jjcVar2 = this.F0;
            if (jjcVar2 != null) {
                jjcVar2.u0(Math.round(f * 10.0f) / 10.0f);
            }
        }
        SharedPreferences.Editor putFloat = ef7.e1().edit().putFloat(z ? "musicPlaybackSpeed" : "playbackSpeed", f);
        if (z) {
            f2 = this.t0;
            str = "fastMusicPlaybackSpeed";
        } else {
            f2 = this.s0;
            str = "fastPlaybackSpeed";
        }
        putFloat.putFloat(str, f2).commit();
        lq7.e().k(lq7.M4, new Object[0]);
        if (this.U1) {
            return;
        }
        go.B(f);
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        hl.d3(new tl3((Object) this, i, (byte) 20));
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
        byte b2;
        boolean z3;
        ArrayList arrayList;
        a77 a77Var;
        if (this.Q && VoIPService.getSharedInstance() == null) {
            if (sensorEvent.sensor.getType() == 8) {
                if (g11.a) {
                    ed4.b("proximity changed to " + sensorEvent.values[0] + " max value = " + sensorEvent.sensor.getMaximumRange());
                }
                float f = this.L;
                float f2 = sensorEvent.values[0];
                if (f != f2) {
                    this.K = true;
                }
                this.L = f2;
                if (this.K) {
                    this.J = f2 < 5.0f && f2 != this.e.getMaximumRange();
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
                    double d2 = 1.0d - d;
                    float[] fArr2 = sensorEvent.values;
                    j = 0;
                    float f3 = (float) ((fArr2[0] * d2) + (fArr[0] * d));
                    fArr[0] = f3;
                    z = 1;
                    b = 2;
                    float f4 = (float) ((fArr2[1] * d2) + (fArr[1] * d));
                    fArr[1] = f4;
                    float f5 = (float) ((d2 * fArr2[2]) + (d * fArr[2]));
                    fArr[2] = f5;
                    float[] fArr3 = this.T;
                    fArr3[0] = (fArr2[0] * 0.19999999f) + (f3 * 0.8f);
                    fArr3[1] = (fArr2[1] * 0.19999999f) + (f4 * 0.8f);
                    fArr3[2] = (fArr2[2] * 0.19999999f) + (f5 * 0.8f);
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
                            float f6 = fArr9[0];
                            fArr8[0] = f6;
                            fArr7[0] = f6;
                            float f7 = fArr9[1];
                            fArr8[1] = f7;
                            fArr7[1] = f7;
                            float f8 = fArr9[2];
                            fArr8[2] = f8;
                            fArr7[2] = f8;
                            z = z4;
                        }
                    }
                }
            }
            Sensor sensor2 = sensorEvent.sensor;
            if (sensor2 == this.h || sensor2 == this.n || sensor2 == this.f) {
                float[] fArr10 = this.S;
                float f9 = fArr10[0];
                float[] fArr11 = this.U;
                float f10 = (fArr10[b] * fArr11[b]) + (fArr10[z] * fArr11[z]) + (f9 * fArr11[0]);
                int i = this.F;
                if (i != 6 && ((f10 > 0.0f && this.R > 0.0f) || (f10 < 0.0f && this.R < 0.0f))) {
                    if (f10 > 0.0f) {
                        z2 = f10 > 15.0f ? z : false;
                        b2 = z;
                    } else {
                        z2 = f10 < -15.0f ? z : false;
                        b2 = b;
                    }
                    byte b3 = this.E;
                    if (b3 != 0 && b3 != b2) {
                        int i2 = this.y;
                        if (i2 != 6 || !z2) {
                            if (!z2) {
                                this.G++;
                            }
                            if (this.G == 10 || i2 != 6 || i != 0) {
                                this.y = 0;
                                this.E = (byte) 0;
                                this.F = 0;
                                this.G = 0;
                            }
                        } else if (i < 6) {
                            int i3 = i + 1;
                            this.F = i3;
                            if (i3 == 6) {
                                this.y = 0;
                                this.E = (byte) 0;
                                this.G = 0;
                                this.H = System.currentTimeMillis();
                                boolean z5 = g11.a;
                            }
                        }
                    } else if (z2 && i == 0 && (b3 == 0 || b3 == b2)) {
                        int i4 = this.y;
                        if (i4 < 6 && !this.J) {
                            this.E = b2;
                            int i5 = i4 + 1;
                            this.y = i5;
                            if (i5 == 6) {
                                this.G = 0;
                            }
                        }
                    } else {
                        if (!z2) {
                            this.G++;
                        }
                        if (b3 != b2 || this.G == 10 || this.y != 6 || i != 0) {
                            this.F = 0;
                            this.y = 0;
                            this.E = (byte) 0;
                            this.G = 0;
                        }
                    }
                }
                this.R = f10;
                float[] fArr12 = this.T;
                this.w = (fArr12[z] <= 2.5f || Math.abs(fArr12[b]) >= 4.0f || Math.abs(this.T[0]) <= 1.5f) ? false : z;
            }
            if (this.F == 6 || this.w) {
                this.x = System.currentTimeMillis();
            }
            boolean z6 = (this.y0 || this.v0 != null || !qia.k(z) || !a.w || this.N || !this.O || this.s == null || this.X) ? false : z;
            boolean z7 = (qia.k(false) && (a77Var = this.v0) != null && (a77.Q4(a77Var.k) || this.v0.g4())) ? z : false;
            boolean z8 = this.J;
            boolean z9 = (this.F == 6 || this.w || System.currentTimeMillis() - this.x < 60) ? z : false;
            boolean z10 = (this.M || this.r) ? z : false;
            boolean z11 = ((z9 || z10) && !v() && !VoIPService.isAnyKindOfCallActive() && (z6 || z7) && !PhotoViewer.r0().V0()) ? z : false;
            PowerManager.WakeLock wakeLock = this.d;
            if (wakeLock != null) {
                if (wakeLock.isHeld()) {
                    if (!z11) {
                        if (g11.a) {
                            ed4.b("wake lock releasing (proximityDetected=" + z8 + ", accelerometerDetected=" + z9 + ", alreadyPlaying=" + z10 + ")");
                        }
                        this.d.release();
                    }
                } else if (z11) {
                    if (g11.a) {
                        ed4.b("wake lock acquiring (proximityDetected=" + z8 + ", accelerometerDetected=" + z9 + ", alreadyPlaying=" + z10 + ")");
                    }
                    this.d.acquire();
                }
            }
            if (this.J) {
                if (z11) {
                    if (z6 && this.M1 == null) {
                        if (!this.r) {
                            if (g11.a) {
                                ed4.b("start record");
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
                                            a77 a77Var2 = (a77) arrayList2.get(size);
                                            if ((a77.Q4(a77Var2.k) || a77Var2.g4()) && a77Var2.k.media_unread && !a77Var2.N3()) {
                                                MediaController z12 = z();
                                                if (z().V(a77Var2)) {
                                                    z3 = true;
                                                    arrayList = cv1Var.i6(a77Var2, true);
                                                } else {
                                                    z3 = true;
                                                    arrayList = null;
                                                }
                                                z12.u0(arrayList, z3);
                                            } else {
                                                size--;
                                            }
                                        } else if (cv1Var.getParentActivity() != null && cv1Var.getParentActivity().checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                            cv1Var.getParentActivity().requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 3);
                                        }
                                    }
                                }
                                if (this.M) {
                                    t0();
                                }
                            }
                            this.r = true;
                            this.M = false;
                            Z(true);
                            if (this.M) {
                            }
                        }
                    } else if (z7 && !this.M) {
                        if (g11.a) {
                            ed4.b("start listen");
                        }
                        t0();
                        y0(false);
                    }
                    this.F = 0;
                    this.y = 0;
                    this.E = (byte) 0;
                    this.G = 0;
                } else if ((this.f == null || this.h == null) && this.n == null && !VoIPService.isAnyKindOfCallActive()) {
                    if (this.v0 != null && !a.x && z7 && !this.M && !this.y0 && !v()) {
                        if (g11.a) {
                            ed4.b("start listen by proximity only");
                        }
                        t0();
                        y0(false);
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
                        ed4.b("stop record");
                    }
                    Z(false);
                    this.r = false;
                    this.P = false;
                } else if (this.M) {
                    if (g11.a) {
                        ed4.b("stop listen");
                    }
                    this.M = false;
                    y0(true);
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
        K0(file, j, bArr == null ? null : (byte[]) bArr.clone());
        if (this.C1 == 3) {
            this.L1 = m20Var;
            u20 u20Var = this.G1;
            if (u20Var != null) {
                u20Var.b.o();
                u20Var.h = true;
                this.G1 = null;
            }
            b0(false);
            l0(false);
            return;
        }
        qu6.d0(this.i1).E1(this.n1, this.o1, null);
        if (this.C1 == 1) {
            iba f = iba.f(this.g1, null, file.getAbsolutePath(), this.n1, this.r1, this.s1, null, null, null, null, this.D1, this.E1, 0, this.F1 ? Integer.MAX_VALUE : 0, null, null, false);
            f.R = this.p1;
            f.T = this.q1;
            f.H = this.t1;
            f.K = this.u1;
            f.Q = 0L;
            kba.B(this.i1).q0(f);
        }
        lq7 f2 = lq7.f(this.i1);
        Integer valueOf = Integer.valueOf(this.h1);
        if (this.C1 == 2) {
            TLRPC.TL_document tL_document2 = this.g1;
            str = file.getAbsolutePath();
            tL_document = tL_document2;
        } else {
            tL_document = null;
        }
        f2.k(lq7.r2, valueOf, tL_document, str);
        u(true);
    }

    public final void p0() {
        try {
            float f = this.Y != 1 ? 1.0f : 0.2f;
            jjc jjcVar = this.j0;
            if (jjcVar != null) {
                jjcVar.A0(go.w() ? 0.0f : f * this.Q1);
                return;
            }
            jjc jjcVar2 = this.F0;
            if (jjcVar2 != null) {
                if (go.w()) {
                    f = 0.0f;
                }
                jjcVar2.A0(f);
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final boolean q0(ArrayList arrayList, a77 a77Var, long j, boolean z, vq6 vq6Var, long j2) {
        HashMap hashMap;
        a77 a77Var2 = this.v0;
        ArrayList arrayList2 = this.S0;
        if (a77Var2 == a77Var) {
            int indexOf = arrayList2.indexOf(a77Var);
            if (indexOf >= 0) {
                this.V0 = indexOf;
            }
            return V(a77Var);
        }
        this.W0 = !z;
        this.Z0 = j;
        this.C0 = !arrayList2.isEmpty();
        n();
        this.D0 = vq6Var;
        this.b1 = j2;
        boolean z2 = false;
        if (!arrayList.isEmpty() && ig3.B(a77.B0(((a77) arrayList.get(0)).k))) {
            z2 = true;
        }
        int size = arrayList.size() - 1;
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i2 = TLObject.FLAG_31;
        while (true) {
            hashMap = this.T0;
            if (size < 0) {
                break;
            }
            a77 a77Var3 = (a77) arrayList.get(size);
            if (a77Var3.I3()) {
                int e1 = a77Var3.e1();
                if (e1 > 0 || z2) {
                    i = Math.min(i, e1);
                    i2 = Math.max(i2, e1);
                }
                arrayList2.add(a77Var3);
                hashMap.put(Integer.valueOf(e1), a77Var3);
            }
            size--;
        }
        x0();
        int indexOf2 = arrayList2.indexOf(a77Var);
        this.V0 = indexOf2;
        if (indexOf2 == -1) {
            n();
            this.V0 = arrayList2.size();
            arrayList2.add(a77Var);
            hashMap.put(Integer.valueOf(a77Var.e1()), a77Var);
        }
        if (a77Var.I3() && !a77Var.r1) {
            if (qia.J0) {
                b();
            }
            if (z) {
                if (this.D0 == null) {
                    final qu6 d0 = qu6.d0(a77Var.K1);
                    final long B0 = a77.B0(a77Var.k);
                    final long j3 = this.b1;
                    final long j4 = i;
                    final long j5 = i2;
                    d0.getMessagesStorage().a.c(new Runnable() { // from class: wt6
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
                            wt6 wt6Var = this;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = new ArrayList();
                            int i3 = 0;
                            while (true) {
                                qu6 qu6Var = qu6.this;
                                long j6 = j3;
                                long j7 = B0;
                                if (i3 >= 2) {
                                    break;
                                }
                                ArrayList arrayList6 = i3 == 0 ? arrayList4 : arrayList5;
                                long j8 = j4;
                                long j9 = j5;
                                int i4 = i3;
                                if (j6 != 0) {
                                    try {
                                        SQLiteDatabase sQLiteDatabase = qu6Var.getMessagesStorage().b;
                                        Locale locale = Locale.US;
                                        if (i4 == 0) {
                                            str = "<";
                                        } else {
                                            str = ">";
                                            j8 = j9;
                                        }
                                        arrayList3 = arrayList4;
                                        sQLiteCursor2 = sQLiteDatabase.queryFinalized("SELECT data, mid FROM media_topics WHERE uid = " + j7 + " AND topic_id = " + j6 + " AND +mid " + str + " " + j8 + " AND type = 4 ORDER BY date DESC, mid DESC LIMIT 1000", new Object[0]);
                                    } catch (Exception e) {
                                        e = e;
                                        arrayList3 = arrayList4;
                                        ed4.g(e, true);
                                        hl.d3(new zw4(qu6Var, j7, arrayList3, arrayList5, j6));
                                    }
                                } else {
                                    arrayList3 = arrayList4;
                                    if (i4 == 0) {
                                        if (ig3.B(j7)) {
                                            SQLiteDatabase sQLiteDatabase2 = qu6Var.getMessagesStorage().b;
                                            Locale locale2 = Locale.US;
                                            sQLiteCursor2 = sQLiteDatabase2.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j7 + " AND +mid > " + j8 + " AND type = 4 ORDER BY date DESC, mid DESC LIMIT 1000", new Object[0]);
                                        } else {
                                            SQLiteDatabase sQLiteDatabase3 = qu6Var.getMessagesStorage().b;
                                            Locale locale3 = Locale.US;
                                            sQLiteCursor2 = sQLiteDatabase3.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j7 + " AND +mid < " + j8 + " AND type = 4 ORDER BY date DESC, mid DESC LIMIT 1000", new Object[0]);
                                        }
                                    } else if (ig3.B(j7)) {
                                        SQLiteDatabase sQLiteDatabase4 = qu6Var.getMessagesStorage().b;
                                        Locale locale4 = Locale.US;
                                        r1 = 0;
                                        sQLiteCursor = sQLiteDatabase4.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j7 + " AND +mid < " + j9 + " AND type = 4 ORDER BY date DESC, mid DESC LIMIT 1000", new Object[0]);
                                        while (sQLiteCursor.next()) {
                                            try {
                                                NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(r1);
                                                if (byteBufferValue != 0) {
                                                    TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r1), r1);
                                                    TLdeserialize.readAttachPath(byteBufferValue, qu6Var.getUserConfig().n);
                                                    byteBufferValue.reuse();
                                                    if (a77.K3(TLdeserialize)) {
                                                        TLdeserialize.id = sQLiteCursor.intValue(1);
                                                        TLdeserialize.dialog_id = j7;
                                                        z3 = false;
                                                        arrayList6.add(0, new a77(qu6Var.currentAccount, TLdeserialize, false, true));
                                                    } else {
                                                        z3 = false;
                                                    }
                                                } else {
                                                    z3 = r1;
                                                }
                                                r1 = z3;
                                            } catch (Exception e2) {
                                                e = e2;
                                                ed4.g(e, true);
                                                hl.d3(new zw4(qu6Var, j7, arrayList3, arrayList5, j6));
                                            }
                                        }
                                        sQLiteCursor.dispose();
                                        i3 = i4 + 1;
                                        wt6Var = this;
                                        arrayList4 = arrayList3;
                                    } else {
                                        SQLiteDatabase sQLiteDatabase5 = qu6Var.getMessagesStorage().b;
                                        Locale locale5 = Locale.US;
                                        sQLiteCursor2 = sQLiteDatabase5.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j7 + " AND +mid > " + j9 + " AND type = 4 ORDER BY date DESC, mid DESC LIMIT 1000", new Object[0]);
                                    }
                                }
                                r1 = 0;
                                sQLiteCursor = sQLiteCursor2;
                                while (sQLiteCursor.next()) {
                                }
                                sQLiteCursor.dispose();
                                i3 = i4 + 1;
                                wt6Var = this;
                                arrayList4 = arrayList3;
                                hl.d3(new zw4(qu6Var, j7, arrayList3, arrayList5, j6));
                            }
                            arrayList3 = arrayList4;
                            hl.d3(new zw4(qu6Var, j7, arrayList3, arrayList5, j6));
                        }
                    });
                } else {
                    this.a1 = ConnectionsManager.generateClassGuid();
                }
            }
        }
        return V(a77Var);
    }

    public final void r0(boolean z) {
        zm4 zm4Var;
        as9 as9Var = this.I0;
        if (as9Var == null || (zm4Var = as9Var.a.e) == null || zm4Var.P == z || zm4Var.j == null) {
            return;
        }
        zm4Var.P = z;
        if (z) {
            zm4Var.d();
        }
        AnimatorSet animatorSet = zm4Var.Q;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        zm4Var.Q = animatorSet2;
        animatorSet2.setDuration(150L);
        zm4Var.Q.setInterpolator(v43.f);
        zm4Var.Q.playTogether(ObjectAnimator.ofFloat(zm4Var.j, (Property<ym4, Float>) View.ALPHA, z ? 0.0f : 1.0f), ObjectAnimator.ofFloat(zm4Var.j, (Property<ym4, Float>) View.SCALE_X, z ? 0.8f : 1.0f), ObjectAnimator.ofFloat(zm4Var.j, (Property<ym4, Float>) View.SCALE_Y, z ? 0.8f : 1.0f));
        zm4Var.Q.start();
    }

    public final void s0(TextureView textureView, ix ixVar, FrameLayout frameLayout, boolean z) {
        if (textureView != null) {
            if (!z && this.H0 == textureView) {
                if (this.F0 != null && this.I0 == null) {
                    w0(w());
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

    public final void t0() {
        this.M = true;
        AudioManager audioManager = ls7.p0;
        audioManager.setBluetoothScoOn(false);
        audioManager.setSpeakerphoneOn(false);
    }

    public final void u(boolean z) {
        File file;
        b0(false);
        l0(false);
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
        c0();
        this.y0 = false;
        this.r = false;
        this.P = false;
    }

    public final void u0(ArrayList arrayList, boolean z) {
        ArrayList arrayList2 = arrayList != null ? new ArrayList(arrayList) : null;
        this.f0 = arrayList2;
        if (arrayList2 != null) {
            this.e0 = z;
            this.g0 = new SparseArray();
            for (int i = 0; i < this.f0.size(); i++) {
                a77 a77Var = (a77) this.f0.get(i);
                this.g0.put(a77Var.e1(), a77Var);
            }
        }
    }

    public final Bitmap w() {
        ix ixVar;
        if (this.H0 != null && (ixVar = this.M0) != null && ixVar.getParent() != null && this.H0.isAvailable()) {
            try {
                return this.H0.getBitmap();
            } catch (Throwable th) {
                ed4.g(th, true);
            }
        }
        return null;
    }

    public final void w0(Bitmap bitmap) {
        if (this.F0 != null) {
            as9 as9Var = this.I0;
            if (as9Var != null) {
                as9Var.a.e();
            } else {
                if (this.K0 == null) {
                    return;
                }
                as9 as9Var2 = new as9();
                this.I0 = as9Var2;
                try {
                    as9Var2.b = as9Var2.a.i(this.K0, bitmap, true);
                } catch (Exception e) {
                    ed4.g(e, true);
                }
                if (as9Var2.b == null) {
                    this.I0 = null;
                    as9Var2.a();
                    return;
                }
            }
            E();
            this.F0.z0(this.I0.b);
        }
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
    public final zh2 x() {
        FileOutputStream fileOutputStream;
        wh2 wh2Var;
        wh2 wh2Var2;
        ?? r11;
        a77 a77Var = this.v0;
        FileOutputStream fileOutputStream2 = null;
        String str = null;
        if (a77Var != null) {
            ?? r2 = 1;
            r2 = 1;
            String y1 = a77Var.y1(true);
            String w1 = this.v0.w1(true);
            TLRPC.Document F0 = this.v0.F0();
            if (this.v0.g4() || a77.K4(this.v0.k) || this.v0.I3()) {
                a77 a77Var2 = this.v0;
                File file = (!a77Var2.y0 || a77Var2.k == null) ? null : new File(this.v0.k.attachPath);
                if (file == null || !file.exists()) {
                    zc4.H(this.v0.K1);
                    file = zc4.N(this.v0.k, false, true);
                }
                if (file != null && file.exists()) {
                    String t1 = this.v0.t1();
                    Uri parse = Uri.parse("file://" + file.getAbsolutePath());
                    sv6 sv6Var = new sv6(0);
                    g00 g00Var = this.E0;
                    if (g00Var != null) {
                        if (!TextUtils.isEmpty(g00Var.c)) {
                            sv6Var.b("com.google.android.gms.cast.metadata.TITLE", this.E0.c);
                        }
                        if (!TextUtils.isEmpty(this.E0.d)) {
                            sv6Var.b("com.google.android.gms.cast.metadata.ARTIST", this.E0.d);
                        }
                        if (!TextUtils.isEmpty(this.E0.f)) {
                            sv6Var.b("com.google.android.gms.cast.metadata.ALBUM_TITLE", this.E0.f);
                        }
                        if (!TextUtils.isEmpty(this.E0.e)) {
                            sv6Var.b("com.google.android.gms.cast.metadata.ALBUM_ARTIST", this.E0.e);
                        }
                        if (!TextUtils.isEmpty(this.E0.m)) {
                            sv6Var.b("com.google.android.gms.cast.metadata.COMPOSER", this.E0.m);
                        }
                        short s = this.E0.k;
                        Bundle bundle = sv6Var.b;
                        if (s != 0) {
                            r11 = "com.google.android.gms.cast.metadata.DISC_NUMBER";
                            sv6.c(2, "com.google.android.gms.cast.metadata.DISC_NUMBER");
                            bundle.putInt("com.google.android.gms.cast.metadata.DISC_NUMBER", s);
                        }
                        short s2 = this.E0.j;
                        FileOutputStream fileOutputStream3 = r11;
                        if (s2 != 0) {
                            sv6.c(2, "com.google.android.gms.cast.metadata.TRACK_NUMBER");
                            bundle.putInt("com.google.android.gms.cast.metadata.TRACK_NUMBER", s2);
                            fileOutputStream3 = "com.google.android.gms.cast.metadata.TRACK_NUMBER";
                        }
                        g00 g00Var2 = this.E0;
                        if (g00Var2.o != null) {
                            File file2 = g00Var2.q;
                            if (file2 == null || !file2.exists()) {
                                file2 = zbb.w(wec.t0, "jpg");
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
                                                ed4.g(e, true);
                                                fileOutputStream3 = fileOutputStream;
                                            }
                                        } catch (Exception e2) {
                                            e = e2;
                                            ed4.g(e, true);
                                            if (fileOutputStream != null) {
                                                try {
                                                    fileOutputStream.close();
                                                } catch (Exception e3) {
                                                    ed4.g(e3, true);
                                                }
                                            }
                                            file2 = null;
                                            fileOutputStream3 = fileOutputStream;
                                            r2 = this.E0;
                                            r2.q = file2;
                                            if (file2 != null) {
                                                wz6 wz6Var = (wz6) uh2.G().b;
                                                wh2Var = (wh2) wz6Var.b;
                                                if (wh2Var != null) {
                                                }
                                                str = "/file" + Utilities.c.nextLong();
                                                wh2Var2 = (wh2) wz6Var.b;
                                                if (wh2Var2 == null) {
                                                }
                                                wh2Var2.k(file2, str);
                                                sv6Var.a.add(new z1d(Uri.parse(wh2.i(wh2.h(), str)), 0, 0));
                                            }
                                            xh2 xh2Var = new xh2(t1, parse, "/player_" + this.v0.e1());
                                            xh2Var.e = y1;
                                            xh2Var.f = w1;
                                            xh2Var.h = sv6Var;
                                            return new zh2(new yh2(xh2Var));
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        fileOutputStream2 = fileOutputStream3;
                                        if (fileOutputStream2 != null) {
                                            try {
                                                fileOutputStream2.close();
                                            } catch (Exception e4) {
                                                ed4.g(e4, r2);
                                            }
                                        }
                                        throw th;
                                    }
                                } catch (Exception e5) {
                                    e = e5;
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
                                wz6 wz6Var2 = (wz6) uh2.G().b;
                                wh2Var = (wh2) wz6Var2.b;
                                if (wh2Var != null) {
                                    Pair pair = wh2Var.i;
                                    if ((pair == null ? null : (File) pair.second) != null) {
                                        if (TextUtils.equals((pair == null ? null : (File) pair.second).getAbsolutePath(), file2.getAbsolutePath())) {
                                            Pair pair2 = ((wh2) wz6Var2.b).i;
                                            if (pair2 != null) {
                                                str = (String) pair2.first;
                                            }
                                            sv6Var.a.add(new z1d(Uri.parse(wh2.i(wh2.h(), str)), 0, 0));
                                        }
                                    }
                                }
                                str = "/file" + Utilities.c.nextLong();
                                wh2Var2 = (wh2) wz6Var2.b;
                                if (wh2Var2 == null) {
                                    wh2Var2 = new wh2();
                                    wz6Var2.b = wh2Var2;
                                }
                                wh2Var2.k(file2, str);
                                sv6Var.a.add(new z1d(Uri.parse(wh2.i(wh2.h(), str)), 0, 0));
                            }
                        }
                    }
                    xh2 xh2Var2 = new xh2(t1, parse, "/player_" + this.v0.e1());
                    xh2Var2.e = y1;
                    xh2Var2.f = w1;
                    xh2Var2.h = sv6Var;
                    return new zh2(new yh2(xh2Var2));
                }
            }
            jjc jjcVar = this.F0;
            if (jjcVar != null) {
                return jjcVar.Q(uv6.q(new StringBuilder(), F0 != null ? F0.id : this.v0.e1(), ""), y1, w1);
            }
            jjc jjcVar2 = this.j0;
            if (jjcVar2 != null) {
                return jjcVar2.Q(uv6.q(new StringBuilder(), F0 != null ? F0.id : this.v0.e1(), ""), y1, w1);
            }
        }
        return null;
    }

    public final void x0() {
        Collections.sort(this.S0, new lb6((byte) 3));
    }

    public final void y0(boolean z) {
        a77 a77Var = this.v0;
        if (a77Var != null) {
            lq7.f(a77Var.K1).k(lq7.t2, Boolean.valueOf(this.M));
            jjc jjcVar = this.F0;
            if (jjcVar != null) {
                jjcVar.w0(this.M ? 0 : 3);
                if (z) {
                    U(this.v0, true);
                    return;
                }
                if (this.F0.S() < 1000) {
                    this.F0.o0(0L);
                }
                this.F0.g0();
                return;
            }
            jjc jjcVar2 = this.j0;
            boolean z2 = jjcVar2 != null;
            a77 a77Var2 = this.v0;
            float f = a77Var2.b0;
            int i = a77Var2.j0;
            if (z || jjcVar2 == null || !jjcVar2.c0() || i * f > 1.0f) {
                a77Var2.b0 = f;
            } else {
                a77Var2.b0 = 0.0f;
            }
            m(false, true, false, false);
            V(a77Var2);
            if (z) {
                if (z2) {
                    hl.e3(new vp6((Object) this, (Object) a77Var2, (byte) 2), 100L);
                } else {
                    U(a77Var2, true);
                }
            }
        }
    }

    public final void z0(a77 a77Var) {
        synchronized (this.A0) {
            Timer timer = this.z0;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.z0 = null;
                } catch (Exception e) {
                    ed4.g(e, true);
                }
            }
            a77Var.S0();
            Timer timer2 = new Timer();
            this.z0 = timer2;
            timer2.schedule(new ty2(this, a77Var, (byte) 2), 0L, 17L);
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
