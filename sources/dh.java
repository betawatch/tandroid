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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class dh implements bv7, ir5, j01, gj7, oj, bc9, lp3, zb6, rg6, md, xb9, kv2, pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dh(pr1 pr1Var, int i, boolean z) {
        this.a = (byte) 3;
        this.c = pr1Var;
        this.b = i;
    }

    @Override // ir5
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        v20 v20Var = (v20) this.c;
        if (this.b == v20Var.b) {
            f30 f30Var = v20Var.e;
            Bitmap n = imageReceiver.n();
            int M = ((n == null || !imageReceiver.C()) && !imageReceiver.B()) ? 0 : ol.M(64.0f);
            w20 w20Var = f30Var.y1;
            ValueAnimator valueAnimator = f30Var.I2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                f30Var.I2 = null;
            }
            if (w20Var.getCustomPaddingRight() != M) {
                ValueAnimator ofInt = ValueAnimator.ofInt(w20Var.getCustomPaddingRight(), M);
                f30Var.I2 = ofInt;
                if (M == 0) {
                    ofInt.setStartDelay(200L);
                    f30Var.I2.setDuration(100L);
                } else {
                    ofInt.setDuration(200L);
                }
                f30Var.I2.setInterpolator(new DecelerateInterpolator());
                f30Var.I2.addUpdateListener(new g0(f30Var, (byte) 10));
                f30Var.I2.start();
            }
            if (f30Var.X1.getTag() != null) {
                f30Var.Y1.setImageBitmap(n);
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
    @Override // lp3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(float[] fArr, long j, int i) {
        no3 no3Var;
        switch (this.a) {
            case 7:
                dq3 dq3Var = (dq3) this.c;
                int i2 = this.b;
                if (!dq3Var.i && i2 == dq3Var.s) {
                    if (fArr != null && DictationAsr.H()) {
                        dq3Var.d.d(DictationLid.d, fArr, i);
                    }
                    mp3 l = DictationLid.l(Math.min(0.6f, DictationLid.h(i)), fArr);
                    byte b = 0;
                    if (l != null) {
                        if (l.c) {
                            boolean z = dq3Var.u;
                            String str = l.a;
                            no3 no3Var2 = dq3Var.m;
                            no3Var = z ? DictationAsr.e0(str, no3Var2) : DictationAsr.f0(str, no3Var2, false);
                            if (no3Var != null) {
                                DictationLid.j(l.a);
                                dq3Var.m(l.a);
                            }
                        } else if (!"other".equals(l.a) || l.b < 0.6f) {
                            no3Var = DictationAsr.d0(DictationLid.d, fArr, dq3Var.m, false);
                            if (no3Var != null && !DictationAsr.B() && ((String) no3Var.c).indexOf(44) >= 0) {
                                no3Var = new no3((lo3) no3Var.b, no3Var.t(), (ArrayList) no3Var.d, b);
                            }
                            if (no3Var != null) {
                                dq3Var.m(no3Var.t());
                            }
                        }
                        StringBuilder sb = new StringBuilder("Dictation: tinyasr stop: tinylid ");
                        sb.append(i);
                        sb.append(" ms speech in ");
                        sb.append(j);
                        sb.append(" ms: ");
                        sb.append(l);
                        sb.append(" → ");
                        sb.append(no3Var == null ? no3Var : "-");
                        ve4.b(sb.toString());
                        if (l != null && "other".equals(l.a) && l.b >= 0.6f) {
                            b = 1;
                        }
                        if (no3Var != null) {
                            if (!dq3Var.u) {
                                break;
                            } else {
                                lo3 lo3Var = (lo3) no3Var.b;
                                no3 no3Var3 = dq3Var.m;
                                if (lo3Var == ((lo3) no3Var3.b)) {
                                    break;
                                }
                                dq3Var.j(no3Var);
                                break;
                            }
                        }
                        if (!dq3Var.u || b != 0) {
                            dq3Var.e();
                            break;
                        } else {
                            no3 h = dq3Var.h();
                            if (h == null) {
                                dq3Var.e();
                                break;
                            } else {
                                dq3Var.m(h.t());
                                dq3Var.j(h);
                                break;
                            }
                        }
                    }
                    no3Var = null;
                    StringBuilder sb2 = new StringBuilder("Dictation: tinyasr stop: tinylid ");
                    sb2.append(i);
                    sb2.append(" ms speech in ");
                    sb2.append(j);
                    sb2.append(" ms: ");
                    sb2.append(l);
                    sb2.append(" → ");
                    sb2.append(no3Var == null ? no3Var : "-");
                    ve4.b(sb2.toString());
                    if (l != null) {
                        b = 1;
                    }
                    if (no3Var != null) {
                    }
                    if (!dq3Var.u) {
                    }
                    dq3Var.e();
                }
                break;
            default:
                sc6 sc6Var = (sc6) this.c;
                sc6Var.x.b.add(new z70(sc6Var, this.b, fArr, i, j));
                break;
        }
    }

    @Override // kv2
    public final void accept(Object obj) {
        r66 r66Var;
        r66 r66Var2;
        u07 u07Var = (u07) this.c;
        int i = this.b;
        try {
            try {
                r66Var2 = (r66) ((vb6) obj).get();
                w2f.l(r66Var2, "LibraryResult must not be null");
            } catch (InterruptedException e) {
                e = e;
                bmd.g("MediaSessionStub", "Library operation failed", e);
                String str = r66.d;
                gfa gfaVar = new gfa("no error message provided", -1, Bundle.EMPTY);
                r66Var = new r66(gfaVar.a, SystemClock.elapsedRealtime(), gfaVar);
                r66Var2 = r66Var;
                t07 t07Var = u07Var.e;
                t07Var.getClass();
                t07Var.d(i, r66Var2);
            } catch (CancellationException e2) {
                bmd.g("MediaSessionStub", "Library operation cancelled", e2);
                String str2 = r66.d;
                gfa gfaVar2 = new gfa("no error message provided", 1, Bundle.EMPTY);
                r66Var = new r66(gfaVar2.a, SystemClock.elapsedRealtime(), gfaVar2);
                r66Var2 = r66Var;
                t07 t07Var2 = u07Var.e;
                t07Var2.getClass();
                t07Var2.d(i, r66Var2);
            } catch (ExecutionException e3) {
                e = e3;
                bmd.g("MediaSessionStub", "Library operation failed", e);
                String str3 = r66.d;
                gfa gfaVar3 = new gfa("no error message provided", -1, Bundle.EMPTY);
                r66Var = new r66(gfaVar3.a, SystemClock.elapsedRealtime(), gfaVar3);
                r66Var2 = r66Var;
                t07 t07Var22 = u07Var.e;
                t07Var22.getClass();
                t07Var22.d(i, r66Var2);
            }
            t07 t07Var222 = u07Var.e;
            t07Var222.getClass();
            t07Var222.d(i, r66Var2);
        } catch (RemoteException e4) {
            bmd.g("MediaSessionStub", "Failed to send result to browser " + u07Var, e4);
        }
    }

    @Override // rg6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        HashMap hashMap = (HashMap) this.c;
        String str = LaunchActivity.C1;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            t87 t87Var = (t87) ((Map.Entry) it.next()).getValue();
            TLRPC.MessageMedia messageMedia2 = messageMedia;
            dda.B(this.b).q0(bda.d(messageMedia2, t87.B0(t87Var.k), t87Var, null, null, null, true, 0));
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
            return pf6.D0().u0().format(calendar.getTimeInMillis());
        }
        pf6 D0 = pf6.D0();
        if (D0.r == null) {
            synchronized (D0) {
                if (D0.r == null) {
                    Locale locale = D0.y;
                    if (locale == null) {
                        locale = Locale.getDefault();
                    }
                    D0.r = pf6.k(D0.O0(2131742310, "formatterMonthOnly", null), "MMMM", locale);
                }
            }
        }
        return D0.r.format(calendar.getTimeInMillis());
    }

    @Override // j01
    public final void cancel() {
        ConnectionsManager.getInstance(((g11) this.c).a).cancelRequest(this.b, true);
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
                ((ContactsActivity) obj).l0(view, i2, i);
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
                            ol.r(rm7Var.k2);
                            rm7Var.V0(true, true);
                            break;
                        }
                    } else {
                        hashSet.remove(Long.valueOf(j));
                        String G = pf6.G(rm7Var.g2, "BotMultiContactsSelectorLimit", new Object[0]);
                        by0 by0Var = rm7Var.c;
                        new b41(by0Var, rm7Var.H0).Q(R.raw.chats_infotip, 36, G).k(true);
                        try {
                            by0Var.performHapticFeedback(3, 2);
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
        bw1 bw1Var = ((pr1) this.c).b;
        int i = this.b;
        if (i == 15 && ne2.T(bw1Var.e)) {
            TLRPC.Chat chat = bw1Var.e;
            if (!chat.megagroup || ne2.t0(chat)) {
                bw1Var.getMessagesController().V(2, bw1Var.l6, z);
                return;
            }
        }
        if (i == 15) {
            bw1Var.Ha(bw1Var.s4, z);
            return;
        }
        es7 notificationCenter = bw1Var.getNotificationCenter();
        int i2 = es7.s;
        notificationCenter.n(bw1Var, i2);
        bw1Var.getNotificationCenter().k(i2, new Object[0]);
        bw1Var.finishFragment();
        bw1Var.getNotificationCenter().k(es7.J2, Long.valueOf(bw1Var.l6), bw1Var.f, bw1Var.e, Boolean.valueOf(z));
    }

    @Override // zb6
    public final void invoke(Object obj) {
        hl8 hl8Var = (hl8) obj;
        hl8Var.r(this.b, (cx6) this.c);
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 10:
                String str = LaunchActivity.C1;
                ArrayList arrayList = ((LaunchActivity) obj).e0;
                if (!arrayList.isEmpty()) {
                    zg7.s1(i2).G3("spambot", (e) z00.g(1, arrayList), 1, null);
                    break;
                }
                break;
            case 13:
                sl6 sl6Var = ((rl6) obj).h0;
                if (ygc.t0 != i2) {
                    ((LaunchActivity) sl6Var.getParentActivity()).N0(i2);
                }
                sl6Var.finishFragment();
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
                RectF rectF = ProfileActivity.Z6;
                TLRPC.UserFull Y1 = profileActivity.getMessagesController().Y1(profileActivity.e1);
                if (Y1 != null) {
                    Y1.flags2 &= -4194305;
                    Y1.note = null;
                    profileActivity.getMessagesStorage().l2(Y1, true);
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
                ((oc6) obj).c.g1(i, ol.M(60.0f));
                return i;
            default:
                return ((oua) obj).a.H1(i);
        }
    }

    @Override // oj
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        int i3 = this.b;
        switch (b) {
            case 4:
                ol.e3(new nt(i, i3, obj, (byte) 3), 16L);
                break;
            default:
                ol.e3(new nt(i, i3, obj, (byte) 4), 16L);
                break;
        }
    }

    public /* synthetic */ dh(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    public /* synthetic */ dh(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // ir5
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override // ir5
    public final void H(int i, Drawable drawable) {
    }

    private final void d(View view, float f, float f2) {
    }

    private final void f(View view, float f, float f2) {
    }
}
