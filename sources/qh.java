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
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qh implements xx7, bt5, u01, dl7, bk, we9, up3, ud6, mi6, vd, se9, uv2, flc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qh(as1 as1Var, int i, boolean z) {
        this.a = (byte) 3;
        this.c = as1Var;
        this.b = i;
    }

    @Override // bk
    public final void A(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        int i3 = this.b;
        switch (b) {
            case 4:
                bm.g3(new zt(i, i3, obj, (byte) 3), 16L);
                break;
            default:
                bm.g3(new zt(i, i3, obj, (byte) 4), 16L);
                break;
        }
    }

    @Override // we9
    public final void Q(View view, float f, float f2) {
        byte b = this.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0101, code lost:
    
        if (r12 >= 1000) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x011c, code lost:
    
        if (((java.lang.String) r0.c).equals((java.lang.String) r10.c) != false) goto L60;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00dc  */
    @Override // up3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(float[] fArr, long j, int i) {
        xo3 xo3Var;
        switch (this.a) {
            case 7:
                mq3 mq3Var = (mq3) this.c;
                int i2 = this.b;
                if (!mq3Var.i && i2 == mq3Var.s) {
                    if (fArr != null && DictationAsr.L()) {
                        mq3Var.d.d(DictationLid.d, fArr, i);
                    }
                    vp3 l = DictationLid.l(Math.min(0.6f, DictationLid.h(i)), fArr);
                    byte b = 0;
                    if (l != null) {
                        if (l.c) {
                            boolean z = mq3Var.u;
                            String str = l.a;
                            xo3 xo3Var2 = mq3Var.m;
                            xo3Var = z ? DictationAsr.j0(str, xo3Var2) : DictationAsr.k0(str, xo3Var2, false);
                            if (xo3Var != null) {
                                DictationLid.j(l.a);
                                mq3Var.m(l.a);
                            }
                        } else if (!"other".equals(l.a) || l.b < 0.6f) {
                            xo3Var = DictationAsr.i0(DictationLid.d, fArr, mq3Var.m, false);
                            if (xo3Var != null && !DictationAsr.D() && ((String) xo3Var.c).indexOf(44) >= 0) {
                                xo3Var = new xo3((vo3) xo3Var.b, xo3Var.t(), (ArrayList) xo3Var.d, b);
                            }
                            if (xo3Var != null) {
                                mq3Var.m(xo3Var.t());
                            }
                        }
                        StringBuilder sb = new StringBuilder("Dictation: tinyasr stop: tinylid ");
                        sb.append(i);
                        sb.append(" ms speech in ");
                        sb.append(j);
                        sb.append(" ms: ");
                        sb.append(l);
                        sb.append(" → ");
                        sb.append(xo3Var == null ? xo3Var : "-");
                        mf4.b(sb.toString());
                        if (l != null && "other".equals(l.a) && l.b >= 0.6f) {
                            b = 1;
                        }
                        if (xo3Var != null) {
                            if (!mq3Var.u) {
                                break;
                            } else {
                                vo3 vo3Var = (vo3) xo3Var.b;
                                xo3 xo3Var3 = mq3Var.m;
                                if (vo3Var == ((vo3) xo3Var3.b)) {
                                    break;
                                }
                                mq3Var.j(xo3Var);
                                break;
                            }
                        }
                        if (!mq3Var.u || b != 0) {
                            mq3Var.e();
                            break;
                        } else {
                            xo3 h = mq3Var.h();
                            if (h == null) {
                                mq3Var.e();
                                break;
                            } else {
                                mq3Var.m(h.t());
                                mq3Var.j(h);
                                break;
                            }
                        }
                    }
                    xo3Var = null;
                    StringBuilder sb2 = new StringBuilder("Dictation: tinyasr stop: tinylid ");
                    sb2.append(i);
                    sb2.append(" ms speech in ");
                    sb2.append(j);
                    sb2.append(" ms: ");
                    sb2.append(l);
                    sb2.append(" → ");
                    sb2.append(xo3Var == null ? xo3Var : "-");
                    mf4.b(sb2.toString());
                    if (l != null) {
                        b = 1;
                    }
                    if (xo3Var != null) {
                    }
                    if (!mq3Var.u) {
                    }
                    mq3Var.e();
                }
                break;
            default:
                me6 me6Var = (me6) this.c;
                me6Var.x.b.add(new k80(me6Var, this.b, fArr, i, j));
                break;
        }
    }

    @Override // bt5
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        g30 g30Var = (g30) this.c;
        if (this.b == g30Var.b) {
            q30 q30Var = g30Var.e;
            Bitmap n = imageReceiver.n();
            int M = ((n == null || !imageReceiver.C()) && !imageReceiver.B()) ? 0 : bm.M(64.0f);
            h30 h30Var = q30Var.y1;
            ValueAnimator valueAnimator = q30Var.I2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                q30Var.I2 = null;
            }
            if (h30Var.getCustomPaddingRight() != M) {
                ValueAnimator ofInt = ValueAnimator.ofInt(h30Var.getCustomPaddingRight(), M);
                q30Var.I2 = ofInt;
                if (M == 0) {
                    ofInt.setStartDelay(200L);
                    q30Var.I2.setDuration(100L);
                } else {
                    ofInt.setDuration(200L);
                }
                q30Var.I2.setInterpolator(new DecelerateInterpolator());
                q30Var.I2.addUpdateListener(new g0(q30Var, (byte) 11));
                q30Var.I2.start();
            }
            if (q30Var.X1.getTag() != null) {
                q30Var.Y1.setImageBitmap(n);
            }
        }
    }

    @Override // uv2
    public final void accept(Object obj) {
        n86 n86Var;
        n86 n86Var2;
        p27 p27Var = (p27) this.c;
        int i = this.b;
        try {
            try {
                n86Var2 = (n86) ((qd6) obj).get();
                p5f.l(n86Var2, "LibraryResult must not be null");
            } catch (InterruptedException e) {
                e = e;
                ood.g("MediaSessionStub", "Library operation failed", e);
                String str = n86.d;
                tha thaVar = new tha("no error message provided", -1, Bundle.EMPTY);
                n86Var = new n86(thaVar.a, SystemClock.elapsedRealtime(), thaVar);
                n86Var2 = n86Var;
                o27 o27Var = p27Var.e;
                o27Var.getClass();
                o27Var.d(i, n86Var2);
            } catch (CancellationException e2) {
                ood.g("MediaSessionStub", "Library operation cancelled", e2);
                String str2 = n86.d;
                tha thaVar2 = new tha("no error message provided", 1, Bundle.EMPTY);
                n86Var = new n86(thaVar2.a, SystemClock.elapsedRealtime(), thaVar2);
                n86Var2 = n86Var;
                o27 o27Var2 = p27Var.e;
                o27Var2.getClass();
                o27Var2.d(i, n86Var2);
            } catch (ExecutionException e3) {
                e = e3;
                ood.g("MediaSessionStub", "Library operation failed", e);
                String str3 = n86.d;
                tha thaVar3 = new tha("no error message provided", -1, Bundle.EMPTY);
                n86Var = new n86(thaVar3.a, SystemClock.elapsedRealtime(), thaVar3);
                n86Var2 = n86Var;
                o27 o27Var22 = p27Var.e;
                o27Var22.getClass();
                o27Var22.d(i, n86Var2);
            }
            o27 o27Var222 = p27Var.e;
            o27Var222.getClass();
            o27Var222.d(i, n86Var2);
        } catch (RemoteException e4) {
            ood.g("MediaSessionStub", "Failed to send result to browser " + p27Var, e4);
        }
    }

    @Override // mi6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        HashMap hashMap = (HashMap) this.c;
        String str = LaunchActivity.C1;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            pa7 pa7Var = (pa7) ((Map.Entry) it.next()).getValue();
            TLRPC.MessageMedia messageMedia2 = messageMedia;
            qfa.B(this.b).q0(ofa.d(messageMedia2, pa7.B0(pa7Var.k), pa7Var, null, null, null, z, i2));
            messageMedia = messageMedia2;
        }
    }

    @Override // we9
    public final void c(float f, float f2, int i, View view) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 6:
                ((ContactsActivity) obj).k0(view, i2, i);
                break;
            default:
                po7 po7Var = (po7) obj;
                lo7 lo7Var = po7Var.P1;
                HashSet hashSet = po7Var.U1;
                if (view instanceof cba) {
                    TLRPC.User user = ((cba) view).getUser();
                    long j = user.id;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                    } else {
                        hashSet.add(Long.valueOf(j));
                        po7Var.Z1.put(Long.valueOf(j), user);
                    }
                    if (hashSet.size() != i2 + 1) {
                        lo7Var.b(true, hashSet, new ho7(po7Var, (byte) 2), null);
                        po7Var.W0(true, false);
                        if (!TextUtils.isEmpty(po7Var.a2)) {
                            po7Var.a2 = null;
                            lo7Var.setText("");
                            bm.r(po7Var.k2);
                            po7Var.V0(true, true);
                            break;
                        }
                    } else {
                        hashSet.remove(Long.valueOf(j));
                        String G = kh6.G(po7Var.g2, "BotMultiContactsSelectorLimit", new Object[0]);
                        my0 my0Var = po7Var.c;
                        new m41(my0Var, po7Var.H0).Q(R.raw.chats_infotip, 36, G).k(true);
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

    @Override // u01
    public final void cancel() {
        ConnectionsManager.getInstance(((r11) this.c).a).cancelRequest(this.b, true);
    }

    @Override // xx7
    public final String d(int i) {
        Calendar calendar = (Calendar) this.c;
        int i2 = this.b;
        calendar.clear();
        calendar.set(1, i2);
        calendar.set(2, 0);
        calendar.add(2, i - 120);
        if (calendar.get(1) != i2) {
            return kh6.D0().u0().format(calendar.getTimeInMillis());
        }
        kh6 D0 = kh6.D0();
        if (D0.r == null) {
            synchronized (D0) {
                if (D0.r == null) {
                    Locale locale = D0.y;
                    if (locale == null) {
                        locale = Locale.getDefault();
                    }
                    D0.r = kh6.k(D0.O0(2131742257, "formatterMonthOnly", null), "MMMM", locale);
                }
            }
        }
        return D0.r.format(calendar.getTimeInMillis());
    }

    @Override // dl7
    public final void g(boolean z) {
        kw1 kw1Var = ((as1) this.c).b;
        int i = this.b;
        if (i == 15 && we2.T(kw1Var.e)) {
            TLRPC.Chat chat = kw1Var.e;
            if (!chat.megagroup || we2.t0(chat)) {
                kw1Var.getMessagesController().V(2, kw1Var.l6, z);
                return;
            }
        }
        if (i == 15) {
            kw1Var.Ha(kw1Var.s4, z);
            return;
        }
        dv7 notificationCenter = kw1Var.getNotificationCenter();
        int i2 = dv7.s;
        notificationCenter.n(kw1Var, i2);
        kw1Var.getNotificationCenter().k(i2, new Object[0]);
        kw1Var.finishFragment();
        kw1Var.getNotificationCenter().k(dv7.L2, Long.valueOf(kw1Var.l6), kw1Var.f, kw1Var.e, Boolean.valueOf(z));
    }

    @Override // ud6
    public final void invoke(Object obj) {
        co8 co8Var = (co8) obj;
        co8Var.r(this.b, (yy6) this.c);
    }

    @Override // flc
    public final Boolean j(sgc sgcVar, View view, Integer num, Float f, Float f2) {
        return ((zs7) this.c).e1(this.b, sgcVar, view);
    }

    @Override // vd
    public final void m(de deVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 10:
                String str = LaunchActivity.C1;
                ArrayList arrayList = ((LaunchActivity) obj).e0;
                if (!arrayList.isEmpty()) {
                    xi7.s1(i2).I3("spambot", (e) k10.g(1, arrayList), 1, null);
                    break;
                }
                break;
            case 13:
                nn6 nn6Var = ((mn6) obj).h0;
                if (njc.t0 != i2) {
                    ((LaunchActivity) nn6Var.getParentActivity()).N0(i2);
                }
                nn6Var.finishFragment();
                break;
            case 17:
                w88 w88Var = ((h88) obj).a;
                w88Var.C1(w88Var.Z[i2]);
                break;
            case 18:
                ((PrivacyControlActivity) obj).presentFragment(new PrivacyControlActivity(i2, false), true);
                break;
            default:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.s7;
                TLRPC.UserFull Y1 = profileActivity.getMessagesController().Y1(profileActivity.e1);
                if (Y1 != null) {
                    Y1.flags2 &= -4194305;
                    Y1.note = null;
                    profileActivity.getMessagesStorage().m2(Y1, true);
                }
                TLRPC.TL_updateContactNote tL_updateContactNote = new TLRPC.TL_updateContactNote();
                tL_updateContactNote.id = profileActivity.getMessagesController().o1(profileActivity.e1);
                tL_updateContactNote.note = new TLRPC.TL_textWithEntities();
                profileActivity.getConnectionsManager().sendRequest(tL_updateContactNote, null);
                profileActivity.p4();
                profileActivity.d.s(i2);
                break;
        }
    }

    @Override // we9
    public final boolean p0(View view) {
        byte b = this.a;
        return false;
    }

    @Override // se9
    public final int run() {
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 11:
                ((je6) obj).c.g1(i, bm.M(60.0f));
                return i;
            default:
                return ((fxa) obj).a.H1(i);
        }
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

    @Override // bt5
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override // bt5
    public final void z0(int i, Drawable drawable) {
    }

    private final void e(View view, float f, float f2) {
    }

    private final void f(View view, float f, float f2) {
    }
}
