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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ug implements vd, wl7, eg3, to3, zi7, ufc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ug(web webVar, vmc vmcVar, Context context, boolean z) {
        this.a = (byte) 8;
        this.d = webVar;
        this.e = vmcVar;
        this.c = context;
        this.b = z;
    }

    @Override // zi7
    public final boolean b(TLRPC.TL_error tL_error) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean[] zArr = (boolean[]) this.d;
        e eVar = (e) this.e;
        RectF rectF = ProfileActivity.s7;
        return profileActivity.P2(zArr, this.b, eVar, tL_error);
    }

    @Override // to3
    public final void c(TLRPC.TL_error tL_error, String str) {
        zp3 zp3Var = (zp3) this.c;
        uo3 uo3Var = (uo3) this.d;
        uo3 uo3Var2 = (uo3) this.e;
        if (zp3Var.r != 4) {
            return;
        }
        if (str != null) {
            bm.g3(new g33(zp3Var, str, uo3Var2, (byte) 9), Math.max(0L, (zp3Var.W + 1200) - SystemClock.uptimeMillis()));
            return;
        }
        zp3Var.J(3);
        zp3Var.K = uo3Var;
        zp3Var.F.f(false);
        zp3Var.j(0L, 240L);
        if (!this.b) {
            zp3Var.J = null;
        }
        zp3Var.w.e(uo3Var.a(), false);
        zp3Var.w.setRevert(zp3Var.J != null);
        zp3Var.G(false);
        zp3.K(tL_error);
    }

    @Override // ufc
    public final void d(Exception exc) {
        vk9 vk9Var = (vk9) this.c;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
        m90 m90Var = (m90) this.e;
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (this.b) {
            boolean z = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new gk9(vk9Var, countDownLatch, (byte) 4)).start();
            ExecutorService executorService = hnc.a;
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
        taskCompletionSource.trySetResult(m90Var);
    }

    @Override // vd
    public final void o(de deVar, int i) {
        switch (this.a) {
            case 0:
                boolean z = this.b;
                Context context = (Context) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                fw2 fw2Var = (fw2) this.e;
                if (!z) {
                    atomicBoolean.set(true);
                    fw2Var.accept(Boolean.TRUE);
                    break;
                } else {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        context.startActivity(intent);
                        break;
                    } catch (Exception e) {
                        cg4.g(e, true);
                        return;
                    }
                }
            case 1:
                gw1 gw1Var = (gw1) this.c;
                oj7 oj7Var = (oj7) this.d;
                CharSequence charSequence = (CharSequence) this.e;
                boolean z2 = this.b;
                gw1Var.getClass();
                oj7Var.B2 = 1;
                oj7.e1().edit().putInt("secretWebpage2", gw1Var.getMessagesController().B2).commit();
                gw1Var.Z5 = null;
                gw1Var.rb(charSequence, z2);
                break;
            case 7:
                boolean z3 = this.b;
                qi7 qi7Var = (qi7) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                jr9 jr9Var = (jr9) this.e;
                int i2 = jr9Var.b;
                if (!z3) {
                    qi7Var.run();
                    break;
                } else {
                    String trim = editTextBoldCursor.getText().toString().trim();
                    if (!TextUtils.isEmpty(trim)) {
                        TL_iv.pageBlockButtonRow d = jr9Var.d();
                        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
                        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
                        if ((inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile ? ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType).user_id : 0L) > 0) {
                            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = new TL_keyboard.TL_inlineButtonTypeUserProfile();
                            TL_iv.pageBlockButtonRow d2 = jr9Var.d();
                            TL_keyboard.PageButton pageButton2 = (d2 == null || i2 < 0 || i2 >= d2.buttons.size()) ? null : d2.buttons.get(i2);
                            TL_keyboard.InlineButtonType inlineButtonType2 = pageButton2 != null ? pageButton2.type : null;
                            tL_inlineButtonTypeUserProfile.user_id = inlineButtonType2 instanceof TL_keyboard.TL_inlineButtonTypeUserProfile ? ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType2).user_id : 0L;
                            jr9Var.a(trim, tL_inlineButtonTypeUserProfile);
                            break;
                        }
                    }
                }
                break;
            default:
                web webVar = (web) this.d;
                vmc vmcVar = (vmc) this.e;
                Context context2 = (Context) this.c;
                boolean z4 = this.b;
                String trim2 = webVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim2) && !TextUtils.isEmpty(bm.L3(trim2.toString()))) {
                    bm.w1(webVar);
                    de deVar2 = new de(3, z4 ? null : new s83(), context2);
                    deVar2.r(250L);
                    vmcVar.a(trim2, new au7((Object) deVar2, (Object) deVar, (Object) webVar, (byte) 12));
                    break;
                } else {
                    webVar.setErrorText(".");
                    bm.D3(-6.0f, webVar, null);
                    gy0.E.a();
                    bm.H3(webVar);
                    break;
                }
                break;
        }
    }

    @Override // eg3
    public final li9 q(int i, dcc dccVar, int[] iArr) {
        hg3 hg3Var = (hg3) this.c;
        cg3 cg3Var = (cg3) this.d;
        int[] iArr2 = (int[]) this.e;
        hg3Var.getClass();
        wf3 wf3Var = new wf3(hg3Var, cg3Var);
        int i2 = iArr2[i];
        yu5 p = bv5.p();
        for (int i3 = 0; i3 < dccVar.a; i3++) {
            p.c(new yf3(i, dccVar, i3, cg3Var, iArr[i3], this.b, wf3Var, i2));
        }
        return p.f();
    }

    @Override // wl7
    public final void run(long j) {
        bq2 bq2Var = (bq2) this.c;
        de deVar = (de) this.d;
        String str = (String) this.e;
        deVar.dismiss();
        if (j == 0) {
            return;
        }
        bq2Var.b = -j;
        bq2Var.c = bq2Var.getMessagesController().M0(Long.valueOf(j));
        bq2Var.a0(str, this.b);
    }

    public /* synthetic */ ug(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ ug(e eVar, qv7 qv7Var, CharSequence charSequence, boolean z, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = qv7Var;
        this.e = charSequence;
        this.b = z;
    }

    public /* synthetic */ ug(boolean z, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
