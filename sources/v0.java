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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                izb.h(gyb.A8, (cyb) obj, x7Var);
                p30Var.Q0(false);
                t7 t7Var = p30Var.K1;
                t7Var.setDimMenu(0.15f);
                t7Var.U(x7Var, null);
                oj7.f1().edit().putInt("speedhint", -15).apply();
                break;
            case 2:
                v15 v15Var = (v15) obj2;
                String str = (String) obj;
                v15Var.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Throwable unused) {
                }
                l15 l15Var = (l15) v15Var.a.b;
                l15Var.x.y(str);
                if (str.equalsIgnoreCase(l15Var.z)) {
                    l15Var.z = null;
                }
                l15Var.m();
                break;
            case 3:
                v15 v15Var2 = (v15) obj2;
                s15 s15Var = (s15) obj;
                v15Var2.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Throwable unused2) {
                }
                pd3 pd3Var = v15Var2.a;
                long j = s15Var.a;
                l15 l15Var2 = (l15) pd3Var.b;
                xl4 xl4Var = l15Var2.x;
                HashMap r = xl4Var.r();
                if (r.remove(Long.valueOf(j)) != null) {
                    xl4Var.C(r);
                }
                l15Var2.m();
                break;
            case 4:
                v06 v06Var = (v06) obj2;
                ((ty2) obj).run();
                if (v06Var.Q) {
                    v06Var.v();
                    break;
                }
                break;
            case 5:
                pt7 pt7Var = (pt7) obj2;
                if (bm.g(((qt7) obj).f)) {
                    m41.b0(pt7Var).k(false).j();
                    break;
                }
                break;
            case 6:
                hf8 hf8Var = (hf8) obj2;
                smb smbVar = (smb) obj;
                od8 od8Var = hf8Var.a3;
                if (od8Var != null) {
                    bm.r(od8Var);
                    hf8Var.a3 = null;
                }
                joa.G(true);
                xm5 xm5Var = hf8Var.i0;
                if (xm5Var != null) {
                    xm5Var.f(true);
                }
                md9 md9Var = hf8Var.S2;
                if (md9Var == null) {
                    md9 md9Var2 = new md9(2, hf8Var.d2, new yv0(hf8Var.c0, (byte) 7), hf8Var.getContext(), LaunchActivity.Q());
                    hf8Var.S2 = md9Var2;
                    md9Var2.setPadding(0, 0, 0, bm.M(22.0f));
                    hf8Var.addView(hf8Var.S2, hf8Var.getChildCount() - 1, l3f.d(-2, 74.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                    hf8Var.S2.setVisibility(8);
                    hf8Var.S2.setDelegate(new me8(hf8Var));
                    hf8Var.S2.m(null, null, true);
                } else {
                    hf8Var.bringChildToFront(md9Var);
                    hf8Var.S2.k();
                }
                hf8Var.S2.setFragment(LaunchActivity.Q());
                smbVar.s.dispatchTouchEvent(bm.S());
                hf8Var.Q0(true);
                break;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                s83 s83Var = (s83) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                db7 db7Var = photoViewer.S4;
                if (db7Var != null) {
                    if (bm.g(db7Var.T0)) {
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
                    b4.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: ty8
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
                    b5.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: ty8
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
                ebb ebbVar = (ebb) obj2;
                hb6 hb6Var = (hb6) obj;
                fbb fbbVar = ebbVar.d;
                qo4 qo4Var = ebbVar.a;
                if (qo4Var.c) {
                    fbbVar.f();
                    ArrayList arrayList = fbbVar.n;
                    xg0 xg0Var = fbbVar.c;
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        ((ebb) arrayList.get(i)).a.setChecked(false);
                        ((ebb) arrayList.get(i)).b.n = false;
                        if (fbbVar.r.c > 0 && i < xg0Var.d.size()) {
                            ((hb6) xg0Var.d.get(i)).n = false;
                        }
                    }
                    qo4Var.setChecked(true);
                    hb6Var.n = true;
                    fbbVar.b.z();
                    if (fbbVar.r.c > 0) {
                        ((hb6) xg0Var.d.get(ebbVar.c)).n = true;
                        xg0Var.z();
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
