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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
                p30 p30Var = (p30) obj2;
                float f = MediaController.y().r0;
                x7 x7Var = p30Var.M1;
                x7Var.e(false, f);
                ezb.h(cyb.A8, (yxb) obj, x7Var);
                p30Var.Q0(false);
                t7 t7Var = p30Var.K1;
                t7Var.setDimMenu(0.15f);
                t7Var.U(x7Var, null);
                lj7.f1().edit().putInt("speedhint", -15).apply();
                break;
            case 2:
                s15 s15Var = (s15) obj2;
                String str = (String) obj;
                s15Var.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Throwable unused) {
                }
                i15 i15Var = (i15) s15Var.a.b;
                i15Var.x.y(str);
                if (str.equalsIgnoreCase(i15Var.z)) {
                    i15Var.z = null;
                }
                i15Var.m();
                break;
            case 3:
                s15 s15Var2 = (s15) obj2;
                p15 p15Var = (p15) obj;
                s15Var2.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Throwable unused2) {
                }
                pd3 pd3Var = s15Var2.a;
                long j = p15Var.a;
                i15 i15Var2 = (i15) pd3Var.b;
                wl4 wl4Var = i15Var2.x;
                HashMap r = wl4Var.r();
                if (r.remove(Long.valueOf(j)) != null) {
                    wl4Var.C(r);
                }
                i15Var2.m();
                break;
            case 4:
                s06 s06Var = (s06) obj2;
                ((ty2) obj).run();
                if (s06Var.Q) {
                    s06Var.v();
                    break;
                }
                break;
            case 5:
                mt7 mt7Var = (mt7) obj2;
                if (bm.g(((nt7) obj).f)) {
                    m41.b0(mt7Var).k(false).j();
                    break;
                }
                break;
            case 6:
                ef8 ef8Var = (ef8) obj2;
                nmb nmbVar = (nmb) obj;
                ld8 ld8Var = ef8Var.a3;
                if (ld8Var != null) {
                    bm.r(ld8Var);
                    ef8Var.a3 = null;
                }
                goa.G(true);
                um5 um5Var = ef8Var.i0;
                if (um5Var != null) {
                    um5Var.f(true);
                }
                jd9 jd9Var = ef8Var.S2;
                if (jd9Var == null) {
                    jd9 jd9Var2 = new jd9(2, ef8Var.d2, new yv0(ef8Var.c0, (byte) 7), ef8Var.getContext(), LaunchActivity.Q());
                    ef8Var.S2 = jd9Var2;
                    jd9Var2.setPadding(0, 0, 0, bm.M(22.0f));
                    ef8Var.addView(ef8Var.S2, ef8Var.getChildCount() - 1, h3f.d(-2, 74.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                    ef8Var.S2.setVisibility(8);
                    ef8Var.S2.setDelegate(new je8(ef8Var));
                    ef8Var.S2.m(null, null, true);
                } else {
                    ef8Var.bringChildToFront(jd9Var);
                    ef8Var.S2.k();
                }
                ef8Var.S2.setFragment(LaunchActivity.Q());
                nmbVar.s.dispatchTouchEvent(bm.S());
                ef8Var.Q0(true);
                break;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                s83 s83Var = (s83) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                ab7 ab7Var = photoViewer.S4;
                if (ab7Var != null) {
                    if (bm.g(ab7Var.T0)) {
                        new m41(x21.a(photoViewer.F), s83Var).k(false).j();
                    }
                    break;
                }
                break;
            case 8:
                final ProfileActivity profileActivity = (ProfileActivity) obj2;
                ImageView imageView = (ImageView) obj;
                RectF rectF = ProfileActivity.s7;
                o8 b4 = oe0.b(profileActivity, imageView, profileActivity.a(), profileActivity.g1, profileActivity.A0);
                if (b4 != null) {
                    b4.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: qy8
                        @Override // android.widget.PopupWindow.OnDismissListener
                        public final void onDismiss() {
                            byte b5 = b2;
                            ProfileActivity profileActivity2 = profileActivity;
                            switch (b5) {
                                case 0:
                                    RectF rectF2 = ProfileActivity.s7;
                                    profileActivity2.W1(0.0f);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.s7;
                                    profileActivity2.W1(0.0f);
                                    break;
                            }
                        }
                    });
                    profileActivity.x0 = imageView;
                    profileActivity.W1(0.3f);
                    UndoView undoView = profileActivity.M;
                    if (undoView != null) {
                        undoView.d(1, true);
                    }
                    break;
                }
                break;
            case 9:
                final ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                View view2 = (View) obj;
                RectF rectF2 = ProfileActivity.s7;
                o8 b5 = oe0.b(profileActivity2, view2, profileActivity2.a(), profileActivity2.g1, profileActivity2.A0);
                if (b5 != null) {
                    b5.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: qy8
                        @Override // android.widget.PopupWindow.OnDismissListener
                        public final void onDismiss() {
                            byte b52 = b3;
                            ProfileActivity profileActivity22 = profileActivity2;
                            switch (b52) {
                                case 0:
                                    RectF rectF22 = ProfileActivity.s7;
                                    profileActivity22.W1(0.0f);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.s7;
                                    profileActivity22.W1(0.0f);
                                    break;
                            }
                        }
                    });
                    profileActivity2.x0 = view2;
                    profileActivity2.W1(0.3f);
                    UndoView undoView2 = profileActivity2.M;
                    if (undoView2 != null) {
                        undoView2.d(1, true);
                    }
                    break;
                }
                break;
            default:
                bbb bbbVar = (bbb) obj2;
                eb6 eb6Var = (eb6) obj;
                cbb cbbVar = bbbVar.d;
                po4 po4Var = bbbVar.a;
                if (po4Var.c) {
                    cbbVar.f();
                    ArrayList arrayList = cbbVar.n;
                    xg0 xg0Var = cbbVar.c;
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        ((bbb) arrayList.get(i)).a.setChecked(false);
                        ((bbb) arrayList.get(i)).b.n = false;
                        if (cbbVar.r.c > 0 && i < xg0Var.d.size()) {
                            ((eb6) xg0Var.d.get(i)).n = false;
                        }
                    }
                    po4Var.setChecked(true);
                    eb6Var.n = true;
                    cbbVar.b.z();
                    if (cbbVar.r.c > 0) {
                        ((eb6) xg0Var.d.get(bbbVar.c)).n = true;
                        xg0Var.z();
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
