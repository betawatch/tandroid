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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ug implements vd, ql7, eg3, to3, ti7, jfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ug(peb pebVar, jmc jmcVar, Context context, boolean z) {
        this.a = (byte) 8;
        this.d = pebVar;
        this.e = jmcVar;
        this.c = context;
        this.b = z;
    }

    @Override // ti7
    public final boolean b(TLRPC.TL_error tL_error) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean[] zArr = (boolean[]) this.d;
        e eVar = (e) this.e;
        RectF rectF = ProfileActivity.s7;
        return profileActivity.P2(zArr, this.b, eVar, tL_error);
    }

    @Override // to3
    public final void c(TLRPC.TL_error tL_error, String str) {
        xp3 xp3Var = (xp3) this.c;
        uo3 uo3Var = (uo3) this.d;
        uo3 uo3Var2 = (uo3) this.e;
        if (xp3Var.r != 4) {
            return;
        }
        if (str != null) {
            bm.g3(new g33(xp3Var, str, uo3Var2, (byte) 9), Math.max(0L, (xp3Var.W + 1200) - SystemClock.uptimeMillis()));
            return;
        }
        xp3Var.J(3);
        xp3Var.K = uo3Var;
        xp3Var.F.f(false);
        xp3Var.l(0L, 240L);
        if (!this.b) {
            xp3Var.J = null;
        }
        xp3Var.w.e(uo3Var.a(), false);
        xp3Var.w.setRevert(xp3Var.J != null);
        xp3Var.G(false);
        xp3.K(tL_error);
    }

    @Override // jfc
    public final void d(Exception exc) {
        pk9 pk9Var = (pk9) this.c;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
        m90 m90Var = (m90) this.e;
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (this.b) {
            boolean z = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new ak9(pk9Var, countDownLatch, (byte) 3)).start();
            ExecutorService executorService = vmc.a;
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
                        zf4.g(e, true);
                        return;
                    }
                }
            case 1:
                gw1 gw1Var = (gw1) this.c;
                ij7 ij7Var = (ij7) this.d;
                CharSequence charSequence = (CharSequence) this.e;
                boolean z2 = this.b;
                gw1Var.getClass();
                ij7Var.B2 = 1;
                ij7.e1().edit().putInt("secretWebpage2", gw1Var.getMessagesController().B2).commit();
                gw1Var.Z5 = null;
                gw1Var.rb(charSequence, z2);
                break;
            case 7:
                boolean z3 = this.b;
                ki7 ki7Var = (ki7) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                dr9 dr9Var = (dr9) this.e;
                int i2 = dr9Var.b;
                if (!z3) {
                    ki7Var.run();
                    break;
                } else {
                    String trim = editTextBoldCursor.getText().toString().trim();
                    if (!TextUtils.isEmpty(trim)) {
                        TL_iv.pageBlockButtonRow d = dr9Var.d();
                        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
                        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
                        if ((inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile ? ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType).user_id : 0L) > 0) {
                            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = new TL_keyboard.TL_inlineButtonTypeUserProfile();
                            TL_iv.pageBlockButtonRow d2 = dr9Var.d();
                            TL_keyboard.PageButton pageButton2 = (d2 == null || i2 < 0 || i2 >= d2.buttons.size()) ? null : d2.buttons.get(i2);
                            TL_keyboard.InlineButtonType inlineButtonType2 = pageButton2 != null ? pageButton2.type : null;
                            tL_inlineButtonTypeUserProfile.user_id = inlineButtonType2 instanceof TL_keyboard.TL_inlineButtonTypeUserProfile ? ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType2).user_id : 0L;
                            dr9Var.a(trim, tL_inlineButtonTypeUserProfile);
                            break;
                        }
                    }
                }
                break;
            default:
                peb pebVar = (peb) this.d;
                jmc jmcVar = (jmc) this.e;
                Context context2 = (Context) this.c;
                boolean z4 = this.b;
                String trim2 = pebVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim2) && !TextUtils.isEmpty(bm.L3(trim2.toString()))) {
                    bm.w1(pebVar);
                    de deVar2 = new de(3, z4 ? null : new s83(), context2);
                    deVar2.r(250L);
                    jmcVar.a(trim2, new ut7((Object) deVar2, (Object) deVar, (Object) pebVar, (byte) 12));
                    break;
                } else {
                    pebVar.setErrorText(".");
                    bm.D3(-6.0f, pebVar, null);
                    gy0.E.a();
                    bm.H3(pebVar);
                    break;
                }
                break;
        }
    }

    @Override // eg3
    public final fi9 q(int i, sbc sbcVar, int[] iArr) {
        hg3 hg3Var = (hg3) this.c;
        cg3 cg3Var = (cg3) this.d;
        int[] iArr2 = (int[]) this.e;
        hg3Var.getClass();
        wf3 wf3Var = new wf3(hg3Var, cg3Var);
        int i2 = iArr2[i];
        tu5 p = wu5.p();
        for (int i3 = 0; i3 < sbcVar.a; i3++) {
            p.c(new yf3(i, sbcVar, i3, cg3Var, iArr[i3], this.b, wf3Var, i2));
        }
        return p.f();
    }

    @Override // ql7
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

    public /* synthetic */ ug(e eVar, kv7 kv7Var, CharSequence charSequence, boolean z, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = kv7Var;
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
