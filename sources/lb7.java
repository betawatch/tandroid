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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lb7 implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lb7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:185:0x03cd, code lost:
    
        if (android.text.TextUtils.isEmpty(r0.L1.y) != false) goto L169;
     */
    @Override // xmc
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
                wb7 wb7Var = (wb7) obj2;
                wb7Var.n.y(wb7Var.f.V((View) obj));
                break;
            case 1:
                bd7 bd7Var = (bd7) obj2;
                Integer num = (Integer) obj;
                bd7Var.getClass();
                boolean z = num.intValue() - bd7Var.d.d > bm.M(20.0f);
                bd7Var.b0 = z;
                float f = bd7Var.c0;
                if (z) {
                    f = Math.min(f, (bd7Var.F.getHeight() - num.intValue()) - bd7Var.d0.getMeasuredHeight());
                }
                bd7Var.d0.animate().translationY(f - bd7Var.d0.getTop()).setDuration(250L).setInterpolator(kb.w).start();
                break;
            case 2:
                bp7 bp7Var = (bp7) obj2;
                bp7Var.a2 = (String) obj;
                gd7 gd7Var = bp7Var.k2;
                bm.r(gd7Var);
                bm.g3(gd7Var, 100L);
                break;
            case 3:
                yp7 yp7Var = (yp7) obj2;
                View view = (View) obj;
                za zaVar = yp7Var.b;
                if (view instanceof xp7) {
                    zaVar.getClass();
                    int T = RecyclerView.T(view);
                    gic G = zaVar.h3.G(T);
                    if (G != null) {
                        xp7 xp7Var = (xp7) view;
                        xp7Var.setPosition(yp7Var.c(T));
                        xp7Var.b(yp7Var.f == G.d, true);
                        boolean contains = yp7Var.e.contains(Integer.valueOf(G.d));
                        if (xp7Var.h != contains) {
                            xp7Var.h = contains;
                            xp7Var.invalidate();
                        }
                        view.setPressed(false);
                        break;
                    }
                }
                break;
            case 4:
                za zaVar2 = (za) obj2;
                View view2 = (View) obj;
                if (view2 instanceof xp7) {
                    qkb qkbVar = (qkb) zaVar2.p3;
                    qkbVar.b.getClass();
                    ((xp7) view2).setPosition(qkbVar.c(RecyclerView.T(view2)));
                    view2.setPressed(false);
                    break;
                }
                break;
            case 5:
                es7 es7Var = (es7) obj2;
                if (((Boolean) obj).booleanValue()) {
                    es7Var.y0();
                    break;
                }
                break;
            case 6:
                ((View) obj2).invalidate();
                break;
            case 7:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    d18.s(2131749524, tL_starGiftUnique);
                    break;
                }
                break;
            case 8:
                ((o61) obj2).setLoading(((Boolean) obj).booleanValue());
                break;
            case 9:
                ykb ykbVar = (ykb) ((r58) obj2);
                ulb ulbVar = ykbVar.f2;
                ulbVar.Y0.p((ab7) obj);
                dib dibVar = ulbVar.L1;
                if (dibVar != null && ulbVar.P1 != 1) {
                    boolean isEmpty = TextUtils.isEmpty(dibVar.y);
                    boolean z2 = !isEmpty;
                    ((go8) ulbVar.k1.c).a(!ulbVar.Y0.j(), false);
                    ulbVar.k1.setVisibility(0);
                    ulbVar.k1.animate().alpha(isEmpty ? 0.0f : 1.0f).withEndAction(new hc8((byte) 18, (Object) ykbVar, z2)).start();
                }
                if (ulbVar.B0.i()) {
                    ArrayList arrayList2 = ulbVar.B0.h;
                    int size = arrayList2.size();
                    while (true) {
                        if (r8 < size) {
                            Object obj3 = arrayList2.get(r8);
                            r8++;
                            dib dibVar2 = ((vn2) obj3).n;
                            if (dibVar2 != null && dibVar2.K) {
                                break;
                            }
                        }
                    }
                }
                i = -1;
                ulbVar.l0(i, true, true);
                break;
            case 10:
                t78 t78Var = (t78) obj2;
                Integer num2 = (Integer) obj;
                FrameLayout frameLayout = t78Var.h;
                if (t78Var.getContext() != null) {
                    r8 = t78Var.getContext().getResources().getConfiguration().orientation == 2 ? 1 : 0;
                    int intValue = num2.intValue() - bm.n;
                    if (goa.q == 1) {
                        ViewPropertyAnimator animate = frameLayout.animate();
                        if (intValue <= bm.M(20.0f)) {
                            height = 0.0f;
                        } else {
                            height = (((t78Var.getHeight() - intValue) / 2.0f) - (frameLayout.getHeight() / (r8 != 0 ? 1.0f : 2.0f))) - frameLayout.getTop();
                        }
                        ViewPropertyAnimator duration = animate.translationY(height).setDuration(320L);
                        f73 f73Var = f73.h;
                        duration.setInterpolator(f73Var).start();
                        t78Var.N.animate().alpha(intValue > bm.M(20.0f) ? 0.0f : 1.0f).setDuration(320L).setInterpolator(f73Var);
                        break;
                    }
                }
                break;
            case 11:
                qc8 qc8Var = (qc8) obj2;
                View view3 = (View) obj;
                xc8 xc8Var = qc8Var.q0;
                if (!(view3 instanceof tc8)) {
                    if (!(view3 instanceof wub)) {
                        if (!(view3 instanceof pc8)) {
                            if (!(view3 instanceof vl5)) {
                                if (!(view3 instanceof dc8)) {
                                    if (!(view3 instanceof wc8)) {
                                        if (view3 instanceof oc8) {
                                            ((oc8) view3).updateColors();
                                            break;
                                        }
                                    } else {
                                        qc8Var.l((wc8) view3);
                                        break;
                                    }
                                } else {
                                    ((dc8) view3).d.invalidate();
                                    break;
                                }
                            } else {
                                view3.setBackgroundColor(xc8Var.getThemedColor(cyb.X5));
                                break;
                            }
                        } else {
                            view3.setBackgroundColor(xc8Var.getThemedColor(cyb.X5));
                            ((pc8) view3).updateColors();
                            break;
                        }
                    } else {
                        view3.setBackgroundColor(xc8Var.getThemedColor(cyb.X5));
                        ((wub) view3).updateColors();
                        break;
                    }
                } else {
                    view3.setBackgroundColor(xc8Var.getThemedColor(cyb.X5));
                    ((tc8) view3).updateColors();
                    break;
                }
                break;
            case 12:
                ((lc8) obj2).c((Canvas) obj);
                break;
            case 13:
                ((oc8) obj2).c.d();
                break;
            case 14:
                nmb nmbVar = (nmb) obj2;
                nmbVar.k1 = false;
                nmbVar.U();
                break;
            case 15:
                hg8 hg8Var = (hg8) obj2;
                hg8Var.A1.b(hg8Var.D1, true, 0, ((Long) obj).longValue());
                hg8Var.dismiss();
                break;
            case 16:
                rp8 rp8Var = (rp8) obj2;
                tp8 tp8Var = (tp8) obj;
                rp8Var.h = tp8Var;
                rp8Var.c.a(tp8Var, true);
                bm.g3(new gl8(rp8Var, (byte) 12), 200L);
                break;
            case 17:
                ((rs1) obj2).E(((Integer) obj).intValue());
                break;
            case 18:
                cs8 cs8Var = (cs8) obj2;
                cs8Var.r = ((Integer) obj).intValue();
                View I1 = cs8Var.d.I1(4);
                if (I1 instanceof mvb) {
                    mvb mvbVar = (mvb) I1;
                    if (mvbVar.getFixedSize() <= 0 && cs8Var.r > 0) {
                        mvbVar.setText(cs8Var.b0());
                        cs8Var.a0(true);
                        break;
                    }
                }
                cs8Var.d.h3.O(true);
                cs8Var.a0(true);
                break;
            case 19:
                cib cibVar = (cib) obj;
                toc tocVar = ((jv8) obj2).n;
                if (tocVar != null) {
                    tocVar.setHDRInfo(cibVar);
                    break;
                }
                break;
            case 20:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                ArrayList arrayList3 = privacySettingsActivity.Q;
                arrayList3.clear();
                arrayList3.addAll((ArrayList) obj);
                privacySettingsActivity.G0(true);
                break;
            case 21:
                fd6[] fd6VarArr = (fd6[]) obj2;
                Boolean bool = (Boolean) obj;
                RectF rectF = ProfileActivity.s7;
                ViewPropertyAnimator scaleY = fd6VarArr[0].animate().alpha(bool.booleanValue() ? 0.0f : 1.0f).scaleX(bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 0.8f : 1.0f);
                f73 f73Var2 = f73.h;
                ct8.u(scaleY, f73Var2, 600L);
                fd6VarArr[1].animate().alpha(bool.booleanValue() ? 1.0f : 0.0f).scaleX(!bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 1.0f : 0.8f).setInterpolator(f73Var2).setDuration(600L).start();
                break;
            case 22:
                g89 g89Var = (g89) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (g89Var.E == null) {
                    if (tL_messages_stickerSet == null || tL_messages_stickerSet.documents == null) {
                        g89Var.G = true;
                    } else {
                        g89Var.E = tL_messages_stickerSet;
                    }
                    g89Var.e();
                    break;
                }
                break;
            case 23:
                z89 z89Var = (z89) obj2;
                TLRPC.TL_exportedContactToken tL_exportedContactToken = (TLRPC.TL_exportedContactToken) obj;
                j99 j99Var = z89Var.b;
                if (!z89Var.F && tL_exportedContactToken != null) {
                    z89Var.r = tL_exportedContactToken;
                    z89Var.s = 0L;
                    String str = tL_exportedContactToken.url;
                    String str2 = z89Var.c.b;
                    if (!TextUtils.equals(j99Var.f, str2) || j99Var.h) {
                        j99Var.f = str2;
                        j99Var.h = false;
                        j99Var.I5 = null;
                        j99Var.J5 = 0;
                    }
                    if (!TextUtils.equals(j99Var.d, str)) {
                        j99Var.d = str;
                        Utilities.e.b(new wp3(str, new b99(j99Var, str, (byte) 0)));
                    }
                    j99Var.setLinkExpires(tL_exportedContactToken.expires);
                    break;
                }
                break;
            case 24:
                j99 j99Var2 = (j99) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet2 != null && (arrayList = tL_messages_stickerSet2.documents) != null && !arrayList.isEmpty()) {
                    j99Var2.q8 = tL_messages_stickerSet2.documents.get(0);
                }
                j99Var2.invalidate();
                break;
            case 25:
                z99 z99Var = (z99) obj2;
                z99Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 5);
                bundle.putLong("user_id", z99Var.getUserConfig().e());
                bundle.putString("quick_reply", (String) obj);
                gw1 gw1Var = new gw1(bundle);
                gw1Var.ea = true;
                z99Var.presentFragment(gw1Var);
                break;
            case 26:
                bm.w1((s52) obj2);
                bm.g3((Runnable) obj, 80L);
                break;
            case 27:
                ka9 ka9Var = (ka9) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Matrix matrix = ka9Var.L;
                if (!ka9Var.U) {
                    ka9Var.J = bitmap;
                    Bitmap bitmap2 = ka9Var.J;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    ka9Var.K = new BitmapShader(bitmap2, tileMode, tileMode);
                    Paint paint = new Paint(2);
                    ka9Var.M = paint;
                    paint.setShader(ka9Var.K);
                    ColorMatrix colorMatrix = new ColorMatrix();
                    bm.i(colorMatrix, cyb.I.o() ? 0.08f : 1.25f);
                    bm.h(colorMatrix, cyb.I.o() ? 0.02f : -0.15f);
                    ka9Var.M.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    matrix.reset();
                    matrix.setScale(15.0f, 15.0f);
                    ka9Var.K.setLocalMatrix(matrix);
                    break;
                } else {
                    ka9Var.J.recycle();
                    break;
                }
            case 28:
                ke9 ke9Var = (ke9) obj2;
                ke9Var.R1.setLoading(false);
                ho0.j(ke9Var.getContext(), (TLRPC.TL_error) obj);
                break;
            default:
                ((Boolean) obj).getClass();
                cm9 cm9Var = ((fm9) obj2).d;
                if (cm9Var != null) {
                    cm9Var.run();
                    break;
                }
                break;
        }
    }
}
