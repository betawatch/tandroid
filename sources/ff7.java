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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ff7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ff7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        mf8 mf8Var;
        int i;
        byte b = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                ((va) this.c).a(Integer.valueOf(this.b));
                return;
            case 1:
                ((mn1) this.c).a(this.b);
                return;
            case 2:
                qo0 qo0Var = (qo0) this.c;
                int i2 = this.b;
                eo7 eo7Var = (eo7) qo0Var.c;
                eo7Var.b[i2].A = true;
                eo7Var.y1(i2, true);
                if (i2 == 0) {
                    eo7Var.x1();
                    return;
                }
                return;
            case 3:
                vo7.a(this.b, (svb) this.c);
                return;
            case 4:
                cp7 cp7Var = (cp7) this.c;
                cp7Var.K = this.b;
                za zaVar = cp7Var.a;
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
                ((pt7) this.c).a(Integer.valueOf(this.b));
                return;
            case 7:
                ((ax7) this.c).B0(this.b);
                return;
            case 8:
                int i4 = this.b;
                hm5 hm5Var = (hm5) this.c;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", yhf.h(i4).n);
                hm5Var.getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                return;
            case 9:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i5 = this.b;
                Drawable[] drawableArr = PhotoViewer.m9;
                int i6 = i5 + 1;
                if (i6 >= 6 || (mf8Var = photoViewer.i0) == null) {
                    return;
                }
                mf8Var.invalidate();
                pm.i3(new ff7((Object) photoViewer, i6, (byte) 9), 100L);
                return;
            case 10:
                cg8 cg8Var = (cg8) this.c;
                int i7 = this.b;
                af8 af8Var = cg8Var.a;
                TextView textView = af8Var.e;
                zf8 zf8Var = af8Var.h;
                RadialProgressView radialProgressView = af8Var.n;
                TextView textView2 = af8Var.d;
                textView.setVisibility(8);
                af8Var.f.setVisibility(8);
                LinearLayout linearLayout = af8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new bg8(cg8Var, b));
                }
                if (zf8Var.getAlpha() == 1.0f) {
                    zf8Var.animate().cancel();
                    zf8Var.animate().alpha(0.0f).setDuration(150L).setListener(new bg8(cg8Var, b2));
                }
                if (i7 == 2) {
                    textView2.setText(md6.M0(2131742080, null));
                    return;
                }
                if (i7 == 5) {
                    textView2.setText(md6.M0(2131742081, null));
                    return;
                }
                if (i7 != 150) {
                    if (i7 == 100) {
                        textView2.setText(md6.M0(2131742078, null));
                        return;
                    } else if (i7 != 101) {
                        return;
                    }
                }
                textView2.setText(md6.M0(2131742079, null));
                textView.setText(md6.M0(2131742077, null));
                textView.setVisibility(0);
                textView.setOnClickListener(new gl6(cg8Var, (byte) 24));
                return;
            case 11:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i8 = this.b;
                RectF rectF = ProfileActivity.o7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                alertDialog$Builder.a.V = md6.M0(2131746178, null);
                alertDialog$Builder.a.X = md6.M0(2131746179, null);
                alertDialog$Builder.j(md6.M0(2131751521, null), new ri((Object) profileActivity, i8, (byte) 20));
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 12:
                pt8 pt8Var = (pt8) this.c;
                int i9 = this.b;
                pt8Var.h.e.getNotificationCenter().n(pt8Var.h.e, jq7.u1);
                ProfileActivity profileActivity2 = pt8Var.h.e;
                if (i9 == 2) {
                    profileActivity2.getMessagesController().A4(0L, "PREMIUM_GRACE");
                    i4h.u(pt8Var.getContext(), (String) pt8Var.h.e.getMessagesController().r4.G2.g);
                } else {
                    profileActivity2.getMessagesController().A4(0L, i9 == 0 ? "VALIDATE_PHONE_NUMBER" : "VALIDATE_PASSWORD");
                }
                pt8Var.h.e.getNotificationCenter().b(pt8Var.h.e, jq7.u1);
                pt8Var.h.e.w4(false, false);
                return;
            case 13:
                pw8 pw8Var = (pw8) this.c;
                int i10 = this.b;
                pw8Var.getClass();
                MediaController x = MediaController.x();
                n57 n57Var = x.y0;
                long z = n57Var == null ? -1L : x.z(n57Var);
                ReentrantLock reentrantLock = pw8Var.a;
                reentrantLock.lock();
                try {
                    if (pw8Var.h == i10 && z >= 0) {
                        pw8Var.i = z / 1000.0d;
                    }
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case 14:
                ez8 ez8Var = (ez8) this.c;
                int i11 = this.b;
                pm.x1(ez8Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = ez8Var.a;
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
                PushListenerController.lambda$processRemoteMessage$2(this.b, (p8d) this.c);
                return;
            case 16:
                m39 m39Var = (m39) this.c;
                int i12 = this.b;
                m39Var.X0 = false;
                if (m39Var.Y0) {
                    m39Var.y(true);
                    return;
                }
                m39Var.c1 = i12;
                m39Var.E();
                m39Var.t();
                return;
            case 17:
                i69 i69Var = (i69) this.c;
                int i13 = this.b;
                x76 x76Var = i69Var.e;
                try {
                    if (x76Var.getLayout().getLineForOffset(i13) == 0) {
                        x76Var.getEditableText().insert(i13, "\n");
                        return;
                    }
                    return;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            case 18:
                of9 of9Var = (of9) this.c;
                int i14 = this.b;
                qf9 qf9Var = of9Var.f;
                if (!of9Var.c || qf9Var.I == null || qf9Var.a == null) {
                    return;
                }
                of9Var.d = true;
                of9Var.a.m(false);
                try {
                    of9Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                hi9 hi9Var = qf9Var.I;
                em0 em0Var = qf9Var.a;
                ni9 ni9Var = hi9Var.a;
                ni9Var.t3(false);
                ni9Var.s3.f(new yq(ni9Var, i14, em0Var, false, (byte) 15), of9Var);
                return;
            case 19:
                rn9 rn9Var = (rn9) this.c;
                int i15 = this.b;
                ao9 ao9Var = rn9Var.X;
                if (ao9Var == null || ao9Var.v == (i = ((i15 % 360) + 360) % 360)) {
                    return;
                }
                ao9Var.v = i;
                ao9Var.C();
                return;
            case 20:
                int i16 = this.b;
                l5 l5Var = (l5) this.c;
                try {
                    if (i16 == 1) {
                        jq7.e().k(jq7.Y4, 1, md6.M0(2131743184, null));
                    } else if (i16 != 2) {
                        return;
                    } else {
                        jq7.f(l5Var.a).k(jq7.r5, 6);
                    }
                    return;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                    return;
                }
            case 21:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.z0();
                aaa aaaVar = sessionsActivity.a;
                if (aaaVar != null) {
                    aaaVar.f();
                    return;
                }
                return;
            case 22:
                lja ljaVar = (lja) this.c;
                int i17 = this.b;
                if (ljaVar.getUserConfig().o()) {
                    if (ljaVar.R.f()) {
                        q4c j = ljaVar.j(i17 < 0 ? "foreground" : "resume");
                        if (i17 >= 0) {
                            j.background_seconds = Math.min(31536000, i17);
                            j.flags |= 4;
                        }
                        if (ljaVar.currentAccount == yhf.w0 && !ljaVar.a) {
                            j.ui_event = "main_shown";
                        }
                        ljaVar.R.a(j);
                    }
                    if (!ljaVar.x || i17 < 0) {
                        return;
                    }
                    boolean r = ljaVar.r();
                    boolean z2 = ljaVar.a;
                    if (r) {
                        ljaVar.d("resume", z2 || ljaVar.p());
                        return;
                    } else if (z2 || ljaVar.p()) {
                        ljaVar.u(null);
                        return;
                    } else {
                        ljaVar.y();
                        return;
                    }
                }
                return;
            case 23:
                ena enaVar = (ena) this.c;
                int i18 = this.b;
                za zaVar2 = enaVar.a;
                if (zaVar2 != null) {
                    zaVar2.k1(new ri((Object) enaVar, i18, (byte) 21));
                    return;
                }
                return;
            case 24:
                ConnectionsManager.getInstance(((nva) this.c).a).cancelRequest(this.b, true);
                return;
            case 25:
                e1b e1bVar = (e1b) this.c;
                jq7.f(this.b).k(jq7.y3, Boolean.FALSE);
                e1bVar.i();
                return;
            case 26:
                o3b o3bVar = (o3b) this.c;
                int i19 = this.b;
                ArrayList arrayList = o3bVar.g;
                o3bVar.u(arrayList);
                l01 l01Var = o3bVar.J;
                Collections.sort(arrayList, l01Var);
                ArrayList arrayList2 = o3bVar.h;
                o3bVar.u(arrayList2);
                Collections.sort(arrayList2, l01Var);
                jq7.f(i19).k(jq7.E5, new Object[0]);
                return;
            case 27:
                e9b e9bVar = (e9b) this.c;
                int i20 = this.b;
                int i21 = e9bVar.c;
                e9bVar.k();
                e9bVar.b2 = false;
                s5b s5bVar = e9bVar.O1;
                File file = s5bVar.O0;
                if (file != null) {
                    file.delete();
                    s5bVar = e9bVar.O1;
                    s5bVar.O0 = null;
                }
                e9bVar.W(s5bVar, true);
                CharSequence[] charSequenceArr = {e9bVar.g1.getText()};
                ArrayList Z = rd7.w1(i21).q5() ? ut6.e0(i21).Z(charSequenceArr, true, true) : new ArrayList();
                ArrayList Z2 = rd7.w1(i21).q5() ? ut6.e0(i21).Z(new CharSequence[]{e9bVar.O1.C0}, true, true) : new ArrayList();
                s5b s5bVar2 = e9bVar.O1;
                s5bVar2.k = (TextUtils.equals(s5bVar2.C0, charSequenceArr[0]) && ut6.N(Z, Z2)) ? false : true;
                e9bVar.O1.C0 = new SpannableString(e9bVar.g1.getText());
                e9bVar.y();
                e9bVar.x();
                s5b s5bVar3 = e9bVar.O1;
                e9bVar.S1 = (s5bVar3 == null || !s5bVar3.K) ? 0 : 1;
                e9bVar.O1 = (s5b) e9bVar.L1.get(i20);
                e9bVar.N(0, 1);
                e9bVar.M(0, 1);
                e9bVar.h1.b.j3.O(false);
                e9bVar.g1.setText(e9bVar.O1.C0);
                return;
            case 28:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                return;
            default:
                yte yteVar = (yte) this.c;
                int i22 = this.b;
                za zaVar3 = yteVar.a;
                if (zaVar3 != null) {
                    zaVar3.k1(new ri((Object) yteVar, i22, (byte) 23));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ ff7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
