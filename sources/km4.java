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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class km4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tm4 b;

    public /* synthetic */ km4(tm4 tm4Var, byte b) {
        this.a = b;
        this.b = tm4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 6;
        tm4 tm4Var = this.b;
        byte b4 = 0;
        switch (b) {
            case 0:
                String str = tm4Var.s;
                if (str != null) {
                    an.g(str);
                    w51.b0(tm4Var.r).i(oo6.M0(2131748560, null)).j();
                    break;
                }
                break;
            case 1:
                tm4 tm4Var2 = this.b;
                FrameLayout frameLayout = tm4Var2.a;
                if (frameLayout.getBackground() instanceof RippleDrawable) {
                    frameLayout.getBackground().setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
                    tm4Var2.postDelayed(new f24((Object) tm4Var2, (byte) 27), 180L);
                }
                float[] fArr = tm4Var2.H;
                if (tm4Var2.y == null && tm4Var2.s != null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(tm4Var2.getContext(), null);
                    c8 c8Var = new c8(tm4Var2.getContext(), true, false);
                    c8Var.k(oo6.M0(2131751187, null), org.telegram.messenger.beta.R.drawable.msg_edit, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var, hyg.o(-1, 48));
                    c8Var.setOnClickListener(new km4(tm4Var2, (byte) 4));
                    c8 c8Var2 = new c8(tm4Var2.getContext(), false, false);
                    c8Var2.k(oo6.M0(2131750352, null), org.telegram.messenger.beta.R.drawable.msg_qrcode, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, hyg.o(-1, 48));
                    c8Var2.setOnClickListener(new km4(tm4Var2, (byte) 5));
                    c8 c8Var3 = new c8(tm4Var2.getContext(), false, true);
                    c8Var3.k(oo6.M0(2131751457, null), org.telegram.messenger.beta.R.drawable.msg_delete, null);
                    int i = fqd.j7;
                    c8Var3.c(i, i);
                    c8Var3.i(0.12f, i);
                    c8Var3.setOnClickListener(new km4(tm4Var2, b3));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var3, hyg.o(-1, 48));
                    FrameLayout overlayContainerView = tm4Var2.r.getParentLayout().getOverlayContainerView();
                    if (overlayContainerView != null) {
                        nm4.a(frameLayout, overlayContainerView, fArr);
                        float f = fArr[1];
                        xa1 xa1Var = new xa1(tm4Var2, tm4Var2.getContext(), overlayContainerView, (byte) 6);
                        jb jbVar = new jb(xa1Var, (byte) 3);
                        overlayContainerView.getViewTreeObserver().addOnPreDrawListener(jbVar);
                        overlayContainerView.addView(xa1Var, hyg.c(-1.0f, -1));
                        float f2 = 0.0f;
                        xa1Var.setAlpha(0.0f);
                        xa1Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), 0));
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        tm4Var2.y = o8Var;
                        o8Var.setOnDismissListener(new lm4(tm4Var2, xa1Var, overlayContainerView, jbVar, (byte) 0));
                        tm4Var2.y.setOutsideTouchable(true);
                        tm4Var2.y.setFocusable(true);
                        tm4Var2.y.setBackgroundDrawable(new ColorDrawable(0));
                        tm4Var2.y.setAnimationStyle(org.telegram.messenger.beta.R.style.PopupContextAnimation);
                        tm4Var2.y.setInputMethodMode(2);
                        tm4Var2.y.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new tx3(tm4Var2, (byte) 22));
                        if (an.S1()) {
                            f += overlayContainerView.getPaddingTop();
                            f2 = 0.0f - overlayContainerView.getPaddingLeft();
                        }
                        tm4Var2.y.showAtLocation(overlayContainerView, 0, (int) (overlayContainerView.getX() + ((overlayContainerView.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - an.M(16.0f)) + f2), (int) (overlayContainerView.getY() + f + frameLayout.getMeasuredHeight()));
                        break;
                    }
                }
                break;
            case 2:
                String str2 = tm4Var.s;
                if (str2 != null) {
                    an.g(str2);
                    w51.b0(tm4Var.r).i(oo6.M0(2131748560, null)).j();
                    break;
                }
                break;
            case 3:
                if (tm4Var.s != null) {
                    try {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.putExtra("android.intent.extra.TEXT", tm4Var.s);
                        tm4Var.r.startActivityForResult(Intent.createChooser(intent, oo6.M0(2131748752, null)), 500);
                        break;
                    } catch (Exception e) {
                        lk4.g(e, true);
                        return;
                    }
                }
                break;
            case 4:
                tm4 tm4Var3 = this.b;
                o8 o8Var2 = tm4Var3.y;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                }
                vm4 vm4Var = tm4Var3.I.c;
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = vm4Var.d;
                if (tL_exportedChatlistInvite != null && tL_exportedChatlistInvite.url != null) {
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(tm4Var3.getContext());
                    editTextBoldCursor.setBackgroundDrawable(fqd.R(tm4Var3.getContext()));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tm4Var3.getContext());
                    int i2 = fqd.B5;
                    df dfVar = alertDialog$Builder.a;
                    dfVar.M = i2;
                    dfVar.V = oo6.M0(2131750687, null);
                    alertDialog$Builder.g(oo6.M0(2131752532, null), new om4(editTextBoldCursor, b4));
                    LinearLayout linearLayout = new LinearLayout(tm4Var3.getContext());
                    linearLayout.setOrientation(1);
                    alertDialog$Builder.n(linearLayout);
                    editTextBoldCursor.setTextSize(1, 16.0f);
                    int i3 = fqd.d5;
                    hrd.X(editTextBoldCursor, i3, null);
                    editTextBoldCursor.setMaxLines(1);
                    editTextBoldCursor.setLines(1);
                    editTextBoldCursor.setInputType(16385);
                    editTextBoldCursor.setGravity(51);
                    editTextBoldCursor.setSingleLine(true);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setHint(vm4Var.c.b);
                    hrd.D(editTextBoldCursor, fqd.n5, null);
                    hrd.l(editTextBoldCursor, 30, i3, null);
                    editTextBoldCursor.setCursorSize(an.M(20.0f));
                    editTextBoldCursor.setCursorWidth(1.5f);
                    editTextBoldCursor.setPadding(0, an.M(4.0f), 0, 0);
                    linearLayout.addView(editTextBoldCursor, hyg.t(-1, 36, 51, 24, 6, 24, 0));
                    editTextBoldCursor.setOnEditorActionListener(new pm4(alertDialog$Builder, b4));
                    editTextBoldCursor.addTextChangedListener(new sm4(editTextBoldCursor, (byte) 0));
                    if (!TextUtils.isEmpty(tL_exportedChatlistInvite.title)) {
                        editTextBoldCursor.setText(tL_exportedChatlistInvite.title);
                        editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    }
                    alertDialog$Builder.j(oo6.M0(2131745508, null), new vy2(tm4Var3, editTextBoldCursor, alertDialog$Builder, false, (byte) 11));
                    dfVar.setOnShowListener(new qm4(editTextBoldCursor, b4));
                    dfVar.setOnDismissListener(new rm4(editTextBoldCursor, (byte) 0));
                    dfVar.show();
                    dfVar.p(fqd.v0(null, i3, false));
                    editTextBoldCursor.requestFocus();
                    break;
                }
                break;
            case 5:
                o8 o8Var3 = tm4Var.y;
                if (o8Var3 != null) {
                    o8Var3.d(true);
                }
                if (tm4Var.s != null) {
                    ze9 ze9Var = new ze9(tm4Var.getContext(), oo6.M0(2131748812, null), tm4Var.s, oo6.M0(2131746070, null), false);
                    ze9Var.z0();
                    ze9Var.show();
                    break;
                }
                break;
            default:
                o8 o8Var4 = tm4Var.y;
                if (o8Var4 != null) {
                    o8Var4.d(true);
                }
                vyc vycVar = new vyc();
                t2c t2cVar = new t2c();
                vycVar.chatlist = t2cVar;
                vm4 vm4Var2 = tm4Var.I.c;
                t2cVar.filter_id = vm4Var2.c.a;
                vycVar.slug = vm4Var2.m0();
                df dfVar2 = new df(3, null, tm4Var.getContext());
                dfVar2.r(180L);
                vm4Var2.getConnectionsManager().sendRequest(vycVar, new k34(tm4Var, dfVar2, b2));
                break;
        }
    }
}
