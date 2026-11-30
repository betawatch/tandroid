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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ag implements fd, ph7, ud3, nm3, qe7, g9c {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ag(s8b s8bVar, ggc ggcVar, Context context, boolean z) {
        this.a = (byte) 8;
        this.d = s8bVar;
        this.e = ggcVar;
        this.c = context;
        this.b = z;
    }

    @Override // qe7
    public final boolean b(TLRPC.TL_error tL_error) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean[] zArr = (boolean[]) this.d;
        e eVar = (e) this.e;
        RectF rectF = ProfileActivity.Z6;
        return profileActivity.D2(zArr, this.b, eVar, tL_error);
    }

    @Override // nm3
    public final void c(TLRPC.TL_error tL_error, String str) {
        on3 on3Var = (on3) this.c;
        om3 om3Var = (om3) this.d;
        om3 om3Var2 = (om3) this.e;
        if (on3Var.r != 4) {
            return;
        }
        if (str != null) {
            hl.e3(new nv2(on3Var, str, om3Var2, (byte) 12), Math.max(0L, (on3Var.W + 1200) - SystemClock.uptimeMillis()));
            return;
        }
        on3Var.J(3);
        on3Var.K = om3Var;
        on3Var.F.f(false);
        on3Var.l(0L, 240L);
        if (!this.b) {
            on3Var.J = null;
        }
        on3Var.w.e(om3Var.a(), false);
        on3Var.w.setRevert(on3Var.J != null);
        on3Var.G(false);
        on3.K(tL_error);
    }

    @Override // g9c
    public final void d(Exception exc) {
        if9 if9Var = (if9) this.c;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
        d80 d80Var = (d80) this.e;
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (this.b) {
            boolean z = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new c39(if9Var, countDownLatch, (byte) 19)).start();
            ExecutorService executorService = sgc.a;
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
        taskCompletionSource.trySetResult(d80Var);
    }

    @Override // ud3
    public final yc9 k(int i, r5c r5cVar, int[] iArr) {
        xd3 xd3Var = (xd3) this.c;
        sd3 sd3Var = (sd3) this.d;
        int[] iArr2 = (int[]) this.e;
        xd3Var.getClass();
        nd3 nd3Var = new nd3(xd3Var, sd3Var);
        int i2 = iArr2[i];
        pq5 p = sq5.p();
        for (int i3 = 0; i3 < r5cVar.a; i3++) {
            p.c(new od3(i, r5cVar, i3, sd3Var, iArr[i3], this.b, nd3Var, i2));
        }
        return p.f();
    }

    @Override // ph7
    public final void run(long j) {
        ao2 ao2Var = (ao2) this.c;
        id idVar = (id) this.d;
        String str = (String) this.e;
        idVar.dismiss();
        if (j == 0) {
            return;
        }
        ao2Var.b = -j;
        ao2Var.c = ao2Var.getMessagesController().M0(Long.valueOf(j));
        ao2Var.Y(str, this.b);
    }

    @Override // fd
    public final void u(id idVar, int i) {
        switch (this.a) {
            case 0:
                boolean z = this.b;
                Context context = (Context) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                yt2 yt2Var = (yt2) this.e;
                if (!z) {
                    atomicBoolean.set(true);
                    yt2Var.accept(Boolean.TRUE);
                    break;
                } else {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        context.startActivity(intent);
                        break;
                    } catch (Exception e) {
                        ed4.g(e, true);
                        return;
                    }
                }
            case 1:
                cv1 cv1Var = (cv1) this.c;
                ef7 ef7Var = (ef7) this.d;
                CharSequence charSequence = (CharSequence) this.e;
                boolean z2 = this.b;
                cv1Var.getClass();
                ef7Var.z2 = 1;
                ef7.e1().edit().putInt("secretWebpage2", cv1Var.getMessagesController().z2).commit();
                cv1Var.Z5 = null;
                cv1Var.tb(charSequence, z2);
                break;
            case 7:
                boolean z3 = this.b;
                vd7 vd7Var = (vd7) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                bm9 bm9Var = (bm9) this.e;
                int i2 = bm9Var.b;
                if (!z3) {
                    vd7Var.run();
                    break;
                } else {
                    String trim = editTextBoldCursor.getText().toString().trim();
                    if (!TextUtils.isEmpty(trim)) {
                        TL_iv.pageBlockButtonRow d = bm9Var.d();
                        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
                        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
                        if ((inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile ? ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType).user_id : 0L) > 0) {
                            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = new TL_keyboard.TL_inlineButtonTypeUserProfile();
                            TL_iv.pageBlockButtonRow d2 = bm9Var.d();
                            TL_keyboard.PageButton pageButton2 = (d2 == null || i2 < 0 || i2 >= d2.buttons.size()) ? null : d2.buttons.get(i2);
                            TL_keyboard.InlineButtonType inlineButtonType2 = pageButton2 != null ? pageButton2.type : null;
                            tL_inlineButtonTypeUserProfile.user_id = inlineButtonType2 instanceof TL_keyboard.TL_inlineButtonTypeUserProfile ? ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType2).user_id : 0L;
                            bm9Var.a(trim, tL_inlineButtonTypeUserProfile);
                            break;
                        }
                    }
                }
                break;
            default:
                s8b s8bVar = (s8b) this.d;
                ggc ggcVar = (ggc) this.e;
                Context context2 = (Context) this.c;
                boolean z4 = this.b;
                String trim2 = s8bVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim2) && !TextUtils.isEmpty(hl.J3(trim2.toString()))) {
                    hl.u1(s8bVar);
                    id idVar2 = new id(3, z4 ? null : new j63(), context2);
                    idVar2.q(250L);
                    ggcVar.a(trim2, new jp7((Object) idVar2, (Object) idVar, (Object) s8bVar, (byte) 12));
                    break;
                } else {
                    s8bVar.setErrorText(".");
                    hl.B3(-6.0f, s8bVar, null);
                    yw0.E.a();
                    hl.F3(s8bVar);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ag(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ ag(e eVar, hq7 hq7Var, CharSequence charSequence, boolean z, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = hq7Var;
        this.e = charSequence;
        this.b = z;
    }

    public /* synthetic */ ag(boolean z, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
