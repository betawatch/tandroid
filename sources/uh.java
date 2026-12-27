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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uh implements ve, gs7, xi3, fs3, ip7, h8e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ uh(fnb fnbVar, xfe xfeVar, Context context, boolean z) {
        this.a = (byte) 8;
        this.d = fnbVar;
        this.e = xfeVar;
        this.c = context;
        this.b = z;
    }

    @Override // ip7
    public final boolean b(TLRPC.TL_error tL_error) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean[] zArr = (boolean[]) this.d;
        e eVar = (e) this.e;
        RectF rectF = ProfileActivity.o7;
        return profileActivity.a3(zArr, this.b, eVar, tL_error);
    }

    @Override // h8e
    public final void c(Exception exc) {
        es9 es9Var = (es9) this.c;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
        va0 va0Var = (va0) this.e;
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (this.b) {
            boolean z = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new eg9(es9Var, countDownLatch, (byte) 18)).start();
            ExecutorService executorService = jge.a;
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
        taskCompletionSource.trySetResult(va0Var);
    }

    @Override // fs3
    public final void d(TLRPC.TL_error tL_error, String str) {
        mt3 mt3Var = (mt3) this.c;
        gs3 gs3Var = (gs3) this.d;
        gs3 gs3Var2 = (gs3) this.e;
        if (mt3Var.r != 4) {
            return;
        }
        if (str != null) {
            an.i3(new o33(mt3Var, str, gs3Var2, (byte) 10), Math.max(0L, (mt3Var.Z + 1200) - SystemClock.uptimeMillis()));
            return;
        }
        mt3Var.J(3);
        mt3Var.N = gs3Var;
        mt3Var.I.f(false);
        mt3Var.k(0L, 240L);
        if (!this.b) {
            mt3Var.M = null;
        }
        mt3Var.w.e(gs3Var.a(), false);
        mt3Var.w.setRevert(mt3Var.M != null);
        mt3Var.G(false);
        mt3.K(tL_error);
    }

    @Override // xi3
    public final up9 e(int i, i4e i4eVar, int[] iArr) {
        aj3 aj3Var = (aj3) this.c;
        vi3 vi3Var = (vi3) this.d;
        int[] iArr2 = (int[]) this.e;
        aj3Var.getClass();
        pi3 pi3Var = new pi3(aj3Var, vi3Var);
        int i2 = iArr2[i];
        p06 p = r06.p();
        for (int i3 = 0; i3 < i4eVar.a; i3++) {
            p.c(new ri3(i, i4eVar, i3, vi3Var, iArr[i3], this.b, pi3Var, i2));
        }
        return p.g();
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        switch (this.a) {
            case 0:
                boolean z = this.b;
                Context context = (Context) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                fy2 fy2Var = (fy2) this.e;
                if (!z) {
                    atomicBoolean.set(true);
                    fy2Var.accept(Boolean.TRUE);
                    break;
                } else {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        context.startActivity(intent);
                        break;
                    } catch (Exception e) {
                        lk4.g(e, true);
                        return;
                    }
                }
            case 1:
                qx1 qx1Var = (qx1) this.c;
                wp7 wp7Var = (wp7) this.d;
                CharSequence charSequence = (CharSequence) this.e;
                boolean z2 = this.b;
                qx1Var.getClass();
                wp7Var.E2 = 1;
                wp7.g1().edit().putInt("secretWebpage2", qx1Var.getMessagesController().E2).commit();
                qx1Var.e6 = null;
                qx1Var.Fb(charSequence, z2);
                break;
            case 7:
                boolean z3 = this.b;
                zo7 zo7Var = (zo7) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                ry9 ry9Var = (ry9) this.e;
                int i2 = ry9Var.b;
                if (!z3) {
                    zo7Var.run();
                    break;
                } else {
                    String trim = editTextBoldCursor.getText().toString().trim();
                    if (!TextUtils.isEmpty(trim)) {
                        TL_iv.pageBlockButtonRow d = ry9Var.d();
                        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
                        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
                        if ((inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile ? ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType).user_id : 0L) > 0) {
                            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = new TL_keyboard.TL_inlineButtonTypeUserProfile();
                            TL_iv.pageBlockButtonRow d2 = ry9Var.d();
                            TL_keyboard.PageButton pageButton2 = (d2 == null || i2 < 0 || i2 >= d2.buttons.size()) ? null : d2.buttons.get(i2);
                            TL_keyboard.InlineButtonType inlineButtonType2 = pageButton2 != null ? pageButton2.type : null;
                            tL_inlineButtonTypeUserProfile.user_id = inlineButtonType2 instanceof TL_keyboard.TL_inlineButtonTypeUserProfile ? ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType2).user_id : 0L;
                            ry9Var.a(trim, tL_inlineButtonTypeUserProfile);
                            break;
                        }
                    }
                }
                break;
            default:
                fnb fnbVar = (fnb) this.d;
                xfe xfeVar = (xfe) this.e;
                Context context2 = (Context) this.c;
                boolean z4 = this.b;
                String trim2 = fnbVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim2) && !TextUtils.isEmpty(an.N3(trim2.toString()))) {
                    an.x1(fnbVar);
                    df dfVar2 = new df(3, z4 ? null : new ta3(), context2);
                    dfVar2.r(250L);
                    xfeVar.a(trim2, new xm7((Object) dfVar2, (Object) dfVar, (Object) fnbVar, (byte) 16));
                    break;
                } else {
                    fnbVar.setErrorText(".");
                    an.F3(-6.0f, fnbVar, null);
                    oz0.H.a();
                    an.J3(fnbVar);
                    break;
                }
                break;
        }
    }

    @Override // gs7
    public final void run(long j) {
        as2 as2Var = (as2) this.c;
        df dfVar = (df) this.d;
        String str = (String) this.e;
        dfVar.dismiss();
        if (j == 0) {
            return;
        }
        as2Var.b = -j;
        as2Var.c = as2Var.getMessagesController().O0(Long.valueOf(j));
        as2Var.h0(str, this.b);
    }

    public /* synthetic */ uh(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ uh(e eVar, m28 m28Var, CharSequence charSequence, boolean z, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = m28Var;
        this.e = charSequence;
        this.b = z;
    }

    public /* synthetic */ uh(boolean z, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
