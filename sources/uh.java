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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uh implements ve, us7, yi3, gs3, wp7, t9e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ uh(eob eobVar, jhe jheVar, Context context, boolean z) {
        this.a = (byte) 8;
        this.d = eobVar;
        this.e = jheVar;
        this.c = context;
        this.b = z;
    }

    @Override // wp7
    public final boolean b(TLRPC.TL_error tL_error) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean[] zArr = (boolean[]) this.d;
        e eVar = (e) this.e;
        RectF rectF = ProfileActivity.o7;
        return profileActivity.a3(zArr, this.b, eVar, tL_error);
    }

    @Override // t9e
    public final void c(Exception exc) {
        dt9 dt9Var = (dt9) this.c;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
        va0 va0Var = (va0) this.e;
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (this.b) {
            boolean z = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new wg9(dt9Var, countDownLatch, (byte) 21)).start();
            ExecutorService executorService = vhe.a;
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

    @Override // gs3
    public final void d(TLRPC.TL_error tL_error, String str) {
        nt3 nt3Var = (nt3) this.c;
        hs3 hs3Var = (hs3) this.d;
        hs3 hs3Var2 = (hs3) this.e;
        if (nt3Var.r != 4) {
            return;
        }
        if (str != null) {
            an.i3(new p33(nt3Var, str, hs3Var2, (byte) 10), Math.max(0L, (nt3Var.Z + 1200) - SystemClock.uptimeMillis()));
            return;
        }
        nt3Var.J(3);
        nt3Var.N = hs3Var;
        nt3Var.I.f(false);
        nt3Var.k(0L, 240L);
        if (!this.b) {
            nt3Var.M = null;
        }
        nt3Var.w.e(hs3Var.a(), false);
        nt3Var.w.setRevert(nt3Var.M != null);
        nt3Var.G(false);
        nt3.K(tL_error);
    }

    @Override // yi3
    public final tq9 e(int i, v5e v5eVar, int[] iArr) {
        bj3 bj3Var = (bj3) this.c;
        wi3 wi3Var = (wi3) this.d;
        int[] iArr2 = (int[]) this.e;
        bj3Var.getClass();
        qi3 qi3Var = new qi3(bj3Var, wi3Var);
        int i2 = iArr2[i];
        r06 p = t06.p();
        for (int i3 = 0; i3 < v5eVar.a; i3++) {
            p.c(new si3(i, v5eVar, i3, wi3Var, iArr[i3], this.b, qi3Var, i2));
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
                gy2 gy2Var = (gy2) this.e;
                if (!z) {
                    atomicBoolean.set(true);
                    gy2Var.accept(Boolean.TRUE);
                    break;
                } else {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        context.startActivity(intent);
                        break;
                    } catch (Exception e) {
                        mk4.g(e, true);
                        return;
                    }
                }
            case 1:
                rx1 rx1Var = (rx1) this.c;
                kq7 kq7Var = (kq7) this.d;
                CharSequence charSequence = (CharSequence) this.e;
                boolean z2 = this.b;
                rx1Var.getClass();
                kq7Var.E2 = 1;
                kq7.g1().edit().putInt("secretWebpage2", rx1Var.getMessagesController().E2).commit();
                rx1Var.e6 = null;
                rx1Var.Fb(charSequence, z2);
                break;
            case 7:
                boolean z3 = this.b;
                np7 np7Var = (np7) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                rz9 rz9Var = (rz9) this.e;
                int i2 = rz9Var.b;
                if (!z3) {
                    np7Var.run();
                    break;
                } else {
                    String trim = editTextBoldCursor.getText().toString().trim();
                    if (!TextUtils.isEmpty(trim)) {
                        TL_iv.pageBlockButtonRow d = rz9Var.d();
                        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
                        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
                        if ((inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile ? ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType).user_id : 0L) > 0) {
                            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = new TL_keyboard.TL_inlineButtonTypeUserProfile();
                            TL_iv.pageBlockButtonRow d2 = rz9Var.d();
                            TL_keyboard.PageButton pageButton2 = (d2 == null || i2 < 0 || i2 >= d2.buttons.size()) ? null : d2.buttons.get(i2);
                            TL_keyboard.InlineButtonType inlineButtonType2 = pageButton2 != null ? pageButton2.type : null;
                            tL_inlineButtonTypeUserProfile.user_id = inlineButtonType2 instanceof TL_keyboard.TL_inlineButtonTypeUserProfile ? ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType2).user_id : 0L;
                            rz9Var.a(trim, tL_inlineButtonTypeUserProfile);
                            break;
                        }
                    }
                }
                break;
            default:
                eob eobVar = (eob) this.d;
                jhe jheVar = (jhe) this.e;
                Context context2 = (Context) this.c;
                boolean z4 = this.b;
                String trim2 = eobVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim2) && !TextUtils.isEmpty(an.N3(trim2.toString()))) {
                    an.x1(eobVar);
                    df dfVar2 = new df(3, z4 ? null : new ua3(), context2);
                    dfVar2.r(250L);
                    jheVar.a(trim2, new mn7((Object) dfVar2, (Object) dfVar, (Object) eobVar, (byte) 16));
                    break;
                } else {
                    eobVar.setErrorText(".");
                    an.F3(-6.0f, eobVar, null);
                    oz0.H.a();
                    an.J3(eobVar);
                    break;
                }
                break;
        }
    }

    @Override // us7
    public final void run(long j) {
        bs2 bs2Var = (bs2) this.c;
        df dfVar = (df) this.d;
        String str = (String) this.e;
        dfVar.dismiss();
        if (j == 0) {
            return;
        }
        bs2Var.b = -j;
        bs2Var.c = bs2Var.getMessagesController().O0(Long.valueOf(j));
        bs2Var.h0(str, this.b);
    }

    public /* synthetic */ uh(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ uh(e eVar, a38 a38Var, CharSequence charSequence, boolean z, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = a38Var;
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
