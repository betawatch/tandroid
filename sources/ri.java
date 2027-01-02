// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.media.MediaCodecInfo;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Range;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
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
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ri implements ct7, zo5, n01, yf7, qk, p79, ta3, j96, me6, l79, zn3, te, ct2, wjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ri(wq1 wq1Var, int i, boolean z) {
        this.a = (byte) 3;
        this.c = wq1Var;
        this.b = i;
    }

    @Override // p79
    public final boolean H(View view) {
        byte b = this.a;
        return false;
    }

    @Override // ct2
    public final void accept(Object obj) {
        d46 d46Var;
        d46 d46Var2;
        ey6 ey6Var = (ey6) this.c;
        int i = this.b;
        try {
            try {
                d46Var2 = (d46) ((f96) obj).get();
                d7i.l(d46Var2, "LibraryResult must not be null");
            } catch (InterruptedException e) {
                e = e;
                dog.h("MediaSessionStub", "Library operation failed", e);
                String str = d46.d;
                y8a y8aVar = new y8a("no error message provided", -1, Bundle.EMPTY);
                d46Var = new d46(y8aVar.a, SystemClock.elapsedRealtime(), y8aVar);
                d46Var2 = d46Var;
                dy6 dy6Var = ey6Var.e;
                dy6Var.getClass();
                dy6Var.d(i, d46Var2);
            } catch (CancellationException e2) {
                dog.h("MediaSessionStub", "Library operation cancelled", e2);
                String str2 = d46.d;
                y8a y8aVar2 = new y8a("no error message provided", 1, Bundle.EMPTY);
                d46Var = new d46(y8aVar2.a, SystemClock.elapsedRealtime(), y8aVar2);
                d46Var2 = d46Var;
                dy6 dy6Var2 = ey6Var.e;
                dy6Var2.getClass();
                dy6Var2.d(i, d46Var2);
            } catch (ExecutionException e3) {
                e = e3;
                dog.h("MediaSessionStub", "Library operation failed", e);
                String str3 = d46.d;
                y8a y8aVar3 = new y8a("no error message provided", -1, Bundle.EMPTY);
                d46Var = new d46(y8aVar3.a, SystemClock.elapsedRealtime(), y8aVar3);
                d46Var2 = d46Var;
                dy6 dy6Var22 = ey6Var.e;
                dy6Var22.getClass();
                dy6Var22.d(i, d46Var2);
            }
            dy6 dy6Var222 = ey6Var.e;
            dy6Var222.getClass();
            dy6Var222.d(i, d46Var2);
        } catch (RemoteException e4) {
            dog.h("MediaSessionStub", "Failed to send result to browser " + ey6Var, e4);
        }
    }

    @Override // ta3
    public final int b(MediaCodecInfo mediaCodecInfo) {
        String str = (String) this.c;
        xt xtVar = f34.a;
        MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities();
        videoCapabilities.getClass();
        Range<Integer> bitrateRange = videoCapabilities.getBitrateRange();
        int i = this.b;
        return Math.abs(bitrateRange.clamp(Integer.valueOf(i)).intValue() - i);
    }

    @Override // ct7
    public final String c(int i) {
        Calendar calendar = (Calendar) this.c;
        int i2 = this.b;
        calendar.clear();
        calendar.set(1, i2);
        calendar.set(2, 0);
        calendar.add(2, i - 120);
        if (calendar.get(1) != i2) {
            return md6.D0().u0().format(calendar.getTimeInMillis());
        }
        md6 D0 = md6.D0();
        if (D0.r == null) {
            synchronized (D0) {
                if (D0.r == null) {
                    Locale locale = D0.y;
                    if (locale == null) {
                        locale = Locale.getDefault();
                    }
                    D0.r = md6.k(D0.O0(2131742013, "formatterMonthOnly", null), "MMMM", locale);
                }
            }
        }
        return D0.r.format(calendar.getTimeInMillis());
    }

    @Override // n01
    public final void cancel() {
        ConnectionsManager.getInstance(((l11) this.c).a).cancelRequest(this.b, true);
    }

    @Override // me6
    public final void d(fec fecVar, int i, boolean z, int i2, long j) {
        HashMap hashMap = (HashMap) this.c;
        String str = LaunchActivity.I1;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            n57 n57Var = (n57) ((Map.Entry) it.next()).getValue();
            fec fecVar2 = fecVar;
            u6a.B(this.b).q0(s6a.d(fecVar2, n57.E0(n57Var.k), n57Var, null, null, null, true, 0));
            fecVar = fecVar2;
        }
    }

    @Override // zn3
    public final void e(int i, long j, float[] fArr) {
        ba6 ba6Var = (ba6) this.c;
        ba6Var.x.b.add(new z96(ba6Var, this.b, fArr, i, j));
    }

    @Override // wjf
    public final Boolean f(zef zefVar, View view, Integer num, Float f, Float f2) {
        return ((eo7) this.c).j1(this.b, zefVar, view);
    }

    @Override // p79
    public final void g(float f, float f2, int i, View view) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 6:
                ((ContactsActivity) obj).s0(view, i2, i);
                break;
            default:
                mj7 mj7Var = (mj7) obj;
                jj7 jj7Var = mj7Var.S1;
                HashSet hashSet = mj7Var.X1;
                if (view instanceof p2a) {
                    w8d user = ((p2a) view).getUser();
                    long j = user.id;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                    } else {
                        hashSet.add(Long.valueOf(j));
                        mj7Var.c2.put(Long.valueOf(j), user);
                    }
                    if (hashSet.size() != i2 + 1) {
                        jj7Var.b(true, hashSet, new gj7(mj7Var, (byte) 2), null);
                        mj7Var.X0(true, false);
                        if (!TextUtils.isEmpty(mj7Var.d2)) {
                            mj7Var.d2 = null;
                            jj7Var.setText("");
                            pm.r(mj7Var.n2);
                            mj7Var.W0(true, true);
                            break;
                        }
                    } else {
                        hashSet.remove(Long.valueOf(j));
                        String G = md6.G(mj7Var.j2, "BotMultiContactsSelectorLimit", new Object[0]);
                        ey0 ey0Var = mj7Var.c;
                        new d41(ey0Var, mj7Var.K0).Q(R.raw.chats_infotip, 36, G).k(true);
                        try {
                            ey0Var.performHapticFeedback(3, 2);
                            break;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
                break;
        }
    }

    @Override // j96
    public final void invoke(Object obj) {
        ri8 ri8Var = (ri8) obj;
        ri8Var.s(this.b, (pu6) this.c);
    }

    @Override // yf7
    public final void o(boolean z) {
        ku1 ku1Var = (ku1) ((wq1) this.c).c;
        int i = this.b;
        if (i == 15 && lc2.T(ku1Var.e)) {
            jlb jlbVar = ku1Var.e;
            if (!jlbVar.megagroup || lc2.t0(jlbVar)) {
                ku1Var.getMessagesController().V(2, ku1Var.q6, z);
                return;
            }
        }
        if (i == 15) {
            ku1Var.Sa(ku1Var.w4, z);
            return;
        }
        jq7 notificationCenter = ku1Var.getNotificationCenter();
        int i2 = jq7.s;
        notificationCenter.n(ku1Var, i2);
        ku1Var.getNotificationCenter().k(i2, new Object[0]);
        ku1Var.finishFragment();
        ku1Var.getNotificationCenter().k(jq7.L2, Long.valueOf(ku1Var.q6), ku1Var.f, ku1Var.e, Boolean.valueOf(z));
    }

    @Override // p79
    public final void q(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 13:
                pj6 pj6Var = ((oj6) obj).n0;
                if (yhf.w0 != i2) {
                    ((LaunchActivity) pj6Var.getParentActivity()).P0(i2);
                }
                pj6Var.finishFragment();
                break;
            case 18:
                i48 i48Var = (i48) ((kn5) obj).b;
                i48Var.K1(i48Var.c0[i2]);
                break;
            case 19:
                ((PrivacyControlActivity) obj).presentFragment(new PrivacyControlActivity(i2, false), true);
                break;
            case 20:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.o7;
                x8d c2 = profileActivity.getMessagesController().c2(profileActivity.h1);
                if (c2 != null) {
                    c2.flags2 &= -4194305;
                    c2.note = null;
                    profileActivity.getMessagesStorage().r2(c2, true);
                }
                x5e x5eVar = new x5e();
                x5eVar.id = profileActivity.getMessagesController().s1(profileActivity.h1);
                x5eVar.note = new h1d();
                profileActivity.getConnectionsManager().sendRequest(x5eVar, null);
                profileActivity.C4();
                profileActivity.d.s(i2);
                break;
            default:
                bta btaVar = (bta) obj;
                szf.Y0(i2, btaVar.K0, btaVar.getContext());
                break;
        }
    }

    @Override // l79
    public final int run() {
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 11:
                ((x96) obj).c.g1(i, pm.M(60.0f));
                return i;
            case 21:
                return ((ena) obj).a.J1(i);
            case 23:
                return ((yte) obj).a.J1(i);
            default:
                return ((icf) obj).a.J1(i);
        }
    }

    @Override // qk
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        int i3 = this.b;
        switch (b) {
            case 4:
                pm.i3(new nu(i, i3, obj, (byte) 3), 16L);
                break;
            default:
                pm.i3(new nu(i, i3, obj, (byte) 4), 16L);
                break;
        }
    }

    @Override // zo5
    public final void y0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        t30 t30Var = (t30) this.c;
        if (this.b == t30Var.b) {
            d40 d40Var = t30Var.e;
            Bitmap m = imageReceiver.m();
            int M = ((m == null || !imageReceiver.B()) && !imageReceiver.A()) ? 0 : pm.M(64.0f);
            u30 u30Var = d40Var.B1;
            ValueAnimator valueAnimator = d40Var.L2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                d40Var.L2 = null;
            }
            if (u30Var.getCustomPaddingRight() != M) {
                ValueAnimator ofInt = ValueAnimator.ofInt(u30Var.getCustomPaddingRight(), M);
                d40Var.L2 = ofInt;
                if (M == 0) {
                    ofInt.setStartDelay(200L);
                    d40Var.L2.setDuration(100L);
                } else {
                    ofInt.setDuration(200L);
                }
                d40Var.L2.setInterpolator(new DecelerateInterpolator());
                d40Var.L2.addUpdateListener(new f0(d40Var, (byte) 12));
                d40Var.L2.start();
            }
            if (d40Var.a2.getTag() != null) {
                d40Var.b2.setImageBitmap(m);
            }
        }
    }

    public /* synthetic */ ri(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    public /* synthetic */ ri(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // zo5
    public final void b0(ImageReceiver imageReceiver) {
    }

    @Override // zo5
    public final void P0(int i, Drawable drawable) {
    }

    private final void a(View view, float f, float f2) {
    }

    private final void h(View view, float f, float f2) {
    }
}
