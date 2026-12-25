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
import org.telegram.tlgen.TLMethod_messages_installStickerSet;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class umb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jnb b;

    public /* synthetic */ umb(jnb jnbVar, byte b) {
        this.a = b;
        this.b = jnbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        TLRPC.StickerSet stickerSet;
        v3b v3bVar;
        byte b = this.a;
        byte b2 = 6;
        byte b3 = 4;
        jnb jnbVar = this.b;
        switch (b) {
            case 0:
                jnbVar.dismiss();
                break;
            case 1:
                i57 e0 = i57.e0(jnbVar.a);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = jnbVar.L1;
                boolean z = tL_messages_stickerSet == null || !e0.E0(tL_messages_stickerSet.set.id, true);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = jnbVar.L1;
                if (tL_messages_stickerSet2 != null && (stickerSet = tL_messages_stickerSet2.set) != null && stickerSet.creator && jnbVar.r1 == null) {
                    jnbVar.q1.e(3, R.drawable.tabs_reorder, uo6.M0(2131744304, null));
                    jnbVar.q1.e(4, R.drawable.msg_edit, uo6.M0(2131751187, null));
                    if (z) {
                        jnbVar.r1 = jnbVar.q1.e(5, R.drawable.msg_delete, uo6.M0(2131751521, null));
                    } else {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, jnbVar.K0, jnbVar.getContext());
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_arrow_back, uo6.M0(2131753710, null), false, jnbVar.K0).setOnClickListener(new umb(jnbVar, b3));
                        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, uo6.M0(2131744314, null), false, jnbVar.K0);
                        int i = d7c.k7;
                        jnbVar.P(i);
                        c.c(i, i);
                        c.i(0.1f, i);
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, uo6.M0(2131744307, null), false, jnbVar.K0).setOnClickListener(new umb(jnbVar, (byte) 5));
                        c.setOnClickListener(new umb(jnbVar, b2));
                        jnbVar.r1 = jnbVar.q1.i(R.drawable.msg_delete, null, uo6.M0(2131751521, null), actionBarPopupWindow$ActionBarPopupWindowLayout);
                    }
                    jnbVar.q1.a(-1);
                    mg7 mg7Var = new mg7(jnbVar.a, 4, jnbVar.K0, jnbVar.getContext(), new ArrayList());
                    mg7Var.setOnClickListener(new umb(jnbVar, (byte) 7));
                    mg7Var.setTag(R.id.fit_width_tag, 1);
                    t7 t7Var = jnbVar.q1;
                    t7Var.q();
                    t7Var.b.a(mg7Var, new LinearLayout.LayoutParams(-1, -2));
                    int u0 = d7c.u0(d7c.k7, jnbVar.K0);
                    jnbVar.r1.d(u0, u0);
                    jnbVar.r1.setSelectorColor(d7c.q1(0.1f, u0));
                    if (jnbVar.r1.getRightIcon() != null) {
                        jnbVar.r1.getRightIcon().setColorFilter(u0);
                    }
                }
                if (jnbVar.q1.getPopupLayout() != null) {
                    jnbVar.q1.getPopupLayout().requestLayout();
                }
                jnbVar.q1.U(null, null);
                break;
            case 2:
                jnbVar.E0();
                break;
            case 3:
                if (jnbVar.R1 != null) {
                    jnbVar.I0(jnbVar.N1);
                    jnbVar.E0();
                    jnbVar.N1 = null;
                    break;
                } else {
                    jnbVar.U1.e(jnbVar.M1, null, jnbVar.L1, null, jnbVar.b2, true, 0, 0);
                    jnbVar.dismiss();
                    break;
                }
            case 4:
                jnbVar.q1.getPopupLayout().getSwipeBack().b(true);
                break;
            case 5:
                jnbVar.q1.p();
                jnbVar.dismiss();
                i57.e0(jnbVar.a).j2(jnbVar.getContext(), jnbVar.L1, 1, jnbVar.E1, true, true);
                break;
            case 6:
                jnbVar.q1.p();
                onb.b(jnbVar.L1.set, jnbVar.K0, jnbVar.getContext(), new wmb(jnbVar, b3));
                break;
            case 7:
                jnbVar.q1.p();
                jnbVar.dismiss();
                cn.h3(new wmb(jnbVar, (byte) 3), 200L);
                break;
            case 8:
                e eVar = jnbVar.E1;
                if (eVar != null) {
                    new a19(eVar, 11, false).show();
                    break;
                } else if (jnbVar.getContext() instanceof LaunchActivity) {
                    ((LaunchActivity) jnbVar.getContext()).u0(new PremiumPreviewFragment(0, null));
                    break;
                }
                break;
            case 9:
                pp5 pp5Var = jnbVar.W1;
                up5 up5Var = pp5Var.c;
                bi6 bi6Var = up5Var.h;
                boolean z2 = up5Var.R;
                int K0 = bi6Var.K0();
                en9 en9Var = (en9) up5Var.d.N(K0);
                int top = en9Var != null ? en9Var.a.getTop() : Integer.MAX_VALUE;
                int i2 = up5Var.n;
                if (pp5Var.a) {
                    up5Var.r = null;
                    up5Var.s = true;
                } else {
                    up5Var.r = pp5Var.b;
                    up5Var.s = false;
                }
                if (z2) {
                    cn.h3(new w85(pp5Var, (byte) 20), 350L);
                }
                up5Var.t0();
                up5Var.r0(up5Var.r, true);
                if (i2 != -1) {
                    if (!up5Var.Q) {
                        for (int i3 = 0; i3 < up5Var.d.getChildCount(); i3++) {
                            View childAt = up5Var.d.getChildAt(i3);
                            if (up5Var.d.W(childAt).b() == up5Var.I + i2) {
                                ((hmb) childAt).b(false, true);
                            }
                        }
                    }
                    up5Var.e.g(i2);
                }
                if (up5Var.n != -1) {
                    if (!up5Var.Q) {
                        for (int i4 = 0; i4 < up5Var.d.getChildCount(); i4++) {
                            View childAt2 = up5Var.d.getChildAt(i4);
                            if (up5Var.d.W(childAt2).b() == up5Var.I + up5Var.n) {
                                ((hmb) childAt2).b(true, true);
                            }
                        }
                    }
                    up5Var.e.g(up5Var.n);
                }
                if (top != Integer.MAX_VALUE && !z2) {
                    up5Var.h.g1(K0 + 1, top);
                }
                if (up5Var.Q) {
                    up5Var.P.P("", false);
                    v3bVar = ((e) up5Var).simpleActionBar;
                    v3bVar.z(true);
                }
                jnbVar.dismiss();
                break;
            case 10:
                jnbVar.dismiss();
                hnb hnbVar = jnbVar.V1;
                if (hnbVar != null) {
                    hnbVar.a();
                }
                if (jnbVar.O1 != null) {
                    Runnable runnable = (Runnable) i57.e0(jnbVar.a).X.f(jnbVar.O1.id);
                    if (runnable != null) {
                        runnable.run();
                        break;
                    } else {
                        TLMethod_messages_installStickerSet tLMethod_messages_installStickerSet = new TLMethod_messages_installStickerSet();
                        tLMethod_messages_installStickerSet.stickerset = jnbVar.O1;
                        ConnectionsManager.getInstance(jnbVar.a).sendRequest(tLMethod_messages_installStickerSet, new aja(jnbVar, b2));
                        break;
                    }
                }
                break;
            case 11:
                if (jnbVar.K1) {
                    jnbVar.B0();
                    break;
                } else {
                    jnbVar.D0();
                    break;
                }
            case 12:
                jnbVar.dismiss();
                i57.e0(jnbVar.a).j2(jnbVar.getContext(), jnbVar.L1, 1, jnbVar.E1, true, jnbVar.c2);
                break;
            case 13:
                jnbVar.dismiss();
                i57.e0(jnbVar.a).j2(jnbVar.getContext(), jnbVar.L1, 0, jnbVar.E1, true, jnbVar.c2);
                break;
            default:
                jnb jnbVar2 = this.b;
                Context context = jnbVar2.getContext();
                int[] iArr = {0};
                FrameLayout frameLayout = new FrameLayout(context);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                String M0 = uo6.M0(2131748881, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                alertDialog$Builder.j(uo6.M0(2131747819, null), new wfa((byte) 8));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                linearLayout.addView(frameLayout, eff.t(-1, 36, 51, 24, 6, 24, 0));
                TextView textView = new TextView(context);
                TextView k = hd9.k(context, 1, 16.0f);
                f8c.X(k, d7c.n5, jnbVar2.K0);
                k.setMaxLines(1);
                k.setLines(1);
                k.setText("t.me/addstickers/");
                k.setInputType(16385);
                k.setGravity(51);
                k.setSingleLine(true);
                k.setVisibility(4);
                k.setImeOptions(6);
                k.setPadding(0, cn.M(4.0f), 0, 0);
                frameLayout.addView(k, eff.e(-2, 36, 51));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                editTextBoldCursor.setBackground(null);
                f8c.F(editTextBoldCursor, d7c.o5, d7c.p5, d7c.k7, null);
                editTextBoldCursor.setTextSize(1, 16.0f);
                f8c.X(editTextBoldCursor, d7c.d5, jnbVar2.K0);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setLines(1);
                editTextBoldCursor.setInputType(16385);
                editTextBoldCursor.setGravity(51);
                editTextBoldCursor.setSingleLine(true);
                editTextBoldCursor.setImeOptions(5);
                f8c.l(editTextBoldCursor, 30, d7c.A6, jnbVar2.K0);
                editTextBoldCursor.setCursorSize(cn.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setPadding(0, cn.M(4.0f), 0, 0);
                editTextBoldCursor.addTextChangedListener(new yf8(jnbVar2, iArr, textView, editTextBoldCursor));
                frameLayout.addView(editTextBoldCursor, eff.e(-1, 36, 51));
                editTextBoldCursor.setOnEditorActionListener(new vm4(alertDialog$Builder, (byte) 3));
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                alertDialog$Builder.g(uo6.M0(2131752532, null), new um4(editTextBoldCursor, (byte) 5));
                textView.setText(cn.W2(uo6.M0(2131748880, null)));
                textView.setTextSize(1, 14.0f);
                textView.setPadding(cn.M(23.0f), cn.M(12.0f), cn.M(23.0f), cn.M(6.0f));
                f8c.X(textView, d7c.k5, jnbVar2.K0);
                linearLayout.addView(textView, eff.o(-1, -2));
                efVar.setOnShowListener(new wm4(editTextBoldCursor, (byte) 3));
                efVar.show();
                editTextBoldCursor.requestFocus();
                efVar.d(-1).setOnClickListener(new sh(jnbVar2, iArr, editTextBoldCursor, textView, k, alertDialog$Builder, (byte) 4));
                break;
        }
    }
}
