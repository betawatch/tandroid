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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mb7 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mb7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:185:0x03cd, code lost:
    
        if (android.text.TextUtils.isEmpty(r0.L1.y) != false) goto L169;
     */
    @Override // zmc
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
                xb7 xb7Var = (xb7) obj2;
                xb7Var.n.y(xb7Var.f.V((View) obj));
                break;
            case 1:
                cd7 cd7Var = (cd7) obj2;
                Integer num = (Integer) obj;
                cd7Var.getClass();
                boolean z = num.intValue() - cd7Var.d.d > bm.M(20.0f);
                cd7Var.b0 = z;
                float f = cd7Var.c0;
                if (z) {
                    f = Math.min(f, (cd7Var.F.getHeight() - num.intValue()) - cd7Var.d0.getMeasuredHeight());
                }
                cd7Var.d0.animate().translationY(f - cd7Var.d0.getTop()).setDuration(250L).setInterpolator(kb.w).start();
                break;
            case 2:
                cp7 cp7Var = (cp7) obj2;
                cp7Var.a2 = (String) obj;
                hd7 hd7Var = cp7Var.k2;
                bm.r(hd7Var);
                bm.g3(hd7Var, 100L);
                break;
            case 3:
                zp7 zp7Var = (zp7) obj2;
                View view = (View) obj;
                za zaVar = zp7Var.b;
                if (view instanceof yp7) {
                    zaVar.getClass();
                    int T = RecyclerView.T(view);
                    iic G = zaVar.h3.G(T);
                    if (G != null) {
                        yp7 yp7Var = (yp7) view;
                        yp7Var.setPosition(zp7Var.c(T));
                        yp7Var.b(zp7Var.f == G.d, true);
                        boolean contains = zp7Var.e.contains(Integer.valueOf(G.d));
                        if (yp7Var.h != contains) {
                            yp7Var.h = contains;
                            yp7Var.invalidate();
                        }
                        view.setPressed(false);
                        break;
                    }
                }
                break;
            case 4:
                za zaVar2 = (za) obj2;
                View view2 = (View) obj;
                if (view2 instanceof yp7) {
                    tkb tkbVar = (tkb) zaVar2.p3;
                    tkbVar.b.getClass();
                    ((yp7) view2).setPosition(tkbVar.c(RecyclerView.T(view2)));
                    view2.setPressed(false);
                    break;
                }
                break;
            case 5:
                fs7 fs7Var = (fs7) obj2;
                if (((Boolean) obj).booleanValue()) {
                    fs7Var.y0();
                    break;
                }
                break;
            case 6:
                ((View) obj2).invalidate();
                break;
            case 7:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    e18.s(2131749524, tL_starGiftUnique);
                    break;
                }
                break;
            case 8:
                ((o61) obj2).setLoading(((Boolean) obj).booleanValue());
                break;
            case 9:
                blb blbVar = (blb) ((s58) obj2);
                xlb xlbVar = blbVar.f2;
                xlbVar.Y0.p((bb7) obj);
                gib gibVar = xlbVar.L1;
                if (gibVar != null && xlbVar.P1 != 1) {
                    boolean isEmpty = TextUtils.isEmpty(gibVar.y);
                    boolean z2 = !isEmpty;
                    ((ho8) xlbVar.k1.c).a(!xlbVar.Y0.j(), false);
                    xlbVar.k1.setVisibility(0);
                    xlbVar.k1.animate().alpha(isEmpty ? 0.0f : 1.0f).withEndAction(new ic8((byte) 18, (Object) blbVar, z2)).start();
                }
                if (xlbVar.B0.i()) {
                    ArrayList arrayList2 = xlbVar.B0.h;
                    int size = arrayList2.size();
                    while (true) {
                        if (r8 < size) {
                            Object obj3 = arrayList2.get(r8);
                            r8++;
                            gib gibVar2 = ((vn2) obj3).n;
                            if (gibVar2 != null && gibVar2.K) {
                                break;
                            }
                        }
                    }
                }
                i = -1;
                xlbVar.l0(i, true, true);
                break;
            case 10:
                u78 u78Var = (u78) obj2;
                Integer num2 = (Integer) obj;
                FrameLayout frameLayout = u78Var.h;
                if (u78Var.getContext() != null) {
                    r8 = u78Var.getContext().getResources().getConfiguration().orientation == 2 ? 1 : 0;
                    int intValue = num2.intValue() - bm.n;
                    if (hoa.q == 1) {
                        ViewPropertyAnimator animate = frameLayout.animate();
                        if (intValue <= bm.M(20.0f)) {
                            height = 0.0f;
                        } else {
                            height = (((u78Var.getHeight() - intValue) / 2.0f) - (frameLayout.getHeight() / (r8 != 0 ? 1.0f : 2.0f))) - frameLayout.getTop();
                        }
                        ViewPropertyAnimator duration = animate.translationY(height).setDuration(320L);
                        f73 f73Var = f73.h;
                        duration.setInterpolator(f73Var).start();
                        u78Var.N.animate().alpha(intValue > bm.M(20.0f) ? 0.0f : 1.0f).setDuration(320L).setInterpolator(f73Var);
                        break;
                    }
                }
                break;
            case 11:
                rc8 rc8Var = (rc8) obj2;
                View view3 = (View) obj;
                yc8 yc8Var = rc8Var.q0;
                if (!(view3 instanceof uc8)) {
                    if (!(view3 instanceof yub)) {
                        if (!(view3 instanceof qc8)) {
                            if (!(view3 instanceof wl5)) {
                                if (!(view3 instanceof ec8)) {
                                    if (!(view3 instanceof xc8)) {
                                        if (view3 instanceof pc8) {
                                            ((pc8) view3).updateColors();
                                            break;
                                        }
                                    } else {
                                        rc8Var.l((xc8) view3);
                                        break;
                                    }
                                } else {
                                    ((ec8) view3).d.invalidate();
                                    break;
                                }
                            } else {
                                view3.setBackgroundColor(yc8Var.getThemedColor(eyb.X5));
                                break;
                            }
                        } else {
                            view3.setBackgroundColor(yc8Var.getThemedColor(eyb.X5));
                            ((qc8) view3).updateColors();
                            break;
                        }
                    } else {
                        view3.setBackgroundColor(yc8Var.getThemedColor(eyb.X5));
                        ((yub) view3).updateColors();
                        break;
                    }
                } else {
                    view3.setBackgroundColor(yc8Var.getThemedColor(eyb.X5));
                    ((uc8) view3).updateColors();
                    break;
                }
                break;
            case 12:
                ((mc8) obj2).c((Canvas) obj);
                break;
            case 13:
                ((pc8) obj2).c.d();
                break;
            case 14:
                qmb qmbVar = (qmb) obj2;
                qmbVar.k1 = false;
                qmbVar.U();
                break;
            case 15:
                ig8 ig8Var = (ig8) obj2;
                ig8Var.A1.b(ig8Var.D1, true, 0, ((Long) obj).longValue());
                ig8Var.dismiss();
                break;
            case 16:
                sp8 sp8Var = (sp8) obj2;
                up8 up8Var = (up8) obj;
                sp8Var.h = up8Var;
                sp8Var.c.a(up8Var, true);
                bm.g3(new hl8(sp8Var, (byte) 12), 200L);
                break;
            case 17:
                ((rs1) obj2).E(((Integer) obj).intValue());
                break;
            case 18:
                ds8 ds8Var = (ds8) obj2;
                ds8Var.r = ((Integer) obj).intValue();
                View I1 = ds8Var.d.I1(4);
                if (I1 instanceof ovb) {
                    ovb ovbVar = (ovb) I1;
                    if (ovbVar.getFixedSize() <= 0 && ds8Var.r > 0) {
                        ovbVar.setText(ds8Var.b0());
                        ds8Var.a0(true);
                        break;
                    }
                }
                ds8Var.d.h3.O(true);
                ds8Var.a0(true);
                break;
            case 19:
                fib fibVar = (fib) obj;
                voc vocVar = ((kv8) obj2).n;
                if (vocVar != null) {
                    vocVar.setHDRInfo(fibVar);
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
                gd6[] gd6VarArr = (gd6[]) obj2;
                Boolean bool = (Boolean) obj;
                RectF rectF = ProfileActivity.s7;
                ViewPropertyAnimator scaleY = gd6VarArr[0].animate().alpha(bool.booleanValue() ? 0.0f : 1.0f).scaleX(bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 0.8f : 1.0f);
                f73 f73Var2 = f73.h;
                dt8.u(scaleY, f73Var2, 600L);
                gd6VarArr[1].animate().alpha(bool.booleanValue() ? 1.0f : 0.0f).scaleX(!bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 1.0f : 0.8f).setInterpolator(f73Var2).setDuration(600L).start();
                break;
            case 22:
                h89 h89Var = (h89) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (h89Var.E == null) {
                    if (tL_messages_stickerSet == null || tL_messages_stickerSet.documents == null) {
                        h89Var.G = true;
                    } else {
                        h89Var.E = tL_messages_stickerSet;
                    }
                    h89Var.e();
                    break;
                }
                break;
            case 23:
                a99 a99Var = (a99) obj2;
                TLRPC.TL_exportedContactToken tL_exportedContactToken = (TLRPC.TL_exportedContactToken) obj;
                k99 k99Var = a99Var.b;
                if (!a99Var.F && tL_exportedContactToken != null) {
                    a99Var.r = tL_exportedContactToken;
                    a99Var.s = 0L;
                    String str = tL_exportedContactToken.url;
                    String str2 = a99Var.c.b;
                    if (!TextUtils.equals(k99Var.f, str2) || k99Var.h) {
                        k99Var.f = str2;
                        k99Var.h = false;
                        k99Var.I5 = null;
                        k99Var.J5 = 0;
                    }
                    if (!TextUtils.equals(k99Var.d, str)) {
                        k99Var.d = str;
                        Utilities.e.b(new wp3(str, new c99(k99Var, str, (byte) 0)));
                    }
                    k99Var.setLinkExpires(tL_exportedContactToken.expires);
                    break;
                }
                break;
            case 24:
                k99 k99Var2 = (k99) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet2 != null && (arrayList = tL_messages_stickerSet2.documents) != null && !arrayList.isEmpty()) {
                    k99Var2.q8 = tL_messages_stickerSet2.documents.get(0);
                }
                k99Var2.invalidate();
                break;
            case 25:
                aa9 aa9Var = (aa9) obj2;
                aa9Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 5);
                bundle.putLong("user_id", aa9Var.getUserConfig().e());
                bundle.putString("quick_reply", (String) obj);
                gw1 gw1Var = new gw1(bundle);
                gw1Var.ea = true;
                aa9Var.presentFragment(gw1Var);
                break;
            case 26:
                bm.w1((s52) obj2);
                bm.g3((Runnable) obj, 80L);
                break;
            case 27:
                la9 la9Var = (la9) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Matrix matrix = la9Var.L;
                if (!la9Var.U) {
                    la9Var.J = bitmap;
                    Bitmap bitmap2 = la9Var.J;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    la9Var.K = new BitmapShader(bitmap2, tileMode, tileMode);
                    Paint paint = new Paint(2);
                    la9Var.M = paint;
                    paint.setShader(la9Var.K);
                    ColorMatrix colorMatrix = new ColorMatrix();
                    bm.i(colorMatrix, eyb.I.o() ? 0.08f : 1.25f);
                    bm.h(colorMatrix, eyb.I.o() ? 0.02f : -0.15f);
                    la9Var.M.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    matrix.reset();
                    matrix.setScale(15.0f, 15.0f);
                    la9Var.K.setLocalMatrix(matrix);
                    break;
                } else {
                    la9Var.J.recycle();
                    break;
                }
            case 28:
                le9 le9Var = (le9) obj2;
                le9Var.R1.setLoading(false);
                ho0.j(le9Var.getContext(), (TLRPC.TL_error) obj);
                break;
            default:
                ((Boolean) obj).getClass();
                dm9 dm9Var = ((gm9) obj2).d;
                if (dm9Var != null) {
                    dm9Var.run();
                    break;
                }
                break;
        }
    }
}
