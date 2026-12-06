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
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.Utilities;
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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ej7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ej7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        sj8 sj8Var;
        int i;
        int i2 = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                ((ua) this.c).a(Integer.valueOf(this.b));
                break;
            case 1:
                ((jo1) this.c).a(this.b);
                break;
            case 2:
                eo0 eo0Var = (eo0) this.c;
                int i3 = this.b;
                rr7 rr7Var = (rr7) eo0Var.c;
                rr7Var.b[i3].z = true;
                rr7Var.q1(i3, true);
                if (i3 == 0) {
                    rr7Var.p1();
                    break;
                }
                break;
            case 3:
                ks7.a(this.b, (TL_feed.FeedSettings) this.c);
                break;
            case 4:
                ss7 ss7Var = (ss7) this.c;
                ss7Var.H = this.b;
                ya yaVar = ss7Var.a;
                if (yaVar != null) {
                    yaVar.h3.O(true);
                    break;
                }
                break;
            case 5:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.c;
                int i4 = this.b;
                notificationsSettingsActivity.W = true;
                notificationsSettingsActivity.c.g(i4);
                break;
            case 6:
                ((fx7) this.c).a(Integer.valueOf(this.b));
                break;
            case 7:
                ((b08) this.c).A0(this.b);
                break;
            case 8:
                int i5 = this.b;
                fp5 fp5Var = (fp5) this.c;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", uic.h(i5).n);
                fp5Var.getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                break;
            case 9:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i6 = this.b;
                Drawable[] drawableArr = PhotoViewer.e9;
                int i7 = i6 + 1;
                if (i7 < 6 && (sj8Var = photoViewer.f0) != null) {
                    sj8Var.invalidate();
                    ul.f3(new ej7((Object) photoViewer, i7, (byte) 9), 100L);
                    break;
                }
                break;
            case 10:
                ik8 ik8Var = (ik8) this.c;
                int i8 = this.b;
                fj8 fj8Var = ik8Var.a;
                TextView textView = fj8Var.e;
                vb vbVar = fj8Var.h;
                RadialProgressView radialProgressView = fj8Var.n;
                TextView textView2 = fj8Var.d;
                textView.setVisibility(8);
                fj8Var.f.setVisibility(8);
                LinearLayout linearLayout = fj8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new hk8(ik8Var, null == true ? 1 : 0));
                }
                if (vbVar.getAlpha() == 1.0f) {
                    vbVar.animate().cancel();
                    vbVar.animate().alpha(0.0f).setDuration(150L).setListener(new hk8(ik8Var, b));
                }
                if (i8 == 2) {
                    textView2.setText(fg6.M0(2131742333, null));
                    break;
                } else if (i8 == 5) {
                    textView2.setText(fg6.M0(2131742334, null));
                    break;
                } else {
                    if (i8 != 150) {
                        if (i8 == 100) {
                            textView2.setText(fg6.M0(2131742331, null));
                            break;
                        } else if (i8 != 101) {
                        }
                    }
                    textView2.setText(fg6.M0(2131742332, null));
                    textView.setText(fg6.M0(2131742330, null));
                    textView.setVisibility(0);
                    textView.setOnClickListener(new os7(ik8Var, (byte) 18));
                    break;
                }
            case 11:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i9 = this.b;
                RectF rectF = ProfileActivity.s7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder.a.S = fg6.M0(2131746322, null);
                alertDialog$Builder.a.U = fg6.M0(2131746323, null);
                alertDialog$Builder.j(fg6.M0(2131751556, null), new kh((Object) profileActivity, i9, (byte) 19));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            case 12:
                uy8 uy8Var = (uy8) this.c;
                int i10 = this.b;
                uy8Var.h.f.getNotificationCenter().n(uy8Var.h.f, yt7.u1);
                ProfileActivity profileActivity2 = uy8Var.h.f;
                if (i10 == 2) {
                    profileActivity2.getMessagesController().w4(0L, "PREMIUM_GRACE");
                    q11.u(uy8Var.getContext(), uy8Var.h.f.getMessagesController().n4.z2.f);
                } else {
                    profileActivity2.getMessagesController().w4(0L, i10 == 0 ? "VALIDATE_PHONE_NUMBER" : "VALIDATE_PASSWORD");
                }
                uy8Var.h.f.getNotificationCenter().b(uy8Var.h.f, yt7.u1);
                uy8Var.h.f.j4(false, false);
                break;
            case 13:
                q49 q49Var = (q49) this.c;
                int i11 = this.b;
                ul.v1(q49Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = q49Var.a;
                    if (i2 >= editTextBoldCursorArr.length) {
                        break;
                    } else {
                        if (i2 != 0 && ((i11 != 3 || i2 != 4) && ((i11 != 2 || (i2 != 4 && i2 != 1)) && (i11 != 1 || (i2 != 1 && i2 != 2 && i2 != 3))))) {
                            editTextBoldCursorArr[i2].setText((CharSequence) null);
                        }
                        i2++;
                    }
                }
                break;
            case 14:
                PushListenerController.lambda$processRemoteMessage$2(this.b, (TLRPC.TL_updates) this.c);
                break;
            case 15:
                c99 c99Var = (c99) this.c;
                int i12 = this.b;
                c99Var.W0 = false;
                if (!c99Var.X0) {
                    c99Var.b1 = i12;
                    c99Var.E();
                    c99Var.t();
                    break;
                } else {
                    c99Var.y(true);
                    break;
                }
            case 16:
                ic9 ic9Var = (ic9) this.c;
                int i13 = this.b;
                db6 db6Var = ic9Var.e;
                try {
                    if (db6Var.getLayout().getLineForOffset(i13) == 0) {
                        db6Var.getEditableText().insert(i13, "\n");
                        break;
                    }
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
                break;
            case 17:
                em9 em9Var = (em9) this.c;
                int i14 = this.b;
                hm9 hm9Var = em9Var.f;
                if (em9Var.c && hm9Var.F != null && hm9Var.a != null) {
                    em9Var.d = true;
                    em9Var.a.m(false);
                    try {
                        em9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    fm9 fm9Var = hm9Var.F;
                    ql0 ql0Var = hm9Var.a;
                    op9 op9Var = ((gp9) fm9Var).a;
                    op9Var.r3(false);
                    op9Var.q3.L(new lp9(op9Var, ql0Var, i14), em9Var);
                    break;
                }
                break;
            case 18:
                zu9 zu9Var = (zu9) this.c;
                int i15 = this.b;
                jv9 jv9Var = zu9Var.N;
                if (jv9Var != null && jv9Var.s != (i = ((i15 % 360) + 360) % 360)) {
                    jv9Var.s = i;
                    jv9Var.v();
                    break;
                }
                break;
            case 19:
                int i16 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i16 == 1) {
                        yt7.e().k(yt7.U4, 1, fg6.M0(2131743430, null));
                    } else if (i16 == 2) {
                        yt7.f(k5Var.a).k(yt7.n5, 6);
                    }
                    break;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
            case 20:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.r0();
                cia ciaVar = sessionsActivity.a;
                if (ciaVar != null) {
                    ciaVar.f();
                    break;
                }
                break;
            case 21:
                rsa rsaVar = (rsa) this.c;
                int i17 = this.b;
                tsa tsaVar = rsaVar.a;
                if (rsaVar.getUserConfig().o() && tsaVar.e()) {
                    TL_account.inputSimBindDiagnosticEvent a = rsaVar.a(i17 < 0 ? "foreground" : "resume");
                    if (i17 >= 0) {
                        a.background_seconds = Math.min(31536000, i17);
                        a.flags |= 4;
                    }
                    if (rsaVar.currentAccount == uic.t0) {
                        a.ui_event = "main_shown";
                    }
                    if (!tsaVar.g && tsaVar.e()) {
                        tsaVar.c(a);
                        tsaVar.j();
                        break;
                    }
                }
                break;
            case 22:
                jwa jwaVar = (jwa) this.c;
                int i18 = this.b;
                ya yaVar2 = jwaVar.a;
                if (yaVar2 != null) {
                    yaVar2.j1(new kh((Object) jwaVar, i18, (byte) 20));
                    break;
                }
                break;
            case 23:
                ConnectionsManager.getInstance(((x4b) this.c).a).cancelRequest(this.b, true);
                break;
            case 24:
                bbb bbbVar = (bbb) this.c;
                yt7.f(this.b).k(yt7.v3, Boolean.FALSE);
                bbbVar.i();
                break;
            case 25:
                vdb vdbVar = (vdb) this.c;
                int i19 = this.b;
                ArrayList arrayList = vdbVar.g;
                vdbVar.u(arrayList);
                n01 n01Var = vdbVar.J;
                Collections.sort(arrayList, n01Var);
                ArrayList arrayList2 = vdbVar.h;
                vdbVar.u(arrayList2);
                Collections.sort(arrayList2, n01Var);
                yt7.f(i19).k(yt7.A5, new Object[0]);
                break;
            case 26:
                kjb kjbVar = (kjb) this.c;
                int i20 = this.b;
                int i21 = kjbVar.c;
                kjbVar.k();
                kjbVar.Y1 = false;
                ufb ufbVar = kjbVar.L1;
                File file = ufbVar.O0;
                if (file != null) {
                    file.delete();
                    ufbVar = kjbVar.L1;
                    ufbVar.O0 = null;
                }
                kjbVar.W(ufbVar, true);
                CharSequence[] charSequenceArr = {kjbVar.d1.getText()};
                ArrayList Y = qh7.s1(i21).m5() ? yw6.d0(i21).Y(charSequenceArr, true, true) : new ArrayList();
                ArrayList Y2 = qh7.s1(i21).m5() ? yw6.d0(i21).Y(new CharSequence[]{kjbVar.L1.C0}, true, true) : new ArrayList();
                ufb ufbVar2 = kjbVar.L1;
                ufbVar2.k = (TextUtils.equals(ufbVar2.C0, charSequenceArr[0]) && yw6.M(Y, Y2)) ? false : true;
                kjbVar.L1.C0 = new SpannableString(kjbVar.d1.getText());
                kjbVar.y();
                kjbVar.x();
                ufb ufbVar3 = kjbVar.L1;
                kjbVar.P1 = (ufbVar3 == null || !ufbVar3.K) ? 0 : 1;
                kjbVar.L1 = (ufb) kjbVar.I1.get(i20);
                kjbVar.N(0, 1);
                kjbVar.M(0, 1);
                kjbVar.e1.b.h3.O(false);
                kjbVar.d1.setText(kjbVar.L1.C0);
                break;
            case 27:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                break;
            case 28:
                tbc tbcVar = (tbc) this.c;
                int i22 = this.b;
                tbcVar.U0();
                tbcVar.X1 = i22;
                jbc.K0(tbcVar.W1);
                tbcVar.V0();
                break;
            default:
                Utilities.u(this.b + 1, (mkc[]) this.c);
                break;
        }
    }

    public /* synthetic */ ej7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
