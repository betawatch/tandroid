// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.webrtc.SurfaceTextureHelper;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ni7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ni7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        di8 di8Var;
        int i;
        ztc ztcVar;
        byte b = 2;
        int i2 = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                ((sa) this.c).a(Integer.valueOf(this.b));
                break;
            case 1:
                ((do1) this.c).a(this.b);
                break;
            case 2:
                yn0 yn0Var = (yn0) this.c;
                int i3 = this.b;
                xq7 xq7Var = (xq7) yn0Var.c;
                xq7Var.S0(i3, true);
                if (i3 == 0) {
                    xq7Var.R0();
                    break;
                }
                break;
            case 3:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.c;
                int i4 = this.b;
                notificationsSettingsActivity.W = true;
                notificationsSettingsActivity.c.g(i4);
                break;
            case 4:
                ((pv7) this.c).a(Integer.valueOf(this.b));
                break;
            case 5:
                ((my7) this.c).A0(this.b);
                break;
            case 6:
                int i5 = this.b;
                ro5 ro5Var = (ro5) this.c;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ygc.h(i5).n);
                ro5Var.getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                break;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i6 = this.b;
                Drawable[] drawableArr = PhotoViewer.e9;
                int i7 = i6 + 1;
                if (i7 < 6 && (di8Var = photoViewer.f0) != null) {
                    di8Var.invalidate();
                    ol.e3(new ni7((Object) photoViewer, i7, (byte) 7), 100L);
                    break;
                }
                break;
            case 8:
                si8 si8Var = (si8) this.c;
                int i8 = this.b;
                qh8 qh8Var = si8Var.a;
                TextView textView = qh8Var.e;
                tb tbVar = qh8Var.h;
                RadialProgressView radialProgressView = qh8Var.n;
                TextView textView2 = qh8Var.d;
                textView.setVisibility(8);
                qh8Var.f.setVisibility(8);
                LinearLayout linearLayout = qh8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new ri8(si8Var, null == true ? 1 : 0));
                }
                if (tbVar.getAlpha() == 1.0f) {
                    tbVar.animate().cancel();
                    tbVar.animate().alpha(0.0f).setDuration(150L).setListener(new ri8(si8Var, b2));
                }
                if (i8 != 2) {
                    if (i8 != 5) {
                        if (i8 != 150) {
                            if (i8 == 100) {
                                textView2.setText(pf6.M0(2131742375, null));
                                break;
                            } else if (i8 != 101) {
                            }
                        }
                        textView2.setText(pf6.M0(2131742376, null));
                        textView.setText(pf6.M0(2131742374, null));
                        textView.setVisibility(0);
                        textView.setOnClickListener(new ov7(si8Var, (byte) 17));
                        break;
                    } else {
                        textView2.setText(pf6.M0(2131742378, null));
                        break;
                    }
                } else {
                    textView2.setText(pf6.M0(2131742377, null));
                    break;
                }
            case 9:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i9 = this.b;
                RectF rectF = ProfileActivity.Z6;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder.a.S = pf6.M0(2131746361, null);
                alertDialog$Builder.a.U = pf6.M0(2131746362, null);
                alertDialog$Builder.j(pf6.M0(2131751555, null), new dh((Object) profileActivity, i9, (byte) 19));
                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            case 10:
                fx8 fx8Var = (fx8) this.c;
                int i10 = this.b;
                fx8Var.h.e.getNotificationCenter().n(fx8Var.h.e, es7.s1);
                ProfileActivity profileActivity2 = fx8Var.h.e;
                if (i10 == 2) {
                    profileActivity2.getMessagesController().u4(0L, "PREMIUM_GRACE");
                    k11.u(fx8Var.getContext(), fx8Var.h.e.getMessagesController().l4.x2.f);
                } else {
                    profileActivity2.getMessagesController().u4(0L, i10 == 0 ? "VALIDATE_PHONE_NUMBER" : "VALIDATE_PASSWORD");
                }
                fx8Var.h.e.getNotificationCenter().b(fx8Var.h.e, es7.s1);
                fx8Var.h.e.Z3(false, false);
                break;
            case 11:
                z29 z29Var = (z29) this.c;
                int i11 = this.b;
                ol.u1(z29Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = z29Var.a;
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
            case 12:
                PushListenerController.lambda$processRemoteMessage$2(this.b, (TLRPC.TL_updates) this.c);
                break;
            case 13:
                k79 k79Var = (k79) this.c;
                int i12 = this.b;
                k79Var.W0 = false;
                if (k79Var.X0) {
                    k79Var.x(true);
                    break;
                } else {
                    k79Var.b1 = i12;
                    k79Var.D();
                    k79Var.s();
                    break;
                }
            case 14:
                ra9 ra9Var = (ra9) this.c;
                int i13 = this.b;
                na6 na6Var = ra9Var.e;
                try {
                    if (na6Var.getLayout().getLineForOffset(i13) == 0) {
                        na6Var.getEditableText().insert(i13, "\n");
                        break;
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
                break;
            case 15:
                nk9 nk9Var = (nk9) this.c;
                int i14 = this.b;
                qk9 qk9Var = nk9Var.f;
                if (nk9Var.c && qk9Var.F != null && qk9Var.a != null) {
                    nk9Var.d = true;
                    nk9Var.a.m(false);
                    try {
                        nk9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ok9 ok9Var = qk9Var.F;
                    jl0 jl0Var = qk9Var.a;
                    yn9 yn9Var = ((qn9) ok9Var).a;
                    yn9Var.r3(false);
                    yn9Var.p3.U(new vn9(yn9Var, jl0Var, i14), nk9Var);
                    break;
                }
                break;
            case 16:
                jt9 jt9Var = (jt9) this.c;
                int i15 = this.b;
                tt9 tt9Var = jt9Var.N;
                if (tt9Var != null && tt9Var.s != (i = ((i15 % 360) + 360) % 360)) {
                    tt9Var.s = i;
                    tt9Var.v();
                    break;
                }
                break;
            case 17:
                int i16 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i16 == 1) {
                        es7.e().k(es7.S4, 1, pf6.M0(2131743474, null));
                    } else if (i16 == 2) {
                        es7.f(k5Var.a).k(es7.l5, 6);
                    }
                    break;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
            case 18:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.r0();
                kga kgaVar = sessionsActivity.a;
                if (kgaVar != null) {
                    kgaVar.f();
                    break;
                }
                break;
            case 19:
                oua ouaVar = (oua) this.c;
                int i17 = this.b;
                wa waVar = ouaVar.a;
                if (waVar != null) {
                    waVar.j1(new dh((Object) ouaVar, i17, (byte) 20));
                    break;
                }
                break;
            case 20:
                ConnectionsManager.getInstance(((c3b) this.c).a).cancelRequest(this.b, true);
                break;
            case 21:
                f9b f9bVar = (f9b) this.c;
                es7.f(this.b).k(es7.t3, Boolean.FALSE);
                f9bVar.i();
                break;
            case 22:
                xbb xbbVar = (xbb) this.c;
                int i18 = this.b;
                ArrayList arrayList = xbbVar.g;
                xbbVar.u(arrayList);
                h01 h01Var = xbbVar.J;
                Collections.sort(arrayList, h01Var);
                ArrayList arrayList2 = xbbVar.h;
                xbbVar.u(arrayList2);
                Collections.sort(arrayList2, h01Var);
                es7.f(i18).k(es7.y5, new Object[0]);
                break;
            case 23:
                ohb ohbVar = (ohb) this.c;
                int i19 = this.b;
                int i20 = ohbVar.c;
                ohbVar.k();
                ohbVar.Y1 = false;
                wdb wdbVar = ohbVar.L1;
                File file = wdbVar.O0;
                if (file != null) {
                    file.delete();
                    wdbVar = ohbVar.L1;
                    wdbVar.O0 = null;
                }
                ohbVar.W(wdbVar, true);
                CharSequence[] charSequenceArr = {ohbVar.d1.getText()};
                ArrayList Y = zg7.s1(i20).k5() ? hw6.d0(i20).Y(charSequenceArr, true, true) : new ArrayList();
                ArrayList Y2 = zg7.s1(i20).k5() ? hw6.d0(i20).Y(new CharSequence[]{ohbVar.L1.C0}, true, true) : new ArrayList();
                wdb wdbVar2 = ohbVar.L1;
                wdbVar2.k = (TextUtils.equals(wdbVar2.C0, charSequenceArr[0]) && hw6.M(Y, Y2)) ? false : true;
                ohbVar.L1.C0 = new SpannableString(ohbVar.d1.getText());
                ohbVar.y();
                ohbVar.x();
                wdb wdbVar3 = ohbVar.L1;
                ohbVar.P1 = (wdbVar3 == null || !wdbVar3.K) ? 0 : 1;
                ohbVar.L1 = (wdb) ohbVar.I1.get(i19);
                ohbVar.N(0, 1);
                ohbVar.M(0, 1);
                ohbVar.e1.b.g3.O(false);
                ohbVar.d1.setText(ohbVar.L1.C0);
                break;
            case 24:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                break;
            case 25:
                z9c z9cVar = (z9c) this.c;
                int i21 = this.b;
                z9cVar.U0();
                z9cVar.X1 = i21;
                p9c.J0(z9cVar.W1);
                z9cVar.V0();
                break;
            case 26:
                Utilities.u(this.b + 1, (qic[]) this.c);
                break;
            case 27:
                ((voc) this.c).w.C0(this.b);
                break;
            case 28:
                qqc qqcVar = (qqc) this.c;
                int i22 = this.b;
                qqcVar.G.setSignalBarCount(i22);
                zsc zscVar = qqcVar.w;
                if (i22 <= 1) {
                    if (zscVar.W != 3) {
                        zscVar.W = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(zscVar.I, es7.d4);
                        zscVar.P = ofInt;
                        ofInt.addUpdateListener(new xsc(zscVar, b));
                        zscVar.P.setDuration(500L);
                        zscVar.P.start();
                    }
                    qqcVar.G.c(true);
                    break;
                } else {
                    if (zscVar.W != 2) {
                        zscVar.W = 2;
                        zscVar.c();
                        ValueAnimator valueAnimator = zscVar.P;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllUpdateListeners();
                            zscVar.P.cancel();
                        }
                        ValueAnimator ofInt2 = ValueAnimator.ofInt(zscVar.I, 0);
                        zscVar.P = ofInt2;
                        ofInt2.addUpdateListener(new xsc(zscVar, null == true ? 1 : 0));
                        zscVar.P.setDuration(500L);
                        zscVar.P.start();
                    }
                    qqcVar.G.c(false);
                    break;
                }
            default:
                ztc ztcVar2 = (ztc) this.c;
                int i23 = this.b;
                wtc wtcVar = ztcVar2.a;
                if (ztcVar2.s0) {
                    if (i23 == 0) {
                        String trim = wtcVar.n.trim();
                        if (!trim.isEmpty()) {
                            ve4.b("VoiceLive: Edit: " + trim.length() + " chars → field");
                            c cVar = wtcVar.b;
                            wtcVar.k("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            int i24 = ChatActivityEnterView.Y7;
                            chatActivityEnterView.M2(trim, null);
                            break;
                        }
                    } else if (i23 == 1) {
                        String trim2 = wtcVar.n.trim();
                        if (!trim2.isEmpty()) {
                            ve4.b("VoiceLive: Send: " + trim2.length() + " chars as text");
                            c cVar2 = wtcVar.b;
                            wtcVar.k("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            int i25 = ChatActivityEnterView.Y7;
                            chatActivityEnterView2.M2(trim2, new ow1(chatActivityEnterView2, (byte) 21));
                            break;
                        }
                    } else if (i23 != 3) {
                        if (i23 != 4) {
                            if (i23 == 5) {
                                c cVar3 = wtcVar.b;
                                if (wtcVar.c == 2) {
                                    cVar3.e();
                                    bw1 bw1Var = cVar3.a.E3;
                                    if (bw1Var != null) {
                                        bw1Var.presentFragment(new oua());
                                        break;
                                    }
                                }
                            } else {
                                RectF rectF2 = ztcVar2.i1;
                                float f = rectF2.left;
                                float f2 = rectF2.top;
                                float f3 = ztcVar2.m1;
                                new RectF(f, f2 + f3, rectF2.right, rectF2.bottom + f3);
                                if (!wtcVar.n.trim().isEmpty() && (ztcVar = wtcVar.h) != null) {
                                    c cVar4 = wtcVar.b;
                                    qtc qtcVar = new qtc(wtcVar, b2);
                                    ChatActivityEnterView chatActivityEnterView3 = cVar4.a;
                                    if (chatActivityEnterView3.E3 != null) {
                                        RectF rectF3 = new RectF();
                                        ztcVar.l(rectF3);
                                        xtc xtcVar = new xtc(ztcVar, ztcVar.getContext(), b2);
                                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                        layoutParams.gravity = 51;
                                        layoutParams.leftMargin = (int) (rectF3.left + ztcVar.getLeft());
                                        layoutParams.topMargin = (int) (rectF3.top + ztcVar.getTop());
                                        xtcVar.setAlpha(0.0f);
                                        chatActivityEnterView3.b2.addView(xtcVar, layoutParams);
                                        xtcVar.post(new pe7((Object) cVar4, (Object) xtcVar, (Object) new ls9((Object) ztcVar, (byte) 18), (Object) qtcVar, (Object) ztcVar, (byte) 21));
                                        break;
                                    }
                                }
                            }
                        } else if (wtcVar.h != null && wtcVar.c == 2) {
                            String[] L = DictationAsr.L();
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(pf6.M0(2131744977, null));
                            boolean y = DictationAsr.y();
                            int i26 = y ? 0 : -1;
                            for (int i27 = 0; i27 < L.length; i27++) {
                                arrayList3.add(cp3.t(L[i27]));
                                if (!y && i26 < 0 && DictationAsr.C(L[i27])) {
                                    i26 = i27 + 1;
                                }
                            }
                            rtc rtcVar = new rtc(wtcVar, L, b2);
                            c cVar5 = wtcVar.b;
                            ztc ztcVar3 = wtcVar.h;
                            ArrayList w = wtc.w(L, y, rtcVar);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.E3 != null) {
                                RectF rectF4 = new RectF();
                                rectF4.set(ztcVar3.T);
                                if (!rectF4.isEmpty()) {
                                    xtc xtcVar2 = new xtc(ztcVar3, ztcVar3.getContext(), null == true ? 1 : 0);
                                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF4.width(), (int) rectF4.height());
                                    layoutParams2.gravity = 51;
                                    layoutParams2.leftMargin = (int) (rectF4.left + ztcVar3.getLeft());
                                    layoutParams2.topMargin = (int) (rectF4.top + ztcVar3.getTop());
                                    xtcVar2.setAlpha(0.0f);
                                    chatActivityEnterView4.b2.addView(xtcVar2, layoutParams2);
                                    xtcVar2.post(new du(cVar5, xtcVar2, new uu2(ztcVar3), arrayList3, w, i26, rtcVar));
                                    break;
                                }
                            }
                        }
                    } else if (wtcVar.c == 3 && wtcVar.h != null && wtcVar.H != null) {
                        ve4.b("VoiceLive: review: back to the text before the style");
                        wtcVar.n = wtcVar.H;
                        wtcVar.H = null;
                        wtcVar.h.setStyleIcon(null);
                        wtcVar.h.setStyleLabel(null);
                        wtcVar.h.r(wtcVar.n);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ni7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
