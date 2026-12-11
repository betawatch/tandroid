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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class MediaController implements AudioManager.OnAudioFocusChangeListener, nu7, SensorEventListener {
    public static final ConcurrentHashMap J1 = new ConcurrentHashMap();
    public static volatile MediaController K1;
    public static long L1;
    public static boolean M1;
    public boolean A1;
    public boolean B0;
    public t30 B1;
    public boolean C0;
    public mx6 C1;
    public wt6 D0;
    public float D1;
    public byte E;
    public o10 E0;
    public ValueAnimator E1;
    public int F;
    public tnc F0;
    public int G;
    public boolean G0;
    public ow G1;
    public long H;
    public TextureView H0;
    public boolean H1;
    public wv9 I0;
    public yt6 I1;
    public boolean J;
    public ImageView J0;
    public boolean K;
    public LaunchActivity K0;
    public ViewGroup L0;
    public boolean M;
    public fy M0;
    public boolean N;
    public boolean N0;
    public boolean O;
    public FrameLayout O0;
    public boolean P;
    public float P0;
    public boolean Q;
    public boolean Q0;
    public float R;
    public gi7 R0;
    public byte V;
    public int V0;
    public boolean W;
    public boolean W0;
    public boolean X;
    public boolean Y0;
    public boolean Z;
    public long Z0;
    public final h10 a;
    public int a1;
    public au6 b0;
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
    public pc7 m1;
    public Sensor n;
    public int n0;
    public ca7 n1;
    public String o0;
    public ca7 o1;
    public long p0;
    public TL_stories.StoryItem p1;
    public tca q1;
    public boolean r;
    public hw1 s;
    public byte s1;
    public boolean t1;
    public float u0;
    public int u1;
    public ca7 v0;
    public boolean v1;
    public boolean w;
    public ca7 w0;
    public b40 w1;
    public long x;
    public tt6 x0;
    public ys6 x1;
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
    public tnc j0 = null;
    public tnc k0 = null;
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
    public final gt6 d1 = new gt6(this);
    public int f1 = -1;
    public final Object r1 = new Object();
    public final kf0 F1 = new kf0(this, 8);

    public MediaController() {
        byte b = 1;
        this.a = new h10(this, b);
        Utilities.e.b(new xs6(this, (byte) 0));
        am.f3(new xs6(this, b));
    }

    public static int B(String str) {
        int i;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(str);
            i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(20));
        } catch (Exception e) {
            lf4.g(e, true);
            i = 0;
        }
        try {
            mediaMetadataRetriever.release();
        } catch (Throwable th) {
            lf4.g(th, true);
        }
        return i;
    }

    public static boolean G(Uri uri) {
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
                                lf4.g(e, true);
                                return true;
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e3) {
                lf4.g(e3, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    lf4.g(e4, true);
                }
            }
            throw th;
        }
    }

    public static void H0(File file, File file2, OutputStream outputStream, boolean[] zArr) {
        String n = zr8.n(file2.length(), "<?xpacket begin=\"\ufeff\" id=\"W5M0MpCehiHzreSzNTczkc9d\"?><x:xmpmeta xmlns:x=\"adobe:ns:meta/\"><rdf:RDF xmlns:rdf=\"http://www.w3.org/1999/02/22-rdf-syntax-ns#\"><rdf:Description rdf:about=\"\" xmlns:GCamera=\"http://ns.google.com/photos/1.0/camera/\" xmlns:Container=\"http://ns.google.com/photos/1.0/container/\" xmlns:Item=\"http://ns.google.com/photos/1.0/container/item/\" GCamera:MotionPhoto=\"1\" GCamera:MotionPhotoVersion=\"1\" GCamera:MotionPhotoPresentationTimestampUs=\"0\"><Container:Directory><rdf:Seq><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"image/jpeg\" Item:Semantic=\"Primary\" Item:Length=\"0\" Item:Padding=\"0\"/></rdf:li><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"video/mp4\" Item:Semantic=\"MotionPhoto\" Item:Length=\"", "\" Item:Padding=\"0\"/></rdf:li></rdf:Seq></Container:Directory></rdf:Description></rdf:RDF></x:xmpmeta><?xpacket end=\"w\"?>");
        byte[] bytes = "http://ns.adobe.com/xap/1.0/\u0000".getBytes("UTF-8");
        byte[] bytes2 = n.getBytes("UTF-8");
        int length = bytes.length + bytes2.length + 2;
        if (length > 65535) {
            fu3.d(gp9.k(length, "XMP segment too large: "));
            return;
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            int read = fileInputStream.read();
            int read2 = fileInputStream.read();
            if (read != 255 || read2 != 216) {
                throw new IOException("Not a JPEG: " + file);
            }
            outputStream.write(ru7.d4);
            outputStream.write(ru7.s3);
            outputStream.write(ru7.d4);
            outputStream.write(ru7.B3);
            outputStream.write((length >> 8) & ru7.d4);
            outputStream.write(length & ru7.d4);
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

    public static boolean M(Uri uri) {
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
                                    lf4.g(e, true);
                                    return true;
                                }
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e3) {
                lf4.g(e3, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    lf4.g(e4, true);
                }
            }
            throw th;
        }
    }

    public static void N() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            am.f3(new km6((byte) 3));
        } else {
            zx4.a().b(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x005b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int P(int i, int i2, int i3, int i4, int i5) {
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
                int C = (int) (((int) gwb.C(f, 2000.0f, 1000.0f, 1.13f)) / (921600.0f / (i5 * i4)));
                return i3 >= C ? min : min > i6 ? i6 : Math.max(min, C);
            }
            i6 = 2600000;
        }
        f = 1.0f;
        int min2 = (int) (((int) (i3 / Math.min(i / i4, i2 / i5))) * f2);
        int C2 = (int) (((int) gwb.C(f, 2000.0f, 1000.0f, 1.13f)) / (921600.0f / (i5 * i4)));
        if (i3 >= C2) {
        }
    }

    public static void b0(String str, String str2, Context context, xkc xkcVar) {
        ce ceVar;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || context == null) {
            return;
        }
        File file = new File(str);
        File file2 = new File(str2);
        if (!file.exists() || !file2.exists()) {
            c0(str, context, 0, null, null, xkcVar);
            return;
        }
        if (am.J1(Uri.fromFile(file), 0) || am.J1(Uri.fromFile(file2), 0)) {
            return;
        }
        byte b = 1;
        boolean[] zArr = {false};
        boolean[] zArr2 = new boolean[1];
        try {
            ce ceVar2 = new ce(2, null, context);
            ceVar2.n(jh6.M0(2131748506, null));
            ceVar2.setCanceledOnTouchOutside(false);
            ceVar2.setCancelable(true);
            ceVar2.setOnCancelListener(new kp1(zArr, (byte) 3));
            am.g3(new zs6(zArr2, ceVar2, b), 250L);
            ceVar = ceVar2;
        } catch (Exception e) {
            lf4.g(e, true);
            ceVar = null;
        }
        new Thread(new ze7(file, file2, zArr, xkcVar, ceVar, zArr2)).start();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void c0(String str, Context context, int i, String str2, String str3, xkc xkcVar) {
        File file;
        ce ceVar;
        if (str == null || context == null) {
            return;
        }
        byte b = 0;
        if (!TextUtils.isEmpty(str)) {
            File file2 = new File(str);
            if (file2.exists() && !am.J1(Uri.fromFile(file2), 0)) {
                file = file2;
                if (file == null) {
                    boolean[] zArr = {false};
                    if (file.exists()) {
                        boolean[] zArr2 = new boolean[1];
                        if (i != 0) {
                            try {
                                ce ceVar2 = new ce(2, null, context);
                                ceVar2.n(jh6.M0(2131748506, null));
                                ceVar2.setCanceledOnTouchOutside(false);
                                ceVar2.setCancelable(true);
                                ceVar2.setOnCancelListener(new kp1(zArr, (byte) 2));
                                am.g3(new zs6(zArr2, ceVar2, b), 250L);
                                ceVar = ceVar2;
                            } catch (Exception e) {
                                lf4.g(e, true);
                            }
                            new Thread(new kl0(i, file, str2, ceVar, zArr, str3, xkcVar, zArr2)).start();
                            return;
                        }
                        ceVar = null;
                        new Thread(new kl0(i, file, str2, ceVar, zArr, str3, xkcVar, zArr2)).start();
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

    public static native boolean cropOpusFile(String str, String str2, long j, long j2);

    public static Uri d0(int i, File file, String str) {
        Uri contentUri;
        try {
            ContentValues contentValues = new ContentValues();
            String E = gf4.E(file);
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
                    str = am.q0(0, E);
                }
                contentUri = MediaStore.Images.Media.getContentUri("external_primary");
                contentValues.put("relative_path", new File(Environment.DIRECTORY_PICTURES, "Telegram") + File.separator);
                contentValues.put("_display_name", str);
                contentValues.put("mime_type", mimeTypeFromExtension);
            } else if (i == 1) {
                if (str == null) {
                    str = am.q0(1, E);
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
                am.D(fileInputStream, a.b.getContentResolver().openOutputStream(insert));
                fileInputStream.close();
            }
            return insert;
        } catch (Exception e) {
            lf4.g(e, true);
            return null;
        }
    }

    public static void e0(Context context, k5 k5Var, ArrayList arrayList, sk7 sk7Var) {
        if (arrayList.isEmpty()) {
            return;
        }
        rt6 rt6Var = new rt6();
        rt6Var.d = new HashMap();
        rt6Var.a = k5Var;
        rt6Var.c = arrayList;
        rt6Var.s = sk7Var;
        rt6Var.w = ((ca7) arrayList.get(0)).J3();
        int i = k5Var.a;
        ru7.f(i).a(rt6Var, ru7.a2);
        ru7.f(i).a(rt6Var, ru7.Z1);
        ru7.f(i).a(rt6Var, ru7.b2);
        ce ceVar = new ce(2, PhotoViewer.r0().V0() ? new e83() : null, context);
        rt6Var.b = ceVar;
        ceVar.n(jh6.M0(2131748506, null));
        ceVar.setCancelable(true);
        ceVar.I = true;
        ceVar.setOnCancelListener(new lt0(rt6Var, (byte) 13));
        am.g3(new qt6(rt6Var, (byte) 1), 250L);
        new Thread(new qt6(rt6Var, (byte) 2)).start();
    }

    public static native byte[] getWaveform(String str);

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0034, code lost:
    
        if (r1.getProfileConnectionState(1) != 2) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void i0(boolean z) {
        AudioManager audioManager = (AudioManager) a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
        if (uma.q0 && !t4f.d("android.permission.BLUETOOTH_CONNECT")) {
            uma.q0 = false;
            uma.x();
        }
        if (!(audioManager.isBluetoothScoAvailableOffCall() && uma.q0) && z) {
            return;
        }
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter != null) {
            try {
            } catch (SecurityException unused) {
                return;
            } catch (Throwable th) {
                lf4.g(th, true);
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
    
        lf4.g(r0, true);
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
                String r = gf4.r(x(uri));
                if (r == null) {
                    int p = uma.p();
                    uma.x();
                    Locale locale = Locale.US;
                    r = p + "." + str;
                }
                file = am.i1();
                try {
                    file.mkdirs();
                    if (!am.J1(Uri.fromFile(file), 0)) {
                        int i3 = 0;
                        do {
                            File i1 = am.i1();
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
                                    if (am.J1(null, ((Integer) r8.invoke(fileInputStream.getFD(), null)).intValue())) {
                                        try {
                                            inputStream.close();
                                        } catch (Exception e) {
                                            lf4.g(e, true);
                                        }
                                        if (j > 0) {
                                        }
                                    }
                                } catch (Throwable th2) {
                                    lf4.g(th2, true);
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
                                                    lf4.g(e2, true);
                                                }
                                                try {
                                                    r8.close();
                                                } catch (Exception e3) {
                                                    lf4.g(e3, true);
                                                }
                                                if (j > 0) {
                                                }
                                            }
                                        }
                                    } catch (Exception e4) {
                                        e = e4;
                                        i2 = i;
                                        lf4.g(e, true);
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                            } catch (Exception e5) {
                                                lf4.g(e5, true);
                                            }
                                        }
                                        if (r8 != 0) {
                                            try {
                                                r8.close();
                                            } catch (Exception e6) {
                                                lf4.g(e6, true);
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
                                                lf4.g(e7, true);
                                            }
                                        }
                                        if (fileOutputStream != null) {
                                            try {
                                                fileOutputStream.close();
                                            } catch (Exception e8) {
                                                lf4.g(e8, true);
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
            lf4.g(e13, true);
        }
        if (j > 0) {
            file.delete();
        }
        return absolutePath;
    }

    public static File q(String str) {
        File file;
        try {
            File i1 = am.i1();
            i1.mkdirs();
            if (am.J1(Uri.fromFile(i1), 0)) {
                return null;
            }
            int i = 0;
            do {
                File i12 = am.i1();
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
            lf4.g(e, true);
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
        ConcurrentHashMap concurrentHashMap = J1;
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
            for (AudioDeviceInfo audioDeviceInfo : pw7.p0.getDevices(2)) {
                int type = audioDeviceInfo.getType();
                if ((type == 8 || type == 7 || type == 26 || type == 27 || type == 4 || type == 3) && audioDeviceInfo.isSink()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            lf4.g(e, true);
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
                    lf4.g(e, true);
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
            lf4.g(e3, true);
            return "";
        }
    }

    public static MediaController y() {
        MediaController mediaController;
        MediaController mediaController2 = K1;
        if (mediaController2 != null) {
            return mediaController2;
        }
        synchronized (MediaController.class) {
            mediaController = K1;
            if (mediaController == null) {
                mediaController = new MediaController();
                K1 = mediaController;
            }
        }
        return mediaController;
    }

    public final long A(ca7 ca7Var) {
        ca7 ca7Var2 = this.v0;
        if ((this.j0 != null || this.F0 != null) && ca7Var != null && ca7Var2 != null && L(ca7Var)) {
            try {
                tnc tncVar = this.j0;
                if (tncVar != null) {
                    return tncVar.S();
                }
                tnc tncVar2 = this.F0;
                if (tncVar2 != null) {
                    return tncVar2.S();
                }
            } catch (Exception unused) {
            }
        }
        return -1L;
    }

    public final void A0(hw1 hw1Var, boolean z, boolean z2) {
        if (this.P) {
            this.P = false;
            return;
        }
        byte b = 2;
        if (z2) {
            if (this.e1 == null || K()) {
                B0(z ? 2 : 0, 0, false, false);
            } else {
                C0(false);
            }
        }
        if (!this.Q || this.P) {
            return;
        }
        if ((this.f == null && this.n == null) || this.e == null || this.s != hw1Var) {
            return;
        }
        this.s = null;
        this.Q = false;
        this.w = false;
        this.J = false;
        this.r = false;
        this.M = false;
        Utilities.e.b(new xs6(this, b));
        PowerManager.WakeLock wakeLock = this.d;
        if (wakeLock == null || !wakeLock.isHeld()) {
            return;
        }
        this.d.release();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B0(final int i, int i2, boolean z, boolean z2) {
        b40 b40Var;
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
                    b40 b40Var2 = this.w1;
                    if (b40Var2 != null) {
                        b40Var2.g = false;
                        b40Var2.b.b();
                    }
                    t(false);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2 && (b40Var = this.w1) != null && b40Var.b()) {
            this.y0 = false;
            this.r = false;
            this.P = false;
            return;
        }
        ys6 ys6Var = this.x1;
        if (ys6Var != null) {
            am.r(ys6Var);
            this.x1 = null;
        }
        this.z1 = true;
        this.s1 = i;
        this.t1 = z;
        this.u1 = i2;
        this.v1 = z2;
        b40 b40Var3 = this.w1;
        if (b40Var3 == null) {
            t(false);
        } else {
            p40 p40Var = b40Var3.b;
            if (i == 0) {
                b40Var3.g = false;
                p40Var.b();
                t(false);
            } else {
                b40Var3.g = true;
                p40Var.getClass();
                p40.s();
                int i3 = p40Var.e().a;
                if (b40Var3.g && (i3 == 3 || i3 == 5)) {
                    b40Var3.g = false;
                    p40Var.i();
                }
            }
        }
        try {
            this.L0.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        final int i4 = this.g1;
        final int i5 = this.f1;
        am.f3(new Runnable() { // from class: ct6
            @Override // java.lang.Runnable
            public final void run() {
                ConcurrentHashMap concurrentHashMap = MediaController.J1;
                ru7.f(i4).k(ru7.p2, Integer.valueOf(i5), Integer.valueOf(i == 2 ? 1 : 0));
            }
        });
    }

    public final boolean C() {
        ArrayList arrayList;
        ca7 ca7Var = this.v0;
        return ca7Var == null || !(ca7.R4(ca7Var.k) || this.v0.h4()) || (arrayList = this.f0) == null || arrayList.size() <= 1 || !this.f0.contains(this.v0) || this.f0.indexOf(this.v0) >= this.f0.size() - 1;
    }

    public final void C0(boolean z) {
        if (this.y1) {
            this.A1 = z;
            b40 b40Var = this.w1;
            if (b40Var != null) {
                if (b40Var.b()) {
                    X(true);
                    i0(true);
                }
                b40 b40Var2 = this.w1;
                p40 p40Var = b40Var2.b;
                p40Var.getClass();
                p40.s();
                int i = p40Var.e().a;
                if (i == 6) {
                    b40Var2.i = !b40Var2.i;
                    return;
                }
                b40Var2.i = false;
                if (i == 3) {
                    b40Var2.b.o();
                    return;
                }
                if (i == 5) {
                    p40 p40Var2 = b40Var2.b;
                    p40Var2.getClass();
                    p40.s();
                    if (p40Var2.G == 5) {
                        p40Var2.h.b("resume requested: trim=" + p40Var2.r + ".." + p40Var2.s + ", sourceDurationMs=" + p40Var2.k());
                        p40Var2.r();
                        p40Var2.u(6);
                        n40 n40Var = p40Var2.z;
                        if (n40Var == null) {
                            p40Var2.h(new IllegalStateException("Output generation is missing"));
                            return;
                        }
                        long j = p40Var2.r;
                        long j2 = p40Var2.s;
                        boolean z2 = j2 >= p40.t(p40Var2.p);
                        p40Var2.l(1);
                        long j3 = ((j2 - j) * 48000) / 1000;
                        p40Var2.p = j3;
                        p40Var2.r = 0L;
                        p40Var2.s = p40.t(j3);
                        p40Var2.d();
                        p40Var2.h.b("resume prefix selected: source=" + n40Var.b.getName() + ", trim=" + j + ".." + j2);
                        File file = n40Var.b;
                        if (z2) {
                            j2 = -1;
                        }
                        p40Var2.w(j, j2, file);
                    }
                }
            }
        }
    }

    public final boolean D() {
        if (this.e1 == null) {
            return false;
        }
        if (!K()) {
            return true;
        }
        hw1 hw1Var = this.s;
        return hw1Var != null && this.f1 == hw1Var.getClassGuid();
    }

    public final boolean D0(int i, ArrayList arrayList) {
        ca7 ca7Var;
        int i2;
        ca7 ca7Var2;
        int i3 = this.V0;
        boolean z = ConnectionsManager.getInstance(djc.t0).getConnectionState() == 2;
        this.V0 += i;
        if (z) {
            while (this.V0 < arrayList.size() && (i2 = this.V0) >= 0 && ((ca7Var2 = (ca7) arrayList.get(i2)) == null || !ca7Var2.z0)) {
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
                    ca7Var = (ca7) arrayList.get(i5);
                    if (ca7Var == null && ca7Var.z0) {
                        break;
                    }
                    this.V0 += i;
                } else {
                    if (i5 < i3) {
                        break;
                    }
                    ca7Var = (ca7) arrayList.get(i5);
                    if (ca7Var == null) {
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

    public final void E() {
        ImageView imageView = this.J0;
        if (imageView != null) {
            am.E2(imageView);
            this.J0.setImageDrawable(null);
            this.J0 = null;
        }
    }

    public final void E0() {
        ca7 ca7Var = this.v0;
        if (ca7Var != null && H() && this.i0 && (ca7.R4(ca7Var.k) || ca7Var.J3())) {
            R(ca7Var);
        }
        this.i0 = false;
    }

    public final boolean F() {
        if (this.x1 != null) {
            return true;
        }
        b40 b40Var = this.w1;
        if (b40Var == null) {
            return false;
        }
        p40 p40Var = b40Var.b;
        p40Var.getClass();
        p40.s();
        int i = p40Var.e().a;
        return i == 2 || i == 3 || i == 6;
    }

    public final void F0(File file, long j, byte[] bArr) {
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

    public final void G0(ca7 ca7Var, int[] iArr, boolean z, boolean z2, int i) {
        ca7 ca7Var2;
        if (this.F0 != null) {
            if (i == 4 || i == 1) {
                try {
                    this.K0.getWindow().clearFlags(128);
                } catch (Exception e) {
                    lf4.g(e, true);
                }
            } else {
                try {
                    this.K0.getWindow().addFlags(128);
                } catch (Exception e2) {
                    lf4.g(e2, true);
                }
            }
            gt6 gt6Var = this.d1;
            if (i == 3) {
                this.G0 = true;
                ca7 ca7Var3 = this.v0;
                if (ca7Var3 != null && (ca7.L4(ca7Var3.k) || this.v0.h4())) {
                    am.r(gt6Var);
                    gf4.H(ca7Var.K1).b0(this.v0.F0(), true, false);
                }
                this.Q0 = true;
                return;
            }
            if (i == 2) {
                if (!z2 || (ca7Var2 = this.v0) == null) {
                    return;
                }
                if (ca7.L4(ca7Var2.k) || this.v0.h4()) {
                    if (this.G0) {
                        gt6Var.run();
                        return;
                    } else {
                        am.g3(gt6Var, 1000L);
                        return;
                    }
                }
                return;
            }
            if (this.F0.c0() && i == 4) {
                ca7 ca7Var4 = this.v0;
                if (ca7Var4 == null || !ca7.L4(ca7Var4.k) || z || (iArr != null && iArr[0] >= 4)) {
                    if (Z()) {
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

    public final boolean H() {
        return this.h0 || this.B0;
    }

    public final boolean I(ca7 ca7Var) {
        ca7 ca7Var2;
        boolean z;
        if (ca7Var != null && ca7Var.j2) {
            return false;
        }
        if ((this.j0 == null && this.F0 == null) || ca7Var == null || (ca7Var2 = this.v0) == null) {
            return false;
        }
        long j = ca7Var2.T;
        if (j != 0 && j == ca7Var.T) {
            z = this.B0;
        } else {
            if (!L(ca7Var)) {
                return false;
            }
            z = this.B0;
        }
        return !z;
    }

    public final boolean J() {
        return (this.x1 == null && this.e1 == null) ? false : true;
    }

    public final boolean K() {
        b40 b40Var;
        return this.y1 && (b40Var = this.w1) != null && b40Var.b();
    }

    public final boolean L(ca7 ca7Var) {
        ca7 ca7Var2 = this.v0;
        if (ca7Var2 != null && ca7.B0(ca7Var2.k) == ca7.B0(ca7Var.k) && this.v0.f1() == ca7Var.f1()) {
            if ((this.v0.T == 0) == (ca7Var.T == 0)) {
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
    public final void O() {
        ca7 ca7Var;
        int i;
        long j;
        long j2;
        long j3;
        TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal;
        gi7 gi7Var = this.R0;
        if (gi7Var != null) {
            gi7Var.b();
            return;
        }
        if (this.Y0 || (ca7Var = this.v0) == null || ca7Var.r1 || fi3.B(ca7.B0(ca7Var.k)) || (i = this.a1) == 0) {
            return;
        }
        wt6 wt6Var = this.D0;
        byte b = 0;
        if (wt6Var == null) {
            boolean[] zArr = this.X0;
            boolean z = zArr[0];
            int[] iArr = this.c1;
            if (!z) {
                this.Y0 = true;
                rx6.d0(k5.a(this.v0.K1).a).Q0(ca7.B0(this.v0.k), 50, iArr[0], 0, 4, this.b1, 1, this.a1, 0, null, null);
                return;
            } else {
                if (this.Z0 == 0 || zArr[1]) {
                    return;
                }
                this.Y0 = true;
                rx6.d0(k5.a(this.v0.K1).a).Q0(this.Z0, 50, iArr[0], 0, 4, 0L, 1, this.a1, 0, null, null);
                return;
            }
        }
        if (wt6Var.g) {
            return;
        }
        ArrayList arrayList = this.S0;
        if (arrayList.isEmpty()) {
            return;
        }
        int i2 = ((ca7) arrayList.get(0)).K1;
        if (this.D0.c != 0) {
            TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
            wt6 wt6Var2 = this.D0;
            tL_messages_search.q = wt6Var2.a;
            tL_messages_search.limit = 20;
            bl4 bl4Var = wt6Var2.b;
            tL_messages_search.filter = bl4Var == null ? new TLRPC.TL_inputMessagesFilterEmpty() : bl4Var.e;
            tL_messages_search.peer = li7.s1(k5.a(i2).a).j1(this.D0.c);
            tL_messages_search.offset_id = ((ca7) j10.g(1, arrayList)).f1();
            wt6 wt6Var3 = this.D0;
            long j4 = wt6Var3.d;
            if (j4 > 0) {
                tL_messages_search.min_date = (int) (j4 / 1000);
            }
            long j5 = wt6Var3.e;
            tL_messages_searchGlobal = tL_messages_search;
            if (j5 > 0) {
                tL_messages_search.min_date = (int) (j5 / 1000);
                tL_messages_searchGlobal = tL_messages_search;
            }
        } else {
            TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = new TLRPC.TL_messages_searchGlobal();
            tL_messages_searchGlobal2.limit = 20;
            wt6 wt6Var4 = this.D0;
            tL_messages_searchGlobal2.q = wt6Var4.a;
            tL_messages_searchGlobal2.filter = wt6Var4.b.e;
            ca7 ca7Var2 = (ca7) j10.g(1, arrayList);
            tL_messages_searchGlobal2.offset_id = ca7Var2.f1();
            wt6 wt6Var5 = this.D0;
            tL_messages_searchGlobal2.offset_rate = wt6Var5.h;
            tL_messages_searchGlobal2.flags |= 1;
            tL_messages_searchGlobal2.folder_id = wt6Var5.i ? 1 : 0;
            TLRPC.Peer peer = ca7Var2.k.peer_id;
            long j6 = peer.channel_id;
            if (j6 == 0) {
                j6 = peer.chat_id;
                if (j6 == 0) {
                    j = peer.user_id;
                    tL_messages_searchGlobal2.offset_peer = li7.s1(i2).j1(j);
                    wt6 wt6Var6 = this.D0;
                    j2 = wt6Var6.d;
                    if (j2 > 0) {
                        tL_messages_searchGlobal2.min_date = (int) (j2 / 1000);
                    }
                    j3 = wt6Var6.e;
                    tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    if (j3 > 0) {
                        tL_messages_searchGlobal2.min_date = (int) (j3 / 1000);
                        tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    }
                }
            }
            j = -j6;
            tL_messages_searchGlobal2.offset_peer = li7.s1(i2).j1(j);
            wt6 wt6Var62 = this.D0;
            j2 = wt6Var62.d;
            if (j2 > 0) {
            }
            j3 = wt6Var62.e;
            tL_messages_searchGlobal = tL_messages_searchGlobal2;
            if (j3 > 0) {
            }
        }
        this.Y0 = true;
        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_searchGlobal, new at6(this, i, i2, b));
    }

    public final boolean Q(ca7 ca7Var, boolean z) {
        if ((this.j0 != null || this.F0 != null) && ca7Var != null && this.v0 != null && L(ca7Var)) {
            z0();
            try {
                if (this.j0 == null) {
                    tnc tncVar = this.F0;
                    if (tncVar != null) {
                        tncVar.f0();
                    }
                } else if (!z || fp.w() || ca7.R4(this.v0.k) || this.v0.M0() * (1.0f - this.v0.b0) <= 1.0d || !LaunchActivity.H1) {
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
                    this.E1.addListener(new ax4((Object) this, (byte) 22));
                    this.E1.start();
                }
                this.h0 = true;
                ru7.f(this.v0.K1).k(ru7.i2, Integer.valueOf(this.v0.f1()));
                try {
                    fp.b(1);
                    if (!this.H1) {
                        if (jj2.x().A()) {
                            jj2.x().N(w());
                        }
                        fp.z(false);
                    }
                    return true;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return true;
                }
            } catch (Exception e2) {
                lf4.g(e2, true);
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
    
        lf4.f(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x0125, code lost:
    
        if (r43.I1 == null) goto L74;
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
    /* JADX WARN: Type inference failed for: r2v55, types: [ca7, tnc] */
    /* JADX WARN: Type inference failed for: r2v56 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean R(final ca7 ca7Var) {
        boolean z;
        long j;
        boolean z2;
        File file;
        final File O;
        float f;
        boolean z3;
        boolean z4;
        boolean J3;
        fy fyVar;
        boolean H4;
        boolean z5;
        String str;
        File file2;
        boolean z6;
        boolean h4;
        tnc tncVar;
        PowerManager.WakeLock wakeLock;
        ?? r2;
        tt6 tt6Var;
        TLRPC.TL_inputDocument tL_inputDocument;
        byte[] bArr;
        boolean z7;
        int i = ru7.g2;
        int i2 = ru7.i2;
        if (ca7Var == null) {
            return false;
        }
        h();
        byte b = 1;
        if (!(this.j0 == null && this.F0 == null) && L(ca7Var)) {
            if (this.h0 && ((this.j0 != null || this.F0 != null) && this.v0 != null && L(ca7Var))) {
                try {
                    v0(this.v0);
                    ValueAnimator valueAnimator = this.E1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        this.E1.cancel();
                    }
                    if (ca7.R4(ca7Var.k) || ca7Var.h4()) {
                        this.D1 = 1.0f;
                        m0();
                    } else {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.D1, 1.0f);
                        this.E1 = ofFloat;
                        ofFloat.addUpdateListener(this.F1);
                        this.E1.setDuration(300L);
                        this.E1.start();
                    }
                    tnc tncVar2 = this.j0;
                    if (tncVar2 != null) {
                        tncVar2.g0();
                    } else {
                        tnc tncVar3 = this.F0;
                        if (tncVar3 != null) {
                            tncVar3.g0();
                        }
                    }
                    d(ca7Var);
                    this.h0 = false;
                    ru7.f(this.v0.K1).k(i2, Integer.valueOf(this.v0.f1()));
                    try {
                        fp.b(1);
                        if (!this.H1) {
                            fp.z(true);
                        }
                    } catch (Exception e) {
                        lf4.g(e, true);
                    }
                } catch (Exception e2) {
                    lf4.g(e2, true);
                }
            }
            if (!uma.k(true)) {
                w0(this.s);
            }
            return true;
        }
        if (!ca7Var.O3() && ca7Var.k.media_unread) {
            li7.s1(ca7Var.K1).z3(ca7Var);
        }
        boolean z8 = !this.C0;
        ca7 ca7Var2 = this.v0;
        if (ca7Var2 != null) {
            if ((ca7Var2.J3() && ca7.R4(ca7Var.k)) || ca7Var.h4() || ca7.L4(ca7Var.k)) {
                ca7 ca7Var3 = this.v0;
                if (ca7Var3 != null && ca7Var3.J3() && !this.S0.isEmpty()) {
                    this.I1 = new yt6(this.v0);
                }
                z7 = true;
                if (!this.C0) {
                    this.v0.I5();
                    ru7.f(this.v0.K1).k(i, Integer.valueOf(this.v0.f1()), 0);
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
        String str2 = ca7Var.k.attachPath;
        if (str2 == null || str2.length() <= 0) {
            j = 0;
            z2 = false;
        } else {
            j = 0;
            file = new File(ca7Var.k.attachPath);
            z2 = file.exists();
        }
        file = null;
        if (file != null) {
            O = file;
        } else {
            gf4.H(ca7Var.K1);
            O = gf4.O(ca7Var.k, false, true);
        }
        if (uma.w0) {
            if (ca7Var.J3() || ca7Var.h4()) {
                f = 0.0f;
            } else {
                f = 0.0f;
                if (ca7.L4(ca7Var.k)) {
                }
            }
            if (!ca7Var.S5() && !fi3.B(ca7Var.A0())) {
                z3 = true;
                if (O == file && !(z2 = O.exists()) && !z3) {
                    gf4.H(ca7Var.K1).Z(ca7Var.F0(), ca7Var, 0, ca7Var.S5() ? 2 : 0);
                    this.B0 = true;
                    this.h0 = false;
                    this.E0 = null;
                    this.v0 = ca7Var;
                    if (b()) {
                        try {
                            a.b.startService(new Intent(a.b, (Class<?>) MusicPlayerService.class));
                        } catch (Throwable th) {
                            lf4.f(th);
                        }
                    } else {
                        a.b.stopService(new Intent(a.b, (Class<?>) MusicPlayerService.class));
                    }
                    ru7.f(this.v0.K1).k(i2, Integer.valueOf(this.v0.f1()));
                    return true;
                }
                z4 = z2;
                this.B0 = false;
                J3 = ca7Var.J3();
                int i3 = ca7Var.K1;
                if (J3) {
                    g(i3);
                } else {
                    f(i3);
                }
                fyVar = this.M0;
                if (fyVar != null) {
                    this.N0 = false;
                    fyVar.setDrawingReady(false);
                }
                H4 = ca7Var.H4();
                z5 = z;
                if (!ca7Var.h4() || H4) {
                    File file3 = file;
                    gf4.H(ca7Var.K1).e0(ca7Var.F0(), true);
                    this.G0 = false;
                    if (H4) {
                        str = "tg://";
                        file2 = O;
                    } else {
                        str = "tg://";
                        file2 = O;
                        if (ca7Var.k.peer_id.channel_id != j || ca7Var.b0 > 0.1f) {
                            z6 = false;
                            int[] iArr = (H4 || ca7Var.M0() > 30.0d) ? null : new int[]{1};
                            if (!z5) {
                                m();
                            }
                            tnc tncVar4 = new tnc();
                            this.F0 = tncVar4;
                            tncVar4.r0(false);
                            int i4 = this.n0 + 1;
                            this.n0 = i4;
                            final File file4 = file2;
                            String str3 = str;
                            this.F0.K = new kt6(this, i4, ca7Var, iArr, z6);
                            this.Q0 = false;
                            if (this.I0 == null || !li7.s1(ca7Var.K1).t2(ca7Var.A0(), ca7Var.r1)) {
                                s0(null);
                            } else {
                                TextureView textureView = this.H0;
                                if (textureView != null) {
                                    this.F0.z0(textureView);
                                }
                            }
                            if (z4) {
                                if (!ca7Var.z0 && file4 != file3) {
                                    final byte b2 = 0;
                                    am.f3(new Runnable() { // from class: et6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b3 = b2;
                                            File file5 = file4;
                                            ca7 ca7Var4 = ca7Var;
                                            switch (b3) {
                                                case 0:
                                                    ConcurrentHashMap concurrentHashMap = MediaController.J1;
                                                    ru7.f(ca7Var4.K1).k(ru7.a2, gf4.s(null, ca7Var4.F0()), file5);
                                                    break;
                                                default:
                                                    ConcurrentHashMap concurrentHashMap2 = MediaController.J1;
                                                    ru7.f(ca7Var4.K1).k(ru7.a2, gf4.s(null, ca7Var4.F0()), file5);
                                                    break;
                                            }
                                        }
                                    });
                                }
                                this.F0.i0(Uri.fromFile(file4), "other");
                            } else {
                                try {
                                    int G = gf4.H(ca7Var.K1).G(ca7Var);
                                    TLRPC.Document F0 = ca7Var.F0();
                                    StringBuilder sb = new StringBuilder("?account=");
                                    sb.append(ca7Var.K1);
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
                                    sb.append(URLEncoder.encode(gf4.C(F0), "UTF-8"));
                                    sb.append("&reference=");
                                    byte[] bArr2 = F0.file_reference;
                                    if (bArr2 == null) {
                                        bArr2 = new byte[0];
                                    }
                                    sb.append(Utilities.f(bArr2));
                                    this.F0.i0(Uri.parse(str3 + ca7Var.T0() + sb.toString()), "other");
                                } catch (Exception e3) {
                                    lf4.f(e3);
                                }
                            }
                            h4 = ca7Var.h4();
                            tnc tncVar5 = this.F0;
                            if (h4) {
                                tncVar5.w0(this.M ? 0 : 3);
                                if (Math.abs(this.q0 - 1.0f) > 0.001f) {
                                    this.F0.u0(Math.round(this.q0 * 10.0f) / 10.0f);
                                }
                                float f2 = ca7Var.c0;
                                if (f2 >= f) {
                                    this.u0 = f2;
                                    ca7Var.b0 = f2;
                                    ca7Var.c0 = -1.0f;
                                }
                            } else {
                                tncVar5.w0(3);
                            }
                        }
                    }
                    z6 = true;
                    if (H4) {
                    }
                    if (!z5) {
                    }
                    tnc tncVar42 = new tnc();
                    this.F0 = tncVar42;
                    tncVar42.r0(false);
                    int i42 = this.n0 + 1;
                    this.n0 = i42;
                    final File file42 = file2;
                    String str32 = str;
                    this.F0.K = new kt6(this, i42, ca7Var, iArr, z6);
                    this.Q0 = false;
                    if (this.I0 == null) {
                    }
                    s0(null);
                    if (z4) {
                    }
                    h4 = ca7Var.h4();
                    tnc tncVar52 = this.F0;
                    if (h4) {
                    }
                } else {
                    n();
                    try {
                        tnc tncVar6 = new tnc();
                        this.j0 = tncVar6;
                        int i5 = this.n0 + 1;
                        this.n0 = i5;
                        tncVar6.K = new jt6(this, i5, ca7Var, b);
                        tncVar6.L = new rrf((byte) 21);
                        if (z4) {
                            if (!ca7Var.z0 && O != file) {
                                final byte b3 = 1;
                                am.f3(new Runnable() { // from class: et6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        File file5 = O;
                                        ca7 ca7Var4 = ca7Var;
                                        switch (b32) {
                                            case 0:
                                                ConcurrentHashMap concurrentHashMap = MediaController.J1;
                                                ru7.f(ca7Var4.K1).k(ru7.a2, gf4.s(null, ca7Var4.F0()), file5);
                                                break;
                                            default:
                                                ConcurrentHashMap concurrentHashMap2 = MediaController.J1;
                                                ru7.f(ca7Var4.K1).k(ru7.a2, gf4.s(null, ca7Var4.F0()), file5);
                                                break;
                                        }
                                    }
                                });
                            }
                            this.j0.i0(Uri.fromFile(O), "other");
                            this.m0 = false;
                        } else {
                            int G2 = gf4.H(ca7Var.K1).G(ca7Var);
                            TLRPC.Document F02 = ca7Var.F0();
                            StringBuilder sb2 = new StringBuilder("?account=");
                            sb2.append(ca7Var.K1);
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
                            sb2.append(URLEncoder.encode(gf4.C(F02), "UTF-8"));
                            sb2.append("&reference=");
                            byte[] bArr3 = F02.file_reference;
                            if (bArr3 == null) {
                                bArr3 = new byte[0];
                            }
                            sb2.append(Utilities.f(bArr3));
                            this.j0.i0(Uri.parse("tg://" + ca7Var.T0() + sb2.toString()), "other");
                            this.m0 = true;
                        }
                        if (ca7Var.P4()) {
                            String T0 = ca7Var.T0();
                            if (T0 != null && ca7Var.M0() >= 300.0d) {
                                float f3 = a.b.getSharedPreferences("media_saved_pos", 0).getFloat(T0, -1.0f);
                                if (f3 > f && f3 < 0.99f) {
                                    this.u0 = f3;
                                    ca7Var.b0 = f3;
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
                                lf4.f(e4);
                            }
                            String T02 = ca7Var.T0();
                            if (!TextUtils.isEmpty(T02) && ca7Var.M0() >= 600.0d) {
                                float f4 = a.b.getSharedPreferences("media_saved_pos", 0).getFloat(T02, -1.0f);
                                if (f4 > f && f4 < 0.999f) {
                                    this.u0 = f4;
                                    ca7Var.b0 = f4;
                                }
                                this.o0 = T02;
                                if (Math.abs(this.r0 - 1.0f) > 0.001f) {
                                    this.j0.u0(Math.round(this.r0 * 10.0f) / 10.0f);
                                }
                            }
                        }
                        float f5 = ca7Var.c0;
                        if (f5 >= f) {
                            this.u0 = f5;
                            ca7Var.b0 = f5;
                            ca7Var.c0 = -1.0f;
                        }
                        if (!ca7Var.J3() || ca7Var.F0() == null || fi3.B(ca7Var.A0())) {
                            tt6 tt6Var2 = this.x0;
                            if (tt6Var2 != null) {
                                tt6Var2.a();
                                this.x0 = null;
                            }
                        } else {
                            tt6 tt6Var3 = this.x0;
                            if (tt6Var3 != null) {
                                if (tt6Var3.a != ca7Var.K1) {
                                    tt6Var3.a();
                                }
                                TLRPC.Document F03 = ca7Var.F0();
                                tL_inputDocument = new TLRPC.TL_inputDocument();
                                tL_inputDocument.id = F03.id;
                                tL_inputDocument.access_hash = F03.access_hash;
                                bArr = F03.file_reference;
                                tL_inputDocument.file_reference = bArr;
                                if (bArr == null) {
                                    tL_inputDocument.file_reference = new byte[0];
                                }
                                tt6 tt6Var4 = this.x0;
                                am.r(tt6Var4.e);
                                if (tL_inputDocument.id == j) {
                                    tL_inputDocument = null;
                                }
                                tt6Var4.b = tL_inputDocument;
                                tt6Var4.c = -9223372036854775807L;
                                tt6Var4.d.clear();
                            }
                            this.x0 = new tt6(ca7Var.K1);
                            TLRPC.Document F032 = ca7Var.F0();
                            tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_inputDocument.id = F032.id;
                            tL_inputDocument.access_hash = F032.access_hash;
                            bArr = F032.file_reference;
                            tL_inputDocument.file_reference = bArr;
                            if (bArr == null) {
                            }
                            tt6 tt6Var42 = this.x0;
                            am.r(tt6Var42.e);
                            if (tL_inputDocument.id == j) {
                            }
                            tt6Var42.b = tL_inputDocument;
                            tt6Var42.c = -9223372036854775807L;
                            tt6Var42.d.clear();
                        }
                        a94 a94Var = this.j0.d;
                        if (a94Var != null && (tt6Var = this.x0) != null) {
                            a94Var.y(new st6(tt6Var, a94Var));
                        }
                        this.j0.w0(this.M ? 0 : 3);
                        this.j0.g0();
                        if (ca7Var.P4()) {
                            this.D1 = 1.0f;
                            m0();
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
                        lf4.f(e5);
                        ru7 f6 = ru7.f(ca7Var.K1);
                        ca7 ca7Var4 = this.v0;
                        f6.k(i2, Integer.valueOf(ca7Var4 != null ? ca7Var4.f1() : 0));
                        if (this.j0 == null) {
                            return false;
                        }
                        tt6 tt6Var5 = this.x0;
                        if (tt6Var5 != null) {
                            tt6Var5.a();
                            r2 = 0;
                            this.x0 = null;
                        } else {
                            r2 = 0;
                        }
                        this.j0.l0();
                        this.j0 = r2;
                        jwb.N1(this.v0);
                        this.h0 = false;
                        this.v0 = r2;
                        this.B0 = false;
                        return false;
                    }
                }
                d(ca7Var);
                m0();
                this.h0 = false;
                this.v0 = ca7Var;
                if (!uma.k(true)) {
                    w0(this.s);
                }
                if (!a.x && (wakeLock = this.d) != null && !wakeLock.isHeld() && !this.v0.P4()) {
                    this.v0.h4();
                }
                v0(this.v0);
                ru7.f(ca7Var.K1).k(ru7.j2, ca7Var, ca7Var2);
                tncVar = this.F0;
                if (tncVar == null) {
                    try {
                        if (this.v0.b0 != f) {
                            long U = tncVar.U();
                            if (U == -9223372036854775807L) {
                                U = ((long) this.v0.M0()) * 1000;
                            }
                            ca7 ca7Var5 = this.v0;
                            int i6 = (int) (U * ca7Var5.b0);
                            int i7 = ca7Var5.d0;
                            if (i7 != 0) {
                                ca7Var5.d0 = 0;
                                i6 = i7;
                            }
                            this.F0.o0(i6);
                        }
                    } catch (Exception e6) {
                        ca7 ca7Var6 = this.v0;
                        ca7Var6.b0 = f;
                        ca7Var6.i0 = 0;
                        ru7.f(ca7Var.K1).k(i, Integer.valueOf(this.v0.f1()), 0);
                        lf4.f(e6);
                    }
                    this.F0.g0();
                } else {
                    tnc tncVar7 = this.j0;
                    if (tncVar7 != null) {
                        try {
                            if (this.v0.b0 != 0.0f) {
                                long U2 = tncVar7.U();
                                if (U2 == -9223372036854775807L) {
                                    U2 = ((long) this.v0.M0()) * 1000;
                                }
                                long j2 = (int) (U2 * this.v0.b0);
                                this.j0.o0(j2);
                                if (!this.H1) {
                                    fp.x(j2);
                                }
                            }
                        } catch (Exception e7) {
                            this.v0.I5();
                            ru7.f(ca7Var.K1).k(i, Integer.valueOf(this.v0.f1()), 0);
                            lf4.f(e7);
                        }
                    }
                }
                if (b()) {
                    a.b.stopService(new Intent(a.b, (Class<?>) MusicPlayerService.class));
                } else {
                    try {
                        a.b.startService(new Intent(a.b, (Class<?>) MusicPlayerService.class));
                    } catch (Throwable th2) {
                        lf4.f(th2);
                    }
                }
                fp.b(1);
                if (!this.H1) {
                    if (jj2.x().A()) {
                        jj2.x().N(w());
                    }
                    fp.z(true);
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
        J3 = ca7Var.J3();
        int i32 = ca7Var.K1;
        if (J3) {
        }
        fyVar = this.M0;
        if (fyVar != null) {
        }
        H4 = ca7Var.H4();
        z5 = z;
        if (ca7Var.h4()) {
        }
        File file32 = file;
        gf4.H(ca7Var.K1).e0(ca7Var.F0(), true);
        this.G0 = false;
        if (H4) {
        }
        z6 = true;
        if (H4) {
        }
        if (!z5) {
        }
        tnc tncVar422 = new tnc();
        this.F0 = tncVar422;
        tncVar422.r0(false);
        int i422 = this.n0 + 1;
        this.n0 = i422;
        final File file422 = file2;
        String str322 = str;
        this.F0.K = new kt6(this, i422, ca7Var, iArr, z6);
        this.Q0 = false;
        if (this.I0 == null) {
        }
        s0(null);
        if (z4) {
        }
        h4 = ca7Var.h4();
        tnc tncVar522 = this.F0;
        if (h4) {
        }
        d(ca7Var);
        m0();
        this.h0 = false;
        this.v0 = ca7Var;
        if (!uma.k(true)) {
        }
        if (!a.x) {
            this.v0.h4();
        }
        v0(this.v0);
        ru7.f(ca7Var.K1).k(ru7.j2, ca7Var, ca7Var2);
        tncVar = this.F0;
        if (tncVar == null) {
        }
        if (b()) {
        }
        fp.b(1);
        if (!this.H1) {
        }
        return true;
    }

    public final void S(int i) {
        int i2 = this.V0;
        if (i2 >= 0) {
            ArrayList arrayList = this.S0;
            if (i2 < arrayList.size()) {
                this.V0 = i;
                this.C0 = true;
                ca7 ca7Var = (ca7) arrayList.get(i);
                if (this.v0 != null && !L(ca7Var)) {
                    this.v0.I5();
                }
                R(ca7Var);
            }
        }
    }

    public final void T(boolean z) {
        int i;
        ArrayList arrayList = uma.I0 ? this.U0 : this.S0;
        if (z && (((i = uma.N0) == 2 || (i == 1 && arrayList.size() == 1)) && !this.W0)) {
            l(false, false, false, false);
            int i2 = this.V0;
            if (i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            ca7 ca7Var = (ca7) arrayList.get(this.V0);
            ca7Var.b0 = 0.0f;
            ca7Var.i0 = 0;
            R(ca7Var);
            return;
        }
        if (!D0(this.R0 != null ? !uma.J0 : uma.J0 ? 1 : -1, arrayList) || !z || uma.N0 != 0 || this.W0) {
            int i3 = this.V0;
            if (i3 < 0 || i3 >= arrayList.size()) {
                return;
            }
            ca7 ca7Var2 = this.v0;
            if (ca7Var2 != null) {
                ca7Var2.I5();
            }
            this.C0 = true;
            R((ca7) arrayList.get(this.V0));
            return;
        }
        if (this.j0 != null) {
            tt6 tt6Var = this.x0;
            if (tt6Var != null) {
                tt6Var.a();
                this.x0 = null;
            }
            try {
                this.j0.l0();
            } catch (Exception e) {
                lf4.g(e, true);
            }
            this.j0 = null;
            jwb.N1(this.v0);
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
                lf4.g(e2, true);
            }
            am.r(this.d1);
            gf4.H(this.v0.K1).b0(this.v0.F0(), true, false);
        }
        z0();
        this.h0 = true;
        ca7 ca7Var3 = this.v0;
        ca7Var3.b0 = 0.0f;
        ca7Var3.i0 = 0;
        ru7.f(ca7Var3.K1).k(ru7.g2, Integer.valueOf(this.v0.f1()), 0);
        ru7.f(this.v0.K1).k(ru7.i2, Integer.valueOf(this.v0.f1()));
    }

    public final void U() {
        int i;
        ArrayList arrayList = uma.I0 ? this.U0 : this.S0;
        if (arrayList.isEmpty() || (i = this.V0) < 0 || i >= arrayList.size()) {
            return;
        }
        ca7 ca7Var = (ca7) arrayList.get(this.V0);
        if (ca7Var.i0 > 10) {
            g0(ca7Var, 0.0f);
            return;
        }
        D0(this.R0 != null ? !uma.J0 : uma.J0 ? -1 : 1, arrayList);
        if (this.V0 < arrayList.size()) {
            this.C0 = true;
            R((ca7) arrayList.get(this.V0));
        }
    }

    public final void V(boolean z) {
        if (D()) {
            C0(false);
            return;
        }
        if (!z) {
            if (this.e1 == null || D()) {
                B0(2, 0, false, false);
                return;
            }
            return;
        }
        int currentAccount = this.s.getCurrentAccount();
        long a = this.s.a();
        hw1 hw1Var = this.s;
        ca7 ca7Var = hw1Var.m4;
        int classGuid = hw1Var.getClassGuid();
        hw1 hw1Var2 = this.s;
        tca Y6 = hw1Var2 != null ? hw1Var2.Y6() : null;
        hw1 hw1Var3 = this.s;
        long k7 = hw1Var3 != null ? hw1Var3.k7() : 0L;
        hw1 hw1Var4 = this.s;
        x0(currentAccount, a, null, ca7Var, null, classGuid, false, Y6, k7, hw1Var4 != null ? hw1Var4.y5 : null);
    }

    public final boolean W() {
        t30 t30Var = this.B1;
        if (t30Var != null) {
            File file = (File) t30Var.b;
            Set set = b80.a;
            String absolutePath = file.getAbsolutePath();
            if (absolutePath != null) {
                b80.a.remove(absolutePath);
            }
            file.delete();
            Y();
            return true;
        }
        b40 b40Var = this.w1;
        if (b40Var == null || !b40Var.b()) {
            return false;
        }
        this.w1 = null;
        if (!b40Var.a()) {
            b40Var.b.q();
            b40Var.h = true;
        }
        Y();
        return true;
    }

    public final void X(boolean z) {
        boolean z2 = this.W;
        h10 h10Var = this.a;
        if (!z) {
            if (z2) {
                pw7.p0.abandonAudioFocus(h10Var);
                this.W = false;
                return;
            }
            return;
        }
        if (!z2 && uma.A0 && pw7.p0.requestAudioFocus(h10Var, 3, 2) == 1) {
            this.W = true;
        }
    }

    public final void Y() {
        this.e1 = null;
        this.h1 = null;
        this.y1 = false;
        this.z1 = false;
        this.A1 = false;
        this.B1 = null;
        this.C1 = null;
        this.s1 = (byte) 0;
    }

    public final boolean Z() {
        int i;
        ca7 ca7Var;
        yt6 yt6Var = this.I1;
        if (yt6Var != null) {
            ca7 ca7Var2 = yt6Var.a;
            this.I1 = null;
            ArrayList arrayList = uma.I0 ? this.U0 : this.S0;
            if (arrayList != null && (i = this.V0) >= 0 && i < arrayList.size() && (ca7Var = (ca7) arrayList.get(this.V0)) != null && ca7.B0(ca7Var.k) == ca7.B0(ca7Var2.k) && ca7Var.f1() == ca7Var2.f1()) {
                this.C0 = false;
                float f = yt6Var.b;
                ca7Var.c0 = f;
                ca7Var.b0 = f;
                ca7Var.d0 = yt6Var.c;
                ca7Var.i0 = yt6Var.d;
                R(ca7Var);
                Q(ca7Var, false);
                return true;
            }
        }
        return false;
    }

    public final void a() {
        ca7 ca7Var;
        ArrayList arrayList = this.S0;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        ArrayList arrayList3 = this.U0;
        arrayList3.clear();
        int i = this.V0;
        if (i < 0 || i >= arrayList.size()) {
            ca7Var = null;
        } else {
            ca7Var = (ca7) arrayList.get(this.V0);
            arrayList2.remove(this.V0);
        }
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            int nextInt = Utilities.b.nextInt(arrayList2.size());
            arrayList3.add((ca7) arrayList2.get(nextInt));
            arrayList2.remove(nextInt);
        }
        if (ca7Var != null) {
            arrayList3.add(ca7Var);
            this.V0 = arrayList3.size() - 1;
        }
    }

    public final void a0() {
        ca7 ca7Var;
        tnc tncVar = this.j0;
        if (tncVar == null || (ca7Var = this.v0) == null || this.h0) {
            return;
        }
        if (tncVar.d == null || tncVar.M != 2) {
            tncVar.g0();
        } else {
            l(false, false, false, false);
            R(ca7Var);
        }
    }

    public final boolean b() {
        ca7 ca7Var = this.v0;
        if (ca7Var != null) {
            return ((!ca7Var.J3() && !ca7.R4(this.v0.k) && !this.v0.h4()) || this.v0.S4() || this.v0.g4()) ? false : true;
        }
        return false;
    }

    public final void c(ca7 ca7Var) {
        if (ca7Var == null || this.c0.isEmpty()) {
            return;
        }
        for (int i = 0; i < this.c0.size(); i++) {
            au6 au6Var = (au6) this.c0.get(i);
            ca7 ca7Var2 = au6Var.a;
            if (ca7Var2.T(ca7Var) && ca7Var2.K1 == ca7Var.K1) {
                if (i == 0) {
                    synchronized (this.b) {
                        au6Var.b.V = true;
                    }
                    return;
                } else {
                    this.a0.remove((au6) this.c0.remove(i));
                    e(true);
                    return;
                }
            }
        }
    }

    public final void d(ca7 ca7Var) {
        int requestAudioFocus;
        byte b = (ca7.R4(ca7Var.k) || ca7Var.h4()) ? this.M ? (byte) 3 : (byte) 2 : (byte) 1;
        if (this.V != b) {
            this.V = b;
            if (b == 3) {
                requestAudioFocus = pw7.p0.requestAudioFocus(this, 0, 1);
            } else {
                requestAudioFocus = pw7.p0.requestAudioFocus(this, 3, (b != 2 || uma.B0) ? 1 : 3);
            }
            if (requestAudioFocus == 1) {
                this.Y = (byte) 2;
            }
        }
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        gi7 gi7Var;
        ca7 ca7Var;
        ArrayList arrayList;
        int indexOf;
        int i3 = 0;
        if (i == ru7.a2 || i == ru7.T1) {
            String str = (String) objArr[0];
            ca7 ca7Var2 = this.v0;
            if (ca7Var2 != null && ca7Var2.K1 == i2 && gf4.s(null, ca7Var2.F0()).equals(str)) {
                if (this.B0) {
                    this.C0 = true;
                    R(this.v0);
                    return;
                } else {
                    if (this.E0 == null) {
                        try {
                            gf4.H(djc.t0);
                            this.E0 = o10.a(gf4.O(this.v0.k, false, true));
                            return;
                        } catch (Exception e) {
                            lf4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
            }
            return;
        }
        if (i == ru7.v) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            long longValue = ((Long) objArr[1]).longValue();
            ArrayList arrayList2 = (ArrayList) objArr[0];
            ca7 ca7Var3 = this.v0;
            if (ca7Var3 != null && longValue == ca7Var3.k.peer_id.channel_id && arrayList2.contains(Integer.valueOf(ca7Var3.f1()))) {
                l(true, true, false, false);
            }
            ArrayList arrayList3 = this.f0;
            if (arrayList3 == null || arrayList3.isEmpty() || longValue != ((ca7) this.f0.get(0)).k.peer_id.channel_id) {
                return;
            }
            while (i3 < arrayList2.size()) {
                Integer num = (Integer) arrayList2.get(i3);
                ca7 ca7Var4 = (ca7) this.g0.get(num.intValue());
                this.g0.remove(num.intValue());
                if (ca7Var4 != null) {
                    this.f0.remove(ca7Var4);
                }
                i3++;
            }
            return;
        }
        if (i == ru7.g0) {
            long longValue2 = ((Long) objArr[0]).longValue();
            ca7 ca7Var5 = this.v0;
            if (ca7Var5 == null || ca7.B0(ca7Var5.k) != longValue2) {
                return;
            }
            l(false, true, false, false);
            return;
        }
        int i4 = ru7.M0;
        int[] iArr = this.c1;
        HashMap hashMap = this.T0;
        ArrayList arrayList4 = this.S0;
        if (i == i4) {
            long longValue3 = ((Long) objArr[0]).longValue();
            long longValue4 = ((Long) objArr[3]).longValue();
            ca7 ca7Var6 = this.v0;
            if (ca7Var6 != null && ca7Var6.J3() && ca7.B0(this.v0.k) == longValue3 && this.b1 == longValue4 && !this.v0.r1) {
                ArrayList arrayList5 = (ArrayList) objArr[1];
                ArrayList arrayList6 = (ArrayList) objArr[2];
                arrayList4.addAll(0, arrayList5);
                arrayList4.addAll(arrayList6);
                int size = arrayList4.size();
                for (int i5 = 0; i5 < size; i5++) {
                    ca7 ca7Var7 = (ca7) arrayList4.get(i5);
                    hashMap.put(Integer.valueOf(ca7Var7.f1()), ca7Var7);
                    iArr[0] = Math.min(iArr[0], ca7Var7.f1());
                }
                t0();
                if (uma.I0) {
                    a();
                } else {
                    ca7 ca7Var8 = this.v0;
                    if (ca7Var8 != null && (indexOf = arrayList4.indexOf(ca7Var8)) >= 0) {
                        this.V0 = indexOf;
                    }
                }
                this.a1 = ConnectionsManager.generateClassGuid();
                return;
            }
            return;
        }
        int i6 = ru7.X;
        int i7 = ru7.N0;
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
                ca7 ca7Var9 = (ca7) arrayList7.get(i9);
                if (!ca7Var9.S4() && !hashMap.containsKey(Integer.valueOf(ca7Var9.f1()))) {
                    i8++;
                    arrayList4.add(0, ca7Var9);
                    hashMap.put(Integer.valueOf(ca7Var9.f1()), ca7Var9);
                    iArr[c] = Math.min(iArr[c], ca7Var9.f1());
                }
            }
            t0();
            int indexOf2 = arrayList4.indexOf(this.v0);
            if (indexOf2 >= 0) {
                this.V0 = indexOf2;
            }
            this.Y0 = false;
            if (uma.I0) {
                a();
            }
            if (i8 != 0) {
                ru7.f(this.v0.K1).k(i7, Integer.valueOf(i8));
                return;
            }
            return;
        }
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue() || (arrayList = this.f0) == null || arrayList.isEmpty() || ((Long) objArr[0]).longValue() != ca7.B0(((ca7) this.f0.get(0)).k)) {
                return;
            }
            ArrayList arrayList8 = (ArrayList) objArr[1];
            while (i3 < arrayList8.size()) {
                ca7 ca7Var10 = (ca7) arrayList8.get(i3);
                if ((ca7.R4(ca7Var10.k) || ca7Var10.h4()) && !ca7Var10.S4() && !ca7Var10.g4() && (!this.e0 || (ca7Var10.k.media_unread && !ca7Var10.O3()))) {
                    this.f0.add(ca7Var10);
                    this.g0.put(ca7Var10.f1(), ca7Var10);
                }
                i3++;
            }
            return;
        }
        if (i == ru7.M4) {
            tnc tncVar = (tnc) objArr[0];
            if (this.F0 == tncVar || this.j0 == tncVar) {
                return;
            }
            ca7 ca7Var11 = this.v0;
            if (ca7Var11 != null && I(ca7Var11) && !H() && (ca7Var11.J3() || ca7.R4(ca7Var11.k))) {
                this.i0 = true;
            }
            Q(ca7Var11, true);
            return;
        }
        if (i == ru7.X3 && (gi7Var = this.R0) != null && objArr[0] == gi7Var) {
            int size2 = gi7Var.c.size() - arrayList4.size();
            arrayList4.clear();
            arrayList4.addAll(this.R0.c);
            t0();
            if (uma.I0) {
                a();
            } else {
                ca7 ca7Var12 = this.v0;
                if (ca7Var12 != null) {
                    int indexOf3 = arrayList4.indexOf(ca7Var12);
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
                            R((ca7) arrayList4.get(0));
                        }
                    }
                }
            }
            if (size2 == 0 || (ca7Var = this.v0) == null) {
                return;
            }
            ru7.f(ca7Var.K1).k(i7, Integer.valueOf(size2));
        }
    }

    public final void e(boolean z) {
        au6 au6Var;
        if (this.a0.isEmpty()) {
            au6Var = null;
            this.b0 = null;
        } else {
            au6Var = (au6) this.a0.get(0);
            this.b0 = au6Var;
        }
        if (au6Var != null || z) {
            if (VideoEncodingService.e == null) {
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) VideoEncodingService.class));
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            }
            if (z) {
                au6 au6Var2 = y().b0;
                VideoEncodingService videoEncodingService = VideoEncodingService.e;
                if (videoEncodingService.b != au6Var2) {
                    if (au6Var2 != null) {
                        videoEncodingService.a(au6Var2);
                    } else {
                        videoEncodingService.stopSelf();
                    }
                }
            }
        }
    }

    public final void f(int i) {
        int i2;
        File O;
        us3 q = us3.q(i);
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
        ArrayList arrayList = uma.I0 ? this.U0 : this.S0;
        if (arrayList == null || arrayList.size() < 2) {
            return;
        }
        boolean z = this.R0 != null ? !uma.J0 : uma.J0;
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
        ca7 ca7Var = (ca7) arrayList.get(i2);
        File file = null;
        if (!TextUtils.isEmpty(ca7Var.k.attachPath)) {
            File file2 = new File(ca7Var.k.attachPath);
            if (file2.exists()) {
                file = file2;
            }
        }
        if (file != null) {
            O = file;
        } else {
            gf4.H(i);
            O = gf4.O(ca7Var.k, false, true);
        }
        O.exists();
        if (O == file || O.exists() || !ca7Var.J3()) {
            return;
        }
        gf4.H(i).Z(ca7Var.F0(), ca7Var, 0, ca7.T5(ca7Var.k) ? 2 : 0);
    }

    public final boolean f0(ca7 ca7Var, boolean z, boolean z2, boolean z3) {
        wmc wmcVar = ca7Var != null ? ca7Var.r0 : null;
        if (ca7Var != null && wmcVar != null) {
            ArrayList arrayList = this.c0;
            if (z) {
                if (arrayList.isEmpty()) {
                    new File(ca7Var.k.attachPath).delete();
                }
            }
            au6 au6Var = new au6();
            au6Var.a = ca7Var;
            au6Var.c = ca7Var.K1;
            au6Var.b = wmcVar;
            au6Var.d = z3;
            arrayList.add(au6Var);
            if (z2) {
                this.a0.add(au6Var);
                e(false);
            }
            if (arrayList.size() == 1) {
                y0();
            }
            return true;
        }
        return false;
    }

    public final void g(int i) {
        File O;
        ArrayList arrayList = this.f0;
        if (arrayList != null) {
            if (arrayList.size() >= 2) {
                ca7 ca7Var = (ca7) this.f0.get(1);
                String str = ca7Var.k.attachPath;
                File file = null;
                if (str != null && str.length() > 0) {
                    File file2 = new File(ca7Var.k.attachPath);
                    if (file2.exists()) {
                        file = file2;
                    }
                }
                if (file != null) {
                    O = file;
                } else {
                    gf4.H(i);
                    O = gf4.O(ca7Var.k, false, true);
                }
                O.exists();
                if (O == file || O.exists()) {
                    return;
                }
                gf4.H(i).Z(ca7Var.F0(), ca7Var, 0, ca7.T5(ca7Var.k) ? 2 : 0);
            }
        }
    }

    public final void g0(ca7 ca7Var, float f) {
        ca7 ca7Var2 = this.v0;
        if ((this.j0 == null && this.F0 == null) || ca7Var == null || ca7Var2 == null || !L(ca7Var)) {
            return;
        }
        try {
            tnc tncVar = this.j0;
            if (tncVar != null) {
                long U = tncVar.U();
                if (U == -9223372036854775807L) {
                    this.u0 = f;
                } else {
                    ca7Var2.b0 = f;
                    long j = (int) (U * f);
                    this.j0.p0(j, false);
                    ca7Var2.e0 = j;
                    if (!this.H1) {
                        fp.x(j);
                    }
                }
            } else {
                tnc tncVar2 = this.F0;
                if (tncVar2 != null) {
                    tncVar2.o0((long) (tncVar2.U() * f));
                    if (!this.H1) {
                        fp.x((long) (this.F0.U() * f));
                    }
                }
            }
            ru7.f(ca7Var.K1).k(ru7.k2, Integer.valueOf(ca7Var2.f1()), Float.valueOf(f));
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void h() {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            if (Math.abs(currentTimeMillis - L1) >= 5000) {
                AudioManager audioManager = (AudioManager) a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                int i = this.M ? 0 : 3;
                int streamVolume = audioManager.getStreamVolume(i);
                if (streamVolume == 0) {
                    audioManager.adjustStreamVolume(i, streamVolume, 1);
                    L1 = currentTimeMillis;
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void h0(ca7 ca7Var, long j) {
        long j2;
        ca7 ca7Var2 = this.v0;
        if ((this.j0 == null && this.F0 == null) || ca7Var == null) {
            return;
        }
        int i = ca7Var.K1;
        if (ca7Var2 == null || !L(ca7Var)) {
            return;
        }
        try {
            tnc tncVar = this.j0;
            if (tncVar != null) {
                j2 = tncVar.U();
                if (j2 != -9223372036854775807L) {
                    ca7Var2.b0 = Utilities.l(j / j2);
                }
                this.j0.p0(j, false);
                ca7Var2.e0 = j;
                ca7Var2.i0 = (int) (j / 1000);
                if (!this.H1) {
                    fp.x(j);
                }
            } else {
                tnc tncVar2 = this.F0;
                if (tncVar2 != null) {
                    j2 = tncVar2.U();
                    this.F0.o0(j);
                    if (!this.H1) {
                        fp.x(j);
                    }
                } else {
                    j2 = 1;
                }
            }
            if (j2 != 0) {
                ru7.f(i).k(ru7.k2, Integer.valueOf(ca7Var2.f1()), Float.valueOf(Utilities.l(j / j2)));
                if (this.h0) {
                    ru7.f(i).k(ru7.g2, Integer.valueOf(ca7Var2.f1()), Float.valueOf(ca7Var2.b0));
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void i(boolean z) {
        File file;
        b40 b40Var;
        b40 b40Var2;
        if (!this.y1) {
            this.y0 = false;
            this.r = false;
            this.P = false;
            return;
        }
        ys6 ys6Var = this.x1;
        if (ys6Var != null) {
            am.r(ys6Var);
            this.x1 = null;
        }
        boolean a = (z || (b40Var2 = this.w1) == null) ? false : b40Var2.a();
        if (!a && (b40Var = this.w1) != null) {
            b40Var.g = false;
            b40Var.b.b();
        }
        if (a && (file = this.h1) != null) {
            Set set = b80.a;
            String absolutePath = file.getAbsolutePath();
            if (absolutePath != null) {
                b80.a.remove(absolutePath);
            }
        }
        t(!z);
    }

    public final void j() {
        l(true, true, false, false);
        this.E0 = null;
        this.C0 = false;
        for (int i = 0; i < 4; i++) {
            us3 q = us3.q(i);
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
        this.I1 = null;
        this.f0 = null;
        this.g0 = null;
        m();
    }

    public final void j0(boolean z) {
        if (this.M0 == null || this.F0 == null) {
            return;
        }
        wv9 wv9Var = this.I0;
        if (!z) {
            if (wv9Var == null) {
                s0(v());
            }
            if (this.I0 == null || this.M0.getParent() == null) {
                return;
            }
            E();
            this.O0.removeView(this.M0);
            return;
        }
        Bitmap d = wv9Var != null ? wv9Var.a.d() : null;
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
                this.M0.addView(this.J0, b1f.c(-1.0f, -1));
            }
            n();
        }
    }

    public final void k(boolean z, boolean z2) {
        l(z, z2, false, false);
    }

    public final void k0(int i) {
        boolean z = uma.I0;
        if (i == 2) {
            uma.I0 = true;
            uma.J0 = false;
        } else if (i == 1) {
            uma.J0 = true;
            uma.I0 = false;
        } else {
            uma.J0 = false;
            uma.I0 = false;
        }
        MediaController y = y();
        ca7 ca7Var = y.v0;
        if (ca7Var != null && ca7Var.J3()) {
            y.f(y.v0.K1);
        }
        SharedPreferences.Editor edit = li7.e1().edit();
        edit.putBoolean("shuffleMusic", uma.I0);
        edit.putBoolean("playOrderReversed", uma.J0);
        edit.apply();
        boolean z2 = uma.I0;
        if (z != z2) {
            if (z2) {
                a();
                return;
            }
            ca7 ca7Var2 = this.v0;
            if (ca7Var2 != null) {
                int indexOf = this.S0.indexOf(ca7Var2);
                this.V0 = indexOf;
                if (indexOf == -1) {
                    m();
                    l(true, true, false, false);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0242  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        ca7 ca7Var;
        int i = ru7.l2;
        if (z2 && Z()) {
            return;
        }
        boolean z6 = false;
        if (this.j0 != null) {
            tt6 tt6Var = this.x0;
            if (tt6Var != null) {
                tt6Var.a();
                this.x0 = null;
            }
            ValueAnimator valueAnimator = this.E1;
            if (valueAnimator != null) {
                valueAnimator.removeAllUpdateListeners();
                this.E1.cancel();
            }
            if (fp.w() || !this.j0.c0() || (ca7Var = this.v0) == null || ca7.R4(ca7Var.k)) {
                try {
                    this.j0.l0();
                } catch (Exception e) {
                    lf4.g(e, true);
                }
            } else {
                tnc tncVar = this.j0;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.D1, 0.0f);
                ofFloat.addUpdateListener(new el(this, tncVar, (byte) 20));
                ofFloat.addListener(new ax4((Object) tncVar, (byte) 23));
                ofFloat.setDuration(300L);
                ofFloat.start();
            }
            this.j0 = null;
            jwb.N1(this.v0);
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
                ca7 ca7Var2 = this.v0;
                this.w0 = ca7Var2;
                ru7.f(ca7Var2.K1).k(i, this.v0, Boolean.TRUE);
            } else {
                long S = this.F0.S();
                ca7 ca7Var3 = this.v0;
                if (ca7Var3 != null && ca7.L4(ca7Var3.k) && S > 0) {
                    ca7 ca7Var4 = this.v0;
                    ca7Var4.d0 = (int) S;
                    ru7.f(ca7Var4.K1).k(i, this.v0, Boolean.FALSE);
                }
                this.F0.l0();
                this.F0 = null;
            }
            try {
                this.K0.getWindow().clearFlags(128);
            } catch (Exception e2) {
                lf4.g(e2, true);
            }
            if (this.v0 != null && !z4) {
                am.r(this.d1);
                gf4.H(this.v0.K1).b0(this.v0.F0(), true, false);
            }
        }
        z0();
        this.h0 = false;
        ca7 ca7Var5 = this.v0;
        if (ca7Var5 != null) {
            if (this.B0) {
                gf4.H(ca7Var5.K1).g(this.v0.F0());
            }
            ca7 ca7Var6 = this.v0;
            if (z) {
                ca7Var6.I5();
                ru7.f(ca7Var6.K1).k(ru7.g2, Integer.valueOf(this.v0.f1()), 0);
            }
            this.v0 = null;
            this.B0 = false;
            if (z) {
                pw7.p0.abandonAudioFocus(this);
                this.V = (byte) 0;
                ArrayList arrayList = this.f0;
                int i2 = -1;
                if (arrayList != null) {
                    if (!z3 || (i2 = arrayList.indexOf(ca7Var6)) < 0) {
                        this.f0 = null;
                        this.g0 = null;
                    } else {
                        this.f0.remove(i2);
                        this.g0.remove(ca7Var6.f1());
                        if (this.f0.isEmpty()) {
                            this.f0 = null;
                            this.g0 = null;
                        }
                    }
                }
                ArrayList arrayList2 = this.f0;
                if (arrayList2 == null || i2 >= arrayList2.size()) {
                    if ((ca7.R4(ca7Var6.k) || ca7Var6.h4()) && ca7Var6.f1() != 0 && this.M && this.s != null && this.O && uma.k(true)) {
                        this.r = true;
                        int currentAccount = this.s.getCurrentAccount();
                        long a = this.s.a();
                        hw1 hw1Var = this.s;
                        pc7 pc7Var = null;
                        ca7 ca7Var7 = hw1Var.m4;
                        int classGuid = hw1Var.getClassGuid();
                        hw1 hw1Var2 = this.s;
                        tca Y6 = hw1Var2 != null ? hw1Var2.Y6() : null;
                        hw1 hw1Var3 = this.s;
                        long k7 = hw1Var3 != null ? hw1Var3.k7() : 0L;
                        hw1 hw1Var4 = this.s;
                        if (hw1Var4 != null) {
                            pc7Var = hw1Var4.y5;
                        }
                        x0(currentAccount, a, null, ca7Var7, null, classGuid, false, Y6, k7, pc7Var);
                        this.P = true;
                    }
                    z5 = false;
                    ru7.f(ca7Var6.K1).k(ru7.h2, Integer.valueOf(ca7Var6.f1()), Boolean.valueOf(z2));
                    n();
                } else {
                    ca7 ca7Var8 = (ca7) this.f0.get(i2);
                    R(ca7Var8);
                    if (!ca7Var8.h4()) {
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
        if (!z6 && z3 && !uma.k(true)) {
            hw1 hw1Var5 = this.s;
            A0(hw1Var5, z5, z5);
            this.s = hw1Var5;
        }
        if (!z2 || fp.f() == null) {
            return;
        }
        try {
            se1 c = se1.c(fp.f());
            if (c != null) {
                c.b().b(true);
            }
        } catch (Exception e3) {
            lf4.g(e3, true);
        }
    }

    public final void l0(boolean z, float f) {
        float f2;
        String str;
        if (z) {
            if (this.r0 >= 6.0f && f == 1.0f && this.v0 != null) {
                this.j0.f0();
                ca7 ca7Var = this.v0;
                am.g3(new bu(this, ca7Var, ca7Var.b0, (byte) 1), 50L);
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
        tnc tncVar = this.j0;
        if (tncVar != null) {
            tncVar.u0(Math.round(f * 10.0f) / 10.0f);
        } else {
            tnc tncVar2 = this.F0;
            if (tncVar2 != null) {
                tncVar2.u0(Math.round(f * 10.0f) / 10.0f);
            }
        }
        SharedPreferences.Editor putFloat = li7.e1().edit().putFloat(z ? "musicPlaybackSpeed" : "playbackSpeed", f);
        if (z) {
            f2 = this.t0;
            str = "fastMusicPlaybackSpeed";
        } else {
            f2 = this.s0;
            str = "fastPlaybackSpeed";
        }
        putFloat.putFloat(str, f2).commit();
        ru7.e().k(ru7.O4, new Object[0]);
        if (this.H1) {
            return;
        }
        fp.B(f);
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
        this.I1 = null;
    }

    public final void m0() {
        try {
            float f = this.Y != 1 ? 1.0f : 0.2f;
            tnc tncVar = this.j0;
            if (tncVar != null) {
                tncVar.A0(fp.w() ? 0.0f : f * this.D1);
                return;
            }
            tnc tncVar2 = this.F0;
            if (tncVar2 != null) {
                if (fp.w()) {
                    f = 0.0f;
                }
                tncVar2.A0(f);
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void n() {
        wv9 wv9Var = this.I0;
        if (wv9Var != null) {
            this.I0 = null;
            wv9Var.a();
        }
    }

    public final boolean n0(ArrayList arrayList, ca7 ca7Var, long j, boolean z, wt6 wt6Var, long j2) {
        HashMap hashMap;
        ca7 ca7Var2 = this.v0;
        ArrayList arrayList2 = this.S0;
        if (ca7Var2 == ca7Var) {
            int indexOf = arrayList2.indexOf(ca7Var);
            if (indexOf >= 0) {
                this.V0 = indexOf;
            }
            return R(ca7Var);
        }
        this.W0 = !z;
        this.Z0 = j;
        this.C0 = !arrayList2.isEmpty();
        m();
        this.D0 = wt6Var;
        this.b1 = j2;
        boolean z2 = false;
        if (!arrayList.isEmpty() && fi3.B(ca7.B0(((ca7) arrayList.get(0)).k))) {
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
            ca7 ca7Var3 = (ca7) arrayList.get(size);
            if (ca7Var3.J3()) {
                int f1 = ca7Var3.f1();
                if (f1 > 0 || z2) {
                    i = Math.min(i, f1);
                    i2 = Math.max(i2, f1);
                }
                arrayList2.add(ca7Var3);
                hashMap.put(Integer.valueOf(f1), ca7Var3);
            }
            size--;
        }
        t0();
        int indexOf2 = arrayList2.indexOf(ca7Var);
        this.V0 = indexOf2;
        if (indexOf2 == -1) {
            m();
            this.V0 = arrayList2.size();
            arrayList2.add(ca7Var);
            hashMap.put(Integer.valueOf(ca7Var.f1()), ca7Var);
        }
        if (ca7Var.J3() && !ca7Var.r1) {
            if (uma.I0) {
                a();
            }
            if (z) {
                if (this.D0 == null) {
                    final rx6 d0 = rx6.d0(ca7Var.K1);
                    final long B0 = ca7.B0(ca7Var.k);
                    final long j3 = this.b1;
                    final long j4 = i;
                    final long j5 = i2;
                    d0.getMessagesStorage().a.b(new Runnable() { // from class: xw6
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
                            xw6 xw6Var = this;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = new ArrayList();
                            int i3 = 0;
                            while (true) {
                                rx6 rx6Var = rx6.this;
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
                                        SQLiteDatabase sQLiteDatabase = rx6Var.getMessagesStorage().b;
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
                                        lf4.g(e, true);
                                        am.f3(new hz4(rx6Var, j7, arrayList3, arrayList5, j6));
                                    }
                                } else {
                                    arrayList3 = arrayList4;
                                    if (i4 == 0) {
                                        if (fi3.B(j7)) {
                                            SQLiteDatabase sQLiteDatabase2 = rx6Var.getMessagesStorage().b;
                                            Locale locale2 = Locale.US;
                                            sQLiteCursor2 = sQLiteDatabase2.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j7 + " AND +mid > " + j8 + " AND type = 4 ORDER BY date DESC, mid DESC LIMIT 1000", new Object[0]);
                                        } else {
                                            SQLiteDatabase sQLiteDatabase3 = rx6Var.getMessagesStorage().b;
                                            Locale locale3 = Locale.US;
                                            sQLiteCursor2 = sQLiteDatabase3.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j7 + " AND +mid < " + j8 + " AND type = 4 ORDER BY date DESC, mid DESC LIMIT 1000", new Object[0]);
                                        }
                                    } else if (fi3.B(j7)) {
                                        SQLiteDatabase sQLiteDatabase4 = rx6Var.getMessagesStorage().b;
                                        Locale locale4 = Locale.US;
                                        r1 = 0;
                                        sQLiteCursor = sQLiteDatabase4.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j7 + " AND +mid < " + j9 + " AND type = 4 ORDER BY date DESC, mid DESC LIMIT 1000", new Object[0]);
                                        while (sQLiteCursor.next()) {
                                            try {
                                                NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(r1);
                                                if (byteBufferValue != 0) {
                                                    TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r1), r1);
                                                    TLdeserialize.readAttachPath(byteBufferValue, rx6Var.getUserConfig().n);
                                                    byteBufferValue.reuse();
                                                    if (ca7.L3(TLdeserialize)) {
                                                        TLdeserialize.id = sQLiteCursor.intValue(1);
                                                        TLdeserialize.dialog_id = j7;
                                                        z3 = false;
                                                        arrayList6.add(0, new ca7(rx6Var.currentAccount, TLdeserialize, false, true));
                                                    } else {
                                                        z3 = false;
                                                    }
                                                } else {
                                                    z3 = r1;
                                                }
                                                r1 = z3;
                                            } catch (Exception e2) {
                                                e = e2;
                                                lf4.g(e, true);
                                                am.f3(new hz4(rx6Var, j7, arrayList3, arrayList5, j6));
                                            }
                                        }
                                        sQLiteCursor.dispose();
                                        i3 = i4 + 1;
                                        xw6Var = this;
                                        arrayList4 = arrayList3;
                                    } else {
                                        SQLiteDatabase sQLiteDatabase5 = rx6Var.getMessagesStorage().b;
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
                                xw6Var = this;
                                arrayList4 = arrayList3;
                                am.f3(new hz4(rx6Var, j7, arrayList3, arrayList5, j6));
                            }
                            arrayList3 = arrayList4;
                            am.f3(new hz4(rx6Var, j7, arrayList3, arrayList5, j6));
                        }
                    });
                } else {
                    this.a1 = ConnectionsManager.generateClassGuid();
                }
            }
        }
        return R(ca7Var);
    }

    public final void o(t30 t30Var) {
        TLRPC.TL_document tL_document;
        File file = (File) t30Var.b;
        this.h1 = file;
        long j = t30Var.a;
        this.i1 = j;
        byte[] bArr = (byte[]) t30Var.c;
        String str = null;
        F0(file, j, bArr == null ? null : (byte[]) bArr.clone());
        if (this.s1 == 3) {
            this.B1 = t30Var;
            b40 b40Var = this.w1;
            if (b40Var != null) {
                b40Var.b.q();
                b40Var.h = true;
                this.w1 = null;
            }
            X(false);
            i0(false);
            return;
        }
        rx6.d0(this.g1).E1(this.j1, this.k1, null);
        if (this.s1 == 1) {
            gfa f = gfa.f(this.e1, null, file.getAbsolutePath(), this.j1, this.n1, this.o1, null, null, null, null, this.t1, this.u1, 0, this.v1 ? Integer.MAX_VALUE : 0, null, null, false);
            f.R = this.l1;
            f.T = this.m1;
            f.H = this.p1;
            f.K = this.q1;
            f.Q = 0L;
            ifa.B(this.g1).q0(f);
        }
        ru7 f2 = ru7.f(this.g1);
        Integer valueOf = Integer.valueOf(this.f1);
        if (this.s1 == 2) {
            TLRPC.TL_document tL_document2 = this.e1;
            str = file.getAbsolutePath();
            tL_document = tL_document2;
        } else {
            tL_document = null;
        }
        f2.k(ru7.t2, valueOf, tL_document, str);
        t(true);
    }

    public final void o0(boolean z) {
        ep4 ep4Var;
        wv9 wv9Var = this.I0;
        if (wv9Var == null || (ep4Var = wv9Var.a.e) == null || ep4Var.P == z || ep4Var.j == null) {
            return;
        }
        ep4Var.P = z;
        if (z) {
            ep4Var.d();
        }
        AnimatorSet animatorSet = ep4Var.Q;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        ep4Var.Q = animatorSet2;
        animatorSet2.setDuration(150L);
        ep4Var.Q.setInterpolator(r63.f);
        ep4Var.Q.playTogether(ObjectAnimator.ofFloat(ep4Var.j, (Property<dp4, Float>) View.ALPHA, z ? 0.0f : 1.0f), ObjectAnimator.ofFloat(ep4Var.j, (Property<dp4, Float>) View.SCALE_X, z ? 0.8f : 1.0f), ObjectAnimator.ofFloat(ep4Var.j, (Property<dp4, Float>) View.SCALE_Y, z ? 0.8f : 1.0f));
        ep4Var.Q.start();
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        am.f3(new t23((Object) this, i, (byte) 23));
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
        ca7 ca7Var;
        if (this.Q && VoIPService.getSharedInstance() == null) {
            if (sensorEvent.sensor.getType() == 8) {
                if (o21.a) {
                    lf4.b("proximity changed to " + sensorEvent.values[0] + " max value = " + sensorEvent.sensor.getMaximumRange());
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
            boolean z6 = (this.y0 || this.v0 != null || !uma.k(z) || !a.w || this.N || !this.O || this.s == null || this.X) ? false : z;
            boolean z7 = (uma.k(false) && (ca7Var = this.v0) != null && (ca7.R4(ca7Var.k) || this.v0.h4())) ? z : false;
            boolean z8 = this.J;
            boolean z9 = (this.F == 6 || this.w || System.currentTimeMillis() - this.x < 60) ? z : false;
            boolean z10 = (this.M || this.r) ? z : false;
            boolean z11 = ((z9 || z10) && !u() && !VoIPService.isAnyKindOfCallActive() && (z6 || z7) && !PhotoViewer.r0().V0()) ? z : false;
            PowerManager.WakeLock wakeLock = this.d;
            if (wakeLock != null) {
                if (wakeLock.isHeld()) {
                    if (!z11) {
                        if (o21.a) {
                            lf4.b("wake lock releasing (proximityDetected=" + z8 + ", accelerometerDetected=" + z9 + ", alreadyPlaying=" + z10 + ")");
                        }
                        this.d.release();
                    }
                } else if (z11) {
                    if (o21.a) {
                        lf4.b("wake lock acquiring (proximityDetected=" + z8 + ", accelerometerDetected=" + z9 + ", alreadyPlaying=" + z10 + ")");
                    }
                    this.d.acquire();
                }
            }
            if (this.J) {
                if (z11) {
                    if (z6 && this.x1 == null) {
                        if (!this.r) {
                            if (o21.a) {
                                lf4.b("start record");
                            }
                            this.M = z;
                            if (!D()) {
                                hw1 hw1Var = this.s;
                                ArrayList arrayList2 = hw1Var.M6;
                                ws1 ws1Var = hw1Var.a0;
                                if (ws1Var == null || !ws1Var.W0()) {
                                    int size = arrayList2.size() - 1;
                                    while (true) {
                                        if (size >= 0) {
                                            ca7 ca7Var2 = (ca7) arrayList2.get(size);
                                            if ((ca7.R4(ca7Var2.k) || ca7Var2.h4()) && ca7Var2.k.media_unread && !ca7Var2.O3()) {
                                                MediaController y = y();
                                                if (y().R(ca7Var2)) {
                                                    z3 = true;
                                                    arrayList = hw1Var.k6(ca7Var2, true);
                                                } else {
                                                    z3 = true;
                                                    arrayList = null;
                                                }
                                                y.r0(arrayList, z3);
                                            } else {
                                                size--;
                                            }
                                        } else if (hw1Var.getParentActivity() != null && hw1Var.getParentActivity().checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                            hw1Var.getParentActivity().requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 3);
                                        }
                                    }
                                }
                                if (this.M) {
                                    q0();
                                }
                            }
                            this.r = true;
                            this.M = false;
                            V(true);
                            if (this.M) {
                            }
                        }
                    } else if (z7 && !this.M) {
                        if (o21.a) {
                            lf4.b("start listen");
                        }
                        q0();
                        u0(false);
                    }
                    this.F = 0;
                    this.y = 0;
                    this.E = (byte) 0;
                    this.G = 0;
                } else if ((this.f == null || this.h == null) && this.n == null && !VoIPService.isAnyKindOfCallActive()) {
                    if (this.v0 != null && !a.x && z7 && !this.M && !this.y0 && !u()) {
                        if (o21.a) {
                            lf4.b("start listen by proximity only");
                        }
                        q0();
                        u0(false);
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
                        lf4.b("stop record");
                    }
                    V(false);
                    this.r = false;
                    this.P = false;
                } else if (this.M) {
                    if (o21.a) {
                        lf4.b("stop listen");
                    }
                    this.M = false;
                    u0(true);
                    this.P = false;
                }
            }
            if (this.H == j) {
            }
        }
    }

    public final void p0(TextureView textureView, fy fyVar, FrameLayout frameLayout, boolean z) {
        if (textureView != null) {
            if (!z && this.H0 == textureView) {
                if (this.F0 != null && this.I0 == null) {
                    s0(v());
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
            this.N0 = fyVar != null && fyVar.d;
            this.H0 = textureView;
            if (this.I0 == null) {
                this.F0.z0(textureView);
            }
            this.M0 = fyVar;
            this.O0 = frameLayout;
            if (!this.Q0 || fyVar == null) {
                return;
            }
            fyVar.a(this.P0, 0);
        }
    }

    public final void q0() {
        this.M = true;
        AudioManager audioManager = pw7.p0;
        audioManager.setBluetoothScoOn(false);
        audioManager.setSpeakerphoneOn(false);
    }

    public final void r0(ArrayList arrayList, boolean z) {
        ArrayList arrayList2 = arrayList != null ? new ArrayList(arrayList) : null;
        this.f0 = arrayList2;
        if (arrayList2 != null) {
            this.e0 = z;
            this.g0 = new SparseArray();
            for (int i = 0; i < this.f0.size(); i++) {
                ca7 ca7Var = (ca7) this.f0.get(i);
                this.g0.put(ca7Var.f1(), ca7Var);
            }
        }
    }

    public final void s0(Bitmap bitmap) {
        if (this.F0 != null) {
            wv9 wv9Var = this.I0;
            if (wv9Var != null) {
                wv9Var.a.e();
            } else {
                if (this.K0 == null) {
                    return;
                }
                wv9 wv9Var2 = new wv9();
                this.I0 = wv9Var2;
                try {
                    wv9Var2.b = wv9Var2.a.i(this.K0, bitmap, true);
                } catch (Exception e) {
                    lf4.g(e, true);
                }
                if (wv9Var2.b == null) {
                    this.I0 = null;
                    wv9Var2.a();
                    return;
                }
            }
            E();
            this.F0.z0(this.I0.b);
        }
    }

    public final void t(boolean z) {
        File file;
        X(false);
        i0(false);
        b40 b40Var = this.w1;
        if (b40Var != null) {
            b40Var.b.q();
            b40Var.h = true;
            this.w1 = null;
        }
        if (!z && (file = this.h1) != null) {
            Set set = b80.a;
            String absolutePath = file.getAbsolutePath();
            if (absolutePath != null) {
                b80.a.remove(absolutePath);
            }
            this.h1.delete();
        }
        Y();
        this.y0 = false;
        this.r = false;
        this.P = false;
    }

    public final void t0() {
        Collections.sort(this.S0, new ve6((byte) 4));
    }

    public final void u0(boolean z) {
        ca7 ca7Var = this.v0;
        if (ca7Var != null) {
            ru7.f(ca7Var.K1).k(ru7.v2, Boolean.valueOf(this.M));
            tnc tncVar = this.F0;
            if (tncVar != null) {
                tncVar.w0(this.M ? 0 : 3);
                if (z) {
                    Q(this.v0, true);
                    return;
                }
                if (this.F0.S() < 1000) {
                    this.F0.o0(0L);
                }
                this.F0.g0();
                return;
            }
            tnc tncVar2 = this.j0;
            boolean z2 = tncVar2 != null;
            ca7 ca7Var2 = this.v0;
            float f = ca7Var2.b0;
            int i = ca7Var2.j0;
            if (z || tncVar2 == null || !tncVar2.c0() || i * f > 1.0f) {
                ca7Var2.b0 = f;
            } else {
                ca7Var2.b0 = 0.0f;
            }
            l(false, true, false, false);
            R(ca7Var2);
            if (z) {
                if (z2) {
                    am.g3(new jn6((Object) this, (Object) ca7Var2, (byte) 7), 100L);
                } else {
                    Q(ca7Var2, true);
                }
            }
        }
    }

    public final Bitmap v() {
        fy fyVar;
        if (this.H0 != null && (fyVar = this.M0) != null && fyVar.getParent() != null && this.H0.isAvailable()) {
            try {
                return this.H0.getBitmap();
            } catch (Throwable th) {
                lf4.g(th, true);
            }
        }
        return null;
    }

    public final void v0(ca7 ca7Var) {
        synchronized (this.A0) {
            Timer timer = this.z0;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.z0 = null;
                } catch (Exception e) {
                    lf4.g(e, true);
                }
            }
            ca7Var.T0();
            Timer timer2 = new Timer();
            this.z0 = timer2;
            timer2.schedule(new m03(this, ca7Var, (byte) 2), 0L, 17L);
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
    public final oj2 w() {
        FileOutputStream fileOutputStream;
        lj2 lj2Var;
        lj2 lj2Var2;
        ?? r11;
        ca7 ca7Var = this.v0;
        FileOutputStream fileOutputStream2 = null;
        String str = null;
        if (ca7Var != null) {
            ?? r2 = 1;
            r2 = 1;
            String z1 = ca7Var.z1(true);
            String x1 = this.v0.x1(true);
            TLRPC.Document F0 = this.v0.F0();
            if (this.v0.h4() || ca7.L4(this.v0.k) || this.v0.J3()) {
                ca7 ca7Var2 = this.v0;
                File file = (!ca7Var2.y0 || ca7Var2.k == null) ? null : new File(this.v0.k.attachPath);
                if (file == null || !file.exists()) {
                    gf4.H(this.v0.K1);
                    file = gf4.O(this.v0.k, false, true);
                }
                if (file != null && file.exists()) {
                    String u1 = this.v0.u1();
                    Uri parse = Uri.parse("file://" + file.getAbsolutePath());
                    ty6 ty6Var = new ty6(0);
                    o10 o10Var = this.E0;
                    if (o10Var != null) {
                        if (!TextUtils.isEmpty(o10Var.c)) {
                            ty6Var.b("com.google.android.gms.cast.metadata.TITLE", this.E0.c);
                        }
                        if (!TextUtils.isEmpty(this.E0.d)) {
                            ty6Var.b("com.google.android.gms.cast.metadata.ARTIST", this.E0.d);
                        }
                        if (!TextUtils.isEmpty(this.E0.f)) {
                            ty6Var.b("com.google.android.gms.cast.metadata.ALBUM_TITLE", this.E0.f);
                        }
                        if (!TextUtils.isEmpty(this.E0.e)) {
                            ty6Var.b("com.google.android.gms.cast.metadata.ALBUM_ARTIST", this.E0.e);
                        }
                        if (!TextUtils.isEmpty(this.E0.m)) {
                            ty6Var.b("com.google.android.gms.cast.metadata.COMPOSER", this.E0.m);
                        }
                        short s = this.E0.k;
                        Bundle bundle = ty6Var.b;
                        if (s != 0) {
                            r11 = "com.google.android.gms.cast.metadata.DISC_NUMBER";
                            ty6.c(2, "com.google.android.gms.cast.metadata.DISC_NUMBER");
                            bundle.putInt("com.google.android.gms.cast.metadata.DISC_NUMBER", s);
                        }
                        short s2 = this.E0.j;
                        FileOutputStream fileOutputStream3 = r11;
                        if (s2 != 0) {
                            ty6.c(2, "com.google.android.gms.cast.metadata.TRACK_NUMBER");
                            bundle.putInt("com.google.android.gms.cast.metadata.TRACK_NUMBER", s2);
                            fileOutputStream3 = "com.google.android.gms.cast.metadata.TRACK_NUMBER";
                        }
                        o10 o10Var2 = this.E0;
                        if (o10Var2.o != null) {
                            File file2 = o10Var2.q;
                            if (file2 == null || !file2.exists()) {
                                file2 = kgb.w(djc.t0, "jpg");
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
                                                lf4.g(e, true);
                                                fileOutputStream3 = fileOutputStream;
                                            }
                                        } catch (Exception e2) {
                                            e = e2;
                                            lf4.g(e, true);
                                            if (fileOutputStream != null) {
                                                try {
                                                    fileOutputStream.close();
                                                } catch (Exception e3) {
                                                    lf4.g(e3, true);
                                                }
                                            }
                                            file2 = null;
                                            fileOutputStream3 = fileOutputStream;
                                            r2 = this.E0;
                                            r2.q = file2;
                                            if (file2 != null) {
                                                x27 x27Var = (x27) jj2.x().b;
                                                lj2Var = (lj2) x27Var.b;
                                                if (lj2Var != null) {
                                                }
                                                str = "/file" + Utilities.c.nextLong();
                                                lj2Var2 = (lj2) x27Var.b;
                                                if (lj2Var2 == null) {
                                                }
                                                lj2Var2.k(file2, str);
                                                ty6Var.a.add(new h6d(Uri.parse(lj2.i(lj2.h(), str)), 0, 0));
                                            }
                                            mj2 mj2Var = new mj2(u1, parse, "/player_" + this.v0.f1());
                                            mj2Var.e = z1;
                                            mj2Var.f = x1;
                                            mj2Var.h = ty6Var;
                                            return new oj2(new nj2(mj2Var));
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        fileOutputStream2 = fileOutputStream3;
                                        if (fileOutputStream2 != null) {
                                            try {
                                                fileOutputStream2.close();
                                            } catch (Exception e4) {
                                                lf4.g(e4, r2);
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
                                x27 x27Var2 = (x27) jj2.x().b;
                                lj2Var = (lj2) x27Var2.b;
                                if (lj2Var != null) {
                                    Pair pair = lj2Var.i;
                                    if ((pair == null ? null : (File) pair.second) != null) {
                                        if (TextUtils.equals((pair == null ? null : (File) pair.second).getAbsolutePath(), file2.getAbsolutePath())) {
                                            Pair pair2 = ((lj2) x27Var2.b).i;
                                            if (pair2 != null) {
                                                str = (String) pair2.first;
                                            }
                                            ty6Var.a.add(new h6d(Uri.parse(lj2.i(lj2.h(), str)), 0, 0));
                                        }
                                    }
                                }
                                str = "/file" + Utilities.c.nextLong();
                                lj2Var2 = (lj2) x27Var2.b;
                                if (lj2Var2 == null) {
                                    lj2Var2 = new lj2();
                                    x27Var2.b = lj2Var2;
                                }
                                lj2Var2.k(file2, str);
                                ty6Var.a.add(new h6d(Uri.parse(lj2.i(lj2.h(), str)), 0, 0));
                            }
                        }
                    }
                    mj2 mj2Var2 = new mj2(u1, parse, "/player_" + this.v0.f1());
                    mj2Var2.e = z1;
                    mj2Var2.f = x1;
                    mj2Var2.h = ty6Var;
                    return new oj2(new nj2(mj2Var2));
                }
            }
            tnc tncVar = this.F0;
            if (tncVar != null) {
                return tncVar.Q(xz6.p(new StringBuilder(), F0 != null ? F0.id : this.v0.f1(), ""), z1, x1);
            }
            tnc tncVar2 = this.j0;
            if (tncVar2 != null) {
                return tncVar2.Q(xz6.p(new StringBuilder(), F0 != null ? F0.id : this.v0.f1(), ""), z1, x1);
            }
        }
        return null;
    }

    public final void w0(hw1 hw1Var) {
        if (hw1Var != null) {
            if ((this.f == null && this.n == null) || this.e == null) {
                return;
            }
            if (!uma.k(false)) {
                ca7 ca7Var = this.v0;
                if (ca7Var == null) {
                    return;
                }
                if (!ca7.R4(ca7Var.k) && !this.v0.h4()) {
                    return;
                }
            }
            this.s = hw1Var;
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
            Utilities.e.b(new xs6(this, (byte) 3));
            this.Q = true;
        }
    }

    public final void x0(int i, long j, ca7 ca7Var, ca7 ca7Var2, TL_stories.StoryItem storyItem, int i2, boolean z, tca tcaVar, long j2, pc7 pc7Var) {
        ca7 ca7Var3 = this.v0;
        boolean z2 = (ca7Var3 == null || !I(ca7Var3) || H()) ? false : true;
        this.y0 = z;
        X(true);
        try {
            this.L0.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (this.y1 && !W()) {
            am.f3(new dv2(i, i2, (byte) 5));
            return;
        }
        this.y1 = true;
        this.z1 = false;
        this.A1 = false;
        this.g1 = i;
        this.f1 = i2;
        this.j1 = j;
        this.l1 = j2;
        this.m1 = pc7Var;
        this.k1 = ca7Var2 == null ? 0L : ca7.c2(i, ca7Var2.k, false, false);
        this.n1 = ca7Var;
        this.o1 = ca7Var2;
        this.p1 = storyItem;
        this.q1 = tcaVar;
        this.h1 = null;
        this.i1 = 0L;
        this.s1 = (byte) 0;
        ys6 ys6Var = new ys6(this, i, j, i2, (byte) 0);
        this.x1 = ys6Var;
        am.g3(ys6Var, z2 ? 500L : 50L);
    }

    public final void y0() {
        if (this.c0.isEmpty()) {
            return;
        }
        au6 au6Var = (au6) this.c0.get(0);
        wmc wmcVar = au6Var.b;
        synchronized (this.b) {
            if (wmcVar != null) {
                wmcVar.V = false;
            }
        }
        new Thread(new s76(au6Var, (byte) 21)).start();
    }

    public final float z(boolean z) {
        return z ? this.r0 : this.q0;
    }

    public final void z0() {
        synchronized (this.A0) {
            Timer timer = this.z0;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.z0 = null;
                } catch (Exception e) {
                    lf4.g(e, true);
                }
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
