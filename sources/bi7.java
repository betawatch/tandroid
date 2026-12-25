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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class bi7 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bi7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:185:0x03cd, code lost:
    
        if (android.text.TextUtils.isEmpty(r0.O1.y) != false) goto L169;
     */
    @Override // cxc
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
                mi7 mi7Var = (mi7) obj2;
                mi7Var.n.y(mi7Var.f.W((View) obj));
                break;
            case 1:
                qj7 qj7Var = (qj7) obj2;
                Integer num = (Integer) obj;
                qj7Var.getClass();
                boolean z = num.intValue() - qj7Var.d.d > cn.M(20.0f);
                qj7Var.e0 = z;
                float f = qj7Var.f0;
                if (z) {
                    f = Math.min(f, (qj7Var.I.getHeight() - num.intValue()) - qj7Var.g0.getMeasuredHeight());
                }
                qj7Var.g0.animate().translationY(f - qj7Var.g0.getTop()).setDuration(250L).setInterpolator(kb.w).start();
                break;
            case 2:
                wv7 wv7Var = (wv7) obj2;
                wv7Var.d2 = (String) obj;
                vj7 vj7Var = wv7Var.n2;
                cn.r(vj7Var);
                cn.h3(vj7Var, 100L);
                break;
            case 3:
                xw7 xw7Var = (xw7) obj2;
                View view = (View) obj;
                za zaVar = xw7Var.b;
                if (view instanceof ww7) {
                    zaVar.getClass();
                    int U = RecyclerView.U(view);
                    yrc G = zaVar.j3.G(U);
                    if (G != null) {
                        ww7 ww7Var = (ww7) view;
                        ww7Var.setPosition(xw7Var.c(U));
                        ww7Var.b(xw7Var.f == G.d, true);
                        boolean contains = xw7Var.e.contains(Integer.valueOf(G.d));
                        if (ww7Var.h != contains) {
                            ww7Var.h = contains;
                            ww7Var.invalidate();
                        }
                        view.setPressed(false);
                        break;
                    }
                }
                break;
            case 4:
                za zaVar2 = (za) obj2;
                View view2 = (View) obj;
                if (view2 instanceof ww7) {
                    qtb qtbVar = (qtb) zaVar2.r3;
                    qtbVar.b.getClass();
                    ((ww7) view2).setPosition(qtbVar.c(RecyclerView.U(view2)));
                    view2.setPressed(false);
                    break;
                }
                break;
            case 5:
                hz7 hz7Var = (hz7) obj2;
                if (((Boolean) obj).booleanValue()) {
                    hz7Var.z0();
                    break;
                }
                break;
            case 6:
                ((View) obj2).invalidate();
                break;
            case 7:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    j88.s(2131749457, tL_starGiftUnique);
                    break;
                }
                break;
            case 8:
                ((d81) obj2).setLoading(((Boolean) obj).booleanValue());
                break;
            case 9:
                ytb ytbVar = (ytb) ((xc8) obj2);
                uub uubVar = ytbVar.k2;
                uubVar.b1.p((qh7) obj);
                crb crbVar = uubVar.O1;
                if (crbVar != null && uubVar.S1 != 1) {
                    boolean isEmpty = TextUtils.isEmpty(crbVar.y);
                    boolean z2 = !isEmpty;
                    ((mv8) uubVar.n1.c).a(!uubVar.b1.j(), false);
                    uubVar.n1.setVisibility(0);
                    uubVar.n1.animate().alpha(isEmpty ? 0.0f : 1.0f).withEndAction(new mj8((byte) 17, (Object) ytbVar, z2)).start();
                }
                if (uubVar.E0.i()) {
                    ArrayList arrayList2 = uubVar.E0.h;
                    int size = arrayList2.size();
                    while (true) {
                        if (r8 < size) {
                            Object obj3 = arrayList2.get(r8);
                            r8++;
                            crb crbVar2 = ((yp2) obj3).n;
                            if (crbVar2 != null && crbVar2.K) {
                                break;
                            }
                        }
                    }
                }
                i = -1;
                uubVar.l0(i, true, true);
                break;
            case 10:
                af8 af8Var = (af8) obj2;
                Integer num2 = (Integer) obj;
                FrameLayout frameLayout = af8Var.h;
                if (af8Var.getContext() != null) {
                    r8 = af8Var.getContext().getResources().getConfiguration().orientation == 2 ? 1 : 0;
                    int intValue = num2.intValue() - cn.n;
                    if (xwa.p == 1) {
                        ViewPropertyAnimator animate = frameLayout.animate();
                        if (intValue <= cn.M(20.0f)) {
                            height = 0.0f;
                        } else {
                            height = (((af8Var.getHeight() - intValue) / 2.0f) - (frameLayout.getHeight() / (r8 != 0 ? 1.0f : 2.0f))) - frameLayout.getTop();
                        }
                        ViewPropertyAnimator duration = animate.translationY(height).setDuration(320L);
                        k93 k93Var = k93.h;
                        duration.setInterpolator(k93Var).start();
                        af8Var.Q.animate().alpha(intValue > cn.M(20.0f) ? 0.0f : 1.0f).setDuration(320L).setInterpolator(k93Var);
                        break;
                    }
                }
                break;
            case 11:
                vj8 vj8Var = (vj8) obj2;
                View view3 = (View) obj;
                ck8 ck8Var = vj8Var.t0;
                if (!(view3 instanceof yj8)) {
                    if (!(view3 instanceof w3c)) {
                        if (!(view3 instanceof uj8)) {
                            if (!(view3 instanceof tr5)) {
                                if (!(view3 instanceof ij8)) {
                                    if (!(view3 instanceof bk8)) {
                                        if (view3 instanceof tj8) {
                                            ((tj8) view3).updateColors();
                                            break;
                                        }
                                    } else {
                                        vj8Var.l((bk8) view3);
                                        break;
                                    }
                                } else {
                                    ((ij8) view3).d.invalidate();
                                    break;
                                }
                            } else {
                                view3.setBackgroundColor(ck8Var.getThemedColor(d7c.X5));
                                break;
                            }
                        } else {
                            view3.setBackgroundColor(ck8Var.getThemedColor(d7c.X5));
                            ((uj8) view3).updateColors();
                            break;
                        }
                    } else {
                        view3.setBackgroundColor(ck8Var.getThemedColor(d7c.X5));
                        ((w3c) view3).updateColors();
                        break;
                    }
                } else {
                    view3.setBackgroundColor(ck8Var.getThemedColor(d7c.X5));
                    ((yj8) view3).updateColors();
                    break;
                }
                break;
            case 12:
                ((qj8) obj2).c((Canvas) obj);
                break;
            case 13:
                ((tj8) obj2).c.d();
                break;
            case 14:
                nvb nvbVar = (nvb) obj2;
                nvbVar.n1 = false;
                nvbVar.U();
                break;
            case 15:
                mn8 mn8Var = (mn8) obj2;
                mn8Var.D1.b(mn8Var.G1, true, 0, ((Long) obj).longValue());
                mn8Var.dismiss();
                break;
            case 16:
                yw8 yw8Var = (yw8) obj2;
                ax8 ax8Var = (ax8) obj;
                yw8Var.h = ax8Var;
                yw8Var.c.a(ax8Var, true);
                cn.h3(new uo8(yw8Var, (byte) 22), 200L);
                break;
            case 17:
                ((eu1) obj2).E(((Integer) obj).intValue());
                break;
            case 18:
                kz8 kz8Var = (kz8) obj2;
                kz8Var.r = ((Integer) obj).intValue();
                View K1 = kz8Var.d.K1(4);
                if (K1 instanceof m4c) {
                    m4c m4cVar = (m4c) K1;
                    if (m4cVar.getFixedSize() <= 0 && kz8Var.r > 0) {
                        m4cVar.setText(kz8Var.h0());
                        kz8Var.g0(true);
                        break;
                    }
                }
                kz8Var.d.j3.O(true);
                kz8Var.g0(true);
                break;
            case 19:
                brb brbVar = (brb) obj;
                xyc xycVar = ((s29) obj2).n;
                if (xycVar != null) {
                    xycVar.setHDRInfo(brbVar);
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
                tj6[] tj6VarArr = (tj6[]) obj2;
                Boolean bool = (Boolean) obj;
                RectF rectF = ProfileActivity.o7;
                ViewPropertyAnimator scaleY = tj6VarArr[0].animate().alpha(bool.booleanValue() ? 0.0f : 1.0f).scaleX(bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 0.8f : 1.0f);
                k93 k93Var2 = k93.h;
                k09.u(scaleY, k93Var2, 600L);
                tj6VarArr[1].animate().alpha(bool.booleanValue() ? 1.0f : 0.0f).scaleX(!bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 1.0f : 0.8f).setInterpolator(k93Var2).setDuration(600L).start();
                break;
            case 22:
                xf9 xf9Var = (xf9) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (xf9Var.H == null) {
                    if (tL_messages_stickerSet == null || tL_messages_stickerSet.documents == null) {
                        xf9Var.J = true;
                    } else {
                        xf9Var.H = tL_messages_stickerSet;
                    }
                    xf9Var.e();
                    break;
                }
                break;
            case 23:
                rg9 rg9Var = (rg9) obj2;
                TLRPC.TL_exportedContactToken tL_exportedContactToken = (TLRPC.TL_exportedContactToken) obj;
                bh9 bh9Var = rg9Var.b;
                if (!rg9Var.I && tL_exportedContactToken != null) {
                    rg9Var.r = tL_exportedContactToken;
                    rg9Var.s = 0L;
                    String str = tL_exportedContactToken.url;
                    String str2 = rg9Var.c.b;
                    if (!TextUtils.equals(bh9Var.f, str2) || bh9Var.h) {
                        bh9Var.f = str2;
                        bh9Var.h = false;
                        bh9Var.L5 = null;
                        bh9Var.M5 = 0;
                    }
                    if (!TextUtils.equals(bh9Var.d, str)) {
                        bh9Var.d = str;
                        Utilities.e.b(new pt3(str, new tg9(bh9Var, str, (byte) 0)));
                    }
                    bh9Var.setLinkExpires(tL_exportedContactToken.expires);
                    break;
                }
                break;
            case 24:
                bh9 bh9Var2 = (bh9) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet2 != null && (arrayList = tL_messages_stickerSet2.documents) != null && !arrayList.isEmpty()) {
                    bh9Var2.t8 = tL_messages_stickerSet2.documents.get(0);
                }
                bh9Var2.invalidate();
                break;
            case 25:
                rh9 rh9Var = (rh9) obj2;
                rh9Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 5);
                bundle.putLong("user_id", rh9Var.getUserConfig().e());
                bundle.putString("quick_reply", (String) obj);
                wx1 wx1Var = new wx1(bundle);
                wx1Var.ka = true;
                rh9Var.presentFragment(wx1Var);
                break;
            case 26:
                cn.x1((p72) obj2);
                cn.h3((Runnable) obj, 80L);
                break;
            case 27:
                ci9 ci9Var = (ci9) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Matrix matrix = ci9Var.O;
                if (!ci9Var.X) {
                    ci9Var.M = bitmap;
                    Bitmap bitmap2 = ci9Var.M;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    ci9Var.N = new BitmapShader(bitmap2, tileMode, tileMode);
                    Paint paint = new Paint(2);
                    ci9Var.P = paint;
                    paint.setShader(ci9Var.N);
                    ColorMatrix colorMatrix = new ColorMatrix();
                    cn.i(colorMatrix, d7c.I.o() ? 0.08f : 1.25f);
                    cn.h(colorMatrix, d7c.I.o() ? 0.02f : -0.15f);
                    ci9Var.P.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    matrix.reset();
                    matrix.setScale(15.0f, 15.0f);
                    ci9Var.N.setLocalMatrix(matrix);
                    break;
                } else {
                    ci9Var.M.recycle();
                    break;
                }
            case 28:
                cm9 cm9Var = (cm9) obj2;
                cm9Var.U1.setLoading(false);
                wp0.j(cm9Var.getContext(), (TLRPC.TL_error) obj);
                break;
            default:
                ((Boolean) obj).getClass();
                tt9 tt9Var = ((xt9) obj2).h;
                if (tt9Var != null) {
                    tt9Var.run();
                    break;
                }
                break;
        }
    }
}
