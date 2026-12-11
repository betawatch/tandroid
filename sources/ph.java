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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ph implements kx7, at5, u01, qk7, ak, ne9, tp3, td6, ud, li6, je9, sv2, wkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ph(yr1 yr1Var, int i, boolean z) {
        this.a = (byte) 3;
        this.c = yr1Var;
        this.b = i;
    }

    @Override // ne9
    public final void O(View view, float f, float f2) {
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
    @Override // tp3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(float[] fArr, long j, int i) {
        wo3 wo3Var;
        switch (this.a) {
            case 7:
                lq3 lq3Var = (lq3) this.c;
                int i2 = this.b;
                if (!lq3Var.i && i2 == lq3Var.s) {
                    if (fArr != null && DictationAsr.L()) {
                        lq3Var.d.d(DictationLid.d, fArr, i);
                    }
                    up3 l = DictationLid.l(Math.min(0.6f, DictationLid.h(i)), fArr);
                    byte b = 0;
                    if (l != null) {
                        if (l.c) {
                            boolean z = lq3Var.u;
                            String str = l.a;
                            wo3 wo3Var2 = lq3Var.m;
                            wo3Var = z ? DictationAsr.j0(str, wo3Var2) : DictationAsr.k0(str, wo3Var2, false);
                            if (wo3Var != null) {
                                DictationLid.j(l.a);
                                lq3Var.m(l.a);
                            }
                        } else if (!"other".equals(l.a) || l.b < 0.6f) {
                            wo3Var = DictationAsr.i0(DictationLid.d, fArr, lq3Var.m, false);
                            if (wo3Var != null && !DictationAsr.D() && ((String) wo3Var.c).indexOf(44) >= 0) {
                                wo3Var = new wo3((uo3) wo3Var.b, wo3Var.t(), (ArrayList) wo3Var.d, b);
                            }
                            if (wo3Var != null) {
                                lq3Var.m(wo3Var.t());
                            }
                        }
                        StringBuilder sb = new StringBuilder("Dictation: tinyasr stop: tinylid ");
                        sb.append(i);
                        sb.append(" ms speech in ");
                        sb.append(j);
                        sb.append(" ms: ");
                        sb.append(l);
                        sb.append(" → ");
                        sb.append(wo3Var == null ? wo3Var : "-");
                        lf4.b(sb.toString());
                        if (l != null && "other".equals(l.a) && l.b >= 0.6f) {
                            b = 1;
                        }
                        if (wo3Var != null) {
                            if (!lq3Var.u) {
                                break;
                            } else {
                                uo3 uo3Var = (uo3) wo3Var.b;
                                wo3 wo3Var3 = lq3Var.m;
                                if (uo3Var == ((uo3) wo3Var3.b)) {
                                    break;
                                }
                                lq3Var.j(wo3Var);
                                break;
                            }
                        }
                        if (!lq3Var.u || b != 0) {
                            lq3Var.e();
                            break;
                        } else {
                            wo3 h = lq3Var.h();
                            if (h == null) {
                                lq3Var.e();
                                break;
                            } else {
                                lq3Var.m(h.t());
                                lq3Var.j(h);
                                break;
                            }
                        }
                    }
                    wo3Var = null;
                    StringBuilder sb2 = new StringBuilder("Dictation: tinyasr stop: tinylid ");
                    sb2.append(i);
                    sb2.append(" ms speech in ");
                    sb2.append(j);
                    sb2.append(" ms: ");
                    sb2.append(l);
                    sb2.append(" → ");
                    sb2.append(wo3Var == null ? wo3Var : "-");
                    lf4.b(sb2.toString());
                    if (l != null) {
                        b = 1;
                    }
                    if (wo3Var != null) {
                    }
                    if (!lq3Var.u) {
                    }
                    lq3Var.e();
                }
                break;
            default:
                le6 le6Var = (le6) this.c;
                le6Var.x.b.add(new k80(le6Var, this.b, fArr, i, j));
                break;
        }
    }

    @Override // at5
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        f30 f30Var = (f30) this.c;
        if (this.b == f30Var.b) {
            p30 p30Var = f30Var.e;
            Bitmap n = imageReceiver.n();
            int M = ((n == null || !imageReceiver.C()) && !imageReceiver.B()) ? 0 : am.M(64.0f);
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

    @Override // sv2
    public final void accept(Object obj) {
        l86 l86Var;
        l86 l86Var2;
        d27 d27Var = (d27) this.c;
        int i = this.b;
        try {
            try {
                l86Var2 = (l86) ((pd6) obj).get();
                g5f.l(l86Var2, "LibraryResult must not be null");
            } catch (InterruptedException e) {
                e = e;
                hod.g("MediaSessionStub", "Library operation failed", e);
                String str = l86.d;
                lha lhaVar = new lha("no error message provided", -1, Bundle.EMPTY);
                l86Var = new l86(lhaVar.a, SystemClock.elapsedRealtime(), lhaVar);
                l86Var2 = l86Var;
                c27 c27Var = d27Var.e;
                c27Var.getClass();
                c27Var.d(i, l86Var2);
            } catch (CancellationException e2) {
                hod.g("MediaSessionStub", "Library operation cancelled", e2);
                String str2 = l86.d;
                lha lhaVar2 = new lha("no error message provided", 1, Bundle.EMPTY);
                l86Var = new l86(lhaVar2.a, SystemClock.elapsedRealtime(), lhaVar2);
                l86Var2 = l86Var;
                c27 c27Var2 = d27Var.e;
                c27Var2.getClass();
                c27Var2.d(i, l86Var2);
            } catch (ExecutionException e3) {
                e = e3;
                hod.g("MediaSessionStub", "Library operation failed", e);
                String str3 = l86.d;
                lha lhaVar3 = new lha("no error message provided", -1, Bundle.EMPTY);
                l86Var = new l86(lhaVar3.a, SystemClock.elapsedRealtime(), lhaVar3);
                l86Var2 = l86Var;
                c27 c27Var22 = d27Var.e;
                c27Var22.getClass();
                c27Var22.d(i, l86Var2);
            }
            c27 c27Var222 = d27Var.e;
            c27Var222.getClass();
            c27Var222.d(i, l86Var2);
        } catch (RemoteException e4) {
            hod.g("MediaSessionStub", "Failed to send result to browser " + d27Var, e4);
        }
    }

    @Override // li6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        HashMap hashMap = (HashMap) this.c;
        String str = LaunchActivity.D1;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            ca7 ca7Var = (ca7) ((Map.Entry) it.next()).getValue();
            TLRPC.MessageMedia messageMedia2 = messageMedia;
            ifa.B(this.b).q0(gfa.d(messageMedia2, ca7.B0(ca7Var.k), ca7Var, null, null, null, true, 0));
            messageMedia = messageMedia2;
        }
    }

    @Override // ne9
    public final void c(float f, float f2, int i, View view) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 6:
                ((ContactsActivity) obj).l0(view, i2, i);
                break;
            default:
                co7 co7Var = (co7) obj;
                yn7 yn7Var = co7Var.P1;
                HashSet hashSet = co7Var.U1;
                if (view instanceof vaa) {
                    TLRPC.User user = ((vaa) view).getUser();
                    long j = user.id;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                    } else {
                        hashSet.add(Long.valueOf(j));
                        co7Var.Z1.put(Long.valueOf(j), user);
                    }
                    if (hashSet.size() != i2 + 1) {
                        yn7Var.b(true, hashSet, new un7(co7Var, (byte) 2), null);
                        co7Var.W0(true, false);
                        if (!TextUtils.isEmpty(co7Var.a2)) {
                            co7Var.a2 = null;
                            yn7Var.setText("");
                            am.r(co7Var.k2);
                            co7Var.V0(true, true);
                            break;
                        }
                    } else {
                        hashSet.remove(Long.valueOf(j));
                        String G = jh6.G(co7Var.g2, "BotMultiContactsSelectorLimit", new Object[0]);
                        my0 my0Var = co7Var.c;
                        new m41(my0Var, co7Var.H0).Q(R.raw.chats_infotip, 36, G).k(true);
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

    @Override // kx7
    public final String d(int i) {
        Calendar calendar = (Calendar) this.c;
        int i2 = this.b;
        calendar.clear();
        calendar.set(1, i2);
        calendar.set(2, 0);
        calendar.add(2, i - 120);
        if (calendar.get(1) != i2) {
            return jh6.D0().u0().format(calendar.getTimeInMillis());
        }
        jh6 D0 = jh6.D0();
        if (D0.r == null) {
            synchronized (D0) {
                if (D0.r == null) {
                    Locale locale = D0.y;
                    if (locale == null) {
                        locale = Locale.getDefault();
                    }
                    D0.r = jh6.k(D0.O0(2131742243, "formatterMonthOnly", null), "MMMM", locale);
                }
            }
        }
        return D0.r.format(calendar.getTimeInMillis());
    }

    @Override // qk7
    public final void f(boolean z) {
        hw1 hw1Var = ((yr1) this.c).b;
        int i = this.b;
        if (i == 15 && ve2.T(hw1Var.e)) {
            TLRPC.Chat chat = hw1Var.e;
            if (!chat.megagroup || ve2.t0(chat)) {
                hw1Var.getMessagesController().V(2, hw1Var.l6, z);
                return;
            }
        }
        if (i == 15) {
            hw1Var.Ia(hw1Var.s4, z);
            return;
        }
        ru7 notificationCenter = hw1Var.getNotificationCenter();
        int i2 = ru7.s;
        notificationCenter.n(hw1Var, i2);
        hw1Var.getNotificationCenter().k(i2, new Object[0]);
        hw1Var.finishFragment();
        hw1Var.getNotificationCenter().k(ru7.L2, Long.valueOf(hw1Var.l6), hw1Var.f, hw1Var.e, Boolean.valueOf(z));
    }

    @Override // wkc
    public final Boolean h(ggc ggcVar, View view, Integer num, Float f, Float f2) {
        return ((ms7) this.c).g1(this.b, ggcVar, view);
    }

    @Override // td6
    public final void invoke(Object obj) {
        sn8 sn8Var = (sn8) obj;
        sn8Var.r(this.b, (my6) this.c);
    }

    @Override // ne9
    public final boolean o0(View view) {
        byte b = this.a;
        return false;
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 9:
                String str = LaunchActivity.D1;
                ArrayList arrayList = ((LaunchActivity) obj).e0;
                if (!arrayList.isEmpty()) {
                    li7.s1(i2).I3("spambot", (e) j10.g(1, arrayList), 1, null);
                    break;
                }
                break;
            case 13:
                nn6 nn6Var = ((mn6) obj).h0;
                if (djc.t0 != i2) {
                    ((LaunchActivity) nn6Var.getParentActivity()).N0(i2);
                }
                nn6Var.finishFragment();
                break;
            case 17:
                m88 m88Var = ((x78) obj).a;
                m88Var.D1(m88Var.Z[i2]);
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
                profileActivity.q4();
                profileActivity.d.r(i2);
                break;
        }
    }

    @Override // je9
    public final int run() {
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 11:
                ((ie6) obj).c.g1(i, am.M(60.0f));
                return i;
            default:
                return ((zwa) obj).a.H1(i);
        }
    }

    @Override // ak
    public final void s(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        int i3 = this.b;
        switch (b) {
            case 4:
                am.g3(new zt(i, i3, obj, (byte) 3), 16L);
                break;
            default:
                am.g3(new zt(i, i3, obj, (byte) 4), 16L);
                break;
        }
    }

    public /* synthetic */ ph(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    public /* synthetic */ ph(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // at5
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override // at5
    public final void y0(int i, Drawable drawable) {
    }

    private final void e(View view, float f, float f2) {
    }

    private final void g(View view, float f, float f2) {
    }
}
