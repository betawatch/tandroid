// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Toast;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.z;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fc1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fc1(b33 b33Var, Context context, hqb hqbVar) {
        this.a = (byte) 27;
        this.b = context;
        this.c = hqbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int b;
        boolean z;
        View view2;
        FrameLayout frameLayout;
        View view3;
        byte b2 = this.a;
        byte b3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                hc1 hc1Var = (hc1) obj2;
                z zVar = (z) obj;
                hx5 hx5Var = hc1Var.X0;
                if (hx5Var != null && hx5Var.G()) {
                    hc1Var.X0.v();
                    hc1Var.X0 = null;
                    return;
                }
                hc1Var.d1.f(true);
                hx5 I = hx5.I(zVar, new d73(), hc1Var.V0);
                hc1Var.X0 = I;
                I.s = (short) 0;
                I.p(13, gl.M(200.0f), ue6.M0(2131743775, null));
                hc1Var.X0.k();
                int[] iArr = hc1Var.c1;
                int length = iArr.length;
                for (int i = 0; i < length; i++) {
                    int i2 = iArr[i];
                    hc1Var.X0.b(0, i2 == 0 ? ue6.M0(2131743776, null) : i2 == Integer.MAX_VALUE ? ue6.M0(2131743774, null) : ue6.G(i2, "Seconds", new Object[0]), new yd((Object) hc1Var, i2, (byte) 10), false);
                    if (hc1Var.b1 == i2) {
                        hc1Var.X0.O();
                    }
                }
                hc1Var.X0.c0();
                return;
            case 1:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                ((yx0) obj2).dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ProfileActivity.Q2(connectedbotstarref.bot_id));
                    return;
                }
                return;
            case 2:
                g00 g00Var = (g00) obj2;
                Runnable runnable = (Runnable) obj;
                uqa uqaVar = (uqa) g00Var.d;
                if (uqaVar.I) {
                    g00Var.w = runnable;
                    uqaVar.a(true);
                    return;
                }
                return;
            case 3:
                wj1 wj1Var = (wj1) obj2;
                w6b w6bVar = (w6b) obj;
                o51 o51Var = wj1Var.A0;
                if (!view.isEnabled() || o51Var.R) {
                    return;
                }
                lj1 lj1Var = wj1Var.G0;
                if (lj1Var == null || !lj1Var.R) {
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    dj1 dj1Var = new dj1(wj1Var, twoStepVerificationActivity, b3);
                    twoStepVerificationActivity.a0 = (byte) 1;
                    twoStepVerificationActivity.c0 = dj1Var;
                    o51Var.setLoading(true);
                    twoStepVerificationActivity.x0(new ej1(wj1Var, w6bVar, twoStepVerificationActivity, b3));
                    return;
                }
                return;
            case 4:
                y01.u((Context) obj2, ((TL_stats.TL_broadcastRevenueTransactionWithdrawal) obj).transaction_url);
                return;
            case 5:
                ((ov1) obj2).K9((String) obj);
                return;
            case 6:
                ((ov1) obj2).L9((hx5) obj);
                return;
            case 7:
                vh2 vh2Var = (vh2) obj2;
                boolean z2 = !vh2Var.b();
                vh2Var.c(z2, true);
                ((AtomicBoolean) obj).set(z2);
                return;
            case 8:
                ov1 ov1Var = (ov1) obj2;
                nv6 mediaDataController = ov1Var.getMediaDataController();
                TLRPC.Document F0 = ((z77) obj).F0();
                if (F0 == null) {
                    mediaDataController.getClass();
                } else {
                    if (mediaDataController.A0.c(F0.id) == null) {
                        if (F0.size > fg7.s1(mediaDataController.currentAccount).l4.a1.f()) {
                            or7.e().k(or7.S4, 4, ue6.a0("TooLargeError", null, 2131743683, new Object[0]), ue6.a0("ErrorRingtoneSizeTooBig", null, 2131751059, Integer.valueOf(fg7.s1(dgc.t0).l4.a1.f() / 1024)));
                        } else {
                            for (int i3 = 0; i3 < F0.attributes.size(); i3++) {
                                TLRPC.DocumentAttribute documentAttribute = F0.attributes.get(i3);
                                if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && documentAttribute.duration > fg7.s1(mediaDataController.currentAccount).l4.b1.f()) {
                                    or7.e().k(or7.S4, 4, ue6.a0("TooLongError", null, 2131743682, new Object[0]), ue6.a0("ErrorRingtoneDurationTooLong", null, 2131751061, Integer.valueOf(fg7.s1(dgc.t0).l4.b1.f())));
                                }
                            }
                            TL_account.saveRingtone saveringtone = new TL_account.saveRingtone();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            saveringtone.id = tL_inputDocument;
                            tL_inputDocument.id = F0.id;
                            tL_inputDocument.file_reference = F0.file_reference;
                            tL_inputDocument.access_hash = F0.access_hash;
                            ConnectionsManager.getInstance(mediaDataController.currentAccount).sendRequest(saveringtone, new vx3(mediaDataController, F0, (byte) 25));
                        }
                    }
                    b3 = 1;
                }
                if (b3 != 0) {
                    ov1Var.i6();
                    UndoView undoView = ov1Var.N3;
                    if (undoView != null) {
                        long j = ov1Var.l6;
                        int i4 = UndoView.j0;
                        undoView.j(83, j, new gx(ov1Var, (byte) 1));
                    }
                }
                ov1Var.M5(true);
                return;
            case 9:
                ((ov1) obj2).Q8((Context) obj);
                return;
            case 10:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                int i5 = ChatActivityEnterView.X7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (atb) obj, chatActivityEnterView.getContext());
                String M0 = ue6.M0(2131754021, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ue6.M0(2131754022, null);
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                alertDialog$Builder.j(ue6.M0(2131751555, null), new tw1(chatActivityEnterView));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 11:
                ((p52) obj2).k0((atb) obj);
                return;
            case 12:
                b82 b82Var = (b82) ((c30) obj2).e;
                utb utbVar = b82Var.L;
                View G = utbVar.G((z72) obj);
                zc9 U = G != null ? utbVar.U(G) : null;
                if (U == null || (b = U.b() - b82Var.F0) < 0 || b >= b82Var.W.length) {
                    return;
                }
                b82Var.s0(b);
                return;
            case 13:
                g92 g92Var = (g92) obj2;
                atb atbVar = (atb) obj;
                ov1 ov1Var2 = g92Var.H;
                if (g92Var.U) {
                    ov1Var2.showDialog(ij.S(g92Var.getContext(), ov1Var2.h, atbVar).a);
                    return;
                }
                c92 c92Var = g92Var.e;
                if (ov1Var2.getParentActivity() != null) {
                    TLRPC.Chat chat = ov1Var2.e;
                    if (chat != null && !ae2.y(13, chat)) {
                        if (!g92Var.a.f || ov1Var2.getParentActivity() == null || ov1Var2.fragmentView == null || ov1Var2.s8 == null) {
                            return;
                        }
                        if (ov1Var2.D2 == null) {
                            kj5 x4 = ov1Var2.x4(310.0f, 1, -1, false);
                            ov1Var2.D2 = x4;
                            x4.d = 4000L;
                        }
                        int i6 = ov1Var2.s8.ttl_period;
                        ov1Var2.D2.u(ue6.a0("AutoDeleteSetInfo", null, 2131753829, i6 > 86400 ? ue6.G(i6 / 86400, "Days", new Object[0]) : i6 >= 3600 ? ue6.G(i6 / 3600, "Hours", new Object[0]) : i6 >= 60 ? ue6.G(i6 / 60, "Minutes", new Object[0]) : ue6.G(i6, "Seconds", new Object[0])));
                        ov1Var2.D2.y(ov1Var2.p1.getTimeItem(), true);
                        return;
                    }
                    TLRPC.ChatFull chatFull = ov1Var2.s8;
                    TLRPC.UserFull userFull = ov1Var2.t8;
                    int i7 = userFull != null ? userFull.ttl_period : chatFull != null ? chatFull.ttl_period : 0;
                    k70 k70Var = new k70(g92Var.getContext(), null, new d92(g92Var, r4), true, 0, g92Var.e0);
                    k70Var.u(i7);
                    e92 e92Var = new e92(g92Var, (ActionBarPopupWindow$ActionBarPopupWindowLayout) k70Var.b);
                    m8[] m8VarArr = {e92Var};
                    e92Var.e = true;
                    e92Var.c = (short) 220;
                    e92Var.setOutsideTouchable(true);
                    m8VarArr[0].setClippingEnabled(true);
                    m8VarArr[0].setAnimationStyle(R.style.PopupContextAnimation);
                    m8VarArr[0].setFocusable(true);
                    ((ActionBarPopupWindow$ActionBarPopupWindowLayout) k70Var.b).measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31));
                    m8VarArr[0].setInputMethodMode(2);
                    m8VarArr[0].getContentView().setFocusableInTouchMode(true);
                    m8VarArr[0].showAtLocation(c92Var, 0, (int) (g92Var.getX() + c92Var.getX()), (int) c92Var.getY());
                    ov1Var2.y6(false, true, 0.2f);
                    return;
                }
                return;
            case 14:
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                j92 j92Var = ((k92) obj2).w;
                if (j92Var != null) {
                    lo0 lo0Var = ((do0) j92Var).a;
                    lo0Var.T1.remove(chat2);
                    lo0Var.a1(true, true);
                    return;
                }
                return;
            case 15:
                ha2 ha2Var = (ha2) obj2;
                Context context = (Context) obj;
                sed sedVar = new sed(context, null);
                ((yx0) sedVar.a).t0 = false;
                LinearLayout i8 = nm9.i(context, 1);
                li5 li5Var = new li5(context, etb.n5, 23, 15, false, null);
                li5Var.setHeight(47);
                li5Var.setText(ue6.M0(2131752190, "ChatHistory"));
                i8.addView(li5Var);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                i8.addView(linearLayout, vxe.o(-1, -2));
                z69[] z69VarArr = new z69[2];
                int i9 = 0;
                for (int i10 = 2; i9 < i10; i10 = 2) {
                    z69 z69Var = new z69(context, true);
                    z69VarArr[i9] = z69Var;
                    z69Var.setTag(Integer.valueOf(i9));
                    cub.R(z69VarArr[i9], etb.L0(false), null, cub.M(etb.i6), null);
                    if (i9 == 0) {
                        z69VarArr[i9].b(ue6.M0(2131752185, "ChatHistoryVisible"), ue6.M0(2131752184, "ChatHistoryVisibleInfo"), true, !ha2Var.K0);
                    } else if (ae2.T(ha2Var.x0)) {
                        z69VarArr[i9].b(ue6.M0(2131752189, "ChatHistoryHidden"), ue6.M0(2131752188, "ChatHistoryHiddenInfo"), false, ha2Var.K0);
                    } else {
                        z69VarArr[i9].b(ue6.M0(2131752189, "ChatHistoryHidden"), ue6.M0(2131752187, "ChatHistoryHiddenInfo2"), false, ha2Var.K0);
                    }
                    linearLayout.addView(z69VarArr[i9], vxe.o(-1, -2));
                    z69VarArr[i9].setOnClickListener(new c0(ha2Var, z69VarArr, sedVar, (byte) 22));
                    i9++;
                }
                yx0 yx0Var = (yx0) sedVar.a;
                yx0Var.N = i8;
                ha2Var.showDialog(yx0Var);
                return;
            case 16:
                ((ha2) obj2).h0((FrameLayout) obj, view);
                return;
            case 17:
                TLRPC.Document document = (TLRPC.Document) obj;
                za2 za2Var = ((ab2) obj2).d;
                if (za2Var != null) {
                    za2Var.b(document);
                    return;
                }
                return;
            case 18:
                TLRPC.Document document2 = (TLRPC.Document) obj;
                za2 za2Var2 = ((n41) obj2).d;
                if (za2Var2 != null) {
                    za2Var2.b(document2);
                    return;
                }
                return;
            case 19:
                ((te2) obj2).h0((sed) obj, view);
                return;
            case 20:
                rf2 rf2Var = (rf2) obj2;
                ov1 ov1Var3 = (ov1) obj;
                if (rf2Var.l1 == null) {
                    rf2Var.dismiss();
                    return;
                }
                rf2Var.l1 = null;
                rf2Var.dismiss();
                dg2.e(rf2Var.a).a(ov1Var3.a(), true, false);
                return;
            case 21:
                gh2 gh2Var = (gh2) obj2;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) obj;
                g51 g51Var = gh2Var.Q1;
                o51 o51Var2 = gh2Var.U1;
                if (o51Var2.R) {
                    return;
                }
                o51Var2.setLoading(true);
                TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                updateconnectedbot.bot = fg7.s1(gh2Var.a).o1(tL_connectedBot.bot_id);
                updateconnectedbot.recipients = g51Var.b();
                ConnectionsManager.getInstance(gh2Var.a).sendRequest(updateconnectedbot, new qn0((Object) gh2Var, (Object) tL_connectedBot, (Object) g51Var.c(), (byte) 19));
                return;
            case 22:
                vn2 vn2Var = (vn2) obj2;
                Context context2 = (Context) obj;
                px pxVar = vn2Var.n1;
                switch (pxVar.a) {
                    case 6:
                        z = pxVar.b;
                        break;
                    default:
                        z = pxVar.b;
                        break;
                }
                if (z) {
                    return;
                }
                px pxVar2 = vn2Var.n1;
                switch (pxVar2.a) {
                    case 6:
                        view2 = (ug8) pxVar2.d;
                        break;
                    default:
                        view2 = (zfb) pxVar2.d;
                        break;
                }
                Bitmap I3 = gl.I3(view2);
                Bitmap createBitmap = Bitmap.createBitmap(I3.getWidth(), I3.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.drawColor(-16777216);
                px pxVar3 = vn2Var.n1;
                switch (pxVar3.a) {
                    case 6:
                        r16 r16Var = ((ug8) pxVar3.d).M0;
                        Matrix matrix = r16Var.getMatrix();
                        canvas.save();
                        canvas.translate(r16Var.getX(), r16Var.getY());
                        canvas.concat(matrix);
                        float width = r16Var.getWidth();
                        Bitmap bitmap = (Bitmap) pxVar3.c;
                        canvas.scale(width / bitmap.getWidth(), r16Var.getHeight() / bitmap.getHeight(), 0.0f, 0.0f);
                        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                        canvas.restore();
                        canvas.drawBitmap(I3, 0.0f, 0.0f, (Paint) null);
                        I3.recycle();
                        ln2 ln2Var = new ln2(vn2Var, context2, createBitmap);
                        px pxVar4 = vn2Var.n1;
                        switch (pxVar4.a) {
                            case 6:
                                frameLayout = ((ug8) pxVar4.d).U0;
                                break;
                            default:
                                frameLayout = ((zfb) pxVar4.d).L0;
                                break;
                        }
                        frameLayout.addView(ln2Var, vxe.c(-1.0f, -1));
                        px pxVar5 = vn2Var.n1;
                        Objects.requireNonNull(pxVar5);
                        ln2Var.setColorListener(new fw(pxVar5, (byte) 7));
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                        duration.setInterpolator(q53.f);
                        duration.addUpdateListener(new ws7(ln2Var, (byte) 14));
                        duration.start();
                        px pxVar6 = vn2Var.n1;
                        switch (pxVar6.a) {
                            case 6:
                                pxVar6.b = true;
                                break;
                            default:
                                pxVar6.b = true;
                                break;
                        }
                        vn2Var.dismiss();
                        return;
                    default:
                        g18 g18Var = ((zfb) pxVar3.d).E0;
                        Matrix matrix2 = g18Var.getMatrix();
                        canvas.save();
                        canvas.translate(g18Var.getX(), g18Var.getY());
                        canvas.concat(matrix2);
                        g18Var.getWidth();
                        throw null;
                }
            case 23:
                ((Runnable) obj).run();
                ((bp2) obj2).dismiss();
                return;
            case 24:
                fv2 fv2Var = (fv2) obj2;
                fv2Var.showDialog((yx0) ij.l(fv2Var.getParentActivity(), ue6.a0(null, null, 2131743318, rgc.l((TLRPC.User) obj)), ue6.M0(2131743319, null), null, new wf2(fv2Var, (byte) 27), null, false, false, fv2Var.r).a);
                return;
            case 25:
                ArrayList arrayList = (ArrayList) obj;
                vx2 vx2Var = ((rx2) obj2).a;
                if (vx2Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList.get(intValue)).intValue() == 0) {
                        tx2 tx2Var = vx2Var.l;
                        Object obj3 = vx2Var.W;
                        if (obj3 == null) {
                            obj3 = vx2Var.Z;
                        }
                        tx2Var.u(obj3, vx2Var.b0, true, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                        tx2 tx2Var2 = vx2Var.l;
                        Object obj4 = vx2Var.W;
                        if (obj4 == null) {
                            obj4 = vx2Var.Z;
                        }
                        tx2Var2.u(obj4, vx2Var.b0, false, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                        nv6 d0 = nv6.d0(vx2Var.r);
                        TLRPC.Document document3 = vx2Var.W;
                        int size = d0.j0.size();
                        int i11 = 0;
                        while (true) {
                            if (i11 < size) {
                                if (((TLRPC.Document) d0.j0.get(i11)).id == document3.id) {
                                    d0.j0.remove(i11);
                                } else {
                                    i11++;
                                }
                            }
                        }
                        TLRPC.TL_messages_saveGif tL_messages_saveGif = new TLRPC.TL_messages_saveGif();
                        TLRPC.TL_inputDocument tL_inputDocument2 = new TLRPC.TL_inputDocument();
                        tL_messages_saveGif.id = tL_inputDocument2;
                        tL_inputDocument2.id = document3.id;
                        tL_inputDocument2.access_hash = document3.access_hash;
                        byte[] bArr = document3.file_reference;
                        tL_inputDocument2.file_reference = bArr;
                        if (bArr == null) {
                            tL_inputDocument2.file_reference = new byte[0];
                        }
                        tL_messages_saveGif.unsave = true;
                        d0.getConnectionsManager().sendRequest(tL_messages_saveGif, new vx3(d0, tL_messages_saveGif, (byte) 24));
                        d0.getMessagesStorage().a.c(new ps6(d0, document3, b3));
                        vx2Var.l.P();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                        nv6.d0(vx2Var.r).c(vx2Var.W, (int) (System.currentTimeMillis() / 1000), true);
                        fg7.s1(vx2Var.r).E4("gif", vx2Var.W);
                        vx2Var.l.P();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                        TLRPC.Document document4 = vx2Var.W;
                        TLRPC.BotInlineResult botInlineResult = vx2Var.Z;
                        Object obj5 = vx2Var.b0;
                        tx2 tx2Var3 = vx2Var.l;
                        ij.I(vx2Var.w, tx2Var3.a(), new nt((Object) tx2Var3, (Object) document4, (Object) botInlineResult, obj5, (byte) 7), vx2Var.c0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 11) {
                        tx2 tx2Var4 = vx2Var.l;
                        Object obj6 = vx2Var.W;
                        if (obj6 == null) {
                            obj6 = vx2Var.Z;
                        }
                        tx2Var4.L(obj6, vx2Var.b0);
                    }
                    vx2Var.d();
                    return;
                }
                return;
            case 26:
                c33 c33Var = (c33) obj2;
                c33Var.Q1 = fg7.s1(c33Var.a).j1(z77.B1((TLRPC.Peer) obj));
                c33Var.dismiss();
                return;
            case 27:
                Context context3 = (Context) obj2;
                gl.g(((hqb) obj).a.getText().toString());
                if (gl.D3()) {
                    Toast.makeText(context3, ue6.M0(2131743834, null), 0).show();
                    return;
                }
                return;
            case 28:
                q63 q63Var = (q63) obj2;
                String str = (String) obj;
                if (q63Var.b == null && (view3 = q63Var.d) != null) {
                    View findFocus = view3.findFocus();
                    if (findFocus instanceof EditText) {
                        q63Var.b = (EditText) findFocus;
                    }
                }
                if (q63Var.b != null) {
                    try {
                        q63Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    EditText editText = q63Var.b;
                    if (editText instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText).v(true, false);
                    }
                    Editable text = q63Var.b.getText();
                    int length2 = q63Var.b.getSelectionEnd() == q63Var.b.length() ? -1 : str.length() + q63Var.b.getSelectionStart();
                    if (q63Var.b.getSelectionStart() == -1 || q63Var.b.getSelectionEnd() == -1) {
                        q63Var.b.setText(str);
                        EditText editText2 = q63Var.b;
                        editText2.setSelection(editText2.length());
                    } else {
                        EditText editText3 = q63Var.b;
                        editText3.setText(text.replace(editText3.getSelectionStart(), q63Var.b.getSelectionEnd(), str));
                        EditText editText4 = q63Var.b;
                        if (length2 == -1) {
                            length2 = editText4.length();
                        }
                        editText4.setSelection(length2);
                    }
                    EditText editText5 = q63Var.b;
                    if (editText5 instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText5).v(false, true);
                        return;
                    }
                    return;
                }
                return;
            default:
                sf3 sf3Var = (sf3) obj2;
                rf3 rf3Var = (rf3) obj;
                sf3Var.N0();
                rf3Var.f = !rf3Var.f;
                rf3Var.j.O1.O(true);
                sf3Var.y0();
                return;
        }
    }

    public /* synthetic */ fc1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
