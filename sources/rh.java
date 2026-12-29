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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class rh implements re, wm7, eg3, gp3, yj7, i4f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ rh(oeb oebVar, nbf nbfVar, Context context, boolean z) {
        this.a = (byte) 8;
        this.d = oebVar;
        this.e = nbfVar;
        this.c = context;
        this.b = z;
    }

    @Override // yj7
    public final boolean b(TLRPC.TL_error tL_error) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean[] zArr = (boolean[]) this.d;
        e eVar = (e) this.e;
        RectF rectF = ProfileActivity.o7;
        return profileActivity.a3(zArr, this.b, eVar, tL_error);
    }

    @Override // i4f
    public final void c(Exception exc) {
        ql9 ql9Var = (ql9) this.c;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
        fa0 fa0Var = (fa0) this.e;
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (this.b) {
            boolean z = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new n99(ql9Var, countDownLatch, (byte) 23)).start();
            ExecutorService executorService = zbf.a;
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

    @Override // gp3
    public final void d(TLRPC.TL_error tL_error, String str) {
        nq3 nq3Var = (nq3) this.c;
        hp3 hp3Var = (hp3) this.d;
        hp3 hp3Var2 = (hp3) this.e;
        if (nq3Var.r != 4) {
            return;
        }
        if (str != null) {
            nm.i3(new ex2(nq3Var, str, hp3Var2, (byte) 11), Math.max(0L, (nq3Var.Z + 1200) - SystemClock.uptimeMillis()));
            return;
        }
        nq3Var.K(3);
        nq3Var.N = hp3Var;
        nq3Var.I.f(false);
        nq3Var.f(0L, 240L);
        if (!this.b) {
            nq3Var.M = null;
        }
        nq3Var.w.e(hp3Var.a(), false);
        nq3Var.w.setRevert(nq3Var.M != null);
        nq3Var.G(false);
        nq3.L(tL_error);
    }

    @Override // eg3
    public final gj9 g(int i, a0f a0fVar, int[] iArr) {
        hg3 hg3Var = (hg3) this.c;
        cg3 cg3Var = (cg3) this.d;
        int[] iArr2 = (int[]) this.e;
        hg3Var.getClass();
        wf3 wf3Var = new wf3(hg3Var, cg3Var);
        int i2 = iArr2[i];
        dv5 p = fv5.p();
        for (int i3 = 0; i3 < a0fVar.a; i3++) {
            p.c(new yf3(i, a0fVar, i3, cg3Var, iArr[i3], this.b, wf3Var, i2));
        }
        return p.g();
    }

    @Override // wm7
    public final void run(long j) {
        np2 np2Var = (np2) this.c;
        ze zeVar = (ze) this.d;
        String str = (String) this.e;
        zeVar.dismiss();
        if (j == 0) {
            return;
        }
        np2Var.b = -j;
        np2Var.c = np2Var.getMessagesController().O0(Long.valueOf(j));
        np2Var.h0(str, this.b);
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        switch (this.a) {
            case 0:
                boolean z = this.b;
                Context context = (Context) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                pv2 pv2Var = (pv2) this.e;
                if (!z) {
                    atomicBoolean.set(true);
                    pv2Var.accept(Boolean.TRUE);
                    break;
                } else {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        context.startActivity(intent);
                        break;
                    } catch (Exception e) {
                        ug4.g(e, true);
                        return;
                    }
                }
            case 1:
                yv1 yv1Var = (yv1) this.c;
                mk7 mk7Var = (mk7) this.d;
                CharSequence charSequence = (CharSequence) this.e;
                boolean z2 = this.b;
                yv1Var.getClass();
                mk7Var.E2 = 1;
                mk7.g1().edit().putInt("secretWebpage2", yv1Var.getMessagesController().E2).commit();
                yv1Var.e6 = null;
                yv1Var.Fb(charSequence, z2);
                break;
            case 7:
                boolean z3 = this.b;
                pj7 pj7Var = (pj7) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                cs9 cs9Var = (cs9) this.e;
                int i2 = cs9Var.b;
                if (!z3) {
                    pj7Var.run();
                    break;
                } else {
                    String trim = editTextBoldCursor.getText().toString().trim();
                    if (!TextUtils.isEmpty(trim)) {
                        TL_iv.pageBlockButtonRow d = cs9Var.d();
                        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
                        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
                        if ((inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile ? ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType).user_id : 0L) > 0) {
                            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = new TL_keyboard.TL_inlineButtonTypeUserProfile();
                            TL_iv.pageBlockButtonRow d2 = cs9Var.d();
                            TL_keyboard.PageButton pageButton2 = (d2 == null || i2 < 0 || i2 >= d2.buttons.size()) ? null : d2.buttons.get(i2);
                            TL_keyboard.InlineButtonType inlineButtonType2 = pageButton2 != null ? pageButton2.type : null;
                            tL_inlineButtonTypeUserProfile.user_id = inlineButtonType2 instanceof TL_keyboard.TL_inlineButtonTypeUserProfile ? ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType2).user_id : 0L;
                            cs9Var.a(trim, tL_inlineButtonTypeUserProfile);
                            break;
                        }
                    }
                }
                break;
            default:
                oeb oebVar = (oeb) this.d;
                nbf nbfVar = (nbf) this.e;
                Context context2 = (Context) this.c;
                boolean z4 = this.b;
                String trim2 = oebVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim2) && !TextUtils.isEmpty(nm.N3(trim2.toString()))) {
                    nm.x1(oebVar);
                    ze zeVar2 = new ze(3, z4 ? null : new y73(), context2);
                    zeVar2.r(250L);
                    nbfVar.a(trim2, new wy6((Object) zeVar2, (Object) zeVar, (Object) oebVar, (byte) 18));
                    break;
                } else {
                    oebVar.setErrorText(".");
                    nm.F3(-6.0f, oebVar, null);
                    oy0.H.a();
                    nm.J3(oebVar);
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

    public /* synthetic */ rh(e eVar, ax7 ax7Var, CharSequence charSequence, boolean z, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = ax7Var;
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
