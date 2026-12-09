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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ug implements vd, gl7, sf3, ho3, ji7, vdc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ug(idb idbVar, zkc zkcVar, Context context, boolean z) {
        this.a = (byte) 8;
        this.d = idbVar;
        this.e = zkcVar;
        this.c = context;
        this.b = z;
    }

    @Override // vdc
    public final void a(Exception exc) {
        xj9 xj9Var = (xj9) this.c;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
        l90 l90Var = (l90) this.e;
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (this.b) {
            boolean z = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new hj9(xj9Var, countDownLatch, (byte) 3)).start();
            ExecutorService executorService = llc.a;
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

    @Override // ji7
    public final boolean b(TLRPC.TL_error tL_error) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean[] zArr = (boolean[]) this.d;
        e eVar = (e) this.e;
        RectF rectF = ProfileActivity.s7;
        return profileActivity.O2(zArr, this.b, eVar, tL_error);
    }

    @Override // ho3
    public final void d(TLRPC.TL_error tL_error, String str) {
        lp3 lp3Var = (lp3) this.c;
        io3 io3Var = (io3) this.d;
        io3 io3Var2 = (io3) this.e;
        if (lp3Var.r != 4) {
            return;
        }
        if (str != null) {
            bm.g3(new nx2(lp3Var, str, io3Var2, (byte) 11), Math.max(0L, (lp3Var.W + 1200) - SystemClock.uptimeMillis()));
            return;
        }
        lp3Var.J(3);
        lp3Var.K = io3Var;
        lp3Var.F.f(false);
        lp3Var.l(0L, 240L);
        if (!this.b) {
            lp3Var.J = null;
        }
        lp3Var.w.e(io3Var.a(), false);
        lp3Var.w.setRevert(lp3Var.J != null);
        lp3Var.G(false);
        lp3.K(tL_error);
    }

    @Override // sf3
    public final mh9 j(int i, fac facVar, int[] iArr) {
        vf3 vf3Var = (vf3) this.c;
        qf3 qf3Var = (qf3) this.d;
        int[] iArr2 = (int[]) this.e;
        vf3Var.getClass();
        lf3 lf3Var = new lf3(vf3Var, qf3Var);
        int i2 = iArr2[i];
        zt5 p = cu5.p();
        for (int i3 = 0; i3 < facVar.a; i3++) {
            p.c(new mf3(i, facVar, i3, qf3Var, iArr[i3], this.b, lf3Var, i2));
        }
        return p.f();
    }

    @Override // vd
    public final void m(de deVar, int i) {
        switch (this.a) {
            case 0:
                boolean z = this.b;
                Context context = (Context) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                vv2 vv2Var = (vv2) this.e;
                if (!z) {
                    atomicBoolean.set(true);
                    vv2Var.accept(Boolean.TRUE);
                    break;
                } else {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        context.startActivity(intent);
                        break;
                    } catch (Exception e) {
                        mf4.g(e, true);
                        return;
                    }
                }
            case 1:
                kw1 kw1Var = (kw1) this.c;
                xi7 xi7Var = (xi7) this.d;
                CharSequence charSequence = (CharSequence) this.e;
                boolean z2 = this.b;
                kw1Var.getClass();
                xi7Var.B2 = 1;
                xi7.e1().edit().putInt("secretWebpage2", kw1Var.getMessagesController().B2).commit();
                kw1Var.Z5 = null;
                kw1Var.ub(charSequence, z2);
                break;
            case 7:
                boolean z3 = this.b;
                nh7 nh7Var = (nh7) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                gq9 gq9Var = (gq9) this.e;
                int i2 = gq9Var.b;
                if (!z3) {
                    nh7Var.run();
                    break;
                } else {
                    String trim = editTextBoldCursor.getText().toString().trim();
                    if (!TextUtils.isEmpty(trim)) {
                        TL_iv.pageBlockButtonRow d = gq9Var.d();
                        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
                        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
                        if ((inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile ? ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType).user_id : 0L) > 0) {
                            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = new TL_keyboard.TL_inlineButtonTypeUserProfile();
                            TL_iv.pageBlockButtonRow d2 = gq9Var.d();
                            TL_keyboard.PageButton pageButton2 = (d2 == null || i2 < 0 || i2 >= d2.buttons.size()) ? null : d2.buttons.get(i2);
                            TL_keyboard.InlineButtonType inlineButtonType2 = pageButton2 != null ? pageButton2.type : null;
                            tL_inlineButtonTypeUserProfile.user_id = inlineButtonType2 instanceof TL_keyboard.TL_inlineButtonTypeUserProfile ? ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType2).user_id : 0L;
                            gq9Var.a(trim, tL_inlineButtonTypeUserProfile);
                            break;
                        }
                    }
                }
                break;
            default:
                idb idbVar = (idb) this.d;
                zkc zkcVar = (zkc) this.e;
                Context context2 = (Context) this.c;
                boolean z4 = this.b;
                String trim2 = idbVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim2) && !TextUtils.isEmpty(bm.L3(trim2.toString()))) {
                    bm.w1(idbVar);
                    de deVar2 = new de(3, z4 ? null : new g83(), context2);
                    deVar2.r(250L);
                    zkcVar.a(trim2, new cg7((Object) deVar2, (Object) deVar, (Object) idbVar, (byte) 13));
                    break;
                } else {
                    idbVar.setErrorText(".");
                    bm.D3(-6.0f, idbVar, null);
                    gy0.E.a();
                    bm.H3(idbVar);
                    break;
                }
                break;
        }
    }

    @Override // gl7
    public final void run(long j) {
        qp2 qp2Var = (qp2) this.c;
        de deVar = (de) this.d;
        String str = (String) this.e;
        deVar.dismiss();
        if (j == 0) {
            return;
        }
        qp2Var.b = -j;
        qp2Var.c = qp2Var.getMessagesController().M0(Long.valueOf(j));
        qp2Var.Z(str, this.b);
    }

    public /* synthetic */ ug(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ ug(e eVar, zu7 zu7Var, CharSequence charSequence, boolean z, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = zu7Var;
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
