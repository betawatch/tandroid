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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ki7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ki7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        ul8 ul8Var;
        int i;
        int i2 = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                int i3 = this.b;
                TL_account.TL_webBrowserSettings tL_webBrowserSettings = (TL_account.TL_webBrowserSettings) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase = am7.a0(i3).b;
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
                    cg4.g(e, true);
                    return;
                }
                break;
            case 1:
                ((va) this.c).a(Integer.valueOf(this.b));
                break;
            case 2:
                ((ko1) this.c).a(this.b);
                break;
            case 3:
                ko0 ko0Var = (ko0) this.c;
                int i4 = this.b;
                nt7 nt7Var = (nt7) ko0Var.c;
                nt7Var.b[i4].z = true;
                nt7Var.t1(i4, true);
                if (i4 == 0) {
                    nt7Var.s1();
                    break;
                }
                break;
            case 4:
                fu7.a(this.b, (TL_feed.FeedSettings) this.c);
                break;
            case 5:
                mu7 mu7Var = (mu7) this.c;
                mu7Var.H = this.b;
                za zaVar = mu7Var.a;
                if (zaVar != null) {
                    zaVar.h3.O(true);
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
                ((yy7) this.c).a(Integer.valueOf(this.b));
                break;
            case 8:
                ((b28) this.c).A0(this.b);
                break;
            case 9:
                int i6 = this.b;
                gr5 gr5Var = (gr5) this.c;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", glc.h(i6).n);
                gr5Var.getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                break;
            case 10:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i7 = this.b;
                Drawable[] drawableArr = PhotoViewer.f9;
                int i8 = i7 + 1;
                if (i8 < 6 && (ul8Var = photoViewer.f0) != null) {
                    ul8Var.invalidate();
                    bm.g3(new ki7((Object) photoViewer, i8, (byte) 10), 100L);
                    break;
                }
                break;
            case 11:
                jm8 jm8Var = (jm8) this.c;
                int i9 = this.b;
                gl8 gl8Var = jm8Var.a;
                TextView textView = gl8Var.e;
                wb wbVar = gl8Var.h;
                RadialProgressView radialProgressView = gl8Var.n;
                TextView textView2 = gl8Var.d;
                textView.setVisibility(8);
                gl8Var.f.setVisibility(8);
                LinearLayout linearLayout = gl8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new im8(jm8Var, null == true ? 1 : 0));
                }
                if (wbVar.getAlpha() == 1.0f) {
                    wbVar.animate().cancel();
                    wbVar.animate().alpha(0.0f).setDuration(150L).setListener(new im8(jm8Var, b));
                }
                if (i9 == 2) {
                    textView2.setText(ii6.M0(2131742290, null));
                    break;
                } else if (i9 == 5) {
                    textView2.setText(ii6.M0(2131742291, null));
                    break;
                } else {
                    if (i9 != 150) {
                        if (i9 == 100) {
                            textView2.setText(ii6.M0(2131742288, null));
                            break;
                        } else if (i9 != 101) {
                        }
                    }
                    textView2.setText(ii6.M0(2131742289, null));
                    textView.setText(ii6.M0(2131742287, null));
                    textView.setVisibility(0);
                    textView.setOnClickListener(new ec7(jm8Var, (byte) 21));
                    break;
                }
                break;
            case 12:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i10 = this.b;
                RectF rectF = ProfileActivity.s7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder.a.S = ii6.M0(2131746289, null);
                alertDialog$Builder.a.U = ii6.M0(2131746290, null);
                alertDialog$Builder.j(ii6.M0(2131751557, null), new qh((Object) profileActivity, i10, (byte) 18));
                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            case 13:
                y09 y09Var = (y09) this.c;
                int i11 = this.b;
                y09Var.h.f.getNotificationCenter().n(y09Var.h.f, sv7.u1);
                ProfileActivity profileActivity2 = y09Var.h.f;
                if (i11 == 2) {
                    profileActivity2.getMessagesController().w4(0L, "PREMIUM_GRACE");
                    v11.u(y09Var.getContext(), y09Var.h.f.getMessagesController().n4.x2.f);
                } else {
                    profileActivity2.getMessagesController().w4(0L, i11 == 0 ? "VALIDATE_PHONE_NUMBER" : "VALIDATE_PASSWORD");
                }
                y09Var.h.f.getNotificationCenter().b(y09Var.h.f, sv7.u1);
                y09Var.h.f.k4(false, false);
                break;
            case 14:
                u69 u69Var = (u69) this.c;
                int i12 = this.b;
                bm.w1(u69Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = u69Var.a;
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
                db9 db9Var = (db9) this.c;
                int i13 = this.b;
                db9Var.W0 = false;
                if (!db9Var.X0) {
                    db9Var.b1 = i13;
                    db9Var.E();
                    db9Var.t();
                    break;
                } else {
                    db9Var.y(true);
                    break;
                }
            case 17:
                ke9 ke9Var = (ke9) this.c;
                int i14 = this.b;
                gd6 gd6Var = ke9Var.e;
                try {
                    if (gd6Var.getLayout().getLineForOffset(i14) == 0) {
                        gd6Var.getEditableText().insert(i14, "\n");
                        break;
                    }
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
                break;
            case 18:
                yn9 yn9Var = (yn9) this.c;
                int i15 = this.b;
                bo9 bo9Var = yn9Var.f;
                if (yn9Var.c && bo9Var.F != null && bo9Var.a != null) {
                    yn9Var.d = true;
                    yn9Var.a.n(false);
                    try {
                        yn9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    zn9 zn9Var = bo9Var.F;
                    wl0 wl0Var = bo9Var.a;
                    kr9 kr9Var = ((cr9) zn9Var).a;
                    kr9Var.r3(false);
                    kr9Var.q3.K(new hr9(kr9Var, wl0Var, i15), yn9Var);
                    break;
                }
                break;
            case 19:
                ww9 ww9Var = (ww9) this.c;
                int i16 = this.b;
                gx9 gx9Var = ww9Var.N;
                if (gx9Var != null && gx9Var.s != (i = ((i16 % 360) + 360) % 360)) {
                    gx9Var.s = i;
                    gx9Var.v();
                    break;
                }
                break;
            case 20:
                int i17 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i17 == 1) {
                        sv7.e().k(sv7.U4, 1, ii6.M0(2131743391, null));
                    } else if (i17 == 2) {
                        sv7.f(k5Var.a).k(sv7.n5, 6);
                    }
                    break;
                } catch (Exception e3) {
                    cg4.g(e3, true);
                    return;
                }
            case 21:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.s0();
                eka ekaVar = sessionsActivity.a;
                if (ekaVar != null) {
                    ekaVar.f();
                    break;
                }
                break;
            case 22:
                tua tuaVar = (tua) this.c;
                int i18 = this.b;
                vua vuaVar = tuaVar.a;
                if (tuaVar.getUserConfig().o() && vuaVar.e()) {
                    TL_account.inputSimBindDiagnosticEvent a = tuaVar.a(i18 < 0 ? "foreground" : "resume");
                    if (i18 >= 0) {
                        a.background_seconds = Math.min(31536000, i18);
                        a.flags |= 4;
                    }
                    if (tuaVar.currentAccount == glc.t0) {
                        a.ui_event = "main_shown";
                    }
                    if (!vuaVar.g && vuaVar.e()) {
                        vuaVar.c(a);
                        vuaVar.j();
                        break;
                    }
                }
                break;
            case 23:
                mya myaVar = (mya) this.c;
                int i19 = this.b;
                za zaVar2 = myaVar.a;
                if (zaVar2 != null) {
                    zaVar2.j1(new qh((Object) myaVar, i19, (byte) 19));
                    break;
                }
                break;
            case 24:
                ConnectionsManager.getInstance(((e7b) this.c).a).cancelRequest(this.b, true);
                break;
            case 25:
                jdb jdbVar = (jdb) this.c;
                sv7.f(this.b).k(sv7.v3, Boolean.FALSE);
                jdbVar.i();
                break;
            case 26:
                cgb cgbVar = (cgb) this.c;
                int i20 = this.b;
                ArrayList arrayList = cgbVar.g;
                cgbVar.u(arrayList);
                s01 s01Var = cgbVar.J;
                Collections.sort(arrayList, s01Var);
                ArrayList arrayList2 = cgbVar.h;
                cgbVar.u(arrayList2);
                Collections.sort(arrayList2, s01Var);
                sv7.f(i20).k(sv7.A5, new Object[0]);
                break;
            case 27:
                xlb xlbVar = (xlb) this.c;
                int i21 = this.b;
                int i22 = xlbVar.c;
                xlbVar.k();
                xlbVar.Y1 = false;
                gib gibVar = xlbVar.L1;
                File file = gibVar.O0;
                if (file != null) {
                    file.delete();
                    gibVar = xlbVar.L1;
                    gibVar.O0 = null;
                }
                xlbVar.W(gibVar, true);
                CharSequence[] charSequenceArr = {xlbVar.d1.getText()};
                ArrayList Y = mj7.s1(i22).m5() ? qy6.d0(i22).Y(charSequenceArr, true, true) : new ArrayList();
                ArrayList Y2 = mj7.s1(i22).m5() ? qy6.d0(i22).Y(new CharSequence[]{xlbVar.L1.C0}, true, true) : new ArrayList();
                gib gibVar2 = xlbVar.L1;
                gibVar2.k = (TextUtils.equals(gibVar2.C0, charSequenceArr[0]) && qy6.M(Y, Y2)) ? false : true;
                xlbVar.L1.C0 = new SpannableString(xlbVar.d1.getText());
                xlbVar.y();
                xlbVar.x();
                gib gibVar3 = xlbVar.L1;
                xlbVar.P1 = (gibVar3 == null || !gibVar3.K) ? 0 : 1;
                xlbVar.L1 = (gib) xlbVar.I1.get(i21);
                xlbVar.N(0, 1);
                xlbVar.M(0, 1);
                xlbVar.e1.b.h3.O(false);
                xlbVar.d1.setText(xlbVar.L1.C0);
                break;
            case 28:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                break;
            default:
                jec jecVar = (jec) this.c;
                int i23 = this.b;
                jecVar.U0();
                jecVar.X1 = i23;
                zdc.K0(jecVar.W1);
                jecVar.V0();
                break;
        }
    }

    public /* synthetic */ ki7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
