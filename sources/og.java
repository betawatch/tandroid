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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class og implements td, ak7, of3, eo3, ch7, bdc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ og(lcb lcbVar, fkc fkcVar, Context context, boolean z) {
        this.a = (byte) 8;
        this.d = lcbVar;
        this.e = fkcVar;
        this.c = context;
        this.b = z;
    }

    @Override // bdc
    public final void a(Exception exc) {
        ti9 ti9Var = (ti9) this.c;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
        g90 g90Var = (g90) this.e;
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (this.b) {
            byte b = 1;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            byte b2 = 0;
            new Thread(new si9(ti9Var, countDownLatch, b2)).start();
            ExecutorService executorService = rkc.a;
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
                            b2 = 1;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (b != 0) {
                            Thread.currentThread().interrupt();
                        }
                        throw th;
                    }
                }
                if (b2 != 0) {
                    Thread.currentThread().interrupt();
                }
            } catch (Throwable th2) {
                th = th2;
                b = b2;
            }
        }
        taskCompletionSource.trySetResult(g90Var);
    }

    @Override // ch7
    public final boolean b(TLRPC.TL_error tL_error) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean[] zArr = (boolean[]) this.d;
        e eVar = (e) this.e;
        RectF rectF = ProfileActivity.s7;
        return profileActivity.O2(zArr, this.b, eVar, tL_error);
    }

    @Override // eo3
    public final void d(TLRPC.TL_error tL_error, String str) {
        ip3 ip3Var = (ip3) this.c;
        fo3 fo3Var = (fo3) this.d;
        fo3 fo3Var2 = (fo3) this.e;
        if (ip3Var.r != 4) {
            return;
        }
        if (str != null) {
            ul.f3(new ix2(ip3Var, str, fo3Var2, (byte) 11), Math.max(0L, (ip3Var.W + 1200) - SystemClock.uptimeMillis()));
            return;
        }
        ip3Var.J(3);
        ip3Var.K = fo3Var;
        ip3Var.F.f(false);
        ip3Var.l(0L, 240L);
        if (!this.b) {
            ip3Var.J = null;
        }
        ip3Var.w.e(fo3Var.a(), false);
        ip3Var.w.setRevert(ip3Var.J != null);
        ip3Var.G(false);
        ip3.K(tL_error);
    }

    @Override // of3
    public final ig9 i(int i, l9c l9cVar, int[] iArr) {
        rf3 rf3Var = (rf3) this.c;
        mf3 mf3Var = (mf3) this.d;
        int[] iArr2 = (int[]) this.e;
        rf3Var.getClass();
        gf3 gf3Var = new gf3(rf3Var, mf3Var);
        int i2 = iArr2[i];
        vs5 p = ys5.p();
        for (int i3 = 0; i3 < l9cVar.a; i3++) {
            p.c(new if3(i, l9cVar, i3, mf3Var, iArr[i3], this.b, gf3Var, i2));
        }
        return p.f();
    }

    @Override // td
    public final void r(wd wdVar, int i) {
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
                        if4.g(e, true);
                        return;
                    }
                }
            case 1:
                gw1 gw1Var = (gw1) this.c;
                qh7 qh7Var = (qh7) this.d;
                CharSequence charSequence = (CharSequence) this.e;
                boolean z2 = this.b;
                gw1Var.getClass();
                qh7Var.B2 = 1;
                qh7.e1().edit().putInt("secretWebpage2", gw1Var.getMessagesController().B2).commit();
                gw1Var.Z5 = null;
                gw1Var.ub(charSequence, z2);
                break;
            case 7:
                boolean z3 = this.b;
                hg7 hg7Var = (hg7) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                lp9 lp9Var = (lp9) this.e;
                int i2 = lp9Var.b;
                if (!z3) {
                    hg7Var.run();
                    break;
                } else {
                    String trim = editTextBoldCursor.getText().toString().trim();
                    if (!TextUtils.isEmpty(trim)) {
                        TL_iv.pageBlockButtonRow d = lp9Var.d();
                        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
                        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
                        if ((inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile ? ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType).user_id : 0L) > 0) {
                            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = new TL_keyboard.TL_inlineButtonTypeUserProfile();
                            TL_iv.pageBlockButtonRow d2 = lp9Var.d();
                            TL_keyboard.PageButton pageButton2 = (d2 == null || i2 < 0 || i2 >= d2.buttons.size()) ? null : d2.buttons.get(i2);
                            TL_keyboard.InlineButtonType inlineButtonType2 = pageButton2 != null ? pageButton2.type : null;
                            tL_inlineButtonTypeUserProfile.user_id = inlineButtonType2 instanceof TL_keyboard.TL_inlineButtonTypeUserProfile ? ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType2).user_id : 0L;
                            lp9Var.a(trim, tL_inlineButtonTypeUserProfile);
                            break;
                        }
                    }
                }
                break;
            default:
                lcb lcbVar = (lcb) this.d;
                fkc fkcVar = (fkc) this.e;
                Context context2 = (Context) this.c;
                boolean z4 = this.b;
                String trim2 = lcbVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim2) && !TextUtils.isEmpty(ul.K3(trim2.toString()))) {
                    ul.v1(lcbVar);
                    wd wdVar2 = new wd(3, z4 ? null : new b83(), context2);
                    wdVar2.t(250L);
                    fkcVar.a(trim2, new ds7((Object) wdVar2, (Object) wdVar, (Object) lcbVar, (byte) 12));
                    break;
                } else {
                    lcbVar.setErrorText(".");
                    ul.C3(-6.0f, lcbVar, null);
                    by0.E.a();
                    ul.G3(lcbVar);
                    break;
                }
                break;
        }
    }

    @Override // ak7
    public final void run(long j) {
        lp2 lp2Var = (lp2) this.c;
        wd wdVar = (wd) this.d;
        String str = (String) this.e;
        wdVar.dismiss();
        if (j == 0) {
            return;
        }
        lp2Var.b = -j;
        lp2Var.c = lp2Var.getMessagesController().M0(Long.valueOf(j));
        lp2Var.Z(str, this.b);
    }

    public /* synthetic */ og(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ og(e eVar, ut7 ut7Var, CharSequence charSequence, boolean z, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = ut7Var;
        this.e = charSequence;
        this.b = z;
    }

    public /* synthetic */ og(boolean z, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
