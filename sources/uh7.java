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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class uh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ uh7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        gi8 gi8Var;
        int i;
        byte b = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                ((va) this.c).a(Integer.valueOf(this.b));
                return;
            case 1:
                ((tn1) this.c).a(this.b);
                return;
            case 2:
                to0 to0Var = (to0) this.c;
                int i2 = this.b;
                rq7 rq7Var = (rq7) to0Var.c;
                rq7Var.b[i2].A = true;
                rq7Var.y1(i2, true);
                if (i2 == 0) {
                    rq7Var.x1();
                    return;
                }
                return;
            case 3:
                ir7.a(this.b, (ayb) this.c);
                return;
            case 4:
                pr7 pr7Var = (pr7) this.c;
                pr7Var.K = this.b;
                za zaVar = pr7Var.a;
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
                ((ew7) this.c).a(Integer.valueOf(this.b));
                return;
            case 7:
                ((qz7) this.c).A0(this.b);
                return;
            case 8:
                int i4 = this.b;
                fo5 fo5Var = (fo5) this.c;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", zhf.h(i4).n);
                fo5Var.getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                return;
            case 9:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i5 = this.b;
                Drawable[] drawableArr = PhotoViewer.m9;
                int i6 = i5 + 1;
                if (i6 >= 6 || (gi8Var = photoViewer.i0) == null) {
                    return;
                }
                gi8Var.invalidate();
                pm.i3(new uh7((Object) photoViewer, i6, (byte) 9), 100L);
                return;
            case 10:
                wi8 wi8Var = (wi8) this.c;
                int i7 = this.b;
                uh8 uh8Var = wi8Var.a;
                TextView textView = uh8Var.e;
                ti8 ti8Var = uh8Var.h;
                RadialProgressView radialProgressView = uh8Var.n;
                TextView textView2 = uh8Var.d;
                textView.setVisibility(8);
                uh8Var.f.setVisibility(8);
                LinearLayout linearLayout = uh8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new vi8(wi8Var, b));
                }
                if (ti8Var.getAlpha() == 1.0f) {
                    ti8Var.animate().cancel();
                    ti8Var.animate().alpha(0.0f).setDuration(150L).setListener(new vi8(wi8Var, b2));
                }
                if (i7 == 2) {
                    textView2.setText(rf6.M0(2131742142, null));
                    return;
                }
                if (i7 == 5) {
                    textView2.setText(rf6.M0(2131742143, null));
                    return;
                }
                if (i7 != 150) {
                    if (i7 == 100) {
                        textView2.setText(rf6.M0(2131742140, null));
                        return;
                    } else if (i7 != 101) {
                        return;
                    }
                }
                textView2.setText(rf6.M0(2131742141, null));
                textView.setText(rf6.M0(2131742139, null));
                textView.setVisibility(0);
                textView.setOnClickListener(new ln6(wi8Var, (byte) 24));
                return;
            case 11:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i8 = this.b;
                RectF rectF = ProfileActivity.o7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                alertDialog$Builder.a.V = rf6.M0(2131746178, null);
                alertDialog$Builder.a.X = rf6.M0(2131746179, null);
                alertDialog$Builder.j(rf6.M0(2131751521, null), new qi((Object) profileActivity, i8, (byte) 20));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 12:
                vw8 vw8Var = (vw8) this.c;
                int i9 = this.b;
                vw8Var.h.e.getNotificationCenter().n(vw8Var.h.e, ws7.u1);
                ProfileActivity profileActivity2 = vw8Var.h.e;
                if (i9 == 2) {
                    profileActivity2.getMessagesController().A4(0L, "PREMIUM_GRACE");
                    j4h.u(vw8Var.getContext(), (String) vw8Var.h.e.getMessagesController().r4.G2.g);
                } else {
                    profileActivity2.getMessagesController().A4(0L, i9 == 0 ? "VALIDATE_PHONE_NUMBER" : "VALIDATE_PASSWORD");
                }
                vw8Var.h.e.getNotificationCenter().b(vw8Var.h.e, ws7.u1);
                vw8Var.h.e.w4(false, false);
                return;
            case 13:
                xz8 xz8Var = (xz8) this.c;
                int i10 = this.b;
                xz8Var.getClass();
                MediaController x = MediaController.x();
                z77 z77Var = x.y0;
                long z = z77Var == null ? -1L : x.z(z77Var);
                ReentrantLock reentrantLock = xz8Var.a;
                reentrantLock.lock();
                try {
                    if (xz8Var.h == i10 && z >= 0) {
                        xz8Var.i = z / 1000.0d;
                    }
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case 14:
                n29 n29Var = (n29) this.c;
                int i11 = this.b;
                pm.x1(n29Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = n29Var.a;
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
                PushListenerController.lambda$processRemoteMessage$2(this.b, (l8d) this.c);
                return;
            case 16:
                z69 z69Var = (z69) this.c;
                int i12 = this.b;
                z69Var.X0 = false;
                if (z69Var.Y0) {
                    z69Var.y(true);
                    return;
                }
                z69Var.c1 = i12;
                z69Var.E();
                z69Var.t();
                return;
            case 17:
                y99 y99Var = (y99) this.c;
                int i13 = this.b;
                aa6 aa6Var = y99Var.e;
                try {
                    if (aa6Var.getLayout().getLineForOffset(i13) == 0) {
                        aa6Var.getEditableText().insert(i13, "\n");
                        return;
                    }
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 18:
                kj9 kj9Var = (kj9) this.c;
                int i14 = this.b;
                nj9 nj9Var = kj9Var.f;
                if (!kj9Var.c || nj9Var.I == null || nj9Var.a == null) {
                    return;
                }
                kj9Var.d = true;
                kj9Var.a.m(false);
                try {
                    kj9Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                lj9 lj9Var = nj9Var.I;
                hm0 hm0Var = nj9Var.a;
                om9 om9Var = ((gm9) lj9Var).a;
                om9Var.t3(false);
                om9Var.s3.f0(new lm9(om9Var, hm0Var, i14), kj9Var);
                return;
            case 19:
                zr9 zr9Var = (zr9) this.c;
                int i15 = this.b;
                is9 is9Var = zr9Var.X;
                if (is9Var == null || is9Var.v == (i = ((i15 % 360) + 360) % 360)) {
                    return;
                }
                is9Var.v = i;
                is9Var.C();
                return;
            case 20:
                int i16 = this.b;
                l5 l5Var = (l5) this.c;
                try {
                    if (i16 == 1) {
                        ws7.e().k(ws7.Y4, 1, rf6.M0(2131743246, null));
                    } else if (i16 != 2) {
                        return;
                    } else {
                        ws7.f(l5Var.a).k(ws7.r5, 6);
                    }
                    return;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
            case 21:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.y0();
                st stVar = sessionsActivity.a;
                if (stVar != null) {
                    stVar.f();
                    return;
                }
                return;
            case 22:
                hoa hoaVar = (hoa) this.c;
                int i17 = this.b;
                if (hoaVar.getUserConfig().o()) {
                    if (hoaVar.R.f()) {
                        g6c j = hoaVar.j(i17 < 0 ? "foreground" : "resume");
                        if (i17 >= 0) {
                            j.background_seconds = Math.min(31536000, i17);
                            j.flags |= 4;
                        }
                        if (hoaVar.currentAccount == zhf.w0 && !hoaVar.a) {
                            j.ui_event = "main_shown";
                        }
                        hoaVar.R.a(j);
                    }
                    if (!hoaVar.x || i17 < 0) {
                        return;
                    }
                    boolean r = hoaVar.r();
                    boolean z2 = hoaVar.a;
                    if (r) {
                        hoaVar.d("resume", z2 || hoaVar.p());
                        return;
                    } else if (z2 || hoaVar.p()) {
                        hoaVar.u(null);
                        return;
                    } else {
                        hoaVar.y();
                        return;
                    }
                }
                return;
            case 23:
                asa asaVar = (asa) this.c;
                int i18 = this.b;
                za zaVar2 = asaVar.a;
                if (zaVar2 != null) {
                    zaVar2.k1(new qi((Object) asaVar, i18, (byte) 21));
                    return;
                }
                return;
            case 24:
                ConnectionsManager.getInstance(((l0b) this.c).a).cancelRequest(this.b, true);
                return;
            case 25:
                e6b e6bVar = (e6b) this.c;
                ws7.f(this.b).k(ws7.y3, Boolean.FALSE);
                e6bVar.i();
                return;
            case 26:
                t8b t8bVar = (t8b) this.c;
                int i19 = this.b;
                ArrayList arrayList = t8bVar.g;
                t8bVar.u(arrayList);
                q01 q01Var = t8bVar.J;
                Collections.sort(arrayList, q01Var);
                ArrayList arrayList2 = t8bVar.h;
                t8bVar.u(arrayList2);
                Collections.sort(arrayList2, q01Var);
                ws7.f(i19).k(ws7.E5, new Object[0]);
                return;
            case 27:
                neb nebVar = (neb) this.c;
                int i20 = this.b;
                int i21 = nebVar.c;
                nebVar.k();
                nebVar.b2 = false;
                bbb bbbVar = nebVar.O1;
                File file = bbbVar.O0;
                if (file != null) {
                    file.delete();
                    bbbVar = nebVar.O1;
                    bbbVar.O0 = null;
                }
                nebVar.W(bbbVar, true);
                CharSequence[] charSequenceArr = {nebVar.g1.getText()};
                ArrayList Z = gg7.w1(i21).q5() ? cw6.e0(i21).Z(charSequenceArr, true, true) : new ArrayList();
                ArrayList Z2 = gg7.w1(i21).q5() ? cw6.e0(i21).Z(new CharSequence[]{nebVar.O1.C0}, true, true) : new ArrayList();
                bbb bbbVar2 = nebVar.O1;
                bbbVar2.k = (TextUtils.equals(bbbVar2.C0, charSequenceArr[0]) && cw6.N(Z, Z2)) ? false : true;
                nebVar.O1.C0 = new SpannableString(nebVar.g1.getText());
                nebVar.y();
                nebVar.x();
                bbb bbbVar3 = nebVar.O1;
                nebVar.S1 = (bbbVar3 == null || !bbbVar3.K) ? 0 : 1;
                nebVar.O1 = (bbb) nebVar.L1.get(i20);
                nebVar.N(0, 1);
                nebVar.M(0, 1);
                nebVar.h1.b.j3.O(false);
                nebVar.g1.setText(nebVar.O1.C0);
                return;
            case 28:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                return;
            default:
                ute uteVar = (ute) this.c;
                int i22 = this.b;
                za zaVar3 = uteVar.a;
                if (zaVar3 != null) {
                    zaVar3.k1(new qi((Object) uteVar, i22, (byte) 23));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ uh7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
