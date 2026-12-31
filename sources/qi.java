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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class qi implements rv7, xq5, s01, ni7, qk, gb9, yb3, mb6, rg6, cb9, ip3, te, zt2, xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qi(dr1 dr1Var, int i, boolean z) {
        this.a = (byte) 3;
        this.c = dr1Var;
        this.b = i;
    }

    @Override // qk
    public final void B(int i, int i2, boolean z) {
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

    @Override // xq5
    public final void T(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        u30 u30Var = (u30) this.c;
        if (this.b == u30Var.b) {
            e40 e40Var = u30Var.e;
            Bitmap m = imageReceiver.m();
            int M = ((m == null || !imageReceiver.B()) && !imageReceiver.A()) ? 0 : pm.M(64.0f);
            v30 v30Var = e40Var.B1;
            ValueAnimator valueAnimator = e40Var.L2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                e40Var.L2 = null;
            }
            if (v30Var.getCustomPaddingRight() != M) {
                ValueAnimator ofInt = ValueAnimator.ofInt(v30Var.getCustomPaddingRight(), M);
                e40Var.L2 = ofInt;
                if (M == 0) {
                    ofInt.setStartDelay(200L);
                    e40Var.L2.setDuration(100L);
                } else {
                    ofInt.setDuration(200L);
                }
                e40Var.L2.setInterpolator(new DecelerateInterpolator());
                e40Var.L2.addUpdateListener(new f0(e40Var, (byte) 12));
                e40Var.L2.start();
            }
            if (e40Var.a2.getTag() != null) {
                e40Var.b2.setImageBitmap(m);
            }
        }
    }

    @Override // yb3
    public final int a(MediaCodecInfo mediaCodecInfo) {
        String str = (String) this.c;
        xt xtVar = x44.a;
        MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities();
        videoCapabilities.getClass();
        Range<Integer> bitrateRange = videoCapabilities.getBitrateRange();
        int i = this.b;
        return Math.abs(bitrateRange.clamp(Integer.valueOf(i)).intValue() - i);
    }

    @Override // zt2
    public final void accept(Object obj) {
        i66 i66Var;
        i66 i66Var2;
        l07 l07Var = (l07) this.c;
        int i = this.b;
        try {
            try {
                i66Var2 = (i66) ((ib6) obj).get();
                a7i.l(i66Var2, "LibraryResult must not be null");
            } catch (InterruptedException e) {
                e = e;
                log.h("MediaSessionStub", "Library operation failed", e);
                String str = i66.d;
                lda ldaVar = new lda("no error message provided", -1, Bundle.EMPTY);
                i66Var = new i66(ldaVar.a, SystemClock.elapsedRealtime(), ldaVar);
                i66Var2 = i66Var;
                k07 k07Var = l07Var.e;
                k07Var.getClass();
                k07Var.f(i, i66Var2);
            } catch (CancellationException e2) {
                log.h("MediaSessionStub", "Library operation cancelled", e2);
                String str2 = i66.d;
                lda ldaVar2 = new lda("no error message provided", 1, Bundle.EMPTY);
                i66Var = new i66(ldaVar2.a, SystemClock.elapsedRealtime(), ldaVar2);
                i66Var2 = i66Var;
                k07 k07Var2 = l07Var.e;
                k07Var2.getClass();
                k07Var2.f(i, i66Var2);
            } catch (ExecutionException e3) {
                e = e3;
                log.h("MediaSessionStub", "Library operation failed", e);
                String str3 = i66.d;
                lda ldaVar3 = new lda("no error message provided", -1, Bundle.EMPTY);
                i66Var = new i66(ldaVar3.a, SystemClock.elapsedRealtime(), ldaVar3);
                i66Var2 = i66Var;
                k07 k07Var22 = l07Var.e;
                k07Var22.getClass();
                k07Var22.f(i, i66Var2);
            }
            k07 k07Var222 = l07Var.e;
            k07Var222.getClass();
            k07Var222.f(i, i66Var2);
        } catch (RemoteException e4) {
            log.h("MediaSessionStub", "Failed to send result to browser " + l07Var, e4);
        }
    }

    @Override // rv7
    public final String b(int i) {
        Calendar calendar = (Calendar) this.c;
        int i2 = this.b;
        calendar.clear();
        calendar.set(1, i2);
        calendar.set(2, 0);
        calendar.add(2, i - 120);
        if (calendar.get(1) != i2) {
            return rf6.D0().u0().format(calendar.getTimeInMillis());
        }
        rf6 D0 = rf6.D0();
        if (D0.r == null) {
            synchronized (D0) {
                if (D0.r == null) {
                    Locale locale = D0.y;
                    if (locale == null) {
                        locale = Locale.getDefault();
                    }
                    D0.r = rf6.k(D0.O0(2131742075, "formatterMonthOnly", null), "MMMM", locale);
                }
            }
        }
        return D0.r.format(calendar.getTimeInMillis());
    }

    @Override // rg6
    public final void c(mfc mfcVar, int i, boolean z, int i2, long j) {
        HashMap hashMap = (HashMap) this.c;
        String str = LaunchActivity.I1;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            z77 z77Var = (z77) ((Map.Entry) it.next()).getValue();
            mfc mfcVar2 = mfcVar;
            hba.B(this.b).q0(fba.b(mfcVar2, z77.E0(z77Var.k), z77Var, null, null, null, true, 0));
            mfcVar = mfcVar2;
        }
    }

    @Override // s01
    public final void cancel() {
        ConnectionsManager.getInstance(((q11) this.c).a).cancelRequest(this.b, true);
    }

    @Override // ip3
    public final void d(int i, long j, float[] fArr) {
        dc6 dc6Var = (dc6) this.c;
        dc6Var.x.b.add(new z80(dc6Var, this.b, fArr, i, j));
    }

    @Override // gb9
    public final void e(float f, float f2, int i, View view) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 6:
                ((ContactsActivity) obj).r0(view, i2, i);
                break;
            default:
                bm7 bm7Var = (bm7) obj;
                yl7 yl7Var = bm7Var.S1;
                HashSet hashSet = bm7Var.X1;
                if (view instanceof b7a) {
                    s8d user = ((b7a) view).getUser();
                    long j = user.id;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                    } else {
                        hashSet.add(Long.valueOf(j));
                        bm7Var.c2.put(Long.valueOf(j), user);
                    }
                    if (hashSet.size() != i2 + 1) {
                        yl7Var.b(true, hashSet, new vl7(bm7Var, (byte) 2), null);
                        bm7Var.X0(true, false);
                        if (!TextUtils.isEmpty(bm7Var.d2)) {
                            bm7Var.d2 = null;
                            yl7Var.setText("");
                            pm.r(bm7Var.n2);
                            bm7Var.W0(true, true);
                            break;
                        }
                    } else {
                        hashSet.remove(Long.valueOf(j));
                        String G = rf6.G(bm7Var.j2, "BotMultiContactsSelectorLimit", new Object[0]);
                        jy0 jy0Var = bm7Var.c;
                        new j41(jy0Var, bm7Var.K0).Q(R.raw.chats_infotip, 36, G).k(true);
                        try {
                            jy0Var.performHapticFeedback(3, 2);
                            break;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
                break;
        }
    }

    @Override // xjf
    public final Boolean f(aff affVar, View view, Integer num, Float f, Float f2) {
        return ((rq7) this.c).j1(this.b, affVar, view);
    }

    @Override // mb6
    public final void invoke(Object obj) {
        ll8 ll8Var = (ll8) obj;
        ll8Var.r(this.b, (ww6) this.c);
    }

    @Override // gb9
    public final void o(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 13:
                tl6 tl6Var = ((sl6) obj).n0;
                if (zhf.w0 != i2) {
                    ((LaunchActivity) tl6Var.getParentActivity()).P0(i2);
                }
                tl6Var.finishFragment();
                break;
            case 18:
                x68 x68Var = (x68) ((uv5) obj).b;
                x68Var.K1(x68Var.c0[i2]);
                break;
            case 19:
                ((PrivacyControlActivity) obj).presentFragment(new PrivacyControlActivity(i2, false), true);
                break;
            case 20:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.o7;
                t8d c2 = profileActivity.getMessagesController().c2(profileActivity.h1);
                if (c2 != null) {
                    c2.flags2 &= -4194305;
                    c2.note = null;
                    profileActivity.getMessagesStorage().r2(c2, true);
                }
                s5e s5eVar = new s5e();
                s5eVar.id = profileActivity.getMessagesController().s1(profileActivity.h1);
                s5eVar.note = new TLRPC.TL_textWithEntities();
                profileActivity.getConnectionsManager().sendRequest(s5eVar, null);
                profileActivity.C4();
                profileActivity.d.s(i2);
                break;
            default:
                zxa zxaVar = (zxa) obj;
                wzf.Y0(i2, zxaVar.K0, zxaVar.getContext());
                break;
        }
    }

    @Override // cb9
    public final int run() {
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 11:
                ((ac6) obj).c.g1(i, pm.M(60.0f));
                return i;
            case 21:
                return ((asa) obj).a.J1(i);
            case 23:
                return ((ute) obj).a.J1(i);
            default:
                return ((hcf) obj).a.J1(i);
        }
    }

    @Override // ni7
    public final void s(boolean z) {
        wu1 wu1Var = ((dr1) this.c).b;
        int i = this.b;
        if (i == 15 && gd2.T(wu1Var.e)) {
            iqb iqbVar = wu1Var.e;
            if (!iqbVar.megagroup || gd2.t0(iqbVar)) {
                wu1Var.getMessagesController().V(2, wu1Var.q6, z);
                return;
            }
        }
        if (i == 15) {
            wu1Var.Sa(wu1Var.w4, z);
            return;
        }
        ws7 notificationCenter = wu1Var.getNotificationCenter();
        int i2 = ws7.s;
        notificationCenter.n(wu1Var, i2);
        wu1Var.getNotificationCenter().k(i2, new Object[0]);
        wu1Var.finishFragment();
        wu1Var.getNotificationCenter().k(ws7.L2, Long.valueOf(wu1Var.q6), wu1Var.f, wu1Var.e, Boolean.valueOf(z));
    }

    @Override // gb9
    public final boolean u(View view) {
        byte b = this.a;
        return false;
    }

    public /* synthetic */ qi(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    public /* synthetic */ qi(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // xq5
    public final void I(ImageReceiver imageReceiver) {
    }

    @Override // xq5
    public final void t0(int i, Drawable drawable) {
    }

    private final void g(View view, float f, float f2) {
    }

    private final void h(View view, float f, float f2) {
    }
}
