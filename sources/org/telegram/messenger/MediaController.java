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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class MediaController implements AudioManager.OnAudioFocusChangeListener, r28, SensorEventListener {
    public static final ConcurrentHashMap N1 = new ConcurrentHashMap();
    public static volatile MediaController O1;
    public static long P1;
    public static boolean Q1;
    public i17 A0;
    public volatile p07 A1;
    public boolean B0;
    public boolean B1;
    public boolean C1;
    public boolean D1;
    public boolean E0;
    public e50 E1;
    public boolean F0;
    public d57 F1;
    public m17 G0;
    public float G1;
    public byte H;
    public y20 H0;
    public ValueAnimator H1;
    public int I;
    public a1d I0;
    public int J;
    public boolean J0;
    public rx J1;
    public long K;
    public TextureView K0;
    public boolean K1;
    public e5a L0;
    public j17 L1;
    public boolean M;
    public ImageView M0;
    public o17 M1;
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
    public xp7 U0;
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
    public q17 e0;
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
    public fk7 p1;
    public int q0;
    public qh7 q1;
    public boolean r;
    public String r0;
    public qh7 r1;
    public wx1 s;
    public long s0;
    public TL_stories.StoryItem s1;
    public pma t1;
    public byte v1;
    public boolean w;
    public boolean w1;
    public long x;
    public float x0;
    public int x1;
    public int y;
    public qh7 y0;
    public boolean y1;
    public qh7 z0;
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
    public a1d m0 = null;
    public a1d n0 = null;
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
    public final x07 g1 = new x07(this);
    public int i1 = -1;
    public final Object u1 = new Object();
    public final xg0 I1 = new xg0(this, 7);

    public MediaController() {
        byte b = 1;
        this.a = new n20(this, b);
        Utilities.e.b(new o07(this, (byte) 0));
        cn.g3(new o07(this, b));
    }

    public static int B(String str) {
        int i;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(str);
            i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(20));
        } catch (Exception e) {
            rk4.g(e, true);
            i = 0;
        }
        try {
            mediaMetadataRetriever.release();
        } catch (Throwable th) {
            rk4.g(th, true);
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
                                rk4.g(e, true);
                                return true;
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e3) {
                rk4.g(e3, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    rk4.g(e4, true);
                }
            }
            throw th;
        }
    }

    public static void G0(File file, File file2, OutputStream outputStream, boolean[] zArr) {
        String n = k09.n(file2.length(), "<?xpacket begin=\"\ufeff\" id=\"W5M0MpCehiHzreSzNTczkc9d\"?><x:xmpmeta xmlns:x=\"adobe:ns:meta/\"><rdf:RDF xmlns:rdf=\"http://www.w3.org/1999/02/22-rdf-syntax-ns#\"><rdf:Description rdf:about=\"\" xmlns:GCamera=\"http://ns.google.com/photos/1.0/camera/\" xmlns:Container=\"http://ns.google.com/photos/1.0/container/\" xmlns:Item=\"http://ns.google.com/photos/1.0/container/item/\" GCamera:MotionPhoto=\"1\" GCamera:MotionPhotoVersion=\"1\" GCamera:MotionPhotoPresentationTimestampUs=\"0\"><Container:Directory><rdf:Seq><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"image/jpeg\" Item:Semantic=\"Primary\" Item:Length=\"0\" Item:Padding=\"0\"/></rdf:li><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"video/mp4\" Item:Semantic=\"MotionPhoto\" Item:Length=\"", "\" Item:Padding=\"0\"/></rdf:li></rdf:Seq></Container:Directory></rdf:Description></rdf:RDF></x:xmpmeta><?xpacket end=\"w\"?>");
        byte[] bytes = "http://ns.adobe.com/xap/1.0/\u0000".getBytes("UTF-8");
        byte[] bytes2 = n.getBytes("UTF-8");
        int length = bytes.length + bytes2.length + 2;
        if (length > 65535) {
            fv3.e(bxb.i(length, "XMP segment too large: "));
            return;
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            int read = fileInputStream.read();
            int read2 = fileInputStream.read();
            if (read != 255 || read2 != 216) {
                throw new IOException("Not a JPEG: " + file);
            }
            outputStream.write(v28.d4);
            outputStream.write(v28.s3);
            outputStream.write(v28.d4);
            outputStream.write(v28.B3);
            outputStream.write((length >> 8) & v28.d4);
            outputStream.write(length & v28.d4);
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
                                    rk4.g(e, true);
                                    return true;
                                }
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e3) {
                rk4.g(e3, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    rk4.g(e4, true);
                }
            }
            throw th;
        }
    }

    public static void M() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            cn.g3(new sy6((byte) 1));
        } else {
            v35.a().b(0);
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
                int C = (int) (((int) bxb.C(f, 2000.0f, 1000.0f, 1.13f)) / (921600.0f / (i5 * i4)));
                return i3 >= C ? min : min > i6 ? i6 : Math.max(min, C);
            }
            i6 = 2600000;
        }
        f = 1.0f;
        int min2 = (int) (((int) (i3 / Math.min(i / i4, i2 / i5))) * f2);
        int C2 = (int) (((int) bxb.C(f, 2000.0f, 1000.0f, 1.13f)) / (921600.0f / (i5 * i4)));
        if (i3 >= C2) {
        }
    }

    public static void a0(String str, String str2, Context context, cxc cxcVar) {
        ef efVar;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || context == null) {
            return;
        }
        File file = new File(str);
        File file2 = new File(str2);
        if (!file.exists() || !file2.exists()) {
            b0(str, context, 0, null, null, cxcVar);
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
            efVar2.n(uo6.M0(2131748418, null));
            efVar2.setCanceledOnTouchOutside(false);
            efVar2.setCancelable(true);
            efVar2.setOnCancelListener(new ar1(zArr, (byte) 3));
            cn.h3(new q07(zArr2, efVar2, b), 250L);
            efVar = efVar2;
        } catch (Exception e) {
            rk4.g(e, true);
            efVar = null;
        }
        new Thread(new ol7(file, file2, zArr, cxcVar, efVar, zArr2)).start();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b0(String str, Context context, int i, String str2, String str3, cxc cxcVar) {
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
                                efVar2.n(uo6.M0(2131748418, null));
                                efVar2.setCanceledOnTouchOutside(false);
                                efVar2.setCancelable(true);
                                efVar2.setOnCancelListener(new ar1(zArr, (byte) 2));
                                cn.h3(new q07(zArr2, efVar2, b), 250L);
                                efVar = efVar2;
                            } catch (Exception e) {
                                rk4.g(e, true);
                            }
                            new Thread(new zm0(i, (Object) file, (Serializable) str2, (Dialog) efVar, (Object) zArr, (Object) str3, (Object) cxcVar, (Object) zArr2, (byte) 4)).start();
                            return;
                        }
                        efVar = null;
                        new Thread(new zm0(i, (Object) file, (Serializable) str2, (Dialog) efVar, (Object) zArr, (Object) str3, (Object) cxcVar, (Object) zArr2, (byte) 4)).start();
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
            String F = mk4.F(file);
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
            rk4.g(e, true);
            return null;
        }
    }

    public static native boolean cropOpusFile(String str, String str2, long j, long j2);

    public static void d0(Context context, k5 k5Var, ArrayList arrayList, js7 js7Var) {
        if (arrayList.isEmpty()) {
            return;
        }
        h17 h17Var = new h17(context, k5Var, arrayList, js7Var);
        cn.h3(new g17(h17Var, (byte) 2), 250L);
        new Thread(new g17(h17Var, (byte) 3)).start();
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
        if (xwa.p0 && !zif.d("android.permission.BLUETOOTH_CONNECT")) {
            xwa.p0 = false;
            xwa.z();
        }
        if (!(audioManager.isBluetoothScoAvailableOffCall() && xwa.p0) && z) {
            return;
        }
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter != null) {
            try {
            } catch (SecurityException unused) {
                return;
            } catch (Throwable th) {
                rk4.g(th, true);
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
    
        rk4.g(r0, true);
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
                String s = mk4.s(w(uri));
                if (s == null) {
                    int p = xwa.p();
                    xwa.z();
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
                                            rk4.g(e, true);
                                        }
                                        if (j > 0) {
                                        }
                                    }
                                } catch (Throwable th2) {
                                    rk4.g(th2, true);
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
                                                    rk4.g(e2, true);
                                                }
                                                try {
                                                    r8.close();
                                                } catch (Exception e3) {
                                                    rk4.g(e3, true);
                                                }
                                                if (j > 0) {
                                                }
                                            }
                                        }
                                    } catch (Exception e4) {
                                        e = e4;
                                        i2 = i;
                                        rk4.g(e, true);
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                            } catch (Exception e5) {
                                                rk4.g(e5, true);
                                            }
                                        }
                                        if (r8 != 0) {
                                            try {
                                                r8.close();
                                            } catch (Exception e6) {
                                                rk4.g(e6, true);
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
                                                rk4.g(e7, true);
                                            }
                                        }
                                        if (fileOutputStream != null) {
                                            try {
                                                fileOutputStream.close();
                                            } catch (Exception e8) {
                                                rk4.g(e8, true);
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
            rk4.g(e13, true);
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
            rk4.g(e, true);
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
            for (AudioDeviceInfo audioDeviceInfo : t48.s0.getDevices(2)) {
                int type = audioDeviceInfo.getType();
                if ((type == 8 || type == 7 || type == 26 || type == 27 || type == 4 || type == 3) && audioDeviceInfo.isSink()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            rk4.g(e, true);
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
                    rk4.g(e, true);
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
            rk4.g(e3, true);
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

    public final long A(qh7 qh7Var) {
        long j;
        qh7 qh7Var2 = this.y0;
        if (this.I0 == null || this.m0 != null || qh7Var == null || qh7Var2 == null || !K(qh7Var)) {
            return z(qh7Var);
        }
        try {
            a1d a1dVar = this.I0;
            long S = a1dVar.S();
            j2b j2bVar = a1dVar.j0;
            if (j2bVar != null) {
                long nanoTime = System.nanoTime();
                synchronized (j2bVar) {
                    long j2 = Long.MIN_VALUE;
                    long j3 = -1;
                    for (int i = 0; i < j2bVar.d; i++) {
                        long j4 = j2bVar.a[i];
                        if (j4 <= nanoTime && j4 > j2) {
                            j3 = j2bVar.b[i];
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
        cn.g3(new Runnable() { // from class: s07
            @Override // java.lang.Runnable
            public final void run() {
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                v28.f(i4).k(v28.p2, Integer.valueOf(i5), Integer.valueOf(i == 2 ? 1 : 0));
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
        qh7 qh7Var = this.y0;
        return qh7Var == null || !(qh7.d5(qh7Var.k) || this.y0.s4()) || (arrayList = this.i0) == null || arrayList.size() <= 1 || !this.i0.contains(this.y0) || this.i0.indexOf(this.y0) >= this.i0.size() - 1;
    }

    public final boolean C0(int i, ArrayList arrayList) {
        qh7 qh7Var;
        int i2;
        qh7 qh7Var2;
        int i3 = this.Y0;
        boolean z = ConnectionsManager.getInstance(yuc.w0).getConnectionState() == 2;
        this.Y0 += i;
        if (z) {
            while (this.Y0 < arrayList.size() && (i2 = this.Y0) >= 0 && ((qh7Var2 = (qh7) arrayList.get(i2)) == null || !qh7Var2.z0)) {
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
                    qh7Var = (qh7) arrayList.get(i5);
                    if (qh7Var == null && qh7Var.z0) {
                        break;
                    }
                    this.Y0 += i;
                } else {
                    if (i5 < i3) {
                        break;
                    }
                    qh7Var = (qh7) arrayList.get(i5);
                    if (qh7Var == null) {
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
        wx1 wx1Var = this.s;
        return wx1Var != null && this.i1 == wx1Var.getClassGuid();
    }

    public final void D0() {
        qh7 qh7Var = this.y0;
        if (qh7Var != null && G() && this.l0 && (qh7.d5(qh7Var.k) || qh7Var.U3())) {
            Q(qh7Var);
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

    public final void F0(qh7 qh7Var, int[] iArr, boolean z, boolean z2, int i) {
        qh7 qh7Var2;
        if (this.I0 != null) {
            if (i == 4 || i == 1) {
                try {
                    this.N0.getWindow().clearFlags(128);
                } catch (Exception e) {
                    rk4.g(e, true);
                }
            } else {
                try {
                    this.N0.getWindow().addFlags(128);
                } catch (Exception e2) {
                    rk4.g(e2, true);
                }
            }
            x07 x07Var = this.g1;
            if (i == 3) {
                this.J0 = true;
                qh7 qh7Var3 = this.y0;
                if (qh7Var3 != null && (qh7.X4(qh7Var3.k) || this.y0.s4())) {
                    cn.r(x07Var);
                    mk4.I(qh7Var.K1).c0(this.y0.I0(), true, false);
                }
                this.T0 = true;
                return;
            }
            if (i == 2) {
                if (!z2 || (qh7Var2 = this.y0) == null) {
                    return;
                }
                if (qh7.X4(qh7Var2.k) || this.y0.s4()) {
                    if (this.J0) {
                        x07Var.run();
                        return;
                    } else {
                        cn.h3(x07Var, 1000L);
                        return;
                    }
                }
                return;
            }
            if (this.I0.c0() && i == 4) {
                qh7 qh7Var4 = this.y0;
                if (qh7Var4 == null || !qh7.X4(qh7Var4.k) || z || (iArr != null && iArr[0] >= 4)) {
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

    public final boolean H(qh7 qh7Var) {
        qh7 qh7Var2;
        boolean z;
        if (qh7Var != null && qh7Var.k2) {
            return false;
        }
        if ((this.m0 == null && this.I0 == null) || qh7Var == null || (qh7Var2 = this.y0) == null) {
            return false;
        }
        long j = qh7Var2.T;
        if (j != 0 && j == qh7Var.T) {
            z = this.E0;
        } else {
            if (!K(qh7Var)) {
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

    public final boolean K(qh7 qh7Var) {
        qh7 qh7Var2 = this.y0;
        if (qh7Var2 != null && qh7.E0(qh7Var2.k) == qh7.E0(qh7Var.k) && this.y0.i1() == qh7Var.i1()) {
            if ((this.y0.T == 0) == (qh7Var.T == 0)) {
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
        qh7 qh7Var;
        int i;
        long j;
        long j2;
        long j3;
        TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal;
        xp7 xp7Var = this.U0;
        if (xp7Var != null) {
            xp7Var.b();
            return;
        }
        if (this.b1 || (qh7Var = this.y0) == null || qh7Var.r1 || im3.B(qh7.E0(qh7Var.k)) || (i = this.d1) == 0) {
            return;
        }
        m17 m17Var = this.G0;
        byte b = 0;
        if (m17Var == null) {
            boolean[] zArr = this.a1;
            boolean z = zArr[0];
            int[] iArr = this.f1;
            if (!z) {
                this.b1 = true;
                i57.e0(k5.a(this.y0.K1).a).R0(qh7.E0(this.y0.k), 50, iArr[0], 0, 4, this.e1, 1, this.d1, 0, null, null);
                return;
            } else {
                if (this.c1 == 0 || zArr[1]) {
                    return;
                }
                this.b1 = true;
                i57.e0(k5.a(this.y0.K1).a).R0(this.c1, 50, iArr[0], 0, 4, 0L, 1, this.d1, 0, null, null);
                return;
            }
        }
        if (m17Var.g) {
            return;
        }
        ArrayList arrayList = this.V0;
        if (arrayList.isEmpty()) {
            return;
        }
        int i2 = ((qh7) arrayList.get(0)).K1;
        if (this.G0.c != 0) {
            TLMethod_messages_search tLMethod_messages_search = new TLMethod_messages_search();
            m17 m17Var2 = this.G0;
            tLMethod_messages_search.q = m17Var2.a;
            tLMethod_messages_search.limit = 20;
            lq4 lq4Var = m17Var2.b;
            tLMethod_messages_search.filter = lq4Var == null ? new TLRPC.TL_inputMessagesFilterEmpty() : lq4Var.e;
            tLMethod_messages_search.peer = cq7.w1(k5.a(i2).a).n1(this.G0.c);
            tLMethod_messages_search.offset_id = ((qh7) y50.g(1, arrayList)).i1();
            m17 m17Var3 = this.G0;
            long j4 = m17Var3.d;
            if (j4 > 0) {
                tLMethod_messages_search.min_date = (int) (j4 / 1000);
            }
            long j5 = m17Var3.e;
            tLMethod_messages_searchGlobal = tLMethod_messages_search;
            if (j5 > 0) {
                tLMethod_messages_search.min_date = (int) (j5 / 1000);
                tLMethod_messages_searchGlobal = tLMethod_messages_search;
            }
        } else {
            TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal2 = new TLMethod_messages_searchGlobal();
            tLMethod_messages_searchGlobal2.limit = 20;
            m17 m17Var4 = this.G0;
            tLMethod_messages_searchGlobal2.q = m17Var4.a;
            tLMethod_messages_searchGlobal2.filter = m17Var4.b.e;
            qh7 qh7Var2 = (qh7) y50.g(1, arrayList);
            tLMethod_messages_searchGlobal2.offset_id = qh7Var2.i1();
            m17 m17Var5 = this.G0;
            tLMethod_messages_searchGlobal2.offset_rate = m17Var5.h;
            tLMethod_messages_searchGlobal2.flags |= 1;
            tLMethod_messages_searchGlobal2.folder_id = m17Var5.i ? 1 : 0;
            TLRPC.Peer peer = qh7Var2.k.peer_id;
            long j6 = peer.channel_id;
            if (j6 == 0) {
                j6 = peer.chat_id;
                if (j6 == 0) {
                    j = peer.user_id;
                    tLMethod_messages_searchGlobal2.offset_peer = cq7.w1(i2).n1(j);
                    m17 m17Var6 = this.G0;
                    j2 = m17Var6.d;
                    if (j2 > 0) {
                        tLMethod_messages_searchGlobal2.min_date = (int) (j2 / 1000);
                    }
                    j3 = m17Var6.e;
                    tLMethod_messages_searchGlobal = tLMethod_messages_searchGlobal2;
                    if (j3 > 0) {
                        tLMethod_messages_searchGlobal2.min_date = (int) (j3 / 1000);
                        tLMethod_messages_searchGlobal = tLMethod_messages_searchGlobal2;
                    }
                }
            }
            j = -j6;
            tLMethod_messages_searchGlobal2.offset_peer = cq7.w1(i2).n1(j);
            m17 m17Var62 = this.G0;
            j2 = m17Var62.d;
            if (j2 > 0) {
            }
            j3 = m17Var62.e;
            tLMethod_messages_searchGlobal = tLMethod_messages_searchGlobal2;
            if (j3 > 0) {
            }
        }
        this.b1 = true;
        ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_searchGlobal, new t07(this, i, i2, b));
    }

    public final boolean P(qh7 qh7Var, boolean z) {
        if ((this.m0 != null || this.I0 != null) && qh7Var != null && this.y0 != null && K(qh7Var)) {
            y0();
            try {
                if (this.m0 == null) {
                    a1d a1dVar = this.I0;
                    if (a1dVar != null) {
                        a1dVar.f0();
                    }
                } else if (!z || hq.w() || qh7.d5(this.y0.k) || this.y0.P0() * (1.0f - this.y0.b0) <= 1.0d || !LaunchActivity.M1) {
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
                    this.H1.addListener(new qo4((Object) this, (byte) 25));
                    this.H1.start();
                }
                this.k0 = true;
                v28.f(this.y0.K1).k(v28.i2, Integer.valueOf(this.y0.i1()));
                try {
                    hq.b(1);
                    if (!this.K1) {
                        if (zl2.Q().U()) {
                            zl2.Q().a0(v());
                        }
                        hq.z(false);
                    }
                    return true;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return true;
                }
            } catch (Exception e2) {
                rk4.g(e2, true);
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
    /* JADX WARN: Type inference failed for: r6v16, types: [a1d, qh7] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r8v13, types: [twf, u0d] */
    /* JADX WARN: Type inference failed for: r8v14, types: [java.lang.StringBuilder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Q(final qh7 qh7Var) {
        boolean z;
        long j;
        boolean z2;
        File file;
        final File O;
        String str;
        int[] iArr;
        final qh7 qh7Var2;
        PowerManager.WakeLock wakeLock;
        qh7 qh7Var3;
        ?? r6;
        qh7 qh7Var4;
        i17 i17Var;
        byte[] bArr;
        qh7 qh7Var5;
        qh7 qh7Var6;
        boolean z3;
        int i = v28.g2;
        int i2 = v28.i2;
        if (qh7Var == null) {
            return false;
        }
        h();
        byte b = 1;
        if (!(this.m0 == null && this.I0 == null) && K(qh7Var)) {
            if (this.k0 && ((this.m0 != null || this.I0 != null) && this.y0 != null && K(qh7Var))) {
                try {
                    u0(this.y0);
                    ValueAnimator valueAnimator = this.H1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        this.H1.cancel();
                    }
                    if (qh7.d5(qh7Var.k) || qh7Var.s4()) {
                        this.G1 = 1.0f;
                        l0();
                    } else {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.G1, 1.0f);
                        this.H1 = ofFloat;
                        ofFloat.addUpdateListener(this.I1);
                        this.H1.setDuration(300L);
                        this.H1.start();
                    }
                    a1d a1dVar = this.m0;
                    if (a1dVar != null) {
                        a1dVar.g0();
                    } else {
                        a1d a1dVar2 = this.I0;
                        if (a1dVar2 != null) {
                            a1dVar2.g0();
                        }
                    }
                    d(qh7Var);
                    this.k0 = false;
                    v28.f(this.y0.K1).k(i2, Integer.valueOf(this.y0.i1()));
                    try {
                        hq.b(1);
                        if (!this.K1) {
                            hq.z(true);
                        }
                    } catch (Exception e) {
                        rk4.g(e, true);
                    }
                } catch (Exception e2) {
                    rk4.g(e2, true);
                }
            }
            if (!xwa.k(true)) {
                v0(this.s);
            }
            return true;
        }
        if (!qh7Var.Z3() && qh7Var.d3()) {
            cq7.w1(qh7Var.K1).E3(qh7Var);
        }
        boolean z4 = !this.F0;
        qh7 qh7Var7 = this.y0;
        if (qh7Var7 != null) {
            if ((qh7Var7.U3() && qh7Var.b5()) || qh7Var.s4() || qh7Var.T4()) {
                qh7 qh7Var8 = this.y0;
                if (qh7Var8 != null && qh7Var8.U3() && !this.V0.isEmpty()) {
                    this.M1 = new o17(this.y0);
                }
                z3 = true;
                if (!this.F0) {
                    this.y0.T5();
                    v28.f(this.y0.K1).k(i, Integer.valueOf(this.y0.i1()), 0);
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
        String str2 = qh7Var.k.attachPath;
        if (str2 == null || str2.length() <= 0) {
            j = 0;
            z2 = false;
        } else {
            j = 0;
            file = new File(qh7Var.k.attachPath);
            z2 = file.exists();
        }
        file = null;
        if (file != null) {
            O = file;
        } else {
            mk4.I(qh7Var.K1);
            O = mk4.O(qh7Var.k);
        }
        boolean z5 = xwa.v0 && !((!qh7Var.U3() && !qh7Var.s4() && (!qh7Var.T4() || !qh7Var.B())) || qh7Var.e6() || im3.B(qh7Var.D0()));
        if (O != file && !(z2 = O.exists()) && !z5) {
            mk4.I(qh7Var.K1).a0(qh7Var.I0(), qh7Var, 0, qh7Var.e6() ? 2 : 0);
            this.E0 = true;
            this.k0 = false;
            this.H0 = null;
            this.y0 = qh7Var;
            if (b()) {
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) MusicPlayerService.class));
                } catch (Throwable th) {
                    rk4.f(th);
                }
            } else {
                a.b.stopService(new Intent(a.b, (Class<?>) MusicPlayerService.class));
            }
            v28.f(this.y0.K1).k(i2, Integer.valueOf(this.y0.i1()));
            return true;
        }
        boolean z6 = z2;
        this.E0 = false;
        boolean U3 = qh7Var.U3();
        int i3 = qh7Var.K1;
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
        boolean T4 = qh7Var.T4();
        boolean z7 = z;
        if (qh7Var.s4() || T4) {
            File file2 = file;
            mk4.I(qh7Var.K1).f0(qh7Var.I0(), true);
            this.J0 = false;
            boolean z8 = !T4 || (qh7Var.k.peer_id.channel_id == j && qh7Var.b0 <= 0.1f);
            if (!T4 || qh7Var.P0() > 30.0d) {
                str = "other";
                iArr = null;
            } else {
                iArr = new int[]{1};
                str = "other";
            }
            if (!z7) {
                m();
            }
            a1d a1dVar3 = new a1d();
            this.I0 = a1dVar3;
            String str3 = str;
            a1dVar3.r0(false);
            k4a h = k4a.h(qh7Var, O);
            if (h != null) {
                this.I0.A0(Collections.singletonList(h));
            }
            int i4 = this.q0 + 1;
            this.q0 = i4;
            final File file3 = O;
            qh7Var2 = qh7Var;
            this.I0.N = new bh0(this, i4, qh7Var2, iArr, z8, h);
            this.T0 = false;
            if (this.L0 == null && cq7.w1(qh7Var2.K1).x2(qh7Var2.D0(), qh7Var2.r1)) {
                TextureView textureView = this.K0;
                if (textureView != null) {
                    this.I0.z0(textureView);
                }
            } else {
                r0(null);
            }
            if (z6) {
                if (!qh7Var2.z0 && file3 != file2) {
                    final byte b2 = 0;
                    cn.g3(new Runnable() { // from class: v07
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            File file4 = file3;
                            qh7 qh7Var9 = qh7Var2;
                            switch (b3) {
                                case 0:
                                    ConcurrentHashMap concurrentHashMap = MediaController.N1;
                                    v28.f(qh7Var9.K1).k(v28.a2, mk4.t(null, qh7Var9.I0()), file4);
                                    break;
                                default:
                                    ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                                    v28.f(qh7Var9.K1).k(v28.a2, mk4.t(null, qh7Var9.I0()), file4);
                                    break;
                            }
                        }
                    });
                }
                this.I0.i0(Uri.fromFile(file3), str3);
            } else {
                try {
                    int H = mk4.I(qh7Var2.K1).H(qh7Var2);
                    TLRPC.Document I0 = qh7Var2.I0();
                    StringBuilder sb = new StringBuilder("?account=");
                    sb.append(qh7Var2.K1);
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
                    sb.append(URLEncoder.encode(mk4.D(I0), "UTF-8"));
                    sb.append("&reference=");
                    byte[] bArr2 = I0.file_reference;
                    if (bArr2 == null) {
                        bArr2 = new byte[0];
                    }
                    sb.append(Utilities.f(bArr2));
                    this.I0.i0(Uri.parse("tg://" + qh7Var2.W0() + sb.toString()), str3);
                } catch (Exception e3) {
                    rk4.f(e3);
                }
            }
            boolean s4 = qh7Var2.s4();
            a1d a1dVar4 = this.I0;
            if (s4) {
                a1dVar4.w0(this.P ? 0 : 3);
                if (Math.abs(this.t0 - 1.0f) > 0.001f) {
                    this.I0.u0(Math.round(this.t0 * 10.0f) / 10.0f);
                }
                float f = qh7Var2.c0;
                if (f >= 0.0f) {
                    this.x0 = f;
                    qh7Var2.b0 = f;
                    qh7Var2.c0 = -1.0f;
                }
            } else {
                a1dVar4.w0(3);
            }
        } else {
            e5a e5aVar = this.L0;
            if (e5aVar != null) {
                this.L0 = null;
                e5aVar.b();
            }
            try {
                a1d a1dVar5 = new a1d();
                this.m0 = a1dVar5;
                int i5 = this.q0 + 1;
                this.q0 = i5;
                a1dVar5.N = new a17(this, i5, qh7Var, b);
                a1dVar5.P = lb9.x;
                ?? twfVar = new twf((byte) 22);
                a1dVar5.O = twfVar;
                if (z6) {
                    if (!qh7Var.z0 && O != file) {
                        final byte b3 = 1;
                        cn.g3(new Runnable() { // from class: v07
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                File file4 = O;
                                qh7 qh7Var9 = qh7Var;
                                switch (b32) {
                                    case 0:
                                        ConcurrentHashMap concurrentHashMap = MediaController.N1;
                                        v28.f(qh7Var9.K1).k(v28.a2, mk4.t(null, qh7Var9.I0()), file4);
                                        break;
                                    default:
                                        ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                                        v28.f(qh7Var9.K1).k(v28.a2, mk4.t(null, qh7Var9.I0()), file4);
                                        break;
                                }
                            }
                        });
                    }
                    this.m0.i0(Uri.fromFile(O), "other");
                    this.p0 = false;
                    qh7Var3 = twfVar;
                } else {
                    int H2 = mk4.I(qh7Var.K1).H(qh7Var);
                    TLRPC.Document I02 = qh7Var.I0();
                    ?? sb2 = new StringBuilder("?account=");
                    sb2.append(qh7Var.K1);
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
                        sb2.append(URLEncoder.encode(mk4.D(I02), "UTF-8"));
                        sb2.append("&reference=");
                        byte[] bArr3 = I02.file_reference;
                        if (bArr3 == null) {
                            bArr3 = new byte[0];
                        }
                        sb2.append(Utilities.f(bArr3));
                        this.m0.i0(Uri.parse("tg://" + qh7Var.W0() + sb2.toString()), "other");
                        this.p0 = true;
                        qh7Var3 = sb2;
                    } catch (Exception e4) {
                        e = e4;
                        qh7Var3 = qh7Var;
                        rk4.f(e);
                        v28 f2 = v28.f(qh7Var3.K1);
                        qh7 qh7Var9 = this.y0;
                        f2.k(i2, Integer.valueOf(qh7Var9 == null ? qh7Var9.i1() : 0));
                        if (this.m0 != null) {
                            return false;
                        }
                        i17 i17Var2 = this.A0;
                        if (i17Var2 != null) {
                            i17Var2.a();
                            r6 = 0;
                            this.A0 = null;
                        } else {
                            r6 = 0;
                        }
                        this.m0.l0();
                        this.m0 = r6;
                        d7c.N1(this.y0);
                        this.k0 = false;
                        this.y0 = r6;
                        this.E0 = false;
                        return false;
                    }
                }
                try {
                    if (qh7Var.b5()) {
                        String W0 = qh7Var.W0();
                        if (W0 == null || qh7Var.P0() < 300.0d) {
                            qh7Var5 = qh7Var;
                        } else {
                            float f3 = a.b.getSharedPreferences("media_saved_pos", 0).getFloat(W0, -1.0f);
                            if (f3 <= 0.0f || f3 >= 0.99f) {
                                qh7Var6 = qh7Var;
                            } else {
                                this.x0 = f3;
                                qh7 qh7Var10 = qh7Var;
                                qh7Var10.b0 = f3;
                                qh7Var6 = qh7Var10;
                            }
                            this.r0 = W0;
                            qh7Var5 = qh7Var6;
                        }
                        if (Math.abs(this.t0 - 1.0f) > 0.001f) {
                            this.m0.u0(Math.round(this.t0 * 10.0f) / 10.0f);
                        }
                        this.H0 = null;
                        qh7Var4 = qh7Var5;
                        if (!z7) {
                            m();
                            qh7Var4 = qh7Var5;
                        }
                    } else {
                        qh7Var3 = qh7Var;
                        try {
                            this.H0 = y20.a(O);
                        } catch (Exception e5) {
                            rk4.f(e5);
                        }
                        String W02 = qh7Var3.W0();
                        qh7Var4 = qh7Var3;
                        if (!TextUtils.isEmpty(W02)) {
                            double P0 = qh7Var3.P0();
                            qh7Var4 = qh7Var3;
                            if (P0 >= 600.0d) {
                                float f4 = a.b.getSharedPreferences("media_saved_pos", 0).getFloat(W02, -1.0f);
                                if (f4 > 0.0f && f4 < 0.999f) {
                                    this.x0 = f4;
                                    qh7Var3.b0 = f4;
                                }
                                this.r0 = W02;
                                qh7Var4 = qh7Var3;
                                if (Math.abs(this.u0 - 1.0f) > 0.001f) {
                                    this.m0.u0(Math.round(this.u0 * 10.0f) / 10.0f);
                                    qh7Var4 = qh7Var3;
                                }
                            }
                        }
                    }
                    float f5 = qh7Var4.c0;
                    if (f5 >= 0.0f) {
                        this.x0 = f5;
                        qh7Var4.b0 = f5;
                        qh7Var4.c0 = -1.0f;
                    }
                    if (!qh7Var4.U3() || qh7Var4.I0() == null || im3.B(qh7Var4.D0())) {
                        i17 i17Var3 = this.A0;
                        if (i17Var3 != null) {
                            i17Var3.a();
                            this.A0 = null;
                        }
                    } else {
                        i17 i17Var4 = this.A0;
                        if (i17Var4 != null) {
                            if (i17Var4.a != qh7Var4.K1) {
                                i17Var4.a();
                            }
                            TLRPC.Document I03 = qh7Var4.I0();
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
                        this.A0 = new i17(qh7Var4.K1);
                        TLRPC.Document I032 = qh7Var4.I0();
                        TLRPC.TL_inputDocument tL_inputDocument2 = new TLRPC.TL_inputDocument();
                        tL_inputDocument2.id = I032.id;
                        tL_inputDocument2.access_hash = I032.access_hash;
                        bArr = I032.file_reference;
                        tL_inputDocument2.file_reference = bArr;
                        if (bArr == null) {
                        }
                        this.A0.e(tL_inputDocument2);
                    }
                    yd4 yd4Var = this.m0.d;
                    if (yd4Var != null && (i17Var = this.A0) != null) {
                        yd4Var.y(new ld4(i17Var, yd4Var, (byte) 1));
                    }
                    this.m0.w0(this.P ? 0 : 3);
                    this.m0.g0();
                    if (qh7Var4.b5()) {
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
                    qh7Var2 = qh7Var4;
                } catch (Exception e6) {
                    e = e6;
                    rk4.f(e);
                    v28 f22 = v28.f(qh7Var3.K1);
                    qh7 qh7Var92 = this.y0;
                    f22.k(i2, Integer.valueOf(qh7Var92 == null ? qh7Var92.i1() : 0));
                    if (this.m0 != null) {
                    }
                }
            } catch (Exception e7) {
                e = e7;
                qh7Var3 = qh7Var;
            }
        }
        d(qh7Var);
        l0();
        this.k0 = false;
        this.y0 = qh7Var2;
        if (!xwa.k(true)) {
            v0(this.s);
        }
        if (!a.x && (wakeLock = this.d) != null && !wakeLock.isHeld() && !this.y0.b5()) {
            this.y0.s4();
        }
        u0(this.y0);
        v28.f(qh7Var2.K1).k(v28.j2, qh7Var2, qh7Var7);
        a1d a1dVar6 = this.I0;
        if (a1dVar6 != null) {
            try {
                if (this.y0.b0 != 0.0f) {
                    long U = a1dVar6.U();
                    if (U == -9223372036854775807L) {
                        U = ((long) this.y0.P0()) * 1000;
                    }
                    qh7 qh7Var11 = this.y0;
                    int i6 = (int) (U * qh7Var11.b0);
                    int i7 = qh7Var11.d0;
                    if (i7 != 0) {
                        qh7Var11.d0 = 0;
                        i6 = i7;
                    }
                    this.I0.o0(i6);
                }
            } catch (Exception e8) {
                qh7 qh7Var12 = this.y0;
                qh7Var12.b0 = 0.0f;
                qh7Var12.i0 = 0;
                v28.f(qh7Var2.K1).k(i, Integer.valueOf(this.y0.i1()), 0);
                rk4.f(e8);
            }
            this.I0.g0();
        } else {
            a1d a1dVar7 = this.m0;
            if (a1dVar7 != null) {
                try {
                    if (this.y0.b0 != 0.0f) {
                        long U2 = a1dVar7.U();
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
                    v28.f(qh7Var2.K1).k(i, Integer.valueOf(this.y0.i1()), 0);
                    rk4.f(e9);
                }
            }
        }
        if (b()) {
            try {
                a.b.startService(new Intent(a.b, (Class<?>) MusicPlayerService.class));
            } catch (Throwable th2) {
                rk4.f(th2);
            }
        } else {
            a.b.stopService(new Intent(a.b, (Class<?>) MusicPlayerService.class));
        }
        try {
            hq.b(1);
            if (!this.K1) {
                if (zl2.Q().U()) {
                    zl2.Q().a0(v());
                }
                hq.z(true);
            }
        } catch (Exception e10) {
            rk4.f(e10);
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
                qh7 qh7Var = (qh7) arrayList.get(i);
                if (this.y0 != null && !K(qh7Var)) {
                    this.y0.T5();
                }
                Q(qh7Var);
            }
        }
    }

    public final void S(boolean z) {
        int i;
        ArrayList arrayList = xwa.J0 ? this.X0 : this.V0;
        if (z && (((i = xwa.O0) == 2 || (i == 1 && arrayList.size() == 1)) && !this.Z0)) {
            l(false, false, false, false);
            int i2 = this.Y0;
            if (i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            qh7 qh7Var = (qh7) arrayList.get(this.Y0);
            qh7Var.b0 = 0.0f;
            qh7Var.i0 = 0;
            Q(qh7Var);
            return;
        }
        if (!C0(this.U0 != null ? !xwa.K0 : xwa.K0 ? 1 : -1, arrayList) || !z || xwa.O0 != 0 || this.Z0) {
            int i3 = this.Y0;
            if (i3 < 0 || i3 >= arrayList.size()) {
                return;
            }
            qh7 qh7Var2 = this.y0;
            if (qh7Var2 != null) {
                qh7Var2.T5();
            }
            this.F0 = true;
            Q((qh7) arrayList.get(this.Y0));
            return;
        }
        if (this.m0 != null) {
            i17 i17Var = this.A0;
            if (i17Var != null) {
                i17Var.a();
                this.A0 = null;
            }
            try {
                this.m0.l0();
            } catch (Exception e) {
                rk4.g(e, true);
            }
            this.m0 = null;
            d7c.N1(this.y0);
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
                rk4.g(e2, true);
            }
            cn.r(this.g1);
            mk4.I(this.y0.K1).c0(this.y0.I0(), true, false);
        }
        y0();
        this.k0 = true;
        qh7 qh7Var3 = this.y0;
        qh7Var3.b0 = 0.0f;
        qh7Var3.i0 = 0;
        v28.f(qh7Var3.K1).k(v28.g2, Integer.valueOf(this.y0.i1()), 0);
        v28.f(this.y0.K1).k(v28.i2, Integer.valueOf(this.y0.i1()));
    }

    public final void T() {
        int i;
        ArrayList arrayList = xwa.J0 ? this.X0 : this.V0;
        if (arrayList.isEmpty() || (i = this.Y0) < 0 || i >= arrayList.size()) {
            return;
        }
        qh7 qh7Var = (qh7) arrayList.get(this.Y0);
        if (qh7Var.i0 > 10) {
            f0(qh7Var, 0.0f);
            return;
        }
        C0(this.U0 != null ? !xwa.K0 : xwa.K0 ? -1 : 1, arrayList);
        if (this.Y0 < arrayList.size()) {
            this.F0 = true;
            Q((qh7) arrayList.get(this.Y0));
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
        wx1 wx1Var = this.s;
        qh7 qh7Var = wx1Var.q4;
        int classGuid = wx1Var.getClassGuid();
        wx1 wx1Var2 = this.s;
        pma e7 = wx1Var2 != null ? wx1Var2.e7() : null;
        wx1 wx1Var3 = this.s;
        long q7 = wx1Var3 != null ? wx1Var3.q7() : 0L;
        wx1 wx1Var4 = this.s;
        w0(currentAccount, a, null, qh7Var, null, classGuid, false, e7, q7, wx1Var4 != null ? wx1Var4.C5 : null);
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
                t48.s0.abandonAudioFocus(n20Var);
                this.Z = false;
                return;
            }
            return;
        }
        if (!z2 && xwa.z0 && t48.s0.requestAudioFocus(n20Var, 3, 2) == 1) {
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
        qh7 qh7Var;
        o17 o17Var = this.M1;
        if (o17Var != null) {
            qh7 qh7Var2 = o17Var.a;
            this.M1 = null;
            ArrayList arrayList = xwa.J0 ? this.X0 : this.V0;
            if (arrayList != null && (i = this.Y0) >= 0 && i < arrayList.size() && (qh7Var = (qh7) arrayList.get(this.Y0)) != null && qh7.E0(qh7Var.k) == qh7.E0(qh7Var2.k) && qh7Var.i1() == qh7Var2.i1()) {
                this.F0 = false;
                float f = o17Var.b;
                qh7Var.c0 = f;
                qh7Var.b0 = f;
                qh7Var.d0 = o17Var.c;
                qh7Var.i0 = o17Var.d;
                Q(qh7Var);
                P(qh7Var, false);
                return true;
            }
        }
        return false;
    }

    public final void Z() {
        qh7 qh7Var;
        a1d a1dVar = this.m0;
        if (a1dVar == null || (qh7Var = this.y0) == null || this.k0) {
            return;
        }
        if (a1dVar.d == null || a1dVar.Q != 2) {
            a1dVar.g0();
        } else {
            l(false, false, false, false);
            Q(qh7Var);
        }
    }

    public final void a() {
        qh7 qh7Var;
        ArrayList arrayList = this.V0;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        ArrayList arrayList3 = this.X0;
        arrayList3.clear();
        int i = this.Y0;
        if (i < 0 || i >= arrayList.size()) {
            qh7Var = null;
        } else {
            qh7Var = (qh7) arrayList.get(this.Y0);
            arrayList2.remove(this.Y0);
        }
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            int nextInt = Utilities.b.nextInt(arrayList2.size());
            arrayList3.add((qh7) arrayList2.get(nextInt));
            arrayList2.remove(nextInt);
        }
        if (qh7Var != null) {
            arrayList3.add(qh7Var);
            this.Y0 = arrayList3.size() - 1;
        }
    }

    public final boolean b() {
        qh7 qh7Var = this.y0;
        if (qh7Var != null) {
            return ((!qh7Var.U3() && !qh7.d5(this.y0.k) && !this.y0.s4()) || this.y0.e5() || this.y0.r4()) ? false : true;
        }
        return false;
    }

    public final void c(qh7 qh7Var) {
        if (qh7Var == null || this.f0.isEmpty()) {
            return;
        }
        for (int i = 0; i < this.f0.size(); i++) {
            q17 q17Var = (q17) this.f0.get(i);
            qh7 qh7Var2 = q17Var.a;
            if (qh7Var2.U(qh7Var) && qh7Var2.K1 == qh7Var.K1) {
                if (i == 0) {
                    synchronized (this.b) {
                        q17Var.b.W = true;
                    }
                    return;
                } else {
                    this.d0.remove((q17) this.f0.remove(i));
                    e(true);
                    return;
                }
            }
        }
    }

    public final void d(qh7 qh7Var) {
        int requestAudioFocus;
        byte b = (qh7.d5(qh7Var.k) || qh7Var.s4()) ? this.P ? (byte) 3 : (byte) 2 : (byte) 1;
        if (this.Y != b) {
            this.Y = b;
            if (b == 3) {
                requestAudioFocus = t48.s0.requestAudioFocus(this, 0, 1);
            } else {
                requestAudioFocus = t48.s0.requestAudioFocus(this, 3, (b != 2 || xwa.A0) ? 1 : 3);
            }
            if (requestAudioFocus == 1) {
                this.b0 = (byte) 2;
            }
        }
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xp7 xp7Var;
        qh7 qh7Var;
        ArrayList arrayList;
        int indexOf;
        int i3 = 0;
        if (i == v28.a2 || i == v28.T1) {
            String str = (String) objArr[0];
            qh7 qh7Var2 = this.y0;
            if (qh7Var2 != null && qh7Var2.K1 == i2 && mk4.t(null, qh7Var2.I0()).equals(str)) {
                if (this.E0) {
                    this.F0 = true;
                    Q(this.y0);
                    return;
                } else {
                    if (this.H0 == null) {
                        try {
                            mk4.I(yuc.w0);
                            this.H0 = y20.a(mk4.P(this.y0.k, false, true));
                            return;
                        } catch (Exception e) {
                            rk4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
            }
            return;
        }
        if (i == v28.v) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            long longValue = ((Long) objArr[1]).longValue();
            ArrayList arrayList2 = (ArrayList) objArr[0];
            qh7 qh7Var3 = this.y0;
            if (qh7Var3 != null && longValue == qh7Var3.k.peer_id.channel_id && arrayList2.contains(Integer.valueOf(qh7Var3.i1()))) {
                l(true, true, false, false);
            }
            ArrayList arrayList3 = this.i0;
            if (arrayList3 == null || arrayList3.isEmpty() || longValue != ((qh7) this.i0.get(0)).k.peer_id.channel_id) {
                return;
            }
            while (i3 < arrayList2.size()) {
                Integer num = (Integer) arrayList2.get(i3);
                qh7 qh7Var4 = (qh7) this.j0.get(num.intValue());
                this.j0.remove(num.intValue());
                if (qh7Var4 != null) {
                    this.i0.remove(qh7Var4);
                }
                i3++;
            }
            return;
        }
        if (i == v28.g0) {
            long longValue2 = ((Long) objArr[0]).longValue();
            qh7 qh7Var5 = this.y0;
            if (qh7Var5 == null || qh7.E0(qh7Var5.k) != longValue2) {
                return;
            }
            l(false, true, false, false);
            return;
        }
        int i4 = v28.M0;
        int[] iArr = this.f1;
        HashMap hashMap = this.W0;
        ArrayList arrayList4 = this.V0;
        if (i == i4) {
            long longValue3 = ((Long) objArr[0]).longValue();
            long longValue4 = ((Long) objArr[3]).longValue();
            qh7 qh7Var6 = this.y0;
            if (qh7Var6 != null && qh7Var6.U3() && qh7.E0(this.y0.k) == longValue3 && this.e1 == longValue4 && !this.y0.r1) {
                ArrayList arrayList5 = (ArrayList) objArr[1];
                ArrayList arrayList6 = (ArrayList) objArr[2];
                arrayList4.addAll(0, arrayList5);
                arrayList4.addAll(arrayList6);
                int size = arrayList4.size();
                for (int i5 = 0; i5 < size; i5++) {
                    qh7 qh7Var7 = (qh7) arrayList4.get(i5);
                    hashMap.put(Integer.valueOf(qh7Var7.i1()), qh7Var7);
                    iArr[0] = Math.min(iArr[0], qh7Var7.i1());
                }
                s0();
                if (xwa.J0) {
                    a();
                } else {
                    qh7 qh7Var8 = this.y0;
                    if (qh7Var8 != null && (indexOf = arrayList4.indexOf(qh7Var8)) >= 0) {
                        this.Y0 = indexOf;
                    }
                }
                this.d1 = ConnectionsManager.generateClassGuid();
                return;
            }
            return;
        }
        int i6 = v28.X;
        int i7 = v28.N0;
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
                qh7 qh7Var9 = (qh7) arrayList7.get(i9);
                if (!qh7Var9.e5() && !hashMap.containsKey(Integer.valueOf(qh7Var9.i1()))) {
                    i8++;
                    arrayList4.add(0, qh7Var9);
                    hashMap.put(Integer.valueOf(qh7Var9.i1()), qh7Var9);
                    iArr[c] = Math.min(iArr[c], qh7Var9.i1());
                }
            }
            s0();
            int indexOf2 = arrayList4.indexOf(this.y0);
            if (indexOf2 >= 0) {
                this.Y0 = indexOf2;
            }
            this.b1 = false;
            if (xwa.J0) {
                a();
            }
            if (i8 != 0) {
                v28.f(this.y0.K1).k(i7, Integer.valueOf(i8));
                return;
            }
            return;
        }
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue() || (arrayList = this.i0) == null || arrayList.isEmpty() || ((Long) objArr[0]).longValue() != qh7.E0(((qh7) this.i0.get(0)).k)) {
                return;
            }
            ArrayList arrayList8 = (ArrayList) objArr[1];
            while (i3 < arrayList8.size()) {
                qh7 qh7Var10 = (qh7) arrayList8.get(i3);
                if ((qh7.d5(qh7Var10.k) || qh7Var10.s4()) && !qh7Var10.e5() && !qh7Var10.r4() && (!this.h0 || (qh7Var10.k.media_unread && !qh7Var10.Z3()))) {
                    this.i0.add(qh7Var10);
                    this.j0.put(qh7Var10.i1(), qh7Var10);
                }
                i3++;
            }
            return;
        }
        if (i == v28.Q4) {
            a1d a1dVar = (a1d) objArr[0];
            if (this.I0 == a1dVar || this.m0 == a1dVar) {
                return;
            }
            qh7 qh7Var11 = this.y0;
            if (qh7Var11 != null && H(qh7Var11) && !G() && (qh7Var11.U3() || qh7.d5(qh7Var11.k))) {
                this.l0 = true;
            }
            P(qh7Var11, true);
            return;
        }
        if (i == v28.a4 && (xp7Var = this.U0) != null && objArr[0] == xp7Var) {
            int size2 = xp7Var.c.size() - arrayList4.size();
            arrayList4.clear();
            arrayList4.addAll(this.U0.c);
            s0();
            if (xwa.J0) {
                a();
            } else {
                qh7 qh7Var12 = this.y0;
                if (qh7Var12 != null) {
                    int indexOf3 = arrayList4.indexOf(qh7Var12);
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
                            Q((qh7) arrayList4.get(0));
                        }
                    }
                }
            }
            if (size2 == 0 || (qh7Var = this.y0) == null) {
                return;
            }
            v28.f(qh7Var.K1).k(i7, Integer.valueOf(size2));
        }
    }

    public final void e(boolean z) {
        q17 q17Var;
        if (this.d0.isEmpty()) {
            q17Var = null;
            this.e0 = null;
        } else {
            q17Var = (q17) this.d0.get(0);
            this.e0 = q17Var;
        }
        if (q17Var != null || z) {
            if (VideoEncodingService.e == null) {
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) VideoEncodingService.class));
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            }
            if (z) {
                q17 q17Var2 = x().e0;
                VideoEncodingService videoEncodingService = VideoEncodingService.e;
                if (videoEncodingService.b != q17Var2) {
                    if (q17Var2 != null) {
                        videoEncodingService.a(q17Var2);
                    } else {
                        videoEncodingService.stopSelf();
                    }
                }
            }
        }
    }

    public final boolean e0(qh7 qh7Var, boolean z, boolean z2, boolean z3) {
        bzc bzcVar = qh7Var != null ? qh7Var.r0 : null;
        if (qh7Var != null && bzcVar != null) {
            ArrayList arrayList = this.f0;
            if (z) {
                if (arrayList.isEmpty()) {
                    new File(qh7Var.k.attachPath).delete();
                }
            }
            q17 q17Var = new q17();
            q17Var.a = qh7Var;
            q17Var.c = qh7Var.K1;
            q17Var.b = bzcVar;
            q17Var.d = z3;
            arrayList.add(q17Var);
            if (z2) {
                this.d0.add(q17Var);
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
        gx3 q = gx3.q(i);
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
        ArrayList arrayList = xwa.J0 ? this.X0 : this.V0;
        if (arrayList == null || arrayList.size() < 2) {
            return;
        }
        boolean z = this.U0 != null ? !xwa.K0 : xwa.K0;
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
        qh7 qh7Var = (qh7) arrayList.get(i2);
        File file = null;
        if (!TextUtils.isEmpty(qh7Var.k.attachPath)) {
            File file2 = new File(qh7Var.k.attachPath);
            if (file2.exists()) {
                file = file2;
            }
        }
        if (file != null) {
            P = file;
        } else {
            mk4.I(i);
            P = mk4.P(qh7Var.k, false, true);
        }
        P.exists();
        if (P == file || P.exists() || !qh7Var.U3()) {
            return;
        }
        mk4.I(i).a0(qh7Var.I0(), qh7Var, 0, qh7.f6(qh7Var.k) ? 2 : 0);
    }

    public final void f0(qh7 qh7Var, float f) {
        qh7 qh7Var2 = this.y0;
        if ((this.m0 == null && this.I0 == null) || qh7Var == null || qh7Var2 == null || !K(qh7Var)) {
            return;
        }
        try {
            a1d a1dVar = this.m0;
            if (a1dVar != null) {
                long U = a1dVar.U();
                if (U == -9223372036854775807L) {
                    this.x0 = f;
                } else {
                    qh7Var2.b0 = f;
                    long j = (int) (U * f);
                    this.m0.p0(j, false);
                    qh7Var2.e0 = j;
                    if (!this.K1) {
                        hq.x(j);
                    }
                }
            } else {
                a1d a1dVar2 = this.I0;
                if (a1dVar2 != null) {
                    a1dVar2.o0((long) (a1dVar2.U() * f));
                    if (!this.K1) {
                        hq.x((long) (this.I0.U() * f));
                    }
                }
            }
            v28.f(qh7Var.K1).k(v28.k2, Integer.valueOf(qh7Var2.i1()), Float.valueOf(f));
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void g(int i) {
        File P;
        ArrayList arrayList = this.i0;
        if (arrayList != null) {
            if (arrayList.size() >= 2) {
                qh7 qh7Var = (qh7) this.i0.get(1);
                String str = qh7Var.k.attachPath;
                File file = null;
                if (str != null && str.length() > 0) {
                    File file2 = new File(qh7Var.k.attachPath);
                    if (file2.exists()) {
                        file = file2;
                    }
                }
                if (file != null) {
                    P = file;
                } else {
                    mk4.I(i);
                    P = mk4.P(qh7Var.k, false, true);
                }
                P.exists();
                if (P == file || P.exists()) {
                    return;
                }
                mk4.I(i).a0(qh7Var.I0(), qh7Var, 0, qh7.f6(qh7Var.k) ? 2 : 0);
            }
        }
    }

    public final void g0(qh7 qh7Var, long j) {
        long j2;
        qh7 qh7Var2 = this.y0;
        if ((this.m0 == null && this.I0 == null) || qh7Var == null) {
            return;
        }
        int i = qh7Var.K1;
        if (qh7Var2 == null || !K(qh7Var)) {
            return;
        }
        try {
            a1d a1dVar = this.m0;
            if (a1dVar != null) {
                j2 = a1dVar.U();
                if (j2 != -9223372036854775807L) {
                    qh7Var2.b0 = Utilities.l(j / j2);
                }
                this.m0.p0(j, false);
                qh7Var2.e0 = j;
                qh7Var2.i0 = (int) (j / 1000);
                if (!this.K1) {
                    hq.x(j);
                }
            } else {
                a1d a1dVar2 = this.I0;
                if (a1dVar2 != null) {
                    j2 = a1dVar2.U();
                    this.I0.o0(j);
                    if (!this.K1) {
                        hq.x(j);
                    }
                } else {
                    j2 = 1;
                }
            }
            if (j2 != 0) {
                v28.f(i).k(v28.k2, Integer.valueOf(qh7Var2.i1()), Float.valueOf(Utilities.l(j / j2)));
                if (this.k0) {
                    v28.f(i).k(v28.g2, Integer.valueOf(qh7Var2.i1()), Float.valueOf(qh7Var2.b0));
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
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
        e5a e5aVar = this.L0;
        if (!z) {
            if (e5aVar == null) {
                r0(u());
            }
            if (this.L0 == null || this.P0.getParent() == null) {
                return;
            }
            E();
            this.R0.removeView(this.P0);
            return;
        }
        Bitmap d = e5aVar != null ? e5aVar.a.d() : null;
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
                this.P0.addView(this.M0, eff.c(-1.0f, -1));
            }
            e5a e5aVar2 = this.L0;
            if (e5aVar2 != null) {
                this.L0 = null;
                e5aVar2.b();
            }
        }
    }

    public final void j() {
        l(true, true, false, false);
        this.H0 = null;
        this.F0 = false;
        for (int i = 0; i < 4; i++) {
            gx3 q = gx3.q(i);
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
        boolean z = xwa.J0;
        if (i == 2) {
            xwa.J0 = true;
            xwa.K0 = false;
        } else if (i == 1) {
            xwa.K0 = true;
            xwa.J0 = false;
        } else {
            xwa.K0 = false;
            xwa.J0 = false;
        }
        MediaController x = x();
        qh7 qh7Var = x.y0;
        if (qh7Var != null && qh7Var.U3()) {
            x.f(x.y0.K1);
        }
        SharedPreferences.Editor edit = cq7.g1().edit();
        edit.putBoolean("shuffleMusic", xwa.J0);
        edit.putBoolean("playOrderReversed", xwa.K0);
        edit.apply();
        boolean z2 = xwa.J0;
        if (z != z2) {
            if (z2) {
                a();
                return;
            }
            qh7 qh7Var2 = this.y0;
            if (qh7Var2 != null) {
                int indexOf = this.V0.indexOf(qh7Var2);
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
                qh7 qh7Var = this.y0;
                cn.h3(new ev(this, qh7Var, qh7Var.b0, (byte) 1), 50L);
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
        a1d a1dVar = this.m0;
        if (a1dVar != null) {
            a1dVar.u0(Math.round(f * 10.0f) / 10.0f);
        } else {
            a1d a1dVar2 = this.I0;
            if (a1dVar2 != null) {
                a1dVar2.u0(Math.round(f * 10.0f) / 10.0f);
            }
        }
        SharedPreferences.Editor putFloat = cq7.g1().edit().putFloat(z ? "musicPlaybackSpeed" : "playbackSpeed", f);
        if (z) {
            f2 = this.w0;
            str = "fastMusicPlaybackSpeed";
        } else {
            f2 = this.v0;
            str = "fastPlaybackSpeed";
        }
        putFloat.putFloat(str, f2).commit();
        v28.e().k(v28.S4, new Object[0]);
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
        e5a e5aVar;
        qh7 qh7Var;
        int i = v28.l2;
        if (z2 && Y()) {
            return;
        }
        boolean z6 = false;
        if (this.m0 != null) {
            i17 i17Var = this.A0;
            if (i17Var != null) {
                i17Var.a();
                this.A0 = null;
            }
            ValueAnimator valueAnimator = this.H1;
            if (valueAnimator != null) {
                valueAnimator.removeAllUpdateListeners();
                this.H1.cancel();
            }
            if (hq.w() || !this.m0.c0() || (qh7Var = this.y0) == null || qh7.d5(qh7Var.k)) {
                try {
                    this.m0.l0();
                } catch (Exception e) {
                    rk4.g(e, true);
                }
            } else {
                a1d a1dVar = this.m0;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.G1, 0.0f);
                ofFloat.addUpdateListener(new gm(this, a1dVar, (byte) 20));
                ofFloat.addListener(new qo4((Object) a1dVar, (byte) 26));
                ofFloat.setDuration(300L);
                ofFloat.start();
            }
            this.m0 = null;
            d7c.N1(this.y0);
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
                qh7 qh7Var2 = this.y0;
                this.z0 = qh7Var2;
                v28.f(qh7Var2.K1).k(i, this.y0, Boolean.TRUE);
            } else {
                long S = this.I0.S();
                qh7 qh7Var3 = this.y0;
                if (qh7Var3 != null && qh7.X4(qh7Var3.k) && S > 0) {
                    qh7 qh7Var4 = this.y0;
                    qh7Var4.d0 = (int) S;
                    v28.f(qh7Var4.K1).k(i, this.y0, Boolean.FALSE);
                }
                this.I0.l0();
                this.I0 = null;
            }
            try {
                this.N0.getWindow().clearFlags(128);
            } catch (Exception e2) {
                rk4.g(e2, true);
            }
            if (this.y0 != null && !z4) {
                cn.r(this.g1);
                mk4.I(this.y0.K1).c0(this.y0.I0(), true, false);
            }
        }
        y0();
        this.k0 = false;
        qh7 qh7Var5 = this.y0;
        if (qh7Var5 != null) {
            if (this.E0) {
                mk4.I(qh7Var5.K1).g(this.y0.I0());
            }
            qh7 qh7Var6 = this.y0;
            if (z) {
                qh7Var6.T5();
                v28.f(qh7Var6.K1).k(v28.g2, Integer.valueOf(this.y0.i1()), 0);
            }
            this.y0 = null;
            this.E0 = false;
            if (z) {
                t48.s0.abandonAudioFocus(this);
                this.Y = (byte) 0;
                ArrayList arrayList = this.i0;
                int i2 = -1;
                if (arrayList != null) {
                    if (!z3 || (i2 = arrayList.indexOf(qh7Var6)) < 0) {
                        this.i0 = null;
                        this.j0 = null;
                    } else {
                        this.i0.remove(i2);
                        this.j0.remove(qh7Var6.i1());
                        if (this.i0.isEmpty()) {
                            this.i0 = null;
                            this.j0 = null;
                        }
                    }
                }
                ArrayList arrayList2 = this.i0;
                if (arrayList2 == null || i2 >= arrayList2.size()) {
                    if ((qh7.d5(qh7Var6.k) || qh7Var6.s4()) && qh7Var6.i1() != 0 && this.P && this.s != null && this.R && xwa.k(true)) {
                        this.r = true;
                        int currentAccount = this.s.getCurrentAccount();
                        long a = this.s.a();
                        wx1 wx1Var = this.s;
                        qh7 qh7Var7 = wx1Var.q4;
                        int classGuid = wx1Var.getClassGuid();
                        wx1 wx1Var2 = this.s;
                        pma e7 = wx1Var2 != null ? wx1Var2.e7() : null;
                        wx1 wx1Var3 = this.s;
                        long q7 = wx1Var3 != null ? wx1Var3.q7() : 0L;
                        wx1 wx1Var4 = this.s;
                        w0(currentAccount, a, null, qh7Var7, null, classGuid, false, e7, q7, wx1Var4 != null ? wx1Var4.C5 : null);
                        this.S = true;
                    }
                    z5 = false;
                    v28.f(qh7Var6.K1).k(v28.h2, Integer.valueOf(qh7Var6.i1()), Boolean.valueOf(z2));
                    e5a e5aVar2 = this.L0;
                    if (e5aVar2 != null) {
                        this.L0 = null;
                        e5aVar2.a.b();
                    }
                } else {
                    qh7 qh7Var8 = (qh7) this.i0.get(i2);
                    Q(qh7Var8);
                    if (!qh7Var8.s4() && (e5aVar = this.L0) != null) {
                        this.L0 = null;
                        e5aVar.a.b();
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
        if (!z6 && z3 && !xwa.k(true)) {
            wx1 wx1Var5 = this.s;
            z0(wx1Var5, z5, z5);
            this.s = wx1Var5;
        }
        if (!z2 || hq.f() == null) {
            return;
        }
        try {
            lg1 c = lg1.c(hq.f());
            if (c != null) {
                c.b().b(true);
            }
        } catch (Exception e3) {
            rk4.g(e3, true);
        }
    }

    public final void l0() {
        try {
            float f = this.b0 != 1 ? 1.0f : 0.2f;
            a1d a1dVar = this.m0;
            if (a1dVar != null) {
                a1dVar.B0(hq.w() ? 0.0f : f * this.G1);
                return;
            }
            a1d a1dVar2 = this.I0;
            if (a1dVar2 != null) {
                if (hq.w()) {
                    f = 0.0f;
                }
                a1dVar2.B0(f);
            }
        } catch (Exception e) {
            rk4.g(e, true);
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

    public final boolean m0(ArrayList arrayList, qh7 qh7Var, long j, boolean z, m17 m17Var, long j2) {
        HashMap hashMap;
        qh7 qh7Var2 = this.y0;
        ArrayList arrayList2 = this.V0;
        if (qh7Var2 == qh7Var) {
            int indexOf = arrayList2.indexOf(qh7Var);
            if (indexOf >= 0) {
                this.Y0 = indexOf;
            }
            return Q(qh7Var);
        }
        this.Z0 = !z;
        this.c1 = j;
        this.F0 = !arrayList2.isEmpty();
        m();
        this.G0 = m17Var;
        this.e1 = j2;
        boolean z2 = false;
        if (!arrayList.isEmpty() && im3.B(qh7.E0(((qh7) arrayList.get(0)).k))) {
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
            qh7 qh7Var3 = (qh7) arrayList.get(size);
            if (qh7Var3.U3()) {
                int i1 = qh7Var3.i1();
                if (i1 > 0 || z2) {
                    i = Math.min(i, i1);
                    i2 = Math.max(i2, i1);
                }
                arrayList2.add(qh7Var3);
                hashMap.put(Integer.valueOf(i1), qh7Var3);
            }
            size--;
        }
        s0();
        int indexOf2 = arrayList2.indexOf(qh7Var);
        this.Y0 = indexOf2;
        if (indexOf2 == -1) {
            m();
            this.Y0 = arrayList2.size();
            arrayList2.add(qh7Var);
            hashMap.put(Integer.valueOf(qh7Var.i1()), qh7Var);
        }
        if (qh7Var.U3() && !qh7Var.r1) {
            if (xwa.J0) {
                a();
            }
            if (z) {
                if (this.G0 == null) {
                    final i57 e0 = i57.e0(qh7Var.K1);
                    final long E0 = qh7.E0(qh7Var.k);
                    final long j3 = this.e1;
                    final long j4 = i;
                    final long j5 = i2;
                    e0.getMessagesStorage().a.b(new Runnable() { // from class: m47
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
                            m47 m47Var = this;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = new ArrayList();
                            int i3 = 0;
                            while (true) {
                                i57 i57Var = i57.this;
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
                                        SQLiteDatabase sQLiteDatabase = i57Var.getMessagesStorage().b;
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
                                        rk4.g(e, true);
                                        cn.g3(new d55(i57Var, j7, arrayList3, arrayList5, j6));
                                    }
                                } else {
                                    arrayList3 = arrayList4;
                                    if (i4 == 0) {
                                        if (im3.B(j7)) {
                                            SQLiteDatabase sQLiteDatabase2 = i57Var.getMessagesStorage().b;
                                            Locale locale2 = Locale.US;
                                            sQLiteCursor2 = sQLiteDatabase2.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j7 + " AND +mid > " + j8 + " AND type = 4 ORDER BY date DESC, mid DESC LIMIT 1000", new Object[0]);
                                        } else {
                                            SQLiteDatabase sQLiteDatabase3 = i57Var.getMessagesStorage().b;
                                            Locale locale3 = Locale.US;
                                            sQLiteCursor2 = sQLiteDatabase3.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j7 + " AND +mid < " + j8 + " AND type = 4 ORDER BY date DESC, mid DESC LIMIT 1000", new Object[0]);
                                        }
                                    } else if (im3.B(j7)) {
                                        SQLiteDatabase sQLiteDatabase4 = i57Var.getMessagesStorage().b;
                                        Locale locale4 = Locale.US;
                                        r1 = 0;
                                        sQLiteCursor = sQLiteDatabase4.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j7 + " AND +mid < " + j9 + " AND type = 4 ORDER BY date DESC, mid DESC LIMIT 1000", new Object[0]);
                                        while (sQLiteCursor.next()) {
                                            try {
                                                NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(r1);
                                                if (byteBufferValue != 0) {
                                                    TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r1), r1);
                                                    TLdeserialize.readAttachPath(byteBufferValue, i57Var.getUserConfig().n);
                                                    byteBufferValue.reuse();
                                                    if (qh7.W3(TLdeserialize)) {
                                                        TLdeserialize.id = sQLiteCursor.intValue(1);
                                                        TLdeserialize.dialog_id = j7;
                                                        z3 = false;
                                                        arrayList6.add(0, new qh7(i57Var.currentAccount, TLdeserialize, false, true));
                                                    } else {
                                                        z3 = false;
                                                    }
                                                } else {
                                                    z3 = r1;
                                                }
                                                r1 = z3;
                                            } catch (Exception e2) {
                                                e = e2;
                                                rk4.g(e, true);
                                                cn.g3(new d55(i57Var, j7, arrayList3, arrayList5, j6));
                                            }
                                        }
                                        sQLiteCursor.dispose();
                                        i3 = i4 + 1;
                                        m47Var = this;
                                        arrayList4 = arrayList3;
                                    } else {
                                        SQLiteDatabase sQLiteDatabase5 = i57Var.getMessagesStorage().b;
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
                                m47Var = this;
                                arrayList4 = arrayList3;
                                cn.g3(new d55(i57Var, j7, arrayList3, arrayList5, j6));
                            }
                            arrayList3 = arrayList4;
                            cn.g3(new d55(i57Var, j7, arrayList3, arrayList5, j6));
                        }
                    });
                } else {
                    this.d1 = ConnectionsManager.generateClassGuid();
                }
            }
        }
        return Q(qh7Var);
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
        i57.e0(this.j1).F1(this.m1, this.n1, null);
        if (this.v1 == 1) {
            cpa f = cpa.f(this.h1, null, file.getAbsolutePath(), this.m1, this.q1, this.r1, null, null, null, null, this.w1, this.x1, 0, this.y1 ? Integer.MAX_VALUE : 0, null, null, false);
            f.T = this.o1;
            f.V = this.p1;
            f.H = this.s1;
            f.K = this.t1;
            f.S = 0L;
            j17 j17Var = this.L1;
            this.L1 = null;
            int i = this.j1;
            if (j17Var == null) {
                epa.B(i).q0(f);
            } else {
                tf5 tf5Var = new tf5((Object) j17Var, (Object) f, i, (byte) 7);
                if (j17Var.a) {
                    tf5Var.run();
                } else {
                    j17Var.d = tf5Var;
                    cn.h3(new q46(j17Var, (byte) 29), 3000L);
                }
            }
        } else {
            this.L1 = null;
        }
        v28 f2 = v28.f(this.j1);
        int i2 = v28.t2;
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
        qu4 qu4Var;
        e5a e5aVar = this.L0;
        if (e5aVar == null || (qu4Var = e5aVar.a.e) == null || qu4Var.Q == z || qu4Var.k == null) {
            return;
        }
        qu4Var.Q = z;
        if (z) {
            qu4Var.d();
        }
        AnimatorSet animatorSet = qu4Var.R;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        qu4Var.R = animatorSet2;
        animatorSet2.setDuration(150L);
        qu4Var.R.setInterpolator(k93.f);
        qu4Var.R.playTogether(ObjectAnimator.ofFloat(qu4Var.k, (Property<pu4, Float>) View.ALPHA, z ? 0.0f : 1.0f), ObjectAnimator.ofFloat(qu4Var.k, (Property<pu4, Float>) View.SCALE_X, z ? 0.8f : 1.0f), ObjectAnimator.ofFloat(qu4Var.k, (Property<pu4, Float>) View.SCALE_Y, z ? 0.8f : 1.0f));
        qu4Var.R.start();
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
        cn.g3(new l53((Object) this, i, (byte) 22));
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
        qh7 qh7Var;
        if (this.T && VoIPService.getSharedInstance() == null) {
            if (sensorEvent.sensor.getType() == 8) {
                if (e41.a) {
                    rk4.b("proximity changed to " + sensorEvent.values[0] + " max value = " + sensorEvent.sensor.getMaximumRange());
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
                                boolean z5 = e41.a;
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
            boolean z6 = (this.B0 || this.y0 != null || !xwa.k(z) || !a.w || this.Q || !this.R || this.s == null || this.a0) ? false : z;
            boolean z7 = (xwa.k(false) && (qh7Var = this.y0) != null && (qh7.d5(qh7Var.k) || this.y0.s4())) ? z : false;
            boolean z8 = this.M;
            boolean z9 = (this.I == 6 || this.w || System.currentTimeMillis() - this.x < 60) ? z : false;
            boolean z10 = (this.P || this.r) ? z : false;
            boolean z11 = ((z9 || z10) && !t() && !VoIPService.isAnyKindOfCallActive() && (z6 || z7) && !PhotoViewer.r0().W0()) ? z : false;
            PowerManager.WakeLock wakeLock = this.d;
            if (wakeLock != null) {
                if (wakeLock.isHeld()) {
                    if (!z11) {
                        if (e41.a) {
                            rk4.b("wake lock releasing (proximityDetected=" + z8 + ", accelerometerDetected=" + z9 + ", alreadyPlaying=" + z10 + ")");
                        }
                        this.d.release();
                    }
                } else if (z11) {
                    if (e41.a) {
                        rk4.b("wake lock acquiring (proximityDetected=" + z8 + ", accelerometerDetected=" + z9 + ", alreadyPlaying=" + z10 + ")");
                    }
                    this.d.acquire();
                }
            }
            if (this.M) {
                if (z11) {
                    if (z6 && this.A1 == null) {
                        if (!this.r) {
                            if (e41.a) {
                                rk4.b("start record");
                            }
                            this.P = z;
                            if (!D()) {
                                wx1 wx1Var = this.s;
                                ArrayList arrayList2 = wx1Var.Q6;
                                ju1 ju1Var = wx1Var.e0;
                                if (ju1Var == null || !ju1Var.c1()) {
                                    int size = arrayList2.size() - 1;
                                    while (true) {
                                        if (size >= 0) {
                                            qh7 qh7Var2 = (qh7) arrayList2.get(size);
                                            if ((qh7.d5(qh7Var2.k) || qh7Var2.s4()) && qh7Var2.k.media_unread && !qh7Var2.Z3()) {
                                                MediaController x = x();
                                                if (x().Q(qh7Var2)) {
                                                    z3 = true;
                                                    arrayList = wx1Var.p6(qh7Var2, true);
                                                } else {
                                                    z3 = true;
                                                    arrayList = null;
                                                }
                                                x.q0(arrayList, z3);
                                            } else {
                                                size--;
                                            }
                                        } else if (wx1Var.getParentActivity() != null && wx1Var.getParentActivity().checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                            wx1Var.getParentActivity().requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 3);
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
                        if (e41.a) {
                            rk4.b("start listen");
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
                        if (e41.a) {
                            rk4.b("start listen by proximity only");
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
                    if (e41.a) {
                        rk4.b("stop record");
                    }
                    U(false);
                    this.r = false;
                    this.S = false;
                } else if (this.P) {
                    if (e41.a) {
                        rk4.b("stop listen");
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
        AudioManager audioManager = t48.s0;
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
                qh7 qh7Var = (qh7) this.i0.get(i);
                this.j0.put(qh7Var.i1(), qh7Var);
            }
        }
    }

    public final void r0(Bitmap bitmap) {
        if (this.I0 != null) {
            e5a e5aVar = this.L0;
            if (e5aVar != null) {
                e5aVar.a.e();
            } else {
                if (this.N0 == null) {
                    return;
                }
                e5a e5aVar2 = new e5a();
                lu8 lu8Var = e5aVar2.a;
                this.L0 = e5aVar2;
                try {
                    e5aVar2.b = lu8Var.i(this.N0, bitmap, true);
                } catch (Exception e) {
                    rk4.g(e, true);
                }
                if (e5aVar2.b == null) {
                    this.L0 = null;
                    lu8Var.b();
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
        Collections.sort(this.V0, new gm6((byte) 4));
    }

    public final void t0(boolean z) {
        qh7 qh7Var = this.y0;
        if (qh7Var != null) {
            v28.f(qh7Var.K1).k(v28.v2, Boolean.valueOf(this.P));
            a1d a1dVar = this.I0;
            if (a1dVar != null) {
                a1dVar.w0(this.P ? 0 : 3);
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
            a1d a1dVar2 = this.m0;
            boolean z2 = a1dVar2 != null;
            qh7 qh7Var2 = this.y0;
            float f = qh7Var2.b0;
            int i = qh7Var2.j0;
            if (z || a1dVar2 == null || !a1dVar2.c0() || i * f > 1.0f) {
                qh7Var2.b0 = f;
            } else {
                qh7Var2.b0 = 0.0f;
            }
            l(false, true, false, false);
            Q(qh7Var2);
            if (z) {
                if (z2) {
                    cn.h3(new ht6((Object) this, (Object) qh7Var2, (byte) 16), 100L);
                } else {
                    P(qh7Var2, true);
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
                rk4.g(th, true);
            }
        }
        return null;
    }

    public final void u0(qh7 qh7Var) {
        synchronized (this.D0) {
            Timer timer = this.C0;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.C0 = null;
                } catch (Exception e) {
                    rk4.g(e, true);
                }
            }
            qh7Var.W0();
            Timer timer2 = new Timer();
            this.C0 = timer2;
            timer2.schedule(new e33(this, qh7Var, (byte) 2), 0L, 17L);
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
    public final em2 v() {
        FileOutputStream fileOutputStream;
        bm2 bm2Var;
        bm2 bm2Var2;
        ?? r11;
        qh7 qh7Var = this.y0;
        FileOutputStream fileOutputStream2 = null;
        String str = null;
        if (qh7Var != null) {
            ?? r2 = 1;
            r2 = 1;
            String C1 = qh7Var.C1(true);
            String A1 = this.y0.A1(true);
            TLRPC.Document I0 = this.y0.I0();
            if (this.y0.s4() || qh7.X4(this.y0.k) || this.y0.U3()) {
                qh7 qh7Var2 = this.y0;
                File file = (!qh7Var2.y0 || qh7Var2.k == null) ? null : new File(this.y0.k.attachPath);
                if (file == null || !file.exists()) {
                    mk4.I(this.y0.K1);
                    file = mk4.P(this.y0.k, false, true);
                }
                if (file != null && file.exists()) {
                    String x1 = this.y0.x1();
                    Uri parse = Uri.parse("file://" + file.getAbsolutePath());
                    k67 k67Var = new k67(0);
                    y20 y20Var = this.H0;
                    if (y20Var != null) {
                        if (!TextUtils.isEmpty(y20Var.c)) {
                            k67Var.b("com.google.android.gms.cast.metadata.TITLE", this.H0.c);
                        }
                        if (!TextUtils.isEmpty(this.H0.d)) {
                            k67Var.b("com.google.android.gms.cast.metadata.ARTIST", this.H0.d);
                        }
                        if (!TextUtils.isEmpty(this.H0.f)) {
                            k67Var.b("com.google.android.gms.cast.metadata.ALBUM_TITLE", this.H0.f);
                        }
                        if (!TextUtils.isEmpty(this.H0.e)) {
                            k67Var.b("com.google.android.gms.cast.metadata.ALBUM_ARTIST", this.H0.e);
                        }
                        if (!TextUtils.isEmpty(this.H0.m)) {
                            k67Var.b("com.google.android.gms.cast.metadata.COMPOSER", this.H0.m);
                        }
                        short s = this.H0.k;
                        Bundle bundle = k67Var.b;
                        if (s != 0) {
                            r11 = "com.google.android.gms.cast.metadata.DISC_NUMBER";
                            k67.d(2, "com.google.android.gms.cast.metadata.DISC_NUMBER");
                            bundle.putInt("com.google.android.gms.cast.metadata.DISC_NUMBER", s);
                        }
                        short s2 = this.H0.j;
                        FileOutputStream fileOutputStream3 = r11;
                        if (s2 != 0) {
                            k67.d(2, "com.google.android.gms.cast.metadata.TRACK_NUMBER");
                            bundle.putInt("com.google.android.gms.cast.metadata.TRACK_NUMBER", s2);
                            fileOutputStream3 = "com.google.android.gms.cast.metadata.TRACK_NUMBER";
                        }
                        y20 y20Var2 = this.H0;
                        if (y20Var2.o != null) {
                            File file2 = y20Var2.q;
                            if (file2 == null || !file2.exists()) {
                                file2 = crb.w(yuc.w0, "jpg");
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
                                                rk4.g(e, true);
                                                fileOutputStream3 = fileOutputStream;
                                            }
                                        } catch (Exception e2) {
                                            e = e2;
                                            rk4.g(e, true);
                                            if (fileOutputStream != null) {
                                                try {
                                                    fileOutputStream.close();
                                                } catch (Exception e3) {
                                                    rk4.g(e3, true);
                                                }
                                            }
                                            file2 = null;
                                            fileOutputStream3 = fileOutputStream;
                                            r2 = this.H0;
                                            r2.q = file2;
                                            if (file2 != null) {
                                                ma7 ma7Var = (ma7) zl2.Q().b;
                                                bm2Var = (bm2) ma7Var.b;
                                                if (bm2Var != null) {
                                                }
                                                str = "/file" + Utilities.c.nextLong();
                                                bm2Var2 = (bm2) ma7Var.b;
                                                if (bm2Var2 == null) {
                                                }
                                                bm2Var2.k(file2, str);
                                                k67Var.a.add(new ckd(Uri.parse(bm2.i(bm2.h(), str)), 0, 0));
                                            }
                                            cm2 cm2Var = new cm2(x1, parse, "/player_" + this.y0.i1());
                                            cm2Var.e = C1;
                                            cm2Var.f = A1;
                                            cm2Var.h = k67Var;
                                            return new em2(new dm2(cm2Var));
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        fileOutputStream2 = fileOutputStream3;
                                        if (fileOutputStream2 != null) {
                                            try {
                                                fileOutputStream2.close();
                                            } catch (Exception e4) {
                                                rk4.g(e4, r2);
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
                                ma7 ma7Var2 = (ma7) zl2.Q().b;
                                bm2Var = (bm2) ma7Var2.b;
                                if (bm2Var != null) {
                                    Pair pair = bm2Var.i;
                                    if ((pair == null ? null : (File) pair.second) != null) {
                                        if (TextUtils.equals((pair == null ? null : (File) pair.second).getAbsolutePath(), file2.getAbsolutePath())) {
                                            Pair pair2 = ((bm2) ma7Var2.b).i;
                                            if (pair2 != null) {
                                                str = (String) pair2.first;
                                            }
                                            k67Var.a.add(new ckd(Uri.parse(bm2.i(bm2.h(), str)), 0, 0));
                                        }
                                    }
                                }
                                str = "/file" + Utilities.c.nextLong();
                                bm2Var2 = (bm2) ma7Var2.b;
                                if (bm2Var2 == null) {
                                    bm2Var2 = new bm2();
                                    ma7Var2.b = bm2Var2;
                                }
                                bm2Var2.k(file2, str);
                                k67Var.a.add(new ckd(Uri.parse(bm2.i(bm2.h(), str)), 0, 0));
                            }
                        }
                    }
                    cm2 cm2Var2 = new cm2(x1, parse, "/player_" + this.y0.i1());
                    cm2Var2.e = C1;
                    cm2Var2.f = A1;
                    cm2Var2.h = k67Var;
                    return new em2(new dm2(cm2Var2));
                }
            }
            a1d a1dVar = this.I0;
            if (a1dVar != null) {
                return a1dVar.Q(jz6.q(new StringBuilder(), I0 != null ? I0.id : this.y0.i1(), ""), C1, A1);
            }
            a1d a1dVar2 = this.m0;
            if (a1dVar2 != null) {
                return a1dVar2.Q(jz6.q(new StringBuilder(), I0 != null ? I0.id : this.y0.i1(), ""), C1, A1);
            }
        }
        return null;
    }

    public final void v0(wx1 wx1Var) {
        if (wx1Var != null) {
            if ((this.f == null && this.n == null) || this.e == null) {
                return;
            }
            if (!xwa.k(false)) {
                qh7 qh7Var = this.y0;
                if (qh7Var == null) {
                    return;
                }
                if (!qh7.d5(qh7Var.k) && !this.y0.s4()) {
                    return;
                }
            }
            this.s = wx1Var;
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
            Utilities.e.b(new o07(this, (byte) 3));
            this.T = true;
        }
    }

    public final void w0(int i, long j, qh7 qh7Var, qh7 qh7Var2, TL_stories.StoryItem storyItem, int i2, boolean z, pma pmaVar, long j2, fk7 fk7Var) {
        qh7 qh7Var3 = this.y0;
        boolean z2 = (qh7Var3 == null || !H(qh7Var3) || G()) ? false : true;
        this.B0 = z;
        W(true);
        try {
            this.O0.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (this.B1 && !V()) {
            cn.g3(new wx2(i, i2, (byte) 5));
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
        this.p1 = fk7Var;
        this.n1 = qh7Var2 == null ? 0L : qh7.i2(i, qh7Var2.k, false, false);
        this.q1 = qh7Var;
        this.r1 = qh7Var2;
        this.s1 = storyItem;
        this.t1 = pmaVar;
        this.k1 = null;
        this.l1 = 0L;
        this.v1 = (byte) 0;
        this.A1 = new p07(this, i, j, i2, (byte) 0);
        cn.h3(this.A1, z2 ? 500L : 50L);
    }

    public final void x0() {
        if (this.f0.isEmpty()) {
            return;
        }
        byte b = 0;
        q17 q17Var = (q17) this.f0.get(0);
        bzc bzcVar = q17Var.b;
        synchronized (this.b) {
            if (bzcVar != null) {
                bzcVar.W = false;
            }
        }
        new Thread(new r17(q17Var, b)).start();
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
                    rk4.g(e, true);
                }
            }
        }
    }

    public final long z(qh7 qh7Var) {
        qh7 qh7Var2 = this.y0;
        if ((this.m0 != null || this.I0 != null) && qh7Var != null && qh7Var2 != null && K(qh7Var)) {
            try {
                a1d a1dVar = this.m0;
                if (a1dVar != null) {
                    return a1dVar.S();
                }
                a1d a1dVar2 = this.I0;
                if (a1dVar2 != null) {
                    return a1dVar2.S();
                }
            } catch (Exception unused) {
            }
        }
        return -1L;
    }

    public final void z0(wx1 wx1Var, boolean z, boolean z2) {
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
        if ((this.f == null && this.n == null) || this.e == null || this.s != wx1Var) {
            return;
        }
        this.s = null;
        this.T = false;
        this.w = false;
        this.M = false;
        this.r = false;
        this.P = false;
        Utilities.e.b(new o07(this, b));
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
