// default package

import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class c14 {
    public static final Object i = new Object();
    public static volatile c14 j;
    public final ReentrantReadWriteLock a;
    public final du b;
    public volatile byte c;
    public final Handler d;
    public final zk e;
    public final b14 f;
    public final boolean g;
    public final ud3 h;

    public c14(ps4 ps4Var) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.a = reentrantReadWriteLock;
        this.c = (byte) 3;
        b14 b14Var = ps4Var.a;
        this.f = b14Var;
        boolean z = ps4Var.b;
        this.g = z;
        this.h = ps4Var.c;
        this.d = new Handler(Looper.getMainLooper());
        this.b = new du(0);
        zk zkVar = new zk(this);
        this.e = zkVar;
        reentrantReadWriteLock.writeLock().lock();
        if (!z) {
            try {
                this.c = (byte) 0;
            } catch (Throwable th) {
                this.a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (b() == 0) {
            try {
                b14Var.a(new y04(zkVar));
            } catch (Throwable th2) {
                d(th2);
            }
        }
    }

    public static c14 a() {
        c14 c14Var;
        synchronized (i) {
            c14Var = j;
            if (!(c14Var != null)) {
                throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
            }
        }
        return c14Var;
    }

    public final int b() {
        this.a.readLock().lock();
        try {
            return this.c;
        } finally {
            this.a.readLock().unlock();
        }
    }

    public final void c() {
        if (!(this.g)) {
            vce.b("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
            return;
        }
        if (b() == 1) {
            return;
        }
        this.a.writeLock().lock();
        try {
            if (this.c == 0) {
                return;
            }
            this.c = (byte) 0;
            this.a.writeLock().unlock();
            zk zkVar = this.e;
            c14 c14Var = (c14) zkVar.b;
            try {
                c14Var.f.a(new y04(zkVar));
            } catch (Throwable th) {
                c14Var.d(th);
            }
        } finally {
            this.a.writeLock().unlock();
        }
    }

    public final void d(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.a.writeLock().lock();
        try {
            this.c = (byte) 2;
            arrayList.addAll(this.b);
            this.b.clear();
            this.a.writeLock().unlock();
            this.d.post(new a14(arrayList, this.c, th));
        } catch (Throwable th2) {
            this.a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x0163, code lost:
    
        if (r0 != false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0168, code lost:
    
        ((lwa) r13).b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x016e, code lost:
    
        return r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0166, code lost:
    
        if (r0 == false) goto L104;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0086 A[Catch: all -> 0x016f, TryCatch #0 {all -> 0x016f, blocks: (B:28:0x0054, B:30:0x0075, B:32:0x007f, B:34:0x0082, B:36:0x0086, B:38:0x0096, B:40:0x0099, B:44:0x00a6, B:46:0x00ac, B:51:0x00cb, B:73:0x00d6, B:77:0x00e4, B:78:0x00ee, B:63:0x00ff, B:66:0x0106, B:54:0x010b, B:56:0x0116, B:84:0x011d, B:86:0x0121, B:88:0x0129, B:90:0x012d, B:93:0x0135, B:96:0x0143, B:97:0x0149, B:99:0x0159, B:114:0x0050, B:116:0x005d, B:118:0x0061, B:120:0x006e), top: B:113:0x0050 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence e(int i2, int i3, CharSequence charSequence) {
        int i4;
        z2f[] z2fVarArr;
        d5f d5fVar = null;
        if (!(b() == 1)) {
            vce.b("Not initialized yet");
            return null;
        }
        if (i2 < 0) {
            ji6.l("start cannot be negative");
            return null;
        }
        if (i3 < 0) {
            ji6.l("end cannot be negative");
            return null;
        }
        if (!(i2 <= i3)) {
            ji6.l("start should be <= than end");
            return null;
        }
        if (charSequence == null) {
            return null;
        }
        if (!(i2 <= charSequence.length())) {
            ji6.l("start should be < than charSequence length");
            return null;
        }
        if (!(i3 <= charSequence.length())) {
            ji6.l("end should be < than charSequence length");
            return null;
        }
        if (charSequence.length() != 0 && i2 != i3) {
            dy3 dy3Var = (dy3) this.e.a;
            dy3Var.getClass();
            boolean z = charSequence instanceof lwa;
            if (z) {
                ((lwa) charSequence).a();
            } else {
                try {
                    if (!(charSequence instanceof Spannable)) {
                        if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(i2 - 1, i3 + 1, z2f.class) <= i3) {
                            d5fVar = new d5f(charSequence);
                        }
                        if (d5fVar != null && (z2fVarArr = (z2f[]) d5fVar.b.getSpans(i2, i3, z2f.class)) != null && z2fVarArr.length > 0) {
                            for (z2f z2fVar : z2fVarArr) {
                                int spanStart = d5fVar.b.getSpanStart(z2fVar);
                                int spanEnd = d5fVar.b.getSpanEnd(z2fVar);
                                if (spanStart != i3) {
                                    d5fVar.removeSpan(z2fVar);
                                }
                                i2 = Math.min(spanStart, i2);
                                i3 = Math.max(spanEnd, i3);
                            }
                        }
                        if (i2 == i3 && i2 < charSequence.length()) {
                            h24 h24Var = new h24((pm7) ((fha) dy3Var.b).d);
                            int codePointAt = Character.codePointAt(charSequence, i2);
                            d5f d5fVar2 = d5fVar;
                            int i5 = 0;
                            loop1: while (true) {
                                i4 = i2;
                                while (i2 < i3 && i5 < Integer.MAX_VALUE) {
                                    int a = h24Var.a(codePointAt);
                                    if (a == 1) {
                                        i4 += Character.charCount(Character.codePointAt(charSequence, i4));
                                        if (i4 < i3) {
                                            codePointAt = Character.codePointAt(charSequence, i4);
                                        }
                                        i2 = i4;
                                    } else if (a == 2) {
                                        i2 += Character.charCount(codePointAt);
                                        if (i2 < i3) {
                                            codePointAt = Character.codePointAt(charSequence, i2);
                                        }
                                    } else if (a == 3) {
                                        if (!dy3Var.s(charSequence, i4, i2, ((pm7) h24Var.f).b)) {
                                            if (d5fVar2 == null) {
                                                d5fVar2 = new d5f((Spannable) new SpannableString(charSequence));
                                            }
                                            d5fVar2.setSpan(new z2f(((pm7) h24Var.f).b), i4, i2, 33);
                                            i5++;
                                        }
                                    }
                                }
                            }
                            if (h24Var.a == 2 && ((pm7) h24Var.e).b != null && ((h24Var.c > 1 || h24Var.d()) && i5 < Integer.MAX_VALUE && !dy3Var.s(charSequence, i4, i2, ((pm7) h24Var.e).b))) {
                                if (d5fVar2 == null) {
                                    d5fVar2 = new d5f(charSequence);
                                }
                                d5fVar2.setSpan(new z2f(((pm7) h24Var.e).b), i4, i2, 33);
                            }
                            if (d5fVar2 != null) {
                                return d5fVar2.b;
                            }
                        }
                    }
                } finally {
                    if (z) {
                        ((lwa) charSequence).b();
                    }
                }
            }
            d5fVar = new d5f((Spannable) charSequence);
            if (d5fVar != null) {
                while (r6 < r5) {
                }
            }
            if (i2 == i3) {
            }
        }
        return charSequence;
    }

    public final void f(z04 z04Var) {
        kvh.a(z04Var, "initCallback cannot be null");
        this.a.writeLock().lock();
        try {
            if (this.c == 1 || this.c == 2) {
                this.d.post(new a14(Arrays.asList(z04Var), this.c, null));
            } else {
                this.b.add(z04Var);
            }
        } finally {
            this.a.writeLock().unlock();
        }
    }
}
