package org.telegram.messenger;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Dialog;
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
import java.io.Serializable;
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
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class MediaController implements AudioManager.OnAudioFocusChangeListener, ss7, SensorEventListener {
    public static final ConcurrentHashMap N1 = new ConcurrentHashMap();
    public static volatile MediaController O1;
    public static long P1;
    public static boolean Q1;
    public bs6 A0;
    public volatile ir6 A1;
    public boolean B0;
    public boolean B1;
    public boolean C1;
    public boolean D1;
    public boolean E0;
    public i40 E1;
    public boolean F0;
    public xv6 F1;
    public es6 G0;
    public float G1;
    public byte H;
    public c20 H0;
    public ValueAnimator H1;
    public int I;
    public bof I0;
    public int J;
    public boolean J0;
    public yw J1;
    public long K;
    public TextureView K0;
    public boolean K1;
    public js9 L0;
    public gk4 L1;
    public boolean M;
    public ImageView M0;
    public gs6 M1;
    public boolean N;
    public LaunchActivity N0;
    public ViewGroup O0;
    public boolean P;
    public ny P0;
    public boolean Q;
    public boolean Q0;
    public boolean R;
    public FrameLayout R0;
    public boolean S;
    public float S0;
    public boolean T;
    public boolean T0;
    public float U;
    public bg7 U0;
    public byte Y;
    public int Y0;
    public boolean Z;
    public boolean Z0;
    public final r10 a;
    public boolean a0;
    public boolean b1;
    public SensorManager c;
    public boolean c0;
    public long c1;
    public PowerManager.WakeLock d;
    public int d1;
    public Sensor e;
    public is6 e0;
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
    public ha7 p1;
    public int q0;
    public z77 q1;
    public boolean r;
    public String r0;
    public z77 r1;
    public wu1 s;
    public long s0;
    public e0d s1;
    public v8a t1;
    public byte v1;
    public boolean w;
    public boolean w1;
    public long x;
    public float x0;
    public int x1;
    public int y;
    public z77 y0;
    public boolean y1;
    public z77 z0;
    public volatile q40 z1;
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
    public bof m0 = null;
    public bof n0 = null;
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
    public final qr6 g1 = new qr6(this);
    public int i1 = -1;
    public final Object u1 = new Object();
    public final vf0 I1 = new vf0(this, 7);

    public MediaController() {
        byte b = 1;
        this.a = new r10(this, b);
        Utilities.e.b(new hr6(this, (byte) 0));
        pm.h3(new hr6(this, b));
    }

    public static int B(String str) {
        int i;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(str);
            i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(20));
        } catch (Exception e) {
            qe4.g(e, true);
            i = 0;
        }
        try {
            mediaMetadataRetriever.release();
        } catch (Throwable th) {
            qe4.g(th, true);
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
                                qe4.g(e, true);
                                return true;
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e3) {
                qe4.g(e3, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    qe4.g(e4, true);
                }
            }
            throw th;
        }
    }

    public static void G0(File file, File file2, OutputStream outputStream, boolean[] zArr) {
        String n = qp8.n(file2.length(), "<?xpacket begin=\"\ufeff\" id=\"W5M0MpCehiHzreSzNTczkc9d\"?><x:xmpmeta xmlns:x=\"adobe:ns:meta/\"><rdf:RDF xmlns:rdf=\"http://www.w3.org/1999/02/22-rdf-syntax-ns#\"><rdf:Description rdf:about=\"\" xmlns:GCamera=\"http://ns.google.com/photos/1.0/camera/\" xmlns:Container=\"http://ns.google.com/photos/1.0/container/\" xmlns:Item=\"http://ns.google.com/photos/1.0/container/item/\" GCamera:MotionPhoto=\"1\" GCamera:MotionPhotoVersion=\"1\" GCamera:MotionPhotoPresentationTimestampUs=\"0\"><Container:Directory><rdf:Seq><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"image/jpeg\" Item:Semantic=\"Primary\" Item:Length=\"0\" Item:Padding=\"0\"/></rdf:li><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"video/mp4\" Item:Semantic=\"MotionPhoto\" Item:Length=\"", "\" Item:Padding=\"0\"/></rdf:li></rdf:Seq></Container:Directory></rdf:Description></rdf:RDF></x:xmpmeta><?xpacket end=\"w\"?>");
        byte[] bytes = "http://ns.adobe.com/xap/1.0/\u0000".getBytes("UTF-8");
        byte[] bytes2 = n.getBytes("UTF-8");
        int length = bytes.length + bytes2.length + 2;
        if (length > 65535) {
            qf6.o(loa.k(length, "XMP segment too large: "));
            return;
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            int read = fileInputStream.read();
            int read2 = fileInputStream.read();
            if (read != 255 || read2 != 216) {
                throw new IOException("Not a JPEG: " + file);
            }
            outputStream.write(ws7.d4);
            outputStream.write(ws7.s3);
            outputStream.write(ws7.d4);
            outputStream.write(ws7.B3);
            outputStream.write((length >> 8) & ws7.d4);
            outputStream.write(length & ws7.d4);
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
                                    qe4.g(e, true);
                                    return true;
                                }
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e3) {
                qe4.g(e3, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    qe4.g(e4, true);
                }
            }
            throw th;
        }
    }

    public static void M() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            pm.h3(new uj6((byte) 4));
        } else {
            cx4.a().b(0);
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
                int C = (int) (((int) loa.C(f, 2000.0f, 1000.0f, 1.13f)) / (921600.0f / (i5 * i4)));
                return i3 >= C ? min : min > i6 ? i6 : Math.max(min, C);
            }
            i6 = 2600000;
        }
        f = 1.0f;
        int min2 = (int) (((int) (i3 / Math.min(i / i4, i2 / i5))) * f2);
        int C2 = (int) (((int) loa.C(f, 2000.0f, 1000.0f, 1.13f)) / (921600.0f / (i5 * i4)));
        if (i3 >= C2) {
        }
    }

    public static void a0(String str, String str2, Context context, yjf yjfVar) {
        bf bfVar;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || context == null) {
            return;
        }
        File file = new File(str);
        File file2 = new File(str2);
        if (!file.exists() || !file2.exists()) {
            b0(str, context, 0, null, null, yjfVar);
            return;
        }
        if (pm.K1(Uri.fromFile(file), 0) || pm.K1(Uri.fromFile(file2), 0)) {
            return;
        }
        byte b = 1;
        boolean[] zArr = {false};
        boolean[] zArr2 = new boolean[1];
        try {
            bf bfVar2 = new bf(2, null, context);
            bfVar2.n(rf6.M0(2131748415, null));
            bfVar2.setCanceledOnTouchOutside(false);
            bfVar2.setCancelable(true);
            bfVar2.setOnCancelListener(new vo1(zArr, (byte) 3));
            pm.i3(new jr6(zArr2, bfVar2, b), 250L);
            bfVar = bfVar2;
        } catch (Exception e) {
            qe4.g(e, true);
            bfVar = null;
        }
        new Thread(new vb7(file, file2, zArr, yjfVar, bfVar, zArr2)).start();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b0(String str, Context context, int i, String str2, String str3, yjf yjfVar) {
        File file;
        bf bfVar;
        if (str == null || context == null) {
            return;
        }
        byte b = 0;
        if (!TextUtils.isEmpty(str)) {
            File file2 = new File(str);
            if (file2.exists() && !pm.K1(Uri.fromFile(file2), 0)) {
                file = file2;
                if (file == null) {
                    boolean[] zArr = {false};
                    if (file.exists()) {
                        boolean[] zArr2 = new boolean[1];
                        if (i != 0) {
                            try {
                                bf bfVar2 = new bf(2, null, context);
                                bfVar2.n(rf6.M0(2131748415, null));
                                bfVar2.setCanceledOnTouchOutside(false);
                                bfVar2.setCancelable(true);
                                bfVar2.setOnCancelListener(new vo1(zArr, (byte) 2));
                                pm.i3(new jr6(zArr2, bfVar2, b), 250L);
                                bfVar = bfVar2;
                            } catch (Exception e) {
                                qe4.g(e, true);
                            }
                            new Thread(new ul0(i, (Object) file, (Serializable) str2, (Dialog) bfVar, (Object) zArr, (Object) str3, (Object) yjfVar, (Object) zArr2, (byte) 4)).start();
                            return;
                        }
                        bfVar = null;
                        new Thread(new ul0(i, (Object) file, (Serializable) str2, (Dialog) bfVar, (Object) zArr, (Object) str3, (Object) yjfVar, (Object) zArr2, (byte) 4)).start();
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
            String F = le4.F(file);
            String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(F);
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
                    str = pm.q0(0, F);
                }
                contentUri = MediaStore.Images.Media.getContentUri("external_primary");
                contentValues.put("relative_path", new File(Environment.DIRECTORY_PICTURES, "Telegram") + File.separator);
                contentValues.put("_display_name", str);
                contentValues.put("mime_type", mimeTypeFromExtension);
            } else if (i == 1) {
                if (str == null) {
                    str = pm.q0(1, F);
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
                pm.D(fileInputStream, a.b.getContentResolver().openOutputStream(insert));
                fileInputStream.close();
            }
            return insert;
        } catch (Exception e) {
            qe4.g(e, true);
            return null;
        }
    }

    public static native boolean cropOpusFile(String str, String str2, long j, long j2);

    public static void d0(Context context, l5 l5Var, ArrayList arrayList, pi7 pi7Var) {
        if (arrayList.isEmpty()) {
            return;
        }
        as6 as6Var = new as6(context, l5Var, arrayList, pi7Var);
        pm.i3(new zr6(as6Var, (byte) 2), 250L);
        new Thread(new zr6(as6Var, (byte) 3)).start();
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
        if (oia.p0 && !l6i.d("android.permission.BLUETOOTH_CONNECT")) {
            oia.p0 = false;
            oia.z();
        }
        if (!(audioManager.isBluetoothScoAvailableOffCall() && oia.p0) && z) {
            return;
        }
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter != null) {
            try {
            } catch (SecurityException unused) {
                return;
            } catch (Throwable th) {
                qe4.g(th, true);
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
    
        qe4.g(r0, true);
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
                String s = le4.s(w(uri));
                if (s == null) {
                    int p = oia.p();
                    oia.z();
                    Locale locale = Locale.US;
                    s = p + "." + str;
                }
                file = pm.j1();
                try {
                    file.mkdirs();
                    if (!pm.K1(Uri.fromFile(file), 0)) {
                        int i3 = 0;
                        do {
                            File j1 = pm.j1();
                            if (i3 == 0) {
                                file2 = new File(j1, s);
                            } else {
                                int lastIndexOf = s.lastIndexOf(".");
                                if (lastIndexOf > 0) {
                                    file = new File(j1, s.substring(0, lastIndexOf) + " (" + i3 + ")" + s.substring(lastIndexOf));
                                    i3++;
                                } else {
                                    file2 = new File(j1, s + " (" + i3 + ")");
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
                                    if (pm.K1(null, ((Integer) r8.invoke(fileInputStream.getFD(), null)).intValue())) {
                                        try {
                                            inputStream.close();
                                        } catch (Exception e) {
                                            qe4.g(e, true);
                                        }
                                        if (j > 0) {
                                        }
                                    }
                                } catch (Throwable th2) {
                                    qe4.g(th2, true);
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
                                                    qe4.g(e2, true);
                                                }
                                                try {
                                                    r8.close();
                                                } catch (Exception e3) {
                                                    qe4.g(e3, true);
                                                }
                                                if (j > 0) {
                                                }
                                            }
                                        }
                                    } catch (Exception e4) {
                                        e = e4;
                                        i2 = i;
                                        qe4.g(e, true);
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                            } catch (Exception e5) {
                                                qe4.g(e5, true);
                                            }
                                        }
                                        if (r8 != 0) {
                                            try {
                                                r8.close();
                                            } catch (Exception e6) {
                                                qe4.g(e6, true);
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
                                                qe4.g(e7, true);
                                            }
                                        }
                                        if (fileOutputStream != null) {
                                            try {
                                                fileOutputStream.close();
                                            } catch (Exception e8) {
                                                qe4.g(e8, true);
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
            qe4.g(e13, true);
        }
        if (j > 0) {
            file.delete();
        }
        return absolutePath;
    }

    public static File p(String str) {
        File file;
        try {
            File j1 = pm.j1();
            j1.mkdirs();
            if (pm.K1(Uri.fromFile(j1), 0)) {
                return null;
            }
            int i = 0;
            do {
                File j12 = pm.j1();
                if (i == 0) {
                    file = new File(j12, str);
                } else {
                    int lastIndexOf = str.lastIndexOf(".");
                    if (lastIndexOf > 0) {
                        file = new File(j12, str.substring(0, lastIndexOf) + " (" + i + ")" + str.substring(lastIndexOf));
                    } else {
                        file = new File(j12, str + " (" + i + ")");
                    }
                }
                i++;
            } while (file.exists());
            return file;
        } catch (Exception e) {
            qe4.g(e, true);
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
            for (AudioDeviceInfo audioDeviceInfo : vu7.s0.getDevices(2)) {
                int type = audioDeviceInfo.getType();
                if ((type == 8 || type == 7 || type == 26 || type == 27 || type == 4 || type == 3) && audioDeviceInfo.isSink()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            qe4.g(e, true);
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
                    qe4.g(e, true);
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
            qe4.g(e3, true);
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

    public final long A(z77 z77Var) {
        long j;
        z77 z77Var2 = this.y0;
        if (this.I0 == null || this.m0 != null || z77Var == null || z77Var2 == null || !K(z77Var)) {
            return z(z77Var);
        }
        try {
            bof bofVar = this.I0;
            long S = bofVar.S();
            ena enaVar = bofVar.j0;
            if (enaVar != null) {
                long nanoTime = System.nanoTime();
                synchronized (enaVar) {
                    long j2 = Long.MIN_VALUE;
                    long j3 = -1;
                    for (int i = 0; i < enaVar.d; i++) {
                        long j4 = enaVar.a[i];
                        if (j4 <= nanoTime && j4 > j2) {
                            j3 = enaVar.b[i];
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
        i40 i40Var = this.E1;
        if (i40Var != null) {
            this.E1 = null;
            if (i == 0) {
                s(false);
                return;
            }
            this.v1 = i;
            this.w1 = z;
            this.x1 = i2;
            this.y1 = z2;
            n(i40Var);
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
                        q40 q40Var = this.z1;
                        q40Var.h = false;
                        q40Var.b.b();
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
            pm.r(this.A1);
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
            q40 q40Var2 = this.z1;
            if (i == 0) {
                q40Var2.h = false;
                q40Var2.b.b();
                s(false);
            } else {
                q40Var2.h = true;
                e50 e50Var = q40Var2.b;
                e50Var.getClass();
                e50.s();
                int i3 = e50Var.e().a;
                if (q40Var2.h && (i3 == 3 || i3 == 5)) {
                    q40Var2.h = false;
                    q40Var2.b.i();
                }
            }
        }
        try {
            this.O0.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        final int i4 = this.j1;
        final int i5 = this.i1;
        pm.h3(new Runnable() { // from class: lr6
            @Override // java.lang.Runnable
            public final void run() {
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                ws7.f(i4).k(ws7.p2, Integer.valueOf(i5), Integer.valueOf(i == 2 ? 1 : 0));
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
                q40 q40Var = this.z1;
                e50 e50Var = q40Var.b;
                e50Var.getClass();
                e50.s();
                int i = e50Var.e().a;
                if (i == 6) {
                    q40Var.j = !q40Var.j;
                    return;
                }
                q40Var.j = false;
                if (i == 3) {
                    q40Var.b.o();
                    return;
                }
                if (i == 5) {
                    e50 e50Var2 = q40Var.b;
                    e50Var2.getClass();
                    e50.s();
                    if (e50Var2.G == 5) {
                        e50Var2.h.b("resume requested: trim=" + e50Var2.r + ".." + e50Var2.s + ", sourceDurationMs=" + e50Var2.k());
                        e50Var2.r();
                        e50Var2.u(6);
                        b50 b50Var = e50Var2.z;
                        if (b50Var == null) {
                            e50Var2.h(new IllegalStateException("Output generation is missing"));
                            return;
                        }
                        long j = e50Var2.r;
                        long j2 = e50Var2.s;
                        boolean z2 = j2 >= e50.t(e50Var2.p);
                        e50Var2.l(1);
                        long j3 = ((j2 - j) * 48000) / 1000;
                        e50Var2.p = j3;
                        e50Var2.r = 0L;
                        e50Var2.s = e50.t(j3);
                        e50Var2.d();
                        e50Var2.h.b("resume prefix selected: source=" + b50Var.b.getName() + ", trim=" + j + ".." + j2);
                        File file = b50Var.b;
                        if (z2) {
                            j2 = -1;
                        }
                        e50Var2.w(j, j2, file);
                    }
                }
            }
        }
    }

    public final boolean C() {
        ArrayList arrayList;
        z77 z77Var = this.y0;
        return z77Var == null || !(z77.f5(z77Var.k) || this.y0.u4()) || (arrayList = this.i0) == null || arrayList.size() <= 1 || !this.i0.contains(this.y0) || this.i0.indexOf(this.y0) >= this.i0.size() - 1;
    }

    public final boolean C0(int i, ArrayList arrayList) {
        z77 z77Var;
        int i2;
        z77 z77Var2;
        int i3 = this.Y0;
        boolean z = ConnectionsManager.getInstance(zhf.w0).getConnectionState() == 2;
        this.Y0 += i;
        if (z) {
            while (this.Y0 < arrayList.size() && (i2 = this.Y0) >= 0 && ((z77Var2 = (z77) arrayList.get(i2)) == null || !z77Var2.z0)) {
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
                    z77Var = (z77) arrayList.get(i5);
                    if (z77Var == null && z77Var.z0) {
                        break;
                    }
                    this.Y0 += i;
                } else {
                    if (i5 < i3) {
                        break;
                    }
                    z77Var = (z77) arrayList.get(i5);
                    if (z77Var == null) {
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
        wu1 wu1Var = this.s;
        return wu1Var != null && this.i1 == wu1Var.getClassGuid();
    }

    public final void D0() {
        z77 z77Var = this.y0;
        if (z77Var != null && G() && this.l0 && (z77.f5(z77Var.k) || z77Var.W3())) {
            Q(z77Var);
        }
        this.l0 = false;
    }

    public final void E() {
        ImageView imageView = this.M0;
        if (imageView != null) {
            pm.F2(imageView);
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

    public final void F0(z77 z77Var, int[] iArr, boolean z, boolean z2, int i) {
        z77 z77Var2;
        if (this.I0 != null) {
            if (i == 4 || i == 1) {
                try {
                    this.N0.getWindow().clearFlags(128);
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            } else {
                try {
                    this.N0.getWindow().addFlags(128);
                } catch (Exception e2) {
                    qe4.g(e2, true);
                }
            }
            qr6 qr6Var = this.g1;
            if (i == 3) {
                this.J0 = true;
                z77 z77Var3 = this.y0;
                if (z77Var3 != null && (z77.Z4(z77Var3.k) || this.y0.u4())) {
                    pm.r(qr6Var);
                    le4.I(z77Var.K1).c0(this.y0.I0(), true, false);
                }
                this.T0 = true;
                return;
            }
            if (i == 2) {
                if (!z2 || (z77Var2 = this.y0) == null) {
                    return;
                }
                if (z77.Z4(z77Var2.k) || this.y0.u4()) {
                    if (this.J0) {
                        qr6Var.run();
                        return;
                    } else {
                        pm.i3(qr6Var, 1000L);
                        return;
                    }
                }
                return;
            }
            if (this.I0.c0() && i == 4) {
                z77 z77Var4 = this.y0;
                if (z77Var4 == null || !z77.Z4(z77Var4.k) || z || (iArr != null && iArr[0] >= 4)) {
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

    public final boolean H(z77 z77Var) {
        z77 z77Var2;
        boolean z;
        if (z77Var != null && z77Var.k2) {
            return false;
        }
        if ((this.m0 == null && this.I0 == null) || z77Var == null || (z77Var2 = this.y0) == null) {
            return false;
        }
        long j = z77Var2.T;
        if (j != 0 && j == z77Var.T) {
            z = this.E0;
        } else {
            if (!K(z77Var)) {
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

    public final boolean K(z77 z77Var) {
        z77 z77Var2 = this.y0;
        if (z77Var2 != null && z77.E0(z77Var2.k) == z77.E0(z77Var.k) && this.y0.j1() == z77Var.j1()) {
            if ((this.y0.T == 0) == (z77Var.T == 0)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N() {
        z77 z77Var;
        int i;
        long j;
        long j2;
        long j3;
        oee oeeVar;
        bg7 bg7Var = this.U0;
        if (bg7Var != null) {
            bg7Var.b();
            return;
        }
        if (this.b1 || (z77Var = this.y0) == null || z77Var.r1 || nth.B(z77.E0(z77Var.k)) || (i = this.d1) == 0) {
            return;
        }
        es6 es6Var = this.G0;
        byte b = 0;
        if (es6Var == null) {
            boolean[] zArr = this.a1;
            boolean z = zArr[0];
            int[] iArr = this.f1;
            if (!z) {
                this.b1 = true;
                cw6.e0(l5.a(this.y0.K1).a).R0(z77.E0(this.y0.k), 50, iArr[0], 0, 4, this.e1, 1, this.d1, 0, null, null);
                return;
            } else {
                if (this.c1 == 0 || zArr[1]) {
                    return;
                }
                this.b1 = true;
                cw6.e0(l5.a(this.y0.K1).a).R0(this.c1, 50, iArr[0], 0, 4, 0L, 1, this.d1, 0, null, null);
                return;
            }
        }
        if (es6Var.g) {
            return;
        }
        ArrayList arrayList = this.V0;
        if (arrayList.isEmpty()) {
            return;
        }
        int i2 = ((z77) arrayList.get(0)).K1;
        if (this.G0.c != 0) {
            lee leeVar = new lee();
            es6 es6Var2 = this.G0;
            leeVar.q = es6Var2.a;
            leeVar.limit = 20;
            yj4 yj4Var = es6Var2.b;
            leeVar.filter = yj4Var == null ? new ric((byte) 2) : yj4Var.e;
            leeVar.peer = gg7.w1(l5.a(i2).a).n1(this.G0.c);
            leeVar.offset_id = ((z77) c50.g(1, arrayList)).j1();
            es6 es6Var3 = this.G0;
            long j4 = es6Var3.d;
            if (j4 > 0) {
                leeVar.min_date = (int) (j4 / 1000);
            }
            long j5 = es6Var3.e;
            oeeVar = leeVar;
            if (j5 > 0) {
                leeVar.min_date = (int) (j5 / 1000);
                oeeVar = leeVar;
            }
        } else {
            oee oeeVar2 = new oee();
            oeeVar2.limit = 20;
            es6 es6Var4 = this.G0;
            oeeVar2.q = es6Var4.a;
            oeeVar2.filter = es6Var4.b.e;
            z77 z77Var2 = (z77) c50.g(1, arrayList);
            oeeVar2.offset_id = z77Var2.j1();
            es6 es6Var5 = this.G0;
            oeeVar2.offset_rate = es6Var5.h;
            oeeVar2.flags |= 1;
            oeeVar2.folder_id = es6Var5.i ? 1 : 0;
            bnc bncVar = z77Var2.k.peer_id;
            long j6 = bncVar.channel_id;
            if (j6 == 0) {
                j6 = bncVar.chat_id;
                if (j6 == 0) {
                    j = bncVar.user_id;
                    oeeVar2.offset_peer = gg7.w1(i2).n1(j);
                    es6 es6Var6 = this.G0;
                    j2 = es6Var6.d;
                    if (j2 > 0) {
                        oeeVar2.min_date = (int) (j2 / 1000);
                    }
                    j3 = es6Var6.e;
                    oeeVar = oeeVar2;
                    if (j3 > 0) {
                        oeeVar2.min_date = (int) (j3 / 1000);
                        oeeVar = oeeVar2;
                    }
                }
            }
            j = -j6;
            oeeVar2.offset_peer = gg7.w1(i2).n1(j);
            es6 es6Var62 = this.G0;
            j2 = es6Var62.d;
            if (j2 > 0) {
            }
            j3 = es6Var62.e;
            oeeVar = oeeVar2;
            if (j3 > 0) {
            }
        }
        this.b1 = true;
        ConnectionsManager.getInstance(i2).sendRequest(oeeVar, new mr6(this, i, i2, b));
    }

    public final boolean P(z77 z77Var, boolean z) {
        if ((this.m0 != null || this.I0 != null) && z77Var != null && this.y0 != null && K(z77Var)) {
            y0();
            try {
                if (this.m0 == null) {
                    bof bofVar = this.I0;
                    if (bofVar != null) {
                        bofVar.f0();
                    }
                } else if (!z || up.x() || z77.f5(this.y0.k) || this.y0.P0() * (1.0f - this.y0.b0) <= 1.0d || !LaunchActivity.M1) {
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
                    this.H1.addListener(new qg4((Object) this, (byte) 26));
                    this.H1.start();
                }
                this.k0 = true;
                ws7.f(this.y0.K1).k(ws7.i2, Integer.valueOf(this.y0.j1()));
                try {
                    up.b(1);
                    if (!this.K1) {
                        if (uh2.a0().c0()) {
                            uh2.a0().m0(v());
                        }
                        up.B(false);
                    }
                    return true;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return true;
                }
            } catch (Exception e2) {
                qe4.g(e2, true);
                this.k0 = false;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:324:0x0124, code lost:
    
        if (r41.M1 == null) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0179, code lost:
    
        if (r4 == false) goto L87;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0483 A[Catch: Exception -> 0x04fb, TryCatch #5 {Exception -> 0x04fb, blocks: (B:111:0x03a4, B:112:0x03a9, B:113:0x03ae, B:115:0x03ba, B:116:0x03ca, B:118:0x03cf, B:119:0x0431, B:121:0x0437, B:122:0x043f, B:124:0x0445, B:126:0x044b, B:128:0x0455, B:130:0x0459, B:132:0x045f, B:133:0x046b, B:135:0x0483, B:136:0x0488, B:137:0x0498, B:139:0x049e, B:141:0x04a2, B:142:0x04a9, B:145:0x04b2, B:147:0x04c0, B:149:0x04c4, B:150:0x04cc, B:215:0x04f1, B:217:0x0462, B:218:0x048e, B:220:0x0492, B:242:0x03e0, B:244:0x03ea, B:246:0x03f7, B:250:0x040f, B:251:0x0413, B:253:0x0421, B:256:0x03dd, B:241:0x03d5), top: B:99:0x0373, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x052a  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x054a A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x012b  */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16, types: [bof, z77] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r8v13, types: [bj5, vnf] */
    /* JADX WARN: Type inference failed for: r8v14, types: [java.lang.StringBuilder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Q(final z77 z77Var) {
        boolean z;
        long j;
        boolean z2;
        File file;
        final File O;
        String str;
        int[] iArr;
        final z77 z77Var2;
        PowerManager.WakeLock wakeLock;
        z77 z77Var3;
        ?? r6;
        z77 z77Var4;
        bs6 bs6Var;
        byte[] bArr;
        z77 z77Var5;
        z77 z77Var6;
        boolean z3;
        int i = ws7.g2;
        int i2 = ws7.i2;
        if (z77Var == null) {
            return false;
        }
        h();
        byte b = 1;
        if (!(this.m0 == null && this.I0 == null) && K(z77Var)) {
            if (this.k0 && ((this.m0 != null || this.I0 != null) && this.y0 != null && K(z77Var))) {
                try {
                    u0(this.y0);
                    ValueAnimator valueAnimator = this.H1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        this.H1.cancel();
                    }
                    if (z77.f5(z77Var.k) || z77Var.u4()) {
                        this.G1 = 1.0f;
                        l0();
                    } else {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.G1, 1.0f);
                        this.H1 = ofFloat;
                        ofFloat.addUpdateListener(this.I1);
                        this.H1.setDuration(300L);
                        this.H1.start();
                    }
                    bof bofVar = this.m0;
                    if (bofVar != null) {
                        bofVar.g0();
                    } else {
                        bof bofVar2 = this.I0;
                        if (bofVar2 != null) {
                            bofVar2.g0();
                        }
                    }
                    d(z77Var);
                    this.k0 = false;
                    ws7.f(this.y0.K1).k(i2, Integer.valueOf(this.y0.j1()));
                    try {
                        up.b(1);
                        if (!this.K1) {
                            up.B(true);
                        }
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                } catch (Exception e2) {
                    qe4.g(e2, true);
                }
            }
            if (!oia.k(true)) {
                v0(this.s);
            }
            return true;
        }
        if (!z77Var.b4() && z77Var.f3()) {
            gg7.w1(z77Var.K1).C3(z77Var);
        }
        boolean z4 = !this.F0;
        z77 z77Var7 = this.y0;
        if (z77Var7 != null) {
            if ((z77Var7.W3() && z77Var.d5()) || z77Var.u4() || z77Var.V4()) {
                z77 z77Var8 = this.y0;
                if (z77Var8 != null && z77Var8.W3() && !this.V0.isEmpty()) {
                    this.M1 = new gs6(this.y0);
                }
                z3 = true;
                if (!this.F0) {
                    this.y0.V5();
                    ws7.f(this.y0.K1).k(i, Integer.valueOf(this.y0.j1()), 0);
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
            le4.I(z77Var.K1);
            O = le4.O(z77Var.k);
        }
        boolean z5 = oia.v0 && !((!z77Var.W3() && !z77Var.u4() && (!z77Var.V4() || !z77Var.B())) || z77Var.g6() || nth.B(z77Var.D0()));
        if (O != file && !(z2 = O.exists()) && !z5) {
            le4.I(z77Var.K1).a0(z77Var.I0(), z77Var, 0, z77Var.g6() ? 2 : 0);
            this.E0 = true;
            this.k0 = false;
            this.H0 = null;
            this.y0 = z77Var;
            if (b()) {
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) MusicPlayerService.class));
                } catch (Throwable th) {
                    qe4.f(th);
                }
            } else {
                a.b.stopService(new Intent(a.b, (Class<?>) MusicPlayerService.class));
            }
            ws7.f(this.y0.K1).k(i2, Integer.valueOf(this.y0.j1()));
            return true;
        }
        boolean z6 = z2;
        this.E0 = false;
        boolean W3 = z77Var.W3();
        int i3 = z77Var.K1;
        if (W3) {
            f(i3);
        } else {
            g(i3);
        }
        ny nyVar = this.P0;
        if (nyVar != null) {
            this.Q0 = false;
            nyVar.setDrawingReady(false);
        }
        boolean V4 = z77Var.V4();
        boolean z7 = z;
        if (z77Var.u4() || V4) {
            File file2 = file;
            le4.I(z77Var.K1).f0(z77Var.I0(), true);
            this.J0 = false;
            boolean z8 = !V4 || (z77Var.k.peer_id.channel_id == j && z77Var.b0 <= 0.1f);
            if (!V4 || z77Var.P0() > 30.0d) {
                str = "other";
                iArr = null;
            } else {
                iArr = new int[]{1};
                str = "other";
            }
            if (!z7) {
                m();
            }
            bof bofVar3 = new bof();
            this.I0 = bofVar3;
            String str3 = str;
            bofVar3.r0(false);
            qr9 h = qr9.h(z77Var, O);
            if (h != null) {
                this.I0.A0(Collections.singletonList(h));
            }
            int i4 = this.q0 + 1;
            this.q0 = i4;
            final File file3 = O;
            z77Var2 = z77Var;
            this.I0.N = new zf0(this, i4, z77Var2, iArr, z8, h);
            this.T0 = false;
            if (this.L0 == null && gg7.w1(z77Var2.K1).x2(z77Var2.D0(), z77Var2.r1)) {
                TextureView textureView = this.K0;
                if (textureView != null) {
                    this.I0.z0(textureView);
                }
            } else {
                r0(null);
            }
            if (z6) {
                if (!z77Var2.z0 && file3 != file2) {
                    final byte b2 = 0;
                    pm.h3(new Runnable() { // from class: or6
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            File file4 = file3;
                            z77 z77Var9 = z77Var2;
                            switch (b3) {
                                case 0:
                                    ConcurrentHashMap concurrentHashMap = MediaController.N1;
                                    ws7.f(z77Var9.K1).k(ws7.a2, le4.t(null, z77Var9.I0()), file4);
                                    break;
                                default:
                                    ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                                    ws7.f(z77Var9.K1).k(ws7.a2, le4.t(null, z77Var9.I0()), file4);
                                    break;
                            }
                        }
                    });
                }
                this.I0.i0(Uri.fromFile(file3), str3);
            } else {
                try {
                    int H = le4.I(z77Var2.K1).H(z77Var2);
                    TLRPC.Document I0 = z77Var2.I0();
                    StringBuilder sb = new StringBuilder("?account=");
                    sb.append(z77Var2.K1);
                    sb.append("&id=");
                    sb.append(I0.id);
                    sb.append("&hash=");
                    sb.append(I0.access_hash);
                    sb.append("&dc=");
                    sb.append(I0.dc_id);
                    sb.append("&size=");
                    sb.append(I0.size);
                    sb.append("&mime=");
                    sb.append(URLEncoder.encode(I0.mime_type, "UTF-8"));
                    sb.append("&rid=");
                    sb.append(H);
                    sb.append("&name=");
                    sb.append(URLEncoder.encode(le4.D(I0), "UTF-8"));
                    sb.append("&reference=");
                    byte[] bArr2 = I0.file_reference;
                    if (bArr2 == null) {
                        bArr2 = new byte[0];
                    }
                    sb.append(Utilities.f(bArr2));
                    this.I0.i0(Uri.parse("tg://" + z77Var2.W0() + sb.toString()), str3);
                } catch (Exception e3) {
                    qe4.f(e3);
                }
            }
            boolean u4 = z77Var2.u4();
            bof bofVar4 = this.I0;
            if (u4) {
                bofVar4.w0(this.P ? 0 : 3);
                if (Math.abs(this.t0 - 1.0f) > 0.001f) {
                    this.I0.u0(Math.round(this.t0 * 10.0f) / 10.0f);
                }
                float f = z77Var2.c0;
                if (f >= 0.0f) {
                    this.x0 = f;
                    z77Var2.b0 = f;
                    z77Var2.c0 = -1.0f;
                }
            } else {
                bofVar4.w0(3);
            }
        } else {
            js9 js9Var = this.L0;
            if (js9Var != null) {
                this.L0 = null;
                js9Var.a();
            }
            try {
                bof bofVar5 = new bof();
                this.m0 = bofVar5;
                int i5 = this.q0 + 1;
                this.q0 = i5;
                bofVar5.N = new tr6(this, i5, z77Var, b);
                bofVar5.P = xz8.x;
                ?? bj5Var = new bj5((byte) 23);
                bofVar5.O = bj5Var;
                if (z6) {
                    if (!z77Var.z0 && O != file) {
                        final byte b3 = 1;
                        pm.h3(new Runnable() { // from class: or6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                File file4 = O;
                                z77 z77Var9 = z77Var;
                                switch (b32) {
                                    case 0:
                                        ConcurrentHashMap concurrentHashMap = MediaController.N1;
                                        ws7.f(z77Var9.K1).k(ws7.a2, le4.t(null, z77Var9.I0()), file4);
                                        break;
                                    default:
                                        ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                                        ws7.f(z77Var9.K1).k(ws7.a2, le4.t(null, z77Var9.I0()), file4);
                                        break;
                                }
                            }
                        });
                    }
                    this.m0.i0(Uri.fromFile(O), "other");
                    this.p0 = false;
                    z77Var3 = bj5Var;
                } else {
                    int H2 = le4.I(z77Var.K1).H(z77Var);
                    TLRPC.Document I02 = z77Var.I0();
                    ?? sb2 = new StringBuilder("?account=");
                    sb2.append(z77Var.K1);
                    sb2.append("&id=");
                    try {
                        sb2.append(I02.id);
                        sb2.append("&hash=");
                        sb2.append(I02.access_hash);
                        sb2.append("&dc=");
                        sb2.append(I02.dc_id);
                        sb2.append("&size=");
                        sb2.append(I02.size);
                        sb2.append("&mime=");
                        sb2.append(URLEncoder.encode(I02.mime_type, "UTF-8"));
                        sb2.append("&rid=");
                        sb2.append(H2);
                        sb2.append("&name=");
                        sb2.append(URLEncoder.encode(le4.D(I02), "UTF-8"));
                        sb2.append("&reference=");
                        byte[] bArr3 = I02.file_reference;
                        if (bArr3 == null) {
                            bArr3 = new byte[0];
                        }
                        sb2.append(Utilities.f(bArr3));
                        this.m0.i0(Uri.parse("tg://" + z77Var.W0() + sb2.toString()), "other");
                        this.p0 = true;
                        z77Var3 = sb2;
                    } catch (Exception e4) {
                        e = e4;
                        z77Var3 = z77Var;
                        qe4.f(e);
                        ws7 f2 = ws7.f(z77Var3.K1);
                        z77 z77Var9 = this.y0;
                        f2.k(i2, Integer.valueOf(z77Var9 == null ? z77Var9.j1() : 0));
                        if (this.m0 != null) {
                            return false;
                        }
                        bs6 bs6Var2 = this.A0;
                        if (bs6Var2 != null) {
                            bs6Var2.a();
                            r6 = 0;
                            this.A0 = null;
                        } else {
                            r6 = 0;
                        }
                        this.m0.l0();
                        this.m0 = r6;
                        ave.N1(this.y0);
                        this.k0 = false;
                        this.y0 = r6;
                        this.E0 = false;
                        return false;
                    }
                }
                try {
                    if (z77Var.d5()) {
                        String W0 = z77Var.W0();
                        if (W0 == null || z77Var.P0() < 300.0d) {
                            z77Var5 = z77Var;
                        } else {
                            float f3 = a.b.getSharedPreferences("media_saved_pos", 0).getFloat(W0, -1.0f);
                            if (f3 <= 0.0f || f3 >= 0.99f) {
                                z77Var6 = z77Var;
                            } else {
                                this.x0 = f3;
                                z77 z77Var10 = z77Var;
                                z77Var10.b0 = f3;
                                z77Var6 = z77Var10;
                            }
                            this.r0 = W0;
                            z77Var5 = z77Var6;
                        }
                        if (Math.abs(this.t0 - 1.0f) > 0.001f) {
                            this.m0.u0(Math.round(this.t0 * 10.0f) / 10.0f);
                        }
                        this.H0 = null;
                        z77Var4 = z77Var5;
                        if (!z7) {
                            m();
                            z77Var4 = z77Var5;
                        }
                    } else {
                        z77Var3 = z77Var;
                        try {
                            this.H0 = c20.a(O);
                        } catch (Exception e5) {
                            qe4.f(e5);
                        }
                        String W02 = z77Var3.W0();
                        z77Var4 = z77Var3;
                        if (!TextUtils.isEmpty(W02)) {
                            double P0 = z77Var3.P0();
                            z77Var4 = z77Var3;
                            if (P0 >= 600.0d) {
                                float f4 = a.b.getSharedPreferences("media_saved_pos", 0).getFloat(W02, -1.0f);
                                if (f4 > 0.0f && f4 < 0.999f) {
                                    this.x0 = f4;
                                    z77Var3.b0 = f4;
                                }
                                this.r0 = W02;
                                z77Var4 = z77Var3;
                                if (Math.abs(this.u0 - 1.0f) > 0.001f) {
                                    this.m0.u0(Math.round(this.u0 * 10.0f) / 10.0f);
                                    z77Var4 = z77Var3;
                                }
                            }
                        }
                    }
                    float f5 = z77Var4.c0;
                    if (f5 >= 0.0f) {
                        this.x0 = f5;
                        z77Var4.b0 = f5;
                        z77Var4.c0 = -1.0f;
                    }
                    if (!z77Var4.W3() || z77Var4.I0() == null || nth.B(z77Var4.D0())) {
                        bs6 bs6Var3 = this.A0;
                        if (bs6Var3 != null) {
                            bs6Var3.a();
                            this.A0 = null;
                        }
                    } else {
                        bs6 bs6Var4 = this.A0;
                        if (bs6Var4 != null) {
                            if (bs6Var4.a != z77Var4.K1) {
                                bs6Var4.a();
                            }
                            TLRPC.Document I03 = z77Var4.I0();
                            d1c d1cVar = new d1c((byte) 0);
                            d1cVar.id = I03.id;
                            d1cVar.access_hash = I03.access_hash;
                            bArr = I03.file_reference;
                            d1cVar.file_reference = bArr;
                            if (bArr == null) {
                                d1cVar.file_reference = new byte[0];
                            }
                            this.A0.f(d1cVar);
                        }
                        this.A0 = new bs6(z77Var4.K1);
                        TLRPC.Document I032 = z77Var4.I0();
                        d1c d1cVar2 = new d1c((byte) 0);
                        d1cVar2.id = I032.id;
                        d1cVar2.access_hash = I032.access_hash;
                        bArr = I032.file_reference;
                        d1cVar2.file_reference = bArr;
                        if (bArr == null) {
                        }
                        this.A0.f(d1cVar2);
                    }
                    e84 e84Var = this.m0.d;
                    if (e84Var != null && (bs6Var = this.A0) != null) {
                        e84Var.y(bs6Var.b(e84Var));
                    }
                    this.m0.w0(this.P ? 0 : 3);
                    this.m0.g0();
                    if (z77Var4.d5()) {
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
                    z77Var2 = z77Var4;
                } catch (Exception e6) {
                    e = e6;
                    qe4.f(e);
                    ws7 f22 = ws7.f(z77Var3.K1);
                    z77 z77Var92 = this.y0;
                    f22.k(i2, Integer.valueOf(z77Var92 == null ? z77Var92.j1() : 0));
                    if (this.m0 != null) {
                    }
                }
            } catch (Exception e7) {
                e = e7;
                z77Var3 = z77Var;
            }
        }
        d(z77Var);
        l0();
        this.k0 = false;
        this.y0 = z77Var2;
        if (!oia.k(true)) {
            v0(this.s);
        }
        if (!a.x && (wakeLock = this.d) != null && !wakeLock.isHeld() && !this.y0.d5()) {
            this.y0.u4();
        }
        u0(this.y0);
        ws7.f(z77Var2.K1).k(ws7.j2, z77Var2, z77Var7);
        bof bofVar6 = this.I0;
        if (bofVar6 != null) {
            try {
                if (this.y0.b0 != 0.0f) {
                    long U = bofVar6.U();
                    if (U == -9223372036854775807L) {
                        U = ((long) this.y0.P0()) * 1000;
                    }
                    z77 z77Var11 = this.y0;
                    int i6 = (int) (U * z77Var11.b0);
                    int i7 = z77Var11.d0;
                    if (i7 != 0) {
                        z77Var11.d0 = 0;
                        i6 = i7;
                    }
                    this.I0.o0(i6);
                }
            } catch (Exception e8) {
                z77 z77Var12 = this.y0;
                z77Var12.b0 = 0.0f;
                z77Var12.i0 = 0;
                ws7.f(z77Var2.K1).k(i, Integer.valueOf(this.y0.j1()), 0);
                qe4.f(e8);
            }
            this.I0.g0();
        } else {
            bof bofVar7 = this.m0;
            if (bofVar7 != null) {
                try {
                    if (this.y0.b0 != 0.0f) {
                        long U2 = bofVar7.U();
                        if (U2 == -9223372036854775807L) {
                            U2 = ((long) this.y0.P0()) * 1000;
                        }
                        long j2 = (int) (U2 * this.y0.b0);
                        this.m0.o0(j2);
                        if (!this.K1) {
                            up.z(j2);
                        }
                    }
                } catch (Exception e9) {
                    this.y0.V5();
                    ws7.f(z77Var2.K1).k(i, Integer.valueOf(this.y0.j1()), 0);
                    qe4.f(e9);
                }
            }
        }
        if (b()) {
            try {
                a.b.startService(new Intent(a.b, (Class<?>) MusicPlayerService.class));
            } catch (Throwable th2) {
                qe4.f(th2);
            }
        } else {
            a.b.stopService(new Intent(a.b, (Class<?>) MusicPlayerService.class));
        }
        try {
            up.b(1);
            if (!this.K1) {
                if (uh2.a0().c0()) {
                    uh2.a0().m0(v());
                }
                up.B(true);
            }
        } catch (Exception e10) {
            qe4.f(e10);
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
                z77 z77Var = (z77) arrayList.get(i);
                if (this.y0 != null && !K(z77Var)) {
                    this.y0.V5();
                }
                Q(z77Var);
            }
        }
    }

    public final void S(boolean z) {
        int i;
        ArrayList arrayList = oia.J0 ? this.X0 : this.V0;
        if (z && (((i = oia.O0) == 2 || (i == 1 && arrayList.size() == 1)) && !this.Z0)) {
            l(false, false, false, false);
            int i2 = this.Y0;
            if (i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            z77 z77Var = (z77) arrayList.get(this.Y0);
            z77Var.b0 = 0.0f;
            z77Var.i0 = 0;
            Q(z77Var);
            return;
        }
        if (!C0(this.U0 != null ? !oia.K0 : oia.K0 ? 1 : -1, arrayList) || !z || oia.O0 != 0 || this.Z0) {
            int i3 = this.Y0;
            if (i3 < 0 || i3 >= arrayList.size()) {
                return;
            }
            z77 z77Var2 = this.y0;
            if (z77Var2 != null) {
                z77Var2.V5();
            }
            this.F0 = true;
            Q((z77) arrayList.get(this.Y0));
            return;
        }
        if (this.m0 != null) {
            bs6 bs6Var = this.A0;
            if (bs6Var != null) {
                bs6Var.a();
                this.A0 = null;
            }
            try {
                this.m0.l0();
            } catch (Exception e) {
                qe4.g(e, true);
            }
            this.m0 = null;
            ave.N1(this.y0);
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
                qe4.g(e2, true);
            }
            pm.r(this.g1);
            le4.I(this.y0.K1).c0(this.y0.I0(), true, false);
        }
        y0();
        this.k0 = true;
        z77 z77Var3 = this.y0;
        z77Var3.b0 = 0.0f;
        z77Var3.i0 = 0;
        ws7.f(z77Var3.K1).k(ws7.g2, Integer.valueOf(this.y0.j1()), 0);
        ws7.f(this.y0.K1).k(ws7.i2, Integer.valueOf(this.y0.j1()));
    }

    public final void T() {
        int i;
        ArrayList arrayList = oia.J0 ? this.X0 : this.V0;
        if (arrayList.isEmpty() || (i = this.Y0) < 0 || i >= arrayList.size()) {
            return;
        }
        z77 z77Var = (z77) arrayList.get(this.Y0);
        if (z77Var.i0 > 10) {
            f0(z77Var, 0.0f);
            return;
        }
        C0(this.U0 != null ? !oia.K0 : oia.K0 ? -1 : 1, arrayList);
        if (this.Y0 < arrayList.size()) {
            this.F0 = true;
            Q((z77) arrayList.get(this.Y0));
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
        wu1 wu1Var = this.s;
        z77 z77Var = wu1Var.q4;
        int classGuid = wu1Var.getClassGuid();
        wu1 wu1Var2 = this.s;
        v8a h7 = wu1Var2 != null ? wu1Var2.h7() : null;
        wu1 wu1Var3 = this.s;
        long t7 = wu1Var3 != null ? wu1Var3.t7() : 0L;
        wu1 wu1Var4 = this.s;
        w0(currentAccount, a, null, z77Var, null, classGuid, false, h7, t7, wu1Var4 != null ? wu1Var4.D5 : null);
    }

    public final boolean V() {
        i40 i40Var = this.E1;
        if (i40Var != null) {
            File file = (File) i40Var.b;
            Set set = q80.a;
            String absolutePath = file.getAbsolutePath();
            if (absolutePath != null) {
                q80.a.remove(absolutePath);
            }
            file.delete();
            X();
            return true;
        }
        q40 q40Var = this.z1;
        if (q40Var == null || !q40Var.b()) {
            return false;
        }
        this.z1 = null;
        if (!q40Var.a()) {
            q40Var.b.q();
            q40Var.i = true;
        }
        X();
        return true;
    }

    public final void W(boolean z) {
        boolean z2 = this.Z;
        r10 r10Var = this.a;
        if (!z) {
            if (z2) {
                vu7.s0.abandonAudioFocus(r10Var);
                this.Z = false;
                return;
            }
            return;
        }
        if (!z2 && oia.z0 && vu7.s0.requestAudioFocus(r10Var, 3, 2) == 1) {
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
        z77 z77Var;
        gs6 gs6Var = this.M1;
        if (gs6Var != null) {
            z77 z77Var2 = gs6Var.a;
            this.M1 = null;
            ArrayList arrayList = oia.J0 ? this.X0 : this.V0;
            if (arrayList != null && (i = this.Y0) >= 0 && i < arrayList.size() && (z77Var = (z77) arrayList.get(this.Y0)) != null && z77.E0(z77Var.k) == z77.E0(z77Var2.k) && z77Var.j1() == z77Var2.j1()) {
                this.F0 = false;
                float f = gs6Var.b;
                z77Var.c0 = f;
                z77Var.b0 = f;
                z77Var.d0 = gs6Var.c;
                z77Var.i0 = gs6Var.d;
                Q(z77Var);
                P(z77Var, false);
                return true;
            }
        }
        return false;
    }

    public final void Z() {
        z77 z77Var;
        bof bofVar = this.m0;
        if (bofVar == null || (z77Var = this.y0) == null || this.k0) {
            return;
        }
        if (bofVar.d == null || bofVar.Q != 2) {
            bofVar.g0();
        } else {
            l(false, false, false, false);
            Q(z77Var);
        }
    }

    public final void a() {
        z77 z77Var;
        ArrayList arrayList = this.V0;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        ArrayList arrayList3 = this.X0;
        arrayList3.clear();
        int i = this.Y0;
        if (i < 0 || i >= arrayList.size()) {
            z77Var = null;
        } else {
            z77Var = (z77) arrayList.get(this.Y0);
            arrayList2.remove(this.Y0);
        }
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            int nextInt = Utilities.b.nextInt(arrayList2.size());
            arrayList3.add((z77) arrayList2.get(nextInt));
            arrayList2.remove(nextInt);
        }
        if (z77Var != null) {
            arrayList3.add(z77Var);
            this.Y0 = arrayList3.size() - 1;
        }
    }

    public final boolean b() {
        z77 z77Var = this.y0;
        if (z77Var != null) {
            return ((!z77Var.W3() && !z77.f5(this.y0.k) && !this.y0.u4()) || this.y0.g5() || this.y0.t4()) ? false : true;
        }
        return false;
    }

    public final void c(z77 z77Var) {
        if (z77Var == null || this.f0.isEmpty()) {
            return;
        }
        for (int i = 0; i < this.f0.size(); i++) {
            is6 is6Var = (is6) this.f0.get(i);
            z77 z77Var2 = is6Var.a;
            if (z77Var2.U(z77Var) && z77Var2.K1 == z77Var.K1) {
                if (i == 0) {
                    synchronized (this.b) {
                        is6Var.b.W = true;
                    }
                    return;
                } else {
                    this.d0.remove((is6) this.f0.remove(i));
                    e(true);
                    return;
                }
            }
        }
    }

    public final void d(z77 z77Var) {
        int requestAudioFocus;
        byte b = (z77.f5(z77Var.k) || z77Var.u4()) ? this.P ? (byte) 3 : (byte) 2 : (byte) 1;
        if (this.Y != b) {
            this.Y = b;
            if (b == 3) {
                requestAudioFocus = vu7.s0.requestAudioFocus(this, 0, 1);
            } else {
                requestAudioFocus = vu7.s0.requestAudioFocus(this, 3, (b != 2 || oia.A0) ? 1 : 3);
            }
            if (requestAudioFocus == 1) {
                this.b0 = (byte) 2;
            }
        }
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bg7 bg7Var;
        z77 z77Var;
        ArrayList arrayList;
        int indexOf;
        int i3 = 0;
        if (i == ws7.a2 || i == ws7.T1) {
            String str = (String) objArr[0];
            z77 z77Var2 = this.y0;
            if (z77Var2 != null && z77Var2.K1 == i2 && le4.t(null, z77Var2.I0()).equals(str)) {
                if (this.E0) {
                    this.F0 = true;
                    Q(this.y0);
                    return;
                } else {
                    if (this.H0 == null) {
                        try {
                            le4.I(zhf.w0);
                            this.H0 = c20.a(le4.P(this.y0.k, false, true));
                            return;
                        } catch (Exception e) {
                            qe4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
            }
            return;
        }
        if (i == ws7.v) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            long longValue = ((Long) objArr[1]).longValue();
            ArrayList arrayList2 = (ArrayList) objArr[0];
            z77 z77Var3 = this.y0;
            if (z77Var3 != null && longValue == z77Var3.k.peer_id.channel_id && arrayList2.contains(Integer.valueOf(z77Var3.j1()))) {
                l(true, true, false, false);
            }
            ArrayList arrayList3 = this.i0;
            if (arrayList3 == null || arrayList3.isEmpty() || longValue != ((z77) this.i0.get(0)).k.peer_id.channel_id) {
                return;
            }
            while (i3 < arrayList2.size()) {
                Integer num = (Integer) arrayList2.get(i3);
                z77 z77Var4 = (z77) this.j0.get(num.intValue());
                this.j0.remove(num.intValue());
                if (z77Var4 != null) {
                    this.i0.remove(z77Var4);
                }
                i3++;
            }
            return;
        }
        if (i == ws7.g0) {
            long longValue2 = ((Long) objArr[0]).longValue();
            z77 z77Var5 = this.y0;
            if (z77Var5 == null || z77.E0(z77Var5.k) != longValue2) {
                return;
            }
            l(false, true, false, false);
            return;
        }
        int i4 = ws7.M0;
        int[] iArr = this.f1;
        HashMap hashMap = this.W0;
        ArrayList arrayList4 = this.V0;
        if (i == i4) {
            long longValue3 = ((Long) objArr[0]).longValue();
            long longValue4 = ((Long) objArr[3]).longValue();
            z77 z77Var6 = this.y0;
            if (z77Var6 != null && z77Var6.W3() && z77.E0(this.y0.k) == longValue3 && this.e1 == longValue4 && !this.y0.r1) {
                ArrayList arrayList5 = (ArrayList) objArr[1];
                ArrayList arrayList6 = (ArrayList) objArr[2];
                arrayList4.addAll(0, arrayList5);
                arrayList4.addAll(arrayList6);
                int size = arrayList4.size();
                for (int i5 = 0; i5 < size; i5++) {
                    z77 z77Var7 = (z77) arrayList4.get(i5);
                    hashMap.put(Integer.valueOf(z77Var7.j1()), z77Var7);
                    iArr[0] = Math.min(iArr[0], z77Var7.j1());
                }
                s0();
                if (oia.J0) {
                    a();
                } else {
                    z77 z77Var8 = this.y0;
                    if (z77Var8 != null && (indexOf = arrayList4.indexOf(z77Var8)) >= 0) {
                        this.Y0 = indexOf;
                    }
                }
                this.d1 = ConnectionsManager.generateClassGuid();
                return;
            }
            return;
        }
        int i6 = ws7.X;
        int i7 = ws7.N0;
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
                z77 z77Var9 = (z77) arrayList7.get(i9);
                if (!z77Var9.g5() && !hashMap.containsKey(Integer.valueOf(z77Var9.j1()))) {
                    i8++;
                    arrayList4.add(0, z77Var9);
                    hashMap.put(Integer.valueOf(z77Var9.j1()), z77Var9);
                    iArr[c] = Math.min(iArr[c], z77Var9.j1());
                }
            }
            s0();
            int indexOf2 = arrayList4.indexOf(this.y0);
            if (indexOf2 >= 0) {
                this.Y0 = indexOf2;
            }
            this.b1 = false;
            if (oia.J0) {
                a();
            }
            if (i8 != 0) {
                ws7.f(this.y0.K1).k(i7, Integer.valueOf(i8));
                return;
            }
            return;
        }
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue() || (arrayList = this.i0) == null || arrayList.isEmpty() || ((Long) objArr[0]).longValue() != z77.E0(((z77) this.i0.get(0)).k)) {
                return;
            }
            ArrayList arrayList8 = (ArrayList) objArr[1];
            while (i3 < arrayList8.size()) {
                z77 z77Var10 = (z77) arrayList8.get(i3);
                if ((z77.f5(z77Var10.k) || z77Var10.u4()) && !z77Var10.g5() && !z77Var10.t4() && (!this.h0 || (z77Var10.k.media_unread && !z77Var10.b4()))) {
                    this.i0.add(z77Var10);
                    this.j0.put(z77Var10.j1(), z77Var10);
                }
                i3++;
            }
            return;
        }
        if (i == ws7.Q4) {
            bof bofVar = (bof) objArr[0];
            if (this.I0 == bofVar || this.m0 == bofVar) {
                return;
            }
            z77 z77Var11 = this.y0;
            if (z77Var11 != null && H(z77Var11) && !G() && (z77Var11.W3() || z77.f5(z77Var11.k))) {
                this.l0 = true;
            }
            P(z77Var11, true);
            return;
        }
        if (i == ws7.a4 && (bg7Var = this.U0) != null && objArr[0] == bg7Var) {
            int size2 = bg7Var.c.size() - arrayList4.size();
            arrayList4.clear();
            arrayList4.addAll(this.U0.c);
            s0();
            if (oia.J0) {
                a();
            } else {
                z77 z77Var12 = this.y0;
                if (z77Var12 != null) {
                    int indexOf3 = arrayList4.indexOf(z77Var12);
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
                            Q((z77) arrayList4.get(0));
                        }
                    }
                }
            }
            if (size2 == 0 || (z77Var = this.y0) == null) {
                return;
            }
            ws7.f(z77Var.K1).k(i7, Integer.valueOf(size2));
        }
    }

    public final void e(boolean z) {
        is6 is6Var;
        if (this.d0.isEmpty()) {
            is6Var = null;
            this.e0 = null;
        } else {
            is6Var = (is6) this.d0.get(0);
            this.e0 = is6Var;
        }
        if (is6Var != null || z) {
            if (VideoEncodingService.e == null) {
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) VideoEncodingService.class));
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            }
            if (z) {
                is6 is6Var2 = x().e0;
                VideoEncodingService videoEncodingService = VideoEncodingService.e;
                if (videoEncodingService.b != is6Var2) {
                    if (is6Var2 != null) {
                        videoEncodingService.a(is6Var2);
                    } else {
                        videoEncodingService.stopSelf();
                    }
                }
            }
        }
    }

    public final boolean e0(z77 z77Var, boolean z, boolean z2, boolean z3) {
        bmf bmfVar = z77Var != null ? z77Var.r0 : null;
        if (z77Var != null && bmfVar != null) {
            ArrayList arrayList = this.f0;
            if (z) {
                if (arrayList.isEmpty()) {
                    new File(z77Var.k.attachPath).delete();
                }
            }
            is6 is6Var = new is6();
            is6Var.a = z77Var;
            is6Var.c = z77Var.K1;
            is6Var.b = bmfVar;
            is6Var.d = z3;
            arrayList.add(is6Var);
            if (z2) {
                this.d0.add(is6Var);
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
        File P;
        ls3 q = ls3.q(i);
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
        ArrayList arrayList = oia.J0 ? this.X0 : this.V0;
        if (arrayList == null || arrayList.size() < 2) {
            return;
        }
        boolean z = this.U0 != null ? !oia.K0 : oia.K0;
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
        z77 z77Var = (z77) arrayList.get(i2);
        File file = null;
        if (!TextUtils.isEmpty(z77Var.k.attachPath)) {
            File file2 = new File(z77Var.k.attachPath);
            if (file2.exists()) {
                file = file2;
            }
        }
        if (file != null) {
            P = file;
        } else {
            le4.I(i);
            P = le4.P(z77Var.k, false, true);
        }
        P.exists();
        if (P == file || P.exists() || !z77Var.W3()) {
            return;
        }
        le4.I(i).a0(z77Var.I0(), z77Var, 0, z77.h6(z77Var.k) ? 2 : 0);
    }

    public final void f0(z77 z77Var, float f) {
        z77 z77Var2 = this.y0;
        if ((this.m0 == null && this.I0 == null) || z77Var == null || z77Var2 == null || !K(z77Var)) {
            return;
        }
        try {
            bof bofVar = this.m0;
            if (bofVar != null) {
                long U = bofVar.U();
                if (U == -9223372036854775807L) {
                    this.x0 = f;
                } else {
                    z77Var2.b0 = f;
                    long j = (int) (U * f);
                    this.m0.p0(j, false);
                    z77Var2.e0 = j;
                    if (!this.K1) {
                        up.z(j);
                    }
                }
            } else {
                bof bofVar2 = this.I0;
                if (bofVar2 != null) {
                    bofVar2.o0((long) (bofVar2.U() * f));
                    if (!this.K1) {
                        up.z((long) (this.I0.U() * f));
                    }
                }
            }
            ws7.f(z77Var.K1).k(ws7.k2, Integer.valueOf(z77Var2.j1()), Float.valueOf(f));
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void g(int i) {
        File P;
        ArrayList arrayList = this.i0;
        if (arrayList != null) {
            if (arrayList.size() >= 2) {
                z77 z77Var = (z77) this.i0.get(1);
                String str = z77Var.k.attachPath;
                File file = null;
                if (str != null && str.length() > 0) {
                    File file2 = new File(z77Var.k.attachPath);
                    if (file2.exists()) {
                        file = file2;
                    }
                }
                if (file != null) {
                    P = file;
                } else {
                    le4.I(i);
                    P = le4.P(z77Var.k, false, true);
                }
                P.exists();
                if (P == file || P.exists()) {
                    return;
                }
                le4.I(i).a0(z77Var.I0(), z77Var, 0, z77.h6(z77Var.k) ? 2 : 0);
            }
        }
    }

    public final void g0(z77 z77Var, long j) {
        long j2;
        z77 z77Var2 = this.y0;
        if ((this.m0 == null && this.I0 == null) || z77Var == null) {
            return;
        }
        int i = z77Var.K1;
        if (z77Var2 == null || !K(z77Var)) {
            return;
        }
        try {
            bof bofVar = this.m0;
            if (bofVar != null) {
                j2 = bofVar.U();
                if (j2 != -9223372036854775807L) {
                    z77Var2.b0 = Utilities.l(j / j2);
                }
                this.m0.p0(j, false);
                z77Var2.e0 = j;
                z77Var2.i0 = (int) (j / 1000);
                if (!this.K1) {
                    up.z(j);
                }
            } else {
                bof bofVar2 = this.I0;
                if (bofVar2 != null) {
                    j2 = bofVar2.U();
                    this.I0.o0(j);
                    if (!this.K1) {
                        up.z(j);
                    }
                } else {
                    j2 = 1;
                }
            }
            if (j2 != 0) {
                ws7.f(i).k(ws7.k2, Integer.valueOf(z77Var2.j1()), Float.valueOf(Utilities.l(j / j2)));
                if (this.k0) {
                    ws7.f(i).k(ws7.g2, Integer.valueOf(z77Var2.j1()), Float.valueOf(z77Var2.b0));
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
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
            pm.r(this.A1);
            this.A1 = null;
        }
        boolean a = (z || this.z1 == null) ? false : this.z1.a();
        if (!a && this.z1 != null) {
            q40 q40Var = this.z1;
            q40Var.h = false;
            q40Var.b.b();
        }
        if (a && (file = this.k1) != null) {
            Set set = q80.a;
            String absolutePath = file.getAbsolutePath();
            if (absolutePath != null) {
                q80.a.remove(absolutePath);
            }
        }
        s(!z);
    }

    public final void i0(boolean z) {
        if (this.P0 == null || this.I0 == null) {
            return;
        }
        js9 js9Var = this.L0;
        if (!z) {
            if (js9Var == null) {
                r0(u());
            }
            if (this.L0 == null || this.P0.getParent() == null) {
                return;
            }
            E();
            this.R0.removeView(this.P0);
            return;
        }
        Bitmap d = js9Var != null ? js9Var.a.d() : null;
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
                this.P0.addView(this.M0, g2i.c(-1.0f, -1));
            }
            js9 js9Var2 = this.L0;
            if (js9Var2 != null) {
                this.L0 = null;
                js9Var2.a();
            }
        }
    }

    public final void j() {
        l(true, true, false, false);
        this.H0 = null;
        this.F0 = false;
        for (int i = 0; i < 4; i++) {
            ls3 q = ls3.q(i);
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
        boolean z = oia.J0;
        if (i == 2) {
            oia.J0 = true;
            oia.K0 = false;
        } else if (i == 1) {
            oia.K0 = true;
            oia.J0 = false;
        } else {
            oia.K0 = false;
            oia.J0 = false;
        }
        MediaController x = x();
        z77 z77Var = x.y0;
        if (z77Var != null && z77Var.W3()) {
            x.f(x.y0.K1);
        }
        SharedPreferences.Editor edit = gg7.g1().edit();
        edit.putBoolean("shuffleMusic", oia.J0);
        edit.putBoolean("playOrderReversed", oia.K0);
        edit.apply();
        boolean z2 = oia.J0;
        if (z != z2) {
            if (z2) {
                a();
                return;
            }
            z77 z77Var2 = this.y0;
            if (z77Var2 != null) {
                int indexOf = this.V0.indexOf(z77Var2);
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
                z77 z77Var = this.y0;
                pm.i3(new pu(this, z77Var, z77Var.b0, (byte) 2), 50L);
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
        bof bofVar = this.m0;
        if (bofVar != null) {
            bofVar.u0(Math.round(f * 10.0f) / 10.0f);
        } else {
            bof bofVar2 = this.I0;
            if (bofVar2 != null) {
                bofVar2.u0(Math.round(f * 10.0f) / 10.0f);
            }
        }
        SharedPreferences.Editor putFloat = gg7.g1().edit().putFloat(z ? "musicPlaybackSpeed" : "playbackSpeed", f);
        if (z) {
            f2 = this.w0;
            str = "fastMusicPlaybackSpeed";
        } else {
            f2 = this.v0;
            str = "fastPlaybackSpeed";
        }
        putFloat.putFloat(str, f2).commit();
        ws7.e().k(ws7.S4, new Object[0]);
        if (this.K1) {
            return;
        }
        up.D(f);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0255  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        js9 js9Var;
        z77 z77Var;
        int i = ws7.l2;
        if (z2 && Y()) {
            return;
        }
        boolean z6 = false;
        if (this.m0 != null) {
            bs6 bs6Var = this.A0;
            if (bs6Var != null) {
                bs6Var.a();
                this.A0 = null;
            }
            ValueAnimator valueAnimator = this.H1;
            if (valueAnimator != null) {
                valueAnimator.removeAllUpdateListeners();
                this.H1.cancel();
            }
            if (up.x() || !this.m0.c0() || (z77Var = this.y0) == null || z77.f5(z77Var.k)) {
                try {
                    this.m0.l0();
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            } else {
                bof bofVar = this.m0;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.G1, 0.0f);
                ofFloat.addUpdateListener(new tl(this, bofVar, (byte) 20));
                ofFloat.addListener(new qg4((Object) bofVar, (byte) 27));
                ofFloat.setDuration(300L);
                ofFloat.start();
            }
            this.m0 = null;
            ave.N1(this.y0);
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
                z77 z77Var2 = this.y0;
                this.z0 = z77Var2;
                ws7.f(z77Var2.K1).k(i, this.y0, Boolean.TRUE);
            } else {
                long S = this.I0.S();
                z77 z77Var3 = this.y0;
                if (z77Var3 != null && z77.Z4(z77Var3.k) && S > 0) {
                    z77 z77Var4 = this.y0;
                    z77Var4.d0 = (int) S;
                    ws7.f(z77Var4.K1).k(i, this.y0, Boolean.FALSE);
                }
                this.I0.l0();
                this.I0 = null;
            }
            try {
                this.N0.getWindow().clearFlags(128);
            } catch (Exception e2) {
                qe4.g(e2, true);
            }
            if (this.y0 != null && !z4) {
                pm.r(this.g1);
                le4.I(this.y0.K1).c0(this.y0.I0(), true, false);
            }
        }
        y0();
        this.k0 = false;
        z77 z77Var5 = this.y0;
        if (z77Var5 != null) {
            if (this.E0) {
                le4.I(z77Var5.K1).g(this.y0.I0());
            }
            z77 z77Var6 = this.y0;
            if (z) {
                z77Var6.V5();
                ws7.f(z77Var6.K1).k(ws7.g2, Integer.valueOf(this.y0.j1()), 0);
            }
            this.y0 = null;
            this.E0 = false;
            if (z) {
                vu7.s0.abandonAudioFocus(this);
                this.Y = (byte) 0;
                ArrayList arrayList = this.i0;
                int i2 = -1;
                if (arrayList != null) {
                    if (!z3 || (i2 = arrayList.indexOf(z77Var6)) < 0) {
                        this.i0 = null;
                        this.j0 = null;
                    } else {
                        this.i0.remove(i2);
                        this.j0.remove(z77Var6.j1());
                        if (this.i0.isEmpty()) {
                            this.i0 = null;
                            this.j0 = null;
                        }
                    }
                }
                ArrayList arrayList2 = this.i0;
                if (arrayList2 == null || i2 >= arrayList2.size()) {
                    if ((z77.f5(z77Var6.k) || z77Var6.u4()) && z77Var6.j1() != 0 && this.P && this.s != null && this.R && oia.k(true)) {
                        this.r = true;
                        int currentAccount = this.s.getCurrentAccount();
                        long a = this.s.a();
                        wu1 wu1Var = this.s;
                        z77 z77Var7 = wu1Var.q4;
                        int classGuid = wu1Var.getClassGuid();
                        wu1 wu1Var2 = this.s;
                        v8a h7 = wu1Var2 != null ? wu1Var2.h7() : null;
                        wu1 wu1Var3 = this.s;
                        long t7 = wu1Var3 != null ? wu1Var3.t7() : 0L;
                        wu1 wu1Var4 = this.s;
                        w0(currentAccount, a, null, z77Var7, null, classGuid, false, h7, t7, wu1Var4 != null ? wu1Var4.D5 : null);
                        this.S = true;
                    }
                    z5 = false;
                    ws7.f(z77Var6.K1).k(ws7.h2, Integer.valueOf(z77Var6.j1()), Boolean.valueOf(z2));
                    js9 js9Var2 = this.L0;
                    if (js9Var2 != null) {
                        this.L0 = null;
                        js9Var2.a.b();
                    }
                } else {
                    z77 z77Var8 = (z77) this.i0.get(i2);
                    Q(z77Var8);
                    if (!z77Var8.u4() && (js9Var = this.L0) != null) {
                        this.L0 = null;
                        js9Var.a.b();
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
        if (!z6 && z3 && !oia.k(true)) {
            wu1 wu1Var5 = this.s;
            z0(wu1Var5, z5, z5);
            this.s = wu1Var5;
        }
        if (!z2 || up.g() == null) {
            return;
        }
        try {
            ke1 c = ke1.c(up.g());
            if (c != null) {
                c.b().b(true);
            }
        } catch (Exception e3) {
            qe4.g(e3, true);
        }
    }

    public final void l0() {
        try {
            float f = this.b0 != 1 ? 1.0f : 0.2f;
            bof bofVar = this.m0;
            if (bofVar != null) {
                bofVar.B0(up.x() ? 0.0f : f * this.G1);
                return;
            }
            bof bofVar2 = this.I0;
            if (bofVar2 != null) {
                if (up.x()) {
                    f = 0.0f;
                }
                bofVar2.B0(f);
            }
        } catch (Exception e) {
            qe4.g(e, true);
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

    public final boolean m0(ArrayList arrayList, z77 z77Var, long j, boolean z, es6 es6Var, long j2) {
        HashMap hashMap;
        z77 z77Var2 = this.y0;
        ArrayList arrayList2 = this.V0;
        if (z77Var2 == z77Var) {
            int indexOf = arrayList2.indexOf(z77Var);
            if (indexOf >= 0) {
                this.Y0 = indexOf;
            }
            return Q(z77Var);
        }
        this.Z0 = !z;
        this.c1 = j;
        this.F0 = !arrayList2.isEmpty();
        m();
        this.G0 = es6Var;
        this.e1 = j2;
        boolean z2 = false;
        if (!arrayList.isEmpty() && nth.B(z77.E0(((z77) arrayList.get(0)).k))) {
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
            z77 z77Var3 = (z77) arrayList.get(size);
            if (z77Var3.W3()) {
                int j1 = z77Var3.j1();
                if (j1 > 0 || z2) {
                    i = Math.min(i, j1);
                    i2 = Math.max(i2, j1);
                }
                arrayList2.add(z77Var3);
                hashMap.put(Integer.valueOf(j1), z77Var3);
            }
            size--;
        }
        s0();
        int indexOf2 = arrayList2.indexOf(z77Var);
        this.Y0 = indexOf2;
        if (indexOf2 == -1) {
            m();
            this.Y0 = arrayList2.size();
            arrayList2.add(z77Var);
            hashMap.put(Integer.valueOf(z77Var.j1()), z77Var);
        }
        if (z77Var.W3() && !z77Var.r1) {
            if (oia.J0) {
                a();
            }
            if (z) {
                if (this.G0 == null) {
                    final cw6 e0 = cw6.e0(z77Var.K1);
                    final long E0 = z77.E0(z77Var.k);
                    final long j3 = this.e1;
                    final long j4 = i;
                    final long j5 = i2;
                    e0.getMessagesStorage().a.b(new Runnable() { // from class: kv6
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
                            kv6 kv6Var = this;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = new ArrayList();
                            int i3 = 0;
                            while (true) {
                                cw6 cw6Var = cw6.this;
                                long j6 = j3;
                                long j7 = E0;
                                if (i3 >= 2) {
                                    break;
                                }
                                ArrayList arrayList6 = i3 == 0 ? arrayList4 : arrayList5;
                                long j8 = j4;
                                long j9 = j5;
                                int i4 = i3;
                                if (j6 != 0) {
                                    try {
                                        SQLiteDatabase sQLiteDatabase = cw6Var.getMessagesStorage().b;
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
                                        qe4.g(e, true);
                                        pm.h3(new ky4(cw6Var, j7, arrayList3, arrayList5, j6));
                                    }
                                } else {
                                    arrayList3 = arrayList4;
                                    if (i4 == 0) {
                                        if (nth.B(j7)) {
                                            SQLiteDatabase sQLiteDatabase2 = cw6Var.getMessagesStorage().b;
                                            Locale locale2 = Locale.US;
                                            sQLiteCursor2 = sQLiteDatabase2.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j7 + " AND +mid > " + j8 + " AND type = 4 ORDER BY date DESC, mid DESC LIMIT 1000", new Object[0]);
                                        } else {
                                            SQLiteDatabase sQLiteDatabase3 = cw6Var.getMessagesStorage().b;
                                            Locale locale3 = Locale.US;
                                            sQLiteCursor2 = sQLiteDatabase3.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j7 + " AND +mid < " + j8 + " AND type = 4 ORDER BY date DESC, mid DESC LIMIT 1000", new Object[0]);
                                        }
                                    } else if (nth.B(j7)) {
                                        SQLiteDatabase sQLiteDatabase4 = cw6Var.getMessagesStorage().b;
                                        Locale locale4 = Locale.US;
                                        r1 = 0;
                                        sQLiteCursor = sQLiteDatabase4.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j7 + " AND +mid < " + j9 + " AND type = 4 ORDER BY date DESC, mid DESC LIMIT 1000", new Object[0]);
                                        while (sQLiteCursor.next()) {
                                            try {
                                                NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(r1);
                                                if (byteBufferValue != 0) {
                                                    fac TLdeserialize = fac.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r1), r1);
                                                    kvd.b(TLdeserialize, byteBufferValue, cw6Var.getUserConfig().n);
                                                    byteBufferValue.reuse();
                                                    if (z77.Y3(TLdeserialize)) {
                                                        TLdeserialize.id = sQLiteCursor.intValue(1);
                                                        TLdeserialize.dialog_id = j7;
                                                        z3 = false;
                                                        arrayList6.add(0, new z77(cw6Var.currentAccount, TLdeserialize, false, true));
                                                    } else {
                                                        z3 = false;
                                                    }
                                                } else {
                                                    z3 = r1;
                                                }
                                                r1 = z3;
                                            } catch (Exception e2) {
                                                e = e2;
                                                qe4.g(e, true);
                                                pm.h3(new ky4(cw6Var, j7, arrayList3, arrayList5, j6));
                                            }
                                        }
                                        sQLiteCursor.dispose();
                                        i3 = i4 + 1;
                                        kv6Var = this;
                                        arrayList4 = arrayList3;
                                    } else {
                                        SQLiteDatabase sQLiteDatabase5 = cw6Var.getMessagesStorage().b;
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
                                kv6Var = this;
                                arrayList4 = arrayList3;
                                pm.h3(new ky4(cw6Var, j7, arrayList3, arrayList5, j6));
                            }
                            arrayList3 = arrayList4;
                            pm.h3(new ky4(cw6Var, j7, arrayList3, arrayList5, j6));
                        }
                    });
                } else {
                    this.d1 = ConnectionsManager.generateClassGuid();
                }
            }
        }
        return Q(z77Var);
    }

    public final void n(i40 i40Var) {
        TLRPC.TL_document tL_document;
        File file = (File) i40Var.b;
        this.k1 = file;
        long j = i40Var.a;
        this.l1 = j;
        byte[] bArr = (byte[]) i40Var.c;
        String str = null;
        E0(file, j, bArr == null ? null : (byte[]) bArr.clone());
        if (this.v1 == 3) {
            this.E1 = i40Var;
            if (this.z1 != null) {
                q40 q40Var = this.z1;
                q40Var.b.q();
                q40Var.i = true;
                this.z1 = null;
            }
            W(false);
            h0(false);
            return;
        }
        cw6.e0(this.j1).F1(this.m1, this.n1, null);
        if (this.v1 == 1) {
            fba g = fba.g(this.h1, null, file.getAbsolutePath(), this.m1, this.q1, this.r1, null, null, null, null, this.w1, this.x1, 0, this.y1 ? Integer.MAX_VALUE : 0, null, null, false);
            g.T = this.o1;
            g.V = this.p1;
            g.H = this.s1;
            g.K = this.t1;
            g.S = 0L;
            gk4 gk4Var = this.L1;
            this.L1 = null;
            int i = this.j1;
            if (gk4Var == null) {
                hba.B(i).q0(g);
            } else {
                t85 t85Var = new t85((Object) gk4Var, (Object) g, i, (byte) 7);
                if (gk4Var.b) {
                    t85Var.run();
                } else {
                    gk4Var.d = t85Var;
                    pm.i3(new zv5(gk4Var, (byte) 28), 3000L);
                }
            }
        } else {
            this.L1 = null;
        }
        ws7 f = ws7.f(this.j1);
        int i2 = ws7.t2;
        Integer valueOf = Integer.valueOf(this.i1);
        if (this.v1 == 2) {
            TLRPC.TL_document tL_document2 = this.h1;
            str = file.getAbsolutePath();
            tL_document = tL_document2;
        } else {
            tL_document = null;
        }
        f.k(i2, valueOf, tL_document, str);
        s(true);
    }

    public final void n0(boolean z) {
        do4 do4Var;
        js9 js9Var = this.L0;
        if (js9Var == null || (do4Var = js9Var.a.e) == null || do4Var.Q == z || do4Var.k == null) {
            return;
        }
        do4Var.Q = z;
        if (z) {
            do4Var.d();
        }
        AnimatorSet animatorSet = do4Var.R;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        do4Var.R = animatorSet2;
        animatorSet2.setDuration(150L);
        do4Var.R.setInterpolator(t43.f);
        do4Var.R.playTogether(ObjectAnimator.ofFloat(do4Var.k, (Property<co4, Float>) View.ALPHA, z ? 0.0f : 1.0f), ObjectAnimator.ofFloat(do4Var.k, (Property<co4, Float>) View.SCALE_X, z ? 0.8f : 1.0f), ObjectAnimator.ofFloat(do4Var.k, (Property<co4, Float>) View.SCALE_Y, z ? 0.8f : 1.0f));
        do4Var.R.start();
    }

    public final void o0(TextureView textureView, ny nyVar, FrameLayout frameLayout, boolean z) {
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
            this.Q0 = nyVar != null && nyVar.d;
            this.K0 = textureView;
            if (this.L0 == null) {
                this.I0.z0(textureView);
            }
            this.P0 = nyVar;
            this.R0 = frameLayout;
            if (!this.T0 || nyVar == null) {
                return;
            }
            nyVar.a(this.S0, 0);
        }
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        pm.h3(new w03((Object) this, i, (byte) 22));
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
        z77 z77Var;
        if (this.T && VoIPService.getSharedInstance() == null) {
            if (sensorEvent.sensor.getType() == 8) {
                if (n21.a) {
                    qe4.b("proximity changed to " + sensorEvent.values[0] + " max value = " + sensorEvent.sensor.getMaximumRange());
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
                                boolean z5 = n21.a;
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
            boolean z6 = (this.B0 || this.y0 != null || !oia.k(z) || !a.w || this.Q || !this.R || this.s == null || this.a0) ? false : z;
            boolean z7 = (oia.k(false) && (z77Var = this.y0) != null && (z77.f5(z77Var.k) || this.y0.u4())) ? z : false;
            boolean z8 = this.M;
            boolean z9 = (this.I == 6 || this.w || System.currentTimeMillis() - this.x < 60) ? z : false;
            boolean z10 = (this.P || this.r) ? z : false;
            boolean z11 = ((z9 || z10) && !t() && !VoIPService.isAnyKindOfCallActive() && (z6 || z7) && !PhotoViewer.q0().W0()) ? z : false;
            PowerManager.WakeLock wakeLock = this.d;
            if (wakeLock != null) {
                if (wakeLock.isHeld()) {
                    if (!z11) {
                        if (n21.a) {
                            qe4.b("wake lock releasing (proximityDetected=" + z8 + ", accelerometerDetected=" + z9 + ", alreadyPlaying=" + z10 + ")");
                        }
                        this.d.release();
                    }
                } else if (z11) {
                    if (n21.a) {
                        qe4.b("wake lock acquiring (proximityDetected=" + z8 + ", accelerometerDetected=" + z9 + ", alreadyPlaying=" + z10 + ")");
                    }
                    this.d.acquire();
                }
            }
            if (this.M) {
                if (z11) {
                    if (z6 && this.A1 == null) {
                        if (!this.r) {
                            if (n21.a) {
                                qe4.b("start record");
                            }
                            this.P = z;
                            if (!D()) {
                                wu1 wu1Var = this.s;
                                ArrayList arrayList2 = wu1Var.R6;
                                xr1 xr1Var = wu1Var.e0;
                                if (xr1Var == null || !xr1Var.d1()) {
                                    int size = arrayList2.size() - 1;
                                    while (true) {
                                        if (size >= 0) {
                                            z77 z77Var2 = (z77) arrayList2.get(size);
                                            if ((z77.f5(z77Var2.k) || z77Var2.u4()) && z77Var2.k.media_unread && !z77Var2.b4()) {
                                                MediaController x = x();
                                                if (x().Q(z77Var2)) {
                                                    z3 = true;
                                                    arrayList = wu1Var.p6(z77Var2, true);
                                                } else {
                                                    z3 = true;
                                                    arrayList = null;
                                                }
                                                x.q0(arrayList, z3);
                                            } else {
                                                size--;
                                            }
                                        } else if (wu1Var.getParentActivity() != null && wu1Var.getParentActivity().checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                            wu1Var.getParentActivity().requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 3);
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
                        if (n21.a) {
                            qe4.b("start listen");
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
                        if (n21.a) {
                            qe4.b("start listen by proximity only");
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
                    if (n21.a) {
                        qe4.b("stop record");
                    }
                    U(false);
                    this.r = false;
                    this.S = false;
                } else if (this.P) {
                    if (n21.a) {
                        qe4.b("stop listen");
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
        AudioManager audioManager = vu7.s0;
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
                z77 z77Var = (z77) this.i0.get(i);
                this.j0.put(z77Var.j1(), z77Var);
            }
        }
    }

    public final void r0(Bitmap bitmap) {
        if (this.I0 != null) {
            js9 js9Var = this.L0;
            if (js9Var != null) {
                js9Var.a.e();
            } else {
                if (this.N0 == null) {
                    return;
                }
                js9 js9Var2 = new js9();
                vj8 vj8Var = js9Var2.a;
                this.L0 = js9Var2;
                try {
                    js9Var2.b = vj8Var.i(this.N0, bitmap, true);
                } catch (Exception e) {
                    qe4.g(e, true);
                }
                if (js9Var2.b == null) {
                    this.L0 = null;
                    vj8Var.b();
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
            q40 q40Var = this.z1;
            q40Var.b.q();
            q40Var.i = true;
            this.z1 = null;
        }
        if (!z && (file = this.k1) != null) {
            Set set = q80.a;
            String absolutePath = file.getAbsolutePath();
            if (absolutePath != null) {
                q80.a.remove(absolutePath);
            }
            this.k1.delete();
        }
        X();
        this.B0 = false;
        this.r = false;
        this.S = false;
    }

    public final void s0() {
        Collections.sort(this.V0, new ic6((byte) 8));
    }

    public final void t0(boolean z) {
        z77 z77Var = this.y0;
        if (z77Var != null) {
            ws7.f(z77Var.K1).k(ws7.v2, Boolean.valueOf(this.P));
            bof bofVar = this.I0;
            if (bofVar != null) {
                bofVar.w0(this.P ? 0 : 3);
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
            bof bofVar2 = this.m0;
            boolean z2 = bofVar2 != null;
            z77 z77Var2 = this.y0;
            float f = z77Var2.b0;
            int i = z77Var2.j0;
            if (z || bofVar2 == null || !bofVar2.c0() || i * f > 1.0f) {
                z77Var2.b0 = f;
            } else {
                z77Var2.b0 = 0.0f;
            }
            l(false, true, false, false);
            Q(z77Var2);
            if (z) {
                if (z2) {
                    pm.i3(new mj6((Object) this, (Object) z77Var2, (byte) 19), 100L);
                } else {
                    P(z77Var2, true);
                }
            }
        }
    }

    public final Bitmap u() {
        ny nyVar;
        if (this.K0 != null && (nyVar = this.P0) != null && nyVar.getParent() != null && this.K0.isAvailable()) {
            try {
                return this.K0.getBitmap();
            } catch (Throwable th) {
                qe4.g(th, true);
            }
        }
        return null;
    }

    public final void u0(z77 z77Var) {
        synchronized (this.D0) {
            Timer timer = this.C0;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.C0 = null;
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            }
            z77Var.W0();
            Timer timer2 = new Timer();
            this.C0 = timer2;
            timer2.schedule(new qy2(this, z77Var, (byte) 2), 0L, 17L);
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
    /* JADX WARN: Type inference failed for: r2v4, types: [c20] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zh2 v() {
        FileOutputStream fileOutputStream;
        wh2 wh2Var;
        wh2 wh2Var2;
        ?? r11;
        z77 z77Var = this.y0;
        FileOutputStream fileOutputStream2 = null;
        String str = null;
        if (z77Var != null) {
            ?? r2 = 1;
            r2 = 1;
            String D1 = z77Var.D1(true);
            String B1 = this.y0.B1(true);
            TLRPC.Document I0 = this.y0.I0();
            if (this.y0.u4() || z77.Z4(this.y0.k) || this.y0.W3()) {
                z77 z77Var2 = this.y0;
                File file = (!z77Var2.y0 || z77Var2.k == null) ? null : new File(this.y0.k.attachPath);
                if (file == null || !file.exists()) {
                    le4.I(this.y0.K1);
                    file = le4.P(this.y0.k, false, true);
                }
                if (file != null && file.exists()) {
                    String y1 = this.y0.y1();
                    Uri parse = Uri.parse("file://" + file.getAbsolutePath());
                    dx6 dx6Var = new dx6(0);
                    c20 c20Var = this.H0;
                    if (c20Var != null) {
                        if (!TextUtils.isEmpty(c20Var.c)) {
                            dx6Var.b("com.google.android.gms.cast.metadata.TITLE", this.H0.c);
                        }
                        if (!TextUtils.isEmpty(this.H0.d)) {
                            dx6Var.b("com.google.android.gms.cast.metadata.ARTIST", this.H0.d);
                        }
                        if (!TextUtils.isEmpty(this.H0.f)) {
                            dx6Var.b("com.google.android.gms.cast.metadata.ALBUM_TITLE", this.H0.f);
                        }
                        if (!TextUtils.isEmpty(this.H0.e)) {
                            dx6Var.b("com.google.android.gms.cast.metadata.ALBUM_ARTIST", this.H0.e);
                        }
                        if (!TextUtils.isEmpty(this.H0.m)) {
                            dx6Var.b("com.google.android.gms.cast.metadata.COMPOSER", this.H0.m);
                        }
                        short s = this.H0.k;
                        Bundle bundle = dx6Var.b;
                        if (s != 0) {
                            r11 = "com.google.android.gms.cast.metadata.DISC_NUMBER";
                            dx6.d(2, "com.google.android.gms.cast.metadata.DISC_NUMBER");
                            bundle.putInt("com.google.android.gms.cast.metadata.DISC_NUMBER", s);
                        }
                        short s2 = this.H0.j;
                        FileOutputStream fileOutputStream3 = r11;
                        if (s2 != 0) {
                            dx6.d(2, "com.google.android.gms.cast.metadata.TRACK_NUMBER");
                            bundle.putInt("com.google.android.gms.cast.metadata.TRACK_NUMBER", s2);
                            fileOutputStream3 = "com.google.android.gms.cast.metadata.TRACK_NUMBER";
                        }
                        c20 c20Var2 = this.H0;
                        if (c20Var2.o != null) {
                            File file2 = c20Var2.q;
                            if (file2 == null || !file2.exists()) {
                                file2 = bbb.w(zhf.w0, "jpg");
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
                                                qe4.g(e, true);
                                                fileOutputStream3 = fileOutputStream;
                                            }
                                        } catch (Exception e2) {
                                            e = e2;
                                            qe4.g(e, true);
                                            if (fileOutputStream != null) {
                                                try {
                                                    fileOutputStream.close();
                                                } catch (Exception e3) {
                                                    qe4.g(e3, true);
                                                }
                                            }
                                            file2 = null;
                                            fileOutputStream3 = fileOutputStream;
                                            r2 = this.H0;
                                            r2.q = file2;
                                            if (file2 != null) {
                                                oh2 oh2Var = (oh2) uh2.a0().b;
                                                wh2Var = (wh2) oh2Var.b;
                                                if (wh2Var != null) {
                                                }
                                                str = "/file" + Utilities.c.nextLong();
                                                wh2Var2 = (wh2) oh2Var.b;
                                                if (wh2Var2 == null) {
                                                }
                                                wh2Var2.k(file2, str);
                                                dx6Var.a.add(new p6g(Uri.parse(wh2.i(wh2.h(), str)), 0, 0));
                                            }
                                            xh2 xh2Var = new xh2(y1, parse, "/player_" + this.y0.j1());
                                            xh2Var.e = D1;
                                            xh2Var.f = B1;
                                            xh2Var.h = dx6Var;
                                            return new zh2(new yh2(xh2Var));
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        fileOutputStream2 = fileOutputStream3;
                                        if (fileOutputStream2 != null) {
                                            try {
                                                fileOutputStream2.close();
                                            } catch (Exception e4) {
                                                qe4.g(e4, r2);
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
                                oh2 oh2Var2 = (oh2) uh2.a0().b;
                                wh2Var = (wh2) oh2Var2.b;
                                if (wh2Var != null) {
                                    Pair pair = wh2Var.i;
                                    if ((pair == null ? null : (File) pair.second) != null) {
                                        if (TextUtils.equals((pair == null ? null : (File) pair.second).getAbsolutePath(), file2.getAbsolutePath())) {
                                            Pair pair2 = ((wh2) oh2Var2.b).i;
                                            if (pair2 != null) {
                                                str = (String) pair2.first;
                                            }
                                            dx6Var.a.add(new p6g(Uri.parse(wh2.i(wh2.h(), str)), 0, 0));
                                        }
                                    }
                                }
                                str = "/file" + Utilities.c.nextLong();
                                wh2Var2 = (wh2) oh2Var2.b;
                                if (wh2Var2 == null) {
                                    wh2Var2 = new wh2();
                                    oh2Var2.b = wh2Var2;
                                }
                                wh2Var2.k(file2, str);
                                dx6Var.a.add(new p6g(Uri.parse(wh2.i(wh2.h(), str)), 0, 0));
                            }
                        }
                    }
                    xh2 xh2Var2 = new xh2(y1, parse, "/player_" + this.y0.j1());
                    xh2Var2.e = D1;
                    xh2Var2.f = B1;
                    xh2Var2.h = dx6Var;
                    return new zh2(new yh2(xh2Var2));
                }
            }
            bof bofVar = this.I0;
            if (bofVar != null) {
                return bofVar.Q(zo6.r(new StringBuilder(), I0 != null ? I0.id : this.y0.j1(), ""), D1, B1);
            }
            bof bofVar2 = this.m0;
            if (bofVar2 != null) {
                return bofVar2.Q(zo6.r(new StringBuilder(), I0 != null ? I0.id : this.y0.j1(), ""), D1, B1);
            }
        }
        return null;
    }

    public final void v0(wu1 wu1Var) {
        if (wu1Var != null) {
            if ((this.f == null && this.n == null) || this.e == null) {
                return;
            }
            if (!oia.k(false)) {
                z77 z77Var = this.y0;
                if (z77Var == null) {
                    return;
                }
                if (!z77.f5(z77Var.k) && !this.y0.u4()) {
                    return;
                }
            }
            this.s = wu1Var;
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
            Utilities.e.b(new hr6(this, (byte) 3));
            this.T = true;
        }
    }

    public final void w0(int i, long j, z77 z77Var, z77 z77Var2, e0d e0dVar, int i2, boolean z, v8a v8aVar, long j2, ha7 ha7Var) {
        z77 z77Var3 = this.y0;
        boolean z2 = (z77Var3 == null || !H(z77Var3) || G()) ? false : true;
        this.B0 = z;
        W(true);
        try {
            this.O0.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (this.B1 && !V()) {
            pm.h3(new pt2(i, i2, (byte) 5));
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
        this.p1 = ha7Var;
        this.n1 = z77Var2 == null ? 0L : z77.j2(i, z77Var2.k, false, false);
        this.q1 = z77Var;
        this.r1 = z77Var2;
        this.s1 = e0dVar;
        this.t1 = v8aVar;
        this.k1 = null;
        this.l1 = 0L;
        this.v1 = (byte) 0;
        this.A1 = new ir6(this, i, j, i2, (byte) 0);
        pm.i3(this.A1, z2 ? 500L : 50L);
    }

    public final void x0() {
        if (this.f0.isEmpty()) {
            return;
        }
        is6 is6Var = (is6) this.f0.get(0);
        bmf bmfVar = is6Var.b;
        synchronized (this.b) {
            if (bmfVar != null) {
                bmfVar.W = false;
            }
        }
        new Thread(new zv5(is6Var, (byte) 29)).start();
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
                    qe4.g(e, true);
                }
            }
        }
    }

    public final long z(z77 z77Var) {
        z77 z77Var2 = this.y0;
        if ((this.m0 != null || this.I0 != null) && z77Var != null && z77Var2 != null && K(z77Var)) {
            try {
                bof bofVar = this.m0;
                if (bofVar != null) {
                    return bofVar.S();
                }
                bof bofVar2 = this.I0;
                if (bofVar2 != null) {
                    return bofVar2.S();
                }
            } catch (Exception unused) {
            }
        }
        return -1L;
    }

    public final void z0(wu1 wu1Var, boolean z, boolean z2) {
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
        if ((this.f == null && this.n == null) || this.e == null || this.s != wu1Var) {
            return;
        }
        this.s = null;
        this.T = false;
        this.w = false;
        this.M = false;
        this.r = false;
        this.P = false;
        Utilities.e.b(new hr6(this, b));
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
