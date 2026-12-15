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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ob7 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ob7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:185:0x03cd, code lost:
    
        if (android.text.TextUtils.isEmpty(r0.L1.y) != false) goto L169;
     */
    @Override // cnc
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
                zb7 zb7Var = (zb7) obj2;
                zb7Var.n.y(zb7Var.f.V((View) obj));
                break;
            case 1:
                ed7 ed7Var = (ed7) obj2;
                Integer num = (Integer) obj;
                ed7Var.getClass();
                boolean z = num.intValue() - ed7Var.d.d > bm.M(20.0f);
                ed7Var.b0 = z;
                float f = ed7Var.c0;
                if (z) {
                    f = Math.min(f, (ed7Var.F.getHeight() - num.intValue()) - ed7Var.d0.getMeasuredHeight());
                }
                ed7Var.d0.animate().translationY(f - ed7Var.d0.getTop()).setDuration(250L).setInterpolator(kb.w).start();
                break;
            case 2:
                ep7 ep7Var = (ep7) obj2;
                ep7Var.a2 = (String) obj;
                jd7 jd7Var = ep7Var.k2;
                bm.r(jd7Var);
                bm.g3(jd7Var, 100L);
                break;
            case 3:
                bq7 bq7Var = (bq7) obj2;
                View view = (View) obj;
                za zaVar = bq7Var.b;
                if (view instanceof aq7) {
                    zaVar.getClass();
                    int T = RecyclerView.T(view);
                    kic G = zaVar.h3.G(T);
                    if (G != null) {
                        aq7 aq7Var = (aq7) view;
                        aq7Var.setPosition(bq7Var.c(T));
                        aq7Var.b(bq7Var.f == G.d, true);
                        boolean contains = bq7Var.e.contains(Integer.valueOf(G.d));
                        if (aq7Var.h != contains) {
                            aq7Var.h = contains;
                            aq7Var.invalidate();
                        }
                        view.setPressed(false);
                        break;
                    }
                }
                break;
            case 4:
                za zaVar2 = (za) obj2;
                View view2 = (View) obj;
                if (view2 instanceof aq7) {
                    vkb vkbVar = (vkb) zaVar2.p3;
                    vkbVar.b.getClass();
                    ((aq7) view2).setPosition(vkbVar.c(RecyclerView.T(view2)));
                    view2.setPressed(false);
                    break;
                }
                break;
            case 5:
                hs7 hs7Var = (hs7) obj2;
                if (((Boolean) obj).booleanValue()) {
                    hs7Var.y0();
                    break;
                }
                break;
            case 6:
                ((View) obj2).invalidate();
                break;
            case 7:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    g18.s(2131749524, tL_starGiftUnique);
                    break;
                }
                break;
            case 8:
                ((o61) obj2).setLoading(((Boolean) obj).booleanValue());
                break;
            case 9:
                dlb dlbVar = (dlb) ((u58) obj2);
                zlb zlbVar = dlbVar.f2;
                zlbVar.Y0.p((db7) obj);
                iib iibVar = zlbVar.L1;
                if (iibVar != null && zlbVar.P1 != 1) {
                    boolean isEmpty = TextUtils.isEmpty(iibVar.y);
                    boolean z2 = !isEmpty;
                    ((jo8) zlbVar.k1.c).a(!zlbVar.Y0.j(), false);
                    zlbVar.k1.setVisibility(0);
                    zlbVar.k1.animate().alpha(isEmpty ? 0.0f : 1.0f).withEndAction(new kc8((byte) 18, (Object) dlbVar, z2)).start();
                }
                if (zlbVar.B0.i()) {
                    ArrayList arrayList2 = zlbVar.B0.h;
                    int size = arrayList2.size();
                    while (true) {
                        if (r8 < size) {
                            Object obj3 = arrayList2.get(r8);
                            r8++;
                            iib iibVar2 = ((vn2) obj3).n;
                            if (iibVar2 != null && iibVar2.K) {
                                break;
                            }
                        }
                    }
                }
                i = -1;
                zlbVar.l0(i, true, true);
                break;
            case 10:
                w78 w78Var = (w78) obj2;
                Integer num2 = (Integer) obj;
                FrameLayout frameLayout = w78Var.h;
                if (w78Var.getContext() != null) {
                    r8 = w78Var.getContext().getResources().getConfiguration().orientation == 2 ? 1 : 0;
                    int intValue = num2.intValue() - bm.n;
                    if (joa.q == 1) {
                        ViewPropertyAnimator animate = frameLayout.animate();
                        if (intValue <= bm.M(20.0f)) {
                            height = 0.0f;
                        } else {
                            height = (((w78Var.getHeight() - intValue) / 2.0f) - (frameLayout.getHeight() / (r8 != 0 ? 1.0f : 2.0f))) - frameLayout.getTop();
                        }
                        ViewPropertyAnimator duration = animate.translationY(height).setDuration(320L);
                        f73 f73Var = f73.h;
                        duration.setInterpolator(f73Var).start();
                        w78Var.N.animate().alpha(intValue > bm.M(20.0f) ? 0.0f : 1.0f).setDuration(320L).setInterpolator(f73Var);
                        break;
                    }
                }
                break;
            case 11:
                tc8 tc8Var = (tc8) obj2;
                View view3 = (View) obj;
                ad8 ad8Var = tc8Var.q0;
                if (!(view3 instanceof wc8)) {
                    if (!(view3 instanceof avb)) {
                        if (!(view3 instanceof sc8)) {
                            if (!(view3 instanceof yl5)) {
                                if (!(view3 instanceof gc8)) {
                                    if (!(view3 instanceof zc8)) {
                                        if (view3 instanceof rc8) {
                                            ((rc8) view3).updateColors();
                                            break;
                                        }
                                    } else {
                                        tc8Var.l((zc8) view3);
                                        break;
                                    }
                                } else {
                                    ((gc8) view3).d.invalidate();
                                    break;
                                }
                            } else {
                                view3.setBackgroundColor(ad8Var.getThemedColor(gyb.X5));
                                break;
                            }
                        } else {
                            view3.setBackgroundColor(ad8Var.getThemedColor(gyb.X5));
                            ((sc8) view3).updateColors();
                            break;
                        }
                    } else {
                        view3.setBackgroundColor(ad8Var.getThemedColor(gyb.X5));
                        ((avb) view3).updateColors();
                        break;
                    }
                } else {
                    view3.setBackgroundColor(ad8Var.getThemedColor(gyb.X5));
                    ((wc8) view3).updateColors();
                    break;
                }
                break;
            case 12:
                ((oc8) obj2).c((Canvas) obj);
                break;
            case 13:
                ((rc8) obj2).c.d();
                break;
            case 14:
                smb smbVar = (smb) obj2;
                smbVar.k1 = false;
                smbVar.U();
                break;
            case 15:
                kg8 kg8Var = (kg8) obj2;
                kg8Var.A1.b(kg8Var.D1, true, 0, ((Long) obj).longValue());
                kg8Var.dismiss();
                break;
            case 16:
                up8 up8Var = (up8) obj2;
                wp8 wp8Var = (wp8) obj;
                up8Var.h = wp8Var;
                up8Var.c.a(wp8Var, true);
                bm.g3(new il8(up8Var, (byte) 13), 200L);
                break;
            case 17:
                ((rs1) obj2).E(((Integer) obj).intValue());
                break;
            case 18:
                fs8 fs8Var = (fs8) obj2;
                fs8Var.r = ((Integer) obj).intValue();
                View I1 = fs8Var.d.I1(4);
                if (I1 instanceof qvb) {
                    qvb qvbVar = (qvb) I1;
                    if (qvbVar.getFixedSize() <= 0 && fs8Var.r > 0) {
                        qvbVar.setText(fs8Var.b0());
                        fs8Var.a0(true);
                        break;
                    }
                }
                fs8Var.d.h3.O(true);
                fs8Var.a0(true);
                break;
            case 19:
                hib hibVar = (hib) obj;
                xoc xocVar = ((mv8) obj2).n;
                if (xocVar != null) {
                    xocVar.setHDRInfo(hibVar);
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
                id6[] id6VarArr = (id6[]) obj2;
                Boolean bool = (Boolean) obj;
                RectF rectF = ProfileActivity.s7;
                ViewPropertyAnimator scaleY = id6VarArr[0].animate().alpha(bool.booleanValue() ? 0.0f : 1.0f).scaleX(bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 0.8f : 1.0f);
                f73 f73Var2 = f73.h;
                ft8.u(scaleY, f73Var2, 600L);
                id6VarArr[1].animate().alpha(bool.booleanValue() ? 1.0f : 0.0f).scaleX(!bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 1.0f : 0.8f).setInterpolator(f73Var2).setDuration(600L).start();
                break;
            case 22:
                j89 j89Var = (j89) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (j89Var.E == null) {
                    if (tL_messages_stickerSet == null || tL_messages_stickerSet.documents == null) {
                        j89Var.G = true;
                    } else {
                        j89Var.E = tL_messages_stickerSet;
                    }
                    j89Var.e();
                    break;
                }
                break;
            case 23:
                c99 c99Var = (c99) obj2;
                TLRPC.TL_exportedContactToken tL_exportedContactToken = (TLRPC.TL_exportedContactToken) obj;
                m99 m99Var = c99Var.b;
                if (!c99Var.F && tL_exportedContactToken != null) {
                    c99Var.r = tL_exportedContactToken;
                    c99Var.s = 0L;
                    String str = tL_exportedContactToken.url;
                    String str2 = c99Var.c.b;
                    if (!TextUtils.equals(m99Var.f, str2) || m99Var.h) {
                        m99Var.f = str2;
                        m99Var.h = false;
                        m99Var.I5 = null;
                        m99Var.J5 = 0;
                    }
                    if (!TextUtils.equals(m99Var.d, str)) {
                        m99Var.d = str;
                        Utilities.e.b(new wp3(str, new e99(m99Var, str, (byte) 0)));
                    }
                    m99Var.setLinkExpires(tL_exportedContactToken.expires);
                    break;
                }
                break;
            case 24:
                m99 m99Var2 = (m99) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet2 != null && (arrayList = tL_messages_stickerSet2.documents) != null && !arrayList.isEmpty()) {
                    m99Var2.q8 = tL_messages_stickerSet2.documents.get(0);
                }
                m99Var2.invalidate();
                break;
            case 25:
                ca9 ca9Var = (ca9) obj2;
                ca9Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 5);
                bundle.putLong("user_id", ca9Var.getUserConfig().e());
                bundle.putString("quick_reply", (String) obj);
                gw1 gw1Var = new gw1(bundle);
                gw1Var.ea = true;
                ca9Var.presentFragment(gw1Var);
                break;
            case 26:
                bm.w1((s52) obj2);
                bm.g3((Runnable) obj, 80L);
                break;
            case 27:
                na9 na9Var = (na9) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Matrix matrix = na9Var.L;
                if (!na9Var.U) {
                    na9Var.J = bitmap;
                    Bitmap bitmap2 = na9Var.J;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    na9Var.K = new BitmapShader(bitmap2, tileMode, tileMode);
                    Paint paint = new Paint(2);
                    na9Var.M = paint;
                    paint.setShader(na9Var.K);
                    ColorMatrix colorMatrix = new ColorMatrix();
                    bm.i(colorMatrix, gyb.I.o() ? 0.08f : 1.25f);
                    bm.h(colorMatrix, gyb.I.o() ? 0.02f : -0.15f);
                    na9Var.M.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    matrix.reset();
                    matrix.setScale(15.0f, 15.0f);
                    na9Var.K.setLocalMatrix(matrix);
                    break;
                } else {
                    na9Var.J.recycle();
                    break;
                }
            case 28:
                ne9 ne9Var = (ne9) obj2;
                ne9Var.R1.setLoading(false);
                ho0.j(ne9Var.getContext(), (TLRPC.TL_error) obj);
                break;
            default:
                ((Boolean) obj).getClass();
                fm9 fm9Var = ((im9) obj2).d;
                if (fm9Var != null) {
                    fm9Var.run();
                    break;
                }
                break;
        }
    }
}
