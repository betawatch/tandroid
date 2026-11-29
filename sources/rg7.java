// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.Log;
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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ rg7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        kf8 kf8Var;
        int i;
        zqc zqcVar;
        byte b = 6;
        byte b2 = 19;
        byte b3 = 2;
        int i2 = 0;
        byte b4 = 1;
        switch (this.a) {
            case 0:
                ((co1) this.c).a(this.b);
                break;
            case 1:
                bo0 bo0Var = (bo0) this.c;
                int i3 = this.b;
                qo7 qo7Var = (qo7) bo0Var.c;
                qo7Var.w0(i3, true);
                if (i3 == 0) {
                    qo7Var.v0();
                    break;
                }
                break;
            case 2:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.c;
                int i4 = this.b;
                notificationsSettingsActivity.W = true;
                notificationsSettingsActivity.c.g(i4);
                break;
            case 3:
                ((ws7) this.c).a(Integer.valueOf(this.b));
                break;
            case 4:
                ((tv7) this.c).G0(this.b);
                break;
            case 5:
                int i5 = this.b;
                qm5 qm5Var = (qm5) this.c;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", aec.h(i5).n);
                qm5Var.getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                break;
            case 6:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i6 = this.b;
                Drawable[] drawableArr = PhotoViewer.e9;
                int i7 = i6 + 1;
                if (i7 < 6 && (kf8Var = photoViewer.f0) != null) {
                    kf8Var.invalidate();
                    hm.d3(new rg7(photoViewer, i7, b), 100L);
                    break;
                }
                break;
            case 7:
                zf8 zf8Var = (zf8) this.c;
                int i8 = this.b;
                xe8 xe8Var = zf8Var.a;
                TextView textView = xe8Var.e;
                tb tbVar = xe8Var.h;
                RadialProgressView radialProgressView = xe8Var.n;
                TextView textView2 = xe8Var.d;
                textView.setVisibility(8);
                xe8Var.f.setVisibility(8);
                LinearLayout linearLayout = xe8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new yf8(zf8Var, null == true ? 1 : 0));
                }
                if (tbVar.getAlpha() == 1.0f) {
                    tbVar.animate().cancel();
                    tbVar.animate().alpha(0.0f).setDuration(150L).setListener(new yf8(zf8Var, b4));
                }
                if (i8 != 2) {
                    if (i8 != 5) {
                        if (i8 != 150) {
                            if (i8 == 100) {
                                textView2.setText(nd6.M0(2131742430, null));
                                break;
                            } else if (i8 != 101) {
                            }
                        }
                        textView2.setText(nd6.M0(2131742431, null));
                        textView.setText(nd6.M0(2131742429, null));
                        textView.setVisibility(0);
                        textView.setOnClickListener(new b97(zf8Var, (byte) 19));
                        break;
                    } else {
                        textView2.setText(nd6.M0(2131742433, null));
                        break;
                    }
                } else {
                    textView2.setText(nd6.M0(2131742432, null));
                    break;
                }
                break;
            case 8:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i9 = this.b;
                RectF rectF = ProfileActivity.e7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder.a.S = nd6.M0(2131746342, null);
                alertDialog$Builder.a.U = nd6.M0(2131746343, null);
                alertDialog$Builder.j(nd6.M0(2131751531, null), new wh(profileActivity, i9, b2));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            case 9:
                ku8 ku8Var = (ku8) this.c;
                int i10 = this.b;
                ku8Var.h.e.getNotificationCenter().n(ku8Var.h.e, op7.s1);
                ProfileActivity profileActivity2 = ku8Var.h.e;
                if (i10 == 2) {
                    profileActivity2.getMessagesController().w4(0L, "PREMIUM_GRACE");
                    m11.u(ku8Var.getContext(), ku8Var.h.e.getMessagesController().m4.w2.f);
                } else {
                    profileActivity2.getMessagesController().w4(0L, i10 == 0 ? "VALIDATE_PHONE_NUMBER" : "VALIDATE_PASSWORD");
                }
                ku8Var.h.e.getNotificationCenter().b(ku8Var.h.e, op7.s1);
                ku8Var.h.e.c4(false, false);
                break;
            case 10:
                d09 d09Var = (d09) this.c;
                int i11 = this.b;
                hm.t1(d09Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = d09Var.a;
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
            case 11:
                PushListenerController.lambda$processRemoteMessage$2(this.b, (TLRPC.TL_updates) this.c);
                break;
            case 12:
                p49 p49Var = (p49) this.c;
                int i12 = this.b;
                p49Var.W0 = false;
                if (p49Var.X0) {
                    p49Var.x(true);
                    break;
                } else {
                    p49Var.b1 = i12;
                    p49Var.D();
                    p49Var.s();
                    break;
                }
            case 13:
                x79 x79Var = (x79) this.c;
                int i13 = this.b;
                n86 n86Var = x79Var.e;
                try {
                    if (n86Var.getLayout().getLineForOffset(i13) == 0) {
                        n86Var.getEditableText().insert(i13, "\n");
                        break;
                    }
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
                break;
            case 14:
                uh9 uh9Var = (uh9) this.c;
                int i14 = this.b;
                xh9 xh9Var = uh9Var.f;
                if (uh9Var.c && xh9Var.F != null && xh9Var.a != null) {
                    uh9Var.d = true;
                    uh9Var.a.n(false);
                    try {
                        uh9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    vh9 vh9Var = xh9Var.F;
                    ml0 ml0Var = xh9Var.a;
                    hl9 hl9Var = ((zk9) vh9Var).a;
                    hl9Var.m3(false);
                    hl9Var.p3.R(new el9(hl9Var, ml0Var, i14), uh9Var);
                    break;
                }
                break;
            case 15:
                rq9 rq9Var = (rq9) this.c;
                int i15 = this.b;
                br9 br9Var = rq9Var.N;
                if (br9Var != null && br9Var.s != (i = ((i15 % 360) + 360) % 360)) {
                    br9Var.s = i;
                    br9Var.v();
                    break;
                }
                break;
            case 16:
                int i16 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i16 == 1) {
                        op7.e().k(op7.S4, 1, nd6.M0(2131743456, null));
                    } else if (i16 == 2) {
                        op7.f(k5Var.a).k(op7.l5, 6);
                    }
                    break;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
                break;
            case 17:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.r0();
                qda qdaVar = sessionsActivity.a;
                if (qdaVar != null) {
                    qdaVar.f();
                    break;
                }
                break;
            case 18:
                ConnectionsManager.getInstance(((e0b) this.c).a).cancelRequest(this.b, true);
                break;
            case 19:
                h6b h6bVar = (h6b) this.c;
                op7.f(this.b).k(op7.t3, Boolean.FALSE);
                h6bVar.i();
                break;
            case 20:
                z8b z8bVar = (z8b) this.c;
                int i17 = this.b;
                ArrayList arrayList = z8bVar.g;
                z8bVar.u(arrayList);
                j01 j01Var = z8bVar.J;
                Collections.sort(arrayList, j01Var);
                ArrayList arrayList2 = z8bVar.h;
                z8bVar.u(arrayList2);
                Collections.sort(arrayList2, j01Var);
                op7.f(i17).k(op7.y5, new Object[0]);
                break;
            case 21:
                seb sebVar = (seb) this.c;
                int i18 = this.b;
                int i19 = sebVar.c;
                sebVar.k();
                sebVar.Y1 = false;
                zab zabVar = sebVar.L1;
                File file = zabVar.O0;
                if (file != null) {
                    file.delete();
                    zabVar = sebVar.L1;
                    zabVar.O0 = null;
                }
                sebVar.W(zabVar, true);
                CharSequence[] charSequenceArr = {sebVar.d1.getText()};
                ArrayList Y = ye7.t1(i19).m5() ? iu6.d0(i19).Y(charSequenceArr, true, true) : new ArrayList();
                ArrayList Y2 = ye7.t1(i19).m5() ? iu6.d0(i19).Y(new CharSequence[]{sebVar.L1.C0}, true, true) : new ArrayList();
                zab zabVar2 = sebVar.L1;
                zabVar2.k = (TextUtils.equals(zabVar2.C0, charSequenceArr[0]) && iu6.M(Y, Y2)) ? false : true;
                sebVar.L1.C0 = new SpannableString(sebVar.d1.getText());
                sebVar.y();
                sebVar.x();
                zab zabVar3 = sebVar.L1;
                sebVar.P1 = (zabVar3 == null || !zabVar3.K) ? 0 : 1;
                sebVar.L1 = (zab) sebVar.I1.get(i18);
                sebVar.N(0, 1);
                sebVar.M(0, 1);
                sebVar.e1.b.g3.O(false);
                sebVar.d1.setText(sebVar.L1.C0);
                break;
            case 22:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                break;
            case 23:
                c7c c7cVar = (c7c) this.c;
                int i20 = this.b;
                c7cVar.a1();
                c7cVar.b2 = i20;
                s6c.P0(c7cVar.a2);
                c7cVar.b1();
                break;
            case 24:
                Utilities.u(this.b + 1, (rfc[]) this.c);
                break;
            case 25:
                ((wlc) this.c).w.A0(this.b);
                break;
            case 26:
                pnc pncVar = (pnc) this.c;
                int i21 = this.b;
                pncVar.G.setSignalBarCount(i21);
                zpc zpcVar = pncVar.w;
                if (i21 <= 1) {
                    if (zpcVar.W != 3) {
                        zpcVar.W = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(zpcVar.I, op7.d4);
                        zpcVar.P = ofInt;
                        ofInt.addUpdateListener(new xpc(zpcVar, b3));
                        zpcVar.P.setDuration(500L);
                        zpcVar.P.start();
                    }
                    pncVar.G.c(true);
                    break;
                } else {
                    if (zpcVar.W != 2) {
                        zpcVar.W = 2;
                        zpcVar.c();
                        ValueAnimator valueAnimator = zpcVar.P;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllUpdateListeners();
                            zpcVar.P.cancel();
                        }
                        ValueAnimator ofInt2 = ValueAnimator.ofInt(zpcVar.I, 0);
                        zpcVar.P = ofInt2;
                        ofInt2.addUpdateListener(new xpc(zpcVar, null == true ? 1 : 0));
                        zpcVar.P.setDuration(500L);
                        zpcVar.P.start();
                    }
                    pncVar.G.c(false);
                    break;
                }
            case 27:
                zqc zqcVar2 = (zqc) this.c;
                int i22 = this.b;
                wqc wqcVar = zqcVar2.a;
                if (zqcVar2.q0) {
                    if (i22 == 0) {
                        String trim = wqcVar.n.trim();
                        if (!trim.isEmpty()) {
                            Log.d("VoiceLive", "Edit: " + trim.length() + " chars → field");
                            c cVar = wqcVar.b;
                            wqcVar.k("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            int i23 = ChatActivityEnterView.f8;
                            chatActivityEnterView.R2(trim, null);
                            break;
                        }
                    } else if (i22 == 1) {
                        String trim2 = wqcVar.n.trim();
                        if (!trim2.isEmpty()) {
                            Log.d("VoiceLive", "Send: " + trim2.length() + " chars as text");
                            c cVar2 = wqcVar.b;
                            wqcVar.k("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            int i24 = ChatActivityEnterView.f8;
                            chatActivityEnterView2.R2(trim2, new ow1(chatActivityEnterView2, (byte) 21));
                            break;
                        }
                    } else if (i22 != 3) {
                        if (i22 != 4) {
                            if (i22 == 5) {
                                c cVar3 = wqcVar.b;
                                if (wqcVar.c == 2) {
                                    cVar3.e();
                                    zv1 zv1Var = cVar3.a.E3;
                                    if (zv1Var != null) {
                                        zv1Var.presentFragment(new rra());
                                        break;
                                    }
                                }
                            } else {
                                RectF rectF2 = zqcVar2.g1;
                                float f = rectF2.left;
                                float f2 = rectF2.top;
                                float f3 = zqcVar2.k1;
                                new RectF(f, f2 + f3, rectF2.right, rectF2.bottom + f3);
                                if (!wqcVar.n.trim().isEmpty() && (zqcVar = wqcVar.h) != null) {
                                    c cVar4 = wqcVar.b;
                                    qqc qqcVar = new qqc(wqcVar, b4);
                                    ChatActivityEnterView chatActivityEnterView3 = cVar4.a;
                                    if (chatActivityEnterView3.E3 != null) {
                                        RectF rectF3 = new RectF();
                                        zqcVar.l(rectF3);
                                        xqc xqcVar = new xqc(zqcVar, zqcVar.getContext(), b4);
                                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                        layoutParams.gravity = 51;
                                        layoutParams.leftMargin = (int) (rectF3.left + zqcVar.getLeft());
                                        layoutParams.topMargin = (int) (rectF3.top + zqcVar.getTop());
                                        xqcVar.setAlpha(0.0f);
                                        chatActivityEnterView3.b2.addView(xqcVar, layoutParams);
                                        xqcVar.post(new pc7((Object) cVar4, (Object) xqcVar, (Object) new tp9(zqcVar, b2), (Object) qqcVar, (Object) zqcVar, (byte) 21));
                                        break;
                                    }
                                }
                            }
                        } else if (wqcVar.h != null && wqcVar.c == 2) {
                            String[] I = DictationAsr.I();
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(nd6.M0(2131744958, null));
                            boolean y = DictationAsr.y();
                            int i25 = y ? 0 : -1;
                            for (int i26 = 0; i26 < I.length; i26++) {
                                arrayList3.add(io3.t(I[i26]));
                                if (!y && i25 < 0 && DictationAsr.A(I[i26])) {
                                    i25 = i26 + 1;
                                }
                            }
                            rqc rqcVar = new rqc(wqcVar, I, b4);
                            c cVar5 = wqcVar.b;
                            zqc zqcVar3 = wqcVar.h;
                            ArrayList x = wqc.x(I, y, rqcVar);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.E3 != null) {
                                RectF rectF4 = new RectF();
                                rectF4.set(zqcVar3.R);
                                if (!rectF4.isEmpty()) {
                                    xqc xqcVar2 = new xqc(zqcVar3, zqcVar3.getContext(), null == true ? 1 : 0);
                                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF4.width(), (int) rectF4.height());
                                    layoutParams2.gravity = 51;
                                    layoutParams2.leftMargin = (int) (rectF4.left + zqcVar3.getLeft());
                                    layoutParams2.topMargin = (int) (rectF4.top + zqcVar3.getTop());
                                    xqcVar2.setAlpha(0.0f);
                                    chatActivityEnterView4.b2.addView(xqcVar2, layoutParams2);
                                    xqcVar2.post(new ru(cVar5, xqcVar2, new p15(zqcVar3), arrayList3, x, i25, rqcVar));
                                    break;
                                }
                            }
                        }
                    } else if (wqcVar.c == 3 && wqcVar.h != null && wqcVar.H != null) {
                        Log.d("VoiceLive", "review: back to the text before the style");
                        wqcVar.n = wqcVar.H;
                        wqcVar.H = null;
                        wqcVar.h.setStyleIcon(null);
                        wqcVar.h.setStyleLabel(null);
                        wqcVar.h.r(wqcVar.n);
                        break;
                    }
                }
                break;
            case 28:
                auc aucVar = (auc) this.c;
                int i27 = this.b;
                hm.c3(new qsc(aucVar, i27, auc.k(aucVar.R, i27), b3));
                break;
            default:
                evc evcVar = (evc) this.c;
                int i28 = this.b;
                if (evcVar.r && !evcVar.y && i28 == evcVar.l0) {
                    evcVar.postDelayed(evcVar.m0, 500L);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ rg7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
