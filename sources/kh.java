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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class kh implements sw7, xr5, p01, xj7, vj, rd9, rp3, pc6, hh6, td, nd9, ov2, lkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kh(vr1 vr1Var, int i, boolean z) {
        this.a = (byte) 3;
        this.c = vr1Var;
        this.b = i;
    }

    @Override // vj
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        int i3 = this.b;
        switch (b) {
            case 4:
                ul.f3(new tt(i, i3, obj, (byte) 3), 16L);
                break;
            default:
                ul.f3(new tt(i, i3, obj, (byte) 4), 16L);
                break;
        }
    }

    @Override // rd9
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
    @Override // rp3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(float[] fArr, long j, int i) {
        uo3 uo3Var;
        switch (this.a) {
            case 7:
                jq3 jq3Var = (jq3) this.c;
                int i2 = this.b;
                if (!jq3Var.i && i2 == jq3Var.s) {
                    if (fArr != null && DictationAsr.L()) {
                        jq3Var.d.d(DictationLid.d, fArr, i);
                    }
                    sp3 l = DictationLid.l(Math.min(0.6f, DictationLid.h(i)), fArr);
                    byte b = 0;
                    if (l != null) {
                        if (l.c) {
                            boolean z = jq3Var.u;
                            String str = l.a;
                            uo3 uo3Var2 = jq3Var.m;
                            uo3Var = z ? DictationAsr.j0(str, uo3Var2) : DictationAsr.k0(str, uo3Var2, false);
                            if (uo3Var != null) {
                                DictationLid.j(l.a);
                                jq3Var.m(l.a);
                            }
                        } else if (!"other".equals(l.a) || l.b < 0.6f) {
                            uo3Var = DictationAsr.i0(DictationLid.d, fArr, jq3Var.m, false);
                            if (uo3Var != null && !DictationAsr.D() && ((String) uo3Var.c).indexOf(44) >= 0) {
                                uo3Var = new uo3((so3) uo3Var.b, uo3Var.t(), (ArrayList) uo3Var.d, b);
                            }
                            if (uo3Var != null) {
                                jq3Var.m(uo3Var.t());
                            }
                        }
                        StringBuilder sb = new StringBuilder("Dictation: tinyasr stop: tinylid ");
                        sb.append(i);
                        sb.append(" ms speech in ");
                        sb.append(j);
                        sb.append(" ms: ");
                        sb.append(l);
                        sb.append(" → ");
                        sb.append(uo3Var == null ? uo3Var : "-");
                        if4.b(sb.toString());
                        if (l != null && "other".equals(l.a) && l.b >= 0.6f) {
                            b = 1;
                        }
                        if (uo3Var != null) {
                            if (!jq3Var.u) {
                                break;
                            } else {
                                so3 so3Var = (so3) uo3Var.b;
                                uo3 uo3Var3 = jq3Var.m;
                                if (so3Var == ((so3) uo3Var3.b)) {
                                    break;
                                }
                                jq3Var.j(uo3Var);
                                break;
                            }
                        }
                        if (!jq3Var.u || b != 0) {
                            jq3Var.e();
                            break;
                        } else {
                            uo3 h = jq3Var.h();
                            if (h == null) {
                                jq3Var.e();
                                break;
                            } else {
                                jq3Var.m(h.t());
                                jq3Var.j(h);
                                break;
                            }
                        }
                    }
                    uo3Var = null;
                    StringBuilder sb2 = new StringBuilder("Dictation: tinyasr stop: tinylid ");
                    sb2.append(i);
                    sb2.append(" ms speech in ");
                    sb2.append(j);
                    sb2.append(" ms: ");
                    sb2.append(l);
                    sb2.append(" → ");
                    sb2.append(uo3Var == null ? uo3Var : "-");
                    if4.b(sb2.toString());
                    if (l != null) {
                        b = 1;
                    }
                    if (uo3Var != null) {
                    }
                    if (!jq3Var.u) {
                    }
                    jq3Var.e();
                }
                break;
            default:
                hd6 hd6Var = (hd6) this.c;
                hd6Var.x.b.add(new f80(hd6Var, this.b, fArr, i, j));
                break;
        }
    }

    @Override // ov2
    public final void accept(Object obj) {
        g76 g76Var;
        g76 g76Var2;
        l17 l17Var = (l17) this.c;
        int i = this.b;
        try {
            try {
                g76Var2 = (g76) ((lc6) obj).get();
                u4f.l(g76Var2, "LibraryResult must not be null");
            } catch (InterruptedException e) {
                e = e;
                vnd.g("MediaSessionStub", "Library operation failed", e);
                String str = g76.d;
                yga ygaVar = new yga("no error message provided", -1, Bundle.EMPTY);
                g76Var = new g76(ygaVar.a, SystemClock.elapsedRealtime(), ygaVar);
                g76Var2 = g76Var;
                k17 k17Var = l17Var.e;
                k17Var.getClass();
                k17Var.d(i, g76Var2);
            } catch (CancellationException e2) {
                vnd.g("MediaSessionStub", "Library operation cancelled", e2);
                String str2 = g76.d;
                yga ygaVar2 = new yga("no error message provided", 1, Bundle.EMPTY);
                g76Var = new g76(ygaVar2.a, SystemClock.elapsedRealtime(), ygaVar2);
                g76Var2 = g76Var;
                k17 k17Var2 = l17Var.e;
                k17Var2.getClass();
                k17Var2.d(i, g76Var2);
            } catch (ExecutionException e3) {
                e = e3;
                vnd.g("MediaSessionStub", "Library operation failed", e);
                String str3 = g76.d;
                yga ygaVar3 = new yga("no error message provided", -1, Bundle.EMPTY);
                g76Var = new g76(ygaVar3.a, SystemClock.elapsedRealtime(), ygaVar3);
                g76Var2 = g76Var;
                k17 k17Var22 = l17Var.e;
                k17Var22.getClass();
                k17Var22.d(i, g76Var2);
            }
            k17 k17Var222 = l17Var.e;
            k17Var222.getClass();
            k17Var222.d(i, g76Var2);
        } catch (RemoteException e4) {
            vnd.g("MediaSessionStub", "Failed to send result to browser " + l17Var, e4);
        }
    }

    @Override // hh6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        HashMap hashMap = (HashMap) this.c;
        String str = LaunchActivity.C1;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            k97 k97Var = (k97) ((Map.Entry) it.next()).getValue();
            TLRPC.MessageMedia messageMedia2 = messageMedia;
            vea.B(this.b).q0(tea.d(messageMedia2, k97.B0(k97Var.k), k97Var, null, null, null, true, 0));
            messageMedia = messageMedia2;
        }
    }

    @Override // rd9
    public final void c(float f, float f2, int i, View view) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 6:
                ((ContactsActivity) obj).k0(view, i2, i);
                break;
            default:
                in7 in7Var = (in7) obj;
                fn7 fn7Var = in7Var.P1;
                HashSet hashSet = in7Var.U1;
                if (view instanceof haa) {
                    TLRPC.User user = ((haa) view).getUser();
                    long j = user.id;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                    } else {
                        hashSet.add(Long.valueOf(j));
                        in7Var.Z1.put(Long.valueOf(j), user);
                    }
                    if (hashSet.size() != i2 + 1) {
                        fn7Var.b(true, hashSet, new bn7(in7Var, (byte) 2), null);
                        in7Var.W0(true, false);
                        if (!TextUtils.isEmpty(in7Var.a2)) {
                            in7Var.a2 = null;
                            fn7Var.setText("");
                            ul.r(in7Var.k2);
                            in7Var.V0(true, true);
                            break;
                        }
                    } else {
                        hashSet.remove(Long.valueOf(j));
                        String G = fg6.G(in7Var.g2, "BotMultiContactsSelectorLimit", new Object[0]);
                        hy0 hy0Var = in7Var.c;
                        new h41(hy0Var, in7Var.H0).Q(R.raw.chats_infotip, 36, G).k(true);
                        try {
                            hy0Var.performHapticFeedback(3, 2);
                            break;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
                break;
        }
    }

    @Override // p01
    public final void cancel() {
        ConnectionsManager.getInstance(((m11) this.c).a).cancelRequest(this.b, true);
    }

    @Override // sw7
    public final String d(int i) {
        Calendar calendar = (Calendar) this.c;
        int i2 = this.b;
        calendar.clear();
        calendar.set(1, i2);
        calendar.set(2, 0);
        calendar.add(2, i - 120);
        if (calendar.get(1) != i2) {
            return fg6.D0().u0().format(calendar.getTimeInMillis());
        }
        fg6 D0 = fg6.D0();
        if (D0.r == null) {
            synchronized (D0) {
                if (D0.r == null) {
                    Locale locale = D0.y;
                    if (locale == null) {
                        locale = Locale.getDefault();
                    }
                    D0.r = fg6.k(D0.O0(2131742266, "formatterMonthOnly", null), "MMMM", locale);
                }
            }
        }
        return D0.r.format(calendar.getTimeInMillis());
    }

    @Override // lkc
    public final Boolean h(yfc yfcVar, View view, Integer num, Float f, Float f2) {
        return ((rr7) this.c).c1(this.b, yfcVar, view);
    }

    @Override // xj7
    public final void i(boolean z) {
        gw1 gw1Var = ((vr1) this.c).b;
        int i = this.b;
        if (i == 15 && se2.T(gw1Var.e)) {
            TLRPC.Chat chat = gw1Var.e;
            if (!chat.megagroup || se2.t0(chat)) {
                gw1Var.getMessagesController().V(2, gw1Var.l6, z);
                return;
            }
        }
        if (i == 15) {
            gw1Var.Ha(gw1Var.s4, z);
            return;
        }
        yt7 notificationCenter = gw1Var.getNotificationCenter();
        int i2 = yt7.s;
        notificationCenter.n(gw1Var, i2);
        gw1Var.getNotificationCenter().k(i2, new Object[0]);
        gw1Var.finishFragment();
        gw1Var.getNotificationCenter().k(yt7.L2, Long.valueOf(gw1Var.l6), gw1Var.f, gw1Var.e, Boolean.valueOf(z));
    }

    @Override // pc6
    public final void invoke(Object obj) {
        vm8 vm8Var = (vm8) obj;
        vm8Var.r(this.b, (tx6) this.c);
    }

    @Override // rd9
    public final boolean o0(View view) {
        byte b = this.a;
        return false;
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 10:
                String str = LaunchActivity.C1;
                ArrayList arrayList = ((LaunchActivity) obj).e0;
                if (!arrayList.isEmpty()) {
                    qh7.s1(i2).I3("spambot", (e) f10.g(1, arrayList), 1, null);
                    break;
                }
                break;
            case 13:
                im6 im6Var = ((hm6) obj).h0;
                if (uic.t0 != i2) {
                    ((LaunchActivity) im6Var.getParentActivity()).N0(i2);
                }
                im6Var.finishFragment();
                break;
            case 17:
                r78 r78Var = ((c78) obj).a;
                r78Var.C1(r78Var.Z[i2]);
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
                profileActivity.d.r(i2);
                break;
        }
    }

    @Override // nd9
    public final int run() {
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 11:
                ((ed6) obj).c.g1(i, ul.M(60.0f));
                return i;
            default:
                return ((jwa) obj).a.H1(i);
        }
    }

    @Override // xr5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        b30 b30Var = (b30) this.c;
        if (this.b == b30Var.b) {
            l30 l30Var = b30Var.e;
            Bitmap n = imageReceiver.n();
            int M = ((n == null || !imageReceiver.C()) && !imageReceiver.B()) ? 0 : ul.M(64.0f);
            c30 c30Var = l30Var.y1;
            ValueAnimator valueAnimator = l30Var.I2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                l30Var.I2 = null;
            }
            if (c30Var.getCustomPaddingRight() != M) {
                ValueAnimator ofInt = ValueAnimator.ofInt(c30Var.getCustomPaddingRight(), M);
                l30Var.I2 = ofInt;
                if (M == 0) {
                    ofInt.setStartDelay(200L);
                    l30Var.I2.setDuration(100L);
                } else {
                    ofInt.setDuration(200L);
                }
                l30Var.I2.setInterpolator(new DecelerateInterpolator());
                l30Var.I2.addUpdateListener(new g0(l30Var, (byte) 10));
                l30Var.I2.start();
            }
            if (l30Var.X1.getTag() != null) {
                l30Var.Y1.setImageBitmap(n);
            }
        }
    }

    public /* synthetic */ kh(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    public /* synthetic */ kh(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // xr5
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override // xr5
    public final void D(int i, Drawable drawable) {
    }

    private final void e(View view, float f, float f2) {
    }

    private final void f(View view, float f, float f2) {
    }
}
