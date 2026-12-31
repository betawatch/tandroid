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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
                e40 e40Var = (e40) obj2;
                float f = MediaController.x().u0;
                x7 x7Var = e40Var.P1;
                x7Var.e(false, f);
                bwe.h(ave.A8, (wue) obj, x7Var);
                e40Var.R0(false);
                t7 t7Var = e40Var.N1;
                t7Var.setDimMenu(0.15f);
                t7Var.V(x7Var, null);
                gg7.h1().edit().putInt("speedhint", -15).apply();
                break;
            case 2:
                h05 h05Var = (h05) obj2;
                String str = (String) obj;
                h05Var.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Throwable unused) {
                }
                xz4 xz4Var = (xz4) h05Var.a.b;
                xz4Var.x.e(str);
                if (str.equalsIgnoreCase(xz4Var.z)) {
                    xz4Var.z = null;
                }
                xz4Var.m();
                break;
            case 3:
                h05 h05Var2 = (h05) obj2;
                e05 e05Var = (e05) obj;
                h05Var2.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Throwable unused2) {
                }
                ej4 ej4Var = h05Var2.a;
                long j = e05Var.a;
                xz4 xz4Var2 = (xz4) ej4Var.b;
                ao4 ao4Var = xz4Var2.x;
                HashMap b4 = ao4Var.b();
                if (b4.remove(Long.valueOf(j)) != null) {
                    ao4Var.f(b4);
                }
                xz4Var2.m();
                break;
            case 4:
                wx5 wx5Var = (wx5) obj2;
                ((jf3) obj).run();
                if (wx5Var.Q) {
                    wx5Var.v();
                    break;
                }
                break;
            case 5:
                rq7 rq7Var = (rq7) obj2;
                if (pm.g(((sq7) obj).f)) {
                    j41.b0(rq7Var).k(false).j();
                    break;
                }
                break;
            case 6:
                xb8 xb8Var = (xb8) obj2;
                efb efbVar = (efb) obj;
                ka8 ka8Var = xb8Var.d3;
                if (ka8Var != null) {
                    pm.r(ka8Var);
                    xb8Var.d3 = null;
                }
                oia.I(true);
                wj5 wj5Var = xb8Var.l0;
                if (wj5Var != null) {
                    wj5Var.f(true);
                }
                c99 c99Var = xb8Var.V2;
                if (c99Var == null) {
                    c99 c99Var2 = new c99(2, xb8Var.g2, new vv0(xb8Var.f0, (byte) 7), xb8Var.getContext(), LaunchActivity.R());
                    xb8Var.V2 = c99Var2;
                    c99Var2.setPadding(0, 0, 0, pm.M(22.0f));
                    xb8Var.addView(xb8Var.V2, xb8Var.getChildCount() - 1, g2i.d(-2, 74.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                    xb8Var.V2.setVisibility(8);
                    xb8Var.V2.setDelegate(new db8(xb8Var));
                    xb8Var.V2.m(null, null, true);
                } else {
                    xb8Var.bringChildToFront(c99Var);
                    xb8Var.V2.k();
                }
                xb8Var.V2.setFragment(LaunchActivity.R());
                efbVar.s.dispatchTouchEvent(pm.S());
                xb8Var.Q0(true);
                break;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                j63 j63Var = (j63) obj;
                Drawable[] drawableArr = PhotoViewer.m9;
                z77 z77Var = photoViewer.V4;
                if (z77Var != null) {
                    if (pm.g(z77Var.T0)) {
                        new j41(w21.a(photoViewer.I), j63Var).k(false).j();
                    }
                    break;
                }
                break;
            case 8:
                final ProfileActivity profileActivity = (ProfileActivity) obj2;
                ImageView imageView = (ImageView) obj;
                RectF rectF = ProfileActivity.o7;
                o8 b5 = l2h.b(profileActivity, imageView, profileActivity.a(), profileActivity.j1, profileActivity.D0);
                if (b5 != null) {
                    b5.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: uu8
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
                o8 b6 = l2h.b(profileActivity2, view2, profileActivity2.a(), profileActivity2.j1, profileActivity2.D0);
                if (b6 != null) {
                    b6.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: uu8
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
                e4b e4bVar = (e4b) obj2;
                c86 c86Var = (c86) obj;
                f4b f4bVar = e4bVar.d;
                ym4 ym4Var = e4bVar.a;
                if (ym4Var.c) {
                    f4bVar.f();
                    ArrayList arrayList = f4bVar.n;
                    hh0 hh0Var = f4bVar.c;
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        ((e4b) arrayList.get(i)).a.setChecked(false);
                        ((e4b) arrayList.get(i)).b.n = false;
                        if (f4bVar.r.c > 0 && i < hh0Var.d.size()) {
                            ((c86) hh0Var.d.get(i)).n = false;
                        }
                    }
                    ym4Var.setChecked(true);
                    c86Var.n = true;
                    f4bVar.b.z();
                    if (f4bVar.r.c > 0) {
                        ((c86) hh0Var.d.get(e4bVar.c)).n = true;
                        hh0Var.z();
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
