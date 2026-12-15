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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ji7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ji7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        tl8 tl8Var;
        int i;
        int i2 = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                int i3 = this.b;
                TL_account.TL_webBrowserSettings tL_webBrowserSettings = (TL_account.TL_webBrowserSettings) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase = zl7.a0(i3).b;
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
                    bg4.g(e, true);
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
                mt7 mt7Var = (mt7) ko0Var.c;
                mt7Var.b[i4].z = true;
                mt7Var.t1(i4, true);
                if (i4 == 0) {
                    mt7Var.s1();
                    break;
                }
                break;
            case 4:
                eu7.a(this.b, (TL_feed.FeedSettings) this.c);
                break;
            case 5:
                lu7 lu7Var = (lu7) this.c;
                lu7Var.H = this.b;
                za zaVar = lu7Var.a;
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
                ((xy7) this.c).a(Integer.valueOf(this.b));
                break;
            case 8:
                ((a28) this.c).A0(this.b);
                break;
            case 9:
                int i6 = this.b;
                fr5 fr5Var = (fr5) this.c;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", dlc.h(i6).n);
                fr5Var.getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                break;
            case 10:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i7 = this.b;
                Drawable[] drawableArr = PhotoViewer.f9;
                int i8 = i7 + 1;
                if (i8 < 6 && (tl8Var = photoViewer.f0) != null) {
                    tl8Var.invalidate();
                    bm.g3(new ji7((Object) photoViewer, i8, (byte) 10), 100L);
                    break;
                }
                break;
            case 11:
                im8 im8Var = (im8) this.c;
                int i9 = this.b;
                fl8 fl8Var = im8Var.a;
                TextView textView = fl8Var.e;
                wb wbVar = fl8Var.h;
                RadialProgressView radialProgressView = fl8Var.n;
                TextView textView2 = fl8Var.d;
                textView.setVisibility(8);
                fl8Var.f.setVisibility(8);
                LinearLayout linearLayout = fl8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new hm8(im8Var, null == true ? 1 : 0));
                }
                if (wbVar.getAlpha() == 1.0f) {
                    wbVar.animate().cancel();
                    wbVar.animate().alpha(0.0f).setDuration(150L).setListener(new hm8(im8Var, b));
                }
                if (i9 == 2) {
                    textView2.setText(hi6.M0(2131742290, null));
                    break;
                } else if (i9 == 5) {
                    textView2.setText(hi6.M0(2131742291, null));
                    break;
                } else {
                    if (i9 != 150) {
                        if (i9 == 100) {
                            textView2.setText(hi6.M0(2131742288, null));
                            break;
                        } else if (i9 != 101) {
                        }
                    }
                    textView2.setText(hi6.M0(2131742289, null));
                    textView.setText(hi6.M0(2131742287, null));
                    textView.setVisibility(0);
                    textView.setOnClickListener(new dc7(im8Var, (byte) 21));
                    break;
                }
                break;
            case 12:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i10 = this.b;
                RectF rectF = ProfileActivity.s7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder.a.S = hi6.M0(2131746289, null);
                alertDialog$Builder.a.U = hi6.M0(2131746290, null);
                alertDialog$Builder.j(hi6.M0(2131751557, null), new qh((Object) profileActivity, i10, (byte) 18));
                alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            case 13:
                x09 x09Var = (x09) this.c;
                int i11 = this.b;
                x09Var.h.f.getNotificationCenter().n(x09Var.h.f, rv7.u1);
                ProfileActivity profileActivity2 = x09Var.h.f;
                if (i11 == 2) {
                    profileActivity2.getMessagesController().w4(0L, "PREMIUM_GRACE");
                    v11.u(x09Var.getContext(), x09Var.h.f.getMessagesController().n4.x2.f);
                } else {
                    profileActivity2.getMessagesController().w4(0L, i11 == 0 ? "VALIDATE_PHONE_NUMBER" : "VALIDATE_PASSWORD");
                }
                x09Var.h.f.getNotificationCenter().b(x09Var.h.f, rv7.u1);
                x09Var.h.f.k4(false, false);
                break;
            case 14:
                t69 t69Var = (t69) this.c;
                int i12 = this.b;
                bm.w1(t69Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = t69Var.a;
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
                cb9 cb9Var = (cb9) this.c;
                int i13 = this.b;
                cb9Var.W0 = false;
                if (!cb9Var.X0) {
                    cb9Var.b1 = i13;
                    cb9Var.E();
                    cb9Var.t();
                    break;
                } else {
                    cb9Var.y(true);
                    break;
                }
            case 17:
                je9 je9Var = (je9) this.c;
                int i14 = this.b;
                fd6 fd6Var = je9Var.e;
                try {
                    if (fd6Var.getLayout().getLineForOffset(i14) == 0) {
                        fd6Var.getEditableText().insert(i14, "\n");
                        break;
                    }
                } catch (Exception e2) {
                    bg4.g(e2, true);
                    return;
                }
                break;
            case 18:
                xn9 xn9Var = (xn9) this.c;
                int i15 = this.b;
                ao9 ao9Var = xn9Var.f;
                if (xn9Var.c && ao9Var.F != null && ao9Var.a != null) {
                    xn9Var.d = true;
                    xn9Var.a.n(false);
                    try {
                        xn9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    yn9 yn9Var = ao9Var.F;
                    wl0 wl0Var = ao9Var.a;
                    jr9 jr9Var = ((br9) yn9Var).a;
                    jr9Var.r3(false);
                    jr9Var.q3.K(new gr9(jr9Var, wl0Var, i15), xn9Var);
                    break;
                }
                break;
            case 19:
                vw9 vw9Var = (vw9) this.c;
                int i16 = this.b;
                fx9 fx9Var = vw9Var.N;
                if (fx9Var != null && fx9Var.s != (i = ((i16 % 360) + 360) % 360)) {
                    fx9Var.s = i;
                    fx9Var.v();
                    break;
                }
                break;
            case 20:
                int i17 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i17 == 1) {
                        rv7.e().k(rv7.U4, 1, hi6.M0(2131743391, null));
                    } else if (i17 == 2) {
                        rv7.f(k5Var.a).k(rv7.n5, 6);
                    }
                    break;
                } catch (Exception e3) {
                    bg4.g(e3, true);
                    return;
                }
            case 21:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.s0();
                dka dkaVar = sessionsActivity.a;
                if (dkaVar != null) {
                    dkaVar.f();
                    break;
                }
                break;
            case 22:
                sua suaVar = (sua) this.c;
                int i18 = this.b;
                uua uuaVar = suaVar.a;
                if (suaVar.getUserConfig().o() && uuaVar.e()) {
                    TL_account.inputSimBindDiagnosticEvent a = suaVar.a(i18 < 0 ? "foreground" : "resume");
                    if (i18 >= 0) {
                        a.background_seconds = Math.min(31536000, i18);
                        a.flags |= 4;
                    }
                    if (suaVar.currentAccount == dlc.t0) {
                        a.ui_event = "main_shown";
                    }
                    if (!uuaVar.g && uuaVar.e()) {
                        uuaVar.c(a);
                        uuaVar.j();
                        break;
                    }
                }
                break;
            case 23:
                lya lyaVar = (lya) this.c;
                int i19 = this.b;
                za zaVar2 = lyaVar.a;
                if (zaVar2 != null) {
                    zaVar2.j1(new qh((Object) lyaVar, i19, (byte) 19));
                    break;
                }
                break;
            case 24:
                ConnectionsManager.getInstance(((d7b) this.c).a).cancelRequest(this.b, true);
                break;
            case 25:
                idb idbVar = (idb) this.c;
                rv7.f(this.b).k(rv7.v3, Boolean.FALSE);
                idbVar.i();
                break;
            case 26:
                bgb bgbVar = (bgb) this.c;
                int i20 = this.b;
                ArrayList arrayList = bgbVar.g;
                bgbVar.u(arrayList);
                s01 s01Var = bgbVar.J;
                Collections.sort(arrayList, s01Var);
                ArrayList arrayList2 = bgbVar.h;
                bgbVar.u(arrayList2);
                Collections.sort(arrayList2, s01Var);
                rv7.f(i20).k(rv7.A5, new Object[0]);
                break;
            case 27:
                ulb ulbVar = (ulb) this.c;
                int i21 = this.b;
                int i22 = ulbVar.c;
                ulbVar.k();
                ulbVar.Y1 = false;
                dib dibVar = ulbVar.L1;
                File file = dibVar.O0;
                if (file != null) {
                    file.delete();
                    dibVar = ulbVar.L1;
                    dibVar.O0 = null;
                }
                ulbVar.W(dibVar, true);
                CharSequence[] charSequenceArr = {ulbVar.d1.getText()};
                ArrayList Y = lj7.s1(i22).m5() ? py6.d0(i22).Y(charSequenceArr, true, true) : new ArrayList();
                ArrayList Y2 = lj7.s1(i22).m5() ? py6.d0(i22).Y(new CharSequence[]{ulbVar.L1.C0}, true, true) : new ArrayList();
                dib dibVar2 = ulbVar.L1;
                dibVar2.k = (TextUtils.equals(dibVar2.C0, charSequenceArr[0]) && py6.M(Y, Y2)) ? false : true;
                ulbVar.L1.C0 = new SpannableString(ulbVar.d1.getText());
                ulbVar.y();
                ulbVar.x();
                dib dibVar3 = ulbVar.L1;
                ulbVar.P1 = (dibVar3 == null || !dibVar3.K) ? 0 : 1;
                ulbVar.L1 = (dib) ulbVar.I1.get(i21);
                ulbVar.N(0, 1);
                ulbVar.M(0, 1);
                ulbVar.e1.b.h3.O(false);
                ulbVar.d1.setText(ulbVar.L1.C0);
                break;
            case 28:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                break;
            default:
                hec hecVar = (hec) this.c;
                int i23 = this.b;
                hecVar.U0();
                hecVar.X1 = i23;
                xdc.K0(hecVar.W1);
                hecVar.V0();
                break;
        }
    }

    public /* synthetic */ ji7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
