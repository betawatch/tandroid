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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gb7 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gb7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:185:0x03cd, code lost:
    
        if (android.text.TextUtils.isEmpty(r0.O1.y) != false) goto L169;
     */
    @Override // d8f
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
                qb7 qb7Var = (qb7) obj2;
                qb7Var.n.y(qb7Var.f.W((View) obj));
                break;
            case 1:
                vc7 vc7Var = (vc7) obj2;
                Integer num = (Integer) obj;
                vc7Var.getClass();
                boolean z = num.intValue() - vc7Var.d.d > nm.M(20.0f);
                vc7Var.e0 = z;
                float f = vc7Var.f0;
                if (z) {
                    f = Math.min(f, (vc7Var.I.getHeight() - num.intValue()) - vc7Var.g0.getMeasuredHeight());
                }
                vc7Var.g0.animate().translationY(f - vc7Var.g0.getTop()).setDuration(250L).setInterpolator(ib.w).start();
                break;
            case 2:
                cp7 cp7Var = (cp7) obj2;
                cp7Var.d2 = (String) obj;
                bv6 bv6Var = cp7Var.n2;
                nm.r(bv6Var);
                nm.i3(bv6Var, 100L);
                break;
            case 3:
                dq7 dq7Var = (dq7) obj2;
                View view = (View) obj;
                xa xaVar = dq7Var.b;
                if (view instanceof cq7) {
                    xaVar.getClass();
                    int U = RecyclerView.U(view);
                    d3f G = xaVar.j3.G(U);
                    if (G != null) {
                        cq7 cq7Var = (cq7) view;
                        cq7Var.setPosition(dq7Var.c(U));
                        cq7Var.b(dq7Var.f == G.d, true);
                        boolean contains = dq7Var.e.contains(Integer.valueOf(G.d));
                        if (cq7Var.h != contains) {
                            cq7Var.h = contains;
                            cq7Var.invalidate();
                        }
                        view.setPressed(false);
                        break;
                    }
                }
                break;
            case 4:
                xa xaVar2 = (xa) obj2;
                View view2 = (View) obj;
                if (view2 instanceof cq7) {
                    tib tibVar = (tib) xaVar2.r3;
                    tibVar.b.getClass();
                    ((cq7) view2).setPosition(tibVar.c(RecyclerView.U(view2)));
                    view2.setPressed(false);
                    break;
                }
                break;
            case 5:
                ls7 ls7Var = (ls7) obj2;
                if (((Boolean) obj).booleanValue()) {
                    ls7Var.z0();
                    break;
                }
                break;
            case 6:
                ((View) obj2).invalidate();
                break;
            case 7:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    l18.s(2131749457, tL_starGiftUnique);
                    break;
                }
                break;
            case 8:
                ((v61) obj2).setLoading(((Boolean) obj).booleanValue());
                break;
            case 9:
                bjb bjbVar = (bjb) ((y58) obj2);
                xjb xjbVar = bjbVar.k2;
                xjbVar.b1.p((xa7) obj);
                kgb kgbVar = xjbVar.O1;
                if (kgbVar != null && xjbVar.S1 != 1) {
                    boolean isEmpty = TextUtils.isEmpty(kgbVar.y);
                    boolean z2 = !isEmpty;
                    ((xn8) xjbVar.n1.c).a(!xjbVar.b1.j(), false);
                    xjbVar.n1.setVisibility(0);
                    xjbVar.n1.animate().alpha(isEmpty ? 0.0f : 1.0f).withEndAction(new dc8((Object) bjbVar, z2, (byte) 17)).start();
                }
                if (xjbVar.E0.i()) {
                    ArrayList arrayList2 = xjbVar.E0.h;
                    int size = arrayList2.size();
                    while (true) {
                        if (r8 < size) {
                            Object obj3 = arrayList2.get(r8);
                            r8++;
                            kgb kgbVar2 = ((dn2) obj3).n;
                            if (kgbVar2 != null && kgbVar2.K) {
                                break;
                            }
                        }
                    }
                }
                i = -1;
                xjbVar.l0(i, true, true);
                break;
            case 10:
                a88 a88Var = (a88) obj2;
                Integer num2 = (Integer) obj;
                FrameLayout frameLayout = a88Var.h;
                if (a88Var.getContext() != null) {
                    r8 = a88Var.getContext().getResources().getConfiguration().orientation == 2 ? 1 : 0;
                    int intValue = num2.intValue() - nm.n;
                    if (fna.p == 1) {
                        ViewPropertyAnimator animate = frameLayout.animate();
                        if (intValue <= nm.M(20.0f)) {
                            height = 0.0f;
                        } else {
                            height = (((a88Var.getHeight() - intValue) / 2.0f) - (frameLayout.getHeight() / (r8 != 0 ? 1.0f : 2.0f))) - frameLayout.getTop();
                        }
                        ViewPropertyAnimator duration = animate.translationY(height).setDuration(320L);
                        h63 h63Var = h63.h;
                        duration.setInterpolator(h63Var).start();
                        a88Var.Q.animate().alpha(intValue > nm.M(20.0f) ? 0.0f : 1.0f).setDuration(320L).setInterpolator(h63Var);
                        break;
                    }
                }
                break;
            case 11:
                mc8 mc8Var = (mc8) obj2;
                View view3 = (View) obj;
                uc8 uc8Var = mc8Var.t0;
                if (!(view3 instanceof pc8)) {
                    if (!(view3 instanceof tfe)) {
                        if (!(view3 instanceof lc8)) {
                            if (!(view3 instanceof zl5)) {
                                if (!(view3 instanceof zb8)) {
                                    if (!(view3 instanceof tc8)) {
                                        if (view3 instanceof kc8) {
                                            ((kc8) view3).updateColors();
                                            break;
                                        }
                                    } else {
                                        mc8Var.l((tc8) view3);
                                        break;
                                    }
                                } else {
                                    ((zb8) view3).d.invalidate();
                                    break;
                                }
                            } else {
                                view3.setBackgroundColor(uc8Var.getThemedColor(aje.X5));
                                break;
                            }
                        } else {
                            view3.setBackgroundColor(uc8Var.getThemedColor(aje.X5));
                            ((lc8) view3).updateColors();
                            break;
                        }
                    } else {
                        view3.setBackgroundColor(uc8Var.getThemedColor(aje.X5));
                        ((tfe) view3).updateColors();
                        break;
                    }
                } else {
                    view3.setBackgroundColor(uc8Var.getThemedColor(aje.X5));
                    ((pc8) view3).updateColors();
                    break;
                }
                break;
            case 12:
                ((hc8) obj2).c((Canvas) obj);
                break;
            case 13:
                ((kc8) obj2).c.d();
                break;
            case 14:
                qkb qkbVar = (qkb) obj2;
                qkbVar.n1 = false;
                qkbVar.U();
                break;
            case 15:
                zf8 zf8Var = (zf8) obj2;
                zf8Var.D1.R0(zf8Var.G1, true, 0, ((Long) obj).longValue());
                zf8Var.dismiss();
                break;
            case 16:
                jp8 jp8Var = (jp8) obj2;
                lp8 lp8Var = (lp8) obj;
                jp8Var.h = lp8Var;
                jp8Var.c.a(lp8Var, true);
                nm.i3(new hh8(jp8Var, (byte) 22), 200L);
                break;
            case 17:
                ((ms1) obj2).E(((Integer) obj).intValue());
                break;
            case 18:
                vr8 vr8Var = (vr8) obj2;
                vr8Var.r = ((Integer) obj).intValue();
                View K1 = vr8Var.d.K1(4);
                if (K1 instanceof jge) {
                    jge jgeVar = (jge) K1;
                    if (jgeVar.getFixedSize() <= 0 && vr8Var.r > 0) {
                        jgeVar.setText(vr8Var.i0());
                        vr8Var.h0(true);
                        break;
                    }
                }
                vr8Var.d.j3.O(true);
                vr8Var.h0(true);
                break;
            case 19:
                jgb jgbVar = (jgb) obj;
                z9f z9fVar = ((av8) obj2).n;
                if (z9fVar != null) {
                    z9fVar.setHDRInfo(jgbVar);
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
                kd6[] kd6VarArr = (kd6[]) obj2;
                Boolean bool = (Boolean) obj;
                RectF rectF = ProfileActivity.o7;
                ViewPropertyAnimator scaleY = kd6VarArr[0].animate().alpha(bool.booleanValue() ? 0.0f : 1.0f).scaleX(bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 0.8f : 1.0f);
                h63 h63Var2 = h63.h;
                vs8.u(scaleY, h63Var2, 600L);
                kd6VarArr[1].animate().alpha(bool.booleanValue() ? 1.0f : 0.0f).scaleX(!bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 1.0f : 0.8f).setInterpolator(h63Var2).setDuration(600L).start();
                break;
            case 22:
                s79 s79Var = (s79) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (s79Var.H == null) {
                    if (tL_messages_stickerSet == null || tL_messages_stickerSet.documents == null) {
                        s79Var.J = true;
                    } else {
                        s79Var.H = tL_messages_stickerSet;
                    }
                    s79Var.e();
                    break;
                }
                break;
            case 23:
                m89 m89Var = (m89) obj2;
                b0c b0cVar = (b0c) obj;
                w89 w89Var = m89Var.b;
                if (!m89Var.I && b0cVar != null) {
                    m89Var.r = b0cVar;
                    m89Var.s = 0L;
                    String str = b0cVar.url;
                    String str2 = m89Var.c.b;
                    if (!TextUtils.equals(w89Var.f, str2) || w89Var.h) {
                        w89Var.f = str2;
                        w89Var.h = false;
                        w89Var.L5 = null;
                        w89Var.M5 = 0;
                    }
                    if (!TextUtils.equals(w89Var.d, str)) {
                        w89Var.d = str;
                        Utilities.e.b(new jq3(str, new o89(w89Var, str, (byte) 0)));
                    }
                    w89Var.setLinkExpires(b0cVar.expires);
                    break;
                }
                break;
            case 24:
                w89 w89Var2 = (w89) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet2 != null && (arrayList = tL_messages_stickerSet2.documents) != null && !arrayList.isEmpty()) {
                    w89Var2.t8 = tL_messages_stickerSet2.documents.get(0);
                }
                w89Var2.invalidate();
                break;
            case 25:
                m99 m99Var = (m99) obj2;
                m99Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 5);
                bundle.putLong("user_id", m99Var.getUserConfig().e());
                bundle.putString("quick_reply", (String) obj);
                yv1 yv1Var = new yv1(bundle);
                yv1Var.la = true;
                m99Var.presentFragment(yv1Var);
                break;
            case 26:
                nm.x1((b61) obj2);
                nm.i3((Runnable) obj, 80L);
                break;
            case 27:
                w99 w99Var = (w99) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Matrix matrix = w99Var.O;
                if (!w99Var.X) {
                    w99Var.M = bitmap;
                    Bitmap bitmap2 = w99Var.M;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    w99Var.N = new BitmapShader(bitmap2, tileMode, tileMode);
                    Paint paint = new Paint(2);
                    w99Var.P = paint;
                    paint.setShader(w99Var.N);
                    ColorMatrix colorMatrix = new ColorMatrix();
                    nm.i(colorMatrix, aje.I.o() ? 0.08f : 1.25f);
                    nm.h(colorMatrix, aje.I.o() ? 0.02f : -0.15f);
                    w99Var.P.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    matrix.reset();
                    matrix.setScale(15.0f, 15.0f);
                    w99Var.N.setLocalMatrix(matrix);
                    break;
                } else {
                    w99Var.M.recycle();
                    break;
                }
            case 28:
                sd9 sd9Var = (sd9) obj2;
                sd9Var.U1.setLoading(false);
                xo0.j(sd9Var.getContext(), (TLRPC.TL_error) obj);
                break;
            default:
                ((Boolean) obj).getClass();
                il9 il9Var = ((ml9) obj2).h;
                if (il9Var != null) {
                    il9Var.run();
                    break;
                }
                break;
        }
    }
}
