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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kbb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zbb b;

    public /* synthetic */ kbb(zbb zbbVar, byte b) {
        this.a = b;
        this.b = zbbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        TLRPC.StickerSet stickerSet;
        nsa nsaVar;
        byte b = this.a;
        byte b2 = 9;
        byte b3 = 6;
        byte b4 = 4;
        zbb zbbVar = this.b;
        switch (b) {
            case 0:
                zbbVar.dismiss();
                break;
            case 1:
                sw6 d0 = sw6.d0(zbbVar.a);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = zbbVar.I1;
                boolean z = tL_messages_stickerSet == null || !d0.D0(tL_messages_stickerSet.set.id, true);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = zbbVar.I1;
                if (tL_messages_stickerSet2 != null && (stickerSet = tL_messages_stickerSet2.set) != null && stickerSet.creator && zbbVar.o1 == null) {
                    zbbVar.n1.e(3, R.drawable.tabs_reorder, ag6.M0(2131744449, null));
                    zbbVar.n1.e(4, R.drawable.msg_edit, ag6.M0(2131751221, null));
                    if (z) {
                        zbbVar.o1 = zbbVar.n1.e(5, R.drawable.msg_delete, ag6.M0(2131751555, null));
                    } else {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, zbbVar.H0, zbbVar.getContext());
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
                        s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_arrow_back, ag6.M0(2131753741, null), false, zbbVar.H0).setOnClickListener(new kbb(zbbVar, b4));
                        b8 c = s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ag6.M0(2131744459, null), false, zbbVar.H0);
                        int i = lvb.q7;
                        zbbVar.Q(i);
                        c.c(i, i);
                        c.h(0.1f, i);
                        s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ag6.M0(2131744452, null), false, zbbVar.H0).setOnClickListener(new kbb(zbbVar, (byte) 5));
                        c.setOnClickListener(new kbb(zbbVar, b3));
                        zbbVar.o1 = zbbVar.n1.i(R.drawable.msg_delete, null, ag6.M0(2131751555, null), actionBarPopupWindow$ActionBarPopupWindowLayout);
                    }
                    zbbVar.n1.a(-1);
                    z77 z77Var = new z77(zbbVar.a, 4, zbbVar.H0, zbbVar.getContext(), new ArrayList());
                    z77Var.setOnClickListener(new kbb(zbbVar, (byte) 7));
                    z77Var.setTag(R.id.fit_width_tag, 1);
                    s7 s7Var = zbbVar.n1;
                    s7Var.q();
                    s7Var.b.a(z77Var, new LinearLayout.LayoutParams(-1, -2));
                    int v0 = lvb.v0(lvb.q7, zbbVar.H0);
                    zbbVar.o1.d(v0, v0);
                    zbbVar.o1.setSelectorColor(lvb.p1(0.1f, v0));
                    if (zbbVar.o1.getRightIcon() != null) {
                        zbbVar.o1.getRightIcon().setColorFilter(v0);
                    }
                }
                if (zbbVar.n1.getPopupLayout() != null) {
                    zbbVar.n1.getPopupLayout().requestLayout();
                }
                zbbVar.n1.U(null, null);
                break;
            case 2:
                zbbVar.D0();
                break;
            case 3:
                if (zbbVar.O1 != null) {
                    zbbVar.H0(zbbVar.K1);
                    zbbVar.D0();
                    zbbVar.K1 = null;
                    break;
                } else {
                    zbbVar.R1.e(zbbVar.J1, null, zbbVar.I1, null, zbbVar.Y1, true, 0, 0);
                    zbbVar.dismiss();
                    break;
                }
            case 4:
                zbbVar.n1.getPopupLayout().getSwipeBack().b(true);
                break;
            case 5:
                zbbVar.n1.p();
                zbbVar.dismiss();
                sw6.d0(zbbVar.a).i2(zbbVar.getContext(), zbbVar.I1, 1, zbbVar.B1, true, true);
                break;
            case 6:
                zbbVar.n1.p();
                ecb.b(zbbVar.I1.set, zbbVar.H0, zbbVar.getContext(), new mbb(zbbVar, b4));
                break;
            case 7:
                zbbVar.n1.p();
                zbbVar.dismiss();
                pl.f3(new mbb(zbbVar, (byte) 3), 200L);
                break;
            case 8:
                e eVar = zbbVar.B1;
                if (eVar != null) {
                    new mr8(eVar, 11, false).show();
                    break;
                } else if (zbbVar.getContext() instanceof LaunchActivity) {
                    ((LaunchActivity) zbbVar.getContext()).t0(new PremiumPreviewFragment(0, null));
                    break;
                }
                break;
            case 9:
                kh5 kh5Var = zbbVar.T1;
                qh5 qh5Var = kh5Var.c;
                g96 g96Var = qh5Var.h;
                boolean z2 = qh5Var.O;
                int K0 = g96Var.K0();
                dd9 dd9Var = (dd9) qh5Var.d.L(K0);
                int top = dd9Var != null ? dd9Var.a.getTop() : Integer.MAX_VALUE;
                int i2 = qh5Var.n;
                if (kh5Var.a) {
                    qh5Var.r = null;
                    qh5Var.s = true;
                } else {
                    qh5Var.r = kh5Var.b;
                    qh5Var.s = false;
                }
                if (z2) {
                    pl.f3(new xc5(kh5Var, b2), 350L);
                }
                qh5Var.m0();
                qh5Var.k0(qh5Var.r, true);
                if (i2 != -1) {
                    if (!qh5Var.N) {
                        for (int i3 = 0; i3 < qh5Var.d.getChildCount(); i3++) {
                            View childAt = qh5Var.d.getChildAt(i3);
                            if (qh5Var.d.U(childAt).b() == qh5Var.F + i2) {
                                ((xab) childAt).b(false, true);
                            }
                        }
                    }
                    qh5Var.e.g(i2);
                }
                if (qh5Var.n != -1) {
                    if (!qh5Var.N) {
                        for (int i4 = 0; i4 < qh5Var.d.getChildCount(); i4++) {
                            View childAt2 = qh5Var.d.getChildAt(i4);
                            if (qh5Var.d.U(childAt2).b() == qh5Var.F + qh5Var.n) {
                                ((xab) childAt2).b(true, true);
                            }
                        }
                    }
                    qh5Var.e.g(qh5Var.n);
                }
                if (top != Integer.MAX_VALUE && !z2) {
                    qh5Var.h.g1(K0 + 1, top);
                }
                if (qh5Var.N) {
                    qh5Var.M.P("", false);
                    nsaVar = ((e) qh5Var).simpleActionBar;
                    nsaVar.w(true);
                }
                zbbVar.dismiss();
                break;
            case 10:
                zbbVar.dismiss();
                xbb xbbVar = zbbVar.S1;
                if (xbbVar != null) {
                    xbbVar.a();
                }
                if (zbbVar.L1 != null) {
                    Runnable runnable = (Runnable) sw6.d0(zbbVar.a).U.f(zbbVar.L1.id);
                    if (runnable != null) {
                        runnable.run();
                        break;
                    } else {
                        TLRPC.TL_messages_installStickerSet tL_messages_installStickerSet = new TLRPC.TL_messages_installStickerSet();
                        tL_messages_installStickerSet.stickerset = zbbVar.L1;
                        ConnectionsManager.getInstance(zbbVar.a).sendRequest(tL_messages_installStickerSet, new lt9(zbbVar, b2));
                        break;
                    }
                }
                break;
            case 11:
                if (zbbVar.H1) {
                    zbbVar.A0();
                    break;
                } else {
                    zbbVar.C0();
                    break;
                }
            case 12:
                zbbVar.dismiss();
                sw6.d0(zbbVar.a).i2(zbbVar.getContext(), zbbVar.I1, 1, zbbVar.B1, true, zbbVar.Z1);
                break;
            case 13:
                zbbVar.dismiss();
                sw6.d0(zbbVar.a).i2(zbbVar.getContext(), zbbVar.I1, 0, zbbVar.B1, true, zbbVar.Z1);
                break;
            default:
                zbb zbbVar2 = this.b;
                Context context = zbbVar2.getContext();
                int[] iArr = {0};
                FrameLayout frameLayout = new FrameLayout(context);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                String M0 = ag6.M0(2131748985, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                alertDialog$Builder.j(ag6.M0(2131747928, null), new rla((byte) 1));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                linearLayout.addView(frameLayout, j0f.t(-1, 36, 51, 24, 6, 24, 0));
                TextView textView = new TextView(context);
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 16.0f);
                jwb.X(textView2, lvb.t5, zbbVar2.H0);
                textView2.setMaxLines(1);
                textView2.setLines(1);
                textView2.setText("t.me/addstickers/");
                textView2.setInputType(16385);
                textView2.setGravity(51);
                textView2.setSingleLine(true);
                textView2.setVisibility(4);
                textView2.setImeOptions(6);
                textView2.setPadding(0, pl.M(4.0f), 0, 0);
                frameLayout.addView(textView2, j0f.e(-2, 36, 51));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                editTextBoldCursor.setBackground(null);
                jwb.F(editTextBoldCursor, lvb.u5, lvb.v5, lvb.q7, null);
                editTextBoldCursor.setTextSize(1, 16.0f);
                jwb.X(editTextBoldCursor, lvb.j5, zbbVar2.H0);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setLines(1);
                editTextBoldCursor.setInputType(16385);
                editTextBoldCursor.setGravity(51);
                editTextBoldCursor.setSingleLine(true);
                editTextBoldCursor.setImeOptions(5);
                jwb.l(editTextBoldCursor, 30, lvb.G6, zbbVar2.H0);
                editTextBoldCursor.setCursorSize(pl.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setPadding(0, pl.M(4.0f), 0, 0);
                editTextBoldCursor.addTextChangedListener(new n68(zbbVar2, iArr, textView, editTextBoldCursor));
                frameLayout.addView(editTextBoldCursor, j0f.e(-1, 36, 51));
                editTextBoldCursor.setOnEditorActionListener(new hh4(alertDialog$Builder, (byte) 3));
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                alertDialog$Builder.g(ag6.M0(2131752562, null), new gh4(editTextBoldCursor, (byte) 5));
                textView.setText(pl.U2(ag6.M0(2131748984, null)));
                textView.setTextSize(1, 14.0f);
                textView.setPadding(pl.M(23.0f), pl.M(12.0f), pl.M(23.0f), pl.M(6.0f));
                jwb.X(textView, lvb.q5, zbbVar2.H0);
                linearLayout.addView(textView, j0f.o(-1, -2));
                qdVar.setOnShowListener(new ih4(editTextBoldCursor, (byte) 3));
                qdVar.show();
                editTextBoldCursor.requestFocus();
                qdVar.c(-1).setOnClickListener(new fg(zbbVar2, iArr, editTextBoldCursor, textView, textView2, alertDialog$Builder, (byte) 4));
                break;
        }
    }
}
