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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sh7 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sh7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:185:0x03cd, code lost:
    
        if (android.text.TextUtils.isEmpty(r0.O1.y) != false) goto L169;
     */
    @Override // ege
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
                di7 di7Var = (di7) obj2;
                di7Var.n.y(di7Var.f.W((View) obj));
                break;
            case 1:
                hj7 hj7Var = (hj7) obj2;
                Integer num = (Integer) obj;
                hj7Var.getClass();
                boolean z = num.intValue() - hj7Var.d.d > an.M(20.0f);
                hj7Var.e0 = z;
                float f = hj7Var.f0;
                if (z) {
                    f = Math.min(f, (hj7Var.I.getHeight() - num.intValue()) - hj7Var.g0.getMeasuredHeight());
                }
                hj7Var.g0.animate().translationY(f - hj7Var.g0.getTop()).setDuration(250L).setInterpolator(kb.w).start();
                break;
            case 2:
                sv7 sv7Var = (sv7) obj2;
                sv7Var.d2 = (String) obj;
                mj7 mj7Var = sv7Var.n2;
                an.r(mj7Var);
                an.i3(mj7Var, 100L);
                break;
            case 3:
                tw7 tw7Var = (tw7) obj2;
                View view = (View) obj;
                za zaVar = tw7Var.b;
                if (view instanceof sw7) {
                    zaVar.getClass();
                    int U = RecyclerView.U(view);
                    zae G = zaVar.j3.G(U);
                    if (G != null) {
                        sw7 sw7Var = (sw7) view;
                        sw7Var.setPosition(tw7Var.c(U));
                        sw7Var.b(tw7Var.f == G.d, true);
                        boolean contains = tw7Var.e.contains(Integer.valueOf(G.d));
                        if (sw7Var.h != contains) {
                            sw7Var.h = contains;
                            sw7Var.invalidate();
                        }
                        view.setPressed(false);
                        break;
                    }
                }
                break;
            case 4:
                za zaVar2 = (za) obj2;
                View view2 = (View) obj;
                if (view2 instanceof sw7) {
                    itb itbVar = (itb) zaVar2.r3;
                    itbVar.b.getClass();
                    ((sw7) view2).setPosition(itbVar.c(RecyclerView.U(view2)));
                    view2.setPressed(false);
                    break;
                }
                break;
            case 5:
                dz7 dz7Var = (dz7) obj2;
                if (((Boolean) obj).booleanValue()) {
                    dz7Var.z0();
                    break;
                }
                break;
            case 6:
                ((View) obj2).invalidate();
                break;
            case 7:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    e88.s(2131749457, tL_starGiftUnique);
                    break;
                }
                break;
            case 8:
                ((y71) obj2).setLoading(((Boolean) obj).booleanValue());
                break;
            case 9:
                rtb rtbVar = (rtb) ((sc8) obj2);
                nub nubVar = rtbVar.k2;
                nubVar.b1.p((hh7) obj);
                vqb vqbVar = nubVar.O1;
                if (vqbVar != null && nubVar.S1 != 1) {
                    boolean isEmpty = TextUtils.isEmpty(vqbVar.y);
                    boolean z2 = !isEmpty;
                    ((hv8) nubVar.n1.c).a(!nubVar.b1.j(), false);
                    nubVar.n1.setVisibility(0);
                    nubVar.n1.animate().alpha(isEmpty ? 0.0f : 1.0f).withEndAction(new hj8((byte) 17, (Object) rtbVar, z2)).start();
                }
                if (nubVar.E0.i()) {
                    ArrayList arrayList2 = nubVar.E0.h;
                    int size = arrayList2.size();
                    while (true) {
                        if (r8 < size) {
                            Object obj3 = arrayList2.get(r8);
                            r8++;
                            vqb vqbVar2 = ((rp2) obj3).n;
                            if (vqbVar2 != null && vqbVar2.K) {
                                break;
                            }
                        }
                    }
                }
                i = -1;
                nubVar.l0(i, true, true);
                break;
            case 10:
                ve8 ve8Var = (ve8) obj2;
                Integer num2 = (Integer) obj;
                FrameLayout frameLayout = ve8Var.h;
                if (ve8Var.getContext() != null) {
                    r8 = ve8Var.getContext().getResources().getConfiguration().orientation == 2 ? 1 : 0;
                    int intValue = num2.intValue() - an.n;
                    if (pwa.p == 1) {
                        ViewPropertyAnimator animate = frameLayout.animate();
                        if (intValue <= an.M(20.0f)) {
                            height = 0.0f;
                        } else {
                            height = (((ve8Var.getHeight() - intValue) / 2.0f) - (frameLayout.getHeight() / (r8 != 0 ? 1.0f : 2.0f))) - frameLayout.getTop();
                        }
                        ViewPropertyAnimator duration = animate.translationY(height).setDuration(320L);
                        c93 c93Var = c93.h;
                        duration.setInterpolator(c93Var).start();
                        ve8Var.Q.animate().alpha(intValue > an.M(20.0f) ? 0.0f : 1.0f).setDuration(320L).setInterpolator(c93Var);
                        break;
                    }
                }
                break;
            case 11:
                qj8 qj8Var = (qj8) obj2;
                View view3 = (View) obj;
                xj8 xj8Var = qj8Var.t0;
                if (!(view3 instanceof tj8)) {
                    if (!(view3 instanceof ymd)) {
                        if (!(view3 instanceof pj8)) {
                            if (!(view3 instanceof mr5)) {
                                if (!(view3 instanceof dj8)) {
                                    if (!(view3 instanceof wj8)) {
                                        if (view3 instanceof oj8) {
                                            ((oj8) view3).updateColors();
                                            break;
                                        }
                                    } else {
                                        qj8Var.l((wj8) view3);
                                        break;
                                    }
                                } else {
                                    ((dj8) view3).d.invalidate();
                                    break;
                                }
                            } else {
                                view3.setBackgroundColor(xj8Var.getThemedColor(fqd.X5));
                                break;
                            }
                        } else {
                            view3.setBackgroundColor(xj8Var.getThemedColor(fqd.X5));
                            ((pj8) view3).updateColors();
                            break;
                        }
                    } else {
                        view3.setBackgroundColor(xj8Var.getThemedColor(fqd.X5));
                        ((ymd) view3).updateColors();
                        break;
                    }
                } else {
                    view3.setBackgroundColor(xj8Var.getThemedColor(fqd.X5));
                    ((tj8) view3).updateColors();
                    break;
                }
                break;
            case 12:
                ((lj8) obj2).c((Canvas) obj);
                break;
            case 13:
                ((oj8) obj2).c.d();
                break;
            case 14:
                gvb gvbVar = (gvb) obj2;
                gvbVar.n1 = false;
                gvbVar.U();
                break;
            case 15:
                in8 in8Var = (in8) obj2;
                in8Var.D1.b(in8Var.G1, true, 0, ((Long) obj).longValue());
                in8Var.dismiss();
                break;
            case 16:
                tw8 tw8Var = (tw8) obj2;
                vw8 vw8Var = (vw8) obj;
                tw8Var.h = vw8Var;
                tw8Var.c.a(vw8Var, true);
                an.i3(new vo8(tw8Var, (byte) 20), 200L);
                break;
            case 17:
                ((yt1) obj2).E(((Integer) obj).intValue());
                break;
            case 18:
                gz8 gz8Var = (gz8) obj2;
                gz8Var.r = ((Integer) obj).intValue();
                View K1 = gz8Var.d.K1(4);
                if (K1 instanceof ond) {
                    ond ondVar = (ond) K1;
                    if (ondVar.getFixedSize() <= 0 && gz8Var.r > 0) {
                        ondVar.setText(gz8Var.i0());
                        gz8Var.h0(true);
                        break;
                    }
                }
                gz8Var.d.j3.O(true);
                gz8Var.h0(true);
                break;
            case 19:
                uqb uqbVar = (uqb) obj;
                zhe zheVar = ((n29) obj2).n;
                if (zheVar != null) {
                    zheVar.setHDRInfo(uqbVar);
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
                nj6[] nj6VarArr = (nj6[]) obj2;
                Boolean bool = (Boolean) obj;
                RectF rectF = ProfileActivity.o7;
                ViewPropertyAnimator scaleY = nj6VarArr[0].animate().alpha(bool.booleanValue() ? 0.0f : 1.0f).scaleX(bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 0.8f : 1.0f);
                c93 c93Var2 = c93.h;
                g09.u(scaleY, c93Var2, 600L);
                nj6VarArr[1].animate().alpha(bool.booleanValue() ? 1.0f : 0.0f).scaleX(!bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 1.0f : 0.8f).setInterpolator(c93Var2).setDuration(600L).start();
                break;
            case 22:
                sf9 sf9Var = (sf9) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (sf9Var.H == null) {
                    if (tL_messages_stickerSet == null || tL_messages_stickerSet.documents == null) {
                        sf9Var.J = true;
                    } else {
                        sf9Var.H = tL_messages_stickerSet;
                    }
                    sf9Var.e();
                    break;
                }
                break;
            case 23:
                mg9 mg9Var = (mg9) obj2;
                t1c t1cVar = (t1c) obj;
                wg9 wg9Var = mg9Var.b;
                if (!mg9Var.I && t1cVar != null) {
                    mg9Var.r = t1cVar;
                    mg9Var.s = 0L;
                    String str = t1cVar.url;
                    String str2 = mg9Var.c.b;
                    if (!TextUtils.equals(wg9Var.f, str2) || wg9Var.h) {
                        wg9Var.f = str2;
                        wg9Var.h = false;
                        wg9Var.L5 = null;
                        wg9Var.M5 = 0;
                    }
                    if (!TextUtils.equals(wg9Var.d, str)) {
                        wg9Var.d = str;
                        Utilities.e.b(new jt3(str, new og9(wg9Var, str, (byte) 0)));
                    }
                    wg9Var.setLinkExpires(t1cVar.expires);
                    break;
                }
                break;
            case 24:
                wg9 wg9Var2 = (wg9) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet2 != null && (arrayList = tL_messages_stickerSet2.documents) != null && !arrayList.isEmpty()) {
                    wg9Var2.t8 = tL_messages_stickerSet2.documents.get(0);
                }
                wg9Var2.invalidate();
                break;
            case 25:
                mh9 mh9Var = (mh9) obj2;
                mh9Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 5);
                bundle.putLong("user_id", mh9Var.getUserConfig().e());
                bundle.putString("quick_reply", (String) obj);
                qx1 qx1Var = new qx1(bundle);
                qx1Var.la = true;
                mh9Var.presentFragment(qx1Var);
                break;
            case 26:
                an.x1((j72) obj2);
                an.i3((Runnable) obj, 80L);
                break;
            case 27:
                xh9 xh9Var = (xh9) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Matrix matrix = xh9Var.O;
                if (!xh9Var.X) {
                    xh9Var.M = bitmap;
                    Bitmap bitmap2 = xh9Var.M;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    xh9Var.N = new BitmapShader(bitmap2, tileMode, tileMode);
                    Paint paint = new Paint(2);
                    xh9Var.P = paint;
                    paint.setShader(xh9Var.N);
                    ColorMatrix colorMatrix = new ColorMatrix();
                    an.i(colorMatrix, fqd.I.o() ? 0.08f : 1.25f);
                    an.h(colorMatrix, fqd.I.o() ? 0.02f : -0.15f);
                    xh9Var.P.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    matrix.reset();
                    matrix.setScale(15.0f, 15.0f);
                    xh9Var.N.setLocalMatrix(matrix);
                    break;
                } else {
                    xh9Var.M.recycle();
                    break;
                }
            case 28:
                xl9 xl9Var = (xl9) obj2;
                xl9Var.U1.setLoading(false);
                tp0.j(xl9Var.getContext(), (TLRPC.TL_error) obj);
                break;
            default:
                ((Boolean) obj).getClass();
                pt9 pt9Var = ((tt9) obj2).h;
                if (pt9Var != null) {
                    pt9Var.run();
                    break;
                }
                break;
        }
    }
}
