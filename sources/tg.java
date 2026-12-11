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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tg implements ud, tk7, rf3, go3, wh7, qdc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ tg(ddb ddbVar, qkc qkcVar, Context context, boolean z) {
        this.a = (byte) 8;
        this.d = ddbVar;
        this.e = qkcVar;
        this.c = context;
        this.b = z;
    }

    @Override // qdc
    public final void a(Exception exc) {
        oj9 oj9Var = (oj9) this.c;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
        l90 l90Var = (l90) this.e;
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (this.b) {
            boolean z = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new yi9(oj9Var, countDownLatch, (byte) 3)).start();
            ExecutorService executorService = clc.a;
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
        taskCompletionSource.trySetResult(l90Var);
    }

    @Override // wh7
    public final boolean b(TLRPC.TL_error tL_error) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean[] zArr = (boolean[]) this.d;
        e eVar = (e) this.e;
        RectF rectF = ProfileActivity.s7;
        return profileActivity.P2(zArr, this.b, eVar, tL_error);
    }

    @Override // go3
    public final void d(TLRPC.TL_error tL_error, String str) {
        kp3 kp3Var = (kp3) this.c;
        ho3 ho3Var = (ho3) this.d;
        ho3 ho3Var2 = (ho3) this.e;
        if (kp3Var.r != 4) {
            return;
        }
        if (str != null) {
            am.g3(new d13(kp3Var, str, ho3Var2, (byte) 10), Math.max(0L, (kp3Var.W + 1200) - SystemClock.uptimeMillis()));
            return;
        }
        kp3Var.J(3);
        kp3Var.K = ho3Var;
        kp3Var.F.f(false);
        kp3Var.l(0L, 240L);
        if (!this.b) {
            kp3Var.J = null;
        }
        kp3Var.w.e(ho3Var.a(), false);
        kp3Var.w.setRevert(kp3Var.J != null);
        kp3Var.G(false);
        kp3.K(tL_error);
    }

    @Override // rf3
    public final dh9 f(int i, z9c z9cVar, int[] iArr) {
        uf3 uf3Var = (uf3) this.c;
        pf3 pf3Var = (pf3) this.d;
        int[] iArr2 = (int[]) this.e;
        uf3Var.getClass();
        jf3 jf3Var = new jf3(uf3Var, pf3Var);
        int i2 = iArr2[i];
        yt5 p = bu5.p();
        for (int i3 = 0; i3 < z9cVar.a; i3++) {
            p.c(new lf3(i, z9cVar, i3, pf3Var, iArr[i3], this.b, jf3Var, i2));
        }
        return p.f();
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        switch (this.a) {
            case 0:
                boolean z = this.b;
                Context context = (Context) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                tv2 tv2Var = (tv2) this.e;
                if (!z) {
                    atomicBoolean.set(true);
                    tv2Var.accept(Boolean.TRUE);
                    break;
                } else {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        context.startActivity(intent);
                        break;
                    } catch (Exception e) {
                        lf4.g(e, true);
                        return;
                    }
                }
            case 1:
                hw1 hw1Var = (hw1) this.c;
                li7 li7Var = (li7) this.d;
                CharSequence charSequence = (CharSequence) this.e;
                boolean z2 = this.b;
                hw1Var.getClass();
                li7Var.B2 = 1;
                li7.e1().edit().putInt("secretWebpage2", hw1Var.getMessagesController().B2).commit();
                hw1Var.Z5 = null;
                hw1Var.vb(charSequence, z2);
                break;
            case 7:
                boolean z3 = this.b;
                nh7 nh7Var = (nh7) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                zp9 zp9Var = (zp9) this.e;
                int i2 = zp9Var.b;
                if (!z3) {
                    nh7Var.run();
                    break;
                } else {
                    String trim = editTextBoldCursor.getText().toString().trim();
                    if (!TextUtils.isEmpty(trim)) {
                        TL_iv.pageBlockButtonRow d = zp9Var.d();
                        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
                        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
                        if ((inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile ? ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType).user_id : 0L) > 0) {
                            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = new TL_keyboard.TL_inlineButtonTypeUserProfile();
                            TL_iv.pageBlockButtonRow d2 = zp9Var.d();
                            TL_keyboard.PageButton pageButton2 = (d2 == null || i2 < 0 || i2 >= d2.buttons.size()) ? null : d2.buttons.get(i2);
                            TL_keyboard.InlineButtonType inlineButtonType2 = pageButton2 != null ? pageButton2.type : null;
                            tL_inlineButtonTypeUserProfile.user_id = inlineButtonType2 instanceof TL_keyboard.TL_inlineButtonTypeUserProfile ? ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType2).user_id : 0L;
                            zp9Var.a(trim, tL_inlineButtonTypeUserProfile);
                            break;
                        }
                    }
                }
                break;
            default:
                ddb ddbVar = (ddb) this.d;
                qkc qkcVar = (qkc) this.e;
                Context context2 = (Context) this.c;
                boolean z4 = this.b;
                String trim2 = ddbVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim2) && !TextUtils.isEmpty(am.L3(trim2.toString()))) {
                    am.w1(ddbVar);
                    ce ceVar2 = new ce(3, z4 ? null : new e83(), context2);
                    ceVar2.r(250L);
                    qkcVar.a(trim2, new xs7((Object) ceVar2, (Object) ceVar, (Object) ddbVar, (byte) 12));
                    break;
                } else {
                    ddbVar.setErrorText(".");
                    am.D3(-6.0f, ddbVar, null);
                    gy0.E.a();
                    am.H3(ddbVar);
                    break;
                }
                break;
        }
    }

    @Override // tk7
    public final void run(long j) {
        pp2 pp2Var = (pp2) this.c;
        ce ceVar = (ce) this.d;
        String str = (String) this.e;
        ceVar.dismiss();
        if (j == 0) {
            return;
        }
        pp2Var.b = -j;
        pp2Var.c = pp2Var.getMessagesController().M0(Long.valueOf(j));
        pp2Var.a0(str, this.b);
    }

    public /* synthetic */ tg(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ tg(e eVar, nu7 nu7Var, CharSequence charSequence, boolean z, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = nu7Var;
        this.e = charSequence;
        this.b = z;
    }

    public /* synthetic */ tg(boolean z, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
