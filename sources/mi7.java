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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mi7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mi7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        wl8 wl8Var;
        int i;
        int i2 = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                int i3 = this.b;
                TL_account.TL_webBrowserSettings tL_webBrowserSettings = (TL_account.TL_webBrowserSettings) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase = cm7.a0(i3).b;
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
                pt7 pt7Var = (pt7) ko0Var.c;
                pt7Var.b[i4].z = true;
                pt7Var.t1(i4, true);
                if (i4 == 0) {
                    pt7Var.s1();
                    break;
                }
                break;
            case 4:
                hu7.a(this.b, (TL_feed.FeedSettings) this.c);
                break;
            case 5:
                ou7 ou7Var = (ou7) this.c;
                ou7Var.H = this.b;
                za zaVar = ou7Var.a;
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
                ((az7) this.c).a(Integer.valueOf(this.b));
                break;
            case 8:
                ((d28) this.c).A0(this.b);
                break;
            case 9:
                int i6 = this.b;
                ir5 ir5Var = (ir5) this.c;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ilc.h(i6).n);
                ir5Var.getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                break;
            case 10:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i7 = this.b;
                Drawable[] drawableArr = PhotoViewer.f9;
                int i8 = i7 + 1;
                if (i8 < 6 && (wl8Var = photoViewer.f0) != null) {
                    wl8Var.invalidate();
                    bm.g3(new mi7((Object) photoViewer, i8, (byte) 10), 100L);
                    break;
                }
                break;
            case 11:
                lm8 lm8Var = (lm8) this.c;
                int i9 = this.b;
                jl8 jl8Var = lm8Var.a;
                TextView textView = jl8Var.e;
                wb wbVar = jl8Var.h;
                RadialProgressView radialProgressView = jl8Var.n;
                TextView textView2 = jl8Var.d;
                textView.setVisibility(8);
                jl8Var.f.setVisibility(8);
                LinearLayout linearLayout = jl8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new km8(lm8Var, null == true ? 1 : 0));
                }
                if (wbVar.getAlpha() == 1.0f) {
                    wbVar.animate().cancel();
                    wbVar.animate().alpha(0.0f).setDuration(150L).setListener(new km8(lm8Var, b));
                }
                if (i9 == 2) {
                    textView2.setText(ki6.M0(2131742290, null));
                    break;
                } else if (i9 == 5) {
                    textView2.setText(ki6.M0(2131742291, null));
                    break;
                } else {
                    if (i9 != 150) {
                        if (i9 == 100) {
                            textView2.setText(ki6.M0(2131742288, null));
                            break;
                        } else if (i9 != 101) {
                        }
                    }
                    textView2.setText(ki6.M0(2131742289, null));
                    textView.setText(ki6.M0(2131742287, null));
                    textView.setVisibility(0);
                    textView.setOnClickListener(new gc7(lm8Var, (byte) 21));
                    break;
                }
                break;
            case 12:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i10 = this.b;
                RectF rectF = ProfileActivity.s7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder.a.S = ki6.M0(2131746289, null);
                alertDialog$Builder.a.U = ki6.M0(2131746290, null);
                alertDialog$Builder.j(ki6.M0(2131751557, null), new qh((Object) profileActivity, i10, (byte) 18));
                alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            case 13:
                a19 a19Var = (a19) this.c;
                int i11 = this.b;
                a19Var.h.f.getNotificationCenter().n(a19Var.h.f, uv7.u1);
                ProfileActivity profileActivity2 = a19Var.h.f;
                if (i11 == 2) {
                    profileActivity2.getMessagesController().w4(0L, "PREMIUM_GRACE");
                    v11.u(a19Var.getContext(), a19Var.h.f.getMessagesController().n4.x2.f);
                } else {
                    profileActivity2.getMessagesController().w4(0L, i11 == 0 ? "VALIDATE_PHONE_NUMBER" : "VALIDATE_PASSWORD");
                }
                a19Var.h.f.getNotificationCenter().b(a19Var.h.f, uv7.u1);
                a19Var.h.f.k4(false, false);
                break;
            case 14:
                w69 w69Var = (w69) this.c;
                int i12 = this.b;
                bm.w1(w69Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = w69Var.a;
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
                fb9 fb9Var = (fb9) this.c;
                int i13 = this.b;
                fb9Var.W0 = false;
                if (!fb9Var.X0) {
                    fb9Var.b1 = i13;
                    fb9Var.E();
                    fb9Var.t();
                    break;
                } else {
                    fb9Var.y(true);
                    break;
                }
            case 17:
                me9 me9Var = (me9) this.c;
                int i14 = this.b;
                id6 id6Var = me9Var.e;
                try {
                    if (id6Var.getLayout().getLineForOffset(i14) == 0) {
                        id6Var.getEditableText().insert(i14, "\n");
                        break;
                    }
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
                break;
            case 18:
                ao9 ao9Var = (ao9) this.c;
                int i15 = this.b;
                do9 do9Var = ao9Var.f;
                if (ao9Var.c && do9Var.F != null && do9Var.a != null) {
                    ao9Var.d = true;
                    ao9Var.a.n(false);
                    try {
                        ao9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    bo9 bo9Var = do9Var.F;
                    wl0 wl0Var = do9Var.a;
                    mr9 mr9Var = ((er9) bo9Var).a;
                    mr9Var.r3(false);
                    mr9Var.q3.K(new jr9(mr9Var, wl0Var, i15), ao9Var);
                    break;
                }
                break;
            case 19:
                yw9 yw9Var = (yw9) this.c;
                int i16 = this.b;
                ix9 ix9Var = yw9Var.N;
                if (ix9Var != null && ix9Var.s != (i = ((i16 % 360) + 360) % 360)) {
                    ix9Var.s = i;
                    ix9Var.v();
                    break;
                }
                break;
            case 20:
                int i17 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i17 == 1) {
                        uv7.e().k(uv7.U4, 1, ki6.M0(2131743391, null));
                    } else if (i17 == 2) {
                        uv7.f(k5Var.a).k(uv7.n5, 6);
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
                gka gkaVar = sessionsActivity.a;
                if (gkaVar != null) {
                    gkaVar.f();
                    break;
                }
                break;
            case 22:
                vua vuaVar = (vua) this.c;
                int i18 = this.b;
                xua xuaVar = vuaVar.a;
                if (vuaVar.getUserConfig().o() && xuaVar.e()) {
                    TL_account.inputSimBindDiagnosticEvent a = vuaVar.a(i18 < 0 ? "foreground" : "resume");
                    if (i18 >= 0) {
                        a.background_seconds = Math.min(31536000, i18);
                        a.flags |= 4;
                    }
                    if (vuaVar.currentAccount == ilc.t0) {
                        a.ui_event = "main_shown";
                    }
                    if (!xuaVar.g && xuaVar.e()) {
                        xuaVar.c(a);
                        xuaVar.j();
                        break;
                    }
                }
                break;
            case 23:
                oya oyaVar = (oya) this.c;
                int i19 = this.b;
                za zaVar2 = oyaVar.a;
                if (zaVar2 != null) {
                    zaVar2.j1(new qh((Object) oyaVar, i19, (byte) 19));
                    break;
                }
                break;
            case 24:
                ConnectionsManager.getInstance(((g7b) this.c).a).cancelRequest(this.b, true);
                break;
            case 25:
                ldb ldbVar = (ldb) this.c;
                uv7.f(this.b).k(uv7.v3, Boolean.FALSE);
                ldbVar.i();
                break;
            case 26:
                egb egbVar = (egb) this.c;
                int i20 = this.b;
                ArrayList arrayList = egbVar.g;
                egbVar.u(arrayList);
                s01 s01Var = egbVar.J;
                Collections.sort(arrayList, s01Var);
                ArrayList arrayList2 = egbVar.h;
                egbVar.u(arrayList2);
                Collections.sort(arrayList2, s01Var);
                uv7.f(i20).k(uv7.A5, new Object[0]);
                break;
            case 27:
                zlb zlbVar = (zlb) this.c;
                int i21 = this.b;
                int i22 = zlbVar.c;
                zlbVar.k();
                zlbVar.Y1 = false;
                iib iibVar = zlbVar.L1;
                File file = iibVar.O0;
                if (file != null) {
                    file.delete();
                    iibVar = zlbVar.L1;
                    iibVar.O0 = null;
                }
                zlbVar.W(iibVar, true);
                CharSequence[] charSequenceArr = {zlbVar.d1.getText()};
                ArrayList Y = oj7.s1(i22).m5() ? sy6.d0(i22).Y(charSequenceArr, true, true) : new ArrayList();
                ArrayList Y2 = oj7.s1(i22).m5() ? sy6.d0(i22).Y(new CharSequence[]{zlbVar.L1.C0}, true, true) : new ArrayList();
                iib iibVar2 = zlbVar.L1;
                iibVar2.k = (TextUtils.equals(iibVar2.C0, charSequenceArr[0]) && sy6.M(Y, Y2)) ? false : true;
                zlbVar.L1.C0 = new SpannableString(zlbVar.d1.getText());
                zlbVar.y();
                zlbVar.x();
                iib iibVar3 = zlbVar.L1;
                zlbVar.P1 = (iibVar3 == null || !iibVar3.K) ? 0 : 1;
                zlbVar.L1 = (iib) zlbVar.I1.get(i21);
                zlbVar.N(0, 1);
                zlbVar.M(0, 1);
                zlbVar.e1.b.h3.O(false);
                zlbVar.d1.setText(zlbVar.L1.C0);
                break;
            case 28:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                break;
            default:
                lec lecVar = (lec) this.c;
                int i23 = this.b;
                lecVar.U0();
                lecVar.X1 = i23;
                bec.K0(lecVar.W1);
                lecVar.V0();
                break;
        }
    }

    public /* synthetic */ mi7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
