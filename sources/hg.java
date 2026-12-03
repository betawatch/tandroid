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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hg implements md, ij7, if3, yn3, kg7, gbc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ hg(pab pabVar, iic iicVar, Context context, boolean z) {
        this.a = (byte) 8;
        this.d = pabVar;
        this.e = iicVar;
        this.c = context;
        this.b = z;
    }

    @Override // kg7
    public final boolean b(TLRPC.TL_error tL_error) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean[] zArr = (boolean[]) this.d;
        e eVar = (e) this.e;
        RectF rectF = ProfileActivity.Z6;
        return profileActivity.E2(zArr, this.b, eVar, tL_error);
    }

    @Override // yn3
    public final void c(TLRPC.TL_error tL_error, String str) {
        cp3 cp3Var = (cp3) this.c;
        zn3 zn3Var = (zn3) this.d;
        zn3 zn3Var2 = (zn3) this.e;
        if (cp3Var.r != 4) {
            return;
        }
        if (str != null) {
            ol.e3(new dx2(cp3Var, str, zn3Var2, (byte) 11), Math.max(0L, (cp3Var.W + 1200) - SystemClock.uptimeMillis()));
            return;
        }
        cp3Var.J(3);
        cp3Var.K = zn3Var;
        cp3Var.F.f(false);
        cp3Var.l(0L, 240L);
        if (!this.b) {
            cp3Var.J = null;
        }
        cp3Var.w.e(zn3Var.a(), false);
        cp3Var.w.setRevert(cp3Var.J != null);
        cp3Var.G(false);
        cp3.K(tL_error);
    }

    @Override // gbc
    public final void d(Exception exc) {
        bh9 bh9Var = (bh9) this.c;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
        a90 a90Var = (a90) this.e;
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (this.b) {
            boolean z = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new r49(bh9Var, countDownLatch, (byte) 20)).start();
            ExecutorService executorService = uic.a;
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
        taskCompletionSource.trySetResult(a90Var);
    }

    @Override // if3
    public final se9 l(int i, q7c q7cVar, int[] iArr) {
        lf3 lf3Var = (lf3) this.c;
        gf3 gf3Var = (gf3) this.d;
        int[] iArr2 = (int[]) this.e;
        lf3Var.getClass();
        af3 af3Var = new af3(lf3Var, gf3Var);
        int i2 = iArr2[i];
        fs5 p = is5.p();
        for (int i3 = 0; i3 < q7cVar.a; i3++) {
            p.c(new cf3(i, q7cVar, i3, gf3Var, iArr[i3], this.b, af3Var, i2));
        }
        return p.f();
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        switch (this.a) {
            case 0:
                boolean z = this.b;
                Context context = (Context) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                lv2 lv2Var = (lv2) this.e;
                if (!z) {
                    atomicBoolean.set(true);
                    lv2Var.accept(Boolean.TRUE);
                    break;
                } else {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        context.startActivity(intent);
                        break;
                    } catch (Exception e) {
                        ue4.g(e, true);
                        return;
                    }
                }
            case 1:
                bw1 bw1Var = (bw1) this.c;
                yg7 yg7Var = (yg7) this.d;
                CharSequence charSequence = (CharSequence) this.e;
                boolean z2 = this.b;
                bw1Var.getClass();
                yg7Var.z2 = 1;
                yg7.e1().edit().putInt("secretWebpage2", bw1Var.getMessagesController().z2).commit();
                bw1Var.Z5 = null;
                bw1Var.ub(charSequence, z2);
                break;
            case 7:
                boolean z3 = this.b;
                pf7 pf7Var = (pf7) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                un9 un9Var = (un9) this.e;
                int i2 = un9Var.b;
                if (!z3) {
                    pf7Var.run();
                    break;
                } else {
                    String trim = editTextBoldCursor.getText().toString().trim();
                    if (!TextUtils.isEmpty(trim)) {
                        TL_iv.pageBlockButtonRow d = un9Var.d();
                        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
                        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
                        if ((inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile ? ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType).user_id : 0L) > 0) {
                            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = new TL_keyboard.TL_inlineButtonTypeUserProfile();
                            TL_iv.pageBlockButtonRow d2 = un9Var.d();
                            TL_keyboard.PageButton pageButton2 = (d2 == null || i2 < 0 || i2 >= d2.buttons.size()) ? null : d2.buttons.get(i2);
                            TL_keyboard.InlineButtonType inlineButtonType2 = pageButton2 != null ? pageButton2.type : null;
                            tL_inlineButtonTypeUserProfile.user_id = inlineButtonType2 instanceof TL_keyboard.TL_inlineButtonTypeUserProfile ? ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType2).user_id : 0L;
                            un9Var.a(trim, tL_inlineButtonTypeUserProfile);
                            break;
                        }
                    }
                }
                break;
            default:
                pab pabVar = (pab) this.d;
                iic iicVar = (iic) this.e;
                Context context2 = (Context) this.c;
                boolean z4 = this.b;
                String trim2 = pabVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim2) && !TextUtils.isEmpty(ol.J3(trim2.toString()))) {
                    ol.u1(pabVar);
                    pd pdVar2 = new pd(3, z4 ? null : new w73(), context2);
                    pdVar2.q(250L);
                    iicVar.a(trim2, new br7((Object) pdVar2, (Object) pdVar, (Object) pabVar, (byte) 12));
                    break;
                } else {
                    pabVar.setErrorText(".");
                    ol.B3(-6.0f, pabVar, null);
                    vx0.E.a();
                    ol.F3(pabVar);
                    break;
                }
                break;
        }
    }

    @Override // ij7
    public final void run(long j) {
        gp2 gp2Var = (gp2) this.c;
        pd pdVar = (pd) this.d;
        String str = (String) this.e;
        pdVar.dismiss();
        if (j == 0) {
            return;
        }
        gp2Var.b = -j;
        gp2Var.c = gp2Var.getMessagesController().M0(Long.valueOf(j));
        gp2Var.Z(str, this.b);
    }

    public /* synthetic */ hg(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ hg(e eVar, zr7 zr7Var, CharSequence charSequence, boolean z, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = zr7Var;
        this.e = charSequence;
        this.b = z;
    }

    public /* synthetic */ hg(boolean z, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
