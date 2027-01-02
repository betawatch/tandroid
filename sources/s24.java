// default package

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.Window;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class s24 implements pt4 {
    public static s24 H;
    public static HashMap I;
    public static final String[] f = {"/dev/socket/genyd", "/dev/socket/baseband_genyd"};
    public static final String[] h = {"goldfish"};
    public static final String[] n = {"/dev/socket/qemud", "/dev/qemu_pipe"};
    public static final String[] r = {"ueventd.android_x86.rc", "x86.prop", "ueventd.ttVM_x86.rc", "init.ttVM_x86.rc", "fstab.ttVM_x86", "fstab.vbox86", "init.vbox86.rc", "ueventd.vbox86.rc"};
    public static final String[] s = {"fstab.andy", "ueventd.andy.rc"};
    public static final String[] w = {"fstab.nox", "init.nox.rc", "ueventd.nox.rc", "/BigNoxGameHD", "/YSLauncher"};
    public static final String[] x = {"/Android/data/com.bluestacks.home", "/Android/data/com.bluestacks.settings"};
    public static final r24[] y = {new r24("init.svc.qemud", null, (byte) 0), new r24("init.svc.qemu-props", null, (byte) 0), new r24("qemu.hw.mainkeys", null, (byte) 0), new r24("qemu.sf.fake_camera", null, (byte) 0), new r24("qemu.sf.lcd_density", null, (byte) 0), new r24("ro.bootloader", "unknown", (byte) 0), new r24("ro.bootmode", "unknown", (byte) 0), new r24("ro.hardware", "goldfish", (byte) 0), new r24("ro.kernel.android.qemud", null, (byte) 0), new r24("ro.kernel.qemu.gles", null, (byte) 0), new r24("ro.kernel.qemu", "1", (byte) 0), new r24("ro.product.device", "generic", (byte) 0), new r24("ro.product.model", "sdk", (byte) 0), new r24("ro.product.name", "sdk", (byte) 0), new r24("ro.serialno", null, (byte) 0)};
    public final /* synthetic */ byte a;
    public boolean b;
    public boolean c;
    public Object d;
    public Object e;

    public s24(Context context) {
        this.a = (byte) 0;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.d = context;
        arrayList.add("com.google.android.launcher.layouts.genymotion");
        arrayList.add("com.bluestacks");
        arrayList.add("com.bignox.app");
        arrayList.add("com.vphone.launcher");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d() {
        boolean z;
        boolean z2 = false;
        if (!Build.BOARD.toLowerCase().contains("nox") && !Build.BOOTLOADER.toLowerCase().contains("nox") && !Build.FINGERPRINT.startsWith("generic")) {
            String str = Build.MODEL;
            if (!str.toLowerCase().contains("google_sdk") && !str.toLowerCase().contains("droid4x") && !str.toLowerCase().contains("emulator") && !str.contains("Android SDK built for x86") && !Build.MANUFACTURER.toLowerCase().contains("genymotion")) {
                String str2 = Build.HARDWARE;
                if (!str2.toLowerCase().contains("goldfish") && !str2.toLowerCase().contains("vbox86") && !str2.toLowerCase().contains("android_x86") && !str2.toLowerCase().contains("nox") && !str2.toLowerCase().contains("ranchu")) {
                    String str3 = Build.PRODUCT;
                    if (!str3.equals("sdk") && !str3.equals("google_sdk") && !str3.equals("sdk_x86") && !str3.equals("vbox86p") && !str3.toLowerCase().contains("nox") && !Build.SERIAL.toLowerCase().contains("nox")) {
                        z = false;
                        if (!z) {
                            if (Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic")) {
                                z2 = true;
                            }
                            boolean z3 = z | z2;
                            if (!z3) {
                                return z3 | "google_sdk".equals(Build.PRODUCT);
                            }
                        }
                        return true;
                    }
                }
            }
        }
        z = true;
        if (!z) {
        }
        return true;
    }

    public static s24 l(Context context) {
        if (context == null) {
            ld6.l("Context must not be null.");
            return null;
        }
        s24 s24Var = H;
        if (s24Var != null) {
            return s24Var;
        }
        s24 s24Var2 = new s24(context.getApplicationContext());
        H = s24Var2;
        return s24Var2;
    }

    public final void a() {
        if (this.b) {
            return;
        }
        this.b = true;
        j();
    }

    public final boolean b(int i) {
        SparseArray sparseArray = (SparseArray) this.d;
        boolean z = this.c;
        ku1 ku1Var = (ku1) this.e;
        ArrayList arrayList = ku1Var.R6;
        int i2 = i - ku1Var.H0.N;
        if (i2 < 0 || i2 >= arrayList.size()) {
            return false;
        }
        n57 n57Var = (n57) arrayList.get(i2);
        if (n57Var.U == s92.a) {
            return !z ? sparseArray.get(n57Var.j1(), null) == null : sparseArray.get(n57Var.j1(), null) != null;
        }
        return false;
    }

    public final boolean c() {
        String str;
        Context context = (Context) this.d;
        re.b(context, "android.permission.READ_PHONE_STATE");
        if (e(1, f) || e(2, s) || e(3, w) || e(4, x)) {
            return true;
        }
        File[] fileArr = {new File("/proc/tty/drivers"), new File("/proc/cpuinfo")};
        for (int i = 0; i < 2; i++) {
            File file = fileArr[i];
            if (file.exists() && file.canRead()) {
                byte[] bArr = new byte[1024];
                try {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    fileInputStream.read(bArr);
                    fileInputStream.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (new String(bArr).contains(h[0])) {
                    return true;
                }
            }
        }
        if (e(5, n)) {
            return true;
        }
        if (re.b(context, "android.permission.INTERNET") == 0) {
            String[] strArr = {"/system/bin/netcfg"};
            StringBuilder sb = new StringBuilder();
            try {
                ProcessBuilder processBuilder = new ProcessBuilder(strArr);
                processBuilder.directory(new File("/system/bin/"));
                processBuilder.redirectErrorStream(true);
                InputStream inputStream = processBuilder.start().getInputStream();
                byte[] bArr2 = new byte[1024];
                while (inputStream.read(bArr2) != -1) {
                    sb.append(new String(bArr2));
                }
                inputStream.close();
            } catch (Exception unused) {
            }
            String sb2 = sb.toString();
            if (!TextUtils.isEmpty(sb2)) {
                for (String str2 : sb2.split("\n")) {
                    if ((str2.contains("wlan0") || str2.contains("tunl0") || str2.contains("eth0")) && str2.contains("10.0.2.15")) {
                        return true;
                    }
                }
            }
        }
        int i2 = 0;
        for (int i3 = 0; i3 < 15; i3++) {
            r24 r24Var = y[i3];
            String str3 = r24Var.b;
            try {
                Class<?> loadClass = context.getClassLoader().loadClass("android.os.SystemProperties");
                str = (String) loadClass.getMethod("get", String.class).invoke(loadClass, str3);
            } catch (Exception unused2) {
                str = null;
            }
            String str4 = r24Var.c;
            if (str4 == null && str != null) {
                i2++;
            }
            if (str4 != null && str.contains(str4)) {
                i2++;
            }
        }
        return i2 >= 5 && e(6, r);
    }

    public final boolean e(int i, String[] strArr) {
        File file;
        for (String str : strArr) {
            if (re.b((Context) this.d, "android.permission.READ_EXTERNAL_STORAGE") != 0) {
                file = new File(str);
            } else if ((str.contains("/") && i == 3) || i == 4) {
                file = new File(Environment.getExternalStorageDirectory() + str);
            } else {
                file = new File(str);
            }
            if (file.exists()) {
                return true;
            }
        }
        return false;
    }

    public final void f() {
        if (this.b) {
            return;
        }
        this.b = true;
        c55 c55Var = (c55) this.d;
        if (c55Var != null) {
            c55Var.run();
        }
        a55 a55Var = (a55) this.e;
        if (a55Var == null || this.c) {
            return;
        }
        a55Var.run();
    }

    public final void g() {
        if (this.b) {
            this.b = false;
            j();
        }
    }

    public final boolean h() {
        if (this.b) {
            return this.c;
        }
        boolean z = true;
        try {
            this.b = true;
            boolean z2 = this.c;
            if (!z2) {
                z2 = d();
                this.c = z2;
            }
            if (!z2) {
                z2 = c();
                this.c = z2;
            }
            if (!z2) {
                ArrayList arrayList = (ArrayList) this.e;
                if (!arrayList.isEmpty()) {
                    PackageManager packageManager = ((Context) this.d).getPackageManager();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage((String) obj);
                        if (launchIntentForPackage != null && !packageManager.queryIntentActivities(launchIntentForPackage, 65536).isEmpty()) {
                            break;
                        }
                    }
                }
                z = false;
                this.c = z;
                z2 = z;
            }
            if (z2) {
                return z2;
            }
            boolean a = rcg.a();
            this.c = a;
            return a;
        } catch (Exception unused) {
            return false;
        }
    }

    public final void i() {
        sc4.N.b(new xa1((Object) this, this.b, (String) this.d, this.c, (byte) 2));
    }

    public final void j() {
        boolean z = this.b && ((wk4) this.e).run();
        if (z != this.c) {
            this.c = z;
            int i = z ? 1 : -1;
            Window window = (Window) this.d;
            HashMap hashMap = I;
            if (hashMap == null) {
                hashMap = new HashMap();
                I = hashMap;
            }
            Integer num = (Integer) hashMap.get(window);
            int max = Math.max(0, (num == null ? 0 : num.intValue()) + i);
            HashMap hashMap2 = I;
            if (max <= 0) {
                hashMap2.remove(window);
            } else {
                hashMap2.put(window, Integer.valueOf(max));
            }
            if (window != null) {
                HashMap hashMap3 = I;
                if (hashMap3 == null || hashMap3.get(window) == null) {
                    window.clearFlags(TLObject.FLAG_13);
                    pm.j2();
                } else {
                    window.addFlags(TLObject.FLAG_13);
                    pm.j2();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(float f2, float f3, int i, boolean z) {
        z89 N;
        ku1 ku1Var = (ku1) this.e;
        ArrayList arrayList = ku1Var.R6;
        SparseArray[] sparseArrayArr = ku1Var.t6;
        int i2 = i - ku1Var.H0.N;
        if (this.c) {
            z = !z;
        }
        if (i2 < 0 || i2 >= arrayList.size()) {
            return;
        }
        n57 n57Var = (n57) arrayList.get(i2);
        if (z) {
            if (sparseArrayArr[0].indexOfKey(n57Var.j1()) >= 0 || sparseArrayArr[1].indexOfKey(n57Var.j1()) >= 0) {
                return;
            }
        } else if (sparseArrayArr[0].indexOfKey(n57Var.j1()) < 0 && sparseArrayArr[1].indexOfKey(n57Var.j1()) < 0) {
            return;
        }
        if (n57Var.U == s92.a) {
            if (z) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() >= 100) {
                    this.b = true;
                    N = ku1Var.E0.N(i);
                    if (N != null) {
                        View view = N.a;
                        if (view instanceof nb2) {
                            ku1Var.cb(view, f2, f3, false);
                            return;
                        }
                    }
                    ku1Var.J4(n57Var, false, true);
                    ku1Var.cd();
                    ku1Var.be(false);
                }
            }
            this.b = false;
            N = ku1Var.E0.N(i);
            if (N != null) {
            }
            ku1Var.J4(n57Var, false, true);
            ku1Var.cd();
            ku1Var.be(false);
        }
    }

    @Override // pt4
    public final void onSuccess(Object obj) {
        fy6 fy6Var = (fy6) obj;
        gz6 gz6Var = ((yz6) this.e).j;
        vz6 vz6Var = new vz6(this, fy6Var, this.b, this.c, (ey6) this.d, (byte) 0);
        gz6Var.getClass();
        vz6Var.run();
    }

    public final String toString() {
        switch (this.a) {
            case 3:
                StringBuilder p = qm8.p("CodecInfo{type=", (this.b ? "Video" : "Audio").concat(this.c ? "Decoder" : "Encoder"), ", configurationFormat=");
                p.append((String) this.d);
                p.append(", name=");
                p.append((String) this.e);
                p.append('}');
                return p.toString();
            default:
                return super.toString();
        }
    }

    @Override // pt4
    public final void m0(Throwable th) {
    }

    public s24(Window window, wk4 wk4Var) {
        this.a = (byte) 5;
        this.b = false;
        this.c = false;
        this.d = window;
        this.e = wk4Var;
    }

    public s24(String str, String str2, boolean z, boolean z2) {
        this.a = (byte) 3;
        this.d = str;
        this.b = z;
        this.c = z2;
        this.e = str2;
    }

    public s24(ki0 ki0Var) {
        this.a = (byte) 2;
        ki0Var.getClass();
        this.d = ki0Var;
        this.e = new du6();
    }

    public s24(c55 c55Var, a55 a55Var) {
        this.a = (byte) 7;
        this.d = c55Var;
        this.e = a55Var;
    }

    public /* synthetic */ s24() {
        this.a = (byte) 8;
    }

    public s24(sc4 sc4Var, boolean z, String str, boolean z2) {
        this.a = (byte) 4;
        this.e = sc4Var;
        this.b = z;
        this.d = str;
        this.c = z2;
    }

    public s24(yz6 yz6Var, ey6 ey6Var, boolean z, boolean z2) {
        this.a = (byte) 6;
        this.e = yz6Var;
        this.d = ey6Var;
        this.b = z;
        this.c = z2;
    }

    public s24(ku1 ku1Var, boolean z, SparseArray sparseArray) {
        this.a = (byte) 1;
        this.e = ku1Var;
        this.c = z;
        this.d = sparseArray;
    }
}
