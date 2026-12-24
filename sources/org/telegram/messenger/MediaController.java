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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_messages_search;
import org.telegram.tlgen.TLMethod_messages_searchGlobal;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class MediaController implements AudioManager.OnAudioFocusChangeListener, f38, SensorEventListener {
    public static final ConcurrentHashMap N1 = new ConcurrentHashMap();
    public static volatile MediaController O1;
    public static long P1;
    public static boolean Q1;
    public x17 A0;
    public volatile e17 A1;
    public boolean B0;
    public boolean B1;
    public boolean C1;
    public boolean D1;
    public boolean E0;
    public e50 E1;
    public boolean F0;
    public s57 F1;
    public b27 G0;
    public float G1;
    public byte H;
    public y20 H0;
    public ValueAnimator H1;
    public int I;
    public m2d I0;
    public int J;
    public boolean J0;
    public rx J1;
    public long K;
    public TextureView K0;
    public boolean K1;
    public f6a L0;
    public y17 L1;
    public boolean M;
    public ImageView M0;
    public d27 M1;
    public boolean N;
    public LaunchActivity N0;
    public ViewGroup O0;
    public boolean P;
    public iz P0;
    public boolean Q;
    public boolean Q0;
    public boolean R;
    public FrameLayout R0;
    public boolean S;
    public float S0;
    public boolean T;
    public boolean T0;
    public float U;
    public kq7 U0;
    public byte Y;
    public int Y0;
    public boolean Z;
    public boolean Z0;
    public final n20 a;
    public boolean a0;
    public boolean b1;
    public SensorManager c;
    public boolean c0;
    public long c1;
    public PowerManager.WakeLock d;
    public int d1;
    public Sensor e;
    public f27 e0;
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
    public uk7 p1;
    public int q0;
    public fi7 q1;
    public boolean r;
    public String r0;
    public fi7 r1;
    public yx1 s;
    public long s0;
    public TL_stories.StoryItem s1;
    public pna t1;
    public byte v1;
    public boolean w;
    public boolean w1;
    public long x;
    public float x0;
    public int x1;
    public int y;
    public fi7 y0;
    public boolean y1;
    public fi7 z0;
    public volatile m50 z1;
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
    public m2d m0 = null;
    public m2d n0 = null;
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
    public final m17 g1 = new m17(this);
    public int i1 = -1;
    public final Object u1 = new Object();
    public final xg0 I1 = new xg0(this, 7);

    public MediaController() {
        byte b = 1;
        this.a = new n20(this, b);
        Utilities.e.b(new d17(this, (byte) 0));
        cn.g3(new d17(this, b));
    }

    public static int B(String str) {
        int i;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(str);
            i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(20));
        } catch (Exception e) {
            tk4.g(e, true);
            i = 0;
        }
        try {
            mediaMetadataRetriever.release();
        } catch (Throwable th) {
            tk4.g(th, true);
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
                                tk4.g(e, true);
                                return true;
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e3) {
                tk4.g(e3, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    tk4.g(e4, true);
                }
            }
            throw th;
        }
    }

    public static void G0(File file, File file2, OutputStream outputStream, boolean[] zArr) {
        String n = j19.n(file2.length(), "<?xpacket begin=\"\ufeff\" id=\"W5M0MpCehiHzreSzNTczkc9d\"?><x:xmpmeta xmlns:x=\"adobe:ns:meta/\"><rdf:RDF xmlns:rdf=\"http://www.w3.org/1999/02/22-rdf-syntax-ns#\"><rdf:Description rdf:about=\"\" xmlns:GCamera=\"http://ns.google.com/photos/1.0/camera/\" xmlns:Container=\"http://ns.google.com/photos/1.0/container/\" xmlns:Item=\"http://ns.google.com/photos/1.0/container/item/\" GCamera:MotionPhoto=\"1\" GCamera:MotionPhotoVersion=\"1\" GCamera:MotionPhotoPresentationTimestampUs=\"0\"><Container:Directory><rdf:Seq><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"image/jpeg\" Item:Semantic=\"Primary\" Item:Length=\"0\" Item:Padding=\"0\"/></rdf:li><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"video/mp4\" Item:Semantic=\"MotionPhoto\" Item:Length=\"", "\" Item:Padding=\"0\"/></rdf:li></rdf:Seq></Container:Directory></rdf:Description></rdf:RDF></x:xmpmeta><?xpacket end=\"w\"?>");
        byte[] bytes = "http://ns.adobe.com/xap/1.0/\u0000".getBytes("UTF-8");
        byte[] bytes2 = n.getBytes("UTF-8");
        int length = bytes.length + bytes2.length + 2;
        if (length > 65535) {
            wo6.o(dg9.m(length, "XMP segment too large: "));
            return;
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            int read = fileInputStream.read();
            int read2 = fileInputStream.read();
            if (read != 255 || read2 != 216) {
                throw new IOException("Not a JPEG: " + file);
            }
            outputStream.write(j38.d4);
            outputStream.write(j38.s3);
            outputStream.write(j38.d4);
            outputStream.write(j38.B3);
            outputStream.write((length >> 8) & j38.d4);
            outputStream.write(length & j38.d4);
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
                                    tk4.g(e, true);
                                    return true;
                                }
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e3) {
                tk4.g(e3, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    tk4.g(e4, true);
                }
            }
            throw th;
        }
    }

    public static void M() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            cn.g3(new hz6((byte) 1));
        } else {
            x35.a().b(0);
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
                int C = (int) (((int) xyb.C(f, 2000.0f, 1000.0f, 1.13f)) / (921600.0f / (i5 * i4)));
                return i3 >= C ? min : min > i6 ? i6 : Math.max(min, C);
            }
            i6 = 2600000;
        }
        f = 1.0f;
        int min2 = (int) (((int) (i3 / Math.min(i / i4, i2 / i5))) * f2);
        int C2 = (int) (((int) xyb.C(f, 2000.0f, 1000.0f, 1.13f)) / (921600.0f / (i5 * i4)));
        if (i3 >= C2) {
        }
    }

    public static void a0(String str, String str2, Context context, kyc kycVar) {
        ef efVar;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || context == null) {
            return;
        }
        File file = new File(str);
        File file2 = new File(str2);
        if (!file.exists() || !file2.exists()) {
            b0(str, context, 0, null, null, kycVar);
            return;
        }
        if (cn.K1(Uri.fromFile(file), 0) || cn.K1(Uri.fromFile(file2), 0)) {
            return;
        }
        byte b = 1;
        boolean[] zArr = {false};
        boolean[] zArr2 = new boolean[1];
        try {
            ef efVar2 = new ef(2, null, context);
            efVar2.n(xo6.M0(2131748415, null));
            efVar2.setCanceledOnTouchOutside(false);
            efVar2.setCancelable(true);
            efVar2.setOnCancelListener(new cr1(zArr, (byte) 3));
            cn.h3(new f17(zArr2, efVar2, b), 250L);
            efVar = efVar2;
        } catch (Exception e) {
            tk4.g(e, true);
            efVar = null;
        }
        new Thread(new gm7(file, file2, zArr, kycVar, efVar, zArr2)).start();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b0(String str, Context context, int i, String str2, String str3, kyc kycVar) {
        File file;
        ef efVar;
        if (str == null || context == null) {
            return;
        }
        byte b = 0;
        if (!TextUtils.isEmpty(str)) {
            File file2 = new File(str);
            if (file2.exists() && !cn.K1(Uri.fromFile(file2), 0)) {
                file = file2;
                if (file == null) {
                    boolean[] zArr = {false};
                    if (file.exists()) {
                        boolean[] zArr2 = new boolean[1];
                        if (i != 0) {
                            try {
                                ef efVar2 = new ef(2, null, context);
                                efVar2.n(xo6.M0(2131748415, null));
                                efVar2.setCanceledOnTouchOutside(false);
                                efVar2.setCancelable(true);
                                efVar2.setOnCancelListener(new cr1(zArr, (byte) 2));
                                cn.h3(new f17(zArr2, efVar2, b), 250L);
                                efVar = efVar2;
                            } catch (Exception e) {
                                tk4.g(e, true);
                            }
                            new Thread(new an0(i, (Object) file, (Serializable) str2, (Dialog) efVar, (Object) zArr, (Object) str3, (Object) kycVar, (Object) zArr2, (byte) 4)).start();
                            return;
                        }
                        efVar = null;
                        new Thread(new an0(i, (Object) file, (Serializable) str2, (Dialog) efVar, (Object) zArr, (Object) str3, (Object) kycVar, (Object) zArr2, (byte) 4)).start();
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
            String F = ok4.F(file);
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
                    str = cn.q0(0, F);
                }
                contentUri = MediaStore.Images.Media.getContentUri("external_primary");
                contentValues.put("relative_path", new File(Environment.DIRECTORY_PICTURES, "Telegram") + File.separator);
                contentValues.put("_display_name", str);
                contentValues.put("mime_type", mimeTypeFromExtension);
            } else if (i == 1) {
                if (str == null) {
                    str = cn.q0(1, F);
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
                cn.D(fileInputStream, a.b.getContentResolver().openOutputStream(insert));
                fileInputStream.close();
            }
            return insert;
        } catch (Exception e) {
            tk4.g(e, true);
            return null;
        }
    }

    public static native boolean cropOpusFile(String str, String str2, long j, long j2);

    public static void d0(Context context, k5 k5Var, ArrayList arrayList, xs7 xs7Var) {
        if (arrayList.isEmpty()) {
            return;
        }
        w17 w17Var = new w17(context, k5Var, arrayList, xs7Var);
        cn.h3(new v17(w17Var, (byte) 2), 250L);
        new Thread(new v17(w17Var, (byte) 3)).start();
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
        if (yxa.p0 && !hkf.d("android.permission.BLUETOOTH_CONNECT")) {
            yxa.p0 = false;
            yxa.z();
        }
        if (!(audioManager.isBluetoothScoAvailableOffCall() && yxa.p0) && z) {
            return;
        }
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter != null) {
            try {
            } catch (SecurityException unused) {
                return;
            } catch (Throwable th) {
                tk4.g(th, true);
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
    
        tk4.g(r0, true);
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
                String s = ok4.s(w(uri));
                if (s == null) {
                    int p = yxa.p();
                    yxa.z();
                    Locale locale = Locale.US;
                    s = p + "." + str;
                }
                file = cn.j1();
                try {
                    file.mkdirs();
                    if (!cn.K1(Uri.fromFile(file), 0)) {
                        int i3 = 0;
                        do {
                            File j1 = cn.j1();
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
                                    if (cn.K1(null, ((Integer) r8.invoke(fileInputStream.getFD(), null)).intValue())) {
                                        try {
                                            inputStream.close();
                                        } catch (Exception e) {
                                            tk4.g(e, true);
                                        }
                                        if (j > 0) {
                                        }
                                    }
                                } catch (Throwable th2) {
                                    tk4.g(th2, true);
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
                                                    tk4.g(e2, true);
                                                }
                                                try {
                                                    r8.close();
                                                } catch (Exception e3) {
                                                    tk4.g(e3, true);
                                                }
                                                if (j > 0) {
                                                }
                                            }
                                        }
                                    } catch (Exception e4) {
                                        e = e4;
                                        i2 = i;
                                        tk4.g(e, true);
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                            } catch (Exception e5) {
                                                tk4.g(e5, true);
                                            }
                                        }
                                        if (r8 != 0) {
                                            try {
                                                r8.close();
                                            } catch (Exception e6) {
                                                tk4.g(e6, true);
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
                                                tk4.g(e7, true);
                                            }
                                        }
                                        if (fileOutputStream != null) {
                                            try {
                                                fileOutputStream.close();
                                            } catch (Exception e8) {
                                                tk4.g(e8, true);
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
            tk4.g(e13, true);
        }
        if (j > 0) {
            file.delete();
        }
        return absolutePath;
    }

    public static File p(String str) {
        File file;
        try {
            File j1 = cn.j1();
            j1.mkdirs();
            if (cn.K1(Uri.fromFile(j1), 0)) {
                return null;
            }
            int i = 0;
            do {
                File j12 = cn.j1();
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
            tk4.g(e, true);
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
            for (AudioDeviceInfo audioDeviceInfo : h58.s0.getDevices(2)) {
                int type = audioDeviceInfo.getType();
                if ((type == 8 || type == 7 || type == 26 || type == 27 || type == 4 || type == 3) && audioDeviceInfo.isSink()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            tk4.g(e, true);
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
                    tk4.g(e, true);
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
            tk4.g(e3, true);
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

    public final long A(fi7 fi7Var) {
        long j;
        fi7 fi7Var2 = this.y0;
        if (this.I0 == null || this.m0 != null || fi7Var == null || fi7Var2 == null || !K(fi7Var)) {
            return z(fi7Var);
        }
        try {
            m2d m2dVar = this.I0;
            long S = m2dVar.S();
            j3b j3bVar = m2dVar.j0;
            if (j3bVar != null) {
                long nanoTime = System.nanoTime();
                synchronized (j3bVar) {
                    long j2 = Long.MIN_VALUE;
                    long j3 = -1;
                    for (int i = 0; i < j3bVar.d; i++) {
                        long j4 = j3bVar.a[i];
                        if (j4 <= nanoTime && j4 > j2) {
                            j3 = j3bVar.b[i];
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
        e50 e50Var = this.E1;
        if (e50Var != null) {
            this.E1 = null;
            if (i == 0) {
                s(false);
                return;
            }
            this.v1 = i;
            this.w1 = z;
            this.x1 = i2;
            this.y1 = z2;
            n(e50Var);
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
                        m50 m50Var = this.z1;
                        m50Var.h = false;
                        m50Var.b.b();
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
            cn.r(this.A1);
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
            m50 m50Var2 = this.z1;
            if (i == 0) {
                m50Var2.h = false;
                m50Var2.b.b();
                s(false);
            } else {
                m50Var2.h = true;
                a60 a60Var = m50Var2.b;
                a60Var.getClass();
                a60.s();
                int i3 = a60Var.e().a;
                if (m50Var2.h && (i3 == 3 || i3 == 5)) {
                    m50Var2.h = false;
                    m50Var2.b.i();
                }
            }
        }
        try {
            this.O0.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        final int i4 = this.j1;
        final int i5 = this.i1;
        cn.g3(new Runnable() { // from class: h17
            @Override // java.lang.Runnable
            public final void run() {
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                j38.f(i4).k(j38.p2, Integer.valueOf(i5), Integer.valueOf(i == 2 ? 1 : 0));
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
                m50 m50Var = this.z1;
                a60 a60Var = m50Var.b;
                a60Var.getClass();
                a60.s();
                int i = a60Var.e().a;
                if (i == 6) {
                    m50Var.j = !m50Var.j;
                    return;
                }
                m50Var.j = false;
                if (i == 3) {
                    m50Var.b.o();
                    return;
                }
                if (i == 5) {
                    a60 a60Var2 = m50Var.b;
                    a60Var2.getClass();
                    a60.s();
                    if (a60Var2.G == 5) {
                        a60Var2.h.b("resume requested: trim=" + a60Var2.r + ".." + a60Var2.s + ", sourceDurationMs=" + a60Var2.k());
                        a60Var2.r();
                        a60Var2.u(6);
                        x50 x50Var = a60Var2.z;
                        if (x50Var == null) {
                            a60Var2.h(new IllegalStateException("Output generation is missing"));
                            return;
                        }
                        long j = a60Var2.r;
                        long j2 = a60Var2.s;
                        boolean z2 = j2 >= a60.t(a60Var2.p);
                        a60Var2.l(1);
                        long j3 = ((j2 - j) * 48000) / 1000;
                        a60Var2.p = j3;
                        a60Var2.r = 0L;
                        a60Var2.s = a60.t(j3);
                        a60Var2.d();
                        a60Var2.h.b("resume prefix selected: source=" + x50Var.b.getName() + ", trim=" + j + ".." + j2);
                        File file = x50Var.b;
                        if (z2) {
                            j2 = -1;
                        }
                        a60Var2.w(j, j2, file);
                    }
                }
            }
        }
    }

    public final boolean C() {
        ArrayList arrayList;
        fi7 fi7Var = this.y0;
        return fi7Var == null || !(fi7.d5(fi7Var.k) || this.y0.s4()) || (arrayList = this.i0) == null || arrayList.size() <= 1 || !this.i0.contains(this.y0) || this.i0.indexOf(this.y0) >= this.i0.size() - 1;
    }

    public final boolean C0(int i, ArrayList arrayList) {
        fi7 fi7Var;
        int i2;
        fi7 fi7Var2;
        int i3 = this.Y0;
        boolean z = ConnectionsManager.getInstance(hwc.w0).getConnectionState() == 2;
        this.Y0 += i;
        if (z) {
            while (this.Y0 < arrayList.size() && (i2 = this.Y0) >= 0 && ((fi7Var2 = (fi7) arrayList.get(i2)) == null || !fi7Var2.z0)) {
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
                    fi7Var = (fi7) arrayList.get(i5);
                    if (fi7Var == null && fi7Var.z0) {
                        break;
                    }
                    this.Y0 += i;
                } else {
                    if (i5 < i3) {
                        break;
                    }
                    fi7Var = (fi7) arrayList.get(i5);
                    if (fi7Var == null) {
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
        yx1 yx1Var = this.s;
        return yx1Var != null && this.i1 == yx1Var.getClassGuid();
    }

    public final void D0() {
        fi7 fi7Var = this.y0;
        if (fi7Var != null && G() && this.l0 && (fi7.d5(fi7Var.k) || fi7Var.U3())) {
            Q(fi7Var);
        }
        this.l0 = false;
    }

    public final void E() {
        ImageView imageView = this.M0;
        if (imageView != null) {
            cn.F2(imageView);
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

    public final void F0(fi7 fi7Var, int[] iArr, boolean z, boolean z2, int i) {
        fi7 fi7Var2;
        if (this.I0 != null) {
            if (i == 4 || i == 1) {
                try {
                    this.N0.getWindow().clearFlags(128);
                } catch (Exception e) {
                    tk4.g(e, true);
                }
            } else {
                try {
                    this.N0.getWindow().addFlags(128);
                } catch (Exception e2) {
                    tk4.g(e2, true);
                }
            }
            m17 m17Var = this.g1;
            if (i == 3) {
                this.J0 = true;
                fi7 fi7Var3 = this.y0;
                if (fi7Var3 != null && (fi7.X4(fi7Var3.k) || this.y0.s4())) {
                    cn.r(m17Var);
                    ok4.I(fi7Var.K1).c0(this.y0.I0(), true, false);
                }
                this.T0 = true;
                return;
            }
            if (i == 2) {
                if (!z2 || (fi7Var2 = this.y0) == null) {
                    return;
                }
                if (fi7.X4(fi7Var2.k) || this.y0.s4()) {
                    if (this.J0) {
                        m17Var.run();
                        return;
                    } else {
                        cn.h3(m17Var, 1000L);
                        return;
                    }
                }
                return;
            }
            if (this.I0.c0() && i == 4) {
                fi7 fi7Var4 = this.y0;
                if (fi7Var4 == null || !fi7.X4(fi7Var4.k) || z || (iArr != null && iArr[0] >= 4)) {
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

    public final boolean H(fi7 fi7Var) {
        fi7 fi7Var2;
        boolean z;
        if (fi7Var != null && fi7Var.k2) {
            return false;
        }
        if ((this.m0 == null && this.I0 == null) || fi7Var == null || (fi7Var2 = this.y0) == null) {
            return false;
        }
        long j = fi7Var2.T;
        if (j != 0 && j == fi7Var.T) {
            z = this.E0;
        } else {
            if (!K(fi7Var)) {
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

    public final boolean K(fi7 fi7Var) {
        fi7 fi7Var2 = this.y0;
        if (fi7Var2 != null && fi7.E0(fi7Var2.k) == fi7.E0(fi7Var.k) && this.y0.i1() == fi7Var.i1()) {
            if ((this.y0.T == 0) == (fi7Var.T == 0)) {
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
        fi7 fi7Var;
        int i;
        long j;
        long j2;
        long j3;
        TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal;
        kq7 kq7Var = this.U0;
        if (kq7Var != null) {
            kq7Var.b();
            return;
        }
        if (this.b1 || (fi7Var = this.y0) == null || fi7Var.r1 || km3.B(fi7.E0(fi7Var.k)) || (i = this.d1) == 0) {
            return;
        }
        b27 b27Var = this.G0;
        byte b = 0;
        if (b27Var == null) {
            boolean[] zArr = this.a1;
            boolean z = zArr[0];
            int[] iArr = this.f1;
            if (!z) {
                this.b1 = true;
                x57.e0(k5.a(this.y0.K1).a).R0(fi7.E0(this.y0.k), 50, iArr[0], 0, 4, this.e1, 1, this.d1, 0, null, null);
                return;
            } else {
                if (this.c1 == 0 || zArr[1]) {
                    return;
                }
                this.b1 = true;
                x57.e0(k5.a(this.y0.K1).a).R0(this.c1, 50, iArr[0], 0, 4, 0L, 1, this.d1, 0, null, null);
                return;
            }
        }
        if (b27Var.g) {
            return;
        }
        ArrayList arrayList = this.V0;
        if (arrayList.isEmpty()) {
            return;
        }
        int i2 = ((fi7) arrayList.get(0)).K1;
        if (this.G0.c != 0) {
            TLMethod_messages_search tLMethod_messages_search = new TLMethod_messages_search();
            b27 b27Var2 = this.G0;
            tLMethod_messages_search.q = b27Var2.a;
            tLMethod_messages_search.limit = 20;
            nq4 nq4Var = b27Var2.b;
            tLMethod_messages_search.filter = nq4Var == null ? new TLRPC.TL_inputMessagesFilterEmpty() : nq4Var.e;
            tLMethod_messages_search.peer = pq7.v1(k5.a(i2).a).m1(this.G0.c);
            tLMethod_messages_search.offset_id = ((fi7) y50.g(1, arrayList)).i1();
            b27 b27Var3 = this.G0;
            long j4 = b27Var3.d;
            if (j4 > 0) {
                tLMethod_messages_search.min_date = (int) (j4 / 1000);
            }
            long j5 = b27Var3.e;
            tLMethod_messages_searchGlobal = tLMethod_messages_search;
            if (j5 > 0) {
                tLMethod_messages_search.min_date = (int) (j5 / 1000);
                tLMethod_messages_searchGlobal = tLMethod_messages_search;
            }
        } else {
            TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal2 = new TLMethod_messages_searchGlobal();
            tLMethod_messages_searchGlobal2.limit = 20;
            b27 b27Var4 = this.G0;
            tLMethod_messages_searchGlobal2.q = b27Var4.a;
            tLMethod_messages_searchGlobal2.filter = b27Var4.b.e;
            fi7 fi7Var2 = (fi7) y50.g(1, arrayList);
            tLMethod_messages_searchGlobal2.offset_id = fi7Var2.i1();
            b27 b27Var5 = this.G0;
            tLMethod_messages_searchGlobal2.offset_rate = b27Var5.h;
            tLMethod_messages_searchGlobal2.flags |= 1;
            tLMethod_messages_searchGlobal2.folder_id = b27Var5.i ? 1 : 0;
            TLRPC.Peer peer = fi7Var2.k.peer_id;
            long j6 = peer.channel_id;
            if (j6 == 0) {
                j6 = peer.chat_id;
                if (j6 == 0) {
                    j = peer.user_id;
                    tLMethod_messages_searchGlobal2.offset_peer = pq7.v1(i2).m1(j);
                    b27 b27Var6 = this.G0;
                    j2 = b27Var6.d;
                    if (j2 > 0) {
                        tLMethod_messages_searchGlobal2.min_date = (int) (j2 / 1000);
                    }
                    j3 = b27Var6.e;
                    tLMethod_messages_searchGlobal = tLMethod_messages_searchGlobal2;
                    if (j3 > 0) {
                        tLMethod_messages_searchGlobal2.min_date = (int) (j3 / 1000);
                        tLMethod_messages_searchGlobal = tLMethod_messages_searchGlobal2;
                    }
                }
            }
            j = -j6;
            tLMethod_messages_searchGlobal2.offset_peer = pq7.v1(i2).m1(j);
            b27 b27Var62 = this.G0;
            j2 = b27Var62.d;
            if (j2 > 0) {
            }
            j3 = b27Var62.e;
            tLMethod_messages_searchGlobal = tLMethod_messages_searchGlobal2;
            if (j3 > 0) {
            }
        }
        this.b1 = true;
        ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_searchGlobal, new i17(this, i, i2, b));
    }

    public final boolean P(fi7 fi7Var, boolean z) {
        if ((this.m0 != null || this.I0 != null) && fi7Var != null && this.y0 != null && K(fi7Var)) {
            y0();
            try {
                if (this.m0 == null) {
                    m2d m2dVar = this.I0;
                    if (m2dVar != null) {
                        m2dVar.f0();
                    }
                } else if (!z || hq.w() || fi7.d5(this.y0.k) || this.y0.P0() * (1.0f - this.y0.b0) <= 1.0d || !LaunchActivity.N1) {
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
                    this.H1.addListener(new so4((Object) this, (byte) 25));
                    this.H1.start();
                }
                this.k0 = true;
                j38.f(this.y0.K1).k(j38.i2, Integer.valueOf(this.y0.i1()));
                try {
                    hq.b(1);
                    if (!this.K1) {
                        if (bm2.Q().U()) {
                            bm2.Q().a0(v());
                        }
                        hq.z(false);
                    }
                    return true;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return true;
                }
            } catch (Exception e2) {
                tk4.g(e2, true);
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
    /* JADX WARN: Removed duplicated region for block: B:135:0x0482 A[Catch: Exception -> 0x04fc, TryCatch #4 {Exception -> 0x04fc, blocks: (B:111:0x03a4, B:112:0x03a9, B:113:0x03ae, B:115:0x03ba, B:116:0x03ca, B:118:0x03cf, B:119:0x0431, B:121:0x0437, B:122:0x043f, B:124:0x0445, B:126:0x044b, B:128:0x0455, B:130:0x0459, B:132:0x045f, B:133:0x046b, B:135:0x0482, B:136:0x0487, B:137:0x0497, B:139:0x049d, B:141:0x04a1, B:142:0x04aa, B:145:0x04b3, B:147:0x04c1, B:149:0x04c5, B:150:0x04cd, B:215:0x04f2, B:217:0x0462, B:218:0x048d, B:220:0x0491, B:242:0x03e0, B:244:0x03ea, B:246:0x03f7, B:250:0x040f, B:251:0x0413, B:253:0x0421, B:256:0x03dd, B:241:0x03d5), top: B:99:0x0373, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0511  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x054b A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x012b  */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16, types: [fi7, m2d] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r8v13, types: [cyf, g2d] */
    /* JADX WARN: Type inference failed for: r8v14, types: [java.lang.StringBuilder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Q(final fi7 fi7Var) {
        boolean z;
        long j;
        boolean z2;
        File file;
        final File O;
        String str;
        int[] iArr;
        final fi7 fi7Var2;
        PowerManager.WakeLock wakeLock;
        fi7 fi7Var3;
        ?? r6;
        fi7 fi7Var4;
        x17 x17Var;
        byte[] bArr;
        fi7 fi7Var5;
        fi7 fi7Var6;
        boolean z3;
        int i = j38.g2;
        int i2 = j38.i2;
        if (fi7Var == null) {
            return false;
        }
        h();
        byte b = 1;
        if (!(this.m0 == null && this.I0 == null) && K(fi7Var)) {
            if (this.k0 && ((this.m0 != null || this.I0 != null) && this.y0 != null && K(fi7Var))) {
                try {
                    u0(this.y0);
                    ValueAnimator valueAnimator = this.H1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        this.H1.cancel();
                    }
                    if (fi7.d5(fi7Var.k) || fi7Var.s4()) {
                        this.G1 = 1.0f;
                        l0();
                    } else {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.G1, 1.0f);
                        this.H1 = ofFloat;
                        ofFloat.addUpdateListener(this.I1);
                        this.H1.setDuration(300L);
                        this.H1.start();
                    }
                    m2d m2dVar = this.m0;
                    if (m2dVar != null) {
                        m2dVar.g0();
                    } else {
                        m2d m2dVar2 = this.I0;
                        if (m2dVar2 != null) {
                            m2dVar2.g0();
                        }
                    }
                    d(fi7Var);
                    this.k0 = false;
                    j38.f(this.y0.K1).k(i2, Integer.valueOf(this.y0.i1()));
                    try {
                        hq.b(1);
                        if (!this.K1) {
                            hq.z(true);
                        }
                    } catch (Exception e) {
                        tk4.g(e, true);
                    }
                } catch (Exception e2) {
                    tk4.g(e2, true);
                }
            }
            if (!yxa.k(true)) {
                v0(this.s);
            }
            return true;
        }
        if (!fi7Var.Z3() && fi7Var.d3()) {
            pq7.v1(fi7Var.K1).D3(fi7Var);
        }
        boolean z4 = !this.F0;
        fi7 fi7Var7 = this.y0;
        if (fi7Var7 != null) {
            if ((fi7Var7.U3() && fi7Var.b5()) || fi7Var.s4() || fi7Var.T4()) {
                fi7 fi7Var8 = this.y0;
                if (fi7Var8 != null && fi7Var8.U3() && !this.V0.isEmpty()) {
                    this.M1 = new d27(this.y0);
                }
                z3 = true;
                if (!this.F0) {
                    this.y0.T5();
                    j38.f(this.y0.K1).k(i, Integer.valueOf(this.y0.i1()), 0);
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
        String str2 = fi7Var.k.attachPath;
        if (str2 == null || str2.length() <= 0) {
            j = 0;
            z2 = false;
        } else {
            j = 0;
            file = new File(fi7Var.k.attachPath);
            z2 = file.exists();
        }
        file = null;
        if (file != null) {
            O = file;
        } else {
            ok4.I(fi7Var.K1);
            O = ok4.O(fi7Var.k);
        }
        boolean z5 = yxa.v0 && !((!fi7Var.U3() && !fi7Var.s4() && (!fi7Var.T4() || !fi7Var.B())) || fi7Var.e6() || km3.B(fi7Var.D0()));
        if (O != file && !(z2 = O.exists()) && !z5) {
            ok4.I(fi7Var.K1).a0(fi7Var.I0(), fi7Var, 0, fi7Var.e6() ? 2 : 0);
            this.E0 = true;
            this.k0 = false;
            this.H0 = null;
            this.y0 = fi7Var;
            if (b()) {
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) MusicPlayerService.class));
                } catch (Throwable th) {
                    tk4.f(th);
                }
            } else {
                a.b.stopService(new Intent(a.b, (Class<?>) MusicPlayerService.class));
            }
            j38.f(this.y0.K1).k(i2, Integer.valueOf(this.y0.i1()));
            return true;
        }
        boolean z6 = z2;
        this.E0 = false;
        boolean U3 = fi7Var.U3();
        int i3 = fi7Var.K1;
        if (U3) {
            f(i3);
        } else {
            g(i3);
        }
        iz izVar = this.P0;
        if (izVar != null) {
            this.Q0 = false;
            izVar.setDrawingReady(false);
        }
        boolean T4 = fi7Var.T4();
        boolean z7 = z;
        if (fi7Var.s4() || T4) {
            File file2 = file;
            ok4.I(fi7Var.K1).f0(fi7Var.I0(), true);
            this.J0 = false;
            boolean z8 = !T4 || (fi7Var.k.peer_id.channel_id == j && fi7Var.b0 <= 0.1f);
            if (!T4 || fi7Var.P0() > 30.0d) {
                str = "other";
                iArr = null;
            } else {
                iArr = new int[]{1};
                str = "other";
            }
            if (!z7) {
                m();
            }
            m2d m2dVar3 = new m2d();
            this.I0 = m2dVar3;
            String str3 = str;
            m2dVar3.r0(false);
            l5a h = l5a.h(fi7Var, O);
            if (h != null) {
                this.I0.A0(Collections.singletonList(h));
            }
            int i4 = this.q0 + 1;
            this.q0 = i4;
            final File file3 = O;
            fi7Var2 = fi7Var;
            this.I0.N = new bh0(this, i4, fi7Var2, iArr, z8, h);
            this.T0 = false;
            if (this.L0 == null && pq7.v1(fi7Var2.K1).w2(fi7Var2.D0(), fi7Var2.r1)) {
                TextureView textureView = this.K0;
                if (textureView != null) {
                    this.I0.z0(textureView);
                }
            } else {
                r0(null);
            }
            if (z6) {
                if (!fi7Var2.z0 && file3 != file2) {
                    final byte b2 = 0;
                    cn.g3(new Runnable() { // from class: k17
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            File file4 = file3;
                            fi7 fi7Var9 = fi7Var2;
                            switch (b3) {
                                case 0:
                                    ConcurrentHashMap concurrentHashMap = MediaController.N1;
                                    j38.f(fi7Var9.K1).k(j38.a2, ok4.t(null, fi7Var9.I0()), file4);
                                    break;
                                default:
                                    ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                                    j38.f(fi7Var9.K1).k(j38.a2, ok4.t(null, fi7Var9.I0()), file4);
                                    break;
                            }
                        }
                    });
                }
                this.I0.i0(Uri.fromFile(file3), str3);
            } else {
                try {
                    int H = ok4.I(fi7Var2.K1).H(fi7Var2);
                    TLRPC.Document I0 = fi7Var2.I0();
                    StringBuilder sb = new StringBuilder("?account=");
                    sb.append(fi7Var2.K1);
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
                    sb.append(URLEncoder.encode(ok4.D(I0), "UTF-8"));
                    sb.append("&reference=");
                    byte[] bArr2 = I0.file_reference;
                    if (bArr2 == null) {
                        bArr2 = new byte[0];
                    }
                    sb.append(Utilities.f(bArr2));
                    this.I0.i0(Uri.parse("tg://" + fi7Var2.W0() + sb.toString()), str3);
                } catch (Exception e3) {
                    tk4.f(e3);
                }
            }
            boolean s4 = fi7Var2.s4();
            m2d m2dVar4 = this.I0;
            if (s4) {
                m2dVar4.w0(this.P ? 0 : 3);
                if (Math.abs(this.t0 - 1.0f) > 0.001f) {
                    this.I0.u0(Math.round(this.t0 * 10.0f) / 10.0f);
                }
                float f = fi7Var2.c0;
                if (f >= 0.0f) {
                    this.x0 = f;
                    fi7Var2.b0 = f;
                    fi7Var2.c0 = -1.0f;
                }
            } else {
                m2dVar4.w0(3);
            }
        } else {
            f6a f6aVar = this.L0;
            if (f6aVar != null) {
                this.L0 = null;
                f6aVar.b();
            }
            try {
                m2d m2dVar5 = new m2d();
                this.m0 = m2dVar5;
                int i5 = this.q0 + 1;
                this.q0 = i5;
                m2dVar5.N = new p17(this, i5, fi7Var, b);
                m2dVar5.P = kc9.x;
                ?? cyfVar = new cyf((byte) 22);
                m2dVar5.O = cyfVar;
                if (z6) {
                    if (!fi7Var.z0 && O != file) {
                        final byte b3 = 1;
                        cn.g3(new Runnable() { // from class: k17
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                File file4 = O;
                                fi7 fi7Var9 = fi7Var;
                                switch (b32) {
                                    case 0:
                                        ConcurrentHashMap concurrentHashMap = MediaController.N1;
                                        j38.f(fi7Var9.K1).k(j38.a2, ok4.t(null, fi7Var9.I0()), file4);
                                        break;
                                    default:
                                        ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                                        j38.f(fi7Var9.K1).k(j38.a2, ok4.t(null, fi7Var9.I0()), file4);
                                        break;
                                }
                            }
                        });
                    }
                    this.m0.i0(Uri.fromFile(O), "other");
                    this.p0 = false;
                    fi7Var3 = cyfVar;
                } else {
                    int H2 = ok4.I(fi7Var.K1).H(fi7Var);
                    TLRPC.Document I02 = fi7Var.I0();
                    ?? sb2 = new StringBuilder("?account=");
                    sb2.append(fi7Var.K1);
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
                        sb2.append(URLEncoder.encode(ok4.D(I02), "UTF-8"));
                        sb2.append("&reference=");
                        byte[] bArr3 = I02.file_reference;
                        if (bArr3 == null) {
                            bArr3 = new byte[0];
                        }
                        sb2.append(Utilities.f(bArr3));
                        this.m0.i0(Uri.parse("tg://" + fi7Var.W0() + sb2.toString()), "other");
                        this.p0 = true;
                        fi7Var3 = sb2;
                    } catch (Exception e4) {
                        e = e4;
                        fi7Var3 = fi7Var;
                        tk4.f(e);
                        j38 f2 = j38.f(fi7Var3.K1);
                        fi7 fi7Var9 = this.y0;
                        f2.k(i2, Integer.valueOf(fi7Var9 == null ? fi7Var9.i1() : 0));
                        if (this.m0 != null) {
                            return false;
                        }
                        x17 x17Var2 = this.A0;
                        if (x17Var2 != null) {
                            x17Var2.a();
                            r6 = 0;
                            this.A0 = null;
                        } else {
                            r6 = 0;
                        }
                        this.m0.l0();
                        this.m0 = r6;
                        l8c.N1(this.y0);
                        this.k0 = false;
                        this.y0 = r6;
                        this.E0 = false;
                        return false;
                    }
                }
                try {
                    if (fi7Var.b5()) {
                        String W0 = fi7Var.W0();
                        if (W0 == null || fi7Var.P0() < 300.0d) {
                            fi7Var5 = fi7Var;
                        } else {
                            float f3 = a.b.getSharedPreferences("media_saved_pos", 0).getFloat(W0, -1.0f);
                            if (f3 <= 0.0f || f3 >= 0.99f) {
                                fi7Var6 = fi7Var;
                            } else {
                                this.x0 = f3;
                                fi7 fi7Var10 = fi7Var;
                                fi7Var10.b0 = f3;
                                fi7Var6 = fi7Var10;
                            }
                            this.r0 = W0;
                            fi7Var5 = fi7Var6;
                        }
                        if (Math.abs(this.t0 - 1.0f) > 0.001f) {
                            this.m0.u0(Math.round(this.t0 * 10.0f) / 10.0f);
                        }
                        this.H0 = null;
                        fi7Var4 = fi7Var5;
                        if (!z7) {
                            m();
                            fi7Var4 = fi7Var5;
                        }
                    } else {
                        fi7Var3 = fi7Var;
                        try {
                            this.H0 = y20.a(O);
                        } catch (Exception e5) {
                            tk4.f(e5);
                        }
                        String W02 = fi7Var3.W0();
                        fi7Var4 = fi7Var3;
                        if (!TextUtils.isEmpty(W02)) {
                            double P0 = fi7Var3.P0();
                            fi7Var4 = fi7Var3;
                            if (P0 >= 600.0d) {
                                float f4 = a.b.getSharedPreferences("media_saved_pos", 0).getFloat(W02, -1.0f);
                                if (f4 > 0.0f && f4 < 0.999f) {
                                    this.x0 = f4;
                                    fi7Var3.b0 = f4;
                                }
                                this.r0 = W02;
                                fi7Var4 = fi7Var3;
                                if (Math.abs(this.u0 - 1.0f) > 0.001f) {
                                    this.m0.u0(Math.round(this.u0 * 10.0f) / 10.0f);
                                    fi7Var4 = fi7Var3;
                                }
                            }
                        }
                    }
                    float f5 = fi7Var4.c0;
                    if (f5 >= 0.0f) {
                        this.x0 = f5;
                        fi7Var4.b0 = f5;
                        fi7Var4.c0 = -1.0f;
                    }
                    if (!fi7Var4.U3() || fi7Var4.I0() == null || km3.B(fi7Var4.D0())) {
                        x17 x17Var3 = this.A0;
                        if (x17Var3 != null) {
                            x17Var3.a();
                            this.A0 = null;
                        }
                    } else {
                        x17 x17Var4 = this.A0;
                        if (x17Var4 != null) {
                            if (x17Var4.a != fi7Var4.K1) {
                                x17Var4.a();
                            }
                            TLRPC.Document I03 = fi7Var4.I0();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_inputDocument.id = I03.id;
                            tL_inputDocument.access_hash = I03.access_hash;
                            bArr = I03.file_reference;
                            tL_inputDocument.file_reference = bArr;
                            if (bArr == null) {
                                tL_inputDocument.file_reference = new byte[0];
                            }
                            this.A0.e(tL_inputDocument);
                        }
                        this.A0 = new x17(fi7Var4.K1);
                        TLRPC.Document I032 = fi7Var4.I0();
                        TLRPC.TL_inputDocument tL_inputDocument2 = new TLRPC.TL_inputDocument();
                        tL_inputDocument2.id = I032.id;
                        tL_inputDocument2.access_hash = I032.access_hash;
                        bArr = I032.file_reference;
                        tL_inputDocument2.file_reference = bArr;
                        if (bArr == null) {
                        }
                        this.A0.e(tL_inputDocument2);
                    }
                    ae4 ae4Var = this.m0.d;
                    if (ae4Var != null && (x17Var = this.A0) != null) {
                        ae4Var.y(new nd4(x17Var, ae4Var, (byte) 1));
                    }
                    this.m0.w0(this.P ? 0 : 3);
                    this.m0.g0();
                    if (fi7Var4.b5()) {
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
                    fi7Var2 = fi7Var4;
                } catch (Exception e6) {
                    e = e6;
                    tk4.f(e);
                    j38 f22 = j38.f(fi7Var3.K1);
                    fi7 fi7Var92 = this.y0;
                    f22.k(i2, Integer.valueOf(fi7Var92 == null ? fi7Var92.i1() : 0));
                    if (this.m0 != null) {
                    }
                }
            } catch (Exception e7) {
                e = e7;
                fi7Var3 = fi7Var;
            }
        }
        d(fi7Var);
        l0();
        this.k0 = false;
        this.y0 = fi7Var2;
        if (!yxa.k(true)) {
            v0(this.s);
        }
        if (!a.x && (wakeLock = this.d) != null && !wakeLock.isHeld() && !this.y0.b5()) {
            this.y0.s4();
        }
        u0(this.y0);
        j38.f(fi7Var2.K1).k(j38.j2, fi7Var2, fi7Var7);
        m2d m2dVar6 = this.I0;
        if (m2dVar6 != null) {
            try {
                if (this.y0.b0 != 0.0f) {
                    long U = m2dVar6.U();
                    if (U == -9223372036854775807L) {
                        U = ((long) this.y0.P0()) * 1000;
                    }
                    fi7 fi7Var11 = this.y0;
                    int i6 = (int) (U * fi7Var11.b0);
                    int i7 = fi7Var11.d0;
                    if (i7 != 0) {
                        fi7Var11.d0 = 0;
                        i6 = i7;
                    }
                    this.I0.o0(i6);
                }
            } catch (Exception e8) {
                fi7 fi7Var12 = this.y0;
                fi7Var12.b0 = 0.0f;
                fi7Var12.i0 = 0;
                j38.f(fi7Var2.K1).k(i, Integer.valueOf(this.y0.i1()), 0);
                tk4.f(e8);
            }
            this.I0.g0();
        } else {
            m2d m2dVar7 = this.m0;
            if (m2dVar7 != null) {
                try {
                    if (this.y0.b0 != 0.0f) {
                        long U2 = m2dVar7.U();
                        if (U2 == -9223372036854775807L) {
                            U2 = ((long) this.y0.P0()) * 1000;
                        }
                        long j2 = (int) (U2 * this.y0.b0);
                        this.m0.o0(j2);
                        if (!this.K1) {
                            hq.x(j2);
                        }
                    }
                } catch (Exception e9) {
                    this.y0.T5();
                    j38.f(fi7Var2.K1).k(i, Integer.valueOf(this.y0.i1()), 0);
                    tk4.f(e9);
                }
            }
        }
        if (b()) {
            try {
                a.b.startService(new Intent(a.b, (Class<?>) MusicPlayerService.class));
            } catch (Throwable th2) {
                tk4.f(th2);
            }
        } else {
            a.b.stopService(new Intent(a.b, (Class<?>) MusicPlayerService.class));
        }
        try {
            hq.b(1);
            if (!this.K1) {
                if (bm2.Q().U()) {
                    bm2.Q().a0(v());
                }
                hq.z(true);
            }
        } catch (Exception e10) {
            tk4.f(e10);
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
                fi7 fi7Var = (fi7) arrayList.get(i);
                if (this.y0 != null && !K(fi7Var)) {
                    this.y0.T5();
                }
                Q(fi7Var);
            }
        }
    }

    public final void S(boolean z) {
        int i;
        ArrayList arrayList = yxa.J0 ? this.X0 : this.V0;
        if (z && (((i = yxa.O0) == 2 || (i == 1 && arrayList.size() == 1)) && !this.Z0)) {
            l(false, false, false, false);
            int i2 = this.Y0;
            if (i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            fi7 fi7Var = (fi7) arrayList.get(this.Y0);
            fi7Var.b0 = 0.0f;
            fi7Var.i0 = 0;
            Q(fi7Var);
            return;
        }
        if (!C0(this.U0 != null ? !yxa.K0 : yxa.K0 ? 1 : -1, arrayList) || !z || yxa.O0 != 0 || this.Z0) {
            int i3 = this.Y0;
            if (i3 < 0 || i3 >= arrayList.size()) {
                return;
            }
            fi7 fi7Var2 = this.y0;
            if (fi7Var2 != null) {
                fi7Var2.T5();
            }
            this.F0 = true;
            Q((fi7) arrayList.get(this.Y0));
            return;
        }
        if (this.m0 != null) {
            x17 x17Var = this.A0;
            if (x17Var != null) {
                x17Var.a();
                this.A0 = null;
            }
            try {
                this.m0.l0();
            } catch (Exception e) {
                tk4.g(e, true);
            }
            this.m0 = null;
            l8c.N1(this.y0);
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
                tk4.g(e2, true);
            }
            cn.r(this.g1);
            ok4.I(this.y0.K1).c0(this.y0.I0(), true, false);
        }
        y0();
        this.k0 = true;
        fi7 fi7Var3 = this.y0;
        fi7Var3.b0 = 0.0f;
        fi7Var3.i0 = 0;
        j38.f(fi7Var3.K1).k(j38.g2, Integer.valueOf(this.y0.i1()), 0);
        j38.f(this.y0.K1).k(j38.i2, Integer.valueOf(this.y0.i1()));
    }

    public final void T() {
        int i;
        ArrayList arrayList = yxa.J0 ? this.X0 : this.V0;
        if (arrayList.isEmpty() || (i = this.Y0) < 0 || i >= arrayList.size()) {
            return;
        }
        fi7 fi7Var = (fi7) arrayList.get(this.Y0);
        if (fi7Var.i0 > 10) {
            f0(fi7Var, 0.0f);
            return;
        }
        C0(this.U0 != null ? !yxa.K0 : yxa.K0 ? -1 : 1, arrayList);
        if (this.Y0 < arrayList.size()) {
            this.F0 = true;
            Q((fi7) arrayList.get(this.Y0));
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
        yx1 yx1Var = this.s;
        fi7 fi7Var = yx1Var.q4;
        int classGuid = yx1Var.getClassGuid();
        yx1 yx1Var2 = this.s;
        pna e7 = yx1Var2 != null ? yx1Var2.e7() : null;
        yx1 yx1Var3 = this.s;
        long q7 = yx1Var3 != null ? yx1Var3.q7() : 0L;
        yx1 yx1Var4 = this.s;
        w0(currentAccount, a, null, fi7Var, null, classGuid, false, e7, q7, yx1Var4 != null ? yx1Var4.C5 : null);
    }

    public final boolean V() {
        e50 e50Var = this.E1;
        if (e50Var != null) {
            File file = (File) e50Var.b;
            Set set = n90.a;
            String absolutePath = file.getAbsolutePath();
            if (absolutePath != null) {
                n90.a.remove(absolutePath);
            }
            file.delete();
            X();
            return true;
        }
        m50 m50Var = this.z1;
        if (m50Var == null || !m50Var.b()) {
            return false;
        }
        this.z1 = null;
        if (!m50Var.a()) {
            m50Var.b.q();
            m50Var.i = true;
        }
        X();
        return true;
    }

    public final void W(boolean z) {
        boolean z2 = this.Z;
        n20 n20Var = this.a;
        if (!z) {
            if (z2) {
                h58.s0.abandonAudioFocus(n20Var);
                this.Z = false;
                return;
            }
            return;
        }
        if (!z2 && yxa.z0 && h58.s0.requestAudioFocus(n20Var, 3, 2) == 1) {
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
        fi7 fi7Var;
        d27 d27Var = this.M1;
        if (d27Var != null) {
            fi7 fi7Var2 = d27Var.a;
            this.M1 = null;
            ArrayList arrayList = yxa.J0 ? this.X0 : this.V0;
            if (arrayList != null && (i = this.Y0) >= 0 && i < arrayList.size() && (fi7Var = (fi7) arrayList.get(this.Y0)) != null && fi7.E0(fi7Var.k) == fi7.E0(fi7Var2.k) && fi7Var.i1() == fi7Var2.i1()) {
                this.F0 = false;
                float f = d27Var.b;
                fi7Var.c0 = f;
                fi7Var.b0 = f;
                fi7Var.d0 = d27Var.c;
                fi7Var.i0 = d27Var.d;
                Q(fi7Var);
                P(fi7Var, false);
                return true;
            }
        }
        return false;
    }

    public final void Z() {
        fi7 fi7Var;
        m2d m2dVar = this.m0;
        if (m2dVar == null || (fi7Var = this.y0) == null || this.k0) {
            return;
        }
        if (m2dVar.d == null || m2dVar.Q != 2) {
            m2dVar.g0();
        } else {
            l(false, false, false, false);
            Q(fi7Var);
        }
    }

    public final void a() {
        fi7 fi7Var;
        ArrayList arrayList = this.V0;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        ArrayList arrayList3 = this.X0;
        arrayList3.clear();
        int i = this.Y0;
        if (i < 0 || i >= arrayList.size()) {
            fi7Var = null;
        } else {
            fi7Var = (fi7) arrayList.get(this.Y0);
            arrayList2.remove(this.Y0);
        }
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            int nextInt = Utilities.b.nextInt(arrayList2.size());
            arrayList3.add((fi7) arrayList2.get(nextInt));
            arrayList2.remove(nextInt);
        }
        if (fi7Var != null) {
            arrayList3.add(fi7Var);
            this.Y0 = arrayList3.size() - 1;
        }
    }

    public final boolean b() {
        fi7 fi7Var = this.y0;
        if (fi7Var != null) {
            return ((!fi7Var.U3() && !fi7.d5(this.y0.k) && !this.y0.s4()) || this.y0.e5() || this.y0.r4()) ? false : true;
        }
        return false;
    }

    public final void c(fi7 fi7Var) {
        if (fi7Var == null || this.f0.isEmpty()) {
            return;
        }
        for (int i = 0; i < this.f0.size(); i++) {
            f27 f27Var = (f27) this.f0.get(i);
            fi7 fi7Var2 = f27Var.a;
            if (fi7Var2.U(fi7Var) && fi7Var2.K1 == fi7Var.K1) {
                if (i == 0) {
                    synchronized (this.b) {
                        f27Var.b.W = true;
                    }
                    return;
                } else {
                    this.d0.remove((f27) this.f0.remove(i));
                    e(true);
                    return;
                }
            }
        }
    }

    public final void d(fi7 fi7Var) {
        int requestAudioFocus;
        byte b = (fi7.d5(fi7Var.k) || fi7Var.s4()) ? this.P ? (byte) 3 : (byte) 2 : (byte) 1;
        if (this.Y != b) {
            this.Y = b;
            if (b == 3) {
                requestAudioFocus = h58.s0.requestAudioFocus(this, 0, 1);
            } else {
                requestAudioFocus = h58.s0.requestAudioFocus(this, 3, (b != 2 || yxa.A0) ? 1 : 3);
            }
            if (requestAudioFocus == 1) {
                this.b0 = (byte) 2;
            }
        }
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kq7 kq7Var;
        fi7 fi7Var;
        ArrayList arrayList;
        int indexOf;
        int i3 = 0;
        if (i == j38.a2 || i == j38.T1) {
            String str = (String) objArr[0];
            fi7 fi7Var2 = this.y0;
            if (fi7Var2 != null && fi7Var2.K1 == i2 && ok4.t(null, fi7Var2.I0()).equals(str)) {
                if (this.E0) {
                    this.F0 = true;
                    Q(this.y0);
                    return;
                } else {
                    if (this.H0 == null) {
                        try {
                            ok4.I(hwc.w0);
                            this.H0 = y20.a(ok4.P(this.y0.k, false, true));
                            return;
                        } catch (Exception e) {
                            tk4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
            }
            return;
        }
        if (i == j38.v) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            long longValue = ((Long) objArr[1]).longValue();
            ArrayList arrayList2 = (ArrayList) objArr[0];
            fi7 fi7Var3 = this.y0;
            if (fi7Var3 != null && longValue == fi7Var3.k.peer_id.channel_id && arrayList2.contains(Integer.valueOf(fi7Var3.i1()))) {
                l(true, true, false, false);
            }
            ArrayList arrayList3 = this.i0;
            if (arrayList3 == null || arrayList3.isEmpty() || longValue != ((fi7) this.i0.get(0)).k.peer_id.channel_id) {
                return;
            }
            while (i3 < arrayList2.size()) {
                Integer num = (Integer) arrayList2.get(i3);
                fi7 fi7Var4 = (fi7) this.j0.get(num.intValue());
                this.j0.remove(num.intValue());
                if (fi7Var4 != null) {
                    this.i0.remove(fi7Var4);
                }
                i3++;
            }
            return;
        }
        if (i == j38.g0) {
            long longValue2 = ((Long) objArr[0]).longValue();
            fi7 fi7Var5 = this.y0;
            if (fi7Var5 == null || fi7.E0(fi7Var5.k) != longValue2) {
                return;
            }
            l(false, true, false, false);
            return;
        }
        int i4 = j38.M0;
        int[] iArr = this.f1;
        HashMap hashMap = this.W0;
        ArrayList arrayList4 = this.V0;
        if (i == i4) {
            long longValue3 = ((Long) objArr[0]).longValue();
            long longValue4 = ((Long) objArr[3]).longValue();
            fi7 fi7Var6 = this.y0;
            if (fi7Var6 != null && fi7Var6.U3() && fi7.E0(this.y0.k) == longValue3 && this.e1 == longValue4 && !this.y0.r1) {
                ArrayList arrayList5 = (ArrayList) objArr[1];
                ArrayList arrayList6 = (ArrayList) objArr[2];
                arrayList4.addAll(0, arrayList5);
                arrayList4.addAll(arrayList6);
                int size = arrayList4.size();
                for (int i5 = 0; i5 < size; i5++) {
                    fi7 fi7Var7 = (fi7) arrayList4.get(i5);
                    hashMap.put(Integer.valueOf(fi7Var7.i1()), fi7Var7);
                    iArr[0] = Math.min(iArr[0], fi7Var7.i1());
                }
                s0();
                if (yxa.J0) {
                    a();
                } else {
                    fi7 fi7Var8 = this.y0;
                    if (fi7Var8 != null && (indexOf = arrayList4.indexOf(fi7Var8)) >= 0) {
                        this.Y0 = indexOf;
                    }
                }
                this.d1 = ConnectionsManager.generateClassGuid();
                return;
            }
            return;
        }
        int i6 = j38.X;
        int i7 = j38.N0;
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
                fi7 fi7Var9 = (fi7) arrayList7.get(i9);
                if (!fi7Var9.e5() && !hashMap.containsKey(Integer.valueOf(fi7Var9.i1()))) {
                    i8++;
                    arrayList4.add(0, fi7Var9);
                    hashMap.put(Integer.valueOf(fi7Var9.i1()), fi7Var9);
                    iArr[c] = Math.min(iArr[c], fi7Var9.i1());
                }
            }
            s0();
            int indexOf2 = arrayList4.indexOf(this.y0);
            if (indexOf2 >= 0) {
                this.Y0 = indexOf2;
            }
            this.b1 = false;
            if (yxa.J0) {
                a();
            }
            if (i8 != 0) {
                j38.f(this.y0.K1).k(i7, Integer.valueOf(i8));
                return;
            }
            return;
        }
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue() || (arrayList = this.i0) == null || arrayList.isEmpty() || ((Long) objArr[0]).longValue() != fi7.E0(((fi7) this.i0.get(0)).k)) {
                return;
            }
            ArrayList arrayList8 = (ArrayList) objArr[1];
            while (i3 < arrayList8.size()) {
                fi7 fi7Var10 = (fi7) arrayList8.get(i3);
                if ((fi7.d5(fi7Var10.k) || fi7Var10.s4()) && !fi7Var10.e5() && !fi7Var10.r4() && (!this.h0 || (fi7Var10.k.media_unread && !fi7Var10.Z3()))) {
                    this.i0.add(fi7Var10);
                    this.j0.put(fi7Var10.i1(), fi7Var10);
                }
                i3++;
            }
            return;
        }
        if (i == j38.Q4) {
            m2d m2dVar = (m2d) objArr[0];
            if (this.I0 == m2dVar || this.m0 == m2dVar) {
                return;
            }
            fi7 fi7Var11 = this.y0;
            if (fi7Var11 != null && H(fi7Var11) && !G() && (fi7Var11.U3() || fi7.d5(fi7Var11.k))) {
                this.l0 = true;
            }
            P(fi7Var11, true);
            return;
        }
        if (i == j38.a4 && (kq7Var = this.U0) != null && objArr[0] == kq7Var) {
            int size2 = kq7Var.c.size() - arrayList4.size();
            arrayList4.clear();
            arrayList4.addAll(this.U0.c);
            s0();
            if (yxa.J0) {
                a();
            } else {
                fi7 fi7Var12 = this.y0;
                if (fi7Var12 != null) {
                    int indexOf3 = arrayList4.indexOf(fi7Var12);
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
                            Q((fi7) arrayList4.get(0));
                        }
                    }
                }
            }
            if (size2 == 0 || (fi7Var = this.y0) == null) {
                return;
            }
            j38.f(fi7Var.K1).k(i7, Integer.valueOf(size2));
        }
    }

    public final void e(boolean z) {
        f27 f27Var;
        if (this.d0.isEmpty()) {
            f27Var = null;
            this.e0 = null;
        } else {
            f27Var = (f27) this.d0.get(0);
            this.e0 = f27Var;
        }
        if (f27Var != null || z) {
            if (VideoEncodingService.e == null) {
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) VideoEncodingService.class));
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            }
            if (z) {
                f27 f27Var2 = x().e0;
                VideoEncodingService videoEncodingService = VideoEncodingService.e;
                if (videoEncodingService.b != f27Var2) {
                    if (f27Var2 != null) {
                        videoEncodingService.a(f27Var2);
                    } else {
                        videoEncodingService.stopSelf();
                    }
                }
            }
        }
    }

    public final boolean e0(fi7 fi7Var, boolean z, boolean z2, boolean z3) {
        n0d n0dVar = fi7Var != null ? fi7Var.r0 : null;
        if (fi7Var != null && n0dVar != null) {
            ArrayList arrayList = this.f0;
            if (z) {
                if (arrayList.isEmpty()) {
                    new File(fi7Var.k.attachPath).delete();
                }
            }
            f27 f27Var = new f27();
            f27Var.a = fi7Var;
            f27Var.c = fi7Var.K1;
            f27Var.b = n0dVar;
            f27Var.d = z3;
            arrayList.add(f27Var);
            if (z2) {
                this.d0.add(f27Var);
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
        ix3 q = ix3.q(i);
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
        ArrayList arrayList = yxa.J0 ? this.X0 : this.V0;
        if (arrayList == null || arrayList.size() < 2) {
            return;
        }
        boolean z = this.U0 != null ? !yxa.K0 : yxa.K0;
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
        fi7 fi7Var = (fi7) arrayList.get(i2);
        File file = null;
        if (!TextUtils.isEmpty(fi7Var.k.attachPath)) {
            File file2 = new File(fi7Var.k.attachPath);
            if (file2.exists()) {
                file = file2;
            }
        }
        if (file != null) {
            P = file;
        } else {
            ok4.I(i);
            P = ok4.P(fi7Var.k, false, true);
        }
        P.exists();
        if (P == file || P.exists() || !fi7Var.U3()) {
            return;
        }
        ok4.I(i).a0(fi7Var.I0(), fi7Var, 0, fi7.f6(fi7Var.k) ? 2 : 0);
    }

    public final void f0(fi7 fi7Var, float f) {
        fi7 fi7Var2 = this.y0;
        if ((this.m0 == null && this.I0 == null) || fi7Var == null || fi7Var2 == null || !K(fi7Var)) {
            return;
        }
        try {
            m2d m2dVar = this.m0;
            if (m2dVar != null) {
                long U = m2dVar.U();
                if (U == -9223372036854775807L) {
                    this.x0 = f;
                } else {
                    fi7Var2.b0 = f;
                    long j = (int) (U * f);
                    this.m0.p0(j, false);
                    fi7Var2.e0 = j;
                    if (!this.K1) {
                        hq.x(j);
                    }
                }
            } else {
                m2d m2dVar2 = this.I0;
                if (m2dVar2 != null) {
                    m2dVar2.o0((long) (m2dVar2.U() * f));
                    if (!this.K1) {
                        hq.x((long) (this.I0.U() * f));
                    }
                }
            }
            j38.f(fi7Var.K1).k(j38.k2, Integer.valueOf(fi7Var2.i1()), Float.valueOf(f));
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void g(int i) {
        File P;
        ArrayList arrayList = this.i0;
        if (arrayList != null) {
            if (arrayList.size() >= 2) {
                fi7 fi7Var = (fi7) this.i0.get(1);
                String str = fi7Var.k.attachPath;
                File file = null;
                if (str != null && str.length() > 0) {
                    File file2 = new File(fi7Var.k.attachPath);
                    if (file2.exists()) {
                        file = file2;
                    }
                }
                if (file != null) {
                    P = file;
                } else {
                    ok4.I(i);
                    P = ok4.P(fi7Var.k, false, true);
                }
                P.exists();
                if (P == file || P.exists()) {
                    return;
                }
                ok4.I(i).a0(fi7Var.I0(), fi7Var, 0, fi7.f6(fi7Var.k) ? 2 : 0);
            }
        }
    }

    public final void g0(fi7 fi7Var, long j) {
        long j2;
        fi7 fi7Var2 = this.y0;
        if ((this.m0 == null && this.I0 == null) || fi7Var == null) {
            return;
        }
        int i = fi7Var.K1;
        if (fi7Var2 == null || !K(fi7Var)) {
            return;
        }
        try {
            m2d m2dVar = this.m0;
            if (m2dVar != null) {
                j2 = m2dVar.U();
                if (j2 != -9223372036854775807L) {
                    fi7Var2.b0 = Utilities.l(j / j2);
                }
                this.m0.p0(j, false);
                fi7Var2.e0 = j;
                fi7Var2.i0 = (int) (j / 1000);
                if (!this.K1) {
                    hq.x(j);
                }
            } else {
                m2d m2dVar2 = this.I0;
                if (m2dVar2 != null) {
                    j2 = m2dVar2.U();
                    this.I0.o0(j);
                    if (!this.K1) {
                        hq.x(j);
                    }
                } else {
                    j2 = 1;
                }
            }
            if (j2 != 0) {
                j38.f(i).k(j38.k2, Integer.valueOf(fi7Var2.i1()), Float.valueOf(Utilities.l(j / j2)));
                if (this.k0) {
                    j38.f(i).k(j38.g2, Integer.valueOf(fi7Var2.i1()), Float.valueOf(fi7Var2.b0));
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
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
            cn.r(this.A1);
            this.A1 = null;
        }
        boolean a = (z || this.z1 == null) ? false : this.z1.a();
        if (!a && this.z1 != null) {
            m50 m50Var = this.z1;
            m50Var.h = false;
            m50Var.b.b();
        }
        if (a && (file = this.k1) != null) {
            Set set = n90.a;
            String absolutePath = file.getAbsolutePath();
            if (absolutePath != null) {
                n90.a.remove(absolutePath);
            }
        }
        s(!z);
    }

    public final void i0(boolean z) {
        if (this.P0 == null || this.I0 == null) {
            return;
        }
        f6a f6aVar = this.L0;
        if (!z) {
            if (f6aVar == null) {
                r0(u());
            }
            if (this.L0 == null || this.P0.getParent() == null) {
                return;
            }
            E();
            this.R0.removeView(this.P0);
            return;
        }
        Bitmap d = f6aVar != null ? f6aVar.a.d() : null;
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
                this.P0.addView(this.M0, mgf.c(-1.0f, -1));
            }
            f6a f6aVar2 = this.L0;
            if (f6aVar2 != null) {
                this.L0 = null;
                f6aVar2.b();
            }
        }
    }

    public final void j() {
        l(true, true, false, false);
        this.H0 = null;
        this.F0 = false;
        for (int i = 0; i < 4; i++) {
            ix3 q = ix3.q(i);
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
        boolean z = yxa.J0;
        if (i == 2) {
            yxa.J0 = true;
            yxa.K0 = false;
        } else if (i == 1) {
            yxa.K0 = true;
            yxa.J0 = false;
        } else {
            yxa.K0 = false;
            yxa.J0 = false;
        }
        MediaController x = x();
        fi7 fi7Var = x.y0;
        if (fi7Var != null && fi7Var.U3()) {
            x.f(x.y0.K1);
        }
        SharedPreferences.Editor edit = pq7.f1().edit();
        edit.putBoolean("shuffleMusic", yxa.J0);
        edit.putBoolean("playOrderReversed", yxa.K0);
        edit.apply();
        boolean z2 = yxa.J0;
        if (z != z2) {
            if (z2) {
                a();
                return;
            }
            fi7 fi7Var2 = this.y0;
            if (fi7Var2 != null) {
                int indexOf = this.V0.indexOf(fi7Var2);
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
                fi7 fi7Var = this.y0;
                cn.h3(new ev(this, fi7Var, fi7Var.b0, (byte) 1), 50L);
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
        m2d m2dVar = this.m0;
        if (m2dVar != null) {
            m2dVar.u0(Math.round(f * 10.0f) / 10.0f);
        } else {
            m2d m2dVar2 = this.I0;
            if (m2dVar2 != null) {
                m2dVar2.u0(Math.round(f * 10.0f) / 10.0f);
            }
        }
        SharedPreferences.Editor putFloat = pq7.f1().edit().putFloat(z ? "musicPlaybackSpeed" : "playbackSpeed", f);
        if (z) {
            f2 = this.w0;
            str = "fastMusicPlaybackSpeed";
        } else {
            f2 = this.v0;
            str = "fastPlaybackSpeed";
        }
        putFloat.putFloat(str, f2).commit();
        j38.e().k(j38.S4, new Object[0]);
        if (this.K1) {
            return;
        }
        hq.B(f);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0255  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        f6a f6aVar;
        fi7 fi7Var;
        int i = j38.l2;
        if (z2 && Y()) {
            return;
        }
        boolean z6 = false;
        if (this.m0 != null) {
            x17 x17Var = this.A0;
            if (x17Var != null) {
                x17Var.a();
                this.A0 = null;
            }
            ValueAnimator valueAnimator = this.H1;
            if (valueAnimator != null) {
                valueAnimator.removeAllUpdateListeners();
                this.H1.cancel();
            }
            if (hq.w() || !this.m0.c0() || (fi7Var = this.y0) == null || fi7.d5(fi7Var.k)) {
                try {
                    this.m0.l0();
                } catch (Exception e) {
                    tk4.g(e, true);
                }
            } else {
                m2d m2dVar = this.m0;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.G1, 0.0f);
                ofFloat.addUpdateListener(new gm(this, m2dVar, (byte) 20));
                ofFloat.addListener(new so4((Object) m2dVar, (byte) 26));
                ofFloat.setDuration(300L);
                ofFloat.start();
            }
            this.m0 = null;
            l8c.N1(this.y0);
        } else if (this.I0 != null) {
            E();
            this.P0 = null;
            this.R0 = null;
            this.T0 = false;
            this.Q0 = false;
            this.K0 = null;
            this.z0 = null;
            if (z4) {
                PhotoViewer.r0().V2 = this.I0;
                fi7 fi7Var2 = this.y0;
                this.z0 = fi7Var2;
                j38.f(fi7Var2.K1).k(i, this.y0, Boolean.TRUE);
            } else {
                long S = this.I0.S();
                fi7 fi7Var3 = this.y0;
                if (fi7Var3 != null && fi7.X4(fi7Var3.k) && S > 0) {
                    fi7 fi7Var4 = this.y0;
                    fi7Var4.d0 = (int) S;
                    j38.f(fi7Var4.K1).k(i, this.y0, Boolean.FALSE);
                }
                this.I0.l0();
                this.I0 = null;
            }
            try {
                this.N0.getWindow().clearFlags(128);
            } catch (Exception e2) {
                tk4.g(e2, true);
            }
            if (this.y0 != null && !z4) {
                cn.r(this.g1);
                ok4.I(this.y0.K1).c0(this.y0.I0(), true, false);
            }
        }
        y0();
        this.k0 = false;
        fi7 fi7Var5 = this.y0;
        if (fi7Var5 != null) {
            if (this.E0) {
                ok4.I(fi7Var5.K1).g(this.y0.I0());
            }
            fi7 fi7Var6 = this.y0;
            if (z) {
                fi7Var6.T5();
                j38.f(fi7Var6.K1).k(j38.g2, Integer.valueOf(this.y0.i1()), 0);
            }
            this.y0 = null;
            this.E0 = false;
            if (z) {
                h58.s0.abandonAudioFocus(this);
                this.Y = (byte) 0;
                ArrayList arrayList = this.i0;
                int i2 = -1;
                if (arrayList != null) {
                    if (!z3 || (i2 = arrayList.indexOf(fi7Var6)) < 0) {
                        this.i0 = null;
                        this.j0 = null;
                    } else {
                        this.i0.remove(i2);
                        this.j0.remove(fi7Var6.i1());
                        if (this.i0.isEmpty()) {
                            this.i0 = null;
                            this.j0 = null;
                        }
                    }
                }
                ArrayList arrayList2 = this.i0;
                if (arrayList2 == null || i2 >= arrayList2.size()) {
                    if ((fi7.d5(fi7Var6.k) || fi7Var6.s4()) && fi7Var6.i1() != 0 && this.P && this.s != null && this.R && yxa.k(true)) {
                        this.r = true;
                        int currentAccount = this.s.getCurrentAccount();
                        long a = this.s.a();
                        yx1 yx1Var = this.s;
                        fi7 fi7Var7 = yx1Var.q4;
                        int classGuid = yx1Var.getClassGuid();
                        yx1 yx1Var2 = this.s;
                        pna e7 = yx1Var2 != null ? yx1Var2.e7() : null;
                        yx1 yx1Var3 = this.s;
                        long q7 = yx1Var3 != null ? yx1Var3.q7() : 0L;
                        yx1 yx1Var4 = this.s;
                        w0(currentAccount, a, null, fi7Var7, null, classGuid, false, e7, q7, yx1Var4 != null ? yx1Var4.C5 : null);
                        this.S = true;
                    }
                    z5 = false;
                    j38.f(fi7Var6.K1).k(j38.h2, Integer.valueOf(fi7Var6.i1()), Boolean.valueOf(z2));
                    f6a f6aVar2 = this.L0;
                    if (f6aVar2 != null) {
                        this.L0 = null;
                        f6aVar2.a.b();
                    }
                } else {
                    fi7 fi7Var8 = (fi7) this.i0.get(i2);
                    Q(fi7Var8);
                    if (!fi7Var8.s4() && (f6aVar = this.L0) != null) {
                        this.L0 = null;
                        f6aVar.a.b();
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
        if (!z6 && z3 && !yxa.k(true)) {
            yx1 yx1Var5 = this.s;
            z0(yx1Var5, z5, z5);
            this.s = yx1Var5;
        }
        if (!z2 || hq.f() == null) {
            return;
        }
        try {
            ng1 c = ng1.c(hq.f());
            if (c != null) {
                c.b().b(true);
            }
        } catch (Exception e3) {
            tk4.g(e3, true);
        }
    }

    public final void l0() {
        try {
            float f = this.b0 != 1 ? 1.0f : 0.2f;
            m2d m2dVar = this.m0;
            if (m2dVar != null) {
                m2dVar.B0(hq.w() ? 0.0f : f * this.G1);
                return;
            }
            m2d m2dVar2 = this.I0;
            if (m2dVar2 != null) {
                if (hq.w()) {
                    f = 0.0f;
                }
                m2dVar2.B0(f);
            }
        } catch (Exception e) {
            tk4.g(e, true);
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

    public final boolean m0(ArrayList arrayList, fi7 fi7Var, long j, boolean z, b27 b27Var, long j2) {
        HashMap hashMap;
        fi7 fi7Var2 = this.y0;
        ArrayList arrayList2 = this.V0;
        if (fi7Var2 == fi7Var) {
            int indexOf = arrayList2.indexOf(fi7Var);
            if (indexOf >= 0) {
                this.Y0 = indexOf;
            }
            return Q(fi7Var);
        }
        this.Z0 = !z;
        this.c1 = j;
        this.F0 = !arrayList2.isEmpty();
        m();
        this.G0 = b27Var;
        this.e1 = j2;
        boolean z2 = false;
        if (!arrayList.isEmpty() && km3.B(fi7.E0(((fi7) arrayList.get(0)).k))) {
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
            fi7 fi7Var3 = (fi7) arrayList.get(size);
            if (fi7Var3.U3()) {
                int i1 = fi7Var3.i1();
                if (i1 > 0 || z2) {
                    i = Math.min(i, i1);
                    i2 = Math.max(i2, i1);
                }
                arrayList2.add(fi7Var3);
                hashMap.put(Integer.valueOf(i1), fi7Var3);
            }
            size--;
        }
        s0();
        int indexOf2 = arrayList2.indexOf(fi7Var);
        this.Y0 = indexOf2;
        if (indexOf2 == -1) {
            m();
            this.Y0 = arrayList2.size();
            arrayList2.add(fi7Var);
            hashMap.put(Integer.valueOf(fi7Var.i1()), fi7Var);
        }
        if (fi7Var.U3() && !fi7Var.r1) {
            if (yxa.J0) {
                a();
            }
            if (z) {
                if (this.G0 == null) {
                    final x57 e0 = x57.e0(fi7Var.K1);
                    final long E0 = fi7.E0(fi7Var.k);
                    final long j3 = this.e1;
                    final long j4 = i;
                    final long j5 = i2;
                    e0.getMessagesStorage().a.b(new Runnable() { // from class: a57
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
                            a57 a57Var = this;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = new ArrayList();
                            int i3 = 0;
                            while (true) {
                                x57 x57Var = x57.this;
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
                                        SQLiteDatabase sQLiteDatabase = x57Var.getMessagesStorage().b;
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
                                        tk4.g(e, true);
                                        cn.g3(new f55(x57Var, j7, arrayList3, arrayList5, j6));
                                    }
                                } else {
                                    arrayList3 = arrayList4;
                                    if (i4 == 0) {
                                        if (km3.B(j7)) {
                                            SQLiteDatabase sQLiteDatabase2 = x57Var.getMessagesStorage().b;
                                            Locale locale2 = Locale.US;
                                            sQLiteCursor2 = sQLiteDatabase2.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j7 + " AND +mid > " + j8 + " AND type = 4 ORDER BY date DESC, mid DESC LIMIT 1000", new Object[0]);
                                        } else {
                                            SQLiteDatabase sQLiteDatabase3 = x57Var.getMessagesStorage().b;
                                            Locale locale3 = Locale.US;
                                            sQLiteCursor2 = sQLiteDatabase3.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j7 + " AND +mid < " + j8 + " AND type = 4 ORDER BY date DESC, mid DESC LIMIT 1000", new Object[0]);
                                        }
                                    } else if (km3.B(j7)) {
                                        SQLiteDatabase sQLiteDatabase4 = x57Var.getMessagesStorage().b;
                                        Locale locale4 = Locale.US;
                                        r1 = 0;
                                        sQLiteCursor = sQLiteDatabase4.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j7 + " AND +mid < " + j9 + " AND type = 4 ORDER BY date DESC, mid DESC LIMIT 1000", new Object[0]);
                                        while (sQLiteCursor.next()) {
                                            try {
                                                NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(r1);
                                                if (byteBufferValue != 0) {
                                                    TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r1), r1);
                                                    TLdeserialize.readAttachPath(byteBufferValue, x57Var.getUserConfig().n);
                                                    byteBufferValue.reuse();
                                                    if (fi7.W3(TLdeserialize)) {
                                                        TLdeserialize.id = sQLiteCursor.intValue(1);
                                                        TLdeserialize.dialog_id = j7;
                                                        z3 = false;
                                                        arrayList6.add(0, new fi7(x57Var.currentAccount, TLdeserialize, false, true));
                                                    } else {
                                                        z3 = false;
                                                    }
                                                } else {
                                                    z3 = r1;
                                                }
                                                r1 = z3;
                                            } catch (Exception e2) {
                                                e = e2;
                                                tk4.g(e, true);
                                                cn.g3(new f55(x57Var, j7, arrayList3, arrayList5, j6));
                                            }
                                        }
                                        sQLiteCursor.dispose();
                                        i3 = i4 + 1;
                                        a57Var = this;
                                        arrayList4 = arrayList3;
                                    } else {
                                        SQLiteDatabase sQLiteDatabase5 = x57Var.getMessagesStorage().b;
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
                                a57Var = this;
                                arrayList4 = arrayList3;
                                cn.g3(new f55(x57Var, j7, arrayList3, arrayList5, j6));
                            }
                            arrayList3 = arrayList4;
                            cn.g3(new f55(x57Var, j7, arrayList3, arrayList5, j6));
                        }
                    });
                } else {
                    this.d1 = ConnectionsManager.generateClassGuid();
                }
            }
        }
        return Q(fi7Var);
    }

    public final void n(e50 e50Var) {
        TLRPC.TL_document tL_document;
        File file = (File) e50Var.b;
        this.k1 = file;
        long j = e50Var.a;
        this.l1 = j;
        byte[] bArr = (byte[]) e50Var.c;
        String str = null;
        E0(file, j, bArr == null ? null : (byte[]) bArr.clone());
        if (this.v1 == 3) {
            this.E1 = e50Var;
            if (this.z1 != null) {
                m50 m50Var = this.z1;
                m50Var.b.q();
                m50Var.i = true;
                this.z1 = null;
            }
            W(false);
            h0(false);
            return;
        }
        x57.e0(this.j1).F1(this.m1, this.n1, null);
        if (this.v1 == 1) {
            cqa f = cqa.f(this.h1, null, file.getAbsolutePath(), this.m1, this.q1, this.r1, null, null, null, null, this.w1, this.x1, 0, this.y1 ? Integer.MAX_VALUE : 0, null, null, false);
            f.T = this.o1;
            f.V = this.p1;
            f.H = this.s1;
            f.K = this.t1;
            f.S = 0L;
            y17 y17Var = this.L1;
            this.L1 = null;
            int i = this.j1;
            if (y17Var == null) {
                eqa.B(i).q0(f);
            } else {
                xf5 xf5Var = new xf5((Object) y17Var, (Object) f, i, (byte) 7);
                if (y17Var.a) {
                    xf5Var.run();
                } else {
                    y17Var.d = xf5Var;
                    cn.h3(new u46(y17Var, (byte) 27), 3000L);
                }
            }
        } else {
            this.L1 = null;
        }
        j38 f2 = j38.f(this.j1);
        int i2 = j38.t2;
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
        su4 su4Var;
        f6a f6aVar = this.L0;
        if (f6aVar == null || (su4Var = f6aVar.a.e) == null || su4Var.Q == z || su4Var.k == null) {
            return;
        }
        su4Var.Q = z;
        if (z) {
            su4Var.d();
        }
        AnimatorSet animatorSet = su4Var.R;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        su4Var.R = animatorSet2;
        animatorSet2.setDuration(150L);
        su4Var.R.setInterpolator(m93.f);
        su4Var.R.playTogether(ObjectAnimator.ofFloat(su4Var.k, (Property<ru4, Float>) View.ALPHA, z ? 0.0f : 1.0f), ObjectAnimator.ofFloat(su4Var.k, (Property<ru4, Float>) View.SCALE_X, z ? 0.8f : 1.0f), ObjectAnimator.ofFloat(su4Var.k, (Property<ru4, Float>) View.SCALE_Y, z ? 0.8f : 1.0f));
        su4Var.R.start();
    }

    public final void o0(TextureView textureView, iz izVar, FrameLayout frameLayout, boolean z) {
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
            this.Q0 = izVar != null && izVar.d;
            this.K0 = textureView;
            if (this.L0 == null) {
                this.I0.z0(textureView);
            }
            this.P0 = izVar;
            this.R0 = frameLayout;
            if (!this.T0 || izVar == null) {
                return;
            }
            izVar.a(this.S0, 0);
        }
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        cn.g3(new n53((Object) this, i, (byte) 22));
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
        fi7 fi7Var;
        if (this.T && VoIPService.getSharedInstance() == null) {
            if (sensorEvent.sensor.getType() == 8) {
                if (g41.a) {
                    tk4.b("proximity changed to " + sensorEvent.values[0] + " max value = " + sensorEvent.sensor.getMaximumRange());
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
                                boolean z5 = g41.a;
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
            boolean z6 = (this.B0 || this.y0 != null || !yxa.k(z) || !a.w || this.Q || !this.R || this.s == null || this.a0) ? false : z;
            boolean z7 = (yxa.k(false) && (fi7Var = this.y0) != null && (fi7.d5(fi7Var.k) || this.y0.s4())) ? z : false;
            boolean z8 = this.M;
            boolean z9 = (this.I == 6 || this.w || System.currentTimeMillis() - this.x < 60) ? z : false;
            boolean z10 = (this.P || this.r) ? z : false;
            boolean z11 = ((z9 || z10) && !t() && !VoIPService.isAnyKindOfCallActive() && (z6 || z7) && !PhotoViewer.r0().W0()) ? z : false;
            PowerManager.WakeLock wakeLock = this.d;
            if (wakeLock != null) {
                if (wakeLock.isHeld()) {
                    if (!z11) {
                        if (g41.a) {
                            tk4.b("wake lock releasing (proximityDetected=" + z8 + ", accelerometerDetected=" + z9 + ", alreadyPlaying=" + z10 + ")");
                        }
                        this.d.release();
                    }
                } else if (z11) {
                    if (g41.a) {
                        tk4.b("wake lock acquiring (proximityDetected=" + z8 + ", accelerometerDetected=" + z9 + ", alreadyPlaying=" + z10 + ")");
                    }
                    this.d.acquire();
                }
            }
            if (this.M) {
                if (z11) {
                    if (z6 && this.A1 == null) {
                        if (!this.r) {
                            if (g41.a) {
                                tk4.b("start record");
                            }
                            this.P = z;
                            if (!D()) {
                                yx1 yx1Var = this.s;
                                ArrayList arrayList2 = yx1Var.Q6;
                                lu1 lu1Var = yx1Var.e0;
                                if (lu1Var == null || !lu1Var.c1()) {
                                    int size = arrayList2.size() - 1;
                                    while (true) {
                                        if (size >= 0) {
                                            fi7 fi7Var2 = (fi7) arrayList2.get(size);
                                            if ((fi7.d5(fi7Var2.k) || fi7Var2.s4()) && fi7Var2.k.media_unread && !fi7Var2.Z3()) {
                                                MediaController x = x();
                                                if (x().Q(fi7Var2)) {
                                                    z3 = true;
                                                    arrayList = yx1Var.p6(fi7Var2, true);
                                                } else {
                                                    z3 = true;
                                                    arrayList = null;
                                                }
                                                x.q0(arrayList, z3);
                                            } else {
                                                size--;
                                            }
                                        } else if (yx1Var.getParentActivity() != null && yx1Var.getParentActivity().checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                            yx1Var.getParentActivity().requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 3);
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
                        if (g41.a) {
                            tk4.b("start listen");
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
                        if (g41.a) {
                            tk4.b("start listen by proximity only");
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
                    if (g41.a) {
                        tk4.b("stop record");
                    }
                    U(false);
                    this.r = false;
                    this.S = false;
                } else if (this.P) {
                    if (g41.a) {
                        tk4.b("stop listen");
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
        AudioManager audioManager = h58.s0;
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
                fi7 fi7Var = (fi7) this.i0.get(i);
                this.j0.put(fi7Var.i1(), fi7Var);
            }
        }
    }

    public final void r0(Bitmap bitmap) {
        if (this.I0 != null) {
            f6a f6aVar = this.L0;
            if (f6aVar != null) {
                f6aVar.a.e();
            } else {
                if (this.N0 == null) {
                    return;
                }
                f6a f6aVar2 = new f6a();
                lv8 lv8Var = f6aVar2.a;
                this.L0 = f6aVar2;
                try {
                    f6aVar2.b = lv8Var.i(this.N0, bitmap, true);
                } catch (Exception e) {
                    tk4.g(e, true);
                }
                if (f6aVar2.b == null) {
                    this.L0 = null;
                    lv8Var.b();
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
            m50 m50Var = this.z1;
            m50Var.b.q();
            m50Var.i = true;
            this.z1 = null;
        }
        if (!z && (file = this.k1) != null) {
            Set set = n90.a;
            String absolutePath = file.getAbsolutePath();
            if (absolutePath != null) {
                n90.a.remove(absolutePath);
            }
            this.k1.delete();
        }
        X();
        this.B0 = false;
        this.r = false;
        this.S = false;
    }

    public final void s0() {
        Collections.sort(this.V0, new jm6((byte) 4));
    }

    public final void t0(boolean z) {
        fi7 fi7Var = this.y0;
        if (fi7Var != null) {
            j38.f(fi7Var.K1).k(j38.v2, Boolean.valueOf(this.P));
            m2d m2dVar = this.I0;
            if (m2dVar != null) {
                m2dVar.w0(this.P ? 0 : 3);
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
            m2d m2dVar2 = this.m0;
            boolean z2 = m2dVar2 != null;
            fi7 fi7Var2 = this.y0;
            float f = fi7Var2.b0;
            int i = fi7Var2.j0;
            if (z || m2dVar2 == null || !m2dVar2.c0() || i * f > 1.0f) {
                fi7Var2.b0 = f;
            } else {
                fi7Var2.b0 = 0.0f;
            }
            l(false, true, false, false);
            Q(fi7Var2);
            if (z) {
                if (z2) {
                    cn.h3(new kt6((Object) this, (Object) fi7Var2, (byte) 17), 100L);
                } else {
                    P(fi7Var2, true);
                }
            }
        }
    }

    public final Bitmap u() {
        iz izVar;
        if (this.K0 != null && (izVar = this.P0) != null && izVar.getParent() != null && this.K0.isAvailable()) {
            try {
                return this.K0.getBitmap();
            } catch (Throwable th) {
                tk4.g(th, true);
            }
        }
        return null;
    }

    public final void u0(fi7 fi7Var) {
        synchronized (this.D0) {
            Timer timer = this.C0;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.C0 = null;
                } catch (Exception e) {
                    tk4.g(e, true);
                }
            }
            fi7Var.W0();
            Timer timer2 = new Timer();
            this.C0 = timer2;
            timer2.schedule(new g33(this, fi7Var, (byte) 2), 0L, 17L);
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
    /* JADX WARN: Type inference failed for: r2v4, types: [y20] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final gm2 v() {
        FileOutputStream fileOutputStream;
        dm2 dm2Var;
        dm2 dm2Var2;
        ?? r11;
        fi7 fi7Var = this.y0;
        FileOutputStream fileOutputStream2 = null;
        String str = null;
        if (fi7Var != null) {
            ?? r2 = 1;
            r2 = 1;
            String C1 = fi7Var.C1(true);
            String A1 = this.y0.A1(true);
            TLRPC.Document I0 = this.y0.I0();
            if (this.y0.s4() || fi7.X4(this.y0.k) || this.y0.U3()) {
                fi7 fi7Var2 = this.y0;
                File file = (!fi7Var2.y0 || fi7Var2.k == null) ? null : new File(this.y0.k.attachPath);
                if (file == null || !file.exists()) {
                    ok4.I(this.y0.K1);
                    file = ok4.P(this.y0.k, false, true);
                }
                if (file != null && file.exists()) {
                    String x1 = this.y0.x1();
                    Uri parse = Uri.parse("file://" + file.getAbsolutePath());
                    z67 z67Var = new z67(0);
                    y20 y20Var = this.H0;
                    if (y20Var != null) {
                        if (!TextUtils.isEmpty(y20Var.c)) {
                            z67Var.b("com.google.android.gms.cast.metadata.TITLE", this.H0.c);
                        }
                        if (!TextUtils.isEmpty(this.H0.d)) {
                            z67Var.b("com.google.android.gms.cast.metadata.ARTIST", this.H0.d);
                        }
                        if (!TextUtils.isEmpty(this.H0.f)) {
                            z67Var.b("com.google.android.gms.cast.metadata.ALBUM_TITLE", this.H0.f);
                        }
                        if (!TextUtils.isEmpty(this.H0.e)) {
                            z67Var.b("com.google.android.gms.cast.metadata.ALBUM_ARTIST", this.H0.e);
                        }
                        if (!TextUtils.isEmpty(this.H0.m)) {
                            z67Var.b("com.google.android.gms.cast.metadata.COMPOSER", this.H0.m);
                        }
                        short s = this.H0.k;
                        Bundle bundle = z67Var.b;
                        if (s != 0) {
                            r11 = "com.google.android.gms.cast.metadata.DISC_NUMBER";
                            z67.d(2, "com.google.android.gms.cast.metadata.DISC_NUMBER");
                            bundle.putInt("com.google.android.gms.cast.metadata.DISC_NUMBER", s);
                        }
                        short s2 = this.H0.j;
                        FileOutputStream fileOutputStream3 = r11;
                        if (s2 != 0) {
                            z67.d(2, "com.google.android.gms.cast.metadata.TRACK_NUMBER");
                            bundle.putInt("com.google.android.gms.cast.metadata.TRACK_NUMBER", s2);
                            fileOutputStream3 = "com.google.android.gms.cast.metadata.TRACK_NUMBER";
                        }
                        y20 y20Var2 = this.H0;
                        if (y20Var2.o != null) {
                            File file2 = y20Var2.q;
                            if (file2 == null || !file2.exists()) {
                                file2 = bsb.w(hwc.w0, "jpg");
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
                                                tk4.g(e, true);
                                                fileOutputStream3 = fileOutputStream;
                                            }
                                        } catch (Exception e2) {
                                            e = e2;
                                            tk4.g(e, true);
                                            if (fileOutputStream != null) {
                                                try {
                                                    fileOutputStream.close();
                                                } catch (Exception e3) {
                                                    tk4.g(e3, true);
                                                }
                                            }
                                            file2 = null;
                                            fileOutputStream3 = fileOutputStream;
                                            r2 = this.H0;
                                            r2.q = file2;
                                            if (file2 != null) {
                                                bb7 bb7Var = (bb7) bm2.Q().b;
                                                dm2Var = (dm2) bb7Var.b;
                                                if (dm2Var != null) {
                                                }
                                                str = "/file" + Utilities.c.nextLong();
                                                dm2Var2 = (dm2) bb7Var.b;
                                                if (dm2Var2 == null) {
                                                }
                                                dm2Var2.k(file2, str);
                                                z67Var.a.add(new lld(Uri.parse(dm2.i(dm2.h(), str)), 0, 0));
                                            }
                                            em2 em2Var = new em2(x1, parse, "/player_" + this.y0.i1());
                                            em2Var.e = C1;
                                            em2Var.f = A1;
                                            em2Var.h = z67Var;
                                            return new gm2(new fm2(em2Var));
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        fileOutputStream2 = fileOutputStream3;
                                        if (fileOutputStream2 != null) {
                                            try {
                                                fileOutputStream2.close();
                                            } catch (Exception e4) {
                                                tk4.g(e4, r2);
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
                                bb7 bb7Var2 = (bb7) bm2.Q().b;
                                dm2Var = (dm2) bb7Var2.b;
                                if (dm2Var != null) {
                                    Pair pair = dm2Var.i;
                                    if ((pair == null ? null : (File) pair.second) != null) {
                                        if (TextUtils.equals((pair == null ? null : (File) pair.second).getAbsolutePath(), file2.getAbsolutePath())) {
                                            Pair pair2 = ((dm2) bb7Var2.b).i;
                                            if (pair2 != null) {
                                                str = (String) pair2.first;
                                            }
                                            z67Var.a.add(new lld(Uri.parse(dm2.i(dm2.h(), str)), 0, 0));
                                        }
                                    }
                                }
                                str = "/file" + Utilities.c.nextLong();
                                dm2Var2 = (dm2) bb7Var2.b;
                                if (dm2Var2 == null) {
                                    dm2Var2 = new dm2();
                                    bb7Var2.b = dm2Var2;
                                }
                                dm2Var2.k(file2, str);
                                z67Var.a.add(new lld(Uri.parse(dm2.i(dm2.h(), str)), 0, 0));
                            }
                        }
                    }
                    em2 em2Var2 = new em2(x1, parse, "/player_" + this.y0.i1());
                    em2Var2.e = C1;
                    em2Var2.f = A1;
                    em2Var2.h = z67Var;
                    return new gm2(new fm2(em2Var2));
                }
            }
            m2d m2dVar = this.I0;
            if (m2dVar != null) {
                return m2dVar.Q(yz6.p(new StringBuilder(), I0 != null ? I0.id : this.y0.i1(), ""), C1, A1);
            }
            m2d m2dVar2 = this.m0;
            if (m2dVar2 != null) {
                return m2dVar2.Q(yz6.p(new StringBuilder(), I0 != null ? I0.id : this.y0.i1(), ""), C1, A1);
            }
        }
        return null;
    }

    public final void v0(yx1 yx1Var) {
        if (yx1Var != null) {
            if ((this.f == null && this.n == null) || this.e == null) {
                return;
            }
            if (!yxa.k(false)) {
                fi7 fi7Var = this.y0;
                if (fi7Var == null) {
                    return;
                }
                if (!fi7.d5(fi7Var.k) && !this.y0.s4()) {
                    return;
                }
            }
            this.s = yx1Var;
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
            Utilities.e.b(new d17(this, (byte) 3));
            this.T = true;
        }
    }

    public final void w0(int i, long j, fi7 fi7Var, fi7 fi7Var2, TL_stories.StoryItem storyItem, int i2, boolean z, pna pnaVar, long j2, uk7 uk7Var) {
        fi7 fi7Var3 = this.y0;
        boolean z2 = (fi7Var3 == null || !H(fi7Var3) || G()) ? false : true;
        this.B0 = z;
        W(true);
        try {
            this.O0.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (this.B1 && !V()) {
            cn.g3(new yx2(i, i2, (byte) 5));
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
        this.p1 = uk7Var;
        this.n1 = fi7Var2 == null ? 0L : fi7.i2(i, fi7Var2.k, false, false);
        this.q1 = fi7Var;
        this.r1 = fi7Var2;
        this.s1 = storyItem;
        this.t1 = pnaVar;
        this.k1 = null;
        this.l1 = 0L;
        this.v1 = (byte) 0;
        this.A1 = new e17(this, i, j, i2, (byte) 0);
        cn.h3(this.A1, z2 ? 500L : 50L);
    }

    public final void x0() {
        if (this.f0.isEmpty()) {
            return;
        }
        f27 f27Var = (f27) this.f0.get(0);
        n0d n0dVar = f27Var.b;
        synchronized (this.b) {
            if (n0dVar != null) {
                n0dVar.W = false;
            }
        }
        new Thread(new u46(f27Var, (byte) 28)).start();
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
                    tk4.g(e, true);
                }
            }
        }
    }

    public final long z(fi7 fi7Var) {
        fi7 fi7Var2 = this.y0;
        if ((this.m0 != null || this.I0 != null) && fi7Var != null && fi7Var2 != null && K(fi7Var)) {
            try {
                m2d m2dVar = this.m0;
                if (m2dVar != null) {
                    return m2dVar.S();
                }
                m2d m2dVar2 = this.I0;
                if (m2dVar2 != null) {
                    return m2dVar2.S();
                }
            } catch (Exception unused) {
            }
        }
        return -1L;
    }

    public final void z0(yx1 yx1Var, boolean z, boolean z2) {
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
        if ((this.f == null && this.n == null) || this.e == null || this.s != yx1Var) {
            return;
        }
        this.s = null;
        this.T = false;
        this.w = false;
        this.M = false;
        this.r = false;
        this.P = false;
        Utilities.e.b(new d17(this, b));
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
