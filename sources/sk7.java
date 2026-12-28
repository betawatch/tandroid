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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.webrtc.SurfaceTextureHelper;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sk7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ sk7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        jl8 jl8Var;
        int i;
        byte b = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                ((ta) this.c).a(Integer.valueOf(this.b));
                return;
            case 1:
                ((mo1) this.c).a(this.b);
                return;
            case 2:
                ap0 ap0Var = (ap0) this.c;
                int i2 = this.b;
                st7 st7Var = (st7) ap0Var.c;
                st7Var.b[i2].A = true;
                st7Var.y1(i2, true);
                if (i2 == 0) {
                    st7Var.x1();
                    return;
                }
                return;
            case 3:
                ju7.a(this.b, (m0c) this.c);
                return;
            case 4:
                qu7 qu7Var = (qu7) this.c;
                qu7Var.K = this.b;
                xa xaVar = qu7Var.a;
                if (xaVar != null) {
                    xaVar.j3.O(true);
                    return;
                }
                return;
            case 5:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.c;
                int i3 = this.b;
                notificationsSettingsActivity.Z = true;
                notificationsSettingsActivity.c.g(i3);
                return;
            case 6:
                ((fz7) this.c).a(Integer.valueOf(this.b));
                return;
            case 7:
                ((i28) this.c).B0(this.b);
                return;
            case 8:
                int i4 = this.b;
                jr5 jr5Var = (jr5) this.c;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", b6f.h(i4).n);
                jr5Var.getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                return;
            case 9:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i5 = this.b;
                Drawable[] drawableArr = PhotoViewer.i9;
                int i6 = i5 + 1;
                if (i6 >= 6 || (jl8Var = photoViewer.i0) == null) {
                    return;
                }
                jl8Var.invalidate();
                nm.i3(new sk7((Object) photoViewer, i6, (byte) 9), 100L);
                return;
            case 10:
                yl8 yl8Var = (yl8) this.c;
                int i7 = this.b;
                xk8 xk8Var = yl8Var.a;
                TextView textView = xk8Var.e;
                ub ubVar = xk8Var.h;
                RadialProgressView radialProgressView = xk8Var.n;
                TextView textView2 = xk8Var.d;
                textView.setVisibility(8);
                xk8Var.f.setVisibility(8);
                LinearLayout linearLayout = xk8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new xl8(yl8Var, b));
                }
                if (ubVar.getAlpha() == 1.0f) {
                    ubVar.animate().cancel();
                    ubVar.animate().alpha(0.0f).setDuration(150L).setListener(new xl8(yl8Var, b2));
                }
                if (i7 == 2) {
                    textView2.setText(ki6.M0(2131742179, null));
                    return;
                }
                if (i7 == 5) {
                    textView2.setText(ki6.M0(2131742180, null));
                    return;
                }
                if (i7 != 150) {
                    if (i7 == 100) {
                        textView2.setText(ki6.M0(2131742177, null));
                        return;
                    } else if (i7 != 101) {
                        return;
                    }
                }
                textView2.setText(ki6.M0(2131742178, null));
                textView.setText(ki6.M0(2131742176, null));
                textView.setVisibility(0);
                textView.setOnClickListener(new hq6(yl8Var, (byte) 24));
                return;
            case 11:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i8 = this.b;
                RectF rectF = ProfileActivity.o7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                alertDialog$Builder.a.V = ki6.M0(2131746211, null);
                alertDialog$Builder.a.X = ki6.M0(2131746212, null);
                alertDialog$Builder.j(ki6.M0(2131751521, null), new oi((Object) profileActivity, i8, (byte) 20));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 12:
                h09 h09Var = (h09) this.c;
                int i9 = this.b;
                h09Var.h.e.getNotificationCenter().n(h09Var.h.e, yv7.u1);
                ProfileActivity profileActivity2 = h09Var.h.e;
                if (i9 == 2) {
                    profileActivity2.getMessagesController().C4(0L, "PREMIUM_GRACE");
                    e21.u(h09Var.getContext(), (String) h09Var.h.e.getMessagesController().r4.E2.g);
                } else {
                    profileActivity2.getMessagesController().C4(0L, i9 == 0 ? "VALIDATE_PHONE_NUMBER" : "VALIDATE_PASSWORD");
                }
                h09Var.h.e.getNotificationCenter().b(h09Var.h.e, yv7.u1);
                h09Var.h.e.w4(false, false);
                return;
            case 13:
                l39 l39Var = (l39) this.c;
                int i10 = this.b;
                l39Var.getClass();
                MediaController x = MediaController.x();
                xa7 xa7Var = x.y0;
                long z = xa7Var == null ? -1L : x.z(xa7Var);
                ReentrantLock reentrantLock = l39Var.a;
                reentrantLock.lock();
                try {
                    if (l39Var.h == i10 && z >= 0) {
                        l39Var.i = z / 1000.0d;
                    }
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case 14:
                d69 d69Var = (d69) this.c;
                int i11 = this.b;
                nm.x1(d69Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = d69Var.a;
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
                PushListenerController.lambda$processRemoteMessage$2(this.b, (jzc) this.c);
                return;
            case 16:
                oa9 oa9Var = (oa9) this.c;
                int i12 = this.b;
                oa9Var.X0 = false;
                if (oa9Var.Y0) {
                    oa9Var.y(true);
                    return;
                }
                oa9Var.c1 = i12;
                oa9Var.E();
                oa9Var.t();
                return;
            case 17:
                rd9 rd9Var = (rd9) this.c;
                int i13 = this.b;
                kd6 kd6Var = rd9Var.e;
                try {
                    if (kd6Var.getLayout().getLineForOffset(i13) == 0) {
                        kd6Var.getEditableText().insert(i13, "\n");
                        return;
                    }
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 18:
                dn9 dn9Var = (dn9) this.c;
                int i14 = this.b;
                gn9 gn9Var = dn9Var.f;
                if (!dn9Var.c || gn9Var.I == null || gn9Var.a == null) {
                    return;
                }
                dn9Var.d = true;
                dn9Var.a.m(false);
                try {
                    dn9Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                en9 en9Var = gn9Var.I;
                nm0 nm0Var = gn9Var.a;
                mq9 mq9Var = ((eq9) en9Var).a;
                mq9Var.t3(false);
                mq9Var.s3.i0(new jq9(mq9Var, nm0Var, i14), dn9Var);
                return;
            case 19:
                ew9 ew9Var = (ew9) this.c;
                int i15 = this.b;
                nw9 nw9Var = ew9Var.X;
                if (nw9Var == null || nw9Var.v == (i = ((i15 % 360) + 360) % 360)) {
                    return;
                }
                nw9Var.v = i;
                nw9Var.C();
                return;
            case 20:
                int i16 = this.b;
                j5 j5Var = (j5) this.c;
                try {
                    if (i16 == 1) {
                        yv7.e().k(yv7.Y4, 1, ki6.M0(2131743282, null));
                    } else if (i16 != 2) {
                        return;
                    } else {
                        yv7.f(j5Var.a).k(yv7.r5, 6);
                    }
                    return;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
            case 21:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.z0();
                m82 m82Var = sessionsActivity.a;
                if (m82Var != null) {
                    m82Var.f();
                    return;
                }
                return;
            case 22:
                eta etaVar = (eta) this.c;
                int i17 = this.b;
                if (etaVar.getUserConfig().o()) {
                    if (etaVar.R.f()) {
                        n7c j = etaVar.j(i17 < 0 ? "foreground" : "resume");
                        if (i17 >= 0) {
                            j.background_seconds = Math.min(31536000, i17);
                            j.flags |= 4;
                        }
                        if (etaVar.currentAccount == b6f.w0 && !etaVar.a) {
                            j.ui_event = "main_shown";
                        }
                        etaVar.R.a(j);
                    }
                    if (!etaVar.x || i17 < 0) {
                        return;
                    }
                    boolean r = etaVar.r();
                    boolean z2 = etaVar.a;
                    if (r) {
                        etaVar.d("resume", z2 || etaVar.p());
                        return;
                    } else if (z2 || etaVar.p()) {
                        etaVar.u(null);
                        return;
                    } else {
                        etaVar.y();
                        return;
                    }
                }
                return;
            case 23:
                xwa xwaVar = (xwa) this.c;
                int i18 = this.b;
                xa xaVar2 = xwaVar.a;
                if (xaVar2 != null) {
                    xaVar2.k1(new oi((Object) xwaVar, i18, (byte) 21));
                    return;
                }
                return;
            case 24:
                ConnectionsManager.getInstance(((o5b) this.c).a).cancelRequest(this.b, true);
                return;
            case 25:
                mbb mbbVar = (mbb) this.c;
                yv7.f(this.b).k(yv7.y3, Boolean.FALSE);
                mbbVar.i();
                return;
            case 26:
                deb debVar = (deb) this.c;
                int i19 = this.b;
                ArrayList arrayList = debVar.g;
                debVar.u(arrayList);
                a11 a11Var = debVar.J;
                Collections.sort(arrayList, a11Var);
                ArrayList arrayList2 = debVar.h;
                debVar.u(arrayList2);
                Collections.sort(arrayList2, a11Var);
                yv7.f(i19).k(yv7.E5, new Object[0]);
                return;
            case 27:
                xjb xjbVar = (xjb) this.c;
                int i20 = this.b;
                int i21 = xjbVar.c;
                xjbVar.k();
                xjbVar.b2 = false;
                kgb kgbVar = xjbVar.O1;
                File file = kgbVar.O0;
                if (file != null) {
                    file.delete();
                    kgbVar = xjbVar.O1;
                    kgbVar.O0 = null;
                }
                xjbVar.W(kgbVar, true);
                CharSequence[] charSequenceArr = {xjbVar.g1.getText()};
                ArrayList Z = gj7.w1(i21).s5() ? sy6.e0(i21).Z(charSequenceArr, true, true) : new ArrayList();
                ArrayList Z2 = gj7.w1(i21).s5() ? sy6.e0(i21).Z(new CharSequence[]{xjbVar.O1.C0}, true, true) : new ArrayList();
                kgb kgbVar2 = xjbVar.O1;
                kgbVar2.k = (TextUtils.equals(kgbVar2.C0, charSequenceArr[0]) && sy6.N(Z, Z2)) ? false : true;
                xjbVar.O1.C0 = new SpannableString(xjbVar.g1.getText());
                xjbVar.y();
                xjbVar.x();
                kgb kgbVar3 = xjbVar.O1;
                xjbVar.S1 = (kgbVar3 == null || !kgbVar3.K) ? 0 : 1;
                xjbVar.O1 = (kgb) xjbVar.L1.get(i20);
                xjbVar.N(0, 1);
                xjbVar.M(0, 1);
                xjbVar.h1.b.j3.O(false);
                xjbVar.g1.setText(xjbVar.O1.C0);
                return;
            case 28:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                return;
            default:
                ize izeVar = (ize) this.c;
                int i22 = this.b;
                izeVar.V0();
                izeVar.a2 = i22;
                yye.L0(izeVar.Z1);
                izeVar.W0();
                return;
        }
    }

    public /* synthetic */ sk7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
