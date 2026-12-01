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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public class MediaController implements AudioManager.OnAudioFocusChangeListener, kr7, SensorEventListener {
    public static final ConcurrentHashMap W1 = new ConcurrentHashMap();
    public static volatile MediaController X1;
    public static long Y1;
    public static boolean Z1;
    public boolean B0;
    public boolean C0;
    public byte C1;
    public sr6 D0;
    public boolean D1;
    public byte E;
    public r00 E0;
    public int E1;
    public int F;
    public rkc F0;
    public boolean F1;
    public int G;
    public boolean G0;
    public e30 G1;
    public long H;
    public TextureView H0;
    public lq6 H1;
    public et9 I0;
    public boolean I1;
    public boolean J;
    public ImageView J0;
    public boolean J1;
    public boolean K;
    public LaunchActivity K0;
    public boolean K1;
    public ViewGroup L0;
    public w20 L1;
    public boolean M;
    public hx M0;
    public jq6 M1;
    public boolean N;
    public boolean N0;
    public final zp3 N1;
    public boolean O;
    public FrameLayout O0;
    public final zp3 O1;
    public boolean P;
    public float P0;
    public boolean Q;
    public boolean Q0;
    public float Q1;
    public float R;
    public ag7 R0;
    public ValueAnimator R1;
    public rv T1;
    public boolean U1;
    public byte V;
    public int V0;
    public ur6 V1;
    public boolean W;
    public boolean W0;
    public boolean X;
    public boolean Y0;
    public boolean Z;
    public long Z0;
    public final k00 a;
    public int a1;
    public wr6 b0;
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
    public la7 q1;
    public boolean r;
    public z77 r1;
    public ov1 s;
    public z77 s1;
    public TL_stories.StoryItem t1;
    public float u0;
    public y9a u1;
    public z77 v0;
    public boolean w;
    public z77 w0;
    public long w1;
    public long x;
    public pr6 x0;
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
    public rkc j0 = null;
    public rkc k0 = null;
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
    public final cr6 d1 = new cr6(this);
    public int h1 = -1;
    public short[] v1 = new short[1024];
    public final Object x1 = new Object();
    public final ArrayList y1 = new ArrayList();
    public int A1 = 1280;
    public char B1 = 48000;
    public final lv3 P1 = new lv3(this, 26);
    public final me0 S1 = new me0(this, 8);

    public MediaController() {
        byte b = 1;
        this.a = new k00(this, b);
        zp3 zp3Var = new zp3("recordQueue");
        this.N1 = zp3Var;
        zp3Var.setPriority(10);
        zp3 zp3Var2 = new zp3("fileEncodingQueue");
        this.O1 = zp3Var2;
        zp3Var2.setPriority(10);
        zp3Var.c(new hq6(this, (byte) 0));
        Utilities.e.c(new hq6(this, b));
        this.z1 = ByteBuffer.allocateDirect(1920);
        gl.d3(new hq6(this, (byte) 2));
    }

    public static int C(String str) {
        int i;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(str);
            i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(20));
        } catch (Exception e) {
            zd4.g(e, true);
            i = 0;
        }
        try {
            mediaMetadataRetriever.release();
        } catch (Throwable th) {
            zd4.g(th, true);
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
                                zd4.g(e, true);
                                return true;
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e3) {
                zd4.g(e3, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    zd4.g(e4, true);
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
                                    zd4.g(e, true);
                                    return true;
                                }
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e3) {
                zd4.g(e3, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    zd4.g(e4, true);
                }
            }
            throw th;
        }
    }

    public static void M0(File file, File file2, OutputStream outputStream, boolean[] zArr) {
        String n = zo8.n(file2.length(), "<?xpacket begin=\"\ufeff\" id=\"W5M0MpCehiHzreSzNTczkc9d\"?><x:xmpmeta xmlns:x=\"adobe:ns:meta/\"><rdf:RDF xmlns:rdf=\"http://www.w3.org/1999/02/22-rdf-syntax-ns#\"><rdf:Description rdf:about=\"\" xmlns:GCamera=\"http://ns.google.com/photos/1.0/camera/\" xmlns:Container=\"http://ns.google.com/photos/1.0/container/\" xmlns:Item=\"http://ns.google.com/photos/1.0/container/item/\" GCamera:MotionPhoto=\"1\" GCamera:MotionPhotoVersion=\"1\" GCamera:MotionPhotoPresentationTimestampUs=\"0\"><Container:Directory><rdf:Seq><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"image/jpeg\" Item:Semantic=\"Primary\" Item:Length=\"0\" Item:Padding=\"0\"/></rdf:li><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"video/mp4\" Item:Semantic=\"MotionPhoto\" Item:Length=\"", "\" Item:Padding=\"0\"/></rdf:li></rdf:Seq></Container:Directory></rdf:Description></rdf:RDF></x:xmpmeta><?xpacket end=\"w\"?>");
        byte[] bytes = "http://ns.adobe.com/xap/1.0/\u0000".getBytes("UTF-8");
        byte[] bytes2 = n.getBytes("UTF-8");
        int length = bytes.length + bytes2.length + 2;
        if (length > 65535) {
            dt3.e(nm9.j(length, "XMP segment too large: "));
            return;
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            int read = fileInputStream.read();
            int read2 = fileInputStream.read();
            if (read != 255 || read2 != 216) {
                throw new IOException("Not a JPEG: " + file);
            }
            outputStream.write(or7.d4);
            outputStream.write(or7.s3);
            outputStream.write(or7.d4);
            outputStream.write(or7.B3);
            outputStream.write((length >> 8) & or7.d4);
            outputStream.write(length & or7.d4);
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
            gl.d3(new wj6((byte) 2));
        } else {
            nw4.a().b(0);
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
                int C = (int) (((int) psb.C(f, 2000.0f, 1000.0f, 1.13f)) / (921600.0f / (i5 * i4)));
                return i3 >= C ? min : min > i6 ? i6 : Math.max(min, C);
            }
            i6 = 2600000;
        }
        f = 1.0f;
        int min2 = (int) (((int) (i3 / Math.min(i / i4, i2 / i5))) * f2);
        int C2 = (int) (((int) psb.C(f, 2000.0f, 1000.0f, 1.13f)) / (921600.0f / (i5 * i4)));
        if (i3 >= C2) {
        }
    }

    public static native boolean cropOpusFile(String str, String str2, long j, long j2);

    public static void f0(String str, String str2, Context context, vhc vhcVar) {
        hd hdVar;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || context == null) {
            return;
        }
        File file = new File(str);
        File file2 = new File(str2);
        if (!file.exists() || !file2.exists()) {
            g0(str, context, 0, null, null, vhcVar);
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
            hdVar2.m(ue6.M0(2131748525, null));
            hdVar2.setCanceledOnTouchOutside(false);
            hdVar2.setCancelable(true);
            hdVar2.setOnCancelListener(new oo1(zArr, (byte) 3));
            gl.e3(new nq6(zArr2, hdVar2, b), 250L);
            hdVar = hdVar2;
        } catch (Exception e) {
            zd4.g(e, true);
            hdVar = null;
        }
        new Thread(new jc7(file, file2, zArr, vhcVar, hdVar, zArr2)).start();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void g0(String str, Context context, int i, String str2, String str3, vhc vhcVar) {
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
                                hdVar2.m(ue6.M0(2131748525, null));
                                hdVar2.setCanceledOnTouchOutside(false);
                                hdVar2.setCancelable(true);
                                hdVar2.setOnCancelListener(new oo1(zArr, (byte) 2));
                                gl.e3(new nq6(zArr2, hdVar2, b), 250L);
                                hdVar = hdVar2;
                            } catch (Exception e) {
                                zd4.g(e, true);
                            }
                            new Thread(new g94(i, file, str2, hdVar, zArr, str3, vhcVar, zArr2)).start();
                            return;
                        }
                        hdVar = null;
                        new Thread(new g94(i, file, str2, hdVar, zArr, str3, vhcVar, zArr2)).start();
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
            String E = ud4.E(file);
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
            zd4.g(e, true);
            return null;
        }
    }

    public static void i0(Context context, k5 k5Var, ArrayList arrayList, oi7 oi7Var) {
        if (arrayList.isEmpty()) {
            return;
        }
        nr6 nr6Var = new nr6();
        nr6Var.d = new HashMap();
        nr6Var.a = k5Var;
        nr6Var.c = arrayList;
        nr6Var.s = oi7Var;
        nr6Var.w = ((z77) arrayList.get(0)).I3();
        int i = k5Var.a;
        or7.f(i).a(nr6Var, or7.Y1);
        or7.f(i).a(nr6Var, or7.X1);
        or7.f(i).a(nr6Var, or7.Z1);
        hd hdVar = new hd(2, PhotoViewer.r0().V0() ? new d73() : null, context);
        nr6Var.b = hdVar;
        hdVar.m(ue6.M0(2131748525, null));
        hdVar.setCancelable(true);
        hdVar.I = true;
        hdVar.setOnCancelListener(new os0(nr6Var, (byte) 13));
        gl.e3(new mr6(nr6Var, (byte) 1), 250L);
        new Thread(new mr6(nr6Var, (byte) 2)).start();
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
        if (wja.r0 && !k1f.d("android.permission.BLUETOOTH_CONNECT")) {
            wja.r0 = false;
            wja.x();
        }
        if (!(audioManager.isBluetoothScoAvailableOffCall() && wja.r0) && z) {
            return;
        }
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter != null) {
            try {
            } catch (SecurityException unused) {
                return;
            } catch (Throwable th) {
                zd4.g(th, true);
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
    
        zd4.g(r0, true);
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
                String r = ud4.r(y(uri));
                if (r == null) {
                    int p = wja.p();
                    wja.x();
                    Locale locale = Locale.US;
                    r = p + "." + str;
                }
                file = gl.g1();
                try {
                    file.mkdirs();
                    if (!gl.H1(Uri.fromFile(file), 0)) {
                        int i3 = 0;
                        do {
                            File g1 = gl.g1();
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
                                    if (gl.H1(null, ((Integer) r8.invoke(fileInputStream.getFD(), null)).intValue())) {
                                        try {
                                            inputStream.close();
                                        } catch (Exception e) {
                                            zd4.g(e, true);
                                        }
                                        if (j > 0) {
                                        }
                                    }
                                } catch (Throwable th2) {
                                    zd4.g(th2, true);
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
                                                    zd4.g(e2, true);
                                                }
                                                try {
                                                    r8.close();
                                                } catch (Exception e3) {
                                                    zd4.g(e3, true);
                                                }
                                                if (j > 0) {
                                                }
                                            }
                                        }
                                    } catch (Exception e4) {
                                        e = e4;
                                        i2 = i;
                                        zd4.g(e, true);
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                            } catch (Exception e5) {
                                                zd4.g(e5, true);
                                            }
                                        }
                                        if (r8 != 0) {
                                            try {
                                                r8.close();
                                            } catch (Exception e6) {
                                                zd4.g(e6, true);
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
                                                zd4.g(e7, true);
                                            }
                                        }
                                        if (fileOutputStream != null) {
                                            try {
                                                fileOutputStream.close();
                                            } catch (Exception e8) {
                                                zd4.g(e8, true);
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
            zd4.g(e13, true);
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
            zd4.g(e, true);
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
            for (AudioDeviceInfo audioDeviceInfo : pt7.p0.getDevices(2)) {
                int type = audioDeviceInfo.getType();
                if ((type == 8 || type == 7 || type == 26 || type == 27 || type == 4 || type == 3) && audioDeviceInfo.isSink()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            zd4.g(e, true);
            return false;
        }
    }

    public static boolean v0(int i) {
        tm0 tm0Var = lnd.b;
        tm0Var.a();
        if (!tm0Var.d) {
            return !fg7.s1(i).l4.s0.f;
        }
        tm0Var.a();
        return tm0Var.e;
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
                    zd4.g(e, true);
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
            zd4.g(e3, true);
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

    public final void A0(ov1 ov1Var) {
        if (ov1Var != null) {
            if ((this.f == null && this.n == null) || this.e == null) {
                return;
            }
            if (!wja.k(false)) {
                z77 z77Var = this.v0;
                if (z77Var == null) {
                    return;
                }
                if (!z77.Q4(z77Var.k) && !this.v0.g4()) {
                    return;
                }
            }
            this.s = ov1Var;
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
            Utilities.e.c(new hq6(this, (byte) 4));
            this.Q = true;
        }
    }

    public final long B(z77 z77Var) {
        z77 z77Var2 = this.v0;
        if ((this.j0 != null || this.F0 != null) && z77Var != null && z77Var2 != null && K(z77Var)) {
            try {
                rkc rkcVar = this.j0;
                if (rkcVar != null) {
                    return rkcVar.S();
                }
                rkc rkcVar2 = this.F0;
                if (rkcVar2 != null) {
                    return rkcVar2.S();
                }
            } catch (Exception unused) {
            }
        }
        return -1L;
    }

    public final void B0(int i, long j, z77 z77Var, z77 z77Var2, TL_stories.StoryItem storyItem, int i2, boolean z, y9a y9aVar, long j2, la7 la7Var) {
        z77 z77Var3 = this.v0;
        boolean z2 = (z77Var3 == null || !H(z77Var3) || G()) ? false : true;
        this.y0 = z;
        b0(true);
        try {
            this.L0.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (this.I1 && !a0()) {
            gl.d3(new cu2(i, i2, (byte) 5));
            return;
        }
        if (!v0(i)) {
            if (r11.a) {
                zd4.b("AudioRecorder legacy selected: account=" + i + ", dialog=" + j + ", guid=" + i2);
            }
            jq6 jq6Var = new jq6(this, i, i2, j, j2, la7Var, z77Var2, z77Var, storyItem, y9aVar);
            this.M1 = jq6Var;
            this.N1.d(jq6Var, z2 ? 500L : 50L);
            return;
        }
        this.I1 = true;
        this.J1 = false;
        this.K1 = false;
        this.i1 = i;
        this.h1 = i2;
        this.n1 = j;
        this.p1 = j2;
        this.q1 = la7Var;
        this.o1 = z77Var2 == null ? 0L : z77.b2(i, z77Var2.k, false, false);
        this.r1 = z77Var;
        this.s1 = z77Var2;
        this.t1 = storyItem;
        this.u1 = y9aVar;
        this.j1 = null;
        this.k1 = null;
        this.l1 = 0L;
        this.m1 = 0;
        this.w1 = 0L;
        this.C1 = (byte) 0;
        lq6 lq6Var = new lq6(this, i, j, i2, (byte) 0);
        this.H1 = lq6Var;
        gl.e3(lq6Var, z2 ? 500L : 50L);
    }

    public final void C0() {
        if (this.c0.isEmpty()) {
            return;
        }
        wr6 wr6Var = (wr6) this.c0.get(0);
        vjc vjcVar = wr6Var.b;
        synchronized (this.b) {
            if (vjcVar != null) {
                vjcVar.V = false;
            }
        }
        new Thread(new f96(wr6Var, (byte) 19)).start();
    }

    public final boolean D() {
        ArrayList arrayList;
        z77 z77Var = this.v0;
        return z77Var == null || !(z77.Q4(z77Var.k) || this.v0.g4()) || (arrayList = this.f0) == null || arrayList.size() <= 1 || !this.f0.contains(this.v0) || this.f0.indexOf(this.v0) >= this.f0.size() - 1;
    }

    public final void D0() {
        synchronized (this.A0) {
            Timer timer = this.z0;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.z0 = null;
                } catch (Exception e) {
                    zd4.g(e, true);
                }
            }
        }
    }

    public final void E() {
        ImageView imageView = this.J0;
        if (imageView != null) {
            gl.C2(imageView);
            this.J0.setImageDrawable(null);
            this.J0 = null;
        }
    }

    public final void E0(ov1 ov1Var, boolean z, boolean z2) {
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
        if ((this.f == null && this.n == null) || this.e == null || this.s != ov1Var) {
            return;
        }
        this.s = null;
        this.Q = false;
        this.w = false;
        this.J = false;
        this.r = false;
        this.M = false;
        Utilities.e.c(new hq6(this, (byte) 3));
        PowerManager.WakeLock wakeLock = this.d;
        if (wakeLock == null || !wakeLock.isHeld()) {
            return;
        }
        this.d.release();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F0(final int i, final int i2, final boolean z, final boolean z2) {
        e30 e30Var;
        if (!this.I1) {
            jq6 jq6Var = this.M1;
            zp3 zp3Var = this.N1;
            if (jq6Var != null) {
                zp3Var.a(jq6Var);
                this.M1 = null;
            }
            zp3Var.c(new Runnable() { // from class: vq6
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
                        zd4.g(e, true);
                        if (mediaController.k1 != null) {
                            if (r11.a) {
                                zd4.d("delete voice file");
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
                    gl.d3(new vw1(mediaController, b2, (byte) 4));
                }
            });
            return;
        }
        w20 w20Var = this.L1;
        if (w20Var != null) {
            this.L1 = null;
            if (i == 0) {
                u(false);
                return;
            }
            this.C1 = i;
            this.D1 = z;
            this.E1 = i2;
            this.F1 = z2;
            p(w20Var);
            return;
        }
        if (this.J1) {
            if (this.C1 == 3) {
                this.C1 = i;
                this.D1 = z;
                this.E1 = i2;
                this.F1 = z2;
                if (i == 0) {
                    e30 e30Var2 = this.G1;
                    if (e30Var2 != null) {
                        e30Var2.g = false;
                        e30Var2.b.b();
                    }
                    u(false);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2 && (e30Var = this.G1) != null && e30Var.b()) {
            this.y0 = false;
            this.r = false;
            this.P = false;
            return;
        }
        lq6 lq6Var = this.H1;
        if (lq6Var != null) {
            gl.r(lq6Var);
            this.H1 = null;
        }
        this.J1 = true;
        this.C1 = i;
        this.D1 = z;
        this.E1 = i2;
        this.F1 = z2;
        e30 e30Var3 = this.G1;
        if (e30Var3 == null) {
            u(false);
        } else {
            r30 r30Var = e30Var3.b;
            if (i == 0) {
                e30Var3.g = false;
                r30Var.b();
                u(false);
            } else {
                e30Var3.g = true;
                r30Var.getClass();
                r30.q();
                int i3 = r30Var.e().a;
                if (e30Var3.g && (i3 == 3 || i3 == 5)) {
                    e30Var3.g = false;
                    r30Var.h();
                }
            }
        }
        try {
            this.L0.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        final int i4 = this.i1;
        final int i5 = this.h1;
        gl.d3(new Runnable() { // from class: kq6
            @Override // java.lang.Runnable
            public final void run() {
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                or7.f(i4).k(or7.n2, Integer.valueOf(i5), Integer.valueOf(i == 2 ? 1 : 0));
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
            d70.b(mediaController.k1);
            File file2 = mediaController.k1;
            if (file2 != null) {
                file2.delete();
            }
            mediaController.b0(false);
        } else {
            final TLRPC.TL_document tL_document = this.g1;
            final File file3 = this.j1;
            if (r11.a) {
                zd4.b("stop recording internal filename " + this.k1.getPath());
            }
            mediaController = this;
            mediaController.O1.c(new Runnable() { // from class: oq6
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
            zd4.g(e, true);
        }
        mediaController.g1 = null;
        mediaController.j1 = null;
        mediaController.k1 = null;
        mediaController.y0 = false;
        mediaController.r = false;
        mediaController.P = false;
    }

    public final boolean H(z77 z77Var) {
        z77 z77Var2;
        boolean z;
        if (z77Var != null && z77Var.j2) {
            return false;
        }
        if ((this.j0 == null && this.F0 == null) || z77Var == null || (z77Var2 = this.v0) == null) {
            return false;
        }
        long j = z77Var2.T;
        if (j != 0 && j == z77Var.T) {
            z = this.B0;
        } else {
            if (!K(z77Var)) {
                return false;
            }
            z = this.B0;
        }
        return !z;
    }

    public final void H0(boolean z) {
        if (!this.I1) {
            this.N1.c(new iq6(this, z, r1));
            return;
        }
        this.K1 = z;
        e30 e30Var = this.G1;
        if (e30Var != null) {
            if (e30Var.b()) {
                b0(true);
                l0(true);
            }
            e30 e30Var2 = this.G1;
            r30 r30Var = e30Var2.b;
            r30Var.getClass();
            r30.q();
            int i = r30Var.e().a;
            if (i == 6) {
                e30Var2.i = !e30Var2.i;
                return;
            }
            e30Var2.i = false;
            if (i == 3) {
                e30Var2.b.n();
                return;
            }
            if (i == 5) {
                r30 r30Var2 = e30Var2.b;
                r30Var2.getClass();
                r30.q();
                if (r30Var2.G == 5) {
                    r30Var2.h.b("resume requested: trim=" + r30Var2.r + ".." + r30Var2.s + ", sourceDurationMs=" + r30Var2.j());
                    r30Var2.p();
                    r30Var2.s(6);
                    p30 p30Var = r30Var2.z;
                    if (p30Var == null) {
                        r30Var2.g(new IllegalStateException("Output generation is missing"));
                        return;
                    }
                    long j = r30Var2.r;
                    long j2 = r30Var2.s;
                    r1 = j2 >= r30.r(r30Var2.p) ? (byte) 1 : (byte) 0;
                    r30Var2.k(1);
                    long j3 = ((j2 - j) * 48000) / 1000;
                    r30Var2.p = j3;
                    r30Var2.r = 0L;
                    r30Var2.s = r30.r(j3);
                    r30Var2.d();
                    r30Var2.h.b("resume prefix selected: source=" + p30Var.b.getName() + ", trim=" + j + ".." + j2);
                    File file = p30Var.b;
                    if (r1 != 0) {
                        j2 = -1;
                    }
                    r30Var2.u(j, j2, file);
                }
            }
        }
    }

    public final boolean I() {
        return (this.M1 == null && this.H1 == null && this.g1 == null) ? false : true;
    }

    public final boolean I0(int i, ArrayList arrayList) {
        z77 z77Var;
        int i2;
        z77 z77Var2;
        int i3 = this.V0;
        boolean z = ConnectionsManager.getInstance(dgc.t0).getConnectionState() == 2;
        this.V0 += i;
        if (z) {
            while (this.V0 < arrayList.size() && (i2 = this.V0) >= 0 && ((z77Var2 = (z77) arrayList.get(i2)) == null || !z77Var2.z0)) {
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
                    z77Var = (z77) arrayList.get(i5);
                    if (z77Var == null && z77Var.z0) {
                        break;
                    }
                    this.V0 += i;
                } else {
                    if (i5 < i3) {
                        break;
                    }
                    z77Var = (z77) arrayList.get(i5);
                    if (z77Var == null) {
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
        e30 e30Var = this.G1;
        return e30Var != null && e30Var.b();
    }

    public final void J0() {
        z77 z77Var = this.v0;
        if (z77Var != null && G() && this.i0 && (z77.Q4(z77Var.k) || z77Var.I3())) {
            V(z77Var);
        }
        this.i0 = false;
    }

    public final boolean K(z77 z77Var) {
        z77 z77Var2 = this.v0;
        if (z77Var2 != null && z77.B0(z77Var2.k) == z77.B0(z77Var.k) && this.v0.e1() == z77Var.e1()) {
            if ((this.v0.T == 0) == (z77Var.T == 0)) {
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

    public final void L0(z77 z77Var, int[] iArr, boolean z, boolean z2, int i) {
        z77 z77Var2;
        if (this.F0 != null) {
            if (i == 4 || i == 1) {
                try {
                    this.K0.getWindow().clearFlags(128);
                } catch (Exception e) {
                    zd4.g(e, true);
                }
            } else {
                try {
                    this.K0.getWindow().addFlags(128);
                } catch (Exception e2) {
                    zd4.g(e2, true);
                }
            }
            cr6 cr6Var = this.d1;
            if (i == 3) {
                this.G0 = true;
                z77 z77Var3 = this.v0;
                if (z77Var3 != null && (z77.K4(z77Var3.k) || this.v0.g4())) {
                    gl.r(cr6Var);
                    ud4.H(z77Var.K1).b0(this.v0.F0(), true, false);
                }
                this.Q0 = true;
                return;
            }
            if (i == 2) {
                if (!z2 || (z77Var2 = this.v0) == null) {
                    return;
                }
                if (z77.K4(z77Var2.k) || this.v0.g4()) {
                    if (this.G0) {
                        cr6Var.run();
                        return;
                    } else {
                        gl.e3(cr6Var, 1000L);
                        return;
                    }
                }
                return;
            }
            if (this.F0.c0() && i == 4) {
                z77 z77Var4 = this.v0;
                if (z77Var4 == null || !z77.K4(z77Var4.k) || z || (iArr != null && iArr[0] >= 4)) {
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
            zq6 zq6Var = new zq6(ud4.A(1), System.currentTimeMillis() + "_" + ud4.s(null, tL_document));
            if (joinOpusFiles(file.getAbsolutePath(), file2.getAbsolutePath(), zq6Var.getAbsolutePath())) {
                file2.delete();
                if (file2 == this.k1) {
                    this.k1 = zq6Var;
                }
                file2 = zq6Var;
            }
            file.delete();
            if (file == this.j1) {
                this.j1 = null;
            }
        }
        return file2;
    }

    public final void N(final int i, final int i2, long j, long j2, la7 la7Var, z77 z77Var, z77 z77Var2, TL_stories.StoryItem storyItem, y9a y9aVar) {
        String absolutePath;
        final byte b = 0;
        if (this.f1 != null) {
            gl.d3(new Runnable(this) { // from class: mq6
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
                            or7.f(i4).k(or7.m2, Integer.valueOf(i3));
                            break;
                        case 1:
                            ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                            mediaController.M1 = null;
                            or7.f(i4).k(or7.m2, Integer.valueOf(i3));
                            break;
                        case 2:
                            ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                            mediaController.M1 = null;
                            or7.f(i4).k(or7.m2, Integer.valueOf(i3));
                            break;
                        default:
                            ConcurrentHashMap concurrentHashMap4 = MediaController.W1;
                            mediaController.M1 = null;
                            or7.f(i4).k(or7.l2, Integer.valueOf(i3), Boolean.TRUE);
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
        tL_document.id = wja.p();
        this.g1.user_id = dgc.h(i).e();
        TLRPC.TL_document tL_document2 = this.g1;
        tL_document2.mime_type = "audio/ogg";
        tL_document2.file_reference = new byte[0];
        wja.x();
        this.k1 = new br6(ud4.A(1), System.currentTimeMillis() + "_" + ud4.s(null, this.g1));
        ud4.A(4).mkdirs();
        if (r11.a) {
            zd4.b("start recording internal " + this.k1.getPath() + " " + this.k1.exists());
        }
        File file = this.k1;
        Set set = d70.a;
        if (file != null && (absolutePath = file.getAbsolutePath()) != null) {
            d70.a.add(absolutePath);
        }
        try {
            if (startRecord(this.k1.getPath(), this.B1) == 0) {
                gl.d3(new Runnable(this) { // from class: mq6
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
                                or7.f(i4).k(or7.m2, Integer.valueOf(i3));
                                break;
                            case 1:
                                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                                mediaController.M1 = null;
                                or7.f(i4).k(or7.m2, Integer.valueOf(i3));
                                break;
                            case 2:
                                ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                                mediaController.M1 = null;
                                or7.f(i4).k(or7.m2, Integer.valueOf(i3));
                                break;
                            default:
                                ConcurrentHashMap concurrentHashMap4 = MediaController.W1;
                                mediaController.M1 = null;
                                or7.f(i4).k(or7.l2, Integer.valueOf(i3), Boolean.TRUE);
                                break;
                        }
                    }
                });
                if (r11.a) {
                    zd4.b("cant init encoder");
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
            this.q1 = la7Var;
            this.o1 = z77Var != null ? z77.b2(this.i1, z77Var.k, false, false) : 0L;
            this.i1 = i;
            this.r1 = z77Var2;
            this.s1 = z77Var;
            this.t1 = storyItem;
            this.u1 = y9aVar;
            this.z1.rewind();
            this.f1.startRecording();
            this.N1.c(this.P1);
            final byte b3 = 3;
            gl.d3(new Runnable(this) { // from class: mq6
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
                            or7.f(i4).k(or7.m2, Integer.valueOf(i3));
                            break;
                        case 1:
                            ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                            mediaController.M1 = null;
                            or7.f(i4).k(or7.m2, Integer.valueOf(i3));
                            break;
                        case 2:
                            ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                            mediaController.M1 = null;
                            or7.f(i4).k(or7.m2, Integer.valueOf(i3));
                            break;
                        default:
                            ConcurrentHashMap concurrentHashMap4 = MediaController.W1;
                            mediaController.M1 = null;
                            or7.f(i4).k(or7.l2, Integer.valueOf(i3), Boolean.TRUE);
                            break;
                    }
                }
            });
        } catch (Exception e) {
            zd4.g(e, true);
            this.g1 = null;
            stopRecord();
            d70.b(this.k1);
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
                zd4.g(e2, true);
            }
            l0(false);
            final byte b4 = 2;
            gl.d3(new Runnable(this) { // from class: mq6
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
                            or7.f(i4).k(or7.m2, Integer.valueOf(i3));
                            break;
                        case 1:
                            ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                            mediaController.M1 = null;
                            or7.f(i4).k(or7.m2, Integer.valueOf(i3));
                            break;
                        case 2:
                            ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                            mediaController.M1 = null;
                            or7.f(i4).k(or7.m2, Integer.valueOf(i3));
                            break;
                        default:
                            ConcurrentHashMap concurrentHashMap4 = MediaController.W1;
                            mediaController.M1 = null;
                            or7.f(i4).k(or7.l2, Integer.valueOf(i3), Boolean.TRUE);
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
            if (r11.a) {
                zd4.b("stop recording recordingAudioFileToSend == null in queue");
                return;
            }
            return;
        }
        if (r11.a) {
            zd4.b("stop recording internal in queue " + M.exists() + " " + M.length());
        }
        gl.d3(new Runnable() { // from class: rq6
            @Override // java.lang.Runnable
            public final void run() {
                boolean z3;
                char c;
                byte b;
                String str;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                MediaController mediaController = MediaController.this;
                mediaController.getClass();
                boolean z4 = r11.a;
                File file3 = M;
                if (z4) {
                    zd4.b("stop recording internal ".concat(file3.exists() + " " + file3.length() + "  recordTimeCount " + mediaController.l1 + " writedFrames" + mediaController.m1));
                }
                if (!file3.exists()) {
                    zd4.g(new RuntimeException("file not found :( recordTimeCount " + mediaController.l1 + " writedFrames" + mediaController.m1), true);
                }
                nv6.d0(mediaController.i1).E1(mediaController.n1, mediaController.o1, null);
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
                        mca f = mca.f(tL_document2, null, file3.getAbsolutePath(), mediaController.n1, mediaController.r1, mediaController.s1, null, null, null, null, z, i2, 0, z2 ? Integer.MAX_VALUE : 0, null, null, false);
                        f.R = mediaController.p1;
                        f.T = mediaController.q1;
                        f.H = mediaController.t1;
                        f.K = mediaController.u1;
                        f.Q = 0L;
                        oca.B(mediaController.i1).q0(f);
                    } else {
                        c = 1;
                        b = 2;
                        z3 = false;
                    }
                    or7 f2 = or7.f(mediaController.i1);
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
                    f2.k(or7.r2, objArr);
                } else {
                    z3 = false;
                    or7.f(mediaController.i1).k(or7.s2, Integer.valueOf(mediaController.h1), Boolean.FALSE, Integer.valueOf((int) j));
                    d70.b(file3);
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
        gl.d3(new kg((Object) this, (Object) M, z, (Object) tL_document, (byte) 24));
    }

    public final void Q() {
        this.j1 = this.k1;
        ar6 ar6Var = new ar6(ud4.A(1), System.currentTimeMillis() + "_" + ud4.s(null, this.g1), (byte) 1);
        this.k1 = ar6Var;
        if (startRecord(ar6Var.getPath(), this.B1) != 0) {
            gl.d3(new hq6(this, (byte) 7));
            return;
        }
        gl.d3(new hq6(this, (byte) 6));
        if (r11.a) {
            zd4.b("cant resume audio encoder");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S() {
        z77 z77Var;
        int i;
        long j;
        long j2;
        long j3;
        TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal;
        ag7 ag7Var = this.R0;
        if (ag7Var != null) {
            ag7Var.b();
            return;
        }
        if (this.Y0 || (z77Var = this.v0) == null || z77Var.r1 || bh3.B(z77.B0(z77Var.k)) || (i = this.a1) == 0) {
            return;
        }
        sr6 sr6Var = this.D0;
        byte b = 0;
        if (sr6Var == null) {
            boolean[] zArr = this.X0;
            boolean z = zArr[0];
            int[] iArr = this.c1;
            if (!z) {
                this.Y0 = true;
                nv6.d0(k5.a(this.v0.K1).a).Q0(z77.B0(this.v0.k), 50, iArr[0], 0, 4, this.b1, 1, this.a1, 0, null, null);
                return;
            } else {
                if (this.Z0 == 0 || zArr[1]) {
                    return;
                }
                this.Y0 = true;
                nv6.d0(k5.a(this.v0.K1).a).Q0(this.Z0, 50, iArr[0], 0, 4, 0L, 1, this.a1, 0, null, null);
                return;
            }
        }
        if (sr6Var.g) {
            return;
        }
        ArrayList arrayList = this.S0;
        if (arrayList.isEmpty()) {
            return;
        }
        int i2 = ((z77) arrayList.get(0)).K1;
        if (this.D0.c != 0) {
            TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
            sr6 sr6Var2 = this.D0;
            tL_messages_search.q = sr6Var2.a;
            tL_messages_search.limit = 20;
            qj4 qj4Var = sr6Var2.b;
            tL_messages_search.filter = qj4Var == null ? new TLRPC.TL_inputMessagesFilterEmpty() : qj4Var.e;
            tL_messages_search.peer = fg7.s1(k5.a(i2).a).j1(this.D0.c);
            tL_messages_search.offset_id = ((z77) m00.g(1, arrayList)).e1();
            sr6 sr6Var3 = this.D0;
            long j4 = sr6Var3.d;
            if (j4 > 0) {
                tL_messages_search.min_date = (int) (j4 / 1000);
            }
            long j5 = sr6Var3.e;
            tL_messages_searchGlobal = tL_messages_search;
            if (j5 > 0) {
                tL_messages_search.min_date = (int) (j5 / 1000);
                tL_messages_searchGlobal = tL_messages_search;
            }
        } else {
            TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = new TLRPC.TL_messages_searchGlobal();
            tL_messages_searchGlobal2.limit = 20;
            sr6 sr6Var4 = this.D0;
            tL_messages_searchGlobal2.q = sr6Var4.a;
            tL_messages_searchGlobal2.filter = sr6Var4.b.e;
            z77 z77Var2 = (z77) m00.g(1, arrayList);
            tL_messages_searchGlobal2.offset_id = z77Var2.e1();
            sr6 sr6Var5 = this.D0;
            tL_messages_searchGlobal2.offset_rate = sr6Var5.h;
            tL_messages_searchGlobal2.flags |= 1;
            tL_messages_searchGlobal2.folder_id = sr6Var5.i ? 1 : 0;
            TLRPC.Peer peer = z77Var2.k.peer_id;
            long j6 = peer.channel_id;
            if (j6 == 0) {
                j6 = peer.chat_id;
                if (j6 == 0) {
                    j = peer.user_id;
                    tL_messages_searchGlobal2.offset_peer = fg7.s1(i2).j1(j);
                    sr6 sr6Var6 = this.D0;
                    j2 = sr6Var6.d;
                    if (j2 > 0) {
                        tL_messages_searchGlobal2.min_date = (int) (j2 / 1000);
                    }
                    j3 = sr6Var6.e;
                    tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    if (j3 > 0) {
                        tL_messages_searchGlobal2.min_date = (int) (j3 / 1000);
                        tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    }
                }
            }
            j = -j6;
            tL_messages_searchGlobal2.offset_peer = fg7.s1(i2).j1(j);
            sr6 sr6Var62 = this.D0;
            j2 = sr6Var62.d;
            if (j2 > 0) {
            }
            j3 = sr6Var62.e;
            tL_messages_searchGlobal = tL_messages_searchGlobal2;
            if (j3 > 0) {
            }
        }
        this.Y0 = true;
        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_searchGlobal, new qq6(this, i, i2, b));
    }

    public final boolean U(z77 z77Var, boolean z) {
        if ((this.j0 != null || this.F0 != null) && z77Var != null && this.v0 != null && K(z77Var)) {
            D0();
            try {
                if (this.j0 == null) {
                    rkc rkcVar = this.F0;
                    if (rkcVar != null) {
                        rkcVar.f0();
                    }
                } else if (!z || fo.w() || z77.Q4(this.v0.k) || this.v0.L0() * (1.0f - this.v0.b0) <= 1.0d || !LaunchActivity.G1) {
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
                    this.R1.addListener(new fd5((Object) this, (byte) 16));
                    this.R1.start();
                }
                this.h0 = true;
                or7.f(this.v0.K1).k(or7.g2, Integer.valueOf(this.v0.e1()));
                try {
                    fo.b(1);
                    if (!this.U1) {
                        if (ni2.u().y()) {
                            ni2.u().N(x());
                        }
                        fo.z(false);
                    }
                    return true;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return true;
                }
            } catch (Exception e2) {
                zd4.g(e2, true);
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
    
        zd4.f(r0);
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
    /* JADX WARN: Type inference failed for: r2v50, types: [rkc, z77] */
    /* JADX WARN: Type inference failed for: r2v51 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean V(final z77 z77Var) {
        boolean z;
        long j;
        boolean z2;
        File file;
        final File O;
        float f;
        boolean z3;
        boolean z4;
        boolean I3;
        hx hxVar;
        boolean G4;
        boolean z5;
        String str;
        File file2;
        boolean z6;
        boolean g4;
        rkc rkcVar;
        PowerManager.WakeLock wakeLock;
        ?? r2;
        pr6 pr6Var;
        TLRPC.TL_inputDocument tL_inputDocument;
        byte[] bArr;
        boolean z7;
        int i = or7.e2;
        int i2 = or7.g2;
        if (z77Var == null) {
            return false;
        }
        i();
        final byte b = 1;
        if (!(this.j0 == null && this.F0 == null) && K(z77Var)) {
            if (this.h0 && ((this.j0 != null || this.F0 != null) && this.v0 != null && K(z77Var))) {
                try {
                    z0(this.v0);
                    ValueAnimator valueAnimator = this.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        this.R1.cancel();
                    }
                    if (z77.Q4(z77Var.k) || z77Var.g4()) {
                        this.Q1 = 1.0f;
                        p0();
                    } else {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Q1, 1.0f);
                        this.R1 = ofFloat;
                        ofFloat.addUpdateListener(this.S1);
                        this.R1.setDuration(300L);
                        this.R1.start();
                    }
                    rkc rkcVar2 = this.j0;
                    if (rkcVar2 != null) {
                        rkcVar2.g0();
                    } else {
                        rkc rkcVar3 = this.F0;
                        if (rkcVar3 != null) {
                            rkcVar3.g0();
                        }
                    }
                    e(z77Var);
                    this.h0 = false;
                    or7.f(this.v0.K1).k(i2, Integer.valueOf(this.v0.e1()));
                    try {
                        fo.b(1);
                        if (!this.U1) {
                            fo.z(true);
                        }
                    } catch (Exception e) {
                        zd4.g(e, true);
                    }
                } catch (Exception e2) {
                    zd4.g(e2, true);
                }
            }
            if (!wja.k(true)) {
                A0(this.s);
            }
            return true;
        }
        if (!z77Var.N3() && z77Var.k.media_unread) {
            fg7.s1(z77Var.K1).z3(z77Var);
        }
        boolean z8 = !this.C0;
        z77 z77Var2 = this.v0;
        if (z77Var2 != null) {
            if ((z77Var2.I3() && z77.Q4(z77Var.k)) || z77Var.g4() || z77.K4(z77Var.k)) {
                z77 z77Var3 = this.v0;
                if (z77Var3 != null && z77Var3.I3() && !this.S0.isEmpty()) {
                    this.V1 = new ur6(this.v0);
                }
                z7 = true;
                if (!this.C0) {
                    this.v0.F5();
                    or7.f(this.v0.K1).k(i, Integer.valueOf(this.v0.e1()), 0);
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
        String str2 = z77Var.k.attachPath;
        if (str2 == null || str2.length() <= 0) {
            j = 0;
            z2 = false;
        } else {
            j = 0;
            file = new File(z77Var.k.attachPath);
            z2 = file.exists();
        }
        file = null;
        if (file != null) {
            O = file;
        } else {
            ud4.H(z77Var.K1);
            O = ud4.O(z77Var.k, false, true);
        }
        if (wja.x0) {
            if (z77Var.I3() || z77Var.g4()) {
                f = 0.0f;
            } else {
                f = 0.0f;
                if (z77.K4(z77Var.k)) {
                }
            }
            if (!z77Var.P5() && !bh3.B(z77Var.A0())) {
                z3 = true;
                if (O == file && !(z2 = O.exists()) && !z3) {
                    ud4.H(z77Var.K1).Z(z77Var.F0(), z77Var, 0, z77Var.P5() ? 2 : 0);
                    this.B0 = true;
                    this.h0 = false;
                    this.E0 = null;
                    this.v0 = z77Var;
                    if (c()) {
                        try {
                            a.b.startService(new Intent(a.b, (Class<?>) MusicPlayerService.class));
                        } catch (Throwable th) {
                            zd4.f(th);
                        }
                    } else {
                        a.b.stopService(new Intent(a.b, (Class<?>) MusicPlayerService.class));
                    }
                    or7.f(this.v0.K1).k(i2, Integer.valueOf(this.v0.e1()));
                    return true;
                }
                z4 = z2;
                this.B0 = false;
                I3 = z77Var.I3();
                int i3 = z77Var.K1;
                if (I3) {
                    h(i3);
                } else {
                    g(i3);
                }
                hxVar = this.M0;
                if (hxVar != null) {
                    this.N0 = false;
                    hxVar.setDrawingReady(false);
                }
                G4 = z77Var.G4();
                z5 = z;
                if (!z77Var.g4() || G4) {
                    File file3 = file;
                    ud4.H(z77Var.K1).e0(z77Var.F0(), true);
                    this.G0 = false;
                    if (G4) {
                        str = "tg://";
                        file2 = O;
                    } else {
                        str = "tg://";
                        file2 = O;
                        if (z77Var.k.peer_id.channel_id != j || z77Var.b0 > 0.1f) {
                            z6 = false;
                            int[] iArr = (G4 || z77Var.L0() > 30.0d) ? null : new int[]{1};
                            if (!z5) {
                                n();
                            }
                            rkc rkcVar4 = new rkc();
                            this.F0 = rkcVar4;
                            rkcVar4.r0(false);
                            int i4 = this.n0 + 1;
                            this.n0 = i4;
                            final File file4 = file2;
                            String str3 = str;
                            this.F0.K = new gr6(this, i4, z77Var, iArr, z6);
                            this.Q0 = false;
                            if (this.I0 == null || !fg7.s1(z77Var.K1).t2(z77Var.A0(), z77Var.r1)) {
                                w0(null);
                            } else {
                                TextureView textureView = this.H0;
                                if (textureView != null) {
                                    this.F0.z0(textureView);
                                }
                            }
                            if (z4) {
                                if (!z77Var.z0 && file4 != file3) {
                                    final byte b2 = 0;
                                    gl.d3(new Runnable() { // from class: uq6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b3 = b2;
                                            File file5 = file4;
                                            z77 z77Var4 = z77Var;
                                            switch (b3) {
                                                case 0:
                                                    ConcurrentHashMap concurrentHashMap = MediaController.W1;
                                                    or7.f(z77Var4.K1).k(or7.Y1, ud4.s(null, z77Var4.F0()), file5);
                                                    break;
                                                default:
                                                    ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                                                    or7.f(z77Var4.K1).k(or7.Y1, ud4.s(null, z77Var4.F0()), file5);
                                                    break;
                                            }
                                        }
                                    });
                                }
                                this.F0.i0(Uri.fromFile(file4), "other");
                            } else {
                                try {
                                    int G = ud4.H(z77Var.K1).G(z77Var);
                                    TLRPC.Document F0 = z77Var.F0();
                                    StringBuilder sb = new StringBuilder("?account=");
                                    sb.append(z77Var.K1);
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
                                    sb.append(URLEncoder.encode(ud4.C(F0), "UTF-8"));
                                    sb.append("&reference=");
                                    byte[] bArr2 = F0.file_reference;
                                    if (bArr2 == null) {
                                        bArr2 = new byte[0];
                                    }
                                    sb.append(Utilities.f(bArr2));
                                    this.F0.i0(Uri.parse(str3 + z77Var.S0() + sb.toString()), "other");
                                } catch (Exception e3) {
                                    zd4.f(e3);
                                }
                            }
                            g4 = z77Var.g4();
                            rkc rkcVar5 = this.F0;
                            if (g4) {
                                rkcVar5.w0(this.M ? 0 : 3);
                                if (Math.abs(this.q0 - 1.0f) > 0.001f) {
                                    this.F0.u0(Math.round(this.q0 * 10.0f) / 10.0f);
                                }
                                float f2 = z77Var.c0;
                                if (f2 >= f) {
                                    this.u0 = f2;
                                    z77Var.b0 = f2;
                                    z77Var.c0 = -1.0f;
                                }
                            } else {
                                rkcVar5.w0(3);
                            }
                        }
                    }
                    z6 = true;
                    if (G4) {
                    }
                    if (!z5) {
                    }
                    rkc rkcVar42 = new rkc();
                    this.F0 = rkcVar42;
                    rkcVar42.r0(false);
                    int i42 = this.n0 + 1;
                    this.n0 = i42;
                    final File file42 = file2;
                    String str32 = str;
                    this.F0.K = new gr6(this, i42, z77Var, iArr, z6);
                    this.Q0 = false;
                    if (this.I0 == null) {
                    }
                    w0(null);
                    if (z4) {
                    }
                    g4 = z77Var.g4();
                    rkc rkcVar52 = this.F0;
                    if (g4) {
                    }
                } else {
                    o();
                    try {
                        rkc rkcVar6 = new rkc();
                        this.j0 = rkcVar6;
                        int i5 = this.n0 + 1;
                        this.n0 = i5;
                        rkcVar6.K = new wq6(this, i5, z77Var, (byte) 0);
                        rkcVar6.L = new mof((byte) 21);
                        if (z4) {
                            if (!z77Var.z0 && O != file) {
                                gl.d3(new Runnable() { // from class: uq6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b;
                                        File file5 = O;
                                        z77 z77Var4 = z77Var;
                                        switch (b3) {
                                            case 0:
                                                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                                                or7.f(z77Var4.K1).k(or7.Y1, ud4.s(null, z77Var4.F0()), file5);
                                                break;
                                            default:
                                                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                                                or7.f(z77Var4.K1).k(or7.Y1, ud4.s(null, z77Var4.F0()), file5);
                                                break;
                                        }
                                    }
                                });
                            }
                            this.j0.i0(Uri.fromFile(O), "other");
                            this.m0 = false;
                        } else {
                            int G2 = ud4.H(z77Var.K1).G(z77Var);
                            TLRPC.Document F02 = z77Var.F0();
                            StringBuilder sb2 = new StringBuilder("?account=");
                            sb2.append(z77Var.K1);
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
                            sb2.append(URLEncoder.encode(ud4.C(F02), "UTF-8"));
                            sb2.append("&reference=");
                            byte[] bArr3 = F02.file_reference;
                            if (bArr3 == null) {
                                bArr3 = new byte[0];
                            }
                            sb2.append(Utilities.f(bArr3));
                            this.j0.i0(Uri.parse("tg://" + z77Var.S0() + sb2.toString()), "other");
                            this.m0 = true;
                        }
                        if (z77Var.O4()) {
                            String S0 = z77Var.S0();
                            if (S0 != null && z77Var.L0() >= 300.0d) {
                                float f3 = a.b.getSharedPreferences("media_saved_pos", 0).getFloat(S0, -1.0f);
                                if (f3 > f && f3 < 0.99f) {
                                    this.u0 = f3;
                                    z77Var.b0 = f3;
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
                                this.E0 = r00.a(O);
                            } catch (Exception e4) {
                                zd4.f(e4);
                            }
                            String S02 = z77Var.S0();
                            if (!TextUtils.isEmpty(S02) && z77Var.L0() >= 600.0d) {
                                float f4 = a.b.getSharedPreferences("media_saved_pos", 0).getFloat(S02, -1.0f);
                                if (f4 > f && f4 < 0.999f) {
                                    this.u0 = f4;
                                    z77Var.b0 = f4;
                                }
                                this.o0 = S02;
                                if (Math.abs(this.r0 - 1.0f) > 0.001f) {
                                    this.j0.u0(Math.round(this.r0 * 10.0f) / 10.0f);
                                }
                            }
                        }
                        float f5 = z77Var.c0;
                        if (f5 >= f) {
                            this.u0 = f5;
                            z77Var.b0 = f5;
                            z77Var.c0 = -1.0f;
                        }
                        if (!z77Var.I3() || z77Var.F0() == null || bh3.B(z77Var.A0())) {
                            pr6 pr6Var2 = this.x0;
                            if (pr6Var2 != null) {
                                pr6Var2.a();
                                this.x0 = null;
                            }
                        } else {
                            pr6 pr6Var3 = this.x0;
                            if (pr6Var3 != null) {
                                if (pr6Var3.a != z77Var.K1) {
                                    pr6Var3.a();
                                }
                                TLRPC.Document F03 = z77Var.F0();
                                tL_inputDocument = new TLRPC.TL_inputDocument();
                                tL_inputDocument.id = F03.id;
                                tL_inputDocument.access_hash = F03.access_hash;
                                bArr = F03.file_reference;
                                tL_inputDocument.file_reference = bArr;
                                if (bArr == null) {
                                    tL_inputDocument.file_reference = new byte[0];
                                }
                                pr6 pr6Var4 = this.x0;
                                gl.r(pr6Var4.e);
                                if (tL_inputDocument.id == j) {
                                    tL_inputDocument = null;
                                }
                                pr6Var4.b = tL_inputDocument;
                                pr6Var4.c = -9223372036854775807L;
                                pr6Var4.d.clear();
                            }
                            this.x0 = new pr6(z77Var.K1);
                            TLRPC.Document F032 = z77Var.F0();
                            tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_inputDocument.id = F032.id;
                            tL_inputDocument.access_hash = F032.access_hash;
                            bArr = F032.file_reference;
                            tL_inputDocument.file_reference = bArr;
                            if (bArr == null) {
                            }
                            pr6 pr6Var42 = this.x0;
                            gl.r(pr6Var42.e);
                            if (tL_inputDocument.id == j) {
                            }
                            pr6Var42.b = tL_inputDocument;
                            pr6Var42.c = -9223372036854775807L;
                            pr6Var42.d.clear();
                        }
                        y74 y74Var = this.j0.d;
                        if (y74Var != null && (pr6Var = this.x0) != null) {
                            y74Var.y(new or6(pr6Var, y74Var));
                        }
                        this.j0.w0(this.M ? 0 : 3);
                        this.j0.g0();
                        if (z77Var.O4()) {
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
                        zd4.f(e5);
                        or7 f6 = or7.f(z77Var.K1);
                        z77 z77Var4 = this.v0;
                        f6.k(i2, Integer.valueOf(z77Var4 != null ? z77Var4.e1() : 0));
                        if (this.j0 == null) {
                            return false;
                        }
                        pr6 pr6Var5 = this.x0;
                        if (pr6Var5 != null) {
                            pr6Var5.a();
                            r2 = 0;
                            this.x0 = null;
                        } else {
                            r2 = 0;
                        }
                        this.j0.l0();
                        this.j0 = r2;
                        etb.L1(this.v0);
                        this.h0 = false;
                        this.v0 = r2;
                        this.B0 = false;
                        return false;
                    }
                }
                e(z77Var);
                p0();
                this.h0 = false;
                this.v0 = z77Var;
                if (!wja.k(true)) {
                    A0(this.s);
                }
                if (!a.x && (wakeLock = this.d) != null && !wakeLock.isHeld() && !this.v0.O4()) {
                    this.v0.g4();
                }
                z0(this.v0);
                or7.f(z77Var.K1).k(or7.h2, z77Var, z77Var2);
                rkcVar = this.F0;
                if (rkcVar == null) {
                    try {
                        if (this.v0.b0 != f) {
                            long U = rkcVar.U();
                            if (U == -9223372036854775807L) {
                                U = ((long) this.v0.L0()) * 1000;
                            }
                            z77 z77Var5 = this.v0;
                            int i6 = (int) (U * z77Var5.b0);
                            int i7 = z77Var5.d0;
                            if (i7 != 0) {
                                z77Var5.d0 = 0;
                                i6 = i7;
                            }
                            this.F0.o0(i6);
                        }
                    } catch (Exception e6) {
                        z77 z77Var6 = this.v0;
                        z77Var6.b0 = f;
                        z77Var6.i0 = 0;
                        or7.f(z77Var.K1).k(i, Integer.valueOf(this.v0.e1()), 0);
                        zd4.f(e6);
                    }
                    this.F0.g0();
                } else {
                    rkc rkcVar7 = this.j0;
                    if (rkcVar7 != null) {
                        try {
                            if (this.v0.b0 != 0.0f) {
                                long U2 = rkcVar7.U();
                                if (U2 == -9223372036854775807L) {
                                    U2 = ((long) this.v0.L0()) * 1000;
                                }
                                long j2 = (int) (U2 * this.v0.b0);
                                this.j0.o0(j2);
                                if (!this.U1) {
                                    fo.x(j2);
                                }
                            }
                        } catch (Exception e7) {
                            this.v0.F5();
                            or7.f(z77Var.K1).k(i, Integer.valueOf(this.v0.e1()), 0);
                            zd4.f(e7);
                        }
                    }
                }
                if (c()) {
                    a.b.stopService(new Intent(a.b, (Class<?>) MusicPlayerService.class));
                } else {
                    try {
                        a.b.startService(new Intent(a.b, (Class<?>) MusicPlayerService.class));
                    } catch (Throwable th2) {
                        zd4.f(th2);
                    }
                }
                fo.b(1);
                if (!this.U1) {
                    if (ni2.u().y()) {
                        ni2.u().N(x());
                    }
                    fo.z(true);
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
        I3 = z77Var.I3();
        int i32 = z77Var.K1;
        if (I3) {
        }
        hxVar = this.M0;
        if (hxVar != null) {
        }
        G4 = z77Var.G4();
        z5 = z;
        if (z77Var.g4()) {
        }
        File file32 = file;
        ud4.H(z77Var.K1).e0(z77Var.F0(), true);
        this.G0 = false;
        if (G4) {
        }
        z6 = true;
        if (G4) {
        }
        if (!z5) {
        }
        rkc rkcVar422 = new rkc();
        this.F0 = rkcVar422;
        rkcVar422.r0(false);
        int i422 = this.n0 + 1;
        this.n0 = i422;
        final File file422 = file2;
        String str322 = str;
        this.F0.K = new gr6(this, i422, z77Var, iArr, z6);
        this.Q0 = false;
        if (this.I0 == null) {
        }
        w0(null);
        if (z4) {
        }
        g4 = z77Var.g4();
        rkc rkcVar522 = this.F0;
        if (g4) {
        }
        e(z77Var);
        p0();
        this.h0 = false;
        this.v0 = z77Var;
        if (!wja.k(true)) {
        }
        if (!a.x) {
            this.v0.g4();
        }
        z0(this.v0);
        or7.f(z77Var.K1).k(or7.h2, z77Var, z77Var2);
        rkcVar = this.F0;
        if (rkcVar == null) {
        }
        if (c()) {
        }
        fo.b(1);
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
                z77 z77Var = (z77) arrayList.get(i);
                if (this.v0 != null && !K(z77Var)) {
                    this.v0.F5();
                }
                V(z77Var);
            }
        }
    }

    public final void X(boolean z) {
        int i;
        ArrayList arrayList = wja.J0 ? this.U0 : this.S0;
        if (z && (((i = wja.O0) == 2 || (i == 1 && arrayList.size() == 1)) && !this.W0)) {
            m(false, false, false, false);
            int i2 = this.V0;
            if (i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            z77 z77Var = (z77) arrayList.get(this.V0);
            z77Var.b0 = 0.0f;
            z77Var.i0 = 0;
            V(z77Var);
            return;
        }
        if (!I0(this.R0 != null ? !wja.K0 : wja.K0 ? 1 : -1, arrayList) || !z || wja.O0 != 0 || this.W0) {
            int i3 = this.V0;
            if (i3 < 0 || i3 >= arrayList.size()) {
                return;
            }
            z77 z77Var2 = this.v0;
            if (z77Var2 != null) {
                z77Var2.F5();
            }
            this.C0 = true;
            V((z77) arrayList.get(this.V0));
            return;
        }
        if (this.j0 != null) {
            pr6 pr6Var = this.x0;
            if (pr6Var != null) {
                pr6Var.a();
                this.x0 = null;
            }
            try {
                this.j0.l0();
            } catch (Exception e) {
                zd4.g(e, true);
            }
            this.j0 = null;
            etb.L1(this.v0);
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
                zd4.g(e2, true);
            }
            gl.r(this.d1);
            ud4.H(this.v0.K1).b0(this.v0.F0(), true, false);
        }
        D0();
        this.h0 = true;
        z77 z77Var3 = this.v0;
        z77Var3.b0 = 0.0f;
        z77Var3.i0 = 0;
        or7.f(z77Var3.K1).k(or7.e2, Integer.valueOf(this.v0.e1()), 0);
        or7.f(this.v0.K1).k(or7.g2, Integer.valueOf(this.v0.e1()));
    }

    public final void Y() {
        int i;
        ArrayList arrayList = wja.J0 ? this.U0 : this.S0;
        if (arrayList.isEmpty() || (i = this.V0) < 0 || i >= arrayList.size()) {
            return;
        }
        z77 z77Var = (z77) arrayList.get(this.V0);
        if (z77Var.i0 > 10) {
            k0(z77Var, 0.0f);
            return;
        }
        I0(this.R0 != null ? !wja.K0 : wja.K0 ? -1 : 1, arrayList);
        if (this.V0 < arrayList.size()) {
            this.C0 = true;
            V((z77) arrayList.get(this.V0));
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
        ov1 ov1Var = this.s;
        z77 z77Var = ov1Var.m4;
        int classGuid = ov1Var.getClassGuid();
        ov1 ov1Var2 = this.s;
        y9a X6 = ov1Var2 != null ? ov1Var2.X6() : null;
        ov1 ov1Var3 = this.s;
        long j7 = ov1Var3 != null ? ov1Var3.j7() : 0L;
        ov1 ov1Var4 = this.s;
        B0(currentAccount, a, null, z77Var, null, classGuid, false, X6, j7, ov1Var4 != null ? ov1Var4.y5 : null);
    }

    public final boolean a0() {
        w20 w20Var = this.L1;
        if (w20Var != null) {
            File file = (File) w20Var.b;
            d70.b(file);
            file.delete();
            c0();
            return true;
        }
        e30 e30Var = this.G1;
        if (e30Var == null || !e30Var.b()) {
            return false;
        }
        this.G1 = null;
        if (!e30Var.a()) {
            e30Var.b.o();
            e30Var.h = true;
        }
        c0();
        return true;
    }

    public final void b() {
        z77 z77Var;
        ArrayList arrayList = this.S0;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        ArrayList arrayList3 = this.U0;
        arrayList3.clear();
        int i = this.V0;
        if (i < 0 || i >= arrayList.size()) {
            z77Var = null;
        } else {
            z77Var = (z77) arrayList.get(this.V0);
            arrayList2.remove(this.V0);
        }
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            int nextInt = Utilities.b.nextInt(arrayList2.size());
            arrayList3.add((z77) arrayList2.get(nextInt));
            arrayList2.remove(nextInt);
        }
        if (z77Var != null) {
            arrayList3.add(z77Var);
            this.V0 = arrayList3.size() - 1;
        }
    }

    public final void b0(boolean z) {
        boolean z2 = this.W;
        k00 k00Var = this.a;
        if (!z) {
            if (z2) {
                pt7.p0.abandonAudioFocus(k00Var);
                this.W = false;
                return;
            }
            return;
        }
        if (!z2 && wja.B0 && pt7.p0.requestAudioFocus(k00Var, 3, 2) == 1) {
            this.W = true;
        }
    }

    public final boolean c() {
        z77 z77Var = this.v0;
        if (z77Var != null) {
            return ((!z77Var.I3() && !z77.Q4(this.v0.k) && !this.v0.g4()) || this.v0.R4() || this.v0.f4()) ? false : true;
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

    public final void d(z77 z77Var) {
        if (z77Var == null || this.c0.isEmpty()) {
            return;
        }
        for (int i = 0; i < this.c0.size(); i++) {
            wr6 wr6Var = (wr6) this.c0.get(i);
            z77 z77Var2 = wr6Var.a;
            if (z77Var2.T(z77Var) && z77Var2.K1 == z77Var.K1) {
                if (i == 0) {
                    synchronized (this.b) {
                        wr6Var.b.V = true;
                    }
                    return;
                } else {
                    this.a0.remove((wr6) this.c0.remove(i));
                    f(true);
                    return;
                }
            }
        }
    }

    public final boolean d0() {
        int i;
        z77 z77Var;
        ur6 ur6Var = this.V1;
        if (ur6Var != null) {
            z77 z77Var2 = ur6Var.a;
            this.V1 = null;
            ArrayList arrayList = wja.J0 ? this.U0 : this.S0;
            if (arrayList != null && (i = this.V0) >= 0 && i < arrayList.size() && (z77Var = (z77) arrayList.get(this.V0)) != null && z77.B0(z77Var.k) == z77.B0(z77Var2.k) && z77Var.e1() == z77Var2.e1()) {
                this.C0 = false;
                float f = ur6Var.b;
                z77Var.c0 = f;
                z77Var.b0 = f;
                z77Var.d0 = ur6Var.c;
                z77Var.i0 = ur6Var.d;
                V(z77Var);
                U(z77Var, false);
                return true;
            }
        }
        return false;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ag7 ag7Var;
        z77 z77Var;
        ArrayList arrayList;
        int indexOf;
        int i3 = 0;
        if (i == or7.Y1 || i == or7.R1) {
            String str = (String) objArr[0];
            z77 z77Var2 = this.v0;
            if (z77Var2 != null && z77Var2.K1 == i2 && ud4.s(null, z77Var2.F0()).equals(str)) {
                if (this.B0) {
                    this.C0 = true;
                    V(this.v0);
                    return;
                } else {
                    if (this.E0 == null) {
                        try {
                            ud4.H(dgc.t0);
                            this.E0 = r00.a(ud4.O(this.v0.k, false, true));
                            return;
                        } catch (Exception e) {
                            zd4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
            }
            return;
        }
        if (i == or7.v) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            long longValue = ((Long) objArr[1]).longValue();
            ArrayList arrayList2 = (ArrayList) objArr[0];
            z77 z77Var3 = this.v0;
            if (z77Var3 != null && longValue == z77Var3.k.peer_id.channel_id && arrayList2.contains(Integer.valueOf(z77Var3.e1()))) {
                m(true, true, false, false);
            }
            ArrayList arrayList3 = this.f0;
            if (arrayList3 == null || arrayList3.isEmpty() || longValue != ((z77) this.f0.get(0)).k.peer_id.channel_id) {
                return;
            }
            while (i3 < arrayList2.size()) {
                Integer num = (Integer) arrayList2.get(i3);
                z77 z77Var4 = (z77) this.g0.get(num.intValue());
                this.g0.remove(num.intValue());
                if (z77Var4 != null) {
                    this.f0.remove(z77Var4);
                }
                i3++;
            }
            return;
        }
        if (i == or7.e0) {
            long longValue2 = ((Long) objArr[0]).longValue();
            z77 z77Var5 = this.v0;
            if (z77Var5 == null || z77.B0(z77Var5.k) != longValue2) {
                return;
            }
            m(false, true, false, false);
            return;
        }
        int i4 = or7.K0;
        int[] iArr = this.c1;
        HashMap hashMap = this.T0;
        ArrayList arrayList4 = this.S0;
        if (i == i4) {
            long longValue3 = ((Long) objArr[0]).longValue();
            long longValue4 = ((Long) objArr[3]).longValue();
            z77 z77Var6 = this.v0;
            if (z77Var6 != null && z77Var6.I3() && z77.B0(this.v0.k) == longValue3 && this.b1 == longValue4 && !this.v0.r1) {
                ArrayList arrayList5 = (ArrayList) objArr[1];
                ArrayList arrayList6 = (ArrayList) objArr[2];
                arrayList4.addAll(0, arrayList5);
                arrayList4.addAll(arrayList6);
                int size = arrayList4.size();
                for (int i5 = 0; i5 < size; i5++) {
                    z77 z77Var7 = (z77) arrayList4.get(i5);
                    hashMap.put(Integer.valueOf(z77Var7.e1()), z77Var7);
                    iArr[0] = Math.min(iArr[0], z77Var7.e1());
                }
                x0();
                if (wja.J0) {
                    b();
                } else {
                    z77 z77Var8 = this.v0;
                    if (z77Var8 != null && (indexOf = arrayList4.indexOf(z77Var8)) >= 0) {
                        this.V0 = indexOf;
                    }
                }
                this.a1 = ConnectionsManager.generateClassGuid();
                return;
            }
            return;
        }
        int i6 = or7.V;
        int i7 = or7.L0;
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
                z77 z77Var9 = (z77) arrayList7.get(i9);
                if (!z77Var9.R4() && !hashMap.containsKey(Integer.valueOf(z77Var9.e1()))) {
                    i8++;
                    arrayList4.add(0, z77Var9);
                    hashMap.put(Integer.valueOf(z77Var9.e1()), z77Var9);
                    iArr[c] = Math.min(iArr[c], z77Var9.e1());
                }
            }
            x0();
            int indexOf2 = arrayList4.indexOf(this.v0);
            if (indexOf2 >= 0) {
                this.V0 = indexOf2;
            }
            this.Y0 = false;
            if (wja.J0) {
                b();
            }
            if (i8 != 0) {
                or7.f(this.v0.K1).k(i7, Integer.valueOf(i8));
                return;
            }
            return;
        }
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue() || (arrayList = this.f0) == null || arrayList.isEmpty() || ((Long) objArr[0]).longValue() != z77.B0(((z77) this.f0.get(0)).k)) {
                return;
            }
            ArrayList arrayList8 = (ArrayList) objArr[1];
            while (i3 < arrayList8.size()) {
                z77 z77Var10 = (z77) arrayList8.get(i3);
                if ((z77.Q4(z77Var10.k) || z77Var10.g4()) && !z77Var10.R4() && !z77Var10.f4() && (!this.e0 || (z77Var10.k.media_unread && !z77Var10.N3()))) {
                    this.f0.add(z77Var10);
                    this.g0.put(z77Var10.e1(), z77Var10);
                }
                i3++;
            }
            return;
        }
        if (i == or7.K4) {
            rkc rkcVar = (rkc) objArr[0];
            if (this.F0 == rkcVar || this.j0 == rkcVar) {
                return;
            }
            z77 z77Var11 = this.v0;
            if (z77Var11 != null && H(z77Var11) && !G() && (z77Var11.I3() || z77.Q4(z77Var11.k))) {
                this.i0 = true;
            }
            U(z77Var11, true);
            return;
        }
        if (i == or7.V3 && (ag7Var = this.R0) != null && objArr[0] == ag7Var) {
            int size2 = ag7Var.c.size() - arrayList4.size();
            arrayList4.clear();
            arrayList4.addAll(this.R0.c);
            x0();
            if (wja.J0) {
                b();
            } else {
                z77 z77Var12 = this.v0;
                if (z77Var12 != null) {
                    int indexOf3 = arrayList4.indexOf(z77Var12);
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
                            V((z77) arrayList4.get(0));
                        }
                    }
                }
            }
            if (size2 == 0 || (z77Var = this.v0) == null) {
                return;
            }
            or7.f(z77Var.K1).k(i7, Integer.valueOf(size2));
        }
    }

    public final void e(z77 z77Var) {
        int requestAudioFocus;
        byte b = (z77.Q4(z77Var.k) || z77Var.g4()) ? this.M ? (byte) 3 : (byte) 2 : (byte) 1;
        if (this.V != b) {
            this.V = b;
            if (b == 3) {
                requestAudioFocus = pt7.p0.requestAudioFocus(this, 0, 1);
            } else {
                requestAudioFocus = pt7.p0.requestAudioFocus(this, 3, (b != 2 || wja.C0) ? 1 : 3);
            }
            if (requestAudioFocus == 1) {
                this.Y = (byte) 2;
            }
        }
    }

    public final void e0() {
        z77 z77Var;
        rkc rkcVar = this.j0;
        if (rkcVar == null || (z77Var = this.v0) == null || this.h0) {
            return;
        }
        if (rkcVar.d == null || rkcVar.M != 2) {
            rkcVar.g0();
        } else {
            m(false, false, false, false);
            V(z77Var);
        }
    }

    public final void f(boolean z) {
        wr6 wr6Var;
        if (this.a0.isEmpty()) {
            wr6Var = null;
            this.b0 = null;
        } else {
            wr6Var = (wr6) this.a0.get(0);
            this.b0 = wr6Var;
        }
        if (wr6Var != null || z) {
            if (VideoEncodingService.e == null) {
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) VideoEncodingService.class));
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            }
            if (z) {
                wr6 wr6Var2 = z().b0;
                VideoEncodingService videoEncodingService = VideoEncodingService.e;
                if (videoEncodingService.b != wr6Var2) {
                    if (wr6Var2 != null) {
                        videoEncodingService.a(wr6Var2);
                    } else {
                        videoEncodingService.stopSelf();
                    }
                }
            }
        }
    }

    public final void g(int i) {
        int i2;
        File O;
        sr3 q = sr3.q(i);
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
        ArrayList arrayList = wja.J0 ? this.U0 : this.S0;
        if (arrayList == null || arrayList.size() < 2) {
            return;
        }
        boolean z = this.R0 != null ? !wja.K0 : wja.K0;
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
        z77 z77Var = (z77) arrayList.get(i2);
        File file = null;
        if (!TextUtils.isEmpty(z77Var.k.attachPath)) {
            File file2 = new File(z77Var.k.attachPath);
            if (file2.exists()) {
                file = file2;
            }
        }
        if (file != null) {
            O = file;
        } else {
            ud4.H(i);
            O = ud4.O(z77Var.k, false, true);
        }
        O.exists();
        if (O == file || O.exists() || !z77Var.I3()) {
            return;
        }
        ud4.H(i).Z(z77Var.F0(), z77Var, 0, z77.Q5(z77Var.k) ? 2 : 0);
    }

    public native byte[] getWaveform2(short[] sArr, int i);

    public final void h(int i) {
        File O;
        ArrayList arrayList = this.f0;
        if (arrayList != null) {
            if (arrayList.size() >= 2) {
                z77 z77Var = (z77) this.f0.get(1);
                String str = z77Var.k.attachPath;
                File file = null;
                if (str != null && str.length() > 0) {
                    File file2 = new File(z77Var.k.attachPath);
                    if (file2.exists()) {
                        file = file2;
                    }
                }
                if (file != null) {
                    O = file;
                } else {
                    ud4.H(i);
                    O = ud4.O(z77Var.k, false, true);
                }
                O.exists();
                if (O == file || O.exists()) {
                    return;
                }
                ud4.H(i).Z(z77Var.F0(), z77Var, 0, z77.Q5(z77Var.k) ? 2 : 0);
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
        e30 e30Var;
        e30 e30Var2;
        if (this.I1) {
            lq6 lq6Var = this.H1;
            if (lq6Var != null) {
                gl.r(lq6Var);
                this.H1 = null;
            }
            boolean a = (z || (e30Var2 = this.G1) == null) ? false : e30Var2.a();
            if (!a && (e30Var = this.G1) != null) {
                e30Var.g = false;
                e30Var.b.b();
            }
            if (a && (file3 = this.k1) != null) {
                d70.b(file3);
            }
            u(!z);
            return;
        }
        this.g1 = null;
        d70.b(this.k1);
        if (z && (file2 = this.k1) != null) {
            try {
                file2.delete();
            } catch (Exception e) {
                zd4.g(e, true);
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

    public final boolean j0(z77 z77Var, boolean z, boolean z2, boolean z3) {
        vjc vjcVar = z77Var != null ? z77Var.r0 : null;
        if (z77Var != null && vjcVar != null) {
            ArrayList arrayList = this.c0;
            if (z) {
                if (arrayList.isEmpty()) {
                    new File(z77Var.k.attachPath).delete();
                }
            }
            wr6 wr6Var = new wr6();
            wr6Var.a = z77Var;
            wr6Var.c = z77Var.K1;
            wr6Var.b = vjcVar;
            wr6Var.d = z3;
            arrayList.add(wr6Var);
            if (z2) {
                this.a0.add(wr6Var);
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
            sr3 q = sr3.q(i);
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

    public final void k0(z77 z77Var, float f) {
        z77 z77Var2 = this.v0;
        if ((this.j0 == null && this.F0 == null) || z77Var == null || z77Var2 == null || !K(z77Var)) {
            return;
        }
        try {
            rkc rkcVar = this.j0;
            if (rkcVar != null) {
                long U = rkcVar.U();
                if (U == -9223372036854775807L) {
                    this.u0 = f;
                } else {
                    z77Var2.b0 = f;
                    long j = (int) (U * f);
                    this.j0.p0(j, false);
                    z77Var2.e0 = j;
                    if (!this.U1) {
                        fo.x(j);
                    }
                }
            } else {
                rkc rkcVar2 = this.F0;
                if (rkcVar2 != null) {
                    rkcVar2.o0((long) (rkcVar2.U() * f));
                    if (!this.U1) {
                        fo.x((long) (this.F0.U() * f));
                    }
                }
            }
            or7.f(z77Var.K1).k(or7.i2, Integer.valueOf(z77Var2.e1()), Float.valueOf(f));
        } catch (Exception e) {
            zd4.g(e, true);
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
        z77 z77Var;
        int i = or7.j2;
        if (z2 && d0()) {
            return;
        }
        boolean z6 = false;
        if (this.j0 != null) {
            pr6 pr6Var = this.x0;
            if (pr6Var != null) {
                pr6Var.a();
                this.x0 = null;
            }
            ValueAnimator valueAnimator = this.R1;
            if (valueAnimator != null) {
                valueAnimator.removeAllUpdateListeners();
                this.R1.cancel();
            }
            if (fo.w() || !this.j0.c0() || (z77Var = this.v0) == null || z77.Q4(z77Var.k)) {
                try {
                    this.j0.l0();
                } catch (Exception e) {
                    zd4.g(e, true);
                }
            } else {
                rkc rkcVar = this.j0;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Q1, 0.0f);
                ofFloat.addUpdateListener(new kk(this, rkcVar, (byte) 18));
                ofFloat.addListener(new fd5((Object) rkcVar, (byte) 17));
                ofFloat.setDuration(300L);
                ofFloat.start();
            }
            this.j0 = null;
            etb.L1(this.v0);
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
                z77 z77Var2 = this.v0;
                this.w0 = z77Var2;
                or7.f(z77Var2.K1).k(i, this.v0, Boolean.TRUE);
            } else {
                long S = this.F0.S();
                z77 z77Var3 = this.v0;
                if (z77Var3 != null && z77.K4(z77Var3.k) && S > 0) {
                    z77 z77Var4 = this.v0;
                    z77Var4.d0 = (int) S;
                    or7.f(z77Var4.K1).k(i, this.v0, Boolean.FALSE);
                }
                this.F0.l0();
                this.F0 = null;
            }
            try {
                this.K0.getWindow().clearFlags(128);
            } catch (Exception e2) {
                zd4.g(e2, true);
            }
            if (this.v0 != null && !z4) {
                gl.r(this.d1);
                ud4.H(this.v0.K1).b0(this.v0.F0(), true, false);
            }
        }
        D0();
        this.h0 = false;
        z77 z77Var5 = this.v0;
        if (z77Var5 != null) {
            if (this.B0) {
                ud4.H(z77Var5.K1).g(this.v0.F0());
            }
            z77 z77Var6 = this.v0;
            if (z) {
                z77Var6.F5();
                or7.f(z77Var6.K1).k(or7.e2, Integer.valueOf(this.v0.e1()), 0);
            }
            this.v0 = null;
            this.B0 = false;
            if (z) {
                pt7.p0.abandonAudioFocus(this);
                this.V = (byte) 0;
                ArrayList arrayList = this.f0;
                int i2 = -1;
                if (arrayList != null) {
                    if (!z3 || (i2 = arrayList.indexOf(z77Var6)) < 0) {
                        this.f0 = null;
                        this.g0 = null;
                    } else {
                        this.f0.remove(i2);
                        this.g0.remove(z77Var6.e1());
                        if (this.f0.isEmpty()) {
                            this.f0 = null;
                            this.g0 = null;
                        }
                    }
                }
                ArrayList arrayList2 = this.f0;
                if (arrayList2 == null || i2 >= arrayList2.size()) {
                    if ((z77.Q4(z77Var6.k) || z77Var6.g4()) && z77Var6.e1() != 0 && this.M && this.s != null && this.O && wja.k(true)) {
                        this.r = true;
                        int currentAccount = this.s.getCurrentAccount();
                        long a = this.s.a();
                        ov1 ov1Var = this.s;
                        la7 la7Var = null;
                        z77 z77Var7 = ov1Var.m4;
                        int classGuid = ov1Var.getClassGuid();
                        ov1 ov1Var2 = this.s;
                        y9a X6 = ov1Var2 != null ? ov1Var2.X6() : null;
                        ov1 ov1Var3 = this.s;
                        long j7 = ov1Var3 != null ? ov1Var3.j7() : 0L;
                        ov1 ov1Var4 = this.s;
                        if (ov1Var4 != null) {
                            la7Var = ov1Var4.y5;
                        }
                        B0(currentAccount, a, null, z77Var7, null, classGuid, false, X6, j7, la7Var);
                        this.P = true;
                    }
                    z5 = false;
                    or7.f(z77Var6.K1).k(or7.f2, Integer.valueOf(z77Var6.e1()), Boolean.valueOf(z2));
                    o();
                } else {
                    z77 z77Var8 = (z77) this.f0.get(i2);
                    V(z77Var8);
                    if (!z77Var8.g4()) {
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
        if (!z6 && z3 && !wja.k(true)) {
            ov1 ov1Var5 = this.s;
            E0(ov1Var5, z5, z5);
            this.s = ov1Var5;
        }
        if (!z2 || fo.f() == null) {
            return;
        }
        try {
            wd1 c = wd1.c(fo.f());
            if (c != null) {
                c.b().b(true);
            }
        } catch (Exception e3) {
            zd4.g(e3, true);
        }
    }

    public final void m0(boolean z) {
        if (this.M0 == null || this.F0 == null) {
            return;
        }
        et9 et9Var = this.I0;
        if (!z) {
            if (et9Var == null) {
                w0(w());
            }
            if (this.I0 == null || this.M0.getParent() == null) {
                return;
            }
            E();
            this.O0.removeView(this.M0);
            return;
        }
        Bitmap d = et9Var != null ? et9Var.a.d() : null;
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
                this.M0.addView(this.J0, vxe.c(-1.0f, -1));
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
        boolean z = wja.J0;
        if (i == 2) {
            wja.J0 = true;
            wja.K0 = false;
        } else if (i == 1) {
            wja.K0 = true;
            wja.J0 = false;
        } else {
            wja.K0 = false;
            wja.J0 = false;
        }
        MediaController z2 = z();
        z77 z77Var = z2.v0;
        if (z77Var != null && z77Var.I3()) {
            z2.g(z2.v0.K1);
        }
        SharedPreferences.Editor edit = fg7.e1().edit();
        edit.putBoolean("shuffleMusic", wja.J0);
        edit.putBoolean("playOrderReversed", wja.K0);
        edit.apply();
        boolean z3 = wja.J0;
        if (z != z3) {
            if (z3) {
                b();
                return;
            }
            z77 z77Var2 = this.v0;
            if (z77Var2 != null) {
                int indexOf = this.S0.indexOf(z77Var2);
                this.V0 = indexOf;
                if (indexOf == -1) {
                    n();
                    m(true, true, false, false);
                }
            }
        }
    }

    public final void o() {
        et9 et9Var = this.I0;
        if (et9Var != null) {
            this.I0 = null;
            et9Var.a();
        }
    }

    public final void o0(boolean z, float f) {
        float f2;
        String str;
        if (z) {
            if (this.r0 >= 6.0f && f == 1.0f && this.v0 != null) {
                this.j0.f0();
                z77 z77Var = this.v0;
                gl.e3(new bt(this, z77Var, z77Var.b0, (byte) 1), 50L);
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
        rkc rkcVar = this.j0;
        if (rkcVar != null) {
            rkcVar.u0(Math.round(f * 10.0f) / 10.0f);
        } else {
            rkc rkcVar2 = this.F0;
            if (rkcVar2 != null) {
                rkcVar2.u0(Math.round(f * 10.0f) / 10.0f);
            }
        }
        SharedPreferences.Editor putFloat = fg7.e1().edit().putFloat(z ? "musicPlaybackSpeed" : "playbackSpeed", f);
        if (z) {
            f2 = this.t0;
            str = "fastMusicPlaybackSpeed";
        } else {
            f2 = this.s0;
            str = "fastPlaybackSpeed";
        }
        putFloat.putFloat(str, f2).commit();
        or7.e().k(or7.M4, new Object[0]);
        if (this.U1) {
            return;
        }
        fo.B(f);
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        gl.d3(new lm3((Object) this, i, (byte) 20));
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
        z77 z77Var;
        if (this.Q && VoIPService.getSharedInstance() == null) {
            if (sensorEvent.sensor.getType() == 8) {
                if (r11.a) {
                    zd4.b("proximity changed to " + sensorEvent.values[0] + " max value = " + sensorEvent.sensor.getMaximumRange());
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
                                boolean z5 = r11.a;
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
            boolean z6 = (this.y0 || this.v0 != null || !wja.k(z) || !a.w || this.N || !this.O || this.s == null || this.X) ? false : z;
            boolean z7 = (wja.k(false) && (z77Var = this.v0) != null && (z77.Q4(z77Var.k) || this.v0.g4())) ? z : false;
            boolean z8 = this.J;
            boolean z9 = (this.F == 6 || this.w || System.currentTimeMillis() - this.x < 60) ? z : false;
            boolean z10 = (this.M || this.r) ? z : false;
            boolean z11 = ((z9 || z10) && !v() && !VoIPService.isAnyKindOfCallActive() && (z6 || z7) && !PhotoViewer.r0().V0()) ? z : false;
            PowerManager.WakeLock wakeLock = this.d;
            if (wakeLock != null) {
                if (wakeLock.isHeld()) {
                    if (!z11) {
                        if (r11.a) {
                            zd4.b("wake lock releasing (proximityDetected=" + z8 + ", accelerometerDetected=" + z9 + ", alreadyPlaying=" + z10 + ")");
                        }
                        this.d.release();
                    }
                } else if (z11) {
                    if (r11.a) {
                        zd4.b("wake lock acquiring (proximityDetected=" + z8 + ", accelerometerDetected=" + z9 + ", alreadyPlaying=" + z10 + ")");
                    }
                    this.d.acquire();
                }
            }
            if (this.J) {
                if (z11) {
                    if (z6 && this.M1 == null) {
                        if (!this.r) {
                            if (r11.a) {
                                zd4.b("start record");
                            }
                            this.M = z;
                            if (this.g1 == null) {
                                ov1 ov1Var = this.s;
                                ArrayList arrayList2 = ov1Var.M6;
                                as1 as1Var = ov1Var.a0;
                                if (as1Var == null || !as1Var.X0()) {
                                    int size = arrayList2.size() - 1;
                                    while (true) {
                                        if (size >= 0) {
                                            z77 z77Var2 = (z77) arrayList2.get(size);
                                            if ((z77.Q4(z77Var2.k) || z77Var2.g4()) && z77Var2.k.media_unread && !z77Var2.N3()) {
                                                MediaController z12 = z();
                                                if (z().V(z77Var2)) {
                                                    z3 = true;
                                                    arrayList = ov1Var.j6(z77Var2, true);
                                                } else {
                                                    z3 = true;
                                                    arrayList = null;
                                                }
                                                z12.u0(arrayList, z3);
                                            } else {
                                                size--;
                                            }
                                        } else if (ov1Var.getParentActivity() != null && ov1Var.getParentActivity().checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                            ov1Var.getParentActivity().requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 3);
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
                        if (r11.a) {
                            zd4.b("start listen");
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
                        if (r11.a) {
                            zd4.b("start listen by proximity only");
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
                    if (r11.a) {
                        zd4.b("stop record");
                    }
                    Z(false);
                    this.r = false;
                    this.P = false;
                } else if (this.M) {
                    if (r11.a) {
                        zd4.b("stop listen");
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

    public final void p(w20 w20Var) {
        TLRPC.TL_document tL_document;
        File file = (File) w20Var.b;
        this.k1 = file;
        long j = w20Var.a;
        this.l1 = j;
        byte[] bArr = (byte[]) w20Var.c;
        String str = null;
        K0(file, j, bArr == null ? null : (byte[]) bArr.clone());
        if (this.C1 == 3) {
            this.L1 = w20Var;
            e30 e30Var = this.G1;
            if (e30Var != null) {
                e30Var.b.o();
                e30Var.h = true;
                this.G1 = null;
            }
            b0(false);
            l0(false);
            return;
        }
        nv6.d0(this.i1).E1(this.n1, this.o1, null);
        if (this.C1 == 1) {
            mca f = mca.f(this.g1, null, file.getAbsolutePath(), this.n1, this.r1, this.s1, null, null, null, null, this.D1, this.E1, 0, this.F1 ? Integer.MAX_VALUE : 0, null, null, false);
            f.R = this.p1;
            f.T = this.q1;
            f.H = this.t1;
            f.K = this.u1;
            f.Q = 0L;
            oca.B(this.i1).q0(f);
        }
        or7 f2 = or7.f(this.i1);
        Integer valueOf = Integer.valueOf(this.h1);
        if (this.C1 == 2) {
            TLRPC.TL_document tL_document2 = this.g1;
            str = file.getAbsolutePath();
            tL_document = tL_document2;
        } else {
            tL_document = null;
        }
        f2.k(or7.r2, valueOf, tL_document, str);
        u(true);
    }

    public final void p0() {
        try {
            float f = this.Y != 1 ? 1.0f : 0.2f;
            rkc rkcVar = this.j0;
            if (rkcVar != null) {
                rkcVar.A0(fo.w() ? 0.0f : f * this.Q1);
                return;
            }
            rkc rkcVar2 = this.F0;
            if (rkcVar2 != null) {
                if (fo.w()) {
                    f = 0.0f;
                }
                rkcVar2.A0(f);
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final boolean q0(ArrayList arrayList, z77 z77Var, long j, boolean z, sr6 sr6Var, long j2) {
        HashMap hashMap;
        z77 z77Var2 = this.v0;
        ArrayList arrayList2 = this.S0;
        if (z77Var2 == z77Var) {
            int indexOf = arrayList2.indexOf(z77Var);
            if (indexOf >= 0) {
                this.V0 = indexOf;
            }
            return V(z77Var);
        }
        this.W0 = !z;
        this.Z0 = j;
        this.C0 = !arrayList2.isEmpty();
        n();
        this.D0 = sr6Var;
        this.b1 = j2;
        boolean z2 = false;
        if (!arrayList.isEmpty() && bh3.B(z77.B0(((z77) arrayList.get(0)).k))) {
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
            z77 z77Var3 = (z77) arrayList.get(size);
            if (z77Var3.I3()) {
                int e1 = z77Var3.e1();
                if (e1 > 0 || z2) {
                    i = Math.min(i, e1);
                    i2 = Math.max(i2, e1);
                }
                arrayList2.add(z77Var3);
                hashMap.put(Integer.valueOf(e1), z77Var3);
            }
            size--;
        }
        x0();
        int indexOf2 = arrayList2.indexOf(z77Var);
        this.V0 = indexOf2;
        if (indexOf2 == -1) {
            n();
            this.V0 = arrayList2.size();
            arrayList2.add(z77Var);
            hashMap.put(Integer.valueOf(z77Var.e1()), z77Var);
        }
        if (z77Var.I3() && !z77Var.r1) {
            if (wja.J0) {
                b();
            }
            if (z) {
                if (this.D0 == null) {
                    final nv6 d0 = nv6.d0(z77Var.K1);
                    final long B0 = z77.B0(z77Var.k);
                    final long j3 = this.b1;
                    final long j4 = i;
                    final long j5 = i2;
                    d0.getMessagesStorage().a.c(new Runnable() { // from class: tu6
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
                            tu6 tu6Var = this;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = new ArrayList();
                            int i3 = 0;
                            while (true) {
                                nv6 nv6Var = nv6.this;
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
                                        SQLiteDatabase sQLiteDatabase = nv6Var.getMessagesStorage().b;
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
                                        zd4.g(e, true);
                                        gl.d3(new vx4(nv6Var, j7, arrayList3, arrayList5, j6));
                                    }
                                } else {
                                    arrayList3 = arrayList4;
                                    if (i4 == 0) {
                                        if (bh3.B(j7)) {
                                            SQLiteDatabase sQLiteDatabase2 = nv6Var.getMessagesStorage().b;
                                            Locale locale2 = Locale.US;
                                            sQLiteCursor2 = sQLiteDatabase2.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j7 + " AND +mid > " + j8 + " AND type = 4 ORDER BY date DESC, mid DESC LIMIT 1000", new Object[0]);
                                        } else {
                                            SQLiteDatabase sQLiteDatabase3 = nv6Var.getMessagesStorage().b;
                                            Locale locale3 = Locale.US;
                                            sQLiteCursor2 = sQLiteDatabase3.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j7 + " AND +mid < " + j8 + " AND type = 4 ORDER BY date DESC, mid DESC LIMIT 1000", new Object[0]);
                                        }
                                    } else if (bh3.B(j7)) {
                                        SQLiteDatabase sQLiteDatabase4 = nv6Var.getMessagesStorage().b;
                                        Locale locale4 = Locale.US;
                                        r1 = 0;
                                        sQLiteCursor = sQLiteDatabase4.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j7 + " AND +mid < " + j9 + " AND type = 4 ORDER BY date DESC, mid DESC LIMIT 1000", new Object[0]);
                                        while (sQLiteCursor.next()) {
                                            try {
                                                NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(r1);
                                                if (byteBufferValue != 0) {
                                                    TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r1), r1);
                                                    TLdeserialize.readAttachPath(byteBufferValue, nv6Var.getUserConfig().n);
                                                    byteBufferValue.reuse();
                                                    if (z77.K3(TLdeserialize)) {
                                                        TLdeserialize.id = sQLiteCursor.intValue(1);
                                                        TLdeserialize.dialog_id = j7;
                                                        z3 = false;
                                                        arrayList6.add(0, new z77(nv6Var.currentAccount, TLdeserialize, false, true));
                                                    } else {
                                                        z3 = false;
                                                    }
                                                } else {
                                                    z3 = r1;
                                                }
                                                r1 = z3;
                                            } catch (Exception e2) {
                                                e = e2;
                                                zd4.g(e, true);
                                                gl.d3(new vx4(nv6Var, j7, arrayList3, arrayList5, j6));
                                            }
                                        }
                                        sQLiteCursor.dispose();
                                        i3 = i4 + 1;
                                        tu6Var = this;
                                        arrayList4 = arrayList3;
                                    } else {
                                        SQLiteDatabase sQLiteDatabase5 = nv6Var.getMessagesStorage().b;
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
                                tu6Var = this;
                                arrayList4 = arrayList3;
                                gl.d3(new vx4(nv6Var, j7, arrayList3, arrayList5, j6));
                            }
                            arrayList3 = arrayList4;
                            gl.d3(new vx4(nv6Var, j7, arrayList3, arrayList5, j6));
                        }
                    });
                } else {
                    this.a1 = ConnectionsManager.generateClassGuid();
                }
            }
        }
        return V(z77Var);
    }

    public final void r0(boolean z) {
        wn4 wn4Var;
        et9 et9Var = this.I0;
        if (et9Var == null || (wn4Var = et9Var.a.e) == null || wn4Var.P == z || wn4Var.j == null) {
            return;
        }
        wn4Var.P = z;
        if (z) {
            wn4Var.d();
        }
        AnimatorSet animatorSet = wn4Var.Q;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        wn4Var.Q = animatorSet2;
        animatorSet2.setDuration(150L);
        wn4Var.Q.setInterpolator(q53.f);
        wn4Var.Q.playTogether(ObjectAnimator.ofFloat(wn4Var.j, (Property<vn4, Float>) View.ALPHA, z ? 0.0f : 1.0f), ObjectAnimator.ofFloat(wn4Var.j, (Property<vn4, Float>) View.SCALE_X, z ? 0.8f : 1.0f), ObjectAnimator.ofFloat(wn4Var.j, (Property<vn4, Float>) View.SCALE_Y, z ? 0.8f : 1.0f));
        wn4Var.Q.start();
    }

    public final void s0(TextureView textureView, hx hxVar, FrameLayout frameLayout, boolean z) {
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
            this.N0 = hxVar != null && hxVar.d;
            this.H0 = textureView;
            if (this.I0 == null) {
                this.F0.z0(textureView);
            }
            this.M0 = hxVar;
            this.O0 = frameLayout;
            if (!this.Q0 || hxVar == null) {
                return;
            }
            hxVar.a(this.P0, 0);
        }
    }

    public final void t0() {
        this.M = true;
        AudioManager audioManager = pt7.p0;
        audioManager.setBluetoothScoOn(false);
        audioManager.setSpeakerphoneOn(false);
    }

    public final void u(boolean z) {
        File file;
        b0(false);
        l0(false);
        e30 e30Var = this.G1;
        if (e30Var != null) {
            e30Var.b.o();
            e30Var.h = true;
            this.G1 = null;
        }
        if (!z && (file = this.k1) != null) {
            d70.b(file);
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
                z77 z77Var = (z77) this.f0.get(i);
                this.g0.put(z77Var.e1(), z77Var);
            }
        }
    }

    public final Bitmap w() {
        hx hxVar;
        if (this.H0 != null && (hxVar = this.M0) != null && hxVar.getParent() != null && this.H0.isAvailable()) {
            try {
                return this.H0.getBitmap();
            } catch (Throwable th) {
                zd4.g(th, true);
            }
        }
        return null;
    }

    public final void w0(Bitmap bitmap) {
        if (this.F0 != null) {
            et9 et9Var = this.I0;
            if (et9Var != null) {
                et9Var.a.e();
            } else {
                if (this.K0 == null) {
                    return;
                }
                et9 et9Var2 = new et9();
                this.I0 = et9Var2;
                try {
                    et9Var2.b = et9Var2.a.i(this.K0, bitmap, true);
                } catch (Exception e) {
                    zd4.g(e, true);
                }
                if (et9Var2.b == null) {
                    this.I0 = null;
                    et9Var2.a();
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
    /* JADX WARN: Type inference failed for: r2v4, types: [r00] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final si2 x() {
        FileOutputStream fileOutputStream;
        pi2 pi2Var;
        pi2 pi2Var2;
        ?? r11;
        z77 z77Var = this.v0;
        FileOutputStream fileOutputStream2 = null;
        String str = null;
        if (z77Var != null) {
            ?? r2 = 1;
            r2 = 1;
            String y1 = z77Var.y1(true);
            String w1 = this.v0.w1(true);
            TLRPC.Document F0 = this.v0.F0();
            if (this.v0.g4() || z77.K4(this.v0.k) || this.v0.I3()) {
                z77 z77Var2 = this.v0;
                File file = (!z77Var2.y0 || z77Var2.k == null) ? null : new File(this.v0.k.attachPath);
                if (file == null || !file.exists()) {
                    ud4.H(this.v0.K1);
                    file = ud4.O(this.v0.k, false, true);
                }
                if (file != null && file.exists()) {
                    String t1 = this.v0.t1();
                    Uri parse = Uri.parse("file://" + file.getAbsolutePath());
                    pw6 pw6Var = new pw6(0);
                    r00 r00Var = this.E0;
                    if (r00Var != null) {
                        if (!TextUtils.isEmpty(r00Var.c)) {
                            pw6Var.b("com.google.android.gms.cast.metadata.TITLE", this.E0.c);
                        }
                        if (!TextUtils.isEmpty(this.E0.d)) {
                            pw6Var.b("com.google.android.gms.cast.metadata.ARTIST", this.E0.d);
                        }
                        if (!TextUtils.isEmpty(this.E0.f)) {
                            pw6Var.b("com.google.android.gms.cast.metadata.ALBUM_TITLE", this.E0.f);
                        }
                        if (!TextUtils.isEmpty(this.E0.e)) {
                            pw6Var.b("com.google.android.gms.cast.metadata.ALBUM_ARTIST", this.E0.e);
                        }
                        if (!TextUtils.isEmpty(this.E0.m)) {
                            pw6Var.b("com.google.android.gms.cast.metadata.COMPOSER", this.E0.m);
                        }
                        short s = this.E0.k;
                        Bundle bundle = pw6Var.b;
                        if (s != 0) {
                            r11 = "com.google.android.gms.cast.metadata.DISC_NUMBER";
                            pw6.c(2, "com.google.android.gms.cast.metadata.DISC_NUMBER");
                            bundle.putInt("com.google.android.gms.cast.metadata.DISC_NUMBER", s);
                        }
                        short s2 = this.E0.j;
                        FileOutputStream fileOutputStream3 = r11;
                        if (s2 != 0) {
                            pw6.c(2, "com.google.android.gms.cast.metadata.TRACK_NUMBER");
                            bundle.putInt("com.google.android.gms.cast.metadata.TRACK_NUMBER", s2);
                            fileOutputStream3 = "com.google.android.gms.cast.metadata.TRACK_NUMBER";
                        }
                        r00 r00Var2 = this.E0;
                        if (r00Var2.o != null) {
                            File file2 = r00Var2.q;
                            if (file2 == null || !file2.exists()) {
                                file2 = ddb.w(dgc.t0, "jpg");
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
                                                zd4.g(e, true);
                                                fileOutputStream3 = fileOutputStream;
                                            }
                                        } catch (Exception e2) {
                                            e = e2;
                                            zd4.g(e, true);
                                            if (fileOutputStream != null) {
                                                try {
                                                    fileOutputStream.close();
                                                } catch (Exception e3) {
                                                    zd4.g(e3, true);
                                                }
                                            }
                                            file2 = null;
                                            fileOutputStream3 = fileOutputStream;
                                            r2 = this.E0;
                                            r2.q = file2;
                                            if (file2 != null) {
                                                u07 u07Var = (u07) ni2.u().b;
                                                pi2Var = (pi2) u07Var.b;
                                                if (pi2Var != null) {
                                                }
                                                str = "/file" + Utilities.c.nextLong();
                                                pi2Var2 = (pi2) u07Var.b;
                                                if (pi2Var2 == null) {
                                                }
                                                pi2Var2.k(file2, str);
                                                pw6Var.a.add(new d3d(Uri.parse(pi2.i(pi2.h(), str)), 0, 0));
                                            }
                                            qi2 qi2Var = new qi2(t1, parse, "/player_" + this.v0.e1());
                                            qi2Var.e = y1;
                                            qi2Var.f = w1;
                                            qi2Var.h = pw6Var;
                                            return new si2(new ri2(qi2Var));
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        fileOutputStream2 = fileOutputStream3;
                                        if (fileOutputStream2 != null) {
                                            try {
                                                fileOutputStream2.close();
                                            } catch (Exception e4) {
                                                zd4.g(e4, r2);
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
                                u07 u07Var2 = (u07) ni2.u().b;
                                pi2Var = (pi2) u07Var2.b;
                                if (pi2Var != null) {
                                    Pair pair = pi2Var.i;
                                    if ((pair == null ? null : (File) pair.second) != null) {
                                        if (TextUtils.equals((pair == null ? null : (File) pair.second).getAbsolutePath(), file2.getAbsolutePath())) {
                                            Pair pair2 = ((pi2) u07Var2.b).i;
                                            if (pair2 != null) {
                                                str = (String) pair2.first;
                                            }
                                            pw6Var.a.add(new d3d(Uri.parse(pi2.i(pi2.h(), str)), 0, 0));
                                        }
                                    }
                                }
                                str = "/file" + Utilities.c.nextLong();
                                pi2Var2 = (pi2) u07Var2.b;
                                if (pi2Var2 == null) {
                                    pi2Var2 = new pi2();
                                    u07Var2.b = pi2Var2;
                                }
                                pi2Var2.k(file2, str);
                                pw6Var.a.add(new d3d(Uri.parse(pi2.i(pi2.h(), str)), 0, 0));
                            }
                        }
                    }
                    qi2 qi2Var2 = new qi2(t1, parse, "/player_" + this.v0.e1());
                    qi2Var2.e = y1;
                    qi2Var2.f = w1;
                    qi2Var2.h = pw6Var;
                    return new si2(new ri2(qi2Var2));
                }
            }
            rkc rkcVar = this.F0;
            if (rkcVar != null) {
                return rkcVar.Q(rw6.q(new StringBuilder(), F0 != null ? F0.id : this.v0.e1(), ""), y1, w1);
            }
            rkc rkcVar2 = this.j0;
            if (rkcVar2 != null) {
                return rkcVar2.Q(rw6.q(new StringBuilder(), F0 != null ? F0.id : this.v0.e1(), ""), y1, w1);
            }
        }
        return null;
    }

    public final void x0() {
        Collections.sort(this.S0, new ic6((byte) 3));
    }

    public final void y0(boolean z) {
        z77 z77Var = this.v0;
        if (z77Var != null) {
            byte b = 1;
            or7.f(z77Var.K1).k(or7.t2, Boolean.valueOf(this.M));
            rkc rkcVar = this.F0;
            if (rkcVar != null) {
                rkcVar.w0(this.M ? 0 : 3);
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
            rkc rkcVar2 = this.j0;
            boolean z2 = rkcVar2 != null;
            z77 z77Var2 = this.v0;
            float f = z77Var2.b0;
            int i = z77Var2.j0;
            if (z || rkcVar2 == null || !rkcVar2.c0() || i * f > 1.0f) {
                z77Var2.b0 = f;
            } else {
                z77Var2.b0 = 0.0f;
            }
            m(false, true, false, false);
            V(z77Var2);
            if (z) {
                if (z2) {
                    gl.e3(new sq6(this, z77Var2, b), 100L);
                } else {
                    U(z77Var2, true);
                }
            }
        }
    }

    public final void z0(z77 z77Var) {
        synchronized (this.A0) {
            Timer timer = this.z0;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.z0 = null;
                } catch (Exception e) {
                    zd4.g(e, true);
                }
            }
            z77Var.S0();
            Timer timer2 = new Timer();
            this.z0 = timer2;
            timer2.schedule(new mz2(this, z77Var, (byte) 2), 0L, 17L);
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
