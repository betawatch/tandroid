// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lc7 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lc7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:187:0x03d7, code lost:
    
        if (android.text.TextUtils.isEmpty(r0.L1.y) != false) goto L171;
     */
    @Override // qmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        float height;
        ArrayList<TLRPC.Document> arrayList;
        byte b = this.a;
        int i = 2;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                yc7 yc7Var = (yc7) obj2;
                Integer num = (Integer) obj;
                yc7Var.getClass();
                boolean z = num.intValue() - yc7Var.d.d > bm.M(20.0f);
                yc7Var.b0 = z;
                float f = yc7Var.c0;
                if (z) {
                    f = Math.min(f, (yc7Var.F.getHeight() - num.intValue()) - yc7Var.d0.getMeasuredHeight());
                }
                yc7Var.d0.animate().translationY(f - yc7Var.d0.getTop()).setDuration(250L).setInterpolator(kb.w).start();
                break;
            case 1:
                yo7 yo7Var = (yo7) obj2;
                yo7Var.a2 = (String) obj;
                dd7 dd7Var = yo7Var.k2;
                bm.r(dd7Var);
                bm.g3(dd7Var, 100L);
                break;
            case 2:
                vp7 vp7Var = (vp7) obj2;
                View view = (View) obj;
                za zaVar = vp7Var.b;
                if (view instanceof up7) {
                    zaVar.getClass();
                    int T = RecyclerView.T(view);
                    zhc G = zaVar.h3.G(T);
                    if (G != null) {
                        up7 up7Var = (up7) view;
                        up7Var.setPosition(vp7Var.c(T));
                        up7Var.b(vp7Var.f == G.d, true);
                        boolean contains = vp7Var.e.contains(Integer.valueOf(G.d));
                        if (up7Var.h != contains) {
                            up7Var.h = contains;
                            up7Var.invalidate();
                        }
                        view.setPressed(false);
                        break;
                    }
                }
                break;
            case 3:
                za zaVar2 = (za) obj2;
                View view2 = (View) obj;
                if (view2 instanceof up7) {
                    jkb jkbVar = (jkb) zaVar2.p3;
                    jkbVar.b.getClass();
                    ((up7) view2).setPosition(jkbVar.c(RecyclerView.T(view2)));
                    view2.setPressed(false);
                    break;
                }
                break;
            case 4:
                bs7 bs7Var = (bs7) obj2;
                if (((Boolean) obj).booleanValue()) {
                    bs7Var.y0();
                    break;
                }
                break;
            case 5:
                ((View) obj2).invalidate();
                break;
            case 6:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    a18.s(2131749524, tL_starGiftUnique);
                    break;
                }
                break;
            case 7:
                ((o61) obj2).setLoading(((Boolean) obj).booleanValue());
                break;
            case 8:
                rkb rkbVar = (rkb) ((o58) obj2);
                nlb nlbVar = rkbVar.f2;
                nlbVar.Y0.p((xa7) obj);
                whb whbVar = nlbVar.L1;
                if (whbVar != null && nlbVar.P1 != 1) {
                    boolean isEmpty = TextUtils.isEmpty(whbVar.y);
                    boolean z2 = !isEmpty;
                    ((do8) nlbVar.k1.c).a(!nlbVar.Y0.j(), false);
                    nlbVar.k1.setVisibility(0);
                    nlbVar.k1.animate().alpha(isEmpty ? 0.0f : 1.0f).withEndAction(new ec8((byte) 18, (Object) rkbVar, z2)).start();
                }
                if (nlbVar.B0.i()) {
                    ArrayList arrayList2 = nlbVar.B0.h;
                    int size = arrayList2.size();
                    while (true) {
                        if (r8 < size) {
                            Object obj3 = arrayList2.get(r8);
                            r8++;
                            whb whbVar2 = ((vn2) obj3).n;
                            if (whbVar2 != null && whbVar2.K) {
                                break;
                            }
                        }
                    }
                }
                i = -1;
                nlbVar.l0(i, true, true);
                break;
            case 9:
                q78 q78Var = (q78) obj2;
                Integer num2 = (Integer) obj;
                FrameLayout frameLayout = q78Var.h;
                if (q78Var.getContext() != null) {
                    r8 = q78Var.getContext().getResources().getConfiguration().orientation == 2 ? 1 : 0;
                    int intValue = num2.intValue() - bm.n;
                    if (doa.q == 1) {
                        ViewPropertyAnimator animate = frameLayout.animate();
                        if (intValue <= bm.M(20.0f)) {
                            height = 0.0f;
                        } else {
                            height = (((q78Var.getHeight() - intValue) / 2.0f) - (frameLayout.getHeight() / (r8 != 0 ? 1.0f : 2.0f))) - frameLayout.getTop();
                        }
                        ViewPropertyAnimator duration = animate.translationY(height).setDuration(320L);
                        f73 f73Var = f73.h;
                        duration.setInterpolator(f73Var).start();
                        q78Var.N.animate().alpha(intValue > bm.M(20.0f) ? 0.0f : 1.0f).setDuration(320L).setInterpolator(f73Var);
                        break;
                    }
                }
                break;
            case 10:
                nc8 nc8Var = (nc8) obj2;
                View view3 = (View) obj;
                uc8 uc8Var = nc8Var.q0;
                if (!(view3 instanceof qc8)) {
                    if (!(view3 instanceof pub)) {
                        if (!(view3 instanceof mc8)) {
                            if (!(view3 instanceof tl5)) {
                                if (!(view3 instanceof ac8)) {
                                    if (!(view3 instanceof tc8)) {
                                        if (view3 instanceof lc8) {
                                            ((lc8) view3).updateColors();
                                            break;
                                        }
                                    } else {
                                        nc8Var.l((tc8) view3);
                                        break;
                                    }
                                } else {
                                    ((ac8) view3).d.invalidate();
                                    break;
                                }
                            } else {
                                view3.setBackgroundColor(uc8Var.getThemedColor(vxb.X5));
                                break;
                            }
                        } else {
                            view3.setBackgroundColor(uc8Var.getThemedColor(vxb.X5));
                            ((mc8) view3).updateColors();
                            break;
                        }
                    } else {
                        view3.setBackgroundColor(uc8Var.getThemedColor(vxb.X5));
                        ((pub) view3).updateColors();
                        break;
                    }
                } else {
                    view3.setBackgroundColor(uc8Var.getThemedColor(vxb.X5));
                    ((qc8) view3).updateColors();
                    break;
                }
                break;
            case 11:
                ((ic8) obj2).c((Canvas) obj);
                break;
            case 12:
                ((lc8) obj2).c.d();
                break;
            case 13:
                gmb gmbVar = (gmb) obj2;
                gmbVar.k1 = false;
                gmbVar.U();
                break;
            case 14:
                eg8 eg8Var = (eg8) obj2;
                eg8Var.A1.b(eg8Var.D1, true, 0, ((Long) obj).longValue());
                eg8Var.dismiss();
                break;
            case 15:
                op8 op8Var = (op8) obj2;
                qp8 qp8Var = (qp8) obj;
                op8Var.h = qp8Var;
                op8Var.c.a(qp8Var, true);
                bm.g3(new dl8(op8Var, (byte) 12), 200L);
                break;
            case 16:
                ((rs1) obj2).E(((Integer) obj).intValue());
                break;
            case 17:
                zr8 zr8Var = (zr8) obj2;
                zr8Var.r = ((Integer) obj).intValue();
                View I1 = zr8Var.d.I1(4);
                if (I1 instanceof fvb) {
                    fvb fvbVar = (fvb) I1;
                    if (fvbVar.getFixedSize() <= 0 && zr8Var.r > 0) {
                        fvbVar.setText(zr8Var.b0());
                        zr8Var.a0(true);
                        break;
                    }
                }
                zr8Var.d.h3.O(true);
                zr8Var.a0(true);
                break;
            case 18:
                vhb vhbVar = (vhb) obj;
                moc mocVar = ((gv8) obj2).n;
                if (mocVar != null) {
                    mocVar.setHDRInfo(vhbVar);
                    break;
                }
                break;
            case 19:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                ArrayList arrayList3 = privacySettingsActivity.Q;
                arrayList3.clear();
                arrayList3.addAll((ArrayList) obj);
                privacySettingsActivity.G0(true);
                break;
            case 20:
                dd6[] dd6VarArr = (dd6[]) obj2;
                Boolean bool = (Boolean) obj;
                RectF rectF = ProfileActivity.s7;
                ViewPropertyAnimator scaleY = dd6VarArr[0].animate().alpha(bool.booleanValue() ? 0.0f : 1.0f).scaleX(bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 0.8f : 1.0f);
                f73 f73Var2 = f73.h;
                zs8.u(scaleY, f73Var2, 600L);
                dd6VarArr[1].animate().alpha(bool.booleanValue() ? 1.0f : 0.0f).scaleX(!bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 1.0f : 0.8f).setInterpolator(f73Var2).setDuration(600L).start();
                break;
            case 21:
                d89 d89Var = (d89) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (d89Var.E == null) {
                    if (tL_messages_stickerSet == null || tL_messages_stickerSet.documents == null) {
                        d89Var.G = true;
                    } else {
                        d89Var.E = tL_messages_stickerSet;
                    }
                    d89Var.e();
                    break;
                }
                break;
            case 22:
                w89 w89Var = (w89) obj2;
                TLRPC.TL_exportedContactToken tL_exportedContactToken = (TLRPC.TL_exportedContactToken) obj;
                g99 g99Var = w89Var.b;
                if (!w89Var.F && tL_exportedContactToken != null) {
                    w89Var.r = tL_exportedContactToken;
                    w89Var.s = 0L;
                    String str = tL_exportedContactToken.url;
                    String str2 = w89Var.c.b;
                    if (!TextUtils.equals(g99Var.f, str2) || g99Var.h) {
                        g99Var.f = str2;
                        g99Var.h = false;
                        g99Var.I5 = null;
                        g99Var.J5 = 0;
                    }
                    if (!TextUtils.equals(g99Var.d, str)) {
                        g99Var.d = str;
                        Utilities.e.b(new up3(str, new y89(g99Var, str, (byte) 0)));
                    }
                    g99Var.setLinkExpires(tL_exportedContactToken.expires);
                    break;
                }
                break;
            case 23:
                g99 g99Var2 = (g99) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet2 != null && (arrayList = tL_messages_stickerSet2.documents) != null && !arrayList.isEmpty()) {
                    g99Var2.q8 = tL_messages_stickerSet2.documents.get(0);
                }
                g99Var2.invalidate();
                break;
            case 24:
                w99 w99Var = (w99) obj2;
                w99Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 5);
                bundle.putLong("user_id", w99Var.getUserConfig().e());
                bundle.putString("quick_reply", (String) obj);
                gw1 gw1Var = new gw1(bundle);
                gw1Var.ea = true;
                w99Var.presentFragment(gw1Var);
                break;
            case 25:
                bm.w1((s52) obj2);
                bm.g3((Runnable) obj, 80L);
                break;
            case 26:
                ha9 ha9Var = (ha9) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Matrix matrix = ha9Var.L;
                if (!ha9Var.U) {
                    ha9Var.J = bitmap;
                    Bitmap bitmap2 = ha9Var.J;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    ha9Var.K = new BitmapShader(bitmap2, tileMode, tileMode);
                    Paint paint = new Paint(2);
                    ha9Var.M = paint;
                    paint.setShader(ha9Var.K);
                    ColorMatrix colorMatrix = new ColorMatrix();
                    bm.i(colorMatrix, vxb.I.o() ? 0.08f : 1.25f);
                    bm.h(colorMatrix, vxb.I.o() ? 0.02f : -0.15f);
                    ha9Var.M.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    matrix.reset();
                    matrix.setScale(15.0f, 15.0f);
                    ha9Var.K.setLocalMatrix(matrix);
                    break;
                } else {
                    ha9Var.J.recycle();
                    break;
                }
            case 27:
                he9 he9Var = (he9) obj2;
                he9Var.R1.setLoading(false);
                ho0.j(he9Var.getContext(), (TLRPC.TL_error) obj);
                break;
            case 28:
                ((Boolean) obj).getClass();
                zl9 zl9Var = ((cm9) obj2).d;
                if (zl9Var != null) {
                    zl9Var.run();
                    break;
                }
                break;
            default:
                ((pp9) obj2).Q.X1((TL_iv.RichMessage) obj);
                break;
        }
    }
}
