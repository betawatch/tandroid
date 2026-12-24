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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sj7 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sj7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:187:0x03d7, code lost:
    
        if (android.text.TextUtils.isEmpty(r0.O1.y) != false) goto L171;
     */
    @Override // kyc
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
                fk7 fk7Var = (fk7) obj2;
                Integer num = (Integer) obj;
                fk7Var.getClass();
                boolean z = num.intValue() - fk7Var.d.d > cn.M(20.0f);
                fk7Var.e0 = z;
                float f = fk7Var.f0;
                if (z) {
                    f = Math.min(f, (fk7Var.I.getHeight() - num.intValue()) - fk7Var.g0.getMeasuredHeight());
                }
                fk7Var.g0.animate().translationY(f - fk7Var.g0.getTop()).setDuration(250L).setInterpolator(kb.w).start();
                break;
            case 1:
                kw7 kw7Var = (kw7) obj2;
                kw7Var.d2 = (String) obj;
                kk7 kk7Var = kw7Var.n2;
                cn.r(kk7Var);
                cn.h3(kk7Var, 100L);
                break;
            case 2:
                lx7 lx7Var = (lx7) obj2;
                View view = (View) obj;
                za zaVar = lx7Var.b;
                if (view instanceof kx7) {
                    zaVar.getClass();
                    int U = RecyclerView.U(view);
                    htc G = zaVar.j3.G(U);
                    if (G != null) {
                        kx7 kx7Var = (kx7) view;
                        kx7Var.setPosition(lx7Var.c(U));
                        kx7Var.b(lx7Var.f == G.d, true);
                        boolean contains = lx7Var.e.contains(Integer.valueOf(G.d));
                        if (kx7Var.h != contains) {
                            kx7Var.h = contains;
                            kx7Var.invalidate();
                        }
                        view.setPressed(false);
                        break;
                    }
                }
                break;
            case 3:
                za zaVar2 = (za) obj2;
                View view2 = (View) obj;
                if (view2 instanceof kx7) {
                    oub oubVar = (oub) zaVar2.r3;
                    oubVar.b.getClass();
                    ((kx7) view2).setPosition(oubVar.c(RecyclerView.U(view2)));
                    view2.setPressed(false);
                    break;
                }
                break;
            case 4:
                vz7 vz7Var = (vz7) obj2;
                if (((Boolean) obj).booleanValue()) {
                    vz7Var.z0();
                    break;
                }
                break;
            case 5:
                ((View) obj2).invalidate();
                break;
            case 6:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    g98.s(2131749454, tL_starGiftUnique);
                    break;
                }
                break;
            case 7:
                ((f81) obj2).setLoading(((Boolean) obj).booleanValue());
                break;
            case 8:
                xub xubVar = (xub) ((xd8) obj2);
                svb svbVar = xubVar.k2;
                svbVar.b1.p((fi7) obj);
                bsb bsbVar = svbVar.O1;
                if (bsbVar != null && svbVar.S1 != 1) {
                    boolean isEmpty = TextUtils.isEmpty(bsbVar.y);
                    boolean z2 = !isEmpty;
                    ((mw8) svbVar.n1.c).a(!svbVar.b1.j(), false);
                    svbVar.n1.setVisibility(0);
                    svbVar.n1.animate().alpha(isEmpty ? 0.0f : 1.0f).withEndAction(new ad8((byte) 18, (Object) xubVar, z2)).start();
                }
                if (svbVar.E0.i()) {
                    ArrayList arrayList2 = svbVar.E0.h;
                    int size = arrayList2.size();
                    while (true) {
                        if (r8 < size) {
                            Object obj3 = arrayList2.get(r8);
                            r8++;
                            bsb bsbVar2 = ((aq2) obj3).n;
                            if (bsbVar2 != null && bsbVar2.K) {
                                break;
                            }
                        }
                    }
                }
                i = -1;
                svbVar.l0(i, true, true);
                break;
            case 9:
                ag8 ag8Var = (ag8) obj2;
                Integer num2 = (Integer) obj;
                FrameLayout frameLayout = ag8Var.h;
                if (ag8Var.getContext() != null) {
                    r8 = ag8Var.getContext().getResources().getConfiguration().orientation == 2 ? 1 : 0;
                    int intValue = num2.intValue() - cn.n;
                    if (yxa.p == 1) {
                        ViewPropertyAnimator animate = frameLayout.animate();
                        if (intValue <= cn.M(20.0f)) {
                            height = 0.0f;
                        } else {
                            height = (((ag8Var.getHeight() - intValue) / 2.0f) - (frameLayout.getHeight() / (r8 != 0 ? 1.0f : 2.0f))) - frameLayout.getTop();
                        }
                        ViewPropertyAnimator duration = animate.translationY(height).setDuration(320L);
                        m93 m93Var = m93.h;
                        duration.setInterpolator(m93Var).start();
                        ag8Var.Q.animate().alpha(intValue > cn.M(20.0f) ? 0.0f : 1.0f).setDuration(320L).setInterpolator(m93Var);
                        break;
                    }
                }
                break;
            case 10:
                wk8 wk8Var = (wk8) obj2;
                View view3 = (View) obj;
                dl8 dl8Var = wk8Var.t0;
                if (!(view3 instanceof zk8)) {
                    if (!(view3 instanceof c5c)) {
                        if (!(view3 instanceof vk8)) {
                            if (!(view3 instanceof xr5)) {
                                if (!(view3 instanceof kk8)) {
                                    if (!(view3 instanceof cl8)) {
                                        if (view3 instanceof uk8) {
                                            ((uk8) view3).updateColors();
                                            break;
                                        }
                                    } else {
                                        wk8Var.l((cl8) view3);
                                        break;
                                    }
                                } else {
                                    ((kk8) view3).d.invalidate();
                                    break;
                                }
                            } else {
                                view3.setBackgroundColor(dl8Var.getThemedColor(l8c.X5));
                                break;
                            }
                        } else {
                            view3.setBackgroundColor(dl8Var.getThemedColor(l8c.X5));
                            ((vk8) view3).updateColors();
                            break;
                        }
                    } else {
                        view3.setBackgroundColor(dl8Var.getThemedColor(l8c.X5));
                        ((c5c) view3).updateColors();
                        break;
                    }
                } else {
                    view3.setBackgroundColor(dl8Var.getThemedColor(l8c.X5));
                    ((zk8) view3).updateColors();
                    break;
                }
                break;
            case 11:
                ((rk8) obj2).c((Canvas) obj);
                break;
            case 12:
                ((uk8) obj2).c.d();
                break;
            case 13:
                lwb lwbVar = (lwb) obj2;
                lwbVar.n1 = false;
                lwbVar.U();
                break;
            case 14:
                mo8 mo8Var = (mo8) obj2;
                mo8Var.D1.b(mo8Var.G1, true, 0, ((Long) obj).longValue());
                mo8Var.dismiss();
                break;
            case 15:
                yx8 yx8Var = (yx8) obj2;
                ay8 ay8Var = (ay8) obj;
                yx8Var.h = ay8Var;
                yx8Var.c.a(ay8Var, true);
                cn.h3(new aq8(yx8Var, (byte) 20), 200L);
                break;
            case 16:
                ((gu1) obj2).E(((Integer) obj).intValue());
                break;
            case 17:
                j09 j09Var = (j09) obj2;
                j09Var.r = ((Integer) obj).intValue();
                View J1 = j09Var.d.J1(4);
                if (J1 instanceof s5c) {
                    s5c s5cVar = (s5c) J1;
                    if (s5cVar.getFixedSize() <= 0 && j09Var.r > 0) {
                        s5cVar.setText(j09Var.h0());
                        j09Var.g0(true);
                        break;
                    }
                }
                j09Var.d.j3.O(true);
                j09Var.g0(true);
                break;
            case 18:
                asb asbVar = (asb) obj;
                j0d j0dVar = ((s39) obj2).n;
                if (j0dVar != null) {
                    j0dVar.setHDRInfo(asbVar);
                    break;
                }
                break;
            case 19:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                ArrayList arrayList3 = privacySettingsActivity.T;
                arrayList3.clear();
                arrayList3.addAll((ArrayList) obj);
                privacySettingsActivity.N0(true);
                break;
            case 20:
                vj6[] vj6VarArr = (vj6[]) obj2;
                Boolean bool = (Boolean) obj;
                RectF rectF = ProfileActivity.o7;
                ViewPropertyAnimator scaleY = vj6VarArr[0].animate().alpha(bool.booleanValue() ? 0.0f : 1.0f).scaleX(bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 0.8f : 1.0f);
                m93 m93Var2 = m93.h;
                j19.u(scaleY, m93Var2, 600L);
                vj6VarArr[1].animate().alpha(bool.booleanValue() ? 1.0f : 0.0f).scaleX(!bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 1.0f : 0.8f).setInterpolator(m93Var2).setDuration(600L).start();
                break;
            case 21:
                xg9 xg9Var = (xg9) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (xg9Var.H == null) {
                    if (tL_messages_stickerSet == null || tL_messages_stickerSet.documents == null) {
                        xg9Var.J = true;
                    } else {
                        xg9Var.H = tL_messages_stickerSet;
                    }
                    xg9Var.e();
                    break;
                }
                break;
            case 22:
                qh9 qh9Var = (qh9) obj2;
                TLRPC.TL_exportedContactToken tL_exportedContactToken = (TLRPC.TL_exportedContactToken) obj;
                bi9 bi9Var = qh9Var.b;
                if (!qh9Var.I && tL_exportedContactToken != null) {
                    qh9Var.r = tL_exportedContactToken;
                    qh9Var.s = 0L;
                    String str = tL_exportedContactToken.url;
                    String str2 = qh9Var.c.b;
                    if (!TextUtils.equals(bi9Var.f, str2) || bi9Var.h) {
                        bi9Var.f = str2;
                        bi9Var.h = false;
                        bi9Var.L5 = null;
                        bi9Var.M5 = 0;
                    }
                    if (!TextUtils.equals(bi9Var.d, str)) {
                        bi9Var.d = str;
                        Utilities.e.b(new rt3(str, new sh9(bi9Var, str, (byte) 0)));
                    }
                    bi9Var.setLinkExpires(tL_exportedContactToken.expires);
                    break;
                }
                break;
            case 23:
                bi9 bi9Var2 = (bi9) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet2 != null && (arrayList = tL_messages_stickerSet2.documents) != null && !arrayList.isEmpty()) {
                    bi9Var2.t8 = tL_messages_stickerSet2.documents.get(0);
                }
                bi9Var2.invalidate();
                break;
            case 24:
                ri9 ri9Var = (ri9) obj2;
                ri9Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 5);
                bundle.putLong("user_id", ri9Var.getUserConfig().e());
                bundle.putString("quick_reply", (String) obj);
                yx1 yx1Var = new yx1(bundle);
                yx1Var.ka = true;
                ri9Var.presentFragment(yx1Var);
                break;
            case 25:
                cn.x1((r72) obj2);
                cn.h3((Runnable) obj, 80L);
                break;
            case 26:
                cj9 cj9Var = (cj9) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Matrix matrix = cj9Var.O;
                if (!cj9Var.X) {
                    cj9Var.M = bitmap;
                    Bitmap bitmap2 = cj9Var.M;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    cj9Var.N = new BitmapShader(bitmap2, tileMode, tileMode);
                    Paint paint = new Paint(2);
                    cj9Var.P = paint;
                    paint.setShader(cj9Var.N);
                    ColorMatrix colorMatrix = new ColorMatrix();
                    cn.i(colorMatrix, l8c.I.o() ? 0.08f : 1.25f);
                    cn.h(colorMatrix, l8c.I.o() ? 0.02f : -0.15f);
                    cj9Var.P.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    matrix.reset();
                    matrix.setScale(15.0f, 15.0f);
                    cj9Var.N.setLocalMatrix(matrix);
                    break;
                } else {
                    cj9Var.M.recycle();
                    break;
                }
            case 27:
                cn9 cn9Var = (cn9) obj2;
                cn9Var.U1.setLoading(false);
                xp0.j(cn9Var.getContext(), (TLRPC.TL_error) obj);
                break;
            case 28:
                ((Boolean) obj).getClass();
                uu9 uu9Var = ((xu9) obj2).h;
                if (uu9Var != null) {
                    uu9Var.run();
                    break;
                }
                break;
            default:
                ((ly9) obj2).T.Y1((TL_iv.RichMessage) obj);
                break;
        }
    }
}
