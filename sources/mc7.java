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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class mc7 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mc7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:185:0x03cd, code lost:
    
        if (android.text.TextUtils.isEmpty(r0.O1.y) != false) goto L169;
     */
    @Override // ubf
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
                wc7 wc7Var = (wc7) obj2;
                wc7Var.n.y(wc7Var.f.W((View) obj));
                break;
            case 1:
                be7 be7Var = (be7) obj2;
                Integer num = (Integer) obj;
                be7Var.getClass();
                boolean z = num.intValue() - be7Var.d.d > nm.M(20.0f);
                be7Var.e0 = z;
                float f = be7Var.f0;
                if (z) {
                    f = Math.min(f, (be7Var.I.getHeight() - num.intValue()) - be7Var.g0.getMeasuredHeight());
                }
                be7Var.g0.animate().translationY(f - be7Var.g0.getTop()).setDuration(250L).setInterpolator(ib.w).start();
                break;
            case 2:
                hq7 hq7Var = (hq7) obj2;
                hq7Var.d2 = (String) obj;
                hw6 hw6Var = hq7Var.n2;
                nm.r(hw6Var);
                nm.i3(hw6Var, 100L);
                break;
            case 3:
                ir7 ir7Var = (ir7) obj2;
                View view = (View) obj;
                xa xaVar = ir7Var.b;
                if (view instanceof hr7) {
                    xaVar.getClass();
                    int U = RecyclerView.U(view);
                    v6f G = xaVar.j3.G(U);
                    if (G != null) {
                        hr7 hr7Var = (hr7) view;
                        hr7Var.setPosition(ir7Var.c(U));
                        hr7Var.b(ir7Var.f == G.d, true);
                        boolean contains = ir7Var.e.contains(Integer.valueOf(G.d));
                        if (hr7Var.h != contains) {
                            hr7Var.h = contains;
                            hr7Var.invalidate();
                        }
                        view.setPressed(false);
                        break;
                    }
                }
                break;
            case 4:
                xa xaVar2 = (xa) obj2;
                View view2 = (View) obj;
                if (view2 instanceof hr7) {
                    okb okbVar = (okb) xaVar2.r3;
                    okbVar.b.getClass();
                    ((hr7) view2).setPosition(okbVar.c(RecyclerView.U(view2)));
                    view2.setPressed(false);
                    break;
                }
                break;
            case 5:
                qt7 qt7Var = (qt7) obj2;
                if (((Boolean) obj).booleanValue()) {
                    qt7Var.z0();
                    break;
                }
                break;
            case 6:
                ((View) obj2).invalidate();
                break;
            case 7:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    d38.s(2131749457, tL_starGiftUnique);
                    break;
                }
                break;
            case 8:
                ((w61) obj2).setLoading(((Boolean) obj).booleanValue());
                break;
            case 9:
                wkb wkbVar = (wkb) ((q78) obj2);
                rlb rlbVar = wkbVar.k2;
                rlbVar.b1.p((dc7) obj);
                fib fibVar = rlbVar.O1;
                if (fibVar != null && rlbVar.S1 != 1) {
                    boolean isEmpty = TextUtils.isEmpty(fibVar.y);
                    boolean z2 = !isEmpty;
                    ((pp8) rlbVar.n1.c).a(!rlbVar.b1.j(), false);
                    rlbVar.n1.setVisibility(0);
                    rlbVar.n1.animate().alpha(isEmpty ? 0.0f : 1.0f).withEndAction(new f18((Object) wkbVar, z2, (byte) 19)).start();
                }
                if (rlbVar.E0.i()) {
                    ArrayList arrayList2 = rlbVar.E0.h;
                    int size = arrayList2.size();
                    while (true) {
                        if (r8 < size) {
                            Object obj3 = arrayList2.get(r8);
                            r8++;
                            fib fibVar2 = ((en2) obj3).n;
                            if (fibVar2 != null && fibVar2.K) {
                                break;
                            }
                        }
                    }
                }
                i = -1;
                rlbVar.l0(i, true, true);
                break;
            case 10:
                r98 r98Var = (r98) obj2;
                Integer num2 = (Integer) obj;
                FrameLayout frameLayout = r98Var.h;
                if (r98Var.getContext() != null) {
                    r8 = r98Var.getContext().getResources().getConfiguration().orientation == 2 ? 1 : 0;
                    int intValue = num2.intValue() - nm.n;
                    if (apa.p == 1) {
                        ViewPropertyAnimator animate = frameLayout.animate();
                        if (intValue <= nm.M(20.0f)) {
                            height = 0.0f;
                        } else {
                            height = (((r98Var.getHeight() - intValue) / 2.0f) - (frameLayout.getHeight() / (r8 != 0 ? 1.0f : 2.0f))) - frameLayout.getTop();
                        }
                        ViewPropertyAnimator duration = animate.translationY(height).setDuration(320L);
                        i63 i63Var = i63.h;
                        duration.setInterpolator(i63Var).start();
                        r98Var.Q.animate().alpha(intValue > nm.M(20.0f) ? 0.0f : 1.0f).setDuration(320L).setInterpolator(i63Var);
                        break;
                    }
                }
                break;
            case 11:
                fe8 fe8Var = (fe8) obj2;
                View view3 = (View) obj;
                ne8 ne8Var = fe8Var.t0;
                if (!(view3 instanceof ie8)) {
                    if (!(view3 instanceof pie)) {
                        if (!(view3 instanceof ee8)) {
                            if (!(view3 instanceof bm5)) {
                                if (!(view3 instanceof td8)) {
                                    if (!(view3 instanceof me8)) {
                                        if (view3 instanceof de8) {
                                            ((de8) view3).updateColors();
                                            break;
                                        }
                                    } else {
                                        fe8Var.l((me8) view3);
                                        break;
                                    }
                                } else {
                                    ((td8) view3).d.invalidate();
                                    break;
                                }
                            } else {
                                view3.setBackgroundColor(ne8Var.getThemedColor(yle.X5));
                                break;
                            }
                        } else {
                            view3.setBackgroundColor(ne8Var.getThemedColor(yle.X5));
                            ((ee8) view3).updateColors();
                            break;
                        }
                    } else {
                        view3.setBackgroundColor(ne8Var.getThemedColor(yle.X5));
                        ((pie) view3).updateColors();
                        break;
                    }
                } else {
                    view3.setBackgroundColor(ne8Var.getThemedColor(yle.X5));
                    ((ie8) view3).updateColors();
                    break;
                }
                break;
            case 12:
                ((ae8) obj2).c((Canvas) obj);
                break;
            case 13:
                ((de8) obj2).c.d();
                break;
            case 14:
                lmb lmbVar = (lmb) obj2;
                lmbVar.n1 = false;
                lmbVar.U();
                break;
            case 15:
                rh8 rh8Var = (rh8) obj2;
                rh8Var.D1.R0(rh8Var.G1, true, 0, ((Long) obj).longValue());
                rh8Var.dismiss();
                break;
            case 16:
                br8 br8Var = (br8) obj2;
                dr8 dr8Var = (dr8) obj;
                br8Var.h = dr8Var;
                br8Var.c.a(dr8Var, true);
                nm.i3(new zh8(br8Var, (byte) 24), 200L);
                break;
            case 17:
                ((os1) obj2).E(((Integer) obj).intValue());
                break;
            case 18:
                nt8 nt8Var = (nt8) obj2;
                nt8Var.r = ((Integer) obj).intValue();
                View K1 = nt8Var.d.K1(4);
                if (K1 instanceof fje) {
                    fje fjeVar = (fje) K1;
                    if (fjeVar.getFixedSize() <= 0 && nt8Var.r > 0) {
                        fjeVar.setText(nt8Var.i0());
                        nt8Var.h0(true);
                        break;
                    }
                }
                nt8Var.d.j3.O(true);
                nt8Var.h0(true);
                break;
            case 19:
                eib eibVar = (eib) obj;
                udf udfVar = ((tw8) obj2).n;
                if (udfVar != null) {
                    udfVar.setHDRInfo(eibVar);
                    break;
                }
                break;
            case 20:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                ArrayList arrayList3 = privacySettingsActivity.T;
                arrayList3.clear();
                arrayList3.addAll((ArrayList) obj);
                privacySettingsActivity.N0(true);
                break;
            case 21:
                od6[] od6VarArr = (od6[]) obj2;
                Boolean bool = (Boolean) obj;
                RectF rectF = ProfileActivity.o7;
                ViewPropertyAnimator scaleY = od6VarArr[0].animate().alpha(bool.booleanValue() ? 0.0f : 1.0f).scaleX(bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 0.8f : 1.0f);
                i63 i63Var2 = i63.h;
                nu8.u(scaleY, i63Var2, 600L);
                od6VarArr[1].animate().alpha(bool.booleanValue() ? 1.0f : 0.0f).scaleX(!bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 1.0f : 0.8f).setInterpolator(i63Var2).setDuration(600L).start();
                break;
            case 22:
                m99 m99Var = (m99) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (m99Var.H == null) {
                    if (tL_messages_stickerSet == null || tL_messages_stickerSet.documents == null) {
                        m99Var.J = true;
                    } else {
                        m99Var.H = tL_messages_stickerSet;
                    }
                    m99Var.e();
                    break;
                }
                break;
            case 23:
                fa9 fa9Var = (fa9) obj2;
                s2c s2cVar = (s2c) obj;
                pa9 pa9Var = fa9Var.b;
                if (!fa9Var.I && s2cVar != null) {
                    fa9Var.r = s2cVar;
                    fa9Var.s = 0L;
                    String str = s2cVar.url;
                    String str2 = fa9Var.c.b;
                    if (!TextUtils.equals(pa9Var.f, str2) || pa9Var.h) {
                        pa9Var.f = str2;
                        pa9Var.h = false;
                        pa9Var.Q5 = null;
                        pa9Var.R5 = 0;
                    }
                    if (!TextUtils.equals(pa9Var.d, str)) {
                        pa9Var.d = str;
                        Utilities.e.b(new kq3(str, new ha9(pa9Var, str, (byte) 0)));
                    }
                    pa9Var.setLinkExpires(s2cVar.expires);
                    break;
                }
                break;
            case 24:
                pa9 pa9Var2 = (pa9) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet2 != null && (arrayList = tL_messages_stickerSet2.documents) != null && !arrayList.isEmpty()) {
                    pa9Var2.y8 = tL_messages_stickerSet2.documents.get(0);
                }
                pa9Var2.invalidate();
                break;
            case 25:
                fb9 fb9Var = (fb9) obj2;
                fb9Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 5);
                bundle.putLong("user_id", fb9Var.getUserConfig().e());
                bundle.putString("quick_reply", (String) obj);
                yv1 yv1Var = new yv1(bundle);
                yv1Var.la = true;
                fb9Var.presentFragment(yv1Var);
                break;
            case 26:
                nm.x1((c61) obj2);
                nm.i3((Runnable) obj, 80L);
                break;
            case 27:
                pb9 pb9Var = (pb9) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Matrix matrix = pb9Var.O;
                if (!pb9Var.X) {
                    pb9Var.M = bitmap;
                    Bitmap bitmap2 = pb9Var.M;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    pb9Var.N = new BitmapShader(bitmap2, tileMode, tileMode);
                    Paint paint = new Paint(2);
                    pb9Var.P = paint;
                    paint.setShader(pb9Var.N);
                    ColorMatrix colorMatrix = new ColorMatrix();
                    nm.i(colorMatrix, yle.I.o() ? 0.08f : 1.25f);
                    nm.h(colorMatrix, yle.I.o() ? 0.02f : -0.15f);
                    pb9Var.P.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    matrix.reset();
                    matrix.setScale(15.0f, 15.0f);
                    pb9Var.N.setLocalMatrix(matrix);
                    break;
                } else {
                    pb9Var.M.recycle();
                    break;
                }
            case 28:
                kf9 kf9Var = (kf9) obj2;
                kf9Var.U1.setLoading(false);
                xo0.j(kf9Var.getContext(), (TLRPC.TL_error) obj);
                break;
            default:
                ((Boolean) obj).getClass();
                cn9 cn9Var = ((fn9) obj2).h;
                if (cn9Var != null) {
                    cn9Var.run();
                    break;
                }
                break;
        }
    }
}
