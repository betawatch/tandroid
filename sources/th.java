// default package

import android.content.Context;
import android.content.Intent;
import android.graphics.RectF;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class th implements te, qi7, ne3, qn3, sf7, pcf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ th(yc ycVar, rjf rjfVar, Context context, boolean z) {
        this.a = (byte) 8;
        this.d = ycVar;
        this.e = rjfVar;
        this.c = context;
        this.b = z;
    }

    @Override // ne3
    public final wd9 b(int i, i8f i8fVar, int[] iArr) {
        qe3 qe3Var = (qe3) this.c;
        le3 le3Var = (le3) this.d;
        int[] iArr2 = (int[]) this.e;
        qe3Var.getClass();
        fe3 fe3Var = new fe3(qe3Var, le3Var);
        int i2 = iArr2[i];
        tr5 p = vr5.p();
        for (int i3 = 0; i3 < i8fVar.a; i3++) {
            p.c(new he3(i, i8fVar, i3, le3Var, iArr[i3], this.b, fe3Var, i2));
        }
        return p.g();
    }

    @Override // pcf
    public final void c(Exception exc) {
        fg9 fg9Var = (fg9) this.c;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
        aa0 aa0Var = (aa0) this.e;
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (this.b) {
            boolean z = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new e49(fg9Var, countDownLatch, (byte) 23)).start();
            ExecutorService executorService = dkf.a;
            boolean z2 = false;
            try {
                long j = 2000000000;
                long nanoTime = System.nanoTime() + 2000000000;
                while (true) {
                    try {
                        try {
                            countDownLatch.await(j, TimeUnit.NANOSECONDS);
                            break;
                        } catch (InterruptedException unused) {
                            j = nanoTime - System.nanoTime();
                            z2 = true;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (z) {
                            Thread.currentThread().interrupt();
                        }
                        throw th;
                    }
                }
                if (z2) {
                    Thread.currentThread().interrupt();
                }
            } catch (Throwable th2) {
                th = th2;
                z = z2;
            }
        }
        taskCompletionSource.trySetResult(aa0Var);
    }

    @Override // qn3
    public final void f(jxb jxbVar, String str) {
        xo3 xo3Var = (xo3) this.c;
        rn3 rn3Var = (rn3) this.d;
        rn3 rn3Var2 = (rn3) this.e;
        if (xo3Var.r != 4) {
            return;
        }
        if (str != null) {
            pm.i3(new ov2(xo3Var, str, rn3Var2, (byte) 11), Math.max(0L, (xo3Var.Z + 1200) - SystemClock.uptimeMillis()));
            return;
        }
        xo3Var.K(3);
        xo3Var.N = rn3Var;
        xo3Var.I.f(false);
        xo3Var.j(0L, 240L);
        if (!this.b) {
            xo3Var.M = null;
        }
        xo3Var.w.e(rn3Var.a(), false);
        xo3Var.w.setRevert(xo3Var.M != null);
        xo3Var.H(false);
        xo3.L(jxbVar);
    }

    @Override // sf7
    public final boolean i(jxb jxbVar) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean[] zArr = (boolean[]) this.d;
        e eVar = (e) this.e;
        RectF rectF = ProfileActivity.o7;
        return profileActivity.a3(zArr, this.b, eVar, jxbVar);
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        switch (this.a) {
            case 0:
                boolean z = this.b;
                Context context = (Context) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                au2 au2Var = (au2) this.e;
                if (!z) {
                    atomicBoolean.set(true);
                    au2Var.accept(Boolean.TRUE);
                    break;
                } else {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        context.startActivity(intent);
                        break;
                    } catch (Exception e) {
                        qe4.g(e, true);
                        return;
                    }
                }
            case 1:
                wu1 wu1Var = (wu1) this.c;
                gg7 gg7Var = (gg7) this.d;
                CharSequence charSequence = (CharSequence) this.e;
                boolean z2 = this.b;
                wu1Var.getClass();
                gg7Var.E2 = 1;
                gg7.g1().edit().putInt("secretWebpage2", wu1Var.getMessagesController().E2).commit();
                wu1Var.e6 = null;
                wu1Var.Fb(charSequence, z2);
                break;
            case 7:
                boolean z3 = this.b;
                jf7 jf7Var = (jf7) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                lm9 lm9Var = (lm9) this.e;
                int i2 = lm9Var.b;
                if (!z3) {
                    jf7Var.run();
                    break;
                } else {
                    String trim = editTextBoldCursor.getText().toString().trim();
                    if (!TextUtils.isEmpty(trim)) {
                        hkc d = lm9Var.d();
                        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
                        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
                        if ((inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile ? ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType).user_id : 0L) > 0) {
                            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = new TL_keyboard.TL_inlineButtonTypeUserProfile();
                            hkc d2 = lm9Var.d();
                            TL_keyboard.PageButton pageButton2 = (d2 == null || i2 < 0 || i2 >= d2.buttons.size()) ? null : d2.buttons.get(i2);
                            TL_keyboard.InlineButtonType inlineButtonType2 = pageButton2 != null ? pageButton2.type : null;
                            tL_inlineButtonTypeUserProfile.user_id = inlineButtonType2 instanceof TL_keyboard.TL_inlineButtonTypeUserProfile ? ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType2).user_id : 0L;
                            lm9Var.a(trim, tL_inlineButtonTypeUserProfile);
                            break;
                        }
                    }
                }
                break;
            default:
                yc ycVar = (yc) this.d;
                rjf rjfVar = (rjf) this.e;
                Context context2 = (Context) this.c;
                boolean z4 = this.b;
                String trim2 = ycVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim2) && !TextUtils.isEmpty(pm.N3(trim2.toString()))) {
                    pm.x1(ycVar);
                    bf bfVar2 = new bf(3, z4 ? null : new j63(), context2);
                    bfVar2.r(250L);
                    rjfVar.a(trim2, new av6((Object) bfVar2, (Object) bfVar, (Object) ycVar, (byte) 18));
                    break;
                } else {
                    ycVar.setErrorText(".");
                    pm.F3(-6.0f, ycVar, null);
                    dy0.H.a();
                    pm.J3(ycVar);
                    break;
                }
                break;
        }
    }

    @Override // qi7
    public final void run(long j) {
        zn2 zn2Var = (zn2) this.c;
        bf bfVar = (bf) this.d;
        String str = (String) this.e;
        bfVar.dismiss();
        if (j == 0) {
            return;
        }
        zn2Var.b = -j;
        zn2Var.c = zn2Var.getMessagesController().O0(Long.valueOf(j));
        zn2Var.e0(str, this.b);
    }

    public /* synthetic */ th(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ th(e eVar, ss7 ss7Var, CharSequence charSequence, boolean z, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = ss7Var;
        this.e = charSequence;
        this.b = z;
    }

    public /* synthetic */ th(boolean z, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
