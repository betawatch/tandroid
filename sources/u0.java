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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
                y40 y40Var = (y40) obj2;
                float f = MediaController.x().u0;
                x7 x7Var = y40Var.P1;
                x7Var.e(false, f);
                hrd.h(fqd.A8, (bqd) obj, x7Var);
                y40Var.R0(false);
                t7 t7Var = y40Var.N1;
                t7Var.setDimMenu(0.15f);
                t7Var.U(x7Var, null);
                wp7.h1().edit().putInt("speedhint", -15).apply();
                break;
            case 2:
                w65 w65Var = (w65) obj2;
                String str = (String) obj;
                w65Var.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Throwable unused) {
                }
                m65 m65Var = (m65) w65Var.a.b;
                m65Var.x.e(str);
                if (str.equalsIgnoreCase(m65Var.z)) {
                    m65Var.z = null;
                }
                m65Var.m();
                break;
            case 3:
                w65 w65Var2 = (w65) obj2;
                t65 t65Var = (t65) obj;
                w65Var2.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Throwable unused2) {
                }
                yo4 yo4Var = w65Var2.a;
                long j = t65Var.a;
                m65 m65Var2 = (m65) yo4Var.b;
                iu4 iu4Var = m65Var2.x;
                HashMap b4 = iu4Var.b();
                if (b4.remove(Long.valueOf(j)) != null) {
                    iu4Var.f(b4);
                }
                m65Var2.m();
                break;
            case 4:
                w66 w66Var = (w66) obj2;
                ((tj3) obj).run();
                if (w66Var.Q) {
                    w66Var.v();
                    break;
                }
                break;
            case 5:
                k08 k08Var = (k08) obj2;
                if (an.g(((l08) obj).f)) {
                    w51.b0(k08Var).k(false).j();
                    break;
                }
                break;
            case 6:
                fm8 fm8Var = (fm8) obj2;
                gvb gvbVar = (gvb) obj;
                lk8 lk8Var = fm8Var.d3;
                if (lk8Var != null) {
                    an.r(lk8Var);
                    fm8Var.d3 = null;
                }
                pwa.I(true);
                ls5 ls5Var = fm8Var.l0;
                if (ls5Var != null) {
                    ls5Var.f(true);
                }
                wk9 wk9Var = fm8Var.V2;
                if (wk9Var == null) {
                    wk9 wk9Var2 = new wk9(2, fm8Var.g2, new gx0(fm8Var.f0, (byte) 7), fm8Var.getContext(), LaunchActivity.R());
                    fm8Var.V2 = wk9Var2;
                    wk9Var2.setPadding(0, 0, 0, an.M(22.0f));
                    fm8Var.addView(fm8Var.V2, fm8Var.getChildCount() - 1, hyg.d(-2, 74.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                    fm8Var.V2.setVisibility(8);
                    fm8Var.V2.setDelegate(new ll8(fm8Var));
                    fm8Var.V2.m(null, null, true);
                } else {
                    fm8Var.bringChildToFront(wk9Var);
                    fm8Var.V2.k();
                }
                fm8Var.V2.setFragment(LaunchActivity.R());
                gvbVar.s.dispatchTouchEvent(an.S());
                fm8Var.Q0(true);
                break;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                ta3 ta3Var = (ta3) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                hh7 hh7Var = photoViewer.V4;
                if (hh7Var != null) {
                    if (an.g(hh7Var.T0)) {
                        new w51(i41.a(photoViewer.I), ta3Var).k(false).j();
                    }
                    break;
                }
                break;
            case 8:
                final ProfileActivity profileActivity = (ProfileActivity) obj2;
                ImageView imageView = (ImageView) obj;
                RectF rectF = ProfileActivity.o7;
                o8 b5 = xf0.b(profileActivity, imageView, profileActivity.a(), profileActivity.j1, profileActivity.D0);
                if (b5 != null) {
                    b5.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: r59
                        @Override // android.widget.PopupWindow.OnDismissListener
                        public final void onDismiss() {
                            byte b6 = b2;
                            ProfileActivity profileActivity2 = profileActivity;
                            switch (b6) {
                                case 0:
                                    RectF rectF2 = ProfileActivity.o7;
                                    profileActivity2.d2(0.0f);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.o7;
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
                RectF rectF2 = ProfileActivity.o7;
                o8 b6 = xf0.b(profileActivity2, view2, profileActivity2.a(), profileActivity2.j1, profileActivity2.D0);
                if (b6 != null) {
                    b6.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: r59
                        @Override // android.widget.PopupWindow.OnDismissListener
                        public final void onDismiss() {
                            byte b62 = b3;
                            ProfileActivity profileActivity22 = profileActivity2;
                            switch (b62) {
                                case 0:
                                    RectF rectF22 = ProfileActivity.o7;
                                    profileActivity22.d2(0.0f);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.o7;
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
                pjb pjbVar = (pjb) obj2;
                lh6 lh6Var = (lh6) obj;
                qjb qjbVar = pjbVar.d;
                gt4 gt4Var = pjbVar.a;
                if (gt4Var.c) {
                    qjbVar.f();
                    ArrayList arrayList = qjbVar.n;
                    gi0 gi0Var = qjbVar.c;
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        ((pjb) arrayList.get(i)).a.setChecked(false);
                        ((pjb) arrayList.get(i)).b.n = false;
                        if (qjbVar.r.c > 0 && i < gi0Var.d.size()) {
                            ((lh6) gi0Var.d.get(i)).n = false;
                        }
                    }
                    gt4Var.setChecked(true);
                    lh6Var.n = true;
                    qjbVar.b.z();
                    if (qjbVar.r.c > 0) {
                        ((lh6) gi0Var.d.get(pjbVar.c)).n = true;
                        gi0Var.z();
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
