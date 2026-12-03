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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eh implements bv7, jr5, k01, gj7, pj, bc9, mp3, ac6, sg6, nd, xb9, lv2, pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ eh(qr1 qr1Var, int i, boolean z) {
        this.a = (byte) 3;
        this.c = qr1Var;
        this.b = i;
    }

    @Override // jr5
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        w20 w20Var = (w20) this.c;
        if (this.b == w20Var.b) {
            g30 g30Var = w20Var.e;
            Bitmap n = imageReceiver.n();
            int M = ((n == null || !imageReceiver.C()) && !imageReceiver.B()) ? 0 : pl.M(64.0f);
            x20 x20Var = g30Var.y1;
            ValueAnimator valueAnimator = g30Var.I2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                g30Var.I2 = null;
            }
            if (x20Var.getCustomPaddingRight() != M) {
                ValueAnimator ofInt = ValueAnimator.ofInt(x20Var.getCustomPaddingRight(), M);
                g30Var.I2 = ofInt;
                if (M == 0) {
                    ofInt.setStartDelay(200L);
                    g30Var.I2.setDuration(100L);
                } else {
                    ofInt.setDuration(200L);
                }
                g30Var.I2.setInterpolator(new DecelerateInterpolator());
                g30Var.I2.addUpdateListener(new g0(g30Var, (byte) 10));
                g30Var.I2.start();
            }
            if (g30Var.X1.getTag() != null) {
                g30Var.Y1.setImageBitmap(n);
            }
        }
    }

    @Override // bc9
    public final void J(View view, float f, float f2) {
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
    @Override // mp3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(float[] fArr, long j, int i) {
        oo3 oo3Var;
        switch (this.a) {
            case 7:
                eq3 eq3Var = (eq3) this.c;
                int i2 = this.b;
                if (!eq3Var.i && i2 == eq3Var.s) {
                    if (fArr != null && DictationAsr.I()) {
                        eq3Var.d.d(DictationLid.d, fArr, i);
                    }
                    np3 l = DictationLid.l(Math.min(0.6f, DictationLid.h(i)), fArr);
                    byte b = 0;
                    if (l != null) {
                        if (l.c) {
                            boolean z = eq3Var.u;
                            String str = l.a;
                            oo3 oo3Var2 = eq3Var.m;
                            oo3Var = z ? DictationAsr.f0(str, oo3Var2) : DictationAsr.g0(str, oo3Var2, false);
                            if (oo3Var != null) {
                                DictationLid.j(l.a);
                                eq3Var.m(l.a);
                            }
                        } else if (!"other".equals(l.a) || l.b < 0.6f) {
                            oo3Var = DictationAsr.e0(DictationLid.d, fArr, eq3Var.m, false);
                            if (oo3Var != null && !DictationAsr.B() && ((String) oo3Var.c).indexOf(44) >= 0) {
                                oo3Var = new oo3((mo3) oo3Var.b, oo3Var.t(), (ArrayList) oo3Var.d, b);
                            }
                            if (oo3Var != null) {
                                eq3Var.m(oo3Var.t());
                            }
                        }
                        StringBuilder sb = new StringBuilder("Dictation: tinyasr stop: tinylid ");
                        sb.append(i);
                        sb.append(" ms speech in ");
                        sb.append(j);
                        sb.append(" ms: ");
                        sb.append(l);
                        sb.append(" → ");
                        sb.append(oo3Var == null ? oo3Var : "-");
                        ve4.b(sb.toString());
                        if (l != null && "other".equals(l.a) && l.b >= 0.6f) {
                            b = 1;
                        }
                        if (oo3Var != null) {
                            if (!eq3Var.u) {
                                break;
                            } else {
                                mo3 mo3Var = (mo3) oo3Var.b;
                                oo3 oo3Var3 = eq3Var.m;
                                if (mo3Var == ((mo3) oo3Var3.b)) {
                                    break;
                                }
                                eq3Var.j(oo3Var);
                                break;
                            }
                        }
                        if (!eq3Var.u || b != 0) {
                            eq3Var.e();
                            break;
                        } else {
                            oo3 h = eq3Var.h();
                            if (h == null) {
                                eq3Var.e();
                                break;
                            } else {
                                eq3Var.m(h.t());
                                eq3Var.j(h);
                                break;
                            }
                        }
                    }
                    oo3Var = null;
                    StringBuilder sb2 = new StringBuilder("Dictation: tinyasr stop: tinylid ");
                    sb2.append(i);
                    sb2.append(" ms speech in ");
                    sb2.append(j);
                    sb2.append(" ms: ");
                    sb2.append(l);
                    sb2.append(" → ");
                    sb2.append(oo3Var == null ? oo3Var : "-");
                    ve4.b(sb2.toString());
                    if (l != null) {
                        b = 1;
                    }
                    if (oo3Var != null) {
                    }
                    if (!eq3Var.u) {
                    }
                    eq3Var.e();
                }
                break;
            default:
                tc6 tc6Var = (tc6) this.c;
                tc6Var.x.b.add(new a80(tc6Var, this.b, fArr, i, j));
                break;
        }
    }

    @Override // lv2
    public final void accept(Object obj) {
        s66 s66Var;
        s66 s66Var2;
        u07 u07Var = (u07) this.c;
        int i = this.b;
        try {
            try {
                s66Var2 = (s66) ((wb6) obj).get();
                v2f.l(s66Var2, "LibraryResult must not be null");
            } catch (InterruptedException e) {
                e = e;
                amd.g("MediaSessionStub", "Library operation failed", e);
                String str = s66.d;
                gfa gfaVar = new gfa("no error message provided", -1, Bundle.EMPTY);
                s66Var = new s66(gfaVar.a, SystemClock.elapsedRealtime(), gfaVar);
                s66Var2 = s66Var;
                t07 t07Var = u07Var.e;
                t07Var.getClass();
                t07Var.d(i, s66Var2);
            } catch (CancellationException e2) {
                amd.g("MediaSessionStub", "Library operation cancelled", e2);
                String str2 = s66.d;
                gfa gfaVar2 = new gfa("no error message provided", 1, Bundle.EMPTY);
                s66Var = new s66(gfaVar2.a, SystemClock.elapsedRealtime(), gfaVar2);
                s66Var2 = s66Var;
                t07 t07Var2 = u07Var.e;
                t07Var2.getClass();
                t07Var2.d(i, s66Var2);
            } catch (ExecutionException e3) {
                e = e3;
                amd.g("MediaSessionStub", "Library operation failed", e);
                String str3 = s66.d;
                gfa gfaVar3 = new gfa("no error message provided", -1, Bundle.EMPTY);
                s66Var = new s66(gfaVar3.a, SystemClock.elapsedRealtime(), gfaVar3);
                s66Var2 = s66Var;
                t07 t07Var22 = u07Var.e;
                t07Var22.getClass();
                t07Var22.d(i, s66Var2);
            }
            t07 t07Var222 = u07Var.e;
            t07Var222.getClass();
            t07Var222.d(i, s66Var2);
        } catch (RemoteException e4) {
            amd.g("MediaSessionStub", "Failed to send result to browser " + u07Var, e4);
        }
    }

    @Override // sg6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        HashMap hashMap = (HashMap) this.c;
        String str = LaunchActivity.C1;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            u87 u87Var = (u87) ((Map.Entry) it.next()).getValue();
            TLRPC.MessageMedia messageMedia2 = messageMedia;
            dda.B(this.b).q0(bda.d(messageMedia2, u87.B0(u87Var.k), u87Var, null, null, null, true, 0));
            messageMedia = messageMedia2;
        }
    }

    @Override // bv7
    public final String c(int i) {
        Calendar calendar = (Calendar) this.c;
        int i2 = this.b;
        calendar.clear();
        calendar.set(1, i2);
        calendar.set(2, 0);
        calendar.add(2, i - 120);
        if (calendar.get(1) != i2) {
            return qf6.D0().u0().format(calendar.getTimeInMillis());
        }
        qf6 D0 = qf6.D0();
        if (D0.r == null) {
            synchronized (D0) {
                if (D0.r == null) {
                    Locale locale = D0.y;
                    if (locale == null) {
                        locale = Locale.getDefault();
                    }
                    D0.r = qf6.k(D0.O0(2131742307, "formatterMonthOnly", null), "MMMM", locale);
                }
            }
        }
        return D0.r.format(calendar.getTimeInMillis());
    }

    @Override // k01
    public final void cancel() {
        ConnectionsManager.getInstance(((h11) this.c).a).cancelRequest(this.b, true);
    }

    @Override // pic
    public final Boolean e(cec cecVar, View view, Integer num, Float f, Float f2) {
        return ((xq7) this.c).N0(this.b, cecVar, view);
    }

    @Override // bc9
    public final boolean f0(View view) {
        byte b = this.a;
        return false;
    }

    @Override // bc9
    public final void h(float f, float f2, int i, View view) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 6:
                ((ContactsActivity) obj).k0(view, i2, i);
                break;
            default:
                rm7 rm7Var = (rm7) obj;
                om7 om7Var = rm7Var.P1;
                HashSet hashSet = rm7Var.U1;
                if (view instanceof p8a) {
                    TLRPC.User user = ((p8a) view).getUser();
                    long j = user.id;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                    } else {
                        hashSet.add(Long.valueOf(j));
                        rm7Var.Z1.put(Long.valueOf(j), user);
                    }
                    if (hashSet.size() != i2 + 1) {
                        om7Var.b(true, hashSet, new km7(rm7Var, (byte) 2), null);
                        rm7Var.W0(true, false);
                        if (!TextUtils.isEmpty(rm7Var.a2)) {
                            rm7Var.a2 = null;
                            om7Var.setText("");
                            pl.r(rm7Var.k2);
                            rm7Var.V0(true, true);
                            break;
                        }
                    } else {
                        hashSet.remove(Long.valueOf(j));
                        String G = qf6.G(rm7Var.g2, "BotMultiContactsSelectorLimit", new Object[0]);
                        cy0 cy0Var = rm7Var.c;
                        new c41(cy0Var, rm7Var.H0).Q(R.raw.chats_infotip, 36, G).k(true);
                        try {
                            cy0Var.performHapticFeedback(3, 2);
                            break;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
                break;
        }
    }

    @Override // gj7
    public final void i(boolean z) {
        cw1 cw1Var = ((qr1) this.c).b;
        int i = this.b;
        if (i == 15 && oe2.T(cw1Var.e)) {
            TLRPC.Chat chat = cw1Var.e;
            if (!chat.megagroup || oe2.t0(chat)) {
                cw1Var.getMessagesController().V(2, cw1Var.l6, z);
                return;
            }
        }
        if (i == 15) {
            cw1Var.Ha(cw1Var.s4, z);
            return;
        }
        es7 notificationCenter = cw1Var.getNotificationCenter();
        int i2 = es7.s;
        notificationCenter.n(cw1Var, i2);
        cw1Var.getNotificationCenter().k(i2, new Object[0]);
        cw1Var.finishFragment();
        cw1Var.getNotificationCenter().k(es7.J2, Long.valueOf(cw1Var.l6), cw1Var.f, cw1Var.e, Boolean.valueOf(z));
    }

    @Override // ac6
    public final void invoke(Object obj) {
        hl8 hl8Var = (hl8) obj;
        hl8Var.r(this.b, (dx6) this.c);
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 10:
                String str = LaunchActivity.C1;
                ArrayList arrayList = ((LaunchActivity) obj).e0;
                if (!arrayList.isEmpty()) {
                    ah7.s1(i2).I3("spambot", (e) a10.g(1, arrayList), 1, null);
                    break;
                }
                break;
            case 13:
                tl6 tl6Var = ((sl6) obj).h0;
                if (ygc.t0 != i2) {
                    ((LaunchActivity) tl6Var.getParentActivity()).N0(i2);
                }
                tl6Var.finishFragment();
                break;
            case 17:
                b68 b68Var = ((l58) obj).a;
                b68Var.C1(b68Var.Z[i2]);
                break;
            case 18:
                ((PrivacyControlActivity) obj).presentFragment(new PrivacyControlActivity(i2, false), true);
                break;
            default:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.a7;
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
                profileActivity.f4();
                profileActivity.d.s(i2);
                break;
        }
    }

    @Override // xb9
    public final int run() {
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 11:
                ((pc6) obj).c.g1(i, pl.M(60.0f));
                return i;
            default:
                return ((oua) obj).a.H1(i);
        }
    }

    @Override // pj
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        int i3 = this.b;
        switch (b) {
            case 4:
                pl.f3(new ot(i, i3, obj, (byte) 3), 16L);
                break;
            default:
                pl.f3(new ot(i, i3, obj, (byte) 4), 16L);
                break;
        }
    }

    public /* synthetic */ eh(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    public /* synthetic */ eh(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // jr5
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override // jr5
    public final void H(int i, Drawable drawable) {
    }

    private final void d(View view, float f, float f2) {
    }

    private final void f(View view, float f, float f2) {
    }
}
