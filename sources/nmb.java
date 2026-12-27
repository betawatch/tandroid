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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nmb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cnb b;

    public /* synthetic */ nmb(cnb cnbVar, byte b) {
        this.a = b;
        this.b = cnbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        TLRPC.StickerSet stickerSet;
        o3b o3bVar;
        byte b = this.a;
        byte b2 = 6;
        byte b3 = 4;
        cnb cnbVar = this.b;
        switch (b) {
            case 0:
                cnbVar.dismiss();
                break;
            case 1:
                c57 e0 = c57.e0(cnbVar.a);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = cnbVar.L1;
                boolean z = tL_messages_stickerSet == null || !e0.E0(tL_messages_stickerSet.set.id, true);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = cnbVar.L1;
                if (tL_messages_stickerSet2 != null && (stickerSet = tL_messages_stickerSet2.set) != null && stickerSet.creator && cnbVar.r1 == null) {
                    cnbVar.q1.e(3, R.drawable.tabs_reorder, oo6.M0(2131744304, null));
                    cnbVar.q1.e(4, R.drawable.msg_edit, oo6.M0(2131751187, null));
                    if (z) {
                        cnbVar.r1 = cnbVar.q1.e(5, R.drawable.msg_delete, oo6.M0(2131751521, null));
                    } else {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, cnbVar.K0, cnbVar.getContext());
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_arrow_back, oo6.M0(2131753710, null), false, cnbVar.K0).setOnClickListener(new nmb(cnbVar, b3));
                        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, oo6.M0(2131744314, null), false, cnbVar.K0);
                        int i = fqd.k7;
                        cnbVar.O(i);
                        c.c(i, i);
                        c.i(0.1f, i);
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, oo6.M0(2131744307, null), false, cnbVar.K0).setOnClickListener(new nmb(cnbVar, (byte) 5));
                        c.setOnClickListener(new nmb(cnbVar, b2));
                        cnbVar.r1 = cnbVar.q1.i(R.drawable.msg_delete, null, oo6.M0(2131751521, null), actionBarPopupWindow$ActionBarPopupWindowLayout);
                    }
                    cnbVar.q1.a(-1);
                    dg7 dg7Var = new dg7(cnbVar.a, 4, cnbVar.K0, cnbVar.getContext(), new ArrayList());
                    dg7Var.setOnClickListener(new nmb(cnbVar, (byte) 7));
                    dg7Var.setTag(R.id.fit_width_tag, 1);
                    t7 t7Var = cnbVar.q1;
                    t7Var.q();
                    t7Var.b.a(dg7Var, new LinearLayout.LayoutParams(-1, -2));
                    int u0 = fqd.u0(fqd.k7, cnbVar.K0);
                    cnbVar.r1.d(u0, u0);
                    cnbVar.r1.setSelectorColor(fqd.q1(0.1f, u0));
                    if (cnbVar.r1.getRightIcon() != null) {
                        cnbVar.r1.getRightIcon().setColorFilter(u0);
                    }
                }
                if (cnbVar.q1.getPopupLayout() != null) {
                    cnbVar.q1.getPopupLayout().requestLayout();
                }
                cnbVar.q1.U(null, null);
                break;
            case 2:
                cnbVar.E0();
                break;
            case 3:
                if (cnbVar.R1 != null) {
                    cnbVar.I0(cnbVar.N1);
                    cnbVar.E0();
                    cnbVar.N1 = null;
                    break;
                } else {
                    cnbVar.U1.e(cnbVar.M1, null, cnbVar.L1, null, cnbVar.b2, true, 0, 0);
                    cnbVar.dismiss();
                    break;
                }
            case 4:
                cnbVar.q1.getPopupLayout().getSwipeBack().b(true);
                break;
            case 5:
                cnbVar.q1.p();
                cnbVar.dismiss();
                c57.e0(cnbVar.a).j2(cnbVar.getContext(), cnbVar.L1, 1, cnbVar.E1, true, true);
                break;
            case 6:
                cnbVar.q1.p();
                hnb.b(cnbVar.L1.set, cnbVar.K0, cnbVar.getContext(), new pmb(cnbVar, b3));
                break;
            case 7:
                cnbVar.q1.p();
                cnbVar.dismiss();
                an.i3(new pmb(cnbVar, (byte) 3), 200L);
                break;
            case 8:
                e eVar = cnbVar.E1;
                if (eVar != null) {
                    new w09(eVar, 11, false).show();
                    break;
                } else if (cnbVar.getContext() instanceof LaunchActivity) {
                    ((LaunchActivity) cnbVar.getContext()).u0(new PremiumPreviewFragment(0, null));
                    break;
                }
                break;
            case 9:
                ip5 ip5Var = cnbVar.W1;
                np5 np5Var = ip5Var.c;
                vh6 vh6Var = np5Var.h;
                boolean z2 = np5Var.R;
                int K0 = vh6Var.K0();
                zm9 zm9Var = (zm9) np5Var.d.N(K0);
                int top = zm9Var != null ? zm9Var.a.getTop() : Integer.MAX_VALUE;
                int i2 = np5Var.n;
                if (ip5Var.a) {
                    np5Var.r = null;
                    np5Var.s = true;
                } else {
                    np5Var.r = ip5Var.b;
                    np5Var.s = false;
                }
                if (z2) {
                    an.i3(new kb5(ip5Var, (byte) 18), 350L);
                }
                np5Var.u0();
                np5Var.s0(np5Var.r, true);
                if (i2 != -1) {
                    if (!np5Var.Q) {
                        for (int i3 = 0; i3 < np5Var.d.getChildCount(); i3++) {
                            View childAt = np5Var.d.getChildAt(i3);
                            if (np5Var.d.W(childAt).b() == np5Var.I + i2) {
                                ((amb) childAt).b(false, true);
                            }
                        }
                    }
                    np5Var.e.g(i2);
                }
                if (np5Var.n != -1) {
                    if (!np5Var.Q) {
                        for (int i4 = 0; i4 < np5Var.d.getChildCount(); i4++) {
                            View childAt2 = np5Var.d.getChildAt(i4);
                            if (np5Var.d.W(childAt2).b() == np5Var.I + np5Var.n) {
                                ((amb) childAt2).b(true, true);
                            }
                        }
                    }
                    np5Var.e.g(np5Var.n);
                }
                if (top != Integer.MAX_VALUE && !z2) {
                    np5Var.h.g1(K0 + 1, top);
                }
                if (np5Var.Q) {
                    np5Var.P.P("", false);
                    o3bVar = ((e) np5Var).simpleActionBar;
                    o3bVar.y(true);
                }
                cnbVar.dismiss();
                break;
            case 10:
                cnbVar.dismiss();
                anb anbVar = cnbVar.V1;
                if (anbVar != null) {
                    anbVar.a();
                }
                if (cnbVar.O1 != null) {
                    Runnable runnable = (Runnable) c57.e0(cnbVar.a).X.f(cnbVar.O1.id);
                    if (runnable != null) {
                        runnable.run();
                        break;
                    } else {
                        p7d p7dVar = new p7d();
                        p7dVar.stickerset = cnbVar.O1;
                        ConnectionsManager.getInstance(cnbVar.a).sendRequest(p7dVar, new sia(cnbVar, b2));
                        break;
                    }
                }
                break;
            case 11:
                if (cnbVar.K1) {
                    cnbVar.B0();
                    break;
                } else {
                    cnbVar.D0();
                    break;
                }
            case 12:
                cnbVar.dismiss();
                c57.e0(cnbVar.a).j2(cnbVar.getContext(), cnbVar.L1, 1, cnbVar.E1, true, cnbVar.c2);
                break;
            case 13:
                cnbVar.dismiss();
                c57.e0(cnbVar.a).j2(cnbVar.getContext(), cnbVar.L1, 0, cnbVar.E1, true, cnbVar.c2);
                break;
            default:
                cnb cnbVar2 = this.b;
                Context context = cnbVar2.getContext();
                int[] iArr = {0};
                FrameLayout frameLayout = new FrameLayout(context);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                String M0 = oo6.M0(2131748881, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                alertDialog$Builder.j(oo6.M0(2131747819, null), new pfa((byte) 8));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                linearLayout.addView(frameLayout, hyg.t(-1, 36, 51, 24, 6, 24, 0));
                TextView textView = new TextView(context);
                TextView k = dd9.k(context, 1, 16.0f);
                hrd.X(k, fqd.n5, cnbVar2.K0);
                k.setMaxLines(1);
                k.setLines(1);
                k.setText("t.me/addstickers/");
                k.setInputType(16385);
                k.setGravity(51);
                k.setSingleLine(true);
                k.setVisibility(4);
                k.setImeOptions(6);
                k.setPadding(0, an.M(4.0f), 0, 0);
                frameLayout.addView(k, hyg.e(-2, 36, 51));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                editTextBoldCursor.setBackground(null);
                hrd.F(editTextBoldCursor, fqd.o5, fqd.p5, fqd.k7, null);
                editTextBoldCursor.setTextSize(1, 16.0f);
                hrd.X(editTextBoldCursor, fqd.d5, cnbVar2.K0);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setLines(1);
                editTextBoldCursor.setInputType(16385);
                editTextBoldCursor.setGravity(51);
                editTextBoldCursor.setSingleLine(true);
                editTextBoldCursor.setImeOptions(5);
                hrd.l(editTextBoldCursor, 30, fqd.A6, cnbVar2.K0);
                editTextBoldCursor.setCursorSize(an.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setPadding(0, an.M(4.0f), 0, 0);
                editTextBoldCursor.addTextChangedListener(new tf8(cnbVar2, iArr, textView, editTextBoldCursor));
                frameLayout.addView(editTextBoldCursor, hyg.e(-1, 36, 51));
                editTextBoldCursor.setOnEditorActionListener(new pm4(alertDialog$Builder, (byte) 3));
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                alertDialog$Builder.g(oo6.M0(2131752532, null), new om4(editTextBoldCursor, (byte) 5));
                textView.setText(an.X2(oo6.M0(2131748880, null)));
                textView.setTextSize(1, 14.0f);
                textView.setPadding(an.M(23.0f), an.M(12.0f), an.M(23.0f), an.M(6.0f));
                hrd.X(textView, fqd.k5, cnbVar2.K0);
                linearLayout.addView(textView, hyg.o(-1, -2));
                dfVar.setOnShowListener(new qm4(editTextBoldCursor, (byte) 3));
                dfVar.show();
                editTextBoldCursor.requestFocus();
                dfVar.d(-1).setOnClickListener(new rh(cnbVar2, iArr, editTextBoldCursor, textView, k, alertDialog$Builder, (byte) 4));
                break;
        }
    }
}
