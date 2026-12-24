// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.locks.ReentrantLock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.PushListenerController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.webrtc.SurfaceTextureHelper;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cm7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cm7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        mn8 mn8Var;
        int i;
        byte b = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                ((va) this.c).a(Integer.valueOf(this.b));
                return;
            case 1:
                ((go1) this.c).a(this.b);
                return;
            case 2:
                io0 io0Var = (io0) this.c;
                int i2 = this.b;
                su7 su7Var = (su7) io0Var.c;
                su7Var.b[i2].A = true;
                su7Var.r1(i2, true);
                if (i2 == 0) {
                    su7Var.q1();
                    return;
                }
                return;
            case 3:
                kv7.a(this.b, (TL_feed.FeedSettings) this.c);
                return;
            case 4:
                rv7 rv7Var = (rv7) this.c;
                rv7Var.H = this.b;
                za zaVar = rv7Var.a;
                if (zaVar != null) {
                    zaVar.g3.O(true);
                    return;
                }
                return;
            case 5:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.c;
                int i3 = this.b;
                notificationsSettingsActivity.W = true;
                notificationsSettingsActivity.c.g(i3);
                return;
            case 6:
                ((e08) this.c).a(Integer.valueOf(this.b));
                return;
            case 7:
                ((q38) this.c).B0(this.b);
                return;
            case 8:
                int i4 = this.b;
                tr5 tr5Var = (tr5) this.c;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", znc.h(i4).n);
                tr5Var.getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                return;
            case 9:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i5 = this.b;
                Drawable[] drawableArr = PhotoViewer.f9;
                int i6 = i5 + 1;
                if (i6 >= 6 || (mn8Var = photoViewer.f0) == null) {
                    return;
                }
                mn8Var.invalidate();
                bm.h3(new cm7((Object) photoViewer, i6, (byte) 9), 100L);
                return;
            case 10:
                bo8 bo8Var = (bo8) this.c;
                int i7 = this.b;
                ym8 ym8Var = bo8Var.a;
                TextView textView = ym8Var.e;
                wb wbVar = ym8Var.h;
                RadialProgressView radialProgressView = ym8Var.n;
                TextView textView2 = ym8Var.d;
                textView.setVisibility(8);
                ym8Var.f.setVisibility(8);
                LinearLayout linearLayout = ym8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new ao8(bo8Var, b));
                }
                if (wbVar.getAlpha() == 1.0f) {
                    wbVar.animate().cancel();
                    wbVar.animate().alpha(0.0f).setDuration(150L).setListener(new ao8(bo8Var, b2));
                }
                if (i7 == 2) {
                    textView2.setText(wi6.M0(2131742207, null));
                    return;
                }
                if (i7 == 5) {
                    textView2.setText(wi6.M0(2131742208, null));
                    return;
                }
                if (i7 != 150) {
                    if (i7 == 100) {
                        textView2.setText(wi6.M0(2131742205, null));
                        return;
                    } else if (i7 != 101) {
                        return;
                    }
                }
                textView2.setText(wi6.M0(2131742206, null));
                textView.setText(wi6.M0(2131742204, null));
                textView.setVisibility(0);
                textView.setOnClickListener(new v17(bo8Var, (byte) 22));
                return;
            case 11:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i8 = this.b;
                RectF rectF = ProfileActivity.g7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder.a.S = wi6.M0(2131746239, null);
                alertDialog$Builder.a.U = wi6.M0(2131746240, null);
                alertDialog$Builder.j(wi6.M0(2131751554, null), new qh((Object) profileActivity, i8, (byte) 17));
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 12:
                m29 m29Var = (m29) this.c;
                int i9 = this.b;
                m29Var.h.e.getNotificationCenter().n(m29Var.h.e, xw7.u1);
                ProfileActivity profileActivity2 = m29Var.h.e;
                if (i9 == 2) {
                    profileActivity2.getMessagesController().y4(0L, "PREMIUM_GRACE");
                    s11.u(m29Var.getContext(), m29Var.h.e.getMessagesController().n4.D2.f);
                } else {
                    profileActivity2.getMessagesController().y4(0L, i9 == 0 ? "VALIDATE_PHONE_NUMBER" : "VALIDATE_PASSWORD");
                }
                m29Var.h.e.getNotificationCenter().b(m29Var.h.e, xw7.u1);
                m29Var.h.e.m4(false, false);
                return;
            case 13:
                u59 u59Var = (u59) this.c;
                int i10 = this.b;
                u59Var.getClass();
                MediaController y = MediaController.y();
                fc7 fc7Var = y.v0;
                long A = fc7Var == null ? -1L : y.A(fc7Var);
                ReentrantLock reentrantLock = u59Var.a;
                reentrantLock.lock();
                try {
                    if (u59Var.h == i10 && A >= 0) {
                        u59Var.i = A / 1000.0d;
                    }
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case 14:
                q89 q89Var = (q89) this.c;
                int i11 = this.b;
                bm.x1(q89Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = q89Var.a;
                    if (b >= editTextBoldCursorArr.length) {
                        return;
                    }
                    if (b != 0 && ((i11 != 3 || b != 4) && ((i11 != 2 || (b != 4 && b != 1)) && (i11 != 1 || (b != 1 && b != 2 && b != 3))))) {
                        editTextBoldCursorArr[b].setText((CharSequence) null);
                    }
                    b++;
                }
                break;
            case 15:
                PushListenerController.lambda$processRemoteMessage$2(this.b, (TLRPC.TL_updates) this.c);
                return;
            case 16:
                bd9 bd9Var = (bd9) this.c;
                int i12 = this.b;
                bd9Var.U0 = false;
                if (bd9Var.V0) {
                    bd9Var.y(true);
                    return;
                }
                bd9Var.Z0 = i12;
                bd9Var.E();
                bd9Var.t();
                return;
            case 17:
                hg9 hg9Var = (hg9) this.c;
                int i13 = this.b;
                ud6 ud6Var = hg9Var.e;
                try {
                    if (ud6Var.getLayout().getLineForOffset(i13) == 0) {
                        ud6Var.getEditableText().insert(i13, "\n");
                        return;
                    }
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 18:
                vp9 vp9Var = (vp9) this.c;
                int i14 = this.b;
                yp9 yp9Var = vp9Var.f;
                if (!vp9Var.c || yp9Var.F == null || yp9Var.a == null) {
                    return;
                }
                vp9Var.d = true;
                vp9Var.a.m(false);
                try {
                    vp9Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                wp9 wp9Var = yp9Var.F;
                vl0 vl0Var = yp9Var.a;
                ht9 ht9Var = ((zs9) wp9Var).a;
                ht9Var.s3(false);
                ht9Var.p3.d0(new et9(ht9Var, vl0Var, i14), vp9Var);
                return;
            case 19:
                ty9 ty9Var = (ty9) this.c;
                int i15 = this.b;
                dz9 dz9Var = ty9Var.N;
                if (dz9Var == null || dz9Var.s == (i = ((i15 % 360) + 360) % 360)) {
                    return;
                }
                dz9Var.s = i;
                dz9Var.v();
                return;
            case 20:
                int i16 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i16 == 1) {
                        xw7.e().k(xw7.X4, 1, wi6.M0(2131743310, null));
                    } else if (i16 != 2) {
                        return;
                    } else {
                        xw7.f(k5Var.a).k(xw7.q5, 6);
                    }
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
            case 21:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.s0();
                dma dmaVar = sessionsActivity.a;
                if (dmaVar != null) {
                    dmaVar.f();
                    return;
                }
                return;
            case 22:
                swa swaVar = (swa) this.c;
                int i17 = this.b;
                if (swaVar.getUserConfig().o()) {
                    if (swaVar.O.f()) {
                        TL_account.inputSimBindDiagnosticEvent j = swaVar.j(i17 < 0 ? "foreground" : "resume");
                        if (i17 >= 0) {
                            j.background_seconds = Math.min(31536000, i17);
                            j.flags |= 4;
                        }
                        if (swaVar.currentAccount == znc.t0 && !swaVar.a) {
                            j.ui_event = "main_shown";
                        }
                        swaVar.O.a(j);
                    }
                    if (!swaVar.x || i17 < 0) {
                        return;
                    }
                    boolean r = swaVar.r();
                    boolean z = swaVar.a;
                    if (r) {
                        swaVar.d("resume", z || swaVar.p());
                        return;
                    } else if (z || swaVar.p()) {
                        swaVar.u(null);
                        return;
                    } else {
                        swaVar.y();
                        return;
                    }
                }
                return;
            case 23:
                m0b m0bVar = (m0b) this.c;
                int i18 = this.b;
                za zaVar2 = m0bVar.a;
                if (zaVar2 != null) {
                    zaVar2.k1(new qh((Object) m0bVar, i18, (byte) 18));
                    return;
                }
                return;
            case 24:
                ConnectionsManager.getInstance(((a9b) this.c).a).cancelRequest(this.b, true);
                return;
            case 25:
                gfb gfbVar = (gfb) this.c;
                xw7.f(this.b).k(xw7.y3, Boolean.FALSE);
                gfbVar.i();
                return;
            case 26:
                yhb yhbVar = (yhb) this.c;
                int i19 = this.b;
                ArrayList arrayList = yhbVar.g;
                yhbVar.u(arrayList);
                p01 p01Var = yhbVar.J;
                Collections.sort(arrayList, p01Var);
                ArrayList arrayList2 = yhbVar.h;
                yhbVar.u(arrayList2);
                Collections.sort(arrayList2, p01Var);
                xw7.f(i19).k(xw7.D5, new Object[0]);
                return;
            case 27:
                xnb xnbVar = (xnb) this.c;
                int i20 = this.b;
                int i21 = xnbVar.c;
                xnbVar.k();
                xnbVar.Y1 = false;
                hkb hkbVar = xnbVar.L1;
                File file = hkbVar.O0;
                if (file != null) {
                    file.delete();
                    hkbVar = xnbVar.L1;
                    hkbVar.O0 = null;
                }
                xnbVar.W(hkbVar, true);
                CharSequence[] charSequenceArr = {xnbVar.d1.getText()};
                ArrayList Z = pk7.u1(i21).o5() ? uz6.e0(i21).Z(charSequenceArr, true, true) : new ArrayList();
                ArrayList Z2 = pk7.u1(i21).o5() ? uz6.e0(i21).Z(new CharSequence[]{xnbVar.L1.C0}, true, true) : new ArrayList();
                hkb hkbVar2 = xnbVar.L1;
                hkbVar2.k = (TextUtils.equals(hkbVar2.C0, charSequenceArr[0]) && uz6.N(Z, Z2)) ? false : true;
                xnbVar.L1.C0 = new SpannableString(xnbVar.d1.getText());
                xnbVar.y();
                xnbVar.x();
                hkb hkbVar3 = xnbVar.L1;
                xnbVar.P1 = (hkbVar3 == null || !hkbVar3.K) ? 0 : 1;
                xnbVar.L1 = (hkb) xnbVar.I1.get(i20);
                xnbVar.N(0, 1);
                xnbVar.M(0, 1);
                xnbVar.e1.b.g3.O(false);
                xnbVar.d1.setText(xnbVar.L1.C0);
                return;
            case 28:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                return;
            default:
                ahc ahcVar = (ahc) this.c;
                int i22 = this.b;
                ahcVar.V0();
                ahcVar.X1 = i22;
                qgc.L0(ahcVar.W1);
                ahcVar.W0();
                return;
        }
    }

    public /* synthetic */ cm7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
