// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupWindow;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v0 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ v0(Object obj, Object obj2, byte b) {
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
                z0 z0Var = (z0) obj;
                r rVar = ((a1) obj2).w;
                if (rVar != null) {
                    break;
                }
                break;
            case 1:
                s20 s20Var = (s20) obj2;
                float f = MediaController.z().r0;
                v7 v7Var = s20Var.M1;
                v7Var.e(false, f);
                cub.h(etb.G8, (atb) obj, v7Var);
                s20Var.Q0(false);
                r7 r7Var = s20Var.K1;
                r7Var.setDimMenu(0.15f);
                r7Var.U(v7Var, null);
                fg7.f1().edit().putInt("speedhint", -15).apply();
                break;
            case 2:
                hx5 hx5Var = (hx5) obj2;
                ((bi3) obj).run();
                if (hx5Var.O) {
                    hx5Var.v();
                    break;
                }
                break;
            case 3:
                hq7 hq7Var = (hq7) obj2;
                if (gl.g(((iq7) obj).f)) {
                    p31.b0(hq7Var).k(false).j();
                    break;
                }
                break;
            case 4:
                ya8 ya8Var = (ya8) obj2;
                ohb ohbVar = (ohb) obj;
                e98 e98Var = ya8Var.p3;
                if (e98Var != null) {
                    gl.r(e98Var);
                    ya8Var.p3 = null;
                }
                wja.G(true);
                kj5 kj5Var = ya8Var.x0;
                if (kj5Var != null) {
                    kj5Var.f(true);
                }
                a99 a99Var = ya8Var.h3;
                if (a99Var == null) {
                    a99 a99Var2 = new a99(2, ya8Var.s2, new bv0(ya8Var.r0, (byte) 7), ya8Var.getContext(), LaunchActivity.Q());
                    ya8Var.h3 = a99Var2;
                    a99Var2.setPadding(0, 0, 0, gl.M(22.0f));
                    ya8Var.addView(ya8Var.h3, ya8Var.getChildCount() - 1, vxe.d(-2, 74.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                    ya8Var.h3.setVisibility(8);
                    ya8Var.h3.setDelegate(new ca8(ya8Var));
                    ya8Var.h3.m(null, null, true);
                } else {
                    ya8Var.bringChildToFront(a99Var);
                    ya8Var.h3.k();
                }
                ya8Var.h3.setFragment(LaunchActivity.Q());
                ohbVar.s.dispatchTouchEvent(gl.S());
                ya8Var.W0(true);
                break;
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                d73 d73Var = (d73) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                z77 z77Var = photoViewer.S4;
                if (z77Var != null) {
                    if (gl.g(z77Var.T0)) {
                        new p31(a21.a(photoViewer.F), d73Var).k(false).j();
                    }
                    break;
                }
                break;
            case 6:
                final ProfileActivity profileActivity = (ProfileActivity) obj2;
                ImageView imageView = (ImageView) obj;
                RectF rectF = ProfileActivity.Z6;
                m8 b4 = pd0.b(profileActivity, imageView, profileActivity.a(), profileActivity.g1, profileActivity.A0);
                if (b4 != null) {
                    b4.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: ju8
                        @Override // android.widget.PopupWindow.OnDismissListener
                        public final void onDismiss() {
                            byte b5 = b2;
                            ProfileActivity profileActivity2 = profileActivity;
                            switch (b5) {
                                case 0:
                                    RectF rectF2 = ProfileActivity.Z6;
                                    profileActivity2.Q1(0.0f);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.Z6;
                                    profileActivity2.Q1(0.0f);
                                    break;
                            }
                        }
                    });
                    profileActivity.x0 = imageView;
                    profileActivity.Q1(0.3f);
                    UndoView undoView = profileActivity.M;
                    if (undoView != null) {
                        undoView.d(1, true);
                    }
                    break;
                }
                break;
            case 7:
                final ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                View view2 = (View) obj;
                RectF rectF2 = ProfileActivity.Z6;
                m8 b5 = pd0.b(profileActivity2, view2, profileActivity2.a(), profileActivity2.g1, profileActivity2.A0);
                if (b5 != null) {
                    b5.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: ju8
                        @Override // android.widget.PopupWindow.OnDismissListener
                        public final void onDismiss() {
                            byte b52 = b3;
                            ProfileActivity profileActivity22 = profileActivity2;
                            switch (b52) {
                                case 0:
                                    RectF rectF22 = ProfileActivity.Z6;
                                    profileActivity22.Q1(0.0f);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.Z6;
                                    profileActivity22.Q1(0.0f);
                                    break;
                            }
                        }
                    });
                    profileActivity2.x0 = view2;
                    profileActivity2.Q1(0.3f);
                    UndoView undoView2 = profileActivity2.M;
                    if (undoView2 != null) {
                        undoView2.d(1, true);
                    }
                    break;
                }
                break;
            default:
                f6b f6bVar = (f6b) obj2;
                r76 r76Var = (r76) obj;
                g6b g6bVar = f6bVar.d;
                qm4 qm4Var = f6bVar.a;
                if (qm4Var.c) {
                    g6bVar.f();
                    ArrayList arrayList = g6bVar.n;
                    zf0 zf0Var = g6bVar.c;
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        ((f6b) arrayList.get(i)).a.setChecked(false);
                        ((f6b) arrayList.get(i)).b.n = false;
                        if (g6bVar.r.c > 0 && i < zf0Var.d.size()) {
                            ((r76) zf0Var.d.get(i)).n = false;
                        }
                    }
                    qm4Var.setChecked(true);
                    r76Var.n = true;
                    g6bVar.b.z();
                    if (g6bVar.r.c > 0) {
                        ((r76) zf0Var.d.get(f6bVar.c)).n = true;
                        zf0Var.z();
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
