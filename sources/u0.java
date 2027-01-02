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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
                d40 d40Var = (d40) obj2;
                float f = MediaController.x().u0;
                x7 x7Var = d40Var.P1;
                x7Var.e(false, f);
                fwe.h(eve.A8, (ave) obj, x7Var);
                d40Var.R0(false);
                t7 t7Var = d40Var.N1;
                t7Var.setDimMenu(0.15f);
                t7Var.V(x7Var, null);
                rd7.h1().edit().putInt("speedhint", -15).apply();
                break;
            case 2:
                my4 my4Var = (my4) obj2;
                String str = (String) obj;
                my4Var.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Throwable unused) {
                }
                cy4 cy4Var = (cy4) my4Var.a.b;
                cy4Var.x.e(str);
                if (str.equalsIgnoreCase(cy4Var.z)) {
                    cy4Var.z = null;
                }
                cy4Var.m();
                break;
            case 3:
                my4 my4Var2 = (my4) obj2;
                jy4 jy4Var = (jy4) obj;
                my4Var2.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Throwable unused2) {
                }
                se3 se3Var = my4Var2.a;
                long j = jy4Var.a;
                cy4 cy4Var2 = (cy4) se3Var.b;
                gm4 gm4Var = cy4Var2.x;
                HashMap b4 = gm4Var.b();
                if (b4.remove(Long.valueOf(j)) != null) {
                    gm4Var.f(b4);
                }
                cy4Var2.m();
                break;
            case 4:
                uv5 uv5Var = (uv5) obj2;
                ((fe3) obj).run();
                if (uv5Var.Q) {
                    uv5Var.v();
                    break;
                }
                break;
            case 5:
                eo7 eo7Var = (eo7) obj2;
                if (pm.g(((fo7) obj).f)) {
                    d41.b0(eo7Var).k(false).j();
                    break;
                }
                break;
            case 6:
                f98 f98Var = (f98) obj2;
                v9b v9bVar = (v9b) obj;
                r78 r78Var = f98Var.d3;
                if (r78Var != null) {
                    pm.r(r78Var);
                    f98Var.d3 = null;
                }
                yda.I(true);
                yh5 yh5Var = f98Var.l0;
                if (yh5Var != null) {
                    yh5Var.f(true);
                }
                o59 o59Var = f98Var.V2;
                if (o59Var == null) {
                    o59 o59Var2 = new o59(2, f98Var.g2, new rv0(f98Var.f0, (byte) 7), f98Var.getContext(), LaunchActivity.R());
                    f98Var.V2 = o59Var2;
                    o59Var2.setPadding(0, 0, 0, pm.M(22.0f));
                    f98Var.addView(f98Var.V2, f98Var.getChildCount() - 1, f2i.d(-2, 74.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                    f98Var.V2.setVisibility(8);
                    f98Var.V2.setDelegate(new h88(f98Var));
                    f98Var.V2.m(null, null, true);
                } else {
                    f98Var.bringChildToFront(o59Var);
                    f98Var.V2.k();
                }
                f98Var.V2.setFragment(LaunchActivity.R());
                v9bVar.s.dispatchTouchEvent(pm.S());
                f98Var.Q0(true);
                break;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                e53 e53Var = (e53) obj;
                Drawable[] drawableArr = PhotoViewer.m9;
                n57 n57Var = photoViewer.V4;
                if (n57Var != null) {
                    if (pm.g(n57Var.T0)) {
                        new d41(r21.a(photoViewer.I), e53Var).k(false).j();
                    }
                    break;
                }
                break;
            case 8:
                final ProfileActivity profileActivity = (ProfileActivity) obj2;
                ImageView imageView = (ImageView) obj;
                RectF rectF = ProfileActivity.o7;
                o8 b5 = e2h.b(profileActivity, imageView, profileActivity.a(), profileActivity.j1, profileActivity.D0);
                if (b5 != null) {
                    b5.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: rr8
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
                        undoView.d(true, 1);
                    }
                    break;
                }
                break;
            case 9:
                final ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                View view2 = (View) obj;
                RectF rectF2 = ProfileActivity.o7;
                o8 b6 = e2h.b(profileActivity2, view2, profileActivity2.a(), profileActivity2.j1, profileActivity2.D0);
                if (b6 != null) {
                    b6.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: rr8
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
                        undoView2.d(true, 1);
                    }
                    break;
                }
                break;
            default:
                fza fzaVar = (fza) obj2;
                x56 x56Var = (x56) obj;
                gza gzaVar = fzaVar.d;
                el4 el4Var = fzaVar.a;
                if (el4Var.c) {
                    gzaVar.f();
                    ArrayList arrayList = gzaVar.n;
                    gh0 gh0Var = gzaVar.c;
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        ((fza) arrayList.get(i)).a.setChecked(false);
                        ((fza) arrayList.get(i)).b.n = false;
                        if (gzaVar.r.c > 0 && i < gh0Var.d.size()) {
                            ((x56) gh0Var.d.get(i)).n = false;
                        }
                    }
                    el4Var.setChecked(true);
                    x56Var.n = true;
                    gzaVar.b.z();
                    if (gzaVar.r.c > 0) {
                        ((x56) gh0Var.d.get(fzaVar.c)).n = true;
                        gh0Var.z();
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
