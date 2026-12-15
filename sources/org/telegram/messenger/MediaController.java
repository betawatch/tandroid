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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class MediaController implements AudioManager.OnAudioFocusChangeListener, ov7, SensorEventListener {
    public static final ConcurrentHashMap K1 = new ConcurrentHashMap();
    public static volatile MediaController L1;
    public static long M1;
    public static boolean N1;
    public boolean A1;
    public boolean B0;
    public t30 B1;
    public boolean C0;
    public ly6 C1;
    public vu6 D0;
    public float D1;
    public byte E;
    public o10 E0;
    public ValueAnimator E1;
    public int F;
    public vpc F0;
    public int G;
    public boolean G0;
    public pw G1;
    public long H;
    public TextureView H0;
    public boolean H1;
    public hx9 I0;
    public su6 I1;
    public boolean J;
    public ImageView J0;
    public xu6 J1;
    public boolean K;
    public LaunchActivity K0;
    public ViewGroup L0;
    public boolean M;
    public gy M0;
    public boolean N;
    public boolean N0;
    public boolean O;
    public FrameLayout O0;
    public boolean P;
    public float P0;
    public boolean Q;
    public boolean Q0;
    public float R;
    public hj7 R0;
    public byte V;
    public int V0;
    public boolean W;
    public boolean W0;
    public boolean X;
    public boolean Y0;
    public boolean Z;
    public long Z0;
    public final i10 a;
    public int a1;
    public zu6 b0;
    public long b1;
    public SensorManager c;
    public PowerManager.WakeLock d;
    public Sensor e;
    public boolean e0;
    public TLRPC.TL_document e1;
    public Sensor f;
    public ArrayList f0;
    public SparseArray g0;
    public int g1;
    public Sensor h;
    public File h1;
    public long i1;
    public long j1;
    public long k1;
    public long l1;
    public boolean m0;
    public qd7 m1;
    public Sensor n;
    public int n0;
    public bb7 n1;
    public String o0;
    public bb7 o1;
    public long p0;
    public TL_stories.StoryItem p1;
    public bea q1;
    public boolean r;
    public gw1 s;
    public byte s1;
    public boolean t1;
    public float u0;
    public int u1;
    public bb7 v0;
    public boolean v1;
    public boolean w;
    public bb7 w0;
    public volatile b40 w1;
    public long x;
    public ru6 x0;
    public volatile wt6 x1;
    public int y;
    public boolean y0;
    public boolean y1;
    public boolean z1;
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
    public vpc j0 = null;
    public vpc k0 = null;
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
    public final eu6 d1 = new eu6(this);
    public int f1 = -1;
    public final Object r1 = new Object();
    public final lf0 F1 = new lf0(this, 8);

    public MediaController() {
        byte b = 1;
        this.a = new i10(this, b);
        Utilities.e.b(new vt6(this, (byte) 0));
        bm.f3(new vt6(this, b));
    }

    public static int B(String str) {
        int i;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(str);
            i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(20));
        } catch (Exception e) {
            cg4.g(e, true);
            i = 0;
        }
        try {
            mediaMetadataRetriever.release();
        } catch (Throwable th) {
            cg4.g(th, true);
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
                                cg4.g(e, true);
                                return true;
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e3) {
                cg4.g(e3, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    cg4.g(e4, true);
                }
            }
            throw th;
        }
    }

    public static void G0(File file, File file2, OutputStream outputStream, boolean[] zArr) {
        String n = dt8.n(file2.length(), "<?xpacket begin=\"\ufeff\" id=\"W5M0MpCehiHzreSzNTczkc9d\"?><x:xmpmeta xmlns:x=\"adobe:ns:meta/\"><rdf:RDF xmlns:rdf=\"http://www.w3.org/1999/02/22-rdf-syntax-ns#\"><rdf:Description rdf:about=\"\" xmlns:GCamera=\"http://ns.google.com/photos/1.0/camera/\" xmlns:Container=\"http://ns.google.com/photos/1.0/container/\" xmlns:Item=\"http://ns.google.com/photos/1.0/container/item/\" GCamera:MotionPhoto=\"1\" GCamera:MotionPhotoVersion=\"1\" GCamera:MotionPhotoPresentationTimestampUs=\"0\"><Container:Directory><rdf:Seq><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"image/jpeg\" Item:Semantic=\"Primary\" Item:Length=\"0\" Item:Padding=\"0\"/></rdf:li><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"video/mp4\" Item:Semantic=\"MotionPhoto\" Item:Length=\"", "\" Item:Padding=\"0\"/></rdf:li></rdf:Seq></Container:Directory></rdf:Description></rdf:RDF></x:xmpmeta><?xpacket end=\"w\"?>");
        byte[] bytes = "http://ns.adobe.com/xap/1.0/\u0000".getBytes("UTF-8");
        byte[] bytes2 = n.getBytes("UTF-8");
        int length = bytes.length + bytes2.length + 2;
        if (length > 65535) {
            wu3.d(qs9.j(length, "XMP segment too large: "));
            return;
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            int read = fileInputStream.read();
            int read2 = fileInputStream.read();
            if (read != 255 || read2 != 216) {
                throw new IOException("Not a JPEG: " + file);
            }
            outputStream.write(sv7.d4);
            outputStream.write(sv7.s3);
            outputStream.write(sv7.d4);
            outputStream.write(sv7.B3);
            outputStream.write((length >> 8) & sv7.d4);
            outputStream.write(length & sv7.d4);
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
                                    cg4.g(e, true);
                                    return true;
                                }
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e3) {
                cg4.g(e3, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    cg4.g(e4, true);
                }
            }
            throw th;
        }
    }

    public static void M() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            bm.f3(new ln6((byte) 2));
        } else {
            qy4.a().b(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x005b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int O(int i, int i2, int i3, int i4, int i5) {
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
                int B = (int) (((int) l4c.B(f, 2000.0f, 1000.0f, 1.13f)) / (921600.0f / (i5 * i4)));
                return i3 >= B ? min : min > i6 ? i6 : Math.max(min, B);
            }
            i6 = 2600000;
        }
        f = 1.0f;
        int min2 = (int) (((int) (i3 / Math.min(i / i4, i2 / i5))) * f2);
        int B2 = (int) (((int) l4c.B(f, 2000.0f, 1000.0f, 1.13f)) / (921600.0f / (i5 * i4)));
        if (i3 >= B2) {
        }
    }

    public static void a0(String str, String str2, Context context, zmc zmcVar) {
        de deVar;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || context == null) {
            return;
        }
        File file = new File(str);
        File file2 = new File(str2);
        if (!file.exists() || !file2.exists()) {
            b0(str, context, 0, null, null, zmcVar);
            return;
        }
        if (bm.J1(Uri.fromFile(file), 0) || bm.J1(Uri.fromFile(file2), 0)) {
            return;
        }
        byte b = 1;
        boolean[] zArr = {false};
        boolean[] zArr2 = new boolean[1];
        try {
            de deVar2 = new de(2, null, context);
            deVar2.n(ii6.M0(2131748497, null));
            deVar2.setCanceledOnTouchOutside(false);
            deVar2.setCancelable(true);
            deVar2.setOnCancelListener(new jp1(zArr, (byte) 3));
            bm.g3(new xt6(zArr2, deVar2, b), 250L);
            deVar = deVar2;
        } catch (Exception e) {
            cg4.g(e, true);
            deVar = null;
        }
        new Thread(new ag7(file, file2, zArr, zmcVar, deVar, zArr2)).start();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b0(String str, Context context, int i, String str2, String str3, zmc zmcVar) {
        File file;
        de deVar;
        if (str == null || context == null) {
            return;
        }
        byte b = 0;
        if (!TextUtils.isEmpty(str)) {
            File file2 = new File(str);
            if (file2.exists() && !bm.J1(Uri.fromFile(file2), 0)) {
                file = file2;
                if (file == null) {
                    boolean[] zArr = {false};
                    if (file.exists()) {
                        boolean[] zArr2 = new boolean[1];
                        if (i != 0) {
                            try {
                                de deVar2 = new de(2, null, context);
                                deVar2.n(ii6.M0(2131748497, null));
                                deVar2.setCanceledOnTouchOutside(false);
                                deVar2.setCancelable(true);
                                deVar2.setOnCancelListener(new jp1(zArr, (byte) 2));
                                bm.g3(new xt6(zArr2, deVar2, b), 250L);
                                deVar = deVar2;
                            } catch (Exception e) {
                                cg4.g(e, true);
                            }
                            new Thread(new kl0(i, file, str2, deVar, zArr, str3, zmcVar, zArr2)).start();
                            return;
                        }
                        deVar = null;
                        new Thread(new kl0(i, file, str2, deVar, zArr, str3, zmcVar, zArr2)).start();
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

    public static Uri c0(int i, File file, String str) {
        Uri contentUri;
        try {
            ContentValues contentValues = new ContentValues();
            String E = xf4.E(file);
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
                    str = bm.q0(0, E);
                }
                contentUri = MediaStore.Images.Media.getContentUri("external_primary");
                contentValues.put("relative_path", new File(Environment.DIRECTORY_PICTURES, "Telegram") + File.separator);
                contentValues.put("_display_name", str);
                contentValues.put("mime_type", mimeTypeFromExtension);
            } else if (i == 1) {
                if (str == null) {
                    str = bm.q0(1, E);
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
                bm.D(fileInputStream, a.b.getContentResolver().openOutputStream(insert));
                fileInputStream.close();
            }
            return insert;
        } catch (Exception e) {
            cg4.g(e, true);
            return null;
        }
    }

    public static native boolean cropOpusFile(String str, String str2, long j, long j2);

    public static void d0(Context context, k5 k5Var, ArrayList arrayList, tl7 tl7Var) {
        if (arrayList.isEmpty()) {
            return;
        }
        pu6 pu6Var = new pu6();
        pu6Var.d = new HashMap();
        pu6Var.a = k5Var;
        pu6Var.c = arrayList;
        pu6Var.s = tl7Var;
        pu6Var.w = ((bb7) arrayList.get(0)).K3();
        int i = k5Var.a;
        sv7.f(i).a(pu6Var, sv7.a2);
        sv7.f(i).a(pu6Var, sv7.Z1);
        sv7.f(i).a(pu6Var, sv7.b2);
        de deVar = new de(2, PhotoViewer.r0().V0() ? new s83() : null, context);
        pu6Var.b = deVar;
        deVar.n(ii6.M0(2131748497, null));
        deVar.setCancelable(true);
        deVar.I = true;
        deVar.setOnCancelListener(new lt0(pu6Var, (byte) 13));
        bm.g3(new ou6(pu6Var, (byte) 1), 250L);
        new Thread(new ou6(pu6Var, (byte) 2)).start();
    }

    public static native byte[] getWaveform(String str);

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0034, code lost:
    
        if (r1.getProfileConnectionState(1) != 2) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void h0(boolean z) {
        AudioManager audioManager = (AudioManager) a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
        if (hoa.q0 && !z6f.d("android.permission.BLUETOOTH_CONNECT")) {
            hoa.q0 = false;
            hoa.x();
        }
        if (!(audioManager.isBluetoothScoAvailableOffCall() && hoa.q0) && z) {
            return;
        }
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter != null) {
            try {
            } catch (SecurityException unused) {
                return;
            } catch (Throwable th) {
                cg4.g(th, true);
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

    public static native int isOpusFile(String str);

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
    
        cg4.g(r0, true);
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
    public static String p(long j, Uri uri, String str) {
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
                String r = xf4.r(x(uri));
                if (r == null) {
                    int p = hoa.p();
                    hoa.x();
                    Locale locale = Locale.US;
                    r = p + "." + str;
                }
                file = bm.i1();
                try {
                    file.mkdirs();
                    if (!bm.J1(Uri.fromFile(file), 0)) {
                        int i3 = 0;
                        do {
                            File i1 = bm.i1();
                            if (i3 == 0) {
                                file2 = new File(i1, r);
                            } else {
                                int lastIndexOf = r.lastIndexOf(".");
                                if (lastIndexOf > 0) {
                                    file = new File(i1, r.substring(0, lastIndexOf) + " (" + i3 + ")" + r.substring(lastIndexOf));
                                    i3++;
                                } else {
                                    file2 = new File(i1, r + " (" + i3 + ")");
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
                                    if (bm.J1(null, ((Integer) r8.invoke(fileInputStream.getFD(), null)).intValue())) {
                                        try {
                                            inputStream.close();
                                        } catch (Exception e) {
                                            cg4.g(e, true);
                                        }
                                        if (j > 0) {
                                        }
                                    }
                                } catch (Throwable th2) {
                                    cg4.g(th2, true);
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
                                                    cg4.g(e2, true);
                                                }
                                                try {
                                                    r8.close();
                                                } catch (Exception e3) {
                                                    cg4.g(e3, true);
                                                }
                                                if (j > 0) {
                                                }
                                            }
                                        }
                                    } catch (Exception e4) {
                                        e = e4;
                                        i2 = i;
                                        cg4.g(e, true);
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                            } catch (Exception e5) {
                                                cg4.g(e5, true);
                                            }
                                        }
                                        if (r8 != 0) {
                                            try {
                                                r8.close();
                                            } catch (Exception e6) {
                                                cg4.g(e6, true);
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
                                                cg4.g(e7, true);
                                            }
                                        }
                                        if (fileOutputStream != null) {
                                            try {
                                                fileOutputStream.close();
                                            } catch (Exception e8) {
                                                cg4.g(e8, true);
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
            cg4.g(e13, true);
        }
        if (j > 0) {
            file.delete();
        }
        return absolutePath;
    }

    public static File q(String str) {
        File file;
        try {
            File i1 = bm.i1();
            i1.mkdirs();
            if (bm.J1(Uri.fromFile(i1), 0)) {
                return null;
            }
            int i = 0;
            do {
                File i12 = bm.i1();
                if (i == 0) {
                    file = new File(i12, str);
                } else {
                    int lastIndexOf = str.lastIndexOf(".");
                    if (lastIndexOf > 0) {
                        file = new File(i12, str.substring(0, lastIndexOf) + " (" + i + ")" + str.substring(lastIndexOf));
                    } else {
                        file = new File(i12, str + " (" + i + ")");
                    }
                }
                i++;
            } while (file.exists());
            return file;
        } catch (Exception e) {
            cg4.g(e, true);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int r(int i, int i2, int i3, boolean z) {
        MediaCodec createEncoderByType;
        String str = i + "" + i2 + "" + i3;
        ConcurrentHashMap concurrentHashMap = K1;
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

    public static int s(MediaExtractor mediaExtractor, boolean z) {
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

    public static boolean u() {
        try {
            for (AudioDeviceInfo audioDeviceInfo : qx7.p0.getDevices(2)) {
                int type = audioDeviceInfo.getType();
                if ((type == 8 || type == 7 || type == 26 || type == 27 || type == 4 || type == 3) && audioDeviceInfo.isSink()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            cg4.g(e, true);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0054 A[Catch: Exception -> 0x0067, TryCatch #4 {Exception -> 0x0067, blocks: (B:7:0x0008, B:12:0x0054, B:14:0x0061, B:44:0x004d), top: B:6:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String x(Uri uri) {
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
                    cg4.g(e, true);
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
            cg4.g(e3, true);
            return "";
        }
    }

    public static MediaController y() {
        MediaController mediaController;
        MediaController mediaController2 = L1;
        if (mediaController2 != null) {
            return mediaController2;
        }
        synchronized (MediaController.class) {
            mediaController = L1;
            if (mediaController == null) {
                mediaController = new MediaController();
                L1 = mediaController;
            }
        }
        return mediaController;
    }

    public final long A(bb7 bb7Var) {
        bb7 bb7Var2 = this.v0;
        if ((this.j0 != null || this.F0 != null) && bb7Var != null && bb7Var2 != null && K(bb7Var)) {
            try {
                vpc vpcVar = this.j0;
                if (vpcVar != null) {
                    return vpcVar.S();
                }
                vpc vpcVar2 = this.F0;
                if (vpcVar2 != null) {
                    return vpcVar2.S();
                }
            } catch (Exception unused) {
            }
        }
        return -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A0(final int i, int i2, boolean z, boolean z2) {
        if (!this.y1) {
            this.y0 = false;
            this.r = false;
            this.P = false;
            return;
        }
        t30 t30Var = this.B1;
        if (t30Var != null) {
            this.B1 = null;
            if (i == 0) {
                t(false);
                return;
            }
            this.s1 = i;
            this.t1 = z;
            this.u1 = i2;
            this.v1 = z2;
            o(t30Var);
            return;
        }
        if (this.z1) {
            if (this.s1 == 3) {
                this.s1 = i;
                this.t1 = z;
                this.u1 = i2;
                this.v1 = z2;
                if (i == 0) {
                    if (this.w1 != null) {
                        b40 b40Var = this.w1;
                        b40Var.h = false;
                        b40Var.b.b();
                    }
                    t(false);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2 && this.w1 != null && this.w1.b()) {
            this.y0 = false;
            this.r = false;
            this.P = false;
            return;
        }
        if (this.x1 != null) {
            bm.r(this.x1);
            this.x1 = null;
        }
        this.z1 = true;
        this.s1 = i;
        this.t1 = z;
        this.u1 = i2;
        this.v1 = z2;
        if (this.w1 == null) {
            t(false);
        } else {
            b40 b40Var2 = this.w1;
            if (i == 0) {
                b40Var2.h = false;
                b40Var2.b.b();
                t(false);
            } else {
                b40Var2.h = true;
                q40 q40Var = b40Var2.b;
                q40Var.getClass();
                q40.s();
                int i3 = q40Var.e().a;
                if (b40Var2.h && (i3 == 3 || i3 == 5)) {
                    b40Var2.h = false;
                    b40Var2.b.i();
                }
            }
        }
        try {
            this.L0.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        final int i4 = this.g1;
        final int i5 = this.f1;
        bm.f3(new Runnable() { // from class: zt6
            @Override // java.lang.Runnable
            public final void run() {
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                sv7.f(i4).k(sv7.p2, Integer.valueOf(i5), Integer.valueOf(i == 2 ? 1 : 0));
            }
        });
    }

    public final void B0(boolean z) {
        if (this.y1) {
            this.A1 = z;
            if (this.w1 != null) {
                if (this.w1.b()) {
                    W(true);
                    h0(true);
                }
                b40 b40Var = this.w1;
                q40 q40Var = b40Var.b;
                q40Var.getClass();
                q40.s();
                int i = q40Var.e().a;
                if (i == 6) {
                    b40Var.j = !b40Var.j;
                    return;
                }
                b40Var.j = false;
                if (i == 3) {
                    b40Var.b.o();
                    return;
                }
                if (i == 5) {
                    q40 q40Var2 = b40Var.b;
                    q40Var2.getClass();
                    q40.s();
                    if (q40Var2.G == 5) {
                        q40Var2.h.b("resume requested: trim=" + q40Var2.r + ".." + q40Var2.s + ", sourceDurationMs=" + q40Var2.k());
                        q40Var2.r();
                        q40Var2.u(6);
                        n40 n40Var = q40Var2.z;
                        if (n40Var == null) {
                            q40Var2.h(new IllegalStateException("Output generation is missing"));
                            return;
                        }
                        long j = q40Var2.r;
                        long j2 = q40Var2.s;
                        boolean z2 = j2 >= q40.t(q40Var2.p);
                        q40Var2.l(1);
                        long j3 = ((j2 - j) * 48000) / 1000;
                        q40Var2.p = j3;
                        q40Var2.r = 0L;
                        q40Var2.s = q40.t(j3);
                        q40Var2.d();
                        q40Var2.h.b("resume prefix selected: source=" + n40Var.b.getName() + ", trim=" + j + ".." + j2);
                        File file = n40Var.b;
                        if (z2) {
                            j2 = -1;
                        }
                        q40Var2.w(j, j2, file);
                    }
                }
            }
        }
    }

    public final boolean C() {
        ArrayList arrayList;
        bb7 bb7Var = this.v0;
        return bb7Var == null || !(bb7.T4(bb7Var.k) || this.v0.i4()) || (arrayList = this.f0) == null || arrayList.size() <= 1 || !this.f0.contains(this.v0) || this.f0.indexOf(this.v0) >= this.f0.size() - 1;
    }

    public final boolean C0(int i, ArrayList arrayList) {
        bb7 bb7Var;
        int i2;
        bb7 bb7Var2;
        int i3 = this.V0;
        boolean z = ConnectionsManager.getInstance(glc.t0).getConnectionState() == 2;
        this.V0 += i;
        if (z) {
            while (this.V0 < arrayList.size() && (i2 = this.V0) >= 0 && ((bb7Var2 = (bb7) arrayList.get(i2)) == null || !bb7Var2.z0)) {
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
                    bb7Var = (bb7) arrayList.get(i5);
                    if (bb7Var == null && bb7Var.z0) {
                        break;
                    }
                    this.V0 += i;
                } else {
                    if (i5 < i3) {
                        break;
                    }
                    bb7Var = (bb7) arrayList.get(i5);
                    if (bb7Var == null) {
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

    public final boolean D() {
        if (this.e1 == null) {
            return false;
        }
        if (!J()) {
            return true;
        }
        gw1 gw1Var = this.s;
        return gw1Var != null && this.f1 == gw1Var.getClassGuid();
    }

    public final void D0() {
        bb7 bb7Var = this.v0;
        if (bb7Var != null && G() && this.i0 && (bb7.T4(bb7Var.k) || bb7Var.K3())) {
            Q(bb7Var);
        }
        this.i0 = false;
    }

    public final void E() {
        ImageView imageView = this.J0;
        if (imageView != null) {
            bm.E2(imageView);
            this.J0.setImageDrawable(null);
            this.J0 = null;
        }
    }

    public final void E0(File file, long j, byte[] bArr) {
        TLRPC.TL_document tL_document = this.e1;
        if (tL_document == null) {
            return;
        }
        tL_document.date = ConnectionsManager.getInstance(this.g1).getCurrentTime();
        this.e1.size = (int) file.length();
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
        tL_documentAttributeAudio.voice = true;
        tL_documentAttributeAudio.waveform = bArr;
        if (bArr != null) {
            tL_documentAttributeAudio.flags |= 4;
        }
        tL_documentAttributeAudio.duration = j / 1000.0d;
        this.e1.attributes.clear();
        this.e1.attributes.add(tL_documentAttributeAudio);
    }

    public final void F0(bb7 bb7Var, int[] iArr, boolean z, boolean z2, int i) {
        bb7 bb7Var2;
        if (this.F0 != null) {
            if (i == 4 || i == 1) {
                try {
                    this.K0.getWindow().clearFlags(128);
                } catch (Exception e) {
                    cg4.g(e, true);
                }
            } else {
                try {
                    this.K0.getWindow().addFlags(128);
                } catch (Exception e2) {
                    cg4.g(e2, true);
                }
            }
            eu6 eu6Var = this.d1;
            if (i == 3) {
                this.G0 = true;
                bb7 bb7Var3 = this.v0;
                if (bb7Var3 != null && (bb7.N4(bb7Var3.k) || this.v0.i4())) {
                    bm.r(eu6Var);
                    xf4.H(bb7Var.K1).b0(this.v0.F0(), true, false);
                }
                this.Q0 = true;
                return;
            }
            if (i == 2) {
                if (!z2 || (bb7Var2 = this.v0) == null) {
                    return;
                }
                if (bb7.N4(bb7Var2.k) || this.v0.i4()) {
                    if (this.G0) {
                        eu6Var.run();
                        return;
                    } else {
                        bm.g3(eu6Var, 1000L);
                        return;
                    }
                }
                return;
            }
            if (this.F0.c0() && i == 4) {
                bb7 bb7Var4 = this.v0;
                if (bb7Var4 == null || !bb7.N4(bb7Var4.k) || z || (iArr != null && iArr[0] >= 4)) {
                    if (Y()) {
                        return;
                    }
                    l(true, C(), true, false);
                } else {
                    this.F0.o0(0L);
                    if (iArr != null) {
                        iArr[0] = iArr[0] + 1;
                    }
                }
            }
        }
    }

    public final boolean G() {
        return this.h0 || this.B0;
    }

    public final boolean H(bb7 bb7Var) {
        bb7 bb7Var2;
        boolean z;
        if (bb7Var != null && bb7Var.j2) {
            return false;
        }
        if ((this.j0 == null && this.F0 == null) || bb7Var == null || (bb7Var2 = this.v0) == null) {
            return false;
        }
        long j = bb7Var2.T;
        if (j != 0 && j == bb7Var.T) {
            z = this.B0;
        } else {
            if (!K(bb7Var)) {
                return false;
            }
            z = this.B0;
        }
        return !z;
    }

    public final boolean I() {
        return (this.x1 == null && this.e1 == null) ? false : true;
    }

    public final boolean J() {
        return this.y1 && this.w1 != null && this.w1.b();
    }

    public final boolean K(bb7 bb7Var) {
        bb7 bb7Var2 = this.v0;
        if (bb7Var2 != null && bb7.B0(bb7Var2.k) == bb7.B0(bb7Var.k) && this.v0.f1() == bb7Var.f1()) {
            if ((this.v0.T == 0) == (bb7Var.T == 0)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N() {
        bb7 bb7Var;
        int i;
        long j;
        long j2;
        long j3;
        TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal;
        hj7 hj7Var = this.R0;
        if (hj7Var != null) {
            hj7Var.b();
            return;
        }
        if (this.Y0 || (bb7Var = this.v0) == null || bb7Var.r1 || si3.B(bb7.B0(bb7Var.k)) || (i = this.a1) == 0) {
            return;
        }
        vu6 vu6Var = this.D0;
        byte b = 0;
        if (vu6Var == null) {
            boolean[] zArr = this.X0;
            boolean z = zArr[0];
            int[] iArr = this.c1;
            if (!z) {
                this.Y0 = true;
                qy6.d0(k5.a(this.v0.K1).a).Q0(bb7.B0(this.v0.k), 50, iArr[0], 0, 4, this.b1, 1, this.a1, 0, null, null);
                return;
            } else {
                if (this.Z0 == 0 || zArr[1]) {
                    return;
                }
                this.Y0 = true;
                qy6.d0(k5.a(this.v0.K1).a).Q0(this.Z0, 50, iArr[0], 0, 4, 0L, 1, this.a1, 0, null, null);
                return;
            }
        }
        if (vu6Var.g) {
            return;
        }
        ArrayList arrayList = this.S0;
        if (arrayList.isEmpty()) {
            return;
        }
        int i2 = ((bb7) arrayList.get(0)).K1;
        if (this.D0.c != 0) {
            TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
            vu6 vu6Var2 = this.D0;
            tL_messages_search.q = vu6Var2.a;
            tL_messages_search.limit = 20;
            ql4 ql4Var = vu6Var2.b;
            tL_messages_search.filter = ql4Var == null ? new TLRPC.TL_inputMessagesFilterEmpty() : ql4Var.e;
            tL_messages_search.peer = mj7.s1(k5.a(i2).a).j1(this.D0.c);
            tL_messages_search.offset_id = ((bb7) o40.h(1, arrayList)).f1();
            vu6 vu6Var3 = this.D0;
            long j4 = vu6Var3.d;
            if (j4 > 0) {
                tL_messages_search.min_date = (int) (j4 / 1000);
            }
            long j5 = vu6Var3.e;
            tL_messages_searchGlobal = tL_messages_search;
            if (j5 > 0) {
                tL_messages_search.min_date = (int) (j5 / 1000);
                tL_messages_searchGlobal = tL_messages_search;
            }
        } else {
            TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = new TLRPC.TL_messages_searchGlobal();
            tL_messages_searchGlobal2.limit = 20;
            vu6 vu6Var4 = this.D0;
            tL_messages_searchGlobal2.q = vu6Var4.a;
            tL_messages_searchGlobal2.filter = vu6Var4.b.e;
            bb7 bb7Var2 = (bb7) o40.h(1, arrayList);
            tL_messages_searchGlobal2.offset_id = bb7Var2.f1();
            vu6 vu6Var5 = this.D0;
            tL_messages_searchGlobal2.offset_rate = vu6Var5.h;
            tL_messages_searchGlobal2.flags |= 1;
            tL_messages_searchGlobal2.folder_id = vu6Var5.i ? 1 : 0;
            TLRPC.Peer peer = bb7Var2.k.peer_id;
            long j6 = peer.channel_id;
            if (j6 == 0) {
                j6 = peer.chat_id;
                if (j6 == 0) {
                    j = peer.user_id;
                    tL_messages_searchGlobal2.offset_peer = mj7.s1(i2).j1(j);
                    vu6 vu6Var6 = this.D0;
                    j2 = vu6Var6.d;
                    if (j2 > 0) {
                        tL_messages_searchGlobal2.min_date = (int) (j2 / 1000);
                    }
                    j3 = vu6Var6.e;
                    tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    if (j3 > 0) {
                        tL_messages_searchGlobal2.min_date = (int) (j3 / 1000);
                        tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    }
                }
            }
            j = -j6;
            tL_messages_searchGlobal2.offset_peer = mj7.s1(i2).j1(j);
            vu6 vu6Var62 = this.D0;
            j2 = vu6Var62.d;
            if (j2 > 0) {
            }
            j3 = vu6Var62.e;
            tL_messages_searchGlobal = tL_messages_searchGlobal2;
            if (j3 > 0) {
            }
        }
        this.Y0 = true;
        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_searchGlobal, new au6(this, i, i2, b));
    }

    public final boolean P(bb7 bb7Var, boolean z) {
        if ((this.j0 != null || this.F0 != null) && bb7Var != null && this.v0 != null && K(bb7Var)) {
            y0();
            try {
                if (this.j0 == null) {
                    vpc vpcVar = this.F0;
                    if (vpcVar != null) {
                        vpcVar.f0();
                    }
                } else if (!z || gp.w() || bb7.T4(this.v0.k) || this.v0.M0() * (1.0f - this.v0.b0) <= 1.0d || !LaunchActivity.H1) {
                    this.j0.f0();
                } else {
                    ValueAnimator valueAnimator = this.E1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllUpdateListeners();
                        this.E1.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                    this.E1 = ofFloat;
                    ofFloat.addUpdateListener(this.F1);
                    this.E1.setDuration(300L);
                    this.E1.addListener(new qx4((Object) this, (byte) 23));
                    this.E1.start();
                }
                this.h0 = true;
                sv7.f(this.v0.K1).k(sv7.i2, Integer.valueOf(this.v0.f1()));
                try {
                    gp.b(1);
                    if (!this.H1) {
                        if (vj2.s().x()) {
                            vj2.s().M(w());
                        }
                        gp.z(false);
                    }
                    return true;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return true;
                }
            } catch (Exception e2) {
                cg4.g(e2, true);
                this.h0 = false;
            }
        }
        return false;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(45:7|(1:11)|12|(6:14|(6:18|(1:308)(1:24)|25|26|(1:28)|29)|310|26|(0)|29)(1:315)|30|(1:307)(1:34)|36|(1:38)(1:306)|39|(4:41|(1:304)(2:45|(1:47))|49|(4:53|54|55|(19:75|(1:77)(1:302)|78|(1:80)|81|(12:251|(2:253|(8:300|(1:299)(1:261)|(1:263)|264|(1:298)(2:268|(1:270))|(3:272|(1:275)|276)(4:290|291|(1:293)|294)|277|(6:279|(1:281)(1:288)|282|(1:284)|285|(1:287))(1:289)))(1:301)|257|(1:259)|299|(0)|264|(1:266)|298|(0)(0)|277|(0)(0))(17:84|85|86|(3:88|(1:91)|92)(3:233|(1:235)|236)|93|94|(6:96|(3:100|(1:104)|105)|106|(1:108)|109|(1:111))(4:216|217|218|(4:222|(1:226)|227|(1:229)))|112|(1:114)|115|(2:213|(1:215))(8:121|(7:123|(1:125)|126|(1:128)|129|(1:131)|132)|212|126|(0)|129|(0)|132)|133|(1:137)|138|(1:140)(1:211)|141|(3:143|(1:145)|146)(1:210))|147|(1:149)|150|(1:158)|159|(4:196|197|(5:199|(1:201)|202|(1:204)|205)|207)(2:161|(3:184|185|(4:187|(1:189)|190|(1:192))))|163|(3:165|166|167)(1:183)|168|169|170|(3:172|(1:174)|175)|177)(6:60|(1:62)|63|(3:65|66|67)(1:74)|68|69)))(1:305)|303|54|55|(1:57)|75|(0)(0)|78|(0)|81|(0)|251|(0)(0)|257|(0)|299|(0)|264|(0)|298|(0)(0)|277|(0)(0)|147|(0)|150|(4:152|154|156|158)|159|(0)(0)|163|(0)(0)|168|169|170|(0)|177) */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0850, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0851, code lost:
    
        cg4.f(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x0125, code lost:
    
        if (r43.J1 == null) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x017a, code lost:
    
        if (r4 == false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x01af, code lost:
    
        if (r44.B() != false) goto L103;
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0472 A[Catch: Exception -> 0x0502, TryCatch #8 {Exception -> 0x0502, blocks: (B:86:0x028f, B:88:0x02b6, B:91:0x02bc, B:92:0x02c5, B:93:0x0367, B:96:0x036f, B:98:0x0375, B:100:0x0382, B:104:0x039a, B:105:0x039e, B:106:0x03a0, B:108:0x03ac, B:109:0x03bc, B:111:0x03c1, B:112:0x0421, B:114:0x0427, B:115:0x042f, B:117:0x0435, B:119:0x043b, B:121:0x0445, B:123:0x0449, B:125:0x044f, B:126:0x045b, B:128:0x0472, B:129:0x0477, B:132:0x0485, B:133:0x049e, B:135:0x04a4, B:137:0x04a8, B:138:0x04b0, B:141:0x04b9, B:143:0x04c7, B:145:0x04cb, B:146:0x04d3, B:210:0x04f9, B:212:0x0452, B:213:0x0494, B:215:0x0498, B:218:0x03d0, B:220:0x03da, B:222:0x03e7, B:226:0x03ff, B:227:0x0403, B:229:0x0411, B:232:0x03cd, B:233:0x02d3, B:235:0x0338, B:236:0x033b, B:217:0x03c5), top: B:85:0x028f, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x06fb  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x07a0  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0807  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0833 A[Catch: Exception -> 0x0850, TryCatch #0 {Exception -> 0x0850, blocks: (B:170:0x082c, B:172:0x0833, B:174:0x083d, B:175:0x0848), top: B:169:0x082c }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x081d  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x073c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0566  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0584  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x05d1  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x05f3  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x06ad  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x06e4  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x060d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:301:0x057e  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0248  */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v55, types: [bb7, vpc] */
    /* JADX WARN: Type inference failed for: r2v56 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Q(final bb7 bb7Var) {
        boolean z;
        long j;
        boolean z2;
        File file;
        final File O;
        float f;
        boolean z3;
        boolean z4;
        boolean K3;
        gy gyVar;
        boolean J4;
        boolean z5;
        String str;
        File file2;
        boolean z6;
        boolean i4;
        vpc vpcVar;
        PowerManager.WakeLock wakeLock;
        ?? r2;
        ru6 ru6Var;
        TLRPC.TL_inputDocument tL_inputDocument;
        byte[] bArr;
        boolean z7;
        int i = sv7.g2;
        int i2 = sv7.i2;
        if (bb7Var == null) {
            return false;
        }
        h();
        byte b = 1;
        if (!(this.j0 == null && this.F0 == null) && K(bb7Var)) {
            if (this.h0 && ((this.j0 != null || this.F0 != null) && this.v0 != null && K(bb7Var))) {
                try {
                    u0(this.v0);
                    ValueAnimator valueAnimator = this.E1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        this.E1.cancel();
                    }
                    if (bb7.T4(bb7Var.k) || bb7Var.i4()) {
                        this.D1 = 1.0f;
                        l0();
                    } else {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.D1, 1.0f);
                        this.E1 = ofFloat;
                        ofFloat.addUpdateListener(this.F1);
                        this.E1.setDuration(300L);
                        this.E1.start();
                    }
                    vpc vpcVar2 = this.j0;
                    if (vpcVar2 != null) {
                        vpcVar2.g0();
                    } else {
                        vpc vpcVar3 = this.F0;
                        if (vpcVar3 != null) {
                            vpcVar3.g0();
                        }
                    }
                    d(bb7Var);
                    this.h0 = false;
                    sv7.f(this.v0.K1).k(i2, Integer.valueOf(this.v0.f1()));
                    try {
                        gp.b(1);
                        if (!this.H1) {
                            gp.z(true);
                        }
                    } catch (Exception e) {
                        cg4.g(e, true);
                    }
                } catch (Exception e2) {
                    cg4.g(e2, true);
                }
            }
            if (!hoa.k(true)) {
                v0(this.s);
            }
            return true;
        }
        if (!bb7Var.P3() && bb7Var.k.media_unread) {
            mj7.s1(bb7Var.K1).z3(bb7Var);
        }
        boolean z8 = !this.C0;
        bb7 bb7Var2 = this.v0;
        if (bb7Var2 != null) {
            if ((bb7Var2.K3() && bb7.T4(bb7Var.k)) || bb7Var.i4() || bb7.N4(bb7Var.k)) {
                bb7 bb7Var3 = this.v0;
                if (bb7Var3 != null && bb7Var3.K3() && !this.S0.isEmpty()) {
                    this.J1 = new xu6(this.v0);
                }
                z7 = true;
                if (!this.C0) {
                    this.v0.J5();
                    sv7.f(this.v0.K1).k(i, Integer.valueOf(this.v0.f1()), 0);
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
        l(z8, false, false, false);
        this.o0 = null;
        this.p0 = 0L;
        this.C0 = false;
        this.u0 = 0.0f;
        String str2 = bb7Var.k.attachPath;
        if (str2 == null || str2.length() <= 0) {
            j = 0;
            z2 = false;
        } else {
            j = 0;
            file = new File(bb7Var.k.attachPath);
            z2 = file.exists();
        }
        file = null;
        if (file != null) {
            O = file;
        } else {
            xf4.H(bb7Var.K1);
            O = xf4.O(bb7Var.k, false, true);
        }
        if (hoa.w0) {
            if (bb7Var.K3() || bb7Var.i4()) {
                f = 0.0f;
            } else {
                f = 0.0f;
                if (bb7.N4(bb7Var.k)) {
                }
            }
            if (!bb7Var.U5() && !si3.B(bb7Var.A0())) {
                z3 = true;
                if (O == file && !(z2 = O.exists()) && !z3) {
                    xf4.H(bb7Var.K1).Z(bb7Var.F0(), bb7Var, 0, bb7Var.U5() ? 2 : 0);
                    this.B0 = true;
                    this.h0 = false;
                    this.E0 = null;
                    this.v0 = bb7Var;
                    if (b()) {
                        try {
                            a.b.startService(new Intent(a.b, (Class<?>) MusicPlayerService.class));
                        } catch (Throwable th) {
                            cg4.f(th);
                        }
                    } else {
                        a.b.stopService(new Intent(a.b, (Class<?>) MusicPlayerService.class));
                    }
                    sv7.f(this.v0.K1).k(i2, Integer.valueOf(this.v0.f1()));
                    return true;
                }
                z4 = z2;
                this.B0 = false;
                K3 = bb7Var.K3();
                int i3 = bb7Var.K1;
                if (K3) {
                    g(i3);
                } else {
                    f(i3);
                }
                gyVar = this.M0;
                if (gyVar != null) {
                    this.N0 = false;
                    gyVar.setDrawingReady(false);
                }
                J4 = bb7Var.J4();
                z5 = z;
                if (!bb7Var.i4() || J4) {
                    File file3 = file;
                    xf4.H(bb7Var.K1).e0(bb7Var.F0(), true);
                    this.G0 = false;
                    if (J4) {
                        str = "tg://";
                        file2 = O;
                    } else {
                        str = "tg://";
                        file2 = O;
                        if (bb7Var.k.peer_id.channel_id != j || bb7Var.b0 > 0.1f) {
                            z6 = false;
                            int[] iArr = (J4 || bb7Var.M0() > 30.0d) ? null : new int[]{1};
                            if (!z5) {
                                m();
                            }
                            vpc vpcVar4 = new vpc();
                            this.F0 = vpcVar4;
                            vpcVar4.r0(false);
                            int i5 = this.n0 + 1;
                            this.n0 = i5;
                            final File file4 = file2;
                            String str3 = str;
                            this.F0.K = new iu6(this, i5, bb7Var, iArr, z6);
                            this.Q0 = false;
                            if (this.I0 == null || !mj7.s1(bb7Var.K1).t2(bb7Var.A0(), bb7Var.r1)) {
                                r0(null);
                            } else {
                                TextureView textureView = this.H0;
                                if (textureView != null) {
                                    this.F0.z0(textureView);
                                }
                            }
                            if (z4) {
                                if (!bb7Var.z0 && file4 != file3) {
                                    final byte b2 = 0;
                                    bm.f3(new Runnable() { // from class: cu6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b3 = b2;
                                            File file5 = file4;
                                            bb7 bb7Var4 = bb7Var;
                                            switch (b3) {
                                                case 0:
                                                    ConcurrentHashMap concurrentHashMap = MediaController.K1;
                                                    sv7.f(bb7Var4.K1).k(sv7.a2, xf4.s(null, bb7Var4.F0()), file5);
                                                    break;
                                                default:
                                                    ConcurrentHashMap concurrentHashMap2 = MediaController.K1;
                                                    sv7.f(bb7Var4.K1).k(sv7.a2, xf4.s(null, bb7Var4.F0()), file5);
                                                    break;
                                            }
                                        }
                                    });
                                }
                                this.F0.i0(Uri.fromFile(file4), "other");
                            } else {
                                try {
                                    int G = xf4.H(bb7Var.K1).G(bb7Var);
                                    TLRPC.Document F0 = bb7Var.F0();
                                    StringBuilder sb = new StringBuilder("?account=");
                                    sb.append(bb7Var.K1);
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
                                    sb.append(URLEncoder.encode(xf4.C(F0), "UTF-8"));
                                    sb.append("&reference=");
                                    byte[] bArr2 = F0.file_reference;
                                    if (bArr2 == null) {
                                        bArr2 = new byte[0];
                                    }
                                    sb.append(Utilities.f(bArr2));
                                    this.F0.i0(Uri.parse(str3 + bb7Var.T0() + sb.toString()), "other");
                                } catch (Exception e3) {
                                    cg4.f(e3);
                                }
                            }
                            i4 = bb7Var.i4();
                            vpc vpcVar5 = this.F0;
                            if (i4) {
                                vpcVar5.w0(this.M ? 0 : 3);
                                if (Math.abs(this.q0 - 1.0f) > 0.001f) {
                                    this.F0.u0(Math.round(this.q0 * 10.0f) / 10.0f);
                                }
                                float f2 = bb7Var.c0;
                                if (f2 >= f) {
                                    this.u0 = f2;
                                    bb7Var.b0 = f2;
                                    bb7Var.c0 = -1.0f;
                                }
                            } else {
                                vpcVar5.w0(3);
                            }
                        }
                    }
                    z6 = true;
                    if (J4) {
                    }
                    if (!z5) {
                    }
                    vpc vpcVar42 = new vpc();
                    this.F0 = vpcVar42;
                    vpcVar42.r0(false);
                    int i52 = this.n0 + 1;
                    this.n0 = i52;
                    final File file42 = file2;
                    String str32 = str;
                    this.F0.K = new iu6(this, i52, bb7Var, iArr, z6);
                    this.Q0 = false;
                    if (this.I0 == null) {
                    }
                    r0(null);
                    if (z4) {
                    }
                    i4 = bb7Var.i4();
                    vpc vpcVar52 = this.F0;
                    if (i4) {
                    }
                } else {
                    n();
                    try {
                        vpc vpcVar6 = new vpc();
                        this.j0 = vpcVar6;
                        int i6 = this.n0 + 1;
                        this.n0 = i6;
                        vpcVar6.K = new hu6(this, i6, bb7Var, b);
                        vpcVar6.L = new wtf((byte) 21);
                        if (z4) {
                            if (!bb7Var.z0 && O != file) {
                                final byte b3 = 1;
                                bm.f3(new Runnable() { // from class: cu6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        File file5 = O;
                                        bb7 bb7Var4 = bb7Var;
                                        switch (b32) {
                                            case 0:
                                                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                                                sv7.f(bb7Var4.K1).k(sv7.a2, xf4.s(null, bb7Var4.F0()), file5);
                                                break;
                                            default:
                                                ConcurrentHashMap concurrentHashMap2 = MediaController.K1;
                                                sv7.f(bb7Var4.K1).k(sv7.a2, xf4.s(null, bb7Var4.F0()), file5);
                                                break;
                                        }
                                    }
                                });
                            }
                            this.j0.i0(Uri.fromFile(O), "other");
                            this.m0 = false;
                        } else {
                            int G2 = xf4.H(bb7Var.K1).G(bb7Var);
                            TLRPC.Document F02 = bb7Var.F0();
                            StringBuilder sb2 = new StringBuilder("?account=");
                            sb2.append(bb7Var.K1);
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
                            sb2.append(URLEncoder.encode(xf4.C(F02), "UTF-8"));
                            sb2.append("&reference=");
                            byte[] bArr3 = F02.file_reference;
                            if (bArr3 == null) {
                                bArr3 = new byte[0];
                            }
                            sb2.append(Utilities.f(bArr3));
                            this.j0.i0(Uri.parse("tg://" + bb7Var.T0() + sb2.toString()), "other");
                            this.m0 = true;
                        }
                        if (bb7Var.R4()) {
                            String T0 = bb7Var.T0();
                            if (T0 != null && bb7Var.M0() >= 300.0d) {
                                float f3 = a.b.getSharedPreferences("media_saved_pos", 0).getFloat(T0, -1.0f);
                                if (f3 > f && f3 < 0.99f) {
                                    this.u0 = f3;
                                    bb7Var.b0 = f3;
                                }
                                this.o0 = T0;
                            }
                            if (Math.abs(this.q0 - 1.0f) > 0.001f) {
                                this.j0.u0(Math.round(this.q0 * 10.0f) / 10.0f);
                            }
                            this.E0 = null;
                            if (!z5) {
                                m();
                            }
                        } else {
                            try {
                                this.E0 = o10.a(O);
                            } catch (Exception e4) {
                                cg4.f(e4);
                            }
                            String T02 = bb7Var.T0();
                            if (!TextUtils.isEmpty(T02) && bb7Var.M0() >= 600.0d) {
                                float f4 = a.b.getSharedPreferences("media_saved_pos", 0).getFloat(T02, -1.0f);
                                if (f4 > f && f4 < 0.999f) {
                                    this.u0 = f4;
                                    bb7Var.b0 = f4;
                                }
                                this.o0 = T02;
                                if (Math.abs(this.r0 - 1.0f) > 0.001f) {
                                    this.j0.u0(Math.round(this.r0 * 10.0f) / 10.0f);
                                }
                            }
                        }
                        float f5 = bb7Var.c0;
                        if (f5 >= f) {
                            this.u0 = f5;
                            bb7Var.b0 = f5;
                            bb7Var.c0 = -1.0f;
                        }
                        if (!bb7Var.K3() || bb7Var.F0() == null || si3.B(bb7Var.A0())) {
                            ru6 ru6Var2 = this.x0;
                            if (ru6Var2 != null) {
                                ru6Var2.a();
                                this.x0 = null;
                            }
                        } else {
                            ru6 ru6Var3 = this.x0;
                            if (ru6Var3 != null) {
                                if (ru6Var3.a != bb7Var.K1) {
                                    ru6Var3.a();
                                }
                                TLRPC.Document F03 = bb7Var.F0();
                                tL_inputDocument = new TLRPC.TL_inputDocument();
                                tL_inputDocument.id = F03.id;
                                tL_inputDocument.access_hash = F03.access_hash;
                                bArr = F03.file_reference;
                                tL_inputDocument.file_reference = bArr;
                                if (bArr == null) {
                                    tL_inputDocument.file_reference = new byte[0];
                                }
                                ru6 ru6Var4 = this.x0;
                                bm.r(ru6Var4.e);
                                if (tL_inputDocument.id == j) {
                                    tL_inputDocument = null;
                                }
                                ru6Var4.b = tL_inputDocument;
                                ru6Var4.c = -9223372036854775807L;
                                ru6Var4.d.clear();
                            }
                            this.x0 = new ru6(bb7Var.K1);
                            TLRPC.Document F032 = bb7Var.F0();
                            tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_inputDocument.id = F032.id;
                            tL_inputDocument.access_hash = F032.access_hash;
                            bArr = F032.file_reference;
                            tL_inputDocument.file_reference = bArr;
                            if (bArr == null) {
                            }
                            ru6 ru6Var42 = this.x0;
                            bm.r(ru6Var42.e);
                            if (tL_inputDocument.id == j) {
                            }
                            ru6Var42.b = tL_inputDocument;
                            ru6Var42.c = -9223372036854775807L;
                            ru6Var42.d.clear();
                        }
                        r94 r94Var = this.j0.d;
                        if (r94Var != null && (ru6Var = this.x0) != null) {
                            r94Var.y(new qu6(ru6Var, r94Var));
                        }
                        this.j0.w0(this.M ? 0 : 3);
                        this.j0.g0();
                        if (bb7Var.R4()) {
                            this.D1 = 1.0f;
                            l0();
                        } else {
                            ValueAnimator valueAnimator2 = this.E1;
                            if (valueAnimator2 != null) {
                                valueAnimator2.removeAllListeners();
                                this.E1.cancel();
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.D1, 1.0f);
                            this.E1 = ofFloat2;
                            ofFloat2.addUpdateListener(this.F1);
                            this.E1.setDuration(300L);
                            this.E1.start();
                        }
                    } catch (Exception e5) {
                        cg4.f(e5);
                        sv7 f6 = sv7.f(bb7Var.K1);
                        bb7 bb7Var4 = this.v0;
                        f6.k(i2, Integer.valueOf(bb7Var4 != null ? bb7Var4.f1() : 0));
                        if (this.j0 == null) {
                            return false;
                        }
                        ru6 ru6Var5 = this.x0;
                        if (ru6Var5 != null) {
                            ru6Var5.a();
                            r2 = 0;
                            this.x0 = null;
                        } else {
                            r2 = 0;
                        }
                        this.j0.l0();
                        this.j0 = r2;
                        eyb.M1(this.v0);
                        this.h0 = false;
                        this.v0 = r2;
                        this.B0 = false;
                        return false;
                    }
                }
                d(bb7Var);
                l0();
                this.h0 = false;
                this.v0 = bb7Var;
                if (!hoa.k(true)) {
                    v0(this.s);
                }
                if (!a.x && (wakeLock = this.d) != null && !wakeLock.isHeld() && !this.v0.R4()) {
                    this.v0.i4();
                }
                u0(this.v0);
                sv7.f(bb7Var.K1).k(sv7.j2, bb7Var, bb7Var2);
                vpcVar = this.F0;
                if (vpcVar == null) {
                    try {
                        if (this.v0.b0 != f) {
                            long U = vpcVar.U();
                            if (U == -9223372036854775807L) {
                                U = ((long) this.v0.M0()) * 1000;
                            }
                            bb7 bb7Var5 = this.v0;
                            int i7 = (int) (U * bb7Var5.b0);
                            int i8 = bb7Var5.d0;
                            if (i8 != 0) {
                                bb7Var5.d0 = 0;
                                i7 = i8;
                            }
                            this.F0.o0(i7);
                        }
                    } catch (Exception e6) {
                        bb7 bb7Var6 = this.v0;
                        bb7Var6.b0 = f;
                        bb7Var6.i0 = 0;
                        sv7.f(bb7Var.K1).k(i, Integer.valueOf(this.v0.f1()), 0);
                        cg4.f(e6);
                    }
                    this.F0.g0();
                } else {
                    vpc vpcVar7 = this.j0;
                    if (vpcVar7 != null) {
                        try {
                            if (this.v0.b0 != 0.0f) {
                                long U2 = vpcVar7.U();
                                if (U2 == -9223372036854775807L) {
                                    U2 = ((long) this.v0.M0()) * 1000;
                                }
                                long j2 = (int) (U2 * this.v0.b0);
                                this.j0.o0(j2);
                                if (!this.H1) {
                                    gp.x(j2);
                                }
                            }
                        } catch (Exception e7) {
                            this.v0.J5();
                            sv7.f(bb7Var.K1).k(i, Integer.valueOf(this.v0.f1()), 0);
                            cg4.f(e7);
                        }
                    }
                }
                if (b()) {
                    a.b.stopService(new Intent(a.b, (Class<?>) MusicPlayerService.class));
                } else {
                    try {
                        a.b.startService(new Intent(a.b, (Class<?>) MusicPlayerService.class));
                    } catch (Throwable th2) {
                        cg4.f(th2);
                    }
                }
                gp.b(1);
                if (!this.H1) {
                    if (vj2.s().x()) {
                        vj2.s().M(w());
                    }
                    gp.z(true);
                }
                return true;
            }
        } else {
            f = 0.0f;
        }
        z3 = false;
        if (O == file) {
        }
        z4 = z2;
        this.B0 = false;
        K3 = bb7Var.K3();
        int i32 = bb7Var.K1;
        if (K3) {
        }
        gyVar = this.M0;
        if (gyVar != null) {
        }
        J4 = bb7Var.J4();
        z5 = z;
        if (bb7Var.i4()) {
        }
        File file32 = file;
        xf4.H(bb7Var.K1).e0(bb7Var.F0(), true);
        this.G0 = false;
        if (J4) {
        }
        z6 = true;
        if (J4) {
        }
        if (!z5) {
        }
        vpc vpcVar422 = new vpc();
        this.F0 = vpcVar422;
        vpcVar422.r0(false);
        int i522 = this.n0 + 1;
        this.n0 = i522;
        final File file422 = file2;
        String str322 = str;
        this.F0.K = new iu6(this, i522, bb7Var, iArr, z6);
        this.Q0 = false;
        if (this.I0 == null) {
        }
        r0(null);
        if (z4) {
        }
        i4 = bb7Var.i4();
        vpc vpcVar522 = this.F0;
        if (i4) {
        }
        d(bb7Var);
        l0();
        this.h0 = false;
        this.v0 = bb7Var;
        if (!hoa.k(true)) {
        }
        if (!a.x) {
            this.v0.i4();
        }
        u0(this.v0);
        sv7.f(bb7Var.K1).k(sv7.j2, bb7Var, bb7Var2);
        vpcVar = this.F0;
        if (vpcVar == null) {
        }
        if (b()) {
        }
        gp.b(1);
        if (!this.H1) {
        }
        return true;
    }

    public final void R(int i) {
        int i2 = this.V0;
        if (i2 >= 0) {
            ArrayList arrayList = this.S0;
            if (i2 < arrayList.size()) {
                this.V0 = i;
                this.C0 = true;
                bb7 bb7Var = (bb7) arrayList.get(i);
                if (this.v0 != null && !K(bb7Var)) {
                    this.v0.J5();
                }
                Q(bb7Var);
            }
        }
    }

    public final void S(boolean z) {
        int i;
        ArrayList arrayList = hoa.J0 ? this.U0 : this.S0;
        if (z && (((i = hoa.O0) == 2 || (i == 1 && arrayList.size() == 1)) && !this.W0)) {
            l(false, false, false, false);
            int i2 = this.V0;
            if (i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            bb7 bb7Var = (bb7) arrayList.get(this.V0);
            bb7Var.b0 = 0.0f;
            bb7Var.i0 = 0;
            Q(bb7Var);
            return;
        }
        if (!C0(this.R0 != null ? !hoa.K0 : hoa.K0 ? 1 : -1, arrayList) || !z || hoa.O0 != 0 || this.W0) {
            int i3 = this.V0;
            if (i3 < 0 || i3 >= arrayList.size()) {
                return;
            }
            bb7 bb7Var2 = this.v0;
            if (bb7Var2 != null) {
                bb7Var2.J5();
            }
            this.C0 = true;
            Q((bb7) arrayList.get(this.V0));
            return;
        }
        if (this.j0 != null) {
            ru6 ru6Var = this.x0;
            if (ru6Var != null) {
                ru6Var.a();
                this.x0 = null;
            }
            try {
                this.j0.l0();
            } catch (Exception e) {
                cg4.g(e, true);
            }
            this.j0 = null;
            eyb.M1(this.v0);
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
                cg4.g(e2, true);
            }
            bm.r(this.d1);
            xf4.H(this.v0.K1).b0(this.v0.F0(), true, false);
        }
        y0();
        this.h0 = true;
        bb7 bb7Var3 = this.v0;
        bb7Var3.b0 = 0.0f;
        bb7Var3.i0 = 0;
        sv7.f(bb7Var3.K1).k(sv7.g2, Integer.valueOf(this.v0.f1()), 0);
        sv7.f(this.v0.K1).k(sv7.i2, Integer.valueOf(this.v0.f1()));
    }

    public final void T() {
        int i;
        ArrayList arrayList = hoa.J0 ? this.U0 : this.S0;
        if (arrayList.isEmpty() || (i = this.V0) < 0 || i >= arrayList.size()) {
            return;
        }
        bb7 bb7Var = (bb7) arrayList.get(this.V0);
        if (bb7Var.i0 > 10) {
            f0(bb7Var, 0.0f);
            return;
        }
        C0(this.R0 != null ? !hoa.K0 : hoa.K0 ? -1 : 1, arrayList);
        if (this.V0 < arrayList.size()) {
            this.C0 = true;
            Q((bb7) arrayList.get(this.V0));
        }
    }

    public final void U(boolean z) {
        if (D()) {
            B0(false);
            return;
        }
        if (!z) {
            if (this.e1 == null || D()) {
                A0(2, 0, false, false);
                return;
            }
            return;
        }
        int currentAccount = this.s.getCurrentAccount();
        long a = this.s.a();
        gw1 gw1Var = this.s;
        bb7 bb7Var = gw1Var.m4;
        int classGuid = gw1Var.getClassGuid();
        gw1 gw1Var2 = this.s;
        bea W6 = gw1Var2 != null ? gw1Var2.W6() : null;
        gw1 gw1Var3 = this.s;
        long i7 = gw1Var3 != null ? gw1Var3.i7() : 0L;
        gw1 gw1Var4 = this.s;
        w0(currentAccount, a, null, bb7Var, null, classGuid, false, W6, i7, gw1Var4 != null ? gw1Var4.y5 : null);
    }

    public final boolean V() {
        t30 t30Var = this.B1;
        if (t30Var != null) {
            File file = (File) t30Var.b;
            Set set = c80.a;
            String absolutePath = file.getAbsolutePath();
            if (absolutePath != null) {
                c80.a.remove(absolutePath);
            }
            file.delete();
            X();
            return true;
        }
        b40 b40Var = this.w1;
        if (b40Var == null || !b40Var.b()) {
            return false;
        }
        this.w1 = null;
        if (!b40Var.a()) {
            b40Var.b.q();
            b40Var.i = true;
        }
        X();
        return true;
    }

    public final void W(boolean z) {
        boolean z2 = this.W;
        i10 i10Var = this.a;
        if (!z) {
            if (z2) {
                qx7.p0.abandonAudioFocus(i10Var);
                this.W = false;
                return;
            }
            return;
        }
        if (!z2 && hoa.A0 && qx7.p0.requestAudioFocus(i10Var, 3, 2) == 1) {
            this.W = true;
        }
    }

    public final void X() {
        this.e1 = null;
        this.h1 = null;
        this.y1 = false;
        this.z1 = false;
        this.A1 = false;
        this.B1 = null;
        this.C1 = null;
        this.s1 = (byte) 0;
    }

    public final boolean Y() {
        int i;
        bb7 bb7Var;
        xu6 xu6Var = this.J1;
        if (xu6Var != null) {
            bb7 bb7Var2 = xu6Var.a;
            this.J1 = null;
            ArrayList arrayList = hoa.J0 ? this.U0 : this.S0;
            if (arrayList != null && (i = this.V0) >= 0 && i < arrayList.size() && (bb7Var = (bb7) arrayList.get(this.V0)) != null && bb7.B0(bb7Var.k) == bb7.B0(bb7Var2.k) && bb7Var.f1() == bb7Var2.f1()) {
                this.C0 = false;
                float f = xu6Var.b;
                bb7Var.c0 = f;
                bb7Var.b0 = f;
                bb7Var.d0 = xu6Var.c;
                bb7Var.i0 = xu6Var.d;
                Q(bb7Var);
                P(bb7Var, false);
                return true;
            }
        }
        return false;
    }

    public final void Z() {
        bb7 bb7Var;
        vpc vpcVar = this.j0;
        if (vpcVar == null || (bb7Var = this.v0) == null || this.h0) {
            return;
        }
        if (vpcVar.d == null || vpcVar.M != 2) {
            vpcVar.g0();
        } else {
            l(false, false, false, false);
            Q(bb7Var);
        }
    }

    public final void a() {
        bb7 bb7Var;
        ArrayList arrayList = this.S0;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        ArrayList arrayList3 = this.U0;
        arrayList3.clear();
        int i = this.V0;
        if (i < 0 || i >= arrayList.size()) {
            bb7Var = null;
        } else {
            bb7Var = (bb7) arrayList.get(this.V0);
            arrayList2.remove(this.V0);
        }
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            int nextInt = Utilities.b.nextInt(arrayList2.size());
            arrayList3.add((bb7) arrayList2.get(nextInt));
            arrayList2.remove(nextInt);
        }
        if (bb7Var != null) {
            arrayList3.add(bb7Var);
            this.V0 = arrayList3.size() - 1;
        }
    }

    public final boolean b() {
        bb7 bb7Var = this.v0;
        if (bb7Var != null) {
            return ((!bb7Var.K3() && !bb7.T4(this.v0.k) && !this.v0.i4()) || this.v0.U4() || this.v0.h4()) ? false : true;
        }
        return false;
    }

    public final void c(bb7 bb7Var) {
        if (bb7Var == null || this.c0.isEmpty()) {
            return;
        }
        for (int i = 0; i < this.c0.size(); i++) {
            zu6 zu6Var = (zu6) this.c0.get(i);
            bb7 bb7Var2 = zu6Var.a;
            if (bb7Var2.T(bb7Var) && bb7Var2.K1 == bb7Var.K1) {
                if (i == 0) {
                    synchronized (this.b) {
                        zu6Var.b.V = true;
                    }
                    return;
                } else {
                    this.a0.remove((zu6) this.c0.remove(i));
                    e(true);
                    return;
                }
            }
        }
    }

    public final void d(bb7 bb7Var) {
        int requestAudioFocus;
        byte b = (bb7.T4(bb7Var.k) || bb7Var.i4()) ? this.M ? (byte) 3 : (byte) 2 : (byte) 1;
        if (this.V != b) {
            this.V = b;
            if (b == 3) {
                requestAudioFocus = qx7.p0.requestAudioFocus(this, 0, 1);
            } else {
                requestAudioFocus = qx7.p0.requestAudioFocus(this, 3, (b != 2 || hoa.B0) ? 1 : 3);
            }
            if (requestAudioFocus == 1) {
                this.Y = (byte) 2;
            }
        }
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        hj7 hj7Var;
        bb7 bb7Var;
        ArrayList arrayList;
        int indexOf;
        int i3 = 0;
        if (i == sv7.a2 || i == sv7.T1) {
            String str = (String) objArr[0];
            bb7 bb7Var2 = this.v0;
            if (bb7Var2 != null && bb7Var2.K1 == i2 && xf4.s(null, bb7Var2.F0()).equals(str)) {
                if (this.B0) {
                    this.C0 = true;
                    Q(this.v0);
                    return;
                } else {
                    if (this.E0 == null) {
                        try {
                            xf4.H(glc.t0);
                            this.E0 = o10.a(xf4.O(this.v0.k, false, true));
                            return;
                        } catch (Exception e) {
                            cg4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
            }
            return;
        }
        if (i == sv7.v) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            long longValue = ((Long) objArr[1]).longValue();
            ArrayList arrayList2 = (ArrayList) objArr[0];
            bb7 bb7Var3 = this.v0;
            if (bb7Var3 != null && longValue == bb7Var3.k.peer_id.channel_id && arrayList2.contains(Integer.valueOf(bb7Var3.f1()))) {
                l(true, true, false, false);
            }
            ArrayList arrayList3 = this.f0;
            if (arrayList3 == null || arrayList3.isEmpty() || longValue != ((bb7) this.f0.get(0)).k.peer_id.channel_id) {
                return;
            }
            while (i3 < arrayList2.size()) {
                Integer num = (Integer) arrayList2.get(i3);
                bb7 bb7Var4 = (bb7) this.g0.get(num.intValue());
                this.g0.remove(num.intValue());
                if (bb7Var4 != null) {
                    this.f0.remove(bb7Var4);
                }
                i3++;
            }
            return;
        }
        if (i == sv7.g0) {
            long longValue2 = ((Long) objArr[0]).longValue();
            bb7 bb7Var5 = this.v0;
            if (bb7Var5 == null || bb7.B0(bb7Var5.k) != longValue2) {
                return;
            }
            l(false, true, false, false);
            return;
        }
        int i4 = sv7.M0;
        int[] iArr = this.c1;
        HashMap hashMap = this.T0;
        ArrayList arrayList4 = this.S0;
        if (i == i4) {
            long longValue3 = ((Long) objArr[0]).longValue();
            long longValue4 = ((Long) objArr[3]).longValue();
            bb7 bb7Var6 = this.v0;
            if (bb7Var6 != null && bb7Var6.K3() && bb7.B0(this.v0.k) == longValue3 && this.b1 == longValue4 && !this.v0.r1) {
                ArrayList arrayList5 = (ArrayList) objArr[1];
                ArrayList arrayList6 = (ArrayList) objArr[2];
                arrayList4.addAll(0, arrayList5);
                arrayList4.addAll(arrayList6);
                int size = arrayList4.size();
                for (int i5 = 0; i5 < size; i5++) {
                    bb7 bb7Var7 = (bb7) arrayList4.get(i5);
                    hashMap.put(Integer.valueOf(bb7Var7.f1()), bb7Var7);
                    iArr[0] = Math.min(iArr[0], bb7Var7.f1());
                }
                s0();
                if (hoa.J0) {
                    a();
                } else {
                    bb7 bb7Var8 = this.v0;
                    if (bb7Var8 != null && (indexOf = arrayList4.indexOf(bb7Var8)) >= 0) {
                        this.V0 = indexOf;
                    }
                }
                this.a1 = ConnectionsManager.generateClassGuid();
                return;
            }
            return;
        }
        int i6 = sv7.X;
        int i7 = sv7.N0;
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
                bb7 bb7Var9 = (bb7) arrayList7.get(i9);
                if (!bb7Var9.U4() && !hashMap.containsKey(Integer.valueOf(bb7Var9.f1()))) {
                    i8++;
                    arrayList4.add(0, bb7Var9);
                    hashMap.put(Integer.valueOf(bb7Var9.f1()), bb7Var9);
                    iArr[c] = Math.min(iArr[c], bb7Var9.f1());
                }
            }
            s0();
            int indexOf2 = arrayList4.indexOf(this.v0);
            if (indexOf2 >= 0) {
                this.V0 = indexOf2;
            }
            this.Y0 = false;
            if (hoa.J0) {
                a();
            }
            if (i8 != 0) {
                sv7.f(this.v0.K1).k(i7, Integer.valueOf(i8));
                return;
            }
            return;
        }
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue() || (arrayList = this.f0) == null || arrayList.isEmpty() || ((Long) objArr[0]).longValue() != bb7.B0(((bb7) this.f0.get(0)).k)) {
                return;
            }
            ArrayList arrayList8 = (ArrayList) objArr[1];
            while (i3 < arrayList8.size()) {
                bb7 bb7Var10 = (bb7) arrayList8.get(i3);
                if ((bb7.T4(bb7Var10.k) || bb7Var10.i4()) && !bb7Var10.U4() && !bb7Var10.h4() && (!this.e0 || (bb7Var10.k.media_unread && !bb7Var10.P3()))) {
                    this.f0.add(bb7Var10);
                    this.g0.put(bb7Var10.f1(), bb7Var10);
                }
                i3++;
            }
            return;
        }
        if (i == sv7.M4) {
            vpc vpcVar = (vpc) objArr[0];
            if (this.F0 == vpcVar || this.j0 == vpcVar) {
                return;
            }
            bb7 bb7Var11 = this.v0;
            if (bb7Var11 != null && H(bb7Var11) && !G() && (bb7Var11.K3() || bb7.T4(bb7Var11.k))) {
                this.i0 = true;
            }
            P(bb7Var11, true);
            return;
        }
        if (i == sv7.X3 && (hj7Var = this.R0) != null && objArr[0] == hj7Var) {
            int size2 = hj7Var.c.size() - arrayList4.size();
            arrayList4.clear();
            arrayList4.addAll(this.R0.c);
            s0();
            if (hoa.J0) {
                a();
            } else {
                bb7 bb7Var12 = this.v0;
                if (bb7Var12 != null) {
                    int indexOf3 = arrayList4.indexOf(bb7Var12);
                    if (indexOf3 >= 0) {
                        this.V0 = indexOf3;
                    } else {
                        int i10 = this.V0;
                        if (i10 < 0 || i10 >= arrayList4.size()) {
                            this.V0 = 0;
                        }
                        if (arrayList4.size() == 0) {
                            j();
                        } else {
                            Q((bb7) arrayList4.get(0));
                        }
                    }
                }
            }
            if (size2 == 0 || (bb7Var = this.v0) == null) {
                return;
            }
            sv7.f(bb7Var.K1).k(i7, Integer.valueOf(size2));
        }
    }

    public final void e(boolean z) {
        zu6 zu6Var;
        if (this.a0.isEmpty()) {
            zu6Var = null;
            this.b0 = null;
        } else {
            zu6Var = (zu6) this.a0.get(0);
            this.b0 = zu6Var;
        }
        if (zu6Var != null || z) {
            if (VideoEncodingService.e == null) {
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) VideoEncodingService.class));
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            }
            if (z) {
                zu6 zu6Var2 = y().b0;
                VideoEncodingService videoEncodingService = VideoEncodingService.e;
                if (videoEncodingService.b != zu6Var2) {
                    if (zu6Var2 != null) {
                        videoEncodingService.a(zu6Var2);
                    } else {
                        videoEncodingService.stopSelf();
                    }
                }
            }
        }
    }

    public final boolean e0(bb7 bb7Var, boolean z, boolean z2, boolean z3) {
        zoc zocVar = bb7Var != null ? bb7Var.r0 : null;
        if (bb7Var != null && zocVar != null) {
            ArrayList arrayList = this.c0;
            if (z) {
                if (arrayList.isEmpty()) {
                    new File(bb7Var.k.attachPath).delete();
                }
            }
            zu6 zu6Var = new zu6();
            zu6Var.a = bb7Var;
            zu6Var.c = bb7Var.K1;
            zu6Var.b = zocVar;
            zu6Var.d = z3;
            arrayList.add(zu6Var);
            if (z2) {
                this.a0.add(zu6Var);
                e(false);
            }
            if (arrayList.size() == 1) {
                x0();
            }
            return true;
        }
        return false;
    }

    public final void f(int i) {
        int i2;
        File O;
        lt3 q = lt3.q(i);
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
        ArrayList arrayList = hoa.J0 ? this.U0 : this.S0;
        if (arrayList == null || arrayList.size() < 2) {
            return;
        }
        boolean z = this.R0 != null ? !hoa.K0 : hoa.K0;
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
        bb7 bb7Var = (bb7) arrayList.get(i2);
        File file = null;
        if (!TextUtils.isEmpty(bb7Var.k.attachPath)) {
            File file2 = new File(bb7Var.k.attachPath);
            if (file2.exists()) {
                file = file2;
            }
        }
        if (file != null) {
            O = file;
        } else {
            xf4.H(i);
            O = xf4.O(bb7Var.k, false, true);
        }
        O.exists();
        if (O == file || O.exists() || !bb7Var.K3()) {
            return;
        }
        xf4.H(i).Z(bb7Var.F0(), bb7Var, 0, bb7.V5(bb7Var.k) ? 2 : 0);
    }

    public final void f0(bb7 bb7Var, float f) {
        bb7 bb7Var2 = this.v0;
        if ((this.j0 == null && this.F0 == null) || bb7Var == null || bb7Var2 == null || !K(bb7Var)) {
            return;
        }
        try {
            vpc vpcVar = this.j0;
            if (vpcVar != null) {
                long U = vpcVar.U();
                if (U == -9223372036854775807L) {
                    this.u0 = f;
                } else {
                    bb7Var2.b0 = f;
                    long j = (int) (U * f);
                    this.j0.p0(j, false);
                    bb7Var2.e0 = j;
                    if (!this.H1) {
                        gp.x(j);
                    }
                }
            } else {
                vpc vpcVar2 = this.F0;
                if (vpcVar2 != null) {
                    vpcVar2.o0((long) (vpcVar2.U() * f));
                    if (!this.H1) {
                        gp.x((long) (this.F0.U() * f));
                    }
                }
            }
            sv7.f(bb7Var.K1).k(sv7.k2, Integer.valueOf(bb7Var2.f1()), Float.valueOf(f));
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void g(int i) {
        File O;
        ArrayList arrayList = this.f0;
        if (arrayList != null) {
            if (arrayList.size() >= 2) {
                bb7 bb7Var = (bb7) this.f0.get(1);
                String str = bb7Var.k.attachPath;
                File file = null;
                if (str != null && str.length() > 0) {
                    File file2 = new File(bb7Var.k.attachPath);
                    if (file2.exists()) {
                        file = file2;
                    }
                }
                if (file != null) {
                    O = file;
                } else {
                    xf4.H(i);
                    O = xf4.O(bb7Var.k, false, true);
                }
                O.exists();
                if (O == file || O.exists()) {
                    return;
                }
                xf4.H(i).Z(bb7Var.F0(), bb7Var, 0, bb7.V5(bb7Var.k) ? 2 : 0);
            }
        }
    }

    public final void g0(bb7 bb7Var, long j) {
        long j2;
        bb7 bb7Var2 = this.v0;
        if ((this.j0 == null && this.F0 == null) || bb7Var == null) {
            return;
        }
        int i = bb7Var.K1;
        if (bb7Var2 == null || !K(bb7Var)) {
            return;
        }
        try {
            vpc vpcVar = this.j0;
            if (vpcVar != null) {
                j2 = vpcVar.U();
                if (j2 != -9223372036854775807L) {
                    bb7Var2.b0 = Utilities.l(j / j2);
                }
                this.j0.p0(j, false);
                bb7Var2.e0 = j;
                bb7Var2.i0 = (int) (j / 1000);
                if (!this.H1) {
                    gp.x(j);
                }
            } else {
                vpc vpcVar2 = this.F0;
                if (vpcVar2 != null) {
                    j2 = vpcVar2.U();
                    this.F0.o0(j);
                    if (!this.H1) {
                        gp.x(j);
                    }
                } else {
                    j2 = 1;
                }
            }
            if (j2 != 0) {
                sv7.f(i).k(sv7.k2, Integer.valueOf(bb7Var2.f1()), Float.valueOf(Utilities.l(j / j2)));
                if (this.h0) {
                    sv7.f(i).k(sv7.g2, Integer.valueOf(bb7Var2.f1()), Float.valueOf(bb7Var2.b0));
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void h() {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            if (Math.abs(currentTimeMillis - M1) >= 5000) {
                AudioManager audioManager = (AudioManager) a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                int i = this.M ? 0 : 3;
                int streamVolume = audioManager.getStreamVolume(i);
                if (streamVolume == 0) {
                    audioManager.adjustStreamVolume(i, streamVolume, 1);
                    M1 = currentTimeMillis;
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void i(boolean z) {
        File file;
        if (!this.y1) {
            this.y0 = false;
            this.r = false;
            this.P = false;
            return;
        }
        if (this.x1 != null) {
            bm.r(this.x1);
            this.x1 = null;
        }
        boolean a = (z || this.w1 == null) ? false : this.w1.a();
        if (!a && this.w1 != null) {
            b40 b40Var = this.w1;
            b40Var.h = false;
            b40Var.b.b();
        }
        if (a && (file = this.h1) != null) {
            Set set = c80.a;
            String absolutePath = file.getAbsolutePath();
            if (absolutePath != null) {
                c80.a.remove(absolutePath);
            }
        }
        t(!z);
    }

    public final void i0(boolean z) {
        if (this.M0 == null || this.F0 == null) {
            return;
        }
        hx9 hx9Var = this.I0;
        if (!z) {
            if (hx9Var == null) {
                r0(v());
            }
            if (this.I0 == null || this.M0.getParent() == null) {
                return;
            }
            E();
            this.O0.removeView(this.M0);
            return;
        }
        Bitmap d = hx9Var != null ? hx9Var.a.d() : null;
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
                this.M0.addView(this.J0, j3f.c(-1.0f, -1));
            }
            n();
        }
    }

    public final void j() {
        l(true, true, false, false);
        this.E0 = null;
        this.C0 = false;
        for (int i = 0; i < 4; i++) {
            lt3 q = lt3.q(i);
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
        this.J1 = null;
        this.f0 = null;
        this.g0 = null;
        m();
    }

    public final void j0(int i) {
        boolean z = hoa.J0;
        if (i == 2) {
            hoa.J0 = true;
            hoa.K0 = false;
        } else if (i == 1) {
            hoa.K0 = true;
            hoa.J0 = false;
        } else {
            hoa.K0 = false;
            hoa.J0 = false;
        }
        MediaController y = y();
        bb7 bb7Var = y.v0;
        if (bb7Var != null && bb7Var.K3()) {
            y.f(y.v0.K1);
        }
        SharedPreferences.Editor edit = mj7.e1().edit();
        edit.putBoolean("shuffleMusic", hoa.J0);
        edit.putBoolean("playOrderReversed", hoa.K0);
        edit.apply();
        boolean z2 = hoa.J0;
        if (z != z2) {
            if (z2) {
                a();
                return;
            }
            bb7 bb7Var2 = this.v0;
            if (bb7Var2 != null) {
                int indexOf = this.S0.indexOf(bb7Var2);
                this.V0 = indexOf;
                if (indexOf == -1) {
                    m();
                    l(true, true, false, false);
                }
            }
        }
    }

    public final void k(boolean z, boolean z2) {
        l(z, z2, false, false);
    }

    public final void k0(boolean z, float f) {
        float f2;
        String str;
        if (z) {
            if (this.r0 >= 6.0f && f == 1.0f && this.v0 != null) {
                this.j0.f0();
                bb7 bb7Var = this.v0;
                bm.g3(new cu(this, bb7Var, bb7Var.b0, (byte) 1), 50L);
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
        vpc vpcVar = this.j0;
        if (vpcVar != null) {
            vpcVar.u0(Math.round(f * 10.0f) / 10.0f);
        } else {
            vpc vpcVar2 = this.F0;
            if (vpcVar2 != null) {
                vpcVar2.u0(Math.round(f * 10.0f) / 10.0f);
            }
        }
        SharedPreferences.Editor putFloat = mj7.e1().edit().putFloat(z ? "musicPlaybackSpeed" : "playbackSpeed", f);
        if (z) {
            f2 = this.t0;
            str = "fastMusicPlaybackSpeed";
        } else {
            f2 = this.s0;
            str = "fastPlaybackSpeed";
        }
        putFloat.putFloat(str, f2).commit();
        sv7.e().k(sv7.O4, new Object[0]);
        if (this.H1) {
            return;
        }
        gp.B(f);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0242  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        bb7 bb7Var;
        int i = sv7.l2;
        if (z2 && Y()) {
            return;
        }
        boolean z6 = false;
        if (this.j0 != null) {
            ru6 ru6Var = this.x0;
            if (ru6Var != null) {
                ru6Var.a();
                this.x0 = null;
            }
            ValueAnimator valueAnimator = this.E1;
            if (valueAnimator != null) {
                valueAnimator.removeAllUpdateListeners();
                this.E1.cancel();
            }
            if (gp.w() || !this.j0.c0() || (bb7Var = this.v0) == null || bb7.T4(bb7Var.k)) {
                try {
                    this.j0.l0();
                } catch (Exception e) {
                    cg4.g(e, true);
                }
            } else {
                vpc vpcVar = this.j0;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.D1, 0.0f);
                ofFloat.addUpdateListener(new fl(this, vpcVar, (byte) 20));
                ofFloat.addListener(new qx4((Object) vpcVar, (byte) 24));
                ofFloat.setDuration(300L);
                ofFloat.start();
            }
            this.j0 = null;
            eyb.M1(this.v0);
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
                bb7 bb7Var2 = this.v0;
                this.w0 = bb7Var2;
                sv7.f(bb7Var2.K1).k(i, this.v0, Boolean.TRUE);
            } else {
                long S = this.F0.S();
                bb7 bb7Var3 = this.v0;
                if (bb7Var3 != null && bb7.N4(bb7Var3.k) && S > 0) {
                    bb7 bb7Var4 = this.v0;
                    bb7Var4.d0 = (int) S;
                    sv7.f(bb7Var4.K1).k(i, this.v0, Boolean.FALSE);
                }
                this.F0.l0();
                this.F0 = null;
            }
            try {
                this.K0.getWindow().clearFlags(128);
            } catch (Exception e2) {
                cg4.g(e2, true);
            }
            if (this.v0 != null && !z4) {
                bm.r(this.d1);
                xf4.H(this.v0.K1).b0(this.v0.F0(), true, false);
            }
        }
        y0();
        this.h0 = false;
        bb7 bb7Var5 = this.v0;
        if (bb7Var5 != null) {
            if (this.B0) {
                xf4.H(bb7Var5.K1).g(this.v0.F0());
            }
            bb7 bb7Var6 = this.v0;
            if (z) {
                bb7Var6.J5();
                sv7.f(bb7Var6.K1).k(sv7.g2, Integer.valueOf(this.v0.f1()), 0);
            }
            this.v0 = null;
            this.B0 = false;
            if (z) {
                qx7.p0.abandonAudioFocus(this);
                this.V = (byte) 0;
                ArrayList arrayList = this.f0;
                int i2 = -1;
                if (arrayList != null) {
                    if (!z3 || (i2 = arrayList.indexOf(bb7Var6)) < 0) {
                        this.f0 = null;
                        this.g0 = null;
                    } else {
                        this.f0.remove(i2);
                        this.g0.remove(bb7Var6.f1());
                        if (this.f0.isEmpty()) {
                            this.f0 = null;
                            this.g0 = null;
                        }
                    }
                }
                ArrayList arrayList2 = this.f0;
                if (arrayList2 == null || i2 >= arrayList2.size()) {
                    if ((bb7.T4(bb7Var6.k) || bb7Var6.i4()) && bb7Var6.f1() != 0 && this.M && this.s != null && this.O && hoa.k(true)) {
                        this.r = true;
                        int currentAccount = this.s.getCurrentAccount();
                        long a = this.s.a();
                        gw1 gw1Var = this.s;
                        qd7 qd7Var = null;
                        bb7 bb7Var7 = gw1Var.m4;
                        int classGuid = gw1Var.getClassGuid();
                        gw1 gw1Var2 = this.s;
                        bea W6 = gw1Var2 != null ? gw1Var2.W6() : null;
                        gw1 gw1Var3 = this.s;
                        long i7 = gw1Var3 != null ? gw1Var3.i7() : 0L;
                        gw1 gw1Var4 = this.s;
                        if (gw1Var4 != null) {
                            qd7Var = gw1Var4.y5;
                        }
                        w0(currentAccount, a, null, bb7Var7, null, classGuid, false, W6, i7, qd7Var);
                        this.P = true;
                    }
                    z5 = false;
                    sv7.f(bb7Var6.K1).k(sv7.h2, Integer.valueOf(bb7Var6.f1()), Boolean.valueOf(z2));
                    n();
                } else {
                    bb7 bb7Var8 = (bb7) this.f0.get(i2);
                    Q(bb7Var8);
                    if (!bb7Var8.i4()) {
                        n();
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
        if (!z6 && z3 && !hoa.k(true)) {
            gw1 gw1Var5 = this.s;
            z0(gw1Var5, z5, z5);
            this.s = gw1Var5;
        }
        if (!z2 || gp.f() == null) {
            return;
        }
        try {
            we1 c = we1.c(gp.f());
            if (c != null) {
                c.b().b(true);
            }
        } catch (Exception e3) {
            cg4.g(e3, true);
        }
    }

    public final void l0() {
        try {
            float f = this.Y != 1 ? 1.0f : 0.2f;
            vpc vpcVar = this.j0;
            if (vpcVar != null) {
                vpcVar.A0(gp.w() ? 0.0f : f * this.D1);
                return;
            }
            vpc vpcVar2 = this.F0;
            if (vpcVar2 != null) {
                if (gp.w()) {
                    f = 0.0f;
                }
                vpcVar2.A0(f);
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void m() {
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
        this.J1 = null;
    }

    public final boolean m0(ArrayList arrayList, bb7 bb7Var, long j, boolean z, vu6 vu6Var, long j2) {
        HashMap hashMap;
        bb7 bb7Var2 = this.v0;
        ArrayList arrayList2 = this.S0;
        if (bb7Var2 == bb7Var) {
            int indexOf = arrayList2.indexOf(bb7Var);
            if (indexOf >= 0) {
                this.V0 = indexOf;
            }
            return Q(bb7Var);
        }
        this.W0 = !z;
        this.Z0 = j;
        this.C0 = !arrayList2.isEmpty();
        m();
        this.D0 = vu6Var;
        this.b1 = j2;
        boolean z2 = false;
        if (!arrayList.isEmpty() && si3.B(bb7.B0(((bb7) arrayList.get(0)).k))) {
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
            bb7 bb7Var3 = (bb7) arrayList.get(size);
            if (bb7Var3.K3()) {
                int f1 = bb7Var3.f1();
                if (f1 > 0 || z2) {
                    i = Math.min(i, f1);
                    i2 = Math.max(i2, f1);
                }
                arrayList2.add(bb7Var3);
                hashMap.put(Integer.valueOf(f1), bb7Var3);
            }
            size--;
        }
        s0();
        int indexOf2 = arrayList2.indexOf(bb7Var);
        this.V0 = indexOf2;
        if (indexOf2 == -1) {
            m();
            this.V0 = arrayList2.size();
            arrayList2.add(bb7Var);
            hashMap.put(Integer.valueOf(bb7Var.f1()), bb7Var);
        }
        if (bb7Var.K3() && !bb7Var.r1) {
            if (hoa.J0) {
                a();
            }
            if (z) {
                if (this.D0 == null) {
                    final qy6 d0 = qy6.d0(bb7Var.K1);
                    final long B0 = bb7.B0(bb7Var.k);
                    final long j3 = this.b1;
                    final long j4 = i;
                    final long j5 = i2;
                    d0.getMessagesStorage().a.b(new Runnable() { // from class: wx6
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
                            wx6 wx6Var = this;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = new ArrayList();
                            int i3 = 0;
                            while (true) {
                                qy6 qy6Var = qy6.this;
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
                                        SQLiteDatabase sQLiteDatabase = qy6Var.getMessagesStorage().b;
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
                                        cg4.g(e, true);
                                        bm.f3(new yz4(qy6Var, j7, arrayList3, arrayList5, j6));
                                    }
                                } else {
                                    arrayList3 = arrayList4;
                                    if (i4 == 0) {
                                        if (si3.B(j7)) {
                                            SQLiteDatabase sQLiteDatabase2 = qy6Var.getMessagesStorage().b;
                                            Locale locale2 = Locale.US;
                                            sQLiteCursor2 = sQLiteDatabase2.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j7 + " AND +mid > " + j8 + " AND type = 4 ORDER BY date DESC, mid DESC LIMIT 1000", new Object[0]);
                                        } else {
                                            SQLiteDatabase sQLiteDatabase3 = qy6Var.getMessagesStorage().b;
                                            Locale locale3 = Locale.US;
                                            sQLiteCursor2 = sQLiteDatabase3.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j7 + " AND +mid < " + j8 + " AND type = 4 ORDER BY date DESC, mid DESC LIMIT 1000", new Object[0]);
                                        }
                                    } else if (si3.B(j7)) {
                                        SQLiteDatabase sQLiteDatabase4 = qy6Var.getMessagesStorage().b;
                                        Locale locale4 = Locale.US;
                                        r1 = 0;
                                        sQLiteCursor = sQLiteDatabase4.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j7 + " AND +mid < " + j9 + " AND type = 4 ORDER BY date DESC, mid DESC LIMIT 1000", new Object[0]);
                                        while (sQLiteCursor.next()) {
                                            try {
                                                NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(r1);
                                                if (byteBufferValue != 0) {
                                                    TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r1), r1);
                                                    TLdeserialize.readAttachPath(byteBufferValue, qy6Var.getUserConfig().n);
                                                    byteBufferValue.reuse();
                                                    if (bb7.M3(TLdeserialize)) {
                                                        TLdeserialize.id = sQLiteCursor.intValue(1);
                                                        TLdeserialize.dialog_id = j7;
                                                        z3 = false;
                                                        arrayList6.add(0, new bb7(qy6Var.currentAccount, TLdeserialize, false, true));
                                                    } else {
                                                        z3 = false;
                                                    }
                                                } else {
                                                    z3 = r1;
                                                }
                                                r1 = z3;
                                            } catch (Exception e2) {
                                                e = e2;
                                                cg4.g(e, true);
                                                bm.f3(new yz4(qy6Var, j7, arrayList3, arrayList5, j6));
                                            }
                                        }
                                        sQLiteCursor.dispose();
                                        i3 = i4 + 1;
                                        wx6Var = this;
                                        arrayList4 = arrayList3;
                                    } else {
                                        SQLiteDatabase sQLiteDatabase5 = qy6Var.getMessagesStorage().b;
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
                                wx6Var = this;
                                arrayList4 = arrayList3;
                                bm.f3(new yz4(qy6Var, j7, arrayList3, arrayList5, j6));
                            }
                            arrayList3 = arrayList4;
                            bm.f3(new yz4(qy6Var, j7, arrayList3, arrayList5, j6));
                        }
                    });
                } else {
                    this.a1 = ConnectionsManager.generateClassGuid();
                }
            }
        }
        return Q(bb7Var);
    }

    public final void n() {
        hx9 hx9Var = this.I0;
        if (hx9Var != null) {
            this.I0 = null;
            hx9Var.a();
        }
    }

    public final void n0(boolean z) {
        up4 up4Var;
        hx9 hx9Var = this.I0;
        if (hx9Var == null || (up4Var = hx9Var.a.e) == null || up4Var.P == z || up4Var.j == null) {
            return;
        }
        up4Var.P = z;
        if (z) {
            up4Var.d();
        }
        AnimatorSet animatorSet = up4Var.Q;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        up4Var.Q = animatorSet2;
        animatorSet2.setDuration(150L);
        up4Var.Q.setInterpolator(f73.f);
        up4Var.Q.playTogether(ObjectAnimator.ofFloat(up4Var.j, (Property<tp4, Float>) View.ALPHA, z ? 0.0f : 1.0f), ObjectAnimator.ofFloat(up4Var.j, (Property<tp4, Float>) View.SCALE_X, z ? 0.8f : 1.0f), ObjectAnimator.ofFloat(up4Var.j, (Property<tp4, Float>) View.SCALE_Y, z ? 0.8f : 1.0f));
        up4Var.Q.start();
    }

    public final void o(t30 t30Var) {
        TLRPC.TL_document tL_document;
        File file = (File) t30Var.b;
        this.h1 = file;
        long j = t30Var.a;
        this.i1 = j;
        byte[] bArr = (byte[]) t30Var.c;
        String str = null;
        E0(file, j, bArr == null ? null : (byte[]) bArr.clone());
        if (this.s1 == 3) {
            this.B1 = t30Var;
            if (this.w1 != null) {
                b40 b40Var = this.w1;
                b40Var.b.q();
                b40Var.i = true;
                this.w1 = null;
            }
            W(false);
            h0(false);
            return;
        }
        qy6.d0(this.g1).E1(this.j1, this.k1, null);
        if (this.s1 == 1) {
            pga f = pga.f(this.e1, null, file.getAbsolutePath(), this.j1, this.n1, this.o1, null, null, null, null, this.t1, this.u1, 0, this.v1 ? Integer.MAX_VALUE : 0, null, null, false);
            f.T = this.l1;
            f.V = this.m1;
            f.H = this.p1;
            f.K = this.q1;
            f.S = 0L;
            su6 su6Var = this.I1;
            this.I1 = null;
            int i = this.g1;
            if (su6Var == null) {
                rga.B(i).q0(f);
            } else {
                wc5 wc5Var = new wc5((Object) su6Var, (Object) f, i, (byte) 6);
                if (su6Var.a) {
                    wc5Var.run();
                } else {
                    su6Var.d = wc5Var;
                    bm.g3(new g86(su6Var, (byte) 21), 3000L);
                }
            }
        } else {
            this.I1 = null;
        }
        sv7 f2 = sv7.f(this.g1);
        int i2 = sv7.t2;
        Integer valueOf = Integer.valueOf(this.f1);
        if (this.s1 == 2) {
            TLRPC.TL_document tL_document2 = this.e1;
            str = file.getAbsolutePath();
            tL_document = tL_document2;
        } else {
            tL_document = null;
        }
        f2.k(i2, valueOf, tL_document, str);
        t(true);
    }

    public final void o0(TextureView textureView, gy gyVar, FrameLayout frameLayout, boolean z) {
        if (textureView != null) {
            if (!z && this.H0 == textureView) {
                if (this.F0 != null && this.I0 == null) {
                    r0(v());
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
            this.N0 = gyVar != null && gyVar.d;
            this.H0 = textureView;
            if (this.I0 == null) {
                this.F0.z0(textureView);
            }
            this.M0 = gyVar;
            this.O0 = frameLayout;
            if (!this.Q0 || gyVar == null) {
                return;
            }
            gyVar.a(this.P0, 0);
        }
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        bm.f3(new f33((Object) this, i, (byte) 23));
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x03cc  */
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
        bb7 bb7Var;
        if (this.Q && VoIPService.getSharedInstance() == null) {
            if (sensorEvent.sensor.getType() == 8) {
                if (o21.a) {
                    cg4.b("proximity changed to " + sensorEvent.values[0] + " max value = " + sensorEvent.sensor.getMaximumRange());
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
                                boolean z5 = o21.a;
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
            boolean z6 = (this.y0 || this.v0 != null || !hoa.k(z) || !a.w || this.N || !this.O || this.s == null || this.X) ? false : z;
            boolean z7 = (hoa.k(false) && (bb7Var = this.v0) != null && (bb7.T4(bb7Var.k) || this.v0.i4())) ? z : false;
            boolean z8 = this.J;
            boolean z9 = (this.F == 6 || this.w || System.currentTimeMillis() - this.x < 60) ? z : false;
            boolean z10 = (this.M || this.r) ? z : false;
            boolean z11 = ((z9 || z10) && !u() && !VoIPService.isAnyKindOfCallActive() && (z6 || z7) && !PhotoViewer.r0().V0()) ? z : false;
            PowerManager.WakeLock wakeLock = this.d;
            if (wakeLock != null) {
                if (wakeLock.isHeld()) {
                    if (!z11) {
                        if (o21.a) {
                            cg4.b("wake lock releasing (proximityDetected=" + z8 + ", accelerometerDetected=" + z9 + ", alreadyPlaying=" + z10 + ")");
                        }
                        this.d.release();
                    }
                } else if (z11) {
                    if (o21.a) {
                        cg4.b("wake lock acquiring (proximityDetected=" + z8 + ", accelerometerDetected=" + z9 + ", alreadyPlaying=" + z10 + ")");
                    }
                    this.d.acquire();
                }
            }
            if (this.J) {
                if (z11) {
                    if (z6 && this.x1 == null) {
                        if (!this.r) {
                            if (o21.a) {
                                cg4.b("start record");
                            }
                            this.M = z;
                            if (!D()) {
                                gw1 gw1Var = this.s;
                                ArrayList arrayList2 = gw1Var.M6;
                                ws1 ws1Var = gw1Var.a0;
                                if (ws1Var == null || !ws1Var.W0()) {
                                    int size = arrayList2.size() - 1;
                                    while (true) {
                                        if (size >= 0) {
                                            bb7 bb7Var2 = (bb7) arrayList2.get(size);
                                            if ((bb7.T4(bb7Var2.k) || bb7Var2.i4()) && bb7Var2.k.media_unread && !bb7Var2.P3()) {
                                                MediaController y = y();
                                                if (y().Q(bb7Var2)) {
                                                    z3 = true;
                                                    arrayList = gw1Var.i6(bb7Var2, true);
                                                } else {
                                                    z3 = true;
                                                    arrayList = null;
                                                }
                                                y.q0(arrayList, z3);
                                            } else {
                                                size--;
                                            }
                                        } else if (gw1Var.getParentActivity() != null && gw1Var.getParentActivity().checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                            gw1Var.getParentActivity().requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 3);
                                        }
                                    }
                                }
                                if (this.M) {
                                    p0();
                                }
                            }
                            this.r = true;
                            this.M = false;
                            U(true);
                            if (this.M) {
                            }
                        }
                    } else if (z7 && !this.M) {
                        if (o21.a) {
                            cg4.b("start listen");
                        }
                        p0();
                        t0(false);
                    }
                    this.F = 0;
                    this.y = 0;
                    this.E = (byte) 0;
                    this.G = 0;
                } else if ((this.f == null || this.h == null) && this.n == null && !VoIPService.isAnyKindOfCallActive()) {
                    if (this.v0 != null && !a.x && z7 && !this.M && !this.y0 && !u()) {
                        if (o21.a) {
                            cg4.b("start listen by proximity only");
                        }
                        p0();
                        t0(false);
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
                    if (o21.a) {
                        cg4.b("stop record");
                    }
                    U(false);
                    this.r = false;
                    this.P = false;
                } else if (this.M) {
                    if (o21.a) {
                        cg4.b("stop listen");
                    }
                    this.M = false;
                    t0(true);
                    this.P = false;
                }
            }
            if (this.H == j) {
            }
        }
    }

    public final void p0() {
        this.M = true;
        AudioManager audioManager = qx7.p0;
        audioManager.setBluetoothScoOn(false);
        audioManager.setSpeakerphoneOn(false);
    }

    public final void q0(ArrayList arrayList, boolean z) {
        ArrayList arrayList2 = arrayList != null ? new ArrayList(arrayList) : null;
        this.f0 = arrayList2;
        if (arrayList2 != null) {
            this.e0 = z;
            this.g0 = new SparseArray();
            for (int i = 0; i < this.f0.size(); i++) {
                bb7 bb7Var = (bb7) this.f0.get(i);
                this.g0.put(bb7Var.f1(), bb7Var);
            }
        }
    }

    public final void r0(Bitmap bitmap) {
        if (this.F0 != null) {
            hx9 hx9Var = this.I0;
            if (hx9Var != null) {
                hx9Var.a.e();
            } else {
                if (this.K0 == null) {
                    return;
                }
                hx9 hx9Var2 = new hx9();
                this.I0 = hx9Var2;
                try {
                    hx9Var2.b = hx9Var2.a.i(this.K0, bitmap, true);
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                if (hx9Var2.b == null) {
                    this.I0 = null;
                    hx9Var2.a();
                    return;
                }
            }
            E();
            this.F0.z0(this.I0.b);
        }
    }

    public final void s0() {
        Collections.sort(this.S0, new uf6((byte) 4));
    }

    public final void t(boolean z) {
        File file;
        W(false);
        h0(false);
        if (this.w1 != null) {
            b40 b40Var = this.w1;
            b40Var.b.q();
            b40Var.i = true;
            this.w1 = null;
        }
        if (!z && (file = this.h1) != null) {
            Set set = c80.a;
            String absolutePath = file.getAbsolutePath();
            if (absolutePath != null) {
                c80.a.remove(absolutePath);
            }
            this.h1.delete();
        }
        X();
        this.y0 = false;
        this.r = false;
        this.P = false;
    }

    public final void t0(boolean z) {
        bb7 bb7Var = this.v0;
        if (bb7Var != null) {
            sv7.f(bb7Var.K1).k(sv7.v2, Boolean.valueOf(this.M));
            vpc vpcVar = this.F0;
            if (vpcVar != null) {
                vpcVar.w0(this.M ? 0 : 3);
                if (z) {
                    P(this.v0, true);
                    return;
                }
                if (this.F0.S() < 1000) {
                    this.F0.o0(0L);
                }
                this.F0.g0();
                return;
            }
            vpc vpcVar2 = this.j0;
            boolean z2 = vpcVar2 != null;
            bb7 bb7Var2 = this.v0;
            float f = bb7Var2.b0;
            int i = bb7Var2.j0;
            if (z || vpcVar2 == null || !vpcVar2.c0() || i * f > 1.0f) {
                bb7Var2.b0 = f;
            } else {
                bb7Var2.b0 = 0.0f;
            }
            l(false, true, false, false);
            Q(bb7Var2);
            if (z) {
                if (z2) {
                    bm.g3(new oo6((Object) this, (Object) bb7Var2, (byte) 6), 100L);
                } else {
                    P(bb7Var2, true);
                }
            }
        }
    }

    public final void u0(bb7 bb7Var) {
        synchronized (this.A0) {
            Timer timer = this.z0;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.z0 = null;
                } catch (Exception e) {
                    cg4.g(e, true);
                }
            }
            bb7Var.T0();
            Timer timer2 = new Timer();
            this.z0 = timer2;
            timer2.schedule(new z03(this, bb7Var, (byte) 2), 0L, 17L);
        }
    }

    public final Bitmap v() {
        gy gyVar;
        if (this.H0 != null && (gyVar = this.M0) != null && gyVar.getParent() != null && this.H0.isAvailable()) {
            try {
                return this.H0.getBitmap();
            } catch (Throwable th) {
                cg4.g(th, true);
            }
        }
        return null;
    }

    public final void v0(gw1 gw1Var) {
        if (gw1Var != null) {
            if ((this.f == null && this.n == null) || this.e == null) {
                return;
            }
            if (!hoa.k(false)) {
                bb7 bb7Var = this.v0;
                if (bb7Var == null) {
                    return;
                }
                if (!bb7.T4(bb7Var.k) && !this.v0.i4()) {
                    return;
                }
            }
            this.s = gw1Var;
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
            Utilities.e.b(new vt6(this, (byte) 3));
            this.Q = true;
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
    /* JADX WARN: Type inference failed for: r2v4, types: [o10] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ak2 w() {
        FileOutputStream fileOutputStream;
        xj2 xj2Var;
        xj2 xj2Var2;
        ?? r11;
        bb7 bb7Var = this.v0;
        FileOutputStream fileOutputStream2 = null;
        String str = null;
        if (bb7Var != null) {
            ?? r2 = 1;
            r2 = 1;
            String z1 = bb7Var.z1(true);
            String x1 = this.v0.x1(true);
            TLRPC.Document F0 = this.v0.F0();
            if (this.v0.i4() || bb7.N4(this.v0.k) || this.v0.K3()) {
                bb7 bb7Var2 = this.v0;
                File file = (!bb7Var2.y0 || bb7Var2.k == null) ? null : new File(this.v0.k.attachPath);
                if (file == null || !file.exists()) {
                    xf4.H(this.v0.K1);
                    file = xf4.O(this.v0.k, false, true);
                }
                if (file != null && file.exists()) {
                    String u1 = this.v0.u1();
                    Uri parse = Uri.parse("file://" + file.getAbsolutePath());
                    sz6 sz6Var = new sz6(0);
                    o10 o10Var = this.E0;
                    if (o10Var != null) {
                        if (!TextUtils.isEmpty(o10Var.c)) {
                            sz6Var.b("com.google.android.gms.cast.metadata.TITLE", this.E0.c);
                        }
                        if (!TextUtils.isEmpty(this.E0.d)) {
                            sz6Var.b("com.google.android.gms.cast.metadata.ARTIST", this.E0.d);
                        }
                        if (!TextUtils.isEmpty(this.E0.f)) {
                            sz6Var.b("com.google.android.gms.cast.metadata.ALBUM_TITLE", this.E0.f);
                        }
                        if (!TextUtils.isEmpty(this.E0.e)) {
                            sz6Var.b("com.google.android.gms.cast.metadata.ALBUM_ARTIST", this.E0.e);
                        }
                        if (!TextUtils.isEmpty(this.E0.m)) {
                            sz6Var.b("com.google.android.gms.cast.metadata.COMPOSER", this.E0.m);
                        }
                        short s = this.E0.k;
                        Bundle bundle = sz6Var.b;
                        if (s != 0) {
                            r11 = "com.google.android.gms.cast.metadata.DISC_NUMBER";
                            sz6.c(2, "com.google.android.gms.cast.metadata.DISC_NUMBER");
                            bundle.putInt("com.google.android.gms.cast.metadata.DISC_NUMBER", s);
                        }
                        short s2 = this.E0.j;
                        FileOutputStream fileOutputStream3 = r11;
                        if (s2 != 0) {
                            sz6.c(2, "com.google.android.gms.cast.metadata.TRACK_NUMBER");
                            bundle.putInt("com.google.android.gms.cast.metadata.TRACK_NUMBER", s2);
                            fileOutputStream3 = "com.google.android.gms.cast.metadata.TRACK_NUMBER";
                        }
                        o10 o10Var2 = this.E0;
                        if (o10Var2.o != null) {
                            File file2 = o10Var2.q;
                            if (file2 == null || !file2.exists()) {
                                file2 = gib.w(glc.t0, "jpg");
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
                                                cg4.g(e, true);
                                                fileOutputStream3 = fileOutputStream;
                                            }
                                        } catch (Exception e2) {
                                            e = e2;
                                            cg4.g(e, true);
                                            if (fileOutputStream != null) {
                                                try {
                                                    fileOutputStream.close();
                                                } catch (Exception e3) {
                                                    cg4.g(e3, true);
                                                }
                                            }
                                            file2 = null;
                                            fileOutputStream3 = fileOutputStream;
                                            r2 = this.E0;
                                            r2.q = file2;
                                            if (file2 != null) {
                                                w37 w37Var = (w37) vj2.s().b;
                                                xj2Var = (xj2) w37Var.b;
                                                if (xj2Var != null) {
                                                }
                                                str = "/file" + Utilities.c.nextLong();
                                                xj2Var2 = (xj2) w37Var.b;
                                                if (xj2Var2 == null) {
                                                }
                                                xj2Var2.k(file2, str);
                                                sz6Var.a.add(new o8d(Uri.parse(xj2.i(xj2.h(), str)), 0, 0));
                                            }
                                            yj2 yj2Var = new yj2(u1, parse, "/player_" + this.v0.f1());
                                            yj2Var.e = z1;
                                            yj2Var.f = x1;
                                            yj2Var.h = sz6Var;
                                            return new ak2(new zj2(yj2Var));
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        fileOutputStream2 = fileOutputStream3;
                                        if (fileOutputStream2 != null) {
                                            try {
                                                fileOutputStream2.close();
                                            } catch (Exception e4) {
                                                cg4.g(e4, r2);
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
                                w37 w37Var2 = (w37) vj2.s().b;
                                xj2Var = (xj2) w37Var2.b;
                                if (xj2Var != null) {
                                    Pair pair = xj2Var.i;
                                    if ((pair == null ? null : (File) pair.second) != null) {
                                        if (TextUtils.equals((pair == null ? null : (File) pair.second).getAbsolutePath(), file2.getAbsolutePath())) {
                                            Pair pair2 = ((xj2) w37Var2.b).i;
                                            if (pair2 != null) {
                                                str = (String) pair2.first;
                                            }
                                            sz6Var.a.add(new o8d(Uri.parse(xj2.i(xj2.h(), str)), 0, 0));
                                        }
                                    }
                                }
                                str = "/file" + Utilities.c.nextLong();
                                xj2Var2 = (xj2) w37Var2.b;
                                if (xj2Var2 == null) {
                                    xj2Var2 = new xj2();
                                    w37Var2.b = xj2Var2;
                                }
                                xj2Var2.k(file2, str);
                                sz6Var.a.add(new o8d(Uri.parse(xj2.i(xj2.h(), str)), 0, 0));
                            }
                        }
                    }
                    yj2 yj2Var2 = new yj2(u1, parse, "/player_" + this.v0.f1());
                    yj2Var2.e = z1;
                    yj2Var2.f = x1;
                    yj2Var2.h = sz6Var;
                    return new ak2(new zj2(yj2Var2));
                }
            }
            vpc vpcVar = this.F0;
            if (vpcVar != null) {
                return vpcVar.Q(e37.p(new StringBuilder(), F0 != null ? F0.id : this.v0.f1(), ""), z1, x1);
            }
            vpc vpcVar2 = this.j0;
            if (vpcVar2 != null) {
                return vpcVar2.Q(e37.p(new StringBuilder(), F0 != null ? F0.id : this.v0.f1(), ""), z1, x1);
            }
        }
        return null;
    }

    public final void w0(int i, long j, bb7 bb7Var, bb7 bb7Var2, TL_stories.StoryItem storyItem, int i2, boolean z, bea beaVar, long j2, qd7 qd7Var) {
        bb7 bb7Var3 = this.v0;
        boolean z2 = (bb7Var3 == null || !H(bb7Var3) || G()) ? false : true;
        this.y0 = z;
        W(true);
        try {
            this.L0.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (this.y1 && !V()) {
            bm.f3(new qv2(i, i2, (byte) 5));
            return;
        }
        this.I1 = null;
        this.y1 = true;
        this.z1 = false;
        this.A1 = false;
        this.g1 = i;
        this.f1 = i2;
        this.j1 = j;
        this.l1 = j2;
        this.m1 = qd7Var;
        this.k1 = bb7Var2 == null ? 0L : bb7.c2(i, bb7Var2.k, false, false);
        this.n1 = bb7Var;
        this.o1 = bb7Var2;
        this.p1 = storyItem;
        this.q1 = beaVar;
        this.h1 = null;
        this.i1 = 0L;
        this.s1 = (byte) 0;
        this.x1 = new wt6(this, i, j, i2, (byte) 0);
        bm.g3(this.x1, z2 ? 500L : 50L);
    }

    public final void x0() {
        if (this.c0.isEmpty()) {
            return;
        }
        zu6 zu6Var = (zu6) this.c0.get(0);
        zoc zocVar = zu6Var.b;
        synchronized (this.b) {
            if (zocVar != null) {
                zocVar.V = false;
            }
        }
        new Thread(new g86(zu6Var, (byte) 22)).start();
    }

    public final void y0() {
        synchronized (this.A0) {
            Timer timer = this.z0;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.z0 = null;
                } catch (Exception e) {
                    cg4.g(e, true);
                }
            }
        }
    }

    public final float z(boolean z) {
        return z ? this.r0 : this.q0;
    }

    public final void z0(gw1 gw1Var, boolean z, boolean z2) {
        if (this.P) {
            this.P = false;
            return;
        }
        byte b = 2;
        if (z2) {
            if (this.e1 == null || J()) {
                A0(z ? 2 : 0, 0, false, false);
            } else {
                B0(false);
            }
        }
        if (!this.Q || this.P) {
            return;
        }
        if ((this.f == null && this.n == null) || this.e == null || this.s != gw1Var) {
            return;
        }
        this.s = null;
        this.Q = false;
        this.w = false;
        this.J = false;
        this.r = false;
        this.M = false;
        Utilities.e.b(new vt6(this, b));
        PowerManager.WakeLock wakeLock = this.d;
        if (wakeLock == null || !wakeLock.isHeld()) {
            return;
        }
        this.d.release();
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
