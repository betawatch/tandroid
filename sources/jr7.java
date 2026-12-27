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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.webrtc.SurfaceTextureHelper;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jr7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jr7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        us8 us8Var;
        int i;
        byte b = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                ((va) this.c).a(Integer.valueOf(this.b));
                return;
            case 1:
                ((wp1) this.c).a(this.b);
                return;
            case 2:
                wp0 wp0Var = (wp0) this.c;
                int i2 = this.b;
                k08 k08Var = (k08) wp0Var.c;
                k08Var.b[i2].A = true;
                k08Var.y1(i2, true);
                if (i2 == 0) {
                    k08Var.x1();
                    return;
                }
                return;
            case 3:
                b18.a(this.b, (b2c) this.c);
                return;
            case 4:
                i18 i18Var = (i18) this.c;
                i18Var.K = this.b;
                za zaVar = i18Var.a;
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
                ((x58) this.c).a(Integer.valueOf(this.b));
                return;
            case 7:
                ((b98) this.c).B0(this.b);
                return;
            case 8:
                int i4 = this.b;
                ww5 ww5Var = (ww5) this.c;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", aee.h(i4).n);
                ww5Var.getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                return;
            case 9:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i5 = this.b;
                Drawable[] drawableArr = PhotoViewer.i9;
                int i6 = i5 + 1;
                if (i6 >= 6 || (us8Var = photoViewer.i0) == null) {
                    return;
                }
                us8Var.invalidate();
                an.i3(new jr7((Object) photoViewer, i6, (byte) 9), 100L);
                return;
            case 10:
                jt8 jt8Var = (jt8) this.c;
                int i7 = this.b;
                hs8 hs8Var = jt8Var.a;
                TextView textView = hs8Var.e;
                wb wbVar = hs8Var.h;
                RadialProgressView radialProgressView = hs8Var.n;
                TextView textView2 = hs8Var.d;
                textView.setVisibility(8);
                hs8Var.f.setVisibility(8);
                LinearLayout linearLayout = hs8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new it8(jt8Var, b));
                }
                if (wbVar.getAlpha() == 1.0f) {
                    wbVar.animate().cancel();
                    wbVar.animate().alpha(0.0f).setDuration(150L).setListener(new it8(jt8Var, b2));
                }
                if (i7 == 2) {
                    textView2.setText(oo6.M0(2131742179, null));
                    return;
                }
                if (i7 == 5) {
                    textView2.setText(oo6.M0(2131742180, null));
                    return;
                }
                if (i7 != 150) {
                    if (i7 == 100) {
                        textView2.setText(oo6.M0(2131742177, null));
                        return;
                    } else if (i7 != 101) {
                        return;
                    }
                }
                textView2.setText(oo6.M0(2131742178, null));
                textView.setText(oo6.M0(2131742176, null));
                textView.setVisibility(0);
                textView.setOnClickListener(new nw6(jt8Var, (byte) 24));
                return;
            case 11:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i8 = this.b;
                RectF rectF = ProfileActivity.o7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                alertDialog$Builder.a.V = oo6.M0(2131746211, null);
                alertDialog$Builder.a.X = oo6.M0(2131746212, null);
                alertDialog$Builder.j(oo6.M0(2131751521, null), new qi((Object) profileActivity, i8, (byte) 20));
                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 12:
                b89 b89Var = (b89) this.c;
                int i9 = this.b;
                b89Var.h.e.getNotificationCenter().n(b89Var.h.e, q28.u1);
                ProfileActivity profileActivity2 = b89Var.h.e;
                if (i9 == 2) {
                    profileActivity2.getMessagesController().C4(0L, "PREMIUM_GRACE");
                    f31.u(b89Var.getContext(), b89Var.h.e.getMessagesController().r4.E2.f);
                } else {
                    profileActivity2.getMessagesController().C4(0L, i9 == 0 ? "VALIDATE_PHONE_NUMBER" : "VALIDATE_PASSWORD");
                }
                b89Var.h.e.getNotificationCenter().b(b89Var.h.e, q28.u1);
                b89Var.h.e.w4(false, false);
                return;
            case 13:
                hb9 hb9Var = (hb9) this.c;
                int i10 = this.b;
                hb9Var.getClass();
                MediaController x = MediaController.x();
                hh7 hh7Var = x.y0;
                long z = hh7Var == null ? -1L : x.z(hh7Var);
                ReentrantLock reentrantLock = hb9Var.a;
                reentrantLock.lock();
                try {
                    if (hb9Var.h == i10 && z >= 0) {
                        hb9Var.i = z / 1000.0d;
                    }
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case 14:
                de9 de9Var = (de9) this.c;
                int i11 = this.b;
                an.x1(de9Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = de9Var.a;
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
                pi9 pi9Var = (pi9) this.c;
                int i12 = this.b;
                pi9Var.X0 = false;
                if (pi9Var.Y0) {
                    pi9Var.y(true);
                    return;
                }
                pi9Var.c1 = i12;
                pi9Var.E();
                pi9Var.t();
                return;
            case 17:
                wl9 wl9Var = (wl9) this.c;
                int i13 = this.b;
                nj6 nj6Var = wl9Var.e;
                try {
                    if (nj6Var.getLayout().getLineForOffset(i13) == 0) {
                        nj6Var.getEditableText().insert(i13, "\n");
                        return;
                    }
                    return;
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
            case 18:
                jv9 jv9Var = (jv9) this.c;
                int i14 = this.b;
                mv9 mv9Var = jv9Var.f;
                if (!jv9Var.c || mv9Var.I == null || mv9Var.a == null) {
                    return;
                }
                jv9Var.d = true;
                jv9Var.a.m(false);
                try {
                    jv9Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                kv9 kv9Var = mv9Var.I;
                jn0 jn0Var = mv9Var.a;
                uy9 uy9Var = ((my9) kv9Var).a;
                uy9Var.t3(false);
                uy9Var.s3.H0(new ry9(uy9Var, jn0Var, i14), jv9Var);
                return;
            case 19:
                n4a n4aVar = (n4a) this.c;
                int i15 = this.b;
                w4a w4aVar = n4aVar.X;
                if (w4aVar == null || w4aVar.v == (i = ((i15 % 360) + 360) % 360)) {
                    return;
                }
                w4aVar.v = i;
                w4aVar.C();
                return;
            case 20:
                int i16 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i16 == 1) {
                        q28.e().k(q28.Y4, 1, oo6.M0(2131743282, null));
                    } else if (i16 != 2) {
                        return;
                    } else {
                        q28.f(k5Var.a).k(q28.r5, 6);
                    }
                    return;
                } catch (Exception e2) {
                    lk4.g(e2, true);
                    return;
                }
            case 21:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.z0();
                msa msaVar = sessionsActivity.a;
                if (msaVar != null) {
                    msaVar.f();
                    return;
                }
                return;
            case 22:
                d3b d3bVar = (d3b) this.c;
                int i17 = this.b;
                if (d3bVar.getUserConfig().o()) {
                    if (d3bVar.R.f()) {
                        TL_account.inputSimBindDiagnosticEvent j = d3bVar.j(i17 < 0 ? "foreground" : "resume");
                        if (i17 >= 0) {
                            j.background_seconds = Math.min(31536000, i17);
                            j.flags |= 4;
                        }
                        if (d3bVar.currentAccount == aee.w0 && !d3bVar.a) {
                            j.ui_event = "main_shown";
                        }
                        d3bVar.R.a(j);
                    }
                    if (!d3bVar.x || i17 < 0) {
                        return;
                    }
                    boolean r = d3bVar.r();
                    boolean z2 = d3bVar.a;
                    if (r) {
                        d3bVar.d("resume", z2 || d3bVar.p());
                        return;
                    } else if (z2 || d3bVar.p()) {
                        d3bVar.u(null);
                        return;
                    } else {
                        d3bVar.y();
                        return;
                    }
                }
                return;
            case 23:
                a7b a7bVar = (a7b) this.c;
                int i18 = this.b;
                za zaVar2 = a7bVar.a;
                if (zaVar2 != null) {
                    zaVar2.k1(new qi((Object) a7bVar, i18, (byte) 21));
                    return;
                }
                return;
            case 24:
                ConnectionsManager.getInstance(((tfb) this.c).a).cancelRequest(this.b, true);
                return;
            case 25:
                vlb vlbVar = (vlb) this.c;
                q28.f(this.b).k(q28.y3, Boolean.FALSE);
                vlbVar.i();
                return;
            case 26:
                nob nobVar = (nob) this.c;
                int i19 = this.b;
                ArrayList arrayList = nobVar.g;
                nobVar.u(arrayList);
                b21 b21Var = nobVar.J;
                Collections.sort(arrayList, b21Var);
                ArrayList arrayList2 = nobVar.h;
                nobVar.u(arrayList2);
                Collections.sort(arrayList2, b21Var);
                q28.f(i19).k(q28.E5, new Object[0]);
                return;
            case 27:
                nub nubVar = (nub) this.c;
                int i20 = this.b;
                int i21 = nubVar.c;
                nubVar.k();
                nubVar.b2 = false;
                vqb vqbVar = nubVar.O1;
                File file = vqbVar.O0;
                if (file != null) {
                    file.delete();
                    vqbVar = nubVar.O1;
                    vqbVar.O0 = null;
                }
                nubVar.W(vqbVar, true);
                CharSequence[] charSequenceArr = {nubVar.g1.getText()};
                ArrayList Z = wp7.w1(i21).s5() ? c57.e0(i21).Z(charSequenceArr, true, true) : new ArrayList();
                ArrayList Z2 = wp7.w1(i21).s5() ? c57.e0(i21).Z(new CharSequence[]{nubVar.O1.C0}, true, true) : new ArrayList();
                vqb vqbVar2 = nubVar.O1;
                vqbVar2.k = (TextUtils.equals(vqbVar2.C0, charSequenceArr[0]) && c57.N(Z, Z2)) ? false : true;
                nubVar.O1.C0 = new SpannableString(nubVar.g1.getText());
                nubVar.y();
                nubVar.x();
                vqb vqbVar3 = nubVar.O1;
                nubVar.S1 = (vqbVar3 == null || !vqbVar3.K) ? 0 : 1;
                nubVar.O1 = (vqb) nubVar.L1.get(i20);
                nubVar.N(0, 1);
                nubVar.M(0, 1);
                nubVar.h1.b.j3.O(false);
                nubVar.g1.setText(nubVar.O1.C0);
                return;
            case 28:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                return;
            default:
                z6e z6eVar = (z6e) this.c;
                int i22 = this.b;
                z6eVar.V0();
                z6eVar.a2 = i22;
                o6e.L0(z6eVar.Z1);
                z6eVar.W0();
                return;
        }
    }

    public /* synthetic */ jr7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
