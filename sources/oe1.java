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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oe1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ oe1(o63 o63Var, Context context, ind indVar) {
        this.a = (byte) 27;
        this.b = context;
        this.c = indVar;
    }

    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v5, types: [bqd, drd] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int b;
        boolean z;
        View view2;
        FrameLayout frameLayout;
        View view3;
        byte b2 = this.a;
        byte b3 = 11;
        int i = 2;
        ?? r10 = 0;
        byte b4 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                qe1 qe1Var = (qe1) obj2;
                z zVar = (z) obj;
                w66 w66Var = qe1Var.a1;
                if (w66Var != null && w66Var.G()) {
                    qe1Var.a1.v();
                    qe1Var.a1 = null;
                    return;
                }
                qe1Var.g1.f(true);
                w66 I = w66.I(zVar, new ta3(), qe1Var.Y0);
                qe1Var.a1 = I;
                I.s = (short) 0;
                I.p(13, an.M(200.0f), oo6.M0(2131743582, null));
                qe1Var.a1.k();
                int[] iArr = qe1Var.f1;
                int length = iArr.length;
                for (int i2 = 0; i2 < length; i2++) {
                    int i3 = iArr[i2];
                    qe1Var.a1.b(0, i3 == 0 ? oo6.M0(2131743583, null) : i3 == Integer.MAX_VALUE ? oo6.M0(2131743581, null) : oo6.G(i3, "Seconds", new Object[0]), new bf(qe1Var, i3, b3), false);
                    if (qe1Var.e1 == i3) {
                        qe1Var.a1.O();
                    }
                }
                qe1Var.a1.c0();
                return;
            case 1:
                c1c c1cVar = (c1c) obj;
                ((d01) obj2).dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(ProfileActivity.m3(c1cVar.bot_id));
                    return;
                }
                return;
            case 2:
                i20 i20Var = (i20) obj2;
                Runnable runnable = (Runnable) obj;
                x3b x3bVar = (x3b) i20Var.d;
                if (x3bVar.L) {
                    i20Var.w = runnable;
                    x3bVar.a(true);
                    return;
                }
                return;
            case 3:
                im1 im1Var = (im1) obj2;
                fkb fkbVar = (fkb) obj;
                y71 y71Var = im1Var.D0;
                if (!view.isEnabled() || y71Var.U) {
                    return;
                }
                xl1 xl1Var = im1Var.J0;
                if (xl1Var == null || !xl1Var.U) {
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    pl1 pl1Var = new pl1(im1Var, twoStepVerificationActivity, b4);
                    twoStepVerificationActivity.c0 = (byte) 1;
                    twoStepVerificationActivity.e0 = pl1Var;
                    y71Var.setLoading(true);
                    twoStepVerificationActivity.F0(new ql1(im1Var, fkbVar, twoStepVerificationActivity, b4));
                    return;
                }
                return;
            case 4:
                f31.u((Context) obj2, ((TL_stats.TL_broadcastRevenueTransactionWithdrawal) obj).transaction_url);
                return;
            case 5:
                ((qx1) obj2).V9((String) obj);
                return;
            case 6:
                ((qx1) obj2).W9((w66) obj);
                return;
            case 7:
                zk2 zk2Var = (zk2) obj2;
                boolean z2 = !zk2Var.b();
                zk2Var.c(z2, true);
                ((AtomicBoolean) obj).set(z2);
                return;
            case 8:
                qx1 qx1Var = (qx1) obj2;
                c57 mediaDataController = qx1Var.getMediaDataController();
                TLRPC.Document I0 = ((hh7) obj).I0();
                if (I0 == null) {
                    mediaDataController.getClass();
                } else {
                    if (mediaDataController.D0.c(I0.id) == null) {
                        if (I0.size > wp7.w1(mediaDataController.currentAccount).r4.h1.f()) {
                            q28.e().k(q28.Y4, 4, oo6.a0("TooLargeError", null, 2131743490, new Object[0]), oo6.a0("ErrorRingtoneSizeTooBig", null, 2131751025, Integer.valueOf(wp7.w1(aee.w0).r4.h1.f() / 1024)));
                        } else {
                            for (int i4 = 0; i4 < I0.attributes.size(); i4++) {
                                TLRPC.DocumentAttribute documentAttribute = I0.attributes.get(i4);
                                if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && documentAttribute.duration > wp7.w1(mediaDataController.currentAccount).r4.i1.f()) {
                                    q28.e().k(q28.Y4, 4, oo6.a0("TooLongError", null, 2131743489, new Object[0]), oo6.a0("ErrorRingtoneDurationTooLong", null, 2131751027, Integer.valueOf(wp7.w1(aee.w0).r4.i1.f())));
                                }
                            }
                            psc pscVar = new psc();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            pscVar.id = tL_inputDocument;
                            tL_inputDocument.id = I0.id;
                            tL_inputDocument.file_reference = I0.file_reference;
                            tL_inputDocument.access_hash = I0.access_hash;
                            ConnectionsManager.getInstance(mediaDataController.currentAccount).sendRequest(pscVar, new k34(mediaDataController, I0, (byte) 26));
                        }
                    }
                    b4 = 1;
                }
                if (b4 != 0) {
                    qx1Var.o6();
                    UndoView undoView = qx1Var.R3;
                    if (undoView != null) {
                        long j = qx1Var.q6;
                        int i5 = UndoView.m0;
                        undoView.j(83, j, new fz(qx1Var, (byte) 1));
                    }
                }
                qx1Var.T5(true);
                return;
            case 9:
                ((qx1) obj2).b9((Context) obj);
                return;
            case 10:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                float f = ChatActivityEnterView.s9;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (bqd) obj, chatActivityEnterView.getContext());
                String M0 = oo6.M0(2131753989, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = oo6.M0(2131753990, null);
                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                alertDialog$Builder.j(oo6.M0(2131751521, null), new bz1(chatActivityEnterView));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 11:
                ((z72) obj2).l0((bqd) obj);
                return;
            case 12:
                na2 na2Var = (na2) ((la2) obj2).e;
                vqd vqdVar = na2Var.O;
                View I2 = vqdVar.I((ka2) obj);
                qo9 W = I2 == null ? null : vqdVar.W(I2);
                if (W == null || (b = W.b() - na2Var.I0) < 0 || b >= na2Var.c0.length) {
                    return;
                }
                na2Var.t0(b);
                return;
            case 13:
                vb2 vb2Var = (vb2) obj2;
                bqd bqdVar = (bqd) obj;
                qx1 qx1Var2 = vb2Var.K;
                if (vb2Var.a0) {
                    qx1Var2.showDialog(dl.S(vb2Var.getContext(), qx1Var2.h, bqdVar).a);
                    return;
                }
                rb2 rb2Var = vb2Var.e;
                if (qx1Var2.getParentActivity() != null) {
                    TLRPC.Chat chat = qx1Var2.e;
                    if (chat != null && !xg2.y(13, chat)) {
                        if (!vb2Var.a.f || qx1Var2.getParentActivity() == null || qx1Var2.fragmentView == null || qx1Var2.y8 == null) {
                            return;
                        }
                        if (qx1Var2.H2 == null) {
                            ls5 D4 = qx1Var2.D4(310.0f, 1, -1, false);
                            qx1Var2.H2 = D4;
                            D4.d = 4000L;
                        }
                        int i6 = qx1Var2.y8.ttl_period;
                        qx1Var2.H2.v(oo6.a0("AutoDeleteSetInfo", null, 2131753798, i6 > 86400 ? oo6.G(i6 / 86400, "Days", new Object[0]) : i6 >= 3600 ? oo6.G(i6 / 3600, "Hours", new Object[0]) : i6 >= 60 ? oo6.G(i6 / 60, "Minutes", new Object[0]) : oo6.G(i6, "Seconds", new Object[0])));
                        qx1Var2.H2.A(qx1Var2.t1.getTimeItem(), true);
                        return;
                    }
                    TLRPC.ChatFull chatFull = qx1Var2.y8;
                    TLRPC.UserFull userFull = qx1Var2.z8;
                    int i7 = userFull != null ? userFull.ttl_period : chatFull != null ? chatFull.ttl_period : 0;
                    s90 s90Var = new s90(vb2Var.getContext(), null, new sb2(vb2Var, r4), true, 0, vb2Var.h0);
                    s90Var.u(i7);
                    tb2 tb2Var = new tb2(vb2Var, (ActionBarPopupWindow$ActionBarPopupWindowLayout) s90Var.b);
                    o8[] o8VarArr = {tb2Var};
                    tb2Var.e = true;
                    tb2Var.c = (short) 220;
                    tb2Var.setOutsideTouchable(true);
                    o8VarArr[0].setClippingEnabled(true);
                    o8VarArr[0].setAnimationStyle(R.style.PopupContextAnimation);
                    o8VarArr[0].setFocusable(true);
                    ((ActionBarPopupWindow$ActionBarPopupWindowLayout) s90Var.b).measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31));
                    o8VarArr[0].setInputMethodMode(2);
                    o8VarArr[0].getContentView().setFocusableInTouchMode(true);
                    o8VarArr[0].showAtLocation(rb2Var, 0, (int) (vb2Var.getX() + rb2Var.getX()), (int) rb2Var.getY());
                    qx1Var2.F6(false, true, 0.2f);
                    return;
                }
                return;
            case 14:
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                bc2 bc2Var = ((cc2) obj2).w;
                if (bc2Var != null) {
                    vq0 vq0Var = ((nq0) bc2Var).a;
                    vq0Var.W1.remove(chat2);
                    vq0Var.b1(true, true);
                    return;
                }
                return;
            case 15:
                bd2 bd2Var = (bd2) obj2;
                Context context = (Context) obj;
                xef xefVar = new xef(context, (bqd) null);
                Object obj3 = xefVar.b;
                ((d01) obj3).w0 = false;
                LinearLayout j2 = dd9.j(context, 1);
                mr5 mr5Var = new mr5(context, fqd.h5, 23, 15, false, null);
                mr5Var.setHeight(47);
                mr5Var.setText(oo6.M0(2131752157, "ChatHistory"));
                j2.addView(mr5Var);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                j2.addView(linearLayout, hyg.o(-1, -2));
                wi9[] wi9VarArr = new wi9[2];
                int i8 = 0;
                while (i8 < i) {
                    wi9 wi9Var = new wi9(context, true);
                    wi9VarArr[i8] = wi9Var;
                    wi9Var.setTag(Integer.valueOf(i8));
                    hrd.R(wi9VarArr[i8], fqd.L0(false), r10, hrd.M(fqd.c6), r10);
                    if (i8 == 0) {
                        wi9VarArr[i8].b(oo6.M0(2131752152, "ChatHistoryVisible"), oo6.M0(2131752151, "ChatHistoryVisibleInfo"), true, !bd2Var.O0);
                    } else if (xg2.T(bd2Var.B0)) {
                        wi9VarArr[i8].b(oo6.M0(2131752156, "ChatHistoryHidden"), oo6.M0(2131752155, "ChatHistoryHiddenInfo"), false, bd2Var.O0);
                    } else {
                        wi9VarArr[i8].b(oo6.M0(2131752156, "ChatHistoryHidden"), oo6.M0(2131752154, "ChatHistoryHiddenInfo2"), false, bd2Var.O0);
                    }
                    linearLayout.addView(wi9VarArr[i8], hyg.o(-1, -2));
                    wi9VarArr[i8].setOnClickListener(new b0(bd2Var, wi9VarArr, xefVar, (byte) 22));
                    i8++;
                    i = 2;
                    r10 = 0;
                }
                d01 d01Var = (d01) obj3;
                d01Var.Q = j2;
                bd2Var.showDialog(d01Var);
                return;
            case 16:
                ((bd2) obj2).p0((FrameLayout) obj, view);
                return;
            case 17:
                TLRPC.Document document = (TLRPC.Document) obj;
                td2 td2Var = ((ud2) obj2).d;
                if (td2Var != null) {
                    td2Var.a(document);
                    return;
                }
                return;
            case 18:
                TLRPC.Document document2 = (TLRPC.Document) obj;
                td2 td2Var2 = ((u61) obj2).d;
                if (td2Var2 != null) {
                    td2Var2.a(document2);
                    return;
                }
                return;
            case 19:
                ((th2) obj2).p0((xef) obj, view);
                return;
            case 20:
                si2 si2Var = (si2) obj2;
                qx1 qx1Var3 = (qx1) obj;
                if (si2Var.o1 == null) {
                    si2Var.dismiss();
                    return;
                }
                si2Var.o1 = null;
                si2Var.dismiss();
                ej2.e(si2Var.a).a(qx1Var3.a(), true, false);
                return;
            case 21:
                kk2 kk2Var = (kk2) obj2;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) obj;
                n71 n71Var = kk2Var.T1;
                y71 y71Var2 = kk2Var.X1;
                if (y71Var2.U) {
                    return;
                }
                y71Var2.setLoading(true);
                stc stcVar = new stc();
                stcVar.bot = wp7.w1(kk2Var.a).s1(tL_connectedBot.bot_id);
                stcVar.recipients = n71Var.b();
                ConnectionsManager.getInstance(kk2Var.a).sendRequest(stcVar, new aq0((Object) kk2Var, (Object) tL_connectedBot, (Object) n71Var.c(), (byte) 19));
                return;
            case 22:
                dr2 dr2Var = (dr2) obj2;
                Context context2 = (Context) obj;
                rz rzVar = dr2Var.q1;
                switch (rzVar.a) {
                    case 6:
                        z = rzVar.b;
                        break;
                    default:
                        z = rzVar.b;
                        break;
                }
                if (z) {
                    return;
                }
                rz rzVar2 = dr2Var.q1;
                switch (rzVar2.a) {
                    case 6:
                        view2 = (bs8) rzVar2.d;
                        break;
                    default:
                        view2 = (rtb) rzVar2.d;
                        break;
                }
                Bitmap M3 = an.M3(view2);
                Bitmap createBitmap = Bitmap.createBitmap(M3.getWidth(), M3.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.drawColor(-16777216);
                rz rzVar3 = dr2Var.q1;
                switch (rzVar3.a) {
                    case 6:
                        ib6 ib6Var = ((bs8) rzVar3.d).A0;
                        Matrix matrix = ib6Var.getMatrix();
                        canvas.save();
                        canvas.translate(ib6Var.getX(), ib6Var.getY());
                        canvas.concat(matrix);
                        float width = ib6Var.getWidth();
                        Bitmap bitmap = (Bitmap) rzVar3.c;
                        canvas.scale(width / bitmap.getWidth(), ib6Var.getHeight() / bitmap.getHeight(), 0.0f, 0.0f);
                        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                        canvas.restore();
                        canvas.drawBitmap(M3, 0.0f, 0.0f, (Paint) null);
                        M3.recycle();
                        sq2 sq2Var = new sq2(dr2Var, context2, createBitmap);
                        rz rzVar4 = dr2Var.q1;
                        switch (rzVar4.a) {
                            case 6:
                                frameLayout = ((bs8) rzVar4.d).I0;
                                break;
                            default:
                                frameLayout = ((rtb) rzVar4.d).z0;
                                break;
                        }
                        frameLayout.addView(sq2Var, hyg.c(-1.0f, -1));
                        rz rzVar5 = dr2Var.q1;
                        Objects.requireNonNull(rzVar5);
                        sq2Var.setColorListener(new ey(rzVar5, (byte) 7));
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                        duration.setInterpolator(c93.f);
                        duration.addUpdateListener(new jg6(sq2Var, (byte) 24));
                        duration.start();
                        rz rzVar6 = dr2Var.q1;
                        switch (rzVar6.a) {
                            case 6:
                                rzVar6.b = true;
                                break;
                            default:
                                rzVar6.b = true;
                                break;
                        }
                        dr2Var.dismiss();
                        return;
                    default:
                        nc8 nc8Var = ((rtb) rzVar3.d).s0;
                        Matrix matrix2 = nc8Var.getMatrix();
                        canvas.save();
                        canvas.translate(nc8Var.getX(), nc8Var.getY());
                        canvas.concat(matrix2);
                        nc8Var.getWidth();
                        throw null;
                }
            case 23:
                ((Runnable) obj).run();
                ((is2) obj2).dismiss();
                return;
            case 24:
                sy2 sy2Var = (sy2) obj2;
                sy2Var.showDialog((d01) dl.l(sy2Var.getParentActivity(), oo6.a0(null, null, 2131743125, nee.l((TLRPC.User) obj)), oo6.M0(2131743126, null), null, new xi2(sy2Var, (byte) 27), null, false, false, sy2Var.r).b);
                return;
            case 25:
                ArrayList arrayList = (ArrayList) obj;
                g13 g13Var = ((c13) obj2).a;
                if (g13Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList.get(intValue)).intValue() == 0) {
                        e13 e13Var = g13Var.l;
                        Object obj4 = g13Var.W;
                        if (obj4 == null) {
                            obj4 = g13Var.Z;
                        }
                        e13Var.A(obj4, g13Var.b0, true, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                        e13 e13Var2 = g13Var.l;
                        Object obj5 = g13Var.W;
                        if (obj5 == null) {
                            obj5 = g13Var.Z;
                        }
                        e13Var2.A(obj5, g13Var.b0, false, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                        c57 e0 = c57.e0(g13Var.r);
                        TLRPC.Document document3 = g13Var.W;
                        int size = e0.m0.size();
                        int i9 = 0;
                        while (true) {
                            if (i9 < size) {
                                if (((TLRPC.Document) e0.m0.get(i9)).id == document3.id) {
                                    e0.m0.remove(i9);
                                } else {
                                    i9++;
                                }
                            }
                        }
                        d9d d9dVar = new d9d();
                        TLRPC.TL_inputDocument tL_inputDocument2 = new TLRPC.TL_inputDocument();
                        d9dVar.id = tL_inputDocument2;
                        tL_inputDocument2.id = document3.id;
                        tL_inputDocument2.access_hash = document3.access_hash;
                        byte[] bArr = document3.file_reference;
                        tL_inputDocument2.file_reference = bArr;
                        if (bArr == null) {
                            tL_inputDocument2.file_reference = new byte[0];
                        }
                        d9dVar.unsave = true;
                        e0.getConnectionsManager().sendRequest(d9dVar, new k34(e0, d9dVar, (byte) 25));
                        e0.getMessagesStorage().a.b(new e27(e0, document3, b4));
                        g13Var.l.T();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                        c57.e0(g13Var.r).c(g13Var.W, (int) (System.currentTimeMillis() / 1000), true);
                        wp7.w1(g13Var.r).L4("gif", g13Var.W);
                        g13Var.l.T();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                        TLRPC.Document document4 = g13Var.W;
                        TLRPC.BotInlineResult botInlineResult = g13Var.Z;
                        Object obj6 = g13Var.b0;
                        e13 e13Var3 = g13Var.l;
                        dl.I(g13Var.w, e13Var3.a(), new mv((Object) e13Var3, (Object) document4, (Object) botInlineResult, obj6, (byte) 7), g13Var.c0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 11) {
                        e13 e13Var4 = g13Var.l;
                        Object obj7 = g13Var.W;
                        if (obj7 == null) {
                            obj7 = g13Var.Z;
                        }
                        e13Var4.P(obj7, g13Var.b0);
                    }
                    g13Var.d();
                    return;
                }
                return;
            case 26:
                p63 p63Var = (p63) obj2;
                p63Var.T1 = wp7.w1(p63Var.a).n1(hh7.F1((TLRPC.Peer) obj));
                p63Var.dismiss();
                return;
            case 27:
                Context context3 = (Context) obj2;
                an.g(((ind) obj).a.getText().toString());
                if (an.H3()) {
                    Toast.makeText(context3, oo6.M0(2131743643, null), 0).show();
                    return;
                }
                return;
            case 28:
                ca3 ca3Var = (ca3) obj2;
                String str = (String) obj;
                if (ca3Var.b == null && (view3 = ca3Var.d) != null) {
                    View findFocus = view3.findFocus();
                    if (findFocus instanceof EditText) {
                        ca3Var.b = (EditText) findFocus;
                    }
                }
                if (ca3Var.b != null) {
                    try {
                        ca3Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    EditText editText = ca3Var.b;
                    if (editText instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText).w(true, false);
                    }
                    Editable text = ca3Var.b.getText();
                    int length2 = ca3Var.b.getSelectionEnd() == ca3Var.b.length() ? -1 : str.length() + ca3Var.b.getSelectionStart();
                    if (ca3Var.b.getSelectionStart() == -1 || ca3Var.b.getSelectionEnd() == -1) {
                        ca3Var.b.setText(str);
                        EditText editText2 = ca3Var.b;
                        editText2.setSelection(editText2.length());
                    } else {
                        EditText editText3 = ca3Var.b;
                        editText3.setText(text.replace(editText3.getSelectionStart(), ca3Var.b.getSelectionEnd(), str));
                        EditText editText4 = ca3Var.b;
                        if (length2 == -1) {
                            length2 = editText4.length();
                        }
                        editText4.setSelection(length2);
                    }
                    EditText editText5 = ca3Var.b;
                    if (editText5 instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText5).w(false, true);
                        return;
                    }
                    return;
                }
                return;
            default:
                sk3 sk3Var = (sk3) obj2;
                rk3 rk3Var = (rk3) obj;
                sk3Var.O0();
                rk3Var.f = !rk3Var.f;
                rk3Var.j.R1.O(true);
                sk3Var.z0();
                return;
        }
    }

    public /* synthetic */ oe1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
