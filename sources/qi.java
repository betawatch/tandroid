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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qi implements k58, rz5, d21, ds7, bl, en9, ig3, zk6, rp6, an9, xt3, ve, ey2, dge {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qi(ht1 ht1Var, int i, boolean z) {
        this.a = (byte) 3;
        this.c = ht1Var;
        this.b = i;
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        int i3 = this.b;
        switch (b) {
            case 4:
                an.i3(new av(i, i3, obj, (byte) 3), 16L);
                break;
            default:
                an.i3(new av(i, i3, obj, (byte) 4), 16L);
                break;
        }
    }

    @Override // ig3
    public final int a(MediaCodecInfo mediaCodecInfo) {
        String str = (String) this.c;
        ku kuVar = ja4.a;
        MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities();
        videoCapabilities.getClass();
        Range<Integer> bitrateRange = videoCapabilities.getBitrateRange();
        int i = this.b;
        return Math.abs(bitrateRange.clamp(Integer.valueOf(i)).intValue() - i);
    }

    @Override // ey2
    public final void accept(Object obj) {
        pf6 pf6Var;
        pf6 pf6Var2;
        l97 l97Var = (l97) this.c;
        int i = this.b;
        try {
            try {
                pf6Var2 = (pf6) ((vk6) obj).get();
                v2h.l(pf6Var2, "LibraryResult must not be null");
            } catch (InterruptedException e) {
                e = e;
                flf.h("MediaSessionStub", "Library operation failed", e);
                String str = pf6.d;
                ira iraVar = new ira("no error message provided", -1, Bundle.EMPTY);
                pf6Var = new pf6(iraVar.a, SystemClock.elapsedRealtime(), iraVar);
                pf6Var2 = pf6Var;
                k97 k97Var = l97Var.e;
                k97Var.getClass();
                k97Var.d(i, pf6Var2);
            } catch (CancellationException e2) {
                flf.h("MediaSessionStub", "Library operation cancelled", e2);
                String str2 = pf6.d;
                ira iraVar2 = new ira("no error message provided", 1, Bundle.EMPTY);
                pf6Var = new pf6(iraVar2.a, SystemClock.elapsedRealtime(), iraVar2);
                pf6Var2 = pf6Var;
                k97 k97Var2 = l97Var.e;
                k97Var2.getClass();
                k97Var2.d(i, pf6Var2);
            } catch (ExecutionException e3) {
                e = e3;
                flf.h("MediaSessionStub", "Library operation failed", e);
                String str3 = pf6.d;
                ira iraVar3 = new ira("no error message provided", -1, Bundle.EMPTY);
                pf6Var = new pf6(iraVar3.a, SystemClock.elapsedRealtime(), iraVar3);
                pf6Var2 = pf6Var;
                k97 k97Var22 = l97Var.e;
                k97Var22.getClass();
                k97Var22.d(i, pf6Var2);
            }
            k97 k97Var222 = l97Var.e;
            k97Var222.getClass();
            k97Var222.d(i, pf6Var2);
        } catch (RemoteException e4) {
            flf.h("MediaSessionStub", "Failed to send result to browser " + l97Var, e4);
        }
    }

    @Override // rp6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        HashMap hashMap = (HashMap) this.c;
        String str = LaunchActivity.I1;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            hh7 hh7Var = (hh7) ((Map.Entry) it.next()).getValue();
            TLRPC.MessageMedia messageMedia2 = messageMedia;
            xoa.B(this.b).q0(voa.d(messageMedia2, hh7.E0(hh7Var.k), hh7Var, null, null, null, true, 0));
            messageMedia = messageMedia2;
        }
    }

    @Override // k58
    public final String c(int i) {
        Calendar calendar = (Calendar) this.c;
        int i2 = this.b;
        calendar.clear();
        calendar.set(1, i2);
        calendar.set(2, 0);
        calendar.add(2, i - 120);
        if (calendar.get(1) != i2) {
            return oo6.D0().u0().format(calendar.getTimeInMillis());
        }
        oo6 D0 = oo6.D0();
        if (D0.r == null) {
            synchronized (D0) {
                if (D0.r == null) {
                    Locale locale = D0.y;
                    if (locale == null) {
                        locale = Locale.getDefault();
                    }
                    D0.r = oo6.k(D0.O0(2131742112, "formatterMonthOnly", null), "MMMM", locale);
                }
            }
        }
        return D0.r.format(calendar.getTimeInMillis());
    }

    @Override // d21
    public final void cancel() {
        ConnectionsManager.getInstance(((b31) this.c).a).cancelRequest(this.b, true);
    }

    @Override // en9
    public final void d(float f, float f2, int i, View view) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 6:
                ((ContactsActivity) obj).s0(view, i2, i);
                break;
            default:
                sv7 sv7Var = (sv7) obj;
                pv7 pv7Var = sv7Var.S1;
                HashSet hashSet = sv7Var.X1;
                if (view instanceof jka) {
                    TLRPC.User user = ((jka) view).getUser();
                    long j = user.id;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                    } else {
                        hashSet.add(Long.valueOf(j));
                        sv7Var.c2.put(Long.valueOf(j), user);
                    }
                    if (hashSet.size() != i2 + 1) {
                        pv7Var.b(true, hashSet, new mv7(sv7Var, (byte) 2), null);
                        sv7Var.X0(true, false);
                        if (!TextUtils.isEmpty(sv7Var.d2)) {
                            sv7Var.d2 = null;
                            pv7Var.setText("");
                            an.r(sv7Var.n2);
                            sv7Var.W0(true, true);
                            break;
                        }
                    } else {
                        hashSet.remove(Long.valueOf(j));
                        String G = oo6.G(sv7Var.j2, "BotMultiContactsSelectorLimit", new Object[0]);
                        uz0 uz0Var = sv7Var.c;
                        new w51(uz0Var, sv7Var.K0).Q(R.raw.chats_infotip, 36, G).k(true);
                        try {
                            uz0Var.performHapticFeedback(3, 2);
                            break;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
                break;
        }
    }

    @Override // dge
    public final Boolean e(zae zaeVar, View view, Integer num, Float f, Float f2) {
        return ((k08) this.c).j1(this.b, zaeVar, view);
    }

    @Override // xt3
    public final void f(int i, long j, float[] fArr) {
        rl6 rl6Var = (rl6) this.c;
        rl6Var.x.b.add(new u90(rl6Var, this.b, fArr, i, j));
    }

    @Override // zk6
    public final void invoke(Object obj) {
        xv8 xv8Var = (xv8) obj;
        xv8Var.s(this.b, (x57) this.c);
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 13:
                vu6 vu6Var = ((uu6) obj).m0;
                if (aee.w0 != i2) {
                    ((LaunchActivity) vu6Var.getParentActivity()).P0(i2);
                }
                vu6Var.finishFragment();
                break;
            case 18:
                rg8 rg8Var = ((cg8) obj).a;
                rg8Var.K1(rg8Var.c0[i2]);
                break;
            case 19:
                ((PrivacyControlActivity) obj).presentFragment(new PrivacyControlActivity(i2, false), true);
                break;
            case 20:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.o7;
                TLRPC.UserFull c2 = profileActivity.getMessagesController().c2(profileActivity.h1);
                if (c2 != null) {
                    c2.flags2 &= -4194305;
                    c2.note = null;
                    profileActivity.getMessagesStorage().q2(c2, true);
                }
                k0d k0dVar = new k0d();
                k0dVar.id = profileActivity.getMessagesController().s1(profileActivity.h1);
                k0dVar.note = new TLRPC.TL_textWithEntities();
                profileActivity.getConnectionsManager().sendRequest(k0dVar, null);
                profileActivity.C4();
                profileActivity.d.s(i2);
                break;
            default:
                hdb hdbVar = (hdb) obj;
                bwe.Y0(i2, hdbVar.K0, hdbVar.getContext());
                break;
        }
    }

    @Override // ds7
    public final void p(boolean z) {
        qx1 qx1Var = ((ht1) this.c).b;
        int i = this.b;
        if (i == 15 && xg2.T(qx1Var.e)) {
            TLRPC.Chat chat = qx1Var.e;
            if (!chat.megagroup || xg2.t0(chat)) {
                qx1Var.getMessagesController().V(2, qx1Var.q6, z);
                return;
            }
        }
        if (i == 15) {
            qx1Var.Sa(qx1Var.w4, z);
            return;
        }
        q28 notificationCenter = qx1Var.getNotificationCenter();
        int i2 = q28.s;
        notificationCenter.n(qx1Var, i2);
        qx1Var.getNotificationCenter().k(i2, new Object[0]);
        qx1Var.finishFragment();
        qx1Var.getNotificationCenter().k(q28.L2, Long.valueOf(qx1Var.q6), qx1Var.f, qx1Var.e, Boolean.valueOf(z));
    }

    @Override // en9
    public final void q(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // an9
    public final int run() {
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 11:
                ((ol6) obj).c.g1(i, an.M(60.0f));
                return i;
            default:
                return ((a7b) obj).a.J1(i);
        }
    }

    @Override // en9
    public final boolean u(View view) {
        byte b = this.a;
        return false;
    }

    @Override // rz5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        o40 o40Var = (o40) this.c;
        if (this.b == o40Var.b) {
            y40 y40Var = o40Var.e;
            Bitmap m = imageReceiver.m();
            int M = ((m == null || !imageReceiver.B()) && !imageReceiver.A()) ? 0 : an.M(64.0f);
            p40 p40Var = y40Var.B1;
            ValueAnimator valueAnimator = y40Var.L2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                y40Var.L2 = null;
            }
            if (p40Var.getCustomPaddingRight() != M) {
                ValueAnimator ofInt = ValueAnimator.ofInt(p40Var.getCustomPaddingRight(), M);
                y40Var.L2 = ofInt;
                if (M == 0) {
                    ofInt.setStartDelay(200L);
                    y40Var.L2.setDuration(100L);
                } else {
                    ofInt.setDuration(200L);
                }
                y40Var.L2.setInterpolator(new DecelerateInterpolator());
                y40Var.L2.addUpdateListener(new f0(y40Var, (byte) 12));
                y40Var.L2.start();
            }
            if (y40Var.a2.getTag() != null) {
                y40Var.b2.setImageBitmap(m);
            }
        }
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

    @Override // rz5
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override // rz5
    public final void N(int i, Drawable drawable) {
    }

    private final void g(View view, float f, float f2) {
    }

    private final void h(View view, float f, float f2) {
    }
}
