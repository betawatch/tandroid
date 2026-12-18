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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rh implements o48, uy5, k11, jr7, ck, qm9, nf3, yj6, wd, ro6, mm9, xs3, kx2, xvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ rh(qs1 qs1Var, int i, boolean z) {
        this.a = (byte) 3;
        this.c = qs1Var;
        this.b = i;
    }

    @Override // ck
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        int i3 = this.b;
        switch (b) {
            case 4:
                cm.g3(new cu(i, i3, obj, (byte) 3), 16L);
                break;
            default:
                cm.g3(new cu(i, i3, obj, (byte) 4), 16L);
                break;
        }
    }

    @Override // qm9
    public final boolean J(View view) {
        byte b = this.a;
        return false;
    }

    @Override // nf3
    public final int a(MediaCodecInfo mediaCodecInfo) {
        String str = (String) this.c;
        mt mtVar = j94.a;
        MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities();
        videoCapabilities.getClass();
        Range<Integer> bitrateRange = videoCapabilities.getBitrateRange();
        int i = this.b;
        return Math.abs(bitrateRange.clamp(Integer.valueOf(i)).intValue() - i);
    }

    @Override // kx2
    public final void accept(Object obj) {
        qe6 qe6Var;
        qe6 qe6Var2;
        v87 v87Var = (v87) this.c;
        int i = this.b;
        try {
            try {
                qe6Var2 = (qe6) ((uj6) obj).get();
                nif.l(qe6Var2, "LibraryResult must not be null");
            } catch (InterruptedException e) {
                e = e;
                v0e.h("MediaSessionStub", "Library operation failed", e);
                String str = qe6.d;
                yqa yqaVar = new yqa("no error message provided", -1, Bundle.EMPTY);
                qe6Var = new qe6(yqaVar.a, SystemClock.elapsedRealtime(), yqaVar);
                qe6Var2 = qe6Var;
                u87 u87Var = v87Var.e;
                u87Var.getClass();
                u87Var.d(i, qe6Var2);
            } catch (CancellationException e2) {
                v0e.h("MediaSessionStub", "Library operation cancelled", e2);
                String str2 = qe6.d;
                yqa yqaVar2 = new yqa("no error message provided", 1, Bundle.EMPTY);
                qe6Var = new qe6(yqaVar2.a, SystemClock.elapsedRealtime(), yqaVar2);
                qe6Var2 = qe6Var;
                u87 u87Var2 = v87Var.e;
                u87Var2.getClass();
                u87Var2.d(i, qe6Var2);
            } catch (ExecutionException e3) {
                e = e3;
                v0e.h("MediaSessionStub", "Library operation failed", e);
                String str3 = qe6.d;
                yqa yqaVar3 = new yqa("no error message provided", -1, Bundle.EMPTY);
                qe6Var = new qe6(yqaVar3.a, SystemClock.elapsedRealtime(), yqaVar3);
                qe6Var2 = qe6Var;
                u87 u87Var22 = v87Var.e;
                u87Var22.getClass();
                u87Var22.d(i, qe6Var2);
            }
            u87 u87Var222 = v87Var.e;
            u87Var222.getClass();
            u87Var222.d(i, qe6Var2);
        } catch (RemoteException e4) {
            v0e.h("MediaSessionStub", "Failed to send result to browser " + v87Var, e4);
        }
    }

    @Override // ro6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        HashMap hashMap = (HashMap) this.c;
        String str = LaunchActivity.G1;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            ug7 ug7Var = (ug7) ((Map.Entry) it.next()).getValue();
            TLRPC.MessageMedia messageMedia2 = messageMedia;
            noa.B(this.b).q0(loa.d(messageMedia2, ug7.B0(ug7Var.k), ug7Var, null, null, null, true, 0));
            messageMedia = messageMedia2;
        }
    }

    @Override // o48
    public final String c(int i) {
        Calendar calendar = (Calendar) this.c;
        int i2 = this.b;
        calendar.clear();
        calendar.set(1, i2);
        calendar.set(2, 0);
        calendar.add(2, i - 120);
        if (calendar.get(1) != i2) {
            return on6.D0().u0().format(calendar.getTimeInMillis());
        }
        on6 D0 = on6.D0();
        if (D0.r == null) {
            synchronized (D0) {
                if (D0.r == null) {
                    Locale locale = D0.y;
                    if (locale == null) {
                        locale = Locale.getDefault();
                    }
                    D0.r = on6.k(D0.O0(2131742185, "formatterMonthOnly", null), "MMMM", locale);
                }
            }
        }
        return D0.r.format(calendar.getTimeInMillis());
    }

    @Override // k11
    public final void cancel() {
        ConnectionsManager.getInstance(((h21) this.c).a).cancelRequest(this.b, true);
    }

    @Override // xs3
    public final void d(int i, long j, float[] fArr) {
        qk6 qk6Var = (qk6) this.c;
        qk6Var.x.b.add(new w80(qk6Var, this.b, fArr, i, j));
    }

    @Override // xvc
    public final Boolean e(zqc zqcVar, View view, Integer num, Float f, Float f2) {
        return ((pz7) this.c).m1(this.b, zqcVar, view);
    }

    @Override // qm9
    public final void f(float f, float f2, int i, View view) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 6:
                ((ContactsActivity) obj).r0(view, i2, i);
                break;
            default:
                zu7 zu7Var = (zu7) obj;
                vu7 vu7Var = zu7Var.S1;
                HashSet hashSet = zu7Var.X1;
                if (view instanceof yja) {
                    TLRPC.User user = ((yja) view).getUser();
                    long j = user.id;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                    } else {
                        hashSet.add(Long.valueOf(j));
                        zu7Var.c2.put(Long.valueOf(j), user);
                    }
                    if (hashSet.size() != i2 + 1) {
                        vu7Var.b(true, hashSet, new su7(zu7Var, (byte) 2), null);
                        zu7Var.W0(true, false);
                        if (!TextUtils.isEmpty(zu7Var.d2)) {
                            zu7Var.d2 = null;
                            vu7Var.setText("");
                            cm.r(zu7Var.n2);
                            zu7Var.V0(true, true);
                            break;
                        }
                    } else {
                        hashSet.remove(Long.valueOf(j));
                        String G = on6.G(zu7Var.j2, "BotMultiContactsSelectorLimit", new Object[0]);
                        az0 az0Var = zu7Var.c;
                        new d51(az0Var, zu7Var.K0).Q(R.raw.chats_infotip, 36, G).k(true);
                        try {
                            az0Var.performHapticFeedback(3, 2);
                            break;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
                break;
        }
    }

    @Override // yj6
    public final void invoke(Object obj) {
        pv8 pv8Var = (pv8) obj;
        pv8Var.s(this.b, (g57) this.c);
    }

    @Override // jr7
    public final void m(boolean z) {
        zw1 zw1Var = ((qs1) this.c).b;
        int i = this.b;
        if (i == 15 && dg2.T(zw1Var.e)) {
            TLRPC.Chat chat = zw1Var.e;
            if (!chat.megagroup || dg2.t0(chat)) {
                zw1Var.getMessagesController().V(2, zw1Var.o6, z);
                return;
            }
        }
        if (i == 15) {
            zw1Var.La(zw1Var.v4, z);
            return;
        }
        v18 notificationCenter = zw1Var.getNotificationCenter();
        int i2 = v18.s;
        notificationCenter.n(zw1Var, i2);
        zw1Var.getNotificationCenter().k(i2, new Object[0]);
        zw1Var.finishFragment();
        zw1Var.getNotificationCenter().k(v18.L2, Long.valueOf(zw1Var.o6), zw1Var.f, zw1Var.e, Boolean.valueOf(z));
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 10:
                String str = LaunchActivity.G1;
                ArrayList arrayList = ((LaunchActivity) obj).h0;
                if (!arrayList.isEmpty()) {
                    ep7.s1(i2).I3("spambot", (e) y40.g(1, arrayList), 1, null);
                    break;
                }
                break;
            case 14:
                ut6 ut6Var = ((tt6) obj).k0;
                if (ztc.w0 != i2) {
                    ((LaunchActivity) ut6Var.getParentActivity()).N0(i2);
                }
                ut6Var.finishFragment();
                break;
            case 19:
                lg8 lg8Var = ((vf8) obj).a;
                lg8Var.K1(lg8Var.c0[i2]);
                break;
            case 20:
                ((PrivacyControlActivity) obj).presentFragment(new PrivacyControlActivity(i2, false), true);
                break;
            default:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.v7;
                TLRPC.UserFull Y1 = profileActivity.getMessagesController().Y1(profileActivity.h1);
                if (Y1 != null) {
                    Y1.flags2 &= -4194305;
                    Y1.note = null;
                    profileActivity.getMessagesStorage().p2(Y1, true);
                }
                TLRPC.TL_updateContactNote tL_updateContactNote = new TLRPC.TL_updateContactNote();
                tL_updateContactNote.id = profileActivity.getMessagesController().o1(profileActivity.h1);
                tL_updateContactNote.note = new TLRPC.TL_textWithEntities();
                profileActivity.getConnectionsManager().sendRequest(tL_updateContactNote, null);
                profileActivity.x4();
                profileActivity.d.s(i2);
                break;
        }
    }

    @Override // mm9
    public final int run() {
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 12:
                ((nk6) obj).c.g1(i, cm.M(60.0f));
                return i;
            default:
                return ((k6b) obj).a.H1(i);
        }
    }

    @Override // uy5
    public final void u(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        p30 p30Var = (p30) this.c;
        if (this.b == p30Var.b) {
            z30 z30Var = p30Var.e;
            Bitmap m = imageReceiver.m();
            int M = ((m == null || !imageReceiver.B()) && !imageReceiver.A()) ? 0 : cm.M(64.0f);
            q30 q30Var = z30Var.B1;
            ValueAnimator valueAnimator = z30Var.L2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                z30Var.L2 = null;
            }
            if (q30Var.getCustomPaddingRight() != M) {
                ValueAnimator ofInt = ValueAnimator.ofInt(q30Var.getCustomPaddingRight(), M);
                z30Var.L2 = ofInt;
                if (M == 0) {
                    ofInt.setStartDelay(200L);
                    z30Var.L2.setDuration(100L);
                } else {
                    ofInt.setDuration(200L);
                }
                z30Var.L2.setInterpolator(new DecelerateInterpolator());
                z30Var.L2.addUpdateListener(new f0(z30Var, (byte) 11));
                z30Var.L2.start();
            }
            if (z30Var.a2.getTag() != null) {
                z30Var.b2.setImageBitmap(m);
            }
        }
    }

    @Override // qm9
    public final void y(View view, float f, float f2) {
        byte b = this.a;
    }

    public /* synthetic */ rh(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    public /* synthetic */ rh(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // uy5
    public final void l(ImageReceiver imageReceiver) {
    }

    @Override // uy5
    public final void E(int i, Drawable drawable) {
    }

    private final void g(View view, float f, float f2) {
    }

    private final void h(View view, float f, float f2) {
    }
}
