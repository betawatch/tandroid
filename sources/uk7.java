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
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uk7 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uk7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:187:0x03d5, code lost:
    
        if (android.text.TextUtils.isEmpty(r0.L1.y) != false) goto L171;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r7v1, types: [int] */
    /* JADX WARN: Type inference failed for: r7v2, types: [int] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r9v21, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v72, types: [java.lang.Object, l49, org.telegram.ui.ActionBar.e] */
    @Override // ngc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        float height;
        ArrayList<TLRPC.Document> arrayList;
        byte b = this.a;
        int i = 2;
        ?? r7 = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                bl7 bl7Var = (bl7) obj2;
                bl7Var.e2 = (String) obj;
                wk7 wk7Var = bl7Var.o2;
                hl.r(wk7Var);
                hl.e3(wk7Var, 100L);
                break;
            case 1:
                yl7 yl7Var = (yl7) obj2;
                View view = (View) obj;
                wa waVar = yl7Var.b;
                if (view instanceof xl7) {
                    waVar.getClass();
                    int S = RecyclerView.S(view);
                    acc G = waVar.g3.G(S);
                    if (G != null) {
                        xl7 xl7Var = (xl7) view;
                        xl7Var.setPosition(yl7Var.c(S));
                        xl7Var.b(yl7Var.f == G.d, true);
                        boolean contains = yl7Var.e.contains(Integer.valueOf(G.d));
                        if (xl7Var.h != contains) {
                            xl7Var.h = contains;
                            xl7Var.invalidate();
                        }
                        view.setPressed(false);
                        break;
                    }
                }
                break;
            case 2:
                wa waVar2 = (wa) obj2;
                View view2 = (View) obj;
                if (view2 instanceof xl7) {
                    meb mebVar = (meb) waVar2.o3;
                    mebVar.b.getClass();
                    ((xl7) view2).setPosition(mebVar.c(RecyclerView.S(view2)));
                    view2.setPressed(false);
                    break;
                }
                break;
            case 3:
                eo7 eo7Var = (eo7) obj2;
                if (((Boolean) obj).booleanValue()) {
                    eo7Var.E0();
                    break;
                }
                break;
            case 4:
                ep7 ep7Var = (ep7) obj2;
                Integer num = (Integer) obj;
                num.getClass();
                HashSet hashSet = ep7Var.d;
                if (!hashSet.remove(num)) {
                    hashSet.add(num);
                }
                ep7.a1(ep7Var.b[0]);
                ep7Var.b1(true);
                break;
            case 5:
                ((View) obj2).invalidate();
                break;
            case 6:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    yv7.s(2131749549, tL_starGiftUnique);
                    break;
                }
                break;
            case 7:
                ((d51) obj2).setLoading(((Boolean) obj).booleanValue());
                break;
            case 8:
                ueb uebVar = (ueb) ((h08) obj2);
                qfb qfbVar = uebVar.u2;
                qfbVar.Y0.p((a77) obj);
                zbb zbbVar = qfbVar.L1;
                if (zbbVar != null && qfbVar.P1 != 1) {
                    boolean isEmpty = TextUtils.isEmpty(zbbVar.y);
                    boolean z = !isEmpty;
                    ((wi8) qfbVar.k1.c).a(!qfbVar.Y0.j(), false);
                    qfbVar.k1.setVisibility(0);
                    qfbVar.k1.animate().alpha(isEmpty ? 0.0f : 1.0f).withEndAction(new x68((byte) 21, (Object) uebVar, z)).start();
                }
                if (qfbVar.B0.i()) {
                    ?? r9 = qfbVar.B0.h;
                    int size = r9.size();
                    while (true) {
                        if (r7 < size) {
                            Object obj3 = r9.get(r7);
                            r7++;
                            zbb zbbVar2 = ((tl2) obj3).n;
                            if (zbbVar2 != null && zbbVar2.K) {
                                break;
                            }
                        }
                    }
                }
                i = -1;
                qfbVar.l0(i, true, true);
                break;
            case 9:
                k28 k28Var = (k28) obj2;
                Integer num2 = (Integer) obj;
                FrameLayout frameLayout = k28Var.h;
                if (k28Var.getContext() != null) {
                    ?? r72 = k28Var.getContext().getResources().getConfiguration().orientation == 2 ? 1 : 0;
                    int intValue = num2.intValue() - hl.n;
                    if (qia.q == 1) {
                        ViewPropertyAnimator animate = frameLayout.animate();
                        if (intValue <= hl.M(20.0f)) {
                            height = 0.0f;
                        } else {
                            height = (((k28Var.getHeight() - intValue) / 2.0f) - (frameLayout.getHeight() / (r72 != 0 ? 1.0f : 2.0f))) - frameLayout.getTop();
                        }
                        ViewPropertyAnimator duration = animate.translationY(height).setDuration(320L);
                        v43 v43Var = v43.h;
                        duration.setInterpolator(v43Var).start();
                        k28Var.N.animate().alpha(intValue > hl.M(20.0f) ? 0.0f : 1.0f).setDuration(320L).setInterpolator(v43Var);
                        break;
                    }
                }
                break;
            case 10:
                g78 g78Var = (g78) obj2;
                View view3 = (View) obj;
                n78 n78Var = g78Var.q0;
                if (!(view3 instanceof j78)) {
                    if (!(view3 instanceof pob)) {
                        if (!(view3 instanceof f78)) {
                            if (!(view3 instanceof oh5)) {
                                if (!(view3 instanceof t68)) {
                                    if (!(view3 instanceof m78)) {
                                        if (view3 instanceof e78) {
                                            ((e78) view3).updateColors();
                                            break;
                                        }
                                    } else {
                                        g78Var.l((m78) view3);
                                        break;
                                    }
                                } else {
                                    ((t68) view3).d.invalidate();
                                    break;
                                }
                            } else {
                                view3.setBackgroundColor(n78Var.getThemedColor(xrb.d6));
                                break;
                            }
                        } else {
                            view3.setBackgroundColor(n78Var.getThemedColor(xrb.d6));
                            ((f78) view3).updateColors();
                            break;
                        }
                    } else {
                        view3.setBackgroundColor(n78Var.getThemedColor(xrb.d6));
                        ((pob) view3).updateColors();
                        break;
                    }
                } else {
                    view3.setBackgroundColor(n78Var.getThemedColor(xrb.d6));
                    ((j78) view3).updateColors();
                    break;
                }
                break;
            case 11:
                ((b78) obj2).b((Canvas) obj);
                break;
            case 12:
                ((e78) obj2).c.d();
                break;
            case 13:
                jgb jgbVar = (jgb) obj2;
                jgbVar.k1 = false;
                jgbVar.U();
                break;
            case 14:
                wa8 wa8Var = (wa8) obj2;
                wa8Var.E1.b(wa8Var.H1, true, 0, ((Long) obj).longValue());
                wa8Var.dismiss();
                break;
            case 15:
                ik8 ik8Var = (ik8) obj2;
                kk8 kk8Var = (kk8) obj;
                ik8Var.h = kk8Var;
                ik8Var.c.a(kk8Var, true);
                hl.e3(new hk8(ik8Var, r7), 200L);
                break;
            case 16:
                ((kr1) obj2).F(((Integer) obj).intValue());
                break;
            case 17:
                tm8 tm8Var = (tm8) obj2;
                tm8Var.r = ((Integer) obj).intValue();
                View E1 = tm8Var.d.E1(4);
                if (E1 instanceof fpb) {
                    fpb fpbVar = (fpb) E1;
                    if (fpbVar.getFixedSize() <= 0 && tm8Var.r > 0) {
                        fpbVar.setText(tm8Var.Z());
                        tm8Var.Y(true);
                        break;
                    }
                }
                tm8Var.d.g3.O(true);
                tm8Var.Y(true);
                break;
            case 18:
                ybb ybbVar = (ybb) obj;
                jic jicVar = ((zp8) obj2).n;
                if (jicVar != null) {
                    jicVar.setHDRInfo(ybbVar);
                    break;
                }
                break;
            case 19:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                ArrayList arrayList2 = privacySettingsActivity.Q;
                arrayList2.clear();
                arrayList2.addAll((ArrayList) obj);
                privacySettingsActivity.E0(true);
                break;
            case 20:
                v86[] v86VarArr = (v86[]) obj2;
                Boolean bool = (Boolean) obj;
                RectF rectF = ProfileActivity.Z6;
                ViewPropertyAnimator scaleY = v86VarArr[0].animate().alpha(bool.booleanValue() ? 0.0f : 1.0f).scaleX(bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 0.8f : 1.0f);
                v43 v43Var2 = v43.h;
                tn8.t(scaleY, v43Var2, 600L);
                v86VarArr[1].animate().alpha(bool.booleanValue() ? 1.0f : 0.0f).scaleX(!bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 1.0f : 0.8f).setInterpolator(v43Var2).setDuration(600L).start();
                break;
            case 21:
                r29 r29Var = (r29) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (r29Var.E == null) {
                    if (tL_messages_stickerSet == null || tL_messages_stickerSet.documents == null) {
                        r29Var.G = true;
                    } else {
                        r29Var.E = tL_messages_stickerSet;
                    }
                    r29Var.e();
                    break;
                }
                break;
            case 22:
                l39 l39Var = (l39) obj2;
                TLRPC.TL_exportedContactToken tL_exportedContactToken = (TLRPC.TL_exportedContactToken) obj;
                v39 v39Var = l39Var.b;
                if (!l39Var.F && tL_exportedContactToken != null) {
                    l39Var.r = tL_exportedContactToken;
                    l39Var.s = 0L;
                    String str = tL_exportedContactToken.url;
                    String str2 = l39Var.c.b;
                    if (!TextUtils.equals(v39Var.f, str2) || v39Var.h) {
                        v39Var.f = str2;
                        v39Var.h = false;
                        v39Var.I5 = null;
                        v39Var.J5 = 0;
                    }
                    if (!TextUtils.equals(v39Var.d, str)) {
                        v39Var.d = str;
                        Utilities.e.c(new ln3(str, new n39(v39Var, str, (byte) 0)));
                    }
                    v39Var.setLinkExpires(tL_exportedContactToken.expires);
                    break;
                }
                break;
            case 23:
                v39 v39Var2 = (v39) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet2 != null && (arrayList = tL_messages_stickerSet2.documents) != null && !arrayList.isEmpty()) {
                    v39Var2.q8 = tL_messages_stickerSet2.documents.get(0);
                }
                v39Var2.invalidate();
                break;
            case 24:
                ?? r92 = (l49) obj2;
                r92.getClass();
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 5);
                bundle.putLong("user_id", r92.getUserConfig().e());
                bundle.putString("quick_reply", (String) obj);
                cv1 cv1Var = new cv1(bundle);
                cv1Var.ba = true;
                r92.presentFragment(cv1Var);
                break;
            case 25:
                hl.u1((k42) obj2);
                hl.e3((Runnable) obj, 80L);
                break;
            case 26:
                w49 w49Var = (w49) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Matrix matrix = w49Var.L;
                if (!w49Var.U) {
                    w49Var.J = bitmap;
                    Bitmap bitmap2 = w49Var.J;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    w49Var.K = new BitmapShader(bitmap2, tileMode, tileMode);
                    Paint paint = new Paint(2);
                    w49Var.M = paint;
                    paint.setShader(w49Var.K);
                    ColorMatrix colorMatrix = new ColorMatrix();
                    hl.i(colorMatrix, xrb.I.o() ? 0.08f : 1.25f);
                    hl.h(colorMatrix, xrb.I.o() ? 0.02f : -0.15f);
                    w49Var.M.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    matrix.reset();
                    matrix.setScale(15.0f, 15.0f);
                    w49Var.K.setLocalMatrix(matrix);
                    break;
                } else {
                    w49Var.J.recycle();
                    break;
                }
            case 27:
                x89 x89Var = (x89) obj2;
                x89Var.V1.setLoading(false);
                ym0.j(x89Var.getContext(), (TLRPC.TL_error) obj);
                break;
            case 28:
                ((Boolean) obj).getClass();
                ah9 ah9Var = ((ch9) obj2).d;
                if (ah9Var != null) {
                    ah9Var.run();
                    break;
                }
                break;
            default:
                ((nk9) obj2).Q.T1((TL_iv.RichMessage) obj);
                break;
        }
    }
}
