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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class MediaController implements AudioManager.OnAudioFocusChangeListener, r18, SensorEventListener {
    public static final ConcurrentHashMap N1 = new ConcurrentHashMap();
    public static volatile MediaController O1;
    public static long P1;
    public static boolean Q1;
    public m07 A0;
    public volatile tz6 A1;
    public boolean B0;
    public boolean B1;
    public boolean C1;
    public boolean D1;
    public boolean E0;
    public d40 E1;
    public boolean F0;
    public g47 F1;
    public q07 G0;
    public float G1;
    public byte H;
    public y10 H0;
    public ValueAnimator H1;
    public int I;
    public b0d I0;
    public int J;
    public boolean J0;
    public rw J1;
    public long K;
    public TextureView K0;
    public boolean K1;
    public q4a L0;
    public n07 L1;
    public boolean M;
    public ImageView M0;
    public s07 M1;
    public boolean N;
    public LaunchActivity N0;
    public ViewGroup O0;
    public boolean P;
    public iy P0;
    public boolean Q;
    public boolean Q0;
    public boolean R;
    public FrameLayout R0;
    public boolean S;
    public float S0;
    public boolean T;
    public boolean T0;
    public float U;
    public zo7 U0;
    public byte Y;
    public int Y0;
    public boolean Z;
    public boolean Z0;
    public final n10 a;
    public boolean a0;
    public boolean b1;
    public SensorManager c;
    public boolean c0;
    public long c1;
    public PowerManager.WakeLock d;
    public int d1;
    public Sensor e;
    public u07 e0;
    public long e1;
    public Sensor f;
    public Sensor h;
    public boolean h0;
    public TLRPC.TL_document h1;
    public ArrayList i0;
    public SparseArray j0;
    public int j1;
    public File k1;
    public long l1;
    public long m1;
    public Sensor n;
    public long n1;
    public long o1;
    public boolean p0;
    public ij7 p1;
    public int q0;
    public ug7 q1;
    public boolean r;
    public String r0;
    public ug7 r1;
    public zw1 s;
    public long s0;
    public TL_stories.StoryItem s1;
    public yla t1;
    public byte v1;
    public boolean w;
    public boolean w1;
    public long x;
    public float x0;
    public int x1;
    public int y;
    public ug7 y0;
    public boolean y1;
    public ug7 z0;
    public volatile l40 z1;
    public final Object b = new Object();
    public long L = 0;
    public float O = -100.0f;
    public final float[] V = new float[3];
    public final float[] W = new float[3];
    public final float[] X = new float[3];
    public byte b0 = 0;
    public final ArrayList d0 = new ArrayList();
    public final ArrayList f0 = new ArrayList();
    public final HashMap g0 = new HashMap();
    public boolean k0 = false;
    public boolean l0 = false;
    public b0d m0 = null;
    public b0d n0 = null;
    public int o0 = 0;
    public float t0 = 1.0f;
    public float u0 = 1.0f;
    public float v0 = 1.0f;
    public float w0 = 1.0f;
    public Timer C0 = null;
    public final Object D0 = new Object();
    public final ArrayList V0 = new ArrayList();
    public final HashMap W0 = new HashMap();
    public final ArrayList X0 = new ArrayList();
    public final boolean[] a1 = {false, false};
    public final int[] f1 = {ConnectionsManager.DEFAULT_DATACENTER_ID, ConnectionsManager.DEFAULT_DATACENTER_ID};
    public final b07 g1 = new b07(this);
    public int i1 = -1;
    public final Object u1 = new Object();
    public final wf0 I1 = new wf0(this, 7);

    public MediaController() {
        byte b = 1;
        this.a = new n10(this, b);
        Utilities.e.b(new sz6(this, (byte) 0));
        cm.f3(new sz6(this, b));
    }

    public static int B(String str) {
        int i;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(str);
            i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(20));
        } catch (Exception e) {
            pj4.g(e, true);
            i = 0;
        }
        try {
            mediaMetadataRetriever.release();
        } catch (Throwable th) {
            pj4.g(th, true);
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
                                pj4.g(e, true);
                                return true;
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e3) {
                pj4.g(e3, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    pj4.g(e4, true);
                }
            }
            throw th;
        }
    }

    public static void G0(File file, File file2, OutputStream outputStream, boolean[] zArr) {
        String n = wz8.n(file2.length(), "<?xpacket begin=\"\ufeff\" id=\"W5M0MpCehiHzreSzNTczkc9d\"?><x:xmpmeta xmlns:x=\"adobe:ns:meta/\"><rdf:RDF xmlns:rdf=\"http://www.w3.org/1999/02/22-rdf-syntax-ns#\"><rdf:Description rdf:about=\"\" xmlns:GCamera=\"http://ns.google.com/photos/1.0/camera/\" xmlns:Container=\"http://ns.google.com/photos/1.0/container/\" xmlns:Item=\"http://ns.google.com/photos/1.0/container/item/\" GCamera:MotionPhoto=\"1\" GCamera:MotionPhotoVersion=\"1\" GCamera:MotionPhotoPresentationTimestampUs=\"0\"><Container:Directory><rdf:Seq><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"image/jpeg\" Item:Semantic=\"Primary\" Item:Length=\"0\" Item:Padding=\"0\"/></rdf:li><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"video/mp4\" Item:Semantic=\"MotionPhoto\" Item:Length=\"", "\" Item:Padding=\"0\"/></rdf:li></rdf:Seq></Container:Directory></rdf:Description></rdf:RDF></x:xmpmeta><?xpacket end=\"w\"?>");
        byte[] bytes = "http://ns.adobe.com/xap/1.0/\u0000".getBytes("UTF-8");
        byte[] bytes2 = n.getBytes("UTF-8");
        int length = bytes.length + bytes2.length + 2;
        if (length > 65535) {
            nn6.o(le9.l(length, "XMP segment too large: "));
            return;
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            int read = fileInputStream.read();
            int read2 = fileInputStream.read();
            if (read != 255 || read2 != 216) {
                throw new IOException("Not a JPEG: " + file);
            }
            outputStream.write(v18.d4);
            outputStream.write(v18.s3);
            outputStream.write(v18.d4);
            outputStream.write(v18.B3);
            outputStream.write((length >> 8) & v18.d4);
            outputStream.write(length & v18.d4);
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
                                    pj4.g(e, true);
                                    return true;
                                }
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e3) {
                pj4.g(e3, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    pj4.g(e4, true);
                }
            }
            throw th;
        }
    }

    public static void M() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            cm.f3(new us6((byte) 2));
        } else {
            t25.a().b(0);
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
                int C = (int) (((int) cyb.C(f, 2000.0f, 1000.0f, 1.13f)) / (921600.0f / (i5 * i4)));
                return i3 >= C ? min : min > i6 ? i6 : Math.max(min, C);
            }
            i6 = 2600000;
        }
        f = 1.0f;
        int min2 = (int) (((int) (i3 / Math.min(i / i4, i2 / i5))) * f2);
        int C2 = (int) (((int) cyb.C(f, 2000.0f, 1000.0f, 1.13f)) / (921600.0f / (i5 * i4)));
        if (i3 >= C2) {
        }
    }

    public static void a0(String str, String str2, Context context, yvc yvcVar) {
        ee eeVar;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || context == null) {
            return;
        }
        File file = new File(str);
        File file2 = new File(str2);
        if (!file.exists() || !file2.exists()) {
            b0(str, context, 0, null, null, yvcVar);
            return;
        }
        if (cm.J1(Uri.fromFile(file), 0) || cm.J1(Uri.fromFile(file2), 0)) {
            return;
        }
        byte b = 1;
        boolean[] zArr = {false};
        boolean[] zArr2 = new boolean[1];
        try {
            ee eeVar2 = new ee(2, null, context);
            eeVar2.n(on6.M0(2131748461, null));
            eeVar2.setCanceledOnTouchOutside(false);
            eeVar2.setCancelable(true);
            eeVar2.setOnCancelListener(new dq1(zArr, (byte) 3));
            cm.g3(new uz6(zArr2, eeVar2, b), 250L);
            eeVar = eeVar2;
        } catch (Exception e) {
            pj4.g(e, true);
            eeVar = null;
        }
        new Thread(new rl7(file, file2, zArr, yvcVar, eeVar, zArr2)).start();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b0(String str, Context context, int i, String str2, String str3, yvc yvcVar) {
        File file;
        ee eeVar;
        if (str == null || context == null) {
            return;
        }
        byte b = 0;
        if (!TextUtils.isEmpty(str)) {
            File file2 = new File(str);
            if (file2.exists() && !cm.J1(Uri.fromFile(file2), 0)) {
                file = file2;
                if (file == null) {
                    boolean[] zArr = {false};
                    if (file.exists()) {
                        boolean[] zArr2 = new boolean[1];
                        if (i != 0) {
                            try {
                                ee eeVar2 = new ee(2, null, context);
                                eeVar2.n(on6.M0(2131748461, null));
                                eeVar2.setCanceledOnTouchOutside(false);
                                eeVar2.setCancelable(true);
                                eeVar2.setOnCancelListener(new dq1(zArr, (byte) 2));
                                cm.g3(new uz6(zArr2, eeVar2, b), 250L);
                                eeVar = eeVar2;
                            } catch (Exception e) {
                                pj4.g(e, true);
                            }
                            new Thread(new zl0(i, file, str2, eeVar, zArr, str3, yvcVar, zArr2)).start();
                            return;
                        }
                        eeVar = null;
                        new Thread(new zl0(i, file, str2, eeVar, zArr, str3, yvcVar, zArr2)).start();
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
            String E = kj4.E(file);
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
                    str = cm.q0(0, E);
                }
                contentUri = MediaStore.Images.Media.getContentUri("external_primary");
                contentValues.put("relative_path", new File(Environment.DIRECTORY_PICTURES, "Telegram") + File.separator);
                contentValues.put("_display_name", str);
                contentValues.put("mime_type", mimeTypeFromExtension);
            } else if (i == 1) {
                if (str == null) {
                    str = cm.q0(1, E);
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
                cm.D(fileInputStream, a.b.getContentResolver().openOutputStream(insert));
                fileInputStream.close();
            }
            return insert;
        } catch (Exception e) {
            pj4.g(e, true);
            return null;
        }
    }

    public static native boolean cropOpusFile(String str, String str2, long j, long j2);

    public static void d0(Context context, k5 k5Var, ArrayList arrayList, lr7 lr7Var) {
        if (arrayList.isEmpty()) {
            return;
        }
        l07 l07Var = new l07(context, k5Var, arrayList, lr7Var);
        cm.g3(new k07(l07Var, (byte) 2), 250L);
        new Thread(new k07(l07Var, (byte) 3)).start();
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
        if (hwa.q0 && !uhf.d("android.permission.BLUETOOTH_CONNECT")) {
            hwa.q0 = false;
            hwa.x();
        }
        if (!(audioManager.isBluetoothScoAvailableOffCall() && hwa.q0) && z) {
            return;
        }
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter != null) {
            try {
            } catch (SecurityException unused) {
                return;
            } catch (Throwable th) {
                pj4.g(th, true);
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
    
        pj4.g(r0, true);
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
    public static String o(long j, Uri uri, String str) {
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
                String r = kj4.r(w(uri));
                if (r == null) {
                    int p = hwa.p();
                    hwa.x();
                    Locale locale = Locale.US;
                    r = p + "." + str;
                }
                file = cm.i1();
                try {
                    file.mkdirs();
                    if (!cm.J1(Uri.fromFile(file), 0)) {
                        int i3 = 0;
                        do {
                            File i1 = cm.i1();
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
                                    if (cm.J1(null, ((Integer) r8.invoke(fileInputStream.getFD(), null)).intValue())) {
                                        try {
                                            inputStream.close();
                                        } catch (Exception e) {
                                            pj4.g(e, true);
                                        }
                                        if (j > 0) {
                                        }
                                    }
                                } catch (Throwable th2) {
                                    pj4.g(th2, true);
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
                                                    pj4.g(e2, true);
                                                }
                                                try {
                                                    r8.close();
                                                } catch (Exception e3) {
                                                    pj4.g(e3, true);
                                                }
                                                if (j > 0) {
                                                }
                                            }
                                        }
                                    } catch (Exception e4) {
                                        e = e4;
                                        i2 = i;
                                        pj4.g(e, true);
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                            } catch (Exception e5) {
                                                pj4.g(e5, true);
                                            }
                                        }
                                        if (r8 != 0) {
                                            try {
                                                r8.close();
                                            } catch (Exception e6) {
                                                pj4.g(e6, true);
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
                                                pj4.g(e7, true);
                                            }
                                        }
                                        if (fileOutputStream != null) {
                                            try {
                                                fileOutputStream.close();
                                            } catch (Exception e8) {
                                                pj4.g(e8, true);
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
            pj4.g(e13, true);
        }
        if (j > 0) {
            file.delete();
        }
        return absolutePath;
    }

    public static File p(String str) {
        File file;
        try {
            File i1 = cm.i1();
            i1.mkdirs();
            if (cm.J1(Uri.fromFile(i1), 0)) {
                return null;
            }
            int i = 0;
            do {
                File i12 = cm.i1();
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
            pj4.g(e, true);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int q(int i, int i2, int i3, boolean z) {
        MediaCodec createEncoderByType;
        String str = i + "" + i2 + "" + i3;
        ConcurrentHashMap concurrentHashMap = N1;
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

    public static int r(MediaExtractor mediaExtractor, boolean z) {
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

    public static boolean t() {
        try {
            for (AudioDeviceInfo audioDeviceInfo : t38.s0.getDevices(2)) {
                int type = audioDeviceInfo.getType();
                if ((type == 8 || type == 7 || type == 26 || type == 27 || type == 4 || type == 3) && audioDeviceInfo.isSink()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            pj4.g(e, true);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0054 A[Catch: Exception -> 0x0067, TryCatch #4 {Exception -> 0x0067, blocks: (B:7:0x0008, B:12:0x0054, B:14:0x0061, B:44:0x004d), top: B:6:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String w(Uri uri) {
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
                    pj4.g(e, true);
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
            pj4.g(e3, true);
            return "";
        }
    }

    public static MediaController x() {
        MediaController mediaController;
        MediaController mediaController2 = O1;
        if (mediaController2 != null) {
            return mediaController2;
        }
        synchronized (MediaController.class) {
            mediaController = O1;
            if (mediaController == null) {
                mediaController = new MediaController();
                O1 = mediaController;
            }
        }
        return mediaController;
    }

    public final long A(ug7 ug7Var) {
        long j;
        ug7 ug7Var2 = this.y0;
        if (this.I0 == null || this.m0 != null || ug7Var == null || ug7Var2 == null || !K(ug7Var)) {
            return z(ug7Var);
        }
        try {
            b0d b0dVar = this.I0;
            long S = b0dVar.S();
            v1b v1bVar = b0dVar.i0;
            if (v1bVar != null) {
                long nanoTime = System.nanoTime();
                synchronized (v1bVar) {
                    long j2 = Long.MIN_VALUE;
                    long j3 = -1;
                    for (int i = 0; i < v1bVar.d; i++) {
                        long j4 = v1bVar.a[i];
                        if (j4 <= nanoTime && j4 > j2) {
                            j3 = v1bVar.b[i];
                            j2 = j4;
                        }
                    }
                    j = j3 < 0 ? -1L : j3 / 1000;
                }
                if (j >= 0 && Math.abs(j - S) <= 500) {
                    return j;
                }
            }
            return S;
        } catch (Exception unused) {
            return -1L;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A0(final int i, int i2, boolean z, boolean z2) {
        if (!this.B1) {
            this.B0 = false;
            this.r = false;
            this.S = false;
            return;
        }
        d40 d40Var = this.E1;
        if (d40Var != null) {
            this.E1 = null;
            if (i == 0) {
                s(false);
                return;
            }
            this.v1 = i;
            this.w1 = z;
            this.x1 = i2;
            this.y1 = z2;
            n(d40Var);
            return;
        }
        if (this.C1) {
            if (this.v1 == 3) {
                this.v1 = i;
                this.w1 = z;
                this.x1 = i2;
                this.y1 = z2;
                if (i == 0) {
                    if (this.z1 != null) {
                        l40 l40Var = this.z1;
                        l40Var.h = false;
                        l40Var.b.b();
                    }
                    s(false);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2 && this.z1 != null && this.z1.b()) {
            this.B0 = false;
            this.r = false;
            this.S = false;
            return;
        }
        if (this.A1 != null) {
            cm.r(this.A1);
            this.A1 = null;
        }
        this.C1 = true;
        this.v1 = i;
        this.w1 = z;
        this.x1 = i2;
        this.y1 = z2;
        if (this.z1 == null) {
            s(false);
        } else {
            l40 l40Var2 = this.z1;
            if (i == 0) {
                l40Var2.h = false;
                l40Var2.b.b();
                s(false);
            } else {
                l40Var2.h = true;
                a50 a50Var = l40Var2.b;
                a50Var.getClass();
                a50.s();
                int i3 = a50Var.e().a;
                if (l40Var2.h && (i3 == 3 || i3 == 5)) {
                    l40Var2.h = false;
                    l40Var2.b.i();
                }
            }
        }
        try {
            this.O0.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        final int i4 = this.j1;
        final int i5 = this.i1;
        cm.f3(new Runnable() { // from class: wz6
            @Override // java.lang.Runnable
            public final void run() {
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                v18.f(i4).k(v18.p2, Integer.valueOf(i5), Integer.valueOf(i == 2 ? 1 : 0));
            }
        });
    }

    public final void B0(boolean z) {
        if (this.B1) {
            this.D1 = z;
            if (this.z1 != null) {
                if (this.z1.b()) {
                    W(true);
                    h0(true);
                }
                l40 l40Var = this.z1;
                a50 a50Var = l40Var.b;
                a50Var.getClass();
                a50.s();
                int i = a50Var.e().a;
                if (i == 6) {
                    l40Var.j = !l40Var.j;
                    return;
                }
                l40Var.j = false;
                if (i == 3) {
                    l40Var.b.o();
                    return;
                }
                if (i == 5) {
                    a50 a50Var2 = l40Var.b;
                    a50Var2.getClass();
                    a50.s();
                    if (a50Var2.G == 5) {
                        a50Var2.h.b("resume requested: trim=" + a50Var2.r + ".." + a50Var2.s + ", sourceDurationMs=" + a50Var2.k());
                        a50Var2.r();
                        a50Var2.u(6);
                        x40 x40Var = a50Var2.z;
                        if (x40Var == null) {
                            a50Var2.h(new IllegalStateException("Output generation is missing"));
                            return;
                        }
                        long j = a50Var2.r;
                        long j2 = a50Var2.s;
                        boolean z2 = j2 >= a50.t(a50Var2.p);
                        a50Var2.l(1);
                        long j3 = ((j2 - j) * 48000) / 1000;
                        a50Var2.p = j3;
                        a50Var2.r = 0L;
                        a50Var2.s = a50.t(j3);
                        a50Var2.d();
                        a50Var2.h.b("resume prefix selected: source=" + x40Var.b.getName() + ", trim=" + j + ".." + j2);
                        File file = x40Var.b;
                        if (z2) {
                            j2 = -1;
                        }
                        a50Var2.w(j, j2, file);
                    }
                }
            }
        }
    }

    public final boolean C() {
        ArrayList arrayList;
        ug7 ug7Var = this.y0;
        return ug7Var == null || !(ug7.W4(ug7Var.k) || this.y0.l4()) || (arrayList = this.i0) == null || arrayList.size() <= 1 || !this.i0.contains(this.y0) || this.i0.indexOf(this.y0) >= this.i0.size() - 1;
    }

    public final boolean C0(int i, ArrayList arrayList) {
        ug7 ug7Var;
        int i2;
        ug7 ug7Var2;
        int i3 = this.Y0;
        boolean z = ConnectionsManager.getInstance(ztc.w0).getConnectionState() == 2;
        this.Y0 += i;
        if (z) {
            while (this.Y0 < arrayList.size() && (i2 = this.Y0) >= 0 && ((ug7Var2 = (ug7) arrayList.get(i2)) == null || !ug7Var2.z0)) {
                this.Y0 += i;
            }
        }
        if (this.Y0 < arrayList.size() && this.Y0 >= 0) {
            return false;
        }
        this.Y0 = this.Y0 >= arrayList.size() ? 0 : arrayList.size() - 1;
        if (z) {
            while (true) {
                int i4 = this.Y0;
                if (i4 < 0 || i4 >= arrayList.size()) {
                    break;
                }
                int i5 = this.Y0;
                if (i > 0) {
                    if (i5 > i3) {
                        break;
                    }
                    ug7Var = (ug7) arrayList.get(i5);
                    if (ug7Var == null && ug7Var.z0) {
                        break;
                    }
                    this.Y0 += i;
                } else {
                    if (i5 < i3) {
                        break;
                    }
                    ug7Var = (ug7) arrayList.get(i5);
                    if (ug7Var == null) {
                    }
                    this.Y0 += i;
                }
            }
            if (this.Y0 >= arrayList.size() || this.Y0 < 0) {
                this.Y0 = this.Y0 < arrayList.size() ? arrayList.size() - 1 : 0;
            }
        }
        return true;
    }

    public final boolean D() {
        if (this.h1 == null) {
            return false;
        }
        if (!J()) {
            return true;
        }
        zw1 zw1Var = this.s;
        return zw1Var != null && this.i1 == zw1Var.getClassGuid();
    }

    public final void D0() {
        ug7 ug7Var = this.y0;
        if (ug7Var != null && G() && this.l0 && (ug7.W4(ug7Var.k) || ug7Var.N3())) {
            Q(ug7Var);
        }
        this.l0 = false;
    }

    public final void E() {
        ImageView imageView = this.M0;
        if (imageView != null) {
            cm.E2(imageView);
            this.M0.setImageDrawable(null);
            this.M0 = null;
        }
    }

    public final void E0(File file, long j, byte[] bArr) {
        TLRPC.TL_document tL_document = this.h1;
        if (tL_document == null) {
            return;
        }
        tL_document.date = ConnectionsManager.getInstance(this.j1).getCurrentTime();
        this.h1.size = (int) file.length();
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
        tL_documentAttributeAudio.voice = true;
        tL_documentAttributeAudio.waveform = bArr;
        if (bArr != null) {
            tL_documentAttributeAudio.flags |= 4;
        }
        tL_documentAttributeAudio.duration = j / 1000.0d;
        this.h1.attributes.clear();
        this.h1.attributes.add(tL_documentAttributeAudio);
    }

    public final void F0(ug7 ug7Var, int[] iArr, boolean z, boolean z2, int i) {
        ug7 ug7Var2;
        if (this.I0 != null) {
            if (i == 4 || i == 1) {
                try {
                    this.N0.getWindow().clearFlags(128);
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            } else {
                try {
                    this.N0.getWindow().addFlags(128);
                } catch (Exception e2) {
                    pj4.g(e2, true);
                }
            }
            b07 b07Var = this.g1;
            if (i == 3) {
                this.J0 = true;
                ug7 ug7Var3 = this.y0;
                if (ug7Var3 != null && (ug7.Q4(ug7Var3.k) || this.y0.l4())) {
                    cm.r(b07Var);
                    kj4.H(ug7Var.K1).b0(this.y0.F0(), true, false);
                }
                this.T0 = true;
                return;
            }
            if (i == 2) {
                if (!z2 || (ug7Var2 = this.y0) == null) {
                    return;
                }
                if (ug7.Q4(ug7Var2.k) || this.y0.l4()) {
                    if (this.J0) {
                        b07Var.run();
                        return;
                    } else {
                        cm.g3(b07Var, 1000L);
                        return;
                    }
                }
                return;
            }
            if (this.I0.c0() && i == 4) {
                ug7 ug7Var4 = this.y0;
                if (ug7Var4 == null || !ug7.Q4(ug7Var4.k) || z || (iArr != null && iArr[0] >= 4)) {
                    if (Y()) {
                        return;
                    }
                    l(true, C(), true, false);
                } else {
                    this.I0.o0(0L);
                    if (iArr != null) {
                        iArr[0] = iArr[0] + 1;
                    }
                }
            }
        }
    }

    public final boolean G() {
        return this.k0 || this.E0;
    }

    public final boolean H(ug7 ug7Var) {
        ug7 ug7Var2;
        boolean z;
        if (ug7Var != null && ug7Var.j2) {
            return false;
        }
        if ((this.m0 == null && this.I0 == null) || ug7Var == null || (ug7Var2 = this.y0) == null) {
            return false;
        }
        long j = ug7Var2.T;
        if (j != 0 && j == ug7Var.T) {
            z = this.E0;
        } else {
            if (!K(ug7Var)) {
                return false;
            }
            z = this.E0;
        }
        return !z;
    }

    public final boolean I() {
        return (this.A1 == null && this.h1 == null) ? false : true;
    }

    public final boolean J() {
        return this.B1 && this.z1 != null && this.z1.b();
    }

    public final boolean K(ug7 ug7Var) {
        ug7 ug7Var2 = this.y0;
        if (ug7Var2 != null && ug7.B0(ug7Var2.k) == ug7.B0(ug7Var.k) && this.y0.f1() == ug7Var.f1()) {
            if ((this.y0.T == 0) == (ug7Var.T == 0)) {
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
        ug7 ug7Var;
        int i;
        long j;
        long j2;
        long j3;
        TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal;
        zo7 zo7Var = this.U0;
        if (zo7Var != null) {
            zo7Var.b();
            return;
        }
        if (this.b1 || (ug7Var = this.y0) == null || ug7Var.r1 || gl3.B(ug7.B0(ug7Var.k)) || (i = this.d1) == 0) {
            return;
        }
        q07 q07Var = this.G0;
        byte b = 0;
        if (q07Var == null) {
            boolean[] zArr = this.a1;
            boolean z = zArr[0];
            int[] iArr = this.f1;
            if (!z) {
                this.b1 = true;
                l47.d0(k5.a(this.y0.K1).a).Q0(ug7.B0(this.y0.k), 50, iArr[0], 0, 4, this.e1, 1, this.d1, 0, null, null);
                return;
            } else {
                if (this.c1 == 0 || zArr[1]) {
                    return;
                }
                this.b1 = true;
                l47.d0(k5.a(this.y0.K1).a).Q0(this.c1, 50, iArr[0], 0, 4, 0L, 1, this.d1, 0, null, null);
                return;
            }
        }
        if (q07Var.g) {
            return;
        }
        ArrayList arrayList = this.V0;
        if (arrayList.isEmpty()) {
            return;
        }
        int i2 = ((ug7) arrayList.get(0)).K1;
        if (this.G0.c != 0) {
            TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
            q07 q07Var2 = this.G0;
            tL_messages_search.q = q07Var2.a;
            tL_messages_search.limit = 20;
            hp4 hp4Var = q07Var2.b;
            tL_messages_search.filter = hp4Var == null ? new TLRPC.TL_inputMessagesFilterEmpty() : hp4Var.e;
            tL_messages_search.peer = ep7.s1(k5.a(i2).a).j1(this.G0.c);
            tL_messages_search.offset_id = ((ug7) y40.g(1, arrayList)).f1();
            q07 q07Var3 = this.G0;
            long j4 = q07Var3.d;
            if (j4 > 0) {
                tL_messages_search.min_date = (int) (j4 / 1000);
            }
            long j5 = q07Var3.e;
            tL_messages_searchGlobal = tL_messages_search;
            if (j5 > 0) {
                tL_messages_search.min_date = (int) (j5 / 1000);
                tL_messages_searchGlobal = tL_messages_search;
            }
        } else {
            TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = new TLRPC.TL_messages_searchGlobal();
            tL_messages_searchGlobal2.limit = 20;
            q07 q07Var4 = this.G0;
            tL_messages_searchGlobal2.q = q07Var4.a;
            tL_messages_searchGlobal2.filter = q07Var4.b.e;
            ug7 ug7Var2 = (ug7) y40.g(1, arrayList);
            tL_messages_searchGlobal2.offset_id = ug7Var2.f1();
            q07 q07Var5 = this.G0;
            tL_messages_searchGlobal2.offset_rate = q07Var5.h;
            tL_messages_searchGlobal2.flags |= 1;
            tL_messages_searchGlobal2.folder_id = q07Var5.i ? 1 : 0;
            TLRPC.Peer peer = ug7Var2.k.peer_id;
            long j6 = peer.channel_id;
            if (j6 == 0) {
                j6 = peer.chat_id;
                if (j6 == 0) {
                    j = peer.user_id;
                    tL_messages_searchGlobal2.offset_peer = ep7.s1(i2).j1(j);
                    q07 q07Var6 = this.G0;
                    j2 = q07Var6.d;
                    if (j2 > 0) {
                        tL_messages_searchGlobal2.min_date = (int) (j2 / 1000);
                    }
                    j3 = q07Var6.e;
                    tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    if (j3 > 0) {
                        tL_messages_searchGlobal2.min_date = (int) (j3 / 1000);
                        tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    }
                }
            }
            j = -j6;
            tL_messages_searchGlobal2.offset_peer = ep7.s1(i2).j1(j);
            q07 q07Var62 = this.G0;
            j2 = q07Var62.d;
            if (j2 > 0) {
            }
            j3 = q07Var62.e;
            tL_messages_searchGlobal = tL_messages_searchGlobal2;
            if (j3 > 0) {
            }
        }
        this.b1 = true;
        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_searchGlobal, new xz6(this, i, i2, b));
    }

    public final boolean P(ug7 ug7Var, boolean z) {
        if ((this.m0 != null || this.I0 != null) && ug7Var != null && this.y0 != null && K(ug7Var)) {
            y0();
            try {
                if (this.m0 == null) {
                    b0d b0dVar = this.I0;
                    if (b0dVar != null) {
                        b0dVar.f0();
                    }
                } else if (!z || hp.w() || ug7.W4(this.y0.k) || this.y0.M0() * (1.0f - this.y0.b0) <= 1.0d || !LaunchActivity.K1) {
                    this.m0.f0();
                } else {
                    ValueAnimator valueAnimator = this.H1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllUpdateListeners();
                        this.H1.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                    this.H1 = ofFloat;
                    ofFloat.addUpdateListener(this.I1);
                    this.H1.setDuration(300L);
                    this.H1.addListener(new g15((Object) this, (byte) 23));
                    this.H1.start();
                }
                this.k0 = true;
                v18.f(this.y0.K1).k(v18.i2, Integer.valueOf(this.y0.f1()));
                try {
                    hp.b(1);
                    if (!this.K1) {
                        if (yk2.A().I()) {
                            yk2.A().b0(v());
                        }
                        hp.z(false);
                    }
                    return true;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return true;
                }
            } catch (Exception e2) {
                pj4.g(e2, true);
                this.k0 = false;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:324:0x0128, code lost:
    
        if (r41.M1 == null) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x017d, code lost:
    
        if (r4 == false) goto L87;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0482 A[Catch: Exception -> 0x04fc, TryCatch #5 {Exception -> 0x04fc, blocks: (B:111:0x03a4, B:112:0x03a9, B:113:0x03ae, B:115:0x03ba, B:116:0x03ca, B:118:0x03cf, B:119:0x0431, B:121:0x0437, B:122:0x043f, B:124:0x0445, B:126:0x044b, B:128:0x0455, B:130:0x0459, B:132:0x045f, B:133:0x046b, B:135:0x0482, B:136:0x0487, B:137:0x0497, B:139:0x049d, B:141:0x04a1, B:142:0x04aa, B:145:0x04b3, B:147:0x04c1, B:149:0x04c5, B:150:0x04cd, B:215:0x04f2, B:217:0x0462, B:218:0x048d, B:220:0x0491, B:242:0x03e0, B:244:0x03ea, B:246:0x03f7, B:250:0x040f, B:251:0x0413, B:253:0x0421, B:256:0x03dd, B:241:0x03d5), top: B:99:0x0373, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0511  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x054b A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x012f  */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16, types: [b0d, ug7] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r8v12, types: [pvf, vzc] */
    /* JADX WARN: Type inference failed for: r8v13, types: [java.lang.StringBuilder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Q(final ug7 ug7Var) {
        boolean z;
        long j;
        boolean z2;
        File file;
        final File N;
        String str;
        int[] iArr;
        final ug7 ug7Var2;
        PowerManager.WakeLock wakeLock;
        ug7 ug7Var3;
        ?? r6;
        ug7 ug7Var4;
        m07 m07Var;
        byte[] bArr;
        ug7 ug7Var5;
        ug7 ug7Var6;
        boolean z3;
        int i = v18.g2;
        int i2 = v18.i2;
        if (ug7Var == null) {
            return false;
        }
        h();
        byte b = 1;
        if (!(this.m0 == null && this.I0 == null) && K(ug7Var)) {
            if (this.k0 && ((this.m0 != null || this.I0 != null) && this.y0 != null && K(ug7Var))) {
                try {
                    u0(this.y0);
                    ValueAnimator valueAnimator = this.H1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        this.H1.cancel();
                    }
                    if (ug7.W4(ug7Var.k) || ug7Var.l4()) {
                        this.G1 = 1.0f;
                        l0();
                    } else {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.G1, 1.0f);
                        this.H1 = ofFloat;
                        ofFloat.addUpdateListener(this.I1);
                        this.H1.setDuration(300L);
                        this.H1.start();
                    }
                    b0d b0dVar = this.m0;
                    if (b0dVar != null) {
                        b0dVar.g0();
                    } else {
                        b0d b0dVar2 = this.I0;
                        if (b0dVar2 != null) {
                            b0dVar2.g0();
                        }
                    }
                    d(ug7Var);
                    this.k0 = false;
                    v18.f(this.y0.K1).k(i2, Integer.valueOf(this.y0.f1()));
                    try {
                        hp.b(1);
                        if (!this.K1) {
                            hp.z(true);
                        }
                    } catch (Exception e) {
                        pj4.g(e, true);
                    }
                } catch (Exception e2) {
                    pj4.g(e2, true);
                }
            }
            if (!hwa.k(true)) {
                v0(this.s);
            }
            return true;
        }
        if (!ug7Var.S3() && ug7Var.k.media_unread) {
            ep7.s1(ug7Var.K1).z3(ug7Var);
        }
        boolean z4 = !this.F0;
        ug7 ug7Var7 = this.y0;
        if (ug7Var7 != null) {
            if ((ug7Var7.N3() && ug7.W4(ug7Var.k)) || ug7Var.l4() || ug7.Q4(ug7Var.k)) {
                ug7 ug7Var8 = this.y0;
                if (ug7Var8 != null && ug7Var8.N3() && !this.V0.isEmpty()) {
                    this.M1 = new s07(this.y0);
                }
                z3 = true;
                if (!this.F0) {
                    this.y0.M5();
                    v18.f(this.y0.K1).k(i, Integer.valueOf(this.y0.f1()), 0);
                }
                z = z3;
                z4 = false;
            }
            z3 = false;
            if (!this.F0) {
            }
            z = z3;
            z4 = false;
        } else {
            z = false;
        }
        k(z4, false);
        this.r0 = null;
        this.s0 = 0L;
        this.F0 = false;
        this.x0 = 0.0f;
        String str2 = ug7Var.k.attachPath;
        if (str2 == null || str2.length() <= 0) {
            j = 0;
            z2 = false;
        } else {
            j = 0;
            file = new File(ug7Var.k.attachPath);
            z2 = file.exists();
        }
        file = null;
        if (file != null) {
            N = file;
        } else {
            kj4.H(ug7Var.K1);
            N = kj4.N(ug7Var.k);
        }
        boolean z5 = hwa.w0 && !((!ug7Var.N3() && !ug7Var.l4() && (!ug7Var.M4() || !ug7Var.B())) || ug7Var.X5() || gl3.B(ug7Var.A0()));
        if (N != file && !(z2 = N.exists()) && !z5) {
            kj4.H(ug7Var.K1).Z(ug7Var.F0(), ug7Var, 0, ug7Var.X5() ? 2 : 0);
            this.E0 = true;
            this.k0 = false;
            this.H0 = null;
            this.y0 = ug7Var;
            if (b()) {
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) MusicPlayerService.class));
                } catch (Throwable th) {
                    pj4.f(th);
                }
            } else {
                a.b.stopService(new Intent(a.b, (Class<?>) MusicPlayerService.class));
            }
            v18.f(this.y0.K1).k(i2, Integer.valueOf(this.y0.f1()));
            return true;
        }
        boolean z6 = z2;
        this.E0 = false;
        boolean N3 = ug7Var.N3();
        int i3 = ug7Var.K1;
        if (N3) {
            f(i3);
        } else {
            g(i3);
        }
        iy iyVar = this.P0;
        if (iyVar != null) {
            this.Q0 = false;
            iyVar.setDrawingReady(false);
        }
        boolean M4 = ug7Var.M4();
        boolean z7 = z;
        if (ug7Var.l4() || M4) {
            File file2 = file;
            kj4.H(ug7Var.K1).e0(ug7Var.F0(), true);
            this.J0 = false;
            boolean z8 = !M4 || (ug7Var.k.peer_id.channel_id == j && ug7Var.b0 <= 0.1f);
            if (!M4 || ug7Var.M0() > 30.0d) {
                str = "other";
                iArr = null;
            } else {
                iArr = new int[]{1};
                str = "other";
            }
            if (!z7) {
                m();
            }
            b0d b0dVar3 = new b0d();
            this.I0 = b0dVar3;
            String str3 = str;
            b0dVar3.r0(false);
            w3a h = w3a.h(ug7Var, N);
            if (h != null) {
                this.I0.A0(Collections.singletonList(h));
            }
            int i4 = this.q0 + 1;
            this.q0 = i4;
            final File file3 = N;
            ug7Var2 = ug7Var;
            this.I0.N = new ag0(this, i4, ug7Var2, iArr, z8, h);
            this.T0 = false;
            if (this.L0 == null && ep7.s1(ug7Var2.K1).t2(ug7Var2.A0(), ug7Var2.r1)) {
                TextureView textureView = this.K0;
                if (textureView != null) {
                    this.I0.z0(textureView);
                }
            } else {
                r0(null);
            }
            if (z6) {
                if (!ug7Var2.z0 && file3 != file2) {
                    final byte b2 = 0;
                    cm.f3(new Runnable() { // from class: zz6
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            File file4 = file3;
                            ug7 ug7Var9 = ug7Var2;
                            switch (b3) {
                                case 0:
                                    ConcurrentHashMap concurrentHashMap = MediaController.N1;
                                    v18.f(ug7Var9.K1).k(v18.a2, kj4.s(null, ug7Var9.F0()), file4);
                                    break;
                                default:
                                    ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                                    v18.f(ug7Var9.K1).k(v18.a2, kj4.s(null, ug7Var9.F0()), file4);
                                    break;
                            }
                        }
                    });
                }
                this.I0.i0(Uri.fromFile(file3), str3);
            } else {
                try {
                    int G = kj4.H(ug7Var2.K1).G(ug7Var2);
                    TLRPC.Document F0 = ug7Var2.F0();
                    StringBuilder sb = new StringBuilder("?account=");
                    sb.append(ug7Var2.K1);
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
                    sb.append(URLEncoder.encode(kj4.C(F0), "UTF-8"));
                    sb.append("&reference=");
                    byte[] bArr2 = F0.file_reference;
                    if (bArr2 == null) {
                        bArr2 = new byte[0];
                    }
                    sb.append(Utilities.f(bArr2));
                    this.I0.i0(Uri.parse("tg://" + ug7Var2.T0() + sb.toString()), str3);
                } catch (Exception e3) {
                    pj4.f(e3);
                }
            }
            boolean l4 = ug7Var2.l4();
            b0d b0dVar4 = this.I0;
            if (l4) {
                b0dVar4.w0(this.P ? 0 : 3);
                if (Math.abs(this.t0 - 1.0f) > 0.001f) {
                    this.I0.u0(Math.round(this.t0 * 10.0f) / 10.0f);
                }
                float f = ug7Var2.c0;
                if (f >= 0.0f) {
                    this.x0 = f;
                    ug7Var2.b0 = f;
                    ug7Var2.c0 = -1.0f;
                }
            } else {
                b0dVar4.w0(3);
            }
        } else {
            q4a q4aVar = this.L0;
            if (q4aVar != null) {
                this.L0 = null;
                q4aVar.b();
            }
            try {
                b0d b0dVar5 = new b0d();
                this.m0 = b0dVar5;
                int i5 = this.q0 + 1;
                this.q0 = i5;
                b0dVar5.N = new e07(this, i5, ug7Var, b);
                ?? pvfVar = new pvf((byte) 22);
                b0dVar5.O = pvfVar;
                if (z6) {
                    if (!ug7Var.z0 && N != file) {
                        final byte b3 = 1;
                        cm.f3(new Runnable() { // from class: zz6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                File file4 = N;
                                ug7 ug7Var9 = ug7Var;
                                switch (b32) {
                                    case 0:
                                        ConcurrentHashMap concurrentHashMap = MediaController.N1;
                                        v18.f(ug7Var9.K1).k(v18.a2, kj4.s(null, ug7Var9.F0()), file4);
                                        break;
                                    default:
                                        ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                                        v18.f(ug7Var9.K1).k(v18.a2, kj4.s(null, ug7Var9.F0()), file4);
                                        break;
                                }
                            }
                        });
                    }
                    this.m0.i0(Uri.fromFile(N), "other");
                    this.p0 = false;
                    ug7Var3 = pvfVar;
                } else {
                    int G2 = kj4.H(ug7Var.K1).G(ug7Var);
                    TLRPC.Document F02 = ug7Var.F0();
                    ?? sb2 = new StringBuilder("?account=");
                    sb2.append(ug7Var.K1);
                    sb2.append("&id=");
                    try {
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
                        sb2.append(URLEncoder.encode(kj4.C(F02), "UTF-8"));
                        sb2.append("&reference=");
                        byte[] bArr3 = F02.file_reference;
                        if (bArr3 == null) {
                            bArr3 = new byte[0];
                        }
                        sb2.append(Utilities.f(bArr3));
                        this.m0.i0(Uri.parse("tg://" + ug7Var.T0() + sb2.toString()), "other");
                        this.p0 = true;
                        ug7Var3 = sb2;
                    } catch (Exception e4) {
                        e = e4;
                        ug7Var3 = ug7Var;
                        pj4.f(e);
                        v18 f2 = v18.f(ug7Var3.K1);
                        ug7 ug7Var9 = this.y0;
                        f2.k(i2, Integer.valueOf(ug7Var9 == null ? ug7Var9.f1() : 0));
                        if (this.m0 != null) {
                            return false;
                        }
                        m07 m07Var2 = this.A0;
                        if (m07Var2 != null) {
                            m07Var2.a();
                            r6 = 0;
                            this.A0 = null;
                        } else {
                            r6 = 0;
                        }
                        this.m0.l0();
                        this.m0 = r6;
                        j6c.M1(this.y0);
                        this.k0 = false;
                        this.y0 = r6;
                        this.E0 = false;
                        return false;
                    }
                }
                try {
                    if (ug7Var.U4()) {
                        String T0 = ug7Var.T0();
                        if (T0 == null || ug7Var.M0() < 300.0d) {
                            ug7Var5 = ug7Var;
                        } else {
                            float f3 = a.b.getSharedPreferences("media_saved_pos", 0).getFloat(T0, -1.0f);
                            if (f3 <= 0.0f || f3 >= 0.99f) {
                                ug7Var6 = ug7Var;
                            } else {
                                this.x0 = f3;
                                ug7 ug7Var10 = ug7Var;
                                ug7Var10.b0 = f3;
                                ug7Var6 = ug7Var10;
                            }
                            this.r0 = T0;
                            ug7Var5 = ug7Var6;
                        }
                        if (Math.abs(this.t0 - 1.0f) > 0.001f) {
                            this.m0.u0(Math.round(this.t0 * 10.0f) / 10.0f);
                        }
                        this.H0 = null;
                        ug7Var4 = ug7Var5;
                        if (!z7) {
                            m();
                            ug7Var4 = ug7Var5;
                        }
                    } else {
                        ug7Var3 = ug7Var;
                        try {
                            this.H0 = y10.a(N);
                        } catch (Exception e5) {
                            pj4.f(e5);
                        }
                        String T02 = ug7Var3.T0();
                        ug7Var4 = ug7Var3;
                        if (!TextUtils.isEmpty(T02)) {
                            double M0 = ug7Var3.M0();
                            ug7Var4 = ug7Var3;
                            if (M0 >= 600.0d) {
                                float f4 = a.b.getSharedPreferences("media_saved_pos", 0).getFloat(T02, -1.0f);
                                if (f4 > 0.0f && f4 < 0.999f) {
                                    this.x0 = f4;
                                    ug7Var3.b0 = f4;
                                }
                                this.r0 = T02;
                                ug7Var4 = ug7Var3;
                                if (Math.abs(this.u0 - 1.0f) > 0.001f) {
                                    this.m0.u0(Math.round(this.u0 * 10.0f) / 10.0f);
                                    ug7Var4 = ug7Var3;
                                }
                            }
                        }
                    }
                    float f5 = ug7Var4.c0;
                    if (f5 >= 0.0f) {
                        this.x0 = f5;
                        ug7Var4.b0 = f5;
                        ug7Var4.c0 = -1.0f;
                    }
                    if (!ug7Var4.N3() || ug7Var4.F0() == null || gl3.B(ug7Var4.A0())) {
                        m07 m07Var3 = this.A0;
                        if (m07Var3 != null) {
                            m07Var3.a();
                            this.A0 = null;
                        }
                    } else {
                        m07 m07Var4 = this.A0;
                        if (m07Var4 != null) {
                            if (m07Var4.a != ug7Var4.K1) {
                                m07Var4.a();
                            }
                            TLRPC.Document F03 = ug7Var4.F0();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_inputDocument.id = F03.id;
                            tL_inputDocument.access_hash = F03.access_hash;
                            bArr = F03.file_reference;
                            tL_inputDocument.file_reference = bArr;
                            if (bArr == null) {
                                tL_inputDocument.file_reference = new byte[0];
                            }
                            this.A0.e(tL_inputDocument);
                        }
                        this.A0 = new m07(ug7Var4.K1);
                        TLRPC.Document F032 = ug7Var4.F0();
                        TLRPC.TL_inputDocument tL_inputDocument2 = new TLRPC.TL_inputDocument();
                        tL_inputDocument2.id = F032.id;
                        tL_inputDocument2.access_hash = F032.access_hash;
                        bArr = F032.file_reference;
                        tL_inputDocument2.file_reference = bArr;
                        if (bArr == null) {
                        }
                        this.A0.e(tL_inputDocument2);
                    }
                    vc4 vc4Var = this.m0.d;
                    if (vc4Var != null && (m07Var = this.A0) != null) {
                        vc4Var.y(new hc4(m07Var, vc4Var, (byte) 1));
                    }
                    this.m0.w0(this.P ? 0 : 3);
                    this.m0.g0();
                    if (ug7Var4.U4()) {
                        this.G1 = 1.0f;
                        l0();
                    } else {
                        ValueAnimator valueAnimator2 = this.H1;
                        if (valueAnimator2 != null) {
                            valueAnimator2.removeAllListeners();
                            this.H1.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.G1, 1.0f);
                        this.H1 = ofFloat2;
                        ofFloat2.addUpdateListener(this.I1);
                        this.H1.setDuration(300L);
                        this.H1.start();
                    }
                    ug7Var2 = ug7Var4;
                } catch (Exception e6) {
                    e = e6;
                    pj4.f(e);
                    v18 f22 = v18.f(ug7Var3.K1);
                    ug7 ug7Var92 = this.y0;
                    f22.k(i2, Integer.valueOf(ug7Var92 == null ? ug7Var92.f1() : 0));
                    if (this.m0 != null) {
                    }
                }
            } catch (Exception e7) {
                e = e7;
                ug7Var3 = ug7Var;
            }
        }
        d(ug7Var);
        l0();
        this.k0 = false;
        this.y0 = ug7Var2;
        if (!hwa.k(true)) {
            v0(this.s);
        }
        if (!a.x && (wakeLock = this.d) != null && !wakeLock.isHeld() && !this.y0.U4()) {
            this.y0.l4();
        }
        u0(this.y0);
        v18.f(ug7Var2.K1).k(v18.j2, ug7Var2, ug7Var7);
        b0d b0dVar6 = this.I0;
        if (b0dVar6 != null) {
            try {
                if (this.y0.b0 != 0.0f) {
                    long U = b0dVar6.U();
                    if (U == -9223372036854775807L) {
                        U = ((long) this.y0.M0()) * 1000;
                    }
                    ug7 ug7Var11 = this.y0;
                    int i6 = (int) (U * ug7Var11.b0);
                    int i7 = ug7Var11.d0;
                    if (i7 != 0) {
                        ug7Var11.d0 = 0;
                        i6 = i7;
                    }
                    this.I0.o0(i6);
                }
            } catch (Exception e8) {
                ug7 ug7Var12 = this.y0;
                ug7Var12.b0 = 0.0f;
                ug7Var12.i0 = 0;
                v18.f(ug7Var2.K1).k(i, Integer.valueOf(this.y0.f1()), 0);
                pj4.f(e8);
            }
            this.I0.g0();
        } else {
            b0d b0dVar7 = this.m0;
            if (b0dVar7 != null) {
                try {
                    if (this.y0.b0 != 0.0f) {
                        long U2 = b0dVar7.U();
                        if (U2 == -9223372036854775807L) {
                            U2 = ((long) this.y0.M0()) * 1000;
                        }
                        long j2 = (int) (U2 * this.y0.b0);
                        this.m0.o0(j2);
                        if (!this.K1) {
                            hp.x(j2);
                        }
                    }
                } catch (Exception e9) {
                    this.y0.M5();
                    v18.f(ug7Var2.K1).k(i, Integer.valueOf(this.y0.f1()), 0);
                    pj4.f(e9);
                }
            }
        }
        if (b()) {
            try {
                a.b.startService(new Intent(a.b, (Class<?>) MusicPlayerService.class));
            } catch (Throwable th2) {
                pj4.f(th2);
            }
        } else {
            a.b.stopService(new Intent(a.b, (Class<?>) MusicPlayerService.class));
        }
        try {
            hp.b(1);
            if (!this.K1) {
                if (yk2.A().I()) {
                    yk2.A().b0(v());
                }
                hp.z(true);
            }
        } catch (Exception e10) {
            pj4.f(e10);
        }
        return true;
    }

    public final void R(int i) {
        int i2 = this.Y0;
        if (i2 >= 0) {
            ArrayList arrayList = this.V0;
            if (i2 < arrayList.size()) {
                this.Y0 = i;
                this.F0 = true;
                ug7 ug7Var = (ug7) arrayList.get(i);
                if (this.y0 != null && !K(ug7Var)) {
                    this.y0.M5();
                }
                Q(ug7Var);
            }
        }
    }

    public final void S(boolean z) {
        int i;
        ArrayList arrayList = hwa.J0 ? this.X0 : this.V0;
        if (z && (((i = hwa.O0) == 2 || (i == 1 && arrayList.size() == 1)) && !this.Z0)) {
            l(false, false, false, false);
            int i2 = this.Y0;
            if (i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            ug7 ug7Var = (ug7) arrayList.get(this.Y0);
            ug7Var.b0 = 0.0f;
            ug7Var.i0 = 0;
            Q(ug7Var);
            return;
        }
        if (!C0(this.U0 != null ? !hwa.K0 : hwa.K0 ? 1 : -1, arrayList) || !z || hwa.O0 != 0 || this.Z0) {
            int i3 = this.Y0;
            if (i3 < 0 || i3 >= arrayList.size()) {
                return;
            }
            ug7 ug7Var2 = this.y0;
            if (ug7Var2 != null) {
                ug7Var2.M5();
            }
            this.F0 = true;
            Q((ug7) arrayList.get(this.Y0));
            return;
        }
        if (this.m0 != null) {
            m07 m07Var = this.A0;
            if (m07Var != null) {
                m07Var.a();
                this.A0 = null;
            }
            try {
                this.m0.l0();
            } catch (Exception e) {
                pj4.g(e, true);
            }
            this.m0 = null;
            j6c.M1(this.y0);
        } else {
            if (this.I0 == null) {
                return;
            }
            E();
            this.P0 = null;
            this.R0 = null;
            this.T0 = false;
            this.K0 = null;
            this.I0.l0();
            this.I0 = null;
            try {
                this.N0.getWindow().clearFlags(128);
            } catch (Exception e2) {
                pj4.g(e2, true);
            }
            cm.r(this.g1);
            kj4.H(this.y0.K1).b0(this.y0.F0(), true, false);
        }
        y0();
        this.k0 = true;
        ug7 ug7Var3 = this.y0;
        ug7Var3.b0 = 0.0f;
        ug7Var3.i0 = 0;
        v18.f(ug7Var3.K1).k(v18.g2, Integer.valueOf(this.y0.f1()), 0);
        v18.f(this.y0.K1).k(v18.i2, Integer.valueOf(this.y0.f1()));
    }

    public final void T() {
        int i;
        ArrayList arrayList = hwa.J0 ? this.X0 : this.V0;
        if (arrayList.isEmpty() || (i = this.Y0) < 0 || i >= arrayList.size()) {
            return;
        }
        ug7 ug7Var = (ug7) arrayList.get(this.Y0);
        if (ug7Var.i0 > 10) {
            f0(ug7Var, 0.0f);
            return;
        }
        C0(this.U0 != null ? !hwa.K0 : hwa.K0 ? -1 : 1, arrayList);
        if (this.Y0 < arrayList.size()) {
            this.F0 = true;
            Q((ug7) arrayList.get(this.Y0));
        }
    }

    public final void U(boolean z) {
        if (D()) {
            B0(false);
            return;
        }
        if (!z) {
            if (this.h1 == null || D()) {
                A0(2, 0, false, false);
                return;
            }
            return;
        }
        int currentAccount = this.s.getCurrentAccount();
        long a = this.s.a();
        zw1 zw1Var = this.s;
        ug7 ug7Var = zw1Var.p4;
        int classGuid = zw1Var.getClassGuid();
        zw1 zw1Var2 = this.s;
        yla d7 = zw1Var2 != null ? zw1Var2.d7() : null;
        zw1 zw1Var3 = this.s;
        long p7 = zw1Var3 != null ? zw1Var3.p7() : 0L;
        zw1 zw1Var4 = this.s;
        w0(currentAccount, a, null, ug7Var, null, classGuid, false, d7, p7, zw1Var4 != null ? zw1Var4.B5 : null);
    }

    public final boolean V() {
        d40 d40Var = this.E1;
        if (d40Var != null) {
            File file = (File) d40Var.b;
            Set set = n80.a;
            String absolutePath = file.getAbsolutePath();
            if (absolutePath != null) {
                n80.a.remove(absolutePath);
            }
            file.delete();
            X();
            return true;
        }
        l40 l40Var = this.z1;
        if (l40Var == null || !l40Var.b()) {
            return false;
        }
        this.z1 = null;
        if (!l40Var.a()) {
            l40Var.b.q();
            l40Var.i = true;
        }
        X();
        return true;
    }

    public final void W(boolean z) {
        boolean z2 = this.Z;
        n10 n10Var = this.a;
        if (!z) {
            if (z2) {
                t38.s0.abandonAudioFocus(n10Var);
                this.Z = false;
                return;
            }
            return;
        }
        if (!z2 && hwa.A0 && t38.s0.requestAudioFocus(n10Var, 3, 2) == 1) {
            this.Z = true;
        }
    }

    public final void X() {
        this.h1 = null;
        this.k1 = null;
        this.B1 = false;
        this.C1 = false;
        this.D1 = false;
        this.E1 = null;
        this.F1 = null;
        this.v1 = (byte) 0;
    }

    public final boolean Y() {
        int i;
        ug7 ug7Var;
        s07 s07Var = this.M1;
        if (s07Var != null) {
            ug7 ug7Var2 = s07Var.a;
            this.M1 = null;
            ArrayList arrayList = hwa.J0 ? this.X0 : this.V0;
            if (arrayList != null && (i = this.Y0) >= 0 && i < arrayList.size() && (ug7Var = (ug7) arrayList.get(this.Y0)) != null && ug7.B0(ug7Var.k) == ug7.B0(ug7Var2.k) && ug7Var.f1() == ug7Var2.f1()) {
                this.F0 = false;
                float f = s07Var.b;
                ug7Var.c0 = f;
                ug7Var.b0 = f;
                ug7Var.d0 = s07Var.c;
                ug7Var.i0 = s07Var.d;
                Q(ug7Var);
                P(ug7Var, false);
                return true;
            }
        }
        return false;
    }

    public final void Z() {
        ug7 ug7Var;
        b0d b0dVar = this.m0;
        if (b0dVar == null || (ug7Var = this.y0) == null || this.k0) {
            return;
        }
        if (b0dVar.d == null || b0dVar.P != 2) {
            b0dVar.g0();
        } else {
            l(false, false, false, false);
            Q(ug7Var);
        }
    }

    public final void a() {
        ug7 ug7Var;
        ArrayList arrayList = this.V0;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        ArrayList arrayList3 = this.X0;
        arrayList3.clear();
        int i = this.Y0;
        if (i < 0 || i >= arrayList.size()) {
            ug7Var = null;
        } else {
            ug7Var = (ug7) arrayList.get(this.Y0);
            arrayList2.remove(this.Y0);
        }
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            int nextInt = Utilities.b.nextInt(arrayList2.size());
            arrayList3.add((ug7) arrayList2.get(nextInt));
            arrayList2.remove(nextInt);
        }
        if (ug7Var != null) {
            arrayList3.add(ug7Var);
            this.Y0 = arrayList3.size() - 1;
        }
    }

    public final boolean b() {
        ug7 ug7Var = this.y0;
        if (ug7Var != null) {
            return ((!ug7Var.N3() && !ug7.W4(this.y0.k) && !this.y0.l4()) || this.y0.X4() || this.y0.k4()) ? false : true;
        }
        return false;
    }

    public final void c(ug7 ug7Var) {
        if (ug7Var == null || this.f0.isEmpty()) {
            return;
        }
        for (int i = 0; i < this.f0.size(); i++) {
            u07 u07Var = (u07) this.f0.get(i);
            ug7 ug7Var2 = u07Var.a;
            if (ug7Var2.T(ug7Var) && ug7Var2.K1 == ug7Var.K1) {
                if (i == 0) {
                    synchronized (this.b) {
                        u07Var.b.W = true;
                    }
                    return;
                } else {
                    this.d0.remove((u07) this.f0.remove(i));
                    e(true);
                    return;
                }
            }
        }
    }

    public final void d(ug7 ug7Var) {
        int requestAudioFocus;
        byte b = (ug7.W4(ug7Var.k) || ug7Var.l4()) ? this.P ? (byte) 3 : (byte) 2 : (byte) 1;
        if (this.Y != b) {
            this.Y = b;
            if (b == 3) {
                requestAudioFocus = t38.s0.requestAudioFocus(this, 0, 1);
            } else {
                requestAudioFocus = t38.s0.requestAudioFocus(this, 3, (b != 2 || hwa.B0) ? 1 : 3);
            }
            if (requestAudioFocus == 1) {
                this.b0 = (byte) 2;
            }
        }
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zo7 zo7Var;
        ug7 ug7Var;
        ArrayList arrayList;
        int indexOf;
        int i3 = 0;
        if (i == v18.a2 || i == v18.T1) {
            String str = (String) objArr[0];
            ug7 ug7Var2 = this.y0;
            if (ug7Var2 != null && ug7Var2.K1 == i2 && kj4.s(null, ug7Var2.F0()).equals(str)) {
                if (this.E0) {
                    this.F0 = true;
                    Q(this.y0);
                    return;
                } else {
                    if (this.H0 == null) {
                        try {
                            kj4.H(ztc.w0);
                            this.H0 = y10.a(kj4.O(this.y0.k, false, true));
                            return;
                        } catch (Exception e) {
                            pj4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
            }
            return;
        }
        if (i == v18.v) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            long longValue = ((Long) objArr[1]).longValue();
            ArrayList arrayList2 = (ArrayList) objArr[0];
            ug7 ug7Var3 = this.y0;
            if (ug7Var3 != null && longValue == ug7Var3.k.peer_id.channel_id && arrayList2.contains(Integer.valueOf(ug7Var3.f1()))) {
                l(true, true, false, false);
            }
            ArrayList arrayList3 = this.i0;
            if (arrayList3 == null || arrayList3.isEmpty() || longValue != ((ug7) this.i0.get(0)).k.peer_id.channel_id) {
                return;
            }
            while (i3 < arrayList2.size()) {
                Integer num = (Integer) arrayList2.get(i3);
                ug7 ug7Var4 = (ug7) this.j0.get(num.intValue());
                this.j0.remove(num.intValue());
                if (ug7Var4 != null) {
                    this.i0.remove(ug7Var4);
                }
                i3++;
            }
            return;
        }
        if (i == v18.g0) {
            long longValue2 = ((Long) objArr[0]).longValue();
            ug7 ug7Var5 = this.y0;
            if (ug7Var5 == null || ug7.B0(ug7Var5.k) != longValue2) {
                return;
            }
            l(false, true, false, false);
            return;
        }
        int i4 = v18.M0;
        int[] iArr = this.f1;
        HashMap hashMap = this.W0;
        ArrayList arrayList4 = this.V0;
        if (i == i4) {
            long longValue3 = ((Long) objArr[0]).longValue();
            long longValue4 = ((Long) objArr[3]).longValue();
            ug7 ug7Var6 = this.y0;
            if (ug7Var6 != null && ug7Var6.N3() && ug7.B0(this.y0.k) == longValue3 && this.e1 == longValue4 && !this.y0.r1) {
                ArrayList arrayList5 = (ArrayList) objArr[1];
                ArrayList arrayList6 = (ArrayList) objArr[2];
                arrayList4.addAll(0, arrayList5);
                arrayList4.addAll(arrayList6);
                int size = arrayList4.size();
                for (int i5 = 0; i5 < size; i5++) {
                    ug7 ug7Var7 = (ug7) arrayList4.get(i5);
                    hashMap.put(Integer.valueOf(ug7Var7.f1()), ug7Var7);
                    iArr[0] = Math.min(iArr[0], ug7Var7.f1());
                }
                s0();
                if (hwa.J0) {
                    a();
                } else {
                    ug7 ug7Var8 = this.y0;
                    if (ug7Var8 != null && (indexOf = arrayList4.indexOf(ug7Var8)) >= 0) {
                        this.Y0 = indexOf;
                    }
                }
                this.d1 = ConnectionsManager.generateClassGuid();
                return;
            }
            return;
        }
        int i6 = v18.X;
        int i7 = v18.N0;
        if (i == i6) {
            if (((Integer) objArr[3]).intValue() != this.d1 || this.y0 == null) {
                return;
            }
            long longValue5 = ((Long) objArr[0]).longValue();
            ((Integer) objArr[4]).getClass();
            ArrayList arrayList7 = (ArrayList) objArr[2];
            char c = longValue5 == this.c1 ? (char) 1 : (char) 0;
            if (!arrayList7.isEmpty()) {
                this.a1[c] = ((Boolean) objArr[5]).booleanValue();
            }
            int i8 = 0;
            for (int i9 = 0; i9 < arrayList7.size(); i9++) {
                ug7 ug7Var9 = (ug7) arrayList7.get(i9);
                if (!ug7Var9.X4() && !hashMap.containsKey(Integer.valueOf(ug7Var9.f1()))) {
                    i8++;
                    arrayList4.add(0, ug7Var9);
                    hashMap.put(Integer.valueOf(ug7Var9.f1()), ug7Var9);
                    iArr[c] = Math.min(iArr[c], ug7Var9.f1());
                }
            }
            s0();
            int indexOf2 = arrayList4.indexOf(this.y0);
            if (indexOf2 >= 0) {
                this.Y0 = indexOf2;
            }
            this.b1 = false;
            if (hwa.J0) {
                a();
            }
            if (i8 != 0) {
                v18.f(this.y0.K1).k(i7, Integer.valueOf(i8));
                return;
            }
            return;
        }
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue() || (arrayList = this.i0) == null || arrayList.isEmpty() || ((Long) objArr[0]).longValue() != ug7.B0(((ug7) this.i0.get(0)).k)) {
                return;
            }
            ArrayList arrayList8 = (ArrayList) objArr[1];
            while (i3 < arrayList8.size()) {
                ug7 ug7Var10 = (ug7) arrayList8.get(i3);
                if ((ug7.W4(ug7Var10.k) || ug7Var10.l4()) && !ug7Var10.X4() && !ug7Var10.k4() && (!this.h0 || (ug7Var10.k.media_unread && !ug7Var10.S3()))) {
                    this.i0.add(ug7Var10);
                    this.j0.put(ug7Var10.f1(), ug7Var10);
                }
                i3++;
            }
            return;
        }
        if (i == v18.M4) {
            b0d b0dVar = (b0d) objArr[0];
            if (this.I0 == b0dVar || this.m0 == b0dVar) {
                return;
            }
            ug7 ug7Var11 = this.y0;
            if (ug7Var11 != null && H(ug7Var11) && !G() && (ug7Var11.N3() || ug7.W4(ug7Var11.k))) {
                this.l0 = true;
            }
            P(ug7Var11, true);
            return;
        }
        if (i == v18.X3 && (zo7Var = this.U0) != null && objArr[0] == zo7Var) {
            int size2 = zo7Var.c.size() - arrayList4.size();
            arrayList4.clear();
            arrayList4.addAll(this.U0.c);
            s0();
            if (hwa.J0) {
                a();
            } else {
                ug7 ug7Var12 = this.y0;
                if (ug7Var12 != null) {
                    int indexOf3 = arrayList4.indexOf(ug7Var12);
                    if (indexOf3 >= 0) {
                        this.Y0 = indexOf3;
                    } else {
                        int i10 = this.Y0;
                        if (i10 < 0 || i10 >= arrayList4.size()) {
                            this.Y0 = 0;
                        }
                        if (arrayList4.size() == 0) {
                            j();
                        } else {
                            Q((ug7) arrayList4.get(0));
                        }
                    }
                }
            }
            if (size2 == 0 || (ug7Var = this.y0) == null) {
                return;
            }
            v18.f(ug7Var.K1).k(i7, Integer.valueOf(size2));
        }
    }

    public final void e(boolean z) {
        u07 u07Var;
        if (this.d0.isEmpty()) {
            u07Var = null;
            this.e0 = null;
        } else {
            u07Var = (u07) this.d0.get(0);
            this.e0 = u07Var;
        }
        if (u07Var != null || z) {
            if (VideoEncodingService.e == null) {
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) VideoEncodingService.class));
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            }
            if (z) {
                u07 u07Var2 = x().e0;
                VideoEncodingService videoEncodingService = VideoEncodingService.e;
                if (videoEncodingService.b != u07Var2) {
                    if (u07Var2 != null) {
                        videoEncodingService.a(u07Var2);
                    } else {
                        videoEncodingService.stopSelf();
                    }
                }
            }
        }
    }

    public final boolean e0(ug7 ug7Var, boolean z, boolean z2, boolean z3) {
        byc bycVar = ug7Var != null ? ug7Var.r0 : null;
        if (ug7Var != null && bycVar != null) {
            ArrayList arrayList = this.f0;
            if (z) {
                if (arrayList.isEmpty()) {
                    new File(ug7Var.k.attachPath).delete();
                }
            }
            u07 u07Var = new u07();
            u07Var.a = ug7Var;
            u07Var.c = ug7Var.K1;
            u07Var.b = bycVar;
            u07Var.d = z3;
            arrayList.add(u07Var);
            if (z2) {
                this.d0.add(u07Var);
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
        bw3 q = bw3.q(i);
        int e = a.e();
        if (e == 1) {
            if (!q.R.g || !q.p().d) {
                return;
            }
        } else if (e == 2) {
            if (!q.S.g || !q.o().d) {
                return;
            }
        } else if (!q.Q.g || !q.n().d) {
            return;
        }
        ArrayList arrayList = hwa.J0 ? this.X0 : this.V0;
        if (arrayList == null || arrayList.size() < 2) {
            return;
        }
        boolean z = this.U0 != null ? !hwa.K0 : hwa.K0;
        int i3 = this.Y0;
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
        ug7 ug7Var = (ug7) arrayList.get(i2);
        File file = null;
        if (!TextUtils.isEmpty(ug7Var.k.attachPath)) {
            File file2 = new File(ug7Var.k.attachPath);
            if (file2.exists()) {
                file = file2;
            }
        }
        if (file != null) {
            O = file;
        } else {
            kj4.H(i);
            O = kj4.O(ug7Var.k, false, true);
        }
        O.exists();
        if (O == file || O.exists() || !ug7Var.N3()) {
            return;
        }
        kj4.H(i).Z(ug7Var.F0(), ug7Var, 0, ug7.Y5(ug7Var.k) ? 2 : 0);
    }

    public final void f0(ug7 ug7Var, float f) {
        ug7 ug7Var2 = this.y0;
        if ((this.m0 == null && this.I0 == null) || ug7Var == null || ug7Var2 == null || !K(ug7Var)) {
            return;
        }
        try {
            b0d b0dVar = this.m0;
            if (b0dVar != null) {
                long U = b0dVar.U();
                if (U == -9223372036854775807L) {
                    this.x0 = f;
                } else {
                    ug7Var2.b0 = f;
                    long j = (int) (U * f);
                    this.m0.p0(j, false);
                    ug7Var2.e0 = j;
                    if (!this.K1) {
                        hp.x(j);
                    }
                }
            } else {
                b0d b0dVar2 = this.I0;
                if (b0dVar2 != null) {
                    b0dVar2.o0((long) (b0dVar2.U() * f));
                    if (!this.K1) {
                        hp.x((long) (this.I0.U() * f));
                    }
                }
            }
            v18.f(ug7Var.K1).k(v18.k2, Integer.valueOf(ug7Var2.f1()), Float.valueOf(f));
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void g(int i) {
        File O;
        ArrayList arrayList = this.i0;
        if (arrayList != null) {
            if (arrayList.size() >= 2) {
                ug7 ug7Var = (ug7) this.i0.get(1);
                String str = ug7Var.k.attachPath;
                File file = null;
                if (str != null && str.length() > 0) {
                    File file2 = new File(ug7Var.k.attachPath);
                    if (file2.exists()) {
                        file = file2;
                    }
                }
                if (file != null) {
                    O = file;
                } else {
                    kj4.H(i);
                    O = kj4.O(ug7Var.k, false, true);
                }
                O.exists();
                if (O == file || O.exists()) {
                    return;
                }
                kj4.H(i).Z(ug7Var.F0(), ug7Var, 0, ug7.Y5(ug7Var.k) ? 2 : 0);
            }
        }
    }

    public final void g0(ug7 ug7Var, long j) {
        long j2;
        ug7 ug7Var2 = this.y0;
        if ((this.m0 == null && this.I0 == null) || ug7Var == null) {
            return;
        }
        int i = ug7Var.K1;
        if (ug7Var2 == null || !K(ug7Var)) {
            return;
        }
        try {
            b0d b0dVar = this.m0;
            if (b0dVar != null) {
                j2 = b0dVar.U();
                if (j2 != -9223372036854775807L) {
                    ug7Var2.b0 = Utilities.l(j / j2);
                }
                this.m0.p0(j, false);
                ug7Var2.e0 = j;
                ug7Var2.i0 = (int) (j / 1000);
                if (!this.K1) {
                    hp.x(j);
                }
            } else {
                b0d b0dVar2 = this.I0;
                if (b0dVar2 != null) {
                    j2 = b0dVar2.U();
                    this.I0.o0(j);
                    if (!this.K1) {
                        hp.x(j);
                    }
                } else {
                    j2 = 1;
                }
            }
            if (j2 != 0) {
                v18.f(i).k(v18.k2, Integer.valueOf(ug7Var2.f1()), Float.valueOf(Utilities.l(j / j2)));
                if (this.k0) {
                    v18.f(i).k(v18.g2, Integer.valueOf(ug7Var2.f1()), Float.valueOf(ug7Var2.b0));
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void h() {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            if (Math.abs(currentTimeMillis - P1) >= 5000) {
                AudioManager audioManager = (AudioManager) a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                int i = this.P ? 0 : 3;
                int streamVolume = audioManager.getStreamVolume(i);
                if (streamVolume == 0) {
                    audioManager.adjustStreamVolume(i, streamVolume, 1);
                    P1 = currentTimeMillis;
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void i(boolean z) {
        File file;
        if (!this.B1) {
            this.B0 = false;
            this.r = false;
            this.S = false;
            return;
        }
        if (this.A1 != null) {
            cm.r(this.A1);
            this.A1 = null;
        }
        boolean a = (z || this.z1 == null) ? false : this.z1.a();
        if (!a && this.z1 != null) {
            l40 l40Var = this.z1;
            l40Var.h = false;
            l40Var.b.b();
        }
        if (a && (file = this.k1) != null) {
            Set set = n80.a;
            String absolutePath = file.getAbsolutePath();
            if (absolutePath != null) {
                n80.a.remove(absolutePath);
            }
        }
        s(!z);
    }

    public final void i0(boolean z) {
        if (this.P0 == null || this.I0 == null) {
            return;
        }
        q4a q4aVar = this.L0;
        if (!z) {
            if (q4aVar == null) {
                r0(u());
            }
            if (this.L0 == null || this.P0.getParent() == null) {
                return;
            }
            E();
            this.R0.removeView(this.P0);
            return;
        }
        Bitmap d = q4aVar != null ? q4aVar.a.d() : null;
        boolean z2 = this.L0 != null;
        if (this.P0.getParent() == null) {
            this.R0.addView(this.P0);
        }
        if (this.Q0) {
            this.P0.setDrawingReady(true);
        }
        this.I0.z0(this.K0);
        if (z2) {
            E();
            if (d != null && this.P0 != null) {
                ImageView imageView = new ImageView(this.P0.getContext());
                this.M0 = imageView;
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                this.M0.setImageBitmap(d);
                this.P0.addView(this.M0, zdf.c(-1.0f, -1));
            }
            q4a q4aVar2 = this.L0;
            if (q4aVar2 != null) {
                this.L0 = null;
                q4aVar2.b();
            }
        }
    }

    public final void j() {
        l(true, true, false, false);
        this.H0 = null;
        this.F0 = false;
        for (int i = 0; i < 4; i++) {
            bw3 q = bw3.q(i);
            q.b.clear();
            q.c.clear();
            q.d.clear();
            q.e.clear();
            q.f.clear();
            q.h.clear();
            q.J.b();
        }
        this.f0.clear();
        this.g0.clear();
        this.M1 = null;
        this.i0 = null;
        this.j0 = null;
        m();
    }

    public final void j0(int i) {
        boolean z = hwa.J0;
        if (i == 2) {
            hwa.J0 = true;
            hwa.K0 = false;
        } else if (i == 1) {
            hwa.K0 = true;
            hwa.J0 = false;
        } else {
            hwa.K0 = false;
            hwa.J0 = false;
        }
        MediaController x = x();
        ug7 ug7Var = x.y0;
        if (ug7Var != null && ug7Var.N3()) {
            x.f(x.y0.K1);
        }
        SharedPreferences.Editor edit = ep7.e1().edit();
        edit.putBoolean("shuffleMusic", hwa.J0);
        edit.putBoolean("playOrderReversed", hwa.K0);
        edit.apply();
        boolean z2 = hwa.J0;
        if (z != z2) {
            if (z2) {
                a();
                return;
            }
            ug7 ug7Var2 = this.y0;
            if (ug7Var2 != null) {
                int indexOf = this.V0.indexOf(ug7Var2);
                this.Y0 = indexOf;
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
            if (this.u0 >= 6.0f && f == 1.0f && this.y0 != null) {
                this.m0.f0();
                ug7 ug7Var = this.y0;
                cm.g3(new eu(this, ug7Var, ug7Var.b0, (byte) 1), 50L);
            }
            this.u0 = f;
            if (Math.abs(f - 1.0f) > 0.001f) {
                this.w0 = f;
            }
        } else {
            this.t0 = f;
            if (Math.abs(f - 1.0f) > 0.001f) {
                this.v0 = f;
            }
        }
        b0d b0dVar = this.m0;
        if (b0dVar != null) {
            b0dVar.u0(Math.round(f * 10.0f) / 10.0f);
        } else {
            b0d b0dVar2 = this.I0;
            if (b0dVar2 != null) {
                b0dVar2.u0(Math.round(f * 10.0f) / 10.0f);
            }
        }
        SharedPreferences.Editor putFloat = ep7.e1().edit().putFloat(z ? "musicPlaybackSpeed" : "playbackSpeed", f);
        if (z) {
            f2 = this.w0;
            str = "fastMusicPlaybackSpeed";
        } else {
            f2 = this.v0;
            str = "fastPlaybackSpeed";
        }
        putFloat.putFloat(str, f2).commit();
        v18.e().k(v18.O4, new Object[0]);
        if (this.K1) {
            return;
        }
        hp.B(f);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0255  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        q4a q4aVar;
        ug7 ug7Var;
        int i = v18.l2;
        if (z2 && Y()) {
            return;
        }
        boolean z6 = false;
        if (this.m0 != null) {
            m07 m07Var = this.A0;
            if (m07Var != null) {
                m07Var.a();
                this.A0 = null;
            }
            ValueAnimator valueAnimator = this.H1;
            if (valueAnimator != null) {
                valueAnimator.removeAllUpdateListeners();
                this.H1.cancel();
            }
            if (hp.w() || !this.m0.c0() || (ug7Var = this.y0) == null || ug7.W4(ug7Var.k)) {
                try {
                    this.m0.l0();
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            } else {
                b0d b0dVar = this.m0;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.G1, 0.0f);
                ofFloat.addUpdateListener(new gl(this, b0dVar, (byte) 20));
                ofFloat.addListener(new g15((Object) b0dVar, (byte) 24));
                ofFloat.setDuration(300L);
                ofFloat.start();
            }
            this.m0 = null;
            j6c.M1(this.y0);
        } else if (this.I0 != null) {
            E();
            this.P0 = null;
            this.R0 = null;
            this.T0 = false;
            this.Q0 = false;
            this.K0 = null;
            this.z0 = null;
            if (z4) {
                PhotoViewer.q0().V2 = this.I0;
                ug7 ug7Var2 = this.y0;
                this.z0 = ug7Var2;
                v18.f(ug7Var2.K1).k(i, this.y0, Boolean.TRUE);
            } else {
                long S = this.I0.S();
                ug7 ug7Var3 = this.y0;
                if (ug7Var3 != null && ug7.Q4(ug7Var3.k) && S > 0) {
                    ug7 ug7Var4 = this.y0;
                    ug7Var4.d0 = (int) S;
                    v18.f(ug7Var4.K1).k(i, this.y0, Boolean.FALSE);
                }
                this.I0.l0();
                this.I0 = null;
            }
            try {
                this.N0.getWindow().clearFlags(128);
            } catch (Exception e2) {
                pj4.g(e2, true);
            }
            if (this.y0 != null && !z4) {
                cm.r(this.g1);
                kj4.H(this.y0.K1).b0(this.y0.F0(), true, false);
            }
        }
        y0();
        this.k0 = false;
        ug7 ug7Var5 = this.y0;
        if (ug7Var5 != null) {
            if (this.E0) {
                kj4.H(ug7Var5.K1).g(this.y0.F0());
            }
            ug7 ug7Var6 = this.y0;
            if (z) {
                ug7Var6.M5();
                v18.f(ug7Var6.K1).k(v18.g2, Integer.valueOf(this.y0.f1()), 0);
            }
            this.y0 = null;
            this.E0 = false;
            if (z) {
                t38.s0.abandonAudioFocus(this);
                this.Y = (byte) 0;
                ArrayList arrayList = this.i0;
                int i2 = -1;
                if (arrayList != null) {
                    if (!z3 || (i2 = arrayList.indexOf(ug7Var6)) < 0) {
                        this.i0 = null;
                        this.j0 = null;
                    } else {
                        this.i0.remove(i2);
                        this.j0.remove(ug7Var6.f1());
                        if (this.i0.isEmpty()) {
                            this.i0 = null;
                            this.j0 = null;
                        }
                    }
                }
                ArrayList arrayList2 = this.i0;
                if (arrayList2 == null || i2 >= arrayList2.size()) {
                    if ((ug7.W4(ug7Var6.k) || ug7Var6.l4()) && ug7Var6.f1() != 0 && this.P && this.s != null && this.R && hwa.k(true)) {
                        this.r = true;
                        int currentAccount = this.s.getCurrentAccount();
                        long a = this.s.a();
                        zw1 zw1Var = this.s;
                        ug7 ug7Var7 = zw1Var.p4;
                        int classGuid = zw1Var.getClassGuid();
                        zw1 zw1Var2 = this.s;
                        yla d7 = zw1Var2 != null ? zw1Var2.d7() : null;
                        zw1 zw1Var3 = this.s;
                        long p7 = zw1Var3 != null ? zw1Var3.p7() : 0L;
                        zw1 zw1Var4 = this.s;
                        w0(currentAccount, a, null, ug7Var7, null, classGuid, false, d7, p7, zw1Var4 != null ? zw1Var4.B5 : null);
                        this.S = true;
                    }
                    z5 = false;
                    v18.f(ug7Var6.K1).k(v18.h2, Integer.valueOf(ug7Var6.f1()), Boolean.valueOf(z2));
                    q4a q4aVar2 = this.L0;
                    if (q4aVar2 != null) {
                        this.L0 = null;
                        q4aVar2.a.b();
                    }
                } else {
                    ug7 ug7Var8 = (ug7) this.i0.get(i2);
                    Q(ug7Var8);
                    if (!ug7Var8.l4() && (q4aVar = this.L0) != null) {
                        this.L0 = null;
                        q4aVar.a.b();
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
        if (!z6 && z3 && !hwa.k(true)) {
            zw1 zw1Var5 = this.s;
            z0(zw1Var5, z5, z5);
            this.s = zw1Var5;
        }
        if (!z2 || hp.f() == null) {
            return;
        }
        try {
            nf1 c = nf1.c(hp.f());
            if (c != null) {
                c.b().b(true);
            }
        } catch (Exception e3) {
            pj4.g(e3, true);
        }
    }

    public final void l0() {
        try {
            float f = this.b0 != 1 ? 1.0f : 0.2f;
            b0d b0dVar = this.m0;
            if (b0dVar != null) {
                b0dVar.B0(hp.w() ? 0.0f : f * this.G1);
                return;
            }
            b0d b0dVar2 = this.I0;
            if (b0dVar2 != null) {
                if (hp.w()) {
                    f = 0.0f;
                }
                b0dVar2.B0(f);
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void m() {
        this.U0 = null;
        this.V0.clear();
        this.W0.clear();
        this.X0.clear();
        this.d1 = 0;
        boolean[] zArr = this.a1;
        zArr[1] = false;
        zArr[0] = false;
        this.c1 = 0L;
        this.e1 = 0L;
        int[] iArr = this.f1;
        iArr[1] = Integer.MAX_VALUE;
        iArr[0] = Integer.MAX_VALUE;
        this.b1 = false;
        this.G0 = null;
        this.M1 = null;
    }

    public final boolean m0(ArrayList arrayList, ug7 ug7Var, long j, boolean z, q07 q07Var, long j2) {
        HashMap hashMap;
        ug7 ug7Var2 = this.y0;
        ArrayList arrayList2 = this.V0;
        if (ug7Var2 == ug7Var) {
            int indexOf = arrayList2.indexOf(ug7Var);
            if (indexOf >= 0) {
                this.Y0 = indexOf;
            }
            return Q(ug7Var);
        }
        this.Z0 = !z;
        this.c1 = j;
        this.F0 = !arrayList2.isEmpty();
        m();
        this.G0 = q07Var;
        this.e1 = j2;
        boolean z2 = false;
        if (!arrayList.isEmpty() && gl3.B(ug7.B0(((ug7) arrayList.get(0)).k))) {
            z2 = true;
        }
        int size = arrayList.size() - 1;
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i2 = TLObject.FLAG_31;
        while (true) {
            hashMap = this.W0;
            if (size < 0) {
                break;
            }
            ug7 ug7Var3 = (ug7) arrayList.get(size);
            if (ug7Var3.N3()) {
                int f1 = ug7Var3.f1();
                if (f1 > 0 || z2) {
                    i = Math.min(i, f1);
                    i2 = Math.max(i2, f1);
                }
                arrayList2.add(ug7Var3);
                hashMap.put(Integer.valueOf(f1), ug7Var3);
            }
            size--;
        }
        s0();
        int indexOf2 = arrayList2.indexOf(ug7Var);
        this.Y0 = indexOf2;
        if (indexOf2 == -1) {
            m();
            this.Y0 = arrayList2.size();
            arrayList2.add(ug7Var);
            hashMap.put(Integer.valueOf(ug7Var.f1()), ug7Var);
        }
        if (ug7Var.N3() && !ug7Var.r1) {
            if (hwa.J0) {
                a();
            }
            if (z) {
                if (this.G0 == null) {
                    final l47 d0 = l47.d0(ug7Var.K1);
                    final long B0 = ug7.B0(ug7Var.k);
                    final long j3 = this.e1;
                    final long j4 = i;
                    final long j5 = i2;
                    d0.getMessagesStorage().a.b(new Runnable() { // from class: r37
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
                            r37 r37Var = this;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = new ArrayList();
                            int i3 = 0;
                            while (true) {
                                l47 l47Var = l47.this;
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
                                        SQLiteDatabase sQLiteDatabase = l47Var.getMessagesStorage().b;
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
                                        pj4.g(e, true);
                                        cm.f3(new b45(l47Var, j7, arrayList3, arrayList5, j6));
                                    }
                                } else {
                                    arrayList3 = arrayList4;
                                    if (i4 == 0) {
                                        if (gl3.B(j7)) {
                                            SQLiteDatabase sQLiteDatabase2 = l47Var.getMessagesStorage().b;
                                            Locale locale2 = Locale.US;
                                            sQLiteCursor2 = sQLiteDatabase2.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j7 + " AND +mid > " + j8 + " AND type = 4 ORDER BY date DESC, mid DESC LIMIT 1000", new Object[0]);
                                        } else {
                                            SQLiteDatabase sQLiteDatabase3 = l47Var.getMessagesStorage().b;
                                            Locale locale3 = Locale.US;
                                            sQLiteCursor2 = sQLiteDatabase3.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j7 + " AND +mid < " + j8 + " AND type = 4 ORDER BY date DESC, mid DESC LIMIT 1000", new Object[0]);
                                        }
                                    } else if (gl3.B(j7)) {
                                        SQLiteDatabase sQLiteDatabase4 = l47Var.getMessagesStorage().b;
                                        Locale locale4 = Locale.US;
                                        r1 = 0;
                                        sQLiteCursor = sQLiteDatabase4.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j7 + " AND +mid < " + j9 + " AND type = 4 ORDER BY date DESC, mid DESC LIMIT 1000", new Object[0]);
                                        while (sQLiteCursor.next()) {
                                            try {
                                                NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(r1);
                                                if (byteBufferValue != 0) {
                                                    TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r1), r1);
                                                    TLdeserialize.readAttachPath(byteBufferValue, l47Var.getUserConfig().n);
                                                    byteBufferValue.reuse();
                                                    if (ug7.P3(TLdeserialize)) {
                                                        TLdeserialize.id = sQLiteCursor.intValue(1);
                                                        TLdeserialize.dialog_id = j7;
                                                        z3 = false;
                                                        arrayList6.add(0, new ug7(l47Var.currentAccount, TLdeserialize, false, true));
                                                    } else {
                                                        z3 = false;
                                                    }
                                                } else {
                                                    z3 = r1;
                                                }
                                                r1 = z3;
                                            } catch (Exception e2) {
                                                e = e2;
                                                pj4.g(e, true);
                                                cm.f3(new b45(l47Var, j7, arrayList3, arrayList5, j6));
                                            }
                                        }
                                        sQLiteCursor.dispose();
                                        i3 = i4 + 1;
                                        r37Var = this;
                                        arrayList4 = arrayList3;
                                    } else {
                                        SQLiteDatabase sQLiteDatabase5 = l47Var.getMessagesStorage().b;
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
                                r37Var = this;
                                arrayList4 = arrayList3;
                                cm.f3(new b45(l47Var, j7, arrayList3, arrayList5, j6));
                            }
                            arrayList3 = arrayList4;
                            cm.f3(new b45(l47Var, j7, arrayList3, arrayList5, j6));
                        }
                    });
                } else {
                    this.d1 = ConnectionsManager.generateClassGuid();
                }
            }
        }
        return Q(ug7Var);
    }

    public final void n(d40 d40Var) {
        TLRPC.TL_document tL_document;
        File file = (File) d40Var.b;
        this.k1 = file;
        long j = d40Var.a;
        this.l1 = j;
        byte[] bArr = (byte[]) d40Var.c;
        String str = null;
        E0(file, j, bArr == null ? null : (byte[]) bArr.clone());
        if (this.v1 == 3) {
            this.E1 = d40Var;
            if (this.z1 != null) {
                l40 l40Var = this.z1;
                l40Var.b.q();
                l40Var.i = true;
                this.z1 = null;
            }
            W(false);
            h0(false);
            return;
        }
        l47.d0(this.j1).E1(this.m1, this.n1, null);
        if (this.v1 == 1) {
            loa f = loa.f(this.h1, null, file.getAbsolutePath(), this.m1, this.q1, this.r1, null, null, null, null, this.w1, this.x1, 0, this.y1 ? Integer.MAX_VALUE : 0, null, null, false);
            f.T = this.o1;
            f.V = this.p1;
            f.H = this.s1;
            f.K = this.t1;
            f.S = 0L;
            n07 n07Var = this.L1;
            this.L1 = null;
            int i = this.j1;
            if (n07Var == null) {
                noa.B(i).q0(f);
            } else {
                rh5 rh5Var = new rh5((Object) n07Var, (Object) f, i, (byte) 6);
                if (n07Var.a) {
                    rh5Var.run();
                } else {
                    n07Var.d = rh5Var;
                    cm.g3(new nd6(n07Var, (byte) 21), 3000L);
                }
            }
        } else {
            this.L1 = null;
        }
        v18 f2 = v18.f(this.j1);
        int i2 = v18.t2;
        Integer valueOf = Integer.valueOf(this.i1);
        if (this.v1 == 2) {
            TLRPC.TL_document tL_document2 = this.h1;
            str = file.getAbsolutePath();
            tL_document = tL_document2;
        } else {
            tL_document = null;
        }
        f2.k(i2, valueOf, tL_document, str);
        s(true);
    }

    public final void n0(boolean z) {
        nt4 nt4Var;
        q4a q4aVar = this.L0;
        if (q4aVar == null || (nt4Var = q4aVar.a.e) == null || nt4Var.Q == z || nt4Var.k == null) {
            return;
        }
        nt4Var.Q = z;
        if (z) {
            nt4Var.d();
        }
        AnimatorSet animatorSet = nt4Var.R;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        nt4Var.R = animatorSet2;
        animatorSet2.setDuration(150L);
        nt4Var.R.setInterpolator(i83.f);
        nt4Var.R.playTogether(ObjectAnimator.ofFloat(nt4Var.k, (Property<mt4, Float>) View.ALPHA, z ? 0.0f : 1.0f), ObjectAnimator.ofFloat(nt4Var.k, (Property<mt4, Float>) View.SCALE_X, z ? 0.8f : 1.0f), ObjectAnimator.ofFloat(nt4Var.k, (Property<mt4, Float>) View.SCALE_Y, z ? 0.8f : 1.0f));
        nt4Var.R.start();
    }

    public final void o0(TextureView textureView, iy iyVar, FrameLayout frameLayout, boolean z) {
        if (textureView != null) {
            if (!z && this.K0 == textureView) {
                if (this.I0 != null && this.L0 == null) {
                    r0(u());
                }
                E();
                this.K0 = null;
                this.P0 = null;
                this.R0 = null;
                return;
            }
            if (this.I0 == null || textureView == this.K0) {
                return;
            }
            E();
            this.Q0 = iyVar != null && iyVar.d;
            this.K0 = textureView;
            if (this.L0 == null) {
                this.I0.z0(textureView);
            }
            this.P0 = iyVar;
            this.R0 = frameLayout;
            if (!this.T0 || iyVar == null) {
                return;
            }
            iyVar.a(this.S0, 0);
        }
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        cm.f3(new k43((Object) this, i, (byte) 23));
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
        ug7 ug7Var;
        if (this.T && VoIPService.getSharedInstance() == null) {
            if (sensorEvent.sensor.getType() == 8) {
                if (g31.a) {
                    pj4.b("proximity changed to " + sensorEvent.values[0] + " max value = " + sensorEvent.sensor.getMaximumRange());
                }
                float f = this.O;
                float f2 = sensorEvent.values[0];
                if (f != f2) {
                    this.N = true;
                }
                this.O = f2;
                if (this.N) {
                    this.M = f2 < 5.0f && f2 != this.e.getMaximumRange();
                }
                j = 0;
                z = 1;
                b = 2;
            } else {
                Sensor sensor = sensorEvent.sensor;
                if (sensor == this.f) {
                    double d = this.L == 0 ? 0.9800000190734863d : 1.0d / (((sensorEvent.timestamp - r2) / 1.0E9d) + 1.0d);
                    this.L = sensorEvent.timestamp;
                    float[] fArr = this.V;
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
                    float[] fArr3 = this.W;
                    fArr3[0] = (fArr2[0] * 0.19999999f) + (f3 * 0.8f);
                    fArr3[1] = (fArr2[1] * 0.19999999f) + (f4 * 0.8f);
                    fArr3[2] = (fArr2[2] * 0.19999999f) + (f5 * 0.8f);
                    float[] fArr4 = this.X;
                    fArr4[0] = fArr2[0] - fArr[0];
                    fArr4[1] = fArr2[1] - fArr[1];
                    fArr4[2] = fArr2[2] - fArr[2];
                } else {
                    j = 0;
                    boolean z4 = true;
                    b = 2;
                    if (sensor == this.h) {
                        float[] fArr5 = this.X;
                        float[] fArr6 = sensorEvent.values;
                        fArr5[0] = fArr6[0];
                        fArr5[1] = fArr6[1];
                        fArr5[2] = fArr6[2];
                        z = z4;
                    } else {
                        z = z4;
                        if (sensor == this.n) {
                            float[] fArr7 = this.W;
                            float[] fArr8 = this.V;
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
                float[] fArr10 = this.V;
                float f9 = fArr10[0];
                float[] fArr11 = this.X;
                float f10 = (fArr10[b] * fArr11[b]) + (fArr10[z] * fArr11[z]) + (f9 * fArr11[0]);
                int i = this.I;
                if (i != 6 && ((f10 > 0.0f && this.U > 0.0f) || (f10 < 0.0f && this.U < 0.0f))) {
                    if (f10 > 0.0f) {
                        z2 = f10 > 15.0f ? z : false;
                        b2 = z;
                    } else {
                        z2 = f10 < -15.0f ? z : false;
                        b2 = b;
                    }
                    byte b3 = this.H;
                    if (b3 != 0 && b3 != b2) {
                        int i2 = this.y;
                        if (i2 != 6 || !z2) {
                            if (!z2) {
                                this.J++;
                            }
                            if (this.J == 10 || i2 != 6 || i != 0) {
                                this.y = 0;
                                this.H = (byte) 0;
                                this.I = 0;
                                this.J = 0;
                            }
                        } else if (i < 6) {
                            int i3 = i + 1;
                            this.I = i3;
                            if (i3 == 6) {
                                this.y = 0;
                                this.H = (byte) 0;
                                this.J = 0;
                                this.K = System.currentTimeMillis();
                                boolean z5 = g31.a;
                            }
                        }
                    } else if (z2 && i == 0 && (b3 == 0 || b3 == b2)) {
                        int i4 = this.y;
                        if (i4 < 6 && !this.M) {
                            this.H = b2;
                            int i5 = i4 + 1;
                            this.y = i5;
                            if (i5 == 6) {
                                this.J = 0;
                            }
                        }
                    } else {
                        if (!z2) {
                            this.J++;
                        }
                        if (b3 != b2 || this.J == 10 || this.y != 6 || i != 0) {
                            this.I = 0;
                            this.y = 0;
                            this.H = (byte) 0;
                            this.J = 0;
                        }
                    }
                }
                this.U = f10;
                float[] fArr12 = this.W;
                this.w = (fArr12[z] <= 2.5f || Math.abs(fArr12[b]) >= 4.0f || Math.abs(this.W[0]) <= 1.5f) ? false : z;
            }
            if (this.I == 6 || this.w) {
                this.x = System.currentTimeMillis();
            }
            boolean z6 = (this.B0 || this.y0 != null || !hwa.k(z) || !a.w || this.Q || !this.R || this.s == null || this.a0) ? false : z;
            boolean z7 = (hwa.k(false) && (ug7Var = this.y0) != null && (ug7.W4(ug7Var.k) || this.y0.l4())) ? z : false;
            boolean z8 = this.M;
            boolean z9 = (this.I == 6 || this.w || System.currentTimeMillis() - this.x < 60) ? z : false;
            boolean z10 = (this.P || this.r) ? z : false;
            boolean z11 = ((z9 || z10) && !t() && !VoIPService.isAnyKindOfCallActive() && (z6 || z7) && !PhotoViewer.q0().V0()) ? z : false;
            PowerManager.WakeLock wakeLock = this.d;
            if (wakeLock != null) {
                if (wakeLock.isHeld()) {
                    if (!z11) {
                        if (g31.a) {
                            pj4.b("wake lock releasing (proximityDetected=" + z8 + ", accelerometerDetected=" + z9 + ", alreadyPlaying=" + z10 + ")");
                        }
                        this.d.release();
                    }
                } else if (z11) {
                    if (g31.a) {
                        pj4.b("wake lock acquiring (proximityDetected=" + z8 + ", accelerometerDetected=" + z9 + ", alreadyPlaying=" + z10 + ")");
                    }
                    this.d.acquire();
                }
            }
            if (this.M) {
                if (z11) {
                    if (z6 && this.A1 == null) {
                        if (!this.r) {
                            if (g31.a) {
                                pj4.b("start record");
                            }
                            this.P = z;
                            if (!D()) {
                                zw1 zw1Var = this.s;
                                ArrayList arrayList2 = zw1Var.P6;
                                ot1 ot1Var = zw1Var.d0;
                                if (ot1Var == null || !ot1Var.Z0()) {
                                    int size = arrayList2.size() - 1;
                                    while (true) {
                                        if (size >= 0) {
                                            ug7 ug7Var2 = (ug7) arrayList2.get(size);
                                            if ((ug7.W4(ug7Var2.k) || ug7Var2.l4()) && ug7Var2.k.media_unread && !ug7Var2.S3()) {
                                                MediaController x = x();
                                                if (x().Q(ug7Var2)) {
                                                    z3 = true;
                                                    arrayList = zw1Var.p6(ug7Var2, true);
                                                } else {
                                                    z3 = true;
                                                    arrayList = null;
                                                }
                                                x.q0(arrayList, z3);
                                            } else {
                                                size--;
                                            }
                                        } else if (zw1Var.getParentActivity() != null && zw1Var.getParentActivity().checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                            zw1Var.getParentActivity().requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 3);
                                        }
                                    }
                                }
                                if (this.P) {
                                    p0();
                                }
                            }
                            this.r = true;
                            this.P = false;
                            U(true);
                            if (this.P) {
                            }
                        }
                    } else if (z7 && !this.P) {
                        if (g31.a) {
                            pj4.b("start listen");
                        }
                        p0();
                        t0(false);
                    }
                    this.I = 0;
                    this.y = 0;
                    this.H = (byte) 0;
                    this.J = 0;
                } else if ((this.f == null || this.h == null) && this.n == null && !VoIPService.isAnyKindOfCallActive()) {
                    if (this.y0 != null && !a.x && z7 && !this.P && !this.B0 && !t()) {
                        if (g31.a) {
                            pj4.b("start listen by proximity only");
                        }
                        p0();
                        t0(false);
                    }
                }
                if (this.K == j && this.I == 6 && Math.abs(System.currentTimeMillis() - this.K) > 1000) {
                    this.I = 0;
                    this.y = 0;
                    this.H = (byte) 0;
                    this.J = 0;
                    this.K = j;
                    return;
                }
                return;
            }
            if (!this.M && !this.B0) {
                if (this.r) {
                    if (g31.a) {
                        pj4.b("stop record");
                    }
                    U(false);
                    this.r = false;
                    this.S = false;
                } else if (this.P) {
                    if (g31.a) {
                        pj4.b("stop listen");
                    }
                    this.P = false;
                    t0(true);
                    this.S = false;
                }
            }
            if (this.K == j) {
            }
        }
    }

    public final void p0() {
        this.P = true;
        AudioManager audioManager = t38.s0;
        audioManager.setBluetoothScoOn(false);
        audioManager.setSpeakerphoneOn(false);
    }

    public final void q0(ArrayList arrayList, boolean z) {
        ArrayList arrayList2 = arrayList != null ? new ArrayList(arrayList) : null;
        this.i0 = arrayList2;
        if (arrayList2 != null) {
            this.h0 = z;
            this.j0 = new SparseArray();
            for (int i = 0; i < this.i0.size(); i++) {
                ug7 ug7Var = (ug7) this.i0.get(i);
                this.j0.put(ug7Var.f1(), ug7Var);
            }
        }
    }

    public final void r0(Bitmap bitmap) {
        if (this.I0 != null) {
            q4a q4aVar = this.L0;
            if (q4aVar != null) {
                q4aVar.a.e();
            } else {
                if (this.N0 == null) {
                    return;
                }
                q4a q4aVar2 = new q4a();
                zt8 zt8Var = q4aVar2.a;
                this.L0 = q4aVar2;
                try {
                    q4aVar2.b = zt8Var.i(this.N0, bitmap, true);
                } catch (Exception e) {
                    pj4.g(e, true);
                }
                if (q4aVar2.b == null) {
                    this.L0 = null;
                    zt8Var.b();
                    return;
                }
            }
            E();
            this.I0.z0(this.L0.b);
        }
    }

    public final void s(boolean z) {
        File file;
        W(false);
        h0(false);
        if (this.z1 != null) {
            l40 l40Var = this.z1;
            l40Var.b.q();
            l40Var.i = true;
            this.z1 = null;
        }
        if (!z && (file = this.k1) != null) {
            Set set = n80.a;
            String absolutePath = file.getAbsolutePath();
            if (absolutePath != null) {
                n80.a.remove(absolutePath);
            }
            this.k1.delete();
        }
        X();
        this.B0 = false;
        this.r = false;
        this.S = false;
    }

    public final void s0() {
        Collections.sort(this.V0, new al6((byte) 4));
    }

    public final void t0(boolean z) {
        ug7 ug7Var = this.y0;
        if (ug7Var != null) {
            v18.f(ug7Var.K1).k(v18.v2, Boolean.valueOf(this.P));
            b0d b0dVar = this.I0;
            if (b0dVar != null) {
                b0dVar.w0(this.P ? 0 : 3);
                if (z) {
                    P(this.y0, true);
                    return;
                }
                if (this.I0.S() < 1000) {
                    this.I0.o0(0L);
                }
                this.I0.g0();
                return;
            }
            b0d b0dVar2 = this.m0;
            boolean z2 = b0dVar2 != null;
            ug7 ug7Var2 = this.y0;
            float f = ug7Var2.b0;
            int i = ug7Var2.j0;
            if (z || b0dVar2 == null || !b0dVar2.c0() || i * f > 1.0f) {
                ug7Var2.b0 = f;
            } else {
                ug7Var2.b0 = 0.0f;
            }
            l(false, true, false, false);
            Q(ug7Var2);
            if (z) {
                if (z2) {
                    cm.g3(new ps6((Object) this, (Object) ug7Var2, (byte) 15), 100L);
                } else {
                    P(ug7Var2, true);
                }
            }
        }
    }

    public final Bitmap u() {
        iy iyVar;
        if (this.K0 != null && (iyVar = this.P0) != null && iyVar.getParent() != null && this.K0.isAvailable()) {
            try {
                return this.K0.getBitmap();
            } catch (Throwable th) {
                pj4.g(th, true);
            }
        }
        return null;
    }

    public final void u0(ug7 ug7Var) {
        synchronized (this.D0) {
            Timer timer = this.C0;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.C0 = null;
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            }
            ug7Var.T0();
            Timer timer2 = new Timer();
            this.C0 = timer2;
            timer2.schedule(new e23(this, ug7Var, (byte) 2), 0L, 17L);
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
    /* JADX WARN: Type inference failed for: r2v4, types: [y10] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dl2 v() {
        FileOutputStream fileOutputStream;
        al2 al2Var;
        al2 al2Var2;
        ?? r11;
        ug7 ug7Var = this.y0;
        FileOutputStream fileOutputStream2 = null;
        String str = null;
        if (ug7Var != null) {
            ?? r2 = 1;
            r2 = 1;
            String z1 = ug7Var.z1(true);
            String x1 = this.y0.x1(true);
            TLRPC.Document F0 = this.y0.F0();
            if (this.y0.l4() || ug7.Q4(this.y0.k) || this.y0.N3()) {
                ug7 ug7Var2 = this.y0;
                File file = (!ug7Var2.y0 || ug7Var2.k == null) ? null : new File(this.y0.k.attachPath);
                if (file == null || !file.exists()) {
                    kj4.H(this.y0.K1);
                    file = kj4.O(this.y0.k, false, true);
                }
                if (file != null && file.exists()) {
                    String u1 = this.y0.u1();
                    Uri parse = Uri.parse("file://" + file.getAbsolutePath());
                    n57 n57Var = new n57(0);
                    y10 y10Var = this.H0;
                    if (y10Var != null) {
                        if (!TextUtils.isEmpty(y10Var.c)) {
                            n57Var.b("com.google.android.gms.cast.metadata.TITLE", this.H0.c);
                        }
                        if (!TextUtils.isEmpty(this.H0.d)) {
                            n57Var.b("com.google.android.gms.cast.metadata.ARTIST", this.H0.d);
                        }
                        if (!TextUtils.isEmpty(this.H0.f)) {
                            n57Var.b("com.google.android.gms.cast.metadata.ALBUM_TITLE", this.H0.f);
                        }
                        if (!TextUtils.isEmpty(this.H0.e)) {
                            n57Var.b("com.google.android.gms.cast.metadata.ALBUM_ARTIST", this.H0.e);
                        }
                        if (!TextUtils.isEmpty(this.H0.m)) {
                            n57Var.b("com.google.android.gms.cast.metadata.COMPOSER", this.H0.m);
                        }
                        short s = this.H0.k;
                        Bundle bundle = n57Var.b;
                        if (s != 0) {
                            r11 = "com.google.android.gms.cast.metadata.DISC_NUMBER";
                            n57.c(2, "com.google.android.gms.cast.metadata.DISC_NUMBER");
                            bundle.putInt("com.google.android.gms.cast.metadata.DISC_NUMBER", s);
                        }
                        short s2 = this.H0.j;
                        FileOutputStream fileOutputStream3 = r11;
                        if (s2 != 0) {
                            n57.c(2, "com.google.android.gms.cast.metadata.TRACK_NUMBER");
                            bundle.putInt("com.google.android.gms.cast.metadata.TRACK_NUMBER", s2);
                            fileOutputStream3 = "com.google.android.gms.cast.metadata.TRACK_NUMBER";
                        }
                        y10 y10Var2 = this.H0;
                        if (y10Var2.o != null) {
                            File file2 = y10Var2.q;
                            if (file2 == null || !file2.exists()) {
                                file2 = aqb.w(ztc.w0, "jpg");
                                try {
                                    try {
                                        Bitmap bitmap = this.H0.o;
                                        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
                                        fileOutputStream = new FileOutputStream(file2);
                                        try {
                                            bitmap.compress(compressFormat, 80, fileOutputStream);
                                            try {
                                                fileOutputStream.close();
                                                fileOutputStream3 = fileOutputStream;
                                            } catch (Exception e) {
                                                pj4.g(e, true);
                                                fileOutputStream3 = fileOutputStream;
                                            }
                                        } catch (Exception e2) {
                                            e = e2;
                                            pj4.g(e, true);
                                            if (fileOutputStream != null) {
                                                try {
                                                    fileOutputStream.close();
                                                } catch (Exception e3) {
                                                    pj4.g(e3, true);
                                                }
                                            }
                                            file2 = null;
                                            fileOutputStream3 = fileOutputStream;
                                            r2 = this.H0;
                                            r2.q = file2;
                                            if (file2 != null) {
                                                p97 p97Var = (p97) yk2.A().b;
                                                al2Var = (al2) p97Var.b;
                                                if (al2Var != null) {
                                                }
                                                str = "/file" + Utilities.c.nextLong();
                                                al2Var2 = (al2) p97Var.b;
                                                if (al2Var2 == null) {
                                                }
                                                al2Var2.k(file2, str);
                                                n57Var.a.add(new wid(Uri.parse(al2.i(al2.h(), str)), 0, 0));
                                            }
                                            bl2 bl2Var = new bl2(u1, parse, "/player_" + this.y0.f1());
                                            bl2Var.e = z1;
                                            bl2Var.f = x1;
                                            bl2Var.h = n57Var;
                                            return new dl2(new cl2(bl2Var));
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        fileOutputStream2 = fileOutputStream3;
                                        if (fileOutputStream2 != null) {
                                            try {
                                                fileOutputStream2.close();
                                            } catch (Exception e4) {
                                                pj4.g(e4, r2);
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
                                r2 = this.H0;
                                r2.q = file2;
                            }
                            if (file2 != null && file2.exists()) {
                                p97 p97Var2 = (p97) yk2.A().b;
                                al2Var = (al2) p97Var2.b;
                                if (al2Var != null) {
                                    Pair pair = al2Var.i;
                                    if ((pair == null ? null : (File) pair.second) != null) {
                                        if (TextUtils.equals((pair == null ? null : (File) pair.second).getAbsolutePath(), file2.getAbsolutePath())) {
                                            Pair pair2 = ((al2) p97Var2.b).i;
                                            if (pair2 != null) {
                                                str = (String) pair2.first;
                                            }
                                            n57Var.a.add(new wid(Uri.parse(al2.i(al2.h(), str)), 0, 0));
                                        }
                                    }
                                }
                                str = "/file" + Utilities.c.nextLong();
                                al2Var2 = (al2) p97Var2.b;
                                if (al2Var2 == null) {
                                    al2Var2 = new al2();
                                    p97Var2.b = al2Var2;
                                }
                                al2Var2.k(file2, str);
                                n57Var.a.add(new wid(Uri.parse(al2.i(al2.h(), str)), 0, 0));
                            }
                        }
                    }
                    bl2 bl2Var2 = new bl2(u1, parse, "/player_" + this.y0.f1());
                    bl2Var2.e = z1;
                    bl2Var2.f = x1;
                    bl2Var2.h = n57Var;
                    return new dl2(new cl2(bl2Var2));
                }
            }
            b0d b0dVar = this.I0;
            if (b0dVar != null) {
                return b0dVar.Q(ny6.p(new StringBuilder(), F0 != null ? F0.id : this.y0.f1(), ""), z1, x1);
            }
            b0d b0dVar2 = this.m0;
            if (b0dVar2 != null) {
                return b0dVar2.Q(ny6.p(new StringBuilder(), F0 != null ? F0.id : this.y0.f1(), ""), z1, x1);
            }
        }
        return null;
    }

    public final void v0(zw1 zw1Var) {
        if (zw1Var != null) {
            if ((this.f == null && this.n == null) || this.e == null) {
                return;
            }
            if (!hwa.k(false)) {
                ug7 ug7Var = this.y0;
                if (ug7Var == null) {
                    return;
                }
                if (!ug7.W4(ug7Var.k) && !this.y0.l4()) {
                    return;
                }
            }
            this.s = zw1Var;
            if (this.T) {
                return;
            }
            float[] fArr = this.V;
            fArr[2] = 0.0f;
            fArr[1] = 0.0f;
            fArr[0] = 0.0f;
            float[] fArr2 = this.X;
            fArr2[2] = 0.0f;
            fArr2[1] = 0.0f;
            fArr2[0] = 0.0f;
            float[] fArr3 = this.W;
            fArr3[2] = 0.0f;
            fArr3[1] = 0.0f;
            fArr3[0] = 0.0f;
            this.L = 0L;
            this.U = 0.0f;
            this.y = 0;
            this.H = (byte) 0;
            this.J = 0;
            this.I = 0;
            Utilities.e.b(new sz6(this, (byte) 3));
            this.T = true;
        }
    }

    public final void w0(int i, long j, ug7 ug7Var, ug7 ug7Var2, TL_stories.StoryItem storyItem, int i2, boolean z, yla ylaVar, long j2, ij7 ij7Var) {
        ug7 ug7Var3 = this.y0;
        boolean z2 = (ug7Var3 == null || !H(ug7Var3) || G()) ? false : true;
        this.B0 = z;
        W(true);
        try {
            this.O0.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (this.B1 && !V()) {
            cm.f3(new vw2(i, i2, (byte) 5));
            return;
        }
        this.L1 = null;
        this.B1 = true;
        this.C1 = false;
        this.D1 = false;
        this.j1 = i;
        this.i1 = i2;
        this.m1 = j;
        this.o1 = j2;
        this.p1 = ij7Var;
        this.n1 = ug7Var2 == null ? 0L : ug7.e2(i, ug7Var2.k, false, false);
        this.q1 = ug7Var;
        this.r1 = ug7Var2;
        this.s1 = storyItem;
        this.t1 = ylaVar;
        this.k1 = null;
        this.l1 = 0L;
        this.v1 = (byte) 0;
        this.A1 = new tz6(this, i, j, i2, (byte) 0);
        cm.g3(this.A1, z2 ? 500L : 50L);
    }

    public final void x0() {
        if (this.f0.isEmpty()) {
            return;
        }
        u07 u07Var = (u07) this.f0.get(0);
        byc bycVar = u07Var.b;
        synchronized (this.b) {
            if (bycVar != null) {
                bycVar.W = false;
            }
        }
        new Thread(new nd6(u07Var, (byte) 22)).start();
    }

    public final float y(boolean z) {
        return z ? this.u0 : this.t0;
    }

    public final void y0() {
        synchronized (this.D0) {
            Timer timer = this.C0;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.C0 = null;
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            }
        }
    }

    public final long z(ug7 ug7Var) {
        ug7 ug7Var2 = this.y0;
        if ((this.m0 != null || this.I0 != null) && ug7Var != null && ug7Var2 != null && K(ug7Var)) {
            try {
                b0d b0dVar = this.m0;
                if (b0dVar != null) {
                    return b0dVar.S();
                }
                b0d b0dVar2 = this.I0;
                if (b0dVar2 != null) {
                    return b0dVar2.S();
                }
            } catch (Exception unused) {
            }
        }
        return -1L;
    }

    public final void z0(zw1 zw1Var, boolean z, boolean z2) {
        if (this.S) {
            this.S = false;
            return;
        }
        byte b = 2;
        if (z2) {
            if (this.h1 == null || J()) {
                A0(z ? 2 : 0, 0, false, false);
            } else {
                B0(false);
            }
        }
        if (!this.T || this.S) {
            return;
        }
        if ((this.f == null && this.n == null) || this.e == null || this.s != zw1Var) {
            return;
        }
        this.s = null;
        this.T = false;
        this.w = false;
        this.M = false;
        this.r = false;
        this.P = false;
        Utilities.e.b(new sz6(this, b));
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
