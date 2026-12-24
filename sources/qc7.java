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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qc7 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qc7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:185:0x03cd, code lost:
    
        if (android.text.TextUtils.isEmpty(r0.L1.y) != false) goto L169;
     */
    @Override // cqc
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
                bd7 bd7Var = (bd7) obj2;
                bd7Var.n.y(bd7Var.f.W((View) obj));
                break;
            case 1:
                fe7 fe7Var = (fe7) obj2;
                Integer num = (Integer) obj;
                fe7Var.getClass();
                boolean z = num.intValue() - fe7Var.d.d > bm.M(20.0f);
                fe7Var.b0 = z;
                float f = fe7Var.c0;
                if (z) {
                    f = Math.min(f, (fe7Var.F.getHeight() - num.intValue()) - fe7Var.d0.getMeasuredHeight());
                }
                fe7Var.d0.animate().translationY(f - fe7Var.d0.getTop()).setDuration(250L).setInterpolator(kb.w).start();
                break;
            case 2:
                gq7 gq7Var = (gq7) obj2;
                gq7Var.a2 = (String) obj;
                ke7 ke7Var = gq7Var.k2;
                bm.r(ke7Var);
                bm.h3(ke7Var, 100L);
                break;
            case 3:
                dr7 dr7Var = (dr7) obj2;
                View view = (View) obj;
                za zaVar = dr7Var.b;
                if (view instanceof cr7) {
                    zaVar.getClass();
                    int U = RecyclerView.U(view);
                    ykc G = zaVar.g3.G(U);
                    if (G != null) {
                        cr7 cr7Var = (cr7) view;
                        cr7Var.setPosition(dr7Var.c(U));
                        cr7Var.b(dr7Var.f == G.d, true);
                        boolean contains = dr7Var.e.contains(Integer.valueOf(G.d));
                        if (cr7Var.h != contains) {
                            cr7Var.h = contains;
                            cr7Var.invalidate();
                        }
                        view.setPressed(false);
                        break;
                    }
                }
                break;
            case 4:
                za zaVar2 = (za) obj2;
                View view2 = (View) obj;
                if (view2 instanceof cr7) {
                    tmb tmbVar = (tmb) zaVar2.o3;
                    tmbVar.b.getClass();
                    ((cr7) view2).setPosition(tmbVar.c(RecyclerView.U(view2)));
                    view2.setPressed(false);
                    break;
                }
                break;
            case 5:
                jt7 jt7Var = (jt7) obj2;
                if (((Boolean) obj).booleanValue()) {
                    jt7Var.z0();
                    break;
                }
                break;
            case 6:
                ((View) obj2).invalidate();
                break;
            case 7:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    t28.s(2131749487, tL_starGiftUnique);
                    break;
                }
                break;
            case 8:
                ((l61) obj2).setLoading(((Boolean) obj).booleanValue());
                break;
            case 9:
                bnb bnbVar = (bnb) ((l78) obj2);
                xnb xnbVar = bnbVar.h2;
                xnbVar.Y0.p((fc7) obj);
                hkb hkbVar = xnbVar.L1;
                if (hkbVar != null && xnbVar.P1 != 1) {
                    boolean isEmpty = TextUtils.isEmpty(hkbVar.y);
                    boolean z2 = !isEmpty;
                    ((zp8) xnbVar.k1.c).a(!xnbVar.Y0.j(), false);
                    xnbVar.k1.setVisibility(0);
                    xnbVar.k1.animate().alpha(isEmpty ? 0.0f : 1.0f).withEndAction(new n68((byte) 19, (Object) bnbVar, z2)).start();
                }
                if (xnbVar.B0.i()) {
                    ArrayList arrayList2 = xnbVar.B0.h;
                    int size = arrayList2.size();
                    while (true) {
                        if (r8 < size) {
                            Object obj3 = arrayList2.get(r8);
                            r8++;
                            hkb hkbVar2 = ((tn2) obj3).n;
                            if (hkbVar2 != null && hkbVar2.K) {
                                break;
                            }
                        }
                    }
                }
                i = -1;
                xnbVar.l0(i, true, true);
                break;
            case 10:
                n98 n98Var = (n98) obj2;
                Integer num2 = (Integer) obj;
                FrameLayout frameLayout = n98Var.h;
                if (n98Var.getContext() != null) {
                    r8 = n98Var.getContext().getResources().getConfiguration().orientation == 2 ? 1 : 0;
                    int intValue = num2.intValue() - bm.n;
                    if (hqa.p == 1) {
                        ViewPropertyAnimator animate = frameLayout.animate();
                        if (intValue <= bm.M(20.0f)) {
                            height = 0.0f;
                        } else {
                            height = (((n98Var.getHeight() - intValue) / 2.0f) - (frameLayout.getHeight() / (r8 != 0 ? 1.0f : 2.0f))) - frameLayout.getTop();
                        }
                        ViewPropertyAnimator duration = animate.translationY(height).setDuration(320L);
                        a73 a73Var = a73.h;
                        duration.setInterpolator(a73Var).start();
                        n98Var.N.animate().alpha(intValue > bm.M(20.0f) ? 0.0f : 1.0f).setDuration(320L).setInterpolator(a73Var);
                        break;
                    }
                }
                break;
            case 11:
                he8 he8Var = (he8) obj2;
                View view3 = (View) obj;
                oe8 oe8Var = he8Var.q0;
                if (!(view3 instanceof ke8)) {
                    if (!(view3 instanceof gxb)) {
                        if (!(view3 instanceof ge8)) {
                            if (!(view3 instanceof jm5)) {
                                if (!(view3 instanceof vd8)) {
                                    if (!(view3 instanceof ne8)) {
                                        if (view3 instanceof fe8) {
                                            ((fe8) view3).updateColors();
                                            break;
                                        }
                                    } else {
                                        he8Var.l((ne8) view3);
                                        break;
                                    }
                                } else {
                                    ((vd8) view3).d.invalidate();
                                    break;
                                }
                            } else {
                                view3.setBackgroundColor(oe8Var.getThemedColor(p0c.X5));
                                break;
                            }
                        } else {
                            view3.setBackgroundColor(oe8Var.getThemedColor(p0c.X5));
                            ((ge8) view3).updateColors();
                            break;
                        }
                    } else {
                        view3.setBackgroundColor(oe8Var.getThemedColor(p0c.X5));
                        ((gxb) view3).updateColors();
                        break;
                    }
                } else {
                    view3.setBackgroundColor(oe8Var.getThemedColor(p0c.X5));
                    ((ke8) view3).updateColors();
                    break;
                }
                break;
            case 12:
                ((ce8) obj2).c((Canvas) obj);
                break;
            case 13:
                ((fe8) obj2).c.d();
                break;
            case 14:
                qob qobVar = (qob) obj2;
                qobVar.k1 = false;
                qobVar.U();
                break;
            case 15:
                zh8 zh8Var = (zh8) obj2;
                zh8Var.A1.b(zh8Var.D1, true, 0, ((Long) obj).longValue());
                zh8Var.dismiss();
                break;
            case 16:
                kr8 kr8Var = (kr8) obj2;
                mr8 mr8Var = (mr8) obj;
                kr8Var.h = mr8Var;
                kr8Var.c.a(mr8Var, true);
                bm.h3(new zm8(kr8Var, (byte) 12), 200L);
                break;
            case 17:
                ((ks1) obj2).E(((Integer) obj).intValue());
                break;
            case 18:
                vt8 vt8Var = (vt8) obj2;
                vt8Var.r = ((Integer) obj).intValue();
                View J1 = vt8Var.d.J1(4);
                if (J1 instanceof wxb) {
                    wxb wxbVar = (wxb) J1;
                    if (wxbVar.getFixedSize() <= 0 && vt8Var.r > 0) {
                        wxbVar.setText(vt8Var.a0());
                        vt8Var.Z(true);
                        break;
                    }
                }
                vt8Var.d.g3.O(true);
                vt8Var.Z(true);
                break;
            case 19:
                gkb gkbVar = (gkb) obj;
                bsc bscVar = ((cx8) obj2).n;
                if (bscVar != null) {
                    bscVar.setHDRInfo(gkbVar);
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
                ud6[] ud6VarArr = (ud6[]) obj2;
                Boolean bool = (Boolean) obj;
                RectF rectF = ProfileActivity.g7;
                ViewPropertyAnimator scaleY = ud6VarArr[0].animate().alpha(bool.booleanValue() ? 0.0f : 1.0f).scaleX(bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 0.8f : 1.0f);
                a73 a73Var2 = a73.h;
                vu8.u(scaleY, a73Var2, 600L);
                ud6VarArr[1].animate().alpha(bool.booleanValue() ? 1.0f : 0.0f).scaleX(!bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 1.0f : 0.8f).setInterpolator(a73Var2).setDuration(600L).start();
                break;
            case 22:
                ea9 ea9Var = (ea9) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (ea9Var.E == null) {
                    if (tL_messages_stickerSet == null || tL_messages_stickerSet.documents == null) {
                        ea9Var.G = true;
                    } else {
                        ea9Var.E = tL_messages_stickerSet;
                    }
                    ea9Var.e();
                    break;
                }
                break;
            case 23:
                wa9 wa9Var = (wa9) obj2;
                TLRPC.TL_exportedContactToken tL_exportedContactToken = (TLRPC.TL_exportedContactToken) obj;
                hb9 hb9Var = wa9Var.b;
                if (!wa9Var.F && tL_exportedContactToken != null) {
                    wa9Var.r = tL_exportedContactToken;
                    wa9Var.s = 0L;
                    String str = tL_exportedContactToken.url;
                    String str2 = wa9Var.c.b;
                    if (!TextUtils.equals(hb9Var.f, str2) || hb9Var.h) {
                        hb9Var.f = str2;
                        hb9Var.h = false;
                        hb9Var.I5 = null;
                        hb9Var.J5 = 0;
                    }
                    if (!TextUtils.equals(hb9Var.d, str)) {
                        hb9Var.d = str;
                        Utilities.e.b(new zp3(str, new ya9(hb9Var, str, (byte) 0)));
                    }
                    hb9Var.setLinkExpires(tL_exportedContactToken.expires);
                    break;
                }
                break;
            case 24:
                hb9 hb9Var2 = (hb9) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet2 != null && (arrayList = tL_messages_stickerSet2.documents) != null && !arrayList.isEmpty()) {
                    hb9Var2.q8 = tL_messages_stickerSet2.documents.get(0);
                }
                hb9Var2.invalidate();
                break;
            case 25:
                xb9 xb9Var = (xb9) obj2;
                xb9Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 5);
                bundle.putLong("user_id", xb9Var.getUserConfig().e());
                bundle.putString("quick_reply", (String) obj);
                zv1 zv1Var = new zv1(bundle);
                zv1Var.ga = true;
                xb9Var.presentFragment(zv1Var);
                break;
            case 26:
                bm.x1((m52) obj2);
                bm.h3((Runnable) obj, 80L);
                break;
            case 27:
                ic9 ic9Var = (ic9) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Matrix matrix = ic9Var.L;
                if (!ic9Var.U) {
                    ic9Var.J = bitmap;
                    Bitmap bitmap2 = ic9Var.J;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    ic9Var.K = new BitmapShader(bitmap2, tileMode, tileMode);
                    Paint paint = new Paint(2);
                    ic9Var.M = paint;
                    paint.setShader(ic9Var.K);
                    ColorMatrix colorMatrix = new ColorMatrix();
                    bm.i(colorMatrix, p0c.I.o() ? 0.08f : 1.25f);
                    bm.h(colorMatrix, p0c.I.o() ? 0.02f : -0.15f);
                    ic9Var.M.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    matrix.reset();
                    matrix.setScale(15.0f, 15.0f);
                    ic9Var.K.setLocalMatrix(matrix);
                    break;
                } else {
                    ic9Var.J.recycle();
                    break;
                }
            case 28:
                ig9 ig9Var = (ig9) obj2;
                ig9Var.R1.setLoading(false);
                fo0.j(ig9Var.getContext(), (TLRPC.TL_error) obj);
                break;
            default:
                ((Boolean) obj).getClass();
                bo9 bo9Var = ((fo9) obj2).h;
                if (bo9Var != null) {
                    bo9Var.run();
                    break;
                }
                break;
        }
    }
}
