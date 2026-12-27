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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gi7 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gi7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:185:0x03cd, code lost:
    
        if (android.text.TextUtils.isEmpty(r0.O1.y) != false) goto L169;
     */
    @Override // qhe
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
                ri7 ri7Var = (ri7) obj2;
                ri7Var.n.y(ri7Var.f.W((View) obj));
                break;
            case 1:
                vj7 vj7Var = (vj7) obj2;
                Integer num = (Integer) obj;
                vj7Var.getClass();
                boolean z = num.intValue() - vj7Var.d.d > an.M(20.0f);
                vj7Var.e0 = z;
                float f = vj7Var.f0;
                if (z) {
                    f = Math.min(f, (vj7Var.I.getHeight() - num.intValue()) - vj7Var.g0.getMeasuredHeight());
                }
                vj7Var.g0.animate().translationY(f - vj7Var.g0.getTop()).setDuration(250L).setInterpolator(kb.w).start();
                break;
            case 2:
                gw7 gw7Var = (gw7) obj2;
                gw7Var.d2 = (String) obj;
                ak7 ak7Var = gw7Var.n2;
                an.r(ak7Var);
                an.i3(ak7Var, 100L);
                break;
            case 3:
                hx7 hx7Var = (hx7) obj2;
                View view = (View) obj;
                za zaVar = hx7Var.b;
                if (view instanceof gx7) {
                    zaVar.getClass();
                    int U = RecyclerView.U(view);
                    lce G = zaVar.j3.G(U);
                    if (G != null) {
                        gx7 gx7Var = (gx7) view;
                        gx7Var.setPosition(hx7Var.c(U));
                        gx7Var.b(hx7Var.f == G.d, true);
                        boolean contains = hx7Var.e.contains(Integer.valueOf(G.d));
                        if (gx7Var.h != contains) {
                            gx7Var.h = contains;
                            gx7Var.invalidate();
                        }
                        view.setPressed(false);
                        break;
                    }
                }
                break;
            case 4:
                za zaVar2 = (za) obj2;
                View view2 = (View) obj;
                if (view2 instanceof gx7) {
                    hub hubVar = (hub) zaVar2.r3;
                    hubVar.b.getClass();
                    ((gx7) view2).setPosition(hubVar.c(RecyclerView.U(view2)));
                    view2.setPressed(false);
                    break;
                }
                break;
            case 5:
                rz7 rz7Var = (rz7) obj2;
                if (((Boolean) obj).booleanValue()) {
                    rz7Var.z0();
                    break;
                }
                break;
            case 6:
                ((View) obj2).invalidate();
                break;
            case 7:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    b98.s(2131749457, tL_starGiftUnique);
                    break;
                }
                break;
            case 8:
                ((z71) obj2).setLoading(((Boolean) obj).booleanValue());
                break;
            case 9:
                qub qubVar = (qub) ((sd8) obj2);
                lvb lvbVar = qubVar.k2;
                lvbVar.b1.p((vh7) obj);
                urb urbVar = lvbVar.O1;
                if (urbVar != null && lvbVar.S1 != 1) {
                    boolean isEmpty = TextUtils.isEmpty(urbVar.y);
                    boolean z2 = !isEmpty;
                    ((hw8) lvbVar.n1.c).a(!lvbVar.b1.j(), false);
                    lvbVar.n1.setVisibility(0);
                    lvbVar.n1.animate().alpha(isEmpty ? 0.0f : 1.0f).withEndAction(new vc8((byte) 18, (Object) qubVar, z2)).start();
                }
                if (lvbVar.E0.i()) {
                    ArrayList arrayList2 = lvbVar.E0.h;
                    int size = arrayList2.size();
                    while (true) {
                        if (r8 < size) {
                            Object obj3 = arrayList2.get(r8);
                            r8++;
                            urb urbVar2 = ((sp2) obj3).n;
                            if (urbVar2 != null && urbVar2.K) {
                                break;
                            }
                        }
                    }
                }
                i = -1;
                lvbVar.l0(i, true, true);
                break;
            case 10:
                vf8 vf8Var = (vf8) obj2;
                Integer num2 = (Integer) obj;
                FrameLayout frameLayout = vf8Var.h;
                if (vf8Var.getContext() != null) {
                    r8 = vf8Var.getContext().getResources().getConfiguration().orientation == 2 ? 1 : 0;
                    int intValue = num2.intValue() - an.n;
                    if (pxa.p == 1) {
                        ViewPropertyAnimator animate = frameLayout.animate();
                        if (intValue <= an.M(20.0f)) {
                            height = 0.0f;
                        } else {
                            height = (((vf8Var.getHeight() - intValue) / 2.0f) - (frameLayout.getHeight() / (r8 != 0 ? 1.0f : 2.0f))) - frameLayout.getTop();
                        }
                        ViewPropertyAnimator duration = animate.translationY(height).setDuration(320L);
                        d93 d93Var = d93.h;
                        duration.setInterpolator(d93Var).start();
                        vf8Var.Q.animate().alpha(intValue > an.M(20.0f) ? 0.0f : 1.0f).setDuration(320L).setInterpolator(d93Var);
                        break;
                    }
                }
                break;
            case 11:
                rk8 rk8Var = (rk8) obj2;
                View view3 = (View) obj;
                yk8 yk8Var = rk8Var.t0;
                if (!(view3 instanceof uk8)) {
                    if (!(view3 instanceof hod)) {
                        if (!(view3 instanceof qk8)) {
                            if (!(view3 instanceof or5)) {
                                if (!(view3 instanceof fk8)) {
                                    if (!(view3 instanceof xk8)) {
                                        if (view3 instanceof pk8) {
                                            ((pk8) view3).updateColors();
                                            break;
                                        }
                                    } else {
                                        rk8Var.l((xk8) view3);
                                        break;
                                    }
                                } else {
                                    ((fk8) view3).d.invalidate();
                                    break;
                                }
                            } else {
                                view3.setBackgroundColor(yk8Var.getThemedColor(ord.X5));
                                break;
                            }
                        } else {
                            view3.setBackgroundColor(yk8Var.getThemedColor(ord.X5));
                            ((qk8) view3).updateColors();
                            break;
                        }
                    } else {
                        view3.setBackgroundColor(yk8Var.getThemedColor(ord.X5));
                        ((hod) view3).updateColors();
                        break;
                    }
                } else {
                    view3.setBackgroundColor(yk8Var.getThemedColor(ord.X5));
                    ((uk8) view3).updateColors();
                    break;
                }
                break;
            case 12:
                ((mk8) obj2).c((Canvas) obj);
                break;
            case 13:
                ((pk8) obj2).c.d();
                break;
            case 14:
                ewb ewbVar = (ewb) obj2;
                ewbVar.n1 = false;
                ewbVar.U();
                break;
            case 15:
                io8 io8Var = (io8) obj2;
                io8Var.D1.b(io8Var.G1, true, 0, ((Long) obj).longValue());
                io8Var.dismiss();
                break;
            case 16:
                tx8 tx8Var = (tx8) obj2;
                vx8 vx8Var = (vx8) obj;
                tx8Var.h = vx8Var;
                tx8Var.c.a(vx8Var, true);
                an.i3(new vp8(tx8Var, (byte) 20), 200L);
                break;
            case 17:
                ((zt1) obj2).E(((Integer) obj).intValue());
                break;
            case 18:
                g09 g09Var = (g09) obj2;
                g09Var.r = ((Integer) obj).intValue();
                View K1 = g09Var.d.K1(4);
                if (K1 instanceof xod) {
                    xod xodVar = (xod) K1;
                    if (xodVar.getFixedSize() <= 0 && g09Var.r > 0) {
                        xodVar.setText(g09Var.i0());
                        g09Var.h0(true);
                        break;
                    }
                }
                g09Var.d.j3.O(true);
                g09Var.h0(true);
                break;
            case 19:
                trb trbVar = (trb) obj;
                oje ojeVar = ((n39) obj2).n;
                if (ojeVar != null) {
                    ojeVar.setHDRInfo(trbVar);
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
                pj6[] pj6VarArr = (pj6[]) obj2;
                Boolean bool = (Boolean) obj;
                RectF rectF = ProfileActivity.o7;
                ViewPropertyAnimator scaleY = pj6VarArr[0].animate().alpha(bool.booleanValue() ? 0.0f : 1.0f).scaleX(bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 0.8f : 1.0f);
                d93 d93Var2 = d93.h;
                g19.u(scaleY, d93Var2, 600L);
                pj6VarArr[1].animate().alpha(bool.booleanValue() ? 1.0f : 0.0f).scaleX(!bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 1.0f : 0.8f).setInterpolator(d93Var2).setDuration(600L).start();
                break;
            case 22:
                sg9 sg9Var = (sg9) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (sg9Var.H == null) {
                    if (tL_messages_stickerSet == null || tL_messages_stickerSet.documents == null) {
                        sg9Var.J = true;
                    } else {
                        sg9Var.H = tL_messages_stickerSet;
                    }
                    sg9Var.e();
                    break;
                }
                break;
            case 23:
                lh9 lh9Var = (lh9) obj2;
                a3c a3cVar = (a3c) obj;
                vh9 vh9Var = lh9Var.b;
                if (!lh9Var.I && a3cVar != null) {
                    lh9Var.r = a3cVar;
                    lh9Var.s = 0L;
                    String str = a3cVar.url;
                    String str2 = lh9Var.c.b;
                    if (!TextUtils.equals(vh9Var.f, str2) || vh9Var.h) {
                        vh9Var.f = str2;
                        vh9Var.h = false;
                        vh9Var.L5 = null;
                        vh9Var.M5 = 0;
                    }
                    if (!TextUtils.equals(vh9Var.d, str)) {
                        vh9Var.d = str;
                        Utilities.e.b(new kt3(str, new nh9(vh9Var, str, (byte) 0)));
                    }
                    vh9Var.setLinkExpires(a3cVar.expires);
                    break;
                }
                break;
            case 24:
                vh9 vh9Var2 = (vh9) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet2 != null && (arrayList = tL_messages_stickerSet2.documents) != null && !arrayList.isEmpty()) {
                    vh9Var2.t8 = tL_messages_stickerSet2.documents.get(0);
                }
                vh9Var2.invalidate();
                break;
            case 25:
                li9 li9Var = (li9) obj2;
                li9Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 5);
                bundle.putLong("user_id", li9Var.getUserConfig().e());
                bundle.putString("quick_reply", (String) obj);
                rx1 rx1Var = new rx1(bundle);
                rx1Var.la = true;
                li9Var.presentFragment(rx1Var);
                break;
            case 26:
                an.x1((k72) obj2);
                an.i3((Runnable) obj, 80L);
                break;
            case 27:
                xi9 xi9Var = (xi9) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Matrix matrix = xi9Var.O;
                if (!xi9Var.X) {
                    xi9Var.M = bitmap;
                    Bitmap bitmap2 = xi9Var.M;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    xi9Var.N = new BitmapShader(bitmap2, tileMode, tileMode);
                    Paint paint = new Paint(2);
                    xi9Var.P = paint;
                    paint.setShader(xi9Var.N);
                    ColorMatrix colorMatrix = new ColorMatrix();
                    an.i(colorMatrix, ord.I.o() ? 0.08f : 1.25f);
                    an.h(colorMatrix, ord.I.o() ? 0.02f : -0.15f);
                    xi9Var.P.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    matrix.reset();
                    matrix.setScale(15.0f, 15.0f);
                    xi9Var.N.setLocalMatrix(matrix);
                    break;
                } else {
                    xi9Var.M.recycle();
                    break;
                }
            case 28:
                wm9 wm9Var = (wm9) obj2;
                wm9Var.U1.setLoading(false);
                tp0.j(wm9Var.getContext(), (TLRPC.TL_error) obj);
                break;
            default:
                ((Boolean) obj).getClass();
                ou9 ou9Var = ((su9) obj2).h;
                if (ou9Var != null) {
                    ou9Var.run();
                    break;
                }
                break;
        }
    }
}
