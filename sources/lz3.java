// default package

import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class lz3 {
    public static final Object i = new Object();
    public static volatile lz3 j;
    public final ReentrantReadWriteLock a;
    public final et b;
    public volatile byte c;
    public final Handler d;
    public final bk e;
    public final kz3 f;
    public final boolean g;
    public final dd3 h;

    public lz3(yq4 yq4Var) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.a = reentrantReadWriteLock;
        this.c = (byte) 3;
        kz3 kz3Var = yq4Var.a;
        this.f = kz3Var;
        boolean z = yq4Var.b;
        this.g = z;
        this.h = yq4Var.c;
        this.d = new Handler(Looper.getMainLooper());
        this.b = new et(0);
        bk bkVar = new bk(this);
        this.e = bkVar;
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
                kz3Var.b(new hz3(bkVar));
            } catch (Throwable th2) {
                d(th2);
            }
        }
    }

    public static lz3 a() {
        lz3 lz3Var;
        synchronized (i) {
            lz3Var = j;
            if (!(lz3Var != null)) {
                throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
            }
        }
        return lz3Var;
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
            xob.c("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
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
            bk bkVar = this.e;
            lz3 lz3Var = (lz3) bkVar.b;
            try {
                lz3Var.f.b(new hz3(bkVar));
            } catch (Throwable th) {
                lz3Var.d(th);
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
            this.d.post(new jz3(arrayList, this.c, th));
        } catch (Throwable th2) {
            this.a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x0163, code lost:
    
        if (r0 != false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0168, code lost:
    
        ((pva) r13).b();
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
        nfc[] nfcVarArr;
        mhc mhcVar = null;
        if (!(b() == 1)) {
            xob.c("Not initialized yet");
            return null;
        }
        if (i2 < 0) {
            zf6.i("start cannot be negative");
            return null;
        }
        if (i3 < 0) {
            zf6.i("end cannot be negative");
            return null;
        }
        if (!(i2 <= i3)) {
            zf6.i("start should be <= than end");
            return null;
        }
        if (charSequence == null) {
            return null;
        }
        if (!(i2 <= charSequence.length())) {
            zf6.i("start should be < than charSequence length");
            return null;
        }
        if (!(i3 <= charSequence.length())) {
            zf6.i("end should be < than charSequence length");
            return null;
        }
        if (charSequence.length() != 0 && i2 != i3) {
            aj2 aj2Var = (aj2) this.e.a;
            aj2Var.getClass();
            boolean z = charSequence instanceof pva;
            if (z) {
                ((pva) charSequence).a();
            } else {
                try {
                    if (!(charSequence instanceof Spannable)) {
                        if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(i2 - 1, i3 + 1, nfc.class) <= i3) {
                            mhcVar = new mhc(charSequence);
                        }
                        if (mhcVar != null && (nfcVarArr = (nfc[]) mhcVar.b.getSpans(i2, i3, nfc.class)) != null && nfcVarArr.length > 0) {
                            for (nfc nfcVar : nfcVarArr) {
                                int spanStart = mhcVar.b.getSpanStart(nfcVar);
                                int spanEnd = mhcVar.b.getSpanEnd(nfcVar);
                                if (spanStart != i3) {
                                    mhcVar.removeSpan(nfcVar);
                                }
                                i2 = Math.min(spanStart, i2);
                                i3 = Math.max(spanEnd, i3);
                            }
                        }
                        if (i2 == i3 && i2 < charSequence.length()) {
                            s04 s04Var = new s04((rk7) ((ofa) aj2Var.b).c);
                            int codePointAt = Character.codePointAt(charSequence, i2);
                            mhc mhcVar2 = mhcVar;
                            int i5 = 0;
                            loop1: while (true) {
                                i4 = i2;
                                while (i2 < i3 && i5 < Integer.MAX_VALUE) {
                                    int a = s04Var.a(codePointAt);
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
                                        if (!aj2Var.B(charSequence, i4, i2, ((rk7) s04Var.f).b)) {
                                            if (mhcVar2 == null) {
                                                mhcVar2 = new mhc((Spannable) new SpannableString(charSequence));
                                            }
                                            mhcVar2.setSpan(new nfc(((rk7) s04Var.f).b), i4, i2, 33);
                                            i5++;
                                        }
                                    }
                                }
                            }
                            if (s04Var.a == 2 && ((rk7) s04Var.e).b != null && ((s04Var.c > 1 || s04Var.d()) && i5 < Integer.MAX_VALUE && !aj2Var.B(charSequence, i4, i2, ((rk7) s04Var.e).b))) {
                                if (mhcVar2 == null) {
                                    mhcVar2 = new mhc(charSequence);
                                }
                                mhcVar2.setSpan(new nfc(((rk7) s04Var.e).b), i4, i2, 33);
                            }
                            if (mhcVar2 != null) {
                                return mhcVar2.b;
                            }
                        }
                    }
                } finally {
                    if (z) {
                        ((pva) charSequence).b();
                    }
                }
            }
            mhcVar = new mhc((Spannable) charSequence);
            if (mhcVar != null) {
                while (r6 < r5) {
                }
            }
            if (i2 == i3) {
            }
        }
        return charSequence;
    }

    public final void f(iz3 iz3Var) {
        s4f.a(iz3Var, "initCallback cannot be null");
        this.a.writeLock().lock();
        try {
            if (this.c == 1 || this.c == 2) {
                this.d.post(new jz3(Arrays.asList(iz3Var), this.c, null));
            } else {
                this.b.add(iz3Var);
            }
        } finally {
            this.a.writeLock().unlock();
        }
    }
}
