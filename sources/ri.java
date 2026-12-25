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
import org.telegram.tlgen.TLMethod_contacts_updateContactNote;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ri implements p58, xz5, i21, hs7, cl, jn9, pg3, fl6, xp6, fn9, cu3, we, ly2, bxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ri(mt1 mt1Var, int i, boolean z) {
        this.a = (byte) 3;
        this.c = mt1Var;
        this.b = i;
    }

    @Override // cl
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        int i3 = this.b;
        switch (b) {
            case 4:
                cn.h3(new cv(i, i3, obj, (byte) 3), 16L);
                break;
            default:
                cn.h3(new cv(i, i3, obj, (byte) 4), 16L);
                break;
        }
    }

    @Override // jn9
    public final boolean G(View view) {
        byte b = this.a;
        return false;
    }

    @Override // pg3
    public final int a(MediaCodecInfo mediaCodecInfo) {
        String str = (String) this.c;
        mu muVar = oa4.a;
        MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities();
        videoCapabilities.getClass();
        Range<Integer> bitrateRange = videoCapabilities.getBitrateRange();
        int i = this.b;
        return Math.abs(bitrateRange.clamp(Integer.valueOf(i)).intValue() - i);
    }

    @Override // ly2
    public final void accept(Object obj) {
        wf6 wf6Var;
        wf6 wf6Var2;
        s97 s97Var = (s97) this.c;
        int i = this.b;
        try {
            try {
                wf6Var2 = (wf6) ((bl6) obj).get();
                tjf.l(wf6Var2, "LibraryResult must not be null");
            } catch (InterruptedException e) {
                e = e;
                b2e.h("MediaSessionStub", "Library operation failed", e);
                String str = wf6.d;
                pra praVar = new pra("no error message provided", -1, Bundle.EMPTY);
                wf6Var = new wf6(praVar.a, SystemClock.elapsedRealtime(), praVar);
                wf6Var2 = wf6Var;
                r97 r97Var = s97Var.e;
                r97Var.getClass();
                r97Var.d(i, wf6Var2);
            } catch (CancellationException e2) {
                b2e.h("MediaSessionStub", "Library operation cancelled", e2);
                String str2 = wf6.d;
                pra praVar2 = new pra("no error message provided", 1, Bundle.EMPTY);
                wf6Var = new wf6(praVar2.a, SystemClock.elapsedRealtime(), praVar2);
                wf6Var2 = wf6Var;
                r97 r97Var2 = s97Var.e;
                r97Var2.getClass();
                r97Var2.d(i, wf6Var2);
            } catch (ExecutionException e3) {
                e = e3;
                b2e.h("MediaSessionStub", "Library operation failed", e);
                String str3 = wf6.d;
                pra praVar3 = new pra("no error message provided", -1, Bundle.EMPTY);
                wf6Var = new wf6(praVar3.a, SystemClock.elapsedRealtime(), praVar3);
                wf6Var2 = wf6Var;
                r97 r97Var22 = s97Var.e;
                r97Var22.getClass();
                r97Var22.d(i, wf6Var2);
            }
            r97 r97Var222 = s97Var.e;
            r97Var222.getClass();
            r97Var222.d(i, wf6Var2);
        } catch (RemoteException e4) {
            b2e.h("MediaSessionStub", "Failed to send result to browser " + s97Var, e4);
        }
    }

    @Override // xp6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        HashMap hashMap = (HashMap) this.c;
        String str = LaunchActivity.I1;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            qh7 qh7Var = (qh7) ((Map.Entry) it.next()).getValue();
            TLRPC.MessageMedia messageMedia2 = messageMedia;
            epa.B(this.b).q0(cpa.d(messageMedia2, qh7.E0(qh7Var.k), qh7Var, null, null, null, true, 0));
            messageMedia = messageMedia2;
        }
    }

    @Override // p58
    public final String c(int i) {
        Calendar calendar = (Calendar) this.c;
        int i2 = this.b;
        calendar.clear();
        calendar.set(1, i2);
        calendar.set(2, 0);
        calendar.add(2, i - 120);
        if (calendar.get(1) != i2) {
            return uo6.D0().u0().format(calendar.getTimeInMillis());
        }
        uo6 D0 = uo6.D0();
        if (D0.r == null) {
            synchronized (D0) {
                if (D0.r == null) {
                    Locale locale = D0.y;
                    if (locale == null) {
                        locale = Locale.getDefault();
                    }
                    D0.r = uo6.k(D0.O0(2131742112, "formatterMonthOnly", null), "MMMM", locale);
                }
            }
        }
        return D0.r.format(calendar.getTimeInMillis());
    }

    @Override // i21
    public final void cancel() {
        ConnectionsManager.getInstance(((g31) this.c).a).cancelRequest(this.b, true);
    }

    @Override // cu3
    public final void d(int i, long j, float[] fArr) {
        xl6 xl6Var = (xl6) this.c;
        xl6Var.x.b.add(new w90(xl6Var, this.b, fArr, i, j));
    }

    @Override // bxc
    public final Boolean e(yrc yrcVar, View view, Integer num, Float f, Float f2) {
        return ((o08) this.c).j1(this.b, yrcVar, view);
    }

    @Override // jn9
    public final void f(float f, float f2, int i, View view) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 6:
                ((ContactsActivity) obj).r0(view, i2, i);
                break;
            default:
                wv7 wv7Var = (wv7) obj;
                tv7 tv7Var = wv7Var.S1;
                HashSet hashSet = wv7Var.X1;
                if (view instanceof qka) {
                    TLRPC.User user = ((qka) view).getUser();
                    long j = user.id;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                    } else {
                        hashSet.add(Long.valueOf(j));
                        wv7Var.c2.put(Long.valueOf(j), user);
                    }
                    if (hashSet.size() != i2 + 1) {
                        tv7Var.b(true, hashSet, new qv7(wv7Var, (byte) 2), null);
                        wv7Var.X0(true, false);
                        if (!TextUtils.isEmpty(wv7Var.d2)) {
                            wv7Var.d2 = null;
                            tv7Var.setText("");
                            cn.r(wv7Var.n2);
                            wv7Var.W0(true, true);
                            break;
                        }
                    } else {
                        hashSet.remove(Long.valueOf(j));
                        String G = uo6.G(wv7Var.j2, "BotMultiContactsSelectorLimit", new Object[0]);
                        yz0 yz0Var = wv7Var.c;
                        new b61(yz0Var, wv7Var.K0).Q(R.raw.chats_infotip, 36, G).k(true);
                        try {
                            yz0Var.performHapticFeedback(3, 2);
                            break;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
                break;
        }
    }

    @Override // fl6
    public final void invoke(Object obj) {
        cw8 cw8Var = (cw8) obj;
        cw8Var.s(this.b, (d67) this.c);
    }

    @Override // hs7
    public final void p(boolean z) {
        wx1 wx1Var = ((mt1) this.c).b;
        int i = this.b;
        if (i == 15 && fh2.T(wx1Var.e)) {
            TLRPC.Chat chat = wx1Var.e;
            if (!chat.megagroup || fh2.t0(chat)) {
                wx1Var.getMessagesController().V(2, wx1Var.p6, z);
                return;
            }
        }
        if (i == 15) {
            wx1Var.Pa(wx1Var.w4, z);
            return;
        }
        v28 notificationCenter = wx1Var.getNotificationCenter();
        int i2 = v28.s;
        notificationCenter.n(wx1Var, i2);
        wx1Var.getNotificationCenter().k(i2, new Object[0]);
        wx1Var.finishFragment();
        wx1Var.getNotificationCenter().k(v28.L2, Long.valueOf(wx1Var.p6), wx1Var.f, wx1Var.e, Boolean.valueOf(z));
    }

    @Override // fn9
    public final int run() {
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 11:
                ((ul6) obj).c.g1(i, cn.M(60.0f));
                return i;
            default:
                return ((h7b) obj).a.J1(i);
        }
    }

    @Override // xz5
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        q40 q40Var = (q40) this.c;
        if (this.b == q40Var.b) {
            a50 a50Var = q40Var.e;
            Bitmap m = imageReceiver.m();
            int M = ((m == null || !imageReceiver.B()) && !imageReceiver.A()) ? 0 : cn.M(64.0f);
            r40 r40Var = a50Var.B1;
            ValueAnimator valueAnimator = a50Var.L2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                a50Var.L2 = null;
            }
            if (r40Var.getCustomPaddingRight() != M) {
                ValueAnimator ofInt = ValueAnimator.ofInt(r40Var.getCustomPaddingRight(), M);
                a50Var.L2 = ofInt;
                if (M == 0) {
                    ofInt.setStartDelay(200L);
                    a50Var.L2.setDuration(100L);
                } else {
                    ofInt.setDuration(200L);
                }
                a50Var.L2.setInterpolator(new DecelerateInterpolator());
                a50Var.L2.addUpdateListener(new f0(a50Var, (byte) 12));
                a50Var.L2.start();
            }
            if (a50Var.a2.getTag() != null) {
                a50Var.b2.setImageBitmap(m);
            }
        }
    }

    @Override // jn9
    public final void x(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 13:
                bv6 bv6Var = ((av6) obj).m0;
                if (yuc.w0 != i2) {
                    ((LaunchActivity) bv6Var.getParentActivity()).P0(i2);
                }
                bv6Var.finishFragment();
                break;
            case 18:
                wg8 wg8Var = ((hg8) obj).a;
                wg8Var.K1(wg8Var.c0[i2]);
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
                    profileActivity.getMessagesStorage().p2(c2, true);
                }
                TLMethod_contacts_updateContactNote tLMethod_contacts_updateContactNote = new TLMethod_contacts_updateContactNote();
                tLMethod_contacts_updateContactNote.id = profileActivity.getMessagesController().s1(profileActivity.h1);
                tLMethod_contacts_updateContactNote.note = new TLRPC.TL_textWithEntities();
                profileActivity.getConnectionsManager().sendRequest(tLMethod_contacts_updateContactNote, null);
                profileActivity.C4();
                profileActivity.d.s(i2);
                break;
            default:
                ndb ndbVar = (ndb) obj;
                ycd.Y0(i2, ndbVar.K0, ndbVar.getContext());
                break;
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

    @Override // xz5
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override // xz5
    public final void A(int i, Drawable drawable) {
    }

    private final void g(View view, float f, float f2) {
    }

    private final void h(View view, float f, float f2) {
    }
}
