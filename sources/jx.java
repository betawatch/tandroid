// default package

import android.graphics.Rect;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ArticleViewer$WindowView;
import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class jx implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;

    public /* synthetic */ jx(l lVar, byte b) {
        this.a = b;
        this.b = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArticleViewer$WindowView articleViewer$WindowView;
        che cheVar;
        byte b = this.a;
        byte b2 = 0;
        l lVar = this.b;
        switch (b) {
            case 0:
                if (lVar.O0 && (articleViewer$WindowView = lVar.j0) != null) {
                    lVar.O0 = false;
                    if (lVar.b != null) {
                        try {
                            articleViewer$WindowView.performHapticFeedback(0, 2);
                        } catch (Exception unused) {
                        }
                        lVar.X(((qge) lVar.b.i).b);
                        lVar.b = null;
                        lVar.d = null;
                        View view = lVar.f;
                        if (view != null) {
                            view.invalidate();
                            break;
                        }
                    } else {
                        View view2 = lVar.f;
                        if (view2 != null && lVar.T0.e0(view2)) {
                            if (lVar.f.getTag() == null || lVar.f.getTag() != "bottomSheet" || (cheVar = lVar.U0) == null) {
                                lVar.T0.k0();
                            } else {
                                cheVar.k0();
                            }
                            if (lVar.T0.w()) {
                                try {
                                    lVar.j0.performHapticFeedback(0, 2);
                                    break;
                                } catch (Exception unused2) {
                                    return;
                                }
                            }
                        } else if (lVar.d != null && lVar.f != null) {
                            try {
                                lVar.j0.performHapticFeedback(0, 2);
                            } catch (Exception unused3) {
                            }
                            int[] iArr = new int[2];
                            lVar.f.getLocationInWindow(iArr);
                            byte b3 = 1;
                            int M = (iArr[1] + lVar.e) - nm.M(54.0f);
                            if (M < 0) {
                                M = 0;
                            }
                            lVar.f.invalidate();
                            lVar.h = true;
                            View view3 = lVar.f;
                            m8 m8Var = lVar.L;
                            if (m8Var == null || !m8Var.isShowing()) {
                                if (lVar.F0 == null) {
                                    lVar.H0 = new Rect();
                                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(lVar.P, null);
                                    lVar.F0 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                                    actionBarPopupWindow$ActionBarPopupWindowLayout.setPadding(nm.M(1.0f), nm.M(1.0f), nm.M(1.0f), nm.M(1.0f));
                                    lVar.F0.setBackgroundDrawable(lVar.P.getResources().getDrawable(R.drawable.menu_copy));
                                    lVar.F0.setAnimationEnabled(false);
                                    lVar.F0.setOnTouchListener(new b7(lVar, (byte) 1));
                                    lVar.F0.setDispatchKeyEventListener(new iu(lVar));
                                    lVar.F0.setShownFromBottom(false);
                                    TextView textView = new TextView(lVar.P);
                                    lVar.G0 = textView;
                                    int i = aje.c6;
                                    wu9 d0 = aje.d0(aje.v0(null, i, false), 2, -1);
                                    yje M2 = cke.M(i);
                                    textView.setBackground(d0);
                                    cke.j(textView, d0, null, M2, null);
                                    lVar.G0.setGravity(16);
                                    lVar.G0.setPadding(nm.M(20.0f), 0, nm.M(20.0f), 0);
                                    lVar.G0.setTextSize(1, 15.0f);
                                    lVar.G0.setTypeface(nm.o());
                                    lVar.G0.setText(ki6.M0(2131751690, null).toUpperCase());
                                    lVar.G0.setOnClickListener(new hu(lVar, (byte) 5));
                                    lVar.F0.addView(lVar.G0, nqh.c(48.0f, -2));
                                    m8 m8Var2 = new m8(lVar.F0, -2, -2);
                                    lVar.L = m8Var2;
                                    m8Var2.b = false;
                                    m8Var2.setAnimationStyle(R.style.PopupContextAnimation);
                                    lVar.L.setOutsideTouchable(true);
                                    lVar.L.setClippingEnabled(true);
                                    lVar.L.setInputMethodMode(2);
                                    lVar.L.setSoftInputMode(0);
                                    lVar.L.getContentView().setFocusableInTouchMode(true);
                                    lVar.L.setOnDismissListener(new y6(lVar, b3));
                                }
                                cke.X(lVar.G0, aje.y8, null);
                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = lVar.F0;
                                if (actionBarPopupWindow$ActionBarPopupWindowLayout2 != null) {
                                    cke.h(aje.A8, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                                }
                                lVar.F0.measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31));
                                lVar.L.setFocusable(true);
                                lVar.L.showAtLocation(view3, 48, 0, M);
                                lVar.L.h();
                            } else {
                                lVar.L.d(true);
                            }
                            lVar.y0[0].b.setLayoutFrozen(true);
                            lVar.y0[0].b.setLayoutFrozen(false);
                            break;
                        }
                    }
                }
                break;
            default:
                jx jxVar = lVar.P0;
                if (jxVar == null) {
                    jxVar = new jx(lVar, b2);
                    lVar.P0 = jxVar;
                }
                ArticleViewer$WindowView articleViewer$WindowView2 = lVar.j0;
                if (articleViewer$WindowView2 != null) {
                    articleViewer$WindowView2.postDelayed(jxVar, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                    break;
                }
                break;
        }
    }
}
