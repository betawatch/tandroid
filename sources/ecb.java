// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ecb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tcb b;

    public /* synthetic */ ecb(tcb tcbVar, byte b) {
        this.a = b;
        this.b = tcbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        TLRPC.StickerSet stickerSet;
        mta mtaVar;
        byte b = this.a;
        byte b2 = 6;
        byte b3 = 4;
        tcb tcbVar = this.b;
        switch (b) {
            case 0:
                tcbVar.dismiss();
                break;
            case 1:
                sy6 e0 = sy6.e0(tcbVar.a);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = tcbVar.L1;
                boolean z = tL_messages_stickerSet == null || !e0.E0(tL_messages_stickerSet.set.id, true);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tcbVar.L1;
                if (tL_messages_stickerSet2 != null && (stickerSet = tL_messages_stickerSet2.set) != null && stickerSet.creator && tcbVar.r1 == null) {
                    tcbVar.q1.e(3, R.drawable.tabs_reorder, ki6.M0(2131744304, null));
                    tcbVar.q1.e(4, R.drawable.msg_edit, ki6.M0(2131751187, null));
                    if (z) {
                        tcbVar.r1 = tcbVar.q1.e(5, R.drawable.msg_delete, ki6.M0(2131751521, null));
                    } else {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, tcbVar.K0, tcbVar.getContext());
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
                        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_arrow_back, ki6.M0(2131753710, null), false, tcbVar.K0).setOnClickListener(new ecb(tcbVar, b3));
                        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ki6.M0(2131744314, null), false, tcbVar.K0);
                        int i = aje.k7;
                        tcbVar.P(i);
                        c.c(i, i);
                        c.i(0.1f, i);
                        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ki6.M0(2131744307, null), false, tcbVar.K0).setOnClickListener(new ecb(tcbVar, (byte) 5));
                        c.setOnClickListener(new ecb(tcbVar, b2));
                        tcbVar.r1 = tcbVar.q1.i(R.drawable.msg_delete, null, ki6.M0(2131751521, null), actionBarPopupWindow$ActionBarPopupWindowLayout);
                    }
                    tcbVar.q1.a(-1);
                    t97 t97Var = new t97(tcbVar.a, 4, tcbVar.K0, tcbVar.getContext(), new ArrayList());
                    t97Var.setOnClickListener(new ecb(tcbVar, (byte) 7));
                    t97Var.setTag(R.id.fit_width_tag, 1);
                    r7 r7Var = tcbVar.q1;
                    r7Var.q();
                    r7Var.b.a(t97Var, new LinearLayout.LayoutParams(-1, -2));
                    int u0 = aje.u0(aje.k7, tcbVar.K0);
                    tcbVar.r1.d(u0, u0);
                    tcbVar.r1.setSelectorColor(aje.q1(0.1f, u0));
                    if (tcbVar.r1.getRightIcon() != null) {
                        tcbVar.r1.getRightIcon().setColorFilter(u0);
                    }
                }
                if (tcbVar.q1.getPopupLayout() != null) {
                    tcbVar.q1.getPopupLayout().requestLayout();
                }
                tcbVar.q1.U(null, null);
                break;
            case 2:
                tcbVar.E0();
                break;
            case 3:
                if (tcbVar.R1 != null) {
                    tcbVar.I0(tcbVar.N1);
                    tcbVar.E0();
                    tcbVar.N1 = null;
                    break;
                } else {
                    tcbVar.U1.d(tcbVar.M1, null, tcbVar.L1, null, tcbVar.b2, true, 0, 0);
                    tcbVar.dismiss();
                    break;
                }
            case 4:
                tcbVar.q1.getPopupLayout().getSwipeBack().b(true);
                break;
            case 5:
                tcbVar.q1.p();
                tcbVar.dismiss();
                sy6.e0(tcbVar.a).j2(tcbVar.getContext(), tcbVar.L1, 1, tcbVar.E1, true, true);
                break;
            case 6:
                tcbVar.q1.p();
                xcb.b(tcbVar.L1.set, tcbVar.K0, tcbVar.getContext(), new gcb(tcbVar, b3));
                break;
            case 7:
                tcbVar.q1.p();
                tcbVar.dismiss();
                nm.i3(new gcb(tcbVar, (byte) 3), 200L);
                break;
            case 8:
                e eVar = tcbVar.E1;
                if (eVar != null) {
                    new lt8(eVar, 11, false).show();
                    break;
                } else if (tcbVar.getContext() instanceof LaunchActivity) {
                    ((LaunchActivity) tcbVar.getContext()).u0(new PremiumPreviewFragment(0, null));
                    break;
                }
                break;
            case 9:
                xj5 xj5Var = tcbVar.W1;
                ck5 ck5Var = xj5Var.c;
                tb6 tb6Var = ck5Var.h;
                boolean z2 = ck5Var.R;
                int K0 = tb6Var.K0();
                ue9 ue9Var = (ue9) ck5Var.d.N(K0);
                int top = ue9Var != null ? ue9Var.a.getTop() : Integer.MAX_VALUE;
                int i2 = ck5Var.n;
                if (xj5Var.a) {
                    ck5Var.r = null;
                    ck5Var.s = true;
                } else {
                    ck5Var.r = xj5Var.b;
                    ck5Var.s = false;
                }
                if (z2) {
                    nm.i3(new r45(xj5Var, (byte) 20), 350L);
                }
                ck5Var.u0();
                ck5Var.s0(ck5Var.r, true);
                if (i2 != -1) {
                    if (!ck5Var.Q) {
                        for (int i3 = 0; i3 < ck5Var.d.getChildCount(); i3++) {
                            View childAt = ck5Var.d.getChildAt(i3);
                            if (ck5Var.d.W(childAt).b() == ck5Var.I + i2) {
                                ((rbb) childAt).b(false, true);
                            }
                        }
                    }
                    ck5Var.e.g(i2);
                }
                if (ck5Var.n != -1) {
                    if (!ck5Var.Q) {
                        for (int i4 = 0; i4 < ck5Var.d.getChildCount(); i4++) {
                            View childAt2 = ck5Var.d.getChildAt(i4);
                            if (ck5Var.d.W(childAt2).b() == ck5Var.I + ck5Var.n) {
                                ((rbb) childAt2).b(true, true);
                            }
                        }
                    }
                    ck5Var.e.g(ck5Var.n);
                }
                if (top != Integer.MAX_VALUE && !z2) {
                    ck5Var.h.g1(K0 + 1, top);
                }
                if (ck5Var.Q) {
                    ck5Var.P.P("", false);
                    mtaVar = ((e) ck5Var).simpleActionBar;
                    mtaVar.y(true);
                }
                tcbVar.dismiss();
                break;
            case 10:
                tcbVar.dismiss();
                rcb rcbVar = tcbVar.V1;
                if (rcbVar != null) {
                    rcbVar.a();
                }
                if (tcbVar.O1 != null) {
                    Runnable runnable = (Runnable) sy6.e0(tcbVar.a).X.f(tcbVar.O1.id);
                    if (runnable != null) {
                        runnable.run();
                        break;
                    } else {
                        x0e x0eVar = new x0e();
                        x0eVar.stickerset = tcbVar.O1;
                        ConnectionsManager.getInstance(tcbVar.a).sendRequest(x0eVar, new kpa(tcbVar, (byte) 5));
                        break;
                    }
                }
                break;
            case 11:
                if (tcbVar.K1) {
                    tcbVar.B0();
                    break;
                } else {
                    tcbVar.D0();
                    break;
                }
            case 12:
                tcbVar.dismiss();
                sy6.e0(tcbVar.a).j2(tcbVar.getContext(), tcbVar.L1, 1, tcbVar.E1, true, tcbVar.c2);
                break;
            case 13:
                tcbVar.dismiss();
                sy6.e0(tcbVar.a).j2(tcbVar.getContext(), tcbVar.L1, 0, tcbVar.E1, true, tcbVar.c2);
                break;
            default:
                tcb tcbVar2 = this.b;
                Context context = tcbVar2.getContext();
                int[] iArr = {0};
                FrameLayout frameLayout = new FrameLayout(context);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                String M0 = ki6.M0(2131748881, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                alertDialog$Builder.j(ki6.M0(2131747819, null), new t6a((byte) 8));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                linearLayout.addView(frameLayout, nqh.t(-1, 36, 51, 24, 6, 24, 0));
                TextView textView = new TextView(context);
                TextView k = g59.k(context, 1, 16.0f);
                cke.X(k, aje.n5, tcbVar2.K0);
                k.setMaxLines(1);
                k.setLines(1);
                k.setText("t.me/addstickers/");
                k.setInputType(16385);
                k.setGravity(51);
                k.setSingleLine(true);
                k.setVisibility(4);
                k.setImeOptions(6);
                k.setPadding(0, nm.M(4.0f), 0, 0);
                frameLayout.addView(k, nqh.e(-2, 36, 51));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                editTextBoldCursor.setBackground(null);
                cke.F(editTextBoldCursor, aje.o5, aje.p5, aje.k7, null);
                editTextBoldCursor.setTextSize(1, 16.0f);
                cke.X(editTextBoldCursor, aje.d5, tcbVar2.K0);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setLines(1);
                editTextBoldCursor.setInputType(16385);
                editTextBoldCursor.setGravity(51);
                editTextBoldCursor.setSingleLine(true);
                editTextBoldCursor.setImeOptions(5);
                cke.l(editTextBoldCursor, 30, aje.A6, tcbVar2.K0);
                editTextBoldCursor.setCursorSize(nm.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setPadding(0, nm.M(4.0f), 0, 0);
                editTextBoldCursor.addTextChangedListener(new y88(tcbVar2, iArr, textView, editTextBoldCursor));
                frameLayout.addView(editTextBoldCursor, nqh.e(-1, 36, 51));
                editTextBoldCursor.setOnEditorActionListener(new yi4(alertDialog$Builder, (byte) 3));
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                alertDialog$Builder.g(ki6.M0(2131752532, null), new xi4(editTextBoldCursor, (byte) 5));
                textView.setText(nm.X2(ki6.M0(2131748880, null)));
                textView.setTextSize(1, 14.0f);
                textView.setPadding(nm.M(23.0f), nm.M(12.0f), nm.M(23.0f), nm.M(6.0f));
                cke.X(textView, aje.k5, tcbVar2.K0);
                linearLayout.addView(textView, nqh.o(-1, -2));
                zeVar.setOnShowListener(new zi4(editTextBoldCursor, (byte) 3));
                zeVar.show();
                editTextBoldCursor.requestFocus();
                zeVar.d(-1).setOnClickListener(new oh(tcbVar2, iArr, editTextBoldCursor, textView, k, alertDialog$Builder, (byte) 4));
                break;
        }
    }
}
