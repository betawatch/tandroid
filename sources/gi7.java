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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gi7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gi7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        ql8 ql8Var;
        int i;
        int i2 = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                int i3 = this.b;
                TL_account.TL_webBrowserSettings tL_webBrowserSettings = (TL_account.TL_webBrowserSettings) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase = wl7.a0(i3).b;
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
                    zf4.g(e, true);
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
                jt7 jt7Var = (jt7) ko0Var.c;
                jt7Var.b[i4].z = true;
                jt7Var.t1(i4, true);
                if (i4 == 0) {
                    jt7Var.s1();
                    break;
                }
                break;
            case 4:
                bu7.a(this.b, (TL_feed.FeedSettings) this.c);
                break;
            case 5:
                iu7 iu7Var = (iu7) this.c;
                iu7Var.H = this.b;
                za zaVar = iu7Var.a;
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
                ((uy7) this.c).a(Integer.valueOf(this.b));
                break;
            case 8:
                ((x18) this.c).A0(this.b);
                break;
            case 9:
                int i6 = this.b;
                dr5 dr5Var = (dr5) this.c;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", wkc.h(i6).n);
                dr5Var.getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                break;
            case 10:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i7 = this.b;
                Drawable[] drawableArr = PhotoViewer.f9;
                int i8 = i7 + 1;
                if (i8 < 6 && (ql8Var = photoViewer.f0) != null) {
                    ql8Var.invalidate();
                    bm.g3(new gi7((Object) photoViewer, i8, (byte) 10), 100L);
                    break;
                }
                break;
            case 11:
                fm8 fm8Var = (fm8) this.c;
                int i9 = this.b;
                cl8 cl8Var = fm8Var.a;
                TextView textView = cl8Var.e;
                wb wbVar = cl8Var.h;
                RadialProgressView radialProgressView = cl8Var.n;
                TextView textView2 = cl8Var.d;
                textView.setVisibility(8);
                cl8Var.f.setVisibility(8);
                LinearLayout linearLayout = cl8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new em8(fm8Var, null == true ? 1 : 0));
                }
                if (wbVar.getAlpha() == 1.0f) {
                    wbVar.animate().cancel();
                    wbVar.animate().alpha(0.0f).setDuration(150L).setListener(new em8(fm8Var, b));
                }
                if (i9 == 2) {
                    textView2.setText(fi6.M0(2131742290, null));
                    break;
                } else if (i9 == 5) {
                    textView2.setText(fi6.M0(2131742291, null));
                    break;
                } else {
                    if (i9 != 150) {
                        if (i9 == 100) {
                            textView2.setText(fi6.M0(2131742288, null));
                            break;
                        } else if (i9 != 101) {
                        }
                    }
                    textView2.setText(fi6.M0(2131742289, null));
                    textView.setText(fi6.M0(2131742287, null));
                    textView.setVisibility(0);
                    textView.setOnClickListener(new zb7(fm8Var, (byte) 21));
                    break;
                }
                break;
            case 12:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i10 = this.b;
                RectF rectF = ProfileActivity.s7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder.a.S = fi6.M0(2131746289, null);
                alertDialog$Builder.a.U = fi6.M0(2131746290, null);
                alertDialog$Builder.j(fi6.M0(2131751557, null), new qh((Object) profileActivity, i10, (byte) 18));
                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            case 13:
                u09 u09Var = (u09) this.c;
                int i11 = this.b;
                u09Var.h.f.getNotificationCenter().n(u09Var.h.f, ov7.u1);
                ProfileActivity profileActivity2 = u09Var.h.f;
                if (i11 == 2) {
                    profileActivity2.getMessagesController().w4(0L, "PREMIUM_GRACE");
                    v11.u(u09Var.getContext(), u09Var.h.f.getMessagesController().n4.x2.f);
                } else {
                    profileActivity2.getMessagesController().w4(0L, i11 == 0 ? "VALIDATE_PHONE_NUMBER" : "VALIDATE_PASSWORD");
                }
                u09Var.h.f.getNotificationCenter().b(u09Var.h.f, ov7.u1);
                u09Var.h.f.k4(false, false);
                break;
            case 14:
                q69 q69Var = (q69) this.c;
                int i12 = this.b;
                bm.w1(q69Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = q69Var.a;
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
                za9 za9Var = (za9) this.c;
                int i13 = this.b;
                za9Var.W0 = false;
                if (!za9Var.X0) {
                    za9Var.b1 = i13;
                    za9Var.E();
                    za9Var.t();
                    break;
                } else {
                    za9Var.y(true);
                    break;
                }
            case 17:
                ge9 ge9Var = (ge9) this.c;
                int i14 = this.b;
                dd6 dd6Var = ge9Var.e;
                try {
                    if (dd6Var.getLayout().getLineForOffset(i14) == 0) {
                        dd6Var.getEditableText().insert(i14, "\n");
                        break;
                    }
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
                break;
            case 18:
                un9 un9Var = (un9) this.c;
                int i15 = this.b;
                xn9 xn9Var = un9Var.f;
                if (un9Var.c && xn9Var.F != null && xn9Var.a != null) {
                    un9Var.d = true;
                    un9Var.a.n(false);
                    try {
                        un9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    vn9 vn9Var = xn9Var.F;
                    wl0 wl0Var = xn9Var.a;
                    gr9 gr9Var = ((yq9) vn9Var).a;
                    gr9Var.r3(false);
                    gr9Var.q3.K(new dr9(gr9Var, wl0Var, i15), un9Var);
                    break;
                }
                break;
            case 19:
                sw9 sw9Var = (sw9) this.c;
                int i16 = this.b;
                cx9 cx9Var = sw9Var.N;
                if (cx9Var != null && cx9Var.s != (i = ((i16 % 360) + 360) % 360)) {
                    cx9Var.s = i;
                    cx9Var.v();
                    break;
                }
                break;
            case 20:
                int i17 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i17 == 1) {
                        ov7.e().k(ov7.U4, 1, fi6.M0(2131743391, null));
                    } else if (i17 == 2) {
                        ov7.f(k5Var.a).k(ov7.n5, 6);
                    }
                    break;
                } catch (Exception e3) {
                    zf4.g(e3, true);
                    return;
                }
            case 21:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.s0();
                aka akaVar = sessionsActivity.a;
                if (akaVar != null) {
                    akaVar.f();
                    break;
                }
                break;
            case 22:
                pua puaVar = (pua) this.c;
                int i18 = this.b;
                rua ruaVar = puaVar.a;
                if (puaVar.getUserConfig().o() && ruaVar.e()) {
                    TL_account.inputSimBindDiagnosticEvent a = puaVar.a(i18 < 0 ? "foreground" : "resume");
                    if (i18 >= 0) {
                        a.background_seconds = Math.min(31536000, i18);
                        a.flags |= 4;
                    }
                    if (puaVar.currentAccount == wkc.t0) {
                        a.ui_event = "main_shown";
                    }
                    if (!ruaVar.g && ruaVar.e()) {
                        ruaVar.c(a);
                        ruaVar.j();
                        break;
                    }
                }
                break;
            case 23:
                iya iyaVar = (iya) this.c;
                int i19 = this.b;
                za zaVar2 = iyaVar.a;
                if (zaVar2 != null) {
                    zaVar2.j1(new qh((Object) iyaVar, i19, (byte) 19));
                    break;
                }
                break;
            case 24:
                ConnectionsManager.getInstance(((a7b) this.c).a).cancelRequest(this.b, true);
                break;
            case 25:
                fdb fdbVar = (fdb) this.c;
                ov7.f(this.b).k(ov7.v3, Boolean.FALSE);
                fdbVar.i();
                break;
            case 26:
                yfb yfbVar = (yfb) this.c;
                int i20 = this.b;
                ArrayList arrayList = yfbVar.g;
                yfbVar.u(arrayList);
                s01 s01Var = yfbVar.J;
                Collections.sort(arrayList, s01Var);
                ArrayList arrayList2 = yfbVar.h;
                yfbVar.u(arrayList2);
                Collections.sort(arrayList2, s01Var);
                ov7.f(i20).k(ov7.A5, new Object[0]);
                break;
            case 27:
                nlb nlbVar = (nlb) this.c;
                int i21 = this.b;
                int i22 = nlbVar.c;
                nlbVar.k();
                nlbVar.Y1 = false;
                whb whbVar = nlbVar.L1;
                File file = whbVar.O0;
                if (file != null) {
                    file.delete();
                    whbVar = nlbVar.L1;
                    whbVar.O0 = null;
                }
                nlbVar.W(whbVar, true);
                CharSequence[] charSequenceArr = {nlbVar.d1.getText()};
                ArrayList Y = ij7.s1(i22).m5() ? my6.d0(i22).Y(charSequenceArr, true, true) : new ArrayList();
                ArrayList Y2 = ij7.s1(i22).m5() ? my6.d0(i22).Y(new CharSequence[]{nlbVar.L1.C0}, true, true) : new ArrayList();
                whb whbVar2 = nlbVar.L1;
                whbVar2.k = (TextUtils.equals(whbVar2.C0, charSequenceArr[0]) && my6.M(Y, Y2)) ? false : true;
                nlbVar.L1.C0 = new SpannableString(nlbVar.d1.getText());
                nlbVar.y();
                nlbVar.x();
                whb whbVar3 = nlbVar.L1;
                nlbVar.P1 = (whbVar3 == null || !whbVar3.K) ? 0 : 1;
                nlbVar.L1 = (whb) nlbVar.I1.get(i21);
                nlbVar.N(0, 1);
                nlbVar.M(0, 1);
                nlbVar.e1.b.h3.O(false);
                nlbVar.d1.setText(nlbVar.L1.C0);
                break;
            case 28:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                break;
            default:
                aec aecVar = (aec) this.c;
                int i23 = this.b;
                aecVar.U0();
                aecVar.X1 = i23;
                qdc.K0(aecVar.W1);
                aecVar.V0();
                break;
        }
    }

    public /* synthetic */ gi7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
