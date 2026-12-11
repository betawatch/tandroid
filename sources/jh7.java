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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jh7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        qk8 qk8Var;
        int i;
        int i2 = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                int i3 = this.b;
                TL_account.TL_webBrowserSettings tL_webBrowserSettings = (TL_account.TL_webBrowserSettings) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase = zk7.a0(i3).b;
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
                    lf4.g(e, true);
                    return;
                }
                break;
            case 1:
                ((ua) this.c).a(Integer.valueOf(this.b));
                break;
            case 2:
                ((lo1) this.c).a(this.b);
                break;
            case 3:
                ko0 ko0Var = (ko0) this.c;
                int i4 = this.b;
                ms7 ms7Var = (ms7) ko0Var.c;
                ms7Var.b[i4].z = true;
                ms7Var.u1(i4, true);
                if (i4 == 0) {
                    ms7Var.t1();
                    break;
                }
                break;
            case 4:
                et7.a(this.b, (TL_feed.FeedSettings) this.c);
                break;
            case 5:
                lt7 lt7Var = (lt7) this.c;
                lt7Var.H = this.b;
                ya yaVar = lt7Var.a;
                if (yaVar != null) {
                    yaVar.h3.O(true);
                    break;
                }
                break;
            case 6:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.c;
                int i5 = this.b;
                notificationsSettingsActivity.W = true;
                notificationsSettingsActivity.c.g(i5);
                break;
            case 7:
                ((xx7) this.c).a(Integer.valueOf(this.b));
                break;
            case 8:
                ((v08) this.c).A0(this.b);
                break;
            case 9:
                int i6 = this.b;
                iq5 iq5Var = (iq5) this.c;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", djc.h(i6).n);
                iq5Var.getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                break;
            case 10:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i7 = this.b;
                Drawable[] drawableArr = PhotoViewer.f9;
                int i8 = i7 + 1;
                if (i8 < 6 && (qk8Var = photoViewer.f0) != null) {
                    qk8Var.invalidate();
                    am.g3(new jh7((Object) photoViewer, i8, (byte) 10), 100L);
                    break;
                }
                break;
            case 11:
                fl8 fl8Var = (fl8) this.c;
                int i9 = this.b;
                ck8 ck8Var = fl8Var.a;
                TextView textView = ck8Var.e;
                vb vbVar = ck8Var.h;
                RadialProgressView radialProgressView = ck8Var.n;
                TextView textView2 = ck8Var.d;
                textView.setVisibility(8);
                ck8Var.f.setVisibility(8);
                LinearLayout linearLayout = ck8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new el8(fl8Var, null == true ? 1 : 0));
                }
                if (vbVar.getAlpha() == 1.0f) {
                    vbVar.animate().cancel();
                    vbVar.animate().alpha(0.0f).setDuration(150L).setListener(new el8(fl8Var, b));
                }
                if (i9 == 2) {
                    textView2.setText(jh6.M0(2131742310, null));
                    break;
                } else if (i9 == 5) {
                    textView2.setText(jh6.M0(2131742311, null));
                    break;
                } else {
                    if (i9 != 150) {
                        if (i9 == 100) {
                            textView2.setText(jh6.M0(2131742308, null));
                            break;
                        } else if (i9 != 101) {
                        }
                    }
                    textView2.setText(jh6.M0(2131742309, null));
                    textView.setText(jh6.M0(2131742307, null));
                    textView.setVisibility(0);
                    textView.setOnClickListener(new fb7(fl8Var, (byte) 21));
                    break;
                }
                break;
            case 12:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i10 = this.b;
                RectF rectF = ProfileActivity.s7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder.a.S = jh6.M0(2131746305, null);
                alertDialog$Builder.a.U = jh6.M0(2131746306, null);
                alertDialog$Builder.j(jh6.M0(2131751557, null), new ph((Object) profileActivity, i10, (byte) 19));
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            case 13:
                tz8 tz8Var = (tz8) this.c;
                int i11 = this.b;
                tz8Var.h.f.getNotificationCenter().n(tz8Var.h.f, ru7.u1);
                ProfileActivity profileActivity2 = tz8Var.h.f;
                if (i11 == 2) {
                    profileActivity2.getMessagesController().w4(0L, "PREMIUM_GRACE");
                    v11.u(tz8Var.getContext(), tz8Var.h.f.getMessagesController().n4.y2.f);
                } else {
                    profileActivity2.getMessagesController().w4(0L, i11 == 0 ? "VALIDATE_PHONE_NUMBER" : "VALIDATE_PASSWORD");
                }
                tz8Var.h.f.getNotificationCenter().b(tz8Var.h.f, ru7.u1);
                tz8Var.h.f.k4(false, false);
                break;
            case 14:
                p59 p59Var = (p59) this.c;
                int i12 = this.b;
                am.w1(p59Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = p59Var.a;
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
                y99 y99Var = (y99) this.c;
                int i13 = this.b;
                y99Var.W0 = false;
                if (!y99Var.X0) {
                    y99Var.b1 = i13;
                    y99Var.E();
                    y99Var.t();
                    break;
                } else {
                    y99Var.y(true);
                    break;
                }
            case 17:
                ed9 ed9Var = (ed9) this.c;
                int i14 = this.b;
                hc6 hc6Var = ed9Var.e;
                try {
                    if (hc6Var.getLayout().getLineForOffset(i14) == 0) {
                        hc6Var.getEditableText().insert(i14, "\n");
                        break;
                    }
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
                break;
            case 18:
                pm9 pm9Var = (pm9) this.c;
                int i15 = this.b;
                sm9 sm9Var = pm9Var.f;
                if (pm9Var.c && sm9Var.F != null && sm9Var.a != null) {
                    pm9Var.d = true;
                    pm9Var.a.m(false);
                    try {
                        pm9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    qm9 qm9Var = sm9Var.F;
                    wl0 wl0Var = sm9Var.a;
                    cq9 cq9Var = ((up9) qm9Var).a;
                    cq9Var.r3(false);
                    cq9Var.q3.R(new zp9(cq9Var, wl0Var, i15), pm9Var);
                    break;
                }
                break;
            case 19:
                lv9 lv9Var = (lv9) this.c;
                int i16 = this.b;
                vv9 vv9Var = lv9Var.N;
                if (vv9Var != null && vv9Var.s != (i = ((i16 % 360) + 360) % 360)) {
                    vv9Var.s = i;
                    vv9Var.v();
                    break;
                }
                break;
            case 20:
                int i17 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i17 == 1) {
                        ru7.e().k(ru7.U4, 1, jh6.M0(2131743407, null));
                    } else if (i17 == 2) {
                        ru7.f(k5Var.a).k(ru7.n5, 6);
                    }
                    break;
                } catch (Exception e3) {
                    lf4.g(e3, true);
                    return;
                }
            case 21:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.s0();
                qia qiaVar = sessionsActivity.a;
                if (qiaVar != null) {
                    qiaVar.f();
                    break;
                }
                break;
            case 22:
                hta htaVar = (hta) this.c;
                int i18 = this.b;
                jta jtaVar = htaVar.a;
                if (htaVar.getUserConfig().o() && jtaVar.e()) {
                    TL_account.inputSimBindDiagnosticEvent a = htaVar.a(i18 < 0 ? "foreground" : "resume");
                    if (i18 >= 0) {
                        a.background_seconds = Math.min(31536000, i18);
                        a.flags |= 4;
                    }
                    if (htaVar.currentAccount == djc.t0) {
                        a.ui_event = "main_shown";
                    }
                    if (!jtaVar.g && jtaVar.e()) {
                        jtaVar.c(a);
                        jtaVar.j();
                        break;
                    }
                }
                break;
            case 23:
                zwa zwaVar = (zwa) this.c;
                int i19 = this.b;
                ya yaVar2 = zwaVar.a;
                if (yaVar2 != null) {
                    yaVar2.j1(new ph((Object) zwaVar, i19, (byte) 20));
                    break;
                }
                break;
            case 24:
                ConnectionsManager.getInstance(((o5b) this.c).a).cancelRequest(this.b, true);
                break;
            case 25:
                sbb sbbVar = (sbb) this.c;
                ru7.f(this.b).k(ru7.v3, Boolean.FALSE);
                sbbVar.i();
                break;
            case 26:
                meb mebVar = (meb) this.c;
                int i20 = this.b;
                ArrayList arrayList = mebVar.g;
                mebVar.u(arrayList);
                s01 s01Var = mebVar.J;
                Collections.sort(arrayList, s01Var);
                ArrayList arrayList2 = mebVar.h;
                mebVar.u(arrayList2);
                Collections.sort(arrayList2, s01Var);
                ru7.f(i20).k(ru7.A5, new Object[0]);
                break;
            case 27:
                bkb bkbVar = (bkb) this.c;
                int i21 = this.b;
                int i22 = bkbVar.c;
                bkbVar.k();
                bkbVar.Y1 = false;
                kgb kgbVar = bkbVar.L1;
                File file = kgbVar.O0;
                if (file != null) {
                    file.delete();
                    kgbVar = bkbVar.L1;
                    kgbVar.O0 = null;
                }
                bkbVar.W(kgbVar, true);
                CharSequence[] charSequenceArr = {bkbVar.d1.getText()};
                ArrayList Y = li7.s1(i22).m5() ? rx6.d0(i22).Y(charSequenceArr, true, true) : new ArrayList();
                ArrayList Y2 = li7.s1(i22).m5() ? rx6.d0(i22).Y(new CharSequence[]{bkbVar.L1.C0}, true, true) : new ArrayList();
                kgb kgbVar2 = bkbVar.L1;
                kgbVar2.k = (TextUtils.equals(kgbVar2.C0, charSequenceArr[0]) && rx6.M(Y, Y2)) ? false : true;
                bkbVar.L1.C0 = new SpannableString(bkbVar.d1.getText());
                bkbVar.y();
                bkbVar.x();
                kgb kgbVar3 = bkbVar.L1;
                bkbVar.P1 = (kgbVar3 == null || !kgbVar3.K) ? 0 : 1;
                bkbVar.L1 = (kgb) bkbVar.I1.get(i21);
                bkbVar.N(0, 1);
                bkbVar.M(0, 1);
                bkbVar.e1.b.h3.O(false);
                bkbVar.d1.setText(bkbVar.L1.C0);
                break;
            case 28:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                break;
            default:
                hcc hccVar = (hcc) this.c;
                int i23 = this.b;
                hccVar.U0();
                hccVar.X1 = i23;
                xbc.K0(hccVar.W1);
                hccVar.V0();
                break;
        }
    }

    public /* synthetic */ jh7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
