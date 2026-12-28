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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rh implements re, rl7, dg3, fp3, ti7, q0f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ rh(vcb vcbVar, w7f w7fVar, Context context, boolean z) {
        this.a = (byte) 8;
        this.d = vcbVar;
        this.e = w7fVar;
        this.c = context;
        this.b = z;
    }

    @Override // ti7
    public final boolean b(TLRPC.TL_error tL_error) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean[] zArr = (boolean[]) this.d;
        e eVar = (e) this.e;
        RectF rectF = ProfileActivity.o7;
        return profileActivity.a3(zArr, this.b, eVar, tL_error);
    }

    @Override // q0f
    public final void c(Exception exc) {
        yj9 yj9Var = (yj9) this.c;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
        fa0 fa0Var = (fa0) this.e;
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (this.b) {
            boolean z = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new e89(yj9Var, countDownLatch, (byte) 18)).start();
            ExecutorService executorService = i8f.a;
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
        taskCompletionSource.trySetResult(fa0Var);
    }

    @Override // fp3
    public final void d(TLRPC.TL_error tL_error, String str) {
        mq3 mq3Var = (mq3) this.c;
        gp3 gp3Var = (gp3) this.d;
        gp3 gp3Var2 = (gp3) this.e;
        if (mq3Var.r != 4) {
            return;
        }
        if (str != null) {
            nm.i3(new u03(mq3Var, str, gp3Var2, (byte) 10), Math.max(0L, (mq3Var.Z + 1200) - SystemClock.uptimeMillis()));
            return;
        }
        mq3Var.H(3);
        mq3Var.N = gp3Var;
        mq3Var.I.f(false);
        mq3Var.f(0L, 240L);
        if (!this.b) {
            mq3Var.M = null;
        }
        mq3Var.w.e(gp3Var.a(), false);
        mq3Var.w.setRevert(mq3Var.M != null);
        mq3Var.E(false);
        mq3.J(tL_error);
    }

    @Override // dg3
    public final oh9 g(int i, wwe wweVar, int[] iArr) {
        gg3 gg3Var = (gg3) this.c;
        bg3 bg3Var = (bg3) this.d;
        int[] iArr2 = (int[]) this.e;
        gg3Var.getClass();
        vf3 vf3Var = new vf3(gg3Var, bg3Var);
        int i2 = iArr2[i];
        bv5 p = dv5.p();
        for (int i3 = 0; i3 < wweVar.a; i3++) {
            p.c(new xf3(i, wweVar, i3, bg3Var, iArr[i3], this.b, vf3Var, i2));
        }
        return p.g();
    }

    @Override // rl7
    public final void run(long j) {
        mp2 mp2Var = (mp2) this.c;
        ze zeVar = (ze) this.d;
        String str = (String) this.e;
        zeVar.dismiss();
        if (j == 0) {
            return;
        }
        mp2Var.b = -j;
        mp2Var.c = mp2Var.getMessagesController().O0(Long.valueOf(j));
        mp2Var.h0(str, this.b);
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        switch (this.a) {
            case 0:
                boolean z = this.b;
                Context context = (Context) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                ov2 ov2Var = (ov2) this.e;
                if (!z) {
                    atomicBoolean.set(true);
                    ov2Var.accept(Boolean.TRUE);
                    break;
                } else {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        context.startActivity(intent);
                        break;
                    } catch (Exception e) {
                        tg4.g(e, true);
                        return;
                    }
                }
            case 1:
                yv1 yv1Var = (yv1) this.c;
                gj7 gj7Var = (gj7) this.d;
                CharSequence charSequence = (CharSequence) this.e;
                boolean z2 = this.b;
                yv1Var.getClass();
                gj7Var.E2 = 1;
                gj7.g1().edit().putInt("secretWebpage2", yv1Var.getMessagesController().E2).commit();
                yv1Var.e6 = null;
                yv1Var.Fb(charSequence, z2);
                break;
            case 7:
                boolean z3 = this.b;
                ki7 ki7Var = (ki7) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                jq9 jq9Var = (jq9) this.e;
                int i2 = jq9Var.b;
                if (!z3) {
                    ki7Var.run();
                    break;
                } else {
                    String trim = editTextBoldCursor.getText().toString().trim();
                    if (!TextUtils.isEmpty(trim)) {
                        TL_iv.pageBlockButtonRow d = jq9Var.d();
                        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
                        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
                        if ((inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile ? ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType).user_id : 0L) > 0) {
                            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = new TL_keyboard.TL_inlineButtonTypeUserProfile();
                            TL_iv.pageBlockButtonRow d2 = jq9Var.d();
                            TL_keyboard.PageButton pageButton2 = (d2 == null || i2 < 0 || i2 >= d2.buttons.size()) ? null : d2.buttons.get(i2);
                            TL_keyboard.InlineButtonType inlineButtonType2 = pageButton2 != null ? pageButton2.type : null;
                            tL_inlineButtonTypeUserProfile.user_id = inlineButtonType2 instanceof TL_keyboard.TL_inlineButtonTypeUserProfile ? ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType2).user_id : 0L;
                            jq9Var.a(trim, tL_inlineButtonTypeUserProfile);
                            break;
                        }
                    }
                }
                break;
            default:
                vcb vcbVar = (vcb) this.d;
                w7f w7fVar = (w7f) this.e;
                Context context2 = (Context) this.c;
                boolean z4 = this.b;
                String trim2 = vcbVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim2) && !TextUtils.isEmpty(nm.N3(trim2.toString()))) {
                    nm.x1(vcbVar);
                    ze zeVar2 = new ze(3, z4 ? null : new x73(), context2);
                    zeVar2.r(250L);
                    w7fVar.a(trim2, new bg7((Object) zeVar2, (Object) zeVar, (Object) vcbVar, (byte) 16));
                    break;
                } else {
                    vcbVar.setErrorText(".");
                    nm.F3(-6.0f, vcbVar, null);
                    oy0.H.a();
                    nm.J3(vcbVar);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ rh(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ rh(e eVar, uv7 uv7Var, CharSequence charSequence, boolean z, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = uv7Var;
        this.e = charSequence;
        this.b = z;
    }

    public /* synthetic */ rh(boolean z, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
