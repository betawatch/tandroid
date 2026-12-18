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
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class do7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ do7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        ls8 ls8Var;
        int i;
        byte b = 22;
        int i2 = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                int i3 = this.b;
                TL_account.TL_webBrowserSettings tL_webBrowserSettings = (TL_account.TL_webBrowserSettings) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase = sr7.a0(i3).b;
                    if (sQLiteDatabase != null) {
                        sQLiteDatabase.executeFast("DELETE FROM web_browser_settings").stepThis().dispose();
                        if (tL_webBrowserSettings != null) {
                            SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("INSERT INTO web_browser_settings VALUES(?)");
                            executeFast.requery();
                            executeFast.bindTlObject(1, tL_webBrowserSettings);
                            executeFast.step();
                            executeFast.dispose();
                            break;
                        }
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
                break;
            case 1:
                ((va) this.c).a(Integer.valueOf(this.b));
                break;
            case 2:
                ((fp1) this.c).a(this.b);
                break;
            case 3:
                ap0 ap0Var = (ap0) this.c;
                int i4 = this.b;
                pz7 pz7Var = (pz7) ap0Var.c;
                pz7Var.b[i4].z = true;
                pz7Var.A1(i4, true);
                if (i4 == 0) {
                    pz7Var.z1();
                    break;
                }
                break;
            case 4:
                h08.a(this.b, (TL_feed.FeedSettings) this.c);
                break;
            case 5:
                o08 o08Var = (o08) this.c;
                o08Var.K = this.b;
                za zaVar = o08Var.a;
                if (zaVar != null) {
                    zaVar.k3.O(true);
                    break;
                }
                break;
            case 6:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.c;
                int i5 = this.b;
                notificationsSettingsActivity.Z = true;
                notificationsSettingsActivity.c.g(i5);
                break;
            case 7:
                ((b58) this.c).a(Integer.valueOf(this.b));
                break;
            case 8:
                ((o88) this.c).A0(this.b);
                break;
            case 9:
                int i6 = this.b;
                aw5 aw5Var = (aw5) this.c;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ztc.h(i6).n);
                aw5Var.getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                break;
            case 10:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i7 = this.b;
                Drawable[] drawableArr = PhotoViewer.i9;
                int i8 = i7 + 1;
                if (i8 < 6 && (ls8Var = photoViewer.i0) != null) {
                    ls8Var.invalidate();
                    cm.g3(new do7((Object) photoViewer, i8, (byte) 10), 100L);
                    break;
                }
                break;
            case 11:
                at8 at8Var = (at8) this.c;
                int i9 = this.b;
                yr8 yr8Var = at8Var.a;
                TextView textView = yr8Var.e;
                wb wbVar = yr8Var.h;
                RadialProgressView radialProgressView = yr8Var.n;
                TextView textView2 = yr8Var.d;
                textView.setVisibility(8);
                yr8Var.f.setVisibility(8);
                LinearLayout linearLayout = yr8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new zs8(at8Var, null == true ? 1 : 0));
                }
                if (wbVar.getAlpha() == 1.0f) {
                    wbVar.animate().cancel();
                    wbVar.animate().alpha(0.0f).setDuration(150L).setListener(new zs8(at8Var, b2));
                }
                if (i9 == 2) {
                    textView2.setText(on6.M0(2131742252, null));
                    break;
                } else if (i9 == 5) {
                    textView2.setText(on6.M0(2131742253, null));
                    break;
                } else {
                    if (i9 != 150) {
                        if (i9 == 100) {
                            textView2.setText(on6.M0(2131742250, null));
                            break;
                        } else if (i9 != 101) {
                        }
                    }
                    textView2.setText(on6.M0(2131742251, null));
                    textView.setText(on6.M0(2131742249, null));
                    textView.setVisibility(0);
                    textView.setOnClickListener(new k67(at8Var, (byte) 22));
                    break;
                }
            case 12:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i10 = this.b;
                RectF rectF = ProfileActivity.v7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                alertDialog$Builder.a.V = on6.M0(2131746253, null);
                alertDialog$Builder.a.X = on6.M0(2131746254, null);
                alertDialog$Builder.j(on6.M0(2131751557, null), new rh((Object) profileActivity, i10, (byte) 21));
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            case 13:
                r79 r79Var = (r79) this.c;
                int i11 = this.b;
                r79Var.h.f.getNotificationCenter().n(r79Var.h.f, v18.u1);
                ProfileActivity profileActivity2 = r79Var.h.f;
                if (i11 == 2) {
                    profileActivity2.getMessagesController().w4(0L, "PREMIUM_GRACE");
                    l21.u(r79Var.getContext(), r79Var.h.f.getMessagesController().q4.y2.f);
                } else {
                    profileActivity2.getMessagesController().w4(0L, i11 == 0 ? "VALIDATE_PHONE_NUMBER" : "VALIDATE_PASSWORD");
                }
                r79Var.h.f.getNotificationCenter().b(r79Var.h.f, v18.u1);
                r79Var.h.f.r4(false, false);
                break;
            case 14:
                od9 od9Var = (od9) this.c;
                int i12 = this.b;
                cm.w1(od9Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = od9Var.a;
                    if (i2 >= editTextBoldCursorArr.length) {
                        break;
                    } else {
                        if (i2 != 0 && ((i12 != 3 || i2 != 4) && ((i12 != 2 || (i2 != 4 && i2 != 1)) && (i12 != 1 || (i2 != 1 && i2 != 2 && i2 != 3))))) {
                            editTextBoldCursorArr[i2].setText((CharSequence) null);
                        }
                        i2++;
                    }
                }
                break;
            case 15:
                PushListenerController.lambda$processRemoteMessage$2(this.b, (TLRPC.TL_updates) this.c);
                break;
            case 16:
                ai9 ai9Var = (ai9) this.c;
                int i13 = this.b;
                ai9Var.X0 = false;
                if (!ai9Var.Y0) {
                    ai9Var.c1 = i13;
                    ai9Var.E();
                    ai9Var.t();
                    break;
                } else {
                    ai9Var.y(true);
                    break;
                }
            case 17:
                hl9 hl9Var = (hl9) this.c;
                int i14 = this.b;
                mi6 mi6Var = hl9Var.e;
                try {
                    if (mi6Var.getLayout().getLineForOffset(i14) == 0) {
                        mi6Var.getEditableText().insert(i14, "\n");
                        break;
                    }
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
                break;
            case 18:
                xu9 xu9Var = (xu9) this.c;
                int i15 = this.b;
                av9 av9Var = xu9Var.f;
                if (xu9Var.c && av9Var.I != null && av9Var.a != null) {
                    xu9Var.d = true;
                    xu9Var.a.m(false);
                    try {
                        xu9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    yu9 yu9Var = av9Var.I;
                    mm0 mm0Var = av9Var.a;
                    ky9 ky9Var = ((cy9) yu9Var).a;
                    ky9Var.r3(false);
                    ky9Var.t3.S(new hy9(ky9Var, mm0Var, i15), xu9Var);
                    break;
                }
                break;
            case 19:
                g4a g4aVar = (g4a) this.c;
                int i16 = this.b;
                p4a p4aVar = g4aVar.X;
                if (p4aVar != null && p4aVar.s != (i = ((i16 % 360) + 360) % 360)) {
                    p4aVar.s = i;
                    p4aVar.C();
                    break;
                }
                break;
            case 20:
                int i17 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i17 == 1) {
                        v18.e().k(v18.U4, 1, on6.M0(2131743355, null));
                    } else if (i17 == 2) {
                        v18.f(k5Var.a).k(v18.n5, 6);
                    }
                    break;
                } catch (Exception e3) {
                    pj4.g(e3, true);
                    return;
                }
            case 21:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.y0();
                csa csaVar = sessionsActivity.a;
                if (csaVar != null) {
                    csaVar.f();
                    break;
                }
                break;
            case 22:
                q2b q2bVar = (q2b) this.c;
                int i18 = this.b;
                s2b s2bVar = q2bVar.a;
                if (q2bVar.getUserConfig().o() && s2bVar.e()) {
                    TL_account.inputSimBindDiagnosticEvent a = q2bVar.a(i18 < 0 ? "foreground" : "resume");
                    if (i18 >= 0) {
                        a.background_seconds = Math.min(31536000, i18);
                        a.flags |= 4;
                    }
                    if (q2bVar.currentAccount == ztc.w0) {
                        a.ui_event = "main_shown";
                    }
                    if (!s2bVar.g && s2bVar.e()) {
                        s2bVar.c(a);
                        s2bVar.j();
                        break;
                    }
                }
                break;
            case 23:
                k6b k6bVar = (k6b) this.c;
                int i19 = this.b;
                za zaVar2 = k6bVar.a;
                if (zaVar2 != null) {
                    zaVar2.j1(new rh(k6bVar, i19, b));
                    break;
                }
                break;
            case 24:
                ConnectionsManager.getInstance(((afb) this.c).a).cancelRequest(this.b, true);
                break;
            case 25:
                dlb dlbVar = (dlb) this.c;
                v18.f(this.b).k(v18.v3, Boolean.FALSE);
                dlbVar.i();
                break;
            case 26:
                vnb vnbVar = (vnb) this.c;
                int i20 = this.b;
                ArrayList arrayList = vnbVar.g;
                vnbVar.u(arrayList);
                i11 i11Var = vnbVar.J;
                Collections.sort(arrayList, i11Var);
                ArrayList arrayList2 = vnbVar.h;
                vnbVar.u(arrayList2);
                Collections.sort(arrayList2, i11Var);
                v18.f(i20).k(v18.A5, new Object[0]);
                break;
            case 27:
                qtb qtbVar = (qtb) this.c;
                int i21 = this.b;
                int i22 = qtbVar.c;
                qtbVar.k();
                qtbVar.b2 = false;
                aqb aqbVar = qtbVar.O1;
                File file = aqbVar.O0;
                if (file != null) {
                    file.delete();
                    aqbVar = qtbVar.O1;
                    aqbVar.O0 = null;
                }
                qtbVar.W(aqbVar, true);
                CharSequence[] charSequenceArr = {qtbVar.g1.getText()};
                ArrayList Y = ep7.s1(i22).m5() ? l47.d0(i22).Y(charSequenceArr, true, true) : new ArrayList();
                ArrayList Y2 = ep7.s1(i22).m5() ? l47.d0(i22).Y(new CharSequence[]{qtbVar.O1.C0}, true, true) : new ArrayList();
                aqb aqbVar2 = qtbVar.O1;
                aqbVar2.k = (TextUtils.equals(aqbVar2.C0, charSequenceArr[0]) && l47.M(Y, Y2)) ? false : true;
                qtbVar.O1.C0 = new SpannableString(qtbVar.g1.getText());
                qtbVar.y();
                qtbVar.x();
                aqb aqbVar3 = qtbVar.O1;
                qtbVar.S1 = (aqbVar3 == null || !aqbVar3.K) ? 0 : 1;
                qtbVar.O1 = (aqb) qtbVar.L1.get(i21);
                qtbVar.N(0, 1);
                qtbVar.M(0, 1);
                qtbVar.h1.b.k3.O(false);
                qtbVar.g1.setText(qtbVar.O1.C0);
                break;
            case 28:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                break;
            default:
                bnc bncVar = (bnc) this.c;
                int i23 = this.b;
                bncVar.U0();
                bncVar.a2 = i23;
                rmc.K0(bncVar.Z1);
                bncVar.V0();
                break;
        }
    }

    public /* synthetic */ do7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
