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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ds7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ds7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        yt8 yt8Var;
        int i;
        byte b = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                ((va) this.c).a(Integer.valueOf(this.b));
                return;
            case 1:
                ((dq1) this.c).a(this.b);
                return;
            case 2:
                aq0 aq0Var = (aq0) this.c;
                int i2 = this.b;
                c18 c18Var = (c18) aq0Var.c;
                c18Var.b[i2].A = true;
                c18Var.y1(i2, true);
                if (i2 == 0) {
                    c18Var.x1();
                    return;
                }
                return;
            case 3:
                u18.a(this.b, (TL_feed.FeedSettings) this.c);
                return;
            case 4:
                b28 b28Var = (b28) this.c;
                b28Var.K = this.b;
                za zaVar = b28Var.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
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
                ((q68) this.c).a(Integer.valueOf(this.b));
                return;
            case 7:
                ((ea8) this.c).B0(this.b);
                return;
            case 8:
                int i4 = this.b;
                hx5 hx5Var = (hx5) this.c;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", hwc.h(i4).n);
                hx5Var.getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                return;
            case 9:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i5 = this.b;
                Drawable[] drawableArr = PhotoViewer.i9;
                int i6 = i5 + 1;
                if (i6 >= 6 || (yt8Var = photoViewer.i0) == null) {
                    return;
                }
                yt8Var.invalidate();
                cn.h3(new ds7((Object) photoViewer, i6, (byte) 9), 100L);
                return;
            case 10:
                nu8 nu8Var = (nu8) this.c;
                int i7 = this.b;
                lt8 lt8Var = nu8Var.a;
                TextView textView = lt8Var.e;
                wb wbVar = lt8Var.h;
                RadialProgressView radialProgressView = lt8Var.n;
                TextView textView2 = lt8Var.d;
                textView.setVisibility(8);
                lt8Var.f.setVisibility(8);
                LinearLayout linearLayout = lt8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new mu8(nu8Var, b));
                }
                if (wbVar.getAlpha() == 1.0f) {
                    wbVar.animate().cancel();
                    wbVar.animate().alpha(0.0f).setDuration(150L).setListener(new mu8(nu8Var, b2));
                }
                if (i7 == 2) {
                    textView2.setText(xo6.M0(2131742176, null));
                    return;
                }
                if (i7 == 5) {
                    textView2.setText(xo6.M0(2131742177, null));
                    return;
                }
                if (i7 != 150) {
                    if (i7 == 100) {
                        textView2.setText(xo6.M0(2131742174, null));
                        return;
                    } else if (i7 != 101) {
                        return;
                    }
                }
                textView2.setText(xo6.M0(2131742175, null));
                textView.setText(xo6.M0(2131742173, null));
                textView.setVisibility(0);
                textView.setOnClickListener(new jx6(nu8Var, (byte) 23));
                return;
            case 11:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i8 = this.b;
                RectF rectF = ProfileActivity.o7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                alertDialog$Builder.a.V = xo6.M0(2131746208, null);
                alertDialog$Builder.a.X = xo6.M0(2131746209, null);
                alertDialog$Builder.j(xo6.M0(2131751521, null), new ri((Object) profileActivity, i8, (byte) 20));
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 12:
                d99 d99Var = (d99) this.c;
                int i9 = this.b;
                d99Var.h.e.getNotificationCenter().n(d99Var.h.e, j38.u1);
                ProfileActivity profileActivity2 = d99Var.h.e;
                if (i9 == 2) {
                    profileActivity2.getMessagesController().A4(0L, "PREMIUM_GRACE");
                    m31.u(d99Var.getContext(), d99Var.h.e.getMessagesController().r4.D2.f);
                } else {
                    profileActivity2.getMessagesController().A4(0L, i9 == 0 ? "VALIDATE_PHONE_NUMBER" : "VALIDATE_PASSWORD");
                }
                d99Var.h.e.getNotificationCenter().b(d99Var.h.e, j38.u1);
                d99Var.h.e.w4(false, false);
                return;
            case 13:
                kc9 kc9Var = (kc9) this.c;
                int i10 = this.b;
                kc9Var.getClass();
                MediaController x = MediaController.x();
                fi7 fi7Var = x.y0;
                long z = fi7Var == null ? -1L : x.z(fi7Var);
                ReentrantLock reentrantLock = kc9Var.a;
                reentrantLock.lock();
                try {
                    if (kc9Var.h == i10 && z >= 0) {
                        kc9Var.i = z / 1000.0d;
                    }
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case 14:
                gf9 gf9Var = (gf9) this.c;
                int i11 = this.b;
                cn.x1(gf9Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = gf9Var.a;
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
                uj9 uj9Var = (uj9) this.c;
                int i12 = this.b;
                uj9Var.X0 = false;
                if (uj9Var.Y0) {
                    uj9Var.y(true);
                    return;
                }
                uj9Var.c1 = i12;
                uj9Var.E();
                uj9Var.t();
                return;
            case 17:
                bn9 bn9Var = (bn9) this.c;
                int i13 = this.b;
                vj6 vj6Var = bn9Var.e;
                try {
                    if (vj6Var.getLayout().getLineForOffset(i13) == 0) {
                        vj6Var.getEditableText().insert(i13, "\n");
                        return;
                    }
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 18:
                pw9 pw9Var = (pw9) this.c;
                int i14 = this.b;
                sw9 sw9Var = pw9Var.f;
                if (!pw9Var.c || sw9Var.I == null || sw9Var.a == null) {
                    return;
                }
                pw9Var.d = true;
                pw9Var.a.m(false);
                try {
                    pw9Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                qw9 qw9Var = sw9Var.I;
                nn0 nn0Var = sw9Var.a;
                b0a b0aVar = ((tz9) qw9Var).a;
                b0aVar.s3(false);
                b0aVar.s3.Z(new yz9(b0aVar, nn0Var, i14), pw9Var);
                return;
            case 19:
                v5a v5aVar = (v5a) this.c;
                int i15 = this.b;
                e6a e6aVar = v5aVar.X;
                if (e6aVar == null || e6aVar.s == (i = ((i15 % 360) + 360) % 360)) {
                    return;
                }
                e6aVar.s = i;
                e6aVar.C();
                return;
            case 20:
                int i16 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i16 == 1) {
                        j38.e().k(j38.Y4, 1, xo6.M0(2131743279, null));
                    } else if (i16 != 2) {
                        return;
                    } else {
                        j38.f(k5Var.a).k(j38.r5, 6);
                    }
                    return;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
            case 21:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.z0();
                uta utaVar = sessionsActivity.a;
                if (utaVar != null) {
                    utaVar.f();
                    return;
                }
                return;
            case 22:
                k4b k4bVar = (k4b) this.c;
                int i17 = this.b;
                if (k4bVar.getUserConfig().o()) {
                    if (k4bVar.R.f()) {
                        TL_account.inputSimBindDiagnosticEvent j = k4bVar.j(i17 < 0 ? "foreground" : "resume");
                        if (i17 >= 0) {
                            j.background_seconds = Math.min(31536000, i17);
                            j.flags |= 4;
                        }
                        if (k4bVar.currentAccount == hwc.w0 && !k4bVar.a) {
                            j.ui_event = "main_shown";
                        }
                        k4bVar.R.a(j);
                    }
                    if (!k4bVar.x || i17 < 0) {
                        return;
                    }
                    boolean r = k4bVar.r();
                    boolean z2 = k4bVar.a;
                    if (r) {
                        k4bVar.d("resume", z2 || k4bVar.p());
                        return;
                    } else if (z2 || k4bVar.p()) {
                        k4bVar.u(null);
                        return;
                    } else {
                        k4bVar.y();
                        return;
                    }
                }
                return;
            case 23:
                g8b g8bVar = (g8b) this.c;
                int i18 = this.b;
                za zaVar2 = g8bVar.a;
                if (zaVar2 != null) {
                    zaVar2.k1(new ri((Object) g8bVar, i18, (byte) 21));
                    return;
                }
                return;
            case 24:
                ConnectionsManager.getInstance(((ygb) this.c).a).cancelRequest(this.b, true);
                return;
            case 25:
                bnb bnbVar = (bnb) this.c;
                j38.f(this.b).k(j38.y3, Boolean.FALSE);
                bnbVar.i();
                return;
            case 26:
                upb upbVar = (upb) this.c;
                int i19 = this.b;
                ArrayList arrayList = upbVar.g;
                upbVar.u(arrayList);
                i21 i21Var = upbVar.J;
                Collections.sort(arrayList, i21Var);
                ArrayList arrayList2 = upbVar.h;
                upbVar.u(arrayList2);
                Collections.sort(arrayList2, i21Var);
                j38.f(i19).k(j38.E5, new Object[0]);
                return;
            case 27:
                svb svbVar = (svb) this.c;
                int i20 = this.b;
                int i21 = svbVar.c;
                svbVar.k();
                svbVar.b2 = false;
                bsb bsbVar = svbVar.O1;
                File file = bsbVar.O0;
                if (file != null) {
                    file.delete();
                    bsbVar = svbVar.O1;
                    bsbVar.O0 = null;
                }
                svbVar.W(bsbVar, true);
                CharSequence[] charSequenceArr = {svbVar.g1.getText()};
                ArrayList Z = pq7.v1(i21).q5() ? x57.e0(i21).Z(charSequenceArr, true, true) : new ArrayList();
                ArrayList Z2 = pq7.v1(i21).q5() ? x57.e0(i21).Z(new CharSequence[]{svbVar.O1.C0}, true, true) : new ArrayList();
                bsb bsbVar2 = svbVar.O1;
                bsbVar2.k = (TextUtils.equals(bsbVar2.C0, charSequenceArr[0]) && x57.N(Z, Z2)) ? false : true;
                svbVar.O1.C0 = new SpannableString(svbVar.g1.getText());
                svbVar.y();
                svbVar.x();
                bsb bsbVar3 = svbVar.O1;
                svbVar.S1 = (bsbVar3 == null || !bsbVar3.K) ? 0 : 1;
                svbVar.O1 = (bsb) svbVar.L1.get(i20);
                svbVar.N(0, 1);
                svbVar.M(0, 1);
                svbVar.h1.b.j3.O(false);
                svbVar.g1.setText(svbVar.O1.C0);
                return;
            case 28:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                return;
            default:
                gpc gpcVar = (gpc) this.c;
                int i22 = this.b;
                gpcVar.V0();
                gpcVar.a2 = i22;
                voc.L0(gpcVar.Z1);
                gpcVar.W0();
                return;
        }
    }

    public /* synthetic */ ds7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
