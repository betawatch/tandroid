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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class deb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ seb b;

    public /* synthetic */ deb(seb sebVar, byte b) {
        this.a = b;
        this.b = sebVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        TLRPC.StickerSet stickerSet;
        eva evaVar;
        byte b = this.a;
        byte b2 = 6;
        byte b3 = 4;
        seb sebVar = this.b;
        switch (b) {
            case 0:
                sebVar.dismiss();
                break;
            case 1:
                sy6 d0 = sy6.d0(sebVar.a);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = sebVar.I1;
                boolean z = tL_messages_stickerSet == null || !d0.D0(tL_messages_stickerSet.set.id, true);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = sebVar.I1;
                if (tL_messages_stickerSet2 != null && (stickerSet = tL_messages_stickerSet2.set) != null && stickerSet.creator && sebVar.o1 == null) {
                    sebVar.n1.e(3, R.drawable.tabs_reorder, ki6.M0(2131744411, null));
                    sebVar.n1.e(4, R.drawable.msg_edit, ki6.M0(2131751223, null));
                    if (z) {
                        sebVar.o1 = sebVar.n1.e(5, R.drawable.msg_delete, ki6.M0(2131751557, null));
                    } else {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, sebVar.H0, sebVar.getContext());
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_arrow_back, ki6.M0(2131753742, null), false, sebVar.H0).setOnClickListener(new deb(sebVar, b3));
                        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ki6.M0(2131744421, null), false, sebVar.H0);
                        int i = gyb.k7;
                        sebVar.Q(i);
                        c.c(i, i);
                        c.i(0.1f, i);
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ki6.M0(2131744414, null), false, sebVar.H0).setOnClickListener(new deb(sebVar, (byte) 5));
                        c.setOnClickListener(new deb(sebVar, b2));
                        sebVar.o1 = sebVar.n1.i(R.drawable.msg_delete, null, ki6.M0(2131751557, null), actionBarPopupWindow$ActionBarPopupWindowLayout);
                    }
                    sebVar.n1.a(-1);
                    y97 y97Var = new y97(sebVar.a, 4, sebVar.H0, sebVar.getContext(), new ArrayList());
                    y97Var.setOnClickListener(new deb(sebVar, (byte) 7));
                    y97Var.setTag(R.id.fit_width_tag, 1);
                    t7 t7Var = sebVar.n1;
                    t7Var.q();
                    t7Var.b.a(y97Var, new LinearLayout.LayoutParams(-1, -2));
                    int u0 = gyb.u0(gyb.k7, sebVar.H0);
                    sebVar.o1.d(u0, u0);
                    sebVar.o1.setSelectorColor(gyb.p1(0.1f, u0));
                    if (sebVar.o1.getRightIcon() != null) {
                        sebVar.o1.getRightIcon().setColorFilter(u0);
                    }
                }
                if (sebVar.n1.getPopupLayout() != null) {
                    sebVar.n1.getPopupLayout().requestLayout();
                }
                sebVar.n1.U(null, null);
                break;
            case 2:
                sebVar.D0();
                break;
            case 3:
                if (sebVar.O1 != null) {
                    sebVar.H0(sebVar.K1);
                    sebVar.D0();
                    sebVar.K1 = null;
                    break;
                } else {
                    sebVar.R1.e(sebVar.J1, null, sebVar.I1, null, sebVar.Y1, true, 0, 0);
                    sebVar.dismiss();
                    break;
                }
            case 4:
                sebVar.n1.getPopupLayout().getSwipeBack().b(true);
                break;
            case 5:
                sebVar.n1.p();
                sebVar.dismiss();
                sy6.d0(sebVar.a).i2(sebVar.getContext(), sebVar.I1, 1, sebVar.B1, true, true);
                break;
            case 6:
                sebVar.n1.p();
                yeb.b(sebVar.I1.set, sebVar.H0, sebVar.getContext(), new feb(sebVar, b3));
                break;
            case 7:
                sebVar.n1.p();
                sebVar.dismiss();
                bm.g3(new feb(sebVar, (byte) 3), 200L);
                break;
            case 8:
                e eVar = sebVar.B1;
                if (eVar != null) {
                    new ut8(eVar, 11, false).show();
                    break;
                } else if (sebVar.getContext() instanceof LaunchActivity) {
                    ((LaunchActivity) sebVar.getContext()).t0(new PremiumPreviewFragment(0, null));
                    break;
                }
                break;
            case 9:
                tj5 tj5Var = sebVar.T1;
                zj5 zj5Var = tj5Var.c;
                qb6 qb6Var = zj5Var.h;
                boolean z2 = zj5Var.O;
                int K0 = qb6Var.K0();
                qf9 qf9Var = (qf9) zj5Var.d.M(K0);
                int top = qf9Var != null ? qf9Var.a.getTop() : Integer.MAX_VALUE;
                int i2 = zj5Var.n;
                if (tj5Var.a) {
                    zj5Var.r = null;
                    zj5Var.s = true;
                } else {
                    zj5Var.r = tj5Var.b;
                    zj5Var.s = false;
                }
                if (z2) {
                    bm.g3(new ra5(tj5Var, (byte) 12), 350L);
                }
                zj5Var.n0();
                zj5Var.l0(zj5Var.r, true);
                if (i2 != -1) {
                    if (!zj5Var.N) {
                        for (int i3 = 0; i3 < zj5Var.d.getChildCount(); i3++) {
                            View childAt = zj5Var.d.getChildAt(i3);
                            if (zj5Var.d.V(childAt).b() == zj5Var.F + i2) {
                                ((qdb) childAt).b(false, true);
                            }
                        }
                    }
                    zj5Var.e.g(i2);
                }
                if (zj5Var.n != -1) {
                    if (!zj5Var.N) {
                        for (int i4 = 0; i4 < zj5Var.d.getChildCount(); i4++) {
                            View childAt2 = zj5Var.d.getChildAt(i4);
                            if (zj5Var.d.V(childAt2).b() == zj5Var.F + zj5Var.n) {
                                ((qdb) childAt2).b(true, true);
                            }
                        }
                    }
                    zj5Var.e.g(zj5Var.n);
                }
                if (top != Integer.MAX_VALUE && !z2) {
                    zj5Var.h.g1(K0 + 1, top);
                }
                if (zj5Var.N) {
                    zj5Var.M.P("", false);
                    evaVar = ((e) zj5Var).simpleActionBar;
                    evaVar.x(true);
                }
                sebVar.dismiss();
                break;
            case 10:
                sebVar.dismiss();
                qeb qebVar = sebVar.S1;
                if (qebVar != null) {
                    qebVar.a();
                }
                if (sebVar.L1 != null) {
                    Runnable runnable = (Runnable) sy6.d0(sebVar.a).U.f(sebVar.L1.id);
                    if (runnable != null) {
                        runnable.run();
                        break;
                    } else {
                        TLRPC.TL_messages_installStickerSet tL_messages_installStickerSet = new TLRPC.TL_messages_installStickerSet();
                        tL_messages_installStickerSet.stickerset = sebVar.L1;
                        ConnectionsManager.getInstance(sebVar.a).sendRequest(tL_messages_installStickerSet, new xv9(sebVar, (byte) 8));
                        break;
                    }
                }
                break;
            case 11:
                if (sebVar.H1) {
                    sebVar.A0();
                    break;
                } else {
                    sebVar.C0();
                    break;
                }
            case 12:
                sebVar.dismiss();
                sy6.d0(sebVar.a).i2(sebVar.getContext(), sebVar.I1, 1, sebVar.B1, true, sebVar.Z1);
                break;
            case 13:
                sebVar.dismiss();
                sy6.d0(sebVar.a).i2(sebVar.getContext(), sebVar.I1, 0, sebVar.B1, true, sebVar.Z1);
                break;
            default:
                seb sebVar2 = this.b;
                Context context = sebVar2.getContext();
                int[] iArr = {0};
                FrameLayout frameLayout = new FrameLayout(context);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                String M0 = ki6.M0(2131748960, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                alertDialog$Builder.j(ki6.M0(2131747896, null), new mja((byte) 3));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                linearLayout.addView(frameLayout, l3f.t(-1, 36, 51, 24, 6, 24, 0));
                TextView textView = new TextView(context);
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 16.0f);
                izb.X(textView2, gyb.n5, sebVar2.H0);
                textView2.setMaxLines(1);
                textView2.setLines(1);
                textView2.setText("t.me/addstickers/");
                textView2.setInputType(16385);
                textView2.setGravity(51);
                textView2.setSingleLine(true);
                textView2.setVisibility(4);
                textView2.setImeOptions(6);
                textView2.setPadding(0, bm.M(4.0f), 0, 0);
                frameLayout.addView(textView2, l3f.e(-2, 36, 51));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                editTextBoldCursor.setBackground(null);
                izb.F(editTextBoldCursor, gyb.o5, gyb.p5, gyb.k7, null);
                editTextBoldCursor.setTextSize(1, 16.0f);
                izb.X(editTextBoldCursor, gyb.d5, sebVar2.H0);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setLines(1);
                editTextBoldCursor.setInputType(16385);
                editTextBoldCursor.setGravity(51);
                editTextBoldCursor.setSingleLine(true);
                editTextBoldCursor.setImeOptions(5);
                izb.l(editTextBoldCursor, 30, gyb.A6, sebVar2.H0);
                editTextBoldCursor.setCursorSize(bm.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setPadding(0, bm.M(4.0f), 0, 0);
                editTextBoldCursor.addTextChangedListener(new v88(sebVar2, iArr, textView, editTextBoldCursor));
                frameLayout.addView(editTextBoldCursor, l3f.e(-1, 36, 51));
                editTextBoldCursor.setOnEditorActionListener(new ei4(alertDialog$Builder, (byte) 3));
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                alertDialog$Builder.g(ki6.M0(2131752564, null), new di4(editTextBoldCursor, (byte) 5));
                textView.setText(bm.V2(ki6.M0(2131748959, null)));
                textView.setTextSize(1, 14.0f);
                textView.setPadding(bm.M(23.0f), bm.M(12.0f), bm.M(23.0f), bm.M(6.0f));
                izb.X(textView, gyb.k5, sebVar2.H0);
                linearLayout.addView(textView, l3f.o(-1, -2));
                deVar.setOnShowListener(new fi4(editTextBoldCursor, (byte) 3));
                deVar.show();
                editTextBoldCursor.requestFocus();
                deVar.d(-1).setOnClickListener(new rg(sebVar2, iArr, editTextBoldCursor, textView, textView2, alertDialog$Builder, (byte) 4));
                break;
        }
    }
}
