// default package

import android.R;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ol4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xl4 b;

    public /* synthetic */ ol4(xl4 xl4Var, byte b) {
        this.a = b;
        this.b = xl4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 6;
        xl4 xl4Var = this.b;
        byte b3 = 1;
        byte b4 = 0;
        switch (b) {
            case 0:
                String str = xl4Var.s;
                if (str != null) {
                    cm.g(str);
                    d51.b0(xl4Var.r).i(on6.M0(2131748603, null)).j();
                    break;
                }
                break;
            case 1:
                xl4 xl4Var2 = this.b;
                FrameLayout frameLayout = xl4Var2.a;
                if (frameLayout.getBackground() instanceof RippleDrawable) {
                    frameLayout.getBackground().setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
                    xl4Var2.postDelayed(new b24(xl4Var2, (byte) 24), 180L);
                }
                float[] fArr = xl4Var2.H;
                if (xl4Var2.y == null && xl4Var2.s != null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(xl4Var2.getContext(), null);
                    c8 c8Var = new c8(xl4Var2.getContext(), true, false);
                    c8Var.k(on6.M0(2131751223, null), org.telegram.messenger.beta.R.drawable.msg_edit, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var, zdf.o(-1, 48));
                    c8Var.setOnClickListener(new ol4(xl4Var2, (byte) 4));
                    c8 c8Var2 = new c8(xl4Var2.getContext(), false, false);
                    c8Var2.k(on6.M0(2131750399, null), org.telegram.messenger.beta.R.drawable.msg_qrcode, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, zdf.o(-1, 48));
                    c8Var2.setOnClickListener(new ol4(xl4Var2, (byte) 5));
                    c8 c8Var3 = new c8(xl4Var2.getContext(), false, true);
                    c8Var3.k(on6.M0(2131751493, null), org.telegram.messenger.beta.R.drawable.msg_delete, null);
                    int i = j6c.j7;
                    c8Var3.c(i, i);
                    c8Var3.i(0.12f, i);
                    c8Var3.setOnClickListener(new ol4(xl4Var2, b2));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var3, zdf.o(-1, 48));
                    FrameLayout overlayContainerView = xl4Var2.r.getParentLayout().getOverlayContainerView();
                    if (overlayContainerView != null) {
                        rl4.a(frameLayout, overlayContainerView, fArr);
                        float f = fArr[1];
                        ea1 ea1Var = new ea1(xl4Var2, xl4Var2.getContext(), overlayContainerView, (byte) 6);
                        jb jbVar = new jb(ea1Var, (byte) 3);
                        overlayContainerView.getViewTreeObserver().addOnPreDrawListener(jbVar);
                        overlayContainerView.addView(ea1Var, zdf.c(-1.0f, -1));
                        float f2 = 0.0f;
                        ea1Var.setAlpha(0.0f);
                        ea1Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), 0));
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        xl4Var2.y = o8Var;
                        o8Var.setOnDismissListener(new pl4(xl4Var2, ea1Var, overlayContainerView, jbVar, (byte) 0));
                        xl4Var2.y.setOutsideTouchable(true);
                        xl4Var2.y.setFocusable(true);
                        xl4Var2.y.setBackgroundDrawable(new ColorDrawable(0));
                        xl4Var2.y.setAnimationStyle(org.telegram.messenger.beta.R.style.PopupContextAnimation);
                        xl4Var2.y.setInputMethodMode(2);
                        xl4Var2.y.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new b04(xl4Var2, (byte) 19));
                        if (cm.R1()) {
                            f += overlayContainerView.getPaddingTop();
                            f2 = 0.0f - overlayContainerView.getPaddingLeft();
                        }
                        xl4Var2.y.showAtLocation(overlayContainerView, 0, (int) (overlayContainerView.getX() + ((overlayContainerView.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - cm.M(16.0f)) + f2), (int) (overlayContainerView.getY() + f + frameLayout.getMeasuredHeight()));
                        break;
                    }
                }
                break;
            case 2:
                String str2 = xl4Var.s;
                if (str2 != null) {
                    cm.g(str2);
                    d51.b0(xl4Var.r).i(on6.M0(2131748603, null)).j();
                    break;
                }
                break;
            case 3:
                if (xl4Var.s != null) {
                    try {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.putExtra("android.intent.extra.TEXT", xl4Var.s);
                        xl4Var.r.startActivityForResult(Intent.createChooser(intent, on6.M0(2131748795, null)), 500);
                        break;
                    } catch (Exception e) {
                        pj4.g(e, true);
                        return;
                    }
                }
                break;
            case 4:
                xl4 xl4Var3 = this.b;
                o8 o8Var2 = xl4Var3.y;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                }
                zl4 zl4Var = xl4Var3.I.c;
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = zl4Var.d;
                if (tL_exportedChatlistInvite != null && tL_exportedChatlistInvite.url != null) {
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(xl4Var3.getContext());
                    editTextBoldCursor.setBackgroundDrawable(j6c.Q(xl4Var3.getContext()));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xl4Var3.getContext());
                    int i2 = j6c.B5;
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.M = i2;
                    eeVar.V = on6.M0(2131750723, null);
                    alertDialog$Builder.g(on6.M0(2131752564, null), new sl4(editTextBoldCursor, b4));
                    LinearLayout linearLayout = new LinearLayout(xl4Var3.getContext());
                    linearLayout.setOrientation(1);
                    alertDialog$Builder.n(linearLayout);
                    editTextBoldCursor.setTextSize(1, 16.0f);
                    int i3 = j6c.d5;
                    m7c.X(editTextBoldCursor, i3, null);
                    editTextBoldCursor.setMaxLines(1);
                    editTextBoldCursor.setLines(1);
                    editTextBoldCursor.setInputType(16385);
                    editTextBoldCursor.setGravity(51);
                    editTextBoldCursor.setSingleLine(true);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setHint(zl4Var.c.b);
                    m7c.D(editTextBoldCursor, j6c.n5, null);
                    m7c.l(editTextBoldCursor, 30, i3, null);
                    editTextBoldCursor.setCursorSize(cm.M(20.0f));
                    editTextBoldCursor.setCursorWidth(1.5f);
                    editTextBoldCursor.setPadding(0, cm.M(4.0f), 0, 0);
                    linearLayout.addView(editTextBoldCursor, zdf.t(-1, 36, 51, 24, 6, 24, 0));
                    editTextBoldCursor.setOnEditorActionListener(new tl4(alertDialog$Builder, b4));
                    editTextBoldCursor.addTextChangedListener(new wl4(editTextBoldCursor, b4));
                    if (!TextUtils.isEmpty(tL_exportedChatlistInvite.title)) {
                        editTextBoldCursor.setText(tL_exportedChatlistInvite.title);
                        editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    }
                    alertDialog$Builder.j(on6.M0(2131745550, null), new by2(xl4Var3, editTextBoldCursor, alertDialog$Builder, false, (byte) 11));
                    eeVar.setOnShowListener(new ul4(editTextBoldCursor, b4));
                    eeVar.setOnDismissListener(new vl4(editTextBoldCursor, b4));
                    eeVar.show();
                    eeVar.p(j6c.v0(null, i3, false));
                    editTextBoldCursor.requestFocus();
                    break;
                }
                break;
            case 5:
                o8 o8Var3 = xl4Var.y;
                if (o8Var3 != null) {
                    o8Var3.d(true);
                }
                if (xl4Var.s != null) {
                    ke9 ke9Var = new ke9(xl4Var.getContext(), on6.M0(2131748855, null), xl4Var.s, on6.M0(2131746112, null), false);
                    ke9Var.x0();
                    ke9Var.show();
                    break;
                }
                break;
            default:
                o8 o8Var4 = xl4Var.y;
                if (o8Var4 != null) {
                    o8Var4.d(true);
                }
                TL_chatlists.TL_chatlists_deleteExportedInvite tL_chatlists_deleteExportedInvite = new TL_chatlists.TL_chatlists_deleteExportedInvite();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tL_chatlists_deleteExportedInvite.chatlist = tL_inputChatlistDialogFilter;
                zl4 zl4Var2 = xl4Var.I.c;
                tL_inputChatlistDialogFilter.filter_id = zl4Var2.c.a;
                tL_chatlists_deleteExportedInvite.slug = zl4Var2.l0();
                ee eeVar2 = new ee(3, null, xl4Var.getContext());
                eeVar2.r(180L);
                zl4Var2.getConnectionsManager().sendRequest(tL_chatlists_deleteExportedInvite, new i24(xl4Var, eeVar2, b3));
                break;
        }
    }
}
