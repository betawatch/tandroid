// default package

import android.graphics.Rect;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ArticleViewer$WindowView;
import org.telegram.ui.o;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class aw implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o b;

    public /* synthetic */ aw(o oVar, byte b) {
        this.a = b;
        this.b = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArticleViewer$WindowView articleViewer$WindowView;
        qob qobVar;
        byte b = this.a;
        byte b2 = 0;
        o oVar = this.b;
        switch (b) {
            case 0:
                if (oVar.L0 && (articleViewer$WindowView = oVar.g0) != null) {
                    oVar.L0 = false;
                    if (oVar.b != null) {
                        try {
                            articleViewer$WindowView.performHapticFeedback(0, 2);
                        } catch (Exception unused) {
                        }
                        oVar.X(((eob) oVar.b.i).b);
                        oVar.b = null;
                        oVar.d = null;
                        View view = oVar.f;
                        if (view != null) {
                            view.invalidate();
                            break;
                        }
                    } else {
                        View view2 = oVar.f;
                        if (view2 != null && oVar.Q0.e0(view2)) {
                            if (oVar.f.getTag() == null || oVar.f.getTag() != "bottomSheet" || (qobVar = oVar.R0) == null) {
                                oVar.Q0.k0();
                            } else {
                                qobVar.k0();
                            }
                            if (oVar.Q0.w()) {
                                try {
                                    oVar.g0.performHapticFeedback(0, 2);
                                    break;
                                } catch (Exception unused2) {
                                    return;
                                }
                            }
                        } else if (oVar.d != null && oVar.f != null) {
                            try {
                                oVar.g0.performHapticFeedback(0, 2);
                            } catch (Exception unused3) {
                            }
                            int[] iArr = new int[2];
                            oVar.f.getLocationInWindow(iArr);
                            byte b3 = 1;
                            int M = (iArr[1] + oVar.e) - gl.M(54.0f);
                            if (M < 0) {
                                M = 0;
                            }
                            oVar.f.invalidate();
                            oVar.h = true;
                            View view3 = oVar.f;
                            m8 m8Var = oVar.I;
                            if (m8Var == null || !m8Var.isShowing()) {
                                if (oVar.C0 == null) {
                                    oVar.E0 = new Rect();
                                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(oVar.M, null);
                                    oVar.C0 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                                    actionBarPopupWindow$ActionBarPopupWindowLayout.setPadding(gl.M(1.0f), gl.M(1.0f), gl.M(1.0f), gl.M(1.0f));
                                    oVar.C0.setBackgroundDrawable(oVar.M.getResources().getDrawable(R.drawable.menu_copy));
                                    oVar.C0.setAnimationEnabled(false);
                                    oVar.C0.setOnTouchListener(new a7(oVar, (byte) 1));
                                    oVar.C0.setDispatchKeyEventListener(new ws(oVar));
                                    oVar.C0.setShownFromBottom(false);
                                    TextView textView = new TextView(oVar.M);
                                    oVar.D0 = textView;
                                    int i = pqb.i6;
                                    hf0 f0 = pqb.f0(pqb.w0(null, i, false), 2, -1);
                                    jrb M2 = nrb.M(i);
                                    textView.setBackground(f0);
                                    nrb.j(textView, f0, null, M2, null);
                                    oVar.D0.setGravity(16);
                                    oVar.D0.setPadding(gl.M(20.0f), 0, gl.M(20.0f), 0);
                                    oVar.D0.setTextSize(1, 15.0f);
                                    oVar.D0.setTypeface(gl.o());
                                    oVar.D0.setText(sc6.M0(2131751724, null).toUpperCase());
                                    oVar.D0.setOnClickListener(new vs(oVar, (byte) 5));
                                    oVar.C0.addView(oVar.D0, que.c(48.0f, -2));
                                    m8 m8Var2 = new m8(oVar.C0, -2, -2);
                                    oVar.I = m8Var2;
                                    m8Var2.b = false;
                                    m8Var2.setAnimationStyle(R.style.PopupContextAnimation);
                                    oVar.I.setOutsideTouchable(true);
                                    oVar.I.setClippingEnabled(true);
                                    oVar.I.setInputMethodMode(2);
                                    oVar.I.setSoftInputMode(0);
                                    oVar.I.getContentView().setFocusableInTouchMode(true);
                                    oVar.I.setOnDismissListener(new x6(oVar, b3));
                                }
                                nrb.X(oVar.D0, pqb.E8, null);
                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = oVar.C0;
                                if (actionBarPopupWindow$ActionBarPopupWindowLayout2 != null) {
                                    nrb.h(pqb.G8, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                                }
                                oVar.C0.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31));
                                oVar.I.setFocusable(true);
                                oVar.I.showAtLocation(view3, 48, 0, M);
                                oVar.I.h();
                            } else {
                                oVar.I.d(true);
                            }
                            oVar.v0[0].b.setLayoutFrozen(true);
                            oVar.v0[0].b.setLayoutFrozen(false);
                            break;
                        }
                    }
                }
                break;
            default:
                aw awVar = oVar.M0;
                if (awVar == null) {
                    awVar = new aw(oVar, b2);
                    oVar.M0 = awVar;
                }
                ArticleViewer$WindowView articleViewer$WindowView2 = oVar.g0;
                if (articleViewer$WindowView2 != null) {
                    articleViewer$WindowView2.postDelayed(awVar, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                    break;
                }
                break;
        }
    }
}
