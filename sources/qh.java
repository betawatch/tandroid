// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qh implements ky7, xt5, u01, ql7, bk, sf9, re6, vd, jj6, of9, iq3, ew2, wmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qh(wr1 wr1Var, int i, boolean z) {
        this.a = (byte) 3;
        this.c = wr1Var;
        this.b = i;
    }

    @Override // bk
    public final void H(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        int i3 = this.b;
        switch (b) {
            case 4:
                bm.g3(new au(i, i3, obj, (byte) 3), 16L);
                break;
            default:
                bm.g3(new au(i, i3, obj, (byte) 4), 16L);
                break;
        }
    }

    @Override // iq3
    public final void a(float[] fArr, long j, int i) {
        jf6 jf6Var = (jf6) this.c;
        jf6Var.x.b.add(new l80(jf6Var, this.b, fArr, i, j));
    }

    @Override // ew2
    public final void accept(Object obj) {
        j96 j96Var;
        j96 j96Var2;
        a37 a37Var = (a37) this.c;
        int i = this.b;
        try {
            try {
                j96Var2 = (j96) ((ne6) obj).get();
                k7f.l(j96Var2, "LibraryResult must not be null");
            } catch (InterruptedException e) {
                e = e;
                jqd.g("MediaSessionStub", "Library operation failed", e);
                String str = j96.d;
                yia yiaVar = new yia("no error message provided", -1, Bundle.EMPTY);
                j96Var = new j96(yiaVar.a, SystemClock.elapsedRealtime(), yiaVar);
                j96Var2 = j96Var;
                z27 z27Var = a37Var.e;
                z27Var.getClass();
                z27Var.d(i, j96Var2);
            } catch (CancellationException e2) {
                jqd.g("MediaSessionStub", "Library operation cancelled", e2);
                String str2 = j96.d;
                yia yiaVar2 = new yia("no error message provided", 1, Bundle.EMPTY);
                j96Var = new j96(yiaVar2.a, SystemClock.elapsedRealtime(), yiaVar2);
                j96Var2 = j96Var;
                z27 z27Var2 = a37Var.e;
                z27Var2.getClass();
                z27Var2.d(i, j96Var2);
            } catch (ExecutionException e3) {
                e = e3;
                jqd.g("MediaSessionStub", "Library operation failed", e);
                String str3 = j96.d;
                yia yiaVar3 = new yia("no error message provided", -1, Bundle.EMPTY);
                j96Var = new j96(yiaVar3.a, SystemClock.elapsedRealtime(), yiaVar3);
                j96Var2 = j96Var;
                z27 z27Var22 = a37Var.e;
                z27Var22.getClass();
                z27Var22.d(i, j96Var2);
            }
            z27 z27Var222 = a37Var.e;
            z27Var222.getClass();
            z27Var222.d(i, j96Var2);
        } catch (RemoteException e4) {
            jqd.g("MediaSessionStub", "Failed to send result to browser " + a37Var, e4);
        }
    }

    @Override // jj6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        HashMap hashMap = (HashMap) this.c;
        String str = LaunchActivity.D1;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            ab7 ab7Var = (ab7) ((Map.Entry) it.next()).getValue();
            TLRPC.MessageMedia messageMedia2 = messageMedia;
            qga.B(this.b).q0(oga.d(messageMedia2, ab7.B0(ab7Var.k), ab7Var, null, null, null, true, 0));
            messageMedia = messageMedia2;
        }
    }

    @Override // ky7
    public final String c(int i) {
        Calendar calendar = (Calendar) this.c;
        int i2 = this.b;
        calendar.clear();
        calendar.set(1, i2);
        calendar.set(2, 0);
        calendar.add(2, i - 120);
        if (calendar.get(1) != i2) {
            return hi6.D0().u0().format(calendar.getTimeInMillis());
        }
        hi6 D0 = hi6.D0();
        if (D0.r == null) {
            synchronized (D0) {
                if (D0.r == null) {
                    Locale locale = D0.y;
                    if (locale == null) {
                        locale = Locale.getDefault();
                    }
                    D0.r = hi6.k(D0.O0(2131742223, "formatterMonthOnly", null), "MMMM", locale);
                }
            }
        }
        return D0.r.format(calendar.getTimeInMillis());
    }

    @Override // u01
    public final void cancel() {
        ConnectionsManager.getInstance(((r11) this.c).a).cancelRequest(this.b, true);
    }

    @Override // sf9
    public final void g(float f, float f2, int i, View view) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 6:
                ((ContactsActivity) obj).l0(view, i2, i);
                break;
            default:
                bp7 bp7Var = (bp7) obj;
                xo7 xo7Var = bp7Var.P1;
                HashSet hashSet = bp7Var.U1;
                if (view instanceof cca) {
                    TLRPC.User user = ((cca) view).getUser();
                    long j = user.id;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                    } else {
                        hashSet.add(Long.valueOf(j));
                        bp7Var.Z1.put(Long.valueOf(j), user);
                    }
                    if (hashSet.size() != i2 + 1) {
                        xo7Var.b(true, hashSet, new uo7(bp7Var, (byte) 2), null);
                        bp7Var.W0(true, false);
                        if (!TextUtils.isEmpty(bp7Var.a2)) {
                            bp7Var.a2 = null;
                            xo7Var.setText("");
                            bm.r(bp7Var.k2);
                            bp7Var.V0(true, true);
                            break;
                        }
                    } else {
                        hashSet.remove(Long.valueOf(j));
                        String G = hi6.G(bp7Var.g2, "BotMultiContactsSelectorLimit", new Object[0]);
                        my0 my0Var = bp7Var.c;
                        new m41(my0Var, bp7Var.H0).Q(R.raw.chats_infotip, 36, G).k(true);
                        try {
                            my0Var.performHapticFeedback(3, 2);
                            break;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
                break;
        }
    }

    @Override // wmc
    public final Boolean i(gic gicVar, View view, Integer num, Float f, Float f2) {
        return ((mt7) this.c).f1(this.b, gicVar, view);
    }

    @Override // re6
    public final void invoke(Object obj) {
        vo8 vo8Var = (vo8) obj;
        vo8Var.r(this.b, (kz6) this.c);
    }

    @Override // sf9
    public final void l(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // ql7
    public final void n(boolean z) {
        gw1 gw1Var = ((wr1) this.c).b;
        int i = this.b;
        if (i == 15 && bf2.T(gw1Var.e)) {
            TLRPC.Chat chat = gw1Var.e;
            if (!chat.megagroup || bf2.t0(chat)) {
                gw1Var.getMessagesController().V(2, gw1Var.l6, z);
                return;
            }
        }
        if (i == 15) {
            gw1Var.Ea(gw1Var.s4, z);
            return;
        }
        rv7 notificationCenter = gw1Var.getNotificationCenter();
        int i2 = rv7.s;
        notificationCenter.n(gw1Var, i2);
        gw1Var.getNotificationCenter().k(i2, new Object[0]);
        gw1Var.finishFragment();
        gw1Var.getNotificationCenter().k(rv7.L2, Long.valueOf(gw1Var.l6), gw1Var.f, gw1Var.e, Boolean.valueOf(z));
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 8:
                String str = LaunchActivity.D1;
                ArrayList arrayList = ((LaunchActivity) obj).e0;
                if (!arrayList.isEmpty()) {
                    lj7.s1(i2).I3("spambot", (e) o40.h(1, arrayList), 1, null);
                    break;
                }
                break;
            case 12:
                ko6 ko6Var = ((jo6) obj).h0;
                if (dlc.t0 != i2) {
                    ((LaunchActivity) ko6Var.getParentActivity()).N0(i2);
                }
                ko6Var.finishFragment();
                break;
            case 16:
                r98 r98Var = ((c98) obj).a;
                r98Var.D1(r98Var.Z[i2]);
                break;
            case 17:
                ((PrivacyControlActivity) obj).presentFragment(new PrivacyControlActivity(i2, false), true);
                break;
            default:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.s7;
                TLRPC.UserFull Y1 = profileActivity.getMessagesController().Y1(profileActivity.e1);
                if (Y1 != null) {
                    Y1.flags2 &= -4194305;
                    Y1.note = null;
                    profileActivity.getMessagesStorage().p2(Y1, true);
                }
                TLRPC.TL_updateContactNote tL_updateContactNote = new TLRPC.TL_updateContactNote();
                tL_updateContactNote.id = profileActivity.getMessagesController().o1(profileActivity.e1);
                tL_updateContactNote.note = new TLRPC.TL_textWithEntities();
                profileActivity.getConnectionsManager().sendRequest(tL_updateContactNote, null);
                profileActivity.q4();
                profileActivity.d.s(i2);
                break;
        }
    }

    @Override // of9
    public final int run() {
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 10:
                ((gf6) obj).c.g1(i, bm.M(60.0f));
                return i;
            default:
                return ((lya) obj).a.H1(i);
        }
    }

    @Override // xt5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        f30 f30Var = (f30) this.c;
        if (this.b == f30Var.b) {
            p30 p30Var = f30Var.e;
            Bitmap n = imageReceiver.n();
            int M = ((n == null || !imageReceiver.C()) && !imageReceiver.B()) ? 0 : bm.M(64.0f);
            g30 g30Var = p30Var.y1;
            ValueAnimator valueAnimator = p30Var.I2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                p30Var.I2 = null;
            }
            if (g30Var.getCustomPaddingRight() != M) {
                ValueAnimator ofInt = ValueAnimator.ofInt(g30Var.getCustomPaddingRight(), M);
                p30Var.I2 = ofInt;
                if (M == 0) {
                    ofInt.setStartDelay(200L);
                    p30Var.I2.setDuration(100L);
                } else {
                    ofInt.setDuration(200L);
                }
                p30Var.I2.setInterpolator(new DecelerateInterpolator());
                p30Var.I2.addUpdateListener(new g0(p30Var, (byte) 11));
                p30Var.I2.start();
            }
            if (p30Var.X1.getTag() != null) {
                p30Var.Y1.setImageBitmap(n);
            }
        }
    }

    @Override // sf9
    public final boolean z(View view) {
        byte b = this.a;
        return false;
    }

    public /* synthetic */ qh(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    public /* synthetic */ qh(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // xt5
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override // xt5
    public final void x(int i, Drawable drawable) {
    }

    private final void d(View view, float f, float f2) {
    }

    private final void e(View view, float f, float f2) {
    }
}
