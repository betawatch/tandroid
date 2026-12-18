// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupWindow;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u0 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ u0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                y0 y0Var = (y0) obj;
                q qVar = ((z0) obj2).w;
                if (qVar != null) {
                    break;
                }
                break;
            case 1:
                z30 z30Var = (z30) obj2;
                float f = MediaController.x().u0;
                x7 x7Var = z30Var.P1;
                x7Var.e(false, f);
                m7c.h(j6c.A8, (f6c) obj, x7Var);
                z30Var.Q0(false);
                t7 t7Var = z30Var.N1;
                t7Var.setDimMenu(0.15f);
                t7Var.U(x7Var, null);
                ep7.f1().edit().putInt("speedhint", -15).apply();
                break;
            case 2:
                w55 w55Var = (w55) obj2;
                String str = (String) obj;
                w55Var.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Throwable unused) {
                }
                m55 m55Var = (m55) w55Var.a.b;
                m55Var.x.U0(str);
                if (str.equalsIgnoreCase(m55Var.z)) {
                    m55Var.z = null;
                }
                m55Var.m();
                break;
            case 3:
                w55 w55Var2 = (w55) obj2;
                t55 t55Var = (t55) obj;
                w55Var2.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Throwable unused2) {
                }
                br4 br4Var = w55Var2.a;
                long j = t55Var.a;
                m55 m55Var2 = (m55) br4Var.b;
                hn4 hn4Var = m55Var2.x;
                HashMap I0 = hn4Var.I0();
                if (I0.remove(Long.valueOf(j)) != null) {
                    hn4Var.W0(I0);
                }
                m55Var2.m();
                break;
            case 4:
                y56 y56Var = (y56) obj2;
                ((gj3) obj).run();
                if (y56Var.Q) {
                    y56Var.v();
                    break;
                }
                break;
            case 5:
                pz7 pz7Var = (pz7) obj2;
                if (cm.g(((qz7) obj).f)) {
                    d51.b0(pz7Var).k(false).j();
                    break;
                }
                break;
            case 6:
                xl8 xl8Var = (xl8) obj2;
                kub kubVar = (kub) obj;
                dk8 dk8Var = xl8Var.d3;
                if (dk8Var != null) {
                    cm.r(dk8Var);
                    xl8Var.d3 = null;
                }
                hwa.G(true);
                pr5 pr5Var = xl8Var.l0;
                if (pr5Var != null) {
                    pr5Var.f(true);
                }
                hk9 hk9Var = xl8Var.V2;
                if (hk9Var == null) {
                    hk9 hk9Var2 = new hk9(2, xl8Var.g2, new mw0(xl8Var.f0, (byte) 7), xl8Var.getContext(), LaunchActivity.Q());
                    xl8Var.V2 = hk9Var2;
                    hk9Var2.setPadding(0, 0, 0, cm.M(22.0f));
                    xl8Var.addView(xl8Var.V2, xl8Var.getChildCount() - 1, zdf.d(-2, 74.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                    xl8Var.V2.setVisibility(8);
                    xl8Var.V2.setDelegate(new dl8(xl8Var));
                    xl8Var.V2.m(null, null, true);
                } else {
                    xl8Var.bringChildToFront(hk9Var);
                    xl8Var.V2.k();
                }
                xl8Var.V2.setFragment(LaunchActivity.Q());
                kubVar.s.dispatchTouchEvent(cm.S());
                xl8Var.Q0(true);
                break;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                y93 y93Var = (y93) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                ug7 ug7Var = photoViewer.V4;
                if (ug7Var != null) {
                    if (cm.g(ug7Var.T0)) {
                        new d51(p31.a(photoViewer.I), y93Var).k(false).j();
                    }
                    break;
                }
                break;
            case 8:
                final ProfileActivity profileActivity = (ProfileActivity) obj2;
                ImageView imageView = (ImageView) obj;
                RectF rectF = ProfileActivity.v7;
                o8 b4 = ze0.b(profileActivity, imageView, profileActivity.a(), profileActivity.j1, profileActivity.D0);
                if (b4 != null) {
                    b4.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: m59
                        @Override // android.widget.PopupWindow.OnDismissListener
                        public final void onDismiss() {
                            byte b5 = b2;
                            ProfileActivity profileActivity2 = profileActivity;
                            switch (b5) {
                                case 0:
                                    RectF rectF2 = ProfileActivity.v7;
                                    profileActivity2.d2(0.0f);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.v7;
                                    profileActivity2.d2(0.0f);
                                    break;
                            }
                        }
                    });
                    profileActivity.A0 = imageView;
                    profileActivity.d2(0.3f);
                    UndoView undoView = profileActivity.P;
                    if (undoView != null) {
                        undoView.d(1, true);
                    }
                    break;
                }
                break;
            case 9:
                final ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                View view2 = (View) obj;
                RectF rectF2 = ProfileActivity.v7;
                o8 b5 = ze0.b(profileActivity2, view2, profileActivity2.a(), profileActivity2.j1, profileActivity2.D0);
                if (b5 != null) {
                    b5.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: m59
                        @Override // android.widget.PopupWindow.OnDismissListener
                        public final void onDismiss() {
                            byte b52 = b3;
                            ProfileActivity profileActivity22 = profileActivity2;
                            switch (b52) {
                                case 0:
                                    RectF rectF22 = ProfileActivity.v7;
                                    profileActivity22.d2(0.0f);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.v7;
                                    profileActivity22.d2(0.0f);
                                    break;
                            }
                        }
                    });
                    profileActivity2.A0 = view2;
                    profileActivity2.d2(0.3f);
                    UndoView undoView2 = profileActivity2.P;
                    if (undoView2 != null) {
                        undoView2.d(1, true);
                    }
                    break;
                }
                break;
            default:
                xib xibVar = (xib) obj2;
                lg6 lg6Var = (lg6) obj;
                yib yibVar = xibVar.d;
                is4 is4Var = xibVar.a;
                if (is4Var.c) {
                    yibVar.f();
                    ArrayList arrayList = yibVar.n;
                    ih0 ih0Var = yibVar.c;
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        ((xib) arrayList.get(i)).a.setChecked(false);
                        ((xib) arrayList.get(i)).b.n = false;
                        if (yibVar.r.c > 0 && i < ih0Var.d.size()) {
                            ((lg6) ih0Var.d.get(i)).n = false;
                        }
                    }
                    is4Var.setChecked(true);
                    lg6Var.n = true;
                    yibVar.b.z();
                    if (yibVar.r.c > 0) {
                        ((lg6) ih0Var.d.get(xibVar.c)).n = true;
                        ih0Var.z();
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
